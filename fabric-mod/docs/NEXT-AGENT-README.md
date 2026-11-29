# Handoff для следующего агента

## Последняя задача

Мы восстанавливаем native Lunar-style GUI настроек модулей **source-derived**, а
не просто рисуем одинаковое generic-окно. Нужно сохранить существующий runtime,
JSON-конфиги и persistence, но перенести в общий native shell подтверждённые из
декомпиляции порядок, группы, вложенность и conditional visibility.

Текущий запрос пользователя в этой сессии был только: **составить этот README
для следующего агента**. Не продолжай кодовую работу, пока пользователь снова
не попросит об этом.

## Рабочая директория и стек

- Проект: `D:\projects\mod\fabric-mod`
- Fabric Minecraft 1.21.4, Java 21, Gradle Wrapper 8.14, Fabric Loom 1.9.2.
- Сборка должна работать офлайн после первоначальной загрузки зависимостей.
- Не добавлять глобальные зависимости, абсолютные пути или секреты.
- В текущем окружении `git status` из `fabric-mod` сообщает, что это не Git
  repository. Не делать commit/push, пока отдельно не подтверждена рабочая
  директория репозитория.

## Что уже реализовано

### Общий native settings contract

`src/main/java/dev/renderhud/menu/NativeModuleSettings.java`

- `Option.Kind`: `TOGGLE`, `SLIDER`, `CHOICE`, `COLOR`, `ACTION`.
- Дерево страницы: `Item`, `Group`, `Action`.
- `Page.nodes()` по умолчанию строит flat-дерево из `options()`.
- `Page.performAction(...)` поддерживает реальные действия, например
  `copyCoords`.

`src/main/java/dev/renderhud/menu/NativeModuleSettingsLayout.java`

- Общая Lunar-геометрия header/back/search/reset/viewport/scrollbar.
- Flat-страницы автоматически разделяются на `GENERAL` и `COLORS`.
- Structured-страницы поддерживают nested groups, раскрытие групп, фильтрацию,
  conditional rows и action rows.
- Hit-testing различает `EXPAND_GROUP`, `ACTION`, slider/toggle/choice/color и
  цветовые picker regions.

`src/client/java/dev/renderhud/client/LunarModsScreen.java`

- Рисует и обрабатывает structured groups и action rows.
- Сохраняет состояние раскрытых групп для текущего module settings page.
- Действия и обычные изменения идут через `PageAdapter` и существующие stores.

### Page adapters

`src/client/java/dev/renderhud/client/NativeModuleSettingsPages.java`

- Coordinates получил source-derived `GENERAL`, nested `Background`/`Border`,
  `moveChildrenIndividually`, `decimalCoordinates`, `copyCoords`, `COLORS`.
- `RenderHudClient.copyCoordinates()` копирует integer XYZ в Minecraft clipboard,
  пропуская chat/no-player ситуации.
- Armor Status теперь описан через `GENERAL`, `damageOptions`,
  `damageDisplayLbl`, `COLOR`; ряд строк имеет source-derived conditions.
- Direction HUD получил structured `GENERAL`, `background`, `renderOptions`,
  `COLOR` и style-dependent visibility.
- F3, Coordinates, local modules, Time Changer и Zoom используют существующие
  persistence adapters, а не отдельный новый config store.
- Порядок local options приведён ближе к readable source для Clock, Memory, Day
  Counter и Playtime; Time Changer и Zoom также переставлены в source order.
- `PageAdapter` использует reflection по camelCase-полям моделей. Не менять ids
  на kebab-case без отдельного mapping layer.
- Numeric parser принимает 6/8-digit ARGB hex и отклоняет non-finite numbers;
  boolean parser отклоняет значения, отличные от `true`/`false`.

## Источники, на которые нужно опираться

### Coordinates

Readable native source:

```text
D:\projects\mod\decompiled\render-complete\readable\com\moonsworth\lunar\client\
OHICCRROROHOORIOHHOIHIHHIRCOHC\CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC\
OCOCOCCRHCHOHCCHOROCHRHOIIIIRR\CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java
```

Ключевые строки 68–75 подтверждают `GENERAL`, nested `Background`/`Border`,
`copyCoords`, `moveChildrenIndividually`, `decimalCoordinates` и `COLORS`.
Подтверждающее резюме: `docs/MODULE-DEOBFUSCATION.md:348-373`.

### Armor Status

Readable native settings source:

```text
D:\projects\mod\decompiled\render-complete\readable\com\moonsworth\lunar\client\
OHICCRROROHOORIOHHOIHIHHIRCOHC\CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC\
CIOOHHCHIIHOOIIRRIIHHRCOICOIOC\OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java
```

Ключевые строки 93–105 подтверждают:

- `GENERAL`;
- conditional `listMode`/`durabilityPosition`;
- `damageOptions`;
- `damageDisplayLbl`;
- `COLOR` и conditional static damage colors.

`docs/deobfuscation/HUD-MODULE-OFFSETS.md:262-286` содержит отдельные данные о
placement children и не должен смешиваться с GUI hierarchy.

