// Independent artifact/report/state/PNG/restoration verification; no client launch or build.
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const { isDeepStrictEqual } = require('node:util');

const SCENES = ['right-shift-dispatch', 'hud-move', 'mods-button', 'mods-module-navigation', 'mods-return-to-editor', 'settings-root',
  'global-general', 'global-performance', 'global-keybind', 'global-tab-state', 'waypoint-catalog',
  'waypoint-settings-controls', 'waypoint-create-draft', 'nested-editor-controls', 'waypoint-save',
  'waypoint-visible-toggle', 'waypoint-invalid-number', 'waypoint-invalid-name', 'waypoint-edit-save',
  'waypoint-ui-remount', 'waypoint-duplicate-rejected', 'waypoint-delete-cancel', 'waypoint-delete-confirm', 'waypoint-delete-remount'];
const NO_SHOT = new Set(['global-tab-state', 'waypoint-delete-cancel']);
const REQUIRED = ['artifact-sha256', 'isolated-world', 'right-shift-opens-hud-editor', 'hud-logo-resource',
  'hud-rendered-moved', 'hud-live-binding', 'hud-painter-placement', 'bridge-disk:fps', 'mods-button-native-browser',
  'mods-card-settings', 'mods-settings-back', 'mods-return-parent', 'global-live-toggle', 'global-options-disk', 'global-scale-owner-disk', 'global-key-owner', 'global-key-disk',
  'global-disk:menuFpsLimit', 'global-disk:shouldLimitUnfocusedFps', 'global-tab-restores-child', 'waypoint-factory', 'bridge-disk:waypoints',
  'waypoint-draft-staged', 'waypoint-draft-identity', 'choice-next:chromaType', 'choice-previous:chromaType',
  'slider:chromaSpeed', 'color-hex', 'color-sv', 'color-hue', 'color-alpha', 'nested-controls-saved',
  'waypoint-created-once', 'waypoint-toggle-owner', 'waypoint-invalid-coordinate', 'waypoint-invalid-name-notice',
  'invalid-preserves-live-owner', 'invalid-preserves-disk-bytes', 'waypoint-edit-object-identity',
  'waypoint-edited-owner', 'waypoint-new-catalog', 'waypoint-new-editor', 'waypoint-duplicate-notice',
  'waypoint-delete-cancel-owner', 'waypoint-delete-child', 'waypoint-deleted-owner', 'waypoint-deleted-remount',
  'restore-fps-owner', 'restore-waypoint-owner', 'restore-key-bindings'];
const ensure = (ok, message) => { if (!ok) throw new Error(message); };
const hash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const readJson = file => JSON.parse(fs.readFileSync(file, 'utf8').replace(/^\uFEFF/, ''));
function inside(root, relative) {
  ensure(typeof relative === 'string' && relative.length && !path.isAbsolute(relative), 'Expected relative file path');
  ensure(!relative.split(/[\\/]/).some(part => !part || part === '.' || part === '..'), 'Noncanonical relative file path');
  const resolved = path.resolve(root, relative);
  ensure(resolved.startsWith(root + path.sep), 'File escaped evidence root: ' + relative);
  let current = root;
  for (const part of path.relative(root, resolved).split(path.sep)) {
    current = path.join(current, part);
    if (fs.existsSync(current)) ensure(!fs.lstatSync(current).isSymbolicLink(), 'Symbolic link in evidence path');
  }
  return resolved;
}

