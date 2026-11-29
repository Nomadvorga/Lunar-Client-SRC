# Apollo contracts v6 — two complete adapted source units

November 29, 2026. Sixth recovery cycle, workstream 1 of exactly fifteen.
All writes belong to this new candidate subtree, its new Fabric roundtrip doc,
and `fabric-mod/build/apollo-contracts-v6-measurements/`. No manifest was created:
there are **0 new ordinary and 2 new adapted identities**.

The final unchanged strict comparison is:

```text
selected=2 matched=2 mismatched=0 original_missing=0 unresolved=0 original_only=17430 errors=0 selected_scope=MATCH
```

| New adapted identity | Original class SHA-256 | Final candidate SHA-256 |
| --- | --- | --- |
| `com/lunarclient/apollo/module/ApolloModule.class` | `425edaeab446f4b74a70fdfca859df4684e20170255b97bbd5126ec626507821` | `494c1b9694c4411f35a45ae7882e448a9a86359d00ba01484f1b90aee79fb933` |
| `com/lunarclient/apollo/stats/ApolloStatsThread.class` | `7f5e94ffcfc9e98ee85496b075aca08de85bb123ff9f37fb56a116d3fcd66ace` | `498e61f94ee2ce431bee24d0e59620d436f452f380c6ddb3ae7bb80d3963282c` |

Both are entire original/emitted source closures: one outer class each, with no
nested, anonymous or additional synthetic class output. Synthetic methods are
included in the whole-class comparisons. There are **zero accepted fragments
from incomplete source units**. Both identities are absent from the frozen
192-class ordinary union, including its manual entries, the 41-class adapted
index, and the exact historical 92-holder exclusion list.

`accepted-adapted-entries.json` binds each source, source repair, compiler receipt,
dependency, original/compiler/stage/final class hash, complete closure, unchanged
oracle result, generic tool and final archive. It is a manual adapted proof,
not a fabricated ordinary coordinator report or registered ordinary manifest.

## Selection and new hypotheses

The cycle README, FIFTH-CYCLE, Apollo v1–v5 notes and frame follow-up were read
before selection. Protected inputs were pinned before metadata inspection and
all experiments; preliminary document/raw reads preceded pinning without any
mutation. `protected-before.json` records that ordering explicitly.

`selection.json` freezes four source units. Three were previously uncompiled in
the preceding Apollo source trees: `AbstractApolloPlayer`, `ApolloStatsManager`
and `ApolloStatsThread`. The fourth, `ApolloModule`, has a material new source
hypothesis rather than an unchanged retry of v4. Cached getters now return their
assignment expressions directly. This reproduces the original `dup_x1`, return
and stack-limit shape and resolves all fifteen preceding instruction/max facts;
the `definition()` frame difference remained measured and retained.

The newly tested heartbeat thread had CFR-erased `Object` temporaries and an
explicit pseudo-synthetic lambda method. Original disassembly supports a typed
branch-local metadata manager, a final request capture initialized by assignment
expression, and the existing lambda body expressed as Java source. Actual javac
emits its original synthetic method name and flags without any member-name tool.
`evidence/initial-source-repairs.json` gives every exact replacement and basis;
both original source forms remain in durable pre-repair snapshots.

New command/module-manager/player-manager neighbors containing original
unsupported type-annotation attributes were screened and not compiled.
Event sources belong to the neighboring event scope and were not selected.
Apollo configuration managers were not tested; the previous Configurate boundary
was recorded without claiming a fresh dependency search. Common/util/options,
protobuf, accepted baseline identities and historical holders are excluded.
`evidence/preselection-metadata.json` and `source-dispositions.json` preserve
original metadata, exact source hashes, boundaries and all tested dispositions.

## Every compilation and strict result

Actual installed javac **1.8.0_492** compiled all targets with
`-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none`, an empty
sourcepath and 768 MB heap. The only target dependency archives are the protected
original JAR and the existing local Lombok 1.18.30 JAR, with annotation processing
disabled. Installed JDK21 launches the precompiled verifier and transformations.

| Measurement | Target source units | Compiler exit | Strict selected | MATCH | MISMATCH | UNRESOLVED | Strict exit |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| `experiment-1` | 4 | 0 | 4 | 0 | 4 | 0 | 1 |
| `experiment-2` | 1 | 0 | 1 | 0 | 1 | 0 | 1 |
| Uniform pruning of two eligible complete units | No compile | — | 2 | 1 | 1 | 0 | 1 |
| Final two-unit set after new null refinement | No compile | — | 2 | 2 | 0 | 0 | 0 |

There were **2 of at most 3 exploratory target compiler invocations**, and **0
of the additional 1 allowed final passing-subset compiler invocation**. All five
target outputs across the two compiler invocations were retained and strictly
compared, including the second identical stats-manager class. No historical
compiler, oracle, fixture or transformation was replayed to recover results.

The failed stats-manager source-order hypothesis moved the complete unchanged
static declaration block below methods. It produced **byte-identical class
output** and left both `InnerClasses` ordering and `handleServerStartStats()`
frames unresolved. Its raw/reordered sources, hypothesis and complete reports
remain in `evidence/stats-order-repair.json` and both trial directories.

The player unit remains excluded: javac adds three `Deprecated` attributes,
absent in the original, on `installedMods`, its getter and its setter. Retained
annotations were not removed, and no metadata-stripping repair was attempted.

## Explicit adapted stages

The unchanged authenticated `PruneDeadFrameLocals` helper was carried from the
sealed v5 tool archive with its exact source and ASM dependency bytes. No old
target class was carried. Its one new whole stage succeeded for both selected
classes. It changed 2 frames / 3 slots in the module and 11 frames / 32 slots in
the heartbeat thread. The module then MATCHed; the thread still MISMATCHed because
five retained locals had reference type where candidate instruction flow proves
`null`. The failed complete two-class selected report and archive are retained.

