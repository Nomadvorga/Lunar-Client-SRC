const c=require('./stages.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,ORACLE,abs,rel,hash,sha,json,write,walk,pin,run,zipRead,zipWrite,classInfo}=c;
if(fs.existsSync(path.join(EVIDENCE,'namespace-config.json')))throw Error('Namespace preparation exists');
const tool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',prune='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java';
const asms=['decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'];
pin([tool,prune,...asms]);
const jar=zipRead('lunar-original.jar'),owners=new Set([...jar.keys()].filter(n=>n.endsWith('.class')).map(n=>n.slice(0,-6))),prefixes=new Set();
for(const o of owners){let p=o;while(p.includes('/')){p=p.slice(0,p.lastIndexOf('/'));if(owners.has(p))prefixes.add(p);}}
const aliases=[];for(const [i,o]of [...prefixes].sort().entries()){
 const temporary='recovery/renderresource/v7/view/c'+String(i).padStart(3,'0')+'/'+o.slice(o.lastIndexOf('/')+1);
 aliases.push({original:o,temporary,originalClassSha256:sha(jar.get(o+'.class'))});
 for(const n of owners)if(n.startsWith(o+'$'))aliases.push({original:n,temporary:temporary+n.slice(o.length),originalClassSha256:sha(jar.get(n+'.class'))});
}
const config=path.join(EVIDENCE,'namespace-config.json');write(config,{schemaVersion:1,originalJarSha256:hash('lunar-original.jar'),aliases});
const selected=json(path.join(EVIDENCE,'selection.json')).selected;
if(selected.some(u=>aliases.some(a=>a.original===u.owner)))throw Error('Selected owner aliases need separate design');
const asminventory=[];const seen=new Set();
for(const p of asms){const entries=zipRead(p);for(const[n,b]of entries)if(n.endsWith('.class')){
 if(/^META-INF\/versions\//.test(n)||[...entries.keys()].some(k=>/^META-INF\/versions\/\d+\//.test(k)&&k.replace(/^META-INF\/versions\/\d+\//,'')===n))throw Error('ASM MR ambiguity');
 if(n==='module-info.class')continue;if(seen.has(n))throw Error('ASM owner conflict '+n);seen.add(n);if(classInfo(b).owner+'.class'!==n)throw Error('ASM entry identity');asminventory.push({donor:rel(p),entry:n,sha256:sha(b),bytes:b.length});
 }}
write(path.join(EVIDENCE,'generic-tool-dependencies.json'),{asms:asms.map(p=>({path:rel(p),sha256:hash(p)})),entries:asminventory,not_target_classpath:true});
const tools=path.join(BUILD,'generic-tools');
run('bootstrap-generic-tools',`${JDK}/bin/javac.exe`,['--release','17','-proc:none','-g:none','-classpath',asms.map(abs).join(path.delimiter),'-d',tools,abs(tool),abs(prune)],[tool,prune,...asms]);
write(path.join(EVIDENCE,'generic-tools-archive.json'),zipWrite(path.join(EVIDENCE,'classes/generic-tools.zip'),walk(tools).map(p=>[path.relative(tools,p).replaceAll('\\','/'),fs.readFileSync(p)])));
const toolcp=[tools,...asms.map(abs)].join(path.delimiter);
write(path.join(EVIDENCE,'generic-tool-bindings.json'),{tools:rel(tools),classpath:toolcp,sources:[tool,prune].map(p=>({path:p,sha256:hash(p)})),tool_classes:walk(tools).map(p=>({path:rel(p),sha256:hash(p)})),asms,source_unchanged:true,historical_target_or_fixture_replays:0});
run('new-namespace-view',`${JDK}/bin/java.exe`,['-Xmx1024m','-classpath',toolcp,'CompilationNamespaceView','build-view','--config',config,'--input',abs('lunar-original.jar'),'--output',path.join(BUILD,'namespace-view'),'--tool-source',abs(tool)],['lunar-original.jar',config,tool,...asms,...walk(tools)]);
// Source identifiers only. Package declarations, comments, literals stay byte-for-byte.
const sourceOwners=new Map([...owners].map(o=>[o.replaceAll('/','.').replaceAll('$','.'),o]));
const amap=new Map(aliases.map(a=>[a.original,a.temporary]));const repairs=[];
for(const u of selected){
 const raw=fs.readFileSync(abs(u.raw),'utf8');const changes=[];
 const transformed=raw.replace(/\/\*[\s\S]*?\*\/|\/\/[^\r\n]*|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*)*/g,(token,offset)=>{
  if(token.startsWith('/')||token.startsWith('"')||token.startsWith("'"))return token;
  if(/\bpackage\s+$/.test(raw.slice(Math.max(0,offset-15),offset)))return token;
  let p=token,owner;while(p.includes('.')){if(sourceOwners.has(p)){owner=sourceOwners.get(p);break;}p=p.slice(0,p.lastIndexOf('.'));}
  if(!owner||!amap.has(owner))return token;
  const replacement=amap.get(owner).replaceAll('/','.').replaceAll('$','.')+token.slice(p.length);
  changes.push({offset,original:token,replacement,binary_owner:owner});return replacement;
 });
 const dest=path.join(OWN,'namespace-sources',u.owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,transformed);
 repairs.push({owner:u.owner,raw:u.raw,raw_sha256:hash(u.raw),source:rel(dest),source_sha256:hash(dest),namespace_identifier_changes:changes,semantic_source_repairs:0});
}
write(path.join(EVIDENCE,'namespace-source-provenance.json'),{config:rel(config),config_sha256:hash(config),prefix_class_collisions:prefixes.size,alias_count:aliases.length,source_units:repairs,boundary:'Temporary source spelling and generic inverse-type adaptation only; no original implementation, frames or metadata copied into emitted candidate classes.'});
console.log(JSON.stringify({prefix_class_collisions:prefixes.size,aliases:aliases.length,source_units:repairs.length,changed_identifiers:repairs.reduce((n,r)=>n+r.namespace_identifier_changes.length,0)},null,2));
