const c=require('./common.cjs');const{fs,path,OWN,E,BUILD,JDK,ORACLE,abs,rel,sha,hash,pin,flush,readJson,write,walk,run,zipRead,zipWrite,classInfo,stage,compare}=c;
if(fs.existsSync(path.join(E,'h1-spec.json')))throw Error('No target trial replay');
const units=readJson(path.join(E,'selection.json'),'new selected closure').selected;
const deps=readJson(path.join(E,'dependency-inputs.json'),'ordered exact classpath');
const root=path.join(BUILD,'h1'),classes=path.join(root,'classes'),sources=path.join(root,'sources'),empty=path.join(BUILD,'empty-sourcepath');
fs.mkdirSync(classes,{recursive:true});fs.mkdirSync(empty,{recursive:true});
const snapshots=units.map(u=>{const b=pin(u.compiler_input,'actual compiler source',undefined,u.compiler_input_sha256),p=path.join(sources,u.owner+'.java');fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,b);return{owner:u.owner,path:rel(p),sha256:sha(b),bytes:b.length};});
for(const[id,p,expected]of[
 ['strict-command','decompiled/roundtrip-candidates/render-resource-v8/evidence/bootstrap-strict-command.json','851e92c369447abf9ef733a23fd049309e417a55ce8ab3ca668abb7ccebc45f0'],
 ['strict-result','decompiled/roundtrip-candidates/render-resource-v8/evidence/bootstrap-strict-result.json','046b6eabb702bccf73307870f6ed7b51a846ebe3a182c3561afc5dac23d9e658'],
 ['namespace-command','decompiled/roundtrip-candidates/render-resource-v8/evidence/bootstrap-generic-command.json','1539e6eb07d1b293e82b51fa0d71b5b84a7c5a61c91cd1559d81a7945a9fdd27'],
 ['namespace-result','decompiled/roundtrip-candidates/render-resource-v8/evidence/bootstrap-generic-result.json','296b2324e415042f7cfb7fbf10197753c9c188b4ae6c6843adb09706242cf24e']
]){const b=pin(p,'sealed reused-tool compilation provenance',undefined,expected);const dest=path.join(E,'reused-tool-provenance',id+'.json');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,b);}
const toolManifest=readJson(path.join(E,'reused-offline-tools.json'),'reused static tool member identities');
const priorGeneric=readJson('decompiled/roundtrip-candidates/render-resource-v8/evidence/generic-tools.json','sealed generic-tool class identity','1c929c5356cb3f87a40a46e456951ea2881e3e1af9939bd9425b48e0dfd5ebee');
for(const r of toolManifest.retained_tools.filter(x=>x.path.includes('/generic-tools/'))){const name=path.basename(r.path),old=priorGeneric.classes.find(x=>path.basename(x.path)===name);if(!old||old.sha256!==r.sha256)throw Error('Unbound namespace tool '+name);}
run('javac-version',JDK+'/bin/javac.exe',['-version'],[JDK+'/release',JDK+'/lib/modules'],[0],'toolchain-version');
run('java-version',JDK+'/bin/java.exe',['-version'],[JDK+'/release',JDK+'/lib/modules'],[0],'toolchain-version');
const flags=['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8'];
const argv=[...flags,'-sourcepath',empty,'-classpath',deps.ordered_classpath.map(d=>abs(d.path)).join(path.delimiter),'-d',classes,...snapshots.map(x=>abs(x.path))];
const spec={id:'h1',kind:'materially new target compiler hypothesis 1 of at most 3',description:'Eight new complete unreserved render/resource source units; unchanged raw semantics plus one explicit namespace identifier import bridge; genuine local JDK17 and exact classpath with all eight selected implementations removed',target_release:17,source_units:units.map(u=>u.owner),source_snapshots:snapshots,compiler:JDK+'/bin/javac.exe',argv,expanded_arguments:argv,ordered_classpath:deps.ordered_classpath,original_sha256:hash('lunar-original.jar'),oracle_source_sha256:hash(ORACLE),policy:'resolved-class-structure-v1',source_semantic_edits:0,source_identifier_bridge:'evidence/source-identifier-bridges.json',selected_original_implementations_on_classpath:[],missing_source_parent_supplied_from_original:false,target_loading:false,tool_bootstrap_replayed:false};
write(path.join(E,'h1-spec.json'),spec);write(path.join(E,'h1-source-archive.json'),zipWrite(path.join(E,'sources/h1-actual-compiler-inputs.zip'),snapshots.map(s=>[s.owner+'.java',fs.readFileSync(abs(s.path))])));
const compileExit=run('h1-compile',JDK+'/bin/javac.exe',argv,[...deps.ordered_classpath.map(d=>d.path),...snapshots.map(x=>x.path),path.join(E,'h1-spec.json'),JDK+'/lib/ct.sym',JDK+'/lib/modules',JDK+'/release'],[0,1],'target-compiler');
const raw=stage('h1-raw',classes,units,{compiler_exit:compileExit,source_spec:'evidence/h1-spec.json'});
const report=compare('h1-raw',classes,units);
write(path.join(E,'h1-outcome.json'),{compile_exit:compileExit,emitted_classes:raw.files.length,expected_classes:raw.expected.length,missing:raw.missing,unexpected:raw.unexpected,strict:{selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved},acceptance_requires_compile_exit_zero_and_complete_closure:true});
flush();console.log(JSON.stringify({compile_exit:compileExit,emitted_classes:raw.files.length,strict:{selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved}},null,2));
