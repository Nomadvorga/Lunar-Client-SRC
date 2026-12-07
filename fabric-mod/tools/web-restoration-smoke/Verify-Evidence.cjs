// Validates identity, completeness and actual PNG data. Passing this is not a visual-fidelity verdict.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const hash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const json = file => JSON.parse(fs.readFileSync(file, 'utf8').replace(/^\uFEFF/, ''));
const check = (condition, message) => { if (!condition) throw Error(message); };

function pngDimensions(bytes) {
  check(bytes.length >= 45 && bytes.subarray(0, 8).equals(Buffer.from([137, 80, 78, 71, 13, 10, 26, 10])), 'Invalid PNG signature');
  let width, height, colorType, depth, interlace, ended = false;
  const compressed = [];
  for (let offset = 8; offset + 12 <= bytes.length;) {
    const length = bytes.readUInt32BE(offset), type = bytes.toString('ascii', offset + 4, offset + 8);
    check(offset + 12 + length <= bytes.length, 'Truncated PNG chunk');
    const data = bytes.subarray(offset + 8, offset + 8 + length);
    check(crc32(bytes.subarray(offset + 4, offset + 8 + length)) === bytes.readUInt32BE(offset + 8 + length), 'PNG CRC mismatch');
    if (type === 'IHDR') {
      check(width === undefined && length === 13, 'Duplicate or invalid IHDR');
      width = data.readUInt32BE(0); height = data.readUInt32BE(4); depth = data[8]; colorType = data[9]; interlace = data[12];
      check(data[10] === 0 && data[11] === 0, 'Unsupported PNG compression/filter');
    }
    if (type === 'IDAT') compressed.push(data);
    offset += 12 + length;
    if (type === 'IEND') { check(length === 0 && offset === bytes.length, 'Invalid IEND/trailing bytes'); ended = true; break; }
  }
  check(ended && width > 0 && height > 0 && width * height <= 16777216, 'Incomplete or oversized PNG');
  check(depth === 8 && [2, 6].includes(colorType) && interlace === 0, 'Expected Minecraft 8-bit RGB/RGBA PNG');
  const channels = colorType === 6 ? 4 : 3, rowBytes = width * channels;
  const raw = zlib.inflateSync(Buffer.concat(compressed), { maxOutputLength: height * (rowBytes + 1) });
  check(raw.length === height * (rowBytes + 1), 'Decoded PNG scanline length differs');
  let previous = Buffer.alloc(rowBytes), samples = new Set();
  for (let y = 0; y < height; y++) {
    const filter = raw[y * (rowBytes + 1)], encoded = raw.subarray(y * (rowBytes + 1) + 1, (y + 1) * (rowBytes + 1));
    check(filter <= 4, 'Invalid PNG scanline filter');
    const decoded = Buffer.allocUnsafe(rowBytes);
    for (let x = 0; x < rowBytes; x++) {
      const a = x >= channels ? decoded[x - channels] : 0, b = previous[x], c = x >= channels ? previous[x - channels] : 0;
      const predictor = filter === 0 ? 0 : filter === 1 ? a : filter === 2 ? b : filter === 3 ? Math.floor((a + b) / 2) : paeth(a, b, c);
      decoded[x] = (encoded[x] + predictor) & 255;
    }
    if (y % Math.max(1, Math.floor(height / 40)) === 0)
      for (let x = 0; x < width; x += Math.max(1, Math.floor(width / 60))) samples.add(decoded.subarray(x * channels, x * channels + channels).toString('hex'));
    previous = decoded;
  }
  check(samples.size >= 12, 'PNG framebuffer is uniform or nearly blank');
  return { width, height, sampledColors: samples.size };
}

function paeth(a, b, c) {
  const p = a + b - c, da = Math.abs(p - a), db = Math.abs(p - b), dc = Math.abs(p - c);
  return da <= db && da <= dc ? a : db <= dc ? b : c;
}
const crcTable = Array.from({ length: 256 }, (_, index) => { let n = index; for (let bit = 0; bit < 8; bit++) n = n & 1 ? 0xedb88320 ^ n >>> 1 : n >>> 1; return n >>> 0; });
function crc32(bytes) { let n = 0xffffffff; for (const byte of bytes) n = crcTable[(n ^ byte) & 255] ^ n >>> 8; return (n ^ 0xffffffff) >>> 0; }

