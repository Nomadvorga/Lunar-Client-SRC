const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');

const root = path.resolve(__dirname, '../../..');
const selected = 'com/moonsworth/lunar/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI.class';
const observations = [];
const contributions = [];
const classes = new Map();
function read(relative, expectedHash) {
  const bytes = fs.readFileSync(path.join(root, relative));
  const hash = crypto.createHash('sha256').update(bytes).digest('hex');
  if (expectedHash && hash !== expectedHash) throw new Error('Pinned hash mismatch: ' + relative);
  const json = JSON.parse(bytes.toString('utf8').replace(/^\uFEFF/, ''));
  observations.push({path: relative, bytes: bytes.length, sha256: hash, expected_hash_checked: !!expectedHash});
  return json;
}
function addManifest(relative, expectedHash) {
  const json = read(relative, expectedHash);
  const rows = [json.classes, json.accepted, json.entries, json.rows].find(Array.isArray);
  if (!Array.isArray(rows)) throw new Error('Unrecognized admission class array: ' + relative);
  const entries = rows.map(row => row.entry);
  if (entries.some(entry => typeof entry !== 'string' || !entry.endsWith('.class'))) {
    throw new Error('Invalid class entry in ' + relative);
  }
  for (const entry of entries) {
    const sources = classes.get(entry) || [];
    sources.push(relative);
    classes.set(entry, sources);
  }
  contributions.push({path: relative, entries: entries.length, selected_present: entries.includes(selected)});
  return json;
}

const v9path = 'decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json';
const v9 = read(v9path);
addManifest(v9.baseline.path, v9.baseline.sha256);
for (const contribution of v9.contributions) addManifest(contribution.path, contribution.sha256);
if (classes.size !== v9.current.union) throw new Error('v9 union mismatch: ' + classes.size);
let previousPath = v9path;
let previousHash = observations.find(row => row.path === v9path).sha256;
for (let n = 1; n <= 16; n++) {
  const relative = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-' + String(n).padStart(3, '0') + '.json';
  const admission = read(relative);
  if (admission.previous.path !== previousPath || admission.previous.sha256 !== previousHash) {
    throw new Error('Broken append-only chain: ' + relative);
  }
  addManifest(admission.contribution.path, admission.contribution.sha256);
  if (classes.size !== admission.current.union) throw new Error('Union mismatch at ' + relative + ': ' + classes.size);
  previousPath = relative;
  previousHash = observations.find(row => row.path === relative).sha256;
}
const result = {
  schema: 'task15-admission-membership-check-v1',
  selected_entry: selected,
  selected_admitted: classes.has(selected),
  admitted_unique_entries: classes.size,
  duplicate_entries: [...classes].filter(([, inputs]) => inputs.length > 1).map(([entry, inputs]) => ({entry, inputs})),
  contributions,
  input_pins: observations,
  qualification: 'Read-only class-membership reconstruction through admissions-016. Existing structural receipts were not replayed. Earlier v9 individual admission-chain links and whole historical source seals were not reaudited.'
};
fs.writeFileSync(path.join(__dirname, 'evidence/admission-membership.json'), JSON.stringify(result, null, 2) + '\n');
console.log(JSON.stringify({selected_admitted: result.selected_admitted, admitted_unique_entries: classes.size, manifests: contributions.length, duplicates: result.duplicate_entries.length}));
