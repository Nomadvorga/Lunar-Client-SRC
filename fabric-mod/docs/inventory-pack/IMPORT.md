# Portable source import

The Fabric main source tree now contains **all 83 historically accepted portable
modules plus the qualified latest Inventory Mod and Pack Organizer**. This is
**85 imported module IDs and 320 production Java files**: 235 historical module
files, Inventory's 40, Pack's 34 and 11 shared api/core/render files. Packages and
payload bytes remain unchanged under `dev.lunarmodules`. No original class files,
JARs, native libraries or replacement module stubs are imported.

`tools/inventory-pack/MODULE-MEMBERSHIP.json` records every imported ID, its exact
production paths/hashes, original source status, validity limits, suites and
delivery membership. It also lists the 344 unique shared resource paths/hashes.
Source membership does not certify game integration. Native adapter work under
`dev.renderhud.inventorypack` and `dev.renderhud.deobfuscated` has separate owners.

The seven excluded IDs are explicit: `skyblock` and `rewind` remain partial;
`replaymod` requires an external engine; `mumble-link` requires JNI; `neu`, `sba`
and `uhc-overlay` have unresolved owners and no implementation. These are not
counted or packaged as successful modules. The denominator remains the catalog's
92 inventoried IDs / 89 readable modules, not a claim of 89 completed features.

## Exact authorities

Paths are relative to `fabric-mod` unless stated otherwise.

| Authority | SHA-256 |
| --- | --- |
| Inventory/Pack ZIP, `../modules-deobf/build/inventory-pack-deliveries/20261206-115940-06372359/inventory-pack-sources.zip` | `7c6c62bcc18c94ff1bee7b80e66fef4f705bec32c540be0e05403cfee39b4236` |
| That delivery's `result.json` | `893f8fe32dab0c043b19caf4509d1b16fe8941ea503d0671bf5079f22ec44505` |
| ZIP `DELIVERY-INPUTS.json` | `731090104844453b5a82926cd3a1d5cbea855be316b9fe4a463071d5e5b4ddae` |
| Final Inventory/Pack audit, `../modules-deobf/verification/coordinator/parallel-20261205/inventory-pack-final-audits/20261206-120231-a8f92fdf/result.json` | `1a622dbf587e454e3987e19214c2387b84bc396bf3b7d88d71108a5958e86070` |
| Frozen worker 7 catalog, `tools/inventory-pack/provenance/accepted-portable-catalog-20261206.json` | `8f235050f5f97c907bf752bb8d0126f47456d8841e68e74c6b0404d6d7c0d528` |
| Historical 83 source/build snapshot, `../modules-deobf/build/batch-03-preflight-83/runs/20261205-112825-3461d35f/result.json` | `00a21c8b43d6ce04921a6527edb42fa62d92d1ba0a4d52ca103e8148a01530df` |
| Normalized source/fixture snapshot, `tools/inventory-pack/snapshots/accepted-portable-20261206.json` | `69fb10458df94726f3172e78b325b6b33106a778483f2f9decfe47c2e07fabd6` |
| Final membership record, `tools/inventory-pack/MODULE-MEMBERSHIP.json` | `455ad9fb09e5a5c5186f5b3b8e85a6194b001434e706114c4b50abd4a796bfe7` |

The Inventory/Pack final audit is `PASS_INVENTORY_PACK_FINAL_EXPORT`. Its importer
checks the archive/result/audit relationships, all 2,523 listed entry hashes and
exact 2,524-file ZIP membership before writing. Preserved result, audit, source
manifest and both `LOCAL-GAPS.json` declarations are under
`tools/inventory-pack/provenance/inventory-pack-20261206/`.

For the additional 83 modules, the preliminary build supplies exact source and
resource hashes, **not acceptance by itself**. `Build-AcceptedSnapshot.cjs` joins
the explicit list in `accepted-modules.json` to worker 7's catalog and each
module's accepted verification declaration. The first 60 require the accepted
per-module `portableSourceBuild=PASS`, isolated compilation and source agreement
with their original accepted build. The additional 23 require their named
coordinator/group acceptance, passing selected suites and module membership.
Nested receipt hashes are checked where declared. Every imported Java file must
also match the catalog and recorded 83-module build hash. The normalizer rejects
partial, unmatched and merely readable entries as historical acceptance.

