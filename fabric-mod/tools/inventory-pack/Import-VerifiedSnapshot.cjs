// Import only explicitly selected, hash-bound portable files. No build/test execution.
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const project = path.resolve(__dirname, '../..'), repository = path.dirname(project);
const hash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const parse = bytes => JSON.parse(bytes.toString('utf8').replace(/^\uFEFF/, ''));
const args = process.argv.slice(2), options = {};
while (args.length) {
  const key = args.shift();
  if (!['--delivery', '--modules', '--verify-only', '--prepare-fixtures', '--fixture-root'].includes(key) || key in options)
    throw Error(`Unknown or duplicate option: ${key}`);
  options[key] = ['--verify-only', '--prepare-fixtures'].includes(key) ? true : args.shift();
}
const delivery = options['--delivery'];
if (!/^[a-z0-9-]+$/.test(delivery || '')) throw Error('An explicit valid delivery is required');
const registry = parse(fs.readFileSync(path.join(__dirname, 'deliveries.json')));
const definitions = registry.deliveries.filter(row => row.id === delivery);
if (definitions.length !== 1 || definitions[0].type !== 'verified-tree-snapshot') throw Error(`Unknown snapshot delivery: ${delivery}`);
const definition = definitions[0];
const selected = [...new Set((options['--modules'] || '').split(',').map(id => id.trim()).filter(Boolean))].sort();
if (!selected.length) throw Error('An explicit module list is required');
const snapshotPath = path.resolve(project, definition.snapshot);
const snapshotBytes = fs.readFileSync(snapshotPath);
if (hash(snapshotBytes) !== definition.snapshotSha256) throw Error('Snapshot SHA-256 mismatch');
const snapshot = parse(snapshotBytes);
if (snapshot.delivery !== delivery || snapshot.sourcePayloadsModified !== false || snapshot.originalClassesIncluded !== false)
  throw Error('Unqualified snapshot declaration');
