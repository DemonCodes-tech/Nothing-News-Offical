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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.WarningAmber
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ai.AssistantUiState
import com.example.ai.DailyBriefingResult
import com.example.ai.StoryQaMessage
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.SignalRed

@Composable
fun DailyBriefingDialog(
    visible: Boolean,
    briefingResult: DailyBriefingResult?,
    cloudStreamState: AssistantUiState,
    isCloudAiEnabled: Boolean,
    isNothing: Boolean,
    onListenBriefing: (String) -> Unit,
    onDismiss: () -> Unit
) {
    if (!visible) return
    val strings = AppStrings.of(LocalAppLanguage.current)
    val haptic = LocalHapticEngine.current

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
                    .testTag("daily_briefing_dialog"),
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
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.briefingTitle,
                                style = if (isNothing) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isCloudAiEnabled) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isCloudAiEnabled) Icons.Outlined.AutoAwesome else Icons.Outlined.Shield,
                                        contentDescription = if (isCloudAiEnabled) strings.briefingCloudBadge else strings.briefingOnDeviceBadge,
                                        tint = if (isCloudAiEnabled) MaterialTheme.colorScheme.primary else SignalRed,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = if (isCloudAiEnabled) strings.briefingCloudBadge else strings.briefingOnDeviceBadge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("briefing_close_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = strings.closeDesc
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    val listenableText = remember(briefingResult, cloudStreamState) {
                        when (cloudStreamState) {
                            is AssistantUiState.Success -> cloudStreamState.text
                            is AssistantUiState.Streaming -> cloudStreamState.text
                            else -> briefingResult?.digestBody.orEmpty()
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (isCloudAiEnabled) {
                            when (cloudStreamState) {
                                AssistantUiState.Loading -> {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier.padding(vertical = 8.dp)
                                    ) {
                                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                        Text(
                                            text = strings.aiPrivacyCloudNote,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                }
                                is AssistantUiState.Streaming -> {
                                    Text(
                                        text = cloudStreamState.text,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                is AssistantUiState.Success -> {
                                    Text(
                                        text = cloudStreamState.text,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                is AssistantUiState.Error -> {
                                    NothingCard(contentPadding = 10.dp) {
                                        Text(
                                            text = cloudStreamState.message,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = SignalRed
                                        )
                                    }
                                }
                                AssistantUiState.Idle -> Unit
                            }
                        }

                        if (briefingResult != null && (!isCloudAiEnabled || cloudStreamState is AssistantUiState.Error || cloudStreamState is AssistantUiState.Idle)) {
                            if (briefingResult.verifiedHighlights.isNotEmpty()) {
                                Text(
                                    text = strings.briefingTopVerified,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                briefingResult.verifiedHighlights.forEach { item ->
                                    Text(
                                        text = "• $item",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            if (briefingResult.keyNumbers.isNotEmpty()) {
                                Text(
                                    text = strings.briefingKeyNumbers,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                briefingResult.keyNumbers.forEach { metric ->
                                    Text(
                                        text = "# $metric",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }

                            if (briefingResult.contestedAlerts.isNotEmpty()) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f))
                                        .border(1.dp, SignalRed.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                                        .padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.WarningAmber,
                                            contentDescription = strings.briefingContestedRadar,
                                            tint = SignalRed,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = strings.briefingContestedRadar,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = SignalRed,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    briefingResult.contestedAlerts.forEach { alert ->
                                        Text(
                                            text = "• $alert",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }

                        Text(
                            text = if (isCloudAiEnabled) strings.aiPrivacyCloudNote else strings.aiPrivacyLocalNote,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            haptic?.trigger(HapticCue.UI_TAP)
                            onListenBriefing(listenableText.ifBlank { briefingResult?.digestBody.orEmpty() })
                        },
                        enabled = listenableText.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("briefing_listen_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        shape = RoundedCornerShape(if (isNothing) 8.dp else 16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.GraphicEq,
                            contentDescription = strings.briefingListenBtn,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = strings.briefingListenBtn)
                    }
                }
            }
        }
    }
}

@Composable
fun StoryAiAssistantDialog(
    visible: Boolean,
    articleTitle: String,
    summaryState: AssistantUiState,
    qaMessages: List<StoryQaMessage>,
    qaStreamState: AssistantUiState,
    isCloudAiEnabled: Boolean,
    isNothing: Boolean,
    onAskQuestion: (String) -> Unit,
    onRegenerateSummary: () -> Unit,
    onDismiss: () -> Unit
) {
    if (!visible) return
    val strings = AppStrings.of(LocalAppLanguage.current)
    val haptic = LocalHapticEngine.current
    val focusManager = LocalFocusManager.current
    var questionInput by remember { mutableStateOf("") }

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
                    .testTag("story_ai_dialog"),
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
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.aiSummaryBtn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = articleTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 1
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
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isCloudAiEnabled) strings.briefingCloudBadge else strings.briefingOnDeviceBadge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = if (isNothing) strings.syncNowNothing else strings.syncNowMaterial,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .clickable {
                                                haptic?.trigger(HapticCue.UI_TAP)
                                                onRegenerateSummary()
                                            }
                                            .padding(horizontal = 6.dp, vertical = 4.dp)
                                    )
                                }

                                when (summaryState) {
                                    AssistantUiState.Loading -> CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                    is AssistantUiState.Streaming -> Text(summaryState.text, style = MaterialTheme.typography.bodySmall)
                                    is AssistantUiState.Success -> Text(summaryState.text, style = MaterialTheme.typography.bodySmall)
                                    is AssistantUiState.Error -> Text(summaryState.message, style = MaterialTheme.typography.bodySmall, color = SignalRed)
                                    AssistantUiState.Idle -> Unit
                                }
                            }
                        }

                        qaMessages.forEach { msg ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (msg.isUser) {
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerHigh
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }

                        when (qaStreamState) {
                            AssistantUiState.Loading -> {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                    Text(
                                        text = strings.aiPrivacyCloudNote,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                            is AssistantUiState.Streaming -> {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = qaStreamState.text,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                            is AssistantUiState.Error -> {
                                Text(
                                    text = qaStreamState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SignalRed
                                )
                            }
                            else -> Unit
                        }

                        @OptIn(ExperimentalLayoutApi::class)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            strings.aiQuickPrompts.forEach { quickPrompt ->
                                Box(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(MaterialTheme.colorScheme.surfaceVariant)
                                        .clickable {
                                            haptic?.trigger(HapticCue.UI_TAP)
                                            onAskQuestion(quickPrompt)
                                        }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = quickPrompt,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        OutlinedTextField(
                            value = questionInput,
                            onValueChange = { questionInput = it },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("story_qa_input"),
                            placeholder = { Text(strings.aiAskPlaceholder, style = MaterialTheme.typography.bodySmall) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                            keyboardActions = KeyboardActions(
                                onSend = {
                                    if (questionInput.isNotBlank()) {
                                        onAskQuestion(questionInput.trim())
                                        questionInput = ""
                                        focusManager.clearFocus()
                                    }
                                }
                            ),
                            shape = RoundedCornerShape(if (isNothing) 4.dp else 16.dp)
                        )
                        IconButton(
                            onClick = {
                                if (questionInput.isNotBlank()) {
                                    haptic?.trigger(HapticCue.UI_TAP)
                                    onAskQuestion(questionInput.trim())
                                    questionInput = ""
                                    focusManager.clearFocus()
                                }
                            },
                            modifier = Modifier.testTag("story_qa_send_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.Send,
                                contentDescription = strings.aiAskSend,
                                tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
