"""Task08: bounded, offline TIME_CHANGER setting-widget recovery evidence.

Only writes this task's directory and its optional owned build directory.
Never imports, loads, initializes, or executes target classes.
"""
from pathlib import Path
import collections
import datetime
import difflib
import hashlib
import json
import os
import re
import struct
import subprocess
import sys
import time
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
BUILD = ROOT / "fabric-mod/build/agent45-wave2/08-time-changer-recovery"
EV = OWN / "evidence"
J21 = Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
J17 = Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
JAR = ROOT / "lunar-original.jar"
JAR_SHA = "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"
NATIVE = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCCCRIOCCCOCOHHROCOICRIIHCICIC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
SETTING = "com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HRHHIHCRCCIORIOOIIHROOIIRHIOHH"
OWNER = "com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHRORCOIORCORROCIRORIIOROOCOHC"
VERIFIER = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"


def now():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def sha(data):
    return hashlib.sha256(data).hexdigest()


def rel(path):
    p = Path(path).resolve()
    return p.relative_to(ROOT).as_posix() if p.is_relative_to(ROOT) else str(p)


def owned(path):
    p = Path(path).resolve()
    assert p.is_relative_to(OWN) or p.is_relative_to(BUILD), str(p)
    return p


def write(path, data):
    p = owned(path)
    p.parent.mkdir(parents=True, exist_ok=True)
    with p.open("xb") as f:
        f.write(data)


def save(path, value):
    write(path, (json.dumps(value, indent=2, ensure_ascii=False) + "\n").encode("utf-8"))


def record(path):
    p = Path(path)
    b = p.read_bytes()
    return {"path": rel(p), "sha256": sha(b), "bytes": len(b)}


def pin(path, role):
    p = Path(path)
    b = p.read_bytes()
    EV.mkdir(parents=True, exist_ok=True)
    with (EV / "input-observations.jsonl").open("a", encoding="utf-8") as f:
        f.write(json.dumps({**record(p), "role": role, "observedUtc": now(),
                            "timing": "before scripted use; exploratory tool reads may precede pin"}) + "\n")
    return b


def load(path, role="saved evidence"):
    return json.loads(pin(path, role).decode("utf-8-sig"))


def native(label, argv, inputs=()):
    folder = EV / "commands" / label
    assert not folder.exists(), "Never replay a completed invocation"
    folder.mkdir(parents=True)
    argv = [str(a) for a in argv]
    pin(argv[0], "native executable")
    for path in inputs:
        pin(path, "explicit invocation input")
    driver = Path(__file__).read_bytes()
    snap = EV / "driver-revisions" / (sha(driver) + ".py")
    if not snap.exists():
        write(snap, driver)
    start = now()
    tick = time.perf_counter()
    proc = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=300)
    write(folder / "stdout.log", proc.stdout)
    write(folder / "stderr.log", proc.stderr)
    save(folder / "receipt.json", {"argv": argv, "cwd": str(ROOT), "startedUtc": start,
        "finishedUtc": now(), "elapsedSeconds": time.perf_counter() - tick,
        "exitCode": proc.returncode, "stdoutSha256": sha(proc.stdout),
        "stderrSha256": sha(proc.stderr), "driver": record(snap), "shell": False,
        "targetClassesLoadedOrExecuted": False})
    print(json.dumps({"command": label, "exitCode": proc.returncode}), flush=True)
    return proc


def manifest_classes(doc):
    for key in ["classes", "accepted", "entries", "rows"]:
        rows = doc.get(key)
        if isinstance(rows, list):
            assert all(isinstance(r, dict) and "entry" in r for r in rows), key
            return rows
    return []


