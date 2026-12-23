package com.example.localization

import com.example.ui.components.CURRENT_RELEASE_VERSION
import com.example.ui.components.NEWSTHING_RELEASE_LOG

val EN_STRINGS: AppText = object : AppText {
    override val navFeed = "Feed"
    override val navSaved = "Saved"
    override val navSettings = "Settings"
    override val navSavedCountFmt = "Saved (%d)"
    override val feedHeaderNothing = "NEWSTHING // LIVE WIRE"
    override val feedHeaderMaterial = "NewsThing Feed"
    override val updatingWirePrefix = "UPDATING"
    override val updatingStories = "Updating stories..."
    override val liveFullNothingFmt = "LIVE %s • FULL IN-APP"
    override val liveFullMaterial = "Live wires • Read full stories inside"
    override val outletsSyncInFmt = "OUTLETS SYNC // IN %s"
    override val outletsCheckInFmt = "Outlets check in %s"
    override val syncNowNothing = "[SYNC NOW]"
    override val syncNowMaterial = "Sync now"
    override val tutorialButtonDesc = "Animated Tutorial & Setup"
    override val searchFeedsDesc = "Search News Feeds"
    override val savedArchiveDesc = "Saved Offline Archive"
    override val appSettingsDesc = "App Settings & Dual-OS Switch"
    override val searchWiresNothing = "SEARCH WIRES, SOURCES, TAGS..."
    override val searchWiresMaterial = "Search stories, broadcasters, facts..."
    override val clearSearchDesc = "Clear search"
    override val closeDesc = "Close"
    override val backDesc = "Back"

    override val globalOutletsNothing = "GLOBAL OUTLETS (A-Z) • TAP TO PIN OR FILTER"
    override val globalOutletsMaterial = "Global Broadcasters (Tap to filter • Star to pin)"
    override val viewAzNothing = "[VIEW A-Z]"
    override val viewAzMaterial = "All A-Z"
    override val allChannelsLabel = "All Channels"
    override val allBadgeShort = "ALL"
    override val azDirNothing = "GLOBAL WIRE DIRECTORY (A-Z)"
    override val azDirMaterial = "100+ Global Outlets (A-Z)"
    override val verifiedChannelsFmt = "%d VERIFIED GLOBAL CHANNELS"
    override val searchChannelsNothing = "SEARCH CHANNELS (CNN, BBC, AL JAZEERA, DW...)"
    override val searchChannelsMaterial = "Search broadcasters or countries..."
    override val combinedGlobalNothing = "COMBINED GLOBAL STREAM (ALL CHANNELS)"
    override val combinedGlobalMaterial = "Combined Global Wire (All Channels)"
    override val combinedGlobalDesc = "Includes Reuters, AP, CNN, BBC, Al Jazeera, NHK & DW"
    override val activeTag = "ACTIVE"
    override val selectedTag = "SELECTED"

    override val categoriesBtnNothingFmt = "CATEGORIES (%d)"
    override val categoriesBtnMaterialFmt = "My Categories (%d)"
    override val chooseCategoriesDesc = "Choose news categories for My Feed"
    override val myFeedLensNothingFmt = "MY FEED // %1\$s • %2\$s%3\$s"
    override val myFeedLensMaterialFmt = "My Feed • %1\$s • %2\$s%3\$s"
    override val myFeedSubFmt = "%d active categories • Crown-curated priority ranking"
    override val worldWireNothing = "WORLD WIRE // ALL CHANNELS & FACT AUDIT"
    override val worldWireMaterial = "World Wire • Unfiltered Global Desk"
    override val worldWireDesc = "Every verified international dispatch across all outlets and viewpoints"
    override val editNothing = "[EDIT]"
    override val editMaterial = "Customize"
    override val palestineTitleNothing = "HUMANITARIAN DISPATCH // PALESTINE & GAZA"
    override val palestineTitleMaterial = "Palestine & Gaza • Verified Ground Reports"
    override val palestineDesc = "3-source audited humanitarian, medical, and infrastructure dispatches (UN OCHA, WHO, ICRC)."
    override val filteredNothingFmt = "FILTERED // %s"
    override val filteredMaterialFmt = "Filtered: %s"
    override val outletTagPrefix = "OUTLET:"
    override val resetNothing = "[RESET]"
    override val resetMaterial = "Reset"
    override val dispatchesCountNothingFmt = "3-SOURCE AUDITED // %d DISPATCHES"
    override val dispatchesCountMaterialFmt = "%d Verified Reports"
    override val recheckNothing = "[RECHECK]"
    override val reverifyMaterial = "Re-verify"
    override val refreshDesc = "Refresh Wire"
    override val noReportsNothing = "NO REPORTS MATCHING FILTER"
    override val noReportsMaterial = "No matching verified reports"
    override val noReportsHint = "Try resetting your active broadcaster or category filter, or switch to the World tab."
    override val resetAllNothing = "[RESET ALL FILTERS]"
    override val selectDispatchNothing = "SELECT A VERIFIED DISPATCH ON THE LEFT TO AUDIT SOURCES"
    override val selectDispatchMaterial = "Select a verified article on the left to inspect sources and facts"

    override val contestedBadgeNothing = "CONTESTED"
    override val contestedBadgeMaterial = "Contested"
    override val fullInApp = "FULL IN-APP"
    override val inAppReady = "In-app ready"
    override val fullStoryReady = "Full Story In-App Ready"
    override val inAppReader = "In-App Reader"
    override val updatingStory = "Updating full story..."
    override val loadingFullStory = "Loading full in-app story..."
    override val updatedViaSync = "Updated via feed sync"
    override val updatedJustNow = "Updated just now"
    override val checkedAtFmt = "Checked %s"
    override val liveWireCurrentFmt = "Live wire current %s"
    override val updatedAtFmt = "Updated %s"
    override val cachedInApp = "Full story cached in-app"
    override val fullReportCaptionFmt = "%s // Full verified report"
    override val readMinutesNothingFmt = "%dM READ"
    override val readMinutesShortFmt = "%dM"
    override val readProgressPrefix = "READ"
    override val readingProgressLabel = "Reading progress"
    override val savedReadingProgressPrefix = "SAVED READING PROGRESS"
    override val factPercentFmt = "FACT %d%%"
    override val sourcesCountFmt = "%d SOURCES"
    override val zeroBiasTag = "0% BIAS"
    override val wirePhotoNothing = "WIRE PHOTO // 3-SOURCE VERIFIED"
    override val wirePhotoMaterial = "Verified Wire Photo"
    override val readingPaneNothing = "READING PANE // %s"
    override val verifiedWireMaterial = "Verified Wire"
    override val readerTextSizeDescFmt = "Reader text size: %s"
    override val scaleCompactLabel = "COMPACT"
    override val scaleStandardLabel = "STANDARD"
    override val scaleLargeLabel = "LARGE"
    override val scaleMediumLabel = "Medium"
    override val scaleExtraLargeLabel = "Extra Large"
    override val shareTitle = "Share verified report"
    override val shareFooter = "Verified by 3-Source Fact Audit via NewsThing."
    override val savedDesc = "Saved"
    override val saveOfflineDesc = "Save Offline"
    override val chronologicalNothing = "CHRONOLOGICAL AUDIT SUMMARY:"
    override val chronologicalMaterial = "Key Verified Facts:"
    override val sourceAuditNothing = "3-SOURCE INDEPENDENT CROSS-CHECK REGISTRY"
    override val sourceAuditMaterial = "3-Source Cross-Verification Registry"
    override val sourceAuditDesc = "Every assertion cross-referenced against a minimum of 3 independent primary bureaus with zero editorial bias."
    override val verifiedSourceDesc = "Verified Source"
    override val verifiedTimeFmt = "VERIFIED // %s"
    override val discrepancyNothing = "[FLAGGED DISCREPANCY // FACT CHECK]"
    override val discrepancyMaterial = "Flagged Claim Discrepancy"
    override val varianceNothing = "VARIANCE AUDIT:"
    override val varianceMaterial = "Cross-Source Variance:"
    override val consensusNothing = "ESTABLISHED CONSENSUS FACT:"
    override val consensusMaterial = "Verified Consensus Fact:"

    override val savedTitleNothing = "OFFLINE ARCHIVE // SAVED WIRES"
    override val savedTitleMaterial = "Saved Library"
    override val savedCountNothingFmt = "%d DISPATCHES CACHED LOCALLY"
    override val savedCountMaterialFmt = "%d articles available offline"
    override val clearAllNothing = "[CLEAR ALL]"
    override val clearAllMaterial = "Clear All"
    override val offlineActiveNothing = "OFFLINE PERSISTENCE ACTIVE"
    override val offlineActiveMaterial = "Offline Reading Active"
    override val offlineActiveDesc = "Saved articles, full story bodies, images, and 3-source audits remain accessible without internet."
    override val savedSearchNothing = "SEARCH SAVED STORIES, SOURCES..."
    override val savedSearchMaterial = "Search saved library..."
    override val offlineEmptyNothing = "OFFLINE ARCHIVE EMPTY"
    override val offlineEmptyMaterial = "No Saved Stories Yet"
    override val offlineEmptyHint = "Tap the bookmark icon on any dispatch in your Feed to save it locally for offline reading."
    override val browseWiresNothing = "BROWSE LIVE WIRES"
    override val browseWiresMaterial = "Browse Global News"
    override val noSavedMatchNothing = "NO MATCHING SAVED ARTICLES"
    override val noSavedMatchMaterial = "No matching saved stories"
    override val clearSearchNothing = "[CLEAR SEARCH]"
    override val clearSearchMaterial = "Clear search"
    override val clearDialogNothing = "PURGE OFFLINE ARCHIVE?"
    override val clearDialogMaterial = "Clear All Saved Articles?"
    override val clearDialogBodyFmt = "This removes all %d saved dispatches from your device's offline storage. This action cannot be undone."
    override val clearConfirmNothing = "CLEAR ALL"
    override val cancelNothing = "CANCEL"
    override val cancelMaterial = "Cancel"
    override val removeOfflineDesc = "Remove from offline storage"

    override val ptrChecking = "CHECKING LIVE WIRES..."
    override val ptrPull = "PULL TO VERIFY NEWS"

    override val settingsTitleNothing = "SYSTEM CONFIGURATION"
    override val settingsTitleMaterial = "Settings"
    override val languageSectionNothing = "LANGUAGE // AUTO OR MANUAL"
    override val languageSectionMaterial = "App Language"
    override val languageAutoTitleNothing = "DEVICE DEFAULT (AUTO)"
    override val languageAutoTitleMaterial = "Device Default (Auto)"
    override val languageAutoDescFmt = "Matched from device locale: %s"
    override val languageManualNote = "Instantly translates all screens, Marin's tips, alerts, and built-in stories."
    override val designSystemNothing = "VISUAL DESIGN ENGINE"
    override val designSystemMaterial = "Design System"
    override val nothingOsTitle = "NOTHING OS (MONOCHROME)"
    override val nothingOsDesc = "Stark industrial contrast, Space Mono dot typography, 1px borders, and Signal Red accents."
    override val materialYouTitle = "Material You (Expressive M3)"
    override val materialYouDesc = "Adaptive wallpaper colors, organic expressive shapes, tactile physics, and Playfair editorial rhythm."
    override val activeDesc = "Active"
    override val darkThemeNothing = "OLED DARK THEME"
    override val darkThemeMaterial = "Dark Mode"
    override val darkNothingDesc = "Pure OLED #0D0D0D black pixel preservation."
    override val lightNothingDesc = "Industrial paper #F4F4F4 light contrast."
    override val darkMaterialDesc = "Deep nocturnal expressive surface palette."
    override val lightMaterialDesc = "Crisp adaptive daytime surfaces."
    override val hapticsNothing = "HAPTIC FEEDBACK // TOUCH"
    override val hapticsMaterial = "Tactile Haptic Feedback"
    override val hapticsNothingOn = "Crisp mechanical clicks across buttons, shapes & dot ripples."
    override val hapticsMaterialOn = "Playful spring clicks across switches, cards & floating shapes."
    override val hapticsMuted = "Touch vibrations are muted across the entire app."
    override val myFeedCardNothing = "MY FEED PERSONALIZATION // CROWN TAB"
    override val myFeedCardMaterial = "My Feed Personalization"
    override val wizardNothing = "[WIZARD]"
    override val wizardMaterial = "Setup Wizard"
    override val notifCardNothing = "PUSH NOTIFICATIONS // PREFERENCES"
    override val notifCardMaterial = "Breaking News Alerts"
    override val notifCardDesc = "Strict zero-tracking alerts routed directly via on-device filters:"
    override val notifNaturalTitle = "Natural Disasters Abroad"
    override val notifNaturalDesc = "7.0+ Earthquakes, Tsunamis & Typhoons"
    override val notifHumanitarianTitle = "Palestine & Gaza Crisis Wires"
    override val notifHumanitarianDesc = "Verified UN OCHA, UNRWA & ICRC dispatches"
    override val notifHealthTitle = "WHO Global Health Alerts"
    override val notifHealthDesc = "Verified pandemic & public health notices"
    override val notifScienceTitle = "Global Science & Climate Telemetry"
    override val notifScienceDesc = "Synchrotron, climate & environmental data"
    override val notifEconomyTitle = "Global Economy & Central Banks"
    override val notifEconomyDesc = "Monetary settlements & market clearing"
    override val bgEngineNothing = "BACKGROUND ENGINE & PERMISSIONS"
    override val bgEngineMaterial = "Background Updates & Sync"
    override val factProtocolNothing = "3-SOURCE FACT AUDIT PROTOCOL"
    override val factProtocolMaterial = "Tri-Source Verification Protocol"
    override val factProtocolBody = "1. Tri-Source Mandate: No report is published without independent confirmation across at least three verified institutions (UN OCHA, WHO, ICRC, AP, Reuters, ESA, or BIS).\n\n2. Discrepancy Auditing: When conflicting figures or rumors emerge, claims are flagged with prominent Signal Red callouts detailing the variance and established consensus.\n\n3. Source Registry Transparency: Every article provides direct excerpts, credibility tiers, and publication timestamps.\n\n4. Zero Editorial Adjectives: Automated sentiment and bias stripping guarantees distraction-free, 100% factual reporting."
    override val tutorialCardNothing = "INTERACTIVE ANIMATED TUTORIAL"
    override val tutorialCardMaterial = "App Tutorial & Animations"
    override val tutorialCardDesc = "Walk through the language picker, 3-source fact-checking protocol, discrepancy alerts, and Nothing OS design language."
    override val replayNothing = "[REPLAY]"
    override val playMaterial = "Play"
    override val latestBadgeFmt = "LATEST %s"
    override val currentBadge = "CURRENT"
    override val whatsOldNothing = "WHAT WAS OLD // NOTHING NEWS ERA"
    override val whatsOldMaterial = "What Was Old (Nothing News Era)"
    override val whatsNewNothing = "WHAT'S NEW // SINCE NOTHING NEWS"
    override val whatsNewMaterial = "What Came Out New (NewsThing Evolution)"
    override val marinUpdateWatchNothing = "MARIN // UPDATE WATCH"
    override val marinUpdateWatchMaterial = "Marin's Update Watch"
    override val marinUpdateWatchNote = "\"Omg, I literally love these new updates so much because even though I'm Japanese, I can now talk about literally any language I want—maji amazing, right?! ✨ Psst… fun fact: NewsThing used to have a totally secret anime codename while it was being built—poke around the app title up top if you wanna know why I'm here~\""
    override val kernelVersionNothingFmt = "NEWSTHING // KERNEL %s"
    override val kernelVersionMaterialFmt = "NewsThing %s"
    override val buildLine = "BUILD 2026.11 // 3-SOURCE ENGINE ACTIVE"
    override val madeByDemonBadge = "MADE BY DEMON"
    override val madeByDemonFooter = "Made By Demon"
    override val noBrowserToastFmt = "No browser app found to open %s"

    override val yourCountryNothingFmt = "YOUR COUNTRY // %s"
    override val yourCountryMaterialFmt = "Your Country & Region (%s)"
    override val politicalLensNothing = "POLITICAL LENS MODE"
    override val politicalLensMaterial = "Political Spectrum & Party Match"
    override val modePartiesNothing = "PARTIES"
    override val modePartiesMaterial = "Parties"
    override val modeSpectrumNothing = "SPECTRUM"
    override val modeSpectrumMaterial = "Spectrum"
    override val modeNonPartisanNothing = "NON-PARTISAN"
    override val modeNonPartisanMaterial = "Non-Partisan"
    override val countryPartiesPromptFmt = "Tap %s parties to follow (My Feed still keeps balanced facts):"
    override val nonPartisanInfo = "Prioritizing pure non-partisan agencies (UN, Reuters, AP, WHO, NOAA, ESRF)."
    override val allSidesNothing = "ALL-SIDES COUNTERPOINTS"
    override val allSidesMaterial = "Show All-Sides Counterpoints"
    override val allSidesDesc = "Shows contrasting verified perspectives so you stay informed across political lines."
    override val newsCategoriesNothingFmt = "NEWS CATEGORIES (%d ACTIVE)"
    override val newsCategoriesMaterialFmt = "Your News Categories (%d selected)"
    override val selectAllNothing = "[SELECT ALL]"
    override val selectAllMaterial = "Select All"
    override val clearNothing = "[CLEAR]"
    override val clearMaterial = "Clear"
    override val chooseGenresNothing = "[CHOOSE NEWS GENRES]"
    override val chooseGenresMaterial = "Choose Categories"
    override val genresActiveFmt = "%d news genres active (Sports, Tech, Cars, AI, Climate & more)."
    override val genresInfoNote = "Includes Sports, Tech, Cars, AI, Gaming, World Politics, Health & Climate."
    override val pickerTitleNothing = "CHOOSE NEWS CATEGORIES"
    override val pickerTitleMaterial = "Choose News Categories"
    override val pickerSubtitleFmt = "%d selected • Updates My Feed & top filter rail immediately"
    override val applyCategoriesNothing = "APPLY CATEGORIES"
    override val doneMaterial = "Done"
    override val textSizeNothing = "APP TEXT SIZE // ACCESSIBILITY"
    override val textSizeMaterial = "App Text Size (100% – 150%)"
    override val textSizeDesc = "Adjust every label, headline, button & menu across the whole app up to 150%."
    override val scale100 = "100% (Default)"
    override val scale125 = "125% (Large)"
    override val scale150 = "150% (Max)"
    override val scalePreviewNothingFmt = "PREVIEW AT %d%% SCALE"
    override val scalePreviewMaterialFmt = "Live Preview (%d%%)"
    override val scalePreviewTitle = "Verified Headline Preview"
    override val scalePreviewBody = "Read headlines, source citations & navigation labels comfortably without squinting."
    override val resetButtonNothing = "[RESET]"
    override val resetButtonMaterial = "Reset"
    override val bgAllowedNothing = "BACKGROUND RUN // ALLOWED"
    override val bgAllowedMaterial = "Unrestricted Background Sync Enabled"
    override val bgAllowNothing = "ALLOW BACKGROUND EXECUTION"
    override val bgAllowMaterial = "Allow Background Refresh (Recommended)"
    override val bgAllowedDesc = "Device battery optimization is exempted for timely breaking news dispatches."
    override val bgAllowDesc = "Prevents Android Doze mode from pausing live breaking-wire checks."
    override val okBadge = "OK"
    override val allowBgNothing = "ALLOW"
    override val allowMaterial = "Allow"
    override val notifGrantedSync = "Notification alerts permission granted"
    override val notifAllowSync = "Enable notifications for background alerts"
    override val notifSyncDesc = "Required on Android 13+ for persistent live sync & urgent alerts."
    override val allowCapsNothing = "ALLOW"
    override val workmgrNothing = "WORKMANAGER AUTO-SYNC (15M)"
    override val workmgrMaterial = "Periodic WorkManager Sync (15 min)"
    override val workmgrDesc = "Battery-friendly automatic background verification every 15 minutes."
    override val liveSvcNothing = "LIVE BACKGROUND SERVICE (INSTANT)"
    override val liveSvcMaterial = "Live Background Monitor Notification"
    override val liveSvcDesc = "Runs an ongoing low-power foreground monitor for fastest breaking dispatches."

    override val zeroTelemetryNothing = "MARIN // ZERO DATA COLLECTION"
    override val zeroTelemetryMaterial = "Zero Data Collection Promise"
    override val privacyQuote = "\"Everything stays on YOUR phone—no accounts, no trackers, no analytics, zero creepiness!\""
    override val privacyBody = "NewsThing fetches factual wires directly from public agencies & global RSS feeds. Your favorites, country/politics filter & saved stories never leave your device."
    override val deviceAlertsGrantedNothing = "DEVICE NOTIFICATIONS // GRANTED"
    override val deviceAlertsGrantedMaterial = "Device Notifications Active"
    override val deviceAlertsAllowNothing = "ALLOW DEVICE NOTIFICATIONS"
    override val deviceAlertsAllowMaterial = "Enable Breaking News Alerts"
    override val deviceAlertsGrantedDesc = "Real Android notification channels active for your selected alerts."
    override val deviceAlertsAllowDesc = "Required on Android 13+ so urgent alerts reach your lock screen."
    override val testNothing = "[TEST]"
    override val testMaterial = "Send Test"
    override val notifOverlayNothing = "SYSTEM ALERT PERMISSION"
    override val notifOverlayMaterial = "Stay Informed Safely"
    override val marinAlertsNothing = "MARIN // LIVE BREAKING ALERTS"
    override val marinAlertsMaterial = "Enable Real-Time Fact Alerts"
    override val marinAlertsPitch = "Allow real device notifications so NewsThing can alert you immediately for 7.0+ earthquakes, humanitarian Gaza bulletins, and WHO health notices — with zero tracking!"
    override val notNowNothing = "[NOT NOW]"
    override val notNowMaterial = "Not Now"
    override val allowNotifsNothing = "ALLOW NOTIFICATIONS"
    override val allowNotifsMaterial = "Allow Alerts"
    override val hallOfFameNothing = "CONTRIBUTORS OF NEWSTHING // HALL OF FAME"
    override val hallOfFameMaterial = "Contributors of NewsThing"
    override val marinShoutoutNothing = "MARIN // SHOUTOUT"
    override val marinShoutoutMaterial = "Marin's Special Shoutout"
    override val marinShoutoutSub = "Officially christened the app name \"NewsThing\" on Reddit."
    override val profileNothing = "[PROFILE]"
    override val redditLinkMaterial = "Open Reddit"

    override val setupStepNothingFmt = "SETUP // STEP %1\$d OF %2\$d"
    override val setupStepMaterialFmt = "NewsThing Setup • Step %1\$d of %2\$d"
    override val skipNothing = "[SKIP]"
    override val skipMaterial = "Skip"
    override val upgradeSyncNothing = "UPGRADE SYNC // OLD SETTINGS & SAVED WIRES PRESERVED"
    override val marinGuideNothing = "MARIN KITAGAWA // GUIDE"
    override val marinGuideMaterial = "Marin Kitagawa • Guide"
    override val marinNameNothing = "MARIN"
    override val marinNameMaterial = "Marin"
    override val backCapsNothing = "<- BACK"
    override val backMaterial = "Back"
    override val nextButtonsNothing = listOf(
        "NEXT: DESIGN ->",
        "NEXT: CHANNELS ->",
        "NEXT: ALERTS ->",
        "NEXT: PRIVACY ->",
        "NEXT: FACT AUDIT ->",
        "NEXT: MY FEED ->",
        "NEXT: CATEGORIES ->",
        "NEXT: BACKGROUND ->",
        "REVIEW SUMMARY ->",
        "INITIALIZE // LAUNCH"
    )
    override val nextButtonsMaterial = listOf(
        "Next: Design Engine ->",
        "Next: Broadcasters ->",
        "Next: Alert Topics ->",
        "Next: Zero Privacy ->",
        "Next: Fact Audit ->",
        "Next: My Feed ->",
        "Next: News Categories ->",
        "Next: Background ->",
        "Review & Launch ->",
        "Launch Live Feed"
    )
    override val tutorialDialogues = listOf(
        "Hiii~! Welcome to NewsThing!! 💕 Lookie here, I'm holding up the language card just for you~! So like, first things first—NewsThing totally already matched your phone's default language all by itself! Maji convenient, right?! ✨\n\nBut wait, wanna read everything in Arabic, Simplified or Traditional Chinese, English, French, Russian, or Spanish instead? Sooo many choices! Just go ahead and tap whichever language on the card right here, and boom—the whole app, all my tips, alerts, and built-in stories flip instantly! Like, total magic! 🪄\n\nPick whatever feels best for you and let's gooo! 🏃‍♀️💨",
        "Okay, language locked in—now let's pick how your news looks! Nothing OS is giving totally stark OLED monochrome with Space Mono dot fonts—it's got this super cool, edgy minimalist vibe! But Material You is just so kawaii with its organic shapes and dynamic Google colors—it's like picking the perfect makeup palette for a new cosplay! Go on, tap either card below to preview the transformation live! You gotta see which one matches your vibe best!",
        "Oh, and it’s not just about the looks—the content is totally stacked, too! We index over 100 verified international channels, from CNN and BBC to Al Jazeera, DW, Reuters, and NHK—it’s like having a world tour right on your screen! And here's the best part: just tap any channel to star it, and boom—your pinned favorites stay right at the front of your feed carousel! Seriously, it’s total VIP treatment for all your top faves!",
        "And hey, you'll never miss what actually matters globally! You can totally toggle alerts for overseas natural disasters—like earthquakes and tsunamis—which is super important! Plus, you can get updates on the Gaza and Palestine humanitarian crisis wires... oh, the poor babies, I wish I could help them! It totally breaks my heart! You can also get WHO health alerts! It's like having a super useful safety net right on your phone so you're always in the know. Maji, we gotta stay safe and informed!",
        "Real talk for a sec—privacy here is 100% legit! Like, literally zero accounts, zero tracking cookies, zero analytics, and zero creepy servers harvesting your reading habits! Everything from your pinned channels and saved wires to your feed settings stays totally local right on your own device. Super clean, zero drama!",
        "And ugh, speaking of staying informed, you know what’s the absolute worst? Contradictory headlines can be so totally confusing! It’s like, which one are you even supposed to believe?! That’s exactly why NewsThing mandates at least 3 independent global sources for every single wire—it's like having a whole squad of reliable besties double-checking the facts for you! And get this: if the casualty figures or claims disagree, they highlight the variance in this super intense, bold Signal Red! It's like a giant flashing alarm so you can spot the drama instantly! Maji reassuring, right?!",
        "Ooh, oh my gosh, check this out! You literally get your very own VIP feed right under this cute little crown icon at the bottom! You just pick the country you live in, choose whatever political parties you want—or like, a whole broad spectrum, or even Non-Partisan mode if that's your vibe—and then pick all your fave topics! And get this, you can leave All-Sides Mode totally on so you still get contrasting viewpoints, which is super cool! Next up, let's pick your favorite news categories!",
        "Vroooom! Check out the racing queen drip! Okay, okay, now comes the absolute BEST part—picking whatever news genres you're totally obsessed with! Are you into fast cars, Formula 1, and electric supercars like me?! Or maybe you want cutting-edge AI breakthroughs, robotics, and sick gaming drops?! We've even got high-stakes world sports, climate science, space exploration, and global finance! Just tap whatever categories you wanna see in your My Feed, or hit Select All if you're a certified hype beast who wants everything! Let's get this engine revved up! Ready, set, GOOO!",
        "Okay, okay, listen up! So, like, NewsThing can totally keep grabbing all those verified news wires and breaking alerts even when you're not, like, staring at the app! It literally works in the background, too! You just gotta tap 'Allow' down there to give it the battery exemption and notifications—super easy! And get this, you can totally toggle the WorkManager auto-sync or that live background sync service notification whenever you feel like it! Zero creepiness, like, 100% on-device control. So cool!",
        "And okay, everything is totally configured and locked in! But get this—the solo developer who made this actually wanted me to tell you: 'This was coded by literally just ONE guy, and I promise I'll totally update the app, so just tell me what's wrong and I'll fix it!' Seriously?! Just one guy?! Maji respect for the solo grind! You know how much crazy dedication it takes to build something all by yourself?! I totally gotta support a passionate creator like that! And don't worry, I'll be right there in the update log keeping an eye on things to make sure everything is totally okay—you can count on me! Oh, and make sure you guys totally check for updates on the GitHub repo so you don't miss out on any new stuff! Anyway, just tap Initialize to launch your live feed! Let's goooo!"
    )
    override val chooseLanguageNothing = "TAP LANGUAGE ON CARD // AUTO OR MANUAL"
    override val chooseLanguageMaterial = "Choose Your Language"
    override val languageDetectedChipFmt = "Device Auto (%s)"
    override val chooseEngineHeader = "SELECT VISUAL ENGINE:"
    override val nothingCardTutorialDesc = "Pure OLED black, dot-matrix Space Mono, 1px borders, Signal Red pulses."
    override val materialCardTutorialDesc = "Adaptive wallpaper theme, organic scalloped curves, dynamic Playfair headers."
    override val activeCheckCaps = "ACTIVE ✓"
    override val selectCaps = "SELECT"
    override val globalBroadcastersHeader = "TAP TO STAR GLOBAL BROADCASTERS:"
    override val pinnedCountFmt = "%d PINNED"
    override val breakingChannelsHeader = "TOGGLE BREAKING ALERT CHANNELS:"
    override val privacyStepHeaderNothing = "ZERO TRACKING // LOCAL VAULT"
    override val privacyStepHeaderMaterial = "100% On-Device Privacy"
    override val privacyStepBullets = "• Zero user accounts, logins, or cloud profiles\n• Zero advertising SDKs, analytics, or telemetry beacons\n• Saved wires, country/politics & alert toggles stored strictly on-device"
    override val triSourceHeader = "EVERY DISPATCH REQUIRES ≥ 3 SOURCES"
    override val triSourceConsensus = "98.6% CONSENSUS"
    override val triSourceBullets = "• Direct primary documents (UN, WHO, ICRC, ESA, BIS) audited live\n• Editorial adjectives stripped to enforce 0% bias telemetry\n• Conflicting casualty or economic claims isolated in Signal Red boxes"
    override val summaryLanguageLabel = "Language"
    override val summaryEngineLabel = "Engine"
    override val summaryCountryLensLabel = "Country & Lens"
    override val summaryTopicsPinnedLabel = "Topics & Pinned"
    override val summaryTextSizeLabel = "App Text Size"
    override val summaryBgAlertsLabel = "Background Alerts"
    override val summaryTopicsFmt = "%1\$d Topics • %2\$d Outlets"
    override val summaryOutletsFmt = "%d Outlets Pinned"
    override val summaryAlertsFmt = "%1\$d Categories • %2\$s"
    override val summaryBgLive = "Live Service ON"
    override val summaryBgWorkmgr = "Auto-Sync ON"
    override val summaryBgManual = "Manual Refresh"
    override val summaryGithubNothing = "GITHUB UPDATES & SOURCE REPO"
    override val summaryGithubMaterial = "GitHub Updates & Changelog"

    override val allPartiesBadge = "ALL PARTIES"
    override val partiesCountFmt = "%d PARTIES"
    override val allSidesBadge = "ALL-SIDES COUNTERPOINT"
    override val nonPartisanBadge = "NON-PARTISAN"
    override val partyMatchBadge = "PARTY MATCH"
    override val pinnedBadge = "PINNED"
    override val globalWireBadge = "GLOBAL WIRE"
    override val deskBadgeFmt = "%s DESK"

    override val channelDisastersName = "Natural Disasters Abroad"
    override val channelDisastersDesc = "Earthquakes, tsunamis, volcanic eruptions, and cyclones."
    override val channelHumanitarianName = "Humanitarian & Gaza Crises"
    override val channelHumanitarianDesc = "UN OCHA, UNRWA, and ICRC humanitarian crisis dispatches."
    override val channelHealthName = "WHO Health Emergencies"
    override val channelHealthDesc = "World Health Organization outbreaks and public health alerts."
    override val channelWireName = "Verified Global Wire Alerts"
    override val channelWireDesc = "3-source audited science, climate, economy, and global dispatches."
    override val liveAlertsActiveTitle = "NewsThing // Live Alerts Active"
    override val liveAlertsActiveText = "3-source verified global wire dispatches enabled. Zero data tracking."
    override val liveAlertsActiveBig = "Device notifications are active for earthquakes, tsunamis, humanitarian dispatches, and WHO alerts. All preferences stay 100% on your device."
    override val contestedClaimNotifTag = " [Contested claim flagged]"
    override val notifConsensusFmt = " (%1\$d%% consensus across %2\$d verified sources)"
    override val notifSubFmt = "%1\$d%% FACT • %2\$d SOURCES"
    override val liveSyncChannelName = "Live Background Wire Monitor"
    override val liveSyncChannelDesc = "Optional low-power foreground service for rapid verified breaking news updates."
    override val liveSyncTitle = "NewsThing Live Monitor Active"
    override val liveSyncStatus = "Auditing verified international outlets & disaster wires."
    override val repoSyncLiveStatus = "SYNCED LIVE // GLOBAL OUTLETS AUDITED"
    override val repoSyncBaselineStatus = "SYNCED // BASELINE WIRE VERIFIED"
    override val repoSyncOfflineStatus = "OFFLINE CACHE // WIRE VERIFIED"
    override val repoJustNow = "JUST NOW"

    override val briefingTitle = "Daily Verified Briefing"
    override val dailyBriefingBtn = "Briefing"
    override val summaryHeaderLocal = "On-Device Fact Summary"
    override val sourcesLabelShort = "sources"
    override val qaGroundedPrefix = "Grounded in article & source audit:"
    override val briefingOnDeviceBadge = "100% On-Device • Zero Tracking"
    override val briefingCloudBadge = "Cloud Gemini AI • Optional"
    override val briefingTopVerified = "Top Verified Highlights"
    override val briefingKeyNumbers = "Key Numbers & Metrics"
    override val briefingContestedRadar = "Contested Claims Radar"
    override val briefingListenBtn = "Listen to Briefing"
    override val aiSummaryBtn = "Story Summary & Q&A"
    override val aiAskStoryBtn = "Ask AI"
    override val aiAskPlaceholder = "Ask about numbers, sources, or timeline..."
    override val aiAskSend = "Send question"
    override val aiPrivacyLocalNote = "Running 100% offline on your device with zero tracking."
    override val aiPrivacyCloudNote = "Streaming via optional Cloud Gemini AI (switchable anytime in Settings)."
    override val aiQuickPrompts = listOf("Key numbers?", "Who confirmed this?", "Any discrepancies?")

    override val listenModeLabel = "Listen Mode"
    override val listenToFeed = "Listen"
    override val listenPlay = "Play"
    override val listenPause = "Pause"
    override val listenNext = "Next"
    override val listenPrevious = "Previous"
    override val listenStop = "Stop"
    override val listenParagraphFmt = "Para %1\$d/%2\$d"
    override val listenQueueFmt = "Story %1\$d/%2\$d"
    override val listenNotifChannelName = "Hands-Free Listen Mode"
    override val ttsSpeedSettingsTitle = "Listen Mode Playback Speed"
    override val ttsSpeedSettingsDesc = "Adjust default Text-to-Speech speed for stories and briefings."

    override val manageSourcesBtn = "Sources"
    override val customRssTitle = "Custom RSS Feeds & Muted Outlets"
    override val customRssNameHint = "Outlet Name (e.g., Science Daily)"
    override val customRssUrlHint = "RSS or Atom Feed URL (https://...)"
    override val customRssAddBtn = "Validate & Add Feed"
    override val customRssTesting = "Validating RSS..."
    override val customRssAddedFmt = "Verified & added: %s"
    override val customRssInvalidError = "Invalid RSS/Atom URL or unreachable feed."
    override val mutedSourcesTitle = "Mute Specific Outlets"
    override val muteSourceLabel = "Mute source"
    override val unmuteSourceLabel = "Unmute source"

    override val cloudAiSettingsTitle = "Optional Cloud Gemini AI"
    override val cloudAiSettingsDesc = "On-device offline analysis is always on by default. Enable Cloud Gemini AI for streamed briefings and conversational story Q&A."
    override val cloudAiToggleLabel = "Use Cloud Gemini AI (Opt-In)"

    override val readingStatsTitle = "Daily Reading Stats"
    override val statsStreakDaysFmt = "%d day streak"
    override val statsArticlesReadFmt = "%d read"
    override val statsMinutesFmt = "%d min"
    override val statsListenedFmt = "%d heard"

    override val folderAll = "All"
    override val folderGeneral = "General"
    override val folderSaveTo = "Folder"
    override val folderNewHint = "New folder name..."
    override val savedTabStories = "Stories"
    override val savedTabQuotes = "Quotes"
    override val saveQuoteBtn = "Quote"
    override val quoteSavedMsg = "Quote highlight saved!"
    override val quoteNoteHint = "Optional note..."
    override val noQuotesYet = "No saved quote highlights yet. Open any story and tap Quote to bookmark an excerpt."

    override val widgetTopStoryTag = "TOP VERIFIED"
    override val widgetBriefingShortcut = "Briefing"
    override val widgetListenShortcut = "Listen"
    override val widgetNoSavedHint = "Tap to open live verified news"

    override val marinMoodTitle = "MARIN // LIVE VIBE & LORE"
    override val marinMoodSwitchHint = "Tap Marin to switch vibe"
    override val marinMoodLabels = mapOf(
        "BRIEFING" to ("Briefing Anchor" to "All caught up! Tap Daily Briefing anytime for the cleanest 30-second recap across outlets."),
        "STREAK" to ("Reading Streak" to "Your reading streak is looking super sharp today—keep stacking verified facts!"),
        "LISTEN" to ("Hands-Free Audio" to "Pop on headphones and let Listen Mode read the wire feed hands-free while you chill."),
        "DETECTIVE" to ("Fact Detective" to "Whenever two outlets report different numbers, I flag it right away on the card!"),
        "NIGHT_OWL" to ("Late Wire Watch" to "Zero trackers, zero cookies, zero accounts—even late-night news stays 100% yours.")
    )
    override val marinTriviaBtn = "Unlock Secret #2: Studio & Engine Trivia"
    override val marinTriviaTitle = "Codename Marin • Secret #2"
    override val marinTriviaSubtitle = "Dual-OS Engine & Zero-Tracking Trivia"
    override val marinTriviaBody = "\"Secret #2 unlocked! NewsThing keeps zero accounts and runs your Daily Briefing right on your phone by default—while switching between OLED Nothing dots and bouncy Material You shapes in real time!\""
    override val marinTriviaBullets = listOf(
        "Theme Switcher: Dual engines share one clean state—Nothing OS dot-matrix ripples vs Material You dynamic particles.",
        "Zero Tracking Default: News stays on-device unless you flip on Optional Cloud Gemini AI in Settings.",
        "Audio & Clusters: Native RSS wires match your language and cluster matching headlines across outlets."
    )
    override val marinTriviaClose = "Close Trivia"

    override val categoryNames = mapOf(
        "ALL WIRES" to "All Wires",
        "SPORTS" to "Sports",
        "TECH" to "Tech",
        "CARS" to "Cars",
        "AI" to "AI",
        "ECONOMY" to "Economy",
        "ENTERTAINMENT" to "Entertainment",
        "HEALTH" to "Health",
        "CLIMATE" to "Climate",
        "PALESTINE & GAZA" to "Palestine & Gaza",
        "GLOBAL" to "Global",
        "TECH & SCIENCE" to "Tech & Science",
        "NATURAL DISASTERS" to "Natural Disasters"
    )
    override val topicLabels = mapOf(
        "SPORTS" to ("Sports" to "SPORTS"),
        "TECH_SCIENCE" to ("Tech & Gadgets" to "TECH"),
        "CARS_MOBILITY" to ("Cars & EVs" to "CARS"),
        "AI_ROBOTICS" to ("AI & Robotics" to "AI"),
        "ECONOMY_FINANCE" to ("Economy & Markets" to "ECONOMY"),
        "ECONOMY_MARKETS" to ("Economy & Markets" to "ECONOMY"),
        "GAMING_MEDIA" to ("Gaming & Entertainment" to "MEDIA"),
        "CULTURE_SPACE" to ("Space & Science" to "SPACE"),
        "HEALTH_MEDICINE" to ("Health & Medicine" to "HEALTH"),
        "CLIMATE_DISASTERS" to ("Climate & Disasters" to "CLIMATE"),
        "WORLD_POLITICS" to ("World Politics" to "POLITICS"),
        "NATIONAL_POLICY" to ("Domestic Policy" to "POLICY"),
        "HUMANITARIAN" to ("Humanitarian Crisis" to "HUMANITARIAN")
    )
    override val countryNames = mapOf(
        "US" to "United States",
        "UK" to "United Kingdom",
        "CA" to "Canada",
        "DE" to "Germany",
        "FR" to "France",
        "IN" to "India",
        "JP" to "Japan",
        "AU" to "Australia",
        "PS" to "Palestine",
        "BR" to "Brazil",
        "KR" to "South Korea",
        "GLOBAL" to "Global / Any Country",
        "United States" to "United States",
        "Australia" to "Australia",
        "Pan-African" to "Pan-African",
        "India" to "India",
        "Qatar" to "Qatar",
        "UAE/Saudi" to "UAE / Saudi Arabia",
        "UAE" to "United Arab Emirates",
        "South Korea" to "South Korea",
        "Franco-German" to "France & Germany",
        "United Kingdom" to "United Kingdom",
        "Brazil" to "Brazil",
        "Poland/Belarus" to "Poland / Belarus",
        "Canada" to "Canada",
        "China" to "China",
        "Singapore" to "Singapore",
        "Germany" to "Germany",
        "European Union" to "European Union",
        "South Africa" to "South Africa",
        "France" to "France",
        "Israel" to "Israel",
        "Japan" to "Japan",
        "Iran" to "Iran",
        "United Kingdom / Global" to "United Kingdom / Global",
        "Russia" to "Russia",
        "Taiwan" to "Taiwan",
        "Pan-Latin" to "Latin America",
        "Spain" to "Spain",
        "Turkey" to "Turkey",
        "United Nations" to "United Nations"
    )
    override val regionNames = mapOf(
        "ALL OUTLETS" to "All Outlets",
        "GLOBAL" to "Global",
        "AMERICAS" to "Americas",
        "EUROPE" to "Europe",
        "MIDDLE EAST" to "Middle East",
        "ASIA-PACIFIC" to "Asia-Pacific",
        "SOUTH ASIA" to "South Asia",
        "AFRICA" to "Africa",
        "NA" to "NA",
        "EU" to "EU",
        "AS" to "AS",
        "OC" to "OC",
        "ME" to "ME",
        "SA" to "SA",
        "ALL" to "ALL"
    )
    override val spectrumLabels = mapOf(
        "Left" to ("Left" to "LEFT"),
        "Center-Left" to ("Center-Left" to "C-LEFT"),
        "Center" to ("Center" to "CENTER"),
        "Center-Right" to ("Center-Right" to "C-RIGHT"),
        "Right" to ("Right" to "RIGHT")
    )
    override val partyNames = emptyMap<String, String>()
    override val broadcasterLangNames = mapOf(
        "English" to "English",
        "French" to "French",
        "Hindi" to "Hindi",
        "Arabic" to "Arabic",
        "French/German" to "French / German",
        "Portuguese" to "Portuguese",
        "Belarusian" to "Belarusian",
        "Korean/English" to "Korean / English",
        "Spanish" to "Spanish",
        "German" to "German",
        "Korean" to "Korean"
    )
    override val imageTypeLabels = mapOf(
        "DESALINATION" to "DESALINATION & WATER PURIFICATION FACILITY",
        "MEDICAL" to "PEDIATRIC MEDICAL LOGISTICS CORRIDOR",
        "BAKERY" to "UNRWA ROTARY BREAD PRODUCTION DEPOT",
        "INFRASTRUCTURE" to "22KV HIGH-VOLTAGE POWER TRANSMISSION GRID",
        "MARITIME" to "INTERNATIONAL COURT OF JUSTICE MARITIME DOCKET",
        "CLIMATE" to "PACIFIC TAO/TRITON TELEMETRY BUOY ARRAY",
        "ENERGY" to "SYNCHROTRON 34 keV TOMOGRAPHY BEAMLINE",
        "FINANCE" to "BIS PROJECT AGORÁ WHOLESALE SETTLEMENT",
        "SPORTS" to "INTERNATIONAL SPORTS TELEMETRY DESK",
        "CARS" to "AUTOMOTIVE & EV ENGINEERING AUDIT",
        "AI" to "ON-DEVICE AI & NEURAL COMPUTE BENCHMARK",
        "MEDIA" to "GAMING & ENTERTAINMENT ARCHIVE DESK",
        "DEFAULT" to "OBJECTIVE FACTUAL WIRE TELEMETRY"
    )
    override val releaseLog = NEWSTHING_RELEASE_LOG
}
