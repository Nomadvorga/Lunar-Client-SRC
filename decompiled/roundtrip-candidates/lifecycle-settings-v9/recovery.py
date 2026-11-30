"""Owned ninth-cycle settings/lifecycle recovery evidence driver.

Never imports or executes target classes. All native invocations are recorded.
"""
from __future__ import annotations
import argparse
import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import sys
import zipfile
import difflib
import io
import re
from collections import deque
from class_headers import header

OWN = Path(__file__).resolve().parent
ROOT = OWN.parents[2]
BUILD = ROOT / "fabric-mod/build/lifecycle-settings-v9-work"
J17 = Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
J21 = Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
Q = "com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH"
OWNERS = [Q + "/" + name for name in (
    "HRHHIHCRCCIORIOOIIHROOIIRHIOHH", "RCORHCHCCORHIOICHIHCOOHHHOOHHH",
    "RHRIIIOICIOOICOHOIHHIIRORHORIR")]

def now():
    return dt.datetime.now(dt.timezone.utc).isoformat()

def sha(data):
    return hashlib.sha256(data).hexdigest()

def relative(path):
    p = Path(path).resolve()
    try:
        return p.relative_to(ROOT).as_posix()
    except ValueError:
        return str(p)

def write_json(path, data):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(data, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

def pin(path, role, timing="before-substantive-read"):
    p = Path(path)
    if not p.is_absolute():
        p = ROOT / p
    p = p.resolve()
    candidate = ROOT / "decompiled/roundtrip-candidates"
    if p.is_relative_to(candidate):
        first = p.relative_to(candidate).parts[0]
        if first.endswith("-v9") and first != OWN.name:
            raise ValueError("Active peer read prohibited: " + str(p))
    data = p.read_bytes()
    record = {"observed_utc": now(), "path": relative(p), "resolved_windows_path": str(p),
              "length": len(data), "sha256": sha(data), "role": role, "timing": timing,
              "mtime_ns": p.stat().st_mtime_ns}
    with (OWN / "input-observations.jsonl").open("a", encoding="utf-8") as log:
        log.write(json.dumps(record, ensure_ascii=False) + "\n")
    return data

def read_text(path, role="reference"):
    return pin(path, role).decode("utf-8-sig")

def native(label, argv, cwd=ROOT):
    folder = OWN / "invocations" / label
    if folder.exists():
        raise ValueError("Invocation labels are single-use: " + label)
    folder.mkdir(parents=True)
    argv = [str(a) for a in argv]
    executable = Path(argv[0]).resolve()
    pin(executable, "native-executable")
    item = {"label": label, "started_utc": now(), "cwd": str(Path(cwd).resolve()),
            "executable": str(executable), "argv": argv, "numeric_exit": None,
            "shell": False}
    write_json(folder / "invocation.json", item)
    try:
        result = subprocess.run(argv, cwd=cwd, stdout=subprocess.PIPE, stderr=subprocess.PIPE,
                                check=False)
        (folder / "stdout.txt").write_bytes(result.stdout)
        (folder / "stderr.txt").write_bytes(result.stderr)
        item.update(ended_utc=now(), numeric_exit=result.returncode,
                    stdout_sha256=sha(result.stdout), stderr_sha256=sha(result.stderr))
    except BaseException as exc:
        item.update(ended_utc=now(), setup_exception=repr(exc))
        write_json(folder / "invocation.json", item)
        raise
    write_json(folder / "invocation.json", item)
    print(json.dumps({"label": label, "numeric_exit": result.returncode,
                      "stdout_bytes": len(result.stdout), "stderr_bytes": len(result.stderr)}), flush=True)
    return result.returncode

def bootstrap():
    BUILD.mkdir(parents=True, exist_ok=True)
    for p in ["decompiled/roundtrip-candidates/cycle-v9-coordination/README.md",
              "decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json"]:
        pin(p, "mandatory-coordination", "late-first-read-pin; read-tool-before-pin")
    for p in ["fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md",
              "fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-v8.md"]:
        print("FILE", p)
        print(read_text(p, "sealed-research-or-prior-handoff"))
    reservations = json.loads(read_text("decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json", "reservations"))
    print("RESERVATION_KEYS", list(reservations))
    for key, value in reservations.items():
        if key not in ("confirmed_entries",):
            print(key, json.dumps(value, ensure_ascii=False))
    write_json(OWN / "environment-initial.json", {"observed_utc": now(), "root": str(ROOT),
               "python_executable": sys.executable, "python_version": sys.version,
               "jdk_command_discovery": {k: shutil.which(k) for k in ("java", "javac", "jar")},
               "baseline_confirmed": reservations["confirmed"],
               "initial_shell_notes": [
                   "First shell command returned a PowerShell formatting-obscured table; no native child compiler ran.",
                   "Second shell returned JSON with coordination/research/oracle pins at 2026-11-30T05:22:20.9812258Z.",
                   "Shell wrapper exit codes were not exposed by tool; not represented as measured native exits."]})

def discover():
    out = {"observed_utc": now(), "directories": {}, "reservation_summary": {}}
    for folder in ["decompiled", "decompiled/roundtrip-candidates/lifecycle-settings-v8",
                   "decompiled/roundtrip-candidates/acceleration-research-v1",
                   "fabric-mod/tools/deobfuscation/acceleration"]:
        p = ROOT / folder
        out["directories"][folder] = [{"name": q.name, "directory": q.is_dir()} for q in p.iterdir()]
    reservations = json.loads(read_text("decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json", "reservation-selection"))
    for k, v in reservations.items():
        out["reservation_summary"][k] = {"type": type(v).__name__, "count": len(v) if hasattr(v, "__len__") else None}
    for p in ["fabric-mod/docs/deobfuscation/roundtrip/lifecycle-settings-v7.md",
              "decompiled/roundtrip-candidates/lifecycle-settings-v8/work.py",
              "fabric-mod/tools/deobfuscation/CompilationNamespaceView.java",
              "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"]:
        text = read_text(p, "prior-handoff-or-shared-tool")
        saved = OWN / "reference-snapshots" / Path(p).name
        saved.parent.mkdir(parents=True, exist_ok=True)
        saved.write_text(text, encoding="utf-8")
        out.setdefault("reference_snapshots", []).append(relative(saved))
    write_json(OWN / "discovery.json", out)
    print(json.dumps(out, indent=2))

def inspect_saved():
    paths = ["decompiled/roundtrip-candidates/lifecycle-settings-v7/trial-03-selection.json",
             "decompiled/roundtrip-candidates/lifecycle-settings-v7/evidence/inputs.json",
             "decompiled/roundtrip-candidates/lifecycle-settings-v8/evidence/discovery.json"]
    result = {}
    for path in paths:
        obj = json.loads(read_text(path, "sealed-selection-or-environment"))
        result[path] = obj
    research = {}
    for part in ("04-source-frame-patterns", "10-compiler-hypothesis-selection", "15-integration-roadmap"):
        p = ROOT / "decompiled/roundtrip-candidates/acceleration-research-v1" / part
        research[part] = [q.name for q in p.iterdir()]
    result["research-files"] = research
    write_json(OWN / "saved-inspection.json", result)
    for path, obj in result.items():
        if path.endswith("discovery.json"):
            r = json.loads(read_text("decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json", "reservation-screen"))
            reserved = set(r["reserved_owners"])
            if reserved and not isinstance(next(iter(reserved)), str):
                raise ValueError("unexpected reservation shape")
            print("ELIGIBLE SAVED SETTINGS NEIGHBORS")
            for row in obj["units"]:
                if row["owner"] in reserved or any(e["accepted"] or e["conservative_unsupported_markers"] for e in row["entries"]):
                    continue
                if row["bytes"] < 14000 and row["owner"].startswith("com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/"):
                    print(json.dumps(row, ensure_ascii=False))
        else:
            print(path, json.dumps(obj, ensure_ascii=False))

def checked_archive(label, payload):
    target = OWN / "archives" / (label + ".zip")
    target.parent.mkdir(exist_ok=True)
    rows = []
    with zipfile.ZipFile(target, "x", zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        for name, data in sorted(payload.items()):
            z.writestr(name, data)
            rows.append(dict(entry=name, length=len(data), sha256=sha(data)))
    with zipfile.ZipFile(target) as z:
        assert z.testzip() is None and z.namelist() == [r["entry"] for r in rows]
        for row in rows:
            assert sha(z.read(row["entry"])) == row["sha256"]
    write_json(OWN / "archive-receipts" / (label + ".json"), dict(
        archive=relative(target), length=target.stat().st_size, sha256=sha(target.read_bytes()),
        verified_utc=now(), members=rows, full_readback=True))
    return target

def select_sources():
    assert not (OWN / "selection.json").exists()
    reservations = json.loads(read_text("decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json", "reservation-gate"))
    excluded = set(reservations["reserved_owners"])
    previous = json.loads(read_text("decompiled/roundtrip-candidates/lifecycle-settings-v8/trial-03-selection.json", "pending-six-owner-exclusion"))
    excluded.update(u["owner"] for u in previous["units"])
    assert len(previous["units"]) == 6
    assert not set(OWNERS) & excluded
    original_data = pin("lunar-original.jar", "frozen-original-target-archive")
    assert sha(original_data) == "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"
    original = zipfile.ZipFile(io.BytesIO(original_data))
    names = original.namelist()
    assert len(names) == len(set(names))
    units = []
    originals = {}
    for index, owner in enumerate(OWNERS):
        source_path = "decompiled/render-complete/raw/" + owner + ".java"
        source = pin(source_path, "selected-raw-source")
        raw_path = OWN / "sources/raw" / (owner + ".java")
        raw_path.parent.mkdir(parents=True, exist_ok=True)
        raw_path.write_bytes(source)
        s = source.decode("utf-8")
        edits = []
        if index in (0, 1):
            old = "(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)"
            new = "(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)"
            assert s.count(old) == 1
            s = s.replace(old, new)
            edits.append(dict(old=old, new=new, reason="The genuine superclass declares a nested type with the imported simple name; fully qualify the renderer-context parameter to restore original method descriptor and override."))
        if index == 1:
            old = "<T extends Enum<T>>"
            new = "<T extends Enum<T> & com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR>"
            assert s.count(old) == 1
            s = s.replace(old, new)
            edits.append(dict(old=old, new=new, reason="Original class Signature and genuine enum-setting superclass require the missing enum/choice intersection bound."))
        repaired = OWN / "sources/hypothesis-01" / (owner + ".java")
        repaired.parent.mkdir(parents=True, exist_ok=True)
        repaired.write_text(s, encoding="utf-8", newline="")
        compiler = OWN / "compiler-sources/hypothesis-01" / (owner + ".java")
        compiler.parent.mkdir(parents=True, exist_ok=True)
        compiler.write_bytes(repaired.read_bytes())
        patch = "".join(difflib.unified_diff(source.decode("utf-8").splitlines(True), s.splitlines(True), fromfile=relative(raw_path), tofile=relative(repaired)))
        patchfile = OWN / "source-patches" / (str(index) + ".patch")
        patchfile.parent.mkdir(exist_ok=True)
        patchfile.write_text(patch, encoding="utf-8", newline="")
        closure = sorted(n for n in names if n == owner + ".class" or (n.startswith(owner + "$") and n.endswith(".class")))
        assert closure == [owner + ".class"]
        units.append(dict(owner=owner, raw_source=relative(raw_path), raw_sha256=sha(source),
                          source_path=relative(repaired), source_sha256=sha(repaired.read_bytes()),
                          compiler_input=relative(compiler), compiler_input_sha256=sha(compiler.read_bytes()),
                          source_to_compiler_bridge="NOOP; exact byte identity", edits=edits,
                          original_closure=[dict(entry=n, sha256=sha(original.read(n)), length=len(original.read(n))) for n in closure]))
        for n in closure:
            b = original.read(n)
            h = header(b)
            assert h["major"] == 61 and h["minor"] == 0
            assert not set(h["attributes"]) & {"Record", "RuntimeVisibleTypeAnnotations", "RuntimeInvisibleTypeAnnotations"}
            originals[n] = b
    checked_archive("selected-original-complete-closures", originals)
    selection = dict(at=now(), hypothesis_number=1, maximum_material_hypotheses=3,
        optional_passing_subset_limit=1, units=units, expected_original_entries=sorted(originals),
        confirmed_baseline=453, readiness="UNKNOWN", pending_v8_six_owners=sorted(u["owner"] for u in previous["units"]),
        reservation_owner_count=len(excluded), overlap=[], disjoint_historical_92=True,
        hypothesis="Restore the witnessed fully qualified renderer-context parameter in the two previously blocked complete date/enum settings owners, restore the original enum-choice bound, and measure the new HOLD/TOGGLE choice neighbor. Exact local JDK17; no frame/config/unsupported-only retry.")
    write_json(OWN / "selection.json", selection)
    print(json.dumps(selection, indent=2))

def dependency_plan():
    selection = json.loads((OWN / "selection.json").read_text())
    info = json.loads(read_text("decompiled/roundtrip-candidates/lifecycle-settings-v7/evidence/inputs.json", "dependency-locations"))
    suppliers = []
    for row in info["dependencies"]:
        raw = pin(row["path"], "genuine-local-dependency-container")
        assert sha(raw) == row["sha256"]
        z = zipfile.ZipFile(io.BytesIO(raw))
        assert len(z.namelist()) == len(set(z.namelist()))
        multi = [n for n in z.namelist() if n.startswith("META-INF/versions/") and n.endswith(".class")]
        suppliers.append((row["path"], z, dict(container=row["path"], sha256=sha(raw), length=len(raw), multi_release_entries=multi)))
    providers = {}
    for path, z, meta in suppliers:
        for name in z.namelist():
            if name.endswith(".class") and not name.startswith("META-INF/"):
                providers.setdefault(name[:-6], []).append((path, z))
    selected = set(OWNERS)
    queue = deque()
    edges = []
    for owner in OWNERS:
        h = header(suppliers[0][1].read(owner + ".class"))
        for ref in sorted(set(h["direct_refs"]) | set(h["abi_refs"])):
            queue.append((ref, owner, "selected-original-constant-pool-or-header"))
    visited = set()
    chosen = []
    missing = {}
    duplicates = {}
    platform = set()
    while queue:
        ref, parent, role = queue.popleft()
        if ref in selected:
            edges.append(dict(from_owner=parent, to_owner=ref, reason=role, resolution="explicit-selected-source"))
            continue
        if ref.startswith(("java/", "javax/", "jdk/", "sun/", "org/w3c/dom/", "org/xml/sax/")):
            platform.add(ref)
            continue
        if ref in visited:
            continue
        visited.add(ref)
        options = providers.get(ref, [])
        if not options:
            missing[ref] = dict(from_owner=parent, reason=role)
            continue
        if len(options) != 1:
            duplicates[ref] = [x[0] for x in options]
            continue
        path, z = options[0]
        b = z.read(ref + ".class")
        h = header(b)
        assert h["owner"] == ref
        chosen.append(dict(owner=ref, entry=ref + ".class", container=path, sha256=sha(b), length=len(b),
                           required_by=parent, edge_kind=role, header=h))
        for child in h["abi_refs"]:
            queue.append((child, ref, "member-header-signature-hierarchy-or-nesting"))
    report = dict(at=now(), kind="Conservative class-entry ABI fixed point; not a full runtime closure or globally minimal javac demand proof",
                  selected_source_owners=OWNERS, selected_target_implementations_in_suppliers=False,
                  supplier_containers=[x[2] for x in suppliers], entries=chosen, missing=missing,
                  ambiguous_duplicates=duplicates, selected_source_edges=edges, platform_refs=sorted(platform))
    write_json(OWN / "dependency-plan.json", report)
    print(json.dumps(dict(entries=len(chosen), missing=missing, ambiguous=duplicates, platform_count=len(platform)), indent=2))

def prepare_native():
    assert not (OWN / "native-environment.json").exists()
    components = [Path(sys.executable)]
    for jdk in (J17, J21):
        components += [jdk / "release", jdk / "lib/modules", jdk / "bin/java.exe",
                       jdk / "bin/server/jvm.dll", jdk / "bin/jli.dll"]
    components += [J17 / "bin/javac.exe", J17 / "bin/javap.exe", J17 / "lib/ct.sym"]
    rows = []
    for p in components:
        b = pin(p, "actual-local-runtime-implementation-or-platform")
        rows.append(dict(path=str(p.resolve()), sha256=sha(b), length=len(b)))
    write_json(OWN / "native-environment.json", dict(at=now(), components=rows, tool_runtime="JDK21", target_compiler="JDK17 --release 17"))
    assert native("javac17-version", [J17 / "bin/javac.exe", "-version"]) == 0
    assert native("java21-version", [J21 / "bin/java.exe", "-version"]) == 0
    info = json.loads(read_text("decompiled/roundtrip-candidates/lifecycle-settings-v7/evidence/inputs.json", "helper-dependency-locations"))
    asm = []
    for row in info["asm"]:
        b = pin(row["path"], "local-helper-only-ASM-library")
        assert sha(b) == row["sha256"]
        asm.append(str(ROOT / row["path"]))
    tools = []
    for name in ("RecoveredClassVerifier", "CompilationNamespaceView", "RestoreSyntheticMethodNames"):
        path = ROOT / "fabric-mod/tools/deobfuscation" / (name + ".java")
        pin(path, "unchanged-helper-source")
        tools.append(path)
    assert sha((ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java").read_bytes()) == "cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991"
    (BUILD / "empty-sourcepath").mkdir(exist_ok=True)
    code = native("compile-unchanged-helpers", [J17 / "bin/javac.exe", "-J-Xmx768m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-classpath", os.pathsep.join(asm), "-sourcepath", BUILD / "empty-sourcepath", "-d", BUILD / "tools"] + tools)
    assert code == 0
    checked_archive("unchanged-helper-classes", {p.relative_to(BUILD / "tools").as_posix(): p.read_bytes() for p in (BUILD / "tools").rglob("*") if p.is_file()})
    write_json(OWN / "helper-classpath.json", dict(ordered_classpath=[str(BUILD / "tools")] + asm))
    witness_owners = OWNERS + [Q + "/CCIHRCIHIIRIRCCRORROORHRRRICCC", Q + "/OHICCRROROHOORIOHHOIHIHHIRCOHC",
        "com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
        "com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHRORCOIORCORROCIRORIIOROOCOHC",
        "com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ORROHCOIIRHIHRRRICICIHOOCIOIRO"]
    raw = pin("lunar-original.jar", "static-witness-original-container")
    with zipfile.ZipFile(io.BytesIO(raw)) as z:
        witness = {owner + ".class": z.read(owner + ".class") for owner in witness_owners}
    checked_archive("original-source-repair-witnesses", witness)
    for i, owner in enumerate(witness_owners):
        p = BUILD / "original-witnesses" / (owner + ".class")
        p.parent.mkdir(parents=True, exist_ok=True)
        p.write_bytes(witness[owner + ".class"])
        assert native("original-witness-" + str(i) + "-javap", [J17 / "bin/javap.exe", "-v", "-p", "-c", "-s", p]) == 0

def minimal_deps():
    """Actual compiler demand proposal, without all-member transitive expansion."""
    assert not (OWN / "dependency-frontier.json").exists()
    old = json.loads((OWN / "dependency-plan.json").read_text())
    suppliers = {}
    metas = {}
    for row in old["supplier_containers"]:
        b = pin(row["container"], "minimal-donor-entry-container")
        assert sha(b) == row["sha256"]
        z = zipfile.ZipFile(io.BytesIO(b))
        assert len(z.namelist()) == len(set(z.namelist()))
        suppliers[row["container"]] = z
        metas[row["container"]] = row
    provider = {}
    for path, z in suppliers.items():
        for name in z.namelist():
            if name.endswith(".class") and not name.startswith("META-INF/"):
                provider.setdefault(name[:-6], []).append(path)
    queue = deque()
    original = suppliers["lunar-original.jar"]
    for owner in OWNERS:
        h = header(original.read(owner + ".class"))
        for ref in sorted(set(h["direct_refs"]) | set(h["abi_refs"])):
            queue.append((ref, owner, "selected-constant-pool-or-header"))
    chosen, missing, selected_refs, platform = {}, {}, [], set()
    while queue:
        ref, parent, reason = queue.popleft()
        if ref in OWNERS:
            selected_refs.append(dict(owner=ref, required_by=parent, resolution="explicit-source; implementation excluded"))
            continue
        if ref.startswith(("java/", "javax/", "jdk/", "sun/", "org/w3c/dom/", "org/xml/sax/")):
            platform.add(ref)
            continue
        if ref in chosen or ref in missing:
            continue
        options = provider.get(ref, [])
        if len(options) != 1:
            missing[ref] = dict(required_by=parent, providers=options)
            continue
        path = options[0]
        z = suppliers[path]
        assert not any(n.startswith("META-INF/versions/") and n.endswith("/" + ref + ".class") for n in z.namelist())
        b = z.read(ref + ".class")
        h = header(b)
        chosen[ref] = dict(owner=ref, entry=ref + ".class", container=path, sha256=sha(b), length=len(b),
                           required_by=parent, reason=reason, header=h)
        parents = [h["parent"]] + h["interfaces"]
        if "$" in ref:
            parents.append(ref.rsplit("$", 1)[0])
        for n in h["nesting"]:
            if n["outer"] == ref:
                parents.append(n["inner"])
        for p in parents:
            if p:
                queue.append((p, ref, "hierarchy-or-declared-member-type"))
    assert not missing, missing
    payloads = {}
    for row in chosen.values():
        payloads.setdefault(row["container"], {})[row["entry"]] = suppliers[row["container"]].read(row["entry"])
    artifacts = []
    for i, (container, files) in enumerate(sorted(payloads.items())):
        path = checked_archive("genuine-minimal-dependency-" + str(i), files)
        artifacts.append(dict(path=relative(path), container=container, class_entries=len(files), sha256=sha(path.read_bytes())))
    report = dict(at=now(), kind="Direct selected-code/header seeds plus superclass/interface/member-type closure; deliberate javac-demand frontier, not complete transitive ABI/runtime proof",
        initial_conservative_plan="dependency-plan.json: 8726 entries and unrelated missing APIs; not used as compiler input",
        donors=list(chosen.values()), artifacts=artifacts, missing=missing, source_implementations_excluded=OWNERS,
        source_edges=selected_refs, platform_refs=sorted(platform), material_hypothesis=1,
        ambiguity_policy="No duplicate owner or versioned entry of any selected donor allowed", namespace_view="None yet; genuine unmodified entry bytes")
    write_json(OWN / "dependency-frontier.json", report)
    print(json.dumps(dict(donors=len(chosen), artifacts=artifacts), indent=2))

def second_deps():
    """Resolve real first-trial missing declarations without modifying donor bytes."""
    assert not (OWN / "dependency-frontier-02.json").exists()
    prior = json.loads((OWN / "dependency-frontier.json").read_text())
    diagnostics = (OWN / "invocations/hypothesis-01-target-compiler/stderr.txt").read_text()
    originals = pin("lunar-original.jar", "second-hypothesis-genuine-dependency-container")
    z = zipfile.ZipFile(io.BytesIO(originals))
    names = z.namelist()
    assert len(names) == len(set(names))
    provider = {n[:-6]: n for n in names if n.endswith(".class") and not n.startswith("META-INF/")}
    missing = sorted(set(re.findall(r"class file for ([\w.$]+) not found", diagnostics)))
    queue = deque((row["owner"], row["required_by"], "retained-first-hypothesis-donor") for row in prior["donors"])
    for name in missing:
        candidates = [owner for owner in provider if owner.replace("/", ".").replace("$", ".") == name]
        assert len(candidates) == 1, (name, candidates)
        queue.append((candidates[0], "hypothesis-01-real-javac-diagnostic", "observed-missing-declaration"))
    seed_headers = []
    hierarchy = deque(OWNERS)
    ancestors = set()
    while hierarchy:
        own = hierarchy.popleft()
        if own in ancestors or own.startswith(("java/", "javax/")):
            continue
        ancestors.add(own)
        h = header(z.read(provider[own]))
        seed_headers.append(own)
        hierarchy.extend(x for x in [h["parent"]] + h["interfaces"] if x)
    for own in seed_headers:
        h = header(z.read(provider[own]))
        for child in h["abi_refs"]:
            queue.append((child, own, "selected-source-ancestry-full-member-header-demand"))
    chosen = {}
    unresolved = {}
    while queue:
        own, parent, reason = queue.popleft()
        if own in chosen or own in OWNERS or own.startswith(("java/", "javax/", "jdk/", "sun/", "org/w3c/dom/", "org/xml/sax/")):
            continue
        if own not in provider:
            unresolved[own] = dict(required_by=parent, reason=reason)
            continue
        b = z.read(provider[own])
        h = header(b)
        chosen[own] = dict(owner=own, entry=provider[own], sha256=sha(b), length=len(b), container="lunar-original.jar", required_by=parent, reason=reason, header=h)
        parents = [h["parent"]] + h["interfaces"]
        if "$" in own:
            parents.append(own.rsplit("$", 1)[0])
        for n in h["nesting"]:
            if n["outer"] == own:
                parents.append(n["inner"])
        for p in parents:
            if p:
                queue.append((p, own, "hierarchy-or-declared-member-type"))
    collisions = sorted(own for own in chosen if any(other.startswith(own + "/") for other in chosen))
    payload = {r["entry"]: z.read(r["entry"]) for r in chosen.values()}
    archive = checked_archive("hypothesis-02-genuine-minimal-dependencies", payload)
    result = dict(at=now(), hypothesis_number=2, donors=list(chosen.values()), observed_missing_first_trial=missing,
        ancestry_full_header_seeds=seed_headers, unresolved=unresolved, collisions=collisions,
        source_implementations_excluded=OWNERS, byte_modification="None; unchanged genuine original entries",
        artifacts=[dict(path=relative(archive), container="lunar-original.jar", class_entries=len(payload), sha256=sha(archive.read_bytes()))])
    write_json(OWN / "dependency-frontier-02.json", result)
    print(json.dumps(dict(donors=len(payload), unresolved=unresolved, collisions=collisions), indent=2))

def complete_second():
    report = json.loads((OWN / "dependency-frontier-02.json").read_text())
    assert report["unresolved"] == {"lombok/Generated": {
        "required_by": Q + "/HHIICHROIRHHCIRCIIOCOOHICCRIOC", "reason": "selected-source-ancestry-full-member-header-demand"}}
    path = "decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar"
    b = pin(path, "genuine-minimal-missing-annotation-container")
    assert sha(b) == "14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998"
    with zipfile.ZipFile(io.BytesIO(b)) as z:
        assert len(z.namelist()) == len(set(z.namelist()))
        assert not any(n.startswith("META-INF/versions/") and n.endswith("/lombok/Generated.class") for n in z.namelist())
        data = z.read("lombok/Generated.class")
    artifact = checked_archive("hypothesis-02-genuine-lombok-generated-only", {"lombok/Generated.class": data})
    report["prior_unresolved"] = report.pop("unresolved")
    report["unresolved"] = {}
    report["external_donors"] = [dict(entry="lombok/Generated.class", container=path, container_sha256=sha(b), sha256=sha(data), length=len(data), header=header(data))]
    report["artifacts"].append(dict(path=relative(artifact), container=path, class_entries=1, sha256=sha(artifact.read_bytes())))
    report["observed_non_source_collision"] = "The single class/package collision is confined to binary declaration metadata; selected Java source names do not traverse it. No alias trial or byte rewriting is justified at this point."
    report["completed_utc"] = now()
    write_json(OWN / "dependency-frontier-02-initial.json", json.loads((OWN / "dependency-frontier-02.json").read_text()))
    write_json(OWN / "dependency-frontier-02.json", report)
    print(json.dumps(dict(donor_entries=72, archives=report["artifacts"]), indent=2))

def oracle(label, folder):
    output = OWN / "reports" / (label + "-strict-full.json")
    output.parent.mkdir(exist_ok=True)
    files = sorted(folder.rglob("*.class"))
    assert files
    for p in files:
        pin(p, "candidate-before-frozen-oracle")
    pin("lunar-original.jar", "original-before-frozen-oracle")
    pin("fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java", "frozen-oracle-source")
    code = native(label + "-strict", [J21 / "bin/java.exe", "-Xmx768m", "-cp", BUILD / "tools", "RecoveredClassVerifier",
        "--original", ROOT / "lunar-original.jar", "--recompiled", folder, "--output", output])
    result = json.loads(output.read_text(encoding="utf-8-sig"))
    assert sorted(x["entry"] for x in result["results"]) == sorted(p.relative_to(folder).as_posix() for p in files)
    print(json.dumps({k: result.get(k) for k in ("policy", "selected", "matched", "mismatched", "unresolved", "original_missing", "errors")}))
    return code, result

def compile_first(label="hypothesis-01"):
    selection = json.loads((OWN / "selection.json").read_text())
    deps = json.loads((OWN / ("dependency-frontier.json" if label == "hypothesis-01" else "dependency-frontier-02.json")).read_text())
    paths = [ROOT / r["path"] for r in deps["artifacts"]]
    sources = [ROOT / row["compiler_input"] for row in selection["units"]]
    if label != "hypothesis-01":
        new_sources = []
        for row, source in zip(selection["units"], sources):
            raw = source.read_bytes()
            new = OWN / "compiler-sources" / label / (row["owner"] + ".java")
            new.parent.mkdir(parents=True, exist_ok=True)
            new.write_bytes(raw)
            recovered = OWN / "sources" / label / (row["owner"] + ".java")
            recovered.parent.mkdir(parents=True, exist_ok=True)
            recovered.write_bytes(raw)
            new_sources.append(new)
        sources = new_sources
    out = BUILD / label / "raw"
    assert not out.exists()
    out.mkdir(parents=True)
    input_pins = []
    for p in paths + sources:
        b = pin(p, "actual-target-compiler-input")
        input_pins.append(dict(path=relative(p), sha256=sha(b), length=len(b)))
    argv = [J17 / "bin/javac.exe", "-J-Xmx768m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-verbose",
            "-sourcepath", BUILD / "empty-sourcepath", "-classpath", os.pathsep.join(map(str, paths)), "-d", out] + sources
    write_json(OWN / (label + "-preregistration.json"), dict(at=now(), hypothesis=selection["hypothesis"] if label == "hypothesis-01" else "Same witnessed repaired source bytes; exact first-javac missing declarations plus the selected source ancestry member headers expand the genuine dependency frontier. No replay of the insufficient first classpath.",
        compiler_argv=list(map(str, argv)), expanded_argument_files=[], actual_inputs=input_pins,
        expected_entries=selection["expected_original_entries"], witnesses=[
            dict(method="CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", original_date_descriptor="invocations/original-witness-0-javap/stdout.txt:66-79",
                 original_enum_descriptor_and_bound="invocations/original-witness-1-javap/stdout.txt:94-109",
                 genuine_superclass_bound="invocations/original-witness-4-javap/stdout.txt:648")],
        source_repair_predictions=["Renderer method must override the exact context-parameter descriptor and call the original renderer constructor.",
            "Enum owner Signature must include Enum<T> and the original settings-choice interface bound.",
            "HOLD/TOGGLE raw source should preserve complete enum lowering with the pinned JDK17."],
        namespace_policy="Unmodified genuine entry donor slice; no aliases or visibility rewrites.",
        failure_policy="Preserve all outputs and strict results; failed compiler outputs cannot qualify as accepted gains."))
    code = native(label + "-target-compiler", argv)
    payload = {p.relative_to(out).as_posix(): p.read_bytes() for p in out.rglob("*") if p.is_file()}
    archive = checked_archive(label + "-raw-classes", payload)
    classes = sorted(n for n in payload if n.endswith(".class"))
    write_json(OWN / "emissions" / (label + ".json"), dict(at=now(), compiler_numeric_exit=code,
        all_emitted_files=[dict(entry=n, sha256=sha(b), length=len(b)) for n, b in sorted(payload.items())],
        expected_original_entries=selection["expected_original_entries"], complete=classes == selection["expected_original_entries"],
        missing=sorted(set(selection["expected_original_entries"]) - set(classes)), unexpected=sorted(set(classes) - set(selection["expected_original_entries"])),
        archive=relative(archive), compiler_input_sources=[relative(p) for p in sources]))
    stages = []
    for name in classes:
        stages.append(dict(entry=name, ordered_stages=[dict(stage=stage, operation="NOOP; native compiler bytes unchanged", sha256=sha(payload[name]),
            archive=relative(archive), archive_member=name) for stage in ("raw-javac", "namespace", "synthetic-name", "frame", "final-candidate")]))
    write_json(OWN / "stage-links" / (label + ".json"), dict(transformer_invocations=0, rows=stages))
    if classes:
        oracle(label + "-raw", out)

if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("action", choices=["bootstrap", "read", "discover", "inspect-saved", "select", "dependency-plan", "prepare-native", "minimal-deps", "compile-first", "second-deps", "complete-second", "compile-second"])
    parser.add_argument("paths", nargs="*")
    args = parser.parse_args()
    if args.action == "bootstrap":
        bootstrap()
    elif args.action == "discover":
        discover()
    elif args.action == "inspect-saved":
        inspect_saved()
    elif args.action == "select":
        select_sources()
    elif args.action == "dependency-plan":
        dependency_plan()
    elif args.action == "prepare-native":
        prepare_native()
    elif args.action == "minimal-deps":
        minimal_deps()
    elif args.action == "compile-first":
        compile_first()
    elif args.action == "second-deps":
        second_deps()
    elif args.action == "compile-second":
        compile_first("hypothesis-02")
    elif args.action == "complete-second":
        complete_second()
    else:
        for path in args.paths:
            print("FILE", path)
            print(read_text(path))
