package com.example.ui.screens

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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ai.GeneratedQuizQuestion
import com.example.data.model.ChatUiMessage
import com.example.ui.AiTutorViewModel
import com.example.ui.QuizGenState
import com.example.ui.components.AriyanAvatar
import com.example.ui.theme.CoralDark
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SubtleViolet

private val quickTutorPrompts = listOf(
    "পেট্রল পাম্প রোলপ্লে করাও",
    "দোকানের কাস্টমার রোলপ্লে করাও",
    "ম্যানেজারের সাথে কথা বলাও",
    "আমার বাক্য ঠিক করো: I go work yesterday.",
    "দুবাইয়ের কাজের ইন্টারভিউ প্র্যাকটিস",
    "৫টি নতুন শব্দ দাও"
)

@Composable
fun AiTutorScreen(
    viewModel: AiTutorViewModel,
    learnerLevel: String,
    completedModules: Int,
    weakAreas: List<String>,
    pendingPrompt: String?,
    onConsumePendingPrompt: () -> Unit,
    onSpeakEnglish: (String) -> Unit
) {
    val messages by viewModel.messages.collectAsState()
    val isSending by viewModel.isSending.collectAsState()
    val streamingText by viewModel.streamingText.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val quizState by viewModel.quizState.collectAsState()

    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(pendingPrompt) {
        if (!pendingPrompt.isNullOrBlank()) {
            viewModel.sendMessage(pendingPrompt, learnerLevel, completedModules)
            onConsumePendingPrompt()
        }
    }

    LaunchedEffect(messages.size, streamingText) {
        if (messages.isNotEmpty() || streamingText != null) {
            listState.animateScrollToItem((messages.size).coerceAtLeast(0))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Tutor Header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AriyanAvatar(size = 46.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Ariyan Riyad • Personal Mentor",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = SubtleViolet,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = "আমি আরিয়ান রিয়াদ, রবিনের ইংরেজি শেখার সঙ্গী।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = {
                    viewModel.generateMiniQuiz("Everyday & Workplace English", learnerLevel, weakAreas)
                }) {
                    Icon(
                        imageVector = Icons.Rounded.Quiz,
                        contentDescription = "Start mini quiz",
                        tint = SubtleViolet
                    )
                }
                if (messages.isNotEmpty()) {
                    IconButton(onClick = { viewModel.clearChat() }) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteSweep,
                            contentDescription = "Clear chat",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Chat Feed
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Exact required AI tutor intro bubble
            item {
                MentorBubble(
                    message = ChatUiMessage(
                        role = "model",
                        text = "আমি তোমার ইংরেজি শেখার সঙ্গী। চলো রবিন, একসঙ্গে ইংরেজি শিখি!\n\nযেকোনো প্রশ্ন বাংলায় লেখো, ভুল ইংরেজি বাক্য দাও, অথবা বলো 'ইন্টারভিউ প্র্যাকটিস করাও'—আমি সহজ বাংলায় বুঝিয়ে দেবো।"
                    ),
                    onSpeak = { onSpeakEnglish("I am your English learning partner. Let's learn English together, Robin!") }
                )
            }

            // Mini-Quiz Panel (Offline AriyanCoachEngine)
            if (quizState !is QuizGenState.Idle) {
                item {
                    AiQuizPanel(
                        state = quizState,
                        onDismiss = { viewModel.resetQuiz() },
                        onRetry = { viewModel.generateMiniQuiz("Everyday & Workplace English", learnerLevel, weakAreas) },
                        onComplete = { score, total -> viewModel.rewardQuizCompletion(score, total) }
                    )
                }
            }

            items(messages, key = { it.id }) { msg ->
                if (msg.role == "user") {
                    UserBubble(msg.text)
                } else {
                    MentorBubble(msg, onSpeak = { onSpeakEnglish(msg.text) })
                }
            }

            if (streamingText != null) {
                item {
                    if (streamingText.isNullOrBlank()) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                Text("আরিয়ান লিখছে...", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    } else {
                        MentorBubble(
                            message = ChatUiMessage(role = "model", text = streamingText.orEmpty(), isStreaming = true),
                            onSpeak = null
                        )
                    }
                }
            }

            if (!errorMessage.isNullOrBlank()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = CoralSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = errorMessage.orEmpty(),
                                style = MaterialTheme.typography.bodySmall,
                                color = CoralDark,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { viewModel.clearError() }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Dismiss error", tint = CoralDark)
                            }
                        }
                    }
                }
            }
        }

        // Quick Action Prompt Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(quickTutorPrompts) { prompt ->
                Surface(
                    onClick = {
                        viewModel.sendMessage(prompt, learnerLevel, completedModules)
                    },
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, RoyalBlue.copy(alpha = 0.25f))
                ) {
                    Text(
                        text = prompt,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Message Input Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("বাংলা বা ইংরেজিতে জিজ্ঞাসা করো...") },
                    shape = RoundedCornerShape(24.dp),
                    maxLines = 3,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_chat_input")
                )
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(if (inputText.isNotBlank() && !isSending) RoyalBlue else MaterialTheme.colorScheme.surfaceContainerHigh),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(
                        onClick = {
                            val toSend = inputText
                            inputText = ""
                            viewModel.sendMessage(toSend, learnerLevel, completedModules)
                        },
                        enabled = inputText.isNotBlank() && !isSending,
                        modifier = Modifier.testTag("ai_chat_send_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = "Send message",
                            tint = if (inputText.isNotBlank() && !isSending) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UserBubble(text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Surface(
            shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp, bottomStart = 18.dp, bottomEnd = 4.dp),
            color = RoyalBlue,
            modifier = Modifier.fillMaxWidth(0.82f)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
            )
        }
    }
}

