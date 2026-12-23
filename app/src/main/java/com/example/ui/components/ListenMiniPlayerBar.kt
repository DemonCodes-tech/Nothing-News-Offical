package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.SkipNext
import androidx.compose.material.icons.outlined.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.audio.NewsTtsPlayer
import com.example.audio.TtsPlaybackState
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.SignalRed

@Composable
fun ListenMiniPlayerBar(
    playbackState: TtsPlaybackState,
    isNothing: Boolean,
    onTogglePlayPause: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onCycleRate: () -> Unit,
    onStop: () -> Unit,
    onOpenArticle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = AppStrings.of(LocalAppLanguage.current)
    val haptic = LocalHapticEngine.current

    AnimatedVisibility(
        visible = playbackState.isActive,
        enter = slideInVertically { it } + fadeIn(),
        exit = slideOutVertically { it } + fadeOut(),
        modifier = modifier
    ) {
        val progress = if (playbackState.totalChunks > 0) {
            ((playbackState.currentChunkIndex + 1).toFloat() / playbackState.totalChunks.toFloat()).coerceIn(0f, 1f)
        } else 0f

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp)
                .testTag("listen_mini_player"),
            shape = RoundedCornerShape(if (isNothing) 16.dp else 22.dp),
            color = if (isNothing) {
                MaterialTheme.colorScheme.surfaceContainerHigh
            } else {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.96f)
            },
            border = BorderStroke(
                width = 1.dp,
                color = if (isNothing) SignalRed.copy(alpha = 0.45f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
            ),
            shadowElevation = 6.dp
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (playbackState.currentArticle != null) {
                                haptic?.trigger(HapticCue.UI_TAP)
                                onOpenArticle()
                            }
                        }
                        .padding(start = 12.dp, end = 4.dp, top = 6.dp, bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.GraphicEq,
                        contentDescription = strings.listenModeLabel,
                        tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = playbackState.currentArticle?.title
                                ?: playbackState.customTitle
                                ?: strings.listenModeLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        val subtitle = buildString {
                            if (playbackState.isQueueMode) {
                                append(strings.listenQueueFmt.format(playbackState.queueIndex + 1, playbackState.queueSize))
                                append(" • ")
                            }
                            append(
                                strings.listenParagraphFmt.format(
                                    playbackState.currentChunkIndex + 1,
                                    playbackState.totalChunks.coerceAtLeast(1)
                                )
                            )
                        }
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }

                    // Speed chip with mandatory >= 48dp touch target
                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable {
                                haptic?.trigger(HapticCue.UI_TOGGLE)
                                onCycleRate()
                            }
                            .testTag("listen_rate_button"),
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                    ) {
                        Text(
                            text = NewsTtsPlayer.formatRateLabel(playbackState.speechRate),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            haptic?.trigger(HapticCue.UI_TAP)
                            onPrevious()
                        },
                        modifier = Modifier.testTag("listen_prev_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SkipPrevious,
                            contentDescription = strings.listenPrevious,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            haptic?.trigger(HapticCue.UI_TOGGLE)
                            onTogglePlayPause()
                        },
                        modifier = Modifier.testTag("listen_play_pause_button")
                    ) {
                        Icon(
                            imageVector = if (playbackState.isPlaying) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                            contentDescription = if (playbackState.isPlaying) strings.listenPause else strings.listenPlay,
                            tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            haptic?.trigger(HapticCue.UI_TAP)
                            onNext()
                        },
                        modifier = Modifier.testTag("listen_next_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SkipNext,
                            contentDescription = strings.listenNext,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            haptic?.trigger(HapticCue.UI_TAP)
                            onStop()
                        },
                        modifier = Modifier.testTag("listen_stop_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Close,
                            contentDescription = strings.listenStop,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth(),
                    color = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                )
            }
        }
    }
}
