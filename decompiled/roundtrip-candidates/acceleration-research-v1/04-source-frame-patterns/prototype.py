"""Metadata-only research prototype. Never edits source or reads/executes classes.

Reads three existing JSON fact exports, runs NEW synthetic metadata controls,
and writes one report next to this script. A route is never compiler admission
or structural acceptance. No Java, historical script, oracle, or adapter runs.
"""
from __future__ import annotations

from collections import Counter
from hashlib import sha256
import json
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[3]
RC = "decompiled/roundtrip-candidates/"


def read_json(relative):
    raw = (ROOT / relative).read_bytes()
    return json.loads(raw.decode("utf-8-sig")), {
        "path": relative, "sha256": sha256(raw).hexdigest(), "bytes": len(raw)
    }


def valid_facts(facts):
    if not isinstance(facts, dict) or not facts:
        return False
    try:
        for key, value in facts.items():
            if not isinstance(key, str) or not isinstance(value, str):
                return False
            if "[truncated]" in value or "... [truncated" in value:
                return False
            json.loads(value)
        return True
    except (ValueError, TypeError):
        return False


def methods(facts):
    groups = {}
    for key, value in facts.items():
        if "/Code/instruction/" in key:
            method, ordinal = key.rsplit("/Code/instruction/", 1)
            if not ordinal.isdecimal():
                continue
            groups.setdefault(method, []).append((int(ordinal), json.loads(value)))
    result = {}
    for method, pairs in groups.items():
        pairs.sort()
        if [i for i, _ in pairs] == list(range(len(pairs))):
            result[method] = [value for _, value in pairs]
    return result


def narrow_witnesses(original, candidate):
    """Recognizes only two exact saved shapes; all source preconditions remain open."""
    result = []
    om, cm = methods(original), methods(candidate)
    throwable_cast = [192, [[7, [1, "java/lang/Throwable"]]]]
    for method in sorted(set(om) & set(cm)):
        a, b = om[method], cm[method]
        limits = method + "/Code/limits"
        handlers = method + "/Code/exception-table"
        if limits not in original or limits not in candidate:
            continue
        if original[limits] != candidate[limits]:
            continue
        if original.get(handlers) != "[]" or candidate.get(handlers) != "[]":
            continue
        if (len(a) == len(b) == 6 and a[0] == b[0]
                and a[0][0] in [25, 42, 43, 44, 45]
                and a[1:] == [[199, [["target", 4]]], [3, []], [172, []], [4, []], [172, []]]
                and b[1:] == [[198, [["target", 4]]], [4, []], [167, [["target", 5]]], [3, []], [172, []]]):
            result.append({"template": "S01", "method": method,
                           "witness": "isolated null test: explicit false/true returns versus materialized boolean"})
        removed = [i for i in range(1, len(a)) if a[i] == throwable_cast and a[i - 1] == [1, []]]
        if method.startswith('method/["<init>",') and len(removed) == 1:
            i = removed[0]
            if a[:i] + a[i + 1:] == b:
                result.append({"template": "S03", "method": method,
                               "original_instruction_ordinal": i,
                               "witness": "ACONST_NULL; CHECKCAST java/lang/Throwable; unchanged constructor tail"})
    return result


def classify(original, candidate, *, complete=False, blocker=None, adapter_rejection=None):
    base = {"automatic_rewrite": False, "compiler_admitted": False,
            "fresh_acceptance": False, "liveness_inferred": False}
    if adapter_rejection:
        return base | {"route": "BLOCKED_ADAPTER_REJECTION", "reason": adapter_rejection}
    if blocker:
        return base | {"route": "BLOCKED_LIVE_REFERENCE", "reason": blocker,
                       "blocker_is_curated_external_evidence": True}
    if not complete or not valid_facts(original) or not valid_facts(candidate):
        return base | {"route": "EVIDENCE_REQUIRED"}
    missing = object()
    changed = sorted(k for k in set(original) | set(candidate)
                     if original.get(k, missing) != candidate.get(k, missing))
    if not changed:
        return base | {"route": "METADATA_EQUAL_NO_FRESH_ACCEPTANCE", "difference_count": 0}
    if any("TypeAnnotations" in k or "Record" in k for k in changed):
        route = "UNSUPPORTED_METADATA_REVIEW"
    elif all(k.endswith("/Code/StackMapTable") for k in changed):
        route = "FRAME_LIVENESS_REVIEW"
    elif all(k in {"class/InnerClasses", "class/NestMembers"} for k in changed):
        route = "DECLARATION_ORDER_HANDOFF"
    else:
        route = "SOURCE_WITNESS_REVIEW"
    return base | {"route": route, "difference_count": len(changed),
                   "difference_keys": changed,
                   "narrow_witnesses": narrow_witnesses(original, candidate)}


