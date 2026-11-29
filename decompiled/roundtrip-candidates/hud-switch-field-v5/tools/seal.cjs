// Last-write sealing only: no Java process, transformation, fixture or oracle.
const w=require('./workflow.cjs');
const {fs,own,old,abs,read,sha,hash,record,load,json,files,assert,zipMembers}=w;
const inventory=own+'/inventory.json',doc='fabric-mod/docs/deobfuscation/roundtrip/hud-switch-field-v5.md';
assert(!fs.existsSync(abs(inventory)),'Terminal inventory exists; no reseal');
function pinned(r){assert(hash(r.path)===r.sha256,'Pinned file drift: '+r.path);if(r.bytes!==undefined)assert(read(r.path).length===r.bytes,'Pinned file length: '+r.path);}
const before=load(own+'/evidence/protected-before.json');
const protectedChecks=before.map(r=>({path:r.path,beforeSha256:r.sha256,afterSha256:hash(r.path),beforeBytes:r.bytes,afterBytes:read(r.path).length}));
const changed=protectedChecks.filter(r=>r.beforeSha256!==r.afterSha256||r.beforeBytes!==r.afterBytes);assert(changed.length===0,'Protected input drift');
assert(hash(old+'/inventory.json')==='48bf4efb43f8c1d81f378ff3f99731fc1e1c4379b40d8182aa60ddd791434b72','Original sealed inventory changed');
for(const r of load(old+'/inventory.json').artifacts)pinned(r);
const s=load(own+'/evidence/summary.json'),manifest=load(own+'/hud-switch-field-v5.json'),projection=load(own+'/evidence/real-complete-closure.selected.json');
const audit=load(own+'/evidence/real-transform-audit.json'),gate=load(own+'/evidence/fixture-gate.json');
assert(s.counts.matched===5&&s.counts.newAdaptedIdentities===2&&s.counts.duplicatePriorIndividualMatches===3&&s.counts.newlyCompleteSourceUnits===1,'Final accounting');
assert(audit.allIdentityGatesPassed&&gate.status==='PASS'&&gate.failed===0,'All safety gates');
assert(hash(s.tool.path)===gate.toolSourceSha256&&hash(s.tool.path)===s.tool.sha256,'Tool/source/fixture identity');
assert(hash('lunar-original.jar')===s.originalJarSha256&&hash('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')===s.oracleSha256,'Original/oracle identity');
assert(hash(own+'/evidence/upstream-tool-sources/RecoveredClassVerifier.java')===s.oracleSha256,'Compiled oracle source unchanged');
assert(manifest.allFiveStrictMatch&&manifest.sourceUnitPromotionRequiresAllFive&&s.completeSourceUnit.fullEmittedClosurePassed,'Complete source-unit gate');
pinned(s.completeSourceUnit.source);
const receipts=load(own+'/evidence/experiment-ledger.json');
assert(receipts.chronology.length===6,'Exactly six native command receipts');
for(const c of receipts.chronology){
 for(const r of [c.command,c.result,c.stdout,c.stderr])pinned(r);
 const command=load(c.command.path),result=load(c.result.path);pinned(command.executable);
 assert(result.exitCode===c.exitCode&&result.stdoutSha256===hash(c.stdout.path)&&result.stderrSha256===hash(c.stderr.path),'Command output/exit receipts');
 for(const r of command.inputs)pinned(r);
}
const commandNames=receipts.chronology.map(c=>c.name);
assert(commandNames.filter(n=>n==='real-static-field-transform').length===1&&commandNames.filter(n=>n==='real-complete-closure-strict').length===1,'One real transform and strict comparison');
const archives=load(own+'/evidence/archives.json'),relocated=new Map();let archivedMemberCount=0;
for(const a of archives.archives){
 pinned(a.archive);const bytes=zipMembers(a.archive.path);assert(bytes.size===a.entries.length,'Archive complete scope');
 for(const e of a.entries){const data=bytes.get(e.entry);assert(data&&sha(data)===e.sha256&&data.length===e.bytes,'Archive member hash/size');const original=a.directory+'/'+e.entry;pinned({path:original,...e});relocated.set(original,{archive:a.archive.path,entry:e.entry,sha256:e.sha256,bytes:e.bytes});archivedMemberCount++;}
}
const saved=load(own+'/evidence/extraction-no-replay.json');pinned(saved.preservedArchive);pinned(saved.savedReport);pinned(saved.source);pinned(saved.compilerSourceSnapshot);pinned(saved.savedFullReport);
const inputMembers=zipMembers(saved.preservedArchive.path),inputRoot=own+'/work/input';
assert(inputMembers.size===5&&saved.savedCompleteScope.length===5,'Saved complete closure');
for(const r of saved.savedCompleteScope){const bytes=inputMembers.get(r.entry);assert(bytes&&sha(bytes)===r.recompiled_sha256,'Saved extraction/report pin');const original=inputRoot+'/'+r.entry;assert(hash(original)===r.recompiled_sha256,'Extracted saved input unchanged');relocated.set(original,{archive:saved.preservedArchive.path,entry:r.entry,sha256:r.recompiled_sha256,bytes:bytes.length});}
const outputArchive=archives.archives.find(a=>a.directory===own+'/work/restored');
assert(outputArchive.entries.length===5&&projection.selected===5&&projection.matched===5&&projection.mismatched===0&&projection.unresolved===0&&projection.original_missing===0,'Final full strict scope');
assert(JSON.stringify(outputArchive.entries.map(e=>e.entry).sort())===JSON.stringify(projection.results.map(r=>r.entry).sort()),'No output omitted from strict report');
for(const r of projection.results){
 const e=outputArchive.entries.find(e=>e.entry===r.entry),a=audit.classes.find(a=>a.owner+'.class'===r.entry),original=saved.savedCompleteScope.find(p=>p.entry===r.entry);
 assert(r.status==='MATCH'&&r.recompiled_sha256===e.sha256&&a.outputSha256===e.sha256&&a.inputSha256===original.recompiled_sha256&&r.original_sha256===original.original_sha256,'Five-class archive/input/transform/strict identity chain');
 const f=a.protectedStructuralFacts;assert(f.protectedBodyBeforeSha256===f.protectedBodyAfterSha256&&f.protectedExistingPoolBeforeSha256===f.protectedExistingPoolAfterSha256,'Protected raw facts');
 assert(a.normalizedForwardIdentity&&a.normalizedInverseIdentity&&a.rawInverseNormalizedIdentity&&a.inverseForwardNormalizedIdentity,'Four identity gates');
}
const codeFacts=audit.classes.flatMap(c=>c.protectedStructuralFacts.codePayloads);assert(codeFacts.length===35&&codeFacts.every(c=>c.byteIdentical&&c.beforeSha256===c.afterSha256),'All Code payloads unchanged');
const report=load(own+'/evidence/strict-report-preservation.json');pinned(report.archive);pinned(report.projection);
const raw=w.zlib.gunzipSync(read(report.archive.path));assert(sha(raw)===report.uncompressedSha256,'Full strict report lossless hash');
const full=JSON.parse(raw),{original_only,...selected}=full,{fullReport,originalOnlyIdentityListOmittedFromThisProjection,...projected}=projection;
assert(JSON.stringify(selected)===JSON.stringify(projected),'Exact selected strict projection');assert(read(report.uncompressedPath).equals(raw),'Raw full report duplicate');
const mapping=read(own+'/mapping.tsv').toString(),pins=mapping.split('\n').filter(l=>l.startsWith('class\t'));
assert(pins.length===5&&mapping.split('\n').filter(l=>l.startsWith('field\t')).length===1,'Exact reviewed mapping inventory');
assert(hash(own+'/mapping.tsv')===audit.mappingSha256&&hash(own+'/mapping.tsv')===s.mapping.sha256,'Reviewed mapping executed');
for(const line of pins){const [,owner,digest]=line.split('\t');assert(saved.savedCompleteScope.some(r=>r.entry===owner+'.class'&&r.recompiled_sha256===digest),'Every mapping class pin is saved authentic class');}
const generation=load(own+'/evidence/report-generation.json');for(const r of [generation.summary,generation.manifest,generation.result,generation.roundtripDocument,generation.authoritativeStrictReport])pinned(r);
// Every generated loose class must be hash-verified in a durable archive first.
const loose=files(own).filter(p=>p.endsWith('.class'));for(const p of loose)assert(relocated.has(p)&&hash(p)===relocated.get(p).sha256,'Unarchived loose class: '+p);
json(own+'/protected-hashes.json',{schema:'hud-switch-field-v5-protected-hashes-v1',count:protectedChecks.length,allUnchanged:true,changed:[],checks:protectedChecks,sealedHudTreeAndDocUnchanged:true,sealedInventorySha256:hash(old+'/inventory.json'),coverage:'All old sealed inventory members + its inventory, main JAR, shared capture-name tool and oracle, Java/Javac and Node executables.'});
json(own+'/evidence/relocated-generated-bytes.json',{schema:'hud-switch-field-v5-preserved-payload-locations-v1',classFilesRemovedAfterArchiveVerification:loose.map(p=>({originalPath:p,...relocated.get(p)})),fullStrictReportRemovedAfterLosslessVerification:{originalPath:report.uncompressedPath,archive:report.archive,uncompressedSha256:report.uncompressedSha256},noUnarchivedPayloadRemoved:true});
for(const p of loose){assert(p.startsWith(own+'/'),'Removal outside new scope');fs.unlinkSync(abs(p));}
fs.unlinkSync(abs(report.uncompressedPath));
assert(!files(own).some(p=>p.endsWith('.class')),'Loose generated classes remain');
json(own+'/evidence/final-check.json',{schema:'hud-switch-field-v5-terminal-check-v1',status:'PASS',counts:s.counts,protected:record(own+'/protected-hashes.json'),sealedHudInventory:record(old+'/inventory.json'),protectedInputsUnchanged:protectedChecks.length,archiveCount:archives.archives.length,savedCompleteInputArchiveVerified:true,archivedMembersVerified:archivedMemberCount,commandReceiptsAndInputHashesVerified:6,allFiveOutputAndSourcePinsVerified:true,all35CodePayloadsByteIdentical:true,allFourIdentityGatesPerClass:true,fixtureGate:record(own+'/evidence/fixture-gate.json'),oneRealTransformAndOneStrictOnly:true,sourceRecompiled:false,strictReport:record(own+'/evidence/real-complete-closure.selected.json'),result:record(own+'/RESULT.md'),doc:record(doc),manifest:record(own+'/hud-switch-field-v5.json'),summary:record(own+'/evidence/summary.json'),nodeExecutable:record(process.execPath),nodeVersion:process.version,noLooseGeneratedClasses:true,terminalInventoryIsLastWrite:true});
const durable=[...files(own),doc].filter(p=>p!==inventory).sort();
json(inventory,{schema:'hud-switch-field-v5-terminal-inventory-v1',pathBasis:'repository-relative',excludes:[inventory],count:durable.length,artifacts:durable.map(record),allDurableNewOwnedArtifacts:true,sealedOldTreeNotOwned:true});
// No writes below this line. Re-read and verify the entire terminal inventory.
const terminal=load(inventory);for(const r of terminal.artifacts)pinned(r);
assert(JSON.stringify(terminal.artifacts.map(r=>r.path).sort())===JSON.stringify([...files(own),doc].filter(p=>p!==inventory).sort()),'Terminal inventory exact coverage');
console.log(JSON.stringify({status:'PASS',counts:s.counts,protectedInputsUnchanged:protectedChecks.length,sealedHudTreeAndDocUnchanged:true,durableArtifacts:terminal.count,inventory:record(inventory),result:record(own+'/RESULT.md'),doc:record(doc),manifest:record(own+'/hud-switch-field-v5.json'),summary:record(own+'/evidence/summary.json'),protectedHashes:record(own+'/protected-hashes.json'),tool:record(s.tool.path),outputArchive:outputArchive.archive},null,2));
