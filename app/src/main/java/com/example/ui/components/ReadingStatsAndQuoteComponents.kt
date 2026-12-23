package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.CreateNewFolder
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.local.ReadingActivityEntity
import com.example.data.model.NewsArticle
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.SignalRed
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class ReadingStatsSummary(
    val streakDays: Int,
    val totalArticlesRead: Int,
    val totalMinutesRead: Int,
    val totalListened: Int
)

fun computeReadingStatsSummary(
    activities: List<ReadingActivityEntity>,
    todayCal: Calendar = Calendar.getInstance()
): ReadingStatsSummary {
    val activeDates = activities
        .filter { it.articlesReadCount > 0 || it.listenedCount > 0 || it.minutesRead > 0 }
        .map { it.dateKey }
        .toSet()

    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val cursor = (todayCal.clone() as Calendar)
    val todayKey = sdf.format(cursor.time)
    if (!activeDates.contains(todayKey)) {
        cursor.add(Calendar.DAY_OF_YEAR, -1)
    }

    var streak = 0
    while (activeDates.contains(sdf.format(cursor.time))) {
        streak++
        cursor.add(Calendar.DAY_OF_YEAR, -1)
    }

    return ReadingStatsSummary(
        streakDays = streak,
        totalArticlesRead = activities.sumOf { it.articlesReadCount },
        totalMinutesRead = activities.sumOf { it.minutesRead },
        totalListened = activities.sumOf { it.listenedCount }
    )
}

@Composable
fun ReadingStatsSummaryCard(
    readingActivity: List<ReadingActivityEntity>,
    isNothing: Boolean,
    modifier: Modifier = Modifier,
    testTag: String = "reading_stats_card"
) {
    val strings = AppStrings.of(LocalAppLanguage.current)
    val stats = remember(readingActivity) { computeReadingStatsSummary(readingActivity) }

    NothingCard(
        modifier = modifier.fillMaxWidth(),
        testTag = testTag
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(SignalRed)
                )
                Text(
                    text = strings.readingStatsTitle,
                    style = if (isNothing) MaterialTheme.typography.labelMedium else MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
            }

            @OptIn(ExperimentalLayoutApi::class)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatChip(
                    label = strings.statsStreakDaysFmt.format(stats.streakDays),
                    highlighted = stats.streakDays > 0,
                    isNothing = isNothing
                )
                StatChip(
                    label = strings.statsArticlesReadFmt.format(stats.totalArticlesRead),
                    highlighted = false,
                    isNothing = isNothing
                )
                StatChip(
                    label = strings.statsMinutesFmt.format(stats.totalMinutesRead),
                    highlighted = false,
                    isNothing = isNothing
                )
                StatChip(
                    label = strings.statsListenedFmt.format(stats.totalListened),
                    highlighted = false,
                    isNothing = isNothing
                )
            }
        }
    }
}

