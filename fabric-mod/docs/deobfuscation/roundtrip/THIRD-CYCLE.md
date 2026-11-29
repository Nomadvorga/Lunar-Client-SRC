# Third original recovery checkpoint

November 29, 2026. Exactly ten workstreams continued from the
[second checkpoint](SECOND-CYCLE.md). Completed measurements were preserved
through server restarts; the final aggregation did not repeat their source
compilation or strict-oracle execution. Verified changes were committed and
pushed as separate coherent blocks.

## Overall assessment and measured progress

The coordinator's **expert estimate is approximately 46% complete and 54%
remaining**, an estimated improvement of about one percentage point from the
previous 45% assessment. This is a judgment about the whole recovery effort,
not a measured fraction of original algorithms or a prediction of remaining
time. A broad uncertainty range remains appropriate: roughly 36–56% complete.
The larger advance is a reusable route through compiler namespace collisions,
synthetic names and dead frame locals, demonstrated on actual FPS/config code.

The independently measurable ordinary-compilation gain is **71 newly matching
class entries: 70 Apollo entries and one HUD vector**. The cumulative ledger
therefore grows from **68 to 139 distinct MATCH entries**, with zero prior
matches lost or omitted. Of these, **135** belong to entirely passing batches;
four are individual matches inside batches that still fail overall.

Relative to the original JAR's 17,432 class entries, the additional ordinary
coverage is **0.4073 percentage points**, and the cumulative coverage recorded
by this ledger is **0.7974%**. These class counts do not measure whole-client
semantic completion. The prior 92 metadata-restored Apollo option-holder proofs
are separate historical evidence and are not silently added to this ledger.

See the [cumulative ledger](evidence/2026-11-29-third-cycle/cumulative-ledger.json)
and its [baseline](evidence/2026-11-29-third-cycle/baseline-cumulative-ledger.json).

## Ordinary compilation results

Four completed, unchanged coordinator reports were imported and revalidated:

| New ordinary scope | Emitted | MATCH | MISMATCH | UNRESOLVED | Outcome |
| --- | ---: | ---: | ---: | ---: | --- |
| `apollo-public-v3` | 70 | 70 | 0 | 0 | `STRUCTURAL_MATCH` |
| `hud-editor-v3` | 5 | 1 | 3 | 1 | `VERIFICATION_FAILED` |
| `config-v3` | 1 | 0 | 1 | 0 | `VERIFICATION_FAILED` |
| `coordinates-v3` | 0 | — | — | — | `COMPILE_FAILED`, five diagnostics |

Apollo uses actual JDK 8; the other selected original classes use actual JDK 17.
Every emitted nested/synthetic class is included. The import preserves the
reports, compiler commands and class bytes; it verifies current manifests,
sources, dependencies, oracle identity and every generated/original class hash.
It is not described as a newly executed compiler or verifier result.

The imported four-scope run is joined to the previous 17-scope run, with exact
class-name deduplication and conflicting candidates retained. This is not a
claim that all third-cycle manifests were rerun together. Lifecycle and events
retain their separate negative measurements. HUD's measured private-workspace
output was copied byte-for-byte into a new build staging directory; the
[origin receipt](evidence/2026-11-29-third-cycle/hud-measurement-origin.json)
records every source/copied path and hash.

The [import provenance](evidence/2026-11-29-third-cycle/import-provenance.json),
[saved report index](evidence/2026-11-29-third-cycle/index.json) and
[supplement index](evidence/2026-11-29-third-cycle/supplement-index.json)
retain the actual data. The
[two revalidated run ledgers](evidence/2026-11-29-third-cycle/ledger-copy-index.json)
are also preserved with their original hashes. The
[import guide](saved-report-import.md) and [cumulative ledger guide](cumulative-ledger.md)
describe their checks and limits. Both tools passed six fixture checks.

## Seven separate postbuild matches

The candidate-derived pipeline now produces **7/7 strict structural matches**:

| Selected source-derived scope | MATCH | Remaining strict facts |
| --- | ---: | ---: |
| Five F3 chart helpers | 5 | 0 |
| FPS owner | 1 | 0 |
| Configuration manager | 1 | 0 |

These seven results are **not inserted into the ordinary-compilation ledger**.
The FPS path first uses an audited compiler-only type namespace and inverse
type restoration. A candidate-only mapping restores proven synthetic method
names and their typed references for FPS/config. The frame pass then derives
dead local slots from candidate control flow alone. It takes no original frame
or instruction input and uses one predetermined compact encoding policy.

