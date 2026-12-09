package com.example.androidai.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
private fun ThemeSample() {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        shape = AppTheme.shapes.card,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Токены Dr.Web", style = AppTheme.typography.titleLargeEmphasized)
            Text("Цвета и типографика из Figma", style = MaterialTheme.typography.bodyLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Swatch(MaterialTheme.colorScheme.primary)
                Swatch(MaterialTheme.colorScheme.primaryContainer)
                Swatch(AppTheme.colors.schemes.alert.alert)
                Swatch(MaterialTheme.colorScheme.error)
            }
            Text("Цвета графиков", style = MaterialTheme.typography.labelLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Swatch(AppTheme.colors.charts.blue)
                Swatch(AppTheme.colors.charts.pink)
                Swatch(AppTheme.colors.charts.green)
                Swatch(AppTheme.colors.charts.gray)
            }
            Text("Состояние · 8% прозрачности", style = AppTheme.typography.bodySmallEmphasized)
            Box(
                Modifier.fillMaxWidth()
                    .background(AppTheme.colors.stateLayers.primary.opacity08)
                    .padding(12.dp),
            ) {
                Text("Primary / Opacity-08", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun Swatch(color: Color) {
    Box(Modifier.size(48.dp).background(color, AppTheme.shapes.card))
}

@Preview(name = "Токены — светлая тема", widthDp = 360)
@Composable
fun LightThemePreview() {
    AndroidAiTheme(darkTheme = false) { ThemeSample() }
}

@Preview(name = "Токены — тёмная тема", widthDp = 360)
@Composable
fun DarkThemePreview() {
    AndroidAiTheme(darkTheme = true) { ThemeSample() }
}
