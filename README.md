# Android AI · Compose components

Android-проект с компонентами Jetpack Compose и темой из Figma.

## Готово

- `TestHomeScreen`: главный тестовый экран из компонентов Code Connect, прокрутка, вкладки, состояния защиты и тестовые действия.
- `AppTopBar`: 8 конфигураций × 2 оформления, поиск, аватар и динамические слоты Code Connect.
- `AppSwitch`: переключатель Material 3, 20 вариантов Code Connect, слоты иконок и доступные строки настроек.
- `SecurityComponentsScreen` / `SettingsScreen`: две страницы из Figma, локальные переключатели и рабочая смена темы.
- `AppMainShield`: оригинальная иллюстрация защиты, состояния Ok/Warning/Error и Code Connect.
- `AppDonutChart` / `AppStatisticsChart`: кольцевая диаграмма с данными, итогом, доступным описанием и интерактивной легендой.
- `AppButton` / `AppTextButton` / `AppIconButton`: стили Material 3, пять размеров, слоты иконок и доступные подписи.
- `AppBottomNavigation` / `AppBottomNavigationItem`: вкладки Material 3, выбор, подписи, disabled и системные отступы.
- `AppListItem`: варианты 1/2/3 строки, иконки, описание, дата, разделитель и native click/disabled.
- `AppCard`, `AppCardMediaContent`, `AppCardIconContent`, `AppCardHeader`: 3 стиля, 18 состояний, слоты и превью обеих тем/крупного текста.
- `AppChip`: Assistive, Filter и Input, выбранные и отключённые состояния,
  слоты leading/trailing icons, стандартные взаимодействия Material 3.
- Светлая и тёмная темы: по 239 семантических цветов, 9 текстовых стилей.
- Превью компонентов: `AppChipLightPreview` и `AppChipDarkPreview`.
- 64 иконки из SVG-экспорта, типизированные `AppIcon` / `AppIconName` и галерея превью.
- Code Connect для кнопок, Chips, Background карточек, List Item, нижней навигации и всех 64 иконок с меткой **Compose**.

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

## Тестовый главный экран

MainActivity открывает `ui/home/TestHomeScreen.kt`, собранный по обновлённому
[макету 30:54194](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=30-54194).
Выдача Code Connect использована для AppMainShield, AppIconButton, AppButton,
AppChip, AppListItem, нижней навигации и иконок. Контейнеры — AppCard, заголовки —
AppCardHeader. Кольцо остаётся локальным Compose-компонентом.

На главной доступны шапка защиты, пять историй, быстрые действия, вирусные базы,
статистика и четыре записи журнала. Нижняя навигация закреплена; основные секции,
истории и быстрые действия имеют независимые прокрутки. Все четыре записи
доступны, включая обрезанную в статическом макете последнюю.

Вкладка «Защита» показывает плитки из [макета 31:7230](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=31-7230),
«Настройки» — группы параметров из [макета 649:10971](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=649-10971).
Шесть переключателей защиты по умолчанию включены. Любой отключённый компонент
переключает щит и градиент главной в Error. Для одного выводится «Отключен компонент:
<название>»; для нескольких — «Отключены компоненты, Подробнее».
«Подробнее» — встроенная в текст ссылка цвета primary, открывающая вкладку защиты.
Для одного компонента переход по подписи также сохранён.
Названия берутся из тех же плиток, что и переключатели; выбор сохраняется при
восстановлении Activity/процесса. После включения всех компонентов возвращается
исходный статус, если нет ошибки вирусных баз или вручную выбранного предупреждения.
Превью подписей — DisabledComponentsPreview.kt.

Четыре переключателя настроек меняют локальные тестовые значения. Строка настроек
целиком является одной доступной областью переключения. Тема переключает оформление всего приложения и системных панелей;
тип подключения, обновления и вид уведомлений имеют демонстрационный выбор.
При fontScale ≥ 1.5 плитки переходят в одну колонку; превью обеих тем и крупного
текста находятся в ExtraScreensPreview.kt.

В «Настройки → О приложении» можно выбрать «Защищено», «Внимание» или «Ошибка».
Меняются щит, текст и градиент главной страницы. Обновление вирусных баз —
демонстрационный цикл: первое нажатие запускает загрузку с процентами на 15 секунд,
затем появляются «Базы устарели», красный щит и градиент ошибки. Повторное
обновление длится ещё 15 секунд и возвращает прежнее состояние защиты с новой
датой обновления. Кнопка остановки возвращает состояние перед текущей загрузкой.
Состояние и срок завершения сохраняются при смене вкладки и восстановлении
Activity/процесса; остановленная загрузка больше не меняет статус.

