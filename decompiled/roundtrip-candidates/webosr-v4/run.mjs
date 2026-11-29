import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {spawnSync} from 'node:child_process';

export const root = process.cwd();
export const own = path.join(root, 'decompiled/roundtrip-candidates/webosr-v4');
export const build = path.join(root, 'fabric-mod/build/deobfuscation/roundtrip-agent-webosr-v4');
export const prev = path.join(root, 'decompiled/roundtrip-candidates/webosr-v3');
export const java17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe';
export const java25 = 'C:/Program Files/Eclipse Adoptium/jdk-25.0.4.7-hotspot/bin/java.exe';
export const verifier = path.join(root, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
export const jar = path.join(root, 'fabric-mod/tools/web-runtime/runtime/webosr.jar');
export const pruneSource = path.join(root, 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java');
export const toolDir = path.join(root, 'fabric-mod/build/deobfuscation/frame-liveness/agent2-cycle3-resume-20261129-181449-bfdcf0ed/tool-classes');
export const asm = [
  'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-9.8.jar',
  'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-tree-9.8.jar',
  'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-commons-9.8.jar',
  'C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'
].map(p => path.isAbsolute(p) ? p : path.join(root,p));
export const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
export const read = p => JSON.parse(fs.readFileSync(p,'utf8'));
export function write(p,v) { fs.mkdirSync(path.dirname(p),{recursive:true}); fs.writeFileSync(p,typeof v==='string'?v:JSON.stringify(v,null,2)+'\n',{flag:'wx'}); }
export function files(p) { return fs.readdirSync(p,{withFileTypes:true}).flatMap(e => e.isDirectory()?files(path.join(p,e.name)):[path.join(p,e.name)]).sort(); }
export const rel = p => path.relative(root,p).replaceAll('\\','/');
export const inventory = p => files(p).map(f=>({path:rel(f),bytes:fs.statSync(f).size,sha256:sha(f)}));
export const evidence = n => path.join(own,'evidence',n);
export const counts = r => ({selected:r.selected,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved,original_missing:r.original_missing,original_only_count:r.original_only_count,errors:r.errors});
export function command(name,exe,args,allowed=[0]) {
  const start = evidence(`commands/${name}.command.json`);
  write(start,{executable:exe,arguments:args,cwd:root,started_at:new Date().toISOString(),target_execution:false});
  const r = spawnSync(exe,args,{cwd:root,encoding:'utf8',maxBuffer:32<<20,timeout:120000});
  write(evidence(`commands/${name}.log`),(r.stdout||'')+(r.stderr||''));
  write(evidence(`commands/${name}.exit.json`),{exit:r.status,error:r.error?.message??null,signal:r.signal,finished_at:new Date().toISOString()});
  if(!allowed.includes(r.status)) throw Error(`${name}: ${r.status}: ${r.error?.message||r.stderr}`);
  return r;
}
export function verify(name,input,original=jar) {
  const output=path.join(build,name+'.json');
  command(name,java17,['-Xmx512m',verifier,'--original',original,'--recompiled',input,'--output',output],[0,1]);
  const dest=evidence(`reports/${name}.json`); write(dest,fs.readFileSync(output,'utf8'));
  const r=read(dest); console.log(name,JSON.stringify(counts(r))); return r;
}
export function prune(name,input) {
  const snap=path.join(build,name+'-input.tsv'),out=path.join(build,name+'-classes'),report=path.join(build,name+'-pruning.json');
  const cp=[toolDir,...asm].join(path.delimiter);
  command(name+'-snapshot',java25,['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',input,'--report',snap]);
  command(name+'-prune',java25,['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--input',input,'--expect-input',snap,'--source',pruneSource,'--encoding','compact','--output',out,'--report',report]);
  write(evidence(`transforms/${name}-input.tsv`),fs.readFileSync(snap,'utf8'));
  write(evidence(`transforms/${name}-pruning.json`),fs.readFileSync(report,'utf8'));
  return out;
}
export function assert37(dir) { const f=files(dir); if(f.length!==37 || f.some(p=>!p.endsWith('.class'))) throw Error('Full 37-class batch required'); }

function init() {
  if(fs.existsSync(build) && (files(build).length || fs.existsSync(evidence('commands')))) throw Error('Command or build output exists; recover results rather than replay');
  fs.mkdirSync(build,{recursive:true});
  const preserve=(p,v)=>{ const text=typeof v==='string'?v:JSON.stringify(v,null,2)+'\n'; if(fs.existsSync(p)) { if(fs.readFileSync(p,'utf8')!==text) throw Error('Recovery content differs '+p); } else write(p,text); };
  const baseline=read(path.join(prev,'evidence/trials/trial-02-overlay/verification.json'));
  const saved=path.join(prev,'build/trial-02-overlay/all-classes'); assert37(saved);
  const links=baseline.results.map(r=>{
    const p=path.join(saved,r.entry),actual=sha(p); if(actual!==r.recompiled_sha256) throw Error('saved class drift '+r.entry);
    return {entry:r.entry,path:rel(p),sha256:actual,baseline_status:r.status};
  });
  preserve(evidence('saved-37-provenance.json'),{baseline_report:rel(path.join(prev,'evidence/trials/trial-02-overlay/verification.json')),baseline_sha256:sha(path.join(prev,'evidence/trials/trial-02-overlay/verification.json')),classes:links});
  preserve(evidence('reports/baseline-v3.json'),fs.readFileSync(path.join(prev,'evidence/trials/trial-02-overlay/verification.json'),'utf8'));
  const inputs=read(path.join(prev,'evidence/original/input-hashes.json'));
  const protectedInputs=inputs.map(r=>{ const actual=sha(r.path); if(actual!==r.sha256) throw Error('Protected drift '+r.path); return {...r,actual_sha256:actual,unchanged:true}; });
  for(const p of [pruneSource,...files(toolDir),...asm]) protectedInputs.push({path:p,sha256:sha(p),bytes:fs.statSync(p).size,baseline:'newly observed reuse input'});
  write(evidence('protected-before.json'),protectedInputs);
  for(const f of files(path.join(prev,'evidence/jni-headers'))) write(evidence('jni-headers/'+path.basename(f)),fs.readFileSync(f,'utf8'));
  write(evidence('jni-boundary-baseline.json'),fs.readFileSync(path.join(prev,'evidence/jni-boundary.json'),'utf8'));
  write(evidence('compiler-baseline.json'),fs.readFileSync(path.join(prev,'evidence/trials/trial-02-overlay/command.json'),'utf8'));
  const out=prune('experiment-01-saved37',saved); assert37(out);
  verify('experiment-01-raw-to-pruned',out,saved);
  const result=verify('experiment-01-original-to-pruned',out);
  write(evidence('experiment-01.json'),{hypothesis:'Reuse proven candidate-only uniform-compact-v1 frame liveness unchanged on saved 37 compiled classes; no recompilation',input:rel(saved),output:rel(out),all37:inventory(out),summary:counts(result)});
}
if(process.argv[2]==='init') init();
