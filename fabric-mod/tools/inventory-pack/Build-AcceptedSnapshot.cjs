// Read-only inspection of external sources; writes only owned snapshot/provenance files.
// This normalizes existing acceptance evidence. It does not execute or accept a module.
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const project = path.resolve(__dirname, '../..');
const repository = path.dirname(project);
const sourceRoot = path.join(repository, 'modules-deobf');
const hash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const json = bytes => JSON.parse(bytes.toString('utf8').replace(/^\uFEFF/, ''));
const encode = value => Buffer.from(JSON.stringify(value, null, 2) + '\n');
const selection = json(fs.readFileSync(path.join(__dirname, 'accepted-modules.json')));
const delivery = selection.delivery;
if (!/^[a-z0-9-]+$/.test(delivery)) throw Error('Invalid delivery ID');
const inputs = new Map(), files = new Map(), declarations = [];
function relative(file) {
  const result = path.relative(repository, path.resolve(file)).replaceAll('\\', '/');
  if (result.startsWith('../') || path.isAbsolute(result)) throw Error(`Input leaves repository: ${file}`);
  return result;
}
function readInput(file, expected) {
  const repoPath = relative(path.resolve(repository, file));
  const bytes = fs.readFileSync(path.join(repository, repoPath));
  const sha256 = hash(bytes);
  if (expected && expected !== sha256) throw Error(`Input SHA-256 mismatch: ${repoPath}`);
  const previous = inputs.get(repoPath);
  if (previous && previous.sha256 !== sha256) throw Error(`Input changed during capture: ${repoPath}`);
  inputs.set(repoPath, { path: repoPath, sha256 });
  return { bytes, value: /\.json$/i.test(repoPath) ? json(bytes) : null, pin: { path: repoPath, sha256 } };
}
const catalog = readInput(selection.catalog.path, selection.catalog.sha256).value;
const build = readInput(selection.build.path, selection.build.sha256).value;
if (build.mainCompile !== 'PASS' || build.testsFailed !== 0 || build.originalClassesExecuted !== false)
  throw Error('The source hash snapshot is not a passing portable build');
