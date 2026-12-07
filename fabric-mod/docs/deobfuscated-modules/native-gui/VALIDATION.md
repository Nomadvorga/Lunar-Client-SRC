# Native GUI 0.2.5 validation — 2026-12-07

The delivered artifact is `build/libs/render-hud-0.2.5.jar`, **72,105,997 bytes**,
SHA-256 **`ba4f49e91846cdb5f8074f64077a1c3ffc59ebce6a740bb0640df9660489791f`**.
Every final runtime report below names this hash. Earlier attempts remain in
their original local run directories and are not substituted for these results.

## Completed checks

| Check | Result | Retained evidence |
| --- | --- | --- |
| Java 21 client compilation, JUnit, production packaging | PASS; 841 JUnit cases, zero failures/errors, one optional Windows symlink case skipped | Local `build/test-results/test`; distribution invariants below |
| Standalone adapter checks | PASS; 54 recovered-page assertions, 41 schema assertions, 41 native-adapter assertions, 231 global checks covering 103 controls, five browser-delta checks | Reproduction task below; these are separate from JUnit |
| Production native GUI | PASS; 24 scenarios, 397 assertions, 22 real framebuffer PNGs; live owner/disk comparisons and restoration before and after shutdown | [GUI gallery](../../evidence/production-0.2.5/native-gui/evidence/index.html), [report](../../evidence/production-0.2.5/native-gui/evidence/result.json), [process](../../evidence/production-0.2.5/native-gui/process.json) |
| Production settings | PASS; 99 inspected pages, 32,555 assertions, 14 framebuffer PNGs, no outstanding restorations | [Settings gallery](../../evidence/production-0.2.5/settings/evidence/index.html), [report](../../evidence/production-0.2.5/settings/evidence/result.json) |
| Targeted world scenes | Scene/assertion/process verification PASS with incomplete coverage; 44 scenes, 121 assertions, 44 framebuffer PNGs; 15 recorded blockers | [World report](../../evidence/production-0.2.5/world/evidence/result.json), [owners](../../evidence/production-0.2.5/world/evidence/runtime-owners.json), [process](../../evidence/production-0.2.5/world/process.json) |
| Production transform, Loader 0.19.5 | PASS; intermediary namespace, exit code zero, no timeout | [Transform report](../../evidence/production-0.2.5/transform/result.json), [target details](../../evidence/production-0.2.5/transform/transform-result.json) |
| Full production menu launch, Loader 0.19.5 | PASS; original web home/language, native MODS/settings and editor reopen; exit code zero, no timeout | [Full report](../../evidence/production-0.2.5/full/result.json), [menu checks](../../evidence/production-0.2.5/full/game/menu-smoke/result.json) |
| Evidence tooling | Four Node tests PASS; PowerShell launcher syntax and byte restoration checks PASS | `tools/native-gui-smoke/Tooling.test.cjs`, `Tooling.Tests.ps1` |
| Prism installation | PASS; installed SHA matches; all 711 configuration/options/instance files byte-identical | [Installation receipt](../../evidence/production-0.2.5/prism-installation.json) |

Distribution verification retained 41 recovered shader assets byte-for-byte
outside native shader discovery, three native shader resources, three Minecraft
resources, 14 registered mixin configurations/refmaps, 158 mixin classes, all 48
panorama faces, exact curtain audio and all 954 embedded runtime files. It also
compared all **220 original feature/sort icons** with the native resource copies.

The GUI run exercised the normal queued Right Shift binding, actual HUD drag
handlers, MODS settings/back/editor navigation, global settings and key capture,
and staged Waypoints edits. It covered create/edit/save/visibility, nested
sliders/choice arrows/ARGB/HSV/opacity, invalid coordinates, blank/duplicate
names, fresh page mounting, deletion cancellation and confirmation. Invalid
changes preserved both the manager and exact saved bytes.

World evidence moved and reloaded FPS, Coordinates, Direction HUD, Armor Status,
Cooldowns, Keystrokes, Totem Counter, Item Counter, Stopwatch, Audio Subtitles and
WAILA. It compared the owner, saved configuration and actual repainted placement,
then restored the original owners/configs. WAILA's live chat placement was checked
separately. Additional scenes covered Pack Organizer's incompatible pack filter,
all three Shiny Pots slot modes, Chunk Borders visibility and actual colors in
all three native vertex passes, and Waypoints projection under camera rotation.

Representative frames were inspected for the native editor, original browser
icons, general settings, nested waypoint color picker, invalid-input notice,
WAILA in chat, recolored Chunk Borders, rotated waypoint labels, Pack Organizer's
filtered list and the three Shiny Pots modes, plus the production home/editor
captures. This is a targeted visual review, not an
automated original-client fidelity comparison.

