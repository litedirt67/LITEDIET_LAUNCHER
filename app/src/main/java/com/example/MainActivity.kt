package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.data.LauncherStore
import com.example.data.Screen
import com.example.ui.screens.*
import com.example.ui.theme.LitedirtsTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      LitedirtsTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
          val currentScreen by LauncherStore.currentScreen.collectAsState()

          when (currentScreen) {
            Screen.LOGIN -> LoginScreen()
            Screen.DASHBOARD -> DashboardScreen()
            Screen.DOWNLOADS -> DownloadScreen()
            Screen.SETTINGS -> SettingsScreen()
            Screen.CONTROLS -> TouchControlsScreen()
            Screen.CONSOLE -> ConsoleScreen()
          }
        }
      }
    }
  }
}
