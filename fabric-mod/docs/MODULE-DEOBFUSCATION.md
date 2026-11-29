# Lunar module deobfuscation matrix

Status date: 2026-10-18. This document records the local, read-only analysis of
the supplied decompiled client. It separates source facts from implementation
status in the Fabric port. A module is not advertised as implemented merely
because its original class or settings declarations exist.

## Whole-client evidence pass — not behavioral completion

Start at [deobfuscation/README.md](deobfuscation/README.md) for the reproducible
whole-JAR/source pass, generated tables, exact commands and remaining gaps.
[deobfuscation/CORE-SYSTEMS.md](deobfuscation/CORE-SYSTEMS.md) records reviewed
registry gates, lifecycle/enabled state, subscription ownership, event bus,
JSON persistence, input modifiers and legacy UHC migration behavior.

- **17,432 / 17,432** class files parsed with zero failures, including bundled
  libraries; 1,139,661 actual Code reference sites. Bootstrap linkage is separate.
- All **5,226** readable Java files attempted; **48** contain **258** parser
  errors. Recovered AST facts retain their diagnostics, not a clean-parse claim.
- **89 / 92** inventory modules have unique native literal-ID candidates and
  exact constructor operands in the registry bytecode. `neu`, `sba`, and
  `uhc-overlay` remain unmatched. UHC legacy migration evidence is not substituted
  for an unproven native owner.
- **53** manually described common-system aliases each match one exact physical
  JVM declaration; **1,053** member reference rows provide navigation evidence.
- Native traces retain **1,751** keyed construction facts. They are not the same
  set as the **1,270** Apollo declarations below: native UI has additional options
  and the extractor has explicit syntax limits.

`docs/generated/deobfuscation-links/module-coverage.csv` retains every module
row. Its `behavioralReviewCompleted` remains false: indexing/registration alone
does not certify render/event callbacks, dynamic dispatch, persistence or gates.
Existing FPS/Coordinates partial source traces and Fabric checks below remain
valid, but **all modules and systems are not yet fully behaviorally deobfuscated**.
No fake browser cards or runtime implementations were added by this research pass.

The next event layer is now indexed separately: **2,717** class-declaration
annotations, **33** explicit runtime `TriggeredBy` links to **19** resources,
**7 abstract marker bases** (not broken concrete events), **9,619** static lambda
implementation-handle links, and **25** additional descriptive aliases verified
against exact JVM declarations. See
[deobfuscation/EVENT-RESOURCES.md](deobfuscation/EVENT-RESOURCES.md).
The separate original-Code argument-flow pass now proves **1,037** static
Class/callback bindings at **1,114** recognized API sites, retaining another
**114** unresolved hierarchy candidates. It leaves **4,859** exception-handler
methods wholly unresolved and does not establish runtime execution. See
[deobfuscation/HUD-EVENT-FLOWS.md](deobfuscation/HUD-EVENT-FLOWS.md) for seven
reviewed HUD/resource bindings. In the earlier lambda-only layer, 383 implementation
target owners remain absent/external/unindexed. Module labels apply to 1,104
source dynamic sites of all families, not 1,104 proven event callbacks.

[deobfuscation/HUD-PLACEMENT.md](deobfuscation/HUD-PLACEMENT.md) recovers all ten
common anchors, including distinct bottom-center ±30 formulas. FPS/Coordinates
now use that shared model and a corrected scale-first canvas; the F9 editor uses
aligned screen-space hit bounds and grab-time offset translation, not inverse
rounded-origin coordinates. Config schemas remain unchanged.
The independent source inventory retains all 92 module rows: 28 with placement
candidates, 61 without facts in scope, 3 unmatched. These are not 92 restored HUDs.

[HUD-SCALE.md](deobfuscation/HUD-SCALE.md) adds original scale/grid branches as a
pure model. The runtime explicitly uses ALL-style GUI units/grid, not original
AUTO/high-DPI settings or cache lifecycle. [HUD-EDITOR.md](deobfuscation/HUD-EDITOR.md)
records the original drag/snap/reanchor/save route, without a runtime editor port.
[HUD-MODULE-OFFSETS.md](deobfuscation/HUD-MODULE-OFFSETS.md) records reviewed
F3 Display/Direction HUD/Armor Status geometry; their local render adapters,
state stores and native browser/settings flows are now implemented, but full
editor/provider parity is still open.

