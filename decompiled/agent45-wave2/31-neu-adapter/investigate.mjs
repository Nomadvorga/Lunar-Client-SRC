// Read-only analysis of repository inputs; outputs are confined to this directory.
import fs from 'node:fs';
import path from 'node:path';
import readline from 'node:readline';
import crypto from 'node:crypto';
import zlib from 'node:zlib';
import { spawnSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';

const out = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(out, '../../..');
const rel = p => path.relative(root, p).replaceAll('\\', '/');
const write = (p, data) => fs.writeFileSync(path.join(out, p), data, 'utf8');
const json = (p, data) => write(p, JSON.stringify(data, null, 2) + '\n');
const hash = data => crypto.createHash('sha256').update(data).digest('hex');
const index = path.join(root, 'fabric-mod/build/deobfuscation/bytecode');
const native = 'com/moonsworth/lunar/client/';
const components = native + 'OHICCRROROHOORIOHHOIHIHHIRCOHC/';
const registryRoot = native + 'OCOIRIOIHHHOOIRICRIOCRORIIOROI/';
const apolloRoot = native + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/'.repeat(4);
const owners = {
  neu: 'com/lunarclient/apollo/mods/impl/ModNeu',
  apolloInventory: 'com/lunarclient/apollo/mods/Mods',
  apolloManager: 'com/lunarclient/apollo/mods/ApolloModsManager',
  registry: registryRoot + 'OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC',
  registryBase: registryRoot + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  setRegistry: registryRoot + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
  availability: components + 'IHRRIHORRHOCOIOROOCIHROHHCOIRH',
  availabilityBuilder: components + 'IHRRIHORRHOCOIOROOCIHROHHCOIRH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  availabilityValue: components + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/COIRICIRIIORIRCORHOHICHOHHHRHO',
  utility: native + 'util/OCCCRIOCCCOCOHHROCOICRIIHCICIC',
  apolloAdapter: apolloRoot + 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  apolloStatus: apolloRoot + 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
  pipeline: 'com/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR',
  ichorApi: 'com/moonsworth/lunar/ichor/api/IchorAPI',
};
json('owners.json', owners);

function parseCsv(line) {
  const fields = []; let s = '', quoted = false;
  for (let i = 0; i < line.length; i++) {
    const c = line[i];
    if (c === '"') {
      if (quoted && line[i + 1] === '"') { s += '"'; i++; }
      else quoted = !quoted;
    } else if (c === ',' && !quoted) { fields.push(s); s = ''; }
    else s += c;
  }
  fields.push(s); return fields;
}
async function csv(p, visit, prefilter = () => true) {
  let header;
  const lines = readline.createInterface({ input: fs.createReadStream(p), crlfDelay: Infinity });
  let lineNo = 0;
  for await (const line of lines) {
    lineNo++;
    if (!header) { header = parseCsv(line); continue; }
    if (!line || !prefilter(line)) continue;
    const v = parseCsv(line);
    visit(Object.fromEntries(header.map((h, i) => [h, v[i] ?? ''])), lineNo);
  }
  return lineNo - 1;
}
function encodeCsv(rows) {
  if (!rows.length) return '';
  const keys = Object.keys(rows[0]);
  const quote = v => '"' + String(v ?? '').replaceAll('"', '""') + '"';
  return [keys.map(quote).join(','), ...rows.map(r => keys.map(k => quote(r[k])).join(','))].join('\n') + '\n';
}
const classes = [];
await csv(path.join(index, 'classes.csv'), r => classes.push(r));
const classMap = new Map(classes.map(r => [r.class, r]));
const known = [];
await csv(path.join(root, 'fabric-mod/docs/generated/deobfuscation-links/module-constructions.csv'), r => known.push(r));
const knownTargets = new Map(known.map(r => [r.target_owner, r.moduleId]));
const refs = [];
const filterOwners = new Set(Object.values(owners));
const needles = [...filterOwners].map(o => ',"' + o + '",');
const scanned = await csv(path.join(index, 'references.csv'), (r, lineNo) => {
  if (filterOwners.has(r.source_class) || filterOwners.has(r.target_owner)) refs.push({ ...r, index_line: lineNo });
}, line => needles.some(n => line.includes(n)));
const constructors = refs.filter(r => r.source_class === owners.registry && r.source_method === 'OOOCIICRRROIHORCROOOOOIRIHCHRO' && r.source_descriptor === '()Ljava/util/Set;' && r.target_name === '<init>');
const constructorOwners = new Set(constructors.map(r => r.target_owner));
write('registry-constructors.csv', encodeCsv(constructors.map(r => ({ ...r, existing_module_id: knownTargets.get(r.target_owner) ?? '' }))));
const queries = {
  neuAll: refs.filter(r => r.source_class === owners.neu || r.target_owner === owners.neu),
  registryAvailability: refs.filter(r => r.source_class === owners.registryBase && (r.source_method === 'ROIOOIHCHOICRHIOIICRIIHCOCCORR' || r.source_method.startsWith('lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR'))),
  availabilityBuilder: refs.filter(r => r.source_class === owners.availabilityBuilder),
  availabilityModuleCallers: refs.filter(r => r.target_owner === owners.availabilityBuilder && ['OCOCOCCRHCHOHCCHOROCHRHOIIIIRR', 'COCIOCRRHIIRIROIHICIROOIIHCHIR'].includes(r.target_name)),
  hasModule: refs.filter(r => (r.target_name === 'hasModule' && [owners.utility, owners.pipeline].includes(r.target_owner)) || (r.source_class === owners.utility && ['hasModule', '<clinit>', 'OOHCHRHRRIHOCCHOOICCRCRHRCRCOI'].includes(r.source_method))),
  apolloAdapter: refs.filter(r => r.source_class === owners.apolloAdapter),
  apolloStatus: refs.filter(r => r.source_class === owners.apolloStatus),
  registryFactory: refs.filter(r => r.source_class === owners.registry && r.source_method === 'OOOCIICRRROIHORCROOOOOIRIHCHRO'),
  pipelineIncoming: refs.filter(r => [owners.pipeline, owners.ichorApi].includes(r.target_owner)),
};
for (const [name, rows] of Object.entries(queries)) write('index-' + name + '.csv', encodeCsv(rows));

// ZIP and class parsing below only opens exact constructor/reference-derived entries.
// No classes are loaded, initialized, linked or executed.
const jarPath = path.join(root, 'lunar-original.jar');
const jar = fs.readFileSync(jarPath);
let end = jar.length - 22;
while (end >= Math.max(0, jar.length - 65557) && jar.readUInt32LE(end) !== 0x06054b50) end--;
if (end < 0) throw new Error('ZIP directory missing');
const count = jar.readUInt16LE(end + 10);
let zpos = jar.readUInt32LE(end + 16);
const entries = new Map();
for (let i = 0; i < count; i++) {
  if (jar.readUInt32LE(zpos) !== 0x02014b50) throw new Error('Bad ZIP directory');
  const method = jar.readUInt16LE(zpos + 10), size = jar.readUInt32LE(zpos + 20);
  const nl = jar.readUInt16LE(zpos + 28), el = jar.readUInt16LE(zpos + 30), cl = jar.readUInt16LE(zpos + 32);
  const offset = jar.readUInt32LE(zpos + 42), name = jar.toString('utf8', zpos + 46, zpos + 46 + nl);
  entries.set(name, { method, size, offset });
  zpos += 46 + nl + el + cl;
}
function entry(name) {
  const e = entries.get(name); if (!e) return null;
  const at = e.offset + 30 + jar.readUInt16LE(e.offset + 26) + jar.readUInt16LE(e.offset + 28);
  const b = jar.subarray(at, at + e.size);
  if (e.method === 0) return b;
  if (e.method === 8) return zlib.inflateRawSync(b);
  throw new Error('Unsupported ZIP method');
}
function parseClass(b) {
  let p = 0;
  const u1 = () => b[p++];
  const u2 = () => { const v = b.readUInt16BE(p); p += 2; return v; };
  const u4 = () => { const v = b.readUInt32BE(p); p += 4; return v; };
  if (u4() !== 0xcafebabe) throw new Error('Class magic');
  const minor = u2(), major = u2(), cp = Array(u2());
  for (let i = 1; i < cp.length; i++) {
    const tag = u1();
    if (tag === 1) { const n = u2(); cp[i] = { tag, value: b.toString('utf8', p, p + n) }; p += n; }
    else if ([3, 4].includes(tag)) { cp[i] = { tag, value: u4() }; }
    else if ([5, 6].includes(tag)) { p += 8; cp[i] = { tag }; i++; }
    else if ([7, 8, 16, 19, 20].includes(tag)) cp[i] = { tag, index: u2() };
    else if ([9, 10, 11, 12, 17, 18].includes(tag)) cp[i] = { tag, a: u2(), b: u2() };
    else if (tag === 15) cp[i] = { tag, a: u1(), b: u2() };
    else throw new Error('Unsupported CP tag ' + tag);
  }
  const utf = i => cp[i]?.value;
  const clazz = i => utf(cp[i]?.index);
  const access = u2(), name = clazz(u2()), superName = clazz(u2());
  const interfaces = Array.from({ length: u2() }, () => clazz(u2()));
  function attrs(codeAllowed) {
    const result = [];
    for (let i = 0, n = u2(); i < n; i++) {
      const name = utf(u2()), len = u4(), start = p;
      if (codeAllowed && name === 'Code') {
        const maxStack = u2(), maxLocals = u2(), codeLength = u4();
        const code = b.subarray(p, p + codeLength); p += codeLength;
        result.push({ name, maxStack, maxLocals, code });
      }
      p = start + len;
    }
    return result;
  }
  const fields = [];
  for (let i = 0, n = u2(); i < n; i++) { fields.push({ access: u2(), name: utf(u2()), descriptor: utf(u2()) }); attrs(false); }
  const methods = [];
  for (let i = 0, n = u2(); i < n; i++) { const m = { access: u2(), name: utf(u2()), descriptor: utf(u2()) }; m.attrs = attrs(true); methods.push(m); }
  attrs(false);
  if (p !== b.length) throw new Error('Class trailing bytes');
  return { minor, major, access, name, superName, interfaces, fields, methods, cp };
}
const parsed = new Map();
function exactClass(owner) {
  if (parsed.has(owner)) return parsed.get(owner);
  const b = entry(owner + '.class'); if (!b) return null;
  const c = parseClass(b), expected = classMap.get(owner)?.sha256;
  if (expected && hash(b) !== expected) throw new Error('Class hash differs from index: ' + owner);
  parsed.set(owner, c); return c;
}
const identity = [];
for (const owner of constructorOwners) {
  const c = exactClass(owner);
  for (const method of c.methods.filter(m => m.name === 'getId' && m.descriptor === '()Ljava/lang/String;')) {
    const code = method.attrs.find(a => a.name === 'Code')?.code;
    let cpIndex;
    if (code?.length === 3 && code[0] === 0x12 && code[2] === 0xb0) cpIndex = code[1];
    if (code?.length === 4 && code[0] === 0x13 && code[3] === 0xb0) cpIndex = code.readUInt16BE(1);
    const str = c.cp[cpIndex];
    identity.push({ owner, method: method.name, descriptor: method.descriptor, code_hex: code?.toString('hex'), constant_pool_index: cpIndex ?? null, exact_literal_return: str?.tag === 8 ? c.cp[str.index].value : null, existing_module_id: knownTargets.get(owner) ?? null, class_sha256: classMap.get(owner)?.sha256 });
  }
}
json('registry-id-bytecode.json', identity);
const availabilityCallers = [...new Set(queries.availabilityModuleCallers.map(r => r.source_class))];
const missingClasses = [owners.pipeline, owners.ichorApi].map(owner => ({ owner, in_classes_index: classMap.has(owner), in_original_jar: entries.has(owner + '.class') }));
json('external-boundary.json', missingClasses);
const selected = new Set([...Object.values(owners), ...constructorOwners, ...availabilityCallers]);
write('selected-classes.csv', encodeCsv(classes.filter(c => selected.has(c.class))));
const declarations = [];
await csv(path.join(index, 'methods.csv'), r => { if (selected.has(r.class) || selected.has(r.owner)) declarations.push(r); }, line => [...selected].some(o => line.startsWith('"' + o + '.class",')));
write('selected-methods.csv', encodeCsv(declarations));
const sourceManifest = [];
for (const owner of selected) {
  const sourceOwner = owner.split('$')[0];
  const p = path.join(root, 'decompiled/render-complete/readable', sourceOwner + '.java');
  if (!fs.existsSync(p) || sourceManifest.some(r => r.path === rel(p))) continue;
  const b = fs.readFileSync(p); sourceManifest.push({ path: rel(p), sha256: hash(b), bytes: b.length });
}
json('source-manifest.json', sourceManifest);
const javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe';
const commands = [];
fs.mkdirSync(path.join(out, 'javap'), { recursive: true });
for (const [label, owner] of Object.entries(owners)) {
  if (!classMap.has(owner) || label === 'availability') continue;
  const args = ['-classpath', jarPath, '-p', '-c', '-s', ...(label === 'neu' ? ['-v'] : []), owner.replaceAll('/', '.')];
  const command = { executable: javap, arguments: args, output: rel(path.join(out, 'javap', label + '.txt')) };
  const result = spawnSync(javap, args, { encoding: 'utf8', maxBuffer: 16 * 1024 * 1024 });
  command.status = result.status;
  commands.push(command);
  write('javap/' + label + '.txt', result.stdout + (result.stderr ? '\nSTDERR:\n' + result.stderr : ''));
  if (result.status !== 0) throw new Error('javap failed: ' + label);
}
json('commands.json', commands);
const inputs = [jarPath, path.join(index, 'classes.csv'), path.join(index, 'methods.csv'), path.join(index, 'references.csv'), path.join(root, 'fabric-mod/docs/generated/deobfuscation-links/module-constructions.csv'), path.join(root, 'fabric-mod/docs/generated/deobfuscation-links/module-coverage.csv'), path.join(root, 'fabric-mod/docs/generated/native-module-traces.csv')];
const inputManifest = [];
for (const p of inputs) {
  const sha = crypto.createHash('sha256');
  for await (const chunk of fs.createReadStream(p)) sha.update(chunk);
  inputManifest.push({ path: rel(p), bytes: fs.statSync(p).size, sha256: sha.digest('hex') });
}
json('input-manifest.json', inputManifest);
const summary = {
  reference_rows_scanned: scanned,
  classes_index_rows: classes.length,
  registry_constructor_sites: constructors.length,
  registry_constructor_owners: constructorOwners.size,
  previously_matched_constructor_sites: constructors.filter(r => knownTargets.has(r.target_owner)).length,
  other_constructor_sites: constructors.filter(r => !knownTargets.has(r.target_owner)).length,
  direct_getId_methods: identity.length,
  exact_literal_getId_returns: identity.filter(i => i.exact_literal_return !== null).length,
  neu_literal_getId_returns: identity.filter(i => i.exact_literal_return?.toLowerCase() === 'neu').length,
  neu_incoming_index_references: queries.neuAll.filter(r => r.source_class !== owners.neu).length,
  availability_module_gate_callers: availabilityCallers.length,
  parsed_constructor_class_files: parsed.size,
  queries: Object.fromEntries(Object.entries(queries).map(([k, v]) => [k, v.length])),
  javap_outputs: commands.length,
  selected_method_declarations: declarations.length,
  external: missingClasses,
};
json('measurements.json', summary);
console.log(JSON.stringify(summary, null, 2));
