package com.example.androidai.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.androidai.R
import com.example.androidai.ui.theme.AppTheme

enum class AppChipType { Assistive, Filter, Input }

/**
 * Chips from Android UI Kit, using the application's semantic theme.
 *
 * Selection is hoisted: the caller updates [selected] in [onClick]. Assistive chips perform
 * an action and ignore [selected]. Filter chips replace the leading icon with a check when
 * selected; Input chips retain the provided icon. Icons are rendered in an 18 dp slot.
 *
 * Hover, focus and press follow Material 3 interactions. [interactionSource] can be hoisted
 * to observe these states. The visual minimum height is 32 dp; Material 3 keeps its accessible
 * touch target and permits the chip to grow with larger text. Optional [containerColor]
 * and [borderColor] customize the unselected appearance, for example a chart legend.
 */
@Composable
fun AppChip(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    type: AppChipType = AppChipType.Filter,
    selected: Boolean = false,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    interactionSource: MutableInteractionSource? = null,
    containerColor: Color = Color.Unspecified,
    borderColor: Color = Color.Unspecified,
    labelMaxLines: Int = 1,
) {
    require(labelMaxLines > 0) { "Chip labels need at least one line" }
    val colors = MaterialTheme.colorScheme
    val labelContent: @Composable () -> Unit = {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            maxLines = labelMaxLines,
            overflow = TextOverflow.Ellipsis,
        )
    }
    val startIcon = chipIconSlot(leadingIcon)
    val endIcon = chipIconSlot(trailingIcon)

    when (type) {
        AppChipType.Assistive -> AssistChip(
            onClick = onClick,
            label = labelContent,
            modifier = modifier,
            enabled = enabled,
            leadingIcon = startIcon,
            trailingIcon = endIcon,
            shape = AppTheme.shapes.chip,
            colors = AssistChipDefaults.assistChipColors(
                containerColor = containerColor,
                labelColor = colors.onSurfaceVariant,
                leadingIconContentColor = colors.onSurfaceVariant,
                trailingIconContentColor = colors.onSurfaceVariant,
            ),
            border = AssistChipDefaults.assistChipBorder(
                enabled = enabled,
                borderColor = borderColor.takeOrElse { colors.outlineVariant },
            ),
            interactionSource = interactionSource,
        )

        AppChipType.Filter -> FilterChip(
            selected = selected,
            onClick = onClick,
            label = labelContent,
            modifier = modifier,
            enabled = enabled,
            leadingIcon = if (selected) {
                {
                    Icon(
                        painter = painterResource(R.drawable.ic_chip_selected_check),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                }
            } else {
                startIcon
            },
            trailingIcon = endIcon,
            shape = AppTheme.shapes.chip,
            colors = FilterChipDefaults.filterChipColors(
                containerColor = containerColor,
                labelColor = colors.onSurfaceVariant,
                iconColor = colors.onSurfaceVariant,
                selectedContainerColor = colors.primaryContainer,
                selectedLabelColor = colors.onPrimaryContainer,
                selectedLeadingIconColor = colors.onPrimaryContainer,
                selectedTrailingIconColor = colors.onPrimaryContainer,
            ),
            border = FilterChipDefaults.filterChipBorder(
                enabled = enabled,
                selected = selected,
                borderColor = borderColor.takeOrElse { colors.outlineVariant },
            ),
            interactionSource = interactionSource,
        )

        AppChipType.Input -> InputChip(
            selected = selected,
            onClick = onClick,
            label = labelContent,
            modifier = modifier,
            enabled = enabled,
            leadingIcon = startIcon,
            trailingIcon = endIcon,
            shape = AppTheme.shapes.chip,
            colors = InputChipDefaults.inputChipColors(
                containerColor = containerColor,
                labelColor = colors.onSurfaceVariant,
                leadingIconColor = colors.onSurfaceVariant,
                trailingIconColor = colors.onSurfaceVariant,
                selectedContainerColor = colors.primaryContainer,
                selectedLabelColor = colors.onPrimaryContainer,
                selectedLeadingIconColor = colors.onPrimaryContainer,
                selectedTrailingIconColor = colors.onPrimaryContainer,
            ),
            border = InputChipDefaults.inputChipBorder(
                enabled = enabled,
                selected = selected,
                borderColor = borderColor.takeOrElse { colors.outlineVariant },
            ),
            interactionSource = interactionSource,
        )
    }
}

private fun chipIconSlot(
    content: @Composable (() -> Unit)?,
): (@Composable () -> Unit)? = content?.let {
    {
        Box(Modifier.size(18.dp), contentAlignment = Alignment.Center) {
            content()
        }
    }
}
