# Task 01 — FPS helper closure

Status: **COMPILE_SUCCESS_STRICT_UNRESOLVED_NOT_RECOVERED**.

One previously unadmitted source-owner closure (one outer helper and its static
nested builder) was forked from navigation source and compiled in isolation.
The final candidate preserves every original binary owner and method descriptor.
The unchanged current strict oracle selects both emitted classes and reports
**0 MATCH, 0 MISMATCH, 2 UNRESOLVED**. No class is proposed for admission.
There is new compilation and bytecode-correspondence evidence, but **no new
strict recovery proof**. Runtime, source-text identity and whole-client readiness
are not established.

## Scope and prior evidence

All new files are under `decompiled/agent45-wave2/01-fps-recovery/` and
`fabric-mod/build/agent45-wave2/01-fps-recovery/`. No shared source, admission,
sealed candidate or generated output was edited. No nested agent, dependency
installation, network, Gradle, target execution, client launch or native/service
execution was used. Static `javap`, the JDK compiler, and repository verification
tools were the only Java operations.

Read the wave README and `fabric-mod/docs/deobfuscation/README.md` first, then the
prior `fps-v2` summary, alias-experiment README, `fps-v3/README.md`, and
`HUD-EVENT-FLOWS.md`. The v2 alias evidence leaves the compiler-generated
`lambda$new$0(Z)Ljava/lang/String;` versus original
`CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String;` identity discrepancy.
The v3 experiment restores the synthetic name and leaves one StackMapTable fact.

Crucially, those are historical boundaries, not the current admission frontier.
Following all checkpoint links from `coordinator-admissions-v10/admissions-016.json`
through v9 to `cycle-index-v8/class-index.json`, using the existing
`admission-rows.cjs` schema adapter, reconstructs **663 unique admitted identities**.
The FPS owner is already an adapted MATCH after type restoration, synthetic-name
restoration, and candidate-only dead-frame-local pruning. Its recorded final
class hash is `9fabe4069ff681730ced3cf4c8511d78b6d296fad3da5a0c072f20ecb352bd7a`.
It was not rebuilt, transformed or reverified here. `evidence/admission-check.json`
retains the complete selected admission row, transformation chain and hashes of
the traversed manifests. Pinned contribution references were rehashed.

The selected unadmitted helper is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

Its complete original source-owner closure contains exactly:

