// Static follow-up only. Read repository inputs; write within this task directory.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import readline from 'node:readline';
import { spawnSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';

const out = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(out, '../../..');
const owners = JSON.parse(fs.readFileSync(path.join(out, 'owners.json'), 'utf8'));
const ids = JSON.parse(fs.readFileSync(path.join(out, 'registry-id-bytecode.json'), 'utf8'));
const write = (name, text) => fs.writeFileSync(path.join(out, name), text, 'utf8');
const json = (name, value) => write(name, JSON.stringify(value, null, 2) + '\n');
function parseCsv(line) {
  const row = []; let value = '', quoted = false;
  for (let i = 0; i < line.length; i++) {
    const c = line[i];
    if (c === '"') {
      if (quoted && line[i + 1] === '"') { value += '"'; i++; }
      else quoted = !quoted;
    } else if (c === ',' && !quoted) { row.push(value); value = ''; }
    else value += c;
  }
  row.push(value); return row;
}
function readCsv(name) {
  const lines = fs.readFileSync(path.join(out, name), 'utf8').trim().split(/\r?\n/);
  const header = parseCsv(lines.shift());
  return lines.filter(Boolean).map(line => Object.fromEntries(parseCsv(line).map((v, i) => [header[i], v])));
}
function csv(rows) {
  if (!rows.length) return '';
  const keys = Object.keys(rows[0]);
  const q = v => '"' + String(v ?? '').replaceAll('"', '""') + '"';
  return [keys.map(q).join(','), ...rows.map(r => keys.map(k => q(r[k])).join(','))].join('\n') + '\n';
}
const sites = readCsv('registry-constructors.csv');
const normalized = ids.map(r => {
  if (!/^[A-Z0-9]+(?:_[A-Z0-9]+)*$/.test(r.exact_literal_return ?? '')) throw new Error('Unexpected ID shape');
  return { ...r, case_format: 'UPPER_UNDERSCORE -> LOWER_HYPHEN', normalized_id: r.exact_literal_return.toLowerCase().replaceAll('_', '-'), constructor_site: sites.find(s => s.target_owner === r.owner) };
});
json('registry-id-normalization.json', normalized);
const unlinked = normalized.filter(r => r.existing_module_id === null);
write('registry-unlinked-summary.csv', csv(unlinked.map(r => ({ registry_owner: owners.registry, registry_method: r.constructor_site.source_method, registry_descriptor: r.constructor_site.source_descriptor, constructor_offset: r.constructor_site.offset, target_owner: r.owner, constructor_descriptor: r.constructor_site.target_descriptor, id_method: r.method, id_descriptor: r.descriptor, literal: r.exact_literal_return, normalized_id: r.normalized_id }))));

const javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe';
const jarPath = path.join(root, 'lunar-original.jar');
const commands = [];
function disassemble(owner, verbose = false) {
  const args = ['-classpath', jarPath, '-p', '-c', '-s', ...(verbose ? ['-v'] : []), owner.replaceAll('/', '.')];
  const result = spawnSync(javap, args, { encoding: 'utf8', maxBuffer: 16 * 1024 * 1024 });
  commands.push({ executable: javap, arguments: args, status: result.status, retained_output: 'bounded method/bootstrap excerpts; see supplemental-manifest.json' });
  if (result.status !== 0) throw new Error('javap failed: ' + owner + '\n' + result.stderr);
  return result.stdout.replaceAll('\r\n', '\n');
}
function methods(text) {
  const lines = text.split('\n'), starts = [];
  for (let i = 0; i < lines.length; i++) if (/^  \S.*\(.*\);$/.test(lines[i]) || /^  static \{\};$/.test(lines[i])) starts.push(i);
  return starts.map((start, i) => lines.slice(start, starts[i + 1] ?? lines.length).join('\n').replace(/\n\}\s*$/, '\n'));
}
const getIdProof = [];
for (const r of unlinked) {
  const text = disassemble(r.owner);
  const method = methods(text).find(m => m.startsWith('  public java.lang.String getId();\n'));
  if (!method || !method.includes('descriptor: ()Ljava/lang/String;')) throw new Error('getId missing: ' + r.owner);
  const match = method.match(/\n\s+0: ldc(?:_w)?\s+#\d+\s+\/\/ String (.*)\n\s+(?:2|3): areturn/);
  if (!match || match[1] !== r.exact_literal_return) throw new Error('Independent getId mismatch: ' + r.owner);
  getIdProof.push('OWNER ' + r.owner + '\nREGISTRY ' + owners.registry + '.' + r.constructor_site.source_method + r.constructor_site.source_descriptor + ' @ ' + r.constructor_site.offset + '\n' + method.trimEnd() + '\n');
}
write('javap/registry-unlinked-getId.txt', getIdProof.join('\n'));

const replayOwner = normalized.find(r => r.exact_literal_return === 'REPLAYMOD')?.owner;
if (!replayOwner) throw new Error('Exact REPLAYMOD ID absent');
const replay = methods(disassemble(replayOwner)).filter(m => m.startsWith('  public java.lang.String getId();') || m.includes(owners.availabilityBuilder + '.COCIOCRRHIIRIROIHICIROOIIHCHIR:'));
if (replay.length !== 2) throw new Error('Replay availability method selection failed');
write('javap/replay-availability.txt', 'OWNER ' + replayOwner + '\n\n' + replay.join('\n'));

const managerOwner = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const manager = methods(disassemble(managerOwner));
const telemetry = manager.filter(m => m.startsWith('  public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(java.lang.String, java.lang.String);') || m.includes('.trackFeatureAdoption:'));
if (telemetry.length !== 2) throw new Error('Telemetry method selection failed');
write('javap/adoption-telemetry.txt', 'OWNER ' + managerOwner + '\n\n' + telemetry.join('\n'));

const bootstrapRows = [];
const bootstrapPath = path.join(root, 'fabric-mod/build/deobfuscation/bytecode/bootstrap-linkage.csv');
let header, indexLine = 0;
for await (const line of readline.createInterface({ input: fs.createReadStream(bootstrapPath), crlfDelay: Infinity })) {
  indexLine++;
  if (!header) { header = parseCsv(line); continue; }
  if (!line.includes(',"' + owners.apolloAdapter + '",') && !line.includes(',"' + owners.registryBase + '",')) continue;
  const row = Object.fromEntries(parseCsv(line).map((v, i) => [header[i], v]));
  const wanted = row.source_class === owners.apolloAdapter ? ['13', '14'] : ['0'];
  if (wanted.includes(row.bootstrap_index)) bootstrapRows.push({ ...row, index_line: indexLine });
}
write('index-selected-bootstrap.csv', csv(bootstrapRows));
const expected = bootstrapRows.find(r => r.source_class === owners.apolloAdapter && r.bootstrap_index === '13' && r.kind === 'method_handle');
if (!expected || expected.target_name !== 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' || expected.target_descriptor !== '(Ljava/lang/String;Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Z') throw new Error('Dispatch bootstrap mismatch');
const bootstrapProof = [];
for (const [label, owner, wanted] of [['apolloAdapter', owners.apolloAdapter, [13, 14]], ['registryBase', owners.registryBase, [0]]]) {
  const verbose = disassemble(owner, true);
  const start = verbose.indexOf('\nBootstrapMethods:\n');
  if (start < 0) throw new Error('BootstrapMethods absent');
  const section = verbose.slice(start + 1).split(/\n(?=\S)/)[0];
  const lines = section.split('\n'), starts = [];
  for (let i = 0; i < lines.length; i++) if (/^  \d+:/.test(lines[i])) starts.push(i);
  for (let i = 0; i < starts.length; i++) {
    const number = Number(lines[starts[i]].match(/^  (\d+):/)[1]);
    if (!wanted.includes(number)) continue;
    const block = lines.slice(starts[i], starts[i + 1] ?? lines.length).join('\n');
    const handles = bootstrapRows.filter(r => r.source_class === owner && Number(r.bootstrap_index) === number && r.kind === 'method_handle');
    for (const h of handles) if (!block.includes(h.target_owner + '.' + h.target_name + ':' + h.target_descriptor)) throw new Error('Bootstrap original/index mismatch');
    bootstrapProof.push('OWNER ' + owner + '\nBootstrapMethods:\n' + block + '\n');
  }
}
if (bootstrapProof.length !== 3) throw new Error('Missing bootstrap proof');
write('javap/selected-bootstrap.txt', bootstrapProof.join('\n'));
json('supplemental-commands.json', commands);

const coverage = fs.readFileSync(path.join(root, 'fabric-mod/docs/generated/deobfuscation-links/module-coverage.csv'), 'utf8').trim().split(/\r?\n/);
const coverageHeader = parseCsv(coverage.shift());
const coverageRows = coverage.map(line => Object.fromEntries(parseCsv(line).map((v, i) => [coverageHeader[i], v])));
json('baseline-neu-coverage.json', coverageRows.find(r => r.moduleId === 'neu'));
const measurements = {
  registry_id_normalization: 'ASCII UPPER_UNDERSCORE -> LOWER_HYPHEN; all literals validated against ^[A-Z0-9]+(?:_[A-Z0-9]+)*$',
  registry_ids_tested: normalized.length,
  neu_normalized_matches: normalized.filter(r => r.normalized_id === 'neu').length,
  constructors_outside_existing_candidate_links: unlinked.length,
  unlinked_getId_methods_independently_verified_by_javap: getIdProof.length,
  ordinary_module_gate_callers_excluding_builder_bridges: 1,
  ordinary_module_gate_id: 'REPLAYMOD',
  selected_bootstrap_rows: bootstrapRows.length,
  original_jar_bootstrap_blocks_verified: bootstrapProof.length,
  supplemental_javap_invocations: commands.length,
  apollo_modules_baseline: coverageRows.length,
  native_identity_for_neu: null,
  new_neu_registration_links: 0,
};
json('supplemental-measurements.json', measurements);
const manifestPaths = ['registry-id-normalization.json', 'registry-unlinked-summary.csv', 'index-selected-bootstrap.csv', 'javap/registry-unlinked-getId.txt', 'javap/replay-availability.txt', 'javap/adoption-telemetry.txt', 'javap/selected-bootstrap.txt', 'supplemental-commands.json', 'baseline-neu-coverage.json', 'supplemental-measurements.json'];
const inputPaths = [bootstrapPath, path.join(root, 'decompiled/render-complete/readable', managerOwner + '.java')];
json('supplemental-manifest.json', [...manifestPaths.map(p => path.join(out, p)), ...inputPaths].map(p => {
  const bytes = fs.readFileSync(p);
  return { path: path.relative(root, p).replaceAll('\\', '/'), bytes: bytes.length, sha256: crypto.createHash('sha256').update(bytes).digest('hex') };
}));
console.log(JSON.stringify(measurements, null, 2));