All seven pass the unchanged original-class oracle with zero unresolved or
missing entries. Raw-to-pruned gates permit only StackMapTable differences;
the raw-byte guard preserves instructions, constants, stacks, handlers,
maxima and other attributes. Across the selection, 59 frames change and 89
local slots are pruned. The 39 current safety checks pass. FPS and config each
used one final frame-transform invocation. F3's executed strict proof was
carried forward only after exact input/output byte-identity checks.

The [final seven-class index](../../../../decompiled/roundtrip-candidates/frame-liveness/evidence/final-result.json)
links the complete selected hashes, actual strict reports, residual lists and
protection checks. See the [frame methodology](../../../../docs/deobfuscation/roundtrip/frame-liveness.md)
and [synthetic-name restoration](fps-v3.md). A successful transformation by
itself is never counted as a strict match. Full JVM verification, runtime
equivalence and source-text identity remain unproven.

## Other material results and remaining barriers

- Apollo: 31 selected sources emit all 70 new matching classes, including 39
  nested/synthetic entries. All 29 other tested sources retain explicit exclusions.
- HUD: the new vector's fields, constructors, setter and normalization match.
  Three other emitted classes still differ in stack maps; a context class is
  unresolved for type annotations and independently has synthetic-member issues.
- Configuration: local-slot recovery makes all 78 loader and 38 writer instruction
  facts agree. Ordinary output still differs in helper identities/frames; the
  separate seven-class pipeline above closes those structural differences.
- Events: full-dispatcher diagnostics fall from 47 to 24, or 22 with a separate
  dependency alias. No dispatcher class is emitted. A complete enum reproduces
  all 94 instruction facts but fails nesting metadata and one frame fact.
  Original record representation and checked-throw lowering remain barriers.
- Lifecycle: the adapted controller/subscription context compiles. The unchanged
  oracle returns two unresolved classes for original type annotations; no new
  match is counted. The ordinary manifest remains compile-blocked.
- Coordinates: complete enclosing direction context compiles through a separate
  type view, and the anonymous helper improves from 11 to four differences.
  All three emitted adapted classes remain mismatches; the complete module is
  not recovered. Captured-field identities and outer/renderer facts remain.

## Separate WebOSR archive

The 27 authentic wrapper source files, with three reviewed overlay changes,
compile all 37 original WebOSR classes. The unchanged verifier reports **30
MATCH, five MISMATCH and two UNRESOLVED** against the separate original
`webosr.jar`, with no extra or missing entries. The raw baseline was 29/6/2.
Actual JDK 17 uses `--release 16`; this is explicitly not an actual-JDK-16 proof.

All 56 native declarations preserve names/descriptors/flags. Nine JNI headers,
35 interface contracts, ten original DLL hashes and all seven nonmatching
results are retained. The DLL implementations remain binary dependencies.
These 30 wrapper matches add zero to the 17,432-entry main-JAR metric and do
not establish browser/native runtime or visual parity. See [WebOSR evidence](webosr-v3.md).

## Ten workstreams and next work

| Workstream | Detailed record |
| --- | --- |
| FPS and synthetic identity restoration | [fps-v3.md](fps-v3.md) |
| Candidate-only frame liveness | [frame-liveness.md](../../../../docs/deobfuscation/roundtrip/frame-liveness.md) |
| Configuration source slots | [config-v3.md](config-v3.md) |
| Event dispatcher and enum | [events-v3.md](events-v3.md) |
| Lifecycle controller/subscriptions | [lifecycle-v3.md](lifecycle-v3.md) |
| Complete Coordinates direction context | [coordinates-v3.md](coordinates-v3.md) |
| HUD geometry | [hud-editor-v3.md](hud-editor-v3.md) |
| Apollo builders/options/value types | [apollo-public-v3.md](apollo-public-v3.md) |
| WebOSR wrapper/JNI boundary | [webosr-v3.md](webosr-v3.md) |
| Audited compiler namespace views | [compiler-namespace-view.md](compiler-namespace-view.md) |

Next, extend the demonstrated source-derived pipeline to a dependency-complete
lifecycle/event/config/FPS flow. Address unsupported original annotation/record
representation explicitly, preserve captured-field identities, and validate
registration, settings, callbacks, rendering and persistence together. Coordinates
and native/browser execution still need substantial work. A MATCH always means
the unchanged `resolved-class-structure-v1` policy; it does not mean original
source text, raw class-byte identity, runtime equivalence or whole-client parity.
