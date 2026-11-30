/* New controls mutate only in-memory metadata models, never target files. */
'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto');
const f=require('./freeze.cjs'), b=require('./bundle.cjs');
const stable=v=>v===null||typeof v!=='object'?JSON.stringify(v):Array.isArray(v)?'['+v.map(stable).join(',')+']':'{'+Object.keys(v).sort().map(k=>JSON.stringify(k)+':'+stable(v[k])).join(',')+'}';
const fingerprint=v=>crypto.createHash('sha256').update(stable(v)).digest('hex');
const clone=v=>JSON.parse(JSON.stringify(v));
function verifyAliases(rows){const seen=new Map();for(const r of rows){const k=path.resolve(f.ROOT,r.path).replaceAll('\\','/').toLowerCase();if(seen.has(k)&&seen.get(k)!==r.sha256)throw Error('Conflicting Windows alias pins');seen.set(k,r.sha256);}return seen.size;}
function run(){
  const own=p=>JSON.parse(fs.readFileSync(path.join(f.OWN,p),'utf8'));
  const evidence=own('evidence-map.json'), selection=own('selection.json'), units=own('source-unit-closures.json');
  const oldStages=b.readSaved(b.OLD+'transformation-stage-bindings.json',evidence);
  const model={
    selection,units,
    sourceCompilerBindings:b.readSaved(b.INDEX+'source-compiler-bindings.json',evidence),
    newStages:b.readSaved(b.INDEX+'operation-class-bindings.json',evidence),
    oldStages,
    compilerScopes:b.readSaved(b.INDEX+'compiler-scopes.json',evidence),
    compilerCommands:b.readSaved(b.INDEX+'compiler-command-bindings.json',evidence),
    strictReports:b.readSaved(b.INDEX+'strict-report-bindings.json',evidence),
    oldStrictReports:b.readSaved(b.OLD+'all-preserved-strict-reports.json',evidence),
    unavailableConfig:b.readSaved(b.OLD+'unavailable-config-audits.json',evidence),
    symbolicSearch:b.readSaved(b.OLD+'symbolic-search-records.json',evidence),
    largeObservation:evidence.aliases.find(r=>r.path===b.INDEX+'class-byte-observations.json'),
    counts:{ordinary:251,coordinator:196,manual:55,adapted:198,union:449,sourceVersions:364,lexicalOwners:363,complete:361,partial:3,newMatches:0},
    noPortableOrRuntimeClaim:true
  };
  const expected=Object.fromEntries(Object.entries(model).map(([k,v])=>[k,fingerprint(v)]));
  function validate(candidate){for(const[k,h]of Object.entries(expected)){if(fingerprint(candidate[k])!==h)throw Error('Immutable saved metadata drift: '+k);}return true;}
  validate(model);
  const controls=[];
  function rejects(name,key,mutate){const local={...model,[key]:clone(model[key])};mutate(local[key],local);let reason;try{validate(local);}catch(e){reason=e.message;}if(!reason)throw Error('Mutation accepted: '+name);controls.push({name,expected:'REJECT',actual:'REJECT',reason,metadataOnly:true,originalFilesMutated:false});}
  rejects('drop-an-accepted-identity','selection',v=>v.classes.pop());
  rejects('promote-concurrent-eighth-addition','selection',v=>v.classes.push({...v.classes[0],entry:'concurrent-eighth-unaccepted.class'}));
  rejects('ordinary-adapted-reclassification','selection',v=>v.classes.find(c=>c.pipeline==='adapted').pipeline='ordinary');
  rejects('fabricate-coordinator-count','counts',v=>{v.coordinator++;v.manual--;});
  rejects('rewrite-original-class-sha','selection',v=>v.classes[0].original_class_sha256='0'.repeat(64));
  rejects('flatten-actual-sixth-cycle-source-schema','selection',v=>{const c=v.classes.find(c=>c.cycle==='sixth-cycle-saved');c.source=c.compiler_source_bindings[0].source.compiled_source;delete c.compiler_source_bindings;});
  rejects('promote-historical-individual-source','units',v=>v.units.find(u=>!u.complete_source_proof&&u.carried_final_sixth_baseline).complete_source_proof=true);
  rejects('promote-network-blocklist-partial','units',v=>v.units.find(u=>!u.complete_source_proof&&!u.carried_final_sixth_baseline).complete_source_proof=true);
  rejects('remove-missing-blocklist-sibling','units',v=>{const u=v.units.find(u=>!u.complete_source_proof&&!u.carried_final_sixth_baseline);u.expected_original_owner_and_siblings=[...u.selected_identities];});
  rejects('replace-source-byte-version','units',v=>v.units[0].source_sha256='1'.repeat(64));
  rejects('erase-namespace-compiler-bridge','sourceCompilerBindings',v=>{const u=v.units.find(u=>u.source_binding!=='EXACT_SOURCE_SHA');if(!u)throw Error('No actual namespace bridge found');u.source_binding='EXACT_SOURCE_SHA';});
  rejects('drop-noop-link','newStages',v=>{v.class_links.splice(v.class_links.findIndex(x=>x.byte_identical),1);});
  rejects('erase-native-operation-witness','newStages',v=>v.class_links[0].native_audit_references=[]);
  rejects('invent-apollo-module-carry-audit','oldStages',v=>v.explicit_byte_identical_carry[0].native_audit_rows.push({fabricated:true}));
  rejects('omit-failed-compiler-scope','compilerScopes',v=>{v.scopes.splice(v.scopes.findIndex(s=>s.saved_exit!==0),1);});
  rejects('erase-numeric-failed-compiler-exit','compilerScopes',v=>delete v.scopes.find(s=>s.saved_exit!==0).saved_exit);
  rejects('truncate-complete-emitted-inventory','compilerScopes',v=>v.scopes.find(s=>s.complete_emitted_inventory.length).complete_emitted_inventory.pop());
  rejects('remove-actual-compiler-argv','compilerScopes',v=>v.scopes[0].argv=[]);
  rejects('erase-expanded-argfile-provenance','compilerCommands',v=>{const r=v.records.find(x=>x.argv_files.length);if(!r)throw Error('No genuine argfile witness');r.argv_files=[];});
  rejects('omit-strict-failed-row','strictReports',v=>{const r=v.reports.find(r=>r.results.some(x=>x.status!=='MATCH'));r.results.splice(r.results.findIndex(x=>x.status!=='MATCH'),1);});
  rejects('remove-report-limits','strictReports',v=>v.reports[0].metadata.limits=[]);
  rejects('invent-available-old-config-jsonl','unavailableConfig',v=>v.fabricatedCurrentAvailability='AVAILABLE_AND_VERIFIED');
  rejects('convert-symbolic-search-to-current-pin','symbolicSearch',v=>v.fabricatedCurrentSha256='2'.repeat(64));
  rejects('truncate-large-class-observation-object','largeObservation',v=>v.expandedBytes--);
  rejects('pretend-new-match-measurement','counts',v=>v.newMatches=1);
  rejects('invent-portable-build-runtime-claim','noPortableOrRuntimeClaim',(v,m)=>m.noPortableOrRuntimeClaim=false);
  const aliases=[{path:'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json',sha256:'a'.repeat(64)},{path:'DECOMPILED\\ROUNDTRIP-CANDIDATES\\CYCLE-INDEX-V7\\class-index.json',sha256:'a'.repeat(64)}];
  if(verifyAliases(aliases)!==1)throw Error('Consistent Windows aliases rejected');
  controls.push({name:'consistent-windows-case-slash-aliases',expected:'ACCEPT_ONE_RESOLVED_PATH',actual:'ACCEPT_ONE_RESOLVED_PATH',observations:2,resolvedPaths:1,metadataOnly:true});
  try{verifyAliases([...aliases,{...aliases[1],sha256:'b'.repeat(64)}]);throw Error('Conflicting alias accepted');}catch(e){if(e.message==='Conflicting alias accepted')throw e;controls.push({name:'conflicting-windows-alias-shas',expected:'REJECT',actual:'REJECT',reason:e.message,metadataOnly:true});}
  for(const [name,bytes]of[['class-magic',Buffer.from('cafebabe','hex')],['archive-magic',Buffer.from('504b0304','hex')],['executable-magic',Buffer.from('4d5a9000','hex')]]){
    let reason;try{f.assertText(bytes,'disguised-source.java');}catch(e){reason=e.message;}
    if(!reason)throw Error('Binary payload accepted: '+name);controls.push({name:'reject-'+name+'-as-source',expected:'REJECT',actual:'REJECT',reason,metadataOnly:true});
  }
  const materializer=require('./materialize-text.cjs');
  const check=materializer.restore(units.units[0].source_sha256,{checkOnly:true});
  controls.push({name:'new-materializer-source-readback-without-output',expected:'ACCEPT',actual:'ACCEPT',check,metadataOnly:true,writes:0});
  let unknownReason;try{materializer.restore('f'.repeat(64),{checkOnly:true});}catch(e){unknownReason=e.message;}
  if(!unknownReason)throw Error('Unknown source materialization accepted');controls.push({name:'new-materializer-unknown-source',expected:'REJECT',actual:'REJECT',reason:unknownReason,metadataOnly:true,writes:0});
  const result={schema:'verified-source-bundle-v8-new-metadata-controls',status:'PASS',count:controls.length,controls,oldFixtureExecutions:0,oldMaterializerExecutions:0,clientClassBytesParsedOrLoaded:0,sourceOrBinaryTransformations:0,passedUtc:f.now()};
  f.writeJson(path.join(f.OWN,'metadata-controls.json'),result);
  return{phase:'controls',status:'PASS',controls:controls.length};
}
module.exports={run,stable,fingerprint,verifyAliases};
