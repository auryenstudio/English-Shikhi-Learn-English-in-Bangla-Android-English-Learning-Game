package com.example.data.repository

import com.example.data.curriculum.CourseCatalogA
import com.example.data.curriculum.CourseCatalogB
import com.example.data.curriculum.ReferenceCatalog
import com.example.data.curriculum.SpecialPathsCatalog
import com.example.data.local.ChatMessageDao
import com.example.data.local.ChatMessageEntity
import com.example.data.local.DailyActivityDao
import com.example.data.local.DailyActivityEntity
import com.example.data.local.HistoryDao
import com.example.data.local.HistoryEntity
import com.example.data.local.LearnerStatsDao
import com.example.data.local.LearnerStatsEntity
import com.example.data.local.LessonProgressDao
import com.example.data.local.LessonProgressEntity
import com.example.data.local.NoteDao
import com.example.data.local.NoteEntity
import com.example.data.local.SavedWordDao
import com.example.data.local.SavedWordEntity
import com.example.data.local.SkillStatDao
import com.example.data.local.SkillStatEntity
import com.example.data.model.AchievementBadge
import com.example.data.model.DailyMission
import com.example.data.model.LessonInfo
import com.example.data.model.ModuleInfo
import com.example.data.model.VocabItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class LearningRepository(
    private val statsDao: LearnerStatsDao,
    private val progressDao: LessonProgressDao,
    private val savedWordDao: SavedWordDao,
    private val noteDao: NoteDao,
    private val historyDao: HistoryDao,
    private val dailyActivityDao: DailyActivityDao,
    private val chatMessageDao: ChatMessageDao,
    private val skillStatDao: SkillStatDao
) {
    val allModules: List<ModuleInfo> =
        CourseCatalogA.modules + CourseCatalogB.modules + SpecialPathsCatalog.modules

    val allLessons: List<LessonInfo> = allModules.flatMap { it.lessons }

    val statsFlow: Flow<LearnerStatsEntity> = statsDao.observeStats().map {
        it ?: LearnerStatsEntity(
            hearts = 100,
            maxHearts = 100,
            totalXp = 0,
            coins = 0,
            streakDays = 0,
            lastActiveDate = todayKey()
        )
    }

    val lessonProgressFlow: Flow<List<LessonProgressEntity>> = progressDao.observeAll()
    val savedWordsFlow: Flow<List<SavedWordEntity>> = savedWordDao.observeAll()
    val dueWordsFlow: Flow<List<SavedWordEntity>> = savedWordDao.observeDueForReview(System.currentTimeMillis())
    val notesFlow: Flow<List<NoteEntity>> = noteDao.observeAll()
    val historyFlow: Flow<List<HistoryEntity>> = historyDao.observeRecent()
    val dailyActivityFlow: Flow<List<DailyActivityEntity>> = dailyActivityDao.observeRecentDays()
    val chatMessagesFlow: Flow<List<ChatMessageEntity>> = chatMessageDao.observeAll()
    val skillStatsFlow: Flow<List<SkillStatEntity>> = skillStatDao.observeAll()

    fun findLessonById(id: String): LessonInfo? = allLessons.find { it.id == id }
    fun findModuleById(id: Int): ModuleInfo? = allModules.find { it.id == id }

    fun getDailyWord(): VocabItem {
        val dayIndex = Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % ReferenceCatalog.dictionaryWords.size
        return ReferenceCatalog.dictionaryWords[dayIndex]
    }

    fun getMotivationMessage(): String {
        val idx = Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % ReferenceCatalog.motivationMessagesBn.size
        return ReferenceCatalog.motivationMessagesBn[idx]
    }

    fun levelNameForXp(xp: Int): String = when {
        xp < 100 -> "Level 1 • Beginner Explorer"
        xp < 250 -> "Level 2 • Word Hunter"
        xp < 500 -> "Level 3 • Sentence Builder"
        xp < 900 -> "Level 4 • Confident Speaker"
        xp < 1400 -> "Level 5 • Station & Shop Pro"
        else -> "Level 6 • Middle East Hero"
    }

    fun levelProgressFraction(xp: Int): Float = when {
        xp < 100 -> xp / 100f
        xp < 250 -> (xp - 100) / 150f
        xp < 500 -> (xp - 250) / 250f
        xp < 900 -> (xp - 500) / 400f
        xp < 1400 -> (xp - 900) / 500f
        else -> 1f
    }

    fun starsForScore(scorePercent: Int): Int = when {
        scorePercent >= 85 -> 3
        scorePercent >= 60 -> 2
        else -> 1
    }

    fun computeBadges(
        stats: LearnerStatsEntity,
        completedLessonsCount: Int,
        savedWordsCount: Int,
        completedModulesCount: Int
    ): List<AchievementBadge> = listOf(
        AchievementBadge("b1", "First Step", "প্রথম জয়", "প্রথম পাঠ শেষ করেছো!", completedLessonsCount >= 1, "rocket"),
        AchievementBadge("b2", "Streak Starter", "টানা ৩ দিন", "টানা ৩ দিন শিখেছো!", stats.streakDays >= 3, "flame"),
        AchievementBadge("b3", "XP Hero", "১০০ XP", "মোট ১০০ XP অর্জন!", stats.totalXp >= 100, "star"),
        AchievementBadge("b4", "Coin Collector", "কয়েন মাস্টার", "১০০ কয়েন সংগ্রহ করেছো!", stats.coins >= 100, "coin"),
        AchievementBadge("b5", "Word Hunter", "শব্দ বন্ধু", "৫টি শব্দ সেভ করেছো!", savedWordsCount >= 5, "book"),
        AchievementBadge("b6", "Voice Hero", "ভয়েস হিরো", "৩টি স্পিকিং অনুশীলন!", stats.speakingCompletedCount >= 3, "mic"),
        AchievementBadge("b7", "Game Champion", "গেম চ্যাম্পিয়ন", "৩টি গেম খেলেছো!", stats.gamesPlayedCount >= 3, "gamepad"),
        AchievementBadge("b8", "Area Master", "মডিউল মাস্টার", "৩টি মডিউল সম্পূর্ণ!", completedModulesCount >= 3, "trophy")
    )

    fun computeDailyMissions(stats: LearnerStatsEntity, dailyGoalXp: Int): List<DailyMission> = listOf(
        DailyMission("dm1", "আজকের লক্ষ্য $dailyGoalXp XP পূর্ণ করো", stats.xpToday.coerceAtMost(dailyGoalXp), dailyGoalXp, 20),
        DailyMission("dm2", "আজ ১টি পাঠ শেষ করো", stats.lessonsCompletedToday.coerceAtMost(1), 1, 15),
        DailyMission("dm3", "১টি গেম বা স্পিকিং খেলো", (stats.gamesPlayedCount + stats.speakingCompletedCount).coerceAtMost(1), 1, 15)
    )

    suspend fun ensureInitialStatsAndGreeting() {
        val existing = statsDao.getStatsOnce()
        val today = todayKey()
        if (existing == null) {
            // AR.6.0.6 exact starting balance: Hearts 100, XP 0, Coins 0, Streak 0
            statsDao.upsertStats(
                LearnerStatsEntity(
                    id = 1,
                    totalXp = 0,
                    coins = 0,
                    starsTotal = 0,
                    streakDays = 0,
                    hearts = 100,
                    maxHearts = 100,
                    lastActiveDate = today,
                    dailyRewardClaimedDate = "",
                    lastLessonId = "m1_l1"
                )
            )
            // Pre-seed 3 starter words in Robin's notebook for instant revision
            val starterWords = listOf(
                ReferenceCatalog.dictionaryWords[0],
                ReferenceCatalog.dictionaryWords[8],
                ReferenceCatalog.dictionaryWords[15]
            )
            starterWords.forEach { w ->
                savedWordDao.upsert(
                    SavedWordEntity(
                        wordId = w.id,
                        english = w.english,
                        banglaMeaning = w.banglaMeaning,
                        banglaPronunciation = w.banglaPronunciation,
                        exampleEn = w.exampleEn,
                        exampleBn = w.exampleBn,
                        category = w.category,
                        isDifficult = false,
                        nextReviewAt = System.currentTimeMillis()
                    )
                )
            }
        } else if (existing.lastActiveDate != today) {
            val isConsecutive = existing.lastActiveDate == yesterdayKey()
            val newStreak = when {
                existing.xpToday > 0 && isConsecutive -> existing.streakDays + 1
                isConsecutive -> existing.streakDays
                else -> 0
            }
            statsDao.upsertStats(
                existing.copy(
                    lastActiveDate = today,
                    streakDays = newStreak,
                    maxHearts = maxOf(100, existing.maxHearts),
                    hearts = existing.hearts.coerceIn(0, maxOf(100, existing.maxHearts)),
                    lessonsCompletedToday = 0,
                    xpToday = 0
                )
            )
        }
    }

    suspend fun claimDailyReward(): Boolean {
        val today = todayKey()
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        if (stats.dailyRewardClaimedDate == today) return false
        val newHearts = (stats.hearts + 10).coerceAtMost(stats.maxHearts.coerceAtLeast(100))
        val newStreak = if (stats.lastActiveDate == yesterdayKey() || stats.streakDays == 0) stats.streakDays + 1 else stats.streakDays
        statsDao.upsertStats(
            stats.copy(
                totalXp = stats.totalXp + 25,
                xpToday = stats.xpToday + 25,
                coins = stats.coins + 40,
                hearts = newHearts,
                streakDays = newStreak,
                dailyRewardClaimedDate = today,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + 25))
        historyDao.insert(
            HistoryEntity(
                titleBn = "দৈনিক উপহার বক্স!",
                detail = "+25 XP • +40 Coins • +10 Hearts",
                skillArea = "Reward",
                xpDelta = 25
            )
        )
        return true
    }

    suspend fun completeLesson(
        lesson: LessonInfo,
        scorePercent: Int,
        correctCount: Int,
        wrongCount: Int
    ) {
        val today = todayKey()
        val prev = progressDao.getById(lesson.id)
        val stars = starsForScore(scorePercent)
        val xpBonus = if (prev == null) lesson.xpReward else (lesson.xpReward / 2).coerceAtLeast(15)
        val coinBonus = if (prev == null) stars * 10 else stars * 5
        val heartBonus = if (scorePercent >= 80) 5 else 2
        val starDelta = (stars - (prev?.starsEarned ?: 0)).coerceAtLeast(0)

        progressDao.upsert(
            LessonProgressEntity(
                lessonId = lesson.id,
                moduleId = lesson.moduleId,
                completed = true,
                bestScorePercent = maxOf(prev?.bestScorePercent ?: 0, scorePercent),
                starsEarned = maxOf(prev?.starsEarned ?: 0, stars),
                xpEarned = (prev?.xpEarned ?: 0) + xpBonus,
                attempts = (prev?.attempts ?: 0) + 1,
                completedAt = System.currentTimeMillis()
            )
        )

        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val nextLessonIdx = allLessons.indexOfFirst { it.id == lesson.id } + 1
        val nextLessonId = allLessons.getOrNull(nextLessonIdx)?.id ?: lesson.id
        val wasFirstToday = stats.lastActiveDate != today || stats.xpToday == 0
        val newStreak = if (wasFirstToday && stats.streakDays == 0) 1 else stats.streakDays

        statsDao.upsertStats(
            stats.copy(
                totalXp = stats.totalXp + xpBonus,
                coins = stats.coins + coinBonus,
                starsTotal = stats.starsTotal + starDelta,
                hearts = (stats.hearts + heartBonus).coerceAtMost(stats.maxHearts.coerceAtLeast(100)),
                streakDays = newStreak,
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xpBonus,
                lessonsCompletedToday = (if (stats.lastActiveDate == today) stats.lessonsCompletedToday else 0) + 1,
                lastActiveDate = today,
                lastLessonId = nextLessonId,
                correctAnswersTotal = stats.correctAnswersTotal + correctCount,
                wrongAnswersTotal = stats.wrongAnswersTotal + wrongCount
            )
        )

        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(
            day.copy(xpEarned = day.xpEarned + xpBonus, lessonsCount = day.lessonsCount + 1)
        )

        historyDao.insert(
            HistoryEntity(
                titleBn = lesson.titleBn,
                detail = "${lesson.titleEn} • $scorePercent% • $stars★",
                skillArea = findModuleById(lesson.moduleId)?.skillArea ?: "General",
                xpDelta = xpBonus
            )
        )
    }

    suspend fun recordSkillAttempt(skillTag: String, isCorrect: Boolean, heartPenalty: Int = 1) {
        val current = skillStatDao.getByTag(skillTag) ?: SkillStatEntity(skillTag = skillTag)
        skillStatDao.upsert(
            current.copy(
                correctCount = current.correctCount + if (isCorrect) 1 else 0,
                wrongCount = current.wrongCount + if (!isCorrect) 1 else 0
            )
        )
        if (!isCorrect && heartPenalty > 0) {
            val stats = statsDao.getStatsOnce() ?: return
            val nextHearts = (stats.hearts - heartPenalty).coerceAtLeast(0)
            statsDao.upsertStats(stats.copy(hearts = nextHearts))
        }
    }

    suspend fun recordGameReward(gameTitleBn: String, scorePercent: Int, xpReward: Int, coinReward: Int, heartEarn: Int = 3) {
        val today = todayKey()
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val newStreak = if (stats.streakDays == 0) 1 else stats.streakDays
        statsDao.upsertStats(
            stats.copy(
                totalXp = stats.totalXp + xpReward,
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xpReward,
                coins = stats.coins + coinReward,
                hearts = (stats.hearts + heartEarn).coerceAtMost(stats.maxHearts.coerceAtLeast(100)),
                streakDays = newStreak,
                gamesPlayedCount = stats.gamesPlayedCount + 1,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + xpReward))
        historyDao.insert(
            HistoryEntity(
                titleBn = gameTitleBn,
                detail = "স্কোর $scorePercent% • +$coinReward কয়েন",
                skillArea = "Game",
                xpDelta = xpReward
            )
        )
    }

    suspend fun recordSpeakingPractice(phraseEn: String, scorePercent: Int) {
        val today = todayKey()
        val xp = if (scorePercent >= 70) 15 else 10
        val coins = if (scorePercent >= 70) 12 else 6
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val newStreak = if (stats.streakDays == 0) 1 else stats.streakDays
        statsDao.upsertStats(
            stats.copy(
                totalXp = stats.totalXp + xp,
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xp,
                coins = stats.coins + coins,
                hearts = (stats.hearts + 2).coerceAtMost(stats.maxHearts.coerceAtLeast(100)),
                streakDays = newStreak,
                speakingCompletedCount = stats.speakingCompletedCount + 1,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + xp))
        recordSkillAttempt("Speaking", scorePercent >= 60, heartPenalty = 0)
        historyDao.insert(
            HistoryEntity(
                titleBn = "স্পিকিং অনুশীলন",
                detail = "\"$phraseEn\" • +$coins কয়েন",
                skillArea = "Speaking",
                xpDelta = xp
            )
        )
    }

    suspend fun recordListeningPractice(phraseEn: String, isCorrect: Boolean) {
        val today = todayKey()
        val xp = if (isCorrect) 12 else 5
        val coins = if (isCorrect) 8 else 3
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        statsDao.upsertStats(
            stats.copy(
                totalXp = stats.totalXp + xp,
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xp,
                coins = stats.coins + coins,
                hearts = (stats.hearts + if (isCorrect) 2 else 0).coerceAtMost(stats.maxHearts.coerceAtLeast(100)),
                listeningCompletedCount = stats.listeningCompletedCount + 1,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + xp))
        recordSkillAttempt("Listening", isCorrect, heartPenalty = 0)
    }

    suspend fun refillHearts() {
        val stats = statsDao.getStatsOnce() ?: return
        statsDao.upsertStats(stats.copy(hearts = stats.maxHearts.coerceAtLeast(100)))
    }

    suspend fun toggleSaveWord(word: VocabItem, difficult: Boolean = true) {
        val existing = savedWordDao.getById(word.id)
        if (existing != null) {
            savedWordDao.deleteById(word.id)
        } else {
            savedWordDao.upsert(
                SavedWordEntity(
                    wordId = word.id,
                    english = word.english,
                    banglaMeaning = word.banglaMeaning,
                    banglaPronunciation = word.banglaPronunciation,
                    exampleEn = word.exampleEn,
                    exampleBn = word.exampleBn,
                    category = word.category,
                    isDifficult = difficult,
                    reviewStage = 0,
                    nextReviewAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun reviewWord(word: SavedWordEntity, quality: Int) {
        val now = System.currentTimeMillis()
        val hourMs = 3_600_000L
        val (newStage, nextDelayMs, difficult) = when (quality) {
            0 -> Triple(0, 60_000L, true)
            1 -> {
                val stage = (word.reviewStage + 1).coerceAtMost(5)
                val hours = when (stage) {
                    1 -> 12L
                    2 -> 24L
                    3 -> 72L
                    else -> 168L
                }
                Triple(stage, hours * hourMs, false)
            }
            else -> {
                val stage = (word.reviewStage + 2).coerceAtMost(6)
                Triple(stage, 168L * hourMs * (stage - 1).coerceAtLeast(1), false)
            }
        }
        savedWordDao.upsert(
            word.copy(
                reviewStage = newStage,
                nextReviewAt = now + nextDelayMs,
                isDifficult = difficult
            )
        )
        addBonusXp(6, "শব্দ রিভিউ: ${word.english}", coins = 4, heartEarn = 1)
    }

    suspend fun addBonusXp(xp: Int, titleBn: String, coins: Int = 5, heartEarn: Int = 1) {
        val today = todayKey()
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        statsDao.upsertStats(
            stats.copy(
                totalXp = stats.totalXp + xp,
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xp,
                coins = stats.coins + coins,
                hearts = (stats.hearts + heartEarn).coerceAtMost(stats.maxHearts.coerceAtLeast(100)),
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + xp))
        historyDao.insert(HistoryEntity(titleBn = titleBn, detail = "Review • +$coins কয়েন", skillArea = "Vocabulary", xpDelta = xp))
    }

    suspend fun saveNote(id: Long, title: String, content: String) {
        noteDao.upsert(NoteEntity(id = id, title = title.trim(), content = content.trim(), updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteNote(id: Long) {
        noteDao.deleteById(id)
    }

    suspend fun saveChatMessage(role: String, text: String) {
        chatMessageDao.insert(ChatMessageEntity(role = role, text = text, timestamp = System.currentTimeMillis()))
    }

    suspend fun clearChatHistory() {
        chatMessageDao.clearAll()
    }

    suspend fun buildBackupPayload(): com.example.data.local.BackupPayload {
        return com.example.data.local.BackupPayload(
            stats = statsDao.getStatsOnce(),
            progress = progressDao.getAllOnce(),
            savedWords = savedWordDao.getAllOnce(),
            notes = noteDao.getAllOnce(),
            dailyActivity = dailyActivityDao.getAllOnce(),
            skills = skillStatDao.getAllOnce()
        )
    }

    suspend fun restoreBackupPayload(payload: com.example.data.local.BackupPayload) {
        payload.stats?.let { statsDao.upsertStats(it.copy(id = 1)) }
        payload.progress.forEach { progressDao.upsert(it) }
        payload.savedWords.forEach { savedWordDao.upsert(it) }
        payload.notes.forEach { noteDao.upsert(it) }
        payload.dailyActivity.forEach { dailyActivityDao.upsert(it) }
        payload.skills.forEach { skillStatDao.upsert(it) }
    }

    fun getLast7DaysKeys(): List<Pair<String, String>> {
        val keyFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val labelFmt = SimpleDateFormat("EEE", Locale.US)
        val cal = Calendar.getInstance()
        return (6 downTo 0).map { offset ->
            val c = (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -offset) }
            keyFmt.format(c.time) to labelFmt.format(c.time).take(2)
        }
    }

    companion object {
        fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        fun yesterdayKey(): String {
            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
            return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
        }
    }
}
