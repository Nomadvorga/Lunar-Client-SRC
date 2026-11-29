# Проверки 0.2.3 — native FPS, Coordinates, production и deobfuscation tools

Среда: Windows x86-64, Temurin JDK 21.0.11+10, Gradle Wrapper 8.14, Loom 1.9.2,
Minecraft 1.21.4, Fabric API 0.119.3+1.21.4. Основной build Loader — 0.16.10;
отдельный production smoke использует **0.19.5**, как в присланном Prism-логе.

## Исправления

В 0.2.1 FPS OPTIONS открывал web-overlay `lockerSettings`, хотя настройки Lunar
находятся внутри native-окна модов. В 0.2.3 внутренняя Java-страница получила
source-derived структуру: GENERAL/COLORS, вложенные Background/Border,
условную видимость Brackets, исходную геометрию дуг/обводок, уменьшенные
скругления и palette picker с 12 preset slots. FPS-логика, 18 полей, defaults и
формат JSON не менялись. Zoom и фиктивные browser cards не добавлялись.

Coordinates имеет отдельный source-derived локальный HUD runtime, persistence,
 browser card и native Minecraft settings page. Clock, Memory, Day Counter, Armor Status, Playtime,
 F3 Display и Direction HUD имеют
такой же native-only card/settings flow через shared local state stores. Проверены
`NativeCoordinatesSettings`: 11 полей, typed metadata, query/copy/update/reset,
numeric bounds, static ARGB/HSV/opacity patches и round-trip существующего конфига.
Это **не web settings route и не полный web editor**; `moveChildrenIndividually` в
native page оставляет индивидуальные HUD movers отдельным control flow.

Машинный inventory восстановлен в `docs/generated/module-options.csv` и `.json`:
92 модуля / 1 270 options, точное покрытие `Mods.ALL_MODS`, у всех `notifyClient`.
29 отсутствующих default expressions явно отмечены без восстановления догадками.
Генерация дважды дала идентичные результаты; parser использует Java AST без
исполнения исходных классов. В Gradle `check` включены его offline fixtures и
offline self-tests production-launcher. Декомпиляция для `check` не требуется.

### Сохранённое исправление production-mixin из 0.2.1

В 0.2.0 класс Minecraft был remapped, но строковый selector `setScreen` в
`@ModifyVariable` не имел refmap. Dev `runClient` проходил, а обычный Fabric
падал до главного меню. Предыдущая проверка наличия класса в JAR это не ловила.
Ошибка воспроизведена отдельным production-launcher на 0.19.5 и 0.16.10.

Исправление: Loom legacy Mixin AP, явная привязка client source set к
`renderhud.refmap.json`, ссылка в mixin config и полный descriptor метода.
В production-refmap подтверждено:

```text
setScreen(Lnet/minecraft/client/gui/screen/Screen;)V
→ Lnet/minecraft/class_310;method_1507(Lnet/minecraft/class_437;)V
```

## Реально выполненные проверки

```powershell
.\gradlew.bat --offline --no-daemon check build verifyDistribution --rerun-tasks
.\gradlew.bat --offline --no-daemon productionArtifactSmoke -PproductionSmokeMode=full -PproductionSmokeTimeout=600
.\gradlew.bat --offline --no-daemon check verifyDistribution saveProductionEvidence --rerun-tasks
```

- JUnit: **646 tests**, 0 failed, 1 optional Windows symlink case skipped. В том числе generated-refmap
  regression, HUD/layout, JSON/persistence, bridge/JNI wire types, native GUI
  hitboxes/search, cache extraction/integrity и pixel-alpha conversion.
  Добавлены проверки native-adapter, иерархии/visibility/clip/scroll и
  source-derived shape mesh geometry; **60** новых Coordinates adapter cases.
  Этап общих anchors добавил **45** cases; текущий scale/grid этап — ещё **96**:
  55 policy, 24 новых real-canvas, 10 painter grid и 7 offset-delta regressions.
- `moduleInventoryChecks`: **70** offline fixture contracts — passed (nested
  expressions, comments/escapes, source lines, sorting, registry coverage,
  malformed/unsupported/missing/duplicate input).
- `productionSmokeChecks`: offline helper self-tests — passed, включая defaults
  120/300, explicit timeout 600 и отказ от нуля/отрицательных/дробных/overflow values.
