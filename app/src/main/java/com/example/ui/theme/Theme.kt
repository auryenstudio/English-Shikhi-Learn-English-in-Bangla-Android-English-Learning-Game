package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = GamePurple,
    onPrimary = Color.White,
    primaryContainer = GameLavender,
    onPrimaryContainer = GamePurpleDark,
    secondary = GameOrange,
    onSecondary = Color.White,
    secondaryContainer = GameOrangeSoft,
    onSecondaryContainer = GameOrangeDark,
    tertiary = GameMint,
    onTertiary = Color.White,
    tertiaryContainer = GameMintSoft,
    onTertiaryContainer = GameMintDark,
    background = GameCream,
    onBackground = GameInk,
    surface = GameCreamSurface,
    onSurface = GameInk,
    surfaceVariant = GameCreamVariant,
    onSurfaceVariant = GameInkMuted,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = GameCream,
    surfaceContainer = GameCreamVariant,
    surfaceContainerHigh = GameCreamHigh,
    surfaceContainerHighest = GameLavenderDeep,
    outline = GameOutline,
    outlineVariant = GameOutlineSubtle,
    error = GameCoral,
    onError = Color.White,
    errorContainer = GameCoralSoft,
    onErrorContainer = GameCoralDark
)

private val DarkColorScheme = darkColorScheme(
    primary = GamePurpleLight,
    onPrimary = GameDarkBg,
    primaryContainer = GameDarkHigh,
    onPrimaryContainer = GameLavender,
    secondary = GameOrange,
    onSecondary = GameDarkBg,
    secondaryContainer = Color(0xFF472B1B),
    onSecondaryContainer = GameOrangeSoft,
    tertiary = GameMint,
    onTertiary = GameDarkBg,
    tertiaryContainer = Color(0xFF134034),
    onTertiaryContainer = GameMintSoft,
    background = GameDarkBg,
    onBackground = GameDarkInk,
    surface = GameDarkSurface,
    onSurface = GameDarkInk,
    surfaceVariant = GameDarkVariant,
    onSurfaceVariant = GameDarkInkMuted,
    surfaceContainerLowest = Color(0xFF120C1F),
    surfaceContainerLow = GameDarkSurface,
    surfaceContainer = GameDarkVariant,
    surfaceContainerHigh = GameDarkHigh,
    surfaceContainerHighest = GameDarkOutline,
    outline = GameDarkOutline,
    outlineVariant = GameDarkOutlineSubtle,
    error = GameCoral,
    onError = GameDarkBg,
    errorContainer = Color(0xFF4F1D28),
    onErrorContainer = GameCoralSoft
)

val EnglishShikhiShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun EnglishShikhiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = EnglishShikhiTypography,
        shapes = EnglishShikhiShapes,
        content = content
    )
}
