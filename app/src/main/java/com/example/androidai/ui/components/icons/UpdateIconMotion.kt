package com.example.androidai.ui.components.icons

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

/** Shared clockwise motion for active update/scan glyphs; disposed when inactive. */
@Composable
internal fun Modifier.rotateWhileUpdating(active: Boolean = true): Modifier {
    if (!active) return this
    val transition = rememberInfiniteTransition(label = "Update icon rotation")
    val rotation = transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1_200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "Update icon angle",
    )
    // Read each frame in the draw layer, without recomposing the surrounding card.
    return graphicsLayer { rotationZ = rotation.value }
}
