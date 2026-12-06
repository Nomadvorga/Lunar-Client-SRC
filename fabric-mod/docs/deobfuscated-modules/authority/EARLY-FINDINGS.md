# Source catalog: early allocation findings

Worker 7, 2026-12-06. Static inspection only; no production edits, Gradle, game launch or original execution.

The expanded user scope supersedes the older Inventory/Pack-only scope in `docs/INVENTORY-PACK-WORKPLAN.md` and `modules-deobf/README.md`. These historical files are preserved.

* **92 Apollo inventory IDs**, with **89 mapped native owners** and three unresolved IDs (`neu`, `sba`, `uhc-overlay`). An owner match is not implementation acceptance.
* **83 historical portable implementations accepted** = the first 60 plus 23 audited Batch 03 deliveries. `modules-deobf/verification/coordinator/preflight-83.json` records only preliminary compatibility: 246 main sources, 89 passing suites, final89Build=false. This is not a Fabric completion count.
* The remaining mapped IDs are `skyblock`, `inventory-mod`, `pack-organizer`, `rewind`, `replaymod`, `mumble-link`. They contain readable Java and scoped receipts. `replaymod` is a wrapper requiring an external engine; `mumble-link` owns Java policy and explicitly lacks JNI/shared-memory implementation. Their group is not globally promoted.
* Inventory now has qualified concrete source-owned policy acceptance (3,924 checks), but broad local/full/native/pixel flags remain false. Pack has bounded fixed-graph policy acceptance (768,321 checks); broad local/full/native/pixel flags remain false. Neither receipt promotes the 83 historical count.
* `neu`, `sba`, `uhc-overlay` contain investigation/evidence packages, not portable implementation classes. UHC's historical migration to Item Customizer is not a recovered standalone UHC renderer.

Portable authoring paths are `modules-deobf/modules/<id>/src/main/java/dev/lunarmodules/**`; shared dependencies are `modules-deobf/{api,core,render}/src/main/java/**`. Module readmes and `NATIVE-BOUNDARIES.md` state unresolved adapter responsibilities. The final qualified Inventory/Pack source export is `modules-deobf/build/inventory-pack-deliveries/20261206-115940-06372359/`.

Existing Fabric implementations live under `fabric-mod/src/{main,client}/java/dev/renderhud/`. These predate the new portable import. The Fabric menu catalog `SourceDerivedModuleCatalog.java` explicitly separates option declarations from renderer/event ownership. The main HUD/runtime and dedicated adapters should be reconciled per module; matching a registry ID alone is insufficient. Alias: portable `armorstatus` maps to existing Fabric browser ID `armor-status`.

Audited Batch 03 allocation sets (23 total):

1. `waypoints`, `worldedit-cui`, `item-customizer`
2. `markers`, `audio-subtitles`, `shulker-preview`
3. `chat`, `auto-text-hotkey`, `auto-text-actions`
4. `minimap`, `item-tracker`, `scrollable-tooltips`
5. `hypixel-mod`, `hypixel-bedwars`, `quickplay`
6. `screenshot`, `sound-changer`, `kill-sounds`
7. `tier-tagger`, `team-view`, `nick-hider`
8. `radio`, `waila`

The completed [machine-readable source/path/hash/Fabric mapping](../SOURCE-CATALOG.json) and [catalog report](../SOURCE-CATALOG.md) cover all 92 IDs. The [original authority audit](ORIGINAL-AUTHORITY.md) preserves the unknown floor-body and actual Pack consumer boundaries; its fresh scan also identifies Direction HUD consumers of the float floor bridge.
