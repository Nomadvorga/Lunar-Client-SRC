from __future__ import annotations

import datetime
import hashlib
import json
import pathlib
import shutil
import subprocess

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch/crosshair-retry-03"
SOURCE = OWN / "evidence/vineflower-exact/outputs/crosshair-texture-helper/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java"
OWNER = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO"
PARENT = "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
TARGET = OWNER.replace("/", ".")
JAR = ROOT / "lunar-original.jar"
COMPILER = ROOT / "fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java"
CURRENT = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
HISTORICAL = ROOT / "decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java"
NETTY_BUFFER = pathlib.Path("C:/Users/PC/.gradle/caches/modules-2/files-2.1/io.netty/netty-buffer/4.1.115.Final/d5daf1030e5c36d198caf7562da2441a97ec0df6/netty-buffer-4.1.115.Final.jar")
NETTY_COMMON = pathlib.Path("C:/Users/PC/.gradle/caches/modules-2/files-2.1/io.netty/netty-common/4.1.115.Final/9da10a9f72e3f87e181d91b525174007a6fc4f11/netty-common-4.1.115.Final.jar")
JOML = ROOT / "decompiled/roundtrip-candidates/render-math-v11/dependencies/joml-1.10.5.jar"
J17 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
J21 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")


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
    receipts = OWN / "evidence/crosshair-retry-03-commands"
    receipts.mkdir(parents=True, exist_ok=True)
    stdout = receipts / f"{label}.stdout.log"
    stderr = receipts / f"{label}.stderr.log"
    receipt = receipts / f"{label}.json"
    if receipt.exists():
        raise FileExistsError(receipt)
    argv = [str(executable), *map(str, args)]
    process = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=240)
    stdout.write_bytes(process.stdout)
    stderr.write_bytes(process.stderr)
    result = {"label": label, "argv": argv, "finishedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat(), "exitCode": process.returncode, "stdout": record(stdout), "stderr": record(stderr), "targetClassesLoadedOrExecuted": False}
    save(receipt, result)
    if process.returncode not in allowed:
        raise RuntimeError(f"{label} exit {process.returncode}: {process.stderr.decode(errors='replace')}")
    return result


source = BUILD / "source" / pathlib.PurePosixPath(OWNER + ".java")
source.parent.mkdir(parents=True, exist_ok=True)
shutil.copyfile(SOURCE, source)
classes = BUILD / "classes"
empty = BUILD / "empty-sourcepath"
worker = BUILD / "source-compiler"
for path in (classes, empty, worker):
    path.mkdir(parents=True, exist_ok=True)
worker_compile = run("01-worker-javac", J17 / "bin/javac.exe", ["-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", worker, COMPILER], allowed=(0,))
classpath = ";".join(str(p) for p in (JAR, NETTY_BUFFER, NETTY_COMMON, JOML))
arguments = ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", empty, "-classpath", classpath, "-d", classes, source]
argument_file = OWN / "evidence/crosshair-retry-03-compiler-arguments.nul"
argument_file.write_bytes(b"\0".join(str(x).encode() for x in arguments))
hidden = PARENT + "," + TARGET
compile_result = run("02-compile", J17 / "bin/java.exe", ["-Xmx768m", "-cp", worker, "OriginalSourceCompiler", "--arguments", argument_file, "--source-count", "1", "--hidden-classes", hidden])
emitted = sorted(classes.rglob("*.class"))
run_result = {"schema": "agent45-wave3-crosshair-helper-retry-v1", "candidate": OWNER, "original": record(JAR), "source": record(source), "dependencies": [record(NETTY_BUFFER), record(NETTY_COMMON), record(JOML)], "hiddenClasses": hidden.split(","), "workerSource": record(COMPILER), "workerCompile": worker_compile, "argumentFile": record(argument_file), "compile": compile_result, "emitted": [record(p) for p in emitted], "verifiers": {}}

if compile_result["exitCode"] == 0 and [p.relative_to(classes).as_posix() for p in emitted] == [OWNER + ".class"]:
    for label, verifier in (("current", CURRENT), ("historical", HISTORICAL)):
        tool = BUILD / f"verifier-{label}"
        tool.mkdir(parents=True, exist_ok=True)
        javac = run(f"03-{label}-verifier-javac", J21 / "bin/javac.exe", ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", tool, verifier], allowed=(0,))
        report = OWN / "evidence" / f"crosshair-retry-03-{label}-strict.json"
        compare = run(f"04-{label}-strict", J21 / "bin/java.exe", ["-Xmx768m", "-cp", tool, "RecoveredClassVerifier", "--original", JAR, "--recompiled", classes, "--output", report])
        parsed = json.loads(report.read_text(encoding="utf-8-sig"))
        run_result["verifiers"][label] = {"source": record(verifier), "javac": javac, "compare": compare, "report": record(report), "summary": {key: parsed.get(key) for key in ("selected", "matched", "mismatched", "unresolved", "original_missing", "originalMissing", "errors", "exit") if key in parsed}}

run_result["status"] = "COMPILE_BLOCKED" if compile_result["exitCode"] else ("VERIFIED" if all(x["summary"].get("matched") == 1 and x["summary"].get("mismatched") == 0 and x["summary"].get("unresolved") == 0 for x in run_result["verifiers"].values()) else "VERIFIER_FAILED")
save(OWN / "evidence/crosshair-retry-03.json", run_result)
print(json.dumps(run_result, indent=2))
