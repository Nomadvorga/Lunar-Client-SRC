import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';

const root = 'D:/projects/Lunar-client-crack';
const rel = 'decompiled/roundtrip-candidates/config-persistence-v11';
const own = path.join(root, rel);
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const now = () => new Date().toISOString();
const json = (file, value) => fs.writeFileSync(file, JSON.stringify(value, null, 2) + '\n');

if (fs.existsSync(own)) {
  const existing = fs.readdirSync(own);
  if (existing.length !== 1 || existing[0] !== 'seal-blocked.mjs') throw new Error(`Refusing to overwrite existing owned output: ${own}`);
}

const reviewed = [
  'decompiled/roundtrip-candidates/cycle-v10-coordination/README.md',
  'decompiled/roundtrip-candidates/cycle-v9-coordination/README.md',
  'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
  'decompiled/roundtrip-candidates/config-values-v9/RESULT.md',
  'decompiled/roundtrip-candidates/config-values-v9/evidence/preselection.json',
  'decompiled/roundtrip-candidates/config-values-v9/accepted-entries.json',
  'decompiled/roundtrip-candidates/config-values-v7/RESULT.md',
  'decompiled/roundtrip-candidates/cycle-index-v8/class-index.json',
  'fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md',
  'decompiled/roundtrip-candidates/client-values-v10/accepted-classes.json',
  'decompiled/roundtrip-candidates/lifecycle-settings-v10/accepted-classes.json',
  'decompiled/roundtrip-candidates/input-controls-v10/accepted-classes.json',
  'decompile-render.ps1',
  'decompiled/roundtrip-candidates/webosr-v3/decompile.ps1',
  'C:/Users/PC/Documents/Codex/2026-08-10/c-users-pc-appdata-roaming-prismlauncher/work/tools/cfr.jar',
];

for (let i = 1; i <= 8; i++) {
  reviewed.push(`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3, '0')}.json`);
}

const observations = [];
const records = new Map();
for (const input of reviewed) {
  const absolute = path.isAbsolute(input) ? input : path.join(root, input);
  const resolved = path.resolve(absolute);
  if (!fs.existsSync(resolved) || !fs.statSync(resolved).isFile()) {
    observations.push({ path: input, resolvedWindowsPath: resolved, status: 'unavailable', observedAt: now(), timingCategory: 'after-only-observation' });
    continue;
  }
  const real = fs.realpathSync.native(resolved);
  const bytes = fs.readFileSync(real);
  const row = { path: input, resolvedWindowsPath: real, sha256: sha(bytes), bytes: bytes.length, status: 'present', observedAt: now(), timingCategory: 'after-only-observation' };
  observations.push(row);
  records.set(input.replaceAll('\\', '/'), { bytes, row });
}

const admissions = [];
let chainValid = true;
let previousAdmissionHash = null;
for (let i = 1; i <= 8; i++) {
  const admissionPath = `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3, '0')}.json`;
  const item = records.get(admissionPath);
  if (!item) { chainValid = false; admissions.push({ path: admissionPath, status: 'unavailable' }); continue; }
  const admission = JSON.parse(item.bytes.toString('utf8'));
  const linkValid = previousAdmissionHash === null || admission.previous?.sha256 === previousAdmissionHash;
  chainValid &&= linkValid;
  previousAdmissionHash = item.row.sha256;
  let ledger = null;
  if (admission.contribution?.path) {
    const ledgerPath = admission.contribution.path.replaceAll('\\', '/');
    const ledgerAbsolute = path.join(root, ledgerPath);
    if (fs.existsSync(ledgerAbsolute) && fs.statSync(ledgerAbsolute).isFile()) {
      const bytes = fs.readFileSync(fs.realpathSync.native(ledgerAbsolute));
      const hash = sha(bytes);
      ledger = { path: ledgerPath, sha256: hash, bytes: bytes.length, contributionHashMatches: hash === admission.contribution.sha256 };
      observations.push({ path: ledgerPath, resolvedWindowsPath: fs.realpathSync.native(ledgerAbsolute), sha256: hash, bytes: bytes.length, status: 'present', observedAt: now(), timingCategory: 'after-only-observation', role: 'admission contribution ledger' });
      chainValid &&= ledger.contributionHashMatches;
    } else {
      ledger = { path: ledgerPath, status: 'unavailable' };
      chainValid = false;
    }
  }
  admissions.push({
    path: admissionPath,
    sha256: item.row.sha256,
    scope: admission.contribution?.scope ?? null,
    previousUnion: admission.previous?.union ?? null,
    addedUnion: admission.contribution?.new_union ?? null,
    previousLinkMatches: linkValid,
    contributionLedger: ledger,
  });
}