Секция использует состояния из Figma:
[загрузка 1008:32817](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=1008-32817)
и [устаревшие базы 1008:23941](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=1008-23941).
AppCardHeader поддерживает titleIcon, supportingColor и supportingContent;
индикатор загрузки — нативный Material 3. Превью обеих тем и крупного текста
находятся в VirusBasesPreview.kt. При fontScale ≥ 1.5 кнопка переносится под карточку.

Опубликованный библиотечный [virus_base 60878:9331](https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60878-9331)
связан с AppVirusBasesCard: ok → Current, warning → Stale, update → Updating.
AppVirusBasesCard составлен из AppCard, AppCardHeader, AppIconButton и нативного
Material 3 LinearProgressIndicator; дата, текст, прогресс и обработчики передаются
снаружи. HomeSections использует этот компонент, а 15-секундный демонстрационный
цикл остаётся в TestHomeScreen. Превью всех трёх состояний, обеих тем и крупного
шрифта — AppVirusBasesCardPreview.kt.

Значок активного обновления баз и значок быстрого сканирования вращаются по
часовой стрелке: один оборот за 1,2 секунды, линейно без паузы между оборотами.
Общий rotateWhileUpdating читает угол в graphicsLayer без перекомпозиции карточки.
Вращение работает только в состоянии Updating / на открытой странице сканирования;
при остановке или выходе соответствующая анимация удаляется из композиции.

Шаблон figma/AppVirusBasesCard.figma.ts передаёт тексты и процент из выбранного
варианта, вложенные иконки и кнопку получает через executeTemplate. Необязательный
action заменяет стандартную кнопку целиком: при его использовании обработчик
нужно подключить внутри action; иначе используются onRefresh/onStop.

Истории открывают https://drweb.com во внешнем браузере через LocalUriHandler.
Все пять карточек используют один обработчик; при отсутствии браузера показывается
сообщение. Экран «Уведомления» открывается кнопкой колокольчика в верхней панели:
[макет 1020:36628](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=1020-36628).
В нём три тестовые записи, «Подробнее» объясняет обновление баз, а кнопка
дополнительных действий открывает тестовый диалог.

Плитка «Быстрое сканирование» в быстрых действиях открывает
[макет 1020:36801](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=1020-36801):
статическое тестовое состояние 78%. «Отмена», стрелка и системное действие «Назад»
возвращают к предыдущему экрану с сохранённой прокруткой. Дополнительные страницы
не показывают нижнюю навигацию; выбранная страница сохраняется после пересоздания
Activity/процесса. Back обрабатывает NavigationEvent, с диспетчером Activity.

Страницы HomeDetailScreens.kt составлены из существующих AppTopBar, AppTopBarText,
AppIconButton, AppListItem, AppCard, AppButton и AppIcon. AppListItem позволяет
передать supportingMaxLines, overlineStyle и contentPadding без изменения старых
вызовов и Code Connect шаблонов. Отдельный 40 dp значок макета сохранён в
design/assets/scan/scan_refresh.svg; `python3 tools/import_scan_asset.py`
воспроизводит scan_refresh.xml без изменения путей, толщины и скругления штриха.
Он отображается через перегрузку AppIcon(resourceId = …). Превью обеих тем и
fontScale 2 находятся в HomeDetailScreensPreview.kt.

Остальные действия открывают тестовый диалог. Реального сканирования, покупок
и запросов из приложения нет; содержимое drweb.com загружает браузер.
Уведомления — локальные примеры, разрешение на системные уведомления не запрашивается.
Состояние, дата, вкладка и прокрутки сохраняются через rememberSaveable и
SaveableStateHolder.

Исходные изображения историй и SVG-логотип сохранены в design/assets/home;
`python3 tools/import_home_assets.py` воспроизводит Android-ресурсы с исходными
путями логотипа и без изменения PNG. Шесть градиентов Light/Dark взяты из
Main Page State и зафиксированы в design/tokens/home-gradients.json.
HomeGradient инвертирует исходные Figma-transform в точки Compose Brush.

Системные отступы обрабатываются Scaffold и AppBottomNavigation, Activity включает
edge-to-edge. При fontScale ≥ 1.5 действие заголовка карточки переносится вниз,
истории увеличиваются вместе со шрифтом, текст быстрых действий переносится.
Визуальная высота отличается от жёстких размеров Figma из-за минимальных областей
нажатия, переноса текста и полностью доступного журнала.

