package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.LessonInfo
import com.example.data.repository.LearningRepository
import com.example.ui.MainUiState
import com.example.ui.components.AriyanAvatar
import com.example.ui.components.ProgressRing
import com.example.ui.theme.GameCoral
import com.example.ui.theme.GameCoralDark
import com.example.ui.theme.GameCoralSoft
import com.example.ui.theme.GameGold
import com.example.ui.theme.GameGoldDark
import com.example.ui.theme.GameGoldSoft
import com.example.ui.theme.GameLavender
import com.example.ui.theme.GameMint
import com.example.ui.theme.GameMintDark
import com.example.ui.theme.GameMintSoft
import com.example.ui.theme.GameOrange
import com.example.ui.theme.GameOrangeDark
import com.example.ui.theme.GameOrangeSoft
import com.example.ui.theme.GamePinkSoft
import com.example.ui.theme.GamePurple
import com.example.ui.theme.GamePurpleDark

@Composable
fun DashboardScreen(
    state: MainUiState,
    vocabCount: Int,
    onContinueLesson: (LessonInfo) -> Unit,
    onClaimDailyReward: () -> Unit = {},
    onOpenCoinShop: () -> Unit = {},
    onOpenLevelMap: () -> Unit = {},
    onOpenPetrolStation: () -> Unit,
    onOpenShopEnglish: () -> Unit,
    onOpenGames: () -> Unit = {},
    onOpenSpeaking: () -> Unit,
    onOpenVocab: () -> Unit,
    onOpenCoach: () -> Unit
) {
    val allLessons = state.modules.flatMap { it.lessons }
    val continueLesson = allLessons.firstOrNull { it.id == state.stats.lastLessonId }
        ?: allLessons.firstOrNull()

    val dailyGoal = state.preferences.dailyGoalXp.coerceAtLeast(1)
    val goalFraction = (state.stats.xpToday.toFloat() / dailyGoal).coerceIn(0f, 1f)
    val goalPercent = (goalFraction * 100).toInt()
    val dailyRewardAvailable = state.stats.dailyRewardClaimedDate != LearningRepository.todayKey()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(GameLavender.copy(alpha = 0.5f), MaterialTheme.colorScheme.background, GamePinkSoft.copy(alpha = 0.35f))
                )
            ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Friendly Game Greeting
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "রবিন, আজ কী শিখবে?",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${state.levelName} • লেভেল ম্যাপ দেখো ›",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = GamePurple,
                        modifier = Modifier.clickable(onClick = onOpenLevelMap).testTag("home_level_map_link")
                    )
                }
                AriyanAvatar(
                    size = 48.dp,
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable(onClick = onOpenCoach)
                        .testTag("home_coach_avatar")
                )
            }
        }

        // 2. Game Economy Bar: 100 Hearts | XP | Coins (opens Shop) | Streak
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GameStatPill(Icons.Rounded.Favorite, "${state.stats.hearts}", GameCoralDark, GameCoralSoft, Modifier.weight(1f))
                GameStatPill(Icons.Rounded.Star, "${state.stats.totalXp}", GamePurpleDark, GameLavender, Modifier.weight(1f).clickable(onClick = onOpenLevelMap))
                GameStatPill(Icons.Rounded.MonetizationOn, "${state.stats.coins}", GameGoldDark, GameGoldSoft, Modifier.weight(1f).clickable(onClick = onOpenCoinShop).testTag("home_coins_pill"))
                GameStatPill(Icons.Rounded.LocalFireDepartment, "${state.stats.streakDays}d", GameOrangeDark, GameOrangeSoft, Modifier.weight(1f))
            }
        }

        // 3. Prominent CONTINUE LEARNING Hero Card (Purple → Orange Gradient)
        if (continueLesson != null) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(Brush.linearGradient(listOf(GamePurple, GameOrange)))
                        .clickable { onContinueLesson(continueLesson) }
                        .padding(20.dp)
                        .testTag("continue_learning_card")
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(shape = RoundedCornerShape(50), color = Color.White.copy(alpha = 0.24f)) {
                                Text(
                                    text = "চলমান পাঠ • ১৫টি প্রশ্ন",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Surface(shape = RoundedCornerShape(50), color = GameGold) {
                                Text(
                                    text = "+${continueLesson.xpReward} XP",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = GamePurpleDark,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(
                            text = continueLesson.titleBn,
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Text(
                            text = continueLesson.titleEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                        Spacer(Modifier.height(2.dp))
                        Button(
                            onClick = { onContinueLesson(continueLesson) },
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = GamePurpleDark),
                            contentPadding = PaddingValues(horizontal = 22.dp, vertical = 10.dp),
                            modifier = Modifier.height(48.dp).testTag("continue_learning_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("শেখা চালিয়ে যাও", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // 4. Daily Treasure Chest Reward Card
        if (dailyRewardAvailable) {
            item {
                Surface(
                    onClick = onClaimDailyReward,
                    shape = RoundedCornerShape(22.dp),
                    color = GameGoldSoft,
                    border = BorderStroke(2.dp, GameGold),
                    modifier = Modifier.fillMaxWidth().testTag("daily_reward_chest")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier.size(46.dp).clip(CircleShape).background(GameGold),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.CardGiftcard, contentDescription = "Daily reward", tint = GamePurpleDark)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("দৈনিক উপহার বক্স খোলো! 🎁", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = GamePurpleDark)
                            Text("+25 XP • +40 কয়েন • +10 হার্ট", style = MaterialTheme.typography.labelMedium, color = GameGoldDark)
                        }
                        Surface(shape = RoundedCornerShape(50), color = GameOrange) {
                            Text("নাও!", color = Color.White, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp))
                        }
                    }
                }
            }
        }

        // 5. Daily Mission & Today's Progress Ring
        item {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.2.dp, GameLavender),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ProgressRing(
                        progress = goalFraction,
                        size = 68.dp,
                        strokeWidth = 8.dp,
                        ringColors = listOf(GameMint, GamePurple, GameOrange)
                    ) {
                        Text("$goalPercent%", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = GamePurpleDark)
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (goalPercent >= 100) "আজকের মিশন পূর্ণ! 🎉" else "আজকের মিশন",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${state.stats.xpToday}/$dailyGoal XP • পাঠ ${state.completedLessonsCount}/${state.totalLessonsCount}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LinearProgressIndicator(
                            progress = { state.levelProgress },
                            modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50)),
                            color = GameMint,
                            trackColor = GameLavender,
                            strokeCap = StrokeCap.Round
                        )
                    }
                }
            }
        }

        // 6. Colourful Game World Quick Map (Petrol, Shop, 10 Games, Speaking & Vocab)
        item {
            Text(
                text = "তোমার শেখার জগৎ 🗺️",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    HomeWorldTile("পেট্রল পাম্প", "কাজ ও সংলাপ", Icons.Rounded.LocalGasStation, GameOrange, GameOrangeSoft, onOpenPetrolStation, Modifier.weight(1f).testTag("home_petrol_card"))
                    HomeWorldTile("শপ ইংরেজি", "ক্রেতা সেবা", Icons.Rounded.Storefront, GameMintDark, GameMintSoft, onOpenShopEnglish, Modifier.weight(1f).testTag("home_shop_card"))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    HomeWorldTile("১২টি গেম", "খেলে শেখো", Icons.Rounded.SportsEsports, GameCoralDark, GameCoralSoft, onOpenGames, Modifier.weight(1f).testTag("home_games_card"))
                    HomeWorldTile("কয়েন শপ", "পাওয়ার-আপ ও থিম", Icons.Rounded.MonetizationOn, GameGoldDark, GameGoldSoft, onOpenCoinShop, Modifier.weight(1f).testTag("home_coin_shop_card"))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    HomeWorldTile("কথা বলা", "মাইক অনুশীলন", Icons.Rounded.Mic, GamePurpleDark, GameLavender, onOpenSpeaking, Modifier.weight(1f).testTag("home_speak_card"))
                    HomeWorldTile("১০০ লেভেল", "লেভেল ${state.levelNumber}/100", Icons.Rounded.Star, GameMintDark, GameMintSoft, onOpenLevelMap, Modifier.weight(1f).testTag("home_level_map_card"))
                }
                HomeWorldTile(
                    titleBn = "শব্দভান্ডার ও ফ্ল্যাশকার্ড (${vocabCount}টি যাচাইকৃত শব্দ)",
                    subtitle = "৩০টি টপিক • স্বাভাবিক বাংলা অনুবাদ",
                    icon = Icons.Rounded.Book,
                    accent = GameOrangeDark,
                    softBg = GameOrangeSoft,
                    onClick = onOpenVocab,
                    modifier = Modifier.fillMaxWidth().testTag("home_vocab_card")
                )
            }
        }

        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun GameStatPill(
    icon: ImageVector,
    value: String,
    fg: Color,
    bg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = bg,
        border = BorderStroke(1.dp, fg.copy(alpha = 0.22f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = fg, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(3.dp))
            Text(value, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = fg, maxLines = 1)
        }
    }
}

@Composable
private fun HomeWorldTile(
    titleBn: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    softBg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        color = softBg,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.28f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier.size(42.dp).clip(CircleShape).background(accent),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = titleBn, tint = Color.White, modifier = Modifier.size(22.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(titleBn, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                Text(subtitle, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold), color = accent)
            }
        }
    }
}
