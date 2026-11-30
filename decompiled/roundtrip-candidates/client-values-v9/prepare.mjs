import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,pin,json,write,walk,run,sha} from './evidence-lib.mjs';
import {unzip,exact,archive,metadata} from './archive.mjs';
const jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const tools=['RecoveredClassVerifier','RestoreSyntheticMethodNames','RestoreCapturedFieldNames','PruneDeadFrameLocals'];
fs.mkdirSync(build,{recursive:true});
for(const p of [process.execPath,root+'/.gitignore',jdk+'/release',jdk+'/lib/modules',jdk+'/lib/jvm.cfg',jdk+'/lib/jrt-fs.jar',jdk+'/bin/java.exe',jdk+'/bin/javac.exe',jdk+'/bin/javap.exe',...walk(jdk+'/bin').filter(p=>p.endsWith('.dll'))])pin(p,'exact local compiler/runtime context',p.endsWith('.gitignore')?'late-first-read':'before-execution');
for(const name of tools)pin(root+'/fabric-mod/tools/deobfuscation/'+name+'.java','unchanged helper source');
if(sha(fs.readFileSync(root+'/fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'))!=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')throw Error('Oracle pin');
for(const dir of ['08-dependency-suppliers','10-compiler-hypothesis-selection']){const p=root+'/decompiled/roundtrip-candidates/acceleration-research-v1/'+dir+'/RESULT.md';const b=pin(p,'research methodology');console.log(b.toString());}
const originalBytes=pin(root+'/lunar-original.jar','original archive identity');
if(sha(originalBytes)!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')throw Error('Original pin');
const original=unzip(originalBytes);
const reservations=JSON.parse(fs.readFileSync(root+'/decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','utf8').replace(/^\uFEFF/,''));
const reserved=new Set(reservations.reserved_owners);
const names=['HHICRHICCCHHHHCHIRORCOHIOIOOOH','ORRHOCCIOCCOHRHRRCRHRCROROCIOI','CRHICOOOCRHRIIHHOHHCRHICHIHROC','HRRIHIOIRHRCOCIHRHIRIHRROCOOHI','RCRCIRCCHIIHOCCRRICHICCCRHRHIH','ORROHCOIIRHIHRRRICICIHOOCIOIRO','RRRHHRIRCHOHIRORRCRCHIROOHCHRO'];
const sources=[],originalEntries=[];
for(const name of names){
  const owner='com/moonsworth/lunar/client/util/'+name;if(reserved.has(owner))throw Error('Reserved owner '+owner);
  const source=root+'/decompiled/render-complete/raw/'+owner+'.java',b=pin(source,'selected preserved raw source');
  const closure=original.filter(e=>e.name===owner+'.class'||e.name.startsWith(owner+'$')&&e.name.endsWith('.class')).map(e=>{const b=exact(original,e.name),m=metadata(b);originalEntries.push({name:e.name,bytes:b});return {entry:e.name,sha256:sha(b),bytes:b.length,metadata:m};});
  if(!closure.length)throw Error('Missing closure');const target=own+'/src/'+owner+'.java';write(target,b);sources.push({owner,source,sourceSha256:sha(b),candidateSource:target,candidateSha256:sha(b),closure});
}
const selection={schema:'client-values-v9-selection-v1',frozenBaseline:453,readiness:'UNKNOWN',targetCompilerBudget:3,optionalPreregisteredPassingSubsetBudget:1,exclusions:['all 429 reserved owners','all pending v8 six units','Apollo/HUD/events/settings/input/render/network/session/config'],sources,sourceCount:sources.length,classCount:originalEntries.length,overlap:[],originalArchive:archive(own+'/evidence/original-selected.jar',originalEntries)};
json(own+'/selection.json',selection);
// Only exact genuine annotation declaration suppliers enter target javac lookup.
const lombokPath=root+'/decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar',lombok=unzip(pin(lombokPath,'genuine local lombok supplier'));
const queue=['lombok/Generated.class','org/jetbrains/annotations/Nullable.class','javax/annotation/Nullable.class','javax/annotation/OverridingMethodsMustInvokeSuper.class','org/intellij/lang/annotations/Pattern.class'];
const declarations=[],donors=[],done=new Set();
while(queue.length){const entry=queue.shift();if(done.has(entry))continue;done.add(entry);const isLombok=entry.startsWith('lombok/'),container=isLombok?lombok:original;const b=exact(container,entry),m=metadata(b);if(!(m.flags&0x2000))throw Error('Nonannotation dependency '+entry);declarations.push({name:entry,bytes:b});donors.push({entry,container:isLombok?lombokPath:root+'/lunar-original.jar',containerSha256:sha(isLombok?fs.readFileSync(lombokPath):originalBytes),entrySha256:sha(b),bytes:b.length,metadata:m,selectedTargetImplementation:false,duplicateAndMrCheckPassed:true});for(const ref of m.referencedOwners){if(ref.startsWith('java/')||ref.startsWith('['))continue;if(ref.startsWith('javax/annotation/')||ref.startsWith('org/jetbrains/annotations/')||ref.startsWith('org/intellij/lang/annotations/')||ref.startsWith('lombok/'))queue.push(ref+'.class');else throw Error('Unresolved supplier '+ref);}}
const dep=archive(own+'/evidence/dependencies/genuine-annotations.jar',declarations);json(own+'/evidence/dependencies.json',{orderedTargetClasspath:[dep.path],archive:dep,donors,selectionRules:'Exact entry, no duplicates/case aliases/MR variants; complete annotation declaration references; no selected client implementation lookup; no processors.'});
run('java-version',jdk+'/bin/java.exe',['-version'],'compiler-context');run('javac-version',jdk+'/bin/javac.exe',['-version'],'compiler-context');
for(const s of sources)for(const c of s.closure){const id='original-'+c.entry.split('/').at(-1).replace('.class','');const r=run(id,jdk+'/bin/javap.exe',['-v','-p','-c','-classpath',own+'/evidence/original-selected.jar',c.entry.replace(/\.class$/,'').replaceAll('/','.')],'original-byte-inspection-only');if(r.exitCode!==0)throw Error('Disassembly failure');}
console.log(JSON.stringify({sourceCount:sources.length,classCount:originalEntries.length,unsupported:sources.flatMap(s=>s.closure.filter(c=>c.metadata.unsupported.length).map(c=>({entry:c.entry,unsupported:c.metadata.unsupported}))),annotationSuppliers:donors.length},null,2));
