// Static documentation capture. Does not invoke Gradle or load Minecraft classes.
// Run from fabric-mod: node docs/deobfuscated-modules/guide/capture-yarn.cjs
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const { spawnSync } = require('node:child_process');
const root = path.resolve(__dirname, '../../..');
const walk = dir => fs.existsSync(dir) ? fs.readdirSync(dir, { withFileTypes: true }).flatMap(e =>
  e.isDirectory() ? walk(path.join(dir, e.name)) : [path.join(dir, e.name)]) : [];
const hash = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const slash = value => value.replaceAll('\\', '/');
const jars = walk(path.join(root, '.gradle/loom-cache/minecraftMaven/net/minecraft'))
  .filter(file => file.endsWith('.jar') && file.includes('1.21.4+build.8-v2'));
if (jars.length !== 2) throw new Error(`Expected two local split named Minecraft jars, got ${jars.length}`);
const names = [
  'client.MinecraftClient', 'client.Mouse', 'client.Keyboard',
  'client.render.GameRenderer', 'client.render.BackgroundRenderer',
  'client.render.LightmapTextureManager', 'client.render.debug.DebugRenderer',
  'client.render.entity.EntityRenderDispatcher', 'client.render.WorldRenderer',
  'client.gui.hud.InGameHud', 'client.gui.hud.DebugHud',
  'client.network.ClientPlayNetworkHandler', 'client.network.ClientPlayerInteractionManager',
  'client.network.ClientPlayerEntity', 'client.world.ClientWorld$Properties', 'world.World',
  'client.gui.screen.ingame.HandledScreen', 'client.gui.screen.Screen', 'client.gui.Element',
  'client.gui.screen.pack.PackScreen', 'client.gui.screen.pack.ResourcePackOrganizer',
  'client.gui.screen.pack.ResourcePackOrganizer$Pack', 'client.gui.DrawContext',
  'screen.slot.Slot', 'screen.ScreenHandler', 'entity.player.PlayerInventory',
  'client.option.SimpleOption', 'entity.LivingEntity', 'client.render.RenderTickCounter',
  'client.util.Window', 'client.option.KeyBinding', 'client.util.InputUtil',
  'client.gui.widget.TextFieldWidget',
  'client.gui.hud.BossBarHud', 'client.gui.hud.ClientBossBar', 'entity.boss.BossBar',
  'client.gui.hud.PlayerListHud', 'client.network.PlayerListEntry',
  'client.render.entity.EntityRenderer', 'client.render.entity.state.EntityRenderState',
  'client.render.entity.LivingEntityRenderer', 'client.render.entity.PlayerEntityRenderer',
  'scoreboard.Scoreboard', 'scoreboard.ScoreboardObjective', 'scoreboard.ScoreboardEntry',
  'scoreboard.ScoreboardDisplaySlot', 'scoreboard.Team', 'scoreboard.ScoreHolder',
  'scoreboard.number.NumberFormat', 'scoreboard.number.StyledNumberFormat',
  'client.font.TextRenderer', 'text.Text', 'text.MutableText', 'text.Style',
  'entity.Entity', 'entity.player.PlayerEntity', 'client.network.AbstractClientPlayerEntity',
  'client.gui.PlayerSkinDrawer', 'client.texture.GuiAtlasManager', 'client.texture.Sprite',
  'text.PlainTextContent', 'text.TextColor', 'client.render.entity.state.PlayerEntityRenderState',
].map(name => 'net.minecraft.' + name);
const classes = [];
let raw = '';
for (const owner of names) {
  const args = ['-p', '-s', '-classpath', jars.join(path.delimiter), owner];
  const result = spawnSync(process.env.GUIDE_JAVAP || 'javap', args, { encoding: 'utf8', maxBuffer: 32 * 1024 * 1024 });
  if (result.status !== 0) throw new Error(`${owner}: ${result.stderr || result.error}`);
  const startLine = raw.split('\n').length;
  raw += `// OWNER ${owner}\n${result.stdout.replaceAll('\r\n', '\n')}\n`;
  const members = [];
  const lines = result.stdout.split(/\r?\n/);
  for (let i = 0; i < lines.length - 1; i++) {
    const match = /^\s+descriptor: (.+)$/.exec(lines[i + 1]);
    if (match) members.push({ declaration: lines[i].trim(), descriptor: match[1], rawLine: startLine + i + 1 });
  }
  classes.push({ owner, members });
}
const mapping = path.join(root, '.gradle-user/caches/fabric-loom/1.21.4/net.fabricmc.yarn.1_21_4.1.21.4+build.8-v2/mappings.tiny');
const receipt = {
  schemaVersion: 1, kind: 'STATIC_NAMED_CLASS_DECLARATIONS_ONLY',
  minecraft: '1.21.4', yarn: '1.21.4+build.8',
  command: 'javap -p -s -classpath <two local split named jars> <owner>',
  javaTool: spawnSync(process.env.GUIDE_JAVAP || 'javap', ['-version'], { encoding: 'utf8' }).stdout.trim(),
  meaning: 'Proves local class member presence and descriptors. Does not prove an injection applies, callback cadence, source equivalence or runtime/pixel parity.',
  jars: jars.map(file => ({ path: slash(path.relative(root, file)), sha256: hash(file) })),
  mappings: fs.existsSync(mapping) ? { path: slash(path.relative(root, mapping)), sha256: hash(mapping), firstLine: fs.readFileSync(mapping, 'utf8').split(/\r?\n/)[0] } : null,
  classes,
};
fs.writeFileSync(path.join(__dirname, 'yarn-1.21.4.javap.txt'), raw);
fs.writeFileSync(path.join(__dirname, 'yarn-targets.json'), JSON.stringify(receipt, null, 2) + '\n');
const bytecodeOwners = ['client.render.LightmapTextureManager', 'client.render.GameRenderer',
  'client.Mouse', 'client.gui.hud.InGameHud', 'client.gui.screen.ingame.HandledScreen',
  'client.render.entity.EntityRenderDispatcher', 'client.gui.screen.pack.PackScreen',
  'client.gui.hud.BossBarHud', 'client.gui.hud.PlayerListHud', 'client.render.entity.EntityRenderer',
  'client.render.entity.LivingEntityRenderer', 'client.render.entity.PlayerEntityRenderer'].map(name => 'net.minecraft.' + name);
let bytecode = '';
for (const owner of bytecodeOwners) {
  const result = spawnSync(process.env.GUIDE_JAVAP || 'javap', ['-p', '-c', '-s', '-classpath', jars.join(path.delimiter), owner],
    { encoding: 'utf8', maxBuffer: 64 * 1024 * 1024 });
  if (result.status !== 0) throw new Error(`${owner}: ${result.stderr || result.error}`);
  bytecode += `// OWNER ${owner}\n${result.stdout.replaceAll('\r\n', '\n')}\n`;
}
fs.writeFileSync(path.join(__dirname, 'yarn-invocations.javap.txt'), bytecode);
console.log(`Captured ${classes.length} classes / ${classes.reduce((n, c) => n + c.members.length, 0)} member declarations. Static only.`);
