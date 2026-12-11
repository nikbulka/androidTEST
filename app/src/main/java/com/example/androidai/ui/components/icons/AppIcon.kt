package com.example.androidai.ui.components.icons

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource

/**
 * Original Figma icon: 24 dp monochrome or 18 dp two-colour chart legend icon.
 * For Guard, MobileFilter and Url pass Color.Unspecified to preserve the original colours.
 * Pass null for [contentDescription] when an enclosing control already supplies its label.
 */
@Composable
fun AppIcon(
    icon: AppIconName,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    AppIcon(resourceId = icon.resourceId, contentDescription = contentDescription, modifier = modifier, tint = tint)
}

/** Original screen-specific glyph imported from Figma, with the same tint/semantics as library icons. */
@Composable
fun AppIcon(
    @DrawableRes resourceId: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    Icon(
        painter = painterResource(resourceId),
        contentDescription = contentDescription,
        modifier = modifier,
        tint = tint,
    )
}
