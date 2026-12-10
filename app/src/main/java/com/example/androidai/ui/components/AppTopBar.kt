package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidai.ui.theme.AppTheme

enum class AppTopBarConfiguration { SmallCentered, Search, SmallImage, Small, Title, Logo, Medium, Large }

/**
 * UI Kit App bar. Flat is transparent; elevated adds surfaceContainerLow and an
 * outlineVariant divider. The caller derives [elevated] from its scroll state.
 * Insets are owned here: pass WindowInsets(0) when a host already consumes them.
 * Actions, navigation, search and avatar remain independently interactive slots.
 * Medium/Large retain the library's expanded layout (112/115 dp at normal text size).
 */
@Composable
fun AppTopBar(
    modifier: Modifier = Modifier,
    configuration: AppTopBarConfiguration = AppTopBarConfiguration.Small,
    elevated: Boolean = false,
    windowInsets: WindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
    title: @Composable () -> Unit = {},
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    avatar: (@Composable () -> Unit)? = null,
    image: @Composable () -> Unit = {},
    searchField: @Composable () -> Unit = {},
    branding: @Composable () -> Unit = { AppTopBarBrand() },
) {
    val scheme = MaterialTheme.colorScheme
    val background = if (elevated) scheme.surfaceContainerLow else Color.Transparent
    val colors = TopAppBarDefaults.topAppBarColors(
        containerColor = Color.Transparent,
        scrolledContainerColor = Color.Transparent,
        titleContentColor = scheme.onSurface,
        navigationIconContentColor = scheme.onSurfaceVariant,
        actionIconContentColor = scheme.onSurfaceVariant,
    )
    val textStyle = when (configuration) {
        AppTopBarConfiguration.Medium -> AppTheme.typography.titleLarge.copy(fontSize = 28.sp, lineHeight = 36.sp)
        AppTopBarConfiguration.Large -> AppTheme.typography.displaySmallEmphasized.copy(fontWeight = FontWeight.Normal)
        AppTopBarConfiguration.Title -> AppTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium)
        else -> AppTheme.typography.titleLarge
    }
    Surface(modifier = modifier.fillMaxWidth(), color = background, contentColor = scheme.onSurface) {
        Box {
            Column {
                ProvideTextStyle(textStyle) {
                    when (configuration) {
                        AppTopBarConfiguration.SmallCentered -> CenterAlignedTopAppBar(
                            title = { ProvideTextStyle(textStyle) { title() } },
                            navigationIcon = navigationIcon,
                            actions = {
                                actions()
                                avatar?.let { Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) { it() } }
                            },
                            expandedHeight = 64.dp,
                            windowInsets = windowInsets,
                            colors = colors,
                        )
                        AppTopBarConfiguration.Small, AppTopBarConfiguration.Title, AppTopBarConfiguration.SmallImage -> TopAppBar(
                            title = { ProvideTextStyle(textStyle) { if (configuration == AppTopBarConfiguration.SmallImage) image() else title() } },
                            navigationIcon = navigationIcon,
                            actions = actions,
                            expandedHeight = 64.dp,
                            windowInsets = windowInsets,
                            colors = colors,
                        )
                        AppTopBarConfiguration.Medium, AppTopBarConfiguration.Large -> Column(
                            Modifier.windowInsetsPadding(windowInsets),
                        ) {
                            Row(
                                Modifier.fillMaxWidth().padding(top = 8.dp, start = 4.dp, end = 4.dp).heightIn(min = 48.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                navigationIcon()
                                Spacer(Modifier.weight(1f))
                                actions()
                            }
                            Box(Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 12.dp)) { title() }
                        }
                        AppTopBarConfiguration.Search -> Row(
                            Modifier.windowInsetsPadding(windowInsets).fillMaxWidth()
                                .heightIn(min = 64.dp).padding(horizontal = 4.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            navigationIcon()
                            Box(Modifier.weight(1f).padding(horizontal = 4.dp)) { searchField() }
                            actions()
                            avatar?.let { Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) { it() } }
                        }
                        AppTopBarConfiguration.Logo -> Row(
                            Modifier.windowInsetsPadding(windowInsets).fillMaxWidth()
                                .heightIn(min = 64.dp).padding(start = 16.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(Modifier.weight(1f)) { branding() }
                            actions()
                        }
                    }
                }
            }
            if (elevated) HorizontalDivider(Modifier.align(Alignment.BottomCenter), color = scheme.outlineVariant)
        }
    }
}
