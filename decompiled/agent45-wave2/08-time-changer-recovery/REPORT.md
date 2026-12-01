# Task08 — native TIME_CHANGER helper recovery

**Result: one newly proven adapted helper identity, pending coordinator review; no shared admission change.**

The complete selected closure passes the unchanged `resolved-class-structure-v1` oracle: **1 selected, 1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original-missing** (native exit 0). This is the dedicated native time-setting widget. The TIME_CHANGER module and its mode enum were not recovered by this task.

## Identity, selection and prior evidence

Selected original binary owner:

```text
com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHRORCOIORCORROCIRORIIOROOCOHC
```

The original JAR contains exactly this class and no `$` nested classes in its owner closure: 3 fields, 9 methods, class version 61. The class SHA-256 is `aafeca65cc7871736113fcd0900959c4f1a271351218808bc13b30369979bf78` (6622 bytes). Original JAR SHA-256 was checked before inspection and again at finish: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

`evidence/admission-audit.json` reconstructs the saved 502-class baseline, cumulative v9 contributions and every v10 admission through admissions-016: **663 distinct identities, 331 ordinary + 332 adapted, no duplicate identity**. All v10 predecessor/contribution hashes and the frozen v8 baseline hash were verified. The selected widget and native module are absent; the DATE/time option `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HRHHIHCRCCIORIOOIIHROOIIRHIOHH` is already admitted from lifecycle-settings-v9 and was not claimed again. Existing top-level candidate acceptance manifests were inspected for these exact identities. The widget also appears as an original dependency in the existing lifecycle/settings evidence; this does not admit it as a source recovery. This audit checks saved identity membership, not all historical proof validity.

## Original-bytecode binding

`evidence/bytecode-boundaries.json` records exact owners, full descriptors, offsets and supporting source ranges. Fresh `javap -p -c -s -v` witnesses are retained for the native module, admitted time option and selected helper.

- Native module `<init>()V`, offsets 6–31: constructs `timeChangerTime` with default 12000, minimum 0 and maximum 24000, then stores its DATE/time option.
- DATE/time option constructor, offsets 2 and 9: supplies `DATE` to its numeric superclass.
- DATE/time option UI factory, offsets 0/6/9: constructs this exact widget with the original option and parent, then returns it.
- Widget constructor, offsets 3–56: superclass initialization, genuine sun/moon resource IDs, slider construction, option store and one callback registration. Its unique bootstrap links to `RHRIIIOICIOOICOHOIHHIIRORHORIR(FFI)Z`.
- Widget callback, offsets 6/9/19/22/23/24: hit-test, conditional delegation, delegated boolean or false. `getHeight()F`, offsets 7–19: 0.0f for hidden option, otherwise 30.0f.

This is a native settings-row helper. These operands do not establish callback execution, module activation, UI appearance or a Fabric hook.

## Isolated compilation and comparison

The compiler source is byte-for-byte the raw CFR source, with **zero source repairs**: `80d9a7fa4366f7efd3f1c4902ac53c57f68b8dff18db780b789ad29b86b0c8f7`. Both raw and readable navigation inputs are snapshotted under `source-inputs/`; only the raw widget is compiled. The actual source is `sources-01/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHRORCOIORCORROCIRORIIOROOCOHC.java`.

Target compiler: **Adoptium javac 17.0.19**. Runtime for static helpers/disassembly: **Adoptium 21.0.11+10**. Exact binary/release/modules/ct.sym hashes are in input observations and the final input recheck. Target options:

```text
-J-Xmx512m --release 17 -proc:none -implicit:none -g:none -encoding UTF-8 -verbose
-sourcepath <owned empty-sourcepath> -cp <owned original-declaration slices> -d <owned trial directory>
```

No Gradle, annotation processing, implicit source compilation, synthesized dependency stubs, target launch or native library load was used. The final compiler classpath contains **144 genuine original declaration class files**, byte-checked against the JAR, with the selected implementation excluded. ASM is used only on the static adapter tool classpath.

| Stage | Native exit | Emission / strict result |
| --- | ---: | --- |
| Trial 01, reused 90-class declaration slice | 1 | 20 missing-dependency diagnostics; 0 emitted classes |
| Trial 02, expanded 143-class declaration slice | 1 | 1 missing overload/base declaration; 0 emitted classes |
| Trial 03, unchanged source + one original base declaration | 0 | Exactly one emitted class; full owner closure |
| Trial 03 raw strict | 1 | 0 MATCH / 1 MISMATCH / 0 UNRESOLVED |
| Original synthetic identity restored, strict | 1 | Only two StackMapTable facts still differ |
| Candidate-only dead-local pruning, strict | 0 | **1 MATCH / 0 MISMATCH / 0 UNRESOLVED** |

