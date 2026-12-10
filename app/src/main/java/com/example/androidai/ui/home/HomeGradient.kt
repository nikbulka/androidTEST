package com.example.androidai.ui.home

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.AppMainShieldState

// Captured from design/tokens/home-gradients.json. Gradient transforms are inverted
// into normalized start/end points; no bitmap background or CSS approximation is used.
private data class HeaderGradient(
    val stops: List<Pair<Float, Color>>,
    val start: Offset,
    val end: Offset,
)

private val WarningLight = HeaderGradient(
    stops = listOf(
        0.0000000f to Color(0.9490196f, 0.6666667f, 0.1960784f, 1.0000000f),
        0.2596154f to Color(0.9458008f, 0.6664727f, 0.1078165f, 1.0000000f),
        1.0000000f to Color(0.9676419f, 0.9676419f, 0.9676419f, 1.0000000f),
    ),
    start = Offset(0.1638349f, 0.0311909f),
    end = Offset(0.4356796f, 0.9810964f),
)

private val OkLight = HeaderGradient(
    stops = listOf(
        0.1108484f to Color(0.4622149f, 0.7565542f, 0.1868653f, 1.0000000f),
        0.2259615f to Color(0.4426874f, 0.7422626f, 0.1624396f, 1.0000000f),
        1.0000000f to Color(0.9676419f, 0.9676419f, 0.9676419f, 1.0000000f),
    ),
    start = Offset(0.2257282f, 0.1654064f),
    end = Offset(0.3968447f, 0.9319471f),
)

private val ErrorLight = HeaderGradient(
    stops = listOf(
        0.1108484f to Color(0.8329327f, 0.0321767f, 0.0321767f, 1.0000000f),
        0.3535821f to Color(0.9446989f, 0.3107641f, 0.3107641f, 1.0000000f),
        1.0000000f to Color(0.9676419f, 0.9676419f, 0.9676419f, 1.0000000f),
    ),
    start = Offset(0.2305825f, 0.1578450f),
    end = Offset(0.5000000f, 0.9584121f),
)

private val WarningDark = HeaderGradient(
    stops = listOf(
        0.0000000f to Color(0.9704214f, 0.7515286f, 0.3867069f, 1.0000000f),
        0.6600236f to Color(0.9458008f, 0.6664727f, 0.1078165f, 1.0000000f),
        1.0000000f to Color(0.1921569f, 0.1921569f, 0.1921569f, 1.0000000f),
    ),
    start = Offset(0.1638349f, 0.0311909f),
    end = Offset(0.3725728f, 0.9467510f),
)

private val OkDark = HeaderGradient(
    stops = listOf(
        0.1108484f to Color(0.5139979f, 0.8339093f, 0.2147260f, 1.0000000f),
        0.6442308f to Color(0.4552754f, 0.7727990f, 0.1582374f, 1.0000000f),
        0.9759616f to Color(0.1921569f, 0.1921569f, 0.1921569f, 1.0000000f),
    ),
    start = Offset(0.2257282f, 0.1654064f),
    end = Offset(0.3968447f, 0.9319471f),
)

private val ErrorDark = HeaderGradient(
    stops = listOf(
        0.1108484f to Color(0.9330867f, 0.3598608f, 0.3598608f, 1.0000000f),
        0.7644231f to Color(0.9446989f, 0.3107641f, 0.3107641f, 1.0000000f),
        0.8894231f to Color(0.1921569f, 0.1921569f, 0.1921569f, 1.0000000f),
    ),
    start = Offset(0.2245146f, 0.1137184f),
    end = Offset(0.3932039f, 0.9494586f),
)

private fun headerGradient(state: AppMainShieldState, dark: Boolean): HeaderGradient =
    when (state) {
        AppMainShieldState.Ok -> if (dark) OkDark else OkLight
        AppMainShieldState.Warning -> if (dark) WarningDark else WarningLight
        AppMainShieldState.Error -> if (dark) ErrorDark else ErrorLight
    }

internal fun protectionTopColor(state: AppMainShieldState, dark: Boolean): Color =
    headerGradient(state, dark).stops.first().second

internal fun Modifier.homeGradient(state: AppMainShieldState, dark: Boolean): Modifier =
    drawWithCache {
        val (stops, start, end) = headerGradient(state, dark)
        val height = 558.dp.toPx()
        val offsetY = -52.dp.toPx()
        val brush = Brush.linearGradient(
            *stops.toTypedArray(),
            start = Offset(start.x * size.width, (start.y * height) + offsetY),
            end = Offset(end.x * size.width, (end.y * height) + offsetY),
        )
        onDrawBehind {
            drawRect(brush = brush, size = Size(size.width, 506.dp.toPx()))
        }
    }
