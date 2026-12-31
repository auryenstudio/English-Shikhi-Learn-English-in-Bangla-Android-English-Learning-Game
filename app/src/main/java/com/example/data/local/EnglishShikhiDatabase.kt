package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        LearnerStatsEntity::class,
        LessonProgressEntity::class,
        SavedWordEntity::class,
        NoteEntity::class,
        HistoryEntity::class,
        DailyActivityEntity::class,
        ChatMessageEntity::class,
        SkillStatEntity::class,
        ShopInventoryEntity::class,
        PurchaseHistoryEntity::class,
        QuestClaimEntity::class
    ],
    version = 3,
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
    abstract fun shopInventoryDao(): ShopInventoryDao
    abstract fun purchaseHistoryDao(): PurchaseHistoryDao
    abstract fun questClaimDao(): QuestClaimDao

    companion object {
        @Volatile
        private var INSTANCE: EnglishShikhiDatabase? = null

        /**
         * Safe non-destructive migration from AR.6.0.6 (version 2) to AR.7.0.7 (version 3).
         * Preserves ALL existing learner stats, lessons, saved words, notes, history, and chat messages.
         */
        val MIGRATION_2_3: Migration = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN streakFreezesOwned INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN xpBoostLessonsRemaining INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN lessonHintsOwned INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN equippedAvatarId TEXT NOT NULL DEFAULT 'default'")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN equippedThemeId TEXT NOT NULL DEFAULT 'default'")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN equippedBadgeId TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN highestUnlockedLevel INTEGER NOT NULL DEFAULT 1")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN wordsLearnedToday INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN conversationsCompletedToday INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN listeningCompletedToday INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN speakingCompletedToday INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE learner_stats ADD COLUMN mistakesReviewedToday INTEGER NOT NULL DEFAULT 0")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS shop_inventory (
                        itemId TEXT NOT NULL PRIMARY KEY,
                        quantity INTEGER NOT NULL,
                        isEquipped INTEGER NOT NULL,
                        purchasedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS purchase_history (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        itemId TEXT NOT NULL,
                        itemTitleBn TEXT NOT NULL,
                        costCoins INTEGER NOT NULL,
                        purchasedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS quest_claims (
                        claimKey TEXT NOT NULL PRIMARY KEY,
                        claimedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): EnglishShikhiDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EnglishShikhiDatabase::class.java,
                    "english_shikhi_robin.db"
                )
                    .addMigrations(MIGRATION_2_3)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
