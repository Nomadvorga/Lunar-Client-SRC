# Candidate-only StackMap local liveness

`fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java` is an offline,
postbuild experiment. It reads only candidate classes and an independently
captured candidate hash manifest. It has no original-JAR option, hierarchy
oracle, expected-frame input, class loader for candidate classes, or client
invocation. A successful transformation is **not** a fidelity result: the
unchanged `RecoveredClassVerifier` must subsequently compare the complete
selected output with the original, and every remaining mismatch is failure.

The implementation and experiment belong to recovery cycle three, agent 2 of
the parent session's ten agents. This agent starts no nested agents and makes
no Git, Gradle, download, or client-execution calls. It does not restore FPS
synthetic names; that candidate is the responsibility of agent 1.

## Confirmed F3 result, November 29, 2026

The current accepted source is finalized by
`agent2-cycle3-resume-20261129-181449-bfdcf0ed`: 39 synthetic checks passed,
all five output hashes equal the already-proven strict output, and all current
protected hashes remain equal. Its source SHA-256 is
`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`.
The completed strict proof is carried forward with explicit
`CARRIED_FORWARD_BYTE_IDENTICAL_INPUTS` provenance; the strict oracle was not
rerun after the server restarts. Its durable `summary.json` links and hashes
both original executed strict reports and every selected raw/output class.

Accepted run: `agent2-cycle3-20261129-175547-085dba6e`, with durable evidence
under `decompiled/roundtrip-candidates/frame-liveness/evidence/` and matching
new build output under `fabric-mod/build/deobfuscation/frame-liveness/`.

| Check | Result |
| --- | --- |
| Synthetic checks | 37 passed |
| Separate negative CLI processes | 4 passed, each exit 2 for its expected reason |
| Raw candidate to pruned, unchanged strict oracle | All 5 differ only in StackMapTable facts; 0 unresolved/missing/errors |
| Raw candidate to pruned, independent frame audit | 41 local differences, 0 stack differences, 0 missing positions |
| Original to pruned, unchanged strict oracle | **5 matched, 0 mismatched, 0 unresolved/missing/errors; exit 0** |
| Original to pruned, expanded frame audit | All 47 explicit frames equal; 0 local/stack/position differences |
| Changed frames / removed local slots | 41 / 63 |
| Protected inputs | Before/after hashes equal |
| Idempotence and non-StackMap byte guard | Passed for all selected classes |

The source hash for that original executed-gate run is
`eadc246df575d46bc6556bf3c16b374f0e080aaf765851ffcf3a45edf68fb205`.
The strict oracle source hash is
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
The original JAR hash is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
The selected original scope is five classes; 17,427 original-only classes
remain outside this proof.

The first source-independent run,
`agent2-cycle3-20261129-174508-0d6542bf`, already matched all five originals
with 35 synthetic checks and unchanged protected inputs. Two subsequent
malformed-frame checks tightened validation without changing any of the five
output byte arrays or the encoding/pruning policy. The intervening
`agent2-cycle3-20261129-175412-c49cfcac` run also matched all five but was
**rejected** by its broad protection check because another concurrent agent
changed `CompilationNamespaceView.java`. Its evidence is retained. The
accepted run above independently repeats all checks with a clean protection
result. No original frame/code facts were used to tune the output policy.

This is a selected-scope **postbuild structural match**. Plain-javac parity,
source identity, whole-client parity, and runtime equivalence are not proven.
No optional HUD/event batch was attempted.

The server interrupted a later safety-only run,
`agent2-cycle3-20261129-175847-8a6e135e`, before compilation or tests. Its empty
tool/oracle output directories are retained. `resume-proof.ps1` finalizes the
current source without repeating a completed strict-oracle comparison: it
runs the current synthetic suite and transformation, then requires each raw
and pruned class hash to equal the corresponding input/output hashes in the
accepted strict reports above. It also requires the original JAR and strict
oracle source hashes to remain unchanged. A successful result explicitly says
`CARRIED_FORWARD_BYTE_IDENTICAL_INPUTS` and `strict_oracle_reexecuted: false`.
This reuses an existing proof for identical bytes. It rejects any byte
difference instead of assuming the earlier match still applies.

## Analysis and safety contract

