package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
fun DashboardScreen() {
  val account by LauncherStore.account.collectAsState()
  val selectedVersion by LauncherStore.selectedVersion.collectAsState()
  val ram by LauncherStore.ramAllocationMb.collectAsState()
  val renderer by LauncherStore.renderer.collectAsState()

  val versions = listOf("1.20.4", "1.20.2", "1.19.4", "1.18.2", "1.16.5", "1.12.2", "1.8.9")

  GlassBackground {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Top Bar: Account info & Logout
      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = account?.username ?: "Guest",
              color = TextWhite,
              fontWeight = FontWeight.Bold,
              fontSize = 18.sp
            )
            Text(
              text = if (account?.isMicrosoft == true) "Microsoft Account (Linked)" else "Offline Test Profile",
              color = TextGray,
              fontSize = 12.sp
            )
          }
          IconButton(onClick = { LauncherStore.logout() }) {
            Icon(Icons.Default.ExitToApp, contentDescription = "Logout", tint = TextWhite)
          }
        }
      }

      // Quick Launcher & Version Selector Card
      GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column {
              Text(text = "Selected Version", color = TextGray, fontSize = 12.sp)
              Text(text = selectedVersion, color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            GlassButton(
              text = "Launch Game",
              onClick = {
                LauncherStore.addLog("Launching Minecraft $selectedVersion with ${ram}MB RAM using $renderer...")
                LauncherStore.navigateTo(Screen.CONSOLE)
              },
              isPrimary = true
            )
          }

          // Version Selector Dropdown or list
          Text(text = "Available Versions", color = TextWhite, fontWeight = FontWeight.SemiBold)
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            versions.take(4).forEach { ver ->
              FilterChip(
                selected = selectedVersion == ver,
                onClick = { LauncherStore.setSelectedVersion(ver) },
                label = { Text(ver) }
              )
            }
          }
        }
      }

      // Navigation Tiles (Settings, Downloads, Touch Controls, Console)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        GlassCard(
          modifier = Modifier
            .weight(1f)
            .height(100.dp)
            .clickable { LauncherStore.navigateTo(Screen.SETTINGS) }
        ) {
          Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = TextWhite)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Settings", color = TextWhite, fontSize = 14.sp)
          }
        }

        GlassCard(
          modifier = Modifier
            .weight(1f)
            .height(100.dp)
            .clickable { LauncherStore.navigateTo(Screen.DOWNLOADS) }
        ) {
          Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.Download, contentDescription = "Downloads", tint = TextWhite)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Downloads", color = TextWhite, fontSize = 14.sp)
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        GlassCard(
          modifier = Modifier
            .weight(1f)
            .height(100.dp)
            .clickable { LauncherStore.navigateTo(Screen.CONTROLS) }
        ) {
          Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.Gamepad, contentDescription = "Touch Controls", tint = TextWhite)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Controls", color = TextWhite, fontSize = 14.sp)
          }
        }

        GlassCard(
          modifier = Modifier
            .weight(1f)
            .height(100.dp)
            .clickable { LauncherStore.navigateTo(Screen.CONSOLE) }
        ) {
          Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(Icons.Default.Terminal, contentDescription = "Console", tint = TextWhite)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Console Log", color = TextWhite, fontSize = 14.sp)
          }
        }
      }
    }
  }
}
