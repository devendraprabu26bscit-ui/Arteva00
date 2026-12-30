package com.arteva.folkarts.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.BrownUmber
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.CreamSurface
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

private enum class OnboardingArtwork {
    FOLK_ARTS,
    CULTURAL_HERITAGE,
    DISCOVER_TRADITIONAL
}

private data class OnboardingPage(
    val eyebrow: String,
    val title: String,
    val description: String,
    val artwork: OnboardingArtwork,
    val accent: Color
)

private val onboardingPages = listOf(
    OnboardingPage(
        eyebrow = "LIVING EXPRESSIONS",
        title = "Timeless Folk Arts",
        description = "Crafted by hand with natural pigments, clay, and rhythm — folk arts reflect everyday life, nature, and community stories passed down across generations.",
        artwork = OnboardingArtwork.FOLK_ARTS,
        accent = TerracottaPrimary
    ),
    OnboardingPage(
        eyebrow = "SHARED ROOTS",
        title = "Cultural Heritage",
        description = "Every motif, woven border, and carved pattern preserves a region's memory. Explore the history, symbolism, and rituals woven into living traditions.",
        artwork = OnboardingArtwork.CULTURAL_HERITAGE,
        accent = BrownUmber
    ),
    OnboardingPage(
        eyebrow = "EXPLORE & PRESERVE",
        title = "Discover Traditional Art",
        description = "Journey across diverse folk art forms, uncover master techniques, and celebrate the artisans keeping timeless heritage alive today.",
        artwork = OnboardingArtwork.DISCOVER_TRADITIONAL,
        accent = GoldAntique
    )
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val coroutineScope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == onboardingPages.lastIndex

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            // Top bar: page counter + Skip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "0${pagerState.currentPage + 1} / 0${onboardingPages.size}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                AnimatedVisibility(
                    visible = !isLastPage,
                    enter = fadeIn(tween(250)),
                    exit = fadeOut(tween(250))
                ) {
                    TextButton(onClick = onFinished) {
                        Text(
                            text = "Skip",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Swipeable pages
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) { pageIndex ->
                val pageOffset = (
                    (pagerState.currentPage - pageIndex) +
                        pagerState.currentPageOffsetFraction
                    ).absoluteValue

                OnboardingPageContent(
                    page = onboardingPages[pageIndex],
                    modifier = Modifier.graphicsLayer {
                        val scale = lerp(0.92f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                        val alphaValue = lerp(0.45f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                        scaleX = scale
                        scaleY = scale
                        alpha = alphaValue
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Page indicator dots
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(onboardingPages.size) { index ->
                    val isSelected = pagerState.currentPage == index
                    val width by animateDpAsState(
                        targetValue = if (isSelected) 28.dp else 8.dp,
                        animationSpec = tween(320, easing = FastOutSlowInEasing),
                        label = "indicatorWidth"
                    )
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .height(8.dp)
                            .width(width)
                            .clip(CircleShape)
                            .background(
                                if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outline
                                }
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Navigation buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (pagerState.currentPage > 0) {
                    OutlinedButton(
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(
                                    pagerState.currentPage - 1,
                                    animationSpec = tween(450, easing = FastOutSlowInEasing)
                                )
                            }
                        },
                        shape = MaterialTheme.shapes.medium,
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                        modifier = Modifier.height(52.dp)
                    ) {
                        Text(
                            text = "Back",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

                Button(
                    onClick = {
                        if (isLastPage) {
                            onFinished()
                        } else {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(
                                    pagerState.currentPage + 1,
                                    animationSpec = tween(450, easing = FastOutSlowInEasing)
                                )
                            }
                        }
                    },
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isLastPage) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            BrownEspresso
                        },
                        contentColor = CreamBackground
                    ),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                ) {
                    Text(
                        text = if (isLastPage) "Get Started" else "Next",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun OnboardingPageContent(
    page: OnboardingPage,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Framed artwork medallion card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(290.dp),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceVariant,
            shadowElevation = 1.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(
                        width = 1.dp,
                        color = ArtevaTheme.extendedColors.cardBorder,
                        shape = MaterialTheme.shapes.extraLarge
                    )
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                CreamSurface,
                                page.accent.copy(alpha = 0.12f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                when (page.artwork) {
                    OnboardingArtwork.FOLK_ARTS -> FolkArtsIllustration(
                        modifier = Modifier.size(210.dp)
                    )
                    OnboardingArtwork.CULTURAL_HERITAGE -> CulturalHeritageIllustration(
                        modifier = Modifier.size(210.dp)
                    )
                    OnboardingArtwork.DISCOVER_TRADITIONAL -> DiscoverArtIllustration(
                        modifier = Modifier.size(210.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(34.dp))

        // Eyebrow label with subtle gold lines
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(20.dp)
                    .height(1.5.dp)
                    .background(GoldAntique)
            )
            Text(
                text = page.eyebrow,
                style = MaterialTheme.typography.labelMedium,
                color = page.accent
            )
            Box(
                modifier = Modifier
                    .width(20.dp)
                    .height(1.5.dp)
                    .background(GoldAntique)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = page.title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = page.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Composable
private fun FolkArtsIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)

        // Warm halo backdrop
        drawCircle(
            color = TerracottaPrimary.copy(alpha = 0.14f),
            radius = w * 0.44f,
            center = center
        )
        drawCircle(
            color = GoldAntique.copy(alpha = 0.45f),
            radius = w * 0.40f,
            center = center,
            style = Stroke(width = 1.6.dp.toPx())
        )

        // Handcrafted terracotta vessel silhouette
        val potPath = Path().apply {
            moveTo(w * 0.40f, h * 0.25f)
            lineTo(w * 0.60f, h * 0.25f)
            lineTo(w * 0.56f, h * 0.34f)
            cubicTo(
                w * 0.78f, h * 0.44f,
                w * 0.76f, h * 0.76f,
                w * 0.56f, h * 0.80f
            )
            lineTo(w * 0.44f, h * 0.80f)
            cubicTo(
                w * 0.24f, h * 0.76f,
                w * 0.22f, h * 0.44f,
                w * 0.44f, h * 0.34f
            )
            close()
        }
        drawPath(
            path = potPath,
            brush = Brush.verticalGradient(
                colors = listOf(TerracottaPrimary, TerracottaDeep)
            )
        )

        // Rim highlight
        drawRoundRect(
            color = GoldAntique,
            topLeft = Offset(w * 0.37f, h * 0.22f),
            size = Size(w * 0.26f, h * 0.05f),
            cornerRadius = CornerRadius(12f, 12f)
        )

        // Decorative painted folk diamond band across vessel
        for (i in -1..1) {
            val cx = center.x + i * (w * 0.11f)
            val cy = h * 0.56f
            val d = Path().apply {
                moveTo(cx, cy - h * 0.06f)
                lineTo(cx + w * 0.045f, cy)
                lineTo(cx, cy + h * 0.06f)
                lineTo(cx - w * 0.045f, cy)
                close()
            }
            drawPath(
                path = d,
                color = if (i == 0) GoldChampagne else CreamBackground.copy(alpha = 0.85f),
                style = Stroke(width = 2.dp.toPx(), join = StrokeJoin.Round)
            )
        }

        // Cream horizontal folk borders
        drawLine(
            color = CreamBackground.copy(alpha = 0.7f),
            start = Offset(w * 0.31f, h * 0.45f),
            end = Offset(w * 0.69f, h * 0.45f),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawLine(
            color = GoldAntique,
            start = Offset(w * 0.33f, h * 0.67f),
            end = Offset(w * 0.67f, h * 0.67f),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun CulturalHeritageIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)

        // Outer circular tapestry frame
        drawCircle(
            color = BrownUmber.copy(alpha = 0.12f),
            radius = w * 0.44f,
            center = center
        )

        // Heritage arch outline
        val archPath = Path().apply {
            moveTo(w * 0.24f, h * 0.80f)
            lineTo(w * 0.24f, h * 0.48f)
            cubicTo(
                w * 0.24f, h * 0.24f,
                w * 0.50f, h * 0.14f,
                w * 0.50f, h * 0.14f
            )
            cubicTo(
                w * 0.50f, h * 0.14f,
                w * 0.76f, h * 0.24f,
                w * 0.76f, h * 0.48f
            )
            lineTo(w * 0.76f, h * 0.80f)
            close()
        }
        drawPath(
            path = archPath,
            color = BrownEspresso.copy(alpha = 0.9f)
        )

        // Inner gold arch border
        val innerArch = Path().apply {
            moveTo(w * 0.30f, h * 0.76f)
            lineTo(w * 0.30f, h * 0.50f)
            cubicTo(
                w * 0.30f, h * 0.31f,
                w * 0.50f, h * 0.22f,
                w * 0.50f, h * 0.22f
            )
            cubicTo(
                w * 0.50f, h * 0.22f,
                w * 0.70f, h * 0.31f,
                w * 0.70f, h * 0.50f
            )
            lineTo(w * 0.70f, h * 0.76f)
            close()
        }
        drawPath(
            path = innerArch,
            color = GoldAntique,
            style = Stroke(width = 2.dp.toPx())
        )

        // Woven diamond mandala inside the arch
        val diamond = Path().apply {
            moveTo(w * 0.50f, h * 0.38f)
            lineTo(w * 0.62f, h * 0.54f)
            lineTo(w * 0.50f, h * 0.70f)
            lineTo(w * 0.38f, h * 0.54f)
            close()
        }
        drawPath(
            path = diamond,
            color = TerracottaPrimary
        )
        drawPath(
            path = diamond,
            color = GoldChampagne,
            style = Stroke(width = 2.dp.toPx(), join = StrokeJoin.Round)
        )
        drawCircle(
            color = GoldChampagne,
            radius = w * 0.045f,
            center = Offset(w * 0.50f, h * 0.54f)
        )

        // Base plinth
        drawRoundRect(
            color = GoldAntique,
            topLeft = Offset(w * 0.18f, h * 0.79f),
            size = Size(w * 0.64f, h * 0.045f),
            cornerRadius = CornerRadius(8f, 8f)
        )
    }
}

@Composable
private fun DiscoverArtIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)

        // Concentric exploration rings
        drawCircle(
            color = GoldAntique.copy(alpha = 0.14f),
            radius = w * 0.44f,
            center = center
        )
        drawCircle(
            color = BrownUmber.copy(alpha = 0.35f),
            radius = w * 0.36f,
            center = center,
            style = Stroke(width = 1.8.dp.toPx())
        )

        // Eight-pointed cultural compass starburst
        for (i in 0 until 8) {
            rotate(degrees = i * 45f, pivot = center) {
                val isPrimary = i % 2 == 0
                val petalLength = if (isPrimary) w * 0.33f else w * 0.22f
                val petalWidth = if (isPrimary) w * 0.075f else w * 0.05f
                val ray = Path().apply {
                    moveTo(center.x, center.y - petalLength)
                    lineTo(center.x + petalWidth, center.y)
                    lineTo(center.x, center.y + petalLength * 0.2f)
                    lineTo(center.x - petalWidth, center.y)
                    close()
                }
                drawPath(
                    path = ray,
                    color = if (isPrimary) TerracottaPrimary else GoldAntique.copy(alpha = 0.9f)
                )
            }
        }

        // Center golden sun medallion
        drawCircle(
            color = CreamBackground,
            radius = w * 0.12f,
            center = center
        )
        drawCircle(
            color = GoldAntique,
            radius = w * 0.09f,
            center = center
        )
        drawCircle(
            color = BrownEspresso,
            radius = w * 0.035f,
            center = center
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingScreenPreview() {
    ArtevaTheme {
        OnboardingScreen(onFinished = {})
    }
}
