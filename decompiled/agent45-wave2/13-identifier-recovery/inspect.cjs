'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const root = path.resolve(__dirname, '../../..');
process.chdir(root);
const own = 'decompiled/agent45-wave2/13-identifier-recovery';
const evidence = `${own}/evidence`;
fs.mkdirSync(evidence, { recursive: true });
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const pins = [];
function readJson(p) {
  const bytes = fs.readFileSync(p);
  pins.push({path:p, bytes:bytes.length, sha256:sha(bytes)});
  return JSON.parse(bytes.toString('utf8').replace(/^\uFEFF/, ''));
}
function rows(j) {
  for (const k of ['classes','accepted','entries','rows']) if (Array.isArray(j[k])) return j[k];
  throw new Error('No admission rows');
}
const admitted = new Map();
function add(p, expected) {
  const j = readJson(p);
  if (expected && pins.at(-1).sha256 !== expected) throw new Error(`Manifest hash mismatch ${p}`);
  for (const r of rows(j)) {
    const entry = r.entry ?? r.original_member ?? `${r.owner}.class`;
    if (admitted.has(entry)) throw new Error(`Duplicate admission ${entry}`);
    admitted.set(entry, {manifest:p, classification:r.pipeline ?? r.classification ?? r.role});
  }
}
const v9 = readJson('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
add(v9.baseline.path, v9.baseline.sha256);
for (const c of v9.contributions) add(c.path, c.sha256);
const v10Dir = 'decompiled/roundtrip-candidates/coordinator-admissions-v10';
const manifestNames = fs.readdirSync(v10Dir).filter(n => /^admissions-\d+\.json$/.test(n)).sort();
for (const n of manifestNames) {
  const j = readJson(`${v10Dir}/${n}`);
  add(j.contribution.path, j.contribution.sha256);
  if (admitted.size !== j.current.union) throw new Error(`Admission count mismatch at ${n}`);
}
const jarTool = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/jar.exe';
const listed = cp.spawnSync(jarTool, ['--list','--file','lunar-original.jar'], {encoding:'utf8', maxBuffer:16*1024*1024});
if (listed.status !== 0) throw new Error(listed.stderr);
const entries = listed.stdout.split(/\r?\n/).filter(Boolean);
const entrySet = new Set(entries);
const identifier = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR';
const handle = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO';
const identifierType = identifier.replaceAll('/', '.');
const candidates = [];
function walk(p) {
  for (const d of fs.readdirSync(p, {withFileTypes:true})) {
    const file = `${p}/${d.name}`;
    if (d.isDirectory()) walk(file);
    else if (d.name.endsWith('.java')) {
      const b = fs.readFileSync(file);
      if (!b.includes(Buffer.from(identifierType))) continue;
      const owner = file.slice('decompiled/render-complete/raw/'.length, -5);
      const closure = entries.filter(e => e === `${owner}.class` || (e.startsWith(`${owner}$`) && e.endsWith('.class')));
      candidates.push({owner, source:file, bytes:b.length, admitted:closure.some(e=>admitted.has(e)), closure});
    }
  }
}
walk('decompiled/render-complete/raw/com/moonsworth/lunar/client');
candidates.sort((a,b)=>a.bytes-b.bytes);
const selected = [identifier, handle].map(owner => ({owner, admitted:admitted.has(`${owner}.class`), closure:entries.filter(e=>e===`${owner}.class` || (e.startsWith(`${owner}$`)&&e.endsWith('.class')))}));
const result = {
  schema:'task13-resource-selection-v1',
  admission_snapshot:`${v10Dir}/${manifestNames.at(-1)}`,
  admitted_count:admitted.size,
  pins,
  selected,
  dependency_presence:['org/apache/commons/lang3/StringUtils.class','org/jetbrains/annotations/Contract.class'].map(entry=>({entry,present:entrySet.has(entry)})),
  jar_listing_command:[jarTool,'--list','--file','lunar-original.jar'],
  jar_listing_exit:listed.status,
  jar_class_count:entries.filter(e=>e.endsWith('.class')).length,
  unadmitted_small_identifier_consumers:candidates.filter(c=>!c.admitted).slice(0,30)
};
fs.writeFileSync(`${evidence}/selection.json`, JSON.stringify(result,null,2)+'\n');
console.log(JSON.stringify({...result,pins:`${pins.length} pinned input manifests`},null,2));
