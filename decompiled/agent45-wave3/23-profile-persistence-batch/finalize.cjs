'use strict';

const fs = require('fs');
const path = require('path');
const crypto = require('crypto');

const task = __dirname;
const root = path.resolve(task, '../../..');
const build = path.join(root, 'fabric-mod/build/agent45-wave3/23-profile-persistence-batch');
const evidence = path.join(task, 'evidence');
const inventoryPath = path.join(task, 'inventory.json');

function readJson(file) {
  return JSON.parse(fs.readFileSync(file, 'utf8').replace(/^\uFEFF/, ''));
}
function sha(file) {
  return crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
}
function rel(file) {
  return path.relative(root, file).replaceAll('\\', '/');
}
function walk(dir) {
  if (!fs.existsSync(dir)) return [];
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(entry => {
    const file = path.join(dir, entry.name);
    return entry.isDirectory() ? walk(file) : [file];
  }).sort();
}
function firstDiagnostics(stderr) {
  return stderr.split(/\r?\n/).filter(Boolean).slice(0, 3);
}
function strictSummary(rows) {
  return rows.map(row => ({
    verifier: row.verifier,
    exit: row.exit,
    selected: row.selected,
    matched: row.matched,
    mismatched: row.mismatched,
    unresolved: row.unresolved,
    original_missing: row.original_missing,
    selected_scope_matches: row.selected_scope_matches,
    report: row.report,
    receipt: row.receipt
  }));
}

const input = readJson(path.join(evidence, 'input-pins.json'));
const probes = readJson(path.join(evidence, 'individual-probes.json'));
const rawStrict = readJson(path.join(evidence, 'strict-results.json'));
const vfCompile = readJson(path.join(evidence, 'vineflower-target-compilation.json'));
const vfStrict = readJson(path.join(evidence, 'vineflower-strict-results.json'));
const owners = readJson(path.join(evidence, 'original-owner-closures.json'));

const rawBySlot = new Map();
for (const row of rawStrict.rows) {
  if (!rawBySlot.has(row.slot)) rawBySlot.set(row.slot, []);
  rawBySlot.get(row.slot).push(row);
}
const vfBySlot = new Map();
for (const row of vfStrict.rows) {
  if (!vfBySlot.has(row.slot)) vfBySlot.set(row.slot, []);
  vfBySlot.get(row.slot).push(row);
}
const vfCompileBySlot = new Map(vfCompile.rows.map(row => [row.slot, row]));
const ownerBySlot = new Map(owners.selected.map(row => [row.slot, row]));

const candidates = input.sourceCopies.map(source => {
  const probe = probes.rows.find(row => row.slot === source.slot);
  const complete = probe.compileExit === 0 && probe.emitted.length === 1;
  const raw = rawBySlot.get(source.slot) || [];
  const vineflower = vfBySlot.get(source.slot) || [];
  const strictPass = raw.length === 2 && raw.every(row => row.matched === 1 && row.mismatched === 0 && row.unresolved === 0 && row.original_missing === 0 && row.selected_scope_matches === true);
  return {
    slot: source.slot,
    owner: source.owner,
    source: source.path,
    sourceSha256: source.sha256,
    originalOwnerClosure: ownerBySlot.get(source.slot)?.originalOwnerClosure || [],
    compile: {
      exit: probe.compileExit,
      emitted: probe.emitted,
      receipt: probe.compilerReceipt,
      diagnostics: complete ? [] : firstDiagnostics(probe.stderr)
    },
    classification: strictPass ? 'RECOVERED' : complete ? 'COMPILE_COMPLETE_STRICT_MISMATCH' : 'UNRESOLVED_COMPILE_FAILURE',
    strict: strictSummary(raw),
    vineflowerProbe: vfCompileBySlot.has(source.slot) ? {
      source: vfCompileBySlot.get(source.slot).source,
      sourceSha256: vfCompileBySlot.get(source.slot).sourceSha256,
      compileExit: vfCompileBySlot.get(source.slot).compileExit,
      emitted: vfCompileBySlot.get(source.slot).emitted,
      receipt: vfCompileBySlot.get(source.slot).compilerReceipt,
      strict: strictSummary(vineflower)
    } : null
  };
});

