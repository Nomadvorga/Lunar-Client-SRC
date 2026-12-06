# Worker 2: Inventory/Pack runtime and legacy portable bridges

Source handoff, 2026-12-06. Implementation and scoped static review are complete
within this worker's ownership. Compilation, mixin application, live behavior,
framebuffer captures and comparison with the original runtime remain coordinator
validation. No Gradle command, build, test suite or client was run by this worker;
no commit or push was made.

## Ownership and integration

The worker supplied the six base classes under
`src/client/java/dev/renderhud/inventorypack/`, the legacy adapters under
`src/client/java/dev/renderhud/deobfuscated/legacy/`, manifest wiring and legacy
mixin configuration. Inventory, Pack, shared drawing primitives and the evidence
harness also contain other contributors' work; directory membership does not
assign this worker authorship of those files.

The manifest preserves the old client entrypoint and installs
`InventoryPackClient` and `DeobfuscatedModulesClient`, together with the existing
and new mixin configurations. The coordinator's startup already installs
`LegacyModules` immediately after `AdditionalHudModules`. The registry dispatcher
already ticks every bridge, renders enabled bridges and dispatches disconnects.
Keep ticking disabled bridges: the `fps` bridge owns shared observations even
when the FPS HUD is disabled.

`LegacyModules.replaces(id)` compares the installed bridge identity with the
shared registry. It is independent of enabled state. Every replaced old
render/tick/input consumer must remain suppressed while that predicate is true,
including after the portable module is disabled. The coordinator owns subsequent
edits to `RenderHudClient`, `LunarModsScreen`, old dedicated module paths and
`dev/renderhud/client/mixin/`; the final worker review only read those files.
The authorized duplicate-render follow-up below extends worker ownership only to
`CrosshairInGameHudMixin.java` within that old mixin directory.
All9 installation and the broad old render/tick/crosshair/Zoom guards were
reported handled by the coordinator; no duplicate installation was added.

There is one Armor registry/browser ID, `armor-status`, matching
`SOURCE-CATALOG`. `armorstatus` is accepted only by the ownership predicate.
Legacy registers no Keystrokes bridge. Its retained accessor delegates directly
to `KeystrokesBridge.instance().module()`.
The coordinator's expected runtime receipt remains 85 top-level owners plus 14
known children. The hooks below register no additional module or child owner.

## Runtime and persistence

`InventoryPackRuntime` constructs one client-lifetime runtime, initializes the
accepted portable owners before profile application and native hooks, uses
`inventoryHost.environment(false, false)`, and shares Pack migrations. Inventory
trait nodes get independent native fastutil stores. Key identities remain stable
for the client lifetime and use `InventoryNativeInput` for original-key/GLFW
translation. The settings screen is available through the **I** binding.

The enclosing file is `config/renderhud-inventory-pack.json`, schema `1`, portable
profile version `26`. The recovered version is ordinal `28` for Minecraft
`1.21.4`, taken from `decompiled/genesis/versions.conf`; it is not derived from a
semantic-version comparison. Unknown profiles and enclosing fields survive
snapshots. Writes use a staging file and atomic replacement where supported.
Changes are debounced, direct mutations are periodically snapshotted, disk I/O
failures retry, and disconnect/shutdown flush changed state. Unreadable,
unsupported, failed portable decode or failed serialization disables writes for
the session, preserving the existing disk file. Both explicit encoder exceptions
and portable errors returned alongside partial output reject the snapshot.

JOIN/DISCONNECT drive portable server lifecycle. Decoded `getBrand()` changes
are observed without replacing Minecraft's brand payload receiver. Inventory
events and Pack criteria use the current handler/server state. Rewind/Apollo
services are explicitly unavailable.

Legacy configuration uses the shared registry's
`config/renderhud-portable/<id>.json` files. Private Clock, CPS, Momentum and Zoom
options have explicit codecs/actions; F3 and Crosshair preserve their child
graphs. TimeChanger key/time-passage changes and Lighting key/confirmation changes
are saved with a one-second retry interval. Each gets an independent shutdown
flush attempt; camera/gamma cleanup still runs after a save failure.

