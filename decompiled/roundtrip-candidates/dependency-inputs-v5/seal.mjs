import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';

const root = process.cwd();
const dir = 'decompiled/roundtrip-candidates/dependency-inputs-v5';
const read = n => JSON.parse(fs.readFileSync(`${dir}/${n}`, 'utf8'));
const write = (n, o) => fs.writeFileSync(`${dir}/${n}`, `${JSON.stringify(o, null, 2)}\n`, { flag: 'wx' });
const hashCache = new Map();
async function sha(file) {
  const absolute = path.resolve(file);
  if (hashCache.has(absolute)) return hashCache.get(absolute);
  const h = crypto.createHash('sha256');
  for await (const chunk of fs.createReadStream(absolute)) h.update(chunk);
  const value = h.digest('hex'); hashCache.set(absolute, value); return value;
}
if (fs.existsSync(`${dir}/inventory.json`) || fs.existsSync(`${dir}/final-validation.json`)) throw new Error('existing terminal evidence: refuse reseal/replay');
const checks = [];
function check(name, ok) { if (!ok) throw new Error(`final check failed: ${name}`); checks.push({ name, passed: true }); }
const catalog = read('supplier-catalog.json');
const ready = read('local-supplier-catalog.json');
const search = read('search-receipt.json');
const platform = read('jdk-inputs.json');
check('one measured search succeeded', read('measurement-exit.json').exit_code === 0);
check('initial helper commands succeeded', read('command-receipts.json').length === 2 && read('command-receipts.json').every(r => r.exit_code === 0));
check('member correction commands succeeded', read('correction-command-receipts.json').length === 2 && read('correction-command-receipts.json').every(r => r.exit_code === 0));
check('failed publication attempt retained honestly', read('publication-command.json').exit_code === 1 && fs.statSync(`${dir}/publication.stderr.log`).size > 0);
check('corrected publication succeeded', read('publication-command-02.json').exit_code === 0 && read('publication-checks.json').passed === 11);
check('15 real and negative controls passed', read('validation.json').passed === 15 && read('validation.json').checks.every(c => c.passed));
check('85 derived readback checks passed', read('readback.json').passed === 85 && read('readback.json').checks.every(c => c.passed));
check('all five targets have admitted suppliers', catalog.targets.length === 5 && catalog.targets.every(t => t.suppliers.some(h => h.admissible_base)));
check('all 24 selected existing byte entries are pinned', ready.selected_existing_byte_suppliers.length === 24 && ready.selected_existing_byte_suppliers.every(s => /^[a-f0-9]{64}$/.test(s.archive_sha256) && /^[a-f0-9]{64}$/.test(s.class_sha256) && s.exact_base_entry_count === 1));
check('no new source matches', ready.new_source_matches.ordinary.length === 0 && ready.new_source_matches.adapted.length === 0);
check('no file or archive budget stop concealed', search.roots.every(r => !r.budget_stops?.length));
check('bounded skips preserved', search.archives.filter(a => a.status === 'NOT_READABLE_ZIP').length === 7 && search.archives.filter(a => a.status === 'ARCHIVE_SIZE_LIMIT').length === 7);
check('no selected class parse failures', [...catalog.targets, ...catalog.support_and_depth1_symbolic_closure].every(r => r.suppliers.every(h => !h.class_parse_failure)));
const expected = read('protected-hashes.json').expected;
const protectedRows = [];
for (const [file, expectedHash] of Object.entries(expected).sort()) {
  const hash = await sha(file); check(`protected unchanged ${file}`, hash === expectedHash);
  protectedRows.push({ path: file, sha256: hash, bytes: fs.statSync(file).size, unchanged: true });
}
const roots = new Map(search.roots.map(r => [r.alias, r.path_template]));
function resolveTemplate(p) {
  return p.replace('${WORKSPACE}', root).replace('${USERPROFILE}', process.env.USERPROFILE).replace('${APPDATA}', process.env.APPDATA);
}
const supplierRows = [];
for (const meta of catalog.archive_metadata) {
  const slash = meta.path.indexOf('/');
  const portable = `${roots.get(meta.path.slice(0, slash))}/${meta.path.slice(slash + 1)}`;
  const file = resolveTemplate(portable);
  const hash = await sha(file);
  check(`supplier final SHA ${meta.path}`, hash === meta.archive_sha256 && hash === meta.after_sha256);
  supplierRows.push({ path_template: portable, sha256: hash, bytes: fs.statSync(file).size });
}
for (const evidence of ready.source_evidence) check(`catalog evidence pin ${evidence.path}`, await sha(evidence.path) === evidence.sha256);
for (const pin of read('read-input-pins.json').pins) check(`read-only origin unchanged ${pin.path}`, await sha(pin.path) === pin.sha256);
const javaPath = (process.env.PATH ?? '').split(path.delimiter).map(p => path.join(p.replace(/^"|"$/g, ''), 'java.exe')).find(p => fs.existsSync(p));
if (!javaPath) throw new Error('selected installed Java not found in PATH');
const javaHome = path.dirname(path.dirname(javaPath));
for (const item of platform.inputs) {
  const file = path.join(javaHome, item.path_template.replace('${SELECTED_JDK}/', ''));
  check(`selected JDK final pin ${item.path_template}`, await sha(file) === item.sha256);
}
const auth10 = search.archives.filter(a => a.path.includes('/com.mojang/authlib/10.0.77/') || a.path.includes('/com/mojang/authlib/10.0.77/'));
check('real negative authlib10 session absence and PropertyMap presence', auth10.length === 2 && auth10.every(a => a.status === 'ZIP_ENUMERATED' && a.matched_requested_owners.includes('com/mojang/authlib/properties/PropertyMap') && !a.matched_requested_owners.includes('com/mojang/authlib/minecraft/MinecraftSessionService')));
const fixturePins = read('validation.json').checks.flatMap(c => c.evidence?.fixture_sha256 ? [c.evidence.fixture_sha256] : []);
const fixtures = fs.readdirSync(`${dir}/fixtures`).filter(n => n.endsWith('.zip')).sort();
check('four ZIP fixtures preserved', fixtures.length === 4);
for (const name of fixtures) check(`fixture durable byte identity ${name}`, fixturePins.includes(await sha(`${dir}/fixtures/${name}`)));
check('measured source snapshot preserved', await sha(`${dir}/source-snapshots/FindRecoveryDependencyInputsV5.measure-01.java`) === read('measurement-start.json').tool_sha256);
check('failed publication source snapshot preserved', await sha(`${dir}/source-snapshots/publish-catalog.attempt-01.mjs`) === read('publication-command.json').source_sha256);
check('corrected exporter source pin', await sha('fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java') === read('referrer-members-corrected.json').tool_sha256);
check('corrected publisher source pin', await sha(`${dir}/publish-catalog.mjs`) === read('publication-command-02.json').source_sha256);

