# Общие системы: восстановленное поведение

Review: 2026-10-18, только предоставленные исходники и original bytecode.
Это смысловой разбор выбранных общих путей, **не** сертификат полного разбора
всего клиента. Оригинальные классы не переименованы и не исполнялись.

## Как читать evidence

`core-system-symbols.csv` задаёт 53 описательных aliases классов/методов/полей.
`../generated/deobfuscation-links/verified-symbols.csv` раскрывает их exact JVM
owners/descriptors и source paths. Все пути исходников относительны
`../decompiled/render-complete/readable/` из корня `fabric-mod/`.

Ссылки ниже вида `NativeModuleBase:113–137` означают строки именно readable
source, указанного для alias в каталоге. `LinkEvidence` проверяет существование
ровно одной физической JVM declaration для каждого символа; смысл labels и
строки подтверждаются ручным source review, не этим машинным check.

`../generated/deobfuscation-links/core-system-links.csv` содержит 1 053 exact
instruction operands из/в именованные members. Это **не** полный список вызовов
классов: неназванные методы и class-only aliases не расширяются автоматически.
Dispatch `invokevirtual`/`invokeinterface`, reflection и reachability не resolved.
CFR содержит warnings о восстановлении try/finally; особенно осторожно читать
исключения/locks event bus и config writer без сверки с bytecode.

## 1. Регистрация модулей и gates

Evidence: `NativeModuleRegistry:129–321`, `ConfiguredModuleManager:33–52`.

1. `constructNativeModuleSet()` создаёт массив 88 entries, затем `LinkedHashSet`.
   Это не массив Apollo inventory: там 92 declarations другого слоя.
2. Дополнительные конструкции находятся под environment predicate
   `!…RIOHICOHHCOICORRHIRICCOOCIICHC`; внутри есть `MC_VERSION >= 8`.
   Значения runtime environment в анализе не подставляются.
3. Radio создаётся только при `RADIO.isEnabled()`. После этой ветки добавляются
   ещё support/feature entries. Поэтому число статических constructors не равно
   числу активных модулей на конкретной машине.
4. Manager удаляет entries с неподходящим feature component predicate, вызывает
   per-module initialization и дополнительный set hook.

Все **89** uniquely ID-matched native candidates имеют actual
`invokespecial <init>` в exact registry method с descriptor
`()Ljava/util/Set;`. Это снимает неоднозначность source-only constructor routes,
но не доказывает прохождение gates или правильность всех renderer callbacks.
Все 92 inventory rows остаются в coverage; `neu`, `sba`, `uhc-overlay` не
получают выдуманных owners.

Registry дополнительно публикует `details` и `features`/settings metadata
(`NativeModuleRegistry:381–389`), хранит `mods.json` в подкаталоге выбранного
profile (`371–379`). При анализе **не читаются** реальные файлы этого профиля.

## 2. Module base, lifecycle и effective enabled

Evidence: `NativeModuleBase:70–173, 213–218, 276–324`;
`ModuleEnabledStateContract:41–102`; `ModuleLifecycleStage:6–13`;
`ConfiguredModuleManager:57–121`.

Стадии объявлены явно:

```text
CONSTRUCTOR → INITIALIZED → OPTIONS_INITIALIZED
  → CHILDREN_INITIALIZED (если дети существуют)
  → LOADING_CONFIG → LOADED_CONFIG → COMPLETE
```

Это существующие markers, **не** гарантия прохождения каждого marker при любом
отказе. Например, при отсутствии файла manager завершает модули, хотя `load()`
не вызывался и marker `LOADED_CONFIG` не записывался.

- Constructor создаёт component container, записывает `CONSTRUCTOR`, добавляет
  enabled state, override/state, options/support и presentation components.
- `initializeModuleComponents()` строит metadata/options, удаляет пустой options
  component, связывает children только при непустом списке и регистрирует
  callbacks изменений. Default `getDeclaredModuleChildren()` возвращает пустой
  immutable list; concrete modules могут его переопределить.
- Cached `effectiveEnabledFlag` — **не** просто сохранённый checkbox:
  `recomputeModuleEnabled()` сначала запрещает disabled-parent и неподходящий
  required context, затем использует present override, иначе contract default.
  Во всех ветках обновляется связанный component state.
- Enabled-state transition может сбрасывать keybind state, обновлять subscription
  scope, вызывать module callback, распространяться на children, пересчитывать
  их state и публиковать change event. Один `enabled = value` неэквивалентен.
- Manager устанавливает `LOADING_CONFIG`, читает файл, затем настраивает enabled
  callbacks/subscriptions и выставляет `COMPLETE`, включая children. Отсутствие
  файла не отменяет этого завершающего прохода.
- `getLowerHyphenModuleId()` — cached conversion
  `UPPER_UNDERSCORE → LOWER_HYPHEN`; translation cache сбрасывается отдельно.
