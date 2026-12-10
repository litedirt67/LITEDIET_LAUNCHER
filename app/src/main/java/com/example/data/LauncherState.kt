package com.example.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class Screen {
  LOGIN,
  DASHBOARD,
  DOWNLOADS,
  SETTINGS,
  CONTROLS,
  CONSOLE
}

data class Account(
  val username: String,
  val uuid: String,
  val isMicrosoft: Boolean
)

data class MinecraftVersion(
  val id: String,
  val type: String,
  val releaseTime: String,
  val javaVersion: Int = 17
)

object LauncherStore {
  private val _currentScreen = MutableStateFlow(Screen.LOGIN)
  val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

  private val _account = MutableStateFlow<Account?>(null)
  val account: StateFlow<Account?> = _account.asStateFlow()

  private val _selectedVersion = MutableStateFlow("1.20.4")
  val selectedVersion: StateFlow<String> = _selectedVersion.asStateFlow()

  private val _ramAllocationMb = MutableStateFlow(2048)
  val ramAllocationMb: StateFlow<Int> = _ramAllocationMb.asStateFlow()

  private val _renderer = MutableStateFlow("OpenGL (GL4ES)")
  val renderer: StateFlow<String> = _renderer.asStateFlow()

  private val _logs = MutableStateFlow(listOf("[litedirts] Initialized @litedirts launcher runtime.", "[litedirts] Ready for ARM64 Minecraft Java execution."))
  val logs: StateFlow<List<String>> = _logs.asStateFlow()

  fun navigateTo(screen: Screen) {
    _currentScreen.value = screen
  }

  fun login(username: String, isMicrosoft: Boolean) {
    _account.value = Account(username = username, uuid = "uuid-${username.hashCode()}", isMicrosoft = isMicrosoft)
    _currentScreen.value = Screen.DASHBOARD
    addLog("Logged in as $username (Microsoft: $isMicrosoft)")
  }

  fun logout() {
    _account.value = null
    _currentScreen.value = Screen.LOGIN
    addLog("User logged out.")
  }

  fun setSelectedVersion(version: String) {
    _selectedVersion.value = version
    addLog("Selected Minecraft version: $version")
  }

  fun setRam(ram: Int) {
    _ramAllocationMb.value = ram
  }

  fun setRenderer(renderer: String) {
    _renderer.value = renderer
    addLog("Renderer set to $renderer")
  }

  fun addLog(message: String) {
    val timestamp = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())
    _logs.value = _logs.value + "[$timestamp] $message"
  }
}
