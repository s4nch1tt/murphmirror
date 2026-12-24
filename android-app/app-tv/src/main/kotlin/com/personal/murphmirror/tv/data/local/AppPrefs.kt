package com.personal.murphmirror.tv.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.sharedPreferences
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class AppPrefs(private val context: Context) {

    private val dataStore = context.preferencesDataStore(name = "murphmirror_prefs")

    // ── Token ──
    suspend fun saveToken(token: String) {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey("user_token")] = token
        }
    }

    suspend fun clearToken() {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey("user_token")] = null
        }
    }

    val userToken: Flow<String> = dataStore.data.map { prefs ->
        prefs[stringPreferencesKey("user_token")] ?: ""
    }

    fun currentToken(): String = runCatching {
        dataStore.data.firstOrNull()?.let { prefs ->
            prefs[stringPreferencesKey("user_token")] ?: ""
        }
    }.getOrDefault("")

    // ── Track Preferences ──
    data class TrackPrefs(
        val maxHeight: Int = 0,
        val playbackSpeed: Float = 1.0f,
        val audioLang: String = "",
        val subtitleLang: String = "",
        val introSkipMode: SkipMode = SkipMode.Button,
        val outroSkipMode: SkipMode = SkipMode.Button,
        val autoNext: Boolean = false,
    )

    val trackPrefs: Flow<TrackPrefs> = dataStore.data.map { prefs ->
        TrackPrefs(
            maxHeight = prefs[intPreferencesKey("track_max_height")] ?: 0,
            playbackSpeed = prefs[floatPreferencesKey("track_playback_speed")] ?: 1.0f,
            audioLang = prefs[stringPreferencesKey("track_audio_lang")] ?: "",
            subtitleLang = prefs[stringPreferencesKey("track_subtitle_lang")] ?: "",
            introSkipMode = SkipMode.values()[ (prefs[intPreferencesKey("track_intro_skip")] ?: 0).coerceIn(0, SkipMode.values().size - 1) ],
            outroSkipMode = SkipMode.values()[ (prefs[intPreferencesKey("track_outro_skip")] ?: 0).coerceIn(0, SkipMode.values().size - 1) ],
            autoNext = prefs[booleanPreferencesKey("track_auto_next")] ?: false,
        )
    }

    fun updateTrackPrefs(block: (TrackPrefs) -> TrackPrefs) {
        val current = runCatching { dataStore.data.firstOrNull() }.getOrNull()
        val currentPrefs = current ?: TrackPrefs()
        val updated = block(currentPrefs)
        dataStore.edit { preferences ->
            preferences[intPreferencesKey("track_max_height")] = updated.maxHeight
            preferences[floatPreferencesKey("track_playback_speed")] = updated.playbackSpeed
            preferences[stringPreferencesKey("track_audio_lang")] = updated.audioLang
            preferences[stringPreferencesKey("track_subtitle_lang")] = updated.subtitleLang
            preferences[intPreferencesKey("track_intro_skip")] = updated.introSkipMode.ordinal
            preferences[intPreferencesKey("track_outro_skip")] = updated.outroSkipMode.ordinal
            preferences[booleanPreferencesKey("track_auto_next")] = updated.autoNext
        }
    }

    // ── Auto Update ──
    val autoUpdate: Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[booleanPreferencesKey("auto_update")] ?: true
    }

    fun setAutoUpdate(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[booleanPreferencesKey("auto_update")] = enabled
        }
    }

    // ── API Config ──
    data class ApiConfig(
        val baseUrl: String = "https://api.murphmirror.example.com",
        val streamReferer: String = "",
    )

    val apiConfig: Flow<ApiConfig> = dataStore.data.map { prefs ->
        ApiConfig(
            baseUrl = prefs[stringPreferencesKey("api_base_url")] ?: "https://api.murphmirror.example.com",
            streamReferer = prefs[stringPreferencesKey("api_stream_referer")] ?: "",
        )
    }

    fun currentApiConfig(): ApiConfig {
        return runCatching {
            dataStore.data.firstOrNull()?.let { prefs ->
                ApiConfig(
                    baseUrl = prefs[stringPreferencesKey("api_base_url")] ?: "https://api.murphmirror.example.com",
                    streamReferer = prefs[stringPreferencesKey("api_stream_referer")] ?: "",
                )
            }
        }.getOrDefault(ApiConfig())
    }

    fun resetApiConfig() {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey("api_base_url")] = null
            preferences[stringPreferencesKey("api_stream_referer")] = null
        }
    }

    // ── Search/History ──
    suspend fun recordSearch(query: String) {
        dataStore.edit { preferences ->
            val existing = prefs[stringPreferencesKey("search_history")] ?: ""
            val updated = if (existing.contains(query)) existing else "$existing|$query"
            preferences[stringPreferencesKey("search_history")] = updated
        }
    }

    suspend fun clearSearchHistory() {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey("search_history")] = null
        }
    }

    suspend fun clearWatchHistory() {
        // Clear watch history - implemented via LocalRepository in production
    }

    private fun runCatching(block: () -> Any?): Any? = try { block() } catch (e: Exception) { null }

    private companion object {
        fun stringPreferencesKey(key: String) = androidx.datastore.preferences.core.stringPreferencesKey(key)
        fun intPreferencesKey(key: String) = androidx.datastore.preferences.core.intPreferencesKey(key)
        fun floatPreferencesKey(key: String) = androidx.datastore.preferences.core.floatPreferencesKey(key)
        fun booleanPreferencesKey(key: String) = androidx.datastore.preferences.core.booleanPreferencesKey(key)
    }
}