## Registered legacy owners

| Bridge implementation | Registry IDs | Portable responsibility |
| --- | --- | --- |
| `LegacyHudModules` | `fps`, `clock`, `memory`, `day-counter`, `playtime`, `cps`, `combo`, `reach-display`, `momentum`, `ping`, `server-address` | Values, caches, formatting, click/attack/status transitions, velocity, latency sampling, server icon lifecycle and HUD layout |
| `LegacyCameraModules` | `time-changer`, `zoom`, `lighting` | Time/key/sky policy, real Zoom binding/interpolation/scroll, gamma/fullbright and shader confirmation lifecycle |
| `LegacyDisplayModules` | `coordinates`, `direction-hud`, `armor-status`, `cooldowns`, `crosshair` | Multi-child/source layouts, all four compass styles, equipment/durability, typed timers/rings, three generated crosshair children |
| `LegacyDebugBridge` | `f3-display` | F3 child graph, native debug values, target properties/tags, profiler pie and available chart inputs |

These 20 bridges call the accepted `dev.lunarmodules` implementations. Native
adapters supply observations and primitives; they do not reconstruct source HUD
values or substitute settings-only implementations. Momentum renders from actual
current/previous player positions.

## Non-obvious callback dependencies

| Native route | Required interaction |
| --- | --- |
| Old `LocalHudClientRuntime` input/tick/attack/damage paths | Its CPS, Combo, Reach, Ping and server-icon consumers use the ownership predicate. The separate old `onEntityDamage` route must not also feed portable Combo/Reach. Portable confirmation consumes `EntityStatusS2CPacket` status `2` through the new TAIL mixin. |
| `AttackEntityCallback` | Legacy records Reach's pre-attack phase on the client and returns `PASS`. A later status packet supplies confirmation. Combo's stable wrappers preserve entity identity until removal/disconnect. Neither callback manufactures a confirmed hit. |
| Shared primary player nametag host | `InterfaceNameHooks.compose()` calls `lines = LegacyNametagHooks.decorate(player, lines)` after cancellation checks and LevelHead, only for the primary player-name label. It calls the actual `PING.nametag.onNametag` using the same native network provider as Ping sampling. Existing `Text` references, styles, translations and main-name identity survive unchanged; only inserted source rich runs become new native components. Source policy controls above/below order, local spike formatting and NPC/obfuscated-name exclusion. |
| `LegacyReachHighlightMixin` | The legacy configuration injects at `LivingEntityRenderer.getMixColor` return. `LegacyPlayerRenderHooks.mixColor` resolves the actual player from `PlayerEntityRenderState.id` and calls `REACH.renderPlayerHighlight` with native local-player/crosshair/team/profile observations. The callback blends source ARGB into native RGB using highlight alpha as coverage and retains native alpha; vanilla then applies visibility alpha. This base-model composition is adapter policy, with no extra feature/armor pass or original GPU equivalence claim. |
| `LegacyKeyboardMixin`, `LegacyMouseMixin` | New HEAD observers dispatch original key identities, mouse buttons and press/release; repeats/unmapped `KEY_NONE` are ignored. Do not route the old CPS counter into the replacement as well. |
| Shared timer | The disabled-capable `fps` bridge delivers one wall-time event per second to Clock/Combo/Reach/Ping, without catch-up bursts. The unavailable original `C_04595` dispatcher cadence is unverified. |
| Existing Zoom mixins | `GameRenderer.getFov` calls the source adapter only for `changingFov=true`; the hand pass must not advance it again. Scroll cancellation follows the source decision; native mouse deltas use the raw source sensitivity setting as adapter policy. Disable/disconnect releases the binding while effective enablement still permits release, then clears requested/applied state and restores smooth camera. |
| Existing TimeChanger mixins | Client `World.getTimeOfDay`, horizon and Overworld fog delegate to the source adapter. The world guard must preserve integrated-server time; native immediate/smoothed time setters share one implementation. Version-28 disable leaves the last local time until vanilla advances/updates it. |
| Existing Lighting lightmap redirect | Ordinal `1` of `SimpleOption.getValue()` returns the source override as a `Double`; null exposes the underlying gamma. Installed ownership suppresses old Lighting even when the replacement is disabled. Shader confirmation handles escape and external screen removal; a failed disable request turns Lighting off. |
| Existing Crosshair mixin | Delegate drawing and `denyVanillaCrosshair()` to the portable owner. Guard both the vanilla texture and F3 axes draw calls with the same crosshair decision, preserving the attack indicator's separate calls. |
| Existing F3 debug mixin plus new pie/chart mixins | Suppress vanilla text, pie and histogram paint only when `LegacyDebugBridge.replacesVanilla()` is true. `shouldShowRenderingChart` must honor source pie demand so vanilla collects the profiler result. `LegacyPieChartAccess` reads that result/path; `LegacyPieChartMixin` and `LegacyDebugChartMixin` suppress paint without changing profiler or chart sample collection. Merely cancelling vanilla text does not enable profiler collection. |

