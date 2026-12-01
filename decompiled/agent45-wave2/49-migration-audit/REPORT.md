# Task 49 — independent migration audit, slots 24 and 25

Date: **December 1, 2026**. Disposition: **INDEPENDENT AUDIT PASS — recommend exactly 0 ordinary + 2 adapted identities from two complete singleton source units**. Admission remains the coordinator's decision. No admission, reservation, shared document or prior worker output was changed.

Only the two `14-migration-recovery/result.json.candidates` with `slot:24` and `slot:25` were rebuilt and audited. No other migration slot was selected, compiled or adapted. Task45 was not reopened. API implementations and API proof review are out of scope.

## Identities, closure and disjointness

The shared original internal-name prefix is:

```text
com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/
```

| Slot | Exact simple owner | Original class SHA-256 | Final adapted SHA-256 |
| --- | --- | --- | --- |
| 24 | `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | `411042c8eeb3bfd54a5455016a2999a362ae090db51854c6a46e7085f08adc01` | `564825119c164229c465b0ef780a165169f9c4e4d04d3cb87ea808f0cd67c8b8` |
| 25 | `CCIHRCIHIIRIRCCRORROORHRRRICCC` | `d66e28e12a7438930c04eca17285805b0dfd83fbc98f8222ec897388c78d7152` | `b0f1fe0e07ef2fbd43e0239359e3e92d93c13846112dcdd9c1e458e2d1ddd205` |

`lunar-original.jar` is **58,984,756 bytes**, SHA-256 **6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441**. Independent ZIP directory enumeration finds 17,432 class entries. Selected members are inflated and checked against their central-directory sizes and CRC32 values, then bound to the original hashes above. For each owner the full exact-owner/owner-dollar class set contains **only that class**. Every successful target compilation and adaptation emits exactly those two relative class entries, with matching internal names and no supplier emissions or unexpected nested classes. All original method identities/descriptors are preserved: **2 methods for slot 24, 8 for slot 25**. See `original-closures.json`, stage summaries and `result.json.candidates`.

The launch head **admissions-018** is independently reconstructed from the v8 502-identity class index, the v9 admissions-008 contributions and all v10 contributions 001–018. Available direct predecessor/contribution SHA-256 and byte-count references, per-stage totals, pipeline partitions and duplicate identities are checked. Result: **336 ordinary + 332 adapted = 668**, zero duplicates; neither selected identity is present. Evidence: `admitted-identities-head018.json`, `disjointness.json`.

During this audit **admission 019** appeared. Its ledger and pinned contribution identity metadata were joined solely to refresh disjointness: **336 ordinary + 341 adapted = 677**, and both migration owners remain absent. The API implementation, source and proof work represented by that admission were not audited or replayed. `latest-disjointness.json` records this boundary. Recommendation **+2 adapted** is relative to the observed non-admitted identities, subject to the coordinator's final head check; no reservation was read or consumed.

## Independent source reconstruction and compiler replay

Both worker raw-source files are checked byte-for-byte against the actual `decompiled/render-complete/readable/<owner>.java` navigation inputs. Independent owned copies are under `sources-raw/`. The repairs were reconstructed as three exact, unique text-span replacements, without running the worker's scripts:

1. Slot 24: split the `options` assignment from the subsequent `barColor` check. Fresh original `javap` shows **PC 24 `astore_3`, PC 25 `aload_3`**, without the assignment-expression duplicate. The independent class parser confirms those opcodes.
2. Slot 25: remove the forward declaration and unused duplicate alias, declaring `jsonObject2` at its sole options assignment. Fresh original `javap` shows **PC 27 `astore 4`**, with `max_locals=13`; the independent parser confirms the store and maximum.

The resulting `sources-repaired/` bytes match both worker repaired-source hashes exactly. Class/member identities, remaining statements and method bodies are otherwise retained. `source-repairs.json` contains the exact old/new spans; original and candidate disassemblies are in `commands/javap-*.stdout.txt`.

Target compiler and launcher: **Temurin JDK 17.0.19+10**. Tool compiler, verifiers, byte audit and disassembler: **Temurin JDK 21.0.11+10**. JDK executable, release-file, module-image and JVM-library hashes are pinned. Actual `java`, `javac` and `javap` version outputs are retained for both JDKs.

The target compiler option order matches the worker, with only owned input/output paths substituted:

```text
-encoding UTF-8 -proc:none -implicit:none -g:none --release 17
-sourcepath <owned empty directory>
-classpath <repository>/lunar-original.jar
-d <owned stage classes> <explicit slot24.java> <explicit slot25.java>
```

The three literal NUL-delimited compiler argv files, `compiler-*-inputs.json`, and native receipts retain exact executable paths, arguments, working directory, timestamps, numeric exits and full stdout/stderr. `JAVA_TOOL_OPTIONS`, `JDK_JAVA_OPTIONS` and `CLASSPATH` are explicitly empty for subprocesses; the corresponding empty-variable launcher notices remain in stderr.

Filtered compilation uses the unchanged, independently compiled `OriginalSourceCompiler.java` and exactly these two lookup-only exclusions:

```text
com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

Both exclusions are genuine original-JAR class entries, and both are observed by the compiler worker. It filters exact classpath lookups; it does not rewrite binary identities or class bytes. The sole target classpath is the unchanged original JAR; processing and implicit source compilation are disabled. `suppliers.json` additionally binds six direct non-JDK constant-pool supplier references to their original-JAR bytes. This is supplier provenance, **not** a full dependency-source closure or a dynamic trace of every javac lookup. No stubs, replacement dependencies, namespace inverse, supplier recovery count or target execution is used.

## Retained controls and both unchanged strict gates

The independently compiled verifier sources are exact copies with SHA-256:

