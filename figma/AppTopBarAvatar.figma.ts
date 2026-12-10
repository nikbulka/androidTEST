// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=58114-20560
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppTopBarContent.kt
// component=AppTopBarAvatar
import figma from 'figma'
const quote = (s: string) => s.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$').replace(/\r/g, '\\r').replace(/\n/g, '\\n')

const instance = figma.selectedInstance
const monogram = instance.getEnum('size', { Image: false, Monogram: true })
const initial = instance.findText('Initial')
const text = initial.type === 'TEXT' ? quote(initial.textContent) : ''
export default {
  example: figma.code`AppTopBarAvatar(${monogram ? figma.code`initials = "${text}"` : ''})`,
  imports: ['import com.example.androidai.ui.components.AppTopBarAvatar'],
  id: 'android-ai-top-bar-avatar',
  metadata: { nestable: true },
}
