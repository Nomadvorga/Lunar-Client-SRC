#!/usr/bin/env node
'use strict';

// Gallery of saved Minecraft framebuffers. Never creates, alters or substitutes image pixels.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const directory = path.resolve(process.argv[2] || '');
if (!process.argv[2]) throw new Error('Usage: node tools/inventory-pack-smoke/Build-Gallery.cjs <evidence-directory>');
const report = JSON.parse(fs.readFileSync(path.join(directory, 'result.json'), 'utf8'));
const processFile = path.join(directory, '..', 'process.json');
const clientProcess = fs.existsSync(processFile) ? JSON.parse(fs.readFileSync(processFile, 'utf8')) : null;
if (clientProcess && clientProcess.artifactSha256 !== report.artifactSha256) throw new Error('Client process and evidence JAR hashes differ');
const escape = value => String(value ?? '').replace(/[&<>"']/g, char => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' })[char]);
const markdown = value => String(value ?? '').replaceAll('|', '\\|').replace(/[\r\n]+/g, ' ');
const captures = report.scenes.filter(scene => scene.screenshot);
for (const scene of captures) {
  const shot = scene.screenshot;
  if (!/^[a-z0-9][a-z0-9-]*\.png$/.test(shot.file)) throw new Error(`Unsafe screenshot filename: ${shot.file}`);
  const bytes = fs.readFileSync(path.join(directory, shot.file));
  const hash = crypto.createHash('sha256').update(bytes).digest('hex');
  if (hash !== shot.sha256) throw new Error(`Screenshot hash differs: ${shot.file}`);
}
const ownersFile = path.join(directory, 'runtime-owners.json');
const owners = fs.existsSync(ownersFile) ? JSON.parse(fs.readFileSync(ownersFile, 'utf8')) : null;
const passed = report.scenes.filter(scene => scene.status === 'passed').length;
const failed = report.scenes.filter(scene => scene.status !== 'passed');
const summary = `Сцен пройдено: ${passed}/${report.plannedScenes}. Настоящих PNG: ${captures.length}. Ограничений покрытия: ${report.blockers.length}.`;
const ownerSummary = owners ? `Владельцы импортированных ID: ${owners.importedOwners}/${owners.required}; всего native owners с дочерними модулями: ${owners.nativeOwners}.` : 'Проверка фактических владельцев ещё не записана.';
const identity = `Minecraft ${report.minecraft}; namespace ${report.runtimeNamespace}; development=${report.development}; JAR SHA-256 ${report.artifactSha256}.`;
const processSummary = clientProcess
  ? `Процесс клиента: exitCode=${clientProcess.exitCode}; timedOut=${clientProcess.timedOut}.${clientProcess.exitCode !== 0 || clientProcess.timedOut ? ' Процесс завершился неуспешно; сохранённые сцены не означают общий runtime PASS.' : ''}`
  : 'Receipt завершения процесса клиента отсутствует; общий runtime PASS не установлен.';
const fidelity = 'Изображения сняты ScreenshotRecorder с framebuffer запущенного Minecraft. Локальный мир и часть входных данных намеренно подготовлены сценарием; происхождение указано у каждого снимка. Совпадение с пикселями исходного Lunar не установлено.';
const rows = captures.map(scene => `<article id="${escape(scene.id)}">
<h2>${escape(scene.id)} <span class="${scene.status === 'passed' ? 'ok' : 'fail'}">${escape(scene.status)}</span></h2>
<p><strong>${escape(scene.modules.join(', ') || 'Общая проверка')}</strong></p>
<p>${escape(scene.description)}</p><p class="provenance">Происхождение: ${escape(scene.stateProvenance)}</p>
${scene.failure ? `<p class="fail">${escape(scene.failure)}</p>` : ''}
<a href="${escape(scene.screenshot.file)}"><img loading="lazy" src="${escape(scene.screenshot.file)}" width="${scene.screenshot.width}" height="${scene.screenshot.height}" alt="Minecraft: ${escape(scene.id)}"></a>
<p><a href="${escape(scene.screenshot.file)}">Открыть PNG ${scene.screenshot.width}×${scene.screenshot.height}</a></p>
</article>`).join('\n');
const blockers = report.blockers.map(item => `<li><strong>${escape(item.module)}</strong>: ${escape(item.behavior)} — ${escape(item.reason)}</li>`).join('\n');
const html = `<!doctype html><html lang="ru"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Игровые снимки восстановленных модулей</title><style>
body{margin:0;background:#11151d;color:#e3e9f2;font:16px/1.55 system-ui,sans-serif}main{max-width:1500px;margin:auto;padding:28px}
a{color:#8bcaf8}h1{line-height:1.2}h2{font-size:18px;overflow-wrap:anywhere}header,article,details{padding:20px;background:#1b2230;border:1px solid #344257;border-radius:10px;margin-bottom:18px}
.grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(min(100%,560px),1fr));gap:18px}article{margin:0;min-width:0}img{width:100%;height:auto;display:block}.provenance{font-size:14px;color:#c2cede}.ok{color:#8fdbb2}.fail{color:#ffb2aa}code{overflow-wrap:anywhere}li{margin-bottom:8px}
</style><main><header><h1>Игровые снимки восстановленных модулей</h1>
<p>${escape(summary)}</p><p>${escape(ownerSummary)}</p><p>${escape(processSummary)}</p><p>${escape(fidelity)}</p><p><code>${escape(identity)}</code></p>
<p>finished=${report.finished}; assertionsPassed=${report.assertionsPassed}; completeCoverage=${report.completeCoverage}.</p>
<p><a href="result.json">Полный JSON с проверками</a>${owners ? ' · <a href="runtime-owners.json">Фактические владельцы</a>' : ''}</p></header>
<details${report.blockers.length || failed.length ? ' open' : ''}><summary>Ограничения и ошибки</summary>
${report.failure ? `<p class="fail">${escape(report.failure)}</p>` : ''}<ul>${blockers}</ul>
${failed.map(scene => `<p class="fail">${escape(scene.id)}: ${escape(scene.failure)}</p>`).join('\n')}</details>
<section class="grid">${rows}</section></main></html>\n`;
fs.writeFileSync(path.join(directory, 'index.html'), html);
const lines = ['# Настоящие игровые снимки', '', summary, '', ownerSummary, '', processSummary, '', fidelity, '', identity, '',
  `finished=${report.finished}; assertionsPassed=${report.assertionsPassed}; completeCoverage=${report.completeCoverage}.`, '',
  '[Открыть галерею](index.html) · [Полный JSON](result.json)', '',
  '| Сцена | Модули | Статус | Происхождение данных | PNG |', '| --- | --- | --- | --- | --- |'];
for (const scene of captures) lines.push(`| ${markdown(scene.id)} | ${markdown(scene.modules.join(', '))} | ${markdown(scene.status)} | ${markdown(scene.stateProvenance)} | [${scene.screenshot.width}×${scene.screenshot.height}](${scene.screenshot.file}) |`);
if (report.blockers.length) {
  lines.push('', '## Ограничения покрытия', '');
  for (const item of report.blockers) lines.push(`- **${markdown(item.module)}** — ${markdown(item.behavior)}: ${markdown(item.reason)}`);
}
fs.writeFileSync(path.join(directory, 'EVIDENCE-RU.md'), lines.join('\n') + '\n');
console.log(`Gallery: ${path.join(directory, 'index.html')}; ${captures.length} verified framebuffer PNG files; passed=${report.passed}`);
