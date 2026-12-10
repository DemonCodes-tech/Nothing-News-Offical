package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.outlined.Tsunami
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AlignmentMode
import com.example.data.model.BackgroundSyncPreferences
import com.example.data.model.BroadcasterRegistry
import com.example.data.model.PersonalizationCatalog
import com.example.data.model.UserFeedProfile
import com.example.data.notifications.NewsNotificationHelper
import com.example.localization.AppLanguageManager
import com.example.localization.AppLanguageOption
import com.example.localization.AppStrings
import com.example.localization.AppText
import com.example.localization.LocalAppLanguage
import com.example.localization.LocalSelectedAppLanguageOption
import com.example.ui.theme.DesignStyle
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalDesignStyle
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.NothingGreenBorderDark
import com.example.ui.theme.NothingGreenBorderLight
import com.example.ui.theme.NothingGreenTintDark
import com.example.ui.theme.NothingGreenTintLight
import com.example.ui.theme.SignalRed
import com.example.ui.viewmodel.NotificationPreferences
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun TutorialDialog(
    visible: Boolean,
    currentStep: Int,
    currentDesignStyle: DesignStyle,
    selectedLanguageOption: AppLanguageOption = LocalSelectedAppLanguageOption.current,
    resolvedLanguage: AppLanguageOption = LocalAppLanguage.current,
    appFontScale: Float = 1.0f,
    notificationPreferences: NotificationPreferences,
    favoriteBroadcasters: Set<String> = emptySet(),
    userFeedProfile: UserFeedProfile = UserFeedProfile(),
    backgroundSyncPreferences: BackgroundSyncPreferences = BackgroundSyncPreferences(),
    isUpgradingOldUser: Boolean = false,
    hasNotificationPermission: Boolean = true,
    isBatteryExempted: Boolean = false,
    onSelectLanguage: (AppLanguageOption) -> Unit = {},
    onRequestNotificationPermission: () -> Unit = {},
    onRequestBatteryExemption: () -> Unit = {},
    onSendTestNotification: () -> Unit = {},
    onToggleFavoriteBroadcaster: (String) -> Unit = {},
    onSelectDesignStyle: (DesignStyle) -> Unit,
    onAppFontScaleChange: (Float) -> Unit = {},
    onResetAppFontScale: () -> Unit = {},
    onToggleNotification: (String) -> Unit,
    onSelectCountry: (String) -> Unit = {},
    onSelectAlignmentMode: (AlignmentMode) -> Unit = {},
    onToggleParty: (String) -> Unit = {},
    onSelectSpectrum: (String) -> Unit = {},
    onToggleAllSides: () -> Unit = {},
    onToggleTopic: (String) -> Unit = {},
    onSelectAllTopics: () -> Unit = {},
    onClearTopics: () -> Unit = {},
    onToggleWorkManagerSync: () -> Unit = {},
    onToggleLiveSyncService: () -> Unit = {},
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onDismiss: () -> Unit
) {
    if (!visible) return

    val context = LocalContext.current
    val isNothing = currentDesignStyle == DesignStyle.NOTHING_OS
    val isDark = LocalIsDarkTheme.current
    val hapticEngine = LocalHapticEngine.current
    val ambientTouchBus = LocalAmbientTouchBus.current
    val strings = AppStrings.of(resolvedLanguage)

    LaunchedEffect(currentStep) {
        if (
            (currentStep == 3 || currentStep == 8) &&
            !hasNotificationPermission &&
            NewsNotificationHelper.requiresRuntimePermission() &&
            !NewsNotificationHelper.hasPromptedPermissionOnce(context)
        ) {
            onRequestNotificationPermission()
        }
    }

    BackHandler(enabled = visible) {
        if (currentStep > 0) onPrev() else onDismiss()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isNothing) Color.Black.copy(alpha = 0.72f) else Color.Black.copy(alpha = 0.42f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {}
            )
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            val isWideLayout = maxWidth >= 560.dp

            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp)
                    .padding(horizontal = if (isWideLayout) 12.dp else 0.dp)
                    .clip(RoundedCornerShape(if (isNothing) 4.dp else 18.dp))
                    .border(
                        1.dp,
                        if (isNothing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant,
                        RoundedCornerShape(if (isNothing) 4.dp else 18.dp)
                    )
                    .testTag("tutorial_setup_dialog"),
                color = if (isNothing) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.background.copy(alpha = 0.88f)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .observeAmbientTouchPassThrough(ambientTouchBus, inTutorial = true)
                ) {
                    DotFieldBackground(inTutorialScope = true)
                    ExpressiveTutorialAmbientLayer(currentStep = currentStep)

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        // --- Top Header: Step Indicator & Skip ---
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            NewsThingLogoBadge(
                                size = 32.dp,
                                modifier = Modifier.padding(end = 8.dp),
                                testTag = "tutorial_header_logo"
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (isNothing) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(SignalRed)
                                        )
                                    } else {
                                        ExpressiveAnimatedShapeBadge(
                                            kind = ExpressiveShapeKind.ORGANIC_FLOWER,
                                            size = 14.dp,
                                            containerColor = MaterialTheme.colorScheme.primaryContainer
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(5.dp)
                                                    .clip(CircleShape)
                                                    .background(MaterialTheme.colorScheme.primary)
                                            )
                                        }
                                    }
                                    Text(
                                        text = if (isNothing) {
                                            strings.setupStepNothingFmt.format(currentStep + 1, 10)
                                        } else {
                                            strings.setupStepMaterialFmt.format(currentStep + 1, 10)
                                        },
                                        style = if (isNothing) MaterialTheme.typography.labelSmall else MaterialTheme.typography.titleSmall,
                                        color = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                // 10-Step Progress Indicator (Black-to-Red Dots in Nothing OS, Squiggle in Material You)
                                val tutorialStepFraction = ((currentStep + 1).toFloat() / 10f).coerceIn(0f, 1f)
                                val animatedTutorialFraction by animateFloatAsState(
                                    targetValue = tutorialStepFraction,
                                    animationSpec = tween(durationMillis = 240),
                                    label = "tutorial_step_progress"
                                )
                                if (isNothing) {
                                    SegmentedProgressBar(
                                        progress = tutorialStepFraction,
                                        showLabel = false,
                                        totalSegments = 10,
                                        dotSize = 7.dp,
                                        modifier = Modifier
                                            .widthIn(max = 188.dp)
                                            .testTag("setup_dots_progress")
                                    )
                                } else {
                                    SquiggleProgressBar(
                                        progress = animatedTutorialFraction,
                                        scrollPhaseFraction = animatedTutorialFraction,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(end = 8.dp)
                                            .testTag("setup_squiggle_progress"),
                                        trackHeight = 12.dp,
                                        waveAmplitude = 2.5.dp,
                                        wavelength = 18.dp,
                                        strokeWidth = 2.6.dp,
                                        dotRadius = 3.8.dp,
                                        accessibilityLabel = strings.setupStepMaterialFmt.format(currentStep + 1, 10)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(6.dp))

                            Box(
                                modifier = Modifier
                                    .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                                    .clip(RoundedCornerShape(if (isNothing) 2.dp else 14.dp))
                                    .clickable {
                                        hapticEngine?.trigger(HapticCue.UI_NAV)
                                        onDismiss()
                                    }
                                    .padding(horizontal = 10.dp)
                                    .testTag("setup_skip_button"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isNothing) strings.skipNothing else strings.skipMaterial,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                    if (isUpgradingOldUser) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("returning_user_upgrade_banner"),
                            shape = RoundedCornerShape(if (isNothing) 3.dp else 10.dp),
                            color = if (isNothing) {
                                if (isDark) NothingGreenTintDark else NothingGreenTintLight
                            } else {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                            },
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isNothing) {
                                    if (isDark) NothingGreenBorderDark else NothingGreenBorderLight
                                } else {
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                                }
                            )
                        ) {
                            Text(
                                text = if (isNothing) strings.upgradeSyncNothing else stringResource(R.string.setup_returning_upgrade_note),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isNothing) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 9.5.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // --- Adaptive Content Area ---
                    BoxWithConstraints(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        AnimatedContent(
                            targetState = currentStep,
                            transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
                            label = "setup_step_content"
                        ) { step ->
                            val controlsScrollState = rememberScrollState()
                            LaunchedEffect(step) {
                                controlsScrollState.scrollTo(0)
                            }

                            if (isWideLayout) {
                                // Wide / Tablet / Landscape: Side-by-Side with Full-Fit Unclipped Dialogue Card
                                Row(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .weight(0.40f)
                                            .fillMaxHeight(),
                                        contentAlignment = Alignment.BottomCenter
                                    ) {
                                        HugeMarinGuide(
                                            step = step,
                                            isNothing = isNothing,
                                            strings = strings
                                        )
                                    }

                                    Column(
                                        modifier = Modifier
                                            .weight(0.60f)
                                            .fillMaxHeight()
                                            .verticalScroll(controlsScrollState),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        MarinDialogueBubble(
                                            step = step,
                                            isNothing = isNothing,
                                            strings = strings
                                        )

                                        StepContentSelector(
                                            step = step,
                                            selectedLanguageOption = selectedLanguageOption,
                                            resolvedLanguage = resolvedLanguage,
                                            currentDesignStyle = currentDesignStyle,
                                            appFontScale = appFontScale,
                                            notificationPreferences = notificationPreferences,
                                            favoriteBroadcasters = favoriteBroadcasters,
                                            userFeedProfile = userFeedProfile,
                                            backgroundSyncPreferences = backgroundSyncPreferences,
                                            hasNotificationPermission = hasNotificationPermission,
                                            isBatteryExempted = isBatteryExempted,
                                            onSelectLanguage = onSelectLanguage,
                                            onRequestNotificationPermission = onRequestNotificationPermission,
                                            onRequestBatteryExemption = onRequestBatteryExemption,
                                            onSendTestNotification = onSendTestNotification,
                                            onToggleFavoriteBroadcaster = onToggleFavoriteBroadcaster,
                                            onSelectDesignStyle = onSelectDesignStyle,
                                            onAppFontScaleChange = onAppFontScaleChange,
                                            onResetAppFontScale = onResetAppFontScale,
                                            onToggleNotification = onToggleNotification,
                                            onSelectCountry = onSelectCountry,
                                            onSelectAlignmentMode = onSelectAlignmentMode,
                                            onToggleParty = onToggleParty,
                                            onSelectSpectrum = onSelectSpectrum,
                                            onToggleAllSides = onToggleAllSides,
                                            onToggleTopic = onToggleTopic,
                                            onSelectAllTopics = onSelectAllTopics,
                                            onClearTopics = onClearTopics,
                                            onToggleWorkManagerSync = onToggleWorkManagerSync,
                                            onToggleLiveSyncService = onToggleLiveSyncService,
                                            isNothing = isNothing,
                                            strings = strings
                                        )
                                    }
                                }
                            } else {
                                // Compact Portrait Phone: Full-Fit Marin Dialogue Bubble with ZERO internal card scrolling
                                val marinMinWidth = if (step == 0 || step == 1 || step == 4 || step == 5 || step == 9) 112.dp else 102.dp
                                val marinMaxWidth = if (step == 0 || step == 1 || step == 4 || step == 5 || step == 9) 142.dp else 130.dp

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(controlsScrollState),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    if (step == 0) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(164.dp),
                                            contentAlignment = Alignment.BottomCenter
                                        ) {
                                            HugeMarinGuide(
                                                step = step,
                                                isNothing = isNothing,
                                                strings = strings
                                            )
                                        }

                                        MarinDialogueBubble(
                                            step = step,
                                            isNothing = isNothing,
                                            strings = strings,
                                            showLeftPointer = false
                                        )
                                    } else {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .widthIn(min = marinMinWidth, max = marinMaxWidth)
                                                    .height(210.dp),
                                                contentAlignment = Alignment.BottomCenter
                                            ) {
                                                HugeMarinGuide(
                                                    step = step,
                                                    isNothing = isNothing,
                                                    strings = strings
                                                )
                                            }

                                            Box(
                                                modifier = Modifier.weight(1f),
                                                contentAlignment = Alignment.CenterStart
                                            ) {
                                                MarinDialogueBubble(
                                                    step = step,
                                                    isNothing = isNothing,
                                                    strings = strings
                                                )
                                            }
                                        }
                                    }

                                    StepContentSelector(
                                        step = step,
                                        selectedLanguageOption = selectedLanguageOption,
                                        resolvedLanguage = resolvedLanguage,
                                        currentDesignStyle = currentDesignStyle,
                                        appFontScale = appFontScale,
                                        notificationPreferences = notificationPreferences,
                                        favoriteBroadcasters = favoriteBroadcasters,
                                        userFeedProfile = userFeedProfile,
                                        backgroundSyncPreferences = backgroundSyncPreferences,
                                        hasNotificationPermission = hasNotificationPermission,
                                        isBatteryExempted = isBatteryExempted,
                                        onSelectLanguage = onSelectLanguage,
                                        onRequestNotificationPermission = onRequestNotificationPermission,
                                        onRequestBatteryExemption = onRequestBatteryExemption,
                                        onSendTestNotification = onSendTestNotification,
                                        onToggleFavoriteBroadcaster = onToggleFavoriteBroadcaster,
                                        onSelectDesignStyle = onSelectDesignStyle,
                                        onAppFontScaleChange = onAppFontScaleChange,
                                        onResetAppFontScale = onResetAppFontScale,
                                        onToggleNotification = onToggleNotification,
                                        onSelectCountry = onSelectCountry,
                                        onSelectAlignmentMode = onSelectAlignmentMode,
                                        onToggleParty = onToggleParty,
                                        onSelectSpectrum = onSelectSpectrum,
                                        onToggleAllSides = onToggleAllSides,
                                        onToggleTopic = onToggleTopic,
                                        onSelectAllTopics = onSelectAllTopics,
                                        onClearTopics = onClearTopics,
                                        onToggleWorkManagerSync = onToggleWorkManagerSync,
                                        onToggleLiveSyncService = onToggleLiveSyncService,
                                        isNothing = isNothing,
                                        strings = strings
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // --- Bottom Navigation Actions ---
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (currentStep > 0) {
                            OutlinedButton(
                                onClick = {
                                    hapticEngine?.trigger(HapticCue.UI_NAV)
                                    onPrev()
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 48.dp)
                                    .testTag("setup_prev_button"),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                                shape = RoundedCornerShape(if (isNothing) 2.dp else 20.dp)
                            ) {
                                Text(
                                    text = if (isNothing) strings.backCapsNothing else strings.backMaterial,
                                    style = MaterialTheme.typography.labelMedium,
                                    maxLines = 2,
                                    textAlign = TextAlign.Center,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Button(
                            onClick = {
                                hapticEngine?.trigger(HapticCue.UI_NAV)
                                onNext()
                            },
                            modifier = Modifier
                                .weight(if (currentStep > 0) 1.85f else 1f)
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("setup_next_button"),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            shape = RoundedCornerShape(if (isNothing) 2.dp else 20.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            val nextLabel = (if (isNothing) strings.nextButtonsNothing else strings.nextButtonsMaterial)
                                .getOrElse(currentStep) {
                                    if (isNothing) strings.nextButtonsNothing.last() else strings.nextButtonsMaterial.last()
                                }
                            Text(
                                text = nextLabel,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 2,
                                textAlign = TextAlign.Center,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    }

                    MaterialYouForegroundShapesOverlay(compact = true)
                }
            }
        }
    }
}

// -------------------------------------------------------------------------
// HUGE MARIN CHARACTER STANDING BESIDE THE TUTORIAL CARDS
// -------------------------------------------------------------------------

@Composable
private fun HugeMarinGuide(
    step: Int,
    isNothing: Boolean,
    strings: AppText
) {
    val drawableRes = when (step) {
        0 -> R.drawable.marin_language_card // Marin holding up the language card
        1 -> R.drawable.marin_step1 // Full body standing waving in denim jacket
        2 -> R.drawable.marin_step3 // Full body school uniform wink & peace sign
        3 -> R.drawable.marin_step2 // Overshoulder sweater Marin asking for notifications
        4 -> R.drawable.marin_privacy // Marin Zero-Data Privacy Shield cutout
        5 -> R.drawable.marin_step4 // Dark knit sweater laughing (3-Source Audit)
        6 -> R.drawable.marin_personalize // School uniform Marin explaining My Feed Crown & Planet World
        7 -> R.drawable.marin_racing_categories // Racing Queen Marin hyping fast cars, tech, sports, AI & categories
        8 -> R.drawable.marin_background_sync // Knit-sweater pointing Marin explaining Background Sync
        else -> R.drawable.marin_step5 // Radiant close-up smile
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        // Unconstrained large character illustration
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.BottomCenter
        ) {
            ExpressiveMarinStageBackdrop(step = step)
            Image(
                painter = painterResource(id = drawableRes),
                contentDescription = if (isNothing) strings.marinGuideNothing else strings.marinGuideMaterial,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("marin_guide_image_step_$step"),
                contentScale = ContentScale.Fit,
                colorFilter = marinColorFilter(isNothing)
            )
        }

        Spacer(modifier = Modifier.height(2.dp))

        // Grounding pedestal / status indicator below feet
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(if (isNothing) 1.dp else 8.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                .padding(horizontal = 6.dp, vertical = 3.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(5.dp)
                        .clip(CircleShape)
                        .background(if (isNothing) SignalRed else MaterialTheme.colorScheme.primary)
                )
                Text(
                    text = if (isNothing) strings.marinNameNothing else strings.marinNameMaterial,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
            }
            Text(
                text = "${step + 1}/10",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 9.sp
            )
        }
    }
}

