# Native movement integration — worker4 handoff

Minecraft 1.21.4, Yarn 1.21.4+build.8, Java 21. The adapter retains the accepted portable `FreelookModule`, `SnaplookModule`, `CameraTransition`, `ToggleSneak`, `ToggleSneakHud`, and their state identities. Those sources were not modified. This directory and `src/main/resources/deobfuscated.movement.mixins.json` are the movement-owned changes.

## Root integration

Root has added `MovementModules.install()` to `DeobfuscatedModulesClient` and registered this client config in `fabric.mod.json`; both integration points are present:

```json
{"config": "deobfuscated.movement.mixins.json", "environment": "client"}
```

No extra tick, render, persistence, or evidence installer call is needed. The existing `PortableModuleRegistry` supplies settings and the ToggleSneak HUD render callback. `MovementModules.install()` registers its opt-in evidence contributor after the three bridges and Controls entries exist.

The registered bridge IDs are `freelook`, `snaplook`, and `toggle-sneak`; source IDs are `FREELOOK`, `SNAPLOOK`, and `TOGGLE_SNEAK`. Configuration stays under root's `config/renderhud-portable/<id>.json`, schema version 1. Freelook/Snaplook use their existing mutable settings. ToggleSneak uses mutable shells for its immutable movement, child HUD, and color records, and retains its live `HudSettings` and background-size history. Four color animation groups support chroma, source speed/type, and the provider's nanosecond clock.

Five real Controls entries are registered: Freelook, Snaplook rear, Snaplook front, Toggle Sprint override, Toggle Sneak override. Defaults are Alt, Alt, unbound, unbound, unbound. Native rebindings update root's persisted settings; settings edits update Controls and the live key table. Vanilla Controls provides conflict presentation. The movement Controls subclass dispatches through raw callbacks, and its entries yield to existing actions when vanilla rebuilds its one-binding-per-key table, so assigning a movement key to W or the vanilla sprint key does not shadow that action. Key parsing rejects source-only `KEY_FUNCTION`, `KEY_CLEAR`, and `KEY_PG`, for which GLFW supplies no mapped identity. Mouse identities 1..16 remain in the portable domain; GLFW physical polling supports its actual buttons 1..8. Command/Windows source aliases share native Super keys.

No root `RenderHudClient`, browser, installer, shared portable source, translation bundle, or sibling-worker file was edited. The preserved old Freelook sources have no discovered active native camera hook. No old Freelook cut is requested. Existing Zoom argument modifiers share the Mouse rotation invocation and must remain; root must verify combined Mixin application and sensitivity in the actual client.

## Exact native hooks

All descriptors were inspected in the cached mapped 1.21.4 JARs with `javap`; this is static evidence, not successful Mixin application.

| Target | Injection / effect |
| --- | --- |
| `Keyboard.onKey(JIIII)V` | HEAD at mixin priority 900; observe press, repeat as repeated DOWN, and release; publish portable callbacks; cancel only ToggleSneak's returned cancellation. Priority-1000 observational keystrokes listeners can run first. |
| `Mouse.onMouseButton(JIII)V` | HEAD at priority 900; native mouse identity and the same portable cancellation boundary. |
| `Mouse.updateMouse(D)V` | Redirect its sole `ClientPlayerEntity.changeLookDirection(DD)V`; vanilla sensitivity, smoothing, spyglass, invert-Y, and Zoom argument modifiers precede this call; cancel player rotation only when accepted Freelook policy consumes it. |
| `Camera.update(Lnet/minecraft/world/BlockView;Lnet/minecraft/entity/Entity;ZZF)V` | Redirect both `Entity.getYaw(F)F` and both `Entity.getPitch(F)F` invocations, requiring two matches each. Only the local player camera while Freelook owns rotation reads portable yaw/pitch. Vanilla minecart placement, front inversion, and collision remain downstream. |
| Same Camera update | Modify the argument of its sole `Camera.clipToSpace(F)F`; the shared transition scales distance before vanilla collision clipping. |
| `MinecraftClient.handleInputEvents()V` | Redirect `Perspective.next()Lnet/minecraft/client/option/Perspective;`, returning the current perspective only when portable Freelook cancels secondary input. |
| `MinecraftClient.setScreen(Lnet/minecraft/client/gui/screen/Screen;)V` | HEAD applies Freelook's screen lifecycle stop for a non-null new screen and records exit from a text screen; RETURN delivers ToggleSneak's screen event. |
| `ClientPlayerEntity.tickMovement()V` | Immediately before `Input.tick()V`, deliver the optional deferred-binding path and reassert the screen/container policy while a screen is open. Immediately after that call, deliver flight boost once per native player movement tick using the new `PlayerInput`. |
| `KeyBinding.setBoundKey(Lnet/minecraft/client/util/InputUtil$Key;)V` | RETURN synchronizes public Controls edits into the registered owner, with recursion guards. |
| `KeyBinding.updateKeysByCode()V` | Redirect its sole `Map.put(Object,Object)Object`, with that JDK invocation marked `remap=false`; movement metadata entries yield an occupied key to ordinary vanilla/mod actions. |
| KeyBinding accessors | Read `boundKey:InputUtil$Key`; write `pressed:Z` directly. `Binding.setDown` must assign raw state, since calling the vanilla `StickyKeyBinding.setPressed` override could toggle a second time. |

