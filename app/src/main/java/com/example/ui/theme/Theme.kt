package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LitedirtsColorScheme = darkColorScheme(
  primary = NebulaAccent,
  secondary = NeonCyan,
  background = DarkBgEnd,
  surface = GlassSurface,
  onPrimary = TextWhite,
  onSecondary = TextWhite,
  onBackground = TextWhite,
  onSurface = TextWhite
)

@Composable
fun LitedirtsTheme(
  content: @Composable () -> Unit
) {
  MaterialTheme(
    colorScheme = LitedirtsColorScheme,
    typography = Typography,
    content = content
  )
}
