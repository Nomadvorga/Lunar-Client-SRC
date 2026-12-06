# Перенос восстановленных модулей в Fabric 1.21.4

Руководство охватывает **все доступные восстановленные модули**, включая Inventory Mod с четырьмя дочерними частями и Pack Organizer. Оно показывает, какие исходники брать, кто владеет lifecycle/config/render/input, где уже есть Fabric hooks, какие Yarn signatures проверены и где связь с оригиналом ещё не установлена. Исходники `dev.lunarmodules` переносимы; наличие Java или пункта меню само по себе не означает работающий игровой модуль.

Начинать следует с [SOURCE-CATALOG.md](SOURCE-CATALOG.md) и [SOURCE-CATALOG.json](SOURCE-CATALOG.json). Краткий [указатель всех 92 ID](guide/MODULE-ROUTES-RU.md) ведёт в исходники. [Развёрнутые карточки](guide/MODULE-DETAILS-RU.md) дают original/mapped owner, portable entry, точные публичные строки, settings/load/save/render callbacks, существующие Fabric owners и module-specific boundaries. [MIXIN-MAP.md](MIXIN-MAP.md) содержит точные native descriptors и порядок отмены. [Текущий снимок интеграции](guide/INTEGRATION-STATE-RU.md) показывает реально существующие новые файлы, entrypoints, configs и explicit imports; он важнее устаревших имён из первоначального workplan.

Все девять партий переданы. Общие `verifyDistribution` / `remapSourcesJar` и production ALL registered target transform нового JAR прошли: **14 configs / 81 target**, `intermediary`, exitCode=0. Runtime run 09 завершил **254/254 сцены и 591/591 assertions**, клиент вышел штатно: **exitCode=0, timedOut=false**. Проверка сцен/процесса **PASS с неполным покрытием**: сохранены 15 blockers, `completeCoverage=false` и строгий `report.passed=false`. [Контрольная точка проверки](guide/VALIDATION-STATUS-RU.md) связывает результаты с конкретным JAR. В source metadata зарегистрированы **14 mixin configs / 157 mixin-классов**, каждый config содержит `renderhud.refmap.json` и отдельный `*.mixin` package.

Проверенный JAR: **65 146 474 bytes**, SHA-256 `8d669c5a4a8b3a956d031f63ab6380c99fb280cb6b4c3e4bab4b093fb31d69eb`; [production transform run 08](../../tools/production-smoke/run/deobfuscated-transform-20261206-08/result.json), [runtime run 09](../../tools/inventory-pack-smoke/run/all-modules-20261206-09/evidence/result.json) и [process receipt](../../tools/inventory-pack-smoke/run/all-modules-20261206-09/process.json) закрепляют этот hash. [Галерея run 09](../../tools/inventory-pack-smoke/run/all-modules-20261206-09/evidence/index.html) содержит **254 настоящих PNG** с проверенными hashes и provenance. [Ownership receipt run 09](../../tools/inventory-pack-smoke/run/all-modules-20261206-09/evidence/runtime-owners.json) подтвердил **85 основных IDs и 99 native owners** без пропусков/дублей. Исторические failed runs и их кадры сохранены отдельно.

Для `bossbar`, `scoreboard`, `tab`, `titles`, `nametag`, `tier-tagger` есть [отдельный native integration handoff](guide/INTERFACE-HUD-RU.md): live settings/lifecycle, точные targets/cancellation, единый rich-text consumer с LevelHead/PingNametag/Tier/TotemCounter, локальные Tier providers и восемь opt-in evidence scenes с настоящим integrated-server состоянием. Presence, static boundary audit, source compilation и реальный клиентский evidence run остаются отдельными уровнями проверки.

После commit `cf3fb79d` настройки перенесены в страницы карточек Lunar GUI. [Устройство новых страниц и отдельная проверка GUI](guide/LUNAR-SETTINGS-RU.md) описывают recovered-first routing, codec/default snapshots, Inventory children, вложенные редакторы и сохранение. Новый GUI JAR — **65 238 439 bytes**, SHA-256 `da9b7e32505ccad2aed3dcba7b6403d531dc731458d4337561b16d0d00a26e3d`: **99 страниц / 3867 параметров**, **22 сценария / 16 647 assertions PASS**, **14 PNG**; production transform PASS. Текущий source snapshot содержит **158 mixin-классов**, включая accessor предела текстового ввода. Приведённые выше hashes, 157 mixin-классов и runtime run 09 относятся к предыдущей поставке.

## 1. Что принято и что доступно для переноса

| Набор | Основание | Корректное толкование |
| --- | --- | --- |
| 92 registry/inventory ID | `modules-deobf/inventory/modules.csv` | Полный навигационный охват, включая evidence-only |
| 89 mapped owners / 89 ID с production Java | Текущий source catalog | Исходники доступны; это не 89 завершённых Fabric функций |
| 83 исторически audited portable ID | Batches 01/02: 60; batch03: 23 | Проверенный в своём scope portable набор; свежую совмещённую сборку не подразумевает |
| `inventory-mod` | Qualified original-graph source-policy receipt, 3 924 checks | Конкретный graph и symbolic JSON policy приняты с оговорками; broad whole-feature/native/pixel completion остаётся false |
| `pack-organizer` | Bounded fixed-graph receipt, 768 321 checks | Childless/non-HUD graph с одним Boolean setting; actual original pack-list consumer не установлен |
| `skyblock`, `rewind` | Читаемые частичные реализации и LOCAL-GAPS | Восстановимая локальная работа остаётся; не заменять её native stubs |
| `mumble-link`, `replaymod` | Scoped Java policy / wrapper | Для первого отсутствует JNI/shared memory, для второго нужен внешний replay engine |
| `neu`, `sba`, `uhc-overlay` | Evidence packages без production module Java | Не создавать фиктивные реализации. UHC migration относится к `item-customizer`, не к отдельному UHC renderer |

Приёмка Inventory/Pack добавляет **ноль** к историческому счётчику 83. Original primary unit статусы независимы: 80 `VERIFIED`, девять `MISMATCH`, три `UNMATCHED`. `MISMATCH` сохраняется у `chat`, `glint-colorizer`, `hypixel-mod`, `ping`, `radio`, `scoreboard`, `screenshot`, `shields`, `sound-changer`; passing portable suite его не исправляет. Сравнительные allowances и хеши находятся в каждой записи каталога.

Каталог первоначально нашёл 23 concrete legacy Fabric runtimes, unconnected Java policy Freelook и options-only `nick-hider`, `toggle-sneak`, `weather-changer`. Это отдельные `dev.renderhud` реализации. Совпадающее имя модуля не даёт права считать, что новый `dev.lunarmodules` renderer уже вызывается или что настройки сериализуются одинаково. Для `armorstatus` существующий Fabric/browser ID — `armor-status`.

## 2. Версии, Java и структура проекта

| Компонент | Pinned значение / источник |
| --- | --- |
| Minecraft | `1.21.4` |
| Yarn | `1.21.4+build.8`, classifier `v2` |
| Fabric Loader | Development dependency `0.16.10`; metadata допускает `>=0.16.10` |
| Fabric API | `0.119.3+1.21.4` |
| Loom | `1.9.2` |
| Gradle wrapper | `8.14`, checksum в `build.gradle` |
| Game/adapter source, Gradle JVM | **JDK 21**; `options.release=21` |
| Portable isolated compatibility | `--release 17`, compiler JDK 21, empty dependency classpath |
| PowerShell | `pwsh` 7 для импортера и fixture preparation |
| Guide tools | Node.js и `javap`; не нужны в игре |

