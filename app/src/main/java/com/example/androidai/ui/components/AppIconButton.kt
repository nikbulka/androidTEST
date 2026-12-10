package com.example.androidai.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

enum class AppIconButtonStyle { Standard, Filled, Outlined }
enum class AppIconButtonColor { Default, Accent, White }
enum class AppIconButtonWidth { Narrow, Default, Wide }

/** Native Material 3 icon button. The required label describes the action to accessibility.
 * Size/width use Material 3 container metrics, including the 64×96 dp update action.
 * The caller supplies the icon; its own description should be null to avoid duplication.
 * White Filled uses surfaceContainerLow and primary; White Standard uses onPrimary.
 */
@Composable
fun AppIconButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: AppIconButtonStyle = AppIconButtonStyle.Standard,
    color: AppIconButtonColor = AppIconButtonColor.Default,
    size: AppButtonSize = AppButtonSize.Small,
    width: AppIconButtonWidth = AppIconButtonWidth.Default,
    shape: AppButtonShape = AppButtonShape.Round,
    enabled: Boolean = true,
    contentColor: Color = Color.Unspecified,
    interactionSource: MutableInteractionSource? = null,
    icon: @Composable () -> Unit,
) {
    require(label.isNotBlank()) { "An icon button needs a non-blank action label" }
    val scheme = MaterialTheme.colorScheme
    val widthOption = when (width) {
        AppIconButtonWidth.Narrow -> IconButtonDefaults.IconButtonWidthOption.Narrow
        AppIconButtonWidth.Default -> IconButtonDefaults.IconButtonWidthOption.Uniform
        AppIconButtonWidth.Wide -> IconButtonDefaults.IconButtonWidthOption.Wide
    }
    val containerSize = when (size) {
        AppButtonSize.XSmall -> IconButtonDefaults.extraSmallContainerSize(widthOption)
        AppButtonSize.Small -> IconButtonDefaults.smallContainerSize(widthOption)
        AppButtonSize.Medium -> IconButtonDefaults.mediumContainerSize(widthOption)
        AppButtonSize.Large -> IconButtonDefaults.largeContainerSize(widthOption)
        AppButtonSize.XLarge -> IconButtonDefaults.extraLargeContainerSize(widthOption)
    }
    val iconSize = when (size) {
        AppButtonSize.XSmall -> IconButtonDefaults.extraSmallIconSize
        AppButtonSize.Small -> IconButtonDefaults.smallIconSize
        AppButtonSize.Medium -> IconButtonDefaults.mediumIconSize
        AppButtonSize.Large -> IconButtonDefaults.largeIconSize
        AppButtonSize.XLarge -> IconButtonDefaults.extraLargeIconSize
    }
    val defaultContent = when {
        (style == AppIconButtonStyle.Filled) && (color == AppIconButtonColor.White) -> scheme.primary
        style == AppIconButtonStyle.Filled -> scheme.onPrimary
        color == AppIconButtonColor.White -> scheme.onPrimary
        color == AppIconButtonColor.Accent -> scheme.primary
        else -> scheme.onSurfaceVariant
    }
    val foreground = if (contentColor == Color.Unspecified) defaultContent else contentColor
    val background = if (color == AppIconButtonColor.White) scheme.surfaceContainerLow else scheme.primary
    val buttonModifier = modifier
        .minimumInteractiveComponentSize()
        .size(containerSize)
        .semantics { contentDescription = label }
    val buttonShape = appButtonShape(shape, size)
    val content: @Composable () -> Unit = {
        Box(Modifier.size(iconSize).clearAndSetSemantics {}, contentAlignment = Alignment.Center) { icon() }
    }
    when (style) {
        AppIconButtonStyle.Standard -> IconButton(
            onClick = onClick,
            modifier = buttonModifier,
            enabled = enabled,
            shape = buttonShape,
            colors = IconButtonDefaults.iconButtonColors(contentColor = foreground),
            interactionSource = interactionSource,
            content = content,
        )
        AppIconButtonStyle.Filled -> FilledIconButton(
            onClick = onClick,
            modifier = buttonModifier,
            enabled = enabled,
            shape = buttonShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = background,
                contentColor = foreground,
            ),
            interactionSource = interactionSource,
            content = content,
        )
        AppIconButtonStyle.Outlined -> OutlinedIconButton(
            onClick = onClick,
            modifier = buttonModifier,
            enabled = enabled,
            shape = buttonShape,
            colors = IconButtonDefaults.outlinedIconButtonColors(contentColor = foreground),
            border = IconButtonDefaults.outlinedIconButtonBorder(enabled),
            interactionSource = interactionSource,
            content = content,
        )
    }
}
