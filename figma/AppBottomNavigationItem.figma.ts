// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=58016-36961
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppBottomNavigation.kt
// component=AppBottomNavigationItem
import figma from 'figma'

const instance = figma.selectedInstance
const selected = instance.getEnum('Selected', { False: false, True: true })
const enabled = instance.getEnum('State', {
  Enabled: true,
  Hovered: true,
  Focused: true,
  Pressed: true,
})
const hasBadge = instance.getEnum('Badge', { None: false, Small: true, Large: true })
const showLabel = instance.getBoolean('Show Label Text')
if (selected === undefined || enabled === undefined || hasBadge === undefined) {
  throw new Error('Unsupported navigation item variant')
}
const label = instance.getString('Label text')
  .replace(/\\/g, '\\\\')
  .replace(/"/g, '\\"')
  .replace(/\$/g, '\\$')
  .replace(/\r/g, '\\r')
  .replace(/\n/g, '\\n')
const icon = instance.getInstanceSwap(selected ? 'Icon (Selected)' : 'Icon')
let iconCode
if (icon && icon.type === 'INSTANCE') {
  const result = icon.executeTemplate()
  if (icon.codeConnectId() !== null) iconCode = result.example
}
const badge = hasBadge ? instance.findInstance('Badges') : null
let badgeCode
if (badge && badge.type === 'INSTANCE') {
  const result = badge.executeTemplate()
  if (badge.codeConnectId() !== null) badgeCode = result.example
}
// Hover, focus and press are native runtime interactions. Labels remain available
// to accessibility even when hidden. The caller owns selection and navigation.
export default {
  example: figma.code`
AppBottomNavigationItem(
    label = "${label}",
    selected = ${selected},
    onClick = { /* Select this destination */ },
    enabled = ${enabled},
    showLabel = ${showLabel},
    icon = { ${iconCode} },
    ${badgeCode ? figma.code`badge = { ${badgeCode} },` : ''}
)
${!iconCode ? '// Connect the selected icon and fill the icon lambda before using this item.' : ''}
${hasBadge && !badgeCode ? '// Connect the badge component and fill the badge slot before using this variant.' : ''}
`,
  imports: ['import com.example.androidai.ui.components.AppBottomNavigationItem'],
  id: 'android-ai-bottom-navigation-item',
  metadata: { nestable: true, props: { showLabel, selected } },
}
