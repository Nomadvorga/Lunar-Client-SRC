'use strict';
// Continue after inspect.cjs stopped on an absent historical plain manifest.
// The admission audit and original/source snapshots already exist; do not replay.
const {fs,path,own,jdk21,jdk17,base,targets,abs,pin,json,save,run} = require('./lib.cjs');
const selection = json(path.join(own,'evidence/admission-selection.json'));
const sources = targets.map(t=>({slot:t.slot,input:pin('decompiled/render-complete/readable/'+t.owner+'.java'),copy:pin(path.join(own,'sources-raw',t.owner+'.java'))}));
const originalClasses = targets.flatMap(t=>[{slot:t.slot,entry:t.owner+'.class',...pin(path.join(own,'evidence/original-classes',t.owner+'.class'))}] );
const wanted = [
  'decompiled/roundtrip-candidates/config-v3/evidence/baseline-manifest.json',
  'decompiled/roundtrip-candidates/config-v3/evidence/cycle-summary.json',
  'decompiled/roundtrip-candidates/config-v4/plain/manifest.json',
  'decompiled/roundtrip-candidates/config-v4/adapted/manifest.json',
  'decompiled/roundtrip-candidates/config-v4/evidence/cycle-summary.json',
  'decompiled/roundtrip-candidates/config-v4/evidence/trial-01-plain.json',
  'decompiled/roundtrip-candidates/config-v4/evidence/trial-03-adapted.json',
  'decompiled/roundtrip-candidates/config-values-v9/accepted-entries.json',
  'fabric-mod/docs/deobfuscation/PROFILE-SETTINGS.md',
  'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
  'decompiled/agent45-wave2/README.md'
];
const missing = wanted.filter(p=>!fs.existsSync(abs(p)));
const inputs = [...selection.checkedInputs,...wanted.filter(p=>fs.existsSync(abs(p))).map(pin),...sources.map(r=>r.input),pin('lunar-original.jar')];
for (const jdk of [jdk17,jdk21]) for (const name of ['java.exe','javac.exe','javap.exe']) {
  const exe = path.join(jdk,'bin',name); if (fs.existsSync(exe)) inputs.push(pin(exe));
}
save(path.join(own,'evidence/inputs-before.json'),inputs);
save(path.join(own,'evidence/original-and-source-inputs.json'),{originalArchive:pin('lunar-original.jar'),classes:originalClasses,rawSources:sources,targetClosure:targets.map(t=>t.owner+'.class'),nestedClosureNote:'Both selected owners have no owner$*.class entries in original ZIP. Static original member snapshot completed before the historical-manifest error.',historicalMissingInputs:missing});
save(path.join(own,'evidence/preparation-recovery.json'),{failedCommands:[{command:'python -',exit:1,reason:'python executable is a Windows Store alias; no Python used thereafter'},{command:'node inspect.cjs',exit:1,reason:'Admission schema handling: accepted array'},{command:'node inspect.cjs',exit:1,reason:'Admission schema handling: numeric classes plus entries/rows arrays'},{command:'node inspect.cjs',exit:1,reason:'Admission pipeline ordinary-untouched-javac-output'},{command:'node inspect.cjs',exit:1,reason:'Absent historical config-v4/plain/manifest.json after admission/source/original snapshots; continued without replaying those writes'}],missing,continuation:'prepare-evidence.cjs; actual saved trial-01-plain.json retains the historical input specification'});
const dispatcher = base+'ICOIIRIRRICCHHCCHRIHCHIROCOOHO';
for (const t of [...targets,{slot:'dispatcher',owner:dispatcher},{slot:'suppliers',owner:dispatcher+'$1'}]) {
  const r=run('javap-original-'+t.slot,path.join(jdk21,'bin/javap.exe'),['-classpath',abs('lunar-original.jar'),'-p','-c','-s','-v',t.owner.replaceAll('/','.')]);
  if(r.exit!==0) throw Error('javap failure');
}
for (const [label,jdk] of [['17',jdk17],['21',jdk21]]) if(fs.existsSync(jdk)) {
  run('javac-version-'+label,path.join(jdk,'bin/javac.exe'),['-version']);
  run('java-version-'+label,path.join(jdk,'bin/java.exe'),['-version']);
}
console.log(JSON.stringify({admissions:selection.totals,selections:selection.selections,missingHistoricalInputs:missing}));
