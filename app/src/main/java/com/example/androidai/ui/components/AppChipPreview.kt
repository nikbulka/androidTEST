package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidai.R
import com.example.androidai.ui.theme.AndroidAiTheme

@Composable
private fun ChipExamples() {
    var selected by rememberSaveable { mutableStateOf(false) }
    Surface {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Assistive", style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppChip("Label", onClick = {}, type = AppChipType.Assistive)
                AppChip("Label", onClick = {}, type = AppChipType.Assistive, enabled = false)
            }
            Text("Filter", style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppChip("Label", onClick = { selected = !selected }, selected = selected)
                AppChip("Label", onClick = {}, selected = true)
                AppChip("Label", onClick = {}, selected = true, enabled = false)
            }
            Text("Input", style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppChip("Label", onClick = {}, type = AppChipType.Input)
                AppChip("Label", onClick = {}, type = AppChipType.Input, selected = true)
                AppChip("Label", onClick = {}, type = AppChipType.Input, enabled = false)
            }
            Text("Слоты иконок", style = MaterialTheme.typography.titleLarge)
            AppChip(
                label = "Иконки",
                onClick = {},
                leadingIcon = { ExampleIcon() },
                trailingIcon = { ExampleIcon() },
            )
        }
    }
}

@Composable
private fun ExampleIcon() {
    Icon(painterResource(R.drawable.ic_chip_selected_check), contentDescription = null)
}

@Preview(name = "Chips — светлая тема", widthDp = 360)
@Composable
fun AppChipLightPreview() {
    AndroidAiTheme(darkTheme = false) { ChipExamples() }
}

@Preview(name = "Chips — тёмная тема", widthDp = 360)
@Composable
fun AppChipDarkPreview() {
    AndroidAiTheme(darkTheme = true) { ChipExamples() }
}
