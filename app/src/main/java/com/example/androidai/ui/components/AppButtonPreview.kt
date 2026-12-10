package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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

@Preview(name = "Кнопки · светлая тема", widthDp = 412)
@Composable
fun AppButtonLightPreview() {
    AndroidAiTheme(darkTheme = false) { ButtonGallery() }
}

@Preview(name = "Кнопки · тёмная тема", widthDp = 412)
@Composable
fun AppButtonDarkPreview() {
    AndroidAiTheme(darkTheme = true) { ButtonGallery() }
}

@Preview(name = "Кнопка · крупный текст", widthDp = 320, fontScale = 2f)
@Composable
fun AppButtonLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) {
        AppButton(
            label = "Добавить новое действие",
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { AppIcon(AppIconName.Add, contentDescription = null) },
            trailingIcon = { AppIcon(AppIconName.ArrowDropDown, contentDescription = null) },
        )
    }
}

@Preview(name = "Кнопки · размеры UI Kit", widthDp = 412)
@Composable
fun AppButtonSizesPreview() {
    AndroidAiTheme(darkTheme = false) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppButtonSize.entries.forEach { size ->
                AppButton(
                    label = size.name,
                    onClick = {},
                    size = size,
                    shape = AppButtonShape.Square,
                    leadingIcon = { AppIcon(AppIconName.Add, contentDescription = null) },
                )
            }
        }
    }
}

@Composable
private fun ButtonGallery() {
    var count by rememberSaveable { mutableIntStateOf(0) }
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppTextButton("Добавить", onClick = { count++ })
                AppTextButton("Все записи", onClick = { count++ })
                AppTextButton("Недоступно", onClick = {}, enabled = false)
            }
            AppButtonStyle.entries.forEach { style ->
                AppButton(
                    label = style.name,
                    onClick = { count++ },
                    style = style,
                    leadingIcon = { AppIcon(AppIconName.Add, contentDescription = null) },
                    trailingIcon = { AppIcon(AppIconName.ArrowDropDown, contentDescription = null) },
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppButton("Удалить", onClick = { count++ }, color = AppButtonColor.Error)
                AppButton("Внимание", onClick = { count++ }, color = AppButtonColor.Alert)
            }
            Surface(color = MaterialTheme.colorScheme.primary) {
                Row(Modifier.fillMaxWidth()) {
                    AppIconButton(
                        label = "Профиль",
                        onClick = { count++ },
                        color = AppIconButtonColor.White,
                    ) { AppIcon(AppIconName.AccountCircle, contentDescription = null) }
                    AppIconButton(
                        label = "Уведомления",
                        onClick = { count++ },
                        color = AppIconButtonColor.White,
                    ) { AppIcon(AppIconName.Notifications, contentDescription = null) }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                AppCard(
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ) {
                    AppCardHeader(
                        title = "Вирусные базы",
                        supportingText = "Обновлено: 17.04.25 12:30",
                    )
                }
                AppIconButton(
                    label = "Обновить вирусные базы",
                    onClick = { count++ },
                    style = AppIconButtonStyle.Filled,
                    color = AppIconButtonColor.White,
                    size = AppButtonSize.Large,
                    width = AppIconButtonWidth.Narrow,
                ) { AppIcon(AppIconName.Refresh, contentDescription = null) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AppIconButton("Добавить", onClick = { count++ }) {
                    AppIcon(AppIconName.Add, contentDescription = null)
                }
                AppIconButton(
                    "Добавить",
                    onClick = { count++ },
                    style = AppIconButtonStyle.Outlined,
                    shape = AppButtonShape.Square,
                ) { AppIcon(AppIconName.Add, contentDescription = null) }
                AppIconButton("Недоступно", onClick = {}, enabled = false) {
                    AppIcon(AppIconName.Add, contentDescription = null)
                }
            }
            Text("Нажатий: $count", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
