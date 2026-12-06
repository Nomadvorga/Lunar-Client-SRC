# Native navigation adapters

`NavigationModules.install()` registers seven working adapters around the accepted portable owners: `minimap`, `waypoints`, `markers`, `worldedit-cui`, `waila`, `item-tracker`, and `tnt-countdown`. Their scope comes from [SOURCE-CATALOG.json](../SOURCE-CATALOG.json): each is a member of the historical 83 with status `READABLE_IMPLEMENTATION_HISTORICALLY_AUDITED`. That status describes the recorded portable audit; native behavior and original pixel parity require separate evidence.

All production changes are under `src/client/java/dev/renderhud/deobfuscated/navigation/**` and `src/main/resources/deobfuscated.navigation.mixins.json`. Imported portable sources and other existing modules are unchanged by this delivery.

## Root integration

Call the idempotent `dev.renderhud.deobfuscated.navigation.NavigationModules.install()` once during client initialization. Root has added this call to `DeobfuscatedModulesClient`.

Register `deobfuscated.navigation.mixins.json` in the root Fabric client mixin configuration. Its single `NavigationWorldMixin` observes successful `World.setBlockState(BlockPos, BlockState, int, int)` returns on a `ClientWorld`. This is needed because native server updates call the superclass implementation directly. Root owns registration and transformation validation.

Continue the root `ModuleBridge` dispatch:

* Call every registered bridge's `tick(client)` each client tick, including disabled bridges. Waypoints dispatches navigation input; other bridges observe world/player transitions and deferred enablement there.
* Call enabled bridges' `render(client, context, counter)` from the HUD callback with a joined world and visible HUD.
* Call every bridge's `disconnected()` on disconnect.

`install()` registers the native keybindings, client commands, Fabric chunk events, modern WECUI payload codec/receiver, resource reload listener and `WorldRenderEvents.LAST` callback. Do not add another world renderer or evidence contribution. Each bridge exposes its settings and owned screen actions through root `ModuleBridge`/`PortableModuleRegistry`.

Optional host accessors expose the actual portable owners: `NavigationModules.waypoints()`, `markers()`, and `worldEditCui()`. They do not establish external network delivery.

## Controls and persistence

* **J** opens navigation toggles and local waypoint management. **N** opens Add Waypoint when waypoints is enabled. **M** toggles waypoint visibility.
* **G** places a local raycast marker on a quick release; holding G opens the flag picker. Middle mouse release removes an owned hovered marker. Clear Markers is registered without a default key and can be bound in Minecraft controls.
* `/navigation`, `/navigation map`, `/navigation add`, and `/navigation marker` open the corresponding screens or place a marker. `/navigation pos1` and `pos2` select the crosshair block for a local cuboid preview and enable CUI if needed.
* The native full map supports pan, wheel zoom, center waypoint creation and portable waypoint editing/moving/removal. Root settings actions expose the full map, waypoint manager, and tracker duration/name/slot filter screen.

Root persists bridge options through its registry. The tracker uses portable `ItemTracker.State` so private duration, blacklist and ignored-slot settings survive reload. TNT explicitly saves its owned `fuse` node because root's generic map serialization traverses portable-package beans only.

Local waypoint files are under `config/renderhud-portable/navigation/waypoints.json`. Loading suppresses callbacks that would otherwise rewrite an incomplete file. Invalid waypoint input blocks subsequent writes, preserving the file for repair. A separate invalid optional pattern file does not disable waypoint writes. New native/death waypoints use opaque independent render colors.

Terrain region files are under `config/renderhud-portable/navigation/maps/<SHA-256 connection identity>/<SHA-256 dimension key>/`. Local identity uses the normalized save path; multiplayer identity uses the lowercase connection address. Vanilla dimensions use the portable `0/-1/1` identifiers. Custom dimensions use a stable hash for portable filters; terrain directories also use the complete dimension registry key. Proxy subserver identity and collision-free external custom-dimension ordinals are unavailable.

## Source-to-native hooks

