package com.example.localization

import com.example.ui.components.AppReleaseNote

interface AppText {
    // Bottom Navigation & Top Bar
    val navFeed: String
    val navSaved: String
    val navSettings: String
    val navSavedCountFmt: String // e.g. "Saved (%d)"
    val feedHeaderNothing: String
    val feedHeaderMaterial: String
    val updatingWirePrefix: String
    val updatingStories: String
    val liveFullNothingFmt: String // "LIVE %s • FULL IN-APP"
    val liveFullMaterial: String
    val outletsSyncInFmt: String // "OUTLETS SYNC // IN %s"
    val outletsCheckInFmt: String // "Outlets check in %s"
    val syncNowNothing: String
    val syncNowMaterial: String
    val tutorialButtonDesc: String
    val searchFeedsDesc: String
    val savedArchiveDesc: String
    val appSettingsDesc: String
    val searchWiresNothing: String
    val searchWiresMaterial: String
    val clearSearchDesc: String
    val closeDesc: String
    val backDesc: String

    // Broadcaster Directory Bar
    val globalOutletsNothing: String
    val globalOutletsMaterial: String
    val viewAzNothing: String
    val viewAzMaterial: String
    val allChannelsLabel: String
    val allBadgeShort: String
    val azDirNothing: String
    val azDirMaterial: String
    val verifiedChannelsFmt: String // "%d VERIFIED GLOBAL CHANNELS"
    val searchChannelsNothing: String
    val searchChannelsMaterial: String
    val combinedGlobalNothing: String
    val combinedGlobalMaterial: String
    val combinedGlobalDesc: String
    val activeTag: String
    val selectedTag: String

    // Categories, Banners & Empty States
    val categoriesBtnNothingFmt: String // "CATEGORIES (%d)"
    val categoriesBtnMaterialFmt: String // "My Categories (%d)"
    val chooseCategoriesDesc: String
    val myFeedLensNothingFmt: String // "MY FEED // %1$s • %2$s%3$s"
    val myFeedLensMaterialFmt: String // "My Feed • %1$s • %2$s%3$s"
    val myFeedSubFmt: String // "%d active categories • Crown-curated priority ranking"
    val worldWireNothing: String
    val worldWireMaterial: String
    val worldWireDesc: String
    val editNothing: String
    val editMaterial: String
    val palestineTitleNothing: String
    val palestineTitleMaterial: String
    val palestineDesc: String
    val filteredNothingFmt: String // "FILTERED // %s"
    val filteredMaterialFmt: String // "Filtered: %s"
    val outletTagPrefix: String
    val resetNothing: String
    val resetMaterial: String
    val dispatchesCountNothingFmt: String // "3-SOURCE AUDITED // %d DISPATCHES"
    val dispatchesCountMaterialFmt: String // "%d Verified Reports"
    val recheckNothing: String
    val reverifyMaterial: String
    val refreshDesc: String
    val noReportsNothing: String
    val noReportsMaterial: String
    val noReportsHint: String
    val resetAllNothing: String
    val selectDispatchNothing: String
    val selectDispatchMaterial: String

    // Article Card & Detail Reader
    val contestedBadgeNothing: String
    val contestedBadgeMaterial: String
    val fullInApp: String
    val inAppReady: String
    val fullStoryReady: String
    val inAppReader: String
    val updatingStory: String
    val loadingFullStory: String
    val updatedViaSync: String
    val updatedJustNow: String
    val checkedAtFmt: String
    val liveWireCurrentFmt: String
    val updatedAtFmt: String
    val cachedInApp: String
    val fullReportCaptionFmt: String
    val readMinutesNothingFmt: String // "%dM READ"
    val readMinutesShortFmt: String // "%dM"
    val readProgressPrefix: String
    val readingProgressLabel: String
    val savedReadingProgressPrefix: String
    val factPercentFmt: String // "FACT %d%"
    val sourcesCountFmt: String // "%d SOURCES"
    val zeroBiasTag: String
    val wirePhotoNothing: String
    val wirePhotoMaterial: String
    val readingPaneNothing: String
    val verifiedWireMaterial: String
    val readerTextSizeDescFmt: String
    val scaleCompactLabel: String
    val scaleStandardLabel: String
    val scaleLargeLabel: String
    val scaleMediumLabel: String
    val scaleExtraLargeLabel: String
    val shareTitle: String
    val shareFooter: String
    val savedDesc: String
    val saveOfflineDesc: String
    val chronologicalNothing: String
    val chronologicalMaterial: String
    val sourceAuditNothing: String
    val sourceAuditMaterial: String
    val sourceAuditDesc: String
    val verifiedSourceDesc: String
    val verifiedTimeFmt: String // "VERIFIED // %s"
    val discrepancyNothing: String
    val discrepancyMaterial: String
    val varianceNothing: String
    val varianceMaterial: String
    val consensusNothing: String
    val consensusMaterial: String

