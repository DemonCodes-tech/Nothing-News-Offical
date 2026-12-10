package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.DiscrepancyClaim
import com.example.ui.theme.DesignStyle
import com.example.ui.theme.LocalDesignStyle
import com.example.ui.theme.LocalDeviceProfile
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.NothingRedTintDark
import com.example.ui.theme.NothingRedTintLight
import com.example.ui.theme.SignalRed
import com.example.localization.AppStrings
import com.example.localization.LocalAppLanguage

@Composable
fun DiscrepancyCallout(
    discrepancy: DiscrepancyClaim,
    modifier: Modifier = Modifier
) {
    val designStyle = LocalDesignStyle.current
    val deviceProfile = LocalDeviceProfile.current
    val isDark = LocalIsDarkTheme.current
    val isNothing = designStyle == DesignStyle.NOTHING_OS
    val strings = AppStrings.of(LocalAppLanguage.current)

    val shape = RoundedCornerShape(deviceProfile.cardRadius)
    val cardBackground = if (isNothing) {
        if (isDark) NothingRedTintDark else NothingRedTintLight
    } else {
        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f)
    }

    Box(
        modifier = modifier
            .testTag("discrepancy_callout")
            .fillMaxWidth()
            .clip(shape)
            .background(cardBackground)
            .border(
                width = if (isNothing) 1.dp else 1.5.dp,
                color = if (isNothing) SignalRed.copy(alpha = 0.8f) else MaterialTheme.colorScheme.error,
                shape = shape
            )
            .padding(deviceProfile.cardPadding)
    ) {
        Column {
            // Header Warning Tag
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(SignalRed)
                )
                Spacer(modifier = Modifier.size(6.dp))
                Text(
                    text = if (isNothing) strings.discrepancyNothing else strings.discrepancyMaterial,
                    style = MaterialTheme.typography.labelMedium,
                    color = SignalRed,
                    maxLines = 1
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Contested Claim Quote
            Text(
                text = "\"${discrepancy.claimText}\"",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Variance Details
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(if (isNothing) 2.dp else 12.dp))
                    .background(if (isNothing) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surface.copy(alpha = 0.7f))
                    .padding(10.dp)
            ) {
                Text(
                    text = if (isNothing) strings.varianceNothing else strings.varianceMaterial,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isNothing) SignalRed else MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = discrepancy.varianceDetails,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isNothing) strings.consensusNothing else strings.consensusMaterial,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = discrepancy.establishedConsensus,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
