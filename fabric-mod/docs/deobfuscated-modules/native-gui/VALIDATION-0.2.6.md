# Native GUI and visible settings 0.2.6 validation

The exact 0.2.6 artifact has passed the settings matrix, visual suite, native GUI
and production transformation. Delivery remains pending until its production
graphical smoke and current-artifact installer fixtures pass. Diagnostic runs
from December 7 are not final-artifact evidence. The December 8 preflight found
no installed `render-hud-*.jar` in the Prism target; it currently contains Fabric
API and a separate Laby GUI mod. Delivery requires explicit fresh installation
without replacing the unrelated mod.

## Current candidate — December 8

`build/libs/render-hud-0.2.6.jar`, 72,334,169 bytes, SHA-256
`c067534b9afa245ecbfdb9b034d47518e8dfd68e3d48582ce80864f7a2bb1b69`.
Java 21 `deliveryAdapterChecks test webModuleSettingsChecks verifyDistribution
check` passed; 860 JUnit cases, zero failures/errors, one optional Windows
symlink skip. Adapter counts are 98 page, 195 schema, 57 native, 107 WAILA,
14 Radio and 231 global checks; five browser preference checks. Distribution
retains the exact resource counts below. Production transform passed in
`transform-0.2.6-20261208-c`, exit 0, no timeout.
The original embedded HOME and SETTINGS also passed `nativeMenuSmoke`, with the
artifact hash checked again afterward. Seven Node regression cases and the
PowerShell restoration fixtures passed. The archive validates every run and its
process completion before copying any receipts; an interrupted-input rejection
probe confirmed that it creates no partial destination.

`settings-0.2.6-20261208-c` was interrupted by the outer shell's 120-second
limit and has no completed process receipt; it is diagnostic only. The fresh
replacement `settings-0.2.6-20261208-d` passed all 102 scenes and 106 assertions,
with exit 0 and no timeout. Its independent exact-decimal verifier passed with
`--require-native --require-artifact`: all 99 registered roots completed and
restored. Direct dispositions: 6,857 passed, 12 unavailable, 36 unsupported;
native input: 5,940 passed, 964 unavailable, one unsupported. Unavailable and
unsupported rows are inventoried separately and do not count as option passes.
Of the 36 direct unsupported rows, 35 are key bindings that require the owner's
capture API. Native key capture passed for 33; the two custom Keystrokes bindings
were hidden by their actual ancestor predicate in this fixture and remain
unverified here. The remaining row is Pack Organizer's resource-pack navigation
action, which the scalar-mutation matrix inventories without invoking.
The 12 direct unavailable rows are five Inventory grid controls exposed through
each of two routes (ten rows), Radio's unavailable marquee animation, and Tier
Tagger's game-mode selector without local provider metadata. The 964 native
unavailable rows include predicate-hidden descendants; they do not establish
input coverage for every possible visibility branch.
The per-root reports and `evidence/settings-independent-verification.txt` retain
the complete accounting. Particle Changer completed all 1,089 options; Item
Customizer completed all 3,125. Radio, Tier Tagger, Hotkey, Kill Sounds, TPS and
the shared Inventory owner all passed their attempted transactions and restored.

The accepted matrix uses a 1,800-second overall game limit,
900 seconds per root and 960 seconds per scene. The general scene runner now
accepts that configured duration instead of silently capping it at 120 seconds;
its default and all value/input/restoration assertions are unchanged.

The latest Prism preflight found `laby-gui-fabric-1.21.4-0.2.0.jar`, SHA-256
`ee0950d27d011caf541a35ab4a35af0bb118c17b654d7f9952c0572bb5d42845`,
in place of the earlier 0.1.1 file. Preserve this current unrelated artifact,
Fabric API, disabled mods and all current configuration bytes during delivery.

The replacement visual run `visual-0.2.6-20261208-e` passed 221 scenes and 739
assertions using the same JAR and five seconds of framebuffer stabilization
before each capture; exit 0, no timeout. Independent saved-PNG verifiers passed
for all 28 HUD modules/112 frames, six world styles, and 12 Pack Display cases
with 1,116 icon pixel samples. Original Waypoints passed 52 scenes/78 assertions;
Shiny Pots passed nine scenes/35 assertions. Owner, file, camera and resource-pack
restoration gates passed with the associated runtime scenes.

