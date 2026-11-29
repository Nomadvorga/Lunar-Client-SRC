# Agent 14 — independent adversarial planner tests

Completed 190 NEW portable synthetic JSON fixtures, an independently implemented
metadata-only prototype, an independent graph-property tester, a fixture envelope
schema, and content-bound evidence. Final result: **1810/1810
checks passed; zero failed**, on Python 3.14.5, in 0.402043
seconds. This measured duration describes only this small prototype test run.
The coordinator's implementation was **not** tested. Accepted class delta: **0**.

## Actual measurements

| Check group | Passed | Failed |
| --- | ---: | ---: |
| Hand-authored fixture expectations | 190 | 0 |
| All 512 directed three-vertex graphs, two checks each | 1024 | 0 |
| Input immutability and no acceptance/execution | 380 | 0 |
| Key order, semantic array order and distributed report order | 216 | 0 |
| Total | 1810 | 0 |

Evidence: `test-results.json#/checks`, `#/passed`, `#/failed`, `#/by_kind`,
`#/elapsed_seconds`, `#/records`. The full record includes expected and actual
outputs and exact case JSON pointers. The corpus SHA-256 is
`3b892d7bca2aaf6cfdad0696232a6b31756f6044b335b231167fc504b617a94c`. `result.json#/artifacts` binds every evidence/source file
by SHA-256 and byte count.

| Fixture category | Cases |
| --- | ---: |
| boundaries | 7 |
| cache | 31 |
| compile-promotion | 15 |
| compression | 22 |
| controls | 5 |
| dependencies | 19 |
| identity-policy | 9 |
| nests | 11 |
| ownership-hashes | 12 |
| parser | 28 |
| paths | 26 |
| report-completeness | 5 |

Expected decisions: 115 REJECTED,
25 BLOCKED, 50 READY_REVIEW.
READY_REVIEW only creates review groups: every output explicitly preserves
`accepted: false` and `commands: []`.

## Adversarial findings in this independent prototype

The expanded corpus caught **12 failing fixture cases / 16
failed checks** before hardening. The failures were reserved/normalized Windows
paths and aliases, ZIP NUL-name normalization and polyglot data, invalid Unicode
handling, and a nest host claiming membership in another nest. These are observed
prototype defects, **not** findings about the coordinator or existing recovery
tools. Hardening changed only this child prototype; expected fixture decisions
were not weakened to make it pass.

| Case | Expected decision / reason | Fixture evidence |
| --- | --- | --- |
| `source-path-com9` | `REJECTED` / `UNSAFE_PATH` | `fixtures/cases.json#/cases/170` |
| `source-path-lpt9` | `REJECTED` / `UNSAFE_PATH` | `fixtures/cases.json#/cases/171` |
| `source-path-device-with-space` | `REJECTED` / `UNSAFE_PATH` | `fixtures/cases.json#/cases/172` |
| `source-path-non-nfc` | `REJECTED` / `UNSAFE_PATH` | `fixtures/cases.json#/cases/173` |
| `source-alias-windows-case-collision` | `REJECTED` / `SOURCE_ALIAS_CONFLICT` | `fixtures/cases.json#/cases/174` |
| `json-escaped-lone-surrogate` | `REJECTED` / `INVALID_UNICODE` | `fixtures/cases.json#/cases/175` |
| `document-lone-surrogate-path` | `REJECTED` / `INVALID_UNICODE` | `fixtures/cases.json#/cases/176` |
| `zip-nul-name-normalization` | `REJECTED` / `UNSAFE_PATH` | `fixtures/cases.json#/cases/177` |
| `zip-polyglot-prefix` | `REJECTED` / `ZIP_LAYOUT` | `fixtures/cases.json#/cases/178` |
| `zip-trailing-data` | `REJECTED` / `ZIP_LAYOUT` | `fixtures/cases.json#/cases/179` |
| `nest-host-is-also-nest-member` | `REJECTED` / `NEST_CONFLICT` | `fixtures/cases.json#/cases/180` |
| `cache-malformed-unicode-payload` | `READY_REVIEW` / `` | `fixtures/cases.json#/cases/181` |

