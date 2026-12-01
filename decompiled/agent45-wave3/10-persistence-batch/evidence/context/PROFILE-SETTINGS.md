# Профили: JSON settings, defaults и миграции

Review: 2026-12-01. Анализ предоставленного `lunar-original.jar` и readable
navigation sources; исследуемые классы не исполнялись. SHA-256 входного JAR
совпадает с [основным индексом](README.md). Реальные пользовательские профили
не открывались. Это контракт выбранных persistence paths, а не подтверждение
полной эквивалентности recovered source или Fabric-порта.

## Каталоги и разные формы данных

`lunar.dataDir` задаёт data root; fallback — `${user.home}/.lunarclient`.
Settings root находится **внутри `settings`** (S1:34,80–82). Profile constructor
добавляет имя к `settings/game` (S2:30–50), а loaders выбирают каталог активного
профиля и свой filename (S3:80–85):

```text
<dataDir>/settings/game/<profileName>/controls.json
<dataDir>/settings/game/<profileName>/general.json
<dataDir>/settings/game/<profileName>/mods.json
<dataDir>/settings/game/<profileName>/performance.json
<dataDir>/settings/game-backup/
```

Последняя строка — отдельный backup root. Само его объявление не доказывает
создание backup при каждом save. Иконка profile строится как
`lunar:icons/profiles/<iconName>.png` при непустом имени (S2:39–40,61–67).

Все четыре settings loaders работают с JSON objects. В `mods.json` root
содержит `version` и module objects под точным `module.getId()` (S4:98–136).
Поля `details` и `features`, которые публикует registry, относятся к metadata
для UI, а не к top-level file schema. Profile metadata и объект, возвращаемый
его provider, также нельзя подставлять вместо содержимого `mods.json`.

## Sparse settings и constructor defaults

При отсутствии module section или при JSON-null loader передаёт модулю пустой
object. На уровне setting отсутствующий/null key сбрасывает значение в
`getDefaultValue()`; serializer сравнивает текущее значение с default и
опускает default-valued leaf settings (S4:98–111; S5:311–354). Поэтому маленький
или пустой settings object не означает отсутствие эффективных настроек.
Это не полный schema listing: modules/children дополнительно сохраняют своё
состояние через собственные serializers.

Выбранные defaults из инициализации settings, отдельно от bundled presets:

| Файл | Выбранные constructor defaults | Evidence |
| --- | --- | --- |
| `controls.json` | `modMenu=KEY_RSHIFT`, `waypointsKeybind=KEY_M`, `emoteWheelKeybind=KEY_B`, `sprayWheelKeybind=KEY_Y`; spray snap, emote/spray slots и remove-spray — `KEY_NONE`; `sprayAlwaysSnap=true` | S7:32–56 |
| `general.json` | `advancedMode=false`, `enableAnniversary=true`, `borderlessFullscreen=false`, `ownJamsVolume=0.5`, `jamsOthersVolume=0.3`, `uiScrollSpeed=32` | S8:50–53,96–101 |
| `performance.json` | `renderRegions=true`, `fastNametags=true`, `turboEntityMode=true`, `lazyChunkLoading=MEDIUM`, `hudCaching=true`, `entities=48`, `tileEntities=48`, `particlePhysics=false`, `shouldLimitUnfocusedFps=true`, `limitFps=30`, `menuFpsLimit=120` | S9:35–45 |

Для `mods.json` общей таблицы loader-wide defaults нет: их задают constructors
и initialization отдельных modules. Начальные 88 registry entries и условные
добавления описаны в [CORE-SYSTEMS.md](CORE-SYSTEMS.md); это не число реально
активных модулей и не число Apollo declarations.

## Read, write и version dispatch

