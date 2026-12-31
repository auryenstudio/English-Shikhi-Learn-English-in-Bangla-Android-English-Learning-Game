package com.example.data.curriculum

data class LevelTier(
    val id: String,
    val nameEn: String,
    val nameBn: String,
    val startLevel: Int,
    val endLevel: Int
)

data class LevelInfo(
    val number: Int,
    val tier: LevelTier,
    val titleEn: String,
    val titleBn: String,
    val requiredXp: Int,
    val objectiveBn: String,
    val linkedModuleId: Int,
    val coinReward: Int,
    val heartReward: Int
)

/**
 * AR.7.0.7 Real 100-Level Progression System.
 * Levels unlock strictly based on actual earned XP — never auto-unlocked.
 * - Levels 1–25: Beginner (শুরু)
 * - Levels 26–50: Elementary (প্রাথমিক)
 * - Levels 51–75: Intermediate (মধ্যম)
 * - Levels 76–100: Advanced (দক্ষ)
 */
object LevelSystem {

    val TIER_BEGINNER = LevelTier("beginner", "Beginner", "শুরু লেভেল", 1, 25)
    val TIER_ELEMENTARY = LevelTier("elementary", "Elementary", "প্রাথমিক লেভেল", 26, 50)
    val TIER_INTERMEDIATE = LevelTier("intermediate", "Intermediate", "মধ্যম লেভেল", 51, 75)
    val TIER_ADVANCED = LevelTier("advanced", "Advanced", "দক্ষ লেভেল", 76, 100)

    val allTiers: List<LevelTier> = listOf(
        TIER_BEGINNER, TIER_ELEMENTARY, TIER_INTERMEDIATE, TIER_ADVANCED
    )

    private val beginnerTitles = listOf(
        "First Greeting" to "প্রথম সালাম ও পরিচয়",
        "Daily Words" to "দৈনন্দিন শব্দভান্ডার",
        "Numbers & Time" to "সংখ্যা ও সময়",
        "Yes & No Fluency" to "সহজ প্রশ্ন-উত্তর",
        "Family Talk" to "পরিবার নিয়ে কথা"
    )
    private val elementaryTitles = listOf(
        "Shop Counter" to "দোকানের কথোপকথন",
        "Fuel Basics" to "পেট্রল পাম্পের শুরু",
        "Directions Pro" to "পথ নির্দেশনা",
        "Food & Order" to "খাবার ও অর্ডার",
        "Polite Requests" to "ভদ্রভাবে চাওয়া"
    )
    private val intermediateTitles = listOf(
        "Customer Care" to "ক্রেতা সেবা দক্ষতা",
        "Station Shift" to "পেট্রল স্টেশন শিফট",
        "Workplace Safety" to "কাজের নিরাপত্তা",
        "Travel & Airport" to "ভ্রমণ ও এয়ারপোর্ট",
        "Problem Solving" to "সমস্যার সমাধান"
    )
    private val advancedTitles = listOf(
        "Smooth Dialogue" to "স্বাভাবিক কথোপকথন",
        "Shift Leader" to "শিফট লিডার ইংরেজি",
        "Middle East Pro" to "মধ্যপ্রাচ্যে দক্ষতা",
        "Interview Ready" to "ইন্টারভিউ প্রস্তুতি",
        "English Master" to "ইংরেজি মাস্টার"
    )

    private val beginnerObjectives = listOf(
        "সহজ শুভেচ্ছা ও নিজের পরিচয় বলো",
        "১০টি নতুন দৈনন্দিন শব্দ আয়ত্ত করো",
        "ছোট ইংরেজি বাক্য শুনে অর্থ বোঝো",
        "ভুল ছাড়াই ৫টি বাক্য সাজাও",
        "প্রতিদিনের ছোট প্রশ্নের উত্তর দাও"
    )
    private val elementaryObjectives = listOf(
        "দাম, সংখ্যা ও পেমেন্ট নিয়ে কথা বলো",
        "দোকান ও পাম্পে ক্রেতার কথা বোঝো",
        "রাস্তা ও দিকনির্দেশনা স্পষ্ট করে বলো",
        "খাবার অর্ডার ও ছোট অনুরোধ করো",
        "মাইকে স্পষ্টভাবে বাক্য বলার চেষ্টা করো"
    )
    private val intermediateObjectives = listOf(
        "পেট্রল ও ডিজেল সেবায় দ্রুত সাড়া দাও",
        "কাস্টমারের অভিযোগ শান্তভাবে সামলাও",
        "নিরাপত্তা নির্দেশনা বুঝে কাজ করো",
        "এয়ারপোর্ট ও হোটেলে আত্মবিশ্বাসে কথা বলো",
        "ম্যানেজারের সাথে স্পষ্টভাবে সমস্যা জানাও"
    )
    private val advancedObjectives = listOf(
        "স্বাভাবিক গতিতে দীর্ঘ সংলাপ বুঝো",
        "চাকরির ইন্টারভিউয়ে গুছিয়ে উত্তর দাও",
        "নতুন সহকর্মীদের ইংরেজিতে নির্দেশনা দাও",
        "সব ধরনের বাস্তব পরিস্থিতিতে কথা বলো",
        "১০০ লেভেলের পূর্ণ দক্ষতা অর্জন করো!"
    )

