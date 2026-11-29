# Original recovery checkpoint

This is the first-cycle record. See the [second checkpoint](SECOND-CYCLE.md)
for the subsequent ten-agent cycle and its deduplicated progress ledger.

This checkpoint records the ten parallel recovery assignments started on
November 29, 2026: lifecycle, events, configuration, FPS, Coordinates, F3 charts,
HUD placement, UI files, public Apollo types and narrow enum runtime behavior.
It does not certify a completed original-client build or replace the broader
semantic recovery assessment.

## Integrated result

The all-eight-batch run `20261129-163524-2608a754` completed with exit **1**:
two complete batches match, four compile but fail strict comparison, and two
remain compile-blocked. No batch reported changed inputs, unresolved comparison,
missing original classes or a tool error. Its original JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Batch | Compilation | Selected emitted classes | MATCH | MISMATCH | Batch outcome |
| --- | --- | ---: | ---: | ---: | --- |
| `apollo-public` | Pass | 13 | 13 | 0 | `STRUCTURAL_MATCH` |
| `lifecycle` | Pass | 1 | 1 | 0 | `STRUCTURAL_MATCH` |
| `events` | Pass | 3 | 2 | 1 | `VERIFICATION_FAILED` |
| `config` | Pass | 1 | 0 | 1 | `VERIFICATION_FAILED` |
| `f3` | Pass | 5 | 0 | 5 | `VERIFICATION_FAILED` |
| `hud-editor` | Pass | 2 | 1 | 1 | `VERIFICATION_FAILED` |
| `fps` | Fail | Not verified | — | — | `COMPILE_FAILED` |
| `coordinates` | Fail | Not verified | — | — | `COMPILE_FAILED` |

The runner's aggregate includes **14 distinct classes from fully passing
batches**. Another three individual class matches occur inside failing batches
(two events and one HUD direction enum); these do not make those batches pass.
The six compiled batches select 25 classes in total: 17 individual matches and
eight mismatches. This ratio is not a whole-JAR or semantic completion metric.
Three of the Apollo enums had earlier independent proof; these are current-scope
counts, not a claim of 14 or 17 newly recovered classes.

The [durable snapshot](evidence/2026-11-29-first-cycle/index.json) preserves
manifests, report and tool hashes, every selected class result and difference,
compiler diagnostics, UI file reports and narrow enum runtime reports. Its
[summary](evidence/2026-11-29-first-cycle/summary.json) retains the failing status.

## Reproduce and inspect

See [the batch guide](../ORIGINAL-ROUNDTRIP.md) for the all-batch command, actual
JDK 8/17 compiler selection, report status definitions and explicit compiler
lookup exclusions. Sources live in `decompiled/roundtrip-candidates/`, separately
from raw/readable output and reviewed repair overlays. Each candidate directory
includes durable provenance and reports. Full generated classes remain under
ignored `fabric-mod/build/deobfuscation/` directories.

| Workstream | Detailed evidence and remaining boundaries |
| --- | --- |
| Lifecycle | [lifecycle.md](lifecycle.md) |
| Events and dispatch | [events.md](events.md) |
| Configuration | [config.md](config.md) |
| FPS | [fps.md](fps.md) |
| Coordinates | [coordinates.md](coordinates.md) |
| F3 chart helpers | [f3.md](f3.md) |
| HUD direction and anchors | [hud-editor.md](hud-editor.md) |
| Public Apollo types | [apollo-public.md](apollo-public.md) |
| Scoped enum runtime checks | [enum-parity.md](enum-parity.md) |
| Preserved UI file comparison | [FIDELITY-CHECK.md](../../../../ui-recovery/docs/FIDELITY-CHECK.md) |

## What counts as progress

The unchanged strict verifier applies `resolved-class-structure-v1` to every
emitted class in a batch, including nested and synthetic output. Compilation
alone is insufficient. Stack-map, exception-range, branch, bootstrap or synthetic
helper differences remain failures. This first-cycle workflow does not copy original
classfiles over compiler output, patch frames, generate missing behavior stubs,
or normalize away comparison failures.

Successful class scopes establish structured class equivalence under the
documented policy, not raw class-byte equality or original source-text identity.
A match inside an otherwise failing batch does not certify that entire batch.
Runtime tests cover only three explicitly reviewed pure enums; UI hashes compare
the chosen preserved bundle, without proving bridge/native or rendered-pixel
equivalence. Previously demonstrated 92 metadata-restored Apollo option holders
remain separate historical evidence and are not counted as new classes here.

## Supporting checks actually completed

- Coordinator: 13 fixture checks, including changed constants, failed compilation,
  stale outputs and a class/package collision that passes only after an explicit
  compiler lookup exclusion.
- Unchanged strict verifier: 40 self-tests.
- UI checker: 12 fixture tests. Its deployed tree matches all 937 selected files
  of preserved canonical bundle `d2f97c959d3708b00306de66833674d608744c97`, with
  zero changed, missing or extra paths. Shared graphics retain their documented
  unverified-origin classification. A local snapshot differs in `static/index.js`;
  the other canonical bundle is a different reference and also differs.
- Pure enum runtime checker: three reviewed owners pass on JDK 8 and JDK 25;
  19 fixture checks pass on each JVM, plus seven subprocess negative checks.
  These are repeated checks on the same narrow scope, not additional recovered
  client classes.
- Tool compatibility: coordinator/verifier compile with actual JDK 17; compiler
  lookup worker and enum checker compile with actual JDK 8. Both PowerShell
  scripts pass syntax parsing. The all-batch run separately selects actual JDK 8
  or JDK 17 for candidate compilation.

## Next recovery work

1. Resolve Java representation barriers with explicit original-bytecode evidence:
   class/package collisions, enclosing/member name collisions and inherited
   synthetic APIs. Keep any compiler dependency-view experiment separate from
   untouched original inputs and prove every resulting class independently.
2. Recover the configuration writer and dispatcher control flow, synthetic helper
   names and exception boundaries against their original instructions. Retain
   strict failures even when a difference appears behaviorally harmless.
3. Expand a dependency-complete lifecycle/event/configuration slice before claiming
   an end-to-end FPS or Coordinates module. Test original defaults, input values,
   persistence and boundary conditions only in reviewed, isolated scopes.
4. Keep original source recovery and the Fabric 1.21.4 port separate. A working
   port or unchanged UI asset tree cannot fill a missing original behavior proof.
