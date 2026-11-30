"""Cycle-eight agent15: saved-evidence-only capture; never executes old tools."""
from __future__ import annotations

import argparse
import datetime as dt
import gzip
import hashlib
import json
import os
from pathlib import Path
import sys

ROOT = Path(__file__).resolve().parents[3]
OWN = Path(__file__).resolve().parent
STATE = OWN / "evidence" / "capture-observations.json"
PREFIX = "decompiled/roundtrip-candidates/verified-source-bundle-v8/"
DOC = "fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v8.md"


def now():
    return dt.datetime.now(dt.timezone.utc).isoformat()


def sha(data):
    return hashlib.sha256(data).hexdigest()


def dump(path, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, ensure_ascii=False, indent=2) + "\n", encoding="utf-8", newline="\n")


def load_state():
    if STATE.exists():
        return json.loads(STATE.read_text(encoding="utf-8"))
    return {"schema": "agent15-protected-capture-v1", "startedUtc": now(), "observations": []}


def canonical(path):
    p = Path(path)
    p = (ROOT / p).resolve() if not p.is_absolute() else p.resolve()
    rel = p.relative_to(ROOT).as_posix()
    if "/.git/" in "/" + rel.lower() + "/":
        raise ValueError("Git internals forbidden")
    if "-v8" in rel and not rel.startswith(PREFIX) and rel != DOC and not rel.startswith("decompiled/roundtrip-candidates/cycle-v8-coordination/"):
        raise ValueError("Concurrent eighth-cycle scope forbidden: " + rel)
    return p, rel


def consume(path, role="saved-evidence", preserve=True):
    p, rel = canonical(path)
    state = load_state()
    key = os.path.normcase(str(p)).replace("\\", "/").lower()
    existing = [r for r in state["observations"] if r["resolvedWindowsKey"] == key]
    before_start = now()
    before = p.read_bytes()
    before_sha = sha(before)
    before_end = now()
    if any(r["beforeSha256"] != before_sha for r in existing):
        raise ValueError("Conflicting/current changed protected input: " + rel)
    row = {
        "path": rel, "resolvedWindowsKey": key, "role": role,
        "beforeHashStartedUtc": before_start, "beforeHashCompletedUtc": before_end,
        "beforeSha256": before_sha, "bytes": len(before),
        "timingClassification": "before-this-freeze-read-only-not-before-historical-execution",
    }
    state["observations"].append(row)
    dump(STATE, state)
    # Reopen only after the before observation is durable.
    data = p.read_bytes()
    if sha(data) != before_sha:
        raise ValueError("Input changed during protected read: " + rel)
    if preserve:
        obj = OWN / "objects" / "metadata" / before_sha[:2] / (before_sha + ".gz")
        packed = gzip.compress(data, compresslevel=9, mtime=0)
        if obj.exists() and obj.read_bytes() != packed:
            raise ValueError("Content-address collision: " + rel)
        if not obj.exists():
            obj.parent.mkdir(parents=True, exist_ok=True)
            obj.write_bytes(packed)
        reread = obj.read_bytes()
        if gzip.decompress(reread) != data:
            raise ValueError("Lossless object readback failed: " + rel)
        row.update({"object": obj.relative_to(ROOT).as_posix(), "compressedBytes": len(reread), "compressedSha256": sha(reread), "expandedBytes": len(data), "expandedSha256": before_sha, "checkedReadback": True})
    row["readCompletedUtc"] = now()
    # State may have been updated only in this synchronous function.
    state["observations"][-1] = row
    dump(STATE, state)
    return data


def shape(value, depth=0):
    if depth >= 3:
        if isinstance(value, dict):
            return {"type": "object", "keys": list(value)[:40], "keyCount": len(value)}
        if isinstance(value, list):
            return {"type": "array", "length": len(value), "sample": value[:1] if len(str(value[:1])) < 4000 else "large"}
        return value
    if isinstance(value, dict):
        return {k: shape(v, depth + 1) for k, v in value.items()}
    if isinstance(value, list):
        return {"length": len(value), "sample": [shape(v, depth + 1) for v in value[:2]]}
    return value


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("action", choices=["pin", "inspect", "text"])
    parser.add_argument("paths", nargs="+")
    args = parser.parse_args()
    for path in args.paths:
        if args.action == "pin":
            data = consume(path, "protected-input-pin", preserve=False)
            print(json.dumps({"path": path, "bytes": len(data), "sha256": sha(data)}))
        else:
            data = consume(path)
            print("FILE " + path)
            print(json.dumps(shape(json.loads(data)), ensure_ascii=False, indent=2) if args.action == "inspect" else data.decode("utf-8-sig"))


if __name__ == "__main__":
    main()
