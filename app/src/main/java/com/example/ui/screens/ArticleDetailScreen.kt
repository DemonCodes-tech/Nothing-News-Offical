package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.NewsArticle
import com.example.ui.components.AssignFolderDialog
import com.example.ui.components.DiscrepancyCallout
import com.example.ui.components.EngineStatusBadge
import com.example.ui.components.ExpressiveAnimatedShapeBadge
import com.example.ui.components.ExpressiveShapeKind
import com.example.ui.components.FactualityBadge
import com.example.ui.components.NewsChannelLogoBadge
import com.example.ui.components.NewsImageViewer
import com.example.ui.components.NothingCard
import com.example.ui.components.SaveQuoteHighlightDialog
import com.example.ui.components.SegmentedProgressBar
import com.example.ui.components.SourceAuditCard
import com.example.ui.components.SquiggleProgressBar
import com.example.ui.theme.DesignStyle
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalDesignStyle
import com.example.ui.theme.LocalDeviceProfile
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.SignalRed
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.NewsViewModel
import com.example.ui.viewmodel.ReaderTextScale
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage

@Composable
fun ArticleDetailScreen(
    article: NewsArticle,
    viewModel: NewsViewModel,
    modifier: Modifier = Modifier,
    isTwoPane: Boolean = false
) {
    val readerTextScale by viewModel.readerTextScale.collectAsStateWithLifecycle()
    val isUpdatingArticle by viewModel.isUpdatingArticle.collectAsStateWithLifecycle()
    val articleUpdateStatus by viewModel.articleUpdateStatus.collectAsStateWithLifecycle()
    val availableFolders by viewModel.availableFolders.collectAsStateWithLifecycle()

    if (!isTwoPane) {
        BackHandler {
            viewModel.navigateTo(AppScreen.FEED)
        }
    }

    ArticleDetailContent(
        article = article,
        onBack = if (!isTwoPane) { { viewModel.navigateTo(AppScreen.FEED) } } else null,
        onToggleSave = { viewModel.toggleSaveCurrentArticle(article) },
        onUpdateProgress = { progress -> viewModel.updateReadingProgress(article.id, progress) },
        modifier = modifier,
        readerTextScale = readerTextScale,
        onCycleTextScale = { viewModel.cycleReaderTextScale() },
        isUpdatingArticle = isUpdatingArticle,
        articleUpdateStatus = articleUpdateStatus,
        onUpdateArticle = { viewModel.refreshActiveArticle(force = true) },
        onListenArticle = { viewModel.playArticle(article) },
        onOpenAiAssistant = { viewModel.openStoryAiAssistant(article) },
        onSaveHighlight = { quote, note -> viewModel.addHighlight(article, quote, note) },
        availableFolders = availableFolders,
        onAssignFolder = { folder -> viewModel.assignArticleFolder(article, folder) },
        bottomContentPadding = 104.dp
    )
}