ASM 9.8 core and tree come from the existing
`decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies` cache.
ASM analysis comes from the existing global Gradle cache; Gradle itself is
never invoked. The launcher hashes all four selected JARs, including the
unused commons JAR already associated with that dependency set. The tool
records the actual core/tree/analysis JAR locations and SHA-256 values loaded
by the JVM. It also records its source hash, Java version/home, every selected
input and output class hash, and its protected-input checks.

The graph includes every instruction and ASM pseudo node. Normal edges include
fallthrough, both conditional outcomes, GOTO, all table/lookup-switch targets,
and loop backedges. Return and ATHROW terminate normal flow. Every executable
instruction in every protected interval has an edge to that interval's
handler, including instructions that ordinarily cannot throw. Catch order and
types are irrelevant to this conservative overapproximation; the original
handler bytes remain untouched.

For instruction `i`, the analysis solves the least fixed point:

```text
IN[i] = USE[i]
        union (union(IN[normal successors]) minus DEF[i])
        union union(IN[exception successors])
```

Exception edges use **pre-instruction** locals, so a local store does not kill
a handler's demand for the old local. IINC both reads and defines its slot.
All local loads and stores are recognized. Long and double loads/stores use
both slots. A one-slot store kills only its written slot, conservatively
retaining an overlapping old wide value when necessary. At each declared
frame, a demand for either half of an existing long/double retains the whole
pair; this coupling participates in the fixed point rather than being a final
cosmetic adjustment.

Each `UNINITIALIZED_THIS` or NEW-allocation token in existing frame locals is
pinned and seeded as an implicit use at that frame. These uses propagate to
predecessors. Such entries are never pruned, and their allocation labels and
all operand-stack entries are preserved. This conservatively preserves the
constructor flag and uninitialized-object aliases without inventing an
initialization analysis. An initialized constructor receiver can still be
pruned when dead. Constructor and uninitialized-token fixtures exercise this
policy, including an additional control whose receiver has no future ALOAD
and survives only on the operand stack while local 0 must retain its
UNINITIALIZED_THIS token. The pass does not claim complete JVM constructor
verification.

Only an existing non-TOP, initialized local whose entire slot range is dead at
that frame may become TOP. A removed long/double occupies **two TOP slots**
before trailing TOP trimming. Existing TOP entries are not filled in, local
types are never inferred or merged, initial implicit method frames are not
changed, and no explicit frame is added or removed. A live slot absent from
the existing candidate frame causes rejection. ASM BasicVerifier additionally
checks instruction stack/local categories offline. For reachable explicit
frames, the tool checks the declared stack height, stack categories, and
every asserted non-TOP local category against the independent instruction
analysis, before and after pruning. Unreachable blocks have no inferred
entry state and retain the conditional-validity requirement. BasicVerifier
neither loads target types nor proves full reference assignability. Safety is conditional on a
verifier-valid candidate; this is not a replacement for complete JVM
verification.

The analysis rejects JSR/RET, legacy/preview class versions, structurally
malformed inputs, missing required branch/handler frame metadata, foreign
labels, invalid uninitialized allocation anchors, out-of-range locals and
frames, excessive graph/state/work sizes, stale input manifests, unsafe entry
names, symlink inputs, existing destinations, and overlapping input/output
paths. Missing CONSTANT_Class metadata needed by the encoding policy causes
rejection instead of adding or borrowing metadata. No hierarchy lookup is
needed because no verification type is synthesized.

Limits include 16 MiB per class, 256 MiB/4096 selected classes, 200,000 ASM
nodes per method, two million instruction-state values for ASM's category
check, two million expanded candidate frame slots before ASM frame expansion,
two million graph edges, twenty million handler-expansion or liveness work
units, and a conservative 32 MiB escaped diagnostic-character budget. An
amplification fixture exercises the pre-expansion frame bound. A separate
equation check verifies the final fixed point.

## One output encoding policy

The sole supported policy is `uniform-compact-v1`, fixed before any original
comparison. It applies identically to every explicit frame in every selected
class. First trim trailing local TOP entries. Relative to the previous emitted
frame (or implicit initial frame), use this precedence:

1. SAME, or SAME_EXTENDED if its offset requires it;
2. SAME_LOCALS_1_STACK_ITEM, or its extended form;
3. CHOP of one to three entries when the retained locals are an exact prefix;
4. APPEND of one to three entries when the previous locals are an exact prefix;
5. FULL otherwise.

