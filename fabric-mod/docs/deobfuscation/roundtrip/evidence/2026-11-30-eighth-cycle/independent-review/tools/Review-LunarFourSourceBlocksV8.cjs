'use strict';
const P=require('./LunarV8ReviewPrimitives.cjs');
const {fs,path,assert,sha,json,validSha,norm,write,zip,inventory,cache}=P;
const ROOT='decompiled/roundtrip-candidates/',TEMP='C:/Users/PC/AppData/Local/Temp/opencode/';
const ORIGINAL='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';
const configs=[['hud-modules-v8','bd65c461d73a066c356e322d1b80c77b325575d0a1f8c3dd4dc0f7070837e060',232,195],['client-session-v8','de7aa3189a62673ab3254bf756376f6c7216d847c545cbe0d7bf3b9e7264190c',142,195],['client-values-v8','3c911463aa5fe73a8dea417e2ece25fd58cd30696bf84930dde816461c2e2d99',198,212],['render-resource-v8','c337f52c37a6ea9918cc0635f82966a170f50e45caef0cabc2d77602a9577c6c',387,916]];
const allowed=new Set(configs.map(x=>x[0])),pairs=[],after=[],unavailable=[],summaries=[],reports=new Map(),accepted=[],sourceChecks=[];
function safe(p){assert(typeof p==='string'&&p.length>0,'Missing path');const r=path.relative(process.cwd(),path.resolve(p)).replaceAll('\\','/');const m=/^decompiled\/roundtrip-candidates\/([^/]+)\//.exec(r);assert(!m||!/-v9$/.test(m[1])&&m[1]!=='cycle-index-v8'&&(!/-v8$/.test(m[1])||allowed.has(m[1])),'Reference reaches active or unrelated scope: '+r);return p;}
function pin(p,h){safe(p);assert(validSha(h)&&sha(fs.readFileSync(p))===h,'Pinned bytes drift: '+p);return p;}
function pinned(p){return pin(p.path,p.sha256);}
function member(p,e,h,archiveSha){safe(p);if(archiveSha)pin(p,archiveSha);const row=zip(p).get(e);assert(row&&row.sha256===h,'Archived member SHA: '+p+' '+e);return row;}
function source(p){pinned(p);sourceChecks.push({path:p.path,sha256:p.sha256});}
function report(p,h){if(h)pin(p,h);if(reports.has(p))return reports.get(p);safe(p);const r=json(p);assert(r.policy==='resolved-class-structure-v1'&&r.target_classes_loaded_or_executed===false&&r.original_jar_sha256===ORIGINAL&&Array.isArray(r.results)&&r.selected===r.results.length&&Array.isArray(r.errors)&&r.errors.length===0,'Full strict policy/scope: '+p);const seen=new Set();for(const x of r.results){assert(!seen.has(x.entry),'Duplicate strict entry');seen.add(x.entry);}reports.set(p,r);return r;}
function row(p,e,h,o,status='MATCH',reportHash){const r=report(p,reportHash).results.find(x=>x.entry===e);assert(r&&r.status===status&&r.recompiled_sha256===h&&(!o||r.original_sha256===o),'Strict endpoint binding: '+e);if(status==='MATCH')assert(Array.isArray(r.differences)&&r.differences.length===0,'MATCH has differences');return r;}
const baseline=json(ROOT+'cycle-index-v7/class-index.json').classes;
const forbidden=new Set(baseline.map(x=>x.entry));
for(const x of json(ROOT+'apollo-public-v4/evidence/preparation.json').historicalHolderEntries)forbidden.add(typeof x==='string'?x:x.entry);
function add(entry,pipeline,original,candidate,scope){assert(!forbidden.has(entry)&&!accepted.some(x=>x.entry===entry)&&['ordinary','adapted'].includes(pipeline)&&validSha(original)&&validSha(candidate),'Novel identity partition');accepted.push({entry,pipeline,original_sha256:original,candidate_sha256:candidate,scope});}
for(const [scope,hash,count,pairCount] of configs){
 const inv=inventory(scope,hash,count);assert(inv.ignored.length===0,'Durable artifact ignored: '+inv.ignored.slice(0,5).join(', '));
 const p=json(inv.root+'protected-hashes.json'),rows=p.pairs||p.files;assert(rows.length===pairCount,'Protected observation count');
 for(const r of rows){const f=Object.fromEntries(Object.entries(r).map(([k,v])=>[k.replace(/_/g,'').toLowerCase(),v]));const b=f.beforesha256||r.expectedSha256,a=f.aftersha256||r.after?.sha256;
  assert(r.unchanged===true&&validSha(b)&&a===b,'Genuine pair drift: '+scope);const loc=safe(r.resolvedPath||r.resolved_path||r.path);assert(norm(loc)===norm(r.path),'Path alias disagrees');
  const bs=f.beforebytes??f.bytesbefore,as=f.afterbytes??f.bytesafter;assert(bs===undefined||as===undefined||bs===as,'Pair length drift');pairs.push({path:loc,beforeSha256:b,afterSha256:a,unchanged:true,nativeScope:scope,timing:r.timingClassification||r.timing_classification||r.timingQualification||'Native receipt preserves observation timing'});
 }
 const ap=p.afterOnly||p.afterOnlyObservations||p.after_only_observations||p.currentOnlyObservations||[];
 for(const r of ap){if(r.sha256===null){assert(scope==='client-values-v8'&&/WindowsApps[\\/]py\.exe/i.test(r.path)&&/UNAVAILABLE/.test(r.hashStatus),'Unexpected unhashable observation');unavailable.push({path:r.path,status:r.hashStatus,opened:false});continue;}assert(validSha(r.sha256),'Current-only SHA');after.push({path:safe(r.resolvedPath||r.path),sha256:r.sha256,nativeScope:scope,classification:'CURRENT_ONLY_NO_RETROSPECTIVE_BEFORE_GUARANTEE'});}
 summaries.push({scope,artifacts:count,genuine_pair_observations:pairCount,current_only_observations:ap.filter(x=>validSha(x.sha256)).length,terminal_inventory_sha256:hash});
}
// HUD modules: every emitted candidate stage, failed strict scope and accepted endpoint.
{
 const scope='hud-modules-v8',root=ROOT+scope+'/',a=json(root+'evidence/accepted-new-identities.json'),st=json(root+'evidence/stage-audits.json');
 assert(a.newOrdinary===0&&a.newAdapted===4&&a.accepted.length===4&&st.classes.length===28,'HUD counts');
 for(const x of st.classes){assert(x.compilerExit===0,'HUD successful compiler provenance');const p=x.output;member(p.archive,p.archiveMember,p.sha256);row(x.fullStrictReport.path,x.entry,p.sha256,x.strictResult.original_sha256,x.strictResult.status,x.fullStrictReport.sha256);}
 for(const c of a.accepted){assert(c.completeUnit===true&&!c.mixedUnit&&!c.partialUnit&&c.completeOriginalOwnedClosure.length===1&&c.completeOriginalOwnedClosure[0]===c.entry,'HUD source closure');source(c.source);source(c.compilerSnapshot);assert(c.source.sha256===c.compilerSnapshot.sha256,'HUD selected/compiled source binding');pinned(c.compiledScope);for(const s of Object.values(c.stages))member(s.archive,s.archiveMember,s.sha256);const h=c.stages.pruned.sha256;row(c.strictReport.path,c.entry,h,c.originalSha256,'MATCH',c.strictReport.sha256);add(c.entry,'adapted',c.originalSha256,h,scope);}
}
// Skin descriptor: accepted subset comes only from a complete successful compiler scope.
{
 const scope='client-session-v8',root=ROOT+scope+'/',entries=Object.values(json(root+'accepted-entries.json'));assert(entries.length===1,'Session acceptance count');
 for(const c of entries){source(c.source);source(c.compilerInput);assert(c.source.sha256===c.compilerInput.sha256&&c.completeSourceClosure.length===1&&c.completeSourceClosure[0]===c.entry,'Session source closure');const cmd=json(pinned(c.compilerReceipt));assert(cmd.numericExit===0,'Session actual compiler exit');pinned(c.compilerSpec);
  const raw=row(c.rawStrict.path,c.entry,c.stages.links[0].beforeSha256,c.original_class_sha256,'MISMATCH',c.rawStrict.sha256);row(c.finalStrict.path,c.entry,c.candidate_sha256,c.original_class_sha256,'MATCH',c.finalStrict.sha256);
  assert(c.stages.allNoopsIncluded===true&&c.stages.originalBytesProvidedToAdapter===false,'Session native stages');for(const s of c.stages.selectionStages)assert(s.byteIdentical&&s.compilerOutputSha256===s.selectedInputSha256,'Session selection is identity');for(const s of c.stages.links){assert(s.beforeSha256===raw.recompiled_sha256&&s.afterSha256===c.candidate_sha256,'Session path endpoints');member(s.inputArchive,c.entry,s.beforeSha256);member(s.outputArchive,c.entry,s.afterSha256);}add(c.entry,c.pipeline,c.original_class_sha256,c.candidate_sha256,scope);
 }
 for(const f of ['evidence/trials/01-raw/strict.json','evidence/trials/02-source-branch/strict.json'])if(fs.existsSync(root+f))report(root+f);
}
// General client values: successful six-output javac and five explicit pruning no-ops.
{
 const scope='client-values-v8',root=ROOT+scope+'/',a=json(root+'evidence/class-additions.json');assert(a.ordinary===5&&a.adaptedExcludingOrdinary===1&&a.classes.length===6,'Values counts');
 const raw=report(root+'evidence/trials/trial01/strict-raw.json'),final=report(root+'evidence/adaptations/strict-final.json');assert(raw.selected===6&&raw.matched===5&&final.selected===6&&final.matched===6,'Values full scopes');
 const frame=json(root+'evidence/adaptations/frame-report.json');assert(frame.protected_inputs_unchanged===true&&frame.original_code_or_frames_consulted===false&&frame.target_class_loading_or_execution===false&&frame.classes.length===6,'Values frame guards');
 for(const c of a.classes){source(c.source);assert(c.source.sourceEqualsCompilerInput===true&&c.source.namespaceBridge==='IDENTITY_NOOP'&&c.source.sha256===c.source.rawSha256&&c.sourceUnitComplete===true&&c.authenticCompilerEvidence.exitCode===0&&c.authenticCompilerEvidence.successfulCompleteScope===true&&c.authenticCompilerEvidence.registeredCoordinatorReport===false,'Values source/compiler origin');
  const f=frame.classes.find(x=>x.entry===c.entry);assert(f&&f.input_sha256===c.nativeRawCandidateSha256&&f.output_sha256===c.candidateSha256&&f.only_stackmap_attribute_bytes_and_lengths_changed===true&&f.idempotent===true,'Values native per-class frame link');
  member(c.nativeArchive,c.entry,c.nativeRawCandidateSha256,c.nativeArchiveSha256);member(c.finalArchive,c.entry,c.candidateSha256,c.finalArchiveSha256);row(root+'evidence/adaptations/strict-final.json',c.entry,c.candidateSha256,c.originalClassSha256);if(c.pipeline==='ordinary')assert(c.nativeRawCandidateSha256===c.candidateSha256&&c.classStages.frameStageDisposition==='NOOP','Ordinary candidate changed');add(c.entry,c.pipeline,c.originalClassSha256,c.candidateSha256,scope);
 }
}
// Resource stages preserve separate compiler scopes, source namespace bridges and mixed units.
{
 const scope='render-resource-v8',root=ROOT+scope+'/',a=json(root+'acceptance.json'),line=json(root+'evidence/stage-lineage.json');assert(a.classes.length===20&&a.units.length===19&&a.aggregate_is_single_compiler_scope===false&&a.authentic_coordinator_invoked===false,'Resource acceptance qualification');
 for(const s of line.stages){pin(s.inventory,s.inventory_sha256);pinned(s.archive);const inv=json(s.inventory);const members=inv.classes||inv.entries;assert(Array.isArray(members),'Resource emitted inventory');for(const c of members){const e=c.entry||c.name;member(s.archive.path,e,c.sha256);}if(s.summary){const p=s.summary.strict_report,h=s.summary.strict_sha256;if(p&&h){const r=report(p,h);for(const c of members){const rr=r.results.find(x=>x.entry===(c.entry||c.name));assert(rr&&rr.recompiled_sha256===c.sha256,'Resource stage whole emission/report binding');}}}}
 for(const c of a.classes){pin(c.source,c.source_sha256);pin(c.compiler_input,c.compiler_input_sha256);pin(c.compiler_spec,c.compiler_spec_sha256);assert(c.compiler_exit===0&&c.strict_status==='MATCH','Resource compiler/strict exit');const id=c.accepted_stage==='final-ordinary-raw'?'final-ordinary':c.compiler_hypothesis;assert(json(root+'evidence/'+id+'-compile-result.json').exit_code===0,'Resource actual compiler receipt');
  member(c.compiler_source_archive,c.owner+'.java',c.compiler_source_snapshot.sha256,c.compiler_source_archive_sha256);assert(c.compiler_input_sha256===c.compiler_source_snapshot.sha256,'Resource actual compiler snapshot');if(c.source_sha256!==c.compiler_input_sha256)assert(Array.isArray(c.namespace_bridge)&&c.namespace_bridge.length>0,'Missing explicit source/compiler namespace bridge');
  member(c.archive,c.member,c.candidate_sha256,c.archive_sha256);row(c.strict_report,c.entry,c.candidate_sha256,c.original_sha256,'MATCH',c.strict_report_sha256);add(c.entry,c.classification,c.original_sha256,c.candidate_sha256,scope);
 }
 for(const u of a.units){assert(u.complete===true&&JSON.stringify([...u.expected].sort())===JSON.stringify([...u.accepted].sort()),'Resource whole source closure');for(const e of u.expected)assert(a.classes.some(c=>c.entry===e),'Unaccepted resource source member');}
}
assert(accepted.length===31&&accepted.filter(x=>x.pipeline==='ordinary').length===20&&pairs.length===1518&&after.length===54&&unavailable.length===1,'Four block derived totals');
const out=TEMP+'four-source-blocks-v8-main-';
for(const suffix of ['pair-projection.json','after-only-projection.json','review.json'])assert(!fs.existsSync(out+suffix),'Do not overwrite completed main review');
write(out+'pair-projection.json',{schema:'main-classified-genuine-pairs-v8',pairs});write(out+'after-only-projection.json',{schema:'main-classified-current-only-v8',observations:after,unavailable_not_opened:unavailable});
const result={schema:'main-four-source-blocks-v8-review',status:'SOURCE_ARCHIVE_REPORT_BINDINGS_REVIEWED',scopes:summaries,ordinary:20,adapted:11,distinct:31,complete_source_units:30,mixed_source_units:1,genuine_pair_observations:pairs.length,current_only_observations:after.length,unavailable_not_opened:unavailable,archive_containers_readback:cache.size,full_strict_reports_readback:reports.size,accepted,source_checks:sourceChecks,development_notes:['Two earlier metadata-only filename guesses failed before writes or hash suites; actual native filenames are used.','First reviewer execution treated a native inventory path string as a pin object and stopped before projection writes or hash suites; corrected by preserving the actual path plus inventory_sha256 fields.'],compiler_oracle_transformations_replayed:false,hash_suites_required_separately:true};write(out+'review.json',result);
console.log(JSON.stringify({status:result.status,ordinary:20,adapted:11,distinct:31,genuine_pair_observations:pairs.length,current_only_observations:after.length,archive_containers:cache.size,full_reports:reports.size,projection_prefix:out}));
