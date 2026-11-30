const c=require('./compile.cjs');
const {fs,path,EVIDENCE,hash,json,write,compile}=c;
const selection=json(path.join(EVIDENCE,'selection.json')).selected;
const report=json(path.join(EVIDENCE,'h1-raw-strict-full.json'));
const bridges=json(path.join(EVIDENCE,'namespace-source-provenance.json')).units;
const selected=selection.filter(u=>u.original_closure.every(e=>report.results.some(r=>r.entry===e.entry&&r.status==='MATCH')));
if(selected.length!==14||selected.some(u=>u.original_closure.length!==1))throw Error('Expected fourteen complete ordinary units');
for(const u of selected){const b=bridges.find(b=>b.owner===u.owner);if(b.identifier_changes.length||hash(u.source)!==b.compiler_input_sha256)throw Error('Ordinary source must be unchanged raw bytes');}
write(path.join(EVIDENCE,'final-ordinary-registration.json'),{schema:'owned-manual-complete-passing-subset-v1',registered_utc:new Date().toISOString(),authentic_coordinator_invoked:false,shared_manifest_created:false,compiler_hypotheses_already_consumed:3,optional_subset_number:1,units:selected.map(u=>u.owner),classes:selected.flatMap(u=>u.original_closure.map(e=>e.entry)),source_report:'h1-raw-strict-full.json',source_report_sha256:hash(path.join(EVIDENCE,'h1-raw-strict-full.json')),mixed_anonymous_outer_excluded_from_subset:true});
const result=compile('final-ordinary',selected,'New owned manual registration of fourteen complete wholly raw-matching H1 source units; no authentic coordinator report implied',true);
if(result.exit!==0||result.report.matched!==14||result.report.mismatched!==0||result.report.unresolved!==0)throw Error('Optional subset did not pass');
const raw=json(path.join(EVIDENCE,'h1-raw-inventory.json')).classes;
const final=json(path.join(EVIDENCE,'final-ordinary-raw-inventory.json')).classes;
const pairs=final.map(r=>({entry:r.entry,h1_raw_sha256:raw.find(x=>x.entry===r.entry).sha256,final_raw_sha256:r.sha256}));
if(pairs.some(r=>r.h1_raw_sha256!==r.final_raw_sha256))throw Error('Subset byte drift');
write(path.join(EVIDENCE,'final-ordinary-byte-identity.json'),{pairs,all_identical:true,unchanged_source_bytes:true,candidate_transformation_applied:false});
console.log(JSON.stringify({units:14,ordinary_classes:14,matched:result.report.matched,mismatched:result.report.mismatched,unresolved:result.report.unresolved,all_identical_to_h1_raw:true}));
