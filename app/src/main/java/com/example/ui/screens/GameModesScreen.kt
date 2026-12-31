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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.ConversationCatalog
import com.example.data.curriculum.ConversationPrompt
import com.example.data.model.VocabItem
import com.example.ui.components.AudioPlayRow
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
import com.example.ui.theme.GamePink
import com.example.ui.theme.GamePinkDark
import com.example.ui.theme.GamePinkSoft
import com.example.ui.theme.GamePurple
import com.example.ui.theme.GamePurpleDark
import kotlinx.coroutines.delay

enum class GameMode(
    val titleBn: String,
    val subtitleBn: String,
    val icon: ImageVector,
    val accent: Color,
    val softBg: Color,
    val xpReward: Int,
    val coinReward: Int
) {
    WORD_MATCH("ওয়ার্ড ম্যাচ", "ইংরেজি ও বাংলা মেলাও", Icons.Rounded.Extension, GamePurple, GameLavender, 20, 15),
    WORD_RACE("ওয়ার্ড রেস", "১৫ সেকেন্ডে সঠিক অর্থ!", Icons.Rounded.Timer, GameCoral, GameCoralSoft, 25, 20),
    SENTENCE_BUILDER("সেন্টেন্স বিল্ডার", "শব্দ সাজিয়ে বাক্য গড়ো", Icons.Rounded.ViewAgenda, GameMintDark, GameMintSoft, 25, 18),
    LISTENING_CHALLENGE("লিসেনিং চ্যালেঞ্জ", "শুনে সঠিক বাক্য চেনো", Icons.Rounded.Headphones, GameOrangeDark, GameOrangeSoft, 20, 15),
    SPEAKING_CHALLENGE("স্পিকিং চ্যালেঞ্জ", "মাইকে ইংরেজি বলো", Icons.Rounded.Mic, GamePinkDark, GamePinkSoft, 20, 15),
    CONVERSATION_BATTLE("কনভারসেশন ব্যাটেল", "দ্রুত বাস্তব উত্তর দাও!", Icons.Rounded.Bolt, GamePurpleDark, GameLavender, 32, 24),
    CUSTOMER_SIM("কাস্টমার সিমুলেটর", "বাস্তব সংলাপ খেলো", Icons.Rounded.Forum, GamePurple, GameLavender, 30, 22),
    PETROL_GAME("পেট্রল স্টেশন সিমুলেটর", "পাম্প, বিল ও নিরাপত্তা", Icons.Rounded.LocalGasStation, GameOrange, GameOrangeSoft, 35, 25),
    SHOP_GAME("শপ সিমুলেটর", "দোকানের কেনাবেচা খেলো", Icons.Rounded.Storefront, GameMint, GameMintSoft, 35, 25),
    DAILY_QUEST("ডেইলি কোয়েস্ট", "ছোট দৈনিক চ্যালেঞ্জ", Icons.Rounded.Bolt, GameGoldDark, GameGoldSoft, 30, 30),
    REVIEW_BATTLE("রিভিউ ব্যাটেল", "পুরোনো শব্দ আবার জিতো", Icons.Rounded.MilitaryTech, GameCoralDark, GameCoralSoft, 25, 20),
    VOCAB_CHALLENGE("ভোকাবুলারি চ্যালেঞ্জ", "সব টপিক থেকে কুইজ!", Icons.Rounded.PlayArrow, GameMintDark, GameMintSoft, 28, 22)
}

