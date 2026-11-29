const w=require('./workflow.cjs');
const {fs,path,zlib,own,build,abs,rel,read,sha,hash,record,write,json,load,files,run,owners,C,zipEntries}=w;
const jar='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/jar.exe';
if(fs.existsSync(abs(own+'/evidence/summary.json')))throw Error('Evidence already preserved; no replay');
const archives=[];
for(const [name,input]of [
 ['trial-01-raw',build+'/trial-01/raw-classes'],['trial-01-restored',build+'/trial-01/restored/classes'],
 ['trial-02-raw',build+'/trial-02/raw-classes'],['trial-02-restored',build+'/trial-02/restored/classes'],
 ['trial-02-pruned',build+'/trial-02-pruned/classes'],['trial-03-padding-contract',build+'/trial-03-padding-contract/classes'],['offline-tools',build+'/tools']]){
 const output=own+'/evidence/class-archives/'+name+'.zip';fs.mkdirSync(abs(path.dirname(output)),{recursive:true});
 const inventory=files(input).map(p=>({entry:p.substring(input.length+1),sha256:hash(p),bytes:read(p).length}));
 run(name+'-archive',jar,['--create','--file',abs(output),'--no-manifest','-C',abs(input),'.'],files(input));
 // jar listing is not a target load. Retain exact archive bytes and member hashes.
 const result={name,inputDirectory:input,archive:record(output),entries:inventory};archives.push(result);
}
json(own+'/evidence/class-archives.json',{schema:'all-emitted-class-archives-v1',includesFailures:true,archiveFormat:'ZIP/JAR without manifest; never placed on a runtime classpath',archives});
const copies=[
 [build+'/namespace-view/summary.json','namespace-view-summary.json'],[build+'/namespace-view/artifacts.json','namespace-view-artifacts.json'],
 [build+'/trial-01/restored/summary.json','trial-01-namespace-restore.json'],[build+'/trial-01/restored/artifacts.json','trial-01-namespace-restore-artifacts.json'],
 [build+'/trial-01/restored/audit.jsonl','trial-01-namespace-restore-audit.jsonl'],
 [build+'/trial-02/restored/summary.json','trial-02-namespace-restore.json'],[build+'/trial-02/restored/artifacts.json','trial-02-namespace-restore-artifacts.json'],
 [build+'/trial-02/restored/audit.jsonl','trial-02-namespace-restore-audit.jsonl'],
 [build+'/trial-02-pruned/input.tsv','frame-input.tsv'],[build+'/trial-02-pruned/pruning.json','frame-pruning.json']];
