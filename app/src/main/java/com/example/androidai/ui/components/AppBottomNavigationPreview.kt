package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import com.example.androidai.ui.theme.AndroidAiTheme

private val TabLabels = listOf("Главная", "Защита", "Настройки")
private val TabIcons = listOf(AppIconName.Home, AppIconName.Security, AppIconName.Settings)

@Preview(name = "Нижняя навигация · светлая тема", widthDp = 412)
@Composable
fun AppBottomNavigationLightPreview() {
    AndroidAiTheme(darkTheme = false) { NavigationGallery() }
}

@Preview(name = "Нижняя навигация · тёмная тема", widthDp = 412)
@Composable
fun AppBottomNavigationDarkPreview() {
    AndroidAiTheme(darkTheme = true) { NavigationGallery() }
}

@Preview(name = "Нижняя навигация · переключение", widthDp = 412, heightDp = 360)
@Composable
fun AppBottomNavigationInteractivePreview() {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    AndroidAiTheme(darkTheme = false) {
        Scaffold(
            bottomBar = {
                ThreeTabs(selected = selected, onSelect = { selected = it })
            },
        ) { innerPadding ->
            Text(
                text = TabLabels[selected],
                modifier = Modifier.padding(innerPadding).padding(24.dp),
                style = MaterialTheme.typography.titleLarge,
            )
        }
    }
}

@Preview(name = "Нижняя навигация · системный отступ", widthDp = 412)
@Composable
fun AppBottomNavigationInsetsPreview() {
    AndroidAiTheme(darkTheme = false) {
        ThreeTabs(selected = 0, windowInsets = WindowInsets(bottom = 24.dp))
    }
}

@Preview(name = "Нижняя навигация · крупные подписи", widthDp = 320, fontScale = 2f)
@Composable
fun AppBottomNavigationLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) {
        ThreeTabs(selected = 0, showLabels = true)
    }
}

@Composable
private fun NavigationGallery() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        repeat(3) { selected ->
            ThreeTabs(selected = selected)
        }
        ThreeTabs(selected = 0, showLabels = true)
        ThreeTabs(selected = 0, disabledSettings = true)
    }
}

@Composable
private fun ThreeTabs(
    selected: Int,
    onSelect: (Int) -> Unit = {},
    showLabels: Boolean = false,
    disabledSettings: Boolean = false,
    windowInsets: WindowInsets = NavigationBarDefaults.windowInsets,
) {
    AppBottomNavigation(compact = !showLabels, windowInsets = windowInsets) {
        TabLabels.forEachIndexed { index, label ->
            AppBottomNavigationItem(
                label = label,
                selected = selected == index,
                onClick = { onSelect(index) },
                enabled = !disabledSettings || (index != 2),
                showLabel = showLabels,
                icon = { AppIcon(TabIcons[index], contentDescription = null) },
            )
        }
    }
}