The live catalog was updated concurrently, so selection uses its frozen
`2026-12-06T12:49:30.726Z` copy. Its source hashes and accepted membership agree
with the imported snapshot. The normalizer preserves exact receipt/readme/build
inputs under `tools/inventory-pack/provenance/accepted-portable-20261206/`.
Readable text authorities are captured only from selected module
`evidence/`, `reference/`, `refs/`, `src/test/` and shared test roots. Original
classes/archives/native binaries are excluded. Binary assets use the separately
accepted resource list. Fixture capture establishes hashes, not a new source
acceptance or runtime audit.

The broader importer reads the sibling tree only through the pinned snapshot;
different bytes stop the import. It verifies all selected compiled payloads
before any write and all selected fixture hashes before fixture preparation.
Both importers reject unsafe paths, unapproved IDs and differing existing target
payloads. No source fix or source-payload exception was needed.

## Payload locations and counts

| Payload | Unique files | Location |
| --- | ---: | --- |
| Historical module production Java | 235 | `src/main/java/dev/lunarmodules/modules/` |
| Inventory production Java | 40 | `src/main/java/dev/lunarmodules/modules/inventorymod/` |
| Pack production Java | 34 | `src/main/java/dev/lunarmodules/modules/packorganizer/` |
| Shared production Java | 11 | `src/main/java/dev/lunarmodules/{api,core,render}/` |
| Imported test Java files | 156 | `tools/inventory-pack/tests/<delivery>/` |
| Inventory test text resource | 1 | Imported Inventory `src/test/resources/authority-inputs.txt` |
| Lunar assets | 297 | `src/main/resources/assets/lunar/` |
| Conversion assets | 3 | `src/main/resources/assets/conversion/` |
| Minecraft assets | 44 | `tools/inventory-pack/resources/assets/minecraft/` |

There are **821 unique imported payload paths**, 155 distinct test Java classes
and 150 accepted test mains. The identical `SharedHudTest` occurs in both delivery
directories and is compiled/run once. Shared production and asset targets are
also deduplicated; different hashes for a shared class fail configuration.

The two import manifests are:

- `tools/inventory-pack/imports/inventory-pack-20261206_inventory-mod_pack-organizer.json`:
  85 production Java, 63 test Java, one test text fixture, 344 resources, 62 mains.
- `tools/inventory-pack/imports/accepted-portable-20261206_e78de169f431.json`:
  246 production Java, 93 test Java, 341 resources, 89 mains and 83 module declarations.

The second resource list is an exact matching subset of the first; the union
remains 344 assets. `processResources` packages staged Minecraft assets at their
original `assets/minecraft/**` paths. Lunar/conversion assets use the ordinary
main resource root. Historical shader/version paths and vanilla textures retain
their namespaces; their provenance does not establish renderer compatibility
with every Minecraft version.

The requested HUD APIs are available now in packages `itemcounter`, `totemcounter`,
`packdisplay`, `potioneffects`, `saturation`, `horsestats`, `keystrokes`, `stopwatch`,
`pvpinfo` and `teamview`, all below `dev.lunarmodules.modules`. The exact class
paths are in the membership record. Inventory/Pack keep `InventoryMod`,
`InventoryHud`, `InventorySearch`, `Calculator`, `PackOrganizer`, `PackScreenHost`
and their accepted supporting APIs.

## Import and local verification

Run from `fabric-mod`. The broader importer uses Node.js (tested with 22.22.3);
the PowerShell entrypoint and Gradle fixture preparation require PowerShell 7.
The local hash verifier uses the project's Java 21 JDK and needs no game classes.

```powershell
& ./tools/inventory-pack/Import-PortableModules.ps1 -Modules 'inventory-mod,pack-organizer'
& ./tools/inventory-pack/Import-PortableModules.ps1 -Modules 'inventory-mod,pack-organizer' -VerifyOnly

$selection = Get-Content ./tools/inventory-pack/accepted-modules.json -Raw | ConvertFrom-Json
& ./tools/inventory-pack/Import-PortableModules.ps1 -Delivery 'accepted-portable-20261206' -Modules $selection.modules
& ./tools/inventory-pack/Import-PortableModules.ps1 -Delivery 'accepted-portable-20261206' -Modules $selection.modules -VerifyOnly

java tools/inventory-pack/VerifyPortableImport.java .
node tools/inventory-pack/Write-PortableMembership.cjs --verify-only
```

`-Modules` is mandatory, accepts arrays or comma-separated IDs, and is checked
against `deliveries.json` and the pinned snapshot. Identical reimport is
idempotent; conflicting payloads stop it. A shorter module list creates a separate
selection manifest, without deleting other imports. Snapshot manifest names use
a digest of the sorted selection to avoid Windows filename-length limits.

