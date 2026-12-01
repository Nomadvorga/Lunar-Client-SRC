'use strict';
const L=require('./lib.cjs');
const own=L.owned,roots=[own,L.build];
const inventoryPath=own+'/inventory.json',sealPath=own+'/seal-checks.json';
L.check(!L.fs.existsSync(L.abs(inventoryPath))&&!L.fs.existsSync(L.abs(sealPath)),'Do not reopen a sealed Task52');
const direct=p=>JSON.parse(L.fs.readFileSync(L.abs(p),'utf8'));
const result=direct(own+'/result.json'),checks=direct(own+'/final-checks.json');
L.check(result.status==='COMPILE_FAILED_CHECKED_IO_NO_RECOVERY'&&result.recommendation.count===0&&result.recommendation.ordinary===0&&result.recommendation.adapted===0,'Exact blocker disposition');
L.check(checks.status==='BLOCKER_EVIDENCE_PASS'&&!checks.target_recovery_proven,'No recovery inferred from parsing');
const ledgerRoot='decompiled/roundtrip-candidates/coordinator-admissions-v10';
const head=L.fs.readdirSync(L.abs(ledgerRoot)).filter(p=>/^admissions-\d+\.json$/.test(p)).sort().at(-1);
L.check(result.latest_disjointness.head===ledgerRoot+'/'+head,'Shared head advanced; refresh read-only disjointness before sealing');
const pinRows=[...L.pins.values()];for(const row of pinRows)L.input(L.abs(row.path),row);
L.check(pinRows.length===120,'Exact recorded pin set');
const compiler=direct(own+'/commands/compile-raw-standard-jdk17.json');
L.check(compiler.exit_code===1&&compiler.signal===null&&compiler.error===null,'Actual compiler failure readback');
L.check(L.walk(L.build+'/trials/raw-standard-jdk17/classes').length===0,'No target candidate appears in compiler destination');
L.check(result.hashes.raw_compiler_output_sha256===null&&result.hashes.intermediate_sha256===null&&result.hashes.final_sha256===null,'Absent output hashes remain null');
L.check(result.source.modified===false&&L.sha(L.fs.readFileSync(L.abs(result.source.owned_copy)))===result.source.sha256,'Unmodified raw source readback');
L.check(Object.values(result.verifiers).every(v=>v.status==='NOT_RUN_NO_COMPILER_OUTPUT'&&v.invocations===0&&v.report===null),'No fabricated strict reports');
for(const p of roots.flatMap(L.walk).filter(x=>x.endsWith('.json')))direct(p);
const report=L.fs.readFileSync(L.abs(own+'/REPORT.md'),'utf8');
L.check(report.includes('0 ordinary, 0 adapted')&&report.includes('five')&&report.includes('zero emitted'),'Report disposition readback');
for(const verifier of Object.values(result.verifiers))L.check(report.includes(verifier.sha256),'Report verifier hash readback');
function directories(p){const rows=[];function visit(q){const children=L.fs.readdirSync(L.abs(q),{withFileTypes:true});rows.push({path:q,empty:children.length===0});for(const item of children)if(item.isDirectory())visit(q+'/'+item.name);}visit(p);return rows;}
const existing=roots.flatMap(L.walk),changed=[...existing,inventoryPath,sealPath].sort();
result.changed_files=changed;
result.sealed_inventory={path:inventoryPath,excluded_self_only:true,validation:sealPath,qualification:'Hashes prove current integrity/completeness only; the actual target outcome remains compiler failure with recommendation 0.'};
L.json(own+'/result.json',result);
L.json(sealPath,{
  schema:'buffered-stream-recovery-seal-checks-v1',status:'SEALED_BLOCKER_EVIDENCE_PASS',sealed_at_utc:new Date().toISOString(),
  invocation:'node '+own+'/seal.cjs',recommendation:{count:0,ordinary:0,adapted:0},recovery_proven:false,
  pins_rechecked_unchanged:pinRows.length,actual_native_receipts:10,target_compiler_trials:1,target_compiler_exit:1,
  compiler_diagnostics:5,emitted_classfiles:0,strict_verifier_invocations:0,frame_transformations:0,
  raw_source_readback:true,json_readback:true,report_hash_and_disposition_readback:true,
  latest_disjointness:result.latest_disjointness,expected_owned_files_including_inventory:changed.length,
  shared_writes:0,admissions_written:0,reservations_consumed:0,target_execution:false,native_library_execution:false,network:false,
  qualification:'The complete inventory hash/path readback also runs immediately after manifest creation. No compiler, disassembler or verifier is replayed for sealing.'
});
const files=roots.flatMap(L.walk).filter(p=>p!==inventoryPath).sort().map(p=>{const bytes=L.fs.readFileSync(L.abs(p));return{path:p,bytes:bytes.length,sha256:L.sha(bytes)};});
const inventory={schema:'buffered-stream-recovery-sealed-inventory-v1',status:'SEALED',owned_paths:roots,excluded_self:inventoryPath,file_count:files.length,total_bytes:files.reduce((total,row)=>total+row.bytes,0),directories:roots.flatMap(directories).sort((a,b)=>a.path.localeCompare(b.path)),files,qualification:'Every owned output file is included except this inventory itself. Empty compiler directories are recorded separately. This inventory is not a recovery or strict-acceptance claim.'};
L.json(inventoryPath,inventory);
const saved=direct(inventoryPath),actualPaths=roots.flatMap(L.walk).filter(p=>p!==inventoryPath).sort();
L.check(JSON.stringify(actualPaths)===JSON.stringify(saved.files.map(row=>row.path)),'Complete sealed path readback');
for(const row of saved.files){const bytes=L.fs.readFileSync(L.abs(row.path));L.check(row.bytes===bytes.length&&row.sha256===L.sha(bytes),'Sealed hash readback '+row.path);}
L.check(JSON.stringify(direct(own+'/result.json').changed_files)===JSON.stringify(roots.flatMap(L.walk).sort()),'Exact changed file inventory readback');
console.log(JSON.stringify({status:'SEALED_BLOCKER_EVIDENCE_PASS',recommendation:0,ordinary:0,adapted:0,emitted_classes:0,strict_calls:0,input_pins_unchanged:pinRows.length,sealed_files:files.length,owned_files_including_inventory:files.length+1,inventory:inventoryPath,inventory_sha256:L.sha(L.fs.readFileSync(L.abs(inventoryPath))),head:result.latest_disjointness.head},null,2));
