"""Task 27: static original-JAR evidence; never loads or executes target classes."""
from pathlib import Path
import csv
import hashlib
import json
import subprocess
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OUT = Path(__file__).resolve().parent
JAR = ROOT / "lunar-original.jar"
JAVAP = Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe")
P = "com/moonsworth/lunar/client/"
MODULE = P + "OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/"
ZOOM = MODULE + "RCRRCRHHHROHIICRIORCORRRHOIHOO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
FOV = MODULE + "OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
EVENT = P + "OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
MATH = P + "util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR"
TICK = P + "OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC"
TARGETS = {
    "zoom": ZOOM,
    "fov": FOV,
    "fov-event": EVENT,
    "fov-event-zoom": EVENT + "$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
    "fov-event-base": EVENT + "$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
    "math": MATH,
    "zoom-step-event": TICK,
}


def sha(path):
    with path.open("rb") as source:
        return hashlib.file_digest(source, "sha256").hexdigest()


def main():
    evidence = OUT / "evidence"
    evidence.mkdir(exist_ok=True)
    commands = []
    inputs = []
    version = subprocess.run([str(JAVAP), "-version"], capture_output=True, text=True, check=True)
    commands.append({"argv": [str(JAVAP), "-version"], "exit_code": version.returncode,
                     "stdout": version.stdout.strip(), "stderr": version.stderr.strip()})
    inputs.append({"path": JAR.relative_to(ROOT).as_posix(), "sha256": sha(JAR), "bytes": JAR.stat().st_size})
    with zipfile.ZipFile(JAR) as archive:
        for label, owner in TARGETS.items():
            entry = owner + ".class"
            data = archive.read(entry)
            args = [str(JAVAP), "-classpath", str(JAR), "-p", "-c", "-s", "-l", owner.replace("/", ".")]
            completed = subprocess.run(args, capture_output=True, text=True, check=True)
            destination = evidence / (label + ".javap.txt")
            destination.write_text(completed.stdout, encoding="utf-8", newline="\n")
            commands.append({"argv": args, "exit_code": completed.returncode,
                             "output": destination.relative_to(OUT).as_posix(), "stderr": completed.stderr})
            inputs.append({"jar_entry": entry, "sha256": hashlib.sha256(data).hexdigest(), "bytes": len(data)})
    source_ranges = {
        "zoom": (ZOOM, [(23, 36), (39, 117), (141, 158)]),
        "fov": (FOV, [(42, 50), (57, 120)]),
        "fov-event": (EVENT, [(11, 65)]),
        "math": (MATH, []),
        "zoom-step-event": (TICK, [(1, 120)]),
    }
    for label, (owner, ranges) in source_ranges.items():
        source = ROOT / "decompiled/render-complete/readable" / (owner + ".java")
        lines = source.read_text(encoding="utf-8").splitlines()
        if label == "math":
            for index, line in enumerate(lines, 1):
                if "float lerp(" in line or "float HRCICCIHHCRCROOIHHCIIHRHOIHOOI(" in line:
                    ranges.append((max(1, index - 1), min(len(lines), index + 8)))
        text = "\n\n".join("\n".join(f"{index}: {lines[index-1]}" for index in range(start, min(end, len(lines)) + 1))
                              for start, end in ranges)
        (evidence / (label + ".source.txt")).write_text(text + "\n", encoding="utf-8")
        inputs.append({"path": source.relative_to(ROOT).as_posix(), "sha256": sha(source),
                       "bytes": source.stat().st_size, "ranges": ranges})
    index = ROOT / "fabric-mod/build/deobfuscation/bytecode/references.csv"
    selected = []
    with index.open(newline="", encoding="utf-8-sig") as handle:
        reader = csv.DictReader(handle)
        names = reader.fieldnames
        for row in reader:
            # Exact owner containment is safe for the native identities and their subclasses.
            if any(value.startswith(ZOOM) or value.startswith(EVENT) for value in row.values() if value):
                selected.append(row)
    with (evidence / "zoom-event-reference-rows.csv").open("w", newline="", encoding="utf-8") as handle:
        writer = csv.DictWriter(handle, fieldnames=names)
        writer.writeheader()
        writer.writerows(selected)
    inputs.append({"path": index.relative_to(ROOT).as_posix(), "sha256": sha(index), "bytes": index.stat().st_size})
    manifest = {"task": 27, "method": "javap disassembly and repository source/index inspection",
                "target_execution": False, "network_used": False, "compiler_invoked": False,
                "javap_version": version.stdout.strip(), "reference_rows_selected": len(selected),
                "inputs": inputs, "commands": commands}
    (OUT / "capture-manifest.json").write_text(json.dumps(manifest, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"javap_version": version.stdout.strip(), "jar_sha256": inputs[0]["sha256"],
                      "classes_disassembled": len(TARGETS), "reference_rows": len(selected),
                      "output": str(OUT)}, indent=2))


if __name__ == "__main__":
    main()
