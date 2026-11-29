# Workstream 11 result: hud-math-v5

**PASS: 6,098 new finite original/candidate comparisons, zero mismatches,
39 controls.** Ten entry methods are new to HUD method-parity measurements;
six old size getters are call dependencies only. One class, the HUD contract
interface, is outside the previous two-class math scope. The old 18-method,
9,376-comparison schedule was not replayed.

## Measurements

- S `equals(Ljava/lang/Object;)Z`: 4,930 comparisons.
- S `canEqual(Ljava/lang/Object;)Z`: 1,160 comparisons.
- C: eight exact literal-return default methods, one comparison each.
- 290 size tuples; 32 original/candidate closure bodies preflighted before
  evaluation; all 39 new refusal/budget/mutation/raw-bit controls pass.
- Independent saved-evidence audit reconstructs every input and expected
  outcome; zero old-v4 entry overlap; no target interpretation in that audit.
- Maximum real evaluation: 84 instructions, 14 calls, depth 2; zero writes.
- Equality PCs 29/30 and edge 26->29 are unvisited on both sides because
  subclass/override dispatch is excluded. No exhaustive claim.

Exact owners, the ten-entry table, input hashes, commands and limitations are
in `fabric-mod/docs/deobfuscation/roundtrip/hud-math-v5.md` and
`inputs/provenance.json`.

## Class recovery accounting and retained failures

```json
{
  "new_ordinary_MATCH": [],
  "new_adapted_MATCH": [],
  "new_ordinary_count": 0,
  "new_adapted_count": 0,
  "strict_oracle_invocations": 0,
  "target_compiler_experiments": 0,
  "partial_puremethod_parity": true,
  "JVM_verified": false,
  "exhaustive": false,
  "runtime_equivalence": false,
  "whole_client_parity": false
}
```

Both selected saved ordinary candidate classes remain historical MISMATCH:
S retains the `equals` StackMapTable difference; C retains the scale-helper
and component-eligibility StackMapTable differences. Complete historical
selected result sets are archived and retained in compact readable reports.
Existing v4 adapted class proofs are not rerun or counted. The resolution
helper is excluded because no authentic saved source-derived candidate class
exists; no substitute/stub was created.

## Experiments and durable handoff

One helper-only compilation and one new interpreter measurement, both exit 0;
one independent saved-evidence check, exit 0. No old fixture/strict/compiler
experiment was replayed. Exact commands/exits are in `evidence/`; the sole
measurement is `evidence/run-01/`. Pre-measurement unavailable-tool discovery
is recorded in `evidence/authoring-incidents.json`.

Durable inputs: `inputs/target-inputs.zip`, `inputs/prior-reports.zip`, two exact
source snapshots and `inputs/provenance.json`. Durable measurement:
`evidence/run-01/{report,preflight,negative-controls,coverage}.json`, complete
JSONL in `comparisons.zip`, complete helper output in
`evidence-helper-classes.zip`, and all commands/logs/exits. Independent check:
`evidence/independent-check.json`. Archive/member hashes and final checks:
`evidence/durable-evidence.json`. No ignored build path is the sole copy.

Tool: `fabric-mod/tools/deobfuscation/PureHudMathParityV5.java`.
Tool SHA-256: `2fbe5061bd5ca9fe8c1a974163f550bfb0db10b22c94adffc86b102598dfdc7b`.
Report SHA-256: `76371e48a23e8b9def39fd286fb5e3e8631f5b4ed004b14b19770a6bebd00b1d`.
Independent-check SHA-256: `8bdaa31fb07a87d0e7eca2b3bfe9bd768c300c15a44d13eca97c2bb65fa48832`.

`protected-hashes.json` checks all **18 protected inputs unchanged** before,
after and at seal time, including original JAR and strict verifier. The
terminal `inventory.json` enumerates all durable owned artifacts except itself,
including this RESULT, the new tool and documentation. Its SHA-256 is printed
by `tools/Seal-Evidence.ps1` and supplied in the final coordinator handoff;
it cannot be embedded in an inventoried RESULT without a circular self-hash.

No Git, subagent, original/shared/old/sibling edits, downloads, target loading,
target execution, reflection, native/client calls or background writes.
