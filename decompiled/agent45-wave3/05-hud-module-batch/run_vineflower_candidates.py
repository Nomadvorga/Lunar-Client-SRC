from __future__ import annotations

import datetime
import hashlib
import json
import pathlib
import subprocess
import sys
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
VF = OWN / "evidence/vineflower-exact/outputs"
BUILD = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch/vineflower-candidates"
JAR = ROOT / "lunar-original.jar"
CURRENT = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
HISTORICAL = ROOT / "decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java"
COMPILER = ROOT / "fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java"
J17 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
J21 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
ASM = [ROOT / "decompiled/roundtrip-candidates/hud-editor-v5/dependencies" / n for n in ("asm-9.8.jar", "asm-commons-9.8.jar", "asm-tree-9.8.jar")]
ANNOTATIONS = ROOT / "decompiled/roundtrip-candidates/client-values-v9/evidence/dependencies/genuine-annotations.jar"
JOML = ROOT / "decompiled/roundtrip-candidates/render-math-v11/dependencies/joml-1.10.5.jar"
NORMAL_VIEW = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch/normal-namespace/namespace-02/view.jar"
NORMAL_SOURCE = VF / "direction-normal-renderer/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java"
LEGACY_SOURCE = VF / "direction-legacy-renderer/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java"
POINT_SOURCE = VF / "direction-point-helper/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java"
NORMAL_OWNER = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
LEGACY_OWNER = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO"
POINT_OWNER = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"


def sha(path: pathlib.Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def rel(path: pathlib.Path) -> str:
    try:
        return path.resolve().relative_to(ROOT).as_posix()
    except ValueError:
        return path.resolve().as_posix()


def record(path: pathlib.Path) -> dict:
    return {"path": rel(path), "bytes": path.stat().st_size, "sha256": sha(path)}


def save(path: pathlib.Path, value: object) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2) + "\n", encoding="utf-8")


def run(label: str, executable: pathlib.Path, args: list[str], allowed=(0, 1)) -> dict:
    receipts = OWN / "evidence/vineflower-candidates-commands"
    receipts.mkdir(parents=True, exist_ok=True)
    stdout = receipts / f"{label}.stdout.log"
    stderr = receipts / f"{label}.stderr.log"
    result_path = receipts / f"{label}.json"
    if result_path.exists() or stdout.exists() or stderr.exists():
        raise FileExistsError(f"refuse replay: {result_path}")
    argv = [str(executable), *map(str, args)]
    started = datetime.datetime.now(datetime.timezone.utc).isoformat()
    completed = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=240)
    stdout.write_bytes(completed.stdout)
    stderr.write_bytes(completed.stderr)
    result = {
        "label": label,
        "argv": argv,
        "startedUtc": started,
        "finishedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat(),
        "exitCode": completed.returncode,
        "stdout": record(stdout),
        "stderr": record(stderr),
        "targetClassesLoadedOrExecuted": False,
    }
    save(result_path, result)
    if completed.returncode not in allowed:
        raise RuntimeError(f"{label} exit {completed.returncode}: {completed.stderr.decode(errors='replace')}")
    return result


def summary(report: pathlib.Path) -> dict:
    value = json.loads(report.read_text(encoding="utf-8-sig"))
    keys = ("selected", "matched", "mismatched", "unresolved", "original_missing", "originalMissing", "errors", "exit")
    return {key: value.get(key) for key in keys if key in value}


NORMAL_REPAIRED = OWN / "evidence/vineflower-candidates-source-repairs/normal-renderer.java"
NORMAL_REPAIRED.parent.mkdir(parents=True, exist_ok=True)
normal_text = NORMAL_SOURCE.read_text(encoding="utf-8")
normal_text = normal_text.replace("var13 -= var12.get();", "var13 -= (Float)var12.get();")
normal_text = normal_text.replace("var13 += var12.get();", "var13 += (Float)var12.get();")
NORMAL_REPAIRED.write_text(normal_text, encoding="utf-8")
save(OWN / "evidence/vineflower-candidates-source-repairs/normal-renderer.json", {
    "upstream": record(NORMAL_SOURCE),
    "candidate": record(NORMAL_REPAIRED),
    "description": "Two explicit Float casts added where Vineflower emitted compound arithmetic against a raw generic get() result. These method-body source edits permit type checking; they do not establish structural equivalence.",
    "replacements": ["var13 -= var12.get();", "var13 += var12.get();"],
})


