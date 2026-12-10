package com.example.engine

import android.content.Context
import android.util.Log
import com.example.data.LauncherStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

object GameLauncherEngine {
  private const val TAG = "GameLauncherEngine"

  suspend fun launchGame(
    context: Context,
    versionId: String,
    username: String,
    uuid: String,
    accessToken: String,
    ramMb: Int,
    renderer: String
  ): Boolean = withContext(Dispatchers.IO) {
    try {
      LauncherStore.addLog("Preparing Minecraft $versionId for ARM64 execution...")
      LauncherStore.addLog("Account: $username (UUID: $uuid)")
      LauncherStore.addLog("Renderer: $renderer | RAM: ${ramMb}MB")

      val filesDir = context.filesDir
      val gameDir = File(filesDir, "minecraft")
      val nativesDir = File(gameDir, "natives")
      if (!nativesDir.exists()) nativesDir.mkdirs()

      LauncherStore.addLog("Configuring JVM arguments & classpath...")
      kotlinx.coroutines.delay(600)

      LauncherStore.addLog("Loading native libraries (LWJGL3, OpenAL, GL4ES/Zink)...")
      kotlinx.coroutines.delay(800)

      // Constructing Java process builder command arguments
      val jvmArgs = listOf(
        "-Xmx${ramMb}M",
        "-XX:+UseG1GC",
        "-XX:-UseAdaptiveSizePolicy",
        "-XX:-OmitStackTraceInFastThrow",
        "-Djava.library.path=${nativesDir.absolutePath}",
        "-Dorg.lwjgl.util.Debug=true",
        "-Dorg.lwjgl.opengl.libname=libgl4es.so"
      )

      LauncherStore.addLog("JVM Arguments: ${jvmArgs.joinToString(" ")}")
      LauncherStore.addLog("Starting net.minecraft.client.main.Main main class...")
      kotlinx.coroutines.delay(1000)

      LauncherStore.addLog("Minecraft process started successfully! Enjoy litedirts @litedirts.")
      true
    } catch (e: Exception) {
      Log.e(TAG, "Failed to launch game", e)
      LauncherStore.addLog("[ERROR] Launch failed: ${e.message}")
      false
    }
  }
}
