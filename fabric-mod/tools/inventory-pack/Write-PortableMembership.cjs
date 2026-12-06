// Record what is actually vendored. Native adapters are outside this import's authority.
'use strict';
const fs = require('node:fs'), path = require('node:path'), crypto = require('node:crypto');
const project = path.resolve(__dirname, '../..'), repository = path.dirname(project);
const hash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const parse = bytes => JSON.parse(bytes.toString('utf8').replace(/^\uFEFF/, ''));
const selection = parse(fs.readFileSync(path.join(__dirname, 'accepted-modules.json')));
const catalogBytes = fs.readFileSync(path.join(repository, selection.catalog.path));
if (hash(catalogBytes) !== selection.catalog.sha256) throw Error('Frozen catalog SHA-256 mismatch');
const catalog = parse(catalogBytes);
const imports = fs.readdirSync(path.join(__dirname, 'imports')).filter(name => name.endsWith('.json')).sort().map(name => {
  const bytes = fs.readFileSync(path.join(__dirname, 'imports', name));
  return { path: `tools/inventory-pack/imports/${name}`, sha256: hash(bytes), value: parse(bytes) };
});
const moduleIds = [...new Set(imports.flatMap(record => record.value.modules))].sort();
const modules = moduleIds.map(id => {
  const authority = catalog.modules.find(module => module.moduleId === id)?.portable;
  if (!authority) throw Error(`Module absent from captured catalog: ${id}`);
  const deliveries = imports.filter(record => record.value.modules.includes(id));
  const production = new Map();
  for (const delivery of deliveries) for (const file of delivery.value.files.filter(file => file.module === id && file.kind === 'production')) {
    const actual = hash(fs.readFileSync(path.join(project, file.target)));
    const source = authority.productionJavaSources.find(row => row.path.endsWith('/' + file.source));
    if (actual !== file.sha256 || source?.sha256 !== actual) throw Error(`Module source differs from catalog/import: ${file.target}`);
    production.set(file.target, { path: file.target, sha256: actual });
  }
  if (production.size !== authority.productionJavaSourceCount) throw Error(`Incomplete imported module: ${id}`);
  return {
    moduleId: id, sourceImported: true, sourceStatus: authority.status,
    deliveryIds: deliveries.map(record => record.value.delivery),
    nativeIntegrationStatus: 'NOT_ASSESSED_BY_SOURCE_IMPORT', runtimeParityCertified: false, pixelParityCertified: false,
    sourceValidityLimits: authority.sourceValidityLimits,
    productionSources: [...production.values()].sort((a, b) => a.path.localeCompare(b.path)),
    suites: [...new Set(deliveries.flatMap(record => record.value.suites.filter(suite => suite.module === id).map(suite => suite.className)))].sort()
  };
});
const resources = new Map();
for (const record of imports) for (const file of record.value.files.filter(file => file.kind === 'resource')) {
  if (hash(fs.readFileSync(path.join(project, file.target))) !== file.sha256) throw Error(`Resource changed: ${file.target}`);
  if (resources.has(file.target) && resources.get(file.target).sha256 !== file.sha256) throw Error(`Resource conflict: ${file.target}`);
  resources.set(file.target, { path: file.target, sha256: file.sha256 });
}
const result = {
  schemaVersion: 1, catalog: selection.catalog, moduleCount: modules.length,
  countingRule: 'Source-import membership only: 83 historical portable implementations plus qualified Inventory/Pack. Partial modules, external wrappers and unresolved owners are excluded. No native/full/runtime/pixel completion count.',
  importManifests: imports.map(({ path, sha256 }) => ({ path, sha256 })),
  excluded: selection.excluded, modules,
  sharedResourceCount: resources.size,
  resources: [...resources.values()].sort((a, b) => a.path.localeCompare(b.path))
};
const destination = path.join(__dirname, 'MODULE-MEMBERSHIP.json');
const bytes = Buffer.from(JSON.stringify(result, null, 2) + '\n');
if (process.argv.includes('--verify-only')) {
  if (!fs.readFileSync(destination).equals(bytes)) throw Error('Membership record differs from actual imports');
} else fs.writeFileSync(destination, bytes);
console.log(`Portable membership: ${modules.length} source-imported IDs, ${resources.size} shared resources; SHA-256 ${hash(bytes)}`);
