package com.example.androidai.ui.components

import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(widthDp = 392, heightDp = 1100)
@Composable
fun AppCardContentLightPreview() { AndroidAiTheme(darkTheme = false) { CardContentGallery() } }

@Preview(widthDp = 392, heightDp = 1100)
@Composable
fun AppCardContentDarkPreview() { AndroidAiTheme(darkTheme = true) { CardContentGallery() } }

@Preview(widthDp = 320, heightDp = 1200, fontScale = 2f)
@Composable
fun AppCardContentLargeTextPreview() { AndroidAiTheme(darkTheme = false) { CardContentGallery() } }

@Composable
private fun CardContentGallery() {
    var checked by rememberSaveable { mutableStateOf(value = true) }
    var selected by rememberSaveable { mutableStateOf(value = false) }
    var actions by rememberSaveable { mutableIntStateOf(0) }
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AppCard(onClick = { selected = !selected }, selected = selected) {
                AppCardMediaContent(
                    header = "Header", subhead = "Subhead", title = "Title", subtitle = "Subtitle",
                    supportingText = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor",
                    avatar = { AppCardAvatar() },
                    headerAction = { AppIconButton("Дополнительные действия", { actions++ }, icon = { AppIcon(AppIconName.More, null) }) },
                    secondaryAction = { AppButton("Label", { actions++ }, style = AppButtonStyle.Outlined, color = AppButtonColor.Secondary, size = AppButtonSize.Small) },
                    primaryAction = { AppButton("Label", { actions++ }, size = AppButtonSize.Small) },
                )
            }
            AppCard {
                AppCardMediaContent("Header", "Subhead", orientation = AppCardOrientation.Horizontal, avatar = { AppCardAvatar() })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                AppCard(modifier = Modifier.weight(1f)) {
                    AppCardIconContent(
                        title = "Header",
                        supportingText = "Subhead",
                        icon = { AppIcon(AppIconName.AccountCircle, null) },
                        control = { AppSwitch(checked, { checked = it }, "Защита") },
                    )
                }
                AppCard(modifier = Modifier.weight(1f)) {
                    AppCardIconContent("Header", "Subhead", icon = { AppIcon(AppIconName.AccountCircle, null) })
                }
            }
            AppCard {
                AppCardIconContent("Header", "Subhead", orientation = AppCardOrientation.Horizontal,
                    icon = { AppIcon(AppIconName.AccountCircle, null) },
                    control = { AppSwitch(checked, { checked = it }, "Монитор") })
            }
            AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                AppCardHeader("Статистика", action = { AppButton("Добавить", { actions++ }, style = AppButtonStyle.Text, size = AppButtonSize.Small) })
                AppCardHeader("Статистика", supportingText = "Обновлено: 17.04.25 12:30",
                    supportingIcon = { AppIcon(AppIconName.Check, null, tint = MaterialTheme.colorScheme.primary) })
            }
            AppCardSlot {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    AppCardAvatar(style = AppCardAvatarStyle.Avatar)
                    AppCardAvatar(style = AppCardAvatarStyle.Check)
                    AppCardAvatar(letter = "Б")
                }
                Text("Действий: $actions")
            }
        }
    }
}

@Preview(widthDp = 412, heightDp = 720)
@Composable
fun AppCardStatesLightPreview() { AndroidAiTheme(darkTheme = false) { CardStatesGallery() } }

@Preview(widthDp = 412, heightDp = 720)
@Composable
fun AppCardStatesDarkPreview() { AndroidAiTheme(darkTheme = true) { CardStatesGallery() } }

@Composable
private fun CardStatesGallery() {
    val states = listOf("Enabled", "Hovered", "Focused", "Pressed", "Dragged", "Selected")
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            for (state in states) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    for (style in AppCardStyle.entries) {
                        val source = remember { MutableInteractionSource() }
                        LaunchedEffect(state) {
                            when (state) {
                                "Hovered" -> source.emit(HoverInteraction.Enter())
                                "Focused" -> source.emit(FocusInteraction.Focus())
                                "Pressed" -> source.emit(PressInteraction.Press(Offset.Zero))
                                "Dragged" -> source.emit(DragInteraction.Start())
                            }
                        }
                        AppCard(
                            modifier = Modifier.weight(1f).height(96.dp), style = style,
                            selected = state == "Selected", onClick = {}, interactionSource = source,
                            contentPadding = PaddingValues(12.dp),
                        ) {
                            Text(style.name, style = MaterialTheme.typography.labelLarge)
                            Text(state, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
