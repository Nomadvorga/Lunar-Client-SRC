const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');
const root = path.resolve(__dirname, '../../../..');
const own = path.relative(root, __dirname).replaceAll('\\', '/');
const build = 'fabric-mod/build/agent45-wave2/03-f3-recovery/attempt-02';
const prefix = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRHICOOOCRHRIIHHOHHCRHICHIHROC/';
const selected = prefix + 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class';
const dependency = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class';
const source = selected.replace(/\.class$/, '.java');
const j17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const j21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const compiler = 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java';
const oracle = 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
const abs = p => path.resolve(root, p);
const mkdir = p => fs.mkdirSync(abs(p), { recursive: true });
const read = p => JSON.parse(fs.readFileSync(abs(p), 'utf8').replace(/^\uFEFF/, ''));
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(abs(p))).digest('hex');
const pin = p => ({path:p.replaceAll('\\','/'), sha256:sha(p), bytes:fs.statSync(abs(p)).size});
const write = (p,v) => {mkdir(path.dirname(p)); fs.writeFileSync(abs(p), JSON.stringify(v,null,2)+'\n');};
const check = (ok,msg) => {if(!ok) throw new Error(msg);};
let calls = fs.existsSync(abs(own+'/commands.json')) ? read(own+'/commands.json') : [];
function run(id,executable,args,inputs=[]) {
  check(!calls.some(x=>x.id===id),'Refuse replay of '+id);
  const stem=own+'/evidence/'+id;
  const rec={id,executable,arguments:args,working_directory:root,inputs:inputs.map(pin),started_utc:new Date().toISOString()};
  calls.push(rec); write(own+'/commands.json',calls);
  const result=cp.spawnSync(executable,args,{cwd:root,encoding:'utf8',timeout:120000,maxBuffer:16*1024*1024,windowsHide:true});
  fs.writeFileSync(abs(stem+'.stdout.txt'),result.stdout||'');
  fs.writeFileSync(abs(stem+'.stderr.txt'),result.stderr||'');
  Object.assign(rec,{finished_utc:new Date().toISOString(),exit_code:result.status,signal:result.signal,error:result.error?String(result.error):null,stdout:pin(stem+'.stdout.txt'),stderr:pin(stem+'.stderr.txt')});
  write(own+'/commands.json',calls);
  console.log(id,'exit='+result.status,(result.stdout||'').slice(0,700),(result.stderr||'').slice(0,1100));
  return rec;
}
function admissionSnapshot(){
  const observed=[], map=new Map();
  const load=(p,expected)=>{const fact=pin(p); if(expected)check(fact.sha256===expected,'Admission pin mismatch: '+p); observed.push(fact);return read(p);};
  const add=(d,p)=>{const rows=[d.classes,d.accepted,d.entries,d.rows].find(Array.isArray);check(Array.isArray(rows),'Missing explicit identity array in '+p);for(const row of rows){check(typeof row.entry==='string','Missing entry in '+p);check(!map.has(row.entry),'Duplicate admission '+row.entry);const original_pipeline=row.pipeline||row.classification;const pipeline=original_pipeline==='ordinary-untouched-javac-output'?'ordinary':original_pipeline;check(['ordinary','adapted'].includes(pipeline),'Unknown pipeline in '+p);map.set(row.entry,{pipeline,original_pipeline,manifest:p});}};
  const v10=[]; let cursor='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-017.json', expected;
  while(cursor.includes('coordinator-admissions-v10/')){const d=load(cursor,expected);v10.unshift(d);cursor=d.previous.path;expected=d.previous.sha256;}
  const v9=load(cursor,expected); const base=load(v9.baseline.path,v9.baseline.sha256);add(base,v9.baseline.path);
  for(const c of v9.contributions){const d=load(c.path,c.sha256);add(d,c.path);}
  check(map.size===v9.current.union,'v9 admission union differs');
  for(const d of v10){check(map.size===d.previous.union,'v10 previous union differs');const c=d.contribution;add(load(c.path,c.sha256),c.path);check(map.size===d.current.union,'v10 current union differs');}
  check(map.size===667,'Expected 667 admitted identities');
  const counts={}; for(const v of map.values())counts[v.pipeline]=(counts[v.pipeline]||0)+1;
  check(counts.ordinary===335&&counts.adapted===332,'Admission pipeline counts differ');
  return {latest:'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-017.json',total:map.size,counts,inputs:observed,selected_admitted:map.has(selected),f3_admitted:[...map].filter(([k])=>k.startsWith(prefix)).map(([entry,v])=>({entry,...v}))};
}
function prepare(){
  mkdir(own+'/evidence');mkdir(build);mkdir(build+'/tmp');mkdir(build+'/empty-sourcepath');
  check(!fs.existsSync(abs(own+'/selection.json')),'Existing attempt; do not overwrite');
  const admissions=admissionSnapshot(); check(!admissions.selected_admitted,'Selected identity already admitted');write(own+'/admissions.json',admissions);
  const protectedFiles=[
    'decompiled/agent45-wave2/README.md','decompiled/agent45-wave2/dispatch.json','fabric-mod/docs/deobfuscation/README.md',
    'fabric-mod/docs/deobfuscation/roundtrip/f3.md',
    'decompiled/roundtrip-candidates/hud-modules-v9/RESULT.md',
    'decompiled/roundtrip-candidates/hud-modules-v10/RESULT.md',
    'decompiled/roundtrip-candidates/hud-modules-extensions-v11-retry/RESULT.md',
    'decompiled/roundtrip-candidates/verified-source-bundle-v10/accepted-classes.json',
    compiler,oracle,'lunar-original.jar',
    'decompiled/render-complete/readable/'+source,
    'decompiled/render-complete/raw/'+source,
    'decompiled/render-complete/readable/'+prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java',
    j17+'/bin/java.exe',j17+'/bin/javac.exe',j17+'/lib/modules',j17+'/lib/ct.sym',j17+'/release',
    j21+'/bin/java.exe',j21+'/bin/javap.exe',j21+'/lib/modules',j21+'/release',
    ...admissions.inputs.map(x=>x.path)
  ];
  write(own+'/protected-inputs-before.json',{qualification:'Pins observed after the initial read-only orientation; not retrospective first-read timing proof.',inputs:[...new Set(protectedFiles)].map(pin)});
  check(sha('lunar-original.jar')==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','Unexpected original JAR');
  const dest=own+'/sources/'+source;mkdir(path.dirname(dest));fs.copyFileSync(abs('decompiled/render-complete/readable/'+source),abs(dest));
  write(own+'/selection.json',{selected,dependency,source:dest,source_sha256:sha(dest),repairs:[],expected_complete_owner_entries:[selected],selection_reason:'F3 profiler list value helper: original two double fields and name, one constructor and three interface getters. The original pie renderer creates this value in its static fixture list; no nested class is declared.',excluded_prior_f3:admissions.f3_admitted});
  run('original-zip-inspection','pwsh',['-NoProfile','-File',abs(own+'/inspect-original.ps1'),'-Jar',abs('lunar-original.jar'),'-Output',abs(own+'/evidence'),'-Prefix',prefix,'-Selected',selected,'-Dependency',dependency],['lunar-original.jar',own+'/inspect-original.ps1']);
  const entries=fs.readFileSync(abs(own+'/evidence/original-class-entries.txt'),'utf8').replace(/^\uFEFF/,'').split(/\r?\n/).filter(Boolean);
  const closure=entries.filter(e=>e===selected||e.startsWith(selected.slice(0,-6)+'$'));
  check(JSON.stringify(closure)===JSON.stringify([selected]),'Selected complete-owner scope is not one class');
  const hidden=new Set([selected]);
  for(const item of [selected,dependency]){const pieces=item.split('/');for(let i=1;i<pieces.length;i++){const candidate=pieces.slice(0,i).join('/')+'.class';if(entries.includes(candidate))hidden.add(candidate);}}
  write(own+'/namespace-exclusions.json',{policy:'Exact original CLASS_PATH lookup exclusions only; no class bytes, names, descriptors, flags or oracle policy are changed.',hidden:[...hidden].sort(),selected_implementation_hidden:true});
  run('java17-version',j17+'/bin/java.exe',['-version'],[j17+'/bin/java.exe',j17+'/release']);
  run('java21-version',j21+'/bin/java.exe',['-version'],[j21+'/bin/java.exe',j21+'/release']);
  const targets=[['selected',selected],['profiler-list-owner',prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class'],['module',prefix+'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'],['dependency',dependency]];
  for(const [label,entry] of targets)run('javap-'+label,j21+'/bin/javap.exe',['-J-Xmx256m','-classpath',abs('lunar-original.jar'),'-p','-s','-c','-v',entry.slice(0,-6).replaceAll('/','.')],['lunar-original.jar',j21+'/bin/javap.exe']);
  console.log('Prepared complete owner; admitted baseline',admissions.counts,'hidden',hidden.size);
}
function measure(){
  const selection=read(own+'/selection.json');
  const hidden=read(own+'/namespace-exclusions.json').hidden.map(e=>e.slice(0,-6).replaceAll('/','.'));
  const out=build+'/classes-01';check(!fs.existsSync(abs(out)),'Existing compiler output; do not replay');mkdir(out);
  const args=['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',abs(build+'/empty-sourcepath'),'-classpath',abs('lunar-original.jar'),'-d',abs(out),abs(selection.source)];
  const argfile=own+'/compiler-arguments.nul';fs.writeFileSync(abs(argfile),args.join('\0'));write(own+'/compiler-arguments.json',args);
  const result=run('compile-hypothesis-01',j17+'/bin/java.exe',['-Xmx512m','-Djava.io.tmpdir='+abs(build+'/tmp'),abs(compiler),'--arguments',abs(argfile),'--source-count','1','--hidden-classes',hidden.join(',')],[selection.source,compiler,argfile,'lunar-original.jar',j17+'/bin/java.exe',j17+'/lib/modules',j17+'/lib/ct.sym']);
  const walk=p=>fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(p+'/'+e.name):[p+'/'+e.name]);
  const emissions=walk(out).filter(p=>p.endsWith('.class')).map(p=>({entry:p.slice(out.length+1),...pin(p)}));
  write(own+'/emitted-classes.json',{compiler_exit:result.exit_code,emitted:emissions,expected_complete_owner:[selected],matches_complete_owner:emissions.length===1&&emissions[0].entry===selected});
  if(result.exit_code===0&&emissions.length){
    run('strict-hypothesis-01',j21+'/bin/java.exe',['-Xmx512m','-Djava.io.tmpdir='+abs(build+'/tmp'),abs(oracle),'--original',abs('lunar-original.jar'),'--recompiled',abs(out),'--output',abs(own+'/evidence/strict-01.json')],[oracle,'lunar-original.jar',...emissions.map(e=>e.path),j21+'/bin/java.exe',j21+'/lib/modules']);
  }
  console.log('ACTUAL EMISSIONS',JSON.stringify(emissions));
}
const phase=process.argv[2];
if(phase==='prepare')prepare();else if(phase==='measure')measure();else throw new Error('Expected prepare or measure');
