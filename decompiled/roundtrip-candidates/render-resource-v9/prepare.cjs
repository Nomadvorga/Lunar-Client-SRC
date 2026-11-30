const c=require('./common.cjs');const{fs,path,ROOT,OWN,E,BUILD,JDK,ORACLE,abs,rel,sha,hash,pin,flush,readJson,write,walk,zipRead,zipWrite,classInfo}=c;
if(fs.existsSync(path.join(E,'selection.json')))throw Error('No preparation replay');
fs.mkdirSync(BUILD,{recursive:true});
const rows=readJson(path.join(E,'preflight.json'),'owned preflight').candidates;
const chosen=[0,1,3,4,5,6,7,8].map(i=>rows[i]);
const reservation=readJson('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json','final conservative exclusions');
const v8=readJson('decompiled/roundtrip-candidates/render-resource-v8/evidence/selection.json','entire selected v8 scope reserved','723125f6950a25232e592a862bfee64ca1ba825dad9a96af536ac0d278d93a4f');
const denied=new Set([...reservation.reserved_owners,...reservation.reserved_entries.map(n=>n.replace(/(?:\$.*)?\.class$/,'')),...v8.selected.map(u=>u.owner),...v8.preflight.map(u=>u.owner)]);
for(const u of chosen){
 if(denied.has(u.owner)||u.status!=='STATIC_PREFLIGHT_ONLY'||!u.original_closure.length)throw Error('Blocked owner '+u.owner);
 for(const r of u.original_closure){if(r.info.major!==61||[...r.info.attributes,...r.info.fields.flatMap(x=>x.attributes),...r.info.methods.flatMap(x=>x.attributes)].some(a=>a==='Record'||/TypeAnnotations$/.test(a)))throw Error('Unsupported target '+r.entry);}
 const b=pin(u.raw,'selected raw source',undefined,u.sha256);const dest=path.join(OWN,'sources',u.owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,b);u.source=rel(dest);u.source_sha256=sha(b);delete u.text;
}
pin('lunar-original.jar','original','before-class-bytes-consumed','6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const original=zipRead('lunar-original.jar'),selected=new Set(chosen.flatMap(u=>u.original_closure.map(r=>r.entry)));
write(path.join(E,'original-selected-archive.json'),zipWrite(path.join(E,'classes/original-selected.zip'),[...selected].map(n=>[n,original.get(n)])));
write(path.join(E,'raw-source-archive.json'),zipWrite(path.join(E,'sources/raw-source-units.zip'),chosen.map(u=>[u.owner+'.java',fs.readFileSync(abs(u.source))])));
const configPath='decompiled/roundtrip-candidates/render-resource-v8/evidence/namespace-config.json';
const config=readJson(configPath,'sealed namespace mapping reused; not regenerated','2e9eebb5d5cce64cef82cede547c138f624848eea49e7173e83c4c774eca5f90');
const archivePath='decompiled/roundtrip-candidates/render-resource-v8/evidence/classes/complete-build-snapshot.zip';
pin(archivePath,'sealed complete archive containing offline tools and canonical checked namespace view','before-member-extraction','f998bb49f6abe6f42ef07efd18ca8730ba4ca15ec63d906967225708203c63a2');
const archive=zipRead(archivePath),members=[...archive.keys()];
const viewMember=members.find(n=>n.endsWith('namespace-view/view.jar'));if(!viewMember)throw Error('Missing saved namespace view');
if(sha(archive.get(viewMember))!=='0d0840cf0c0a9542c1e77263f9eab6d18d1ddd7545afd5751320e2f4e7c6f004')throw Error('Saved view SHA');
const saved=path.join(BUILD,'reused-namespace-base.jar');fs.writeFileSync(saved,archive.get(viewMember));
const view=zipRead(saved),aliases=new Map(config.aliases.map(a=>[a.original,a.temporary]));
if(chosen.some(u=>aliases.has(u.owner)))throw Error('Selected source itself aliased');
const excluded=[...selected].map(n=>(aliases.get(n.slice(0,-6))||n.slice(0,-6))+'.class');
for(const n of excluded){if(!view.delete(n))throw Error('Missing selected exclusion '+n);}
if(view.size!==17432-selected.size)throw Error('Namespace scope count');
const dependencyView=zipWrite(path.join(E,'dependencies/nonselected-namespace-inputs.zip'),[...view]);
const retainedTools=[];
for(const[n,b]of archive){
 const match=n.match(/(?:^|\/)(tools|generic-tools)\/(.+\.class)$/);if(!match)continue;
 if(match[1]==='tools'&&!/^(RecoveredClassVerifier|FactExport)(?:\$|\.class)/.test(match[2]))continue;
 if(match[1]==='generic-tools'&&!/^CompilationNamespaceView(?:\$|\.class)/.test(match[2]))continue;
 const dest=path.join(BUILD,match[1],match[2]);fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,b);retainedTools.push({archive_member:n,path:rel(dest),sha256:sha(b),bytes:b.length});
}
if(!retainedTools.some(x=>x.path.endsWith('/tools/RecoveredClassVerifier.class'))||!retainedTools.some(x=>x.path.endsWith('/generic-tools/CompilationNamespaceView.class')))throw Error('Missing reusable offline tool classes');
const auditMembers=members.filter(n=>n.startsWith('namespace-view/')&&!n.endsWith('view.jar'));
for(const n of auditMembers){const dest=path.join(E,'reused-namespace-audit',n.slice('namespace-view/'.length));fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,archive.get(n));}
write(path.join(E,'reused-offline-tools.json'),{source_archive:archivePath,source_archive_sha256:hash(archivePath),retained_tools:retainedTools,namespace_view_member:viewMember,namespace_view_sha256:sha(archive.get(viewMember)),audit_members:auditMembers.map(n=>({entry:n,sha256:sha(archive.get(n)),bytes:archive.get(n).length})),tool_compilation_replayed:false,namespace_build_replayed:false});
const oldDeps='decompiled/roundtrip-candidates/render-resource-v8/evidence/dependency-inputs.json';
const deps=readJson(oldDeps,'sealed external exact-entry provenance','d64e76b90812c5f4858c0f97861be44e35a66e79f947d4f81aa619f3437f8a07');
pin(deps.view,'sealed exact-entry compiler dependencies','before-classpath-use',deps.sha256);
const external=zipRead(deps.view),donors=new Map(),donorHashes=new Map();
for(const d of deps.donors){pin(d.path,'genuine external donor container','before-entry-revalidation',d.sha256);donors.set(d.path,zipRead(d.path));donorHashes.set(d.path,d.sha256);}
const verified=[];
for(const r of deps.entries){
 const donor=donors.get(r.donor),b=external.get(r.entry);if(!donor||!b||!donor.has(r.entry)||sha(b)!==r.sha256||sha(donor.get(r.entry))!==r.sha256||classInfo(b).owner+'.class'!==r.entry||original.has(r.entry)||view.has(r.entry))throw Error('External identity/collision '+r.entry);
 if([...donor.keys()].some(n=>/^META-INF\/versions\/\d+\//.test(n)&&n.replace(/^META-INF\/versions\/\d+\//,'')===r.entry))throw Error('Ambiguous multi-release '+r.entry);
 verified.push({...r,container_sha256:donorHashes.get(r.donor),checked_utc:new Date().toISOString(),duplicate_entries_rejected_by_reader:true});
}
if(external.size!==verified.length)throw Error('Unexpected external view member');
const extOut=path.join(E,'dependencies/exact-external-inputs.zip');fs.mkdirSync(path.dirname(extOut),{recursive:true});fs.copyFileSync(abs(deps.view),extOut);
write(path.join(E,'dependency-inputs.json'),{ordered_classpath:[{path:dependencyView.path,sha256:dependencyView.sha256,entries:dependencyView.entries.length,role:'inherited canonical namespace view; every selected implementation excluded'},{path:rel(extOut),sha256:hash(extOut),entries:external.size,role:'unchanged genuine external entries'}],original_selected_entries_on_classpath:[],missing_source_parents_supplied_from_original:[],selected_exclusion:excluded,namespace_config:{path:configPath,sha256:hash(configPath),aliases:config.aliases.length},namespace_lineage:{archive:archivePath,member:viewMember,sha256:sha(archive.get(viewMember)),filtered_view:dependencyView},external_entries:verified,donors:deps.donors,excluded_ambiguous_owners:deps.excluded_ambiguous_owners,whole_external_donor_on_classpath:false,multi_release_alternatives_rejected:true});
const owners=new Set([...original.keys()].filter(n=>n.endsWith('.class')).map(n=>n.slice(0,-6))),sourceOwners=new Map([...owners].map(o=>[o.replaceAll('/','.').replaceAll('$','.'),o]));
const bridges=[];
for(const u of chosen){
 const raw=fs.readFileSync(abs(u.source),'utf8'),changes=[];
 const result=raw.replace(/\/\*[\s\S]*?\*\/|\/\/[^\r\n]*|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*)*/g,(token,offset)=>{
  if(token.startsWith('/')||token.startsWith('"')||token.startsWith("'")||/\bpackage\s+$/.test(raw.slice(Math.max(0,offset-15),offset)))return token;
  let p=token,owner;while(p.includes('.')){if(sourceOwners.has(p)){owner=sourceOwners.get(p);break;}p=p.slice(0,p.lastIndexOf('.'));}
  if(!owner||!aliases.has(owner))return token;
  const replacement=aliases.get(owner).replaceAll('/','.').replaceAll('$','.')+token.slice(p.length);changes.push({offset,original:token,replacement,binary_owner:owner});return replacement;
 });
 const dest=path.join(OWN,'compiler-inputs/h1',u.owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,result);
 bridges.push({owner:u.owner,raw:u.raw,raw_sha256:u.sha256,source:u.source,source_sha256:u.source_sha256,compiler_input:rel(dest),compiler_input_sha256:hash(dest),identifier_changes:changes,semantic_source_changes:0});u.compiler_input=rel(dest);u.compiler_input_sha256=hash(dest);
}
write(path.join(E,'source-identifier-bridges.json'),{config_path:configPath,config_sha256:hash(configPath),package_comments_literals_preserved:true,units:bridges});
for(const p of [JDK+'/bin/javac.exe',JDK+'/bin/java.exe',JDK+'/bin/javap.exe',JDK+'/bin/server/jvm.dll',JDK+'/bin/java.dll',JDK+'/bin/jimage.dll',JDK+'/bin/jli.dll',JDK+'/lib/modules',JDK+'/lib/ct.sym',JDK+'/release'])pin(p,'actual installed JDK implementation/platform','before-any-JDK-child');
pin(ORACLE,'unchanged frozen strict oracle','before-offline-tool-execution','cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
pin('fabric-mod/tools/deobfuscation/CompilationNamespaceView.java','unchanged namespace restoration tool','before-offline-tool-execution','ae4d90d535e32b2c04692029a92a0fb256f3d70f2495408e9b1bf2ebff4e64a8');
write(path.join(E,'selection.json'),{schema:'render-resource-v9-selected-v1',hypothesis_budget:3,optional_preregistered_passing_subset_budget:1,confirmed_baseline:{ordinary:254,adapted:199,union:453,whole_client_readiness:'UNKNOWN'},reserved_check:{reservation_sha256:hash('decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json'),extra_v8_entire_scope_sha256:hash('decompiled/roundtrip-candidates/render-resource-v8/evidence/selection.json'),denied_owner_count:denied.size,overlap:[]},selected:chosen,source_unit_count:chosen.length,original_class_count:selected.size,preflight_exclusions:[{owner:rows[2].owner,reason:'unsupported original RuntimeInvisibleTypeAnnotations; not a selected target; genuine dependency metadata only'},{owner:rows[9].owner,reason:'major-52 shaded general-purpose stream wrapper; outside selected render contracts'}],known_failures_retried:[],source_parent_policy:'All selected interfaces have no declared internal superclass or superinterface. Selected error source extends only java.lang.AbstractMethodError. No selected original implementation is on the compiler classpath.'});
flush();console.log(JSON.stringify({selected_units:chosen.length,original_classes:selected.size,source_identifier_changes:bridges.reduce((n,u)=>n+u.identifier_changes.length,0),namespace_entries:view.size,external_entries:external.size,retained_offline_tool_classes:retainedTools.length},null,2));