def candidate(label: str, source: pathlib.Path, owner: str, classpath: list[pathlib.Path], hidden: str | None = None) -> dict:
    root = BUILD / label
    source_copy = root / "source" / pathlib.PurePosixPath(owner + ".java")
    classes = root / "classes"
    empty = root / "empty-sourcepath"
    worker = root / "source-compiler"
    for path in (source_copy, classes, empty, worker):
        path.parent.mkdir(parents=True, exist_ok=True)
    source_copy.write_bytes(source.read_bytes())
    if any(classes.rglob("*.class")):
        raise FileExistsError(classes)
    compile_inputs = [source_copy, *classpath]
    if hidden:
        worker_compile = run(label + "-01-worker-javac", J17 / "bin/javac.exe", ["-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", worker, COMPILER])
        arguments = ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", empty, "-classpath", JAR, "-d", classes, source_copy]
        arg_file = OWN / "evidence" / f"{label}-compiler-arguments.nul"
        arg_file.write_bytes(b"\0".join(str(x).encode() for x in arguments))
        compile_result = run(label + "-02-compile", J17 / "bin/java.exe", ["-Xmx768m", "-cp", worker, "OriginalSourceCompiler", "--arguments", arg_file, "--source-count", "1", "--hidden-classes", hidden])
        command_inputs = [source_copy, arg_file, COMPILER, JAR]
    else:
        cp = ";".join(str(x) for x in classpath)
        compile_result = run(label + "-01-compile", J17 / "bin/javac.exe", ["-J-Xmx768m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-XDdeduplicateLambdas=false", "-sourcepath", empty, "-classpath", cp, "-d", classes, source_copy])
        worker_compile = None
        arg_file = None
        command_inputs = [source_copy, *classpath]
    emitted = sorted(classes.rglob("*.class"))
    expected = classes / pathlib.PurePosixPath(owner + ".class")
    emitted_records = [record(path) for path in emitted]
    result = {"label": label, "owner": owner, "source": record(source_copy), "compile": compile_result, "emitted": emitted_records, "workerCompile": worker_compile}
    if compile_result["exitCode"] != 0 or emitted != [expected]:
        save(OWN / "evidence" / f"{label}-run.json", result)
        return result

    verifier_results = {}
    for vlabel, verifier in (("current", CURRENT), ("historical", HISTORICAL)):
        tool = root / f"verifier-{vlabel}"
        tool.mkdir(parents=True, exist_ok=True)
        javac = run(label + f"-03-{vlabel}-verifier-javac", J21 / "bin/javac.exe", ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", tool, verifier])
        report = OWN / "evidence" / f"{label}-{vlabel}-strict.json"
        compare = run(label + f"-04-{vlabel}-strict", J21 / "bin/java.exe", ["-Xmx768m", "-cp", tool, "RecoveredClassVerifier", "--original", JAR, "--recompiled", classes, "--output", report])
        verifier_results[vlabel] = {"source": record(verifier), "javac": javac, "compare": compare, "report": record(report), "summary": summary(report)}
    result["verifiers"] = verifier_results
    result["status"] = "VERIFIED" if all(v["summary"].get("matched") == 1 and v["summary"].get("mismatched") == 0 and v["summary"].get("unresolved") == 0 for v in verifier_results.values()) else "VERIFIER_FAILED"
    save(OWN / "evidence" / f"{label}-run.json", result)
    return result


requested = sys.argv[1:] or ["all"]
candidate_specs = []
if "all" in requested or "legacy" in requested:
    candidate_specs.append(("legacy-vineflower", LEGACY_SOURCE, LEGACY_OWNER, [], "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"))
if "all" in requested or "normal" in requested:
    candidate_specs.append(("normal-vineflower-repaired", NORMAL_REPAIRED, NORMAL_OWNER, [NORMAL_VIEW, ANNOTATIONS, JOML], None))
if "all" in requested or "point" in requested:
    candidate_specs.append(("direction-point-vineflower", POINT_SOURCE, POINT_OWNER, [], None))

results = {
    "schema": "agent45-wave3-vineflower-candidate-runs-v1",
    "original": record(JAR),
    "vineflowerOutputBatch": record(OWN / "evidence/vineflower-exact/batch.json"),
    "candidates": [candidate(*spec) for spec in candidate_specs],
}
save(OWN / "evidence/vineflower-candidate-runs.json", results)
print(json.dumps(results, indent=2))
