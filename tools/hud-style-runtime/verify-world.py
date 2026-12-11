#!/usr/bin/env python3
"""Independently recount world-style colors, width and thickness in saved framebuffers."""
import argparse
import hashlib
import json
from pathlib import Path

import numpy as np
from PIL import Image

STYLES = ("block-outline", "hitbox", "chunk-grid", "chunk-inner", "chunk-outer", "crosshair")
COLOR_A, COLOR_B = (255, 0, 255), (0, 255, 128)


def require(condition, message):
    if not condition:
        raise ValueError(message)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("directory", type=Path)
    parser.add_argument("--require-artifact", required=True)
    parser.add_argument("--gui-scale", type=float, default=2)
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
    require(len(scenes) == len(report["scenes"]), "Duplicate scene ids")
    assertions = {assertion["id"] for assertion in report["assertions"] if assertion["passed"] is True}
    require(np.isfinite(args.gui_scale) and args.gui_scale > 0, "Positive finite GUI scale required")
    verified = []
    for style in STYLES:
        prefix = f"style-world-{style}-"
        frames = {}
        for suffix in ("disabled", "color-a-thin", "color-b-thin", "color-b-wide") + (
                ("color-b-thick",) if style == "crosshair" else ()):
            shot = scenes[prefix + suffix]["screenshot"]
            path = root / shot["file"]
            require(hashlib.sha256(path.read_bytes()).hexdigest() == shot["sha256"],
                    f"PNG hash differs: {path.name}")
            with Image.open(path) as image:
                require(image.size == (shot["width"], shot["height"]), f"PNG dimensions differ: {path.name}")
                frames[suffix] = np.asarray(image.convert("RGB"), dtype=np.int16)
        base = frames["disabled"]
        height, width = base.shape[:2]
        require(all(frame.shape == base.shape for frame in frames.values()), f"Framebuffer resized: {style}")
        y, x = np.indices((height, width))
        if style == "crosshair":
            radius = int(np.ceil(24 * args.gui_scale))
            area = ((x >= width // 2 - radius) & (x < width // 2 + radius)
                    & (y >= height // 2 - radius) & (y < height // 2 + radius))
        else:
            hole = int(12 * args.gui_scale)
            area = ((x >= width // 10) & (x < width * 9 // 10)
                    & (y >= height // 12) & (y < height * 3 // 4)
                    & ((np.abs(x - width // 2) > hole) | (np.abs(y - height // 2) > hole)))

        def count(suffix, color):
            frame = frames[suffix]
            target = np.asarray(color, dtype=np.int16)
            return int(np.count_nonzero(area & (np.max(np.abs(frame - target), axis=2) <= 56)
                       & (np.sum(np.abs(frame - base), axis=2) >= 36)
                       & (np.sum(np.abs(frame - target), axis=2) + 24 < np.sum(np.abs(base - target), axis=2))))

        first = count("color-a-thin", COLOR_A)
        second = count("color-b-thin", COLOR_B)
        stale = count("color-b-thin", COLOR_A)
        wide = count("color-b-wide", COLOR_B)
        minimum = 16 if style == "crosshair" else 60
        require(first >= minimum and second >= minimum and stale <= max(3, first // 12)
                and first * .65 <= second <= first * 1.55, f"Color replacement failed: {style}")
        require(wide >= second * (1.35 if style == "crosshair" else 1.5), f"Width did not grow: {style}")
        if style != "crosshair":
            require(wide <= second * 4.5, f"Unexpected width area: {style}")
        for suffix in ("restore-owner-block-outline", "restore-owner-hitbox", "restore-owner-chunk-borders",
                       "restore-owner-crosshair", "restore-enablement", "restore-fixture", "restore-native-flags", "restore-camera"):
            require(prefix + suffix in assertions, f"Missing runtime restoration assertion: {prefix + suffix}")
        require(scenes[prefix + "restore"]["status"] == "passed", f"Restore scene failed: {style}")
        row = {"style": style, "firstColorPixels": first, "secondColorPixels": second,
               "staleFirstColorPixels": stale, "widePixels": wide}
        if style == "crosshair":
            thick = count("color-b-thick", COLOR_B)
            require(wide * 1.5 <= thick <= wide * 4.5, "Crosshair thickness did not grow")
            row["thickPixels"] = thick
        verified.append(row)
    result = {"passed": True, "artifactSha256": args.require_artifact,
              "pixelSource": "Saved unmodified PNGs; independent NumPy color/baseline masks",
              "scope": "Color, width and thickness pixel counts; runtime camera/stability/restoration gates remain separate",
              "guiScale": args.gui_scale, "styles": verified}
    if args.output:
        args.output.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
    print(f"Verified {len(verified)} world styles; color replacement, width and crosshair thickness pixels passed")


if __name__ == "__main__":
    try:
        main()
    except (ValueError, KeyError, TypeError, OSError) as error:
        raise SystemExit(f"World pixel verification failed: {error}")
