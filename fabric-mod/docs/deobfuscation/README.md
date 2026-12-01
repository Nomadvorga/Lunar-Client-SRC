# Полный проход деобфускации: покрытие и границы

Это рабочая точка входа в поведенческий разбор **всех модулей и систем** из
предоставленного JAR. Полный проход по class-файлам и JVM Code выполнен; смысловой разбор
ещё **не завершён**. Переименования в этой папке — описательные aliases с evidence,
а не утверждение о восстановлении оригинальных дообфускационных имён.

## Что действительно покрыто

| Слой | Проверенный результат | Что это не доказывает |
| --- | --- | --- |
| Весь оригинальный JAR | 17 432 / 17 432 class-файла; 0 ошибок; 227 207 методов, 64 012 полей | Не все классы являются модулями: сюда входят библиотеки |
| JVM Code | 3 846 454 инструкции; 1 139 661 reference sites | Это статические operands, не runtime reachability/dispatch |
| Dynamic linkage | 47 198 bootstrap-linkage rows | MethodHandle не означает, что callback исполнился |
| Readable source | Все 5 226 файлов просканированы и parse-attempted | 48 файлов содержат 258 syntax errors CFR; recovered AST не считается чистым исходником |
| Apollo inventory | 92 модуля / 1 270 declarations; 29 отсутствующих default expressions отмечены | Apollo schema не содержит все native UI options |
| Native candidates | 89 уникальных literal-ID matches, 3 unmatched | Совпадение ID само по себе недостаточно |
| Registration linkage | Все 89 candidates присутствуют в bytecode и имеют точный constructor operand в module registry | Условные ветки и разрешения могут не дать модулю активироваться |
| Native details | 754 класса, 6 431 методов, 3 474 bridge-вызовов, 1 751 keyed construction facts | Включает nested/support классы; keys ещё не полный semantic option model |
| Общие системы | 53 reviewed aliases; каждый совпал с одной JVM declaration; 1 053 reference rows | Не все методы/ветки систем названы или runtime-проверены |
| Class-declaration annotations | 2 717 annotations из всех 17 432 class-файлов, failed 0 | Member declarations/defaults покрывает отдельный MemberAnnotationIndex; type-use остаются вне обоих индексов |
| Member annotations/defaults | 17 432 / 17 432 classes parsed; 23 987 field/method/parameter annotations, 6 998 value rows, 270 defaults | Type-use, class-declaration, record-component и Code annotations остаются вне этого индекса; сокращённые parameter tables индексируются отдельно без guessed formal-parameter alignment |
| Dynamic event → resource | 33 explicit runtime-visible links к 19 resource owners; ещё 7 abstract bases retained | Не доказаны runtime activation и полный producer/consumer argument flow |
| Lambda implementation handles | 9 619 статических связей из 14 723 dynamic sites; 9 236 exact declarations, 383 unresolved owners | Не исполнения; для 36 altMetafactory extension layout не восстановлен |
| Event semantic aliases | Ещё 25 reviewed aliases с одной declaration, 99 member operands | Отдельный catalog, исходные имена не восстановлены |
| HUD placement | Все 10 common anchors восстановлены по source и Code; общая модель подключена к FPS/Coordinates | Не все module offsets и не оригинальный editor |
| HUD scale/grid | Original branches восстановлены в pure model; runtime persists/resolves AUTO/high-DPI settings, refreshes its own resolution cache and uses the resolved position grid | Не доказана parity с native cache/callback lifecycle; production canvas disables global-transform compensation; framebuffer parity не проверена |
| HUD module/editor evidence | Reviewed offsets F3/Direction/Armor и original drag/snap/reanchor/save route | Три модуля и original editor ещё не перенесены в runtime |
| HUD source inventory | 92 строки; 78 placement occurrences у 28 candidates, 61 без фактов, 3 unmatched | Numeric/constructor syntax не является готовым runtime placement |
| Registration arguments | 1 037 точных статических Class/callback bindings из 1 114 recognized sites; ещё 114 unresolved hierarchy candidates | Не activation/execution; 4 859 exception-handler методов полностью unresolved |