// -------------------------------------------------------------------------
// DIALOGUE BUBBLE WITH SPEECH POINTER POINTING TO MARIN (ZERO SCROLL / FULL FIT)
// -------------------------------------------------------------------------

@Composable
private fun MarinDialogueBubble(
    step: Int,
    isNothing: Boolean,
    strings: AppText,
    showLeftPointer: Boolean = true
) {
    val dialogue = strings.tutorialDialogues.getOrElse(step) { strings.tutorialDialogues.last() }

    val bubbleBg = if (isNothing) {
        MaterialTheme.colorScheme.surfaceContainerHigh
    } else {
        MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.86f)
    }
    val bubbleBorder = if (isNothing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        if (showLeftPointer) {
            val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
            // Speech Bubble Triangular Pointer pointing directly toward Marin
            Canvas(
                modifier = Modifier
                    .width(10.dp)
                    .height(26.dp)
                    .padding(top = 10.dp)
            ) {
                val path = Path().apply {
                    if (isRtl) {
                        moveTo(0f, 0f)
                        lineTo(size.width, size.height / 2f)
                        lineTo(0f, size.height)
                    } else {
                        moveTo(size.width, 0f)
                        lineTo(0f, size.height / 2f)
                        lineTo(size.width, size.height)
                    }
                    close()
                }
                drawPath(path = path, color = bubbleBg)
            }
        }

        // Dialogue Bubble Body — Expands naturally to fit 100% of text with zero scrolling
        Surface(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(if (isNothing) 4.dp else 16.dp))
                .border(
                    1.dp,
                    bubbleBorder,
                    RoundedCornerShape(if (isNothing) 4.dp else 16.dp)
                )
                .testTag("marin_dialogue_bubble"),
            color = bubbleBg
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "💬",
                            fontSize = 10.sp
                        )
                        Text(
                            text = if (isNothing) strings.marinGuideNothing else strings.marinGuideMaterial,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    if (isNothing) {
                        Box(
                            modifier = Modifier
                                .size(5.dp)
                                .clip(CircleShape)
                                .background(SignalRed)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = dialogue,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 11.5.sp,
                    lineHeight = 16.sp,
                    modifier = Modifier.testTag("marin_dialogue_text_step_$step")
                )
            }
        }
    }
}

