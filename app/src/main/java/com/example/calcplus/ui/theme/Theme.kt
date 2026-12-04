package com.example.calcplus.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = VertLogo,
    onPrimary = Blanc,
    primaryContainer = VertPale,
    onPrimaryContainer = VertLogo,
    secondary = Ambre,
    onSecondary = Encre,
    background = Creme,
    onBackground = Encre,
    surface = Blanc,
    onSurface = Encre,
    onSurfaceVariant = GrisTexte,
    error = Rouge
)

private val DarkColors = darkColorScheme(
    primary = VertClair,
    onPrimary = VertSurVertClair,
    primaryContainer = VertTonalSombre,
    onPrimaryContainer = VertTonalTexte,
    secondary = Ambre,
    onSecondary = Encre,
    background = SombreFond,
    onBackground = SombreTexte,
    surface = SombreSurface,
    onSurface = SombreTexte,
    onSurfaceVariant = SombreTexteSecondaire,
    error = RougeClair
)

@Composable
fun CalcPlusTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}