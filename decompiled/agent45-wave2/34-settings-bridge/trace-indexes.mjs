import fs from 'node:fs';
import path from 'node:path';
import readline from 'node:readline';
import crypto from 'node:crypto';
import { fileURLToPath } from 'node:url';

const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '../../..');
const out = path.dirname(fileURLToPath(import.meta.url));
const index = path.join(root, 'fabric-mod/build/deobfuscation/bytecode');
const A = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC';
const B = `${A}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`;
const holder = `${A}/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`;
const screen = `${A}/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHIICHROIRHHCIRCIIOCOOHICCRIOC`;
const parent = `${A}/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI`;
const route = 'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO';
const webBase = 'com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const dispatcher = `${webBase}/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO`;
const navigation = `${webBase}/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO`;
const setterName = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const factoryName = 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC';
const setterDescriptor = `(L${B};)V`;
const factoryDescriptor = `(L${parent};)L${screen};`;
const field = 'IRIRROCOOOIICCOOORRRRRCOHCIOOO';
const targetClasses = new Set([B, holder, screen, parent, route, dispatcher, navigation]);

function parseCsv(line) {
  const row = []; let part = ''; let quoted = false;
  for (let i = 0; i < line.length; i++) {
    const c = line[i];
    if (c === '"') {
      if (quoted && line[i + 1] === '"') { part += '"'; i++; }
      else quoted = !quoted;
    } else if (c === ',' && !quoted) { row.push(part); part = ''; }
    else part += c;
  }
  row.push(part); return row;
}

const files = {};
async function scan(name, retain) {
  const full = path.join(index, name);
  const digest = crypto.createHash('sha256');
  const stream = fs.createReadStream(full); stream.on('data', chunk => digest.update(chunk));
  const lines = readline.createInterface({ input: stream, crlfDelay: Infinity });
  let headers; let lineNumber = 0; let count = 0; const kept = [];
  for await (const line of lines) {
    lineNumber++;
    if (!headers) { headers = parseCsv(line); continue; }
    if (!line) continue;
    count++;
    if (!retain.pre || retain.pre(line)) {
      const values = parseCsv(line);
      const row = Object.fromEntries(headers.map((h, i) => [h, values[i] ?? '']));
      if (retain.test(row)) kept.push({ index_line: lineNumber, ...row });
    }
  }
  files[name] = { path: path.relative(root, full).replaceAll('\\', '/'), rows: count, sha256: digest.digest('hex') };
  return kept;
}

const classes = await scan('classes.csv', { test: r => targetClasses.has(r.class) });
const inheritanceAll = await scan('inheritance.csv', { test: () => true });
const descendantSet = seed => {
  const set = new Set([seed]); let changed = true;
  while (changed) {
    changed = false;
    for (const r of inheritanceAll) if (set.has(r.target) && !set.has(r.class)) { set.add(r.class); changed = true; }
  }
  set.delete(seed); return [...set];
};
const bridgeDescendants = descendantSet(B);
const screenDescendants = descendantSet(screen);
const methods = await scan('methods.csv', {
  pre: l => l.includes(parent) || [...targetClasses].some(c => l.includes(`"${c}"`)),
  test: r => targetClasses.has(r.class) || r.descriptor.includes(`L${screen};`) || (r.name === factoryName && r.descriptor.startsWith(`(L${parent};)`)),
});
const references = await scan('references.csv', {
  pre: l => l.includes(B) || l.includes(holder) || l.includes(screen) || l.includes(route),
  test: r => (r.target_owner === holder && (r.target_name === field || (r.target_name === setterName && r.target_descriptor === setterDescriptor)))
    || (r.target_name === factoryName && r.target_descriptor === factoryDescriptor)
    || r.target_owner === screen
    || (r.target_owner === B && ['new', 'checkcast', 'instanceof'].includes(r.opcode))
    || r.source_class === route,
});
const bootstrap = await scan('bootstrap-linkage.csv', { pre: l => l.includes(route) || l.includes(B) || l.includes(screen), test: () => true });
const report = JSON.parse(fs.readFileSync(path.join(index, 'report.json'), 'utf8'));
const checks = Object.entries(files).map(([name, data]) => ({ name, expected: report.artifacts[name]?.sha256, actual: data.sha256, match: report.artifacts[name]?.sha256 === data.sha256 }));
const proof = {
  scope: 'All rows of existing original main-JAR indexes; no target execution or runtime dispatch claim',
  identities: { bridge: B, holder, screen, parent, route, dispatcher, navigation, setterName, setterDescriptor, factoryName, factoryDescriptor, field },
  files, index_hash_checks: checks,
  measurements: {
    bridge_descendants: bridgeDescendants.length,
    screen_descendants: screenDescendants.length,
    exact_setter_invocations: references.filter(r => r.target_owner === holder && r.target_name === setterName && r.target_descriptor === setterDescriptor && r.kind === 'invoke').length,
    exact_setter_bootstrap_handles: bootstrap.filter(r => r.target_owner === holder && r.target_name === setterName && r.target_descriptor === setterDescriptor && r.kind === 'method_handle').length,
    bridge_field_writes: references.filter(r => r.target_owner === holder && r.target_name === field && r.kind === 'field_write').length,
    factory_parameter_declarations_any_return: methods.filter(r => r.name === factoryName && r.descriptor.startsWith(`(L${parent};)`)).length,
    declarations_mentioning_options_screen_type: methods.filter(r => r.descriptor.includes(`L${screen};`)).length,
    exact_factory_declarations: methods.filter(r => r.name === factoryName && r.descriptor === factoryDescriptor).length,
    exact_factory_code_providers: methods.filter(r => r.name === factoryName && r.descriptor === factoryDescriptor && r.has_code === 'true').length,
    exact_factory_invocations: references.filter(r => r.target_name === factoryName && r.target_descriptor === factoryDescriptor && r.kind === 'invoke').length,
    screen_allocations: references.filter(r => r.target_owner === screen && r.opcode === 'new').length,
  },
  bridge_descendants: bridgeDescendants, screen_descendants: screenDescendants,
  classes, methods,
  relevant_inheritance: inheritanceAll.filter(r => targetClasses.has(r.class) || targetClasses.has(r.target)),
  references, bootstrap,
};
fs.writeFileSync(path.join(out, 'index-evidence.json'), JSON.stringify(proof, null, 2) + '\n');
console.log(JSON.stringify({ measurements: proof.measurements, index_hash_checks: checks, class_count: classes.length, method_rows_retained: methods.length, reference_rows_retained: references.length, bootstrap_rows_retained: bootstrap.length }, null, 2));