    /**
     * Progressive cumulative XP required to reach [level] (1..100).
     * Level 1 = 0 XP, Level 2 = 60 XP, Level 25 = 2,940 XP,
     * Level 50 = 10,715 XP, Level 75 = 25,090 XP, Level 100 = 46,790 XP.
     */
    fun requiredXpForLevel(level: Int): Int {
        val target = level.coerceIn(1, 100)
        var xp = 0
        for (lvl in 2..target) {
            xp += when {
                lvl <= 10 -> 60 + (lvl - 2) * 10
                lvl <= 25 -> 140 + (lvl - 11) * 12
                lvl <= 50 -> 240 + (lvl - 26) * 18
                lvl <= 75 -> 430 + (lvl - 51) * 20
                else -> 650 + (lvl - 76) * 25
            }
        }
        return xp
    }

    val allLevels: List<LevelInfo> = (1..100).map { lvl ->
        val tier = when {
            lvl <= 25 -> TIER_BEGINNER
            lvl <= 50 -> TIER_ELEMENTARY
            lvl <= 75 -> TIER_INTERMEDIATE
            else -> TIER_ADVANCED
        }
        val titleList = when (tier) {
            TIER_BEGINNER -> beginnerTitles
            TIER_ELEMENTARY -> elementaryTitles
            TIER_INTERMEDIATE -> intermediateTitles
            else -> advancedTitles
        }
        val objList = when (tier) {
            TIER_BEGINNER -> beginnerObjectives
            TIER_ELEMENTARY -> elementaryObjectives
            TIER_INTERMEDIATE -> intermediateObjectives
            else -> advancedObjectives
        }
        val (en, bn) = titleList[(lvl - 1) % titleList.size]
        val objective = objList[(lvl - 1) % objList.size]
        val linkedModule = when {
            lvl <= 15 -> ((lvl - 1) % 6) + 1
            lvl <= 35 -> 7 + ((lvl - 16) % 6)
            lvl <= 60 -> if (lvl % 2 == 0) 16 else 17
            else -> 13 + ((lvl - 61) % 5)
        }.coerceIn(1, 17)
        val coins = when {
            lvl % 25 == 0 -> 120
            lvl % 10 == 0 -> 60
            lvl % 5 == 0 -> 35
            else -> 15
        }
        val hearts = if (lvl % 5 == 0) 15 else 5

        LevelInfo(
            number = lvl,
            tier = tier,
            titleEn = "$en $lvl",
            titleBn = "$bn (লেভেল $lvl)",
            requiredXp = requiredXpForLevel(lvl),
            objectiveBn = objective,
            linkedModuleId = linkedModule,
            coinReward = coins,
            heartReward = hearts
        )
    }

    fun currentLevelNumber(totalXp: Int): Int {
        val safeXp = totalXp.coerceAtLeast(0)
        var level = 1
        for (info in allLevels) {
            if (safeXp >= info.requiredXp) level = info.number else break
        }
        return level
    }

    fun currentLevelInfo(totalXp: Int): LevelInfo {
        return allLevels[currentLevelNumber(totalXp) - 1]
    }

    fun nextLevelInfo(totalXp: Int): LevelInfo? {
        val cur = currentLevelNumber(totalXp)
        return if (cur < 100) allLevels[cur] else null
    }

    fun levelProgressFraction(totalXp: Int): Float {
        val safeXp = totalXp.coerceAtLeast(0)
        val cur = currentLevelInfo(safeXp)
        val next = nextLevelInfo(safeXp) ?: return 1f
        val span = (next.requiredXp - cur.requiredXp).coerceAtLeast(1)
        return ((safeXp - cur.requiredXp).toFloat() / span).coerceIn(0f, 1f)
    }

    fun levelDisplayName(totalXp: Int): String {
        val info = currentLevelInfo(totalXp)
        return "Level ${info.number} • ${info.tier.nameEn}"
    }
}
