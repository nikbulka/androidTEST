package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(name = "Журнал событий · светлая тема", widthDp = 412)
@Composable
fun AppListItemLightPreview() {
    AndroidAiTheme(darkTheme = false) { EventListGallery() }
}

@Preview(name = "Журнал событий · тёмная тема", widthDp = 412)
@Composable
fun AppListItemDarkPreview() {
    AndroidAiTheme(darkTheme = true) { EventListGallery() }
}

@Preview(name = "Запись события · крупный текст", widthDp = 320, fontScale = 2f)
@Composable
fun AppListItemLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) {
        AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
            AppListItem(
                headline = "example.com",
                supportingText = "Ресурс заблокирован\nКатегория: Насилие",
                trailingText = "01.01.2024",
                type = AppListItemType.ThreeLine,
                leadingContent = { AppIcon(AppIconName.Language, contentDescription = null) },
            )
        }
    }
}

@Composable
private fun EventListGallery() {
    var opened by rememberSaveable { mutableIntStateOf(0) }
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                AppCardHeader(title = "Журнал событий")
                AppListItem(
                    headline = "Полная проверка",
                    supportingText = "Проверка завершена\nОбъектов: 0",
                    trailingText = "01.01.2024",
                    type = AppListItemType.ThreeLine,
                    leadingContent = { AppIcon(AppIconName.DocumentSearch, contentDescription = null) },
                    onClick = { opened++ },
                )
                AppListItem(
                    headline = "SpIDer Guard",
                    supportingText = "Постоянная защита устройства включена",
                    trailingText = "01.01.2024",
                    type = AppListItemType.ThreeLine,
                    leadingContent = { AppIcon(AppIconName.HardDrive, contentDescription = null) },
                    onClick = { opened++ },
                )
                AppListItem(
                    headline = "example.com",
                    supportingText = "Ресурс заблокирован\nКатегория: Насилие",
                    trailingText = "01.01.2024",
                    type = AppListItemType.ThreeLine,
                    leadingContent = { AppIcon(AppIconName.Language, contentDescription = null) },
                    onClick = { opened++ },
                )
                AppListItem(
                    headline = "SpIDer Guard",
                    supportingText = "Постоянная защита устройства включена",
                    trailingText = "01.01.2024",
                    type = AppListItemType.ThreeLine,
                    leadingContent = { AppIcon(AppIconName.HardDrive, contentDescription = null) },
                    onClick = { opened++ },
                )
            }
            AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                AppListItem(
                    headline = "Однострочный элемент",
                    leadingContent = { AppIcon(AppIconName.AccountCircle, contentDescription = null) },
                    showDivider = true,
                    onClick = { opened++ },
                )
                AppListItem(
                    headline = "Двухстрочный элемент",
                    supportingText = "Длинное описание сокращается до одной строки",
                    leadingContent = { AppIcon(AppIconName.AccountCircle, contentDescription = null) },
                    showDivider = true,
                    onClick = { opened++ },
                )
                AppListItem(
                    headline = "Недоступное действие",
                    enabled = false,
                    onClick = {},
                    leadingContent = { AppIcon(AppIconName.AccountCircle, contentDescription = null) },
                )
            }
            Text("Открыто записей: $opened", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
