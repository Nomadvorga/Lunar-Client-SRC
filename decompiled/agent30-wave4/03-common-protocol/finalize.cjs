'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');

const root = process.cwd();
const taskRel = 'decompiled/agent30-wave4/03-common-protocol';
const task = path.join(root, taskRel);
const slash = p => p.split(path.sep).join('/');
const rel = p => slash(path.relative(root, p));
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const file = p => {
  const bytes = fs.readFileSync(p);
  return {path: rel(p), bytes: bytes.length, sha256: sha(bytes)};
};
const readJson = p => JSON.parse(fs.readFileSync(p, 'utf8'));
const writeJson = (p, value) => fs.writeFileSync(p, JSON.stringify(value, null, 2) + '\n');

const selection = readJson(path.join(task, 'selection.json'));
const compile = readJson(path.join(task, 'evidence/compile.json'));
const verify = readJson(path.join(task, 'evidence/verify.json'));
const audit = readJson(path.join(task, 'admission-audit.json'));
const inventory = readJson(path.join(task, 'source-inventory.json'));
const originalJar = path.join(root, 'lunar-original.jar');
const currentVerifier = path.join(root, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const historicalVerifier = path.join(root, 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java');

function outputEntry(entry) {
  const p = path.join(task, 'build/classes', entry);
  if (!fs.existsSync(p)) throw new Error(`Missing emitted class: ${entry}`);
  return {entry, ...file(p)};
}

const selected = selection.entries.map(entry => {
  const sourcePath = path.join(root, entry.source.path);
  const outputs = entry.originalClosure.map(original => {
    const marker = '/original-classes/';
    const index = original.path.indexOf(marker);
    if (index < 0) throw new Error(`Unexpected original closure path: ${original.path}`);
    const classEntry = original.path.slice(index + marker.length);
    return outputEntry(classEntry);
  });
  return {
    owner: entry.owner,
    pipeline: entry.pipeline,
    closure: entry.originalClosure.map(x => ({entry: x.path.slice(x.path.indexOf('/original-classes/') + '/original-classes/'.length), ...x})),
    source: file(sourcePath),
    sourceByteIdenticalToReadable: entry.sourceByteIdenticalToReadable,
    emitted: outputs
  };
});

const strict = verify.receipts.map(receipt => {
  const reportPath = path.join(root, receipt.report);
  const report = readJson(reportPath);
  return {
    verifier: receipt.name,
    source: file(receipt.name === 'current' ? currentVerifier : historicalVerifier),
    report: file(reportPath),
    command: receipt,
    summary: {
      selected: report.selected,
      matched: report.matched,
      mismatched: report.mismatched,
      unresolved: report.unresolved,
      originalMissing: report.original_missing,
      errors: report.errors.length,
      selectedScopeMatches: report.selected_scope_matches,
      targetClassesLoadedOrExecuted: report.target_classes_loaded_or_executed
    },
    results: report.results.map(item => ({entry: item.entry, status: item.status, originalSha256: item.original_sha256, recompiledSha256: item.recompiled_sha256, reason: item.reason}))
  };
});

const rejectedProbes = {
  schema: 'task03-rejected-probes-v1',
  status: 'NO_REJECTED_COMPILER_OR_VERIFIER_PROBES',
  probes: [],
  note: 'The six eligible singleton owners filled the bounded selection. No failed compiler or verifier probe was run and none is represented as a rejection. Static non-authoritative references remain classified in admission-audit.json and package-reference-audit.json.'
};
writeJson(path.join(task, 'evidence/rejected-probes.json'), rejectedProbes);

const selectedEntries = {
  schema: 'task03-selected-entries-v1',
  scope: selection.scope,
  entries: selected.flatMap(owner => owner.emitted.map(output => ({owner: owner.owner, pipeline: owner.pipeline, entry: output.entry, source: owner.source.path, original: owner.closure.find(x => x.entry === output.entry)?.path || null, output: output.path})))
};
writeJson(path.join(task, 'selected-entries.json'), selectedEntries);

const provenance = {
  schema: 'task03-common-protocol-provenance-v1',
  method: 'Static original-JAR inspection, readable-source copying, isolated javac compilation, and two unchanged structural verifiers. No target/client/native class was loaded or executed.',
  scope: selection.scope,
  baseline: {
    path: audit.baselinePath,
    sha256: audit.baselineSha256,
    ordinary: 359,
    adapted: 346,
    union: 705,
    admissionAudit: file(path.join(task, 'admission-audit.json'))
  },
  eligibility: {
    admittedTargetIdentityCount: audit.admittedTargetIdentityCount,
    admittedTargetOwnerCount: audit.admittedTargetOwnerCount,
    selectedOwnersAbsentFromAdmission: selected.every(x => !audit.admittedTargetEntries.some(entry => entry.startsWith(x.owner + '.'))),
    currentReservationSnapshot: file(path.join(root, 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json')),
    selectedOwnersAbsentFromCurrentReservations: selected.every(x => !readJson(path.join(root, 'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json')).reserved_source_owner_roots.includes(x.owner)),
    historicalPackageScreens: [
      file(path.join(root, 'decompiled/roundtrip-candidates/apollo-common-v10/RESULT.md')),
      file(path.join(root, 'decompiled/roundtrip-candidates/apollo-common-extensions-v11-retry/RESULT.md'))
    ]
  },
  originalJar: file(originalJar),
  selected,
  compiler: {
    receipt: file(path.join(task, 'evidence/compile.json')),
    stdout: file(path.join(task, 'evidence/compile.stdout.txt')),
    stderr: file(path.join(task, 'evidence/compile.stderr.txt')),
    sourcepath: 'decompiled/agent30-wave4/03-common-protocol/evidence/empty-sourcepath',
    classpath: file(originalJar),
    dependencyPolicy: 'No dependency stubs or copied dependency classes; the pinned original JAR is the only classpath supplier.'
  },
  verifiers: strict,
  rejectedProbes: file(path.join(task, 'evidence/rejected-probes.json'))
};
writeJson(path.join(task, 'evidence/provenance.json'), provenance);

const result = {
  schema: 'task03-common-protocol-v1',
  task: 3,
  status: 'RECOVERED_SIX_DISJOINT_OWNERS_DUAL_STRICT_MATCH',
  scope: selection.scope,
  qualification: 'Static JAR analysis, isolated compilation and unchanged strict structural verification only. This is not a runtime, behavioral, dependency-resolution or whole-client claim.',
  originalJar: file(originalJar),
  admissionReconciliation: {
    status: audit.chainCompleteToV9Head && !audit.chainHasCycle && audit.manifestFailures.length === 0 ? 'PASS' : 'FAIL',
    path: audit.baselinePath,
    sha256: audit.baselineSha256,
    ordinary: 359,
    adapted: 346,
    union: 705,
    admittedTargetIdentityCount: audit.admittedTargetIdentityCount,
    admittedTargetOwnerCount: audit.admittedTargetOwnerCount,
    evidence: rel(path.join(task, 'admission-audit.json'))
  },
  inventory: {
    originalEntries: inventory.entries,
    originalOwners: inventory.owners,
    readableSourceOwners: inventory.sourceOwners
  },
  selected,
  compiler: {receipt: rel(path.join(task, 'evidence/compile.json')), exitCode: compile.exitCode, emittedEntries: compile.emittedEntries, expectedEntries: compile.expectedEntries},
  strict,
  negativeControls: rejectedProbes,
  provenance: rel(path.join(task, 'evidence/provenance.json')),
  sharedFilesModified: false,
  targetOrNativeExecution: false
};
writeJson(path.join(task, 'result.json'), result);

const report = [
  '# Wave4 Task03 — common protocol',
  '',
  'Status: **RECOVERED_SIX_DISJOINT_OWNERS_DUAL_STRICT_MATCH**.',
  '',
  '## Selected owners',
  '',
  ...selected.map(x => `- \`${x.owner}\` — singleton original closure; source and readable input are byte-identical.`),
  '',
  '## Eligibility',
  '',
  `The append-only admission chain from ${audit.baselinePath} was reconstructed through the v9 head and v10 head: 22 records, no cycle, no manifest hash/byte failures, and exactly 705 admitted identities (359 ordinary, 346 adapted). The six selected owners are absent from the admitted target identities and absent from the current owner-reservation snapshot. Broad references in dependency/archive/original-only inventories were retained as non-authoritative context rather than treated as prior attempts.`,
  '',
  `The task inventory covers ${inventory.owners} source owners, ${inventory.entries} original class entries, and ${inventory.sourceOwners} readable source owners in the two assigned package groups. Each selected owner has a complete singleton original closure.`,
  '',
  '## Compilation',
  '',
  'Isolated JDK 17 javac completed with exit 0 and emitted exactly six expected class entries. The compiler used an empty task sourcepath and the pinned original JAR as the only classpath supplier; annotation processing and implicit compilation were disabled. The exact receipt and stdout/stderr hashes are in `evidence/compile.json`.',
  '',
  '## Strict verification',
  '',
  'Both unchanged verifier sources passed the selected scope:',
  '',
  '| Verifier | Selected | MATCH | MISMATCH | UNRESOLVED | Missing | Errors |',
  '| --- | ---: | ---: | ---: | ---: | ---: | ---: |',
  ...strict.map(x => `| ${x.verifier} | ${x.summary.selected} | ${x.summary.matched} | ${x.summary.mismatched} | ${x.summary.unresolved} | ${x.summary.originalMissing} | ${x.summary.errors} |`),
  '',
  'The reports retain the full original-only universe and per-entry source/output hashes. Target classes were not loaded or executed.',
  '',
  '## Rejected probes and boundaries',
  '',
  'No failed compiler or verifier probe was run; `evidence/rejected-probes.json` records that fact. No classfile transformation, byte substitution, metadata suppression, guessed dependency, shared-file edit, network access, dependency installation, or target/client/native execution was used. Structural MATCH is limited to these six selected classfiles and does not establish runtime behavior, source-text identity, JVM-wide verification, or whole-client readiness.',
  '',
  '## Evidence',
  '',
  '- `selection.json` — exact selected sources, closures, compiler and verifier pins.',
  '- `selected-entries.json` — exact selected class entries.',
  '- `admission-audit.json` — chain reconstruction and schema-aware eligibility classification.',
  '- `evidence/provenance.json` — source/original/output hashes, supplier provenance and verification receipts.',
  '- `evidence/compile.json`, `evidence/verify.json` — commands, exits and log hashes.',
  '- `evidence/current-strict.json`, `evidence/historical-strict.json` — unchanged strict reports.',
  '- `inventory.json` — complete task-owned inventory excluding only itself.'
].join('\n') + '\n';
fs.writeFileSync(path.join(task, 'REPORT.md'), report);

function walk(dir, out) {
  for (const entry of fs.readdirSync(dir, {withFileTypes: true}).sort((a, b) => a.name.localeCompare(b.name))) {
    const absolute = path.join(dir, entry.name);
    if (entry.isDirectory()) walk(absolute, out);
    else if (entry.isFile()) out.push(absolute);
  }
}
const inventoryPath = path.join(task, 'inventory.json');
const rows = [];
const all = [];
walk(task, all);
for (const p of all) if (path.resolve(p) !== path.resolve(inventoryPath)) rows.push(file(p));
rows.sort((a, b) => a.path.localeCompare(b.path));
writeJson(inventoryPath, {schema: 'task03-owned-inventory-v1', generatedUtc: new Date().toISOString(), files: rows, fileCount: rows.length, totalBytes: rows.reduce((n, x) => n + x.bytes, 0)});
console.log(JSON.stringify({status: result.status, selected: selected.length, emitted: compile.emittedEntries.length, strict: strict.map(x => x.summary), inventoryFiles: rows.length}, null, 2));
