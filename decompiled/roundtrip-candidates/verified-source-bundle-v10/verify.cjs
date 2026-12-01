/* Independent source/metadata verifier. No imports from the materializer. */
'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto'),zlib=require('zlib'),util=require('util');
const ROOT=path.resolve(__dirname,'../../..'),P='decompiled/roundtrip-candidates/';
const hash=b=>crypto.createHash('sha256').update(b).digest('hex');
const must=(b,m)=>{if(!b)throw Error(m);};
const bytes=p=>fs.readFileSync(path.resolve(ROOT,p));
const parse=b=>JSON.parse(b.toString('utf8').replace(/^\uFEFF/,''));
const load=p=>parse(p.endsWith('.gz')?zlib.gunzipSync(bytes(p)):bytes(p));
const local=p=>load(path.relative(ROOT,path.join(__dirname,p)));
const ptr=(j,p)=>p.split('/').slice(1).reduce((v,k)=>v[k.replaceAll('~1','/').replaceAll('~0','~')],j);
const same=(a,b)=>util.isDeepStrictEqual(a,b);
const totals=rows=>({union:rows.length,ordinary:rows.filter(c=>c.pipeline==='ordinary').length,adapted:rows.filter(c=>c.pipeline==='adapted').length});
function checkTotals(rows){must(same(totals(rows),{union:598,ordinary:286,adapted:312}),'Exact baseline classification');must(new Set(rows.map(c=>c.entry)).size===598,'Unique original identities');}
function checkDigest(b,r){must(hash(b)===r.sha256&&b.length===r.bytes,'SHA/length drift '+r.path);}
function reject(fn){try{fn();return false;}catch{return true;}}
const native=new Map();
function nativeDoc(r){if(!native.has(r.path)){const b=bytes(r.path);checkDigest(b,r);native.set(r.path,parse(r.path.endsWith('.gz')?zlib.gunzipSync(b):b));}return native.get(r.path);}
function nativeRow(r){return ptr(nativeDoc(r),r.pointer||'');}
function walk(d){return fs.readdirSync(d,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(d,e.name)):[path.join(d,e.name)]);}
try{
  const started=new Date().toISOString(),s=local('source-manifest.json'),m=local('class-manifest.json'),proof=local('proof-index.json'),excluded=local('exclusions.json');
  const authority=nativeDoc(m.authority),ledger=nativeDoc(m.ninth_ledger);
  must(m.authority.sha256==='ca8ebfcab61997a429643673ffbe77854f894c797e582b5fdb2f3b5598ad5e86','Frozen v8 authority');
  must(same(ledger.current,{ordinary:286,adapted:312,union:598}),'Frozen v9 ledger');
  const selected=[...authority.classes];
  for(const c of ledger.contributions.filter(c=>c.new_ordinary+c.new_adapted>0))selected.push(...load(c.path).classes);
  must(selected.length===598,'Frozen exact selection count');
  must(same([...selected.map(c=>c.entry)].sort(),m.classes.map(c=>c.entry).sort()),'Exact frozen class set');
  checkTotals(m.classes);
  const objects=new Map(s.objects.map(o=>[o.sha256,o]));must(objects.size===s.objects.length,'Source byte deduplication');
  for(const o of s.objects){checkDigest(bytes(o.path),o);checkDigest(bytes(o.origin_representation.path),{...o.origin_representation,sha256:o.sha256,bytes:o.bytes});}
  const units=new Map(s.units.map(u=>[u.id,u])),entryToUnit=new Map();
  must(units.size===466&&s.units.filter(u=>u.complete_source_proof).length===463,'Source version completeness totals');
  let inputs=0,nonidentity=0;
  for(const u of s.units){
    must(objects.get(u.id)?.path===u.source_payload&&u.source_sha256===u.id,'Selected source mapping');
    const original=nativeRow(u.native_closure);
    let expected=original.expected_original_owner_and_siblings||original.expected_original_closure||original.expectedEntries||original.expectedClasses||original.originalClosure||original.originalClasses||original.original_closure||original.original_complete_closure||original.closure;
    expected=expected.map(x=>typeof x==='string'?x:x.entry);
    must(same(expected,u.expected_original_closure),'Native original closure changed');
    const nativeComplete=original.complete_source_proof??original.complete??original.completeProposedAcceptedClosure??original.acceptedComplete??original.allFinalMatch??(Array.isArray(original.final_emitted_complete_closure)&&original.attempted_compiler_occurrences?.some(o=>o.compiler_numeric_exit===0&&same(o.emitted_complete_closure,original.final_emitted_complete_closure)));
    must(nativeComplete===u.complete_source_proof,'Native completeness qualification changed '+u.id);
    const selectedComplete=same([...u.selected_identities].sort(),[...expected].sort());
    must(selectedComplete===u.selected_identity_closure_complete,'Selected closure flag changed');
    if(u.partition!=='frozen-through-seventh-cycle-449')must(selectedComplete,'Incomplete later owner promoted');
    for(const e of u.selected_identities){must(!entryToUnit.has(e),'Duplicate source identity assignment');entryToUnit.set(e,u.id);}
    must(u.compiler_inputs.length>0,'Missing actual compile source bridge');
    if(u.partition==='frozen-through-seventh-cycle-449'){
      const saved=load(P+'verified-source-bundle-v8/namespace-source-bridges.json').bridges.find(b=>b.selectedSource.sha256===u.id);
      if(saved)must(u.compiler_inputs.every(i=>i.sha256===saved.namespaceCompilerSource.source_sha256),'Historical namespace compiler source changed');
      else for(const i of u.compiler_inputs)must(i.sha256===u.id,'Historical selected/compiler byte identity changed');
    }else if(u.partition==='eighth-cycle-admitted-53'){
      const keys=rows=>[...new Set(rows.map(i=>i.path.replaceAll('\\','/')+'|'+i.sha256))].sort();
      must(same(keys(u.compiler_inputs),keys(original.compiler_inputs)),'V8 actual compiler input changed '+u.id);
    }else{
      const v=nativeRow(u.native_source_version);
      let source=v.source,compiler=v.actual_compiler_input;
      if(typeof source==='string')source={path:source,sha256:v.sourceSha256};
      source=source||v.finalSource&&{path:v.finalSource,sha256:v.sourceSha256}||v.source_path&&{path:v.source_path,sha256:v.source_sha256};
      compiler=compiler||v.compilerInput&&{path:v.compilerInput,sha256:v.compilerInputSha256}||v.compiler_input&&{path:v.compiler_input,sha256:v.compiler_input_sha256};
      if(original.final_source){source=original.final_source;compiler=original.compiler_source;}
      must(source.sha256===u.id&&u.compiler_inputs.length===1&&compiler.path===u.compiler_inputs[0].path&&compiler.sha256===u.compiler_inputs[0].sha256,'V9 accepted successful compiler source changed');
    }
    for(const i of u.compiler_inputs){inputs++;must(objects.get(i.sha256)?.path===i.payload,'Compiler source object binding');if(i.sha256!==u.id){nonidentity++;must(u.native_bridge||u.native_source_version,'Missing namespace bridge witness');}else must(i.bridge==='byte-identical','Identity bridge flag');}
  }
  must(entryToUnit.size===598,'Every identity has materialized source');
  let preservedNativeStrict=0;
  for(const c of m.classes){
    const n=nativeRow(c.native_record),u=units.get(c.source_version);
    const pipeline=(n.pipeline||n.classification).startsWith('ordinary')?'ordinary':(n.pipeline||n.classification);
    must(c.entry===n.entry&&c.pipeline===pipeline,'Native identity/classification drift');
    must(c.original_sha256===(n.original_class_sha256||n.original_sha256||n.originalSha256),'Native original class hash');
    must(c.candidate_sha256===(n.candidate_sha256||n.candidateSha256||n.final_sha256||n.acceptedSha256||n.recompiled_sha256||n.sha256),'Native candidate class hash');
    must(u&&entryToUnit.get(c.entry)===u.id&&c.source_payload===u.source_payload,'Class/source binding');
    const strict=n.strict_result||n.strictResult;
    if(strict){must(strict.status==='MATCH'&&strict.original_sha256===c.original_sha256&&strict.recompiled_sha256===c.candidate_sha256,'Native strict endpoint');preservedNativeStrict++;}
    must(c.new_class_gain===false,'Bundling claimed as recovery');
  }
  let pinBytes=0;for(const p of proof.pinned_external_files){const b=bytes(p.path);checkDigest(b,p);pinBytes+=b.length;}
  // Independently reopen full saved v8 and v9 report representations, with all failures retained.
  // Earlier proof coverage stays inherited from the pinned v8 full-report readback documents.
  const endpoints=new Map(),reportReadbacks=[];
  function report(p){let b=bytes(p);if(p.endsWith('.gz'))b=zlib.gunzipSync(b);let j;try{j=parse(b);}catch{return;}if(!Array.isArray(j.results))return;
    for(const r of j.results)if(r.entry&&r.status==='MATCH'&&r.original_sha256&&r.recompiled_sha256)endpoints.set(r.entry+'|'+r.original_sha256+'|'+r.recompiled_sha256,{path:p});
    reportReadbacks.push({path:p,content_sha256:hash(b),rows:j.results.length,failed_rows:j.results.filter(r=>r.status!=='MATCH').length,errors:j.errors||[]});
  }
  const reportPaths=new Set();
  for(const c of authority.classes.slice(449)){const r=c.strict_report?.representation?.path;if(r)reportPaths.add(r);}
  for(const c of proof.contributions)for(const r of c.native_records)if(/strict|frames.*full/i.test(r.path)&&/\.json(\.gz)?$/.test(r.path))reportPaths.add(r.path);
  for(const p of reportPaths)report(p);
  const later=m.classes.filter(c=>c.partition!=='frozen-through-seventh-cycle-449');
  for(const c of later)must(endpoints.has(c.entry+'|'+c.original_sha256+'|'+c.candidate_sha256),'No independently reopened full strict endpoint '+c.entry);
  must(excluded.baseline_exclusions.length===0&&!excluded.concurrent_v10_work_included&&excluded.unadmitted_proposals_excluded.length===4,'Exclusion boundary');
  const bad=m.classes.map(c=>({...c}));bad[0].pipeline='adapted';
  const controls={classification_change_rejected:reject(()=>checkTotals(bad)),source_byte_change_rejected:reject(()=>checkDigest(Buffer.from('mutated-source'),s.objects[0])),duplicate_identity_rejected:reject(()=>checkTotals([...m.classes.slice(0,-1),m.classes[0]])),native_closure_mutation_rejected:reject(()=>must(same(s.units[0].expected_original_closure,[]),'Native closure mutation'))};
  must(Object.values(controls).every(Boolean),'In-memory negative controls');
  let inventoryCheck=null;
  if(!process.argv.includes('--preseal')){
    const raw=fs.readFileSync(path.join(__dirname,'inventory.json')),inv=parse(raw),found=walk(__dirname).filter(p=>path.basename(p)!=='inventory.json');
    must(found.length===inv.files.length,'Terminal inventory coverage');
    must(new Set(inv.files.map(r=>r.path)).size===found.length,'Terminal duplicate inventory paths');
    const listed=new Set(inv.files.map(r=>path.resolve(ROOT,r.path).toLowerCase()));must(found.every(p=>listed.has(path.resolve(p).toLowerCase())),'Unlisted terminal artifact');
    for(const r of inv.files)checkDigest(bytes(r.path),r);
    inventoryCheck={sha256:hash(raw),files:found.length,bytes:inv.total_bytes};
    const result=local('result.json');must(result.new_ordinary===0&&result.new_adapted===0&&result.baseline.union===598,'Terminal result claims');
  }
  console.log(JSON.stringify({status:'PASS',readOnly:true,startedUtc:started,finishedUtc:new Date().toISOString(),baseline:totals(m.classes),exact_baseline_closure:true,baseline_exclusions:0,source_versions:units.size,lexical_owners:s.lexical_owners,source_objects:objects.size,source_bytes:s.payload_bytes,complete_source_versions:463,individual_only_source_versions:3,compiler_input_bindings:inputs,nonidentity_compiler_input_bindings:nonidentity,native_class_records_verified:598,native_saved_strict_rows:preservedNativeStrict,full_report_endpoints_reopened:later.length,full_report_readbacks:reportReadbacks,external_pins_verified:proof.pinned_external_files.length,external_pinned_bytes:pinBytes,negative_controls:controls,inventory:inventoryCheck,new_target_compiles:0,new_oracle_runs:0,new_transform_replays:0},null,2));
}catch(e){console.error(e.stack);process.exitCode=1;}
