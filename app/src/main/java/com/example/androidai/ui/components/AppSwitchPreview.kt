package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(name = "Switch · Light", widthDp = 412)
@Composable
fun AppSwitchLightPreview() {
    AndroidAiTheme(darkTheme = false) { SwitchGallery() }
}

@Preview(name = "Switch · Dark", widthDp = 412)
@Composable
fun AppSwitchDarkPreview() {
    AndroidAiTheme(darkTheme = true) { SwitchGallery() }
}

@Preview(name = "Switch · крупный текст", widthDp = 320, fontScale = 2f)
@Composable
fun AppSwitchLargeTextPreview() {
    AndroidAiTheme { SwitchGallery() }
}

@Composable
private fun SwitchGallery() {
    var checked by rememberSaveable { mutableStateOf(true) }
    Surface {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Интерактивный переключатель", style = MaterialTheme.typography.titleMedium)
            AppSwitch(checked, { checked = it }, contentDescription = "Тест защиты")
            Text(if (checked) "Включено" else "Выключено")
            listOf(true, false).forEach { enabled ->
                listOf(true, false).forEach { value ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                        AppSwitch(value, {}, contentDescription = "Без иконки", enabled = enabled)
                        AppSwitch(
                            value, {}, contentDescription = "С иконкой", enabled = enabled,
                            thumbContent = { AppIcon(if (value) AppIconName.Check else AppIconName.Close, contentDescription = null) },
                        )
                    }
                }
            }
        }
    }
}
