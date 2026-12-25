package com.personal.murphmirror.tv.player

data class PlayRequest(
    val ott: com.personal.murphmirror.tv.data.api.Ott,
    val titleId: String,
    val title: String,
    val isSeries: Boolean,
    val poster: String,
    val backdrop: String,
    val contentId: String,
    val seasonId: String,
    val seasonNum: Int,
    val episodeNum: Int,
    val episodeTitle: String,
    val stillUrl: String,
    val startPositionMs: Long = 0L,
    val queue: List<String> = emptyList(),
)
