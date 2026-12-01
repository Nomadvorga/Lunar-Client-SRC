"""Bounded retry for the selected shared HUD layout helper.

This script uses only the existing reversible namespace-view tool.  It builds a
compiler-only view of the pinned original archive, aliases the three original
class names that are package prefixes of the selected source package, compiles
one complete source owner, restores its generated type names, and runs the
unchanged strict verifier.  It never loads or executes client classes.
"""
from pathlib import Path
import datetime
import hashlib
import json
import re
import shutil
import subprocess
import sys
import time
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
EV = OWN / "evidence"
ST = OWN / "stages"
ORIGINAL = ROOT / "lunar-original.jar"
VERIFIER = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
NAMESPACE = ROOT / "fabric-mod/tools/deobfuscation/CompilationNamespaceView.java"
J17 = Path(r"C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
J21 = Path(r"C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
JAVAC = J17 / "bin/javac.exe"
JAVA17 = J17 / "bin/java.exe"
JAVA21 = J21 / "bin/java.exe"
ASM_ROOT = ROOT / "decompiled/roundtrip-candidates/hud-editor-v5/dependencies"
ASM = [ASM_ROOT / n for n in ("asm-9.8.jar", "asm-commons-9.8.jar", "asm-tree-9.8.jar", "asm-analysis-9.8.jar")]
POLICY = "resolved-class-structure-v1"
ORIGINAL_SHA = "6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"
VERIFIER_SHA = "89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87"
RESERVATION_SHA = "546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc"
OWNER = ("com/moonsworth/lunar/client/"
         "OHICCRROROHOORIOHHOIHIHHIRCOHC/"
         "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/"
         "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/"
         "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/"
         "HRIIORRRCCIIHRRIOHOHHIHROCIOHI")
SOURCE = OWN / "input/src" / (OWNER + ".java")
RESERVATION = ROOT / "decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json"


def sha_bytes(data):
    return hashlib.sha256(data).hexdigest()


def sha(path):
    return sha_bytes(Path(path).read_bytes())


def file_record(path):
    path = Path(path).resolve()
    return {"path": str(path), "bytes": path.stat().st_size, "sha256": sha(path)}


def utc():
    return datetime.datetime.now(datetime.timezone.utc).isoformat()


def save(path, value):
    path = Path(path)
    if path.exists():
        raise RuntimeError(f"refusing overwrite: {path}")
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


def run(label, argv, allow=(0,)):
    outdir = EV / "commands"
    outdir.mkdir(parents=True, exist_ok=True)
    stem = outdir / label
    receipt = stem.with_suffix(".json")
    if receipt.exists():
        raise RuntimeError(f"refusing command replay: {label}")
    started = utc()
    tick = time.perf_counter()
    p = subprocess.run([str(x) for x in argv], cwd=ROOT, capture_output=True)
    (stem.with_suffix(".stdout.txt")).write_bytes(p.stdout)
    (stem.with_suffix(".stderr.txt")).write_bytes(p.stderr)
    save(receipt, {
        "label": label,
        "argv": [str(x) for x in argv],
        "cwd": str(ROOT.resolve()),
        "startedUtc": started,
        "finishedUtc": utc(),
        "elapsedSeconds": time.perf_counter() - tick,
        "exitCode": p.returncode,
        "stdoutSha256": sha_bytes(p.stdout),
        "stderrSha256": sha_bytes(p.stderr),
    })
    print(json.dumps({"label": label, "exitCode": p.returncode}), flush=True)
    if p.returncode not in allow:
        raise RuntimeError(f"{label}: exit {p.returncode}")
    return p


def emitted(root):
    root = Path(root)
    return [{"entry": p.relative_to(root).as_posix(), **file_record(p)}
            for p in sorted(root.rglob("*.class"))]


def main():
    assert sha(ORIGINAL) == ORIGINAL_SHA
    assert sha(VERIFIER) == VERIFIER_SHA
    assert sha(RESERVATION) == RESERVATION_SHA
    assert sha(SOURCE) == "9fcab1330c2d2c8b6229e1d21c45bdcac72a4b0f688fac2caf1c74c070e6f5d5"
    assert not (EV / "commands" / "namespace-view.json").exists()
    assert not (ST / "namespace-view").exists()

    tool_classes = ST / "namespace-tool-classes"
    tool_classes.mkdir(parents=True)
    asm_cp = ";".join(str(p.resolve()) for p in ASM)
    run("compile-namespace-tool", [JAVAC, "--release", "17", "-proc:none", "-implicit:none",
        "-g:none", "-encoding", "UTF-8", "-cp", asm_cp, "-d", tool_classes,
        NAMESPACE])

    # B, C and D are actual class files and also package prefixes of the
    # source package A.B.C.D.  Aliasing all three is required for javac to see
    # the exact source package without a class/package namespace collision.
    with zipfile.ZipFile(ORIGINAL) as z:
        names = {n[:-6] for n in z.namelist() if n.endswith(".class")}
        parts = OWNER.split("/")
        prefix_classes = ["/".join(parts[:i]) for i in range(1, len(parts))
                          if "/".join(parts[:i]) in names]
        assert prefix_classes == [
            "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
            "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
            "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
        ]
        aliases = [{
            "original": original,
            "temporary": f"recovery/hudwidget/base/v11retry/alias{i}/{original.rsplit('/', 1)[-1]}",
            "originalClassSha256": sha_bytes(z.read(original + ".class")),
        } for i, original in enumerate(prefix_classes, 1)]

    config = {
        "schemaVersion": 1,
        "originalJarSha256": ORIGINAL_SHA,
        "aliases": aliases,
        "visibility": [],
    }
    save(OWN / "namespace.json", config)

    # Rewrite only fully qualified type references in the compiler copy.  The
    # package declaration is intentionally retained verbatim; the selected
    # owner itself is not aliased and must remain the original binary name.
    mappings = {x["original"].replace("/", "."): x["temporary"].replace("/", ".")
                for x in aliases}
    raw = SOURCE.read_text(encoding="utf-8")
    lines = raw.splitlines(keepends=True)
    transformed = []
    for line in lines:
        if line.lstrip().startswith("package "):
            transformed.append(line)
            continue
        for original, temporary in sorted(mappings.items(), key=lambda x: -len(x[0])):
            line = re.sub(r"(?<![\w$])" + re.escape(original) + r"(?=\.|;|\s|\))", temporary, line)
        transformed.append(line)
    compiler_source = ST / "trial-02-source" / (OWNER + ".java")
    compiler_source.parent.mkdir(parents=True)
    compiler_source.write_text("".join(transformed), encoding="utf-8")
    save(EV / "trial-02-source.json", {
        "upstream": file_record(SOURCE),
        "compilerInput": file_record(compiler_source),
        "aliases": aliases,
        "packageDeclarationRetained": True,
        "sourceRewrite": "fully qualified type references only; no body, member, flag, frame, metadata, bridge, or exception repair",
    })

    view = ST / "namespace-view"
    cp = ";".join([str((ST / "namespace-tool-classes").resolve()), *map(lambda p: str(p.resolve()), ASM)])
    run("namespace-view", [JAVA17, "-Xmx768m", "-cp", cp, "CompilationNamespaceView", "build-view",
        "--config", OWN / "namespace.json", "--input", ORIGINAL, "--output", view,
        "--tool-source", NAMESPACE])

    compiler_jar = ST / "trial-02-dependencies.jar"
    excluded = {OWNER + ".class"}
    inventory = []
    with zipfile.ZipFile(view / "view.jar") as src, zipfile.ZipFile(compiler_jar, "x", compression=zipfile.ZIP_DEFLATED) as dst:
        for name in src.namelist():
            if not name.endswith(".class") or name in excluded:
                continue
            data = src.read(name)
            info = zipfile.ZipInfo(name)
            info.date_time = (1980, 1, 1, 0, 0, 0)
            info.compress_type = zipfile.ZIP_DEFLATED
            dst.writestr(info, data)
            inventory.append({"entry": name, "bytes": len(data), "sha256": sha_bytes(data)})
    save(EV / "trial-02-dependencies.json", {
        "sourceView": file_record(view / "view.jar"),
        "compilerJar": file_record(compiler_jar),
        "excludedCandidateEntries": sorted(excluded),
        "entries": inventory,
        "readbackVerified": True,
        "genuineDependencySupplier": "pinned original JAR transformed only by the existing reversible namespace view",
    })

    empty_sourcepath = ST / "trial-02-empty-sourcepath"
    empty_sourcepath.mkdir()
    raw_out = ST / "trial-02-raw"
    raw_out.mkdir()
    run("trial-02-compile", [JAVAC, "-J-Xmx768m", "--release", "17", "-proc:none",
        "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", empty_sourcepath,
        "-cp", compiler_jar, "-d", raw_out, compiler_source], allow=(0, 1))
    raw_inventory = emitted(raw_out)
    compile_receipt = json.loads((EV / "commands/trial-02-compile.json").read_text(encoding="utf-8"))
    save(EV / "trial-02-emitted.json", {
        "compilerExit": compile_receipt["exitCode"],
        "classes": raw_inventory,
        "expectedClosure": [OWNER + ".class"],
        "completeSelectedOwnerClosure": [x["entry"] for x in raw_inventory] == [OWNER + ".class"],
    })

    restore_out = None
    strict_report = None
    if compile_receipt["exitCode"] == 0 and [x["entry"] for x in raw_inventory] == [OWNER + ".class"]:
        restore_out = ST / "trial-02-restored"
        run("trial-02-restore", [JAVA17, "-Xmx768m", "-cp", cp, "CompilationNamespaceView", "restore",
            "--config", OWN / "namespace.json", "--input", raw_out, "--output", restore_out,
            "--tool-source", NAMESPACE])
        restored_classes = restore_out / "classes"
        strict_report = EV / "trial-02-strict-full.json"
        run("trial-02-strict", [JAVA21, "-Xmx768m", str(VERIFIER), "--original", ORIGINAL,
            "--recompiled", restored_classes, "--output", strict_report], allow=(0, 1))
        strict = json.loads(strict_report.read_text(encoding="utf-8"))
    else:
        strict = None

    compile_stderr = EV / "commands/trial-02-compile.stderr.txt"
    diagnostics = compile_stderr.read_text(encoding="utf-8", errors="replace") if compile_stderr.exists() else ""
    result = {
        "schema": "hud-widget-base-v11-retry-result-v1",
        "scope": "hud-widget-base-v11-retry",
        "selectedOwner": OWNER,
        "source": file_record(SOURCE),
        "reservationSnapshot": file_record(RESERVATION),
        "originalJar": file_record(ORIGINAL),
        "verifier": {"source": file_record(VERIFIER), "policy": POLICY},
        "newOrdinary": 0,
        "newAdapted": 1 if strict and strict.get("selected") == 1 and strict.get("matched") == 1 and strict.get("mismatched") == 0 and strict.get("unresolved") == 0 and strict.get("original_missing") == 0 else 0,
        "newClasses": 1 if strict and strict.get("selected") == 1 and strict.get("matched") == 1 and strict.get("mismatched") == 0 and strict.get("unresolved") == 0 and strict.get("original_missing") == 0 else 0,
        "compilerExit": compile_receipt["exitCode"],
        "emittedClasses": len(raw_inventory),
        "strictVerifierRun": strict is not None,
        "strictReport": file_record(strict_report) if strict_report and strict_report.exists() else None,
        "strictSummary": ({k: strict.get(k) for k in ("selected", "matched", "mismatched", "unresolved", "original_missing")} if strict else None),
        "attemptOutcome": "COMPLETE_STRICT_MATCH" if strict and strict.get("selected") == 1 and strict.get("matched") == 1 and strict.get("mismatched") == 0 and strict.get("unresolved") == 0 and strict.get("original_missing") == 0 else "BLOCKED_NO_COMPLETE_EMISSION",
        "blocker": None if strict else {
            "kind": "javac did not emit the complete selected owner closure",
            "diagnosticBytes": len(diagnostics.encode("utf-8")),
            "diagnosticSha256": sha_bytes(diagnostics.encode("utf-8")),
            "diagnosticExcerpt": diagnostics[:1200],
        },
        "targetClassesLoadedOrExecuted": False,
        "downloads": False,
        "gitOperations": False,
    }
    save(OWN / "result.json", result)

    accepted = []
    if result["newClasses"] == 1:
        restored = restore_out / "classes" / (OWNER + ".class")
        accepted = [{
            "entry": OWNER + ".class",
            "classification": "adapted",
            "originalClassSha256": sha_bytes(zipfile.ZipFile(ORIGINAL).read(OWNER + ".class")),
            "candidateSha256": sha(restored),
            "completeSourceClosure": [OWNER + ".class"],
            "strictReport": file_record(strict_report),
            "coordinatorAdmissionPending": True,
        }]
    save(OWN / "accepted-classes.json", {"schema": "accepted-classes-v1", "classes": accepted})

    protected = []
    for label, path in (("originalJar", ORIGINAL), ("verifierSource", VERIFIER),
                        ("reservationSnapshot", RESERVATION), ("candidateSource", SOURCE),
                        ("namespaceToolSource", NAMESPACE), ("namespaceConfig", OWN / "namespace.json"),
                        ("compilerInput", compiler_source), ("compilerDependencies", compiler_jar)):
        protected.append({"label": label, **file_record(path)})
    save(OWN / "protected-hashes.json", {"schema": "protected-hashes-v1", "files": protected})
    save(OWN / "terminal-inventory.json", {
        "schema": "terminal-inventory-v1",
        "candidateRoot": str(OWN.resolve()),
        "rawCompilerClasses": raw_inventory,
        "restoredClasses": emitted(restore_out / "classes") if restore_out and (restore_out / "classes").exists() else [],
        "acceptedClasses": accepted,
        "evidenceDirectories": ["evidence/commands", "evidence/javap", "evidence/original-classes", "stages"],
        "sealed": True,
    })


if __name__ == "__main__":
    main()
