package com.personal.murphmirror.tv

import android.app.Activity
import android.app.ActivityManager
import android.app.Application
import android.content.ComponentCallbacks2
import android.content.Context
import android.graphics.Bitmap
import android.os.Bundle
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import coil.imageLoader
import com.personal.murphmirror.cast.CastHistoryItem
import com.personal.murphmirror.data.anime.AnimeService
import com.personal.murphmirror.data.api.NetMirrorClient
import com.personal.murphmirror.data.local.AppPrefs
import com.personal.murphmirror.data.local.LocalRepository
import com.personal.murphmirror.data.local.MirrorDatabase
import com.personal.murphmirror.data.update.AppUpdater
import com.personal.murphmirror.data.update.UpdateTarget
import com.personal.murphmirror.player.PreferIpv4Dns
import com.personal.murphmirror.player.StreamingConfig
import com.personal.murphmirror.player.StreamingProfile
import com.personal.murphmirror.tv.remote.TvCastController
import okhttp3.ConnectionPool
import okhttp3.Dispatcher
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

@OptIn(UnstableApi::class)
class TvMirrorApp : Application(), ImageLoaderFactory {

    lateinit var prefs: AppPrefs
        private set
    lateinit var api: NetMirrorClient
        private set
    lateinit var local: LocalRepository
        private set
    lateinit var updater: AppUpdater
        private set
    lateinit var httpClient: OkHttpClient
        private set
    lateinit var streamHttpClient: OkHttpClient
        private set
    lateinit var bandwidthMeter: DefaultBandwidthMeter
        private set
    lateinit var streamingProfile: StreamingProfile
        private set
    lateinit var castController: TvCastController
        private set

    var isLowRamTv: Boolean = false
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this

        streamingProfile = StreamingProfile.forTv(this)
        isLowRamTv = streamingProfile == StreamingProfile.TvLowRam

        prefs = AppPrefs(this)
        httpClient = NetMirrorClient.defaultHttpClient()
        streamHttpClient = StreamingConfig.createStreamHttpClient(streamingProfile)
        bandwidthMeter = StreamingConfig.createBandwidthMeter(this)
        api = NetMirrorClient(
            configProvider = { prefs.currentApiConfig() },
            tokenProvider = { prefs.currentToken() },
            http = httpClient,
            animeService = AnimeService.createDefault(httpClient),
        )
        val database = MirrorDatabase(this)
        local = LocalRepository(database)
        updater = AppUpdater(
            context = this,
            http = httpClient,
            currentVersion = BuildConfig.VERSION_NAME,
            applicationId = BuildConfig.APPLICATION_ID,
            target = UpdateTarget.TV,
        )
        castController = TvCastController(
            context = this,
            prefs = prefs,
            appVersion = BuildConfig.VERSION_NAME,
            historyProvider = {
                local.watchHistory.value.take(30).map(CastHistoryItem::fromWatchHistoryEntry)
            },
            onApiConfigChanged = { api.clearCache() },
        )
        registerActivityLifecycleCallbacks(
            object : ActivityLifecycleCallbacks {
                override fun onActivityStarted(activity: Activity) {
                    castController.onActivityStarted()
                }
                override fun onActivityStopped(activity: Activity) {
                    castController.onActivityStopped()
                }
                override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) = Unit
                override fun onActivityResumed(activity: Activity) = Unit
                override fun onActivityPaused(activity: Activity) = Unit
                override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit
                override fun onActivityDestroyed(activity: Activity) = Unit
            },
        )
        castController.startIfEnabled()
    }

    /**
     * Releases decoded poster bitmaps before starting video playback so ExoPlayer buffers
     * and hardware video decoders have maximum headroom on 1–1.5 GB RAM TV sticks.
     */
    fun clearImageMemoryForPlayback() {
        runCatching { imageLoader.memoryCache?.clear() }
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if (level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW || level == ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN) {
            runCatching { imageLoader.memoryCache?.clear() }
        }
    }

    override fun newImageLoader(): ImageLoader {
        val imageDispatcher = Dispatcher().apply {
            maxRequests = if (isLowRamTv) 8 else 14
            maxRequestsPerHost = if (isLowRamTv) 4 else 6
        }
        val imageHttp = OkHttpClient.Builder()
            .dispatcher(imageDispatcher)
            .connectionPool(ConnectionPool(4, 3, TimeUnit.MINUTES))
            .dns(PreferIpv4Dns)
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(12, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val original = com.personal.murphmirror.data.discovery.MovieDiscovery.portraitRequest(chain.request())
                val cfg = prefs.currentApiConfig()
                val req = if (shouldAttachNetMirrorImageReferer(original.url.host, cfg.baseUrl)) {
                    original.newBuilder()
                        .header("Referer", cfg.streamReferer)
                        .build()
                } else {
                    original
                }
                chain.proceed(req)
            }
            .build()

        val memPercent = if (isLowRamTv) 0.08 else 0.12
        val diskBytes = if (isLowRamTv) 24L * 1024L * 1024L else 44L * 1024L * 1024L

        return ImageLoader.Builder(this)
            .okHttpClient(imageHttp)
            .bitmapConfig(Bitmap.Config.RGB_565) // 50% less bitmap RAM vs ARGB_8888
            .allowRgb565(true)
            .allowHardware(true)
            .respectCacheHeaders(false)
            .crossfade(false) // Avoid double-texture GPU compositing during rapid D-pad scrolling
            .memoryCache {
                MemoryCache.Builder(this)
                    .maxSizePercent(memPercent)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(cacheDir.resolve("tv_image_cache"))
                    .maxSizeBytes(diskBytes)
                    .build()
            }
            .build()
    }

    companion object {
        lateinit var instance: TvMirrorApp
            private set
    }
}
