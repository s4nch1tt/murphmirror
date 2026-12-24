package com.personal.murphmirror.tv.data.api

import com.personal.murphmirror.tv.data.local.AppPrefs

class NetMirrorClient(
    val configProvider: () -> ApiConfig,
    val tokenProvider: () -> String,
    val http: okhttp3.OkHttpClient,
) {

    suspend fun home(ott: Ott, forceRefresh: Boolean = false): HomeFeed {
        // Stub implementation
        return HomeFeed(
            slider = emptyList(),
            rows = emptyList(),
        )
    }

    suspend fun title(ott: Ott, id: String): TitleDetail {
        // Stub implementation
        return TitleDetail(
            id = id,
            ott = ott,
            isSeries = false,
            title = "Unknown Title",
            year = "",
            rating = "",
            runtime = "",
            quality = "",
            desc = "",
            backdrop = "",
            poster = "",
            langs = emptyList(),
            seasons = emptyList(),
            selectedSeasonId = "",
            episodes = null,
            suggest = emptyList(),
            epPosterTemplate = "",
        )
    }

    suspend fun unifiedSearch(query: String): UnifiedSearchResult {
        // Stub implementation - returns empty results
        return UnifiedSearchResult(
            query = query,
            items = emptyList(),
            countsByOtt = emptyMap(),
            failedOtts = emptySet(),
        )
    }

    suspend fun loginImage(): String {
        return ""
    }

    suspend fun login(otp: String): String {
        return ""
    }

    data class ApiConfig(
        val baseUrl: String = "https://api.murphmirror.example.com",
        val streamReferer: String = "",
    )

    companion object {
        operator fun invoke(
            configProvider: () -> ApiConfig,
            tokenProvider: () -> String,
            http: okhttp3.OkHttpClient,
        ): NetMirrorClient = NetMirrorClient(configProvider, tokenProvider, http)
    }
}

data class ApiConfig(
    val baseUrl: String = "https://api.murphmirror.example.com",
    val streamReferer: String = "",
)

enum class Ott(val code: String, val displayName: String, val requiresToken: Boolean) {
    NF("nf", "Netflix", true),
    PV("pv", "Prime Video", true),
    HS("hs", "Hotstar", true),
    ANIME("anime", "Anime", false),
}

data class HomeFeed(
    val slider: List<HeroSlide> = emptyList(),
    val rows: List<HomeRow> = emptyList(),
)

data class HeroSlide(
    val id: String,
    val ott: Ott,
    val title: String,
    val desc: String,
    val img: String,
    val logo: String,
    val rating: String,
)

data class HomeRow(
    val title: String,
    val items: List<CatalogItem>,
    val isPortrait: Boolean = false,
)

data class CatalogItem(
    val id: String,
    val ott: Ott,
    val title: String,
    val poster: String,
)

data class TitleDetail(
    val id: String,
    val ott: Ott,
    val isSeries: Boolean,
    val title: String,
    val year: String,
    val rating: String,
    val runtime: String,
    val quality: String,
    val desc: String,
    val backdrop: String,
    val poster: String,
    val langs: List<LangOption>,
    val seasons: List<SeasonInfo>,
    val selectedSeasonId: String,
    val episodes: EpisodePage?,
    val suggest: List<PosterItem>,
    val epPosterTemplate: String,
    val imdbRating: String = "",
    val genres: List<String> = emptyList(),
)

data class LangOption(
    val code: String,
    val name: String,
)

data class SeasonInfo(
    val id: String,
    val number: Int,
    val title: String,
    val editions: List<EditionInfo> = emptyList(),
)

data class EditionInfo(
    val id: String,
    val label: String,
)

data class EpisodePage(
    val items: List<EpisodeItem> = emptyList(),
)

data class EpisodeItem(
    val id: String,
    val title: String,
    val num: Int,
    val poster: String,
    val backdrop: String,
)

data class PosterItem(
    val id: String,
    val title: String,
    val poster: String,
)

data class DiscoveryMovie(
    val imdbId: String,
    val title: String,
    val year: String,
    val poster: String,
    val genres: List<String>,
    val imdbRating: Double?,
    val overview: String,
)

data class UnifiedSearchResult(
    val query: String,
    val items: List<SearchItem>,
    val countsByOtt: Map<Ott, Int>,
    val failedOtts: Set<Ott>,
    val pendingOtts: Set<Ott> = emptySet(),
)

data class SearchItem(
    val id: String,
    val ott: Ott,
    val title: String,
    val poster: String,
    val isPortrait: Boolean = false,
)
