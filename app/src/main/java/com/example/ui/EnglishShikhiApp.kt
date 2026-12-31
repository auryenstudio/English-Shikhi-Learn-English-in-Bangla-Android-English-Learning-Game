package com.example.ui

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ThemeMode
import com.example.data.model.LessonInfo
import com.example.speech.SpeechHelper
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.LearnPathScreen
import com.example.ui.screens.LessonPlayerScreen
import com.example.ui.screens.PlacementTestScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.EnglishShikhiTheme
import com.example.ui.theme.GameLavender
import com.example.ui.theme.GamePurple

// AR.6.0.6: EXACTLY FOUR MAIN MENUS — Home (হোম), Learn (শিখি), Practice (খেলি), Profile (প্রোফাইল)
private enum class AppTab(
    val labelBn: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("হোম", Icons.Rounded.Home, Icons.Outlined.Home),
    LEARN("শিখি", Icons.Rounded.School, Icons.Outlined.School),
    PRACTICE("খেলি", Icons.Rounded.SportsEsports, Icons.Outlined.SportsEsports),
    PROFILE("প্রোফাইল", Icons.Rounded.Person, Icons.Outlined.Person)
}

@Composable
fun EnglishShikhiApp(
    mainViewModel: MainViewModel,
    aiTutorViewModel: AiTutorViewModel,
    speechHelper: SpeechHelper
) {
    val state by mainViewModel.uiState.collectAsState()
    val vocabWords by mainViewModel.vocabWords.collectAsState()
    val updateStatus by mainViewModel.updateStatus.collectAsState()
    val backupMessage by mainViewModel.backupMessage.collectAsState()
    val context = LocalContext.current
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (state.preferences.themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> systemDark
    }

    LaunchedEffect(Unit) {
        mainViewModel.ensureVocabLoaded(context)
    }

    var currentTab by remember { mutableStateOf(AppTab.HOME) }
    var learnFilter by remember { mutableIntStateOf(0) } // 0=All, 1=Petrol, 2=Shop, 3=Pending
    var practiceSegment by remember { mutableIntStateOf(0) } // 0=Games, 1=Speak/Listen, 2=Vocab, 3=Ariyan
    var activeLesson by remember { mutableStateOf<LessonInfo?>(null) }
    var showPlacement by remember { mutableStateOf(false) }
    var pendingAiPrompt by remember { mutableStateOf<String?>(null) }

    val savedWordIds = remember(state.savedWords) { state.savedWords.map { it.wordId }.toSet() }

    EnglishShikhiTheme(darkTheme = darkTheme) {
        when {
            !state.isReady -> {
                Box(modifier = Modifier.fillMaxSize())
            }
            showPlacement -> {
                PlacementTestScreen(
                    onFinish = { scorePct ->
                        mainViewModel.savePlacement(scorePct)
                        showPlacement = false
                        currentTab = AppTab.LEARN
                    },
                    onClose = { showPlacement = false }
                )
            }
            !state.preferences.hasSeenWelcome -> {
                WelcomeScreen(
                    onStartLearning = { mainViewModel.finishWelcome() },
                    onTakePlacementTest = { showPlacement = true }
                )
            }
            activeLesson != null -> {
                val lesson = activeLesson!!
                LessonPlayerScreen(
                    lesson = lesson,
                    hearts = state.stats.hearts,
                    savedWordIds = savedWordIds,
                    soundEnabled = state.preferences.soundEnabled,
                    speechHelper = speechHelper,
                    onToggleSaveWord = { mainViewModel.toggleSaveWord(it) },
                    onSkillAttempt = { tag, correct -> mainViewModel.recordSkillAttempt(tag, correct) },
                    onSpeakingComplete = { phrase, score -> mainViewModel.recordSpeakingPractice(phrase, score) },
                    onLessonFinished = { pct, correct, wrong ->
                        mainViewModel.completeLesson(lesson, pct, correct, wrong)
                    },
                    onExit = { activeLesson = null }
                )
            }
            else -> {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val useRail = maxWidth >= 680.dp

                    Scaffold(
                        contentWindowInsets = WindowInsets.safeDrawing,
                        containerColor = MaterialTheme.colorScheme.background,
                        bottomBar = {
                            if (!useRail) {
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 4.dp
                                ) {
                                    AppTab.entries.forEach { tab ->
                                        val selected = currentTab == tab
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { currentTab = tab },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                    contentDescription = tab.labelBn
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = tab.labelBn,
                                                    maxLines = 1,
                                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                                )
                                            },
                                            colors = NavigationBarItemDefaults.colors(
                                                selectedIconColor = GamePurple,
                                                selectedTextColor = GamePurple,
                                                indicatorColor = GameLavender
                                            ),
                                            modifier = Modifier.testTag("nav_${tab.name.lowercase()}")
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            if (useRail) {
                                NavigationRail(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    modifier = Modifier.fillMaxHeight()
                                ) {
                                    AppTab.entries.forEach { tab ->
                                        val selected = currentTab == tab
                                        NavigationRailItem(
                                            selected = selected,
                                            onClick = { currentTab = tab },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                    contentDescription = tab.labelBn
                                                )
                                            },
                                            label = { Text(tab.labelBn, maxLines = 1) },
                                            modifier = Modifier.testTag("rail_${tab.name.lowercase()}")
                                        )
                                    }
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                                contentAlignment = Alignment.TopCenter
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .widthIn(max = 840.dp)
                                ) {
                                    Crossfade(targetState = currentTab, label = "tab_crossfade") { tab ->
                                        when (tab) {
                                            AppTab.HOME -> DashboardScreen(
                                                state = state,
                                                vocabCount = vocabWords.size,
                                                onContinueLesson = { activeLesson = it },
                                                onClaimDailyReward = { mainViewModel.claimDailyReward() },
                                                onOpenPetrolStation = {
                                                    learnFilter = 1
                                                    currentTab = AppTab.LEARN
                                                },
                                                onOpenShopEnglish = {
                                                    learnFilter = 2
                                                    currentTab = AppTab.LEARN
                                                },
                                                onOpenGames = {
                                                    practiceSegment = 0
                                                    currentTab = AppTab.PRACTICE
                                                },
                                                onOpenSpeaking = {
                                                    practiceSegment = 1
                                                    currentTab = AppTab.PRACTICE
                                                },
                                                onOpenVocab = {
                                                    practiceSegment = 2
                                                    currentTab = AppTab.PRACTICE
                                                },
                                                onOpenCoach = {
                                                    practiceSegment = 3
                                                    currentTab = AppTab.PRACTICE
                                                }
                                            )
                                            AppTab.LEARN -> LearnPathScreen(
                                                state = state,
                                                initialFilter = learnFilter,
                                                onFilterChange = { learnFilter = it },
                                                onStartLesson = { activeLesson = it }
                                            )
                                            AppTab.PRACTICE -> PracticeHubScreen(
                                                state = state,
                                                vocabWords = vocabWords,
                                                speechHelper = speechHelper,
                                                aiTutorViewModel = aiTutorViewModel,
                                                initialSegment = practiceSegment,
                                                onSegmentChange = { practiceSegment = it },
                                                pendingPrompt = pendingAiPrompt,
                                                onConsumePendingPrompt = { pendingAiPrompt = null },
                                                onRecordSpeakingPractice = { phrase, score ->
                                                    mainViewModel.recordSpeakingPractice(phrase, score)
                                                },
                                                onRecordListeningPractice = { phrase, ok ->
                                                    mainViewModel.recordListeningPractice(phrase, ok)
                                                },
                                                onRecordGameReward = { title, pct, xp, coins, hearts ->
                                                    mainViewModel.recordGameReward(title, pct, xp, coins, hearts)
                                                },
                                                onStartCoachRoleplay = { prompt ->
                                                    pendingAiPrompt = prompt
                                                    practiceSegment = 3
                                                },
                                                onPlayAudio = { txt, slow ->
                                                    speechHelper.speak(
                                                        txt,
                                                        slow = slow || state.preferences.defaultSlowAudio,
                                                        soundEnabled = state.preferences.soundEnabled
                                                    )
                                                },
                                                onToggleSaveWord = { mainViewModel.toggleSaveWord(it) },
                                                onReviewWord = { w, q -> mainViewModel.reviewWord(w, q) },
                                                onSaveNote = { id, title, content ->
                                                    mainViewModel.saveNote(id, title, content)
                                                },
                                                onDeleteNote = { mainViewModel.deleteNote(it) }
                                            )
                                            AppTab.PROFILE -> ProfileScreen(
                                                state = state,
                                                updateStatus = updateStatus,
                                                onCheckUpdates = { url -> mainViewModel.checkForUpdates(url) },
                                                onSaveUpdateManifestUrl = { url -> mainViewModel.saveUpdateManifestUrl(url) },
                                                backupMessage = backupMessage,
                                                onClearBackupMessage = { mainViewModel.clearBackupMessage() },
                                                onExportBackup = { uri -> mainViewModel.exportBackup(context, uri) },
                                                onImportBackup = { uri -> mainViewModel.importBackup(context, uri) },
                                                onSetThemeMode = { mainViewModel.setThemeMode(it) },
                                                onSetSoundEnabled = { mainViewModel.setSoundEnabled(it) },
                                                onSetSlowAudio = { mainViewModel.setDefaultSlowAudio(it) },
                                                onSetDailyGoal = { mainViewModel.setDailyGoalXp(it) },
                                                onSetWrongHeartPenalty = { mainViewModel.setWrongHeartPenalty(it) },
                                                onOpenPlacementTest = { showPlacement = true }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