- `webBackendChecks`: pixel/stride/snapshot contract и GLFW/VK — passed.
- Production JAR: entrypoint, mixin **и refmap**, версия/environment, шрифты,
  панорама, **954** embedded runtime files, byte-exact original JS/CSS — passed.
- Настоящий `KnotClient`: `development=false`, namespace `intermediary`,
  Loader **0.19.5**, установленный artifact SHA-256 совпал с проверяемым JAR.
- Реальное применение TitleScreenMixin — passed; найдена внедрённая функция.
- Full Minecraft smoke: **passed**, exit code **0**, без таймаута; четыре
  обязательных снимка и дополнительный снимок палитры из собственного GL
  framebuffer, не внешний браузер.
  Gradle передал `timeoutSeconds: 600`, что записано в launch/result.json.

Full smoke проверил: видимое оригинальное меню; native-клики Singleplayer и
Multiplayer; настоящий OptionsScreen; исходный GUI с установленными языками;
native-список модов с оригинальными шрифтами/PNG; FPS/Coordinates/Clock/Memory/
Day Counter/Armor Status/Playtime/F3 Display/Direction HUD/Time Changer local cards; FPS toggle с записью/чтением
конфига; Clock, Armor Status и Playtime native settings toggle с записью/чтением
per-module конфига; открытие native FPS settings
в том же экземпляре окна; GENERAL/COLORS,
группы Background/Border и условный Brackets; переключатели с readback;
slider click/drag и reset; ввод числа/ARGB, отказ при неверном числе; HSV/opacity,
12 presets, scroll/collapse, поиск и back/reopen.
FPS-сценарий использует реальные mouse/key handlers, а не web bridge updates.
Ниже старая историческая строка artifact до добавления F3/Direction; актуальный
размер и hash указаны сразу после неё и в последнем runtime evidence.

Устанавливаемый файл: `build/libs/render-hud-0.2.3.jar`, **57 984 046 bytes**.
SHA-256: `cdebf6e372a0631164b722859562e8492fdde1381d1527df27c98612dcec660f`.
Сохранённое production evidence: `docs/evidence/production-0.2.3/`.
Новый вид: `menu/04-fps-settings.png`; раскрытая палитра: `menu/05-native-color-picker.png`.
<!-- The historical artifact line above predates the F3/Direction card addition. -->
Актуальный Time Changer smoke artifact: **58 006 524 bytes**, SHA-256
`cdebf6e372a0631164b722859562e8492fdde1381d1527df27c98612dcec660f`.
JUnit-отчёт: `build/reports/tests/test/index.html`.

## Deobfuscation tools: проверка 2026-10-18

Общий статус и команды воспроизведения: `docs/deobfuscation/README.md`.
Смысловой разбор registry/lifecycle/event/config/input путей:
`docs/deobfuscation/CORE-SYSTEMS.md`. Это не завершение разбора всех модулей.

### Свежий полный проход original Lunar

После требования сначала закрыть полный decompilation/audit слой выполнен fresh
offline-проход на предоставленном `../lunar-original.jar` с pinned Temurin JDK
21.0.11+10. Linux/Docker в этот acceptance gate не входит.

- `decompiled/render-complete/verification.json`: **5 226** raw и **5 226**
  readable top-level Java sources; **7 695** class entries с учётом inner
  classes; **58** CFR passes; 0 failed passes; 10 bytecode-fallback files;
  **957** extracted resources; build metadata `2.22.6-2622`.
