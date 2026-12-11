package com.example.androidai.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidai.ui.components.AppMainShieldState
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(widthDp = 412)
@Composable
fun DisabledComponentPreview() {
    DisabledHeader(false, listOf("SpIDer Guard"))
}

@Preview(widthDp = 412)
@Composable
fun DisabledComponentsDarkPreview() {
    DisabledHeader(true, listOf("SpIDer Guard", "URL фильтр"))
}

@Preview(widthDp = 320, fontScale = 2f)
@Composable
fun DisabledComponentLargeTextPreview() {
    DisabledHeader(false, listOf("Фильтр звонков и СМС"))
}

@Composable
private fun DisabledHeader(dark: Boolean, components: List<String>) {
    AndroidAiTheme(darkTheme = dark) {
        Column(Modifier.homeGradient(AppMainShieldState.Error, dark)) {
            HomeHeader(
                state = AppMainShieldState.Error,
                onProfile = {},
                onNotifications = {},
                onProtection = {},
                disabledComponents = components,
            )
        }
    }
}