@Composable
private fun MentorBubble(
    message: ChatUiMessage,
    onSpeak: (() -> Unit)?
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        AriyanAvatar(size = 34.dp, showRing = false)
        Spacer(Modifier.width(8.dp))
        Surface(
            shape = RoundedCornerShape(topStart = 4.dp, topEnd = 18.dp, bottomStart = 18.dp, bottomEnd = 18.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.weight(1f, fill = false)
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (onSpeak != null && !message.isStreaming) {
                    Spacer(Modifier.height(4.dp))
                    IconButton(onClick = onSpeak) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Read message aloud",
                            tint = RoyalBlue,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AiQuizPanel(
    state: QuizGenState,
    onDismiss: () -> Unit,
    onRetry: () -> Unit,
    onComplete: (Int, Int) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, SubtleViolet.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "আরিয়ান গুরুর মিনি-কুইজ",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = SubtleViolet
                )
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close quiz")
                }
            }
            when (state) {
                is QuizGenState.Loading -> {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        Text("তোমার জন্য কুইজ তৈরি হচ্ছে...", style = MaterialTheme.typography.bodyMedium)
                    }
                }
                is QuizGenState.Error -> {
                    Text(state.message, style = MaterialTheme.typography.bodySmall, color = CoralDark)
                    Button(onClick = onRetry, shape = RoundedCornerShape(10.dp)) { Text("আবার চেষ্টা করো") }
                }
                is QuizGenState.Success -> {
                    MiniQuizRunner(state.questions, onComplete)
                }
                QuizGenState.Idle -> Unit
            }
        }
    }
}

@Composable
private fun MiniQuizRunner(
    questions: List<GeneratedQuizQuestion>,
    onComplete: (Int, Int) -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selected by remember(index) { mutableIntStateOf(-1) }
    var finished by remember { mutableStateOf(false) }

    if (finished) {
        Surface(shape = RoundedCornerShape(14.dp), color = EmeraldSoft, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "দারুণ রবিন ভাই! কুইজে তোমার স্কোর: $score/${questions.size} 🎉",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = EmeraldDark,
                modifier = Modifier.padding(14.dp)
            )
        }
        return
    }

    val q = questions[index]
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "${index + 1}/${questions.size}. ${q.promptBn}",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
        )
        if (q.englishHint.isNotBlank()) {
            Text(text = q.englishHint, style = MaterialTheme.typography.labelLarge, color = RoyalBlue)
        }
        q.options.forEachIndexed { idx, opt ->
            OptionChoiceButton(
                text = opt,
                selected = selected == idx,
                enabled = selected == -1,
                onClick = {
                    selected = idx
                    if (idx == q.correctIndex) score++
                }
            )
        }
        if (selected != -1) {
            Text(
                text = (if (selected == q.correctIndex) "✓ " else "✗ ") + q.explanationBn,
                style = MaterialTheme.typography.bodySmall,
                color = if (selected == q.correctIndex) EmeraldDark else CoralDark
            )
            Button(
                onClick = {
                    if (index < questions.lastIndex) index++
                    else {
                        finished = true
                        onComplete(score, questions.size)
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SubtleViolet),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (index < questions.lastIndex) "পরের প্রশ্ন" else "সম্পন্ন")
            }
        }
    }
}
