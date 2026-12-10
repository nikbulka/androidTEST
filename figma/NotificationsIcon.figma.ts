// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60436-3646
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/icons/AppIcon.kt
// component=AppIcon
import figma from 'figma'

export default {
  example: figma.code`AppIcon(icon = AppIconName.Notifications, contentDescription = null)`,
  imports: [
    'import com.example.androidai.ui.components.icons.AppIcon',
    'import com.example.androidai.ui.components.icons.AppIconName',
  ],
  id: 'android-ai-icon-notifications',
  metadata: { nestable: true, props: { actionLabel: 'Уведомления' } },
}
