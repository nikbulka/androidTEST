// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60446-7770
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/icons/AppIcon.kt
// component=AppIcon
import figma from 'figma'

export default {
  example: figma.code`AppIcon(icon = AppIconName.MobileFilter, contentDescription = null, modifier = Modifier.size(24.dp), tint = Color.Unspecified)`,
  imports: [
    'import com.example.androidai.ui.components.icons.AppIcon',
    'import com.example.androidai.ui.components.icons.AppIconName',
    'import androidx.compose.ui.Modifier',
    'import androidx.compose.foundation.layout.size',
    'import androidx.compose.ui.graphics.Color',
    'import androidx.compose.ui.unit.dp',
  ],
  id: 'android-ai-icon-mobile-filter',
  metadata: { nestable: true },
}
