"""Consolidate existing results, hash protected files, and archive owned builds.

This script performs file reads, hashing, ZIP readback, and task-owned writes.
It does not run compilers, verifiers, target code, git mutations, or downloads.
"""
from __future__ import annotations

import collections
import datetime
import hashlib
import json
import pathlib
import re
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch"
EV = OWN / "evidence"
JAR = ROOT / "lunar-original.jar"
CURRENT = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
HISTORICAL = ROOT / "decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java"
PINS = {
    JAR: "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441",
    CURRENT: "89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87",
    HISTORICAL: "cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991",
}
RUNS = {
    "direction-module": "vineflower-closure-trials-02/direction-module-vineflower-02-result.json",
    "direction-normal-renderer": "normal-vineflower-repaired-run.json",
    "direction-legacy-renderer": "legacy-vineflower-run.json",
    "direction-compass-renderer": "vineflower-closure-trials-02/direction-compass-vineflower-02-result.json",
    "direction-point-helper": "direction-point-vineflower-run.json",
    "fps-helper": "vineflower-closure-trials-03/fps-helper-vineflower-03-result.json",
    "coordinates-formatter": "vineflower-closure-trials-02/coordinates-formatter-vineflower-02-result.json",
    "crosshair-texture-helper": "crosshair-retry-03.json",
    "crosshair-child-renderer": "vineflower-closure-trials-03/crosshair-child-vineflower-03-result.json",
    "armor-module": "vineflower-closure-trials-03/armor-module-vineflower-03-result.json",
}
BLOCKERS = {
    "direction-module": "Two illegal instance field declarations in the malformed nested record; javac emitted no candidate classes.",
    "direction-normal-renderer": "Bootstrap, instructions, stack maps and method-code facts differ; both strict reports retain the first 40 differing facts.",
    "direction-legacy-renderer": "A single StackMapTable fact differs in the renderer method with descriptor ending FFD)V; both unchanged verifiers reject it.",
    "direction-compass-renderer": "Two illegal instance field declarations in the malformed point record; javac emitted no candidate classes.",
    "direction-point-helper": "The decompiler emitted record() plus instance fields and a noncanonical constructor; javac rejected the two instance fields.",
    "fps-helper": "Twelve compiler diagnostics: package/class collision plus incompatible recovered type identities. Earlier CFR output has two strict UNRESOLVED type-annotation cases, five absent type-use annotations and a frame difference.",
    "coordinates-formatter": "Compilation succeeded with local dependencies and lookup exclusions; 39 retained differing facts include bootstrap, instructions, stack maps and exception-table facts.",
    "crosshair-texture-helper": "Compilation succeeded with genuine local Netty/JOML jars and lookup exclusions; both reports retain the first 40 differing facts including bootstrap, instructions and stack maps.",
    "crosshair-child-renderer": "Seventeen compiler diagnostics include unresolved nested types, method override/generic return conflicts and an Object.getId() lookup; no candidate classes emitted.",
    "armor-module": "Forty-one compiler diagnostics include namespace collisions and unresolved types. Earlier CFR output compiled a complete three-class closure but all three mismatch before and after type restoration.",
}
PROTECTED_TREES = [
    ROOT / "fabric-mod/src",
    ROOT / "fabric-mod/docs",
    ROOT / "fabric-mod/tools",
    ROOT / "fabric-mod/build/libs",
    ROOT / "decompiled/roundtrip-candidates/coordinator-admissions-v10",
]
HASHES: dict[pathlib.Path, str] = {}


def load(path: pathlib.Path) -> object:
    return json.loads(path.read_text(encoding="utf-8-sig"))


def save(path: pathlib.Path, value: object) -> None:
    assert path.is_relative_to(OWN), path
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2) + "\n", encoding="utf-8")
    HASHES.pop(path.resolve(), None)


def sha(path: pathlib.Path) -> str:
    resolved = path.resolve()
    if resolved not in HASHES:
        h = hashlib.sha256()
        with path.open("rb") as stream:
            for block in iter(lambda: stream.read(1024 * 1024), b""):
                h.update(block)
        HASHES[resolved] = h.hexdigest()
    return HASHES[resolved]


def rel(path: pathlib.Path) -> str:
    resolved = path.resolve()
    return resolved.relative_to(ROOT).as_posix() if resolved.is_relative_to(ROOT) else resolved.as_posix()


def record(path: pathlib.Path) -> dict:
    return {"path": rel(path), "bytes": path.stat().st_size, "sha256": sha(path)}


def resolve(value: str) -> pathlib.Path:
    path = pathlib.Path(value)
    return path if path.is_absolute() else ROOT / path


