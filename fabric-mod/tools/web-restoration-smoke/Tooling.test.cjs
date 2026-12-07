// No game, browser engine, downloads or Gradle. Tests reject incomplete/fabricated evidence.
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const vm = require('node:vm');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const { test } = require('node:test');
const { buildPlan } = require('./Build-Plan.cjs');
const { verify, pngDimensions, crc32 } = require('./Verify-Evidence.cjs');
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const plan = buildPlan();
assert.equal(new Set(plan.steps.map(s => s.id)).size, plan.steps.length);
assert.equal(plan.steps.filter(s => s.type === 'capture').length, 26);
for (const step of plan.steps) if (step.js) new vm.Script(`(async()=>JSON.stringify(await (${step.js})))()`);

test('numeric evidence edits accept the original text-widget numeric string schema', async () => {
  const edits = [], qa = {
    fps: { featureId: 'FPS' },
    payload: async () => ({ features: { FPS: [{ type: 'category', name: 'Hud', children: [
      { id: 'x', name: 'X', nativeKind: 'NUMBER', type: 'text', value: '70.0', hasRange: false, enabled: true }
    ] }] } }),
    walk: nodes => nodes.flatMap(node => [node, ...qa.walk(node.children || [])]),
    editNumber: (...args) => { edits.push(args); return { edited: true }; }
  };
  const step = plan.steps.find(step => step.id === 'number-invalid-draft-in-original-input');
  await vm.runInNewContext(step.js, { __webQa: qa });
  assert.equal(qa.numberEdit.before, '70.0');
  assert.equal(qa.numberEdit.changed, 71);
  assert.deepEqual(edits, [['X', 'not-a-number', false]]);
});

function chunk(type, data) {
  const body = Buffer.concat([Buffer.from(type), data]), header = Buffer.alloc(4), crc = Buffer.alloc(4);
  header.writeUInt32BE(data.length); crc.writeUInt32BE(crc32(body)); return Buffer.concat([header, body, crc]);
}
function png(uniform = false) {
  const w = 40, h = 30, ihdr = Buffer.alloc(13), raw = Buffer.alloc(h * (w * 3 + 1));
  ihdr.writeUInt32BE(w); ihdr.writeUInt32BE(h, 4); ihdr[8] = 8; ihdr[9] = 2;
  for (let y = 0; y < h; y++) for (let x = 0; x < w; x++) {
    const i = y * (w * 3 + 1) + 1 + x * 3; raw[i] = uniform ? 0 : x * 6; raw[i + 1] = uniform ? 0 : y * 8; raw[i + 2] = 100;
  }
  return Buffer.concat([Buffer.from([137, 80, 78, 71, 13, 10, 26, 10]), chunk('IHDR', ihdr), chunk('IDAT', zlib.deflateSync(raw)), chunk('IEND', Buffer.alloc(0))]);
}
const image = png(); assert.deepEqual({ width: pngDimensions(image).width, height: pngDimensions(image).height }, { width: 40, height: 30 });
assert.throws(() => pngDimensions(png(true)), /uniform/);
assert.throws(() => pngDimensions(image.subarray(0, image.length - 5)), /Incomplete|Truncated/);
const corrupt = Buffer.from(image); corrupt[45] ^= 1; assert.throws(() => pngDimensions(corrupt), /CRC/);

const scratch = path.resolve(process.env.TEMP || process.env.TMP || '.', 'opencode', 'web-restoration-tool-test-' + crypto.randomUUID());
fs.mkdirSync(path.join(scratch, 'screenshots'), { recursive: true });
const save = (name, value) => fs.writeFileSync(path.join(scratch, name), JSON.stringify(value));
const artifact = 'a'.repeat(64), original = 'b'.repeat(64), smallPlan = { schemaVersion: 1, minimumScreenshots: 1, steps: [{ id: 'scene', type: 'capture' }] };
const report = { schemaVersion: 1, finished: true, passed: true, artifactSha256: artifact, minecraft: '1.21.4', loader: '0.19.5',
  planSha256: hash(JSON.stringify(smallPlan)),
  development: false, runtimeNamespace: 'intermediary', pendingScreenshot: false, failures: [], assertions: [{ passed: true }],
  restoration: Array.from({ length: 6 }, (_, i) => ({ id: 'restore-' + i, passed: true })), plannedScenes: 1, completedScenes: 1,
  scenes: [{ id: 'scene', type: 'capture', passed: true }], sourceOriginals: [{ path: 'ui/static/index.js', sourceSha256: original, packagedSha256: original, identical: true }],
  screenshotCount: 1, screenshots: [{ scene: 'scene', file: 'screenshots/scene.png', width: 40, height: 30, sha256: hash(image), source: 'Minecraft ScreenshotRecorder + client.getFramebuffer()', inputProvenance: 'programmatic synthetic' }] };
try {
  fs.writeFileSync(path.join(scratch, 'screenshots/scene.png'), image);
  save('plan.json', smallPlan); save('source-originals.json', { files: [{ path: 'ui/static/index.js', sha256: original }] }); save('result.json', report);
  assert.equal(verify(scratch, artifact, { gallery: false }).recordedChecksPassed, true);
  assert.throws(() => verify(scratch, 'c'.repeat(64), { gallery: false }), /JAR/);
  for (const [field, value, message] of [['finished', false, /incomplete/], ['pendingScreenshot', true, /Pending/], ['completedScenes', 0, /completion/], ['restoration', [], /restoration/]]) {
    save('result.json', { ...report, [field]: value }); assert.throws(() => verify(scratch, artifact, { gallery: false }), message);
  }
  save('result.json', { ...report, screenshots: [{ ...report.screenshots[0], sha256: '0'.repeat(64) }] });
  assert.throws(() => verify(scratch, artifact, { gallery: false }), /identity/);
  save('result.json', { ...report, sourceOriginals: [{ ...report.sourceOriginals[0], identical: false }] });
  assert.throws(() => verify(scratch, artifact, { gallery: false }), /original differs/);
  console.log(`PASS tooling-only: ${plan.steps.length} JS scene expressions parsed, PNG decoded/CRC checked, incomplete evidence and changed identity rejected. No game launched.`);
} finally {
  for (const file of ['screenshots/scene.png', 'plan.json', 'source-originals.json', 'result.json']) fs.unlinkSync(path.join(scratch, file));
  fs.rmdirSync(path.join(scratch, 'screenshots')); fs.rmdirSync(scratch);
}
