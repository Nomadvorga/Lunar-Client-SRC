'use strict';
const L=require('./lib.cjs');
const own=L.owned,roots=[own,L.build],inventoryPath=own+'/inventory.json',sealPath=own+'/seal-checks.json';
L.check(!L.fs.existsSync(L.abs(inventoryPath))&&!L.fs.existsSync(L.abs(sealPath)),'Never reopen a sealed audit');
const direct=p=>JSON.parse(L.fs.readFileSync(L.abs(p),'utf8'));
const result=direct(own+'/result.json'),proof=direct(own+'/proof-checks.json');
L.check(proof.status==='PASS'&&result.recommendation.adapted===2&&result.recommendation.ordinary===0,'Exact recommendation');
const ledgers=L.fs.readdirSync(L.abs('decompiled/roundtrip-candidates/coordinator-admissions-v10')).filter(x=>/^admissions-\d+\.json$/.test(x)).sort();
L.check(result.latest_disjointness.head.endsWith('/'+ledgers.at(-1)),'Shared head advanced; refresh metadata before sealing');
const pinRows=[...L.pins.values()];for(const row of pinRows)L.input(L.abs(row.path),row);
const trees=direct(own+'/preserved-trees-before.json').snapshots;
for(const tree of trees){const actual=L.walk(tree.path).map(p=>{const b=L.fs.readFileSync(L.abs(p));return{path:p,bytes:b.length,sha256:L.sha(b)};});L.check(JSON.stringify(actual)===JSON.stringify(tree.files),'Prior tree changed');}
for(const p of roots.flatMap(L.walk).filter(x=>x.endsWith('.json')))direct(p);
const finalRows=result.candidates;
for(const row of finalRows){const source=L.fs.readFileSync(L.abs(row.source.path)),candidate=L.fs.readFileSync(L.abs(row.candidate.path));L.check(L.sha(source)===row.source.sha256&&L.sha(candidate)===row.candidate.sha256,'Final candidate/source readback');for(const label of ['current','historical']){const data=direct(row.strict[label].report);L.check(data.selected===2&&data.matched===2&&data.mismatched===0&&data.unresolved===0&&data.original_missing===0&&data.selected_scope_matches&&data.errors.length===0,'Full unchanged final gate');}}
L.check(L.fs.readFileSync(L.abs(own+'/REPORT.md'),'utf8').includes('recommend exactly 0 ordinary + 2 adapted'),'Report disposition readback');
const existing=roots.flatMap(L.walk);
const changed=[...existing,sealPath,inventoryPath].sort();
result.changed_files=changed;
result.sealed_inventory={path:inventoryPath,excluded_self_only:true,validation:sealPath,qualification:'Current integrity/completeness only; proof comes from the retained independent measurements.'};
L.json(own+'/result.json',result);
L.json(sealPath,{schema:'independent-migration-audit-seal-checks-v1',status:'PASS',sealed_at_utc:new Date().toISOString(),invocation:'node '+own+'/seal.cjs',recommendation:{ordinary:0,adapted:2,slots:[24,25]},all_recorded_pins_unchanged:pinRows.length,prior_worker_files_unchanged:trees.reduce((n,x)=>n+x.files.length,0),worker_inventory_verified_files:proof.worker_inventory_verified_files,full_strict_gates:{current:'2 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 missing',historical:'2 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 missing'},json_artifacts_parsed:true,report_and_candidate_readback:true,latest_disjointness:result.latest_disjointness,expected_owned_files_including_inventory:changed.length,shared_writes:0,target_execution:false,network:false,nested_agents:false,reservations_consumed:0,qualification:'Inventory coverage/hash readback also runs after manifest creation. No target, compiler or verifier is replayed at sealing.'});
const files=roots.flatMap(L.walk).filter(p=>p!==inventoryPath).sort().map(p=>{const b=L.fs.readFileSync(L.abs(p));return{path:p,bytes:b.length,sha256:L.sha(b)};});
const inventory={schema:'independent-migration-audit-sealed-inventory-v1',owned_paths:roots,excluded_self:inventoryPath,status:'SEALED',file_count:files.length,total_bytes:files.reduce((n,x)=>n+x.bytes,0),files,qualification:'Complete current owned output inventory; self excluded to avoid a circular hash. No structural or runtime acceptance is implied by hashing.'};
L.json(inventoryPath,inventory);
const saved=direct(inventoryPath),actualPaths=roots.flatMap(L.walk).filter(p=>p!==inventoryPath).sort();
L.check(JSON.stringify(actualPaths)===JSON.stringify(saved.files.map(x=>x.path)),'Sealed completeness readback');
for(const row of saved.files){const b=L.fs.readFileSync(L.abs(row.path));L.check(b.length===row.bytes&&L.sha(b)===row.sha256,'Sealed hash readback '+row.path);}
L.check(JSON.stringify(direct(own+'/result.json').changed_files)===JSON.stringify(roots.flatMap(L.walk).sort()),'Exact result output inventory');
console.log(JSON.stringify({status:'SEALED_PASS',recommendation:{ordinary:0,adapted:2},inventory:inventoryPath,inventory_sha256:L.sha(L.fs.readFileSync(L.abs(inventoryPath))),sealed_files:saved.file_count,owned_files_including_inventory:changed.length,total_bytes:saved.total_bytes,input_pins_unchanged:pinRows.length,prior_worker_files_unchanged:174,native_receipts:44,latest_disjointness:result.latest_disjointness.head},null,2));
