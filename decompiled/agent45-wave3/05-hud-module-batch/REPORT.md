# HUD module and helper closure recovery

## Outcome

**Blocked; zero new recoveries and zero admissions.** This batch uses the frozen `admissions-020.json` baseline at **336 ordinary + 346 adapted = 682 identities**. No candidate compiled as a complete closure and passed both unchanged strict verifiers. The original JAR and both verifier sources retain their recorded hashes. Writes are confined to this task's evidence directory and isolated build directory.

The work produced useful local evidence but no promotable singleton closure. Compilation is reported separately from strict recovery: a source that emits a classfile is not counted unless its complete original closure is emitted and both the current and historical unchanged verifiers report an exact match.

The shared workspace also contains the later coordinator `admissions-021.json`, reporting **359 ordinary + 346 adapted = 705 identities**. It was observed read-only and was not produced by this batch. Its 23 added identities do not intersect any candidate closure in this batch. The observation and its contribution overlap check are recorded in [later-admission-observation.json](evidence/later-admission-observation.json); the frozen 682-identity screen is preserved separately.

## Pinned inputs

- Original JAR: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Admission head: `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json`, SHA-256 `4d43a3f4a0c0769f2c8e195026763dd963db021c08a94c1697f92a400b85d4a4`.
- Admission counts: 336 ordinary, 346 adapted, 682 union; the closure screen reconstructed 682 identities with zero duplicate contribution identities.
- Current verifier: `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java`, SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
- Historical verifier: `decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java`, SHA-256 `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Candidate compilation used isolated source paths with JDK 17 `javac` or the existing `OriginalSourceCompiler.java` worker. No target class was loaded or executed.

The screen covers **12 candidate owners, 22 closure memberships and 21 distinct original class entries**. Direction's point helper is also a member of its two-class compass closure, so those two candidates are alternatives. Two candidates already overlap the frozen admission baseline. The ten remaining candidates comprise five singleton closures and five closures with nested classes; the selected set is empty.

## Candidate outcomes

| Candidate | Closure | Outcome | Evidence / blocker |
|---|---:|---|---|
| Direction SIMPLE renderer | 1 | `EXCLUDED_ADMITTED_OVERLAP` | Already overlaps the 682-identity head; not reconsidered as a new admission. |
| Coordinates numeric helper | 1 | `EXCLUDED_ADMITTED_OVERLAP` | Already overlaps the 682-identity head; not reconsidered as a new admission. |
| Direction module | 6 | `COMPILE_FAILED` | Vineflower emitted malformed non-static record field declarations; javac rejected the source before emitting classes. See `evidence/vineflower-closure-trials-02/direction-module-vineflower-02-result.json` and its compile stderr. |
| Direction NORMAL renderer | 1 | `STRICT_MISMATCH` | Vineflower source required two explicit `Float` casts at raw-generic compound arithmetic expressions. These source method-body edits allowed compilation and one-class emission; both unchanged verifiers returned `selected=1, matched=0, mismatched=1, unresolved=0`. |
| Direction LEGACY renderer | 1 | `STRICT_MISMATCH` | Vineflower source compiled and emitted one class; both unchanged verifiers reject one `StackMapTable` fact. |
| Direction compass renderer | 2 | `COMPILE_FAILED` | Vineflower emitted non-static record fields; javac rejected the source before emitting classes. See `evidence/vineflower-closure-trials-02/direction-compass-vineflower-02-result.json`. |
| Direction point helper | 1 | `COMPILE_FAILED` | Vineflower emitted an invalid record form; javac emitted no classes. See `evidence/direction-point-vineflower-run.json`. |
| FPS helper | 2 | `COMPILE_FAILED` | Twelve diagnostics include a package/class namespace collision and incompatible recovered type identities; javac emitted no classes. Earlier CFR output emitted both classes but had two strict unresolved type-annotation cases. See `evidence/vineflower-closure-trials-03/fps-helper-vineflower-03-result.json` and the historical evidence index. |
| Coordinates formatter | 1 | `STRICT_MISMATCH` | Genuine local Guava and Commons Lang dependencies allowed compilation and one-class emission, but both unchanged verifiers returned `selected=1, matched=0, mismatched=1, unresolved=0`. See `evidence/vineflower-closure-trials-02/coordinates-formatter-vineflower-02-result.json`. |
| Crosshair texture helper | 1 | `STRICT_MISMATCH` | The retry compiled and emitted one class with Netty/JOML dependencies, but both unchanged verifiers returned `selected=1, matched=0, mismatched=1, unresolved=0`. See `evidence/crosshair-retry-03.json`. |
| Crosshair child renderer | 2 | `COMPILE_FAILED` | Seventeen diagnostics include unresolved nested/namespace types, generic/override conflicts and an `Object.getId()` lookup; javac emitted no classes. See `evidence/vineflower-closure-trials-03/crosshair-child-vineflower-03-result.json`. |
| Armor module | 3 | `COMPILE_FAILED` in the current Vineflower retry | Forty-one diagnostics include namespace collisions and unresolved nested types. Earlier isolated CFR/type-restoration work compiled three classes but failed all three strict selections; that historical evidence is retained in `decompiled/agent45-wave2/05-armor-recovery/result.json` and is not promoted. |

### Complete closures that compiled but failed strict recovery

The following four current candidates emitted their complete one-class closure and were sent to both unchanged verifiers:

| Candidate | Current verifier | Historical verifier |
|---|---|---|
| Direction NORMAL renderer | 1 selected / 0 matched / 1 mismatched / 0 unresolved | 1 / 0 / 1 / 0 |
| Direction LEGACY renderer | 1 / 0 / 1 / 0 | 1 / 0 / 1 / 0 |
| Coordinates formatter | 1 / 0 / 1 / 0 | 1 / 0 / 1 / 0 |
| Crosshair texture helper | 1 / 0 / 1 / 0 | 1 / 0 / 1 / 0 |

These eight strict reports contain zero unresolved or original-missing results; every selected class mismatches. NORMAL and the Crosshair texture helper each reach the verifier's limit of 40 retained differing facts. Coordinates formatter reports 39 differing facts, including bootstrap, instructions, stack maps and an exception table. LEGACY reports one differing stack-map fact. These retained fact counts are distinct from the count of mismatched classes.

Both verifiers' complete recorded difference lists, original class hashes, emitted class hashes, compile diagnostics and result hashes are joined in [recovery-inventory.json](recovery-inventory.json). The strict reports retain at most 40 facts per class, so a list of 40 does not establish a total difference count.

Earlier FPS, Coordinates and armor results used the 663-identity `admissions-016` snapshot. [historical-evidence-index.json](evidence/historical-evidence-index.json) preserves their hashes and qualifications. They are reused as blocker evidence; their old admission claims are superseded for this batch by the frozen head020 overlap screen. In particular, Coordinates' numeric helper and Direction SIMPLE contribute zero new identities here.

Three initial closure launches were rejected by the existing compiler worker because it disallows `-XDdeduplicateLambdas=false`. They are preserved in [superseded-trials.json](evidence/superseded-trials.json) as harness-option failures. The subsequent trials removed that option and reached source compilation; no shared tool was modified.

## Evidence and preservation

- Closure/admission screening: `evidence/closure-screen.json`.
- Exact-input Vineflower decompilation receipts: `evidence/vineflower-exact/batch.json`.
- Earlier candidate compilation and verifier evidence: `evidence/legacy-vineflower-run.json`, `evidence/normal-vineflower-repaired-run.json`, and `evidence/direction-point-vineflower-run.json`. The convenience `vineflower-candidate-runs.json` reflects only its last invocation and is not the final consolidated result.
- New closure trials: `evidence/vineflower-closure-trials-02/` and `evidence/vineflower-closure-trials-03/`.
- Current and historical strict reports for Direction NORMAL, Direction LEGACY, Coordinates formatter, and Crosshair texture helper are recorded beside their corresponding run receipts.
- The complete hashed file inventory is [inventory.json](inventory.json); it covers both owned directories and referenced inputs, sources, outputs, command logs, verifier reports, candidate classfiles, tools and dependencies. `inventory.sha256` seals the inventory. These two files exclude each other to avoid a hash cycle.
- [artifacts/build-snapshot.zip](artifacts/build-snapshot.zip) archives all files in the isolated build directory, including rejected candidate outputs and compiler/verifier tools. [build-snapshot-inventory.json](evidence/build-snapshot-inventory.json) records every entry hash and a successful full ZIP readback. This is an evidence archive; no recovered payload is proposed.
- [finalization-protected-after.json](evidence/finalization-protected-after.json) compares shared source, documentation, tools, integration JARs, admission files and pinned inputs before and after finalization. Its timing is explicit: the snapshot starts after candidate trials and does not claim to precede earlier reads or compilation.
- Machine-readable outcome: `result.json`.

No candidate was selected, admitted, integrated, or executed. This batch contributes zero identities to either admission snapshot. The finalization input rehashes preserve the original JAR, both strict verifier sources and every pinned frozen-baseline manifest. Existing shared files were read; task writes remain confined to the two owned directories.

To check the sealed inventory, run `python decompiled/agent45-wave3/05-hud-module-batch/write_inventory.py verify`. This rehashes every listed file and checks that every retained file in both owned directories is covered. It performs no compiler or oracle replay.

## Limitations

These results establish compilation and strict bytecode-structure outcomes only. They do not establish source-text identity, runtime equivalence, native rendering success, or whole-client parity. Static crosshair lifetime evidence remains partial and is not treated as a recovery proof.

The inventory hashes retained endpoint bytes. Earlier command receipts retain hashes of driver versions that were revised during this work; those historical references are explicitly listed in `historicalReferenceDrifts`. They are not rewritten to imply that all earlier driver revisions were archived. The recorded command arguments, output logs and candidate bytes remain available.
