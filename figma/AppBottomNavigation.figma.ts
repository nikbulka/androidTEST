// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=58016-37259
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppBottomNavigation.kt
// component=AppBottomNavigation
import figma from 'figma'

const instance = figma.selectedInstance
const count = instance.getEnum('Nav items', { '3': 3, '4': 4, '5': 5 })
if (count === undefined) throw new Error('Unsupported navigation item count')
// Connected instances retain their identity after a layer rename. The traversal
// order follows the navigation's child order, so duplicate layer names are safe.
const connected = instance.findConnectedInstances(
  child => child.codeConnectId() === 'android-ai-bottom-navigation-item',
)
function item(index: number, name: string) {
  const child = connected.length === count ? connected[index] : instance.findInstance(name)
  if (child?.type !== 'INSTANCE') throw new Error('Missing navigation item: ' + name)
  return child
}
const first = item(0, 'Nav item 01')
const second = item(1, 'Nav item 02')
const third = item(2, 'Nav item 03')
const fourth = count >= 4 ? item(3, 'Nav item 04') : null
const fifth = count >= 5 ? item(4, 'Nav item 05') : null
const compact = ![first, second, third, fourth, fifth].some(
  child => child && child.getBoolean('Show Label Text'),
)
const firstCode = first.executeTemplate().example
const secondCode = second.executeTemplate().example
const thirdCode = third.executeTemplate().example
const fourthCode = fourth ? fourth.executeTemplate().example : undefined
const fifthCode = fifth ? fifth.executeTemplate().example : undefined

export default {
  example: figma.code`
AppBottomNavigation(compact = ${compact}) {
    ${firstCode}
    ${secondCode}
    ${thirdCode}
    ${fourthCode}
    ${fifthCode}
}
`,
  // Figma currently omits imports propagated through two nested template levels.
  imports: [
    'import com.example.androidai.ui.components.AppBottomNavigation',
    'import com.example.androidai.ui.components.icons.AppIcon',
    'import com.example.androidai.ui.components.icons.AppIconName',
  ],
  id: 'android-ai-bottom-navigation',
  metadata: { nestable: true },
}
