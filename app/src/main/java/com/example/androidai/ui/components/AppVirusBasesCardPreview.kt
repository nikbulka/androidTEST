package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(widthDp = 412)
@Composable
fun AppVirusBasesCardLightPreview() { VirusBasesCards(false) }

@Preview(widthDp = 412)
@Composable
fun AppVirusBasesCardDarkPreview() { VirusBasesCards(true) }

@Preview(widthDp = 320, fontScale = 2f)
@Composable
fun AppVirusBasesCardLargeTextPreview() { VirusBasesCards(false) }

@Composable
private fun VirusBasesCards(dark: Boolean) {
    AndroidAiTheme(darkTheme = dark) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppVirusBasesState.entries.forEach { state ->
                    AppVirusBasesCard(
                        state = state,
                        supportingText = if (state == AppVirusBasesState.Stale) "Базы устарели" else "Обновлено: 17.04.25 12:30",
                        onRefresh = {},
                        onStop = {},
                        progress = 0.2f,
                    )
                }
            }
        }
    }
}
