package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.DesignStyle
import com.example.ui.theme.LocalDesignStyle

private val LogoCanvasDark = Color(0xFF0B0D0C)

/**
 * Reusable NewsThing brand mark displaying the folded-paper and black-and-pink heart emblem
 * on its crisp #0B0D0C dark tile, framed to match Nothing OS vs Material You geometry.
 */
@Composable
fun NewsThingLogoBadge(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
    testTag: String? = "newsthing_brand_logo"
) {
    val isNothing = LocalDesignStyle.current == DesignStyle.NOTHING_OS
    val cornerRadius = if (isNothing) (size * 0.16f).coerceAtLeast(4.dp) else (size * 0.28f).coerceAtLeast(8.dp)
    val shape = RoundedCornerShape(cornerRadius)
    val borderColor = if (isNothing) {
        MaterialTheme.colorScheme.outline
    } else {
        MaterialTheme.colorScheme.outlineVariant
    }

    Box(
        modifier = modifier
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .size(size)
            .clip(shape)
            .background(LogoCanvasDark)
            .border(1.dp, borderColor, shape)
            .padding(2.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.newsthing_logo_1795784768721),
            contentDescription = "NewsThing folded paper and black-and-pink heart logo",
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape((cornerRadius - 2.dp).coerceAtLeast(2.dp))),
            contentScale = ContentScale.Crop
        )
    }
}
