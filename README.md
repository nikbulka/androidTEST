# Android AI · Compose components

Android-проект с компонентами Jetpack Compose и темой из Figma.

## Готово

- `AppDonutChart` / `AppStatisticsChart`: кольцевая диаграмма с данными, итогом, доступным описанием и интерактивной легендой.
- `AppButton` / `AppTextButton` / `AppIconButton`: стили Material 3, пять размеров, слоты иконок и доступные подписи.
- `AppBottomNavigation` / `AppBottomNavigationItem`: вкладки Material 3, выбор, подписи, disabled и системные отступы.
- `AppListItem`: варианты 1/2/3 строки, иконки, описание, дата, разделитель и native click/disabled.
- `AppCard`: Filled, Outlined, Elevated; `AppCardHeader` со слотами и превью Light/Dark/крупного текста.
- `AppChip`: Assistive, Filter и Input, выбранные и отключённые состояния,
  слоты leading/trailing icons, стандартные взаимодействия Material 3.
- Светлая и тёмная темы: по 239 семантических цветов, 9 текстовых стилей.
- Превью компонентов: `AppChipLightPreview` и `AppChipDarkPreview`.
- 64 иконки из SVG-экспорта, типизированные `AppIcon` / `AppIconName` и галерея превью.
- Code Connect для кнопок, Chips, Background карточек, List Item, нижней навигации и тринадцати иконок с меткой **Compose**.

[AppChip.kt](app/src/main/java/com/example/androidai/ui/components/AppChip.kt) ·
[Превью](app/src/main/java/com/example/androidai/ui/components/AppChipPreview.kt) ·
[Тема](app/src/main/java/com/example/androidai/ui/theme/Theme.kt) ·
[Токены](design/README.md)

## Запуск

Открыть корень проекта в Android Studio и выполнить Gradle Sync.
Требуется Android SDK 37.1; Android Studio предложит установить необходимые пакеты.
Минимальная версия приложения — Android 8.0 (API 26).

```sh
./gradlew :app:assembleDebug
```

При запуске из терминала `JAVA_HOME` должен указывать на совместимый JDK.
Android Studio запускает сборку с настроенным Gradle JDK.

## Карточки Material 3

`AppCard` поддерживает Filled, Outlined и Elevated, радиус из `AppTheme.shapes.card`,
пассивный контейнер или `onClick`, disabled и управляемое `selected` с рамкой 2 dp.
Стандартные состояния взаимодействия и высота тени следуют Material 3:
Android-тень не воспроизводит CSS/Figma blur 15 px буквально.

Filled использует surfaceContainerHigh; Outlined и Elevated — surfaceContainerLow.
В тестовом экране большие Filled-карточки имеют локальное переопределение цвета:
его нужно явно передавать через `containerColor`. Внутренние отступы по умолчанию
нулевые, чтобы компоновать заголовки, списки и медиа без двойных отступов.

```kotlin
AppCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
    AppCardHeader(
        title = "Вирусные базы",
        supportingText = "Обновлено: 17.04.25 12:30",
        supportingIcon = {
            AppIcon(AppIconName.Check, contentDescription = null)
        },
    )
}
```

`AppCardHeader` предоставляет слоты supportingIcon и action. Вложенные действия
не делают всю карточку кликабельной. `enabled` управляет только собственным
нажатием карточки; вложенные кнопки имеют своё состояние.

Превью: `AppCardLightPreview`, `AppCardDarkPreview`, `AppCardLargeTextPreview`.
В интерактивном режиме можно проверить выбор карточки и независимые действия.
Большие изображения, истории и графики не входят в базовый контейнер.

Figma Background → AppCard: `figma/AppCardBackground.figma.ts` отображает все три
Style и выбранное состояние вложенного фона. Содержимое карточки задаёт вызывающий
код. Заголовки Head & Button / Head&Subhead требуют публикации новых вариантов
содержимого в Figma перед добавлением собственных связей Code Connect.

Проверить или опубликовать только карточку:

```sh
python3 tools/code_connect.py check --file AppCardBackground.figma.ts
python3 tools/code_connect.py publish --file AppCardBackground.figma.ts
```

## Списки Material 3

`AppListItem` использует актуальные passive/clickable перегрузки Material 3 ListItem.
`OneLine`, `TwoLine`, `ThreeLine` имеют минимальную высоту 56/72/88 dp.
В TwoLine описание сокращается до одной строки; ThreeLine переносит полный текст.
Горизонтальные отступы — 16 dp, промежутки до слотов — 16 dp.
Весь элемент растёт по содержимому. При системном fontScale ≥ 1.5 дата переносится
под описание, чтобы не сужать текст. Светлая и тёмная темы используют общие токены.

```kotlin
AppListItem(
    headline = "Полная проверка",
    supportingText = "Проверка завершена\nОбъектов: 0",
    trailingText = "01.01.2024",
    type = AppListItemType.ThreeLine,
    leadingContent = { AppIcon(AppIconName.DocumentSearch, contentDescription = null) },
    onClick = { /* Открыть запись */ },
)
```

