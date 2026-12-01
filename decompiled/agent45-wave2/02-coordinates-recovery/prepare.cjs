'use strict';
const c=require('./common.cjs');
const {fs,OWN,BUILD,J17,J21,owners,abs,pin,read,write,zip,native}=c;
const base='decompiled/roundtrip-candidates/cycle-index-v8/class-index.json';
const baseJson=read(base); const admitted=new Map(baseJson.classes.map(row=>[row.entry,{pipeline:row.pipeline,manifest:base}]));
const evidence=[pin(base)]; const contributions=[];
const top='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json';
const records=[]; let current=top;
while(current.includes('coordinator-admissions-v10/')){const o=read(current);records.push({path:current,object:o});evidence.push(pin(current));current=o.previous.path;}
const ninth=read(current);evidence.push(pin(current));
function include(spec){
  const p=spec.path, observation=pin(p), o=read(p);
  if(spec.sha256&&observation.sha256!==spec.sha256)throw Error('Admission hash mismatch: '+p);
  const rows=[o.classes,o.accepted,o.entries,o.rows].find(Array.isArray)||[];
  if(rows.length!==(spec.new_union??(spec.new_ordinary+spec.new_adapted)))throw Error('Manifest class count mismatch: '+p);
  for(const row of rows){if(!row.entry?.endsWith('.class'))throw Error('Bad admission row: '+p);if(admitted.has(row.entry))throw Error('Duplicate admission '+row.entry);const pipeline=row.pipeline||row.classification||'';admitted.set(row.entry,{pipeline,manifest:p});}
  contributions.push({scope:spec.scope,path:p,classes:rows.length,ordinary:spec.new_ordinary,adapted:spec.new_adapted});evidence.push(observation);
}
for(const spec of ninth.contributions)include(spec);
for(const record of records.reverse())include(record.object.contribution);
if(admitted.size!==663)throw Error('Expected admissions-016 union 663, got '+admitted.size);
const jar=zip('lunar-original.jar');
if(jar.sha256!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')throw Error('Original JAR changed');
const selections=[];
for(const owner of owners){
 const closure=[...jar.entries.keys()].filter(e=>e===owner+'.class'||e.startsWith(owner+'$')&&e.endsWith('.class')).sort();
 if(!closure.includes(owner+'.class'))throw Error('Original owner missing');
 const overlap=closure.filter(e=>admitted.has(e));if(overlap.length)throw Error('Already admitted: '+overlap.join(','));
 const source='decompiled/render-complete/readable/'+owner+'.java';
 const target=OWN+'/sources/attempt-01/'+owner+'.java';write(target,fs.readFileSync(abs(source)));
 selections.push({owner,source:pin(source),candidate_source:pin(target),closure:closure.map(entry=>{const bytes=jar.get(entry);write(OWN+'/evidence/original/'+entry,bytes);return{entry,sha256:c.hash(bytes),bytes:bytes.length,major:bytes.readUInt16BE(6),admitted:false};})});
}
const protectedFiles=[
 'decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md',
 'fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md',
 'fabric-mod/docs/deobfuscation/roundtrip/coordinates-v5.md','fabric-mod/docs/deobfuscation/roundtrip/coordinates-v6.md',
 'fabric-mod/docs/deobfuscation/roundtrip/RENDER-MATH-V11-RETRY.md',
 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',
 'fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java',
 'decompiled/roundtrip-candidates/hud-editor/dependencies/lombok-1.18.30.jar',
 ...owners.map(o=>'decompiled/render-complete/readable/'+o+'.java'),
 J17+'/bin/javac.exe',J17+'/bin/java.exe',J17+'/bin/javap.exe',J17+'/lib/modules',J17+'/lib/ct.sym',J17+'/release',
 J21+'/bin/javac.exe',J21+'/bin/java.exe',J21+'/lib/modules',J21+'/release'
];
write(OWN+'/evidence/protected-before.json',{timing:'After orientation reads, before target/tool compilation; not retrospective before-first-read proof.',files:protectedFiles.map(pin),original_archive:{path:'lunar-original.jar',sha256:jar.sha256,bytes:jar.bytes}});
write(OWN+'/evidence/admission-selection.json',{baseline:pin(base),head:pin(top),admitted_count:admitted.size,expected_head_totals:{ordinary:331,adapted:332,union:663},hash_bound_inputs:evidence,contributions,selections,admitted_coordinates:[...admitted].filter(([e])=>e.includes('/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/')).map(([entry,record])=>({entry,...record})),exclusions:['F3 owners','Direction owners','already matched biome/direction Coordinates closures','generic Coordinates renderer with known synthetic nonbridge and type-annotation barriers'],method:'Only each accepted manifest root classes[] was used. Recursive scans of evidence rows are not admission sets.'});
write(OWN+'/evidence/dependency-discovery.json',{original_archive:{sha256:jar.sha256,classes:[...jar.entries.keys()].filter(x=>x.endsWith('.class')).length},external_presence:['lombok/Generated.class','com/google/common/base/CaseFormat.class','org/apache/commons/lang3/text/WordUtils.class','org/intellij/lang/annotations/Subst.class'].map(entry=>({entry,present:jar.entries.has(entry)})),formatter_original_class_references:'See original javap dump; sources preserve complete owners.'});
fs.mkdirSync(abs(BUILD+'/tools'),{recursive:true});fs.mkdirSync(abs(BUILD+'/empty-sourcepath'),{recursive:true});
native('01-javac17-version',J17+'/bin/javac.exe',['-version']);
native('02-java21-version',J21+'/bin/java.exe',['-version']);
const tool='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const toolCompile=native('03-build-verifier',J21+'/bin/javac.exe',['-J-Xmx256m','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',abs(BUILD+'/empty-sourcepath'),'-d',abs(BUILD+'/tools'),abs(tool)],[tool,J21+'/lib/modules']);
if(toolCompile.exit!==0)throw Error('Verifier tool compile failed');
for(let i=0;i<owners.length;i++)native('0'+(4+i)+'-javap-original-'+(i?'formatter':'math'),J17+'/bin/javap.exe',['-p','-c','-s','-v',abs(OWN+'/evidence/original/'+owners[i]+'.class')],[OWN+'/evidence/original/'+owners[i]+'.class']);
console.log(JSON.stringify({admissions:admitted.size,selections,dependency_discovery:read(OWN+'/evidence/dependency-discovery.json')},null,2));