| Module / accepted policy | Native implementation and hook | Remaining capability limits |
| --- | --- | --- |
| Minimap: `Minimap`, `MapEngine`, `MapSampler`, `MapDrawing`, `MapMask`, `FullView`, `MapMarkers`, `RegionCodec` | `MinimapBridge` provides Guava cache, queued client-thread computation, scoped region files and lifecycle. `NativeMapWorld` supplies loaded chunks, heightmaps, map colors, fluid/block tags and build heights. `NativeMapTextures` uploads native images; `NativeMapTarget` supplies the framebuffer and borrowed color alias; `NavigationMapCanvas` uses shared `PortableDrawContext`. Fabric chunk events plus the focused block-write mixin queue changes; round-robin refresh is fallback. `NativeMapAssets` resolves native model tint resources. | Loaded client chunks only; a full compute batch can consume frame time. Portable entity overlay retains its multiplayer gate. Proxy identity, server permission negotiation, original font/pipeline identities and pixel parity remain unproved. |
| Waypoints: `WaypointManager`, `Waypoints`, `Projection`, `Waypoint`, `ColorOption` | `WaypointBridge` supplies file I/O, world/dimension/death observations and native screens. Native world matrices project portable labels. `NavigationWorldCanvas` emits portable beam/block geometry and shared HUD text. | Local storage/identity only; external Apollo/Skyblock/replay identity, external waypoint stores and original chat links are unavailable. |
| Markers: `Markers`, `MarkerRaycast`, `MarkerMappings`, `MarkerRenderer`, `MarkerWheel` | `NativeMarkerPorts` supplies registry stacks/custom data, native block shapes, entity bounds, rich native text, skins and names. `MarkerBridge` supplies local session, input, sound/chat/toast, native projection and shared HUD meshes/items. | No external membership, peers, Apollo/Lunar/websocket delivery or Hypixel NPC classifier. Native toast substitutes notifications. Legacy color serialization reduces RGB to section-code colors; vanilla chat has no Lunar removal ID. |
| WorldEdit CUI: `WorldeditCui`, `ColorOption` | `CuiBridge` registers raw modern `worldedit:cui` bytes, sends portable v3 handshake when advertised, and supplies local `pos1/pos2`. Native world callback paints portable point/cuboid lines. | Live plugin/channel advertisement and WorldEdit permission still required for server operation. Uppercase legacy `WECUI` identifiers and additional shape opcodes are unavailable on this adapter. |
| WAILA: `Waila`, `Targeting`, `PreviewRenderer` | `WailaBridge` reads the actual crosshair result, block pick stack/name/hardness/tool tags/light and native entity names/items. Portable owner makes layout/target decisions; native canvas uses shared raster/font/item rendering. | Base hardness time is not held-tool mining speed. Cosmetic/spray/companion geometry, Gecko and Hypixel classification have no native provider. |
| Item Tracker: `ItemTracker`, `InventorySnapshot` | `TrackerBridge` observes native main → offhand → armor stacks each tick, preserving null empty slots. Portable owner defers comparisons while screens are open and controls deltas/expiry. Native HUD uses shared raster. | External Skyblock detection is unavailable; `skyblockOnly` suppresses output when selected. |
| TNT Countdown: `TntCountdownModule` | `TntBridge` observes real `TntEntity` references and tracked fuses, supplies the observed remaining fuse as the temporary initial baseline, and renders portable labels in the depth-tested world pass. | No Apollo fuse packets or legacy Bedwars detection. Game fuse advancement and explosion simulation stay with Minecraft. |

`NavigationLayers` extends the native `RenderLayer` and uses inherited protected phases with explicit start/end callbacks. It calls the public native constructor, avoiding package-private `RenderLayer.of` and widened-cache assumptions. The framebuffer alias borrows the GL color attachment; only the framebuffer owns/deletes it. The alias registration survives world transitions because portable `MapMask` retains its registration flag across `close()`.

## Opt-in screenshot evidence

`NavigationModules.install()` calls `NavigationEvidence.install()`. It registers one contributor using `ModuleEvidence.register(plan -> ...)` only when the root evidence properties are enabled at startup (`renderhud.moduleEvidence` or the supported inventory evidence alias). It does not launch a client. Root owns harness execution, its dedicated local server/world and all framebuffer captures/results.

The following scenes wait for actual native state and render calls. Every screenshot is captured by root from the completed game framebuffer after readiness settles; no screenshot is generated here.

