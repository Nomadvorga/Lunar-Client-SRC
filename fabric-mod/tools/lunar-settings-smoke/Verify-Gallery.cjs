// Verifies a completed client run and builds a local gallery from the recorded real PNGs.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const directory = path.resolve(process.argv[2] || '.');
const expectedHash = process.argv[3];
const readJson = file => JSON.parse(fs.readFileSync(file, 'utf8').replace(/^\uFEFF/, ''));
const report = readJson(path.join(directory, 'result.json'));
const fail = message => { throw new Error(message); };
if (report.passed !== true) fail('The client report did not pass.');
if (report.finished !== true || report.development !== false || report.runtimeNamespace !== 'intermediary')
  fail('Expected a completed production client run.');
if (!expectedHash || report.artifactSha256 !== expectedHash) fail('Client report and artifact SHA-256 differ.');
if (!Array.isArray(report.assertions) || !report.assertions.length || report.assertions.some(item => item.passed !== true))
  fail('Missing or failed client assertions.');
if (!Array.isArray(report.screenshots) || !report.screenshots.length) fail('No client screenshots recorded.');
if (!Array.isArray(report.registeredIds) || new Set(report.registeredIds).size !== report.registeredIds.length
    || report.registeredIds.length !== report.registeredUnionCount
    || !Array.isArray(report.pages) || report.pages.length !== report.registeredIds.length
    || report.pages.some(page => page.passed !== true)
    || report.registeredIds.some(id => !report.pages.some(page => page.id === id))) fail('Registry page coverage is incomplete.');
if (!Array.isArray(report.scenes) || !report.scenes.length || report.scenes.some(scene => scene.passed !== true)
    || !Array.isArray(report.failures) || report.failures.length || report.outstandingRestorations !== 0
    || report.pendingScreenshot !== false || report.screenshots.length !== report.plannedScreenshotCount)
  fail('Missing scenario results, restoration or screenshots.');
const seen = new Set();
for (const image of report.screenshots) {
  if (typeof image.file !== 'string' || !image.file.endsWith('.png')) fail('Expected a relative PNG file.');
  const file = path.resolve(directory, image.file);
  if (!file.startsWith(directory + path.sep) || seen.has(file)) fail('Invalid or duplicate screenshot path.');
  seen.add(file);
  const bytes = fs.readFileSync(file);
  if (!bytes.subarray(0, 8).equals(Buffer.from([137, 80, 78, 71, 13, 10, 26, 10])) || bytes.length < 1000)
    fail('Invalid PNG: ' + image.file);
  if (bytes.readUInt32BE(16) !== image.width || bytes.readUInt32BE(20) !== image.height || image.width < 320 || image.height < 200)
    fail('PNG dimensions do not match the receipt: ' + image.file);
  if (crypto.createHash('sha256').update(bytes).digest('hex') !== image.sha256) fail('Screenshot hash mismatch: ' + image.file);
}
const escapeHtml = value => String(value).replaceAll('&', '&amp;').replaceAll('<', '&lt;').replaceAll('>', '&gt;').replaceAll('"', '&quot;');
const cards = report.screenshots.map(image => `<figure><a href="${escapeHtml(image.file)}"><img loading="lazy" src="${escapeHtml(image.file)}" alt="${escapeHtml(image.file)}"></a><figcaption>${escapeHtml(image.label || image.file)}</figcaption></figure>`).join('\n');
fs.writeFileSync(path.join(directory, 'index.html'), `<!doctype html><html lang="ru"><meta charset="utf-8"><meta name="viewport" content="width=device-width"><title>Lunar GUI · проверка настроек</title><style>body{font:16px system-ui;background:#121820;color:#e3ebef;margin:24px}main{display:grid;grid-template-columns:repeat(auto-fit,minmax(360px,1fr));gap:16px}figure{margin:0;padding:10px;background:#1d2732;border-radius:8px}img{width:100%;height:auto}figcaption{overflow-wrap:anywhere;margin-top:8px}code{overflow-wrap:anywhere}</style><h1>Lunar GUI · настройки модулей</h1><p>Настоящие снимки framebuffer Minecraft 1.21.4. События мыши и клавиатуры программные (synthetic input); это не подтверждение доставки физического ввода.</p><p>JAR SHA-256: <code>${escapeHtml(expectedHash)}</code></p><p>Снимков: ${report.screenshots.length}; assertions: ${report.assertions.length}. Проверено поведение перенесённых страниц. Полное соответствие оригинальному runtime и пикселям не установлено.</p><main>${cards}</main></html>`);
console.log(JSON.stringify({ passed: true, artifactSha256: expectedHash, screenshots: report.screenshots.length, assertions: report.assertions.length, gallery: path.join(directory, 'index.html') }, null, 2));
