"""Generated acceptance-verifier fixtures only; no production image or rendering claim."""
import hashlib
import importlib.util
import json
from pathlib import Path
import tempfile
import unittest

from PIL import Image


def module(name):
    spec = importlib.util.spec_from_file_location(name, Path(__file__).with_name(name + '.py'))
    result = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(result)
    return result


LOCKER = module('verify-locker')
WORLD = module('verify-world')
ARTIFACT = '7' * 64
ITEMS = [9433, 7249, 5650, 5596, 5594]


def write_json(path, value):
    path.write_text(json.dumps(value), encoding='utf-8')


def png(root, name, image):
    image.save(root / name)
    return {'file': name, 'width': image.width, 'height': image.height,
            'sha256': hashlib.sha256((root / name).read_bytes()).hexdigest()}


class Verifiers(unittest.TestCase):
    def setUp(self):
        self.directory = tempfile.TemporaryDirectory(prefix='cosmetic-verifier-',
            dir='C:/Users/PC/AppData/Local/Temp/opencode')
        self.root = Path(self.directory.name) / 'evidence'
        self.root.mkdir()
        write_json(self.root.parent / 'process.json', {'artifactSha256': ARTIFACT, 'exitCode': 0, 'timedOut': False})

    def tearDown(self):
        self.directory.cleanup()

    def locker_fixture(self, flip=False):
        source = Image.new('RGBA', (40, 40))
        for y in range(6, 23):
            for x in range(8, 32):
                source.putpixel((x, y), ((100 + x * 3) % 255, 20 + y, 150 + y * 3, 255))
        display = source.transpose(Image.Transpose.FLIP_TOP_BOTTOM) if flip else source
        screen = Image.new('RGBA', (120, 100), (18, 22, 30, 255))
        screen.alpha_composite(display, (45, 20))
        screenshots, scenes = [], []
        for cosmetic in ITEMS:
            native = png(self.root, f'{cosmetic}-native.png', source)
            pixels = [source.getpixel((x, y)) for y in range(source.height) for x in range(source.width)]
            native.update({'id': f'COSMETIC_MANNEQUIN_{cosmetic}',
                           'visiblePixels': sum(p[3] > 16 for p in pixels),
                           'purplePixels': sum(p[3] > 16 and LOCKER.purple(p) for p in pixels)})
            screenshot = png(self.root, f'{cosmetic}-screen.png', screen)
            screenshot.update({'scene': f'cosmetic-{cosmetic}-original-locker-equipped', 'dom': {
                'passed': True, 'viewport': {'width': 120, 'height': 100},
                'image': {'x': 45, 'y': 20, 'width': 40, 'height': 40},
                'nativePixels': {'nativeFrames': [native]}}})
            screenshots.append(screenshot)
            if cosmetic in [9433, 5596]:
                later = source.copy()
                for y in range(10, 14):
                    for x in range(12, 16):
                        later.putpixel((x, y), (235, 20, 240, 255))
                later_native = png(self.root, f'{cosmetic}-later-native.png', later)
                later_native['id'] = native['id']
                scenes.append({'id': f'cosmetic-{cosmetic}-actual-card-pixels', 'passed': True,
                               'elapsedMillis': 5000, 'result': {'nativeFrames': [later_native]}})
        write_json(self.root / 'result.json', {'finished': True, 'passed': True, 'artifactSha256': ARTIFACT,
                                              'restoration': [{'passed': True}], 'screenshots': screenshots, 'scenes': scenes})

    def test_locker_requires_actual_display_correspondence(self):
        self.locker_fixture()
        self.assertTrue(LOCKER.verify(self.root, ARTIFACT)['passed'])
        with self.assertRaises(AssertionError):
            LOCKER.verify(self.root, '8' * 64)

    def test_locker_rejects_inverted_native_output(self):
        self.locker_fixture(flip=True)
        with self.assertRaisesRegex(AssertionError, 'does not match|texels absent'):
            LOCKER.verify(self.root, ARTIFACT)

    def test_locker_rejects_frozen_animated_source(self):
        self.locker_fixture()
        report = json.loads((self.root / 'result.json').read_text())
        scene = next(row for row in report['scenes'] if row['id'] == 'cosmetic-9433-actual-card-pixels')
        frame = scene['result']['nativeFrames'][0]
        frame.update(png(self.root, frame['file'], Image.open(self.root / '9433-native.png')))
        write_json(self.root / 'result.json', report)
        with self.assertRaisesRegex(AssertionError, 'did not change'):
            LOCKER.verify(self.root, ARTIFACT)

    def world_fixture(self, stuck=False):
        native_root = self.root / 'cosmetic-world'
        native_root.mkdir()
        observations = []
        baseline = Image.new('RGB', (160, 100), (24, 50, 28))
        equipped = baseline.copy()
        for y in range(25, 75):
            for x in range(64, 96):
                equipped.putpixel((x, y), (170, 22, 215))
        for cosmetic in ITEMS:
            for state in ['baseline', 'equipped', 'unequipped'] + (['cloth', 'elytra-baseline', 'elytra-disabled',
                    'elytra-enabled', 'elytra-unequipped'] if cosmetic == 9433 else []):
                worn = state in ['equipped', 'cloth', 'elytra-enabled'] or stuck and state == 'unequipped'
                image = equipped if worn else baseline
                count = 1600 if worn else 0
                row = png(native_root, f'{cosmetic}-{state}.png', image)
                row.update({'id': cosmetic, 'state': state, 'equipped': state in ['equipped', 'cloth', 'elytra-disabled', 'elytra-enabled'],
                             'passed': True, 'perspective': 'THIRD_PERSON_BACK' if cosmetic == 9433 else 'THIRD_PERSON_FRONT',
                            'chestItem': 'minecraft:elytra' if state.startswith('elytra-') else 'minecraft:air',
                            'showCloakOnElytra': state != 'elytra-disabled',
                            'x0': 40, 'x1': 120, 'y0': 10, 'y1': 90,
                            'purplePixels': count, 'changedPixels': count, 'addedPurplePixels': count})
                observations.append(row)
        write_json(native_root / 'result.json', {'artifactSha256': ARTIFACT, 'restored': True, 'observations': observations})
        write_json(self.root / 'result.json', {'artifactSha256': ARTIFACT, 'finished': True, 'assertionsPassed': True,
                   'scenes': [{'id': 'cosmetics-world-restore', 'status': 'passed'}]})

    def test_world_requires_equip_and_unequip_pixels(self):
        self.world_fixture()
        self.assertTrue(WORLD.verify(self.root, ARTIFACT)['passed'])

    def test_world_rejects_cosmetic_remaining_after_unequip(self):
        self.world_fixture(stuck=True)
        with self.assertRaisesRegex(AssertionError, 'remained after unequip'):
            WORLD.verify(self.root, ARTIFACT)

    def test_world_rejects_elytra_texture_ignoring_disabled_option(self):
        self.world_fixture()
        native_root = self.root / 'cosmetic-world'
        report = json.loads((native_root / 'result.json').read_text())
        row = next(row for row in report['observations'] if row['state'] == 'elytra-disabled')
        row.update(png(native_root, row['file'], Image.open(native_root / '9433-elytra-enabled.png')))
        row.update({'purplePixels': 1600, 'changedPixels': 1600, 'addedPurplePixels': 1600})
        write_json(native_root / 'result.json', report)
        with self.assertRaisesRegex(AssertionError, 'disabling cloak on elytra'):
            WORLD.verify(self.root, ARTIFACT)


if __name__ == '__main__':
    unittest.main()
