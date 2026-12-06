package com.example.projetoprogramacaomobilei.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun UniverseTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = UniverseLabel, onPrimary = UniverseBackground,
            primaryContainer = CatalogPurple, onPrimaryContainer = Color.White,
            background = UniverseBackground, onBackground = Color.White,
            surface = UniverseSurface, onSurface = Color.White,
            onSurfaceVariant = UniverseLabel, secondary = UniverseLabel,
        ),
        typography = UniverseTypography,
        content = content,
    )
}
