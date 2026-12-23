package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ai.AssistantUiState
import com.example.ai.DailyBriefingResult
import com.example.ai.GeminiNewsAssistant
import com.example.ai.OnDeviceNewsAssistant
import com.example.ai.StoryQaMessage
import com.example.audio.NewsTtsPlayer
import com.example.audio.TtsPlaybackState
import com.example.data.background.BackgroundSyncManager
import com.example.data.local.ArticleHighlightEntity
import com.example.data.local.FeedSourcePreferences
import com.example.data.local.ReadingActivityEntity
import com.example.data.model.AlignmentMode
import com.example.data.model.BackgroundSyncPreferences
import com.example.data.model.FeedTab
import com.example.data.model.NewsArticle
import com.example.data.model.NewsPersonalizationEngine
import com.example.data.model.PersonalizationCatalog
import com.example.data.model.UserFeedProfile
import com.example.data.notifications.NewsNotificationHelper
import com.example.data.remote.CustomRssFeed
import com.example.data.repository.NewsRepository
import com.example.localization.AppLanguageManager
import com.example.localization.AppLanguageOption
import com.example.localization.AppStrings
import com.example.ui.components.MarinMood
import com.example.ui.theme.DesignStyle
import com.example.widget.NewsThingWidgetProvider
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

data class NotificationPreferences(
    val naturalDisasters: Boolean = true,
    val humanitarianCrisis: Boolean = true,
    val healthPandemic: Boolean = true,
    val scienceClimate: Boolean = false,
    val economyEnergy: Boolean = false
)

enum class ReaderTextScale(val label: String, val shortCode: String, val multiplier: Float) {
    COMPACT("Compact", "A-", 0.90f),
    STANDARD("Standard", "Aa", 1.0f),
    LARGE("Large", "A+", 1.18f)
}

enum class AppScreen {
    FEED,
    DETAIL,
    SAVED,
    SETTINGS
}

