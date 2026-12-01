# Independent audit — five world/render reset interfaces

## Outcome

**Five of five proposed identities pass the independent bounded checks**: all five are absent from the reconstructed 705-entry admissions chain and checked reservation snapshots; each has a complete one-class owner closure; both isolated release-8 compiler runs emit the expected five classes; and both unchanged strict verifier sources match all five outputs under both JDKs.

Recommendation: retain the upstream `adapted` classification for coordinator review. The current proposal does not document why these five unchanged source pairs are adapted: `result.json` records `sourcePatches: []`, and the readable/raw source files are byte-identical. This audit does not infer an adaptation rationale or silently reclassify the identities. The qualification is therefore a **classification-provenance gap**, not a structural-match or disjointness failure.

## Identity and reservation checks

The independent reconstruction starts with 502 unique entries in the frozen cycle index, adds 96 non-overlapping entries from the v9 contribution manifests, and follows all 21 hash-linked v10 admissions through admission 021. Every predecessor path/hash and cumulative count reconciles; each manifest contributes exactly its declared unique identities, with zero duplicate append rows. The terminal set is 359 ordinary + 346 adapted = **705**. None of the five candidate entries occurs in that set or in admission 021's 23-row manifest.

The five candidates were also tested against both available reservation snapshots: the cycle-v11 snapshot (622 admitted entries, 43 pending entries, 517 owner roots) and the wave2 refreshed snapshot (663 admitted entries, 9 pending entries, 524 owner roots). Neither exact entries nor exact/ancestor/descendant owner roots overlap. These reservation snapshots predate admission 021; the 705 identity check separately includes admission 021. The earlier proposal's five chunk-border/waypoint reference reservations also do not overlap.

Full hash-linked chain, manifest pins, candidate-by-candidate membership results and snapshot details: `evidence/provenance-and-admission-reconstruction.json`.

## Source, closure and provenance

The upstream owned inventory was checked with the unchanged `VerifyRecoverySeal.cjs`; its inventory covers 325 files / 18,634,327 bytes and passes integrity and completeness. This validates the upstream seal only, not the adaptation rationale.

The audit copies the five final readable/raw Java source pairs unchanged and independently verifies their hashes and equality. JDK 21 `javap -private -s -v` on the original JAR confirms each selected class is a public interface with one superinterface, zero fields, and zero methods. Each selected closure is exactly its own `.class`. The original-JAR entries were re-extracted as data and match the proposal's closure hashes. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The saved upstream JDK 17/21 `--release 8` receipts report exit 0 and five sources each. Their classpath also includes a task-local stub directory; the independent replay removes that ambiguity and compiles from only the original JAR with empty sourcepath, `-proc:none`, and `-implicit:none`. Both local compilers emit exactly the five selected classes, and corresponding output hashes are identical across JDKs. Compiler executables, versions, arguments, logs and output hashes are in `evidence/independent-replay.json`.

## Strict verification

The current verifier (`fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java`, SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`) and historical verifier source (SHA-256 `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`) were run unchanged against both isolated compiler outputs. All four runs report selected=5, matched=5, mismatched=0, unresolved=0, exit=0. Full JSON reports, stdout/stderr, executable hashes and exact arguments are retained in `evidence/`.

Reproduction command for each verifier run is recorded as an argument array in `evidence/independent-replay.json`. The source-launch `java` invocation supplies the verifier source, `--original lunar-original.jar`, the isolated classes directory, and its report path.

## Classification and limitations

The upstream machine-readable result explicitly assigns `pipeline: adapted` and says `sourcePatches: []`; its final readable and raw sources are identical. No separate adaptation step, changed source, changed classfile, or explanation that would ground the adapted category is recorded for these interfaces. The adapted classification is preserved without asserting a reason. Coordinator review should resolve this provenance gap before treating the classification as fully supported.

These results establish only the specified entry-level structural comparison under `resolved-class-structure-v1`. They do not establish original classfile byte identity, original source-text identity, runtime behavior, full dependency closure, target/client execution, or whole-client readiness. No admission was made and no upstream or shared files were modified.

## Owned deliverables

- `result.json` — machine-readable audit outcome and qualified recommendation.
- `selected-entries.txt` — exact five selected entries.
- `evidence/provenance-and-admission-reconstruction.json` — 705-chain and reservations.
- `evidence/original-closure-replay.json` — static original-JAR entry replay.
- `evidence/independent-replay.json` — exact compiler and four verifier receipts.
- `inventory.json` — complete owned-file inventory, excluding itself.
- `reconstruct.cjs` and `audit.ps1` — audit/replay implementation.

To verify this task's final inventory from the repository root:

```powershell
node fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs . decompiled/agent30-wave4/01-audit-world-render/inventory.json decompiled/agent30-wave4/01-audit-world-render fabric-mod/build/agent30-wave4/01-audit-world-render
```
