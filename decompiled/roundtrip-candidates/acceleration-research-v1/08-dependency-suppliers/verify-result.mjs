// Final readback of this worker's metadata and current JSON pins only.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import assert from 'node:assert/strict';
import {fileURLToPath} from 'node:url';
const own=path.dirname(fileURLToPath(import.meta.url)), root=path.resolve(own,'../../../..');
const hash=b=>crypto.createHash('sha256').update(b).digest('hex');
const read=name=>JSON.parse(fs.readFileSync(path.join(own,name),'utf8'));
const report=read('result.json'), tests=read('prototype-tests.json'), catalog=read('catalog-prototype.json'), summary=read('catalog-summary.json');
assert.equal(report.agent,8); assert.equal(tests.passed,33); assert.equal(tests.failed,0);
assert.deepEqual(catalog.stats,summary.stats);
assert.equal(catalog.stats.providerRecords,catalog.providers.length);
assert.equal(catalog.stats.rawObservations,catalog.providers.reduce((n,p)=>n+p.observations.length,0));
assert.equal(catalog.stats.distinctOwners,new Set(catalog.providers.map(p=>p.owner)).size);
assert.equal(catalog.competingByteOwners.length,45); assert.equal(catalog.exclusions.length,6);
assert(catalog.competingByteOwners.every(p=>p.owner.startsWith('org/joml/')));
assert(catalog.providers.every(p=>p.status==='SAVED_METADATA_CANDIDATE' && p.freshByteUseApproved===false));
for(const pin of catalog.inputPins) assert.equal(hash(fs.readFileSync(path.join(root,pin.path))),pin.sha256);
for(const p of catalog.providers) for(const o of p.observations) assert(o.evidence && o.pointer && o.profile && o.resources==='NOT_INVENTORIED');
const result={schema:'research08-terminal-readback-v1',status:'PASS',
  currentMetadataPinsVerified:catalog.inputPins.length,providerRecordsVerified:catalog.providers.length,
  metadataTestsPassed:tests.passed,realArchiveOrClassReads:0,historicalInvocations:0,
  realByteUseApproved:false,process:{nodeVersion:process.version,executable:process.execPath,
    timing:'CURRENT_ENVIRONMENT_AFTER_EARLIER_COMMANDS_NOT_BEFORE_EXECUTION_PIN'},
  verificationCommand:'node decompiled/roundtrip-candidates/acceleration-research-v1/08-dependency-suppliers/verify-result.mjs'};
fs.writeFileSync(path.join(own,'validation.json'),JSON.stringify(result,null,2)+'\n',{flag:'wx'});
const artifacts=fs.readdirSync(own).filter(x=>x!=='artifact-index.json').sort().map(name=>{
 const bytes=fs.readFileSync(path.join(own,name)); return {path:name,bytes:bytes.length,sha256:hash(bytes)};
});
fs.writeFileSync(path.join(own,'artifact-index.json'),JSON.stringify({schema:'research08-owned-artifact-index-v1',
  scope:path.relative(root,own).replaceAll('\\','/'),selfExcluded:true,artifacts},null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({status:'PASS',metadataPins:catalog.inputPins.length,tests:tests.passed,artifacts:artifacts.length+1,archiveReads:0,classReads:0}));
