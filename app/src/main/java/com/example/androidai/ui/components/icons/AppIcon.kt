package com.example.androidai.ui.components.icons

import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource

/**
 * Original monochrome icon from the Figma export. Intrinsic size is 24 dp.
 * Pass null for [contentDescription] when an enclosing control already supplies its label.
 */
@Composable
fun AppIcon(
    icon: AppIconName,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    Icon(
        painter = painterResource(icon.resourceId),
        contentDescription = contentDescription,
        modifier = modifier,
        tint = tint,
    )
}
