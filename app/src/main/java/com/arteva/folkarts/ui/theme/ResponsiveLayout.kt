package com.arteva.folkarts.ui.theme

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/**
 * Returns an adaptive grid column count based on available screen width.
 */
@Composable
fun rememberAdaptiveColumns(): Int {
    val widthDp = LocalConfiguration.current.screenWidthDp
    return when {
        widthDp >= 840 -> 4
        widthDp >= 600 -> 3
        else -> 2
    }
}

/**
 * Returns a comfortable max content width so editorial screens never stretch awkwardly on tablets.
 */
@Composable
fun rememberMaxContentWidth(): Dp = 880.dp

/**
 * Centers content cleanly on wide/tablet screens while filling phone widths edge-to-edge.
 */
@Composable
fun ResponsiveContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val maxWidth = rememberMaxContentWidth()
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(modifier = Modifier.widthIn(max = maxWidth).fillMaxWidth()) {
            content()
        }
    }
}

/**
 * Subtle fade-and-rise entrance animation for cards and headers.
 */
@Composable
fun SmoothEntrance(
    delayMillis: Int = 0,
    content: @Composable () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        if (delayMillis > 0) delay(delayMillis.toLong())
        visible = true
    }
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(380, easing = FastOutSlowInEasing)) +
            slideInVertically(tween(380, easing = FastOutSlowInEasing)) { it / 10 }
    ) {
        content()
    }
}