Общий JSON read/merge/save contract разобран в
[CORE-SYSTEMS.md](CORE-SYSTEMS.md): missing file → `false`; parsing использует
default charset; к loaders передаётся только object; ordinary save может
начинаться с существующего root object, forced save — с нового. Запись через
`FileWriter` не является temp-file-and-rename. Возвращаемый read boolean сам по
себе не доказывает применение state: non-object JSON без исключения может
закончиться `true`.

Migration выполняется до setting/module load; её boolean вместе с разрешающим
predicate может вызвать forced save (S3:88–101; S4:98–119). Registry содержит
26 suppliers, slots **0–25**, поэтому текущая version равна **26** (S6:48–78).
Для неотрицательных integer versions и нормального завершения dispatch:

| Входной `version` | Loop | Возврат |
| --- | --- | --- |
| Отсутствует | Как `0`: slots 0–25 | `true` |
| 0–25 | От входного slot до 25 | `true` |
| 26 | Не запускается | `false` |
| Больше 26 | Не запускается | `true` |

Последняя строка — **не future-version rejection** и не доказательство изменения
JSON. Следующий save записывает текущую version; в этом loader path возможна
её замена на 26. Negative/malformed version не входят в эту таблицу.

Coordinator независимо перечитал original bytecode через JDK 21 `javap -p -c`:
в S6 migration method PCs 23–31 проверяют только equality version,
PCs 34–38 задают границу loop, PCs 82–83 возвращают `true`. В `$1` constructor
подтверждены 26 supplier `invokedynamic` sites. Это static verification без
загрузки target classes.

Последние два slots имеют отдельные условия: slot 24 при `options.barColor`
выставляет `customBossBar=true`, сохраняя explicit `false` (S10:18–31);
slot 25 переносит legacy Skyblock options в `SKYBLOCK_*` blocks и удаляет
перенесённые keys (S11:18–118). Остальные migration bodies этим обзором
не объявляются полностью восстановленными.

## Bundled presets — исторические overrides

Непосредственное чтение ZIP entries подтвердило все четыре JSON files под
каждым из трёх `assets/profiles/<preset>/`. Counts ниже — число top-level keys,
не число эффективных settings или модулей:

| Preset | controls / general / mods / performance keys | `mods.json` version |
| --- | --- | --- |
| Arena PvP | 6 / 9 / 36 / 0 | Отсутствует |
| Hypixel Skyblock | 1 / 0 / 83 / 0 | 12 |
| UHC | 6 / 8 / 36 / 2 | Отсутствует |

Arena PvP и Hypixel Skyblock содержат пустые `performance.json` objects.
Эти archive values нельзя выдавать за актуальные constructor defaults.
Точный runtime resource lookup/copy expression и overwrite behavior остаются
непроверенными; существование entries не доказывает их успешную загрузку.

`config-v3` сохраняет свой provenance
`READ_ONLY_COORDINATOR_HANDOFF_NOT_ORACLE_RESULT` для соответствующего handoff:
diagnostic correspondence не означает oracle approval всего scope. Отдельные
roundtrip результаты и ограничения находятся в [config-v3](roundtrip/config-v3.md)
и [config-v4](roundtrip/config-v4.md). Локальный envelope-порт документирован
отдельно в [LOCAL-PROFILES.md](LOCAL-PROFILES.md).

## Source map

Пути относительно `decompiled/render-complete/readable/com/moonsworth/lunar/client/`
из корня репозитория; `S*` — aliases только этого документа. CFR paths служат
для навигации и не доказывают compile/roundtrip equivalence.

| Alias | Readable source |
| --- | --- |
| S1 | `util/COIRICIRIIORIRCORHOHICHOHHHRHO.java` |
| S2 | `ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` |
| S3 | `OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java` |
| S4 | `OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` |
| S5 | `IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC.java` |
| S6 | `IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java` |
| S7 | `OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` |
| S8 | `OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java` |
| S9 | `OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java` |
| S10 | `IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java` |
| S11 | `IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CCIHRCIHIIRIRCCRORROORHRRRICCC.java` |
