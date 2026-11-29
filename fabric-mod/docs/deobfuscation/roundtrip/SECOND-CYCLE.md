# Second original recovery checkpoint

November 29, 2026. This checkpoint records the second ten-agent cycle and its
integrated, unchanged-verifier run `20261129-170643-7fe15a36`. It extends the
[first checkpoint](README.md); it does not establish whole-client equivalence.

## Verified class results

The [hash-checked ledger](evidence/2026-11-29-second-cycle/ledger.json) records
**68 distinct classes with a strict MATCH**, compared with 17 in the previous
checkpoint: **51 additional class entries**, no lost previous matches, and no
previously matched entries omitted from selection. The new entries comprise 41
Apollo classes, two event contracts, six lifecycle contracts and two HUD helpers.

Six completely passing batches contain 65 distinct matching classes. Three more
class matches occur inside failing batches. Across the 17 old and new manifests,
14 batches compile and select 90 class observations: 71 MATCH and 19 MISMATCH.
Duplicate selections account for the difference between observations and unique
classes. Three batches remain compile-blocked. The integrated command correctly
exits 1 because the complete selection does not pass.

| New batch | Emitted classes | MATCH | MISMATCH | Outcome |
| --- | ---: | ---: | ---: | --- |
| `apollo-public-v2` | 41 | 41 | 0 | `STRUCTURAL_MATCH` |
| `events-v2` | 3 | 3 | 0 | `STRUCTURAL_MATCH` |
| `events-v2-dynamic-marker` | 1 | 1 | 0 | `STRUCTURAL_MATCH` |
| `lifecycle-v2` | 6 | 6 | 0 | `STRUCTURAL_MATCH` |
| `hud-editor-v2` | 5 | 3 | 2 | `VERIFICATION_FAILED` |
| `config-v2` | 1 | 0 | 1 | `VERIFICATION_FAILED` |
| `coordinates-v2` | 3 | 0 | 3 | `VERIFICATION_FAILED` |
| `f3-v2` | 5 | 0 | 5 | `VERIFICATION_FAILED` |
| `fps-v2` | 0 | — | — | `COMPILE_FAILED` |

The source compiler is the actual installed JDK 8 or JDK 17, selected by each
manifest. All emitted classes, including nested classes, are compared against
the original JAR by the unchanged `resolved-class-structure-v1` verifier.
The original JAR SHA-256 remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
These counts cover the ordinary compilation pipeline with explicit compiler
lookup exclusions; they exclude experiments that rewrite dependency views,
restore temporary type aliases or recompute generated stack frames.

## Material improvements and remaining barriers

- Apollo: 35 selected source files emit 41 matching classes. Five other tested
  sources remain excluded with explicit mismatch or unsupported-attribute evidence.
- Events: the annotation and dynamic marker add two exact class results. The
  event bus still has stack-map differences; listener/dispatcher reconstruction
  remains blocked by original record and synthetic-method representation.
- Lifecycle: six unchanged source declarations now compile and match. The
  controller/subscription implementations remain separately blocked.
- HUD: two additional geometry helpers match. Anchor lookup and size equality
  retain stack-map failures.
- Configuration: the corrected writer reproduces the original instruction flow
  and exception range, eliminating 15 recorded differences. Stack maps, lambda
  helper names and other method differences still prevent a class match.
- Coordinates: three helper candidates compile, but anonymous-class metadata,
  synthetic captured fields and constructor ordering still differ. This is not a
  completed Coordinates module.
- F3: all five selected chart helpers compile with matching instruction sequences;
  11 strict stack-map differences remain in this ordinary compilation result.
- FPS: explicit dependency lookup corrections reduce compilation diagnostics from
  ten to three. No FPS class is emitted by the registered batch.

## Evidence and supporting tools

