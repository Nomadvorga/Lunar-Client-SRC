// Static evidence extraction only. Does not import or execute target classes.
const fs = require('node:fs');
const path = require('node:path');
const readline = require('node:readline');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const tab = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCCHCOOHHRCRCCOROCHHCHRIIRCIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
function csv(line) {
  const result = []; let value = '', quoted = false;
  for (let i = 0; i < line.length; i++) {
    if (line[i] === '"') {
      if (quoted && line[i + 1] === '"') { value += '"'; i++; }
      else quoted = !quoted;
    } else if (line[i] === ',' && !quoted) { result.push(value); value = ''; }
    else value += line[i];
  }
  result.push(value); return result;
}
async function extract(name, match) {
  const input = path.join(root, 'fabric-mod/build/deobfuscation/bytecode', name);
  const output = []; let header, lineNumber = 0;
  for await (const line of readline.createInterface({ input: fs.createReadStream(input), crlfDelay: Infinity })) {
    lineNumber++;
    if (!header) { header = csv(line); continue; }
    if (!line.includes('HCCHCOOHHRCRCCOROCHHCHRIIRCIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC')) continue;
    const values = csv(line), row = { index_line: lineNumber };
    header.forEach((key, i) => row[key] = values[i]);
    if (!match || match(row)) output.push(row);
  }
  return output;
}
(async () => {
  const [references, methods, classes, bootstraps] = await Promise.all([
    extract('references.csv'), extract('methods.csv'), extract('classes.csv'), extract('bootstrap-linkage.csv')
  ]);
  const externalCalls = references.filter(r => r.kind === 'invoke' && r.source_class !== tab && r.target_owner === tab);
  const data = { tabOwner: tab, references, externalCalls, methods, classes, bootstraps };
  fs.writeFileSync(path.join(__dirname, 'tab-index-evidence.json'), JSON.stringify(data, null, 2) + '\n');
  console.log(JSON.stringify({ rows: { references: references.length, externalCalls: externalCalls.length, methods: methods.length, classes: classes.length, bootstraps: bootstraps.length }, externalCalls }, null, 2));
})().catch(e => { console.error(e); process.exitCode = 1; });
