# Source recovery acceleration research — 2026-11-30

All **15 requested research sessions** completed. Their separate reports and
prototypes are preserved in
`decompiled/roundtrip-candidates/acceleration-research-v1/`, together with the
real session launch receipt and coordinator test evidence.

## Current measurements and correction

The independently committed class evidence at the start of this work is
**453 of 17,432 original classes**, approximately **2.60%**: 254 ordinary and
199 adapted identities. The other 16,979 classes lack this confirmation in the
current committed ledger. That is not a claim that their decompiled text is
missing, nor a measurement of algorithm recovery or runtime correctness.

The earlier editorial estimates of **54% complete / 46% remaining are withdrawn**.
They were not supported by a measured whole-client completion metric. Historical
snapshots retain their original bytes; this statement supersedes those estimates.
Whole-client readiness is unknown, and a complete standalone build and runtime
parity remain unproven. This research adds **zero accepted client classes**.

## Concrete implementation

The new tools live under `fabric-mod/tools/deobfuscation/acceleration/`:

- A saved-evidence classifier and dependency planner with whole-owner closure,
  strongly connected groups and blocked-parent propagation.
- Bounded, strict UTF-8 JSON ingestion with duplicate-key rejection and pinned
  compressed/expanded input identities.
- A guarded source block writer for reviewed nested-declaration-order hypotheses.
- Sixty-six passing coordinator synthetic and filesystem contracts, with the
  first failed assertion and its correction retained.

On the saved failed event subset, the planner identifies the omitted superclass
before another javac invocation. The saved scope has 41 owners and 55 classes;
the old subset retained 35 owners and 37 classes but omitted a needed parent.
The new observed-graph upper bound is 34 owners and 35 classes. It is explicitly
**not dispatchable**, because saved metadata does not establish full source and
external dependency closure. Proposed work is separate from accepted evidence.

Five source-order hypotheses have been materialized into new files, moving
twelve complete nested-class blocks while preserving their bytes and surrounding
text. Those versions have not been compiled or compared. No old compiler,
transformation, structural comparison or historical fixture was replayed to
obtain these results. The original comparison policy remains unchanged.

## Findings from the fifteen sessions

| Session | Finding and integration boundary |
| --- | --- |
| 01 Dependency closure | Excluding a failed parent can break a previously matching child. Observed closure and compiler-ready closure must remain distinct. Integrated into the planner. |
| 02 Failure classification | Parse member JSON keys before attribute paths; keep clipped facts, stages and observation identity. Integrated into the coordinator classifier. |
| 03 Declaration order | Five saved event failures support exact source block permutations. Integrated as a guarded, uncompiled hypothesis writer. |
| 04 Source/frame patterns | Eight bytecode-witnessed repair families can guide source edits. They are proposals and do not authorize frame grafting or automatic acceptance. |
| 05 Tool and parse caches | Repeated tool compilation is a candidate for reuse only under a complete, pinned execution context and immutable admission. Production caching is not integrated. |
| 06 Record support | A diagnostic attribute-fragment prototype is available. Full class integration and a new comparison-policy version remain required. |
| 07 Type annotations | A diagnostic prototype preserves target tags, paths and ordered annotation values. It does not modify the frozen oracle or prove affected classes match. |
| 08 Exact suppliers | Saved supplier metadata retains competing class bytes, ordering, resource case and multi-release constraints. It does not certify current ABI closure. |
| 09 Admission invariants | Authenticate evidence, qualify the claim and admit it in separate steps. A saved MATCH alone grants no new source acceptance. |
| 10 Compiler hypotheses | Prefer hypotheses supported by actual source and bytecode witnesses; avoid arbitrary JDK changes and invented checked exceptions. |
| 11 Scheduling | Use bounded resource slots, dependency groups and complete-unit throughput. Saved subprocess durations are not measured campaign speedup. |
| 12 Original archive index | Separate archive/member identity, parsed facts and source views. A persistent production archive index has not been built by this research. |
| 13 Synthetic representation | Real synthetic access flags and metadata differences survive cosmetic source renaming. Natural bridges do not justify arbitrary flag restoration. |
| 14 Adversarial fixtures | A portable independent fixture corpus exercises closure and cache contracts. Its reference-prototype passes are not counted as coordinator tests. |
| 15 Integration roadmap | Build source-version and ABI closure before batch selection, then preserve full emitted inventories and explicit admission. |

Research test totals are deliberately not summed: they describe different
prototypes, parameterized checks and fixtures. The coordinator's 66-test suite
is reported separately. Likewise, command representations are not invocations:
the scheduling review counted 436 saved seventh-cycle representations where
earlier prose stated 442. That discrepancy is retained as a reporting limitation;
historical sealed reports have not been rewritten.

## What is still required

The next compiler experiment must use a fresh source version, explicit genuine
dependencies, a pinned compiler context, every expected nested output and a new
strict comparison. A dependency planner cannot substitute for that measurement.
The suggested event-order experiment has not been run.

Production cache reuse, a versioned extended oracle, a complete dependency
collector and throughput benchmarking remain future integration work. There is
no measured speedup factor. Structural matching also does not establish original
comments, formatting or source text identity, and cannot stand in for runtime,
native, network or visual verification.
