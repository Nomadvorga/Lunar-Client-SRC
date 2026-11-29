import fs from 'node:fs';
import {S,B,E,JDK,pin,readj,json,write,files,zipRead,zipWrite,classInfo,sha,hash,run,now} from './workbench.mjs';
if(fs.existsSync(E+'/preparation.json'))throw Error('Already prepared');
if(fs.existsSync(B))throw Error('Build scope already exists');
fs.mkdirSync(B+'/empty-sourcepath',{recursive:true});
for(const p of ['release','lib/modules','lib/ct.sym','bin/java.exe','bin/javac.exe','bin/javap.exe'])pin(JDK+'/'+p,'actual JDK17 compiler/disassembler/oracle input');
const d=readj(E+'/discovery.json');
const selected=[0,13,16].map(i=>({...d.candidates[i],discoveryIndex:i}));
const boneNames=['BOBJBone','BOBJBoneModifier'];
const original=zipRead('lunar-original.jar');
for(const name of boneNames){
  const owner='mchorse/emoticons/skin_n_bones/api/bobj/'+name,source='decompiled/render-complete/raw/'+owner+'.java';pin(source,'selected future bone math source');
  const bytes=original.get(owner+'.class');if(!bytes)throw Error('Missing original '+owner);
  selected.push({owner,source,sourceSha256:hash(source),text:fs.readFileSync(source,'utf8'),info:classInfo(bytes),originalSha256:sha(bytes),closure:[...original.keys()].filter(n=>n===owner+'.class'||n.startsWith(owner+'$')&&n.endsWith('.class'))});
}
const excluded=new Set(d.excluded);for(const c of selected)for(const e of c.closure)if(excluded.has(e))throw Error('Baseline/historical overlap '+e);
const targetSet=new Set(selected.flatMap(c=>c.closure));
const donors=[
  {path:'C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.joml/joml/1.10.5/22566d58af70ad3d72308bab63b8339906deb649/joml-1.10.5.jar',prefix:'org/joml/'},
  {path:'C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.apache.commons/commons-lang3/3.12.0/c6842c86792ff03b9f1d1fe2aab8dc23aa6c6f0e/commons-lang3-3.12.0.jar',prefix:'org/apache/commons/lang3/'},
  {path:'decompiled/roundtrip-candidates/render-math-v7/dependencies/vecmath-exact.jar',prefix:'javax/vecmath/'}
];
const available=new Map();
for(const donor of donors){
  const entries=zipRead(donor.path);donor.sha256=hash(donor.path);donor.archiveEntryCount=entries.size;
  for(const [entry,bytes] of entries){
    if(entry.startsWith('META-INF/versions/')&&entry.endsWith('.class'))throw Error('Multi-release donor rejected '+entry);
    if(!entry.startsWith(donor.prefix)||!entry.endsWith('.class'))continue;
    const info=classInfo(bytes);if(info.owner+'.class'!==entry)throw Error('Donor owner mismatch '+entry);
    if(available.has(entry)||targetSet.has(entry))throw Error('Donor duplicate/target collision '+entry);
    if(donor.prefix==='javax/vecmath/'&&sha(original.get(entry))!==sha(bytes))throw Error('Saved Vecmath view differs from protected original');
    available.set(entry,{entry,bytes,info,donor:donor.path,donorSha256:donor.sha256});
  }
}
const roots=['org/joml/Matrix4f.class','org/joml/Vector3d.class','org/joml/Vector3f.class','org/apache/commons/lang3/ArrayUtils.class','org/apache/commons/lang3/Validate.class','javax/vecmath/Matrix4f.class','javax/vecmath/Vector3f.class','javax/vecmath/Vector4f.class'];
const picked=new Set(),pending=[...roots],external=new Set();
while(pending.length){
  const entry=pending.pop();if(picked.has(entry))continue;const x=available.get(entry);if(!x)throw Error('Missing dependency root '+entry);picked.add(entry);
  const refs=new Set(x.info.classes.flatMap(c=>c.startsWith('[')?[...c.matchAll(/L([^;]+);/g)].map(m=>m[1]):[c]));
  for(const u of x.info.utf8)for(const m of u.matchAll(/L((?:org\/joml|org\/apache\/commons\/lang3|javax\/vecmath)\/[^;<]+)[;<]/g))refs.add(m[1]);
  for(const r of refs){if(available.has(r+'.class'))pending.push(r+'.class');else if(!r.startsWith('java/')&&!r.startsWith('javax/')&&!r.startsWith('sun/')&&!r.startsWith('jdk/'))external.add(r);}
}
const entries=[...picked].sort().map(n=>[n,available.get(n).bytes]);
const view=S+'/dependencies/exact-math-declarations.jar';
const archive=zipWrite(view,entries);
json(E+'/dependency-view.json',{createdUtc:now(),rule:'Explicit roots plus unchanged exact donor CP/descriptor/signature class-reference closure within approved library prefixes only. No client implementation donor on compiler classpath.',roots,donors,archive,entries:entries.map(([entry,b])=>({entry,sha256:sha(b),bytes:b.length,donor:available.get(entry).donor,donorSha256:available.get(entry).donorSha256,owner:available.get(entry).info.owner})),externalNonPlatformReferences:[...external].sort(),duplicateGuard:true,multiReleaseGuard:'Reject any donor META-INF/versions/*.class',selectedImplementationExclusion:true,vecmathOriginalCrossCheck:true,runtimeClosureClaim:false});
function validate(rows){const names=new Set();for(const row of rows){if(row.entry.startsWith('META-INF/versions/'))throw Error('MR');if(names.has(row.entry))throw Error('duplicate');names.add(row.entry);if(!donors.some(d=>row.entry.startsWith(d.prefix)))throw Error('unapproved owner');if(targetSet.has(row.entry))throw Error('selected target');if(classInfo(row.bytes).owner+'.class'!==row.entry)throw Error('mislabeled owner');}}
const first={entry:entries[0][0],bytes:entries[0][1]},controls=[];
for(const [name,rows] of [['valid',[first]],['duplicate',[first,first]],['multi-release',[{...first,entry:'META-INF/versions/17/'+first.entry}]],['client-owner',[{entry:selected[0].owner+'.class',bytes:original.get(selected[0].owner+'.class')}]],['mislabeled',[{...first,entry:'org/joml/FakeOwner.class'}]]]){
  let error=null;try{validate(rows);}catch(e){error=String(e);}const expectedReject=name!=='valid';if(Boolean(error)!==expectedReject)throw Error('Guard control failed '+name);controls.push({name,expectedReject,rejected:!!error,error});
}
json(E+'/dependency-guard-controls.json',{controls,originalArchiveSha256:hash('lunar-original.jar'),viewSha256:hash(view),allPassed:true,targetBytesSuppliedToCompiler:false});
const rows=[];
for(const [i,c] of selected.entries()){
  const hypothesis=i<3?'h1':'h2',p=S+'/sources/'+hypothesis+'/'+c.owner+'.java';
  const raw=fs.readFileSync(c.source);write(p,raw);
  rows.push({hypothesis,role:i===0?'matrix accessor contract':i===1?'numeric-array/vector converter':i===2?'vertex vector and texture-coordinate math':i===3?'bone transformation matrix accumulator':'bone inverse-kinematics modifier',owner:c.owner,rawSource:{path:c.source,sha256:hash(c.source)},source:{path:p,sha256:hash(p)},compilerInput:{path:p,sha256:hash(p)},sourceToCompilerBridge:{kind:'native Java identity',sourceEqualsCompilerInput:true,aliases:[],selectedTypeAliasEverUsed:false},originalClosure:c.closure.map(entry=>({entry,sha256:sha(original.get(entry)),bytes:original.get(entry).length,info:classInfo(original.get(entry))})),baselineOverlap:[],historical92Overlap:[],expectedClassification:'ordinary if complete strict scope passes',originalMajor:c.info.major});
}
json(S+'/selection.json',{frozenCommit:'f6236bd3d781cfab851946397d3eccfc41320677',frozenCounts:{ordinary:251,adapted:198,union:449,historical92SeparatelyExcluded:92},units:rows});
for(const h of ['h1','h2']){
  const units=rows.filter(x=>x.hypothesis===h),args=['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',B+'/empty-sourcepath','-classpath',view,'-d',B+'/'+h+'/classes',...units.map(x=>x.compilerInput.path)];
  write(E+'/'+h+'-javac.args',args.map(x=>'"'+x.replaceAll('\\','/')+'"').join('\n')+'\n');
  json(E+'/'+h+'-spec.json',{hypothesis:h,registeredBeforeCompilationUtc:now(),compiler:JDK+'/bin/javac.exe',args,actualArgfile:E+'/'+h+'-javac.args',argfileSha256:hash(E+'/'+h+'-javac.args'),sourceUnits:units.map(x=>x.source),selectedClosures:units.flatMap(x=>x.originalClosure.map(y=>y.entry)),targetClassesLoaded:false,dependencies:[{path:view,sha256:hash(view)}]});
}
write(S+'/HYPOTHESES.md','# New render math compiler hypotheses — 2026-11-30\n\nH1: Actual installed JDK 17, release 17, compiles three byte-identical CFR source snapshots: a matrix accessor contract, numeric-array/vector conversions, and vertex/UV construction. Exact genuine local JOML and Commons Lang declarations are selected without modifications. Native identifiers require no alias or source/compiler bridge. Straight-line Code and generic descriptor equality are predictions, decided only by the unchanged strict oracle.\n\nH2: The same compiler settings compile the complete mutually referring BOBJBone and BOBJBoneModifier source units against unchanged exact Vecmath donor entries, with no original selected implementations on the classpath. Predictions include original field initialization order, loop/branch StackMap facts and matrix/IK calls. All mismatches remain failures; no known pruner workaround is planned.\n\nH3 is unallocated. No optional subset registration has been used. No math/client methods or finite interpreter fixtures are run. Original javap output is inspected offline; no code/frame/metadata graft is permitted.\n');
run('jdk17-version',JDK+'/bin/java.exe',['-version']);
run('oracle-tool-javac',JDK+'/bin/javac.exe',['-proc:none','-g:none','-d',B+'/tools','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']);
json(E+'/oracle-tool-classes.zip.json',zipWrite(E+'/oracle-tool-classes.zip',files(B+'/tools').map(p=>[p.slice((B+'/tools/').length),fs.readFileSync(p)])));
run('original-selected-javap',JDK+'/bin/javap.exe',['-v','-p','-c','-classpath','lunar-original.jar',...selected.map(c=>c.owner.replaceAll('/','.'))]);
json(E+'/preparation.json',{completedUtc:now(),selectedClasses:targetSet.size,selectedSourceUnits:rows.length,targetCompilerInvocations:0,baseline449AndHistorical92Disjoint:true,originalInstructionsCopied:false,sourceSnapshotsByteIdentical:true});
console.log('Prepared '+rows.length+' new units; '+entries.length+' exact dependency entries');
