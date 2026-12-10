// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=54446-25289
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppSwitch.kt
// component=AppSwitch
import figma from 'figma'

const instance = figma.selectedInstance
const checked = instance.getEnum('Selected', { False: false, True: true })
const enabled = instance.getEnum('State', {
  Enabled: true, Hovered: true, Focused: true, Pressed: true, Disabled: false,
})
const showIcon = instance.getEnum('Icon', { False: false, True: true })
if (checked === undefined || enabled === undefined || showIcon === undefined) {
  throw new Error('Unsupported Switch variant')
}
let iconCode
if (showIcon) {
  const icon = instance.findInstance('Icon')
  if (icon.type === 'INSTANCE') {
    const result = icon.executeTemplate()
    if (icon.codeConnectId() !== null) iconCode = result.example
  }
}
export default {
  example: figma.code`
AppSwitch(
    checked = ${checked},
    onCheckedChange = { /* Update the checked state */ },
    contentDescription = null, // The enclosing setting row supplies the label.
    enabled = ${enabled},
    ${iconCode ? figma.code`thumbContent = { ${iconCode} },` : ''}
)
`,
  imports: ['import com.example.androidai.ui.components.AppSwitch'],
  id: 'android-ai-app-switch',
  metadata: { nestable: true },
}
