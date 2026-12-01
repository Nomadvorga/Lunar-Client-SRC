# Dynamic events, resources и callback evidence

Разбор 2026-10-18. Original JAR только читается; target classes не загружаются.
Это следующий слой после `CORE-SYSTEMS.md`, не завершение разбора всех модулей.

## Проверенное покрытие

| Слой | Результат |
| --- | --- |
| Class annotations | 17 432 class-файла, failed 0; 2 717 top-level annotations: 2 483 visible, 234 invisible |
| Annotation values | 3 832 structural rows; class/enum references сохранены, строковые/числовые payloads не экспортируются |
| `@TriggeredBy` | 33 explicit runtime-visible annotations; у всех индекс подтверждает путь к dynamic-event marker и resource base |
| Marker hierarchy | 40 declarations: 33 concrete annotated events и **7 abstract bases без annotation** |
| Resources | 19 distinct explicit resource owners, 76 method slots: 35 exact declarations + 41 superclass declarations |
| Selected reference evidence | 393 event-owner operands и 454 operands внутри выбранных resource methods; категории могут пересекаться |
| Resource callbacks | 68 implementation handles внутри selected constructors/lifecycle methods; event-argument binding ещё не доказан |
| Whole-JAR dynamic sites | 14 723 sites: 9 583 `metafactory`, 36 `altMetafactory`, 3 608 string-concat, 1 496 ObjectMethods |
| Lambda implementation handles | 9 619 links; 9 236 exact physical declarations; 383 owners отсутствуют в supplied index и остаются unresolved |
| Module labels | 1 104 source sites **всех dynamic-типов**, включая не-lambda, связаны только по exact/native `$`-nested owner |

Это не 40 работающих user-facing модулей и не 19 полностью разобранных resource
алгоритмов. В hierarchy search **6 221** класса имеют отсутствующие/неоднозначные
parent definitions; неизвестный внешний путь не считается доказанным отсутствием
marker. Target dispatch, gates и actual activation не выводятся из этих таблиц.

## Где лежат доказательства

Пути относительно `fabric-mod/`:

- `docs/generated/class-annotations/`: top-level declarations, structural values,
  полное per-class coverage/hashes и `report.json`.
- `docs/generated/lambda-links/invokedynamic-sites.csv`: **все** observed sites с
  exact physical entry/bootstrap index, source method/offset и implementation
  handle, включая explicit unresolved/non-lambda cases.
- `docs/generated/lambda-links/module-summary.csv`: все 92 inventory rows, включая
  zero-site/unmatched; 1 037 exact-owner и 67 binary-nested associations.
- `docs/generated/event-resource-links/events.csv`: exact event/resource owners,
  access flags, class kind, annotation visibility и indexed hierarchy paths.
- `docs/generated/event-resource-links/resource-methods.csv`: `<init>()V`,
  `onEnable()V`, `onDisable()V`, `isEnabled()Z` для каждого из 19 owners.
  Конструкторы не наследуются; неоднозначные physical definitions не выбираются.
- `docs/generated/event-resource-links/reference-sites.csv`: source method,
  descriptor, offset/opcode и символический operand. Это не автоматическая
  регистрация event consumer/producer.
- `docs/generated/event-resource-links/callback-handles.csv`: 68 точных handles
  внутри selected methods; captured arguments не угадываются.
- `docs/deobfuscation/event-system-symbols.csv`: **25 descriptive aliases** с
  source ranges. Каждый совпал ровно с одной JVM declaration; дополнительные
  **99** named-member operand rows:
  `docs/generated/deobfuscation-links/events/core-system-links.csv`.

Для каждого класса event join сверяет **entry, release, owner, SHA-256** между
двумя независимыми classfile indexes. Все 17 432 fingerprints совпали. Это
защищает от смешения metadata разных class-файлов; не заменяет runtime loading.
Source ranges и смысл aliases reviewed вручную, не сертифицируются CSV join.

## Identity и retention

`TriggeredByAnnotation` в новом catalog:

