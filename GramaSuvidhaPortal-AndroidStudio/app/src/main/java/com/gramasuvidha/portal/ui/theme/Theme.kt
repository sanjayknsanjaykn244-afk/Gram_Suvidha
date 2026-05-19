package com.gramasuvidha.portal.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = Color.White,
    primaryContainer = PrimaryLightGreen,
    onPrimaryContainer = PrimaryDarkGreen,
    secondary = SecondaryBlue,
    onSecondary = Color.White,
    tertiary = SecondaryAmber,
    background = BackgroundLight,
    onBackground = NeutralBlack,
    surface = Color.White,
    onSurface = NeutralBlack,
    surfaceVariant = NeutralLightGray,
    onSurfaceVariant = NeutralDarkGray,
    error = StatusError,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryLightGreen,
    onPrimary = NeutralBlack,
    secondary = SecondaryBlue,
    background = NeutralBlack,
    onBackground = NeutralLightGray,
    surface = NeutralDarkGray,
    onSurface = NeutralLightGray,
    error = StatusError
)

@Composable
fun GramaSuvidhaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppTypography,
        content = content
    )
}
