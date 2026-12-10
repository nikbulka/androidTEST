package com.example.androidai.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.VectorPath
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.androidai.R
import com.example.androidai.ui.theme.AppTheme

enum class AppCardOrientation { Vertical, Horizontal }
enum class AppCardAvatarStyle { Monogram, Avatar, Check }

/** Generic avatar from the card building blocks, distinct from the 32 dp app-bar avatar. */
@Composable
fun AppCardAvatar(
    modifier: Modifier = Modifier,
    style: AppCardAvatarStyle = AppCardAvatarStyle.Monogram,
    letter: String = "A",
    contentDescription: String? = null,
) {
    val scheme = MaterialTheme.colorScheme
    if (style == AppCardAvatarStyle.Monogram) {
        Box(
            modifier = modifier.size(40.dp).clip(CircleShape).background(scheme.primaryContainer).clearAndSetSemantics {
                contentDescription?.let { this.contentDescription = it }
            },
            contentAlignment = Alignment.Center,
        ) {
            Text(letter, style = MaterialTheme.typography.titleMedium, color = scheme.onPrimaryContainer, maxLines = 1, overflow = TextOverflow.Clip)
        }
    } else {
        val source = ImageVector.vectorResource(if (style == AppCardAvatarStyle.Avatar) R.drawable.card_avatar_avatar else R.drawable.card_avatar_check)
        // Preserve every original path and fill rule; resolve the two semantic colour roles.
        val themed = remember(source, scheme.primaryContainer, scheme.onPrimaryContainer) {
            ImageVector.Builder(defaultWidth = 40.dp, defaultHeight = 40.dp, viewportWidth = 40f, viewportHeight = 40f).apply {
                for ((i, node) in source.root.withIndex()) {
                    val path = node as VectorPath
                    addPath(
                        pathData = path.pathData,
                        pathFillType = path.pathFillType,
                        fill = SolidColor(if (i == 0) scheme.primaryContainer else scheme.onPrimaryContainer),
                    )
                }
            }.build()
        }
        Image(rememberVectorPainter(themed), contentDescription, modifier.size(40.dp))
    }
}

/** Original Figma placeholder. Real media stays caller-supplied through [painter]. */
@Composable
fun AppCardMedia(
    modifier: Modifier = Modifier,
    painter: Painter = painterResource(R.drawable.app_bar_placeholder),
    contentDescription: String? = null,
    contentScale: ContentScale = ContentScale.Fit,
) {
    Image(painter, contentDescription, modifier.background(MaterialTheme.colorScheme.surfaceContainerHigh), contentScale = contentScale)
}

@Composable
private fun CardLabel(title: String?, subhead: String?, modifier: Modifier = Modifier, subheadColor: Color = MaterialTheme.colorScheme.onSurfaceVariant) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        title?.let { Text(it, style = MaterialTheme.typography.titleMedium) }
        subhead?.let { Text(it, style = AppTheme.typography.bodyMedium, color = subheadColor) }
    }
}

/** Media & text slot: 488 dp vertical fixture, or an adaptive horizontal row. */
@Composable
fun AppCardMediaContent(
    header: String?,
    subhead: String?,
    modifier: Modifier = Modifier,
    orientation: AppCardOrientation = AppCardOrientation.Vertical,
    title: String? = null,
    subtitle: String? = null,
    supportingText: String? = null,
    avatar: (@Composable () -> Unit)? = null,
    headerAction: (@Composable () -> Unit)? = null,
    secondaryAction: (@Composable () -> Unit)? = null,
    primaryAction: (@Composable () -> Unit)? = null,
    media: @Composable () -> Unit = { AppCardMedia(Modifier.fillMaxSize()) },
) {
    if (orientation == AppCardOrientation.Horizontal) {
        Row(modifier.fillMaxWidth().height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
            Row(
                Modifier.weight(1f).padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                avatar?.invoke()
                CardLabel(header, subhead, Modifier.weight(1f))
            }
            Box(Modifier.width(80.dp).heightIn(min = 80.dp).fillMaxHeight()) { media() }
        }
    } else {
        Column(modifier.fillMaxWidth()) {
            Row(
                Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp, top = 12.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                avatar?.invoke()
                CardLabel(header, subhead, Modifier.weight(1f), subheadColor = MaterialTheme.colorScheme.onSurface)
                headerAction?.invoke()
            }
            Box(Modifier.fillMaxWidth().height(188.dp)) { media() }
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(32.dp)) {
                if ((title != null) || (subtitle != null)) Column {
                    title?.let { Text(it, style = AppTheme.typography.bodyLarge) }
                    subtitle?.let { Text(it, style = AppTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
                supportingText?.let { Text(it, style = AppTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                if ((secondaryAction != null) || (primaryAction != null)) FlowRow(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    secondaryAction?.invoke()
                    primaryAction?.invoke()
                }
            }
        }
    }
}

/** Icon & text slot. The switch/action owns its interaction independently of the card. */
@Composable
fun AppCardIconContent(
    title: String?,
    supportingText: String?,
    modifier: Modifier = Modifier,
    orientation: AppCardOrientation = AppCardOrientation.Vertical,
    icon: (@Composable () -> Unit)? = null,
    control: (@Composable () -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    iconRowHeight: Dp = 48.dp,
    textSpacing: Dp = 16.dp,
    titleStyle: TextStyle = MaterialTheme.typography.titleMedium,
    supportingStyle: TextStyle = AppTheme.typography.bodyMedium,
    titleColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    val labels: @Composable () -> Unit = {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            title?.let { Text(it, style = titleStyle, color = titleColor) }
            supportingText?.let { Text(it, style = supportingStyle, color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
    }
    if (orientation == AppCardOrientation.Horizontal) {
        Row(modifier.fillMaxWidth().padding(contentPadding), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.Top) {
            CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant) { icon?.invoke() }
            Box(Modifier.weight(1f)) { labels() }
            control?.let { Box(Modifier.offset(y = (-8).dp)) { it() } }
        }
    } else {
        Column(modifier.fillMaxWidth().padding(contentPadding)) {
            Row(Modifier.fillMaxWidth().heightIn(min = iconRowHeight), verticalAlignment = Alignment.Top) {
                CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant) { icon?.invoke() }
                Spacer(Modifier.weight(1f))
                control?.let { Box(Modifier.offset(y = (-8).dp)) { it() } }
            }
            Spacer(Modifier.height(textSpacing))
            labels()
        }
    }
}

/** Replace the Figma instructional Slot placeholder with connected application content. */
@Composable
fun AppCardSlot(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column(modifier.fillMaxWidth()) { content() }
}
