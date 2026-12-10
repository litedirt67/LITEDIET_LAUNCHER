# litedirts: Unofficial Minecraft Java Launcher for Android

Launcher for Minecraft Java Edition on Android ("litedirts" by @litedirts, package `com.litedirts.launcher`). Liquid Glass (glassmorphism) UI, Microsoft login, official Mojang version and runtime management, touch controls, and automated GitHub Releases.

> Unofficial. Not affiliated with Mojang or Microsoft. The launcher never bundles game files; everything is downloaded from official Mojang servers.

## 0. What Changed in This Revision

- **Fork instead of from scratch.** The original plan was a fresh Compose app, which cannot run Minecraft by itself (it still needs a JVM launcher, LWJGL3/GLFW bridge, and OpenGL translation). The plan now forks PojavLauncher (LGPL-3.0) and rebrands + re-skins it.
- **Scope split into releases.** v1.0.0 ships vanilla + Microsoft login + glass UI. Fabric and Forge come after the base launch works.
- **Legal/policy section added** (LGPL compliance, trademark, offline profile limits).
- **Palette aligned with the reference images** (light slate gradient first, dark variant optional).
- **Architecture diagram fixed** and the missing runtime, renderer, and CI details added.
- **Definition of done added** so "success" is testable before releasing.

## 1. Overview

- **What it does**: Sign in with a Microsoft account, download official Minecraft Java versions, configure RAM/JVM flags, use customizable on-screen controls, and launch the game on ARM64 Android devices.
- **Audience**: Java Edition players who want to play on mobile with a modern glass-style launcher.
- **Key value**: Real Java runtime execution (no emulated shortcuts) with a polished UI.

## 2. Legal and Policy Guardrails

- Fork of PojavLauncher, licensed LGPL-3.0. Keep `LICENSE`, copyright headers, and attribution to the original authors. The fork must remain open source.
- App name, icon, and store text must not use "Minecraft" as the product name or imitate Mojang's logo. Use the description: "Launcher for Minecraft Java Edition (unofficial)".
- No game files, assets, or Mojang binaries in the repo or APK.
- Full game access requires a Microsoft account that owns Minecraft Java Edition.
- Offline profile: for local testing and LAN/offline servers only, clearly labeled in the UI, and not presented as a way to play without owning the game.

## 3. Confirmed Decisions

- Package `com.litedirts.launcher`, app label `litedirts`, branding handle `@litedirts` (About screen, README, Release notes).
- Liquid Glass theme on every screen (login, versions, settings, downloads, in-game controls).
- APK name: `litedirts-v1.0.0-arm64.apk`, published automatically to GitHub Releases.
- Target ABI `arm64-v8a`, `minSdk 24` (or whatever the fork requires, whichever is higher).

## 4. Approach

