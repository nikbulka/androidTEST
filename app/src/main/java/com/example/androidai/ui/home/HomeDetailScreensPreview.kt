package com.example.androidai.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidai.ui.theme.AndroidAiTheme

@Preview(widthDp = 412, heightDp = 840)
@Composable
fun NotificationsLightPreview() { AndroidAiTheme(darkTheme = false) { NotificationsScreen({}, {}, {}) } }

@Preview(widthDp = 412, heightDp = 840)
@Composable
fun NotificationsDarkPreview() { AndroidAiTheme(darkTheme = true) { NotificationsScreen({}, {}, {}) } }

@Preview(widthDp = 320, heightDp = 840, fontScale = 2f)
@Composable
fun NotificationsLargeTextPreview() { AndroidAiTheme(darkTheme = false) { NotificationsScreen({}, {}, {}) } }

@Preview(widthDp = 412, heightDp = 840)
@Composable
fun QuickScanLightPreview() { AndroidAiTheme(darkTheme = false) { QuickScanScreen({}) } }

@Preview(widthDp = 412, heightDp = 840)
@Composable
fun QuickScanDarkPreview() { AndroidAiTheme(darkTheme = true) { QuickScanScreen({}) } }

@Preview(widthDp = 320, heightDp = 840, fontScale = 2f)
@Composable
fun QuickScanLargeTextPreview() { AndroidAiTheme(darkTheme = false) { QuickScanScreen({}) } }
