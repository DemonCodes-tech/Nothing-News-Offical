package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DesignStyle
import com.example.ui.theme.LocalDesignStyle
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.NothingRedTintDark
import com.example.ui.theme.NothingRedTintLight
import com.example.ui.theme.SignalRed

/**
 * Theme-specific live/in-app status badge:
 * - Nothing OS: Pulsing Signal Red dot with an expanding sonar halo inside a crisp monochrome badge.
 * - Material You / Material 3: Continuously morphing Material 3 Expressive shapes inside a tonal pill.
 */
@Composable
fun EngineStatusBadge(
    label: String,
    modifier: Modifier = Modifier,
    isUpdating: Boolean = false,
    compact: Boolean = false,
    showBorder: Boolean = true,
    testTag: String? = null
) {
    val designStyle = LocalDesignStyle.current
    val isNothing = designStyle == DesignStyle.NOTHING_OS
    val isDark = LocalIsDarkTheme.current

    val shape = RoundedCornerShape(if (isNothing) 2.dp else 999.dp)
    val backgroundColor = when {
        isNothing -> if (isUpdating) {
            if (isDark) NothingRedTintDark else NothingRedTintLight
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        }
        isUpdating -> MaterialTheme.colorScheme.tertiaryContainer
        else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = if (compact) 0.78f else 0.92f)
    }
    val borderColor = when {
        isNothing -> SignalRed.copy(alpha = if (isUpdating) 0.85f else 0.45f)
        isUpdating -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.60f)
        else -> MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
    }
    val contentColor = when {
        isNothing -> if (isUpdating) SignalRed else MaterialTheme.colorScheme.onSurface
        isUpdating -> MaterialTheme.colorScheme.onTertiaryContainer
        else -> MaterialTheme.colorScheme.onPrimaryContainer
    }

    val horizontalPad = if (compact) 7.dp else 9.dp
    val verticalPad = if (compact) 3.dp else 4.dp

    Row(
        modifier = modifier
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .clip(shape)
            .background(backgroundColor)
            .then(
                if (showBorder) {
                    Modifier.border(1.dp, borderColor, shape)
                } else {
                    Modifier
                }
            )
            .padding(horizontal = horizontalPad, vertical = verticalPad)
            .semantics {
                contentDescription = if (isNothing) "Nothing OS status: $label" else "Material You status: $label"
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(if (compact) 5.dp else 6.dp)
    ) {
        if (isNothing) {
            NothingPulsingRedDotIndicator(
                isUpdating = isUpdating,
                sizeDp = if (compact) 11f else 13f
            )
        } else {
            ExpressiveAnimatedShapeBadge(
                kind = if (isUpdating) ExpressiveShapeKind.BURST_STAR else ExpressiveShapeKind.ORGANIC_FLOWER,
                size = if (compact) 13.dp else 16.dp,
                containerColor = if (isUpdating) {
                    MaterialTheme.colorScheme.tertiary
                } else {
                    MaterialTheme.colorScheme.primary
                },
                rotationDurationMs = if (isUpdating) 2800 else 8000,
                morphContinuously = true
            ) {
                Box(
                    modifier = Modifier
                        .size(if (compact) 4.dp else 5.dp)
                        .clip(CircleShape)
                        .background(
                            if (isUpdating) MaterialTheme.colorScheme.onTertiary else MaterialTheme.colorScheme.onPrimary
                        )
                )
            }
        }

        Text(
            text = if (isNothing) label.uppercase() else label,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            fontWeight = FontWeight.Bold,
            fontSize = if (compact) 9.5.sp else 10.5.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun NothingPulsingRedDotIndicator(
    isUpdating: Boolean,
    sizeDp: Float
) {
    val infiniteTransition = rememberInfiniteTransition(label = "nothing_red_dot_pulse")
    val pulseProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (isUpdating) 820 else 1500,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "nothing_pulse_ring"
    )
    val coreScale by infiniteTransition.animateFloat(
        initialValue = 0.86f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (isUpdating) 420 else 900,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "nothing_pulse_core"
    )

    Canvas(
        modifier = Modifier
            .size(sizeDp.dp)
            .testTag("nothing_pulsing_red_dot_indicator")
    ) {
        val maxRadius = size.minDimension / 2f
        val haloRadius = maxRadius * (0.48f + (0.52f * pulseProgress))
        val haloAlpha = ((1f - pulseProgress) * if (isUpdating) 0.70f else 0.48f).coerceIn(0f, 1f)
        drawCircle(
            color = SignalRed.copy(alpha = haloAlpha),
            radius = haloRadius,
            center = center
        )
        drawCircle(
            color = SignalRed,
            radius = maxRadius * 0.44f * coreScale,
            center = center
        )
    }
}
