// Read-only source/JVM-boundary audit; does not compile, run Minecraft, or imply mixin application.
const fs = require('node:fs');
const path = require('node:path');
const root = path.resolve(__dirname, '../../..');
const folder = path.join(root, 'src/client/java/dev/renderhud/deobfuscated/interfacehud');
const walk = dir => fs.readdirSync(dir, {withFileTypes: true}).flatMap(e => e.isDirectory() ? walk(path.join(dir, e.name)) : [path.join(dir, e.name)]);
const receipt = JSON.parse(fs.readFileSync(path.join(__dirname, 'yarn-targets.json'), 'utf8'));
const classes = new Map(receipt.classes.map(c => [c.owner, c.members]));
const errors = [], checked = {methods: 0, accessors: 0, invocations: 0, fields: 0, sites: 0};
const name = m => /([\w$]+)\([^;]*\)/.exec(m.declaration)?.[1];
const has = (owner, method, descriptor) => (classes.get(owner) || []).some(m => name(m) === method && (!descriptor || m.descriptor === descriptor));
for (const file of walk(path.join(folder, 'mixin')).filter(f => f.endsWith('.java'))) {
  const text = fs.readFileSync(file, 'utf8');
  const target = /@Mixin\((\w+)\.class\)/.exec(text)?.[1];
  const owner = target && new RegExp('import ([\\w.]+\\.' + target + ');').exec(text)?.[1];
  if (!owner || !classes.has(owner)) { errors.push(`Missing captured owner: ${file}`); continue; }
  for (const m of text.matchAll(/method = "([^"(]+)(\([^" ]+)?"/g)) {
    checked.methods++;
    if (!has(owner, m[1], m[2])) errors.push(`Missing method ${owner}.${m[1]}${m[2] || ''}`);
  }
  for (const m of text.matchAll(/@Accessor\("([^"]+)"\)/g)) {
    checked.accessors++;
    if (!(classes.get(owner) || []).some(member => new RegExp('\\b' + m[1] + ';$').test(member.declaration))) errors.push(`Missing accessor field ${owner}.${m[1]}`);
  }
  for (const m of text.matchAll(/target = "L([^;]+);([^"(:]+)(\([^" ]+|:[^" ]+)"/g)) {
    const owner = m[1].replaceAll('/', '.');
    if (m[3].startsWith(':')) {
      checked.fields++;
      if (!(classes.get(owner) || []).some(member => member.descriptor === m[3].slice(1) && new RegExp('\\b' + m[2] + ';$').test(member.declaration))) errors.push(`Missing field ${owner}.${m[2]}${m[3]}`);
    } else {
      checked.invocations++;
      if (!has(owner, m[2], m[3])) errors.push(`Missing invocation target ${owner}.${m[2]}${m[3]}`);
    }
  }
}
const bytecode = fs.readFileSync(path.join(__dirname, 'yarn-invocations.javap.txt'), 'utf8');
function block(owner, method) {
  const start = bytecode.indexOf('// OWNER ' + owner + '\n');
  const next = bytecode.indexOf('// OWNER ', start + 9);
  const text = bytecode.slice(start, next < 0 ? undefined : next);
  const lines = text.split('\n'); let active = false, result = [];
  for (const line of lines) {
    if (/^  (public|private|protected|static)/.test(line)) { if (active) break; active = line.includes(method); }
    if (active) result.push(line);
  }
  return result.join('\n');
}
for (const [owner, method, target, expected] of [
  ['net.minecraft.client.gui.hud.PlayerListHud', 'public void render(', 'DrawContext.fill:(IIIII)V', 4],
  ['net.minecraft.client.gui.hud.PlayerListHud', 'public void render(', 'PlayerSkinDrawer.draw:(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;IIIZZI)V', 1],
  ['net.minecraft.client.render.entity.EntityRenderer', 'renderLabelIfPresent(', 'TextRenderer.draw:(Lnet/minecraft/text/Text;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)I', 2],
  ['net.minecraft.client.gui.hud.InGameHud', 'renderPlayerList(', 'KeyBinding.isPressed:()Z', 1],
  ['net.minecraft.client.render.entity.PlayerEntityRenderer', 'renderLabelIfPresent(net.minecraft.client.render.entity.state.PlayerEntityRenderState', 'EntityRenderer.renderLabelIfPresent:', 2],
]) {
  checked.sites++;
  const count = block(owner, method).split(target).length - 1;
  if (count !== expected) errors.push(`${owner}.${method}: ${target}, expected ${expected}, saw ${count}`);
}
const config = JSON.parse(fs.readFileSync(path.join(root, 'src/main/resources/deobfuscated.interfacehud.mixins.json'), 'utf8'));
for (const mixin of config.client) if (!fs.existsSync(path.join(folder, 'mixin', mixin + '.java'))) errors.push(`Missing configured mixin ${mixin}`);
for (const bridge of ['BossbarBridge', 'ScoreboardBridge', 'TabBridge', 'TitlesBridge', 'NametagBridge', 'TierTaggerBridge']) {
  if (!fs.readFileSync(path.join(folder, 'InterfaceHudModules.java'), 'utf8').includes('new ' + bridge + '()')) errors.push(`Unregistered bridge ${bridge}`);
}
console.log(JSON.stringify({kind: 'INTERFACEHUD_STATIC_BOUNDARY_ONLY', files: walk(folder).filter(f => f.endsWith('.java')).length, mixins: config.client.length, ...checked, errors}, null, 2));
if (errors.length) process.exitCode = 1;
