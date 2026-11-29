# Frame liveness: F3, FPS, and config postbuild proof

Final combined result:
[`evidence/final-result.json`](evidence/final-result.json).
The generic pass yields strict selected-scope structural matches for all
**7/7 classes: F3 5/5, restored-name FPS 1/1, restored-name config 1/1**.
There are zero residual strict facts, unresolved classes, or missing entries.
Both frozen handoffs used exactly one `uniform-compact-v1` invocation each.
Their completed evidence is
[`evidence/handoffs/handoffs-20261129-183456-3ac2f98a/summary.json`](evidence/handoffs/handoffs-20261129-183456-3ac2f98a/summary.json).
All raw-to-pruned gates contain only StackMapTable differences; all operand
stacks, frame positions, and protected-input checks pass. In total, 59 frames
changed and 89 local slots were pruned.

The FPS output hash is
`9fabe4069ff681730ced3cf4c8511d78b6d296fad3da5a0c072f20ecb352bd7a`;
the config output hash is
`b89331c1a3e9a37efffb42d57051499a62987a528ec8b85da6a32b5ec7425920`.
Exact output directories and complete selected hashes are in the final
result and per-run reports. These are adapted-pipeline matches; no plain-javac
ledger was modified and no candidate compilation or name restoration was
repeated. Full JVM type verification and runtime equivalence remain unproven.

The candidate-only local liveness pass produces a strict structural match for
all **5/5 F3 v2 classes**, with **0 mismatches and 0 unresolved classes**.
The unchanged strict oracle was used. This is postbuild structural parity,
not plain-javac parity, source identity, runtime testing, or whole-client parity.

Current accepted safety/source evidence (39 checks, byte-identical F3 output,
completed strict proof carried forward without rerunning it):
[`evidence/agent2-cycle3-resume-20261129-181449-bfdcf0ed/summary.json`](evidence/agent2-cycle3-resume-20261129-181449-bfdcf0ed/summary.json).

Original executed strict-gate evidence:
[`evidence/agent2-cycle3-20261129-175547-085dba6e/summary.json`](evidence/agent2-cycle3-20261129-175547-085dba6e/summary.json).

Checks: 39 current synthetic cases, four previously completed separate
negative CLI invocations, all
protected hashes equal, idempotent output, and byte-identical content outside
StackMapTable payloads and enclosing lengths. The pass changed 41 frames and
removed 63 local slots. Independent frame auditing found zero stack changes
and zero missing frame positions. All 47 expanded output frames equal their
original counterparts.

The one fixed policy, `uniform-compact-v1`, derives dead locals from candidate
control flow alone. It includes exception edges, wide slots, switches,
IINC, loops, and pinned constructor/uninitialized tokens. No original input is
accepted by the transformation CLI. No original bytes are copied into output.

Run from the workspace root:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/frame-liveness/reproduce.ps1
```

This creates new build output below `fabric-mod/build/deobfuscation/frame-liveness`
and a fresh durable evidence directory here. Existing inputs and tools remain
untouched. It returns 1 for any remaining original mismatch and 2 for tool,
preservation, or protection failures. It performs no Git, Gradle, download,
nested-agent, or client-execution operation.

Standalone integration for another agent's candidate:

```text
PruneDeadFrameLocals --snapshot --input RAW_CLASSES --report NEW_INPUT.tsv
PruneDeadFrameLocals --input RAW_CLASSES --expect-input NEW_INPUT.tsv
  --source fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java
  --encoding compact --output NEW_PRUNED_CLASSES --report NEW_PRUNING.json
```

Compile/run with cached ASM core/tree/analysis 9.8. The runner shows exact cache
paths and includes commons in its dependency integrity inventory. All CLI
destinations must be new below `fabric-mod/build`; report and output must be
disjoint from each other and inputs. CLI exit 0 means internal safety checks
passed and the external strict gate is still required. Reuse the existing
unchanged `RecoveredClassVerifier` twice: raw-to-pruned must contain only
StackMapTable differences with zero unresolved/missing entries, then
original-to-pruned must match every selected class. The standalone CLI has no
five-class limit; the default reproduction runner deliberately requires the
five-class F3 baseline. Agent 1's synthetic-name restoration is independent.

Implementation:
`fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java`.
Methodology, limits, and run history:
`docs/deobfuscation/roundtrip/frame-liveness.md`.

Run history retains an earlier accepted 35-case result and a rejected
37-case result whose protection check detected another agent editing
`CompilationNamespaceView.java`. The final accepted 37-case run repeated all
gates with unchanged protected inputs; all three runs emitted identical F3
class bytes. No frame policy was selected against the original.

After a server restart interrupted the next safety-only run before
compilation, `resume-proof.ps1` provides a narrower finalization path. It runs
the current 39-case synthetic suite (including a stack-only constructor
receiver and a frame-expansion bound), transforms the existing F3 candidate,
and requires exact raw/pruned hash equality with the accepted strict proof.
It preserves the old reports with explicit byte-identity provenance and does
not repeat the completed strict-oracle comparisons. It does not compile or
rename any FPS/config candidate. A changed output cannot reuse the proof.

The coordinator subsequently supplied frozen, already-renamed FPS/config
class directories. `handoffs.py` consumes those exact paths and SHA-256
values, reuses existing tool/oracle class directories, and performs one
bounded `compact` transform invocation per input. It performs no compilation
or renaming. It requires the current 39-case safety report and byte-identical
F3 output before either handoff starts.

Each invocation has a durable command start and exit record. Its raw-to-pruned
strict gate must show only StackMapTable differences with zero unresolved or
missing entries before an original comparison is permitted. Full selected
strict results, independent expanded-frame differences, source/dependency and
selected-class hashes, protected-input checks, and statuses are retained under
`evidence/handoffs/`. A success is explicitly named
`POSTBUILD_ADAPTED_PIPELINE_MATCH`; the plain-javac ledger remains untouched.
Only the already documented `uniform-compact-v1` policy is implemented.

The current accepted tool source SHA-256 is
`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`.
The resumed proof records `CARRIED_FORWARD_BYTE_IDENTICAL_INPUTS` and
`strict_oracle_reexecuted: false`; all five raw/pruned hashes equal the
completed strict proof, and the current run's protected hashes are unchanged.

For this assignment, do not repeat either frozen handoff invocation to
rediscover a result after an interruption. Recover its existing command/exit,
pruning, preservation, strict, and result artifacts first. An interrupted
command with a start record and no completion is an unknown trial, not
permission to invoke the policy again.
