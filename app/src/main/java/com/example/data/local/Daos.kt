package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LearnerStatsDao {
    @Query("SELECT * FROM learner_stats WHERE id = 1")
    fun observeStats(): Flow<LearnerStatsEntity?>

    @Query("SELECT * FROM learner_stats WHERE id = 1")
    suspend fun getStatsOnce(): LearnerStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStats(stats: LearnerStatsEntity)
}

@Dao
interface LessonProgressDao {
    @Query("SELECT * FROM lesson_progress")
    fun observeAll(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress")
    suspend fun getAllOnce(): List<LessonProgressEntity>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId")
    suspend fun getById(lessonId: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: LessonProgressEntity)
}

@Dao
interface SavedWordDao {
    @Query("SELECT * FROM saved_words ORDER BY savedAt DESC")
    fun observeAll(): Flow<List<SavedWordEntity>>

    @Query("SELECT * FROM saved_words ORDER BY savedAt DESC")
    suspend fun getAllOnce(): List<SavedWordEntity>

    @Query("SELECT * FROM saved_words WHERE nextReviewAt <= :now ORDER BY nextReviewAt ASC")
    fun observeDueForReview(now: Long): Flow<List<SavedWordEntity>>

    @Query("SELECT * FROM saved_words WHERE wordId = :wordId")
    suspend fun getById(wordId: String): SavedWordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(word: SavedWordEntity)

    @Query("DELETE FROM saved_words WHERE wordId = :wordId")
    suspend fun deleteById(wordId: String)
}

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    suspend fun getAllOnce(): List<NoteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(note: NoteEntity)

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface HistoryDao {
    @Query("SELECT * FROM history ORDER BY timestamp DESC LIMIT 100")
    fun observeRecent(): Flow<List<HistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: HistoryEntity)
}

@Dao
interface DailyActivityDao {
    @Query("SELECT * FROM daily_activity ORDER BY dateKey DESC LIMIT 30")
    fun observeRecentDays(): Flow<List<DailyActivityEntity>>

    @Query("SELECT * FROM daily_activity ORDER BY dateKey DESC LIMIT 30")
    suspend fun getAllOnce(): List<DailyActivityEntity>

    @Query("SELECT * FROM daily_activity WHERE dateKey = :dateKey")
    suspend fun getByDate(dateKey: String): DailyActivityEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(activity: DailyActivityEntity)
}

@Dao
interface ChatMessageDao {
    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    fun observeAll(): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: ChatMessageEntity): Long

    @Query("DELETE FROM chat_messages")
    suspend fun clearAll()
}

@Dao
interface SkillStatDao {
    @Query("SELECT * FROM skill_stats")
    fun observeAll(): Flow<List<SkillStatEntity>>

    @Query("SELECT * FROM skill_stats")
    suspend fun getAllOnce(): List<SkillStatEntity>

    @Query("SELECT * FROM skill_stats WHERE skillTag = :tag")
    suspend fun getByTag(tag: String): SkillStatEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(stat: SkillStatEntity)
}

@Dao
interface ShopInventoryDao {
    @Query("SELECT * FROM shop_inventory")
    fun observeAll(): Flow<List<ShopInventoryEntity>>

    @Query("SELECT * FROM shop_inventory")
    suspend fun getAllOnce(): List<ShopInventoryEntity>

    @Query("SELECT * FROM shop_inventory WHERE itemId = :itemId")
    suspend fun getById(itemId: String): ShopInventoryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: ShopInventoryEntity)
}

@Dao
interface PurchaseHistoryDao {
    @Query("SELECT * FROM purchase_history ORDER BY purchasedAt DESC LIMIT 100")
    fun observeAll(): Flow<List<PurchaseHistoryEntity>>

    @Query("SELECT * FROM purchase_history ORDER BY purchasedAt DESC LIMIT 100")
    suspend fun getAllOnce(): List<PurchaseHistoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: PurchaseHistoryEntity)
}

@Dao
interface QuestClaimDao {
    @Query("SELECT * FROM quest_claims")
    fun observeAll(): Flow<List<QuestClaimEntity>>

    @Query("SELECT * FROM quest_claims")
    suspend fun getAllOnce(): List<QuestClaimEntity>

    @Query("SELECT * FROM quest_claims WHERE claimKey = :claimKey")
    suspend fun getByKey(claimKey: String): QuestClaimEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(claim: QuestClaimEntity): Long
}