`test-results-adversarial-before-fixes.json#/records` preserves actual failures;
`reference_planner_before_fixes.snapshot.txt` preserves the exact new prototype
source behind that run. Its SHA-256 matches the before-run source hash, which the
finalizer checks. `result.json#/prototype_findings` maps each failure to its exact
before-run record and fixture pointer. The final run uses the same corpus SHA-256.
During corpus expansion, the harness itself initially failed to snapshot a lone
surrogate; it was corrected to use ASCII-escaped snapshots before the recorded
before/after comparison. No planner pass is claimed for that aborted harness run.

## Ranked integration actions

1. **P0: Preserve and test raw wire failures first.** Bound bytes, expanded data,
   ratio, report/row/owner/edge counts and JSON depth before trusting metadata.
   Duplicate keys, nonfinite JSON, truncation, caps, oracle/policy identity and
   compressed archive structure must survive into explicit decisions.
2. **P0: Plan complete source and explicit nest closures.** Include transitive
   prerequisites; propagate blocked/failed/excluded parents through cycles.
   Complete cycles form one review group behind all external prerequisites.
   An isolated MATCH cannot promote an incomplete source or selected subset.
3. **P0: Preserve compile identity and failure scope.** A successful unit in a
   mixed job, a stale-source unit, or MATCH rows beside failed compilation must
   not become review eligibility for that owner under this conservative contract.
4. **P0: Treat cache values as untrusted hints.** Require every key dimension and
   committed consistent generations/digest; ignore stale, torn or unsafe data.
   Recompute the closure even for a matching cache entry with a forged plan.
5. **P1: Add an explicit coordinator adapter and run these expectations against
   the actual implementation.** Actual parallel-writer/atomic-cache IO tests
   belong in a separately authorized integration scope.

Exact case evidence for every action: `result.json#/ranked_actions`.

## Artifacts and reproduction

- `fixtures/cases.json`: portable corpus; expected outputs hand-authored without
  importing a planner. Real deterministic gzip/ZIP bytes are embedded as base64.
- `corpus.schema.json`: fixture envelope schema. No external JSON Schema validator
  was run; the Python runner validates its relevant envelope invariants itself.
- `CONTRACT.md`: explicit synthetic wire/identity/closure/cache policy and limits.
- `build_corpus.py`: deterministic fixture construction using the standard library.
- `reference_planner.py`: independent in-memory classifier/planner prototype.
- `run_suite.py`: compares complete outputs; checks all 512 three-vertex directed
  graphs using an independent Boolean transitive-closure matrix.
- `test-results.json`, before-fix evidence and snapshot: actual new local results.
- `finalize_results.py`: verifies final source/corpus/evidence hashes, then writes
  `RESULT.md` and `result.json`.

Actual successful final commands, run from this child directory:

```text
py -3.14 -B build_corpus.py
py -3.14 -B run_suite.py
py -3.14 -B finalize_results.py
```

Portable equivalents replace `py -3.14` with an installed Python 3 executable.
The plain `python` command was observed to resolve to the Microsoft Store alias;
`py --list` confirmed the existing Python 3.14.5 installation. No install
or download was performed. The duplicate ZIP member warning is intentional.
For the preserved failing run, the actual command was
`py -3.14 -B run_suite.py --output test-results-adversarial-before-fixes.json`.
Do not overwrite that evidence with a later passing subject.

## Boundaries and limitations

Only `14-planner-adversarial-tests/` was written. Shared scope authority:
`../README.md:7-32`; source/nest closure and selected-scope caution:
`../README.md:23-26,46-48`. No Git, delegation, historical fixture or entrypoint,
compiler, oracle, target/native class, transformation, service endpoint, or
external dependency was executed. No shared tools or frozen verifier policy were
changed. All reports, paths, hashes, compile IDs and MATCH claims are invented.

The coordinator's schema and code need a reviewed adapter; the current green
result only establishes the independent prototype's behavior under this corpus.
Atomic whole-request planning, conservative portable path/identity rules and SCC
review grouping are explicit proposed policy choices. Cache races are modeled
states, not real concurrent writers; no filesystem rename/locking/durability was
tested. ZIP/gzip bombs are harmless bounded 20/70 KB analogues, not production
load measurements. Lexical paths do not establish filesystem containment or
symlink safety. Authenticity of saved MATCH metadata, Unicode class-name coverage,
arbitrary graph sizes, runtime parity and full-client builds remain unproven.
No accepted gain, speedup or readiness estimate follows from these tests.