**Три unmatched ID:** `neu`, `sba`, `uhc-overlay`. Они сохранены как неизвестные,
а не привязаны к похожим именам. Для legacy `UHC_OVERLAY` отдельно найдена реальная
миграция в Item Customizer — см. [CORE-SYSTEMS.md](CORE-SYSTEMS.md).

### Отдельная WebOSR-обёртка

WebOSR не входит в `lunar-original.jar` и не меняет метрику восстановления Lunar.
Для отдельного локального `webosr.jar` 27 recovered sources скомпилированы в 37
классов: strict-проверка дала 30 `MATCH`, 5 `MISMATCH`, 2 `UNRESOLVED`; scope
остался `FAIL`, byte-identical классов нет. Отдельный v5 добавил 15 статических
contract checks, но не запускал Java/JNI/native/browser/client и повторно не
проверял сохранённый strict-отчёт. Подробности: [v3 recovery](roundtrip/webosr-v3.md)
и [v5 contracts](roundtrip/webosr-contract-v5.md).

Ранее восстановленные FPS/Coordinates renderer contracts и тесты Fabric-порта
сохраняют свой статус в `../MODULE-DEOBFUSCATION.md`. Генератор намеренно не
присваивает автоматический сертификат `behavioralReviewCompleted` даже FPS:
такой флаг требует полного review, а не только успешного индексирования.

## Артефакты

Все пути ниже относительно `fabric-mod/`:

- `docs/generated/module-options.csv` / `.json` — точные Apollo declarations.
- `docs/generated/native-module-traces.csv` — обзор всех 92 модулей, native source
  paths, ID, native keys и direct bridge names.
- `docs/generated/native-module-traces.json` — детальные классы/методы, отдельные
  nested renderer owners, constructors, source hashes и **все** parse diagnostics.
- `docs/generated/deobfuscation-bytecode-summary.json` — исходный JAR SHA-256,
  полное покрытие и hashes больших таблиц.
- `build/deobfuscation/bytecode/` — реальные classes/fields/methods/inheritance/
  references/bootstrap/exception-handler таблицы, около **704 MB**. Это
  regenerable ignored build output, не содержимое устанавливаемого мода.
- `docs/deobfuscation/core-system-symbols.csv` — reviewed semantic aliases,
  точные JVM descriptors и диапазоны source evidence.
- `docs/generated/deobfuscation-links/module-constructions.csv` — 89 точных
  `invokespecial` sites с offsets и symbolic constructor targets.
- `docs/generated/deobfuscation-links/module-coverage.csv` — все 92 строки;
  unmatched и отсутствие runtime proof не скрываются.
- `docs/generated/deobfuscation-links/verified-symbols.csv` — expanded owners
  всех 53 aliases и проверка существования соответствующих declarations.
- `docs/generated/deobfuscation-links/core-system-links.csv` — 1 053 operands
  из/в именованные методы и поля; это не динамически разрешённый call graph.
- `docs/generated/deobfuscation-links/README.md` — hashes inputs последнего join.
- `docs/VALIDATION.md` — проверка actual join дважды с SHA-256 всех пяти outputs,
  свежий offline build/check и отдельные ограничения runtime evidence.
- [CORE-SYSTEMS.md](CORE-SYSTEMS.md) — поведение общих систем, а не только индексы.
- [PROFILE-SETTINGS.md](PROFILE-SETTINGS.md) — profile directories, sparse settings,
  constructor defaults, version-26 migration dispatch и исторические bundled presets.
- [NATIVE-SETTINGS-CONTROLS.md](NATIVE-SETTINGS-CONTROLS.md) — 13 native option
  factories и row owners; render/input sites и unresolved SETTINGS bridge route.
- [EVENT-RESOURCES.md](EVENT-RESOURCES.md) — source-reviewed resource lifecycle,
  observable dependencies, Tab/scoreboard/Hypixel examples и границы callback links.
