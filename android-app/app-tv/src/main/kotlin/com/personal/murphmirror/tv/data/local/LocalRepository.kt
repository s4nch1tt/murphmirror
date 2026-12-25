package com.personal.murphmirror.tv.data.local

import com.personal.murphmirror.tv.data.api.HeroSlide
import com.personal.murphmirror.tv.data.api.Ott

class LocalRepository(private val database: MirrorDatabase) {

    suspend fun toggleBookmark(ott: Ott, id: String) {
        val existing = database.bookmarkDao().getAll().firstOrNull { it.ott == ott && it.titleId == id }
        if (existing != null) {
            database.bookmarkDao().delete(ott, id)
        } else {
            database.bookmarkDao().insert(
                BookmarkEntry(ott = ott, titleId = id, title = "", poster = "")
            )
        }
    }

    suspend fun recordSearch(query: String) {
        database.searchQueryDao().insert(
            SearchQuery(id = "${System.currentTimeMillis()}_${query.hashCode()}", query = query)
        )
    }

    suspend fun clearSearchHistory() {
        database.searchQueryDao().clearAll()
    }

    suspend fun clearWatchHistory() {
        database.watchHistoryDao().deleteAll()
    }
}
