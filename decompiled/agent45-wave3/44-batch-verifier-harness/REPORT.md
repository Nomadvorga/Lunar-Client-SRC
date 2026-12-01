# Wave3 task 44 — batch verifier harness

## Outcome

Implemented an isolated PowerShell harness in `Run-BatchVerifier.ps1` that:

- reads an explicit `batch-emitted-closures-v1` JSON manifest;
- validates every listed emitted `.class` path and SHA-256 pin;
- snapshots each closure into a separate per-verifier directory;
- invokes the unchanged current and historical `RecoveredClassVerifier.java`
  sources directly with the Java source-file launcher;
- retains stdout, stderr, strict JSON reports, isolated class copies, and an
  invocation receipt for every closure/verifier pair;
- rechecks the original JAR, manifest, verifier sources, and emitted class pins
  after the run; and
- keeps mismatch observations visible without making an admission decision.

The harness does not implement or wrap structural comparison, does not edit
verifier sources, does not load or execute target classes, and does not modify
oracle policy, admissions, sealed trees, or shared tools.

## Synthetic proof

Command receipt: `command-receipt.json`.

Canonical run:
`fabric-mod/build/agent45-wave3/44-batch-verifier-harness/20261201-121257-d9485bea/`

The self-test compiled synthetic `fixture.Alpha` and `fixture.Beta` classes in
isolated build directories, then ran both verifier sources over two singleton
closures:

| Closure | Current | Historical |
| --- | --- | --- |
| `alpha-singleton` matching fixture | `MATCH`, exit 0 | `MATCH`, exit 0 |
| `beta-singleton-negative-control` | `MISMATCH` 1/1, exit 1 | `MISMATCH` 1/1, exit 1 |

The full batch summary is at:
`.../20261201-121257-d9485bea/results/summary.json`.
The self-test receipt is at:
`.../20261201-121257-d9485bea/self-test.json`.

An earlier development invocation is retained at
`fabric-mod/build/agent45-wave3/44-batch-verifier-harness/20261201-112022-bdfb4cf7/`.
Its four verifier reports completed, but the harness's self-test wrapper then
failed before writing its self-test receipt. The wrapper issue was corrected;
the later run above completed the full self-test. Both run trees are retained
and included in `inventory.json`.

Both source hashes were unchanged before/after every invocation. The original
synthetic JAR and emitted class pins were also unchanged. The run records
`target_classes_loaded_or_executed: false`, `oracle_policy_changed: false`, and
`admission_decision: NOT_EVALUATED`.

## Boundaries

- This prototype reports the exact declared emitted scope only. A listed
  closure is not independently certified as a complete source-owner closure.
- `MATCH` is the unchanged verifier's structural result for that selected
  scope; it is not runtime, source-text, byte-identity, or whole-client proof.
- The negative control intentionally remains a mismatch and is not filtered or
  converted into an acceptance result.
- Validation used synthetic fixtures only. No sealed output or admission input
  was opened for execution or rewritten.