```text
com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

Source `:9–11` задаёт `@Retention(RUNTIME)` и required `Class<? extends
DynamicResourceBase> value()`. `@Inherited` не объявлена. Поэтому:

- Нельзя наследовать annotation от parent по своему усмотрению.
- Нельзя подставлять resource по совпадению simple name.
- Invisible annotation не удовлетворяет runtime `getAnnotation()` этого пути.
- Отсутствие annotation у **7 abstract event bases** не считается найденной
  поломкой клиента. Их concrete variants имеют собственные explicit annotations.
- Fields/methods/parameter annotations and `AnnotationDefault` are covered by the
  separate `MemberAnnotationIndex`; see
  [MEMBER-ANNOTATIONS.md](../../tools/deobfuscation/MEMBER-ANNOTATIONS.md).
  Type-use, record-component and Code annotations remain outside both indexes.

## Восстановленный resource lifecycle

Evidence: `DynamicResourceBase` из `event-system-symbols.csv`, source `24–183`;
`DeferredListenerBatch:17–67`; `ObservedPredicateTracker:17–60`.

### Создание и зависимости

`getOrCreateDynamicResource(Class)` сначала читает cache, затем инициирует
`Class.forName(..., true, classLoader)` и **повторно** проверяет cache. Только
после этого при необходимости создаёт экземпляр через zero-argument constructor
(включая непубличный), запускает `init()` и сохраняет результат. Class
initialization может сама добавить глобальную dependency; повторные проверки
защищают этот путь от наивного «всегда создаём ещё один экземпляр».

Этот reflective код **не выполняется инструментами анализа**.

- `addDynamicResourceDependency()` допустим только **до** initialized flag;
  иначе явно бросается `IllegalStateException`.
- `retainGlobalDynamicResource()` получает instance и вызывает retain сразу.
- Refcount и actual active flag — разные поля.
- Retain увеличивает int; при результате `1` вызывает recheck, если он уже создан.
  Release уменьшает int; recheck вызывается при результате `0`.
- Исходник не добавляет saturation/clamp/underflow guard. Нельзя приписывать их
  original lifecycle или утверждать, что баланс всех call-sites уже доказан.

### Context predicate против actual active state

`isDynamicResourceContextAllowed()` — alias protected `isEnabled()`, default
**true**. Это **не** getter поля actual active. Actual getter — отдельный
`isDynamicResourceActive()`.

Observed predicate вычисляет:

```text
referenceCount != 0 && isEnabled()
```

Если результат отличается от actual flag, выполняется transition:

| Activate, source 38–43 | Deactivate, source 45–50 |
| --- | --- |
| register deferred listeners | `onDisable()` |
| retain dependent resources | active flag = false |
| active flag = true | release dependent resources |
| `onEnable()` | unregister deferred listeners |

Порядок важен. Автоматический rollback при исключении callback здесь не
доказан; exception/finally paths требуют отдельной bytecode проверки.

### Observable dependencies

Tracker собирает read dependencies в identity-based set только при активном
tracking context и удерживаемом global event-bus lock. Predicate evaluation
проходит через locked supplier helper; старые callbacks удаляются для больше
не читаемых observables, новые подписываются для вновь прочитанных. Это
dynamic observation, не только фиксированный список dependencies constructor.
Полная exception/thread-safety модель этого механизма ещё не закрыта.

## Три source-reviewed resource примера

Это aliases, а не восстановленные оригинальные имена. Их exact owners находятся
в `event-system-symbols.csv` и generated verified-symbols table.

### TabDisplayNameSnapshotResource

Source `:27–55`: listener priority **200**; snapshot берётся через
`bridge$getGuiIngame().bridge$getPlayerInfoList()`, сохраняет non-empty display
name Components и их text contents в immutable lists. `onEnable()` при наличии
GUI публикует event, вызывающий обновление. Это не универсальный список всех
player usernames; Component.empty() отфильтровывается.

### ScoreboardTeamTextSnapshotResource

Source `:30–73`: listener priority **200**; objective display slot **1**, sorted
scores, team lookup по player name, **только entries с team**, team prefix/suffix,
reverse списка и immutable snapshot. Сохраняются Component, plain и legacy
representations. `onEnable()` имеет guards player/scoreboard null.
Нельзя заменить этот путь на «все scoreboard scores» без изменения поведения.

### HypixelLocationParsingResource

Source `:20–39, 48–77, 95–146, 169–178`: глобальная dependency; `isEnabled()`
проверяет Hypixel context. Есть paced `/locraw` command path, JSON-shaped chat
parsing, retry/cooldown counters, фильтрация ответов и публикация old/new location
event. Class annotation этого event указывает именно на этот resource.
Анализ **не подключается к серверу**, не отправляет команды и не читает реальные
chat payloads. Server/protocol equivalence всех вариантов ещё не проверена.

## Ограничения callback восстановления

- `invokedynamic → bootstrap argument 1 → MethodHandle` — статическая связь;
  method reference, constructor reference и lambda не превращаются в executions.
- 383 absent-owner targets могут быть стандартными/external APIs. Это unresolved
  index boundary, не 383 доказанных runtime failures.
- Для 36 `altMetafactory` flags/count payloads redacted upstream; проверен только
  известный prefix, не полный optional marker/bridge layout.
- Member lookup resource tool — nearest class/superclass declaration, без
  interface-default resolution и access/type-adaptation verification.
- Ещё нужны event argument/data-flow, producer/consumer gates и module-specific
  method bodies. Полный behavioral completion всем 92 модулям не присваивается.

## Следующий проверенный слой: HUD event flows

[HUD-EVENT-FLOWS.md](HUD-EVENT-FLOWS.md) связывает original-Code registration rows
с readable callbacks FPS, Coordinates и общего HUD: **6** точных static bindings
в common HUD subtree и **1** в biome resource Coordinates; в самих двух module
folders direct registration rows **0**. Symbolic-flow tool теперь доказывает
инвариантную пару **Class argument + exact lambda producer/implementation handle**
у конкретного PC, а не соседство class literal и callback. Whole-JAR результат:
**1 037** joint bindings из **1 228** retained rows, включая **114** unresolved
hierarchy candidates. Report отдельно показывает render-time value callbacks,
biome refresh, source gates и непроверенный mover/editor input route. Это не
доказательство runtime регистрации/активации, captured receivers, успешного JVM
linkage, virtual dispatch, event delivery или полного поведения всех модулей;
все runtime proof flags остаются `false`.
