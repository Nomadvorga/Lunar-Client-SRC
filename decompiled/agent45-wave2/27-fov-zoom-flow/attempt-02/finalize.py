"""One-time Task 27 context pinning, machine result and inventory seal."""
from pathlib import Path
import csv
import hashlib
import json

OUT = Path(__file__).resolve().parent
ROOT = OUT.parents[3]


def sha(path):
    with path.open("rb") as stream:
        return hashlib.file_digest(stream, "sha256").hexdigest()


def main():
    if (OUT / "inventory.json").exists():
        raise FileExistsError("Final inventory already exists; use verify.py --inventory")
    verification = json.loads((OUT / "verification.json").read_text(encoding="utf-8"))
    assert verification["status"] == "PASS_STATIC_ORIGINAL_BYTE_ASSERTIONS"
    assert verification["positive_assertions"] == 104
    assert verification["negative_controls_rejected"] == 6
    capture = json.loads((OUT / "capture-manifest.json").read_text(encoding="utf-8"))
    docs = [
        ("decompiled/agent45-wave2/README.md", [(1, 15)]),
        ("fabric-mod/docs/deobfuscation/README.md", [(171, 206)]),
        ("fabric-mod/docs/MODULE-DEOBFUSCATION.md", [(143, 143), (212, 212)]),
        ("fabric-mod/docs/generated/native-module-traces.csv", [(24, 24), (93, 93)]),
        ("fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md", []),
        ("fabric-mod/docs/NEXT-AGENT-README.md", []),
        ("RENDER-RECOVERY.md", []),
        ("decompiled/roundtrip-candidates/module-behavior-v5/RESULT.md", [(1, 5), (48, 56)]),
        ("fabric-mod/docs/deobfuscation/roundtrip/module-behavior-v5.md", [(1, 15), (55, 81)]),
        ("fabric-mod/docs/generated/event-registration-flow/registration-sites.csv", []),
    ]
    context = []
    for name, ranges in docs:
        path = ROOT / name
        text = path.read_text(encoding="utf-8-sig")
        lines = text.splitlines()
        excerpts = [{"start_line": start, "end_line": end,
                     "text": "\n".join(f"{index}: {lines[index-1]}" for index in range(start, min(end, len(lines)) + 1))}
                    for start, end in ranges]
        context.append({"path": name, "sha256": sha(path), "bytes": path.stat().st_size, "excerpts": excerpts})
    zoom = next(item["jar_entry"][:-6] for item in capture["inputs"] if "jar_entry" in item and "/RCRRCRHHHROHIICRIORCORRRHOIHOO/" in item["jar_entry"])
    registration = ROOT / "fabric-mod/docs/generated/event-registration-flow/registration-sites.csv"
    with registration.open(newline="", encoding="utf-8-sig") as stream:
        previous_rows = [row for row in csv.DictReader(stream) if zoom in row.values()]
    assert len(previous_rows) == 6, len(previous_rows)
    context_manifest = {"status": "PINNED_REVIEW_CONTEXT", "inputs": context,
                        "preexisting_registration_bindings": previous_rows,
                        "novelty": "Continue existing Zoom registration bindings into original event argument/field and interpolation body flow; do not claim the six bindings as new."}
    (OUT / "context-manifest.json").write_text(json.dumps(context_manifest, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    current_paths = {p.relative_to(OUT).as_posix() for p in OUT.rglob("*") if p.is_file()}
    changed = sorted(current_paths | {"result.json", "inventory.json"})
    prefix = OUT.relative_to(ROOT).as_posix()
    summary = verification["reference_summary"]
    result = {
        "task": 27, "attempt": 2, "topic": "fov-zoom-flow",
        "status": "PASS_STATIC_ARGUMENT_FLOW_RUNTIME_OPEN", "new_proof_obtained": True,
        "resolved_boundary": "Original FOV event constructor float argument 2 -> immutable field -> typed Zoom callback getter -> lerp argument 3 -> mutable FOV setter; separate bootstrap-bound smoothing callback uses latched zoom state and 0.75f coefficient.",
        "additional_local_findings": [
            "Public factor accessor skips release interpolation when inactive, while FOV callback can retain a release tail.",
            "Local save/restore pair is Boolean smooth-camera state; numeric sensitivity save/restore remains unproven."
        ],
        "prior_evidence_acknowledged": "Six constructor Class/Consumer registration bindings already in generated event-registration-flow; novelty is downstream input/state flow.",
        "confidence": "high for original-Code operands/local static flow; no runtime activation or renderer-producer proof",
        "jar_sha256": "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441",
        "measurements": {
            "original_class_pins": sum("jar_entry" in item for item in capture["inputs"]),
            "input_pins_verified": len(verification["verified_input_pins"]),
            "capture_output_paths_verified": len(verification["verified_capture_output_paths"]),
            "context_input_pins": len(context),
            "positive_original_byte_assertions": verification["positive_assertions"],
            "negative_controls_rejected": verification["negative_controls_rejected"],
            "method_code_hashes": len(verification["method_inventory"]),
            "filtered_reference_rows": summary["selected_rows"],
            "direct_render_event_constructor_callers": len(summary["direct_nested_render_event_constructor_callers"]),
            "direct_sensitivity_getter_callers": len(summary["direct_camera_sensitivity_getter_callers"]),
            "direct_factor_callers": len(summary["direct_zoom_factor_callers"]),
            "prior_registration_rows": len(previous_rows),
            "new_verbose_javap_captures": 1, "carried_evidence_files": len(capture["carried_evidence"]),
            "new_admissions": 0, "compiler_invocations": 0, "strict_oracle_invocations": 0
        },
        "remaining_gaps": [
            "External/version adapter constructor producer of the four float event arguments and consumption of mutated FOV.",
            "Actual step/render/reset/key callback execution, cadence and ordering; module/parent gating.",
            "Numeric sensitivity consumer, modification and save/restore across interruption/disable.",
            "FOV sibling system-time units, freeze predicate and renderer order relative to Zoom."
        ],
        "next_action": "Trace original version-adapter/transformer renderer event producer if those read-only inputs are available.",
        "runtime_proven": False, "whole_module_behavior_proven": False, "original_source_identity_claimed": False,
        "target_executed": False, "target_classes_loaded": False, "native_executed": False,
        "network_used": False, "private_data_accessed": False, "nested_agents": 0,
        "shared_edits": [], "admission_edits": [], "partial_outputs_preserved": True,
        "admission_baseline_context_only": "667 via admissions-017, coordinator-provided; not independently recertified by flow task",
        "commands_run": [
            "py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/capture_retry.py",
            "py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/verify.py (two successful runs; second adds capture integrity)",
            "py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/finalize.py"
        ],
        "read_only_final_inventory_check": "py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/attempt-02/verify.py --inventory",
        "evidence": ["verification.json", "capture-manifest.json", "context-manifest.json",
                     "evidence/zoom.verbose.javap.txt", "evidence/zoom.javap.txt", "evidence/fov-event.javap.txt",
                     "evidence/fov-event-zoom.javap.txt", "evidence/math.javap.txt", "evidence/zoom-event-reference-rows.csv"],
        "changed_files": [prefix + "/" + name for name in changed],
        "verified_inventory": "inventory.json (all attempt files except inventory itself; final read-only check required)",
    }
    (OUT / "result.json").write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
    inventory_files = []
    for path in sorted(OUT.rglob("*")):
        if path.is_file() and path.name != "inventory.json":
            inventory_files.append({"path": path.relative_to(OUT).as_posix(), "bytes": path.stat().st_size,
                                    "sha256": sha(path)})
    inventory = {"schema_version": 1, "scope": prefix, "excludes": ["inventory.json"],
                 "files": inventory_files,
                 "original_class_inventory": [item for item in capture["inputs"] if "jar_entry" in item],
                 "original_method_inventory": verification["method_inventory"],
                 "verification_sha256": sha(OUT / "verification.json"),
                 "check_command": result["read_only_final_inventory_check"]}
    (OUT / "inventory.json").write_text(json.dumps(inventory, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"status": result["status"], "files_in_inventory": len(inventory_files),
                      "context_pins": len(context), "prior_registration_rows": len(previous_rows),
                      "inventory_sha256": sha(OUT / "inventory.json")}, indent=2))


if __name__ == "__main__":
    main()