def audit_admissions():
    tip = ROOT / "decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json"
    v10 = []
    path = tip
    while "coordinator-admissions-v10" in path.as_posix():
        d = load(path, "append-only admission ledger")
        c = d["contribution"]
        cp = ROOT / c["path"]
        cd = load(cp, "admitted contribution manifest")
        assert record(cp)["sha256"] == c["sha256"]
        v10.append((path, d, cp, cd))
        prev = d["previous"]
        path = ROOT / prev["path"]
        assert record(path)["sha256"] == prev["sha256"]
    v9 = load(path, "v9 cumulative admission boundary")
    baseline = v9["baseline"]
    bp = ROOT / baseline["path"]
    bd = load(bp, "frozen 502-identity baseline")
    assert record(bp)["sha256"] == baseline["sha256"]
    admitted = {}
    stages = []

    def add(rows, origin):
        for row in rows:
            e = row["entry"]
            assert e not in admitted, "Duplicate admission: " + e
            pipeline = row.get("pipeline", row.get("classification"))
            if pipeline == "ordinary-untouched-javac-output":
                pipeline = "ordinary"
            admitted[e] = {"entry": e, "pipeline": pipeline,
                           "manifest": rel(origin)}

    add(manifest_classes(bd), bp)
    assert len(admitted) == 502
    for c in v9["contributions"]:
        cp = ROOT / c["path"]
        cd = load(cp, "v9 admitted manifest")
        rows = manifest_classes(cd)
        assert len(rows) == c["new_ordinary"] + c["new_adapted"]
        add(rows, cp)
        stages.append({"scope": c["scope"], "manifest": record(cp), "count": len(rows)})
    assert len(admitted) == v9["current"]["union"] == 598
    for ledger, d, cp, cd in reversed(v10):
        assert len(admitted) == d["previous"]["union"]
        rows = manifest_classes(cd)
        assert len(rows) == d["contribution"]["new_union"]
        add(rows, cp)
        assert len(admitted) == d["current"]["union"]
        stages.append({"ledger": record(ledger), "manifest": record(cp), "count": len(rows)})
    assert len(admitted) == 663
    pipelines = dict(collections.Counter(r["pipeline"] for r in admitted.values()))
    assert pipelines == {"ordinary": 331, "adapted": 332}, pipelines
    assert OWNER + ".class" not in admitted
    assert SETTING + ".class" in admitted
    selected = {OWNER, NATIVE, SETTING}
    candidate_mentions = []
    for cp in sorted((ROOT / "decompiled/roundtrip-candidates").glob("*/accepted-classes.json")):
        cd = json.loads(cp.read_text(encoding="utf-8-sig"))
        rows = manifest_classes(cd)
        matches = [r["entry"] for r in rows if r.get("entry", "").removesuffix(".class") in selected]
        if matches:
            pin(cp, "relevant existing candidate acceptance record")
            candidate_mentions.append({"manifest": record(cp), "selectedMentions": matches,
                                       "status": cd.get("status")})
    save(EV / "admission-audit.json", {"tip": record(tip), "baseline": record(bp),
        "reconstructedUnion": len(admitted), "pipelines": pipelines, "stages": stages,
        "admittedIdentities": sorted(admitted.values(), key=lambda x: x["entry"]),
        "selectedWidgetAdmitted": False, "nativeModuleAdmitted": NATIVE + ".class" in admitted,
        "existingTimeSettingAdmission": admitted[SETTING + ".class"],
        "existingCandidateMentions": candidate_mentions,
        "limit": "Audits saved admission identities, not the original validity of every historical proof."})


