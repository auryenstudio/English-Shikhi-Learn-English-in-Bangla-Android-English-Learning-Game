package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.AppCoilImage
import com.example.ui.components.AriyanAvatar
import com.example.ui.components.GradientPrimaryButton
import com.example.ui.theme.GameCoral
import com.example.ui.theme.GameCream
import com.example.ui.theme.GameGoldDark
import com.example.ui.theme.GameGoldSoft
import com.example.ui.theme.GameLavender
import com.example.ui.theme.GameMintDark
import com.example.ui.theme.GameMintSoft
import com.example.ui.theme.GameOrange
import com.example.ui.theme.GamePinkSoft
import com.example.ui.theme.GamePurple
import com.example.ui.theme.GamePurpleDark
import kotlinx.coroutines.delay

@Composable
fun WelcomeScreen(
    onStartLearning: () -> Unit,
    onTakePlacementTest: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(60)
        visible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        GameLavender,
                        GameCream,
                        GamePinkSoft
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .widthIn(max = 520.dp)
                .align(Alignment.Center)
                .padding(horizontal = 22.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn() + slideInVertically(
                    initialOffsetY = { -20 },
                    animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                )
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, GamePurple.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = GameOrange,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "English Shikhi",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = GamePurpleDark
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = GameOrange
                        ) {
                            Text(
                                text = "AR.7.0.7",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn() + slideInVertically(initialOffsetY = { 26 })
            ) {
                Surface(
                    shape = RoundedCornerShape(30.dp),
                    shadowElevation = 6.dp,
                    border = BorderStroke(3.dp, Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box {
                        AppCoilImage(
                            resId = R.drawable.img_welcome_hero,
                            contentDescription = "Robin English learning game",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                        )
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White.copy(alpha = 0.95f),
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                AriyanAvatar(size = 28.dp, showRing = false)
                                Text(
                                    text = "Ariyan Riyad",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = GamePurpleDark
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn() + slideInVertically(initialOffsetY = { 24 })
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "রবিন, হাই ভাই! ইংরেজি শিখতে স্বাগতম!",
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                        color = GamePurpleDark,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Welcome to English Shikhi with Ariyan Riyad.",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = GameOrange,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "চলো গেম খেলতে খেলতে ইংরেজি শিখি!",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = GameMintDark,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        MiniChip("❤️ ১০০ হার্ট", GameCoral, GamePinkSoft)
                        MiniChip("🎮 ১২টি গেম", GamePurpleDark, GameLavender)
                        MiniChip("🏆 ১০০ লেভেল", GameGoldDark, GameGoldSoft)
                    }
                }
            }

            Spacer(Modifier.height(26.dp))

            GradientPrimaryButton(
                text = "গেম শুরু করো!",
                icon = Icons.AutoMirrored.Rounded.ArrowForward,
                colors = listOf(GamePurple, GameOrange),
                onClick = onStartLearning,
                modifier = Modifier.testTag("start_learning_button")
            )

            Spacer(Modifier.height(6.dp))

            TextButton(
                onClick = onTakePlacementTest,
                modifier = Modifier.testTag("placement_test_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Quiz,
                    contentDescription = null,
                    tint = GamePurpleDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.size(6.dp))
                Text(
                    text = "লেভেল টেস্ট দাও",
                    style = MaterialTheme.typography.labelLarge,
                    color = GamePurpleDark
                )
            }
        }
    }
}

@Composable
private fun MiniChip(text: String, fg: Color, bg: Color) {
    Surface(
        shape = RoundedCornerShape(50),
        color = bg,
        border = BorderStroke(1.dp, fg.copy(alpha = 0.25f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = fg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}
