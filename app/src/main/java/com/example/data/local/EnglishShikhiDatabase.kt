package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LearnerStatsEntity::class,
        LessonProgressEntity::class,
        SavedWordEntity::class,
        NoteEntity::class,
        HistoryEntity::class,
        DailyActivityEntity::class,
        ChatMessageEntity::class,
        SkillStatEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class EnglishShikhiDatabase : RoomDatabase() {
    abstract fun learnerStatsDao(): LearnerStatsDao
    abstract fun lessonProgressDao(): LessonProgressDao
    abstract fun savedWordDao(): SavedWordDao
    abstract fun noteDao(): NoteDao
    abstract fun historyDao(): HistoryDao
    abstract fun dailyActivityDao(): DailyActivityDao
    abstract fun chatMessageDao(): ChatMessageDao
    abstract fun skillStatDao(): SkillStatDao

    companion object {
        @Volatile
        private var INSTANCE: EnglishShikhiDatabase? = null

        fun getInstance(context: Context): EnglishShikhiDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EnglishShikhiDatabase::class.java,
                    "english_shikhi_robin.db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
