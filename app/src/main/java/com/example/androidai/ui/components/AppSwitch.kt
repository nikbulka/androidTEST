package com.example.androidai.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.theme.AppTheme

/**
 * Material 3 switch matching the UI Kit's 52x32 dp track and 16 dp icon slot.
 * Native Material interactions retain the minimum 48 dp touch target and switch role.
 * The caller owns [checked]. Pass null for [onCheckedChange] when an enclosing
 * toggleable setting row owns the single interaction target.
 *
 * Supply [contentDescription] for a standalone switch, or null when the enclosing
 * row provides its label. [thumbContent] is resolved by the caller / Code Connect;
 * the component never assumes a specific checked or unchecked icon.
 */
@Composable
fun AppSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    thumbContent: @Composable (() -> Unit)? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val hovered by source.collectIsHoveredAsState()
    val focused by source.collectIsFocusedAsState()
    val pressed by source.collectIsPressedAsState()
    val scheme = MaterialTheme.colorScheme
    val tertiary = AppTheme.colors.schemes.surface.onSurfaceTertiary
    val activeThumb = if (enabled && (hovered || focused || pressed)) scheme.primaryContainer else scheme.onPrimary
    val accessibleModifier = if (contentDescription == null) modifier else modifier.semantics {
        this.contentDescription = contentDescription
    }
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = accessibleModifier,
        enabled = enabled,
        interactionSource = source,
        thumbContent = thumbContent?.let { slot ->
            { Box(Modifier.size(16.dp), contentAlignment = Alignment.Center) { slot() } }
        },
        colors = SwitchDefaults.colors(
            checkedThumbColor = activeThumb,
            checkedTrackColor = scheme.primary,
            checkedBorderColor = Color.Transparent,
            checkedIconColor = scheme.onPrimaryContainer,
            uncheckedThumbColor = tertiary,
            uncheckedTrackColor = scheme.surface,
            uncheckedBorderColor = tertiary,
            uncheckedIconColor = scheme.surface,
            disabledCheckedThumbColor = scheme.surface,
            disabledCheckedTrackColor = scheme.onSurface.copy(alpha = 0.1f),
            disabledCheckedBorderColor = Color.Transparent,
            disabledCheckedIconColor = scheme.onSurfaceVariant.copy(alpha = 0.38f),
            disabledUncheckedThumbColor = tertiary.copy(alpha = 0.38f),
            disabledUncheckedTrackColor = scheme.surface,
            disabledUncheckedBorderColor = scheme.onSurface.copy(alpha = 0.1f),
            disabledUncheckedIconColor = scheme.surface.copy(alpha = 0.38f),
        ),
    )
}
