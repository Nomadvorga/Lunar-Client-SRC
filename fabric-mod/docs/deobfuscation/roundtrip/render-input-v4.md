# Fourth-cycle original GUI input/render callback slice

November 29, 2026. Final measured status:
**COMPILE_COMPLETE_STRICT_PARTIAL_FRAME_PASS_REJECTED**.
Four original source owners were selected; exactly three target source trials
were executed. Ordinary compilation failed. The final adapted compilation emits
four classes, and the unchanged strict oracle reports **2 MATCH, 2 MISMATCH,
0 UNRESOLVED and 0 missing original entries**. The complete selected slice does
not pass. This work adds **zero ordinary-compilation matches** to the cumulative
ledger; the two interface matches remain evidence from an adapted batch.

## Selection and dependency boundary

The selection is a small original GUI component/composite callback slice near
the existing GUI/HUD recovery investigation. It covers three constructor mouse
callbacks, child hit testing and traversal, keyboard forwarding, render
traversal, and the child `isEditing()` contract. It does not establish delivery
from a HUD-editor screen or FPS module. Original GUI screens, specialized
components, rendering/keyboard bridge types, fonts, and other unselected owners
remain explicit immutable binary dependencies. Compilation is complete for the
four selected owners against those dependencies; their entire dependency graph
has not been recovered as source. No replacement stubs were introduced.

Let `G` denote this exact original internal-name prefix:

```text
com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

| Selected original owner | Role | Final strict result |
| --- | --- | --- |
| `G/HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | Composite, three mouse callbacks, keyboard/render child traversal | MISMATCH |
| `G/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | Base component, callback fields and invocation/hit-test methods | MISMATCH |
| `G/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | `boolean isEditing()` contract | MATCH |
| `com/moonsworth/lunar/client/util/ORICIOIIIIIORCHCICCRHRORRRCCHR` | Functional `boolean accept(float,float,int)` callback | MATCH |

All four original class majors are **61**. Target compilations use the actual
JDK 17.0.19 compiler, not JDK 21 with a release flag standing in for JDK 17.
The coordinator and offline Java tools use JDK 21.0.11. Four source owners are
within the eight-owner limit. Lambda implementation methods are included in
their owning classes; these sources emit no additional nested or synthetic
class entries. Every emitted class is selected for each completed strict check.

The selected original class hashes, raw-source hashes, final-source hashes,
full original `javap -c -p -s -v` dumps and line-level source patches are indexed
by [selected-source provenance](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/selected-source-provenance.json).
The initial [prepared receipt](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/prepared.json)
is historical; its `PREPARED_NO_COMPILE` status and initial copied-source hashes
predate the saved experiment results and repairs.

## Three source trials

| Trial | Inputs and treatment | Compile result | Emitted classes |
| --- | --- | --- | ---: |
| 01 ordinary | Four copied CFR sources, generic repair, original JAR classpath | COMPILE_FAILED, 24 errors | 0 |
| 02 adapted | Audited compiler namespace; constructor parameter alpha rename | COMPILE_FAILED, one unresolved static invocation owner | 0 |
| 03 adapted | Exact static invocation type-use corrected using original CP53/PC4 | Compile exit 0 | 4 |

Trial 01 diagnostics include original class/package namespace collisions and
Java's prohibition on reusing the enclosing constructor parameter name for
locals inside its lambda bodies. Trial 02 leaves one namespace ambiguity:
a static method's spelling also matches an original descendant class path.
The third trial corrects only that invocation owner. Its arguments and target
method descriptor remain unchanged.

See the saved [ordinary report](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/plain-report.json),
[ordinary compiler log](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/plain-compile.log),
[trial-02 diagnostics](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/experiment-02-adapted-compile-stderr.log),
[trial-03 source repair](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/experiment-03-source-change.json)
and [trial-03 compiler receipt](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/experiment-03-source-compile-result.json).
There is no fourth source trial. Tool bootstrap failures and a failed metadata
export are retained in [development diagnostics](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/development-diagnostics.md);
no completed target compilation or strict comparison was rerun.