for (const id of selected) if (!/^[a-z0-9-]+$/.test(id) || !snapshot.modules.includes(id) || !definition.modules.includes(id)) throw Error(`Module is not approved in delivery ${delivery}: ${id}`);
if (options['--verify-only'] && options['--prepare-fixtures']) throw Error('Choose verification or fixture preparation');
function safe(base, relative) {
  if (!relative || relative.includes('\\') || relative.includes(':') || relative.split('/').some(part => !part || part === '.' || part === '..'))
    throw Error(`Unsafe relative path: ${relative}`);
  const resolved = path.resolve(base, relative);
  if (!resolved.startsWith(base + path.sep)) throw Error(`Path leaves root: ${relative}`);
  return resolved;
}
function readPinned(base, relative, sha256) {
  const bytes = fs.readFileSync(safe(base, relative));
  if (hash(bytes) !== sha256) throw Error(`Pinned input SHA-256 mismatch: ${relative}`);
  return bytes;
}
const provenance = `tools/inventory-pack/provenance/${delivery}/`;
// Durable copies keep import verification independent of concurrent catalog updates.
for (const input of snapshot.inputs) readPinned(project, provenance + input.path, input.sha256);
const sourceRoot = path.resolve(project, snapshot.sourceRoot);
const selectedFiles = snapshot.files.filter(file => file.module === 'shared' || selected.includes(file.module));
const payloads = new Map(), files = [], targets = new Set();
for (const file of selectedFiles) {
  if (/\.(class|jar|zip|dll|exe|so|dylib)$/i.test(file.source)) throw Error(`Binary input forbidden: ${file.source}`);
  if (payloads.has(file.source)) throw Error(`Duplicate source: ${file.source}`);
  // Fixture-only bytes are needed solely for preparation; imported files are always verified.
  if (file.kind === 'fixture' && !options['--prepare-fixtures']) continue;
  const bytes = readPinned(sourceRoot, file.source, file.sha256);
  payloads.set(file.source, bytes);
  let target;
  if (file.kind === 'production') {
    const match = file.source.match(/\/src\/main\/java\/(dev\/lunarmodules\/.+\.java)$/);
    if (!match) throw Error(`Unexpected production input: ${file.source}`);
    target = `src/main/java/${match[1]}`;
  } else if (file.kind === 'test') {
    target = `tools/inventory-pack/tests/${delivery}/${file.source}`;
  } else if (file.kind === 'resource') {
    if (!/^resources\/assets\/(lunar|conversion|minecraft)\//.test(file.source)) throw Error(`Unexpected resource namespace: ${file.source}`);
    target = file.source.startsWith('resources/assets/minecraft/')
      ? `tools/inventory-pack/${file.source}` : `src/main/${file.source}`;
  } else if (file.kind !== 'fixture') throw Error(`Unknown input kind: ${file.kind}`);
  if (target) {
    if (targets.has(target)) throw Error(`Duplicate target: ${target}`);
    targets.add(target);
    files.push({ source: file.source, target, sha256: file.sha256, kind: file.kind, module: file.module });
  }
}
const suites = snapshot.suites.filter(suite => suite.module === 'shared' || selected.includes(suite.module));
for (const suite of suites) {
  const source = files.find(file => file.kind === 'test' && file.source.endsWith('/src/test/java/' + suite.className.replaceAll('.', '/') + '.java'));
  if (!source || !/public\s+static\s+void\s+main\s*\(/.test(payloads.get(source.source).toString('utf8')))
    throw Error(`Accepted test main missing: ${suite.className}`);
}
const declarations = snapshot.moduleDeclarations.filter(row => selected.includes(row.moduleId));
for (const row of declarations) {
  if (row.nativeIntegrationCertified !== false || files.filter(f => f.kind === 'production' && f.module === row.moduleId).length !== row.productionSourceCount)
    throw Error(`Invalid module membership: ${row.moduleId}`);
}
if (options['--prepare-fixtures']) {
  const fixtureBase = path.resolve(project, 'build/portable-modules/fixtures');
  const destination = path.resolve(project, options['--fixture-root'] || '.');
  if (!destination.startsWith(fixtureBase + path.sep)) throw Error('Fixtures must remain beneath build/portable-modules/fixtures/');
  // All selected fixture hashes were checked before any write. Java stays inert.
  for (const [source, bytes] of payloads) {
    const target = safe(destination, source);
    fs.mkdirSync(path.dirname(target), { recursive: true });
    fs.writeFileSync(target, bytes);
  }
  fs.mkdirSync(path.join(destination, 'render'), { recursive: true });
  console.log(`Prepared ${payloads.size} hash-verified snapshot fixture entries: ${destination}`);
} else {
  const report = {
    schemaVersion: 1, delivery, modules: selected, snapshotSha256: definition.snapshotSha256,
    sourcePayloadsModified: false, originalClassesIncluded: false,
    sourceFidelityLimits: 'Per-module accepted portable/scoped policies only. Source import does not certify full module, native, runtime or pixel completion.',
    productionSourceCount: files.filter(f => f.kind === 'production').length,
    testJavaSourceCount: files.filter(f => f.kind === 'test' && f.target.endsWith('.java')).length,
    selectedResourceCount: files.filter(f => f.kind === 'resource').length,
    moduleDeclarations: declarations, suites, files
  };
  const reportBytes = Buffer.from(JSON.stringify(report, null, 2) + '\n');
  const suffix = hash(Buffer.from(selected.join(','))).slice(0, 12);
  const reportPath = path.join(__dirname, 'imports', `${delivery}_${suffix}.json`);
  // Preflight all destinations, including the immutable selection manifest, before writes.
  for (const file of files) {
    const target = safe(project, file.target);
    if (fs.existsSync(target)) {
      if (hash(fs.readFileSync(target)) !== file.sha256) throw Error(`Refusing to replace a different existing payload: ${file.target}`);
    } else if (options['--verify-only']) throw Error(`Missing imported payload: ${file.target}`);
  }
  if (fs.existsSync(reportPath) && !fs.readFileSync(reportPath).equals(reportBytes)) throw Error('Existing import manifest differs');
  if (options['--verify-only']) {
    if (!fs.existsSync(reportPath)) throw Error('Missing import manifest');
  } else {
    for (const file of files) {
      const target = safe(project, file.target);
      if (!fs.existsSync(target)) { fs.mkdirSync(path.dirname(target), { recursive: true }); fs.writeFileSync(target, payloads.get(file.source)); }
    }
    fs.mkdirSync(path.dirname(reportPath), { recursive: true });
    fs.writeFileSync(reportPath, reportBytes);
  }
  console.log(`${report.productionSourceCount} production / ${report.testJavaSourceCount} test Java / ${report.selectedResourceCount} resources / ${suites.length} suites; ${selected.length} module declarations; ${options['--verify-only'] ? 'verified' : 'imported'} without byte changes`);
}
