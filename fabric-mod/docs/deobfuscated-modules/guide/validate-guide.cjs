// Read-only checks for the documentation bundle. Does not compile, load game classes or promote acceptance.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const docs = path.resolve(__dirname, '..');
const errors = [];
let links = 0, hashes = 0, declarations = 0;
const read = file => fs.readFileSync(file, 'utf8');
const json = file => JSON.parse(read(path.join(__dirname, file)));
const hash = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
function check(condition, message) { if (!condition) errors.push(message); }
function input(item, key = 'file') {
  if (!item) return;
  const file = path.resolve(root, item[key]);
  check(fs.existsSync(file), `Missing captured input: ${item[key]}`);
  if (fs.existsSync(file) && item.sha256) { hashes++; check(hash(file) === item.sha256, `Snapshot drift: ${item[key]}`); }
}
const routes = json('module-routes.json'), yarn = json('yarn-targets.json'), integration = json('integration-snapshot.json');
input(routes.inventory); input(routes.sourceCatalog);
const catalog = JSON.parse(read(path.resolve(root, routes.sourceCatalog.file)));
const byId = new Map(catalog.modules.map(m => [m.moduleId, m]));
check(routes.routes.length === 92 && byId.size === 92, 'Expected full 92-ID inventory/catalog');
check(new Set(routes.routes.map(r => r.id)).size === 92, 'Duplicate route IDs');
check(routes.counts.withPortableSource === 89 && routes.counts.evidenceOnly === 3, 'Unexpected portable/evidence counts');
const details = read(path.join(__dirname, 'MODULE-DETAILS-RU.md'));
for (const r of routes.routes) {
  const a = byId.get(r.id);
  check(!!a && r.portableStatus === a.portable.status && r.historical83Member === a.portable.historical83Member, `Status drift: ${r.id}`);
  check(details.includes(`## ${r.id}\n`), `Missing detailed route: ${r.id}`);
  for (const item of [...r.sourceFiles, ...r.documents]) input(item);
  for (const d of r.publicDeclarationNavigation) {
    declarations++;
    check(read(path.resolve(root, d.file)).split(/\r?\n/)[d.line - 1]?.trim() === d.text, `Navigation drift: ${d.file}:${d.line}`);
  }
}
for (const item of yarn.jars) input(item, 'path');
input(yarn.mappings, 'path');
input(integration.fabricMod); input(integration.versionAuthority);
for (const item of [...integration.files, ...integration.configs, ...integration.imports, ...integration.buildInputs, ...(integration.webResources || [])]) input(item);
const metadataConfigs = integration.fabricMod.mixins.map(item => typeof item === 'string' ? item : item.config);
const registeredConfigs = integration.configs.filter(item => item.registeredInFabricMod);
check(new Set(metadataConfigs).size === metadataConfigs.length, 'Duplicate mixin config metadata entries');
check(registeredConfigs.length === integration.configs.length, 'Unregistered source mixin config');
for (const name of metadataConfigs) check(integration.configs.some(item => item.file === 'src/main/resources/' + name), `Missing mixin config: ${name}`);
let mixinClasses = 0;
for (const item of integration.configs) {
  check(item.config.refmap === 'renderhud.refmap.json', `Missing/wrong refmap declaration: ${item.file}`);
  check(item.config.package?.endsWith('.mixin'), `Mixin package is not isolated from runtime adapters: ${item.file}`);
  for (const side of ['mixins', 'client', 'server']) for (const name of item.config[side] || []) {
    mixinClasses++;
    const relative = (item.config.package + '.' + name).replaceAll('.', '/') + '.java';
    const source = ['src/client/java', 'src/main/java'].map(dir => path.join(root, dir, relative)).find(file => fs.existsSync(file));
    check(!!source, `Missing configured mixin source: ${item.config.package}.${name}`);
    if (source) {
      const text = read(source);
      const declaredPackage = /^package\s+([\w.]+)\s*;/m.exec(text)?.[1];
      check(declaredPackage === (item.config.package + '.' + name).split('.').slice(0, -1).join('.'), `Mixin source package/path mismatch: ${source}`);
      check(/@Mixin\b/.test(text), `Configured source has no @Mixin: ${source}`);
    }
  }
}
check(integration.configSummary.discovered === integration.configs.length && integration.configSummary.registered === registeredConfigs.length
  && integration.configSummary.metadataEntries === metadataConfigs.length && integration.configSummary.withRefmap === integration.configs.length
  && integration.configSummary.withIsolatedPackage === integration.configs.length
  && integration.configSummary.mixinClasses === mixinClasses, 'Mixin config summary drift');
const required = [
  ['client.render.GameRenderer', 'getFov(', '(Lnet/minecraft/client/render/Camera;FZ)F'],
  ['client.render.GameRenderer', 'tiltViewWhenHurt(', '(Lnet/minecraft/client/util/math/MatrixStack;F)V'],
  ['client.render.BackgroundRenderer', 'getFogColor(', '(Lnet/minecraft/client/render/Camera;FLnet/minecraft/client/world/ClientWorld;IF)Lorg/joml/Vector4f;'],
  ['client.gui.screen.ingame.HandledScreen', 'onMouseClick(', '(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V'],
  ['client.network.ClientPlayerInteractionManager', 'clickSlot(', '(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V'],
  ['client.gui.screen.pack.PackScreen', 'updatePackList(', '(Lnet/minecraft/client/gui/screen/pack/PackListWidget;Ljava/util/stream/Stream;)V'],
  ['client.Keyboard', 'onKey(', '(JIIII)V'], ['client.Mouse', 'onMouseButton(', '(JIII)V'],
  ['client.gui.Element', 'mouseScrolled(', '(DDDD)Z'],
];
for (const [owner, name, descriptor] of required) check(yarn.classes.find(c => c.owner === 'net.minecraft.' + owner)?.members.some(m => m.declaration.includes(name) && m.descriptor === descriptor), `Descriptor missing: ${owner}.${name}${descriptor}`);
const files = [path.join(docs, 'PORTING-GUIDE-RU.md'), path.join(docs, 'MIXIN-MAP.md'),
  ...fs.readdirSync(__dirname).filter(f => f.endsWith('.md')).map(f => path.join(__dirname, f))];
for (const file of files) {
  for (const match of read(file).matchAll(/\[[^\]\n]*\]\(([^)\n]+)\)/g)) {
    const target = match[1].replace(/^<|>$/g, '');
    if (/^(https?:|mailto:|#)/.test(target)) continue;
    links++;
    const [local, anchor] = target.split('#');
    const resolved = path.resolve(path.dirname(file), decodeURIComponent(local));
    check(fs.existsSync(resolved), `Broken link in ${path.basename(file)}: ${target}`);
    if (fs.existsSync(resolved) && /^L\d+$/.test(anchor || '') && fs.statSync(resolved).isFile())
      check(Number(anchor.slice(1)) <= read(resolved).split(/\r?\n/).length, `Line anchor outside file: ${target}`);
  }
}
console.log(JSON.stringify({ kind: 'GUIDE_STATIC_ONLY', modules: routes.routes.length, hashes, declarations, links, descriptorChecks: required.length,
  configs: integration.configs.length, registeredConfigs: registeredConfigs.length, refmapDeclarations: integration.configSummary.withRefmap,
  isolatedMixinPackages: integration.configSummary.withIsolatedPackage, mixinSources: mixinClasses, errors: errors.length }, null, 2));
if (errors.length) { console.error(errors.join('\n')); process.exitCode = 1; }