| Scene | Module | Recorded behavior and provenance |
| --- | --- | --- |
| `300-navigation-map-square` | minimap | Root fixture's native loaded terrain, built nonuniform player tile, successful native GPU upload, square HUD draw and framebuffer mask composite. |
| `301-navigation-map-circle` | minimap | Same real terrain path with the circle mask. Screenshot appearance remains a root review obligation. |
| `302-navigation-waila-target` | waila | Vanilla crosshair ray hits `EvidenceWorld.CHEST`; observed native font calls contain its real item/name and coordinates. No crosshair substitution. |
| `303-navigation-item-tracker` | item-tracker | Harness selects hotbar 0 and server commands replace bread 8 → 11 after a native snapshot baseline. Assertions require synchronized held bread, portable +3 delta and real HUD font calls. |
| `304-navigation-tnt-countdown` | tnt-countdown | Server summons actual tagged TNT with a deliberately extended 1200-tick fixture fuse. Server UUID identifies the client entity; assertions require a decreasing native fuse, tracked label and real world-font calls. Client command tags are not assumed to synchronize. |
| `305-navigation-local-waypoint` | waypoints | Deliberately added local waypoint passes real identity/dimension filters, projects in native world matrices and emits world geometry/HUD label. |
| `306-navigation-local-marker` | markers | Synthetic placement input uses portable DDA against the actual chest/native shape; assertions require local chest selection, projected native marker mesh and empty peer recipients. |
| `307-navigation-cui-synthetic` | worldedit-cui | **Synthetic local `s/p` payload fixture** through the portable parser, actual native cuboid/point-box lines. This does not prove live plugin delivery, server advertisement or handshake. |
| `308-navigation-fixture-cleanup` | cleanup only | After screenshots, removes the tagged server TNT and owned transient waypoint/markers/CUI selection, restores all seven adapter settings and restores the original hotbar stack on the integrated server. |

Every scene uses `plan.scene(id, moduleIds, provenance, description, enter, ready, verify)` and records `plan.assertThat` receipts. Render probes are active for the chosen scene only and observe successful native primitive calls. They establish that painting was requested; framebuffer inspection establishes the visible result. Later scene entry also clears previous transient local fixtures after failures/timeouts. A client-stopping hook attempts cleanup if the evidence run ends before its final scene. Region cache files sampled from the dedicated evidence world are ordinary map persistence, not fabricated map input.

Server commands go exclusively through `EvidenceWorld.commands`, which requires the integrated server. Direct server-thread access is limited to reading the tagged fixture's UUID and restoring the exact original inventory stack. No multiplayer service receives fixture commands.

## Validation and handoff

On 2026-12-06:

* Isolated Java 21 `javac -proc:none` compiled **86 sources**, including current root contracts/shared raster, accepted portable sources and real root evidence APIs.
* `NavigationAdapterCheck` passed **69 assertions** covering native registry/mapping roundtrips, rich components, connection/dimension separation, deferred map GPU configuration, actual vanilla tint resources, inventory conversion/state/deltas, TNT late-observation baseline and private fuse persistence, WECUI raw-byte codec/limits and waypoint reload/delete/corrupt-file preservation. The expected corrupt-waypoint check logs an error while preserving its input.
* A separate compile of all **25 owned navigation Java files** passed using root's raw Minecraft classpath, including its protected/package-private render API access.

Reproduce the isolated checks from `fabric-mod`:

```powershell
& ./docs/deobfuscated-modules/navigation/validate.ps1 `
  -HostClasses <root-combined-native-javac-output>
```

The host output supplies the real compiled evidence harness dependencies; the script also compiles current `ModuleEvidence`/`EvidenceWorld` sources. It never generates runtime API stand-ins. For the standalone registry check only, `NavigationRuntimePrep` applies Fabric Loader's own `PackageAccessFixer` to temporary copies of named Minecraft jars, reproducing the normal named-game package-access fix needed by vanilla registry bootstrap. Production jars are unchanged. The standalone run initializes vanilla registries, not a game client or GPU.

No Gradle task, client launch, mixin transformation, live server/plugin test or screenshot capture was run for this delivery. Root still needs to register the mixin JSON and execute/review the real evidence scenes, integrated lifecycle/world transition checks, map masks/framebuffers, shader/resource reload behavior, actual WECUI server compatibility and rendering appearance. Unavailable external engines/transports are not promoted to complete by scene registration or isolated tests.
