// New-scope-only orchestration. All historical HUD files are read-only inputs.
const fs=require('fs'),path=require('path'),crypto=require('crypto'),zlib=require('zlib'),cp=require('child_process');
const root=path.resolve(__dirname,'../../../..'),own='decompiled/roundtrip-candidates/hud-switch-field-v5',old='decompiled/roundtrip-candidates/hud-editor-v5';
const abs=p=>path.isAbsolute(p)?p:path.join(root,p),rel=p=>path.relative(root,abs(p)).replaceAll('\\','/');
const read=p=>fs.readFileSync(abs(p)),sha=b=>crypto.createHash('sha256').update(b).digest('hex'),hash=p=>sha(read(p));
const record=p=>({path:rel(p),sha256:hash(p),bytes:read(p).length}),load=p=>JSON.parse(read(p));
function assert(b,m){if(!b)throw Error(m);}
function write(p,b){assert(rel(p).startsWith(own+'/')||rel(p)==='fabric-mod/docs/deobfuscation/roundtrip/hud-switch-field-v5.md','Write outside new scope: '+p);fs.mkdirSync(path.dirname(abs(p)),{recursive:true});fs.writeFileSync(abs(p),b,{flag:'wx'});}
const json=(p,v)=>write(p,JSON.stringify(v,null,2)+'\n');
function files(p){return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(p+'/'+e.name):[p+'/'+e.name]).sort();}
const java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe',javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe';
const tool='RestoreStaticSyntheticIntArrayFieldNamesV5',test='TestStaticSyntheticIntArrayFieldNamesV5';
const toolSource=own+'/tools/'+tool+'.java',testSource=own+'/tools/'+test+'.java';
const deps=['asm-9.8.jar'];
const toolcp=[own+'/work/tools',...deps.map(n=>own+'/dependencies/'+n)].map(abs).join(path.delimiter);
function run(name,exe,args,inputs=[],allowed=[0]){
 const p=own+'/evidence/commands/'+name;
 json(p+'.command.json',{schema:'hud-switch-field-v5-command-v1',executable:record(exe),arguments:args,workingDirectory:'.',inputs:inputs.map(record),targetClassesLoadedOrExecuted:false});
 const start=new Date().toISOString(),r=cp.spawnSync(exe,args,{cwd:root,encoding:'utf8',windowsHide:true,maxBuffer:64*1024*1024});
 write(p+'.stdout.txt',r.stdout||'');write(p+'.stderr.txt',r.stderr||'');
 json(p+'.result.json',{started:start,finished:new Date().toISOString(),exitCode:r.status,signal:r.signal,error:r.error?String(r.error):null,stdoutSha256:hash(p+'.stdout.txt'),stderrSha256:hash(p+'.stderr.txt')});
 console.log(name+': '+r.status);assert(allowed.includes(r.status),name+' failed; retained command/result/output');return r.status;
}
function zipMembers(p){
 const b=read(p);let e=b.length-22;while(e>=Math.max(0,b.length-65558)&&b.readUInt32LE(e)!==0x06054b50)e--;
 assert(e>=0,'ZIP EOCD');const count=b.readUInt16LE(e+10);let at=b.readUInt32LE(e+16);const m=new Map();
 for(let i=0;i<count;i++){
  assert(b.readUInt32LE(at)===0x02014b50,'ZIP central signature');const method=b.readUInt16LE(at+10),size=b.readUInt32LE(at+20),plain=b.readUInt32LE(at+24),nl=b.readUInt16LE(at+28),xl=b.readUInt16LE(at+30),cl=b.readUInt16LE(at+32),off=b.readUInt32LE(at+42),name=b.toString('utf8',at+46,at+46+nl);
  assert(!name.startsWith('/')&&!name.split('/').some(s=>s==='..')&&!m.has(name),'Unsafe/duplicate ZIP name');
  const start=off+30+b.readUInt16LE(off+26)+b.readUInt16LE(off+28),raw=b.subarray(start,start+size),bytes=method===0?raw:method===8?zlib.inflateRawSync(raw):null;
  assert(bytes&&bytes.length===plain,'Unsupported ZIP method/size');if(!name.endsWith('/'))m.set(name,bytes);at+=46+nl+xl+cl;
 }
 return m;
}
function archive(directory,output){
 const paths=files(directory),local=[],central=[];let offset=0;const entries=[];
 function crc(bytes){let c=0xffffffff;for(const b of bytes){c^=b;for(let i=0;i<8;i++)c=(c>>>1)^((c&1)?0xedb88320:0);}return (c^0xffffffff)>>>0;}
 for(const p of paths){const name=p.slice(directory.length+1),n=Buffer.from(name),bytes=read(p),checksum=crc(bytes),l=Buffer.alloc(30),c=Buffer.alloc(46);
  l.writeUInt32LE(0x04034b50);l.writeUInt16LE(20,4);l.writeUInt16LE(0x800,6);l.writeUInt32LE(checksum,14);l.writeUInt32LE(bytes.length,18);l.writeUInt32LE(bytes.length,22);l.writeUInt16LE(n.length,26);
  c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(0x800,8);c.writeUInt32LE(checksum,16);c.writeUInt32LE(bytes.length,20);c.writeUInt32LE(bytes.length,24);c.writeUInt16LE(n.length,28);c.writeUInt32LE(offset,42);
  local.push(l,n,bytes);central.push(c,n);offset+=l.length+n.length+bytes.length;entries.push({entry:name,sha256:sha(bytes),bytes:bytes.length});
 }
 const cs=Buffer.concat(central),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(entries.length,8);end.writeUInt16LE(entries.length,10);end.writeUInt32LE(cs.length,12);end.writeUInt32LE(offset,16);write(output,Buffer.concat([...local,cs,end]));
 const m=zipMembers(output);assert(m.size===entries.length,'Archive scope');for(const e of entries)assert(sha(m.get(e.entry))===e.sha256,'Archive member byte identity');return {directory,archive:record(output),entries};
}
function setup(){
 assert(!fs.existsSync(abs(own+'/evidence/setup.json')),'Setup exists; no replay');
 assert(hash(old+'/inventory.json')==='48bf4efb43f8c1d81f378ff3f99731fc1e1c4379b40d8182aa60ddd791434b72','Sealed HUD inventory pin');
 const inv=load(old+'/inventory.json');for(const r of inv.artifacts)assert(hash(r.path)===r.sha256,'Sealed HUD artifact drift: '+r.path);
 const external=[old+'/inventory.json',...inv.artifacts.map(r=>r.path),'lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java',java,javac,process.execPath];
 json(own+'/evidence/protected-before.json',[...new Set(external)].sort().map(record));
 assert(hash('lunar-original.jar')==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','Original pin');
 assert(hash('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')==='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991','Oracle pin');
 for(const n of deps)write(own+'/dependencies/'+n,read(old+'/dependencies/'+n));
 for(const p of ['fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'])write(own+'/evidence/upstream-tool-sources/'+path.basename(p),read(p));
 for(const p of ['evidence/summary.json','evidence/class-archives.json','evidence/source-provenance.json','evidence/repair-02-justification.json','evidence/frame-pruning.json','evidence/experiment-ledger.json','evidence/selected-failures.json','evidence/switch-field-blocker.json','evidence/trial-02-pruned.selected.json','evidence/trial-02-pruned.strict.json.gz','evidence/trial-02-pruned.facts.json','namespace.json'])write(own+'/inputs/hud-editor-v5/'+p,read(old+'/'+p));
 const report=load(old+'/evidence/trial-02-pruned.selected.json'),summary=load(old+'/evidence/summary.json');
 assert(report.selected===5&&report.matched===3&&report.mismatched===2,'Saved complete closure status');
 const owner=summary.selectedFailures[0].sourceUnit;
 for(const p of ['sources/','source-inputs/','evidence/trial-02/sources/'])write(own+'/inputs/hud-editor-v5/'+p+owner+'.java',read(old+'/'+p+owner+'.java'));
 const a=load(old+'/evidence/class-archives.json').archives.find(a=>a.name==='trial-02-pruned');assert(a.entries.length===5&&hash(a.archive.path)===a.archive.sha256,'Saved archive pin');
 const archivePath=own+'/inputs/trial-02-pruned.zip';write(archivePath,read(a.archive.path));const members=zipMembers(archivePath);
 assert(members.size===5&&new Set(report.results.map(r=>r.entry)).size===5,'Complete closure inventory');
 for(const e of a.entries){const r=report.results.find(r=>r.entry===e.entry),bytes=members.get(e.entry);assert(r&&sha(bytes)===e.sha256&&sha(bytes)===r.recompiled_sha256,'Saved class/report pin');write(own+'/work/input/'+e.entry,bytes);}
 const failures=load(old+'/evidence/selected-failures.json'),helper=failures.results.find(r=>r.entry===owner+'$1.class');
 const field=helper.allDifferences.find(d=>d.fact.startsWith('field/')&&d.baseline===null),oldName=JSON.parse(field.fact.slice(6,-'/declaration'.length))[0],newName='HCROHHIRHOCHICRCRIOOHHROIROOHI';
 assert(oldName.startsWith('$SwitchMap$')&&helper.allDifferences.some(d=>d.fact==='field/'+JSON.stringify([newName,'[I'])+'/declaration'&&d.baseline==='4120'),'Reviewed saved field evidence');
 const helperSha=report.results.find(r=>r.entry===helper.entry).recompiled_sha256;
 const spec='static-synthetic-int-array-field-names-v5\n'+report.results.map(r=>'class\t'+r.entry.slice(0,-6)+'\t'+r.recompiled_sha256).sort().join('\n')+'\nfield\t'+owner+'$1\t'+oldName+'\t'+newName+'\t[I\t1018\t'+helperSha+'\n';
 write(own+'/mapping.tsv',spec);
 json(own+'/evidence/reviewed-name-configuration.json',{evidenceOnlyOriginalNameJustification:true,source:record(old+'/evidence/selected-failures.json'),mapping:record(own+'/mapping.tsv'),owner:owner+'$1',oldName,newName,descriptor:'[I',exactFlags:'1018',inputReport:record(old+'/evidence/trial-02-pruned.selected.json'),transformerMayReadOriginalJar:false,transformerMayReadOriginalEvidence:false});
 json(own+'/evidence/extraction-no-replay.json',{schema:'hud-switch-field-v5-saved-complete-closure-v1',upstreamInventory:record(old+'/inventory.json'),inputArchive:record(a.archive.path),preservedArchive:record(archivePath),sourceUnit:owner,source:record(old+'/sources/'+owner+'.java'),compilerSourceSnapshot:record(old+'/evidence/trial-02/sources/'+owner+'.java'),sourceUnchangedBetweenSavedCompileAndCarry:hash(old+'/sources/'+owner+'.java')===hash(old+'/evidence/trial-02/sources/'+owner+'.java'),savedReport:record(old+'/evidence/trial-02-pruned.selected.json'),savedFullReport:record(old+'/evidence/trial-02-pruned.strict.json.gz'),savedCompleteScope:report.results,extracted:files(own+'/work/input').map(record),classEntries:5,clientRecompiled:false,savedCompilerReplayed:false,savedOracleReplayed:false,allNestedAndSyntheticOutputsCarried:true,historicalStatus:'3 MATCH / 2 MISMATCH / 0 UNRESOLVED / 0 original-missing',upstreamAdaptations:['CompilationNamespaceView inverse','Bytecode-backed layout source repair','PruneDeadFrameLocals uniform-compact-v1'],carriedBytesAreCandidatesNotOriginalClasses:true});
 json(own+'/evidence/setup.json',{schema:'hud-switch-field-v5-setup-v1',owner,mapping:record(own+'/mapping.tsv'),budget:{realTransformation:1,unchangedStrictOriginalComparison:1,clientCompilations:0},sealedInputArtifactsVerified:inv.artifacts.length+1,dependencies:deps.map(n=>record(own+'/dependencies/'+n)),toolchain:{java:record(java),javac:record(javac)},writeScope:[own,'fabric-mod/docs/deobfuscation/roundtrip/hud-switch-field-v5.md']});
 console.log('Saved complete five-class closure extracted and pinned; sealed artifacts verified.');
}
function compile(){run('new-tool-and-fixture-compile',javac,['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',abs(own+'/dependencies/asm-9.8.jar'),'-d',abs(own+'/work/tools'),abs(toolSource),abs(testSource),abs(own+'/evidence/upstream-tool-sources/RecoveredClassVerifier.java')],[toolSource,testSource,own+'/dependencies/asm-9.8.jar',own+'/evidence/upstream-tool-sources/RecoveredClassVerifier.java']);}
function fixtures(){run('new-static-field-fixtures',java,['-Xmx512m','-cp',toolcp,test,abs(own+'/fixtures'),abs(own+'/evidence/new-fixtures.json'),abs(toolSource)],[toolSource,testSource,...files(own+'/work/tools'),own+'/dependencies/asm-9.8.jar']);}
function regression(){
 const source=own+'/tools/TestStaticSyntheticFieldRegressionV5.java';
 run('new-targeted-regression-compile',javac,['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',toolcp,'-d',abs(own+'/work/regression-tools'),abs(source)],[source,toolSource,testSource,...files(own+'/work/tools'),own+'/dependencies/asm-9.8.jar']);
 run('new-targeted-regression-fixtures',java,['-Xmx512m','-cp',abs(own+'/work/regression-tools')+path.delimiter+toolcp,'TestStaticSyntheticFieldRegressionV5',abs(own+'/fixtures-regression'),abs(own+'/evidence/targeted-regression.json'),abs(toolSource)],[source,toolSource,testSource,...files(own+'/work/tools'),...files(own+'/work/regression-tools'),own+'/dependencies/asm-9.8.jar']);
 const first=load(own+'/evidence/new-fixtures.json'),second=load(own+'/evidence/targeted-regression.json');
 const failed=first.cases.filter(c=>!c.passed);assert(first.total===50&&first.passed===49&&failed.length===1&&failed[0].name==='truncated-class','Only known assertion defect may be corrected');
 assert(failed[0].rejection==='java.lang.IllegalArgumentException: attribute length'&&failed[0].detail.includes('expected truncated class'),'Exact retained correct rejection');
 assert(!fs.existsSync(abs(own+'/fixtures/truncated-class/output'))&&!fs.existsSync(abs(own+'/fixtures/truncated-class/audit.json')),'Rejected truncation left no transformed output/audit');
 for(const [owner,digest]of Object.entries(failed[0].inputSha256))assert(hash(own+'/fixtures/truncated-class/input/'+owner+'.class')===digest,'Truncated fixture input unchanged');
 assert(second.status==='PASS'&&second.failed===0&&second.total===3,'Targeted corrections must pass');
 assert(first.toolSourceSha256===hash(toolSource)&&second.toolSourceSha256===hash(toolSource),'All fixtures exercise unchanged new tool');
 json(own+'/evidence/fixture-gate.json',{schema:'hud-switch-field-v5-fixture-gate-v1',status:'PASS',failed:0,toolSourceSha256:hash(toolSource),initialSuite:{report:record(own+'/evidence/new-fixtures.json'),total:50,passedAssertions:49,failedAssertions:1,toolRejectionsIncorrect:0},targetedFollowup:{report:record(own+'/evidence/targeted-regression.json'),total:3,passedAssertions:3,failedAssertions:0},retainedAssertionDefect:{case:'truncated-class',actualCorrectRejection:failed[0].rejection,overSpecificExpectedMessage:'truncated class',noOutputOrAudit:true,inputBytesUnchanged:true,targetedFreshVariant:'truncated-two-bytes-correct-length-guard'},historicalFixturesReplayed:false,originalNewSuiteReplayed:false,toolSourceChanged:false,newSyntheticCases:53});
}
function real(){
 const fixtures=load(own+'/evidence/fixture-gate.json');assert(fixtures.status==='PASS'&&fixtures.failed===0,'New fixture gate');
 assert(fixtures.toolSourceSha256===hash(toolSource),'Fixture/tool source pin');
 const input=own+'/work/input',out=own+'/work/restored',audit=own+'/evidence/real-transform-audit.json';
 assert(!fs.existsSync(abs(out))&&!fs.existsSync(abs(audit))&&!fs.existsSync(abs(own+'/evidence/real-transform-attempt.json')),'Real stage already attempted; no replay');
 json(own+'/evidence/real-transform-attempt.json',{attempt:1,maximum:1,tool:record(toolSource),fixtures:record(own+'/evidence/fixture-gate.json'),mapping:record(own+'/mapping.tsv'),input:files(input).map(record),originalJarPassedToTransformation:false});
 run('real-static-field-transform',java,['-Xmx512m','-cp',toolcp,tool,abs(input),abs(own+'/mapping.tsv'),abs(out),abs(audit)],[toolSource,own+'/mapping.tsv',...files(input),own+'/dependencies/asm-9.8.jar',...files(own+'/work/tools')]);
 const a=load(audit);assert(a.selected===5&&a.allIdentityGatesPassed===true,'Entire transform stage must succeed');
 json(own+'/evidence/real-strict-attempt.json',{attempt:1,maximum:1,completeEmittedScope:files(out).map(record),transformAudit:record(audit),oracle:record('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')});
 run('real-complete-closure-strict',java,['-Xmx768m','-cp',abs(own+'/work/tools'),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',abs(out),'--output',abs(own+'/evidence/real-complete-closure.strict.json')],['lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',...files(out),...files(own+'/work/tools')],[0,1]);
 const j=load(own+'/evidence/real-complete-closure.strict.json'),expected=files(out).map(p=>p.slice(out.length+1)).sort();assert(JSON.stringify(expected)===JSON.stringify(j.results.map(r=>r.entry).sort()),'Every emitted class strictly checked');
 console.log(JSON.stringify({selected:j.selected,matched:j.matched,mismatched:j.mismatched,unresolved:j.unresolved,original_missing:j.original_missing}));
}
module.exports={fs,path,crypto,zlib,root,own,old,abs,rel,read,sha,hash,record,load,write,json,files,assert,java,javac,tool,test,toolSource,testSource,toolcp,run,zipMembers,archive,setup,compile,fixtures,regression,real};
if(require.main===module){const action=process.argv[2];assert(['setup','compile','fixtures','regression','real'].includes(action),'Unknown stage');({setup,compile,fixtures,regression,real})[action]();}