@Composable
fun GameModesScreen(
    vocabWords: List<VocabItem>,
    onPlayAudio: (String, Boolean) -> Unit,
    onOpenSpeakingTab: () -> Unit,
    onRewardEarned: (gameTitleBn: String, scorePercent: Int, xp: Int, coins: Int, hearts: Int, isConversation: Boolean) -> Unit
) {
    var activeMode by remember { mutableStateOf<GameMode?>(null) }

    if (activeMode != null) {
        BackHandler { activeMode = null }
        val mode = activeMode!!
        when (mode) {
            GameMode.SPEAKING_CHALLENGE -> {
                LaunchedEffect(Unit) {
                    activeMode = null
                    onOpenSpeakingTab()
                }
            }
            GameMode.WORD_MATCH -> WordMatchGame(
                mode = mode,
                vocabWords = vocabWords,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 5, false)
                }
            )
            GameMode.WORD_RACE -> WordRaceGame(
                mode = mode,
                vocabWords = vocabWords,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 4, false)
                }
            )
            GameMode.SENTENCE_BUILDER -> SentenceBuilderGame(
                mode = mode,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 4, false)
                }
            )
            GameMode.LISTENING_CHALLENGE -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GameTopBar(title = mode.titleBn, onBack = { activeMode = null })
                ListeningAcademySection(
                    onPlayAudio = onPlayAudio,
                    onRecordListening = { _, correct ->
                        if (correct) onRewardEarned(mode.titleBn, 100, 12, 8, 2, false)
                    }
                )
            }
            GameMode.CONVERSATION_BATTLE -> ConversationGameScreen(
                mode = mode,
                prompts = ConversationCatalog.allPrompts.shuffled().take(6),
                onPlayAudio = onPlayAudio,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 5, true)
                }
            )
            GameMode.PETROL_GAME -> ConversationGameScreen(
                mode = mode,
                prompts = ConversationCatalog.allPrompts.filter { it.topicBn == "পেট্রল পাম্প" },
                onPlayAudio = onPlayAudio,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 5, true)
                }
            )
            GameMode.SHOP_GAME -> ConversationGameScreen(
                mode = mode,
                prompts = ConversationCatalog.allPrompts.filter { it.topicBn == "দোকান" },
                onPlayAudio = onPlayAudio,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 5, true)
                }
            )
            GameMode.CUSTOMER_SIM -> ConversationGameScreen(
                mode = mode,
                prompts = ConversationCatalog.allPrompts,
                onPlayAudio = onPlayAudio,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 5, true)
                }
            )
            GameMode.DAILY_QUEST -> WordRaceGame(
                mode = mode,
                vocabWords = vocabWords.filter { it.category in listOf("Petrol station", "Shop", "Everyday life") }.ifEmpty { vocabWords },
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 6, false)
                }
            )
            GameMode.REVIEW_BATTLE -> WordMatchGame(
                mode = mode,
                vocabWords = vocabWords,
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 8, false)
                }
            )
            GameMode.VOCAB_CHALLENGE -> WordRaceGame(
                mode = mode,
                vocabWords = vocabWords.shuffled(),
                onBack = { activeMode = null },
                onComplete = { pct ->
                    onRewardEarned(mode.titleBn, pct, mode.xpReward, mode.coinReward, 5, false)
                }
            )
        }
        return
    }

    val modes = GameMode.entries
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "খেলতে খেলতে ইংরেজি শেখো! 🎮",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "${modes.size}টি মজার গেম ও সিমুলেটর • জিতলে XP, কয়েন ও হার্ট পাবে!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        items(count = (modes.size + 1) / 2) { rowIdx ->
            val left = modes[rowIdx * 2]
            val right = modes.getOrNull(rowIdx * 2 + 1)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GameModeTile(left, { activeMode = left }, Modifier.weight(1f))
                if (right != null) {
                    GameModeTile(right, { activeMode = right }, Modifier.weight(1f))
                } else {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        item { Spacer(Modifier.height(10.dp)) }
    }
}

@Composable
private fun GameModeTile(
    mode: GameMode,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        color = mode.softBg,
        border = BorderStroke(1.5.dp, mode.accent.copy(alpha = 0.35f)),
        shadowElevation = 2.dp,
        modifier = modifier.testTag("game_mode_${mode.name.lowercase()}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(mode.accent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(mode.icon, contentDescription = mode.titleBn, tint = Color.White, modifier = Modifier.size(22.dp))
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.85f)
                ) {
                    Text(
                        text = "+${mode.coinReward}🪙",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = GameGoldDark,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }
            }
            Text(
                text = mode.titleBn,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = mode.subtitleBn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2
            )
        }
    }
}