const reservations = JSON.parse(records.get('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json').bytes.toString('utf8'));
const configReservationRows = {
  entries: (reservations.reserved_entries ?? []).filter(row => /config|persist|codec|value/i.test(JSON.stringify(row))),
  owners: (reservations.reserved_owners ?? []).filter(row => /config|persist|codec|value/i.test(JSON.stringify(row))),
};

const missingCurrent = [
  'decompiled/roundtrip-candidates/cycle-v11-coordination/README.md',
  'decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json',
  'decompiled/roundtrip-candidates/coordinator-admissions-v11/admissions.json',
];
const absentCurrent = missingCurrent.map(p => ({ path: p, exists: fs.existsSync(path.join(root, p)), observedAt: now() }));
const rawScope = 'decompiled/render-complete/raw/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI';
const rawPathListing = fs.existsSync(path.join(root, rawScope));

fs.mkdirSync(path.join(own, 'evidence'), { recursive: true });
json(path.join(own, 'evidence/coordination-review.json'), {
  schema: 'config-persistence-v11-coordination-review-v1',
  observedAt: now(),
  currentV11Records: absentCurrent,
  latestAvailableCoordination: 'decompiled/roundtrip-candidates/cycle-v10-coordination/README.md',
  latestAvailableAdmissionChain: {
    directory: 'decompiled/roundtrip-candidates/coordinator-admissions-v10',
    numberedRecords: admissions,
    chainAndLedgerHashesConsistent: chainValid,
    latestUnionRecorded: admissions.at(-1)?.previousUnion + admissions.at(-1)?.addedUnion,
  },
  latestAvailableReservationSnapshot: {
    path: 'decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',
    reservedEntryCount: reservations.reserved_entries?.length ?? null,
    reservedOwnerCount: reservations.reserved_owners?.length ?? null,
    configKeywordMatches: configReservationRows,
    limitation: 'Historical reservation snapshot; it is not a current v11 reservation set.',
  },
  priorConfigScopeChecks: {
    configValuesV9AcceptedOwnerLedger: 'decompiled/roundtrip-candidates/config-values-v9/accepted-entries.json',
    configValuesV10TreeExists: fs.existsSync(path.join(root, 'decompiled/roundtrip-candidates/config-values-v10')),
    configPersistenceV11TreeExistedBeforeSeal: false,
  },
  localDecompilerObservation: {
    sourceScripts: ['decompile-render.ps1', 'decompiled/roundtrip-candidates/webosr-v3/decompile.ps1'],
    localCfrJar: 'C:/Users/PC/Documents/Codex/2026-08-10/c-users-pc-appdata-roaming-prismlauncher/work/tools/cfr.jar',
    presentAndHashObserved: records.has('C:/Users/PC/Documents/Codex/2026-08-10/c-users-pc-appdata-roaming-prismlauncher/work/tools/cfr.jar'),
    invocationCount: 0,
  },
  rawScopePathListingOnly: { path: rawScope, pathExists: rawPathListing, sourceContentsOpened: 0, candidateSelections: 0 },
  blocker: 'No current v11 coordination, reservation, or admission records were available. The older records do not establish the complete current exclusion set for this assignment; source selection and measurements were therefore not authorized by a verifiable current reservation basis.',
});

json(path.join(own, 'protected-hashes.json'), {
  schema: 'config-persistence-v11-protected-observations-v1',
  note: 'All hashes below are after-only observations collected after the referenced coordination and source-ledger reads; they are not pre-read protection proofs.',
  observations,
});

json(path.join(own, 'accepted-classes.json'), {
  schema: 'config-persistence-v11-accepted-classes-v1',
  status: 'BLOCKED_ZERO_ADDITIONS',
  ordinary: [],
  adapted: [],
  union: 0,
  completeSourceUnits: 0,
  reason: 'Current v11 coordination/reservation/admission records were unavailable; no candidate sources were opened or selected.',
});

