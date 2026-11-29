import fs from 'node:fs';
import {own,ev,hash,hashBytes,walk,json,zipRead} from './io.mjs';
const doc='fabric-mod/docs/deobfuscation/roundtrip/client-values-v7.md',target=own+'/inventory.json';
if(fs.existsSync(target))throw Error('Terminal inventory already exists; sealed block must not mutate');
const load=p=>JSON.parse(fs.readFileSync(p,'utf8'));
const readback=load(ev+'/evidence-readback.json'),protection=load(own+'/protected-hashes.json'),additions=load(ev+'/class-additions.json');
if(readback.status!=='PASS'||readback.javaInvocations!==70)throw Error('Readback missing');
const resultText=fs.readFileSync(own+'/RESULT.md','utf8'),docText=fs.readFileSync(doc,'utf8');
if(docText!==resultText.replace('# Client values v7 result','# Client values v7 — seventh-cycle general utility recovery')+'\nCandidate/evidence root: `'+own+'`.\n')throw Error('Matching document drift');
for(const p of protection.pairs)if(hash(p.path)!==p.beforeSha256||hash(p.path)!==p.afterSha256)throw Error('Protected drift at seal '+p.path);
for(const p of protection.afterOnlyEnvironment)if(hash(p.path)!==p.afterSha256)throw Error('After-only environment drift '+p.path);
for(const z of readback.zipAudits){if(hash(z.path)!==z.sha256||hash(z.manifest)!==z.manifestSha256)throw Error('Archive drift');const zip=zipRead(z.path,false),m=load(z.manifest);if(zip.size!==m.entries.length)throw Error('ZIP closure count');for(const e of m.entries)if(hashBytes(zip.get(e.entry).bytes())!==e.sha256)throw Error('ZIP byte drift');}
for(const u of load(ev+'/source-closures.json').units)if(hash(u.source)!==u.sourceSha256)throw Error('Final source drift');
for(const c of additions.classes){if(!['ordinary-manual','adapted-excluding-ordinary'].includes(c.classification)||c.finalStatus!=='MATCH')throw Error('Acceptance qualification drift');}
const final=load(ev+'/adaptations/strict-pruned.json');
if(final.selected!==14||final.matched!==14||final.mismatched||final.unresolved||final.errors.length)throw Error('Strict gate drift');
const loose=walk(own).filter(p=>p.endsWith('.class'));if(loose.length)throw Error('Loose class in durable evidence');
json(ev+'/seal-readback.json',{status:'PASS',command:{executable:process.execPath,arguments:process.argv.slice(1),cwd:process.cwd(),scriptSha256:hash(own+'/seal.mjs'),ioSha256:hash(own+'/io.mjs')},checkedAt:new Date().toISOString(),protectedPairs:protection.pairs.length,afterOnlyEnvironmentPins:protection.afterOnlyEnvironment.length,checkedArchives:readback.zipAudits.length,finalSelected:14,finalMatched:14,counts:additions.counts,backgroundMutations:false,pendingMutationProcesses:0,scope:'All final writes precede terminal inventory; seal command completion is captured by the native client shell result, not a self-referential post-seal receipt.'});
const paths=[...walk(own).filter(p=>p!==target),doc].sort();
if(new Set(paths).size!==paths.length)throw Error('Duplicate inventory paths');
const files=paths.map(p=>({path:p,sha256:hash(p),bytes:fs.statSync(p).size}));
json(target,{schema:'terminal-owned-artifact-sha256-inventory-v1',scope:own,matchingDocument:doc,excludedOnlyDurableArtifact:target,disposableBuildCopies:'Explicitly separately enumerated by evidence/disposable-build-inventory.json; every class and receipt has checked durable copies',fileCount:files.length,files});
const result=load(target);if(result.fileCount!==files.length)throw Error('Inventory count mismatch');
for(const f of result.files)if(hash(f.path)!==f.sha256||fs.statSync(f.path).size!==f.bytes)throw Error('Terminal readback drift '+f.path);
if(JSON.stringify([...walk(own).filter(p=>p!==target),doc].sort())!==JSON.stringify(result.files.map(f=>f.path)))throw Error('Terminal artifact set drift');
console.log(JSON.stringify({status:'SEALED',inventory:target,terminalInventorySha256:hash(target),durableFiles:files.length,counts:additions.counts,backgroundMutations:false,pendingWrites:0}));