// -------------------------------------------------------------------------
// STEP CONTENT SELECTOR
// -------------------------------------------------------------------------

@Composable
private fun StepContentSelector(
    step: Int,
    selectedLanguageOption: AppLanguageOption,
    resolvedLanguage: AppLanguageOption,
    currentDesignStyle: DesignStyle,
    appFontScale: Float,
    notificationPreferences: NotificationPreferences,
    favoriteBroadcasters: Set<String>,
    userFeedProfile: UserFeedProfile,
    backgroundSyncPreferences: BackgroundSyncPreferences,
    hasNotificationPermission: Boolean,
    isBatteryExempted: Boolean,
    onSelectLanguage: (AppLanguageOption) -> Unit,
    onRequestNotificationPermission: () -> Unit,
    onRequestBatteryExemption: () -> Unit,
    onSendTestNotification: () -> Unit,
    onToggleFavoriteBroadcaster: (String) -> Unit,
    onSelectDesignStyle: (DesignStyle) -> Unit,
    onAppFontScaleChange: (Float) -> Unit,
    onResetAppFontScale: () -> Unit,
    onToggleNotification: (String) -> Unit,
    onSelectCountry: (String) -> Unit,
    onSelectAlignmentMode: (AlignmentMode) -> Unit,
    onToggleParty: (String) -> Unit,
    onSelectSpectrum: (String) -> Unit,
    onToggleAllSides: () -> Unit,
    onToggleTopic: (String) -> Unit,
    onSelectAllTopics: () -> Unit,
    onClearTopics: () -> Unit,
    onToggleWorkManagerSync: () -> Unit,
    onToggleLiveSyncService: () -> Unit,
    isNothing: Boolean,
    strings: AppText
) {
    when (step) {
        0 -> StepLanguageSelection(
            selectedLanguageOption = selectedLanguageOption,
            resolvedLanguage = resolvedLanguage,
            onSelectLanguage = onSelectLanguage,
            isNothing = isNothing,
            strings = strings
        )
        1 -> StepSelectOperatingSystem(
            currentDesignStyle = currentDesignStyle,
            appFontScale = appFontScale,
            onSelectDesignStyle = onSelectDesignStyle,
            onAppFontScaleChange = onAppFontScaleChange,
            onResetAppFontScale = onResetAppFontScale,
            strings = strings
        )
        2 -> StepSelectBroadcasters(
            favoriteBroadcasters = favoriteBroadcasters,
            onToggleFavoriteBroadcaster = onToggleFavoriteBroadcaster,
            isNothing = isNothing,
            strings = strings
        )
        3 -> StepNotificationPreferences(
            notificationPreferences = notificationPreferences,
            hasNotificationPermission = hasNotificationPermission,
            onRequestNotificationPermission = onRequestNotificationPermission,
            onSendTestNotification = onSendTestNotification,
            onToggleNotification = onToggleNotification,
            isNothing = isNothing,
            strings = strings
        )
        4 -> StepZeroDataPrivacy(
            isNothing = isNothing,
            strings = strings
        )
        5 -> StepTriSourceVerification(strings = strings)
        6 -> FeedPersonalizationEditor(
            profile = userFeedProfile,
            isNothing = isNothing,
            compact = true,
            showTopics = false,
            onSelectCountry = onSelectCountry,
            onSelectAlignmentMode = onSelectAlignmentMode,
            onToggleParty = onToggleParty,
            onSelectSpectrum = onSelectSpectrum,
            onToggleAllSides = onToggleAllSides,
            onToggleTopic = onToggleTopic
        )
        7 -> StepChooseNewsCategories(
            profile = userFeedProfile,
            isNothing = isNothing,
            onToggleTopic = onToggleTopic,
            onSelectAllTopics = onSelectAllTopics,
            onClearTopics = onClearTopics
        )
        8 -> BackgroundSyncControlPanel(
            syncPrefs = backgroundSyncPreferences,
            hasNotificationPermission = hasNotificationPermission,
            isBatteryExempted = isBatteryExempted,
            isNothing = isNothing,
            compact = true,
            onToggleWorkManager = onToggleWorkManagerSync,
            onToggleLiveService = onToggleLiveSyncService,
            onRequestNotificationPermission = onRequestNotificationPermission,
            onRequestBatteryExemption = onRequestBatteryExemption
        )
        9 -> StepSetupSummary(
            selectedLanguageOption = selectedLanguageOption,
            resolvedLanguage = resolvedLanguage,
            currentDesignStyle = currentDesignStyle,
            appFontScale = appFontScale,
            notificationPreferences = notificationPreferences,
            favoriteCount = favoriteBroadcasters.size,
            userFeedProfile = userFeedProfile,
            backgroundSyncPreferences = backgroundSyncPreferences,
            isNothing = isNothing,
            strings = strings
        )
    }
}