def inspect():
    assert not BUILD.exists() and not (EV / "selection.json").exists()
    audit_admissions()
    assert sha(pin(JAR, "original archive")) == JAR_SHA
    with zipfile.ZipFile(JAR) as z:
        names = z.namelist()
        assert len(names) == len(set(names))
        closure = sorted(n for n in names if n == OWNER + ".class" or
                         n.startswith(OWNER + "$") and n.endswith(".class"))
        assert closure == [OWNER + ".class"], closure
        original = []
        for n in closure:
            b = z.read(n)
            write(OWN / "original-closure" / n, b)
            original.append({"entry": n, "sha256": sha(b), "bytes": len(b),
                             "majorVersion": int.from_bytes(b[6:8], "big")})
    sources = []
    for role, owner in [("widget", OWNER), ("native-module-navigation", NATIVE), ("admitted-time-setting-navigation", SETTING)]:
        for kind in ["raw", "readable"]:
            p = ROOT / "decompiled/render-complete" / kind / (owner + ".java")
            b = pin(p, role + " " + kind + " source")
            dest = OWN / "source-inputs" / kind / (owner + ".java")
            write(dest, b)
            sources.append({"role": role, "kind": kind, "input": record(p), "snapshot": record(dest)})
    save(EV / "selection.json", {"moduleId": "TIME_CHANGER", "selectedOwner": OWNER,
        "selectionReason": "Dedicated native DATE/time setting widget reached from the TIME_CHANGER timeChangerTime setting; complete unadmitted one-class helper closure.",
        "completeOriginalClosure": original, "sources": sources,
        "excludedAdmittedSetting": SETTING, "nativeModule": NATIVE,
        "noRuntimeOrFabricParityClaim": True})
    BUILD.mkdir(parents=True)
    (BUILD / "empty-sourcepath").mkdir()
    (BUILD / "tools").mkdir()
    for jdk in [J17, J21]:
        for part in ["release", "bin/java.exe", "bin/javac.exe", "bin/javap.exe", "lib/modules", "lib/ct.sym"]:
            pin(jdk / part, "local JDK input")
    native("01-javac-version", [J17 / "bin/javac.exe", "-version"])
    native("02-java-version", [J21 / "bin/java.exe", "-version"])
    for label, owner in [("03-original-widget-javap", OWNER), ("04-original-setting-javap", SETTING), ("05-original-module-javap", NATIVE)]:
        assert native(label, [J21 / "bin/javap.exe", "-J-Xmx256m", "-p", "-c", "-s", "-v", "-classpath", JAR, owner.replace("/", ".")], [JAR]).returncode == 0
    print("inspection complete", flush=True)


def emitted(folder):
    return [{"entry": p.relative_to(folder).as_posix(), **record(p)}
            for p in sorted(folder.rglob("*.class"))]


def strict(label, folder):
    report = EV / "reports" / (label + ".json")
    assert not report.exists()
    rows = emitted(folder)
    result = native(label + "-strict", [J21 / "bin/java.exe", "-Xmx512m", "-cp", BUILD / "tools",
        "RecoveredClassVerifier", "--original", JAR, "--recompiled", folder, "--output", report],
        [JAR, VERIFIER, *[ROOT / r["path"] for r in rows]])
    doc = load(report)
    assert doc["policy"] == "resolved-class-structure-v1"
    assert {r["entry"] for r in rows} == {r["entry"] for r in doc["results"]}
    summary = {k: doc[k] for k in ["selected", "matched", "mismatched", "unresolved", "original_missing"]}
    print(json.dumps({"stage": label, **summary}), flush=True)
    save(EV / "reports" / (label + "-summary.json"), {**summary, "exitCode": result.returncode,
        "report": record(report), "results": doc["results"]})
    return doc


