// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=57314-35850
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppCardContent.kt
// component=AppCardMediaContent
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

const layout = instance.getEnum('Layout', { 'Media & text': 'Media', Slot: 'Slot', 'Icon&Text': 'Icon' })
if (layout === undefined) throw new Error('Unsupported vertical card layout')
const header = quote(instance.getString('Header text'))
const subhead = quote(instance.getString('Subhead text'))
let example
if (layout === 'Media') {
  const avatar = child('Avatar')
  const headerAction = child('Icon button')
  const secondary = instance.getBoolean('Show secondary action') ? child('Secondary action') : undefined
  const primary = child('Primary action')
  example = figma.code`AppCardMediaContent(
    header = "${header}",
    subhead = "${subhead}",
    title = "${quote(instance.getString('Title text'))}",
    subtitle = "${quote(instance.getString('Subtitle text'))}",
    supportingText = "${quote(instance.getString('Supporting text'))}",
    ${avatar ? figma.code`avatar = { ${avatar} },` : ''}
    ${headerAction ? figma.code`headerAction = { ${headerAction} },` : ''}
    ${secondary ? figma.code`secondaryAction = { ${secondary} },` : ''}
    ${primary ? figma.code`primaryAction = { ${primary} },` : ''}
)`
} else if (layout === 'Icon') {
  const icon = instance.getBoolean('Show icon') ? swapped('Icon') : undefined
  const control = instance.getBoolean('Show Switch') ? child('Switch') : undefined
  example = figma.code`AppCardIconContent(
    title = "${header}",
    supportingText = "${subhead}",
    ${icon ? figma.code`icon = { ${icon} },` : ''}
    ${control ? figma.code`control = { ${control} },` : ''}
)`
} else {
  const slot = slotCode(instance.getInstanceSwap('Slot swap'))
  example = figma.code`AppCardSlot {
    ${slot || '// Replace the instructional Figma slot with connected application content.'}
}`
}
// The extra Show Icon/Header/Subhead/Button and Header/Subhead properties in this
// set have no layer bindings. They do not change the Figma variants and are not
// emitted as invented component parameters.
export default {
  example,
  imports: ["import com.example.androidai.ui.components.*","import com.example.androidai.ui.components.icons.AppIcon","import com.example.androidai.ui.components.icons.AppIconName","import androidx.compose.ui.Modifier","import androidx.compose.foundation.layout.*","import androidx.compose.material3.MaterialTheme"],
  id: 'android-ai-card-content-vertical',
  metadata: { nestable: true },
}
