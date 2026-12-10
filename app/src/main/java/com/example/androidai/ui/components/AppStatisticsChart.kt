package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.theme.AppTheme

/**
 * Statistics panel with a wrapping, actionable legend. [onSegmentClick] opens the
 * category selected by the user; it does not change chart data implicitly.
 * The caller owns data, formatting and navigation.
 */
@Composable
fun AppStatisticsChart(
    title: String,
    summary: String,
    segments: List<AppChartSegment>,
    onSegmentClick: (AppChartSegment) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = AppTheme.shapes.card,
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(28.dp),
        ) {
            Text(
                text = title,
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.labelMedium,
                color = AppTheme.colors.schemes.surface.onSurfaceTertiary,
            )
            AppDonutChart(
                segments = segments,
                summary = summary,
                contentDescription = title,
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                segments.forEach { segment ->
                    AppChip(
                        label = segment.label,
                        onClick = { onSegmentClick(segment) },
                        type = AppChipType.Assistive,
                        containerColor = segment.containerColor,
                        borderColor = Color.Transparent,
                        labelMaxLines = Int.MAX_VALUE,
                        leadingIcon = segment.icon?.let { icon ->
                            {
                                // These three Figma icons contain coloured circles and white glyphs.
                                AppIcon(icon, contentDescription = null, tint = segment.iconTint)
                            }
                        },
                    )
                }
            }
        }
    }
}
