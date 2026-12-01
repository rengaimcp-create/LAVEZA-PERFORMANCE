package com.ffperformance.tools.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF40E5FF),
    secondary = Color(0xFFFF496B),
    background = Color(0xFF080D16),
    surface = Color(0xFF111B2A),
    onPrimary = Color(0xFF071018),
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun FFTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, content = content)
}
