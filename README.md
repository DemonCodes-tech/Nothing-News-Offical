<p align="center">
  <img src="public/assets/newsthing_logo.png" alt="NewsThing Logo — Folded Paper with Black & Pink Heart" width="140" />
</p>

<h1 align="center">NewsThing (v2.2.0)</h1>

<p align="center">
  A distraction-free, zero-spin Android news reader built with Kotlin and Jetpack Compose.<br/>
  Switch seamlessly between a stark <strong>Nothing OS</strong> monochrome engine and an expressive <strong>Material You</strong> dynamic color engine.
</p>

<p align="center">
  <strong>No ads. No accounts. No analytics. 100% on-device.</strong>
</p>

---

## What's New in v2.2.0

- **6 Global Languages (7 Variants) & Auto Device Match:** Full localization across **Arabic (with full RTL layout & speech-pointer mirroring)**, **Simplified Chinese (`zh-CN`)**, **Traditional Chinese (`zh-TW`)**, **English**, **French**, **Russian**, and **Spanish**—automatically matching your device language on startup with instant in-app switching and zero leftover English across screens, alerts, and curated stories.
- **Native-Language RSS Wires, Cross-Outlet Clustering & Custom/Muted Sources:** Prioritizes authentic native-language RSS feeds matching your active language, automatically clusters matching headlines from independent outlets into real multi-source audits with numeric discrepancy flags, extracts cleaner JSON-LD bodies and editorial photos, and lets you add & test custom RSS feeds or mute noisy outlets.
- **Automatic Live Story & Full-Article Translation:** Every newly fetched RSS wire story and full in-app article automatically translates into your chosen language via `LiveStoryTranslator` with fast on-device caching.
- **Hands-Free Listen Mode (Android TTS):** Play single articles paragraph-by-paragraph, listen to a continuous feed queue, or hear your Daily Briefing read aloud with `0.85x–1.5x` speed control, a persistent mini-player bar, and playback notification controls.
- **100% On-Device Daily Briefings & Story Q&A (+ Optional Cloud Gemini AI):** Zero-telemetry offline Daily Briefings, bullet summaries, and grounded Story Q&A out of the box—plus an optional Settings toggle for Firebase AI Logic Gemini streaming.
- **Reading Folders, Quote Highlights, Reading Stats & Dual-Style Widget:** Organize saved stories into custom folders, save memorable quotes with notes, track daily reading streaks and minutes, and add the Nothing OS / Material You home-screen widget.
- **Step 1 Marin Language Card, Sonar Physics, Marin Moods & Chibi Update Watch:** Upgraded onboarding to a **10-step guide** starting with Marin holding the Language Card, sonar wave ripples & soft particle repulsion, cycleable Marin Moods + Secret #2 trivia, chibi Update Log portrait, and zero-scroll dialogue/lore cards.

- **New Folded-Paper Heart Logo:** Brand-new crisp flat launcher icon, adaptive icon, in-app header emblem, and README mark featuring a folded sheet of paper with a dual-tone black-and-pink heart.
- **Full In-App Stories & Manual Updates:** Opening any dispatch automatically fetches full multi-paragraph article text, imagery, key chronological facts, and primary source excerpts directly inside the reader—no external browser required. Includes an **Update Story** button to refresh details anytime.
- **Progress-Preserving Offline Sync:** Updating a bookmarked story (manually or via background sync) refreshes its offline Room SQLite content while strictly preserving your saved reading progress.
- **Engine-Specific Live Status Badges:**
  - **Nothing OS:** Animated pulsing Signal Red (`#D71921`) dot with an expanding sonar halo across the feed header, story cards, and article reader.
  - **Material You / M3 Expressive:** Continuously morphing 9-shape Material 3 Expressive pill badges.
- **Squiggle & Dot-Array Progress Bars:** Animated wavy squiggle bars with a riding indicator dot in Material You and black-to-Signal-Red dot-matrix arrays in Nothing OS across articles, saved stories, and onboarding.
- **Interactive Motion & Tactile Haptics:**
  - **Nothing OS:** Pulsing red dot-matrix background grid that ripples wherever you tap.
  - **Material You:** Floating shapes smoothly morphing across 9 expressive forms (*Organic Flower, Scalloped Squircle, Clover, Soft Pill, Burst Star, Rounded Diamond, Soft Circle, Organic Blob, Soft Heart*) with touch-to-morph and scatter-bounce physics.
  - Dedicated **Haptic Feedback** toggle in Settings.
- **Accessibility & Contrast Upgrades:** App-wide **100%–150% text-size slider** in Settings and onboarding, quick `A-` / `Aa` / `A+` reader text zoom, and fixed Nothing OS Light Mode contrast so every button and card stays crisp and legible.
- **Faster Parallel Live Wire Loading:** Simultaneous OkHttp feed fetching across 12 verified international RSS/Atom feeds with automatic HTML entity cleanup and HTTPS enforcement.

---

## Core Features

### Dual-OS Visual Engine (Dark & Light Modes)
- **Nothing OS Monochrome:** OLED Pure Black (`#0D0D0D`) dark mode and crisp monochrome light mode (`#F5F5F5`), `Space Mono` & `Space Grotesk` bundled fonts, `1dp` hairline borders, mechanical switches, and `Signal Red` (`#D71921`) strictly reserved for live indicators and audit flags.
- **Material You / M3 Expressive:** Dynamic wallpaper color extraction (`dynamicDarkColorScheme` / `dynamicLightColorScheme` on Android 12+), rounded tonal containers, morphing 9-shape accents, and expressive motion.

