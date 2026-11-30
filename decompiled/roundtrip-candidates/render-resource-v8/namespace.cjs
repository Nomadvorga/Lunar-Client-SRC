const c=require('./common.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,abs,rel,sha,hash,json,write,walk,pin,run,zipRead,zipWrite,classInfo}=c;
if(fs.existsSync(path.join(EVIDENCE,'namespace-source-provenance.json')))throw Error('Already prepared');
const prior='decompiled/roundtrip-candidates/render-resource-v7/evidence/dependency-inputs.json';
const dependency=json(prior);pin([dependency.view,...dependency.donors.map(r=>r.path)]);
const view=zipRead(dependency.view),original=zipRead('lunar-original.jar');
if(hash(dependency.view)!==dependency.sha256||view.size!==dependency.entries.length)throw Error('Prior exact entry view changed');
const donors=new Map(dependency.donors.map(r=>{if(hash(r.path)!==r.sha256)throw Error('Donor hash');return[r.path,zipRead(r.path)];}));
const entries=[];
function check(entry,b,donor,expected){
 const d=donors.get(donor);if(!d||!d.has(entry)||sha(b)!==sha(d.get(entry))||(expected&&sha(b)!==expected))throw Error('Donor entry mismatch '+entry);
 if(classInfo(b).owner+'.class'!==entry||original.has(entry)||entries.some(r=>r.entry===entry))throw Error('Owner collision '+entry);
 if([...d.keys()].some(k=>/^META-INF\/versions\/\d+\//.test(k)&&k.replace(/^META-INF\/versions\/\d+\//,'')===entry))throw Error('Multi-release ambiguity '+entry);
 entries.push({entry,donor,sha256:sha(b),bytes:b.length,unchanged_donor_entry:true,binary_owner_checked:true,multi_release_alternatives:0});
}
for(const r of dependency.entries)check(r.entry,view.get(r.entry),r.donor,r.sha256);
const extra='com/moonsworth/lunar/ichor/util/RRHICHRIRRRCORIIIOICHIOIROCCRO.class';
if(!view.has(extra)){
 const suppliers=[...donors].filter(([p,m])=>m.has(extra));if(suppliers.length!==1)throw Error('Nonunique factory annotation supplier');
 const [donor,map]=suppliers[0];check(extra,map.get(extra),donor);view.set(extra,map.get(extra));
}
const receipt=zipWrite(path.join(EVIDENCE,'dependencies/exact-compile-inputs.zip'),[...view]);
write(path.join(EVIDENCE,'dependency-inputs.json'),{view:receipt.path,sha256:receipt.sha256,entry_count:entries.length,entries,donors:dependency.donors,excluded_ambiguous_owners:dependency.excluded_ambiguous_owners,complete_readback:true,whole_donor_on_classpath:false,source_view:{path:prior,sha256:hash(prior)},extra_factory_annotation:extra});
const tool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',prune='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java';
const asms=['decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'];
pin([tool,prune,...asms]);
const asmEntries=[],seen=new Set();
for(const p of asms){const zip=zipRead(p);for(const[n,b]of zip)if(n.endsWith('.class')&&n!=='module-info.class'){
 if(/^META-INF\/versions\//.test(n)||[...zip.keys()].some(k=>/^META-INF\/versions\/\d+\//.test(k)&&k.replace(/^META-INF\/versions\/\d+\//,'')===n)||seen.has(n)||classInfo(b).owner+'.class'!==n)throw Error('ASM owner/MR collision');
 seen.add(n);asmEntries.push({donor:rel(p),entry:n,sha256:sha(b),bytes:b.length});
}}
write(path.join(EVIDENCE,'generic-tool-inputs.json'),{asms:asms.map(p=>({path:rel(p),sha256:hash(p)})),entries:asmEntries,not_target_classpath:true});
const tools=path.join(BUILD,'generic-tools');
run('bootstrap-generic',JDK+'/bin/javac.exe',['--release','17','-proc:none','-g:none','-classpath',asms.map(abs).join(path.delimiter),'-d',tools,abs(tool),abs(prune)],[tool,prune,...asms]);
const toolcp=[tools,...asms.map(abs)].join(path.delimiter);
write(path.join(EVIDENCE,'generic-tools.json'),{tools:rel(tools),toolcp,asms,sources:[tool,prune].map(p=>({path:p,sha256:hash(p)})),classes:walk(tools).map(p=>({path:rel(p),sha256:hash(p)}))});
const owners=new Set([...original.keys()].filter(n=>n.endsWith('.class')).map(n=>n.slice(0,-6))),blockers=new Set();
for(const o of owners){let p=o;while(p.includes('/')){p=p.slice(0,p.lastIndexOf('/'));if(owners.has(p))blockers.add(p);}}
const aliases=[];
for(const[i,o]of [...blockers].sort().entries()){const temporary='recovery/renderresource/v8/view/c'+String(i).padStart(3,'0')+'/'+o.slice(o.lastIndexOf('/')+1);aliases.push({original:o,temporary,originalClassSha256:sha(original.get(o+'.class'))});for(const n of owners)if(n.startsWith(o+'$'))aliases.push({original:n,temporary:temporary+n.slice(o.length),originalClassSha256:sha(original.get(n+'.class'))});}
const config=path.join(EVIDENCE,'namespace-config.json');write(config,{schemaVersion:1,originalJarSha256:hash('lunar-original.jar'),aliases});
const units=json(path.join(EVIDENCE,'selection.json')).selected;
if(units.some(u=>aliases.some(a=>a.original===u.owner)))throw Error('Selected source is namespace blocker; no hypothesis spent');
run('namespace-view',JDK+'/bin/java.exe',['-Xmx1024m','-classpath',toolcp,'CompilationNamespaceView','build-view','--config',config,'--input',abs('lunar-original.jar'),'--output',path.join(BUILD,'namespace-view'),'--tool-source',abs(tool)],['lunar-original.jar',config,tool,...asms,...walk(tools)]);
const sourceOwners=new Map([...owners].map(o=>[o.replaceAll('/','.').replaceAll('$','.'),o])),amap=new Map(aliases.map(a=>[a.original,a.temporary]));const bridges=[];
for(const u of units){const raw=fs.readFileSync(abs(u.source),'utf8'),changes=[];
 const result=raw.replace(/\/\*[\s\S]*?\*\/|\/\/[^\r\n]*|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*)*/g,(token,offset)=>{
 if(token.startsWith('/')||token.startsWith('"')||token.startsWith("'")||/\bpackage\s+$/.test(raw.slice(Math.max(0,offset-15),offset)))return token;
 let p=token,owner;while(p.includes('.')){if(sourceOwners.has(p)){owner=sourceOwners.get(p);break;}p=p.slice(0,p.lastIndexOf('.'));}
 if(!owner||!amap.has(owner))return token;
 const replacement=amap.get(owner).replaceAll('/','.').replaceAll('$','.')+token.slice(p.length);changes.push({offset,original:token,replacement,binary_owner:owner});return replacement;
 });
 const dest=path.join(OWN,'namespace-sources',u.owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,result);
 bridges.push({owner:u.owner,raw:u.raw,raw_sha256:u.raw_sha256,source:u.source,source_sha256:hash(u.source),compiler_input:rel(dest),compiler_input_sha256:hash(dest),identifier_changes:changes,semantic_source_changes:0});
}
write(path.join(EVIDENCE,'namespace-source-provenance.json'),{aliases:aliases.length,blockers:blockers.size,config:rel(config),config_sha256:hash(config),units:bridges,only_code_identifiers_changed:true,package_comments_literals_preserved:true});
console.log(JSON.stringify({dependency_entries:entries.length,aliases:aliases.length,source_identifier_changes:bridges.reduce((n,u)=>n+u.identifier_changes.length,0)}));
