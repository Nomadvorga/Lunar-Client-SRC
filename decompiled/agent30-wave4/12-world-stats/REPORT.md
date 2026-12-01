# Wave4 Task12 — world/stats bounded recovery

## Result

**Zero qualified new owners.** No source owner was selected, compiled, adapted, emitted, or proposed. The task stayed within `com/lunarclient/apollo/world` and `com/lunarclient/apollo/stats` and wrote only this owned tree.

The immutable original JAR contains 10 entries in the declared package groups, representing 9 complete top-level source owners (the plugin-description owner has one nested builder). The read-only owner gate reconciles every owner:

| disposition | owners | entries | action |
| --- | ---:| ---:| --- |
| accepted/reserved | 6 | 7 | excluded; no replay |
| carried prior owner, no retry | 3 | 3 | excluded; no retry |
| new complete owner | 0 | 0 | none |

The six excluded owners are the complete `ApolloPluginDescription` (2-entry closure), `ApolloStatsThread`, `ApolloMetadataManager`, `PlatformMetadata`, `ApolloWorld`, and `ApolloWorldManager` closures. The three carried owners are `ApolloStats`, `ApolloStatsManager`, and `ApolloWorldManagerImpl`. Exact dispositions, prior source paths and reasons are retained in `evidence/owner-inventory.json`; the gate itself is pinned in `evidence/baseline-and-provenance.json`.

## Baseline and disjointness

The pinned chain terminates at `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json`, whose recorded baseline is 359 ordinary + 346 adapted = 705 union identities. All 22 admission links from admissions-021 back through the v9 root were rehashed successfully. No admission file, reservation file, shared source, or upstream proposal was modified.

The v11 owner-gate evidence independently records the conservative accepted/reserved and prior-owner union and reports zero novel owners in its bounded API scan. This task does not claim a whole-client scan or release any reservation.

## Exact source/original/output evidence

`evidence/owner-inventory.json` records every original class entry, original byte length/SHA-256, complete owner closure, raw/readable source byte length/SHA-256, gate disposition, prior source provenance, frozen-selection evidence, and the explicit null output for each unselected owner. `selected-entries.json` is the exact empty selection manifest. No candidate output exists because no owner qualified.

The original JAR pin is SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` (58,984,756 bytes). The exact source/output and original class rows are preserved without copying or changing upstream sources.

## Verifier controls

Because there was no eligible source owner, no owner compile or owner-scope structural comparison was valid. For receipt completeness only, both unchanged verifier sources were run against an empty task-owned class directory:

* current verifier SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`; exit 1, selected 0, expected empty-scope FAIL;
* historical verifier SHA-256 `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`; exit 1, selected 0, expected empty-scope FAIL.

These are negative controls, not MATCH results and not recovery qualification. Full argv, executable/JAR/verifier hashes, output hashes, exits and stdout/stderr hashes are in `evidence/verifier-receipts/commands.json`; the complete strict JSON outputs are beside the receipts.

## Commands actually run

1. `& D:\projects\Lunar-client-crack\decompiled\agent30-wave4\12-world-stats\collect-evidence.ps1`
2. `& D:\projects\Lunar-client-crack\decompiled\agent30-wave4\12-world-stats\collect-evidence.ps1` (after correcting the read-only chain traversal to accept the legacy root's absent byte-count field)
3. Current unchanged verifier via the exact recorded Java 21 source-launcher argv in `evidence/verifier-receipts/commands.json`.
4. Historical unchanged verifier via the exact recorded Java 21 source-launcher argv in `evidence/verifier-receipts/commands.json`.
5. `node fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs D:\projects\Lunar-client-crack decompiled/agent30-wave4/12-world-stats/inventory.json decompiled/agent30-wave4/12-world-stats`

No target/client/native code was loaded or executed. No network, dependency installation, service, Git, destructive action, nested agent, or shared edit was used.

## Qualification

`result.json` reports `BOUNDED_NO_NEW_UNATTEMPTED_COMPLETE_OWNER`, with `complete_source_units: 0`, `selected_identities: 0`, compiler invocations: 0, and strict owner matches: 0 because no owner was selected. The coordinator may independently review this zero-result; it is not an admission and does not make a runtime or whole-client claim.
