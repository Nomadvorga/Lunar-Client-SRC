'use strict';
const assert=require('assert');
const a=require('./audit.cjs'),{fs,path,ROOT,OWN,rel,sha,hash,walk,write,json,resolve}=a;
const h=require('../apollo-contracts-v6/proof.cjs');
const invPath=path.join(OWN,'inventory.json');
if(fs.existsSync(invPath)||fs.existsSync(path.join(OWN,'protected-hashes.json')))throw Error('Seal already exists; no further writes permitted.');
const started=new Date().toISOString();
const beforeFiles=['protected-before.json','evidence/supplemental-protected-before.json'];
const inputs=new Map();
for(const name of beforeFiles){const record=json(path.join(OWN,name));for(const p of record.inputs){const old=inputs.get(p.path);if(old){assert.strictEqual(old.beforeSha256,p.sha256);old.captures.push({receipt:rel(path.join(OWN,name)),capturedAt:record.capturedAt});}else inputs.set(p.path,{path:p.path,beforeSha256:p.sha256,beforeBytes:p.bytes,captures:[{receipt:rel(path.join(OWN,name)),capturedAt:record.capturedAt}]});}}
for(const p of inputs.values()){const f=resolve(p.path);p.afterSha256=hash(f);p.afterBytes=fs.statSync(f).size;p.afterCapturedAt=new Date().toISOString();p.unchanged=p.beforeSha256===p.afterSha256&&p.beforeBytes===p.afterBytes;}
const unchanged=[...inputs.values()].every(x=>x.unchanged);
write(path.join(OWN,'protected-hashes.json'),{schema:'apollo-api-v7-protected-before-after',started,completedAt:new Date().toISOString(),allUnchanged:unchanged,inputCount:inputs.size,timing:'Current-run initial and supplemental capture times are exact. Historical source/compiler/report hashes are checked separately. These current before/after checks do not invent historical pre-run JDK-library capture. Early read-only previews and after-only/transcript-derived helper snapshots are explicitly qualified in RESULT.md and helper-source-history.json.',inputs:[...inputs.values()].sort((a,b)=>a.path.localeCompare(b.path))});
if(!unchanged)throw Error('Protected input changed; hash pairs retained, no terminal seal issued.');
const doc=resolve('fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v7.md');
assert(fs.readFileSync(doc).equals(fs.readFileSync(path.join(OWN,'RESULT.md'))));
const expectedSource='com/lunarclient/apollo/roundtrip/pagination/ApolloPaginatedResponse.java';
const sourcePaths=walk(path.join(OWN,'sources')).map(p=>path.relative(path.join(OWN,'sources'),p).replaceAll('\\','/'));
assert.deepStrictEqual(sourcePaths,[expectedSource]);
const readback=json(path.join(OWN,'evidence/preservation-readback.json'));
assert(readback.allPassed);assert.strictEqual(readback.controls.length,5);
const entries=json(path.join(OWN,'accepted-entries.json'));
assert.strictEqual(entries.ordinary.length,1);assert.strictEqual(entries.adapted.length,1);assert.strictEqual(entries.completeSourceUnits,1);assert.strictEqual(entries.whollyOrdinarySourceUnits,0);
const archiveReadback=[];
for(const f of walk(OWN).filter(p=>p.endsWith('.zip'))){const files=h.zipRead(f);for(const n of files.keys()){assert(n&&!n.startsWith('/')&&!n.includes('\\')&&!n.split('/').includes('..')&&!/^[A-Za-z]:/.test(n));}archiveReadback.push({path:rel(f),sha256:hash(f),entries:files.size,allSafe:true});}
assert.strictEqual(archiveReadback.length,4);
assert(!walk(OWN).some(p=>p.endsWith('.class')));
const jvm=walk(path.join(OWN,'evidence/adapted')).filter(p=>p.endsWith('.command.json')).map(p=>({path:rel(p),sha256:hash(p),exit:json(p).exit,start:json(p).start,end:json(p).end}));
assert.strictEqual(jvm.length,6);assert(jvm.every(p=>p.exit===0));
write(path.join(OWN,'evidence/terminal-invocations.json'),{capturedAt:new Date().toISOString(),note:'Only file/evidence checks here; no target compiler, client, oracle, pruner or old fixture runs.',finalize:{command:'node decompiled/roundtrip-candidates/apollo-api-v7/finalize.cjs > decompiled/roundtrip-candidates/apollo-api-v7/evidence/finalize-wrapper.stdout.log 2> decompiled/roundtrip-candidates/apollo-api-v7/evidence/finalize-wrapper.stderr.log',exit:0,sourceSha256:hash(path.join(OWN,'finalize.cjs'))},seal:{command:'node decompiled/roundtrip-candidates/apollo-api-v7/seal.cjs',sourceSha256:hash(__filename),cwd:ROOT,note:'Final process exit and terminal SHA are returned to the external client after inventory readback. No output redirection touches inventoried artifacts.'},readOnlySetupCommand:'node -e \'const fs=require("fs");const b=JSON.parse(fs.readFileSync("decompiled/roundtrip-candidates/cycle-index-v6/class-index.json")); console.log(b.classes.filter(x=>x.entry.startsWith("com/lunarclient/apollo/")).map(x=>x.pipeline+" "+x.entry).join("\\n"));\'',failureSourceCopyCommands:[{command:'node -e \'const fs=require("fs");const p="decompiled/roundtrip-candidates/apollo-api-v7/";fs.mkdirSync(p+"evidence/helpers",{recursive:true});fs.copyFileSync(p+"verify.cjs",p+"evidence/helpers/verify-first-failed.cjs");\'',exit:0},{command:'node -e \'const fs=require("fs");const p="decompiled/roundtrip-candidates/apollo-api-v7/";fs.copyFileSync(p+"verify.cjs",p+"evidence/helpers/verify-second-failed.cjs");\'',exit:0}],jvm,backgroundCommands:0});
write(path.join(OWN,'evidence/sealing-readback.json'),{schema:'apollo-api-v7-terminal-preinventory-readback',capturedAt:new Date().toISOString(),allChecksPassed:true,protectedInputCount:inputs.size,protectedAllUnchanged:true,matchingDocIdentical:true,completeSourceCount:1,ordinaryEntries:entries.ordinary.map(c=>c.entry),adaptedEntries:entries.adapted.map(c=>c.entry),mixedSourceUnits:1,whollyOrdinarySourceUnits:0,incompleteUnits:0,safeArchives:archiveReadback,newTargetCompilerInvocations:0,newHelperCompiles:0,newPrunerStages:1,newStrictComparisons:1,newHelperReadbackFailures:2,backgroundMutations:false,disposableBuildRoot:'fabric-mod/build/apollo-api-v7-proof',durableScope:'Every file under the owned candidate subtree plus the matching Fabric doc; inventory.json alone excluded. No manifest exists. All unique build stages and reports are preserved durably in the listed ZIP/GZIP archives; build is not a second durable set.'});
const files=[...walk(OWN),doc].filter(p=>p!==invPath).sort((a,b)=>rel(a).localeCompare(rel(b)));
const inventory={schema:'apollo-api-v7-terminal-inventory',capturedAt:new Date().toISOString(),root:'D:/projects/Lunar-client-crack',excludedOnly:'decompiled/roundtrip-candidates/apollo-api-v7/inventory.json',artifactCount:files.length,artifacts:files.map(p=>({path:rel(p),bytes:fs.statSync(p).size,sha256:hash(p)}))};
write(invPath,inventory);
// No writes after inventory creation: re-read the complete terminal scope and SHA.
const reread=json(invPath);
assert.strictEqual(reread.artifacts.length,files.length);
const actual=[...walk(OWN),doc].filter(p=>p!==invPath).map(rel).sort();
assert.deepStrictEqual(actual,reread.artifacts.map(p=>p.path).sort());
for(const p of reread.artifacts){assert.strictEqual(hash(resolve(p.path)),p.sha256);assert.strictEqual(fs.statSync(resolve(p.path)).size,p.bytes);}
console.log(JSON.stringify({terminalInventory:rel(invPath),terminalInventorySha256:hash(invPath),durableArtifacts:reread.artifactCount,protectedInputs:inputs.size,protectedAllUnchanged:true,newOrdinary:entries.ordinary.map(c=>c.entry),newAdapted:entries.adapted.map(c=>c.entry),completeMixedUnits:1,whollyOrdinaryUnits:0,incompleteUnits:0,newTargetCompilerInvocations:0,newPrunerInvocations:1,newStrictInvocations:1,newTargetFailedScopes:0,historicalFailedScope:'typed-helpers 50 selected /39 MATCH /7 MISMATCH /4 UNRESOLVED retained',evidenceHelperFailures:2,backgroundMutations:false},null,2));