    // Saved Library
    val savedTitleNothing: String
    val savedTitleMaterial: String
    val savedCountNothingFmt: String // "%d DISPATCHES CACHED LOCALLY"
    val savedCountMaterialFmt: String // "%d articles available offline"
    val clearAllNothing: String
    val clearAllMaterial: String
    val offlineActiveNothing: String
    val offlineActiveMaterial: String
    val offlineActiveDesc: String
    val savedSearchNothing: String
    val savedSearchMaterial: String
    val offlineEmptyNothing: String
    val offlineEmptyMaterial: String
    val offlineEmptyHint: String
    val browseWiresNothing: String
    val browseWiresMaterial: String
    val noSavedMatchNothing: String
    val noSavedMatchMaterial: String
    val clearSearchNothing: String
    val clearSearchMaterial: String
    val clearDialogNothing: String
    val clearDialogMaterial: String
    val clearDialogBodyFmt: String // "This removes all %d saved dispatches..."
    val clearConfirmNothing: String
    val cancelNothing: String
    val cancelMaterial: String
    val removeOfflineDesc: String

    // Pull to Refresh
    val ptrChecking: String
    val ptrPull: String

    // Settings & Language Section
    val settingsTitleNothing: String
    val settingsTitleMaterial: String
    val languageSectionNothing: String
    val languageSectionMaterial: String
    val languageAutoTitleNothing: String
    val languageAutoTitleMaterial: String
    val languageAutoDescFmt: String // "Detected from device: %s"
    val languageManualNote: String
    val designSystemNothing: String
    val designSystemMaterial: String
    val nothingOsTitle: String
    val nothingOsDesc: String
    val materialYouTitle: String
    val materialYouDesc: String
    val activeDesc: String
    val darkThemeNothing: String
    val darkThemeMaterial: String
    val darkNothingDesc: String
    val lightNothingDesc: String
    val darkMaterialDesc: String
    val lightMaterialDesc: String
    val hapticsNothing: String
    val hapticsMaterial: String
    val hapticsNothingOn: String
    val hapticsMaterialOn: String
    val hapticsMuted: String
    val myFeedCardNothing: String
    val myFeedCardMaterial: String
    val wizardNothing: String
    val wizardMaterial: String
    val notifCardNothing: String
    val notifCardMaterial: String
    val notifCardDesc: String
    val notifNaturalTitle: String
    val notifNaturalDesc: String
    val notifHumanitarianTitle: String
    val notifHumanitarianDesc: String
    val notifHealthTitle: String
    val notifHealthDesc: String
    val notifScienceTitle: String
    val notifScienceDesc: String
    val notifEconomyTitle: String
    val notifEconomyDesc: String
    val bgEngineNothing: String
    val bgEngineMaterial: String
    val factProtocolNothing: String
    val factProtocolMaterial: String
    val factProtocolBody: String
    val tutorialCardNothing: String
    val tutorialCardMaterial: String
    val tutorialCardDesc: String
    val replayNothing: String
    val playMaterial: String
    val latestBadgeFmt: String // "LATEST %s"
    val currentBadge: String
    val whatsOldNothing: String
    val whatsOldMaterial: String
    val whatsNewNothing: String
    val whatsNewMaterial: String
    val marinUpdateWatchNothing: String
    val marinUpdateWatchMaterial: String
    val marinUpdateWatchNote: String
    val kernelVersionNothingFmt: String
    val kernelVersionMaterialFmt: String
    val buildLine: String
    val madeByDemonBadge: String
    val madeByDemonFooter: String
    val noBrowserToastFmt: String