- Изменения options имеют gated replay recording paths (`179–211`): state JSON
  и version могут попадать в replay structures. Это не обычная disk write и не
  реализованная функция Fabric-порта.

## 3. Владение event subscriptions

Evidence: `ModuleSubscriptionScope:30–156, 196–238`;
`NativeModuleBase:224–257`.

Scope хранит **три разных boolean**, которые нельзя склеить:

- `requestedScopeEnabled` — запрошенное состояние;
- `scopeSubscriptionsActive` — фактически подключены listeners;
- `scopeActivatedOnce` — first-enable callback уже выполнялся.

Фактическая активность вычисляется из requested state, optional activity
predicate и ancestor subscription state. При изменении активного состояния:

1. Activate включает owned dynamic resources, регистрирует listeners с их
   priority, вызывает обычные on-enable callbacks, затем first-enable ровно
   при первой активации экземпляра scope.
2. Deactivate выключает resources, удаляет **те же Consumer instances** из global
   event bus и вызывает on-disable callbacks.
3. Children и attached dependent modules получают обновление активности.

`handle()` по умолчанию использует priority **100**. Внутренний scope map хранит
одну запись на exact event `Class`; это не произвольный список listeners на key.
Повторное `put()` и регистрация уже активного scope требуют отдельного анализа,
нельзя автоматически придумывать deduplication/unsubscribe старого callback.
On-enable/disable/first-enable API здесь добавляет callbacks в разные списки.

## 4. Global event bus

Evidence: `EventBus:31–179, 201–232, 299–398, 453–474`;
`DebuggingEventBus:18–39, 57–69`.

- Listener arrays индексируются exact event `Class`, а не обходом всех
  superclass/interface events. Default priority 100, сортировка по `-priority`
  (для обычных значений выше priority — раньше).
- Удаление сравнивает consumers через identity `==`, не `equals()`.
- `ReentrantLock` защищает регистрацию, удаление и dispatch. Вложенные вызовы
  распознаются через `isHeldByCurrentThread()`; dispatch depth хранится отдельно.
- Во время dispatch add/remove попадают в очередь. При depth → 0 она применяется.
  Но это **не** «все новые listeners только на следующем tick»: helper
  `126–158` может вызвать pending additions того же event class уже для текущего
  события и повторяет проход при появлении новых queue entries.
- Supplier dispatch создаёт event лениво при наличии listeners. Ordinary
  consumer loop не останавливается автоматически после cancellation.
- В отдельном PRE/POST wrapper cancellation проверяется после PRE и может
  предотвратить wrapped `Runnable`; эту семантику нельзя переносить на все
  overloads без проверки соответствующего пути.
- Dynamic listener events требуют `@TriggeredBy`: annotation без подходящего
  base type или dynamic base без annotation вызывает явное исключение.
  Первый/последний listener включает/выключает соответствующий resource.
- Wrong-thread guard gated environment/feature flags; `ThreadedEvent` освобождён
  от этой проверки. Не утверждается, что production всегда бросает exception:
  прочитанный guard логирует и вызывает `Thread.dumpStack()`.
- Global bus выбирает debugging subtype только в соответствующем environment.
  Constructor subtype явно отвергает production строкой
  `DebuggingEventBus is being used in production environment!`.

Следующий слой теперь извлечён отдельно: 33 explicit runtime-visible
`@TriggeredBy`, 19 resource owners, 7 abstract marker bases и static callback
handles — см. [EVENT-RESOURCES.md](EVENT-RESOURCES.md). Основной BytecodeIndex
по-прежнему не декодирует annotations; это делает ClassAnnotationIndex.
Полные producer/consumer argument bindings и runtime gates ещё не закрыты.

## 5. JSON config read/write/migration

Evidence: `JsonConfigStoreContract:33–126`;
`ConfiguredModuleManager:97–142`; `NativeModuleBase:308–324`.

Read contract:

- Отсутствующий файл → `false`.
- Reader использует `Charset.defaultCharset()`, Gson читает `JsonElement`;
  только object передаётся в `load()`.
- Исключение → log/report и `false`. Но существующий файл с `null`/non-object
  JSON без исключения возвращает **true**, не применяя module state. Возвращаемое
  значение нельзя назвать строгим «конфиг успешно загружен».

Module manager сначала запускает migration layer, извлекает root `version`
(default 0), затем для каждого module ID передаёт соответствующий object с
version либо пустой object. Исключение одного модуля не прерывает остальных;
после его try/catch выставляется `LOADED_CONFIG`. После изменяющей миграции
возможна принудительная перезапись без merge.

Write contract:

- `saveConfigWithMergePolicy()` вызывает `writeConfigFile(false)`.
- Для manager merge policy включена. При существующем object JSON и
  `force=false` его читают перед сериализацией; `force=true` начинает с пустого
  object. Неизвестные root keys могут сохраниться при merge; это не гарантия
  сохранения всех nested keys.
