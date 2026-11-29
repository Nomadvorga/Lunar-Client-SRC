# Independent StackMapTable recomputation

The new `fabric-mod/tools/deobfuscation/RecomputeStackMaps.java` independently
recomputes candidate frames with **JDK 21.0.11 internal ASM9**. Its synthetic
tests and strict preservation gates pass. **F3 fidelity did not improve:**
both the untouched plain compilation and independently recomputed output have
**0 MATCH, 5 MISMATCH, 0 unresolved**, with **11 StackMapTable facts** different
from the original JAR. No source identity, runtime equivalence, full JVM
verification or whole-JAR parity is claimed.

## Isolation and computation

This is an explicitly separate postbuild stage. Existing f3-v2 sources,
manifest, raw compiled classes, earlier evidence and existing tools were not
edited. Only the new tool, these notes, and
`decompiled/roundtrip-candidates/f3-v2/evidence/frame-recomputation/` are durable
changes. Generated artifacts remain beneath
`fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2/frame-recomputation/`.
The repository's existing `**/build/` ignore rule covers full reports/classes;
no ignore rules or Git state were changed by this work.

The transformation uses `ClassWriter.COMPUTE_FRAMES` (2), reads the candidate
with `ClassReader.SKIP_FRAMES` (4), and wraps every method visitor so ASM cannot
take its raw-method-copy shortcut. Only the **candidate** constant pool is
supplied to the writer. No original code, member bodies or frame bytes are
copied into output. Expected original frames never select a transformation or
an output. There was one F3 recomputation, not a search over expected outputs.

Hierarchy resolution uses class access/name/super/interface metadata from:
input class headers, the original JAR, optional explicitly supplied real
dependency JARs, then platform `.class` resource bytes. Original/dependency
headers are visited with **`SKIP_CODE | SKIP_DEBUG | SKIP_FRAMES` (7)** and only
header metadata is retained. Full-JAR SHA-256 hashing is solely an integrity
check. No `Class.forName`, target class definition, target initialization or
target execution is used.

The resolver validates superclass/interface relationships and detects missing,
malformed, cyclic, mismatched and over-depth metadata. It handles interface
assignability, reference-array covariance, primitive/multidimensional arrays,
and array `Cloneable`/`Serializable` relationships. Object joins require
resolved metadata; missing types never cause a speculative Object fallback.
JAR lookup is by exact entry with no multi-release overlay or manifest
classpath expansion. Unknown candidate attributes fail closed.

Inputs and dependency JARs are hashed before and after transformation. Output
and report paths must be new and disjoint from inputs and one another. Input
symlinks and unsafe class/JAR paths are rejected. Size, class-count, hierarchy
and array-depth limits bound processing. Files are staged privately; a failed
transformation does not commit the requested output directory. Rejected
private staging is retained in ignored build output as diagnostic evidence.

## Required preservation gates

An internal guard compares deterministic ASM reserialization of the raw and
recomputed classes with frames omitted. It rejects non-frame changes,
including ASM unreachable-code or maxima rewrites. Tool exit 0 is explicitly
**`RECOMPUTED_PENDING_EXTERNAL_STRICT_GATE`**, not an original match claim.

The separate acceptance gate uses the **unchanged**
`RecoveredClassVerifier.java`: a JAR containing every raw compiled class is
the oracle's `--original`, and the independently recomputed directory is its
`--recompiled`. Acceptance requires exact selected class sets, no unresolved
or missing/new classes, and only `method/.../Code/StackMapTable` differences.
Any instruction, handler, member or other canonical fact difference rejects
the result. Reaching the verifier's display cap or obtaining truncated values
also rejects the gate. The verifier's existing normalization/ignore policy is
unchanged; this does not claim literal whole-classfile byte equality.

Only after this preservation gate passes is the recomputed output compared
against `lunar-original.jar` using the same unchanged verifier and policy.
The gate's allowed frame differences are **not** an exception to the final
original comparison: every final StackMapTable difference remains a mismatch.

## Completed tests

The tool compiled with actual JDK 21.0.11 and the required export at both
compile and run. All **38 synthetic self-tests** passed, including metadata
assignability, array cases, malformed/missing/cyclic metadata and invalid
paths/options. One compiler warning identifies an intentionally unused
auto-closeable variable in the unsafe-JAR negative test; diagnostics are saved.