def validate(reference: dict) -> dict:
    path = resolve(reference["path"])
    actual = record(path)
    assert actual["sha256"] == reference["sha256"], (reference, actual)
    if "bytes" in reference:
        assert actual["bytes"] == reference["bytes"], (reference, actual)
    return actual


def protected_paths() -> list[pathlib.Path]:
    files = {path.resolve() for tree in PROTECTED_TREES if tree.exists() for path in tree.rglob("*") if path.is_file()}
    files.update(path.resolve() for path in [ROOT / "README.md", JAR, HISTORICAL] if path.is_file())
    screen = load(EV / "closure-screen.json")
    files.update(resolve(row["path"]).resolve() for row in screen["pinned_inputs"])
    return sorted(files)


def capture() -> None:
    path = EV / "finalization-protected-before.json"
    if path.exists():
        raise FileExistsError(path)
    files = protected_paths()
    save(path, {
        "schema": "hud-finalization-protected-snapshot-v1",
        "capturedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat(),
        "timing": "After candidate trials; before evidence consolidation, build archiving and final inventory sealing. Not a before-first-read or before-compilation claim.",
        "roots": [rel(tree) for tree in PROTECTED_TREES],
        "files": [record(path) for path in files],
    })
    print(json.dumps({"captured": rel(path), "files": len(files)}))


def verify_protected() -> dict:
    snapshot = EV / "finalization-protected-before.json"
    before = load(snapshot)
    expected = {row["path"]: row for row in before["files"]}
    actual = {rel(path): record(path) for path in protected_paths()}
    changed = [key for key in expected.keys() & actual.keys() if expected[key] != actual[key]]
    added = sorted(actual.keys() - expected.keys())
    missing = sorted(expected.keys() - actual.keys())
    result = {
        "schema": "hud-finalization-protected-comparison-v1",
        "before": record(snapshot),
        "timing": before["timing"],
        "filesChecked": len(expected),
        "changed": sorted(changed), "added": added, "missing": missing,
        "unchanged": not changed and not added and not missing,
        "after": [actual[key] for key in sorted(actual)],
    }
    save(EV / "finalization-protected-after.json", result)
    assert result["unchanged"], "protected workspace files changed during finalization; inspect the comparison"
    return record(EV / "finalization-protected-after.json")


def later_admissions(screen: dict) -> dict:
    observation = {"frozenBaseline": screen["admission_head"], "frozenCounts": screen["counts"], "laterHeads": []}
    previous = screen["admission_head"]
    for path in sorted((ROOT / "decompiled/roundtrip-candidates/coordinator-admissions-v10").glob("admissions-*.json")):
        number = int(path.stem.split("-")[1])
        if number <= 20:
            continue
        data = load(path)
        assert data["previous"]["sha256"] == previous["sha256"]
        contribution = validate(data["contribution"])
        values = load(resolve(contribution["path"]))
        rows = next(values[key] for key in ("classes", "entries", "accepted", "rows") if isinstance(values.get(key), list))
        entries = {row["entry"] if isinstance(row, dict) else row for row in rows}
        assert len(entries) == data["contribution"]["new_ordinary"] + data["contribution"]["new_adapted"]
        head = record(path)
        observation["laterHeads"].append({
            "head": head, "counts": data["current"], "contribution": contribution,
            "candidateOverlap": [{"label": row["label"], "overlap": sorted(set(row["original_closure"]) & entries)} for row in screen["candidate_closures"]],
            "writtenByThisBatch": False,
        })
        previous = head
    observation["qualification"] = "Later shared coordinator heads are observed read-only. This batch's recorded admission screen remains pinned to admissions-020; later head counts are not attributed to this batch."
    save(EV / "later-admission-observation.json", observation)
    return observation


def strict_result(verifier: dict, original_entries: dict[str, dict], emitted: list[dict], expected: list[str]) -> dict:
    source = validate(verifier["source"])
    assert source["sha256"] in (PINS[CURRENT], PINS[HISTORICAL])
    assert verifier["javac"]["exitCode"] == 0
    report_ref = validate(verifier["report"])
    report = load(resolve(report_ref["path"]))
    summary = {key: report[key] for key in ("selected", "matched", "mismatched", "unresolved", "original_missing", "errors")}
    assert summary == verifier["summary"]
    assert summary == {"selected": 1, "matched": 0, "mismatched": 1, "unresolved": 0, "original_missing": 0, "errors": []}
    assert verifier["compare"]["exitCode"] == 1
    assert sorted(row["entry"] for row in report["results"]) == expected
    rows = []
    for row in report["results"]:
        assert row["original_sha256"] == original_entries[row["entry"]]["sha256"]
        assert row["recompiled_sha256"] == emitted[0]["sha256"]
        facts = [item["fact"] for item in row["differences"]]
        rows.append({**{key: row[key] for key in ("entry", "status", "original_sha256", "recompiled_sha256", "reason")},
                     "retainedDifferenceCount": len(facts), "differenceListMayBeTruncated": len(facts) == 40,
                     "retainedDifferenceFacts": facts})
    return {"source": source, "report": report_ref, "summary": summary, "results": rows}


