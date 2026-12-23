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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.RssFeed
import androidx.compose.material.icons.outlined.VolumeOff
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import com.example.data.remote.CustomRssFeed
import com.example.data.remote.RssSourceCatalog
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.SignalRed

@Composable
fun ManageSourcesDialog(
    visible: Boolean,
    customFeeds: List<CustomRssFeed>,
    mutedSources: Set<String>,
    isTestingCustomFeed: Boolean,
    customFeedStatus: String?,
    isNothing: Boolean,
    onAddCustomFeed: (name: String, url: String) -> Unit,
    onRemoveCustomFeed: (id: String) -> Unit,
    onToggleMuteSource: (sourceKey: String) -> Unit,
    onDismiss: () -> Unit
) {
    if (!visible) return
    val strings = AppStrings.of(LocalAppLanguage.current)
    val haptic = LocalHapticEngine.current
    var feedName by remember { mutableStateOf("") }
    var feedUrl by remember { mutableStateOf("") }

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
                    .widthIn(max = 580.dp)
                    .heightIn(max = 680.dp)
                    .testTag("manage_sources_dialog"),
                shape = RoundedCornerShape(if (isNothing) 8.dp else 24.dp),
                color = MaterialTheme.colorScheme.background,
                border = BorderStroke(
                    1.dp,
                    if (isNothing) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant
                )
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
                                imageVector = Icons.Outlined.RssFeed,
                                contentDescription = strings.manageSourcesBtn,
                                tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = strings.customRssTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Outlined.Close, contentDescription = strings.closeDesc)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Column(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = feedName,
                            onValueChange = { feedName = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("custom_rss_name_input"),
                            label = { Text(strings.customRssNameHint) },
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = feedUrl,
                            onValueChange = { feedUrl = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("custom_rss_url_input"),
                            label = { Text(strings.customRssUrlHint) },
                            singleLine = true
                        )

                        Button(
                            onClick = {
                                haptic?.trigger(HapticCue.UI_TAP)
                                val trimmedName = feedName.trim().ifBlank { "Custom Wire" }
                                val trimmedUrl = feedUrl.trim()
                                if (trimmedUrl.isNotBlank()) {
                                    onAddCustomFeed(trimmedName, trimmedUrl)
                                    feedName = ""
                                    feedUrl = ""
                                }
                            },
                            enabled = !isTestingCustomFeed && feedUrl.isNotBlank(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("custom_rss_add_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            if (isTestingCustomFeed) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(strings.customRssTesting)
                            } else {
                                Icon(Icons.Outlined.Add, contentDescription = strings.customRssAddBtn, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.customRssAddBtn)
                            }
                        }

                        if (!customFeedStatus.isNullOrBlank()) {
                            Text(
                                text = customFeedStatus,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (customFeedStatus.contains("error", true) || customFeedStatus.contains("invalid", true)) {
                                    SignalRed
                                } else {
                                    MaterialTheme.colorScheme.primary
                                }
                            )
                        }

                        if (customFeeds.isNotEmpty()) {
                            customFeeds.forEach { feed ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp))
                                        .padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = feed.name,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = feed.url,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            haptic?.trigger(HapticCue.UI_TAP)
                                            onRemoveCustomFeed(feed.id)
                                        },
                                        modifier = Modifier.testTag("remove_custom_feed_${feed.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.DeleteOutline,
                                            contentDescription = strings.removeOfflineDesc,
                                            tint = SignalRed
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = strings.mutedSourcesTitle,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        @OptIn(ExperimentalLayoutApi::class)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            RssSourceCatalog.knownBroadcasterChips.forEach { (code, label) ->
                                val isMuted = mutedSources.any {
                                    it.equals(code, ignoreCase = true) || it.equals(label, ignoreCase = true)
                                }
                                Row(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (isMuted) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                                            else MaterialTheme.colorScheme.surfaceContainerLow
                                        )
                                        .border(
                                            1.dp,
                                            if (isMuted) SignalRed else MaterialTheme.colorScheme.outlineVariant,
                                            RoundedCornerShape(10.dp)
                                        )
                                        .clickable {
                                            haptic?.trigger(HapticCue.UI_TOGGLE)
                                            onToggleMuteSource(code)
                                        }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                        .testTag("mute_source_chip_$code"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isMuted) Icons.Outlined.VolumeOff else Icons.Outlined.VolumeUp,
                                        contentDescription = if (isMuted) strings.unmuteSourceLabel else strings.muteSourceLabel,
                                        tint = if (isMuted) SignalRed else MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isMuted) SignalRed else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
