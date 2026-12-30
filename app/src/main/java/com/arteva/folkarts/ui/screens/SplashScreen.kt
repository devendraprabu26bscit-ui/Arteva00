package com.arteva.folkarts.ui.screens

import android.app.Activity
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        DisposableEffect(view) {
            val window = (view.context as Activity).window
            val insetsController = WindowCompat.getInsetsController(window, view)
            val prevStatusLight = insetsController.isAppearanceLightStatusBars
            val prevNavLight = insetsController.isAppearanceLightNavigationBars
            insetsController.isAppearanceLightStatusBars = false
            insetsController.isAppearanceLightNavigationBars = false
            onDispose {
                insetsController.isAppearanceLightStatusBars = prevStatusLight
                insetsController.isAppearanceLightNavigationBars = prevNavLight
            }
        }
    }

    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.68f) }
    val dividerScale = remember { Animatable(0f) }
    val titleAlpha = remember { Animatable(0f) }
    val titleOffsetY = remember { Animatable(22f) }
    val subtitleAlpha = remember { Animatable(0f) }
    val subtitleOffsetY = remember { Animatable(18f) }
    val backdropAlpha = remember { Animatable(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "ambient")
    val ambientRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 36000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ambientRotation"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    LaunchedEffect(Unit) {
        launch {
            backdropAlpha.animateTo(1f, animationSpec = tween(700, easing = FastOutSlowInEasing))
        }
        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(650, easing = FastOutSlowInEasing))
        }
        launch {
            logoScale.animateTo(
                1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        delay(260)
        launch {
            titleAlpha.animateTo(1f, animationSpec = tween(600, easing = FastOutSlowInEasing))
        }
        launch {
            titleOffsetY.animateTo(0f, animationSpec = tween(650, easing = FastOutSlowInEasing))
        }
        delay(180)
        launch {
            dividerScale.animateTo(1f, animationSpec = tween(550, easing = FastOutSlowInEasing))
        }
        delay(140)
        launch {
            subtitleAlpha.animateTo(1f, animationSpec = tween(600, easing = FastOutSlowInEasing))
        }
        launch {
            subtitleOffsetY.animateTo(0f, animationSpec = tween(650, easing = FastOutSlowInEasing))
        }
        delay(1500)
        onSplashFinished()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        TerracottaPrimary,
                        TerracottaDeep,
                        BrownEspresso
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Subtle rotating folk geometric mandala behind the logo
        Canvas(
            modifier = Modifier
                .size(340.dp)
                .alpha(backdropAlpha.value)
        ) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = size.minDimension / 2f
            val goldLine = GoldAntique.copy(alpha = 0.14f)

            drawCircle(
                color = goldLine,
                radius = radius * 0.96f,
                center = center,
                style = Stroke(width = 1.5.dp.toPx())
            )
            drawCircle(
                color = GoldAntique.copy(alpha = 0.08f),
                radius = radius * 0.72f,
                center = center,
                style = Stroke(width = 1.dp.toPx())
            )

            rotate(degrees = ambientRotation, pivot = center) {
                for (i in 0 until 8) {
                    rotate(degrees = i * 45f, pivot = center) {
                        val diamond = Path().apply {
                            moveTo(center.x, center.y - radius * 0.92f)
                            lineTo(center.x + radius * 0.12f, center.y - radius * 0.72f)
                            lineTo(center.x, center.y - radius * 0.56f)
                            lineTo(center.x - radius * 0.12f, center.y - radius * 0.72f)
                            close()
                        }
                        drawPath(
                            path = diamond,
                            color = goldLine,
                            style = Stroke(width = 1.2.dp.toPx())
                        )
                    }
                }
            }
        }

        // Main centered brand lockup
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        ) {
            ArtevaLogoMark(
                modifier = Modifier
                    .size(116.dp)
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
            )

            Spacer(modifier = Modifier.height(26.dp))

            Text(
                text = "ARTEVA",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 6.sp,
                    fontSize = 42.sp
                ),
                color = CreamBackground,
                modifier = Modifier
                    .alpha(titleAlpha.value)
                    .offset(y = titleOffsetY.value.dp)
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Ornamental gold divider expanding from center
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.graphicsLayer {
                    scaleX = dividerScale.value
                    alpha = dividerScale.value
                }
            ) {
                Box(
                    modifier = Modifier
                        .width(42.dp)
                        .height(1.2.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color.Transparent, GoldAntique)
                            )
                        )
                )
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .graphicsLayer { rotationZ = 45f }
                        .background(GoldAntique)
                )
                Box(
                    modifier = Modifier
                        .width(42.dp)
                        .height(1.2.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(GoldAntique, Color.Transparent)
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "FOLK ARTS & HERITAGE",
                style = MaterialTheme.typography.labelLarge.copy(
                    letterSpacing = 3.2.sp,
                    fontSize = 12.sp
                ),
                color = GoldChampagne.copy(alpha = 0.92f),
                modifier = Modifier
                    .alpha(subtitleAlpha.value)
                    .offset(y = subtitleOffsetY.value.dp)
            )
        }

        // Subtle animated heritage indicator at bottom
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 52.dp)
                .alpha(subtitleAlpha.value),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .alpha(pulseAlpha)
                    .background(GoldAntique, CircleShape)
            )
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .alpha(1.25f - pulseAlpha)
                    .background(CreamBackground.copy(alpha = 0.85f), CircleShape)
            )
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .alpha(pulseAlpha)
                    .background(GoldAntique, CircleShape)
            )
        }
    }
}

@Composable
private fun ArtevaLogoMark(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)

        // Outer gold halo ring
        drawCircle(
            color = GoldAntique.copy(alpha = 0.35f),
            radius = w * 0.48f,
            center = center,
            style = Stroke(width = 1.5.dp.toPx())
        )

        // Rotated square heritage frame
        val framePath = Path().apply {
            moveTo(w / 2f, h * 0.08f)
            lineTo(w * 0.92f, h / 2f)
            lineTo(w / 2f, h * 0.92f)
            lineTo(w * 0.08f, h / 2f)
            close()
        }
        drawPath(
            path = framePath,
            color = GoldAntique.copy(alpha = 0.9f),
            style = Stroke(width = 2.2.dp.toPx(), join = StrokeJoin.Round)
        )

        // Inner warm medallion
        val innerDiamond = Path().apply {
            moveTo(w / 2f, h * 0.16f)
            lineTo(w * 0.84f, h / 2f)
            lineTo(w / 2f, h * 0.84f)
            lineTo(w * 0.16f, h / 2f)
            close()
        }
        drawPath(
            path = innerDiamond,
            color = BrownEspresso.copy(alpha = 0.55f)
        )

        // Stylized "A" monogram inspired by classical arch & brush stroke
        val aPath = Path().apply {
            moveTo(w * 0.35f, h * 0.67f)
            lineTo(w * 0.5f, h * 0.30f)
            lineTo(w * 0.65f, h * 0.67f)
        }
        drawPath(
            path = aPath,
            color = CreamBackground,
            style = Stroke(
                width = 4.2.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // Crossbar diamond accent
        drawLine(
            color = GoldAntique,
            start = Offset(w * 0.41f, h * 0.55f),
            end = Offset(w * 0.59f, h * 0.55f),
            strokeWidth = 2.6.dp.toPx(),
            cap = StrokeCap.Round
        )

        // Crown dot above the apex
        drawCircle(
            color = GoldAntique,
            radius = w * 0.032f,
            center = Offset(w / 2f, h * 0.22f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    ArtevaTheme {
        SplashScreen(onSplashFinished = {})
    }
}
