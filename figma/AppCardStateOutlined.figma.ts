// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=52350-27728
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppCard.kt
// component=AppCard
import figma from 'figma'

const instance = figma.selectedInstance
const selected = instance.getEnum('State', { Enabled: false, Hovered: false, Focused: false, Pressed: false, Dragged: false, Selected: true })
if (selected === undefined) throw new Error('Unsupported card state')
// Hover, focus, press and drag are emitted by native interactions, never frozen in application code.
export default {
  example: figma.code`AppCard(
    style = AppCardStyle.Outlined,
    onClick = { /* Open card or update selection */ },
    selected = ${selected},
) { /* Card content */ }`,
  imports: ['import com.example.androidai.ui.components.AppCard', 'import com.example.androidai.ui.components.AppCardStyle'],
  id: 'android-ai-card-state-outlined',
  metadata: { nestable: true, props: { style: 'AppCardStyle.Outlined', selected } },
}
