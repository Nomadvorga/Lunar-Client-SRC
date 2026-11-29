"""Run only this directory's new synthetic metadata corpus and bounded graph checks."""

import argparse
import copy
import hashlib
import json
from pathlib import Path
import platform
import random
import time

import build_corpus as factory
import reference_planner as subject


ROOT = Path(__file__).resolve().parent


def canonical(value):
    # Snapshot even deliberately invalid Unicode without letting the harness crash.
    return json.dumps(value, sort_keys=True, separators=(",", ":"), ensure_ascii=True).encode("utf-8")


def reverse_keys(value):
    if type(value) is dict:
        return {key: reverse_keys(value[key]) for key in reversed(list(value))}
    if type(value) is list:
        return [reverse_keys(item) for item in value]
    return value


def graph_closure(graph):
    # A Boolean adjacency matrix is independent of the prototype's graph traversal.
    names = sorted(graph)
    reach = [[i == j or names[j] in graph[names[i]] for j in range(len(names))]
             for i in range(len(names))]
    for k in range(len(names)):
        for i in range(len(names)):
            for j in range(len(names)):
                reach[i][j] = reach[i][j] or (reach[i][k] and reach[k][j])
    return names, reach


def assert_ready_plan(graph, actual):
    names, reach = graph_closure(graph)
    root = names.index("pkg/A")
    needed = {name for j, name in enumerate(names) if reach[root][j]}
    assert actual["decision"] == "READY_REVIEW", actual
    assert actual["accepted"] is False and actual["commands"] == [], actual
    assert actual["reasons"] == [] and actual["blocked_owners"] == [], actual
    flattened = [name for group in actual["plan_groups"] for name in group]
    assert len(flattened) == len(set(flattened)) and set(flattened) == needed, actual
    positions = {name: i for i, group in enumerate(actual["plan_groups"]) for name in group}
    for group in actual["plan_groups"]:
        assert group == sorted(group), actual
    for left in needed:
        for right in needed:
            mutual = reach[names.index(left)][names.index(right)] and reach[names.index(right)][names.index(left)]
            assert (positions[left] == positions[right]) == mutual, actual
        for dependency in graph[left]:
            assert positions[dependency] <= positions[left], actual