const buildHashes = new Map(build.sourceHashes.map(row => [row.path, row.sha256]));
function addFile(source, expected, kind, module) {
  if (!source || source.includes('\\') || source.split('/').some(p => !p || p === '.' || p === '..') || source.includes(':'))
    throw Error(`Unsafe source path: ${source}`);
  if (/\.(class|jar|zip|dll|exe|so|dylib)$/i.test(source)) throw Error(`Binary fixture forbidden: ${source}`);
  const bytes = fs.readFileSync(path.join(sourceRoot, source)), sha256 = hash(bytes);
  if (expected && expected !== sha256) throw Error(`Source differs from verified snapshot: ${source}`);
  const previous = files.get(source);
  if (previous && previous.sha256 !== sha256) throw Error(`Source changed during capture: ${source}`);
  // A compiled source/resource entry takes precedence over its inert fixture entry.
  if (!previous || previous.kind === 'fixture') files.set(source, { source, sha256, kind, module });
}
function pinReceipt(file, expected) {
  return readInput(relative(path.resolve(sourceRoot, file)), expected);
}
function auditMembership(audit, id) {
  if (audit.originalClassesExecuted === true) throw Error(`Original execution in audit for ${id}`);
  const row = (audit.modules || []).find(row => row === id || row.module === id || row.moduleId === id);
  if (!row) return false;
  if (row.portableSourceBuild === 'PASS') return audit.sourceHashesMatchBuild === true && audit.isolatedModuleCompilation === 'PASS';
  if (row.portableDelivery === 'AUDITED') return audit.result === 'PASS' && audit.selectedSuitesFailed === 0;
  if (row.sourceArchive === 'PASS') return audit.result === 'PASS' && audit.exactThreeTestsFailed === 0;
  return row === id && audit.result === 'PASS' && audit.selectedSuitesFailed === 0 && audit.receiptAndArchiveHashes === 'PASS';
}
function walk(directory, visit) {
  if (!fs.existsSync(directory)) return;
  for (const entry of fs.readdirSync(directory, { withFileTypes: true }).sort((a, b) => a.name.localeCompare(b.name))) {
    if (entry.isSymbolicLink()) throw Error(`Symlink in source snapshot: ${entry.name}`);
    if (entry.isDirectory() && ['build', '.gradle', '.git'].includes(entry.name)) continue;
    const file = path.join(directory, entry.name);
    if (entry.isDirectory()) walk(file, visit);
    else if (entry.isFile()) visit(file);
  }
}
function addTextFixture(file, module) {
  const source = path.relative(sourceRoot, file).replaceAll('\\', '/');
  if (/\.(class|jar|zip|dll|exe|so|dylib)$/i.test(source)) return;
  const bytes = fs.readFileSync(file);
  // Test authorities are readable text. Accepted binary assets have their own exact resource list.
  if (bytes.includes(0)) return;
  try { new TextDecoder('utf-8', { fatal: true }).decode(bytes); } catch { return; }
  addFile(source, hash(bytes), 'fixture', module);
}
const suites = [];
for (const id of [...selection.modules, ...selection.scopedModules].sort()) {
  if (!/^[a-z0-9-]+$/.test(id)) throw Error(`Invalid module: ${id}`);
  const member = catalog.modules.find(module => module.moduleId === id);
  if (!member) throw Error(`Module absent from authoritative catalog: ${id}`);
  const portable = member.portable, scoped = selection.scopedModules.includes(id);
  if (!scoped && (!portable.historical83Member || portable.status !== 'READABLE_IMPLEMENTATION_HISTORICALLY_AUDITED'))
    throw Error(`Module lacks scoped historical acceptance: ${id}`);
  const receipts = portable.acceptanceEvidence.map(pin => readInput(pin.path, pin.sha256));
  let moduleBuildHashes = buildHashes, moduleSuites = build.testSuites;
  if (scoped) {
    const expectedStatus = { 'mumble-link': 'JAVA_POLICY_VERIFIED_JNI_REQUIRED', replaymod: 'LUNAR_WRAPPER_VERIFIED_EXTERNAL_ENGINE_REQUIRED' }[id];
    const accepted = receipts.find(receipt => receipt.value.module === id && receipt.value.status === expectedStatus);
    if (!expectedStatus || !accepted || accepted.value.portableVerification !== 'PASS' || accepted.value.batch03FullPortComplete !== false)
      throw Error(`No accepted bounded policy declaration: ${id}`);
    const ownBuild = pinReceipt(`modules/${id}/${accepted.value.build}`, accepted.value.buildSha256);
    if (ownBuild.value.result !== 'PASS' || ownBuild.value.testsFailed !== 0) throw Error(`Scoped build failed: ${id}`);
    const independent = pinReceipt(`modules/${id}/${accepted.value.independent}`, accepted.value.independentSha256);
    const extracted = pinReceipt(`modules/${id}/${accepted.value.extracted}`, accepted.value.extractedSha256);
    if (independent.value.result !== 'PASS' || extracted.value.result !== 'PASS' || !extracted.value.sourceHashesMatchOriginalStandalone)
      throw Error(`Scoped source rebuild not verified: ${id}`);
    pinReceipt(`modules/${id}/${accepted.value.contentManifest}`, accepted.value.contentManifestSha256);
    moduleBuildHashes = new Map(ownBuild.value.sourceHashes.map(row => [row.path, row.sha256]));
    moduleSuites = accepted.value.moduleTestSuites;
  } else if (!receipts.some(receipt => auditMembership(receipt.value, id))) {
    throw Error(`Module-level accepted verification declaration absent: ${id}`);
  }
  for (const receipt of receipts) {
    const auditRow = (receipt.value.modules || []).find(row => row.module === id || row.moduleId === id);
    if (auditRow?.receiptSha256) pinReceipt(auditRow.receipt, auditRow.receiptSha256);
    if (auditRow?.portableSourceBuild === 'PASS') {
      const acceptedBuild = pinReceipt(receipt.value.buildResult);
      const hashes = new Map(acceptedBuild.value.sourceHashes.map(row => [row.path, row.sha256]));
      for (const source of [...portable.productionJavaSources, ...portable.testJavaSources]) {
        const local = source.path.replace(/^modules-deobf\//, '');
        if (hashes.get(local) !== source.sha256) throw Error(`Source differs from first-60 acceptance build: ${local}`);
      }
    }
  }
  const readme = readInput(portable.moduleReadme.path, portable.moduleReadme.sha256).pin;
  for (const source of [...portable.productionJavaSources, ...portable.testJavaSources]) {
    const local = source.path.replace(/^modules-deobf\//, '');
    if (moduleBuildHashes.get(local) !== source.sha256) throw Error(`Source lacks an accepted build hash: ${local}`);
    addFile(local, source.sha256, local.includes('/src/main/') ? 'production' : 'test', id);
  }
  const ownSuites = moduleSuites.filter(suite => scoped || suite.workingDirectory.replaceAll('\\', '/').endsWith(`/modules/${id}`));
  for (const suite of ownSuites) {
    if (suite.exitCode !== 0) throw Error(`Historical suite failed: ${suite.class}`);
    suites.push({ className: suite.class, module: id, workingDirectory: `modules/${id}`, acceptedChecks: scoped ? receipts.find(r => r.value.module === id).value.moduleCheckCount : null });
  }
  if (!ownSuites.length) throw Error(`No accepted test main: ${id}`);
  declarations.push({
    moduleId: id, status: portable.status, sourceImported: true,
    acceptanceScope: scoped ? 'SCOPED_POLICY_ONLY_EXTERNAL_IMPLEMENTATION_REQUIRED' : 'HISTORICALLY_AUDITED_PORTABLE_IMPLEMENTATION',
    fullModuleCompletionCertified: false, nativeIntegrationCertified: false, runtimeParityCertified: false, pixelParityCertified: false,
    productionSourceCount: portable.productionJavaSourceCount, testJavaSourceCount: portable.testJavaSourceCount,
    acceptanceEvidence: receipts.map(receipt => receipt.pin), sourceBuild: scoped ? inputs.get(`modules-deobf/modules/${id}/verification/build.json`) : selection.build,
    readme, sourceValidityLimits: portable.sourceValidityLimits
  });
  // Capture exact inert authority/fixture membership now. Later reads must match these pins.
  for (const root of ['evidence', 'reference', 'refs', 'src/test'])
    walk(path.join(sourceRoot, 'modules', id, root), file => addTextFixture(file, id));
}
for (const source of build.sourceHashes.filter(row => !row.path.startsWith('modules/'))) {
  addFile(source.path, source.sha256, source.path.includes('/src/main/') ? 'production' : 'test', 'shared');
}
for (const suite of build.testSuites.filter(row => !row.workingDirectory.replaceAll('\\', '/').includes('/modules/'))) {
  if (suite.exitCode !== 0) throw Error(`Shared suite failed: ${suite.class}`);
  suites.push({ className: suite.class, module: 'shared', workingDirectory: 'render', acceptedChecks: null });
}
for (const resource of build.resourceHashes) addFile(`resources/${resource.path}`, resource.sha256, 'resource', 'shared');
for (const root of ['api', 'core', 'render'])
  walk(path.join(sourceRoot, root, 'src/test'), file => addTextFixture(file, 'shared'));
const snapshot = {
  schemaVersion: 1, delivery, sourceRoot: '../modules-deobf',
  status: 'HASH_BOUND_SOURCE_IMPORT_ONLY', catalog: selection.catalog,
  modules: declarations.map(row => row.moduleId), moduleDeclarations: declarations,
  excluded: selection.excluded, sourcePayloadsModified: false, originalClassesIncluded: false,
  fixturePolicy: 'Exact captured text/source/resource fixtures; inert and outside compiler roots. Capture is not an acceptance audit.',
  inputs: [...inputs.values()].sort((a, b) => a.path.localeCompare(b.path)),
  suites: suites.sort((a, b) => a.className.localeCompare(b.className)),
  files: [...files.values()].sort((a, b) => a.source.localeCompare(b.source))
};
function writeUnchanged(file, bytes) {
  if (fs.existsSync(file)) {
    if (!fs.readFileSync(file).equals(bytes)) throw Error(`Refusing to replace existing snapshot: ${file}`);
  } else {
    fs.mkdirSync(path.dirname(file), { recursive: true });
    fs.writeFileSync(file, bytes);
  }
}
// Recheck everything before publishing a manifest, catching concurrent source/evidence edits.
for (const input of snapshot.inputs) if (hash(fs.readFileSync(path.join(repository, input.path))) !== input.sha256) throw Error(`Input changed: ${input.path}`);
for (const file of snapshot.files) if (hash(fs.readFileSync(path.join(sourceRoot, file.source))) !== file.sha256) throw Error(`Payload changed: ${file.source}`);
const bytes = encode(snapshot);
writeUnchanged(path.join(__dirname, 'snapshots', `${delivery}.json`), bytes);
for (const input of snapshot.inputs) writeUnchanged(path.join(__dirname, 'provenance', delivery, input.path), fs.readFileSync(path.join(repository, input.path)));
console.log(JSON.stringify({ delivery, snapshotSha256: hash(bytes), modules: snapshot.modules.length, productionSources: snapshot.files.filter(f => f.kind === 'production').length, testJavaSources: snapshot.files.filter(f => f.kind === 'test').length, resources: snapshot.files.filter(f => f.kind === 'resource').length, fixtures: snapshot.files.filter(f => f.kind === 'fixture').length, suites: suites.length }));
