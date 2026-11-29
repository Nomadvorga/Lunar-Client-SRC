// Bounded, offline HUD-v5 orchestration. Does not define or execute target classes.
const fs=require('fs'), path=require('path'), crypto=require('crypto'), zlib=require('zlib'), cp=require('child_process');
const root=path.resolve(__dirname,'../../../..');
const own='decompiled/roundtrip-candidates/hud-editor-v5', build='fabric-mod/build/hud-editor-v5-proof';
const abs=p=>path.isAbsolute(p)?p:path.join(root,p), rel=p=>path.relative(root,abs(p)).replaceAll('\\','/');
const read=p=>fs.readFileSync(abs(p)), hash=p=>sha(read(p)), sha=b=>crypto.createHash('sha256').update(b).digest('hex');
function write(p,s){fs.mkdirSync(path.dirname(abs(p)),{recursive:true});fs.writeFileSync(abs(p),s,{flag:'wx'});}
const json=(p,v)=>write(p,JSON.stringify(v,null,2)+'\n');
const load=p=>JSON.parse(read(p));
function files(p){return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(p+'/'+e.name):[p+'/'+e.name]).sort();}
const record=p=>({path:rel(p),sha256:hash(p),bytes:read(p).length});
const java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
const javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe';
const javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe';
const H='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const C=H+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', X=C+'/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const owners=[X+'/ICOIIRIRRICCHHCCHRIHCHIROCOOHO',X+'/RRHICHRIRRRCORIIIOICHIOIROCCRO',X+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'];
const tools=['CompilationNamespaceView','RecoveredClassVerifier','PruneDeadFrameLocals','StackMapFrameAudit','RestoreSyntheticMethodNames'];
const toolSources=tools.map(n=>'fabric-mod/tools/deobfuscation/'+n+'.java').concat('decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java');
const asmNames=['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'];
const asm=asmNames.map(n=>abs(own+'/dependencies/'+n)).join(path.delimiter);
const toolcp=abs(build+'/tools')+path.delimiter+asm;
function run(name,exe,args,inputs=[],allowed=[0]){
  const p=own+'/evidence/commands/'+name;
  json(p+'.command.json',{schema:'offline-command-v1',executable:{path:exe,sha256:hash(exe)},arguments:args,workingDirectory:'.',inputs:inputs.map(record),targetLoading:false});
  const start=new Date().toISOString();
  const r=cp.spawnSync(exe,args,{cwd:root,encoding:'utf8',maxBuffer:64*1024*1024,windowsHide:true});
  write(p+'.stdout.txt',r.stdout||'');write(p+'.stderr.txt',r.stderr||'');
  json(p+'.result.json',{started:start,finished:new Date().toISOString(),exitCode:r.status,signal:r.signal,error:r.error?String(r.error):null,stdoutSha256:hash(p+'.stdout.txt'),stderrSha256:hash(p+'.stderr.txt')});
  console.log(name+': '+r.status);
  if(!allowed.includes(r.status))throw Error(name+' failed: '+r.stderr);
  return r.status;
}
function zipEntries(){
 const b=read('lunar-original.jar');let e=b.length-22;while(e>=b.length-65558&&b.readUInt32LE(e)!==0x06054b50)e--;
 if(e<0)throw Error('ZIP EOCD missing'); const n=b.readUInt16LE(e+10);let at=b.readUInt32LE(e+16);const m=new Map();
 for(let i=0;i<n;i++){if(b.readUInt32LE(at)!==0x02014b50)throw Error('ZIP central signature');const method=b.readUInt16LE(at+10),size=b.readUInt32LE(at+20),nl=b.readUInt16LE(at+28),xl=b.readUInt16LE(at+30),cl=b.readUInt16LE(at+32),off=b.readUInt32LE(at+42),name=b.toString('utf8',at+46,at+46+nl);if(m.has(name))throw Error('Duplicate ZIP');m.set(name,()=>{const p=off+30+b.readUInt16LE(off+26)+b.readUInt16LE(off+28),raw=b.subarray(p,p+size);return method===0?raw:method===8?zlib.inflateRawSync(raw):(()=>{throw Error('ZIP compression')})();});at+=46+nl+xl+cl;}
 return m;
}
function strict(name,input,baseline='lunar-original.jar'){
 const dest=own+'/evidence/'+name+'.strict.json';
 const exit=run(name+'-strict',java,['-Xmx768m','-cp',abs(build+'/tools'),'RecoveredClassVerifier','--original',abs(baseline),'--recompiled',abs(input),'--output',abs(dest)],['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',...(fs.statSync(abs(baseline)).isDirectory()?files(baseline):[baseline]),...files(input)],[0,1]);
 const j=load(dest);const selected=files(input).filter(p=>p.endsWith('.class')).map(p=>p.substring(input.length+1)).sort();
 const entries=j.results.map(r=>r.entry).sort();if(JSON.stringify(selected)!==JSON.stringify(entries))throw Error('Complete emitted scope differs from strict report');
 console.log(JSON.stringify({exit,selected:j.selected,matched:j.matched,mismatched:j.mismatched,unresolved:j.unresolved,original_missing:j.original_missing}));
 return j;
}
function facts(name,input,baseline='lunar-original.jar'){
 run(name+'-facts',java,['-Xmx768m','-cp',toolcp,'PipelineFacts',abs(baseline),abs(input),abs(own+'/evidence/'+name+'.facts.json'),name],[...toolSources, ...(fs.statSync(abs(baseline)).isDirectory()?files(baseline):[baseline]),...files(input)]);
}
function restoreTrial(n){
 const trial=build+'/trial-'+n, input=trial+'/raw-classes';if(!files(input).length)return;
 run('trial-'+n+'-restore',java,['-Xmx768m','-cp',toolcp,'CompilationNamespaceView','restore','--config',abs(own+'/namespace.json'),'--input',abs(input),'--output',abs(trial+'/restored'),'--tool-source',abs('fabric-mod/tools/deobfuscation/CompilationNamespaceView.java')],[own+'/namespace.json',...files(input),...toolSources]);
 const out=trial+'/restored/classes';strict('trial-'+n,out);facts('trial-'+n,out);
}
function trial(n){
 if(!['01','02','03','04-final'].includes(n))throw Error('Outside bounded compiler budget');
 const p=build+'/trial-'+n;if(fs.existsSync(abs(p)))throw Error('Trial already exists; no replay');
 const sr=own+'/sources';const snapshots=own+'/evidence/trial-'+n+'/sources';for(const f of files(sr))write(snapshots+'/'+f.substring(sr.length+1),read(f));
 fs.mkdirSync(abs(p+'/raw-classes'),{recursive:true});fs.mkdirSync(abs(p+'/empty-sourcepath'));
 const sources=(n==='01'?owners:[owners[0]]).map(o=>sr+'/'+o+'.java');const deps=[build+'/namespace-view/view.jar',own+'/dependencies/lombok-1.18.30.jar'];
 const args=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',abs(p+'/empty-sourcepath'),'-classpath',deps.map(abs).join(path.delimiter),'-d',abs(p+'/raw-classes'),...sources.map(abs)];
 const exit=run('trial-'+n+'-compile',javac,args,[...sources,...deps],[0,1]);
 json(own+'/evidence/trial-'+n+'/compiler-summary.json',{experiment:n,compileExit:exit,sources:sources.map(record),allEmitted:files(p+'/raw-classes').map(record),ordinary:false,adaptation:'Pinned namespace view; inverse applied to every emitted class.'});
 restoreTrial(n);
}
function setup(){
 if(fs.existsSync(abs(own+'/evidence/setup.json'))||fs.existsSync(abs(build)))throw Error('Existing setup; do not replay');
 fs.mkdirSync(abs(build),{recursive:true});
 const old='decompiled/roundtrip-candidates/hud-editor-v3';
 const inputs=owners.map((o,i)=>i<2?old+'/experiments/layout/sources/'+o+'.java':'decompiled/render-complete/raw/'+o+'.java');
 const deps=asmNames.slice(0,3).map(n=>'decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/'+n);
 const analysis=path.join(process.env.USERPROFILE,'.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar');
 const protectedInputs=['lunar-original.jar',...toolSources,...inputs,...deps,analysis,old+'/dependencies/lombok-1.18.30.jar',java,javac,javap,
 'fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v3.md','fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v4.md',
 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/cumulative-ledger.json',
 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json'];
 const records=protectedInputs.map(p=>({path:p===analysis?'$LOCAL_GRADLE_CACHE/org.ow2.asm/asm-analysis/9.8/asm-analysis-9.8.jar':path.isAbsolute(p)?p:rel(p),sha256:hash(p),bytes:read(p).length}));
 if(hash('lunar-original.jar')!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'||hash(toolSources[1])!=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')throw Error('Protected input identity drift');
 json(own+'/evidence/protected-before.json',records);
 const sourceRecords=[];for(let i=0;i<owners.length;i++){const dest=own+'/source-inputs/'+owners[i]+'.java';write(dest,read(inputs[i]));sourceRecords.push({owner:owners[i],input:record(inputs[i]),snapshot:record(dest)});}
 const depRecords=[];for(let i=0;i<asmNames.length;i++){const source=i<3?deps[i]:analysis,dest=own+'/dependencies/'+asmNames[i];write(dest,read(source));depRecords.push({source:i<3?record(source):{path:'$LOCAL_GRADLE_CACHE/org.ow2.asm/asm-analysis/9.8/asm-analysis-9.8.jar',sha256:hash(source)},copied:record(dest)});}
 const lombok=own+'/dependencies/lombok-1.18.30.jar';write(lombok,read(old+'/dependencies/lombok-1.18.30.jar'));depRecords.push({source:record(old+'/dependencies/lombok-1.18.30.jar'),copied:record(lombok)});
 for(const source of toolSources)write(own+'/evidence/tool-sources/'+path.basename(source),read(source));
 const entries=zipEntries(),aliases=[H,C,X].map((o,i)=>({original:o,temporary:'recovery/hudeditor/v5/view/c'+i+'/'+o.substring(o.lastIndexOf('/')+1),originalClassSha256:sha(entries.get(o+'.class')())}));
 const config={schemaVersion:1,originalJarSha256:hash('lunar-original.jar'),aliases};json(own+'/namespace.json',config);
 const canonical=new Map([...entries.keys()].filter(n=>n.endsWith('.class')).map(n=>[n.slice(0,-6).replaceAll('/','.').replaceAll('$','.'),n.slice(0,-6)]));
 const mapping=new Map(aliases.map(a=>[a.original,a.temporary]));
 for(let i=0;i<owners.length;i++){
  const source=read(inputs[i]).toString('utf8');
  const out=source.split('\n').map(line=>line.trimStart().startsWith('package ')?line:line.replace(/com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*/g,whole=>{let token=whole;while(token.includes('.')){if(canonical.has(token)){const o=canonical.get(token);return mapping.has(o)?mapping.get(o).replaceAll('/','.').replaceAll('$','.')+whole.substring(token.length):whole;}token=token.substring(0,token.lastIndexOf('.'));}return whole;})).join('\n');
  write(own+'/sources/'+owners[i]+'.java',out);
 }
 const selected=[owners[0]+'.class',owners[0]+'$1.class',owners[0]+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class',owners[0]+'$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class',owners[0]+'$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class',owners[1]+'.class',owners[2]+'.class'];
 const ordinary=load('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/cumulative-ledger.json');const adapted=load('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json');
 const baselineText=JSON.stringify({ordinary:ordinary.structurally_matched_entries_any_batch,adapted});const overlap=selected.filter(e=>baselineText.includes(e));if(overlap.length)throw Error('Selected accepted baseline class '+overlap);
 json(own+'/evidence/setup.json',{schema:'hud-editor-v5-setup-v1',sourceRecords,dependencies:depRecords,expectedEmitted:selected,baselineOrdinaryCount:155,baselineAdaptedCount:23,baselineOverlap:overlap,budget:{compilerExperiments:3,optionalFinalNewCompleteClosure:1},excluded:'Accepted v2/v3/v4 helpers, context annotation-only failure, Coordinates classes, scaled-resolution util ownership',noReplay:true});
 run('tool-compile',javac,['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',asm,'-d',abs(build+'/tools'),...toolSources.map(abs)],[...toolSources,...asmNames.map(n=>own+'/dependencies/'+n)]);
 run('java-version',java,['-version']);run('javac-version',javac,['-version']);
 run('namespace-build',java,['-Xmx1024m','-cp',toolcp,'CompilationNamespaceView','build-view','--config',abs(own+'/namespace.json'),'--input',abs('lunar-original.jar'),'--output',abs(build+'/namespace-view'),'--tool-source',abs(toolSources[0])],['lunar-original.jar',own+'/namespace.json',...toolSources]);
 for(let i=0;i<selected.length;i++)run('original-javap-'+i,javap,['-v','-p','-c','-s','-classpath',abs('lunar-original.jar'),selected[i].slice(0,-6).replaceAll('/','.')],['lunar-original.jar']);
}
module.exports={fs,path,cp,zlib,root,own,build,abs,rel,read,hash,sha,write,json,load,files,record,java,javac,javap,H,C,X,owners,toolSources,asmNames,asm,toolcp,run,zipEntries,strict,facts,restoreTrial,trial,setup};
if(require.main===module){const action=process.argv[2];if(action==='setup')setup();else if(action==='trial')trial(process.argv[3]);else throw Error('Unknown action');}