`deobfuscated.legacy.mixins.json` registers eight classes: keyboard, mouse,
entity-status, WorldRenderer count access, PieChart access and PieChart render
cancellation, DebugChart render cancellation, plus Reach player-model tint.
All eight source files live under `deobfuscated/legacy/mixin/`, with Java/config
package `dev.renderhud.deobfuscated.legacy.mixin`; ordinary adapters and helpers
remain in `dev.renderhud.deobfuscated.legacy` outside that reserved mixin package.
They use the shared refmap and `defaultRequire: 1`. Target
declarations alone do not prove mixin application in development or production.

The nametag helper returns the same list on a source-policy no-op and a new list
on insertion, leaving its input list untouched. Opaque identity-mapped portable
placeholders preserve every original native component while the source chooses
insertion order; there is no native-to-plain-text round trip. Both the parent
Ping owner and its nametag child must be enabled. The helper's Hypixel UUID-v1
exception, shared with Reach, uses the parsed native target hostname, not an
unavailable Apollo server-identity service. The coordinator has connected this
helper to the shared host. Populated multiplayer behavior remains an explicit
evidence blocker because the local fixture has no remote server or second player.

## Duplicate-render follow-up

The authorized follow-up changes only `CrosshairInGameHudMixin.java`, adds
`LegacyDebugChartMixin.java` and its legacy configuration entry, and updates this
handoff. Source is stable for coordinator validation; no Gradle, compilation,
client execution or production transformation was performed by this worker.

Read-only `javap -p -s -c` against the pinned mapped Minecraft artifact confirmed
these exact selectors and invocation descriptors:

| Boundary | Exact descriptor |
| --- | --- |
| Crosshair method selector | `renderCrosshair(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V` |
| F3 axes invocation | `Lcom/mojang/blaze3d/systems/RenderSystem;renderCrosshair(I)V` |
| DebugChart method selector | `render(Lnet/minecraft/client/gui/DrawContext;II)V` |

The new crosshair condition wraps only the static F3 axes invocation and mirrors
the existing texture-denial predicate, including the fallback when no legacy
owner is installed. Its enclosing Minecraft method remains remapped; only the
stable Blaze3D invocation uses `@At(remap = false)`. Matrix push/pop and the
separate attack-indicator draws continue through their original paths.

`RenderingChart`, `TickChart`, `PacketSizeChart` and `PingChart` all inherit the
declared `DebugChart.render` method; the pinned `DebugHud.render` bytecode calls
that inherited method through each concrete chart owner. The new HEAD injection
cancels only this painter, using exactly `LegacyDebugBridge.replacesVanilla()` as
its suppression predicate. No child demand or chart visibility flags gate the
decision. Disabled or absent portable F3 restores vanilla chart rendering.
Sample logs, collectors, native chart toggles, profiler demand and profiler result
access are unchanged. The existing `renderhud.refmap.json` configuration and
`defaultRequire: 1` remain in place; production mixin application is coordinator
validation.

