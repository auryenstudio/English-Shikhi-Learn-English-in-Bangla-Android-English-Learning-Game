package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ThemeMode
import com.example.data.local.UpdateChecker
import com.example.data.local.UpdateStatus
import com.example.ui.MainUiState
import com.example.ui.components.AriyanAvatar
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AmberDark
import com.example.ui.theme.AmberSoft
import com.example.ui.theme.AmberStreak
import com.example.ui.theme.CoralDark
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkyAccent
import com.example.ui.theme.SubtleViolet
import com.example.ui.theme.SubtleVioletSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    state: MainUiState,
    updateStatus: UpdateStatus = UpdateStatus.Idle,
    onCheckUpdates: (String?) -> Unit = {},
    onSaveUpdateManifestUrl: (String) -> Unit = {},
    backupMessage: String?,
    onClearBackupMessage: () -> Unit,
    onExportBackup: (Uri) -> Unit,
    onImportBackup: (Uri) -> Unit,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetSoundEnabled: (Boolean) -> Unit,
    onSetSlowAudio: (Boolean) -> Unit,
    onSetDailyGoal: (Int) -> Unit,
    onSetWrongHeartPenalty: (Int) -> Unit = {},
    onOpenPlacementTest: () -> Unit,
    onOpenCoinShop: () -> Unit = {},
    onOpenLevelMap: () -> Unit = {},
    onClaimQuest: (com.example.data.model.DailyMission) -> Unit = {}
) {
    val uriHandler = LocalUriHandler.current
    var showManifestDialog by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) onExportBackup(uri)
    }

    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) onImportBackup(uri)
    }

    val totalModules = state.modules.size.coerceAtLeast(1)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Robin Hero Profile Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(26.dp))
                    .background(Brush.linearGradient(listOf(RoyalBlue, SubtleViolet, SkyAccent)))
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.24f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Person,
                                contentDescription = "Robin profile",
                                tint = Color.White,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Robin",
                                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                            Text(
                                text = "Teacher: Ariyan Riyad",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.92f)
                            )
                        }
                        AriyanAvatar(size = 44.dp)
                    }

                    LinearProgressIndicator(
                        progress = { state.levelProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50)),
                        color = Color.White,
                        trackColor = Color.White.copy(alpha = 0.28f),
                        strokeCap = StrokeCap.Round
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MiniHeroStat("${state.stats.hearts}", "Heart", Modifier.weight(1f))
                        MiniHeroStat("${state.stats.totalXp}", "XP", Modifier.weight(1f))
                        MiniHeroStat("${state.stats.coins}", "Coins", Modifier.weight(1f))
                        MiniHeroStat("Lv.${state.levelNumber}", "Level", Modifier.weight(1f))
                    }

                    val equippedBadgeLabel = com.example.data.curriculum.ShopCatalog.findById(state.stats.equippedBadgeId)?.titleBn
                    val equippedAvatarLabel = if (state.stats.equippedAvatarId != "default") {
                        com.example.data.curriculum.ShopCatalog.findById(state.stats.equippedAvatarId)?.titleBn
                    } else null
                    if (equippedBadgeLabel != null || equippedAvatarLabel != null) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            if (equippedAvatarLabel != null) {
                                Surface(shape = RoundedCornerShape(50), color = Color.White.copy(alpha = 0.22f)) {
                                    Text("🎭 $equippedAvatarLabel", style = MaterialTheme.typography.labelSmall, color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                }
                            }
                            if (equippedBadgeLabel != null) {
                                Surface(shape = RoundedCornerShape(50), color = AmberStreak) {
                                    Text("🏅 $equippedBadgeLabel", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.Black, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onOpenLevelMap,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = RoyalBlue),
                            modifier = Modifier.weight(1f).testTag("profile_level_map_button")
                        ) { Text("১০০ লেভেল ম্যাপ", fontWeight = FontWeight.Bold, maxLines = 1) }
                        Button(
                            onClick = onOpenCoinShop,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AmberStreak, contentColor = Color.Black),
                            modifier = Modifier.weight(1f).testTag("profile_coin_shop_button")
                        ) { Text("কয়েন শপ", fontWeight = FontWeight.Bold, maxLines = 1) }
                    }
                }
            }
        }

        // Level Test Quick Card
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Rounded.Quiz, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(26.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = state.preferences.placementLevel,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "মডিউল ${state.preferences.recommendedModuleId}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Button(
                        onClick = onOpenPlacementTest,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("profile_placement_button")
                    ) {
                        Text("টেস্ট")
                    }
                }
            }
        }

        // AR.7.0.7 Daily & Weekly Quests
        item {
            SectionHeader(
                title = "দৈনিক ও সাপ্তাহিক মিশন",
                subtitle = "সম্পন্ন করে XP ও কয়েন নাও"
            )
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                state.dailyMissions.forEach { mission ->
                    val ready = mission.progress >= mission.target && !mission.claimed
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = when {
                            mission.claimed -> EmeraldSoft.copy(alpha = 0.65f)
                            ready -> AmberSoft
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(1.dp, if (ready) AmberStreak else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = mission.titleBn,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                LinearProgressIndicator(
                                    progress = { (mission.progress.toFloat() / mission.target.coerceAtLeast(1)).coerceIn(0f, 1f) },
                                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50)),
                                    color = if (mission.isWeekly) SubtleViolet else RoyalBlue,
                                    strokeCap = StrokeCap.Round
                                )
                                Text(
                                    text = "${mission.progress}/${mission.target} • +${mission.xpBonus} XP • +${mission.coinBonus} কয়েন",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            when {
                                mission.claimed -> Icon(Icons.Rounded.CheckCircle, contentDescription = "Claimed", tint = EmeraldDark)
                                ready -> Button(
                                    onClick = { onClaimQuest(mission) },
                                    shape = RoundedCornerShape(50),
                                    colors = ButtonDefaults.buttonColors(containerColor = AmberStreak, contentColor = Color.Black),
                                    modifier = Modifier.testTag("claim_quest_${mission.id}")
                                ) { Text("নাও!", fontWeight = FontWeight.Bold) }
                            }
                        }
                    }
                }
            }
        }

        // AR.7.0.7 Recent Learning History
        if (state.history.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "শেখার হিস্ট্রি",
                    subtitle = "সম্প্রতি সম্পন্ন কাজ (${state.savedWords.size}টি শব্দ সেভ)"
                )
                Spacer(Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    state.history.take(6).forEach { h ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(h.titleBn, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                                    Text(h.detail, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (h.xpDelta > 0) {
                                    Text("+${h.xpDelta} XP", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = SubtleViolet)
                                }
                            }
                        }
                    }
                }
            }
        }

        // AR.7.0.7 App Updates Section
        item {
            SectionHeader(
                title = "অ্যাপ আপডেট",
                subtitle = "বর্তমান ভার্সন: ${UpdateChecker.CURRENT_VERSION}"
            )
            Spacer(Modifier.height(8.dp))
            AppUpdatesCard(
                manifestUrl = state.preferences.updateManifestUrl,
                updateStatus = updateStatus,
                onCheckUpdates = { onCheckUpdates(null) },
                onConfigureManifest = { showManifestDialog = true },
                onOpenDownloadUrl = { url ->
                    if (url.startsWith("https://", ignoreCase = true)) {
                        runCatching { uriHandler.openUri(url) }
                    }
                }
            )
        }

        // Local Backup & Restore (Zero Firebase / Cloud Dependency)
        item {
            SectionHeader(
                title = "লোকাল ব্যাকআপ ও রিস্টোর",
                subtitle = "ফোনেই তোমার অগ্রগতি নিরাপদ রাখো"
            )
            Spacer(Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { exportLauncher.launch("english_shikhi_robin_backup.json") },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("backup_export_button")
                        ) {
                            Icon(Icons.Rounded.Backup, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("ব্যাকআপ")
                        }
                        OutlinedButton(
                            onClick = { importLauncher.launch(arrayOf("application/json", "*/*")) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("backup_import_button")
                        ) {
                            Icon(Icons.Rounded.Restore, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("রিস্টোর")
                        }
                    }
                    if (!backupMessage.isNullOrBlank()) {
                        Surface(
                            onClick = onClearBackupMessage,
                            shape = RoundedCornerShape(12.dp),
                            color = EmeraldSoft,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = backupMessage,
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = EmeraldDark,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }

        // Settings
        item {
            SectionHeader(title = "সেটিংস")
            Spacer(Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.DarkMode, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(20.dp))
                            Text("থিম", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        }
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            ThemeMode.entries.forEachIndexed { idx, mode ->
                                val label = when (mode) {
                                    ThemeMode.LIGHT -> "Light"
                                    ThemeMode.DARK -> "Dark"
                                    ThemeMode.SYSTEM -> "Auto"
                                }
                                SegmentedButton(
                                    selected = state.preferences.themeMode == mode,
                                    onClick = { onSetThemeMode(mode) },
                                    shape = SegmentedButtonDefaults.itemShape(idx, ThemeMode.entries.size),
                                    modifier = Modifier.testTag("theme_${mode.name.lowercase()}")
                                ) { Text(label) }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.VolumeUp, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(20.dp))
                            Text("সাউন্ড চালু", style = MaterialTheme.typography.bodyMedium)
                        }
                        Switch(checked = state.preferences.soundEnabled, onCheckedChange = onSetSoundEnabled)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, tint = SubtleViolet, modifier = Modifier.size(20.dp))
                            Text("ধীর অডিও", style = MaterialTheme.typography.bodyMedium)
                        }
                        Switch(checked = state.preferences.defaultSlowAudio, onCheckedChange = onSetSlowAudio)
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("ভুল উত্তরে হার্ট কাটা", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(0 to "০ (ফ্রি)", 1 to "১ হার্ট", 2 to "২ হার্ট", 5 to "৫ হার্ট").forEach { (p, label) ->
                                FilterChip(
                                    selected = state.preferences.wrongHeartPenalty == p,
                                    onClick = { onSetWrongHeartPenalty(p) },
                                    label = { Text(label) }
                                )
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("দৈনিক লক্ষ্য", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(30, 50, 80, 120).forEach { goal ->
                                FilterChip(
                                    selected = state.preferences.dailyGoalXp == goal,
                                    onClick = { onSetDailyGoal(goal) },
                                    label = { Text("$goal XP") }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Badges
        item {
            SectionHeader(title = "ব্যাজসমূহ")
            Spacer(Modifier.height(8.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.badges.forEach { badge ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (badge.unlocked) AmberSoft else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (badge.unlocked) AmberStreak else MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EmojiEvents,
                                contentDescription = null,
                                tint = if (badge.unlocked) AmberDark else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = badge.titleBn,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (badge.unlocked) AmberDark else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // About & Version Info (AR.7.0.7)
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(SubtleVioletSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Info, contentDescription = "About English Shikhi", tint = SubtleViolet)
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "English Shikhi",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Version ${UpdateChecker.CURRENT_VERSION_NAME} • Code ${UpdateChecker.CURRENT_VERSION_CODE} (${UpdateChecker.CURRENT_RELEASE_ID})",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = SubtleViolet
                        )
                        Text(
                            text = "Personal English Teacher: Ariyan Riyad",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Learner: Robin",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = RoyalBlue
                        )
                    }
                }
            }
        }

        item { Spacer(Modifier.height(10.dp)) }
    }

    if (showManifestDialog) {
        ManifestUrlDialog(
            initialUrl = state.preferences.updateManifestUrl,
            onDismiss = { showManifestDialog = false },
            onSave = { url ->
                onSaveUpdateManifestUrl(url)
                showManifestDialog = false
            }
        )
    }
}

@Composable
private fun AppUpdatesCard(
    manifestUrl: String,
    updateStatus: UpdateStatus,
    onCheckUpdates: () -> Unit,
    onConfigureManifest: () -> Unit,
    onOpenDownloadUrl: (String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SubtleVioletSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.SystemUpdate, contentDescription = "App Updates", tint = SubtleViolet)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "বর্তমান ভার্সন: ${UpdateChecker.CURRENT_VERSION}",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (manifestUrl.isBlank()) "লিংক সেট করা হয়নি" else "আপডেট সোর্স সংযুক্ত",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            when (updateStatus) {
                UpdateStatus.Idle -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "নতুন আপডেট আছে কি না দেখতে নিচের বাটনে ট্যাপ করো।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
                UpdateStatus.Checking -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SubtleVioletSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = SubtleViolet
                            )
                            Text(
                                text = "আপডেট চেক করা হচ্ছে...",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = SubtleViolet
                            )
                        }
                    }
                }
                UpdateStatus.NotConfigured -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AmberSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "আপডেট চেক করতে 'লিংক সেট করো' থেকে একটি নিরাপদ https:// JSON লিংক যোগ করো।",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = AmberDark,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
                is UpdateStatus.UpToDate -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = EmeraldSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = EmeraldDark, modifier = Modifier.size(18.dp))
                            Text(
                                text = "You're up to date • ${updateStatus.currentVersionName} (Code ${updateStatus.currentVersionCode})",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = EmeraldDark
                            )
                        }
                    }
                }
                is UpdateStatus.UpdateAvailable -> {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SubtleVioletSoft,
                        border = BorderStroke(1.dp, SubtleViolet.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Update Available: ${updateStatus.latestVersionName} (${updateStatus.releaseId})",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = SubtleViolet
                            )
                            Text(
                                text = "${updateStatus.currentVersionName} → ${updateStatus.latestVersionName} (Code ${updateStatus.latestVersionCode})",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            updateStatus.releaseNotes.forEach { note ->
                                Text(
                                    text = "• $note",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            if (updateStatus.downloadUrl.startsWith("https://", ignoreCase = true)) {
                                Spacer(Modifier.height(4.dp))
                                Button(
                                    onClick = { onOpenDownloadUrl(updateStatus.downloadUrl) },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = SubtleViolet),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("update_download_button")
                                ) {
                                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("নতুন ভার্সন ডাউনলোড করো")
                                }
                            }
                        }
                    }
                }
                is UpdateStatus.Error -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = CoralSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.ErrorOutline, contentDescription = null, tint = CoralDark, modifier = Modifier.size(18.dp))
                            Text(
                                text = updateStatus.messageBn,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = CoralDark
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onCheckUpdates,
                    enabled = updateStatus != UpdateStatus.Checking,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SubtleViolet),
                    modifier = Modifier
                        .weight(1.3f)
                        .height(48.dp)
                        .testTag("update_check_button")
                ) {
                    Text("Check for Updates", maxLines = 1)
                }
                OutlinedButton(
                    onClick = onConfigureManifest,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("update_config_button")
                ) {
                    Icon(Icons.Rounded.Link, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("লিংক", maxLines = 1)
                }
            }

            Text(
                text = "নিরাপদ https:// ম্যানিফেস্ট ছাড়া কোনো ডাউনলোড লিংক দেখানো হয় না। অ্যাপ নিজে থেকে কিছু ইনস্টল করে না।",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ManifestUrlDialog(
    initialUrl: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var url by remember { mutableStateOf(initialUrl) }
    val trimmed = url.trim()
    val valid = trimmed.isEmpty() || trimmed.startsWith("https://", ignoreCase = true)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("আপডেট ম্যানিফেস্ট লিংক") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "একটি স্ট্যাটিক https:// JSON ফাইলের লিংক দাও (যেখানে version, releaseNotes এবং downloadUrl থাকবে)।",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = url,
                    onValueChange = { url = it },
                    label = { Text("https://.../update.json") },
                    singleLine = true,
                    isError = !valid,
                    supportingText = if (!valid) {
                        { Text("শুধু নিরাপদ https:// লিংক অনুমোদিত।") }
                    } else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("update_manifest_url_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(trimmed) },
                enabled = valid,
                modifier = Modifier.testTag("update_manifest_save_button")
            ) {
                Text("সেভ ও চেক")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("বাতিল")
            }
        }
    )
}

@Composable
private fun MiniHeroStat(value: String, label: String, modifier: Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color.White.copy(alpha = 0.2f),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}
