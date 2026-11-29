# Bounded offline dependency frontier v4

One selected measurement was performed for **13 exact entry owners** on the
FPS/config/lifecycle/event chain. It expanded **40 original classfiles** with
`--max-depth 1 --max-classes 64`; the hard supported expansion maximum is 200.
All 13 roots were expanded. No class-budget exhaustion or parse failure was
reported. The original JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The durable selected report is
`decompiled/roundtrip-candidates/dependency-frontier-v4/evidence/measured-01/selected-report.md`.
Exact roots, prior batch provenance, supplied dependency pins and evidence
pins are in that task's `selection.json`. The roots comprise seven lifecycle
owners, four event owners, one FPS owner and one config owner, all taken from
existing exact batch source manifests. No prefix or whole-client selection
is accepted.

## What the measurement establishes

The expanded set contains 11 `matchedplain`, 2 `adapted`, 5 `candidateonly` and
22 `unresolved` classes. At the roots the split is 11 `matchedplain` and 2
`adapted`: FPS/config retain their adapted-pipeline status. Historical plain
mismatches are still visible beside adapted matches; no plain ledger was
updated or replaced.

The full reference inventory contains 334 names: 40 expanded original
classes and 294 terminal names. The latter are 200 original classes at the
depth boundary, 77 actual platform classes, 12 classes present in the three
explicitly supplied dependency JARs, and **5 MISSING** classes. Thus 334 is
not an expanded, recovered, verified or runtime class count. The expansion
budget and terminal reference inventory are deliberately reported separately.

Distinct source/target/kind edges: inheritance 40, interfaces 27, annotation
63, descriptor 253, methodcode 520, metadata 87, bootstrap 145. There were no
class-shaped reflection strings in this selected real scope; synthetic tests
cover both existing and false class-shaped strings.

The five MISSING owners, relative to the exact original/platform/supplied
inputs, are:

