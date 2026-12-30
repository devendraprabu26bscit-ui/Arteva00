package com.arteva.folkarts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.arteva.folkarts.data.AppSettings
import com.arteva.folkarts.data.SettingsStore
import com.arteva.folkarts.data.ThemeMode
import com.arteva.folkarts.ui.screens.MainShellScreen
import com.arteva.folkarts.ui.screens.OnboardingScreen
import com.arteva.folkarts.ui.screens.SplashScreen
import com.arteva.folkarts.ui.theme.ArtevaTheme

private enum class AppDestination {
    SPLASH,
    ONBOARDING,
    HOME
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsStore = remember { SettingsStore(applicationContext) }
            var settings by remember { mutableStateOf(settingsStore.load()) }

            fun updateSettings(newSettings: AppSettings) {
                settings = newSettings
                settingsStore.save(newSettings)
            }

            val useDarkTheme = when (settings.themeMode) {
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            ArtevaTheme(
                darkTheme = useDarkTheme,
                fontScaleMultiplier = settings.fontScale.multiplier,
                language = settings.language
            ) {
                var destination by rememberSaveable { mutableStateOf(AppDestination.SPLASH) }

                AnimatedContent(
                    targetState = destination,
                    transitionSpec = {
                        (fadeIn(animationSpec = tween(550, easing = FastOutSlowInEasing)) +
                            scaleIn(
                                initialScale = 0.96f,
                                animationSpec = tween(550, easing = FastOutSlowInEasing)
                            ))
                            .togetherWith(
                                fadeOut(animationSpec = tween(450, easing = FastOutSlowInEasing)) +
                                    scaleOut(
                                        targetScale = 1.03f,
                                        animationSpec = tween(450, easing = FastOutSlowInEasing)
                                    )
                            )
                    },
                    label = "AppDestinationTransition"
                ) { current ->
                    when (current) {
                        AppDestination.SPLASH -> {
                            SplashScreen(
                                onSplashFinished = { destination = AppDestination.ONBOARDING }
                            )
                        }
                        AppDestination.ONBOARDING -> {
                            OnboardingScreen(
                                onFinished = { destination = AppDestination.HOME }
                            )
                        }
                        AppDestination.HOME -> {
                            MainShellScreen(
                                settings = settings,
                                onUpdateSettings = ::updateSettings
                            )
                        }
                    }
                }
            }
        }
    }
}