The raw discrepancy includes javac's synthetic `lambda$new$0(FFI)Z` name. The original-bytecode bootstrap and equal private/synthetic access mask 0x1002 independently identify the destination `RHRIIIOICIOOICOHOIHHIIRORHORIR(FFI)Z`. The existing unchanged `RestoreSyntheticMethodNames` tool restores that exact original declaration and typed references. It checks a bijective inverse; it does not change flags or graft code/frames. No class or descriptor is renamed.

The name-restored strict report has exactly two remaining facts: the frame table of `getHeight()F` and the callback. Existing unchanged `PruneDeadFrameLocals` uses candidate instruction liveness without an original input. It removes six dead local slots across three frames (getHeight offsets 17/19; callback offset 23), retains stacks, and verifies that only StackMapTable bytes and enclosing lengths changed. Its saved proof reports idempotence. The oracle was never changed, weakened or filtered. All emitted classes are retained in every comparison.

| Artifact | SHA-256 | Bytes |
| --- | --- | ---: |
| Original class | `aafeca65cc7871736113fcd0900959c4f1a271351218808bc13b30369979bf78` | 6622 |
| Raw javac class | `180a5d4e3c7e62fc03ed83bc6034a5c5ded6c942306ed0faab4353a0a3a5a7f8` | 6398 |
| Original-name-restored class | `3e9735ffb71719d6514a0c457fdbdf1cee4bdc3b555e7038c44cc5fe2675cdeb` | 6416 |
| Final adapted class | `611d60a7ac2ebc708842f4c8cda958a86568717f3cb025ad1c3512aceb767d57` | 6424 |

Verifier source SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`. Final full strict report SHA-256: `1e630649ef1d138381d8158d136c05d3c33b4f96b28747655cf1c884b91f84df`. The final artifact is **not byte-identical** to the original and is **not an untouched javac match**.

## Evidence and reproduction

- `evidence/executed-commands.json`: all 18 native invocations, complete argument arrays, numeric exits, receipt hashes and Python entrypoints.
- `evidence/commands/*/`: stdout, stderr, timestamps and pinned driver revision for every javac/javap/helper/verifier invocation.
- `evidence/reports/trial-03-{raw,named,final}.json`: complete unchanged-oracle reports, including original-only identities; summaries are adjacent.
- `evidence/synthetic-identity-audit.json`, `synthetic-method-names.tsv`, `evidence/frame-prune-audit.json`: exact typed name rule and candidate-only frame proof.
- `evidence/dependency-*.json`: complete classpath membership, original hashes and dependency exclusions.
- `evidence/source-fidelity.json`, `evidence/closure-archives.json`: source identity to navigation input and full readback of raw/named/final closure ZIPs.
- `evidence/input-observations.jsonl`, `evidence/final-input-recheck.json`: current hashes and qualified observation timing for every consumed pinned input.
- `inventory.json`: exact created/changed file inventory across both owned directories, with size and SHA-256, excluding only itself.

The reproduction driver refuses stale destinations and completed-invocation replay. Its invoked phases were `inspect`, `compile01`, `compile02`, `compile03`, `adapt`, followed by `finish`. The first three `inspect` invocations stopped before any native measurement while ledger schema variants were reconciled; the fourth succeeded. A fresh attempt must use new owned destinations; do not delete this proof or overwrite saved attempts.

## Limits and next action

This task adds **one candidate proof**, not a shared admission. There is no source-text identity claim, full JVM verification, runtime equivalence, standalone client build, renderer parity, mode recovery or whole-client readiness claim. Dependency suppliers are original bytecode declarations, not newly recovered source dependencies. Native module and admitted DATE/time option were navigation witnesses only. Static class/code comparison never initialized or executed target classes, the client, native libraries or services. No network, nested agents, shared writes, commits or resets were used. Existing Fabric implementation and documentation, including END_CLIENT_TICK and the absence of a render-scope hook, were left unchanged.

Next: independently review the complete one-class adapted proposal, its failed raw/name-only stages, unique bootstrap name mapping, candidate-only frame-preservation audit and final unchanged-oracle result before considering a coordinator admission. The current admitted baseline stays 663.
