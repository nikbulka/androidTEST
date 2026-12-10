// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60278-28989
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppIconButton.kt
// component=AppIconButton
import figma from 'figma'

const instance = figma.selectedInstance
const style = instance.getEnum('Style', {
  Standard: 'AppIconButtonStyle.Standard',
  Filled: 'AppIconButtonStyle.Filled',
  Outlined: 'AppIconButtonStyle.Outlined',
})
const color = instance.getEnum('Color', {
  None: 'AppIconButtonColor.Default',
  Accent: 'AppIconButtonColor.Accent',
  White: 'AppIconButtonColor.White',
})
const shape = instance.getEnum('Type', {
  Round: 'AppButtonShape.Round',
  Square: 'AppButtonShape.Square',
})
let size = instance.getEnum('Size', {
  XSmall: 'AppButtonSize.XSmall', Small: 'AppButtonSize.Small',
  Medium: 'AppButtonSize.Medium', Large: 'AppButtonSize.Large',
  XLarge: 'AppButtonSize.XLarge', Round: 'LegacyWide',
})
const width = instance.getEnum('Width', {
  Narrow: 'AppIconButtonWidth.Narrow',
  Default: 'AppIconButtonWidth.Default',
  Wide: 'AppIconButtonWidth.Wide',
  // These 25 Outlined variants have transposed size/width fields in the UI Kit.
  XSmall: 'AppIconButtonWidth.Wide', Small: 'AppIconButtonWidth.Wide',
  Medium: 'AppIconButtonWidth.Wide', Large: 'AppIconButtonWidth.Wide',
  XLarge: 'AppIconButtonWidth.Wide',
})
if (size === 'LegacyWide') {
  size = instance.getEnum('Width', {
    XSmall: 'AppButtonSize.XSmall', Small: 'AppButtonSize.Small',
    Medium: 'AppButtonSize.Medium', Large: 'AppButtonSize.Large',
    XLarge: 'AppButtonSize.XLarge',
    Narrow: undefined, Default: undefined, Wide: undefined,
  })
}
const enabled = instance.getEnum('State', {
  Enabled: true, Hovered: true, Focused: true, Pressed: true, Disabled: false,
})
if (style === undefined || color === undefined || shape === undefined ||
    size === undefined || width === undefined || enabled === undefined) {
  throw new Error('Unsupported Icon button variant')
}
const icon = instance.getInstanceSwap('Icon')
let iconCode
let actionLabel = 'Укажите название действия'
if (icon && icon.type === 'INSTANCE') {
  const result = icon.executeTemplate()
  if (icon.codeConnectId() !== null) iconCode = result.example
  const label = result.metadata?.props?.actionLabel
  if (typeof label === 'string') actionLabel = label
}
actionLabel = actionLabel.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$')
export default {
  example: figma.code`
AppIconButton(
    label = "${actionLabel}",
    onClick = { /* Perform the action */ },
    style = ${style},
    color = ${color},
    size = ${size},
    width = ${width},
    shape = ${shape},
    enabled = ${enabled},
    icon = { ${iconCode} },
)
${!iconCode ? '// Connect the swapped icon and fill the icon lambda before using this button.' : ''}
`,
  imports: [
    'import com.example.androidai.ui.components.AppIconButton',
    'import com.example.androidai.ui.components.AppIconButtonStyle',
    'import com.example.androidai.ui.components.AppIconButtonColor',
    'import com.example.androidai.ui.components.AppIconButtonWidth',
    'import com.example.androidai.ui.components.AppButtonSize',
    'import com.example.androidai.ui.components.AppButtonShape',
  ],
  id: 'android-ai-app-icon-button',
  metadata: { nestable: true },
}