write('final-protected-hashes.json', { schema: 'dependency-inputs-v5-final-protected-inputs', all_unchanged: true, inputs: protectedRows, supplier_archive_paths_rehashed: supplierRows.length, supplier_archives: supplierRows, node_runtime: { version: process.version, executable_sha256: await sha(process.execPath) }, platform_pin_timing: 'JDK image first hashed after the supplier measurement and verified again at seal; not a before/after measurement claim.' });
write('final-validation.json', { schema: 'dependency-inputs-v5-final-checks', passed: checks.length, checks, commands: [{ executable: 'node', arguments: [`${dir}/assess.mjs`], exit_code: 0, evidence: 'readback.json and closure-assessment.json' }, { executable: 'node', arguments: [`${dir}/seal.mjs`], purpose: 'read-only rehashes and terminal inventory; terminal console reports successful readback' }] });
function walk(directory) {
  return fs.readdirSync(directory, { withFileTypes: true }).flatMap(e => e.isDirectory() ? walk(`${directory}/${e.name}`) : [`${directory}/${e.name}`]);
}
const owned = [...walk(dir), 'fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java', 'fabric-mod/docs/deobfuscation/roundtrip/dependency-inputs-v5.md'].sort();
const personalPrefix = process.env.USERPROFILE?.replaceAll('\\', '/').toLowerCase();
for (const file of owned.filter(p => /\.(json|md|mjs|ps1|java|log)$/.test(p))) {
  const text = fs.readFileSync(file, 'utf8').replaceAll('\\\\', '/').replaceAll('\\', '/').toLowerCase();
  if (personalPrefix && text.includes(personalPrefix)) throw new Error(`unredacted profile path in ${file}`);
}
const artifacts = [];
for (const file of owned) artifacts.push({ path: file, bytes: fs.statSync(file).size, sha256: await sha(file) });
write('inventory.json', { schema: 'dependency-inputs-v5-terminal-inventory', excludes: [`${dir}/inventory.json`], ignored_build_outputs_claimed_durable: false, artifacts });
const inventoryHash = await sha(`${dir}/inventory.json`);
const verify = read('inventory.json');
if (verify.artifacts.length !== artifacts.length) throw new Error('terminal inventory count mismatch');
hashCache.clear();
for (const artifact of verify.artifacts) if (await sha(artifact.path) !== artifact.sha256) throw new Error('terminal inventory readback mismatch');
console.log(JSON.stringify({ result: `${dir}/RESULT.md`, primary_catalog_sha256: await sha(`${dir}/local-supplier-catalog.json`), inventory_path: `${dir}/inventory.json`, inventory_sha256: inventoryHash, durable_artifacts: artifacts.length, final_checks: checks.length, suppliers_rehashed: supplierRows.length, protected_inputs_unchanged: true }, null, 2));
