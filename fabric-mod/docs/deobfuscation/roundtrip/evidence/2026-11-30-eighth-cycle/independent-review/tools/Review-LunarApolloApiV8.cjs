'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const temp = 'C:/Users/PC/AppData/Local/Temp/opencode/';
const own = 'decompiled/roundtrip-candidates/apollo-api-v8/';
const doc = 'fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v8.md';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const read = p => JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, ''));
const assert = (v, m) => { if (!v) throw Error(m); };
const isSha = v => typeof v === 'string' && /^[a-f0-9]{64}$/.test(v);
const norm = p => path.resolve(p).toLowerCase();
const writeNew = (p, v) => {
  const text = JSON.stringify(v, null, 2) + '\n';
  fs.writeFileSync(p, text, {flag:'wx'});
  assert(fs.readFileSync(p, 'utf8') === text, 'New review output readback differs');
};
const inventoryBytes = fs.readFileSync(own + 'inventory.json');
assert(sha(inventoryBytes) === '73c2a730c796b3027251d1cbbfa069a3b403aa6c95b614f08d42dcb70fdf4f92', 'Terminal inventory drift');
const inventory = JSON.parse(inventoryBytes);
assert(inventory.fileCount === 30 && inventory.files.length === 30, 'Artifact count');
const byPath = new Map();
for (const r of inventory.files) {
  assert(typeof r.path === 'string' && (r.path.startsWith(own) || r.path === doc), 'Artifact leaves sealed scope');
  assert(!/[\\:]/.test(r.path) && !r.path.split('/').some(p => !p || p === '.' || p === '..'), 'Unsafe artifact path');
  assert(isSha(r.sha256) && Number.isSafeInteger(r.bytes) && r.bytes >= 0 && !byPath.has(norm(r.path)), 'Invalid/duplicate artifact');
  byPath.set(norm(r.path), r);
}
const walk = dir => fs.readdirSync(dir, {withFileTypes:true}).flatMap(e => e.isDirectory() ? walk(path.join(dir, e.name)) : [path.relative(process.cwd(), path.join(dir, e.name)).replaceAll('\\','/')]);
const actual = [...walk(own).filter(p => p !== own + 'inventory.json'), doc].sort();
assert(JSON.stringify(actual) === JSON.stringify(inventory.files.map(r => r.path).sort()), 'Incomplete artifact membership');
const p = read(own + 'protected-hashes.json');
const excluded = p.excludedOutOfScopeInitialObservations;
assert(p.schema === 'apollo-api-v8-protected-inputs' && p.allProtectedPairsUnchanged === true && p.protectedPairs === 2145 && p.pairs.length === 2145, 'Protected schema/count');
assert(excluded.length === 3 && p.inputObservationCount === 2148 && p.uniqueObservedPaths === 2148, 'Excluded observations count');
const excludedKeys = new Set(excluded.map(r => norm(r.path)));
for (const r of excluded) {
  assert(/^decompiled\/roundtrip-candidates\/apollo-(common|runtime)-v8\//.test(r.path) && norm(r.path) === norm(r.resolvedPath), 'Excluded observation identity');
  assert(isSha(r.initialSha256) && r.afterSha256 === null && r.afterObserved === false, 'Excluded row must remain unverified');
}
const seen = new Map();
const timing = {};
for (const r of [...p.pairs, p.terminalHelperProspectivePair]) {
  assert(typeof r.path === 'string' && isSha(r.beforeSha256) && r.beforeSha256 === r.afterSha256 && r.unchanged === true, 'Invalid genuine pair');
  const key = norm(r.path), relative = path.relative(process.cwd(), path.resolve(r.path)).replaceAll('\\','/');
  assert(!excludedKeys.has(key), 'Excluded active observation entered verification');
  const neighborhood = /^decompiled\/roundtrip-candidates\/([^/]*-v8)\//.exec(relative);
  assert(!neighborhood || neighborhood[1] === 'apollo-api-v8', 'Pair reaches a concurrent eighth-cycle scope');
  assert(!r.resolvedPath || key === norm(r.resolvedPath), 'Pair path alias disagrees');
  assert(!seen.has(key) || seen.get(key) === r.beforeSha256, 'Conflicting resolved protected path');
  seen.set(key, r.beforeSha256);
  if (r.timingClass) timing[r.timingClass] = (timing[r.timingClass] || 0) + 1;
}
assert(p.prospectivePairCount === 2144 && p.lateFirstReadPairCount === 1 && timing.LATE_FIRST_READ_ALREADY_OCCURRED === 1, 'Timing classification');
assert(p.currentOnlyObservations.length === 5, 'Current-only helper count');
for (const r of p.currentOnlyObservations) assert(byPath.get(norm(r.path))?.sha256 === r.sha256, 'Current-only helper absent from artifact inventory');
const screen = read(own + 'evidence/screening.json');
const dispositions = read(own + 'evidence/source-dispositions.json');
const summary = read(own + 'evidence/bounded-audit-report.json');
const accepted = read(own + 'accepted-entries.json');
const terminal = read(own + 'evidence/terminal-check.json');
const baseline = new Map(read('decompiled/roundtrip-candidates/cycle-index-v7/class-index.json').classes.map(r => [r.entry, r]));
assert(baseline.size === 449 && screen.sources.length === 146 && dispositions.length === 146 && screen.noRawOwners.length === 0, 'Screen/baseline membership');
assert(accepted.result === 'BOUNDED_NONMATCH_NO_SAFE_IN_SCOPE_HYPOTHESIS' && Object.values(accepted.counts).every(v => v === 0), 'Empty acceptance classification');
for (const key of ['ordinary','adapted','completeUnits','mixedUnits','partialUnits']) assert(Array.isArray(accepted[key]) && !accepted[key].length, 'Unexpected accepted entries');
for (const key of ['newOrdinaryClasses','newAdaptedClasses','newDistinctClasses','newCompleteSourceUnits','newMixedSourceUnits','newPartialSourceUnits','newSelectedSourceUnits','targetCompilerHypothesesUsed','optionalRegisteredSubsetCompilesUsed','targetCompilerInvocations','helperCompilerInvocations','oracleInvocations','transformations','noOpTransformStages','emittedClasses']) assert(summary[key] === 0, 'Nonzero bounded-nonmatch metric: ' + key);
assert(terminal.backgroundMutationsRemaining === false && terminal.targetExecution === 0 && summary.noTargetCodeLoaded === true, 'Terminal completion/target status');
const zipBytes = fs.readFileSync(own + 'evidence/screened-sources.zip');
assert(sha(zipBytes) === summary.sourceArchive.sha256 && summary.sourceArchive.entries === 146, 'Inspection archive binding');
let eocd = -1;
for (let i = zipBytes.length - 22; i >= Math.max(0, zipBytes.length - 65557); i--) if (zipBytes.readUInt32LE(i) === 0x06054b50 && i + 22 + zipBytes.readUInt16LE(i + 20) === zipBytes.length) { eocd = i; break; }
assert(eocd >= 0 && zipBytes.readUInt16LE(eocd + 4) === 0 && zipBytes.readUInt16LE(eocd + 6) === 0 && zipBytes.readUInt16LE(eocd + 8) === 146 && zipBytes.readUInt16LE(eocd + 10) === 146, 'ZIP directory bounds/count');
const crcTable = Array.from({length:256}, (_, n) => { for (let k=0;k<8;k++) n = n & 1 ? 0xedb88320 ^ n >>> 1 : n >>> 1; return n >>> 0; });
const crc32 = bytes => { let c = 0xffffffff; for (const b of bytes) c = crcTable[(c ^ b) & 255] ^ c >>> 8; return (c ^ 0xffffffff) >>> 0; };
const members = new Map();
let cursor = zipBytes.readUInt32LE(eocd + 16);
const directoryEnd = cursor + zipBytes.readUInt32LE(eocd + 12);
assert(directoryEnd === eocd, 'ZIP directory boundary');
for (let n=0;n<146;n++) {
  assert(zipBytes.readUInt32LE(cursor) === 0x02014b50, 'ZIP central entry');
  const flags=zipBytes.readUInt16LE(cursor+8), method=zipBytes.readUInt16LE(cursor+10), crc=zipBytes.readUInt32LE(cursor+16), compressed=zipBytes.readUInt32LE(cursor+20), expanded=zipBytes.readUInt32LE(cursor+24), nameLength=zipBytes.readUInt16LE(cursor+28), extraLength=zipBytes.readUInt16LE(cursor+30), commentLength=zipBytes.readUInt16LE(cursor+32), local=zipBytes.readUInt32LE(cursor+42);
  const name=zipBytes.subarray(cursor+46,cursor+46+nameLength).toString('utf8');
  assert(!(flags & 1) && (method === 0 || method === 8) && expanded <= 16*1024*1024 && !members.has(name) && name.endsWith('.java') && !/[\\:]/.test(name) && !name.split('/').some(p=>!p||p==='.'||p==='..'), 'Unsafe ZIP member');
  assert(zipBytes.readUInt32LE(local) === 0x04034b50 && zipBytes.readUInt16LE(local+8) === method, 'ZIP local entry');
  const localNameLength=zipBytes.readUInt16LE(local+26), data=local+30+localNameLength+zipBytes.readUInt16LE(local+28);
  assert(zipBytes.subarray(local+30,local+30+localNameLength).toString('utf8') === name && data+compressed <= zipBytes.readUInt32LE(eocd+16), 'ZIP local member boundary');
  const packed=zipBytes.subarray(data,data+compressed), bytes=method===0?packed:zlib.inflateRawSync(packed,{maxOutputLength:16*1024*1024});
  assert(bytes.length === expanded && crc32(bytes) === crc, 'ZIP size/CRC');
  members.set(name, sha(bytes));
  cursor += 46+nameLength+extraLength+commentLength;
}
assert(cursor === directoryEnd, 'ZIP complete central membership');
const decisions = new Map(dispositions.map(r=>[r.source,r]));
const classIds = new Set(), counts = {}, classCounts = {};
for (const s of screen.sources) {
  const d=decisions.get(s.source), owner=s.source.slice(0,-5);
  assert(d && members.get(s.source) === s.rawSha256 && d.rawSha256 === s.rawSha256 && d.sourceSnapshot.sha256 === s.rawSha256, 'Source snapshot binding');
  assert(JSON.stringify(s.classes.map(r=>[r.entry,r.sha256]).sort()) === JSON.stringify(d.originalClasses.map(r=>[r.entry,r.sha256]).sort()), 'Source original closure binding');
  for (const c of s.classes) {
    assert((c.entry === owner+'.class' || c.entry.startsWith(owner+'$') && c.entry.endsWith('.class')) && isSha(c.sha256) && !classIds.has(c.entry), 'Original owner/unique identity');
    classIds.add(c.entry);
    assert(c.baseline === baseline.has(c.entry) && (!c.baseline || baseline.get(c.entry).original_class_sha256 === c.sha256), 'Frozen original-class binding');
  }
  for (const key of ['compilerInputs','compilerEmissions','nativeStageOutputs','strictResults','acceptedEntries']) assert(Array.isArray(d[key]) && d[key].length === 0, 'Spurious measured/accepted source');
  assert(d.completeAccepted === false && d.partialAccepted === false, 'Source incorrectly promoted');
  if (d.finalDisposition === 'FROZEN_BASELINE_EXCLUDED') assert(s.classes.every(c=>c.baseline), 'Incomplete baseline exclusion');
  if (d.finalDisposition === 'ORIGINAL_UNSUPPORTED_METADATA_NO_RETRY') assert(s.classes.some(c=>c.unsupported.length), 'Missing unsupported metadata witness');
  counts[d.finalDisposition]=(counts[d.finalDisposition]||0)+1;
  classCounts[d.finalDisposition]=(classCounts[d.finalDisposition]||0)+s.classes.length;
}
const canonical = obj => JSON.stringify(Object.fromEntries(Object.entries(obj).sort()));
assert(classIds.size === 201 && canonical(counts) === canonical(summary.sourceDispositionCounts) && canonical(classCounts) === canonical(summary.originalClassDispositionCounts), 'Disposition aggregate mismatch');
const projectionPath = temp + 'apollo-api-v8-main-protected-projection.json';
writeNew(projectionPath, {schema:'apollo-api-v8-main-verified-protected-projection-v1',source_receipt:own+'protected-hashes.json',source_receipt_sha256:sha(fs.readFileSync(own+'protected-hashes.json')),pairs:p.pairs,terminalHelperProspectivePair:p.terminalHelperProspectivePair,excluded_active_observations_not_reopened:3,current_only_helpers_verified_via_terminal_inventory:5});
const result={schema:'apollo-api-v8-main-metadata-review-v1',status:'SEALED_BOUNDED_NONMATCH_BINDINGS_REVIEWED',inventory_sha256:sha(inventoryBytes),artifact_rows:30,primary_protected_pair_observations:2145,additional_terminal_helper_pair:1,unique_current_paths_in_projection:seen.size,late_first_read_primary_pairs:1,excluded_active_observations_not_reopened:3,current_only_helpers_bound_to_inventory:5,screened_source_snapshots:members.size,original_class_metadata_bindings:classIds.size,new_ordinary:0,new_adapted:0,compiler_oracle_transformations_replayed:false,protected_projection:projectionPath,current_byte_hash_suites:'Required separately after this metadata preflight'};
writeNew(temp+'apollo-api-v8-main-metadata-review.json',result);
console.log(JSON.stringify(result));