LONG/DOUBLE count as one verification entry for APPEND/CHOP, although they
occupy two local slots. All stack verification entries, object CP references,
NEW offsets, frame PCs, and instruction bytes come from the candidate. There
is no frame-by-frame or class-by-class choice against original output and no
always-full alternative in this implementation.

The output is a raw classfile patch, not an ASM ClassWriter reserialization.
Only StackMapTable payloads, their attribute lengths, and their enclosing Code
attribute lengths can change. The tool removes those payloads from both input
and output and normalizes just those two lengths to prove all other bytes
identical. Consequently instructions, constant pool, member attributes,
handlers, maxima, debug data, unknown attributes, and class/member ordering
remain byte-identical. A second full transformation must produce identical
bytes. Reports retain every changed frame's before/after locals, live slots,
pruned slots, and unchanged stack.

## Standalone CLI

Run from the workspace root with a full JDK and cached ASM core/tree/analysis
on the classpath. No special internal-JDK exports are needed. The runner
provides concrete cached paths and compiles only this tool and the unchanged
strict oracle. It does not recompile candidate client sources.

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/frame-liveness/reproduce.ps1
```

The default candidate is all five classes under:

```text
fabric-mod/build/deobfuscation/original-roundtrip/20261129-170643-7fe15a36/f3-v2/classes
```

`-BuildOutput` may choose a new directory below `fabric-mod/build`.
`-Candidate` may select another independently prepared five-class directory;
this neither performs nor duplicates agent 1's name restoration. The default
F3 baseline is mandatory before considering another batch.

The lower-level commands are:

```text
PruneDeadFrameLocals --snapshot --input CLASSES --report NEW.tsv

PruneDeadFrameLocals --input CLASSES --expect-input SNAPSHOT.tsv
  --source fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java
  --encoding compact --output NEW_CLASSES --report NEW.json

PruneDeadFrameLocals --self-test
  --source fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java
  --output NEW_FIXTURE_DIRECTORY --report NEW.json