function verify(directory, expectedHash, { gallery = true } = {}) {
  directory = path.resolve(directory);
  const report = json(path.join(directory, 'result.json'));
  const plan = json(path.join(directory, 'plan.json'));
  check(report.schemaVersion === 1 && report.finished === true && report.passed === true, 'Client run is incomplete or failed');
  check(/^[a-f0-9]{64}$/.test(expectedHash || '') && report.artifactSha256 === expectedHash, 'Loaded JAR does not match expected SHA-256');
  check(report.minecraft === '1.21.4' && typeof report.loader === 'string' && report.loader !== 'unknown'
    && report.development === false && report.runtimeNamespace === 'intermediary', 'Expected Minecraft 1.21.4 in production Fabric');
  check(report.pendingScreenshot === false && report.failures?.length === 0, 'Pending screenshot or recorded failures');
  check(report.planSha256 === hash(fs.readFileSync(path.join(directory, 'plan.json'))), 'Evidence plan hash differs from the executed input');
  check(Array.isArray(report.assertions) && report.assertions.length > 0 && report.assertions.every(a => a.passed === true), 'Missing/failed assertions');
  check(Array.isArray(report.restoration) && report.restoration.length === 6 && report.restoration.every(r => r.passed === true), 'Runtime/config restoration is incomplete');
  check(Array.isArray(plan.steps) && report.plannedScenes === plan.steps.length && report.completedScenes === plan.steps.length
    && report.scenes?.length === plan.steps.length, 'Scene completion differs from the plan');
  check(new Set(plan.steps.map(s => s.id)).size === plan.steps.length, 'Duplicate planned scene ids');
  for (const [index, step] of plan.steps.entries()) check(report.scenes[index].id === step.id && report.scenes[index].type === step.type && report.scenes[index].passed === true, 'Missing/failed/reordered scene: ' + step.id);
  const originalManifest = json(path.join(directory, 'source-originals.json'));
  check(Array.isArray(originalManifest.files) && originalManifest.files.length > 0 && report.sourceOriginals?.length === originalManifest.files.length, 'Incomplete original asset hashes');
  const originalPaths = new Set();
  for (const original of originalManifest.files) {
    check(!originalPaths.has(original.path) && /^[a-f0-9]{64}$/.test(original.sha256), 'Duplicate/invalid original manifest entry'); originalPaths.add(original.path);
    const receipt = report.sourceOriginals.find(r => r.path === original.path);
    check(receipt?.identical === true && receipt.sourceSha256 === original.sha256 && receipt.packagedSha256 === original.sha256, 'Packaged original differs: ' + original.path);
  }
  const plannedShots = plan.steps.filter(s => s.type === 'capture');
  check(plannedShots.length >= plan.minimumScreenshots && report.screenshotCount === plannedShots.length && report.screenshots?.length === plannedShots.length, 'Screenshot count differs from plan');
  const images = [], seen = new Set();
  for (const image of report.screenshots) {
    check(plannedShots.some(s => s.id === image.scene) && image.file === 'screenshots/' + image.scene + '.png' && !seen.has(image.scene), 'Invalid/unplanned screenshot');
    seen.add(image.scene);
    const file = path.resolve(directory, image.file); check(file.startsWith(directory + path.sep), 'Screenshot path escapes evidence directory');
    const bytes = fs.readFileSync(file), png = pngDimensions(bytes);
    check(hash(bytes) === image.sha256 && png.width === image.width && png.height === image.height, 'PNG identity/dimensions differ: ' + image.file);
    check(image.source?.includes('Minecraft ScreenshotRecorder') && image.inputProvenance?.includes('programmatic'), 'Screenshot provenance is missing');
    check(report.scenes.find(s => s.id === image.scene)?.passed === true, 'Screenshot scene did not pass');
    if (image.dom?.curtainPanels && image.scene.includes('curtain')) check(image.dom.curtainPanels.length >= 2 && image.dom.passed === true, 'Original curtain was not visible');
    images.push({ ...image, independentlyDecodedColors: png.sampledColors });
  }
  if (gallery) writeGallery(directory, report, images);
  return { recordedChecksPassed: true, visualVerdict: 'PENDING independent screenshot evaluation', artifactSha256: expectedHash,
    screenshots: images.length, scenes: report.scenes.length, sourceOriginals: report.sourceOriginals.length, gallery: path.join(directory, 'index.html') };
}

function writeGallery(directory, report, images) {
  const escape = text => String(text).replaceAll('&', '&amp;').replaceAll('<', '&lt;').replaceAll('>', '&gt;').replaceAll('"', '&quot;');
  const cards = images.map(image => `<figure><a href="${escape(image.file)}"><img loading="lazy" src="${escape(image.file)}" alt="${escape(image.scene)}"></a><figcaption>${escape(image.scene)} · ${image.width}×${image.height}</figcaption><details><summary>DOM receipt</summary><pre>${escape(JSON.stringify(image.dom || {}, null, 2))}</pre></details></figure>`).join('\n');
  fs.writeFileSync(path.join(directory, 'index.html'), `<!doctype html><html lang="ru"><meta charset="utf-8"><meta name="viewport" content="width=device-width"><title>Lunar · фактические UI-сцены</title><style>body{font:16px system-ui;background:#121820;color:#e8edef;margin:24px}main{display:grid;grid-template-columns:repeat(auto-fit,minmax(min(100%,400px),1fr));gap:20px}figure{margin:0;padding:12px;background:#202a33;border-radius:8px}img{display:block;width:100%;height:auto}figcaption{padding-top:10px}pre,code{overflow-wrap:anywhere;white-space:pre-wrap}a{color:#a6dce0}</style><h1>Lunar · фактические UI-сцены</h1><p>Framebuffer Minecraft ${escape(report.minecraft)} · Fabric ${escape(report.loader)}. Ввод программный (synthetic). Снимки не подтверждают физический ввод, полный gameplay или попиксельное соответствие оригиналу.</p><p>JAR SHA-256: <code>${escape(report.artifactSha256)}</code></p><p>Сцен: ${report.scenes.length}; снимков: ${images.length}; исходных ресурсов: ${report.sourceOriginals.length}. Автоматические проверки пройдены; визуальный вердикт выставляется отдельно после просмотра.</p><main>${cards}</main></html>\n`);
}

module.exports = { verify, pngDimensions, crc32 };
if (require.main === module) console.log(JSON.stringify(verify(process.argv[2] || '.', process.argv[3]), null, 2));
