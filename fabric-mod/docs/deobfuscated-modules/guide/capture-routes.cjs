// Navigation index for the guide, not an acceptance catalog or Java parser.
// Sources stay read-only; outputs are confined to this guide directory.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const portable = path.resolve(root, '../modules-deobf');
const slash = value => value.replaceAll('\\', '/');
const rel = file => slash(path.relative(root, file));
const hash = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const walk = dir => fs.existsSync(dir) ? fs.readdirSync(dir, { withFileTypes: true }).flatMap(e =>
  e.isDirectory() ? walk(path.join(dir, e.name)) : [path.join(dir, e.name)]) : [];
function csv(text) {
  const rows = []; let row = [], cell = '', quote = false;
  for (let i = 0; i < text.length; i++) {
    const c = text[i];
    if (c === '"' && quote && text[i + 1] === '"') { cell += '"'; i++; }
    else if (c === '"') quote = !quote;
    else if (c === ',' && !quote) { row.push(cell); cell = ''; }
    else if (c === '\n' && !quote) { row.push(cell.replace(/\r$/, '')); rows.push(row); row = []; cell = ''; }
    else cell += c;
  }
  if (cell || row.length) { row.push(cell.replace(/\r$/, '')); rows.push(row); }
  const headers = rows.shift();
  return rows.filter(r => r.length > 1).map(r => Object.fromEntries(headers.map((h, i) => [h.replace(/^\uFEFF/, ''), r[i]])));
}
const inventoryFile = path.join(portable, 'inventory/modules.csv');
const items = csv(fs.readFileSync(inventoryFile, 'utf8'));
const catalogFile = path.join(root, 'docs/deobfuscated-modules/SOURCE-CATALOG.json');
if (!fs.existsSync(catalogFile)) throw new Error('SOURCE-CATALOG.json is required: guide does not infer acceptance from inventory status');
const catalog = JSON.parse(fs.readFileSync(catalogFile, 'utf8'));
const catalogById = new Map(catalog.modules.map(module => [module.moduleId, module]));
const overrides = {
  armorstatus: 'Armorstatus', '2d-items': 'TwoDimensionalItems', '3d-skins': 'ThreeDSkinsModule',
  clock: 'ClockModule', combo: 'ComboModule', cooldowns: 'Cooldowns', cps: 'CpsModule',
  'day-counter': 'DayCounterModule', fps: 'FpsModule', freelook: 'FreelookModule',
  'horse-stats': 'HorseStatsModule', memory: 'MemoryModule', 'mob-size': 'MobSizeModule',
  momentum: 'MomentumModule', 'mumble-link': 'MumbleLinkModule', 'pack-display': 'PackDisplayModule',
  ping: 'PingModule', playtime: 'PlaytimeModule', 'reach-display': 'ReachDisplayModule',
  replaymod: 'ReplaymodModule', rewind: 'RewindModule', saturation: 'SaturationModule',
  'server-address': 'ServerAddressModule', 'shiny-pots': 'ShinyPotsModule', snaplook: 'SnaplookModule',
  stopwatch: 'StopwatchModule', titles: 'TitlesModule', 'tnt-countdown': 'TntCountdownModule',
  'totem-counter': 'TotemCounterModule', zoom: 'ZoomModule', 'worldedit-cui': 'WorldeditCui',
};
const runtimeDirs = ['src/main/java/dev/renderhud', 'src/client/java/dev/renderhud'].flatMap(d => walk(path.join(root, d))).filter(f => f.endsWith('.java'));
const routes = items.map(item => {
  const id = item.moduleId, dir = path.join(portable, 'modules', id);
  const authority = catalogById.get(id);
  if (!authority) throw new Error(`No source catalog route for ${id}`);
  const sources = walk(path.join(dir, 'src/main/java')).filter(f => f.endsWith('.java'));
  const guessed = overrides[id] || id.split('-').map(s => s[0].toUpperCase() + s.slice(1)).join('');
  const entry = sources.find(f => path.basename(f, '.java') === guessed) || null;
  const documents = ['README.md', 'NATIVE-BOUNDARIES.md', 'BOUNDARIES.md', 'LOCAL-GAPS.json', 'INTEGRATION-REQUEST.md', 'AUDIT.md', 'RESOURCE-REQUEST.json', 'evidence/owner-method-mappings.json', 'evidence/method-index.tsv', 'refs/owners.tsv']
    .map(p => path.join(dir, p)).filter(p => fs.existsSync(p));
  const declarations = [];
  for (const source of sources) fs.readFileSync(source, 'utf8').split(/\r?\n/).forEach((line, i) => {
    if (/\bpublic\s/.test(line) && /\b(interface|class|record|enum)\b|\(/.test(line)) declarations.push({ file: rel(source), line: i + 1, text: line.trim() });
  });
  const nativeCandidates = runtimeDirs.filter(f => path.basename(f, '.java').toLowerCase().replaceAll(/[^a-z0-9]/g, '').includes(guessed.toLowerCase().replace(/module$/, '')));
  return {
    id, originalOwner: item.originalOwner || null, mappedOwner: item.mappedOwner || null,
    historicalSourceStatus: item.unitStatus, identityStatus: item.identityStatus,
    portableStatus: authority.portable.status, historical83Member: authority.portable.historical83Member,
    fabricStatusAtCatalogCapture: authority.fabric.status,
    existingFabricFilesAtCatalogCapture: authority.fabric.implementationFiles,
    existingFabricHooksAtCatalogCapture: authority.fabric.hookFiles,
    sourceValidityLimits: authority.portable.sourceValidityLimits,
    adapterAndUnsupportedCallCandidates: authority.portable.adapterAndUnsupportedCallCandidates,
    sourceSha256: item.sourceSha256 || null, portableEntry: entry && rel(entry),
    sourceDirectory: sources.length ? rel(path.join(dir, 'src/main/java')) : null,
    sourceFiles: sources.map(f => ({ file: rel(f), sha256: hash(f) })),
    documents: documents.map(f => ({ file: rel(f), sha256: hash(f) })),
    publicDeclarationNavigation: declarations,
    nameMatchedExistingFabricCandidates: nativeCandidates.map(rel),
    yarnOriginBinding: 'Only explicit current hooks in MIXIN-MAP.md have a documented adapter route; name matches alone prove no invocation or parity.',
    acceptance: 'Status copied literally from SOURCE-CATALOG.json; this navigation index never promotes acceptance.',
  };
});
const hooks = runtimeDirs.flatMap(file => fs.readFileSync(file, 'utf8').split(/\r?\n/).flatMap((line, i) =>
  /\b(register\(|@Inject|@Redirect|@Modify|@Wrap|@Accessor|@Mixin)/.test(line) ? [{ file: rel(file), line: i + 1, text: line.trim() }] : []));
const result = {
  schemaVersion: 1, kind: 'GUIDE_SOURCE_NAVIGATION_NOT_ACCEPTANCE',
  inventory: { file: rel(inventoryFile), sha256: hash(inventoryFile) },
  sourceCatalog: { file: rel(catalogFile), sha256: hash(catalogFile), generatedAtUtc: catalog.generatedAtUtc },
  meaning: 'Literal public-line navigation and original identities from the historical inventory. Not a complete Java API parse, method coverage audit, acceptance decision or verified Yarn-to-original mapping.',
  counts: { inventory: routes.length, withPortableSource: routes.filter(r => r.sourceDirectory).length, evidenceOnly: routes.filter(r => !r.sourceDirectory).length },
  routes, currentHookNavigation: hooks,
};
fs.writeFileSync(path.join(__dirname, 'module-routes.json'), JSON.stringify(result, null, 2) + '\n');
let md = '# Маршруты исходников всех 92 ID\n\nСгенерировано `capture-routes.cjs`. Это указатель исходников, не новый акт приёмки. Статус portable взят из [SOURCE-CATALOG.json](../SOURCE-CATALOG.json); исторический `VERIFIED` относится к исходному source unit. Yarn hooks перечислены отдельно в [MIXIN-MAP.md](../MIXIN-MAP.md). Полные точные originalOwner/mappedOwner, SHA-256, публичные строки и текущие callback-строки — [module-routes.json](module-routes.json). По каждому ID есть [развёрнутая карточка](MODULE-DETAILS-RU.md).\n\n';
md += '| ID | Исторический source status | Portable status из каталога | Portable entry / source authority | Точная игровая привязка |\n| --- | --- | --- | --- | --- |\n';
for (const r of routes) {
  const readme = r.documents.find(d => d.file.endsWith('/README.md'));
  const link = readme ? `[README](${slash(path.relative(__dirname, path.resolve(root, readme.file)))})` : 'Нет README';
  const source = r.portableEntry ? `[${path.basename(r.portableEntry)}](${slash(path.relative(__dirname, path.resolve(root, r.portableEntry)))})` : r.sourceDirectory ? `[src](${slash(path.relative(__dirname, path.resolve(root, r.sourceDirectory)))})` : '**evidence-only: native owner не установлен**';
  md += `| \`${r.id}\` | \`${r.historicalSourceStatus}\` | \`${r.portableStatus}\` | ${source}; ${link} | По MIXIN-MAP; вне явной строки **не установлена** |\n`;
}
fs.writeFileSync(path.join(__dirname, 'MODULE-ROUTES-RU.md'), md);
let details = '# Подключение по каждому ID\n\nСгенерировано из текущих Java и SOURCE-CATALOG.json. Перечни public-строк служат навигацией; вложенные классы и тела на той же строке могут присутствовать. Это не полный Java parser и не доказательство owner-to-Yarn equivalence. Пути исходников ведут в portable authority; импорт в src/main/java сохраняет тот же namespace. Публичные строки с source line, SHA-256 каждого файла и кандидаты native interfaces полностью сохранены в module-routes.json.\n\n';
const linkFromGuide = file => slash(path.relative(__dirname, path.resolve(root, file)));
const catalogLink = file => slash(path.relative(__dirname, path.resolve(root, '..', file)));
const rebaseExcerpt = (text, source) => text.replace(/\[([^\]]*)\]\(([^)]+)\)/g, (whole, label, target) => {
  if (/^(https?:|mailto:)/.test(target)) return whole;
  const [file, anchor] = target.split('#');
  const absolute = path.resolve(path.dirname(path.resolve(root, '..', source)), file);
  if (!fs.existsSync(absolute)) return `${label} (историческая ссылка \`${target}\`; см. исходный документ)`;
  return `[${label}](${slash(path.relative(__dirname, absolute))}${anchor ? '#' + anchor : ''})`;
});
for (const r of routes.slice().sort((a, b) => a.id.localeCompare(b.id))) {
  const a = catalogById.get(r.id);
  details += `## ${r.id}\n\n`;
  details += `Исходный owner: \`${r.originalOwner || 'UNRESOLVED'}\`; mapped: \`${r.mappedOwner || 'UNRESOLVED'}\`. Исходный unit: \`${r.historicalSourceStatus}\`; portable: \`${r.portableStatus}\`. Fabric на момент каталога: \`${a.fabric.status}\`.\n\n`;
  const readme = a.portable.moduleReadme;
  if (readme) details += `Контракт и ограничения: [README](${catalogLink(typeof readme === 'string' ? readme : readme.path)}). `;
  if (r.portableEntry) details += `Основной класс: [${path.basename(r.portableEntry)}](${linkFromGuide(r.portableEntry)}). `;
  details += `Production Java: ${r.sourceFiles.length}; тестовые Java по каталогу: ${a.portable.testJavaSourceCount}.\n\n`;
  if (!r.sourceDirectory) details += '**Перенос реализации запрещено считать состоявшимся:** production Java отсутствует; сначала требуется установить owner/authority. UHC migration ищите в item-customizer, она не даёт отдельный UHC renderer.\n\n';
  else {
    const apis = r.publicDeclarationNavigation.filter(d => !/\b(class|interface|record|enum)\b/.test(d.text) && !/^\s*\*/.test(d.text));
    const chosen = apis.filter(d => d.file === r.portableEntry);
    const callbacks = apis.filter(d => /\b(render|draw|on[A-Z]|tick|update|load|save|settings|initialize|install|close|dispose|shutdown|stop|reset|clear|nativeOptions|registered)\w*\s*\(/.test(d.text));
    const navigation = [...new Map([...chosen, ...callbacks].map(d => [d.file + ':' + d.line, d])).values()];
    // Long modules (Skyblock/Rewind) remain exhaustive in JSON; markdown gives bounded navigation.
    const bounded = navigation.slice(0, 48);
    details += 'Вызывать только через реальные inputs/providers из контракта. Ниже буквальные публичные объявления, а не готовый порядок вызовов:\n\n';
    for (const d of bounded) details += `- [${path.basename(d.file)}:${d.line}](${linkFromGuide(d.file)}#L${d.line}): \`${d.text.replaceAll('`', "'").slice(0, 440)}${d.text.length > 440 ? ' …' : ''}\`\n`;
    if (navigation.length > bounded.length) details += `\nЕщё ${navigation.length - bounded.length} навигационных строк и все остальные public-строки — в JSON этого ID.\n`;
    details += '\n';
  }
  const fabricFiles = [...a.fabric.implementationFiles, ...a.fabric.hookFiles, ...a.fabric.settingsScreenFiles];
  if (fabricFiles.length) {
    details += 'Существующие Fabric owners/hooks/settings по каталогу (их equivalence portable не установлена):\n\n';
    for (const file of [...new Map(fabricFiles.map(f => [typeof f === 'string' ? f : f.path, f])).keys()]) details += `- [${file}](${catalogLink(file)})\n`;
    details += '\n';
  }
  details += 'Границы доказанного поведения:\n\n';
  for (const text of a.portable.sourceValidityLimits) details += `- ${text}\n`;
  const excerpts = a.portable.boundaryReadmeExcerpts.slice(0, 7);
  for (const b of excerpts) details += `- [Source boundary:${b.line}](${catalogLink(b.path)}#L${b.line}): ${rebaseExcerpt(b.text, b.path)}\n`;
  details += '\n';
  if (a.portable.adapterAndUnsupportedCallCandidates.length) {
    details += 'Первые interface/native/unsupported участки для реализации host-примитивов (полный список в JSON; exception может быть штатной проверкой аргумента):\n\n';
    for (const d of a.portable.adapterAndUnsupportedCallCandidates.slice(0, 8)) details += `- [${path.basename(d.path)}:${d.line}](${catalogLink(d.path)}#L${d.line}): \`${d.text.replaceAll('`', "'")}\`\n`;
    details += '\n';
  }
  details += 'Игровая привязка: существующие точные hooks и рекомендуемые общие шины разобраны в [MIXIN-MAP](../MIXIN-MAP.md). Если для этого ID там нет конкретного native consumer, **original-to-Yarn привязка не установлена**. Прежде чем подключать painter, восстановить event phase/cadence и ownership из README/evidence; общий HUD callback сам по себе их не доказывает.\n\n';
}
fs.writeFileSync(path.join(__dirname, 'MODULE-DETAILS-RU.md'), details.replace(/[\t ]+$/gm, ''));
console.log(JSON.stringify(result.counts));
