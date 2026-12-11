#!/usr/bin/env python3
"""Recount native Pack Preview icon samples from the saved, unmodified framebuffer PNGs."""
import argparse
import hashlib
import json
from pathlib import Path

from PIL import Image

CASES = {
    "default-editor-on": ("EDITOR", "FIRST", True, "default"),
    "default-editor-off": ("EDITOR", "FIRST", False, "default"),
    "default-live-on": ("LIVE", "FIRST", True, "default"),
    "default-live-off": ("LIVE", "FIRST", False, "default"),
    "user-editor-on": ("EDITOR", "FIRST", True, "a"),
    "user-editor-off": ("EDITOR", "FIRST", False, "a"),
    "user-live-on": ("LIVE", "FIRST", True, "a"),
    "user-live-off": ("LIVE", "FIRST", False, "a"),
    "priority-first-editor": ("EDITOR", "FIRST", True, "b"),
    "priority-last-editor": ("EDITOR", "LAST", True, "a"),
    "priority-first-live": ("LIVE", "FIRST", True, "b"),
    "priority-last-live": ("LIVE", "LAST", True, "a"),
}


def require(condition, message):
    if not condition:
        raise ValueError(message)


def argb(value):
    packed = int(value, 16)
    return tuple(packed >> shift & 255 for shift in (16, 8, 0, 24))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("directory", type=Path, help="Parent module-evidence directory")
    parser.add_argument("--require-artifact", required=True)
    parser.add_argument("--output", type=Path)
    args = parser.parse_args()
    root = args.directory.resolve()
    parent = json.loads((root / "result.json").read_text(encoding="utf-8-sig"))
    require(parent["artifactSha256"] == args.require_artifact, "Parent artifact differs")
    require(parent["finished"] is True and parent["assertionsPassed"] is True,
            "Parent scenes and assertions did not finish successfully")
    require(len(parent["scenes"]) == parent["plannedScenes"]
            and all(scene["status"] == "passed" for scene in parent["scenes"])
            and all(row["passed"] is True for row in parent["assertions"]), "Parent coverage failed")
    scenes = {scene["id"]: scene for scene in parent["scenes"]}
    require(len(scenes) == len(parent["scenes"]), "Duplicate parent scene IDs")
    pack = root / "pack-preview"
    report = json.loads((pack / "result.json").read_text(encoding="utf-8"))
    require(report["artifactSha256"] == args.require_artifact, "Pack artifact differs")
    require(all(report[key] is True for key in ("finished", "passed", "restored", "completeMatrix",
                                               "restoreNativeReloadCompleted")), "Pack matrix or restoration failed")
    require(not report["failures"] and report["restoration"]
            and all(row["passed"] is True for row in report["restoration"]), "Pack restoration failed")
    require([row["scene"] for row in report["cases"]] == ["pack-preview-" + key for key in CASES],
            "Missing, duplicate or reordered pack cases")
    verified = []
    for row in report["cases"]:
        scene_id = row["scene"]
        suffix = scene_id.removeprefix("pack-preview-")
        require(tuple(row[key] for key in ("view", "order", "packIcon", "reference")) == CASES[suffix],
                f"Case identity differs: {scene_id}")
        require(row["status"] == "passed" and row["nativeReloadCompleted"] is True
                and row["livePainterCalledByEvidence"] is False, f"Native provenance failed: {scene_id}")
        require(scenes[scene_id]["status"] == "passed", f"Parent scene failed: {scene_id}")
        shot = row["framebuffer"]
        require(shot["file"] == scene_id + ".png", f"Unexpected PNG name: {scene_id}")
        path = pack / shot["file"]
        require(hashlib.sha256(path.read_bytes()).hexdigest() == shot["sha256"], f"PNG hash differs: {scene_id}")
        with Image.open(path) as source:
            require(source.size == (shot["width"], shot["height"]), f"PNG dimensions differ: {scene_id}")
            frame = source.convert("RGBA")
        probes = row["pixelProbes"]
        require(len(probes) == row["pixelSamples"] >= 12, f"Missing icon probes: {scene_id}")
        matches = 0
        for probe in probes:
            actual = frame.getpixel((probe["x"], probe["y"]))
            require(actual == argb(probe["actualArgb"]), f"Observed PNG pixel differs: {scene_id}")
            matched = all(abs(a - b) <= 10 for a, b in zip(actual, argb(probe["expectedArgb"])))
            require(matched is probe["matched"], f"Match disposition differs: {scene_id}")
            matches += matched
        require(matches == row["matchingPixelSamples"], f"Pixel recount differs: {scene_id}")
        ratio = matches / len(probes)
        require(ratio >= (.75 if row["reference"] == "default" else .9) if row["packIcon"] else ratio < .25,
                f"Icon visibility/removal failed: {scene_id}")
        if not row["packIcon"]:
            on = next(value for value in report["cases"] if value["scene"] == scene_id.removesuffix("off") + "on")
            require(on["matchingPixelSamples"] / on["pixelSamples"] >= .75
                    and row["removedUnscaledIconWidth"] == on["sourcePlacement"]["height"],
                    f"Icon removal lacks matching width change: {scene_id}")
        verified.append({"scene": scene_id, "matches": matches, "samples": len(probes), "ratio": ratio})
    result = {"passed": True, "artifactSha256": args.require_artifact, "caseCount": len(verified),
              "pixelSource": "Saved unmodified Minecraft framebuffer PNGs; independent Pillow pixel reads",
              "scope": "Stable icon samples in native editor/live modes; synthetic native pack fixtures",
              "cases": verified}
    if args.output:
        args.output.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
    print(f"Verified {len(verified)} pack PNGs and {sum(row['samples'] for row in verified)} actual icon samples")


if __name__ == "__main__":
    try:
        main()
    except (ValueError, KeyError, TypeError, OSError, StopIteration) as error:
        raise SystemExit(f"Pack pixel verification failed: {error}")
