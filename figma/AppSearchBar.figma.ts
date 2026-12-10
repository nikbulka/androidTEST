// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=52977-33813
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppSearchBar.kt
// component=AppSearchBar
import figma from 'figma'
const quote = (s: string) => s.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$').replace(/\r/g, '\\r').replace(/\n/g, '\\n')

const instance = figma.selectedInstance
const placeholder = quote(instance.getString('Placeholder text'))
const state = instance.getEnum('State', { Enabled: true, Hovered: true, Pressed: true })
if (state === undefined) throw new Error('Unsupported search interaction state')
const showAvatar = instance.getEnum('Show avatar', { True: true, False: false })
function child(name: string) {
  const node = instance.findInstance(name)
  return node.type === 'INSTANCE' ? node.executeTemplate().example : undefined
}
const leading = instance.getBoolean('Show leading icon') ? child('Leading-icon') : undefined
const first = instance.getBoolean('Show 1st trailing icon') ? child('1st trailing-icon') : undefined
const second = instance.getBoolean('Show 2nd trailing icon') ? child('2nd trailing-icon') : undefined
const avatar = showAvatar ? child('Avatar') : undefined
export default {
  example: figma.code`AppSearchBar(
    state = rememberTextFieldState(),
    placeholder = "${placeholder}",
    onSearch = { query -> /* Show results for query */ },
    ${leading ? figma.code`leadingIcon = { ${leading} },` : ''}
    ${first || second ? figma.code`actions = { ${first}
${second} },` : ''}
    ${avatar ? figma.code`avatar = { ${avatar} },` : ''}
)`,
  imports: [
    'import com.example.androidai.ui.components.AppSearchBar',
    'import androidx.compose.foundation.text.input.rememberTextFieldState',
    'import com.example.androidai.ui.components.icons.AppIcon',
    'import com.example.androidai.ui.components.icons.AppIconName',
  ],
  id: 'android-ai-search-bar',
  metadata: { nestable: true },
}
