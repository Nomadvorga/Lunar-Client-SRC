'use strict';
const L=require('./lib.cjs'),C=require('./classbytes.cjs');
const own=L.owned,prior='decompiled/agent45-wave2/14-migration-recovery';
const worker=L.load(prior+'/result.json');
const selected=worker.candidates.filter(x=>[24,25].includes(x.slot));
L.check(selected.length===2&&new Set(selected.map(x=>x.owner)).size===2,'Exactly slots 24/25');
const map=new Map(),chain=[];
function totals(){const a=[...map.values()];return{ordinary:a.filter(x=>x.pipeline==='ordinary').length,adapted:a.filter(x=>x.pipeline==='adapted').length,union:a.length};}
function same(a,b,label){for(const k of ['ordinary','adapted','union'])L.check(a[k]===b[k],label+' '+k);}
function rows(j){for(const k of ['classes','accepted','entries','rows'])if(Array.isArray(j[k]))return j[k];throw Error('No accepted row array');}
function add(j,authority){const before=totals();for(const row of rows(j)){const p=row.pipeline||row.classification,pipeline=/^ordinary(?:$|-)/.test(p)?'ordinary':/^adapted(?:$|-)/.test(p)?'adapted':null;L.check(pipeline,'Known pipeline');L.check(!map.has(row.entry),'Duplicate identity '+row.entry);map.set(row.entry,{entry:row.entry,pipeline,authority});}const after=totals();return{ordinary:after.ordinary-before.ordinary,adapted:after.adapted-before.adapted,union:after.union-before.union};}
function contribution(c){const m=JSON.parse(L.input(c.path,c));const delta=add(m,c.path);same(delta,{ordinary:c.new_ordinary,adapted:c.new_adapted,union:c.new_union??c.new_ordinary+c.new_adapted},c.scope);}
const v9path='decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json',v9=L.load(v9path);
add(JSON.parse(L.input(v9.baseline.path,v9.baseline)),v9.baseline.path);same(totals(),v9.baseline,'v8');
for(const c of v9.contributions)contribution(c);same(totals(),v9.current,'v9');
let previous=v9path;
for(let n=1;n<=18;n++){const p='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-'+String(n).padStart(3,'0')+'.json',a=L.load(p);L.check(a.previous.path===previous,'Predecessor '+n);L.input(a.previous.path,a.previous);same(totals(),a.previous,'Before '+n);contribution(a.contribution);same(totals(),a.current,'After '+n);chain.push({path:p,...totals()});previous=p;}
same(totals(),{ordinary:336,adapted:332,union:668},'Head018');
for(const t of selected)L.check(!map.has(t.entry),'Already admitted slot '+t.slot);
L.json(own+'/admitted-identities-head018.json',[...map.values()].sort((a,b)=>a.entry.localeCompare(b.entry)));
L.json(own+'/disjointness.json',{baseline:previous,totals:totals(),chain,duplicates:0,selected:selected.map(x=>({slot:x.slot,entry:x.entry,already_admitted:map.has(x.entry)})),reservation_consumption:false,admissions_changed:false});
const jarBytes=L.input('lunar-original.jar',worker.originalJar),jar=C.zip(jarBytes),jarClasses=[...jar.entries.keys()].filter(x=>x.endsWith('.class'));
L.check(jarClasses.length===17432,'Main archive class denominator');
const repairs=[{slot:24,old:'        if (!(jsonObject = jsonObject.getAsJsonObject("options")).has("barColor")) {',replacement:'        jsonObject = jsonObject.getAsJsonObject("options");\n        if (!jsonObject.has("barColor")) {'},{slot:25,old:'        JsonObject jsonObject2;\n',replacement:''},{slot:25,old:'        JsonObject jsonObject3 = jsonObject2 = jsonObject.has("options") ? jsonObject.getAsJsonObject("options") : null;',replacement:'        JsonObject jsonObject2 = jsonObject.has("options") ? jsonObject.getAsJsonObject("options") : null;'}];
const closures=[],suppliers=new Map();
for(const t of selected){
 const closure=jarClasses.filter(e=>e===t.entry||e.startsWith(t.owner+'$')).sort();L.check(closure.length===1&&closure[0]===t.entry,'Original complete singleton closure');
 const original=jar.get(t.entry);L.check(L.sha(original)===t.original.sha256&&original.length===t.original.bytes,'Original identity binding');
 L.write(own+'/original-classes/'+t.entry,original);const parsed=C.parse(original);L.check(parsed.owner===t.owner,'Internal original owner');
 const raw=L.input(t.rawNavigationSource.path,t.rawNavigationSource),navigation='decompiled/render-complete/readable/'+t.owner+'.java';L.check(raw.equals(L.input(navigation)),'Frozen source matches navigation');
 L.write(own+'/sources-raw/'+t.owner+'.java',raw);let repaired=raw.toString('utf8');for(const patch of repairs.filter(x=>x.slot===t.slot)){L.check(repaired.split(patch.old).length===2,'Unique minimal repair');repaired=repaired.replace(patch.old,patch.replacement);}
 const repairedBytes=Buffer.from(repaired);L.check(repairedBytes.equals(L.input(t.source.path,t.source)),'Independent repaired source matches declared bytes');L.write(own+'/sources-repaired/'+t.owner+'.java',repairedBytes);
 L.input(t.rawCompiled.path,t.rawCompiled);L.input(t.candidate.path,t.candidate);L.input(t.buildOutput.path,t.buildOutput);
 closures.push({slot:t.slot,owner:t.owner,original_closure:closure,original_sha256:L.sha(original),source_raw_sha256:L.sha(raw),source_repaired_sha256:L.sha(repairedBytes),methods:parsed.methods.map(m=>({name:m.name,descriptor:m.descriptor,code_length:m.code_length,max_stack:m.max_stack,max_locals:m.max_locals,code_sha256:m.code?L.sha(m.code):null}))});
 for(const name of parsed.classReferences)if(!name.startsWith('java/')&&!name.startsWith('[')&&!selected.some(s=>s.owner===name)){const entry=name+'.class';L.check(jar.entries.has(entry),'Genuine original supplier '+entry);const b=jar.get(entry);suppliers.set(entry,{entry,bytes:b.length,sha256:L.sha(b),kind:'original-JAR constant-pool dependency; not a recovered identity'});}
}
const hidden=['com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'];
const exclusions=hidden.map(binary=>{const entry=binary.replaceAll('.','/')+'.class',b=jar.get(entry);return{binary,entry,bytes:b.length,sha256:L.sha(b),policy:'exact lookup-only exclusion; no bytes rewritten'};});
L.json(own+'/original-closures.json',{archive:worker.originalJar,class_entries:jarClasses.length,closures});L.json(own+'/source-repairs.json',{repairs,independently_reconstructed:true,worker_repaired_bytes_reproduced:true});
L.json(own+'/suppliers.json',{classpath:['lunar-original.jar'],suppliers:[...suppliers.values()],exclusions,supplier_classes_counted:false,source_stubs:false,namespace_rewriting:false,annotation_processing:false,implicit_source_compilation:false,qualification:'Original-JAR supplier provenance and referenced binaries, not a full dependency-source recovery or dynamic javac lookup trace. The unchanged compiler worker separately records observed exclusions.'});
const tools={current:'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',historical:'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java',compiler:'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',pruner:'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',frameaudit:'decompiled/roundtrip-candidates/apollo-common-v9/AuditFrameBytes.java'};
const expected={current:'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',historical:'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'};
for(const [name,p]of Object.entries(tools)){const b=L.input(p,expected[name]?{sha256:expected[name]}:null);const copy=own+'/tools/'+name+'/'+L.path.basename(p);L.write(copy,b);tools[name]=copy;}
const jdk17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot',jdk21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
for(const jdk of [jdk17,jdk21])for(const name of ['bin/java.exe','bin/javac.exe','bin/javap.exe','release','lib/modules','bin/server/jvm.dll'])L.input(jdk+'/'+name);
const deps=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/apollo-api-frame-v5/dependencies/'+n);for(const dep of deps)L.input(dep);
const config={selected,hidden,jdk17,jdk21,tools,deps,baseline:previous};L.json(own+'/config.json',config);
for(const [label,jdk]of [['17',jdk17],['21',jdk21]])for(const bin of ['java','javac','javap'])L.check(L.run(bin+'-version-'+label,jdk+'/bin/'+bin+'.exe',['-version']).exit_code===0,'Tool version');
for(const [name,source]of Object.entries(tools)){const jdk=name==='compiler'?jdk17:jdk21,out=L.build+'/tools/'+name;L.fs.mkdirSync(L.safe?L.safe(out):L.abs(out),{recursive:true});const args=['-proc:none','-implicit:none','-g:none','-encoding','UTF-8'];if(name==='compiler')args.push('--release','17');if(name==='pruner')args.push('-classpath',deps.map(L.abs).join(';'));args.push('-d',L.abs(out),L.abs(source));L.check(L.run('compile-tool-'+name,jdk+'/bin/javac.exe',args).exit_code===0,'Compile '+name);}
for(const t of selected)L.check(L.run('javap-original-'+t.slot,jdk21+'/bin/javap.exe',['-classpath',L.abs('lunar-original.jar'),'-p','-c','-s','-v',t.owner.replaceAll('/','.')]).exit_code===0,'Original javap');
console.log(JSON.stringify({status:'SETUP_PASS',baseline:totals(),slots:selected.map(x=>x.slot),original_closures:closures.map(x=>({slot:x.slot,classes:x.original_closure.length})),supplier_references:suppliers.size},null,2));
