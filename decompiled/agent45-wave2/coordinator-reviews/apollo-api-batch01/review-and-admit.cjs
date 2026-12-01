'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),assert=require('node:assert/strict'),cp=require('node:child_process');
const root=path.resolve(__dirname,'../../../..'),base=path.relative(root,__dirname).replace(/\\/g,'/');
const worker='decompiled/agent45-wave2/44b-apollo-api-audit',attempt=`${worker}/attempt-03`,proposal='decompiled/agent45-wave2/43-apollo-api-repair';
const ledger='decompiled/roundtrip-candidates/coordinator-admissions-v10',previous=`${ledger}/admissions-018.json`,output=`${ledger}/admissions-019.json`;
const abs=p=>path.resolve(root,p),read=p=>fs.readFileSync(abs(p)),json=p=>JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));
const sha=b=>crypto.createHash('sha256').update(b).digest('hex'),ref=p=>{const b=read(p);return {path:p,bytes:b.length,sha256:sha(b)};};
const write=(p,v)=>fs.writeFileSync(abs(p),typeof v==='string'?v:JSON.stringify(v,null,2)+'\n',{flag:'wx'});
const {verifySeal}=require(abs('fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'));
const admissionRows=require(abs(`${ledger}/admission-rows.cjs`));
const seen=new Set(),checked=new Set();
function inspect(v){
  if(!v||typeof v!=='object')return;
  if(typeof v.path==='string'&&/^[0-9a-f]{64}$/.test(v.sha256||'')){
    const r=ref(v.path);assert.equal(r.sha256,v.sha256,v.path);if(v.bytes!==undefined)assert.equal(r.bytes,v.bytes,v.path);checked.add(v.path+':'+v.sha256);
  }
  for(const child of Object.values(v))if(child&&typeof child==='object')inspect(child);
}
function add(rows){assert(Array.isArray(rows));for(const r of rows){assert(r.entry.endsWith('.class'));assert(!seen.has(r.entry),`Duplicate ${r.entry}`);seen.add(r.entry);}}
function chain(p){
  const a=json(p);
  if(a.previous){inspect(a.previous);const prev=chain(a.previous.path);inspect(a.contribution);const rows=admissionRows(json(a.contribution.path));assert.equal(rows.length,a.contribution.new_union);add(rows);assert.equal(a.current.ordinary,prev.ordinary+a.contribution.new_ordinary);assert.equal(a.current.adapted,prev.adapted+a.contribution.new_adapted);}
  else{inspect(a.baseline);add(json(a.baseline.path).classes);for(const c of a.contributions){inspect(c);add(admissionRows(json(c.path)));}}
  assert.equal(seen.size,a.current.union);assert.equal(a.current.ordinary+a.current.adapted,a.current.union);return a.current;
}
assert(!fs.existsSync(abs(output)),'Admission already exists');
assert.deepEqual(fs.readdirSync(abs(ledger)).filter(p=>/^admissions-\d+\.json$/.test(p)).sort().slice(-1),['admissions-018.json']);
const before=chain(previous);assert.deepEqual(before,{ordinary:336,adapted:332,union:668});
const jar=ref('lunar-original.jar');assert.equal(jar.sha256,'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const upstreamSeals=[
  verifySeal(root,`${proposal}/terminal-inventory.json`,[proposal,'fabric-mod/build/agent45-wave2/43-apollo-api-repair']),
  verifySeal(root,`${worker}/inventory.json`,[worker,'fabric-mod/build/agent45-wave2/44b-apollo-api-audit'])
];
const r=json(`${worker}/result.json`),m=json(`${attempt}/evidence/measurement-summary.json`);
assert.equal(r.status,'QUALIFIED_PASS');assert.equal(r.recommendation.adapted,9);assert.equal(r.recommendation.completeSourceUnits,5);assert.equal(m.status,'PASS');
inspect(r);inspect(m);
const entries=r.entries.map(e=>e.entry).sort(),owners=r.closures.map(c=>c.owner).sort();assert.equal(new Set(entries).size,9);assert.equal(new Set(owners).size,5);
const priorOwners=new Set([...seen].map(e=>e.replace(/\.class$/,'').split('$')[0]));
for(const e of entries)assert(!seen.has(e),`Admitted overlap ${e}`);for(const o of owners)assert(!priorOwners.has(o),`Owner overlap ${o}`);
const reservations=json('decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json');
assert.deepEqual(reservations.unadmitted_proposal_entries.map(e=>e.entry).sort(),entries);
for(const e of reservations.unadmitted_proposal_entries){assert.equal(e.pipeline,'adapted');assert.deepEqual(e.scopes,['apollo-api-v10']);}
assert.equal(r.currentLedgerAndReservations.current.union,667);assert.equal(before.union-r.currentLedgerAndReservations.current.union,1);
const policy='resolved-class-structure-v1',oracle='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991',currentVerifier='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87';
for(const [key,matched,mismatched,toolHash] of [['rawCurrent',5,4,currentVerifier],['rawHistorical',5,4,oracle],['adaptedCurrent',9,0,currentVerifier],['adaptedHistorical',9,0,oracle]]){
  const s=m[key],report=json(s.report.path);assert.equal(s.tool.sha256,toolHash);assert.equal(report.policy,policy);assert.equal(report.original_jar_sha256,jar.sha256);
  assert.deepEqual([report.selected,report.matched,report.mismatched,report.unresolved,report.original_missing],[9,matched,mismatched,0,0]);assert.deepEqual(report.errors,[]);assert.equal(report.target_classes_loaded_or_executed,false);
  assert.deepEqual(report.results.map(x=>x.entry).sort(),entries);
  for(const row of report.results){const e=r.entries.find(e=>e.entry===row.entry);assert.equal(row.original_sha256,e.originalSha256);assert.equal(row.recompiled_sha256,key.startsWith('raw')?e.freshRawSha256:e.freshAdaptedSha256);for(const d of row.differences||[])assert(d.fact.endsWith('/Code/StackMapTable'));}
}
assert.deepEqual([m.changedFrames,m.prunedSlots,m.byteAuditInvocations,m.targetCompilers,m.strictInvocations],[4,4,9,1,4]);
for(const a of m.byteAudits){const b=json(a.report.path),e=r.entries.find(e=>e.entry===a.entry);assert.equal(b.status,'PASS');assert.equal(b.all_nonframe_bytes_preserved,true);assert.equal(b.constant_pool_byte_identical,true);assert.equal(b.before_class_sha256,e.freshRawSha256);assert.equal(b.after_class_sha256,e.freshAdaptedSha256);assert(b.methods.every(x=>x.code_bytes_unchanged));}
for(const stage of ['rawRows','adaptedRows'])for(const row of m[stage]){inspect(row);assert.equal(read(row.path).readUInt32BE(0),0xcafebabe);assert.equal(read(row.path).readUInt16BE(6),52);}
for(const s of r.sourceUnits){assert.equal(s.source.sha256,s.compilerInput.sha256);assert.equal(s.source.sha256,s.historicalSource.sha256);assert.deepEqual(s.sourceEdits,[]);}
const mode=process.argv[2]||'review';
if(mode==='review'){
  const command=`$ErrorActionPreference='Stop'\nAdd-Type -AssemblyName System.IO.Compression.FileSystem\n$rootOwners=[System.Collections.Generic.HashSet[string]]::new([System.StringComparer]::Ordinal)\n${owners.map(o=>`[void]$rootOwners.Add('${o}')`).join('\n')}\n$rootZip=[System.IO.Compression.ZipFile]::OpenRead('${abs('lunar-original.jar').replace(/'/g,"''")}')\ntry {\n$rootRows=@();$rootClassCount=0\nforeach($rootEntry in $rootZip.Entries){if(!$rootEntry.FullName.EndsWith('.class')){continue};$rootClassCount++;$rootOwner=$rootEntry.FullName.Split([char]36)[0] -replace '\\.class$','';if(!$rootOwners.Contains($rootOwner)){continue};$rootStream=$rootEntry.Open();$rootHasher=[System.Security.Cryptography.SHA256]::Create();try{$rootDigest=[Convert]::ToHexString($rootHasher.ComputeHash($rootStream)).ToLowerInvariant()}finally{$rootHasher.Dispose();$rootStream.Dispose()};$rootRows+=@{entry=$rootEntry.FullName;bytes=$rootEntry.Length;sha256=$rootDigest}}\n@{class_entries=$rootClassCount;rows=@($rootRows)}|ConvertTo-Json -Depth 8 -Compress\n}finally{$rootZip.Dispose()}\n`;
  write(`${base}/original-closure-check.ps1`,command);
  const started=new Date().toISOString(),p=cp.spawnSync('pwsh.exe',['-NoLogo','-NoProfile','-NonInteractive','-File',abs(`${base}/original-closure-check.ps1`)],{cwd:root,encoding:'utf8',timeout:60000,maxBuffer:4*1024*1024});
  write(`${base}/original-closure-check.receipt.json`,{executable:'pwsh.exe',arguments:['-NoLogo','-NoProfile','-NonInteractive','-File',abs(`${base}/original-closure-check.ps1`)],started,ended:new Date().toISOString(),status:p.status,signal:p.signal,error:p.error?.message||null});
  write(`${base}/original-closure-check.stdout.txt`,p.stdout||'');write(`${base}/original-closure-check.stderr.txt`,p.stderr||'');assert.equal(p.status,0,p.stderr||p.error?.message);
  const closure=JSON.parse(p.stdout.trim());assert.equal(closure.class_entries,17432);assert.deepEqual(closure.rows.map(x=>x.entry).sort(),entries);
  for(const x of closure.rows){const e=r.entries.find(e=>e.entry===x.entry);assert.equal(x.sha256,e.originalSha256);assert.equal(x.bytes,e.originalBytes);}
  write(`${base}/original-closure-check.json`,closure);
  const classes=r.entries.map(e=>({entry:e.entry,owner:e.owner,pipeline:'adapted',original_class_sha256:e.originalSha256,original_class_bytes:e.originalBytes,source:r.sourceUnits.find(s=>s.owner===e.owner).source,compiler_input:r.sourceUnits.find(s=>s.owner===e.owner).compilerInput,raw_compiler_output:ref(m.rawRows.find(x=>x.entry===e.entry).path),adapted_output:ref(m.adaptedRows.find(x=>x.entry===e.entry).path),adapters:['PruneDeadFrameLocals/uniform-compact-v1 (whole source owner classification)'],original_owner_closure:r.closures.find(c=>c.owner===e.owner).entries,emitted_owner_closure:r.closures.find(c=>c.owner===e.owner).entries,strict_reports:{raw_current:m.rawCurrent.report,raw_historical:m.rawHistorical.report,current:m.adaptedCurrent.report,historical:m.adaptedHistorical.report},byte_audit:m.byteAudits.find(a=>a.entry===e.entry).report}));
  write(`${base}/accepted-classes.json`,{schema:'coordinator-reviewed-source-unit-manifest-v1',status:'QUALIFIED_REVIEW_COMPLETE_PENDING_APPEND',policy,original_jar_sha256:jar.sha256,oracle_source_sha256:oracle,verifier_source_sha256:currentVerifier,new_ordinary:0,new_adapted:9,new_union:9,complete_source_units:5,upstream_proposal:ref(`${proposal}/result.json`),independent_review:ref(`${worker}/result.json`),independent_review_report:ref(`${worker}/REPORT.md`),independent_inventory:ref(`${worker}/inventory.json`),original_closure_check:ref(`${base}/original-closure-check.json`),classes,qualifications:r.qualifications});
  write(`${base}/coordinator-checks.json`,{status:'PASS',before,projection:{ordinary:336,adapted:341,union:677},upstream_seals:upstreamSeals,pinned_evidence_references:checked.size,original_closures_independently_rehashed:9,original_owner_closures:5,raw_current:{matched:5,mismatched:4},raw_historical:{matched:5,mismatched:4},adapted_current:{matched:9,mismatched:0},adapted_historical:{matched:9,mismatched:0},byte_audits_reviewed:9,coordinator_compiler_replays:0,coordinator_strict_replays:0,independent_auditor_executions:r.executions,reservations:{snapshot:ref('decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json'),own_proposal_entries:entries,other_explicit_pending_overlap:[],consumption:'Pending coordinator append; no historical snapshot edited'},limits:r.qualifications});
  console.log(JSON.stringify({status:'REVIEW_COMPLETE',before,proposal:9,projection:677,upstream_sealed_files:upstreamSeals.map(s=>s.files),pinned_evidence_references:checked.size}));
}else if(mode==='admit'){
  const acceptedPath=`${base}/accepted-classes.json`,accepted=json(acceptedPath),auditPath=`${base}/AUDIT.md`,checksPath=`${base}/coordinator-checks.json`;
  inspect(accepted);assert.equal(json(checksPath).status,'PASS');assert(read(auditPath).length>1000);assert.equal(accepted.classes.length,9);assert(accepted.classes.every(c=>c.pipeline==='adapted'));add(accepted.classes);
  const current={ordinary:before.ordinary,adapted:before.adapted+9,union:seen.size};assert.deepEqual(current,{ordinary:336,adapted:341,union:677});
  const inventory=`${base}/inventory.json`;assert(!fs.existsSync(abs(inventory)),'Already sealed');
  const walk=p=>fs.readdirSync(abs(p),{withFileTypes:true}).sort((a,b)=>a.name.localeCompare(b.name)).flatMap(d=>d.isDirectory()?walk(`${p}/${d.name}`):[`${p}/${d.name}`]);
  const files=walk(base).map(ref);write(inventory,{schema:'coordinator-adapted-review-seal-v1',files,fileCount:files.length,totalBytes:files.reduce((n,f)=>n+f.bytes,0)});const seal=verifySeal(root,inventory,[base]);
  const record={schema:'append-only-recovery-admission-v1',status:'ADMITTED_WITH_PRESERVED_QUALIFICATIONS',previous:{...ref(previous),...before},contribution:{scope:'agent45-wave2/coordinator-apollo-api-batch01',...ref(acceptedPath),new_ordinary:0,new_adapted:9,new_union:9,complete_source_units:5,duplicate_identities:[]},coordinator_checks:{seals:[...upstreamSeals,seal],pinned_evidence_references:checked.size,disjoint_union:true,independent_original_entry_rehashes:9,proof_review:{...ref(auditPath),checks:ref(checksPath),independent_report:ref(`${worker}/REPORT.md`),independent_result:ref(`${worker}/result.json`)},compiler_invocations_replayed:0,strict_verifier_invocations_replayed:0,independent_auditor_measurements:r.executions,raw_hashes_reproduced_by_independent_auditor:9,raw_strict_matches:5,raw_strict_mismatches:4,adapted_strict_matches_per_unchanged_verifier:9,frame_byte_audits:9,target_executions:0},reservation_consumption:{proposal:'apollo-api-v10',entries,owners,authority:'Coordinator append only; historical Task42 reservation snapshot remains unchanged',missing_terminal_handoffs:r.currentLedgerAndReservations.missingTerminalHandoffs.length},current,main_jar_classes:17432,whole_client_readiness:'UNKNOWN',qualifications:r.qualifications,qualification:'Nine adapted identities across five complete Apollo cosmetic option source owners. Historical malformed raw artifacts are retained; fresh independent evidence does not retroactively alter them. Independent audit snapshot667 was reconciled with admission018 baseline668 and zero overlap before this append.'};
  write(output,record);assert.deepEqual(json(output).current,current);verifySeal(root,inventory,[base]);console.log(JSON.stringify({status:'ADMITTED',output,current,coordinator_compiler_replays:0,coordinator_strict_replays:0,independent_audit_strict_invocations:4,independent_audit_byte_audits:9,pinned_evidence_references:checked.size}));
}else throw Error(`Unknown mode ${mode}`);