- Fresh `BytecodeIndex`: **17 432 / 17 432** class entries parsed, 0 failed,
  227 207 methods, 3 846 454 instructions, 1 139 661 references и 47 198
  bootstrap rows. Input SHA-256 оригинального JAR:
  `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Fresh `NativeModuleTrace`: **5 226 / 5 226** sources scanned, 5 178 без
  diagnostics, 48 с recovery diagnostics, 0 parse/read failures; 92 module
  rows, 89 unique candidates, 3 unmatched IDs (`neu`, `sba`, `uhc-overlay`).
- Fresh link/event audit: 89 registry-linked module candidates, 53 reviewed
  aliases, 1 053 core-system links, 14 723 dynamic sites, 9 619 implementation
  handles, 33 concrete event owners, 19 resource owners и 1 228 registration
  rows. Unresolved branches retained; они не превращены в fake runtime.
- Полные regenerable outputs: `build/deobfuscation/bytecode/`,
  `docs/generated/native-module-traces.*`, `docs/generated/class-annotations/`,
  `docs/generated/lambda-links/`, `docs/generated/event-resource-links/`,
  `docs/generated/hud-offsets/` и `docs/generated/event-registration-flow/`.

### Реальные inputs, не synthetic fixture

- BytecodeIndex обработал весь supplied JAR: **17 432 / 17 432** class-файла,
  failed **0**, без prefix filters; **1 139 661** actual Code references.
  Summary: `docs/generated/deobfuscation-bytecode-summary.json`.
- NativeModuleTrace attempted все **5 226** readable sources. **48** файлов с
  **258** syntax errors retained, **0** fatal read/parse/visitor failures.
  **89** unique candidates, unmatched `neu`, `sba`, `uhc-overlay`. Не смешивать
  clean parse `5 178` с числом всех attempted источников.
- Actual LinkEvidence command выполнен **дважды** после review инструмента:

```sh
java -Xmx1200m tools/deobfuscation/LinkEvidence.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --symbols docs/deobfuscation/core-system-symbols.csv --output docs/generated/deobfuscation-links
```

Оба запуска: **92** rows, **89** exact registry-linked modules, **53** aliases
с одной exact declaration, **1 053** core-system rows; scanned **1 139 661**.
SHA-256 всех пяти outputs совпали между запусками (проверено `Get-FileHash
-Algorithm SHA256`, не только сравнением counts):

| Output относительно `docs/generated/deobfuscation-links/` | SHA-256 |
| --- | --- |
| `module-constructions.csv` | `09626e1cbd79291f661440d0690acf3ba157a264f5b9a1cb1c1df1c5b0b42f73` |
| `module-coverage.csv` | `a66f43f3d72cb63d367154dc8b991f2ed6e7b3acbb50cb866e305e286ef6608e` |
| `core-system-links.csv` | `45ccbaf6e00994844f3ab3be7593c26a0427f07ec260c4dde3c04cdc6813ce14` |
| `verified-symbols.csv` | `020d3270e15f5dfae87c0b33b1c78ac160b138fb31bd099171cacb69079f5274` |
| `README.md` | `f29a6cf0c886586dcc70e43550cf4aea4e208d231004c5f07f73ce57c7c98921` |

Проверенный после генерации original JAR SHA-256 остался
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Hashes шести join inputs сохранены в generated README.

### Offline regression и новая сборка

```powershell
java tools/deobfuscation/LinkEvidence.java --self-test
.\gradlew.bat --offline --no-daemon check build verifyDistribution --rerun-tasks
```

- `BUILD SUCCESSFUL in 56s`, **18 tasks executed**, без `clean`, чтобы сохранить
  большой regenerable bytecode index. `--rerun-tasks` исключает ложное заявление
  о новом запуске JUnit по одному `UP-TO-DATE`.
- JUnit снова **417 tests**, **0 failures**, **0 ignored** — actual HTML summary
  `build/reports/tests/test/index.html`.
- `bytecodeIndexChecks`: passed; 7 fixture classes, 3 472 instructions, 59
  references, 8 switch-alignment cases, 17 invalid cases, independent javap oracle.
- `nativeModuleTraceChecks`: **46 assertions passed**.
- `deobfuscationLinkChecks`: passed; multiline/malformed CSV, exact registry
  owner/name/descriptor, wrong member descriptors, duplicate module IDs,
  unmatched/false runtime-proof flags, all input hashes preserved, determinism.
- Existing **70** inventory contracts, production helper tests и software
  texture/GLFW/VK checks — passed. `verifyDistribution` — passed, 954 runtime files.
- Rebuilt installing JAR: **57 711 562 bytes**, SHA-256 снова
  `dd77c34af3a430fc222b4ca61d54a591033e90fd6d22a9ad9ab17e605d4221ed`.
  Runtime/client sources в том проходе не менялись. Full production smoke тогда
  **не перезапускался**: использовался ранее проверенный byte-identical artifact.
  Это исторический результат; текущие hash и новый smoke указаны в начале и ниже.

Эти проверки доказывают свойства инструментов/порта, не исполнение всех original
renderers или правильность всех aliases. В самом BytecodeIndex annotations
остаются opaque; отдельный decoder проверен следующим этапом ниже. Dynamic
dispatch/activation и полный review всех modules не закрыты.

## Class annotations, lambda handles и event resources — 2026-10-18

Три standalone JDK-21 tools добавлены в offline Gradle `check`, без новых
зависимостей и без original JAR/source requirement для fixtures:

```powershell
.\gradlew.bat --offline --no-daemon classAnnotationChecks lambdaLinkChecks eventResourceLinkChecks deobfuscationLinkChecks
```

**BUILD SUCCESSFUL in 24s**, 4 tasks executed:

- ClassAnnotationIndex — **552 checks**, включая 478 expected malformed/guard
  rejections и независимый javap oracle. **2 optional symlink checks unavailable**
  из-за Windows permissions; hard-link и junction checks выполнены.
- LambdaLinks — **606 assertions**, 39 synthetic sites. Optional symlink fixture
  unavailable; hard-link и traversal guards проверены. Это не JUnit skipped tests.
- EventResourceLinks — **41 checks**: видимость и abstract bases, cross-index
  hashes, отсутствующая/циклическая/неоднозначная hierarchy, constructors не
  наследуются, exact descriptors, callback context, deterministic output и
  hard-link/input-preservation guard.
- LinkEvidence — existing fixtures passed; schema-check теперь включает оба
  reviewed catalogs: 53 core и 25 новых event aliases.

Actual extraction из того же original JAR/index:

- Все **17 432** class-файла annotations-decoder обработал без ошибок;
  **2 717** annotations / **3 832** symbolic/kind-only value rows.
- Все **14 723** dynamic sites сохранены; **9 619** implementation handles,
  **9 236** exact target declarations, **383** absent/external/unindexed owners
  остаются unresolved. **36** altMetafactory sites имеют prefix-only validation.
- **33 concrete events** связаны explicit visible `@TriggeredBy` с **19**
  resource owners. Ещё **7 abstract bases** сохранены отдельно, не как broken
  concrete events. 17 432 class fingerprints двух indexes совпали.
- **76** resource member slots: 35 exact и 41 superclass declarations; **68**
  static handles внутри selected constructors/lifecycle methods. Доказательства
  event-argument binding или исполнения нет.
- **25** дополнительных semantic aliases совпали с одной physical declaration
  каждый; **99** named-member operands в отдельном event catalog join.
- Полная повторная генерация ClassAnnotationIndex, LambdaLinks, EventResourceLinks
  и event alias join дала одинаковые SHA-256 **всех 20 outputs**, включая reports
  и hash manifest. Original JAR hash остался
  `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Команды и portable evidence: `docs/deobfuscation/README.md`,
