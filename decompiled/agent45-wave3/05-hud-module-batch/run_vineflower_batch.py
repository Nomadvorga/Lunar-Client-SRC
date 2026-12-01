from __future__ import annotations

import datetime
import hashlib
import json
import pathlib
import subprocess
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
SCREEN = OWN / "evidence/closure-screen.json"
ORIGINAL = ROOT / "lunar-original.jar"
VINEFLOWER = ROOT / "decompiled/tools/vineflower/vineflower-1.12.0.jar"
JAVA = pathlib.Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe")
OUT = OWN / "evidence/vineflower-exact"


def sha(path: pathlib.Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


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


screen = json.loads(SCREEN.read_text(encoding="utf-8-sig"))
OUT.mkdir(parents=True, exist_ok=True)
batch = {
    "schema": "agent45-wave3-vineflower-exact-input-batch-v1",
    "tool": record(VINEFLOWER),
    "java": record(JAVA),
    "original": record(ORIGINAL),
    "screen": record(SCREEN),
    "attempts": [],
}

with zipfile.ZipFile(ORIGINAL) as archive:
    for candidate in screen["candidate_closures"]:
        if candidate["admitted_overlap"] or not candidate["unadmitted_closure"]:
            continue
        label = candidate["label"]
        input_dir = OUT / "inputs" / label
        output_dir = OUT / "outputs" / label
        receipt_dir = OUT / "commands"
        input_dir.mkdir(parents=True, exist_ok=False)
        if output_dir.exists():
            raise FileExistsError(output_dir)
        entries = []
        for entry in candidate["original_closure"]:
            data = archive.read(entry)
            dest = input_dir / pathlib.PurePosixPath(entry)
            dest.parent.mkdir(parents=True, exist_ok=True)
            dest.write_bytes(data)
            entries.append({"entry": entry, "input": record(dest), "originalSha256": hashlib.sha256(data).hexdigest()})

        argv = [
            str(JAVA), "-Xmx768m", "-jar", str(VINEFLOWER),
            "--folder", "--skip-extra-files", "--thread-count=1",
            f"-e={ORIGINAL}", str(input_dir), str(output_dir),
        ]
        started = datetime.datetime.now(datetime.timezone.utc).isoformat()
        process = subprocess.run(argv, cwd=ROOT, capture_output=True)
        stdout = receipt_dir / f"{label}.stdout.log"
        stderr = receipt_dir / f"{label}.stderr.log"
        stdout.parent.mkdir(parents=True, exist_ok=True)
        stdout.write_bytes(process.stdout)
        stderr.write_bytes(process.stderr)
        java_sources = sorted(output_dir.rglob("*.java")) if output_dir.exists() else []
        outputs = [record(path) for path in sorted(output_dir.rglob("*")) if path.is_file()] if output_dir.exists() else []
        attempt = {
            "label": label,
            "owner": candidate["owner"],
            "inputClosure": entries,
            "argv": argv,
            "startedUtc": started,
            "finishedUtc": datetime.datetime.now(datetime.timezone.utc).isoformat(),
            "exitCode": process.returncode,
            "stdout": record(stdout),
            "stderr": record(stderr),
            "javaSources": [record(path) for path in java_sources],
            "outputInventory": outputs,
            "targetClassesLoadedOrExecuted": False,
        }
        save(receipt_dir / f"{label}.command.json", attempt)
        batch["attempts"].append(attempt)
        print(label, "exit", process.returncode, "java", len(java_sources), flush=True)

save(OUT / "batch.json", batch)
print(json.dumps({"batch": rel(OUT / "batch.json"), "attempts": [{"label": x["label"], "exitCode": x["exitCode"], "javaSources": len(x["javaSources"])} for x in batch["attempts"]]}, indent=2))
