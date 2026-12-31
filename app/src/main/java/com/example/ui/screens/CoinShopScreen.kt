package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.ShopCatalog
import com.example.data.curriculum.ShopCategory
import com.example.data.curriculum.ShopItem
import com.example.data.local.LearnerStatsEntity
import com.example.data.local.PurchaseHistoryEntity
import com.example.data.local.ShopInventoryEntity
import com.example.ui.theme.GameCoral
import com.example.ui.theme.GameGold
import com.example.ui.theme.GameGoldDark
import com.example.ui.theme.GameGoldSoft
import com.example.ui.theme.GameLavender
import com.example.ui.theme.GameMintDark
import com.example.ui.theme.GameMintSoft
import com.example.ui.theme.GameOrange
import com.example.ui.theme.GamePurple
import com.example.ui.theme.GamePurpleDark
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CoinShopScreen(
    stats: LearnerStatsEntity,
    inventory: List<ShopInventoryEntity>,
    purchaseHistory: List<PurchaseHistoryEntity>,
    feedbackMessage: String?,
    onClearFeedback: () -> Unit,
    onPurchaseItem: (String) -> Unit,
    onToggleEquip: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    // 0=Shop, 1=Owned/Inventory, 2=History
    var tabIndex by remember { mutableIntStateOf(0) }
    var selectedCategory by remember { mutableStateOf<ShopCategory?>(null) }
    var confirmItem by remember { mutableStateOf<ShopItem?>(null) }

    val invMap = remember(inventory) { inventory.associateBy { it.itemId } }
    val filteredItems = remember(selectedCategory) {
        if (selectedCategory == null) ShopCatalog.items
        else ShopCatalog.items.filter { it.category == selectedCategory }
    }
    val ownedCosmetics = remember(inventory) {
        inventory.mapNotNull { inv ->
            val item = ShopCatalog.findById(inv.itemId)
            if (item != null && !item.isConsumable) item to inv else null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("coin_shop_back")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = "কয়েন শপ",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = GameGoldSoft,
                border = BorderStroke(1.5.dp, GameGold),
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.MonetizationOn, contentDescription = "Coins", tint = GameGoldDark, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "${stats.coins}",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = GameGoldDark
                    )
                }
            }
        }

        // Owned Boosts Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.linearGradient(listOf(GamePurple, GameOrange)))
                .padding(14.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "শুধু গেম ও পাঠে অর্জিত কয়েন দিয়ে কেনাকাটা (কোনো আসল টাকা নয়)",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PowerPill("❤️ ${stats.hearts}", Modifier.weight(1f))
                    PowerPill("💡 ${stats.lessonHintsOwned}", Modifier.weight(1f))
                    PowerPill("❄️ ${stats.streakFreezesOwned}", Modifier.weight(1f))
                    PowerPill("⚡ ${stats.xpBoostLessonsRemaining}", Modifier.weight(1f))
                }
            }
        }

        if (!feedbackMessage.isNullOrBlank()) {
            Surface(
                onClick = onClearFeedback,
                shape = RoundedCornerShape(14.dp),
                color = GameMintSoft,
                border = BorderStroke(1.dp, GameMintDark.copy(alpha = 0.35f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = feedbackMessage,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = GameMintDark,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                )
            }
        }

        // Sub-tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("দোকান", "আমার জিনিস", "হিস্ট্রি").forEachIndexed { idx, label ->
                FilterChip(
                    selected = tabIndex == idx,
                    onClick = { tabIndex = idx },
                    label = { Text(label) },
                    modifier = Modifier.testTag("shop_tab_$idx")
                )
            }
        }

        when (tabIndex) {
            0 -> {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("সবগুলো") }
                        )
                    }
                    items(ShopCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat.labelBn) }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredItems, key = { it.id }) { item ->
                        val inv = invMap[item.id]
                        val ownedUnique = !item.isConsumable && inv != null
                        val isEquipped = when (item.category) {
                            ShopCategory.AVATARS -> stats.equippedAvatarId == item.id
                            ShopCategory.THEMES -> stats.equippedThemeId == item.id
                            ShopCategory.BADGES -> stats.equippedBadgeId == item.id
                            ShopCategory.POWER_UPS -> false
                        }
                        ShopItemCard(
                            item = item,
                            canAfford = stats.coins >= item.costCoins,
                            ownedUnique = ownedUnique,
                            isEquipped = isEquipped,
                            onBuyClick = { confirmItem = item },
                            onToggleEquip = { onToggleEquip(item.id) }
                        )
                    }
                    item { Spacer(Modifier.height(12.dp)) }
                }
            }

            1 -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = GameLavender,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("ব্যবহারযোগ্য পাওয়ার-আপ", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = GamePurpleDark)
                                Text("• লেসন হিন্ট: ${stats.lessonHintsOwned}টি", style = MaterialTheme.typography.bodySmall)
                                Text("• স্ট্রিক ফ্রিজ: ${stats.streakFreezesOwned}টি", style = MaterialTheme.typography.bodySmall)
                                Text("• ২x XP বুস্ট বাকি: ${stats.xpBoostLessonsRemaining}টি পাঠ", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    if (ownedCosmetics.isEmpty()) {
                        item {
                            Text(
                                text = "এখনো কোনো অ্যাভাটার, থিম বা ব্যাজ কেনা হয়নি। কয়েন জমিয়ে দোকান থেকে নাও!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    } else {
                        items(ownedCosmetics, key = { it.first.id }) { (item, _) ->
                            val isEquipped = when (item.category) {
                                ShopCategory.AVATARS -> stats.equippedAvatarId == item.id
                                ShopCategory.THEMES -> stats.equippedThemeId == item.id
                                ShopCategory.BADGES -> stats.equippedBadgeId == item.id
                                ShopCategory.POWER_UPS -> false
                            }
                            ShopItemCard(
                                item = item,
                                canAfford = true,
                                ownedUnique = true,
                                isEquipped = isEquipped,
                                onBuyClick = {},
                                onToggleEquip = { onToggleEquip(item.id) }
                            )
                        }
                    }
                }
            }

            else -> {
                val dateFmt = remember { SimpleDateFormat("dd MMM, hh:mm a", Locale.US) }
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (purchaseHistory.isEmpty()) {
                        item {
                            Text(
                                text = "এখনো কোনো কেনাকাটার রেকর্ড নেই।",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    } else {
                        items(purchaseHistory, key = { it.id }) { entry ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(entry.itemTitleBn, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                        Text(
                                            text = dateFmt.format(Date(entry.purchasedAt)),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text(
                                        text = "-${entry.costCoins} কয়েন",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = GameCoral
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    confirmItem?.let { item ->
        AlertDialog(
            onDismissRequest = { confirmItem = null },
            title = { Text("কিনতে চাও?") },
            text = {
                Text("${item.titleBn}\nমূল্য: ${item.costCoins} কয়েন\n${item.descriptionBn}\n\nবর্তমান কয়েন: ${stats.coins}")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onPurchaseItem(item.id)
                        confirmItem = null
                    },
                    enabled = stats.coins >= item.costCoins,
                    modifier = Modifier.testTag("confirm_shop_purchase")
                ) {
                    Text("নিশ্চিত করো")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmItem = null }) {
                    Text("বাতিল")
                }
            }
        )
    }
}

@Composable
private fun PowerPill(label: String, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White.copy(alpha = 0.22f),
        modifier = modifier
    ) {
        Box(modifier = Modifier.padding(vertical = 6.dp), contentAlignment = Alignment.Center) {
            Text(label, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = Color.White)
        }
    }
}

@Composable
private fun ShopItemCard(
    item: ShopItem,
    canAfford: Boolean,
    ownedUnique: Boolean,
    isEquipped: Boolean,
    onBuyClick: () -> Unit,
    onToggleEquip: () -> Unit
) {
    val accent = Color(item.accentHex)
    val icon: ImageVector = when (item.iconKey) {
        "heart" -> Icons.Rounded.Favorite
        "hint" -> Icons.Rounded.Lightbulb
        "freeze" -> Icons.Rounded.AcUnit
        "boost" -> Icons.Rounded.Bolt
        "crown" -> Icons.Rounded.WorkspacePremium
        "fuel" -> Icons.Rounded.LocalGasStation
        "star" -> Icons.Rounded.Star
        "palette" -> Icons.Rounded.Palette
        "trophy" -> Icons.Rounded.EmojiEvents
        else -> Icons.Rounded.CheckCircle
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(if (isEquipped) 2.dp else 1.dp, if (isEquipped) GameMintDark else MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().testTag("shop_item_${item.id}")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = item.titleEn, tint = accent, modifier = Modifier.size(26.dp))
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(item.titleBn, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                Text(item.descriptionBn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            if (ownedUnique) {
                if (isEquipped) {
                    OutlinedButton(onClick = onToggleEquip, shape = RoundedCornerShape(50)) {
                        Text("খুলে রাখো", maxLines = 1)
                    }
                } else {
                    Button(
                        onClick = onToggleEquip,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = GameMintDark)
                    ) {
                        Text("সাজাও", maxLines = 1)
                    }
                }
            } else {
                Button(
                    onClick = onBuyClick,
                    enabled = canAfford,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = if (canAfford) GamePurple else MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Icon(Icons.Rounded.MonetizationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("${item.costCoins}", fontWeight = FontWeight.Bold, maxLines = 1)
                }
            }
        }
    }
}