def synthetic_controls():
    m = 'method/["p","(Ljava/lang/String;)Z"]'
    def facts(instructions):
        return {m + "/Code/limits": "[1,2]", m + "/Code/exception-table": "[]"} | {
            m + f"/Code/instruction/{i:05d}": json.dumps(v, separators=(",", ":"))
            for i, v in enumerate(instructions)}
    a = facts([[43, []], [199, [["target", 4]]], [3, []], [172, []], [4, []], [172, []]])
    b = facts([[43, []], [198, [["target", 4]]], [4, []], [167, [["target", 5]]], [3, []], [172, []]])
    rows = []
    def check(name, condition):
        if not condition:
            raise AssertionError(name)
        rows.append({"name": name, "passed": True})
    check("recognizes exact return-order witness", classify(a, b, complete=True)["narrow_witnesses"][0]["template"] == "S01")
    check("does not grant automatic rewrite", not classify(a, b, complete=True)["automatic_rewrite"])
    check("does not grant compiler admission", not classify(a, b, complete=True)["compiler_admitted"])
    check("equality is not fresh acceptance", not classify(a, a, complete=True)["fresh_acceptance"])
    check("unknown completeness fails closed", classify(a, b)["route"] == "EVIDENCE_REQUIRED")
    check("empty fact maps fail closed", classify({}, {}, complete=True)["route"] == "EVIDENCE_REQUIRED")
    check("non-string fact fails closed", classify({"x": []}, a, complete=True)["route"] == "EVIDENCE_REQUIRED")
    check("truncated fact fails closed", classify({"x": "... [truncated]"}, a, complete=True)["route"] == "EVIDENCE_REQUIRED")
    check("malformed JSON fact fails closed", classify({"x": "["}, a, complete=True)["route"] == "EVIDENCE_REQUIRED")
    altered = dict(b); altered[m + "/Code/instruction/00001"] = '[198,[["target",3]]]'
    check("wrong branch target rejects S01 witness", not classify(a, altered, complete=True)["narrow_witnesses"])
    altered = dict(b); altered[m + "/Code/limits"] = "[2,2]"
    check("changed limits reject narrow witness", not classify(a, altered, complete=True)["narrow_witnesses"])
    altered = dict(b); altered[m + "/Code/exception-table"] = "[[0,1,2,0]]"
    check("protected region rejects narrow witness", not classify(a, altered, complete=True)["narrow_witnesses"])
    altered = dict(b); altered[m + "/Code/instruction/00009"] = altered.pop(m + "/Code/instruction/00005")
    check("gapped ordinals reject narrow witness", not classify(a, altered, complete=True)["narrow_witnesses"])
    frames_a, frames_b = {m + "/Code/StackMapTable": "[]"}, {m + "/Code/StackMapTable": "[[0,4,[],[]]]"}
    check("frame-only facts require separate liveness", classify(frames_a, frames_b, complete=True)["route"] == "FRAME_LIVENESS_REVIEW")
    check("frame review does not infer liveness", not classify(frames_a, frames_b, complete=True)["liveness_inferred"])
    check("live blocker overrides frame route", classify(frames_a, frames_b, complete=True, blocker="curated live monitor")["route"] == "BLOCKED_LIVE_REFERENCE")
    check("adapter rejection cannot be bypassed", classify(a, a, complete=True, adapter_rejection="missing CONSTANT_Class")["route"] == "BLOCKED_ADAPTER_REJECTION")
    check("type annotation differences are separate", classify({"class/RuntimeInvisibleTypeAnnotations": "[]"}, {"class/RuntimeInvisibleTypeAnnotations": "[1]"}, complete=True)["route"] == "UNSUPPORTED_METADATA_REVIEW")
    check("declaration order is separate", classify({"class/NestMembers": "[]"}, {"class/NestMembers": '["X"]'}, complete=True)["route"] == "DECLARATION_ORDER_HANDOFF")
    ctor = 'method/["<init>","()V"]'
    call = [183, [[10, [7, [1, "fixture/E"]], [12, [1, "<init>"], [1, "(Ljava/lang/Throwable;)V"]]]]]
    def ctor_facts(instructions):
        return {ctor + "/Code/limits": "[2,1]", ctor + "/Code/exception-table": "[]"} | {
            ctor + f"/Code/instruction/{i:05d}": json.dumps(v, separators=(",", ":"))
            for i, v in enumerate(instructions)}
    ca = ctor_facts([[42, []], [1, []], [192, [[7, [1, "java/lang/Throwable"]]]], call, [177, []]])
    cb = ctor_facts([[42, []], [1, []], call, [177, []]])
    check("recognizes literal null Throwable cast", classify(ca, cb, complete=True)["narrow_witnesses"][0]["template"] == "S03")
    altered = dict(ca); altered[ctor + "/Code/instruction/00002"] = '[192,[[7,[1,"java/lang/Exception"]]]]'
    check("different cast target rejects S03", not classify(altered, cb, complete=True)["narrow_witnesses"])
    altered = dict(ca); altered[ctor + "/Code/instruction/00001"] = "[43,[]]"
    check("nonliteral null rejects S03", not classify(altered, cb, complete=True)["narrow_witnesses"])
    altered = dict(cb); altered[ctor + "/Code/instruction/00002"] = "[177,[]]"
    check("changed invocation tail rejects S03", not classify(ca, altered, complete=True)["narrow_witnesses"])
    altered = dict(cb); del altered[ctor + "/Code/limits"]
    check("missing limits reject S03", not classify(ca, altered, complete=True)["narrow_witnesses"])
    return rows