- [RESOURCE-LOADING.md](RESOURCE-LOADING.md) — статические font/image lookups,
  dynamic texture lifecycles и unresolved asset lookups с точными CFR source paths.
- `docs/generated/class-annotations/` — declaration annotations, symbolic values,
  per-class fingerprints и report.
- `docs/generated/member-annotations/` — field/method declaration and parameter
  annotations, redacted symbolic values, method annotation defaults, per-class
  coverage, opaque-attribute counts and report.
- `docs/generated/lambda-links/` — все 14 723 dynamic sites, module summary,
  bootstrap groups и SHA-256 manifest; около 32 MB данных.
- `docs/generated/event-resource-links/` — event/resource hierarchy, selected
  method declarations, instruction operands и 68 implementation handles.
- `docs/deobfuscation/event-system-symbols.csv` и
   `docs/generated/deobfuscation-links/events/` — 25 дополнительных aliases и
   отдельная проверка их exact declarations.
- [HUD-PLACEMENT.md](HUD-PLACEMENT.md) — все десять anchor formulas, float/scale
  boundaries, исправленный transform и честные границы переноса.
- [HUD-EVENT-FLOWS.md](HUD-EVENT-FLOWS.md) — семь reviewed static bindings,
  общая render/input цепочка, FPS value callback и Coordinates biome snapshot.
- [HUD-SCALE.md](HUD-SCALE.md) — raw AUTO/resolved OFF, context/DPI/startup
  branches, exact float/int grid arithmetic, compensation и settings callbacks;
  отдельно ограниченная Fabric adapter integration и её границы.
- [HUD-EDITOR.md](HUD-EDITOR.md) — original drag, mixed-unit center/peer snapping,
  reanchor и profile save route; без обещания готового editor helper/порта.
- [HUD-MODULE-OFFSETS.md](HUD-MODULE-OFFSETS.md) — offsets и geometry contracts
  F3 Display, Direction HUD, Armor Status; local layout/constructor/load distinctions.
- `docs/generated/hud-offsets/` — placement/constructor/raw-field/render evidence,
  source ranges/hashes и coverage всех 92 модулей.
- `docs/generated/event-registration-flow/` — original-Code stack/local/CFG
  binding, 16 API declarations, 1 228 retained sites и unresolved boundaries.

Original JAR SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

Исходный JAR, raw/readable decompilation, canonical web bundles и локальные
ресурсы не изменяются. Аккаунты, cookies, реальные профили и токены не читаются.
Инструменты не загружают и не исполняют исследуемые классы. Литералы произвольных
строк не выгружаются в reference index; native source extractor сохраняет только
поддерживаемые identifier-shaped IDs/setting keys.

## Воспроизведение

Полный JDK **21.0.11+10**, без дополнительных зависимостей. Из `fabric-mod/`:

```sh
java -Xmx2G tools/deobfuscation/BytecodeIndex.java --jar ../lunar-original.jar --output build/deobfuscation/bytecode
java -Xmx1200m tools/deobfuscation/NativeModuleTrace.java --source-root ../decompiled/render-complete/readable --options-csv docs/generated/module-options.csv --json docs/generated/native-module-traces.json --csv docs/generated/native-module-traces.csv
java -Xmx1200m tools/deobfuscation/LinkEvidence.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --symbols docs/deobfuscation/core-system-symbols.csv --output docs/generated/deobfuscation-links
java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/class-annotations
java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/member-annotations
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --output docs/generated/lambda-links
java -Xmx1200m tools/deobfuscation/EventResourceLinks.java --bytecode-dir build/deobfuscation/bytecode --annotation-dir docs/generated/class-annotations --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output docs/generated/event-resource-links
java -Xmx1200m tools/deobfuscation/LinkEvidence.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --symbols docs/deobfuscation/event-system-symbols.csv --output docs/generated/deobfuscation-links/events
java -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --source-root ../decompiled/render-complete/readable --module-traces docs/generated/native-module-traces.csv --output docs/generated/hud-offsets
java -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --jar ../lunar-original.jar --bytecode-dir build/deobfuscation/bytecode --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output docs/generated/event-registration-flow
```