function crc32(bytes) {
  let crc = 0xffffffff;
  for (const byte of bytes) {
    crc ^= byte;
    for (let i = 0; i < 8; i++) crc = (crc >>> 1) ^ ((crc & 1) ? 0xedb88320 : 0);
  }
  return (crc ^ 0xffffffff) >>> 0;
}
function decodePng(bytes) {
  ensure(bytes.subarray(0, 8).equals(Buffer.from([137, 80, 78, 71, 13, 10, 26, 10])), 'Invalid PNG signature');
  let offset = 8, width, height, channels, ended = false, header = false;
  const compressed = [];
  while (offset < bytes.length) {
    ensure(offset + 12 <= bytes.length, 'Truncated PNG chunk');
    const length = bytes.readUInt32BE(offset), end = offset + 12 + length;
    ensure(end <= bytes.length, 'PNG chunk exceeds file');
    const type = bytes.toString('ascii', offset + 4, offset + 8), data = bytes.subarray(offset + 8, offset + 8 + length);
    ensure(crc32(bytes.subarray(offset + 4, offset + 8 + length)) === bytes.readUInt32BE(offset + 8 + length), 'PNG chunk CRC mismatch');
    if (!header) {
      ensure(type === 'IHDR' && length === 13, 'PNG must begin with IHDR'); header = true;
      width = data.readUInt32BE(0); height = data.readUInt32BE(4); channels = data[9] === 6 ? 4 : data[9] === 2 ? 3 : 0;
      ensure(width >= 640 && height >= 360 && width <= 8192 && height <= 8192, 'Unexpected framebuffer size');
      ensure(data[8] === 8 && channels && data[10] === 0 && data[11] === 0 && data[12] === 0, 'Expected noninterlaced 8 bit RGB/RGBA framebuffer PNG');
    } else if (type === 'IHDR') throw new Error('Repeated PNG header');
    if (type === 'IDAT') compressed.push(data);
    if (type === 'IEND') { ensure(length === 0 && end === bytes.length, 'Invalid PNG end'); ended = true; break; }
    offset = end;
  }
  ensure(ended && compressed.length, 'PNG data/end missing');
  const stride = width * channels, size = (stride + 1) * height;
  ensure(size <= 128 * 1024 * 1024, 'PNG exceeds decode budget');
  const raw = zlib.inflateSync(Buffer.concat(compressed), { maxOutputLength: size });
  ensure(raw.length === size, 'PNG decompressed size mismatch');
  const pixels = Buffer.alloc(stride * height);
  const paeth = (a, b, c) => { const p = a + b - c, da = Math.abs(p - a), db = Math.abs(p - b), dc = Math.abs(p - c); return da <= db && da <= dc ? a : db <= dc ? b : c; };
  for (let y = 0; y < height; y++) {
    const filter = raw[y * (stride + 1)]; ensure(filter <= 4, 'Invalid PNG row filter');
    for (let x = 0; x < stride; x++) {
      const i = y * stride + x, a = x >= channels ? pixels[i - channels] : 0, b = y ? pixels[i - stride] : 0;
      const c = y && x >= channels ? pixels[i - stride - channels] : 0;
      const predictor = [0, a, b, Math.floor((a + b) / 2), paeth(a, b, c)][filter];
      pixels[i] = (raw[y * (stride + 1) + 1 + x] + predictor) & 255;
    }
  }
  const colors = new Set();
  for (let y = 0; y < height; y += Math.max(1, Math.floor(height / 40)))
    for (let x = 0; x < width; x += Math.max(1, Math.floor(width / 60))) {
      const i = (y * width + x) * channels;
      colors.add(`${pixels[i]},${pixels[i + 1]},${pixels[i + 2]},${channels === 4 ? pixels[i + 3] : 255}`);
    }
  ensure(colors.size >= 12, 'Framebuffer is uniform or too sparse');
  return { width, height, sampledColors: colors.size };
}

