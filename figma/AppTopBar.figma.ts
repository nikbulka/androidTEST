// url=https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=58114-20565
// source=https://github.com/nikbulka/androidTEST/blob/main/app/src/main/java/com/example/androidai/ui/components/AppTopBar.kt
// component=AppTopBar
import figma from 'figma'
const quote = (s: string) => s.replace(/\\/g, '\\\\').replace(/"/g, '\\"').replace(/\$/g, '\\$').replace(/\r/g, '\\r').replace(/\n/g, '\\n')

const instance = figma.selectedInstance
const configuration = instance.getEnum('Configuration', {
  'Small-centered': 'SmallCentered', Search: 'Search', 'Small-image': 'SmallImage',
  Small: 'Small', Title: 'Title', Medium: 'Medium', Large: 'Large', Logo: 'Logo',
})
const elevated = instance.getEnum('Elevation', { Flat: false, 'On-scroll': true })
if (configuration === undefined || elevated === undefined) throw new Error('Unsupported App bar variant')
function child(name: string) {
  const node = instance.findInstance(name)
  return node.type === 'INSTANCE' ? node.executeTemplate().example : undefined
}
const navigation = child(configuration === 'Search' && !elevated ? 'Icon button' : 'Leading icon')
const title = child('Text content')
const search = child('Search bar container')
const avatar = child('Avatar')
const swappedImage = instance.getInstanceSwap('Image')
const image = swappedImage?.type === 'INSTANCE' ? swappedImage.executeTemplate().example : undefined
const first = instance.getBoolean('Show 1st trailing action') ? child('Trailing action 1') : undefined
const second = instance.getBoolean('Show 2nd trailing action') ? child('Trailing action 2') : undefined
const third = instance.getBoolean('Show 3rd trailing action') ? child('Trailing action 3') : undefined
const product = instance.findText('Security Space')
const productName = product.type === 'TEXT' ? quote(product.textContent) : ''
export default {
  example: figma.code`AppTopBar(
    configuration = AppTopBarConfiguration.${configuration},
    elevated = ${elevated},
    ${navigation ? figma.code`navigationIcon = { ${navigation} },` : ''}
    ${title ? figma.code`title = { ${title} },` : ''}
    ${configuration === 'SmallImage' && image ? figma.code`image = { ${image} },` : ''}
    ${configuration === 'Search' && search ? figma.code`searchField = { ${search} },` : ''}
    ${(configuration === 'Search' || configuration === 'SmallCentered') && avatar ? figma.code`avatar = {
        IconButton(onClick = { /* Open profile */ }, modifier = Modifier.semantics { contentDescription = "Профиль" }) { ${avatar} }
    },` : ''}
    ${configuration === 'Logo' ? figma.code`branding = { AppTopBarBrand(productName = "${productName}") },` : ''}
    ${first || second || third ? figma.code`actions = {
        ${third}
        ${second}
        ${first}
    },` : ''}
)`,
  // Explicit transitive imports: the renderer currently omits deeper template imports.
  imports: [
    'import com.example.androidai.ui.components.icons.AppIcon',
    'import com.example.androidai.ui.components.icons.AppIconName',
    'import com.example.androidai.ui.components.AppSearchBar',
    'import androidx.compose.foundation.text.input.rememberTextFieldState',
    'import com.example.androidai.ui.components.AppTopBar',
    'import com.example.androidai.ui.components.AppTopBarConfiguration',
    'import com.example.androidai.ui.components.AppTopBarBrand',
    'import androidx.compose.material3.IconButton',
    'import androidx.compose.ui.Modifier',
    'import androidx.compose.ui.semantics.semantics',
    'import androidx.compose.ui.semantics.contentDescription',
  ],
  id: 'android-ai-top-bar',
  metadata: { nestable: true },
}