## Provenance and totals

Primary source tree:

```text
../decompiled/render-complete/readable/com/lunarclient/apollo/mods/impl/
```

The recovered client-side registry is `Mods.java:101-102` and contains **92
`Mod*.java` classes** with **1,270 typed option declarations**:

| Type | Declarations |
| --- | ---: |
| Boolean | 820 |
| Integer | 68 |
| Float | 154 |
| Color | 223 |
| Double | 4 |
| Long | 1 |
| **Total** | **1,270** |

Every extracted client option calls `.notifyClient()`. This is an Apollo option
registry contract, not proof that the corresponding runtime renderer or server
provider is available in this Fabric project.

The totals are now reproduced by the JDK-only AST extractor
`tools/module-inventory/ModuleInventory.java`. Exact records are available in
`docs/generated/module-options.csv` and `docs/generated/module-options.json`:
module IDs, nodes, types, verbatim default/min/max expressions, notification flags,
source paths/lines, per-module counts and SHA-256 input hashes. `Mods.ALL_MODS`
matches the discovered 92 classes exactly. **29 declarations across 9 modules
have no explicit `defaultValue` call**; these are recorded as missing expressions,
not inferred defaults. Two extractions produced byte-identical CSV/JSON outputs.
See `tools/module-inventory/README.md` for the command and parsing boundaries.
The 70 synthetic parser contracts run offline as part of Gradle `check` and do
not require the separately supplied decompiled source tree.

The current port deliberately exposes only real local functionality. The browser
now exposes FPS, Coordinates, Clock, Memory, Day Counter, Armor Status, Playtime,
F3 Display, Direction HUD and Time Changer through native-local flows. Their web routes,
full editors, unsupported providers and remaining unimplemented modules
must remain absent or explicitly unavailable; placeholder cards would make the
browser claim behavior that does not exist.

## Recovered module registry

Each row points to the readable source class. This compact table retains selected
counts; `see source` refers to that class and the generated JSON's `modules`
section, which now provides exact machine-verified counts for every module.

