"""Collect and seal this owned recovery scope. Does not replay measurements."""
from __future__ import annotations
import gzip
import io
import json
from pathlib import Path
import re
import sys
import zipfile

from recovery import OWN, ROOT, BUILD, OWNERS, J17, J21, checked_archive, now, pin, relative, sha, write_json

DOC = ROOT / "fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-v9.md"

def obj(path):
    return json.loads(Path(path).read_text(encoding="utf-8-sig"))

def collect():
    assert not (OWN / "RESULT.json").exists()
    selection = obj(OWN / "selection.json")
    strict = obj(OWN / "reports/hypothesis-02-raw-strict-full.json")
    first = obj(OWN / "emissions/hypothesis-01.json")
    second = obj(OWN / "emissions/hypothesis-02.json")
    assert first["compiler_numeric_exit"] == 1 and not first["all_emitted_files"]
    assert second["compiler_numeric_exit"] == 0 and second["complete"]
    assert strict["policy"] == "resolved-class-structure-v1"
    assert strict["matched"] == strict["selected"] == 3
    assert strict["mismatched"] == strict["unresolved"] == strict["original_missing"] == 0
    assert strict["errors"] == [] and all(r["status"] == "MATCH" for r in strict["results"])
    reservation = obj(ROOT / "decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json")
    assert not set(selection["expected_original_entries"]) & set(reservation["reserved_entries"])
    assert not set(OWNERS) & set(reservation["reserved_owners"])
    assert not set(OWNERS) & set(selection["pending_v8_six_owners"])
    # Retain exact setup observations without fabricating unmeasured launcher exits.
    write_json(OWN / "setup-observations.json", dict(
        at=now(), failed_python_alias=dict(command="python decompiled/roundtrip-candidates/lifecycle-settings-v9/recovery.py bootstrap",
            numeric_exit=1, actual_python_started=False,
            diagnostic="Python was not found; run without arguments to install from the Microsoft Store, or disable this shortcut from Settings > Apps > Advanced app settings > App execution aliases."),
        first_powershell_projection="Formatting-obscured table; read-only environment/hash discovery. No target compiler ran.",
        second_powershell_projection_observed_utc="2026-11-30T05:22:20.9812258Z",
        wrapper_numeric_exits="Not explicitly surfaced for successful shell tools; remain unknown in this scope. All 14 instrumented native child exits are numeric and complete.",
        python_runtime_first_pin="Late: Python3.12 had already executed bootstrap/discovery/selection/planning scripts before prepare-native pinned the executable.",
        initial_dependency_planner_limit="The unused full ABI expansion overapproximated into unrelated APIs and included spurious unqualified generic-name tokens. It is retained as discovery only. The corrected header-reader/demand frontier supplied genuine unchanged entries, and actual javac/strict success provides the source measurement.",
        terminal_replay_prohibited=True))
    startup_alias = Path("C:/Users/PC/AppData/Local/Microsoft/WindowsApps/python.exe")
    try:
        b = startup_alias.read_bytes()
        alias = dict(path=str(startup_alias), length=len(b), sha256=sha(b), timing="after-only; launcher used earlier")
    except OSError as exc:
        alias = dict(path=str(startup_alias), sha256=None, length=None, exception=repr(exc), timing="unavailable environment launcher alias after failed use")
    write_json(OWN / "unavailable-environment-observations.json", dict(observed_utc=now(), paths=[alias],
        historical_configuration_inverse_audits="Four streams remain unavailable per coordination. Not consumed, re-created or claimed newly searched/resolved."))
    # The host retained this full bootstrap console output. Copy it without rerunning.
    host_output = Path("C:/Users/PC/.local/share/opencode/shell/03e088bbd2f256ae5e7bf8d254718f8c22bfaede/sh_22ae8815d001xn5H5cNV7zyByY.out")
    if host_output.is_file():
        b = pin(host_output, "retained-full-bootstrap-console", "after-only-observation-of-existing-host-output")
        (OWN / "bootstrap-console.txt").write_bytes(b)
    tool_sources = {}
    for name in ("RecoveredClassVerifier", "CompilationNamespaceView", "RestoreSyntheticMethodNames"):
        p = ROOT / "fabric-mod/tools/deobfuscation" / (name + ".java")
        tool_sources[name + ".java"] = pin(p, "post-experiment-exact-helper-source-copy")
    checked_archive("exact-compiled-helper-source-inputs", tool_sources)
    # Preserve all ignored build files by checked archive; never leave loose classes
    # as the sole source of evidence.
    build_payload = {p.relative_to(BUILD).as_posix(): p.read_bytes() for p in BUILD.rglob("*") if p.is_file()}
    build_archive = checked_archive("complete-ignored-build-preservation", build_payload)
    write_json(OWN / "build-preservation.json", dict(at=now(), build_root=relative(BUILD), archive=relative(build_archive),
        file_count=len(build_payload), every_file_preserved=True, files=[dict(path=relative(BUILD / n), archive_member=n,
            sha256=sha(b), length=len(b)) for n, b in sorted(build_payload.items())]))
    calls = [obj(p) for p in sorted((OWN / "invocations").glob("*/invocation.json"))]
    assert len(calls) == 14 and all(isinstance(c["numeric_exit"], int) and c.get("ended_utc") for c in calls)
    counts = dict(target_compiler=2, optional_subset_compiler=0, helper_compiler=1, strict_oracle=1,
        static_original_javap=8, version_queries=2, namespace_build=0, inverse_namespace=0,
        synthetic_name_transform=0, frame_transform=0, native_total=14)
    write_json(OWN / "commands-index.json", dict(counts=counts,
        invocations=[dict(label=c["label"], executable=c["executable"], numeric_exit=c["numeric_exit"],
            started_utc=c["started_utc"], ended_utc=c["ended_utc"], receipt="invocations/" + c["label"] + "/invocation.json") for c in calls],
        driver_actions_observed=["bootstrap (WindowsApps python launcher failure; exit 1)", "bootstrap (actual local Python3.12)", "discover", "inspect-saved", "read (pinned research and raw source)", "select", "dependency-plan", "prepare-native", "minimal-deps", "compile-first", "second-deps", "complete-second", "compile-second"],
        native_argv_contains_no_argfiles=True, shell_commands_not_native_measurement_replays=True))
    failed = dict(schema="empty-failed-compiler-scope-v1", scope="hypothesis-01", compiler_numeric_exit=1,
        selected_original_entries=selection["expected_original_entries"], emitted_entries=[],
        oracle_invoked=False, oracle_numeric_exit=None, status="COMPILE_FAILED; no class observations or gains",
        diagnostics="invocations/hypothesis-01-target-compiler/stderr.txt", errors=2, warnings=1,
        complete_failed_output_archive="archives/hypothesis-01-raw-classes.zip", original_sha256=strict["original_jar_sha256"])
    write_json(OWN / "reports/hypothesis-01-no-oracle.json", failed)
    deps = obj(OWN / "dependency-frontier-02.json")
    suppliers = []
    donor_index = {}
    for row in deps["donors"] + deps["external_donors"]:
        donor_index[row["entry"]] = row
    cp_names = []
    for item in deps["artifacts"]:
        p = ROOT / item["path"]
        assert sha(p.read_bytes()) == item["sha256"]
        with zipfile.ZipFile(p) as z:
            names = z.namelist()
            assert len(names) == len(set(names)) and z.testzip() is None
            assert not any(n.startswith("META-INF/versions/") for n in names)
            for name in names:
                assert name not in cp_names
                cp_names.append(name)
                assert name not in selection["expected_original_entries"]
                assert sha(z.read(name)) == donor_index[name]["sha256"]
                suppliers.append(dict(entry=name, actual_classpath_archive=item["path"],
                    container=donor_index[name]["container"], sha256=donor_index[name]["sha256"],
                    unmodified_genuine_bytes=True))
    loaded = []
    log = (OWN / "invocations/hypothesis-02-target-compiler/stderr.txt").read_text()
    for source, name in re.findall(r"^\[loading (.+?)\((/[^)]+\.class)\)\]$", log, flags=re.MULTILINE):
        name = name.lstrip("/")
        assert name in donor_index
        loaded.append(dict(entry=name, source=source, sha256=donor_index[name]["sha256"]))
    assert not re.search(r"(^|\n)warning:|\berror:", log)
    write_json(OWN / "compiler-supplier-audit.json", dict(at=now(), classpath_entries=len(cp_names), duplicate_entries=[],
        selected_implementation_overlap=[], actual_ordered_classpath=[r["path"] for r in deps["artifacts"]],
        original_genuine_entries=71, genuine_external_annotation_entries=1, suppliers=suppliers,
        javac_verbose_loaded=loaded, loaded_unique_count=len({r["entry"] for r in loaded}),
        minimum_claim="A bounded genuine 72-entry slice; no assertion of globally minimum javac demand or full runtime ABI closure.",
        compiler_notes="Enum source emits javac's unchecked/unsafe operations note; no errors or warnings in the passing compiler scope."))
    by_entry = {r["entry"]: r for r in strict["results"]}
    stages = obj(OWN / "stage-links/hypothesis-02.json")
    stage_index = {r["entry"]: r for r in stages["rows"]}
    bindings = []
    accepted = []
    for row in selection["units"]:
        owner = row["owner"]
        entry = owner + ".class"
        source = OWN / "sources/hypothesis-02" / (owner + ".java")
        compiler = OWN / "compiler-sources/hypothesis-02" / (owner + ".java")
        assert source.read_bytes() == compiler.read_bytes() == (ROOT / row["source_path"]).read_bytes()
        original = row["original_closure"][0]
        strict_row = by_entry[entry]
        assert strict_row["original_sha256"] == original["sha256"]
        assert all(s["sha256"] == strict_row["recompiled_sha256"] for s in stage_index[entry]["ordered_stages"])
        binding = dict(owner=owner, original_complete_closure=row["original_closure"],
            raw_source=dict(path=row["raw_source"], sha256=row["raw_sha256"]),
            source_repairs=row["edits"], final_source=dict(path=relative(source), sha256=sha(source.read_bytes())),
            compiler_source=dict(path=relative(compiler), sha256=sha(compiler.read_bytes())),
            source_to_compiler_identifier_bridge=dict(operation="NOOP", before_sha256=sha(source.read_bytes()), after_sha256=sha(compiler.read_bytes()), diff=""),
            attempted_compiler_occurrences=[dict(hypothesis=h, source_path=relative(OWN / "sources" / h / (owner + ".java")),
                compiler_input=relative(OWN / "compiler-sources" / h / (owner + ".java")),
                source_sha256=sha(compiler.read_bytes()), compiler_numeric_exit=1 if h == "hypothesis-01" else 0,
                emitted_complete_closure=[] if h == "hypothesis-01" else [entry]) for h in ("hypothesis-01", "hypothesis-02")],
            final_emitted_complete_closure=[entry], strict_result=strict_row,
            ordered_candidate_stages=stage_index[entry]["ordered_stages"],
            qualification="Complete owner; successful whole three-owner compiler and strict scope; ordinary untouched javac output")
        bindings.append(binding)
        accepted.append(dict(entry=entry, owner=owner, pipeline="ordinary", source_unit=relative(source),
            source_sha256=sha(source.read_bytes()), compiler_source=relative(compiler),
            original_sha256=original["sha256"], candidate_sha256=strict_row["recompiled_sha256"],
            class_archive="archives/hypothesis-02-raw-classes.zip", member=entry,
            strict_report="reports/hypothesis-02-raw-strict-full.json", complete_source_unit=True,
            acceptance="Source-evidence handoff for coordinator review; no global ledger edited"))
    write_json(OWN / "source-unit-stage-bindings.json", dict(source_units=bindings,
        exact_original_and_emitted_sets_equal=True, no_omitted_nested_or_anonymous_classes=True,
        failed_compiler_gains=0, mixed_units=0, partial_units=0))
    write_json(OWN / "accepted-entries.json", dict(schema="lifecycle-settings-v9-accepted-source-evidence-v1", ordinary=[r["entry"] for r in accepted],
        adapted=[], entries=accepted, complete_passing_source_units=3, partial_or_individual_only_gains=0,
        baseline_confirmed_union=453, coordinator_admission_pending=True, confirmed_global_ledger_modified=False))
    write_json(OWN / "RESULT.json", dict(schema="lifecycle-settings-v9-result-v1", at=now(), assignment="7/15", status="COMPLETE_SOURCE_SCOPE_MATCH",
        gains=dict(ordinary=3, adapted=0, complete_source_units=3, mixed_units=0, partial_units=0, individual_only=0),
        classes=[r["entry"] for r in accepted], source_units=[r["source_unit"] for r in accepted],
        baseline_confirmed=453, global_confirmed_after="Unchanged here; coordinator is sole admission/Git writer", readiness="UNKNOWN",
        hypotheses_used=2, hypothesis_limit=3, optional_subset_compiler_used=0, transformations=0,
        compiler_scopes=[dict(hypothesis=1, numeric_exit=1, emitted=0, accepted=0),
                         dict(hypothesis=2, numeric_exit=0, emitted=3, matches=3, mismatches=0, unresolved=0, accepted=3)],
        exact_policy=strict["policy"], oracle_sha256="cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991",
        original_archive_sha256=strict["original_jar_sha256"], counts=counts,
        complete_failed_report="reports/hypothesis-01-no-oracle.json", complete_passing_report="reports/hypothesis-02-raw-strict-full.json",
        no_namespace_aliases_or_visibility_changes=True, ordinary_manifest=None,
        native_background_writes_pending=False, forbidden_operations_performed=[],
        limitations=strict["limits"] + ["Original comments/source text identity not established.",
            "Whole-client build/readiness, JVM type-flow, runtime/dependency closure, behavior, native/network/pixel parity remain unproved.",
            "Two selected settings owners depend on explicit unmodified original binary parents; those parent implementations are not recovered-source gains.",
            "Late Python launcher/runtime pins and mandatory-coordination first-read pins are disclosed in protected-hashes.json."]))
    # Lossless preservation of the large unused metadata expansion.
    uncompressed = OWN / "dependency-plan.json"
    data = uncompressed.read_bytes()
    compressed_path = OWN / "dependency-plan.json.gz"
    compressed = gzip.compress(data, compresslevel=9, mtime=0)
    compressed_path.write_bytes(compressed)
    expanded = gzip.decompress(compressed_path.read_bytes())
    assert expanded == data
    write_json(OWN / "artifact-relocations.json", dict(artifacts=[dict(original_path="dependency-plan.json", current_path="dependency-plan.json.gz",
        encoding="gzip", expanded_sha256=sha(data), expanded_length=len(data), compressed_sha256=sha(compressed), compressed_length=len(compressed),
        full_expansion_readback_verified=True, role="Unused initial conservative discovery; no compiler/oracle report deleted or shortened")]))
    uncompressed.unlink()
    print(json.dumps(dict(collected=True, counts=counts, gains=3, compressed_discovery_bytes=len(compressed), loaded_donors=len(loaded)), indent=2))