```

Every destination must be new and below `fabric-mod/build`. The report must
be disjoint from the output and all inputs. A manifest has a version header
and `sha256<TAB>relative-class-entry` rows. Exact names and hashes are checked
before transformation and again before publication. Classes are staged in a
private new directory and published only after all checks succeed. Rejected
private staging, if any, is identified in the report and is not an accepted
output. Existing artifacts are never overwritten by the CLI.

Tool exit 0 means `PRUNED_PENDING_EXTERNAL_STRICT_GATE` or
`SELF_TEST_PASSED`; exit 2 means rejected. The runner separately retains the
strict oracle's exit and returns 1 for `FIDELITY_FAILED`, 0 only for an actual
selected-scope strict match, and 2 for tool/preservation/protected-input
failure. A strict match would still describe a postbuild transformation, not
plain-javac parity, source identity, general runtime equivalence, or whole
client parity.

## Evidence layout and checks

Every launcher run creates a fresh build directory and a new durable evidence
directory under `decompiled/roundtrip-candidates/frame-liveness/evidence/`.
The evidence contains source/dependency hashes, manifests, tool and oracle
logs, all selected class hashes, every strict difference, the full pruning
report, and a hash inventory for the build artifacts. Original class bytes
are never copied to the candidate or durable evidence directories.

The launcher first requires the synthetic fixtures' raw-to-pruned strict
comparison to differ only in `/StackMapTable` facts, then imposes the same
gate on all five F3 classes. UNRESOLVED, missing/new classes, errors, or any
non-frame fact abort before original comparison. Its stronger internal byte
guard also covers details the strict oracle intentionally ignores. The
original-to-pruned gate is run only after safe candidate output exists, with
the unchanged oracle source. Protected inputs, existing tools, the oracle,
the original JAR, cached dependencies, launchers, and selected baseline files
are checked before and after. Concurrent changes by another agent can make
this broad protection check fail; they are reported rather than overwritten.

The original 37 synthetic checks include sequential use/redefinition, branch
union, loop/IINC, both switch forms, exception-only use, pre-store exception
state, live/dead long and double pairs, interior TOP gaps, second-half
redefinition, NEW tokens, constructor state, initialized dead receivers,
byte-preservation and idempotence controls, missing frame/CP metadata,
malformed stack/class/local inputs, declared-frame stack-height/category
controls, JSR/RET, analysis bounds, traversal,
overlap, stale destinations/snapshots, and forbidden original input options.
The current suite adds the receiver-on-stack constructor control and the
pre-expansion frame-amplification bound, for 39 checks.

The launcher also runs four separate negative CLI processes for existing
outputs, input/output overlap, stale manifests, and missing manifest metadata.
It checks each diagnostic's specific reason and checks that rejected outputs
were not published. The unchanged StackMapFrameAudit independently checks
that stacks and frame positions remain equal.

Results and strict pass/fail counts are recorded in each run's `summary.json`.
Remaining original mismatches must remain failures even when the preservation
gate succeeds. No HUD/event extension is evidence of success for a failing
F3 baseline.

The standalone CLI remains suitable for a future coordinator-provided FPS or
config candidate of any supported class count. It neither performs synthetic
method renaming nor reads a correspondence mapping to select frames. No config
compilation or renaming is part of this assignment's proof.

## Frozen coordinator handoffs

Both frozen trials completed successfully in
`handoffs-20261129-183456-3ac2f98a`. The durable reports live under
`decompiled/roundtrip-candidates/frame-liveness/evidence/handoffs/`.

| Batch | Strict original result | Changed frames | Pruned local slots | Residual strict facts |
| --- | --- | --- | --- | --- |
| F3 baseline | 5/5 match | 41 | 63 | 0 |
| Agent 1 restored-name FPS | 1/1 match | 2 | 2 | 0 |
| Agent 1 restored-name config | 1/1 match | 16 | 24 | 0 |

All seven selected classes match under the unchanged strict oracle's policy.
Both handoff original comparisons exited 0, with zero unresolved or missing
entries. Each handoff used exactly one compact-policy transformation; no
compiler or renamer was rerun. Both raw-to-pruned gates contain only
StackMapTable facts. Independent audits show zero stack differences and zero
missing frame positions. Their expanded original frames also match exactly:
2 FPS frame pairs and 25 config frame pairs. Protected before/after maps are
equal. Full selected hashes, original/output hashes, empty residual fact
lists, command/exit records, pruning proofs, and audits are retained.

The final combined index is
`decompiled/roundtrip-candidates/frame-liveness/evidence/final-result.json`.
The handoffs are explicitly `POSTBUILD_ADAPTED_PIPELINE_MATCH`; the plain-javac
ledger remains untouched. This does not prove JVM type verification, source
identity, runtime equivalence, or whole-client parity.

After the F3 baseline, the coordinator authorized one compact-policy trial
for each already-renamed input below. `handoffs.py` has no compiler or renamer
step and does not consult a source-specific frame mapping.

| Input | Frozen renamed class SHA-256 |
| --- | --- |
| `fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/names-run-01/renamed-classes` | `4ca83306877fd809fe0db1fd5930c420672ca4792809d50e3a0a6c27fb0fd00d` |
| `fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/config-handoff/trial-01/renamed-classes` | `fe2a4974285b8bbf46ba1c7ca8901f982d68199c8bb6dbe078ddd05e4ea1a722` |

The coordinator identifies the upstream config source-slot alignment as
`config-v3`, with raw class SHA-256
`ad5f6417082888c555c031c54af3951d8c1052b6b1f84aeb232f7981756a7c3a`.
Its correspondence evidence is
`decompiled/roundtrip-candidates/config-v3/evidence/synthetic-helper-correspondence.json`;
agent 1 owns renaming and its proof. The frame tool does not consume that
mapping. The coordinator's pre-frame config residual report is
`decompiled/roundtrip-candidates/fps-v3/evidence/config-handoff/trial-01/renamed-original-all-differences.json`.
These references describe provenance, not rules for selecting output.

The handoff runner requires a completed current 39-case safety report and
F3 bytes identical to the accepted strict output. It verifies the unchanged
original/oracle and existing compiled oracle inventory. It then records a
durable start before each sole bounded transformation, requires the unchanged
raw-to-pruned frame-only strict gate, and compares every emitted class against
the original. Independent frame audits retain complete expanded residual
locals/stacks and alignment. Every non-match remains failure. All generated
classes stay in new directories below `fabric-mod/build`; reports and hashes
are durable under the owned `frame-liveness/evidence/handoffs` subtree.

A handoff match is an adapted-pipeline postbuild result. It never updates a
plain-javac ledger or asserts source identity or runtime equivalence. Only
compact encoding is tested; no always-full policy is implemented or selected.
After interruption, inspect existing start/exit and result artifacts rather
than repeating an already-started trial.
