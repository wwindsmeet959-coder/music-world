# AR MUSIC — Kotlin + Jetpack Compose

Native Android source project for **AR MUSIC** (`com.ar.music.app`, v1.0.0) — a private, local-first music streaming app with a Liquid Glass interface.

The original release APK was **R8-minified and obfuscated** (the Compose UI classes were renamed to single letters). This repository is a clean reconstruction of that app as a real buildable Gradle project, not the original author's build files:

- **Data layer** (`data/`, `di/`, `playback/`): translated from the unobfuscated classes in the release APK — data models, Room database, DataStore preferences, profile repository, YouTube Music (InnerTube) client, stream resolver, LRCLIB lyrics client, Media3 playback service, audio effects and offline downloads.
- **UI layer** (`ui/`): rebuilt with Jetpack Compose + Material 3 using the original typography (Instrument Serif, Inter, JetBrains Mono), colours, copy, layout ideas and behaviour recovered from the APK's resources, smali and extracted strings. Because the Compose code was obfuscated, this is a faithful recreation rather than a byte-for-byte decompile.
- **Assets**: launcher icon, notification icon and font files are taken from the APK.

The decompiled reference material (apktool decode, JADX output, original APK, apktool rebuild workflow) is preserved on the **`decompiled`** branch of this repository.

## Features

- **Home** — editorial hero card, mood chips, mood radio, "Made for you" and "Fresh this week" shelves, trending songs, recently played, trending searches.
- **Search** — live catalogue search (songs, artists, albums, taste-ranked by your listening), recent searches, trending search chips.
- **Library** — Liked Songs, local playlists, albums, artists, offline downloads.
- **Profile** — multiple local profiles with display name, username, bio, location, privacy toggles, listening stats, top artists, and an "About the Creator" page for Nishant.
- **Player** — full-screen now-playing overlay with scrubbable progress, seek, shuffle, repeat (off / all / one), playback speed, an in-player volume slider, buffering and clearer playback errors, queue pane, cover pane, synced word-level lyrics and lyric style switching (Folio, Monolith, Meridian, Booklet), plus a landscape standby stage (clock, date, cover and timed lyrics) when the phone is turned sideways, with OLED black behind the system bars. The cover pane can also be toggled full-bleed with an ambient light wash. The Home vinyl card shows theme-blended Holo lyrics and a visibly spinning record; tap it to open Now Playing and trigger a pebble-in-water ripple across the screen, press and hold to crack and shatter the glass, then it heals.
- **Playback** — Media3 `MediaSessionService` + ExoPlayer with streaming through a custom `DataSource` (`armusic://stream/<videoId>`) that resolves fresh audio streams on demand, retries expired URLs, and supports offline files. Crossfades follow AETHER rules (equal-power fade curves, no crossfade on repeat-one or gapless album tracks).
- **Audio effects** — 5-band equalizer presets (Flat, Warm, Bright, Bass boost), bass boost and a 64-bin visualizer.
- **Downloads** — offline downloads with progress, stored in Room + `filesDir/downloads`, and published to the device's Downloads folder on Android 10+.
- **Settings** — light/dark/system theme with Liquid Glass optics that adapt to the selected appearance, version-specific first-launch release notes, selectable Holo live-lyric fonts, animation controls, launch animation/sound, streaming quality, playback options, equalizer, lyric styles, reset to defaults.
- **Launch screen** — animated splash with an optional synthesized launch chime.
- Everything user-created (likes, playlists, profiles, downloads, play queue, settings) stays on the device.

## Tech stack

| Area | Libraries |
| --- | --- |
| Language / UI | Kotlin 2.0.21, Jetpack Compose (BOM 2024.10.01), Material 3, Navigation Compose |
| DI | Hilt 2.52 (KSP) |
| Persistence | Room 2.6.1, DataStore Preferences 1.1.1, kotlinx.serialization JSON 1.7.3 |
| Networking | OkHttp 4.12.0, org.json |
| Media | Media3 ExoPlayer / Session / DataSource 1.5.0 |
| Images / splash | Coil 2.7.0, core-splashscreen 1.0.1 |

`compileSdk`/`targetSdk` 35, `minSdk` 26, JDK 17.

## Project layout

```
app/src/main/java/com/ar/music/app/
├── ArMusicApp.kt              Application (@HiltAndroidApp)
├── MainActivity.kt            Single-activity host (@AndroidEntryPoint)
├── MainViewModel.kt           UI state, playback controller, prefs, library, profiles
├── di/NetworkModule.kt        OkHttpClient provider
├── data/
│   ├── Models.kt, Moods.kt, Lyrics.kt, Settings.kt, Profile.kt, Snapshots.kt, ExportModels.kt
│   ├── ProfileRepository.kt   Local profiles + avatar staging
│   ├── db/                    Room entities, DAOs, database, mappers, AppModule
│   ├── prefs/                 DataStore-backed UserPrefsStore, PrefsModule
│   └── remote/                ArApi, YtMusicClient, StreamResolver, LrcLibClient, models
├── playback/
│   ├── PlaybackService.kt     Media3 MediaSessionService + ExoPlayer
│   ├── ArStreamDataSource.kt  Resolving/retrying stream DataSource + factory
│   ├── OfflineDownloadManager.kt
│   ├── AudioEffectsManager.kt
│   └── LaunchSound.kt
└── ui/
    ├── ARMusicApp.kt          Root composable: tabs, mini player, overlays
    ├── UiModels.kt            Home feed models + editorial copy
    ├── theme/Theme.kt         Palette, typography, Material theme
    ├── glass/ARGlass.kt       Backdrop, glass panels, chips, track tables
    ├── components/MiniPlayer.kt
    └── screens/               Home, Search, Library, Profile, PlayerOverlay,
                               Settings, AboutCreator, Launch
```

## Building

Requirements: JDK 17 and the Android SDK (platform 35, build-tools 35).

```sh
# Debug APK
./gradlew assembleDebug        # or: gradle assembleDebug

# Minified release APK (unsigned debug-key only when built by CI)
./gradlew assembleRelease
```

This repository does not include the Gradle wrapper; install Gradle 8.9+ or generate the wrapper with `gradle wrapper --gradle-version 8.9`.

### CI

`.github/workflows/build-apk.yml` builds the app on GitHub Actions:

- Every push and pull request runs `assembleDebug` (JDK 17, Gradle 8.9) and uploads the APK as the **`AR-Music-debug-apk`** artifact.
- Manual **Build APK** runs (`workflow_dispatch`) can choose `debug` or `release`; release runs `assembleRelease`.

Download the artifact from the workflow run summary page.

## How it was reconstructed

1. Pulled the installed `com.ar.music.app` v1.0.0 APK and decoded it with apktool and JADX.
2. App classes kept their real names in `com.ar.music.app.data.*`, `di` and `playback`; these were translated to Kotlin.
3. The Compose UI was obfuscated, so screens, components, theme and copy were rebuilt from extracted string resources, layout/colour resources, fonts, manifest and observed behaviour.
4. Fixed the module wiring (Hilt modules, Gradle build files, manifest, resources) and validated through GitHub Actions.

## Notes & limitations

- This is a source-level reconstruction, not the original developer's repository. UI internals differ even though behaviour, look, copy and data flow follow the released app.
- The app streams from YouTube Music's public InnerTube endpoints and fetches lyrics from LRCLIB; availability depends on those third-party services and your network.
- Package name, version (`1.0.0`, build 1) and creator credits ("Nishant — Founder & Creator of AR MUSIC") are preserved from the original app.
- APKs built by CI are signed with a CI debug key, so installing over the original release may require uninstalling it first.
