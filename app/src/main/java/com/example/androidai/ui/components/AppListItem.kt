package com.example.androidai.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

enum class AppListItemType { OneLine, TwoLine, ThreeLine }

/**
 * Standard-density Android UI Kit item using Material 3's passive/clickable ListItem APIs.
 *
 * Minimum heights are 56/72/88 dp. ThreeLine keeps at least two supporting lines,
 * aligns slots at the top and allows longer text to grow. TwoLine truncates the
 * supporting line as in Figma; the full string remains available to accessibility.
 * Headline text is never limited to a fixed height.
 *
 * [leadingContent] and [trailingContent] are caller-owned slots.
 * [trailingText] is the compact date/count label; custom trailing content takes priority.
 * A null [onClick] is passive; otherwise native Material 3 handles click, ripple and
 * enabled semantics. Nested controls manage their own enabled state.
 */
@Composable
fun AppListItem(
    headline: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    overline: String? = null,
    trailingText: String? = null,
    type: AppListItemType = if (supportingText == null) AppListItemType.OneLine else AppListItemType.TwoLine,
    leadingContent: @Composable (() -> Unit)? = null,
    trailingContent: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    showDivider: Boolean = false,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    interactionSource: MutableInteractionSource? = null,
    supportingMaxLines: Int = if (type == AppListItemType.TwoLine) 1 else Int.MAX_VALUE,
    overlineStyle: TextStyle = MaterialTheme.typography.labelSmall,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = 16.dp,
        vertical = if (type == AppListItemType.ThreeLine) 12.dp else 8.dp,
    ),
) {
    val scheme = MaterialTheme.colorScheme
    val minimumHeight = when (type) {
        AppListItemType.OneLine -> 56.dp
        AppListItemType.TwoLine -> 72.dp
        AppListItemType.ThreeLine -> 88.dp
    }
    val stackedDate = if ((LocalDensity.current.fontScale >= 1.5f) && (trailingContent == null)) trailingText else null
    val supportingTextContent: (@Composable () -> Unit)? = if (
        (supportingText != null) && (type != AppListItemType.OneLine)
    ) {
        {
            Text(
                text = supportingText,
                style = MaterialTheme.typography.bodyMedium,
                minLines = if (type == AppListItemType.ThreeLine) 2 else 1,
                maxLines = supportingMaxLines,
                overflow = TextOverflow.Ellipsis,
            )
        }
    } else null
    val supporting: (@Composable () -> Unit)? = if (stackedDate == null) supportingTextContent else {
        {
            Column {
                supportingTextContent?.invoke()
                Text(stackedDate, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
    // The current Material 3 API uses 12 dp slot spacing; the UI Kit specifies 16 dp.
    val startContent: (@Composable () -> Unit)? = leadingContent?.let { slot ->
        { Box(Modifier.padding(end = 4.dp)) { slot() } }
    }
    val overlineContent: (@Composable () -> Unit)? = overline?.let { text ->
        { Text(text, style = overlineStyle) }
    }
    val endContent: (@Composable () -> Unit)? = trailingContent ?: trailingText?.takeIf { stackedDate == null }?.let { text ->
        {
            Text(
                text = text,
                modifier = Modifier.widthIn(max = 96.dp),
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.End,
            )
        }
    }
    val paddedEndContent: (@Composable () -> Unit)? = endContent?.let { slot ->
        { Box(Modifier.padding(start = 4.dp)) { slot() } }
    }
    val headlineContent: @Composable () -> Unit = {
        Text(headline, style = MaterialTheme.typography.bodyLarge)
    }
    val alignment = if (type == AppListItemType.ThreeLine) Alignment.Top else Alignment.CenterVertically
    val shapes = ListItemDefaults.shapes(
        shape = RectangleShape,
        selectedShape = RectangleShape,
        pressedShape = RectangleShape,
        focusedShape = RectangleShape,
        hoveredShape = RectangleShape,
        draggedShape = RectangleShape,
    )
    val colors = ListItemDefaults.colors(
        containerColor = containerColor,
        contentColor = scheme.onSurface,
        leadingContentColor = scheme.onSurfaceVariant,
        trailingContentColor = scheme.onSurfaceVariant,
        overlineContentColor = scheme.onSurfaceVariant,
        supportingContentColor = scheme.onSurfaceVariant,
        disabledContainerColor = containerColor,
    )
    Column(modifier = modifier) {
        if (onClick == null) {
            ListItem(
                modifier = Modifier.heightIn(min = minimumHeight),
                enabled = enabled,
                leadingContent = startContent,
                trailingContent = paddedEndContent,
                overlineContent = overlineContent,
                supportingContent = supporting,
                verticalAlignment = alignment,
                shapes = shapes,
                colors = colors,
                contentPadding = contentPadding,
                content = headlineContent,
            )
        } else {
            ListItem(
                onClick = onClick,
                modifier = Modifier.heightIn(min = minimumHeight),
                enabled = enabled,
                leadingContent = startContent,
                trailingContent = paddedEndContent,
                overlineContent = overlineContent,
                supportingContent = supporting,
                verticalAlignment = alignment,
                shapes = shapes,
                colors = colors,
                contentPadding = contentPadding,
                interactionSource = interactionSource,
                content = headlineContent,
            )
        }
        if (showDivider) HorizontalDivider(color = scheme.outlineVariant)
    }
}
