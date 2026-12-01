from __future__ import annotations

import datetime
import hashlib
import json
import pathlib
import shutil
import subprocess

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch/crosshair"
OWNER = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO"
SOURCE = ROOT / "decompiled/render-complete/readable" / pathlib.PurePosixPath(OWNER + ".java")
JAR = ROOT / "lunar-original.jar"
CURRENT = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
HISTORICAL = ROOT / "decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java"
WORKER = ROOT / "fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java"
J17 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe")
J17R = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe")
J21 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe")
J21C = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe")


def sha(path: pathlib.Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def record(path: pathlib.Path) -> dict:
    try:
        name = path.relative_to(ROOT).as_posix()
    except ValueError:
        name = path.as_posix()
    return {"path": name, "bytes": path.stat().st_size, "sha256": sha(path)}


def save(path: pathlib.Path, value: object) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2) + "\n", encoding="utf-8")


def run(name: str, executable: pathlib.Path, args: list[str], allowed=(0,)) -> dict:
    receipts = OWN / "evidence/commands-crosshair"
    receipts.mkdir(parents=True, exist_ok=True)
    argv = [str(executable), *args]
    started = datetime.datetime.now(datetime.timezone.utc).isoformat()
    process = subprocess.run(argv, cwd=ROOT, capture_output=True)
    stdout, stderr = receipts / f"{name}.stdout", receipts / f"{name}.stderr"
    stdout.write_bytes(process.stdout)
    stderr.write_bytes(process.stderr)
    result = {
        "label": name,
        "argv": argv,
        "startedUtc": started,
        "finishedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat(),
        "exitCode": process.returncode,
        "stdout": record(stdout),
        "stderr": record(stderr),
        "targetClassesLoadedOrExecuted": False,
    }
    save(receipts / f"{name}.json", result)
    if process.returncode not in allowed:
        raise RuntimeError(f"{name} exit {process.returncode}: {process.stderr.decode(errors='replace')}")
    return result


source = OWN / "sources-crosshair" / pathlib.PurePosixPath(OWNER + ".java")
source.parent.mkdir(parents=True, exist_ok=True)
shutil.copyfile(SOURCE, source)
classes = BUILD / "raw/classes"
classes.mkdir(parents=True, exist_ok=True)
empty_sourcepath = BUILD / "empty-sourcepath"
empty_sourcepath.mkdir(parents=True, exist_ok=True)
worker_classes = BUILD / "source-compiler"
worker_classes.mkdir(parents=True, exist_ok=True)
worker_compile = run("01-worker-javac", J17, ["-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", str(worker_classes), str(WORKER)])
argv = ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", str(empty_sourcepath), "-classpath", str(JAR), "-d", str(classes), str(source)]
arg_file = OWN / "evidence/crosshair-compiler-arguments.nul"
arg_file.write_bytes("\0".join(argv).encode("utf-8"))
hidden = OWNER.replace("/", ".")
compile_run = run("02-crosshair-compile", J17R, ["-Xmx768m", "-cp", str(worker_classes), "OriginalSourceCompiler", "--arguments", str(arg_file), "--source-count", "1", "--hidden-classes", hidden], allowed=(0, 1))
emitted = [record(p) for p in sorted(classes.rglob("*.class"))]
if compile_run["exitCode"] == 0 and (len(emitted) != 1 or not emitted[0]["path"].endswith(OWNER + ".class")):
    raise AssertionError(f"unexpected closure emission: {emitted}")

verifiers = {"current": CURRENT, "historical": HISTORICAL}
verify_results = {}
if compile_run["exitCode"] == 0:
    for label, verifier in verifiers.items():
        tool = BUILD / f"verifier-{label}"
        tool.mkdir(parents=True, exist_ok=True)
        compile_tool = run(f"03-{label}-verifier-javac", J21C, ["-d", str(tool), str(verifier)])
        report = OWN / "evidence" / f"{label}-crosshair-strict.json"
        comparison = run(f"04-{label}-strict", J21, ["-cp", str(tool), "RecoveredClassVerifier", "--original", str(JAR), "--recompiled", str(classes), "--output", str(report)], allowed=(0, 1))
        parsed = json.loads(report.read_text(encoding="utf-8-sig"))
        verify_results[label] = {
            "source": record(verifier),
            "compileCommand": compile_tool,
            "compareCommand": comparison,
            "report": record(report),
            "summary": {key: parsed.get(key) for key in ("selected", "matched", "mismatched", "unresolved", "original_missing", "errors", "exit") if key in parsed},
        }

result = {
    "schema": "agent45-wave3-crosshair-helper-run-v1",
    "candidate": OWNER,
    "originalJar": record(JAR),
    "readableSource": record(SOURCE),
    "copiedSource": record(source),
    "compiler": {
        "workerSource": record(WORKER),
        "workerCompile": worker_compile,
        "argumentFile": record(arg_file),
        "hiddenOriginalClass": hidden,
        "compileCommand": compile_run,
        "emittedClosure": emitted,
    },
    "verifiers": verify_results,
    "status": "COMPILE_BLOCKED" if compile_run["exitCode"] else "COMPILED_VERIFIED",
    "qualification": "Offline static source compilation and unchanged-verifier result only; not runtime, original-source identity, or client-readiness proof.",
}
save(OWN / "evidence/crosshair-run.json", result)
print(json.dumps(result, indent=2))
