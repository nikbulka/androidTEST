package com.example.androidai.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.theme.AppTheme

enum class AppButtonStyle { Filled, Text, Outlined }
enum class AppButtonShape { Round, Square }
enum class AppButtonColor { Accent, Secondary, White, Error, Alert }
enum class AppButtonSize { XSmall, Small, Medium, Large, XLarge }

/** Native Material 3 buttons with UI Kit colours, sizes and caller-owned icon slots.
 * The visual size may grow with the text; the touch target stays at least 48 dp.
 * Hover, focus, press and disabled behaviour are provided by Material 3.
 */
@Composable
fun AppButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: AppButtonStyle = AppButtonStyle.Filled,
    color: AppButtonColor = AppButtonColor.Accent,
    size: AppButtonSize = AppButtonSize.Small,
    shape: AppButtonShape = AppButtonShape.Round,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    val scheme = MaterialTheme.colorScheme
    val accent = when (color) {
        AppButtonColor.Accent -> scheme.primary
        AppButtonColor.Secondary -> scheme.onSurfaceVariant
        AppButtonColor.White -> scheme.onPrimary
        AppButtonColor.Error -> scheme.error
        AppButtonColor.Alert -> AppTheme.colors.schemes.alert.alert
    }
    val filledContainer = if (color == AppButtonColor.White) scheme.surfaceContainerLow else accent
    val filledContent = when (color) {
        AppButtonColor.Accent -> scheme.onPrimary
        AppButtonColor.Secondary -> scheme.surface
        AppButtonColor.White -> scheme.primary
        AppButtonColor.Error -> scheme.onError
        AppButtonColor.Alert -> AppTheme.colors.schemes.alert.onAlert
    }
    val height = buttonHeight(size)
    val nativePadding = ButtonDefaults.contentPaddingFor(height)
    val horizontalPadding = when (size) {
        AppButtonSize.XSmall -> 12.dp
        AppButtonSize.Small -> 16.dp
        AppButtonSize.Medium -> 24.dp
        AppButtonSize.Large -> 48.dp
        AppButtonSize.XLarge -> 64.dp
    }
    val padding = PaddingValues(
        start = horizontalPadding,
        top = nativePadding.calculateTopPadding(),
        end = horizontalPadding,
        bottom = nativePadding.calculateBottomPadding(),
    )
    val buttonModifier = modifier.minimumInteractiveComponentSize().heightIn(min = height)
    val buttonShape = appButtonShape(shape, size)
    val iconSize = ButtonDefaults.iconSizeFor(height)
    val iconSpacing = ButtonDefaults.iconSpacingFor(height)
    val content: @Composable RowScope.() -> Unit = {
        if (leadingIcon != null) {
            Box(Modifier.size(iconSize), contentAlignment = Alignment.Center) { leadingIcon() }
            Spacer(Modifier.width(iconSpacing))
        }
        Text(
            text = label,
            modifier = Modifier.weight(1f, fill = false),
            style = ButtonDefaults.textStyleFor(height),
            textAlign = TextAlign.Center,
        )
        if (trailingIcon != null) {
            Spacer(Modifier.width(iconSpacing))
            Box(Modifier.size(iconSize), contentAlignment = Alignment.Center) { trailingIcon() }
        }
    }
    when (style) {
        AppButtonStyle.Filled -> Button(
            onClick = onClick,
            modifier = buttonModifier,
            enabled = enabled,
            shape = buttonShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = filledContainer,
                contentColor = filledContent,
            ),
            contentPadding = padding,
            interactionSource = interactionSource,
            content = content,
        )
        AppButtonStyle.Text -> TextButton(
            onClick = onClick,
            modifier = buttonModifier,
            enabled = enabled,
            shape = buttonShape,
            colors = ButtonDefaults.textButtonColors(contentColor = accent),
            contentPadding = padding,
            interactionSource = interactionSource,
            content = content,
        )
        AppButtonStyle.Outlined -> OutlinedButton(
            onClick = onClick,
            modifier = buttonModifier,
            enabled = enabled,
            shape = buttonShape,
            colors = ButtonDefaults.outlinedButtonColors(contentColor = accent),
            border = ButtonDefaults.outlinedButtonBorder(enabled),
            contentPadding = padding,
            interactionSource = interactionSource,
            content = content,
        )
    }
}

/** Text-only action used in card headings; use AppButton for configurable variants. */
@Composable
fun AppTextButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    AppButton(label, onClick, modifier, style = AppButtonStyle.Text, enabled = enabled)
}

internal fun buttonHeight(size: AppButtonSize) = when (size) {
    AppButtonSize.XSmall -> ButtonDefaults.ExtraSmallContainerHeight
    AppButtonSize.Small -> ButtonDefaults.MinHeight
    AppButtonSize.Medium -> ButtonDefaults.MediumContainerHeight
    AppButtonSize.Large -> ButtonDefaults.LargeContainerHeight
    AppButtonSize.XLarge -> ButtonDefaults.ExtraLargeContainerHeight
}

@Composable
internal fun appButtonShape(shape: AppButtonShape, size: AppButtonSize): Shape =
    if (shape == AppButtonShape.Round) CircleShape else when (size) {
        AppButtonSize.XSmall -> IconButtonDefaults.extraSmallSquareShape
        AppButtonSize.Small -> IconButtonDefaults.smallSquareShape
        AppButtonSize.Medium -> IconButtonDefaults.mediumSquareShape
        AppButtonSize.Large -> IconButtonDefaults.largeSquareShape
        AppButtonSize.XLarge -> IconButtonDefaults.extraLargeSquareShape
    }
