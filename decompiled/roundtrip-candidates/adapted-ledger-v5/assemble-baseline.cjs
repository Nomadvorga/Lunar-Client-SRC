// Read and preserve sealed saved measurements only. No process execution.
'use strict';
const fs=require('node:fs'), path=require('node:path'), crypto=require('node:crypto');
const own='decompiled/roundtrip-candidates/adapted-ledger-v5';
const snap='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle';
const hash=b=>crypto.createHash('sha256').update(b).digest('hex');
const sha=p=>hash(fs.readFileSync(p));
const read=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const assert=(v,m)=>{if(!v)throw Error(m)};
const rel=p=>path.relative(process.cwd(),path.resolve(p)).replaceAll('\\','/');
const origins=new Map(), pins=new Map();
function pin(p){p=rel(p);const ref={path:p,sha256:sha(p)};pins.set(p,ref);return ref}
function saveBytes(bytes,ext){const p=`${own}/payload/${hash(bytes)}${ext}`;fs.mkdirSync(path.dirname(p),{recursive:true});if(fs.existsSync(p))assert(sha(p)===hash(bytes),'owned payload drift');else fs.writeFileSync(p,bytes,{flag:'wx'});return pin(p)}
function saved(p,expected){p=rel(p);const b=fs.readFileSync(p);if(expected)assert(hash(b)===expected,`Saved hash drift: ${p}`);
 // Historical audits with user-home paths stay in their sealed, durable location.
 // Their exact SHA remains checked; do not reproduce account paths in new artifacts.
 const sealedAudit=path.extname(p)==='.json'&&/[A-Za-z]:\\\\Users\\\\[^\\]+/.test(b.toString('utf8'));
 if(sealedAudit)assert(!p.startsWith('fabric-mod/build/'),'non-durable historical audit');
 const ref=sealedAudit?pin(p):saveBytes(b,path.extname(p));origins.set(p,{source:p,sha256:hash(b),saved:ref.path,storage:sealedAudit?'pinned-sealed-input':'owned-exact-copy'});return ref}