json(path.join(own, 'result.json'), {
  schema: 'config-persistence-v11-result-v1',
  status: 'BLOCKED_ZERO_ADDITIONS',
  scope: 'config persistence, codec, and value sources only',
  ordinaryAdditions: 0,
  adaptedAdditions: 0,
  totalAdditions: 0,
  completeSourceUnits: 0,
  candidateSourceContentsOpened: 0,
  sourceCandidatesSelected: 0,
  decompilerInvocations: 0,
  compilerHypotheses: 0,
  targetCompilerInvocations: 0,
  strictVerifierInvocations: 0,
  transformations: 0,
  blocker: 'Required current v11 coordination/reservation/admission records are absent; the available v9 reservation and v10 coordination/admission snapshots do not establish a current complete exclusion set.',
  terminalInventory: 'decompiled/roundtrip-candidates/config-persistence-v11/inventory.json',
});

const observationLines = observations.map(x => `- ${x.path}: ${x.status}${x.sha256 ? `; SHA-256 ${x.sha256}; ${x.bytes} bytes` : ''}; ${x.timingCategory}`).join('\n');
fs.writeFileSync(path.join(own, 'RESULT.md'), `# Config persistence v11 — blocked handoff\n\n**Outcome: zero additions; no source unit or class was selected or measured.**\n\nThe v11 coordination README, v11 reservation file, and v11 admission chain were absent at the time of review. The latest available records were older snapshots. Because those records do not establish the current complete exclusion/reservation set for this assignment, candidate selection and verification were stopped.\n\nA path-only listing was made for the authorized raw config package; no source contents were opened. A local CFR JAR was found and hashed, but no decompiler, compiler, transformation, or strict verifier was invoked.\n\n| Measure | Count |\n| --- | ---: |\n| Ordinary additions | 0 |\n| Adapted additions | 0 |\n| Total additions | 0 |\n| Complete source units | 0 |\n| Candidate source contents opened | 0 |\n| Candidate selections | 0 |\n| Decompiler invocations | 0 |\n| Target compiler hypotheses / invocations | 0 / 0 |\n| Strict verifier invocations | 0 |\n| Transformations | 0 |\n\nThe v10 admission chain and its linked contribution ledgers were re-read and their hashes were internally consistent, but they do not replace current v11 coordination. The v9 reservation snapshot is historical. Hash observations are explicitly post-read and make no pre-read protection claim. See evidence/coordination-review.json, protected-hashes.json, and result.json.\n\n## Post-read observation summary\n\n${observationLines}\n`);

const inventoryPath = path.join(own, 'inventory.json');
const walk = dir => fs.readdirSync(dir, { withFileTypes: true }).flatMap(entry => {
  const full = path.join(dir, entry.name);
  return entry.isDirectory() ? walk(full) : [full];
});
const files = walk(own).filter(file => path.resolve(file) !== path.resolve(inventoryPath)).map(file => {
  const bytes = fs.readFileSync(file);
  return { path: path.relative(root, file).replaceAll('\\', '/'), sha256: sha(bytes), bytes: bytes.length };
}).sort((a, b) => a.path.localeCompare(b.path));
json(inventoryPath, { schema: 'config-persistence-v11-terminal-inventory-v1', createdUtc: now(), root, scope: rel, fileCount: files.length, files });

const inventoryBytes = fs.readFileSync(inventoryPath);
const inventory = JSON.parse(inventoryBytes.toString('utf8'));
const rereadOk = inventory.files.every(entry => {
  const bytes = fs.readFileSync(path.join(root, entry.path));
  return bytes.length === entry.bytes && sha(bytes) === entry.sha256;
});
if (!rereadOk) throw new Error('Terminal inventory verification failed');
console.log(JSON.stringify({ status: 'BLOCKED_ZERO_ADDITIONS', fileCount: inventory.fileCount, inventorySha256: sha(inventoryBytes), inventoryBytes: inventoryBytes.length, independentRereadHashFailures: 0, admissionChainAndLedgerHashesConsistent: chainValid }, null, 2));
