"""Read only named source files and saved JSON; write metadata only beside script."""
from collections import Counter
import hashlib
import json
from pathlib import Path


HERE = Path(__file__).resolve().parent
REPO = HERE.parents[3]
SAVED = "fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-second-cycle"
SOURCES = ["OriginalRoundtrip.java", "OriginalSourceCompiler.java", "RecoveredClassVerifier.java",
           "Run-OriginalRoundtrip.ps1", "Run-AdaptedRoundtrip.ps1", "Run-AdaptedRoundtripV5.ps1",
           "Save-OriginalRoundtripEvidence.ps1", "RestoreSyntheticMethodNames.java",
           "PruneDeadFrameLocals.java", "CompilationNamespaceView.java", "RestoreCapturedFieldNames.java"]


def sha(raw):
    return hashlib.sha256(raw).hexdigest()


def pin(relative):
    raw = (REPO / relative).read_bytes()
    return {"path": relative, "sha256": sha(raw), "bytes": len(raw),
            "lines": len(raw.decode("utf-8-sig").splitlines())}


def read_saved(relative, index):
    raw = (REPO / SAVED / relative).read_bytes()
    listed = [r for r in index["files"] if r["path"] == relative]
    if len(listed) != 1 or sha(raw) != listed[0]["saved_sha256"]:
        raise ValueError("Saved JSON identity mismatch: " + relative)
    return json.loads(raw.decode("utf-8-sig"))


index = json.loads((REPO / SAVED / "index.json").read_text(encoding="utf-8-sig"))
summary = read_saved("summary.json", index)
toolchain = read_saved("toolchain.json", index)
source_pins = [pin("fabric-mod/tools/deobfuscation/" + name) for name in SOURCES]
seen = Counter()
comparison_files = []
row_count = 0
for batch in summary["batches"]:
    if "verification_exit" not in batch:
        continue
    relative = batch["batch"] + "/class-equivalence.compact.json"
    report = read_saved(relative, index)
    comparison_files.append(pin(SAVED + "/" + relative))
    for row in report["results"]:
        row_count += 1
        if row.get("original_sha256"):
            seen[(row["entry"], row["original_sha256"])] += 1

by_status = Counter(row["status"] for row in summary["batches"])
output = {"schema": "tool-and-parse-cache-source-evidence-v1", "read_only_inputs": True,
          "sources": source_pins,
          "saved_evidence": {
              "origin": SAVED, "original_run": index["original_run"],
              "provenance_kind": "saved-evidence-not-reexecuted",
              "pins": [pin(SAVED + "/" + name) for name in ("index.json", "summary.json", "toolchain.json")],
              "selected_batches": summary["selected_batches"], "statuses": dict(by_status),
              "batches_with_compile_exit_zero": sum(row.get("compile_exit") == 0 for row in summary["batches"]),
              "batches_with_verification_exit": sum("verification_exit" in row for row in summary["batches"]),
              "comparison_files": comparison_files, "selected_comparison_rows": row_count,
              "nonempty_original_hash_rows": sum(seen.values()), "distinct_entry_original_hash_pairs": len(seen),
              "repeat_occurrences_after_first": sum(count - 1 for count in seen.values()),
              "repeated_pairs": [{"entry": entry, "original_sha256": digest, "occurrences": count}
                                 for (entry, digest), count in sorted(seen.items()) if count > 1],
              "saved_coordinator_matches_current_source": toolchain["coordinator_source_sha256"] == source_pins[0]["sha256"],
              "historical_client_coverage_not_promoted": True,
              "wall_time_or_speedup_measured": False},
          "target_compilation_performed": False, "old_tests_run": False,
          "original_jar_opened": False, "accepted_client_classes_added": 0}
(HERE / "source-evidence.json").write_text(json.dumps(output, indent=2) + "\n", encoding="utf-8")
print(json.dumps({"sources_pinned": len(source_pins), "saved_selected_batches": summary["selected_batches"],
                  "saved_verification_batches": output["saved_evidence"]["batches_with_verification_exit"],
                  "saved_comparison_rows": row_count, "repeated_original_pairs_after_first": output["saved_evidence"]["repeat_occurrences_after_first"],
                  "fresh_java_executions": 0}, indent=2))