### 3-Source Fact Audit & Discrepancy Radar
- Cross-checks dispatches across independent wire bureaus with transparent credibility scores, chronological key-fact timelines, and inline **Signal Red discrepancy callouts** whenever outlets report conflicting figures or claims.

### My Feed vs. World Wire & 100+ Global Broadcasters
- **100+ Verified Broadcasters:** Custom channel badges for UN News, BBC News, Al Jazeera English, DW, France 24, CNN International, Sky News, NPR, Reuters, NHK, and more—with pinned favorite carousel sorting.
- **Personalization Engine (`My Feed`):** Customize country focus, political alignment lens (*Non-Partisan*, *Specific Parties*, *Political Spectrum*, plus *All-Sides* balanced viewpoints), and 11 topic categories (*All Wires, Sports, Tech, Cars, AI, Economy, Entertainment, Health, Climate, Palestine & Gaza, Global*).
- **Adaptive Layouts:** Responsive phone, foldable, and expanded tablet two-pane (list + detail + navigation rail) layouts.

### Offline Archive, Real Notifications & Background Sync
- **Room SQLite Persistence:** Save full stories offline, search your Saved Library, track reading progress, and manage storage with a safe Clear All confirmation.
- **Real System Alerts (`POST_NOTIFICATIONS`):** Five toggleable emergency/alert categories (*Natural Disasters*, *Humanitarian & Conflict Crisis*, *Global Health Emergencies*, *Science & Climate*, *Economy & Energy*).
- **Background Sync:** Hourly WorkManager sync plus an optional Foreground Live Sync service (`NewsLiveSyncService`).

### Zero-Telemetry Privacy Promise
- No login walls, no accounts, no analytics SDKs, no advertising IDs, and no tracking servers. All preferences, pinned outlets, and offline saved articles live solely on your device.

### Interactive 10-Step Onboarding & Update Log
- Guided **10-step** setup wizard (starting with the live Language Card) with Marin Kitagawa portraits (monochrome in Nothing OS, full color in Material You), Settings **Update Log**, direct GitHub release links, and discoverable title/version easter eggs.

---

## Community Hall of Fame ("Thanks Pookies!")

- **The Name Giver (Reddit):** [`u/Fall_Spezialgelagert`](https://www.reddit.com/user/Fall_Spezialgelagert/) — *Gave NewsThing its official name on Reddit.*
- **Beta Testers:** **Adomio** and **sharpxii_** — *Tested early builds and helped polish NewsThing.*

---

## Tech Stack

- **Language & UI:** Kotlin, Jetpack Compose, Material Design 3 (`androidx.compose.material3`), Edge-to-Edge Window Insets
- **Architecture:** MVVM (`NewsViewModel` + `StateFlow`) → `NewsRepository` → Room SQLite & OkHttp remote feed/article parser
- **Persistence & Sync:** AndroidX Room (with KSP), WorkManager, Foreground Data Sync Service
- **Networking & Media:** OkHttp, XmlPullParser + HTML article extractor, Coil (`coil-compose`)
- **Testing:** JUnit 4, Kotlin Coroutines Test, Robolectric (`@Config` offline instrumentation verification)

---

## Project Structure

```text
app/src/main/java/com/example/
├── data/
│   ├── background/      # WorkManager periodic sync, foreground live sync service & battery helper
│   ├── local/           # Room AppDatabase (v4), ArticleDao & ArticleEntity
│   ├── model/           # NewsArticle, BroadcasterRegistry (100+ outlets), PersonalizationCatalog
│   ├── notifications/   # Notification channels & real Android alert dispatcher
│   ├── remote/          # Parallel RSS/Atom fetcher & full in-app HTML story extractor
│   └── repository/      # NewsRepository with progress-preserving offline sync
├── localization/        # 7-variant AppText catalogs, CuratedStoryLocalizer & LiveStoryTranslator
├── ui/
│   ├── components/      # EngineStatusBadge, NewsThingLogoBadge, Squiggle/Segmented bars,
│   │                    # DotFieldBackground, MaterialYouExpressiveShapes, Marin guides & Hall of Fame
│   ├── screens/         # FeedScreen (1 & 2-pane), ArticleDetailScreen, SavedLibraryScreen, SettingsScreen
│   ├── theme/           # Dual-OS Color, Space Mono/Grotesk Type, 9 M3 Morph Shapes & AppHaptics
│   └── viewmodel/       # NewsViewModel & adaptive ReaderTextScale / AppFontScale state
└── MainActivity.kt      # Edge-to-edge host, runtime permissions, adaptive NavigationRail & overlays
```

---

## Getting Started

**Prerequisites:** Android Studio (or Gradle + Android SDK 36)

1. Clone the repository:
   ```sh
   git clone https://github.com/DemonCodes-tech/Newsthing.git
   ```
2. Open the project in Android Studio and let Gradle sync, or build from the command line:
   ```sh
   gradle assembleDebug
   ```
3. Run the local JVM & Robolectric test suite:
   ```sh
   gradle :app:testDebugUnitTest
   ```

---

## Status

Solo open-source project actively maintained on GitHub: [DemonCodes-tech/Newsthing](https://github.com/DemonCodes-tech/Newsthing). Open an issue if you spot a bug or want to suggest an outlet or improvement.

---

Made by Demon 🖤
