package com.arteva.folkarts.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Density
import androidx.core.view.WindowCompat
import com.arteva.folkarts.data.AppLanguage

@Immutable
data class ArtevaExtendedColors(
    val gold: Color,
    val goldContainer: Color,
    val onGoldContainer: Color,
    val heroStart: Color,
    val heroEnd: Color,
    val cardBorder: Color
)

private val LightExtendedColors = ArtevaExtendedColors(
    gold = GoldAntique,
    goldContainer = GoldChampagne,
    onGoldContainer = BrownEspresso,
    heroStart = TerracottaPrimary,
    heroEnd = TerracottaDeep,
    cardBorder = CreamBorder
)

private val DarkExtendedColors = ArtevaExtendedColors(
    gold = GoldLight,
    goldContainer = GoldDarkContainer,
    onGoldContainer = GoldChampagne,
    heroStart = Color(0xFF6B2816),
    heroEnd = Color(0xFF3E1E14),
    cardBorder = DarkOutline
)

private val LocalArtevaColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = Color.White,
    primaryContainer = TerracottaSoft,
    onPrimaryContainer = BrownEspresso,
    secondary = BrownUmber,
    onSecondary = CreamBackground,
    secondaryContainer = BrownSoftContainer,
    onSecondaryContainer = BrownEspresso,
    tertiary = GoldAntique,
    onTertiary = BrownEspresso,
    tertiaryContainer = GoldChampagne,
    onTertiaryContainer = GoldBurnished,
    background = CreamBackground,
    onBackground = BrownEspresso,
    surface = CreamBackground,
    onSurface = BrownEspresso,
    surfaceVariant = CreamSurface,
    onSurfaceVariant = BrownCocoa,
    outline = CreamBorder,
    outlineVariant = CreamLinen,
    error = ErrorClay,
    onError = Color.White,
    errorContainer = ErrorClayContainer,
    onErrorContainer = BrownEspresso
)

private val DarkColorScheme = darkColorScheme(
    primary = TerracottaDark,
    onPrimary = DarkEspressoBackground,
    primaryContainer = TerracottaDarkContainer,
    onPrimaryContainer = WarmIvoryText,
    secondary = Color(0xFFCFA78E),
    onSecondary = DarkEspressoBackground,
    secondaryContainer = Color(0xFF3F2B21),
    onSecondaryContainer = WarmIvoryText,
    tertiary = GoldLight,
    onTertiary = DarkEspressoBackground,
    tertiaryContainer = GoldDarkContainer,
    onTertiaryContainer = GoldChampagne,
    background = DarkEspressoBackground,
    onBackground = WarmIvoryText,
    surface = DarkEspressoSurface,
    onSurface = WarmIvoryText,
    surfaceVariant = DarkEspressoVariant,
    onSurfaceVariant = WarmSandText,
    outline = DarkOutline,
    outlineVariant = Color(0xFF3A2A22)
)

object ArtevaTheme {
    val extendedColors: ArtevaExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalArtevaColors.current

    val strings: ArtevaStrings
        @Composable
        @ReadOnlyComposable
        get() = LocalArtevaStrings.current
}

@Composable
fun ArtevaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    fontScaleMultiplier: Float = 1.0f,
    language: AppLanguage = AppLanguage.ENGLISH,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors
    val strings = stringsForLanguage(language)
    val currentDensity = LocalDensity.current
    val scaledDensity = Density(
        density = currentDensity.density,
        fontScale = currentDensity.fontScale * fontScaleMultiplier
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(
        LocalArtevaColors provides extendedColors,
        LocalArtevaStrings provides strings,
        LocalDensity provides scaledDensity
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ArtevaTypography,
            shapes = ArtevaShapes,
            content = content
        )
    }
}