Independent world counts (second-color thin → wide): Block Outline 732 → 2,192;
Hitbox 748 → 2,251; Chunk Grid 6,758 → 19,102; Inner 403 → 1,200;
Outer 866 → 2,604; Crosshair 64 → 144 → 432 for increased thickness.
Stale first-color pixels were zero in all six replacement frames.
Native GUI `native-0.2.6-20261208-a` passed all 24 scenarios, 394 assertions and
22 framebuffer screenshots; exit 0, no timeout. Independent
`Verify-Evidence.cjs` verification passed after shutdown, including artifact/run
identity, PNG hashes/decoding, owner/disk transactions and original file bytes.
Its gallery and `evidence/native-independent-verification.json` retain the result.

The current-artifact installer fixture attempt stopped at the installer's
`Minecraft is still running` guard: a Prism `javaw.exe` client was active. It
created only a synthetic fixture and changed no real Prism files. This attempt
does not count as a passing installer run. Production graphical smoke, the five
installer fixtures and real installation remain pending until Minecraft closes.
Do not terminate that separate client or bypass the installer guard.

`build/delivery-evidence-0.2.6-20261208/accepted-runtime-archive/archive.json`
indexes 686 copied receipts for the completed settings, visual, native GUI and
transform runs. Every copied file was compared by SHA-256 with its source.
Interrupted/superseded runs and the blocked installer attempt are excluded;
this archive does not claim production graphical or installation acceptance.
The final review also reconfirmed the artifact's size/hash, the two frozen
runtime harness hashes and the existing 860-case JUnit result accounting.

## Superseded candidate evidence

`build/libs/render-hud-0.2.6.jar`, 72,328,252 bytes, SHA-256
`2d872ceb1d440b0616d09fc250c28322ce9594363fbb3183ad5f6705d3fb90b1`.
This candidate is superseded after the full settings matrix exposed persistence
defects. Its passing visual/transform results below are retained as diagnostics;
they cannot validate the replacement artifact.

| Completed check | Result |
| --- | --- |
| Java 21 candidate checks | PASS: `deliveryAdapterChecks test webModuleSettingsChecks verifyDistribution`, then `check nativeMenuSmoke` with no source or artifact changes |
| JUnit | 858 cases; zero failures/errors; one optional Windows symlink case skipped |
| Delivery adapters | 98 page, 195 schema, 57 native adapter, 107 WAILA, 13 Radio and 231 global checks; five browser preference checks |
| Original embedded menus | HOME and SETTINGS smoke passed; 44 web module settings contract checks |
| Distribution resources | 220 exact original icons, 41 exact recovered shaders, 48 original panorama faces and 954 embedded runtime files retained; 14 mixin configs/refmaps, 158 mixin classes |
| Waypoints JavaScript and evidence tooling | 7 Node tests passed, including committed React form selection after alternate-tree updates; PowerShell launcher restoration fixtures and syntax for all four delivery scripts passed |
| Production transform | PASS: `tools/production-smoke/run/0.19.5/transform-0.2.6-20261208-b/result.json`; exact candidate SHA-256; exit 0; no timeout |
| Installer fixtures | Five synthetic-instance cases passed using archived accepted 0.2.5 receipts: fresh opt-in, fresh install, backed-up upgrade, renamed duplicate identity and multiple previous JAR rejection; configuration and unrelated mod bytes retained |
| Visual suite | PASS: `tools/inventory-pack-smoke/run/visual-0.2.6-20261208-d`; 221 scenes and 739 assertions; production intermediary client; exit 0, no timeout; exact candidate SHA-256 |
| Independent HUD pixels | PASS: 28 modules, 112 PNGs; exact palette/source pixel counts and bounds; owner/file restoration passed |
| World pixels | PASS: all six style cases (Block Outline, Hitbox, three Chunk Borders families, Crosshair); independent saved-PNG color/width counts agree; all camera/owner/file/fixture restoration gates passed |
| Original Waypoints | PASS: 78 assertions for navigation, original form input, save/reopen, validation/cancel, delete confirmation and restored persistence |
| Pack Preview | PASS: 12 editor/live/default/user/priority cases, 18 restoration receipts; independent Pillow recount of 1,116 saved-PNG icon samples |
| Shiny Pots | PASS: nine native hotbar/inventory scenes and 35 assertions; square/bottle, front/behind, default/healing colors, slot border and cleanup |

The previous candidate (`1a5ff04fff81cd15b93a32412c0c3049103945b4b65213071d7bef2adcd7731d`)
completed 220 visual scenes but failed Waypoints validation/cancel checks and the
Pack Preview blank-frame classification. Its successful HUD pixel recount and
production transform are diagnostic evidence only. They do not validate this JAR.

