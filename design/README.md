# Токены дизайна

Источник цветов — экспорт Semantic Colors из Figma.
Исходные JSON без изменений сохранены в `design/tokens/Light.tokens.json` и
`design/tokens/Dark.tokens.json`: по 239 цветов на режим, включая Schemes,
Charts, State Layers и Add-ons. Значения alpha преобразуются в ARGB вместе с RGB.

Типографика первого экрана и радиус карточки считаны из
[Figma — Android Compact - 1140](https://www.figma.com/design/eI7uu7zKCnNvbbaxYoDJRx/Current-process?node-id=30-54194)
9 декабря 2026 года и сохранены в `tokens/first-screen.tokens.json`.
Зафиксированы только девять использованных текстовых стилей. Остальные роли
Material 3 пока используют стандартные стили библиотеки.

## Обновление

Заменить JSON актуальным экспортом Figma и выполнить из корня проекта:

```sh
python3 tools/generate_design_tokens.py
python3 tools/generate_design_tokens.py --check
```

Первая команда обновляет Kotlin, вторая проверяет, что исходники соответствуют
экспорту. Дополнительные Python-пакеты не нужны. Сгенерированные файлы в
`app/src/main/java/com/example/androidai/ui/theme` не редактировать вручную.

## Использование

```kotlin
AndroidAiTheme {
    // Стандартные роли Material 3:
    val primary = MaterialTheme.colorScheme.primary

    // Дополнительные семантические роли:
    val chartBlue = AppTheme.colors.charts.blue
    val alert = AppTheme.colors.schemes.alert.alert
    val hoverOverlay = AppTheme.colors.stateLayers.primary.opacity08
    val title = AppTheme.typography.titleLargeEmphasized
    val cardShape = AppTheme.shapes.card
}
```

Тема по умолчанию следует системному светлому/тёмному режиму. Для превью можно
передать `darkTheme = false` или `true`. Динамические цвета Android не заменяют
брендовую палитру. Примеры обеих тем находятся в `ThemePreview.kt`.

## Расхождения источников

- В полном Light-экспорте `Schemes/Surface/On Surface Variant` = `#767676`,
  на части текущего экрана Figma возвращает `#5E5E5E`. Базовая палитра сохраняет
  экспорт; при реализации экрана нужно сверить библиотеку и локальные значения.
- Для `body/large` разрешённый текстовый стиль задаёт tracking 0, хотя отдельная
  переменная tracking равна 0.5. Использован разрешённый стиль.

## Компоненты и Code Connect

Создан AppChip (Assistive, Filter и Input). Радиус 8 dp взят из
[Figma Chips](https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60305-14358)
и сохранён как `chipCornerRadius`; генератор создаёт `AppShapes.chip`.

Связь Chips → AppChip опубликована через Code Connect CLI с меткой Compose.
Исходники размещаются в [nikbulka/androidTEST](https://github.com/nikbulka/androidTEST).
Инструкция обновления связи — в корневом README.

Экспорт `design/ic_test` импортирован: 64 иконки доступны через AppIconName.
Все 64 иконки связаны с точными компонентами Android UI Kit через Code Connect:
61 из исходного экспорта и 3 двухцветные иконки легенды. SVG хранятся здесь,
Android-копии VectorDrawable — в app/src/main/res/drawable, перечисление — AppIconName.
Вложенные шаблоны компонентов автоматически используют опубликованные связи иконок.
Оригинальный SVG галочки Filter сохранён в `design/assets/chip_selected_check.svg`;
VectorDrawable сохраняет его геометрию.

Cards (60153:5722), Background (60283:33887) и Slot building blocks
(57314:35846) связаны с AppCard, AppCardMediaContent, AppCardIconContent и
AppCardHeader. Всего проверены 34 опубликованных примера: 2 ориентации, 8 блоков
содержимого, 3 фона, 18 состояний и 3 Generic avatar. Выбранность задаётся явно,
остальные взаимодействия — нативный Material 3 / переданный interactionSource.
Исходные SVG аватаров находятся в assets/cards; tools/import_card_assets.py
сохраняет геометрию в VectorDrawable, а цвета разрешаются из темы Compose.
Заполнитель медиа совпадает с исходным assets/app_bar/placeholder.png.
Instructional slot заменяется содержимым приложения, без фиолетовой заглушки.
Полная таблица покрытия экранов и оговорённые Compose-примитивы — в README.
Локальный белый фон больших Filled-карточек передаётся через containerColor.

Создан AppListItem на актуальном Material 3 ListItem: 1/2/3 строки, описание,
дата, слоты, divider и disabled. Превью журнала проверены в Light/Dark и с крупным
шрифтом. List Item и иконки DocumentSearch, HardDrive, Language, AccountCircle
связаны через Code Connect; неподключённые слоты других вариантов явно отмечены.

Созданы AppBottomNavigation / AppBottomNavigationItem на NavigationBar Material 3.
Проверены выбранные вкладки, Light/Dark, подписи, disabled и системный нижний
отступ. Компактная область нажатия — 48 dp вместо экранных 44 dp.
Navigation Bar, Vertical nav item и Home/Security/Settings/Info связаны через
Code Connect; экранные скрытые подписи «Label» заменяются осмысленными в коде.

Созданы AppButton, AppTextButton и AppIconButton на Material 3: текстовые,
заполненные, контурные, пять размеров и доступные подписи. Проверены обе темы,
крупный текст и размеры кнопки обновления баз. Button / Icon button и иконки
Add / Refresh / Notifications связаны через Code Connect; AccountCircle передаёт
подпись действия «Профиль». Локальный белый цвет иконок шапки нужно передавать
явно, поскольку библиотечное свойство этих экземпляров остаётся Color=None.

Созданы AppDonutChart и AppStatisticsChart: кольцо 184 dp, внутренний радиус 66%,
цвета темы, итог и легенда из AppChip. Доли демонстрации получены из углов дуг;
макет задаёт только общий итог «2 928», без чисел по категориям. Сегмент Green
в макете совпадает с primary, а не с Charts/Green из экспорта.
Иконки guard, mobile_filter и url загружены из Figma без изменения геометрии и
сохраняют двухцветное оформление в VectorDrawable 18 dp.

По решению проекта кольцо пока остаётся только в Compose, без Code Connect.
Group 1 (30:54210) в Current-process — группа эллипсов и текста;
создание отдельного компонента кольца в Figma отложено.

main_shield (60858:5218) связан с AppMainShield. Варианты ok/warning/error
соответствуют enum Ok/Warning/Error. Исходные прозрачные PNG 248×276 хранятся
в assets/main_shield, Android-копии — в drawable-nodpi. Прогрессивное размытие
и знак Dr.Web сохранены в экспорте, без зависимости от версии Android.
Обновление ресурсов: python3 tools/export_main_shield.py (локальный токен).

Тестовый экран собран в ui/home/TestHomeScreen.kt и подключён к MainActivity.
Повторно использованы компоненты Code Connect, оригинальные истории и логотип.
Состояния Ok/Warning/Error переключаются через «Настройки → О приложении».
Добавлены страницы защиты (31:7230) и настроек (649:10971) из Current-process,
с локальными тестовыми переключателями, выбором темы и сохранением состояния.
Switch (54446:25289) связан с AppSwitch: все 20 вариантов Selected/State/Icon.
AppListItem динамически подставляет опубликованный Switch в trailingContent.
Размер трека — 52×32 dp, область нажатия — минимум 48 dp; состояния взаимодействия
обрабатывает Material 3. AppSwitchPreview проверяет обе темы и крупный текст.
Шесть исходных градиентов сохранены в tokens/home-gradients.json; изображения —
в assets/home. Скрипт tools/import_home_assets.py воспроизводит Android-ресурсы.
Кольцо остаётся локальным кодом. Полный UI Kit переносить не нужно.

App bar (58114:20565) связан с AppTopBar: 8 Configuration × Flat/On-scroll.
Слоты сохраняют связи вложенных кнопок, трёх размеров текста, аватара, thumbnail
и поиска. Все 16 опубликованных примеров проверены отдельной компиляцией.
Заполнитель изображения (исходный imageHash 054dfe02e425078fdd66113858fbed2e929f9c10)
хранится в assets/app_bar/placeholder.png и drawable-nodpi/app_bar_placeholder.png.
Логотип повторно использует точный SVG/VectorDrawable главного экрана 96.1271×16.4614.
Menu, ArrowBack и Search передают доступные подписи действий через metadata Code Connect.

[Android UI Kit](https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=55879-3580)
