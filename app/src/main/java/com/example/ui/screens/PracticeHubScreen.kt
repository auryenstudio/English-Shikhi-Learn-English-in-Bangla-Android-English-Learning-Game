package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.SavedWordEntity
import com.example.data.model.VocabItem
import com.example.speech.SpeechHelper
import com.example.ui.AiTutorViewModel
import com.example.ui.MainUiState

/**
 * AR.6.0.6 Play/Practice Hub ("খেলি"):
 * Houses all 10 playable game modes, Speaking & Listening Academy,
 * verified Vocabulary/Flashcards, and Personal Mentor Ariyan Riyad.
 */
@Composable
fun PracticeHubScreen(
    state: MainUiState,
    vocabWords: List<VocabItem>,
    speechHelper: SpeechHelper,
    aiTutorViewModel: AiTutorViewModel,
    initialSegment: Int = 0,
    onSegmentChange: (Int) -> Unit = {},
    pendingPrompt: String?,
    onConsumePendingPrompt: () -> Unit,
    onRecordSpeakingPractice: (String, Int) -> Unit,
    onRecordListeningPractice: (String, Boolean) -> Unit = { _, _ -> },
    onRecordGameReward: (String, Int, Int, Int, Int, Boolean) -> Unit = { _, _, _, _, _, _ -> },
    onStartCoachRoleplay: (String) -> Unit,
    onPlayAudio: (String, Boolean) -> Unit,
    onToggleSaveWord: (VocabItem) -> Unit,
    onReviewWord: (SavedWordEntity, Int) -> Unit,
    onSaveNote: (Long, String, String) -> Unit,
    onDeleteNote: (Long) -> Unit
) {
    var segment by remember { mutableIntStateOf(initialSegment) }

    LaunchedEffect(initialSegment) {
        segment = initialSegment
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            listOf("গেম", "কথা", "শব্দ", "আরিয়ান").forEachIndexed { idx, label ->
                SegmentedButton(
                    selected = segment == idx,
                    onClick = {
                        segment = idx
                        onSegmentChange(idx)
                    },
                    shape = SegmentedButtonDefaults.itemShape(idx, 4),
                    modifier = Modifier.testTag("practice_seg_$idx")
                ) {
                    Text(label, maxLines = 1)
                }
            }
        }

        when (segment) {
            0 -> GameModesScreen(
                vocabWords = vocabWords,
                onPlayAudio = onPlayAudio,
                onOpenSpeakingTab = {
                    segment = 1
                    onSegmentChange(1)
                },
                onRewardEarned = onRecordGameReward
            )
            1 -> SpeakingAcademyScreen(
                speechHelper = speechHelper,
                soundEnabled = state.preferences.soundEnabled,
                onRecordPractice = onRecordSpeakingPractice,
                onRecordListening = onRecordListeningPractice,
                onStartAiRoleplay = onStartCoachRoleplay
            )
            2 -> VocabularyScreen(
                state = state,
                allVocabWords = vocabWords,
                onPlayAudio = onPlayAudio,
                onToggleSaveWord = onToggleSaveWord,
                onReviewWord = onReviewWord,
                onSaveNote = onSaveNote,
                onDeleteNote = onDeleteNote
            )
            else -> AiTutorScreen(
                viewModel = aiTutorViewModel,
                learnerLevel = state.levelName,
                completedModules = state.completedModulesCount,
                weakAreas = state.weakAreas,
                pendingPrompt = pendingPrompt,
                onConsumePendingPrompt = onConsumePendingPrompt,
                onSpeakEnglish = { txt -> onPlayAudio(txt, false) }
            )
        }
    }
}
