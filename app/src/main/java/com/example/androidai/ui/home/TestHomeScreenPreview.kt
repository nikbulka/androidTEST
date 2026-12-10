package com.example.androidai.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidai.ui.components.AppMainShieldState
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(name = "Главная · Light · весь экран", widthDp = 412, heightDp = 1900)
@Composable
fun TestHomeLightPreview() {
    AndroidAiTheme(darkTheme = false) { TestHomeScreen(darkTheme = false) }
}

@Preview(name = "Главная · Dark", widthDp = 412, heightDp = 1900)
@Composable
fun TestHomeDarkPreview() {
    AndroidAiTheme(darkTheme = true) { TestHomeScreen(darkTheme = true) }
}

@Preview(name = "Главная · Warning", widthDp = 412, heightDp = 820)
@Composable
fun TestHomeWarningPreview() {
    AndroidAiTheme(darkTheme = false) {
        TestHomeScreen(darkTheme = false, initialProtectionState = AppMainShieldState.Warning)
    }
}

@Preview(name = "Главная · Error", widthDp = 412, heightDp = 820)
@Composable
fun TestHomeErrorPreview() {
    AndroidAiTheme(darkTheme = false) {
        TestHomeScreen(darkTheme = false, initialProtectionState = AppMainShieldState.Error)
    }
}

@Preview(name = "Главная · крупный текст", widthDp = 320, heightDp = 1000, fontScale = 2f)
@Composable
fun TestHomeLargeTextPreview() {
    AndroidAiTheme(darkTheme = false) { TestHomeScreen(darkTheme = false) }
}