def run():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output", default="test-results.json",
                        help="A filename directly inside this child directory only.")
    args = parser.parse_args()
    if Path(args.output).name != args.output or args.output in (".", ".."):
        parser.error("--output must be a filename inside this child directory")
    started = time.perf_counter()
    corpus_path = ROOT / "fixtures" / "cases.json"
    fixture_bytes = corpus_path.read_bytes()
    corpus = json.loads(fixture_bytes)
    records = []
    categories = {}

    def record(name, group, expected, actual, evidence, failure=None):
        passed = expected == actual and failure is None
        records.append({"id": name, "kind": group, "passed": passed,
                        "expected": expected, "actual": actual, "evidence": evidence,
                        **({"exception": failure} if failure else {})})

    def call(case):
        try:
            return subject.plan(case), None
        except Exception as error:
            return {"unexpected_exception": type(error).__name__}, str(error)

    assert corpus["format"] == "planner-adversarial-corpus/1" and corpus["synthetic"] is True
    assert len({case["id"] for case in corpus["cases"]}) == len(corpus["cases"])
    for index, fixture in enumerate(corpus["cases"]):
        case = fixture["input"]
        before = canonical(case)
        actual, failure = call(case)
        pointer = "fixtures/cases.json#/cases/" + str(index)
        record(fixture["id"], "fixture", fixture["expected"], actual, pointer, failure)
        categories[fixture["category"]] = categories.get(fixture["category"], 0) + 1
        actual_second, second_failure = call(reverse_keys(copy.deepcopy(case)))
        record(fixture["id"] + ":key-order", "metamorphic", actual, actual_second,
               pointer, second_failure)
        record(fixture["id"] + ":input-immutable", "invariant", True,
               canonical(case) == before, pointer)
        record(fixture["id"] + ":no-accept-or-execute", "invariant", True,
               actual.get("accepted") is False and actual.get("commands") == [] and
               actual.get("decision") in {"READY_REVIEW", "BLOCKED", "REJECTED"}, pointer)

    base_doc = factory.document({"pkg/A": ["pkg/B", "pkg/C"], "pkg/B": ["pkg/D"],
                                 "pkg/C": ["pkg/D"], "pkg/D": []})
    wanted = factory.expected(groups=[["pkg/D"], ["pkg/B"], ["pkg/C"], ["pkg/A"]])
    for seed in range(24):
        generator = random.Random(seed)
        doc = copy.deepcopy(base_doc)
        for key in ("sources", "results"):
            generator.shuffle(doc[key])
        generator.shuffle(doc["compile"]["units"])
        generator.shuffle(doc["scope"]["selected"])
        for source in doc["sources"]:
            generator.shuffle(source["dependencies"])
        actual, failure = call(factory.incoming(doc))
        record("semantic-array-permutation-" + str(seed), "metamorphic", wanted, actual,
               "run_suite.py#semantic-array-permutations", failure)

    # All 2^9 directed graphs on three vertices, including self edges and all cycles.
    names = ["pkg/A", "pkg/B", "pkg/C"]
    for mask in range(1 << 9):
        graph = {name: [names[j] for j in range(3) if mask & (1 << (i * 3 + j))]
                 for i, name in enumerate(names)}
        doc = factory.document(graph)
        case = factory.incoming(doc)
        actual, failure = call(case)
        try:
            assert_ready_plan(graph, actual)
            valid = True
        except (AssertionError, KeyError, TypeError):
            valid = False
        record("graph-" + str(mask) + ":closure-scc-order", "graph-property", True, valid,
               "run_suite.py#all-three-vertex-graphs", failure)

        ordered, reach = graph_closure(graph)
        root = ordered.index("pkg/A")
        needed = {name for j, name in enumerate(ordered) if reach[root][j]}
        poisoned = max(needed)
        doc["results"][ordered.index(poisoned)]["status"] = "ERROR"
        blocked = {name for name in needed if reach[ordered.index(name)][ordered.index(poisoned)]}
        reasons = ["NON_MATCH"]
        if any(dependency in blocked for name in needed for dependency in graph[name]):
            reasons.append("DEPENDENCY_BLOCKED")
        wanted = factory.expected("BLOCKED", reasons, blocked=blocked)
        actual, failure = call(case)
        record("graph-" + str(mask) + ":failed-parent-propagation", "graph-property", wanted,
               actual, "run_suite.py#all-three-vertex-graphs", failure)

    # Reports may be distributed across files without depending on arrival order.
    doc_a = factory.document({"pkg/A": ["pkg/B"]})
    doc_b = factory.document({"pkg/B": []})
    doc_b["report_id"] = "synthetic-report-B"
    case = factory.incoming(doc_a)
    case["reports"].append({"encoding": "json", "document": doc_b})
    wanted = factory.expected(groups=[["pkg/B"], ["pkg/A"]])
    for index in range(2):
        actual, failure = call(case)
        record("distributed-report-order-" + str(index), "metamorphic", wanted, actual,
               "run_suite.py#distributed-reports", failure)
        case["reports"].reverse()

    failures = [record for record in records if not record["passed"]]
    by_kind = {}
    for item in records:
        counts = by_kind.setdefault(item["kind"], {"total": 0, "passed": 0, "failed": 0})
        counts["total"] += 1
        counts["passed" if item["passed"] else "failed"] += 1
    result = {"format": "planner-adversarial-run/1", "synthetic_only": True,
              "subject": "reference_planner.py (independent prototype, not coordinator code)",
              "python": platform.python_version(), "fixture_cases": len(corpus["cases"]),
              "checks": len(records), "passed": len(records) - len(failures),
              "failed": len(failures), "elapsed_seconds": round(time.perf_counter() - started, 6),
              "by_kind": by_kind, "fixture_categories": categories,
              "corpus_sha256": hashlib.sha256(fixture_bytes).hexdigest(),
              "source_sha256": {filename: hashlib.sha256((ROOT / filename).read_bytes()).hexdigest()
                                for filename in ("reference_planner.py", "build_corpus.py", "run_suite.py")},
              "records": records}
    (ROOT / args.output).write_text(json.dumps(result, indent=2, ensure_ascii=True) + "\n", encoding="utf-8")
    print(json.dumps({key: value for key, value in result.items() if key != "records"}, sort_keys=True))
    if failures:
        print(json.dumps({"first_failures": failures[:8]}, indent=2))
    return 1 if failures else 0


if __name__ == "__main__":
    raise SystemExit(run())
