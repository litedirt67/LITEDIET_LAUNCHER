package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LauncherStore
import com.example.engine.MicrosoftAuthService
import com.example.ui.components.GlassBackground
import com.example.ui.components.GlassButton
import com.example.ui.components.GlassCard
import com.example.ui.theme.TextGray
import com.example.ui.theme.TextWhite
import kotlinx.coroutines.launch

@Composable
fun LoginScreen() {
  var offlineUsername by remember { mutableStateOf("Player_litedirts") }
  val scope = rememberCoroutineScope()
  var isLoading by remember { mutableStateOf(false) }
  var authStatus by remember { mutableStateOf("") }

  GlassBackground {
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
      contentAlignment = Alignment.Center
    ) {
      GlassCard(
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 480.dp)
      ) {
        Column(
          modifier = Modifier.fillMaxWidth(),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          Text(
            text = "litedirts",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
          )
          Text(
            text = "Minecraft Java Edition Launcher (@litedirts)",
            fontSize = 14.sp,
            color = TextGray
          )

          if (authStatus.isNotEmpty()) {
            Text(text = authStatus, fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)
          }

          Spacer(modifier = Modifier.height(8.dp))

          GlassButton(
            text = if (isLoading) "Signing in..." else "Sign in with Microsoft (OAuth)",
            onClick = {
              if (!isLoading) {
                isLoading = true
                authStatus = "Opening Microsoft authentication..."
                scope.launch {
                  val result = MicrosoftAuthService.authenticateWithDeviceCode { url, code ->
                    authStatus = "Device Code: $code. Visit $url"
                  }
                  isLoading = false
                  if (result != null) {
                    LauncherStore.login(result.username, true)
                  } else {
                    authStatus = "Microsoft authentication failed."
                  }
                }
              }
            },
            isPrimary = true,
            modifier = Modifier.fillMaxWidth()
          )

          Divider(color = Color.White.copy(alpha = 0.2f), thickness = 1.dp)

          Text(
            text = "Or use Offline / Test Profile (LAN & local play)",
            fontSize = 12.sp,
            color = TextGray
          )

          OutlinedTextField(
            value = offlineUsername,
            onValueChange = { offlineUsername = it },
            label = { Text("Username", color = TextWhite) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
              focusedTextColor = TextWhite,
              unfocusedTextColor = TextWhite,
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = MaterialTheme.colorScheme.outline
            ),
            modifier = Modifier.fillMaxWidth()
          )

          GlassButton(
            text = "Login Offline",
            onClick = {
              if (offlineUsername.isNotBlank()) {
                LauncherStore.login(offlineUsername, false)
              }
            },
            modifier = Modifier.fillMaxWidth()
          )
        }
      }
    }
  }
}