- Current: **89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87**.
- Historical: **cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991**.

Both retain `resolved-class-structure-v1`. No oracle source, comparison policy or acceptance condition was changed.

| Stage | Compiler / emission outcome | Current verifier | Historical verifier |
| --- | --- | --- | --- |
| Plain raw navigation | Exit 1; four errors; zero classes | No candidate | No candidate |
| Lookup-filtered raw navigation | Exit 0; two complete classes | 0 MATCH / 2 MISMATCH | 0 MATCH / 2 MISMATCH |
| Minimal repairs, lookup-filtered | Exit 0; two complete classes | 0 MATCH / 2 MISMATCH; frame facts only | 0 MATCH / 2 MISMATCH; frame facts only |
| Unrepaired raw + fixed frame pruning control | Two complete adapted classes | 0 MATCH / 2 MISMATCH; instruction differences retained | 0 MATCH / 2 MISMATCH; instruction differences retained |
| Repaired + fixed frame pruning | Two complete adapted classes | **2 MATCH / 0 MISMATCH / 0 UNRESOLVED** | **2 MATCH / 0 MISMATCH / 0 UNRESOLVED** |

The final reports also have **zero missing originals**, no errors and `selected_scope_matches:true`. The filtered raw compiler bytes, repaired compiler bytes and final adapted bytes all reproduce the corresponding worker artifacts exactly. The unrepaired pruning control demonstrates that uniform frame pruning cannot erase the instruction discrepancies requiring the source repairs. Every raw/control failure remains retained.

Full original-JAR comparisons and frame-preservation comparisons are under `strict/`; compact stage summaries are the five `*-summary.json` files. There are **10 independent strict verifier invocations**: eight selected-scope comparisons against the original JAR and two repaired/pruned frame-preservation comparisons. Those latter two intentionally report frame-only differences.

## Candidate-only frame and byte proof

The unchanged `PruneDeadFrameLocals.java` source, SHA-256 **432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6**, is independently compiled with the three pinned, pre-existing ASM 9.8 JARs. No dependency was installed or downloaded.

The fixed **uniform-compact-v1** pruner receives only the repaired candidate directory, its pre-adaptation snapshot, the unchanged tool source and the predetermined `compact` setting. **No original code or frame input is supplied to the transformation.** It changes **18 frames / 57 local slots**: slot 24 **4 / 12**, slot 25 **14 / 45**. Input-preservation, nonframe-byte and idempotence guards pass. The unrepaired control separately changes 18 frames / 64 slots and still fails both strict gates.

The independently compiled, unchanged `AuditFrameBytes` confirms **byte-identical constant pools, instruction byte arrays, maxima, exception tables, and all other nonframe bytes** from each repaired compiler output to its pruned candidate. All **10 methods** are covered; **5 method byte ranges** change, solely because of frame attributes and containing lengths. Both control classes also pass the byte audit. See `byte-audit/pruned-{24,25}.json`, `byte-audit/control-pruned-{24,25}.json`, `pruned-pruning.json` and the matching native receipts.

No original frame/body copying, `COMPUTE_FRAMES`, `COMPUTE_MAXS`, hierarchy loading, target class definition, reflection or initialization is used. Tools parse target bytes; target methods and native libraries are never launched.

## Preservation, failures and inventory

The prior worker's **173-file inventory** is independently rehashed and checked for complete coverage. Both prior worker trees, including that inventory, retain all **174 files byte-for-byte**, with no added or removed files. At review, **479 recorded input pins** are rechecked unchanged, including consumed historical tool sources, original JAR, navigation sources, JDK files, ASM dependencies, manifests and immutable replay inputs/receipts. Initial orientation reads of the wave README, main guide and worker result preceded the first pin ledger; pins do not retroactively prove historical execution timing or unrelated workspace preservation.

There are **44 native subprocess receipts**, including **3 target compiler invocations**, **5 helper compiler invocations**, both verifier families, versions, disassemblies and byte checks. All stdout/stderr and actual exits are retained. Two audit setup failures are preserved in `recovery-log.json`:

1. A pruner snapshot destination in the owned decompiled tree was rejected by the unchanged tool's build-directory restriction. The retry uses the matching authorized owned build tree, then copies outputs to durable evidence.
2. The first control byte-audit save failed because its new parent directory was absent. After inspecting stderr and existing outputs, continuation reran only that unsaved byte audit with a distinct label and completed the remaining checks. Successful compilers, pruning and strict runs were not repeated.

No worker failure or historical limitation was deleted, overwritten or treated as a passing result. `proof-checks.json`, `input-preservation.json`, `preserved-trees-before.json`, `input-pins.json` and `wrapper-commands.json` record the checks and actual workflow. The final `inventory.json` hashes every file in the two owned output roots except itself; `seal-checks.json` records final verification and readback. `result.json.changed_files` lists the exact output paths. Inventory integrity/completeness does not itself grant structural or runtime acceptance.

All writes are confined to:

```text
decompiled/agent45-wave2/49-migration-audit/
fabric-mod/build/agent45-wave2/49-migration-audit/
```

## Limits and next action

New independent compiler, bytecode, frame-preservation and both-oracle measurements were obtained for these two owners. **Recommend exactly +2 adapted, +0 ordinary**, with two complete singleton source units. Shared admitted counts remain unchanged by this audit.

This does not prove original source text, original byte identity, runtime equivalence, full JVM verification, standalone buildability, all migration behavior or whole-client readiness. Original-JAR binary dependencies remain necessary; the original source and runtime are not recovered merely by structural MATCH. Whole-client readiness remains **UNKNOWN**.

Coordinator: verify the sealed inventory and latest disjointness, review the two candidate records and retained controls, then independently decide whether to admit those two adapted identities. No reservation or supplier identity is included in the recommendation.
