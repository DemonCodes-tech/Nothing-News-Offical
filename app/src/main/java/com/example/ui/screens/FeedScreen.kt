package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Feed
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.RssFeed
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.AlignmentMode
import com.example.data.model.FeedTab
import com.example.data.model.NewsArticle
import com.example.data.model.PersonalizationCatalog
import com.example.data.model.UserFeedProfile
import com.example.ui.components.EngineStatusBadge
import com.example.ui.components.ExpressiveAnimatedShapeBadge
import com.example.ui.components.ExpressiveEmptyStateMotif
import com.example.ui.components.ExpressiveShapeKind
import com.example.ui.components.FactualityBadge
import com.example.ui.components.NewsCategoryPickerDialog
import com.example.ui.components.NewsChannelLogoBadge
import com.example.ui.components.NewsImageViewer
import com.example.ui.components.NewsThingLogoBadge
import com.example.ui.components.NothingCard
import com.example.ui.components.NothingPullToRefreshIndicator
import com.example.ui.components.OutletDirectoryBar
import com.example.ui.theme.DesignStyle
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalDesignStyle
import com.example.ui.theme.LocalDeviceProfile
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.NothingRedTintDark
import com.example.ui.theme.NothingRedTintLight
import com.example.ui.theme.SignalRed
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.NewsViewModel
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(
    viewModel: NewsViewModel,
    articles: List<NewsArticle>,
    isRefreshing: Boolean,
    selectedCategory: String,
    savedCount: Int,
    searchQuery: String,
    isSearching: Boolean,
    modifier: Modifier = Modifier
) {
    var currentTimeString by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        val sdf = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        while (true) {
            currentTimeString = sdf.format(Date())
            delay(1000)
        }
    }

    val designStyle = LocalDesignStyle.current
    val isDark = LocalIsDarkTheme.current
    val isNothing = designStyle == DesignStyle.NOTHING_OS
    val nothingRedTint = if (isDark) NothingRedTintDark else NothingRedTintLight
    val pullToRefreshState = rememberPullToRefreshState()
    val resolvedLanguage = LocalAppLanguage.current
    val strings = AppStrings.of(resolvedLanguage)

    val hourlyCountdown by viewModel.hourlyCountdownSeconds.collectAsStateWithLifecycle()
    val selectedOutlet by viewModel.selectedOutlet.collectAsStateWithLifecycle()
    val activeArticle by viewModel.activeArticle.collectAsStateWithLifecycle()
    val favoriteBroadcasters by viewModel.favoriteBroadcasters.collectAsStateWithLifecycle()
    val activeFeedTab by viewModel.activeFeedTab.collectAsStateWithLifecycle()
    val userFeedProfile by viewModel.userFeedProfile.collectAsStateWithLifecycle()
    val readerTextScale by viewModel.readerTextScale.collectAsStateWithLifecycle()
    val isUpdatingArticle by viewModel.isUpdatingArticle.collectAsStateWithLifecycle()
    val articleUpdateStatus by viewModel.articleUpdateStatus.collectAsStateWithLifecycle()
    val availableFolders by viewModel.availableFolders.collectAsStateWithLifecycle()
    val customFeeds by viewModel.customFeeds.collectAsStateWithLifecycle()
    val mutedSources by viewModel.mutedSources.collectAsStateWithLifecycle()
    val hapticEngine = LocalHapticEngine.current
    val focusManager = LocalFocusManager.current
    var showCategoryPicker by remember { mutableStateOf(false) }
    val hasActiveFilters = selectedCategory != "ALL WIRES" || selectedOutlet != null || searchQuery.isNotBlank()

    val countdownMinutes = hourlyCountdown / 60
    val countdownSeconds = hourlyCountdown % 60
    val countdownFormatted = String.format(Locale.getDefault(), "%02d:%02d", countdownMinutes, countdownSeconds)

    val deviceProfile = LocalDeviceProfile.current
    val horizontalPad = deviceProfile.contentPadding

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 720.dp

        Column(modifier = Modifier.fillMaxSize()) {
            // --- Top Bar ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = horizontalPad, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(if (isNothing) 4.dp else 12.dp))
                        .clickable {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            viewModel.onAppNameTapped()
                        }
                        .padding(vertical = 2.dp, horizontal = 2.dp)
                        .testTag("feed_app_name_button"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    NewsThingLogoBadge(
                        size = 34.dp,
                        testTag = "feed_header_logo"
                    )

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isNothing) strings.feedHeaderNothing else strings.feedHeaderMaterial,
                            style = if (isNothing) MaterialTheme.typography.labelLarge else MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        val headerUpdating = isRefreshing || isUpdatingArticle
                        EngineStatusBadge(
                            label = when {
                                headerUpdating -> if (isNothing) "${strings.updatingWirePrefix} $currentTimeString" else strings.updatingStories
                                isNothing -> strings.liveFullNothingFmt.format(currentTimeString)
                                else -> strings.liveFullMaterial
                            },
                            isUpdating = headerUpdating,
                            compact = true,
                            testTag = "feed_header_engine_badge"
                        )
                    }
                }

                Spacer(modifier = Modifier.width(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Tutorial Replay Button
                    IconButton(
                        onClick = {
                            hapticEngine?.trigger(HapticCue.UI_NAV)
                            viewModel.openTutorial()
                        },
                        modifier = Modifier.testTag("feed_tutorial_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.HelpOutline,
                            contentDescription = strings.tutorialButtonDesc,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(19.dp)
                        )
                    }

                    // Search toggle
                    IconButton(
                        onClick = {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            viewModel.toggleSearch()
                        },
                        modifier = Modifier.testTag("feed_search_button")
                    ) {
                        Icon(
                            imageVector = if (isSearching) Icons.Outlined.Close else Icons.Outlined.Search,
                            contentDescription = strings.searchFeedsDesc,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(19.dp)
                        )
                    }

                    // Saved Archive Button
                    IconButton(
                        onClick = {
                            hapticEngine?.trigger(HapticCue.UI_NAV)
                            viewModel.navigateTo(AppScreen.SAVED)
                        },
                        modifier = Modifier.testTag("feed_saved_button")
                    ) {
                        BadgedBox(
                            badge = {
                                if (savedCount > 0) {
                                    Badge(
                                        containerColor = SignalRed,
                                        contentColor = Color.White
                                    ) {
                                        Text(
                                            text = "$savedCount",
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Bookmarks,
                                contentDescription = strings.savedArchiveDesc,
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }

                    // Settings Button
                    IconButton(
                        onClick = {
                            hapticEngine?.trigger(HapticCue.UI_NAV)
                            viewModel.navigateTo(AppScreen.SETTINGS)
                        },
                        modifier = Modifier.testTag("feed_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Settings,
                            contentDescription = strings.appSettingsDesc,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
            }

            // --- Live Hourly Real Outlets Check Status Bar ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = horizontalPad, vertical = 1.dp)
                    .clip(RoundedCornerShape(if (isNothing) 2.dp else 8.dp))
                    .background(if (isNothing) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.surfaceContainerHigh)
                    .then(
                        if (isNothing) Modifier.border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), RoundedCornerShape(2.dp))
                        else Modifier
                    )
                    .clickable {
                        hapticEngine?.trigger(HapticCue.UI_TAP)
                        viewModel.triggerManualSync()
                    }
                    .padding(horizontal = 8.dp, vertical = 3.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(5.dp)
                            .clip(CircleShape)
                            .background(SignalRed)
                    )
                    Text(
                        text = if (isNothing) strings.outletsSyncInFmt.format(countdownFormatted) else strings.outletsCheckInFmt.format(countdownFormatted),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = if (isNothing) strings.syncNowNothing else strings.syncNowMaterial,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    softWrap = false
                )
            }

            // --- Quick Convenience Bar: Daily Briefing, Listen Queue & Sources ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = horizontalPad, vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val quickShape = RoundedCornerShape(if (isNothing) 4.dp else 14.dp)
                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(quickShape)
                        .background(if (isNothing) nothingRedTint else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f))
                        .border(
                            1.dp,
                            if (isNothing) SignalRed.copy(alpha = 0.8f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                            quickShape
                        )
                        .clickable {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            viewModel.openDailyBriefing()
                        }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("feed_daily_briefing_button"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = strings.dailyBriefingBtn,
                        tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = strings.dailyBriefingBtn,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        softWrap = false
                    )
                }

                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(quickShape)
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, quickShape)
                        .clickable {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            viewModel.playFeedQueue(articles)
                        }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("feed_listen_queue_button"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.GraphicEq,
                        contentDescription = strings.listenToFeed,
                        tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = strings.listenToFeed,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        softWrap = false
                    )
                }

                Row(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(quickShape)
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, quickShape)
                        .clickable {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            viewModel.openManageSourcesDialog()
                        }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("feed_manage_sources_button"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.RssFeed,
                        contentDescription = strings.manageSourcesBtn,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(14.dp)
                    )
                    val extraCount = customFeeds.size + mutedSources.size
                    Text(
                        text = if (extraCount > 0) "${strings.manageSourcesBtn} ($extraCount)" else strings.manageSourcesBtn,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            // --- Search Field (Conditional) ---
            AnimatedVisibility(visible = isSearching) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = horizontalPad, vertical = 4.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { viewModel.setSearchQuery(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("feed_search_input"),
                        placeholder = {
                            Text(
                                text = if (isNothing) strings.searchWiresNothing else strings.searchWiresMaterial,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { viewModel.setSearchQuery("") },
                                    modifier = Modifier.testTag("feed_search_clear_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Close,
                                        contentDescription = strings.clearSearchDesc,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                        textStyle = MaterialTheme.typography.bodyMedium,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        shape = RoundedCornerShape(if (isNothing) 2.dp else 20.dp)
                    )
                }
            }

            // --- Alphabetical Global Broadcasters Directory Bar ---
            OutletDirectoryBar(
                selectedOutlet = selectedOutlet,
                onSelectOutlet = { viewModel.setSelectedOutlet(it) },
                favoriteBroadcasters = favoriteBroadcasters
            )

            // --- Categories Bar ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = horizontalPad, vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val pickerShape = RoundedCornerShape(if (isNothing) 2.dp else 16.dp)
                Row(
                    modifier = Modifier
                        .clip(pickerShape)
                        .background(
                            if (isNothing) nothingRedTint
                            else MaterialTheme.colorScheme.secondaryContainer
                        )
                        .border(
                            width = 1.dp,
                            color = if (isNothing) SignalRed.copy(alpha = 0.85f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                            shape = pickerShape
                        )
                        .clickable {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            showCategoryPicker = true
                        }
                        .padding(horizontal = 9.dp, vertical = 4.dp)
                        .testTag("feed_choose_categories_button"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Tune,
                        contentDescription = strings.chooseCategoriesDesc,
                        tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = if (isNothing) {
                            strings.categoriesBtnNothingFmt.format(userFeedProfile.selectedTopics.size)
                        } else {
                            strings.categoriesBtnMaterialFmt.format(userFeedProfile.selectedTopics.size)
                        },
                        style = if (isNothing) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
                        color = if (isNothing) SignalRed else MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }

                viewModel.categories.forEach { category ->
                    val isSelected = selectedCategory == category
                    val isPalestineGaza = category == "PALESTINE & GAZA"
                    val chipShape = RoundedCornerShape(if (isNothing) 2.dp else 16.dp)

                    Box(
                        modifier = Modifier
                            .testTag("category_chip_${category.lowercase().replace(" ", "_")}")
                            .clip(chipShape)
                            .background(
                                if (isSelected) {
                                    if (isNothing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    if (isNothing) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceContainerHigh
                                }
                            )
                            .then(
                                if (isNothing) {
                                    Modifier.border(
                                        width = 1.dp,
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.primary
                                        } else if (isPalestineGaza) {
                                            SignalRed.copy(alpha = 0.8f)
                                        } else {
                                            MaterialTheme.colorScheme.outline
                                        },
                                        shape = chipShape
                                    )
                                } else Modifier
                            )
                            .clickable {
                                hapticEngine?.trigger(HapticCue.UI_TAP)
                                viewModel.setCategory(category)
                            }
                            .padding(horizontal = 9.dp, vertical = 4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            if (isPalestineGaza) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(if (isSelected && isNothing) MaterialTheme.colorScheme.onPrimary else SignalRed)
                                )
                            }
                            Text(
                                text = strings.categoryLabel(category, isNothing),
                                style = if (isNothing) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium,
                                color = if (isSelected) {
                                    if (isNothing) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    }
                }
            }

            // --- Adaptive Layout (Two-Pane on Wide Screens / Single-Pane on Compact) ---
            if (isWide) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 4.dp)
                ) {
                    // Left Pane: Article List (44% width)
                    Box(
                        modifier = Modifier
                            .weight(0.44f)
                            .fillMaxHeight()
                    ) {
                        PullToRefreshBox(
                            isRefreshing = isRefreshing,
                            onRefresh = { viewModel.refreshFeed() },
                            state = pullToRefreshState,
                            indicator = {
                                NothingPullToRefreshIndicator(
                                    state = pullToRefreshState,
                                    isRefreshing = isRefreshing,
                                    modifier = Modifier.align(Alignment.TopCenter)
                                )
                            },
                            modifier = Modifier.fillMaxSize()
                        ) {
                            FeedArticlesList(
                                articles = articles,
                                selectedCategory = selectedCategory,
                                selectedOutlet = selectedOutlet,
                                searchQuery = searchQuery,
                                hasActiveFilters = hasActiveFilters,
                                activeFeedTab = activeFeedTab,
                                userFeedProfile = userFeedProfile,
                                isNothing = isNothing,
                                onEditFeedProfile = { viewModel.openTutorial(startStep = NewsViewModel.RETURNING_USER_START_STEP) },
                                onResetFilters = { viewModel.resetFeedFilters() },
                                onArticleClick = { article -> viewModel.openArticle(article) },
                                onToggleSave = { article -> viewModel.toggleSaveCurrentArticle(article) },
                                onListenArticle = { article -> viewModel.playArticle(article) },
                                onRefresh = { viewModel.refreshFeed() }
                            )
                        }
                    }

                    // Vertical Divider
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.outline)
                    )

                    // Right Pane: Active Article Detail (56% width)
                    val displayArticle = activeArticle ?: articles.firstOrNull()
                    Box(
                        modifier = Modifier
                            .weight(0.56f)
                            .fillMaxHeight()
                    ) {
                        if (displayArticle != null) {
                            ArticleDetailContent(
                                article = displayArticle,
                                onBack = null,
                                onToggleSave = { viewModel.toggleSaveCurrentArticle(displayArticle) },
                                onUpdateProgress = { progress -> viewModel.updateReadingProgress(displayArticle.id, progress) },
                                readerTextScale = readerTextScale,
                                onCycleTextScale = { viewModel.cycleReaderTextScale() },
                                isUpdatingArticle = isUpdatingArticle,
                                articleUpdateStatus = articleUpdateStatus,
                                onUpdateArticle = { viewModel.refreshArticle(displayArticle, force = true) },
                                onListenArticle = { viewModel.playArticle(displayArticle) },
                                onOpenAiAssistant = { viewModel.openStoryAiAssistant(displayArticle) },
                                onSaveHighlight = { quote, note -> viewModel.addHighlight(displayArticle, quote, note) },
                                availableFolders = availableFolders,
                                onAssignFolder = { folder -> viewModel.assignArticleFolder(displayArticle, folder) },
                                bottomContentPadding = 110.dp
                            )
                        } else {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isNothing) strings.selectDispatchNothing else strings.selectDispatchMaterial,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }
            } else {
                // Compact Single-Column Layout
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 600.dp)
                        .align(Alignment.CenterHorizontally)
                ) {
                    PullToRefreshBox(
                        isRefreshing = isRefreshing,
                        onRefresh = { viewModel.refreshFeed() },
                        state = pullToRefreshState,
                        indicator = {
                            NothingPullToRefreshIndicator(
                                state = pullToRefreshState,
                                isRefreshing = isRefreshing,
                                modifier = Modifier.align(Alignment.TopCenter)
                            )
                        },
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("feed_pull_to_refresh")
                    ) {
                        FeedArticlesList(
                            articles = articles,
                            selectedCategory = selectedCategory,
                            selectedOutlet = selectedOutlet,
                            searchQuery = searchQuery,
                            hasActiveFilters = hasActiveFilters,
                            activeFeedTab = activeFeedTab,
                            userFeedProfile = userFeedProfile,
                            isNothing = isNothing,
                            onEditFeedProfile = { viewModel.openTutorial(startStep = NewsViewModel.RETURNING_USER_START_STEP) },
                            onResetFilters = { viewModel.resetFeedFilters() },
                            onArticleClick = { article -> viewModel.openArticle(article) },
                            onToggleSave = { article -> viewModel.toggleSaveCurrentArticle(article) },
                            onListenArticle = { article -> viewModel.playArticle(article) },
                            onRefresh = { viewModel.refreshFeed() }
                        )
                    }
                }
            }
        }

        if (showCategoryPicker) {
            NewsCategoryPickerDialog(
                selectedTopics = userFeedProfile.selectedTopics,
                isNothing = isNothing,
                onToggleTopic = { viewModel.toggleTopic(it) },
                onSelectAllTopics = { viewModel.selectAllTopics() },
                onClearTopics = { viewModel.clearAllTopics() },
                onDismiss = { showCategoryPicker = false }
            )
        }
    }
}

