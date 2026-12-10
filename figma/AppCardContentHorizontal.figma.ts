// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=57314-35871
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppCardContent.kt
// component=AppCardIconContent
import figma from 'figma'
const quote = (s: string) => s.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$').replace(/\r/g, '\\r').replace(/\n/g, '\\n')

const instance = figma.selectedInstance
function child(name: string) {
  const node = instance.findInstance(name)
  return node.type === 'INSTANCE' ? node.executeTemplate().example : undefined
}
function swapped(name: string) {
  const node = instance.getInstanceSwap(name)
  return node?.type === 'INSTANCE' ? node.executeTemplate().example : undefined
}
function slotCode(node: ReturnType<typeof instance.getInstanceSwap>) {
  if (node?.type !== 'INSTANCE') return undefined
  const result = node.executeTemplate()
  return node.codeConnectId() !== null ? result.example : undefined
}

const layout = instance.getEnum('Layout', {
  'Media & text': 'Media', 'Icon&Text': 'Icon', Slot: 'Slot',
  'Head & Button': 'ActionHeader', 'Head&Subhead': 'SupportingHeader',
})
if (layout === undefined) throw new Error('Unsupported horizontal card layout')
const header = quote(instance.getString('Header'))
const subhead = quote(instance.getString('Subhead'))
const showHeader = instance.getBoolean('Show header')
const showSubhead = instance.getBoolean('Show Subhead')
let example
if (layout === 'Media') {
  const avatar = child('Avatar')
  example = figma.code`AppCardMediaContent(
    header = ${showHeader ? figma.code`"${header}"` : 'null'},
    subhead = ${showSubhead ? figma.code`"${subhead}"` : 'null'},
    orientation = AppCardOrientation.Horizontal,
    ${avatar ? figma.code`avatar = { ${avatar} },` : ''}
)`
} else if (layout === 'Icon') {
  const icon = instance.getBoolean('Show icon') ? swapped('Icon') : undefined
  const control = instance.getBoolean('Show Switch') ? child('Switch') : undefined
  example = figma.code`AppCardIconContent(
    title = ${showHeader ? figma.code`"${header}"` : 'null'},
    supportingText = ${showSubhead ? figma.code`"${subhead}"` : 'null'},
    orientation = AppCardOrientation.Horizontal,
    ${icon ? figma.code`icon = { ${icon} },` : ''}
    ${control ? figma.code`control = { ${control} },` : ''}
)`
} else if (layout === 'Slot') {
  const node = instance.findInstance('Slot-component')
  const slot = node.type === 'INSTANCE' ? slotCode(node) : undefined
  example = figma.code`AppCardSlot {
    ${slot || '// Replace the instructional Figma slot with connected application content.'}
}`
} else {
  const texts = instance.findLayers(node => node.type === 'TEXT')
  const titleNode = texts[0]
  const title = titleNode?.type === 'TEXT' ? quote(titleNode.textContent) : ''
  if (layout === 'ActionHeader') {
    const action = instance.getBoolean('Show Button') ? child('Button') : undefined
    example = figma.code`AppCardHeader(
    title = "${title}",
    ${action ? figma.code`action = { ${action} },` : ''}
)`
  } else {
    const supportingNode = texts[1]
    const supporting = supportingNode?.type === 'TEXT' ? quote(supportingNode.textContent) : ''
    const icon = child('check')
    example = figma.code`AppCardHeader(
    title = "${title}",
    ${showSubhead ? figma.code`supportingText = "${supporting}",
    ${icon ? figma.code`supportingIcon = { ${icon} },` : ''}` : ''}
)`
  }
}
// Show Icon (capital I) is an unbound legacy property in the source set.
export default {
  example,
  imports: ["import com.example.androidai.ui.components.*","import com.example.androidai.ui.components.icons.AppIcon","import com.example.androidai.ui.components.icons.AppIconName","import androidx.compose.ui.Modifier","import androidx.compose.foundation.layout.*","import androidx.compose.material3.MaterialTheme"],
  id: 'android-ai-card-content-horizontal',
  metadata: { nestable: true },
}