    // Personalization & Controls
    val yourCountryNothingFmt: String
    val yourCountryMaterialFmt: String
    val politicalLensNothing: String
    val politicalLensMaterial: String
    val modePartiesNothing: String
    val modePartiesMaterial: String
    val modeSpectrumNothing: String
    val modeSpectrumMaterial: String
    val modeNonPartisanNothing: String
    val modeNonPartisanMaterial: String
    val countryPartiesPromptFmt: String
    val nonPartisanInfo: String
    val allSidesNothing: String
    val allSidesMaterial: String
    val allSidesDesc: String
    val newsCategoriesNothingFmt: String
    val newsCategoriesMaterialFmt: String
    val selectAllNothing: String
    val selectAllMaterial: String
    val clearNothing: String
    val clearMaterial: String
    val chooseGenresNothing: String
    val chooseGenresMaterial: String
    val genresActiveFmt: String
    val genresInfoNote: String
    val pickerTitleNothing: String
    val pickerTitleMaterial: String
    val pickerSubtitleFmt: String
    val applyCategoriesNothing: String
    val doneMaterial: String
    val textSizeNothing: String
    val textSizeMaterial: String
    val textSizeDesc: String
    val scale100: String
    val scale125: String
    val scale150: String
    val scalePreviewNothingFmt: String
    val scalePreviewMaterialFmt: String
    val scalePreviewTitle: String
    val scalePreviewBody: String
    val resetButtonNothing: String
    val resetButtonMaterial: String
    val bgAllowedNothing: String
    val bgAllowedMaterial: String
    val bgAllowNothing: String
    val bgAllowMaterial: String
    val bgAllowedDesc: String
    val bgAllowDesc: String
    val okBadge: String
    val allowBgNothing: String
    val allowMaterial: String
    val notifGrantedSync: String
    val notifAllowSync: String
    val notifSyncDesc: String
    val allowCapsNothing: String
    val workmgrNothing: String
    val workmgrMaterial: String
    val workmgrDesc: String
    val liveSvcNothing: String
    val liveSvcMaterial: String
    val liveSvcDesc: String

    // Privacy, Notification Banner/Overlay & Contributors
    val zeroTelemetryNothing: String
    val zeroTelemetryMaterial: String
    val privacyQuote: String
    val privacyBody: String
    val deviceAlertsGrantedNothing: String
    val deviceAlertsGrantedMaterial: String
    val deviceAlertsAllowNothing: String
    val deviceAlertsAllowMaterial: String
    val deviceAlertsGrantedDesc: String
    val deviceAlertsAllowDesc: String
    val testNothing: String
    val testMaterial: String
    val notifOverlayNothing: String
    val notifOverlayMaterial: String
    val marinAlertsNothing: String
    val marinAlertsMaterial: String
    val marinAlertsPitch: String
    val notNowNothing: String
    val notNowMaterial: String
    val allowNotifsNothing: String
    val allowNotifsMaterial: String
    val hallOfFameNothing: String
    val hallOfFameMaterial: String
    val marinShoutoutNothing: String
    val marinShoutoutMaterial: String
    val marinShoutoutSub: String
    val profileNothing: String
    val redditLinkMaterial: String

    // Tutorial (10 Steps: Step 0 = Language Card, Steps 1..9 = Existing 9 Steps)
    val setupStepNothingFmt: String // "SETUP // STEP %1$d OF %2$d"
    val setupStepMaterialFmt: String // "NewsThing Setup • Step %1$d of %2$d"
    val skipNothing: String
    val skipMaterial: String
    val upgradeSyncNothing: String
    val marinGuideNothing: String
    val marinGuideMaterial: String
    val marinNameNothing: String
    val marinNameMaterial: String
    val backCapsNothing: String
    val backMaterial: String
    val nextButtonsNothing: List<String> // size 10 (steps 0..9)
    val nextButtonsMaterial: List<String> // size 10 (steps 0..9)
    val tutorialDialogues: List<String> // size 10 (steps 0..9)
    val chooseLanguageNothing: String
    val chooseLanguageMaterial: String
    val languageDetectedChipFmt: String // "Auto (%s)"
    val chooseEngineHeader: String
    val nothingCardTutorialDesc: String
    val materialCardTutorialDesc: String
    val activeCheckCaps: String
    val selectCaps: String
    val globalBroadcastersHeader: String
    val pinnedCountFmt: String
    val breakingChannelsHeader: String
    val privacyStepHeaderNothing: String
    val privacyStepHeaderMaterial: String
    val privacyStepBullets: String
    val triSourceHeader: String
    val triSourceConsensus: String
    val triSourceBullets: String
    val summaryLanguageLabel: String
    val summaryEngineLabel: String
    val summaryCountryLensLabel: String
    val summaryTopicsPinnedLabel: String
    val summaryTextSizeLabel: String
    val summaryBgAlertsLabel: String
    val summaryTopicsFmt: String
    val summaryOutletsFmt: String
    val summaryAlertsFmt: String
    val summaryBgLive: String
    val summaryBgWorkmgr: String
    val summaryBgManual: String
    val summaryGithubNothing: String
    val summaryGithubMaterial: String