@Composable
private fun FeedArticlesList(
    articles: List<NewsArticle>,
    selectedCategory: String,
    selectedOutlet: String?,
    searchQuery: String,
    hasActiveFilters: Boolean,
    activeFeedTab: FeedTab,
    userFeedProfile: UserFeedProfile,
    isNothing: Boolean,
    onEditFeedProfile: () -> Unit,
    onResetFilters: () -> Unit,
    onArticleClick: (NewsArticle) -> Unit,
    onToggleSave: (NewsArticle) -> Unit,
    onListenArticle: (NewsArticle) -> Unit,
    onRefresh: () -> Unit
) {
    val deviceProfile = LocalDeviceProfile.current
    val hapticEngine = LocalHapticEngine.current
    val resolvedLanguage = LocalAppLanguage.current
    val strings = AppStrings.of(resolvedLanguage)
    val activeCountry = remember(userFeedProfile.countryCode) {
        PersonalizationCatalog.findCountry(userFeedProfile.countryCode)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = deviceProfile.contentPadding, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(deviceProfile.itemSpacing)
    ) {
        // Active Feed Lens Strip (My Feed vs World)
        item {
            NothingCard(
                testTag = if (activeFeedTab == FeedTab.MY_FEED) "my_feed_lens_banner" else "world_feed_lens_banner",
                contentPadding = 10.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!isNothing) {
                        ExpressiveAnimatedShapeBadge(
                            kind = ExpressiveShapeKind.SCALLOPED_SQUIRCLE,
                            size = 22.dp,
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.onTertiaryContainer)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        if (activeFeedTab == FeedTab.MY_FEED) {
                            val lensLabel = when (userFeedProfile.alignmentMode) {
                                AlignmentMode.PARTIES -> {
                                    if (userFeedProfile.selectedParties.isEmpty()) strings.allPartiesBadge
                                    else strings.partiesCountFmt.format(userFeedProfile.selectedParties.size)
                                }
                                AlignmentMode.SPECTRUM -> strings.spectrumLabel(userFeedProfile.selectedSpectrum, userFeedProfile.selectedSpectrum)
                                AlignmentMode.NON_PARTISAN -> strings.nonPartisanBadge
                            }
                            val allSidesTag = if (userFeedProfile.allSidesEnabled) " • ${strings.allSidesBadge}" else ""
                            Text(
                                text = if (isNothing) {
                                    strings.myFeedLensNothingFmt.format(activeCountry.code, lensLabel, allSidesTag)
                                } else {
                                    strings.myFeedLensMaterialFmt.format(strings.countryName(activeCountry.code, activeCountry.name), lensLabel, allSidesTag)
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = SignalRed,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = strings.myFeedSubFmt.format(userFeedProfile.selectedTopics.size),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        } else {
                            Text(
                                text = if (isNothing) strings.worldWireNothing else strings.worldWireMaterial,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = strings.worldWireDesc,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    if (activeFeedTab == FeedTab.MY_FEED) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(if (isNothing) 2.dp else 12.dp))
                                .background(if (isNothing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer)
                                .clickable {
                                    hapticEngine?.trigger(HapticCue.UI_NAV)
                                    onEditFeedProfile()
                                }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                .testTag("feed_edit_personalization_button")
                        ) {
                            Text(
                                text = if (isNothing) strings.editNothing else strings.editMaterial,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isNothing) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }
        }

        // Dedicated Palestine & Gaza Spotlight Header
        if (selectedCategory == "PALESTINE & GAZA") {
            item {
                NothingCard(
                    testTag = "palestine_gaza_banner",
                    contentPadding = 12.dp
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(SignalRed)
                            )
                            Text(
                                text = if (isNothing) strings.palestineTitleNothing else strings.palestineTitleMaterial,
                                style = if (isNothing) MaterialTheme.typography.labelSmall else MaterialTheme.typography.titleMedium,
                                color = SignalRed
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.palestineDesc,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }

        // Active Filter Indicator Strip with 1-Tap Reset
        if (hasActiveFilters) {
            item {
                val activeTags = buildList {
                    if (selectedOutlet != null) add("${strings.outletTagPrefix} $selectedOutlet")
                    if (selectedCategory != "ALL WIRES") add(strings.categoryLabel(selectedCategory, isNothing))
                    if (searchQuery.isNotBlank()) add("\"${searchQuery.trim()}\"")
                }.joinToString(" • ")

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(if (isNothing) 2.dp else 10.dp))
                        .background(if (isNothing) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f))
                        .border(
                            1.dp,
                            if (isNothing) SignalRed.copy(alpha = 0.65f) else MaterialTheme.colorScheme.outlineVariant,
                            RoundedCornerShape(if (isNothing) 2.dp else 10.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isNothing) strings.filteredNothingFmt.format(activeTags) else strings.filteredMaterialFmt.format(activeTags),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                    )
                    Text(
                        text = if (isNothing) strings.resetNothing else strings.resetMaterial,
                        style = MaterialTheme.typography.labelSmall,
                        color = SignalRed,
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .clickable {
                                hapticEngine?.trigger(HapticCue.UI_TAP)
                                onResetFilters()
                            }
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                            .testTag("feed_reset_filters_chip")
                    )
                }
            }
        }

        // Feed Items Count & Status
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isNothing) strings.dispatchesCountNothingFmt.format(articles.size) else strings.dispatchesCountMaterialFmt.format(articles.size),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .clickable {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            onRefresh()
                        }
                        .testTag("feed_manual_refresh")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Refresh,
                        contentDescription = strings.refreshDesc,
                        modifier = Modifier.size(13.dp),
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = if (isNothing) strings.recheckNothing else strings.reverifyMaterial,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }

        if (articles.isEmpty()) {
            item {
                NothingCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = 24.dp
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (!isNothing) {
                            ExpressiveEmptyStateMotif(
                                icon = Icons.Outlined.Feed,
                                iconContentDescription = strings.noReportsMaterial
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }
                        Text(
                            text = if (isNothing) strings.noReportsNothing else strings.noReportsMaterial,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.noReportsHint,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        if (hasActiveFilters) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = onResetFilters,
                                modifier = Modifier.testTag("empty_state_reset_filters_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                shape = RoundedCornerShape(if (isNothing) 2.dp else 16.dp)
                            ) {
                                Text(
                                    text = if (isNothing) strings.resetAllNothing else strings.resetMaterial,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                    }
                }
            }
        }

        // Article Cards with Imagery & Discrepancy Indicators
        items(articles, key = { it.id }) { article ->
            FeedArticleCard(
                article = article,
                isNothing = isNothing,
                onClick = { onArticleClick(article) },
                onToggleSave = { onToggleSave(article) },
                onListen = { onListenArticle(article) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(118.dp))
        }
    }
}

@Composable
fun FeedArticleCard(
    article: NewsArticle,
    isNothing: Boolean,
    onClick: () -> Unit,
    onToggleSave: () -> Unit,
    onListen: () -> Unit = {}
) {
    val deviceProfile = LocalDeviceProfile.current
    val isDark = LocalIsDarkTheme.current
    val hapticEngine = LocalHapticEngine.current
    val nothingRedTint = if (isDark) NothingRedTintDark else NothingRedTintLight
    val strings = AppStrings.of(LocalAppLanguage.current)

    NothingCard(
        onClick = onClick,
        testTag = "article_card_${article.id}",
        contentPadding = deviceProfile.cardPadding
    ) {
        Column {
            // Article Image with Real Site Image Loading
            NewsImageViewer(
                imageType = article.imageType,
                caption = article.imageCaption,
                imageUrl = article.imageUrl,
                height = deviceProfile.feedImageHeight,
                showCaption = false
            )

            Spacer(modifier = Modifier.height(5.dp))

            // Category & Timestamp Row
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
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = article.timestampString,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    softWrap = false
                )
            }

            Spacer(modifier = Modifier.height(3.dp))

            // Headline
            Text(
                text = article.title,
                style = if (isNothing) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(3.dp))

            // Summary
            Text(
                text = article.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(5.dp))

            // Prominently Flagged Discrepancy Tag (if applicable)
            val hasDiscrepancy = article.flaggedDiscrepancies.any { it.isContested }
            if (hasDiscrepancy) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(if (isNothing) 2.dp else 8.dp))
                        .background(if (isNothing) nothingRedTint else MaterialTheme.colorScheme.errorContainer)
                        .border(
                            1.dp,
                            if (isNothing) SignalRed else MaterialTheme.colorScheme.error,
                            RoundedCornerShape(if (isNothing) 2.dp else 8.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.WarningAmber,
                        contentDescription = strings.discrepancyMaterial,
                        tint = SignalRed,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = if (isNothing) strings.contestedBadgeNothing else strings.contestedBadgeMaterial,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isNothing) SignalRed else MaterialTheme.colorScheme.onErrorContainer,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(5.dp))
            }

            if (article.matchBadges.isNotEmpty()) {
                @OptIn(ExperimentalLayoutApi::class)
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    article.matchBadges.forEach { badge ->
                        val chipShape = RoundedCornerShape(if (isNothing) 2.dp else 8.dp)
                        Box(
                            modifier = Modifier
                                .clip(chipShape)
                                .background(
                                    if (badge == "ALL-SIDES") {
                                        if (isNothing) nothingRedTint else MaterialTheme.colorScheme.secondaryContainer
                                    } else {
                                        if (isNothing) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.surfaceContainerHigh
                                    }
                                )
                                .border(
                                    1.dp,
                                    if (badge == "ALL-SIDES") SignalRed.copy(alpha = 0.65f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                                    chipShape
                                )
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = strings.badgeLabel(badge),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (badge == "ALL-SIDES") SignalRed else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(5.dp))
            }

            // Factuality, Verification & Theme Engine In-App Status Badges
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
                EngineStatusBadge(
                    label = when {
                        article.lastUpdatedString != null -> article.lastUpdatedString
                        article.isFullArticleLoaded -> strings.fullInApp
                        else -> strings.inAppReady
                    },
                    isUpdating = false,
                    compact = true,
                    testTag = "story_card_engine_badge_${article.id}"
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Footer: Sourcing, Listen & Bookmark
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isNothing) strings.readMinutesNothingFmt.format(article.readTimeMinutes) else strings.readMinutesShortFmt.format(article.readTimeMinutes),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            hapticEngine?.trigger(HapticCue.UI_TAP)
                            onListen()
                        },
                        modifier = Modifier.testTag("card_listen_${article.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.GraphicEq,
                            contentDescription = strings.listenModeLabel,
                            tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            hapticEngine?.trigger(HapticCue.UI_TOGGLE)
                            onToggleSave()
                        },
                        modifier = Modifier.testTag("card_save_${article.id}")
                    ) {
                        Icon(
                            imageVector = if (article.isSaved) Icons.Outlined.Check else Icons.Outlined.BookmarkBorder,
                            contentDescription = if (article.isSaved) strings.savedDesc else strings.saveOfflineDesc,
                            tint = if (article.isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