- Module serialization пишет root version и только непустые module objects.
  Base делегирует сериализацию/загрузку своим JSON-capable components.
- Запись через `FileWriter` в тот же файл, **не atomic replace**. Существует
  gated replay-related ранний return; полная семантика этого predicate не названа.
- `close()` manager вызывает save. Это не означает, что любой другой action
  автоматически сохраняет state: его call-site нужно проверять отдельно.
- Original error reporter умеет прикладывать config file к telemetry. Анализ
  только читает этот код; он не запускается, реальные конфиги не открываются и
  не отправляются. Такое поведение **не** переносилось в Fabric.

Fabric stores сохраняют отдельно documented atomic-write/invalid-backup
поведение. Нельзя называть его byte-for-byte копией original persistence.

Уточнённые profile paths, sparse defaults, current version 26 и отдельный
разбор исторических bundled presets находятся в
[PROFILE-SETTINGS.md](PROFILE-SETTINGS.md). Profile directory —
`<dataDir>/settings/game/<profileName>`, а не непосредственно `<dataDir>/game`.
Version выше 26 не отклоняется dispatch: loop пропускается, но результат
`true` может вызвать forced save с текущей version.

## 6. Keybind values, modifiers и activation guards

Evidence: `KeybindValue:17–60, 116–122`;
`KeybindSetting:81–109, 117–175, 191–223`.

Codec fields: optional `alt`, `shift`, `control` (все default false) и required
key enum `value`. Constructor argument order: **alt, shift, control, value**.
Три полей и getters названы по Codec mapping, не по порядку случайного call-site.

Bit mask API использует **другой порядок**: `(shift, control, alt)` → биты
`1`, `2`, `4`. Setter overload `173–175` переставляет аргументы при построении
value. Это существенно для правильного будущего input adapter.

Два режима проверки различаются:

| Путь | Поведение |
| --- | --- |
| `isConfiguredKeyAndRequiredModifiersDown()` / `isKeyDown()` | Все требуемые modifiers должны быть нажаты; лишние не запрещены; затем проверяется key |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(key, mask)`, `139–150` | Exact equality каждого configured modifier с mask bit и equality key enum |
| `IOHRRHRIRCOIOORHIRHIICICIOROIR()`, `152–160` | Только required modifiers, без проверки основного key |

Shift и Alt в прочитанном path используют **left** keys `KEY_LSHIFT` и
`KEY_LMENU`; Control — helper `isCtrlKeyDown()`. Не заменять это автоматически
на «любая левая/правая клавиша», не проверив bridge helper.

Activation guard отдельно запрещает disabled owner и некоторые GUI/input
contexts, затем вызывает `isKeyDown()`. Семантика двух context predicates ещё
не раскрыта до конкретных screen classes — названия «любой GUI»/«chat» были бы
догадкой. Setting constructor добавляет instance в global set; `remove()`
удаляет его. Display string выбирает **один** prefix с приоритетом
`CTRL > ALT > SHIFT`, хотя value может хранить несколько modifiers.

## 7. Legacy UHC evidence — не найденный native owner

Два конкретных источника (пути относительно readable source root):

```text
com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java
com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.java
```

- Первый `24–30, 95–117`: для module manager запускается migration, которая
  при object-valued `UHC_OVERLAY` **удаляет** старый root key; его options
  переносятся в `ITEM_CUSTOMIZER / CUSTOM_DROPPED_ITEMS / options`.
  Если legacy `enabled=true`, включаются соответствующие новые parent/child
  objects. Переносятся `selectedItems` и primitive keys с suffix `Scale`.
- Второй `25–43`: legacy `skullScale` превращается в `playerHeadScale`;
  существующие scale keys используются для списка selected Minecraft items.

Это доказанное наличие compatibility/migration logic. Порядок converters,
актуальная Apollo mod-setting routing и rendering после миграции ещё не
прослежены полностью. Поэтому `uhc-overlay` остаётся `UNMATCHED` в автоматическом
native candidate join; migration class **не** выдаётся за `UhcOverlayModule`.
Для `neu` и `sba` аналогичное exact native registration evidence пока не найдено.

## Проверки и оставшаяся граница

- 53 aliases проверены по exact class/member/descriptor declarations всего JAR.
- Link fixtures проверяют descriptor/owner/name mismatches, unmatched rows,
  запрет duplicate IDs, CSV boundaries, input preservation и deterministic output.
- Эти fixtures проверяют инструменты, **не исполняют** original event/config/input
  systems и не являются behavioral regression suite исходного клиента.
- Annotation targets и static callback handles теперь доступны в отдельном
  event-layer evidence; всё ещё нужны argument/data-flow, per-module branches
  и tests соответствующих восстановленных моделей.