// -------------------------------------------------------------------------
// STEP 0: INTERACTIVE MARIN LANGUAGE CARD (DEVICE AUTO + 6 LANGUAGES / 7 VARIANTS)
// -------------------------------------------------------------------------

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StepLanguageSelection(
    selectedLanguageOption: AppLanguageOption,
    resolvedLanguage: AppLanguageOption,
    onSelectLanguage: (AppLanguageOption) -> Unit,
    isNothing: Boolean,
    strings: AppText
) {
    val hapticEngine = LocalHapticEngine.current
    val systemResolved = remember(Locale.getDefault().toLanguageTag()) {
        AppLanguageManager.resolveFromLocale(Locale.getDefault())
    }
    val cardShape = RoundedCornerShape(if (isNothing) 4.dp else 16.dp)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("setup_language_card"),
        shape = cardShape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            if (isNothing) SignalRed.copy(alpha = 0.78f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isNothing) strings.chooseLanguageNothing else strings.chooseLanguageMaterial,
                    style = MaterialTheme.typography.labelSmall,
                    color = SignalRed,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(if (isNothing) 2.dp else 999.dp))
                        .background(if (isNothing) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primaryContainer)
                        .padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = AppLanguageManager.localizedTagLabel(resolvedLanguage),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isNothing) SignalRed else MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.sp
                    )
                }
            }

            // Auto Match Device Default Row (>= 48dp touch target)
            val isAuto = selectedLanguageOption == AppLanguageOption.SYSTEM
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
                    .clip(RoundedCornerShape(if (isNothing) 4.dp else 12.dp))
                    .clickable {
                        hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                        onSelectLanguage(AppLanguageOption.SYSTEM)
                    }
                    .testTag("setup_language_auto"),
                shape = RoundedCornerShape(if (isNothing) 4.dp else 12.dp),
                color = if (isAuto) {
                    if (isNothing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surface
                },
                border = androidx.compose.foundation.BorderStroke(
                    if (isAuto) 1.5.dp else 1.dp,
                    if (isAuto) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 6.dp)) {
                        Text(
                            text = if (isNothing) strings.languageAutoTitleNothing else strings.languageAutoTitleMaterial,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isAuto) {
                                if (isNothing) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            },
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = strings.languageAutoDescFmt.format(AppLanguageManager.localizedTagLabel(systemResolved)),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isAuto) {
                                if (isNothing) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            } else {
                                MaterialTheme.colorScheme.secondary
                            },
                            fontSize = 10.sp
                        )
                    }
                    if (isAuto) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(SignalRed)
                                .padding(horizontal = 7.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = strings.activeCheckCaps,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // All 7 Explicit Language Variant Chips (>= 48dp min height)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                AppLanguageOption.selectableLanguages.forEach { langOption ->
                    val selected = selectedLanguageOption == langOption ||
                        (selectedLanguageOption == AppLanguageOption.SYSTEM && resolvedLanguage == langOption)
                    val chipShape = RoundedCornerShape(if (isNothing) 3.dp else 12.dp)
                    Row(
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .clip(chipShape)
                            .background(
                                if (selected) {
                                    if (isNothing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.surface
                                }
                            )
                            .border(
                                width = if (selected) 1.5.dp else 1.dp,
                                color = if (selected) {
                                    if (selectedLanguageOption == langOption) SignalRed else MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                },
                                shape = chipShape
                            )
                            .clickable {
                                hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                                onSelectLanguage(langOption)
                            }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .testTag("setup_language_${langOption.storageKey.lowercase()}"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = if (selected) "✓ ${langOption.endonym}" else langOption.endonym,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) {
                                if (isNothing) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }
            }

            Text(
                text = strings.languageManualNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
        }
    }
}

