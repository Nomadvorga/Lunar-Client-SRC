// Terminal read-only evidence checks, followed by protection map and inventory.
// No compiler, transformer, target loader, audit or strict oracle is invoked.
const w=require('./workflow.cjs');
const {fs,path,zlib,own,abs,rel,read,hash,sha,record,load,json,files}=w;
const inventory=own+'/inventory.json';
if(fs.existsSync(abs(inventory)))throw Error('Terminal inventory exists; do not reseal');
function check(ok,message){if(!ok)throw Error(message);}
function sameRecord(r){check(hash(r.path)===r.sha256,'Drift: '+r.path);if(r.bytes!==undefined)check(read(r.path).length===r.bytes,'Length drift: '+r.path);}
function zipMembers(p){
 const b=read(p);let end=b.length-22;
 while(end>=Math.max(0,b.length-65558)&&b.readUInt32LE(end)!==0x06054b50)end--;
 check(end>=0,'Archive EOCD: '+p);
 const count=b.readUInt16LE(end+10);let at=b.readUInt32LE(end+16);const entries=new Map();
 for(let i=0;i<count;i++){
  check(b.readUInt32LE(at)===0x02014b50,'ZIP central signature');
  const method=b.readUInt16LE(at+10),size=b.readUInt32LE(at+20),plainSize=b.readUInt32LE(at+24),nl=b.readUInt16LE(at+28),xl=b.readUInt16LE(at+30),cl=b.readUInt16LE(at+32),offset=b.readUInt32LE(at+42);
  const name=b.toString('utf8',at+46,at+46+nl);check(!entries.has(name),'Duplicate archive member');check(!name.startsWith('/')&&!name.includes('..'),'Unsafe archive member');
  const start=offset+30+b.readUInt16LE(offset+26)+b.readUInt16LE(offset+28),compressed=b.subarray(start,start+size);
  const bytes=method===0?compressed:method===8?zlib.inflateRawSync(compressed):null;
  check(bytes&&bytes.length===plainSize,'ZIP method/size');if(!name.endsWith('/'))entries.set(name,bytes);
  at+=46+nl+xl+cl;
 }
 return entries;
}
const archiveReport=load(own+'/evidence/class-archives.json');
let archiveEntries=0;
for(const a of archiveReport.archives){
 sameRecord(a.archive);const zipped=zipMembers(a.archive.path);
 check(zipped.size===a.entries.length,'Archive scope: '+a.name);
 for(const entry of a.entries){const bytes=zipped.get(entry.entry);check(bytes&&sha(bytes)===entry.sha256&&bytes.length===entry.bytes,'Archive byte identity: '+a.name+'/'+entry.entry);archiveEntries++;}
}
const preserved=load(own+'/evidence/strict-report-preservation.json');
const toRemove=[];
for(const r of preserved){
 sameRecord(r.archive);sameRecord(r.selectedReport);
 const raw=zlib.gunzipSync(read(r.archive.path));check(sha(raw)===r.uncompressedSha256,'Full report hash');
 const full=JSON.parse(raw),projected=load(r.selectedReport.path);const {original_only,...selected}=full;
 const {fullReport,originalOnlyIdentitiesOmittedFromThisView,...actual}=projected;
 check(JSON.stringify(selected)===JSON.stringify(actual),'Selected report projection');
 check(fullReport.uncompressedSha256===sha(raw),'Projection/report pin');
 check(full.selected===full.results.length,'Selected report length');
 if(fs.existsSync(abs(r.originalPath))){check(read(r.originalPath).equals(raw),'Raw/gzip report differs');toRemove.push(r.originalPath);}
}
const audit=load(own+'/evidence/namespace-view-audit-receipt.json');sameRecord(audit.archive);
check(sha(zlib.gunzipSync(read(audit.archive.path)))===audit.uncompressedSha256,'Namespace audit identity');
const ledger=load(own+'/evidence/experiment-ledger.json');
for(const c of ledger.chronology){
 for(const r of [c.command,c.result,c.stdout,c.stderr])sameRecord(r);
 const result=load(c.result.path);check(result.exitCode===c.exitCode,'Command exit mismatch');
 check(result.stdoutSha256===hash(c.stdout.path)&&result.stderrSha256===hash(c.stderr.path),'Command output receipt');
}
const s=load(own+'/evidence/summary.json');
check(s.counts.newOrdinaryMatches===1&&s.counts.newAdaptedMatches===5&&s.counts.finalMismatches===2,'Final counts');
check(new Set(s.finalScope.results.map(r=>r.entry)).size===8,'Final disjoint scope');
for(const r of s.finalScope.results){
 const a=archiveReport.archives.find(a=>a.name===r.archive),member=a.entries.find(e=>e.entry===r.entry);
 check(member.sha256===r.recompiled_sha256,'Final output pin');
 const measured=load(own+'/evidence/'+r.measurement+'.selected.json').results.find(x=>x.entry===r.entry);
 check(measured.status===r.status&&measured.recompiled_sha256===r.recompiled_sha256&&measured.original_sha256===r.original_sha256,'Final authentic measurement');
}
const emitted={ 'trial-01':'trial-01-restored','trial-02':'trial-02-restored','trial-02-pruned':'trial-02-pruned','trial-03-padding-contract':'trial-03-padding-contract','trial-02-pruning-preservation':'trial-02-pruned' };
for(const [measurement,archive]of Object.entries(emitted)){
 const results=load(own+'/evidence/'+measurement+'.selected.json').results;
 const members=archiveReport.archives.find(a=>a.name===archive).entries;
 check(JSON.stringify(results.map(r=>r.entry).sort())===JSON.stringify(members.map(r=>r.entry).sort()),'Complete emitted scope: '+measurement);
 for(const r of results)check(members.find(m=>m.entry===r.entry).sha256===r.recompiled_sha256,'Complete scope hash');
}
const before=load(own+'/evidence/protected-before.json');
const additional=load(own+'/evidence/protected-additional-inputs.json');
const inspected=load(own+'/evidence/switch-field-blocker.json').tool;
function inputPath(p){if(p.startsWith('$LOCAL_GRADLE_CACHE/'))return path.join(process.env.USERPROFILE,'.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar');return p;}
const protectedRecords=[...before.map(r=>({...r,baselineTiming:'measurement-start'})),...additional.map(r=>({...r,baselineTiming:r.path===load(own+'/evidence/padding-contract-input.json').source.path?'padding-source hash also recorded before trial-03; this record copied during preservation':'post-measurement provenance; not a measurement-start assertion'})),{...inspected,baselineTiming:'post-measurement inspection'}];
const checks=protectedRecords.map(r=>{const p=inputPath(r.path),after=hash(p),bytes=read(p).length;return {path:r.path,baselineTiming:r.baselineTiming,beforeSha256:r.sha256,afterSha256:after,beforeBytes:r.bytes,afterBytes:bytes,unchanged:after===r.sha256&&(r.bytes===undefined||bytes===r.bytes)};});
const changed=checks.filter(r=>!r.unchanged);check(changed.length===0,'Protected input changed: '+changed.map(r=>r.path).join(', '));
check(hash('lunar-original.jar')===s.originalJarSha256,'Main original pin');
check(hash('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')===s.oracleSha256,'Oracle pin');
const outputs=files(own);check(!outputs.some(p=>p.endsWith('.class')),'Loose generated classes in durable tree');
const doc='fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v5.md';
const report=load(own+'/evidence/report-generation.json');
for(const r of [report.summary,report.manifest,report.result,report.roundtripDocument,report.acceptedIdentities,report.selectedFailures])sameRecord(r);
const protection={schema:'hud-editor-v5-protected-hashes-v1',measurementStartInputs:before.length,distinctInputs:new Set(checks.map(r=>r.path)).size,allUnchanged:true,changed:[],records:checks,baselineTimingIsExplicit:true,doesNotClaimWholeWorkspaceHashCoverage:true};
json(own+'/protected-hashes.json',protection);
// Only byte-identical owned JSON copies are removed; gzip and selected reports
// retain every byte/result and preserve the full original-only class inventory.
for(const p of toRemove)fs.unlinkSync(abs(p));
json(own+'/evidence/full-report-storage.json',{schema:'hud-editor-v5-lossless-report-storage-v1',removedOnlyVerifiedRawDuplicates:toRemove,uncompressedReportsPreservedAsGzip:true,selectedProjectionsRetained:true,records:preserved});
json(own+'/evidence/final-check.json',{schema:'hud-editor-v5-terminal-check-v1',status:'PASS',counts:s.counts,protected:record(own+'/protected-hashes.json'),archiveCount:archiveReport.archives.length,archiveMemberCount:archiveEntries,allArchivedMemberBytesVerified:true,fullReportsVerified:preserved.length,completeEmittedScopesVerified:Object.keys(emitted),commandReceiptsVerified:ledger.chronology.length,finalMeasurementPinsVerified:8,namespaceAuditIdentityVerified:true,noLooseGeneratedClasses:true,noCompilerOrOracleReplay:true,noTargetClassesLoadedOrExecuted:true,result:record(own+'/RESULT.md'),roundtripDoc:record(doc),manifest:record(own+'/hud-editor-v5.json'),summary:record(own+'/evidence/summary.json'),orchestrationHost:{version:process.version,executable:record(process.execPath)},lastWriteIsInventory:true});
const durable=[...files(own),doc].filter(p=>p!==inventory).sort();
json(inventory,{schema:'hud-editor-v5-terminal-inventory-v1',pathBasis:'repository-relative',excludes:[inventory],allDurableOwnedArtifacts:true,ignoredBuildOutputsNotEnumeratedAsDurable:true,count:durable.length,artifacts:durable.map(record)});
// No writes below this line. Verify every terminal inventory item by reading.
const final=load(inventory);for(const r of final.artifacts)sameRecord(r);
check(final.count===final.artifacts.length,'Terminal count');
check(JSON.stringify([...files(own),doc].filter(p=>p!==inventory).sort())===JSON.stringify(final.artifacts.map(r=>r.path).sort()),'Terminal inventory coverage');
console.log(JSON.stringify({status:'PASS',counts:s.counts,protectedInputsUnchanged:true,measurementStartProtected:before.length,protectedDistinct:protection.distinctInputs,durableArtifactCount:final.count,inventory:record(inventory),result:record(own+'/RESULT.md'),doc:record(doc),manifest:record(own+'/hud-editor-v5.json'),summary:record(own+'/evidence/summary.json'),protectedHashes:record(own+'/protected-hashes.json')},null,2));