The added native transformation target is
`net.minecraft.client.gui.hud.debug.DebugChart`, alongside the existing
`InGameHud` target. Follow-up static checks passed: four-file whitespace/conflict
scan, scoped `git diff --check`, legacy JSON parsing, eight configured source
entries, a single chart registration and both retained refmap declarations.

## Startup mixin-package correction

The coordinator's first real-client launch exposed `IllegalClassLoadError` for
`LegacyModules`: the previous config reserved the entire ordinary runtime package
`dev.renderhud.deobfuscated.legacy` as a mixin package. The coordinator reports
that the preceding production all-target probe passed 155 classes, but it did
not load these runtime helpers and therefore did not detect this package error.

All eight registered legacy mixin/accessor sources are now physically moved into
`src/client/java/dev/renderhud/deobfuscated/legacy/mixin/`, and the config package
is narrowed to `dev.renderhud.deobfuscated.legacy.mixin`. Their targets, injection
descriptors, accessors and suppression predicates are unchanged. Explicit imports
connect the moved mixins to public runtime helpers in the parent package.
Accessor callers in `LegacyDebugBridge`, `LegacyEvidence` and `LegacyEditorDebug`
import the relocated interfaces; the editor adapter has import-only changes.

The shared refmap filename stays `renderhud.refmap.json`. The coordinator's next
compilation/repackaging must regenerate its entries under the relocated mixin
class names and package the new classes/config; an earlier JAR does not contain
this source correction. This worker did not edit generated class/refmap files,
run Gradle, compile, launch the client or repeat the production transformation.
The separate `InventorySettingsLabels.options` startup error remains owned by
the coordinator.

Relocation static checks passed: all eight config entries resolve to physical
sources in the new package, all eight old source paths are absent, ordinary
runtime sources remain outside the reserved package, no old fully qualified
mixin/accessor references remain in source or tools, and no mixin config reserves
the parent runtime package. JSON/refmap/required-injector checks, touched-file
whitespace/conflict scans and scoped `git diff --check` also passed. Runtime
startup after repackaging remains coordinator validation.

## Opt-in behavior evidence

`LegacyModules.install()` registers `LegacyEvidence` only when the shared harness
is enabled by `-Drenderhud.moduleEvidence=true` or
`-Drenderhud.inventoryPackEvidence=true`. The existing harness owns launch,
dedicated integrated-world creation, server fixtures, settling and real
`ScreenshotRecorder` captures. Use a disposable evidence configuration directory:
the shared settings contributors can persist their deliberate fixture changes.
`renderhud.evidence.output` selects the artifact directory; an existing
`result.json` is refused by the harness. Optional
`renderhud.evidence.artifactSha256` pins the loaded packaged artifact.

There are 28 legacy scenes, including cleanup. Every registered ID has a labeled
behavior scene, followed by a group scene covering the complete ID list:

| Scene(s) | Assertions / provenance |
| --- | --- |
| `700`–`710` scalar scenes | Actual source text/cache/native data for FPS, Clock, Memory, Day Counter and Playtime; CPS uses explicitly injected native-adapter mouse callbacks. Momentum holds the normal forward movement binding in the server-seeded world and requires nonzero velocity text. |
| Scalar empty-state scenes | Combo and Reach require zero/unconfirmed state; Ping requires no remote server and unknown latency; Server Address requires a completed source render with no draws in the local world. No remote value is injected. |
| `711` Coordinates and four `712` Direction scenes | Actual player/minY/biome text, source native bounds, and text or real compass texture calls for every style. |
| `713` Armor | Server commands reseed damaged equipment; source elements must retain the real diamond helmet identity/damage `50`, and native item draws must occur. |
| `714` Cooldowns | Two explicitly synthetic typed local entries use real native item draws, source ring geometry and nonexpired timer text. No Apollo message is claimed. |
| `715` Crosshair / `716` F3 | Real normal generated texture and vanilla-denial decision; native game version/player rows and a populated vanilla profiler result. |
| `717` TimeChanger | Actual client getter returns `18000` while the integrated server remains at `6000`. |
| `718`–`719` Lighting | Installed native gamma layer returns `100`, then null after disable; underlying `GameOptions` gamma is unchanged and replacement ownership remains installed. |
| `720`–`722` Zoom | Actual source `KEY_C` binding, observed native FOV divisor `4`, scroll transition to `6`, then disabled binding/applied-state release, normal native FOV and restored smooth-camera state. Input injection is explicit. |
| `729` group | All available legacy HUDs on one actual world frame, with native camera/world/lightmap consumers observed. Layout scales for the GUI viewport and assertions require each available HUD's recorded bounds to fit the viewport. Empty Server Address and nonvisual camera owners are treated explicitly. |
| `799` cleanup | Reload captured legacy preferences, restore active unrelated modules, cooldown entries, debug visibility, yaw/pitch and perspective. Only unrelated modules that were active are disabled once for isolation; already-disabled unrelated modules receive no setter calls. |

