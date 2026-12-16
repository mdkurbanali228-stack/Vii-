package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.AccentTheme

private fun buildColorScheme(accent: AccentTheme) = when (accent) {
    AccentTheme.AURORA -> darkColorScheme(
        primary = AuroraPrimary, onPrimary = ObsidianBg, primaryContainer = AuroraContainer, onPrimaryContainer = Color(0xFFD6F9FF),
        secondary = AuroraSecondary, onSecondary = ObsidianBg, secondaryContainer = Color(0xFF1A2947), onSecondaryContainer = Color(0xFFDCE7FF),
        background = ObsidianBg, onBackground = ObsidianTextPrimary, surface = ObsidianSurface, onSurface = ObsidianTextPrimary,
        surfaceVariant = ObsidianSurfaceHigh, onSurfaceVariant = ObsidianTextSecondary, outline = ObsidianOutline, error = StatusError, onError = ObsidianBg
    )
    AccentTheme.SUNSET -> darkColorScheme(
        primary = SunsetPrimary, onPrimary = ObsidianBg, primaryContainer = SunsetContainer, onPrimaryContainer = Color(0xFFFFEAD1),
        secondary = SunsetSecondary, onSecondary = ObsidianBg, secondaryContainer = Color(0xFF3E1D28), onSecondaryContainer = Color(0xFFFFD9DE),
        background = ObsidianBg, onBackground = ObsidianTextPrimary, surface = ObsidianSurface, onSurface = ObsidianTextPrimary,
        surfaceVariant = ObsidianSurfaceHigh, onSurfaceVariant = ObsidianTextSecondary, outline = ObsidianOutline, error = StatusError, onError = ObsidianBg
    )
    AccentTheme.EMERALD -> darkColorScheme(
        primary = EmeraldPrimary, onPrimary = ObsidianBg, primaryContainer = EmeraldContainer, onPrimaryContainer = Color(0xFFD5FFF0),
        secondary = EmeraldSecondary, onSecondary = ObsidianBg, secondaryContainer = Color(0xFF12303B), onSecondaryContainer = Color(0xFFD3F7FF),
        background = ObsidianBg, onBackground = ObsidianTextPrimary, surface = ObsidianSurface, onSurface = ObsidianTextPrimary,
        surfaceVariant = ObsidianSurfaceHigh, onSurfaceVariant = ObsidianTextSecondary, outline = ObsidianOutline, error = StatusError, onError = ObsidianBg
    )
    AccentTheme.NEBULA -> darkColorScheme(
        primary = NebulaPrimary, onPrimary = ObsidianBg, primaryContainer = NebulaContainer, onPrimaryContainer = Color(0xFFEDE4FF),
        secondary = NebulaSecondary, onSecondary = ObsidianBg, secondaryContainer = Color(0xFF1B2B4A), onSecondaryContainer = Color(0xFFDBE9FF),
        background = ObsidianBg, onBackground = ObsidianTextPrimary, surface = ObsidianSurface, onSurface = ObsidianTextPrimary,
        surfaceVariant = ObsidianSurfaceHigh, onSurfaceVariant = ObsidianTextSecondary, outline = ObsidianOutline, error = StatusError, onError = ObsidianBg
    )
}

val AuraShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AuraTvTheme(
    accentTheme: AccentTheme = AccentTheme.AURORA,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = buildColorScheme(accentTheme),
        typography = AuraTypography,
        shapes = AuraShapes,
        content = content
    )
}