That candidate's `visual-0.2.6-20261208-c` run completed all 221 scenes,
but an advancement toast contaminated the FPS thickness frame and failed its
scale comparison (one failed assertion out of 739). That directory is excluded
from acceptance. The isolated launcher now disables the tutorial and uses the
shortest supported vanilla notification duration (0.5); the replacement
`visual-0.2.6-20261208-d` run waited five seconds before each capture and passed. These are
test-profile changes only; the artifact and pixel requirements are unchanged.

The `settings-0.2.6-20261208-b` matrix completed 102 scenes but failed 12 of 99
roots. Particle Changer (1,089 options) and Item Customizer (3,126 discovered
options) exceeded the 115-second per-root limit. Other failures exposed sparse
hotkey numbering, local Radio audio reload, supplemental enum metadata,
Tier Tagger load lifecycle, TPS enablement and whole-profile Inventory color
reload. Restoration failures also occurred for Kill Sounds, Tier Tagger and
the shared Inventory owner. This run is excluded from acceptance.

## Changes under verification

- Shiny Pots uses ordered native item passes and an alpha-scaled additive
  highlight. Color, bottle/square masks, front/behind passes and entire-slot
  highlighting have separate framebuffer comparisons.
- Pack Display shares native selection, reload and texture state between the
  gameplay HUD and editor. Required mod resource packs do not replace the
  player's selected pack. Real native resource-pack fixtures test icon drawing,
  icon removal, default resources and FIRST/LAST priority.
  This preview is the selected pack's HUD icon/title/description. The resource-pack
  selection menu remains Minecraft's list of pack icons and metadata; a content
  preview panel for block/item/armor textures is not implemented.
- The WAYPOINTS tab and waypoint edit entry points open the frozen original
  Navigator and Create/Edit Waypoint components. The existing catalog, manager
  and file store handle staged edits, validation, object identity and saving.
  Separate native fallback checks remain available.
- Reopening the standalone original waypoint form first unmounts its prior route
  and waits for the original router acknowledgement. Save reads the committed
  React form tree. The frozen waypoint harness remains byte-identical.
- Settings pages refresh live bindings, enforce proven numeric bounds, preserve
  fractional NUMBER input and validate signed/unsigned packed ARGB. WAILA saves
  its seven painter colors. Radio's host marquee limitation is visible in both
  settings interfaces.
- Persisted JSON payloads use exact decimal `BigDecimal` comparison; the
  independent settings verifier uses exact Python `Decimal` receipt values.
- Stopwatch's adapter preserves the active shared painter's text alignment for
  both timer and stopwatch children, alongside the original source codec.
  Built-in Keystrokes children omit unused custom label/binding fields; actual
  custom children retain both controls.
- Chunk line positions and directions are transformed before submission so the
  native line shader calculates fog from camera-relative coordinates.
- Host adapters retain empty hotkey row IDs, restore Radio audio preferences
  without playback, publish actual enum domains and resolve local Tier Tagger
  game modes only from metadata. Whole Inventory profile loads reset nested color
  preferences before the source loader using a host configuration trait. Kill
  Sounds captures defaults after its file discovery; TPS synchronizes its live
  enablement with the exposed HUD switch.

## Required final evidence

| Check | Acceptance |
| --- | --- |
| Project checks and delivery adapters | Successful Java 21 `check`, `deliveryAdapterChecks`, `nativeMenuSmoke`, `webModuleSettingsChecks` and distribution verification |
| HUD styles | Real source painter visibility, configured palette replacement, supported border thickness and framebuffer scale growth, followed by owner/file restoration |
| World styles | Block Outline, Hitbox, Chunk Borders and Crosshair pixel comparisons with a fixed camera and restoration |
| Original Waypoints | Native tab navigation, original editor fields, native input, staged save/cancel, validation, delete confirmation and persistence |
| Pack preview | Native default and fixture profiles, completed resource reload, editor/live icon pixels, toggle/priority comparisons and restoration |
| Shiny Pots | Nine hotbar/inventory baseline and highlight scenes |
| Settings matrix | All 99 registered roots accounted; real page mutation, owner/disk reload and separate native input receipts; unavailable options reported separately |
| Native GUI compatibility | Independent native GUI verifier, screenshot hashes and post-shutdown file restoration |
| Production | Separate transformation and graphical menu checks for the same installed JAR SHA-256 |

## Reproduction

