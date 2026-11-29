import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {spawnSync} from 'node:child_process';
import zlib from 'node:zlib';
const root=process.cwd(), own='decompiled/roundtrip-candidates/client-values-v6';
const evidence=own+'/evidence'; fs.mkdirSync(evidence,{recursive:true});
const hash=p=>crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const json=(p,x)=>fs.writeFileSync(p,JSON.stringify(x,null,2)+'\n');
const walk=p=>fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(p+'/'+e.name):[p+'/'+e.name]);
const guardFile=evidence+'/protected-before.json';
const guards=fs.existsSync(guardFile)?JSON.parse(fs.readFileSync(guardFile)):{};
function protect(p){p=p.replaceAll('\\','/');const h=hash(p);if(guards[p]&&guards[p]!==h)throw Error('Protected drift '+p);guards[p]=h;json(guardFile,guards);return p;}
function read(p){protect(p);return fs.readFileSync(p,'utf8');}
const baseFiles=[
 'lunar-original.jar',
 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
 'decompiled/roundtrip-candidates/cycle-v6-coordination/README.md',
 'fabric-mod/docs/deobfuscation/roundtrip/FIFTH-CYCLE.md',
 'decompiled/roundtrip-candidates/apollo-api-v5/RESULT.md',
 'decompiled/roundtrip-candidates/apollo-api-v5/protected-hashes.json',
 'fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1',
 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json',
 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json',
 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json',
 'C:/Program Files/nodejs/node.exe',
 ...['8.0.492.9','17.0.19.10'].flatMap(v=>['bin/java.exe','bin/javac.exe','bin/javap.exe','release',v.startsWith('8')?'jre/lib/rt.jar':'lib/modules'].map(x=>'C:/Program Files/Eclipse Adoptium/jdk-'+v+'-hotspot/'+x))
];
for(const p of baseFiles)protect(p);
if(guards['lunar-original.jar']!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')throw Error('Original pin');
if(guards['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java']!=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')throw Error('Oracle pin');
const mode=process.argv[2];
const java='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe';
const javac='C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe';
const javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe';
const deps='decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar';
function invoke(label,exe,args,dir=evidence){
 fs.mkdirSync(dir,{recursive:true});protect(exe);
 const started=new Date().toISOString();
 const r=spawnSync(exe,args,{cwd:root,encoding:'utf8',timeout:180000,maxBuffer:64*1024*1024});
 fs.writeFileSync(dir+'/'+label+'.stdout.log',r.stdout||'');fs.writeFileSync(dir+'/'+label+'.stderr.log',r.stderr||'');
 const receipt={label,executable:exe,executableSha256:hash(exe),arguments:args,cwd:root,started,finished:new Date().toISOString(),exit:r.status,signal:r.signal,error:r.error?.message||null};
 json(dir+'/'+label+'.invocation.json',receipt);if(r.error)throw r.error;return r;
}
function zipRead(file){
 protect(file);const b=fs.readFileSync(file);let end=b.length-22;while(end>=Math.max(0,b.length-65557)&&b.readUInt32LE(end)!==0x06054b50)end--;if(end<0)throw Error('ZIP EOCD');
 const count=b.readUInt16LE(end+10),out=new Map();let at=b.readUInt32LE(end+16);
 for(let n=0;n<count;n++){
  if(b.readUInt32LE(at)!==0x02014b50)throw Error('Central dir');const method=b.readUInt16LE(at+10),size=b.readUInt32LE(at+20),nl=b.readUInt16LE(at+28),el=b.readUInt16LE(at+30),cl=b.readUInt16LE(at+32),local=b.readUInt32LE(at+42),name=b.subarray(at+46,at+46+nl).toString('utf8');
  if(out.has(name))throw Error('Duplicate ZIP entry '+name);const start=local+30+b.readUInt16LE(local+26)+b.readUInt16LE(local+28);const compressed=b.subarray(start,start+size);
  const expectedCrc=b.readUInt32LE(at+16),expectedSize=b.readUInt32LE(at+24);
  out.set(name,{name,method,bytes:()=>{const bytes=method===0?compressed:method===8?zlib.inflateRawSync(compressed):(()=>{throw Error('ZIP method')})();let crc=0xffffffff;for(const v of bytes){crc^=v;for(let i=0;i<8;i++)crc=(crc>>>1)^(crc&1?0xedb88320:0);}if(((crc^0xffffffff)>>>0)!==expectedCrc||bytes.length!==expectedSize)throw Error('ZIP CRC/size '+name);return bytes;}});at+=46+nl+el+cl;
 }return out;
}
function zipWrite(file,files){
 const local=[],central=[];let offset=0;
 function crc32(b){let crc=0xffffffff;for(const v of b){crc^=v;for(let i=0;i<8;i++)crc=(crc>>>1)^(crc&1?0xedb88320:0);}return (crc^0xffffffff)>>>0;}
 for(const f of files){const name=Buffer.from(f.name),bytes=f.bytes,packed=zlib.deflateRawSync(bytes),crc=crc32(bytes),h=Buffer.alloc(30),c=Buffer.alloc(46);
 h.writeUInt32LE(0x04034b50);h.writeUInt16LE(20,4);h.writeUInt16LE(8,8);h.writeUInt32LE(crc,14);h.writeUInt32LE(packed.length,18);h.writeUInt32LE(bytes.length,22);h.writeUInt16LE(name.length,26);
 c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(8,10);c.writeUInt32LE(crc,16);c.writeUInt32LE(packed.length,20);c.writeUInt32LE(bytes.length,24);c.writeUInt16LE(name.length,28);c.writeUInt32LE(offset,42);
 local.push(h,name,packed);central.push(c,name);offset+=h.length+name.length+packed.length;
 }const cb=Buffer.concat(central),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(files.length,8);end.writeUInt16LE(files.length,10);end.writeUInt32LE(cb.length,12);end.writeUInt32LE(offset,16);fs.writeFileSync(file,Buffer.concat([...local,cb,end]));
}
if(mode==='discover'){
 const ordinary=JSON.parse(read(baseFiles[7]));
 const adaptedText=read(baseFiles[9]);
 const baseline=new Set(ordinary.ordinary_entries);
 const util='decompiled/render-complete/raw/com/moonsworth/lunar/client/util';
 const candidates=[];
 for(const p of fs.readdirSync(util).filter(n=>n.endsWith('.java')).map(n=>util+'/'+n)){
  const text=read(p),entry=p.substring('decompiled/render-complete/raw/'.length).replace(/\.java$/,'.class');
  if(baseline.has(entry)||adaptedText.includes(entry))continue;
  if(text.length<5500)candidates.push({path:p,entry,length:text.length,text});
 }
 json(evidence+'/discovery.json',{baselineOrdinary:ordinary.unique_ordinary_matches,candidates});
 console.log(candidates.filter(x=>!/^import (?!java\.)/m.test(x.text)).map(x=>x.path+'\n'+x.text).join('\n----------------\n'));
}
if(mode==='screen'){
 const docs=['dependency-inputs-v5','hud-math-v5','hud-editor-v5','hud-switch-field-v5','coordinates-v5'];
 for(const d of docs)protect('fabric-mod/docs/deobfuscation/roundtrip/'+d+'.md');
 const candidates=JSON.parse(fs.readFileSync(evidence+'/discovery.json')).candidates;
 const names=['HCRCOOIIRICOIRIOORHHHHIICHIRCC','COCOIIIHIRCIHIRRROHHRIRIHHOOCR','HCCHCOOHHRCRCCOROCHHCHRIIRCIRR','IOCOCCRCOORRCRIIHHHICRROHROROC','OIICCOCCCHHRCRHHHOHIRROICCOHCH','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','RORRORIHIIOIOOIRHIHIIIHROCOHHR','IHCIOIHHOIIRHHRCCCICOHCCRHOHCI','ORHHHIOORROROCCHCIRHHCIHHHIHRC','HIICRROROOHOHROORCHHCIIRRCIORC','CCHCCRIHHCROOCROOIHHOOORCOOHIO'];
 for(const c of candidates.filter(c=>names.some(n=>c.path.endsWith('/'+n+'.java'))))console.log(c.path+'\n'+c.text+'\n----------');
}
if(mode==='inspect'){
 for(const p of ['fabric-mod/docs/deobfuscation/roundtrip/dependency-inputs-v5.md','decompiled/roundtrip-candidates/hud-math-v5/RESULT.md',deps,'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/lib/tools.jar'])protect(p);
 const names=['HCRCOOIIRICOIRIOORHHHHIICHIRCC','HCCHCOOHHRCRCCOROCHHCHRIIRCIRR','HIICRROROOHOHROORCHHCIIRRCIORC','ORHHHIOORROROCCHCIRHHCIHHHIHRC','IOCOCCRCOORRCRIIHHHICRROHROROC','RHOIROOICIIRHHIHICCHOCCHIOHROO','ORRHHIHHRIOOHOHIROIRRCIOCOCCCO','IHCIOIHHOIIRHHRCCCICOHCCRHOHCI','IHIHROICRRHCROCIIIOOHIIHICORIH','CHRCRHIHIIIHCRIHHOHHCCCHHHICOC'];
 const all=zipRead('lunar-original.jar'),sources=[];
 for(const n of names){
  const source='decompiled/render-complete/raw/com/moonsworth/lunar/client/util/'+n+'.java',entry='com/moonsworth/lunar/client/util/'+n+'.class';
  const text=read(source);const stem=entry.slice(0,-6),entries=[...all.keys()].filter(e=>e===entry||e.startsWith(stem+'$')&&e.endsWith('.class'));
  if(!entries.length)throw Error('Missing owner');
  const closure=[];
  for(const e of entries){const bytes=all.get(e).bytes();const label=e.slice('com/moonsworth/lunar/client/util/'.length,-6);const r=invoke(label,javap,['-v','-p','-c','-classpath',path.resolve('lunar-original.jar'),e.slice(0,-6).replaceAll('/','.')],evidence+'/original-disassembly');if(r.status!==0)throw Error('javap');closure.push({entry:e,sha256:crypto.createHash('sha256').update(bytes).digest('hex'),length:bytes.length,major:bytes.readUInt16BE(6),disassembly:evidence+'/original-disassembly/'+label+'.stdout.log',unsupportedMetadata:/\b(?:RuntimeVisibleTypeAnnotations|RuntimeInvisibleTypeAnnotations|Record):/.test(r.stdout)});}
  sources.push({source,sourceSha256:hash(source),entry,closure});
 }
 const d=zipRead(deps);const dep=d.get('lombok/Generated.class');if(!dep)throw Error('Missing genuine Generated');
 json(evidence+'/dependency.json',{path:deps,sha256:hash(deps),kind:'genuine existing standalone lombok archive; -proc:none; not recovered or counted',selectedOwner:'lombok/Generated.class',selectedOwnerSha256:crypto.createHash('sha256').update(dep.bytes()).digest('hex'),multiRelease:[...d.keys()].filter(e=>e.startsWith('META-INF/versions/'))});
 json(own+'/selection.json',{sources,closureCount:sources.reduce((a,s)=>a+s.closure.length,0),sourceBasis:'raw CFR; no transformations selected yet',excluded:'Apollo, HUD math/helper owners, Coordinates, input, rendering/resource, lifecycle/settings, events, networking and allocated owners'});
 invoke('jdk8-javac-version',javac,['-version']);invoke('jdk17-java-version',java,['-version']);
 console.log(sources.map(s=>({source:s.source,closure:s.closure.map(c=>({entry:c.entry,major:c.major,unsupported:c.unsupportedMetadata}))})));
}
if(mode==='trial01'){
 const dir=own+'/evidence/trials/01-raw-jdk17',build='fabric-mod/build/client-values-v6-trial01';
 if(fs.existsSync(dir)||fs.existsSync(build))throw Error('Never replay target trial');
 fs.mkdirSync(dir+'/sources',{recursive:true});fs.mkdirSync(build+'/classes',{recursive:true});fs.mkdirSync(build+'/empty-sourcepath',{recursive:true});
 const selection=JSON.parse(fs.readFileSync(own+'/selection.json'));
 if(selection.sources.some(s=>s.closure.some(c=>c.unsupportedMetadata)))throw Error('Unsupported metadata');
 const files=[];for(const s of selection.sources){const target=dir+'/sources/'+s.entry.replace(/\.class$/,'.java');fs.mkdirSync(path.dirname(target),{recursive:true});fs.copyFileSync(s.source,target);files.push(target);}
 json(dir+'/hypothesis.json',{freshTargetCompilerScope:1,reason:'Ten previously unselected complete client pure value/data/geometry units; original Java 17 major 61 and enum $values shape select actual JDK17. Raw CFR source first, no candidate bytecode transformations.',sources:files.map(p=>({path:p,sha256:hash(p)})),dependencies:[{path:deps,sha256:hash(deps)}]});
 const compiler='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe';
 const args=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-classpath',path.resolve(deps),'-sourcepath',path.resolve(build+'/empty-sourcepath'),'-d',path.resolve(build+'/classes'),...files.map(p=>path.resolve(p))];
 const compile=invoke('compile',compiler,args,dir);finishTrial(dir,build,compile.status,selection.sources);
}
if(mode==='prepare02'){
 protect('fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java');
 for(const p of ['decompiled/roundtrip-candidates/events-v2/manifests/raw-listener.json','decompiled/roundtrip-candidates/events-v2/manifests/raw-event-bus.json','decompiled/roundtrip-candidates/events-v2/manifests/joint-contracts-preserve-bound.json','decompiled/roundtrip-candidates/events-v2/manifests/dynamic-marker.json','decompiled/roundtrip-candidates/config-v5/protected-hashes.json','decompiled/roundtrip-candidates/config-v5/manifest-trial-03.json','decompiled/roundtrip-candidates/config-v5/manifest-trial-02.json','decompiled/roundtrip-candidates/config-v5/manifest-trial-01.json','decompiled/roundtrip-candidates/hud-editor-v5/inventory.json','decompiled/roundtrip-candidates/hud-editor-v5/protected-hashes.json','decompiled/roundtrip-candidates/hud-editor-v5/evidence/namespace-view-summary.json','decompiled/roundtrip-candidates/hud-editor-v5/evidence/protected-before.json'])protect(p);
 const selection=JSON.parse(fs.readFileSync(own+'/selection.json'));
 const files=selection.sources.filter(s=>/\/(CHRCRHIHIIIHCRIHHOHHCCCHHHICOC|IOCOCCRCOORRCRIIHHHICRROHROROC)\.java$/.test(s.source));
 const dir=own+'/evidence/trials/02-source-structure';if(fs.existsSync(dir))throw Error('No replay');
 for(const s of files){const target=dir+'/sources/'+s.entry.replace(/\.class$/,'.java');fs.mkdirSync(path.dirname(target),{recursive:true});fs.copyFileSync(s.source,target);}
 json(dir+'/source-selection.json',files);
}
if(mode==='trial02'){
 const dir=own+'/evidence/trials/02-source-structure',build='fabric-mod/build/client-values-v6-trial02';
 if(fs.existsSync(build)||fs.existsSync(dir+'/compile.invocation.json'))throw Error('Never replay target trial');
 fs.mkdirSync(build+'/classes',{recursive:true});fs.mkdirSync(build+'/empty-sourcepath',{recursive:true});
 const sources=JSON.parse(fs.readFileSync(dir+'/source-selection.json')),files=sources.map(s=>dir+'/sources/'+s.entry.replace(/\.class$/,'.java'));
 json(dir+'/hypothesis.json',{freshTargetCompilerScope:2,reason:'Pair original checkcast/store precedes false-return branch: recover Java17 pattern binding. Roman replacement original branches over positive replacement block: recover positive if instead of CFR negative continue. No bytecode/source instructions copied; Java syntax only; known dead-local frame barriers retained.',sources:files.map(p=>({path:p,sha256:hash(p)})),dependencies:[{path:deps,sha256:hash(deps)}]});
 const compiler='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe';
 const args=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-classpath',path.resolve(deps),'-sourcepath',path.resolve(build+'/empty-sourcepath'),'-d',path.resolve(build+'/classes'),...files.map(p=>path.resolve(p))];
 const compile=invoke('compile',compiler,args,dir);finishTrial(dir,build,compile.status,sources);
}
const asm=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n);
if(mode==='final'){
 const dir=own+'/evidence/trials/03-final-complete',build='fabric-mod/build/client-values-v6-final';
 if(fs.existsSync(dir)||fs.existsSync(build))throw Error('Never replay final compiler');
 fs.mkdirSync(dir+'/sources',{recursive:true});fs.mkdirSync(build+'/classes',{recursive:true});fs.mkdirSync(build+'/empty-sourcepath',{recursive:true});
 const selection=JSON.parse(fs.readFileSync(own+'/selection.json'));
 const files=[];for(const s of selection.sources){const changed=/\/(CHRCRHIHIIIHCRIHHOHHCCCHHHICOC|IOCOCCRCOORRCRIIHHHICRROHROROC)\.java$/.test(s.source);const from=changed?own+'/evidence/trials/02-source-structure/sources/'+s.entry.replace(/\.class$/,'.java'):s.source;const target=dir+'/sources/'+s.entry.replace(/\.class$/,'.java');fs.mkdirSync(path.dirname(target),{recursive:true});fs.copyFileSync(from,target);files.push(target);}
 json(dir+'/hypothesis.json',{targetCompilerInvocation:3,role:'Final complete source closure; no new source hypothesis. Ten sources include precisely two justified source syntax repairs, followed by explicit unchanged candidate-only dead-local pruning.',sources:files.map(p=>({path:p,sha256:hash(p)})),dependencies:[{path:deps,sha256:hash(deps)}]});
 const compiler='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe';
 const args=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-classpath',path.resolve(deps),'-sourcepath',path.resolve(build+'/empty-sourcepath'),'-d',path.resolve(build+'/classes'),...files.map(p=>path.resolve(p))];
 const compile=invoke('compile',compiler,args,dir);finishTrial(dir,build,compile.status,selection.sources);
 if(compile.status!==0)throw Error('Final compilation failed; retain all outputs');
 const tool='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java';protect(tool);for(const p of asm)protect(p);
 fs.mkdirSync(build+'/tool-classes',{recursive:true});
 const tc=invoke('pruner-compile',compiler,['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-cp',asm.map(p=>path.resolve(p)).join(path.delimiter),'-d',path.resolve(build+'/tool-classes'),path.resolve(tool)],dir);
 if(tc.status!==0)throw Error('Tool compile');
 const toolFiles=walk(build+'/tool-classes').filter(p=>p.endsWith('.class')).sort();
 zipWrite(dir+'/pruner-classes.zip',toolFiles.map(p=>({name:p.substring((build+'/tool-classes/').length),bytes:fs.readFileSync(p)})));
 const cp=[build+'/tool-classes',...asm].map(p=>path.resolve(p)).join(path.delimiter);
 const snap=invoke('pruner-snapshot',java,['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',path.resolve(build+'/classes'),'--report',path.resolve(build+'/pruner-input.tsv')],dir);if(snap.status!==0)throw Error('Snapshot');
 const prune=invoke('pruner',java,['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--input',path.resolve(build+'/classes'),'--expect-input',path.resolve(build+'/pruner-input.tsv'),'--source',path.resolve(tool),'--encoding','compact','--output',path.resolve(build+'/pruned-classes'),'--report',path.resolve(build+'/pruner-report.json')],dir);
 for(const n of ['pruner-input.tsv','pruner-report.json'])if(fs.existsSync(build+'/'+n))fs.copyFileSync(build+'/'+n,dir+'/'+n);
 const transformed=fs.existsSync(build+'/pruned-classes')?walk(build+'/pruned-classes').filter(p=>p.endsWith('.class')).sort():[];
 zipWrite(dir+'/adapted-classes.zip',transformed.map(p=>({name:p.substring((build+'/pruned-classes/').length),bytes:fs.readFileSync(p)})));
 json(dir+'/adapted-output-inventory.json',{prunerExit:prune.status,complete:prune.status===0,archive:dir+'/adapted-classes.zip',archiveSha256:hash(dir+'/adapted-classes.zip'),outputs:transformed.map(p=>({entry:p.substring((build+'/pruned-classes/').length),sha256:hash(p),length:fs.statSync(p).size}))});
 if(prune.status!==0)throw Error('Pruner rejected; partial outputs retained and never accepted');
 const strict=invoke('adapted-strict',java,['-Xmx768m',path.resolve('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),'--original',path.resolve('lunar-original.jar'),'--recompiled',path.resolve(build+'/pruned-classes'),'--output',path.resolve(dir+'/adapted-equivalence.json')],dir);
 const report=JSON.parse(fs.readFileSync(dir+'/adapted-equivalence.json'));json(dir+'/adapted-selected-results.json',{...report,original_only:undefined});
 const expected=selection.sources.flatMap(s=>s.closure.map(c=>c.entry)).sort(),actual=transformed.map(p=>p.substring((build+'/pruned-classes/').length)).sort();
 json(dir+'/adapted-scope-result.json',{prunerExit:prune.status,strictExit:strict.status,expected,actual,completeClosure:JSON.stringify(expected)===JSON.stringify(actual),selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved,errors:report.errors,sourceCount:selection.sources.length});
 console.log(JSON.stringify({strictExit:strict.status,selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved,results:report.results.filter(r=>r.status!=='MATCH')},null,2));
}
function finishTrial(dir,build,compileExit,sources){
 const classes=walk(build+'/classes').filter(p=>p.endsWith('.class')).sort();
 const outputs=classes.map(p=>({entry:p.substring((build+'/classes/').length),sha256:hash(p),length:fs.statSync(p).size}));
 zipWrite(dir+'/emitted-classes.zip',classes.map((p,i)=>({name:outputs[i].entry,bytes:fs.readFileSync(p)})));
 json(dir+'/emitted-classes.json',{archive:dir+'/emitted-classes.zip',sha256:hash(dir+'/emitted-classes.zip'),outputs});
 let strictExit=null,report=null;
 if(classes.length){const r=invoke('strict',java,['-Xmx768m',path.resolve('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),'--original',path.resolve('lunar-original.jar'),'--recompiled',path.resolve(build+'/classes'),'--output',path.resolve(dir+'/class-equivalence.json')],dir);strictExit=r.status;if(fs.existsSync(dir+'/class-equivalence.json'))report=JSON.parse(fs.readFileSync(dir+'/class-equivalence.json'));}
 if(report){
  json(dir+'/selected-results.json',{...report,original_only:undefined,results:report.results?.filter(r=>r.status!=='ORIGINAL_ONLY')});
  for(const o of outputs){const r=invoke(o.entry.slice(o.entry.lastIndexOf('/')+1,-6),javap,['-v','-p','-c','-classpath',path.resolve(build+'/classes'),o.entry.slice(0,-6).replaceAll('/','.')],dir+'/candidate-disassembly');if(r.status!==0)throw Error('Candidate disassembly');}
 }
 const expected=sources.flatMap(s=>s.closure.map(c=>c.entry)).sort(),actual=outputs.map(o=>o.entry).sort();
 const closure={expected,actual,exact:JSON.stringify(expected)===JSON.stringify(actual)};
 json(dir+'/scope-result.json',{compileExit,strictExit,completeOutputClosure:closure,sourceCount:sources.length,outputCount:outputs.length,report:dir+'/class-equivalence.json'});
 console.log(JSON.stringify({compileExit,strictExit,outputCount:outputs.length,closureExact:closure.exact,summary:report?.summary,firstKeys:report?Object.keys(report):[]},null,2));
}
if(mode==='audit'){
 const selection=JSON.parse(fs.readFileSync(own+'/selection.json'));
 const final=own+'/evidence/trials/03-final-complete';
 const ordinary=JSON.parse(read('decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'));
 const adaptedBase=JSON.parse(read('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'));
 const baseStrings=JSON.stringify(adaptedBase);
 const raw=JSON.parse(fs.readFileSync(final+'/class-equivalence.json'));
 const adapted=JSON.parse(fs.readFileSync(final+'/adapted-equivalence.json'));
 if(!adapted.selected_scope_matches||adapted.matched!==12)throw Error('No complete adapted pass');
 const ordinaryEntries=raw.results.filter(r=>r.status==='MATCH').map(r=>r.entry).sort();
 const adaptedEntries=adapted.results.filter(r=>r.status==='MATCH'&&!ordinaryEntries.includes(r.entry)).map(r=>r.entry).sort();
 for(const e of [...ordinaryEntries,...adaptedEntries])if(ordinary.ordinary_entries.includes(e)||baseStrings.includes(e))throw Error('Already accepted identity '+e);
 const trials=[];
 for(const n of ['01-raw-jdk17','02-source-structure','03-final-complete']){
  const dir=own+'/evidence/trials/'+n;
  const report=JSON.parse(fs.readFileSync(dir+'/class-equivalence.json'));
  const archive=zipRead(dir+'/emitted-classes.zip');
  const emitted=JSON.parse(fs.readFileSync(dir+'/emitted-classes.json'));
  for(const r of report.results){const b=archive.get(r.entry)?.bytes();if(!b||crypto.createHash('sha256').update(b).digest('hex')!==r.recompiled_sha256)throw Error('Archive/report chain '+r.entry);}
  if(archive.size!==report.selected||emitted.outputs.length!==report.selected)throw Error('Output coverage');
  trials.push({trial:n,compileExit:JSON.parse(fs.readFileSync(dir+'/compile.invocation.json')).exit,strictExit:JSON.parse(fs.readFileSync(dir+'/strict.invocation.json')).exit,selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved,fullScope:dir+'/scope-result.json',failures:report.results.filter(r=>r.status!=='MATCH').map(r=>({entry:r.entry,status:r.status,differingFacts:r.differences.length,facts:r.differences})),archiveSha256:hash(dir+'/emitted-classes.zip')});
 }
 const adaptedZip=zipRead(final+'/adapted-classes.zip'),pruner=JSON.parse(fs.readFileSync(final+'/pruner-report.json'));
 for(const r of adapted.results){const b=adaptedZip.get(r.entry)?.bytes();if(!b||crypto.createHash('sha256').update(b).digest('hex')!==r.recompiled_sha256)throw Error('Adapted archive chain');const stage=pruner.classes.find(c=>c.entry===r.entry);const start=raw.results.find(x=>x.entry===r.entry);if(!stage||stage.input_sha256!==start.recompiled_sha256||stage.output_sha256!==r.recompiled_sha256||r.original_sha256!==start.original_sha256)throw Error('Adapted binding');}
 const closure=[];
 for(const s of selection.sources){
  const src=final+'/sources/'+s.entry.replace(/\.class$/,'.java'),canonical=own+'/src/'+s.entry.replace(/\.class$/,'.java');
  fs.mkdirSync(path.dirname(canonical),{recursive:true});if(fs.existsSync(canonical)){if(hash(src)!==hash(canonical))throw Error('Canonical source drift');}else fs.copyFileSync(src,canonical);
  const entries=s.closure.map(c=>c.entry);const rawComplete=entries.every(e=>ordinaryEntries.includes(e));
  closure.push({source:canonical,sha256:hash(canonical),rawSource:s.source,rawSourceSha256:s.sourceSha256,sourceChanged:hash(canonical)!==s.sourceSha256,finalCompilerSnapshot:src,entries,completeOrdinary:rawComplete,completeAdaptedPipeline:entries.every(e=>adapted.results.some(r=>r.entry===e&&r.status==='MATCH')),stage:rawComplete?'ordinary':'ordinary compile + unchanged generic candidate-only PruneDeadFrameLocals compact',typeStage:null,nameStage:null,memberStage:null});
 }
 const invocations=walk(evidence).filter(p=>p.endsWith('.invocation.json')).sort().map(p=>({receipt:p,...JSON.parse(fs.readFileSync(p))}));
 json(evidence+'/invocation-inventory.json',{targetCompilerExperiments:2,finalCompleteSourceCompilations:1,targetCompilerTotal:3,unchangedStrictInvocations:4,helperCompilerInvocations:1,disassemblyInvocations:invocations.filter(i=>i.executable.endsWith('/javap.exe')).length,invocations});
 json(evidence+'/source-closures.json',closure);
 json(evidence+'/class-additions.json',{baselineOrdinary:192,baselineAdaptedExcludingOrdinary:41,ordinary:ordinaryEntries,adaptedExcludingOrdinary:adaptedEntries,total:ordinaryEntries.length+adaptedEntries.length,ordinaryCompleteSourceUnits:closure.filter(c=>c.completeOrdinary).length,completeSourceUnits:closure.length,historical92Overlap:0,historical92Reason:'all additions belong to com/moonsworth/lunar/client/util; historical holders belong to Apollo. No historical holder selected or compiled.',fifthCycleOverlap:0});
 json(evidence+'/failure-scopes.json',trials);
 const pins=p=>({path:p,sha256:hash(p),bytes:fs.statSync(p).size});
 const depsPins=[deps,...asm].map(p=>{protect(p);return pins(p);});
 const toolFiles=walk('fabric-mod/build/client-values-v6-final/tool-classes').filter(p=>p.endsWith('.class')).sort();
 json(evidence+'/chain.json',{policy:'resolved-class-structure-v1',original:pins('lunar-original.jar'),oracle:pins('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),pruner:pins('fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'),sourceClosures:pins(evidence+'/source-closures.json'),invocations:pins(evidence+'/invocation-inventory.json'),dependencies:depsPins,prunerClassArchive:pins(final+'/pruner-classes.zip'),prunerClasses:toolFiles.map(pins),rawArchive:pins(final+'/emitted-classes.zip'),rawReport:pins(final+'/class-equivalence.json'),prunerInput:pins(final+'/pruner-input.tsv'),prunerReport:pins(final+'/pruner-report.json'),adaptedArchive:pins(final+'/adapted-classes.zip'),adaptedReport:pins(final+'/adapted-equivalence.json'),targetLoadingOrExecution:false,toolSourceLaunch:'strict verifier uses installed JDK17 source launcher; target class bytes are parsed, never classloaded',noOriginalCodeOrFrameGrafting:true,unusedTransformations:['namespace/type view','synthetic names','member names','metadata restoration','constant-pool insertion']});
 console.log(JSON.stringify({ordinaryEntries,adaptedEntries,completeSourceUnits:closure.length,invocationCount:invocations.length},null,2));
}
if(mode==='metadata'){
 const selection=JSON.parse(fs.readFileSync(own+'/selection.json'));
 const names=new Set(selection.sources.map(s=>path.basename(s.source)));
 const oldSources=walk('decompiled/roundtrip-candidates').filter(p=>!p.startsWith(own+'/')&&names.has(path.basename(p)));
 if(oldSources.length)throw Error('Previously held source owners require documented material hypothesis '+oldSources.join(','));
 const dependencies=[];const owners=new Map();
 for(const p of [deps,...asm]){
  const entries=zipRead(p),classes=[...entries.keys()].filter(n=>n.endsWith('.class'));
  const mr=classes.filter(n=>n.startsWith('META-INF/versions/'));
  const targetOwners=classes.filter(n=>n.startsWith('com/moonsworth/lunar/client/'));
  if(targetOwners.length)throw Error('Target bytes on dependency classpath');
  for(const c of classes){if(c==='module-info.class'||/^META-INF\/versions\/\d+\/module-info\.class$/.test(c))continue;if(owners.has(c))throw Error('Conflicting dependency class owner '+c);owners.set(c,p);}
  dependencies.push({path:p,sha256:hash(p),classCount:classes.length,moduleDescriptors:classes.filter(c=>c==='module-info.class'||/^META-INF\/versions\/\d+\/module-info\.class$/.test(c)),multiReleaseClassEntries:mr,duplicateArchiveEntries:false,originalClientTargetEntries:targetOwners});
 }
 json(evidence+'/scope-boundaries.json',{earlierCandidateSourceNameCollisions:oldSources,scan:'existing candidate file paths only, no previous compiler/oracle/transformation replay',ownership:'all selected original class owners are com/moonsworth/lunar/client/util; genuine annotation/tool libraries are dependencies only',excluded:['Apollo','accepted HUD math/helpers','all Coordinates','input','render/resource','events','settings/lifecycle','network/config','all other allocated workstreams'],newlyRecoveredThirdPartyClasses:0,registeredManifest:null});
 json(evidence+'/dependency-classpath-audit.json',{dependencies,conflictingOwners:[],allClientTargetsAbsent:true,moduleDescriptorPolicy:'Standalone module-info.class files are recorded module descriptors, not competing class binary owners; dependencies are on classpath, not module path. Initial readback checker incorrectly treated module descriptors as ordinary classes; failed script and diagnostic retained.',views:'No shaded donor archive or custom dependency type view; genuine standalone Lombok plus helper-only ASM core/tree/analysis. Duplicate ZIP entry names rejected; multi-release entries retained distinctly, never flattened.'});
 json(evidence+'/authoring-incidents.json',{measurementReplays:0,targetExecutionIncidents:0,notes:[{kind:'unavailable-path',action:'glob tools/**/*.jar',result:'tools directory does not exist; located existing dependency by sealed evidence path; no compiler/oracle invocation'},{kind:'preflight-command',exit:1,command:'Get-ChildItem decompiled/render-complete/raw/com/moonsworth/lunar/client/util -File -Filter *.java | Where-Object Length -lt 6500 | Sort-Object Length | ForEach-Object { ... source imports ... }',result:'No output; discovery moved to owned Node script; no target compilation or oracle invocation'},{kind:'preflight-command',exit:1,command:'py --version; Get-ChildItem ...; Get-Content ...',result:'No output; Python launcher unavailable for useful work; subsequent discovery used installed Node, no downloads. This was tool discovery, not a compiler scope.'}],inputTiming:'Coordination/FIFTH and orientation files were initially read before guard creation; their fingerprints and every raw source/dependency/oracle/JDK pin were captured before first target compiler/oracle use. Additional read-only sealed pointer records were pinned before subsequent measurement; no protected input was written.'});
 console.log(JSON.stringify({previousCandidateSourceCollisions:oldSources.length,dependencyArchives:dependencies.length,dependencyOwnerConflicts:0},null,2));
}
if(mode==='compiler-version'){
 if(fs.existsSync(evidence+'/jdk17-javac-version.invocation.json'))throw Error('Version already captured');
 invoke('jdk17-javac-version','C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe',['-version']);
}
if(mode==='seal'){
 if(fs.existsSync(own+'/inventory.json'))throw Error('Already sealed; no background/late writes');
 const ps='C:/Program Files/PowerShell/7/pwsh.exe';protect(ps);
 const r=invoke('independent-readback',ps,['-NoProfile','-File',path.resolve(own+'/Verify-Evidence.ps1')]);
 if(r.status!==0)throw Error('Independent evidence verification failed; preserve diagnostic and inspect');
 const invocations=walk(evidence).filter(p=>p.endsWith('.invocation.json')).sort().map(p=>({receipt:p,...JSON.parse(fs.readFileSync(p))}));
 json(evidence+'/invocation-inventory.json',{targetCompilerExperiments:2,finalCompleteSourceCompilations:1,targetCompilerTotal:3,unchangedStrictInvocations:4,helperCompilerInvocations:1,disassemblyInvocations:39,javaProcessInvocations:52,independentEvidenceReadbackInvocations:1,invocations});
 const chain=JSON.parse(fs.readFileSync(evidence+'/chain.json'));chain.invocations={path:evidence+'/invocation-inventory.json',sha256:hash(evidence+'/invocation-inventory.json'),bytes:fs.statSync(evidence+'/invocation-inventory.json').size};chain.evidenceReadback={path:evidence+'/evidence-readback.json',sha256:hash(evidence+'/evidence-readback.json')};json(evidence+'/chain.json',chain);
 const final=own+'/evidence/trials/03-final-complete';
 for(const n of ['01-raw-jdk17','02-source-structure','03-final-complete']){const z=zipRead(own+'/evidence/trials/'+n+'/emitted-classes.zip');for(const e of z.values())e.bytes();}
 for(const p of [final+'/adapted-classes.zip',final+'/pruner-classes.zip'])for(const e of zipRead(p).values())e.bytes();
 const inputs=Object.entries(guards).sort(([a],[b])=>a.localeCompare(b)).map(([p,beforeSha256])=>{const afterSha256=hash(p);if(beforeSha256!==afterSha256)throw Error('Protected input drift '+p);return {path:p,beforeSha256,afterSha256,unchanged:true};});
 json(own+'/protected-hashes.json',{schema:'client-values-v6-protected-inputs-v1',allUnchanged:true,inputCount:inputs.length,inputTiming:'Every recorded raw source, original, oracle, compiler/runtime pin and target dependency was captured before first target measurement. Initial orientation reads preceded guard capture; later sealed pointer/dependency inputs were captured before use.',inputs});
 const doc='fabric-mod/docs/deobfuscation/roundtrip/client-values-v6.md';if(!fs.existsSync(doc))throw Error('Missing new doc');
 const files=[...walk(own).filter(p=>p!==own+'/inventory.json'),doc].sort();
 const inventory={schema:'client-values-v6-terminal-inventory-v1',registeredManifest:null,ownDoc:doc,artifactCount:files.length,files:files.map(p=>({path:p,sha256:hash(p),bytes:fs.statSync(p).size}))};
 json(own+'/inventory.json',inventory);
 for(const f of inventory.files)if(hash(f.path)!==f.sha256||fs.statSync(f.path).size!==f.bytes)throw Error('Terminal inventory drift');
 console.log(JSON.stringify({sealed:true,artifacts:inventory.artifactCount,protectedInputCount:inputs.length,allProtectedInputsUnchanged:true,inventory:own+'/inventory.json',inventorySha256:hash(own+'/inventory.json'),newOrdinary:8,newAdaptedExcludingOrdinary:4,completeSourceUnits:10},null,2));
}
