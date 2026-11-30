package org.example.project.presentation.views.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = MobileTealHeader,
    onPrimary = InkLight,
    primaryContainer = AppLightBackground,
    onPrimaryContainer = InkDark,
    secondary = ActiveDayCyan,
    onSecondary = InkLight,
    secondaryContainer = WebMauveHeader,
    onSecondaryContainer = InkDark,
    tertiary = EventCardTerracotta,
    onTertiary = InkLight,
    tertiaryContainer = EventCardSlateBlue,
    onTertiaryContainer = InkDark,
    background = AppLightBackground,
    onBackground = InkDark,
    surface = SurfaceWhite,
    onSurface = InkDark,
    surfaceVariant = EventCardNeutral,
    onSurfaceVariant = InkDark,
    scrim = FilterScrimDark
)

private val DarkColors = darkColorScheme(
    primary = MobileTealHeader,
    onPrimary = InkLight,
    primaryContainer = DarkSurfaceVariant,
    onPrimaryContainer = InkLight,
    secondary = ActiveDayCyan,
    onSecondary = InkDark,
    secondaryContainer = WebMauveHeader,
    onSecondaryContainer = InkLight,
    tertiary = EventCardTerracotta,
    onTertiary = InkLight,
    tertiaryContainer = EventCardSlateBlue,
    onTertiaryContainer = InkLight,
    background = DarkBackground,
    onBackground = InkLight,
    surface = DarkSurface,
    onSurface = InkLight,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = InkLight,
    scrim = FilterScrimDark
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}