## Reproduction

Run from `fabric-mod` in PowerShell 7 with Java 21. The launchers require a local
production offline baseline containing one JSON argument string per line and
installed vanilla/Fabric libraries and assets. Each run directory must be fresh.

```powershell
$env:JAVA_HOME = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot'
.\gradlew.bat compileClientJava test verifyDistribution --console=plain
.\gradlew.bat -I tools/native-gui-delivery/adapter-checks.init.gradle deliveryAdapterChecks --console=plain
node --test tools/native-gui-smoke/Tooling.test.cjs
& tools/native-gui-smoke/Tooling.Tests.ps1

$baseline = 'tools/production-smoke/run/0.19.5/full-0.2.5-20261207-b/launch.args'
$jar = 'build/libs/render-hud-0.2.5.jar'
& tools/native-gui-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $jar -RunDirectory tools/native-gui-smoke/run/unique-gui-run
& tools/lunar-settings-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $jar -RunDirectory tools/lunar-settings-smoke/run/unique-settings-run

$prefixes = '002-runtime-,delivery-,140-,141-,150-,151-,152-,world-010-,world-040-,world-041-,world-042-,world-090-,302-navigation-,305-navigation-,308-navigation-,visual-potion-,visual-fixture-cleanup'
& tools/inventory-pack-smoke/Invoke-Evidence.ps1 -BaseArguments $baseline -Artifact $jar -RunDirectory tools/inventory-pack-smoke/run/unique-world-run -TimeoutSeconds 480 -ScenePrefixes $prefixes -AllowIncompleteCoverage
& "$env:JAVA_HOME/bin/java.exe" tools/production-smoke/ProductionSmoke.java --jar $jar --loader 0.19.5 --mode transform --offline --run-directory tools/production-smoke/run/0.19.5/unique-transform-run
& "$env:JAVA_HOME/bin/java.exe" tools/production-smoke/ProductionSmoke.java --jar $jar --loader 0.19.5 --mode full --offline --run-directory tools/production-smoke/run/0.19.5/unique-full-run
```

The final local run IDs are `0.2.5-20261207-c` (GUI), `0.2.5-20261207-f`
(settings), `delivery-0.2.5-20261207-e` (world), `transform-0.2.5-20261207-f`
and `full-0.2.5-20261207-e` (production). The committed
[archive manifest](../../evidence/production-0.2.5/archive.json) pins 161 report,
state and image files copied byte-for-byte from those runs. Their embedded
absolute paths retain the original provenance. Worlds, libraries and installed
test JARs remain in the local run directories; independent launch/restoration
verification should be rerun against those complete directories.

The checked JAR is installed at
`PrismLauncher/instances/Моя/minecraft/mods/render-hud-0.2.5.jar`. The previous
0.2.4 JAR is backed up outside `mods` under
`renderhud-backups/native-gui-20261207-210751-392/`. The installer requires a
passing native GUI run and a separate passing production transform for the exact
artifact hash, verifies that Minecraft has stopped, verifies the backup and
staged artifact, and compares the configuration before and after installation.

## Coverage limits and static recovery

Input and world/provider data are synthetic; images come from Minecraft's real
framebuffer. Page remount creates new pages over the same owner, while the HUD
reload scenes also exercise the module configuration reload. These checks do
not establish physical input, all-option save/reload coverage, a complete
all-module gameplay run, or original-client pixel/runtime equivalence. The full
production mode is a menu/startup check; it is separate from world coverage.

The targeted world report deliberately retains `passed=false` and
`completeCoverage=false` despite all selected scenes/assertions passing. Fourteen
existing service/provider/fidelity blockers remain, and the selected scene
subset adds the fifteenth blocker. Examples include confirmed player hits,
remote server information, Hypixel/Apollo/team providers, STYNGR and original
hitbox geometry equivalence. Waypoint proxy/SkyBlock/replay identities and the
unfinished compressed Badlion importer retain their documented boundaries.
Global controls without a corresponding live owner remain visibly unavailable.
The newly installed artifact has not been launched through Prism itself.

The separate source recovery verifier passed for the pinned original JAR:
290 class entries, 88 readable owners, 454 source files and 3,652 matching
normalized method instruction traces. Twelve decompiler `processed twice`
warnings are retained in the original/mapped logs; no decompiler failure markers
were found. These selected classes include external dependencies and are not a
standalone compilable client. Readable aliases and normalized trace agreement
are static recovery evidence, not original-runtime behavior evidence. Reproduce
with `tools/native-gui-recovery/Verify.ps1` from the repository root.