const counts = {
  eligible: candidates.length,
  recovered: candidates.filter(row => row.classification === 'RECOVERED').length,
  compileCompleteStrictMismatch: candidates.filter(row => row.classification === 'COMPILE_COMPLETE_STRICT_MISMATCH').length,
  unresolvedCompileFailure: candidates.filter(row => row.classification === 'UNRESOLVED_COMPILE_FAILURE').length
};

const result = {
  schema: 'agent45-wave3-task23-profile-persistence-batch-result-v1',
  task: 23,
  date: '2026-12-01',
  status: 'COMPLETE_NO_STRICT_RECOVERIES',
  scope: {
    eligibleSlots: input.eligibleSlots,
    excludedSlots: input.excludedSlots,
    excludedScopeEvidence: 'decompiled/agent45-wave2/49-migration-audit/REPORT.md',
    sourceRoot: input.sourceRoot,
    admissionHead: input.admissionHead
  },
  ownedPaths: [rel(task), rel(build)],
  recoveryGate: {
    requiresCompleteOwnerClosure: true,
    requiresCurrentStrictMatch: true,
    requiresHistoricalStrictMatch: true,
    requiresSelectedScopeMatch: true,
    recoveredSlots: candidates.filter(row => row.classification === 'RECOVERED').map(row => row.slot)
  },
  counts,
  inputs: {
    originalJar: { path: input.originalJar, sha256: input.originalJarSha256 },
    currentVerifier: { path: 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', sha256: rawStrict.verifierSources.current },
    historicalVerifier: { path: 'decompiled/agent45-wave2/52-buffered-stream-recovery/tools/historical/RecoveredClassVerifier.java', sha256: rawStrict.verifierSources.historical },
    rawSources: { path: 'sources-raw/', rule: 'frozen readable navigation copies; no profile/settings files opened' }
  },
  attempts: {
    rawCfr: 'evidence/strict-results.json',
    exactOwnerVineflower: 'evidence/vineflower-strict-results.json',
    rawCompilation: 'evidence/individual-probes.json',
    originalOwnerClosures: 'evidence/original-owner-closures.json',
    emittedClosures: 'evidence/strict-closures.json',
    broadVineflowerRun: 'evidence/vineflower-decompile.json',
    exactOwnerVineflowerRun: 'evidence/vineflower-targets.json'
  },
  safety: {
    staticOnly: true,
    targetClassesLoadedOrExecuted: false,
    sharedInputsModified: false,
    bytecodePostProcessingPromoted: false,
    networkOrDependencyInstallation: false,
    admissionFilesModified: false
  },
  candidates
};

if (fs.existsSync(path.join(task, 'result.json'))) throw new Error('Refusing overwrite: result.json');
fs.writeFileSync(path.join(task, 'result.json'), JSON.stringify(result, null, 2) + '\n');

const files = walk(task).concat(walk(build)).filter(file => path.resolve(file) !== path.resolve(inventoryPath));
const unique = [...new Map(files.map(file => [path.resolve(file), file])).values()].sort();
const inventory = {
  schema: 'agent45-wave3-task23-owned-inventory-v1',
  ownedPaths: [rel(task), rel(build)],
  excludedSelf: rel(inventoryPath),
  fileCount: unique.length,
  totalBytes: unique.reduce((sum, file) => sum + fs.statSync(file).size, 0),
  files: unique.map(file => ({ path: rel(file), bytes: fs.statSync(file).size, sha256: sha(file) }))
};
if (fs.existsSync(inventoryPath)) throw new Error('Refusing overwrite: inventory.json');
fs.writeFileSync(inventoryPath, JSON.stringify(inventory, null, 2) + '\n');

console.log(JSON.stringify({ status: result.status, counts, inventory: { path: rel(inventoryPath), fileCount: inventory.fileCount, totalBytes: inventory.totalBytes } }, null, 2));
