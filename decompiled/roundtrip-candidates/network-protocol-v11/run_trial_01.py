#!/usr/bin/env python3
"""Run the preregistered official OriginalRoundtrip trial once."""
from __future__ import annotations

import datetime as dt
import hashlib
import json
import os
from pathlib import Path
import subprocess
import sys


ROOT = Path(__file__).resolve().parents[3]
SCOPE = ROOT / "decompiled/roundtrip-candidates/network-protocol-v11"
EVIDENCE = SCOPE / "evidence"
PREREG = json.loads((SCOPE / "preregistration.json").read_text(encoding="utf-8"))
MANIFEST = SCOPE / "trial-01-manifest.json"
OUTPUT = ROOT / "fabric-mod/build/network-protocol-v11-work/trial-01"
JAVA = Path(r"C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe")
JAVAC = Path(r"C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe")
RECEIPT = EVIDENCE / "commands/trial-01-launch.json"
LOG = EVIDENCE / "commands/trial-01-launch.log"


def sha(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def now() -> str:
    return dt.datetime.now(dt.timezone.utc).isoformat()


def save(receipt: dict) -> None:
    RECEIPT.parent.mkdir(parents=True, exist_ok=True)
    RECEIPT.write_text(json.dumps(receipt, indent=2) + "\n", encoding="utf-8")


def main() -> int:
    if PREREG.get("status") != "PREREGISTERED_BEFORE_TARGET_COMPILER":
        raise SystemExit("Refusing to run without preregistration.")
    if OUTPUT.exists() or RECEIPT.exists() or LOG.exists():
        raise SystemExit("Refusing to overwrite a prior trial output or receipt.")
    if not JAVA.is_file() or not JAVAC.is_file():
        raise SystemExit("Pinned JDK 17 launcher/compiler is missing.")
    if sha(ROOT / "lunar-original.jar") != PREREG["frozen_original_jar_sha256"]:
        raise SystemExit("Original archive pin does not match.")
    if sha(ROOT / "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java") != PREREG["frozen_verifier_sha256"]:
        raise SystemExit("Strict verifier pin does not match.")
    for pinned in PREREG["pinned_inputs"]:
        path = ROOT / pinned["path"]
        if not path.is_file() or sha(path) != pinned["sha256"]:
            raise SystemExit("Pinned input changed before launch: " + pinned["path"])

    argv = [
        str(JAVA),
        "-Xmx768m",
        "fabric-mod/tools/deobfuscation/OriginalRoundtrip.java",
        "--workspace-root",
        str(ROOT),
        "--manifest",
        str(MANIFEST.relative_to(ROOT)).replace("\\", "/"),
        "--output",
        str(OUTPUT.relative_to(ROOT)).replace("\\", "/"),
        "--javac",
        str(JAVAC),
        "--timeout-seconds",
        "240",
    ]
    child_env = os.environ.copy()
    prior_java_options = {
        key: child_env.pop(key, None)
        for key in ("JAVA_TOOL_OPTIONS", "JDK_JAVA_OPTIONS")
    }
    prior_java_options["_JAVA_OPTIONS"] = child_env.get("_JAVA_OPTIONS")
    child_env["_JAVA_OPTIONS"] = "-Xmx512m"
    start = now()
    receipt = {
        "schema": "original-roundtrip-direct-launch-v1",
        "status": "STARTING",
        "started_at_utc": start,
        "finished_at_utc": None,
        "exit_code": None,
        "argv": argv,
        "cwd": str(ROOT),
        "timeout_seconds": 360,
        "runner_source": "fabric-mod/tools/deobfuscation/OriginalRoundtrip.java",
        "runner_source_sha256": sha(ROOT / "fabric-mod/tools/deobfuscation/OriginalRoundtrip.java"),
        "java_sha256": sha(JAVA),
        "javac_sha256": sha(JAVAC),
        "manifest_sha256": sha(MANIFEST),
        "pinned_memory_environment": {
            "_JAVA_OPTIONS": "-Xmx512m",
            "removed_environment_options": prior_java_options,
            "note": "The runner passes 768 MiB launcher flags; _JAVA_OPTIONS was validated to cap Temurin 17 MaxHeapSize at 512 MiB and is applied to this process tree.",
        },
        "output_directory": str(OUTPUT.relative_to(ROOT)).replace("\\", "/"),
        "stdout_log": str(LOG.relative_to(ROOT)).replace("\\", "/"),
    }
    save(receipt)
    try:
        completed = subprocess.run(
            argv,
            cwd=ROOT,
            env=child_env,
            stdin=subprocess.DEVNULL,
            stdout=subprocess.PIPE,
            stderr=subprocess.STDOUT,
            timeout=360,
            check=False,
        )
        LOG.write_bytes(completed.stdout)
        receipt["finished_at_utc"] = now()
        receipt["exit_code"] = completed.returncode
        receipt["status"] = "COMPLETED"
        receipt["stdout_log_sha256"] = sha(LOG)
        receipt["stdout_log_bytes"] = LOG.stat().st_size
        report = OUTPUT / "report.json"
        if report.is_file():
            receipt["report_path"] = str(report.relative_to(ROOT)).replace("\\", "/")
            receipt["report_sha256"] = sha(report)
        save(receipt)
        sys.stdout.buffer.write(completed.stdout)
        return completed.returncode
    except subprocess.TimeoutExpired as exc:
        payload = exc.stdout or b""
        LOG.write_bytes(payload if isinstance(payload, bytes) else payload.encode())
        receipt["finished_at_utc"] = now()
        receipt["status"] = "TIMEOUT_EXIT_UNKNOWN"
        receipt["stdout_log_sha256"] = sha(LOG)
        receipt["stdout_log_bytes"] = LOG.stat().st_size
        save(receipt)
        return 124


if __name__ == "__main__":
    raise SystemExit(main())
