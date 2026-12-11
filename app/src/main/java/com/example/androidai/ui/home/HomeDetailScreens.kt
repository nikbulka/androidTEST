package com.example.androidai.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.androidai.R
import com.example.androidai.ui.components.AppButton
import com.example.androidai.ui.components.AppButtonColor
import com.example.androidai.ui.components.AppButtonSize
import com.example.androidai.ui.components.AppButtonStyle
import com.example.androidai.ui.components.AppCard
import com.example.androidai.ui.components.AppCardStyle
import com.example.androidai.ui.components.AppIconButton
import com.example.androidai.ui.components.AppIconButtonColor
import com.example.androidai.ui.components.AppIconButtonStyle
import com.example.androidai.ui.components.AppListItem
import com.example.androidai.ui.components.AppListItemType
import com.example.androidai.ui.components.AppTopBar
import com.example.androidai.ui.components.AppTopBarConfiguration
import com.example.androidai.ui.components.AppTopBarText
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.components.icons.rotateWhileUpdating

internal enum class HomeDetailPage { Notifications, QuickScan }

@Composable
private fun DetailTopBar(title: String, onBack: () -> Unit, onMore: (() -> Unit)? = null) {
    AppTopBar(
        configuration = AppTopBarConfiguration.Small,
        title = {
            ProvideTextStyle(MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium)) {
                AppTopBarText(title)
            }
        },
        navigationIcon = {
            AppIconButton(
                label = "Назад",
                onClick = onBack,
                style = AppIconButtonStyle.Standard,
                color = AppIconButtonColor.Default,
                size = AppButtonSize.Small,
                icon = { AppIcon(AppIconName.ArrowBack, null) },
            )
        },
        actions = {
            onMore?.let { action ->
                AppIconButton(
                    label = "Дополнительные действия",
                    onClick = action,
                    style = AppIconButtonStyle.Standard,
                    color = AppIconButtonColor.Default,
                    size = AppButtonSize.Small,
                    icon = { AppIcon(AppIconName.More, null) },
                )
            }
        },
    )
}

/** Local notification fixtures from Figma; this does not request notification permission. */
@Composable
internal fun NotificationsScreen(
    onBack: () -> Unit,
    onDetails: () -> Unit,
    onMore: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    Scaffold(
        modifier = modifier,
        containerColor = scheme.surfaceContainerLow,
        contentWindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom),
        topBar = { DetailTopBar("Уведомления", onBack, onMore) },
    ) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding),
            contentPadding = PaddingValues(bottom = 16.dp),
        ) {
            item(key = "stale") {
                val details: @Composable () -> Unit = {
                    AppButton(
                        label = "Подробнее",
                        onClick = onDetails,
                        style = AppButtonStyle.Text,
                        color = AppButtonColor.Accent,
                        size = AppButtonSize.Small,
                    )
                }
                AppListItem(
                    headline = "Вирусные базы устарели",
                    overline = "10.03.2026",
                    supportingText = "Обновите вирусные базы чтобы приложение работало корректно",
                    type = AppListItemType.ThreeLine,
                    supportingMaxLines = Int.MAX_VALUE,
                    overlineStyle = MaterialTheme.typography.labelMedium,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    trailingContent = if (LocalDensity.current.fontScale < 1.5f) details else null,
                )
                if (LocalDensity.current.fontScale >= 1.5f) {
                    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalAlignment = Alignment.End) { details() }
                }
            }
            item(key = "update-error") {
                NotificationItem("Ошибка при попытке обновления", "Ошибка попытки обновления")
            }
            item(key = "auto-update") {
                NotificationItem("Вирусные базы", "Запущено автоматическое обновление")
            }
        }
    }
}

@Composable
private fun NotificationItem(headline: String, supportingText: String) {
    AppListItem(
        headline = headline,
        overline = "10.03.2026",
        supportingText = supportingText,
        type = AppListItemType.TwoLine,
        supportingMaxLines = Int.MAX_VALUE,
        overlineStyle = MaterialTheme.typography.labelMedium,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
    )
}

/** The design's fixed 78% test state. No device scan or background work is started. */
@Composable
internal fun QuickScanScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        contentWindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom),
        topBar = { DetailTopBar("Быстрое сканирование", onBack) },
    ) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
        ) {
            item {
                AppCard(
                    modifier = Modifier.fillMaxWidth(),
                    style = AppCardStyle.Elevated,
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ) {
                    Column(
                        Modifier.fillMaxWidth().heightIn(min = 212.dp).padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        AppIcon(
                            resourceId = R.drawable.scan_refresh,
                            contentDescription = null,
                            modifier = Modifier.size(40.dp).rotateWhileUpdating(),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            "Выполняется быстрое сканирование",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "78%",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                        )
                        Spacer(Modifier.heightIn(min = 16.dp).weight(1f))
                        AppButton(
                            label = "Отмена",
                            onClick = onBack,
                            style = AppButtonStyle.Text,
                            color = AppButtonColor.Accent,
                            size = AppButtonSize.Small,
                        )
                    }
                }
            }
        }
    }
}