The [durable snapshot](evidence/2026-11-29-second-cycle/index.json) contains 97
hashed artifacts plus its index: manifests, all compiler reports, 14 compact
strict reports, the summary, frozen coordinator source and toolchain provenance,
both ledgers, and the earlier UI/enum reports. Compact strict reports remove only
the large list of unselected original class names; selected results and failures
are retained. Git attributes preserve exact bytes in hashed candidate,
manifest and snapshot paths.

The [batch guide](../ORIGINAL-ROUNDTRIP.md) documents reproduction, ledger
validation, deduplication and snapshot export. Ledger checks passed all eight
fixtures. The updated runner's mixed three-batch fixture also passed source
snapshot and toolchain validation while correctly retaining its failing batch.

The [frame audit](frame-audit.md) compares expanded effective frames without
executing client code. Its 49 checks pass. In the first-cycle F3, HUD and event
selection it finds 15 methods with differing local states, covering 49 differing
frame pairs, with no operand-stack differences. Thus these actual failures cannot
all be dismissed as alternate compression of identical frames.

The [synthetic API compiler](synthetic-api-compiler.md) exposes only explicitly
hash-pinned synthetic dependency methods to javac through an in-memory view.
Its 56 checks pass on both JDK 8 and JDK 17; the standalone FPS-v2 trial reduces
three diagnostics to two but still emits no FPS class. This experiment is
separate from the integrated plain-compilation counts.

The [independent frame recomputation experiment](frame-recomputation.md) derives
frames from candidate instructions using JDK 21's ASM implementation. It reads
original dependency headers for hierarchy resolution, never original frames or
method code. Its 38 fixture checks and four negative CLI checks pass. The strict
raw-versus-recomputed gate permits only frame differences and confirms that all
five F3 classes retain their instructions and members. Nevertheless the final
original-versus-recomputed comparison still has zero matches and all 11 original
frame differences. This tested approach adds no matching F3 classes.

The [separate FPS alias experiment](../../../../decompiled/roundtrip-candidates/fps-v2/alias-experiment/README.md)
does successfully compile one FPS class. A bijective type alias resolves the
required class/package collision; the compilation view also exposes one proven
synthetic superclass method. The second of two source trials spells out the
one-element settings array already present in the original bytecode. All type
names are then restored into a fresh generated directory. The unchanged oracle
still reports one MISMATCH, with 56 uncapped differing facts involving the
callback's obfuscated name, bootstrap references and frames. No generated helper
is renamed and no original frames or code are copied. Its exhaustive compilation
view audit, both strict reports and all 99 hashed durable experiment artifacts
are retained. This is a compilation advance, adding zero strict class matches.

| Workstream | Detailed record |
| --- | --- |
| Apollo | [apollo-public-v2.md](apollo-public-v2.md) |
| Events | [events-v2.md](events-v2.md) |
| Lifecycle | [lifecycle-v2.md](lifecycle-v2.md) |
| HUD | [hud-editor-v2.md](hud-editor-v2.md) |
| Configuration | [config-v2.md](config-v2.md) |
| Coordinates | [coordinates-v2.md](coordinates-v2.md) |
| F3 | [f3-v2.md](f3-v2.md) |
| FPS | [fps-v2.md](fps-v2.md) |
| Frame analysis | [frame-audit.md](frame-audit.md) |
| Compiler dependency views | [synthetic-api-compiler.md](synthetic-api-compiler.md) |

## Proof limits and next work

A strict MATCH establishes structured class equivalence under the documented
policy. It does not establish original source-text identity, raw class-byte
identity, JVM type verification or whole-client runtime behavior. Historical UI
file and three-enum runtime checks retain their original narrow scope. Neither
those checks nor the new class counts measure overall semantic completion.

Continue with a dependency-complete lifecycle/event/configuration slice, then
rebuild the complete FPS and Coordinates flows. Keep source compilation results
and independently derived post-build experiments separate, and require the same
strict oracle for every generated class. Preserve failures and original inputs.