Native perspective writes reproduce first-person shader-camera updates and chunk-render invalidation where the portable owner requests it. Spectator flight permission uses `interactionManager.getCurrentGameMode() == GameMode.SPECTATOR`; `ClientPlayerInteractionManager.isSpectator()` does not exist in this target.

## Explicit native adaptations and unresolved source boundaries

- The original Freelook version predicate `X_00011.OICOHIHIOROHRIRIIHCHOCOHHCCHOH:()Z` is unavailable. The native adapter selects the portable positive-down branch and converts already-processed vanilla mouse units by 1.2, because vanilla applies 0.15 degrees/unit and the accepted policy divides by 8. Portable inversion, float arithmetic, pitch clamps, and repeated yaw wrapping remain in the accepted module. This normalization does not identify the original version predicate.
- The original shared easing consumer/view-matrix application is absent. Both modules use the exact same 650 ms `CameraTransition` object; this adapter consumes it as a first-person-to-third-person distance multiplier before vanilla collision clipping. Original easing application and original pixel parity are unproven. Restoration uses the recovered owner stop path; no extra reverse animation was invented.
- ToggleSneak's exact version enum equality `HIIOHORROIOIHRIIHRHIOORHICRCCO` is unresolved. `Observations.deferredToggleBindingApplication()` selects the branch before installation and defaults to the immediate-binding native adaptation. It is not inferred from a release label and cannot be changed after installation.
- Native emission points/cadence for original `C_04420`, `C_04508`, and `C_04564` were not recovered. The table above states this adapter's concrete deliveries. `C_04564` receives live vanilla input immediately after `Input.tick`, before the rest of player movement. This is a once-per-movement-tick adaptation, not a claim about the original event frequency. `C_04420` is delivered on real screen changes and while an open screen receives player ticks; ordinary gameplay continues to use native physical binding state and accepted release mutations.
- `C_00517` is only known as a screen bridge with `m_01703()`. Default `Observations.screen` distinguishes null from other screens; it does not assign a guessed vanilla class to the source exception. Default recent-text-screen suppression identifies native `ChatScreen`, not proven original `C_00540` identity. Providers can supply recovered identities later.
- `Observations` explicitly supplies replay/fixed-player state, emote perspective ownership, Hypixel restrictions, HUD dynamic visibility/gates, replay-aware nanoseconds, texture Z, and the unresolved symbolic texture pipeline predicate. Vanilla defaults provide no remote-server/replay/emote observations. No hostname heuristics or synthetic remote state are used.
- ToggleSneak's `doubleTap` option remains persisted without a fabricated consumer. `initializeSprintToggleFromOption()` is not called because its original lifecycle callsite is absent. Disable/disconnect does not invent camera restoration, latch resets, or cached-fly-speed cleanup.
- Flight uses the physical vanilla sprint binding, not the optional override. The adapter preserves source sneak-then-jump velocity writes and source-only speed restoration conditions. No extra ability packet is sent.
- The HUD uses real bundled `settings` JSON labels through `InventorySettingsLabels`, the shared original text substitution helper, the accepted painter, native font endpoints, native texture vertices, and the original sprint/sneak PNGs already in shared resources. Native GUI texture rendering adapts the symbolic source pipeline; the original mutable global texture Z and exact pipeline predicate need an `Observations` provider.

## Opt-in client evidence