| Source class | Feature area | Options | Local status |
| --- | --- | ---: | --- |
| `Mod2dItems` | 2D items | see source | unavailable |
| `Mod3dSkins` | 3D skins | see source | runtime/resources required |
| `ModArmorstatus` | armor status | 20 | candidate: local HUD |
| `ModAudioSubtitles` | audio subtitles | see source | local audio integration required |
| `ModAutoTextActions` | auto text actions | see source | server/input policy required |
| `ModAutoTextHotkey` | auto text hotkey | see source | chat/input integration required |
| `ModBlockOutline` | block outline | see source | renderer hook required |
| `ModBossbar` | boss bar | see source | local HUD candidate |
| `ModChat` | chat | 38 | Minecraft chat integration required |
| `ModChunkBorders` | chunk borders | see source | renderer hook required |
| `ModClock` | clock | see source | local HUD candidate |
| `ModColorSaturation` | color saturation | see source | post-processing hook required |
| `ModCombo` | combo counter | see source | combat event integration required |
| `ModCooldowns` | cooldowns | see source | item/combat integration required |
| `ModCoordinates` | coordinates | 11 | source-derived core + local HUD runtime; browser/settings pending |
| `ModCps` | clicks per second | 20 | input event integration required |
| `ModCrosshair` | crosshair | 12 | renderer hook required |
| `ModDamageTint` | damage tint | see source | renderer hook required |
| `ModDayCounter` | day counter | see source | local world-state candidate |
| `ModDirectionHud` | direction HUD | 19 | candidate: local HUD |
| `ModF3Display` | F3 display | 9 | candidate: local HUD |
| `ModFog` | fog | see source | renderer hook required |
| `ModFov` | field of view | see source | camera hook required |
| `ModFps` | FPS HUD | 16 | native settings + runtime + persistence; production-smoked |
| `ModFreelook` | freelook | see source | camera/input hook required |
| `ModGlintColorizer` | glint colorizer | see source | item renderer hook required |
| `ModHitbox` | hitboxes | 59 | renderer/entity hook required |
| `ModHitColor` | hit color | see source | combat/render hook required |
| `ModHorseStats` | horse stats | see source | local HUD candidate |
| `ModHurtCam` | hurt camera | see source | camera hook required |
| `ModHypixelBedwars` | Bedwars | see source | server-specific |
| `ModHypixelMod` | Hypixel | see source | server-specific |
| `ModInventoryMod` | inventory | see source | screen/render hook required |
| `ModItemCounter` | item counter | see source | local HUD candidate |
| `ModItemCustomizer` | item customizer | see source | item renderer/resources required |
| `ModItemPhysics` | item physics | see source | entity renderer hook required |
| `ModItemTracker` | item tracker | see source | server/game-state required |
| `ModKeystrokes` | keystrokes | 26 | input/HUD integration required |
| `ModKillSounds` | kill sounds | see source | sound/server state required |
| `ModLighting` | lighting | see source | renderer hook required |
| `ModMarkers` | markers | see source | local waypoint model required |
| `ModMemory` | memory | see source | local HUD candidate |
| `ModMenuBlur` | menu blur | see source | screen post-processing required |
| `ModMinimap` | minimap | see source | world/render model required |
| `ModMobSize` | mob size | see source | entity renderer hook required |
| `ModMomentum` | momentum | see source | movement state required |
| `ModMotionBlur` | motion blur | see source | framebuffer/post-processing required |
| `ModMumbleLink` | MumbleLink | see source | external process integration |
| `ModNametag` | nametags | see source | entity renderer hook required |
| `ModNeu` | NotEnoughUpdates | see source | external/server integration |
| `ModNickHider` | nick hider | see source | text/render hook required |
| `ModOneSevenVisuals` | 1.7 visuals | see source | broad renderer compatibility |
| `ModOverlayMod` | overlay | 52 | generic overlay runtime required |
| `ModPackDisplay` | pack display | see source | resource-pack integration |
| `ModPackOrganizer` | pack organizer | see source | screen/resource integration |
| `ModParticleChanger` | particles | see source | particle renderer hook required |
| `ModPing` | ping | 31 | network/player state required |
| `ModPlaytime` | playtime | see source | local HUD candidate |
| `ModPotionEffects` | potion effects | 46 | local HUD candidate |
| `ModPvpInfo` | PvP info | see source | combat/server state required |
| `ModQuickplay` | quickplay | see source | server/network integration |
| `ModRadio` | radio | see source | service/audio integration |
| `ModReachDisplay` | reach display | see source | combat event integration |
| `ModReplaymod` | ReplayMod | see source | replay runtime required |
| `ModRewind` | rewind | see source | capture/service runtime required |
| `ModSaturation` | saturation | see source | post-processing hook required |
| `ModSba` | Skyblock addons | 90 | external/server integration required |
| `ModScoreboard` | scoreboard | 10 | local/server HUD integration |
| `ModScreenshot` | screenshot | see source | local file/input integration |
| `ModScrollableTooltips` | scrollable tooltips | see source | screen tooltip hook required |
| `ModServerAddress` | server address | see source | server screen integration |
| `ModShields` | shields | see source | item/entity renderer hook required |
| `ModShinyPots` | shiny pots | see source | item renderer hook required |
| `ModShulkerPreview` | shulker preview | see source | screen/item integration |
| `ModSkyblock` | Skyblock | 80 | server-specific |
| `ModSnaplook` | snaplook | see source | camera/input hook required |
| `ModSoundChanger` | sound changer | see source | sound event hook required |
| `ModStopwatch` | stopwatch | see source | local HUD/input candidate |
| `ModTab` | tab | see source | player-list screen hook required |
| `ModTeamView` | team view | see source | server/player state required |
| `ModTierTagger` | tier tagger | see source | server/data integration required |
| `ModTimeChanger` | time changer | see source | world/render hook required |
| `ModTitles` | titles | see source | event/UI integration required |
| `ModTntCountdown` | TNT countdown | see source | block/world-state integration required |
| `ModToggleSneak` | toggle sneak | see source | input/player hook required |
| `ModTotemCounter` | totem counter | see source | combat/inventory integration required |
| `ModUhcOverlay` | UHC overlay | see source | server-specific |
| `ModWaila` | Waila | see source | world/entity HUD integration required |
| `ModWaypoints` | waypoints | 18 | local model plus world/render integration |
| `ModWeatherChanger` | weather changer | see source | world/render hook required |
| `ModWorldeditCui` | WorldEdit CUI | see source | server/selection integration |
| `ModZoom` | zoom | 8 | camera/input integration required |

