from __future__ import annotations

import hashlib
import json
import pathlib
import sys


ROOT = pathlib.Path(__file__).resolve().parents[3]
OWN = pathlib.Path(__file__).resolve().parent
BUILD = ROOT / "fabric-mod/build/agent45-wave3/05-hud-module-batch"
OUT = OWN / "inventory.json"
SEAL = OWN / "inventory.sha256"
EXCLUDED = {OUT.resolve(), SEAL.resolve()}


def sha256(path: pathlib.Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def display(path: pathlib.Path) -> str:
    resolved = path.resolve()
    try:
        return resolved.relative_to(ROOT.resolve()).as_posix()
    except ValueError:
        return resolved.as_posix()


def add_file(files: dict[str, pathlib.Path], path: pathlib.Path) -> None:
    if not path.is_file() or path.resolve() in EXCLUDED:
        return
    files[display(path)] = path


def owned_files() -> dict[str, pathlib.Path]:
    files: dict[str, pathlib.Path] = {}
    for tree in (OWN, BUILD):
        if tree.is_dir():
            for path in tree.rglob("*"):
                add_file(files, path)
    return files


def resolve_reference(value: str, manifest: pathlib.Path) -> pathlib.Path:
    candidate = pathlib.Path(value)
    if candidate.is_absolute():
        return candidate
    for base in (ROOT, manifest.parent, OWN):
        path = base / candidate
        if path.is_file():
            return path
    return ROOT / candidate


def build() -> None:
    files = owned_files()
    references: list[dict] = []
    for manifest in sorted(OWN.rglob("*.json")):
        if not manifest.is_file() or manifest.resolve() == OUT.resolve():
            continue
        value = json.loads(manifest.read_text(encoding="utf-8-sig"))

        def visit(node: object) -> None:
            if isinstance(node, dict):
                if isinstance(node.get("path"), str):
                    path = resolve_reference(node["path"], manifest)
                    if path.resolve() not in EXCLUDED:
                        references.append({"manifest": display(manifest), "file": display(path), "expectedSha256": node.get("sha256")})
                        add_file(files, path)
                for child in node.values():
                    visit(child)
            elif isinstance(node, list):
                for child in node:
                    visit(child)

        visit(value)

    entries = [{"path": name, "bytes": path.stat().st_size, "sha256": sha256(path)} for name, path in sorted(files.items())]
    records = {row["path"]: row for row in entries}
    missing = sorted({row["file"] for row in references if row["file"] not in records})
    drift = []
    for reference in references:
        actual = records.get(reference["file"])
        if actual and reference["expectedSha256"] and actual["sha256"] != reference["expectedSha256"]:
            driver_revision = reference["file"].startswith(display(OWN) + "/") and reference["file"].endswith(".py")
            drift.append({**reference, "actualSha256": actual["sha256"], "classification": "HISTORICAL_DRIVER_REVISION" if driver_revision else "UNEXPECTED_REFERENCE_DRIFT"})
    inventory = {
        "schema": "agent45-wave3-hud-module-batch-inventory-v1",
        "selfExcluded": True,
        "excludedSealFiles": [display(OUT), display(SEAL)],
        "sealPolicy": "inventory.sha256 hashes this inventory; the inventory and its seal are excluded to avoid a hash cycle.",
        "generatedBy": display(pathlib.Path(__file__)),
        "roots": [display(OWN), display(BUILD)],
        "fileCount": len(entries),
        "ownedAndBuildFileCount": len(owned_files()),
        "totalBytes": sum(row["bytes"] for row in entries),
        "files": entries,
        "missingReferencedFiles": missing,
        "historicalReferenceDrifts": drift,
        "qualification": "File hashes describe retained endpoint bytes. Some command receipts record earlier revisions of task-owned drivers; their original hashes are preserved and listed rather than rewritten.",
    }
    assert not missing, missing
    assert not [row for row in drift if row["classification"] == "UNEXPECTED_REFERENCE_DRIFT"], drift
    OUT.write_text(json.dumps(inventory, indent=2) + "\n", encoding="utf-8")
    SEAL.write_text(sha256(OUT) + "  inventory.json\n", encoding="ascii")
    print(json.dumps({"output": display(OUT), "sha256": sha256(OUT), "fileCount": len(entries), "ownedAndBuildFileCount": inventory["ownedAndBuildFileCount"], "missingReferencedFiles": len(missing), "historicalDriverReferenceDrifts": len(drift)}, indent=2))


def verify() -> None:
    inventory = json.loads(OUT.read_text(encoding="utf-8"))
    assert SEAL.read_text(encoding="ascii") == sha256(OUT) + "  inventory.json\n"
    entries = inventory["files"]
    assert len(entries) == inventory["fileCount"] == len({row["path"] for row in entries})
    names = {row["path"] for row in entries}
    for row in entries:
        path = pathlib.Path(row["path"])
        if not path.is_absolute():
            path = ROOT / path
        assert path.stat().st_size == row["bytes"] and sha256(path) == row["sha256"], row["path"]
    owned = owned_files()
    assert owned.keys() <= names, sorted(owned.keys() - names)
    assert len(owned) == inventory["ownedAndBuildFileCount"]
    assert not inventory["missingReferencedFiles"]
    print(json.dumps({"status": "INTEGRITY_AND_COMPLETENESS_PASS", "inventorySha256": sha256(OUT), "filesRehashed": len(entries), "ownedAndBuildFilesCovered": len(owned), "unlistedOwnedFiles": 0}, indent=2))


if __name__ == "__main__":
    if sys.argv[1:] in ([], ["build"]):
        build()
    elif sys.argv[1:] == ["verify"]:
        verify()
    else:
        raise SystemExit("usage: write_inventory.py [build|verify]")
