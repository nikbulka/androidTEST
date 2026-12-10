package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(name = "main_shield · светлая тема", widthDp = 808)
@Composable
fun AppMainShieldLightPreview() {
    AndroidAiTheme(darkTheme = false) { ShieldGallery() }
}

@Preview(name = "main_shield · тёмная тема", widthDp = 808)
@Composable
fun AppMainShieldDarkPreview() {
    AndroidAiTheme(darkTheme = true) { ShieldGallery() }
}

@Composable
private fun ShieldGallery() {
    Surface(color = MaterialTheme.colorScheme.surface) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppMainShieldState.entries.forEach { state ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(state.name, style = MaterialTheme.typography.labelLarge)
                    AppMainShield(state = state, contentDescription = null)
                }
            }
        }
    }
}

@Preview(name = "main_shield · переключение состояния", widthDp = 412)
@Composable
fun AppMainShieldInteractivePreview() {
    AndroidAiTheme {
        var state by rememberSaveable { mutableStateOf(AppMainShieldState.Ok) }
        Surface(color = MaterialTheme.colorScheme.surface) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppMainShieldState.entries.forEach { option ->
                        AppChip(
                            label = option.name,
                            selected = state == option,
                            onClick = { state = option },
                        )
                    }
                }
                AppMainShield(state = state, contentDescription = null)
                // The visible status text describes the otherwise decorative illustration.
                Text(
                    text = when (state) {
                        AppMainShieldState.Ok -> "Устройство защищено"
                        AppMainShieldState.Warning -> "Защита требует внимания"
                        AppMainShieldState.Error -> "Обнаружена проблема защиты"
                    },
                    style = MaterialTheme.typography.titleLarge,
                )
            }
        }
    }
}

@Preview(name = "main_shield · ширина 124 dp", widthDp = 412)
@Composable
fun AppMainShieldScaledPreview() {
    AndroidAiTheme {
        Surface(color = MaterialTheme.colorScheme.primaryContainer) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AppMainShield(
                    state = AppMainShieldState.Ok,
                    contentDescription = "Устройство защищено",
                    modifier = Modifier.width(124.dp),
                )
                AppMainShield(
                    state = AppMainShieldState.Warning,
                    contentDescription = "Защита требует внимания",
                    modifier = Modifier.width(124.dp),
                )
            }
        }
    }
}
