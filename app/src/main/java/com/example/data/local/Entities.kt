package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learner_stats")
data class LearnerStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val coins: Int = 0,
    val starsTotal: Int = 0,
    val streakDays: Int = 0,
    val hearts: Int = 100,
    val maxHearts: Int = 100,
    val lastActiveDate: String = "",
    val dailyRewardClaimedDate: String = "",
    val lastLessonId: String = "m1_l1",
    val speakingCompletedCount: Int = 0,
    val listeningCompletedCount: Int = 0,
    val gamesPlayedCount: Int = 0,
    val lessonsCompletedToday: Int = 0,
    val xpToday: Int = 0,
    val correctAnswersTotal: Int = 0,
    val wrongAnswersTotal: Int = 0,
    // AR.7.0.7 progression, quests & Coin Shop fields (safe ALTER TABLE migration from v2)
    val streakFreezesOwned: Int = 0,
    val xpBoostLessonsRemaining: Int = 0,
    val lessonHintsOwned: Int = 0,
    val equippedAvatarId: String = "default",
    val equippedThemeId: String = "default",
    val equippedBadgeId: String = "",
    val highestUnlockedLevel: Int = 1,
    val wordsLearnedToday: Int = 0,
    val conversationsCompletedToday: Int = 0,
    val listeningCompletedToday: Int = 0,
    val speakingCompletedToday: Int = 0,
    val mistakesReviewedToday: Int = 0
)

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val moduleId: Int,
    val completed: Boolean = true,
    val bestScorePercent: Int = 100,
    val starsEarned: Int = 3,
    val xpEarned: Int = 0,
    val attempts: Int = 1,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_words")
data class SavedWordEntity(
    @PrimaryKey val wordId: String,
    val english: String,
    val banglaMeaning: String,
    val banglaPronunciation: String,
    val exampleEn: String,
    val exampleBn: String,
    val category: String,
    val isDifficult: Boolean = true,
    val reviewStage: Int = 0,
    val nextReviewAt: Long = System.currentTimeMillis(),
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val content: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleBn: String,
    val detail: String,
    val skillArea: String,
    val xpDelta: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "daily_activity")
data class DailyActivityEntity(
    @PrimaryKey val dateKey: String, // yyyy-MM-dd
    val xpEarned: Int = 0,
    val lessonsCount: Int = 0
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val role: String, // "user" or "model"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "skill_stats")
data class SkillStatEntity(
    @PrimaryKey val skillTag: String,
    val correctCount: Int = 0,
    val wrongCount: Int = 0
)

// AR.7.0.7: Coin Shop Inventory
@Entity(tableName = "shop_inventory")
data class ShopInventoryEntity(
    @PrimaryKey val itemId: String,
    val quantity: Int = 1,
    val isEquipped: Boolean = false,
    val purchasedAt: Long = System.currentTimeMillis()
)

// AR.7.0.7: Purchase History Audit Log
@Entity(tableName = "purchase_history")
data class PurchaseHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val itemId: String,
    val itemTitleBn: String,
    val costCoins: Int,
    val purchasedAt: Long = System.currentTimeMillis()
)

// AR.7.0.7: Quest & Milestone Claim Guards (prevents reward farming)
@Entity(tableName = "quest_claims")
data class QuestClaimEntity(
    @PrimaryKey val claimKey: String,
    val claimedAt: Long = System.currentTimeMillis()
)