1. Fork PojavLauncher and clone it.
2. Rebrand: app label, `applicationId`, icon, strings, About screen.
3. Re-skin the UI with the glass theme (Compose, or XML if the fork's screens are not Compose yet; do not rewrite working launch code just to change UI framework).
4. Keep the existing, working pieces: JRE packaging, JNI JVM launch, LWJGL3/GLFW bridge, renderers, input bridge.
5. Verify the build, then add features in the order given in section 7.

## 5. UX and Visual Design

**User flows**
1. Splash / Login: Microsoft account (or offline test profile).
2. Dashboard / Version list: installed and available versions.
3. Download: assets, libraries, and Java runtime with live progress bars.
4. Settings: RAM, JVM args, renderer, touch layout.
5. In-game: glass touch controls (movement pad, action buttons, inventory/chat shortcuts).

**Theme: Liquid Glass** (follow the two attached reference images; they take priority over this text)
- Background: diagonal slate-blue gradient, light top-left to dark bottom-right (`#A9B4C4` to `#3F4B68`). Optional dark variant: `#3F4B68` to `#1E2533`.
- Surfaces: white fill at 10-20% alpha, backdrop blur 16-24dp, 1dp border at white 30-50% alpha.
- Shapes: large rounded panels (24-32dp radius), pill buttons, circular icon buttons, rounded-square menu tiles, pill-track sliders with glass knob.
- Light: thin specular highlight on top edges; soft white glow on the bottom edge when pressed or active.
- Accent color: stay with white highlights by default. A purple accent (`#9D4EDD`) is optional, for active/selected states only.
- Type: clean sans-serif, light/white text, thin outline icons.
- Motion: small scale + glow on press, fade transitions between screens.
- Blur: `RenderEffect.createBlurEffect` on Android 12+; on Android 11 and below, no blur and a slightly higher alpha fill.

## 6. Architecture

```
┌───────────────────────────────────────────┐
│       litedirts UI (Compose / XML)        │
└───────────┬──────────────────┬────────────┘
            │                  │
   ┌────────▼────────┐  ┌──────▼───────────┐
   │ Auth Repository │  │ Version Manager  │
   │ (Microsoft)     │  │ (Mojang manifest)│
   └────────┬────────┘  └──────┬───────────┘
            │                  │
   ┌────────▼──────────────────▼───────────┐
   │ Game Launcher                          │
   │ ARM64 JRE + JNI launch + LWJGL3/GLFW   │
   │ bridge + Renderer + Touch controls     │
   └────────────────────────────────────────┘
```

- **State**: StateFlow + ViewModel.
- **Models**: `Account`, `MinecraftVersion`, `LauncherSettings`, `LogEntry` (`ModConfig` is added in v1.1).
- **Java runtime**: choose by the version JSON's `javaVersion.majorVersion` (typically Java 8 for 1.16 and below, 17 for 1.18-1.20.4, 21 for 1.20.5+).
- **Renderer**: reuse the fork's existing options (GL4ES, Zink, etc.) with a selector in Settings and a sensible default.
- **Downloader**: version manifest, libraries, assets, with SHA-1 checks and resume support.

## 7. Release Scope

| Release | Scope |
|---|---|
| v1.0.0 | Rebrand, glass UI, Microsoft login, vanilla versions, RAM/JVM settings, touch controls, console log, CI release |
| v1.1.0 | Fabric support, offline test profile polish, custom control layout editor |
| v1.2.0 | Forge support, mod management |

Do not delay v1.0.0 for later-release features.

## 8. Build and Release (GitHub Actions)

File: `.github/workflows/build.yml`
- Triggers: push of tag `v*`, plus `workflow_dispatch`.
- Steps: checkout, JDK (match the repo), Android SDK + NDK + CMake, Gradle cache, reuse the fork's existing steps for natives and JRE packaging, build APK (`assembleRelease`; fall back to `assembleDebug` if no keystore secrets exist), rename to `litedirts-<tag>-arm64.apk`, upload as artifact.
- Signing: keystore from secrets `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`. If the user has no keystore, give exact steps to generate one with `keytool` and add the secrets.
- Release: `softprops/action-gh-release` with `permissions: contents: write`, attaching the APK; release notes mention "unofficial", the license, and supported versions.

## 9. Definition of Done (check before tagging `v1.0.0`)

- CI build is green and produces the arm64 APK.
- APK installs on a real arm64 device and shows the litedirts name, icon, and glass UI.
- Microsoft login completes and the profile name appears.
- At least one vanilla version downloads and reaches the main menu; a world can be created and loaded.
- Touch controls work in-game.
- License file and attribution are present; no game files in the APK.
- Release page has the APK attached and a working download link.

If any item fails: read the logs, fix, rebuild, and repeat. Do not publish a Release that fails the checklist; report what failed instead.

## 10. Known Risks

- Performance varies by device and renderer; 4GB+ RAM recommended.
- Newer Minecraft versions may need renderer or JRE updates upstream.
- The Microsoft login flow depends on Microsoft/Mojang services staying compatible.
- The upstream repo's build tooling may change; pin to a known-good commit or tag when forking.
