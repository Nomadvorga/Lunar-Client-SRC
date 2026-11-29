"""One compact-policy pass for each frozen coordinator handoff; never compiles targets."""
import argparse
import hashlib
import json
import shutil
import subprocess
import sys
import uuid
import zipfile
from datetime import datetime
from pathlib import Path

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
ACCEPTED = OWN / "evidence/agent2-cycle3-20261129-175547-085dba6e"
SOURCE = ROOT / "fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java"
ORACLE = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
ORIGINAL = ROOT / "lunar-original.jar"
HANDOFFS = [
    ("fps", "fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/names-run-01/renamed-classes",
     "4ca83306877fd809fe0db1fd5930c420672ca4792809d50e3a0a6c27fb0fd00d"),
    ("config", "fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/config-handoff/trial-01/renamed-classes",
     "fe2a4974285b8bbf46ba1c7ca8901f982d68199c8bb6dbe078ddd05e4ea1a722"),
]


def require(ok, message):
    if not ok:
        raise RuntimeError(message)


def sha(path):
    digest = hashlib.sha256()
    with Path(path).open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def read(path):
    return json.loads(Path(path).read_text(encoding="utf-8-sig"))


def write(path, value):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("x", encoding="utf-8", newline="\n") as stream:
        json.dump(value, stream, ensure_ascii=True, indent=2)
        stream.write("\n")


def hashes(paths):
    return {str(p): sha(p) for p in sorted(set(Path(p).resolve() for p in paths))}


def classes(directory):
    directory = Path(directory).resolve(strict=True)
    result = {}
    for path in sorted(directory.rglob("*")):
        require(not path.is_symlink(), "symlink handoff rejected")
        if path.is_dir():
            continue
        require(path.is_file() and path.suffix == ".class", "nonclass handoff input")
        result[path.relative_to(directory).as_posix()] = path
    require(result, "empty handoff")
    return result


def command(directory, label, args, allowed=(0,)):
    # Durable start record prevents an interrupted invocation being mistaken for an unstarted trial.
    write(directory / (label + ".command.json"), {"arguments": [str(a) for a in args], "timeout_seconds": 120})
    with (directory / (label + ".log")).open("xb") as log:
        try:
            completed = subprocess.run([str(a) for a in args], cwd=ROOT, stdout=log,
                                       stderr=subprocess.STDOUT, timeout=120, check=False)
            result = {"exit": completed.returncode, "timed_out": False}
        except subprocess.TimeoutExpired:
            result = {"exit": None, "timed_out": True}
    write(directory / (label + ".exit.json"), result)
    require(not result["timed_out"] and result["exit"] in allowed, "command failed: " + label)
    return result["exit"]


def strict(directory, label, java, oracle_classes, original, output):
    report = directory / (label + ".json")
    exit_code = command(directory, label, [java, "-Xmx768m", "-cp", oracle_classes,
        "RecoveredClassVerifier", "--original", original, "--recompiled", output,
        "--output", report], (0, 1))
    value = read(report)
    require(value["selected"] == 1 and value["unresolved"] == 0
            and value["original_missing"] == 0 and not value["errors"],
            "strict oracle incomplete: " + label)
    return exit_code, value


def audit(directory, label, java, oracle_classes, original, output):
    report = directory / (label + ".json")
    command(directory, label, [java, "-Xmx768m", "-cp", oracle_classes,
        "StackMapFrameAudit", "--original", original, "--recompiled", output,
        "--output", report])
    value = read(report)
    require(value["summary"]["unavailable_or_unaligned_units"] == 0, "unaligned frame audit")
    return value


