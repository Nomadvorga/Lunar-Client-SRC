/* Static catalog only. Run from the repository root with Node.js; no builds or original execution. */
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../../..');
const output = path.resolve(__dirname, '..');
const slash = value => value.replaceAll('\\', '/');
const absolute = value => path.isAbsolute(value) ? value : path.join(root, value);
const exists = value => fs.existsSync(absolute(value));
const text = value => fs.readFileSync(absolute(value), 'utf8').replace(/^\uFEFF/, '');
const json = value => JSON.parse(text(value));
const hash = value => crypto.createHash('sha256').update(fs.readFileSync(absolute(value))).digest('hex');
const relative = value => slash(path.relative(root, absolute(value)));
function walk(value, extension) {
  if (!exists(value)) return [];
  return fs.readdirSync(absolute(value), {withFileTypes: true}).flatMap(entry => {
    const file = path.join(value, entry.name);
    return entry.isDirectory() ? walk(file, extension) : (!extension || entry.name.endsWith(extension) ? [relative(file)] : []);
  }).sort();
}
function file(value) {
  const p = relative(value);
  return {path: p, sha256: hash(p), bytes: fs.statSync(absolute(p)).size};
}
function csv(value) {
  const rows = []; let row = [], cell = '', quoted = false;
  const input = text(value);
  for (let i = 0; i < input.length; i++) {
    const c = input[i];
    if (c === '"' && quoted && input[i + 1] === '"') {cell += '"'; i++;}
    else if (c === '"') quoted = !quoted;
    else if (c === ',' && !quoted) {row.push(cell); cell = '';}
    else if (c === '\n' && !quoted) {row.push(cell.replace(/\r$/, '')); if (row.some(Boolean)) rows.push(row); row = []; cell = '';}
    else cell += c;
  }
  if (cell || row.length) {row.push(cell.replace(/\r$/, '')); rows.push(row);}
  return rows.slice(1).map(values => Object.fromEntries(rows[0].map((name, index) => [name, values[index] ?? ''])));
}
function linesMatching(value, pattern, limit = 12) {
  return text(value).split(/\r?\n/).flatMap((line, i) => pattern.test(line) ? [{line: i + 1, text: line.trim().slice(0, 500)}] : []).slice(0, limit);
}
const base = 'modules-deobf';
const integrationPath = `${base}/verification/batch-03-integration.json`;
const integration = json(integrationPath);
const priorPath = `${base}/verification/batches-01-02.json`;
const prior = json(priorPath);
const preflightPath = `${base}/verification/coordinator/preflight-83.json`;
const preflight = json(preflightPath);
const preflightBuildPath = `${base}/${preflight.buildResult}`;
const preflightBuild = json(preflightBuildPath);
const preflightSources = new Map(preflightBuild.sourceHashes.map(row => [`${base}/${row.path}`, row.sha256]));
const exportPath = `${base}/build/inventory-pack-deliveries/20261206-115940-06372359/result.json`;
const delivery = json(exportPath);
const exportSources = `${base}/build/inventory-pack-deliveries/20261206-115940-06372359/sources`;
const inventory = csv(`${base}/inventory/modules.csv`);
const accepted = new Set(preflightBuild.modules);
const priorIds = new Set(prior.modules.map(row => row.moduleId));
const batch1 = new Set(json(`${base}/inventory/batch-01.json`).groups.flat());
const batch2 = new Set(json(`${base}/inventory/batch-02.json`).groups.flat());
const sourceRoots = [`${base}/reference/batch-01/sources`, `${base}/reference/batch-02/sources`, `${base}/reference/batch-03/sources`];
const referenceJava = sourceRoots.flatMap(dir => walk(dir, '.java'));
const fabricMain = 'fabric-mod/src/main/java/dev/renderhud';
const fabricClient = 'fabric-mod/src/client/java/dev/renderhud';
const fabricJava = [...walk(fabricMain, '.java'), ...walk(fabricClient, '.java')];
const fabricTests = walk('fabric-mod/src/test/java/dev/renderhud', '.java');
const main = name => `${fabricMain}/${name}.java`;
const client = name => `${fabricClient}/${name}.java`;
const runtime = client('client/RenderHudClient');
const pages = client('client/NativeModuleSettingsPages');
const nativeScreen = client('client/LocalHudSettingsScreen');
const genericHud = [main('core/LocalHudModule'), main('core/LocalHudSettings'), main('core/LocalHudRenderData'), main('core/LocalHudLayout'), main('core/LocalHudPainter'), main('core/LocalHudState'), main('core/LocalHudStateConfigStore'), client('client/LocalHudClientRuntime'), client('client/MinecraftHudModuleRenderer')];
const simpleHudIds = new Set(['clock', 'memory', 'day-counter', 'playtime', 'cps', 'combo', 'reach-display', 'server-address', 'ping']);
const dedicated = {
  fps: ['FpsHud', 'HudSettings', 'HudConfigStore'],
  coordinates: ['Coordinates'], armorstatus: ['ArmorStatus'], 'direction-hud': ['DirectionHud'], 'f3-display': ['F3Display'],
  'time-changer': ['TimeChanger'], zoom: ['Zoom'], lighting: ['Lighting', 'ClientLighting'],
  crosshair: ['Crosshair'], 'chunk-borders': ['ChunkBorders'], cooldowns: ['Cooldown', 'ApolloCooldown'], hitbox: ['Hitbox'],
  'hurt-cam': ['HurtCam'], 'damage-tint': ['DamageTint']
};
const contractOnly = new Set(['nick-hider', 'toggle-sneak', 'weather-changer']);
const stems = {'nick-hider': ['NickHider'], 'toggle-sneak': ['ToggleSneak'], 'weather-changer': ['WeatherChanger'], freelook: ['Freelook']};
const extraStems = {cps: ['CpsTracker'], combo: ['ComboTracker'], ping: ['Ping'], 'reach-display': ['ReachTracker']};
const sharedHook = {
  fps: ['client/RenderHudClient'], coordinates: ['client/RenderHudClient'], armorstatus: ['client/RenderHudClient'],
  'direction-hud': ['client/RenderHudClient'], 'f3-display': ['client/mixin/F3DisplayDebugHudMixin'],
  cps: ['client/mixin/LocalHudMouseMixin'], combo: ['client/mixin/LocalHudDamageMixin', 'client/LocalHudClientRuntime'],
  'reach-display': ['client/mixin/LocalHudDamageMixin', 'client/LocalHudClientRuntime'],
  'server-address': ['client/LocalHudClientRuntime'], ping: ['client/LocalHudClientRuntime'],
  'time-changer': ['client/mixin/TimeChangerWorldMixin', 'client/mixin/TimeChangerHorizonMixin', 'client/mixin/TimeChangerFogMixin'],
  zoom: ['client/mixin/ZoomMouseMixin', 'client/mixin/ZoomGameRendererMixin'], lighting: ['client/mixin/LightingLightmapMixin'],
  crosshair: ['client/mixin/CrosshairInGameHudMixin'], 'chunk-borders': ['client/mixin/ChunkBordersDebugRendererMixin'],
  hitbox: ['client/mixin/HitboxEntityRenderDispatcherMixin'], 'hurt-cam': ['client/mixin/HurtCamGameRendererMixin'],
  'damage-tint': ['client/mixin/DamageTintInGameHudMixin']
};
const escapeRE = value => value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
function matchingStems(files, names) {
  return files.filter(p => names.some(name => path.basename(p).startsWith(name)));
}
const modules = inventory.map(row => {
  const id = row.moduleId;
  const dir = `${base}/modules/${id}`;
  const mainSources = walk(`${dir}/src/main/java`, '.java');
  const testSources = walk(`${dir}/src/test/java`, '.java');
  const readable = `${dir}/README.md`;
  const readme = exists(readable) ? text(readable) : '';
  const gapsPath = `${dir}/LOCAL-GAPS.json`;
  const gaps = exists(gapsPath) ? json(gapsPath) : null;
  const group = integration.groups.find(group => group.modules.includes(id));
  const sourceStatus = !row.mappedOwner ? 'UNRESOLVED_OWNER_EVIDENCE_ONLY'
    : accepted.has(id) ? 'READABLE_IMPLEMENTATION_HISTORICALLY_AUDITED'
    : id === 'inventory-mod' ? 'QUALIFIED_CONCRETE_SOURCE_POLICY_ACCEPTED'
    : id === 'pack-organizer' ? 'BOUNDED_FIXED_GRAPH_SOURCE_POLICY_ACCEPTED'
    : id === 'replaymod' ? 'SCOPED_READABLE_WRAPPER_EXTERNAL_ENGINE_REQUIRED'
    : id === 'mumble-link' ? 'SCOPED_READABLE_JAVA_POLICY_JNI_REQUIRED'
    : 'PARTIAL_READABLE_IMPLEMENTATION_LOCAL_WORK_REMAINS';
  const acceptancePaths = [];
  if (priorIds.has(id)) acceptancePaths.push(priorPath);
  if (group?.coordinatorAudit) acceptancePaths.push(`${base}/${group.coordinatorAudit}`);
  if (group?.durableReceipt) acceptancePaths.push(`${base}/${group.durableReceipt}`);
  if (id === 'inventory-mod') acceptancePaths.push(`${base}/${integration.currentInventoryQualifiedPolicy.acceptance}`, exportPath);
  if (id === 'pack-organizer') acceptancePaths.push(`${base}/${integration.boundedPackConcreteSourceOwnedAcceptance}`, exportPath);
  if (id === 'skyblock') acceptancePaths.push(`${base}/${integration.parallelScopedSnapshotsPendingIntegratedAcceptance.skyblockOwner}`, `${base}/${integration.partialSkyblockDeliveryReview}`);
  if (id === 'rewind') acceptancePaths.push(`${base}/${integration.partialRewindIntegratedIndependentAudit}`);
  if (id === 'replaymod' || id === 'mumble-link') acceptancePaths.push(`${base}/${integration.partialRewindDeliveryReview}`, `${dir}/verification/delivery.json`);
  if (!row.mappedOwner) acceptancePaths.push(`${base}/verification/unmatched-resolution.json`, `${dir}/resolution.json`);
  const sourceRecords = mainSources.map(p => {
    const recorded = file(p);
    const historical = preflightSources.get(p);
    const frozenPath = `${exportSources}/${p.slice(base.length + 1)}`;
    return {...recorded, lines: text(p).split(/\r?\n/).length,
      topLevelTypeCandidates: [...text(p).matchAll(/\b(?:public\s+)?(?:final\s+|abstract\s+|sealed\s+)?(?:class|interface|enum|record)\s+([A-Za-z_$][\w$]*)/g)].map(match => match[1]),
      historicalPreflightSha256: historical ?? null,
      matchesHistoricalPreflight: historical ? historical === recorded.sha256 : null,
      qualifiedFrozenExport: exists(frozenPath) ? {...file(frozenPath), matchesCurrent: hash(frozenPath) === recorded.sha256} : null};
  });
  const mappedSuffix = row.mappedOwner ? `${row.mappedOwner}.java` : null;
  const localOriginal = mappedSuffix ? [...referenceJava.filter(p => p.endsWith(mappedSuffix)), ...walk(`${dir}/evidence/source`, '.java').filter(p => p.endsWith(mappedSuffix)), ...walk(`${dir}/evidence/reference/source`, '.java').filter(p => p.endsWith(mappedSuffix))] : [];
  const originalExternal = row.sourceFile && exists(row.sourceFile) ? {path: row.sourceFile, sha256: hash(row.sourceFile), matchesInventory: hash(row.sourceFile) === row.sourceSha256} : null;
  const explicitNames = dedicated[id] || stems[id] || extraStems[id] || [];
  let implementation = matchingStems(fabricJava, explicitNames);
  if (simpleHudIds.has(id)) implementation.push(...genericHud);
  if (id === 'fps') implementation.push(main('core/HudCanvas'), client('client/MinecraftHudCanvas'));
  implementation = [...new Set(implementation)].filter(exists).sort();
  const runtimeStatus = dedicated[id] || simpleHudIds.has(id) ? 'EXISTING_FABRIC_RUNTIME_SOURCE_PRESENT_ACCURACY_UNRECONCILED'
    : id === 'freelook' ? 'JAVA_POLICY_PRESENT_GAME_HOOKS_MISSING'
    : contractOnly.has(id) ? 'OPTION_CONFIG_CONTRACT_ONLY_NO_GAME_POLICY'
    : 'NO_EXISTING_FABRIC_IMPLEMENTATION_IDENTIFIED';
  const hasRuntime = runtimeStatus.startsWith('EXISTING_');
  const hooks = [...new Set([...(sharedHook[id] || []).map(client), ...(hasRuntime ? [runtime] : [])])].filter(exists);
  const screenFiles = hasRuntime ? [...new Set([client('client/LunarModsScreen'), pages,
    ...(simpleHudIds.has(id) ? [nativeScreen] : []),
    ...(id === 'fps' ? [main('menu/NativeFpsSettings'), main('menu/NativeFpsSettingsLayout'), main('menu/FpsSettingsModel')] : []),
    ...implementation.filter(p => p.endsWith('SettingsScreen.java'))])].filter(exists) : [];
  if (id === 'hurt-cam' || id === 'damage-tint') screenFiles.push(client('client/SimpleModules'));
  const testNames = [...explicitNames];
  if (id === 'fps') testNames.push('NativeFps');
  if (simpleHudIds.has(id)) testNames.push('LocalHud', 'CombatHud');
  const testFiles = matchingStems(fabricTests, testNames);
  const screenshots = id === 'fps' ? walk('fabric-mod/docs/evidence', '.png').filter(p => p.endsWith('/04-fps-settings.png')).map(file) : [];
  const importMatches = sourceRecords.map(record => {
    const suffix = record.path.split('/src/main/java/')[1];
    const target = `fabric-mod/src/main/java/${suffix}`;
    return exists(target) ? {...file(target), sourcePath: record.path, matchesPortable: hash(target) === record.sha256} : null;
  }).filter(Boolean);
  const concurrentBridgeRoots = id === 'inventory-mod' ? [
    'fabric-mod/src/client/java/dev/renderhud/inventorypack/render',
    'fabric-mod/src/client/java/dev/renderhud/inventorypack/inventory',
    'fabric-mod/src/client/java/dev/renderhud/inventorypack/settings'
  ] : id === 'pack-organizer' ? ['fabric-mod/src/client/java/dev/renderhud/inventorypack/pack'] : [];
  const concurrentBridgeFiles = concurrentBridgeRoots.flatMap(dir => walk(dir, '.java'));
  if (concurrentBridgeRoots.length) concurrentBridgeFiles.push(...walk('fabric-mod/src/client/java/dev/renderhud/inventorypack', '.java').filter(p => !p.slice('fabric-mod/src/client/java/dev/renderhud/inventorypack/'.length).includes('/')));
  const optionContract = `${fabricMain}/menu/SourceDerivedModuleCatalog.java`;
  const marker = new RegExp(`"${escapeRE(id === 'armorstatus' ? 'armor-status' : id)}"|${(explicitNames.length ? explicitNames : [id.replaceAll('-', '_')]).map(escapeRE).join('|')}`, 'i');
  const entrypointEvidence = hasRuntime ? linesMatching(runtime, marker, 15) : [];
  const limitations = [];
  if (row.unitStatus === 'MISMATCH') limitations.push(`Original primary source remains MISMATCH (${row.mismatchReason}); portable build does not repair its historical ledger status.`);
  if (row.comparisonAllowances) limitations.push(`Original VERIFIED comparison, where applicable, uses allowances: ${row.comparisonAllowances}.`);
  if (accepted.has(id)) limitations.push('Historical portable acceptance is bounded by its module README and native boundaries; current hashes are compared separately to the historical build.');
  if (gaps) limitations.push(gaps.meaning || gaps.scope || gaps.localImplementationScope || 'See linked LOCAL-GAPS.json.');
  if (id === 'replaymod') limitations.push('Lunar settings/control/recording-indicator wrapper only; external ReplayMod engine is absent.');
  if (id === 'mumble-link') limitations.push('Java lifecycle/JSON/vector/load policy only; JNI init/update, native layout and shared-memory interoperability are not supplied.');
  if (!row.mappedOwner) limitations.push('Apollo schema/investigation evidence only; no independently established native implementation owner or portable runtime class.');
  limitations.push('Fabric source presence, setting declarations, method counts and hashes do not establish semantic completion or original runtime/pixel parity.');
  const boundaryCandidates = readme.split(/\r?\n/).flatMap((line, i) => /remain|required|missing|boundary|not (?:implemented|claim|establish)|adapter|external|unsupported/i.test(line) ? [{path: readable, line: i + 1, text: line.trim().slice(0, 700)}] : []).filter(x => x.text && !x.text.startsWith('```')).slice(0, 18);
  const interfaceCandidates = mainSources.flatMap(p => linesMatching(p, /\b(?:public\s+)?interface\s+|throw new UnsupportedOperationException|throw new IllegalStateException\(".*(?:missing|native|unsupported|engine)/i, 20).map(hit => ({path: p, ...hit})));
  const explicitUnsupported = mainSources.flatMap(p => linesMatching(p, /throw new UnsupportedOperationException/, 1000).map(hit => ({path: p, ...hit})));
  return {
    moduleId: id, fabricBrowserId: id === 'armorstatus' ? 'armor-status' : id,
    batch: batch1.has(id) ? '01' : batch2.has(id) ? '02' : '03',
    original: {identityStatus: row.identityStatus, owner: row.originalOwner || null, mappedOwner: row.mappedOwner || null,
      unitStatus: row.unitStatus || null, mismatchReason: row.mismatchReason || null, comparisonAllowances: row.comparisonAllowances.split(',').filter(Boolean),
      inventorySourcePath: row.sourceFile || null, inventorySourceSha256: row.sourceSha256 || null,
      inventorySourceExistsRecorded: row.sourceExists, currentExternalSource: originalExternal,
      localPrimaryReferenceCopies: localOriginal.map(p => ({...file(p), matchesInventory: hash(p) === row.sourceSha256})),
      constructorOffsets: row.constructorOffsets, apolloOptionDeclarations: Number(row.apolloOptionDeclarations || 0), historicalPortStatus: row.portStatus, historicalVisualParity: row.visualParity},
    portable: {status: sourceStatus, historical83Member: accepted.has(id), productionJavaSourceCount: mainSources.length, productionJavaSources: sourceRecords,
      testJavaSourceCount: testSources.length, testJavaSources: testSources.map(file),
      moduleReadme: exists(readable) ? file(readable) : null, localGaps: gaps ? {...file(gapsPath), declaration: gaps} : null,
      acceptanceEvidence: [...new Set(acceptancePaths)].map(p => exists(p) ? file(p) : {path: p, missing: true}),
      previousGroupStatus: group?.status || null,
      sourceValidityLimits: limitations, boundaryReadmeExcerpts: boundaryCandidates, adapterAndUnsupportedCallCandidates: interfaceCandidates},
    explicitUnsupportedSourceSites: {meaning: 'Fail-explicit guards/default adapters or unsupported operations; individual sites require context. This does not classify the whole module as a placeholder.', sites: explicitUnsupported},
    fabric: {status: runtimeStatus, implementationFiles: implementation.map(file), settingsScreenFiles: screenFiles.map(file), hookFiles: hooks.map(file),
      entrypointEvidence: entrypointEvidence.map(hit => ({path: runtime, ...hit})),
      existingTestFiles: testFiles.map(file), historicalScreenshots: screenshots,
      screenshotScope: screenshots.length ? 'Historical native FPS settings/menu evidence only; not new portable integration or original comparison.' : 'No module-specific screenshot assigned by this static catalog.',
      optionDeclarationsOnly: ['lighting', 'crosshair', 'chunk-borders', 'cooldowns', 'hitbox'].includes(id) ? [file(optionContract)] : [],
      importedPortableSourceMatchesAtCapture: importMatches,
      concurrentBridgeSourcesAtCapture: [...new Set(concurrentBridgeFiles)].map(file),
      concurrentBridgeStatus: concurrentBridgeFiles.length ? 'SOURCE_IN_PROGRESS_UNCOMPILED_UNVERIFIED_BY_THIS_AUDIT' : 'NONE_AT_CAPTURE',
      portableIntegrationVerified: false, originalSemanticParityVerified: false, originalPixelParityVerified: false,
      remainingIntegration: !row.mappedOwner ? ['Resolve authoritative native owner or explicitly retain evidence-only unsupported status; do not synthesize a completed module.']
        : [hasRuntime ? 'Reconcile existing Fabric implementation against accepted portable source settings/state/render/lifecycle and persist actual source-derived policy.' : 'Connect portable policy to actual Minecraft 1.21.4 observations, lifecycle/input/event hooks and effect/render adapters.',
          ...(id === 'freelook' ? ['Existing camera policy needs Left Alt keybinding, perspective host and mouse/camera mixins.'] : []),
          ...(contractOnly.has(id) ? ['Replace option-only status with the accepted portable behavior and actual game consumer hooks.'] : []),
          ...(gaps ? ['Retain the exact LOCAL-GAPS declaration and close recoverable source-owned local work separately from native primitives.'] : []),
          'Expose accepted settings and persistence through a usable native screen, then validate real client scenarios and capture labeled screenshots.',
          'Read module-specific boundary excerpts and README before implementing external/native obligations.']}
  };
});
const count = (values, key) => Object.fromEntries([...new Set(values.map(key))].map(value => [value, values.filter(item => key(item) === value).length]));
const commonSources = ['api', 'core', 'render'].flatMap(dir => walk(`${base}/${dir}/src/main/java`, '.java')).map(p => {
  const h = preflightSources.get(p);
  return {...file(p), historicalPreflightSha256: h || null, matchesHistoricalPreflight: h ? h === hash(p) : null};
});
const catalog = {
  schemaVersion: 1, generatedAtUtc: new Date().toISOString(), generator: relative(__filename), pathBase: 'repository root; forward slashes except preserved external research paths',
  scope: 'All 92 inventoried Apollo IDs; current readable portable sources, recorded scoped acceptances and pre-existing Fabric counterparts. Static audit for Minecraft 1.21.4 integration.',
  captureLimit: 'Concurrent workers may change Fabric after capture. Rerun this generator for a fresh source snapshot; no build, game, original execution or acceptance promotion is performed.',
  statusVocabulary: {
    READABLE_IMPLEMENTATION_HISTORICALLY_AUDITED: 'Member of the recorded 83 portable preliminary set; not Fabric/runtime/pixel closure.',
    QUALIFIED_CONCRETE_SOURCE_POLICY_ACCEPTED: 'Inventory original constructed graph/typed host/symbolic JSON policy accepted; broad local/full/native/pixel completion false.',
    BOUNDED_FIXED_GRAPH_SOURCE_POLICY_ACCEPTED: 'Pack fixed childless/non-HUD/single-Boolean policy accepted; broad local/full/native/pixel completion false.',
    PARTIAL_READABLE_IMPLEMENTATION_LOCAL_WORK_REMAINS: 'Source and scoped receipts exist; recoverable local source work remains.',
    SCOPED_READABLE_WRAPPER_EXTERNAL_ENGINE_REQUIRED: 'Lunar ReplayMod wrapper and indicator only; recording/playback/export engine is an external obligation.',
    SCOPED_READABLE_JAVA_POLICY_JNI_REQUIRED: 'Mumble Java lifecycle/identity/vector policy; JNI and shared-memory implementation are absent.',
    UNRESOLVED_OWNER_EVIDENCE_ONLY: 'Investigation package without portable module production source.',
    EXISTING_FABRIC_RUNTIME_SOURCE_PRESENT_ACCURACY_UNRECONCILED: 'Concrete legacy runtime/settings/hooks identified; accepted portable equivalence has not been established by this audit.',
    JAVA_POLICY_PRESENT_GAME_HOOKS_MISSING: 'Legacy pure-Java policy exists without Minecraft dispatch wiring.',
    OPTION_CONFIG_CONTRACT_ONLY_NO_GAME_POLICY: 'Legacy option settings/config only; registry entries do not promote it.',
    NO_EXISTING_FABRIC_IMPLEMENTATION_IDENTIFIED: 'No concrete legacy Fabric implementation was identified; concurrent bridge imports are captured separately.'
  },
  inputs: [integrationPath, priorPath, preflightPath, preflightBuildPath, exportPath, `${base}/inventory/modules.csv`, `${base}/NATIVE-BOUNDARIES.md`].map(file),
  counts: {inventoryIds: modules.length, mappedOriginalOwners: modules.filter(m => m.original.mappedOwner).length,
    originalPrimaryUnitStatuses: count(modules, m => m.original.unitStatus || 'UNMATCHED'),
    readablePortableImplementationIds: modules.filter(m => m.portable.productionJavaSourceCount > 0).length,
    currentPortableProductionJavaSources: modules.reduce((sum, m) => sum + m.portable.productionJavaSourceCount, 0),
    historicalAccepted83: accepted.size, historicalAccepted83MissingCurrentSources: modules.filter(m => m.portable.historical83Member && !m.portable.productionJavaSourceCount).map(m => m.moduleId),
    historicalAcceptedCurrentProductionSources: modules.filter(m => m.portable.historical83Member).reduce((n, m) => n + m.portable.productionJavaSourceCount, 0),
    portableStatusCounts: count(modules, m => m.portable.status), fabricStatusCounts: count(modules, m => m.fabric.status),
    modulesWithExplicitUnsupportedOperationSites: modules.filter(m => m.explicitUnsupportedSourceSites.sites.length).map(m => m.moduleId),
    historicalAcceptedSourceHashDifferences: modules.filter(m => m.portable.historical83Member).flatMap(m => m.portable.productionJavaSources.filter(s => s.matchesHistoricalPreflight === false).map(s => s.path)),
    historicalAcceptedSourcesNotInPreflight: modules.filter(m => m.portable.historical83Member).flatMap(m => m.portable.productionJavaSources.filter(s => s.historicalPreflightSha256 === null).map(s => s.path)),
    sharedPreflightHashDifferences: commonSources.filter(s => s.matchesHistoricalPreflight === false).map(s => s.path),
    qualifiedInventoryPackExportDrift: modules.filter(m => ['inventory-mod', 'pack-organizer'].includes(m.moduleId)).flatMap(m => m.portable.productionJavaSources.filter(s => s.qualifiedFrozenExport?.matchesCurrent === false).map(s => s.path)),
    semanticCompletionCount: null, nativeParityCompletionCount: null, originalPixelParityCompletionCount: null},
  countingRules: ['89 is the number of mapped native owners, not an implementation or completeness count.', '83 is a recorded preliminary portable acceptance set with explicit native/readme boundaries; current hashes are independently listed.', 'Six mapped IDs outside that set retain scoped policy or partial delivery status. Inventory/Pack acceptance adds zero to the historical 83.', '92 includes three unresolved-owner evidence packages; they are not unsupported production placeholders.', 'Presence of Java, tests, settings, bindings, imported files or screenshots is not semantic completion.'],
  historicalCompatibility: {recordedAt: preflight.generatedAtUtc, modules: preflight.moduleCount, suites: preflight.testsPassed, mainSources: preflight.mainSourceCount, final89Build: preflight.final89Build, verificationRepeatedHere: false},
  qualifiedTwoModuleExport: {path: exportPath, modules: delivery.modules, status: delivery.status, checks: delivery.moduleChecks, acceptedDelta: delivery.acceptedDelta, nativeOrPixelParityClaimed: delivery.nativeOrPixelParityClaimed},
  sharedPortableSources: commonSources,
  sharedFabricNavigation: [runtime, main('menu/LocalModuleRegistry'), main('menu/SourceDerivedModuleCatalog'), client('client/MinecraftMenuHost'), pages, nativeScreen, 'fabric-mod/src/main/resources/fabric.mod.json'].filter(exists).map(file),
  sourcePolicyBoundaryReport: 'fabric-mod/docs/deobfuscated-modules/authority/ORIGINAL-AUTHORITY.md', modules
};
fs.mkdirSync(output, {recursive: true});
fs.writeFileSync(path.join(output, 'SOURCE-CATALOG.json'), JSON.stringify(catalog, null, 2) + '\n');
const portableNames = {
  READABLE_IMPLEMENTATION_HISTORICALLY_AUDITED: 'audited portable', QUALIFIED_CONCRETE_SOURCE_POLICY_ACCEPTED: 'qualified Inventory policy',
  BOUNDED_FIXED_GRAPH_SOURCE_POLICY_ACCEPTED: 'bounded Pack policy', PARTIAL_READABLE_IMPLEMENTATION_LOCAL_WORK_REMAINS: 'partial/local gaps',
  SCOPED_READABLE_WRAPPER_EXTERNAL_ENGINE_REQUIRED: 'wrapper; external engine', SCOPED_READABLE_JAVA_POLICY_JNI_REQUIRED: 'Java policy; JNI absent',
  UNRESOLVED_OWNER_EVIDENCE_ONLY: 'evidence only'
};
const fabricNames = {
  EXISTING_FABRIC_RUNTIME_SOURCE_PRESENT_ACCURACY_UNRECONCILED: 'runtime source; reconcile', JAVA_POLICY_PRESENT_GAME_HOOKS_MISSING: 'Java policy; wire game',
  OPTION_CONFIG_CONTRACT_ONLY_NO_GAME_POLICY: 'options/config only', NO_EXISTING_FABRIC_IMPLEMENTATION_IDENTIFIED: 'none identified'
};
const report = [
  '# Readable module source catalog', '',
  `Static capture: ${catalog.generatedAtUtc}. Paths in the JSON are relative to the repository root. This report records source/evidence and integration obligations; it does not promote historical acceptance or assert semantic/native/pixel parity.`, '',
  `There are **${catalog.counts.inventoryIds} inventory IDs**, **${catalog.counts.mappedOriginalOwners} mapped original owners**, and **${catalog.counts.readablePortableImplementationIds} IDs with production portable Java** (${catalog.counts.currentPortableProductionJavaSources} module Java files). **83** IDs belong to the historical audited portable set: 60 from batches 01/02 plus 23 from batch 03. **89** is the owner-mapping count. Neither number is Fabric completion.`, '',
  '`inventory-mod` has qualified original-graph source-policy acceptance (3,924 checks); `pack-organizer` has bounded fixed-graph policy acceptance (768,321 checks). Both retain broad whole-feature/native/pixel limits and add zero to 83. `skyblock` and `rewind` retain recoverable local work. `replaymod` supplies a wrapper around an external engine; `mumble-link` supplies Java policy without JNI/shared-memory implementation. `neu`, `sba` and `uhc-overlay` are evidence packages without module production Java.', '',
  `Historical 83 module-source hash differences at capture: **${catalog.counts.historicalAcceptedSourceHashDifferences.length}** across ${catalog.counts.historicalAcceptedCurrentProductionSources} current module sources. Sources absent from that build: **${catalog.counts.historicalAcceptedSourcesNotInPreflight.length}**. Shared support differs in **${catalog.counts.sharedPreflightHashDifferences.length}** files from that older preliminary build. Qualified Inventory/Pack export module-source drift: **${catalog.counts.qualifiedInventoryPackExportDrift.length}**. See exact paths/hashes in JSON. The old build remains historical; this audit performs no new combined compilation.`, '',
  'Existing Fabric source has 23 concrete legacy runtimes identified, one unconnected Java policy (`freelook`), and three option/config-only modules (`nick-hider`, `toggle-sneak`, `weather-changer`). Their source files, settings screens, actual mixins/events and tests are mapped independently from portable acceptance. Existing browser IDs and registry entries alone are not implementation evidence. Portable `armorstatus` maps to Fabric `armor-status`.', '',
  'Concurrent Inventory/Pack bridge work is listed separately under `concurrentBridgeSourcesAtCapture` with hashes and an explicit unverified source status. It is not promoted to a legacy runtime or validated integration by its file presence. Re-run the generator after coordinated integration to refresh this snapshot.', '',
  'Primary original source statuses remain 80 VERIFIED and nine MISMATCH among the mapped owners. The latter are `chat`, `glint-colorizer`, `hypixel-mod`, `ping`, `radio`, `scoreboard`, `screenshot`, `shields`, `sound-changer`. Comparison allowances are preserved per module. Portable compilation/acceptance does not rewrite original ledger results.', '',
  'The [machine-readable catalog](SOURCE-CATALOG.json) includes every production/test source path and SHA-256, local primary reference copies, original owner and historical source status, receipt hashes, frozen Inventory/Pack export comparisons, exact existing Fabric files/hooks/screens, boundary excerpts, unsupported-call candidates and remaining integration. Candidate interface/unsupported-call lines are navigation aids rather than exhaustive semantic analysis. `explicitUnsupportedSourceSites` preserves fail-explicit guards/default adapters for per-site review; a guarded external dependency does not make an entire portable module a placeholder.', '',
  'The [early allocation findings](authority/EARLY-FINDINGS.md) list the eight audited Batch 03 groups. The [original authority audit](authority/ORIGINAL-AUTHORITY.md) explains the unknown floor-body and actual Pack consumer boundaries. Expanded user scope supersedes preserved Inventory-only historical prose.', '',
  '| Module ID | Original unit | Java files | Portable evidence | Existing Fabric |',
  '| --- | --- | ---: | --- | --- |',
  ...modules.map(m => `| [${m.moduleId}](../../../modules-deobf/modules/${m.moduleId}/README.md) | ${m.original.unitStatus || 'UNMATCHED'} | ${m.portable.productionJavaSourceCount} | ${portableNames[m.portable.status]} | ${m.fabric.concurrentBridgeSourcesAtCapture.length ? 'new bridge in progress; unverified' : fabricNames[m.fabric.status]} |`), '',
  'Reproduce the static snapshot from the repository root:', '',
  '```powershell', 'node fabric-mod/docs/deobfuscated-modules/authority/build-source-catalog.cjs', 'node fabric-mod/docs/deobfuscated-modules/authority/verify-source-catalog.cjs', '```', '',
  'The [static catalog validation](authority/CATALOG-VALIDATION.json) checks module coverage, linked file paths/hashes and report links. Concurrent Fabric edits are recorded as source drift without treating other workers’ work as a portable source failure.', '',
  'The generator writes SOURCE-CATALOG.json and SOURCE-CATALOG.md; the verifier writes authority/CATALOG-VALIDATION.json. Both read source/evidence without Gradle/client launch or original execution. Historical screenshot paths are assigned only where the evidence explicitly names that module (FPS settings); menu screenshots do not certify all cards or new portable integrations. Actual new screenshot capture and final compilation belong to the coordinating integration run.', ''
].join('\n');
fs.writeFileSync(path.join(output, 'SOURCE-CATALOG.md'), report);
console.log(JSON.stringify({catalog: relative(path.join(output, 'SOURCE-CATALOG.json')), counts: catalog.counts}, null, 2));
