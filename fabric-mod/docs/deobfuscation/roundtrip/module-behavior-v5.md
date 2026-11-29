# Module behavior v5: FPS and Coordinates

Workstream 14 — November 29, 2026.

Result: `PASS_STATIC_WITNESSES`. The bounded offline checker and its 48 self-test groups pass. The deliverable contains source-backed assertions with bytecode witnesses; all six full-behavior completion categories remain open for both modules.

Owned artifacts live in `decompiled/roundtrip-candidates/module-behavior-v5/`. `contract.json` is authoritative for witness identities, statements, settings, typed edges, source references, historical receipts and unresolved rows. `RESULT.md`, `settings-ledger.md`, `completion-matrix.md`, `dependency-edges.json`, and `witness-index.md` are navigation and handoff artifacts.

## Scope and evidence rules

The original archive is pinned to SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The unchanged strict verifier source is pinned to `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. The checker reads 38 selected classes from the archive as inert bytes. It verifies 484 complete method witnesses containing 12,318 instructions, 91 input pins, 132 highlighted instruction sites, 143 source-excerpt references and 141 setting/symbol/color consistency checks. The 63 setting records cover selected native defaults and the two public Apollo holders; they are not a claim that the native option graph is closed.

The extended capture retains 780 methods and 14,717 instructions across those 38 classes. Its initial 31-class capture is also retained. Capture scripts are not replayed. No target code is loaded or executed, no compiler or historical strict oracle is invoked, and no giant whole-archive semantic index is generated.

**Source fact:** reviewed readable-source statement tied to pinned source excerpts and complete original method bytes. **Alias/naming guess:** convenience labels such as NativeBase, Scope or an unnamed context predicate, never a runtime inference. **Static linkage:** original Class/member/bootstrap operands, not observed initialization, subscription or dispatch. **Carried structural equality:** historical MATCH under its recorded structural policy and selected scope. **Completed behavior:** would require closure of the six categories and their external boundaries; it is not asserted here.

## Creation, registration and native defaults

Registry set assembly contains FPS and Coordinates construction; returned set and manager filtering/initialization are static paths, not startup execution.

Instruction sites: `Registry.m01@38`, `Registry.m01@42`, `Registry.m01@170`, `Registry.m01@174`, `Manager.m02@1`. See the owned witness index for exact identities and source lines.

FPS calls NativeBase(false), installs reverseOrder=false, returns ID FPS, attaches a typed HUD at (70,46) TOP_LEFT with size tuple (10,18,22,50,56,62) and a Boolean2ObjectFunction string callback.

Instruction sites: `FPS.m00@1`, `FPS.m00@12`, `FPS.m00@26`, `FPS.m00@30`, `FPS.m01@0`, `FPS.m00@49`. See the owned witness index for exact identities and source lines.

Coordinates calls NativeBase(true), returns COORDINATES, attaches Combined at (10,24) TOP_LEFT, and acquires a biome resource. Constructors create X,Y,Z,C,Biome,Direction; declared child list is X,Y,Z,C,Direction,Biome.

Instruction sites: `Coordinates.m00@1`, `Coordinates.m00@292`, `Coordinates.m00@304`, `Coordinates.m02@24`, `Combined.m00@6`. See the owned witness index for exact identities and source lines.

FPS string callback (Z)Ljava/lang/String; reads bridge$getDebugFPS and formats reverse order; it is not a Consumer event callback. Preview argument alone does not establish a fixed FPS sample.

Instruction sites: `FPS.m03@34`, `FPS.m00@49`. See the owned witness index for exact identities and source lines.

FPS constructor sites establish disabled native default and `reverseOrder=false`. Coordinates defaults are enabled, show-while-typing/text-shadow/background true; border/individual-children/decimal-coordinates false; thickness 0.5 with bounds 0.5..3; background ARGB `0x6F000000`, border ARGB `0x9F000000` (signed -1627389952), mode VERTICAL and copy key KEY_NONE. Shared HUD scale is 1 with bounds 0.25..5. The generated settings ledger lists all 63 selected records and every default/symbol binding PC, including typed-HUD/child/direction/biome settings and Apollo declarations.

Registry allocation/constructor PCs are 38/42 for FPS and 170/174 for Coordinates. Module installation of HUD components is separate from the shared HUD's render subscription sites. Startup execution, module availability, version/feature/provider predicates and all relevant virtual implementations remain open.

## Enabled state, initialization and scope lifecycle

NativeBase caches effective enabled: disabled parent wins, then context/provider eligibility, then present enabled override, then NativeContract configured/default state. Scope activation is a separate transition.

Instruction sites: `NativeBase.m05@21`, `NativeBase.m05@107`, `NativeContract.m01@4`. See the owned witness index for exact identities and source lines.

NativeBase initialization advances INITIALIZED, OPTIONS_INITIALIZED and (for nonempty children) CHILDREN_INITIALIZED; initializes option state, keybind hooks and child resources. Constructor stage is CONSTRUCTOR.

Instruction sites: `NativeBase.m00@80`, `NativeBase.m07@5`, `NativeBase.m65@0`, `NativeBase.m63@0`, `NativeBase.m61@0`. See the owned witness index for exact identities and source lines.

Scope changes active state only when requested enabled, local condition and ancestor scope permit it; activation starts resources, subscribes callbacks, runs enable and one-time hooks; deactivation stops resources and unregisters callbacks, with child propagation.

Instruction sites: `Scope.m03@73`, `Scope.m03@80`, `Scope.m07@86`, `Scope.m08@67`. See the owned witness index for exact identities and source lines.

The lifecycle-stage synthetic helper selectors were corrected against original operands during assembly: NativeBase.m65 refers to INITIALIZED, m63 to OPTIONS_INITIALIZED, and m61 to CHILDREN_INITIALIZED. The initial failed assembly is retained. Local enable/disable/listener/child paths are reviewed; full reset, close, resource cleanup and actual dispatch execution remain open.

## Render, input and value providers

HudRenderer <clinit> contains two event Class/Consumer bindings to the same static render callback. Neither FPS nor Coordinates adds direct render-event bindings here. Linkage, registration execution and actual dispatch remain open.

Instruction sites: `HudRenderer.m33@5`, `HudRenderer.m33@0`, `HudRenderer.m24@9`. See the owned witness index for exact identities and source lines.

Shared render callback checks debug/context/editor/world/replay state, enabled modules and children, component/event-layer predicates; paint helper orders push, scale, position from event dimensions, component paint, pop. No exception-safe pop is inferred.

Instruction sites: `HudRenderer.m24@9`, `HudRenderer.m31@1`, `HudRenderer.m25@14`, `HudRenderer.m25@23`, `HudRenderer.m25@61`. See the owned witness index for exact identities and source lines.

Combined rejects individual mode and disallowed chat visibility, then accepts any enabled child; when no child is enabled it writes dimensions (0,0). ChildPaint requires individual mode and allowed chat visibility. Shared HUD/module gates still apply.

Instruction sites: `Combined.m03@13`, `Combined.m03@1`, `ChildPaint.m01@32`. See the owned witness index for exact identities and source lines.

Display X/Z use player positions, display Y uses bounding-box minY, C is unculled/maximum renderer counts. Combined yaw reads render-view entity with player fallback; individual Direction uses player yaw. Preview constants are fixtures, not observed game values.

Instruction sites: `Combined.m01@64`, `Combined.m01@126`, `Coordinates.m16@24`, `Coordinates.m18@9`, `DirectionChild.m11@3`. See the owned witness index for exact identities and source lines.

Decimal display is Java (int)(d*100.0)/100.0 then String.valueOf; integer helper casts and conditionally subtracts one. Do not generalize to mathematical floor for extreme/nonfinite inputs. Yaw wraps then indexes eight compass directions after offset/remainder/division.

Instruction sites: `Coordinates.m06@18`, `Coordinates.m06@25`, `MathHelper.m05@1`, `Coordinates.m07@68`, `MathHelper.m09@3`. See the owned witness index for exact identities and source lines.

copyCoords defaults KEY_NONE, installs a Runnable after two key flags; callback returns on an unnamed context predicate or absent world helper. Copies position X/Y/Z with Java int casts using X: %s Y: %s Z: %s and emits a success notification. Platform clipboard and input delivery remain unresolved.

Instruction sites: `Coordinates.m00@175`, `Coordinates.m03@5`, `Coordinates.m11@48`, `Coordinates.m11@40`, `Coordinates.m11@85`. See the owned witness index for exact identities and source lines.

No module-specific tick execution is established by this selected contract. The biome resource's local declaration and captured methods do not establish external resource/provider updates or live event delivery. The copy callback is a Runnable; the FPS string supplier is a Boolean2ObjectFunction, separate from event Consumers. Complete bootstrap operands and original callback method descriptors are retained where invokedynamic occurs.

## Configuration, recording and server overrides

NativeBase loads/saves priority-ordered configurable resources. Manager migrates before module load, defaults absent root version to zero, catches per-module exceptions and records LOADED_CONFIG; changed migration triggers force-save. Outer load completion covers parents/children even when no file exists. close requests save.

Instruction sites: `Manager.m10@2`, `Manager.m10@162`, `Manager.m12@1`, `NativeBase.m29@9`, `NativeBase.m28@2`, `Store.m04@8`. See the owned witness index for exact identities and source lines.

SettingValue.get reads an optional effective override with backing value fallback. Serialization and isDefault compare the backing value against getDefaultValue, while missing/null load and reset pass the default into the setter. Codec and generated serializer callback behavior remains outside the closed contract.

Instruction sites: `SettingValue.m26@22`, `SettingValue.m29@41`, `SettingValue.m30@27`, `SettingValue.m33@2`, `SettingValue.m34@1`. See the owned witness index for exact identities and source lines.

NativeBase setting listener records a serialized module snapshot plus version into the recording map only behind eligibility/client/isRecording guards. Input/action hook records module ID, setting ID and two flags. Store has a separate unnamed-context write suppression branch with an explicit store exception. These recording hooks are distinct from disk save and SERVER overrides; replay application is unresolved.

Instruction sites: `NativeBase.m09@26`, `NativeBase.m09@46`, `NativeBase.m09@69`, `NativeBase.m10@21`, `Store.m06@24`. See the owned witness index for exact identities and source lines.

Disk HUD x/y are raw floats; absent/null x/y load as zero and absent/unrecognized position falls back to constructor anchor. Metadata export uses x/y multiplied by two. Scale is an independently persisted option.

Instruction sites: `HudRenderer.m20@16`, `HudRenderer.m21@10`, `HudRenderer.m22@42`. See the owned witness index for exact identities and source lines.

Selected migration adds missing bracketColor from nonnull options.labelColor for CoordinateChild, otherwise options.textColor for a native module with typed HUD. Existing bracketColor wins; getAsJsonObject is retained rather than generalized to arbitrary JSON values. Full version chain remains open.

Instruction sites: `BracketMigration.m01@23`, `BracketMigration.m01@117`, `BracketMigration.m01@49`, `BracketMigration.m01@19`. See the owned witness index for exact identities and source lines.

Apollo module selection compares UPPER_UNDERSCORE to LOWER_HYPHEN; setting IDs map LOWER_CAMEL to LOWER_HYPHEN. Native key copyCoords/mode and child settings are not automatically exported option declarations; the two holders define the exact reviewed public path set.

Instruction sites: `ApolloAdapter.m25@1`, `ApolloAdapter.m20@0`, `SettingValue.m11@11`, `ApolloFps.m01@142`. See the owned witness index for exact identities and source lines.

Incoming enabled options route to SERVER enabled override; other options traverse children/settings, skip the explicit exclusion predicate, clear SERVER on null, otherwise parse to Optional and apply only if present. This is an inbound local path, not a proven network transaction.

Instruction sites: `ApolloAdapter.m12@19`, `ApolloAdapter.m14@11`, `ApolloAdapter.m14@39`, `ApolloAdapter.m20@16`. See the owned witness index for exact identities and source lines.

EnabledOverride saves prior configured state on first override, chooses effective map entry, calls setEnabled for active override, restores saved state when cleared, then updates module and child enabled state. Enum-map priority and external predicates are not runtime-proven. An override can touch configured enabled state.

Instruction sites: `EnabledOverride.m01@314`, `EnabledOverride.m01@177`, `EnabledOverride.m02@1`. See the owned witness index for exact identities and source lines.

Outbound status requires nonnull world/client/module ID/option container, connection eligibility, an unnamed context gate and a declared status option. wrapValue ClassCastException is logged; successful local construction sends ConfigurableSettings for mod_setting. Full status export filters defaults and unsupported settings. Transport/async option loading remain open.

Instruction sites: `ApolloBroadcast.m03@124`, `ApolloBroadcast.m03@200`, `ApolloBroadcast.m04@1`, `ApolloBroadcast.m12@3`. See the owned witness index for exact identities and source lines.

## Typed dependency routes

These are reviewed static edges with exact instruction sites, not a runtime execution trace. `dependency-edges.json` preserves the full source references and instruction objects.

| Edge | Type | From → to | Selected sites |
|---|---|---|---|
| `registry-fps` | `constructs` | Registry → FPS | `Registry.m01@42` |
| `registry-coordinates` | `constructs` | Registry → Coordinates | `Registry.m01@174` |
| `fps-base` | `inherits` | FPS → NativeBase | `FPS.m00@2` |
| `fps-hud` | `attaches` | FPS → TypedHud | `FPS.m00@23` |
| `coordinates-base` | `inherits` | Coordinates → NativeBase | `Coordinates.m00@2` |
| `coordinates-hud` | `attaches` | Coordinates → Combined | `Coordinates.m00@315` |
| `coordinate-child-creation` | `constructs` | Coordinates → CoordinateChild/BiomeChild/DirectionChild | `Coordinates.m00@220`, `Coordinates.m00@292`, `Coordinates.m00@304` |
| `biome-resource` | `declaresResource` | Coordinates → BiomeResource | `Coordinates.m00@7`, `NativeBase.m22@1` |
| `hud-render-subscriptions` | `registersCallback` | HudRenderer → EventBus | `HudRenderer.m33@5`, `HudRenderer.m33@10` |
| `scope-subscriptions` | `registersCallback` | Scope → EventBus | `Scope.m07@83`, `Scope.m08@67` |
| `effective-state` | `guards` | NativeBase → FPS/Coordinates/children | `NativeBase.m05@21` |
| `scope-lifecycle` | `transitions` | EnabledContract → Scope | `EnabledContract.m06@378` |
| `combined-mode-gate` | `guards` | Combined → Coordinates combined paint | `Combined.m03@13` |
| `child-mode-gate` | `guards` | ChildPaint → Coordinates individual paint | `ChildPaint.m01@32` |
| `render-providers` | `readsProvider` | FPS/Combined/DirectionChild → Minecraft bridges | `FPS.m03@34`, `Combined.m01@64`, `DirectionChild.m11@3` |
| `copy-input-gate` | `guards` | Keybind/Coordinates → clipboard callback | `Coordinates.m11@12`, `Keybind.m18@1` |
| `config-resources` | `persists` | NativeBase → priority-ordered configurable resources | `NativeBase.m28@2`, `NativeBase.m29@9` |
| `recording-snapshots` | `persists` | NativeBase → recording map/action recorder | `NativeBase.m09@26`, `NativeBase.m10@21` |
| `config-store` | `persists` | Manager → Store | `Manager.m07@46`, `Manager.m12@1` |
| `config-migration` | `migrates` | Manager/Migration → BracketMigration | `Manager.m10@2`, `BracketMigration.m01@49` |
| `hud-config` | `persists` | HudRenderer → JSON HUD layout | `HudRenderer.m20@16`, `HudRenderer.m21@10` |
| `server-setting-override` | `overrides` | ApolloAdapter → setting/child SERVER overrides | `ApolloAdapter.m14@11` |
| `server-enabled-override` | `overrides` | ApolloAdapter → EnabledOverride | `ApolloAdapter.m12@19`, `EnabledOverride.m01@314` |
| `status-broadcast` | `broadcasts` | ApolloBroadcast → ConfigurableSettings sendPacket boundary | `ApolloBroadcast.m03@200` |

## Completion matrix

Each cell concerns behavior completion, separately from successful checking of selected static evidence.

| Category | FPS | Coordinates | Remaining closure |
|---|---|---|---|
| Actual registration, creation and feature/version/server gates | OPEN | OPEN | `startup-registration`, `external-providers` |
| Native state/defaults, options and Apollo absences | OPEN | OPEN | `full-native-option-closure`, `external-providers` |
| Enable/disable/reset/close/listeners/cleanup/children | OPEN | OPEN | `lifecycle-reset-close`, `dispatch-bootstrap` |
| Render/tick/input/network sites, targets and guards | OPEN | OPEN | `dispatch-bootstrap`, `input-delivery`, `network-transport`, `numeric-formatting-pixels` |
| Read/write/migration and user/server/replay distinctions | OPEN | OPEN | `config-migration-chain`, `lifecycle-reset-close`, `network-transport` |
| Bytecode checks of ambiguous/decompiler regions | OPEN | OPEN | `source-ambiguity`, `structural-vs-behavior`, `numeric-formatting-pixels` |

The complete machine-readable rows and witness links are in contract.json; `completion-matrix.md` expands all 11 unresolved boundaries. Selected bytecode agreement disambiguates captured operations without proving every decompiler region, unsupported attribute's semantics, virtual target, full migration chain or runtime reachability.

## Historical structural evidence: carried, never replayed

FPS has a carried adapted selected scope of 1/1 MATCH from `adapted/previous-2.json`, profile `previous-2` / historical `previous-seven` scope. The preserved narrow report's SHA-256 is `c3f452d758359f30682d23189ee232a1e3473596da5411475d648429d096a091`. This supersedes the earlier frame-only mismatch as the latest carried adapted structural observation; it adds no new match identity. The original class SHA-256 is `592ae2bb2c161e73eb61b13353e02e08ee980d104a3ab1ae13b774adcc3cdb61`; adapted class SHA-256 is `9fabe4069ff681730ced3cf4c8511d78b6d296fad3da5a0c072f20ecb352bd7a`.

Coordinates has a carried adapted selected scope of 3/3 MATCH in `adapted/coordinates.json`, SHA-256 `a0f416b0c633ee16ccd0ab402707572d74f91086ed8472c457634d6a59fa8a4b`. Nine other Coordinates classes remain outside that historical selected closure. This workstream's byte parsing does not turn those classes into compiled source matches.

The preserved report copies, source-report pins, result identities and no-replay flags are in `evidence/historical/` and `evidence/no-replay-receipts.json`. The carried adapted-class index is input-pinned. FPS's old full-report path/hash is retained in the narrow report as provenance only; ignored build outputs and original/adapted class bytes were not copied into this bundle. Neither original archive identity, carried structural scope nor selected static witnesses establishes whole-client or runtime parity.

**New ordinary MATCH identities: `[]`. New adapted MATCH identities: `[]`.** No compiler scope was emitted or compared, so there are no new selected compiler/oracle failures to omit. The failed owned contract assembly is recorded separately.

## Offline checker and validation

`audit.py` uses only the Python standard library. With a local CPython available, run from the repository root:

```text
<python> -B decompiled/roundtrip-candidates/module-behavior-v5/audit.py check --root . --contract decompiled/roundtrip-candidates/module-behavior-v5/contract.json
<python> -B decompiled/roundtrip-candidates/module-behavior-v5/audit.py self-test --root . --contract decompiled/roundtrip-candidates/module-behavior-v5/contract.json
```

Measured interpreter: CPython 3.12.13, executable SHA-256 `88b9e780cfdc38597c7f53e20f7165262befa28d9a5e9470360d349e172ecf37`. `measure.py` retained every new assembly/check/self-test attempt and its exit code, script/contract identities, stdout and stderr. Latest acceptance is `check-2` exit 0 and `self-test-2` exit 0 against the final contract/checker hashes. Earlier passing runs remain historical to their earlier hashes. Assemble attempts: 1 exited 1, 2 and 3 exited 0. No earlier experiment was replayed merely to recover output. Capture invocation summaries are labeled as session-history provenance because raw capture stdout/exit receipts were not retained.

The 48 test groups include 40 rejection controls, three parser fixtures, the selected-evidence positive check, and four source-derived model groups. Negative controls include actual in-memory class opcode mutation and constant-pool operand mutation preserving method Code bytes/hash; changed PCs/opcodes/branches/bootstrap/metadata; missing methods/bindings; altered source excerpts/defaults/ARGB packing; inflated carried match counts; and runtime/completion promotion. The models cover 24 effective-enabled combinations, 512 combined-gate combinations, eight child-gate combinations and nine cast/negative-coordinate examples. They check explicit models, not execution or equivalence of target code.

The parser/checker bounds include 48 classes, 2 MiB/class, 2,400 members per field/method collection, 4,096 witnesses, 25,000 witness instructions, 160 pins and 12 MiB/JSON. Selected original class hashes, class headers, complete instruction lists, resolved operands, branch targets, Code hashes, method/Code attribute hashes, exception tables and required bootstraps are checked. Unknown attribute payloads are hash-retained rather than interpreted. This is not a JVM verifier, type-flow analysis, decompiler, general CFG proof or runtime interpreter. Source statement meaning and dependency-edge interpretation remain reviewed assertions; the checker validates their exact bindings, not arbitrary natural-language semantics. Run both check and self-test: the acceptance check validates all input pins; the self-test focuses on its fixtures and controls.

## Integrity and handoff

`protected-hashes.json` records unchanged before/after hashes for both explicitly protected inputs and final agreement for every contract input pin. The workstream writes only its new candidate directory and this uniquely named document. It makes no source changes in FPS, Coordinates, HUD, lifecycle or input scopes, no shared-tool or sealed-evidence edits, and no Git operations or subagent calls.

`inventory.json` is the terminal write and enumerates every durable file in the owned candidate directory plus this document, excluding only itself, with repository-relative paths, sizes and SHA-256 hashes. RESULT.md is included. The inventory SHA-256 is emitted after sealing and returned in the final handoff instead of embedding a self-referential checksum. No background writer remains.