    // Dynamic Feed Badges & Match Labels
    val allPartiesBadge: String
    val partiesCountFmt: String
    val allSidesBadge: String
    val nonPartisanBadge: String
    val partyMatchBadge: String
    val pinnedBadge: String
    val globalWireBadge: String
    val deskBadgeFmt: String // "%s DESK"

    // Notification Channels & Alerts
    val channelDisastersName: String
    val channelDisastersDesc: String
    val channelHumanitarianName: String
    val channelHumanitarianDesc: String
    val channelHealthName: String
    val channelHealthDesc: String
    val channelWireName: String
    val channelWireDesc: String
    val liveAlertsActiveTitle: String
    val liveAlertsActiveText: String
    val liveAlertsActiveBig: String
    val contestedClaimNotifTag: String
    val notifConsensusFmt: String // "(%1$d%% consensus across %2$d verified sources)"
    val notifSubFmt: String // "%1$d%% FACT • %2$d SOURCES"
    val liveSyncChannelName: String
    val liveSyncChannelDesc: String
    val liveSyncTitle: String
    val liveSyncStatus: String
    val repoSyncLiveStatus: String
    val repoSyncBaselineStatus: String
    val repoSyncOfflineStatus: String
    val repoJustNow: String

    // v2.2.0 Briefings, AI, Listen Mode, Sources, Folders/Quotes/Stats, Widget & Marin Moods
    val briefingTitle: String
    val dailyBriefingBtn: String
    val summaryHeaderLocal: String
    val sourcesLabelShort: String
    val qaGroundedPrefix: String
    val briefingOnDeviceBadge: String
    val briefingCloudBadge: String
    val briefingTopVerified: String
    val briefingKeyNumbers: String
    val briefingContestedRadar: String
    val briefingListenBtn: String
    val aiSummaryBtn: String
    val aiAskStoryBtn: String
    val aiAskPlaceholder: String
    val aiAskSend: String
    val aiPrivacyLocalNote: String
    val aiPrivacyCloudNote: String
    val aiQuickPrompts: List<String>

    val listenModeLabel: String
    val listenToFeed: String
    val listenPlay: String
    val listenPause: String
    val listenNext: String
    val listenPrevious: String
    val listenStop: String
    val listenParagraphFmt: String
    val listenQueueFmt: String
    val listenNotifChannelName: String
    val ttsSpeedSettingsTitle: String
    val ttsSpeedSettingsDesc: String

    val manageSourcesBtn: String
    val customRssTitle: String
    val customRssNameHint: String
    val customRssUrlHint: String
    val customRssAddBtn: String
    val customRssTesting: String
    val customRssAddedFmt: String
    val customRssInvalidError: String
    val mutedSourcesTitle: String
    val muteSourceLabel: String
    val unmuteSourceLabel: String

    val cloudAiSettingsTitle: String
    val cloudAiSettingsDesc: String
    val cloudAiToggleLabel: String

    val readingStatsTitle: String
    val statsStreakDaysFmt: String
    val statsArticlesReadFmt: String
    val statsMinutesFmt: String
    val statsListenedFmt: String

    val folderAll: String
    val folderGeneral: String
    val folderSaveTo: String
    val folderNewHint: String
    val savedTabStories: String
    val savedTabQuotes: String
    val saveQuoteBtn: String
    val quoteSavedMsg: String
    val quoteNoteHint: String
    val noQuotesYet: String

    val widgetTopStoryTag: String
    val widgetBriefingShortcut: String
    val widgetListenShortcut: String
    val widgetNoSavedHint: String

    val marinMoodTitle: String
    val marinMoodSwitchHint: String
    val marinMoodLabels: Map<String, Pair<String, String>>
    val marinTriviaBtn: String
    val marinTriviaTitle: String
    val marinTriviaSubtitle: String
    val marinTriviaBody: String
    val marinTriviaBullets: List<String>
    val marinTriviaClose: String

    // Localized Catalog Maps
    val categoryNames: Map<String, String>
    val topicLabels: Map<String, Pair<String, String>> // topicId -> (label, shortLabel)
    val countryNames: Map<String, String> // code -> display name
    val regionNames: Map<String, String> // region key -> display name
    val spectrumLabels: Map<String, Pair<String, String>> // id -> (label, shortLabel)
    val partyNames: Map<String, String>
    val broadcasterLangNames: Map<String, String>
    val imageTypeLabels: Map<String, String>
    val releaseLog: List<AppReleaseNote>
    fun categoryLabel(rawCategory: String, isNothing: Boolean): String {
        val key = rawCategory.uppercase()
        val localized = categoryNames[key] ?: categoryNames[rawCategory] ?: rawCategory
        return if (isNothing) localized.uppercase() else localized
    }

