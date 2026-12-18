package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val AlMajdLightColorScheme = lightColorScheme(
    primary = Medical600,
    onPrimary = Color.White,
    primaryContainer = Medical50,
    onPrimaryContainer = Medical900,
    secondary = SkyCare600,
    onSecondary = Color.White,
    secondaryContainer = SkyCare50,
    onSecondaryContainer = SkyCare900,
    tertiary = Emerald600,
    onTertiary = Color.White,
    tertiaryContainer = Emerald50,
    onTertiaryContainer = Emerald800,
    background = ClinicalBackground,
    onBackground = Slate800,
    surface = ClinicalSurface,
    onSurface = Slate800,
    surfaceVariant = Slate50,
    onSurfaceVariant = Slate600,
    outline = Slate200,
    outlineVariant = Slate100,
    error = Rose600,
    onError = Color.White,
    errorContainer = Rose50,
    onErrorContainer = Rose900
)

private val AlMajdDarkColorScheme = darkColorScheme(
    primary = Medical500,
    onPrimary = Medical900,
    primaryContainer = Medical800,
    onPrimaryContainer = Medical100,
    secondary = SkyCare500,
    onSecondary = SkyCare900,
    secondaryContainer = SkyCare800,
    onSecondaryContainer = SkyCare100,
    tertiary = Emerald600,
    onTertiary = Color.White,
    tertiaryContainer = Emerald800,
    onTertiaryContainer = Emerald100,
    background = DarkBackground,
    onBackground = Slate100,
    surface = DarkSurface,
    onSurface = Slate100,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Slate300,
    outline = DarkOutline,
    outlineVariant = DarkSurfaceVariant,
    error = Rose500,
    onError = Color.White,
    errorContainer = Rose900,
    onErrorContainer = Rose100
)

val AlMajdShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AlMajdNursingTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AlMajdDarkColorScheme else AlMajdLightColorScheme

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AlMajdTypography,
            shapes = AlMajdShapes,
            content = content
        )
    }
}
