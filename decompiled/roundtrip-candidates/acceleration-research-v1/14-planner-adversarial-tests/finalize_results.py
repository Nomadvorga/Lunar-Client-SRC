"""Summarize actual local synthetic results and bind evidence by content hashes."""

import hashlib
import json
from pathlib import Path


ROOT = Path(__file__).resolve().parent
PREFIX = "decompiled/roundtrip-candidates/acceleration-research-v1/14-planner-adversarial-tests/"


def load(name):
    return json.loads((ROOT / name).read_text(encoding="utf-8"))


def checksum(name):
    return hashlib.sha256((ROOT / name).read_bytes()).hexdigest()


def main():
    corpus = load("fixtures/cases.json")
    run = load("test-results.json")
    before = load("test-results-adversarial-before-fixes.json")
    assert run["corpus_sha256"] == before["corpus_sha256"] == checksum("fixtures/cases.json")
    assert run["failed"] == 0 and run["checks"] == len(run["records"])
    assert all(record["passed"] for record in run["records"])
    for name, expected in run["source_sha256"].items():
        assert checksum(name) == expected, (name, "changed after measured run")
    assert checksum("reference_planner_before_fixes.snapshot.txt") == before["source_sha256"]["reference_planner.py"]
    lookup = {case["id"]: index for index, case in enumerate(corpus["cases"])}
    failures = [{"case_id": item["id"], "expected": item["expected"], "actual": item["actual"],
                 "fixture": PREFIX + "fixtures/cases.json#/cases/" + str(lookup[item["id"]]),
                 "before_record": PREFIX + "test-results-adversarial-before-fixes.json#/records/" + str(index)}
                for index, item in enumerate(before["records"])
                if item["kind"] == "fixture" and not item["passed"]]

    decisions = {}
    for case in corpus["cases"]:
        decision = case["expected"]["decision"]
        decisions[decision] = decisions.get(decision, 0) + 1

    ranked = [
        {"priority": "P0", "action": "Adapt raw-wire classifier cases before decoding or normalizing away invalid evidence.",
         "evidence": ["json-duplicate-key", "gzip-expanded-bomb", "zip-nul-name-normalization", "oracle-wrong-sha256", "capped-report"]},
        {"priority": "P0", "action": "Require complete source/nest and transitive dependency closure; emit complete SCC review groups only.",
         "evidence": ["missing-nested-row", "excluded-parent-no-optional-subset", "transitive-failed-parent", "failed-cycle-peer-blocks-all"]},
        {"priority": "P0", "action": "Preserve report-level compile failure and mixed-unit status before considering any saved MATCH row.",
         "evidence": ["mixed-job-successful-unit-not-promoted", "compile-unit-failed-with-match-row", "match-child-failed-compiled-parent"]},
        {"priority": "P0", "action": "Bind every cache dimension, ignore raced or malformed cache states, and recompute eligibility.",
         "evidence": ["cache-omits-policy_sha256", "cache-generation-race", "cache-forged-plan-recomputed", "cache-hit-cannot-resurrect-compile-failure"]},
        {"priority": "P1", "action": "Run the same expectations against the coordinator through a separately reviewed adapter; add real atomic-cache IO tests only in its authorized integration scope.",
         "evidence": ["cache-uncommitted", "cache-payload-digest-mismatch", "cache-command-injection"]},
    ]
    for action in ranked:
        action["evidence"] = [{"case_id": name, "reference": PREFIX + "fixtures/cases.json#/cases/" + str(lookup[name])}
                              for name in action["evidence"]]

    artifact_names = ["CONTRACT.md", "corpus.schema.json", "fixtures/cases.json", "build_corpus.py",
                      "reference_planner.py", "reference_planner_before_fixes.snapshot.txt", "run_suite.py",
                      "finalize_results.py", "test-results-adversarial-before-fixes.json", "test-results.json"]
    artifacts = {name: {"path": PREFIX + name, "sha256": checksum(name), "bytes": (ROOT / name).stat().st_size}
                 for name in artifact_names}
    result = {
        "format": "acceleration-research-agent14-result/1", "date": "2026-11-30",
        "agent": 14, "assigned_agents_total": 15, "status": "complete-independent-synthetic-prototype",
        "title": "Adversarial saved-report classifier and dependency-closed planner corpus",
        "scope": PREFIX, "synthetic_only": True, "accepted_class_delta": 0,
        "coordinator_implementation_tested": False,
        "observed_results": {
            "fixture_cases": len(corpus["cases"]), "expected_decisions": decisions,
            "fixture_categories": run["fixture_categories"], "checks": run["checks"],
            "passed": run["passed"], "failed": run["failed"], "by_kind": run["by_kind"],
            "elapsed_seconds": run["elapsed_seconds"], "python": run["python"],
            "graph_space": "All 512 directed three-vertex graphs, including self edges; ready closure/SCC/order and poisoned-parent propagation checked for each.",
            "before_hardening": {"fixture_cases": before["fixture_cases"], "failed_fixture_cases": len(failures),
                                 "failed_total_checks": before["failed"], "passed_total_checks": before["passed"],
                                 "evidence": PREFIX + "test-results-adversarial-before-fixes.json"}},
        "prototype_findings": failures,
        "ranked_actions": ranked,
        "commands_actually_run": [
            {"command": "python -B build_corpus.py", "exit_code": 1,
             "note": "Microsoft Store alias; no fixture build occurred."},
            {"command": "py --list", "exit_code": 0,
             "note": "Confirmed existing installed interpreters; no install or download."},
            {"command": "py -3.14 -B build_corpus.py", "exit_code": 0,
             "note": "Generated the final 190 NEW deterministic portable JSON cases; expected duplicate-ZIP-name warning."},
            {"command": "py -3.14 -B run_suite.py --output test-results-adversarial-before-fixes.json", "exit_code": 1,
             "note": "Recorded 12 failing fixture cases and 16 failing checks against the preserved first prototype."},
            {"command": "py -3.14 -B run_suite.py", "exit_code": 0,
             "note": "Final hardened independent prototype; no coordinator code imported."},
            {"command": "py -3.14 -B finalize_results.py", "exit_code": 0,
             "note": "Writes this summary only after validating run/source/corpus hashes and all passing records."}],
        "portable_reproduction": ["python -B build_corpus.py", "python -B run_suite.py", "python -B finalize_results.py"],
        "integration_boundaries": [
            "Only this numbered child directory is written; no Git or delegation.",
            "Only README.md was read for shared scope; no historical fixtures, entrypoints or target classes were executed.",
            "No compiler, oracle, transformation, target/native client, service endpoint or external dependency was run.",
            "All fixture hashes/paths/invocations and results are synthetic metadata; accepted=false and commands=[] are enforced.",
            "Neither the frozen verifier nor shared integration code was modified."],
        "limitations": [
            "The coordinator's wire schema and code were not inspected or tested. An explicit adapter and direct run remain necessary.",
            "The synthetic contract chooses atomic requests, exact identity matching, conservative portable paths and SCC review grouping; integration policy must align explicitly.",
            "All expected fixture decisions are hand-authored; the independent prototype is not an oracle for real verifier truth or source authenticity.",
            "Concurrency cases model interrupted/raced cache states. No actual parallel writers, filesystem locking, atomic rename or durability were tested.",
            "Compression bombs are bounded 20/70 KB analogues under small budgets; resource results are not production-scale performance or security certification.",
            "Lexical path checks cannot establish filesystem containment, symlink safety or every platform alias rule.",
            "No recovered classes, accepted gains, runtime parity, full-client build result or speedup is claimed.",
            "The finalizer verifies final evidence hashes; preserved pre-fix artifacts record the earlier prototype separately."],
        "artifacts": artifacts,
        "authoritative_scope_reference": "decompiled/roundtrip-candidates/acceleration-research-v1/README.md:7-32",
    }
    (ROOT / "result.json").write_text(json.dumps(result, indent=2, ensure_ascii=True) + "\n", encoding="utf-8")

    rows = "\n".join("| " + category + " | " + str(count) + " |"
                     for category, count in sorted(run["fixture_categories"].items()))
    defect_rows = "\n".join("| `" + item["case_id"] + "` | `" + item["expected"]["decision"] + "` / `" +
                            ", ".join(item["expected"]["reasons"]) + "` | `" + item["fixture"].split(PREFIX)[1] + "` |"
                            for item in failures)
    markdown = f"""# Agent 14 — independent adversarial planner tests

Completed 190 NEW portable synthetic JSON fixtures, an independently implemented
metadata-only prototype, an independent graph-property tester, a fixture envelope
schema, and content-bound evidence. Final result: **{run['passed']}/{run['checks']}
checks passed; zero failed**, on Python {run['python']}, in {run['elapsed_seconds']}
seconds. This measured duration describes only this small prototype test run.
The coordinator's implementation was **not** tested. Accepted class delta: **0**.

## Actual measurements

| Check group | Passed | Failed |
| --- | ---: | ---: |
| Hand-authored fixture expectations | {run['by_kind']['fixture']['passed']} | 0 |
| All 512 directed three-vertex graphs, two checks each | 1024 | 0 |
| Input immutability and no acceptance/execution | 380 | 0 |
| Key order, semantic array order and distributed report order | 216 | 0 |
| Total | {run['checks']} | 0 |

Evidence: `test-results.json#/checks`, `#/passed`, `#/failed`, `#/by_kind`,
`#/elapsed_seconds`, `#/records`. The full record includes expected and actual
outputs and exact case JSON pointers. The corpus SHA-256 is
`{run['corpus_sha256']}`. `result.json#/artifacts` binds every evidence/source file
by SHA-256 and byte count.

| Fixture category | Cases |
| --- | ---: |
{rows}

Expected decisions: {decisions.get('REJECTED', 0)} REJECTED,
{decisions.get('BLOCKED', 0)} BLOCKED, {decisions.get('READY_REVIEW', 0)} READY_REVIEW.
READY_REVIEW only creates review groups: every output explicitly preserves
`accepted: false` and `commands: []`.

## Adversarial findings in this independent prototype

The expanded corpus caught **{len(failures)} failing fixture cases / {before['failed']}
failed checks** before hardening. The failures were reserved/normalized Windows
paths and aliases, ZIP NUL-name normalization and polyglot data, invalid Unicode
handling, and a nest host claiming membership in another nest. These are observed
prototype defects, **not** findings about the coordinator or existing recovery
tools. Hardening changed only this child prototype; expected fixture decisions
were not weakened to make it pass.

| Case | Expected decision / reason | Fixture evidence |
| --- | --- | --- |
{defect_rows}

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
`py --list` confirmed the existing Python {run['python']} installation. No install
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
"""
    (ROOT / "RESULT.md").write_text(markdown, encoding="utf-8")
    print(json.dumps({"status": "complete", "fixtures": len(corpus["cases"]),
                      "checks": run["checks"], "passed": run["passed"], "failed": run["failed"],
                      "before_fix_failed_fixtures": len(failures),
                      "written": ["RESULT.md", "result.json"]}, sort_keys=True))


if __name__ == "__main__":
    main()
