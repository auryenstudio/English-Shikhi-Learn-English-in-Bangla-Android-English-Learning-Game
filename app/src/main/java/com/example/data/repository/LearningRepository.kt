package com.example.data.repository

import com.example.data.curriculum.CourseCatalogA
import com.example.data.curriculum.CourseCatalogB
import com.example.data.curriculum.LevelSystem
import com.example.data.curriculum.ReferenceCatalog
import com.example.data.curriculum.ShopCatalog
import com.example.data.curriculum.ShopCategory
import com.example.data.curriculum.SpecialPathsCatalog
import com.example.data.local.BackupPayload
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
import com.example.data.local.PurchaseHistoryDao
import com.example.data.local.PurchaseHistoryEntity
import com.example.data.local.QuestClaimDao
import com.example.data.local.QuestClaimEntity
import com.example.data.local.SavedWordDao
import com.example.data.local.SavedWordEntity
import com.example.data.local.ShopInventoryDao
import com.example.data.local.ShopInventoryEntity
import com.example.data.local.SkillStatDao
import com.example.data.local.SkillStatEntity
import com.example.data.model.AchievementBadge
import com.example.data.model.DailyMission
import com.example.data.model.LessonInfo
import com.example.data.model.ModuleInfo
import com.example.data.model.ShopPurchaseResult
import com.example.data.model.VocabItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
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
    private val skillStatDao: SkillStatDao,
    private val shopInventoryDao: ShopInventoryDao,
    private val purchaseHistoryDao: PurchaseHistoryDao,
    private val questClaimDao: QuestClaimDao
) {
    // Prevents concurrent double-spend or reward farming race conditions
    private val economyMutex = Mutex()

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
    val shopInventoryFlow: Flow<List<ShopInventoryEntity>> = shopInventoryDao.observeAll()
    val purchaseHistoryFlow: Flow<List<PurchaseHistoryEntity>> = purchaseHistoryDao.observeAll()
    val questClaimsFlow: Flow<List<QuestClaimEntity>> = questClaimDao.observeAll()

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

    fun levelNameForXp(xp: Int): String = LevelSystem.levelDisplayName(xp)
    fun levelProgressFraction(xp: Int): Float = LevelSystem.levelProgressFraction(xp)
    fun levelNumberForXp(xp: Int): Int = LevelSystem.currentLevelNumber(xp)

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
    ): List<AchievementBadge> {
        val curLevel = LevelSystem.currentLevelNumber(stats.totalXp)
        return listOf(
            AchievementBadge("b1", "First Step", "প্রথম জয়", "প্রথম পাঠ শেষ করেছো!", completedLessonsCount >= 1, "rocket"),
            AchievementBadge("b2", "Streak Starter", "টানা ৩ দিন", "টানা ৩ দিন শিখেছো!", stats.streakDays >= 3, "flame"),
            AchievementBadge("b3", "XP Hero", "১০০ XP", "মোট ১০০ XP অর্জন!", stats.totalXp >= 100, "star"),
            AchievementBadge("b4", "Level 10", "লেভেল ১০", "লেভেল ১০ অর্জন করেছো!", curLevel >= 10, "level"),
            AchievementBadge("b5", "Level 25", "শুরু মাস্টার", "লেভেল ২৫ (Beginner) সম্পূর্ণ!", curLevel >= 25, "trophy"),
            AchievementBadge("b6", "Coin Collector", "কয়েন মাস্টার", "২০০+ কয়েন সংগ্রহ করেছো!", stats.coins >= 200, "coin"),
            AchievementBadge("b7", "Word Hunter", "শব্দ বন্ধু", "১০টি শব্দ সেভ করেছো!", savedWordsCount >= 10, "book"),
            AchievementBadge("b8", "Voice Hero", "ভয়েস হিরো", "৫টি স্পিকিং অনুশীলন!", stats.speakingCompletedCount >= 5, "mic"),
            AchievementBadge("b9", "Game Champion", "গেম চ্যাম্পিয়ন", "৫টি গেম খেলেছো!", stats.gamesPlayedCount >= 5, "gamepad"),
            AchievementBadge("b10", "Area Master", "মডিউল মাস্টার", "৩টি মডিউল সম্পূর্ণ!", completedModulesCount >= 3, "trophy")
        )
    }

    fun computeDailyAndWeeklyMissions(
        stats: LearnerStatsEntity,
        dailyGoalXp: Int,
        dailyActivity: List<DailyActivityEntity>,
        claimedKeys: Set<String>
    ): List<DailyMission> {
        val today = todayKey()
        val weekKey = currentWeekKey()
        val weeklyXp = dailyActivity.take(7).sumOf { it.xpEarned }
        val weeklyLessons = dailyActivity.take(7).sumOf { it.lessonsCount }

        val daily = listOf(
            DailyMission(
                id = "dm_words",
                titleBn = "১০টি নতুন শব্দ শেখো বা রিভিউ করো",
                progress = stats.wordsLearnedToday.coerceAtMost(10),
                target = 10,
                xpBonus = 20,
                coinBonus = 20,
                isWeekly = false,
                claimed = "daily_${today}_words" in claimedKeys,
                claimKey = "daily_${today}_words"
            ),
            DailyMission(
                id = "dm_lesson",
                titleBn = "আজ ১টি পাঠ শেষ করো",
                progress = stats.lessonsCompletedToday.coerceAtMost(1),
                target = 1,
                xpBonus = 25,
                coinBonus = 25,
                isWeekly = false,
                claimed = "daily_${today}_lesson" in claimedKeys,
                claimKey = "daily_${today}_lesson"
            ),
            DailyMission(
                id = "dm_speak",
                titleBn = "১টি স্পিকিং অনুশীলন করো",
                progress = stats.speakingCompletedToday.coerceAtMost(1),
                target = 1,
                xpBonus = 15,
                coinBonus = 15,
                isWeekly = false,
                claimed = "daily_${today}_speak" in claimedKeys,
                claimKey = "daily_${today}_speak"
            ),
            DailyMission(
                id = "dm_listen",
                titleBn = "১টি লিসেনিং চ্যালেঞ্জ শেষ করো",
                progress = stats.listeningCompletedToday.coerceAtMost(1),
                target = 1,
                xpBonus = 15,
                coinBonus = 15,
                isWeekly = false,
                claimed = "daily_${today}_listen" in claimedKeys,
                claimKey = "daily_${today}_listen"
            ),
            DailyMission(
                id = "dm_convo",
                titleBn = "১টি বাস্তব সংলাপ সম্পূর্ণ করো",
                progress = stats.conversationsCompletedToday.coerceAtMost(1),
                target = 1,
                xpBonus = 20,
                coinBonus = 20,
                isWeekly = false,
                claimed = "daily_${today}_convo" in claimedKeys,
                claimKey = "daily_${today}_convo"
            ),
            DailyMission(
                id = "dm_review",
                titleBn = "ভুল বা পুরোনো শব্দ রিভিউ করো",
                progress = stats.mistakesReviewedToday.coerceAtMost(3),
                target = 3,
                xpBonus = 15,
                coinBonus = 15,
                isWeekly = false,
                claimed = "daily_${today}_review" in claimedKeys,
                claimKey = "daily_${today}_review"
            ),
            DailyMission(
                id = "dm_goal",
                titleBn = "আজকের লক্ষ্য $dailyGoalXp XP পূর্ণ করো",
                progress = stats.xpToday.coerceAtMost(dailyGoalXp),
                target = dailyGoalXp,
                xpBonus = 30,
                coinBonus = 30,
                isWeekly = false,
                claimed = "daily_${today}_goal" in claimedKeys,
                claimKey = "daily_${today}_goal"
            )
        )

        val weekly = listOf(
            DailyMission(
                id = "wk_lessons",
                titleBn = "সাপ্তাহিক: ৫টি পাঠ সম্পূর্ণ করো",
                progress = weeklyLessons.coerceAtMost(5),
                target = 5,
                xpBonus = 75,
                coinBonus = 80,
                isWeekly = true,
                claimed = "weekly_${weekKey}_lessons" in claimedKeys,
                claimKey = "weekly_${weekKey}_lessons"
            ),
            DailyMission(
                id = "wk_xp",
                titleBn = "সাপ্তাহিক: ২০০ XP অর্জন করো",
                progress = weeklyXp.coerceAtMost(200),
                target = 200,
                xpBonus = 100,
                coinBonus = 100,
                isWeekly = true,
                claimed = "weekly_${weekKey}_xp" in claimedKeys,
                claimKey = "weekly_${weekKey}_xp"
            )
        )
        return daily + weekly
    }

    suspend fun ensureInitialStatsAndGreeting() = economyMutex.withLock {
        val existing = statsDao.getStatsOnce()
        val today = todayKey()
        if (existing == null) {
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
                    lastLessonId = "m1_l1",
                    highestUnlockedLevel = 1
                )
            )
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
            var freezesLeft = existing.streakFreezesOwned
            val newStreak = when {
                existing.xpToday > 0 && isConsecutive -> existing.streakDays + 1
                isConsecutive -> existing.streakDays
                existing.streakDays > 0 && freezesLeft > 0 -> {
                    freezesLeft -= 1
                    existing.streakDays
                }
                else -> 0
            }
            val syncedLevel = maxOf(existing.highestUnlockedLevel, LevelSystem.currentLevelNumber(existing.totalXp))
            statsDao.upsertStats(
                existing.copy(
                    lastActiveDate = today,
                    streakDays = newStreak,
                    streakFreezesOwned = freezesLeft,
                    highestUnlockedLevel = syncedLevel,
                    maxHearts = maxOf(100, existing.maxHearts),
                    hearts = existing.hearts.coerceIn(0, maxOf(100, existing.maxHearts)),
                    lessonsCompletedToday = 0,
                    xpToday = 0,
                    wordsLearnedToday = 0,
                    conversationsCompletedToday = 0,
                    listeningCompletedToday = 0,
                    speakingCompletedToday = 0,
                    mistakesReviewedToday = 0
                )
            )
        }
    }

    /**
     * Checks whether XP update crossed a level boundary and returns the new level number if leveled up.
     */
    private suspend fun awardXpAndCheckLevelUp(
        stats: LearnerStatsEntity,
        xpToAdd: Int,
        coinsToAdd: Int,
        heartsToAdd: Int
    ): Pair<LearnerStatsEntity, Int?> {
        val oldLevel = LevelSystem.currentLevelNumber(stats.totalXp)
        val newXp = (stats.totalXp + xpToAdd).coerceAtLeast(0)
        val newLevel = LevelSystem.currentLevelNumber(newXp)
        var levelBonusCoins = 0
        var levelBonusHearts = 0
        var leveledUpTo: Int? = null
        if (newLevel > oldLevel) {
            leveledUpTo = newLevel
            for (lvl in (oldLevel + 1)..newLevel) {
                val info = LevelSystem.allLevels[lvl - 1]
                levelBonusCoins += info.coinReward
                levelBonusHearts += info.heartReward
            }
            historyDao.insert(
                HistoryEntity(
                    titleBn = "লেভেল আপ! লেভেল $newLevel 🎉",
                    detail = "+$levelBonusCoins কয়েন • +$levelBonusHearts হার্ট বোনাস!",
                    skillArea = "Level",
                    xpDelta = 0
                )
            )
        }
        val maxH = stats.maxHearts.coerceAtLeast(100)
        val updated = stats.copy(
            totalXp = newXp,
            coins = (stats.coins + coinsToAdd + levelBonusCoins).coerceAtLeast(0),
            hearts = (stats.hearts + heartsToAdd + levelBonusHearts).coerceIn(0, maxH),
            maxHearts = maxH,
            highestUnlockedLevel = maxOf(stats.highestUnlockedLevel, newLevel)
        )
        return updated to leveledUpTo
    }

    suspend fun claimDailyReward(): Int? = economyMutex.withLock {
        val today = todayKey()
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        if (stats.dailyRewardClaimedDate == today) return@withLock null
        val newStreak = if (stats.lastActiveDate == yesterdayKey() || stats.streakDays == 0) stats.streakDays + 1 else stats.streakDays
        val (awarded, leveledUp) = awardXpAndCheckLevelUp(stats, xpToAdd = 25, coinsToAdd = 40, heartsToAdd = 10)
        statsDao.upsertStats(
            awarded.copy(
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + 25,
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
                detail = "+25 XP • +40 কয়েন • +10 হার্ট",
                skillArea = "Reward",
                xpDelta = 25
            )
        )
        leveledUp
    }

    suspend fun claimQuestReward(mission: DailyMission): Pair<Boolean, Int?> = economyMutex.withLock {
        if (mission.claimKey.isBlank() || mission.progress < mission.target) return@withLock false to null
        val existing = questClaimDao.getByKey(mission.claimKey)
        if (existing != null) return@withLock false to null
        val inserted = questClaimDao.insert(QuestClaimEntity(mission.claimKey))
        if (inserted == -1L) return@withLock false to null

        val today = todayKey()
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val (awarded, leveledUp) = awardXpAndCheckLevelUp(stats, mission.xpBonus, mission.coinBonus, heartsToAdd = 5)
        statsDao.upsertStats(
            awarded.copy(
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + mission.xpBonus,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + mission.xpBonus))
        historyDao.insert(
            HistoryEntity(
                titleBn = "মিশন সম্পন্ন: ${mission.titleBn}",
                detail = "+${mission.xpBonus} XP • +${mission.coinBonus} কয়েন",
                skillArea = "Quest",
                xpDelta = mission.xpBonus
            )
        )
        true to leveledUp
    }

    suspend fun completeLesson(
        lesson: LessonInfo,
        scorePercent: Int,
        correctCount: Int,
        wrongCount: Int
    ): Int? = economyMutex.withLock {
        val today = todayKey()
        val prev = progressDao.getById(lesson.id)
        val stars = starsForScore(scorePercent)
        val baseXp = if (prev == null) lesson.xpReward else (lesson.xpReward / 2).coerceAtLeast(15)
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val boostActive = stats.xpBoostLessonsRemaining > 0
        val xpBonus = if (boostActive) baseXp * 2 else baseXp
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

        val nextLessonIdx = allLessons.indexOfFirst { it.id == lesson.id } + 1
        val nextLessonId = allLessons.getOrNull(nextLessonIdx)?.id ?: lesson.id
        val wasFirstToday = stats.lastActiveDate != today || stats.xpToday == 0
        val newStreak = if (wasFirstToday && stats.streakDays == 0) 1 else stats.streakDays

        val (awarded, leveledUp) = awardXpAndCheckLevelUp(stats, xpBonus, coinBonus, heartBonus)
        statsDao.upsertStats(
            awarded.copy(
                starsTotal = stats.starsTotal + starDelta,
                streakDays = newStreak,
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xpBonus,
                lessonsCompletedToday = (if (stats.lastActiveDate == today) stats.lessonsCompletedToday else 0) + 1,
                wordsLearnedToday = (if (stats.lastActiveDate == today) stats.wordsLearnedToday else 0) + lesson.teachingCards.size.coerceAtLeast(2),
                xpBoostLessonsRemaining = if (boostActive) (stats.xpBoostLessonsRemaining - 1).coerceAtLeast(0) else 0,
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
                detail = "${lesson.titleEn} • $scorePercent% • $stars★" + if (boostActive) " (2x XP)" else "",
                skillArea = findModuleById(lesson.moduleId)?.skillArea ?: "General",
                xpDelta = xpBonus
            )
        )
        leveledUp
    }

    suspend fun recordSkillAttempt(skillTag: String, isCorrect: Boolean, heartPenalty: Int = 1) = economyMutex.withLock {
        val current = skillStatDao.getByTag(skillTag) ?: SkillStatEntity(skillTag = skillTag)
        skillStatDao.upsert(
            current.copy(
                correctCount = current.correctCount + if (isCorrect) 1 else 0,
                wrongCount = current.wrongCount + if (!isCorrect) 1 else 0
            )
        )
        if (!isCorrect && heartPenalty > 0) {
            val stats = statsDao.getStatsOnce() ?: return@withLock
            val nextHearts = (stats.hearts - heartPenalty).coerceAtLeast(0)
            statsDao.upsertStats(stats.copy(hearts = nextHearts))
        }
    }

    suspend fun recordGameReward(
        gameTitleBn: String,
        scorePercent: Int,
        xpReward: Int,
        coinReward: Int,
        heartEarn: Int = 3,
        isConversation: Boolean = false
    ): Int? = economyMutex.withLock {
        val today = todayKey()
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val newStreak = if (stats.streakDays == 0) 1 else stats.streakDays
        // Scale reward mildly by actual score to discourage farming 0% finishes
        val factor = when {
            scorePercent >= 70 -> 1.0f
            scorePercent >= 40 -> 0.7f
            else -> 0.35f
        }
        val actualXp = (xpReward * factor).toInt().coerceAtLeast(5)
        val actualCoins = (coinReward * factor).toInt().coerceAtLeast(3)
        val (awarded, leveledUp) = awardXpAndCheckLevelUp(stats, actualXp, actualCoins, heartEarn)
        statsDao.upsertStats(
            awarded.copy(
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + actualXp,
                streakDays = newStreak,
                gamesPlayedCount = stats.gamesPlayedCount + 1,
                conversationsCompletedToday = (if (stats.lastActiveDate == today) stats.conversationsCompletedToday else 0) + if (isConversation) 1 else 0,
                wordsLearnedToday = (if (stats.lastActiveDate == today) stats.wordsLearnedToday else 0) + 3,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + actualXp))
        historyDao.insert(
            HistoryEntity(
                titleBn = gameTitleBn,
                detail = "স্কোর $scorePercent% • +$actualCoins কয়েন",
                skillArea = if (isConversation) "Conversation" else "Game",
                xpDelta = actualXp
            )
        )
        leveledUp
    }

    suspend fun recordSpeakingPractice(phraseEn: String, scorePercent: Int): Int? = economyMutex.withLock {
        val today = todayKey()
        val xp = if (scorePercent >= 70) 15 else 10
        val coins = if (scorePercent >= 70) 12 else 6
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val newStreak = if (stats.streakDays == 0) 1 else stats.streakDays
        val (awarded, leveledUp) = awardXpAndCheckLevelUp(stats, xp, coins, heartsToAdd = 2)
        statsDao.upsertStats(
            awarded.copy(
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xp,
                streakDays = newStreak,
                speakingCompletedCount = stats.speakingCompletedCount + 1,
                speakingCompletedToday = (if (stats.lastActiveDate == today) stats.speakingCompletedToday else 0) + 1,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + xp))
        val currentSkill = skillStatDao.getByTag("Speaking") ?: SkillStatEntity("Speaking")
        skillStatDao.upsert(
            currentSkill.copy(
                correctCount = currentSkill.correctCount + if (scorePercent >= 60) 1 else 0,
                wrongCount = currentSkill.wrongCount + if (scorePercent < 60) 1 else 0
            )
        )
        historyDao.insert(
            HistoryEntity(
                titleBn = "স্পিকিং অনুশীলন",
                detail = "\"$phraseEn\" • +$coins কয়েন",
                skillArea = "Speaking",
                xpDelta = xp
            )
        )
        leveledUp
    }

    suspend fun recordListeningPractice(phraseEn: String, isCorrect: Boolean): Int? = economyMutex.withLock {
        val today = todayKey()
        val xp = if (isCorrect) 12 else 5
        val coins = if (isCorrect) 8 else 3
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val (awarded, leveledUp) = awardXpAndCheckLevelUp(stats, xp, coins, heartsToAdd = if (isCorrect) 2 else 0)
        statsDao.upsertStats(
            awarded.copy(
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xp,
                listeningCompletedCount = stats.listeningCompletedCount + 1,
                listeningCompletedToday = (if (stats.lastActiveDate == today) stats.listeningCompletedToday else 0) + 1,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + xp))
        val currentSkill = skillStatDao.getByTag("Listening") ?: SkillStatEntity("Listening")
        skillStatDao.upsert(
            currentSkill.copy(
                correctCount = currentSkill.correctCount + if (isCorrect) 1 else 0,
                wrongCount = currentSkill.wrongCount + if (!isCorrect) 1 else 0
            )
        )
        leveledUp
    }

    /**
     * Atomic Coin Shop purchase with balance guard and duplicate protection for non-consumable items.
     */
    suspend fun purchaseShopItem(itemId: String): ShopPurchaseResult = economyMutex.withLock {
        val item = ShopCatalog.findById(itemId)
            ?: return@withLock ShopPurchaseResult.Failed("পণ্যটি পাওয়া যায়নি।")
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = todayKey())
        val existingInv = shopInventoryDao.getById(item.id)

        if (!item.isConsumable && existingInv != null) {
            return@withLock ShopPurchaseResult.AlreadyOwned("তুমি এটি আগেই কিনেছো! নিচ থেকে ব্যবহার/ইকুইপ করো।")
        }
        if (item.id == "heart_refill" && stats.hearts >= stats.maxHearts.coerceAtLeast(100)) {
            return@withLock ShopPurchaseResult.Failed("তোমার হার্ট এখনই পূর্ণ (${stats.hearts})!")
        }
        if (stats.coins < item.costCoins) {
            return@withLock ShopPurchaseResult.InsufficientCoins(item.costCoins - stats.coins)
        }

        val newCoins = (stats.coins - item.costCoins).coerceAtLeast(0)
        var updatedStats = stats.copy(coins = newCoins)

        when (item.id) {
            "heart_refill" -> updatedStats = updatedStats.copy(hearts = updatedStats.maxHearts.coerceAtLeast(100))
            "lesson_hint" -> updatedStats = updatedStats.copy(lessonHintsOwned = updatedStats.lessonHintsOwned + 1)
            "streak_freeze" -> updatedStats = updatedStats.copy(streakFreezesOwned = updatedStats.streakFreezesOwned + 1)
            "xp_boost" -> updatedStats = updatedStats.copy(xpBoostLessonsRemaining = updatedStats.xpBoostLessonsRemaining + 3)
            else -> {
                val shouldAutoEquip = true
                when (item.category) {
                    ShopCategory.AVATARS -> updatedStats = updatedStats.copy(equippedAvatarId = item.id)
                    ShopCategory.THEMES -> updatedStats = updatedStats.copy(equippedThemeId = item.id)
                    ShopCategory.BADGES -> updatedStats = updatedStats.copy(equippedBadgeId = item.id)
                    ShopCategory.POWER_UPS -> Unit
                }
                shopInventoryDao.upsert(
                    ShopInventoryEntity(
                        itemId = item.id,
                        quantity = 1,
                        isEquipped = shouldAutoEquip,
                        purchasedAt = System.currentTimeMillis()
                    )
                )
            }
        }

        if (item.isConsumable) {
            shopInventoryDao.upsert(
                ShopInventoryEntity(
                    itemId = item.id,
                    quantity = (existingInv?.quantity ?: 0) + 1,
                    isEquipped = false,
                    purchasedAt = System.currentTimeMillis()
                )
            )
        }

        statsDao.upsertStats(updatedStats)
        purchaseHistoryDao.insert(
            PurchaseHistoryEntity(
                itemId = item.id,
                itemTitleBn = item.titleBn,
                costCoins = item.costCoins,
                purchasedAt = System.currentTimeMillis()
            )
        )
        historyDao.insert(
            HistoryEntity(
                titleBn = "শপ কেনাকাটা: ${item.titleBn}",
                detail = "-${item.costCoins} কয়েন",
                skillArea = "Shop",
                xpDelta = 0
            )
        )
        ShopPurchaseResult.Success("${item.titleBn} সফলভাবে নেওয়া হয়েছে!")
    }

    suspend fun toggleEquipShopItem(itemId: String) = economyMutex.withLock {
        val item = ShopCatalog.findById(itemId) ?: return@withLock
        if (item.isConsumable) return@withLock
        val inv = shopInventoryDao.getById(itemId) ?: return@withLock
        val stats = statsDao.getStatsOnce() ?: return@withLock

        val updated = when (item.category) {
            ShopCategory.AVATARS -> {
                val equip = stats.equippedAvatarId != itemId
                shopInventoryDao.upsert(inv.copy(isEquipped = equip))
                stats.copy(equippedAvatarId = if (equip) itemId else "default")
            }
            ShopCategory.THEMES -> {
                val equip = stats.equippedThemeId != itemId
                shopInventoryDao.upsert(inv.copy(isEquipped = equip))
                stats.copy(equippedThemeId = if (equip) itemId else "default")
            }
            ShopCategory.BADGES -> {
                val equip = stats.equippedBadgeId != itemId
                shopInventoryDao.upsert(inv.copy(isEquipped = equip))
                stats.copy(equippedBadgeId = if (equip) itemId else "")
            }
            ShopCategory.POWER_UPS -> stats
        }
        statsDao.upsertStats(updated)
    }

    suspend fun consumeLessonHint(): Boolean = economyMutex.withLock {
        val stats = statsDao.getStatsOnce() ?: return@withLock false
        if (stats.lessonHintsOwned <= 0) return@withLock false
        statsDao.upsertStats(stats.copy(lessonHintsOwned = stats.lessonHintsOwned - 1))
        true
    }

    suspend fun refillHearts() = economyMutex.withLock {
        val stats = statsDao.getStatsOnce() ?: return@withLock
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
            economyMutex.withLock {
                val today = todayKey()
                val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
                statsDao.upsertStats(
                    stats.copy(
                        wordsLearnedToday = (if (stats.lastActiveDate == today) stats.wordsLearnedToday else 0) + 1
                    )
                )
            }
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
        economyMutex.withLock {
            val today = todayKey()
            val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
            val (awarded, _) = awardXpAndCheckLevelUp(stats, xpToAdd = 6, coinsToAdd = 4, heartsToAdd = 1)
            statsDao.upsertStats(
                awarded.copy(
                    xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + 6,
                    wordsLearnedToday = (if (stats.lastActiveDate == today) stats.wordsLearnedToday else 0) + 1,
                    mistakesReviewedToday = (if (stats.lastActiveDate == today) stats.mistakesReviewedToday else 0) + 1,
                    lastActiveDate = today
                )
            )
            val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
            dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + 6))
            historyDao.insert(
                HistoryEntity(titleBn = "শব্দ রিভিউ: ${word.english}", detail = "Review • +4 কয়েন", skillArea = "Vocabulary", xpDelta = 6)
            )
        }
    }

    suspend fun addBonusXp(xp: Int, titleBn: String, coins: Int = 5, heartEarn: Int = 1): Int? = economyMutex.withLock {
        val today = todayKey()
        val stats = statsDao.getStatsOnce() ?: LearnerStatsEntity(lastActiveDate = today)
        val (awarded, leveledUp) = awardXpAndCheckLevelUp(stats, xp, coins, heartEarn)
        statsDao.upsertStats(
            awarded.copy(
                xpToday = (if (stats.lastActiveDate == today) stats.xpToday else 0) + xp,
                lastActiveDate = today
            )
        )
        val day = dailyActivityDao.getByDate(today) ?: DailyActivityEntity(dateKey = today)
        dailyActivityDao.upsert(day.copy(xpEarned = day.xpEarned + xp))
        historyDao.insert(HistoryEntity(titleBn = titleBn, detail = "Bonus • +$coins কয়েন", skillArea = "Bonus", xpDelta = xp))
        leveledUp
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

    suspend fun buildBackupPayload(): BackupPayload {
        return BackupPayload(
            stats = statsDao.getStatsOnce(),
            progress = progressDao.getAllOnce(),
            savedWords = savedWordDao.getAllOnce(),
            notes = noteDao.getAllOnce(),
            dailyActivity = dailyActivityDao.getAllOnce(),
            skills = skillStatDao.getAllOnce(),
            shopInventory = shopInventoryDao.getAllOnce(),
            purchaseHistory = purchaseHistoryDao.getAllOnce(),
            questClaims = questClaimDao.getAllOnce()
        )
    }

    suspend fun restoreBackupPayload(payload: BackupPayload) = economyMutex.withLock {
        payload.stats?.let { statsDao.upsertStats(it.copy(id = 1)) }
        payload.progress.forEach { progressDao.upsert(it) }
        payload.savedWords.forEach { savedWordDao.upsert(it) }
        payload.notes.forEach { noteDao.upsert(it) }
        payload.dailyActivity.forEach { dailyActivityDao.upsert(it) }
        payload.skills.forEach { skillStatDao.upsert(it) }
        payload.shopInventory.forEach { shopInventoryDao.upsert(it) }
        payload.purchaseHistory.forEach { purchaseHistoryDao.insert(it) }
        payload.questClaims.forEach { questClaimDao.insert(it) }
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
        fun currentWeekKey(): String {
            val cal = Calendar.getInstance()
            return "${cal.get(Calendar.YEAR)}-W${cal.get(Calendar.WEEK_OF_YEAR)}"
        }
    }
}