The source tree also contains the registry classes and support modules; those
are not counted as additional client features. The class names above are the
deobfuscated readable names, while the native browser/render implementation
classes remain obfuscated and are documented by alias and line range in
`NATIVE-GUI-EVIDENCE.md`.

## Exact source contracts selected for implementation

The following tables are copied from the readable `Mod*.java` declarations.
Names are the original option nodes, not UI-local labels.

### FPS (`ModFps`)

Source: `ModFps.java:12-27`. The current port keeps these 16 module options and
adds `x`/`y` as local position state. Position is not an original option node.

| Node | Type | Default | Range/notes |
| --- | --- | --- | --- |
| `enabled` | boolean | false | module state |
| `scale` | float | 1.0 | 0.25–5.0 |
| `reverse-order` | boolean | false | text order |
| `text-shadow` | boolean | true | draw shadow |
| `brackets` | boolean | true | suppressed by background |
| `bracket-color` | color | `#FFFFFFFF` | source serializer is `#AARRGGBB` |
| `background` | boolean | true | enables background dimensions |
| `static-background-width` | boolean | true | conditional width |
| `static-background-height` | boolean | true | conditional height |
| `background-width` | integer | 56 | 50–62 |
| `background-height` | integer | 18 | 10–22 |
| `border` | boolean | false | background border |
| `border-thickness` | float | 0.5 | 0.5–3.0 |
| `border-color` | color | `#9F000000` | source serializer is `#AARRGGBB` |
| `background-color` | color | `#6F000000` | source serializer is `#AARRGGBB` |
| `text-color` | color | `#FFFFFFFF` | source serializer is `#AARRGGBB` |

The original module default is disabled. The current port historically defaults
the local HUD to enabled for usability. That is a documented compatibility
choice, not a source-fidelity claim, and must be resolved before claiming exact
profile/default parity.

### F3 display (`ModF3Display`)

Source: `ModF3Display.java:12-20`.

| Node | Type | Default | Range/notes |
| --- | --- | --- | --- |
| `enabled` | boolean | false | module state |
| `enter-animation-duration` | double | 0.25 | 0.0–1.0 |
| `exit-animation-duration` | double | 0.05 | 0.0–1.0 |
| `only-movers-in-f3` | boolean | true | editor preview condition |
| `text-shadow` | boolean | true | draw shadow |
| `background` | boolean | false | panel visibility |
| `background-color` | color | `#55000000` | RGBA source `Color(0,0,0,85)` |
| `label-color` | color | `#FFFFFFFF` | source color |
| `value-color` | color | `#FFFFFFFF` | source color |

This is a viable local-only candidate because it can consume Minecraft's debug
state. Its exact content, row ordering, animation easing and render phase still
need the corresponding renderer call-sites; the option class alone is not enough
to implement it 1:1.

### Coordinates (`ModCoordinates`)

Source: `ModCoordinates.java:12-22`.

