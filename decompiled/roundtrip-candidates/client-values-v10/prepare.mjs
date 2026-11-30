import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,pin,json,write,walk,sha,run,now} from './evidence-lib.mjs';
import {unzip,exact,metadata,archive} from './archive.mjs';
const jdk='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
fs.mkdirSync(build+'/empty-sourcepath',{recursive:true});
const screen=JSON.parse(fs.readFileSync(own+'/evidence/static-screen.json','utf8'));
const base='com/moonsworth/lunar/client/util/';
const select=[
 ['trial01',base+'COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','CRC-32 checksum implementation; JDK only; independent complete single owner'],
 ['trial01',base+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI','indent-aware string rendering contract for generic Java source generation; JDK only'],
 ['trial01',base+'CCCCROOICIHRIRRCOOHHRROHOHOOIH','translation-key pattern value annotation and complete nested key-category enum; no configuration persistence or feature implementation'],
 ['trial02',base+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','Java access-visibility value enum; independently compiled to avoid Java source type/package collision with trial01 contract package']
];
const original=pin(root+'/lunar-original.jar','original archive before extracting selected complete closures');const zip=unzip(original);
const sources=select.map(([trial,owner,reason])=>{
 const row=screen.rows.find(r=>r.owner===owner);if(!row||row.pending||row.unsupported.length)throw Error('Ineligible '+owner);
 const bytes=pin(row.path,'selected exact original source before preservation');if(sha(bytes)!==row.sha256)throw Error('source drift');
 const candidate=own+'/src/'+owner+'.java';write(candidate,bytes);write(own+'/evidence/raw-source/'+owner+'.java',bytes);
 return {trial,owner,reason,source:row.path,sourceSha256:sha(bytes),candidateSource:candidate,candidateSha256:sha(bytes),sourceRepairs:[],closure:row.closure};
});
const selectedEntries=new Set(sources.flatMap(s=>s.closure.map(c=>c.entry)));
const allArchive=archive(own+'/evidence/original-all-selected.jar',[...selectedEntries].sort().map(name=>({name,bytes:exact(zip,name)})));
for(const trial of ['trial01','trial02']){
 const selected=sources.filter(s=>s.trial===trial);
 archive(own+'/evidence/'+trial+'/original-selected.jar',selected.flatMap(s=>s.closure.map(c=>({name:c.entry,bytes:exact(zip,c.entry)}))));
 json(own+'/hypothesis-'+trial+'.json',{schema:'material-new-complete-owner-compiler-hypothesis-v1',registeredAt:now(),trial,baseline:598,sources:selected,justification:trial==='trial01'?'Previously unmeasured compiler-ready JDK utilities plus pattern annotation closure. Sources unmodified; original major61; no selected implementation supplier.':'Independent access-value enum is a complete source and has no dependency on trial01. Separate namespace avoids source package/type collision without remapping.',compiler:jdk+'/bin/javac.exe',flags:['-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8'],optionalSubsetUsed:false});
}
// Genuine recursively required annotation declaration suppliers only.
const required=new Set(['org/intellij/lang/annotations/Pattern']);const donors=[];
for(const owner of required){
 if(owner.startsWith('java/'))continue;
 const name=owner+'.class';if(selectedEntries.has(name))throw Error('Selected implementation leak');
 const b=exact(zip,name),m=metadata(b);if(!(m.flags&0x2000)&&!(m.flags&0x4000))throw Error('Non-declaration dependency '+owner);
 donors.push({name,bytes:b,metadata:m});
 for(const ref of m.referencedOwners)if(!ref.startsWith('java/')&&!ref.startsWith('['))required.add(ref);
}
const dep=archive(own+'/evidence/dependencies/declarations.jar',donors.map(d=>({name:d.name,bytes:d.bytes})));
json(own+'/evidence/compile-dependencies.json',{orderedClasspath:[dep.path],archive:dep,suppliers:donors.map(d=>({entry:d.name,sha256:sha(d.bytes),sourceArchive:root+'/lunar-original.jar',sourceArchiveSha256:sha(original),sourceMember:d.name,metadata:d.metadata})),selectedImplementationsAbsent:true,closure:'recursive annotation/enum class-reference closure; java/* supplied only by JDK release17',duplicateAndCaseAndMultiReleaseCheck:'exact ZIP helper checks every supplier'});
const toolNames=['RecoveredClassVerifier.java','RestoreSyntheticMethodNames.java','PruneDeadFrameLocals.java'];
const toolSources=toolNames.map(n=>{const p=root+'/fabric-mod/tools/deobfuscation/'+n,b=pin(p,'unchanged helper before compilation');if(n==='RecoveredClassVerifier.java'&&sha(b)!=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')throw Error('oracle changed');write(own+'/tools/'+n,b);return {path:p,sha256:sha(b),copy:own+'/tools/'+n};});
const toolCp=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar','asm-commons-9.8.jar'].map(n=>root+'/decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n);
for(const p of toolCp)pin(p,'genuine local ASM tool-only dependency');
for(const p of [jdk+'/release',jdk+'/lib/modules',jdk+'/lib/ct.sym',jdk+'/lib/jrt-fs.jar',...walk(jdk+'/bin').filter(p=>/\.(exe|dll|cfg)$/i.test(p))])pin(p,'installed JDK compile/tool context before execution');
json(own+'/selection.json',{schema:'client-values-v10-selection-v1',baseline:598,sources,allOriginalSelectedArchive:allArchive,exclusions:'all frozen598, pending ninth-cycle/reserved owners; ring buffers; tri-state owner; network/session/config; other assigned domains',hypotheses:2,targetHypothesisBudget:3,optionalSubsetBudget:1});
json(own+'/evidence/tool-context.json',{jdk,toolSources,orderedClasspath:toolCp,targetClasspath:[dep.path],sourceRepairs:0,originalBytesExecuted:false});
const receipt=run('compile-tools',jdk+'/bin/javac.exe',['-J-Xmx512m','--release','17','-proc:none','-g:none','-classpath',toolCp.join(path.delimiter),'-d',build+'/tools',...toolSources.map(t=>t.copy)],'helper-compiler');
archive(own+'/evidence/tool-emissions.jar',walk(build+'/tools').filter(p=>p.endsWith('.class')).map(p=>({name:path.relative(build+'/tools',p).replaceAll('\\','/'),bytes:fs.readFileSync(p)})));
if(receipt.exitCode!==0)throw Error('helper compile failed');
run('java-version',jdk+'/bin/java.exe',['-Xmx256m','-version'],'tool-identity');
run('javac-version',jdk+'/bin/javac.exe',['-J-Xmx256m','-version'],'tool-identity');
for(const [i,c] of sources.flatMap(s=>s.closure).entries()){
 const receipt=run('original-javap-'+String(i+1).padStart(2,'0'),jdk+'/bin/javap.exe',['-J-Xmx256m','-v','-p','-c','-classpath',allArchive.path,c.metadata.owner.replaceAll('/','.')],'static-original-bytecode-witness');
 if(receipt.exitCode!==0)throw Error('original javap failed');
}
console.log(JSON.stringify({selected:sources.length,classes:selectedEntries.size,toolsExit:receipt.exitCode,dependencies:donors.map(d=>d.name)},null,2));
