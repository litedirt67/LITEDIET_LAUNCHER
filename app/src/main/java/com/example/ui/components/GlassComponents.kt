package com.example.ui.components

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.SlateDarkEnd
import com.example.ui.theme.SlateLightStart
import com.example.ui.theme.TextWhite

@Composable
fun GlassBackground(
  content: @Composable BoxScope.() -> Unit
) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(
        Brush.linearGradient(
          colors = listOf(SlateLightStart, SlateDarkEnd)
        )
      )
  ) {
    content()
  }
}

@Composable
fun GlassCard(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 24.dp,
  content: @Composable BoxScope.() -> Unit
) {
  val shape = RoundedCornerShape(cornerRadius)
  Box(
    modifier = modifier
      .clip(shape)
      .background(GlassSurface, shape)
      .border(1.dp, GlassBorder, shape)
      .padding(16.dp),
    content = content
  )
}

@Composable
fun GlassButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  isPrimary: Boolean = false
) {
  val shape = RoundedCornerShape(50.dp)
  val backgroundBrush = if (isPrimary) {
    Brush.horizontalGradient(listOf(Color(0xFF9D4EDD), Color(0xFF3F4B68)))
  } else {
    Brush.horizontalGradient(listOf(GlassSurface, GlassSurface))
  }

  Box(
    modifier = modifier
      .clip(shape)
      .background(backgroundBrush, shape)
      .border(1.dp, GlassBorder, shape)
      .clickable(onClick = onClick)
      .padding(horizontal = 24.dp, vertical = 14.dp),
    contentAlignment = Alignment.Center
  ) {
    Text(
      text = text,
      color = TextWhite,
      style = androidx.compose.material3.MaterialTheme.typography.labelLarge
    )
  }
}
