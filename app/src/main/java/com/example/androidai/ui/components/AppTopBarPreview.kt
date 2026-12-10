package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(widthDp = 412, heightDp = 1562)
@Composable
fun AppTopBarLightPreview() { AndroidAiTheme(darkTheme = false) { TopBarGallery() } }

@Preview(widthDp = 412, heightDp = 1562)
@Composable
fun AppTopBarDarkPreview() { AndroidAiTheme(darkTheme = true) { TopBarGallery() } }

@Composable
private fun TopBarGallery() {
    var lastAction by rememberSaveable { mutableStateOf("") }
    val field = rememberTextFieldState()
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.verticalScroll(rememberScrollState()).padding(vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            for (elevated in listOf(false, true)) {
                for (configuration in AppTopBarConfiguration.entries) {
                    val menu = configuration in listOf(AppTopBarConfiguration.Search, AppTopBarConfiguration.SmallCentered)
                    AppTopBar(
                        configuration = configuration,
                        elevated = elevated,
                        windowInsets = WindowInsets(0),
                        title = { AppTopBarText("Label", size = configuration.textSize(), centered = configuration == AppTopBarConfiguration.SmallCentered) },
                        navigationIcon = {
                            if (configuration !in listOf(AppTopBarConfiguration.Title, AppTopBarConfiguration.Logo)) {
                                AppIconButton(
                                    label = if (menu) "Меню" else "Назад",
                                    onClick = { lastAction = "Навигация" },
                                    icon = { AppIcon(if (menu) AppIconName.Menu else AppIconName.ArrowBack, null) },
                                )
                            }
                        },
                        actions = {
                            if (!menu) {
                                AppIconButton("Поиск", { lastAction = "Поиск" }, icon = { AppIcon(AppIconName.Search, null) })
                            }
                        },
                        avatar = if (menu) {
                            { IconButton(onClick = { lastAction = "Профиль" }) { AppTopBarAvatar(contentDescription = "Профиль") } }
                        } else null,
                        image = { AppTopBarImage() },
                        searchField = { AppSearchBar(field, "Search product", elevated = elevated, onSearch = { lastAction = it }) },
                    )
                }
            }
            if (lastAction.isNotEmpty()) Text(lastAction, Modifier.padding(16.dp))
        }
    }
}

private fun AppTopBarConfiguration.textSize() = when (this) {
    AppTopBarConfiguration.Medium -> AppTopBarTextSize.Medium
    AppTopBarConfiguration.Large -> AppTopBarTextSize.Large
    else -> AppTopBarTextSize.Small
}

/** Interactive scroll demo: inset ownership, search query and independent actions. */
@Preview(widthDp = 412, heightDp = 892)
@Composable
fun AppTopBarInteractivePreview() {
    AndroidAiTheme {
        val scroll = rememberScrollState()
        val field = rememberTextFieldState()
        var message by rememberSaveable { mutableStateOf("Введите запрос и нажмите Search на клавиатуре") }
        val elevated by remember { derivedStateOf { scroll.value > 0 } }
        Scaffold(
            topBar = {
                AppTopBar(
                    configuration = AppTopBarConfiguration.Search,
                    elevated = elevated,
                    navigationIcon = { AppIconButton("Назад", { message = "Назад" }, icon = { AppIcon(AppIconName.ArrowBack, null) }) },
                    avatar = { IconButton({ message = "Профиль" }) { AppTopBarAvatar(initials = "A") } },
                    searchField = { AppSearchBar(field, "Поиск компонентов", elevated = elevated, onSearch = { message = "Запрос: $it" }) },
                )
            },
        ) { padding ->
            Column(Modifier.padding(padding).consumeWindowInsets(padding).verticalScroll(scroll).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(message)
                repeat(30) { Text("Компонент ${it + 1}", Modifier.fillMaxWidth().padding(16.dp)) }
            }
        }
    }
}

@Preview(widthDp = 320, heightDp = 1000, fontScale = 2f)
@Composable
fun AppTopBarLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) {
        Surface {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                for (configuration in listOf(AppTopBarConfiguration.Title, AppTopBarConfiguration.SmallCentered, AppTopBarConfiguration.Medium, AppTopBarConfiguration.Large)) {
                    AppTopBar(
                        configuration = configuration,
                        windowInsets = WindowInsets(0),
                        title = { AppTopBarText("Компоненты защиты устройства", size = configuration.textSize()) },
                        actions = { AppIconButton("Поиск", {}, icon = { AppIcon(AppIconName.Search, null) }) },
                    )
                }
            }
        }
    }
}
