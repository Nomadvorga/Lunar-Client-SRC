'use strict';
const L = require('./lib.cjs');
const {fs,path,root,own,jdk21,jdk17,base,targets,abs,rel,sha,pin,json,write,save,run,zip} = L;
const checked = new Map();
function readChecked(p, expected) {
  const info = pin(p); if (expected && info.sha256 !== expected) throw Error('Hash mismatch: ' + p);
  checked.set(info.path, info); return json(p);
}
const finalPath = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json';
const chain = []; let p = finalPath;
while (true) {
  const d = readChecked(p); chain.push({path:p, value:d});
  if (d.previous) { readChecked(d.previous.path,d.previous.sha256); p = d.previous.path; }
  else break;
}
const last = chain.at(-1).value;
if (!last.baseline || !last.contributions) throw Error('Unexpected v9 ledger schema');
const baseline = readChecked(last.baseline.path,last.baseline.sha256);
const admitted = new Map();
function add(rows, source) {
  if (!Array.isArray(rows)) throw Error('Missing class rows: ' + source);
  for (const row of rows) {
    if (!row.entry || !row.entry.endsWith('.class')) throw Error('Bad admitted row');
    if (admitted.has(row.entry)) throw Error('Duplicate admission: ' + row.entry);
    const originalPipeline = row.pipeline || row.classification;
    const pipeline = originalPipeline === 'ordinary-untouched-javac-output' ? 'ordinary' : originalPipeline;
    admitted.set(row.entry,{pipeline,originalPipeline,manifest:source});
  }
}
add(baseline.classes,last.baseline.path);
const contributions = [...last.contributions, ...chain.slice(0,-1).reverse().map(r => r.value.contribution)];
const contributionSummary = [];
for (const c of contributions) {
  const d = readChecked(c.path,c.sha256);
  const rows = [d.classes,d.entries,d.accepted,d.rows].find(Array.isArray) || (Array.isArray(d.ordinary) && Array.isArray(d.adapted) ? [...d.ordinary,...d.adapted] : null);
  add(rows,c.path); contributionSummary.push({scope:c.scope,path:c.path,rows:rows.length});
}
const totals = {ordinary:0,adapted:0,union:admitted.size};
for (const r of admitted.values()) { if (!(r.pipeline in totals) || r.pipeline === 'union') throw Error('Unknown pipeline'); totals[r.pipeline]++; }
if (JSON.stringify(totals) !== JSON.stringify(chain[0].value.current)) throw Error('Admission total mismatch: '+JSON.stringify(totals));
const selections = targets.map(t => ({...t,entry:t.owner+'.class',admitted:admitted.has(t.owner+'.class'),admission:admitted.get(t.owner+'.class') || null}));
if (selections.some(t => t.admitted)) throw Error('One requested target already admitted; inspect alternatives before proceeding');
save(path.join(own,'evidence/admission-selection.json'), {status:'TWO_REQUESTED_SLOTS_NOT_ADMITTED',currentLedger:pin(finalPath),totals,selections,contributions:contributionSummary,checkedInputs:[...checked.values()]});
const original = zip('lunar-original.jar');
const dispatcher = base+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO';
const inspectedOwners = [...targets.map(t=>t.owner),dispatcher];
const originalClasses = [];
for (const owner of inspectedOwners) {
  const entries = [...original.entries.keys()].filter(n=> n===owner+'.class' || (n.startsWith(owner+'$') && n.endsWith('.class'))).sort();
  for (const entry of entries) {
    const bytes = original.get(entry); write(path.join(own,'evidence/original-classes',entry),bytes);
    originalClasses.push({entry,bytes:bytes.length,sha256:sha(bytes),target:targets.some(t=>t.owner===owner),owner});
  }
}
const rawSources = [];
for (const t of targets) {
  const from = 'decompiled/render-complete/readable/'+t.owner+'.java';
  const to = path.join(own,'sources-raw',t.owner+'.java'); write(to,fs.readFileSync(abs(from)));
  rawSources.push({slot:t.slot,input:pin(from),copy:pin(to)});
}
const relevantManifests = [
  'decompiled/roundtrip-candidates/config-v3/evidence/baseline-manifest.json',
  'decompiled/roundtrip-candidates/config-v3/evidence/cycle-summary.json',
  'decompiled/roundtrip-candidates/config-v4/plain/manifest.json',
  'decompiled/roundtrip-candidates/config-v4/adapted/manifest.json',
  'decompiled/roundtrip-candidates/config-v4/evidence/cycle-summary.json',
  'decompiled/roundtrip-candidates/config-values-v9/accepted-entries.json',
  'fabric-mod/docs/deobfuscation/PROFILE-SETTINGS.md',
  'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
  'decompiled/agent45-wave2/README.md'
];
const inputs = [...checked.values(),...relevantManifests.map(pin),...rawSources.map(r=>r.input),pin('lunar-original.jar')];
for (const jdk of [jdk17,jdk21]) for (const name of ['java.exe','javac.exe','javap.exe']) {
  const exe = path.join(jdk,'bin',name); if (fs.existsSync(exe)) inputs.push(pin(exe));
}
save(path.join(own,'evidence/inputs-before.json'), inputs);
save(path.join(own,'evidence/original-and-source-inputs.json'), {originalArchive:{path:'lunar-original.jar',bytes:original.bytes,sha256:original.sha256},classes:originalClasses,rawSources,targetClosure:originalClasses.filter(c=>c.target).map(c=>c.entry),nestedClosureNote:'Exact owner and owner$*.class enumeration from original ZIP; support dependencies remain original-JAR binaries.'});
for (const t of [...targets,{slot:'dispatcher',owner:dispatcher},{slot:'suppliers',owner:dispatcher+'$1'}]) {
  const result = run('javap-original-'+t.slot,path.join(jdk21,'bin/javap.exe'),['-classpath',abs('lunar-original.jar'),'-p','-c','-s','-v',t.owner.replaceAll('/','.')]);
  if (result.exit!==0) throw Error('javap failed');
}
for (const [label,jdk] of [['17',jdk17],['21',jdk21]]) {
  if (!fs.existsSync(jdk)) continue;
  run('javac-version-'+label,path.join(jdk,'bin/javac.exe'),['-version']);
  run('java-version-'+label,path.join(jdk,'bin/java.exe'),['-version']);
}
console.log(JSON.stringify({admissions:totals,selections,targetClosure:originalClasses.filter(c=>c.target).map(c=>c.entry),evidence:rel(own)},null,2));