| Binary suffix | Original bytes | Original SHA-256 |
| --- | ---: | --- |
| `.class` | 3,620 | `608fcfcaf15abe7e322b6ec52a621777ed529ac3a4763aaaec0c14e727ffd56c` |
| `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | 3,966 | `723646c37200c17904937b376f758aefde33fe1694071a9f4acc532107a11171` |

Neither identity occurs in the reconstructed admitted set. The original JAR was
enumerated for the exact owner and `$` descendants and those two entries were
extracted only into the owned build directory. `evidence/original-closure.json`
records exact entries, lengths and hashes. Original source is
`decompiled/render-complete/raw/<owner>.java`, with a readable counterpart pinned
as navigation evidence. The final source is `attempt-03/sources/<owner>.java`.

## Why this is on the FPS helper path

For notation below, `H` is the selected helper owner, `T` is the same package's
`OHICCRROROHOORIOHHOIHIHHIRCOHC` typed renderer, and `F` is the original FPS owner
retained in `evidence/admission-check.json`. These are report abbreviations only.

Original-JAR `javap -p -s -c -v` establishes:

- `F::<init>()V` PC49 creates `Boolean2ObjectFunction`; bootstrap 0 targets
  `F::CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String;`, access `0x1002`.
  PC54 passes the function to the five-argument `T` factory. See
  `evidence/02-javap-2.stdout.log:151-181,223-268`.
- The factory descriptor and its PC0/PC10 construction of `T$1` are retained at
  `evidence/02-javap-3.stdout.log:2043-2059`. `T$1` has three methods and does not
  override the default helper accessor. Its
  `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;` invokes
  `Boolean2ObjectFunction.get(Z)Ljava/lang/Object;` at PC5. See
  `evidence/04-typed-factory-anonymous-javap.stdout.log:58-101`.
- `T::OCHCCIOICICHOICRRCOCHOIOCOHCCO()LH;` (expand `LH;` with the exact helper
  owner above) returns `H.RIROOORHRHHOCIIRIOHRHIIRRHHCCO` at PC0;
  `T`'s constructor calls the accessor at PC310 and stores the result at PC313.
  Both exact expanded descriptors are in `evidence/02-javap-3.stdout.log`.
- The typed renderer invokes all four helper evaluators; examples occur at
  PCs18,8,10,41 in the respective original methods, with complete declarations
  and operands retained in the same disassembly. This supports selection of a
  default predicate/helper closure rather than an unrelated HUD owner.

This is static construction, inheritance and operand evidence. It does not
establish successful dispatch or runtime activation. The FPS function remains a
**Boolean2ObjectFunction value provider**, not an event listener or event Consumer.

## Bounded compiler attempts

Compiler: full JDK **21.0.11+10**, `javac 21.0.11`, with `--release 17`.
Inputs are the original JAR and the existing, genuine
`decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar`
(`14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998`).
No stub or invented dependency declaration was used. Processing and implicit
compilation are disabled; sourcepath is a fresh empty directory.

Common options:

```text
--release 17 -proc:none -implicit:none -g:none -encoding UTF-8
-sourcepath <owned-attempt>/empty-sourcepath
-classpath <original-jar>;<existing-lombok-jar>
-d <owned-attempt>/classes <one-owned-source>
```

| Attempt | Source change | Compiler result | Emitted | Strict result |
| --- | --- | --- | ---: | --- |
| 01 | Exact raw-source copy | exit 1; one package/class collision | 0 | not run; no outputs |
| 02 | Same source bytes | exit 0 using lookup-only exclusion | 2 | 2 UNRESOLVED, exit 1 |
| 03 | Bytecode-grounded pattern-variable spelling | exit 0, same exclusion | 2 | 2 UNRESOLVED, exit 1 |

Attempt 01 directly invokes `javac.exe`; it fails because the helper's package
clashes with the class of that same name in its parent package. Attempts 02 and
03 use the existing `OriginalSourceCompiler.java` with exactly this hidden binary
name:

```text
com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

The worker uses the JDK's standard `JavaCompiler` and suppresses only lookup of
that exact colliding class. Its receipts report the observed exclusion,
`classfile_rewriting=false` and `target_classes_loaded_or_executed=false`.
No compiler view JAR, member renaming, bytecode patch, frame transformation or
identity adaptation is applied to these candidates.

The only substantive source clarification is in
`COCIOHCCRRICOHHIOOIRCRHRIIRIRC(Ljava/lang/String;)Lcom/moonsworth/lunar/client/util/RCRCIRCCHIIHOCCRRICHICCCRHRHIH;`.
CFR spells pattern matching as an assignment to a predeclared temporary followed
by an explicit cast. This compiles to `dup; astore_2` at PCs8-9 and the cast
variable in slot3. The original instead has `astore_3; aload_3` at PCs8-9 and the
cast result in slot2. Restoring the Java 17 `instanceof Type variable` spelling
reproduces all **19** original instruction/operand/PC lines in that method.
No method body was invented and no method/field was renamed.

Across the final outer/helper pair, the explanatory javap comparison accounts for
**20 method identities and 141 original instruction lines** (66 outer, 75 builder).
All instructions, rendered descriptors, method flags and stack/local limits
agree. Of the 20 compared method records, 19 agree including rendered frame data;
the remaining method differs in its StackMapTable. This is a bounded explanatory
comparison, not a strict oracle or admission decision. It deliberately retains
PCs, local slots and frame encodings and normalizes only CP indices/whitespace.
The comparison does not certify class/field metadata, annotations or arbitrary
attributes. See `compare-disassembly.mjs` and
`evidence/disassembly-comparison.json`.

Final source SHA-256:
`a3be7fa2ea285c871f0983e438e9c35dedcdaacf11dd49053bc8dfce36bfe2e3`.
Final emitted hashes:

