# Readable module source catalog

Static capture: 2026-12-06T12:51:53.566Z. Paths in the JSON are relative to the repository root. This report records source/evidence and integration obligations; it does not promote historical acceptance or assert semantic/native/pixel parity.

There are **92 inventory IDs**, **89 mapped original owners**, and **89 IDs with production portable Java** (592 module Java files). **83** IDs belong to the historical audited portable set: 60 from batches 01/02 plus 23 from batch 03. **89** is the owner-mapping count. Neither number is Fabric completion.

`inventory-mod` has qualified original-graph source-policy acceptance (3,924 checks); `pack-organizer` has bounded fixed-graph policy acceptance (768,321 checks). Both retain broad whole-feature/native/pixel limits and add zero to 83. `skyblock` and `rewind` retain recoverable local work. `replaymod` supplies a wrapper around an external engine; `mumble-link` supplies Java policy without JNI/shared-memory implementation. `neu`, `sba` and `uhc-overlay` are evidence packages without module production Java.

Historical 83 module-source hash differences at capture: **0** across 235 current module sources. Sources absent from that build: **0**. Shared support differs in **0** files from that older preliminary build. Qualified Inventory/Pack export module-source drift: **0**. See exact paths/hashes in JSON. The old build remains historical; this audit performs no new combined compilation.

Existing Fabric source has 23 concrete legacy runtimes identified, one unconnected Java policy (`freelook`), and three option/config-only modules (`nick-hider`, `toggle-sneak`, `weather-changer`). Their source files, settings screens, actual mixins/events and tests are mapped independently from portable acceptance. Existing browser IDs and registry entries alone are not implementation evidence. Portable `armorstatus` maps to Fabric `armor-status`.

Concurrent Inventory/Pack bridge work is listed separately under `concurrentBridgeSourcesAtCapture` with hashes and an explicit unverified source status. It is not promoted to a legacy runtime or validated integration by its file presence. Re-run the generator after coordinated integration to refresh this snapshot.

Primary original source statuses remain 80 VERIFIED and nine MISMATCH among the mapped owners. The latter are `chat`, `glint-colorizer`, `hypixel-mod`, `ping`, `radio`, `scoreboard`, `screenshot`, `shields`, `sound-changer`. Comparison allowances are preserved per module. Portable compilation/acceptance does not rewrite original ledger results.

The [machine-readable catalog](SOURCE-CATALOG.json) includes every production/test source path and SHA-256, local primary reference copies, original owner and historical source status, receipt hashes, frozen Inventory/Pack export comparisons, exact existing Fabric files/hooks/screens, boundary excerpts, unsupported-call candidates and remaining integration. Candidate interface/unsupported-call lines are navigation aids rather than exhaustive semantic analysis. `explicitUnsupportedSourceSites` preserves fail-explicit guards/default adapters for per-site review; a guarded external dependency does not make an entire portable module a placeholder.

The [early allocation findings](authority/EARLY-FINDINGS.md) list the eight audited Batch 03 groups. The [original authority audit](authority/ORIGINAL-AUTHORITY.md) explains the unknown floor-body and actual Pack consumer boundaries. Expanded user scope supersedes preserved Inventory-only historical prose.