`VerifyPortableImport.java` checks all imported payload hashes, conflicting
targets and unmanifested files in `src/main/java/dev/lunarmodules`. It needs neither
the sibling archive nor source tree. Snapshot reimport/fixture preparation needs
the sibling tree at the recorded hashes. `Write-PortableMembership.cjs` checks
catalog/source membership and resources against the local imports.

`node tools/inventory-pack/Build-AcceptedSnapshot.cjs` reconstructs the normalized
snapshot from explicit selection/evidence, rechecking hashes before publishing.
It refuses to replace a different existing snapshot. A new accepted source
revision needs a new reviewed delivery ID, catalog/evidence pins and provenance;
changing recorded hashes silently is not a source fix.

## Coordinator build and test wiring

Worker 1 ran no Gradle command, portable regression suite or client. Those
executions remain coordinator-owned. The opt-in tasks are ready for validation:

| Task | Behavior |
| --- | --- |
| `verifyPortableModuleImport` | Run the JDK-only local payload verifier. |
| `compilePortableModuleJava` | Compile selected vendored production files in isolation with `--release 17`, empty dependency classpath and empty source path. |
| `compilePortableModuleTestJava` | Compile accepted tests against those vendored production classes only. |
| `preparePortableFixtures_inventory_pack_20261206` | Verify/extract the pinned ZIP's inert fixtures. |
| `preparePortableFixtures_accepted_portable_20261206` | Prepare 6,267 selected hash-verified snapshot files, including 5,587 inert text authorities/fixtures. |
| `portableSuite_<fully_qualified_class_with_underscores>` | Run one accepted test main in a fresh JVM with assertions and AWT headless mode. |
| `portable<ModuleIdInPascalCase>Checks` | Run a module's accepted mains, e.g. `portableItemCounterChecks` or `portableTeamViewChecks`. |
| `portableSharedChecks` | Run the deduplicated shared HUD suite. |
| `inventoryPackPortableChecks` | Run 28 Inventory mains, 33 Pack mains and the shared suite. |
| `portableModuleChecks` | Run all selected mains: 150 by default. |

```powershell
./gradlew.bat verifyPortableModuleImport portableModuleChecks
./gradlew.bat inventoryPackPortableChecks -PportableModules=inventory-mod,pack-organizer
./gradlew.bat portableModuleChecks -PportableModules=item-counter,totem-counter,pack-display,potion-effects,saturation,horse-stats,keystrokes,stopwatch,pvp-info,team-view
```

The Java 21 Fabric main build compiles these same vendored files normally. The
isolated portable compilation uses only manifest-listed Java files and Java 17
APIs. Evidence/decompiler Java is inert and never a compiler source root. Each
suite retains its module/render working directory. Fixture directories include
the source pin prefix to keep snapshot revisions separate:
`build/portable-modules/fixtures/<delivery>-<first-12-hash-characters>/`.
Scratch output stays under `build/portable-modules/scratch/`.
Compiled test output is its `test-classes/` child, preserving the accepted Minimap
storage fixture's requirement that `lunarmodules.testScratchRoot` equal the test
output's parent directory.

`-PportableModules` narrows portable compile/suite/fixture selection and rejects
unimported IDs. It does not remove vendored main sources from the Fabric artifact.
Existing JUnit setup, legacy verification tasks and `check` dependencies remain
unchanged. Fixture tasks recheck pins every time they run; there is no cached
acceptance promotion.

## Validation and limits

Worker 1 verified exact Inventory/Pack ZIP membership/hashes, all broader source
payload hashes, selected fixture preparation, shared class/resource consistency
and the complete membership map. Local verification reports **821 byte-identical
payloads PASS**. Prepared fixtures contain 2,524 pinned ZIP entries and 6,267
snapshot entries in separate directories. These checks do not run test mains.

The accepted export's Inventory 3,924 and Pack 768,321 checks remain historical
baselines. The broader 89 mains also retain their historical passing receipts;
none is represented as a new Fabric run. Gradle configuration, isolated
compilation, the 150 mains and native/client behavior still require coordinator
execution.

Inventory's broad `localImplementationComplete=false` remains in force. Pack's
bounded completion applies to its original childless, non-HUD, single-Boolean
graph. Unknown libraries, initializer/failure behavior, unknown floor policy,
the actual original Pack version/list consumer and native/GPU/pixel equivalence
retain their preserved qualifications. Every other module keeps its catalog and
README limits. Native adapters need independent game/runtime evidence.
