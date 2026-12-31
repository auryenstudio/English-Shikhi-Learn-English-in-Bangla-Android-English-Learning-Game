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
    equippedThemeId: String = "default",
    content: @Composable () -> Unit
) {
    val baseScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val colorScheme = when (equippedThemeId) {
        "theme_sunrise" -> if (darkTheme) {
            baseScheme.copy(primary = Color(0xFFFFB066), secondary = Color(0xFFFF8800), tertiary = Color(0xFFFFD166))
        } else {
            baseScheme.copy(
                primary = Color(0xFFE06D00),
                primaryContainer = Color(0xFFFFEED9),
                onPrimaryContainer = Color(0xFF7A3800),
                secondary = Color(0xFF7B3FE4),
                background = Color(0xFFFFFBF4)
            )
        }
        "theme_mint" -> if (darkTheme) {
            baseScheme.copy(primary = Color(0xFF4CE3B6), secondary = Color(0xFF38BDF8), tertiary = Color(0xFFA7F3D0))
        } else {
            baseScheme.copy(
                primary = Color(0xFF0E8F65),
                primaryContainer = Color(0xFFDDF8EE),
                onPrimaryContainer = Color(0xFF065139),
                secondary = Color(0xFF0284C7),
                background = Color(0xFFF6FDF9)
            )
        }
        "theme_coral" -> if (darkTheme) {
            baseScheme.copy(primary = Color(0xFFFF8FA0), secondary = Color(0xFFFFA552), tertiary = Color(0xFFFFC2DC))
        } else {
            baseScheme.copy(
                primary = Color(0xFFD93B58),
                primaryContainer = Color(0xFFFFE6EB),
                onPrimaryContainer = Color(0xFF7C162A),
                secondary = Color(0xFFFF7A29),
                background = Color(0xFFFFF6F8)
            )
        }
        else -> baseScheme
    }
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
