package com.example.engine

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Url

data class VersionManifest(
  val latest: LatestVersions,
  val versions: List<VersionDto>
)

data class LatestVersions(
  val release: String,
  val snapshot: String
)

data class VersionDto(
  val id: String,
  val type: String,
  val url: String,
  val releaseTime: String
)

data class VersionDetail(
  val id: String,
  val mainClass: String,
  val arguments: Any?,
  val javaVersion: JavaVersionInfo?,
  val libraries: List<LibraryDto>
)

data class JavaVersionInfo(
  val component: String,
  val majorVersion: Int
)

data class LibraryDto(
  val name: String,
  val downloads: LibraryDownloads?
)

data class LibraryDownloads(
  val artifact: LibraryArtifact?
)

data class LibraryArtifact(
  val path: String,
  val sha1: String,
  val size: Long,
  val url: String
)

interface MojangApiService {
  @GET("mc/game/version_manifest_v2.json")
  suspend fun getVersionManifest(): VersionManifest

  @GET
  suspend fun getVersionDetail(@Url url: String): VersionDetail
}

object MojangApiClient {
  private val client = OkHttpClient.Builder().build()
  private val retrofit = Retrofit.Builder()
    .baseUrl("https://launchermeta.mojang.com/")
    .client(client)
    .addConverterFactory(MoshiConverterFactory.create())
    .build()

  val api: MojangApiService = retrofit.create(MojangApiService::class.java)

  suspend fun fetchVersions(): List<VersionDto> = withContext(Dispatchers.IO) {
    try {
      val manifest = api.getVersionManifest()
      manifest.versions
    } catch (e: Exception) {
      emptyList()
    }
  }
}