const json=(p,v)=>{fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n');return pin(p)};
function walk(p){return fs.readdirSync(p,{withFileTypes:true}).flatMap(x=>x.isDirectory()?walk(p+'/'+x.name):[p+'/'+x.name])}
// Deterministic, uncompressed candidate-only ZIP; no loose .class is created.
const crcTable=Array.from({length:256},(_,i)=>{for(let j=0;j<8;j++)i=(i&1)?0xedb88320^(i>>>1):i>>>1;return i>>>0});
function crc(b){let c=0xffffffff;for(const v of b)c=crcTable[(c^v)&255]^(c>>>8);return (c^0xffffffff)>>>0}
function zip(rows){let offset=0;const local=[],central=[];for(const r of rows){const n=Buffer.from(r.entry),b=r.bytes,c=crc(b);const h=Buffer.alloc(30);h.writeUInt32LE(0x04034b50);h.writeUInt16LE(20,4);h.writeUInt32LE(c,14);h.writeUInt32LE(b.length,18);h.writeUInt32LE(b.length,22);h.writeUInt16LE(n.length,26);local.push(h,n,b);const d=Buffer.alloc(46);d.writeUInt32LE(0x02014b50);d.writeUInt16LE(20,4);d.writeUInt16LE(20,6);d.writeUInt32LE(c,16);d.writeUInt32LE(b.length,20);d.writeUInt32LE(b.length,24);d.writeUInt16LE(n.length,28);d.writeUInt32LE(offset,42);central.push(d,n);offset+=h.length+n.length+b.length}const cb=Buffer.concat(central),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(rows.length,8);end.writeUInt16LE(rows.length,10);end.writeUInt32LE(cb.length,12);end.writeUInt32LE(offset,16);return Buffer.concat([...local,cb,end])}
function inventory(root,entries){const files=entries?entries.map(e=>root+'/'+e):walk(root).filter(p=>p.endsWith('.class'));const rows=files.map(p=>({entry:rel(p).slice(rel(root).length+1),bytes:fs.readFileSync(p)})).sort((a,b)=>a.entry<b.entry?-1:1);assert(rows.length,'empty class inventory '+root);return {archive:saveBytes(zip(rows),'.zip'),classes:rows.map(r=>({entry:r.entry,sha256:hash(r.bytes)}))}}
function oneInventory(files){const rows=files.map(r=>({entry:r.entry,bytes:fs.readFileSync(r.path)})).sort((a,b)=>a.entry<b.entry?-1:1);return {archive:saveBytes(zip(rows),'.zip'),classes:rows.map(r=>({entry:r.entry,sha256:hash(r.bytes)}))}}
function ownerFromSource(p){const text=fs.readFileSync(p,'utf8');const pkg=/^\s*package\s+([A-Za-z0-9_$.]+)\s*;/m.exec(text);assert(pkg,'missing package '+p);return pkg[1].replaceAll('.','/')+'/'+path.basename(p,'.java')}
function sourceOwners(input,pointer){const j=read(input),a=j[pointer.slice(1)];return a.filter(r=>r.path.endsWith('.java')&&!r.path.replaceAll('\\','/').includes('/tools/')).map(r=>{let p=r.path;if(path.isAbsolute(p))p=rel(p);assert(fs.existsSync(p),'missing original compiler source '+p);return {source:saved(p,r.sha256),origin_path:p,declared_owner:ownerFromSource(p)}})}
function find(v,desired,p=''){if(v===desired)return p;if(v&&typeof v==='object'){for(const [k,x]of Object.entries(v)){const q=find(x,desired,p+'/'+k.replaceAll('~','~0').replaceAll('/','~1'));if(q!==undefined)return q}}}
function data(ref){return ref.path.endsWith('.jsonl')?fs.readFileSync(ref.path,'utf8').trim().split(/\r?\n/).map(JSON.parse):read(ref.path)}
function check(ref,pointer){let v=data(ref);for(const p of pointer.slice(1).split('/'))v=v[p.replaceAll('~1','/').replaceAll('~0','~')];return {report:ref,pointer,value:v}}
function stage(name,before,after,tool,specs,evidence,policy){const ev=evidence.map(p=>typeof p==='string'?saved(p):p);const links=before.classes.map(r=>{const out=after.classes.find(x=>x.entry===r.entry);assert(out,'stage lost '+r.entry);function projection(h){for(const ref of ev){const pointer=find(data(ref),h);if(pointer!==undefined)return check(ref,pointer)}throw Error(`Missing saved stage hash ${name}: ${r.entry} ${h}`)}return {entry:r.entry,input:projection(r.sha256),output:projection(out.sha256)}});const policies=[];for(const ref of ev){const d=data(ref);for(const [k,v]of Object.entries(d)){if(['schema','originalReadByTransformer','original_code_or_frames_consulted','target_class_loading_or_execution','targetClassesLoadedOrExecuted','codeOrFramesGrafted','allInverseForwardCanonicalIdentity','policy','status','original_code_or_frames_used_to_construct_output','runtime'].includes(k)&&typeof v!=='object')policies.push(check(ref,'/'+k))}}if(policy)policies.push(...policy);assert(policies.length,'no saved policy checks '+name);return {name,spec_policy:specs.length?'external-spec':'tool-embedded-policy',tools:[saved(tool)],specs:specs.map(p=>saved(p)),evidence:ev,policy_checks:policies,links}}
const ordinary=saved(snap+'/cumulative-ledger.json');
const historical=saved(snap+'/adapted-class-index.json');
const index=read(historical.path), old=read('decompiled/roundtrip-candidates/verified-source-bundle-v4/selection.json').classes.filter(r=>r.pipeline==='adapted');
const scopes=[];
function compile(command,result,exitPointer,inputs,sourcePointer,rawRoot,rawReport){const d=read(result);assert(Number.isInteger(d[exitPointer.slice(1)]),'missing integer compiler exit '+result);return {command:saved(command),result:saved(result),exit_pointer:exitPointer,exit_code:d[exitPointer.slice(1)],inputs:saved(inputs),sources_pointer:sourcePointer,emitted_inventory:inventory(rawRoot),raw_report:saved(rawReport)}}
function add(id,compilation,inventories,chain,owners){const comparison=index.comparisons.find(x=>x.id===id);assert(comparison,'unknown v4 profile');const report=saved(comparison.source,comparison.report_sha256);const final=inventories.at(-1);assert(final.classes.length===read(report.path).selected,'scope size');const bindings=final.classes.map(r=>{const ownersForEntry=owners.filter(o=>r.entry===o.declared_owner+'.class'||r.entry.startsWith(o.declared_owner+'$'));assert(ownersForEntry.length===1,'ambiguous source '+r.entry);return {entry:r.entry,owner:ownersForEntry[0].declared_owner}});scopes.push({id,mode:'historical-carry',compilation,source_owners:owners,inventories,chain,bindings,report,carry:{schema:'adapted-ledger-historical-carry-v5',prior_index:historical,no_replay:true,new_proof:false}})}
// Seven old v3 identities: reuse the exact hash-linked v4 source selection.
for(const id of ['previous-1','previous-2','previous-3']){
 const profile=index.comparisons.find(x=>x.id===id), rows=old.filter(r=>r.verificationReport.sha256===profile.report_sha256);assert(rows.length,'missing prior source selection');
 const first=rows[0], cp=first.compileEvidence.path, cr=read(cp);let command=cp,result=cp,ep='/compile_exit',rawReport,rawRoot;
 if(id==='previous-2'){result=cp.replace('-command.json','-result.json');ep='/exitCode';rawRoot=path.dirname(first.binding.candidateClass.path).slice(0,-path.dirname(first.entry).length-1);rawReport=path.dirname(cp)+'/raw-02-strict.json'}else{rawRoot=path.dirname(cp)+'/classes';rawReport=path.dirname(cp)+'/class-equivalence.json'}
 const comp=compile(command,result,ep,cp,'/inputs',rawRoot,rawReport);const owners=sourceOwners(cp,'/inputs');
 const invs=[oneInventory(rows.map(r=>({entry:r.entry,path:r.binding.candidateClass.path})))];const chains=[];
 for(let i=0;i<first.transforms.length;i++){
  const ts=rows.map(r=>r.transforms[i]);const after=oneInventory(rows.map((r,k)=>({entry:r.entry,path:ts[k].outputClass.path})));
  const evidence=[...new Set(ts.flatMap(t=>t.evidence.map(r=>r.path)))];
  // Existing projection evidence includes raw/output hashes and explicit false runtime claims.
  chains.push(stage(first.transforms[i].name,invs.at(-1),after,first.transforms[i].tools[0].path,first.transforms[i].specs.map(r=>r.path),evidence));invs.push(after);
 }
 add(id,comp,invs,chains,owners);
}
const pruner='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java', namespace='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java', names='fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java', captures='fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java';
// HUD postbuild subsets retain the complete prior compiler emissions separately.
const hudProv=read('decompiled/roundtrip-candidates/hud-editor-v4/evidence/saved-class-provenance.json');
for(const [id,experiment]of [['hud-1','experiment-01-size-anchor'],['hud-2','experiment-02-component-geometry']]){
 const rows=hudProv.filter(r=>r.experiment===experiment&&r.selected), cp=rows[0].compiler_report, rawRoot=path.dirname(cp)+'/classes', rawReport=path.dirname(cp)+'/class-equivalence.json';
 const comp=compile(cp,cp,'/compile_exit',cp,'/inputs',rawRoot,rawReport), before=oneInventory(rows.map(r=>({entry:r.entry,path:r.saved_class}))), after=inventory(`fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v4/${experiment}/pruned`);
 const audit=`decompiled/roundtrip-candidates/hud-editor-v4/evidence/${experiment}/pruning.json`;
 add(id,comp,[before,after],[stage('candidate-only-frame-pruning',before,after,pruner,[],[audit])],sourceOwners(cp,'/inputs'));
}
function coords(trial){const e=`decompiled/roundtrip-candidates/coordinates-v4/evidence/${trial}`,b=`fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v4/${trial}`;const cp=e+'/01-source-compile-command.json';return {e,b,cp,comp:compile(cp,e+'/01-source-compile-result.json','/exit',cp,'/inputs',b+'/raw-classes',e+'/raw-strict.json'),owners:sourceOwners(cp,'/inputs')}}
{
 const {e,b,comp,owners}=coords('trial-02-renderer-sequence');const roots=['raw-classes','types/classes','names-classes','pruned-classes','captured-classes'];const iv=roots.map(r=>inventory(b+'/'+r));
 const st=[
  stage('namespace-view-inverse',iv[0],iv[1],namespace,['decompiled/roundtrip-candidates/coordinates-v4/namespace-config.json'],[e+'/types-audit/summary.json',e+'/types-audit/audit.jsonl']),
  stage('synthetic-method-names',iv[1],iv[2],names,[e+'/synthetic-method-names.tsv'],[e+'/synthetic-method-names-audit.json']),
  stage('candidate-only-frame-pruning',iv[2],iv[3],pruner,[e+'/frame-input.tsv'],[e+'/frame-prune.json']),
  stage('captured-field-names',iv[3],iv[4],captures,[e+'/captured-field-names.tsv'],[e+'/captured-field-audit.json'])];
 add('coordinates',comp,iv,st,owners);
}
{
 const e='decompiled/roundtrip-candidates/events-v4/evidence/proof-01',b='fabric-mod/build/deobfuscation/roundtrip-agent-events-v4';
 const cp=e+'/02-adapted-eventbus-compile-command.json',inputs=e+'/02-adapted-eventbus-inputs.json';const comp=compile(cp,e+'/02-adapted-eventbus-compilation.json','/exitCode',inputs,'/sources',b+'/02-adapted-eventbus/classes',e+'/02-adapted-eventbus-strict.json');
 const iv=[comp.emitted_inventory,inventory(b+'/02-types-restored/classes'),inventory(b+'/02-frames-pruned')];
 const st=[stage('namespace-view-inverse',iv[0],iv[1],namespace,['decompiled/roundtrip-candidates/events-v4/namespace.json'],[e+'/namespace-restore-summary.json',b+'/02-types-restored/audit.jsonl']),stage('candidate-only-frame-pruning',iv[1],iv[2],pruner,[],[e+'/frames-report.json'])];
 add('events-enum',comp,iv,st,sourceOwners(inputs,'/sources'));
 const dp=e+'/saved-debug-compiler-report.json',dr='fabric-mod/build/deobfuscation/roundtrip-agent-events-v2/debug-concrete-local/classes',dc=compile(dp,dp,'/compile_exit',dp,'/inputs',dr,e+'/saved-debug-strict-report.json');const dv=[dc.emitted_inventory,inventory(b+'/debug-frames-pruned')];
 add('events-debug',dc,dv,[stage('candidate-only-frame-pruning',dv[0],dv[1],pruner,[],[e+'/debug-frames-report.json'])],sourceOwners(dp,'/inputs'));
}
{
 const e='decompiled/roundtrip-candidates/config-v4/evidence',b='fabric-mod/build/deobfuscation/roundtrip-agent-config-v4',cp=e+'/trial-03-adapted.json';const c=compile(cp,cp,'/compile_exit',cp,'/inputs',b+'/trial-03-adapted/coordinator/classes',b+'/trial-03-adapted/coordinator/class-equivalence.json');
 const iv=[c.emitted_inventory,inventory(b+'/restored/classes'),inventory(b+'/named-classes'),inventory(b+'/pruned-classes')];
 const st=[stage('namespace-view-inverse',iv[0],iv[1],namespace,['decompiled/roundtrip-candidates/config-v4/adapted/namespace.json'],[e+'/type-restoration-summary.json',b+'/restored/audit.jsonl']),stage('synthetic-method-names',iv[1],iv[2],names,['decompiled/roundtrip-candidates/config-v4/adapted/names.tsv'],[e+'/names-audit.json']),stage('candidate-only-frame-pruning',iv[2],iv[3],pruner,[],[e+'/pruning.json'])];
 add('config',c,iv,st,sourceOwners(cp,'/inputs'));
}
{
 const e='decompiled/roundtrip-candidates/render-input-v4/evidence',b='fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4/experiment-03',cp=e+'/experiment-03-source-compile-command.json';const c=compile(cp,e+'/experiment-03-source-compile-result.json','/exitCode',cp,'/inputs',b+'/classes',e+'/experiment-03-raw-strict.json');
 const iv=[c.emitted_inventory,inventory(b+'/restored/classes'),inventory(b+'/named-classes')];
 add('render-input',c,iv,[stage('namespace-view-inverse',iv[0],iv[1],namespace,['decompiled/roundtrip-candidates/render-input-v4/namespace.json'],[e+'/inverse-type-summary.json',b+'/restored/audit.jsonl']),stage('synthetic-method-names',iv[1],iv[2],names,['decompiled/roundtrip-candidates/render-input-v4/synthetic-method-names.tsv'],[e+'/method-restoration-audit.json'])],sourceOwners(cp,'/inputs'));
}
{
 const e='decompiled/roundtrip-candidates/coordinates-v3/evidence/trial-02-direction-alias',b='fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/trial-02-direction-alias',cp=e+'/05-source-compile-command.json';
 const comp=compile(cp,e+'/05-source-compile-result.json','/exit',cp,'/inputs',b+'/raw-classes',e+'/raw-strict.json');
 const ce='decompiled/roundtrip-candidates/captured-fields-v4/real-trial';const iv=[comp.emitted_inventory,inventory(ce+'/candidate'),inventory(ce+'/restored')];
 add('captured-fields',comp,iv,[stage('compiler-alias-inverse',iv[0],iv[1],'decompiled/roundtrip-candidates/fps-v2/alias-experiment/tools/CompilationAlias.java',['decompiled/roundtrip-candidates/fps-v2/alias-experiment/spec.properties'],[e+'/restore/restore-summary.json',e+'/restore/restored-classes.json']),stage('captured-field-names',iv[1],iv[2],captures,[ce+'/mapping.tsv'],[ce+'/restore-audit.json'])],sourceOwners(cp,'/inputs'));
}
const manifest={schema:'adapted-ledger-selection-v5',pipeline:'source-derived-adapted',original_jar:{path:'lunar-original.jar',sha256:sha('lunar-original.jar')},oracle:{path:'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',sha256:sha('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')},ordinary_ledger:ordinary,historical_index:historical,scopes};
const selection=json(own+'/baseline-selection.json',manifest);
const catalog={schema:'adapted-ledger-trust-catalog-v5',kind:'reviewed-saved-measurements',selection,files:[...pins.values()].filter(p=>p.path!==selection.path).sort((a,b)=>a.path<b.path?-1:1),source_origins:[...origins.values()].sort((a,b)=>a.source<b.source?-1:1),disclosure:'Reviewed exact v4 index/report and complete source/candidate closure carry. Catalog is an explicit caller trust boundary; SHA does not prove that an oracle ran. No compiler/oracle/target execution.'};
const trust=json(own+'/baseline-trust-catalog.json',catalog);
json(own+'/assembly-receipt.json',{schema:'adapted-ledger-baseline-assembly-v5',selection,trust_catalog:trust,scopes:scopes.length,candidate_archives:catalog.files.filter(p=>p.path.endsWith('.zip')).length,source_compilation_repeated:false,oracle_execution_repeated:false,original_classes_copied:false});
console.log(JSON.stringify({selection,trust_catalog:trust,scopes:scopes.length}));
