package com.example.androidai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import com.example.androidai.ui.components.icons.AppIconName

/** [value] is a non-negative, finite relative weight, not an angle or a percentage. */
@Immutable
data class AppChartSegment(
    val label: String,
    val value: Double,
    val color: Color,
    val containerColor: Color,
    val icon: AppIconName? = null,
    val iconTint: Color = Color.Unspecified,
) {
    init {
        require(label.isNotBlank()) { "A chart segment needs a label" }
        require(value.isFinite() && value >= 0.0) { "Chart weights must be finite and non-negative" }
    }
}

/**
 * Data-driven ring from the statistics design: 184 dp, 66% inner radius, flat ends
 * and narrow gaps. The caller supplies [summary] rather than deriving a count from
 * relative weights. [contentDescription] names the chart; TalkBack also receives
 * the complete summary and each category's percentage.
 *
 * Zero weights have no arc. Empty/all-zero input draws a neutral ring. A single
 * positive segment draws a complete circle. No bitmap or chart dependency is needed.
 * Legend actions belong to [AppStatisticsChart]; the ring itself is informational.
 */
@Composable
fun AppDonutChart(
    segments: List<AppChartSegment>,
    summary: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
) {
    require(contentDescription.isNotBlank()) { "A chart needs an accessible description" }
    // Normalize before summing to avoid overflow with very large finite weights.
    val maximum = segments.maxOfOrNull { it.value } ?: 0.0
    val scaled = segments.map { if (maximum > 0.0) it.value / maximum else 0.0 }
    val total = scaled.sum()
    val fractions = scaled.map { if (total > 0.0) it / total else 0.0 }
    val positiveCount = fractions.count { it > 0.0 }
    val percentFormat = NumberFormat.getPercentInstance(LocalConfiguration.current.locales[0])
        .apply { maximumFractionDigits = 1 }
    val description = buildString {
        append(contentDescription)
        append(": ")
        append(summary)
        segments.forEachIndexed { index, segment ->
            append("; ")
            append(segment.label)
            append(": ")
            append(percentFormat.format(fractions[index]))
        }
    }
    val emptyColor = MaterialTheme.colorScheme.outlineVariant
    Box(
        modifier = modifier
            .size(184.dp)
            .clearAndSetSemantics { this.contentDescription = description },
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val diameter = size.minDimension
            val thickness = diameter * 0.17f
            val arcDiameter = diameter - thickness
            val topLeft = Offset(
                x = (size.width - arcDiameter) / 2f,
                y = (size.height - arcDiameter) / 2f,
            )
            val arcSize = Size(arcDiameter, arcDiameter)
            val stroke = Stroke(width = thickness)
            if (positiveCount <= 1) {
                val color = if (positiveCount == 0) emptyColor else
                    segments[fractions.indexOfFirst { it > 0.0 }].color
                drawCircle(color, radius = arcDiameter / 2f, style = stroke)
            } else {
                // Keep a gap even for tiny segments, without dropping their positive arc.
                var start = -113.88f
                fractions.forEachIndexed { index, fraction ->
                    if (fraction > 0.0) {
                        val span = (fraction * 360.0).toFloat()
                        val gap = minOf(0.9f, span / 4f)
                        drawArc(
                            color = segments[index].color,
                            startAngle = start + gap / 2f,
                            sweepAngle = span - gap,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = stroke,
                        )
                        start += span
                    }
                }
            }
        }
        Box(
            modifier = Modifier.fillMaxSize(0.66f).padding(4.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = summary,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
