"""Recount saved framebuffer pixels after a completed exact-artifact evidence run."""
import argparse
import hashlib
import json
import math
from io import BytesIO
from pathlib import Path
from zipfile import ZipFile

from PIL import Image


def require(condition, message):
    if not condition:
        raise ValueError(message)


def load(path):
    return json.loads(path.read_text(encoding="utf-8-sig"))


def rgba(argb):
    return tuple((argb >> shift) & 255 for shift in (16, 8, 0, 24))


def near(actual, expected):
    return all(abs(a - b) <= 3 for a, b in zip(actual, rgba(expected)))


def wheel_icon_pixels(image, jar):
    """Frozen small-wheel geometry: 340px, hole ratio .4, 32px icons, 1° offset."""
    checks = []
    for index, flag in enumerate(("normal", "danger", "info", "interest")):
        resource = "assets/lunar/markers/" + flag + ".png"
        with Image.open(BytesIO(jar.read(resource))) as source:
            source = source.convert("RGBA")
            angle = math.pi / 180 - math.pi / 2 + index * math.pi / 2
            x = image.width / 2 + 119 * math.cos(angle) - 16
            y = image.height / 2 + 119 * math.sin(angle) - 16
            checked = matched = 0
            for py in range(math.ceil(y), math.ceil(y + 32)):
                for px in range(math.ceil(x), math.ceil(x + 32)):
                    sx = (px + .5 - x) / 32 * source.width - .5
                    sy = (py + .5 - y) / 32 * source.height - .5
                    bx, by = math.floor(sx), math.floor(sy)
                    fx, fy = sx - bx, sy - by
                    neighbors = [
                        (source.getpixel((min(source.width - 1, max(0, bx + dx)),
                                          min(source.height - 1, max(0, by + dy)))),
                         (fx if dx else 1 - fx) * (fy if dy else 1 - fy))
                        for dx in range(2) for dy in range(2)
                    ]
                    alpha = sum(color[3] * weight for color, weight in neighbors)
                    premultiplied = [sum(color[channel] * color[3] / 255 * weight
                                         for color, weight in neighbors) for channel in range(3)]
                    # Ignore transparent/black edges. For colored pixels, the unknown
                    # scene background can contribute at most 255-alpha per channel.
                    if alpha < 230 or max(premultiplied) < 40:
                        continue
                    checked += 1
                    actual = image.getpixel((px, py))
                    matched += all(value - 8 <= channel <= value + 255 - alpha + 8
                                   for value, channel in zip(premultiplied, actual[:3]))
            minimum, fraction = {"normal": (400, .9), "danger": (300, .9),
                                 "info": (10, .85), "interest": (20, .7)}[flag]
            require(checked >= minimum and matched >= checked * fraction,
                    f"Wheel {flag} icon pixels/32px geometry differ: {matched}/{checked}")
            checks.append({"flag": flag, "resource": resource, "x": x, "y": y,
                           "width": 32, "height": 32, "checked": checked, "matched": matched})
    return checks


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("run", type=Path)
    parser.add_argument("--require-artifact", required=True)
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    evidence = args.run / "evidence"
    result = load(evidence / "result.json")
    process = load(args.run / "process.json")
    launch = load(args.run / "launch.json")
    require(result["artifactSha256"] == process["artifactSha256"] == launch["artifactSha256"] == args.require_artifact,
            "Runtime/process artifact identity differs")
    require(hashlib.sha256((args.run / "game/mods/renderhud.jar").read_bytes()).hexdigest() == args.require_artifact,
            "Copied runtime artifact differs")
    require(result["finished"] and result["assertionsPassed"], "Runtime assertions did not finish/pass")
    require(not process["timedOut"] and process["exitCode"] == 0, "Runtime process did not exit cleanly")
    require(all(row["passed"] for row in result["assertions"]), "A runtime assertion failed")
    scenes = {row["id"]: row for row in result["scenes"]}
    require(len(scenes) == result["plannedScenes"], "Scene count differs")
    required = {"001-world-fixture", "002-runtime-module-owners"}
    for prefix, suffixes in {
        "pack-content-": ("open-from-native", "next-page", "previous-page", "items", "armor",
                          "rapid-switch-resize", "reenter-same-screen", "return", "restore"),
        "compass-": ("strip-waypoints", "strip-yaw", "waypoint-gates", "waypoint-owner-hidden",
                     "round-waypoints", "round-category-hidden", "native-teammate", "invisible-teammate", "local-marker", "restore"),
        "chat-image-": ("first-url", "control-cycle", "wrapped-line-cache", "disabled", "restore"),
        "wheel-": ("open-click", "click-force", "reopen-release", "release-selection", "reopen-escape",
                   "escape-cancel", "reopen-after-cancel", "release-after-cancel", "open-without-hover",
                   "release-without-hover", "native-fallback", "native-fallback-place", "restore"),
    }.items():
        required.update(prefix + suffix for suffix in suffixes)
    require(required <= scenes.keys(), "Required scenes absent: " + ", ".join(sorted(required - scenes.keys())))
    for row in scenes.values():
        require(row["status"] == "passed", "Scene failed: " + row["id"])
        screenshot = row["screenshot"]
        path = evidence / screenshot["file"]
        require(hashlib.sha256(path.read_bytes()).hexdigest() == screenshot["sha256"],
                "Scene framebuffer hash differs: " + row["id"])
        with Image.open(path) as image:
            image.load()
            require(image.size == (screenshot["width"], screenshot["height"]), "Framebuffer size differs")
    checks = []
    for folder in ("chat-images", "pack-content", "compass"):
        report = load(evidence / folder / "pixels.json")
        require(report["restored"], folder + " did not restore")
        require(report["samples"], folder + " has no samples")
        if folder == "chat-images":
            require(report["requests"] == report["disconnected"] == 2, "Image transport/cache accounting differs")
            require(len(report["samples"]) == 12, "Chat quadrant samples incomplete")
        elif folder == "pack-content":
            require(len(report["samples"]) == 28, "Pack page/category/lifetime samples incomplete")
        else:
            require(len(report["samples"]) == 16, "Compass projection/gate/avatar samples incomplete")
        for sample in report["samples"]:
            if folder == "chat-images":
                filename = f"preview-{sample['image']}-row-{sample['row']}.png"
            elif folder == "pack-content":
                filename = sample["page"].lower() + ".png"
            else:
                filename = sample["name"] + ".png"
            with Image.open(evidence / folder / filename) as image:
                image = image.convert("RGBA")
                actual = image.getpixel((sample["x"], sample["y"]))
                require(actual == rgba(sample["actual"]), "Saved pixel differs from receipt: " + filename)
                present = sample.get("present", True)
                require(near(actual, sample["expected"]) == present, "Framebuffer color/gate differs: " + filename)
                check = {"folder": folder, "file": filename, "x": sample["x"], "y": sample["y"], "present": present}
                # Each waypoint is a radius-three disk at GUI scale two. Check its
                # area and diameter independently of the in-process center sample.
                if folder == "compass" and present and (sample["expected"] & 0xffffff) in (0x28d89a, 0xe84ba6, 0x6756e4):
                    cx, cy = sample["x"], sample["y"]
                    pixels = [(x, y) for y in range(cy - 9, cy + 10) for x in range(cx - 9, cx + 10)
                              if near(image.getpixel((x, y)), sample["expected"])]
                    require(90 <= len(pixels) <= 125, "Waypoint disk area differs: " + filename)
                    width = max(x for x, _ in pixels) - min(x for x, _ in pixels) + 1
                    height = max(y for _, y in pixels) - min(y for _, y in pixels) + 1
                    require(11 <= width <= 13 and 11 <= height <= 13, "Waypoint disk diameter differs: " + filename)
                    check.update(coloredPixels=len(pixels), width=width, height=height)
                checks.append(check)
    icons = load(evidence / "compass/pixels.json")["icons"]
    require(len(icons) == 1 and icons[0]["name"] == "danger-icon"
            and icons[0]["resource"] == "lunar:markers/danger.png", "Local marker icon receipt absent")
    icon_checks = []
    with ZipFile(args.run / "game/mods/renderhud.jar") as jar:
        for receipt in icons:
            with Image.open(BytesIO(jar.read("assets/lunar/markers/danger.png"))) as original, \
                    Image.open(evidence / "compass" / (receipt["name"] + ".png")) as saved:
                original, saved = original.convert("RGBA"), saved.convert("RGBA")
                scene_file = evidence / scenes["compass-local-marker"]["screenshot"]["file"]
                with Image.open(scene_file) as scene_frame:
                    require(saved.size == scene_frame.size and saved.tobytes() == scene_frame.convert("RGBA").tobytes(),
                            "Icon sample differs from the recorded scene framebuffer")
                x, y, width, height = (receipt[key] for key in ("x", "y", "width", "height"))
                require(width == height == 10, "Local marker icon dimensions differ at GUI scale two")
                checked = matched = 0
                for py in range(math.ceil(y), math.ceil(y + height)):
                    for px in range(math.ceil(x), math.ceil(x + width)):
                        ix = min(original.width - 1, max(0, int((px + .5 - x) / width * original.width)))
                        iy = min(original.height - 1, max(0, int((py + .5 - y) / height * original.height)))
                        expected = original.getpixel((ix, iy))
                        if expected[3] < 250:
                            continue
                        checked += 1
                        matched += all(abs(a - b) <= 3 for a, b in zip(saved.getpixel((px, py)), expected))
                require(checked >= 3 and matched >= checked * .8, "Saved local marker texture differs")
                require(checked == receipt["checked"] and matched == receipt["matched"], "Icon texel receipt differs")
                icon_checks.append({"name": receipt["name"], "checked": checked, "matched": matched,
                                    "width": width, "height": height, "x": x, "y": y})
    require(load(evidence / "marker-wheel" / "restored.json")["restored"], "Wheel did not restore")
    wheel_scenes = [name for name in scenes if name.startswith("wheel-")]
    require(len(wheel_scenes) == 13, "Wheel lifecycle scenarios incomplete")
    with ZipFile(args.run / "game/mods/renderhud.jar") as jar, \
            Image.open(evidence / scenes["wheel-open-click"]["screenshot"]["file"]) as wheel:
        wheel_icons = wheel_icon_pixels(wheel.convert("RGBA"), jar)
    output = {"passed": True, "artifactSha256": args.require_artifact, "scenes": len(scenes),
              "pixelSamples": len(checks), "wheelScenes": len(wheel_scenes), "checks": checks, "icons": icon_checks,
              "wheelIcons": wheel_icons,
              "limit": "Port framebuffer evidence; original-client pixel equivalence is not established"}
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(output, indent=2) + "\n", encoding="utf-8")
    print(f"PASS saved framebuffers: {len(checks)} pixels, waypoint disk area/diameter, {len(wheel_scenes)} wheel scenes; exact artifact {args.require_artifact}")


if __name__ == "__main__":
    main()