@Composable
private fun StatChip(
    label: String,
    highlighted: Boolean,
    isNothing: Boolean
) {
    val shape = RoundedCornerShape(if (isNothing) 4.dp else 12.dp)
    Box(
        modifier = Modifier
            .clip(shape)
            .background(
                when {
                    highlighted && isNothing -> SignalRed.copy(alpha = 0.14f)
                    highlighted -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                }
            )
            .border(
                1.dp,
                when {
                    highlighted && isNothing -> SignalRed.copy(alpha = 0.6f)
                    highlighted -> MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                    else -> MaterialTheme.colorScheme.outlineVariant
                },
                shape
            )
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (highlighted) FontWeight.Bold else FontWeight.Medium,
            color = if (highlighted && isNothing) SignalRed else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun SaveQuoteHighlightDialog(
    visible: Boolean,
    article: NewsArticle,
    isNothing: Boolean,
    onSave: (quote: String, note: String) -> Unit,
    onDismiss: () -> Unit
) {
    if (!visible) return
    val strings = AppStrings.of(LocalAppLanguage.current)
    val haptic = LocalHapticEngine.current

    val suggestedQuotes = remember(article.id, article.content, article.keyFacts, article.summary) {
        buildList {
            article.keyFacts.forEach { if (it.isNotBlank()) add(it.trim()) }
            if (article.summary.isNotBlank()) add(article.summary.trim())
            article.content.split("\n\n")
                .map { it.trim() }
                .filter { it.length >= 28 }
                .take(4)
                .forEach { add(it.take(240)) }
        }.distinct().take(5)
    }

    var quoteText by remember(article.id) {
        mutableStateOf(suggestedQuotes.firstOrNull() ?: article.title)
    }
    var noteText by remember(article.id) { mutableStateOf("") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(14.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .heightIn(max = 650.dp)
                    .testTag("save_quote_dialog"),
                shape = RoundedCornerShape(if (isNothing) 8.dp else 24.dp),
                color = MaterialTheme.colorScheme.background,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FormatQuote,
                                contentDescription = strings.saveQuoteBtn,
                                tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = strings.saveQuoteBtn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Outlined.Close, contentDescription = strings.closeDesc)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Column(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (suggestedQuotes.isNotEmpty()) {
                            @OptIn(ExperimentalLayoutApi::class)
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                suggestedQuotes.forEachIndexed { idx, excerpt ->
                                    val selected = quoteText.trim() == excerpt
                                    Surface(
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .clip(RoundedCornerShape(10.dp))
                                            .clickable {
                                                haptic?.trigger(HapticCue.UI_TOGGLE)
                                                quoteText = excerpt
                                            }
                                            .testTag("quote_suggestion_$idx"),
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (selected) {
                                            MaterialTheme.colorScheme.primaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.surfaceContainerLow
                                        },
                                        border = BorderStroke(
                                            1.dp,
                                            if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                        )
                                    ) {
                                        Text(
                                            text = excerpt,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = quoteText,
                            onValueChange = { quoteText = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_input_field"),
                            minLines = 3,
                            maxLines = 5
                        )

                        OutlinedTextField(
                            value = noteText,
                            onValueChange = { noteText = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_note_field"),
                            placeholder = { Text(strings.quoteNoteHint) },
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (quoteText.isNotBlank()) {
                                haptic?.trigger(HapticCue.UI_TAP)
                                onSave(quoteText.trim(), noteText.trim())
                                onDismiss()
                            }
                        },
                        enabled = quoteText.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("quote_confirm_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(if (isNothing) 8.dp else 16.dp)
                    ) {
                        Text(text = strings.saveQuoteBtn)
                    }
                }
            }
        }
    }
}

@Composable
fun AssignFolderDialog(
    visible: Boolean,
    currentFolder: String,
    availableFolders: List<String>,
    isNothing: Boolean,
    onSelectFolder: (String) -> Unit,
    onDismiss: () -> Unit
) {
    if (!visible) return
    val strings = AppStrings.of(LocalAppLanguage.current)
    val haptic = LocalHapticEngine.current
    var newFolderInput by remember { mutableStateOf("") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(14.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .testTag("assign_folder_dialog"),
                shape = RoundedCornerShape(if (isNothing) 8.dp else 24.dp),
                color = MaterialTheme.colorScheme.background,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FolderOpen,
                                contentDescription = strings.folderSaveTo,
                                tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = strings.folderSaveTo,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Outlined.Close, contentDescription = strings.closeDesc)
                        }
                    }

                    @OptIn(ExperimentalLayoutApi::class)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        availableFolders.forEach { folder ->
                            val selected = currentFolder.equals(folder, ignoreCase = true)
                            val displayName = if (folder == "General") strings.folderGeneral else folder
                            Row(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (selected) MaterialTheme.colorScheme.primaryContainer
                                        else MaterialTheme.colorScheme.surfaceContainerLow
                                    )
                                    .border(
                                        1.dp,
                                        if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                                        RoundedCornerShape(12.dp)
                                    )
                                    .clickable {
                                        haptic?.trigger(HapticCue.UI_TOGGLE)
                                        onSelectFolder(folder)
                                        onDismiss()
                                    }
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (selected) {
                                    Icon(
                                        imageVector = Icons.Outlined.Check,
                                        contentDescription = strings.activeDesc,
                                        modifier = Modifier.size(15.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = displayName,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = newFolderInput,
                            onValueChange = { newFolderInput = it },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("new_folder_name_input"),
                            placeholder = { Text(strings.folderNewHint) },
                            singleLine = true
                        )
                        Button(
                            onClick = {
                                val trimmed = newFolderInput.trim()
                                if (trimmed.isNotBlank()) {
                                    haptic?.trigger(HapticCue.UI_TAP)
                                    onSelectFolder(trimmed)
                                    onDismiss()
                                }
                            },
                            enabled = newFolderInput.isNotBlank(),
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("create_folder_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Icon(Icons.Outlined.CreateNewFolder, contentDescription = strings.folderNewHint)
                        }
                    }
                }
            }
        }
    }
}