| Module ID | Original unit | Java files | Portable evidence | Existing Fabric |
| --- | --- | ---: | --- | --- |
| [2d-items](../../../modules-deobf/modules/2d-items/README.md) | VERIFIED | 1 | audited portable | none identified |
| [3d-skins](../../../modules-deobf/modules/3d-skins/README.md) | VERIFIED | 8 | audited portable | none identified |
| [armorstatus](../../../modules-deobf/modules/armorstatus/README.md) | VERIFIED | 3 | audited portable | runtime source; reconcile |
| [audio-subtitles](../../../modules-deobf/modules/audio-subtitles/README.md) | VERIFIED | 1 | audited portable | none identified |
| [auto-text-actions](../../../modules-deobf/modules/auto-text-actions/README.md) | VERIFIED | 1 | audited portable | none identified |
| [auto-text-hotkey](../../../modules-deobf/modules/auto-text-hotkey/README.md) | VERIFIED | 2 | audited portable | none identified |
| [block-outline](../../../modules-deobf/modules/block-outline/README.md) | VERIFIED | 4 | audited portable | none identified |
| [bossbar](../../../modules-deobf/modules/bossbar/README.md) | VERIFIED | 1 | audited portable | none identified |
| [chat](../../../modules-deobf/modules/chat/README.md) | MISMATCH | 5 | audited portable | none identified |
| [chunk-borders](../../../modules-deobf/modules/chunk-borders/README.md) | VERIFIED | 3 | audited portable | runtime source; reconcile |
| [clock](../../../modules-deobf/modules/clock/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [color-saturation](../../../modules-deobf/modules/color-saturation/README.md) | VERIFIED | 3 | audited portable | none identified |
| [combo](../../../modules-deobf/modules/combo/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [cooldowns](../../../modules-deobf/modules/cooldowns/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [coordinates](../../../modules-deobf/modules/coordinates/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [cps](../../../modules-deobf/modules/cps/README.md) | VERIFIED | 2 | audited portable | runtime source; reconcile |
| [crosshair](../../../modules-deobf/modules/crosshair/README.md) | VERIFIED | 2 | audited portable | runtime source; reconcile |
| [damage-tint](../../../modules-deobf/modules/damage-tint/README.md) | VERIFIED | 2 | audited portable | runtime source; reconcile |
| [day-counter](../../../modules-deobf/modules/day-counter/README.md) | VERIFIED | 2 | audited portable | runtime source; reconcile |
| [direction-hud](../../../modules-deobf/modules/direction-hud/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [f3-display](../../../modules-deobf/modules/f3-display/README.md) | VERIFIED | 3 | audited portable | runtime source; reconcile |
| [fog](../../../modules-deobf/modules/fog/README.md) | VERIFIED | 1 | audited portable | none identified |
| [fov](../../../modules-deobf/modules/fov/README.md) | VERIFIED | 1 | audited portable | none identified |
| [fps](../../../modules-deobf/modules/fps/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [freelook](../../../modules-deobf/modules/freelook/README.md) | VERIFIED | 4 | audited portable | Java policy; wire game |
| [glint-colorizer](../../../modules-deobf/modules/glint-colorizer/README.md) | MISMATCH | 2 | audited portable | none identified |
| [hit-color](../../../modules-deobf/modules/hit-color/README.md) | VERIFIED | 1 | audited portable | none identified |
| [hitbox](../../../modules-deobf/modules/hitbox/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [horse-stats](../../../modules-deobf/modules/horse-stats/README.md) | VERIFIED | 1 | audited portable | none identified |
| [hurt-cam](../../../modules-deobf/modules/hurt-cam/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [hypixel-bedwars](../../../modules-deobf/modules/hypixel-bedwars/README.md) | VERIFIED | 10 | audited portable | none identified |
| [hypixel-mod](../../../modules-deobf/modules/hypixel-mod/README.md) | MISMATCH | 4 | audited portable | none identified |
| [inventory-mod](../../../modules-deobf/modules/inventory-mod/README.md) | VERIFIED | 40 | qualified Inventory policy | new bridge in progress; unverified |
| [item-counter](../../../modules-deobf/modules/item-counter/README.md) | VERIFIED | 3 | audited portable | none identified |
| [item-customizer](../../../modules-deobf/modules/item-customizer/README.md) | VERIFIED | 6 | audited portable | none identified |
| [item-physics](../../../modules-deobf/modules/item-physics/README.md) | VERIFIED | 1 | audited portable | none identified |
| [item-tracker](../../../modules-deobf/modules/item-tracker/README.md) | VERIFIED | 2 | audited portable | none identified |
| [keystrokes](../../../modules-deobf/modules/keystrokes/README.md) | VERIFIED | 3 | audited portable | none identified |
| [kill-sounds](../../../modules-deobf/modules/kill-sounds/README.md) | VERIFIED | 4 | audited portable | none identified |
| [lighting](../../../modules-deobf/modules/lighting/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [markers](../../../modules-deobf/modules/markers/README.md) | VERIFIED | 6 | audited portable | none identified |
| [memory](../../../modules-deobf/modules/memory/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [menu-blur](../../../modules-deobf/modules/menu-blur/README.md) | VERIFIED | 3 | audited portable | none identified |
| [minimap](../../../modules-deobf/modules/minimap/README.md) | VERIFIED | 11 | audited portable | none identified |
| [mob-size](../../../modules-deobf/modules/mob-size/README.md) | VERIFIED | 1 | audited portable | none identified |
| [momentum](../../../modules-deobf/modules/momentum/README.md) | VERIFIED | 1 | audited portable | none identified |
| [motion-blur](../../../modules-deobf/modules/motion-blur/README.md) | VERIFIED | 3 | audited portable | none identified |
| [mumble-link](../../../modules-deobf/modules/mumble-link/README.md) | VERIFIED | 2 | Java policy; JNI absent | none identified |
| [nametag](../../../modules-deobf/modules/nametag/README.md) | VERIFIED | 3 | audited portable | none identified |
| [neu](../../../modules-deobf/modules/neu/README.md) | UNMATCHED | 0 | evidence only | none identified |
| [nick-hider](../../../modules-deobf/modules/nick-hider/README.md) | VERIFIED | 3 | audited portable | options/config only |
| [one-seven-visuals](../../../modules-deobf/modules/one-seven-visuals/README.md) | VERIFIED | 8 | audited portable | none identified |
| [overlay-mod](../../../modules-deobf/modules/overlay-mod/README.md) | VERIFIED | 7 | audited portable | none identified |
| [pack-display](../../../modules-deobf/modules/pack-display/README.md) | VERIFIED | 3 | audited portable | none identified |
| [pack-organizer](../../../modules-deobf/modules/pack-organizer/README.md) | VERIFIED | 34 | bounded Pack policy | new bridge in progress; unverified |
| [particle-changer](../../../modules-deobf/modules/particle-changer/README.md) | VERIFIED | 3 | audited portable | none identified |
| [ping](../../../modules-deobf/modules/ping/README.md) | MISMATCH | 4 | audited portable | runtime source; reconcile |
| [playtime](../../../modules-deobf/modules/playtime/README.md) | VERIFIED | 2 | audited portable | runtime source; reconcile |
| [potion-effects](../../../modules-deobf/modules/potion-effects/README.md) | VERIFIED | 2 | audited portable | none identified |
| [pvp-info](../../../modules-deobf/modules/pvp-info/README.md) | VERIFIED | 3 | audited portable | none identified |
| [quickplay](../../../modules-deobf/modules/quickplay/README.md) | VERIFIED | 3 | audited portable | none identified |
| [radio](../../../modules-deobf/modules/radio/README.md) | MISMATCH | 3 | audited portable | none identified |
| [reach-display](../../../modules-deobf/modules/reach-display/README.md) | VERIFIED | 1 | audited portable | runtime source; reconcile |
| [replaymod](../../../modules-deobf/modules/replaymod/README.md) | VERIFIED | 2 | wrapper; external engine | none identified |
| [rewind](../../../modules-deobf/modules/rewind/README.md) | VERIFIED | 121 | partial/local gaps | none identified |
| [saturation](../../../modules-deobf/modules/saturation/README.md) | VERIFIED | 1 | audited portable | none identified |
| [sba](../../../modules-deobf/modules/sba/README.md) | UNMATCHED | 0 | evidence only | none identified |
| [scoreboard](../../../modules-deobf/modules/scoreboard/README.md) | MISMATCH | 1 | audited portable | none identified |
| [screenshot](../../../modules-deobf/modules/screenshot/README.md) | MISMATCH | 7 | audited portable | none identified |
| [scrollable-tooltips](../../../modules-deobf/modules/scrollable-tooltips/README.md) | VERIFIED | 1 | audited portable | none identified |
| [server-address](../../../modules-deobf/modules/server-address/README.md) | VERIFIED | 2 | audited portable | runtime source; reconcile |
| [shields](../../../modules-deobf/modules/shields/README.md) | MISMATCH | 2 | audited portable | none identified |
| [shiny-pots](../../../modules-deobf/modules/shiny-pots/README.md) | VERIFIED | 1 | audited portable | none identified |
| [shulker-preview](../../../modules-deobf/modules/shulker-preview/README.md) | VERIFIED | 1 | audited portable | none identified |
| [skyblock](../../../modules-deobf/modules/skyblock/README.md) | VERIFIED | 158 | partial/local gaps | none identified |
| [snaplook](../../../modules-deobf/modules/snaplook/README.md) | VERIFIED | 4 | audited portable | none identified |
| [sound-changer](../../../modules-deobf/modules/sound-changer/README.md) | MISMATCH | 2 | audited portable | none identified |
| [stopwatch](../../../modules-deobf/modules/stopwatch/README.md) | VERIFIED | 7 | audited portable | none identified |
| [tab](../../../modules-deobf/modules/tab/README.md) | VERIFIED | 1 | audited portable | none identified |
| [team-view](../../../modules-deobf/modules/team-view/README.md) | VERIFIED | 2 | audited portable | none identified |
| [tier-tagger](../../../modules-deobf/modules/tier-tagger/README.md) | VERIFIED | 3 | audited portable | none identified |
| [time-changer](../../../modules-deobf/modules/time-changer/README.md) | VERIFIED | 2 | audited portable | runtime source; reconcile |
| [titles](../../../modules-deobf/modules/titles/README.md) | VERIFIED | 1 | audited portable | none identified |
| [tnt-countdown](../../../modules-deobf/modules/tnt-countdown/README.md) | VERIFIED | 1 | audited portable | none identified |
| [toggle-sneak](../../../modules-deobf/modules/toggle-sneak/README.md) | VERIFIED | 4 | audited portable | options/config only |
| [totem-counter](../../../modules-deobf/modules/totem-counter/README.md) | VERIFIED | 2 | audited portable | none identified |
| [uhc-overlay](../../../modules-deobf/modules/uhc-overlay/README.md) | UNMATCHED | 0 | evidence only | none identified |
| [waila](../../../modules-deobf/modules/waila/README.md) | VERIFIED | 7 | audited portable | none identified |
| [waypoints](../../../modules-deobf/modules/waypoints/README.md) | VERIFIED | 8 | audited portable | none identified |
| [weather-changer](../../../modules-deobf/modules/weather-changer/README.md) | VERIFIED | 2 | audited portable | options/config only |
| [worldedit-cui](../../../modules-deobf/modules/worldedit-cui/README.md) | VERIFIED | 3 | audited portable | none identified |
| [zoom](../../../modules-deobf/modules/zoom/README.md) | VERIFIED | 4 | audited portable | runtime source; reconcile |

Reproduce the static snapshot from the repository root:

```powershell
node fabric-mod/docs/deobfuscated-modules/authority/build-source-catalog.cjs
node fabric-mod/docs/deobfuscated-modules/authority/verify-source-catalog.cjs
```

The [static catalog validation](authority/CATALOG-VALIDATION.json) checks module coverage, linked file paths/hashes and report links. Concurrent Fabric edits are recorded as source drift without treating other workers’ work as a portable source failure.

The generator writes SOURCE-CATALOG.json and SOURCE-CATALOG.md; the verifier writes authority/CATALOG-VALIDATION.json. Both read source/evidence without Gradle/client launch or original execution. Historical screenshot paths are assigned only where the evidence explicitly names that module (FPS settings); menu screenshots do not certify all cards or new portable integrations. Actual new screenshot capture and final compilation belong to the coordinating integration run.
