"""NEW metadata-only research analysis; never executes repository workflows.

Reads an explicit saved-JSON sample. No archives, class bytes, hashes, compiler,
oracle, historical fixtures, imports or joins are executed. Writes only here.
"""
import collections
import datetime as dt
import json
import math
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[3]
BASE = ROOT / "decompiled/roundtrip-candidates"
READS = []
STARTS = ("start", "started", "startedUtc", "startedAtUtc", "start_utc", "started_utc", "startUtc", "startedAt")
ENDS = ("end", "finished", "finishedUtc", "finishedAtUtc", "end_utc", "ended_utc", "finished_utc", "endUtc", "endedAtUtc", "endedAt")
EXITS = ("exit", "exit_code", "exitCode", "numericExit", "runnerExit")


def read(path):
    p = Path(path)
    if not p.is_absolute():
        p = ROOT / p
    READS.append(p.relative_to(ROOT).as_posix())
    return json.loads(p.read_text(encoding="utf-8-sig"))


def first(d, keys):
    return next((d[k] for k in keys if d.get(k) is not None), None)


def stamp(text):
    if not isinstance(text, str):
        return None
    try:
        value = dt.datetime.fromisoformat(text.replace("Z", "+00:00"))
        return value if value.utcoffset() is not None else None
    except ValueError:
        return None


def pathref(value):
    return value.get("path") if isinstance(value, dict) else value if isinstance(value, str) else None


def normalize(scope, source, pointer, item, enrich=False, layer="native"):
    data = dict(item)
    refs = []
    if enrich:
        for key in ("command", "result"):
            ref = pathref(item.get(key))
            if ref and ref.endswith(".json") and (ROOT / ref).is_file():
                loaded = read(ref)
                if isinstance(loaded, dict):
                    data = {**loaded, **data}
                    refs.append(ref)
    start, end = first(data, STARTS), first(data, ENDS)
    a, b = stamp(start), stamp(end)
    elapsed = (b - a).total_seconds() if a and b and b >= a else None
    argv = data.get("argv", data.get("arguments", data.get("args", [])))
    exe = pathref(data.get("executable"))
    if isinstance(argv, list) and argv and not exe and str(argv[0]).lower().endswith((".exe", "/java", "/javac")):
        exe = argv[0]
    label = first(data, ("label", "name", "id", "role", "kind")) or pointer
    searchable = " ".join(str(x) for x in [label, source, exe, *argv] if x is not None).lower()
    if layer == "wrapper":
        kind = "wrapper"
    elif exe and "javap" in exe.lower():
        kind = "disassembly"
    elif "-version" in argv or "--version" in argv:
        kind = "version"
    elif exe and "javac" in exe.lower():
        kind = "compiler_including_helpers"
    elif "recoveredclassverifier" in searchable:
        kind = "strict_oracle_including_preservation"
    elif "prunedeadframelocals" in searchable:
        kind = "frame_tool_including_snapshot"
    else:
        kind = "other"
    return {"scope": scope, "source": source, "pointer": pointer, "native_references_read": refs,
            "label": label, "layer": layer, "kind": kind, "executable": exe,
            "argv": argv, "start": start, "end": end, "elapsed_seconds": elapsed,
            "elapsed_basis": "saved_timezone_aware_timestamp_difference" if elapsed is not None else "unknown",
            "saved_elapsed_seconds": data.get("elapsedSeconds", data.get("elapsed_seconds")),
            "exit": first(data, EXITS), "signal": data.get("signal"), "error": data.get("error")}


def stats(rows):
    times = sorted(r["elapsed_seconds"] for r in rows if r["elapsed_seconds"] is not None)
    exits = collections.Counter(str(r["exit"]) if type(r["exit"]) is int else "unknown_or_nonnumeric" for r in rows)
    def quantile(q):
        return times[max(0, math.ceil(q * len(times)) - 1)] if times else None
    return {"rows": len(rows), "numeric_exit_distribution": dict(sorted(exits.items())),
            "timestamp_durations": len(times), "unknown_duration": len(rows) - len(times),
            "duration_seconds": {"sum_process_wall_seconds_not_makespan": round(sum(times), 6),
                "min": times[0] if times else None, "median_nearest_rank": quantile(.5),
                "p95_nearest_rank": quantile(.95), "max": times[-1] if times else None}}


def fact_family(fact):
    if "/Code/instruction/" in fact:
        return "Code/instruction"
    if "/Code/" in fact:
        return "Code/" + fact.split("/Code/", 1)[1]
    return fact.split("/")[-1]


