package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.data.curriculum.WorkplaceCatalog
import com.example.data.model.RoleplayScenario
import com.example.data.model.WorkplacePath
import com.example.speech.PronunciationResult
import com.example.speech.SpeechHelper
import com.example.ui.components.AppCoilImage
import com.example.ui.components.AudioPlayRow
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CoralHeart
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SubtleViolet

private data class SpeakingDrill(
    val id: String,
    val level: String,
    val textEn: String,
    val textBn: String,
    val pronunciationBn: String
)

private val dailySpeakingDrills = listOf(
    SpeakingDrill("sd1", "Zero Start", "I need water, please.", "আমার পানি দরকার, দয়া করে।", "আই নিড ওয়াটার, প্লিজ"),
    SpeakingDrill("sd2", "Beginner", "My name is Robin. I am from Bangladesh.", "আমার নাম রবিন। আমি বাংলাদেশ থেকে এসেছি।", "মাই নেইম ইজ রবিন। আই অ্যাম ফ্রম বাংলাদেশ"),
    SpeakingDrill("sd3", "Workplace", "Please speak slowly. I am still learning English.", "দয়া করে ধীরে বলুন। আমি এখনো ইংরেজি শিখছি।", "প্লিজ স্পিক স্লোলি। আই অ্যাম স্টিল লার্নিং ইংলিশ"),
    SpeakingDrill("sd4", "Supervisor", "Sir, I have finished my work. What should I do next?", "স্যার, আমি কাজ শেষ করেছি। এখন কী করবো?", "স্যার, আই হ্যাভ ফিনিশড মাই ওয়ার্ক। হোয়াট শুড আই ডু নেক্সট?"),
    SpeakingDrill("sd5", "Emergency", "Excuse me, I need a doctor. I have a fever.", "শুনুন, আমার ডাক্তার দরকার। আমার জ্বর হয়েছে।", "এক্সকিউজ মি, আই নিড আ ডক্টর। আই হ্যাভ আ ফিভার")
)

