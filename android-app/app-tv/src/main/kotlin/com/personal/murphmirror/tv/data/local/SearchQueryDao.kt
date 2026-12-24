package com.personal.murphmirror.tv.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy

@Dao
abstract class SearchQueryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun insert(query: SearchQuery)

    @Query("DELETE FROM search_queries")
    abstract suspend fun clearAll()

    @Query("SELECT * FROM search_queries ORDER BY createdAt DESC LIMIT 20")
    abstract suspend fun getRecent(): List<SearchQuery>
}
