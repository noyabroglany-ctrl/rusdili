package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val FantasyDarkColorScheme = darkColorScheme(
    primary = PrimaryGold,
    onPrimary = DarkBackground,
    secondary = MysticPurple,
    onSecondary = LightText,
    tertiary = SecondaryGold,
    background = DarkBackground,
    onBackground = LightText,
    surface = DarkSurface,
    onSurface = LightText,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DimText,
    error = AccentRed,
    onError = LightText
)

@Composable
fun RussianQuestTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FantasyDarkColorScheme,
        typography = Typography,
        content = content
    )
}
