import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,prev,read,write,sha,files,rel,evidence,command,java17,prune,verify,assert37,inventory} from './run.mjs';

const dir=path.join(build,'experiment-02');
if(fs.existsSync(dir)) throw Error('Existing experiment; recover command/result artifacts');
fs.mkdirSync(dir,{recursive:true});
const src=path.join(dir,'sources'),classes=path.join(dir,'all-classes'),headers=path.join(dir,'jni-headers'),empty=path.join(dir,'empty');
for(const p of [src,classes,headers,empty]) fs.mkdirSync(p,{recursive:true});
const previous=read(evidence('compiler-baseline.json'));
const linkage=[];
for(const s of previous.sources) {
  const suffix=s.path.split('assembled-sources\\')[1];
  if(!suffix) throw Error('Unexpected historical source path');
  const v4=path.join(own,'source-overlay',suffix),v3=path.join(prev,'source-overlay',suffix),raw=path.join(prev,'raw/cfr',suffix);
  const base=fs.existsSync(v3)?v3:raw;
  if(sha(base)!==s.sha256) throw Error('V3 source drift '+suffix);
  const selected=fs.existsSync(v4)?v4:base;
  const out=path.join(src,suffix); fs.mkdirSync(path.dirname(out),{recursive:true}); fs.copyFileSync(selected,out);
  linkage.push({entry:suffix.replaceAll('\\','/'),baseline_source:rel(base),baseline_sha256:s.sha256,selected_source:rel(selected),selected_sha256:sha(selected),compiler_input:rel(out),compiler_input_sha256:sha(out)});
}
if(linkage.length!==27) throw Error('27 sources required');
write(evidence('experiment-02-source-linkage.json'),linkage);
const argsFile=path.join(dir,'sources.args'); write(argsFile,files(src).map(p=>'"'+p.replaceAll('\\','/')+'"').join('\n')+'\n');
write(evidence('commands/experiment-02-sources.args'),fs.readFileSync(argsFile,'utf8'));
const compiler=path.join(path.dirname(java17),'javac.exe');
command('experiment-02-javac-version',compiler,['-version']);
command('experiment-02-compile',compiler,['-J-Xmx512m','--release','16','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',empty,'-sourcepath',empty,'-d',classes,'-h',headers,'@'+argsFile]);
assert37(classes);
write(evidence('experiment-02-emitted.json'),inventory(classes));
for(const f of files(headers)) write(evidence('experiment-02-jni-headers/'+path.basename(f)),fs.readFileSync(f,'utf8'));
verify('experiment-02-plain-original',classes);
const out=prune('experiment-02',classes);
verify('experiment-02-raw-to-pruned',out,classes);
const r=verify('experiment-02-original-to-pruned',out);
write(evidence('experiment-02.json'),{hypothesis:'Bytecode-supported FunctionBus local declarations, separate cache assignment/null tests, no duplicated boolean assignment, interface-call upcasts and positive enum predicate; established frame policy reused unchanged',compiler:'actual javac 17.0.19 --release 16, not actual JDK16',classes:rel(classes),output:rel(out),selected:r.selected,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved,outputs:inventory(out)});
console.log(JSON.stringify({selected:r.selected,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved,remaining:r.results.filter(r=>r.status==='MISMATCH')}));
