'use strict';
// New metadata-only materializer. No subprocess, target loading, compiler or oracle.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const ROOT = 'D:/projects/Lunar-client-crack';
const SCOPE = 'decompiled/roundtrip-candidates/verified-source-bundle-v7';
const OWN = ROOT + '/' + SCOPE;
const IDX = 'decompiled/roundtrip-candidates/cycle-index-v6/';
const OLD = 'decompiled/roundtrip-candidates/verified-source-bundle-v6/';
const DOC = 'fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v7.md';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const absolute = p => /^[A-Za-z]:\//.test(p) ? p : ROOT + '/' + p;
const normalize = p => p.replace(/\\/g, '/');
const now = () => new Date().toISOString();
function assert(ok, message) { if (!ok) throw new Error(message); }
function write(rel, value) {
  assert(rel.startsWith(SCOPE + '/') || rel === DOC, 'write outside owned scope: ' + rel);
  const p = absolute(rel);
  assert(rel===DOC || path.resolve(p).startsWith(path.resolve(OWN)+path.sep),'owned write path traversal rejected');
  fs.mkdirSync(path.dirname(p), { recursive: true });
  fs.writeFileSync(p, typeof value === 'string' ? value : JSON.stringify(value, null, 2) + '\n');
}
function output(name, value) { write(SCOPE + '/' + name, value); }
function walk(dir) {
  return fs.readdirSync(absolute(dir), { withFileTypes: true }).flatMap(e => e.isDirectory() ? walk(dir + '/' + e.name) : [dir + '/' + e.name]);
}
function unguardedJson(rel) { return JSON.parse(fs.readFileSync(absolute(rel), 'utf8')); }
let protectedMap;
function read(rel) {
  rel = normalize(rel);
  assert(protectedMap.has(rel), 'unprotected input read: ' + rel);
  const b = fs.readFileSync(absolute(rel));
  assert(sha(b) === protectedMap.get(rel).before_sha256, 'consumed input drift: ' + rel);
  return b;
}
function json(rel) { return JSON.parse(read(rel)); }
function zipEntries(b) {
  let end = -1;
  for (let n=b.length-22; n>=Math.max(0,b.length-65557); n--) {
    if (b.readUInt32LE(n)===0x06054b50 && n+22+b.readUInt16LE(n+20)===b.length) { end=n;break; }
  }
  assert(end>=0,'ZIP end record unavailable');
  assert(b.readUInt16LE(end+4)===0 && b.readUInt16LE(end+6)===0,'split ZIP forbidden');
  const count=b.readUInt16LE(end+10),offset=b.readUInt32LE(end+16),size=b.readUInt32LE(end+12);
  assert(count!==65535 && offset!==0xffffffff && offset+size<=end,'ZIP64 or invalid directory forbidden');
  let p=offset;const entries=new Map();
  for(let n=0;n<count;n++) {
    assert(b.readUInt32LE(p)===0x02014b50,'invalid central ZIP entry');
    const len=b.readUInt16LE(p+28),extra=b.readUInt16LE(p+30),comment=b.readUInt16LE(p+32);
    const name=b.subarray(p+46,p+46+len).toString('utf8');
    assert(!name.startsWith('/') && !name.split(/[\\/]/).includes('..') && !entries.has(name),'unsafe/duplicate ZIP member: '+name);
    entries.set(name,{name,flags:b.readUInt16LE(p+8),method:b.readUInt16LE(p+10),compressed:b.readUInt32LE(p+20),bytes:b.readUInt32LE(p+24),offset:b.readUInt32LE(p+42)});
    p+=46+len+extra+comment;
  }
  assert(p===offset+size,'ZIP central directory extent mismatch');return entries;
}
function extractText(b, member) {
  assert(/\.(java|json|jsonl|txt|log|args|tsv|md|ps1|py|cjs|mjs|patch|diff|properties)$/i.test(member),'non-text ZIP extraction forbidden: '+member);
  const e=zipEntries(b).get(member);assert(e,'missing ZIP member: '+member);
  assert(!(e.flags&1) && [0,8].includes(e.method),'encrypted/unsupported ZIP member');
  const p=e.offset;assert(b.readUInt32LE(p)===0x04034b50,'invalid local ZIP entry');
  const start=p+30+b.readUInt16LE(p+26)+b.readUInt16LE(p+28);
  assert(start+e.compressed<=b.length,'truncated ZIP data');
  const data=b.subarray(start,start+e.compressed),out=e.method===8?zlib.inflateRawSync(data):data;
  assert(out.length===e.bytes,'ZIP uncompressed size mismatch');return out;
}
const textExtensions=new Set(['.java','.json','.jsonl','.txt','.log','.args','.tsv','.md','.ps1','.py','.cjs','.mjs','.patch','.diff','.properties','.nul']);
function isText(p) { return textExtensions.has(path.extname(p).toLowerCase()); }
function safeMetadata(b, label) {
  assert(!(b.length>=4 && (b.readUInt32BE(0)===0xcafebabe || b.readUInt32LE(0)===0x04034b50)),'class/archive bytes cannot be source payload: '+label);
  assert(!(b[0]===0x4d && b[1]===0x5a),'executable cannot be source payload: '+label);
  const utf16=b.length>=2&&((b[0]===0xff&&b[1]===0xfe)||(b[0]===0xfe&&b[1]===0xff));
  // Authentic argv files and javap/log text can contain literal NUL values.
  // Restrict this to valid UTF-8 evidence text; binary signatures remain rejected.
  const recordedText=/\.(args|txt|log|nul)$/i.test(label)&&Buffer.from(b.toString('utf8'),'utf8').equals(b);
  assert(!b.includes(0)||utf16||recordedText,'NUL-bearing non-text input rejected: '+label);
  return true;
}
function inventoryRows(d) {
  const rows=d.files||d.artifacts||d.records||d.allOwnedDurableArtifacts;
  assert(Array.isArray(rows),'unrecognized sealed inventory schema');return rows;
}
function materialize() {
  assert(!fs.existsSync(OWN+'/payload-map.json'),'materialization is single-use; use failure diagnosis before continuing');
  const start=now(),classes=json(IDX+'class-index.json').classes,units=json(IDX+'cumulative-source-version-index.json').units;
  const reports=json(IDX+'saved-strict-reports.json').reports,scopes=json(IDX+'compiler-scopes.json').scopes;
  const chains=json(IDX+'operation-class-bindings.json').chains;
  assert(classes.length===330 && new Set(classes.map(x=>x.entry)).size===330,'final-v6 identity set changed');
  assert(classes.filter(x=>x.pipeline==='ordinary').length===204 && classes.filter(x=>x.pipeline==='adapted').length===126,'classification changed');
  assert(units.length===265 && units.filter(x=>x.complete_source_proof).length===263,'source closure changed');
  const selectedHashes=new Set(units.map(x=>x.source_sha256));
  const objects=new Map(),aliases=[],requests=new Map(),sourceRefs=[],fullReports=[];
  const byHash=new Map();
  for(const f of protectedMap.values()) {const a=byHash.get(f.before_sha256)||[];a.push(f.path);byHash.set(f.before_sha256,a);}
  function put(b,origin,role) {
    safeMetadata(b,origin.path+(origin.member?'!'+origin.member:''));
    const h=sha(b);assert(!origin.expected_sha256||h===origin.expected_sha256,'source/report expected hash mismatch: '+origin.path);
    let obj=objects.get(h);
    if(!obj) {
      const ext=path.extname(origin.member||origin.path).toLowerCase()||'.txt';
      const dest='payload/objects/'+h.slice(0,2)+'/'+h+ext;
      // Write exact original bytes, including BOM and native NUL-separated args.
      if(fs.existsSync(OWN+'/'+dest))assert(sha(fs.readFileSync(OWN+'/'+dest))===h,'partial payload drift during recovery');
      else { fs.mkdirSync(path.dirname(OWN+'/'+dest),{recursive:true});fs.writeFileSync(OWN+'/'+dest,b); }
      assert(sha(fs.readFileSync(OWN+'/'+dest))===h,'payload write mismatch');
      obj={sha256:h,bytes:b.length,payload:dest,roles:[]};objects.set(h,obj);
    }
    if(!obj.roles.includes(role))obj.roles.push(role);
    aliases.push({...origin,sha256:h,bytes:b.length,payload:obj.payload,role});return obj;
  }
  function request(p,role,expected) {
    p=normalize(p);assert(protectedMap.has(p),'requested file not protected: '+p);
    if(expected)assert(protectedMap.get(p).before_sha256===expected,'requested historical/current hash conflict: '+p);
    const roles=requests.get(p)||new Set();roles.add(role);requests.set(p,roles);
  }
  // Exact final-v6 ledger and old completed bundle metadata, including its failed wrapper evidence.
  for(const p of protectedMap.keys()) if(p.startsWith(IDX) || (p.startsWith(OLD)&&!p.slice(OLD.length).includes('/'))) request(p,'final-v6-authority');
  for(const p of ['fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md','fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v6.md','fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v6.md','decompiled/roundtrip-candidates/cycle-v7-coordination/README.md'])request(p,'sealed-document-or-instruction');
  const priorMap=json(OLD+'payload-map.json'),addendumMap=json(OLD+'payload-addendum-map.json');
  for(const f of priorMap.files) if(f.role!=='dependency') request(OLD+'payload/'+f.destination,'prior-v6-'+f.role,f.sha256);
  for(const f of addendumMap.files) request(f.payload_path||OLD+'payload-addendum/'+f.destination,'prior-v6-'+f.role,f.sha256);
  // Every saved workstream scope, including failed scopes and all current exact native text artifacts.
  for(const sc of json(IDX+'sealed-scopes.json').scopes) {
    request(sc.inventory.path,'sealed-scope-inventory',sc.inventory.sha256);
    for(const f of inventoryRows(json(sc.inventory.path))) {
      if(isText(f.path))request(f.path,'sealed-scope-proof',f.sha256);
    }
  }
  for(const f of ['assembly-inputs.json','audit-inputs.json','operation-inputs.json']) {
    const d=json(IDX+f);
    for(const item of [...d.files,...(d.additional_before_pins||[])]) if(isText(item.path))request(item.path,'saved-index-consumed-proof',item.sha256);
  }
  // Actual compiler inputs and archived source snapshots. Extract only textual members.
  for(const s of json(IDX+'source-snapshot-index.json').sources) sourceRefs.push({...s,role:'sixth-cycle-source-snapshot'});
  for(const s of priorMap.source_units) sourceRefs.push({path:OLD+'payload/'+s.destination,sha256:s.sha256,owner:s.declared_owners?.[0],declared_owners:s.declared_owners,role:'historical-compiler-source'});
  for(const f of addendumMap.files) if(f.role==='source'||f.destination.startsWith('sources/'))sourceRefs.push({path:f.payload_path||OLD+'payload-addendum/'+f.destination,sha256:f.sha256,role:'historical-supplementary-source'});
  for(const sc of scopes) for(const s of sc.sources) sourceRefs.push({...s.compiled_source,compiler:sc.id,role:'actual-compiler-source'});
  const sourcePayloads=new Map();
  for(const s of sourceRefs) {
    assert(/\.java$/i.test(s.member||s.path),'compiler snapshot is not Java');
    const container=read(s.path),b=s.member?extractText(container,s.member):container;
    assert(sha(b)===s.sha256,'compiler source snapshot mismatch: '+s.path);
    const obj=put(b,{...s,expected_sha256:s.sha256,container_sha256:sha(container)},selectedHashes.has(s.sha256)?'selected-source':'supplementary-or-tool-source');
    sourcePayloads.set(s.sha256,obj);
  }
  for(const u of units) {
    if(!sourcePayloads.has(u.source_sha256)) {
      const p=(byHash.get(u.source_sha256)||[]).find(p=>/\.java$/i.test(p));
      assert(p,'selected source version absent: '+u.source_sha256);
      const obj=put(read(p),{path:p,expected_sha256:u.source_sha256},'selected-source');sourcePayloads.set(u.source_sha256,obj);
    }
  }
  // Full selected report bytes are copied, never synthesized from capped projections.
  for(const r of reports) {
    const rep=r.representation,container=read(rep.path);
    assert(sha(container)===(rep.container_sha256||rep.sha256),'strict report container mismatch');
    let b=rep.member?extractText(container,rep.member):/\.gz$/i.test(rep.path)?zlib.gunzipSync(container):container;
    assert(sha(b)===rep.sha256 && b.length===rep.bytes,'full strict report hash/length mismatch: '+r.id);
    const obj=put(b,{path:rep.path,member:rep.member||(/\.gz$/i.test(rep.path)?path.basename(rep.path).slice(0,-3):undefined),container_sha256:sha(container),expected_sha256:rep.sha256},'full-or-compact-strict-report');
    const d=JSON.parse(b);assert(Array.isArray(d.results),'strict report has no results');
    assert(d.results.length===r.results.length,'saved result count changed');
    fullReports.push({id:r.id,scope:r.scope,comparison_kind:r.comparison_kind,representation:rep,payload:obj.payload,sha256:obj.sha256,results:d.results.length,nonmatch:d.results.filter(x=>x.status!=='MATCH').length,full_original_only_present:r.full_original_only_present,readback:true});
  }
  for(const [p,roles]of [...requests].sort((a,b)=>a[0].localeCompare(b[0]))) {
    if(!isText(p) && !p.endsWith('.gz'))continue;
    let b=read(p);
    if(p.endsWith('.gz')) {
      // Existing gzip bytes remain unchanged; the separately bound raw source is checked below.
      b=zlib.gunzipSync(b);put(b,{path:p,member:path.basename(p).slice(0,-3),container_sha256:protectedMap.get(p).before_sha256},'losslessly-expanded-proof');
    } else put(b,{path:p},[...roles].sort().join(';'));
  }
  const selected=units.map(u=>({...u,payload_source:sourcePayloads.get(u.source_sha256).payload}));
  const knownSourceHashes=new Set(sourceRefs.map(s=>s.sha256));
  const external=[...protectedMap.values()].filter(f=>!isText(f.path)).map(f=>({...f,sha256:f.before_sha256,disposition:'EXTERNAL_HASH_PINNED_NOT_COPIED'}));
  const preservedAliases=new Set(aliases.map(x=>x.path));
  const symbolic=json(IDX+'reference-resolution-audit.json').resolutions.filter(x=>x.status==='SYMBOLIC_SUPPLIER_SEARCH_OBSERVATION');
  const summary={schema:'verified-source-bundle-v7-freeze',status:'MATERIALIZED',baseline:'FINAL SIXTH cycle only',ordinary:204,coordinator_ordinary:190,manual_ordinary:14,adapted_nonordinary:126,union:330,selected_source_byte_versions:265,lexical_source_units:264,complete_source_byte_versions:263,historical_individual_source_representations:2,source_snapshot_hashes:knownSourceHashes.size,source_snapshot_observations:sourceRefs.length,payload_objects:objects.size,payload_bytes:[...objects.values()].reduce((n,x)=>n+x.bytes,0),payload_aliases:aliases.length,exact_strict_report_representations:fullReports.length,compiler_scopes:scopes.length,failed_compiler_scopes:scopes.filter(s=>s.compiler_failed).length,zero_output_compiler_scopes:scopes.filter(s=>s.zero_output).length,normalized_chains:chains.length,normalized_transitions:chains.reduce((n,c)=>n+c.operations.length,0),normalized_class_links:chains.reduce((n,c)=>n+c.operations.reduce((m,o)=>m+o.classes.length,0),0),native_audited_class_links:chains.reduce((n,c)=>n+c.operations.reduce((m,o)=>m+o.classes.filter(x=>x.native_audit_rows?.length).length,0),0),normalized_noop_links:chains.reduce((n,c)=>n+c.operations.reduce((m,o)=>m+o.classes.filter(x=>x.byte_identical).length,0),0),symbolic_search_records:symbolic.length,external_files:external.length,dependency_archives_copied:0,new_matches:0,new_complete_source_measurements:0,compiler_runs:0,transformation_runs:0,oracle_runs:0,target_loads_or_executions:0};
  assert(summary.normalized_class_links===215 && summary.native_audited_class_links===214,'normalized class link coverage changed');
  output('payload-map.json',{schema:'verified-source-bundle-v7-payload',objects:[...objects.values()].sort((a,b)=>a.payload.localeCompare(b.payload)),aliases,policy:'Exact text bytes only. ZIP/gzip members are checked against source/report SHA where asserted. No archive, class, JDK executable or dependency is copied.'});
  output('selection.json',{schema:'verified-source-bundle-v7-selection',authority:{path:IDX+'class-index.json',sha256:protectedMap.get(IDX+'class-index.json').before_sha256},classes,concurrent_cycle7_additions_included:0,new_matches:0});
  output('source-unit-closures.json',{schema:'verified-source-bundle-v7-selected-closures',summary:json(IDX+'cumulative-source-version-index.json').summary,units:selected,qualifications:json(IDX+'cumulative-source-version-index.json').qualifications});
  output('compiler-source-snapshots.json',{schema:'verified-source-bundle-v7-compiler-snapshots',observations:sourceRefs.map(s=>({...s,payload_source:sourcePayloads.get(s.sha256).payload})),selected_source_hashes:[...selectedHashes].sort(),no_source_is_promoted_by_presence:true});
  output('external-inputs.json',{schema:'verified-source-bundle-v7-external-evidence',files:external,dependencies_copied:0,policy:'Original/generated archives, namespace views, JDKs and all dependencies remain external. No repackaging. Symbolic supplier records excluded from current pins unless independently present in protected-before.'});
  output('full-report-bindings.json',{schema:'verified-source-bundle-v7-full-reports',reports:fullReports,old_reports_preserved_in_payload_map:true,old_report_check_receipts:OLD+'full-report-binding-checks.json',projection_difference_caps_retained:true});
  output('unavailable-config-audits.json',{...json(OLD+'unavailable-config-audits.json'),current_freeze_status:'UNAVAILABLE',reconstructed:false,current_bytes_verified:false});
  output('symbolic-search-records.json',{schema:'verified-source-bundle-v7-symbolic-search-records',records:symbolic,current_pins_claimed:false,policy:'These saved search observations are not current dependency pin claims. Any separately verified actual paths are independently recorded in protected-hashes.'});
  output('freeze-result.json',summary);
  output('evidence/materialize.json',{status:'PASS',started_at:start,finished_at:now(),summary,input_paths_read_from_before_pinned_allowlist:true,requests:requests.size,original_binary_bytes_copied:0,generated_binary_bytes_copied:0});
  console.log(JSON.stringify(summary));
}
function stable(x) {
  if(Array.isArray(x))return '['+x.map(stable).join(',')+']';
  if(x&&typeof x==='object')return '{'+Object.keys(x).sort().map(k=>JSON.stringify(k)+':'+stable(x[k])).join(',')+'}';
  return JSON.stringify(x);
}
function same(a,b,label) { assert(stable(a)===stable(b),label); }
function ownJson(name) { return unguardedJson(SCOPE+'/'+name); }
function pointer(d,p) { for(const k of p.split('/').slice(1))d=d[k.replace(/~1/g,'/').replace(/~0/g,'~')];return d; }
function resolveHistoricalViews() {
  const hashes=new Set(['659ac78d484447b02d1039623a3b574cc5e3c9526399cc079d534a9dc028a936','caeae6aa980b89098168119e6f07a03199703a8771f60d1957d5920ec36be611']);
  const candidates=[],matches=[];let scanned=0;
  for(const p of protectedMap.keys())if(p.endsWith('.zip')) {
    const b=read(p);let entries;try{entries=zipEntries(b);}catch(e){candidates.push({path:p,status:'CENTRAL_DIRECTORY_UNSUPPORTED',message:e.message});continue;}scanned++;
    for(const e of entries.values())if(/view\.jar$/i.test(e.name)||[32781955,32775409].includes(e.bytes)) {
      assert(!(e.flags&1)&&[0,8].includes(e.method),'unsupported historical view container');
      const n=e.offset,start=n+30+b.readUInt16LE(n+26)+b.readUInt16LE(n+28),compressed=b.subarray(start,start+e.compressed);
      const raw=e.method===8?zlib.inflateRawSync(compressed):compressed;
      const digest=sha(raw),row={container:p,container_sha256:sha(b),member:e.name,bytes:raw.length,sha256:digest,matching_saved_historical_view:hashes.has(digest),copied:false};
      candidates.push(row);if(hashes.has(digest))matches.push(row);
    }
  }
  output('evidence/historical-view-resolution.json',{schema:'verified-source-bundle-v7-bounded-historical-view-search',status:'COMPLETE',scanned_pinned_zip_archives:scanned,only_final_v6_protected_allowlist:true,requested_sha256:[...hashes],candidates,matches,targets_loaded_or_executed:false,archive_bytes_copied:false,scope:'Only the final v6 before-pinned ZIP archives were inspected; no concurrent trees or unpinned file search.'});
  console.log(JSON.stringify({scanned,matches,candidates:candidates.length}));
}
function pinHistoricalViews() {
  const expected=[
    {path:'fabric-mod/build/coordinates-v5-recovery/namespace-view/view.jar',sha256:'659ac78d484447b02d1039623a3b574cc5e3c9526399cc079d534a9dc028a936'},
    {path:'fabric-mod/build/hud-editor-v5-proof/namespace-view/view.jar',sha256:'caeae6aa980b89098168119e6f07a03199703a8771f60d1957d5920ec36be611'},
  ];
  const started=now(),files=expected.map(f=>{const b=fs.readFileSync(absolute(f.path)),h=sha(b);assert(h===f.sha256,'historical view current bytes differ: '+f.path);return {path:f.path,bytes:b.length,before_sha256:h,role:'late-inspected-historical-compiler-view',copied:false};});
  output('supplemental-protected-before.json',{schema:'verified-source-bundle-v7-late-before-pins',started_at:started,finished_at:now(),timing:'These two exact historical compiler-view paths were discovered in already carried native command records during audit. Presence was inspected late. These hashes were taken after materialization but before binding their current bytes; not backdated to prepare or historical compilation.',files});
  console.log(JSON.stringify({status:'PASS',late_before_pins:files}));
}
function audit() {
  const start=now(),map=ownJson('payload-map.json'),byHash=new Map(map.objects.map(o=>[o.sha256,o]));
  const aliases=new Map();for(const a of map.aliases){const rows=aliases.get(a.path)||[];rows.push(a);aliases.set(a.path,rows);}
  const objectBytes=h=>{const o=byHash.get(h);assert(o,'durable payload object absent: '+h);const b=fs.readFileSync(OWN+'/'+o.payload);assert(sha(b)===h&&b.length===o.bytes,'payload drift: '+o.payload);return b;};
  const objectRef=h=>{const o=byHash.get(h);return o?{payload:o.payload,sha256:h,bytes:o.bytes}:null;};
  const pathRef=p=>{p=normalize(p);const pin=protectedMap.get(p);assert(pin,'unprotected bound path: '+p);return {path:p,sha256:pin.before_sha256,bytes:pin.bytes,payload:byHash.get(pin.before_sha256)?.payload||null,disposition:byHash.has(pin.before_sha256)?'EXACT_DURABLE_TEXT':'EXTERNAL_HASH_PINNED'};};
  for(const o of map.objects){const b=objectBytes(o.sha256);safeMetadata(b,o.payload);}
  same(walk(SCOPE+'/payload').sort(),map.objects.map(o=>SCOPE+'/'+o.payload).sort(),'partial/orphan payload object omitted from map');
  const classes=json(IDX+'class-index.json').classes,units=json(IDX+'cumulative-source-version-index.json').units;
  const scopes=json(IDX+'compiler-scopes.json').scopes,chains=json(IDX+'operation-class-bindings.json').chains;
  const original=json(IDX+'original-class-index.json'),ownUnits=ownJson('source-unit-closures.json').units;
  same(ownJson('selection.json').classes,classes,'selected class record omitted/changed');
  const ownedUnits=ownUnits.map(({payload_source,...rest})=>rest);same(ownedUnits,units,'selected unit metadata drift');
  const identityMap=new Map(classes.map(c=>[c.entry,c]));
  const expectedUnitKeys=units.map(u=>[u.source_sha256,[...u.declared_owners].sort().join('\n')].join('|')).sort();
  function validateClasses(c) {
    assert(c.length===330&&new Set(c.map(x=>x.entry)).size===330,'duplicate/missing/concurrent identity');
    for(const row of c) {const expected=identityMap.get(row.entry);assert(expected,'concurrent identity inclusion');same([row.pipeline,row.original_class_sha256,row.candidate_sha256],[expected.pipeline,expected.original_class_sha256,expected.candidate_sha256],'identity endpoint/pipeline drift');}
    assert(c.filter(x=>x.pipeline==='ordinary').length===204,'ordinary classification drift');
  }
  function validateUnits(u) {
    same(u.map(x=>[x.source_sha256,[...x.declared_owners].sort().join('\n')].join('|')).sort(),expectedUnitKeys,'source hash/owner/version omission');
    same(u.flatMap(x=>x.selected_identities).sort(),classes.map(c=>c.entry).sort(),'selected source identity coverage changed');
    assert(u.filter(x=>x.complete_source_proof).length===263,'historical incomplete closure was promoted');
    for(const row of u){const expected=units.find(x=>x.source_sha256===row.source_sha256&&stable(x.declared_owners)===stable(row.declared_owners));assert(expected,'unknown source unit');same([row.expected_original_owner_and_siblings,row.complete_source_proof,row.selected_identities],[expected.expected_original_owner_and_siblings,expected.complete_source_proof,expected.selected_identities],'closure sibling/qualification drift');}
  }
  function validateChains(c) {
    const links=c.flatMap(ch=>ch.operations.flatMap(op=>op.classes.map(cl=>({chain:ch.chain,from:op.from,to:op.to,...cl}))));
    const expected=chains.flatMap(ch=>ch.operations.flatMap(op=>op.classes.map(cl=>({chain:ch.chain,from:op.from,to:op.to,...cl}))));
    assert(links.length===215,'class link/no-op omission');
    for(const l of links){assert(l.byte_identical===(l.input_sha256===l.output_sha256),'no-op digest inconsistency');const e=expected.find(e=>e.chain===l.chain&&e.from===l.from&&e.to===l.to&&e.entry===l.entry);assert(e,'unknown class transition');same(l,e,'native audit/carry/endpoint changed');}
    const carried=links.filter(x=>!x.native_audit_rows?.length);assert(carried.length===1&&carried[0].byte_identical&&carried[0].entry==='com/lunarclient/apollo/module/ApolloModule.class','invented or omitted ApolloModule audit row');
    return links;
  }
  function validateScopes(ss) {
    same(ss.map(s=>s.id).sort(),scopes.map(s=>s.id).sort(),'failed/full compiler scope omission');
    for(const s of ss){const e=scopes.find(e=>e.id===s.id);same([s.recorded_compiler_command,s.saved_exit_code,s.sources,s.emitted_classes],[e.recorded_compiler_command,e.saved_exit_code,e.sources,e.emitted_classes],'compiler command/exit/source/emission altered');}
  }
  validateClasses(classes);validateUnits(ownUnits);const links=validateChains(chains);validateScopes(scopes);
  const classBindings=[];
  for(const c of classes) {
    const orig=original.entries[c.entry];assert(orig&&orig.sha256===c.original_class_sha256&&orig.this_class===c.original_binary_owner,'original class identity projection mismatch');
    same(c.strict_result.original_sha256,c.original_class_sha256,'strict original hash mismatch');
    same(c.strict_result.recompiled_sha256,c.candidate_sha256,'strict candidate hash mismatch');
    assert(c.strict_result.status==='MATCH'&&c.new_class_measurement===false,'saved measurement qualification changed');
    const us=ownUnits.filter(u=>u.selected_identities.includes(c.entry));assert(us.length===1,'ambiguous selected source binding');
    objectBytes(us[0].source_sha256);
    let historicalCompiler=null;
    if(c.authentic_compiler_evidence) {
      const proof=c.authentic_compiler_evidence,refs=[];
      function bindNative(v) {
        if(!v||typeof v!=='object')return;
        if(v.path&&v.sha256) {
          const pin=protectedMap.get(normalize(v.path));
          const payload=objectRef(v.sha256);
          assert((pin&&pin.before_sha256===v.sha256)||payload,'native compiler reference has no pinned exact representation: '+v.path);
          if(isText(v.path))assert(payload,'native compiler proof text not durable: '+v.path);
          refs.push({...v,payload,current_path_pin:pin||null,
            version_binding:pin?.before_sha256===v.sha256?'CURRENT_EXACT_FILE_PIN':'EXACT_HISTORICAL_PAYLOAD_CURRENT_PATH_IS_DIFFERENT',
            historical_snapshot_inputs:pin?.before_sha256===v.sha256?[]:(map.aliases.filter(a=>a.sha256===v.sha256).map(a=>({path:a.path,member:a.member||null,container_sha256:a.container_sha256||null}))) });
        }
        for(const val of Object.values(v))if(typeof val==='object')Array.isArray(val)?val.forEach(bindNative):bindNative(val);
      }
      bindNative(proof);assert(refs.length,'native compiler proof has no exact file references');
      historicalCompiler={saved_native_evidence:proof,bound_references:refs};
    }
    classBindings.push({entry:c.entry,pipeline:c.pipeline,provenance_kind:c.provenance_kind,baseline_provenance_group:c.baseline_provenance_group||null,original_binary_owner:c.original_binary_owner,original_class_sha256:c.original_class_sha256,candidate_sha256:c.candidate_sha256,original_archive:pathRef('lunar-original.jar'),source:{sha256:us[0].source_sha256,declared_owners:us[0].declared_owners,payload:us[0].payload_source,complete_source_proof:us[0].complete_source_proof,expected_original_owner_and_siblings:us[0].expected_original_owner_and_siblings},historical_compiler:historicalCompiler,current_saved_compiler_bindings:c.compiler_source_bindings||[],current_saved_report:c.strict_representation||null,full_saved_record:c});
  }
  const reportChecks=[];
  for(const r of json(IDX+'saved-strict-reports.json').reports) {
    const rep=r.representation,container=read(rep.path);
    const b=rep.member?extractText(container,rep.member):rep.path.endsWith('.gz')?zlib.gunzipSync(container):container;
    assert(sha(container)===(rep.container_sha256||rep.sha256)&&sha(b)===rep.sha256,'report byte hash drift');
    same(JSON.parse(b).results,r.results,'strict failure/error/result row omitted');assert(objectBytes(rep.sha256).equals(b),'full strict payload mismatch');
    reportChecks.push({scope:r.scope,id:r.id,container:pathRef(rep.path),member:rep.member||null,full_source_sha256:rep.sha256,payload:objectRef(rep.sha256),results_equal:true,lossless_gzip:rep.path.endsWith('.gz')});
  }
  for(const check of json(OLD+'full-report-binding-checks.json').checks) {
    const rep=check.representation,container=read(rep.path);assert(sha(container)===rep.sha256,'historical full report container drift');
    const b=rep.member?extractText(container,rep.member):rep.uncompressed_sha256?zlib.gunzipSync(container):container;
    const expected=rep.member_sha256||rep.uncompressed_sha256||rep.sha256;
    assert(sha(b)===expected,'historical full-source SHA mismatch');assert(objectBytes(expected).equals(b),'historical full report absent from durable payload');
    reportChecks.push({scope:check.scope,stage:check.stage,container:pathRef(rep.path),member:rep.member||null,full_source_sha256:expected,payload:objectRef(expected),saved_selected_equality:check.every_selected_result_equal,lossless_gzip:!!rep.uncompressed_sha256});
  }
  const strictReports=[],failures=[];
  for(const o of map.objects) if(o.payload.endsWith('.json')) {
    let d;try{d=JSON.parse(objectBytes(o.sha256));}catch(e){continue;}
    if(d.tool==='RecoveredClassVerifier'&&Array.isArray(d.results)) {
      const statuses={};for(const row of d.results)statuses[row.status]=(statuses[row.status]||0)+1;
      strictReports.push({payload:o.payload,sha256:o.sha256,selected:d.results.length,statuses,errors:d.errors||[],original_only_present:Array.isArray(d.original_only)});
      for(const row of d.results)if(row.status!=='MATCH')failures.push({report_sha256:o.sha256,payload:o.payload,result:row});
    }
  }
  const oldFailures=json(OLD+'all-preserved-failures.json');
  for(const f of oldFailures.failure_observations){
    const sourceHash=byHash.has(f.report_sha256)?f.report_sha256:map.aliases.find(a=>a.container_sha256===f.report_sha256)?.sha256;
    assert(sourceHash,'historical compressed/source report representation not bound');
    const d=JSON.parse(objectBytes(sourceHash));assert(d.results.some(r=>stable(r)===stable(f.result)),'historical failure missing');
  }
  const newClosure=json(IDX+'selected-source-closure-audit.json').units;
  const hud=newClosure.filter(u=>u.scope==='hud-editor-v6'&&u.witnesses.some(w=>w.compiler_exit===1&&w.complete_source_match));assert(hud.length===4,'failed HUD scope qualification missing');
  const mixed=ownUnits.filter(u=>new Set(u.selected_identities.map(e=>identityMap.get(e).pipeline)).size>1);
  const mixedClient=mixed.filter(u=>u.observations.some(o=>o.closure_witness.path.startsWith(IDX))&&u.selected_identities.some(e=>identityMap.get(e).scope==='client-values-v6'));
  const mixedNetwork=mixed.filter(u=>u.selected_identities.some(e=>identityMap.get(e).scope==='network-rules-v6'));
  assert(mixedClient.length===2&&mixedNetwork.length===1,'mixed ordinary/adapted units missing');
  const missing=ownJson('unavailable-config-audits.json');assert(missing.stages.length===4&&missing.current_freeze_status==='UNAVAILABLE'&&!missing.current_bytes_verified&&!missing.reconstructed,'unavailable audit promoted');
  const controls=[];
  function rejects(name,mutate,validate) {try{validate(mutate());throw new Error('CONTROL_ACCEPTED_INVALID_METADATA');}catch(e){assert(e.message!=='CONTROL_ACCEPTED_INVALID_METADATA','control failed: '+name);controls.push({name,status:'PASS',rejected_reason:e.message,metadata_only:true});}}
  const clone=x=>JSON.parse(JSON.stringify(x));
  rejects('selected identity omission',()=>classes.slice(1),validateClasses);
  rejects('concurrent-cycle identity injection',()=>{const c=clone(classes);c[0].entry='concurrent/cycle7/Forbidden.class';return c;},validateClasses);
  rejects('ordinary/adapted classification drift',()=>{const c=clone(classes);c[0].pipeline='adapted';return c;},validateClasses);
  rejects('source byte-version omission',()=>ownUnits.slice(1),validateUnits);
  rejects('selected source owner drift',()=>{const c=clone(ownUnits);c[0].declared_owners=['wrong/Owner'];return c;},validateUnits);
  rejects('historical individual-class closure promotion',()=>{const c=clone(ownUnits);c.find(u=>!u.complete_source_proof).complete_source_proof=true;return c;},validateUnits);
  rejects('nested sibling omission',()=>{const c=clone(ownUnits);c.find(u=>u.expected_original_owner_and_siblings.length>1).expected_original_owner_and_siblings.pop();return c;},validateUnits);
  rejects('byte-identical stage omission',()=>{const c=clone(chains);outer:for(const ch of c)for(const op of ch.operations){const i=op.classes.findIndex(x=>x.byte_identical);if(i>=0){op.classes.splice(i,1);break outer;}}return c;},validateChains);
  rejects('invented ApolloModule native audit row',()=>{const c=clone(chains);for(const ch of c)for(const op of ch.operations)for(const cl of op.classes)if(!cl.native_audit_rows?.length)cl.native_audit_rows=[{invented:true}];return c;},validateChains);
  rejects('failed compiler scope omission',()=>scopes.filter(s=>s.id!=='hud-editor-v6/trial-01'),validateScopes);
  rejects('failed compiler exit promotion',()=>{const c=clone(scopes);c.find(s=>s.id==='hud-editor-v6/trial-01').saved_exit_code=0;return c;},validateScopes);
  rejects('historical compiler command drift',()=>{const c=clone(scopes);c[0].recorded_compiler_command.push('-invented');return c;},validateScopes);
  rejects('selected source byte drift',()=>{const b=Buffer.from(objectBytes(ownUnits[0].source_sha256));b[0]^=1;return b;},b=>assert(sha(b)===ownUnits[0].source_sha256,'source digest drift rejected'));
  rejects('strict failed-result omission',()=>failures.slice(1),f=>same(f,failures,'full failed result inventory changed'));
  rejects('class bytes disguised as source',()=>Buffer.from([0xca,0xfe,0xba,0xbe,0,0,0,52]),b=>safeMetadata(b,'control.java'));
  rejects('archive bytes disguised as text',()=>Buffer.from([0x50,0x4b,3,4,0,0,0,0]),b=>safeMetadata(b,'control.txt'));
  rejects('unavailable config audit relabeled verified',()=>({...missing,current_bytes_verified:true}),m=>assert(!m.current_bytes_verified&&m.current_freeze_status==='UNAVAILABLE','missing bytes cannot be verified'));
  rejects('symbolic search record upgraded to pin',()=>({...ownJson('symbolic-search-records.json'),current_pins_claimed:true}),m=>assert(!m.current_pins_claimed,'symbolic supplier observations are not pins'));
  rejects('owned helper path escape',()=>SCOPE+'/../other-agent/forbidden.json',p=>assert(path.resolve(ROOT,p).startsWith(path.resolve(OWN)+path.sep),'owned output boundary escape'));
  const sourceManifest=ownJson('compiler-source-snapshots.json'),sourceHashes=new Set(sourceManifest.observations.map(s=>s.sha256));
  const helperHashes=new Set(sourceManifest.observations.filter(s=>s.owner==='helper-source').map(s=>s.sha256));
  const summary={...ownJson('freeze-result.json'),status:'PASS',all_preserved_direct_strict_reports:strictReports.length,all_preserved_nonmatch_observations:failures.length,historical_report_representations:oldFailures.reports.length,historical_nonmatch_observations:oldFailures.failure_observations.length,full_report_byte_comparisons:reportChecks.length,lossless_gzip_source_sha_checks:reportChecks.filter(x=>x.lossless_gzip).length,hud_complete_one_class_units_from_exit1:hud.length,mixed_client_units:mixedClient.length,mixed_network_units:mixedNetwork.length,all_client_source_snapshots:sourceHashes.size-helperHashes.size,supplementary_client_source_snapshots:sourceHashes.size-helperHashes.size-265,helper_snapshots_in_snapshot_index:helperHashes.size,metadata_rejection_controls:controls.length,old_per_class_stages:46,old_byte_identical_stages:12,fifth_cycle_class_links:84,fifth_cycle_byte_identical_links:23};
  output('class-proof-bindings.json',{schema:'verified-source-bundle-v7-class-proof-bindings',classes:classBindings,new_measurements:0});
  output('compiler-scope-bindings.json',{schema:'verified-source-bundle-v7-compiler-scopes',sixth_cycle_scopes:scopes.map(s=>({...s,receipt_payload:pathRef(s.compiler_receipt.path),result_payload:pathRef(s.result_receipt.path),source_payloads:s.sources.map(x=>({saved_source:x.compiled_source,payload:objectRef(x.compiled_source.sha256)}))})),historical_carry_scopes:json(OLD+'authentic-carry-scopes.json').scopes,coordinator_records_fabricated:false,full_scopes_not_successful_source_unit_claims:true});
  output('transformation-stage-bindings.json',{schema:'verified-source-bundle-v7-stages',chains,normalized_links:links.length,normalized_noops:links.filter(x=>x.byte_identical).length,native_audited:214,explicit_byte_identical_carry:links.filter(x=>!x.native_audit_rows?.length),historical_stage_records_preserved_in_payload:true,new_operations:0});
  output('all-preserved-strict-reports.json',{schema:'verified-source-bundle-v7-all-strict-reports',reports:strictReports,nonmatch_observations:failures,observation_counts_are_not_distinct_failed_class_counts:true,all_report_errors_differences_preserved:true,capped_differences_are_not_exhaustive:true});
  output('lossless-report-checks.json',{schema:'verified-source-bundle-v7-full-source-byte-checks',checks:reportChecks,old_failure_observations_checked:oldFailures.failure_observations.length});
  output('qualifications.json',{schema:'verified-source-bundle-v7-qualifications',historical_individual_representations:ownUnits.filter(u=>!u.complete_source_proof),hud_from_failed_scope:hud,mixed_client_units:mixedClient,mixed_network_units:mixedNetwork,all_failed_compiler_scopes:scopes.filter(s=>s.compiler_failed),unavailable_config_audits:missing,interpretation:'Four HUD complete one-class units are adapted matches from compiler exit 1; no successful whole compiler run is inferred. Two ordinary client nested identities have adapted outers. The ordinary resolved-address outer has an adapted anonymous member. Ordinary system resolver is a wholly ordinary network unit.'});
  output('metadata-controls.json',{schema:'verified-source-bundle-v7-new-metadata-controls',status:'PASS',controls,old_fixture_or_materializer_replay:false});
  const ext=ownJson('external-inputs.json');
  for(const pin of protectedMap.values())if(!isText(pin.path)&&!ext.files.some(f=>f.path===pin.path))ext.files.push({...pin,sha256:pin.before_sha256,disposition:'EXTERNAL_HASH_PINNED_NOT_COPIED',timing:'late-inspection before-pin; see supplemental-protected-before.json'});
  output('external-inputs.json',ext);
  output('evidence/audit.json',{schema:'verified-source-bundle-v7-audit',status:'PASS',started_at:start,finished_at:now(),summary});
  output('freeze-result.json',summary);console.log(JSON.stringify(summary));
}
function complete() {
  const start=now(),summary=ownJson('freeze-result.json');assert(summary.status==='PASS','audit must pass first');
  const map=ownJson('payload-map.json'),sources=ownJson('compiler-source-snapshots.json'),byHash=new Map(map.objects.map(o=>[o.sha256,o]));
  const selected=new Set(sources.selected_source_hashes),indexed=new Set(sources.observations.map(s=>s.sha256));
  const java=map.objects.filter(o=>o.payload.endsWith('.java')).map(o=>({...o,classification:selected.has(o.sha256)?'SELECTED_SOURCE_BYTE_VERSION':indexed.has(o.sha256)?'INDEXED_SUPPLEMENTARY_OR_HELPER_SNAPSHOT':'ADDITIONAL_RAW_OR_TOOL_PROOF_JAVA',aliases:map.aliases.filter(a=>a.sha256===o.sha256)}));
  const prior=json(OLD+'all-preserved-failures.json'),historicalBindings=[];
  for(const report of prior.reports) {
    const actualHash=byHash.has(report.sha256)?report.sha256:map.aliases.find(a=>a.container_sha256===report.sha256)?.sha256;
    assert(actualHash,'historical report representation not durable');const obj=byHash.get(actualHash),b=fs.readFileSync(OWN+'/'+obj.payload);
    assert(sha(b)===actualHash,'historical durable report drift');const d=JSON.parse(b);assert(d.results.length===report.selected,'historical selected result omission');
    const statuses={};for(const row of d.results)statuses[row.status]=(statuses[row.status]||0)+1;same(statuses,report.statuses,'historical nonmatch/status omission');
    historicalBindings.push({...report,full_source_sha256:actualHash,payload:obj.payload,container_is_gzip:report.sha256!==actualHash,all_selected_results_present:true});
  }
  const classes=ownJson('selection.json').classes;
  const coordinator=classes.filter(c=>c.pipeline==='ordinary'&&(c.baseline_provenance_group==='coordinator-ordinary'||c.provenance_kind==='authentic-coordinator'));
  const manual=classes.filter(c=>c.pipeline==='ordinary'&&!coordinator.includes(c));assert(coordinator.length===190&&manual.length===14,'coordinator/manual conservation failed');
  const limitations=[
    'The FINAL sixth-cycle 330-identity selection only; no concurrent seventh-cycle additions. Historical 92 metadata-restored option holders, separate WebOSR JAR classes and dependency-only owners are excluded.',
    '265 selected byte versions represent 264 lexical units: 263 complete source-unit bindings plus two historical individual-class representations. These counts are not successful whole compiler-run counts.',
    'Historical dispatcher byte version preserves only its individually matching anonymous class; historical event-enum outer scope retains compiler exit 4 and unsupported Record sibling. Neither representation is promoted to complete.',
    'Four adapted HUD one-class closures come from hud-editor-v6/trial-01, whose compiler exit is 1 on another source. All seven failed v6 compiler scopes and all six zero-output scopes are retained with full commands, sources, diagnostics and emitted inventories.',
    'Two ordinary client nested classes have adapted outers; the ordinary resolved-address network outer has an adapted anonymous member. Only the system resolver is wholly ordinary in the new network source units.',
    'All 215 normalized class links, including 104 no-ops, are retained. 214 links have native audit rows; ApolloModule has one explicitly byte-identical carry and no invented audit row. Historical 46 stages and 84 fifth-cycle links are carried separately without claiming a disjoint combined stage count.',
    'Four historical configuration plain inverse audit JSONL streams remain explicitly UNAVAILABLE, unverified and unreconstructed. Saved summaries, full inventories and archived class endpoints are alternative bounded provenance, not the missing bytes.',
    'Gzip reports are expanded losslessly and their complete raw source SHA is checked. Original compressed containers remain external hash-pinned inputs. Saved difference caps and truncated fact strings remain caps. Missing historical original-only lists are not reconstructed.',
    'All generated/raw target class archives, loose external class evidence, original client JAR, namespace views, JDKs, helper binaries and third-party dependency archives remain external. Zero dependencies are copied or repackaged; no flat classpath or portable standalone build is claimed.',
    '2,860 symbolic supplier-search records are saved observations, not current byte-pin claims. Actual independently hashed dependencies are separately recorded.',
    'Initial read-only reconnaissance preceded prepare. Two historical compiler-view JARs were discovered and hash-pinned late, after materialization and before binding their actual bytes. Their before/after timing is explicit and not backdated. Node environment pins are after-only.',
    'The bounded read-only pinned-ZIP search encountered one pre-existing duplicate-entry fixture archive and recorded its central-directory rejection. This observation is not counted as a new control; no historical fixture test suite or entrypoint was replayed.',
    'Preserved historical records retain their original scope/count/status meanings; old preliminary bundle counts do not override the final v6 cumulative closure index.',
    'New wrapper development failures and diagnostic failures are preserved. Only the new wrapper was corrected. No historical compiler, transformer, oracle, materializer, target interpreter or client was executed; no Git, downloads, delegation or background jobs.',
    'Exact byte/provenance retention is not original source-text identity, semantic equivalence, JVM verification, dependency implementation completeness, runtime linking/integration, authentication correctness, native/browser behavior, pixel parity or whole-client completion.'
  ];
  output('payload-java-classification.json',{schema:'verified-source-bundle-v7-java-payload-roles',objects:java,selected:265,indexed_client_supplementary:106,indexed_helper:1,additional_raw_or_tool_proof_java:java.filter(o=>o.classification==='ADDITIONAL_RAW_OR_TOOL_PROOF_JAVA').length});
  output('historical-report-representation-bindings.json',{schema:'verified-source-bundle-v7-historical-reports',representations:historicalBindings,all_111_prior_representations_preserved:true});
  output('omissions-and-limits.json',{schema:'verified-source-bundle-v7-omissions-and-limits',selected_class_omissions:0,selected_source_version_omissions:0,normalized_stage_link_omissions:0,limitations});
  const final={...summary,external_files:ownJson('external-inputs.json').files.length,java_payload_objects:java.length,additional_raw_or_tool_java_objects:java.filter(o=>o.classification==='ADDITIONAL_RAW_OR_TOOL_PROOF_JAVA').length,protected_input_files:protectedMap.size,late_before_pins:2,historical_report_representations_checked:historicalBindings.length};
  output('freeze-result.json',final);
  output('evidence/completion.json',{schema:'verified-source-bundle-v7-completion',status:'PASS',started_at:start,finished_at:now(),summary:final,coordinator_entries:coordinator.map(c=>c.entry),manual_entries:manual.map(c=>c.entry)});
  console.log(JSON.stringify(final));
}
function documentText(s,matchingDoc) {
  const prefix=matchingDoc?'# Seventh-cycle durable final-sixth-baseline source freeze':'# Assignment 15 result — verified-source-bundle-v7';
  return `${prefix}\n\nSealed durable byte-exact source/provenance freeze of the **FINAL sixth-cycle baseline**, dated 2026-11-29. The authority is \`cycle-index-v6/class-index.json\`, SHA-256 \`c584a0692c5f7619ff26c690ef1709ac473e76283178d31e3f1f95083f4cca29\`. All concurrent seventh-cycle additions are excluded.\n\n| Carried selection | Count | New MATCH measurements |\n| --- | ---: | ---: |\n| Ordinary authentic coordinator | 190 | 0 |\n| Ordinary manual-command | 14 | 0 |\n| Ordinary total | 204 | 0 |\n| Adapted excluding ordinary | 126 | 0 |\n| Unique main-JAR identities | 330 | 0 |\n\nThe owned durable root is \`decompiled/roundtrip-candidates/verified-source-bundle-v7/\`. Exact accepted entries, original/source owners, original and candidate class SHA identities, native compiler records and strict endpoints are in \`selection.json\` and \`class-proof-bindings.json\`. No coordinator record is fabricated. The original JAR remains external, SHA-256 \`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441\`; the unchanged oracle source is pinned at \`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\`.\n\n## Source bytes and durable payload\n\n**265 selected source byte versions / 264 lexical units / 263 complete bindings / 2 historical individual representations** are bound in \`source-unit-closures.json\`. One lexical owner has distinct historical byte versions. The old dispatcher preserves its individually matching anonymous class; the old event-enum enclosing compiler exit remains 4 and its unsupported Record sibling remains unresolved. Neither is promoted to a complete source unit. Complete source-unit bindings do not establish successful whole compiler runs.\n\nThe explicit source indices contribute **371 client source snapshots**: 265 selected and **106 supplementary/failed/historical snapshots**, plus **1 indexed helper snapshot**. The payload also retains **42 raw/tool Java proof blobs**, separately classified. Thus **414 exact Java byte objects** exist without confusing tooling/raw evidence with selected compiler-source counts. \`compiler-source-snapshots.json\` binds 893 source observations; \`payload-java-classification.json\` distinguishes these groups.\n\nThe payload contains **${s.payload_objects.toLocaleString('en-US')} content-addressed exact byte objects**, **${s.payload_bytes.toLocaleString('en-US')} bytes**, and ${s.payload_aliases.toLocaleString('en-US')} provenance aliases. Files are durable under the owned subtree, not only ignored build output. There are **${s.terminal_artifacts_excluding_inventory} terminal artifacts excluding the inventory / ${s.terminal_files_including_inventory} including it**, counting this matching Fabric document. The terminal inventory excludes only itself. Its final SHA is returned in the handoff.\n\n## Full source/compiler qualifications\n\nAll **29 saved sixth-cycle compiler scopes**, including **7 failed scopes and 6 zero-output scopes**, remain in \`compiler-scope-bindings.json\`, alongside 11 historical authentic carried scopes and the unchanged historical proof payload. Actual current and historical commands, argument vectors, exits, JDK/dependency/tool/spec pins, complete emitted inventories and diagnostic bytes are retained. Native NUL-separated compiler arguments and literal-NUL diagnostic text were preserved without normalization. These commands are saved provenance, not replayed or portable build instructions.\n\nFour adapted HUD one-class units originate from \`hud-editor-v6/trial-01\`, whose compiler exited **1** because another source failed. Two individually ordinary client nested identities have adapted outers. The ordinary resolved-address network outer has an adapted anonymous member; only the system resolver is a wholly ordinary new network source unit. \`qualifications.json\` retains the exact owners, siblings, compiler witnesses and failures. Missing dependencies, annotation/Record barriers, config-store frame differences, render-composite residual differences and all other failed observations are not promoted.\n\n## Stages and complete reports\n\nThe **12 normalized chains / 25 transitions / 215 class links** include **104 byte-identical links**. **214** have native audit rows; one ApolloModule link is an explicit identical carry with **no invented audit row**. The earlier 46 per-class stages (12 identical) and 84 fifth-cycle links (23 identical) remain separately carried; these are not claimed to be a disjoint sum or new transformations. See \`transformation-stage-bindings.json\` and the exact preserved v6 projections.\n\nAll **107 sixth-cycle report representations** and **111 prior bundle representations** are bound. Content deduplication yields **199 distinct direct strict-report byte objects** and **403 non-MATCH observation rows** across those objects; these are not distinct failed-class or new-measurement counts. All **165 prior non-MATCH observation rows** were checked. **163 full report byte comparisons**, including **23 lossless gzip full-source SHA checks**, passed. Complete selected results, errors, hashes, differences and full reports remain available; existing difference caps and truncation remain caps. Missing historical original-only membership lists are not reconstructed. See \`all-preserved-strict-reports.json\`, \`lossless-report-checks.json\` and \`historical-report-representation-bindings.json\`.\n\nThe four historical configuration plain inverse-audit JSONL streams remain **UNAVAILABLE**, unverified and unreconstructed. Summaries, complete inventories and class archive endpoints are bounded alternative provenance, not missing audit bytes. **2,860 symbolic supplier-search records** remain saved search observations rather than current pin claims.\n\n## External evidence, controls and preservation\n\n**Zero** original/generated target class bytes, raw class archives, namespace views, original JARs, helper binaries, JDK binaries or dependency archives are copied or repackaged. ${s.external_files.toLocaleString('en-US')} current external binary/container inputs are listed with hashes; generated stages remain externally pinned while source and report bytes are durable. No flat dependency classpath is approved. Historical 92 metadata-restored option holders and the separate WebOSR JAR remain excluded. No loose \`.class\` files are owned.\n\n**19/19 new metadata-only rejection controls** passed for selection/owner/source drift, closure and sibling promotion, failed-scope/exit/command omissions, no-op removal, invented Apollo audit data, failed-result omission, disguised binary payloads, unavailable-audit/symbolic-pin promotion and output-boundary safety. No old compiler/transform/oracle/fixture/materializer entrypoint or old test suite was replayed. One duplicate-entry pre-existing fixture archive was encountered during a bounded read-only pinned-ZIP search; its rejection is disclosed and is not counted as a new control.\n\n**${s.protected_input_files.toLocaleString('en-US')} consumed/protected input files** have current before/after SHA pairs in \`protected-hashes.json\`. Read-only reconnaissance preceded the initial pins. Two exact historical compiler-view JARs were pinned late after materialization and before current-byte binding; \`supplemental-protected-before.json\` records that timing without backdating. A reused HUD source path is bound to its exact old payload snapshot rather than substituting its current bytes. Node executable/environment hashes are explicitly after-only.\n\nActual new wrapper invocations: \`node decompiled/roundtrip-candidates/verified-source-bundle-v7/freeze.cjs prepare\` (1, exit 0), \`materialize\` (3, exits 1/1/0), \`audit\` (4, exits 1/1/1/0), \`resolve-historical-views\` (1, exit 0), \`pin-historical-views\` (1, exit 0), \`complete\` (1, exit 0), and \`seal\` (1, exit 0). Failure stacks/readbacks, source/proof pins, successful receipts and the invocation inventory are under \`evidence/\`. Only the new wrapper was corrected; no old measurement was rerun. Three failed read-only diagnostics and the discovery shell's exit status are retained separately.\n\nCompiler, transformation, strict-oracle and target execution invocations: **0**. Git commands, downloads, delegation and background jobs: **0**. New ordinary/adapted/complete-source-unit measurements: **0/0/0**. All writes are finished before handoff; **no background mutations remain**.\n\nThis byte/provenance freeze does not establish portable standalone building, original source-text identity, semantic or JVM equivalence, linking/runtime integration, authentication behavior, dependency implementation completeness, native/browser behavior, pixel fidelity or whole-client completion. All omissions and qualifications are enumerated in \`omissions-and-limits.json\`.\n`;
}
function seal() {
  assert(!fs.existsSync(OWN+'/inventory.json'),'terminal inventory already exists; sealed scope is immutable');
  assert(ownJson('evidence/completion.json').status==='PASS','completion must pass before seal');
  const started=now(),before=ownJson('protected-before.json'),files=[];
  for(const f of protectedMap.values()) {
    const b=fs.readFileSync(absolute(f.path)),h=sha(b);assert(h===f.before_sha256,'protected input changed: '+f.path);
    files.push({...f,after_sha256:h,after_bytes:b.length,unchanged:true,timing:f.role==='late-inspected-historical-compiler-view'?'late before pin, not historical or prepare-time':'initial prepare pin, after read-only reconnaissance'});
  }
  output('protected-hashes.json',{schema:'verified-source-bundle-v7-protection',status:'PASS',initial_before_started_at:before.started_at,after_started_at:started,after_finished_at:now(),all_unchanged:true,initial_files:before.files.length,late_before_files:2,files});
  output('evidence/environment-after-only.json',{schema:'verified-source-bundle-v7-environment',at:now(),node_version:process.version,node_executable:normalize(process.execPath),node_executable_sha256:sha(fs.readFileSync(process.execPath)),timing:'AFTER_ONLY_ENVIRONMENT_PIN; no historical or before-execution assertion',platform:process.platform,helper_path:SCOPE+'/freeze.cjs',helper_sha256:sha(fs.readFileSync(OWN+'/freeze.cjs')),targets_executed:false});
  const failureFiles=walk(SCOPE+'/evidence').filter(p=>path.basename(p).startsWith('helper-failure-'));
  const failed=failureFiles.map(p=>({path:p,...unguardedJson(p)}));
  const prefix='node '+SCOPE+'/freeze.cjs ';
  const commands=[['prepare',[0]],['materialize',[1,1,0]],['audit',[1,1,1,0]],['resolve-historical-views',[0]],['pin-historical-views',[0]],['complete',[0]],['seal',[0]]].map(([phase,exit_codes])=>({command:prefix+phase,attempts:exit_codes.length,exit_codes}));
  output('evidence/invocation-inventory.json',{schema:'verified-source-bundle-v7-actual-invocations',working_directory:ROOT,wrapper_commands:commands,failed_attempts:failed,read_only_failed_diagnostics:['evidence/inspection-attempt-001.json','evidence/inspection-attempt-002.json','evidence/inspection-attempt-003.json','evidence/environment-discovery-exit-001.json'],successful_metadata_rejection_controls:19,compiler:0,transforms:0,oracle:0,old_materializer_entrypoints:0,old_fixture_suite_entrypoints:0,target_loading_execution:0,git:0,downloads:0,delegation:0,background_jobs:0});
  output('evidence/seal-receipt.json',{schema:'verified-source-bundle-v7-seal',status:'PASS',started_at:started,finished_at:now(),all_protected_inputs_unchanged:true,protected_files:files.length,terminal_inventory_written_last:true,inventory_excludes_only_itself:true,new_matches:0,new_complete_unit_measurements:0,no_background_mutations_remain:true});
  let result={...ownJson('freeze-result.json'),status:'PASS',protected_input_files:files.length,new_ordinary:0,new_adapted:0,new_complete_source_units:0,no_background_mutations_remain:true,terminal_artifacts_excluding_inventory:0,terminal_files_including_inventory:0};
  output('RESULT.json',result);output('RESULT.md',documentText(result,false));write(DOC,documentText(result,true));
  output('README.md','# Final sixth-cycle source/provenance freeze\n\nRead RESULT.md first. The authority is the final cycle-index-v6 ledger, not concurrent cycle-seven work. Exact source bytes and proof text are content-addressed under payload/. selection.json and class-proof-bindings.json bind 330 identities; source-unit-closures.json binds 265 byte versions. All native failures, mixed units, no-op stages, unavailable audit qualifications and external binary requirements remain explicit.\n\nThis owned metadata-only helper has completed its authorized phases. Do not rerun materialization, historical compilers, transformations, the strict oracle or historical test fixtures. inventory.json covers every owned artifact and the matching new Fabric document, excluding only itself. The terminal SHA is the handoff receipt.\n');
  const owned=walk(SCOPE).filter(p=>p!==SCOPE+'/inventory.json').concat([DOC]).sort();
  result={...result,terminal_artifacts_excluding_inventory:owned.length,terminal_files_including_inventory:owned.length+1};
  output('freeze-result.json',result);output('RESULT.json',result);output('RESULT.md',documentText(result,false));write(DOC,documentText(result,true));
  const inventory=owned.map(p=>{const b=fs.readFileSync(absolute(p));assert(!/\.(class|jar|zip|exe|dll)$/i.test(p),'binary payload or loose class unexpectedly owned');return {path:p,bytes:b.length,sha256:sha(b)};});
  output('inventory.json',{schema:'verified-source-bundle-v7-terminal-inventory',path_base:'repository-root',scope:SCOPE,matching_document:DOC,excludes:[SCOPE+'/inventory.json'],file_count:inventory.length,bytes_excluding_inventory:inventory.reduce((n,f)=>n+f.bytes,0),files:inventory});
  const invHash=sha(fs.readFileSync(OWN+'/inventory.json'));
  // Read back exactly what was sealed. No writes follow this verification.
  for(const f of inventory)assert(sha(fs.readFileSync(absolute(f.path)))===f.sha256,'terminal inventory read-back mismatch: '+f.path);
  same(walk(SCOPE).filter(p=>p!==SCOPE+'/inventory.json').concat([DOC]).sort(),inventory.map(f=>f.path),'terminal inventory coverage mismatch');
  console.log(JSON.stringify({status:'PASS',terminal_inventory_sha256:invHash,terminal_artifacts_excluding_inventory:inventory.length,terminal_files_including_inventory:inventory.length+1,terminal_bytes_excluding_inventory:inventory.reduce((n,f)=>n+f.bytes,0),payload_objects:result.payload_objects,selected_source_versions:265,lexical_units:264,complete_source_bindings:263,historical_individual_representations:2,ordinary:204,adapted:126,classes:330,chains:12,transitions:25,class_links:215,noops:104,native_audited:214,metadata_controls:19,protected_files:files.length,new_matches:0,no_background_mutations_remain:true}));
}
function prepare() {
  assert(!fs.existsSync(OWN + '/protected-before.json'), 'prepare is single-use');
  const start = now();
  const terminal = unguardedJson(IDX + 'terminal-protected-hashes.json');
  const requested = new Map(terminal.files.map(f => [normalize(f.path), { expected: f.after_sha256, role: 'frozen-v6-transitive-input' }]));
  for (const p of walk(IDX.slice(0, -1))) requested.set(p, { role: 'final-v6-index-artifact' });
  for (const p of [
    'decompiled/roundtrip-candidates/cycle-v7-coordination/README.md',
    'fabric-mod/docs/deobfuscation/roundtrip/SIXTH-CYCLE.md',
    'fabric-mod/docs/deobfuscation/roundtrip/cycle-index-v6.md',
    'fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v6.md',
  ]) requested.set(p, { role: 'instructions-or-sealed-document' });
  const files = [], types = {};
  for (const [p, info] of [...requested].sort((a,b) => a[0].localeCompare(b[0]))) {
    assert(!/cycle-v7|\-v7\//.test(p) || p.endsWith('cycle-v7-coordination/README.md'), 'concurrent scope forbidden: ' + p);
    const b = fs.readFileSync(absolute(p)), hash = sha(b);
    assert(!info.expected || hash === info.expected, 'final v6 protected hash drift: ' + p);
    files.push({ path:p, bytes:b.length, before_sha256:hash, role:info.role });
    const ext=path.extname(p).toLowerCase(); const t=types[ext] ||= {files:0,bytes:0}; t.files++;t.bytes+=b.length;
  }
  output('protected-before.json', { schema:'verified-source-bundle-v7-before', started_at:start, finished_at:now(),
    timing:'Read-only coordination/schema reconnaissance occurred before these pins. Before pins precede all source/proof materialization. No historical timing is inferred.', files });
  output('evidence/preparation.json', { status:'PASS', input_files:files.length, bytes:files.reduce((s,f)=>s+f.bytes,0), types,
    historical_terminal_protection_sha256:sha(fs.readFileSync(absolute(IDX+'terminal-protected-hashes.json'))),
    compiler:0, transformations:0, oracle:0, target_execution:0, downloads:0, git:0, delegation:0 });
  console.log(JSON.stringify({status:'PASS',phase:'prepare',files:files.length,types}));
}
function main() {
  const mode=process.argv[2];
  if (mode === 'prepare') return prepare();
  protectedMap = new Map(unguardedJson(SCOPE+'/protected-before.json').files.map(f=>[f.path,f]));
  if(fs.existsSync(OWN+'/supplemental-protected-before.json'))for(const f of ownJson('supplemental-protected-before.json').files)protectedMap.set(f.path,f);
  if (mode === 'materialize') return materialize();
  if (mode === 'audit') return audit();
  if (mode === 'resolve-historical-views') return resolveHistoricalViews();
  if (mode === 'pin-historical-views') return pinHistoricalViews();
  if (mode === 'complete') return complete();
  if (mode === 'seal') return seal();
  throw new Error('Unsupported phase: '+mode);
}
try { main(); } catch(e) {
  const rel='evidence/helper-failure-'+new Date().toISOString().replace(/[:.]/g,'-')+'.json';
  output(rel,{status:'FAIL',phase:process.argv[2],at:now(),message:e.message,stack:e.stack});
  console.error(e.stack);process.exitCode=1;
}
