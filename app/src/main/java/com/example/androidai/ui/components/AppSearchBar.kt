package com.example.androidai.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.androidai.ui.theme.AppTheme

/** Style inherited by connected search building blocks; explicit arguments take precedence. */
val LocalAppSearchBarElevated = staticCompositionLocalOf { false }
val LocalAppSearchBarCentered = staticCompositionLocalOf { false }

/**
 * State-based search input. Pass rememberTextFieldState() from the caller to save
 * query and selection; the caller owns results and handles the IME Search action.
 */
@Composable
fun AppSearchBar(
    state: TextFieldState,
    placeholder: String,
    modifier: Modifier = Modifier,
    onSearch: (String) -> Unit = {},
    elevated: Boolean = LocalAppSearchBarElevated.current,
    centered: Boolean = LocalAppSearchBarCentered.current,
    leadingIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    avatar: (@Composable () -> Unit)? = null,
) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = if (elevated) scheme.surfaceContainerHigh else scheme.surfaceContainerLow,
        contentColor = scheme.onSurfaceVariant,
    ) {
        Row(
            Modifier.heightIn(min = 56.dp).padding(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            leadingIcon?.invoke()
            BasicTextField(
                state = state,
                modifier = Modifier.weight(1f).padding(horizontal = if (leadingIcon == null) 20.dp else 4.dp)
                    .semantics { contentDescription = placeholder },
                textStyle = AppTheme.typography.bodyLarge.copy(
                    color = scheme.onSurface,
                    textAlign = if (centered) TextAlign.Center else TextAlign.Start,
                ),
                lineLimits = TextFieldLineLimits.SingleLine,
                cursorBrush = SolidColor(scheme.primary),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                onKeyboardAction = { onSearch(state.text.toString()) },
                decorator = { input ->
                    Box(contentAlignment = if (centered) Alignment.Center else Alignment.CenterStart) {
                        if (state.text.isEmpty()) Text(
                            placeholder,
                            style = AppTheme.typography.bodyLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = scheme.onSurfaceVariant,
                        )
                        input()
                    }
                },
            )
            actions()
            avatar?.let { Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) { it() } }
        }
    }
}
