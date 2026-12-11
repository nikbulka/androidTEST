package com.example.androidai.ui.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.semantics.Role
import com.example.androidai.R
import com.example.androidai.ui.components.AppIconButton
import com.example.androidai.ui.components.AppCard
import com.example.androidai.ui.components.AppTopBar
import com.example.androidai.ui.components.AppTopBarConfiguration
import com.example.androidai.ui.components.AppIconButtonColor
import com.example.androidai.ui.components.AppMainShield
import com.example.androidai.ui.components.AppMainShieldState
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AppTheme

internal data class HomeStory(
    val id: String,
    val title: String,
    @param:DrawableRes val image: Int,
    val enlargedCrop: Boolean = false,
)

internal val homeStories = listOf(
    HomeStory("subscription", "Оформите подписку", R.drawable.story_subscription, true),
    HomeStory("discount", "Скидка 20% при покупке двух продуктов", R.drawable.story_discount),
    HomeStory("license", "Годовая лицензия", R.drawable.story_license),
    HomeStory("subscription-alt", "Оформите подписку", R.drawable.story_subscription_alt),
    HomeStory("discount-more", "Скидка 20% при покупке двух продуктов", R.drawable.story_discount),
)

internal fun protectionTitle(state: AppMainShieldState): String = when (state) {
    AppMainShieldState.Ok -> "Устройство защищено"
    AppMainShieldState.Warning, AppMainShieldState.Error -> "Обнаружены проблемы"
}

@Composable
internal fun HomeHeader(
    state: AppMainShieldState,
    onProfile: () -> Unit,
    onNotifications: () -> Unit,
    onProtection: () -> Unit,
    disabledComponents: List<String> = emptyList(),
) {
    val foreground = MaterialTheme.colorScheme.onPrimary
    Column {
        AppTopBar(
            configuration = AppTopBarConfiguration.Logo,
            windowInsets = WindowInsets(0),
            branding = {
                Image(
                    painter = painterResource(R.drawable.drweb_logo),
                    contentDescription = "Dr.Web",
                    modifier = Modifier.size(96.1271.dp, 16.4614.dp),
                    colorFilter = ColorFilter.tint(foreground),
                )
            },
            actions = {
                AppIconButton(
                    label = "Профиль",
                    onClick = onProfile,
                    color = AppIconButtonColor.White,
                    icon = { AppIcon(AppIconName.AccountCircle, contentDescription = null) },
                )
                AppIconButton(
                    label = "Уведомления",
                    onClick = onNotifications,
                    color = AppIconButtonColor.White,
                    icon = { AppIcon(AppIconName.Notifications, contentDescription = null) },
                )
            },
        )
        Box(Modifier.fillMaxWidth().heightIn(min = 246.dp)) {
            // Artwork does not determine the header's height; large text can expand it.
            Box(Modifier.matchParentSize()) {
                AppMainShield(
                    state = state,
                    contentDescription = null,
                    modifier = Modifier.align(Alignment.TopEnd).offset(y = (-30).dp)
                        .wrapContentSize(Alignment.TopEnd, unbounded = true),
                )
            }
            Column(
                modifier = Modifier
                    .widthIn(max = 271.dp)
                    .padding(start = 16.dp, top = 45.dp, bottom = 62.dp)
                    .then(
                        if (disabledComponents.size <= 1) Modifier.clickable(
                            role = Role.Button,
                            onClickLabel = "Открыть компоненты защиты",
                            onClick = onProtection,
                        ) else Modifier,
                    ),
                verticalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                Text(
                    text = protectionTitle(state),
                    style = AppTheme.typography.displaySmallEmphasized,
                    color = foreground,
                )
                Text(
                    text = buildAnnotatedString {
                        when {
                            disabledComponents.size == 1 -> append("Отключен компонент: ${disabledComponents.single()}")
                            disabledComponents.size > 1 -> {
                                append("Отключены компоненты, ")
                                withLink(
                                    LinkAnnotation.Clickable(
                                        tag = "security-components",
                                        styles = TextLinkStyles(style = SpanStyle(color = MaterialTheme.colorScheme.primary)),
                                        linkInteractionListener = { onProtection() },
                                    ),
                                ) { append("Подробнее") }
                            }
                            state == AppMainShieldState.Ok -> append("Угроз не обнаружено")
                            else -> append("Подробнее")
                        }
                    },
                    style = AppTheme.typography.titleLarge,
                    color = foreground,
                )
            }
        }
    }
}

@Composable
internal fun HomeStories(onStory: (HomeStory) -> Unit) {
    val cardSize = 100.dp * LocalDensity.current.fontScale.coerceIn(1f, 2f)
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        items(homeStories, key = { it.id }) { story ->
            AppCard(
                onClick = { onStory(story) },
                modifier = Modifier.width(cardSize).heightIn(min = cardSize),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, Color.White),
            ) {
                Box(Modifier.fillMaxWidth().heightIn(min = cardSize)) {
                    Image(
                        painter = painterResource(story.image),
                        contentDescription = null,
                        contentScale = if (story.enlargedCrop) ContentScale.FillBounds else ContentScale.Crop,
                        modifier = Modifier.matchParentSize().graphicsLayer {
                            if (story.enlargedCrop) {
                                scaleX = 1.08f
                                scaleY = 1.3655f
                            }
                        },
                    )
                    Text(
                        text = story.title,
                        modifier = Modifier.align(Alignment.BottomStart).padding(horizontal = 8.dp, vertical = 12.dp),
                        style = AppTheme.typography.bodySmallEmphasized,
                        color = Color.White,
                    )
                }
            }
        }
    }
}
