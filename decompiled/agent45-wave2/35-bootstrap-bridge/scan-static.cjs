'use strict';
// Inspection only: reads ZIP/classfile bytes, never loads target code.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const readline = require('readline');
const root = path.resolve(__dirname, '../../..');
const out = path.join(__dirname, 'evidence');
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const save = (name, data) => {
  const p = path.join(out, name);
  if (fs.existsSync(p)) throw new Error('Refusing to overwrite evidence: ' + p);
  fs.writeFileSync(p, JSON.stringify(data, null, 2) + '\n');
};
const owner = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const olderOwner = 'com/moonsworth/lunar/client/RHCIRCIHHHIORORHORCHCOIHCRHRHR';
const jar = fs.readFileSync(path.join(root, 'lunar-original.jar'));
let eocd = jar.length - 22;
while (eocd >= Math.max(0, jar.length - 65557) && jar.readUInt32LE(eocd) !== 0x06054b50) eocd--;
if (eocd < 0) throw new Error('ZIP end not found');
const entries = [];
let pos = jar.readUInt32LE(eocd + 16);
for (let i = 0; i < jar.readUInt16LE(eocd + 10); i++) {
  if (jar.readUInt32LE(pos) !== 0x02014b50) throw new Error('Bad ZIP central directory');
  const nameLength = jar.readUInt16LE(pos + 28);
  entries.push({ name: jar.toString('utf8', pos + 46, pos + 46 + nameLength), method: jar.readUInt16LE(pos + 10), size: jar.readUInt32LE(pos + 20), uncompressed: jar.readUInt32LE(pos + 24), local: jar.readUInt32LE(pos + 42) });
  pos += 46 + nameLength + jar.readUInt16LE(pos + 30) + jar.readUInt16LE(pos + 32);
}
function data(e) {
  const offset = e.local + 30 + jar.readUInt16LE(e.local + 26) + jar.readUInt16LE(e.local + 28);
  const b = jar.subarray(offset, offset + e.size);
  const r = e.method === 0 ? b : e.method === 8 ? zlib.inflateRawSync(b) : null;
  if (!r || r.length !== e.uncompressed) throw new Error('Invalid ZIP data: ' + e.name);
  return r;
}
function pool(b) {
  if (b.readUInt32BE(0) !== 0xcafebabe) throw new Error('Bad class magic');
  const count = b.readUInt16BE(8), cp = new Array(count);
  let p = 10;
  for (let i = 1; i < count; i++) {
    const tag = b[p++];
    if (tag === 1) { const n = b.readUInt16BE(p); p += 2; cp[i] = { tag, value: b.toString('utf8', p, p + n) }; p += n; }
    else if ([3, 4].includes(tag)) { cp[i] = { tag }; p += 4; }
    else if ([5, 6].includes(tag)) { cp[i] = { tag }; p += 8; i++; }
    else if ([7, 8, 16, 19, 20].includes(tag)) { cp[i] = { tag, a: b.readUInt16BE(p) }; p += 2; }
    else if ([9, 10, 11, 12, 17, 18].includes(tag)) { cp[i] = { tag, a: b.readUInt16BE(p), b: b.readUInt16BE(p + 2) }; p += 4; }
    else if (tag === 15) { cp[i] = { tag, kind: b[p], a: b.readUInt16BE(p + 1) }; p += 3; }
    else throw new Error('Unknown CP tag ' + tag);
  }
  return cp;
}
const constructorRefs = [], startRefs = [], exactStrings = [], oldRefs = [], ownerClassRefs = [];
let classCount = 0;
for (const entry of entries.filter(e => e.name.endsWith('.class'))) {
  const cp = pool(data(entry)); classCount++;
  const utf = i => cp[i]?.value;
  for (let i = 1; i < cp.length; i++) {
    const c = cp[i]; if (!c) continue;
    if (c.tag === 7 && utf(c.a) === owner) ownerClassRefs.push({ entry: entry.name, cp_index: i });
    if (c.tag === 8 && [owner, owner.replaceAll('/', '.'), olderOwner, olderOwner.replaceAll('/', '.')].includes(utf(c.a))) exactStrings.push({ entry: entry.name, cp_index: i, value: utf(c.a) });
    if (![10, 11].includes(c.tag)) continue;
    const targetOwner = utf(cp[c.a]?.a), nt = cp[c.b];
    const member = { entry: entry.name, cp_index: i, tag: c.tag, target_owner: targetOwner, target_name: utf(nt?.a), target_descriptor: utf(nt?.b) };
    if (targetOwner === owner && member.target_name === '<init>') constructorRefs.push(member);
    if (targetOwner === owner && member.target_name === 'start') startRefs.push(member);
    if (targetOwner === olderOwner) oldRefs.push(member);
  }
}
save('original-constant-pool-scan.json', {
  command: 'node decompiled/agent45-wave2/35-bootstrap-bridge/scan-static.cjs',
  jar_sha256: hash(jar), entry_count: entries.length, classes_parsed: classCount, failures: 0,
  coordinator: owner, constructor_methodrefs: constructorRefs, start_methodrefs: startRefs,
  exact_coordinator_string_constants: exactStrings, unmatched_namespace_methodrefs: oldRefs,
  coordinator_class_ref_count: ownerClassRefs.length, coordinator_class_refs: ownerClassRefs,
  limits: ['Constant-pool inventory, not execution/reachability.', 'No Methodref/InterfaceMethodref to this constructor also excludes a MethodHandle backed by such a reference in this archive.', 'Computed reflection, dynamically generated classes and external/version archives remain outside this negative claim.', 'ASCII names are decoded through UTF-8; no arbitrary string literals are exported.']
});
const genesis = 'decompiled/genesis/com/moonsworth/lunar';
const modern = 'decompiled/modern/com/moonsworth/lunar/RCOORCCHCORROOCRICIICHHOIOROOI/CIHOHRHCCIIHROIICOIICCHCHRHHOH/ORHIICHHOORORCHROCCICIIICCRHHI/IROORICIORORHHCIRCHOCRHIOOCHHR.java';
const sourceFiles = [
  'decompiled/agent45-wave2/README.md', 'fabric-mod/docs/deobfuscation/README.md',
  'fabric-mod/docs/deobfuscation/CORE-SYSTEMS.md',
  genesis + '/genesis/Genesis.java', genesis + '/genesis/ClientGameBootstrap.java',
  genesis + '/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI.java', genesis + '/genesis/CIHOHRHCCIIHROIICOIICCHCHRHHOH.java',
  genesis + '/CIORRIHHOHCOOOHRIIRORCORIIOIRH/OROIHROHIRIOOOCCICOOOICHRCOCHI.java',
  genesis + '/RORCHCRHRCIRHCHROIRCOCCICRHOIR/ORHIICHHOORORCHROCCICIIICCRHHI/RHCIRCIHHHIORORHORCHCOIHCRHRHR.java',
  'decompiled/genesis/versions.conf', 'decompiled/genesis/META-INF/MANIFEST.MF',
  modern, 'decompiled/modern/mixins.modern_bridge_combined.json',
  'decompiled/modern/mixins.modern_lunar_combined.json', 'decompiled/modern/META-INF/MANIFEST.MF',
  ...['CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', 'CRIHCRIRROOHHOHCCHOCIICHHIRRHR', 'OOOIOHCCCRHHIIRHHIORRIOIRORICO'].map(n => 'decompiled/render-complete/readable/com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/' + n + '.java'),
  'decompiled/render-complete/readable/com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
];
const sourceDir = path.join(out, 'source-snapshots');
if (fs.existsSync(sourceDir)) throw new Error('Fresh source destination required');
fs.mkdirSync(sourceDir);
const sourceRecords = sourceFiles.map((rel, i) => {
  const b = fs.readFileSync(path.join(root, rel));
  const dest = String(i).padStart(2, '0') + '-' + path.basename(rel);
  fs.writeFileSync(path.join(sourceDir, dest), b);
  return { path: rel, sha256: hash(b), bytes: b.length, snapshot: 'source-snapshots/' + dest };
});
const mixin = JSON.parse(fs.readFileSync(path.join(root, 'decompiled/modern/mixins.modern_bridge_combined.json'), 'utf8'));
const mixinName = 'ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR';
save('source-inputs.json', { sources: sourceRecords, bridge_config: { path: 'decompiled/modern/mixins.modern_bridge_combined.json', package: mixin.package, required: mixin.required, compatibilityLevel: mixin.compatibilityLevel, injector_defaults: mixin.injectors, mixin_entry: mixinName, membership_index: mixin.mixins.indexOf(mixinName), full_owner: mixin.package + '.' + mixinName }, caveat: 'These are pinned repository decompilation/resource bytes. No matching Genesis or modern original archive/classfile was supplied in this task scope; bytecode offsets for these source-only witnesses remain unknown.' });
(async () => {
  const csvPath = path.join(root, 'fabric-mod/build/deobfuscation/bytecode/references.csv');
  const r = readline.createInterface({ input: fs.createReadStream(csvPath), crlfDelay: Infinity });
  let number = 0, rows = 0;
  const direct = [], constructors = [], allocations = [], starts = [];
  for await (const line of r) {
    number++;
    if (number === 1) continue;
    rows++;
    if (!line.includes('"' + owner + '"')) continue;
    const cols = line.slice(1, -1).split('","');
    if (cols[8] !== owner) continue;
    const names = ['entry','source_class','source_method','source_descriptor','offset','opcode','kind','cp_index','target_owner','target_name','target_descriptor','line','bootstrap_index','handle_kind','dimensions'];
    const row = Object.fromEntries(names.map((name, i) => [name, cols[i]])); row.csv_line = number;
    if (row.target_name === '<init>') constructors.push(row);
    if (row.opcode === 'new') allocations.push(row);
    if (row.target_name === 'start') starts.push(row);
    if (row.target_name === '<init>' || row.opcode === 'new' || row.target_name === 'start') direct.push(row);
  }
  save('existing-reference-index-query.json', { input: 'fabric-mod/build/deobfuscation/bytecode/references.csv', query: { target_owner: owner, target_members: ['<init>','start'], also_opcode: 'new' }, row_count: rows, constructor_call_count: constructors.length, allocation_count: allocations.length, start_call_count: starts.length, rows: direct, caveat: 'Existing regenerable index; the independent original-class constant-pool scan corroborates the no-constructor-reference result.' });
  console.log(JSON.stringify({ classes_parsed: classCount, constructor_methodrefs: constructorRefs.length, source_snapshots: sourceRecords.length, bridge_config_membership_index: mixin.mixins.indexOf(mixinName), index_rows: rows, constructor_calls: constructors.length, allocations: allocations.length, start_calls: starts.length }));
})().catch(e => { console.error(e); process.exitCode = 1; });
