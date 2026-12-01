"""Carry the successful partial capture and add original bootstrap evidence."""
from pathlib import Path
import hashlib
import json
import shutil
import subprocess

OUT = Path(__file__).resolve().parent
PARTIAL = OUT.parent
ROOT = OUT.parents[3]
JAVAP = Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe")
ZOOM = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RCRRCRHHHROHIICRIORCORRRHOIHOO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"


def sha(path):
    with path.open("rb") as stream:
        return hashlib.file_digest(stream, "sha256").hexdigest()


def main():
    evidence = OUT / "evidence"
    evidence.mkdir(exist_ok=True)
    old = json.loads((PARTIAL / "capture-manifest.json").read_text(encoding="utf-8"))
    pins = []
    for pin in old["inputs"]:
        if "path" in pin:
            path = ROOT / pin["path"]
            actual = sha(path)
            if actual != pin["sha256"]:
                raise ValueError(f"Partial input changed: {pin['path']}")
            pins.append({**pin, "verified_sha256": actual})
        else:
            pins.append(pin)
    carried = []
    for original in sorted((PARTIAL / "evidence").iterdir()):
        if not original.is_file():
            continue
        destination = evidence / original.name
        if destination.exists():
            raise FileExistsError(destination)
        shutil.copyfile(original, destination)
        carried.append({"source": original.relative_to(ROOT).as_posix(),
                        "destination": destination.relative_to(OUT).as_posix(),
                        "sha256": sha(original), "copy_sha256": sha(destination)})
    args = [str(JAVAP), "-classpath", str(ROOT / "lunar-original.jar"), "-p", "-c", "-s", "-l", "-v", ZOOM.replace("/", ".")]
    result = subprocess.run(args, capture_output=True, text=True, check=True)
    output = evidence / "zoom.verbose.javap.txt"
    output.write_text(result.stdout, encoding="utf-8", newline="\n")
    manifest = {
        "task": 27, "attempt": 2, "status": "STATIC_CAPTURE_COMPLETE",
        "admission_baseline_context_only": "667 identities via admissions-017 (coordinator-provided; no admission change)",
        "partial_manifest": {"path": (PARTIAL / "capture-manifest.json").relative_to(ROOT).as_posix(),
                             "sha256": sha(PARTIAL / "capture-manifest.json")},
        "inputs": pins, "carried_evidence": carried,
        "new_commands": [{"argv": args, "exit_code": result.returncode,
                           "stderr": result.stderr, "output": output.relative_to(OUT).as_posix(),
                           "output_sha256": sha(output)}],
        "prior_shell_receipts": [
            {"command": "python decompiled/agent45-wave2/27-fov-zoom-flow/capture_evidence.py", "exit_code": 1,
             "outcome": "Microsoft Store python alias unavailable; no evidence emitted by this command"},
            {"command": "Get-Command py, python, python3, javap -ErrorAction SilentlyContinue | Select-Object Name,Source; bounded Python install-directory discovery", "exit_code": 0},
            {"command": "py -0p", "exit_code": 0, "outcome": "Python 3.14 launcher located"},
            {"command": "py -3.14 decompiled/agent45-wave2/27-fov-zoom-flow/capture_evidence.py", "exit_code": 0,
             "outcome": "Seven javap captures and 263 filtered reference rows; preserved without replay"}
        ],
        "target_execution": False, "network_used": False, "nested_agents": 0,
        "compiler_invoked": False, "partial_outputs_preserved": True,
    }
    (OUT / "capture-manifest.json").write_text(json.dumps(manifest, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"new_disassemblies": 1, "carried_files": len(carried),
                      "input_pins_verified": len(pins), "output": str(output), "exit_code": result.returncode}, indent=2))


if __name__ == "__main__":
    main()
