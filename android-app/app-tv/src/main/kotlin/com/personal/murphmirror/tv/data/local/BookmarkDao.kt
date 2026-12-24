package com.personal.murphmirror.tv.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy

@Dao
abstract class BookmarkDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun insert(entry: BookmarkEntry)

    @Query("DELETE FROM bookmarks WHERE ott = :ott AND titleId = :titleId")
    abstract suspend fun delete(ott: com.personal.murphmirror.tv.data.api.Ott, titleId: String)

    @Query("SELECT * FROM bookmarks ORDER BY addedAt DESC")
    abstract suspend fun getAll(): List<BookmarkEntry>
}