| Node | Type | Default | Range/notes |
| --- | --- | --- | --- |
| `enabled` | boolean | true | module state |
| `scale` | float | 1.0 | 0.25–5.0 |
| `text-shadow` | boolean | true | draw shadow |
| `show-while-typing` | boolean | true | chat/input condition |
| `background` | boolean | true | panel visibility |
| `border` | boolean | false | panel border |
| `border-thickness` | float | 0.5 | 0.5–3.0 |
| `decimal-coordinates` | boolean | false | formatting |
| `move-children-individually` | boolean | false | editor layout |
| `background-color` | color | `#6F000000` | RGBA source `Color(0,0,0,111)` |
| `border-color` | color | `#9F000000` | RGBA source `Color(0,0,0,159)` |

The Minecraft source supplies position, dimension and player-coordinate data, so
this is the highest-priority new HUD candidate after the FPS contract. It must
not be exposed in the native browser until its settings and renderer are real.

`NativeCoordinatesSettings` now provides a tested, detached transaction model for
all eleven existing camelCase config fields: query/typed lookup, copy, update and
per-field reset, source numeric limits, static ARGB/HSV/opacity patches and config
round trips. Its catalog follows declaration order, **not** a claimed GUI
hierarchy, and exposes no unproven slider increments. Sixty focused JUnit cases
pass. `moveChildrenIndividually` is persisted but still not implemented by the
runtime editor, so the adapter does not promote Coordinates into the browser.

### Direction HUD (`ModDirectionHud`)

Source: `ModDirectionHud.java:12-31`.

| Node | Type | Default | Range/notes |
| --- | --- | --- | --- |
| `enabled` | boolean | true | module state |
| `scale` | float | 1.0 | 0.25–5.0 |
| `width` | float | 280.0 | 168.0–448.0 |
| `text-shadow` | boolean | false | draw shadow |
| `bold-directions` | boolean | false | cardinal styling |
| `background` | boolean | false | panel visibility |
| `border` | boolean | false | panel border |
| `border-thickness` | float | 0.5 | 0.5–3.0 |
| `show-with-tab` | boolean | false | tab condition |
| `show-marker` | boolean | true | marker visibility |
| `show-marker-value` | boolean | true | marker value |
| `show-waypoints` | boolean | true | waypoint integration |
| `show-teammates` | boolean | true | player integration |
| `show-external-markers` | boolean | true | Markers dependency |
| `background-color` | color | `#6F000000` | RGBA source `Color(0,0,0,111)` |
| `border-color` | color | `#9F000000` | RGBA source `Color(0,0,0,159)` |
| `marker-color` | color | `#FFFFFFFF` | source color |
| `direction-color` | color | `#FFFFFFFF` | source color |
| `use-legacy-style` | boolean | false | deprecated source option |

The marker and waypoint options are dependency-sensitive. A local port can
implement the compass first, but must make unavailable marker integrations
explicit rather than render fake waypoint data.

### Armor status (`ModArmorstatus`)

Source: `ModArmorstatus.java:12-31`. This module is local-data friendly, but
requires item-stack rendering and a decision about whether the original armor
slot placement is preserved or exposed through the existing F9 editor.

| Group | Nodes |
| --- | --- |
| State/layout | `enabled`, `scale`, `move-armor-individually`, `show-while-typing` |
| Durability | `hide-unbreakable-durability`, `item-damage`, `armor-damage`, `max-damage`, `static-damage-colors` |
| Labels | `item-name`, `item-count`, `text-shadow`, `damage-overlay` |
| Colors | `name-text-color`, `highest-color`, `high-color`, `medium-color`, `medium-low-color`, `low-color`, `lowest-color` |

## First renderer trace: Coordinates

The readable option class is only half of a deobfuscation. The corresponding
native renderer was traced to:

```text
../decompiled/render-complete/readable/com/moonsworth/lunar/client/
OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/
OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java
```

Important evidence:

