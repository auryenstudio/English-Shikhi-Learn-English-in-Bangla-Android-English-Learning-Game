package com.example.data.curriculum

enum class ShopCategory(val labelBn: String) {
    POWER_UPS("পাওয়ার-আপ"),
    AVATARS("অ্যাভাটার"),
    THEMES("থিম"),
    BADGES("বিশেষ ব্যাজ")
}

data class ShopItem(
    val id: String,
    val titleEn: String,
    val titleBn: String,
    val descriptionBn: String,
    val costCoins: Int,
    val category: ShopCategory,
    val isConsumable: Boolean,
    val iconKey: String,
    val accentHex: Long
)

/**
 * AR.7.0.7 Coin Shop Catalog — 100% in-app earned coins, zero real-money purchases.
 * Exact requested prices:
 * - Heart refill: 100 coins
 * - Lesson hint: 30 coins
 * - Streak freeze: 150 coins
 * - XP boost: 200 coins
 * - Avatar items: 250 coins
 * - Themes: 300 coins
 * - Special badge: 500 coins
 */
object ShopCatalog {

    val items: List<ShopItem> = listOf(
        // Consumable Power-Ups
        ShopItem(
            id = "heart_refill",
            titleEn = "Heart Refill",
            titleBn = "হার্ট রিফিল (১০০%)",
            descriptionBn = "তোমার সব হার্ট সাথে সাথে ১০০ করে দাও!",
            costCoins = 100,
            category = ShopCategory.POWER_UPS,
            isConsumable = true,
            iconKey = "heart",
            accentHex = 0xFFFF5E73
        ),
        ShopItem(
            id = "lesson_hint",
            titleEn = "Lesson Hint",
            titleBn = "লেসন হিন্ট (১টি)",
            descriptionBn = "কঠিন প্রশ্নে সঠিক উত্তরের সহজ বাংলা ইঙ্গিত পাও।",
            costCoins = 30,
            category = ShopCategory.POWER_UPS,
            isConsumable = true,
            iconKey = "hint",
            accentHex = 0xFFFFC226
        ),
        ShopItem(
            id = "streak_freeze",
            titleEn = "Streak Freeze",
            titleBn = "স্ট্রিক ফ্রিজ (১ দিন)",
            descriptionBn = "একদিন মিস করলেও তোমার দৈনিক স্ট্রিক বাঁচিয়ে রাখবে!",
            costCoins = 150,
            category = ShopCategory.POWER_UPS,
            isConsumable = true,
            iconKey = "freeze",
            accentHex = 0xFF38BDF8
        ),
        ShopItem(
            id = "xp_boost",
            titleEn = "2x XP Boost",
            titleBn = "২x XP বুস্ট (৩টি পাঠ)",
            descriptionBn = "পরবর্তী ৩টি পাঠে দ্বিগুণ XP অর্জন করো!",
            costCoins = 200,
            category = ShopCategory.POWER_UPS,
            isConsumable = true,
            iconKey = "boost",
            accentHex = 0xFFFF7A29
        ),

        // Avatar Items (Unique — duplicate purchase blocked, equip/unequip)
        ShopItem(
            id = "avatar_crown",
            titleEn = "Golden Crown",
            titleBn = "গোল্ডেন ক্রাউন",
            descriptionBn = "রবিনের প্রোফাইলে রাজকীয় সোনার মুকুট সাজাও।",
            costCoins = 250,
            category = ShopCategory.AVATARS,
            isConsumable = false,
            iconKey = "crown",
            accentHex = 0xFFFFB703
        ),
        ShopItem(
            id = "avatar_petrol_hero",
            titleEn = "Petrol Hero Cap",
            titleBn = "পেট্রল হিরো ক্যাপ",
            descriptionBn = "পেট্রল স্টেশন চ্যাম্পিয়ন লুক!",
            costCoins = 250,
            category = ShopCategory.AVATARS,
            isConsumable = false,
            iconKey = "fuel",
            accentHex = 0xFFFF7A29
        ),
        ShopItem(
            id = "avatar_star_learner",
            titleEn = "Star Scholar",
            titleBn = "স্টার স্কলার",
            descriptionBn = "উজ্জ্বল তারকা ফ্রেমে নিজের প্রোফাইল সাজাও।",
            costCoins = 250,
            category = ShopCategory.AVATARS,
            isConsumable = false,
            iconKey = "star",
            accentHex = 0xFF7B3FE4
        ),

        // App Themes (Unique — actually updates the live app color palette!)
        ShopItem(
            id = "theme_sunrise",
            titleEn = "Royal Sunrise",
            titleBn = "রয়েল সানরাইজ থিম",
            descriptionBn = "সোনালি কমলা ও উজ্জ্বল বেগুনি গেম থিম।",
            costCoins = 300,
            category = ShopCategory.THEMES,
            isConsumable = false,
            iconKey = "palette",
            accentHex = 0xFFFF8800
        ),
        ShopItem(
            id = "theme_mint",
            titleEn = "Mint Breeze",
            titleBn = "মিন্ট ব্রিজ থিম",
            descriptionBn = "সতেজ সবুজ ও শান্ত ক্রিম রঙের থিম।",
            costCoins = 300,
            category = ShopCategory.THEMES,
            isConsumable = false,
            iconKey = "palette",
            accentHex = 0xFF14B88A
        ),
        ShopItem(
            id = "theme_coral",
            titleEn = "Sunset Coral",
            titleBn = "সানসেট কোরাল থিম",
            descriptionBn = "রঙিন কোরাল ও গোলাপি প্রিমিয়াম থিম।",
            costCoins = 300,
            category = ShopCategory.THEMES,
            isConsumable = false,
            iconKey = "palette",
            accentHex = 0xFFFF5E73
        ),

        // Special Badges (Unique — duplicate purchase blocked, equip/unequip)
        ShopItem(
            id = "badge_middle_east_pro",
            titleEn = "Middle East Pro",
            titleBn = "মধ্যপ্রাচ্য প্রো ব্যাজ",
            descriptionBn = "প্রোফাইলে বিশেষ সম্মানসূচক ব্যাজ দেখাও!",
            costCoins = 500,
            category = ShopCategory.BADGES,
            isConsumable = false,
            iconKey = "badge",
            accentHex = 0xFF9333EA
        ),
        ShopItem(
            id = "badge_golden_scholar",
            titleEn = "Golden Scholar",
            titleBn = "গোল্ডেন স্কলার ব্যাজ",
            descriptionBn = "পরিশ্রমী শিক্ষার্থীদের সেরা সোনার ব্যাজ!",
            costCoins = 500,
            category = ShopCategory.BADGES,
            isConsumable = false,
            iconKey = "trophy",
            accentHex = 0xFFD97706
        )
    )

    fun findById(id: String): ShopItem? = items.firstOrNull { it.id == id }
}