Превью находятся в TestHomeScreenPreview.kt: Light, Dark, Warning, Error и
ширина 320 dp с fontScale 2.

## Верхняя панель App bar

[App bar в Figma](https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=58114-20565)
связан с AppTopBar. SmallCentered, Search, SmallImage, Small, Title, Logo, Medium и
Large соответствуют всем восьми Configuration. Flat оставляет фон прозрачным,
On-scroll добавляет surfaceContainerLow и нижнюю границу outlineVariant внутри
панели. Вызывающий экран передаёт elevated по своему состоянию прокрутки; Medium
и Large сохраняют развёрнутую компоновку, автоматического сворачивания нет.

Small использует нативный TopAppBar, SmallCentered — CenterAlignedTopAppBar.
Высота компактной панели — 64 dp без системных отступов; Medium/Large — 112/115 dp
при стандартном шрифте и больше при переносах. Insets применяются внутри фона.
В Scaffold нужно передавать innerPadding содержимому; если верхний inset уже
обработан хостом, передать windowInsets = WindowInsets(0).

AppTopBarText поддерживает заголовок и дополнительный текст; AppTopBarAvatar —
изображение или инициалы; AppTopBarImage — заменяемое изображение 40 dp;
AppTopBarBrand использует оригинальный локальный вектор Dr.Web и текст продукта.
Пассивный аватар нужно помещать в подписанную кнопку 48 dp для действия профиля.

AppSearchBar принимает TextFieldState: rememberTextFieldState() сохраняет запрос
и выделение. onSearch получает запрос от IME Search; результаты и завершение
редактирования принадлежат экрану. Поле поддерживает ведущую кнопку, действия,
аватар и выравнивание. LocalAppSearchBarElevated / Centered передают оформление
от подключённых Figma-блоков, явные параметры имеют приоритет.

Все 16 вариантов панели опубликованы с меткой Compose. Девять шаблонов связывают
панель, три размера текстового блока, аватар, thumbnail, Search bar и два контейнера
поиска. Вложенные кнопки и замены разрешаются через executeTemplate(); видимость
трёх действий берётся из свойств Figma. Все 16 полученных Compose-примеров отдельно
проверены компиляцией с возвращёнными импортами.

Превью AppTopBarLightPreview / DarkPreview показывают все варианты;
LargeTextPreview — ширину 320 dp и fontScale 2. AppTopBarInteractivePreview
демонстрирует редактирование запроса, IME Search, действия и оформление при прокрутке.
Исходный PNG-заполнитель сохранён в design/assets/app_bar, Android-копия — в
drawable-nodpi/app_bar_placeholder.png; painter можно заменить у вызывающего кода.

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

Связаны Cards (60153:5722), Background (60283:33887) и оба набора содержимого
из Slot building blocks (57314:35846). Опубликованы и проверены компиляцией
34 примера: 2 ориентации карточки, 8 вариантов содержимого, 3 фона, 18 состояний
и 3 варианта аватара. Вложенные кнопки, иконки и Switch разрешаются динамически.

AppCardMediaContent собирает вертикальные медиа/текст/действия или горизонтальный
ряд с изображением 80 dp. AppCardIconContent задаёт вертикальную плитку либо
горизонтальный ряд с независимым переключателем. AppCardHeader соответствует
Head & Button / Head&Subhead: заголовок 20 sp/26 sp Medium, supportingIcon по
умолчанию получает primary. AppCardAvatar использует исходные SVG 40 dp;
генератор сохраняет пути, а Compose применяет primaryContainer/onPrimaryContainer
к двум цветовым ролям. Проверить ресурсы: python3 tools/import_card_assets.py --check.

Selected управляется вызывающим кодом; Hovered, Focused и Pressed возникают
при нативном взаимодействии. Dragged можно передать через interactionSource
из обработчика перетаскивания. Тени Android остаются нативными. Превью состояний
находятся в AppCardContentPreview.kt; для переходов включить Interactive mode.
Превью содержимого проверяют обе темы и fontScale 2; действия внутри карточки
не меняют её выбранность.

AppCardSlot принимает произвольный content. Фиолетовый instructional placeholder
в Figma служит указанием заменить слот; он не переносится в пользовательский UI.
Если слот заменён связанным компонентом, шаблон разрешает его через executeTemplate().
Неиспользуемые legacy-свойства Show Icon/Header/Subhead/Button в вертикальном
наборе и Show Icon в горизонтальном наборе не имеют bindings к слоям; шаблоны
это явно отмечают и не выдумывают соответствующие параметры Compose.