The independent valid-by-construction ASM code fixture contains two explicit
frame variants: a full frame with the same effective locals as a same frame,
and a full frame with dead parameters omitted. Independent recomputation
changes both. The unchanged verifier confirms **exactly two frame-only facts**
and no other differences. A reference merge also exercises the header resolver.
Changing hierarchy-JAR method code and frames while keeping its class headers
fixed produces **identical recomputed candidate bytes**. Fixture classes are
not loaded or executed; no full JVM verification is claimed.

Four additional end-to-end CLI rejection checks passed: unreachable-code
rewriting, unresolved hierarchy metadata, an existing output path, and output
inside the raw input. The first two emit a `REJECTED` report and commit no
requested classes directory. The path cases reject before writing a report
or changing the existing raw directory.

## F3 results, separated by stage

Raw input is the preserved prior
`roundtrip-agent-f3-v2/run-03-final/classes/`, compiled with actual JDK 17.0.19.
The new stage uses actual JDK 21.0.11. No candidate was recompiled or edited
during this follow-up, and no new dependency JAR was added.

| Comparison | Selected | MATCH | MISMATCH | Unresolved | Differing facts |
| --- | ---: | ---: | ---: | ---: | ---: |
| Plain javac output vs original JAR | 5 | 0 | 5 | 0 | 11, all frames |
| Raw compiled JAR vs recomputed classes: preservation gate | 5 | 1 | 4 | 0 | 7, all frames |
| Independently recomputed classes vs original JAR | 5 | 0 | 5 | 0 | 11, all frames |

The preservation gate's one MATCH is RAM **against its raw candidate**, not
against the original. Both original comparisons have zero missing originals.
The recomputed original comparison retains `original_only_count = 17427` from
the **17,432**-class original JAR. All five emitted helpers are retained.

| Helper | Raw-to-recomputed frame facts | Recomputed-to-original frame facts |
| --- | ---: | ---: |
| GPU | 1 | 1 |
| Bandwidth | 3 | 4 |
| FPS | 2 | 2 |
| RAM | 0 | 3 |
| Ping | 1 | 1 |

ASM restores longer explicit-local lifetimes at the six source-scope frame
locations and retains the loop local at its exit. It does not produce the
original TOP/dead-receiver pruning. F3 requires **zero common-superclass
queries**, so this negative result is not driven by a guessed hierarchy join.
Seven headers were validated: five input helpers, their common superclass
from the original JAR, and platform Object. Only that superclass header was
read from the original JAR.

The conditional first-cycle HUD-editor/events experiments were **not run**:
F3 obtained no original strict matches or reduction in differing facts. No
additional frame algorithm or expected-frame-guided permutation was attempted.

## Evidence and replay

Durable evidence contains exact commands, flags, exits and logs; JDK java,
javac and `lib/modules` hashes; a copy of the compiled/tested tool source;
self-test and negative-CLI reports; per-class raw/recomputed/original hashes;
all selected statuses and differences; input hashes before/after; and full
report hashes. Compact selected reports omit the giant `original_only` list
while retaining its count. All returned differences fit below the unchanged
oracle's fact/value display limits.

`evidence.json` summarizes the outcome. `run-01.f3.summary.json` separates the
two original-comparison stages. `all-original-comparison-differences.json`
retains all **11** original/plain/recomputed values, and the raw preservation
report retains all **7** raw/recomputed differences. `protected-before.json`
and `checks.json` record **90 protected inputs, zero changed**. Final evidence
checks also require the live new tool to equal its compiled/tested snapshot.
The original JAR remains SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Replay uses new build/run IDs, preserving every completed artifact:

```powershell
$runner = 'decompiled/roundtrip-candidates/f3-v2/evidence/frame-recomputation/run.ps1'
& $runner -Stage Build -BuildId tool-build-02
& $runner -Stage SelfTest -BuildId tool-build-02 -RunId run-02
& $runner -Stage FixtureGate -BuildId tool-build-02 -RunId run-02
& $runner -Stage NegativeCli -BuildId tool-build-02 -RunId run-02
& $runner -Stage F3 -BuildId tool-build-02 -RunId run-02
```

The CLI also supports `--self-test` alone (a new UUID-named fixture directory
under the assigned build root), or explicit new `--output` and `--report`
paths. Normal mode accepts `--input`, hierarchy-only `--original`, optional
`--classpath` real JARs separated by the platform path separator, and the two
new destination paths. Run from the repository root. The exact completed
compile and run invocations are in the evidence command records; no network,
downloads, Gradle, target execution, Git operations, coordinator/oracle edits
or nested agents were used.
