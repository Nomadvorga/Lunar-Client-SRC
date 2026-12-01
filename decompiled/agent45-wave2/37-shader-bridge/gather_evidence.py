"""Read repository evidence and javap the original JAR; never load target code."""
import csv
import hashlib
import io
import json
from pathlib import Path
import subprocess
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[3]
OUT = Path(__file__).resolve().parent
EVIDENCE = OUT / "evidence"
EVIDENCE.mkdir(exist_ok=True)
INDEX = ROOT / "fabric-mod/build/deobfuscation/bytecode"
JAR = ROOT / "lunar-original.jar"
JDK = Path("C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot")
BR = "com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
CL = "com/moonsworth/lunar/client"
MOD = CL + "/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC"
VIS = CL + "/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC"
OWNERS = {
    "lighting": MOD + "/HHIICHROIRHHCIRCIIOCOOHICCRIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
    "bridge-facade": BR + "/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
    "config-provider": BR + "/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC",
    "config": BR + "/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC",
    "shader-commands": BR + "/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/RRHICHRIRRRCORIIIOICHIOIROCCRO",
    "external-registry": CL + "/RRHICHRIRRRCORIIIOICHIOIROCCRO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
    "external-marker": CL + "/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
    "external-shader": CL + "/RRHICHRIRRRCORIIIOICHIOIROCCRO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
    "gecko-gate": VIS + "/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH",
    "worldedit-cui": MOD + "/HCROIIRROOIHHCRIHOIOCRHRCHRORH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC",
    "visual-gate-rrh": VIS + "/RRHICHRIRRRCORIIIOICHIOIROCCRO",
    "visual-gate-cri": VIS + "/CRIHCRIRROOHHOHCCHOCIICHHIRRHR",
    "visual-gate-oco": VIS + "/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR",
}

def sha(path):
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(chunk)
    return h.hexdigest()

def save_json(name, data):
    (EVIDENCE / name).write_text(json.dumps(data, indent=2) + "\n", encoding="utf-8")

def class_header(data):
    stream = io.BytesIO(data)
    def u1(): return int.from_bytes(stream.read(1), "big")
    def u2(): return int.from_bytes(stream.read(2), "big")
    def u4(): return int.from_bytes(stream.read(4), "big")
    if u4() != 0xCAFEBABE:
        raise ValueError("not a class")
    minor, major = u2(), u2()
    pool = [None] * u2()
    i = 1
    while i < len(pool):
        tag = u1()
        if tag == 1:
            pool[i] = (tag, stream.read(u2()).decode("utf-8", errors="replace"))
        elif tag in (7, 8, 16, 19, 20):
            pool[i] = (tag, u2())
        elif tag in (3, 4):
            stream.read(4)
        elif tag in (5, 6):
            stream.read(8)
            i += 1
        elif tag in (9, 10, 11, 12, 17, 18):
            stream.read(4)
        elif tag == 15:
            stream.read(3)
        else:
            raise ValueError(f"unsupported constant tag {tag}")
        i += 1
    def utf(idx): return pool[idx][1]
    def cls(idx): return utf(pool[idx][1]) if idx else None
    access, owner, parent = u2(), cls(u2()), cls(u2())
    interfaces = [cls(u2()) for _ in range(u2())]
    def members():
        result = []
        for _ in range(u2()):
            flags, name, desc = u2(), utf(u2()), utf(u2())
            attributes = []
            for _ in range(u2()):
                attributes.append(utf(u2()))
                stream.read(u4())
            result.append({"name": name, "descriptor": desc, "access": f"0x{flags:04x}", "has_code": "Code" in attributes})
        return result
    fields, methods = members(), members()
    return {"class": owner, "super": parent, "interfaces": interfaces, "access": f"0x{access:04x}", "major": major, "methods": methods}