def compile01():
    upstream = ROOT / "decompiled/roundtrip-candidates/lifecycle-settings-v10/archives/hypothesis-01-genuine-dependencies.zip"
    receipt = ROOT / "decompiled/roundtrip-candidates/lifecycle-settings-v10/evidence/archive-receipts/hypothesis-01-genuine-dependencies.json"
    prior = load(receipt, "existing genuine dependency slice receipt")
    assert sha(pin(upstream, "existing original declaration slice")) == prior["sha256"]
    deps = {}
    with zipfile.ZipFile(upstream) as z, zipfile.ZipFile(JAR) as original:
        assert sorted(z.namelist()) == [r["entry"] for r in prior["members"]]
        for r in prior["members"]:
            n = r["entry"]
            b = z.read(n)
            assert sha(b) == r["sha256"] and b == original.read(n)
            if n == OWNER + ".class" or n.startswith(OWNER + "$"):
                continue
            deps[n] = b
        # The selected helper's actual parameter class was excluded from an old
        # settings compilation; add only its genuine original declaration.
        for n in [SETTING + ".class"]:
            deps[n] = original.read(n)
    dest = OWN / "dependencies/genuine-original-without-widget.jar"
    dest.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(dest, "x", zipfile.ZIP_DEFLATED) as z:
        for n, b in sorted(deps.items()):
            z.writestr(n, b)
    with zipfile.ZipFile(dest) as z:
        assert z.testzip() is None and set(z.namelist()) == set(deps)
        assert OWNER + ".class" not in z.namelist()
        for n, b in deps.items():
            assert z.read(n) == b
    save(EV / "dependency-supplier-audit.json", {"upstream": record(upstream), "upstreamReceipt": record(receipt),
        "classpath": [record(dest)], "count": len(deps), "selectedImplementationOverlap": [],
        "allMembersReadbackEqualToOriginalJar": True, "runtimeDependencyClosure": False,
        "members": [{"entry": n, "sha256": sha(b), "bytes": len(b)} for n, b in sorted(deps.items())]})
    raw = OWN / "source-inputs/raw" / (OWNER + ".java")
    source = OWN / "sources-01" / (OWNER + ".java")
    write(source, pin(raw, "unmodified raw CFR helper source"))
    tool_source = OWN / "helper-sources/RecoveredClassVerifier.java"
    write(tool_source, pin(VERIFIER, "unchanged strict verifier source"))
    assert native("06-compile-verifier", [J21 / "bin/javac.exe", "-J-Xmx512m", "--release", "17",
        "-proc:none", "-implicit:none", "-g:none", "-sourcepath", BUILD / "empty-sourcepath",
        "-d", BUILD / "tools", tool_source], [tool_source]).returncode == 0
    out = BUILD / "trial-01/raw"
    out.mkdir(parents=True)
    argv = [J17 / "bin/javac.exe", "-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none",
            "-g:none", "-encoding", "UTF-8", "-verbose", "-sourcepath", BUILD / "empty-sourcepath",
            "-cp", dest, "-d", out, source]
    save(EV / "trial-01-preregistration.json", {"argv": list(map(str, argv)), "source": record(source),
        "sourceMatchesUpstreamBytes": source.read_bytes() == raw.read_bytes(), "classpath": [record(dest)],
        "expectedCompleteClosure": [OWNER + ".class"], "transforms": []})
    proc = native("07-trial-01-compile", argv, [source, dest])
    rows = emitted(out)
    save(EV / "trial-01-emission.json", {"compilerExitCode": proc.returncode, "classes": rows,
        "completeSelectedClosure": [r["entry"] for r in rows] == [OWNER + ".class"]})
    if rows:
        strict("trial-01-raw", out)


def class_info(data):
    """Read class constants/declaration descriptors/hierarchy; never define a class."""
    pos = 8

    def u1():
        nonlocal pos
        value = data[pos]
        pos += 1
        return value

    def u2():
        nonlocal pos
        value = struct.unpack_from(">H", data, pos)[0]
        pos += 2
        return value

    def u4():
        nonlocal pos
        value = struct.unpack_from(">I", data, pos)[0]
        pos += 4
        return value

    cp = [None] * u2()
    idx = 1
    while idx < len(cp):
        tag = u1()
        if tag == 1:
            length = u2()
            cp[idx] = (tag, data[pos:pos + length].decode("utf-8", errors="replace"))
            pos += length
        elif tag in [7, 8, 16, 19, 20]:
            cp[idx] = (tag, u2())
        elif tag in [3, 4, 9, 10, 11, 12, 17, 18]:
            pos += 4
        elif tag in [5, 6]:
            pos += 8
            idx += 1
        elif tag == 15:
            pos += 3
        else:
            raise AssertionError("unknown constant tag " + str(tag))
        idx += 1

    def utf(index):
        assert cp[index][0] == 1
        return cp[index][1]

    def name(index):
        return utf(cp[index][1])

    u2()  # access
    this = name(u2())
    superclass = u2()
    hierarchy = {name(superclass)} if superclass else set()
    hierarchy.update(name(u2()) for _ in range(u2()))
    descriptors = []

    def attributes():
        nonlocal pos
        for _ in range(u2()):
            attr = utf(u2())
            size = u4()
            start = pos
            if attr == "Signature":
                descriptors.append(utf(u2()))
            pos = start + size

    for _kind in ["fields", "methods"]:
        for _ in range(u2()):
            u2()
            u2()
            descriptors.append(utf(u2()))
            attributes()
    attributes()
    assert pos == len(data)
    declared = {n for d in descriptors for n in re.findall(r"L([^;<:]+)", d)}
    constants = {name(i) for i, c in enumerate(cp) if c and c[0] == 7}
    return {"owner": this, "hierarchy": hierarchy, "declaredTypes": declared, "constantClasses": constants}


