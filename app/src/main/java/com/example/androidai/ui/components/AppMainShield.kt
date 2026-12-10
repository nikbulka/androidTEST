package com.example.androidai.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.dp
import com.example.androidai.R

/** Visual states published by the main_shield component in Android UI Kit. */
enum class AppMainShieldState(@param:DrawableRes internal val resourceId: Int) {
    Ok(R.drawable.main_shield_ok),
    Warning(R.drawable.main_shield_warning),
    Error(R.drawable.main_shield_error),
}

/**
 * Original shield artwork, including progressive blur, image adjustments and logo.
 * The three transparent Figma exports keep identical rendering on API 26 and later.
 * Natural size is 248 x 276 dp; a width modifier scales it with its original aspect ratio.
 *
 * The caller owns [state] and any protection status text. Pass null for
 * [contentDescription] when that text already describes the shield, or supply a
 * localized description when this image communicates the state on its own.
 * This is an illustration, so it has no click handler or implicit navigation.
 */
@Composable
fun AppMainShield(
    state: AppMainShieldState,
    contentDescription: String?,
    modifier: Modifier = Modifier,
) {
    Image(
        bitmap = ImageBitmap.imageResource(state.resourceId),
        contentDescription = contentDescription,
        modifier = modifier.width(248.dp).aspectRatio(248f / 276f),
        contentScale = ContentScale.Fit,
        filterQuality = FilterQuality.High,
    )
}
