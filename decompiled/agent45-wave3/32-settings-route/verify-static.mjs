import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { fileURLToPath } from 'node:url';

const task = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(task, '../../..');
const readJson = name => JSON.parse(fs.readFileSync(path.isAbsolute(name) ? name : path.join(task, name), 'utf8'));
const sha256 = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const checks = [];
function check(id, condition, details = '') {
  checks.push({ id, passed: Boolean(condition), details });
}

const manifest = readJson('static-manifest.json');
const index = readJson('index-evidence.json');
const report = readJson(path.join(root, 'fabric-mod/build/deobfuscation/bytecode/report.json'));

check('jar-hash', manifest.jar.sha256 === report.input.sha256, `${manifest.jar.sha256} === ${report.input.sha256}`);
check('jar-size', manifest.jar.bytes === report.input.bytes, `${manifest.jar.bytes} === ${report.input.bytes}`);
check('vineflower-hash', manifest.vineflower.sha256 === '1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d');
check('index-hashes', index.index_hash_checks.every(x => x.match === true), 'all complete-index hashes match report.json');
check('index-complete', report.complete === true && report.counters.class_entries === 17432 && report.counters.parsed === 17432 && report.counters.failed === 0);

const expected = {
  bridge_descendants: 0,
  screen_descendants: 0,
  exact_setter_invocations: 0,
  exact_setter_bootstrap_handles: 0,
  bridge_field_writes: 1,
  factory_parameter_declarations_any_return: 1,
  declarations_mentioning_options_screen_type: 1,
  exact_factory_declarations: 1,
  exact_factory_code_providers: 0,
  exact_factory_invocations: 1,
  screen_allocations: 0,
};
for (const [name, value] of Object.entries(expected)) check(`measurement-${name}`, index.measurements[name] === value, `${index.measurements[name]} === ${value}`);

const original = manifest.original_classes;
check('seven-original-classes', original.length === 7, `count=${original.length}`);
for (const item of original) {
  const local = path.join(task, item.extracted_path.slice(task.length + 1));
  check(`original-hash-${item.entry}`, fs.existsSync(local) && sha256(local) === item.sha256);
}
for (const item of manifest.javap) check(`javap-${item.target}`, item.exit_code === 0 && fs.existsSync(path.join(task, item.output)) && sha256(path.join(task, item.output)) === item.sha256);

const routeJavap = fs.readFileSync(path.join(task, 'javap/main-menu-route.txt'), 'utf8');
const bridgeJavap = fs.readFileSync(path.join(task, 'javap/bridge-interface.txt'), 'utf8');
const holderJavap = fs.readFileSync(path.join(task, 'javap/bridge-holder.txt'), 'utf8');
const factoryPattern = /descriptor: \(Lcom\/moonsworth\/lunar\/CRRRHIIOROHIIOHRHHHRHOHIHCROHC\/ICOIIRIRRICCHHCCHRIHCHIROCOOHO\/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO\/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;\)Lcom\/moonsworth\/lunar\/CRRRHIIOROHIIOHRHHHRHOHIHCROHC\/ICOIIRIRRICCHHCCHRIHCHIROCOOHO\/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO\/HHIICHROIRHHCIRCIIOCOOHICCRIOC;/;
const factoryMatch = bridgeJavap.match(factoryPattern);
const factoryAt = factoryMatch?.index ?? -1;
const nextMember = factoryAt >= 0 ? bridgeJavap.indexOf('\n  public ', factoryAt + 10) : -1;
const factoryWindow = factoryAt >= 0 ? bridgeJavap.slice(factoryAt, nextMember >= 0 ? nextMember : factoryAt + 2000) : '';
check('route-settings-allocation', routeJavap.includes('iconst_3') && routeJavap.includes('iconst_0') && routeJavap.includes('lambda$static$3'));
check('route-factory-invocation', routeJavap.includes('invokeinterface') && routeJavap.includes('CRRRHIIOROHIIOHRHHHRHOHIHCROHC'));
check('bridge-abstract-factory', factoryAt >= 0 && factoryWindow.includes('flags: (0x0401) ACC_PUBLIC, ACC_ABSTRACT') && !factoryWindow.includes('Code:'));
check('holder-write-enable-order', holderJavap.includes('17: putstatic') && holderJavap.includes('41: invokeinterface') && holderJavap.indexOf('17: putstatic') < holderJavap.indexOf('41: invokeinterface'));

const result = {
  schema: 'agent45-wave3-task32-static-verification-v1',
  task: 32,
  status: checks.every(x => x.passed) ? 'PASS' : 'FAIL',
  target_execution: false,
  compiler_invoked: false,
  checks,
};
fs.writeFileSync(path.join(task, 'static-verification.json'), JSON.stringify(result, null, 2) + '\n');
console.log(JSON.stringify(result, null, 2));
if (result.status !== 'PASS') process.exitCode = 1;
