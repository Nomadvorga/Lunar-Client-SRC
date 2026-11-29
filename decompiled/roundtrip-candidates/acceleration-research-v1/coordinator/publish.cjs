'use strict';
// Publish already-completed research and saved examples. Never runs client tools.
const fs=require('node:fs'), path=require('node:path'), crypto=require('node:crypto');
const {parse}=require('../../../../fabric-mod/tools/deobfuscation/acceleration/strict-json.cjs');
const ROOT='decompiled/roundtrip-candidates/acceleration-research-v1';
const TOOLS='fabric-mod/tools/deobfuscation/acceleration';
const DOC='fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md';
const EX=ROOT+'/coordinator/examples';
const BUILD='fabric-mod/build/deobfuscation/acceleration';
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const check=(v,m)=>{if(!v)throw Error(m);};
const json=p=>parse(fs.readFileSync(p));
const safe=p=>typeof p==='string'&&!/[\\:]/.test(p)&&!p.startsWith('/')&&!p.split('/').some(s=>!s||s==='.'||s==='..');
const walk=p=>fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>{const f=p+'/'+e.name;check(!e.isSymbolicLink(),'Symbolic link in publication');return e.isDirectory()?walk(f):[f];});
check(!fs.existsSync(ROOT+'/inventory.json')&&!fs.existsSync(EX),'Publication already exists; inspect before any recovery');
const staged=new Map(),guards=new Map(),aliases=[];
function add(p,b){check(safe(p)&&p.startsWith(ROOT+'/')&&!fs.existsSync(p)&&!staged.has(p),'Unsafe or existing publication target: '+p);check(Buffer.isBuffer(b)&&b.length<=128*1024*1024,'Publication byte bound');staged.set(p,b);}
function metadata(p,v){add(p,Buffer.from(JSON.stringify(v,null,2)+'\n'));}
function source(p,expected){check(safe(p),'Unsafe source path');const b=fs.readFileSync(p);check(b.length<=128*1024*1024&&(!expected||sha(b)===expected),'Source bytes differ: '+p);const hash=sha(b);check(!guards.has(p)||guards.get(p)===hash,'Conflicting source binding');guards.set(p,hash);return b;}
function copy(p,q,expected){const b=source(p,expected);add(q,b);aliases.push({source:p,published:q,sha256:sha(b),bytes:b.length});return b;}
const launch=json(ROOT+'/launch-receipt.json');
check(launch.session_count===15&&launch.agents.length===15&&new Set(launch.agents.map(a=>a.session_id)).size===15&&new Set(launch.agents.map(a=>a.scope)).size===15,'Actual fifteen-session receipt');
const handoffs=launch.agents.map((a,i)=>{
  check(a.number===i+1&&/^\d\d-[a-z-]+$/.test(a.scope),'Canonical scope/order');
  const dir=ROOT+'/'+a.scope, result=dir+'/result.json', narrative=dir+'/RESULT.md';
  const r=source(result), n=source(narrative);parse(r);
  return {...a,status:'SEALED_RESEARCH_HANDOFF',result:{path:result,sha256:sha(r),bytes:r.length},narrative:{path:narrative,sha256:sha(n),bytes:n.length},coordinator_replayed_agent_tests:false};
});
const tests=json(ROOT+'/coordinator/integration-tests-02.json');
check(tests.numeric_exit===0&&tests.spawn_error===null,'Successful coordinator test receipt');
const tap=source(ROOT+'/coordinator/integration-tests-02.tap',tests.stdout_sha256).toString('utf8');
source(ROOT+'/coordinator/integration-tests-02.stderr.txt',tests.stderr_sha256);
check(/^# tests 66\r?$/m.test(tap)&&/^# pass 66\r?$/m.test(tap)&&/^# fail 0\r?$/m.test(tap),'Actual sixty-six test outcomes');
const first=json(ROOT+'/coordinator/integration-tests.json');
check(first.numeric_exit===1,'First failed assertion receipt retained');
source(ROOT+'/coordinator/integration-tests.tap',first.stdout_sha256);
source(ROOT+'/coordinator/integration-tests.stderr.txt',first.stderr_sha256);
const manifestPath=BUILD+'/events-v8-input-01/manifest.json';
const manifest=json(manifestPath), planPath=BUILD+'/events-v8-plan-03/plan.json', plan=json(planPath), receipt=json(BUILD+'/events-v8-plan-03/receipt.json');
check(plan.execution.new_accepted_classes===0&&plan.execution.compiler_invocations===0&&plan.execution.oracle_invocations===0&&plan.execution.target_classes_loaded_or_executed===false,'Metadata-only planner execution');
check(plan.proposal.dispatchable===false&&plan.proposal.dispatch_source_units===0&&plan.proposal.dispatch_class_entries===0&&plan.previous_subset_audit.dangling_edges.length===1,'Non-dispatchable observed dependency example');
check(plan.observations.source_units===41&&plan.observations.selected_classes===55&&plan.observations.strict_counts.MATCH===49&&plan.observations.strict_counts.MISMATCH===6&&plan.proposal.source_units===34&&plan.proposal.class_entries===35,'Saved example dimensions');
copy(planPath,EX+'/plan.json',receipt.plan_sha256);
copy(BUILD+'/events-v8-plan-03/receipt.json',EX+'/plan-receipt.json');
copy(manifestPath,EX+'/original-plan-manifest.json',receipt.manifest_sha256);
check(plan.provenance.manifest.sha256===receipt.manifest_sha256,'Plan manifest provenance');
const portable={...manifest,label:manifest.label+'; published byte aliases',evidence:{}};
for(const [role,pin] of Object.entries(manifest.evidence)){
  check(/^[a-z_]+$/.test(role),'Input role');
  const destination=EX+'/input-bytes/'+role+'.json';
  copy(pin.path,destination,pin.sha256);portable.evidence[role]={...pin,path:destination};
  check(plan.provenance.inputs.some(r=>r.path===pin.path&&r.sha256===pin.sha256),'Input missing from saved planner provenance');
}
metadata(EX+'/portable-plan-manifest.json',portable);
const plannerPin=plan.provenance.planner;
check(sha(source(TOOLS+'/plan.cjs'))===plannerPin.sha256&&sha(source(TOOLS+'/strict-json.cjs'))===plannerPin.strict_json_sha256,'Published planner version differs from measured example');
const orderPath=BUILD+'/events-order-source-01/source-order-audit.json', order=json(orderPath);
check(order.status==='UNCOMPILED_SOURCE_HYPOTHESES'&&order.source_count===5&&order.sources.length===5&&order.compiler_invocations===0&&order.oracle_invocations===0&&order.new_accepted_classes===0,'Uncompiled source hypotheses only');
copy(orderPath,EX+'/source-order-audit.json');
copy(BUILD+'/events-order-input-01/manifest.json',EX+'/original-order-manifest.json');
const orderSources=[];let blocks=0;
for(const row of order.sources){
  check(safe(row.owner)&&row.compiled===false&&row.strict_compared===false&&row.accepted===false&&row.exact_block_multiset_preserved===true&&row.external_bytes_preserved===true,'Source hypothesis qualification');
  const before=source(row.input_path,row.input_sha256), after=source(BUILD+'/events-order-source-01/sources/'+row.owner+'.java',row.output_sha256);
  check(before.length===after.length&&before.length===row.bytes&&row.members.length===row.old_order.length&&row.new_order.length===row.old_order.length,'Source block membership/length');
  const input=[...row.members].sort((a,b)=>a.input_start-b.input_start), output=[...row.members].sort((a,b)=>a.output_start-b.output_start);
  check(JSON.stringify(input.map(m=>m.name))===JSON.stringify(row.old_order)&&JSON.stringify(output.map(m=>m.name))===JSON.stringify(row.new_order),'Lexical source orders');
  for(const m of row.members){
    check([m.input_start,m.input_end,m.output_start,m.output_end].every(Number.isSafeInteger)&&m.input_start>=0&&m.output_start>=0&&m.input_end<=before.length&&m.output_end<=after.length&&m.input_start<m.input_end&&m.output_start<m.output_end,'Source span bounds');
    const a=before.subarray(m.input_start,m.input_end),b=after.subarray(m.output_start,m.output_end);
    check(sha(a)===m.sha256&&a.equals(b),'Exact complete source block bytes');blocks++;
  }
  const originalOutside=[before.subarray(0,input[0].input_start),...input.slice(1).map((m,i)=>before.subarray(input[i].input_end,m.input_start)),before.subarray(input.at(-1).input_end)];
  const proposedOutside=[after.subarray(0,output[0].output_start),...output.slice(1).map((m,i)=>after.subarray(output[i].output_end,m.output_start)),after.subarray(output.at(-1).output_end)];
  check(originalOutside.length===proposedOutside.length&&originalOutside.every((b,i)=>b.equals(proposedOutside[i])),'Preserved prefix, gaps and suffix');
  check(sha(originalOutside[0])===row.prefix_sha256&&sha(originalOutside.at(-1))===row.suffix_sha256&&JSON.stringify(originalOutside.slice(1,-1).map(sha))===JSON.stringify(row.gap_sha256),'Native outside-byte audit binding');
  const beforePath=EX+'/order-before/'+row.owner+'.java', afterPath=EX+'/order-after/'+row.owner+'.java';
  copy(row.input_path,beforePath,row.input_sha256);copy(BUILD+'/events-order-source-01/sources/'+row.owner+'.java',afterPath,row.output_sha256);
  orderSources.push({owner:row.owner,before:beforePath,after:afterPath,input_sha256:row.input_sha256,output_sha256:row.output_sha256,complete_block_count:row.members.length,compiled:false,accepted:false});
}
check(blocks===12,'Twelve complete source blocks');
check(sha(source('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'))==='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991','Frozen oracle source changed');
metadata(EX+'/published-byte-aliases.json',{schema:'source-recovery-acceleration-published-byte-aliases-v1',aliases,portable_plan_manifest:EX+'/portable-plan-manifest.json',order_sources:orderSources,order_sources_remain_uncompiled:true,old_workflows_replayed:false});
const result={schema:'source-recovery-acceleration-delivery-v1',date:'2026-11-30',status:'FIFTEEN_RESEARCH_HANDOFFS_AND_COORDINATOR_IMPLEMENTATION_SAVED',research_sessions:15,research_handoffs:handoffs,coordinator_tests:{tests:66,passed:66,failed:0,receipt:ROOT+'/coordinator/integration-tests-02.json',first_failed_assertion_preserved:true,agent_test_totals_not_summed:true},saved_planner_example:{path:EX+'/plan.json',source_units:41,class_entries:55,observed_matching_rows:49,observed_mismatching_rows:6,observed_subset_source_units:34,observed_subset_class_entries:35,old_subset_dangling_edges:1,dispatchable:false,newly_accepted_classes:0},source_hypotheses:{source_versions:5,complete_blocks:12,compiled:false,strict_compared:false,newly_accepted_classes:0,audit:EX+'/source-order-audit.json'},class_confirmation_at_launch:{ordinary:254,adapted_excluding_ordinary:199,union:453,original_class_inventory:17432,whole_client_readiness:'UNKNOWN',historical_54_complete_46_remaining_estimate:'WITHDRAWN'},production_cache_installed:false,extended_oracle_installed:false,client_compiler_oracle_transformations_executed_for_this_delivery:0,newly_accepted_client_classes:0,speedup_factor_measured:false,comparison_policy:'resolved-class-structure-v1',original_source_text_identity_proven:false,main_development_failures_retained:['Initial native scope constant mismatch stopped before plan output','Initial CLI flags differed from the positional CLI and stopped before plan output','First combined test run used an incorrect expected diagnostic label; actual exit 1 and TAP retained, assertion corrected, 66 tests then passed'],qualification:'Research prototypes and metadata observations do not grant class or whole-source admission. Fresh complete compiler and strict gates remain required.'};
metadata(ROOT+'/result.json',result);
add(ROOT+'/RESULT.md',Buffer.from('# Source recovery acceleration delivery — 2026-11-30\n\nAll fifteen requested research sessions completed. Their reports, prototypes and\nrecorded test outcomes are preserved separately. The coordinator implemented\na pinned saved-evidence classifier, dependency planner, strict JSON reader and\nguarded declaration-order source writer. Its new integration suite passed\n66 tests; the first failed assertion and correction are retained.\n\nThe saved event example exposes one omitted-superclass dependency. Its observed\n34-owner, 35-class upper bound is not dispatchable because source and ABI\ncoverage remain incomplete. Five new source-order hypotheses preserve twelve\ncomplete source blocks and surrounding bytes; none has been compiled.\n\nNo new client classes were accepted. Production caches, a complete dependency\ncollector and separately versioned oracle extensions remain research work.\nNo recovery-throughput speedup or whole-client readiness percentage is claimed.\nThe historical 54% complete / 46% remaining estimates are withdrawn; the\nindependently committed class confirmation at launch is 453 of 17,432.\n\nSee `result.json`, `inventory.json`, coordinator test receipts, published byte\naliases and `fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md`.\n'));
for(const [p,h]of guards)check(sha(fs.readFileSync(p))===h,'Input changed before publication: '+p);
for(const [p,b]of staged){fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,b,{flag:'wx'});check(fs.readFileSync(p).equals(b),'Published byte readback: '+p);}
const files=[...walk(ROOT),...walk(TOOLS),DOC,'README.md'].sort();
check(new Set(files.map(p=>p.toLowerCase())).size===files.length,'Case-aliased publication artifact');
check(files.every(p=>! /\.(?:class|jar|dll|exe|pyc)$/i.test(p)),'Unexpected executable or generated class artifact');
const rows=files.map(p=>{const b=fs.readFileSync(p);return {path:p,sha256:sha(b),bytes:b.length};});
const inventory={schema:'source-recovery-acceleration-terminal-inventory-v1',scope:ROOT,date:'2026-11-30',file_count:rows.length,bytes_excluding_inventory:rows.reduce((n,r)=>n+r.bytes,0),excludes_only:ROOT+'/inventory.json',includes_new_tools_documentation_root_readme:true,all_fifteen_research_handoffs_sealed:true,new_client_matches:0,files:rows};
const inventoryText=JSON.stringify(inventory,null,2)+'\n';
fs.writeFileSync(ROOT+'/inventory.json',inventoryText,{flag:'wx'});
check(fs.readFileSync(ROOT+'/inventory.json','utf8')===inventoryText,'Terminal inventory readback');
console.log(JSON.stringify({status:result.status,research_sessions:15,coordinator_tests_passed:66,published_artifacts:rows.length,artifact_bytes:inventory.bytes_excluding_inventory,source_hypotheses:5,complete_source_blocks:blocks,new_client_matches:0,inventory_sha256:sha(Buffer.from(inventoryText))}));
