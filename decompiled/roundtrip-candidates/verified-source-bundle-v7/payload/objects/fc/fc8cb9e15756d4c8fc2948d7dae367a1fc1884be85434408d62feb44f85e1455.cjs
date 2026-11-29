'use strict';
const h=require('./proof.cjs'),assert=require('assert');const {fs,path,ROOT,OWN,hash,write,rel,json,walk}=h;
const output=path.join(OWN,'inventory.json');if(fs.existsSync(output))throw Error('Already sealed; no rewrite');
const doc=path.join(ROOT,'fabric-mod/docs/deobfuscation/roundtrip/apollo-contracts-v6.md');
const optionalManifest=path.join(ROOT,'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-contracts-v6.json');
assert(!fs.existsSync(optionalManifest),'No ordinary manifest was authored');
const accepted=json(path.join(OWN,'accepted-adapted-entries.json')),summary=json(path.join(OWN,'evidence/summary.json')),protectedInputs=json(path.join(OWN,'protected-hashes.json'));
assert.strictEqual(summary.newOrdinary,0);assert.strictEqual(summary.newAdapted,2);assert.strictEqual(accepted.completeSourceUnits,2);assert.strictEqual(protectedInputs.inputCount,1253);
for(const p of protectedInputs.inputs){const file=path.isAbsolute(p.path)?p.path:path.join(ROOT,p.path);assert.strictEqual(hash(file),p.sha256Before,'Protected input drift '+p.path);assert.strictEqual(fs.statSync(file).size,p.bytesBefore);}
const check=require('./verify-evidence.cjs').verify();assert.deepStrictEqual(check,json(path.join(OWN,'evidence/preservation-readback.json')));
for(const a of accepted.entries){assert.strictEqual(hash(path.join(ROOT,a.source)),a.sourceSha256);for(const p of [a.sourceRepair,a.compiler,a.finalStrict]){const file=p.path||p.receipt||p.report;const digest=p.sha256||p.receiptSha256||p.reportSha256;assert.strictEqual(hash(path.join(ROOT,file)),digest);}assert(a.entireSourceClosure.completeAccepted);assert.strictEqual(a.entireSourceClosure.originalEntries.length,1);}
const docText=fs.readFileSync(doc,'utf8'),result=fs.readFileSync(path.join(OWN,'RESULT.md'),'utf8');for(const entry of accepted.adaptedEntries){assert(docText.includes(entry));assert(result.includes(entry));}
assert(docText.includes('1,253'));assert(result.includes('1,253'));
const files=[...walk(OWN),doc].filter(p=>p!==output).sort((a,b)=>rel(a).localeCompare(rel(b))).map(p=>({path:rel(p),sha256:hash(p),bytes:fs.statSync(p).size}));assert.strictEqual(new Set(files.map(f=>f.path)).size,files.length);
write(output,{schema:'apollo-contracts-v6-terminal-inventory-v1',date:'2026-11-29',scope:'Only new apollo-contracts-v6 candidate subtree plus uniquely owned Fabric roundtrip doc; no ordinary manifest; excludes this inventory itself.',artifactCount:files.length,ownedDoc:rel(doc),ownedManifest:null,finalGains:{ordinary:0,adapted:2,entries:accepted.adaptedEntries,completeSourceUnits:2},protectedInputsUnchanged:protectedInputs.inputCount,savedEvidenceReadbackPassed:true,files});
// Terminal readback is read-only. No durable artifact is written after inventory.
const saved=json(output);for(const f of saved.files){const p=path.join(ROOT,f.path);assert.strictEqual(hash(p),f.sha256);assert.strictEqual(fs.statSync(p).size,f.bytes);}const actual=[...walk(OWN).filter(p=>p!==output),doc].map(rel).sort();assert.deepStrictEqual(actual,saved.files.map(f=>f.path).sort());
console.log(JSON.stringify({inventory:rel(output),sha256:hash(output),artifactCount:files.length,ownedDoc:rel(doc),ordinary:0,adapted:2,exactEntries:accepted.adaptedEntries,allProtectedUnchanged:protectedInputs.inputCount,terminalReadbackPassed:true,noFurtherWrites:true},null,2));