def trial(directory, label, input_dir, expected, java, runtime, oracle_classes):
    directory.mkdir()
    files = classes(input_dir)
    require(len(files) == 1, "coordinator handoff must select its sole class")
    entry, input_file = next(iter(files.items()))
    require(sha(input_file) == expected, "coordinator frozen SHA differs: " + label)
    manifest = directory / "input.tsv"
    manifest.write_text("# prune-dead-frame-locals-input-v1\n" + expected + "\t" + entry + "\n", encoding="utf-8")
    output = directory / "pruned"
    value = {"input": str(input_dir), "entry": entry, "input_sha256": expected,
             "encoding_policy": "uniform-compact-v1", "tool_invocations": 1,
             "plain_javac_match": False, "source_identity_proven": False,
             "runtime_equivalence_proven": False, "upstream_name_restoration_repeated": False}
    try:
        command(directory, "prune", [java, "-Xmx768m", "-cp", runtime, "PruneDeadFrameLocals",
            "--input", input_dir, "--expect-input", manifest, "--source", SOURCE,
            "--encoding", "compact", "--output", output, "--report", directory / "pruning.json"])
        pruning = read(directory / "pruning.json")
        require(pruning["protected_inputs_unchanged"] and len(pruning["classes"]) == 1, "pruning guard failed")
        item = pruning["classes"][0]
        require(item["entry"] == entry and item["input_sha256"] == expected
                and item["only_stackmap_attribute_bytes_and_lengths_changed"] and item["idempotent"],
                "pruning preservation metadata differs")
        require(set(classes(output)) == set(files), "output member set differs")
        value["pruned_sha256"] = sha(output / entry)
        require(value["pruned_sha256"] == item["output_sha256"], "published output hash differs")
        value["changed_frames"] = item["changed_frames"]
        value["pruned_slots"] = item["pruned_slots"]
        write(directory / "pruned-checkpoint.json", value)
        raw_jar = directory / "candidate-raw.jar"
        with zipfile.ZipFile(raw_jar, "x", compression=zipfile.ZIP_STORED) as archive:
            info = zipfile.ZipInfo(entry, date_time=(1980, 1, 1, 0, 0, 0))
            archive.writestr(info, input_file.read_bytes())
        _, raw = strict(directory, "raw-to-pruned", java, oracle_classes, raw_jar, output)
        require(raw["original_only_count"] == 0 and all(
            row["status"] in ("MATCH", "MISMATCH") and all(
                d["fact"].endswith("/StackMapTable") for d in row["differences"])
            for row in raw["results"]), "nonframe preservation difference")
        raw_audit = audit(directory, "raw-frame-audit", java, oracle_classes, raw_jar, output)
        require(raw_audit["summary"]["stack_different_frame_pairs"] == 0
                and raw_audit["summary"]["missing_frame_positions"] == 0,
                "operand stacks or frame positions changed")
        value["raw_to_pruned_only_stackmap_facts"] = True
        write(directory / "preservation-checkpoint.json", value)
        exit_code, original = strict(directory, "original-to-pruned", java, oracle_classes, ORIGINAL, output)
        original_audit = audit(directory, "original-frame-audit", java, oracle_classes, ORIGINAL, output)
        value.update(selected=original["selected"], matched=original["matched"],
                     mismatched=original["mismatched"], unresolved=original["unresolved"],
                     original_missing=original["original_missing"], original_oracle_exit=exit_code,
                     all_selected_results=original["results"], raw_to_pruned_frame_audit=raw_audit["summary"],
                     original_to_pruned_frame_audit=original_audit["summary"],
                     all_expanded_residual_frames=[
                         {"entry": c["entry"], "name": m["name"], "descriptor": m["descriptor"],
                          "status": m["status"], "frame_differences": m.get("frame_differences", [])}
                         for c in original_audit["classes"] for m in c.get("methods", [])
                         if m["status"] not in ("NO_CODE", "EXPANDED_EQUAL_SAME_ENCODING", "EXPANDED_EQUAL_REINDEXED_ENCODING")])
        value["status"] = ("POSTBUILD_ADAPTED_PIPELINE_MATCH" if exit_code == 0 and original["selected_scope_matches"]
                           else "FIDELITY_FAILED")
        require(sha(input_file) == expected and sha(output / entry) == value["pruned_sha256"], "gate inputs changed")
    except Exception as error:
        value.update(status="REJECTED_OR_INCOMPLETE", error=str(error))
    write(directory / "result.json", value)
    return value


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--tool-classes", type=Path, required=True)
    parser.add_argument("--safety-report", type=Path, required=True)
    parser.add_argument("--f3-pruning-report", type=Path, required=True)
    args = parser.parse_args()
    require(Path.cwd().resolve() == ROOT, "run from workspace root")
    prior = read(ACCEPTED / "summary.json")
    safety = read(args.safety_report)
    require(safety["status"] == "SELF_TEST_PASSED" and safety["passed"] == 39
            and safety["source_sha256"] == sha(SOURCE), "current F3 safety controls are not accepted")
    f3 = read(args.f3_pruning_report)
    require(f3["status"] == "PRUNED_PENDING_EXTERNAL_STRICT_GATE" and f3["protected_inputs_unchanged"]
            and f3["source_sha256"] == sha(SOURCE), "current F3 pruning is not accepted")
    require({c["entry"]: c["output_sha256"] for c in f3["classes"]}
            == {c["entry"]: c["output_sha256"] for c in prior["selected_hashes"]}, "current F3 bytes differ from strict proof")
    require({c["entry"]: c["input_sha256"] for c in f3["classes"]}
            == {c["entry"]: c["input_sha256"] for c in prior["selected_hashes"]}, "current F3 raw inputs differ from strict proof")
    for item in f3["classes"]:
        require(sha(Path(f3["output"]) / item["entry"]) == item["output_sha256"], "current F3 published bytes changed")
    f3_before_path = args.f3_pruning_report.parent / "protected-before.json"
    f3_before = read(f3_before_path)
    f3_after = hashes(Path(p) for p in f3_before)
    require(f3_before == f3_after, "F3 resumption protected inputs changed")
    java = Path(safety["java_home"]) / "bin/java.exe"
    require(sha(ORIGINAL) == prior["original_jar_sha256"] and sha(ORACLE) == prior["oracle_sha256"], "original/oracle drift")
    deps_root = ROOT / "decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies"
    deps = [deps_root / name for name in ("asm-9.8.jar", "asm-tree-9.8.jar", "asm-commons-9.8.jar")]
    deps.append(Path.home() / ".gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar")
    tool_classes = args.tool_classes.resolve(strict=True)
    oracle_classes = Path(prior["build"]) / "oracle-classes"
    prior_artifacts = {item["path"]: item["sha256"] for item in read(ACCEPTED / "build-artifact-sha256.json")}
    for path in oracle_classes.rglob("*.class"):
        require(str(path) in prior_artifacts and sha(path) == prior_artifacts[str(path)], "compiled strict oracle changed")
    import os
    runtime = os.pathsep.join(str(p) for p in [tool_classes] + deps)
    run_id = "handoffs-" + datetime.now().strftime("%Y%m%d-%H%M%S") + "-" + uuid.uuid4().hex[:8]
    build = ROOT / "fabric-mod/build/deobfuscation/frame-liveness/handoffs" / run_id
    build.mkdir(parents=True, exist_ok=False)
    write(build / "f3-resumption-proof.json", {
        "status": "STRUCTURAL_MATCH_POSTBUILD_ONLY", "source_sha256": sha(SOURCE),
        "synthetic_passed": safety["passed"], "strict_proof_mode": "CARRIED_FORWARD_BYTE_IDENTICAL_INPUTS",
        "strict_oracle_reexecuted": False, "selected": 5, "matched": 5, "mismatched": 0,
        "unresolved": 0, "original_missing": 0, "source_report": str(args.f3_pruning_report),
        "completed_strict_proof": str(ACCEPTED / "summary.json"),
        "selected_hashes": f3["classes"], "protected_before": f3_before, "protected_after": f3_after,
        "protected_inputs_unchanged": True,
        "plain_javac_match": False, "source_identity_proven": False, "runtime_equivalence_proven": False,
    })
    protected = [SOURCE, ORACLE, ORIGINAL, java, Path(__file__), args.safety_report, args.f3_pruning_report]
    protected += deps + list(tool_classes.rglob("*.class")) + list(oracle_classes.rglob("*.class"))
    protected += list((ROOT / "fabric-mod/tools/deobfuscation").glob("*"))
    for _, directory, _ in HANDOFFS:
        protected += list(classes(ROOT / directory).values())
    protected = [p for p in protected if Path(p).is_file()]
    before = hashes(protected)
    write(build / "protected-before.json", before)
    summary = {"schema": "frame-liveness-coordinator-handoffs-v1", "run": run_id, "build": str(build),
               "encoding_policy": "uniform-compact-v1", "policy_count": 1,
               "source_sha256": sha(SOURCE), "tool_classes": str(tool_classes),
               "oracle_source_sha256": sha(ORACLE), "oracle_classes": str(oracle_classes),
               "original_jar_sha256": sha(ORIGINAL), "asm_dependencies_sha256": hashes(deps),
               "prior_f3_strict_proof": str(ACCEPTED / "summary.json"), "current_safety_report": str(args.safety_report),
               "original_frames_or_code_used_to_choose_output": False, "original_bytes_copied": False,
               "candidate_compilation_or_name_restoration_repeated": False, "plain_ledger_modified": False,
               "target_client_loading_or_execution": False, "plain_javac_match": False,
               "source_identity_proven": False, "runtime_equivalence_proven": False, "results": []}
    try:
        for label, input_dir, expected in HANDOFFS:
            print(label + ": one compact-policy invocation", flush=True)
            summary["results"].append(trial(build / label, label, ROOT / input_dir, expected,
                                            java, runtime, oracle_classes))
        summary["status"] = ("ALL_POSTBUILD_ADAPTED_PIPELINE_MATCH" if all(
            row["status"] == "POSTBUILD_ADAPTED_PIPELINE_MATCH" for row in summary["results"])
            else "HANDOFF_NEGATIVE_OR_INCOMPLETE_PROOF")
    finally:
        after = hashes(protected)
        write(build / "protected-after.json", after)
        summary["protected_inputs_unchanged"] = before == after
        summary["protected_changes"] = [p for p in before if before[p] != after.get(p)]
        if before != after:
            summary["status"] = "PROTECTED_INPUT_CHANGED"
        write(build / "summary.json", summary)
        evidence = OWN / "evidence/handoffs" / run_id
        evidence.mkdir(parents=True, exist_ok=False)
        for p in build.rglob("*"):
            if p.is_file() and p.suffix in (".json", ".log", ".tsv"):
                target = evidence / p.relative_to(build)
                target.parent.mkdir(parents=True, exist_ok=True)
                shutil.copyfile(p, target)
        write(evidence / "build-artifact-sha256.json", hashes(p for p in build.rglob("*") if p.is_file()))
        print(summary["status"] + ": " + str(evidence), flush=True)
    return 0 if summary["status"] == "ALL_POSTBUILD_ADAPTED_PIPELINE_MATCH" else 1


if __name__ == "__main__":
    sys.exit(main())