| Source lines | Recovered behavior |
| --- | --- |
| 27–50 | Module state, options and displayed values are registered. X/Z use player position; Y uses bounding-box minimum Y; C uses unculled/max render counts; Biome and Direction are additional rows. |
| 52–64 | Module ID is `COORDINATES`; default native widget is width `10`, height `24`, anchor `TOP_LEFT`; six display children are registered. |
| 68–75 | Native settings hierarchy is GENERAL plus COLORS; background contains Border and border thickness; move-children and decimal controls are separate; copy-coordinates keybind is a real action. |
| 76–86 | Copy action is suppressed while chat is open, formats integer XYZ, writes to clipboard and emits the original notification. |
| 89–110 | Decimal mode truncates to two decimal places; non-decimal mode uses the shared number formatter. |
| 114–120 | Direction uses eight compass sectors, adds 22.5 degrees, wraps 360 and indexes `N, NE, E, SE, S, SW, W, NW`. |
| 136–178 | The HUD is suppressed while chat is open unless `show-while-typing`; it renders when any row is enabled, otherwise its size is zero. |
| 180–197 | Background and border render before content. Horizontal mode lays rows left-to-right; vertical mode stacks rows with font-height plus two-unit spacing. |
| 198–269 | Horizontal output includes optional `X:`, `Y:`, `Z:`, `C:` labels, separators, cardinal direction and debug count. Marker plus/minus annotations depend on direction/waypoint state. |
| 270–371 | Vertical output stores per-row baselines, renders the optional biome row and direction row, places the compass marker and uses the source-specific spacing adjustments. |
| 372–374 | The final widget bounds are the measured content width plus five units and the mode-dependent height. |

This trace establishes a local implementation order: first XYZ/C/Direction with
real Minecraft state, then Biome and marker dependencies, then copy-keybind and
vertical/horizontal layout. It does **not** justify displaying `COORDINATES` in
the browser before those renderer/state adapters exist.

## Obfuscation mapping layers

There are three different naming layers and they must not be mixed:

1. **Readable Apollo module classes** — `com.lunarclient.apollo.mods.impl.Mod*`.
   These contain typed option nodes and are the source of the tables above.
2. **Obfuscated native Java UI/render classes** — long names under
   `com.moonsworth.lunar.client.*`. Their aliases, line ranges and recovered
   constants are maintained in `NATIVE-GUI-EVIDENCE.md` and
   `FIDELITY.md`.
3. **Canonical web bundle symbols** — minified JS modules and routes in
   `ui-recovery/canonical/*`. They are byte-identified snapshots, not source
   maps and not evidence that all Java providers are available.

The module ID (`coordinates`, `direction-hud`, etc.), the option node and the
native renderer class are separate contracts. A class-name match alone is never
used to infer rendering behavior.

## Implementation gates

| Gate | Meaning |
| --- | --- |
| `SOURCE_DECLARED` | readable module/options class exists |
| `SOURCE_RENDER_TRACED` | renderer call-sites and conditions are mapped |
| `LOCAL_RUNTIME_READY` | Minecraft state and hooks exist locally |
| `MODEL_TESTED` | defaults/ranges/reset/serialization have tests |
| `PRODUCTION_SMOKED` | installed JAR exercises the real callbacks |
| `FRAMEBUFFER_COMPARED` | paired original-vs-port reference exists |

Current FPS native settings and the nine local browser cards are
`SOURCE_RENDER_TRACED`, `MODEL_TESTED` and `PRODUCTION_SMOKED`. They are not
`FRAMEBUFFER_COMPARED`. The other source modules remain `SOURCE_DECLARED` or
at an explicitly documented intermediate evidence level; only candidates with
local runtime inputs will be promoted to implementation.

## Next implementation order

1. Keep the FPS/Coordinates anchor and runtime position semantics aligned with
   the recovered calculator; full editor parity remains separate.
2. Keep the typed local module registry limited to modules whose renderer,
   settings and persistence are implemented.
3. Complete Coordinates provider coverage and native editor behavior without
   inventing C/Biome/waypoint data.
4. Expand F3 Display and Direction HUD from their current traced runtime/cards
   to full child-placement/editor parity; unavailable marker providers remain
   explicit.
5. Complete Armor Status editor placement and any remaining item-provider gates.
6. Continue module-by-module; do not generate visual placeholder cards.

This staged order is how the project can approach 1:1 behavior without claiming
that static decompiled declarations are already a functioning Lunar client.
