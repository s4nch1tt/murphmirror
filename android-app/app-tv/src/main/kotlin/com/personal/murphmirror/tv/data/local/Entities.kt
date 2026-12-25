package com.personal.murphmirror.tv.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.personal.murphmirror.tv.data.api.Ott

@Entity(tableName = "watch_history", primaryKeys = ["ott", "titleId"])
data class WatchHistoryEntry(
    val ott: Ott,
    val titleId: String,
    val title: String = "",
    val poster: String = "",
    val backdrop: String = "",
    val positionMs: Long = 0,
    val durationMs: Long = 0,
    val isSeries: Boolean = false,
    val lastContentId: String = "",
    val nextContentId: String = "",
    val lastSeasonId: String = "",
    val lastSeasonNum: Int = 0,
    val lastEpisodeNum: Int = 0,
    val nextSeasonId: String = "",
    val nextSeasonNum: Int = 0,
    val nextEpisodeNum: Int = 0,
    val lastEpisodeTitle: String = "",
    val nextEpisodeTitle: String = "",
    val nextStillUrl: String = "",
    val seriesFinished: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "bookmarks", primaryKeys = ["ott", "titleId"])
data class BookmarkEntry(
    val ott: Ott,
    val titleId: String,
    val title: String = "",
    val poster: String = "",
    val addedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "search_queries")
data class SearchQuery(
    @PrimaryKey val id: String,
    val query: String,
    val createdAt: Long = System.currentTimeMillis(),
)
