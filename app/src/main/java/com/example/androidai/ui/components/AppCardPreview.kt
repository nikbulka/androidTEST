package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(name = "Карточки · светлая тема", widthDp = 412, heightDp = 850)
@Composable
fun AppCardLightPreview() {
    AndroidAiTheme(darkTheme = false) { CardGallery() }
}

@Preview(name = "Карточки · тёмная тема", widthDp = 412, heightDp = 850)
@Composable
fun AppCardDarkPreview() {
    AndroidAiTheme(darkTheme = true) { CardGallery() }
}

@Preview(name = "Карточка · крупный текст", widthDp = 320, fontScale = 2f)
@Composable
fun AppCardLargeTextPreview() {
    AndroidAiTheme {
        AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
            AppCardHeader(
                title = "Вирусные базы",
                supportingText = "Обновлено: 17.04.25 12:30",
                supportingIcon = {
                    AppIcon(AppIconName.Check, contentDescription = null)
                },
            )
        }
    }
}

@Composable
private fun CardGallery() {
    var selected by rememberSaveable { mutableStateOf(value = false) }
    var actionCount by rememberSaveable { mutableIntStateOf(0) }
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AppCardStyle.entries.forEach { style ->
                AppCard(
                    modifier = Modifier.fillMaxWidth(),
                    style = style,
                    contentPadding = PaddingValues(16.dp),
                ) {
                    Text(style.name, style = MaterialTheme.typography.titleMedium)
                    Text("Контейнер Material 3 · радиус 12 dp", style = MaterialTheme.typography.bodyMedium)
                }
            }
            AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                AppCardHeader(
                    title = "Вирусные базы",
                    supportingText = "Обновлено: 17.04.25 12:30",
                    supportingIcon = {
                        AppIcon(
                            icon = AppIconName.Check,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    },
                )
            }
            AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                AppCardHeader(
                    title = "Быстрые действия",
                    action = {
                        // Replace with AppTextButton when that component is implemented.
                        TextButton(onClick = { actionCount++ }) { Text("Добавить") }
                    },
                )
                Row(
                    modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    QuickActionExample("Полное сканирование", AppIconName.DocumentSearch) { actionCount++ }
                    QuickActionExample("Карантин", AppIconName.Sciense) { actionCount++ }
                }
            }
            AppCard(
                modifier = Modifier.fillMaxWidth(),
                selected = selected,
                onClick = { selected = !selected },
                contentPadding = PaddingValues(16.dp),
            ) {
                Text(if (selected) "Выбрано" else "Нажми, чтобы выбрать")
                Text("Действий: $actionCount", style = MaterialTheme.typography.bodyMedium)
            }
            AppCard(
                modifier = Modifier.fillMaxWidth(),
                style = AppCardStyle.Outlined,
                enabled = false,
                onClick = {},
                contentPadding = PaddingValues(16.dp),
            ) {
                Text("Недоступная карточка")
            }
        }
    }
}

@Composable
private fun QuickActionExample(label: String, icon: AppIconName, onClick: () -> Unit) {
    AppCard(
        modifier = Modifier.width(164.dp),
        onClick = onClick,
        contentPadding = PaddingValues(12.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
            AppIcon(icon, contentDescription = null, modifier = Modifier.size(24.dp))
            Text(label, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