### Direction HUD

Readable native source:

```text
D:\projects\mod\decompiled\render-complete\readable\com\moonsworth\lunar\client\
OHICCRROROHOORIOHHOIHIHHIRCOHC\CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC\
COIRICIRIIORIRCORHOHICHOHHHRHO\CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java
```

Ключевые строки 60–77 подтверждают `GENERAL`, `renderOptions`, `COLOR`,
style-dependent rows и color conditions. Style enum source ids:
`normal`, `legacy`, `simple`, `realCompass`; локальная модель хранит enum names
`NORMAL`, `LEGACY`, `SIMPLE`, `COMPASS`.

### Apollo option declarations

Readable option declarations находятся в:

```text
D:\projects\mod\decompiled\render-complete\readable\com\lunarclient\apollo\mods\impl\
```

Особенно важны `ModClock.java`, `ModMemory.java`, `ModDayCounter.java`,
`ModPlaytime.java`, `ModTimeChanger.java`, `ModZoom.java`, `ModF3Display.java`,
`ModDirectionHud.java`, `ModArmorstatus.java`.

Не путать source option declaration с native GUI hierarchy: declaration order,
native group order и runtime placement могут быть разными и должны иметь отдельные
доказательства.

## Важные проектные решения

1. Не объявлять опцию рабочей только потому, что она появилась в UI. Она должна
   иметь существующее поле модели, update/reset semantics и сохранение.
2. Для page adapters сохранять detached-copy → normalize → save flow.
3. Не ломать старые `RenderHudClient` stores, FPS editor/F9 и Zoom runtime fix.
4. `enabled` остаётся доступным для production smoke и локального flow даже там,
   где оригинальный native page мог держать module toggle на card.
5. Local model содержит несколько адаптационных полей, которых нет в конкретном
   readable source. Например `memoryDisplayMode` и `playtimeDisplayOption`.
   Не удалять их без отдельного решения: сначала сверить runtime/tests и источник.
6. Не называть GUI pixel-perfect: текущие tests подтверждают геометрию и flow,
   но не абсолютное screenshot equality с Lunar.

## Тесты и фактическая проверка

Последний успешный targeted command после последних page/layout изменений:

```powershell
cd D:\projects\mod\fabric-mod
.\gradlew.bat --offline --no-daemon test --tests '*NativeModuleSettingsLayoutTest' --tests '*MenuBridgeTest'
```

Результат: `BUILD SUCCESSFUL`; все 16 тестов в этих двух классах прошли.

Ранее, до последних изменений страниц Armor/Direction/local, проходили:

```powershell
.\gradlew.bat --offline --no-daemon test
.\gradlew.bat --offline --no-daemon check build verifyDistribution
.\gradlew.bat --offline --no-daemon productionArtifactSmoke -PproductionSmokeMode=full -PproductionSmokeTimeout=600
```

Эти результаты считать **stale**, потому что после них менялся
`NativeModuleSettingsPages.java`. Последний известный production smoke до этих
изменений был успешен с `productionTransformPassed=true` и `menuSmokePassed=true`,
но его artifact SHA больше не относится автоматически к текущему JAR.

Повторяющиеся Loom warnings о missing mixin mappings для Yarn main/test tiny
наблюдались и раньше; пока они non-fatal, но их надо оставить видимыми в отчёте.

## Следующий кодовый шаг, когда пользователь попросит продолжить

1. Запустить полный `test`; исправить только ошибки, вызванные текущими page
   changes.
2. Запустить `check build verifyDistribution`.
3. Пересобрать JAR и запустить production smoke:

   ```powershell
   .\gradlew.bat --offline --no-daemon productionArtifactSmoke `
     -PproductionSmokeMode=full -PproductionSmokeTimeout=600
   ```

4. Проверить в smoke/ручном UI:
   - Armor `enabled` виден без ручного раскрытия группы;
   - Direction style changes hide/show rows as source conditions require;
   - color rows do not duplicate ids or create stale hitboxes;
   - local Clock/Memory/Day Counter/Playtime open and persist their toggles;
   - Coordinates action remains clickable after search/scroll/group collapse.
5. После этого обновить этот handoff фактическими командами и результатами.

## Файлы, которые почти наверняка понадобятся

- `src/client/java/dev/renderhud/client/NativeModuleSettingsPages.java`
- `src/main/java/dev/renderhud/menu/NativeModuleSettings.java`
- `src/main/java/dev/renderhud/menu/NativeModuleSettingsLayout.java`
- `src/client/java/dev/renderhud/client/LunarModsScreen.java`
- `src/client/java/dev/renderhud/client/RenderHudClient.java`
- `src/client/java/dev/renderhud/client/MenuSmoke.java`
- `src/test/java/dev/renderhud/menu/NativeModuleSettingsLayoutTest.java`
- `docs/MODULE-DEOBFUSCATION.md`
- `docs/NATIVE-GUI-EVIDENCE.md`
- `docs/VALIDATION.md`
