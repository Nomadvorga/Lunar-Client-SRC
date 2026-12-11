#!/usr/bin/env python3
"""Recount saved Minecraft HUD framebuffers independently of the Java receipts."""
import argparse
import hashlib
import json
from pathlib import Path

import numpy as np
from PIL import Image

PALETTES = (((52, 233, 139), (50, 89, 211), (231, 70, 174)),
            ((244, 171, 53), (112, 57, 185), (57, 205, 232)))
BACKDROP = (17, 19, 27)


def require(condition, message):
    if not condition:
        raise ValueError(message)


def pixels(path, palette, scene):
    raw = path.read_bytes()
    require(hashlib.sha256(raw).hexdigest() == scene["screenshot"]["sha256"],
            f"Screenshot hash differs: {path.name}")
    with Image.open(path) as image:
        frame = np.asarray(image.convert("RGB"), dtype=np.int16)
    require(frame.shape[1] == scene["screenshot"]["width"]
            and frame.shape[0] == scene["screenshot"]["height"], f"Dimensions differ: {path.name}")
    source = np.any(frame != BACKDROP, axis=2)
    masks = [np.all(np.abs(frame - color) <= 4, axis=2) for color in PALETTES[palette]]

    def bounds(mask):
        y, x = np.nonzero(mask)
        return [int(x.max() - x.min() + 1), int(y.max() - y.min() + 1)] if len(x) else [0, 0]

    return {"colors": [int(mask.sum()) for mask in masks], "sourcePixels": int(source.sum()),
            "sourceBounds": bounds(source), "paletteBounds": bounds(np.logical_or.reduce(masks))}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("directory", type=Path)
    parser.add_argument("--require-artifact", required=True)
    parser.add_argument("--output", type=Path)
    args = parser.parse_args()
    root = args.directory.resolve()
    report = json.loads((root / "result.json").read_text(encoding="utf-8-sig"))
    require(report["artifactSha256"] == args.require_artifact, "Artifact identity differs")
    require(report["finished"] is True and report["assertionsPassed"] is True,
            "Runtime scenes and assertions did not finish successfully")
    require(len(report["scenes"]) == report["plannedScenes"]
            and all(scene["status"] == "passed" for scene in report["scenes"])
            and all(assertion["passed"] is True for assertion in report["assertions"]),
            "Runtime scene coverage or assertions failed")
    scenes = {scene["id"]: scene for scene in report["scenes"]}
    require(len(scenes) == len(report["scenes"]), "Duplicate runtime scene ids")
    hud = json.loads((root / "hud-style-pixels.json").read_text(encoding="utf-8"))
    require(hud["restored"] is True, "HUD restoration did not finish")
    verified = []
    for row in hud["modules"]:
        module = row["module"]
        observed = {}
        for suffix, field, palette in (("colors-a", "firstPalette", 0), ("colors-b", "secondPalette", 1),
                                       ("thickness", "thickBorder", 1), ("scale", "scaled", 1)):
            scene = scenes[f"style-hud-{module}-{suffix}"]
            require(scene["status"] == "passed", f"HUD scene failed: {scene['id']}")
            measured = pixels(root / scene["screenshot"]["file"], palette, scene)
            expected = row[field]
            require(measured["colors"] == [expected[key] for key in ("text", "background", "border")],
                    f"Palette recount differs: {module}:{suffix}")
            require(measured["sourcePixels"] == expected["sourcePixels"]
                    and measured["sourceBounds"] == [expected["sourceWidth"], expected["sourceHeight"]]
                    and measured["paletteBounds"] == [expected["paintedWidth"], expected["paintedHeight"]],
                    f"Pixel area/bounds recount differs: {module}:{suffix}")
            observed[suffix] = measured
        first, second, thick, scaled = [observed[key] for key in ("colors-a", "colors-b", "thickness", "scale")]
        require(first["sourcePixels"] >= 6 and second["sourcePixels"] >= 6, f"Invisible source: {module}")
        if row["colorControls"]:
            scene = scenes[f"style-hud-{module}-colors-b"]
            stale = pixels(root / scene["screenshot"]["file"], 0, scene)
            require(sum(second["colors"]) >= 6 and sum(stale["colors"]) < sum(first["colors"]) / 2,
                    f"Palette replacement failed: {module}")
        if row["thicknessPixelsVerified"]:
            require(thick["colors"][2] > second["colors"][2] * 1.3, f"Border area did not grow: {module}")
        require(scaled["sourcePixels"] > thick["sourcePixels"] * 1.3
                and any(after > before * 1.2 for before, after in zip(thick["sourceBounds"], scaled["sourceBounds"])),
                f"Source scale growth failed: {module}")
        if module == "item-tracker":
            require(not row["colorControls"], "Item Tracker must retain fixed source colors")
        verified.append({"module": module, "frames": observed,
                         "paletteTested": bool(row["colorControls"]),
                         "thicknessTested": row["thicknessPixelsVerified"]})
    expected_modules = {scene["modules"][0] for scene in scenes.values()
                        if scene["id"].startswith("style-hud-") and scene["id"].endswith("-colors-a")}
    require({row["module"] for row in verified} == expected_modules and verified, "HUD module coverage differs")
    result = {"passed": True, "artifactSha256": args.require_artifact, "moduleCount": len(verified),
              "pixelSource": "Saved unmodified Minecraft framebuffer PNGs; independent NumPy recount",
              "scope": "HUD editor painters; active rendered modes only", "modules": verified}
    if args.output:
        args.output.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
    print(f"Verified {len(verified)} HUD modules, {len(verified) * 4} PNGs; exact pixel counts and bounds match")


if __name__ == "__main__":
    try:
        main()
    except (ValueError, KeyError, TypeError, OSError) as error:
        raise SystemExit(f"HUD pixel verification failed: {error}")