Без `onClick` строка пассивна. `showDivider` добавляет стандартный полноширинный
разделитель; произвольные типы разделителей Figma пока не сопоставлены.
`trailingContent` задаёт пользовательский слот вместо `trailingText`.
`AppListItemLightPreview` / `AppListItemDarkPreview` показывают журнал из четырёх
записей; `AppListItemLargeTextPreview` проверяет увеличенный шрифт на ширине 320 dp.

Связь набора List Item → AppListItem находится в `figma/AppListItem.figma.ts`.
Вложенные DocumentSearch, HardDrive, Language и AccountCircle имеют свои связи.
Все варианты текста сопоставлены; неподключённые аватары, медиа и контролы
шаблон пропускает с явным комментарием — их нужно связать перед использованием.
Для первого экрана используются варианты Leading=Icon, Trailing=None.

## Нижняя навигация Material 3

`AppBottomNavigation` содержит 3–5 `AppBottomNavigationItem`. Выбор и переходы
хранятся у вызывающего кода. `AppBottomNavigationInteractivePreview` показывает
Scaffold с тремя вкладками и `rememberSaveable`.

```kotlin
AppBottomNavigation {
    AppBottomNavigationItem(
        label = "Главная",
        selected = selectedTab == 0,
        onClick = { selectedTab = 0 },
        icon = { AppIcon(AppIconName.Home, contentDescription = null) },
    )
    // Добавить вкладки «Защита» и «Настройки» тем же способом.
}
```

По умолчанию подписи скрыты, но обязательный label остаётся доступен для TalkBack.
Для подписей передать `compact = false` контейнеру и `showLabel = true` вкладкам.
Компактная область нажатия — 48 dp вместо 44 dp в экранном макете. Вариант с
подписями использует минимум 80 dp и растёт при увеличении текста. Индикатор
выбора Material 3 — 56×32 dp; цвета взяты из темы. Вкладки поддерживают native
selected/disabled/focus/hover/press и необязательный badge-слот.

`windowInsets` по умолчанию берётся из NavigationBarDefaults. Insets применяются
внутри цветной Surface, фон продолжается под системную панель. Не добавлять
navigationBarsPadding снаружи повторно. В Scaffold передавать innerPadding
содержимому экрана. Отступ 24 dp отдельно проверяется в
`AppBottomNavigationInsetsPreview`.

Figma Navigation Bar и Vertical nav item связаны с контейнером и вкладкой.
Количество 3/4/5 и showLabel определяют состав и компактный режим динамически.
Home, Security, Settings и Info подключены как вложенные иконки; Badge пока
пропускается с комментарием до собственной связи. В макете скрытые подписи ещё
имеют значение «Label»: при сборке экрана использовать осмысленные названия
«Главная», «Защита», «Настройки», как в интерактивном примере.

## Кнопки Material 3

`AppButton` поддерживает Filled, Text и Outlined; Accent, Secondary, White,
Error и Alert; формы Round и Square и пять размеров XSmall–XLarge.
`AppTextButton` — сокращённая запись текстовой кнопки. Высота растёт при переносе
текста, область нажатия — минимум 48 dp. Состояния взаимодействия обрабатывает
Material 3; enabled и обработчики передаются вызывающим кодом.

```kotlin
AppTextButton(label = "Добавить", onClick = { /* Добавить действие */ })
AppIconButton(
    label = "Обновить вирусные базы",
    onClick = { /* Обновить базы */ },
    style = AppIconButtonStyle.Filled,
    color = AppIconButtonColor.White,
    size = AppButtonSize.Large,
    width = AppIconButtonWidth.Narrow,
    icon = { AppIcon(AppIconName.Refresh, contentDescription = null) },
)
```

`AppIconButton` использует Standard, Filled или Outlined, три ширины и обязательный
непустой label для TalkBack. Иконка получает размер и цвет кнопки. В заголовке
экрана для профиля и уведомлений следует явно передать White: белые иконки в
макете заданы локальным переопределением поверх библиотечного Color=None.

Превью: `AppButtonLightPreview`, `AppButtonDarkPreview`,
`AppButtonLargeTextPreview`, `AppButtonSizesPreview`. Заголовок карточки также
использует AppTextButton. Проверены крупный текст и кнопка обновления 64×96 dp.

Code Connect связывает наборы Button и Icon button, включая вложенные Add,
Refresh, Notifications и AccountCircle. Подпись и видимость слотов берутся из
экземпляра. Необычный Size=Enabled у Button сопоставлен Large; у 25 вариантов
Outlined Icon button перепутанные Size/Width нормализуются в размер и Wide.
Нативные focus/hover/press заменяют статические состояния макета.

## Диаграмма статистики

`AppDonutChart` рисует кольцо на Compose Canvas: диаметр 184 dp, внутренний радиус
66%, узкие промежутки между сегментами. Цвета задаются через AppChartSegment,
обычно из AppTheme.colors.charts или MaterialTheme.colorScheme.
Зависимость от внешней библиотеки графиков не требуется.

