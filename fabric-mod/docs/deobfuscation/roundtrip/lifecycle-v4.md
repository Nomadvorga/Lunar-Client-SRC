# Lifecycle v4: source/control-flow and synthetic barriers closed; annotations unresolved

November 29, 2026. This continues the controller/subscription implementation from
[lifecycle-v3](lifecycle-v3.md) and the [third checkpoint](THIRD-CYCLE.md).
**New ordinary matches: 0. New adapted strict matches: 0.** The unchanged oracle
still returns two `UNRESOLVED` entries. All three permitted new source experiments
are complete; no prior source compilation, strict-oracle call or safety test was
repeated.

The material advance is a candidate-derived implementation whose final complete
ASM diagnostic differs only in **five annotation facts**. Instruction and frame
facts, synthetic member identities, flags, signatures and other diagnostic facts
now agree. This is diagnostic agreement, not a strict structural match, source
identity, JVM verification or runtime-equivalence proof.

## Selected implementation and compiler boundary

Let `P` abbreviate
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC` and `N` abbreviate
`P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`.

- Subscription: `N/OHICCRROROHOORIOHHOIHIHHIRCOHC.class`.
- Controller contract/factory: `P/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class`.

The implementation retains enable/disable transitions, event registration and
removal, lifecycle and one-time callbacks, recursive child propagation, child
attachment/detachment, command registration and all three command callbacks.
Both emitted classes are compared at every measured adapted stage. There are no
additional emitted nested classfiles; the three synthetic lambda methods remain
inside the subscription owner and are included. No previous lifecycle helper
match is selected or counted again. The native base implementation is not newly
compiled.

All target-source compilations invoke the actual executable
`C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`, with
`--release 17`, `-proc:none`, `-implicit:none`, `-g:none`, an empty sourcepath and
two explicit sources. Helpers and the unchanged oracle run on the local
`jdk-21.0.11.10-hotspot/bin/java.exe`. ASM 9.8 core/tree/commons/analysis are helper
dependencies only. Guava 33.3.1-jre, fastutil 8.5.15 and Lombok 1.18.30 are the
same hash-pinned real dependencies used by v3.

## Exactly three new source experiments

| Trial | Source/dependency path | Compiler result | Entire emitted set |
| --- | --- | --- | --- |
| 01 | Ordinary names, original dependencies, two new child-control-flow repairs | 7 errors | 0 classfiles |
| 02 | Same repairs, separate exact-type compiler namespace | Success | 2 classes; raw/restored/named/pruned each 0 MATCH, 2 UNRESOLVED |
| 03 | Separate final source variant with three callback guard repairs, same compiler namespace | Success | 2 classes; raw/restored/named/pruned each 0 MATCH, 2 UNRESOLVED |

The ordinary manifest at
`fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v4.json` selects only
the unadapted `lifecycle-v4/sources/` files measured by trial 01. It uses the real
original JAR and no namespace view, hidden-class filter or postbuild transform.
Its seven diagnostics include type/package collisions and resulting incorrect
type binding; none is hidden. This direct-javac ordinary experiment has a
different lookup configuration from v3's filtered ordinary measurement, so its
error count is not represented as a regression in source repair.

The final variant lives separately in `lifecycle-v4/final-sources/`.
`lifecycle-v4/adapted-selection.json` describes only the adapted experiment.
Adapted compilation and postbuild results are never inserted into the ordinary
manifest or matching ledger.

## Actual source changes

Two trial-01/02 changes address instruction differences identified in the saved
v3 diagnostics:

1. Express recursive child propagation as an `if/else`, with a positive non-null
   child-context guard. This removes CFR's extra `continue` jumps and reproduces
   the original shared loop backedge.
2. In child attachment, declare and assign the controller inside the active-state
   branch, then test it separately. This removes the assignment-expression `dup`
   and restores the original `astore` followed by `aload`.

Trial 03 changes only the three command callback bodies: separate the enabled
guard from the command-match guard in the first two callbacks, then use positive
match blocks for the callback actions in all three. This preserves actions and
returns while reproducing the original branch layout and loop backedges.

The controller source is unchanged from v3. All source edits, including unchanged
controller provenance, are in `evidence/source-provenance.json`,
`evidence/callback-source-provenance.json` and the complete selected patch at
`evidence/selected-source.patch`. Every trial has its exact immutable source
snapshots and compiler arguments/logs.

## Audited namespace, synthetic names and frame locals

The unchanged local `CompilationNamespaceView.java` builds a **new** class-only
compiler view from the original JAR. It aliases three exact type identities:
the required native contract `N`, and the two event types whose names also form
required package prefixes. Their real APIs remain present under temporary
identities. Only the exact native-contract import is rebound in each source;
longer implementation/event package prefixes are preserved.

All 17,432 original class entries pass the tool's canonical forward/inverse
identity audit. All physical JAR entries are audited; resources are deliberately
omitted from this compiler-only view. There are zero visibility/flag changes,
literal string substitutions, method renamings or frame computations in this
stage. Canonical ASM reserialization is not raw byte identity. The view is a
compiler artifact, never a runtime replacement. Every emitted candidate class
passes inverse/forward canonical identity on restoration.

The unchanged `RestoreSyntheticMethodNames.java` then restores exactly three
private synthetic instance callbacks, including typed bootstrap handles, from
their `lambda$...` names to the original names. The mapping pins **every** emitted
class and exact descriptor/access mask (`0x1002`); descriptor correspondence and
original access evidence are recorded in `evidence/synthetic-name-provenance.json`.
The transformer reads candidate classes and its explicit mapping only, checks
destination collisions and candidate inverse serialization, and retains both
emitted classes. It never receives original bodies or frames.

The unchanged `PruneDeadFrameLocals.java` uses only new named candidates and a
hash-pinned input snapshot. The final trial uses one predetermined compact
encoding pass: **36 changed frames, 86 pruned local slots**. Trial 02 separately
changed 34 frames and pruned 88 slots. Both receipts establish idempotence,
candidate-only liveness and byte preservation outside StackMapTable data and its
lengths. No original instruction/frame copying, constant-pool grafting,
`COMPUTE_FRAMES` or `COMPUTE_MAXS` is used. Existing tool safety tests were not
repeated or claimed as new results.

## Complete diagnostic progress, separate from strict outcomes

Counts below are differing ASM-tree facts, not class matches. The diagnostic
retains instructions, compressed frame forms, annotations, signatures and flags;
it ignores only the documented debug information. No method-name alignment is
performed by the diagnostic itself: the named/pruned inputs are separately
audited, actual transformed classfiles.

| Candidate stage | Subscription differences | Controller differences |
| --- | ---: | ---: |
| Saved v3 final inverse-restored result, not rerun | 153 | 2 |
| New trial 02 inverse-restored | 151 | 2 |
| New trial 02 synthetic names restored | 18 | 2 |
| New trial 02 frames pruned | 9 | 2 |
| New trial 03 inverse-restored | 151 | 2 |
| New trial 03 synthetic names restored | 15 | 2 |
| New trial 03 frames pruned, final selection | **3** | **2** |

The un-restored compiler-view outputs are also compared in full and remain
UNRESOLVED; their namespace diagnostic differences are retained without omission.
Every new strict stage uses unchanged policy `resolved-class-structure-v1` and
reports selected=2, matched=0, mismatched=0, unresolved=2, original_missing=0.
`UNRESOLVED` is a failed fidelity proof. The final original/candidate hashes are
in the selected strict report and summary; no entire-JAR coverage is claimed.

## Explicit remaining annotation barriers

The final complete diagnostic leaves:

- Subscription: three method `invisibleTypeAnnotations` facts, containing seven
  missing `Nullable` type-annotation nodes.
- Controller: one method `invisibleTypeAnnotations` fact, containing two missing
  `Nullable` type-annotation nodes, and one method `invisibleAnnotations` fact
  whose missing element is binary `TestOnly`. `VisibleForTesting` is retained.

Both original selected classes already contain `RuntimeInvisibleTypeAnnotations`,
which the unchanged strict parser rejects before producing a structural verdict.
The saved v3 annotation dependency evidence establishes that bundled `Nullable`
excludes `TYPE_USE` and bundled `TestOnly` has SOURCE retention. The final sources
retain their existing annotations; no annotation dependency was replaced and no
original annotations were stripped to change the oracle answer.

The saved v3 `annotation-blockers.json` and complete diagnostics identify **three
subscription method sections and one controller method section**. These are the
counts used here; v3's prose statement of four/two sections is not repeated.
That historical report and its disassemblies were read, hash-checked and cited,
not re-executed.

## Durable evidence, recovery and final seal

All paths below are relative to `decompiled/roundtrip-candidates/lifecycle-v4/`:

- `evidence/summary.json`, `diagnostic-progress.json`: ordinary/adapted separation,
  all eight new strict stages, complete selected residual facts and class hashes.
- `evidence/trials/`: three exact source compilations; all compiler/tool/oracle
  command receipts; complete diagnostics and compact selected strict reports;
  synthetic maps/audits, namespace restoration and frame-preservation receipts.
- `evidence/namespace-selected-audit.json`, `setup/namespace-summary.json`:
  namespace provenance, canonical audits and hash-linked build audit.
- `evidence/annotation-blockers.json`, `synthetic-name-provenance.json`: actual
  annotation failure details and independently established member mapping facts.
- `evidence/protected-before.json`: 247 prior candidate, measured-output,
  dependency, executable, shared-tool and original-JAR hashes. All hashes and
  membership of the prior lifecycle trees are checked again before sealing.
- `evidence/commands-index.json`, `build-artifact-inventory.json`: completed
  commands and every build artifact, including unchanged full verifier reports.
- `evidence/SHA256-INVENTORY.json`: final SHA-256 inventory of every authored
  source, script, document, manifest and evidence file, excluding itself.

Build outputs are confined to
`fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v4/`. The original JAR is
SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the unchanged verifier source is
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

Server restarts interrupted input hashing before measurements began. Two exact
orphaned setup processes were stopped before continuing; their receipt is kept.
A later report-filename collision stopped trial 02 after its completed raw strict
call. The completed compiler/oracle receipts and existing outputs were read and
validated, and only unfinished stages ran. No source compilation or strict call
was repeated. Both incidents remain in the evidence.
Evidence-only collection also repaired an audit-field lookup before writing
collected reports; it executed no compiler, transform, verifier or safety test.

`run.py` is the bounded historical experiment driver; completed trials must not
be replayed in place. `finalize.py collect` assembles and validates saved evidence
without running compilers, transforms, oracle calls or tests. `finalize.py seal`
checks protected inputs and writes the final inventory as the **last file write**.
The inventory digest is returned to the coordinator; no files are changed after
sealing. No Git, network, Gradle, nested agents or client loading/execution was
used. Commit and push remain the coordinator's responsibility.