for(const [a,b]of copies)write(own+'/evidence/'+b,read(a));
const audit=build+'/namespace-view/audit.jsonl';const auditDest=own+'/evidence/namespace-view-audit.jsonl.gz';write(auditDest,zlib.gzipSync(read(audit),{level:9}));
json(own+'/evidence/namespace-view-audit-receipt.json',{source:audit,uncompressedSha256:hash(audit),archive:record(auditDest),roundtripHash:sha(zlib.gunzipSync(read(auditDest))),dependencyArtifactNotRecoveredSource:{path:build+'/namespace-view/view.jar',sha256:hash(build+'/namespace-view/view.jar'),notDurablyPreserved:true,reconstructFromPinnedOriginalAndConfig:true}});
// Every original comparison is retained byte-for-byte compressed. The selected
// report only omits original-only identities outside that measurement's scope.
const reports=['trial-01','trial-02','trial-02-pruned','trial-03-padding-contract','trial-02-pruning-preservation'];
const reportRecords=[],reportData={};
for(const name of reports){
 const p=own+'/evidence/'+name+'.strict.json', bytes=read(p),j=load(p);reportData[name]=j;
 const gz=p+'.gz';write(gz,zlib.gzipSync(bytes,{level:9}));if(!bytes.equals(zlib.gunzipSync(read(gz))))throw Error('Report archive identity failed');
 const {original_only,...selected}=j;
 const selectedPath=own+'/evidence/'+name+'.selected.json';json(selectedPath,{...selected,fullReport:{uncompressedSha256:sha(bytes),compressedPath:gz,compressedSha256:hash(gz)},originalOnlyIdentitiesOmittedFromThisView:true});
 reportRecords.push({name,originalPath:p,uncompressedSha256:sha(bytes),archive:record(gz),selectedReport:record(selectedPath),selected:j.selected,matched:j.matched,mismatched:j.mismatched,unresolved:j.unresolved,original_missing:j.original_missing,selected_scope_matches:j.selected_scope_matches});
}
json(own+'/evidence/strict-report-preservation.json',reportRecords);
const before=load(own+'/evidence/protected-before.json');
const padding=load(own+'/evidence/padding-contract-input.json');
const inputRecords=[...before,{...padding.source},{path:jar,sha256:hash(jar),bytes:read(jar).length}];
const provenance=[];const entries=zipEntries();
for(const owner of [...owners,padding.owner]){
 const raw='decompiled/render-complete/raw/'+owner+'.java',readable='decompiled/render-complete/readable/'+owner+'.java';
 provenance.push({owner,raw:fs.existsSync(abs(raw))?record(raw):null,readable:fs.existsSync(abs(readable))?record(readable):null,selectedSnapshot:record(owner===padding.owner?own+'/ordinary-sources/'+owner+'.java':own+'/source-inputs/'+owner+'.java'),finalCandidate:record(owner===padding.owner?own+'/ordinary-sources/'+owner+'.java':own+'/sources/'+owner+'.java'),originalClassSha256:sha(entries.get(owner+'.class')())});
 for(const f of [raw,readable])if(fs.existsSync(abs(f)))inputRecords.push(record(f));
}
json(own+'/evidence/source-provenance.json',provenance);
json(own+'/evidence/protected-additional-inputs.json',inputRecords.slice(before.length));
for(let i=0;i<owners.length;i++){
 const owner=owners[i],a=read(own+'/source-inputs/'+owner+'.java').toString(),b=read(own+'/sources/'+owner+'.java').toString();
 const linesA=a.replaceAll('\r\n','\n').trimEnd().split('\n'),linesB=b.replaceAll('\r\n','\n').trimEnd().split('\n');
 write(own+'/evidence/source-patches/'+path.basename(owner)+'.patch','--- source-inputs/'+owner+'.java\n+++ sources/'+owner+'.java\n@@ -1,'+linesA.length+' +1,'+linesB.length+' @@\n'+linesA.map(l=>'-'+l).join('\n')+'\n'+linesB.map(l=>'+'+l).join('\n')+'\n');
}
const latest=[];
for(const r of reportData['trial-01'].results.filter(r=>[owners[1]+'.class',owners[2]+'.class'].includes(r.entry)))latest.push({...r,pipeline:'adapted',measurement:'trial-01',archive:'trial-01-restored',sourceUnit:r.entry.slice(0,-6)});
for(const r of reportData['trial-02-pruned'].results)latest.push({...r,pipeline:'adapted',measurement:'trial-02-pruned',archive:'trial-02-pruned',sourceUnit:owners[0]});
for(const r of reportData['trial-03-padding-contract'].results)latest.push({...r,pipeline:'ordinary',measurement:'trial-03-padding-contract',archive:'trial-03-padding-contract',sourceUnit:padding.owner});
latest.sort((a,b)=>a.entry.localeCompare(b.entry));if(new Set(latest.map(r=>r.entry)).size!==8)throw Error('Final union not disjoint');
const ordinary=load('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/cumulative-ledger.json').structurally_matched_entries_any_batch;
const adapted=load('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json').classes.map(c=>c.entry);
if(ordinary.length!==155||adapted.length!==23)throw Error('Baseline count drift');
const overlap=latest.filter(r=>ordinary.includes(r.entry)||adapted.includes(r.entry));if(overlap.length)throw Error('Accepted baseline overlap');
for(const r of latest){const archive=archives.find(a=>a.name===r.archive),saved=archive.entries.find(e=>e.entry===r.entry);if(!saved||saved.sha256!==r.recompiled_sha256)throw Error('Strict output/archive pin mismatch');if(sha(entries.get(r.entry)())!==r.original_sha256)throw Error('Original entry/report pin mismatch');}
const summary={schema:'hud-editor-v5-result-v1',date:'2026-11-29',policy:'resolved-class-structure-v1',originalJarSha256:hash('lunar-original.jar'),oracleSha256:hash('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),counts:{sourceUnits:4,candidateCompilerExperiments:3,compiledClassObservations:13,uniqueSelectedClasses:8,newOrdinaryMatches:1,newAdaptedMatches:5,finalMatches:6,finalMismatches:2,finalUnresolved:0,finalOriginalMissing:0,baselineOrdinary:155,baselineAdapted:23,baselineOverlap:0},finalScope:{aggregation:'Disjoint union of authentic selected measurements; not another combined oracle invocation.',allSelectedMatch:false,results:latest},measurements:reportRecords,acceptedOrdinary:latest.filter(r=>r.status==='MATCH'&&r.pipeline==='ordinary'),acceptedAdapted:latest.filter(r=>r.status==='MATCH'&&r.pipeline==='adapted'),selectedFailures:latest.filter(r=>r.status!=='MATCH'),limits:['The layout source unit remains 3 MATCH / 2 MISMATCH; its passing nested classes do not establish a recovered complete layout.','Remaining mismatch is one static synthetic switch-field identity, its declaration, initialization references and two layout references. No applicable existing safe static-field transformer was found or invented.','Frame pruning fixes all nine layout StackMapTable differing facts, changes 32 explicit frames and prunes 67 dead local slots; root remains rejected for its two field references.','Frame audit exits 2: 32 expanded-equal methods, 33 equal frame pairs, zero differing locals/stacks/missing positions; three instruction-unaligned methods caused by the retained field identity difference.','Visibility and standalone zero-size component are reused from their new trial-01 proof, not recompiled for evidence in trial-02.','Accepted historical v2/v3/v4 classes, Coordinates, context annotation-only candidate, original JAR and shared tools are not recompiled or modified.','No target loading/execution, network/download, Git, nested agent, instruction/frame graft, arbitrary metadata stripping, oracle weakening, runtime or whole-client parity claim.'],incident:{frameAuditExit:2,reason:'Diagnostic reports INSTRUCTION_STREAM_DIFFERENT for three methods; wrapper only permitted zero and raised after the complete retained audit. No measurement or transform was retried.'}};
json(own+'/evidence/summary.json',summary);
json(own+'/hud-editor-v5.json',{schema:'hud-editor-v5-measured-scope-v1',notAnOriginalRoundtripRunnerManifest:true,sources:provenance,namespaceConfig:record(own+'/namespace.json'),sourceRepairJustification:record(own+'/evidence/repair-02-justification.json'),summary:record(own+'/evidence/summary.json'),reports:reportRecords,finalScope:latest.map(({entry,status,pipeline,measurement,archive,sourceUnit,original_sha256,recompiled_sha256})=>({entry,status,pipeline,measurement,archive,sourceUnit,original_sha256,recompiled_sha256})),ordinarySourceCompileClasspath:'Empty; JDK java.base only',adaptedPipeline:['Pinned original namespace lookup view','Candidate source typed-reference aliases only, plus bytecode-backed layout source repairs','javac17 --release 17 -proc:none -implicit:none -g:none','Candidate-only inverse type restoration','Trial-02 only: unchanged uniform-compact-v1 dead-frame-local pruning','Unchanged strict oracle over every emitted class'],counts:summary.counts});
write(own+'/evidence/frame-proof-wrapper-executed.cjs',read(own+'/tools/frame-proof.cjs'));
// Keep the full reports at their exact emitted paths as well as compressed copies
// until terminal sealing; seal.cjs verifies then removes only these owned copies.
json(own+'/evidence/preservation-complete.json',{archives:archives.length,selectedReports:reportRecords.length,summary:record(own+'/evidence/summary.json'),manifest:record(own+'/hud-editor-v5.json'),jarTool:record(jar)});
console.log(JSON.stringify(summary.counts));