def build_snapshot() -> dict:
    paths = sorted(path for path in BUILD.rglob("*") if path.is_file())
    expected = [{"entry": path.relative_to(BUILD).as_posix(), **record(path)} for path in paths]
    snapshot = OWN / "artifacts/build-snapshot.zip"
    snapshot.parent.mkdir(parents=True, exist_ok=True)
    if not snapshot.exists():
        with zipfile.ZipFile(snapshot, "x", compression=zipfile.ZIP_DEFLATED, compresslevel=6) as archive:
            for path, row in zip(paths, expected):
                info = zipfile.ZipInfo(row["entry"], date_time=(1980, 1, 1, 0, 0, 0))
                info.compress_type = zipfile.ZIP_DEFLATED
                info.external_attr = 0o100644 << 16
                archive.writestr(info, path.read_bytes())
    with zipfile.ZipFile(snapshot) as archive:
        assert archive.namelist() == [row["entry"] for row in expected]
        assert len(archive.namelist()) == len(set(archive.namelist()))
        for row in expected:
            data = archive.read(row["entry"])
            assert len(data) == row["bytes"] and hashlib.sha256(data).hexdigest() == row["sha256"]
    result = {"schema": "hud-build-snapshot-inventory-v1", "archive": record(snapshot), "buildRoot": rel(BUILD),
              "fileCount": len(expected), "readbackVerified": True, "zipTimestampsNormalized": True, "files": expected,
              "qualification": "Includes rejected candidates and compiler/verifier tools; this is an evidence archive, not a recovered or admitted payload."}
    save(EV / "build-snapshot-inventory.json", result)
    return {"archive": result["archive"], "inventory": record(EV / "build-snapshot-inventory.json"), "files": len(expected), "readbackVerified": True}


def historical_evidence() -> list[dict]:
    base = ROOT / "decompiled/agent45-wave2"
    specs = [
        ("fps-helper", base / "01-fps-recovery/result.json", "663-identity admissions-016 baseline; two UNRESOLVED RuntimeInvisibleTypeAnnotations selections, five absent type-use annotations and one stack-map difference."),
        ("coordinates-formatter-and-numeric-helper", base / "02-coordinates-recovery/result.json", "663-identity admissions-016 baseline; numeric helper matched after frame adaptation and is now already admitted at frozen head020. Formatter had six compile diagnostics and no emitted class."),
        ("armor-module", base / "05-armor-recovery/result.json", "663-identity admissions-016 baseline; complete three-class emission, three strict mismatches both raw and after type restoration."),
        ("direction-simple-renderer", base / "04-direction-recovery/result.json", "Historical SIMPLE recovery is reused only as prior evidence; the current frozen-head020 screen excludes its already-admitted identity."),
        ("crosshair-static-flow", base / "16-crosshair-flow/result.json", "Static flow evidence only; no source compilation or strict recovery result is inferred."),
    ]
    collected = []
    for label, path, qualification in specs:
        data = load(path)
        references: dict[str, dict] = {}

        def walk(node: object) -> None:
            if isinstance(node, dict):
                if isinstance(node.get("path"), str) and isinstance(node.get("sha256"), str):
                    target = resolve(node["path"])
                    if target.is_file():
                        references[rel(target)] = validate(node)
                for child in node.values():
                    walk(child)
            elif isinstance(node, list):
                for child in node:
                    walk(child)

        walk(data)
        collected.append({"label": label, "result": record(path), "report": record(path.parent / "REPORT.md"),
                          "status": data.get("status"), "qualification": qualification,
                          "verifiedReferencedArtifacts": [references[key] for key in sorted(references)]})
    save(EV / "historical-evidence-index.json", {"schema": "hud-historical-evidence-index-v1", "sources": collected})
    return collected


