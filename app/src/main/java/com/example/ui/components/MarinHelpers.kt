package com.example.ui.components

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import com.example.localization.AppLanguageManager
import com.example.localization.AppStrings

const val NEWSTHING_GITHUB_URL = "https://github.com/DemonCodes-tech/Newsthing"
const val CURRENT_RELEASE_VERSION = "v2.2.0"

data class AppReleaseNote(
    val version: String,
    val title: String,
    val summary: String,
    val isCurrent: Boolean = false,
    val oldHighlights: List<String> = emptyList(),
    val newHighlights: List<String> = emptyList()
)

val NEWSTHING_RELEASE_LOG = listOf(
    AppReleaseNote(
        version = CURRENT_RELEASE_VERSION,
        title = "Folded-Paper Heart Logo, 6 Languages, Clustered Live Wires, Listen Mode, Daily Briefing, Folders, Widget & Marin Moods",
        summary = "New folded-paper black-and-pink heart logo, 7-variant localization & auto-translation, native-language RSS wires with cross-outlet clustering & custom/muted sources, full in-app stories with progress-safe offline sync, hands-free Listen Mode TTS, 100% on-device Daily Briefings & Story Q&A (+ optional Cloud Gemini AI), folders/quotes/reading stats, dual-engine Home Widget, pulsing/morphing badges, sonar & scatter particle physics, 150% text scaling, Marin Moods, and zero-scroll cards.",
        isCurrent = true,
        oldHighlights = listOf(
            "Where It Started (Nothing News v1.0.0): Launched as a clean black-and-white news reader inspired by Nothing OS, with 3-source fact checking, red alert accents, and an offline Saved Library.",
            "What Felt Rough Before (v1.0.0 -> v2.1.0): NewsThing only spoke English with fixed English-only RSS links and no clustering, audio mode, widget, folders/stats, or Daily Briefing; stories needed external websites, words could disappear on Nothing Light Mode buttons, text size couldn't scale, onboarding had 9 steps, and dialogue cards required scrolling."
        ),
        newHighlights = listOf(
            "6 Global Languages (7 Variants) & Auto Device Match: Full localization across Arabic (with RTL layout & speech-pointer mirroring), Simplified Chinese, Traditional Chinese, English, French, Russian, and Spanish—matching your phone's default language automatically with instant switching and zero leftover English.",
            "Auto Live Story & Full-Article Translation: Native-language RSS feeds match your active language while any new RSS wire story and full in-app article automatically translate into your chosen language with fast local caching.",
            "Cross-Outlet Clustering, Custom RSS & Source Muting: Automatically clusters matching headlines from independent outlets into real multi-source audits, extracts richer JSON-LD articles/photos, lets you add & test custom RSS feeds, and mutes noisy sources.",
            "Hands-Free Listen Mode (Android TTS): Play single articles paragraph-by-paragraph, listen to a continuous feed queue, or hear your Daily Briefing read aloud with 0.85x–1.5x speed control, persistent mini-player bar, and notification controls.",
            "100% On-Device Daily Briefings & Story Q&A (+ Optional Cloud Gemini AI): Instant offline zero-telemetry Daily Briefings, bullet summaries, and grounded Story Q&A out of the box—plus an optional Settings switch for Firebase AI Logic Gemini streaming.",
            "Folders, Quote Highlights, Reading Stats & Dual-Style Widget: Organize saved stories into custom folders, bookmark memorable quotes with notes, track daily streaks/minutes, and pin the Nothing OS / Material You home-screen widget.",
            "Step 1 Marin Language Card, Sonar Physics & Zero-Scroll Cards: Interactive sonar wave dot ripples, soft particle repulsion, Marin Moods + Secret #2 trivia, Chibi Update Watch portrait, and full-fit zero-scroll cards.",
            "New Folded-Paper Heart Logo: Refreshed NewsThing's app icon, in-app header emblem, and README artwork with a crisp folded paper and black-and-pink heart.",
            "Full Stories & Updates Inside the App: Stories automatically fetch full multi-paragraph text, images, and key facts when opened—plus an Update button in the reader so you never have to leave for external websites.",
            "Saved Reading Progress Kept Safe: Updating a saved story refreshes its offline content while preserving your exact reading progress.",
            "Theme Status Badges (Pulsing Dot & Morphing Shapes): Feed headers, story cards, and the reader feature a pulsing Signal Red dot in Nothing OS and continuously morphing M3 shapes in Material You.",
            "Clear Words in Light Mode: Fixed a color bug in Nothing OS Light Mode so selected buttons and cards never hide text.",
            "Bigger App Text (Up to 150%): Added an easy text-size slider in Settings and the setup guide to make every word in the app larger and easier to read.",
            "Floating Material You Shapes: Added colorful background shapes and subtle corner accents that float around the screen and smoothly shift between 9 playful forms.",
            "Interactive Touch & Bounce: Tap or drag any floating shape to feel a gentle vibration, watch it change shape right away, and see it bounce away.",
            "Pulsing Red Dots in Nothing OS: Upgraded the Nothing OS background with glowing red dot waves that pulse gently and ripple wherever you touch.",
            "Gentle Vibrations With a Switch: Added soft touch vibrations across buttons, switches, shapes, and dots, plus a Settings switch to turn them off anytime.",
            "Squiggling & Dot Progress Bars: Replaced straight reading bars with a wavy squiggling line in Material You and black-to-red dots in Nothing OS across articles, saved stories, and setup.",
            "Faster & Cleaner Live News: News feeds load together at once for quicker updates, with messy web symbols cleaned up automatically.",
            "More Alert Controls & Reader Zoom: Added all 5 breaking-news alert switches in Settings along with quick A- / Aa / A+ text sizing inside articles.",
            "Saved Search & Quick Reset Buttons: Added instant search and a safe Clear All option in your Saved Library, plus one-tap X buttons to clear searches and filters."
        )
    ),
    AppReleaseNote(
        version = "v2.1.0",
        title = "The Complete Evolution: From Nothing News to NewsThing",
        summary = "Contributors of NewsThing (u/Fall_Spezialgelagert), real Android device notifications (POST_NOTIFICATIONS), Marin's zero-data pledge, and complete GitHub release history.",
        isCurrent = false,
        oldHighlights = listOf(
            "Original Identity (Nothing News v1.0.0): Launched as a stark OLED black monochrome (#0D0D0D) wire reader inspired by Nothing OS.",
            "Original Limitations: Had only a small static wire feed, simulated notification toggles without system alerts, and no contributor or GitHub update hub."
        ),
        newHighlights = listOf(
            "Rebrand & Contributors of NewsThing: Renamed from Nothing News to NewsThing thanks to u/Fall_Spezialgelagert (\"The Name Giver\" on Reddit), featured alongside Marin saying \"Thanks Pookies!\".",
            "Live Dual-OS Engine, 100+ Broadcasters, Real Device Notifications (POST_NOTIFICATIONS), and Zero-Telemetry Privacy Promise."
        )
    ),
    AppReleaseNote(
        version = "v2.0.0",
        title = "NewsThing Rebrand, Marin Guide & GitHub Updates",
        summary = "Launched NewsThing branding, interactive onboarding with Marin Kitagawa, theme-adaptive B&W Nothing OS portraits, Settings Update Log, and direct GitHub updates."
    ),
    AppReleaseNote(
        version = "v1.5.0",
        title = "100+ Global Broadcasters & Channel Logos",
        summary = "Added custom badges for CNN, BBC, Al Jazeera, DW, Reuters, NHK, and 100+ verified channels plus pinned favorite carousel sorting."
    ),
    AppReleaseNote(
        version = "v1.2.0",
        title = "Dual-OS Engine & Adaptive Layout",
        summary = "Real-time switching between OLED Nothing OS Space Mono monochrome and Material You dynamic color with foldable and tablet support."
    ),
    AppReleaseNote(
        version = "v1.0.0",
        title = "Original \"Nothing News\" Launch",
        summary = "Where it all began: originally titled Nothing News with the 3-Source Fact Audit protocol, Signal Red variance radar, offline Saved Library, and OLED dot-matrix design."
    )
)

