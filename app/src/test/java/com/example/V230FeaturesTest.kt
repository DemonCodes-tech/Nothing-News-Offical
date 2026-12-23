package com.example

import android.content.Context
import android.content.Intent
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.ai.AssistantUiState
import com.example.ai.OnDeviceNewsAssistant
import com.example.audio.NewsTtsPlayer
import com.example.data.local.AppDatabase
import com.example.data.local.FeedSourcePreferences
import com.example.data.local.ReadingActivityEntity
import com.example.data.model.DiscrepancyClaim
import com.example.data.model.NewsArticle
import com.example.data.remote.CustomRssFeed
import com.example.data.remote.LiveNewsFeedService
import com.example.data.remote.RssSourceCatalog
import com.example.data.remote.StoryClusterer
import com.example.data.repository.NewsRepository
import com.example.localization.AppLanguageOption
import com.example.localization.AppStrings
import com.example.ui.components.MarinMood
import com.example.ui.components.computeReadingStatsSummary
import com.example.ui.theme.DesignStyle
import com.example.ui.viewmodel.NewsViewModel
import com.example.widget.NewsThingWidgetProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class V230FeaturesTest {

    private fun newInMemoryDb(context: Context): AppDatabase =
        Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()

    @Test
    fun `rss source catalog routes native wires per language includes custom feeds and filters muted sources`() {
        val custom = CustomRssFeed(
            id = "custom_1",
            name = "Science Monitor",
            url = "https://example.org/science/rss.xml"
        )

        val arabicFeeds = RssSourceCatalog.feedsFor(
            language = AppLanguageOption.ARABIC,
            customFeeds = listOf(custom),
            mutedSources = setOf("CNN", "DW-AR")
        )

        // Custom feeds and native Arabic feeds appear ahead of core English wires
        assertEquals("https://example.org/science/rss.xml", arabicFeeds.first().feedUrl)
        assertTrue(arabicFeeds.any { it.languageCode == "ar" && it.outletCode == "BBC-AR" })
        // Muted sources are excluded by outlet code
        assertFalse(arabicFeeds.any { it.outletCode.equals("CNN", ignoreCase = true) })
        assertFalse(arabicFeeds.any { it.outletCode.equals("DW-AR", ignoreCase = true) })

        val zhTwFeeds = RssSourceCatalog.feedsFor(AppLanguageOption.CHINESE_TRADITIONAL)
        assertTrue(zhTwFeeds.any { it.languageCode == "zh-tw" && it.outletCode == "CNA-TW" })

        val frFeeds = RssSourceCatalog.feedsFor(AppLanguageOption.FRENCH)
        assertTrue(frFeeds.any { it.languageCode == "fr" && it.outletCode == "RFI" })
    }

    @Test
    fun `story clusterer merges matching multi-outlet headlines and flags numeric discrepancies`() {
        val bbc = NewsArticle(
            id = "bbc_1",
            title = "Geneva climate summit approves 120 million emergency grid funding",
            summary = "Delegates in Geneva backed 120 million dollars for coastal grid repairs after storms.",
            content = "Delegates in Geneva backed 120 million dollars for coastal grid repairs after winter storms.",
            source = "BBC News",
            outletCode = "BBC",
            category = "CLIMATE",
            timestampString = "5m ago",
            factScore = 92,
            primarySourcesCount = 1
        )
        val dw = NewsArticle(
            id = "dw_1",
            title = "Geneva climate summit approves 145 million emergency grid funding",
            summary = "European delegates at the Geneva climate summit confirmed 145 million euros for grid repairs.",
            content = "European delegates at the Geneva climate summit confirmed 145 million euros for grid repairs.",
            source = "DW (Deutsche Welle)",
            outletCode = "DW",
            category = "CLIMATE",
            timestampString = "3m ago",
            factScore = 91,
            primarySourcesCount = 1,
            imageUrl = "https://cdn.example.org/photos/geneva-summit.jpg"
        )
        val unrelatedSport = NewsArticle(
            id = "sport_1",
            title = "Tokyo marathon sets new course record",
            summary = "Runners finished under clear skies in Tokyo.",
            content = "Runners finished under clear skies in Tokyo.",
            source = "BBC Sport",
            outletCode = "BBC-SPORT",
            category = "SPORTS",
            timestampString = "10m ago",
            factScore = 95,
            primarySourcesCount = 1
        )

        val clustered = StoryClusterer.clusterAndEnrich(listOf(bbc, dw, unrelatedSport))
        assertEquals(2, clustered.size)

        val mergedClimate = clustered.first { it.category == "CLIMATE" }
        assertEquals(2, mergedClimate.primarySourcesCount)
        assertTrue(mergedClimate.crossCheckSources.containsAll(listOf("BBC News", "DW (Deutsche Welle)")))
        assertEquals(2, mergedClimate.verifiedSources.size)
        assertEquals("https://cdn.example.org/photos/geneva-summit.jpg", mergedClimate.imageUrl)
        assertTrue(mergedClimate.flaggedDiscrepancies.any { it.isContested && it.claimText.contains("120") && it.claimText.contains("145") })
    }

    @Test
    fun `story clusterer merges CJK headlines using character bigrams`() {
        val cnA = NewsArticle(
            id = "cn_a",
            title = "全球气候峰会通过清洁能源转型协议",
            summary = "多国代表签署全球气候峰会清洁能源协议并设定减排目标",
            content = "多国代表签署全球气候峰会清洁能源协议并设定减排目标",
            source = "BBC 中文",
            outletCode = "BBC-ZH",
            category = "CLIMATE",
            timestampString = "2m ago",
            factScore = 92,
            primarySourcesCount = 1
        )
        val cnB = NewsArticle(
            id = "cn_b",
            title = "全球气候峰会正式通过清洁能源转型协议",
            summary = "各国代表就全球气候峰会清洁能源转型方案达成一致",
            content = "各国代表就全球气候峰会清洁能源转型方案达成一致",
            source = "德国之声 DW 中文",
            outletCode = "DW-ZH",
            category = "CLIMATE",
            timestampString = "4m ago",
            factScore = 92,
            primarySourcesCount = 1
        )

        val result = StoryClusterer.clusterAndEnrich(listOf(cnA, cnB))
        assertEquals(1, result.size)
        assertEquals(2, result.first().primarySourcesCount)
    }

    @Test
    fun `live news feed service filters junk images normalizes https and extracts json ld`() {
        assertFalse(LiveNewsFeedService.isValidEditorialImageUrl("https://cdn.example.org/1x1.png"))
        assertFalse(LiveNewsFeedService.isValidEditorialImageUrl("https://ads.doubleclick.net/pixel.jpg"))
        assertFalse(LiveNewsFeedService.isValidEditorialImageUrl("https://example.org/static/logo.svg"))
        assertFalse(LiveNewsFeedService.isValidEditorialImageUrl("https://example.org/assets/favicon.png"))
        assertTrue(LiveNewsFeedService.isValidEditorialImageUrl("https://ichef.bbci.co.uk/news/1024/cpsprodpb/photo.jpg"))

        assertEquals(
            "https://media.example.org/hero.jpg",
            LiveNewsFeedService.normalizeHttpsUrl("http://media.example.org/hero.jpg")
        )

        val html = """
            <html>
              <head>
                <script type="application/ld+json">
                  {
                    "@context": "https://schema.org",
                    "@type": "NewsArticle",
                    "description": "Verified port reopening update.",
                    "articleBody": "Port authorities confirmed full cargo berth operations resumed early Tuesday following safety inspections across all three terminals.",
                    "image": ["http://cdn.example.org/images/port-operations.jpg"]
                  }
                </script>
              </head>
              <body></body>
            </html>
        """.trimIndent()

        val meta = LiveNewsFeedService.extractJsonLdMetadata(html)
        assertTrue(meta.articleBody?.contains("Port authorities confirmed") == true)
        assertEquals("Verified port reopening update.", meta.description)
        assertEquals("https://cdn.example.org/images/port-operations.jpg", meta.imageUrl)
    }

    @Test
    fun `on device news assistant builds daily briefing summary and grounded qa offline`() {
        val sample = NewsArticle(
            id = "aid_1",
            title = "Nordic Subsea Power Link Reaches 1400 MW Capacity",
            summary = "Grid operators validated 1400 MW bidirectional transmission across 720 km of subsea cable.",
            content = "Engineers completed testing on the 720 km Nordic subsea interconnector.\n\nOperational capacity stabilized at 1400 MW with automated fault isolation.",
            source = "Reuters",
            category = "CLIMATE",
            timestampString = "10m ago",
            factScore = 97,
            primarySourcesCount = 3,
            keyFacts = listOf(
                "1400 MW bidirectional grid link entered commercial operation",
                "720 km high-voltage direct-current subsea corridor"
            ),
            flaggedDiscrepancies = listOf(
                DiscrepancyClaim(
                    claimText = "Cost cited between 1.8B and 2.1B EUR",
                    isContested = true,
                    varianceDetails = "Initial vs updated substation budget",
                    establishedConsensus = "Core 1400 MW capacity is confirmed by both operators."
                )
            )
        )

        val briefing = OnDeviceNewsAssistant.buildLocalDailyBriefing(listOf(sample), AppLanguageOption.ENGLISH)
        assertFalse(briefing.isCloudAi)
        assertTrue(briefing.verifiedHighlights.isNotEmpty())
        assertTrue(briefing.contestedAlerts.isNotEmpty())
        assertTrue(briefing.keyNumbers.any { it.contains("1400") })

        val summary = OnDeviceNewsAssistant.summarizeArticle(sample, AppLanguageOption.ENGLISH)
        assertTrue(summary.contains("97%"))
        assertTrue(summary.contains("1400 MW"))

        val qa = OnDeviceNewsAssistant.answerQuestion(sample, "What is the capacity in MW?", AppLanguageOption.ENGLISH)
        assertTrue(qa.contains("1400"))
        assertTrue(qa.contains("Reuters"))
    }

    @Test
    fun `room v5 supports folders quote highlights and streak computation`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = newInMemoryDb(context)
        try {
            val repo = NewsRepository(db.articleDao())
            val article = NewsRepository.getBaselineArticles().first()

            repo.toggleSaveArticle(article, isCurrentlySaved = false)
            repo.updateArticleFolder(article, "Deep Dives")

            val savedList = repo.savedArticles.first()
            assertEquals(1, savedList.size)
            assertEquals("Deep Dives", savedList.first().folderName)

            repo.addHighlight(article, "Verified clean water delivery across 18 corridors", "Check follow-up")
            val highlights = repo.allHighlights.first()
            assertEquals(1, highlights.size)
            assertEquals("Verified clean water delivery across 18 corridors", highlights.first().quoteText)
            assertEquals("Check follow-up", highlights.first().note)

            repo.deleteHighlight(highlights.first().id)
            assertTrue(repo.allHighlights.first().isEmpty())

            repo.recordReadingSession(minutesDelta = 4, articlesDelta = 2, listenedDelta = 1)
            val activities = repo.readingActivity.first()
            assertEquals(1, activities.size)
            assertEquals(4, activities.first().minutesRead)
            assertEquals(2, activities.first().articlesReadCount)
            assertEquals(1, activities.first().listenedCount)
        } finally {
            db.close()
        }
    }

    @Test
    fun `computeReadingStatsSummary calculates consecutive daily streaks accurately`() {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val today = Calendar.getInstance()
        val yesterday = (today.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -1) }
        val twoDaysAgo = (today.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -2) }
        val fiveDaysAgo = (today.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -5) }

        val entries = listOf(
            ReadingActivityEntity(sdf.format(today.time), articlesReadCount = 2, minutesRead = 5, listenedCount = 1),
            ReadingActivityEntity(sdf.format(yesterday.time), articlesReadCount = 1, minutesRead = 3, listenedCount = 0),
            ReadingActivityEntity(sdf.format(twoDaysAgo.time), articlesReadCount = 3, minutesRead = 7, listenedCount = 2),
            ReadingActivityEntity(sdf.format(fiveDaysAgo.time), articlesReadCount = 4, minutesRead = 9, listenedCount = 0)
        )

        val summary = computeReadingStatsSummary(entries, today)
        assertEquals(3, summary.streakDays)
        assertEquals(10, summary.totalArticlesRead)
        assertEquals(24, summary.totalMinutesRead)
        assertEquals(3, summary.totalListened)
    }

    @Test
    fun `tts player manages single article queue pause next previous and rate cleanly`() {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
        val heardIds = mutableListOf<String>()
        val player = NewsTtsPlayer(
            context = null,
            coroutineScope = scope,
            initialRate = 1.0f,
            onArticleStartedOrHeard = { heardIds.add(it.id) }
        )
        val articles = NewsRepository.getBaselineArticles().take(2)

        player.playSingleArticle(articles.first(), AppLanguageOption.ENGLISH)
        assertTrue(player.state.value.isActive)
        assertTrue(player.state.value.isPlaying)
        assertFalse(player.state.value.isQueueMode)
        assertEquals(articles.first().id, player.state.value.currentArticle?.id)
        assertEquals(listOf(articles.first().id), heardIds)

        player.togglePlayPause()
        assertFalse(player.state.value.isPlaying)
        assertTrue(player.state.value.isPaused)

        player.setSpeechRate(1.25f)
        assertEquals(1.25f, player.state.value.speechRate, 0.01f)
        assertEquals("1.25x", NewsTtsPlayer.formatRateLabel(1.25f))

        player.playQueue(articles, startIndex = 0, language = AppLanguageOption.ENGLISH)
        assertTrue(player.state.value.isQueueMode)
        assertEquals(2, player.state.value.queueSize)
        assertEquals(0, player.state.value.queueIndex)

        player.next()
        assertEquals(1, player.state.value.queueIndex)

        player.previous()
        assertEquals(0, player.state.value.queueIndex)

        player.stop()
        assertFalse(player.state.value.isActive)
        player.shutdown()
    }

    @Test
    fun `view model persists cloud ai opt in custom feeds muted sources marin mood and widget intents`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val prefs = context.getSharedPreferences("nothing_news_prefs", Context.MODE_PRIVATE)
        prefs.edit().clear().commit()
        FeedSourcePreferences.saveCustomFeeds(prefs, emptyList())

        val db = newInMemoryDb(context)
        try {
            val vm = NewsViewModel(NewsRepository(db.articleDao()), context)

            // Cloud AI is strictly opt-in (false by default)
            assertFalse(vm.isCloudAiEnabled.value)
            vm.openDailyBriefing()
            assertTrue(vm.showDailyBriefing.value)
            assertNotNull(vm.dailyBriefingResult.value)
            assertFalse(vm.dailyBriefingResult.value!!.isCloudAi)
            assertEquals(AssistantUiState.Idle, vm.dailyBriefingStreamState.value)
            vm.dismissDailyBriefing()

            // Toggle Cloud AI and verify persistence
            vm.setCloudAiEnabled(true)
            assertTrue(FeedSourcePreferences.isCloudAiEnabled(prefs))

            // Toggle source muting
            vm.toggleMuteSource("CNN")
            assertTrue(vm.mutedSources.value.contains("CNN"))

            // Marin mood cycling and trivia modal
            val initialMood = vm.marinMood.value
            vm.cycleMarinMood()
            assertFalse(vm.marinMood.value == initialMood)
            vm.openMarinCosplayTrivia()
            assertTrue(vm.showMarinCosplayTrivia.value)
            vm.dismissMarinCosplayTrivia()
            assertFalse(vm.showMarinCosplayTrivia.value)

            // Widget briefing shortcut intent
            vm.handleNotificationIntent(Intent().apply {
                putExtra(NewsThingWidgetProvider.EXTRA_OPEN_BRIEFING, true)
            })
            assertTrue(vm.showDailyBriefing.value)
            vm.dismissDailyBriefing()

            // Widget listen shortcut intent
            vm.handleNotificationIntent(Intent().apply {
                putExtra(NewsThingWidgetProvider.EXTRA_START_LISTEN, true)
            })
            assertTrue(vm.ttsState.value.isActive)
            assertTrue(vm.ttsState.value.isQueueMode)
            vm.stopTts()

            // Speech rate cycle
            assertEquals(1.0f, vm.ttsSpeechRate.value, 0.01f)
            vm.cycleTtsSpeechRate()
            assertEquals(1.25f, vm.ttsSpeechRate.value, 0.01f)
            assertEquals(1.25f, FeedSourcePreferences.loadTtsSpeechRate(prefs), 0.01f)
        } finally {
            prefs.edit().clear().commit()
            db.close()
        }
    }

    @Test
    fun `home widget renders remote views across both themes and light or dark modes`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val prefs = context.getSharedPreferences(NewsThingWidgetProvider.PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().clear().commit()

        val article = NewsRepository.getBaselineArticles().first()
        NewsThingWidgetProvider.saveTopStorySnapshot(context, article)

        listOf(DesignStyle.NOTHING_OS, DesignStyle.MATERIAL_YOU).forEach { style ->
            listOf(true, false).forEach { dark ->
                prefs.edit()
                    .putString("design_style", style.name)
                    .putBoolean("dark_mode", dark)
                    .commit()
                val views = NewsThingWidgetProvider.buildRemoteViews(context)
                assertNotNull(views)
                assertEquals(R.layout.widget_newsthing, views.layoutId)
            }
        }
        prefs.edit().clear().commit()
    }

    @Test
    fun `all 7 language variants provide complete v230 strings format templates and marin mood labels`() {
        val languages = listOf(
            AppLanguageOption.ENGLISH,
            AppLanguageOption.ARABIC,
            AppLanguageOption.CHINESE_SIMPLIFIED,
            AppLanguageOption.CHINESE_TRADITIONAL,
            AppLanguageOption.FRENCH,
            AppLanguageOption.RUSSIAN,
            AppLanguageOption.SPANISH
        )
        val requiredMoodKeys = MarinMood.entries.map { it.code }

        languages.forEach { lang ->
            val s = AppStrings.of(lang)
            assertTrue(s.briefingTitle.isNotBlank())
            assertTrue(s.dailyBriefingBtn.isNotBlank())
            assertTrue(s.listenModeLabel.isNotBlank())
            assertTrue(s.manageSourcesBtn.isNotBlank())
            assertTrue(s.cloudAiSettingsTitle.isNotBlank())
            assertTrue(s.readingStatsTitle.isNotBlank())
            assertTrue(s.folderGeneral.isNotBlank())
            assertTrue(s.saveQuoteBtn.isNotBlank())
            assertTrue(s.widgetBriefingShortcut.isNotBlank())
            assertTrue(s.widgetListenShortcut.isNotBlank())
            assertTrue(s.marinTriviaTitle.isNotBlank())

            assertTrue(s.aiQuickPrompts.size >= 3)
            assertTrue(s.marinTriviaBullets.size >= 3)
            requiredMoodKeys.forEach { key ->
                val pair = s.marinMoodLabels[key]
                assertNotNull("Missing marinMoodLabels[$key] for $lang", pair)
                assertTrue(pair!!.first.isNotBlank())
                assertTrue(pair.second.isNotBlank())
            }

            // Format templates should never throw MissingFormatArgumentException
            assertTrue(s.listenParagraphFmt.format(2, 5).contains("2"))
            assertTrue(s.listenQueueFmt.format(1, 4).contains("1"))
            assertTrue(s.customRssAddedFmt.format(12).contains("12"))
            assertTrue(s.statsStreakDaysFmt.format(3).contains("3"))
            assertTrue(s.statsArticlesReadFmt.format(7).contains("7"))
            assertTrue(s.statsMinutesFmt.format(15).contains("15"))
            assertTrue(s.statsListenedFmt.format(2).contains("2"))

            // Release log checks: all new updates are consolidated into current v2.2.0
            assertEquals("v2.2.0", s.releaseLog.first().version)
            assertTrue(s.releaseLog.first().isCurrent)
            assertNull(s.releaseLog.find { it.version == "v2.3.0" })
        }
    }
}