Версии сверяются с [gradle.properties](../../gradle.properties), [build.gradle](../../build.gradle) и [fabric.mod.json](../../src/main/resources/fabric.mod.json). Не обновлять Yarn/Loader/API вместе с переносом логики: меняются descriptors, render APIs и injection points. Отдельный `productionArtifactSmoke` по умолчанию использует Loader `0.19.5`; это параметр исторического validation harness, а не изменение development dependency.

```text
fabric-mod/
  src/main/java/dev/lunarmodules/{api,core,render,modules}/   portable Java
  src/main/java/dev/renderhud/                              прежняя policy/config
  src/client/java/dev/renderhud/client/                     прежний native runtime
  src/client/java/dev/renderhud/inventorypack/               новые native adapters
    inventory/  render/  pack/  settings/
  src/main/resources/fabric.mod.json
  src/main/resources/*mixins.json
  src/main/resources/assets/{lunar,conversion}/
  tools/inventory-pack/{imports,provenance,tests,resources}/
  docs/deobfuscated-modules/                                 это руководство
```

Loom использует `splitEnvironmentSourceSets()`: common/main и client компилируются раздельно и объединяются в один mod artifact. Client entrypoint реализует `ClientModInitializer`; Minecraft/GLFW/OpenGL/Screen classes остаются в client source set. Portable main не должен импортировать Minecraft, оригинальные Lunar classes или `dev.renderhud`. Decompiled `reference`, `evidence`, fixtures и исходный JAR служат текстовой authority и не становятся compilation inputs/runtime dependencies.

Мод сейчас client-only (`environment:"client"`). При копировании в мод с server environment не ссылаться на client classes из common static fields/initializers, method signatures общего entrypoint или eagerly constructed services. Даже невызванный client getter в eagerly loaded common owner может привести к classloading failure на сервере.

## 3. Выбор и копирование точного source snapshot

Для каждого ID нужно проследить цепочку:

1. `SOURCE-CATALOG.json.modules[moduleId]`: exact original owner, mapped owner, original unit status, portable status и remaining integration.
2. `portable.productionJavaSources` и shared API/core/render: пути и SHA-256. Проверить `historical83Member`, acceptance receipts и `sourceValidityLimits`; не выбирать по одному `VERIFIED`.
3. Module README и при наличии `LOCAL-GAPS.json`, `evidence/*`, `reference/*`: source-owned policy, внешние primitives, неизвестная authority и ограничения validation.
4. Для существующего Fabric counterpart проверить `fabric.implementationFiles`, `hookFiles`, `settingsScreenFiles`, `existingTestFiles`. Выбрать единственного runtime/painter владельца и явно согласовать config migration.
5. Импортировать production/test/resources из **зафиксированной поставки**, сохраняя bytes и provenance. После изменения portable исходника нужен отдельный reviewed source-delta, а не незаметное обновление manifest hash.

Inventory/Pack поставка: `modules-deobf/build/inventory-pack-deliveries/20261206-115940-06372359/`. [IMPORT.md](../inventory-pack/IMPORT.md) описывает ZIP manifest, audits и importer. В первоначальном explicit import: 40 Inventory + 34 Pack + 11 shared production Java, 63 test Java, один test resource и 344 assets; итого 493 byte-identical payloads. Какие ID импортированы **сейчас**, показывает [integration snapshot](guide/INTEGRATION-STATE-RU.md), а не этот исторический total.

Из `fabric-mod`, для уже разрешённой поставки:

```powershell
& ./tools/inventory-pack/Import-PortableModules.ps1 -Modules @('inventory-mod','pack-organizer') -VerifyOnly
java tools/inventory-pack/VerifyPortableImport.java .
```

Чтобы добавить импорт в этом проекте, владелец import/build сначала закрепляет delivery, evidence, module list, file hashes/resources/suite working directories в `tools/inventory-pack/deliveries.json` и `imports/*.json`. Текущий importer не трактует произвольный JSON status как приёмку. `-Modules` не разрешает ID, отсутствующий в registry. В рамках документации importer/verifier production payloads не запускались повторно: выше команды для ответственного за интеграцию.

При ручном переносе в **другой Fabric mod**:

- Скопировать выбранный module `src/main/java/dev/lunarmodules/modules/<package>/` и нужные shared `api/core/render` из той же поставки. Сохранить namespace и module IDs; не копировать только facade class без helper graph.
- Скопировать resource set по manifest с исходными namespace и bytes. Inventory/Pack импорт включает 297 `assets/lunar`, три `assets/conversion` и 44 staged `assets/minecraft` ресурса. Последние этот проект добавляет через `processResources`; в другом моде нужен такой же resource source либо точное размещение под `src/main/resources/assets/minecraft`.
- Перенести нужные native adapter classes и их **транзитивные зависимости**. `PortableDrawContext` зависит от `LunarShapeGeometry`/`ModBrowserLayout`; settings и runtime также ссылаются на renderhud services. Копирование одного `InventoryPackHud.java` не даёт автономный мод. Либо переносить эти helpers, либо реализовать те же portable interfaces в своём host.
- Объединить client entrypoints и mixin configs в metadata целевого мода. Установить package/refmap names согласованно с Loom, включить client source set в mod definition. Не регистрировать один и тот же HUD renderer из двух entrypoints.
- Создать host services для lifecycle, clocks, keys, config, font/textures/items, screen parent и cleanup. Проверить source boundaries каждого выбранного ID по карточке; missing native consumer требует отдельной реализации, а missing original authority остаётся unknown.
- Сохранить receipts/manifest/test fixtures вне production resources. Перенести regression mains и их working directory wiring, если нужен воспроизводимый portable check; evidence Java не компилировать.

Такой перенос не требует оригинального Lunar JAR в game classpath. Он также не переносит чужие native engine/JNI автоматически.

## 4. Runtime и порядок инициализации

Существующий entrypoint — `dev.renderhud.client.RenderHudClient`. Он загружает legacy stores, создаёт runtimes, регистрирует keybindings, `END_CLIENT_TICK`, `HudRenderCallback` и `CLIENT_STOPPING`. `LocalHudClientRuntime` дополнительно подписывается на атаки, JOIN/DISCONNECT и обслуживает native pinger. Точные source hooks перечислены в MIXIN-MAP.

Контракт новой общей точки:

```java
InventoryPackRuntime.instance().inventory(); // InventoryMod
InventoryPackRuntime.instance().packs();     // PackOrganizer
InventoryPackRuntime.instance().requestSave();
InventoryPackRuntime.instance().openSettings(parentScreen);
```

Эти имена реализованы в `InventoryPackRuntime.java`; `InventoryPackClient` зарегистрирован отдельным entrypoint рядом с `DeobfuscatedModulesClient` и прежним RenderHudClient. Актуальный список файлов/config — в [INTEGRATION-STATE-RU.md](guide/INTEGRATION-STATE-RU.md). Общий compile PASS сообщён root отдельно; source existence/registration сам по себе его не устанавливает.

[DeobfuscatedModulesClient](../../src/client/java/dev/renderhud/deobfuscated/DeobfuscatedModulesClient.java) устанавливает доставленные module families, вызывает `RuntimeModuleCoverage.install()` и `ModuleEvidence.install()`, затем регистрирует registry `tick`, `renderHud` и `disconnected`. Contributors не запускают evidence runner сами; реальный вызов его install добавлен после runtime run 03. [ModuleBridge.renderHud](../../src/client/java/dev/renderhud/deobfuscated/ModuleBridge.java) обычно делегирует в `render`. На экране `PortableHudEditor.Host` bridge с явным editor provider пропускает обычный HUD path: его recovered provider рисуется самим screen. Bridges без editor provider продолжают обычный route. Typed placement mutations и unsupported placements перечислены в [HUD-EDITOR-HANDOFF.md](HUD-EDITOR-HANDOFF.md). Сцена `090-all-huds-editor-preview` run 09 подтвердила recovered boxes FPS/Coordinates/Direction/Armor и отсутствие их прежних дублирующих boxes; отдельного счётчика всех paint calls она не устанавливает.

