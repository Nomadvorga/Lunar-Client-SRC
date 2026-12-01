'use strict';
const r = require('./recover.cjs');
const fs = require('fs');
const path = require('path');
const owners = [
  'com/moonsworth/lunar/client/util/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com/moonsworth/lunar/client/util/COCICIOHOOIIHHHIRCHORHIIHOHRIR',
  'com/moonsworth/lunar/client/util/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com/moonsworth/lunar/client/util/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',
];
const skippedLinks = [];
function walk(p) {
  if (!r.exists(p)) return [];
  const out = [];
  for (const e of fs.readdirSync(r.abs(p), {withFileTypes: true})) {
    const f = path.join(p, e.name);
    if (e.isSymbolicLink()) { skippedLinks.push(r.rel(f)); continue; }
    if (e.isDirectory()) out.push(...walk(f));
    else if (e.isFile()) out.push(f);
  }
  return out;
}
function scan(x, key, out) {
  if (typeof x === 'string') {
    if (owners.some(o => x.replaceAll('\\', '/').includes(o))) out.push({field: key, value: x.length > 1000 ? x.slice(0, 1000) : x});
  } else if (Array.isArray(x)) x.forEach((v, i) => scan(v, key + '[' + i + ']', out));
  else if (x && typeof x === 'object') for (const [k, v] of Object.entries(x)) {
    if (!['original_only', 'originalOnly', 'text', 'sourceText', 'allEntries', 'jarEntries'].includes(k)) scan(v, key + '.' + k, out);
  }
}
const references = [];
const metadataRoots = ['decompiled/agent45-wave2', 'decompiled/agent45-wave3', 'decompiled/roundtrip-candidates'];
for (const base of metadataRoots) for (const p of walk(base)) {
  const f = r.rel(p);
  if (!f.endsWith('.json') || f.startsWith(r.task + '/') || /\/(?:verified-source-bundle[^/]*|payload|objects|sources|protected[^/]*|dependencies)\//i.test(f) || r.bytes(p) > 12e6) continue;
  const hits = [];
  try {
    const text = r.read(p);
    if (!owners.some(o => text.includes(o) || text.includes(o.replaceAll('/', '\\\\')))) continue;
    scan(JSON.parse(text), '', hits);
  } catch { continue; }
  if (hits.length) references.push({...r.pin(p), hits});
}
const outputs = [];
for (const base of ['fabric-mod/build', ...metadataRoots]) for (const p of walk(base)) {
  const f = r.rel(p);
  if (f.startsWith(r.task + '/') || f.startsWith(r.build + '/')) continue;
  if (f.endsWith('.class') && owners.some(o => f.endsWith('/' + o + '.class') || f.includes('/' + o + '$'))) outputs.push(r.pin(p));
}
r.write(r.task + '/evidence/replacement-history-scan.json', {
  owners, references, outputs, skipped_symlinks: [...new Set(skippedLinks)],
  previous_read_only_scan_failure: 'Initial broad output walk stopped at fabric-mod/build/deobfuscation/annotation-self-test/run-10080788793434547914/junction; no target or evidence was written by that failed scan. This scan records and skips symlinks.',
  qualification: 'Exact owner strings outside original_only and source text. References are leads; dispositions must inspect accepted selections, selected strict results and output purposes. Sealed payload/object/protected trees and JSON files over 12 MB are outside this bounded metadata scan.',
});
console.log(JSON.stringify({reference_count: references.length, output_count: outputs.length, outputs, skipped_symlink_count: new Set(skippedLinks).size}, null, 2));