The new scoped helper `tools/source/RefineDefinitelyNullLocals.java` supplies
that material new hypothesis. ASM analysis derives definite null **only from
candidate `ACONST_NULL` instructions**. Conservative merges include all normal
and exceptional predecessors. Only an existing reference local proven null on
every predecessor can become the NULL verification type. Constructors, operand
stacks, other frame locals, target code and all non-frame metadata are preserved.
There is no hierarchy lookup, target class definition, constant-pool insertion,
original input, original-frame copying, `COMPUTE_FRAMES` or `COMPUTE_MAXS`.
The unchanged parser/compact encoder is used without editing the shared tool.

One helper compile initially failed: inherited `Opcodes.NULL` shadowed the outer
`BasicValue` marker. The failed exact helper source, driver, compiler receipt,
diagnostic and empty class archive remain in `evidence/null-refinement/` and
`tools/null-refinement-helper.jar`. Renaming the marker to `DEFINITELY_NULL`
produced a distinct second helper compilation. These are **two helper compiler
invocations, one failed and one successful**, separate from target compilation.
No fixture or target null stage ran using failed helper output.

The corrected helper passed **six bounded controls: one positive and five
negative**. The controls cover definite null, a general reference argument,
null/reference merge, exceptional-edge merge, truncated input, and wrong owner.
Four synthetic input/output class pairs are durably archived; no fixture class
was defined or executed. Idempotence is checked internally.

The single new target null stage changed five slot-1 facts in `run()` at candidate
offsets 47, 116, 196, 214 and 244. These offsets are derived observations, not
tool configuration. The final unchanged strict invocation compares the refined
thread and the unchanged passing module together and returns 2/2 MATCH.

`evidence/preservation-readback.json` independently checks every archived
selected class against every saved report and original entry; checks exact
compressed/full/compact report correspondence; and checks constant pools,
instructions, maxima, exception tables and every non-frame byte across both
adapted stages. All nine selected observations, including all six mismatches,
are preserved. Class/package lookup views and synthetic-name/member stages are
absent. All candidate transformations remain explicitly adapted evidence.

## Commands, artifacts and handoff

`invocation-inventory.json` contains **16 exact child-process command receipts**:
2 target compiles, 2 helper compiles, 4 new strict comparisons, 3 disassemblies,
2 version queries, 1 uniform pruning stage, 1 synthetic-control invocation and
1 null-refinement stage. Each command retains arguments, exit, stdout and stderr.
The workflow scripts and their actually executed order are also recorded.

The executed target/evidence workflow, from the repository root, was:

```powershell
node decompiled/roundtrip-candidates/apollo-contracts-v6/prepare.cjs
node decompiled/roundtrip-candidates/apollo-contracts-v6/select.cjs
node decompiled/roundtrip-candidates/apollo-contracts-v6/repair-initial.cjs
node decompiled/roundtrip-candidates/apollo-contracts-v6/trial.cjs experiment-1
node decompiled/roundtrip-candidates/apollo-contracts-v6/repair-stats-order.cjs
node decompiled/roundtrip-candidates/apollo-contracts-v6/trial.cjs experiment-2
node decompiled/roundtrip-candidates/apollo-contracts-v6/adapt.cjs
node decompiled/roundtrip-candidates/apollo-contracts-v6/null-stage.cjs
# Preceding helper compile failed; its artifacts were preserved before correction.
node decompiled/roundtrip-candidates/apollo-contracts-v6/null-stage.cjs null-refinement-2
node decompiled/roundtrip-candidates/apollo-contracts-v6/verify-evidence.cjs
node decompiled/roundtrip-candidates/apollo-contracts-v6/finalize.cjs
node decompiled/roundtrip-candidates/apollo-contracts-v6/seal.cjs
```

These scripts refuse to overwrite completed measurements. Do not replay them
merely to obtain their saved results. Exact expanded JVM/javac commands are in
the receipts rather than an invented registered-runner command.

Durable output map:

- `sources/`: accepted and excluded current source candidates; use the explicit
  accepted entry list rather than a recursive compile glob.
- `evidence/trials/`: all source snapshots, arguments, diagnostics, full verbose
  disassemblies, complete safe emitted-class ZIPs and compact/compressed reports.
- `evidence/adapted/`: complete failed intermediate scope, bindings and pruning.
- `evidence/null-refinement/`: initial failed helper compile and exact failed source.
- `evidence/null-refinement-2/`: passing controls, helper/tool/compiler provenance,
  null-stage report, exact input snapshot, full output and final two-class ZIPs.
- `evidence/failure-index.json`: every failed selected scope and helper failure.
- `accepted-adapted-entries.json`: exact additions and complete source/stage bindings.
- `protected-hashes.json`: **1,253 unique protected inputs unchanged**, before/after.
- `inventory.json`: terminal repository-relative SHA-256/length inventory of every
  owned durable artifact plus the new Fabric doc, excluding itself only. Its
  SHA-256 is supplied after final inventory readback. No optional manifest exists.

Protected main JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Unchanged strict source SHA-256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Unchanged pruning source SHA-256:
`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`.

Acceptance establishes only unchanged `resolved-class-structure-v1` equality.
It does not establish raw class-byte/source-text identity, external linkage,
full JVM verification, scheduler/network behavior, runtime or whole-client parity.
The thread's constructor/start/run paths were inspected as bytes only. The
17,430 original-only entries remain unverified. No stubs, downloads, target
execution/loading, old-tree/shared-tool edits, metadata stripping, original-code
or frame grafting, Git command, delegation or background write occurred.