class NewsViewModel(
    private val repository: NewsRepository,
    private val context: android.content.Context? = null
) : ViewModel() {

    companion object {
        const val CURRENT_TUTORIAL_VERSION = 2
        const val TOTAL_TUTORIAL_STEPS = 10
        const val RETURNING_USER_START_STEP = 6
    }

    private val prefs = context?.getSharedPreferences("nothing_news_prefs", android.content.Context.MODE_PRIVATE)

    val categories = listOf(
        "ALL WIRES",
        "SPORTS",
        "TECH",
        "CARS",
        "AI",
        "ECONOMY",
        "ENTERTAINMENT",
        "HEALTH",
        "CLIMATE",
        "PALESTINE & GAZA",
        "GLOBAL"
    )

    private val _currentScreen = MutableStateFlow(AppScreen.FEED)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _activeFeedTab = MutableStateFlow(
        try {
            val saved = prefs?.getString("active_feed_tab", FeedTab.MY_FEED.name)
            if (saved != null) FeedTab.valueOf(saved) else FeedTab.MY_FEED
        } catch (_: Exception) {
            FeedTab.MY_FEED
        }
    )
    val activeFeedTab: StateFlow<FeedTab> = _activeFeedTab.asStateFlow()

    private val _selectedCategory = MutableStateFlow("ALL WIRES")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedOutlet = MutableStateFlow<String?>(null)
    val selectedOutlet: StateFlow<String?> = _selectedOutlet.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val _activeArticle = MutableStateFlow<NewsArticle?>(null)
    val activeArticle: StateFlow<NewsArticle?> = _activeArticle.asStateFlow()

    // Old setting preserved: Nothing OS vs Material You
    private val _designStyle = MutableStateFlow(
        try {
            val savedStyle = prefs?.getString("design_style", DesignStyle.NOTHING_OS.name)
            if (savedStyle != null) DesignStyle.valueOf(savedStyle) else DesignStyle.NOTHING_OS
        } catch (_: Exception) {
            DesignStyle.NOTHING_OS
        }
    )
    val designStyle: StateFlow<DesignStyle> = _designStyle.asStateFlow()

    // Old setting preserved: Dark vs Light Theme
    private val _isDarkMode = MutableStateFlow(prefs?.getBoolean("dark_mode", true) ?: true)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    // Old setting preserved: Notification Alert Toggles
    private val _notificationPreferences = MutableStateFlow(
        NotificationPreferences(
            naturalDisasters = prefs?.getBoolean("notif_natural_disasters", true) ?: true,
            humanitarianCrisis = prefs?.getBoolean("notif_humanitarian_crisis", true) ?: true,
            healthPandemic = prefs?.getBoolean("notif_health_pandemic", true) ?: true,
            scienceClimate = prefs?.getBoolean("notif_science_climate", false) ?: false,
            economyEnergy = prefs?.getBoolean("notif_economy_energy", false) ?: false
        )
    )
    val notificationPreferences: StateFlow<NotificationPreferences> = _notificationPreferences.asStateFlow()

    // Old setting preserved: Pinned Broadcasters
    private val _favoriteBroadcasters = MutableStateFlow<Set<String>>(
        prefs?.getStringSet("favorite_broadcasters", setOf("cnn_int", "bbc_news", "sky_news", "al_jazeera_en", "dw", "reuters"))
            ?: setOf("cnn_int", "bbc_news", "sky_news", "al_jazeera_en", "dw", "reuters")
    )
    val favoriteBroadcasters: StateFlow<Set<String>> = _favoriteBroadcasters.asStateFlow()

    // New v2.2 Setting: User Feed Profile (Country, Parties / Spectrum / Non-Partisan, All-Sides, Topics)
    private val _userFeedProfile = MutableStateFlow(loadUserFeedProfile())
    val userFeedProfile: StateFlow<UserFeedProfile> = _userFeedProfile.asStateFlow()

    // New v2.2 Setting: Background WorkManager + Foreground Live Sync Preferences
    private val _backgroundSyncPreferences = MutableStateFlow(
        BackgroundSyncPreferences(
            workManagerEnabled = prefs?.getBoolean("bg_work_manager_enabled", true) ?: true,
            liveServiceEnabled = prefs?.getBoolean("bg_live_service_enabled", false) ?: false
        )
    )
    val backgroundSyncPreferences: StateFlow<BackgroundSyncPreferences> = _backgroundSyncPreferences.asStateFlow()

    private val _isEasterEggVisible = MutableStateFlow(false)
    val isEasterEggVisible: StateFlow<Boolean> = _isEasterEggVisible.asStateFlow()

    private val _isMarinOriginEasterEggVisible = MutableStateFlow(false)
    val isMarinOriginEasterEggVisible: StateFlow<Boolean> = _isMarinOriginEasterEggVisible.asStateFlow()

    private val _appLanguagePreference = MutableStateFlow(
        AppLanguageManager.loadSavedPreference(context)
    )
    val appLanguagePreference: StateFlow<AppLanguageOption> = _appLanguagePreference.asStateFlow()

    private val _resolvedLanguage = MutableStateFlow(
        AppLanguageManager.resolveEffective(_appLanguagePreference.value)
    )
    val resolvedLanguage: StateFlow<AppLanguageOption> = _resolvedLanguage.asStateFlow()

    // Versioned onboarding check: re-opens automatically for old users who haven't completed v2
    // without wiping any of their saved theme, broadcasters, alerts, or Room articles.
    private val _isUpgradingOldUser = MutableStateFlow(
        (prefs?.getBoolean("has_completed_tutorial", false) == true) &&
            ((prefs.getInt("tutorial_version_completed", 0)) < CURRENT_TUTORIAL_VERSION)
    )
    val isUpgradingOldUser: StateFlow<Boolean> = _isUpgradingOldUser.asStateFlow()

    private val _showTutorial = MutableStateFlow(
        (prefs?.getInt("tutorial_version_completed", 0) ?: 0) < CURRENT_TUTORIAL_VERSION
    )
    val showTutorial: StateFlow<Boolean> = _showTutorial.asStateFlow()

    private val _tutorialStep = MutableStateFlow(
        if (_isUpgradingOldUser.value) RETURNING_USER_START_STEP else 0
    )
    val tutorialStep: StateFlow<Int> = _tutorialStep.asStateFlow()

    private val _hourlyCountdownSeconds = MutableStateFlow(3600)
    val hourlyCountdownSeconds: StateFlow<Int> = _hourlyCountdownSeconds.asStateFlow()

    val lastSyncTimeString: StateFlow<String> = repository.lastSyncTimeString.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AppStrings.of(_resolvedLanguage.value).repoJustNow
    )

    // Persisted Reader Typography Scale
    private val _readerTextScale = MutableStateFlow(
        try {
            val savedScale = prefs?.getString("reader_text_scale", ReaderTextScale.STANDARD.name)
            if (savedScale != null) ReaderTextScale.valueOf(savedScale) else ReaderTextScale.STANDARD
        } catch (_: Exception) {
            ReaderTextScale.STANDARD
        }
    )
    val readerTextScale: StateFlow<ReaderTextScale> = _readerTextScale.asStateFlow()

    // Persisted App-Wide Accessibility Text Scale (1.0f .. 1.5f)
    private val _appFontScale = MutableStateFlow(
        (prefs?.getFloat("app_font_scale", 1.0f) ?: 1.0f).coerceIn(1.0f, 1.5f)
    )
    val appFontScale: StateFlow<Float> = _appFontScale.asStateFlow()

    // Persisted Tactile Haptic Feedback Preference (Shapes, Pulsing Dots, UI Controls)
    private val _hapticFeedbackEnabled = MutableStateFlow(
        prefs?.getBoolean("haptic_feedback_enabled", true) ?: true
    )
    val hapticFeedbackEnabled: StateFlow<Boolean> = _hapticFeedbackEnabled.asStateFlow()

    private val _savedSearchQuery = MutableStateFlow("")
    val savedSearchQuery: StateFlow<String> = _savedSearchQuery.asStateFlow()

    private var pendingNotificationArticleId: String? = null
    private var progressUpdateJob: Job? = null
    private var articleUpdateJob: Job? = null
    private var dailyBriefingJob: Job? = null
    private var storyAiJob: Job? = null
    private var storyQaJob: Job? = null

    private val recordedReadArticleIds = mutableSetOf<String>()
    private val recordedListenedArticleIds = mutableSetOf<String>()

    // --- Custom RSS Feeds & Source Muting ---
    private val _customFeeds = MutableStateFlow(FeedSourcePreferences.loadCustomFeeds(prefs))
    val customFeeds: StateFlow<List<CustomRssFeed>> = _customFeeds.asStateFlow()

    private val _mutedSources = MutableStateFlow(FeedSourcePreferences.loadMutedSources(prefs))
    val mutedSources: StateFlow<Set<String>> = _mutedSources.asStateFlow()

    private val _showManageSourcesDialog = MutableStateFlow(false)
    val showManageSourcesDialog: StateFlow<Boolean> = _showManageSourcesDialog.asStateFlow()

    private val _isTestingCustomFeed = MutableStateFlow(false)
    val isTestingCustomFeed: StateFlow<Boolean> = _isTestingCustomFeed.asStateFlow()

    private val _customFeedStatus = MutableStateFlow<String?>(null)
    val customFeedStatus: StateFlow<String?> = _customFeedStatus.asStateFlow()

    // --- Optional Cloud Gemini AI Toggle & Daily Briefing / Story AI ---
    private val geminiAssistant = GeminiNewsAssistant()

    private val _isCloudAiEnabled = MutableStateFlow(FeedSourcePreferences.isCloudAiEnabled(prefs))
    val isCloudAiEnabled: StateFlow<Boolean> = _isCloudAiEnabled.asStateFlow()

    private val _showDailyBriefing = MutableStateFlow(false)
    val showDailyBriefing: StateFlow<Boolean> = _showDailyBriefing.asStateFlow()

    private val _dailyBriefingResult = MutableStateFlow<DailyBriefingResult?>(null)
    val dailyBriefingResult: StateFlow<DailyBriefingResult?> = _dailyBriefingResult.asStateFlow()

    private val _dailyBriefingStreamState = MutableStateFlow<AssistantUiState>(AssistantUiState.Idle)
    val dailyBriefingStreamState: StateFlow<AssistantUiState> = _dailyBriefingStreamState.asStateFlow()

    private val _showStoryAiSheet = MutableStateFlow(false)
    val showStoryAiSheet: StateFlow<Boolean> = _showStoryAiSheet.asStateFlow()

    private val _storyAiArticle = MutableStateFlow<NewsArticle?>(null)
    val storyAiArticle: StateFlow<NewsArticle?> = _storyAiArticle.asStateFlow()

    private val _storySummaryState = MutableStateFlow<AssistantUiState>(AssistantUiState.Idle)
    val storySummaryState: StateFlow<AssistantUiState> = _storySummaryState.asStateFlow()

    private val _storyQaMessages = MutableStateFlow<List<StoryQaMessage>>(emptyList())
    val storyQaMessages: StateFlow<List<StoryQaMessage>> = _storyQaMessages.asStateFlow()

    private val _storyQaStreamState = MutableStateFlow<AssistantUiState>(AssistantUiState.Idle)
    val storyQaStreamState: StateFlow<AssistantUiState> = _storyQaStreamState.asStateFlow()

    // --- Hands-Free Listen Mode (Android TTS) ---
    private val _ttsSpeechRate = MutableStateFlow(FeedSourcePreferences.loadTtsSpeechRate(prefs))
    val ttsSpeechRate: StateFlow<Float> = _ttsSpeechRate.asStateFlow()

    private val ttsPlayer = NewsTtsPlayer(
        context = context,
        coroutineScope = viewModelScope,
        initialRate = _ttsSpeechRate.value,
        onArticleStartedOrHeard = { article -> recordArticleListened(article) }
    )
    val ttsState: StateFlow<TtsPlaybackState> = ttsPlayer.state

    // --- Saved Library Folders, Quote Highlights & Reading Stats ---
    private val _selectedSavedFolder = MutableStateFlow<String?>(null)
    val selectedSavedFolder: StateFlow<String?> = _selectedSavedFolder.asStateFlow()

    val allHighlights: StateFlow<List<ArticleHighlightEntity>> = repository.allHighlights.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val readingActivity: StateFlow<List<ReadingActivityEntity>> = repository.readingActivity.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // --- Marin Moods & Secret #2 Cosplay Trivia ---
    private val _marinMood = MutableStateFlow(
        MarinMood.entries.find { it.code == prefs?.getString("marin_mood_code", null) }
            ?: MarinMood.BRIEFING_ANCHOR
    )
    val marinMood: StateFlow<MarinMood> = _marinMood.asStateFlow()

    private val _showMarinCosplayTrivia = MutableStateFlow(false)
    val showMarinCosplayTrivia: StateFlow<Boolean> = _showMarinCosplayTrivia.asStateFlow()

    private val _isUpdatingArticle = MutableStateFlow(false)
    val isUpdatingArticle: StateFlow<Boolean> = _isUpdatingArticle.asStateFlow()

    private val _articleUpdateStatus = MutableStateFlow<String?>(null)
    val articleUpdateStatus: StateFlow<String?> = _articleUpdateStatus.asStateFlow()
    private var versionTapCount = 0
    private var lastTapTimestamp = 0L
    private var appNameTapCount = 0
    private var lastAppNameTapTimestamp = 0L

    init {
        repository.setLanguage(_resolvedLanguage.value)
        repository.applyMutedSources(_mutedSources.value)
        ttsPlayer.setLanguage(_resolvedLanguage.value)
        context?.let { ctx ->
            NewsNotificationHelper.ensureNotificationChannels(ctx)
            if (_backgroundSyncPreferences.value.workManagerEnabled) {
                BackgroundSyncManager.schedulePeriodicSync(ctx)
            }
            if (_backgroundSyncPreferences.value.liveServiceEnabled) {
                BackgroundSyncManager.startLiveSyncService(ctx)
            }
        }

        // Start hourly automatic sync loop with real news outlets
        viewModelScope.launch {
            val initialArticles = repository.refresh(_customFeeds.value, _mutedSources.value)
            NewsThingWidgetProvider.saveTopStorySnapshot(context, initialArticles.firstOrNull())
            pendingNotificationArticleId?.let { pendingId ->
                val resolved = initialArticles.find { it.id == pendingId }
                if (resolved != null) {
                    val saved = savedArticleIds.value.contains(resolved.id)
                    _activeArticle.value = resolved.copy(isSaved = saved)
                    _currentScreen.value = AppScreen.DETAIL
                    pendingNotificationArticleId = null
                }
            }
            context?.let { ctx ->
                if (NewsNotificationHelper.hasNotificationPermission(ctx)) {
                    NewsNotificationHelper.dispatchAlertsForArticles(
                        ctx,
                        initialArticles,
                        _notificationPreferences.value
                    )
                }
            }

            while (true) {
                kotlinx.coroutines.delay(1000)
                val currentSec = _hourlyCountdownSeconds.value
                if (currentSec <= 1) {
                    _hourlyCountdownSeconds.value = 3600
                    val updated = repository.refresh(_customFeeds.value, _mutedSources.value)
                    NewsThingWidgetProvider.saveTopStorySnapshot(context, updated.firstOrNull())
                    context?.let { ctx ->
                        NewsNotificationHelper.dispatchAlertsForArticles(
                            ctx,
                            updated,
                            _notificationPreferences.value
                        )
                    }
                } else {
                    _hourlyCountdownSeconds.value = currentSec - 1
                }
            }
        }
    }

    val isRefreshing: StateFlow<Boolean> = repository.isRefreshing.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )

    val savedArticles: StateFlow<List<NewsArticle>> = repository.savedArticles.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val availableFolders: StateFlow<List<String>> = savedArticles
        .map { articles ->
            val dynamic = articles.map { it.folderName.trim().ifBlank { "General" } }.distinct()
            (listOf("General") + dynamic.filter { it != "General" }).distinct()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = listOf("General")
        )

    val filteredSavedArticles: StateFlow<List<NewsArticle>> = combine(
        savedArticles,
        _savedSearchQuery,
        _selectedSavedFolder
    ) { saved, query, selectedFolder ->
        val folderFiltered = if (selectedFolder.isNullOrBlank()) {
            saved
        } else {
            saved.filter { it.folderName.equals(selectedFolder, ignoreCase = true) }
        }
        if (query.isBlank()) {
            folderFiltered
        } else {
            val q = query.trim()
            folderFiltered.filter { article ->
                article.title.contains(q, ignoreCase = true) ||
                    article.summary.contains(q, ignoreCase = true) ||
                    article.source.contains(q, ignoreCase = true) ||
                    article.category.contains(q, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val savedArticleIds: StateFlow<List<String>> = repository.savedArticleIds.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val personalizationState = combine(
        _activeFeedTab,
        _userFeedProfile,
        _favoriteBroadcasters
    ) { tab, profile, favs ->
        Triple(tab, profile, favs)
    }

    private val filterCriteriaState = combine(
        _selectedCategory,
        _selectedOutlet,
        _searchQuery,
        savedArticleIds
    ) { category, outlet, query, savedIds ->
        FeedFilterCriteria(category, outlet, query, savedIds.toSet())
    }

    val filteredFeedArticles: StateFlow<List<NewsArticle>> = combine(
        repository.liveArticles,
        personalizationState,
        filterCriteriaState
    ) { articles, (tab, profile, favs), filters ->
        val withSavedState = articles.map { it.copy(isSaved = filters.savedIds.contains(it.id)) }

        val curatedPool = when (tab) {
            FeedTab.MY_FEED -> NewsPersonalizationEngine.curateMyFeed(
                articles = withSavedState,
                profile = profile,
                favoriteBroadcasters = favs
            )
            FeedTab.WORLD -> withSavedState.map { it.copy(matchBadges = emptyList()) }
        }

        curatedPool.filter { article ->
            val matchesCategory = matchesFeedCategory(article, filters.category)

            val matchesOutlet = if (filters.outlet == null) {
                true
            } else {
                article.outletCode?.equals(filters.outlet, ignoreCase = true) == true ||
                    article.source.contains(filters.outlet, ignoreCase = true)
            }

            val matchesQuery = if (filters.query.isBlank()) {
                true
            } else {
                article.title.contains(filters.query, ignoreCase = true) ||
                    article.summary.contains(filters.query, ignoreCase = true) ||
                    article.source.contains(filters.query, ignoreCase = true)
            }

            matchesCategory && matchesOutlet && matchesQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private fun loadUserFeedProfile(): UserFeedProfile {
        val countryCode = prefs?.getString("profile_country_code", "US") ?: "US"
        val alignmentMode = try {
            val savedMode = prefs?.getString("profile_alignment_mode", AlignmentMode.NON_PARTISAN.name)
            if (savedMode != null) AlignmentMode.valueOf(savedMode) else AlignmentMode.NON_PARTISAN
        } catch (_: Exception) {
            AlignmentMode.NON_PARTISAN
        }
        val selectedParties = prefs?.getStringSet("profile_selected_parties", emptySet())?.toSet() ?: emptySet()
        val selectedSpectrum = prefs?.getString("profile_selected_spectrum", "Center") ?: "Center"
        val allSidesEnabled = prefs?.getBoolean("profile_all_sides", true) ?: true
        val defaultTopics = UserFeedProfile().selectedTopics
        val selectedTopics = prefs?.getStringSet(
            "profile_selected_topics",
            defaultTopics
        )?.toSet() ?: defaultTopics

        return UserFeedProfile(
            countryCode = countryCode,
            alignmentMode = alignmentMode,
            selectedParties = selectedParties,
            selectedSpectrum = selectedSpectrum,
            allSidesEnabled = allSidesEnabled,
            selectedTopics = selectedTopics
        )
    }

    private fun saveUserFeedProfile(profile: UserFeedProfile) {
        _userFeedProfile.value = profile
        prefs?.edit()?.apply {
            putString("profile_country_code", profile.countryCode)
            putString("profile_alignment_mode", profile.alignmentMode.name)
            putStringSet("profile_selected_parties", profile.selectedParties)
            putString("profile_selected_spectrum", profile.selectedSpectrum)
            putBoolean("profile_all_sides", profile.allSidesEnabled)
            putStringSet("profile_selected_topics", profile.selectedTopics)
            apply()
        }
    }

    fun setAppLanguage(option: AppLanguageOption) {
        AppLanguageManager.savePreference(context, option)
        _appLanguagePreference.value = option
        val resolved = AppLanguageManager.resolveEffective(option)
        _resolvedLanguage.value = resolved
        repository.setLanguage(resolved)
        ttsPlayer.setLanguage(resolved)
        context?.let { ctx ->
            NewsNotificationHelper.ensureNotificationChannels(ctx)
        }
        NewsThingWidgetProvider.updateAllWidgets(context)
        viewModelScope.launch {
            repository.translateLiveArticlesForCurrentLanguage()
            val viewing = _activeArticle.value
            if (viewing != null) {
                val updatedViewing = repository.findArticleById(viewing.id)
                    ?: repository.findSavedArticleById(viewing.id)
                if (updatedViewing != null) {
                    val saved = savedArticleIds.value.contains(updatedViewing.id) || viewing.isSaved
                    _activeArticle.value = updatedViewing.copy(
                        isSaved = saved,
                        readingProgress = maxOf(viewing.readingProgress, updatedViewing.readingProgress),
                        folderName = updatedViewing.folderName
                    )
                }
            }
            val topStory = filteredFeedArticles.value.firstOrNull() ?: repository.findArticleById(viewing?.id ?: "")
            NewsThingWidgetProvider.saveTopStorySnapshot(context, topStory)
        }
    }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun setActiveFeedTab(tab: FeedTab) {
        _activeFeedTab.value = tab
        prefs?.edit()?.putString("active_feed_tab", tab.name)?.apply()
    }

    fun setCountry(countryCode: String) {
        val current = _userFeedProfile.value
        val newCountry = PersonalizationCatalog.findCountry(countryCode)
        val retainedParties = current.selectedParties.intersect(newCountry.parties.toSet())
        saveUserFeedProfile(
            current.copy(
                countryCode = newCountry.code,
                selectedParties = retainedParties
            )
        )
    }

    fun setAlignmentMode(mode: AlignmentMode) {
        saveUserFeedProfile(_userFeedProfile.value.copy(alignmentMode = mode))
    }

    fun toggleParty(party: String) {
        val current = _userFeedProfile.value
        val updatedParties = current.selectedParties.toMutableSet().apply {
            if (contains(party)) remove(party) else add(party)
        }
        saveUserFeedProfile(
            current.copy(
                alignmentMode = AlignmentMode.PARTIES,
                selectedParties = updatedParties
            )
        )
    }

    fun setSpectrum(spectrum: String) {
        saveUserFeedProfile(
            _userFeedProfile.value.copy(
                alignmentMode = AlignmentMode.SPECTRUM,
                selectedSpectrum = spectrum
            )
        )
    }

    fun toggleAllSides() {
        val current = _userFeedProfile.value
        saveUserFeedProfile(current.copy(allSidesEnabled = !current.allSidesEnabled))
    }

    fun toggleTopic(topicId: String) {
        val current = _userFeedProfile.value
        val updated = current.selectedTopics.toMutableSet().apply {
            if (contains(topicId)) remove(topicId) else add(topicId)
        }
        saveUserFeedProfile(current.copy(selectedTopics = updated))
    }

    fun selectAllTopics() {
        val allIds = PersonalizationCatalog.topicOptions.map { it.id }.toSet()
        saveUserFeedProfile(_userFeedProfile.value.copy(selectedTopics = allIds))
    }

    fun clearAllTopics() {
        saveUserFeedProfile(_userFeedProfile.value.copy(selectedTopics = emptySet()))
    }

    private fun matchesFeedCategory(article: NewsArticle, category: String): Boolean {
        return when (category.uppercase()) {
            "ALL WIRES" -> true
            "TECH", "TECH & SCIENCE" -> article.category.equals("TECH", ignoreCase = true) ||
                article.category.equals("TECH & SCIENCE", ignoreCase = true) ||
                article.topicTags.contains("TECH_SCIENCE")
            "AI" -> article.category.equals("AI", ignoreCase = true) ||
                article.topicTags.contains("AI_ROBOTICS")
            "CARS" -> article.category.equals("CARS", ignoreCase = true) ||
                article.topicTags.contains("CARS_MOBILITY")
            "SPORTS" -> article.category.equals("SPORTS", ignoreCase = true) ||
                article.topicTags.contains("SPORTS")
            "ENTERTAINMENT" -> article.category.equals("ENTERTAINMENT", ignoreCase = true) ||
                article.topicTags.contains("GAMING_MEDIA") ||
                article.topicTags.contains("CULTURE_SPACE")
            "HEALTH" -> article.category.equals("HEALTH", ignoreCase = true) ||
                article.topicTags.contains("HEALTH_MEDICINE")
            "CLIMATE" -> article.category.equals("CLIMATE", ignoreCase = true) ||
                article.topicTags.contains("CLIMATE_DISASTERS")
            "ECONOMY" -> article.category.equals("ECONOMY", ignoreCase = true) ||
                article.topicTags.contains("ECONOMY_FINANCE")
            "PALESTINE & GAZA" -> article.category.equals("PALESTINE & GAZA", ignoreCase = true) ||
                article.topicTags.contains("HUMANITARIAN")
            "GLOBAL" -> article.category.equals("GLOBAL", ignoreCase = true) ||
                article.topicTags.contains("WORLD_POLITICS") ||
                article.topicTags.contains("NATIONAL_POLICY")
            else -> article.category.equals(category, ignoreCase = true)
        }
    }

    fun toggleWorkManagerSync() {
        val current = _backgroundSyncPreferences.value
        val next = current.copy(workManagerEnabled = !current.workManagerEnabled)
        _backgroundSyncPreferences.value = next
        prefs?.edit()?.putBoolean("bg_work_manager_enabled", next.workManagerEnabled)?.apply()
        context?.let { ctx ->
            if (next.workManagerEnabled) {
                BackgroundSyncManager.schedulePeriodicSync(ctx)
            } else {
                BackgroundSyncManager.cancelPeriodicSync(ctx)
            }
        }
    }

    fun toggleLiveSyncService() {
        val current = _backgroundSyncPreferences.value
        val next = current.copy(liveServiceEnabled = !current.liveServiceEnabled)
        _backgroundSyncPreferences.value = next
        prefs?.edit()?.putBoolean("bg_live_service_enabled", next.liveServiceEnabled)?.apply()
        context?.let { ctx ->
            if (next.liveServiceEnabled) {
                BackgroundSyncManager.startLiveSyncService(ctx)
            } else {
                BackgroundSyncManager.stopLiveSyncService(ctx)
            }
        }
    }

    fun toggleFavoriteBroadcaster(id: String) {
        val current = _favoriteBroadcasters.value.toMutableSet()
        if (current.contains(id)) {
            current.remove(id)
        } else {
            current.add(id)
        }
        _favoriteBroadcasters.value = current
        prefs?.edit()?.putStringSet("favorite_broadcasters", current)?.apply()
    }

    fun openArticle(article: NewsArticle) {
        _activeArticle.value = article
        _currentScreen.value = AppScreen.DETAIL
        _articleUpdateStatus.value = article.lastUpdatedString
        recordArticleRead(article.id, article.readTimeMinutes.coerceIn(1, 5))
        if (!article.isFullArticleLoaded && !article.sourceUrl.isNullOrBlank()) {
            refreshActiveArticle(force = false)
        }
    }

    fun refreshActiveArticle(force: Boolean = true) {
        val target = _activeArticle.value ?: return
        refreshArticle(target, force)
    }

    fun refreshArticle(target: NewsArticle, force: Boolean = true) {
        articleUpdateJob?.cancel()
        val strings = AppStrings.of(_resolvedLanguage.value)
        articleUpdateJob = viewModelScope.launch {
            _isUpdatingArticle.value = true
            _articleUpdateStatus.value = if (force) strings.updatingStory else strings.loadingFullStory
            try {
                val refreshed = repository.refreshSingleStory(target)
                val current = _activeArticle.value
                if (current == null || current.id == refreshed.id) {
                    val isSaved = savedArticleIds.value.contains(refreshed.id) || refreshed.isSaved
                    val keptProgress = maxOf(current?.readingProgress ?: target.readingProgress, refreshed.readingProgress)
                    _activeArticle.value = refreshed.copy(
                        isSaved = isSaved,
                        readingProgress = keptProgress,
                        folderName = current?.folderName ?: refreshed.folderName
                    )
                    _articleUpdateStatus.value = refreshed.lastUpdatedString ?: strings.fullStoryReady
                }
            } finally {
                _isUpdatingArticle.value = false
            }
        }
    }

    fun handleNotificationIntent(intent: android.content.Intent?) {
        if (intent == null) return
        if (intent.getBooleanExtra(NewsThingWidgetProvider.EXTRA_OPEN_BRIEFING, false)) {
            _showTutorial.value = false
            openDailyBriefing()
            return
        }
        if (intent.getBooleanExtra(NewsThingWidgetProvider.EXTRA_START_LISTEN, false)) {
            _showTutorial.value = false
            val pool = filteredFeedArticles.value.ifEmpty { NewsRepository.getBaselineArticles() }
            playFeedQueue(pool, 0)
            return
        }
        val articleId = intent.getStringExtra(NewsNotificationHelper.EXTRA_ARTICLE_ID)
            ?.takeIf { it.isNotBlank() } ?: return
        val fallbackArticle = NewsNotificationHelper.extractArticleFromIntent(intent)
        openArticleById(articleId, fallbackArticle)
    }

    fun openArticleById(articleId: String, fallbackArticle: NewsArticle? = null) {
        val isSaved = savedArticleIds.value.contains(articleId)
        val liveMatch = repository.findArticleById(articleId)
            ?: savedArticles.value.find { it.id == articleId }

        _showTutorial.value = false
        _isMarinOriginEasterEggVisible.value = false
        _isEasterEggVisible.value = false

        if (liveMatch != null) {
            pendingNotificationArticleId = null
            openArticle(liveMatch.copy(isSaved = isSaved))
            return
        }

        if (fallbackArticle != null) {
            openArticle(fallbackArticle.copy(isSaved = isSaved))
        }
        pendingNotificationArticleId = articleId

        viewModelScope.launch {
            val savedMatch = repository.findSavedArticleById(articleId)
            if (savedMatch != null && pendingNotificationArticleId == articleId) {
                pendingNotificationArticleId = null
                openArticle(savedMatch)
            }
        }
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun setSelectedOutlet(outlet: String?) {
        _selectedOutlet.value = outlet
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun resetFeedFilters() {
        _selectedCategory.value = "ALL WIRES"
        _selectedOutlet.value = null
        _searchQuery.value = ""
        _isSearching.value = false
    }

    fun setSavedSearchQuery(query: String) {
        _savedSearchQuery.value = query
    }

    fun cycleReaderTextScale() {
        val values = ReaderTextScale.entries
        val next = values[(values.indexOf(_readerTextScale.value) + 1) % values.size]
        _readerTextScale.value = next
        prefs?.edit()?.putString("reader_text_scale", next.name)?.apply()
    }

    fun setAppFontScale(scale: Float) {
        val clamped = ((scale.coerceIn(1.0f, 1.5f) * 100f).toInt() / 100f).coerceIn(1.0f, 1.5f)
        _appFontScale.value = clamped
        prefs?.edit()?.putFloat("app_font_scale", clamped)?.apply()
    }

    fun resetAppFontScale() {
        setAppFontScale(1.0f)
    }

    fun toggleHapticFeedback() {
        setHapticFeedbackEnabled(!_hapticFeedbackEnabled.value)
    }

    fun setHapticFeedbackEnabled(enabled: Boolean) {
        _hapticFeedbackEnabled.value = enabled
        prefs?.edit()?.putBoolean("haptic_feedback_enabled", enabled)?.apply()
    }

    fun toggleSearch() {
        _isSearching.value = !_isSearching.value
        if (!_isSearching.value) {
            _searchQuery.value = ""
        }
    }

    fun setDesignStyle(style: DesignStyle) {
        _designStyle.value = style
        prefs?.edit()?.putString("design_style", style.name)?.apply()
        NewsThingWidgetProvider.updateAllWidgets(context)
    }

    fun toggleNotification(type: String) {
        val current = _notificationPreferences.value
        val updated = when (type) {
            "natural_disasters" -> current.copy(naturalDisasters = !current.naturalDisasters)
            "humanitarian_crisis" -> current.copy(humanitarianCrisis = !current.humanitarianCrisis)
            "health_pandemic" -> current.copy(healthPandemic = !current.healthPandemic)
            "science_climate" -> current.copy(scienceClimate = !current.scienceClimate)
            "economy_energy" -> current.copy(economyEnergy = !current.economyEnergy)
            else -> current
        }
        _notificationPreferences.value = updated
        prefs?.edit()?.apply {
            putBoolean("notif_natural_disasters", updated.naturalDisasters)
            putBoolean("notif_humanitarian_crisis", updated.humanitarianCrisis)
            putBoolean("notif_health_pandemic", updated.healthPandemic)
            putBoolean("notif_science_climate", updated.scienceClimate)
            putBoolean("notif_economy_energy", updated.economyEnergy)
            apply()
        }
    }

    fun toggleDarkMode() {
        val next = !_isDarkMode.value
        _isDarkMode.value = next
        prefs?.edit()?.putBoolean("dark_mode", next)?.apply()
        NewsThingWidgetProvider.updateAllWidgets(context)
    }

    fun refreshFeed(notifyIfAllowed: Boolean = true) {
        viewModelScope.launch {
            val articles = repository.refresh(_customFeeds.value, _mutedSources.value)
            NewsThingWidgetProvider.saveTopStorySnapshot(context, articles.firstOrNull())
            if (notifyIfAllowed) {
                context?.let { ctx ->
                    NewsNotificationHelper.dispatchAlertsForArticles(
                        ctx,
                        articles,
                        _notificationPreferences.value
                    )
                }
            }
        }
    }

    fun onNotificationPermissionGranted() {
        context?.let { ctx ->
            NewsNotificationHelper.sendLiveActivationNotification(ctx)
        }
    }

    fun sendTestNotification() {
        context?.let { ctx ->
            val currentArticles = filteredFeedArticles.value
            if (currentArticles.isNotEmpty()) {
                NewsNotificationHelper.dispatchAlertsForArticles(
                    ctx,
                    currentArticles,
                    _notificationPreferences.value,
                    forceAlertIfEmpty = true
                )
            } else {
                NewsNotificationHelper.sendLiveActivationNotification(ctx)
            }
        }
    }

    fun toggleSaveCurrentArticle(article: NewsArticle) {
        viewModelScope.launch {
            val isCurrentlySaved = savedArticleIds.value.contains(article.id)
            repository.toggleSaveArticle(article, isCurrentlySaved)
            if (_activeArticle.value?.id == article.id) {
                _activeArticle.value = _activeArticle.value?.copy(isSaved = !isCurrentlySaved)
            }
        }
    }

    fun updateReadingProgress(articleId: String, progress: Float) {
        val clamped = progress.coerceIn(0f, 1f)
        val currentActive = _activeArticle.value
        val nextProgress = if (currentActive?.id == articleId) {
            maxOf(currentActive.readingProgress, clamped)
        } else {
            clamped
        }
        if (currentActive?.id == articleId && nextProgress > currentActive.readingProgress) {
            _activeArticle.value = currentActive.copy(readingProgress = nextProgress)
        }
        progressUpdateJob?.cancel()
        progressUpdateJob = viewModelScope.launch {
            kotlinx.coroutines.delay(350L)
            repository.updateReadingProgress(articleId, nextProgress)
        }
    }

    fun deleteSavedArticle(id: String) {
        viewModelScope.launch {
            repository.deleteSaved(id)
            if (_activeArticle.value?.id == id) {
                _activeArticle.value = _activeArticle.value?.copy(isSaved = false)
            }
        }
    }

    fun clearAllSavedArticles() {
        viewModelScope.launch {
            repository.clearAllSaved()
            _savedSearchQuery.value = ""
            _activeArticle.value = _activeArticle.value?.copy(isSaved = false)
        }
    }

    fun triggerEasterEgg() {
        _isEasterEggVisible.value = true
    }

    fun dismissEasterEgg() {
        _isEasterEggVisible.value = false
    }

    fun onVersionTapped() {
        val now = System.currentTimeMillis()
        if (now - lastTapTimestamp < 800) {
            versionTapCount++
        } else {
            versionTapCount = 1
        }
        lastTapTimestamp = now

        if (versionTapCount >= 3) {
            versionTapCount = 0
            triggerEasterEgg()
        }
    }

    fun onAppNameTapped(nowMillis: Long = System.currentTimeMillis()) {
        if (lastAppNameTapTimestamp > 0L && nowMillis - lastAppNameTapTimestamp <= 450L) {
            appNameTapCount++
        } else {
            appNameTapCount = 1
        }
        lastAppNameTapTimestamp = nowMillis

        if (appNameTapCount >= 2) {
            appNameTapCount = 0
            lastAppNameTapTimestamp = 0L
            _isMarinOriginEasterEggVisible.value = true
        }
    }

    fun dismissMarinOriginEasterEgg() {
        _isMarinOriginEasterEggVisible.value = false
    }

    fun openTutorial(startStep: Int = 0) {
        _tutorialStep.value = startStep.coerceIn(0, TOTAL_TUTORIAL_STEPS - 1)
        _showTutorial.value = true
    }

    fun dismissTutorial() {
        _showTutorial.value = false
        _isUpgradingOldUser.value = false
        prefs?.edit()?.apply {
            putBoolean("has_completed_tutorial", true)
            putInt("tutorial_version_completed", CURRENT_TUTORIAL_VERSION)
            apply()
        }
    }

    fun nextTutorialStep() {
        if (_tutorialStep.value < TOTAL_TUTORIAL_STEPS - 1) {
            _tutorialStep.value += 1
        } else {
            dismissTutorial()
        }
    }

    fun prevTutorialStep() {
        if (_tutorialStep.value > 0) {
            _tutorialStep.value -= 1
        }
    }

    fun triggerManualSync() {
        _hourlyCountdownSeconds.value = 3600
        refreshFeed()
    }

    // --- Custom RSS Feeds & Muted Outlets ---
    fun openManageSourcesDialog() {
        _customFeedStatus.value = null
        _showManageSourcesDialog.value = true
    }

    fun dismissManageSourcesDialog() {
        _showManageSourcesDialog.value = false
    }

    fun addCustomFeed(name: String, url: String) {
        val strings = AppStrings.of(_resolvedLanguage.value)
        val cleanUrl = url.trim()
        val cleanName = name.trim().ifBlank { "Custom Wire" }
        if (!cleanUrl.startsWith("http://") && !cleanUrl.startsWith("https://")) {
            _customFeedStatus.value = strings.customRssInvalidError
            return
        }
        viewModelScope.launch {
            _isTestingCustomFeed.value = true
            _customFeedStatus.value = strings.customRssTesting
            val validation = repository.validateFeedUrl(cleanUrl)
            _isTestingCustomFeed.value = false
            validation.onSuccess { count ->
                val newFeed = CustomRssFeed(
                    id = UUID.randomUUID().toString(),
                    name = cleanName,
                    url = cleanUrl
                )
                val updated = _customFeeds.value + newFeed
                _customFeeds.value = updated
                FeedSourcePreferences.saveCustomFeeds(prefs, updated)
                _customFeedStatus.value = strings.customRssAddedFmt.format(count)
                refreshFeed(notifyIfAllowed = false)
            }.onFailure {
                _customFeedStatus.value = strings.customRssInvalidError
            }
        }
    }

    fun removeCustomFeed(id: String) {
        val updated = _customFeeds.value.filterNot { it.id == id }
        _customFeeds.value = updated
        FeedSourcePreferences.saveCustomFeeds(prefs, updated)
        refreshFeed(notifyIfAllowed = false)
    }

    fun toggleMuteSource(sourceKey: String) {
        val current = _mutedSources.value.toMutableSet()
        val existingMatch = current.firstOrNull { it.equals(sourceKey, ignoreCase = true) }
        if (existingMatch != null) {
            current.remove(existingMatch)
        } else {
            current.add(sourceKey)
        }
        _mutedSources.value = current
        FeedSourcePreferences.saveMutedSources(prefs, current)
        repository.applyMutedSources(current)
        NewsThingWidgetProvider.saveTopStorySnapshot(context, filteredFeedArticles.value.firstOrNull())
    }

    // --- Cloud Gemini AI Opt-In & Daily Briefing / Story Q&A ---
    fun setCloudAiEnabled(enabled: Boolean) {
        _isCloudAiEnabled.value = enabled
        FeedSourcePreferences.setCloudAiEnabled(prefs, enabled)
    }

    fun toggleCloudAi() {
        setCloudAiEnabled(!_isCloudAiEnabled.value)
    }

    fun openDailyBriefing() {
        dailyBriefingJob?.cancel()
        val lang = _resolvedLanguage.value
        val pool = filteredFeedArticles.value.ifEmpty { NewsRepository.getBaselineArticles() }
        val localResult = OnDeviceNewsAssistant.buildLocalDailyBriefing(pool, lang)
        _dailyBriefingResult.value = localResult
        _showDailyBriefing.value = true

        if (_isCloudAiEnabled.value) {
            _dailyBriefingStreamState.value = AssistantUiState.Loading
            dailyBriefingJob = viewModelScope.launch {
                geminiAssistant.streamDailyBriefing(pool, lang).collect { state ->
                    _dailyBriefingStreamState.value = state
                }
            }
        } else {
            _dailyBriefingStreamState.value = AssistantUiState.Idle
        }
    }

    fun dismissDailyBriefing() {
        dailyBriefingJob?.cancel()
        _showDailyBriefing.value = false
    }

    fun openStoryAiAssistant(article: NewsArticle) {
        storyAiJob?.cancel()
        storyQaJob?.cancel()
        val previousId = _storyAiArticle.value?.id
        _storyAiArticle.value = article
        if (previousId != article.id) {
            _storyQaMessages.value = emptyList()
        }
        _storyQaStreamState.value = AssistantUiState.Idle
        _showStoryAiSheet.value = true
        generateStorySummaryFor(article)
    }

    fun regenerateStorySummary() {
        val article = _storyAiArticle.value ?: return
        generateStorySummaryFor(article)
    }

    private fun generateStorySummaryFor(article: NewsArticle) {
        storyAiJob?.cancel()
        val lang = _resolvedLanguage.value
        val localSummary = OnDeviceNewsAssistant.summarizeArticle(article, lang)
        if (_isCloudAiEnabled.value) {
            _storySummaryState.value = AssistantUiState.Loading
            storyAiJob = viewModelScope.launch {
                geminiAssistant.streamArticleSummary(article, lang).collect { state ->
                    _storySummaryState.value = state
                }
            }
        } else {
            _storySummaryState.value = AssistantUiState.Success(localSummary, isCloudAi = false)
        }
    }

    fun askStoryQuestion(question: String) {
        val clean = question.trim()
        val article = _storyAiArticle.value ?: return
        if (clean.isBlank()) return

        _storyQaMessages.value = _storyQaMessages.value + StoryQaMessage(
            id = UUID.randomUUID().toString(),
            isUser = true,
            text = clean,
            isCloudAi = false
        )

        val lang = _resolvedLanguage.value
        if (_isCloudAiEnabled.value) {
            storyQaJob?.cancel()
            _storyQaStreamState.value = AssistantUiState.Loading
            storyQaJob = viewModelScope.launch {
                geminiAssistant.streamStoryQuestion(article, clean, lang).collect { state ->
                    when (state) {
                        is AssistantUiState.Success -> {
                            _storyQaMessages.value = _storyQaMessages.value + StoryQaMessage(
                                id = UUID.randomUUID().toString(),
                                isUser = false,
                                text = state.text,
                                isCloudAi = true
                            )
                            _storyQaStreamState.value = AssistantUiState.Idle
                        }
                        else -> _storyQaStreamState.value = state
                    }
                }
            }
        } else {
            val answer = OnDeviceNewsAssistant.answerQuestion(article, clean, lang)
            _storyQaMessages.value = _storyQaMessages.value + StoryQaMessage(
                id = UUID.randomUUID().toString(),
                isUser = false,
                text = answer,
                isCloudAi = false
            )
            _storyQaStreamState.value = AssistantUiState.Idle
        }
    }

    fun dismissStoryAiAssistant() {
        storyAiJob?.cancel()
        storyQaJob?.cancel()
        _showStoryAiSheet.value = false
    }

    // --- Hands-Free Listen Mode (Android Text-to-Speech) ---
    fun playArticle(article: NewsArticle, startParagraphIndex: Int = 0) {
        ttsPlayer.playSingleArticle(article, _resolvedLanguage.value, startParagraphIndex)
    }

    fun playFeedQueue(articles: List<NewsArticle> = filteredFeedArticles.value, startIndex: Int = 0) {
        val pool = if (articles.isEmpty()) filteredFeedArticles.value else articles
        if (pool.isNotEmpty()) {
            ttsPlayer.playQueue(pool, startIndex, _resolvedLanguage.value)
        }
    }

    fun playDailyBriefingAudio(title: String, body: String) {
        ttsPlayer.speakBriefing(title, body, _resolvedLanguage.value)
    }

    fun togglePlayPauseTts() = ttsPlayer.togglePlayPause()

    fun nextTts() = ttsPlayer.next()

    fun previousTts() = ttsPlayer.previous()

    fun stopTts() = ttsPlayer.stop()

    fun setTtsSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.85f, 1.5f)
        _ttsSpeechRate.value = clamped
        FeedSourcePreferences.saveTtsSpeechRate(prefs, clamped)
        ttsPlayer.setSpeechRate(clamped)
    }

    fun cycleTtsSpeechRate() {
        val rates = NewsTtsPlayer.SPEECH_RATES
        val currentIdx = rates.indexOfFirst { kotlin.math.abs(it - _ttsSpeechRate.value) < 0.05f }
        val next = rates[(currentIdx + 1).coerceAtLeast(0) % rates.size]
        setTtsSpeechRate(next)
    }

    // --- Reading Folders, Quote Highlights & Reading Stats ---
    fun setSelectedSavedFolder(folder: String?) {
        _selectedSavedFolder.value = folder
    }

    fun assignArticleFolder(article: NewsArticle, folderName: String) {
        val clean = folderName.trim().ifBlank { "General" }
        viewModelScope.launch {
            repository.updateArticleFolder(article, clean)
            if (_activeArticle.value?.id == article.id) {
                _activeArticle.value = _activeArticle.value?.copy(isSaved = true, folderName = clean)
            }
        }
    }

    fun addHighlight(article: NewsArticle, quoteText: String, note: String = "") {
        viewModelScope.launch {
            repository.addHighlight(article, quoteText, note)
        }
    }

    fun deleteHighlight(id: String) {
        viewModelScope.launch {
            repository.deleteHighlight(id)
        }
    }

    fun recordArticleRead(articleId: String, minutesDelta: Int = 1) {
        if (!recordedReadArticleIds.add(articleId)) return
        viewModelScope.launch {
            repository.recordReadingSession(
                minutesDelta = minutesDelta.coerceIn(1, 10),
                articlesDelta = 1,
                listenedDelta = 0
            )
        }
    }

    private fun recordArticleListened(article: NewsArticle) {
        if (!recordedListenedArticleIds.add(article.id)) return
        viewModelScope.launch {
            repository.recordReadingSession(
                minutesDelta = 1,
                articlesDelta = 0,
                listenedDelta = 1
            )
        }
    }

    // --- Marin Moods & Secret #2 Cosplay Trivia ---
    fun cycleMarinMood() {
        val moods = MarinMood.entries
        val next = moods[(moods.indexOf(_marinMood.value) + 1) % moods.size]
        _marinMood.value = next
        prefs?.edit()?.putString("marin_mood_code", next.code)?.apply()
    }

    fun openMarinCosplayTrivia() {
        _showMarinCosplayTrivia.value = true
    }

    fun dismissMarinCosplayTrivia() {
        _showMarinCosplayTrivia.value = false
    }

    override fun onCleared() {
        ttsPlayer.shutdown()
        super.onCleared()
    }
}

private data class FeedFilterCriteria(
    val category: String,
    val outlet: String?,
    val query: String,
    val savedIds: Set<String>
)

class NewsViewModelFactory(
    private val repository: NewsRepository,
    private val context: android.content.Context? = null
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NewsViewModel::class.java)) {
            return NewsViewModel(repository, context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
