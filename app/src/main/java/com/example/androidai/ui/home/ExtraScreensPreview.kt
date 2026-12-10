package com.example.androidai.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(name = "Компоненты защиты · Dark · Figma", widthDp = 412, heightDp = 1472)
@Composable
fun SecurityComponentsDarkPreview() {
    AndroidAiTheme(darkTheme = true) { TestHomeScreen(darkTheme = true, initialTab = 1) }
}

@Preview(name = "Компоненты защиты · Light", widthDp = 412, heightDp = 1472)
@Composable
fun SecurityComponentsLightPreview() {
    AndroidAiTheme(darkTheme = false) { TestHomeScreen(darkTheme = false, initialTab = 1) }
}

@Preview(name = "Настройки · Light · Figma", widthDp = 412, heightDp = 1370)
@Composable
fun SettingsLightPreview() {
    AndroidAiTheme(darkTheme = false) { TestHomeScreen(darkTheme = false, initialTab = 2) }
}

@Preview(name = "Настройки · Dark", widthDp = 412, heightDp = 1370)
@Composable
fun SettingsDarkPreview() {
    AndroidAiTheme(darkTheme = true) { TestHomeScreen(darkTheme = true, initialTab = 2) }
}

@Preview(name = "Защита · крупный текст", widthDp = 320, heightDp = 1000, fontScale = 2f)
@Composable
fun SecurityLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) { TestHomeScreen(darkTheme = false, initialTab = 1) }
}

@Preview(name = "Настройки · крупный текст", widthDp = 320, heightDp = 1000, fontScale = 2f)
@Composable
fun SettingsLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) { TestHomeScreen(darkTheme = false, initialTab = 2) }
}
