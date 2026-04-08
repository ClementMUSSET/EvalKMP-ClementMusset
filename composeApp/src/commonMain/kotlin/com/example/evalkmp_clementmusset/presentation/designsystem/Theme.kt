package com.example.evalkmp_clementmusset.presentation.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PortalGreen,
    onPrimary = SpaceNavy,
    secondary = NeonCyan,
    onSecondary = SpaceNavy,
    background = LightBackground,
    surface = LightBackground,
    error = ErrorRed
)

private val DarkColorScheme = darkColorScheme(
    primary = PortalGreen,
    onPrimary = SpaceNavy,
    secondary = NeonCyan,
    onSecondary = SpaceNavy,
    background = SpaceNavy,
    surface = DarkSurface,
    error = ErrorRed
)

/**
 * Thème Material3 de l'application Rick & Morty Locations.
 *
 * @param darkTheme Active le thème sombre (false par défaut).
 * @param content Contenu Compose à habiller avec ce thème.
 */
@Composable
fun AppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppTypography,
        content = content
    )
}