def main():
    controls = synthetic_controls()
    network, p1 = read_json(RC + "network-rules-v8/evidence/selected-full-facts.json")
    stages = {s["stage"]: s for s in network["stages"]}
    originals = {c["entry"]: c for c in stages["original"]["classes"]}
    observations = []
    for stage in ["trial-01-raw", "trial-02-raw", "trial-02-pruned"]:
        for ci, c in enumerate(stages[stage]["classes"]):
            original = originals[c["entry"]]
            observations.append({"stage": stage, "entry": c["entry"],
                                 "saved_candidate_sha256": c["sha256"],
                                 "source_metadata_path": p1["path"],
                                 "class_index_within_stage": ci,
                                 **classify(original["facts"], c["facts"], complete=True)})
    old, p2 = read_json(RC + "network-rules-v7/evidence/selected-full-facts.json")
    os = {s["stage"]: s for s in old["stages"]}
    monitor = next(c for c in os["trial-02-pruned"]["classes"] if "$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class" in c["entry"])
    original = next(c for c in os["original"]["classes"] if c["entry"] == monitor["entry"])
    blocked = {"entry": monitor["entry"], "source_metadata_path": p2["path"],
               **classify(original["facts"], monitor["facts"], complete=True,
                          blocker="network-rules-v7/RESULT.md:25,50: curated live AtomicReference/Object monitor")}
    events, p3 = read_json(RC + "events-payload-v8/evidence/03-frames-bytecode.json")
    event_rows = []
    for i, row in enumerate(events["results"]):
        sup = row["strictParserSupplement"]
        if sup["allDifferenceCount"]:
            event_rows.append({"entry": row["entry"], "json_pointer": f"/results/{i}/strictParserSupplement",
                               **classify(sup["originalFacts"], sup["candidateFacts"], complete=True)})
    report = {"schema": "source-frame-pattern-prototype-v1", "prototype_only": True,
              "inputs": [p1, p2, p3], "new_synthetic_controls": controls,
              "controls_passed": len(controls), "controls_failed": 0,
              "saved_network_observations": observations,
              "saved_network_route_counts": dict(Counter(r["route"] for r in observations)),
              "saved_live_monitor_blocker": blocked, "unaccepted_v8_event_failures": event_rows,
              "event_routes": dict(Counter(r["route"] for r in event_rows)),
              "target_compiles": 0, "oracle_runs": 0, "adapter_runs": 0,
              "historical_fixture_runs": 0, "class_loading": False,
              "new_accepted_classes": 0,
              "limitations": ["Only S01's six-instruction null test and S03's literal null Throwable cast have executable shape recognizers.",
                              "All other templates remain an evidence-backed design registry.",
                              "Frame-only does not establish deadness; live blocker input is curated, not inferred.",
                              "Saved facts are observations, never fresh verifier or runtime results."]}
    output = HERE / "prototype-results.json"
    output.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"output": str(output.relative_to(ROOT)), "controls_passed": len(controls),
                      "network_observations": len(observations),
                      "network_routes": report["saved_network_route_counts"],
                      "event_routes": report["event_routes"], "target_compiles": 0}))


if __name__ == "__main__":
    main()
