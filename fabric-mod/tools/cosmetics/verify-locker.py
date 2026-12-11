"""Verify saved native model pixels against their actual Minecraft Locker screenshots."""
import argparse
import hashlib
import json
from pathlib import Path

from PIL import Image


def require(condition, message):
    if not condition:
        raise AssertionError(message)


def load_image(root, entry):
    path = (root / entry['file']).resolve()
    require(path.is_relative_to(root.resolve()), 'Image path escapes evidence output')
    require(hashlib.sha256(path.read_bytes()).hexdigest() == entry['sha256'], f'Image hash differs: {path}')
    image = Image.open(path).convert('RGBA')
    require(image.size == (entry['width'], entry['height']), f'Image dimensions differ: {path}')
    return image


def purple(pixel):
    r, g, b = pixel[:3]
    return r > 35 and b > 45 and r > g * 1.15 and b > g * 1.25


def verify(directory, artifact):
    root = Path(directory).resolve()
    report = json.loads((root / 'result.json').read_text(encoding='utf-8-sig'))
    require(report.get('finished') is True and report.get('passed') is True, 'Incomplete/failed Locker run')
    require(report['artifactSha256'] == artifact, 'Loaded artifact differs')
    process = json.loads((root.parent / 'process.json').read_text(encoding='utf-8-sig'))
    require(process['artifactSha256'] == artifact and process['exitCode'] == 0 and process['timedOut'] is False,
            'Client did not exit cleanly with the same artifact')
    require(report['restoration'] and all(row['passed'] for row in report['restoration']), 'Restoration absent or failed')
    results = []
    for cosmetic in [9433, 7249, 5650, 5596, 5594]:
        scene = f'cosmetic-{cosmetic}-original-locker-equipped'
        screenshot = next(row for row in report['screenshots'] if row['scene'] == scene)
        screen = load_image(root, screenshot)
        dom = screenshot['dom']
        require(dom['passed'] is True, f'Original image widget absent: {cosmetic}')
        native = next(row for row in dom['nativePixels']['nativeFrames'] if row['id'] == f'COSMETIC_MANNEQUIN_{cosmetic}')
        source = load_image(root, native)
        pixels = source.load()
        visible = sum(pixels[x, y][3] > 16 for y in range(source.height) for x in range(source.width))
        source_purple = sum(pixels[x, y][3] > 16 and purple(pixels[x, y])
                            for y in range(source.height) for x in range(source.width))
        require(visible == native['visiblePixels'] and source_purple == native['purplePixels'], 'Saved source pixel counters differ')
        require(visible >= 16 and source_purple >= 4, f'No purple cosmetic pixels in native source: {cosmetic}')
        box = dom['image']
        viewport = dom['viewport']
        sx, sy = screen.width / viewport['width'], screen.height / viewport['height']
        require(abs(sx - sy) < .01, 'Unexpected nonuniform browser/framebuffer scaling')
        # CSS object-fit: contain uses the model's complete rectangle; only fully opaque samples are compared.
        scale = min(box['width'] / source.width, box['height'] / source.height)
        x0 = box['x'] + (box['width'] - source.width * scale) / 2
        y0 = box['y'] + (box['height'] - source.height * scale) / 2
        samples = hits = purple_samples = purple_hits = 0
        for y in range(1, source.height - 1):
            for x in range(1, source.width - 1):
                p = source.getpixel((x, y))
                if p[3] < 250:
                    continue
                px = int((x0 + (x + .5) * scale) * sx)
                py = int((y0 + (y + .5) * scale) * sy)
                if not (0 <= px < screen.width and 0 <= py < screen.height):
                    continue
                samples += 1
                # One rendered frame may elapse before ScreenshotRecorder. Keep color/coverage tolerance explicit.
                match = any(sum(abs(a - b) for a, b in zip(p[:3], screen.getpixel((xx, yy))[:3])) <= 60
                            for yy in range(max(0, py - 1), min(screen.height, py + 2))
                            for xx in range(max(0, px - 1), min(screen.width, px + 2)))
                hits += match
                if purple(p):
                    purple_samples += 1
                    purple_hits += match
        require(samples >= 16 and hits / samples >= .65,
                f'Native source does not match original Locker widget: {cosmetic}: {hits}/{samples}')
        require(purple_samples >= 4 and purple_hits / purple_samples >= .5,
                f'Purple source texels absent from actual Minecraft screenshot: {cosmetic}: {purple_hits}/{purple_samples}')
        item = {'id': cosmetic, 'visiblePixels': visible, 'sourcePurplePixels': source_purple,
                'opaqueSamples': samples, 'matchingSamples': hits, 'purpleSamples': purple_samples,
                'matchingPurpleSamples': purple_hits, 'screenshot': screenshot['file'], 'nativeSource': native['file']}
        if cosmetic in [9433, 5596]:
            later = next(row for row in report['scenes'] if row['id'] == f'cosmetic-{cosmetic}-actual-card-pixels')
            require(later['passed'] is True and later['elapsedMillis'] >= 5000, 'Missing later settled animation observation')
            later_native = next(row for row in later['result']['nativeFrames'] if row['id'] == native['id'])
            later_source = load_image(root, later_native)
            require(later_source.size == source.size, 'Animation source resized between observations')
            changed = sum(sum(abs(a - b) for a, b in zip(source.getpixel((x, y)), later_source.getpixel((x, y)))) >= 32
                          for y in range(source.height) for x in range(source.width))
            require(changed >= 4, f'Animated source did not change between settled observations: {cosmetic}')
            item['animation'] = {'changedPixels': changed, 'laterSource': later_native['file']}
        results.append(item)
    return {'passed': True, 'artifactSha256': artifact, 'items': results,
            'scope': 'Saved native source PNGs correspond to the original Locker widgets in actual Minecraft framebuffer; original-client visual equivalence requires separate review'}


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('directory')
    parser.add_argument('--require-artifact', required=True)
    parser.add_argument('--output', type=Path)
    args = parser.parse_args()
    result = verify(args.directory, args.require_artifact)
    text = json.dumps(result, ensure_ascii=False, indent=2) + '\n'
    if args.output:
        args.output.write_text(text, encoding='utf-8')
    print(text)