Run from `fabric-mod` in PowerShell 7 with Java 21. Every run directory must be
new. The baseline is an isolated production offline profile with installed
Minecraft/Fabric dependencies and assets.

```powershell
$env:JAVA_HOME = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
.\gradlew.bat -I tools/native-gui-delivery/adapter-checks.init.gradle deliveryAdapterChecks check nativeMenuSmoke webModuleSettingsChecks verifyDistribution --console=plain
$baseline = 'tools/production-smoke/run/0.19.5/full-0.2.5-20261207-b/launch.args'
$jar = 'build/libs/render-hud-0.2.6.jar'
$java = "$env:JAVA_HOME/bin/java.exe"

& tools/inventory-pack-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $jar -Java $java -RunDirectory tools/inventory-pack-smoke/run/unique-visual-run -TimeoutSeconds 1800 -ScenePrefixes '002-runtime-module-owners,style-hud-,style-world-,waypoint-web-,pack-preview-,visual-potion-,visual-fixture-cleanup' -JvmArguments '-Drenderhud.evidence.sceneTimeoutSeconds=120','-Drenderhud.evidence.settleMillis=5000' -AllowIncompleteCoverage
$hash = (Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant()
py -3 ../tools/hud-style-runtime/verify.py tools/inventory-pack-smoke/run/unique-visual-run/evidence --require-artifact $hash --output tools/inventory-pack-smoke/run/unique-visual-run/evidence/hud-independent-verification.json
py -3 ../tools/hud-style-runtime/verify-world.py tools/inventory-pack-smoke/run/unique-visual-run/evidence --require-artifact $hash --output tools/inventory-pack-smoke/run/unique-visual-run/evidence/world-independent-verification.json
py -3 ../tools/pack-preview-runtime/verify.py tools/inventory-pack-smoke/run/unique-visual-run/evidence --require-artifact $hash --output tools/inventory-pack-smoke/run/unique-visual-run/evidence/pack-independent-verification.json

& tools/inventory-pack-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $jar -Java $java -RunDirectory tools/inventory-pack-smoke/run/unique-matrix-run -TimeoutSeconds 1800 -ScenePrefixes '002-runtime-module-owners,990-settings-runtime-,991-settings-runtime-' -JvmArguments '-Drenderhud.moduleSettingsRuntimeEvidence=true','-Drenderhud.moduleSettingsRuntimeEvidence.timeoutSeconds=900','-Drenderhud.evidence.sceneTimeoutSeconds=960' -AllowIncompleteCoverage
$hash = (Get-FileHash $jar -Algorithm SHA256).Hash.ToLowerInvariant()
py -3 ../tools/module-settings-runtime/verify.py tools/inventory-pack-smoke/run/unique-matrix-run/evidence/module-settings-runtime/result.json --require-native --require-artifact $hash

& tools/native-gui-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $jar -RunDirectory tools/native-gui-smoke/run/unique-gui-run -TimeoutSeconds 600
& $java tools/production-smoke/ProductionSmoke.java --jar $jar --loader 0.19.5 --mode transform --offline --run-directory tools/production-smoke/run/0.19.5/unique-transform-run
& $java tools/production-smoke/ProductionSmoke.java --jar $jar --loader 0.19.5 --mode full --offline --timeout 600 --run-directory tools/production-smoke/run/0.19.5/unique-full-run
```

Run graphical clients sequentially and allow the outer shell more time than the
game watchdog (780 seconds for the 600-second native/production commands above;
1,980 seconds for the 1,800-second visual/settings commands). All real Minecraft
clients must be closed before installer fixtures or real installation.

## Interpretation limits

Framebuffer comparisons establish visible effects for their rendered modes.
Settings mutation, save/reload and renderer receipts alone do not establish
visible effects. HUD style scenes call the registered editor painter in a joined
world; Pack Display also has separate normal gameplay HUD observations. Native
input is synthetic Screen/WebOSR input.

Item Tracker uses fixed source formatting colors and publishes no editable
palette. Its GPU checks require visible source pixels and scale growth. Hidden
branches, remote server providers, Hypixel/Apollo/SkyBlock/replay identities,
original-client pixel equivalence and compressed Badlion import retain their
documented limits. Radio titles use ellipsis because the host lacks the source
marquee compositor.

Selected module-evidence runs retain `completeCoverage=false` and `passed=false`
when existing provider/fidelity blockers remain. Acceptance of the selected
checks requires completed scenes, `assertionsPassed=true`, exact artifact
identity and the corresponding independent verifier. Interrupted diagnostic
runs never count as passing evidence.
