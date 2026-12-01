# Task 06 — bounded HITBOX recovery

**Status: BLOCKED_COMPILER_DECLARATION_FRONTIER. Zero recovered or proposed identities.**

Five isolated target javac invocations failed and emitted **zero classes**. The unchanged strict oracle was **not run**, because there was no candidate class scope to compare. No new source-recovery or equivalence proof was obtained. This attempt does establish a reproducible compiler boundary, original member/descriptor evidence, and two resolved compiler-view obstacles. The admitted baseline remains **663 identities: 331 ordinary + 332 adapted**. Whole-client readiness remains **UNKNOWN**.

## Selection and complete owner closure

The selected helper/config source unit is the small three-class HITBOX module closure. A nested-only line-pattern or config subset was not promoted.

Let `H` denote this exact original owner:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

| Exact suffix appended to H | Original SHA-256 | Role |
| --- | --- | --- |
| `.class` | `7fd822ee1a9ace9512c28dcdb1e9f81294d84525d207fd15a34d5ab07e985eef` | HITBOX owner |
| `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `dab870f1d2b636ba2f29c8cb745e1568aeec3ef5a87b3ded016b0f139264a084` | Nonstatic per-entity config helper |
| `$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | `e61e961e82cf5744e1e65db29c52d5068bd88d33c15593665a8403508377cbeb` | Line-pattern enum |

`evidence/original-closure.tsv` and the original archive enumeration establish exactly these three members. All original bytes are retained in `evidence/original-classes/`; `evidence/commands/original-javap/stdout.txt` is the complete static disassembly. `evidence/original-declarations.json` records every declared member descriptor and flags.

`evidence/admission-audit.json` follows admissions-016 through its predecessor and contribution manifests, including the pinned 502-class v8 baseline. It checks 44 manifests, reconciles 663 unique entries, and finds zero overlaps with this closure. Its unnormalized pipeline labels are 330 `ordinary`, one `ordinary-untouched-javac-output`, and 332 `adapted`; the ordinary total is 331. This checks saved admission membership, not historical measurement replay.

Prior evidence was inspected before attempting compilation: `render-math-v9/RESULT.md`, `render-math-v11/RESULT.md`, and `render-math-v11-retry/RESULT.md`. The v11 source and retry findings show nested/dependency resolution failures and no additions; the retry also retains an unresolved annotation result. None of those sources, outputs, policies, or sealed candidates was modified or rerun. Their current hashes are in `evidence/input-pins.tsv`.

## Source repairs and native identity requirements

The source was forked from the raw navigation tree. Its SHA-256 is `e36f0ae083f11134ad2a3dd22d7479441d25215c120807744782e527d9248aa7`; the separately retained readable source is `139201ebb44f2dfc9aa358ed0dbb7a42291450a86275567b1ace56a11ed95c5c`. Both are 14,582 bytes. The source hypotheses and their actual compiler-input hashes are in `evidence/source-hypotheses.json` and `evidence/h3-results.json`.

H1 makes only two bytecode-grounded source changes: remove the undeclared explicit lambda parameter types `T` and `Parent`, allowing inference from the existing calls. No method body algorithm, literal, explicit member name, or declared native signature was invented.

* The event callback is witnessed by H's private synthetic `OOOIOHCCCRHHIIRHHIORRIOIRORICO`, descriptor `(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC;)V`, Code offsets **0–66**; original javap lines **835–887**.
* The UI callback is witnessed by H's private synthetic `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`, descriptor `(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V`, Code offsets **0–16**; original javap lines **816–833**.

The native source cannot express an enclosed class with the same simple name as its enclosing class. H2 therefore tests the temporary outer source spelling `Task06Hitbox`, retaining both nested classes and their inner names. Its explicit three-owner bijection is recorded in the source manifest. H3 additionally uses the temporary spelling `Task06BooleanSetting` at eight direct type sites. Package references sharing the original Boolean-setting prefix remain package references. These are compiler namespace hypotheses, not native-identity or ordinary recovery results. No temporary output was accepted, and no restoration was attempted after zero emission.

