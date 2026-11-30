'use strict';
const fs=require('node:fs'),assert=require('node:assert/strict');
const prefix='C:/Users/PC/AppData/Local/Temp/opencode/events-v9-main-',read=p=>JSON.parse(fs.readFileSync(p,'utf8'));
assert(!fs.existsSync(prefix+'timing-qualification.json'),'Timing qualification already complete');
const native=read('decompiled/roundtrip-candidates/events-order-v9/protected-hashes.json'),review=read(prefix+'review.json'),projection=read(prefix+'pair-projection.json');
assert.equal(review.status,'SAVED_EVENTS54_NATIVE_BINDINGS_REVIEWED');
const late=[];
for(const row of native.files){const pair=projection.pairs.find(x=>x.resolved===row.resolved);assert(pair);assert.equal(pair.beforeSha256,row.before_sha256);assert.equal(pair.afterSha256,row.after_sha256);
 const timings=[...new Set([row.timing,...pair.initialObservationTimings])],qualified=timings.filter(t=>/late|after.first|after-first|current.only/i.test(t||''));
 pair.nativeFirstUseTiming=row.timing;pair.prospectiveProtectionBeforeInitialUse=qualified.length===0;
 if(qualified.length)late.push({path:row.path,timingQualifications:qualified,roles:[...new Set([row.role,...pair.roles])]});
}
assert.equal(late.length,6);assert(late.some(x=>/node\.exe$/i.test(x.path)));
review.late_first_use_paths=late;
review.development_history.push('After successful review, a targeted native timing read found the Node first-execution qualification was added by the sealed final protection receipt, while the earlier pin-stream timing alone did not mark it late. Corrected only own summary and prospective flags using both actual timing sources: six qualified paths, including Node. All native evidence is unchanged; successful review and generic hash suites were not replayed.');
for(const [name,value]of [['pair-projection.json',projection],['review.json',review]]){const text=JSON.stringify(value,null,2)+'\n';fs.writeFileSync(prefix+name,text);assert.equal(fs.readFileSync(prefix+name,'utf8'),text);}
const receipt={status:'SIX_NATIVE_FIRST_USE_QUALIFICATIONS_PRESERVED',genuine_pairs:projection.pairs.length,qualified_first_use_paths:late,reviewer_replayed:false,hash_suites_replayed:false};
fs.writeFileSync(prefix+'timing-qualification.json',JSON.stringify(receipt,null,2)+'\n',{flag:'wx'});assert.deepEqual(read(prefix+'timing-qualification.json'),receipt);
console.log(JSON.stringify({status:receipt.status,genuine_pairs:projection.pairs.length,qualified_first_use_paths:late.length}));