@Composable
private fun GameTopBar(title: String, onBack: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("game_back_button")
        ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to games")
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
private fun GameCompletionCard(
    mode: GameMode,
    scoreText: String,
    heartGain: Int,
    onPlayAgain: () -> Unit,
    onBack: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = GameGoldSoft,
        border = BorderStroke(2.dp, GameGold),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("দারুণ খেলেছো রবিন! 🎉", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = GamePurpleDark)
            Text(scoreText, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = GameOrangeDark)
            Text(
                text = "+${mode.xpReward} XP • +${mode.coinReward} কয়েন • +$heartGain হার্ট",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = GameMintDark
            )
            Spacer(Modifier.height(4.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onPlayAgain,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GamePurple),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("আবার খেলো")
                }
                Button(
                    onClick = onBack,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GameMintDark),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Text("গেম তালিকা")
                }
            }
        }
    }
}

@Composable
private fun WordMatchGame(
    mode: GameMode,
    vocabWords: List<VocabItem>,
    onBack: () -> Unit,
    onComplete: (Int) -> Unit
) {
    var round by remember { mutableIntStateOf(0) }
    val pairs = remember(round, vocabWords) {
        vocabWords.shuffled().take(4).map { it.english to it.banglaMeaning }
    }
    val rightList = remember(pairs) { pairs.map { it.second }.shuffled() }
    var selectedLeft by remember(round) { mutableStateOf<String?>(null) }
    var matchedLeft by remember(round) { mutableStateOf(emptySet<String>()) }
    var mistakes by remember(round) { mutableIntStateOf(0) }
    var done by remember(round) { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        GameTopBar(mode.titleBn, onBack)
        if (done) {
            val pct = (100 - mistakes * 15).coerceIn(50, 100)
            GameCompletionCard(
                mode = mode,
                scoreText = "সব জোড়া মিলিয়েছো! (ভুল: $mistakes)",
                heartGain = if (mode == GameMode.REVIEW_BATTLE) 8 else 5,
                onPlayAgain = { round++ },
                onBack = onBack
            )
        } else {
            Text(
                text = "ইংরেজি ও বাংলা জোড়া মেলাও (${matchedLeft.size}/${pairs.size})",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            MatchPairsInteractive(
                pairs = pairs,
                shuffledRight = rightList,
                selectedLeft = selectedLeft,
                matchedLeft = matchedLeft,
                onSelectLeft = { selectedLeft = it },
                onSelectRight = { bn ->
                    val left = selectedLeft ?: return@MatchPairsInteractive
                    val isRight = pairs.any { it.first == left && it.second == bn }
                    if (isRight) {
                        matchedLeft = matchedLeft + left
                        selectedLeft = null
                        if (matchedLeft.size == pairs.size) {
                            done = true
                            onComplete((100 - mistakes * 15).coerceIn(50, 100))
                        }
                    } else {
                        mistakes++
                        selectedLeft = null
                    }
                }
            )
        }
    }
}

@Composable
private fun WordRaceGame(
    mode: GameMode,
    vocabWords: List<VocabItem>,
    onBack: () -> Unit,
    onComplete: (Int) -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val questions = remember(seed, vocabWords) {
        val pool = if (vocabWords.size >= 5) vocabWords.shuffled().take(5) else vocabWords
        pool.map { target ->
            val distractors = vocabWords.filter { it.banglaMeaning != target.banglaMeaning }
                .shuffled().take(3).map { it.banglaMeaning }
            val opts = (distractors + target.banglaMeaning).shuffled()
            Triple(target, opts, opts.indexOf(target.banglaMeaning))
        }
    }
    var qIdx by remember(seed) { mutableIntStateOf(0) }
    var timeLeft by remember(seed, qIdx) { mutableIntStateOf(15) }
    var correct by remember(seed) { mutableIntStateOf(0) }
    var finished by remember(seed) { mutableStateOf(false) }

    LaunchedEffect(seed, qIdx, finished) {
        if (!finished && questions.isNotEmpty()) {
            while (timeLeft > 0) {
                delay(1000L)
                timeLeft -= 1
            }
            if (qIdx + 1 >= questions.size) {
                finished = true
                onComplete((correct * 100 / questions.size.coerceAtLeast(1)))
            } else {
                qIdx += 1
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        GameTopBar(mode.titleBn, onBack)
        if (finished || questions.isEmpty()) {
            val total = questions.size.coerceAtLeast(1)
            GameCompletionCard(
                mode = mode,
                scoreText = "সঠিক: $correct/$total",
                heartGain = if (mode == GameMode.DAILY_QUEST) 6 else 4,
                onPlayAgain = { seed++ },
                onBack = onBack
            )
        } else {
            val (word, opts, rightIdx) = questions[qIdx]
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("প্রশ্ন ${qIdx + 1}/${questions.size}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                Surface(shape = RoundedCornerShape(50), color = GameCoralSoft) {
                    Text(
                        "⏱ ${timeLeft}s",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = GameCoralDark,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
            LinearProgressIndicator(
                progress = { timeLeft / 15f },
                modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(50)),
                color = if (timeLeft > 5) GameMint else GameCoral,
                trackColor = GameLavender,
                strokeCap = StrokeCap.Round
            )
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = GameLavender,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = word.english,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = GamePurpleDark,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "উচ্চারণ: ${word.banglaPronunciation}",
                        style = MaterialTheme.typography.bodySmall,
                        color = GamePurple
                    )
                }
            }
            BigChoiceTileGrid(
                options = opts,
                selectedIndex = -1,
                enabled = true,
                onSelect = { idx ->
                    if (idx == rightIdx) correct++
                    if (qIdx + 1 >= questions.size) {
                        finished = true
                        onComplete((correct * 100 / questions.size.coerceAtLeast(1)))
                    } else {
                        qIdx += 1
                    }
                }
            )
        }
    }
}

private val sentenceChallenges = listOf(
    Triple("আপনি কি রসিদ চান?", listOf("Would", "you", "like", "a", "receipt?"), "Would you like a receipt?"),
    Triple("আমি একটি পেট্রল পাম্পে কাজ করি।", listOf("I", "work", "at", "a", "petrol", "station."), "I work at a petrol station."),
    Triple("দয়া করে একটু অপেক্ষা করুন।", listOf("Please", "wait", "a", "moment."), "Please wait a moment."),
    Triple("সবচেয়ে কাছের দোকান কোথায়?", listOf("Where", "is", "the", "nearest", "shop?"), "Where is the nearest shop?"),
    Triple("আমার একটু পানি দরকার।", listOf("I", "need", "some", "water."), "I need some water.")
)

@Composable
private fun SentenceBuilderGame(
    mode: GameMode,
    onBack: () -> Unit,
    onComplete: (Int) -> Unit
) {
    var idx by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }

    val (bn, targetWords, expected) = sentenceChallenges[idx % sentenceChallenges.size]
    var available by remember(idx) { mutableStateOf(targetWords.shuffled()) }
    var selected by remember(idx) { mutableStateOf(emptyList<String>()) }
    var feedback by remember(idx) { mutableStateOf<Boolean?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        GameTopBar(mode.titleBn, onBack)
        if (done) {
            GameCompletionCard(
                mode = mode,
                scoreText = "সঠিক বাক্য: $correctCount/${sentenceChallenges.size}",
                heartGain = 4,
                onPlayAgain = {
                    idx = 0; correctCount = 0; done = false
                },
                onBack = onBack
            )
        } else {
            Text("বাক্য ${idx + 1}/${sentenceChallenges.size}", style = MaterialTheme.typography.labelLarge, color = GamePurple)
            Surface(shape = RoundedCornerShape(20.dp), color = GameMintSoft, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = bn,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = GameMintDark,
                    modifier = Modifier.padding(18.dp)
                )
            }
            WordBankBuilder(
                selectedWords = selected,
                availableWords = available,
                onAddWord = { i, w ->
                    selected = selected + w
                    available = available.toMutableList().also { it.removeAt(i) }
                },
                onRemoveWord = { i, w ->
                    available = available + w
                    selected = selected.toMutableList().also { it.removeAt(i) }
                }
            )
            feedback?.let { ok ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (ok) GameMintSoft else GameCoralSoft,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (ok) "একদম সঠিক! \"$expected\"" else "সঠিক বাক্য: \"$expected\"",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (ok) GameMintDark else GameCoralDark,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
            Button(
                onClick = {
                    if (feedback == null) {
                        val ok = selected.joinToString(" ").equals(expected, ignoreCase = true)
                        if (ok) correctCount++
                        feedback = ok
                    } else {
                        if (idx + 1 >= sentenceChallenges.size) {
                            done = true
                            onComplete((correctCount * 100 / sentenceChallenges.size))
                        } else {
                            idx++
                        }
                    }
                },
                enabled = selected.isNotEmpty() || feedback != null,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GamePurple),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text(if (feedback == null) "যাচাই করো" else "পরের বাক্য")
            }
        }
    }
}

