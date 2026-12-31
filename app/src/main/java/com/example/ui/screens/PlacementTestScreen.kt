package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.ReferenceCatalog
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SubtleViolet

@Composable
fun PlacementTestScreen(
    onFinish: (scorePercent: Int) -> Unit,
    onClose: () -> Unit
) {
    BackHandler { onClose() }

    val questions = ReferenceCatalog.placementQuestions
    var index by remember { mutableIntStateOf(0) }
    var selected by remember(index) { mutableIntStateOf(-1) }
    var earnedWeight by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    val totalWeight = remember { questions.sumOf { it.weight }.coerceAtLeast(1) }
    val finalPercent = ((earnedWeight.toFloat() / totalWeight) * 100).toInt().coerceIn(0, 100)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close placement test")
                }
                LinearProgressIndicator(
                    progress = { (index + if (finished) 1 else 0).toFloat() / questions.size },
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(50)),
                    color = RoyalBlue,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    strokeCap = StrokeCap.Round
                )
                Text(
                    text = "${(index + 1).coerceAtMost(questions.size)}/${questions.size}",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
            }

            if (finished) {
                val level = when {
                    finalPercent < 35 -> "Absolute Zero"
                    finalPercent < 60 -> "Beginner"
                    finalPercent < 85 -> "Elementary"
                    else -> "Workplace Ready"
                }
                val startMod = when {
                    finalPercent < 35 -> 1
                    finalPercent < 60 -> 3
                    finalPercent < 85 -> 7
                    else -> 13
                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(92.dp)
                            .clip(CircleShape)
                            .background(EmeraldSuccess.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(52.dp))
                    }
                    Spacer(Modifier.height(18.dp))
                    Text(
                        text = "তোমার লেভেল: $level",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = RoyalBlue,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "স্কোর: $finalPercent% • আরিয়ান রিয়াদ তোমার জন্য মডিউল $startMod থেকে শুরু করার পরামর্শ দিচ্ছেন!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(26.dp))
                    GradientPrimaryButton(
                        text = "ফলাফল সেভ করে শুরু করো",
                        onClick = { onFinish(finalPercent) }
                    )
                }
            } else {
                val q = questions[index]
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "দ্রুত লেভেল যাচাই (Placement Test)",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = SubtleViolet
                    )
                    Text(
                        text = q.promptBn,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    if (q.englishSnippet.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                            border = BorderStroke(1.dp, RoyalBlue.copy(alpha = 0.25f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = q.englishSnippet,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = RoyalBlue,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                    q.options.forEachIndexed { idx, opt ->
                        OptionChoiceButton(opt, selected == idx, true) { selected = idx }
                    }
                }
                Box(modifier = Modifier.padding(16.dp)) {
                    GradientPrimaryButton(
                        text = if (index < questions.lastIndex) "পরের প্রশ্ন" else "লেভেল দেখো",
                        enabled = selected != -1,
                        onClick = {
                            if (selected == q.correctIndex) earnedWeight += q.weight
                            if (index < questions.lastIndex) index++ else finished = true
                        }
                    )
                }
            }
        }
    }
}