def main():
    commands = []
    versions = {}
    for exe in ("java", "javap"):
        cmd = [str(JDK / "bin" / f"{exe}.exe"), "-version"]
        proc = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", errors="replace", check=False)
        commands.append({"argv": cmd, "exit_code": proc.returncode})
        versions[exe] = (proc.stdout + proc.stderr).strip()
    for label, owner in OWNERS.items():
        cmd = [str(JDK / "bin/javap.exe"), "-classpath", str(JAR), "-p", "-s", "-c"]
        if label in ("lighting", "external-shader", "config"):
            cmd.append("-v")
        cmd.append(owner.replace("/", "."))
        proc = subprocess.run(cmd, capture_output=True, text=True, encoding="utf-8", errors="replace", check=False)
        (EVIDENCE / f"{label}.javap.txt").write_text(proc.stdout, encoding="utf-8")
        (EVIDENCE / f"{label}.javap.stderr.txt").write_text(proc.stderr, encoding="utf-8")
        commands.append({"argv": cmd, "exit_code": proc.returncode, "stdout": f"evidence/{label}.javap.txt", "stderr": f"evidence/{label}.javap.stderr.txt"})
        if proc.returncode:
            raise RuntimeError(f"javap failed for {label}")

    rows_by_file = {}
    owner_set = set(OWNERS.values())
    for filename, predicate in (
        ("methods.csv", lambda r: r["class"] in owner_set),
        ("references.csv", lambda r: r["source_class"] in owner_set or r["target_owner"] in owner_set),
        ("inheritance.csv", lambda r: r["class"] in owner_set or r["target"] in owner_set),
    ):
        with (INDEX / filename).open(newline="", encoding="utf-8-sig") as stream:
            reader = csv.DictReader(stream)
            # Inheritance's fourth column is called target or super depending on index generation.
            if filename == "inheritance.csv":
                target_key = reader.fieldnames[-1]
                predicate = lambda r: r["class"] in owner_set or r[target_key] in owner_set
            selected = []
            for line, row in enumerate(reader, 2):
                if predicate(row):
                    selected.append({"index_line": line, **row})
        rows_by_file[filename] = selected
        save_json("selected-" + filename.replace(".csv", ".json"), selected)

    headers = []
    failures = []
    class_hashes = {}
    with zipfile.ZipFile(JAR) as archive:
        for info in archive.infolist():
            if not info.filename.endswith(".class"):
                continue
            try:
                data = archive.read(info)
                header = class_header(data)
                headers.append(header)
                if header["class"] in owner_set:
                    class_hashes[info.filename] = {"sha256": hashlib.sha256(data).hexdigest(), "bytes": len(data)}
            except Exception as error:
                failures.append({"entry": info.filename, "error": str(error)})
    targets = [OWNERS[k] for k in ("config-provider", "config", "shader-commands", "external-shader")]
    graph = {h["class"]: ([h["super"]] if h["super"] else []) + h["interfaces"] for h in headers}
    def reaches(owner, target, seen=None):
        seen = set() if seen is None else seen
        if owner in seen: return False
        seen.add(owner)
        return any(p == target or reaches(p, target, seen) for p in graph.get(owner, []))
    audited = {}
    for target in targets:
        implementers = [h for h in headers if h["class"] != target and reaches(h["class"], target)]
        audited[target] = {"transitive_subtypes": [{k: h[k] for k in ("class", "super", "interfaces", "access")} for h in implementers]}
    names = {"hasShaders", "lunar$areShadersEnabledInConfig", "lunar$getShaderPack", "lunar$toggleShaders", "lunar$setShaderPack"}
    declarations = [{"class": h["class"], **m} for h in headers for m in h["methods"] if m["name"] in names]
    save_json("original-jar-audit.json", {"jar": "lunar-original.jar", "jar_sha256": sha(JAR), "class_count": len(headers), "parse_failures": failures, "interfaces": audited, "shader_method_declarations": declarations, "selected_class_hashes": class_hashes})
    source_paths = [ROOT / "decompiled/render-complete/readable" / (o + ".java") for o in owner_set]
    source_paths += [ROOT / "fabric-mod/src/client/java/dev/renderhud/modules/lighting/LightingShaderIntegration.java", ROOT / "fabric-mod/docs/deobfuscation/REAL-MODULE-FLOWS-BATCH-01.md", ROOT / "fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md", ROOT / "fabric-mod/docs/generated/native-module-traces.csv", ROOT / "decompiled/agent45-wave2/README.md", ROOT / "fabric-mod/docs/deobfuscation/README.md"]
    save_json("inputs.json", {"owners": OWNERS, "python": sys.version, "versions": versions, "inputs": [{"path": p.relative_to(ROOT).as_posix(), "sha256": sha(p), "bytes": p.stat().st_size} for p in sorted(source_paths) if p.exists()], "indexes": [{"path": (INDEX / f).relative_to(ROOT).as_posix(), "sha256": sha(INDEX / f), "bytes": (INDEX / f).stat().st_size, "retained_rows": len(rows)} for f, rows in rows_by_file.items()]})
    save_json("commands.json", commands)
    print(json.dumps({"class_count": len(headers), "parse_failures": failures, "declarations": declarations, "subtype_counts": {k: len(v["transitive_subtypes"]) for k, v in audited.items()}, "retained_index_rows": {k: len(v) for k, v in rows_by_file.items()}, "javap_count": len(OWNERS)}, indent=2))

if __name__ == "__main__":
    main()