| Priority | Exact owner | Evidence kind |
| --- | --- | --- |
| 1 | `com/mojang/authlib/minecraft/MinecraftSessionService` | descriptor |
| 2 | `com/mojang/authlib/properties/PropertyMap` | descriptor |
| 3 | `com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | annotation |
| 4 | `io/sentry/Attachment` | methodcode |
| 5 | `io/sentry/Hint` | methodcode |

Each missing row has a shortest typed root-to-owner witness, exact referring
archive origin and instruction/attribute samples in the durable report.
The first three arise through the FPS bridge owner; the Sentry references
arise through config's adjacent error-reporting owner. These are static input
resolution barriers, not demonstrated runtime failures. The annotation-only
gap is explicitly distinguished from method-code references. No dependency
JAR, stub or class was invented to make a barrier disappear.

`barriers.json` also retains 226 separate source-recovery evidence gaps in
original classes. Their bytes exist in the original archive; a lack of
recovered-source parity must not be confused with missing dependency bytes.
The short selected report highlights concrete adjacent owners and their
source paths instead of proposing generic whole-client recovery.

## Classfile and resolution method

`RecoveryDependencyFrontier.java` compiles beside the existing, unchanged
`BytecodeIndex.java` and uses its `Parser`, validated typed operand rows,
`Reader`, `Pool`, descriptor validation and hashing read-only. It does not
call BytecodeIndex's indexing or self-test entry points. The new code adds
bounded attribute framing and annotation decoding because BytecodeIndex
intentionally leaves these attributes opaque. It does not duplicate the
instruction or constant-pool parser. The reused parser supports classfile
major versions 45–65; the tool itself was compiled/run with the installed JDK
25, while test target fixtures were compiled with `--release 17`.

| Edge kind | Meaning |
| --- | --- |
| `inheritance` | Exact superclass |
| `interfaces` | Implemented/extended interfaces, separate from superclass |
| `descriptor` | Field/method/record descriptors and declared exception types; array element owners retained |
| `annotation` | Class/member/parameter/type-use/default annotation types, nested annotations, enum descriptors and class-literal values |
| `methodcode` | Actual typed instruction operands, member-owner/operand descriptors and exception catch types; not every constant-pool class |
| `bootstrap` | Static bootstrap handles, class/method-type arguments, handle-owner/descriptors and dynamic-constant descriptors; all table rows, including unused ones |
| `metadata` | InnerClasses, EnclosingMethod, NestHost/NestMembers and PermittedSubclasses; `$` remains exact |
| `reflectionstring` | Only plausible class-shaped CONSTANT_String values; not proof of use or reflection, never traversed or treated as missing barriers |

Edges are aggregated by exact source/target/kind, with occurrence counts and
three deterministic representative structural sites. Counts are structural
facts, not invocation counts. No virtual dispatch, reachability, reflection
call tracing, bootstrap execution or class initialization is inferred.
Generic Signature, StackMapTable and local-variable/debug-only types remain
opaque; unknown attribute names are listed. Those omissions, resources,
native code and computed reflection targets prevent any closure claim.

Resolution checks an exact base `<owner>.class` archive entry. It never
flattens `$`, guesses binary names, searches by suffix, overlays a
multi-release version, or assumes classpath order. Original/dependency/JDK
collisions and duplicate archive entries are `AMBIGUOUS`, including
byte-identical duplicates. Ambiguous classes do not expand. Archive names
are inventoried, but only admitted original workset classfiles are parsed.
The hard classfile size bound is 8 MiB and the graph has a 100,000-edge/name
safety bound in addition to the explicit expansion/depth budgets.

`PLATFORM` means an actual name in the current JDK's `jrt:/modules` image;
the JDK module image is SHA-pinned. It is not an assertion about another
target JVM. `SUPPLIED` means an exact entry in an explicit existing JAR:
Guava 33.3.1-jre, fastutil 8.5.15 or Lombok 1.18.30 for this measurement.
These are leaves, not recovered-source matches, and no synthetic API or
candidate class directory is substituted for a dependency.

Breadth-first traversal is sorted and cycle-safe. It expands each unique
original owner once; `max_depth` and `max_classes` stops remain explicit.
Direct references beyond the expansion boundary are retained as terminal
frontier evidence rather than silently declared resolved/closed. A missing
typed reference and a plausible string with the same spelling remain
separate edges; only the typed witness can create a missing barrier.

## Evidence joins and source origins

The immutable third-cycle cumulative ledger is pinned with its
`ordinary-source-compilation` pipeline tag. Observations retain status,
batch, candidate hash, original hash, complete-batch flag and report hashes.
A per-class historical plain MATCH is named `matchedplain` only after its
original class SHA is checked against the supplied original bytes. A class
match inside an incomplete batch does not certify that batch.

The frame-liveness final index, handoff summary, F3 resumed summary and F3
strict report are pinned separately. The final index must reference the
handoff/resume paths, the resumed F3 strict hash must match, and carried
forward F3 output hashes must agree. These observations are named `adapted`,
never promoted to plain. No liveness transformation, strict oracle,
candidate compilation or name-restoration experiment was repeated.

`candidateonly` means an exact candidate .java filename exists without an
accepted matching observation; `unresolved` means the selected evidence
records a nonmatch or provides no accepted proof. A source filename, raw
decompiler file or outer source file for an inner class proves no match.
All observations remain available even when a verified match has higher
display precedence. Source paths are tagged with their association and SHA.

The post-measurement `source-origin-paths.json` enriches only the already
measured owner list with exact lookups in `decompiled/render-complete/raw`
and `decompiled/cfr-lenient`. It adds no classfile parsing, edge, test or
recovery-status upgrade. Its source paths/hashes accompany exact archive
origins for prioritizing follow-up work. It is separately derived evidence,
not part of the measured input manifest.

## Reproduction, checks and sealing

From the workspace root, using a fresh run label:

```powershell
node decompiled/roundtrip-candidates/dependency-frontier-v4/run.mjs --run reproduction-01
```

The complete standalone Java CLI is recorded in
`evidence/measured-01/selected.start.json`. It requires `--roots`,
`--max-depth`, `--max-classes`, `--edge-kinds`, original SHA, immutable
evidence pins and a new task-owned output. The build location is exclusively
`fabric-mod/build/deobfuscation/roundtrip-agent-dependency-frontier-v4/`.
Inputs are hashed before and after analysis; JSON uses sorted keys, sorted
worklists, stable samples, LF and no timestamps. `manifest.sha256` binds all
actual measured inputs and options; reports refer to that digest.

The **27 passed synthetic checks** cover an A/B cycle, exact missing and
supplied classes, actual JDK presence, inner metadata and `$` identity,
multidimensional descriptors, distinct inheritance/interfaces, annotations,
code references, lambda bootstrap handles, false reflection strings,
nonexecution of a hostile static initializer, depth/class limits, edge-kind
filtering, deterministic graph/priority output, separate plain/adapted
observations, stale evidence hashes, identical duplicate dependencies,
invalid/missing bounds, dotted roots, existing outputs and duplicate JSON
keys. **50 passed readback checks** verify the one real report's bounds,
roots, input preservation, manifest digest and evidence/status separation.

Append-only command start/exit receipts include exact arguments, source
hashes, output hashes, stdout and stderr. Completed commands are not
reexecuted after restart; an incomplete start fails closed for inspection.
`finalize.mjs` performs receipt-based durable publication only. No original,
prior evidence, shared tool, Git, network, Gradle or subagent operation is
part of this task. No target class is loaded or executed.

The final `FINAL-SHA256.json` in the task directory inventories every new
task tool/document/evidence/build file except itself. Its separately
reported path and SHA are the seal. No writing follows it. Coordinator
verification, commit and push are outside this worker's scope.
