'use strict';
const fs=require('node:fs'),assert=require('node:assert/strict');
const prefix='C:/Users/PC/AppData/Local/Temp/opencode/index-v8-main-';
const read=p=>JSON.parse(fs.readFileSync(p,'utf8'));
const native=read('decompiled/roundtrip-candidates/cycle-index-v8/protected-hashes.json');
const audit=read('decompiled/roundtrip-candidates/cycle-index-v8/protection-audit.json');
const review=read(prefix+'review.json'),projection=read(prefix+'pair-projection.json');
assert.equal(review.status,'SAVED_INDEX_NATIVE_BINDINGS_REVIEWED');
assert(!fs.existsSync(prefix+'timing-qualification.json'),'Timing qualification already recorded; do not replay');
const observations=native.initial_external_observations.filter(r=>/^late-first-pin-after-mandatory-read/.test(r.timing));
assert.equal(observations.length,2);assert.deepEqual(observations,audit.mandatory_coordination_first_pins);
for(const r of observations){
 assert(/^decompiled\/roundtrip-candidates\/cycle-v9-coordination\/(?:README\.md|reserved-inputs\.json)$/.test(r.path));
 const row=Object.values(native.files).find(x=>x.path===r.path),pair=projection.files.find(x=>x.path===r.path);
 assert(row&&pair&&row.roles.includes('mandatory-coordination-late-first-read'));
 assert.equal(pair.beforeSha256,r.sha256);assert.equal(pair.afterSha256,r.sha256);
 pair.initialInstructionReadQualification={...r,prospectiveFirstReadProtection:false};
 pair.nativeRoles=row.roles;
}
review.late_initial_instruction_observations=observations;
review.development_history.push('The successful reader initially counted late timing only in the later paired-row timing field. A targeted metadata correction preserves the two late first instruction pins from initial_external_observations and the identical protection-audit records; these are current before/later-after pairs, not before-initial-read guarantees. No completed reviewer or hash suite was replayed.');
const write=(p,v)=>{const text=JSON.stringify(v,null,2)+'\n';fs.writeFileSync(p,text);assert.equal(fs.readFileSync(p,'utf8'),text);};
write(prefix+'pair-projection.json',projection);write(prefix+'review.json',review);
const result={schema:'main-index-v8-native-timing-qualification',status:'NATIVE_INITIAL_READ_TIMING_PRESERVED',genuine_current_pair_observations:projection.files.length,current_only_python_pins:review.current_only_environment_pins,late_instruction_first_pins:observations,reviewer_replayed:false,hash_suites_replayed:false};
fs.writeFileSync(prefix+'timing-qualification.json',JSON.stringify(result,null,2)+'\n',{flag:'wx'});
assert.deepEqual(read(prefix+'timing-qualification.json'),result);
console.log(JSON.stringify({status:result.status,genuine_pairs:projection.files.length,late_instruction_first_pins:observations.length,current_only_python_pins:review.current_only_environment_pins}));