def protect():
    launcher = Path("C:/Users/PC/.local/bin/python3.12.exe")
    data = pin(launcher, "late-python-launcher-wrapper", "after-only-launcher-observation")
    resolved_runtime = Path(sys.executable).resolve()
    write_json(OWN / "runtime-launcher-observations.json", dict(observed_utc=now(),
        observed_argv_launcher=str(launcher), resolved_windows_path=str(launcher.resolve()),
        actual_sys_executable=str(resolved_runtime), launcher_sha256=sha(data), runtime_sha256=sha(resolved_runtime.read_bytes()),
        physical_identity="Distinct launcher wrapper and actual Python runtime; not claimed to be filesystem aliases",
        timing="Late observation only; wrapper scripts had already executed", aliases_conflict=False))
    observations = [json.loads(line) for line in (OWN / "input-observations.jsonl").read_text().splitlines()]
    grouped = {}
    for row in observations:
        key = row["resolved_windows_path"].casefold()
        grouped.setdefault(key, []).append(row)
    pairs = []
    unavailable = []
    for key, rows in sorted(grouped.items()):
        hashes = {r["sha256"] for r in rows}
        assert len(hashes) == 1, "Conflicting pinned alias or input drift: " + key
        path = Path(rows[0]["resolved_windows_path"])
        try:
            data = path.read_bytes()
        except OSError as exc:
            unavailable.append(dict(path=str(path), first_observation=rows[0], exception=repr(exc), after_sha256=None))
            continue
        assert sha(data) == rows[0]["sha256"], "Protected input changed: " + str(path)
        timing = "before-substantive-read-and-relevant-native-use"
        if "cycle-v9-coordination" in str(path):
            timing = "late-first-read-pin; mandatory read tools preceded the first hash"
        if str(path).casefold() == str(Path(sys.executable).resolve()).casefold():
            timing = "late-runtime-pin; Python scripts had already executed before the first executable hash"
        if any(r["role"] == "late-python-launcher-wrapper" for r in rows):
            timing = "late-launcher-wrapper-pin; earlier wrapper invocations preceded this observation"
        if any(r["role"] == "retained-full-bootstrap-console" for r in rows):
            timing = "after-only-existing-host-output-observation"
        pairs.append(dict(path=rows[0]["path"], resolved_windows_path=str(path.resolve()),
            observed_aliases=sorted({r["path"] for r in rows}), observation_count=len(rows), roles=sorted({r["role"] for r in rows}),
            timing_category=timing, first_observed_utc=rows[0]["observed_utc"], final_observed_utc=now(),
            before_sha256=rows[0]["sha256"], after_sha256=sha(data), length=len(data), unchanged_since_first_hash=True,
            earlier_execution_or_first_read_proven_by_hash=False if timing.startswith(("late", "after-only")) else None))
    report = dict(schema="lifecycle-settings-v9-temporal-protection-v1", finalized_utc=now(), observations=pairs,
        unavailable_current_paths=unavailable, conflicting_aliases=[],
        late_and_after_only_observations=[p["path"] for p in pairs if p["timing_category"].startswith(("late", "after-only"))],
        missing_launcher_observations=obj(OWN / "unavailable-environment-observations.json"),
        temporal_limit="Final current hashes prove continuity from the recorded first hash, never a time before it. JDK component pins predate all instrumented native calls; Python's first runtime pin and mandatory initial document pins do not predate all earlier activity.",
        immutable_targets=dict(original="6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441",
            oracle="cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991"))
    assert not unavailable
    write_json(OWN / "protected-hashes.json", report)
    print(json.dumps(dict(protected_unique_paths=len(pairs), late_or_after_only=report["late_and_after_only_observations"], unchanged=True), indent=2))

