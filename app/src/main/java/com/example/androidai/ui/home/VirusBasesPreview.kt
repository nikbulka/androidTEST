package com.example.androidai.ui.home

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
fun VirusBasesLoadingLightPreview() { BasesFixture(false, VirusBasesState.UpdatingToStale) }

@Preview(widthDp = 412)
@Composable
fun VirusBasesLoadingDarkPreview() { BasesFixture(true, VirusBasesState.UpdatingToStale) }

@Preview(widthDp = 412)
@Composable
fun VirusBasesStaleLightPreview() { BasesFixture(false, VirusBasesState.Stale) }

@Preview(widthDp = 412)
@Composable
fun VirusBasesStaleDarkPreview() { BasesFixture(true, VirusBasesState.Stale) }

@Preview(widthDp = 320, fontScale = 2f)
@Composable
fun VirusBasesLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            Column(Modifier.padding(16.dp)) {
                VirusBasesRow("17.04.25 12:30", {}, state = VirusBasesState.UpdatingToStale, progress = 0.2f)
                VirusBasesRow("17.04.25 12:30", {}, state = VirusBasesState.Stale)
            }
        }
    }
}

@Composable
private fun BasesFixture(dark: Boolean, state: VirusBasesState) {
    AndroidAiTheme(darkTheme = dark) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            VirusBasesRow("17.04.25 12:30", {}, Modifier.padding(16.dp), state = state, progress = 0.2f)
        }
    }
}