def compile02():
    source = OWN / "sources-01" / (OWNER + ".java")
    raw = pin(source, "unchanged second-trial raw CFR input").decode("utf-8-sig")
    first_jar = OWN / "dependencies/genuine-original-without-widget.jar"
    with zipfile.ZipFile(first_jar) as z:
        deps = {n: z.read(n) for n in z.namelist()}
    with zipfile.ZipFile(JAR) as z:
        names = set(z.namelist())
        info = class_info(z.read(OWNER + ".class"))
        direct = set(info["constantClasses"]) | set(info["declaredTypes"])
        direct.update(s.replace(".", "/") for s in re.findall(r"^import ([\w.]+);", raw, re.M))
        direct.discard(OWNER)
        direct = {s for s in direct if s + ".class" in names}
        added = {}
        expanded = set(direct)
        for o in sorted(direct):
            ci = class_info(z.read(o + ".class"))
            expanded.update(ci["declaredTypes"])
            expanded.update(ci["hierarchy"])
        queue = sorted(expanded)
        visited = set()
        while queue:
            o = queue.pop()
            if o in visited or o == OWNER or o + ".class" not in names:
                continue
            visited.add(o)
            assert len(visited) <= 1200, "bounded declaration dependency slice exceeded"
            n = o + ".class"
            b = z.read(n)
            ci = class_info(b)
            assert ci["owner"] == o
            if n not in deps:
                added[n] = b
            deps[n] = b
            queue.extend(ci["hierarchy"] - visited)
        assert OWNER + ".class" not in deps
    depjar = OWN / "dependencies/genuine-original-expanded-without-widget.jar"
    with zipfile.ZipFile(depjar, "x", zipfile.ZIP_DEFLATED) as z:
        for n, b in sorted(deps.items()):
            z.writestr(n, b)
    with zipfile.ZipFile(depjar) as z, zipfile.ZipFile(JAR) as original:
        assert z.testzip() is None
        for n in z.namelist():
            assert z.read(n) == original.read(n)
    save(EV / "dependency-expansion-02.json", {"baseline": record(first_jar), "classpath": [record(depjar)],
        "directOwners": sorted(direct), "algorithm": "Selected helper's class constants, declaration descriptors and imports; one hop of declaration/signature types; recursively only superclass/interface declarations. At most 1200 visited owners.",
        "dependencyCount": len(deps), "addedCount": len(added), "selectedImplementationExcluded": True,
        "allMembersReadbackEqualToOriginalJar": True,
        "members": [{"entry": n, "sha256": sha(b), "bytes": len(b)} for n, b in sorted(deps.items())]})
    out = BUILD / "trial-02/raw"
    out.mkdir(parents=True)
    argv = [J17 / "bin/javac.exe", "-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none",
            "-g:none", "-encoding", "UTF-8", "-verbose", "-sourcepath", BUILD / "empty-sourcepath",
            "-cp", depjar, "-d", out, source]
    save(EV / "trial-02-preregistration.json", {"argv": list(map(str, argv)), "source": record(source),
        "sourceChangesSinceTrial01": [], "classpath": [record(depjar)],
        "expectedCompleteClosure": [OWNER + ".class"]})
    proc = native("08-trial-02-compile", argv, [source, depjar])
    rows = emitted(out)
    save(EV / "trial-02-emission.json", {"compilerExitCode": proc.returncode, "classes": rows,
        "completeSelectedClosure": [r["entry"] for r in rows] == [OWNER + ".class"]})
    if rows:
        strict("trial-02-raw", out)