The config helper remains nonstatic throughout. Its original constructor descriptor includes the enclosing H parameter followed by `String` and `Predicate` (original javap lines **1368–1383**). The original synthetic enclosing-instance field is `CHIORHROHCIIHRHIRCHHRCCOOORRCO`, descriptor `LH;` with H expanded as above, flags `0x1010` (lines **1364–1366**). The enum constructor descriptor is `(Ljava/lang/String;III)V` (line **1906**). A future complete candidate must retain these identities/descriptors and separately account for native synthetic field/method names; none has yet been compared successfully.

## Actual compilation measurements

Compiler: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe`, **javac 21.0.11**, targeting `--release 17` to match original classfile major version 61. All target calls use UTF-8, `-g:none`, `-proc:none`, `-implicit:none`, `-Xmaxerrs 200`, an explicit empty sourcepath, an explicit bounded classpath, and a separate empty output directory. Full executable/argument arrays, cwd, start/end timestamps, actual exits, stdout, and stderr hashes are retained under `evidence/commands/`.

| Attempt | Material input / classpath | Exit | Errors / warnings | Emitted | Strict |
| --- | --- | ---: | ---: | ---: | --- |
| H0 native | Unchanged raw source; 57 genuine original declarations + local Guava/Lombok | 1 | 6 / 27 | 0 | Not run |
| H1 native | Two inferred-lambda repairs; same classpath | 1 | 6 / 27 | 0 | Not run |
| H2 compiler namespace | Temporary outer spelling; full three-class source; same classpath | 1 | 3 / 27 | 0 | Not run |
| H3 bounded view | H2 plus Boolean-setting spelling; 57-class compiler view | 1 | 1 / 24 | 0 | Not run |
| H4 builder supplement | Same source bytes as H3; add one genuine builder declaration | 1 | 1 / 24 | 0 | Not run |

The 57 original supplier declarations were selected from target constant-pool class/descriptor references plus recursive superclass/interface declarations. All three original target classes were excluded from every compiler classpath. No supplier source was rebuilt. The local repository copies of Guava 33.3.1-jre and Lombok 1.18.30, and the three ASM 9.8 tool dependencies, were copied into this owned tree; donor paths and hashes are retained. Library availability does not assert those versions were the original build's dependencies.

The unchanged `CompilationNamespaceView.java` was compiled once in the owned build prefix and invoked once with an explicit **57-class** selection. This is a bounded declaration view, not full-JAR regeneration. It remaps the Boolean-setting type to avoid class/package masking, and clears only `ACC_SYNTHETIC` on one existing public superclass method:

```text
owner: com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
method: RRHOIIORCCIIIOHRICCCOIRCCORIII
descriptor: ()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
original flags: 0x1001 (ACC_PUBLIC | ACC_SYNTHETIC)
```

The original superclass method exists and delegates at Code offsets **0–4**; it was not stubbed. See supplier javap lines **3056–3068**. The method's synthetic flag explains javac's earlier inherited-abstract-method complaint. The compiler-view audit records reversible canonical identity and exactly the declared visibility delta. Original archive bytes were never changed. The tool source hash is `ae4d90d535e32b2c04692029a92a0fb256f3d70f2495408e9b1bf2ebff4e64a8`.

## Precise final declaration frontier

H3 first failed because the superclass declaration surface needs `com/moonsworth/lunar/client/util/RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI`. H4 supplied that exact original class unchanged, increasing the supplier count to 58. Its declaration is the one-method generic `T build()` interface; no substitute was authored.

H4 then fails at source line 30 while attributing the subclass:

```text
cannot access CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
class file for com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC not found
```

This is the **next missing compiler supplier**, not a claim that the original class is absent. It is present in the original JAR (1,084 bytes; SHA-256 `e5295aff7ec0d401cbfb9809c0e29e0c9581c21e4daf0fcb65f59c5b896b918e`). Its exact bytes and static disassembly were retained solely as blocker evidence and were **not** added to a compiler classpath. See `evidence/blocker-original-presence.json`, `evidence/blocker-original-classes/`, and `evidence/commands/blocker-javap/`.

The missing class is a generic builder-backed trait key, extending `.../ORHHHIOORROROCCHCIRHHCIHHHIHRC/RHRIIIOICIOOICOHOIHHIIRORHORIR`. The superclass publicly exposes it through this overload (supplier javap lines **2937–2950**, Code offsets **0–11**):

```text
CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
(Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;Ljava/util/function/Consumer;)Ljava/lang/Object;
```

Its original constructor is `(ILjava/util/function/Supplier;)V`; its builder getter erases to `()Lcom/moonsworth/lunar/client/util/RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI;`. The declaration frontier crosses from the HITBOX helper into the shared trait/config API. The bounded attempt stops here; no broad render/math source dependency rebuild was started. This is not an exhaustive dependency inventory, nor proof that the next supplier alone would make compilation pass.

Twenty-four warnings also remain for omitted annotation-value owners `com/moonsworth/lunar/client/util/CCCCROOICIHRIRRCOOHHRROHOHOOIH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` and `com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`. They were not treated as successful metadata recovery or hidden with warning suppression.

**Next action:** in a new bounded attempt, supply the genuine builder-backed trait-key declaration and inspect the additional compiler-visible generic/member closure before expanding further. Retain the explicit compiler-view aliases and synthetic visibility evidence. Compile the entire three-class source unit; only if the entire expected closure emits should native identities be restored and the unchanged strict oracle run against every emitted class. Preserve any mismatches and do not admit a nested subset.

## Evidence, commands, and limits

All new files are confined to `decompiled/agent45-wave2/06-hitbox-recovery/` and `fabric-mod/build/agent45-wave2/06-hitbox-recovery/`. `inventory.json` lists every exact file path, byte size, and SHA-256 in both owned prefixes, excluding itself; no shared file was edited. `result.json` contains the machine-readable status, source/input bindings, original closure, blocker, measurements, and actual JDK command receipts. `evidence/compilation-results.json`, `h3-results.json`, and `h4-results.json` retain every target compiler outcome.

The root-level preparation/driver commands actually run were:

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' 'decompiled/agent45-wave2/06-hitbox-recovery/PrepareHitbox.java' 'D:/projects/Lunar-client-crack'
node 'decompiled/agent45-wave2/06-hitbox-recovery/audit-admissions.cjs'
node 'decompiled/agent45-wave2/06-hitbox-recovery/make-hypotheses.cjs'
node 'decompiled/agent45-wave2/06-hitbox-recovery/run-compilations.cjs'
node 'decompiled/agent45-wave2/06-hitbox-recovery/run-namespace-attempt.cjs'
& 'decompiled/agent45-wave2/06-hitbox-recovery/run-builder-supplement.ps1'
& 'decompiled/agent45-wave2/06-hitbox-recovery/snapshot-blocker.ps1'
node 'decompiled/agent45-wave2/06-hitbox-recovery/finalize.cjs'
```

