'use strict';
// Offline names/closure/reservation join. No class parser or Java subprocess.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = __dirname;
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const rel = p => path.relative(ROOT, p).replaceAll('\\', '/');
const pins = new Map();
const started = new Date().toISOString();
function assert(v, m) { if (!v) throw Error(m); }
function write(name, data) {
  const p = path.join(OWN, name);
  fs.mkdirSync(path.dirname(p), {recursive:true});
  fs.writeFileSync(p, typeof data === 'string' ? data : JSON.stringify(data, null, 2) + '\n', {flag:'wx'});
}
assert(!fs.existsSync(path.join(OWN, 'evidence/closure-gate.json')), 'Completed measurement must not be replayed.');
function bytes(p) {
  const full = path.resolve(ROOT, p);
  const b = fs.readFileSync(full);
  const old = pins.get(full.toLowerCase());
  const row = {path:rel(full), resolved_path:fs.realpathSync(full), bytes:b.length, sha256:sha(b), observed_utc:new Date().toISOString(), timing:'Current controlled-read observation; exploratory earlier reads are not protected retrospectively.'};
  if (old) assert(old.sha256 === row.sha256 && old.bytes === row.bytes, 'Input drift: ' + p);
  else pins.set(full.toLowerCase(), row);
  return b;
}
const json = p => JSON.parse(bytes(p).toString('utf8').replace(/^\uFEFF/, ''));
const owner = n => n.replace(/\.class$/, '').split('$')[0];
function sealMember(inventory, p) {
  const row = (inventory.files ?? inventory.artifacts).find(x => x.path === p);
  assert(row, 'Missing saved inventory member: ' + p);
  const b = bytes(p);
  assert(row.sha256 === sha(b) && (row.bytes ?? row.size) === b.length, 'Saved inventory member drift: ' + p);
  return {path:p, bytes:b.length, sha256:sha(b), status:'PASS'};
}
function zipNames(b) {
  let end = -1;
  for (let i=b.length-22; i>=Math.max(0,b.length-65557); i--) {
    if (b.readUInt32LE(i)===0x06054b50 && i+22+b.readUInt16LE(i+20)===b.length) {end=i;break;}
  }
  assert(end>=0, 'ZIP EOCD not found');
  const count=b.readUInt16LE(end+10), size=b.readUInt32LE(end+12), offset=b.readUInt32LE(end+16);
  assert(!b.readUInt16LE(end+4) && !b.readUInt16LE(end+6) && b.readUInt16LE(end+8)===count && count!==65535 && size!==0xffffffff && offset!==0xffffffff && offset+size<=end, 'Unsupported ZIP structure');
  const names=[]; let p=offset;
  for(let i=0;i<count;i++) {
    assert(p+46<=offset+size && b.readUInt32LE(p)===0x02014b50, 'Invalid central directory');
    const nl=b.readUInt16LE(p+28), el=b.readUInt16LE(p+30), cl=b.readUInt16LE(p+32);
    assert(p+46+nl+el+cl<=offset+size,'Truncated central directory');
    const n=b.subarray(p+46,p+46+nl).toString('utf8');
    assert(!n.includes('\ufffd'),'Invalid UTF-8 name'); names.push(n); p+=46+nl+el+cl;
  }
  assert(p===offset+size,'Central-directory length differs');
  return names;
}
const coordination = bytes('decompiled/roundtrip-candidates/cycle-v10-coordination/README.md');
const acceleration = bytes('fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md');
for (const p of ['10-compiler-hypothesis-selection','13-synthetic-source-representation']) bytes('decompiled/roundtrip-candidates/acceleration-research-v1/'+p+'/RESULT.md');
const oracle = bytes('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
assert(sha(oracle)==='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991', 'Frozen oracle identity differs');
bytes(process.execPath);
const oldReservations = json('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json');
const base = json('decompiled/roundtrip-candidates/cycle-index-v8/class-index.json');
const admissions = json('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
const confirmed = new Map();
const reserveEntries = new Set(oldReservations.reserved_entries);
const reserveOwners = new Set(oldReservations.reserved_owners);
function addConfirmed(c, provenance) {
  assert(c.entry && c.entry.endsWith('.class'), 'Invalid admitted identity');
  assert(!confirmed.has(c.entry), 'Duplicate admitted identity: '+c.entry);
  const category=c.pipeline ?? c.classification;
  const pipeline=category==='ordinary-untouched-javac-output'?'ordinary':category;
  assert(['ordinary','adapted'].includes(pipeline), 'Unknown admitted category: '+pipeline);
  confirmed.set(c.entry,{entry:c.entry,pipeline,provenance});
  reserveEntries.add(c.entry); reserveOwners.add(owner(c.entry));
}
for(const c of base.classes) addConfirmed(c, 'cycle-index-v8');
assert(confirmed.size===502,'Index baseline differs');
const contributions=[];
for(const c of admissions.contributions) {
  const d=json(c.path); assert(Array.isArray(d.classes),'Missing admitted class list');
  for(const x of d.classes) addConfirmed(x,c.path);
  assert(d.classes.length===c.new_ordinary+c.new_adapted,'Contribution count differs');
  contributions.push({scope:c.scope,path:c.path,classes:d.classes.length});
}
const confirmedCounts={ordinary:[...confirmed.values()].filter(x=>x.pipeline==='ordinary').length,adapted:[...confirmed.values()].filter(x=>x.pipeline==='adapted').length,union:confirmed.size};
assert(confirmedCounts.ordinary===286 && confirmedCounts.adapted===312 && confirmedCounts.union===598,'Launch baseline differs');
assert(JSON.stringify(confirmedCounts)===JSON.stringify(admissions.current),'Admission summary differs');
const pendingPaths=[
  'decompiled/roundtrip-candidates/client-values-v9/accepted-entries.json',
  'decompiled/roundtrip-candidates/network-rules-v9/accepted-entries.json',
  'decompiled/roundtrip-candidates/hud-modules-v9/accepted-classes.json',
  'decompiled/roundtrip-candidates/render-resource-v9/result.json'
];
const pending=[];
for(const p of pendingPaths) {
  const d=json(p);
  const rows=d.entries ?? d.accepted ?? d.classes ?? [...(d.ordinary||[]),...(d.adaptedExcludingOrdinary||[])];
  assert(Array.isArray(rows),'Missing pending rows');
  for(const r of rows) {const entry=typeof r==='string'?r:r.entry;assert(entry?.endsWith('.class'),'Invalid pending row');reserveEntries.add(entry);reserveOwners.add(owner(entry));pending.push({entry,path:p});}
}
assert(new Set(pending.map(x=>x.entry)).size===18,'Pending identity count differs');
const sealChecks=[];
const api9inv=json('decompiled/roundtrip-candidates/apollo-api-v9/inventory.json');
for(const p of ['RESULT.md','result.json','evidence/novelty-gate.json']) sealChecks.push(sealMember(api9inv,'decompiled/roundtrip-candidates/apollo-api-v9/'+p));
const api9=json('decompiled/roundtrip-candidates/apollo-api-v9/evidence/novelty-gate.json');
const api8inv=json('decompiled/roundtrip-candidates/apollo-api-v8/inventory.json');
const api8path='decompiled/roundtrip-candidates/apollo-api-v8/evidence/source-dispositions.json';
sealChecks.push(sealMember(api8inv,api8path));
const api8=json(api8path);
const common8inv=json('decompiled/roundtrip-candidates/apollo-common-v8/inventory.json');
const optionsPath='decompiled/roundtrip-candidates/apollo-common-v8/evidence/screening.json';
sealChecks.push(sealMember(common8inv,optionsPath));
const options=json(optionsPath).units.filter(x=>x.unit.startsWith('com/lunarclient/apollo/option/'));
const runtime9inv=json('decompiled/roundtrip-candidates/apollo-runtime-v9/inventory.json');
sealChecks.push(sealMember(runtime9inv,'decompiled/roundtrip-candidates/apollo-runtime-v9/RESULT.md'));
const common9inv=json('decompiled/roundtrip-candidates/apollo-common-v9/inventory.json');
sealChecks.push(sealMember(common9inv,'decompiled/roundtrip-candidates/apollo-common-v9/RESULT.md'));
const jar=bytes('lunar-original.jar');
assert(sha(jar)==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','Original archive identity differs');
const names=zipNames(jar);
const scope=n=>n.endsWith('.class') && (/^com\/lunarclient\/apollo\/(api|async|client|command|module|player|recipients|roundtrip|stats|world|option)\//.test(n)||/^com\/lunarclient\/apollo\/[^/]+\.class$/.test(n)) && !/\/(v1|common|util|internal|relocate|mods)\//.test(n);
const scoped=names.filter(scope).sort();
assert(new Set(scoped).size===scoped.length,'Duplicate scoped entries');
assert(!names.some(n=>/^META-INF\/versions\/\d+\//.test(n)&&scope(n.replace(/^META-INF\/versions\/\d+\//,''))),'Multi-release scope is unsupported');
const sourceRows=[];
for(const x of api8) sourceRows.push({source:x.source,origin:'saved-apollo-api-v8',saved_source_sha256:x.rawSha256,source_snapshot:x.sourceSnapshot,closure:x.originalClasses.map(c=>({entry:c.entry,saved_original_sha256:c.sha256,unsupported:c.unsupported})),saved_disposition:x.finalDisposition,reason:x.reason});
for(const x of options) sourceRows.push({source:x.unit,origin:'saved-apollo-common-v8-options',saved_source_sha256:x.sha256,source_snapshot:null,closure:x.original_closure.map(c=>({entry:c.entry,saved_original_sha256:c.sha256,unsupported:c.unsupported_metadata_observed})),saved_disposition:x.decision,reason:'Saved complete options-owner screening; original bytes remain bound by unchanged original archive.'});
// New boundary: v9 excluded /options/ below module/cosmetic as well as /option/.
const newOwners=['BodyOptions','CloakOptions','CosmeticOptions','HatOptions','PetOptions'];
const newPrefix='com/lunarclient/apollo/module/cosmetic/options/';
for(const simple of newOwners) {
  const source=newPrefix+simple+'.java';
  const b=bytes('decompiled/render-complete/raw/'+source);
  write('sources/'+source,b.toString('utf8'));
  const closure=scoped.filter(n=>owner(n)===newPrefix+simple).map(entry=>({entry,original_sha256:null,unsupported:'New static javap inspection preregistered; not inherited metadata.'}));
  assert(closure.length===(simple==='CosmeticOptions'?1:2),'Unexpected new source closure');
  sourceRows.push({source,origin:'new-v10-cosmetic-options-boundary',saved_source_sha256:null,current_source_sha256:sha(b),source_snapshot:rel(path.join(OWN,'sources',source)),closure,saved_disposition:'NEW_BOUNDARY_REQUIRES_STATIC_INSPECTION',reason:'Public cosmetic option value/builder owner excluded by old /options/ boundary; genuine self-contained five-source inheritance closure.'});
}
const seen=new Set();const seenOwners=new Set();const counts={};
for(const x of sourceRows) {
  const o=x.source.replace(/\.java$/,''); assert(!seenOwners.has(o),'Duplicate owner');seenOwners.add(o);
  const actual=scoped.filter(n=>owner(n)===o); const expected=x.closure.map(c=>c.entry).sort();
  assert(JSON.stringify(actual)===JSON.stringify(expected),'Current/saved closure differs: '+o);
  for(const c of x.closure) {assert(!seen.has(c.entry),'Duplicate closure entry');seen.add(c.entry);c.confirmed=confirmed.has(c.entry);c.reserved=reserveEntries.has(c.entry);}
  x.current_owner_reserved=reserveOwners.has(o);
  x.disposition=x.current_owner_reserved||x.closure.some(c=>c.reserved)?'RESERVATION_EXCLUDED':'CARRY_'+x.saved_disposition;
  assert(x.disposition!=='CARRY_EXCLUDED_FROZEN_BASELINE' && x.disposition!=='CARRY_FROZEN_BASELINE_EXCLUDED','Missing baseline reservation');
  x.selected=false;x.compiler_inputs=[];x.emitted_entries=[];x.stages=[];x.strict_reports=[];x.accepted_entries=[];
  const c=counts[x.disposition]??={source_units:0,original_entries:0};c.source_units++;c.original_entries+=x.closure.length;
}
const unsaved=scoped.filter(n=>!seen.has(n));assert(unsaved.length===0,'Unrepresented owners require separate inspection');
assert(sourceRows.length===165 && scoped.length===234 && options.length===14,'Expanded scope count differs');
assert(api9.currentScopedEntries===201 && api9.savedSourceUnits===146,'Saved API v9 scope differs');
const suppliers=['org/spongepowered/configurate/CommentedConfigurationNode.class','org/spongepowered/configurate/serialize/TypeSerializer.class'];
const supplierRows=suppliers.map(entry=>({entry,original_archive_occurrences:names.filter(n=>n===entry).length,local_supplier:'No newly established genuine supplier; sealed runtime-v9 bounded search remains carry-only.'}));
assert(supplierRows.every(x=>x.original_archive_occurrences===0),'Unexpected new supplier in original archive');
const snapshots=[];
for(const p of ['com/lunarclient/apollo/option/ConfigOptions.java','com/lunarclient/apollo/option/config/Serializer.java','com/lunarclient/apollo/module/stopwatch/StopwatchModule.java','com/lunarclient/apollo/player/AbstractApolloPlayer.java']) {
  const raw='decompiled/render-complete/raw/'+p;const b=bytes(raw);const row=sourceRows.find(x=>x.source===p);
  assert(sha(b)===row.saved_source_sha256,'Explored source drift: '+p);
  write('evidence/inspection-sources/'+p,b.toString('utf8'));
  assert(sha(fs.readFileSync(path.join(OWN,'evidence/inspection-sources',p)))===sha(b),'Source snapshot differs');
  snapshots.push({raw_source:raw,snapshot:rel(path.join(OWN,'evidence/inspection-sources',p)),bytes:b.length,sha256:sha(b),selected:false,compiler_input:false});
}
assert(sourceRows.filter(x=>x.origin==='new-v10-cosmetic-options-boundary').every(x=>!x.current_owner_reserved && x.closure.every(c=>!c.reserved)), 'New owner reservation overlap');
const gate={schema:'apollo-api-options-v10-bounded-closure-gate-v1',started_utc:started,finished_utc:new Date().toISOString(),result:'FIVE_NEW_COSMETIC_OPTION_SOURCE_OWNERS_REQUIRE_INSPECTION',baseline:confirmedCounts,contributions,pending_reserved_classes:pending.length,current_conservative_reserved_entries:reserveEntries.size,current_conservative_reserved_owners:reserveOwners.size,current_scoped_owners:sourceRows.length,current_scoped_entries:scoped.length,api_inherited:{owners:146,entries:201},options_extension:{owners:options.length,entries:24},cosmetic_options_extension:{owners:5,entries:9},new_unrepresented_names:unsaved,disposition_counts:counts,original_archive_sha256:sha(jar),oracle_sha256:sha(oracle),policy:'resolved-class-structure-v1',oracle_invocations:0,target_compilers:0,target_hypotheses_used:0,optional_subset_compiles:0,transformations:0,emitted_classes:0,accepted_classes:0,seal_member_checks:sealChecks,supplier_boundary:supplierRows,source_snapshots:snapshots,source_units:sourceRows,pending_reservations:pending,confirmed_identities:[...confirmed.values()],compiler_inputs:[],compiler_commands:[],emitted_inventories:[],candidate_stages:[],strict_reports:[],limitations:['Fresh central-directory name/closure/reservation join only; saved metadata and compiler failures were not remeasured.','Five newly scoped cosmetic option owners are proposals pending original inspection, genuine compiler identity, compilation and unchanged strict verification.','No complete build, runtime verification, original source-text equality or whole-client readiness claim.'],node:{exec_path:process.execPath,version:process.version}};
write('evidence/closure-gate.json',gate);
write('evidence/input-observations.json',{schema:'current-gate-observations-v1',observations:[...pins.values()]});
console.log(JSON.stringify({result:gate.result,baseline:confirmedCounts,scope:{owners:165,entries:234},counts,seal_checks:sealChecks.length,snapshots:snapshots.length,compiler_hypotheses:0,ordinary:0,adapted:0},null,2));