`LegacyCanvas` records native text, quad, texture and item calls and their
transformed GUI bounds. A frame receipt is published only after the source
painter returns and the native canvas flushes successfully. Readiness requires
at least two fresh completed frames. Camera receipts come from the installed
legacy FOV/time/gamma adapter calls. These receipts support state/path assertions;
the harness separately captures the actual framebuffer. They do not establish
pixel equivalence with the original client.

Six explicit evidence blockers remain: populated remote Ping/nametags, populated
remote Server Address/icon, confirmed player Combo, confirmed Reach/status pair
and player tint, external Direction markers, and F3 bandwidth/proprietary Lunar
rows. Under the shared harness, blockers leave `passed` and `completeCoverage`
false even if every implemented assertion passes; inspect `assertionsPassed`,
per-scene results and blockers separately.
Reach's player-model consumer is now configured, but the integrated-world fixture
has no second player to select. Neither a positive tint receipt nor populated
nametag behavior is claimed, and no fake second-player fixture was added.

The shared harness advances after ordinary scene failures, so the cleanup scene
can still run. It has no contributor cleanup hook on fatal termination or the
overall deadline; restoration is therefore not guaranteed on those paths. Run
the evidence in its disposable launch directory. Generic harness cleanup releases
movement/use/attack keys; Zoom's source binding release is owned by its bridge.

## Remaining limits and coordinator validation

Other preserved adapter limits include recovered biome preset colors and the
Coordinates numeric copy-key ordinal contract, original numeric Cooldowns item
IDs, Realms owner identity, Rewind/Apollo, original font/GPU behavior, custom armor
toughness component overrides and Pack's unavailable original list/version
consumer. Lighting's unnamed recovered warning-version predicate is unsupplied;
vanilla actionbar duration differs from the original notification manager.
Inventory/Pack retain the qualifications in
[IMPORT.md](../inventory-pack/IMPORT.md) and the source catalog. This handoff does
not promote their historical acceptance receipts into native runtime proof.

Initial scoped static checks covered 24 worker-area Java files and four JSON configurations:
manifest, legacy mixins, Inventory mixins and Pack mixins. JSON parses, local
project imports, declared entrypoint/config/mixin source paths, exact unique
20-ID registration/evidence correspondence, trailing whitespace and conflict
markers passed. Scoped `git diff --check` passed. Selective read-only `javap`
inspection checked mapped native API declarations; no classes were compiled or
executed. These checks do not type-check Java or validate mixin descriptors at
runtime.
For the new highlight boundary, mapped bytecode confirms that native player-state
update stores the actual entity ID, and native living-model rendering combines
`getMixColor` with visibility alpha before its model render call. Player rendering
does not override this method in the pinned mapped artifact. This is source/API
inspection only; configured mixin application remains unverified.

The coordinator should compile against the pinned Java 21/Fabric/Yarn inputs,
validate configured mixins in development and the remapped production artifact,
then run the opt-in evidence and inspect its screenshots/results. Confirm input
ordering with Inventory/Search/Pack, small-window group bounds, disabled-owner
suppression, shader confirmation acceptance/cancellation/failure, configuration
failure protection and multiplayer attack/latency behavior with real supporting
state. Final screenshots, build/test receipts and any original-runtime comparison
belong to that validation.
