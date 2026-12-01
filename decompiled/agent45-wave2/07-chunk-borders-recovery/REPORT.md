# Task07 — CHUNK_BORDERS event-helper recovery

Status: **one complete unadmitted helper source unit compiled and strict-matched**. The recovered unit is the two-value keyboard-action discriminator directly referenced by the CHUNK_BORDERS keyboard callback. It is a shared event dependency, not a claim of exclusive CHUNK_BORDERS ownership. No generic math was selected or changed. No admission was made.

## Scope and selection

All writes are confined to `decompiled/agent45-wave2/07-chunk-borders-recovery/` and `fabric-mod/build/agent45-wave2/07-chunk-borders-recovery/`. Both destinations were new. Shared sources, admissions, sealed candidates, original JAR and existing build outputs were not edited. No network, nested agents, Gradle, target classes, client, natives or services were run. Java execution was limited to compiler/version tools, `javap`, and the static structural verifier.

`selection.json` reconstructs **663 distinct admitted identities** from the v8 class index, cumulative v9 admissions-008 contribution manifests, and v10 admissions-001 through admissions-016. These input files and the ledgers have current hashes recorded. The discriminator, keyboard event, render event and module owner are absent from that union. This is a selection check, not a fresh independent audit of the entire admission chain. A bounded search of existing event/render/HUD candidate source trees and an exact original-path glob found no previous source candidate for the selected discriminator.

Exact original internal owners (labels below are report shorthand only):

```text
A = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
K = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
R = com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
M = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

Final original-name source: `sources-h2/` followed by `A.java`. It is a **byte-for-byte unchanged fork** of `decompiled/render-complete/readable/A.java`: 278 bytes, SHA-256 `45a9eb5a220b358d099bae730a3ded0b04ff26d1283e0f512934a6c2f2ba7fa2`. The source retains its explicit empty constructor/static block and existing obfuscated name; no bodies, methods or aliases were invented. The same exact file was used for H2 and H3.

## Measurements and preserved attempts

| Attempt | Target | Compiler / options | Emitted target classes | Strict result |
| --- | --- | --- | --- | --- |
| H1 | Complete render-event owner R | javac 21.0.11, `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8` | 0 | Not run: compiler exited 1, four errors |
| H2 | Complete discriminator owner A | javac 21.0.11, same options, empty classpath/sourcepath | 1 | 0 MATCH / 1 MISMATCH / 0 UNRESOLVED |
| H3 | Same discriminator source A | **javac 17.0.19**, same options, empty classpath/sourcepath | **1** | **1 MATCH / 0 MISMATCH / 0 UNRESOLVED**, selected scope PASS |

H2's only two reported differences are MethodParameters on enum `<init>(Ljava/lang/String;I)V` and `valueOf(Ljava/lang/String;)LA;`. JDK 21 emits those entries even without `-parameters`; the original lacks them. H3 changes only the installed compiler to JDK 17. No output filtering, namespace/member renaming, classfile adaptation, metadata deletion, frame pruning, or oracle change was used. H2 remains preserved as a mismatch.

The strict policy is the unchanged repository `RecoveredClassVerifier`, `resolved-class-structure-v1`, source SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`. Its sources were compiled into the owned build tree with release 17; it was run by JDK 21 over the **entire H3 target-emission directory**, containing exactly `A.class`. Tool-generated verifier classes are separately inventoried and are not counted as recovered target identities.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Artifact | Bytes | SHA-256 |
| --- | --- | --- |
| Original A.class | 1458 | `cdeede5c5f38e740040a82c31191bf191fc2c904776bf6d7c61223752abeabea` |
| H2 raw A.class | 1456 | `bc6efdb9cbb5e834fe711c5f1745a446daf43b677c41372758b473ea2b66874f` |
| H3 raw A.class | 1376 | `dfbfd61202cbd1a386da5f56cd33a3e1376a2c21c04a8004d8266796ee230443` |

The H3 output is not byte-identical to the original. The strict comparator ignores specified debug/source attributes, constant-pool numbering/unused entries and member order; its full limits are retained in `evidence/h3-strict-full.json`. The original class has 3 fields and 5 methods, no nested class closure. H3 emits the same complete identity/descriptor set: enum fields `UP`, `DOWN`, `$VALUES`; methods `values`, `valueOf`, `<init>`, `$values`, `<clinit>`. Full descriptors are in `result.json` and `evidence/h3-emitted.json`.

## Original-bytecode listener and lambda grounding

The following are static operands and bootstrap relationships, not callback execution or activation claims. Full unabridged descriptors and evidence ranges are also saved in `result.json`.