Реальный startup: initialize создаёт singleton identities до owner callbacks, загружает envelope, initialize обоих owners, Inventory loadConfiguration и Pack loadRegistered, дренирует ошибки, регистрирует keys и публикует initialized. Native hooks устанавливаются только после этого. Клавиша I открывает общий settings screen при отсутствии другого экрана. END_CLIENT_TICK обновляет host/keys, проверяет snapshot раз в20 ticks, coalesce save после10 ticks и дренирует diagnostics раз в100 ticks; failed save повторяет через100 ticks. JOIN/DISCONNECT обновляют criteria и effective enabled; изменение decoded brand наблюдается polling и публикует C04386("minecraft:brand"). Это adapter cadence, а не сохранение точного исходного network event. Rewind recorder/replaying/Apollo/module identity hooks текущего host возвращают false; runtime этим их не реализует.

Порядок host startup:

1. Захватить game environment/version authority, client-thread clocks, native key registries, config envelope и persistent shared UI services.
2. Создать один `InventoryMod` и один `PackOrganizer` на client lifetime. Создать typed runtime/services **до** portable `initialize`, если constructor/registration наблюдает эти services.
3. Для Inventory задать `environment`, `labels`, `traits` factory, `policyHost`, `criteriaServer`, key dispatcher host. Затем `initialize(runtime)` и `lifecycle.loadConfiguration(profile)`. Не обходить lifecycle прямыми handler calls в обычном runtime.
4. Для Pack создать `OwnerLifecycle.Runtime`, `KeyClashes` и client-lifetime `ProfileMigration.SharedSteps`; затем `initialize()`, `loadRegistered(profile)`. `registered()` — convenience initialized empty profile, не способ загрузки существующего профиля без стадий.
5. Установить native hooks/screens/HUD один раз. `InventoryPackHud.install()` содержит idempotent регистрацию; если runtime сам подписал `render`, дополнительно `install()` не вызывать.
6. Tick обслуживает key refresh/state/save scheduling. Render выполняет painters, сохраняя нужные phase predicates и native GPU scopes. На stop/disconnect вызвать нужные source lifecycle операции и native cleanup, затем сохранение согласно host policy.

