package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.example.androidai.ui.theme.AppTheme

/**
 * Card heading from the screen's Head & Button / Head&Subhead content variants.
 * Slots belong to the caller. At large font sizes the action moves below the
 * heading so it does not squeeze the title into a narrow column.
 */
@Composable
fun AppCardHeader(
    title: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    supportingIcon: @Composable (() -> Unit)? = null,
    action: @Composable (() -> Unit)? = null,
    titleIcon: @Composable (() -> Unit)? = null,
    supportingColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    supportingContent: @Composable (() -> Unit)? = null,
) {
    if ((action != null) && (LocalDensity.current.fontScale >= 1.5f)) {
        Column(
            modifier = modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            CardHeadingText(title, supportingText, supportingIcon, titleIcon, supportingColor, supportingContent, Modifier.fillMaxWidth())
            Box(Modifier.align(Alignment.End)) { action() }
        }
    } else {
        Row(
            modifier = modifier.fillMaxWidth()
                .padding(start = 16.dp, end = if (action == null) 16.dp else 0.dp)
                .padding(vertical = if (action == null) 16.dp else 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CardHeadingText(title, supportingText, supportingIcon, titleIcon, supportingColor, supportingContent, Modifier.weight(1f))
            action?.invoke()
        }
    }
}

@Composable
private fun CardHeadingText(
    title: String,
    supportingText: String?,
    supportingIcon: @Composable (() -> Unit)?,
    titleIcon: @Composable (() -> Unit)?,
    supportingColor: Color,
    supportingContent: @Composable (() -> Unit)?,
    modifier: Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            titleIcon?.invoke()
            Text(
                title,
                modifier = Modifier.weight(1f),
                style = AppTheme.typography.titleLarge.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        if (supportingContent != null) {
            supportingContent()
        } else if (supportingText != null) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.primary) { supportingIcon?.invoke() }
                Text(
                    supportingText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = supportingColor,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}