def main():
    v7path = "decompiled/roundtrip-candidates/cycle-index-v7/native-command-records.json"
    v7 = read(v7path)["records"]
    representations = []
    groups = collections.defaultdict(list)
    for i, r in enumerate(v7):
        n = normalize(r["scope"], v7path, f"/records/{i}", {**r["native_record"], "argv": r.get("argv", [])})
        n["native_receipt"] = r["receipt"]
        representations.append(n)
        if n["start"]:
            groups[(n["scope"], n["start"], json.dumps(n["argv"], sort_keys=True))].append(i)
    overlap_groups = [ids for ids in groups.values() if len(ids) > 1]

    # Exactly one authoritative list selected per scope; NEVER concatenate the
    # same commands from command/result files, earlier inventories or wrappers.
    samples = [
        ("apollo-api-v8", "invocation-inventory.json", "commands", False),
        ("apollo-common-v8", "terminal-command-inventory.json", "completed_commands", False),
        ("apollo-runtime-v8", "invocation-inventory.json", "childInvocations", False),
        ("client-session-v8", "command-index.json", "nativeInvocations", False),
        ("client-values-v8", "invocation-inventory.json", "invocations", False),
        ("config-values-v8", "invocation-inventory.json", "commands", False),
        ("events-payload-v8", "invocations.json", "entries", True),
        ("hud-editor-v8", "native-invocations.json", "records", True),
        ("hud-modules-v8", "invocations.json", "commands", False),
        ("lifecycle-settings-v8", "commands-index.json", "commands", False),
        ("network-rules-v8", "invocation-inventory.json", "commands", False),
        ("render-math-v8", "all-measured-invocations.json", None, False),
        ("render-resource-v8", "command-index.json", "commands", True),
    ]
    rows, wrappers, sample_stats = [], [], []
    for scope, filename, key, enrich in samples:
        source = f"decompiled/roundtrip-candidates/{scope}/evidence/{filename}"
        obj = read(source)
        items = obj[key] if key else obj
        normalized = [normalize(scope, source, f"/{key}/{i}" if key else f"/{i}", item, enrich)
                      for i, item in enumerate(items)]
        # This is an executable-based subset, not a claim that every other
        # record is a wrapper. Node helpers may be pure metadata or orchestration.
        for row in normalized:
            exe = (row["executable"] or "").replace("\\", "/").split("/")[-1].lower()
            if exe in ("java.exe", "javac.exe", "javap.exe"):
                row["layer"] = "jdk_process"
                joined = " ".join(map(str, row["argv"]))
                if "CompilationNamespaceView" in joined and "build-view" in row["argv"]:
                    row["kind"] = "namespace_view_build"
            elif exe:
                row["layer"], row["kind"] = "wrapper_or_metadata_helper", "wrapper_or_metadata_helper"
            else:
                row["layer"], row["kind"] = "unclassified_inventory_entry", "unclassified_inventory_entry"
        rows.extend(normalized)
        sample_stats.append({"scope": scope, "source": source, "pointer": f"/{key}" if key else "",
                             **stats(normalized),
                             "by_kind": {k: stats([r for r in normalized if r["kind"] == k]) for k in sorted({r["kind"] for r in normalized})}})
        if scope == "client-session-v8":
            wrappers.extend(normalize(scope, source, f"/orchestrationInvocations/{i}", r, layer="wrapper")
                            for i, r in enumerate(obj["orchestrationInvocations"]))

    failures_path = "decompiled/roundtrip-candidates/cycle-index-v7/all-failed-selected-observations.json"
    failures = read(failures_path)["observations"]
    # This deduplicates failure CONTENT for clustering only, not executions.
    unique = {}
    for i, row in enumerate(failures):
        key = json.dumps({"scope": row["scope"], "result": row["result"], "errors": row["errors"],
                          "limits": row["limits"], "original_comparison": row["qualifies_main_original_comparison"]}, sort_keys=True)
        unique.setdefault(key, {"row": row, "pointers": []})["pointers"].append(f"/observations/{i}")
    facts, clusters, status = collections.Counter(), collections.defaultdict(list), collections.Counter()
    for value in unique.values():
        row = value["row"]
        if not row["qualifies_main_original_comparison"]:
            continue
        r = row["result"]
        status[r["status"]] += 1
        families = sorted({fact_family(d.get("fact", "unknown")) for d in r.get("differences", [])})
        for f in families:
            facts[f] += 1
        signature = "+".join(families) or r.get("reason", "unknown")
        clusters[signature].append({"scope": row["scope"], "entry": r.get("entry"), "status": r["status"],
                                   "reported_fact_differences": len(r.get("differences", [])),
                                   "evidence_pointers": value["pointers"], "report_location": row["report_location"],
                                   "result_pointer": row["result_pointer"],
                                   "contains_truncated_display": "[truncated]" in json.dumps(r)})
    compiler_path = "decompiled/roundtrip-candidates/cycle-index-v7/compiler-scopes.json"
    compiler = read(compiler_path)
    compilers = compiler["scopes"]
    report_groups = read("decompiled/roundtrip-candidates/cycle-index-v7/report-representation-audit.json")
    ledger_keys = collections.defaultdict(list)
    for i, r in enumerate(rows):
        if r["start"]:
            ledger_keys[(r["scope"], r["start"], json.dumps(r["argv"], sort_keys=True))].append(i)
    native_rows = [r for r in rows if r["layer"] == "jdk_process"]
    result = {
        "schema": "agent11-saved-metadata-analysis-v1", "measurement_kind": "analysis_of_cached_saved_observations",
        "new_client_compiler_oracle_transform_hash_import_join_invocations": 0,
        "v7_command_representations": {**stats(representations),
            "not_an_invocation_total": True, "narrative_RESULT_md_line37_count": 442,
            "actual_saved_records_array_count": len(v7), "narrative_disagrees_by": 442 - len(v7),
            "rows_with_start": sum(bool(r["start"]) for r in representations),
            "exact_scope_start_argv_groups": len(groups), "overlap_groups": len(overlap_groups),
            "overlap_rows": sum(map(len, overlap_groups)), "overlaps": overlap_groups,
            "grouping_is_an_overlap_audit_not_deduplicated_invocation_proof": True},
        "v7_compiler_scopes": {"source": compiler_path, "pointer": "/scopes", "count": len(compilers),
            "exits": dict(collections.Counter(str(c["saved_exit"]) for c in compilers)),
            "zero_output": sum(c["emitted_count"] == 0 for c in compilers),
            "failed_with_partial_output": sum(c["saved_exit"] != 0 and c["emitted_count"] > 0 for c in compilers),
            "carried_historical_scopes": sum(c["historical_carried_bytes_not_new_compile"] for c in compilers)},
        "v7_report_representations": {"groups": len(report_groups["groups"]),
            "representations": sum(len(g["representations"]) for g in report_groups["groups"]),
            "groups_with_gzip": report_groups["groups_with_gzip"]},
        "v8_sample": {"selection": "13 explicit lists; not a complete 15-scope process census",
            "excluded_scopes": ["input-controls-v8 (no consolidated invocation list selected)",
                                "verified-source-bundle-v8 (aggregate-only summary, excluded from timed sample)"],
            "all_selected_rows": stats(rows), "jdk_process_rows": stats(native_rows),
            "by_layer": {k: stats([r for r in rows if r["layer"] == k]) for k in sorted({r["layer"] for r in rows})},
            "exact_scope_start_argv_duplicate_groups": [v for v in ledger_keys.values() if len(v) > 1],
            "separately_accounted_client_session_wrappers": stats(wrappers),
            "scopes": sample_stats,
            "by_kind_jdk_only": {k: stats([r for r in native_rows if r["kind"] == k]) for k in sorted({r["kind"] for r in native_rows})},
            "slowest_ten_jdk_rows": sorted([r for r in native_rows if r["elapsed_seconds"] is not None], key=lambda r: -r["elapsed_seconds"])[:10]},
        "v7_failure_clusters": {"source": failures_path, "raw_represented_rows": len(failures),
            "distinct_content_observations_all_comparisons": len(unique),
            "distinct_content_main_original_status": dict(status), "fact_family_observations": dict(facts.most_common()),
            "clusters": [{"signature": k, "count": len(v), "observations": v} for k, v in sorted(clusters.items(), key=lambda kv: (-len(kv[1]), kv[0]))],
            "not_independent_trials_or_success_probabilities": True,
            "limits": "First-40 fact cap and truncated fact strings prevent exhaustive distance estimates; signatures are triage hints only."},
        "v7_representation_rows": representations, "v8_selected_rows": rows,
        "v8_separate_wrapper_rows": wrappers, "files_read": sorted(set(READS)),
        "limits": ["No current resource/CPU/RAM survey or peak process memory measurement.",
                   "Timestamp deltas are cached process wall durations, not fresh benchmark measurements.",
                   "Process-duration sums include concurrency; selected lists may contain wrappers and do not establish campaign makespan.",
                   "Exit zero is not accepted COMPLETE status; deliberate rejection controls can exit nonzero.",
                   "No new target workload run, no measured scheduler throughput or speedup.",
                   "Saved hashes are read as metadata only, never recomputed or freshly verified."]}
    out = HERE / "saved-command-analysis.json"
    out.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"output": out.relative_to(ROOT).as_posix(), "v7_representations": len(v7),
                      "v8_rows": len(rows), "v8_timed": stats(rows)["timestamp_durations"],
                      "failure_content_observations": len(unique), "new_client_work": 0}, indent=2))


if __name__ == "__main__":
    main()