`InventoryPackEnvironment.capture()` сверяет exact game name `1.21.4`. Source authority действительно есть: [genesis/versions.conf](../../../decompiled/genesis/versions.conf#L3308) содержит `v1_21_4`, `ordinal:28`, `exact-version:"1.21.4"` в строках 3308–3311. Поэтому новый runtime использует **28**, maximum declared domain — 40 по его contract. Это не математическое преобразование номера Minecraft. До появления этой authority нельзя было выбирать условный «modern ordinal»; hardcoded 29 в отдельно написанных backend helpers нужно отдельно согласовать с 28, особенно для веток `<=29`.

## 5. Общий HUD: состояние, единицы и transforms

Основные portable типы: `dev.lunarmodules.api.HudCanvas`, `core.HudSettings`, `HudPlacement`, `HudPositionState`, `HudRenderGate`, `HudColor`/`ChromaColor`, `render.TextHudRenderer`. Их нельзя смешивать с одноимёнными прежними `dev.renderhud.core` типами.

| Контракт | Что сохранять в адаптере |
| --- | --- |
| `HudCanvas.push(x,y,scale)` | push → scale → translate. x/y — **до масштаба**, фактический offset = scale × x/y |
| `fill(x,y,width,height,argb)` | Width/height, не второй угол; дробные значения до native emission |
| `drawText` result | Фактический конечный X font bridge; shadow advance может добавить 1 |
| `gradient` | Corner order TL, TR, BR, BL; неподдерживаемый gradient нельзя незаметно заменить flat fill |
| Scalar placement | Позиция вычисляется до обновления размеров: right/bottom anchor может использовать размер прошлого кадра |
| `measure()` | Не обновляет cached render geometry |
| UI background size changes | `HudSettings.setBackgroundSize(width,height)` сразу публикует оба размера; прямое присваивание не воспроизводит notification |
| `HudPositionState` | Raw save, properties export x/y×2, load missing x/y=0 и constructor-reset — разные операции |
| Frame eligibility | Debug/F3, Shift-Tab, hidden overlay, rewind opt-in, preview и phase — отдельные наблюдения `HudRenderGate.Frame` |

Не пересоздавать `HudSettings` каждый кадр: это ломает размер/anchor cache. `settings.scale` уже effective scale после target policy; старое профильное scale без version normalization не применять. `positionGridFactor=0` отключает дополнительное pixel alignment. Измерять и рисовать текст одним font provider; vanilla font сейчас даёт native host output, но не исходные Lunar glyph metrics.

У `Cooldowns.renderAtViewport(...,pixelGridFactor)` другой contract: `HudPlacement.pixelAligned` требует положительный конечный factor. [CooldownsBridge](../../src/client/java/dev/renderhud/deobfuscated/legacy/LegacyDisplayModules.java) передаёт `client.getWindow().getScaleFactor()`; прежний `0` вызвал первый in-world crash runtime run 04. Правило `positionGridFactor=0` выше относится к настройке общего text HUD и не разрешает передавать ноль в этот API. Соответствующая native сцена run 07 прошла; общий runtime PASS проверяется отдельно.

Native helper [PortableDrawContext](../../src/client/java/dev/renderhud/inventorypack/render/PortableDrawContext.java) реализует `HudCanvas` и `AutoCloseable`. Он сохраняет входные matrix/scissor state, flush перед сменой слоя и восстанавливает frame scope при close. Создавать только внутри render callback с актуальным DrawContext и использовать `try-with-resources`. Нельзя хранить DrawContext между кадрами. `nativeClip` принимает GUI coordinates, `scissor` — уже рассчитанные framebuffer coordinates с origin снизу слева: повторно умножать на GUI scale или ещё раз переворачивать Y нельзя.

[PortableTextures.resolve](../../src/client/java/dev/renderhud/inventorypack/render/PortableTextures.java) отдельно переводит runtime hue keys `lunar:dynamic_hue_image_<optionId>` в допустимый native ID `renderhud:portable/dynamic_hue/<hex UTF-8 optionId>`. Только suffix после этого prefix кодируется lowercase hex по UTF-8 bytes: `OptionA` даёт `4f7074696f6e41`, а `optiona` — `6f7074696f6e61`. Кодирование обратимо для UTF-8 option IDs и сохраняет регистр/Unicode identity без lowercasing самих IDs. Это native adapter mapping; accepted imported bytes и original option IDs не переписываются. Static namespaced IDs сохраняют прежний route, включая преобразование `assets/<namespace>/<path>` в `<namespace>:<path>`.

Upload, draw и deletion обязаны разрешать один resource key одинаково. [InventorySettingsPort](../../src/client/java/dev/renderhud/inventorypack/settings/InventorySettingsPort.java) и `PortableDrawContext` используют общий resolver; закрытие `InventoryColorControl` получает тот же native texture ID, что и загрузка/рисование. Причиной прежнего invalid Identifier был uppercase option ID в dynamic path. Обратимое кодирование устраняет эту причину на уровне native adapter; успешный close/reopen и cleanup в клиенте устанавливаются отдельно по runtime evidence.

Минимальный пример **подключения уже созданного FPS policy**; `visible` должен реализовать host/module/source render gates, а `fps` уже содержит действительные TranslationProvider и при необходимости replay ValueProvider:

```java
// Поля/метод своего client host; вызвать installFps ровно один раз.
private void installFps(
        dev.lunarmodules.modules.fps.FpsModule fps,
        java.util.function.BooleanSupplier visible) {
    net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback.EVENT.register((draw, ticks) -> {
        if (!visible.getAsBoolean()) return;
        var client = net.minecraft.client.MinecraftClient.getInstance();
        try (var canvas = new dev.renderhud.inventorypack.render.PortableDrawContext(client, draw)) {
            fps.render(canvas,
                    new dev.lunarmodules.modules.fps.FpsModule.Inputs(client.getCurrentFps()),
                    draw.getScaledWindowWidth(), draw.getScaledWindowHeight());
        }
    });
}
```

`MinecraftClient.getCurrentFps()I` есть в checked named JAR. У FPS `value()` выбирает `fps`/`reverse` template **до** `ValueProvider.intercept("FPS","fps",liveValue)`. Не зашивать предполагаемый English translation и не clamp signed FPS. Если caller уже сделал value validation, использовать `renderCached`, чтобы replay/provider не вызывался дважды за кадр. Этот пример показывает API composition; его compilation и source phase fidelity здесь не проверялись.

## 6. Clocks и input domains

| Наблюдение | Единица / domain | Пример ошибки |
| --- | --- | --- |
| Inventory wallClock/systemClock suppliers | Milliseconds, отдельные source reads | Передать `System.nanoTime` в cursor timeout |
| Cursor reset timeout | Option seconds × `1000F`, cast в long ms | Считать `0.3F` уже миллисекундами |
| Locking same-key debounce | Разница systemClock `<50L` ms | Применить 50 tick debounce |
| Key short release | Dispatcher `<=200` ms | Сменить на `<200` или время кадра |
| Search openness/extra width | Millisecond animation clocks, 100 ms target transitions | Продвигать дважды из tick и render |
| Search caret blink | `(now-lastKey)%650 <325` ms | Заменить Minecraft tick blink без нового adapter policy |
| Chroma/colors и cache expiry, где требуют nanos | Nanoseconds, replay-aware если source branch требует | Использовать wall clock ms как nanos |
| Game world time / player age | Ticks | Конвертировать в ms без исходного multiplier |
| `RenderTickCounter.getTickDelta(false)` | Fractional interpolation | Трактовать как абсолютное время |
| Legacy UI mouse wheel | Обычно 120 units/detent по portable UI contract | Передать GLFW vertical=1 как portable delta=1 |
| Binding modifiers | Portable Shift=1, Control=2, Alt=4 | Подставить GLFW Alt/Control mask без перевода |

У Inventory новое `InventoryNativeInput.systemTime()` использует `Util.getMeasuringTimeMs()`, colors — `System.nanoTime`; owner constructors по умолчанию используют `System.currentTimeMillis` отдельно для wall/system. Эти источники нельзя объединять только потому, что return type одинаковый `long`. Replay/time injection делает host явно.

Input.Key — восстановленный identity enum, не GLFW integer и не scanCode. `InventoryNativeInput.modifiers` переводит native mask явно; mouse namespace преобразуется через `Input.Key.fromMouse`. Character phase и key phase разделяются: иначе printable символы вводятся дважды. На Mac Control policy может включать Command по contract; platform aliases остаются explicit. Native `onKey` action REPEAT нельзя автоматически считать новым DOWN для lock toggling.

## 7. Inventory Mod: полный маршрут owner и четырёх child

Production package: `dev.lunarmodules.modules.inventorymod`. Owner `InventoryMod` содержит `locking`, `binding`, `hud`, `search`. IDs: `INVENTORY_MOD`, `SLOT_LOCKING`, `SLOT_BINDING`, `INVENTORY_HUD`, `INVENTORY_SEARCH`; это пять lifecycle nodes внутри одного inventoried module. Parent default disabled; Locking/Binding raw defaults true, HUD/Search false. Effective state дополнительно зависит от parent, overrides, availability и dynamic predicates.

### Lifecycle и подписки

`InventoryLifecycle` сохраняет CONSTRUCTOR → INITIALIZED → OPTIONS_INITIALIZED → CHILDREN_INITIALIZED → LOADING_CONFIG → LOADED_CONFIG → COMPLETE. Constructor-owned key identities регистрируются до support filtering. Search при ordinal 0 может остаться на CONSTRUCTOR с ещё не построенной hierarchy, но с Ctrl+F identity; не инициализировать settings насильно ради key registry. Для 1.21.4 explicit ordinal=28 снимает именно version>=1 gate, а прочие predicates остаются host observations.

`Runtime.traits(factory)` настраивается до `initialize` и должен создавать отдельный store для каждого node. Source listeners, dependency reference counts и criteria/policy остаются portable. `Input.KeyClashes` требует реальные native binding identities/category/labels/replacements и availability. Default runtime имеет false availability; `InventoryPackKeys` предоставляет stable native wrapper maps и refresh при изменении bindings, но source clash screen `C_02239` не объявляет любой Minecraft Screen эквивалентом.

`InventoryEvents` opaque IDs — имена source events, не готовая спецификация Fabric cadence. В MIXIN-MAP перечислены их payloads/предлагаемые host routes. Вызывать `runtime.events.post(...)` через lifecycle bus, если он подключён: прямой `inventory.onClick` дополнительно к bus выполнит handlers дважды и обойдёт subscription gating. `C04398` читает nullable server-data; `C04380` очищает criteria; `C04386` проверяет channel lowercase с source default locale и затем свежие IP reads. JOIN и brand event не взаимозаменяемы.

`InventoryPolicy.Host` отвечает за реальные manager/client/rewind/recorder/session/tick observations и эффекты; version stamp/config snapshot/key recording order остаётся source-owned. Config recording проверяет client presence, key recording — нет; session/tick могут читаться повторно. Не добавлять transactional rollback к частично выполненному source callback. Дренировать предусмотренные failure queues, сохраняя типы Exception/Error по contract.

### Slots, locks и bindings

[InventoryMinecraftContext.capture(client)](../../src/client/java/dev/renderhud/inventorypack/inventory/InventoryMinecraftContext.java) возвращает `InventoryMod.Context`. `mainInventory` содержит только native main[0..35], включая hotbar; armor/offhand не добавляются в эту коллекцию. `current` — фактический HandledScreen, `currentOrRewind` может дать rewind/search observation. `Observations` предоставляет `onSkyblock`, `storageOverlayOpen`, `protectedDropContext`, `rewindContainer`; default false/null означает **неподключённые внешние наблюдения**, а не восстановленную серверную детекцию.

[InventoryItemStack](../../src/client/java/dev/renderhud/inventorypack/inventory/InventoryItemStack.java) одновременно реализует `InventoryMod.Item`, `SearchDrag.Stack`, `NativeItemStack`. Equality/hashCode основаны на native object identity; wrapper borrowing и weak cache сохраняют live stack. `copy()` вызывается только там, где policy просит copy. Modern `tag()` передаёт immutable components snapshot; соответствие legacy NBT comparisons требует отдельной проверки native adapter. Нельзя подменять `equals` содержимым item type/count/name.

У slots четыре domain: `Slot.id`, backing `getIndex`, position в handler list и portable logical ID. Exact formulas и native descriptors — в MIXIN-MAP. Offhand portable `999` преобразуется в native `45` только для соответствующего player screen; обычные containers используют иной layout. Slot.id и list position в текущем adapter сверяются через фактический vanilla handler; сторонний screen может нарушить предположение.

Клик проходит Locking priority **100**, затем Binding **99**, затем native application конечного event. `QUICK_MOVE` для связанной пары может изменить type на `SWAP`, button на hotbar index, slotId на counterpart и сбросить `cancelled=false`. Нельзя завершать dispatch после Locking cancel. `SWAP` button 40 означает offhand swap input; его не смешивать с native slot45 и logical999. Drop outside-screen и container THROW — разные native paths.

Locking key default L, Binding key default L; constructor options имеют разный регистр `slotLockingKeyBind` и `slotBindingKeybind`. Binding `lockBound=true` включает locking, а выключение locking может выключить lockBound. Сохранять bidirectional map и source HashSet iteration, не нормализовать пары сортировкой. Mouse line transform зависит от source version: old Y flip и offset8/10 уже находятся в policy; adapter передаёт корректные исходные coordinates/scale multiplier, не применяет их повторно.

### Inventory HUD

`InventoryHud.onC04508` заполняет постоянный cache из 27 entries начиная с main slot9. `null` очищает весь cache; короткий непустой input оставляет source stale tail. Не «исправлять» tail в adapter. Передавать ожидаемый main list, не все 41 player slots: handler напрямую пишет `items[i-9]`.

HUD default `(2,2,TOP_LEFT)`, disabled; normal visible dimensions `320×107`, scale option `1.0F`, диапазон `.25F..5F`. Grid/background/colors/empty predicates выполняет portable painter. Внешний transform `(scale,scale,1)` масштабирует только XY; внутренний item pass использует scale2 и source item-state order. `renderAt` — низкоуровневый painter и не заменяет `render(frame,preview,…)`, который проверяет frame/module/phase/dynamic eligibility и публикует размеры.

[InventoryPackHud.render(DrawContext,RenderTickCounter)](../../src/client/java/dev/renderhud/inventorypack/render/InventoryPackHud.java) вызывает portable renderer через `MinecraftInventoryCanvas`. Preview overload принимает explicit `HudRenderGate.Frame` и `preview`. Обычный host сейчас заполняет часть frame flags literal false, передаёт debug/hudHidden и live nano clock. Rewind/Shift-Tab/source overlay predicates этим автоматически не восстановлены. Evidence preview/demo кадр должен быть подписан как demo.

### Search и native text editing

`InventorySearch.render(Canvas,NativeInput,scaledWidth,scaledHeight,guiScale,placeholder,mouseX,mouseY)` — ordinary keyed overlay route. Persistent `SearchContext` владеет 13 owner-linked helpers, theme, text state, clip/fill/depth/batching, tooltip queue, cache, drag/end sequence. Не заменять весь Search generic TextFieldWidget или новым native engine callback.

Внешняя граница текста конкретна: `C_00522.lunar$handleKeyEventOnState(C_00521,C_00528)` и `lunar$handleMousePressOnState(C_00521,int,int,int)`. Новый `InventoryNativeInput` использует невидимый vanilla `TextFieldWidget` только как editing primitive: загружает text/cursor/selection/scroll/maxLength, применяет key/char/mouse, копирует состояние обратно. Рисует portable Search. Это новый version adapter; identical original editing semantics не доказаны.

`events.press/release` получают GUI coords и сами делят на `effectiveScale`; render также переводит mouse coords. До их вызова нельзя делать второе деление. Native panel mask fields `C_04833` consumer неизвестен; source layout/fill нельзя считать доказанным native mask. В `SearchDrag` остаётся injectable float-return `Floor`: authority target annotation известна, deployed bridge body нет. Compatibility integer/float algorithm не доказывает extreme-input parity, NaN/infinity/overflow. Подробности — [ORIGINAL-AUTHORITY.md](authority/ORIGINAL-AUTHORITY.md).

Drag quick-craft выполняет begin/member/end с исходным HashSet order, читает slot number перед index и сохраняет pending state при failing click. Host не должен очищать source state в `finally`, если исходный callback очищает его только после успешного завершения. Native frame scopes можно восстановить в renderer close, не переписывая portable failure-state policy. Наличие SearchDrag helper не доказывает его достижимость из обычного текстового overlay.

Calculator допускает `new Calculator(actualCache::get)` через `inventory.search.setCalculator(...)`. Default JDK cache — ограниченный fallback. Нельзя приписывать ему полные Guava recursive/concurrent/GC/failure/provider semantics. `Options.Codec` работает в symbolic uncompressed domain, не доказывает все DFU partial/compressed режимы; trait backend не доказывает fastutil identity.

## 8. Pack Organizer: настройки и новая vanilla интеграция

Production package `dev.lunarmodules.modules.packorganizer`. Owner constructor создаёт raw enabled=true и showIncompatible=true; cached effective enabled до lifecycle registration может быть false. Settings graph добавляет **один** `showIncompatible` с minimum-version ordinal1. У Pack нет child HUD и нет recording rewind policy. Не читать constructor raw booleans как уже зарегистрированное состояние.

`initialize()` и `loadRegistered(profile)` — разные стадии. `PackOrganizer.nativeOptions()` возвращает effective `enabled/showIncompatible`; `save()` сохраняет raw preference. Override/server/allowed state не должен навсегда заменять raw preference в дисковом профиле.

`PackSettingsScreen` создаётся через `settingsScreen(context,parent,clips,offset)`. Использовать те же injected `PackClipStack` и `PackScroll.Offset` во всех clip/save/restore/scroll paths. В native host это persistent `PackUiState.CLIPS/SCROLL_OFFSET`; feedback также имеет enclosing UI lifetime. Пересоздание только при resize ломает inertia/cache/layout policy.

[FabricPackOrganizerScreen](../../src/client/java/dev/renderhud/inventorypack/pack/FabricPackOrganizerScreen.java) — реальный новый Screen host portable settings. Он даёт enabled toggle, reset/settings graph, search/scroll, parent navigation и ссылку на vanilla resource packs. `PackNativeCanvas` использует vanilla font с заданными scales и scanline shapes; `PackNativeContext` — native observations, clipboard/audio/clock. Native mouse-release host сохраняет focus текста после portable release; это явная target-host policy, не дополнительная source parity.

[VanillaPackOrganizerAdapter](../../src/client/java/dev/renderhud/inventorypack/pack/VanillaPackOrganizerAdapter.java) и `PackScreenMixin` вводят **новое** поведение: при effective enabled=true и showIncompatible=false скрываются incompatible **available** packs. Selected list, порядок, перемещение, confirmation и apply остаются vanilla. Mixin ограничивает вмешательство identity `client.getResourcePackManager()`, чтобы не фильтровать world-creation datapacks. `updatePackLists` INVOKE ordinal1 передаёт disabled/available stream, ordinal0 — enabled/selected; exact descriptors есть в MIXIN-MAP.

Это полезная Fabric интеграция, но original `getShowIncompatible()` consumer остаётся unresolved. Не называть vanilla filtering восстановленной сортировкой оригинала. Portable `renderNativePackScreen()` по-прежнему unsupported по этому основанию. Direct Java/constant-pool audit не исключает reflection/interface/native/version consumers во всех оригинальных deployments.

Pack native scroll умножает GLFW vertical на120 и хранит fractional remainder. True source sound Boolean выбирает `gui.button.press`, false — `ui.button.click`; default native Screen явно выбирает false. Имя `modernClickSound()` не задаёт номер версии.

## 9. Настройки и конфигурация без потери source policy

Новая доступная оболочка — [InventoryPackSettingsScreen](../../src/client/java/dev/renderhud/inventorypack/settings/InventoryPackSettingsScreen.java). Она открывает Inventory owner, четыре child shortcut, Pack и ссылку на общий source/settings catalog. `NativeInventorySettingsScreen` создаёт `InventorySettingsScreen` через typed `InventoryControls.Context`, сохраняет persistent `InventoryControls.State`, layout и source widget logic. `InventorySettingsPort` поставляет native font/input/texture/audio/clipboard/GPU primitives.

Native Inventory panel использует Ctrl+F, scroll, drag sliders, typed numeric input, key controls, colors/palette, reset и child groups. Окончательную usable behavior проверяет клиент. Его vanilla glyph sizing/некоторые raster choices не являются original font parity. Palette persistence и dirty notification относятся к отдельной UI host границе. Не подменять recovered full widget типом на основании одного enum metadata.

Старые stores находятся под `FabricLoader.getConfigDir()`:

- `renderhud.json`, `renderhud-scale.json`;
- `renderhud-coordinates.json`, `renderhud-coordinates-state.json`;
- `renderhud-f3-display.json`, `renderhud-direction-hud.json`, `renderhud-armor-status.json`;
- `renderhud-time-changer.json`, `renderhud-zoom.json`, `renderhud-lighting.json`, `renderhud-crosshair.json`, `renderhud-cooldowns.json`, `renderhud-chunk-borders.json`, `renderhud-hitbox.json`;
- local HUD stores `renderhud-<module.id()>.json` и stores `SimpleModules`.

Они не совпадают автоматически с portable `Map<String,Object>` профилями. Правильная migration фиксирует ID aliases, option casing/defaults/ranges, raw vs effective, отсутствующее поле vs explicit null, anchor/cache/scale и schema/profile versions. Original JSON keys не локализуются. Для item/component/color/binding settings использовать соответствующие codecs, а не `toString()`.

Новый [InventoryPackConfig](../../src/client/java/dev/renderhud/inventorypack/InventoryPackConfig.java) — disk envelope, а не replacement portable codec: `schemaVersion=1`, `profileVersion=26`, `minecraft`, `modules`. Он хранит неизвестные envelope/module fields, переводит numbers в BigDecimal, даёт owner profile map, сохраняет UTF-8 через temp+atomic move с fallback. При unreadable/unsupported disk input делает `writable=false`, сохраняя исходный файл вместо записи defaults поверх. Реальный файл — `config/renderhud-inventory-pack.json`; runtime также блокирует сохранение при protected profile или queued serialization failure. Generic ModuleBridge registry отдельно использует `config/renderhud-portable/<id>.json` с schemaVersion1/sourceId/settings и вызывает bridge.changed() перед save.

`profileVersion` belongs to enclosing profile. Pack `ProfileMigration` имеет 26 ordered lazy shared steps, не stamp version на отдельный owner. Первичная migration переименовывает `pack_organizer_enabled_bl→enabled` и `showIncompatible_bl→showIncompatible`; Boolean strings не следует произвольно приводить к Boolean. `loadInPlace` и convenience-copy `load` различаются мутацией входа. Inventory children получают enclosing version при load; failures собираются по child без придуманного rollback всего профиля.

Индивидуальные module settings/Properties/Map APIs и original keys перечислены в [карточках](guide/MODULE-DETAILS-RU.md) и [module-routes.json](guide/module-routes.json). У модулей с простыми публичными settings fields host всё равно должен реализовать UI change notification/save/enablement; reflection по всем полям не восстанавливает graph/overrides/visibility. Browser card создаётся после реального runtime/settings/persistence, а registry availability и source catalog — разные состояния.

## 10. Подключение остальных модулей по семействам

Полный список, concrete portable public API и unresolved inputs по каждому ID находится в generated appendix. Для каждого read-only module entry присутствуют exact originalOwner/mappedOwner, хеш каждого source file и буквальные source-line declarations. Для Skyblock/Rewind длинные списки ограничены в Markdown, полный JSON не ограничен. Имя «main class» — навигационный выбор по имени, не автоматическая реконструкция всего runtime graph.

Для scalar/local HUD нужны persistent settings, source value/translation/replay providers и frame gating. Для item/composite HUD дополнительно требуются native stack/components/tooltips/textures и собственные размеры. `armorstatus`, `keystrokes`, `cooldowns`, `inventory-mod` нельзя проводить через generic text renderer вместо их painters.

World/model modules (`3d-skins`, `2d-items`, `item-physics`, `mob-size`, `one-seven-visuals`, `shields`, outline/material/glint modules) требуют реальных native passes и version predicates. Сохранять matrices, pose reset, render type, texture identity, partialTicks и precedence нескольких modules. Geometry алгоритм portable может быть принят, когда native renderer consumer ещё unknown; новый похожий vanilla effect не закрывает исходную границу.

GPU modules (`color-saturation`, `motion-blur`, `menu-blur`) требуют target-version framebuffer/uniform/pass/reload ownership. Shaders/resources старой версии не подключаются к 1.21.4 только копированием JSON. Map/world modules требуют chunk/player/network snapshots, dynamic texture invalidation и world/HUD coordinate scopes. Sound/chat/actions требуют effects на нужном thread и source event phase. Из renderer нельзя без явного policy отправлять chat/commands, запускать HTTP или изменять pack selection.

Особые границы: Tab использует vanilla player-list compositor/hearts; исходный `VersionLayoutProvider` остаётся отсутствующим. Bossbar получает настоящие native progress/style, Titles — native GUI/timers и Bedwars text-color transformation до recovered painter; original title interpolation остаётся неподдержанным. Horse Stats уже получает native attributes и speed/jump conversion через `AdditionalHudModules.horseScreen`; original visual comparison остаётся открытым. Mumble JNI, Replay engine и Skyblock/Rewind source obligations указаны отдельно. Текущие attachment routes не повышают original-to-native authority UNKNOWN до equivalence; descriptor из похожего старого Minecraft нельзя назвать точным.

## 11. Открытие в IDE и команды сборки/запуска

В этой совместной сессии Gradle/test/client execution принадлежит координатору; guide worker их **не запускал**. Root сообщил PASS `compileClientJava` общего native source tree. Следующие команды — воспроизводимые инструкции для интегратора; их перечисление не означает PASS остальных этапов. Distribution/transform/runtime status — [отдельная контрольная точка](guide/VALIDATION-STATUS-RU.md).

В IntelliJ IDEA открыть **папку `fabric-mod` как Gradle project**, выбрать Gradle wrapper, Project SDK=21 и Gradle JVM=21. В VS Code установить Java/Gradle support, открыть ту же папку и выбрать JDK21 для language server/project. Не импортировать `decompiled/**` или `modules-deobf/**/evidence/source` как production source roots. Дать Loom закончить dependency/mappings setup. При отсутствии сгенерированных launch configurations использовать Gradle `runClient`; точное имя IDEA run configuration зависит от IDE/Loom setup.

Пример PowerShell (подставить реальный установленный JDK21 path):

```powershell
$env:JAVA_HOME = 'C:\Path\To\jdk-21'
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
java -version
./gradlew.bat --version
./gradlew.bat verifyPortableModuleImport
./gradlew.bat portableModuleChecks
./gradlew.bat compileJava compileClientJava test
./gradlew.bat build verifyDistribution
./gradlew.bat runClient
```

Для узкой portable проверки:

```powershell
./gradlew.bat inventoryPackPortableChecks
./gradlew.bat portableModuleChecks -PportableModules=inventory-mod,pack-organizer
```

`portableModuleChecks` запускает только явно imported suites; `-PportableModules` сужает isolated compile/suite selection и отвергает ID без import. Он **не удаляет** остальные vendored production classes из Fabric artifact. Main-based suites компилируются `--release17`, assertions/headless, fresh JVM на suite; authority text fixtures извлекаются отдельно и не компилируются. `check` содержит прежние verification dependencies, а portable tasks opt-in; `build` сам по себе не заменяет `portableModuleChecks`.

Ожидаемые outputs: `build/libs/<archives_base_name>-<version>.jar` после remap и `-sources.jar`. Для текущих properties базовое имя `render-hud`, version `0.2.3`; перед установкой смотреть фактические properties/artifact hash. В Minecraft instance нужны 1.21.4, Java21, совместимые Fabric Loader/API и **remapped mod JAR**. Named/dev jar и sources jar для installation не подходят. `verifyDistribution` проверяет именно remap artifact.

При `processResources` этот проект также собирает локальный WebOSR runtime из `tools/web-runtime/runtime`; отсутствие `ui/index.html` останавливает task. Это dependency существующего menu runtime, не portable модулей. Для отдельного native-only target mod данный bundle можно не переносить, если его adapters больше не зависят от menu services. Offline mode работает только при наличии всех pinned caches; не обещать network-free first import.

Для native/runtime verification координатор может использовать существующий `productionArtifactSmoke` с явными mode/loader parameters и новый scenario harness. Исторический `-PmenuSmoke` относится к прежнему menu smoke; module-specific screenshots новых adapters требуют собственных сценариев. Нельзя выводить успешный запуск новых 89 modules из старого menu result.

Desktop bootstrap evidence выполняется раньше client initializers. [EvidenceDesktopBootstrap](../../src/client/java/dev/renderhud/deobfuscated/evidence/EvidenceDesktopBootstrap.java) зарегистрирован как Fabric `preLaunch` entrypoint в [fabric.mod.json](../../src/main/resources/fabric.mod.json). Guard использует `Boolean.getBoolean("renderhud.moduleEvidence")` или `Boolean.getBoolean("renderhud.inventoryPackEvidence")`: требуется значение `true`, одного наличия property недостаточно. Без этих флагов метод возвращается до изменения property и вызова AWT. При opt-in он задаёт `java.awt.headless=false` и вызывает `GraphicsEnvironment.isHeadless()`, чтобы тот закешировал `false`. По проверенному координатором порядку bootstrap это происходит **до `Main.<clinit>`**; более поздняя запись vanilla `java.awt.headless=true` не меняет уже вычисленный AWT cache на проверенном Temurin. Если headless уже закеширован как true, bootstrap явно завершается ошибкой. Нужен настоящий graphical desktop; этот механизм подготавливает Robot input для disposable evidence client и не подтверждает сам по себе delivery input или PASS сцен.

В evidence следует различать desktop `java.awt.Robot` input через окно/OS, явно синтетические game callbacks и прямой вызов `ButtonWidget.onPress()`. Они проверяют разные части пути: Robot требует доступного desktop, focus и native input delivery; callback или `onPress()` проверяет вызванный handler/action. Provenance каждой сцены должен сохранять это различие. Наличие настоящего DrawContext/framebuffer или native settings screen не превращает прямой вызов action в доказательство OS input, hit-testing или focus behavior.

Movement run 08 установил, что Robot keyPress возвращался и `GetAsyncKeyState` видел удерживаемую F8, но foreground HWND был пустым, `glfwDown=[]`, native key ingress и module callbacks оставались нулевыми. Opt-in fixture [MovementEvidenceWin32Input](../../src/client/java/dev/renderhud/deobfuscated/movement/MovementEvidenceWin32Input.java) использует явно синтетический backend `win32-postmessage` (выбор `-Drenderhud.evidence.movement.input=win32-postmessage`; прежний `robot` доступен отдельно). Robot поддерживает Windows key state; сообщения с проверенными scan codes и keyup/extended bits адресуются только HWND текущего процесса и проходят настоящий GLFW WndProc → Minecraft Keyboard. Успешный `PostMessageW` означает только enqueued; native receipts, physical GLFW polling, camera/player-aim, server movement и HUD assertions остаются обязательными. Никакой game callback не вызывается напрямую. Для orbit fixture временно отключает raw mouse option/native raw mode, посылает три настоящих `WM_MOUSEMOVE` в locked-cursor route и восстанавливает исходные options в cleanup/CLIENT_STOPPING. Run 09 прошёл все **11 Movement scenes / 20 assertions**, включая native camera yaw=9.600001 при неизменённом player aim, server sneak/sprint и настоящий HUD. Этот ввод проверяет адресную нативную доставку, а обычное foreground Robot поведение на данном desktop остаётся неподтверждённым.

[KillSoundsBridge](../../src/client/java/dev/renderhud/deobfuscated/communication/KillSoundsBridge.java) передаёт `LineEvent.Type.STOP` и его `framePosition` в [CommunicationEvidence](../../src/client/java/dev/renderhud/deobfuscated/communication/CommunicationEvidence.java) **до `clip.close()`**. Evidence хранит maximum завершённых frames в `volatile completedKillFrames` для выбранного Clip; readiness объединяет сохранённое значение с `getLongFramePosition()` ещё открытого Clip. Публикация нового Clip, STOP и failed playback синхронизированы одним monitor: поздний STOP прежнего preview не может записать frames уже выбранному следующему preview. Так короткий звук может завершиться до следующего tick без потери наблюдённых frames. Failed playback очищает evidence state. STOP frames — наблюдение Java Sound device, а не доказательство слышимости пользователю или восстановления original audio.

Сцена `communication-kill-sound-local-preview` создаёт явно synthetic локальный PCM WAV длиной 0.5 s, выбирает его через настоящий file catalog и прямо вызывает Preview `onPress()`. Реальный decoder/device playback подтверждается положительным числом frames для выбранного fixture; ошибка decoder/device остаётся явным blocker. Сцена проверяет preview action и playback, но не Robot click и не весь путь реального kill → server/game gate → playback. Retained STOP frames только сохраняют наблюдение уже запущенного Clip: они не запускают и не повторяют звук автоматически. Обычный startup также не запускает этот fixture; сценарий относится к opt-in evidence. Original kill patterns/game authority и доступность Java Sound providers остаются ограничениями.

Единицы settle interval в [ModuleEvidence](../../src/client/java/dev/renderhud/deobfuscated/evidence/ModuleEvidence.java) уже корректны: helper `seconds(...)` возвращает `value * 1_000_000_000L`, поэтому `seconds("renderhud.evidence.settleMillis",1200,250,10000) / 1000` даёт `1_200_000_000 ns`, то есть **1200 ms**. Исходное `/1000` не является timing defect. По уточнению root ошибочная замена была отменена до последующей сборки; run 06 намеренно остановлен из-за ошибки root с timer/timeout. Этот остановленный прогон не устанавливает дефект исходного helper и не является завершённым runtime результатом.

Аудит размытия portable settings установил порядок Minecraft 1.21.4: `Screen.render()` вызывает `renderBackground()` до widgets. Экраны, которые уже нарисовали собственный backdrop/header перед `super.render()`, получали поздние vanilla blur и darkening поверх своих надписей. В 19 таких production screens и evidence `FixtureScreen` добавлен пустой `renderBackground(DrawContext,int,int,float)`; прежнее положение `super.render()` сохраняет widgets поверх панели. У `InventorySearchScreen` удалён лишний явный background, поскольку его уже выполняет superclass. Визуально проверенные settings PNG runs 08/09 подтверждают читаемый header/panel; снимки run 07 сохраняют прежнее поведение.

В runtime run 08 визуально проверены настоящие [FPS settings](../../tools/inventory-pack-smoke/run/all-modules-20261206-08/evidence/020-fps-settings.png), [Coordinates settings](../../tools/inventory-pack-smoke/run/all-modules-20261206-08/evidence/021-coordinates-settings.png) и [food tooltip](../../tools/inventory-pack-smoke/run/all-modules-20261206-08/evidence/hud-food-native-tooltip.png). Текст header/panel читается без прежнего позднего blur; native apple tooltip содержит food icons. Seed recipe/advancement toasts ещё видны поверх части settings run 08. В run 09 opt-in harness отключает vanilla tutorial и однократно очищает toast queue после синхронизации seeded inventory, до начала сцен. Визуально проверенный [FPS settings run 09](../../tools/inventory-pack-smoke/run/all-modules-20261206-09/evidence/020-fps-settings.png) свободен от этих наложений. Поздний [Freelook PNG](../../tools/inventory-pack-smoke/run/all-modules-20261206-09/evidence/600-freelook-native-orbit.png) содержит новое recipe toast; очистка не запрещает будущие уведомления. Это подготовка disposable UI fixture; screenshots снимаются из настоящего framebuffer без обработки пикселей.

Fixture команды проходят настоящий vanilla dispatcher. У `/damage` и `/ride` single-entity аргумент отвергает `@a` без ограничения даже при одном игроке в мире. Поэтому harness использует `execute as @a run damage @s …` и `execute as @a run ride @s …`. [EvidenceWorld.commands](../../src/client/java/dev/renderhud/deobfuscated/evidence/EvidenceWorld.java) проверяет parse result до silent execution и пишет отказ выполнения в diagnostics; ошибки синтаксиса не должны оставаться скрытой причиной ожидания native события. Успешный parse не подтверждает damage/status/render: соответствующие scenes по-прежнему ждут реальные callbacks и framebuffer.

Эти пояснения описывают исправления source; hashes, generated snapshots и итоговые runtime/transform results закрепляются отдельно в [статусе проверки](guide/VALIDATION-STATUS-RU.md).

## 12. Что проверено и что остаётся неизвестным

| Проверка / evidence | Статус в этом руководстве | Практический предел |
| --- | --- | --- |
| Все 92 ID имеют route/source-status запись | Проверяется генератором/валидатором guide | Не semantic completion |
| Точные public lines и source hashes | Сняты из Java, путь/строка сохранены | Regex navigation, не полный Java API parser |
| Source catalog / historical acceptance | Использованы как read-only authority | Без новой приёмки и promotion |
| Yarn members/descriptors | Read-only `javap` checked named 1.21.4 JAR | Declaration presence ≠ injection applied |
| Selected INVOKE/ordinal sites | Checked bytecode Lightmap/GameRenderer/Mouse/InGameHud/HandledScreen/EntityDispatcher/PackScreen | Только хешированная версия JAR; source-event equivalence не доказывает |
| Native adapter files/config/entrypoint | Текущий generated snapshot с SHA-256; 14/14 configs, 157 mixin-классов, 14 refmap declarations | Source metadata не доказывает корректность production artifact |
| Общий native source tree / `compileClientJava` | **PASS** для JAR с исправлениями после runtime run 08 | Injection/runtime проверяются отдельно |
| Inventory 3 924 / Pack 768 321 checks | Квалифицированная поставка, исторический PASS | Portable source-policy scope, не новые Fabric execution результаты |
| Combined Inventory/Pack 62 suites, 407 class entries, 344 resources | Receipt поставки | Class count не равно game feature coverage |
| Distribution / `verifyDistribution` / `remapSourcesJar` последнего JAR | **PASS**; bytes/SHA-256 и receipts закреплены в [статусе](guide/VALIDATION-STATUS-RU.md) | Artifact PASS не означает прохождение runtime scenes |
| Production ALL registered target transform нового JAR | **PASS**: [result](../../tools/production-smoke/run/deobfuscated-transform-20261206-08/result.json), [transform-result](../../tools/production-smoke/run/deobfuscated-transform-20261206-08/transform-result.json); **14 configs / 81 target**, точный hash | Применение targets не устанавливает branch coverage или pixel parity |
| Runtime runs 03/04 | Run 03: menu без установленного runner. Run 04: runner стартовал, in-world crash Cooldowns `gridFactor=0`; source исправлен | Эти runs не дают общего runtime PASS |
| Runtime run 07 / native client evidence | **FAIL**: 233/254 сцен PASS, одна failed assertion, 21 failed scene; 254 настоящих framebuffer PNG | Новые source fixes требуют полного повторного прогона; external/fidelity blockers учитываются отдельно |
| Runtime run 08 / native client evidence | **FAIL**: 242/254 сцен PASS; все 565 выполненных assertions PASS; 254 PNG с проверенными hashes; owners 85/99; аварийный shutdown `0xC0000409` | Исторические 10 Movement и две minimap deadline; исправленный JAR проверен отдельно в run 09 |
| Runtime run 09 / native client evidence | **Сцены/assertions/процесс PASS**: 254/254 сцен, 591/591 assertions, owners 85/99, 254 PNG, exitCode=0, timedOut=false | 15 blockers, `completeCoverage=false`, строгий `report.passed=false`; provenance каждой сцены сохранён |
| Native slots, editing, event ownership, GUI/DPI state | Source review и выполненные сцены перечислены в runtime result | Неизмеренные переходы/масштабы и поведение вне сценариев не выводятся из регистрации |
| Original floor deployed body / Pack actual consumer | **Unknown authority** | Не объявлять всё это native-only missing work |
| Original library/initializer/concurrency/failure semantics | Ограничены per-path declarations | JDK fallback или injectable backend не доказательство equivalence |
| Original vs port pixel/runtime parity | **Не установлена** | Даже новые screenshots без paired original inputs её не доказывают |

Полный перечень выполненных native boundary scenarios и assertions приведён в result run 09. Дополнительные проверки player inventory/chest/offhand/swap/throw/quick-move, locks/bidirectional binding, drag failure/reentry, Search focus/key/char/selection/clipboard/scale, всех settings типов/reload, Pack incompatible toggles/datapack exclusion, world/server transitions, отключения, GUI scales и GPU cleanup требуют собственных receipts там, где соответствующий путь не указан в этом result. Успешный общий прогон не устанавливает непроверенные комбинации.

Оригинальное pixel сравнение требует одинаковых world/input/time/options/resources/font/native version и парных кадров оригинала/порта. Screenshot demo, preview fixture и live gameplay должны быть отмечены отдельно. Исторические [VALIDATION.md](../VALIDATION.md), immutable receipts и source statuses сохраняются без переписывания под новую интеграцию.

## 13. Обновление самого руководства

Из `fabric-mod`:

```powershell
node docs/deobfuscated-modules/guide/capture-routes.cjs
node docs/deobfuscated-modules/guide/capture-yarn.cjs
node docs/deobfuscated-modules/guide/capture-integration.cjs
node docs/deobfuscated-modules/guide/validate-guide.cjs
```

Capture scripts читают source/config/evidence и записывают только `docs/deobfuscated-modules/guide/**`; validator ничего не изменяет. `capture-routes` требует SOURCE-CATALOG и не меняет приёмку. `capture-yarn` требует два локальных split named JAR pinned mapping версии и не вызывает Gradle; `GUIDE_JAVAP` может указать другой executable. `capture-integration` фиксирует current-tree source snapshot, build inputs и counts/refmap/package declarations. Validator проверяет охват ID, локальные ссылки, ключевые descriptors, целостность captured inputs, регистрацию каждого config, его refmap declaration, изоляцию `*.mixin` и physical path/package всех configured sources; его PASS относится только к документации. Сообщённые root результаты и receipt предыдущего artifact записаны отдельно в VALIDATION-STATUS-RU.md, generator их не повышает.

После изменения runtime, inventory hooks, pack/settings, общего dispatcher/editor или любого из девяти native handoffs снова прочитать actual classes и configs, обновить ручную карту и generated snapshot. Не менять production код, sibling authority/import/evidence или исторические receipts ради того, чтобы описание выглядело завершённым.
