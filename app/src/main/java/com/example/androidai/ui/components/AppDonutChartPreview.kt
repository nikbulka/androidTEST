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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AndroidAiTheme
import com.example.androidai.ui.theme.AppTheme

@Preview(name = "Статистика · светлая тема", widthDp = 412)
@Composable
fun AppDonutChartLightPreview() {
    AndroidAiTheme(darkTheme = false) { StatisticsCardExample() }
}

@Preview(name = "Статистика · тёмная тема", widthDp = 412)
@Composable
fun AppDonutChartDarkPreview() {
    AndroidAiTheme(darkTheme = true) { StatisticsCardExample() }
}

@Preview(name = "Статистика · крупный текст", widthDp = 320, fontScale = 2f)
@Composable
fun AppDonutChartLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) { StatisticsCardExample() }
}

@Preview(name = "Кольцо · пустое, нулевое, один сегмент, большие значения", widthDp = 412)
@Composable
fun AppDonutChartEdgeCasesPreview() {
    AndroidAiTheme {
        val samples = statisticsExampleSegments()
        Surface {
            Column {
                Row {
                    AppDonutChart(emptyList(), "0", "Нет событий")
                    AppDonutChart(samples.map { it.copy(value = 0.0) }, "0", "Нулевые категории")
                }
                Row {
                    AppDonutChart(samples.take(1), "1", "Одна категория")
                    AppDonutChart(
                        segments = samples.mapIndexedNotNull { index, segment ->
                            if (index < 2) segment.copy(value = Double.MAX_VALUE) else null
                        },
                        summary = "Очень длинный итог 123456789",
                        contentDescription = "Большие веса",
                    )
                }
            }
        }
    }
}

@Composable
private fun StatisticsCardExample() {
    var lastAction by rememberSaveable { mutableStateOf<String?>(null) }
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AppCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            ) {
                AppCardHeader(
                    title = "Статистика",
                    action = { AppTextButton("Добавить", onClick = { lastAction = "Добавить" }) },
                )
                AppStatisticsChart(
                    title = "СОБЫТИЯ КОМПОНЕНТОВ",
                    summary = "2 928",
                    segments = statisticsExampleSegments(),
                    onSegmentClick = { (label) -> lastAction = label },
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                )
            }
            lastAction?.let { Text("Выбрано: $it", style = MaterialTheme.typography.bodyMedium) }
        }
    }
}

/**
 * Relative weights measured from the four Figma arcs, not production event counts.
 * The design supplies only the independent total label "2 928".
 */
@Composable
private fun statisticsExampleSegments(): List<AppChartSegment> {
    val colors = AppTheme.colors.charts
    return listOf(
        AppChartSegment("SpIDerGuard", 113.876, MaterialTheme.colorScheme.primary, colors.greenSubtle, AppIconName.Guard),
        AppChartSegment("Фильтр звонков", 80.673, colors.blue, colors.blueSubtle, AppIconName.MobileFilter),
        AppChartSegment("URL-фильтр", 65.102, colors.pink, colors.pinkSubtle, AppIconName.Url),
        // The large grey arc uses Gray Subtle in the source design as well.
        AppChartSegment("Другое", 96.923, colors.graySubtle, colors.graySubtle, AppIconName.SquareDot, colors.gray),
    )
}