## Bytecode-backed repairs and adapted proof

The copied composite's private `<C> List<C>` filter changes its temporary list
from `ArrayList<Component>` to `ArrayList<C>` and adds the corresponding `(C)`
source cast at insertion. Unbounded `C` erases to `Object`, preserving the
original `ArrayList.add(Object)` call without adding a runtime checkcast for
that insertion. The raw CFR tree remains unchanged. The constructor parameter
is renamed to `parent`, with the same value passed to `super`; this removes
illegal source shadowing in three lambdas.
The saved copied-source repair also removes one terminal empty line from the
composite; final source patches and provenance record that whitespace change.

Six explicit class aliases in [namespace.json](../../../../decompiled/roundtrip-candidates/render-input-v4/namespace.json)
resolve original class/package collisions. The unchanged
`CompilationNamespaceView.java` builds a class-only compiler input from the
original JAR. All **17,432** class entries pass forward/inverse canonical
identity; no access flags, method names or literal strings are changed. The
tool reserializes all classes, so byte differences across all view entries are
not described as 17,432 type renames or recovered classes. Resources are
omitted, and the view is an offline compiler artifact. Selected alias audits,
view summary and inverse-type audit are retained under `evidence/`.

For trial 03's component hit-test method
`COCICIOHOOIIHHHIRCHORHIIHOHRIR(FFI)Z`, original CP53 at PC4 specifies
`HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` as the
static invocation owner, with descriptor `(DD)L.../ICOIIRIRRICCHHCCHRIHCHIROCOOHO;`.
Only that exact source type-use is rebound to configured alias `c000`.

After inverse type restoration, six proven synthetic method names are restored:
one base default-supplier lambda, three composite constructor callbacks, and
two composite `isEditing` predicates. Constructor producer sites, bootstrap
indices, descriptors and exact synthetic access flags determine the mapping.
The [mapping](../../../../decompiled/roundtrip-candidates/render-input-v4/synthetic-method-names.tsv)
pins every emitted class, and [independent metadata provenance](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/method-name-provenance.json)
is kept separate from the candidate-only transformer. The transformer receives
candidate bytes and the explicit mapping, not original implementation bytes.
Its [audit](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/method-restoration-audit.json)
retains all four classes and confirms candidate inverse-serialization identity.
No original code, frames or flags are transplanted.

## Strict results and complete residuals

| Trial-03 stage | Selected | MATCH | MISMATCH | UNRESOLVED | Missing |
| --- | ---: | ---: | ---: | ---: | ---: |
| Raw adapted compiler output | 4 | 2 | 2 | 0 | 0 |
| Inverse type restoration | 4 | 2 | 2 | 0 | 0 |
| Synthetic-name restoration | 4 | 2 | 2 | 0 | 0 |

The raw row is adapted compiler output, not ordinary compilation. Results use
the unchanged `RecoveredClassVerifier` policy `resolved-class-structure-v1`.
`MISMATCH` and `UNRESOLVED` never count as matches. Each original comparison
also records 17,428 original-only entries outside the selected output scope.

| Owner after name restoration | Original facts | Candidate facts | Equal facts | All differing fact keys |
| --- | ---: | ---: | ---: | --- |
| Base component | 606 | 606 | 600 | 6 StackMapTable |
| Editing contract | 5 | 5 | 5 | 0 |
| Composite router | 703 | 704 | 575 | 116 instruction + 14 StackMapTable |
| Functional callback | 6 | 6 | 6 | 0 |

The base component's remaining differences are confined to six StackMapTable
facts; that still fails strict comparison. Composite differences include local
slot allocation, for example `astore 5` versus candidate `astore 6` in its
child-occlusion helper. The 116 count is differing instruction facts, not a
count of proven behavioral defects. Source and slot recovery remain incomplete.
Fact-key union differences need not equal either side's fact count minus the
equal count when a key exists on only one side.

