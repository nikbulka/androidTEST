package com.example.androidai.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.theme.AppTheme

enum class AppCardStyle { Filled, Outlined, Elevated }

/**
 * Android UI Kit card surface, backed by Material 3 [Card].
 *
 * Content owns its layout; the card adds no padding unless [contentPadding] is supplied.
 * Filled uses surfaceContainerHigh; Outlined and Elevated use surfaceContainerLow.
 * Pass [containerColor] for explicit surface overrides in the screen design.
 *
 * A null [onClick] creates a passive container with no click semantics or ripple. Provide
 * [selected] only for selectable cards and update it in the caller. A selected card has
 * the UI Kit's 2 dp primary border. Hover, focus, press and drag use Material 3 interactions.
 * [enabled] applies to the card's own click; nested actions manage their own enabled state.
 */
@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    style: AppCardStyle = AppCardStyle.Filled,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    selected: Boolean? = null,
    containerColor: Color = Color.Unspecified,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    interactionSource: MutableInteractionSource? = null,
    shape: Shape = AppTheme.shapes.card,
    border: BorderStroke? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AppCardDefaults.colors(style, containerColor)
    val elevation = when (style) {
        AppCardStyle.Filled -> CardDefaults.cardElevation()
        AppCardStyle.Outlined -> CardDefaults.outlinedCardElevation()
        AppCardStyle.Elevated -> CardDefaults.elevatedCardElevation()
    }
    val cardBorder = when {
        selected == true -> BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        border != null -> border
        style == AppCardStyle.Outlined -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        else -> null
    }
    val cardModifier = if (selected == null) modifier else modifier.semantics {
        this.selected = selected
    }
    val paddedContent: @Composable ColumnScope.() -> Unit = {
        Column(Modifier.padding(contentPadding), content = content)
    }
    if (onClick == null) {
        Card(
            modifier = cardModifier,
            shape = shape,
            colors = colors,
            elevation = elevation,
            border = cardBorder,
            content = paddedContent,
        )
    } else {
        Card(
            onClick = onClick,
            modifier = cardModifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation,
            border = cardBorder,
            interactionSource = interactionSource,
            content = paddedContent,
        )
    }
}

object AppCardDefaults {
    @Composable
    fun colors(
        style: AppCardStyle = AppCardStyle.Filled,
        containerColor: Color = Color.Unspecified,
    ): CardColors {
        val scheme = MaterialTheme.colorScheme
        val background = if (containerColor != Color.Unspecified) containerColor else when (style) {
            AppCardStyle.Filled -> scheme.surfaceContainerHigh
            AppCardStyle.Outlined, AppCardStyle.Elevated -> scheme.surfaceContainerLow
        }
        // Keep Material 3's disabled content/container treatment for each style.
        return when (style) {
            AppCardStyle.Filled -> CardDefaults.cardColors(
                containerColor = background,
                contentColor = scheme.onSurface,
            )
            AppCardStyle.Outlined -> CardDefaults.outlinedCardColors(
                containerColor = background,
                contentColor = scheme.onSurface,
            )
            AppCardStyle.Elevated -> CardDefaults.elevatedCardColors(
                containerColor = background,
                contentColor = scheme.onSurface,
            )
        }
    }
}
