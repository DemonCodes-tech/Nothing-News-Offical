package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage
import com.example.ui.theme.HapticCue
import com.example.ui.theme.LocalHapticEngine
import com.example.ui.theme.SignalRed

enum class MarinMood(
    val code: String,
    @DrawableRes val portraitRes: Int,
    val tagLabel: String,
    val quip: String
) {
    BRIEFING_ANCHOR(
        code = "BRIEFING",
        portraitRes = R.drawable.marin_step1,
        tagLabel = "Briefing Anchor",
        quip = "All caught up! Tap Daily Briefing anytime for the cleanest 30-second recap across outlets."
    ),
    STREAK_PRO(
        code = "STREAK",
        portraitRes = R.drawable.marin_claus,
        tagLabel = "Reading Streak",
        quip = "Your reading streak is looking super sharp today—keep stacking verified facts!"
    ),
    CHILL_LISTEN(
        code = "LISTEN",
        portraitRes = R.drawable.marin_personalize,
        tagLabel = "Hands-Free Audio",
        quip = "Pop on headphones and let Listen Mode read the wire feed hands-free while you chill."
    ),
    FACT_DETECTIVE(
        code = "DETECTIVE",
        portraitRes = R.drawable.marin_racing_categories,
        tagLabel = "Fact Detective",
        quip = "Whenever two outlets report different numbers, I flag it right away on the card!"
    ),
    NIGHT_OWL(
        code = "NIGHT_OWL",
        portraitRes = R.drawable.marin_background_sync,
        tagLabel = "Late Wire Watch",
        quip = "Zero trackers, zero cookies, zero accounts—even late-night news stays 100% yours."
    )
}

@Composable
fun MarinMoodCard(
    mood: MarinMood,
    isNothing: Boolean,
    onCycleMood: () -> Unit,
    onOpenSecretTrivia: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = AppStrings.of(LocalAppLanguage.current)
    val haptic = LocalHapticEngine.current

    NothingCard(
        modifier = modifier.fillMaxWidth(),
        testTag = "marin_mood_card"
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.marinMoodTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                val localizedMood = strings.marinMoodLabels[mood.code]
                val moodTag = localizedMood?.first ?: mood.tagLabel
                val moodQuip = localizedMood?.second ?: mood.quip

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isNothing) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = moodTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isNothing) SignalRed else MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            val localizedMoodRow = strings.marinMoodLabels[mood.code]
            val moodRowTag = localizedMoodRow?.first ?: mood.tagLabel
            val moodRowQuip = localizedMoodRow?.second ?: mood.quip

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        haptic?.trigger(HapticCue.UI_TAP)
                        onCycleMood()
                    }
                    .padding(4.dp)
                    .testTag("marin_mood_cycle_row"),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = mood.portraitRes),
                    contentDescription = moodRowTag,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop,
                    colorFilter = marinColorFilter(isNothing)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "\"$moodRowQuip\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.marinMoodSwitchHint,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            Button(
                onClick = {
                    haptic?.trigger(HapticCue.UI_TAP)
                    onOpenSecretTrivia()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("marin_secret_trivia_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isNothing) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ),
                shape = RoundedCornerShape(if (isNothing) 6.dp else 14.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.AutoAwesome,
                    contentDescription = strings.marinTriviaBtn,
                    tint = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = strings.marinTriviaBtn, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
fun MarinCosplayTriviaModal(
    visible: Boolean,
    isNothing: Boolean,
    onDismiss: () -> Unit
) {
    if (!visible) return
    val strings = AppStrings.of(LocalAppLanguage.current)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .testTag("marin_cosplay_trivia_dialog"),
                shape = RoundedCornerShape(if (isNothing) 8.dp else 24.dp),
                color = MaterialTheme.colorScheme.background,
                border = BorderStroke(
                    1.dp,
                    if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.marinTriviaTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = strings.marinTriviaSubtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Outlined.Close, contentDescription = strings.closeDesc)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.marin_origin_secret),
                            contentDescription = strings.marinTriviaTitle,
                            modifier = Modifier
                                .size(84.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop,
                            colorFilter = marinColorFilter(isNothing)
                        )
                        Text(
                            text = strings.marinTriviaBody,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    strings.marinTriviaBullets.forEach { note ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                .padding(10.dp)
                        ) {
                            Text(
                                text = "• $note",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("marin_trivia_close_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isNothing) SignalRed else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(text = strings.marinTriviaClose)
                    }
                }
            }
        }
    }
}
