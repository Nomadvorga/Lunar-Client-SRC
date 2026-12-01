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


def finish():
    assert not (OWN / "result.json").exists() and not (OWN / "REPORT.md").exists()
    final = load(EV / "reports/trial-03-final-summary.json")
    assert (final["selected"], final["matched"], final["mismatched"], final["unresolved"], final["original_missing"]) == (1, 1, 0, 0, 0)
    assert final["exitCode"] == 0
    admission = load(EV / "admission-audit.json")
    assert admission["reconstructedUnion"] == 663 and not admission["selectedWidgetAdmitted"]
    stages = load(EV / "adapter-stage-emissions.json")
    expected = [OWNER + ".class"]
    for stage, rows in stages.items():
        assert [r["entry"] for r in rows] == expected
        for r in rows:
            assert record(ROOT / r["path"])["sha256"] == r["sha256"]
    archives = []
    for stage in ["raw", "named", "final"]:
        folder = BUILD / "trial-03" / stage
        archive = OWN / "artifacts" / ("trial-03-" + stage + "-complete-closure.zip")
        archive.parent.mkdir(parents=True, exist_ok=True)
        with zipfile.ZipFile(archive, "x", zipfile.ZIP_DEFLATED) as z:
            for p in sorted(folder.rglob("*.class")):
                z.writestr(p.relative_to(folder).as_posix(), p.read_bytes())
        with zipfile.ZipFile(archive) as z:
            assert z.namelist() == expected and z.testzip() is None
            for n in z.namelist():
                assert z.read(n) == (folder / n).read_bytes()
        archives.append({"stage": stage, "archive": record(archive), "members": stages[stage], "readbackVerified": True})
    save(EV / "closure-archives.json", archives)
    source = OWN / "sources-01" / (OWNER + ".java")
    upstream = ROOT / "decompiled/render-complete/raw" / (OWNER + ".java")
    assert source.read_bytes() == upstream.read_bytes()
    save(EV / "source-fidelity.json", {"compilerSource": record(source), "upstreamRaw": record(upstream),
        "sourceRepairs": [], "byteIdenticalSourceInput": True,
        "originalSourceTextIdentityProven": False, "finalOriginalBinaryIdentitiesPreserved": True})
    ui = "com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/"
    render = "com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR"
    save(EV / "bytecode-boundaries.json", {"confidence": "Exact static bytecode operands and complete-class strict comparison; no runtime activation proof.",
        "boundaries": [
            {"owner": NATIVE, "method": "<init>", "descriptor": "()V", "offsets": [6, 10, 12, 18, 22, 28, 31],
             "fact": "Constructs timeChangerTime with default 12000, minimum 0, maximum 24000 and stores the native DATE/time option.",
             "javap": "evidence/commands/05-original-module-javap/stdout.log:482-501", "navigationSourceLines": [29, 29]},
            {"owner": SETTING, "method": "<init>", "descriptor": "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V",
             "offsets": [2, 9], "fact": "Passes DATE option kind and supplied bounds to genuine numeric option superclass.",
             "javap": "evidence/commands/04-original-setting-javap/stdout.log:40-54", "navigationSourceLines": [14, 16]},
            {"owner": SETTING, "method": "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
             "descriptor": "(L" + ui + "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)L" + ui + "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRHHIHCRCCIORIOOIIHROOIIRHIOHH;",
             "offsets": [0, 6, 9], "fact": "Constructs and returns the selected widget with the original time option and UI parent.",
             "javap": "evidence/commands/04-original-setting-javap/stdout.log:66-79", "navigationSourceLines": [19, 21]},
            {"owner": OWNER, "method": "<init>", "descriptor": "(L" + SETTING + ";L" + ui + "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V",
             "offsets": [3, 11, 22, 35, 43, 48, 53], "fact": "Builds genuine sun/moon resources and slider, stores option and binds one (FFI)Z pointer callback.",
             "javap": "evidence/commands/03-original-widget-javap/stdout.log:189-230", "navigationSourceLines": [17, 30]},
            {"owner": OWNER, "method": "RHRIIIOICIOOICOHOIHHIIRORHORIR", "descriptor": "(FFI)Z",
             "offsets": [6, 9, 19, 22, 23, 24], "fact": "Hit-tests slider; delegates click and returns its boolean only on hit; returns false otherwise.",
             "javap": "evidence/commands/03-original-widget-javap/stdout.log:502-538", "navigationSourceLines": [25, 30]},
            {"owner": OWNER, "method": "getHeight", "descriptor": "()F", "offsets": [7, 10, 13, 17, 19],
             "fact": "Returns 0.0f when time option is hidden and 30.0f otherwise.",
             "javap": "evidence/commands/03-original-widget-javap/stdout.log:265-285", "navigationSourceLines": [39, 42]},
            {"owner": OWNER, "method": "CRRRHIIOROHIIOHRHHHRHOHIHCROHC", "descriptor": "(L" + render + ";FFZ)V",
             "offsets": [0, 27, 55, 95], "fact": "Native settings-row draw method, with original text/icon/marker operands retained. It is not a recovered Fabric lifecycle hook.",
             "javap": "evidence/commands/03-original-widget-javap/stdout.log:306-360", "navigationSourceLines": [54, 63]}
        ]})
    commands = []
    for p in sorted((EV / "commands").glob("*/receipt.json")):
        d = json.loads(p.read_text(encoding="utf-8"))
        assert sha((p.parent / "stdout.log").read_bytes()) == d["stdoutSha256"]
        assert sha((p.parent / "stderr.log").read_bytes()) == d["stderrSha256"]
        assert record(ROOT / d["driver"]["path"])["sha256"] == d["driver"]["sha256"]
        commands.append({"label": p.parent.name, "receipt": record(p), "argv": d["argv"], "exitCode": d["exitCode"]})
    assert len(commands) == 18, len(commands)
    save(EV / "executed-commands.json", {"nativeCommands": commands,
        "pythonEntrypoints": [
            {"command": "py -3 decompiled/agent45-wave2/08-time-changer-recovery/recover.py inspect", "exits": [1, 1, 1, 0],
             "limit": "First three attempts stopped in saved-ledger schema reconciliation before any native invocation; no compiler/target output existed. Complete shell output remains in session history."},
            *[{"command": "py -3 decompiled/agent45-wave2/08-time-changer-recovery/recover.py " + phase, "exit": 0}
              for phase in ["compile01", "compile02", "compile03", "adapt"]],
            {"command": "py -3 decompiled/agent45-wave2/08-time-changer-recovery/recover.py finish",
             "role": "current final evidence/archive/inventory write; no native invocation"}],
        "exploratoryPreflightLimits": "Default python alias failed (exit 1); py -3 resolved Python 3.14.5. One exploratory inline Python command had a SyntaxError before reading data. These are not compiler failures or target measurements."})
    dep_count = load(EV / "dependency-expansion-02.json")["dependencyCount"] + 1
    observations = [json.loads(line) for line in (EV / "input-observations.jsonl").read_text(encoding="utf-8").splitlines()]
    unique = {}
    for row in observations:
        if row["path"] in unique:
            assert unique[row["path"]]["sha256"] == row["sha256"], "Input changed during work"
        unique[row["path"]] = row
    checked = []
    for p, row in sorted(unique.items()):
        actual = record(ROOT / p if not Path(p).is_absolute() else Path(p))
        assert actual["sha256"] == row["sha256"] and actual["bytes"] == row["bytes"]
        checked.append(actual)
    assert record(JAR)["sha256"] == JAR_SHA
    save(EV / "final-input-recheck.json", {"at": now(), "observationCount": len(observations),
        "uniqueInputCount": len(checked), "allRecheckedUnchanged": True, "inputs": checked})
    original_record = record(OWN / "original-closure" / (OWNER + ".class"))
    compiler_source = record(source)
    tip = admission["tip"]
    verifier = record(VERIFIER)
    report = f"""# Task08 — native TIME_CHANGER helper recovery

**Result: one newly proven adapted helper identity, pending coordinator review; no shared admission change.**

The complete selected closure passes the unchanged `resolved-class-structure-v1` oracle: **1 selected, 1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original-missing** (native exit 0). This is the dedicated native time-setting widget. The TIME_CHANGER module and its mode enum were not recovered by this task.

## Identity, selection and prior evidence

Selected original binary owner:

```text
{OWNER}
```

The original JAR contains exactly this class and no `$` nested classes in its owner closure: 3 fields, 9 methods, class version 61. The class SHA-256 is `{original_record['sha256']}` ({original_record['bytes']} bytes). Original JAR SHA-256 was checked before inspection and again at finish: `{JAR_SHA}`.

`evidence/admission-audit.json` reconstructs the saved 502-class baseline, cumulative v9 contributions and every v10 admission through admissions-016: **663 distinct identities, 331 ordinary + 332 adapted, no duplicate identity**. All v10 predecessor/contribution hashes and the frozen v8 baseline hash were verified. The selected widget and native module are absent; the DATE/time option `{SETTING}` is already admitted from lifecycle-settings-v9 and was not claimed again. Existing top-level candidate acceptance manifests were inspected for these exact identities. The widget also appears as an original dependency in the existing lifecycle/settings evidence; this does not admit it as a source recovery. This audit checks saved identity membership, not all historical proof validity.

## Original-bytecode binding

`evidence/bytecode-boundaries.json` records exact owners, full descriptors, offsets and supporting source ranges. Fresh `javap -p -c -s -v` witnesses are retained for the native module, admitted time option and selected helper.

- Native module `<init>()V`, offsets 6–31: constructs `timeChangerTime` with default 12000, minimum 0 and maximum 24000, then stores its DATE/time option.
- DATE/time option constructor, offsets 2 and 9: supplies `DATE` to its numeric superclass.
- DATE/time option UI factory, offsets 0/6/9: constructs this exact widget with the original option and parent, then returns it.
- Widget constructor, offsets 3–56: superclass initialization, genuine sun/moon resource IDs, slider construction, option store and one callback registration. Its unique bootstrap links to `RHRIIIOICIOOICOHOIHHIIRORHORIR(FFI)Z`.
- Widget callback, offsets 6/9/19/22/23/24: hit-test, conditional delegation, delegated boolean or false. `getHeight()F`, offsets 7–19: 0.0f for hidden option, otherwise 30.0f.

This is a native settings-row helper. These operands do not establish callback execution, module activation, UI appearance or a Fabric hook.

## Isolated compilation and comparison

The compiler source is byte-for-byte the raw CFR source, with **zero source repairs**: `{compiler_source['sha256']}`. Both raw and readable navigation inputs are snapshotted under `source-inputs/`; only the raw widget is compiled. The actual source is `sources-01/{OWNER}.java`.

Target compiler: **Adoptium javac 17.0.19**. Runtime for static helpers/disassembly: **Adoptium 21.0.11+10**. Exact binary/release/modules/ct.sym hashes are in input observations and the final input recheck. Target options:

```text
-J-Xmx512m --release 17 -proc:none -implicit:none -g:none -encoding UTF-8 -verbose
-sourcepath <owned empty-sourcepath> -cp <owned original-declaration slices> -d <owned trial directory>
```

No Gradle, annotation processing, implicit source compilation, synthesized dependency stubs, target launch or native library load was used. The final compiler classpath contains **{dep_count} genuine original declaration class files**, byte-checked against the JAR, with the selected implementation excluded. ASM is used only on the static adapter tool classpath.

| Stage | Native exit | Emission / strict result |
| --- | ---: | --- |
| Trial 01, reused 90-class declaration slice | 1 | 20 missing-dependency diagnostics; 0 emitted classes |
| Trial 02, expanded 143-class declaration slice | 1 | 1 missing overload/base declaration; 0 emitted classes |
| Trial 03, unchanged source + one original base declaration | 0 | Exactly one emitted class; full owner closure |
| Trial 03 raw strict | 1 | 0 MATCH / 1 MISMATCH / 0 UNRESOLVED |
| Original synthetic identity restored, strict | 1 | Only two StackMapTable facts still differ |
| Candidate-only dead-local pruning, strict | 0 | **1 MATCH / 0 MISMATCH / 0 UNRESOLVED** |

The raw discrepancy includes javac's synthetic `lambda$new$0(FFI)Z` name. The original-bytecode bootstrap and equal private/synthetic access mask 0x1002 independently identify the destination `RHRIIIOICIOOICOHOIHHIIRORHORIR(FFI)Z`. The existing unchanged `RestoreSyntheticMethodNames` tool restores that exact original declaration and typed references. It checks a bijective inverse; it does not change flags or graft code/frames. No class or descriptor is renamed.

The name-restored strict report has exactly two remaining facts: the frame table of `getHeight()F` and the callback. Existing unchanged `PruneDeadFrameLocals` uses candidate instruction liveness without an original input. It removes six dead local slots across three frames (getHeight offsets 17/19; callback offset 23), retains stacks, and verifies that only StackMapTable bytes and enclosing lengths changed. Its saved proof reports idempotence. The oracle was never changed, weakened or filtered. All emitted classes are retained in every comparison.

| Artifact | SHA-256 | Bytes |
| --- | --- | ---: |
| Original class | `{original_record['sha256']}` | {original_record['bytes']} |
| Raw javac class | `{stages['raw'][0]['sha256']}` | {stages['raw'][0]['bytes']} |
| Original-name-restored class | `{stages['named'][0]['sha256']}` | {stages['named'][0]['bytes']} |
| Final adapted class | `{stages['final'][0]['sha256']}` | {stages['final'][0]['bytes']} |

Verifier source SHA-256: `{verifier['sha256']}`. Final full strict report SHA-256: `{final['report']['sha256']}`. The final artifact is **not byte-identical** to the original and is **not an untouched javac match**.

## Evidence and reproduction

- `evidence/executed-commands.json`: all 18 native invocations, complete argument arrays, numeric exits, receipt hashes and Python entrypoints.
- `evidence/commands/*/`: stdout, stderr, timestamps and pinned driver revision for every javac/javap/helper/verifier invocation.
- `evidence/reports/trial-03-{{raw,named,final}}.json`: complete unchanged-oracle reports, including original-only identities; summaries are adjacent.
- `evidence/synthetic-identity-audit.json`, `synthetic-method-names.tsv`, `evidence/frame-prune-audit.json`: exact typed name rule and candidate-only frame proof.
- `evidence/dependency-*.json`: complete classpath membership, original hashes and dependency exclusions.
- `evidence/source-fidelity.json`, `evidence/closure-archives.json`: source identity to navigation input and full readback of raw/named/final closure ZIPs.
- `evidence/input-observations.jsonl`, `evidence/final-input-recheck.json`: current hashes and qualified observation timing for every consumed pinned input.
- `inventory.json`: exact created/changed file inventory across both owned directories, with size and SHA-256, excluding only itself.

The reproduction driver refuses stale destinations and completed-invocation replay. Its invoked phases were `inspect`, `compile01`, `compile02`, `compile03`, `adapt`, followed by `finish`. The first three `inspect` invocations stopped before any native measurement while ledger schema variants were reconciled; the fourth succeeded. A fresh attempt must use new owned destinations; do not delete this proof or overwrite saved attempts.

## Limits and next action

This task adds **one candidate proof**, not a shared admission. There is no source-text identity claim, full JVM verification, runtime equivalence, standalone client build, renderer parity, mode recovery or whole-client readiness claim. Dependency suppliers are original bytecode declarations, not newly recovered source dependencies. Native module and admitted DATE/time option were navigation witnesses only. Static class/code comparison never initialized or executed target classes, the client, native libraries or services. No network, nested agents, shared writes, commits or resets were used. Existing Fabric implementation and documentation, including END_CLIENT_TICK and the absence of a render-scope hook, were left unchanged.

Next: independently review the complete one-class adapted proposal, its failed raw/name-only stages, unique bootstrap name mapping, candidate-only frame-preservation audit and final unchanged-oracle result before considering a coordinator admission. The current admitted baseline stays 663.
"""
    write(OWN / "REPORT.md", report.encode("utf-8"))
    existing_files = sorted([p for base in [OWN, BUILD] for p in base.rglob("*") if p.is_file()])
    changed = sorted({rel(p) for p in existing_files} | {rel(OWN / "result.json"), rel(OWN / "inventory.json")})
    result = {"schema": "agent45-wave2-task08-time-changer-recovery-v1", "task": "08-time-changer-recovery",
        "status": "ADAPTED_HELPER_STRICT_PASS_PENDING_COORDINATOR_REVIEW", "newProofObtained": True,
        "selectedOwner": OWNER, "selectedClosure": expected, "completeSourceUnits": 1,
        "newCandidateIdentities": 1, "newOrdinaryIdentities": 0, "newAdaptedIdentities": 1,
        "newSharedAdmissions": 0, "admittedBaselineUnchanged": 663,
        "admissionTip": tip, "originalJar": record(JAR), "originalClass": original_record,
        "compilerSource": compiler_source, "sourceRepairs": [], "sourceInputByteIdentity": True,
        "compiler": "Adoptium javac 17.0.19 --release 17", "verifierRuntime": "Adoptium 21.0.11+10",
        "compilerDependencyClasses": dep_count, "compilerSuccess": True,
        "targetCompilerInvocations": 3, "targetCompilerExits": [1, 1, 0],
        "staticNativeToolInvocations": 18,
        "strict": {"policy": "resolved-class-structure-v1", "verifierSource": verifier,
            "raw": {"selected": 1, "matched": 0, "mismatched": 1, "unresolved": 0},
            "nameRestored": {"selected": 1, "matched": 0, "mismatched": 1, "unresolved": 0, "remainingFacts": 2},
            "final": {k: final[k] for k in ["selected", "matched", "mismatched", "unresolved", "original_missing", "exitCode"]},
            "finalFullReport": final["report"]},
        "adaptations": [{"kind": "original-synthetic-method-identity-restoration", "count": 1,
            "from": "lambda$new$0", "to": "RHRIIIOICIOOICOHOIHHIIRORHORIR", "descriptor": "(FFI)Z", "access": "0x1002"},
            {"kind": "candidate-only-dead-frame-local-pruning", "changedFrames": 3, "prunedSlots": 6,
             "nonStackMapBytesPreserved": True, "originalCodeOrFramesConsultedByTransformer": False}],
        "artifacts": archives,
        "evidence": {"report": record(OWN / "REPORT.md"), "admissions": record(EV / "admission-audit.json"),
            "bytecodeBoundaries": record(EV / "bytecode-boundaries.json"), "commands": record(EV / "executed-commands.json"),
            "inputRecheck": record(EV / "final-input-recheck.json"), "exactFileInventory": rel(OWN / "inventory.json")},
        "claims": {"plainJavacStrictMatch": False, "classByteIdentity": False, "originalSourceTextIdentity": False,
            "runtimeEquivalence": False, "fullJvmVerification": False, "standaloneBuildability": False,
            "nativeTimeChangerModuleRecovered": False, "nativeModeEnumRecovered": False, "wholeClientReadiness": "UNKNOWN"},
        "constraints": {"networkUsed": False, "nestedAgentsUsed": False, "targetCodeExecuted": False,
            "nativeLibrariesLoaded": False, "sharedFilesWritten": False, "fabricImplementationOrDocsModified": False},
        "limits": ["One native time-setting widget/helper closure only; module/mode remain outside recovery scope.",
            "Untouched source compiles only with genuine original declaration dependencies; these are not recovered source.",
            "Raw/name-only strict failures are preserved; only final adapted closure passes.",
            "Initial exploratory reads preceded script pins; final hash recheck is current-state evidence, not retrospective timing proof.",
            "No runtime activation, UI rendering, framebuffer, world-time behavior or Fabric hook validation."],
        "nextAction": "Independent coordinator review of complete adapted one-class proposal; do not automatically admit.",
        "exactChangedFiles": changed}
    save(OWN / "result.json", result)
    inventory_rows = [record(p) for base in [OWN, BUILD] for p in sorted(base.rglob("*")) if p.is_file()]
    save(OWN / "inventory.json", {"schema": "task08-owned-file-inventory-v1", "selfExcluded": True,
        "ownedRoots": [rel(OWN), rel(BUILD)], "files": inventory_rows, "count": len(inventory_rows)})
    print(json.dumps({"status": result["status"], "strict": result["strict"]["final"],
        "filesInventoried": len(inventory_rows), "report": rel(OWN / "REPORT.md"), "result": rel(OWN / "result.json")}), flush=True)


if __name__ == "__main__":
    {"inspect": inspect, "compile01": compile01, "compile02": compile02, "compile03": compile03, "adapt": adapt, "finish": finish}[sys.argv[1]]()