`MovementEvidence` registers with `ModuleEvidence.register` only when the existing `ModuleEvidence.enabled()` property gate is on (`-Drenderhud.moduleEvidence=true`, or the existing inventory evidence property). Root launches and runs the existing harness; this worker did not execute it. The contributor uses `java.awt.Robot` to inject actual OS keys/mouse motion into the focused Minecraft window. Camera fixtures never call portable key/rotation/lifecycle functions to substitute for native hooks. No headless/source-only fallback is reported as successful native proof. Desktop input permission, an unobscured focused window, and an available graphical desktop are required; missing input/camera behavior fails or times out the scene.

| Scene | Real behavior asserted |
| --- | --- |
| `600-freelook-native-orbit` | Real F8 callback, captured mouse motion, actual rendered Camera yaw/pitch equal portable orientation, player aim remains unchanged, actual rear perspective. |
| `601-freelook-native-release` | OS release reaches the recovered hold-mode callback, first-person perspective/camera restored, long-release classification, binding-down and transition stop. |
| `602-freelook-native-screen-lifecycle` | Activate through native input, then real `setScreen(GameMenuScreen)` invokes the recovered screen stop path. |
| `603-freelook-native-release-after-screen` | Screen stop retains the held-key binding; close the actual menu and release the OS key, then assert the recovered UP callback clears that binding and leaves the native camera restored. |
| `610-snaplook-native-third-person` | Real F9 callback changes actual native perspective and camera distance; uses Freelook's transition object. |
| `611-snaplook-native-front-precedence` | Hold F10 and release F9; actual physical other-key predicate prevents restoration; native front camera has player yaw + 180 degrees. |
| `612-snaplook-native-release` | Last key release restores the saved first-person perspective and native camera yaw, stopping the shared transition. |
| `620-toggle-sneak-native-input-server-hud` | Short OS Shift release is cancelled by native policy; actual `KeyboardInput` remains sneaking without Shift held; W moves the player; integrated-server thread independently reads received `PlayerInput.sneak` and positive displacement. Real HUD render/canvas supplies translated sneaking text. |
| `621-toggle-sprint-native-input-server-hud` | Short Shift clears sneak, short Control latches sprint; W drives actual sprinting. Server thread verifies sprint input, server sprint state and displacement; native HUD paints sprinting text. |
| `622-toggle-sprint-native-unlatch` | Second short Control press/release clears sprint through the native hook and stops actual sprint input. |
| `630-movement-fixture-cleanup` | Releases OS keys and restores in-memory bridge settings, native key assignments, vanilla sticky options, player aim and perspective. Client-stop hook also releases injected OS keys after an early harness stop. |

Scene provenance explicitly marks injected OS input and server-seeded fixtures. Snapshots of module settings are restored in memory; no fixture module configuration is saved. The movement fixture deliberately teleports the real server player to the existing platform and replenishes hunger before movement. Server observations use `server.submit` and completed futures, not client-side position copies. HUD telemetry is recorded only by the actual registered native rendering callback after the accepted painter runs; the harness captures the real framebuffer separately. These scenes cover the listed local behavior, not replay/emote/server-provider branches, all option combinations, flight boost, or original-client pixel equivalence.

## Validation status / coordinator checks

Worker validation is source/API review, descriptor/call-count inspection with `javap`, and config/source consistency checks only. Root reported the combined client `javac -proc:none` pass reached the original nonexistent spectator API and that other movement symbols then passed; that call is now corrected. The subsequently added evidence contributor and color shells need root's next combined compile.

Final static checks found 14 Java files, all seven configured mixin classes present, eleven unique evidence scene IDs, and no direct portable event substitutions in the evidence contributor. The finite source-key mapping has exactly the three documented unsupported identities. Movement Java whitespace and the scoped `git diff --check` passed; these checks do not compile or execute the code.

Root still owns Java compilation including Mixin annotation processing, production remapping, combined Mixin application (especially Zoom's mouse argument modifiers), Controls rebind/restart checks, actual native camera and movement behavior, evidence execution, accessibility, screenshots, and parity assessment. Test keyboard and mouse assignments, duplicate bindings, both vanilla sticky settings, long/quick releases and repeats, both Snaplook keys, screen transitions, creative/spectator flight boost and restoration, HUD text/icon/chroma/settings persistence, and provider-supplied replay/emote restrictions.

No Gradle invocation, build, client execution, commit, or push was performed by this worker.