def terminal():
    assert not (OWN / "inventory.json").exists()
    assert DOC.read_bytes() == (OWN / "RESULT.md").read_bytes()
    protected = obj(OWN / "protected-hashes.json")
    assert not protected["unavailable_current_paths"] and not protected["conflicting_aliases"]
    result = obj(OWN / "RESULT.json")
    assert result["gains"]["ordinary"] == 3
    # Check every ZIP member, not merely the three selected classfiles.
    zip_records = []
    for p in sorted((OWN / "archives").glob("*.zip")):
        with zipfile.ZipFile(p) as z:
            names = z.namelist()
            assert len(names) == len(set(names)) and z.testzip() is None
            members = [dict(entry=n, length=len(z.read(n)), sha256=sha(z.read(n))) for n in names]
        zip_records.append(dict(path=relative(p), sha256=sha(p.read_bytes()), members=members))
    # Reconcile current ephemeral files with their already preserved exact payloads.
    preservation = obj(OWN / "build-preservation.json")
    for row in preservation["files"]:
        assert sha((ROOT / row["path"]).read_bytes()) == row["sha256"]
    owned_classes = [relative(p) for p in OWN.rglob("*.class")]
    assert not owned_classes
    write_json(OWN / "terminal-validation.json", dict(at=now(), native_measurements_not_replayed=True,
        all_native_invocations_finished=True, no_background_writes=True,
        result_and_matching_doc_byte_identical=True, no_loose_durable_classfiles=True,
        complete_build_preservation=True, exact_source_and_emitted_closures=True, original_and_oracle_unchanged=True,
        strict_report_complete_selected_results=True, all_failures_retained=True, archive_readback=zip_records,
        doc_path=relative(DOC), doc_sha256=sha(DOC.read_bytes()), protection_sha256=sha((OWN / "protected-hashes.json").read_bytes()),
        forbidden_operations_performed=[], inventory_exclusion="Only inventory.json itself; all other durable files under the owned tree plus the matching doc are included."))
    files = sorted(p for p in OWN.rglob("*") if p.is_file()) + [DOC]
    assert all(p.name != "inventory.json" for p in files)
    rows = [dict(path=relative(p), resolved_windows_path=str(p.resolve()), length=p.stat().st_size, sha256=sha(p.read_bytes())) for p in files]
    inventory = dict(schema="lifecycle-settings-v9-terminal-inventory-v1", sealed_utc=now(),
        durable_owned_root=relative(OWN), matching_document=relative(DOC), exclusions=[relative(OWN / "inventory.json")],
        files=rows, file_count=len(rows), total_bytes=sum(r["length"] for r in rows),
        no_remaining_background_writes=True, measurements_replayed_during_seal=False)
    write_json(OWN / "inventory.json", inventory)
    # Read-only readback after the final write. Do not call pin(), which appends.
    saved = obj(OWN / "inventory.json")
    assert len(saved["files"]) == len(files)
    for row in saved["files"]:
        data = (ROOT / row["path"]).read_bytes()
        assert len(data) == row["length"] and sha(data) == row["sha256"]
    print(json.dumps(dict(terminal_inventory=relative(OWN / "inventory.json"),
        sha256=sha((OWN / "inventory.json").read_bytes()), artifacts=len(rows), ordinary_gains=3,
        adapted_gains=0, complete_source_units=3, no_writes_after_inventory=True), indent=2))

if __name__ == "__main__":
    {"collect": collect, "protect": protect, "terminal": terminal}[sys.argv[1]]()