def compile03():
    source = OWN / "sources-01" / (OWNER + ".java")
    depjar = OWN / "dependencies/genuine-original-expanded-without-widget.jar"
    extra_owner = "com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
    extra = OWN / "dependencies/overload-base-declaration.jar"
    with zipfile.ZipFile(JAR) as z:
        b = z.read(extra_owner + ".class")
        assert class_info(b)["hierarchy"] == {"java/lang/Object"}
    with zipfile.ZipFile(extra, "x", zipfile.ZIP_DEFLATED) as z:
        z.writestr(extra_owner + ".class", b)
    save(EV / "dependency-expansion-03.json", {"missingTypeDiagnostic":
        "evidence/commands/08-trial-02-compile/stderr.log:114-117", "additionalClasspath": record(extra),
        "members": [{"entry": extra_owner + ".class", "sha256": sha(b), "bytes": len(b)}],
        "basis": "Original overload parameter/base declaration; exact original bytes; superclass java/lang/Object."})
    out = BUILD / "trial-03/raw"
    out.mkdir(parents=True)
    argv = [J17 / "bin/javac.exe", "-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none",
            "-g:none", "-encoding", "UTF-8", "-verbose", "-sourcepath", BUILD / "empty-sourcepath",
            "-cp", os.pathsep.join(map(str, [depjar, extra])), "-d", out, source]
    save(EV / "trial-03-preregistration.json", {"argv": list(map(str, argv)), "source": record(source),
        "sourceChangesSinceTrial01": [], "classpath": [record(depjar), record(extra)],
        "expectedCompleteClosure": [OWNER + ".class"]})
    proc = native("09-trial-03-compile", argv, [source, depjar, extra])
    rows = emitted(out)
    save(EV / "trial-03-emission.json", {"compilerExitCode": proc.returncode, "classes": rows,
        "completeSelectedClosure": [r["entry"] for r in rows] == [OWNER + ".class"]})
    if rows:
        strict("trial-03-raw", out)
        native("10-trial-03-raw-javap", [J21 / "bin/javap.exe", "-J-Xmx256m", "-p", "-c", "-s", "-v",
            "-classpath", out, OWNER.replace("/", ".")], [ROOT / r["path"] for r in rows])


