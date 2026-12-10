// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60858-5218
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppMainShield.kt
// component=AppMainShield
import figma from 'figma'

const instance = figma.selectedInstance
const state = instance.getEnum('Property 1', {
  ok: 'AppMainShieldState.Ok',
  warning: 'AppMainShieldState.Warning',
  error: 'AppMainShieldState.Error',
})
if (state === undefined) throw new Error('Unsupported main_shield state')

export default {
  example: figma.code`
AppMainShield(
    state = ${state},
    // The adjacent protection status text provides the accessible description.
    contentDescription = null,
)
`,
  imports: [
    'import com.example.androidai.ui.components.AppMainShield',
    'import com.example.androidai.ui.components.AppMainShieldState',
  ],
  id: 'android-ai-main-shield',
  metadata: { nestable: true },
}
