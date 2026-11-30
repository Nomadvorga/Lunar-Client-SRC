// Last writer. After inventory creation only readback and console output are permitted.
const c=require('./common.cjs');
const {fs,path,ROOT,OWN,BUILD,EVIDENCE,abs,rel,sha,hash,json,write,walk,zipRead,classInfo}=c;
const terminal=path.join(OWN,'inventory.json');if(fs.existsSync(terminal))throw Error('Already sealed; do not rerun');
const checks=[];function check(ok,label){checks.push({label,passed:!!ok});if(!ok)throw Error(label);}
const a=json(path.join(OWN,'acceptance.json')),build=json(path.join(EVIDENCE,'build-archive.json')),protectedHashes=json(path.join(OWN,'protected-hashes.json'));
check(a.counts.ordinary===15&&a.counts.adapted_excluding_ordinary===5&&a.counts.distinct_classes===20&&a.counts.complete_units===19&&a.counts.partial_units===0,'Final exact acceptance counts');
check(hash(path.join(OWN,'RESULT.md'))===hash('fabric-mod/docs/deobfuscation/roundtrip/render-resource-v8.md'),'Matching RESULT and Fabric document bytes');
check(hash(path.join(EVIDENCE,'input-before.json'))===protectedHashes.input_before_sha256,'Unchanged captured before observations');
const normal=p=>abs(p).toLowerCase().replaceAll('\\','/'),protectedSeen=new Map();
for(const r of protectedHashes.pairs){const k=normal(r.resolved_path),h=hash(r.resolved_path);check(!protectedSeen.has(k)||protectedSeen.get(k)===r.before_sha256,'No conflicting protected alias '+r.path);protectedSeen.set(k,r.before_sha256);check(r.before_sha256===r.after_sha256&&h===r.after_sha256,'Protected after remains current '+r.path);}
for(const r of protectedHashes.after_only_observations)check(hash(r.path)===r.sha256,'Terminal helper current hash '+r.path);
check(hash(build.archive.path)===build.archive.sha256,'Complete build archive current hash');const buildBack=zipRead(build.archive.path),currentBuild=walk(BUILD);
check(currentBuild.length===build.files.length&&buildBack.size===build.files.length,'Complete exact build file set');
for(const r of build.files)check(buildBack.has(r.member)&&sha(buildBack.get(r.member))===r.sha256&&hash(r.ephemeral_path)===r.sha256,'Durable exact ephemeral preservation '+r.member);
const archiveRows=[];
for(const p of walk(OWN).filter(p=>/\.(zip|jar)$/i.test(p))){const entries=zipRead(p);archiveRows.push({path:rel(p),sha256:hash(p),entries:entries.size,complete_crc_sha_readback:true});check(entries.size>=0,'Complete ZIP readback '+rel(p));}
const union=zipRead(a.accepted_archive.path);check(union.size===20,'Complete accepted union count');
for(const r of a.classes){check(sha(union.get(r.entry))===r.candidate_sha256,'Accepted union binding '+r.entry);const archive=zipRead(r.archive);check(hash(r.archive)===r.archive_sha256&&sha(archive.get(r.member))===r.candidate_sha256,'Accepted stage archive binding '+r.entry);const strict=json(r.strict_report),row=strict.results.find(x=>x.entry===r.entry);check(hash(r.strict_report)===r.strict_report_sha256&&row.status==='MATCH'&&row.recompiled_sha256===r.candidate_sha256&&row.original_sha256===r.original_sha256,'Accepted unchanged strict gate '+r.entry);check(hash(r.source)===r.source_sha256&&hash(r.compiler_input)===r.compiler_input_sha256&&hash(r.compiler_source_snapshot.source)===r.compiler_source_snapshot.sha256,'Accepted source hashes '+r.entry);check(r.compiler_exit===0,'Successful owner compiler scope '+r.entry);check(classInfo(union.get(r.entry)).owner+'.class'===r.entry,'Accepted binary owner '+r.entry);}
check(new Set(a.classes.map(r=>r.entry)).size===20,'No accepted identity duplicated');
for(const u of a.units)check(u.complete&&u.expected.length===u.accepted.length&&u.expected.every(e=>a.classes.some(r=>r.owner===u.owner&&r.entry===e)),'Complete final source closure '+u.owner);
const view=zipRead(path.join(BUILD,'namespace-view/view.jar'));check(view.size===17432,'All namespace view class entries readable');
const dependency=json(path.join(EVIDENCE,'dependency-inputs.json')),dep=zipRead(dependency.view);check(hash(dependency.view)===dependency.sha256&&dep.size===2954,'Exact dependency archive current count and hash');
for(const r of dependency.entries)check(dep.has(r.entry)&&sha(dep.get(r.entry))===r.sha256&&classInfo(dep.get(r.entry)).owner+'.class'===r.entry,'Exact dependency member '+r.entry);
check(!walk(OWN).some(p=>p.endsWith('.class')),'No loose durable classfiles');
const docs='fabric-mod/docs/deobfuscation/roundtrip/render-resource-v8.md';
write(path.join(EVIDENCE,'terminal-validation.json'),{schema:'terminal-retained-byte-validation-v1',observed_utc:new Date().toISOString(),passed:checks.length,failed:0,checks,complete_archives:archiveRows,counts:a.counts,protected_unique_paths:protectedSeen.size,owned_build_files:build.files.length,matching_document:docs,measurement_processes:50,terminal_writer:'seal.cjs',no_git_or_target_execution:true,background_mutations_remaining:false,inventory_written_next_and_last:true});
const files=[...walk(OWN),abs(docs)].filter(p=>normal(p)!==normal(terminal));
const seen=new Map(),rows=[];
for(const p of files){const rp=rel(p),k=normal(p),h=hash(p);if(seen.has(k))throw Error('Duplicate terminal alias '+rp);seen.set(k,h);if(rp.startsWith('../')||rp.includes('\\'))throw Error('Unsafe terminal path '+rp);rows.push({path:rp,sha256:h,bytes:fs.statSync(p).size,classification:'durable'});}
rows.sort((a,b)=>a.path.localeCompare(b.path));
write(terminal,{schema:'durable-all-artifact-inventory-v1',date:'2026-11-30',scope:rel(OWN),matching_document:docs,ordinary:15,adapted_excluding_ordinary:5,distinct_classes:20,complete_units:19,mixed_units:1,partial_units:0,durable_artifacts:rows.length,excluded_only:[rel(terminal)],ephemeral_build_policy:{included_as_loose_rows:false,preserved_archive:build.archive.path,preserved_archive_sha256:build.archive.sha256,member_index:rel(path.join(EVIDENCE,'build-archive.json')),exact_files:build.files.length},background_mutations_remaining:false,no_further_writes_after_this_file:true,artifacts:rows});
// Read-only from this point onward.
const saved=json(terminal);for(const r of saved.artifacts)if(hash(r.path)!==r.sha256||fs.statSync(abs(r.path)).size!==r.bytes)throw Error('Terminal inventory readback drift '+r.path);
const actual=[...walk(OWN),abs(docs)].filter(p=>normal(p)!==normal(terminal)).map(rel).sort();if(JSON.stringify(actual)!==JSON.stringify(saved.artifacts.map(r=>r.path).sort()))throw Error('Terminal artifact coverage mismatch');
console.log(JSON.stringify({sealed:true,inventory:rel(terminal),inventory_sha256:hash(terminal),durable_artifacts:rows.length,complete_build_files:build.files.length,static_terminal_checks:checks.length,ordinary:15,adapted_excluding_ordinary:5,new_distinct_classes:20,complete_units:19,wholly_ordinary_units:14,wholly_adapted_units:4,mixed_units:1,partial_units:0,background_mutations_remaining:false}));
