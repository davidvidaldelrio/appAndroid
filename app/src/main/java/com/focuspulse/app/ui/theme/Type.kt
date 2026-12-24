package com.focuspulse.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun FocusPulseTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = com.focuspulse.app.ui.theme.DarkColorScheme,
        content = content
    )
}