// -------------------------------------------------------------------------
// STEP 1: OS CHOOSER CARDS + ACCESSIBILITY TEXT SIZE
// -------------------------------------------------------------------------

@Composable
private fun StepSelectOperatingSystem(
    currentDesignStyle: DesignStyle,
    appFontScale: Float,
    onSelectDesignStyle: (DesignStyle) -> Unit,
    onAppFontScaleChange: (Float) -> Unit,
    onResetAppFontScale: () -> Unit,
    strings: AppText
) {
    val isNothingActive = currentDesignStyle == DesignStyle.NOTHING_OS
    val isMaterialYouActive = currentDesignStyle == DesignStyle.MATERIAL_YOU
    val hapticEngine = LocalHapticEngine.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = strings.chooseEngineHeader,
            style = MaterialTheme.typography.labelSmall,
            color = SignalRed,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp
        )

        // CARD 1: NOTHING OS
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(4.dp))
                .border(
                    width = if (isNothingActive) 2.dp else 1.dp,
                    color = if (isNothingActive) Color.White else Color(0xFF2A2A2A),
                    shape = RoundedCornerShape(4.dp)
                )
                .clickable {
                    hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                    onSelectDesignStyle(DesignStyle.NOTHING_OS)
                }
                .testTag("setup_choose_nothing_os"),
            color = Color(0xFF0D0D0D)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(SignalRed)
                        )
                        Text(
                            text = strings.nothingOsTitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(if (isNothingActive) Color.White else Color(0xFF1E1E1E))
                            .padding(horizontal = 7.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (isNothingActive) strings.activeCheckCaps else strings.selectCaps,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isNothingActive) Color.Black else Color(0xFFAAAAAA),
                            fontSize = 9.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = strings.nothingCardTutorialDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFAAAAAA),
                    fontSize = 10.sp
                )
            }
        }

        // CARD 2: MATERIAL YOU
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .border(
                    width = if (isMaterialYouActive) 2.dp else 1.dp,
                    color = if (isMaterialYouActive) Color(0xFF6750A4) else MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(14.dp)
                )
                .clickable {
                    hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                    onSelectDesignStyle(DesignStyle.MATERIAL_YOU)
                }
                .testTag("setup_choose_material_you"),
            color = Color(0xFFF3EDF7)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF6750A4))
                        )
                        Text(
                            text = strings.materialYouTitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF1D1B20),
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                        if (isMaterialYouActive) {
                            ExpressiveShapeCluster()
                        }
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(if (isMaterialYouActive) Color(0xFF6750A4) else Color(0xFFE8DEF8))
                            .padding(horizontal = 7.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (isMaterialYouActive) strings.activeCheckCaps else strings.selectCaps,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isMaterialYouActive) Color.White else Color(0xFF49454F),
                            fontSize = 9.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = strings.materialCardTutorialDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF49454F),
                    fontSize = 10.sp
                )
            }
        }

        // Accessibility Text Size Slider directly inside Step 1
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("tutorial_accessibility_text_size_card"),
            shape = RoundedCornerShape(if (isNothingActive) 4.dp else 14.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                if (isNothingActive) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant
            )
        ) {
            AccessibilityTextScaleControl(
                appFontScale = appFontScale,
                isNothing = isNothingActive,
                compact = true,
                showPreview = false,
                onFontScaleChange = onAppFontScaleChange,
                onResetFontScale = onResetAppFontScale,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}

// -------------------------------------------------------------------------
// STEP 2: PIN FAVORITE BROADCASTERS
// -------------------------------------------------------------------------

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StepSelectBroadcasters(
    favoriteBroadcasters: Set<String>,
    onToggleFavoriteBroadcaster: (String) -> Unit,
    isNothing: Boolean,
    strings: AppText
) {
    val topOutlets = listOf(
        "cnn_int", "bbc_news", "sky_news", "al_jazeera_en", "france_24",
        "dw", "rt_int", "cgtn", "nhk_world", "euronews", "africanews",
        "bloomberg", "cnbc", "fox_news", "msnbc", "reuters", "cna", "cbc_news",
        "abc_news", "nbc_news", "cbs_news", "the_guardian", "ndtv", "trt_world", "un_news"
    )

    val hapticEngine = LocalHapticEngine.current
    val broadcasters = topOutlets.mapNotNull { id ->
        BroadcasterRegistry.allBroadcasters.find { it.id == id }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.globalBroadcastersHeader,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            )
            Text(
                text = strings.pinnedCountFmt.format(favoriteBroadcasters.size),
                style = MaterialTheme.typography.labelSmall,
                color = SignalRed,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            broadcasters.forEach { b ->
                val isPinned = favoriteBroadcasters.contains(b.id)
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(if (isNothing) 2.dp else 12.dp))
                        .background(
                            if (isPinned) {
                                if (isNothing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
                            } else {
                                if (isNothing) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.surface
                            }
                        )
                        .border(
                            1.dp,
                            if (isPinned) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                if (isNothing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant
                            },
                            RoundedCornerShape(if (isNothing) 2.dp else 12.dp)
                        )
                        .clickable {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            onToggleFavoriteBroadcaster(b.id)
                        }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                        .testTag("setup_pin_broadcaster_${b.id}"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    NewsChannelLogoBadge(
                        channelId = b.id,
                        shortCode = b.shortCode,
                        badgeColorHex = b.badgeColorHex
                    )

                    Text(
                        text = b.name,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        color = if (isPinned) {
                            if (isNothing) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                    )

                    Icon(
                        imageVector = if (isPinned) Icons.Outlined.Star else Icons.Outlined.StarOutline,
                        contentDescription = strings.pinnedBadge,
                        tint = if (isPinned) SignalRed else MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }
    }
}

// -------------------------------------------------------------------------
// STEP 3: CONFIGURE NOTIFICATIONS
// -------------------------------------------------------------------------

@Composable
private fun StepNotificationPreferences(
    notificationPreferences: NotificationPreferences,
    hasNotificationPermission: Boolean,
    onRequestNotificationPermission: () -> Unit,
    onSendTestNotification: () -> Unit,
    onToggleNotification: (String) -> Unit,
    isNothing: Boolean,
    strings: AppText
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = strings.breakingChannelsHeader,
            style = MaterialTheme.typography.labelSmall,
            color = SignalRed,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp
        )

        DeviceNotificationAccessBanner(
            hasPermission = hasNotificationPermission,
            isNothing = isNothing,
            onRequestPermission = onRequestNotificationPermission,
            onSendTestNotification = onSendTestNotification
        )

        NotificationRowItem(
            title = strings.notifNaturalTitle,
            description = strings.notifNaturalDesc,
            icon = Icons.Outlined.Tsunami,
            checked = notificationPreferences.naturalDisasters,
            onCheckedChange = { onToggleNotification("natural_disasters") },
            isNothing = isNothing,
            testTag = "setup_notif_disasters"
        )

        NotificationRowItem(
            title = strings.notifHumanitarianTitle,
            description = strings.notifHumanitarianDesc,
            icon = Icons.Outlined.Security,
            checked = notificationPreferences.humanitarianCrisis,
            onCheckedChange = { onToggleNotification("humanitarian_crisis") },
            isNothing = isNothing,
            testTag = "setup_notif_humanitarian"
        )

        NotificationRowItem(
            title = strings.notifHealthTitle,
            description = strings.notifHealthDesc,
            icon = Icons.Outlined.HealthAndSafety,
            checked = notificationPreferences.healthPandemic,
            onCheckedChange = { onToggleNotification("health_pandemic") },
            isNothing = isNothing,
            testTag = "setup_notif_health"
        )

        NotificationRowItem(
            title = strings.notifScienceTitle,
            description = strings.notifScienceDesc,
            icon = Icons.Outlined.Science,
            checked = notificationPreferences.scienceClimate,
            onCheckedChange = { onToggleNotification("science_climate") },
            isNothing = isNothing,
            testTag = "setup_notif_science"
        )

        NotificationRowItem(
            title = strings.notifEconomyTitle,
            description = strings.notifEconomyDesc,
            icon = Icons.Outlined.ElectricBolt,
            checked = notificationPreferences.economyEnergy,
            onCheckedChange = { onToggleNotification("economy_energy") },
            isNothing = isNothing,
            testTag = "setup_notif_economy"
        )
    }
}

@Composable
private fun NotificationRowItem(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    checked: Boolean,
    onCheckedChange: () -> Unit,
    isNothing: Boolean,
    testTag: String
) {
    val hapticEngine = LocalHapticEngine.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(if (isNothing) 4.dp else 12.dp))
            .background(if (isNothing) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.surface)
            .border(
                1.dp,
                if (checked) {
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
                } else {
                    if (isNothing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant
                },
                RoundedCornerShape(if (isNothing) 4.dp else 12.dp)
            )
            .clickable {
                hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                onCheckedChange()
            }
            .padding(horizontal = 7.dp, vertical = 4.dp)
            .testTag(testTag),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = if (checked) SignalRed else MaterialTheme.colorScheme.secondary,
            modifier = Modifier
                .size(16.dp)
                .padding(end = 3.dp)
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.5.sp,
                fontWeight = FontWeight.Bold,
                color = if (checked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.secondary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 8.5.sp,
                lineHeight = 10.5.sp
            )
        }

        Spacer(modifier = Modifier.width(4.dp))

        if (isNothing) {
            MechanicalSwitch(
                checked = checked,
                onCheckedChange = { onCheckedChange() }
            )
        } else {
            Switch(
                checked = checked,
                onCheckedChange = {
                    hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                    onCheckedChange()
                },
                modifier = Modifier.scale(0.82f),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                    checkedTrackColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    }
}

// -------------------------------------------------------------------------
// STEP 4: ZERO-DATA PRIVACY PLEDGE
// -------------------------------------------------------------------------

@Composable
private fun StepZeroDataPrivacy(
    isNothing: Boolean,
    strings: AppText
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = if (isNothing) strings.privacyStepHeaderNothing else strings.privacyStepHeaderMaterial,
            style = MaterialTheme.typography.labelSmall,
            color = SignalRed,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp
        )

        MarinPrivacyStatementCard(
            isNothing = isNothing,
            compact = false
        )

        Text(
            text = strings.privacyStepBullets,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 10.sp,
            lineHeight = 14.sp
        )
    }
}

