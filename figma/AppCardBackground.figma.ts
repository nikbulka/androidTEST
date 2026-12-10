// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60283-33887
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppCard.kt
// component=AppCard
import figma from 'figma'

const instance = figma.selectedInstance
const style = instance.getEnum('Style', {
  Filled: 'AppCardStyle.Filled',
  Outlined: 'AppCardStyle.Outlined',
  Elevated: 'AppCardStyle.Elevated',
})
const stateLayerName = instance.getEnum('Style', {
  Filled: '.Building Blocks/Card states/Filled',
  Outlined: '.Building Blocks/Card states/Outlined',
  Elevated: '.Building Blocks/Card states/Elevated',
})
if (style === undefined || stateLayerName === undefined) {
  throw new Error('Unsupported Background style')
}
const stateLayer = instance.findInstance(stateLayerName)
let selected = false
if (stateLayer.type === 'INSTANCE') {
  const selectedState = stateLayer.getEnum('State', {
    Enabled: false,
    Hovered: false,
    Focused: false,
    Pressed: false,
    Dragged: false,
    Selected: true,
  })
  if (selectedState === undefined) throw new Error('Unsupported card state')
  selected = selectedState
}
// Hover/focus/press/drag are runtime Material 3 interactions, not fixed code states.
// Background has no content property: the caller supplies the card's content lambda.
export default {
  example: figma.code`
AppCard(
    style = ${style},
    onClick = { /* Open card or update selection */ },
    ${selected ? figma.code`selected = true,` : ''}
) {
    // Card content
}
`,
  imports: [
    'import com.example.androidai.ui.components.AppCard',
    'import com.example.androidai.ui.components.AppCardStyle',
  ],
  id: 'android-ai-app-card-background',
  metadata: { nestable: true, props: { style, selected } },
}
