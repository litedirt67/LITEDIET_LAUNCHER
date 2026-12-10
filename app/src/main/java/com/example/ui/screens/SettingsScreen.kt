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
import com.example.ui.components.GlassCard
import com.example.ui.theme.TextGray
import com.example.ui.theme.TextWhite

@Composable
fun SettingsScreen() {
  val ram by LauncherStore.ramAllocationMb.collectAsState()
  val renderer by LauncherStore.renderer.collectAsState()

  val renderers = listOf("OpenGL (GL4ES)", "Zink (Vulkan)", "Angle (GLES)")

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
        Text(text = "Launcher Settings", color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.Bold)
      }

      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Text(text = "RAM Allocation: ${ram} MB", color = TextWhite, fontWeight = FontWeight.SemiBold)
          Slider(
            value = ram.toFloat(),
            onValueChange = { LauncherStore.setRam(it.toInt()) },
            valueRange = 1024f..8192f,
            steps = 13
          )
          Text(text = "Recommended: 2048 MB to 4096 MB for smooth gameplay.", color = TextGray, fontSize = 12.sp)
        }
      }

      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Text(text = "Graphics Renderer", color = TextWhite, fontWeight = FontWeight.SemiBold)
          renderers.forEach { rend ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(text = rend, color = TextWhite)
              RadioButton(
                selected = renderer == rend,
                onClick = { LauncherStore.setRenderer(rend) }
              )
            }
          }
        }
      }
    }
  }
}