def consolidate() -> None:
    screen = load(EV / "closure-screen.json")
    assert screen["counts"] == {"ordinary": 336, "adapted": 346, "union": 682}
    for path, pin in PINS.items():
        assert sha(path) == pin, path
    for reference in screen["pinned_inputs"] + [screen["admission_head"], screen["original_jar"]]:
        validate(reference)
    observation = later_admissions(screen)
    historical_evidence()
    candidates = []
    entry_owners: dict[str, list[str]] = collections.defaultdict(list)
    with zipfile.ZipFile(JAR) as archive:
        names = {name for name in archive.namelist() if name.endswith(".class")}
        assert len(names) == screen["original_class_entries"] == 17432
        for candidate in screen["candidate_closures"]:
            label, owner = candidate["label"], candidate["owner"]
            closure = sorted(name for name in names if name == owner + ".class" or name.startswith(owner + "$"))
            assert closure == candidate["original_closure"]
            originals = []
            for entry in closure:
                data = archive.read(entry)
                originals.append({"entry": entry, "bytes": len(data), "sha256": hashlib.sha256(data).hexdigest(), "major": int.from_bytes(data[6:8], "big")})
                entry_owners[entry].append(label)
            row = {"label": label, "owner": owner, "originalClosure": originals,
                   "admittedOverlap": candidate["admitted_overlap"], "selected": False,
                   "admitted": False, "integrated": False, "verifiers": {}}
            if candidate["source"]:
                row["navigationSource"] = validate(candidate["source"])
            if candidate["admitted_overlap"]:
                assert candidate["admitted_overlap"] == closure
                row.update(status="EXCLUDED_ADMITTED_OVERLAP", blocker="Already admitted at frozen admissions-020; no new recovery counted.")
            else:
                run_path = EV / RUNS[label]
                run = load(run_path)
                assert run.get("owner", run.get("candidate")) == owner
                source = validate(run["source"])
                emitted = [validate(reference) for reference in run["emitted"]]
                class_entries = [str(pathlib.PurePosixPath(item["path"]).as_posix().split("/classes/", 1)[1]) for item in emitted]
                complete = sorted(class_entries) == closure
                stderr = validate(run["compile"]["stderr"])
                stderr_text = resolve(stderr["path"]).read_text(encoding="utf-8", errors="replace")
                diagnostics = re.findall(r"\.java:(\d+): error: (.+)", stderr_text)
                row.update({"run": record(run_path), "source": source, "emitted": emitted, "completeClosureEmitted": complete,
                            "compile": {"exitCode": run["compile"]["exitCode"], "stdout": validate(run["compile"]["stdout"]), "stderr": stderr,
                                        "diagnosticCount": len(diagnostics), "diagnostics": [{"line": int(line), "message": message} for line, message in diagnostics]},
                            "blocker": BLOCKERS[label]})
                if run["compile"]["exitCode"] == 0:
                    assert complete and len(closure) == 1
                    assert set(run["verifiers"]) == {"current", "historical"}
                    original_map = {item["entry"]: item for item in originals}
                    row["verifiers"] = {key: strict_result(value, original_map, emitted, closure) for key, value in run["verifiers"].items()}
                    row["status"] = "STRICT_MISMATCH"
                else:
                    assert not emitted and not run.get("verifiers")
                    row["status"] = "COMPILE_FAILED"
            candidates.append(row)
    overlap = [{"entry": entry, "candidateLabels": labels} for entry, labels in sorted(entry_owners.items()) if len(labels) > 1]
    status_counts = dict(collections.Counter(row["status"] for row in candidates))
    closure_inventory = {
        "schema": "agent45-wave3-hud-recovery-inventory-v1", "screen": record(EV / "closure-screen.json"),
        "originalJar": record(JAR), "frozenAdmissionBaseline": screen["admission_head"], "frozenCounts": screen["counts"],
        "candidateOwners": len(candidates), "closureMembershipCount": sum(len(row["originalClosure"]) for row in candidates),
        "distinctOriginalEntries": len(entry_owners), "candidateOverlap": overlap, "statusCounts": status_counts,
        "selectedOwners": [], "selectedEntries": [], "selectedClosuresDisjoint": True,
        "qualification": "The point helper overlaps its compass owner closure and is an alternative candidate, never an additional identity to count. The selected set is empty.",
        "candidates": candidates,
    }
    assert closure_inventory["closureMembershipCount"] == 22 and len(entry_owners) == 21
    assert status_counts == {"EXCLUDED_ADMITTED_OVERLAP": 2, "COMPILE_FAILED": 6, "STRICT_MISMATCH": 4}
    save(OWN / "recovery-inventory.json", closure_inventory)
    rejected_launches = sorted((EV / "vineflower-closure-trials/commands").glob("*-02-compile.stderr.log"))
    assert len(rejected_launches) == 3
    for path in rejected_launches:
        assert "unsupported compiler option: -XDdeduplicateLambdas=false" in path.read_text()
    save(EV / "superseded-trials.json", {
        "schema": "hud-superseded-trials-v1",
        "unsupportedOptionLaunches": [{"stderr": record(path), "classification": "HARNESS_OPTION_REJECTED_BEFORE_SOURCE_COMPILATION"} for path in rejected_launches],
        "qualification": "These three launch failures are retained but are not source compiler diagnostics; trials-02 removed the unsupported worker option. No shared tool was modified.",
    })
    tool_inputs = []
    for version in ("17.0.19", "21.0.11"):
        jdk = pathlib.Path(f"C:/Program Files/Eclipse Adoptium/jdk-{version}.10-hotspot")
        for name in ("release", "bin/java.exe", "bin/javac.exe", "bin/javap.exe", "lib/modules", "lib/ct.sym"):
            tool_inputs.append(record(jdk / name))
    tool_inputs += [record(path) for path in [CURRENT, HISTORICAL, ROOT / "fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java", ROOT / "decompiled/tools/vineflower/vineflower-1.12.0.jar"]]
    save(EV / "final-tool-inputs.json", {"schema": "hud-final-tool-inputs-v1", "timing": "Endpoint rehash after trials; not a retrospective pre-execution snapshot.", "files": tool_inputs})
    artifact = build_snapshot()
    protected = verify_protected()
    result = load(OWN / "result.json")
    result["admissionHead"]["qualification"] = "Frozen evaluation baseline, not a claim that no later shared coordinator head exists."
    result["observedLaterAdmissions"] = {"evidence": record(EV / "later-admission-observation.json"), "heads": [{"head": row["head"], "counts": row["counts"], "candidateOverlapCount": sum(len(item["overlap"]) for item in row["candidateOverlap"]), "writtenByThisBatch": False} for row in observation["laterHeads"]]}
    result["scope"]["screenedOriginalClosureEntries"] = closure_inventory["closureMembershipCount"]
    result["scope"]["screenedDistinctOriginalEntries"] = closure_inventory["distinctOriginalEntries"]
    result["scope"]["candidateClosureOverlapPairs"] = len(overlap)
    result["scope"]["compileFailedOwners"] = 6
    result["scope"]["strictMismatchedOwners"] = 4
    result["scope"]["currentStrictInvocationsForLatestCandidates"] = 4
    result["scope"]["historicalStrictInvocationsForLatestCandidates"] = 4
    result["scope"]["unadmittedSingletonCandidates"] = 5
    result["candidateOutcomes"] = [{"label": row["label"], "owner": row["owner"], "closure": len(row["originalClosure"]), "status": row["status"], "blocker": row["blocker"], "evidence": row.get("run", closure_inventory["screen"]), "verifiers": {key: {"report": verifier["report"], "summary": verifier["summary"]} for key, verifier in row["verifiers"].items()}} for row in candidates]
    result["selectedOwners"] = []
    result["newRecoveredClasses"] = 0
    result["artifacts"] = artifact
    result["recoveryInventory"] = record(OWN / "recovery-inventory.json")
    result["historicalEvidence"] = record(EV / "historical-evidence-index.json")
    result["preservation"]["endpointVerification"] = protected
    result["preservation"]["endpointTiming"] = "Before/after finalization only. Original JAR, frozen admission inputs and both verifier source pins also revalidated against existing trial evidence."
    result["deliverables"] = ["REPORT.md", "result.json", "recovery-inventory.json", "inventory.json", "inventory.sha256", "artifacts/build-snapshot.zip"]
    result["inventory"] = {"path": "decompiled/agent45-wave3/05-hud-module-batch/inventory.json", "selfExcluded": True, "seal": "decompiled/agent45-wave3/05-hud-module-batch/inventory.sha256"}
    result["finalization"] = {"driver": record(pathlib.Path(__file__)), "mode": "Static readback, hashing, evidence consolidation and ZIP readback; no compiler or oracle replay.", "generatedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat()}
    save(OWN / "result.json", result)
    print(json.dumps({"statusCounts": status_counts, "closureMemberships": 22, "distinctOriginalEntries": 21, "buildSnapshot": artifact, "protectedComparison": protected, "result": record(OWN / "result.json")}, indent=2))


if __name__ == "__main__":
    if sys.argv[1:] == ["capture"]:
        capture()
    elif sys.argv[1:] == ["consolidate"]:
        consolidate()
    else:
        raise SystemExit("usage: finalize_evidence.py capture|consolidate")
