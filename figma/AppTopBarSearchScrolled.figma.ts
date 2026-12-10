// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=58114-20530
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppSearchBar.kt
// component=AppSearchBar
import figma from 'figma'

const instance = figma.selectedInstance
const centered = instance.getEnum('Alignment', { Centered: true, 'Left aligned': false })
const search = instance.findInstance('Search bar')
const code = search.type === 'INSTANCE' ? search.executeTemplate().example : undefined
export default {
  example: figma.code`CompositionLocalProvider(
    LocalAppSearchBarElevated provides true,
    LocalAppSearchBarCentered provides ${centered},
) { ${code} }`,
  imports: [
    'import com.example.androidai.ui.components.AppSearchBar',
    'import com.example.androidai.ui.components.AppIconButton',
    'import com.example.androidai.ui.components.AppIconButtonStyle',
    'import com.example.androidai.ui.components.AppIconButtonColor',
    'import com.example.androidai.ui.components.AppIconButtonWidth',
    'import com.example.androidai.ui.components.AppButtonSize',
    'import com.example.androidai.ui.components.AppButtonShape',
    'import com.example.androidai.ui.components.AppTopBarAvatar',
    'import androidx.compose.foundation.text.input.rememberTextFieldState',
    'import androidx.compose.runtime.CompositionLocalProvider',
    'import com.example.androidai.ui.components.LocalAppSearchBarElevated',
    'import com.example.androidai.ui.components.LocalAppSearchBarCentered',
  ],
  id: 'android-ai-top-bar-search-scrolled',
  metadata: { nestable: true },
}
