package com.personal.murphmirror.tv.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.personal.murphmirror.tv.data.api.Ott
import com.personal.murphmirror.tv.data.api.TitleDetail
import android.content.Context

@Database(entities = [WatchHistoryEntry::class, BookmarkEntry::class, SearchQuery::class], version = 1, exportSchema = false)
@TypeConverters(OttConverter::class)
abstract class MirrorDatabase : RoomDatabase() {
    abstract fun watchHistoryDao(): WatchHistoryDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun searchQueryDao(): SearchQueryDao

    companion object {
        @Volatile private var INSTANCE: MirrorDatabase? = null

        fun getDatabase(context: Context): MirrorDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    MirrorDatabase::class.java,
                    "mirphmirror_tv.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