| Binary suffix | Candidate bytes | SHA-256 |
| --- | ---: | --- |
| `.class` | 3,389 | `fbba229b92f0980aaf1dd8924f67ec5bd3aa1a833750b5c0fe7915c0d6aebb11` |
| `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | 3,702 | `e5bf1db6f5fde42daf58d9eb1777893095593c1289471f3bba47fe72dc745eb4` |

The two emitted identities equal the complete original closure; there is no
partial-owner promotion. Complete input, source, compiler and output hash records
are in each `attempt-NN-inputs.json` and `attempt-NN-emitted.json`.

## Exact remaining blockers

1. The current unmodified `RecoveredClassVerifier.java` hash is
   `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
   It refuses original `RuntimeInvisibleTypeAnnotations`: method context on the
   outer class and field context on the builder. Both whole selected-class
   results are UNRESOLVED. The historical fps-v2/v3 oracle hash is different;
   this report does not imply that the repository tool never evolved.
2. The existing `TypeAnnotationAudit.java` was used, not reimplemented. Its
   `--selection all` reports **ANNOTATION_DIFFERENT for both classes**. The outer
   candidate lacks the original Nullable METHOD_FORMAL_PARAMETER target `0x16`,
   parameter0; the builder lacks four Nullable FIELD targets `0x13`. This is a
   real candidate discrepancy in addition to the strict oracle support gap.
   The original bundled `org.jetbrains.annotations.Nullable` declaration has
   METHOD/FIELD/PARAMETER/LOCAL_VARIABLE targets and **no TYPE_USE**. Javac
   consequently emits declaration/parameter annotations rather than the original
   type-use attributes. See `attempt-03-type-annotations-{0,1}.json` and
   `attempt-03-nullable-declaration.stdout.log`. No annotation was stripped,
   synthesized or grafted from original bytes.
3. At PC27 of the outer evaluator, the original has a chop frame (type250,
   offset_delta27) dropping its unused String parameter; javac retains it in a
   same frame (type27). Source instructions and limits `2/4` agree, but frame
   facts do not. No frame repair was attempted.

Next action: retain this as an unadmitted candidate. A separately scoped future
attempt would need a genuine suitable annotation-declaration input with proven
provenance, correct source annotation placement, strict-oracle support for those
attributes (without skipping or normalizing them away), and separately audited
candidate-derived frame handling. Repeat strict comparison over **both** classes
only after those boundaries are addressed. Supplemental annotation equality or
instruction agreement alone cannot promote this closure.

## Commands and evidence

These top-level commands were actually run from the workspace root:

```text
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs inspect
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs compile attempt-01
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs fork attempt-01 attempt-02
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs compile attempt-02 lookup-filter
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs fork attempt-02 attempt-03
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs compile attempt-03 lookup-filter
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs supplemental attempt-03
node decompiled/agent45-wave2/01-fps-recovery/compare-disassembly.mjs
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs flow
node decompiled/agent45-wave2/01-fps-recovery/investigate.mjs preservation
node decompiled/agent45-wave2/01-fps-recovery/finalize.mjs
```

The pattern-variable source edit between fork03 and compile03 is preserved by
the retained attempt02/03 source versions. Each native compiler, verifier,
annotation-audit, disassembler and extraction invocation has an exact argv/cwd
receipt, numeric exit, stdout and stderr under `evidence/*.command.json`,
`*.result.json`, `*.stdout.log`, `*.stderr.log`. Both full strict JSON reports
are retained, including original-only class lists. Existing successful FPS
commands were not replayed.

Exploration used bounded repository reads and PowerShell JSON/ZIP inspection.
`python --version` failed because the Windows Python alias has no interpreter;
`node --version` returned v22.22.3, which was then used for owned orchestration.
Early exploration shell/read invocations were not recorded with native timing
receipts; no timestamps or retrospective timing proof are claimed. JDK platform
hashes were captured after compilation and explicitly labeled current-context
pins rather than before-execution proof. Newly observed compiler-worker and
supplemental-tool inputs were pinned in their individual attempt manifests.

`evidence/input-preservation.json` and `evidence/final-verification.json` verify
the protected inputs and all recorded source/compiler/output pins.
`changed-files.json` is the exact inventory of files created in the two owned
trees (including itself); `inventory.json` hashes the artifacts except itself.
`result.json` is the machine-readable outcome. These inventories describe this
worker's files, not the state of concurrent workers' unrelated trees.
