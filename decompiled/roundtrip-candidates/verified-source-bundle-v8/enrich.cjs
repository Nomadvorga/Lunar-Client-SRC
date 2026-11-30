/* Further metadata readback and representation classification; no measurements. */
'use strict';
const fs=require('fs'),path=require('path'),util=require('util');
const f=require('./freeze.cjs'),b=require('./bundle.cjs');
const fail=(c,m)=>{if(!c)throw Error(m);};
function run(){
  const read=p=>JSON.parse(fs.readFileSync(path.join(f.OWN,p),'utf8'));
  const map=read('evidence-map.json'), sourceMap=read('source-payload-map.json'), units=read('source-unit-closures.json'), selection=read('selection.json');
  const legacy=b.readSaved(b.OLD+'payload-map.json',map);
  const direct=new Map(map.aliases.filter(r=>!r.member).map(r=>[r.path,r]));
  const members=new Map(map.aliases.filter(r=>r.member).map(r=>[r.path+'!'+r.member,r]));
  const legacyRows=legacy.aliases.map(r=>{const object=direct.get(b.OLD+r.payload);fail(object,'Missing preceding payload alias: '+r.payload);fail(object.expandedSha256===r.sha256,'Preceding payload exact SHA drift');return{...r,preservedRepresentation:object,classification:'saved-legacy-alias-not-a-new-current-original-path-pin'};});
  f.writeJson(path.join(f.OWN,'legacy-path-map.json'),{schema:'verified-source-bundle-v8-complete-legacy-aliases',aliases:legacyRows});
  const legacyByPath=new Map(legacyRows.map(r=>[r.path+(r.member?'!'+r.member:''),r]));
  function savedBytes(file,member){const row=(member?members.get(file+'!'+member):direct.get(file))||legacyByPath.get(file+(member?'!'+member:''))?.preservedRepresentation;fail(row,'Missing exact text representation: '+file+(member?'!'+member:''));return b.objectBytes(row);}
  function jsonAt(bytes,pointer,line){let j;if(line){const lines=bytes.toString('utf8').replace(/^\uFEFF/,'').split(/\r?\n/);j=JSON.parse(lines[line-1]);}else j=JSON.parse(bytes.toString('utf8').replace(/^\uFEFF/,''));if(pointer)for(const k of pointer.replace(/^\//,'').split('/').map(s=>s.replaceAll('~1','/').replaceAll('~0','~')))j=j[k];return j;}
  const native=b.readSaved(b.INDEX+'operation-class-bindings.json',map);
  const nativeChecks=[];
  for(const row of native.native_audit_records){
    const bytes=savedBytes(row.receipt.path,row.receipt.member), raw=jsonAt(bytes,row.pointer,row.line);
    fail(util.isDeepStrictEqual(raw,row.native_record),'Native audit pointer/line differs: '+row.receipt.path+' '+row.pointer+' '+row.line);
    nativeChecks.push({receipt:row.receipt,pointer:row.pointer,line:row.line,nativeRecordSha256:f.sha(Buffer.from(JSON.stringify(raw))),exactNativeRecordChecked:true});
  }
  const oldStages=b.readSaved(b.OLD+'transformation-stage-bindings.json',map);
  const oldLinks=oldStages.chains.flatMap(c=>c.operations.flatMap(o=>o.classes));
  fail(oldLinks.length===215&&oldLinks.filter(x=>x.byte_identical).length===104,'Preceding native graph count');
  fail(oldLinks.filter(x=>x.native_audit_rows.length>0).length===214,'Preceding audited native count');
  fail(oldStages.explicit_byte_identical_carry.length===1&&oldStages.explicit_byte_identical_carry[0].native_audit_rows.length===0,'Invented carried Apollo audit');
  f.writeJson(path.join(f.OWN,'native-audit-readback.json'),{schema:'verified-source-bundle-v8-native-metadata-readback',status:'PASS',seventhNativeAuditReferencesChecked:nativeChecks.length,seventhLinks:289,seventhNativeAuditedLinks:289,seventhNoops:130,checks:nativeChecks,precedingLinks:215,precedingAudited:214,precedingNoops:104,explicitApolloModuleCarry:oldStages.explicit_byte_identical_carry,qualification:'Duplicate receipt references are checked as references, not counted as distinct transformations. No old code is executed.'});
  const acceptance=b.readSaved('decompiled/roundtrip-candidates/render-resource-v7/acceptance.json',map);
  const bridged=b.readSaved(b.INDEX+'source-compiler-bindings.json',map).units.filter(r=>r.source_binding!=='EXACT_SOURCE_SHA');
  const bridges=[];
  for(const row of bridged){
    const unit=acceptance.source_units.find(u=>u.owner===row.owner), ns=unit.namespace_source;
    const source=savedBytes(row.source.path), compiler=savedBytes(ns.source);
    fail(f.sha(source)===row.source.sha256&&f.sha(compiler)===ns.source_sha256,'Namespace byte identity');
    fail(row.source.sha256!==ns.source_sha256,'Namespace identity falsely collapsed');
    for(const edit of ns.namespace_identifier_changes){fail(source.toString('utf8').slice(edit.offset,edit.offset+edit.original.length)===edit.original,'Saved native source identifier offset differs');fail(compiler.toString('utf8').includes(edit.replacement),'Native compiler identifier missing');}
    const command=b.readSaved(row.successful_compiler_scopes[0].native_commands[0].path,map);
    const argvInputs=command.inputs.filter(x=>x.sha256===ns.source_sha256);
    fail(argvInputs.length>0,'Namespace compiler command input pin missing');
    bridges.push({owner:row.owner,selectedSource:row.source,namespaceCompilerSource:ns,actualCompilerSourcePins:argvInputs,actualCompilerCommand:row.successful_compiler_scopes[0].native_commands[0],nativeAcceptanceReceipt:row.native_unit_provenance,selectedSourcePayload:sourceMap.objects.find(x=>x.sha256===row.source.sha256).object,compilerSourcePayload:sourceMap.objects.find(x=>x.sha256===ns.source_sha256).object,byteExactBothRepresentations:true,sourceTransformationPerformedNow:false});
  }
  fail(bridges.length===2,'Expected two native namespace source bridges');
  f.writeJson(path.join(f.OWN,'namespace-source-bridges.json'),{schema:'verified-source-bundle-v8-source-versus-compiler-input',bridges,qualification:'Saved native identifier bridges are preserved and bound to exact separately hashed byte versions. New source transformations: zero.'});
  const rolesByHash=new Map();
  for(const row of map.aliases.filter(r=>r.object?.endsWith('.java'))){
    const name=row.path+(row.member?'!'+row.member:''), roles=rolesByHash.get(row.sha256)||new Set();
    if(name.includes('/render-complete/raw/'))roles.add('raw-decompiler-source-snapshot');
    if(name.includes('/render-complete/readable/'))roles.add('readable-decompiler-source-snapshot');
    if(name.includes('/namespace-sources/'))roles.add('native-namespace-compiler-source-representation');
    if(name.includes('/compiler-sources/'))roles.add('saved-compiler-source-representation');
    if(/(helper|\/tools\/|Verifier\.java|FactsV7\.java)/i.test(name))roles.add('tool-or-helper-source-proof');
    if(name.includes('/evidence/')||name.includes('/sources/')||name.includes('/src/')||name.includes('/sources-trial-'))roles.add('saved-source-or-evidence-snapshot');
    if(name.startsWith(b.OLD))roles.add('preceding-source-bundle-byte-object');
    rolesByHash.set(row.sha256,roles);
  }
  for(const row of sourceMap.objects){row.representationRoles=[...(rolesByHash.get(row.sha256)||new Set())];if(row.classification==='selected-compiler-source-version')row.representationRoles.unshift('selected-source-byte-version');}
  f.writeJson(path.join(f.OWN,'source-payload-map.json'),sourceMap);
  const oldReports=b.readSaved(b.OLD+'all-preserved-strict-reports.json',map), oldChecks=[], allReports=new Map();
  for(const row of oldReports.reports){
    const bytes=savedBytes(b.OLD+row.payload), j=JSON.parse(bytes);
    fail(f.sha(bytes)===row.sha256,'Preceding full strict report hash');
    const failed=j.results.filter(r=>r.status!=='MATCH');
    const recorded=oldReports.nonmatch_observations.filter(r=>r.report_sha256===row.sha256).map(r=>r.result);
    fail(util.isDeepStrictEqual(failed,recorded),'Preceding failed observations omitted');
    oldChecks.push({sha256:row.sha256,selected:j.results.length,failedRows:failed.length,errors:j.errors||[],limits:j.limits||[],allOriginalPreservedReportBytesChecked:true});
    allReports.set(row.sha256,{sha256:row.sha256,selected:j.results.length,failedRows:failed.length});
  }
  const newReports=b.readSaved(b.INDEX+'strict-report-bindings.json',map);
  for(const row of newReports.reports)allReports.set(row.full_source_sha256,{sha256:row.full_source_sha256,selected:row.results.length,failedRows:row.results.filter(x=>x.status!=='MATCH').length});
  fail(oldChecks.length===199&&oldChecks.reduce((n,r)=>n+r.failedRows,0)===403,'Preceding strict results count');
  f.writeJson(path.join(f.OWN,'complete-strict-report-readback.json'),{schema:'verified-source-bundle-v8-all-strict-reports',status:'PASS',precedingDirectDistinctReports:199,precedingFailedObservations:403,precedingChecks:oldChecks,seventhRepresentations:78,seventhSelectedRows:newReports.reports.reduce((n,r)=>n+r.results.length,0),seventhFailedObservations:newReports.reports.reduce((n,r)=>n+r.results.filter(x=>x.status!=='MATCH').length,0),combinedDistinctReportByteObjects:allReports.size,combinedDistinctReportBytes:[...allReports.values()],qualification:'Report representation counts and failed observation rows are not distinct classes, compiler executions, or new measurements. Caps/truncated fact strings and missing historical unselected original-only membership arrays are not reconstructed.'});
  const pip=new Map(selection.classes.map(c=>[c.entry,c.pipeline])), completeGroups={};
  for(const u of units.units.filter(x=>x.complete_source_proof)){const k=[...new Set(u.expected_original_owner_and_siblings.map(e=>pip.get(e)))].sort().join('+');completeGroups[k]=(completeGroups[k]||0)+1;}
  const legacyCompleteWitness=b.readSaved('decompiled/roundtrip-candidates/verified-source-bundle-v6/complete-source-unit-closures.json',map).units[157];
  f.writeJson(path.join(f.OWN,'qualifications.json'),{schema:'verified-source-bundle-v8-qualified-freeze',completeVersionGroupsByLedgerSiblingPipeline:completeGroups,mixedCompleteSourceVersions:completeGroups['adapted+ordinary'],individualOnly:units.units.filter(x=>!x.complete_source_proof),historicalCompleteClosureWithPartialIdentitySelection:{sourceSha256:legacyCompleteWitness.source_sha256,witness:legacyCompleteWitness,qualification:'The saved fully matching compiled closure contains outer plus anonymous sibling, while only the outer contributes through this source byte version in the distinct identity ledger. The older anonymous-only source version remains partial. No native completeness flag was rewritten.'},sixthCycleCarriedRecords:{count:97,actualSourceSchema:'compiler_source_bindings[].source.compiled_source',ordinarySourceFieldAssumed:false},priorQualifications:b.readSaved(b.OLD+'qualifications.json',map),seventhScopeQualifications:b.readSaved(b.INDEX+'scope-qualifications.json',map),unavailableConfigAudits:b.readSaved(b.OLD+'unavailable-config-audits.json',map),namespaceSourceVersusCompilerBridges:'namespace-source-bridges.json',historicalClaimTiming:'Every historical pin keeps its original role and date; current freeze pins attest only this evidence-read interval.',limits:['Frozen final seventh baseline only; concurrent eighth additions, 92 historical metadata-restored holders and separate WebOSR identities excluded.','Class structural MATCH is not original source-text identity, a portable standalone build, JVM verification, dependency/runtime closure, linking, authentication/network/native execution, behavior or pixel parity.','A compiler failure with matching outputs remains a failed whole compiler scope; explicit prior HUD owned-unit qualifications remain.','Four old configuration inverse-audit JSONL streams remain UNAVAILABLE, unverified and unreconstructed. Symbolic searches remain observations, not current-byte file pins.','Exact source, raw/readable source representations, actual compiler-input source bytes, namespace bridges and helper source evidence are separately classified; supplementary source presence grants no acceptance.']});
  return{phase:'enrich',status:'PASS',seventhNativeAuditReferences:nativeChecks.length,oldReports:oldChecks.length,namespaceBridges:bridges.length,combinedDistinctReports:allReports.size,completeGroups};
}
module.exports={run};
