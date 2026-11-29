"""Read-only evidence/reference checks; writes only validation.json beside this file."""
from hashlib import sha256
import json
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[3]


def load(path):
    return json.loads(path.read_text(encoding="utf-8-sig"))


def pointer(value, path):
    for token in path.split("/")[1:]:
        token = token.replace("~1", "/").replace("~0", "~")
        value = value[int(token)] if isinstance(value, list) else value[token]
    return value


def main():
    result = load(HERE / "result.json")
    prototype = load(HERE / "prototype-results.json")
    checks = []
    def check(name, condition):
        if not condition:
            raise AssertionError(name)
        checks.append({"name": name, "passed": True})
    ids = {e["id"] for e in result["evidence"]}
    check("eight distinct registry entries", len({t["id"] for t in result["registry"]["templates"]}) == 8)
    for item in result["registry"]["templates"]:
        check(item["id"] + " complete fields and resolved evidence",
              bool(item["preconditions"] and item["instruction_witnesses"]
                   and item["risk"] and item["tests_before_hypothesis"])
              and set(item["evidence"]) <= ids)
    for e in result["evidence"]:
        for key, ranges in [("path", "lines"), ("supporting_path", "supporting_lines"), ("source_path", "source_lines")]:
            if key not in e:
                continue
            p = ROOT / e[key]
            check(e["id"] + " existing " + key, p.is_file())
            if ranges in e:
                count = len(p.read_text(encoding="utf-8-sig").splitlines())
                check(e["id"] + " in-bounds " + ranges, all(1 <= start <= end <= count for start, end in e[ranges]))
        if "json_pointers" in e:
            p = ROOT / (e["supporting_path"] if e["id"] == "E8" else e["path"])
            obj = load(p)
            for ptr in e["json_pointers"]:
                pointer(obj, ptr)
            check(e["id"] + " all JSON pointers resolve", True)
    for pin in prototype["inputs"]:
        raw = (ROOT / pin["path"]).read_bytes()
        check("input hash remains " + pin["path"], sha256(raw).hexdigest() == pin["sha256"] and len(raw) == pin["bytes"])
    check("24 new controls passed", prototype["controls_passed"] == 24 and len(prototype["new_synthetic_controls"]) == 24 and all(t["passed"] for t in prototype["new_synthetic_controls"]))
    rows = prototype["saved_network_observations"]
    check("21 saved network observations", len(rows) == 21)
    witnesses = [w for r in rows for w in r.get("narrow_witnesses", [])]
    check("one S01 and two S03 saved witnesses", sorted(w["template"] for w in witnesses) == ["S01", "S03", "S03"])
    check("all routes deny automatic rewrite and admission", all(not r["automatic_rewrite"] and not r["compiler_admitted"] and not r["fresh_acceptance"] for r in rows + prototype["unaccepted_v8_event_failures"]))
    check("prototype counts match result", prototype["saved_network_route_counts"] == result["prototype"]["saved_network_routes"] and prototype["event_routes"] == result["prototype"]["saved_event_routes"])
    events = load(ROOT / "decompiled/roundtrip-candidates/events-payload-v8/evidence/03-frames-bytecode.json")
    row = events["results"][3]
    ds = row["strictParserSupplement"]["allDifferences"]
    check("entity-search exact entry", row["entry"] == result["top_unaccepted_candidate"]["entry"])
    check("entity-search seven instruction plus one frame facts", len(ds) == 8 and sum("/instruction/" in d["fact"] for d in ds) == 7 and sum(d["fact"].endswith("/StackMapTable") for d in ds) == 1)
    changed = [m for m in row["physicalMethodComparison"] if m["instructionDifferences"]]
    check("entity-search equal34 counts do not imply equal instructions", len(changed) == 1 and changed[0]["originalInstructionCount"] == changed[0]["candidateInstructionCount"] == 34)
    check("no new target acceptance", result["accounting"]["new_accepted_classes"] == prototype["new_accepted_classes"] == 0)
    report = {"schema": "source-frame-research-validation-v1", "checks_passed": len(checks),
              "checks_failed": 0, "checks": checks, "target_compiles": 0,
              "oracle_runs": 0, "adapter_runs": 0, "historical_fixture_runs": 0}
    (HERE / "validation.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"checks_passed": len(checks), "checks_failed": 0, "target_compiles": 0}))


if __name__ == "__main__":
    main()
