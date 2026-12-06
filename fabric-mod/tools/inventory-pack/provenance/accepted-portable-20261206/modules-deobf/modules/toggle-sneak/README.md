# ToggleSneak — batch02 portable implementation

The Java 17 implementation includes the recovered input/flight state machine and its actual child text/icon HUD. It uses only the JDK and the coordinator's API/core/render sources. Source-derived command tests are provided; Minecraft integration and pixel parity have not been exercised.

## Source identity and evidence

- Source ID: `TOGGLE_SNEAK`; child ID: `TOGGLE_SNEAK_HUD_CHILD`.
- Exact named owner: `com/moonsworth/lunar/client/p_62/p_09/p_11/ToggleSneak`.
- Exact original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCCOICCHCIOHCHHOHOCIHOHOICIIH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`.
- [Inventory extract](evidence/inventory-extract.csv), [upstream ledger extract](evidence/ledger-extract.tsv), [owner/member mapping](evidence/ToggleSneak.mapping.tiny), [source](evidence/source/ToggleSneak.java), [original static disassembly](evidence/javap/ToggleSneak.txt).
- [Child source](evidence/source/ToggleSneakHudChild.java), [child painter disassembly](evidence/javap/ToggleSneakHudChild$C_03072.txt), [status enum](evidence/source/C_03071.java).
- [Fixture-to-method ledger](evidence/fixture-origin.md), [provenance and owner-consumer scan](evidence/provenance.json). The evidence collector is [capture.ps1](evidence/capture.ps1); it reads originals and writes only these three module evidence directories. It is not needed to build or run tests.

Upstream `VERIFIED` describes the recorded source comparison, not this port's native or visual parity. The original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. No original classes, client or natives were executed.

## Implemented behavior

[ToggleSneak.java](src/main/java/dev/lunarmodules/modules/togglesneak/ToggleSneak.java) implements `m_15318`–`m_15329`. Registration order is `C_04452`, `C_04420`, `C_04564`, `C_04449`, followed by `C_04508` only when the exact original version enum equality holds; source priority is100. Event names are opaque identities: callers must deliver the real events and must not assume a tick or frame cadence.

| Option | Default / range |
| --- | --- |
| Parent enabled | true |
| `toggleSprint`, `sprintKeybindOverride`, `keybindSprint` | true, false, `KEY_NONE` |
| `toggleSneak`, `sneakKeybindOverride`, `keybindSneak` | false, false, `KEY_NONE` |
| `toggleSneakContainer` | false; effective container permission also excludes Hypixel |
| `flyBoost`, `flyBoostAmount` | true, 4; amount2..8 |
| `doubleTap` | true; no recovered consumer, so no guessed double-tap algorithm |

Keyboard and mouse callbacks return the cancellation to apply to the real event. World absence or active Replaymod returns before state mutation. An open screen clears the two press timestamps and held-sprint flag. DOWN records timestamps, while UP applies inclusive sneak≤200 ms and sprint≤400 ms toggles, with sneak checked first. Release does not reset timestamps or debounce repeated UP events. The special version invalidates application flags; `onC04508` applies those flags independently of the option values. Other versions update the actual binding immediately. `initializeSprintToggleFromOption` exposes `m_15329`; the recovered owner does not call it, so the constructor does not guess a callsite.

Flight boost reads the physical vanilla sprint key, not the configured override. For creative or spectator flying it caches the original speed once, sets `0.05F * amount`, then writes descending motion `oldY - 0.15 * amount` before jumping motion `currentY + 0.15 * amount`. Cached speed is restored only when that physical key is released or flying stops. Disabling the boost option while held, disabling the module, and resetting options do not invent restoration or latch cleanup. Landing reasserts a latched sprint state. No owner disable/cleanup override was recovered.

## Child HUD and geometry

[ToggleSneakHud.java](src/main/java/dev/lunarmodules/modules/togglesneak/ToggleSneakHud.java) implements child methods `m_15364`–`m_15371` and `C_03071` status formatting. Child defaults are enabled, offset `(10F,10F)`, `TOP_RIGHT`, `HudSize(10,18,22,50,56,80)`, backgroundfalse, bracketstrue. Child options are `iconMode=false`, empty custom sprint/sneak/flying strings, `showRidingText=true`, and `descendingText=true`. The source literal preview fallback is `Sprinting`. Actual text uses the required `settings` translation provider; nonblank custom strings retain their whitespace. Boost formatting preserves locale-sensitive `DecimalFormat("#.00")`.

The persistent `HudSettings` and source dimension history survive frames and icon-mode changes. Scalar mode uses the shared `TextHudRenderer` until the specialized icon painter is first needed; thereafter the local painter also retains subsequent scalar history. This avoids resetting dimensions when switching painters. Background-size changes publish both dimensions before the next placement. Constructor offsets differ intentionally from a missing position load (`x=y=0`); reset offsets restores `(10F,10F)`.

The local specialization retains scale-only `push(0,0,scale)`, absolute unscaled font coordinates, previous-frame anchoring, signed offsets, exact float operand order, 4/8 background padding, baseline `height/1.88F-fontHeight/2+0.5F`, native font endpoints and shadow−1 correction. Icon mode adds24 to base height even with fixed background height. The 24×24 icon is at `textX+displayedTextWidth/2-12`, `baselineY-12`, and text is at `baselineY+12`. The texture uses actual player sneaking, independently of displayed status.

Icon status remaps, flying/riding/descending/dismounting precedence, raw background-option text behavior, partitions, colors/chroma, background gradients and expanded borders are implemented. Static width is determined by absence of translated descending/dismounting text, regardless of the stored width checkbox. The source's `m_24276(null)` UI query still exposes that checkbox and makes the width slider follow its raw value; this quirk is preserved.

Texture commands contain the actual TL/BL/BR/TR vertex order, source Z input, UVs `(0,0),(0,1),(1,1),(1,0)`, white tint, BATCHED mode, SMOOTH shading, buffer256 and `lunar_gui_texture_color` identity. The symbolic pipeline choice retains the exact original version predicate. Commands expose `NO_DEPTH_TEST`, separate color/alpha blend factors, `core/position_tex_color`, `Sampler0`, and the ModelViewMat/ProjMat/ColorModulator uniforms. The port owns the mesh and recovered state description, not an opaque icon-draw substitute. The matrix is popped on backend failure.

`HudRenderGate.Frame` supplies real F3/debug, Shift-Tab, preview, overlay, rewind and phase state. The source has option recording for rewind but no metadata opt-in to render this HUD under the rewind restriction. Dynamic child visibility is a required input and is bypassed only for preview as in `C_04336.m_24436`.

## Configuration and integration

[HudConfiguration](src/main/java/dev/lunarmodules/modules/togglesneak/HudConfiguration.java) covers inherited scale, text/background/bracket/border options, ranges, color children, sparse save and UI descriptors. Parent/child settings and effective override snapshots are separate; overrides are not persisted. `loadOptions` takes the original options object. Missing/null options reset to source defaults, codec failures retain the prior raw value and are exposed through `loadErrors()`. Color loading preserves the source's different nested-child traversal for primitive, absent and object forms. Explicit full resets include the color children. Position load/save/properties/reset uses `HudPositionState`, including exported x/y×2.

The actual integration must provide:

- Real world/player/capabilities/movement/input bindings, physical key state, current/event screen identity, Hypixel and Replaymod state. Native configurable-binding registration, key-name validation, conflicts and UI widgets belong to the real client settings bridge; the port exposes typed logical keys and option descriptors.
- Exact enum-equality input for `HIIOHORROIOIHRIIHRHIOORHICRCCO` and the texture-pipeline predicate `CCIHRCIHIIRIRCCRORROORHRRRICCC(X_00011.IHIIHIIOOHIHRIOOROIHHROHOCHHII)`; no Minecraft version labels are inferred.
- Real font metrics and `drawText` endpoints, gradient support, and `ToggleSneakHud.Canvas` for the recovered texture quads and global source Z. The native renderer must bind the declared texture/pipeline and preserve its own render state. The source retains static texture identities and has no per-module texture allocation or cleanup to port.
- Translation/replay override providers and the original replay-aware nanosecond clock/scaled resolution for chroma. `HudConfiguration.colorContext` requires that clock; it does not substitute wall time. Input timers retain source wall time.

Icon mode fails explicitly on a canvas without the texture contract. Missing chroma context also fails explicitly. Actual shader implementation, Minecraft pipeline defaults not specified by the source builder, external version hooks, font rasterization and GPU execution remain native boundaries. No shared code change is required by this implementation; an optional future shared scalar-painter extension could remove the local specialized-painter duplication.

## Assets

The coordinator already captured both original PNGs under shared resources. [resources-request.json](evidence/resources-request.json) records original lengths and hashes; verification compares those files and their portable-JAR entries.

| Original bundled path | SHA-256 |
| --- | --- |
| `assets/lunar/icons/sprinting.png` | `dbcb8d2500fe0acf62b3c081154770b043aaa9f5e72ab421774a0ed60bebeb28` |
| `assets/lunar/icons/sneaking.png` | `3b4107ecc033dc066fa53a319b795bb07d915b39bc62ea07c89bd107dbe7054a` |

The vanilla `core/position_tex_color` shader is a named Minecraft dependency, not a newly authored replacement. No additional bundled module asset is requested.

## Verification

[ToggleSneakTest](src/test/java/dev/lunarmodules/modules/togglesneak/ToggleSneakTest.java) is a standalone main covering defaults, enabled/disabled/deferred/replay/screen branches, inclusive timing and repeated releases, flight transitions, status and locale cases, scalar/icon transitions, float coordinates, dimensions/callbacks, brackets/font endpoints, colors/gradient sample order, texture mesh/state, rendering gates, config round trips and explicit missing services. [Fixture origin](evidence/fixture-origin.md) links expectations to original methods.

From the repository root, run the coordinator's builder for these three only:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('toggle-sneak','time-changer','weather-changer') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/toggle-sneak/build/verification"
```

[evidence/verify.ps1](evidence/verify.ps1) additionally packages and extracts a whitelist of portable sources/evidence, the unchanged builder/shared sources and the two icons, then reruns all four suites from each module working directory. No original binaries or compiled classes are included in that source archive. Tests use module-relative fixture paths.

[Durable verification receipt](evidence/verification.json), [selected-three build result](evidence/verification/selected3-result.json), [extracted-source result](evidence/verification/source-archive-result.json), and [test log](evidence/verification/test.log) retain results outside excluded build output. Historical artifact/archive paths are plain strings in those receipts; generated files under `build/` are not source deliverables. Runtime dependencies are `java.base` and `java.desktop` only. Passing these checks verifies the portable behavior and command contracts, not live event wiring or pixel parity.