1. `M.<init>()V`: offsets **252–258** query an obfuscated version predicate and conditionally skip the keyboard registration to offset 275. No version meaning is inferred. Offset **264** loads `K.class`; **267** is `invokedynamic accept:(LM;)Ljava/util/function/Consumer;` with bootstrap **0**; **272** invokes the event bus method `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Ljava/lang/Class;Ljava/util/function/Consumer;)V`. Bootstrap 0's implementation is `REF_invokeVirtual M.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(LK;)V`; the instantiated SAM is `(LK;)V`, erased SAM `(Ljava/lang/Object;)V`. See `evidence/module-original-javap.stdout.log:665–672,2404–2409` and navigation source `M.java:42–48`.
2. That exact **private synthetic** callback, `M.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(LK;)V`, invokes `K.CCCHIHHCOHOROHIHOCROOCCOCROOIO()LA;` at offset **1**, reads **A.DOWN** at **4**, and compares identity at **7**, branching to return at 69 on inequality. This is the direct CHUNK_BORDERS consumer proof for A. Later operands reference `KEY_G`, `KEY_F3`, and `setEnabled(Z)V`; this report does not infer physical input delivery, actual module toggling or producer behavior. See module javap lines **2352–2384**; navigation source `M.java:45–46`.
3. `K.CCCHIHHCOHOROHIHOCROOCCOCROOIO()LA;` is a field getter: offset **1** reads `K.IIOHRROORHOOHROCORCRCIOOHCRCCI:LA;`, offset **4** returns it. See `evidence/key-event-original-javap.stdout.log:612` onward; navigation source `K.java:111–114`. The selected enum is therefore a declared event discriminator, not a guessed event class.
4. `M.<init>()V` offsets **276**, **279**, **284** respectively load `R.class`, create a Consumer via bootstrap **1**, and invoke `M.handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V`. Bootstrap 1 names `REF_invokeVirtual M.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LR;)V`. This render listener is separate from the keyboard listener; no conflation of their lambda identities is made. See module javap **673–677,2410–2414**; source `M.java:50–72`.
5. The initially attempted R contains its own Supplier: `R.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(renderer,camera,F)V` offset **8** is `invokedynamic get:(renderer,camera,F)Ljava/util/function/Supplier;`, bootstrap **0**, implementation `REF_invokeStatic R.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(renderer,camera,F)LR;`. The exact implementation is private static synthetic and invokes `R.<init>(renderer,camera,F)V` at offset **7**. This is **R's Supplier**, not one of M's listener Consumers. See `evidence/event-original-javap.stdout.log:127–140,238–258`; source `R.java:22–24,48–52`.
6. Original `A.<clinit>()V` constructs `UP` with ordinal 0 at offsets **0–10**, `DOWN` with ordinal 1 at **13–23**, then calls `$values` at **26** and stores `$VALUES` at **29**. Original `$values()[LA;` reads `UP` at **6** and `DOWN` at **12**. See `evidence/action-original-javap.stdout.log:107–145`; navigation `A.java:6–8`. Original and H3 identities/descriptors are read back statically.

The native module trace identifies M by its `CHUNK_BORDERS` literal and the existing module-construction index; original `M.getId()Ljava/lang/String;` also directly returns that literal. This report does not establish dispatch reachability, event generation, enabled lifecycle, bridge implementations or rendering parity.

## Commands, archives and readback

All actual compiler, javap and strict-verifier invocations have exact executable hashes, argument arrays, working directory, numeric exits and stdout/stderr hashes in `evidence/*.command.json` / `*.result.json`. `COMMANDS.md` renders those same commands for PowerShell. The invocation scripts used, in order, were:

```powershell
node decompiled/agent45-wave2/07-chunk-borders-recovery/inspect.cjs
node decompiled/agent45-wave2/07-chunk-borders-recovery/evidence.cjs
node decompiled/agent45-wave2/07-chunk-borders-recovery/compile-h1.cjs
# An additional recorded action-original-javap call used evidence.cjs's run helper.
node decompiled/agent45-wave2/07-chunk-borders-recovery/inspect.cjs
node decompiled/agent45-wave2/07-chunk-borders-recovery/compile-h2.cjs
node decompiled/agent45-wave2/07-chunk-borders-recovery/compile-h3.cjs
node decompiled/agent45-wave2/07-chunk-borders-recovery/finalize.cjs
```

The scripts intentionally refuse to overwrite prior compiler/evidence stages. Do not rerun them into populated destinations; copy/adapt to a fresh owned attempt directory. A preliminary `python -` probe failed because Python was not installed. Early admission-inspection probes failed on heterogeneous JSON schema shapes; the saved inspector handles those shapes and finishes with exactly 663 distinct entries. Those exploratory failures did not compile targets or write shared files.

`evidence/h3-raw-classes.zip` is the complete final raw target emission, independently reopened and compared byte-for-byte with the compiler output. `evidence/h2-raw-classes.zip` preserves the unsuccessful JDK 21 comparison. `evidence/original-action.class` preserves the original selected member. `result.json` records exact file inventories for both owned trees and machine-readable commands, measurements, descriptors, hashes, blockers, caveats and next action. `verification.json` confirms final readback and unchanged pinned inputs. Some orientation reads preceded first input pins; current hashes are not retrospective timing proof.

## Remaining blockers and next action

The selected helper has no compilation or strict-comparison blocker. It remains **unadmitted pending coordinator review**. The next action is independent review of the one-class H3 source/compile/archive/strict closure and, if accepted, a coordinator-owned admission; no shared admission edit was attempted here.

The larger R event remains blocked in H1 by: (1) package `.../client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` clashing with an original class of the same name, (2) absent ichor annotation class, (3) `it.unimi.dsi.fastutil.Pair`, and (4) `org.joml.Quaternionf`. Exact diagnostics and compiler inputs remain in `evidence/h1-*` and `sources-h1/`. Existing namespace-view tooling was inspected but not run or changed. The local dependency supplier catalog records a genuine ichor annotation in `downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar`; using that donor still requires a bounded, hashed dependency selection. A future R attempt should resolve those inputs and the package collision, then explicitly preserve the original synthetic Supplier identity and compare its entire emitted closure. No claim is made that fixing four diagnostics would be sufficient for strict equality.

**New proof obtained:** one complete original-name event-helper source unit compiles without target dependencies and strictly matches its original class under the existing structural policy. This is not original source-text identity, byte identity, general behavioral equivalence, JVM verification, runtime activation, whole-module recovery or whole-client readiness.
