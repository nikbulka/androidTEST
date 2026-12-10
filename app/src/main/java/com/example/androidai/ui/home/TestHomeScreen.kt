package com.example.androidai.ui.home

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.AppBottomNavigation
import com.example.androidai.ui.components.AppBottomNavigationItem
import com.example.androidai.ui.components.AppCard
import com.example.androidai.ui.components.AppCardHeader
import com.example.androidai.ui.components.AppChip
import com.example.androidai.ui.components.AppMainShield
import com.example.androidai.ui.components.AppMainShieldState
import com.example.androidai.ui.components.AppTextButton
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Interactive test composition of the Figma home design and Code Connect components.
 * All security data is a fixture. No scans, subscriptions or network operations run.
 * Navigation, protection state, row scroll positions and the update label survive
 * Activity recreation through saveable state.
 */
@Composable
fun TestHomeScreen(
    modifier: Modifier = Modifier,
    darkTheme: Boolean = isSystemInDarkTheme(),
    initialProtectionState: AppMainShieldState = AppMainShieldState.Ok,
    initialTab: Int = 0,
) {
    var protectionState by rememberSaveable { mutableStateOf(initialProtectionState) }
    var selectedTab by rememberSaveable { mutableIntStateOf(initialTab) }
    var updated by rememberSaveable { mutableStateOf("17.04.25 12:30") }
    var dialogTitle by rememberSaveable { mutableStateOf<String?>(null) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val pages = rememberSaveableStateHolder()
    val tabs = listOf("Главная" to AppIconName.Home, "Защита" to AppIconName.Security, "Настройки" to AppIconName.Settings)
    val action: (String) -> Unit = { dialogTitle = it }

    Box(modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
            snackbarHost = { SnackbarHost(snackbar) },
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
                if (selectedTab == 0) {
                    HomeContent(
                        state = protectionState,
                        darkTheme = darkTheme,
                        padding = innerPadding,
                        updated = updated,
                        onAction = action,
                        onProtection = { selectedTab = 1 },
                    ) {
                        updated = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yy HH:mm"))
                        scope.launch { snackbar.showSnackbar("Тестовое обновление баз завершено") }
                    }
                } else {
                    ProtectionTestPanel(
                        title = tabs[selectedTab].first,
                        state = protectionState,
                        onStateChange = { protectionState = it },
                        onHome = { selectedTab = 0 },
                        padding = innerPadding,
                    )
                }
            }
        }
        // Keep status icons legible when lazy content scrolls behind the system bar.
        Box(
            Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars)
                .background(
                    if (selectedTab == 0) protectionTopColor(protectionState, darkTheme)
                    else MaterialTheme.colorScheme.surface,
                ),
        )
    }

    dialogTitle?.let { title ->
        AlertDialog(
            onDismissRequest = { dialogTitle = null },
            title = { Text(title) },
            text = { Text("Тестовый режим: действие выбрано. Реальные операции защиты и покупки не выполняются.") },
            confirmButton = { AppTextButton("Понятно", onClick = { dialogTitle = null }) },
        )
    }
}

@Composable
private fun HomeContent(
    state: AppMainShieldState,
    darkTheme: Boolean,
    padding: PaddingValues,
    updated: String,
    onAction: (String) -> Unit,
    onProtection: () -> Unit,
    onRefresh: () -> Unit,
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
                    onProfile = { onAction("Профиль") },
                    onNotifications = { onAction("Уведомления") },
                    onProtection = onProtection,
                )
                HomeStories { (_, title) -> onAction(title) }
                Spacer(Modifier.height(16.dp))
                QuickActionsCard(onAction, Modifier.fillMaxWidth().padding(horizontal = 16.dp))
            }
        }
        item(key = "bases") {
            VirusBasesRow(updated, onRefresh, Modifier.fillMaxWidth().padding(horizontal = 16.dp))
        }
        item(key = "statistics") {
            StatisticsCard(onAction, Modifier.fillMaxWidth().padding(horizontal = 16.dp))
        }
        item(key = "events") {
            EventsCard(onAction, Modifier.fillMaxWidth().padding(horizontal = 16.dp))
        }
        item(key = "bottom-space") { Spacer(Modifier.height(4.dp)) }
    }
}

@Composable
private fun ProtectionTestPanel(
    title: String,
    state: AppMainShieldState,
    onStateChange: (AppMainShieldState) -> Unit,
    onHome: () -> Unit,
    padding: PaddingValues,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().consumeWindowInsets(padding),
        contentPadding = PaddingValues(
            start = padding.calculateStartPadding(LocalLayoutDirection.current) + 16.dp,
            end = padding.calculateEndPadding(LocalLayoutDirection.current) + 16.dp,
            top = padding.calculateTopPadding() + 16.dp,
            bottom = padding.calculateBottomPadding() + 16.dp,
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                AppCardHeader(title)
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Выберите состояние для проверки главного экрана", style = MaterialTheme.typography.bodyLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppMainShieldState.entries.forEach { option ->
                            AppChip(
                                label = when (option) {
                                    AppMainShieldState.Ok -> "Защищено"
                                    AppMainShieldState.Warning -> "Внимание"
                                    AppMainShieldState.Error -> "Ошибка"
                                },
                                selected = state == option,
                                onClick = { onStateChange(option) },
                                modifier = Modifier.testTag("state_${option.name.lowercase()}"),
                            )
                        }
                    }
                }
            }
        }
        item { AppMainShield(state = state, contentDescription = protectionTitle(state)) }
        item { Text(protectionTitle(state), style = MaterialTheme.typography.titleLarge) }
        item { AppTextButton("На главный экран", onClick = onHome) }
    }
}