`docs/deobfuscation/EVENT-RESOURCES.md`, `tools/deobfuscation/README.md`.
Generated reports сохраняют input/output hashes и реальные unresolved boundaries.
Method/field/type-use/parameter annotations/defaults и полный runtime data-flow
не считаются восстановленными. Реальные аккаунты, профили и server payloads не читались.

После интеграции нового слоя выполнен полный fresh rerun:

```powershell
.\gradlew.bat --offline --no-daemon check build verifyDistribution --rerun-tasks
```

**BUILD SUCCESSFUL in 54s**, **21 tasks executed**. HTML JUnit summary снова
**417 tests / 0 failures / 0 ignored**; все шесть deobfuscation fixture tasks,
inventory, production helper и web backend checks passed. Distribution снова
прошёл проверку refmap/entrypoint/runtime и 954 embedded files.
Installing JAR остался byte-identical: 57 711 562 bytes, SHA-256
`dd77c34af3a430fc222b4ca61d54a591033e90fd6d22a9ad9ab17e605d4221ed`.
На том research-only шаге новый graphical production smoke не выполнялся;
  тогдашнее evidence относилось к указанному старому hash. Следующие HUD шаги ниже
  меняют runtime/JAR и проверены новыми запусками; текущий hash указан выше.

## HUD placement и registration argument flow: предыдущий проверенный шаг

Исторический этап: **462 tests**, artifact `fa4fd60db21cc3b3cb65596b9b8542a836ea16050381a70ebf9f62f805acc028`.
Текущий scale/grid этап и его новый JAR приведены следующим разделом.

- Все **10** common anchors перенесены в `HudAnchor`/`HudPlacement`, включая
  отдельные bottom-center формулы ±30. Проверены исходные double/float boundaries
  и Code PCs через read-only `javap`; отрицательные/offscreen offsets не clamp-ятся.
- Исправлен реальный `MinecraftHudCanvas`: scale перед translate для pre-scale
  координат. FPS и Coordinates используют общий calculator. F9 border/hitbox/grab
  работают в screen space; drag сохраняет обратные offsets, не screen origin.
  Defaults и 18/11-field JSON schemas не менялись. Grid-rounding доступен только
  с explicit factor; original global grid/scale policy не объявлена перенесённой.
