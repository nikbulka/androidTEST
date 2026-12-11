package com.example.androidai.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.AppCard
import com.example.androidai.ui.components.AppCardHeader
import com.example.androidai.ui.components.AppCardIconContent
import com.example.androidai.ui.components.AppButton
import com.example.androidai.ui.components.AppButtonStyle
import com.example.androidai.ui.components.AppButtonShape
import com.example.androidai.ui.components.AppChartSegment
import com.example.androidai.ui.components.AppIconButton
import com.example.androidai.ui.components.AppIconButtonColor
import com.example.androidai.ui.components.AppIconButtonStyle
import com.example.androidai.ui.components.AppIconButtonWidth
import com.example.androidai.ui.components.AppButtonSize
import com.example.androidai.ui.components.AppListItem
import com.example.androidai.ui.components.AppListItemType
import com.example.androidai.ui.components.AppStatisticsChart
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AppTheme

private val quickActions = listOf(
    "Полное сканирование" to AppIconName.DocumentSearch,
    "Карантин" to AppIconName.Sciense,
    "Исключения" to AppIconName.Checklist,
)

@Composable
internal fun QuickActionsCard(onAction: (String) -> Unit, modifier: Modifier = Modifier) {
    AppCard(modifier = modifier, containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
        AppCardHeader(
            title = "Быстрые действия",
            action = { AppButton("Добавить", onClick = { onAction("Добавить действие") }, style = AppButtonStyle.Text, size = AppButtonSize.Small) },
        )
        LazyRow(
            modifier = Modifier.padding(top = 8.dp, bottom = 24.dp),
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(quickActions, key = { it.first }) { (title, icon) ->
                AppCard(
                    modifier = Modifier.widthIn(max = 256.dp).width(IntrinsicSize.Max),
                    onClick = { onAction(title) },
                ) {
                    AppCardIconContent(
                        title = title,
                        supportingText = null,
                        contentPadding = PaddingValues(12.dp),
                        iconRowHeight = 24.dp,
                        textSpacing = 24.dp,
                        titleStyle = MaterialTheme.typography.bodyMedium,
                        titleColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        icon = { AppIcon(icon, contentDescription = null, modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.onSurface) },
                    )
                }
            }
        }
    }
}

@Composable
internal fun VirusBasesRow(
    updated: String,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    state: VirusBasesState = VirusBasesState.Current,
    progress: Float = 0f,
    onStop: () -> Unit = {},
) {
    val card: @Composable (Modifier) -> Unit = { cardModifier ->
        AppCard(
            modifier = cardModifier.heightIn(min = 96.dp),
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            AppCardHeader(
                title = "Вирусные базы",
                titleIcon = when {
                    state.isUpdating -> ({ AppIcon(AppIconName.RefreshTwo, null, tint = MaterialTheme.colorScheme.primary) })
                    state == VirusBasesState.Stale -> ({ AppIcon(AppIconName.Warning, null, tint = MaterialTheme.colorScheme.error) })
                    else -> null
                },
                supportingText = when (state) {
                    VirusBasesState.Current -> "Обновлено: $updated"
                    VirusBasesState.Stale -> "Базы устарели"
                    else -> null
                },
                supportingColor = if (state == VirusBasesState.Stale) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                supportingIcon = if (state == VirusBasesState.Current) ({
                    AppIcon(AppIconName.Check, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                }) else null,
                supportingContent = if (state.isUpdating) ({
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
                        )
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
    val action: @Composable () -> Unit = {
        AppIconButton(
            label = if (state.isUpdating) "Остановить обновление баз" else "Обновить вирусные базы",
            onClick = if (state.isUpdating) onStop else onRefresh,
            style = AppIconButtonStyle.Filled,
            color = AppIconButtonColor.White,
            size = AppButtonSize.Large,
            width = if (state.isUpdating) AppIconButtonWidth.Default else AppIconButtonWidth.Narrow,
            shape = if (state.isUpdating) AppButtonShape.Square else AppButtonShape.Round,
            icon = { AppIcon(if (state.isUpdating) AppIconName.Stop else AppIconName.Refresh, contentDescription = null) },
        )
    }
    if (LocalDensity.current.fontScale >= 1.5f) {
        Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            card(Modifier.fillMaxWidth())
            Box(Modifier.align(Alignment.End)) { action() }
        }
    } else {
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            card(Modifier.weight(1f))
            action()
        }
    }
}

@Composable
internal fun StatisticsCard(onAction: (String) -> Unit, modifier: Modifier = Modifier) {
    val colors = AppTheme.colors.charts
    // Relative weights are measured from Figma arcs, not production event counts.
    val segments = listOf(
        AppChartSegment("SpIDerGuard", 113.876, MaterialTheme.colorScheme.primary, colors.greenSubtle, AppIconName.Guard),
        AppChartSegment("Фильтр звонков", 80.673, colors.blue, colors.blueSubtle, AppIconName.MobileFilter),
        AppChartSegment("URL-фильтр", 65.102, colors.pink, colors.pinkSubtle, AppIconName.Url),
        AppChartSegment("Другое", 96.923, colors.graySubtle, colors.graySubtle, AppIconName.SquareDot, colors.gray),
    )
    AppCard(modifier = modifier, containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
        AppCardHeader(
            title = "Статистика",
            action = { AppButton("Добавить", onClick = { onAction("Добавить статистику") }, style = AppButtonStyle.Text, size = AppButtonSize.Small) },
        )
        AppStatisticsChart(
            title = "СОБЫТИЯ КОМПОНЕНТОВ",
            summary = "2 928",
            segments = segments,
            onSegmentClick = { (label) -> onAction(label) },
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 20.dp),
        )
    }
}

private data class EventExample(val id: String, val title: String, val description: String, val icon: AppIconName)

private val eventExamples = listOf(
    EventExample("scan", "Полная проверка", "Проверка завершена\nОбъектов: 0", AppIconName.DocumentSearch),
    EventExample("guard-on", "SpIDer Guard", "Постоянная защита устройства включена", AppIconName.HardDrive),
    EventExample("url", "example.com", "Ресурс заблокирован\nКатегория: Насилие", AppIconName.Language),
    EventExample("guard-again", "SpIDer Guard", "Постоянная защита устройства включена", AppIconName.HardDrive),
)

@Composable
internal fun EventsCard(onAction: (String) -> Unit, modifier: Modifier = Modifier) {
    AppCard(modifier = modifier, containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
        AppCardHeader(
            title = "Журнал событий",
            action = { AppButton("Все записи", onClick = { onAction("Все записи журнала") }, style = AppButtonStyle.Text, size = AppButtonSize.Small) },
        )
        Column(Modifier.padding(top = 16.dp, bottom = 12.dp)) {
            eventExamples.forEach { event ->
                AppListItem(
                    headline = event.title,
                    supportingText = event.description,
                    trailingText = "01.01.2024",
                    type = AppListItemType.ThreeLine,
                    leadingContent = { AppIcon(event.icon, contentDescription = null) },
                    onClick = { onAction(event.title + ": " + event.description) },
                )
            }
        }
    }
}
