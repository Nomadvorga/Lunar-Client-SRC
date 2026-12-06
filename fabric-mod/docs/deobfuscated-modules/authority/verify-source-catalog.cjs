/* Verify generated documentation links, module coverage and source/evidence hashes only. */
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../../..');
const catalogPath = path.resolve(__dirname, '../SOURCE-CATALOG.json');
const validationPath = path.resolve(__dirname, 'CATALOG-VALIDATION.json');
const catalog = JSON.parse(fs.readFileSync(catalogPath, 'utf8'));
const errors = [];
const currentFabricDrift = [];
const checked = new Map();
const absolute = p => path.isAbsolute(p) ? p : path.join(root, p);
const hash = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
function verifyRecord(node) {
  if (node === null || typeof node !== 'object') return;
  if (typeof node.path === 'string' && typeof node.sha256 === 'string') {
    const target = absolute(node.path);
    if (!fs.existsSync(target)) errors.push({kind: 'missing-file', path: node.path});
    else {
      if (!checked.has(target)) checked.set(target, hash(target));
      if (checked.get(target) !== node.sha256) {
        const detail = {kind: 'hash-drift', path: node.path, recorded: node.sha256, current: checked.get(target)};
        if (node.path.startsWith('fabric-mod/src/')) currentFabricDrift.push(detail);
        else errors.push(detail);
      }
    }
  }
  for (const child of Object.values(node)) verifyRecord(child);
}
verifyRecord(catalog);
const authorityPath = path.resolve(__dirname, 'ORIGINAL-AUTHORITY.json');
const authority = JSON.parse(fs.readFileSync(authorityPath, 'utf8'));
verifyRecord(authority);
const ids = catalog.modules.map(m => m.moduleId);
if (ids.length !== 92 || new Set(ids).size !== 92) errors.push({kind: 'module-coverage', ids: ids.length, uniqueIds: new Set(ids).size});
if (catalog.modules.filter(m => m.original.mappedOwner).length !== 89) errors.push({kind: 'mapped-count'});
if (catalog.modules.filter(m => m.portable.historical83Member).length !== 83) errors.push({kind: 'historical-count'});
for (const module of catalog.modules) {
  if (module.portable.productionJavaSourceCount !== module.portable.productionJavaSources.length) errors.push({kind: 'source-count', id: module.moduleId});
  if (['neu', 'sba', 'uhc-overlay'].includes(module.moduleId) && module.portable.productionJavaSourceCount) errors.push({kind: 'unsupported-promoted', id: module.moduleId});
  if (module.original.mappedOwner && !module.original.localPrimaryReferenceCopies.length) errors.push({kind: 'missing-reference', id: module.moduleId});
  if (module.portable.acceptanceEvidence.some(row => row.missing)) errors.push({kind: 'missing-acceptance', id: module.moduleId});
}
let linksChecked = 0;
let generatedOutputLinks = 0;
for (const doc of ['../SOURCE-CATALOG.md', 'EARLY-FINDINGS.md', 'ORIGINAL-AUTHORITY.md']) {
  const docPath = path.resolve(__dirname, doc);
  const content = fs.readFileSync(docPath, 'utf8');
  for (const match of content.matchAll(/\]\(([^)]+)\)/g)) {
    const link = match[1];
    if (/^https?:|^#/.test(link)) continue;
    linksChecked++;
    const target = path.resolve(path.dirname(docPath), link);
    if (target === validationPath) generatedOutputLinks++;
    else if (!fs.existsSync(target)) errors.push({kind: 'broken-markdown-link', doc, link});
  }
}
const result = {
  schemaVersion: 1, verifiedAtUtc: new Date().toISOString(),
  result: errors.length ? 'FAIL' : currentFabricDrift.length ? 'PASS_SOURCE_EVIDENCE_FABRIC_CHANGED_SINCE_CAPTURE' : 'PASS_STATIC_CATALOG',
  catalogGeneratedAtUtc: catalog.generatedAtUtc, catalogSha256: hash(catalogPath), originalAuthoritySha256: hash(authorityPath),
  moduleIdsChecked: ids.length, uniqueFilesHashed: checked.size, markdownLinksChecked: linksChecked, generatedOutputLinks,
  currentFabricDrift: [...new Map(currentFabricDrift.map(row => [row.path, row])).values()], errors,
  scope: 'Paths, hashes, unique module coverage, retained unsupported IDs and local Markdown links only. No semantic equivalence, build, client, original execution or screenshot generation.'
};
fs.writeFileSync(validationPath, JSON.stringify(result, null, 2) + '\n');
console.log(JSON.stringify(result, null, 2));
if (errors.length) process.exitCode = 1;
