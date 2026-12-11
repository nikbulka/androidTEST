package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.components.icons.rotateWhileUpdating
import com.example.androidai.ui.theme.AppTheme

/** Visual states of the UI Kit's virus_base component. */
enum class AppVirusBasesState { Current, Stale, Updating }

/**
 * Virus database status and update action. [progress] is a fraction from 0 to 1.
 * The caller owns the update lifecycle, date and state; this component starts no work.
 * Optional slots preserve configurable nested icons/actions from Code Connect.
 * Large text moves the action below the status card.
 */
@Composable
fun AppVirusBasesCard(
    state: AppVirusBasesState,
    supportingText: String,
    onRefresh: () -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier,
    progress: Float = 0f,
    title: String = "Вирусные базы",
    titleIcon: @Composable (() -> Unit)? = when (state) {
        AppVirusBasesState.Current -> null
        AppVirusBasesState.Stale -> ({ AppIcon(AppIconName.Warning, null) })
        AppVirusBasesState.Updating -> ({ AppIcon(AppIconName.RefreshTwo, null) })
    },
    supportingIcon: @Composable (() -> Unit)? = if (state == AppVirusBasesState.Current) ({
        AppIcon(AppIconName.Check, null)
    }) else null,
    action: @Composable (() -> Unit)? = null,
) {
    val card: @Composable (Modifier) -> Unit = { cardModifier ->
        AppCard(
            modifier = cardModifier.heightIn(min = 96.dp),
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            AppCardHeader(
                title = title,
                titleIcon = titleIcon?.let { icon -> ({
                    Box(Modifier.rotateWhileUpdating(active = state == AppVirusBasesState.Updating)) {
                        CompositionLocalProvider(
                            LocalContentColor provides if (state == AppVirusBasesState.Stale) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                            content = icon,
                        )
                    }
                }) },
                supportingText = if (state == AppVirusBasesState.Updating) null else supportingText,
                supportingColor = if (state == AppVirusBasesState.Stale) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                supportingIcon = supportingIcon,
                supportingContent = if ((state == AppVirusBasesState.Updating)) ({
                    Row(
                        modifier = Modifier.fillMaxWidth().heightIn(min = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        LinearProgressIndicator(
                            progress = { progress.coerceIn(0f, 1f) },
                            modifier = Modifier.weight(1f).height(4.dp),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.primaryContainer,
                            gapSize = 6.dp,
                        ) {}
                        Text(
                            text = "${(progress.coerceIn(0f, 1f) * 100).toInt()}%",
                            style = AppTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }) else null,
            )
        }
    }
    val actionContent: @Composable () -> Unit = action ?: {
        AppIconButton(
            label = if ((state == AppVirusBasesState.Updating)) "Остановить обновление баз" else "Обновить вирусные базы",
            onClick = if ((state == AppVirusBasesState.Updating)) onStop else onRefresh,
            style = AppIconButtonStyle.Filled,
            color = AppIconButtonColor.White,
            size = AppButtonSize.Large,
            width = if ((state == AppVirusBasesState.Updating)) AppIconButtonWidth.Default else AppIconButtonWidth.Narrow,
            shape = if ((state == AppVirusBasesState.Updating)) AppButtonShape.Square else AppButtonShape.Round,
            icon = { AppIcon(if ((state == AppVirusBasesState.Updating)) AppIconName.Stop else AppIconName.Refresh, contentDescription = null) },
        )
    }
    if (LocalDensity.current.fontScale >= 1.5f) {
        Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            card(Modifier.fillMaxWidth())
            Box(Modifier.align(Alignment.End)) { actionContent() }
        }
    } else {
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            card(Modifier.weight(1f))
            actionContent()
        }
    }
}