```kotlin
AppStatisticsChart(
    title = "СОБЫТИЯ КОМПОНЕНТОВ",
    summary = formattedTotal,
    segments = segments,
    onSegmentClick = { segment -> openCategory(segment.label) },
    modifier = Modifier.fillMaxWidth(),
)
```

`AppChartSegment.value` — конечный неотрицательный относительный вес. Итог summary
передаётся отдельно; компонент не считает количество событий из относительных
весов. В демонстрации только «2 928» взято из текста макета; доли восстановлены
по углам дуг, а не являются реальными данными событий. Зелёный сегмент макета
соответствует primary (#7CB242), который отличается от Charts/Green в экспорте.

Пустой список и все нулевые значения дают нейтральное кольцо; один положительный
сегмент — полное кольцо. Нормализация до суммирования поддерживает большие веса
без переполнения. TalkBack получает название, полный итог и долю каждой категории.
Очень длинный итог визуально ограничен двумя строками, доступное описание полное.

`AppStatisticsChart` добавляет заголовок и легенду на AppChip. Обработчик категории
передаётся снаружи; нажатие не меняет данные самостоятельно. Легенда переносится,
подписи могут занимать несколько строк. Область нажатия 48 dp делает панель выше
статического макета с рядами через 41 dp. AppChip получил необязательные
containerColor, borderColor и labelMaxLines, стандартное оформление сохранено.

Guard, MobileFilter и Url импортированы из исходных SVG Figma как двухцветные
VectorDrawable 18 dp; используйте `tint = Color.Unspecified`. SquareDot использует
семантический Charts/Gray. Превью Light/Dark, fontScale 2 и граничные данные находятся
в `AppDonutChartPreview.kt`; интерактивный режим показывает выбранную категорию.

**Code Connect кольца пока не опубликован.** В исходном макете
[Group 1](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=30-54210)
— группа из четырёх эллипсов и текста, а не компонент библиотеки. Figma вернула
“No published components found in this selection”. Для связи нужно оформить и
опубликовать компонент кольца, затем добавить шаблон на его постоянный node-id.
Маппинг на обычную группу не создаётся.

## Использование AppChip

```kotlin
AndroidAiTheme {
    var selected by rememberSaveable { mutableStateOf(false) }
    AppChip(
        label = "Фильтр звонков",
        type = AppChipType.Filter,
        selected = selected,
        onClick = { selected = !selected },
    )
}
```

Выбор хранится у вызывающего кода. Assistive выполняет действие и не использует
`selected`; Filter автоматически показывает галочку при выборе. Input сохраняет
переданную иконку. Визуальная минимальная высота — 32 dp; Material 3 сохраняет
доступную область нажатия и рост при увеличенном размере текста.

## Figma и Code Connect

[Figma Chips](https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60305-14358)
связан с `AppChip` через `figma/AppChip.figma.ts`. Исходники компонентов хранятся
в этом GitHub-репозитории, публикация Code Connect выполняется отдельно.

```sh
npm --prefix figma ci
python3 tools/code_connect.py parse
python3 tools/code_connect.py check
python3 tools/code_connect.py publish
```

Для установки инструментов нужен Node 22+. Обёртка Python запускает CLI под
закреплённым Node 22 и читает `FIGMA_ACCESS_TOKEN` из локального `.env.local`.
Токен нужен только для запросов к Figma; для сборки приложения он не требуется.

Вложенные иконки Chips (`calendar_month` и `arrow_drop_down`) связаны с
`AppIcon`. Остальные иконки доступны в Compose; отдельные Figma-связи для них
добавляются по мере использования. Галочка выбранного Filter сохранена отдельно
из исходного SVG Figma.

## Иконки

```kotlin
AppIcon(AppIconName.CalendarMonth, contentDescription = null)
AppChip(
    label = "Дата",
    onClick = { /* Выбрать дату */ },
    leadingIcon = { AppIcon(AppIconName.CalendarMonth, contentDescription = null) },
    trailingIcon = { AppIcon(AppIconName.ArrowDropDown, contentDescription = null) },
)
```

Экспорт хранится в `design/ic_test`. Генератор переносит исходные пути SVG в
VectorDrawable без изменения геометрии и создаёт `AppIconName`. Цвет иконки
по умолчанию берётся из `LocalContentColor`; размер — 24 dp, в чипах — 18 dp.
Три двухцветные иконки легенды имеют исходный размер 18 dp и сохраняют свои цвета
при передаче tint = Color.Unspecified.
`Header.svg` является шапкой библиотеки и не входит в набор иконок.

```sh
python3 tools/generate_icons.py
python3 tools/generate_icons.py --check
```

## Проверки

```sh
python3 tools/generate_design_tokens.py --check
python3 tools/generate_icons.py --check
node figma/node_modules/typescript/bin/tsc --project figma/tsconfig.json
./gradlew :app:assembleDebug
```

Локальные токены доступа, `local.properties`, кеши IDE, результаты сборки и
`node_modules` исключены из Git.
