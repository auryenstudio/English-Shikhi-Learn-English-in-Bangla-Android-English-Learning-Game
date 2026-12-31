package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.AudioPlayRow
import com.example.ui.theme.GameCoralDark
import com.example.ui.theme.GameCoralSoft
import com.example.ui.theme.GameMint
import com.example.ui.theme.GameMintDark
import com.example.ui.theme.GameMintSoft
import com.example.ui.theme.GamePurple

private data class ListeningDrill(
    val id: String,
    val contextBn: String,
    val audioEn: String,
    val optionsBn: List<String>,
    val correctIndex: Int,
    val explanationBn: String
)

private val listeningDrills = listOf(
    ListeningDrill(
        "ld1", "পেট্রল পাম্প",
        "Petrol or diesel?",
        listOf("পেট্রল নাকি ডিজেল?", "রসিদ লাগবে?", "দাম কত?", "দোকান কোথায়?"),
        0, "কাস্টমারের জ্বালানির ধরন জানতে এই প্রশ্ন করা হয়।"
    ),
    ListeningDrill(
        "ld2", "পেট্রল পাম্প",
        "Would you like a receipt?",
        listOf("আপনি কি রসিদ চান?", "আপনি কি পানি চান?", "আপনি কোথায় থাকেন?", "ইঞ্জিন বন্ধ করুন।"),
        0, "পেমেন্ট শেষে ভদ্রভাবে রসিদ অফার করা হয়।"
    ),
    ListeningDrill(
        "ld3", "দোকান",
        "Sorry, it is out of stock.",
        listOf("দুঃখিত, স্টক শেষ।", "ধন্যবাদ, আবার আসুন।", "এটার দাম দশ রিয়াল।", "ব্যাগে রাখুন।"),
        0, "'Out of stock' অর্থ পণ্যটি এখন দোকানে নেই।"
    ),
    ListeningDrill(
        "ld4", "দৈনন্দিন",
        "Please wait a moment.",
        listOf("দয়া করে একটু অপেক্ষা করুন।", "দয়া করে বাইরে যান।", "তাড়াতাড়ি আসুন।", "এটি খুব গরম।"),
        0, "কাস্টমারকে বিনয়ীভাবে অপেক্ষা করতে বলার সেরা উপায়।"
    ),
    ListeningDrill(
        "ld5", "দিকনির্দেশনা",
        "Where is the nearest shop?",
        listOf("সবচেয়ে কাছের দোকান কোথায়?", "পেমেন্ট গ্রহণ হয়নি।", "আমার নাম রবিন।", "আজ আমার ছুটির দিন।"),
        0, "কাছের দোকান খুঁজে পেতে এটি খুব কাজের প্রশ্ন।"
    ),
    ListeningDrill(
        "ld6", "পেট্রল পাম্প",
        "Your tank is full.",
        listOf("আপনার ট্যাংক ভর্তি হয়ে গেছে।", "ইঞ্জিন বন্ধ করুন।", "ধূমপান নিষেধ।", "দরজা খুলুন।"),
        0, "তেল ভরা শেষ হলে এই বাক্যটি বলা হয়।"
    ),
    ListeningDrill(
        "ld7", "দৈনন্দিন",
        "I work at a petrol station.",
        listOf("আমি একটি পেট্রল পাম্পে কাজ করি।", "আমি বাড়িতে রান্না করি।", "আমার একটু পানি দরকার।", "আজ বৃষ্টি হচ্ছে।"),
        0, "নিজের কাজ পরিচয় দিতে সহজ ও স্পষ্ট বাক্য।"
    )
)

@Composable
fun ListeningAcademySection(
    onPlayAudio: (String, Boolean) -> Unit,
    onRecordListening: (String, Boolean) -> Unit
) {
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableIntStateOf(-1) }
    var checked by remember { mutableStateOf(false) }

    val drill = listeningDrills[index % listeningDrills.size]

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, GameMint.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = GameMintSoft
                ) {
                    Text(
                        text = "${drill.contextBn} • ${(index % listeningDrills.size) + 1}/${listeningDrills.size}",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = GameMintDark,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = "অডিও শুনে সঠিক বাংলা অর্থ বেছে নাও:",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                AudioPlayRow(
                    onPlayNormal = { onPlayAudio(drill.audioEn, false) },
                    onPlaySlow = { onPlayAudio(drill.audioEn, true) }
                )

                BigChoiceTileGrid(
                    options = drill.optionsBn,
                    selectedIndex = selected,
                    enabled = !checked,
                    onSelect = { selected = it }
                )

                if (checked) {
                    val isRight = selected == drill.correctIndex
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isRight) GameMintSoft else GameCoralSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = if (isRight) "সঠিক! \"${drill.audioEn}\"" else "সঠিক উত্তর: ${drill.optionsBn[drill.correctIndex]}",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isRight) GameMintDark else GameCoralDark
                            )
                            Text(
                                text = drill.explanationBn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    Button(
                        onClick = {
                            index += 1
                            selected = -1
                            checked = false
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GameMintDark),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("listening_next_button")
                    ) {
                        Text("পরের অডিও শোনো (+XP)")
                    }
                } else {
                    Button(
                        onClick = {
                            checked = true
                            onRecordListening(drill.audioEn, selected == drill.correctIndex)
                        },
                        enabled = selected >= 0,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GamePurple),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("listening_check_button")
                    ) {
                        Text("যাচাই করো")
                    }
                }
            }
        }
    }
}
