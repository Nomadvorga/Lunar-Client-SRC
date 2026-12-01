'use strict';
// Fresh independent compiler/oracle measurements. Never execute selected target classes.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../../..');
const attempt = process.argv[2] || 'run-01';
assert(/^run-\d{2}$/.test(attempt));
const scope = path.relative(root, __dirname).replace(/\\/g, '/');
const run = `${scope}/${attempt}`;
const build = `fabric-mod/build/agent45-wave2/coordinator-ordinary-batch02/${attempt}`;
const abs = p => path.resolve(root, p);
const bytes = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(bytes(p).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => { const b = bytes(p); return {path:path.relative(root,abs(p)).replace(/\\/g,'/'),bytes:b.length,sha256:sha(b)}; };
const pins = new Map();
function pin(p, expected) { const r = ref(p); if(expected) assert.equal(r.sha256,expected,r.path); pins.set(r.path,r); return r; }
function write(p, value) { fs.mkdirSync(path.dirname(abs(p)),{recursive:true}); fs.writeFileSync(abs(p),JSON.stringify(value,null,2)+'\n',{flag:'wx'}); }
function files(p) { return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(d=>d.isDirectory()?files(`${p}/${d.name}`):[`${p}/${d.name}`]); }
assert(!fs.existsSync(abs(run)) && !fs.existsSync(abs(build)),'Use a fresh attempt');
fs.mkdirSync(abs(run),{recursive:true});
fs.mkdirSync(abs(`${build}/empty`),{recursive:true});
const original = pin('lunar-original.jar','6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const current = pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');
const historical = pin('decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java','cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
const f3Path = 'decompiled/agent45-wave2/03-f3-recovery/result.json';
const f3 = json(f3Path); pin(f3Path); pin('decompiled/agent45-wave2/03-f3-recovery/REPORT.md');
pin(f3.compilation.receipt.path,f3.compilation.receipt.sha256);
pin('decompiled/agent45-wave2/41-dependency-frontier/ranked-frontier.json');
const selections = [
  {id:'f3-profiler-entry',task:3,entry:f3.selected_entry,source:f3.source,original_sha256:f3.original.sha256,expected_raw_sha256:f3.emitted_identities[0].sha256,worker_result:ref(f3Path),worker_report:ref('decompiled/agent45-wave2/03-f3-recovery/REPORT.md'),classpath:['lunar-original.jar'],qualifications:['One complete profiler-list helper owner, not the F3 module. Source byte-identical to the worker readable input. The original JAR supplies interfaces only; no supplier is counted.']},
  {id:'number-format-parse',task:null,entry:'com/moonsworth/lunar/client/util/ORHCIRRHIIIOHOCOOIOIRORIOCCICR.class',source:{path:'decompiled/render-complete/raw/com/moonsworth/lunar/client/util/ORHCIRRHIIIOHOCOOIOIRORIOCCICR.java',sha256:'e68a81ac49a6794e30f2d470252ef66993d1cd7aad48bb86150efb8404376bd0'},original_sha256:'64df7fe21f93e4a59571607f0303a064d399f9dace38b6ddfc2dc397b8301044',classpath:['lunar-original.jar','decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar'],qualifications:['Unchanged CFR utility source selected from task41 frontier. Original helper and genuine Lombok annotation are dependency-only, not recovered classes.']}
].filter(s => attempt === 'run-01' || s.task === 3);
for(const s of selections){ pin(s.source.path,s.source.sha256); for(const p of s.classpath)pin(p); }
const admissionRowsPath='decompiled/roundtrip-candidates/coordinator-admissions-v10/admission-rows.cjs';
pin(admissionRowsPath); const admissionRows=require(abs(admissionRowsPath));
const seen=new Set();
function add(rows){ for(const c of rows){ assert(typeof c.entry==='string'&&c.entry.endsWith('.class')); assert(!seen.has(c.entry),`Duplicate ${c.entry}`); seen.add(c.entry); } }
function chain(p){ pin(p); const a=json(p); if(a.previous){ pin(a.previous.path,a.previous.sha256); chain(a.previous.path); pin(a.contribution.path,a.contribution.sha256); add(admissionRows(json(a.contribution.path))); }else{ pin(a.baseline.path,a.baseline.sha256); add(json(a.baseline.path).classes); for(const c of a.contributions){ pin(c.path,c.sha256); add(admissionRows(json(c.path))); } } assert.equal(seen.size,a.current.union); return a.current; }
const baselinePath='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-017.json';
const baseline=chain(baselinePath);
assert.deepEqual(baseline,{ordinary:335,adapted:332,union:667});
for(const s of selections)assert(!seen.has(s.entry),`Already admitted ${s.entry}`);
assert.equal(new Set(selections.map(s=>s.entry)).size,selections.length);
const receipts=[];
function invoke(label,exe,args,input,allowFailure=false){
  const start=new Date().toISOString();
  const r=cp.spawnSync(exe,args,{cwd:root,input,encoding:'utf8',windowsHide:true,timeout:60000,maxBuffer:16*1024*1024});
  fs.writeFileSync(abs(`${run}/${label}.stdout.log`),r.stdout||'',{flag:'wx'});
  fs.writeFileSync(abs(`${run}/${label}.stderr.log`),r.stderr||'',{flag:'wx'});
  const receipt={label,executable:pin(exe),arguments:args,cwd:root,start_utc:start,end_utc:new Date().toISOString(),exit:r.status,error:r.error?.message||null};
  receipts.push(receipt); write(`${run}/${label}.receipt.json`,receipt);
  if(!allowFailure)assert.equal(r.status,0,`${label}: ${r.stderr||r.error||r.stdout}`);
  return r;
}
const ps=path.join(process.env.SystemRoot||'C:/Windows','System32/WindowsPowerShell/v1.0/powershell.exe');
const archiveScript="$ErrorActionPreference='Stop'; Add-Type -AssemblyName System.IO.Compression.FileSystem; $r=[Console]::In.ReadToEnd()|ConvertFrom-Json; $z=[IO.Compression.ZipFile]::OpenRead($r.jar); $rows=@(); try{foreach($s in $r.selections){$o=$s.entry.Substring(0,$s.entry.Length-6);$pattern='^'+[regex]::Escape($o)+'(?:\\$[^/]*)?\\.class$';$closure=@($z.Entries|Where-Object{$_.FullName -match $pattern}|ForEach-Object FullName);if($closure.Count -ne 1 -or $closure[0] -ne $s.entry){throw 'Original owner closure mismatch'};$e=$z.GetEntry($s.entry);$stream=$e.Open();$h=[Security.Cryptography.SHA256]::Create();try{$v=([BitConverter]::ToString($h.ComputeHash($stream))).Replace('-','').ToLowerInvariant()}finally{$stream.Dispose();$h.Dispose()};if($v -ne $s.original_sha256){throw 'Original digest mismatch'};$rows += [ordered]@{entry=$s.entry;bytes=$e.Length;sha256=$v;complete_closure=$closure}}}finally{$z.Dispose()};ConvertTo-Json -InputObject @($rows) -Depth 6";
const originalRows=JSON.parse(invoke('original-owner-closures',ps,['-NoProfile','-NonInteractive','-Command',archiveScript],JSON.stringify({jar:abs(original.path),selections:selections.map(s=>({entry:s.entry,original_sha256:s.original_sha256}))})).stdout.replace(/^\uFEFF/,''));
assert.equal(originalRows.length,selections.length); write(`${run}/original-owner-closures.json`,originalRows);
const javac17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe';
const javac21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe';
const java21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
const java17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe';
let hidden=[];
if(attempt!=='run-01'){
  const worker=pin('fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','b5570cceed5760e6ad32ab914e955ce8cf11da2c5de4074baa6955427b98f21b');
  pin(f3.dependencies.namespace_exclusions.path,f3.dependencies.namespace_exclusions.sha256);
  hidden=json(f3.dependencies.namespace_exclusions.path).hidden.map(e=>e.slice(0,-6).replace(/\//g,'.'));
  assert.equal(hidden.length,3);
  fs.mkdirSync(abs(`${build}/compiler-worker`),{recursive:true});
  invoke('compile-lookup-worker',javac17,['--release','8','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',abs(`${build}/empty`),'-classpath',abs(`${build}/empty`),'-d',abs(`${build}/compiler-worker`),abs(worker.path)]);
  selections[0].qualifications.push('Exact three OriginalSourceCompiler CLASS_PATH exclusions reproduce the worker namespace boundary. Lookup-only filtering does not alter candidate or dependency bytes. Direct-javac namespace failure is preserved in run-01.');
}
for(const [name,tool] of [['historical',historical],['current',current]]){
  fs.mkdirSync(abs(`${build}/tools-${name}`),{recursive:true});
  invoke(`compile-verifier-${name}`,javac21,['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',abs(`${build}/empty`),'-classpath',abs(`${build}/empty`),'-d',abs(`${build}/tools-${name}`),abs(tool.path)]);
}
const accepted=[],measurements=[];
for(const s of selections){
  const out=`${build}/${s.id}`; fs.mkdirSync(abs(out),{recursive:true});
  const args=['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',abs(`${build}/empty`),'-classpath',s.classpath.map(abs).join(';'),'-d',abs(out),abs(s.source.path)];
  let compile;
  if(attempt!=='run-01'&&s.task===3){
    const argvFile=`${run}/${s.id}.arguments.nul`;
    fs.writeFileSync(abs(argvFile),args.join('\0'),{flag:'wx'});
    compile=invoke(`${s.id}-compile`,java17,['-Xmx512m','-cp',abs(`${build}/compiler-worker`),'OriginalSourceCompiler','--arguments',abs(argvFile),'--source-count','1','--hidden-classes',hidden.join(',')],undefined,true);
    if(compile.status===0){ assert(compile.stdout.includes('classfile_rewriting=false')); assert(compile.stdout.includes('target_classes_loaded_or_executed=false')); }
  }else compile=invoke(`${s.id}-compile`,javac17,args,undefined,true);
  if(compile.status!==0){ measurements.push({id:s.id,entry:s.entry,status:'COMPILE_FAILED',exit:compile.status}); continue; }
  const emitted=files(out).filter(p=>p.endsWith('.class')).map(p=>p.slice(out.length+1)).sort();
  assert.deepEqual(emitted,[s.entry]);
  const raw=ref(`${out}/${s.entry}`);
  if(s.expected_raw_sha256)assert.equal(raw.sha256,s.expected_raw_sha256,'Worker compiler output not reproduced');
  const reports={},outcomes={};
  for(const name of ['historical','current']){
    const report=`${run}/${s.id}-${name}.strict.json`;
    const r=invoke(`${s.id}-${name}-strict`,java21,['-Xmx512m','-cp',abs(`${build}/tools-${name}`),'RecoveredClassVerifier','--original',abs(original.path),'--recompiled',abs(out),'--output',abs(report)],undefined,true);
    assert(fs.existsSync(abs(report)),`${name} report missing`);
    const result=json(report);
    assert.equal(result.policy,'resolved-class-structure-v1'); assert.equal(result.original_jar_sha256,original.sha256);
    assert.equal(result.selected,1); assert.equal(result.results[0].entry,s.entry);
    assert.equal(result.results[0].recompiled_sha256,raw.sha256); assert.equal(result.results[0].original_sha256,s.original_sha256);
    reports[name]=ref(report); outcomes[name]={exit:r.status,matched:result.matched,mismatched:result.mismatched,unresolved:result.unresolved,original_missing:result.original_missing};
  }
  const pass=Object.values(outcomes).every(x=>x.exit===0&&x.matched===1&&x.mismatched===0&&x.unresolved===0&&x.original_missing===0);
  measurements.push({id:s.id,entry:s.entry,status:pass?'BOTH_ORACLES_MATCH':'NOT_ACCEPTED',raw_compiler_output:raw,outcomes});
  if(pass)accepted.push({entry:s.entry,pipeline:'ordinary',source_owner:s.entry.slice(0,-6),source:ref(s.source.path),original_class_sha256:s.original_sha256,raw_compiler_output:raw,original_owner_closure:[s.entry],emitted_owner_closure:emitted,adapters:[],strict_reports:reports,...(s.worker_result?{worker_result:s.worker_result,worker_report:s.worker_report}:{}),qualifications:s.qualifications});
}
for(const r of pins.values())assert.equal(ref(r.path).sha256,r.sha256,`Input drift ${r.path}`);
write(`${run}/input-pins.json`,{files:[...pins.values()]});
write(`${run}/accepted-classes.json`,{schema:'coordinator-independent-ordinary-candidates-v1',policy:'resolved-class-structure-v1',status:'INDEPENDENT_REBUILD_AND_BOTH_ORACLES_MATCH_PENDING_LEDGER_APPEND',original_jar_sha256:original.sha256,oracle_source_sha256:historical.sha256,historical_oracle:historical,verifier_source_sha256:current.sha256,current_verifier:current,new_complete_source_units:accepted.length,classes:accepted,target_execution:false,qualification:'Raw compiler outputs from complete singleton owners only. Structural equality is not byte identity, source identity, runtime proof or a standalone client build. Original dependency suppliers excluded.'});
write(`${run}/summary.json`,{status:'MEASUREMENTS_COMPLETE',baseline,baseline_ref:ref(baselinePath),ordinary_candidates:accepted.length,adapted_candidates:0,compiler_replays:selections.length,compiler_worker_compilations:hidden.length?1:0,strict_comparisons:measurements.filter(m=>m.outcomes).length*2,verifier_compilations:2,measurements,consumed_inputs_unchanged:pins.size,target_executions:0,admissions_written:0});
console.log(JSON.stringify({status:'MEASUREMENTS_COMPLETE',run,ordinary_candidates:accepted.length,measurements:measurements.map(m=>({id:m.id,status:m.status,outcomes:m.outcomes})),admissions_written:0}));