В PowerShell при необходимости замените `java` на `& "$env:JAVA_HOME/bin/java.exe"`.
Повторная генерация требует отдельно предоставленных read-only inputs. Обычные
build/test мода **не требуют** оригинальный JAR, декомпиляцию или эти 704 MB.
`clean` удаляет большие таблицы в `build/`; первая команда создаёт их заново.
Ограниченный `--prefix` меняет coverage: для заявления о всём JAR нужен запуск
**без фильтров**. Его summary может быть перезаписан последующим filtered run.

Offline fixtures всех девяти перечисленных инструментов включены в Gradle `check`, следовательно
и в существующий `make test` после setup:

```sh
java tools/deobfuscation/BytecodeIndex.java --self-test
java tools/deobfuscation/NativeModuleTrace.java --self-test
java tools/deobfuscation/LinkEvidence.java --self-test
java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --self-test
java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --self-test
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --self-test
java -Xmx1200m tools/deobfuscation/EventResourceLinks.java --self-test
java -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --self-test
java -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --self-test
```

Schema и подробные boundaries: `tools/deobfuscation/README.md` и отдельные guides
`BYTECODE-INDEX.md`, `NATIVE-MODULES.md`, `CLASS-ANNOTATIONS.md`,
`MEMBER-ANNOTATIONS.md`, `LAMBDA-LINKS.md`, `EVENT-RESOURCE-LINKS.md`, `HUD-OFFSETS.md`,
`EVENT-REGISTRATION-FLOW.md` в той же папке tools.

## Когда модуль можно считать поведенчески разобранным

Для каждого модуля необходимы отдельные evidence по:

1. Реальной регистрации, feature/version/server gates и всем путям создания.
2. Native state/defaults/options, включая отсутствующие в Apollo декларациях.
3. Enable/disable/reset/close, подпискам, удалению listeners и зависимым children.
4. Render/tick/input/network call-sites, callback targets и условиям исполнения.
5. Read/write/migration конфигурации и отличиям user/server/replay state.
6. Проверке неоднозначных CFR участков по исходному bytecode и граничным сценариям.

Портирование в Fabric и framebuffer comparison — отдельные gates, не синонимы
деобфускации. Получить исходные комментарии и оригинальные имена без mappings
нельзя гарантировать даже после полного поведенческого разбора.

## Следующий непокрытый участок

1. Class- и member-declaration/parameter annotations plus method defaults
   извлечены отдельными индексами. Следующий annotation gap — type-use,
   record-component и Code annotations; сокращённые parameter-annotation tables
   оставлены в их собственном индексном пространстве, потому что JVMS не
   гарантирует alignment с descriptor. Продолжить unresolved argument flow.
2. Проследить `neu`/`sba` через внешние runtime/adapters; проверить актуальную
   связь legacy UHC migration с Apollo mod-setting dispatch.
3. Static implementation handles и 1 037 argument bindings уже раскрыты; для 89 native owners связывать
   их с nested/support method bodies, gates и remaining unresolved arguments,
   затем документировать по критериям выше. Не приписывать inherited support
   callback сразу всем module owners.
4. Проверить 48 syntax-error источников через уже прочитанный Code/javap, не
   исправляя оригинальную декомпиляцию придуманными алгоритмами.
5. Продолжить полный renderer/event разбор модулей, начиная с уже traced
    Coordinates, F3 Display, Direction HUD и Armor Status; не добавлять fake cards.
6. Common anchors и pure scale/grid policy восстановлены отдельно; original
   editor route и три module-offset contracts описаны вручную. Продолжить original
   scaled-resolution constructor/cache/global transform, оставшиеся sibling/inherited
   placement helpers и module defaults, затем original editor integration с явными
   mixed-unit contracts. 61 строка без syntactic placement не означает отсутствие HUD.
