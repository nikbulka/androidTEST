// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60153-5722
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppCard.kt
// component=AppCard
import figma from 'figma'

const instance = figma.selectedInstance
const orientation = instance.getEnum('Orientation', { Vertical: 'Vertical', Horizontal: 'Horizontal' })
// Instance layers may be renamed in consuming files. Resolve their connected
// component identity first, retaining names for older/unpublished instances.
let background = instance.findConnectedInstance('android-ai-app-card-background')
if (background?.type !== 'INSTANCE') background = instance.findInstance('Background')
let content = instance.findConnectedInstance('android-ai-card-content-vertical')
if (content?.type !== 'INSTANCE') content = instance.findConnectedInstance('android-ai-card-content-horizontal')
if (content?.type !== 'INSTANCE') content = instance.findInstance('Content')
if (content?.type !== 'INSTANCE') content = instance.findInstance('Building Blocks/Content')
if (orientation === undefined) throw new Error('Unsupported card orientation')
if (background?.type !== 'INSTANCE') throw new Error('Card background is missing or not connected')
if (content?.type !== 'INSTANCE') throw new Error('Card content is missing or not connected')
const backgroundResult = background.executeTemplate()
const properties = backgroundResult.metadata?.props
if (!properties || typeof properties.style !== 'string' || typeof properties.selected !== 'boolean') throw new Error('Connect the card background before using Cards')
const contentCode = content.executeTemplate().example
export default {
  example: figma.code`AppCard(
    style = ${properties.style},
    selected = ${properties.selected},
    onClick = { /* Open card or update selection */ },
) {
    ${contentCode}
}`,
  imports: ["import com.example.androidai.ui.components.*","import com.example.androidai.ui.components.icons.AppIcon","import com.example.androidai.ui.components.icons.AppIconName","import androidx.compose.ui.Modifier","import androidx.compose.foundation.layout.*","import androidx.compose.material3.MaterialTheme"],
  id: 'android-ai-cards',
  metadata: { nestable: true, props: { orientation } },
}
