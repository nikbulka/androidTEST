// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60273-8141
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppButton.kt
// component=AppButton
import figma from 'figma'

const instance = figma.selectedInstance
const style = instance.getEnum('Style', {
  Filled: 'AppButtonStyle.Filled',
  Text: 'AppButtonStyle.Text',
  Outline: 'AppButtonStyle.Outlined',
})
const color = instance.getEnum('Color', {
  Accent: 'AppButtonColor.Accent',
  Secondary: 'AppButtonColor.Secondary',
  White: 'AppButtonColor.White',
  Red: 'AppButtonColor.Error',
  Orange: 'AppButtonColor.Alert',
})
const shape = instance.getEnum('Type', {
  Round: 'AppButtonShape.Round',
  Square: 'AppButtonShape.Square',
})
const size = instance.getEnum('Size', {
  XSmall: 'AppButtonSize.XSmall',
  Small: 'AppButtonSize.Small',
  Medium: 'AppButtonSize.Medium',
  Large: 'AppButtonSize.Large',
  XLarge: 'AppButtonSize.XLarge',
  // UI Kit typo: the Enabled size variant has the measured 96 dp Large container.
  Enabled: 'AppButtonSize.Large',
})
const enabled = instance.getEnum('State', {
  Enabled: true, Hovered: true, Focused: true, Pressed: true, Disabled: false,
})
if (style === undefined || color === undefined || shape === undefined ||
    size === undefined || enabled === undefined) throw new Error('Unsupported Button variant')
const label = instance.getString('Label text')
  .replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$')
  .replace(/\r/g, '\\r').replace(/\n/g, '\\n')
const leading = instance.getBoolean('Show Left ') ? instance.getInstanceSwap('Left') : null
const trailing = instance.getBoolean('Show Right') ? instance.getInstanceSwap('Right') : null
let leadingCode
if (leading && leading.type === 'INSTANCE') {
  const result = leading.executeTemplate()
  if (leading.codeConnectId() !== null) leadingCode = result.example
}
let trailingCode
if (trailing && trailing.type === 'INSTANCE') {
  const result = trailing.executeTemplate()
  if (trailing.codeConnectId() !== null) trailingCode = result.example
}
// Focus-indicator visibility is a Figma prototype aid. Material 3 owns runtime focus/press/hover.
export default {
  example: figma.code`
AppButton(
    label = "${label}",
    onClick = { /* Perform the action */ },
    style = ${style},
    color = ${color},
    size = ${size},
    shape = ${shape},
    enabled = ${enabled},
    ${leadingCode ? figma.code`leadingIcon = { ${leadingCode} },` : ''}
    ${trailingCode ? figma.code`trailingIcon = { ${trailingCode} },` : ''}
)
`,
  imports: [
    'import com.example.androidai.ui.components.AppButton',
    'import com.example.androidai.ui.components.AppButtonStyle',
    'import com.example.androidai.ui.components.AppButtonColor',
    'import com.example.androidai.ui.components.AppButtonSize',
    'import com.example.androidai.ui.components.AppButtonShape',
  ],
  id: 'android-ai-app-button',
  metadata: { nestable: true },
}
