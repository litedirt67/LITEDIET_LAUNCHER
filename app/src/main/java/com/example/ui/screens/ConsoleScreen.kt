package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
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
fun ConsoleScreen() {
  val logs by LauncherStore.logs.collectAsState()

  GlassBackground {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(onClick = { LauncherStore.navigateTo(Screen.DASHBOARD) }) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextWhite)
          }
          Spacer(modifier = Modifier.width(8.dp))
          Text(text = "Console & Crash Logs", color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        GlassButton(
          text = "Simulate Crash",
          onClick = {
            LauncherStore.addLog("[ERROR] FATAL EXCEPTION: GLFW window initialization failed or ARM64 OpenGL context lost.")
          }
        )
      }

      GlassCard(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1f)
      ) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
          items(logs) { log ->
            Text(
              text = log,
              color = if (log.contains("ERROR")) MaterialTheme.colorScheme.error else TextWhite,
              fontSize = 12.sp,
              fontFamily = FontFamily.Monospace
            )
          }
        }
      }
    }
  }
}