    fun topicLabel(topicId: String, fallback: String): String =
        topicLabels[topicId]?.first ?: fallback

    fun topicShortLabel(topicId: String, fallback: String): String =
        topicLabels[topicId]?.second ?: fallback

    fun countryName(code: String, fallback: String): String =
        countryNames[code.uppercase()] ?: countryNames[fallback] ?: fallback

    fun regionLabel(regionKey: String): String =
        regionNames[regionKey.uppercase()] ?: regionNames[regionKey] ?: regionKey

    fun spectrumLabel(id: String, fallback: String): String =
        spectrumLabels[id]?.first ?: fallback

    fun partyLabel(party: String): String =
        partyNames[party] ?: party

    fun languageName(lang: String): String =
        broadcasterLangNames[lang] ?: lang

    fun politicalLeaningLabel(rawLeaning: String): String = when (rawLeaning.lowercase()) {
        "non-partisan" -> nonPartisanBadge
        "center" -> spectrumLabels["Center"]?.first ?: rawLeaning
        "center-left" -> spectrumLabels["Center-Left"]?.first ?: rawLeaning
        "center-right" -> spectrumLabels["Center-Right"]?.first ?: rawLeaning
        "left" -> spectrumLabels["Left"]?.first ?: rawLeaning
        "right" -> spectrumLabels["Right"]?.first ?: rawLeaning
        else -> rawLeaning
    }

    fun badgeLabel(rawBadge: String): String = when {
        rawBadge == "NON-PARTISAN" -> nonPartisanBadge
        rawBadge == "PARTY MATCH" -> partyMatchBadge
        rawBadge == "ALL-SIDES" -> allSidesBadge
        rawBadge == "PINNED" -> pinnedBadge
        rawBadge == "GLOBAL WIRE" -> globalWireBadge
        rawBadge.endsWith(" DESK") -> deskBadgeFmt.format(rawBadge.removeSuffix(" DESK"))
        rawBadge == "SPORTS" -> topicShortLabel("SPORTS", rawBadge)
        rawBadge == "TECH" -> topicShortLabel("TECH_SCIENCE", rawBadge)
        rawBadge == "CARS" -> topicShortLabel("CARS_MOBILITY", rawBadge)
        rawBadge == "AI" -> topicShortLabel("AI_ROBOTICS", rawBadge)
        rawBadge == "ECONOMY" -> topicShortLabel("ECONOMY_FINANCE", rawBadge)
        rawBadge == "MEDIA" -> topicShortLabel("GAMING_MEDIA", rawBadge)
        rawBadge == "SPACE" -> topicShortLabel("CULTURE_SPACE", rawBadge)
        rawBadge == "HEALTH" -> topicShortLabel("HEALTH_MEDICINE", rawBadge)
        rawBadge == "CLIMATE" -> topicShortLabel("CLIMATE_DISASTERS", rawBadge)
        rawBadge == "POLITICS" -> topicShortLabel("WORLD_POLITICS", rawBadge)
        rawBadge == "POLICY" -> topicShortLabel("NATIONAL_POLICY", rawBadge)
        rawBadge == "HUMANITARIAN" -> topicShortLabel("HUMANITARIAN", rawBadge)
        rawBadge == "LEFT" -> spectrumLabels["Left"]?.first ?: rawBadge
        rawBadge == "CENTER-LEFT" -> spectrumLabels["Center-Left"]?.first ?: rawBadge
        rawBadge == "CENTER" -> spectrumLabels["Center"]?.first ?: rawBadge
        rawBadge == "CENTER-RIGHT" -> spectrumLabels["Center-Right"]?.first ?: rawBadge
        rawBadge == "RIGHT" -> spectrumLabels["Right"]?.first ?: rawBadge
        else -> rawBadge
    }

    fun visualThemeLabel(imageType: String): String =
        imageTypeLabels[imageType] ?: imageTypeLabels["DEFAULT"] ?: imageType
}

object AppStrings {
    fun of(language: AppLanguageOption): AppText = when (language) {
        AppLanguageOption.ENGLISH, AppLanguageOption.SYSTEM -> EN_STRINGS
        AppLanguageOption.ARABIC -> AR_STRINGS
        AppLanguageOption.CHINESE_SIMPLIFIED -> ZH_CN_STRINGS
        AppLanguageOption.CHINESE_TRADITIONAL -> ZH_TW_STRINGS
        AppLanguageOption.FRENCH -> FR_STRINGS
        AppLanguageOption.RUSSIAN -> RU_STRINGS
        AppLanguageOption.SPANISH -> ES_STRINGS
    }
}