// -------------------------------------------------------------------------
// STEP 5: 3-SOURCE AUDITING
// -------------------------------------------------------------------------

@Composable
private fun StepTriSourceVerification(strings: AppText) {
    val isNothing = LocalDesignStyle.current == DesignStyle.NOTHING_OS
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 76.dp)
                .clip(RoundedCornerShape(if (isNothing) 4.dp else 16.dp))
                .background(if (isNothing) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.surface)
                .border(
                    1.dp,
                    if (isNothing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant,
                    RoundedCornerShape(if (isNothing) 4.dp else 16.dp)
                )
                .padding(vertical = 8.dp, horizontal = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedTriSourceGraphic(consensusLabel = strings.triSourceConsensus)
        }

        Text(
            text = strings.triSourceHeader,
            style = MaterialTheme.typography.labelSmall,
            color = SignalRed,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp
        )

        Text(
            text = strings.triSourceBullets,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 10.sp,
            lineHeight = 14.sp
        )
    }
}

// -------------------------------------------------------------------------
// STEP 9: SUMMARY & GITHUB REPOSITORY LINK
// -------------------------------------------------------------------------

@Composable
private fun StepSetupSummary(
    selectedLanguageOption: AppLanguageOption,
    resolvedLanguage: AppLanguageOption,
    currentDesignStyle: DesignStyle,
    appFontScale: Float,
    notificationPreferences: NotificationPreferences,
    favoriteCount: Int,
    userFeedProfile: UserFeedProfile,
    backgroundSyncPreferences: BackgroundSyncPreferences,
    isNothing: Boolean,
    strings: AppText
) {
    val context = LocalContext.current
    val hapticEngine = LocalHapticEngine.current
    val rawCountry = PersonalizationCatalog.findCountry(userFeedProfile.countryCode)
    val countryName = strings.countryName(rawCountry.code, rawCountry.name)
    val alignmentLabel = when (userFeedProfile.alignmentMode) {
        AlignmentMode.PARTIES -> strings.partiesCountFmt.format(userFeedProfile.selectedParties.size)
        AlignmentMode.SPECTRUM -> strings.spectrumLabel(userFeedProfile.selectedSpectrum, userFeedProfile.selectedSpectrum).uppercase()
        AlignmentMode.NON_PARTISAN -> strings.nonPartisanBadge
    }
    val textSizePercent = (appFontScale * 100f).roundToInt().coerceIn(100, 150)
    val langSummaryText = if (selectedLanguageOption == AppLanguageOption.SYSTEM) {
        strings.languageDetectedChipFmt.format(AppLanguageManager.localizedTagLabel(resolvedLanguage))
    } else {
        AppLanguageManager.localizedTagLabel(resolvedLanguage)
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Summary details card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(if (isNothing) 4.dp else 14.dp))
                .background(if (isNothing) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.surface)
                .border(
                    1.dp,
                    if (isNothing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant,
                    RoundedCornerShape(if (isNothing) 4.dp else 14.dp)
                )
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = strings.summaryLanguageLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 9.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = langSummaryText,
                    style = MaterialTheme.typography.labelSmall,
                    color = SignalRed,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    textAlign = TextAlign.End
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = strings.summaryEngineLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 9.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = if (currentDesignStyle == DesignStyle.NOTHING_OS) "NOTHING OS" else "MATERIAL YOU",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    textAlign = TextAlign.End
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = strings.summaryCountryLensLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 9.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "$countryName • $alignmentLabel",
                    style = MaterialTheme.typography.labelSmall,
                    color = SignalRed,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    textAlign = TextAlign.End
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = strings.summaryTopicsPinnedLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 9.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = strings.summaryTopicsFmt.format(userFeedProfile.selectedTopics.size, favoriteCount),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    textAlign = TextAlign.End
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = strings.summaryTextSizeLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 9.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "$textSizePercent%",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (textSizePercent > 100) SignalRed else MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    textAlign = TextAlign.End
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = strings.summaryBgAlertsLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 9.sp,
                    modifier = Modifier.weight(1f)
                )
                val enabledCount = listOf(
                    notificationPreferences.naturalDisasters,
                    notificationPreferences.humanitarianCrisis,
                    notificationPreferences.healthPandemic,
                    notificationPreferences.scienceClimate,
                    notificationPreferences.economyEnergy
                ).count { it }
                val bgLabel = when {
                    backgroundSyncPreferences.liveServiceEnabled -> strings.summaryBgLive
                    backgroundSyncPreferences.workManagerEnabled -> strings.summaryBgWorkmgr
                    else -> strings.summaryBgManual
                }
                Text(
                    text = strings.summaryAlertsFmt.format(enabledCount, bgLabel),
                    style = MaterialTheme.typography.labelSmall,
                    color = SignalRed,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    textAlign = TextAlign.End
                )
            }
        }

        // GitHub Repository Link Button
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 48.dp)
                .clip(RoundedCornerShape(if (isNothing) 4.dp else 14.dp))
                .clickable {
                    hapticEngine?.trigger(HapticCue.UI_TAP)
                    openGitHubRepository(context)
                }
                .testTag("setup_github_repo_button"),
            shape = RoundedCornerShape(if (isNothing) 4.dp else 14.dp),
            color = if (isNothing) MaterialTheme.colorScheme.surfaceContainerHigh else MaterialTheme.colorScheme.secondaryContainer,
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                if (isNothing) SignalRed.copy(alpha = 0.7f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Code,
                        contentDescription = strings.summaryGithubMaterial,
                        tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.size(18.dp)
                    )
                    Column {
                        Text(
                            text = if (isNothing) strings.summaryGithubNothing else strings.summaryGithubMaterial,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isNothing) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSecondaryContainer,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                        Text(
                            text = "DemonCodes-tech/Newsthing",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isNothing) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                            fontSize = 9.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                    contentDescription = strings.summaryGithubMaterial,
                    tint = if (isNothing) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

// -------------------------------------------------------------------------
// REUSABLE GRAPHICS & MECHANICAL SWITCH
// -------------------------------------------------------------------------

@Composable
private fun AnimatedTriSourceGraphic(consensusLabel: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "tri_anim")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing), RepeatMode.Reverse),
        label = "tri_pulse"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            listOf("UN OCHA", "REUTERS", "WHO").forEach { name ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(3.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                        .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = pulse), RoundedCornerShape(3.dp))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "✓ $name",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 8.sp
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(5.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(SignalRed)
                .padding(horizontal = 7.dp, vertical = 2.dp)
        ) {
            Text(
                text = consensusLabel,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                fontSize = 8.sp
            )
        }
    }
}

@Composable
fun MechanicalSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val isNothing = LocalDesignStyle.current == DesignStyle.NOTHING_OS
    val hapticEngine = LocalHapticEngine.current

    Box(
        modifier = modifier
            .width(38.dp)
            .height(20.dp)
            .clip(RoundedCornerShape(if (isNothing) 2.dp else 12.dp))
            .background(
                if (checked) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                }
            )
            .border(
                1.dp,
                if (checked) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outline
                },
                RoundedCornerShape(if (isNothing) 2.dp else 12.dp)
            )
            .clickable {
                hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                onCheckedChange(!checked)
            }
            .padding(2.dp),
        contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .size(width = 14.dp, height = 14.dp)
                .clip(RoundedCornerShape(if (isNothing) 1.dp else 10.dp))
                .background(
                    if (checked) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Box(
                    modifier = Modifier
                        .size(3.dp)
                        .clip(CircleShape)
                        .background(if (isNothing) SignalRed else MaterialTheme.colorScheme.primary)
                )
            }
        }
    }
}
