from __future__ import annotations

import datetime
import hashlib
import json
import pathlib
import subprocess
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
VF = OWN / "evidence/vineflower-exact/outputs"
BUILD = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch/vineflower-closure-trials-03"
EVIDENCE = OWN / "evidence/vineflower-closure-trials-03"
JAR = ROOT / "lunar-original.jar"
WORKER = ROOT / "fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java"
CURRENT = ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java"
HISTORICAL = ROOT / "decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java"
J17 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot")
J21 = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
DEPS = [
    ROOT / "decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar",
    ROOT / "decompiled/roundtrip-candidates/render-math-v11/dependencies/lombok-1.18.30.jar",
    ROOT / "decompiled/roundtrip-candidates/render-math-v11/dependencies/joml-1.10.5.jar",
    ROOT / "decompiled/roundtrip-candidates/render-math-v11/dependencies/gson-2.11.0.jar",
    pathlib.Path("C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.apache.commons/commons-lang3/3.12.0/c6842c86792ff03b9f1d1fe2aab8dc23aa6c6f0e/commons-lang3-3.12.0.jar"),
    pathlib.Path("C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.jetbrains/annotations/26.0.2/c7ce3cdeda3d18909368dfe5977332dfad326c6d/annotations-26.0.2.jar"),
]
SPECS = [
    {
        "label": "fps-helper-vineflower-03",
        "source": VF / "fps-helper/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java",
        "owner": "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC",
        "expected": 2,
        "hidden": ["com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"],
    },
    {
        "label": "crosshair-child-vineflower-03",
        "source": VF / "crosshair-child-renderer/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java",
        "owner": "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
        "expected": 2,
        "hidden": [
            "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC",
            "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH",
            "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
        ],
    },
    {
        "label": "armor-module-vineflower-03",
        "source": VF / "armor-module/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java",
        "owner": "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
        "expected": 3,
        "hidden": [
            "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC",
            "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
        ],
    },
]


def digest(path: pathlib.Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def record(path: pathlib.Path) -> dict:
    try:
        shown = path.resolve().relative_to(ROOT).as_posix()
    except ValueError:
        shown = path.resolve().as_posix()
    return {"path": shown, "bytes": path.stat().st_size, "sha256": digest(path)}


def save(path: pathlib.Path, value: object) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2) + "\n", encoding="utf-8")


def run(label: str, exe: pathlib.Path, args: list[object], allowed=(0, 1)) -> dict:
    receipts = EVIDENCE / "commands"
    receipts.mkdir(parents=True, exist_ok=True)
    stdout = receipts / f"{label}.stdout.log"
    stderr = receipts / f"{label}.stderr.log"
    receipt = receipts / f"{label}.json"
    if receipt.exists() or stdout.exists() or stderr.exists():
        raise FileExistsError(f"refusing to overwrite {receipt}")
    argv = [str(exe), *map(str, args)]
    process = subprocess.run(argv, cwd=ROOT, capture_output=True, timeout=240)
    stdout.write_bytes(process.stdout)
    stderr.write_bytes(process.stderr)
    result = {
        "label": label,
        "argv": argv,
        "finishedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat(),
        "exitCode": process.returncode,
        "stdout": record(stdout),
        "stderr": record(stderr),
        "targetClassesLoadedOrExecuted": False,
    }
    save(receipt, result)
    if process.returncode not in allowed:
        raise RuntimeError(f"{label} exited {process.returncode}: {process.stderr.decode(errors='replace')}")
    return result


def summary(path: pathlib.Path) -> dict:
    value = json.loads(path.read_text(encoding="utf-8-sig"))
    return {key: value.get(key) for key in ("selected", "matched", "mismatched", "unresolved", "original_missing", "errors") if key in value}