- `hudOffsetIndexChecks`: **63** synthetic assertions passed. Actual extraction
  дважды: все **11 outputs** byte-identical; **5 226** исходных hashes неизменны.
  **92** строки: 28 candidates с placement facts, 61 без них в scope, 3 unmatched;
  **78** occurrences, **1 612** numeric facts — не все восстановленные offsets.
- `eventRegistrationFlowChecks`: **341** assertions passed, `javap` oracle.
  Исправлена operation histogram при malformed-class coverage; новый regression
  сначала упал, затем прошёл. Оригинальные данные (0 failed classes) не изменились.
  Actual extraction дважды: все **9 outputs** byte-identical, пять inputs unchanged.
- Original-Code pass: **1 114** recognized API sites + **114** unresolved hierarchy
  candidates = **1 228** retained rows; **1 037** joint static bindings.
  Остальные **77 recognized** = 39 unknown arguments + 38 unresolved-method sites.
  Ещё один hierarchy candidate в exception method объясняет `UNRESOLVED_METHOD=39`
  и `UNRESOLVED_API_HIERARCHY=113`. **4 859** exception-handler методов целиком
  unanalysed. Static bindings не доказывают registration/execution/activation.
- Source-reviewed HUD follow-through: **7** bindings, **6** exact implementation
  declarations, **5** event Class literals; FPS/Coordinates folders сами имеют
  **0** direct registration rows. Два общих callbacks имеют explicit priority 1000.
  Подробнее: `deobfuscation/HUD-EVENT-FLOWS.md`, `HUD-PLACEMENT.md`.
- Full offline `check build verifyDistribution --rerun-tasks`: **BUILD SUCCESSFUL
  in 1m 8s**, **23 tasks executed**, **462 tests / 0 failures / 0 ignored**.
  Все **8** deobfuscation fixture tasks и existing inventory/production/web checks
  прошли; distribution refmap/runtime/954 files passed. `clean` не запускался.
- **Свежий** `productionArtifactSmoke -PproductionSmokeMode=full
  -PproductionSmokeTimeout=600`: **BUILD SUCCESSFUL in 1m 37s**, Loader **0.19.5**,
  `passed:true`, `timedOut:false`, `exitCode:0`, transform/menu passed. Artifact hash
  совпадал с artifact этого исторического этапа. Это menu/production regression, не новый in-world
  pixel-diff HUD и не воспроизведение original editor.

Оба новых fixture tasks включены в Gradle `check`/`make test`, bounded heaps
1200m/1500m; оригинальные inputs для обычного test/build не нужны. Не выполнялись
Linux/Docker run и недоступные optional symlink fixtures; hard-link guards прошли.

## HUD scale/grid, module offsets и original editor: текущий проверенный шаг

- [HUD-SCALE.md](deobfuscation/HUD-SCALE.md): original raw AUTO/resolved OFF,
  startup base4 при factor >4, MODS/context/version gates, integer DPI ratio,
  float/int truncation, absent-resolution/nonfinite outcomes, compensation hook
  и три settings callback bindings. Source/Code сверка: 22 method/descriptor rows,
  151 PC references и 3 bootstrap bindings. Original scaled-resolution constructor,
  cache freshness и callback delivery не объявлены восстановленным runtime.
- `HudScalePolicy` реализует эти ветки по явному snapshot. Новый regression
  сначала упал на трёх больших integer factors; `minecraftUnits` исправлен на
  original `int -> float -> int` grid path. После исправления все 55 policy cases passed.
- Real `MinecraftHudCanvas` получает actual Window GUI factor и применяет
  **explicit ALL-style** pre-scale grid к FPS/Coordinates. 30 adapter cases
  проверяют factor validation, double-product rounding, MatrixStack/bounds и
  отсутствие изменений настроек. Pure/offscreen canvases по умолчанию не округляют.
- F9 применяет screen delta к grab-time raw offsets, не инвертирует rounded
  origin; x/y сохраняются как unrounded numeric values. Подключены source-style
  asymmetric edge correction, strict center/inclusive peer snap, release-time
  anchor/reanchor и quick-right reset. Core interaction regressions passed.
  Full original group/keyboard/undo/resize runtime and framebuffer equivalence
  remain unproven. Схемы 18/11 полей, defaults и формат JSON сохранены.
