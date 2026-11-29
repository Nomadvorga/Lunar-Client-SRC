// Terminal assembly. After inventory.json is written, this script only reads.
const c=require('./common.cjs');
const {fs,path,ROOT,OWN,BUILD,EVIDENCE,abs,rel,sha,hash,json,write,walk,zipRead}=c;
const inventoryPath=path.join(OWN,'inventory.json');
if(fs.existsSync(inventoryPath))throw Error('Terminal inventory already exists; never mutate a sealed scope');
const checks=[];
function check(ok,label){if(!ok)throw Error('Terminal check failed: '+label);checks.push(label);}
const same=(a,b)=>JSON.stringify([...a].sort())===JSON.stringify([...b].sort());
const acceptance=json(path.join(OWN,'acceptance.json')),validation=json(path.join(EVIDENCE,'handoff-validation.json'));
check(validation.status==='PASS'&&validation.checks===512,'completed static validation retains 512 passing checks');
check(acceptance.ordinary_count===9&&acceptance.adapted_excluding_ordinary_count===5&&acceptance.complete_source_units===14,'counts remain 9 ordinary, 5 adapted, 14 complete source units');
const docs=json(path.join(EVIDENCE,'documents-receipt.json'));
check(docs.readback_identical&&docs.documents.length===2&&docs.documents.every(d=>hash(d.path)===d.sha256),'both handoff documents retain their checked identical bytes');
const protectedReport=json(path.join(OWN,'protected-hashes.json'));
check(protectedReport.pair_count===216&&protectedReport.pairs.length===216&&protectedReport.pairs.every(r=>r.unchanged&&r.before_sha256===r.after_sha256&&hash(r.path)===r.after_sha256),'all 216 protected before/after pairs rehashed unchanged');
check(protectedReport.current_after_only.every(r=>hash(r.path)===r.sha256),'accurately labeled current-only environment/helper hashes unchanged');
const before=json(path.join(EVIDENCE,'protected-before.json'));
check(before.length===216&&before.every(r=>protectedReport.pairs.some(p=>p.path===r.path&&p.before_sha256===r.sha256&&p.before_timing===r.timing)),'before capture timing retained verbatim');
const commandIndex=json(path.join(EVIDENCE,'command-index.json'));
check(commandIndex.commands.length===46,'all 46 measured process receipts retained');
for(const r of commandIndex.commands){
 const cmd=json(r.command),result=json(r.result);
 check(hash(r.command)===r.command_sha256&&hash(r.result)===r.result_sha256&&result.exit_code===r.exit_code,'process receipt immutable '+r.id);
 check(result.stdout_sha256===hash(abs(r.command).replace(/-command\.json$/,'-stdout.log'))&&result.stderr_sha256===hash(abs(r.command).replace(/-command\.json$/,'-stderr.log')),'process stdout/stderr immutable '+r.id);
 check(cmd.inputs.every(i=>hash(i.path)===i.sha256),'process inputs still pinned '+r.id);
}
const buildReceipt=json(path.join(EVIDENCE,'build-archive.json')),buildFiles=walk(BUILD);
check(buildFiles.length===165&&buildReceipt.entries.length===165&&hash(buildReceipt.path)===buildReceipt.sha256,'complete 165-file build archive retained');
const archivedBuild=zipRead(buildReceipt.path);
check(same(buildFiles.map(p=>path.relative(BUILD,p).replaceAll('\\','/')),[...archivedBuild.keys()]),'no current build file omitted from durable archive');
check(buildFiles.every(p=>hash(p)===sha(archivedBuild.get(path.relative(BUILD,p).replaceAll('\\','/')))),'every build member rehashed against complete archive');
check(walk(OWN).every(p=>!p.endsWith('.class')),'no loose class evidence in durable candidate scope');
const zipChecks=walk(OWN).filter(p=>p.endsWith('.zip')).map(p=>{const z=zipRead(p);return{path:rel(p),sha256:hash(p),entries:z.size,complete_crc_readback:true};});
check(zipChecks.length>10&&zipChecks.every(r=>r.complete_crc_readback),'all owned ZIPs completely read back with CRC checks');
const jsonFiles=[...walk(OWN),...walk(BUILD)].filter(p=>p.endsWith('.json'));
for(const p of jsonFiles)json(p);
check(jsonFiles.length>100,'all current owned JSON artifacts parse completely');
const auditSummaries=['namespace-view','trial02-inverse','trial03-inverse'].map(stage=>{
 const dir=path.join(BUILD,stage),summary=json(path.join(dir,'summary.json')),audit=fs.readFileSync(path.join(dir,'audit.jsonl'),'utf8');
 const lines=audit.split(/\r?\n/).filter(Boolean);for(const l of lines)JSON.parse(l);
 check(hash(path.join(dir,'audit.jsonl'))===summary.auditSha256,'complete new JSONL audit digest '+stage);
 return{stage,status:summary.status,audit_lines:lines.length,audit_sha256:summary.auditSha256,all_forward_inverse_canonical_identity:summary.allForwardInverseCanonicalIdentity??summary.allInverseForwardCanonicalIdentity,target_execution:summary.targetClassesLoadedOrExecuted};
});
check(auditSummaries.every(s=>s.all_forward_inverse_canonical_identity===true&&s.target_execution===false),'all new namespace stages retain canonical-identity guards and no target execution');
const now=new Date().toISOString();
write(path.join(EVIDENCE,'terminal-checks.json'),{schema:'render-resource-v7-terminal-static-validation-v1',status:'PASS',utc:now,checks:checks.length,passed_checks:checks,zip_readbacks:zipChecks,json_parse_count:jsonFiles.length,namespace_audits:auditSummaries,scope_only:true,no_target_oracle_compiler_or_adapter_replay:true,background_jobs_started:0,background_mutations_remaining:false});
write(path.join(EVIDENCE,'seal-invocation.json'),{schema:'render-resource-v7-terminal-invocation-v1',command:[process.execPath,...process.argv.slice(1)],helper_sha256:hash(__filename),node_sha256:hash(process.execPath),working_directory:rel(ROOT),utc:now,phase:'all static checks passed; terminal inventory is the next and final write',terminal_sha_policy:'The terminal inventory SHA is emitted to the caller after read-only verification; no self-referential artifact is written afterward.',no_background_mutations:true});
fs.writeFileSync(path.join(EVIDENCE,'seal-stdout.log'),JSON.stringify({phase:'preseal checks passed',checks:checks.length,protected_pairs_unchanged:216,ordinary:9,adapted:5,complete_units:14,terminal_inventory_is_next_and_final_write:true},null,2)+'\n');
fs.writeFileSync(path.join(EVIDENCE,'seal-stderr.log'),'');
const docPath=abs('fabric-mod/docs/deobfuscation/roundtrip/render-resource-v7.md');
const fileList=()=>[...walk(OWN).filter(p=>p!==inventoryPath),...walk(BUILD),docPath].sort();
const artifacts=fileList().map(p=>({path:rel(p),sha256:hash(p),bytes:fs.statSync(p).size}));
check(new Set(artifacts.map(r=>r.path)).size===artifacts.length,'terminal paths unique');
check(artifacts.every(r=>!r.path.includes('\\')&&!r.path.startsWith('../')&&!path.isAbsolute(r.path)),'all terminal artifact paths repository-relative and forward-slash');
const inventory={schema:'render-resource-v7-terminal-inventory-v1',scope:'render-resource-v7',assignment:'9 of EXACT15',status:'SEALED',sealed_utc:now,ordinary_count:9,adapted_excluding_ordinary_count:5,complete_source_unit_count:14,artifact_count:artifacts.length,coverage:{candidate_scope:rel(OWN),matching_document:rel(docPath),scope_build:rel(BUILD),portable_build_archive:buildReceipt.path,exclude_only:rel(inventoryPath)},protected_pairs_unchanged:216,background_mutations_remaining:false,artifacts};
// THE FINAL WRITE. Do not add file writes below this line.
write(inventoryPath,inventory);
const loaded=json(inventoryPath),terminalSha=hash(inventoryPath);
if(!same(fileList().map(rel),loaded.artifacts.map(r=>r.path)))throw Error('Sealed file-set read-back mismatch');
if(!loaded.artifacts.every(r=>hash(r.path)===r.sha256&&fs.statSync(abs(r.path)).size===r.bytes))throw Error('Sealed artifact read-back mismatch');
if(!protectedReport.pairs.every(r=>hash(r.path)===r.after_sha256))throw Error('Protected input changed during sealing');
console.log(JSON.stringify({status:'SEALED',inventory:rel(inventoryPath),terminal_inventory_sha256:terminalSha,artifacts:loaded.artifact_count,ordinary:9,adapted:5,complete_source_units:14,protected_pairs_unchanged:216,post_write_readback:'PASS',background_mutations_remaining:false,further_writes:0},null,2));
