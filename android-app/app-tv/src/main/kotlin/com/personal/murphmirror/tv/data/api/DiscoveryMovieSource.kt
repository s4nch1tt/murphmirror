package com.personal.murphmirror.tv.data.api

import com.personal.murphmirror.tv.data.discovery.TvDiscoveryQueryKey

interface DiscoveryMovieSource {
    suspend fun discover(key: TvDiscoveryQueryKey): List<DiscoveryMovie>
}
