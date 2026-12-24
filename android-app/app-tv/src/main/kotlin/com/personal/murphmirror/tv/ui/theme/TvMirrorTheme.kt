package com.personal.murphmirror.tv.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun TvMirrorTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFE5A93B),
            secondary = Color(0xFFB4B3BC),
            background = Color(0xFF09090B),
            surface = Color(0xFF121217),
        ),
        content = content,
    )
}