- Module settings pages now share the recovered Lunar-native shell instead of
  separate vanilla `Screen` layouts. The installed production smoke opens and
  toggles Clock, Armor Status, Playtime, F3 Display, Direction HUD, Time
  Changer and Zoom through the same `LunarModsScreen` instance; existing stores
  remain the persistence boundary.
- [HUD-EDITOR.md](deobfuscation/HUD-EDITOR.md): source/Code input/drag/snap/reanchor/
  profile-save route, strict center `<5`, inclusive peer `[-2,2]`, asymmetric
  edge correction и mixed units. `HudEditorModel` теперь покрывает этот focused
  FPS route unit-тестами; original-client activation and full editor runtime
  remain outside the verified gate.
- [HUD-MODULE-OFFSETS.md](deobfuscation/HUD-MODULE-OFFSETS.md): F3 factory defaults,
  Direction placement/four style dimensions, Armor child defaults/computed layout
  и post-load distinctions. 41 descriptor keys/20 owners и 194 PC endpoints
  проверены; source-only branches не повышены до Code proof. Три модуля не
  зарегистрированы и не выдаются за реализованные.

Последняя runtime-проверка после добавления F3 Display/Direction HUD flows
и исправления scroll hitbox Playtime:

```powershell
.\gradlew.bat --offline --no-daemon test --tests '*ModBrowserLayoutTest' --tests '*LocalModuleRegistryTest'
.\gradlew.bat --offline --no-daemon productionArtifactSmoke -PproductionSmokeMode=full -PproductionSmokeTimeout=600
```

- Focused browser/registry suite: **BUILD SUCCESSFUL**, все выбранные тесты passed.
- Fresh full production smoke: **BUILD SUCCESSFUL**, Loader **0.19.5**,
  `passed:true`, `timeoutSeconds:600`, `timedOut:false`, `exitCode:0`,
  `productionTransformPassed:true`, `menuSmokePassed:true`. Installed artifact
  SHA-256 совпал с JAR выше. `menu-smoke/result.json` содержит успешные flows
  Clock, Armor Status, Playtime, F3 Display, Direction HUD и Time Changer; это не in-world HUD/framebuffer/original editor
  comparison.
- Текущий artifact: **58 006 524 bytes**, SHA-256
  `cdebf6e372a0631164b722859562e8492fdde1381d1527df27c98612dcec660f`.
- Последний полный `check build verifyDistribution --rerun-tasks`: **BUILD
  SUCCESSFUL in 1m 44s**, **23 tasks executed**, **646 tests / 0 failures / 1
  optional Windows symlink skip**;
  `verifyDistribution` подтвердил 954 embedded runtime files и тот же SHA-256.
- Original JAR повторно проверен: SHA-256 остался
  `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
  Аккаунты/токены/реальные профили не читались; target Lunar classes не исполнялись.
- Docker probe: `docker version` не запустился — executable недоступен в PATH.
  Linux/Docker не входит в текущий acceptance gate. Git status подтвердил
  отсутствие `.git`; commit не создавался. Optional Windows symlink fixtures
  остаются unavailable, это не блокирует полный source/decomp audit; hard-link
  guards passed.

Следующий ограниченный шаг: original scaled-resolution constructors/cache writers
по Code, затем F3/Direction/Armor editor placement и remaining provider gates. Не
включать original AUTO default или complex snap на основании одного pure model.

## Что это НЕ доказывает

- Сам Prism Launcher не автоматизировался: проверена его production-модель
  запуска на совпадающем Loader, не профиль/моды пользователя.
- Нет pixel-diff с оригинальным Lunar и полного переноса остальных модулей,
  профилей, косметики, сетевых сервисов, всех native-настроек и HUD-редактора.
- Новый FPS screenshot проверен визуально, но pixel-diff с исходным скриншотом
  пользователя и отдельный GUI smoke на других разрешениях/GUI scales не выполнены.
- Совместимость со сторонними модами/ресурспаками не проверена.
- Coordinates native GUI/editor, C/Biome/waypoint providers и отдельный in-world
  framebuffer smoke ещё не завершены; menu smoke этого не доказывает.
- Чистый Linux/Docker не проверен; поставленные natives только Windows x86-64.
- `HudRenderCallback` работает с выбранным API, но deprecated. Loom также
  предупреждает об отсутствии необязательных mapping outputs у source sets
  main/test, где нет mixin; client refmap присутствует и production-проверен.
