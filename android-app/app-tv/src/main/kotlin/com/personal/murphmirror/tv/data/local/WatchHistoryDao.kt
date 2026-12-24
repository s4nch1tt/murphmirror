package com.personal.murphmirror.tv.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

@Dao
abstract class WatchHistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun insert(entry: WatchHistoryEntry)

    @Query("DELETE FROM watch_history WHERE ott = :ott AND titleId = :titleId")
    abstract suspend fun delete(ott: com.personal.murphmirror.tv.data.api.Ott, titleId: String)

    @Query("SELECT * FROM watch_history ORDER BY updatedAt DESC")
    abstract suspend fun getAll(): List<WatchHistoryEntry>

    @Query("DELETE FROM watch_history")
    abstract suspend fun deleteAll()

    fun getWatchHistoryEntry(ott: com.personal.murphmirror.tv.data.api.Ott, titleId: String): Flow<WatchHistoryEntry?> =
        flow { emit(getAll().firstOrNull { it.ott == ott && it.titleId == titleId }) }
}
