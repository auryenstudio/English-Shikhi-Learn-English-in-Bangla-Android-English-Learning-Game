package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lightbulb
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import kotlinx.coroutines.launch
import com.example.data.curriculum.LessonActivityEngine
import com.example.data.model.Exercise
import com.example.data.model.LessonInfo
import com.example.data.model.MistakeRecord
import com.example.data.model.VocabItem
import com.example.speech.SpeechHelper
import com.example.ui.components.AudioPlayRow
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.theme.AmberStreak
import com.example.ui.theme.CoralDark
import com.example.ui.theme.CoralHeart
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SubtleViolet

@Composable
fun LessonPlayerScreen(
    lesson: LessonInfo,
    hearts: Int,
    lessonHintsOwned: Int = 0,
    xpBoostRemaining: Int = 0,
    savedWordIds: Set<String>,
    soundEnabled: Boolean,
    speechHelper: SpeechHelper,
    onUseHint: suspend () -> Boolean = { false },
    onToggleSaveWord: (VocabItem) -> Unit,
    onSkillAttempt: (String, Boolean) -> Unit,
    onSpeakingComplete: (String, Int) -> Unit,
    onLessonFinished: (scorePercent: Int, correct: Int, wrong: Int) -> Unit,
    onExit: () -> Unit
) {
    BackHandler {
        speechHelper.stopListening()
        speechHelper.stopSpeaking()
        onExit()
    }

    val context = LocalContext.current
    var retryNonce by remember(lesson.id) { mutableIntStateOf(0) }
    val activeExercises = remember(lesson.id, retryNonce) {
        LessonActivityEngine.buildFifteenActivities(lesson)
    }

    var showIntro by remember(lesson.id, retryNonce) { mutableStateOf(lesson.teachingCards.isNotEmpty()) }
    var currentIndex by remember(lesson.id, retryNonce) { mutableIntStateOf(0) }
    var isComplete by remember(lesson.id, retryNonce) { mutableStateOf(false) }
    var correctCount by remember(lesson.id, retryNonce) { mutableIntStateOf(0) }
    var wrongCount by remember(lesson.id, retryNonce) { mutableIntStateOf(0) }
    val mistakes = remember(lesson.id, retryNonce) { mutableStateListOf<MistakeRecord>() }

    // Per-question states
    var selectedOptionIndex by remember(currentIndex, retryNonce) { mutableIntStateOf(-1) }
    var selectedBlankOption by remember(currentIndex, retryNonce) { mutableStateOf("") }
    var typedTranslation by remember(currentIndex, retryNonce) { mutableStateOf("") }
    val builtWords = remember(currentIndex, retryNonce) { mutableStateListOf<String>() }
    val remainingWords = remember(currentIndex, retryNonce) { mutableStateListOf<String>() }
    val matchedLeft = remember(currentIndex, retryNonce) { mutableStateListOf<String>() }
    var selectedLeft by remember(currentIndex, retryNonce) { mutableStateOf<String?>(null) }
    var shuffledRight by remember(currentIndex, retryNonce) { mutableStateOf<List<String>>(emptyList()) }

    // Speaking states
    val isListening by speechHelper.isListening.collectAsState()
    var spokenText by remember(currentIndex, retryNonce) { mutableStateOf("") }
    var speakScore by remember(currentIndex, retryNonce) { mutableStateOf<Int?>(null) }
    var speakError by remember(currentIndex, retryNonce) { mutableStateOf<String?>(null) }

    // Feedback & AR.7.0.7 Hint state
    var hasChecked by remember(currentIndex, retryNonce) { mutableStateOf(false) }
    var isAnswerCorrect by remember(currentIndex, retryNonce) { mutableStateOf(false) }
    var showHintText by remember(currentIndex, retryNonce) { mutableStateOf(false) }
    val coroutineScope = androidx.compose.runtime.rememberCoroutineScope()

    val exercise = activeExercises.getOrNull(currentIndex)

    LaunchedEffect(exercise) {
        if (exercise is Exercise.ArrangeWords) {
            remainingWords.clear()
            remainingWords.addAll(exercise.wordBank.shuffled())
        }
        if (exercise is Exercise.MatchPairs) {
            shuffledRight = exercise.pairs.map { it.second }.shuffled()
        }
        if (exercise is Exercise.ListenAndChoose && !showIntro) {
            speechHelper.speak(exercise.audioText, slow = false, soundEnabled = soundEnabled)
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted && exercise is Exercise.SpeakPhrase) {
            speechHelper.startListening(
                onResult = { heard ->
                    spokenText = heard
                    val eval = speechHelper.evaluatePronunciation(heard, exercise.phraseEn)
                    speakScore = eval.scorePercent
                    speakError = null
                    onSpeakingComplete(exercise.phraseEn, eval.scorePercent)
                },
                onError = { err -> speakError = err }
            )
        } else {
            speakError = "মাইক্রোফোন অনুমতি দেওয়া হয়নি। নিচের বাটন দিয়ে চালিয়ে যেতে পারো।"
        }
    }

    fun submitCheck(current: Exercise) {
        val correct = when (current) {
            is Exercise.ChooseTranslation -> selectedOptionIndex == current.correctIndex
            is Exercise.IdentifySpelling -> selectedOptionIndex == current.correctIndex
            is Exercise.ListenAndChoose -> selectedOptionIndex == current.correctIndex
            is Exercise.FixGrammar -> selectedOptionIndex == current.correctIndex
            is Exercise.ReadAndAnswer -> selectedOptionIndex == current.correctIndex
            is Exercise.FillBlank -> selectedBlankOption == current.correctOption
            is Exercise.ArrangeWords -> builtWords.joinToString(" ").equals(current.correctSentence, ignoreCase = true)
            is Exercise.MatchPairs -> matchedLeft.size == current.pairs.size
            is Exercise.TranslateBnToEn -> {
                val cleaned = typedTranslation.trim().replace(Regex("\\s+"), " ").trimEnd('.')
                current.acceptedAnswers.any { it.trimEnd('.').equals(cleaned, ignoreCase = true) }
            }
            is Exercise.SpeakPhrase -> true
        }
        isAnswerCorrect = correct
        hasChecked = true
        if (correct) {
            correctCount++
        } else {
            wrongCount++
            val (prompt, rightAns) = when (current) {
                is Exercise.ChooseTranslation -> current.promptText to current.options.getOrElse(current.correctIndex) { "" }
                is Exercise.IdentifySpelling -> current.meaningBn to current.options.getOrElse(current.correctIndex) { "" }
                is Exercise.ListenAndChoose -> "Listening: ${current.audioText}" to current.options.getOrElse(current.correctIndex) { "" }
                is Exercise.FixGrammar -> current.wrongSentence to current.options.getOrElse(current.correctIndex) { "" }
                is Exercise.ReadAndAnswer -> current.questionBn to current.options.getOrElse(current.correctIndex) { "" }
                is Exercise.FillBlank -> current.sentenceWithBlank to current.correctOption
                is Exercise.ArrangeWords -> current.promptBn to current.correctSentence
                is Exercise.TranslateBnToEn -> current.banglaSentence to current.acceptedAnswers.firstOrNull().orEmpty()
                is Exercise.MatchPairs -> current.instructionBn to "Match all pairs"
                is Exercise.SpeakPhrase -> current.phraseBn to current.phraseEn
            }
            mistakes.add(
                MistakeRecord(
                    questionNumber = currentIndex + 1,
                    prompt = prompt,
                    correctAnswer = rightAns,
                    explanationBn = current.explanationBn
                )
            )
        }
        onSkillAttempt(current.skillTag, correct)
    }

    fun goNext() {
        speechHelper.stopListening()
        speechHelper.stopSpeaking()
        if (currentIndex < activeExercises.lastIndex) {
            currentIndex++
        } else {
            val total = (correctCount + wrongCount).coerceAtLeast(1)
            val pct = ((correctCount.toFloat() / total) * 100).toInt().coerceIn(0, 100)
            onLessonFinished(pct, correctCount, wrongCount)
            isComplete = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        if (isComplete) {
            LessonCompleteView(
                lesson = lesson,
                correct = correctCount,
                wrong = wrongCount,
                xpBoostApplied = xpBoostRemaining > 0,
                mistakes = mistakes.toList(),
                onRetry = { retryNonce++ },
                onDone = onExit
            )
            return@Box
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter)
        ) {
            // Top bar with close, progress, hearts
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = {
                    speechHelper.stopListening()
                    speechHelper.stopSpeaking()
                    onExit()
                }) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close lesson")
                }
                val progress = when {
                    showIntro -> 0.05f
                    activeExercises.isEmpty() -> 1f
                    else -> (currentIndex + if (hasChecked) 1 else 0).toFloat() / activeExercises.size
                }
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .weight(1f)
                        .height(12.dp)
                        .clip(RoundedCornerShape(50)),
                    color = SubtleViolet,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    strokeCap = StrokeCap.Round
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(Icons.Rounded.Favorite, contentDescription = "Hearts", tint = CoralHeart, modifier = Modifier.size(20.dp))
                    Text(
                        text = "$hearts",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = CoralHeart
                    )
                }
            }

            if (showIntro) {
                // Bangla-First Lesson Teaching Intro
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = lesson.titleBn,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = lesson.titleEn,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = SubtleViolet)
                            Text(
                                text = lesson.tipBn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    lesson.teachingCards.forEach { card ->
                        VocabTeachingCard(
                            word = card,
                            isSaved = card.id in savedWordIds,
                            onPlayAudio = { txt, slow -> speechHelper.speak(txt, slow, soundEnabled) },
                            onToggleSave = { onToggleSaveWord(card) }
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                }
                Box(modifier = Modifier.padding(16.dp)) {
                    GradientPrimaryButton(
                        text = "অনুশীলন শুরু করো",
                        icon = Icons.AutoMirrored.Rounded.ArrowForward,
                        onClick = { showIntro = false },
                        modifier = Modifier.testTag("start_exercises_button")
                    )
                }
            } else if (exercise != null) {
                // Interactive Exercise Area
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    if (hearts == 0) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = EmeraldSoft,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "ফ্রি প্র্যাকটিস মোড! হার্ট ০ হলেও শিখতে পারো ❤️",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = EmeraldDark,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = "${exercise.skillTag} • প্রশ্ন ${currentIndex + 1}/${activeExercises.size}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = SubtleViolet,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                        if (!hasChecked && !showHintText) {
                            Surface(
                                onClick = {
                                    if (lessonHintsOwned > 0) {
                                        coroutineScope.launch {
                                            if (onUseHint()) showHintText = true
                                        }
                                    }
                                },
                                shape = RoundedCornerShape(50),
                                color = if (lessonHintsOwned > 0) AmberStreak.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.testTag("lesson_hint_button")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Rounded.Lightbulb, contentDescription = "Use hint", tint = AmberStreak, modifier = Modifier.size(15.dp))
                                    Text(
                                        text = "হিন্ট ($lessonHintsOwned)",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    if (showHintText) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = AmberStreak.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, AmberStreak),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "💡 হিন্ট: ${exercise.explanationBn}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    Text(
                        text = exercise.instructionBn,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    when (exercise) {
                        is Exercise.ChooseTranslation -> {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = exercise.promptText,
                                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                        color = RoyalBlue
                                    )
                                    if (exercise.pronunciationHint.isNotBlank()) {
                                        Text(
                                            text = exercise.pronunciationHint,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = SubtleViolet
                                        )
                                    }
                                    exercise.speakText?.let { audio ->
                                        AudioPlayRow(
                                            onPlayNormal = { speechHelper.speak(audio, false, soundEnabled) },
                                            onPlaySlow = { speechHelper.speak(audio, true, soundEnabled) }
                                        )
                                    }
                                }
                            }
                            BigChoiceTileGrid(
                                options = exercise.options,
                                selectedIndex = selectedOptionIndex,
                                enabled = !hasChecked,
                                onSelect = { selectedOptionIndex = it }
                            )
                        }

                        is Exercise.MatchPairs -> {
                            MatchPairsInteractive(
                                pairs = exercise.pairs,
                                shuffledRight = shuffledRight,
                                selectedLeft = selectedLeft,
                                matchedLeft = matchedLeft.toSet(),
                                onSelectLeft = { selectedLeft = it },
                                onSelectRight = { bn ->
                                    val left = selectedLeft
                                    if (left != null) {
                                        val isMatch = exercise.pairs.any { it.first == left && it.second == bn }
                                        if (isMatch) {
                                            matchedLeft.add(left)
                                            selectedLeft = null
                                            if (matchedLeft.size == exercise.pairs.size && !hasChecked) {
                                                submitCheck(exercise)
                                            }
                                        } else {
                                            selectedLeft = null
                                        }
                                    }
                                }
                            )
                        }

                        is Exercise.ArrangeWords -> {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = exercise.promptBn,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = RoyalBlue,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                            WordBankBuilder(
                                selectedWords = builtWords,
                                availableWords = remainingWords,
                                onAddWord = { idx, w ->
                                    if (!hasChecked) {
                                        remainingWords.removeAt(idx)
                                        builtWords.add(w)
                                    }
                                },
                                onRemoveWord = { idx, w ->
                                    if (!hasChecked) {
                                        builtWords.removeAt(idx)
                                        remainingWords.add(w)
                                    }
                                }
                            )
                        }

                        is Exercise.FillBlank -> {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = exercise.sentenceWithBlank.replace("___", selectedBlankOption.ifEmpty { "____" }),
                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                        color = RoyalBlue
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = exercise.sentenceBn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            exercise.options.forEach { opt ->
                                OptionChoiceButton(opt, selectedBlankOption == opt, !hasChecked) {
                                    selectedBlankOption = opt
                                }
                            }
                        }

                        is Exercise.IdentifySpelling -> {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "বাংলা অর্থ: ${exercise.meaningBn}",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SubtleViolet,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                            BigChoiceTileGrid(
                                options = exercise.options,
                                selectedIndex = selectedOptionIndex,
                                enabled = !hasChecked,
                                onSelect = { selectedOptionIndex = it }
                            )
                        }

                        is Exercise.ListenAndChoose -> {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "বাটনে ট্যাপ করে মন দিয়ে শোনো",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    AudioPlayRow(
                                        onPlayNormal = { speechHelper.speak(exercise.audioText, false, soundEnabled) },
                                        onPlaySlow = { speechHelper.speak(exercise.audioText, true, soundEnabled) }
                                    )
                                }
                            }
                            BigChoiceTileGrid(
                                options = exercise.options,
                                selectedIndex = selectedOptionIndex,
                                enabled = !hasChecked,
                                onSelect = { selectedOptionIndex = it }
                            )
                        }

                        is Exercise.TranslateBnToEn -> {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = exercise.banglaSentence,
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = RoyalBlue,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                            TranslationInputArea(
                                typedText = typedTranslation,
                                hintWords = exercise.hintWords,
                                onTextChange = { if (!hasChecked) typedTranslation = it }
                            )
                        }

                        is Exercise.FixGrammar -> {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = CoralSoft.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "✗ ${exercise.wrongSentence}",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = CoralDark,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                            BigChoiceTileGrid(
                                options = exercise.options,
                                selectedIndex = selectedOptionIndex,
                                enabled = !hasChecked,
                                onSelect = { selectedOptionIndex = it }
                            )
                        }

                        is Exercise.ReadAndAnswer -> {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = exercise.passageEn,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = exercise.passageBn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = "প্রশ্ন: ${exercise.questionBn}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                        color = RoyalBlue
                                    )
                                }
                            }
                            BigChoiceTileGrid(
                                options = exercise.options,
                                selectedIndex = selectedOptionIndex,
                                enabled = !hasChecked,
                                onSelect = { selectedOptionIndex = it }
                            )
                        }

                        is Exercise.SpeakPhrase -> {
                            SpeakingExerciseCard(
                                phraseEn = exercise.phraseEn,
                                phraseBn = exercise.phraseBn,
                                pronunciationBn = exercise.pronunciationBn,
                                isListening = isListening,
                                spokenText = spokenText,
                                scorePercent = speakScore,
                                speechError = speakError,
                                onPlayNormal = { speechHelper.speak(exercise.phraseEn, false, soundEnabled) },
                                onPlaySlow = { speechHelper.speak(exercise.phraseEn, true, soundEnabled) },
                                onMicClick = {
                                    if (isListening) {
                                        speechHelper.stopListening()
                                    } else {
                                        val granted = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.RECORD_AUDIO
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (granted) {
                                            speechHelper.startListening(
                                                onResult = { heard ->
                                                    spokenText = heard
                                                    val eval = speechHelper.evaluatePronunciation(heard, exercise.phraseEn)
                                                    speakScore = eval.scorePercent
                                                    speakError = null
                                                    onSpeakingComplete(exercise.phraseEn, eval.scorePercent)
                                                },
                                                onError = { err -> speakError = err }
                                            )
                                        } else {
                                            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    }
                                },
                                onMarkPracticed = {
                                    if (!hasChecked) {
                                        onSpeakingComplete(exercise.phraseEn, 80)
                                        submitCheck(exercise)
                                    }
                                }
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                }

                // Bottom Check / Feedback Panel
                AnimatedVisibility(visible = hasChecked) {
                    Surface(
                        color = if (isAnswerCorrect) EmeraldSoft else CoralSoft,
                        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (isAnswerCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                    contentDescription = null,
                                    tint = if (isAnswerCorrect) EmeraldDark else CoralDark
                                )
                                Text(
                                    text = if (isAnswerCorrect) "শাবাশ রবিন ভাই! একদম সঠিক।" else "চিন্তা করো না, পরের বার ঠিক হবে!",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = if (isAnswerCorrect) EmeraldDark else CoralDark
                                )
                            }
                            Text(
                                text = exercise.explanationBn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (isAnswerCorrect) EmeraldDark else CoralDark
                            )
                            Button(
                                onClick = ::goNext,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isAnswerCorrect) EmeraldSuccess else CoralHeart
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("lesson_continue_button")
                            ) {
                                Text(
                                    text = if (currentIndex < activeExercises.lastIndex) "পরবর্তী প্রশ্ন (${currentIndex + 2}/${activeExercises.size})" else "ফলাফল দেখো",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                if (!hasChecked && exercise !is Exercise.SpeakPhrase) {
                    val canCheck = when (exercise) {
                        is Exercise.ChooseTranslation,
                        is Exercise.IdentifySpelling,
                        is Exercise.ListenAndChoose,
                        is Exercise.FixGrammar,
                        is Exercise.ReadAndAnswer -> selectedOptionIndex != -1
                        is Exercise.FillBlank -> selectedBlankOption.isNotBlank()
                        is Exercise.ArrangeWords -> builtWords.isNotEmpty()
                        is Exercise.TranslateBnToEn -> typedTranslation.isNotBlank()
                        is Exercise.MatchPairs -> matchedLeft.size == exercise.pairs.size
                        is Exercise.SpeakPhrase -> true
                    }
                    Box(modifier = Modifier.padding(16.dp)) {
                        GradientPrimaryButton(
                            text = "যাচাই করো",
                            enabled = canCheck,
                            colors = listOf(SubtleViolet, RoyalBlue),
                            onClick = { submitCheck(exercise) },
                            modifier = Modifier.testTag("check_answer_button")
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonCompleteView(
    lesson: LessonInfo,
    correct: Int,
    wrong: Int,
    xpBoostApplied: Boolean = false,
    mistakes: List<MistakeRecord>,
    onRetry: () -> Unit,
    onDone: () -> Unit
) {
    val total = (correct + wrong).coerceAtLeast(1)
    val score = ((correct.toFloat() / total) * 100).toInt()
    val stars = when {
        score >= 85 -> 3
        score >= 60 -> 2
        else -> 1
    }
    val coinsEarned = when (stars) {
        3 -> 30
        2 -> 20
        else -> 10
    }
    val displayedXp = if (xpBoostApplied) lesson.xpReward * 2 else lesson.xpReward
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(AmberStreak.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = "Lesson complete trophy",
                tint = AmberStreak,
                modifier = Modifier.size(52.dp)
            )
        }
        Text(
            text = "অভিনন্দন রবিন ভাই! 🎉",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
        Text(
            text = "⭐".repeat(stars) + "☆".repeat(3 - stars),
            style = MaterialTheme.typography.headlineSmall,
            color = AmberStreak,
            textAlign = TextAlign.Center
        )
        Text(
            text = "${lesson.titleBn} • ১৫টি অনুশীলন সম্পন্ন" + if (xpBoostApplied) " (২x XP বুস্ট!)" else "",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ResultStatCard("সঠিক", "$correct/$total", EmeraldSuccess, Modifier.weight(1f))
            ResultStatCard("কয়েন", "+$coinsEarned", AmberStreak, Modifier.weight(1f))
            ResultStatCard("XP", "+$displayedXp", SubtleViolet, Modifier.weight(1f))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ResultStatCard("মোট স্কোর", "$score%", RoyalBlue, Modifier.weight(1f))
            ResultStatCard("ভুল", "$wrong", CoralHeart, Modifier.weight(1f))
        }

        if (mistakes.isNotEmpty()) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = CoralSoft.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, CoralHeart.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "ভুল হওয়া প্রশ্নগুলো (${mistakes.size}টি):",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = CoralDark
                    )
                    mistakes.forEach { m ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "প্রশ্ন ${m.questionNumber}: ${m.prompt}",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "সঠিক উত্তর: ${m.correctAnswer}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = EmeraldDark
                                )
                                Text(
                                    text = m.explanationBn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        GradientPrimaryButton(
            text = "আবার চেষ্টা করো (১৫টি প্রশ্ন)",
            colors = listOf(SubtleViolet, RoyalBlue),
            onClick = onRetry,
            modifier = Modifier.testTag("lesson_retry_button")
        )
        GradientPrimaryButton(
            text = "ফিরে যাও",
            colors = listOf(EmeraldSuccess, EmeraldDark),
            onClick = onDone,
            modifier = Modifier.testTag("lesson_done_button")
        )
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun ResultStatCard(label: String, value: String, color: Color, modifier: Modifier) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, color.copy(alpha = 0.35f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = color
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
