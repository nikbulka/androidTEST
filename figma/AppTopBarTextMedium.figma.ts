// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=58114-20544
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppTopBarContent.kt
// component=AppTopBarText
import figma from 'figma'
const quote = (s: string) => s.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$').replace(/\r/g, '\\r').replace(/\n/g, '\\n')

const instance = figma.selectedInstance
const title = quote(instance.getString('Headline'))
const supporting = quote(instance.getString('Supporting Text'))
const showSupporting = instance.getBoolean('Show-supporting-text')
const centered = instance.getEnum('Alignment', { Centered: true, Left: false })
const size = instance.getEnum('Size', { Medium: 'AppTopBarTextSize.Medium' })
export default {
  example: figma.code`AppTopBarText(
    title = "${title}",
    size = ${size},
    centered = ${centered},
    ${showSupporting ? figma.code`supportingText = "${supporting}",` : ''}
)`,
  imports: ['import com.example.androidai.ui.components.AppTopBarText', 'import com.example.androidai.ui.components.AppTopBarTextSize'],
  id: 'android-ai-top-bar-text-medium',
  metadata: { nestable: true },
}
