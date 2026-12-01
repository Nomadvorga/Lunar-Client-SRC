# Task 14 — original-name migration source recovery

Date: December 1, 2026. Status: **two complete adapted source owners recovered with strict structural MATCH; coordinator admission pending**.

The unchanged verifier reports **2 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 missing original entries, 0 errors** for the entire final emitted set. New proof was obtained for both requested slots. Shared admissions were not edited. This proposes **0 ordinary + 2 adapted** identities. Whole-client readiness remains **UNKNOWN**.

## Selection and prior evidence

Read the wave README, deobfuscation README, PROFILE-SETTINGS.md, config-v3 baseline manifest, config-v4 adapted manifest and saved plain/adapted trial records, and config-values-v9 accepted manifest. Independently traversed all 16 v10 admission contributions and the v9 aggregate back to the v8 class index, checking declared hashes and duplicate identities. The union reconciles to **331 ordinary + 332 adapted = 663**. Both exact requested identities are absent; no fallback slot was selected. See `evidence/admission-selection.json`.

Both target owners are under this original internal-name prefix:

```text
com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/
```

| Slot | Original simple owner | Original class SHA-256 | Complete source-owner closure |
| --- | --- | --- | --- |
| 24 | `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | `411042c8eeb3bfd54a5455016a2999a362ae090db51854c6a46e7085f08adc01` | 1 class, no nested classes |
| 25 | `CCIHRCIHIIRIRCCRORROORHRRRICCC` | `d66e28e12a7438930c04eca17285805b0dfd83fbc98f8222ec897388c78d7152` | 1 class, no nested classes |

Every JSON row retains the full internal identity. The similarly named config-v4 context is in the parent package and is not slot 24. Neither config-v3 nor config-v4 selected these two source units. The historical `config-v4/plain/manifest.json` is absent; its saved plain trial record retains the historical compiler context. No old file was recreated.

Original JAR: `lunar-original.jar`, 58,984,756 bytes, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Exact owner and owner-dollar ZIP enumeration proves that neither target has required nested class files. The dispatcher and its anonymous registry were inspected as evidence and were not recompiled. See `evidence/original-source-closure.json`.

## Original bytecode grounding

Fresh JDK 21 `javap -p -c -s -v` output is retained under `evidence/commands/javap-original-*.stdout.txt`. The original registry constructor `ICOIIRIRRICCHHCCHRIHCHIROCOOHO$1.<init>()V` contains **26** ordered Supplier invokedynamic sites. Slot 24 is PC **245**, bootstrap 24, constructor handle to its exact owner; slot 25 is PC **255**, bootstrap 25. `evidence/supplier-order.json` records all 26 owners, PCs and descriptors.

Both migration entry methods retain the original name `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` and full descriptor:

```text
(Lcom/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;Ljava/lang/Object;Lcom/google/gson/JsonObject;)V
```

Slot 24: PCs **0–7** reject the wrong object type; **8–17** require the options key; **18–24** fetch and store its object; **25–34** require barColor; **35–56** preserve an explicitly false customBossBar; **57–67** set it true. No additional JSON shape/null guard was invented. The original has **2 methods**, including the constructor.

Slot 25: PCs **0–7** reject the wrong object type; **8–34** retrieve options and return if absent. PCs **35–440** call 34 boolean migration helpers with exact per-key defaults; **443–726** call 26 present-key copy helpers. PCs **729–736** remove skyBlockMetalDetectorChime. PCs **737–828** combine both lava flags with OR, set the new enabled flag/options, then remove the old keys. PCs **829–933** similarly handle the two vampire display flags. The original has **8 methods**, including its constructor and six private helpers. All method descriptors, original instruction operands and the 60 ordered ordinary mappings are retained in `evidence/bytecode-contracts.json`.

Two minimal CFR source repairs preserve all class/member identities and descriptors:

1. Slot 24: separate assignment to jsonObject from the barColor check. Original PCs 24–25 are astore_3 / aload_3, without a duplicate assignment expression.
2. Slot 25: eliminate the unused duplicate options alias and declare the options local once. Original PC 27 is the only options store, to slot 4; original max_locals is 13.

Frozen navigation inputs are under `sources-raw/`; final authored sources are under `sources-repaired/`. `evidence/source-repairs.json` records every exact old/new span, source hashes and bytecode basis. No body, method, field or nested class was fabricated.

## Compiler and strict measurements

Target compiler: **Temurin javac 17.0.19**, with the corresponding Java 17.0.19 launcher. Tooling/verifier/javap: **Temurin JDK 21.0.11**. Target compilation uses UTF-8, `-proc:none -implicit:none -g:none --release 17`, an empty sourcepath, explicit source files and only the unchanged original JAR on the target compiler classpath. Exact executable hashes, argv, cwd, timestamps, numeric exits and full diagnostics are retained in `evidence/*-compiler-inputs.json`, literal NUL-delimited argv files and `evidence/commands/`.

| Stage | Compiler exit / emissions | Unchanged strict result |
| --- | --- | --- |
| Plain raw navigation sources | 1 / 0 classes; 4 errors | Not run: no candidate classes |
| Same raw sources; two lookup-only exclusions | 0 / 2 classes | 0 MATCH, 2 MISMATCH, 0 UNRESOLVED |
| Minimal source repairs; same lookup exclusions | 0 / 2 classes | 0 MATCH, 2 MISMATCH; only 5 StackMapTable facts differ |
| Candidate-only uniform-compact-v1 frame pruning | 2 complete output identities | **2 MATCH, 0 MISMATCH, 0 UNRESOLVED** |

The exclusions are the exact colliding type identities:

- `com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
- `com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`

The unchanged `OriginalSourceCompiler.java` only filters classpath lookup and records requested/observed exclusions. No dependency is stubbed, no binary identity is renamed, and no namespace view or inverse identity transform is used. Dependencies remain original-JAR binaries; this is not a standalone dependency-source closure.

The unchanged `PruneDeadFrameLocals.java` receives candidate bytes only, no original code or frames. Its fixed policy changes **18 frames** and prunes **57 local slots** across both classes: slot 24 has 4 changed frames / 12 pruned slots; slot 25 has 14 / 45. Its byte-preservation, input-preservation and idempotence guards pass. ASM core/tree/analysis 9.8 inputs are existing repository files, pinned in `evidence/adapter-inputs-before.json`; no downloads or external cache access were used.

Two independent checks support that adaptation:

- Unchanged strict comparison of repaired compiler output against pruned output differs only in the same five StackMapTable facts: `evidence/frame-preservation-strict-full.json`.
- A separate Node class-file parser hashes all bytes except frame payload/length and containing Code length. All other bytes, method instruction bytes, maxima and exception tables are identical: `evidence/independent-frame-preservation.json`.

The unchanged `RecoveredClassVerifier.java` policy is `resolved-class-structure-v1`. Both source-owner closures and all emissions reconcile. Final full report: `evidence/pruned-strict-full.json`, SHA-256 `d48cb232e84f9915b15b2b4500810651bb156c84f90ae5d9aa6d0a1b9b34068b`. All raw and adapted emitted classes are durably copied under `artifacts/`; ignored build files are not the sole retained outputs.

## Commands, preservation and deliverables

Successful workflow commands, run from `D:/projects/Lunar-client-crack`:

```text
node decompiled/agent45-wave2/14-migration-recovery/prepare-evidence.cjs
node decompiled/agent45-wave2/14-migration-recovery/compile.cjs plain
node decompiled/agent45-wave2/14-migration-recovery/compile.cjs hidden
node decompiled/agent45-wave2/14-migration-recovery/repair-sources.cjs
node decompiled/agent45-wave2/14-migration-recovery/compile.cjs repaired
node decompiled/agent45-wave2/14-migration-recovery/adapt.cjs
node decompiled/agent45-wave2/14-migration-recovery/analyze.cjs
node decompiled/agent45-wave2/14-migration-recovery/finalize.cjs
```

These wrappers preserve **26 native subprocess receipts**: three target compiler invocations, tooling compiler invocations, original/candidate javap, compiler/JVM versions, candidate frame operations and four strict comparisons. The native plain compiler failure and expected mismatch exits remain visible. Preparation attempts failed on a Python Store alias, three admission-schema variations, and the absent historical plain manifest; an initial finalizer syntax check also failed before executing any finalization code. See `evidence/preparation-recovery.json` and `evidence/wrapper-commands.json`. Admission/source snapshots written before the final preparation error were inspected and retained, without replaying those writes.

All **70 unique recorded input hashes** remain unchanged, including old config manifests, admission inputs, original JAR, navigation inputs, shared compiler/verifier/pruner sources, JDK executables and ASM dependencies. This does not claim equality for unrelated concurrent workspace edits. No old candidate, shared source, shared output, admission or original input was edited. No Git mutation, Gradle run, nested agent, network operation, client/target execution, native library execution, credential/profile read or service launch occurred.

Exact changed files, complete per-owner proposal rows and evidence pins are in `result.json`; `inventory.json` hashes every owned file and all isolated build files except the inventory itself. All writes are confined to `decompiled/agent45-wave2/14-migration-recovery/` and `fabric-mod/build/agent45-wave2/14-migration-recovery/`.

## Limits and next action

This is an adapted structural source-recovery result. Plain ordinary compilation failed; source-text identity, byte identity, runtime equivalence, full JVM verification and whole-client readiness are not established. The original JAR supplies unrecovered dependency binaries. Candidate-only frame analysis does not execute target methods. Historical limitations are preserved.

Next: coordinator independently review both source-owner records, actual compiler receipts, complete closures, original instruction evidence and independent frame-preservation checks before considering **+2 adapted** admission. Shared admissions remain unchanged and whole-client readiness remains **UNKNOWN**.