@Composable
fun SpeakingAcademyScreen(
    speechHelper: SpeechHelper,
    soundEnabled: Boolean,
    onRecordPractice: (String, Int) -> Unit,
    onRecordListening: (String, Boolean) -> Unit = { _, _ -> },
    onStartAiRoleplay: (String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Speaking, 1 = Listening, 2 = Middle East Work
    var activeDrillId by remember { mutableStateOf(dailySpeakingDrills.first().id) }
    var lastResult by remember { mutableStateOf<PronunciationResult?>(null) }
    var speechError by remember { mutableStateOf<String?>(null) }
    var typedFallback by remember { mutableStateOf("") }
    var expandedPathId by remember { mutableStateOf<String?>("petrol_station") }
    var expandedRoleplayId by remember { mutableStateOf<String?>(null) }

    val isListening by speechHelper.isListening.collectAsState()
    val speakingState by speechHelper.speakingState.collectAsState()
    val context = LocalContext.current

    val activeDrill = dailySpeakingDrills.find { it.id == activeDrillId } ?: dailySpeakingDrills.first()

    val micLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechHelper.startListening(
                onResult = { heard ->
                    val eval = speechHelper.evaluatePronunciation(heard, activeDrill.textEn)
                    speechHelper.markResultState(eval.scorePercent >= 50)
                    lastResult = eval
                    speechError = null
                    onRecordPractice(activeDrill.textEn, eval.scorePercent)
                },
                onError = { speechError = it }
            )
        } else {
            speechError = "মাইক্রোফোন অনুমতি দেওয়া হয়নি। নিচে লিখে বা অডিও শুনে এগিয়ে যাও!"
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "স্পিকিং ও বিদেশি কাজ",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        shape = SegmentedButtonDefaults.itemShape(0, 3),
                        modifier = Modifier.testTag("tab_speaking_academy")
                    ) {
                        Text("বলা", maxLines = 1)
                    }
                    SegmentedButton(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        shape = SegmentedButtonDefaults.itemShape(1, 3),
                        modifier = Modifier.testTag("tab_listening_academy")
                    ) {
                        Text("শোনা", maxLines = 1)
                    }
                    SegmentedButton(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        shape = SegmentedButtonDefaults.itemShape(2, 3),
                        modifier = Modifier.testTag("tab_middle_east_jobs")
                    ) {
                        Text("কাজের পাঠ", maxLines = 1)
                    }
                }
            }
        }

        if (selectedTab == 0) {
            // Speaking Banner
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box {
                        AppCoilImage(
                            resId = R.drawable.img_speaking_banner,
                            contentDescription = "Listening and speaking studio",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 7.5f)
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(Color.Black.copy(alpha = 0.25f))
                                .padding(16.dp),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Column {
                                Text(
                                    text = "Listening & Speaking Academy",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                                Text(
                                    text = "ধীরে শোনো, মাইকে বলো, আত্মবিশ্বাস বাড়াও!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }
                    }
                }
            }

            // Active Listen & Repeat Mic Card (Inspired by reference orange/waveform speaking screen!)
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, com.example.ui.theme.BrandOrange.copy(alpha = 0.3f)),
                    shadowElevation = 3.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    androidx.compose.ui.graphics.Brush.linearGradient(
                                        listOf(com.example.ui.theme.BrandOrange, Color(0xFFFF5722))
                                    )
                                )
                                .padding(horizontal = 20.dp, vertical = 20.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color.White.copy(alpha = 0.24f)
                                ) {
                                    Text(
                                        text = activeDrill.level,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = activeDrill.textEn,
                                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                                Text(
                                    text = activeDrill.textBn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.92f)
                                )
                                Spacer(Modifier.height(4.dp))
                                com.example.ui.components.ColorfulWaveform(
                                    active = isListening,
                                    barColor = Color.White
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "উচ্চারণ: ${activeDrill.pronunciationBn}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = SubtleViolet
                            )
                            AudioPlayRow(
                                onPlayNormal = { speechHelper.speak(activeDrill.textEn, false, soundEnabled) },
                                onPlaySlow = { speechHelper.speak(activeDrill.textEn, true, soundEnabled) }
                            )
                            Spacer(Modifier.height(2.dp))
                            Box(
                                modifier = Modifier
                                    .size(92.dp)
                                    .clip(CircleShape)
                                    .background(com.example.ui.theme.BrandOrangeSoft),
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(72.dp)
                                        .clip(CircleShape)
                                        .background(if (isListening) CoralHeart else com.example.ui.theme.BrandOrange)
                                        .clickable {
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
                                                            val eval = speechHelper.evaluatePronunciation(heard, activeDrill.textEn)
                                                            lastResult = eval
                                                            speechError = null
                                                            onRecordPractice(activeDrill.textEn, eval.scorePercent)
                                                        },
                                                        onError = { speechError = it }
                                                    )
                                                } else {
                                                    micLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                                }
                                            }
                                        }
                                        .testTag("speaking_mic_button"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                        contentDescription = "Microphone speak",
                                        tint = Color.White,
                                        modifier = Modifier.size(34.dp)
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = when (speakingState) {
                                    com.example.speech.SpeakingState.LISTENING -> CoralHeart.copy(alpha = 0.14f)
                                    com.example.speech.SpeakingState.CORRECT -> EmeraldSoft
                                    com.example.speech.SpeakingState.MIC_UNAVAILABLE,
                                    com.example.speech.SpeakingState.TRY_AGAIN -> com.example.ui.theme.GameGoldSoft
                                    else -> MaterialTheme.colorScheme.primaryContainer
                                }
                            ) {
                                Text(
                                    text = speakingState.labelBn,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = when (speakingState) {
                                        com.example.speech.SpeakingState.LISTENING -> CoralHeart
                                        com.example.speech.SpeakingState.CORRECT -> EmeraldDark
                                        com.example.speech.SpeakingState.MIC_UNAVAILABLE,
                                        com.example.speech.SpeakingState.TRY_AGAIN -> com.example.ui.theme.GameGoldDark
                                        else -> RoyalBlue
                                    },
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                )
                            }

                            lastResult?.let { res ->
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (res.scorePercent >= 50) EmeraldSoft else com.example.ui.theme.GameGoldSoft,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = "শব্দ মিল: ${res.matchedWords}/${res.totalWords} (${res.scorePercent}%) • ${res.feedbackBn}",
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                            color = if (res.scorePercent >= 50) EmeraldDark else com.example.ui.theme.GameGoldDark
                                        )
                                        Text(
                                            text = "শনাক্ত করা লেখা: \"${res.spokenText}\"",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                            speechError?.let { err ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = com.example.ui.theme.GameCoralSoft,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = err,
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                        color = CoralHeart,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }

                            // Always-available typing fallback (when mic denied/unavailable or noisy room)
                            androidx.compose.material3.OutlinedTextField(
                                value = typedFallback,
                                onValueChange = { typedFallback = it },
                                label = { Text("মাইক ছাড়া লিখেও অনুশীলন করো") },
                                placeholder = { Text(activeDrill.textEn) },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("speaking_typed_fallback_input")
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = {
                                        if (typedFallback.isNotBlank()) {
                                            val eval = speechHelper.evaluatePronunciation(typedFallback, activeDrill.textEn)
                                            speechHelper.markResultState(eval.scorePercent >= 50)
                                            lastResult = eval
                                            speechError = null
                                            onRecordPractice(activeDrill.textEn, eval.scorePercent)
                                        }
                                    },
                                    enabled = typedFallback.isNotBlank(),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f).testTag("speaking_typed_check_button")
                                ) {
                                    Text("লেখা যাচাই", maxLines = 1)
                                }
                                androidx.compose.material3.OutlinedButton(
                                    onClick = {
                                        val nextIdx = (dailySpeakingDrills.indexOfFirst { it.id == activeDrillId } + 1) % dailySpeakingDrills.size
                                        activeDrillId = dailySpeakingDrills[nextIdx].id
                                        lastResult = null
                                        speechError = null
                                        typedFallback = ""
                                        speechHelper.resetState()
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f).testTag("speaking_skip_button")
                                ) {
                                    Text("পরের বাক্য", maxLines = 1)
                                }
                            }
                            Spacer(Modifier.height(4.dp))
                        }
                    }
                }
            }

            // Drill Picker
            item {
                SectionHeader(
                    title = "ধাপে ধাপে বলার অনুশীলন",
                    subtitle = "সহজ শব্দ থেকে কাজের কথোপকথনে যাও"
                )
            }
            items(dailySpeakingDrills, key = { it.id }) { drill ->
                val selected = drill.id == activeDrillId
                Surface(
                    onClick = {
                        activeDrillId = drill.id
                        lastResult = null
                        speechError = null
                    },
                    shape = RoundedCornerShape(16.dp),
                    color = if (selected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        1.dp,
                        if (selected) RoyalBlue else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = drill.level,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = SubtleViolet
                            )
                            Text(
                                text = drill.textEn,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = drill.textBn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { speechHelper.speak(drill.textEn, false, soundEnabled) }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "Listen",
                                tint = RoyalBlue
                            )
                        }
                    }
                }
            }

            // AI Conversation Partner CTA
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = SubtleViolet, modifier = Modifier.size(28.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "আরিয়ান গুরুর সাথে কথা বলো",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "বাস্তব জীবনের কথোপকথন প্র্যাকটিস করো",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Button(
                            onClick = { onStartAiRoleplay("চলো আমার সাথে একটি চাকরির ইন্টারভিউ রোলপ্লে প্র্যাকটিস করি। সহজ ইংরেজিতে প্রশ্ন করো ও বাংলায় সাহায্য করো।") },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SubtleViolet)
                        ) {
                            Text("শুরু")
                        }
                    }
                }
            }
        } else if (selectedTab == 1) {
            item {
                ListeningAcademySection(
                    onPlayAudio = { txt, slow -> speechHelper.speak(txt, slow, soundEnabled) },
                    onRecordListening = onRecordListening
                )
            }
        } else {
            // Middle East Foreign-Work Hero
            item {
                Surface(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                    Box {
                        AppCoilImage(
                            resId = R.drawable.img_workplace_hero,
                            contentDescription = "Middle East foreign work English paths",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 8f)
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(Color.Black.copy(alpha = 0.25f))
                                .padding(16.dp),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Column {
                                Text(
                                    text = "Middle East Work English",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                                Text(
                                    text = "৮টি কাজের বিশেষায়িত পাঠ ও বাস্তব রোলপ্লে",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }
                    }
                }
            }

            item {
                SectionHeader(
                    title = "কাজের খাত বেছে নাও (৮টি)",
                    subtitle = "দরকারি বাক্য, বাংলা উচ্চারণ ও রোলপ্লে"
                )
            }

            items(WorkplaceCatalog.allPaths, key = { it.id }) { path ->
                WorkplacePathCard(
                    path = path,
                    expanded = expandedPathId == path.id,
                    onToggle = { expandedPathId = if (expandedPathId == path.id) null else path.id },
                    onPlayAudio = { txt, slow -> speechHelper.speak(txt, slow, soundEnabled) },
                    onAiRoleplay = {
                        onStartAiRoleplay("${path.titleEn} (${path.titleBn}) কাজের জন্য একজন সুপারভাইজারের সাথে আমার রোলপ্লে প্র্যাকটিস করাও। সহজ ইংরেজিতে শুরু করো।")
                    }
                )
            }

            item {
                Spacer(Modifier.height(6.dp))
                SectionHeader(
                    title = "জরুরি সার্ভাইভাল রোলপ্লে",
                    subtitle = "এয়ারপোর্ট, হাসপাতাল, বেতন ও ওভারটাইম"
                )
            }

            items(WorkplaceCatalog.survivalRoleplays, key = { it.id }) { rp ->
                RoleplayCard(
                    scenario = rp,
                    expanded = expandedRoleplayId == rp.id,
                    onToggle = { expandedRoleplayId = if (expandedRoleplayId == rp.id) null else rp.id },
                    onPlayAudio = { txt, slow -> speechHelper.speak(txt, slow, soundEnabled) }
                )
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun WorkplacePathCard(
    path: WorkplacePath,
    expanded: Boolean,
    onToggle: () -> Unit,
    onPlayAudio: (String, Boolean) -> Unit,
    onAiRoleplay: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Work, contentDescription = null, tint = RoyalBlue)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = path.titleBn,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${path.titleEn} • ${path.subtitleBn}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    path.phrases.forEach { p ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = p.english,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = RoyalBlue
                                    )
                                    Text(
                                        text = p.banglaMeaning,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "উচ্চারণ: ${p.banglaPronunciation}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SubtleViolet
                                    )
                                }
                                IconButton(onClick = { onPlayAudio(p.english, false) }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", tint = RoyalBlue)
                                }
                            }
                        }
                    }
                    // Roleplay inside path
                    Text(
                        text = "রোলপ্লে: ${path.roleplay.titleBn}",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    path.roleplay.lines.forEach { line ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (line.isLearner) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                            else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = line.speakerEn,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = if (line.isLearner) RoyalBlue else SubtleViolet
                                    )
                                    Text(
                                        text = line.textEn,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = line.textBn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(onClick = { onPlayAudio(line.textEn, true) }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen slow", tint = RoyalBlue, modifier = Modifier.size(20.dp))
                                }
                            }
                        }
                    }
                    Button(
                        onClick = onAiRoleplay,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SubtleViolet),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("আরিয়ান গুরুর সাথে এই রোলপ্লে করো")
                    }
                }
            }
        }
    }
}

@Composable
private fun RoleplayCard(
    scenario: RoleplayScenario,
    expanded: Boolean,
    onToggle: () -> Unit,
    onPlayAudio: (String, Boolean) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = scenario.titleBn,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = scenario.contextBn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null
                )
            }
            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    scenario.lines.forEach { line ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (line.isLearner) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${line.speakerEn}: ${line.textEn}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                                    )
                                    Text(
                                        text = line.textBn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "উচ্চারণ: ${line.pronunciationBn}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SubtleViolet
                                    )
                                }
                                IconButton(onClick = { onPlayAudio(line.textEn, false) }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", tint = RoyalBlue, modifier = Modifier.size(20.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
