package com.example.androidai.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

private val LocalSemanticColors = staticCompositionLocalOf { LightSemanticColors }

object AppTheme {
    val colors: SemanticColors
        @Composable
        @ReadOnlyComposable
        get() = LocalSemanticColors.current

    val typography = AppTypography
    val shapes = AppShapes
}

private fun SemanticColors.toMaterialColorScheme(darkTheme: Boolean): ColorScheme {
    val base = if (darkTheme) darkColorScheme() else lightColorScheme()
    val primary = schemes.primary
    val secondary = schemes.secondary
    val tertiary = schemes.tertiary
    val surface = schemes.surface
    val error = schemes.error
    return base.copy(
        primary = primary.primary,
        onPrimary = primary.onPrimary,
        primaryContainer = primary.primaryContainer,
        onPrimaryContainer = primary.onPrimaryContainer,
        inversePrimary = primary.inversePrimary,
        primaryFixed = primary.primaryFixed,
        primaryFixedDim = primary.primaryFixedDim,
        onPrimaryFixed = primary.onPrimaryFixed,
        onPrimaryFixedVariant = primary.onPrimaryFixedVariant,
        secondary = secondary.secondary,
        onSecondary = secondary.onSecondary,
        secondaryContainer = secondary.secondaryContainer,
        onSecondaryContainer = secondary.onSecondaryContainer,
        secondaryFixed = secondary.secondaryFixed,
        secondaryFixedDim = secondary.secondaryFixedDim,
        onSecondaryFixed = secondary.onSecondaryFixed,
        onSecondaryFixedVariant = secondary.onSecondaryFixedVariant,
        tertiary = tertiary.tertiary,
        onTertiary = tertiary.onTertiary,
        tertiaryContainer = tertiary.tertiaryContainer,
        onTertiaryContainer = tertiary.onTertiaryContainer,
        tertiaryFixed = tertiary.tertiaryFixed,
        tertiaryFixedDim = tertiary.tertiaryFixedDim,
        onTertiaryFixed = tertiary.onTertiaryFixed,
        onTertiaryFixedVariant = tertiary.onTertiaryFixedVariant,
        background = schemes.background.background,
        onBackground = schemes.background.onBackground,
        surface = surface.surface,
        onSurface = surface.onSurface,
        surfaceVariant = surface.surfaceVariant,
        onSurfaceVariant = surface.onSurfaceVariant,
        surfaceTint = surface.surfaceTint,
        inverseSurface = surface.inverseSurface,
        inverseOnSurface = surface.inverseOnSurface,
        surfaceBright = surface.surfaceBright,
        surfaceDim = surface.surfaceDim,
        surfaceContainerLowest = surface.surfaceContainerLowest,
        surfaceContainerLow = surface.surfaceContainerLow,
        surfaceContainer = surface.surfaceContainer,
        surfaceContainerHigh = surface.surfaceContainerHigh,
        surfaceContainerHighest = surface.surfaceContainerHighest,
        error = error.error,
        onError = error.onError,
        errorContainer = error.errorContainer,
        onErrorContainer = error.onErrorContainer,
        outline = schemes.others.outline,
        outlineVariant = schemes.others.outlineVariant,
        scrim = schemes.others.scrim,
    )
}

private val LightMaterialColors = LightSemanticColors.toMaterialColorScheme(darkTheme = false)
private val DarkMaterialColors = DarkSemanticColors.toMaterialColorScheme(darkTheme = true)

@Composable
fun AndroidAiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkSemanticColors else LightSemanticColors
    CompositionLocalProvider(LocalSemanticColors provides colors) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkMaterialColors else LightMaterialColors,
            typography = AppMaterialTypography,
            shapes = AppMaterialShapes,
            content = content,
        )
    }
}