Three direct `run-tool.cjs` javap calls are preserved with their complete actual argument arrays under command labels `original-javap`, `supplier-javap`, and `blocker-javap` (the last is invoked by the blocker snapshot script). Together with compiler-version, five target compiles, one adapter-tool compile, and one adapter-view invocation, the receipts cover **11 JDK child invocations**; the separate preparation source-launcher invocation makes **12**. There were **zero strict-oracle, restoration, frame-rewrite, or target/client execution calls**. Node/PowerShell driver processes and read-only tool calls are outside that count.

Two initial owned-tool setup calls failed before launching any target compiler: the admission reader initially assumed every `classes` field was an array, and the first javap wrapper call lacked its `commands` parent directory. The tools were repaired and the unexecuted work then ran. `evidence/setup-qualifications.json` preserves these failures. No completed compiler/adapter measurement was replayed.

The preparation utility's descriptor-string overapproximation additionally yielded `ineNumberTable` and `ookup` from non-descriptor constant-pool strings. They remain visible in `missing-direct-suppliers.tsv` and are explicitly excluded from real dependency-blocker claims. The two genuine external names listed there, Guava `Maps` and Lombok `Generated`, were supplied from the pinned local JAR copies. This inventory helper is not the strict oracle and its token overapproximation produced no accepted class or hidden failure.

Initial orientation reads precede the first current hash pins; no temporal claim is backdated. Terminal pin checks establish only that the inspected inputs still match their recorded current hashes. The oracle source remains unchanged at SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`, policy `resolved-class-structure-v1`; it was not invoked on an empty scope or on original bytes to manufacture a candidate result. No recovered-source identity, successful JVM verification, runtime behavior, complete runtime closure, native/pixel parity, or standalone client build is claimed.

No nested agents, network, dependency installation, Git mutation, Gradle run, supplied client/class execution, native library loading, private-profile access, shared source edits, admissions edits, or shared generated-output writes occurred.