function verify(directory, expectedHash, gallery = true) {
  directory = path.resolve(directory);
  ensure(/^[a-f0-9]{64}$/.test(expectedHash || ''), 'Supply the expected artifact SHA-256');
  const reportFile = path.join(directory, 'result.json'), reportBytes = fs.readFileSync(reportFile), report = readJson(reportFile);
  ensure(fs.readFileSync(path.join(directory, 'result.sha256'), 'utf8').trim() === hash(reportBytes), 'Result hash mismatch');
  ensure(report.schemaVersion === 1 && report.finished === true && report.passed === true && report.restored === true
    && report.pendingScreenshot === false && report.development === false && report.minecraft === '1.21.4'
    && report.runtimeNamespace === 'intermediary', 'Incomplete or nonproduction client result');
  ensure(report.artifactSha256 === expectedHash && /^[a-f0-9]{12}$/.test(report.runId), 'Artifact/run identity mismatch');
  const run = path.dirname(directory), game = path.resolve(run, 'game');
  ensure(path.resolve(report.gameDir) === game && path.resolve(report.configDir) === path.join(game, 'config'), 'Isolated game/config mismatch');
  const launch = readJson(path.join(run, 'launch.json')), processResult = readJson(path.join(run, 'process.json'));
  ensure(launch.artifactSha256 === expectedHash && launch.runId === report.runId && path.resolve(launch.gameDirectory) === game
    && path.resolve(launch.output) === directory && hash(fs.readFileSync(path.join(game, 'mods/renderhud.jar'))) === expectedHash, 'Installed artifact/launch mismatch');
  ensure(hash(fs.readFileSync(path.join(game, 'mods/fabric-api.jar'))) === launch.fabricApiSha256, 'Installed Fabric API/launch mismatch');
  const marker = readJson(path.join(game, '.native-gui-evidence.json'));
  ensure(marker.runId === report.runId && marker.artifactSha256 === expectedHash && path.resolve(marker.gameDir) === game
    && path.resolve(marker.output) === directory, 'Isolation marker mismatch');
  ensure(processResult.artifactSha256 === expectedHash && processResult.runId === report.runId
    && processResult.exitCode === 0 && processResult.timedOut === false, 'Client process failed or timed out');
  ensure(Array.isArray(report.failures) && !report.failures.length && Array.isArray(report.assertions)
    && report.assertions.length && report.assertions.every(item => item.passed === true), 'Missing or failed assertions');
  for (const id of REQUIRED) ensure(report.assertions.some(item => item.id === id), 'Required behavior absent: ' + id);
  ensure(report.plannedSceneCount === SCENES.length && Array.isArray(report.scenes) && report.scenes.length === SCENES.length
    && report.scenes.every((scene, i) => scene.id === SCENES[i] && scene.passed === true && scene.syntheticInput === true), 'Scene coverage/order mismatch');
  ensure(Array.isArray(report.interactions) && report.interactions.every(item => item.synthetic === true)
    && report.interactions.some(item => item.id === 'right-shift-queue'), 'Synthetic input provenance absent');
  ensure(Array.isArray(report.states) && report.states.length === SCENES.length, 'Owner/disk snapshots missing');
  const documents = new Map();
  for (const [i, receipt] of report.states.entries()) {
    ensure(receipt.scene === SCENES[i] && receipt.file.startsWith('states/') && receipt.file.endsWith('.json'), 'Invalid state receipt');
    const file = inside(directory, receipt.file); ensure(hash(fs.readFileSync(file)) === receipt.sha256, 'State snapshot hash mismatch');
    const data = readJson(file); ensure(data.scene === receipt.scene && data.syntheticFixture === true && data.fpsOwner && data.waypointManagerOwner, 'Invalid owner snapshot');
    documents.set(receipt.scene, data);
  }
  for (const id of ['waypoint-save', 'waypoint-visible-toggle', 'waypoint-edit-save', 'waypoint-ui-remount', 'waypoint-delete-confirm', 'waypoint-delete-remount']) {
    const data = documents.get(id);
    ensure(isDeepStrictEqual(data.waypointManagerOwner, data['disk:renderhud-portable/navigation/waypoints.json']), 'Owner/disk mismatch: ' + id);
  }
  const moved = documents.get('hud-move');
  ensure(isDeepStrictEqual(moved.fpsOwner, moved['disk:renderhud-portable/fps.json'].settings), 'Moved HUD owner/disk mismatch');
  const general = documents.get('global-general'), performance = documents.get('global-performance'), controls = documents.get('global-keybind');
  ensure(general.diskOptions.rawMouseInput === String(general.globalOwner.rawMouseInput)
    && general.globalOwner.useMinecraftScale === general['disk:renderhud-scale.json'].mode, 'Global general owner/disk mismatch');
  for (const id of ['shouldLimitUnfocusedFps', 'menuFpsLimit'])
    ensure(performance.globalOwner[id] === performance['disk:renderhud-global-settings.json'][id], 'Global performance owner/disk mismatch: ' + id);
  ensure(controls.globalOwner.modMenu === 'key.keyboard.f6' && controls.diskOptions['key_key.renderhud.menu'] === controls.globalOwner.modMenu
    && controls.keyBindings['key.renderhud.menu'] === controls.globalOwner.modMenu, 'Global menu key owner/disk mismatch');
  const waypointControls = documents.get('waypoint-settings-controls');
  ensure(isDeepStrictEqual(waypointControls.waypointSettingsOwner, waypointControls['disk:renderhud-portable/waypoints.json'].settings)
    && waypointControls.keyBindings['Navigation: add waypoint'] === 'key.keyboard.f9', 'Waypoint settings/key binding owner/disk mismatch');
  for (const [rejected, before] of [['waypoint-invalid-number', 'waypoint-visible-toggle'], ['waypoint-invalid-name', 'waypoint-visible-toggle'],
    ['waypoint-duplicate-rejected', 'waypoint-ui-remount']]) {
    const data = documents.get(rejected), previous = documents.get(before);
    ensure(isDeepStrictEqual(data.waypointManagerOwner, previous.waypointManagerOwner)
      && isDeepStrictEqual(data.waypointManagerOwner, data['disk:renderhud-portable/navigation/waypoints.json'])
      && /^[a-f0-9]{64}$/.test(data.waypointDiskSha256) && data.waypointDiskSha256 === previous.waypointDiskSha256,
    'Rejected edit changed owner or saved bytes: ' + rejected);
  }
  const shotCount = SCENES.length - NO_SHOT.size;
  ensure(report.plannedScreenshotCount === shotCount && Array.isArray(report.screenshots) && report.screenshots.length === shotCount, 'Screenshot coverage missing');
  const seenFiles = new Set(), seenScenes = new Set();
  for (const image of report.screenshots) {
    ensure(SCENES.includes(image.scene) && !NO_SHOT.has(image.scene) && !seenScenes.has(image.scene), 'Duplicate/unexpected screenshot scene');
    ensure(typeof image.file === 'string' && image.file.startsWith('screenshots/') && image.file.endsWith('.png') && !seenFiles.has(image.file), 'Invalid screenshot path');
    seenFiles.add(image.file); seenScenes.add(image.scene);
    const bytes = fs.readFileSync(inside(directory, image.file)); ensure(hash(bytes) === image.sha256, 'PNG hash mismatch: ' + image.file);
    const png = decodePng(bytes);
    ensure(png.width === image.width && png.height === image.height && png.sampledColors === image.sampledColors
      && image.syntheticInput === true && image.source.includes('Minecraft framebuffer'), 'Framebuffer receipt mismatch: ' + image.file);
    ensure(report.scenes.find(scene => scene.id === image.scene).file === image.file, 'Scene/PNG link mismatch');
  }
  const manifestFile = path.join(directory, 'restoration-manifest.json'), manifestHash = hash(fs.readFileSync(manifestFile));
  const manifest = readJson(manifestFile), restoration = readJson(path.join(directory, 'post-shutdown-restoration.json'));
  ensure(report.restorationManifestSha256 === manifestHash && restoration.manifestSha256 === manifestHash
    && restoration.passed === true && restoration.runId === report.runId && restoration.artifactSha256 === expectedHash
    && manifest.runId === report.runId && manifest.artifactSha256 === expectedHash && path.resolve(manifest.gameDir) === game, 'Restoration receipt identity mismatch');
  ensure(Array.isArray(manifest.files) && manifest.files.length && Array.isArray(restoration.files)
    && restoration.files.length === manifest.files.length, 'Restoration file coverage missing');
  const originals = new Set();
  for (const item of manifest.files) {
    ensure(item.path === 'options.txt' || /^config\//.test(item.path), 'Unexpected restoration scope');
    const file = inside(game, item.path); ensure(!originals.has(file), 'Duplicate restoration path'); originals.add(file);
    const receipt = restoration.files.find(value => value.path === item.path);
    ensure(receipt && receipt.passed === true && receipt.existed === item.existed, 'Restoration receipt missing');
    ensure(fs.existsSync(file) === item.existed, 'Original existence not restored: ' + item.path);
    if (item.existed) {
      ensure(item.backup === 'originals/' + item.path && hash(fs.readFileSync(inside(directory, item.backup))) === item.sha256
        && hash(fs.readFileSync(file)) === item.sha256 && receipt.sha256 === item.sha256, 'Original bytes not restored: ' + item.path);
    }
  }
  function inspectConfig(dir) {
    if (!fs.existsSync(dir)) return;
    for (const entry of fs.readdirSync(dir, { withFileTypes: true })) {
      const file = path.join(dir, entry.name); ensure(!entry.isSymbolicLink(), 'Config symlink after restoration');
      if (entry.isDirectory()) inspectConfig(file); else ensure(originals.has(file), 'Created config file survived restoration: ' + file);
    }
  }
  inspectConfig(path.join(game, 'config'));
  if (gallery) {
    const escape = text => String(text).replaceAll('&', '&amp;').replaceAll('<', '&lt;').replaceAll('>', '&gt;').replaceAll('"', '&quot;');
    const cards = report.screenshots.map(image => `<figure><a href="${escape(image.file)}"><img loading="lazy" src="${escape(image.file)}" alt="${escape(image.scene)}"></a><figcaption>${escape(image.scene)}</figcaption></figure>`).join('\n');
    fs.writeFileSync(path.join(directory, 'index.html'), `<!doctype html><html lang="en"><meta charset="utf-8"><meta name="viewport" content="width=device-width"><title>Native Lunar GUI evidence</title><style>body{font:16px system-ui;background:#141a22;color:#eef2f5;margin:24px}main{display:grid;grid-template-columns:repeat(auto-fit,minmax(340px,1fr));gap:16px}figure{margin:0;background:#222c38;padding:10px}img{width:100%;height:auto}code{overflow-wrap:anywhere}</style><h1>Native Lunar GUI evidence</h1><p>Real Minecraft framebuffer captures. Navigation, queued key presses and screen events are synthetic. The world and waypoint data are synthetic fixtures. Original-runtime pixel equivalence and physical input have not been established.</p><p>Artifact SHA-256: <code>${escape(expectedHash)}</code></p><p>${SCENES.length} scenarios; ${shotCount} PNGs; ${report.assertions.length} assertions. Live owner/disk snapshots and client plus post-shutdown restoration verified.</p><p><a href="result.json">Client report</a> · <a href="post-shutdown-restoration.json">Restoration receipt</a></p><main>${cards}</main></html>`);
  }
  return { passed: true, artifactSha256: expectedHash, scenes: SCENES.length, screenshots: shotCount, assertions: report.assertions.length, gallery: path.join(directory, 'index.html') };
}

if (require.main === module) {
  try { ensure(process.argv.length === 4, 'Usage: node Verify-Evidence.cjs <run/evidence> <artifact-sha256>'); console.log(JSON.stringify(verify(process.argv[2], process.argv[3]), null, 2)); }
  catch (error) { console.error('FAIL native GUI evidence: ' + error.message); process.exitCode = 1; }
}
module.exports = { verify, decodePng, crc32, SCENES };