def trial(spec: dict) -> dict:
    label, owner = spec["label"], spec["owner"]
    root = BUILD / label
    if root.exists():
        raise FileExistsError(f"refusing to reuse build directory {root}")
    with zipfile.ZipFile(JAR) as archive:
        original_closure = sorted(entry for entry in archive.namelist() if entry.endswith(".class") and (entry == owner + ".class" or entry.startswith(owner + "$")))
    if len(original_closure) != spec["expected"]:
        raise AssertionError(f"unexpected original closure for {label}: {original_closure}")
    source = root / "source" / pathlib.PurePosixPath(owner + ".java")
    classes, empty, worker = root / "classes", root / "empty-sourcepath", root / "compiler-worker"
    for path in (source.parent, classes, empty, worker):
        path.mkdir(parents=True, exist_ok=True)
    source.write_bytes(spec["source"].read_bytes())
    run(label + "-01-worker-javac", J17 / "bin/javac.exe", ["-J-Xmx512m", "--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", worker, WORKER], allowed=(0,))
    args = ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", empty, "-classpath", ";".join(map(str, [JAR, *DEPS])), "-d", classes, source]
    arg_file = EVIDENCE / f"{label}-compiler-arguments.nul"
    arg_file.parent.mkdir(parents=True, exist_ok=True)
    arg_file.write_bytes(b"\0".join(str(x).encode("utf-8") for x in args))
    hidden = sorted(set(spec["hidden"]) | {entry[:-6].replace("/", ".") for entry in original_closure})
    compile_result = run(label + "-02-compile", J17 / "bin/java.exe", ["-Xmx768m", "-cp", worker, "OriginalSourceCompiler", "--arguments", arg_file, "--source-count", "1", "--hidden-classes", ",".join(hidden)])
    emitted = sorted(classes.rglob("*.class"))
    result = {
        "label": label,
        "owner": owner,
        "source": record(source),
        "sourceUpstream": record(spec["source"]),
        "dependencies": [record(p) for p in DEPS],
        "hiddenOriginalTypes": hidden,
        "originalClosure": original_closure,
        "argumentFile": record(arg_file),
        "compile": compile_result,
        "emitted": [record(p) for p in emitted],
        "expectedClosureSize": spec["expected"],
        "verifiers": {},
    }
    relative = sorted(p.relative_to(classes).as_posix() for p in emitted)
    complete = relative == original_closure
    result["completeClosureEmitted"] = complete
    if compile_result["exitCode"] == 0 and complete:
        for name, verifier in (("current", CURRENT), ("historical", HISTORICAL)):
            tool = root / ("verifier-" + name)
            tool.mkdir(parents=True, exist_ok=True)
            javac = run(label + f"-03-{name}-verifier-javac", J21 / "bin/javac.exe", ["--release", "17", "-proc:none", "-implicit:none", "-g:none", "-encoding", "UTF-8", "-d", tool, verifier], allowed=(0,))
            report = EVIDENCE / f"{label}-{name}-strict.json"
            compare = run(label + f"-04-{name}-strict", J21 / "bin/java.exe", ["-Xmx768m", "-cp", tool, "RecoveredClassVerifier", "--original", JAR, "--recompiled", classes, "--output", report])
            result["verifiers"][name] = {"source": record(verifier), "javac": javac, "compare": compare, "report": record(report), "summary": summary(report)}
    verified = len(result["verifiers"]) == 2 and all(x["compare"]["exitCode"] == 0 and x["summary"].get("matched") == x["summary"].get("selected") == spec["expected"] and x["summary"].get("mismatched") == x["summary"].get("unresolved") == x["summary"].get("original_missing") == 0 and not x["summary"].get("errors") for x in result["verifiers"].values())
    result["status"] = "COMPILE_FAILED" if compile_result["exitCode"] else ("COMPILE_PARTIAL" if not complete else ("VERIFIED" if verified else "STRICT_MISMATCH"))
    save(EVIDENCE / f"{label}-result.json", result)
    return result


for path in [JAR, WORKER, CURRENT, HISTORICAL, *DEPS]:
    if not path.is_file():
        raise FileNotFoundError(path)

output = {
    "schema": "agent45-wave3-vineflower-closure-trials-v1",
    "original": record(JAR),
    "workerSource": record(WORKER),
    "driver": record(pathlib.Path(__file__)),
    "candidateTrials": [trial(spec) for spec in SPECS],
}
save(EVIDENCE / "trials.json", output)
print(json.dumps({"output": record(EVIDENCE / "trials.json"), "trials": [{"label": item["label"], "status": item["status"], "emitted": len(item["emitted"]), "verifiers": {name: verifier["summary"] for name, verifier in item["verifiers"].items()}} for item in output["candidateTrials"]]}, indent=2))
