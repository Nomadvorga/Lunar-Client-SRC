"""Recount cosmetic changes in saved ordinary third-person Minecraft framebuffers."""
import argparse
import hashlib
import json
from pathlib import Path

from PIL import Image


def require(condition, message):
    if not condition:
        raise AssertionError(message)


def purple(pixel):
    r, g, b = pixel[:3]
    return r > 35 and b > 45 and r > g * 1.15 and b > g * 1.25


def verify(directory, artifact):
    root = Path(directory).resolve()
    main = json.loads((root / 'result.json').read_text(encoding='utf-8-sig'))
    process = json.loads((root.parent / 'process.json').read_text(encoding='utf-8-sig'))
    require(main.get('finished') is True and main.get('assertionsPassed') is True, 'World run incomplete or failed')
    require(main['artifactSha256'] == artifact == process['artifactSha256'], 'Runtime/process artifact differs')
    require(process['exitCode'] == 0 and process['timedOut'] is False, 'Client did not exit cleanly')
    native_root = root / 'cosmetic-world'
    native = json.loads((native_root / 'result.json').read_text(encoding='utf-8-sig'))
    require(native['artifactSha256'] == artifact and native.get('restored') is True, 'Native suite artifact/restoration differs')
    require(any(row['id'] == 'cosmetics-world-restore' and row['status'] == 'passed' for row in main['scenes']),
            'Missing completed native restoration scene')
    expected = {(cosmetic, state) for cosmetic in [9433, 7249, 5650, 5596, 5594]
                 for state in ['baseline', 'equipped', 'unequipped']} | {(9433, state) for state in [
                     'cloth', 'elytra-baseline', 'elytra-disabled', 'elytra-enabled', 'elytra-unequipped']}
    require({(row['id'], row['state']) for row in native['observations']} == expected
            and len(native['observations']) == len(expected), 'World observations differ from required five-item coverage')
    baselines, results, additions = {}, [], {}
    for row in native['observations']:
        require(row['passed'] is True and row['equipped'] == (row['state'] in ['equipped', 'cloth', 'elytra-disabled', 'elytra-enabled']),
                'World observation disagrees with persisted equipment')
        elytra = row['state'].startswith('elytra-')
        require(row['chestItem'] == ('minecraft:elytra' if elytra else 'minecraft:air'), 'Unexpected actual chest equipment')
        if elytra:
            require(row['showCloakOnElytra'] == (row['state'] != 'elytra-disabled'), 'Elytra option differs from required scene')
        path = (native_root / row['file']).resolve()
        require(path.is_relative_to(native_root.resolve()), 'Frame path escapes evidence directory')
        require(hashlib.sha256(path.read_bytes()).hexdigest() == row['sha256'], 'World PNG hash differs')
        image = Image.open(path).convert('RGB')
        require(image.size == (row['width'], row['height']), 'World PNG size differs')
        require(row['perspective'] == ('THIRD_PERSON_BACK' if row['id'] == 9433 else 'THIRD_PERSON_FRONT'), 'Unexpected camera')
        x0, x1, y0, y1 = [row[key] for key in ['x0', 'x1', 'y0', 'y1']]
        require((x0, x1, y0, y1) == (image.width // 4, image.width * 3 // 4,
                                    image.height // 10, image.height * 9 // 10), 'Unexpected pixel rectangle')
        baseline_key = (row['id'], elytra)
        baseline = baselines.get(baseline_key)
        total_purple = changes = added = 0
        for y in range(y0, y1):
            for x in range(x0, x1):
                pixel = image.getpixel((x, y))
                is_purple = purple(pixel)
                total_purple += is_purple
                if baseline is not None:
                    before = baseline.getpixel((x, y))
                    if sum(abs(a - b) for a, b in zip(pixel, before)) >= 35:
                        changes += 1
                        added += is_purple and not purple(before)
        require((total_purple, changes, added) == (row['purplePixels'], row['changedPixels'], row['addedPurplePixels']),
                'Independent pixel recount differs')
        if row['state'].endswith('baseline'):
            baselines[baseline_key] = image
        elif row['state'] in ['equipped', 'cloth', 'elytra-enabled']:
            require(changes >= 16 and added >= 4, f"Cosmetic did not appear in ordinary player framebuffer: {row['id']}")
            additions[baseline_key] = added
        else:
            require(added < max(4, additions.get(baseline_key, 0) * .1),
                    f"Purple cosmetic remained after unequip or disabling cloak on elytra: {row['id']}")
        results.append({'id': row['id'], 'state': row['state'], 'purplePixels': total_purple,
                        'changedPixels': changes, 'addedPurplePixels': added, 'file': row['file']})
    return {'passed': True, 'artifactSha256': artifact, 'observations': results,
            'scope': 'Saved ordinary native player framebuffers show equip/unequip differences; original-client visual equivalence remains a separate assessment'}


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('directory')
    parser.add_argument('--require-artifact', required=True)
    parser.add_argument('--output', type=Path)
    args = parser.parse_args()
    text = json.dumps(verify(args.directory, args.require_artifact), indent=2) + '\n'
    if args.output:
        args.output.write_text(text, encoding='utf-8')
    print(text)
