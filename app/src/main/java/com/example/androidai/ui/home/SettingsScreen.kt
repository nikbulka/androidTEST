package com.example.androidai.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.AppButton
import com.example.androidai.ui.components.AppButtonSize
import com.example.androidai.ui.components.AppButtonStyle
import com.example.androidai.ui.components.AppCard
import com.example.androidai.ui.components.AppCardStyle
import com.example.androidai.ui.components.AppListItem
import com.example.androidai.ui.components.AppListItemType
import com.example.androidai.ui.components.AppSwitch
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName

/** Figma 649:10971. Entire switch rows form one accessible toggle target. */
@Composable
internal fun SettingsScreen(
    theme: String,
    connection: String,
    updates: String,
    flags: BooleanArray,
    onToggle: (Int, Boolean) -> Unit,
    onAction: (String) -> Unit,
    padding: PaddingValues,
) {
    val direction = LocalLayoutDirection.current
    LazyColumn(
        modifier = Modifier.fillMaxSize().consumeWindowInsets(padding),
        contentPadding = PaddingValues(
            start = padding.calculateStartPadding(direction) + 16.dp,
            end = padding.calculateEndPadding(direction) + 16.dp,
            top = padding.calculateTopPadding() + 16.dp,
            bottom = padding.calculateBottomPadding() + 16.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(28.dp),
    ) {
        item(key = "system") {
            SettingsGroup("СИСТЕМНЫЕ") {
                SettingAction("Язык", "Русский", onAction = onAction)
                SettingAction("Тема", theme, onAction = onAction)
            }
        }
        item(key = "network") {
            SettingsGroup("ИСПОЛЬЗОВАНИЕ СЕТИ") {
                SettingAction("Тип подключения", connection, onAction = onAction)
                SettingAction("Обновление вирусных баз", updates, arrow = true, onAction = onAction)
                SettingToggle("Отправка статистики в Dr.Web", flags[0]) { onToggle(0, it) }
            }
        }
        item(key = "security") {
            SettingsGroup("БЕЗОПАСНОСТЬ") {
                SettingAction("Пароль для входа", arrow = true, onAction = onAction)
                SettingAction("Использование отпечатка", arrow = true, onAction = onAction)
                SettingAction("Резервная копия (здесь?)", arrow = true, onAction = onAction)
                SettingAction("Сброс настроек до дефолтных (здесь?)", onAction = onAction)
            }
        }
        item(key = "notifications") {
            SettingsGroup("УВЕДОМЛЕНИЯ") {
                SettingToggle("Звуковые уведомления", flags[1]) { onToggle(1, it) }
                SettingAction("Вид панели уведомлений", arrow = true, onAction = onAction)
                SettingToggle("Уведомления об отсутствии угроз", flags[2]) { onToggle(2, it) }
                SettingToggle("Уведомлять о проблемах в системных приложениях", flags[3]) { onToggle(3, it) }
            }
        }
        item(key = "server") {
            SettingsGroup("СЕРВЕР ЦЕНТРАЛИЗОВАННОЙ ЗАЩИТЫ") {
                SettingAction("Подключение к серверу", arrow = true, onAction = onAction)
            }
        }
        item(key = "about") {
            AppButton(
                label = "О приложении",
                onClick = { onAction("О приложении") },
                style = AppButtonStyle.Text,
                size = AppButtonSize.Medium,
            )
        }
    }
}

@Composable
private fun SettingsGroup(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            title,
            modifier = Modifier.fillMaxWidth().semantics { heading() },
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        AppCard(modifier = Modifier.fillMaxWidth(), style = AppCardStyle.Elevated) { content() }
    }
}

@Composable
private fun SettingAction(
    title: String,
    supporting: String? = null,
    arrow: Boolean = false,
    onAction: (String) -> Unit,
) {
    AppListItem(
        headline = title,
        supportingText = supporting,
        type = if (supporting == null) AppListItemType.OneLine else AppListItemType.TwoLine,
        onClick = { onAction(title) },
        trailingContent = if (arrow) ({ AppIcon(AppIconName.ArrowRight, contentDescription = null) }) else null,
    )
}

@Composable
private fun SettingToggle(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    AppListItem(
        headline = title,
        modifier = Modifier.toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange),
        trailingContent = {
            AppSwitch(checked = checked, onCheckedChange = null, contentDescription = null)
        },
    )
}
