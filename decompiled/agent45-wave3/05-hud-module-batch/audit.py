from __future__ import annotations

import hashlib
import json
import pathlib
import zipfile

ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
JAR = ROOT / "lunar-original.jar"


def digest(path: pathlib.Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def record(path: pathlib.Path) -> dict:
    return {
        "path": path.relative_to(ROOT).as_posix(),
        "bytes": path.stat().st_size,
        "sha256": digest(path),
    }


def rows(value: dict) -> list:
    for key in ("classes", "accepted", "entries", "rows"):
        if isinstance(value.get(key), list):
            return value[key]
    raise ValueError(f"unrecognized manifest shape: {list(value)}")


def entries_from(path: pathlib.Path) -> set[str]:
    value = json.loads(path.read_text(encoding="utf-8-sig"))
    result = set()
    for row in rows(value):
        result.add(row["entry"] if isinstance(row, dict) else row)
    return result


base_path = ROOT / "decompiled/roundtrip-candidates/cycle-index-v8/class-index.json"
v9_path = ROOT / "decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json"
base_manifest = json.loads(base_path.read_text(encoding="utf-8-sig"))
admitted = {r["entry"] if isinstance(r, dict) else r for r in rows(base_manifest)}
if len(admitted) != 502:
    raise AssertionError(f"cycle-index-v8 identity count {len(admitted)} != 502")

v9 = json.loads(v9_path.read_text(encoding="utf-8-sig"))
if digest(base_path) != v9["baseline"]["sha256"]:
    raise AssertionError("cycle-index-v8 hash does not match v9 baseline pin")
manifest_refs = []
input_records = [record(base_path), record(v9_path)]
for contribution in v9["contributions"]:
    manifest_path = ROOT / contribution["path"]
    contributed = entries_from(manifest_path)
    expected = contribution["new_ordinary"] + contribution["new_adapted"]
    if len(contributed) != expected:
        raise AssertionError(f"v9 contribution count mismatch: {manifest_path}")
    overlap = contributed & admitted
    if overlap:
        raise AssertionError(f"duplicate v9 identities: {sorted(overlap)[:3]}")
    admitted.update(contributed)
    input_records.append(record(manifest_path))
if len(admitted) != v9["current"]["union"]:
    raise AssertionError(f"v9 union {len(admitted)} != {v9['current']['union']}")
prior_path = v9_path
prior_union = len(admitted)

for number in range(1, 21):
    path = ROOT / f"decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-{number:03}.json"
    value = json.loads(path.read_text(encoding="utf-8-sig"))
    previous = value["previous"]
    if previous["path"] != prior_path.relative_to(ROOT).as_posix():
        raise AssertionError(f"admissions-{number:03} predecessor path mismatch")
    if previous["sha256"] != digest(prior_path):
        raise AssertionError(f"admissions-{number:03} predecessor hash mismatch")
    if previous["union"] != prior_union:
        raise AssertionError(f"admissions-{number:03} predecessor count mismatch")
    manifest_refs.append(value["contribution"])
    input_records.append(record(path))
    prior_path = path
    prior_union = value["current"]["union"]

for contribution in manifest_refs:
    manifest_path = ROOT / contribution["path"]
    if "sha256" in contribution and digest(manifest_path) != contribution["sha256"]:
        raise AssertionError(f"contribution hash mismatch: {manifest_path}")
    contributed = entries_from(manifest_path)
    expected = contribution["new_ordinary"] + contribution["new_adapted"]
    if len(contributed) != expected:
        raise AssertionError(f"contribution count mismatch: {manifest_path}")
    overlap = contributed & admitted
    if overlap:
        raise AssertionError(f"duplicate admission identities: {sorted(overlap)[:3]}")
    admitted.update(contributed)
    input_records.append(record(manifest_path))

head = json.loads(prior_path.read_text(encoding="utf-8-sig"))
expected_counts = head["current"]
if len(admitted) != expected_counts["union"] or len(admitted) != 682:
    raise AssertionError(f"reconstructed union {len(admitted)} != expected 682")
if expected_counts["ordinary"] + expected_counts["adapted"] != len(admitted):
    raise AssertionError("head counts do not sum to the reconstructed union")

with zipfile.ZipFile(JAR) as archive:
    original_entries = {name for name in archive.namelist() if name.endswith(".class")}
    candidates = [
        ("direction-simple-renderer", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI", "decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java"),
        ("direction-module", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC", None),
        ("direction-normal-renderer", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC", "decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java"),
        ("direction-legacy-renderer", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", "decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java"),
        ("direction-compass-renderer", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", "decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java"),
        ("direction-point-helper", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", None),
        ("fps-helper", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC", None),
        ("coordinates-formatter", "com/moonsworth/lunar/client/util/HOCOROROOHOOCRHOROHHCIOOHIIIRO", None),
        ("crosshair-texture-helper", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO", "decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java"),
        ("crosshair-child-renderer", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", "decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java"),
        ("armor-module", "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", None),
        ("coordinates-numeric-helper", "com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR", None),
    ]
    screened = []
    for label, owner, source_rel in candidates:
        closure = sorted(name for name in original_entries if name == owner + ".class" or name.startswith(owner + "$"))
        source = ROOT / source_rel if source_rel else None
        screened.append({
            "label": label,
            "owner": owner,
            "source": record(source) if source and source.is_file() else (source_rel if source_rel else None),
            "original_closure": closure,
            "admitted_overlap": sorted(set(closure) & admitted),
            "unadmitted_closure": sorted(set(closure) - admitted),
            "closure_complete_in_jar": bool(closure),
        })

result = {
    "schema": "agent45-wave3-hud-admission-screen-v1",
    "admission_head": record(prior_path),
    "counts": expected_counts,
    "reconstructed_identity_count": len(admitted),
    "contributions_verified": len(manifest_refs),
    "duplicate_contribution_identities": 0,
    "original_jar": record(JAR),
    "original_class_entries": len(original_entries),
    "pinned_inputs": input_records,
    "candidate_closures": screened,
    "qualification": "Closure/admission overlap screening only; this is not compilation, verifier, runtime, or admission evidence.",
}
out = OWN / "evidence" / "closure-screen.json"
out.parent.mkdir(parents=True, exist_ok=True)
out.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
print(json.dumps({"output": out.relative_to(ROOT).as_posix(), "counts": expected_counts, "candidates": [{"label": x["label"], "closure": len(x["original_closure"]), "overlap": len(x["admitted_overlap"]), "remaining": len(x["unadmitted_closure"])} for x in screened]}, indent=2))
