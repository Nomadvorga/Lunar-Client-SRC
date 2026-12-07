// Captures current integration source without compiling it or loading client classes.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const slash = s => s.replaceAll('\\', '/');
const relative = file => slash(path.relative(root, file));
const hash = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const walk = file => !fs.existsSync(file) ? [] : fs.statSync(file).isFile() ? [file]
  : fs.readdirSync(file, { withFileTypes: true }).flatMap(e => walk(path.join(file, e.name)));
const modFile = path.join(root, 'src/main/resources/fabric.mod.json');
const mod = JSON.parse(fs.readFileSync(modFile, 'utf8'));
const expected = [
  'InventoryPackClient.java', 'InventoryPackRuntime.java', 'InventoryPackConfig.java', 'InventoryPackEnvironment.java',
  'inventory/InventoryMinecraftContext.java', 'inventory/InventoryHooks.java', 'inventory/InventorySearchScreen.java',
  'settings/InventoryPackSettingsScreen.java', 'settings/NativeInventorySettingsScreen.java',
  'pack/FabricPackOrganizerScreen.java', 'pack/VanillaPackOrganizerAdapter.java', 'render/InventoryPackHud.java',
];
const integrationRoot = path.join(root, 'src/client/java/dev/renderhud/inventorypack');
const files = ['src/client/java/dev/renderhud/inventorypack', 'src/client/java/dev/renderhud/deobfuscated',
  'src/main/java/dev/renderhud/deobfuscated',
  'src/client/java/dev/renderhud/client/HudEditorScreen.java', 'src/client/java/dev/renderhud/client/HudEditorElements.java',
  'src/client/java/dev/renderhud/client/RenderHudClient.java', 'src/client/java/dev/renderhud/client/LocalHudClientRuntime.java',
  'src/client/java/dev/renderhud/client/LunarModsScreen.java', 'src/client/java/dev/renderhud/client/LunarWidgetSettingsPage.java',
  'src/client/java/dev/renderhud/client/LunarSettingsEvidence.java', 'src/client/java/dev/renderhud/client/MenuController.java',
  'src/client/java/dev/renderhud/client/LunarGlobalSettingsPage.java', 'src/client/java/dev/renderhud/client/NativeGuiEvidence.java',
  'src/client/java/dev/renderhud/client/NativeHudEvidence.java', 'src/client/java/dev/renderhud/client/NativeSettingsValues.java',
  'src/client/java/dev/renderhud/client/NativeModuleSettingsPages.java', 'src/client/java/dev/renderhud/client/LunarWaypointScreenOpener.java',
  'src/client/java/dev/renderhud/client/LunarMenuScreen.java', 'src/client/java/dev/renderhud/client/MinecraftMenuHost.java',
  'src/client/java/dev/renderhud/client/WebModuleSettings.java', 'src/client/java/dev/renderhud/client/WebRestorationEvidence.java',
  'src/client/java/dev/renderhud/client/web', 'src/main/java/dev/renderhud/menu/MenuBridge.java',
   'src/main/java/dev/renderhud/menu/MenuPayloads.java', 'src/main/java/dev/renderhud/menu/HomeThemeCatalog.java',
   'src/main/java/dev/renderhud/menu/WebFrameColors.java',
  'src/main/java/dev/renderhud/menu/NativeModuleSettings.java', 'src/main/java/dev/renderhud/menu/NativeModuleSettingsLayout.java',
  'src/main/java/dev/renderhud/menu/ModBrowserLayout.java', 'src/main/java/dev/renderhud/menu/UiStateStore.java',
  'src/main/java/dev/renderhud/menu/ModBrowserMetadata.java', 'src/main/java/dev/renderhud/menu/ModBrowserPreferences.java',
  'src/main/java/dev/renderhud/menu/LunarGlobalSettingsCatalog.java', 'src/main/java/dev/renderhud/menu/LunarGlobalSettingsStore.java',
  'src/client/java/dev/renderhud/client/mixin']
  .flatMap(dir => walk(path.join(root, dir))).filter(file => file.endsWith('.java')).sort().map(file => {
    const text = fs.readFileSync(file, 'utf8');
    return { file: relative(file), sha256: hash(file), navigation: text.split(/\r?\n/).flatMap((line, i) =>
      /\bpublic\b|\b(register\(|@Inject|@Modify|@Redirect|@Wrap|@Accessor|@Invoker|@Mixin)/.test(line)
        ? [{ line: i + 1, text: line.trim() }] : []) };
  });
const configs = walk(path.join(root, 'src/main/resources')).filter(file => /mixins?\.json$/.test(file)).map(file => {
  const data = JSON.parse(fs.readFileSync(file, 'utf8'));
  const registered = (mod.mixins || []).some(item => (typeof item === 'string' ? item : item.config) === path.basename(file));
  return { file: relative(file), sha256: hash(file), registeredInFabricMod: registered, config: data };
});
const registeredNames = (mod.mixins || []).map(item => typeof item === 'string' ? item : item.config);
const configSummary = {
  discovered: configs.length, registered: configs.filter(item => item.registeredInFabricMod).length,
  metadataEntries: registeredNames.length,
  missingFromMetadata: configs.filter(item => !item.registeredInFabricMod).map(item => item.file),
  missingConfigFiles: registeredNames.filter(name => !configs.some(item => item.file === 'src/main/resources/' + name)),
  withRefmap: configs.filter(item => item.config.refmap === 'renderhud.refmap.json').length,
  withIsolatedPackage: configs.filter(item => item.config.package?.endsWith('.mixin')).length,
  mixinClasses: configs.reduce((count, item) => count + ['mixins', 'client', 'server'].reduce((n, side) => n + (item.config[side] || []).length, 0), 0),
};
const buildInputs = ['build.gradle', 'gradle.properties', 'tools/VerifyDistribution.java'].map(file => ({ file, sha256: hash(path.join(root, file)) }));
const webResources = [...walk(path.join(root, 'src/main/resources/assets/renderhud/web')),
  path.join(root, 'src/main/resources/assets/renderhud/sounds.json')].sort()
  .map(file => ({ file: relative(file), sha256: hash(file) }));
const versionAuthority = path.resolve(root, '../decompiled/genesis/versions.conf');
const versionText = fs.readFileSync(versionAuthority, 'utf8');
const versionMatch = /v1_21_4:\s*\$\{[^}]+\}\s*\{\s*ordinal:\s*(\d+)\s*major-version:\s*"([^"]+)"\s*exact-version:\s*"([^"]+)"/.exec(versionText);
const imports = walk(path.join(root, 'tools/inventory-pack/imports')).filter(file => file.endsWith('.json')).map(file => {
  const data = JSON.parse(fs.readFileSync(file, 'utf8'));
  return { file: relative(file), sha256: hash(file), delivery: data.delivery, modules: data.modules };
});
const result = {
  schemaVersion: 1, generatedAtUtc: new Date().toISOString(), kind: 'CURRENT_SOURCE_INTEGRATION_ONLY',
  meaning: 'Current source presence, registration and hashes only. This generator does not compile, verify artifacts, apply mixins or run the client. Root-reported validation status is recorded separately in VALIDATION-STATUS-RU.md; source acceptance is not promoted.',
  fabricMod: { file: relative(modFile), sha256: hash(modFile), entrypoints: mod.entrypoints, mixins: mod.mixins },
  expectedContractFiles: expected.map(name => ({ file: relative(path.join(integrationRoot, name)), exists: fs.existsSync(path.join(integrationRoot, name)) })),
  versionAuthority: { file: relative(versionAuthority), sha256: hash(versionAuthority),
    version: versionMatch && versionMatch[3], ordinal: versionMatch && Number(versionMatch[1]),
    sourceLine: versionMatch ? versionText.slice(0, versionMatch.index).split('\n').length : null },
  imports, configs, configSummary, buildInputs, webResources, files,
};
fs.writeFileSync(path.join(__dirname, 'integration-snapshot.json'), JSON.stringify(result, null, 2) + '\n');
let md = '# Текущий снимок интеграции\n\n';
md += `UTC: \`${result.generatedAtUtc}\`. Генератор: \`node docs/deobfuscated-modules/guide/capture-integration.cjs\` из fabric-mod. Генератор проверяет наличие исходников/config и снимает SHA-256; сам он не выполняет compilation/artifact/transform/runtime проверки. Результаты root и receipts конкретного artifact/runtime записаны отдельно в [статусе проверки](VALIDATION-STATUS-RU.md). Полный снимок — [JSON](integration-snapshot.json).\n\n`;
md += `Client entrypoints: ${mod.entrypoints.client.map(item => '\`' + item + '\`').join(', ')}.\n\n`;
md += `PreLaunch entrypoints: ${(mod.entrypoints.preLaunch || []).map(item => '\`' + item + '\`').join(', ') || 'нет'}. Их наличие и source hashes не устанавливают успешность desktop bootstrap.\n\n`;
md += `Mixin configs: **${configSummary.registered}/${configSummary.discovered} зарегистрированы**, metadata entries=${configSummary.metadataEntries}; **${configSummary.withRefmap}/${configSummary.discovered}** содержат \`renderhud.refmap.json\`; **${configSummary.withIsolatedPackage}/${configSummary.discovered}** используют отдельный \`*.mixin\` package; объявлено **${configSummary.mixinClasses} mixin-классов**. Наличие записи refmap не доказывает наличие/корректность remapped refmap в artifact.\n\n`;
md += '| Контрактный файл | Наличие в снимке |\n| --- | --- |\n';
for (const item of result.expectedContractFiles) md += `| \`${item.file}\` | ${item.exists ? 'есть; вызовы/сборку проверять отдельно' : '**ещё отсутствует**'} |\n`;
md += '\n| Mixin config | Зарегистрирован в fabric.mod.json | Isolated package | Refmap | Client count | Client mixins: физические source paths |\n| --- | --- | --- | --- | --- | --- |\n';
for (const item of configs) {
  const mixins = (item.config.client || []).map(name => {
    const source = ['src/client/java', 'src/main/java'].map(dir => `${dir}/${item.config.package.replaceAll('.', '/')}/${name.replaceAll('.', '/')}.java`)
      .find(file => fs.existsSync(path.join(root, file)));
    return source ? `[${name}](${slash(path.relative(__dirname, path.resolve(root, source)))})` : `\`${name}: MISSING\``;
  });
  md += `| [${path.basename(item.file)}](${slash(path.relative(__dirname, path.resolve(root, item.file)))}) | ${item.registeredInFabricMod} | \`${item.config.package || 'MISSING'}\` | \`${item.config.refmap || 'MISSING'}\` | ${(item.config.client || []).length} | ${mixins.join(', ')} |\n`;
}
md += '\nBuild inputs: текущие исходники проверяющего инструмента/настроек, без заявления об успешном artifact check.\n\n| Файл | SHA-256 |\n| --- | --- |\n';
for (const item of buildInputs) md += `| [${item.file}](${slash(path.relative(__dirname, path.resolve(root, item.file)))}) | \`${item.sha256}\` |\n`;
md += '\nWeb bridge adapters and local sound declarations (frozen runtime remains a separate artifact check):\n\n| Resource | SHA-256 |\n| --- | --- |\n';
for (const item of webResources) md += `| [${item.file}](${slash(path.relative(__dirname, path.resolve(root, item.file)))}) | \`${item.sha256}\` |\n`;
md += '\nИмпортированные ID в explicit manifests (наличие manifest ещё не означает свежий PASS verifier):\n\n';
for (const item of imports) md += `- \`${item.file}\`: ${item.modules.map(id => '\`' + id + '\`').join(', ')}\n`;
md += `\nSource version authority: \`${result.versionAuthority.file}\`, строка ${result.versionAuthority.sourceLine}: exact-version \`${result.versionAuthority.version}\`, ordinal \`${result.versionAuthority.ordinal}\`. Это доказывает запись конфигурации версии; остальные source version predicates требуют своих наблюдений.\n\n`;
md += '| Текущий native source | SHA-256 |\n| --- | --- |\n';
for (const file of files) md += `| [${file.file}](${slash(path.relative(__dirname, path.resolve(root, file.file)))}) | \`${file.sha256}\` |\n`;
fs.writeFileSync(path.join(__dirname, 'INTEGRATION-STATE-RU.md'), md);
console.log(JSON.stringify({ files: files.length, clientEntrypoints: mod.entrypoints.client,
  missing: result.expectedContractFiles.filter(item => !item.exists).map(item => item.file),
  configSummary, configs: configs.map(item => ({ file: item.file, registered: item.registeredInFabricMod, refmap: item.config.refmap, clientMixins: (item.config.client || []).length })),
  importedModuleCount: new Set(imports.flatMap(item => item.modules)).size, versionOrdinal: result.versionAuthority.ordinal }));