## Проверка использования Code Connect в приложении

| Область | Компоненты из опубликованных связей |
|---|---|
| Шапки всех трёх вкладок | AppTopBar, AppTopBarText, AppIconButton |
| Секции, истории, быстрые действия | AppCard, AppCardHeader, AppCardIconContent |
| Плитки защиты | AppCard + AppCardIconContent + AppSwitch |
| Параметры и журнал | AppListItem + AppSwitch / AppIcon |
| Действия и легенда | AppButton / AppTextButton, AppIconButton, AppChip |
| Нижняя навигация | AppBottomNavigation, AppBottomNavigationItem |
| Статус защиты | AppMainShield |
| Графика | 64 связанных AppIcon, исходные изображения историй и логотип |

В ui/home устранены отдельные реализации панелей, поверхностей историй и
содержимого плиток. Оформление историй передаётся параметрами shape/border;
быстрые действия сохраняют ширину по содержимому. Код экранов компонует библиотеку,
хранит состояние и обрабатывает действия; Code Connect предоставляет примеры
использования и не является runtime-зависимостью приложения.

Cards и нижняя навигация находят вложенные компоненты по Code Connect id,
поэтому переименование слоёв в экземплярах не ломает шаблоны. Регрессионная
проверка охватывает реальные экземпляры трёх экранов: все 47 возвращённых
примеров непустые и отдельно компилируются с импортами из карты связей.

Стандартные Scaffold, LazyColumn/Row, Text, Image, отступы и состояния остаются
Compose-примитивами. Служебные AlertDialog, RadioButton и Snackbar тестового
режима используют Material 3: для этих дополнительных диалогов в переданных
макетах нет отдельных спецификаций/связей. Кольцо по прежнему решению остаётся
AppDonutChart / AppStatisticsChart без Code Connect.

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

## Щит главного экрана

`AppMainShield` связан с опубликованным
[main_shield](https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60858-5218).
Figma Property 1 = ok / warning / error соответствует AppMainShieldState.Ok /
Warning / Error. Компонент показывает графику; статус, текст и правила переходов
между состояниями принадлежат вызывающему экрану.

```kotlin
AppMainShield(
    state = AppMainShieldState.Warning,
    contentDescription = null, // Рядом есть доступный текст статуса защиты.
)
```

Исходный размер — 248×276 dp. Modifier.width(124.dp) даёт 124×138 dp без обрезки.
Если щит сам передаёт состояние без соседнего текста, передать локализованный
contentDescription. Изображение не является кнопкой.

Три прозрачных PNG экспортированы из вариантов Figma целиком, с исходным
прогрессивным размытием, коррекцией цвета и знаком Dr.Web. Это позволяет сохранить
оформление на API 26+, включая устройства без аппаратного RenderEffect.
PNG 248×276 находятся в design/assets/main_shield и drawable-nodpi; Android
масштабирует их в заданную dp-область. Для больших размеров потребуется экспорт
с большей плотностью; увеличение имеющегося PNG не добавит детализации.

Обновить оригиналы и Android-копии: `python3 tools/export_main_shield.py`.
Скрипт использует локальный FIGMA_ACCESS_TOKEN и проверяет размеры до записи.
Figma MCP export добавлял фон холста; сохранён нативный API-экспорт с прозрачностью.

Превью: AppMainShieldLightPreview / DarkPreview показывают все варианты;
InteractivePreview переключает enum через rememberSaveable;
ScaledPreview проверяет уменьшение и описание для TalkBack.
Шаблон Code Connect находится в figma/AppMainShield.figma.ts. Все три варианта
проверены через опубликованную карту связей. В обновлённом тестовом макете 30:54194
используется экземпляр main_shield, а в Compose-экране — AppMainShield.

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

**Кольцо по решению проекта остаётся только в Compose, без Code Connect.**
[Group 1](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=30-54210)
в макете — группа эллипсов и текста. Создание компонента кольца в Figma отложено.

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

Все 64 экспортированные иконки связаны с AppIcon: 61 из исходного набора и
3 двухцветные иконки легенды. Каждый `figma/*Icon.figma.ts` указывает на точный
компонент Android UI Kit и AppIconName. Вложенные слоты разрешаются динамически
через executeTemplate(), поэтому новые связи работают в чипах, кнопках и списках.
Галочка выбранного Filter сохранена отдельно из исходного SVG Figma.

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
