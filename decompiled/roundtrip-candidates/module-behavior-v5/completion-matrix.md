# Six-category completion matrix

The workstream deliverable is a checked static contract and explicit open-boundary review. Neither module is declared behavior-complete. Every row remains `STATIC_PARTIAL_RUNTIME_OPEN`.

| Category | FPS complete | Coordinates complete | Selected witnesses | Open rows |
|---|---|---|---|---|
| creation: Actual registration, creation and feature/version/server gates | false | false | `Registry.m01`, `Manager.m02`, `FPS.m00`, `Coordinates.m00` | `startup-registration`, `external-providers` |
| state: Native state/defaults, options and Apollo absences | false | false | `FPS.m00`, `Coordinates.m00`, `TypedHud.m02`, `ApolloFps.m01`, `ApolloCoordinates.m01` | `full-native-option-closure`, `external-providers` |
| lifecycle: Enable/disable/reset/close/listeners/cleanup/children | false | false | `NativeBase.m05`, `NativeBase.m07`, `EnabledContract.m06`, `Scope.m07`, `Scope.m08`, `Manager.m12` | `lifecycle-reset-close`, `dispatch-bootstrap` |
| callbacks: Render/tick/input/network sites, targets and guards | false | false | `HudRenderer.m33`, `HudRenderer.m24`, `HudRenderer.m25`, `Combined.m03`, `ChildPaint.m01`, `Coordinates.m11`, `ApolloAdapter.m14`, `ApolloBroadcast.m03` | `dispatch-bootstrap`, `input-delivery`, `network-transport`, `numeric-formatting-pixels` |
| persistence: Read/write/migration and user/server/replay distinctions | false | false | `Manager.m10`, `Store.m06`, `BracketMigration.m01`, `HudRenderer.m21`, `EnabledOverride.m01`, `NativeBase.m09`, `NativeBase.m10`, `SettingValue.m29` | `config-migration-chain`, `lifecycle-reset-close`, `network-transport` |
| ambiguity: Bytecode checks of ambiguous/decompiler regions | false | false | `Combined.m04`, `Coordinates.m06`, `MathHelper.m05`, `EnabledOverride.m01`, `BracketMigration.m01` | `source-ambiguity`, `structural-vs-behavior`, `numeric-formatting-pixels` |

## Open boundaries

### startup-registration

Status: `OPEN`; modules: Both. Actual singleton/class initialization, registry invocation, feature/version/server availability and active runtime module set remain unobserved.

### dispatch-bootstrap

Status: `OPEN`; modules: Both. Static Class/lambda bindings do not establish lambda linkage, event production, thread order, live subscription/dispatch, reflection or virtual target selection.

### external-providers

Status: `OPEN`; modules: Both. Minecraft bridge implementations, context predicates, renderer/GL state, fonts, biome/resource provider lifecycle and platform behavior remain external.

### full-native-option-closure

Status: `OPEN`; modules: Both. Captured classes are not a closed native option/resource graph. Anonymous typed-HUD factories, child painter subclasses, global HUD settings and absent Apollo paths require separate closure.

### lifecycle-reset-close

Status: `OPEN`; modules: Both. Selected enable/disable/subscription propagation and save-on-close are source paths; complete reset/close/cleanup behavior and all delegated resource implementations are not proven.

### config-migration-chain

Status: `OPEN`; modules: Both. Manager ordering and one bracket-color migration are captured; every version transform, malformed JSON outcome, nested dynamic resource serializer and user/server/replay interaction are not closed.

### input-delivery

Status: `OPEN`; modules: Coordinates. Copy callback is pinned but complete native input dispatcher, modifier/platform mapping, clipboard write and notification delivery are not executed or proven.

### network-transport

Status: `OPEN`; modules: Both. Inbound/outbound adapter branches and option declarations stop at Apollo/container/codec/connection calls; serialization, transport, remote application, ordering and replay interactions remain open.

### numeric-formatting-pixels

Status: `OPEN`; modules: Both. Models do not establish Java String/locale behavior, floating point formatting, font metrics, draw order under all contexts or pixel output.

### source-ambiguity

Status: `OPEN`; modules: Both. Readable aliases are editorial labels. Captured whole-method bytes disambiguate selected statements but do not solve all malformed decompilation, unknown attribute semantics, stack-map verification or JVM type-flow.

### structural-vs-behavior

Status: `OPEN`; modules: Both. Carried adapted matches prove only the historical selected structural policy: FPS 1 class, Coordinates 3 classes; nine other Coordinates classes were outside that historical closure. No runtime or whole-client parity.
