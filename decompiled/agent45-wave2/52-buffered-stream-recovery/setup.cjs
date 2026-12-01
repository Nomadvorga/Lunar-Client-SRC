'use strict';
const L=require('./lib.cjs'),C=require('./classbytes.cjs');
const own=L.owned,build=L.build;
const owner='com/moonsworth/lunar/client/util/CRIHCRIRROOHHOHCCHOCIICHHIRRHR';
const entry=owner+'.class';
const source='decompiled/render-complete/raw/com/moonsworth/lunar/client/util/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java';
const jarPath='lunar-original.jar';
const jdk17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const jdk21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const lombok='decompiled/roundtrip-candidates/render-math-v11-retry/dependencies/lombok-1.18.30.jar';
const tools={
  current:'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',
  historical:'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java',
  compiler:'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java',
  pruner:'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',
  frameaudit:'decompiled/roundtrip-candidates/apollo-common-v9/AuditFrameBytes.java'
};
const expectedVerifier={current:'89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87',historical:'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'};
const orientation=[
  ['decompiled/agent45-wave2/README.md'],['fabric-mod/docs/deobfuscation/README.md'],
  ['decompiled/agent45-wave2/41-dependency-frontier/ranked-frontier.json'],
  ['decompiled/agent45-wave2/41-dependency-frontier/source-review.json'],
  ['decompiled/agent45-wave2/41-dependency-frontier/history-screen.json'],
  ['decompiled/agent45-wave2/41-dependency-frontier/prior-failure-evidence.json']
];
for(const [p] of orientation)L.input(p);
const targetMeta={bytes:1933,sha256:'25d372c1074e008f8bbf2a5bb35c6becc02c0a22f3b0acca495d0b719568d0fb'};
const sourceMeta={bytes:3311,sha256:'7174b975f959bfeb93e070a54ab0e442b5033bdef86e4bb2960041fb39b230b9'};
const jar=L.input(jarPath,{sha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'}),archive=C.zip(jar),closure=[...archive.entries.keys()].filter(name=>name===entry||name.startsWith(owner+'$')).sort();
L.check(closure.length===1&&closure[0]===entry,'Exact singleton owner closure');
const original=archive.get(entry);L.check(original.length===targetMeta.bytes&&L.sha(original)===targetMeta.sha256,'Original class identity');
const raw=L.input(source,sourceMeta);L.write(own+'/sources-raw/'+owner+'.java',raw);L.write(own+'/original-classes/'+entry,original);
const parsed=C.parse(original);L.check(parsed.this_name===owner,'Original internal owner');
const sourceText=raw.toString('utf8');L.check(!sourceText.includes('throws IOException'),'Raw source has no IOException declaration');
L.json(own+'/original-closures.json',{jar:jarPath,jar_sha256:L.sha(jar),class_entries:[...archive.entries.keys()].filter(name=>name.endsWith('.class')).length,class_closure:closure,selected:{entry,bytes:original.length,sha256:L.sha(original)},source:{path:source,bytes:raw.length,sha256:L.sha(raw)}});
L.json(own+'/original-methods.json',{owner,original_sha256:L.sha(original),class_version:{minor:parsed.minor,major:parsed.major},access:parsed.access,super_name:parsed.super_name,field_count:parsed.fields.length,method_count:parsed.methods.length,instruction_count_from_frontier:195,methods:parsed.methods.map(m=>({name:m.name,descriptor:m.descriptor,access:m.access,exceptions:m.exceptions,attribute_names:m.attribute_names,code_length:m.code?.code_length??0,max_stack:m.code?.max_stack??null,max_locals:m.code?.max_locals??null,code_sha256:m.code?.code_sha256??null,exception_table:m.code?.exception_table??[],nested_attributes:m.code?.nested_attributes??[]})),control_flow_evidence:'The unchanged javap -p -c -s -v receipt is the complete branch/control-flow rendering; Code exception tables and nested attributes are parsed independently above.'});
const a20Path='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json',a20=L.load(a20Path);L.check(a20.current?.ordinary===336&&a20.current?.adapted===346&&a20.current?.union===682,'Supplied admission-020 totals');
const identities=new Map();
function rows(manifest){for(const key of ['classes','accepted','entries','rows'])if(Array.isArray(manifest[key]))return manifest[key];throw Error('No identity rows');}
function add(manifest,authority){for(const row of rows(manifest)){const label=row.pipeline||row.classification,pipeline=/^ordinary(?:$|-)/.test(label)?'ordinary':/^adapted(?:$|-)/.test(label)?'adapted':null;L.check(pipeline,'Unknown pipeline '+label);L.check(!identities.has(row.entry),'Duplicate admitted identity '+row.entry);identities.set(row.entry,{entry:row.entry,pipeline,authority});}}
function contribution(meta){const manifest=JSON.parse(L.input(meta.path,meta));add(manifest,meta.path);}
const v9Path='decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json',v9=L.load(v9Path);L.input(v9Path);L.input(v9.baseline.path,v9.baseline);add(JSON.parse(L.input(v9.baseline.path)),v9.baseline.path);for(const c of v9.contributions){L.input(c.path,c);contribution(c);}
for(let n=1;n<=20;n++){const p='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-'+String(n).padStart(3,'0')+'.json',ad=L.load(p);L.input(p);L.check(ad.previous.path===(n===1?v9Path:'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-'+String(n-1).padStart(3,'0')+'.json'),'Admission predecessor '+n);L.input(ad.previous.path,ad.previous);contribution(ad.contribution);const counts={ordinary:[...identities.values()].filter(x=>x.pipeline==='ordinary').length,adapted:[...identities.values()].filter(x=>x.pipeline==='adapted').length};L.check(counts.ordinary===ad.current.ordinary&&counts.adapted===ad.current.adapted,'Admission totals '+n);}
const counts={ordinary:[...identities.values()].filter(x=>x.pipeline==='ordinary').length,adapted:[...identities.values()].filter(x=>x.pipeline==='adapted').length,union:identities.size};L.check(JSON.stringify(counts)===JSON.stringify({ordinary:336,adapted:346,union:682}),'Reconstructed head020');L.check(!identities.has(entry),'Target disjoint from head020');
L.json(own+'/admitted-identities-head020.json',[...identities.values()].sort((a,b)=>a.entry.localeCompare(b.entry)));
L.json(own+'/disjointness.json',{head:a20Path,counts,duplicate_identities:0,selected_entry:entry,selected_already_admitted:false,admissions_written:0,reservations_consumed:0});
L.input(lombok,{bytes:2011339,sha256:'14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998'});
for(const [name,p] of Object.entries(tools)){const expected=expectedVerifier[name]?{sha256:expectedVerifier[name]}:undefined;const bytes=L.input(p,expected);L.write(own+'/tools/'+name+'/'+L.path.basename(p),bytes);}
for(const [name,jdk] of [['17',jdk17],['21',jdk21]])for(const file of ['bin/java.exe','bin/javac.exe','bin/javap.exe','release','lib/modules','bin/server/jvm.dll'])L.input(jdk+'/'+file);
const deps=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(name=>'decompiled/roundtrip-candidates/apollo-api-frame-v5/dependencies/'+name);for(const p of deps)L.input(p);
L.json(own+'/lineage.json',{owner,entry,source:{raw_path:source,raw_sha256:sourceMeta.sha256,raw_bytes:sourceMeta.bytes,owned_copy:own+'/sources-raw/'+owner+'.java'},original:{jar:jarPath,jar_sha256:L.sha(jar),entry,bytes:original.length,sha256:L.sha(original),closure},admissions:{head:a20Path,counts},dependencies:{target_compiler_classpath:[lombok],original_jar_excluded_from_target_compiler_classpath:true,lombok:{path:lombok,bytes:2011339,sha256:'14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998'},platform:'JDK module image only',supplier_credit:0},tools:Object.fromEntries(Object.entries(tools).map(([name,p])=>[name,{source:p,owned_copy:own+'/tools/'+name+'/'+L.path.basename(p),sha256:L.sha(L.input(p))}])),jdk:{target_compile:jdk17,static_tools:jdk21}});
const versions=[];for(const [label,jdk] of [['17',jdk17],['21',jdk21]])for(const bin of ['java','javac','javap'])versions.push(L.run('version-'+bin+'-'+label,jdk+'/bin/'+bin+'.exe',['-version']));
const javap=L.run('javap-original',jdk21+'/bin/javap.exe',['-classpath',L.abs(jarPath),'-p','-c','-s','-v',owner]);L.check(javap.exit_code===0,'Original javap');
const javapText=L.read(javap.stdout),methodLines=parsed.methods.map(m=>m.name+' '+m.descriptor);L.json(own+'/source-inspection.json',{raw_source:{bytes:raw.length,sha256:L.sha(raw),checked_exception_calls:['InputStream.read(byte[])','InputStream.close()','InputStream.available()'],source_declared_exceptions:[],source_annotation_import:'lombok.Generated'},original_class:{major:parsed.major,minor:parsed.minor,methods:parsed.methods.length,instructions_from_frontier:195,declared_method_exceptions:parsed.methods.map(m=>({name:m.name,descriptor:m.descriptor,exceptions:m.exceptions})),exception_handler_counts:parsed.methods.map(m=>({name:m.name,descriptor:m.descriptor,handlers:m.code?.exception_table.length??0}))},javap_receipt:javap,method_keys:methodLines,repair_decision_pending:true,semantic_repair_policy:'Inspect original method exceptions/access/control flow before changing source; no throws metadata is invented.'});
const config={owner,entry,source,jarPath,lombok,jdk17,jdk21,tools,deps,selected:{original:{bytes:original.length,sha256:L.sha(original)},raw:{bytes:raw.length,sha256:L.sha(raw)}},admissions:{head:a20Path,counts}};L.json(own+'/config.json',config);
console.log(JSON.stringify({status:'SETUP_PASS',owner,closure,admissions:counts,methods:parsed.methods.length,original_major:parsed.major,javap_exit:javap.exit_code,source_sha256:L.sha(raw)},null,2));
