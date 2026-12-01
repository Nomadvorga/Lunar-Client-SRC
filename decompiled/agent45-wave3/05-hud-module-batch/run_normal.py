from __future__ import annotations

import datetime
import hashlib
import json
import pathlib
import shutil
import subprocess

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch/normal"
OWNER = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
SRC_ORIGINAL = ROOT / "decompiled/render-complete/readable" / pathlib.PurePosixPath(OWNER + ".java")
JAR = ROOT / "lunar-original.jar"
CURRENT_VERIFIER = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
HISTORICAL_VERIFIER = ROOT / "decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java"
SOURCE_COMPILER = ROOT / "fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java"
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
        shown = path.relative_to(ROOT).as_posix()
    except ValueError:
        shown = path.as_posix()
    return {"path": shown, "bytes": path.stat().st_size, "sha256": sha(path)}


def save(path: pathlib.Path, value: object) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2) + "\n", encoding="utf-8")


def run(label: str, exe: pathlib.Path, args: list[str], allowed: set[int] = {0}) -> dict:
    command_dir = OWN / "evidence/commands-normal"
    command_dir.mkdir(parents=True, exist_ok=True)
    completed = subprocess.run([str(exe), *args], cwd=ROOT, capture_output=True)
    stdout = command_dir / f"{label}.stdout"
    stderr = command_dir / f"{label}.stderr"
    stdout.write_bytes(completed.stdout)
    stderr.write_bytes(completed.stderr)
    result = {
        "label": label,
        "argv": [str(exe), *args],
        "finishedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat(),
        "exitCode": completed.returncode,
        "stdout": record(stdout),
        "stderr": record(stderr),
        "targetClassesLoadedOrExecuted": False,
    }
    save(command_dir / f"{label}.json", result)
    if completed.returncode not in allowed:
        raise RuntimeError(f"{label} exit {completed.returncode}: {completed.stderr.decode(errors='replace')}")
    return result


source = OWN / "sources-normal" / pathlib.PurePosixPath(OWNER + ".java")
source.parent.mkdir(parents=True, exist_ok=True)
shutil.copyfile(SRC_ORIGINAL, source)
empty_sourcepath = BUILD / "empty-sourcepath"
empty_sourcepath.mkdir(parents=True, exist_ok=True)
classes = BUILD / "normal-raw/classes"
classes.mkdir(parents=True, exist_ok=True)
helper = BUILD / "original-source-compiler"
helper.mkdir(parents=True, exist_ok=True)
helper_compile = run("01-original-source-compiler-javac", J17, ["-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", str(helper), str(SOURCE_COMPILER)])

args = ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", str(empty_sourcepath), "-classpath", str(JAR), "-d", str(classes), str(source)]
argument_file = OWN / "evidence/normal-compiler-arguments.nul"
argument_file.write_bytes("\0".join(args).encode("utf-8"))
hidden = "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
worker = run("02-normal-compiler-worker", J17R, ["-Xmx768m", "-cp", str(helper), "OriginalSourceCompiler", "--arguments", str(argument_file), "--source-count", "1", "--hidden-classes", hidden])
emitted = [record(path) for path in sorted(classes.rglob("*.class"))]
if len(emitted) != 1 or not emitted[0]["path"].endswith(OWNER + ".class"):
    raise AssertionError(f"unexpected emitted closure: {emitted}")

current_tool = BUILD / "verifier-current"
historical_tool = BUILD / "verifier-historical"
current_tool.mkdir(parents=True, exist_ok=True)
historical_tool.mkdir(parents=True, exist_ok=True)
run("03-current-verifier-javac", J21C, ["-d", str(current_tool), str(CURRENT_VERIFIER)])
run("04-historical-verifier-javac", J21C, ["-d", str(historical_tool), str(HISTORICAL_VERIFIER)])
current_report = OWN / "evidence/current-normal-strict.json"
historical_report = OWN / "evidence/historical-normal-strict.json"
current = run("05-current-normal-strict", J21, ["-cp", str(current_tool), "RecoveredClassVerifier", "--original", str(JAR), "--recompiled", str(classes), "--output", str(current_report)], {0, 1})
historical = run("06-historical-normal-strict", J21, ["-cp", str(historical_tool), "RecoveredClassVerifier", "--original", str(JAR), "--recompiled", str(classes), "--output", str(historical_report)], {0, 1})


def summary(path: pathlib.Path) -> dict:
    value = json.loads(path.read_text(encoding="utf-8-sig"))
    return {key: value.get(key) for key in ("selected", "matched", "mismatched", "unresolved", "originalMissing", "errors", "exit") if key in value}


result = {
    "schema": "agent45-wave3-direction-normal-local-run-v1",
    "candidate": OWNER,
    "original": record(JAR),
    "source": record(source),
    "compiler": {"workerSource": record(SOURCE_COMPILER), "workerCompile": helper_compile, "arguments": record(argument_file), "hiddenClasspathClass": hidden, "workerCommand": worker, "emitted": emitted},
    "verifiers": {"currentSource": record(CURRENT_VERIFIER), "historicalSource": record(HISTORICAL_VERIFIER), "currentCommand": current, "historicalCommand": historical, "currentReport": record(current_report), "historicalReport": record(historical_report), "currentSummary": summary(current_report), "historicalSummary": summary(historical_report)},
    "qualification": "Isolated local compilation and unchanged-verifier measurements; no admission, runtime, or client-readiness claim.",
}
save(OWN / "evidence/normal-run.json", result)
print(json.dumps(result, indent=2))
