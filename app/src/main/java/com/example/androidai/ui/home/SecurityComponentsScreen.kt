package com.example.androidai.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.components.AppCard
import com.example.androidai.ui.components.AppCardStyle
import com.example.androidai.ui.components.AppSwitch
import com.example.androidai.ui.components.icons.AppIcon
import com.example.androidai.ui.components.icons.AppIconName

private data class SecurityTile(
    val title: String,
    val description: String,
    val icon: AppIconName,
    val flag: Int? = null,
)

private val systemTiles = listOf(
    SecurityTile("Сканер", "Проверка системы на наличие угроз", AppIconName.DocumentSearch),
    SecurityTile("SpIDer Guard", "Файловый монитор", AppIconName.HardDrive, 0),
    SecurityTile("Аудитор безопасности", "Помощь в решении проблем безопасности", AppIconName.Verified),
    SecurityTile("Исключения", "Исключение объектов из проверки Сканером и SpIDer Guard", AppIconName.Checklist),
    SecurityTile("Карантин", "Изоляция обнаруженных угроз", AppIconName.Sciense),
)
private val toolTiles = listOf(
    SecurityTile("Фильтр звонков и СМС", "Защита от нежелательных звонков и СМС", AppIconName.Phone, 1),
    SecurityTile("URL фильтр", "Запрет доступа к категориям и отдельным сайтам", AppIconName.Language, 2),
    SecurityTile("Брандмауэр", "Контроль сетевой активности приложений", AppIconName.Brick, 3),
    SecurityTile("Родительский контроль", "Настройка доступа к компонентам и приложениям", AppIconName.AccountCircle, 4),
    SecurityTile("Антивор", "Помощь в поиске устройства в случае пропажи", AppIconName.MobileTheft, 5),
)

/** Figma Security components_dark; switches control test fixtures only. */
@Composable
internal fun SecurityComponentsScreen(
    flags: BooleanArray,
    onToggle: (Int, Boolean) -> Unit,
    onAction: (String) -> Unit,
    padding: PaddingValues,
) {
    val direction = LocalLayoutDirection.current
    LazyColumn(
        modifier = Modifier.fillMaxSize().consumeWindowInsets(padding),
        contentPadding = PaddingValues(
            start = padding.calculateStartPadding(direction) + 16.dp,
            end = padding.calculateEndPadding(direction) + 16.dp,
            top = padding.calculateTopPadding() + 16.dp,
            bottom = padding.calculateBottomPadding() + 16.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(28.dp),
    ) {
        item(key = "system") { SecuritySection("ЗАЩИТА СИСТЕМЫ", systemTiles, flags, onToggle, onAction) }
        item(key = "tools") { SecuritySection("ИНСТРУМЕНТЫ", toolTiles, flags, onToggle, onAction) }
    }
}

@Composable
private fun SecuritySection(
    title: String,
    tiles: List<SecurityTile>,
    flags: BooleanArray,
    onToggle: (Int, Boolean) -> Unit,
    onAction: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            title,
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val columns = if ((maxWidth < 328.dp) || (LocalDensity.current.fontScale >= 1.5f)) 1 else 2
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                tiles.chunked(columns).forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        row.forEach { tile ->
                            AppCard(
                                modifier = Modifier.weight(1f).fillMaxHeight(),
                                style = AppCardStyle.Elevated,
                                onClick = { onAction(tile.title) },
                                contentPadding = PaddingValues(16.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().height(48.dp),
                                    verticalAlignment = Alignment.Top,
                                ) {
                                    AppIcon(
                                        tile.icon, contentDescription = null,
                                        modifier = Modifier.size(24.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Spacer(Modifier.weight(1f))
                                    tile.flag?.let { index ->
                                        AppSwitch(
                                            checked = flags[index],
                                            onCheckedChange = { onToggle(index, it) },
                                            contentDescription = tile.title,
                                            modifier = Modifier.offset(y = (-8).dp),
                                        )
                                    }
                                }
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    tile.title,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    tile.description,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        if (row.size < columns) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
