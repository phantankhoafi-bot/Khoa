package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val SuomiProColorScheme = darkColorScheme(
    primary = SuomiCyanPrimary,
    onPrimary = Color(0xFF041C21),
    primaryContainer = SuomiTealContainer,
    onPrimaryContainer = SuomiOnTealContainer,
    secondary = SuomiVioletAi,
    onSecondary = Color.White,
    secondaryContainer = SuomiVioletContainer,
    onSecondaryContainer = SuomiOnVioletContainer,
    tertiary = SuomiEmerald,
    onTertiary = Color(0xFF032318),
    tertiaryContainer = SuomiEmeraldContainer,
    onTertiaryContainer = SuomiOnEmeraldContainer,
    background = SuomiBgDeep,
    onBackground = SuomiTextPrimary,
    surface = SuomiSurfaceCard,
    onSurface = SuomiTextPrimary,
    surfaceVariant = SuomiSurfaceElevated,
    onSurfaceVariant = SuomiTextSecondary,
    surfaceContainerLow = SuomiBgCanvas,
    surfaceContainer = SuomiSurfaceCard,
    surfaceContainerHigh = SuomiSurfaceElevated,
    outline = SuomiBorderStrong,
    outlineVariant = SuomiBorder,
    error = SuomiRose,
    onError = Color.White,
    errorContainer = SuomiRoseContainer,
    onErrorContainer = SuomiOnRoseContainer
)

val SuomiVietShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(26.dp)
)

@Composable
fun SuomiVietTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SuomiProColorScheme,
        typography = Typography,
        shapes = SuomiVietShapes,
        content = content
    )
}
