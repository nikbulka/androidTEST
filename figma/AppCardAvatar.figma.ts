// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=50731-13725
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppCardContent.kt
// component=AppCardAvatar
import figma from 'figma'
const quote = (s: string) => s.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$').replace(/\r/g, '\\r').replace(/\n/g, '\\n')

const instance = figma.selectedInstance
const style = instance.getEnum('Style', { Monogram: 'Monogram', Avatar: 'Avatar', Check: 'Check' })
const letter = quote(instance.getString('Letter'))
export default {
  example: figma.code`AppCardAvatar(style = AppCardAvatarStyle.${style}${style === 'Monogram' ? figma.code`, letter = "${letter}"` : ''})`,
  imports: ['import com.example.androidai.ui.components.AppCardAvatar', 'import com.example.androidai.ui.components.AppCardAvatarStyle'],
  id: 'android-ai-card-avatar',
  metadata: { nestable: true },
}
