package com.aistudio.aivideocreator.vdxqtr.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val PixoDarkColorScheme = darkColorScheme(
    primary = PixoCyan,
    secondary = PixoViolet,
    tertiary = PixoBlue,
    background = PixoNight,
    surface = PixoSurfaceDark,
    surfaceVariant = PixoSurfaceVariant,
    outline = PixoOutline,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = PixoTextLight,
    onSurface = PixoTextLight,
    onSurfaceVariant = PixoTextMuted,
)

private val PixoShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
)

@Composable
fun PixoGITheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = PixoDarkColorScheme,
        shapes = PixoShapes,
        content = content,
    )
}
