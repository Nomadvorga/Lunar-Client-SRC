# Настройки восстановленных модулей в Lunar GUI

Карточка модуля открывает его действующие настройки внутри `LunarModsScreen`. `RenderHudClient.openModuleSettings` сначала запрашивает `RecoveredModuleSettingsPages.create(id)`, затем использует прежнюю локальную страницу, если восстановленный владелец отсутствует. Поэтому настройки действующего recovered runtime имеют приоритет перед одноимённым старым конфигом.

## Владение параметрами

| Граница | Реализация | Сохранение |
| --- | --- | --- |
| Публичные scalar/enum поля | [RecoveredModuleSettingsPages](../../../src/client/java/dev/renderhud/deobfuscated/settings/RecoveredModuleSettingsPages.java), `PortableSettings.options/change` | `PortableModuleRegistry.save`, включая `bridge.changed()` |
| Модели и визуальные/world codecs | Та же страница, скалярные листья `bridge.save()` и применение через `bridge.load()` | Исходный codec и его проверки |
| Inventory, четыре дочерних модуля | [InventoryModuleSettingsPages](../../../src/client/java/dev/renderhud/inventorypack/settings/InventoryModuleSettingsPages.java), опубликованный source graph | Исходные `Options`/listeners, `InventoryPackRuntime.requestSave()` |
| Pack Organizer | Та же фабрика, зарегистрированный graph | Source settings и общий Inventory/Pack envelope |
| Списки, фильтры, пользовательские записи, дополнительные actions | [LunarWidgetSettingsPage](../../../src/client/java/dev/renderhud/client/LunarWidgetSettingsPage.java) над уже инициализированными редакторами | Их исходные Apply/Save callbacks |

Inventory-клавиша и кнопка `PO` на vanilla resource-pack screen также открывают Lunar-страницы. Сам выбор ресурспаков остаётся в vanilla `PackScreen`. Карта мира и HUD editor сохраняют собственные canvas и управление.

Числа без восстановленного шага редактируются текстовым вводом; произвольный диапазон ползунка для них не придумывается. Начальный текст `long`/`BigDecimal` не проходит через `double`. Enum выбирает точный token; Shift+click перебирает в обратном направлении. Цвет принимает RRGGBB/AARRGGBB, HSV/opacity patch; `Properties` hex-ключи кодируются обратно как hex. Chroma-поля используют действующие source значения. На версии 28 страницы One Seven Visuals скрывают legacy children, сохраняя их конфигурацию.

Ключи `Properties` с точками сохраняют свою исходную идентичность, а в GUI образуют вложенные группы: например, отдельные children и цвета Particle Changer. Режимы Hitbox, Block Outline, Shiny Pots и Particle Changer используют source enum, включая исходный регистр token. Выбор Rainbow в Block Outline включает chroma через ту же политику, что и исходный setter; режимы свободной прокрутки и сдвига строк Scrollable Tooltips сохраняют взаимное исключение. Приватные настройки Clock, CPS, Momentum, Zoom и Hypixel, опубликованные их codecs, доступны как обычные поля страницы.

## Сброс, ошибки и переходы

`PortableModuleRegistry` снимает полный codec и список исходных scalar defaults до чтения пользовательского файла модуля. Per-option reset использует эти defaults; динамические поля без исходного default не показывают сброс. Reset All сохраняет enabled-state модуля. Inventory получает defaults от собственных setting identities и сохраняет raw switches при сбросе.

Неверный ввод показывает ошибку в Lunar-панели. Если source validation выбрасывает исключение, portable page восстанавливает предыдущие значения. Если запись на диск завершилась ошибкой, действующее изменение остаётся в памяти; кнопка Save settings повторяет сохранение. Inventory/Pack использует уже существующую отложенную запись и её диагностику.

Поиск находит вложенные поля и раскрывает цепочку групп к совпадению. Вложенные редакторы хранят ancestor page/query/scroll/expanded groups и возвращают их по Back/Done/Cancel. TextField продолжает вызывать исходный changed listener; Apply/Save выполняются оригинальными widgets. Capture screens получают keyboard/mouse handlers. Видимость и active-state виджетов сохраняются, а служебные row labels коллекций добавляются к actions.

Произвольный текст, который старый Screen рисует непосредственно в `render()`, автоматически не становится опцией. Адаптер переносит widgets, collection labels, notice и confirmation text; для отдельного custom canvas нужен собственный host. Это ограничение адаптера представления, а не доказательство соответствия оригинальному Lunar UI.

## Проверка

`NativeModuleSettingsLayoutTest` проверяет разные hit targets для чисел, списков и keybinds, раскрытие найденных children и сворачивание default-expanded groups. `SettingsColorCodecTest` проверяет packed ARGB, HSV/opacity и отклонение неверного ввода. Клиентский opt-in runner включается только с `-Drenderhud.lunarSettingsEvidence=true`; он пишет отдельные настоящие framebuffer PNG и явно помечает программные UI events как synthetic input.

Запуск из `fabric-mod`, с готовым production JAR и новым каталогом результатов:

```powershell
./tools/lunar-settings-smoke/Invoke-Evidence.ps1 `
  -BaseArguments ./tools/production-smoke/run/deobfuscated-transform-20261206-08/launch.args `
  -Artifact ./build/libs/render-hud-0.2.3.jar `
  -RunDirectory ./tools/lunar-settings-smoke/run/<new-run>
```

Завершённый GUI run 02: **99 страниц / 3867 объявленных параметров**, **22 сценария / 16 647 assertions PASS**, **14 настоящих PNG**, exitCode=0. Все страницы проверены на чтение/структуру/layout; сохранение и изменение — на представительных controls. Точные hashes и receipts — в [статусе проверки](VALIDATION-STATUS-RU.md). Для чистого тестового профиля launcher пропускает первый vanilla accessibility screen через `onboardAccessibility:false`.

Проверки этого GUI и hashes нового JAR записываются отдельно от исторического runtime run 09. Его 254 сцены и 15 coverage blockers не превращаются в результаты нового GUI JAR.