The [named strict report](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/experiment-03-named-strict.json)
retains the oracle's first-40 diagnostic view. The
[all-facts export](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/experiment-03-named-all-differences.json)
preserves every residual fact, including full values. Raw and inverse-type
stages have their own strict reports and complete exports. Full strict reports,
including original-only entries, are copied into evidence at finalization;
their source build paths and hashes remain in the compact reports.

## Rejected candidate-only frame pass

Exactly one `PruneDeadFrameLocals` invocation followed the named stage, using
the unchanged tool and its fixed `compact` encoding policy. It exited **2**:

```text
required candidate CONSTANT_Class metadata absent for full/append frame:
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

The tool reports `REJECTED` and publishes no `pruned-classes` directory.
Its private staging and per-class intermediate diagnostics are retained as
failure evidence. In particular, per-class output hashes or pruning counts in
that partial report are not a completed transformed batch, strict success, or
a basis for adding matches. No pruned-output strict check or frame-only gate
was executed. The named stage above is the last complete measured candidate.
There is no retry, safety-policy change, original-frame graft, or claimed frame
success. See the [rejection report](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/frame-prune-rejection-report.json)
and [process stderr](../../../../decompiled/roundtrip-candidates/render-input-v4/evidence/experiment-03-prune-dead-frame-locals-stderr.log).

## Commands, provenance and final seal

All paths below are relative to the repository root. The durable entrypoints
are an execution history, **not a request to replay completed measurements**:

```powershell
& 'decompiled/roundtrip-candidates/render-input-v4/prepare.ps1'
& 'decompiled/roundtrip-candidates/render-input-v4/plain.ps1'
& 'decompiled/roundtrip-candidates/render-input-v4/adapted.ps1'
& 'decompiled/roundtrip-candidates/render-input-v4/third.ps1'
& 'decompiled/roundtrip-candidates/render-input-v4/postbuild-third.ps1'
& 'decompiled/roundtrip-candidates/render-input-v4/finalize.ps1'
```

The rejected postbuild entrypoint intentionally cannot complete successfully.
Preparation refuses replay; completed `Stage` receipts preserve their command
and input identity and skip completed measurements. Failed stages fail closed;
interrupted commands without results require inspection. Exact executable
paths/hashes, arguments, input hashes, exit codes, timings, stdout and stderr
are stored in `evidence/*-command.json`, `*-result.json` and matching logs.
`identification-commands.json` retains the original identification commands.
The ordinary manifest is scope-local `plain-manifest.json`; no shared manifest
or coordinator ledger was modified.

Target compiler: `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`.
Compiler options: `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`,
with explicit empty sourcepath and four source filenames. The ordinary harness
adds its own recorded compiler arguments; authoritative argument lists are in
the saved command/compiler receipts. Coordinator executable:
`C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe`.
Dependencies are existing local Lombok 1.18.30, Guava 33.3.1-jre, FastUtil
8.5.15 and ASM 9.8 JARs. Their exact paths and hashes are pinned in receipts;
the cached ASM analysis JAR is read directly, without invoking Gradle.

The immutable original is `lunar-original.jar`, SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

Finalization validates the 22 saved process receipts and their current inputs,
the 11 initially protected files, all 12 class copies across raw/restored/named
stages, and complete strict-report hashes. It writes protected before/after
hashes, source provenance/patches, rejection evidence, generated/build inventories,
complete residual groups and a final summary. Finalization launches no compiler,
transformer or oracle. The oracle, original JAR, raw source tree and shared
tools remain unchanged. No Git, network, Gradle, client execution or subagents
were used for this workstream.

The last write is
`decompiled/roundtrip-candidates/render-input-v4/final-artifact-inventory.json`.
It hashes all authored scope files, this report, and every file in the owned
build directory; it excludes itself. Its own SHA-256 is reported externally
after creation, avoiding a self-referential hash. No writes follow that seal.

The measured result is partial recovery evidence. It does not prove original
source text, raw-byte identity, JVM verification, runtime callback delivery,
HUD-editor/FPS integration, visual parity, or whole-client equivalence. Further
source or tooling trials require a separately authorized scope and budget.
