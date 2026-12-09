// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60305-14358
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppChip.kt
// component=AppChip
import figma from 'figma'

const instance = figma.selectedInstance
const type = instance.getEnum('Type', {
  Assistive: 'AppChipType.Assistive',
  Filter: 'AppChipType.Filter',
  Input: 'AppChipType.Input',
})
const selected = instance.getEnum('Selected', { False: false, True: true })
const enabled = instance.getEnum('State', {
  Enabled: true,
  Hovered: true,
  Focused: true,
  Pressed: true,
  Dragged: true,
  Disabled: false,
})
// Native Material 3 interactions render hover/focus/press/drag at runtime.
const configuration = instance.getEnum('Configurate', {
  Label: { leading: false, trailing: false },
  'Label & Trailing Icon': { leading: false, trailing: true },
  'Leading Icon & Label': { leading: true, trailing: false },
  'Leading Icon label & Trailing Icon': { leading: true, trailing: true },
})
const showLeading = instance.getEnum('Show Leading Icon', { False: false, True: true })
const showTrailing = instance.getEnum('Show Trailing Icon', { False: false, True: true })
if (type === undefined || selected === undefined || enabled === undefined ||
    configuration === undefined || showLeading === undefined || showTrailing === undefined) {
  throw new Error('Unsupported Chips variant; update the Code Connect mapping')
}
const text = instance.findText('label-text')
if (text.type !== 'TEXT') {
  throw new Error('Chips must contain the label-text layer')
}
const label = text.textContent
  .replace(/\\/g, '\\\\')
  .replace(/"/g, '\\"')
  .replace(/\$/g, '\\$')
  .replace(/\r/g, '\\r')
  .replace(/\n/g, '\\n')

// Selected Filter owns its original check drawable inside AppChip.
const leading = configuration.leading && showLeading &&
  !(type === 'AppChipType.Filter' && selected)
  ? instance.getInstanceSwap('Leading Icon')
  : null
const trailing = configuration.trailing && showTrailing
  ? instance.getInstanceSwap('Trailing Icon')
  : null

let leadingCode
if (leading && leading.type === 'INSTANCE') {
  const result = leading.executeTemplate()
  // Unmapped icons fall back to React in Figma; omit until Compose icons are connected.
  if (leading.codeConnectId() !== null) leadingCode = result.example
}
let trailingCode
if (trailing && trailing.type === 'INSTANCE') {
  const result = trailing.executeTemplate()
  if (trailing.codeConnectId() !== null) trailingCode = result.example
}

export default {
  example: figma.code`
AppChip(
    label = "${label}",
    onClick = { /* Update selection or perform the action */ },
    type = ${type},
    selected = ${selected},
    enabled = ${enabled},
    ${leadingCode ? figma.code`leadingIcon = { ${leadingCode} },` : ''}
    ${trailingCode ? figma.code`trailingIcon = { ${trailingCode} },` : ''}
)
`,
  imports: [
    'import com.example.androidai.ui.components.AppChip',
    'import com.example.androidai.ui.components.AppChipType',
  ],
  id: 'android-ai-app-chip',
  metadata: { nestable: true },
}
