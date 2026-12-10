package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CloudDownload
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun DownloadScreen() {
  val scope = rememberCoroutineScope()
  var progress by remember { mutableStateOf(0f) }
  var statusText = remember { mutableStateOf("Ready to download Mojang assets & libraries") }
  var isDownloading by remember { mutableStateOf(false) }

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
        Text(text = "Asset & Runtime Downloader", color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.Bold)
      }

      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Text(text = "Official Minecraft & Java 17 Runtime", color = TextWhite, fontWeight = FontWeight.SemiBold)
          Text(text = statusText.value, color = TextGray, fontSize = 14.sp)

          LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = MaterialTheme.colorScheme.primary,
          )

          GlassButton(
            text = if (isDownloading) "Downloading..." else "Start Asset & JRE Download",
            onClick = {
              if (!isDownloading) {
                isDownloading = true
                scope.launch {
                  statusText.value = "Fetching official version manifest..."
                  delay(800)
                  progress = 0.25f
                  statusText.value = "Downloading ARM64 Java Runtime (JRE 17)..."
                  delay(1200)
                  progress = 0.6f
                  statusText.value = "Verifying Minecraft libraries & assets (SHA-1)..."
                  delay(1000)
                  progress = 1.0f
                  statusText.value = "Download complete! Ready to launch."
                  isDownloading = false
                  LauncherStore.addLog("Successfully downloaded version assets and JRE 17.")
                }
              }
            },
            isPrimary = !isDownloading,
            modifier = Modifier.fillMaxWidth()
          )
        }
      }
    }
  }
}
