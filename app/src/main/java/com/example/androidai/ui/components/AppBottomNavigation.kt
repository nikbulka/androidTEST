package com.example.androidai.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

/**
 * Android UI Kit bottom navigation surface using Material 3 NavigationBar.
 *
 * Use 3–5 [AppBottomNavigationItem]s. [compact] is for icon-only navigation:
 * 48 dp high rather than Figma's 44 dp, preserving Android's minimum touch target.
 * Set compact=false when any item shows a label; the native bar has an 80 dp
 * minimum height and may grow with the text. The 56×32 dp Material 3 indicator
 * matches this UI Kit; selection colours come from the semantic theme.
 *
 * Insets are applied INSIDE the coloured surface, so its background reaches the
 * screen edge while the tabs remain outside the system navigation area. The inner
 * NavigationBar gets zero insets to avoid double padding. Parents should pass their
 * Scaffold padding to screen content, not add navigationBarsPadding to this bar.
 */
@Composable
fun AppBottomNavigation(
    modifier: Modifier = Modifier,
    compact: Boolean = true,
    windowInsets: WindowInsets = NavigationBarDefaults.windowInsets,
    content: @Composable RowScope.() -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        modifier = modifier,
        color = colors.surfaceContainerLow,
        contentColor = colors.onSurfaceVariant,
    ) {
        Column {
            HorizontalDivider(color = colors.outlineVariant)
            Box(Modifier.windowInsetsPadding(windowInsets)) {
                NavigationBar(
                    modifier = if (compact) Modifier.height(48.dp) else Modifier,
                    containerColor = colors.surfaceContainerLow,
                    contentColor = colors.onSurfaceVariant,
                    tonalElevation = 0.dp,
                    windowInsets = WindowInsets(0, 0, 0, 0),
                    content = content,
                )
            }
        }
    }
}

/**
 * A native Material 3 tab. Selection belongs to the caller; update it in [onClick].
 * [label] is required for accessibility even when [showLabel] is false.
 * Keep icon content descriptions null when the enclosing tab supplies the label.
 * Optional [badge] content is composed via Material 3 BadgedBox.
 */
@Composable
fun RowScope.AppBottomNavigationItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showLabel: Boolean = false,
    badge: @Composable (() -> Unit)? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    require(label.isNotBlank()) { "A navigation tab needs a non-blank accessibility label" }
    val colors = MaterialTheme.colorScheme
    val itemModifier = if (showLabel) modifier else modifier.semantics {
        contentDescription = label
    }
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        modifier = itemModifier,
        enabled = enabled,
        icon = {
            if (badge == null) {
                icon()
            } else {
                BadgedBox(badge = { badge() }) { icon() }
            }
        },
        label = if (showLabel) ({ Text(label, style = MaterialTheme.typography.labelMedium) }) else null,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = colors.onPrimaryContainer,
            selectedTextColor = colors.onPrimaryContainer,
            indicatorColor = colors.primaryContainer,
            unselectedIconColor = colors.onSurfaceVariant,
            unselectedTextColor = colors.onSurfaceVariant,
        ),
        interactionSource = interactionSource,
    )
}
