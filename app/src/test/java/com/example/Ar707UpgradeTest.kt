package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.ConversationCatalog
import com.example.data.curriculum.CourseCatalogA
import com.example.data.curriculum.LessonActivityEngine
import com.example.data.curriculum.LevelSystem
import com.example.data.curriculum.ShopCatalog
import com.example.data.curriculum.VocabDatabase
import com.example.data.local.EnglishShikhiDatabase
import com.example.data.local.LearnerStatsEntity
import com.example.data.local.UpdateChecker
import com.example.data.model.ShopPurchaseResult
import com.example.data.repository.LearningRepository
import com.example.ui.screens.GameMode
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class Ar707UpgradeTest {

    private lateinit var db: EnglishShikhiDatabase
    private lateinit var repo: LearningRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, EnglishShikhiDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repo = LearningRepository(
            statsDao = db.learnerStatsDao(),
            progressDao = db.lessonProgressDao(),
            savedWordDao = db.savedWordDao(),
            noteDao = db.noteDao(),
            historyDao = db.historyDao(),
            dailyActivityDao = db.dailyActivityDao(),
            chatMessageDao = db.chatMessageDao(),
            skillStatDao = db.skillStatDao(),
            shopInventoryDao = db.shopInventoryDao(),
            purchaseHistoryDao = db.purchaseHistoryDao(),
            questClaimDao = db.questClaimDao()
        )
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun updateChecker_reportsAr707IdentityAndComparesVersionCode() {
        assertEquals("AR.7.0.7", UpdateChecker.CURRENT_VERSION_NAME)
        assertEquals(707, UpdateChecker.CURRENT_VERSION_CODE)
        assertEquals("AR707", UpdateChecker.CURRENT_RELEASE_ID)
        assertTrue(UpdateChecker.isNewerVersionCode(708, 707))
        assertFalse(UpdateChecker.isNewerVersionCode(707, 707))
        assertFalse(UpdateChecker.isNewerVersionCode(606, 707))
    }

    @Test
    fun levelSystem_has100MonotonicLevelsAcross4Tiers() {
        assertEquals(100, LevelSystem.allLevels.size)
        assertEquals(LevelSystem.TIER_BEGINNER, LevelSystem.allLevels[0].tier)
        assertEquals(LevelSystem.TIER_BEGINNER, LevelSystem.allLevels[24].tier)
        assertEquals(LevelSystem.TIER_ELEMENTARY, LevelSystem.allLevels[25].tier)
        assertEquals(LevelSystem.TIER_ELEMENTARY, LevelSystem.allLevels[49].tier)
        assertEquals(LevelSystem.TIER_INTERMEDIATE, LevelSystem.allLevels[50].tier)
        assertEquals(LevelSystem.TIER_INTERMEDIATE, LevelSystem.allLevels[74].tier)
        assertEquals(LevelSystem.TIER_ADVANCED, LevelSystem.allLevels[75].tier)
        assertEquals(LevelSystem.TIER_ADVANCED, LevelSystem.allLevels[99].tier)

        assertEquals(0, LevelSystem.requiredXpForLevel(1))
        for (i in 1 until 100) {
            assertTrue(
                "Level ${i + 1} XP must exceed level $i XP",
                LevelSystem.allLevels[i].requiredXp > LevelSystem.allLevels[i - 1].requiredXp
            )
        }
        assertEquals(1, LevelSystem.currentLevelNumber(0))
        assertEquals(2, LevelSystem.currentLevelNumber(LevelSystem.requiredXpForLevel(2)))
        assertEquals(100, LevelSystem.currentLevelNumber(999_999))
    }

    @Test
    fun shopCatalog_hasRequestedPrices() {
        assertEquals(100, ShopCatalog.findById("heart_refill")?.costCoins)
        assertEquals(30, ShopCatalog.findById("lesson_hint")?.costCoins)
        assertEquals(150, ShopCatalog.findById("streak_freeze")?.costCoins)
        assertEquals(200, ShopCatalog.findById("xp_boost")?.costCoins)
        assertEquals(250, ShopCatalog.findById("avatar_crown")?.costCoins)
        assertEquals(300, ShopCatalog.findById("theme_sunrise")?.costCoins)
        assertEquals(500, ShopCatalog.findById("badge_middle_east_pro")?.costCoins)
    }

    @Test
    fun coinShop_enforcesBalanceDuplicateProtectionAndEquipToggle() = runBlocking {
        db.learnerStatsDao().upsertStats(
            LearnerStatsEntity(id = 1, coins = 320, hearts = 70, maxHearts = 100, lastActiveDate = LearningRepository.todayKey())
        )

        // Cannot afford 500-coin badge
        val tooExpensive = repo.purchaseShopItem("badge_middle_east_pro")
        assertTrue(tooExpensive is ShopPurchaseResult.InsufficientCoins)
        assertEquals(320, db.learnerStatsDao().getStatsOnce()!!.coins)

        // Buy theme (300 coins -> 20 left)
        val boughtTheme = repo.purchaseShopItem("theme_sunrise")
        assertTrue(boughtTheme is ShopPurchaseResult.Success)
        val afterTheme = db.learnerStatsDao().getStatsOnce()!!
        assertEquals(20, afterTheme.coins)
        assertEquals("theme_sunrise", afterTheme.equippedThemeId)

        // Duplicate purchase blocked
        val duplicate = repo.purchaseShopItem("theme_sunrise")
        assertTrue(duplicate is ShopPurchaseResult.AlreadyOwned)

        // Unequip and re-equip theme
        repo.toggleEquipShopItem("theme_sunrise")
        assertEquals("default", db.learnerStatsDao().getStatsOnce()!!.equippedThemeId)
        repo.toggleEquipShopItem("theme_sunrise")
        assertEquals("theme_sunrise", db.learnerStatsDao().getStatsOnce()!!.equippedThemeId)

        // Purchase history recorded exactly once
        assertEquals(1, db.purchaseHistoryDao().getAllOnce().size)
    }

    @Test
    fun quests_preventDuplicateClaimsAndLessonGenerates15Activities() = runBlocking {
        db.learnerStatsDao().upsertStats(
            LearnerStatsEntity(
                id = 1,
                coins = 0,
                totalXp = 0,
                lessonsCompletedToday = 1,
                lastActiveDate = LearningRepository.todayKey()
            )
        )
        val missions = repo.computeDailyAndWeeklyMissions(
            stats = db.learnerStatsDao().getStatsOnce()!!,
            dailyGoalXp = 50,
            dailyActivity = emptyList(),
            claimedKeys = emptySet()
        )
        val lessonMission = missions.first { it.id == "dm_lesson" }
        val (firstClaim, _) = repo.claimQuestReward(lessonMission)
        val (secondClaim, _) = repo.claimQuestReward(lessonMission)
        assertTrue(firstClaim)
        assertFalse("Duplicate quest claim must be blocked", secondClaim)
        assertEquals(lessonMission.coinBonus, db.learnerStatsDao().getStatsOnce()!!.coins)

        val sampleLesson = CourseCatalogA.modules.first().lessons.first()
        val exercises = LessonActivityEngine.buildFifteenActivities(sampleLesson)
        assertEquals(15, exercises.size)
        assertEquals(12, GameMode.entries.size)
        assertTrue(ConversationCatalog.allPrompts.size >= 20)
    }

    @Test
    fun vocabDatabase_loadsCleanUniqueAr7EntriesAcross30Topics() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val words = VocabDatabase.ensureLoaded(context)
        assertEquals(839, words.size)
        assertEquals(words.size, words.map { it.english.lowercase() }.toSet().size)
        assertEquals(30, words.map { it.category }.toSet().size)

        val brokenRegex = Regex("আমি পারি:|আমি দরকার:|অবশ্যই করতে হবে:|—|\\(আমার")
        val broken = words.count { brokenRegex.containsMatchIn(it.banglaMeaning) || brokenRegex.containsMatchIn(it.exampleBn) }
        assertEquals(0, broken)
    }
}