@Composable
private fun ConversationGameScreen(
    mode: GameMode,
    prompts: List<ConversationPrompt>,
    onPlayAudio: (String, Boolean) -> Unit,
    onBack: () -> Unit,
    onComplete: (Int) -> Unit
) {
    val activeList = prompts.ifEmpty { ConversationCatalog.allPrompts }
    var idx by remember { mutableIntStateOf(0) }
    var selected by remember(idx) { mutableIntStateOf(-1) }
    var checked by remember(idx) { mutableStateOf(false) }
    var correct by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        GameTopBar(mode.titleBn, onBack)
        if (done) {
            GameCompletionCard(
                mode = mode,
                scoreText = "সঠিক উত্তর: $correct/${activeList.size}",
                heartGain = 5,
                onPlayAgain = {
                    idx = 0; correct = 0; done = false; selected = -1; checked = false
                },
                onBack = onBack
            )
        } else {
            val item = activeList[idx % activeList.size]
            Surface(shape = RoundedCornerShape(22.dp), color = mode.softBg, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("${item.topicBn} • ${item.promptSpeaker} (${idx + 1}/${activeList.size})", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = mode.accent)
                    Text(item.promptEn, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                    Text(item.promptBn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    AudioPlayRow(
                        onPlayNormal = { onPlayAudio(item.promptEn, false) },
                        onPlaySlow = { onPlayAudio(item.promptEn, true) }
                    )
                }
            }
            item.options.forEachIndexed { i, (en, bn) ->
                OptionChoiceButton(
                    text = "$en\n$bn",
                    selected = selected == i,
                    enabled = !checked,
                    onClick = { selected = i }
                )
            }
            if (checked) {
                val ok = selected == item.correctIndex
                Surface(shape = RoundedCornerShape(14.dp), color = if (ok) GameMintSoft else GameCoralSoft, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = (if (ok) "সঠিক উত্তর! " else "সঠিকটি হলো: \"${item.options[item.correctIndex].first}\" • ") + item.explanationBn,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = if (ok) GameMintDark else GameCoralDark,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
            Button(
                onClick = {
                    if (!checked) {
                        if (selected == item.correctIndex) correct++
                        checked = true
                    } else {
                        if (idx + 1 >= activeList.size) {
                            done = true
                            onComplete((correct * 100 / activeList.size))
                        } else {
                            idx++
                        }
                    }
                },
                enabled = selected >= 0 || checked,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GamePurple),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(if (!checked) "যাচাই করো" else "পরের সংলাপ")
            }
        }
    }
}