def adapt():
    """Use unchanged, candidate-only adapters; retain every raw failing report."""
    raw = BUILD / "trial-03/raw"
    emission = load(EV / "trial-03-emission.json")
    assert emission["compilerExitCode"] == 0 and emission["completeSelectedClosure"]
    asm = [ROOT / "decompiled/roundtrip-candidates/hud-editor-v5/dependencies" / n
           for n in ["asm-9.8.jar", "asm-commons-9.8.jar", "asm-tree-9.8.jar", "asm-analysis-9.8.jar"]]
    helpers = []
    for name in ["RestoreSyntheticMethodNames", "PruneDeadFrameLocals"]:
        original = ROOT / "fabric-mod/tools/deobfuscation" / (name + ".java")
        copied = OWN / "helper-sources" / (name + ".java")
        write(copied, pin(original, "unchanged existing candidate-only adapter"))
        helpers.append(copied)
    for a in asm:
        pin(a, "helper-only ASM dependency; never target classpath")
    cp = os.pathsep.join(map(str, [BUILD / "tools", *asm]))
    assert native("11-compile-existing-adapters", [J21 / "bin/javac.exe", "-J-Xmx512m", "--release", "17",
        "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", BUILD / "empty-sourcepath",
        "-cp", os.pathsep.join(map(str, asm)), "-d", BUILD / "tools", *helpers], [*helpers, *asm]).returncode == 0
    original_javap = (EV / "commands/03-original-widget-javap/stdout.log").read_text(encoding="utf-8", errors="replace")
    raw_javap = (EV / "commands/10-trial-03-raw-javap/stdout.log").read_text(encoding="utf-8", errors="replace")
    assert "private boolean RHRIIIOICIOOICOHOIHHIIRORHORIR(float, float, int);" in original_javap
    assert "private boolean lambda$new$0(float, float, int);" in raw_javap
    assert re.search(r"private boolean RHRIIIOICIOOICOHOIHHIIRORHORIR.*?flags: \(0x1002\)", original_javap, re.S)
    assert re.search(r"private boolean lambda\$new\$0.*?flags: \(0x1002\)", raw_javap, re.S)
    mapping = OWN / "synthetic-method-names.tsv"
    write(mapping, ("synthetic-method-names-v1\nclass\t" + OWNER + "\t" +
        record(raw / (OWNER + ".class"))["sha256"] + "\nmethod\t" + OWNER +
        "\tlambda$new$0\tRHRIIIOICIOOICOHOIHHIIRORHORIR\t(FFI)Z\t1002\n").encode("utf-8"))
    save(EV / "adapter-preregistration.json", {
        "sourceRepairs": [], "identityRule": record(mapping),
        "identityBasis": "One constructor bootstrap: original implementation RHRIIIOICIOOICOHOIHHIIRORHORIR(FFI)Z and javac lambda$new$0(FFI)Z are both ACC_PRIVATE|ACC_SYNTHETIC, same branch/instruction sequence. Restore the original identity and typed bootstrap references only.",
        "frameBasis": "Original getHeight()F chops dead receiver before return; original synthetic (FFI)Z false-return frame has no live locals. Use existing candidate-only liveness analysis uniformly, without original code/frames input.",
        "transformers": [record(p) for p in helpers], "helperClasspath": [record(a) for a in asm],
        "originalCodeOrFramesGrafted": False, "namespaceAdaptation": False,
        "stages": ["unmodified javac -> strict failure retained", "synthetic original identity restored -> strict", "candidate liveness frame pruning -> strict"]})
    named = BUILD / "trial-03/named"
    assert native("12-restore-synthetic-identity", [J21 / "bin/java.exe", "-Xmx512m", "-cp", cp,
        "RestoreSyntheticMethodNames", raw, mapping, named, EV / "synthetic-identity-audit.json"],
        [mapping, *helpers, raw / (OWNER + ".class"), *asm]).returncode == 0
    strict("trial-03-named", named)
    snapshot = BUILD / "trial-03/named-frame-inputs.tsv"
    assert native("13-snapshot-frame-input", [J21 / "bin/java.exe", "-Xmx512m", "-cp", cp,
        "PruneDeadFrameLocals", "--snapshot", "--input", named, "--report", snapshot],
        [named / (OWNER + ".class"), helpers[1], *asm]).returncode == 0
    final = BUILD / "trial-03/final"
    prune_report = BUILD / "trial-03/frame-prune-audit.json"
    assert native("14-prune-dead-frame-locals", [J21 / "bin/java.exe", "-Xmx512m", "-cp", cp,
        "PruneDeadFrameLocals", "--input", named, "--expect-input", snapshot, "--source", helpers[1],
        "--encoding", "compact", "--output", final, "--report", prune_report],
        [snapshot, named / (OWNER + ".class"), helpers[1], *asm]).returncode == 0
    write(EV / "named-frame-inputs.tsv", snapshot.read_bytes())
    write(EV / "frame-prune-audit.json", prune_report.read_bytes())
    strict("trial-03-final", final)
    native("15-trial-03-final-javap", [J21 / "bin/javap.exe", "-J-Xmx256m", "-p", "-c", "-s", "-v",
        "-classpath", final, OWNER.replace("/", ".")], [final / (OWNER + ".class")])
    save(EV / "adapter-stage-emissions.json", {"raw": emitted(raw), "named": emitted(named), "final": emitted(final)})


if __name__ == "__main__":
    {"inspect": inspect, "compile01": compile01, "compile02": compile02, "compile03": compile03, "adapt": adapt}[sys.argv[1]]()
