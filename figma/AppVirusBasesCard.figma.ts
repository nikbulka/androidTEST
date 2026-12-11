// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60878-9331
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppVirusBasesCard.kt
// component=AppVirusBasesCard
import figma from 'figma'

const instance = figma.selectedInstance
const state = instance.getEnum('Property 1', {
  ok: 'AppVirusBasesState.Current',
  warning: 'AppVirusBasesState.Stale',
  update: 'AppVirusBasesState.Updating',
})
if (state === undefined) throw new Error('Unsupported virus_base state')

const current = state === 'AppVirusBasesState.Current'
const updating = state === 'AppVirusBasesState.Updating'
const options = { traverseInstances: true }
const title = instance.findText(current ? 'Статистика' : 'Вирусные базы', options)
const supporting = updating ? null : instance.findText(
  current ? 'Обновлено: 17.04.25 12:30' : 'Базы устарели', options,
)
if (title.type !== 'TEXT' || (supporting && supporting.type !== 'TEXT')) {
  throw new Error('Virus database title/supporting text is missing')
}
function kotlin(value: string) {
  return value.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$')
    .replace(/\r/g, '\\r').replace(/\n/g, '\\n')
}
const titleText = kotlin(title.textContent)
const supportingText = supporting?.type === 'TEXT' ? kotlin(supporting.textContent.trimEnd()) : ''
let progress = 0
if (updating) {
  const percentage = instance.findText('20%', options)
  if (percentage.type !== 'TEXT') throw new Error('Virus database progress is missing')
  progress = Number(percentage.textContent.replace('%', '').trim()) / 100
  if (!Number.isFinite(progress) || progress < 0 || progress > 1) throw new Error('Invalid progress percentage')
}

// Resolve the observed child instances dynamically, including any swapped glyph.
const titleIcon = current ? null : instance.findInstance(updating ? 'refresh-two' : 'warning', options)
const supportingIcon = current ? instance.findInstance('check', options) : null
const titleIconCode = titleIcon?.type === 'INSTANCE' ? titleIcon.executeTemplate().example : undefined
const supportingIconCode = supportingIcon?.type === 'INSTANCE' ? supportingIcon.executeTemplate().example : undefined
let action = instance.findConnectedInstance('android-ai-app-icon-button')
if (action.type !== 'INSTANCE') action = instance.findInstance('Icon button')
if (action.type !== 'INSTANCE') throw new Error('Virus database action is missing')
const actionCode = action.executeTemplate().example

export default {
  example: figma.code`AppVirusBasesCard(
    state = ${state},
    title = "${titleText}",
    supportingText = "${supportingText}",
    progress = ${progress}f,
    onRefresh = { /* Used by the default refresh action */ },
    onStop = { /* Used by the default stop action */ },
    titleIcon = ${titleIconCode ? figma.code`{ ${titleIconCode} }` : 'null'},
    supportingIcon = ${supportingIconCode ? figma.code`{ ${supportingIconCode} }` : 'null'},
    action = {
        ${actionCode}
    },
)`,
  imports: [
    'import com.example.androidai.ui.components.*',
    'import com.example.androidai.ui.components.icons.AppIcon',
    'import com.example.androidai.ui.components.icons.AppIconName',
  ],
  id: 'android-ai-virus-bases-card',
  metadata: { nestable: true, props: { state } },
}
