import fs from 'node:fs';
import path from 'node:path';
import {root,own,ev,jdk,hash,hashBytes,walk,write,json,pin,read,invoke,zipRead,zipWrite} from './io.mjs';
const mode=process.argv[2],util='decompiled/render-complete/raw/com/moonsworth/lunar/client/util';
const names=['COCIOCRRHIIRIROIHICIROOIIHCHIR','CORCRIRHROCICICHRHCIRCIHRHCIIO','HRCICCIHHCRCROOIHHCIIHRHOIHOOI','OIICCOCCCHHRCRHHHOHIRROICCOHCH','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','RIHCHRHCOIHIIOIRIHOROCOCCCROHH','IIOCHICCOCIOOHOOIRIROHRHHIOIHH','RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI'];
const original='lunar-original.jar',oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const deps=['decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/com.google.code.findbugs/jsr305/3.0.2/25ea2e8b0c338a877313bd4672d3fe056ea78f0d/jsr305-3.0.2.jar'];
if(mode==='prepare'){
 if(fs.existsSync(ev+'/selection.json'))throw Error('No preparation replay');
 const base=['decompiled/roundtrip-candidates/cycle-v7-coordination/README.md',original,oracle,'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json','decompiled/roundtrip-candidates/cycle-index-v6/native-disposition-and-failure-facts.json','fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md','decompiled/roundtrip-candidates/client-values-v6/RESULT.md','decompiled/roundtrip-candidates/client-values-v6/selection.json','decompiled/roundtrip-candidates/client-values-v6/source-justification.md','decompiled/roundtrip-candidates/client-values-v6/evidence/discovery.json','decompiled/roundtrip-candidates/client-values-v6/evidence/scope-boundaries.json','decompiled/roundtrip-candidates/client-values-v6/evidence/dependency.json','decompiled/roundtrip-candidates/client-values-v6/evidence/jdk17-javac-version.invocation.json','decompiled/roundtrip-candidates/client-values-v6/workflow.mjs','decompiled/roundtrip-candidates/dependency-inputs-v5/RESULT.md',process.execPath,...['bin/java.exe','bin/javac.exe','bin/javap.exe','release','lib/modules','lib/jrt-fs.jar','lib/jvm.cfg','bin/server/jvm.dll'].map(p=>jdk+'/'+p)];
 base.forEach(p=>pin(p));
 if(hash(original)!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'||hash(oracle)!=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')throw Error('Frozen input pin');
 const baseline=JSON.parse(read(base[3])),old=JSON.parse(read(base[7]));
 const facts=JSON.parse(read(base[4]));let historical=[];
 function find(o){if(o&&typeof o==='object'){if(Array.isArray(o.historical92_entries)&&o.historical92_entries.length===92)historical=o.historical92_entries;Object.values(o).forEach(find);}}find(facts);
 if(baseline.classes.length!==330||historical.length!==92||old.closureCount!==12)throw Error('Exclusion counts');
 const exclude=new Set([...baseline.classes.map(c=>c.entry),...historical,...old.sources.flatMap(s=>s.closure.map(c=>c.entry))]);
 const inventory=fs.readdirSync(util).filter(n=>n.endsWith('.java')).map(n=>{const p=util+'/'+n,t=read(p);return{source:p,sha256:hash(p),length:t.length,entry:p.slice('decompiled/render-complete/raw/'.length).replace(/\.java$/,'.class'),imports:[...t.matchAll(/^import (.*);/gm)].map(x=>x[1]),record:/extends Record/.test(t),selected:names.includes(n.slice(0,-5)),text:t};});
 json(ev+'/original-utility-inventory.json',inventory);
 const prior=JSON.parse(read('decompiled/roundtrip-candidates/client-values-v6/evidence/discovery.json'));
 const collisions=[];
 function scan(p){for(const x of fs.readdirSync(p,{withFileTypes:true})){const q=p+'/'+x.name;if(x.isDirectory()){if(!/payload|proof-workspace|verified-source-bundle|node_modules|client-values-v7/.test(x.name))scan(q);}else if(x.isFile()&&q.endsWith('.java')){const suffix=q.split('/com/')[1];if(suffix&&names.some(n=>suffix==='moonsworth/lunar/client/util/'+n+'.java')){pin(q,'before source-collision read');collisions.push({path:q,sha256:hash(q)});}}}}
 scan('decompiled/roundtrip-candidates');
 json(ev+'/prior-dispositions.json',{frozenBaseline:{path:base[3],sha256:hash(base[3]),ordinary:204,adapted:126,total:330},historical92:historical,excludedClientValuesV6:old.sources.map(s=>({source:s.source,entries:s.closure.map(c=>c.entry)})),v6Qualification:'Two ordinary nested identities have adapted outers; six complete ordinary source units and four mixed/adapted units. None selected here.',selectedPriorDiscovery:prior.candidates.filter(c=>names.some(n=>c.path.endsWith('/'+n+'.java'))).map(c=>({path:c.path,disposition:'Previously read-only screened, no source compiler scope selected in v6',sourceHash:hash(c.path)})),priorExactUtilitySourceCopies:collisions,scope:'Historical candidate file paths, excluding payload/proof-workspace/verified-source-bundle copies; distinct same basename packages are not ownership collisions.',noReplay:true});
 if(collisions.length)throw Error('Previously compiled-source collision needs review');
 const jar=zipRead(original),selection=[];
 for(const n of names){const entry='com/moonsworth/lunar/client/util/'+n+'.class',stem=entry.slice(0,-6),source=util+'/'+n+'.java',closure=[];
  const entries=[...jar.keys()].filter(e=>e===entry||e.startsWith(stem+'$')&&e.endsWith('.class')).sort();
  if(!entries.length)throw Error('Missing original '+n);
  for(const e of entries){if(exclude.has(e))throw Error('Excluded '+e);const b=jar.get(e).bytes(),label=e.slice(e.lastIndexOf('/')+1,-6),r=invoke(label,jdk+'/bin/javap.exe',['-v','-p','-c','-classpath',path.resolve(original),e.slice(0,-6).replaceAll('/','.')],ev+'/original-disassembly');
   if(r.status!==0)throw Error('Original javap');closure.push({entry:e,sha256:hashBytes(b),bytes:b.length,major:b.readUInt16BE(6),unsupportedMetadata:/\b(?:RuntimeVisibleTypeAnnotations|RuntimeInvisibleTypeAnnotations|Record):/.test(r.stdout),disassembly:ev+'/original-disassembly/'+label+'.stdout.log'});
  }selection.push({source,sourceSha256:hash(source),entry,closure});
 }
 json(ev+'/selection.json',{sources:selection,closureCount:selection.reduce((n,s)=>n+s.closure.length,0),overlap:[],ownership:'General client util exact package only; excluded Apollo, HUD, events/lifecycle/input/resource/render math/network/session/configuration. Lazy Supplier is a general value container; no client lifecycle callbacks.',hypothesesBudget:3,optionalCompletePassingSubset:1});
 invoke('jdk-version',jdk+'/bin/java.exe',['-version']);invoke('javac-version',jdk+'/bin/javac.exe',['-version']);
 json(ev+'/setup-observations.json',{preparationCommand:'node decompiled/roundtrip-candidates/client-values-v7/workflow.mjs prepare',observedShellProbes:[{command:'python --version',exit:1,diagnostic:'Windows Store alias, Python not installed; not used'},{command:'node --version',exit:0,stdout:'v22.22.3'},{command:'rg -l ...',exit:1,diagnostic:'rg unavailable in PowerShell; used native Node file iteration'}],newSourceOwnershipCollision:collisions.length});
 console.log(JSON.stringify(selection.map(s=>({source:s.source,closure:s.closure.map(c=>({entry:c.entry,major:c.major,unsupported:c.unsupportedMetadata}))})),null,2));
}
if(mode==='dependencies'){
 const selection=JSON.parse(fs.readFileSync(ev+'/selection.json'));
 const expected=new Set(selection.sources.flatMap(s=>s.closure.map(c=>c.entry))),seen=new Set(),records=[];
 for(const [i,p] of deps.entries()){
  pin(p,'before dependency use');const z=zipRead(p),classes=[...z.keys()].filter(n=>n.endsWith('.class')),overlap=classes.filter(n=>expected.has(n));
  if(overlap.length)throw Error('Selected client bytes in dependency');
  const prefix=i===0?'lombok/':'javax/annotation/';
  for(const n of classes){if(seen.has(n)&&n!=='module-info.class')throw Error('Ambiguous dependency owner '+n);seen.add(n);}
  const selected=i===0?['lombok/Generated.class']:['javax/annotation/Nonnull.class','javax/annotation/Nullable.class','javax/annotation/meta/When.class','javax/annotation/meta/TypeQualifier.class','javax/annotation/meta/TypeQualifierNickname.class','javax/annotation/meta/TypeQualifierValidator.class'];
  for(const n of selected){if(!n.startsWith(prefix)||!z.has(n)||[...z.keys()].some(e=>e.startsWith('META-INF/versions/')&&e.endsWith('/'+n)))throw Error('Missing, unexpected or multi-release dependency owner '+n);}
  records.push({path:p,sha256:hash(p),kind:'Existing genuine standalone annotation artifact; unchanged full standalone library, no all-in-one donor',selectedOwners:selected.map(n=>({entry:n,sha256:hashBytes(z.get(n).bytes())})),classInventory:classes,duplicateExactEntriesRejected:true,selectedMultiRelease:[],selectedClientOverlap:overlap});
 }
 json(ev+'/dependencies.json',{records,classPath:deps.map(p=>path.resolve(p)).join(path.delimiter),processorPolicy:'-proc:none; annotation processors never invoked',newRecoveredDependencyClasses:0,selectedClientCodeOnClasspath:false});
 for(const s of selection.sources){const target=own+'/src/'+s.entry.replace(/\.class$/,'.java');write(target,fs.readFileSync(s.source));}
 for(const n of ['RestoreSyntheticMethodNames.java','PruneDeadFrameLocals.java'])pin('fabric-mod/tools/deobfuscation/'+n,'before tool inspection/use');
 console.log(JSON.stringify(records.map(r=>({path:r.path,sha256:r.sha256,selectedOwners:r.selectedOwners})),null,2));
}
function finishTrial(dir,build,compileExit,sources){
 const expected=sources.flatMap(s=>s.closure.map(c=>c.entry)).sort();
 const emitted=walk(build+'/classes').filter(p=>p.endsWith('.class')).map(p=>({entry:p.slice((build+'/classes/').length),sha256:hash(p),bytes:fs.statSync(p).size})).sort((a,b)=>a.entry.localeCompare(b.entry));
 const extra=emitted.filter(c=>!expected.includes(c.entry)),missing=expected.filter(e=>!emitted.some(c=>c.entry===e));
 json(dir+'/emitted.json',{compileExit,expected,emitted,extra,missing,allOutputsRetained:true,completeClosure:!extra.length&&!missing.length});
 json(dir+'/raw-classes-zip.json',zipWrite(dir+'/raw-classes.zip',emitted.map(c=>({name:c.entry,bytes:fs.readFileSync(build+'/classes/'+c.entry)}))));
 if(emitted.length){
  const r=invoke('strict-raw',jdk+'/bin/java.exe',['-Xmx768m',path.resolve(oracle),'--original',path.resolve(original),'--recompiled',path.resolve(build+'/classes'),'--output',path.resolve(dir+'/strict-raw.json')],dir);
  if(r.status!==0&&r.status!==1)throw Error('Strict fatal');
  for(const c of emitted){const label=c.entry.slice(c.entry.lastIndexOf('/')+1,-6);const d=invoke(label,jdk+'/bin/javap.exe',['-v','-p','-c','-classpath',path.resolve(build+'/classes'),c.entry.slice(0,-6).replaceAll('/','.')],dir+'/raw-disassembly');if(d.status!==0)throw Error('Candidate javap');}
 }
 console.log(JSON.stringify({dir,compileExit,emitted:emitted.length,extra,missing,strict:fs.existsSync(dir+'/strict-raw.json')?JSON.parse(fs.readFileSync(dir+'/strict-raw.json')).summary:null}));
}
if(/^trial0[123]$/.test(mode)){
 const number=Number(mode.slice(-1)),dir=ev+'/trials/'+mode,build='fabric-mod/build/client-values-v7-'+mode;
 if(fs.existsSync(dir)||fs.existsSync(build))throw Error('No target compiler replay');
 const selection=JSON.parse(fs.readFileSync(ev+'/selection.json')),specPath=own+'/hypothesis-'+mode+'.json';
 if(!fs.existsSync(specPath))throw Error('Explicit source hypothesis required');
 const spec=JSON.parse(fs.readFileSync(specPath));
 const selected=spec.sourceOwners?selection.sources.filter(s=>spec.sourceOwners.includes(s.entry.slice(s.entry.lastIndexOf('/')+1,-6))):selection.sources;
 if(selected.some(s=>s.closure.some(c=>c.unsupportedMetadata)))throw Error('No unsupported metadata retry');
 fs.mkdirSync(build+'/classes',{recursive:true});fs.mkdirSync(build+'/empty-sourcepath',{recursive:true});
 write(dir+'/hypothesis.json',fs.readFileSync(specPath));const files=[];
 for(const s of selected){const source=own+'/src/'+s.entry.replace(/\.class$/,'.java'),dest=dir+'/sources/'+s.entry.replace(/\.class$/,'.java');write(dest,fs.readFileSync(source));files.push(dest);}
 const args=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-classpath',deps.map(p=>path.resolve(p)).join(path.delimiter),'-sourcepath',path.resolve(build+'/empty-sourcepath'),'-d',path.resolve(build+'/classes'),...files.map(p=>path.resolve(p))];
 json(dir+'/inputs.json',{hypothesis:specPath,hypothesisSha256:hash(specPath),compiler:{path:jdk+'/bin/javac.exe',sha256:hash(jdk+'/bin/javac.exe')},jdkRelease:hash(jdk+'/release'),jdkModules:hash(jdk+'/lib/modules'),dependencies:deps.map(p=>({path:p,sha256:hash(p)})),sourceFiles:files.map(p=>({path:p,sha256:hash(p)})),originalArchiveSha256:hash(original),oracleSha256:hash(oracle),implicitSourceLoading:false,targetClassesExecuted:false});
 const r=invoke('compile',jdk+'/bin/javac.exe',args,dir);finishTrial(dir,build,r.status,selected);
}
if(mode==='adapt'){
 const dir=ev+'/adaptations',build='fabric-mod/build/client-values-v7-adaptations',input='fabric-mod/build/client-values-v7-trial03/classes';
 if(fs.existsSync(dir)||fs.existsSync(build))throw Error('No adaptation replay');
 const asm=['asm','asm-tree','asm-analysis','asm-commons'].map(n=>'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n+'-9.8.jar');
 const toolNames=['RestoreSyntheticMethodNames','PruneDeadFrameLocals'],tools=toolNames.map(n=>'fabric-mod/tools/deobfuscation/'+n+'.java');
 for(const p of [...asm,...tools])pin(p,'before first helper execution; tool source was inspected read-only');
 json(dir+'/tool-inputs.json',{tools:tools.map(p=>({path:p,sha256:hash(p),unchangedSharedImplementation:true})),libraries:asm.map(p=>({path:p,sha256:hash(p)})),policy:'Existing candidate-only generic adaptations; no new adaptation implementation, fixture replay, original instructions/frames, target execution, COMPUTE_* or CP bypass.'});
 const raw=JSON.parse(fs.readFileSync(ev+'/trials/trial03/emitted.json'));
 const P='com/moonsworth/lunar/client/util/',W='OIICCOCCCHHRCRHHHOHIRROICCOHCH',M='RIHCHRHCOIHIIOIRIHOROCOCCCROHH';
 const rules=[
  [W,'lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$0','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','(L'+P+W+'$CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)V','Runnable wrapper; bootstrap0, run()V'],
  [W,'lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','(L'+P+W+'$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;)Ljava/lang/Object;','Supplier wrapper; bootstrap1, get()Object'],
  [W,'lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$2','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(L'+P+W+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;Ljava/lang/Object;)V','Consumer wrapper; bootstrap2, RCOICIHIROCHHIHOICCIIOOIRHOHII(Object)V'],
  [W,'lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$3','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(L'+P+W+'$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;Ljava/lang/Object;)Ljava/lang/Object;','Function wrapper; bootstrap3, apply(Object)Object'],
  [M,'lambda$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$0','CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC','(Ljava/util/function/Predicate;Ljava/util/Map$Entry;)Z','bootstrap0, direct Predicate.test(entry.getKey())'],
  [M,'lambda$CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1','CRRRHIIOROHIIOHRHHHRHOHIHCROHC','(Ljava/util/function/Predicate;Ljava/util/Map$Entry;)Z','bootstrap1, direct Predicate.test(entry.getValue())'],
  [M,'lambda$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC$2','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','(Ljava/util/function/Predicate;Ljava/util/Map$Entry;)Z','bootstrap2, negated Predicate.test(entry.getKey())'],
  [M,'lambda$ICOIIRIRRICCHHCCHRIHCHIROCOOHO$3','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(Ljava/util/function/Predicate;Ljava/util/Map$Entry;)Z','bootstrap3, negated Predicate.test(entry.getValue())']
 ];
 const basis=[];
 function methodBlock(text,name,desc){const blocks=text.split(/(?=^  (?:public|private|protected|static))/m).filter(b=>b.split(/\r?\n/)[0].includes(' '+name+'(')&&b.split(/\r?\n/).includes('    descriptor: '+desc));if(blocks.length!==1)throw Error('Method disassembly uniqueness '+name+desc);return blocks[0].split(/\r?\n/).slice(0,3).join('\n');}
 for(const [owner,from,to,desc,reason] of rules){
  const candidate=ev+'/trials/trial03/raw-disassembly/'+owner+'.stdout.log',orig=ev+'/original-disassembly/'+owner+'.stdout.log';
  const a=methodBlock(fs.readFileSync(candidate,'utf8'),from,desc),b=methodBlock(fs.readFileSync(orig,'utf8'),to,desc);
  if(!a.includes('(0x100a)')||!b.includes('(0x100a)'))throw Error('Synthetic access differs');
  basis.push({owner:P+owner,oldName:from,newName:to,descriptor:desc,access:'100a',reason,candidateDisassembly:{path:candidate,sha256:hash(candidate),declaration:a},originalDisassembly:{path:orig,sha256:hash(orig),declaration:b},boundary:'Original supplies only exact method identity/access and independent static justification, never code/frames input to transformer.'});
 }
 const mapping=dir+'/synthetic-method-names.tsv';
 write(mapping,['synthetic-method-names-v1',...raw.emitted.map(c=>['class',c.entry.slice(0,-6),c.sha256].join('\t')),...rules.map(([o,a,b,d])=>['method',P+o,a,b,d,'100a'].join('\t'))].join('\n')+'\n');
 json(dir+'/synthetic-name-basis.json',{rules:basis,allEmittedClassPins:14,inverseAuditRequired:true});
 fs.mkdirSync(build+'/tools',{recursive:true});fs.mkdirSync(build+'/empty-sourcepath',{recursive:true});
 const compile=invoke('compile-unchanged-helpers',jdk+'/bin/javac.exe',['--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-classpath',asm.map(p=>path.resolve(p)).join(path.delimiter),'-sourcepath',path.resolve(build+'/empty-sourcepath'),'-d',path.resolve(build+'/tools'),...tools.map(p=>path.resolve(p))],dir);
 const helperFiles=walk(build+'/tools').filter(p=>p.endsWith('.class'));
 json(dir+'/helper-classes-zip.json',zipWrite(dir+'/helper-classes.zip',helperFiles.map(p=>({name:p.slice((build+'/tools/').length),bytes:fs.readFileSync(p)}))));
 if(compile.status!==0)throw Error('Helper compilation failed');
 const cp=[path.resolve(build+'/tools'),...asm.map(p=>path.resolve(p))].join(path.delimiter);
 let r=invoke('restore-synthetic-names',jdk+'/bin/java.exe',['-Xmx768m','-cp',cp,'RestoreSyntheticMethodNames',path.resolve(input),path.resolve(mapping),path.resolve(build+'/named'),path.resolve(dir+'/synthetic-name-audit.json')],dir);
 if(r.status!==0)throw Error('Name restoration failed');
 const expected=raw.expected;
 function preserveStage(label,classes){const files=walk(classes).filter(p=>p.endsWith('.class')).map(p=>({entry:p.slice((classes+'/').length),sha256:hash(p),bytes:fs.statSync(p).size})).sort((a,b)=>a.entry.localeCompare(b.entry));if(files.length!==expected.length||files.some(c=>!expected.includes(c.entry)))throw Error('Stage closure drift');json(dir+'/'+label+'-zip.json',zipWrite(dir+'/'+label+'.zip',files.map(c=>({name:c.entry,bytes:fs.readFileSync(classes+'/'+c.entry)}))));return files;}
 const named=preserveStage('named-classes',build+'/named');
 r=invoke('strict-named',jdk+'/bin/java.exe',['-Xmx768m',path.resolve(oracle),'--original',path.resolve(original),'--recompiled',path.resolve(build+'/named'),'--output',path.resolve(dir+'/strict-named.json')],dir);if(![0,1].includes(r.status))throw Error('Named strict fatal');
 r=invoke('pruner-input-snapshot',jdk+'/bin/java.exe',['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',path.resolve(build+'/named'),'--report',path.resolve(build+'/pruner-input.tsv')],dir);if(r.status!==0)throw Error('Pruner snapshot failed');
 write(dir+'/pruner-input.tsv',fs.readFileSync(build+'/pruner-input.tsv'));
 r=invoke('prune-frame-locals',jdk+'/bin/java.exe',['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--input',path.resolve(build+'/named'),'--expect-input',path.resolve(build+'/pruner-input.tsv'),'--source',path.resolve(tools[1]),'--encoding','compact','--output',path.resolve(build+'/pruned'),'--report',path.resolve(build+'/pruner-report.json')],dir);
 if(fs.existsSync(build+'/pruner-report.json'))write(dir+'/pruner-report.json',fs.readFileSync(build+'/pruner-report.json'));
 if(r.status!==0)throw Error('Pruner rejected; retained report and candidate stages, no bypass');
 const pruned=preserveStage('pruned-classes',build+'/pruned');
 r=invoke('strict-pruned',jdk+'/bin/java.exe',['-Xmx768m',path.resolve(oracle),'--original',path.resolve(original),'--recompiled',path.resolve(build+'/pruned'),'--output',path.resolve(dir+'/strict-pruned.json')],dir);if(![0,1].includes(r.status))throw Error('Pruned strict fatal');
 const reports=['raw','named','pruned'].map(n=>({stage:n,path:n==='raw'?ev+'/trials/trial03/strict-raw.json':dir+'/strict-'+n+'.json'}));
 const stages=raw.emitted.map(c=>{const n=named.find(x=>x.entry===c.entry),p=pruned.find(x=>x.entry===c.entry);return{entry:c.entry,rawSha256:c.sha256,namedSha256:n.sha256,prunedSha256:p.sha256,renameByteIdentical:c.sha256===n.sha256,pruneByteIdentical:n.sha256===p.sha256,results:reports.map(q=>{const v=JSON.parse(fs.readFileSync(q.path));return{stage:q.stage,report:q.path,reportSha256:hash(q.path),status:v.results.find(x=>x.entry===c.entry).status};})};});
 json(dir+'/stage-links.json',{allEmittedRetained:true,originalInstructionsOrFramesConsumedByAdaptations:false,classes:stages});
 console.log(JSON.stringify(reports.map(q=>{const v=JSON.parse(fs.readFileSync(q.path));return{stage:q.stage,selected:v.selected,matched:v.matched,mismatched:v.mismatched,unresolved:v.unresolved,exit:JSON.parse(fs.readFileSync((q.stage==='raw'?ev+'/trials/trial03/strict-raw':dir+'/strict-'+q.stage)+'.invocation.json')).exit};})));
}
