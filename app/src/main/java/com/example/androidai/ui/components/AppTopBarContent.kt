package com.example.androidai.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidai.R
import com.example.androidai.ui.theme.AppTheme

enum class AppTopBarTextSize { Small, Medium, Large }

/** Text building block; a Title app bar supplies the emphasized small text style. */
@Composable
fun AppTopBarText(
    title: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    size: AppTopBarTextSize = AppTopBarTextSize.Small,
    centered: Boolean = false,
) {
    val style = when (size) {
        AppTopBarTextSize.Small -> AppTheme.typography.titleLarge.copy(fontWeight = LocalTextStyle.current.fontWeight)
        AppTopBarTextSize.Medium -> AppTheme.typography.titleLarge.copy(fontSize = 28.sp, lineHeight = 36.sp)
        AppTopBarTextSize.Large -> AppTheme.typography.displaySmallEmphasized.copy(fontWeight = FontWeight.Normal)
    }
    Column(
        modifier.fillMaxWidth(),
        horizontalAlignment = if (centered) Alignment.CenterHorizontally else Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(if (size == AppTopBarTextSize.Large) 8.dp else 4.dp),
    ) {
        Text(
            text = title,
            style = style,
            textAlign = if (centered) TextAlign.Center else TextAlign.Start,
            maxLines = if (size == AppTopBarTextSize.Small) 1 else Int.MAX_VALUE,
            overflow = TextOverflow.Ellipsis,
        )
        supportingText?.let { Text(it, style = AppTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
    }
}

/** A passive 32 dp avatar. Wrap in a labeled 48 dp button to make it an action. */
@Composable
fun AppTopBarAvatar(
    modifier: Modifier = Modifier,
    initials: String? = null,
    painter: Painter = painterResource(R.drawable.app_bar_placeholder),
    contentDescription: String? = null,
) {
    val scheme = MaterialTheme.colorScheme
    Box(
        modifier.size(32.dp).clip(CircleShape)
            .background(if (initials == null) scheme.surfaceContainerHigh else scheme.primary),
        contentAlignment = Alignment.Center,
    ) {
        if (initials == null) {
            Image(painter, contentDescription, Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
        } else {
            Text(initials, style = MaterialTheme.typography.titleMedium, color = scheme.onPrimary, maxLines = 1, overflow = TextOverflow.Clip)
        }
    }
}

/** Swappable thumbnail; original placeholder fill is retained until a painter is supplied. */
@Composable
fun AppTopBarImage(
    modifier: Modifier = Modifier,
    painter: Painter = painterResource(R.drawable.app_bar_placeholder),
    contentDescription: String? = null,
) {
    Image(
        painter = painter,
        contentDescription = contentDescription,
        modifier = modifier.fillMaxWidth().height(40.dp).background(MaterialTheme.colorScheme.surfaceContainerHigh),
        contentScale = ContentScale.Fit,
    )
}

/** Exact local vector shared with the home header; text remains editable and accessible. */
@Composable
fun AppTopBarBrand(
    modifier: Modifier = Modifier,
    productName: String = "Security Space",
) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Image(
            painterResource(R.drawable.drweb_logo),
            contentDescription = "Dr.Web",
            modifier = Modifier.size(96.1271.dp, 16.4614.dp),
            colorFilter = ColorFilter.tint(LocalContentColor.current),
        )
        Text(
            productName,
            style = AppTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
