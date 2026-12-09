# Android AI · Compose components

Android-проект с компонентами Jetpack Compose и темой из Figma.

## Готово

- `AppChip`: Assistive, Filter и Input, выбранные и отключённые состояния,
  слоты leading/trailing icons, стандартные взаимодействия Material 3.
- Светлая и тёмная темы: по 239 семантических цветов, 9 текстовых стилей.
- Превью компонентов: `AppChipLightPreview` и `AppChipDarkPreview`.
- 61 иконка из SVG-экспорта, типизированные `AppIcon` / `AppIconName` и галерея превью.
- Code Connect для Chips, CalendarMonth и ArrowDropDown с меткой **Compose**.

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