@Composable
fun ArticleDetailContent(
    article: NewsArticle,
    onBack: (() -> Unit)?,
    onToggleSave: () -> Unit,
    onUpdateProgress: (Float) -> Unit,
    modifier: Modifier = Modifier,
    readerTextScale: ReaderTextScale = ReaderTextScale.STANDARD,
    onCycleTextScale: (() -> Unit)? = null,
    isUpdatingArticle: Boolean = false,
    articleUpdateStatus: String? = null,
    onUpdateArticle: (() -> Unit)? = null,
    onListenArticle: (() -> Unit)? = null,
    onOpenAiAssistant: (() -> Unit)? = null,
    onSaveHighlight: ((quote: String, note: String) -> Unit)? = null,
    availableFolders: List<String> = listOf("General"),
    onAssignFolder: ((String) -> Unit)? = null,
    bottomContentPadding: Dp = 18.dp
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val designStyle = LocalDesignStyle.current
    val deviceProfile = LocalDeviceProfile.current
    val hapticEngine = LocalHapticEngine.current
    val horizontalPad = deviceProfile.contentPadding
    val isNothing = designStyle == DesignStyle.NOTHING_OS
    val strings = AppStrings.of(LocalAppLanguage.current)
    var showQuoteDialog by remember { mutableStateOf(false) }
    var showFolderDialog by remember { mutableStateOf(false) }
    var quoteSavedBanner by remember(article.id) { mutableStateOf(false) }

    val maxScroll = scrollState.maxValue
    val liveScrollProgress = if (maxScroll > 0) {
        (scrollState.value.toFloat() / maxScroll.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val displayProgress = maxOf(article.readingProgress, liveScrollProgress)

    LaunchedEffect(liveScrollProgress) {
        if (article.isSaved && liveScrollProgress > 0.05f && liveScrollProgress > article.readingProgress) {
            onUpdateProgress(liveScrollProgress)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // --- Navigation & Action Bar ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPad, vertical = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBack != null) {
                IconButton(
                    onClick = {
                        hapticEngine?.trigger(HapticCue.UI_NAV)
                        onBack()
                    },
                    modifier = Modifier.testTag("detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = strings.backDesc,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(start = 6.dp)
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
                            kind = ExpressiveShapeKind.SCALLOPED_SQUIRCLE,
                            size = 16.dp,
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
                        text = if (isNothing) strings.readingPaneNothing else strings.verifiedWireMaterial,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (onCycleTextScale != null) {
                    val isScaled = readerTextScale != ReaderTextScale.STANDARD
                    Box(
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .clip(RoundedCornerShape(if (isNothing) 6.dp else 12.dp))
                            .clickable {
                                hapticEngine?.trigger(HapticCue.UI_TAP)
                                onCycleTextScale()
                            }
                            .semantics {
                                contentDescription = strings.readerTextSizeDescFmt.format(readerTextScale.label)
                            }
                            .testTag("detail_text_scale_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(if (isNothing) 4.dp else 10.dp))
                                .background(
                                    if (isScaled) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    }
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isScaled) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.outline
                                    },
                                    shape = RoundedCornerShape(if (isNothing) 4.dp else 10.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 5.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = readerTextScale.shortCode,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isScaled) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    }
                }

                if (onUpdateArticle != null) {
                    val spinTransition = rememberInfiniteTransition(label = "article_update_spin")
                    val spinAngle by spinTransition.animateFloat(
                        initialValue = 0f,
                        targetValue = 360f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(durationMillis = 850, easing = LinearEasing),
                            repeatMode = RepeatMode.Restart
                        ),
                        label = "article_update_icon_angle"
                    )
                    IconButton(
                        onClick = {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            onUpdateArticle()
                        },
                        enabled = !isUpdatingArticle,
                        modifier = Modifier.testTag("detail_update_story_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = if (isUpdatingArticle) strings.updatingStory else strings.refreshDesc,
                            tint = if (isUpdatingArticle) {
                                if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            },
                            modifier = Modifier.graphicsLayer {
                                rotationZ = if (isUpdatingArticle) spinAngle else 0f
                            }
                        )
                    }
                }

                // Share action
                IconButton(
                    onClick = {
                        hapticEngine?.trigger(HapticCue.UI_TAP)
                        val sendIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TITLE, article.title)
                            putExtra(Intent.EXTRA_TEXT, "${article.title}\n\n${article.summary}\n\n[${strings.shareFooter}]")
                            type = "text/plain"
                        }
                        val shareIntent = Intent.createChooser(sendIntent, strings.shareTitle)
                        context.startActivity(shareIntent)
                    },
                    modifier = Modifier.testTag("detail_share_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Share,
                        contentDescription = strings.shareTitle,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                // Bookmark toggle
                IconButton(
                    onClick = {
                        hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                        onToggleSave()
                    },
                    modifier = Modifier.testTag("detail_save_button")
                ) {
                    Icon(
                        imageVector = if (article.isSaved) Icons.Outlined.Check else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (article.isSaved) strings.savedDesc else strings.saveOfflineDesc,
                        tint = if (article.isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // --- Reading Progress: Black-to-Red Dots (Nothing) vs Expressive Squiggle (Material You) ---
        if (isNothing) {
            SegmentedProgressBar(
                progress = displayProgress,
                modifier = Modifier
                    .padding(horizontal = horizontalPad, vertical = 4.dp)
                    .testTag("reader_nothing_dots_progress_bar"),
                totalSegments = 14
            )
        } else {
            SquiggleProgressBar(
                progress = displayProgress,
                scrollPhaseFraction = liveScrollProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = horizontalPad, vertical = 2.dp)
                    .testTag("reader_squiggle_progress_bar"),
                trackHeight = 14.dp,
                waveAmplitude = 3.2.dp,
                wavelength = 22.dp,
                strokeWidth = 3.dp,
                dotRadius = 4.4.dp
            )
        }

        HorizontalDivider(
            modifier = Modifier.padding(top = 4.dp),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline
        )

        // --- Article Reading Content ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = horizontalPad, vertical = 8.dp)
        ) {
            // Category & Sourcing Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    NewsChannelLogoBadge(
                        channelId = article.outletCode ?: article.source,
                        shortCode = article.outletCode ?: article.source.take(4)
                    )
                    val catLabel = strings.categoryLabel(article.category, isNothing)
                    Text(
                        text = if (isNothing) "${article.source.uppercase()} // $catLabel" else "${article.source} • $catLabel",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (article.category == "PALESTINE & GAZA") SignalRed else MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = "${article.timestampString} // ${strings.readMinutesShortFmt.format(article.readTimeMinutes)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(start = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            val headlineBase = if (isNothing) {
                MaterialTheme.typography.headlineLarge
            } else {
                MaterialTheme.typography.headlineMedium
            }
            val scaledHeadlineStyle = headlineBase.copy(
                fontSize = (headlineBase.fontSize.value * readerTextScale.multiplier).sp,
                lineHeight = (headlineBase.lineHeight.value * readerTextScale.multiplier).sp
            )
            val bodyBase = MaterialTheme.typography.bodyLarge
            val scaledBodyStyle = bodyBase.copy(
                fontSize = (bodyBase.fontSize.value * readerTextScale.multiplier).sp,
                lineHeight = (bodyBase.lineHeight.value * readerTextScale.multiplier).sp
            )

            // Headline
            Text(
                text = article.title,
                style = scaledHeadlineStyle,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Factuality & Theme Engine In-App Status Badges
            @OptIn(ExperimentalLayoutApi::class)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                FactualityBadge(
                    factScore = article.factScore,
                    sourcesCount = article.verifiedSources.size.coerceAtLeast(3)
                )
                val readerBadgeLabel = when {
                    isUpdatingArticle -> articleUpdateStatus ?: strings.updatingStory
                    !articleUpdateStatus.isNullOrBlank() -> articleUpdateStatus
                    !article.lastUpdatedString.isNullOrBlank() -> article.lastUpdatedString
                    article.isFullArticleLoaded -> strings.fullStoryReady
                    else -> strings.inAppReader
                }
                EngineStatusBadge(
                    label = readerBadgeLabel,
                    isUpdating = isUpdatingArticle,
                    compact = true,
                    testTag = "detail_engine_status_badge"
                )
            }

            if (onListenArticle != null || onOpenAiAssistant != null || onSaveHighlight != null || onAssignFolder != null) {
                Spacer(modifier = Modifier.height(6.dp))
                val actionShape = RoundedCornerShape(if (isNothing) 4.dp else 14.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (onListenArticle != null) {
                        Row(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(actionShape)
                                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, actionShape)
                                .clickable {
                                    hapticEngine?.trigger(HapticCue.UI_TAP)
                                    onListenArticle()
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("detail_listen_button"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.GraphicEq,
                                contentDescription = strings.listenModeLabel,
                                tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = strings.listenModeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    if (onOpenAiAssistant != null) {
                        Row(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(actionShape)
                                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f))
                                .border(
                                    1.dp,
                                    if (isNothing) SignalRed.copy(alpha = 0.7f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                                    actionShape
                                )
                                .clickable {
                                    hapticEngine?.trigger(HapticCue.UI_TAP)
                                    onOpenAiAssistant()
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("detail_ai_button"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = strings.aiSummaryBtn,
                                tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = strings.aiSummaryBtn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    if (onSaveHighlight != null) {
                        Row(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(actionShape)
                                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, actionShape)
                                .clickable {
                                    hapticEngine?.trigger(HapticCue.UI_TAP)
                                    showQuoteDialog = true
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("detail_quote_button"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FormatQuote,
                                contentDescription = strings.saveQuoteBtn,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (quoteSavedBanner) strings.quoteSavedMsg else strings.saveQuoteBtn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    if (onAssignFolder != null) {
                        val folderLabel = if (article.folderName == "General") strings.folderGeneral else article.folderName
                        Row(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(actionShape)
                                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, actionShape)
                                .clickable {
                                    hapticEngine?.trigger(HapticCue.UI_TAP)
                                    showFolderDialog = true
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("detail_folder_button"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FolderOpen,
                                contentDescription = strings.folderSaveTo,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = folderLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Editorial Image with Dither/Natural Treatment & Real Site Image Loading
            NewsImageViewer(
                imageType = article.imageType,
                caption = article.imageCaption,
                imageUrl = article.imageUrl,
                height = deviceProfile.detailImageHeight,
                showCaption = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Main Text Body (Full Multi-Paragraph In-App Dispatch)
            val paragraphs = article.content
                .split("\n\n")
                .map { it.trim() }
                .filter { it.isNotBlank() }
            if (paragraphs.size <= 1) {
                Text(
                    text = article.content,
                    style = scaledBodyStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = scaledBodyStyle.lineHeight
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    paragraphs.forEach { paragraph ->
                        Text(
                            text = paragraph,
                            style = scaledBodyStyle,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = scaledBodyStyle.lineHeight
                        )
                    }
                }
            }

            // Prominent Inline Discrepancy Callouts (if any)
            if (article.flaggedDiscrepancies.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                article.flaggedDiscrepancies.forEach { discrepancy ->
                    DiscrepancyCallout(
                        discrepancy = discrepancy,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- 3-Source Independent Verification Registry ---
            if (article.verifiedSources.isNotEmpty()) {
                SourceAuditCard(
                    sources = article.verifiedSources,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Key Chronological Facts Card
            NothingCard(
                modifier = Modifier.fillMaxWidth(),
                testTag = "detail_key_facts_card",
                contentPadding = deviceProfile.cardPadding
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (!isNothing) {
                            ExpressiveAnimatedShapeBadge(
                                kind = ExpressiveShapeKind.ORGANIC_FLOWER,
                                size = 18.dp,
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.onTertiaryContainer)
                                )
                            }
                        }
                        Text(
                            text = if (isNothing) strings.chronologicalNothing else strings.chronologicalMaterial,
                            style = if (isNothing) MaterialTheme.typography.labelSmall else MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    article.keyFacts.forEach { fact ->
                        Row(
                            modifier = Modifier.padding(vertical = 2.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = "• ",
                                color = SignalRed,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = fact,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(bottomContentPadding))
        }
    }

    if (onSaveHighlight != null) {
        SaveQuoteHighlightDialog(
            visible = showQuoteDialog,
            article = article,
            isNothing = isNothing,
            onSave = { quote, note ->
                onSaveHighlight(quote, note)
                quoteSavedBanner = true
            },
            onDismiss = { showQuoteDialog = false }
        )
    }

    if (onAssignFolder != null) {
        AssignFolderDialog(
            visible = showFolderDialog,
            currentFolder = article.folderName,
            availableFolders = availableFolders,
            isNothing = isNothing,
            onSelectFolder = onAssignFolder,
            onDismiss = { showFolderDialog = false }
        )
    }
}
