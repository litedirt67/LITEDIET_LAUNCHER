package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LauncherStore
import com.example.data.Screen
import com.example.ui.components.GlassBackground
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.TextGray
import com.example.ui.theme.TextWhite

@Composable
fun TouchControlsScreen() {
  var controlScale by remember { mutableStateOf(1.0f) }
  var opacity by remember { mutableStateOf(0.7f) }

  GlassBackground {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = { LauncherStore.navigateTo(Screen.DASHBOARD) }) {
          Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextWhite)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "Touch Controls Layout", color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.Bold)
      }

      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Text(text = "Customize Touch Overlay", color = TextWhite, fontWeight = FontWeight.SemiBold)
          Text(text = "Button Scale: ${(controlScale * 100).toInt()}%", color = TextGray)
          Slider(
            value = controlScale,
            onValueChange = { controlScale = it },
            valueRange = 0.5f..1.5f
          )

          Text(text = "Overlay Opacity: ${(opacity * 100).toInt()}%", color = TextGray)
          Slider(
            value = opacity,
            onValueChange = { opacity = it },
            valueRange = 0.2f..1.0f
          )

          GlassButton(
            text = "Reset Default Layout",
            onClick = {
              controlScale = 1.0f
              opacity = 0.7f
              LauncherStore.addLog("Touch controls reset to default.")
            },
            modifier = Modifier.fillMaxWidth()
          )
        }
      }
    }
  }
}
