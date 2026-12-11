package com.example.androidai.ui.home

import android.os.SystemClock

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.platform.LocalUriHandler
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.AppBottomNavigation
import com.example.androidai.ui.components.AppBottomNavigationItem
import com.example.androidai.ui.components.AppChip
import com.example.androidai.ui.components.AppMainShieldState
import com.example.androidai.ui.components.AppTextButton
import com.example.androidai.ui.components.AppTopBar
import com.example.androidai.ui.components.AppTopBarConfiguration
import com.example.androidai.ui.components.AppTopBarText
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Three test pages composed from Figma and the connected component library.
 * Security switches are local fixtures; no scan, telemetry, purchase or server
 * operation is performed. Navigation, options and scroll positions are saveable.
 */
@Composable
fun TestHomeScreen(
    modifier: Modifier = Modifier,
    darkTheme: Boolean = isSystemInDarkTheme(),
    initialProtectionState: AppMainShieldState = AppMainShieldState.Ok,
    initialTab: Int = 0,
    themeLabel: String = "Системная",
    onThemeChange: (String) -> Unit = {},
) {
    var protectionState by rememberSaveable { mutableStateOf(initialProtectionState) }
    var selectedTab by rememberSaveable { mutableIntStateOf(initialTab) }
    var updated by rememberSaveable { mutableStateOf("17.04.25 12:30") }
    var basesState by rememberSaveable { mutableStateOf(VirusBasesState.Current) }
    var basesDeadline by rememberSaveable { mutableLongStateOf(0L) }
    var basesProgress by remember { mutableFloatStateOf(0f) }
    var securityFlags by rememberSaveable { mutableStateOf(BooleanArray(securityComponentTitles.size) { true }) }
    val disabledComponents = securityComponentTitles.filterIndexed { index, _ -> !securityFlags[index] }
    val effectiveProtectionState = if (basesState.showsError || disabledComponents.isNotEmpty()) {
        AppMainShieldState.Error
    } else protectionState

    // The deadline survives tab changes and Activity/process restoration. Coroutine
    // cancellation follows composition; no timer or detached job outlives the screen.
    LaunchedEffect(basesState, basesDeadline) {
        val updatingState = basesState
        if (updatingState.isUpdating) {
            while (true) {
                val remaining = basesDeadline - SystemClock.elapsedRealtime()
                basesProgress = (1f - remaining.toFloat() / VIRUS_BASES_UPDATE_DURATION_MS).coerceIn(0f, 1f)
                if (remaining <= 0L) break
                delay(minOf(100L, remaining).milliseconds)
            }
            if (updatingState == VirusBasesState.UpdatingToStale) {
                basesState = VirusBasesState.Stale
            } else {
                updated = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yy HH:mm"))
                basesState = VirusBasesState.Current
            }
            basesDeadline = 0L
        }
    }
    val refreshBases: () -> Unit = {
        if (!basesState.isUpdating) {
            basesProgress = 0f
            basesDeadline = SystemClock.elapsedRealtime() + VIRUS_BASES_UPDATE_DURATION_MS
            basesState = if (basesState == VirusBasesState.Stale) VirusBasesState.UpdatingToCurrent else VirusBasesState.UpdatingToStale
        }
    }
    val stopBases: () -> Unit = {
        if (basesState.isUpdating) {
            basesState = if (basesState == VirusBasesState.UpdatingToCurrent) VirusBasesState.Stale else VirusBasesState.Current
            basesDeadline = 0L
            basesProgress = 0f
        }
    }
    var dialogTitle by rememberSaveable { mutableStateOf<String?>(null) }
    var detailPage by rememberSaveable { mutableStateOf<HomeDetailPage?>(null) }
    val uriHandler = LocalUriHandler.current
    val openStory: () -> Unit = {
        try {
            uriHandler.openUri("https://drweb.com")
        } catch (_: IllegalArgumentException) {
            dialogTitle = "Не удалось открыть drweb.com"
        }
    }
    NavigationBackHandler(
        state = rememberNavigationEventState(currentInfo = NavigationEventInfo.None),
        isBackEnabled = detailPage != null,
    ) { detailPage = null }
    var choiceTitle by rememberSaveable { mutableStateOf<String?>(null) }
    var connection by rememberSaveable { mutableStateOf("Wi-Fi и мобильная сеть") }
    var updates by rememberSaveable { mutableStateOf("Wi-Fi и мобильная сеть") }
    var notificationStyle by rememberSaveable { mutableStateOf("Системная") }
    var settingsFlags by rememberSaveable { mutableStateOf(booleanArrayOf(true, true, false, false)) }
    val pages = rememberSaveableStateHolder()
    val tabs = listOf("Главная" to AppIconName.Home, "Защита" to AppIconName.Security, "Настройки" to AppIconName.Settings)
    val action: (String) -> Unit = { title ->
        when (title) {
            "Уведомления" -> detailPage = HomeDetailPage.Notifications
            "Быстрое сканирование" -> detailPage = HomeDetailPage.QuickScan
            "Тема", "Тип подключения", "Обновление вирусных баз", "Вид панели уведомлений" -> choiceTitle = title
            else -> dialogTitle = title
        }
    }

    Box(modifier.fillMaxSize()) {
        val page = detailPage
        if (page != null) {
            pages.SaveableStateProvider(page.name) {
                when (page) {
                    HomeDetailPage.Notifications -> NotificationsScreen(
                        onBack = { detailPage = null },
                        onDetails = { dialogTitle = "Вирусные базы устарели" },
                        onMore = { dialogTitle = "Действия с уведомлениями" },
                        modifier = Modifier.fillMaxSize(),
                    )
                    HomeDetailPage.QuickScan -> QuickScanScreen(
                        onBack = { detailPage = null },
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        } else {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.surface,
                contentWindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
                topBar = {
                    if (selectedTab != 0) {
                        AppTopBar(
                            configuration = AppTopBarConfiguration.Title,
                            title = { AppTopBarText(if (selectedTab == 1) "Компоненты защиты" else "Настройки") },
                        )
                    }
                },
                bottomBar = {
                    AppBottomNavigation {
                        tabs.forEachIndexed { index, (label, icon) ->
                            AppBottomNavigationItem(
                                label = label,
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = { AppIcon(icon, contentDescription = null) },
                            )
                        }
                    }
                },
            ) { innerPadding ->
                pages.SaveableStateProvider(selectedTab) {
                    when (selectedTab) {
                        0 -> HomeContent(
                            state = effectiveProtectionState,
                            disabledComponents = disabledComponents,
                            darkTheme = darkTheme,
                            padding = innerPadding,
                            updated = updated,
                            basesState = basesState,
                            updateProgress = basesProgress,
                            onAction = action,
                            onStory = openStory,
                            onProtection = { selectedTab = 1 },
                            onRefresh = refreshBases,
                            onStop = stopBases,
                        )
                        1 -> SecurityComponentsScreen(
                            flags = securityFlags,
                            onToggle = { index, value ->
                                securityFlags = securityFlags.copyOf().also { it[index] = value }
                            },
                            onAction = action,
                            padding = innerPadding,
                        )
                        2 -> SettingsScreen(
                            theme = themeLabel,
                            connection = connection,
                            updates = updates,
                            flags = settingsFlags,
                            onToggle = { index, value ->
                                settingsFlags = settingsFlags.copyOf().also { it[index] = value }
                            },
                            onAction = action,
                            padding = innerPadding,
                        )
                    }
                }
            }
            if (selectedTab == 0) {
                Box(
                    Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars)
                        .background(protectionTopColor(effectiveProtectionState, darkTheme)),
                )
            }
        }
    }

    dialogTitle?.let { title ->
        AlertDialog(
            onDismissRequest = { dialogTitle = null },
            title = { Text(title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        when (title) {
                            "Вирусные базы устарели" -> "Вернитесь на главный экран и обновите вирусные базы в соответствующей секции."
                            "Не удалось открыть drweb.com" -> "Для открытия https://drweb.com установите браузер."
                            else -> "Тестовый режим: реальные операции защиты, отправка данных и покупки не выполняются."
                        },
                    )
                    if (title == "О приложении") {
                        Text("Состояние главного экрана", style = MaterialTheme.typography.titleSmall)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AppMainShieldState.entries.forEach { option ->
                                AppChip(
                                    label = when (option) {
                                        AppMainShieldState.Ok -> "Защищено"
                                        AppMainShieldState.Warning -> "Внимание"
                                        AppMainShieldState.Error -> "Ошибка"
                                    },
                                    selected = protectionState == option,
                                    onClick = { protectionState = option },
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = { AppTextButton("Понятно", onClick = { dialogTitle = null }) },
        )
    }

    choiceTitle?.let { title ->
        val options = when (title) {
            "Тема" -> listOf("Системная", "Светлая", "Тёмная")
            "Вид панели уведомлений" -> listOf("Системная", "Компактная")
            else -> listOf("Wi-Fi и мобильная сеть", "Только Wi-Fi")
        }
        val selected = when (title) {
            "Тема" -> themeLabel
            "Тип подключения" -> connection
            "Обновление вирусных баз" -> updates
            else -> notificationStyle
        }
        AlertDialog(
            onDismissRequest = { choiceTitle = null },
            title = { Text(title) },
            text = {
                Column {
                    options.forEach { value ->
                        Row(
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                                .selectable(selected = selected == value, role = Role.RadioButton) {
                                    when (title) {
                                        "Тема" -> onThemeChange(value)
                                        "Тип подключения" -> connection = value
                                        "Обновление вирусных баз" -> updates = value
                                        else -> notificationStyle = value
                                    }
                                    choiceTitle = null
                                },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            RadioButton(selected = selected == value, onClick = null)
                            Text(value)
                        }
                    }
                }
            },
            confirmButton = { AppTextButton("Отмена", onClick = { choiceTitle = null }) },
        )
    }
}

@Composable
private fun HomeContent(
    state: AppMainShieldState,
    disabledComponents: List<String>,
    darkTheme: Boolean,
    padding: PaddingValues,
    updated: String,
    basesState: VirusBasesState,
    updateProgress: Float,
    onAction: (String) -> Unit,
    onStory: () -> Unit,
    onProtection: () -> Unit,
    onRefresh: () -> Unit,
    onStop: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().consumeWindowInsets(padding).testTag("home_content"),
        state = rememberLazyListState(),
        contentPadding = padding,
        verticalArrangement = Arrangement.spacedBy(28.dp),
    ) {
        item(key = "intro") {
            Column(Modifier.fillMaxWidth().homeGradient(state, darkTheme)) {
                HomeHeader(
                    state = state,
                    disabledComponents = disabledComponents,
                    onProfile = { onAction("Профиль") },
                    onNotifications = { onAction("Уведомления") },
                    onProtection = onProtection,
                )
                HomeStories { onStory() }
                Spacer(Modifier.height(16.dp))
                QuickActionsCard(onAction, Modifier.fillMaxWidth().padding(horizontal = 16.dp))
            }
        }
        item(key = "bases") {
            VirusBasesRow(
                updated = updated,
                onRefresh = onRefresh,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                state = basesState,
                progress = updateProgress,
                onStop = onStop,
            )
        }
        item(key = "statistics") { StatisticsCard(onAction, Modifier.fillMaxWidth().padding(horizontal = 16.dp)) }
        item(key = "events") { EventsCard(onAction, Modifier.fillMaxWidth().padding(horizontal = 16.dp)) }
        item(key = "bottom-space") { Spacer(Modifier.height(4.dp)) }
    }
}