/**
 * Pure achromatic contrast ColorMatrix for Marin portraits when Nothing OS mode is active.
 * Keeps monochrome balanced without color tinting; returns null in Material You mode.
 */
fun marinColorFilter(isNothing: Boolean): ColorFilter? {
    if (!isNothing) return null
    val c = 1.15f
    val t = (-0.5f * c + 0.5f) * 255f
    val rW = 0.2126f * c
    val gW = 0.7152f * c
    val bW = 0.0722f * c
    val monoColorMatrix = ColorMatrix(
        floatArrayOf(
            rW, gW, bW, 0f, t,
            rW, gW, bW, 0f, t,
            rW, gW, bW, 0f, t,
            0f, 0f, 0f, 1f, 0f
        )
    )
    return ColorFilter.colorMatrix(monoColorMatrix)
}

fun openGitHubRepository(context: Context) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(NEWSTHING_GITHUB_URL)).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        val strings = AppStrings.of(AppLanguageManager.getEffectiveLanguage(context))
        Toast.makeText(
            context,
            strings.noBrowserToastFmt.format(NEWSTHING_GITHUB_URL),
            Toast.LENGTH_SHORT
        ).show()
    }
}

fun openRedditProfile(context: Context, username: String) {
    val url = "https://www.reddit.com/user/$username/"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        val strings = AppStrings.of(AppLanguageManager.getEffectiveLanguage(context))
        Toast.makeText(
            context,
            strings.noBrowserToastFmt.format(url),
            Toast.LENGTH_SHORT
        ).show()
    }
}
