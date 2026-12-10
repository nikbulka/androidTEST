// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=51964-63037
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppListItem.kt
// component=AppListItem
import figma from 'figma'

const instance = figma.selectedInstance
const type = instance.getEnum('Condition', {
  '1 line': 'AppListItemType.OneLine',
  '2 line': 'AppListItemType.TwoLine',
  '3 line+': 'AppListItemType.ThreeLine',
})
const showSupporting = instance.getEnum('Show supporting text', { False: false, True: true })
const showOverline = instance.getEnum('Show overline', { False: false, True: true })
const showLeading = instance.getEnum('Leading', {
  None: false,
  Monogram: instance.getBoolean('Show leading avatar'),
  Icon: instance.getBoolean('Show leading icon'),
  Image: instance.getBoolean('Show image'),
  Video: instance.getBoolean('Show video thumbnail'),
  'Check Box': instance.getBoolean('Show checkbox'),
  'Radio Button': instance.getBoolean('Show radio button'),
  Switch: instance.getBoolean('Show switch'),
})
const showTrailing = instance.getEnum('Trailing', {
  None: false,
  Icon: true,
  'Check Box': instance.getBoolean('Show checkbox'),
  'Radio Button': instance.getBoolean('Show radio button'),
  Switch: instance.getBoolean('Show switch'),
})
if (type === undefined || showSupporting === undefined || showOverline === undefined ||
    showLeading === undefined || showTrailing === undefined) {
  throw new Error('Unsupported List Item variant')
}
function kotlinText(value: string) {
  return value
    .replace(/\\/g, '\\\\')
    .replace(/"/g, '\\"')
    .replace(/\$/g, '\\$')
    .replace(/\r/g, '\\r')
    .replace(/\n/g, '\\n')
}
const headline = kotlinText(instance.getString('Headline'))
const supporting = kotlinText(instance.getString('Supporting text'))
const overline = kotlinText(instance.getString('Overline'))
const trailingText = kotlinText(instance.getString('Trailing supporting text'))
const showTrailingText = instance.getBoolean('Show trailing supporting text')
const showDivider = instance.getBoolean('Show divider')

// The template runtime flattens frame paths. Resolve direct content instances in
// layout order, excluding the overlay/divider; swapped icon names remain dynamic.
// Unconnected controls/media are deliberately omitted with an explicit note below.
// State-layer previews become native runtime interactions. The divider uses Material 3's
// standard full-width shape; Swap divider type has no matching AppListItem prop.
const slotInstances = instance.findLayers(node =>
  node.type === 'INSTANCE' && node.name !== 'state-layer overlay' && node.name !== 'Divider',
)
function connectedSlot(position: 'first' | 'last') {
  const child = position === 'first' ? slotInstances[0] : slotInstances[slotInstances.length - 1]
  if (child && child.type === 'INSTANCE') {
    const result = child.executeTemplate()
    if (child.codeConnectId() !== null) return result.example
  }
  return undefined
}
const leadingCode = showLeading ? connectedSlot('first') : undefined
const trailingCode = showTrailing ? connectedSlot('last') : undefined

export default {
  example: figma.code`
AppListItem(
    headline = "${headline}",
    type = ${type},
    ${showSupporting ? figma.code`supportingText = "${supporting}",` : ''}
    ${showOverline ? figma.code`overline = "${overline}",` : ''}
    ${showTrailingText ? figma.code`trailingText = "${trailingText}",` : ''}
    ${leadingCode ? figma.code`leadingContent = { ${leadingCode} },` : ''}
    ${trailingCode ? figma.code`trailingContent = { ${trailingCode} },` : ''}
    showDivider = ${showDivider},
)
${showLeading && !leadingCode ? '// Connect the selected leading component and fill leadingContent before using this variant.' : ''}
${showTrailing && !trailingCode ? '// Connect the selected trailing component and fill trailingContent before using this variant.' : ''}
`,
  imports: [
    'import com.example.androidai.ui.components.AppListItem',
    'import com.example.androidai.ui.components.AppListItemType',
  ],
  id: 'android-ai-app-list-item',
  metadata: { nestable: true },
}
