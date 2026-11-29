import fs from 'node:fs';
import path from 'node:path';
import {build,own,evidence,files,write,sha,rel,command,verify,assert37,inventory,read} from './run.mjs';

const input=path.join(build,'experiment-02-classes'),out=path.join(build,'experiment-03-classes');
if(fs.existsSync(out)) throw Error('Existing trial; recover artifacts');
assert37(input);
const saved=read(evidence('experiment-02.json')).outputs;
for(const f of saved)if(sha(path.resolve(f.path))!==f.sha256)throw Error('Saved experiment-02 class drift');
const target='com/moonsworth/webosr/wrappers/NativeFuture.class';
for(const f of files(input)) {
  const entry=path.relative(input,f).replaceAll('\\','/');if(entry===target)continue;
  const dest=path.join(out,entry);fs.mkdirSync(path.dirname(dest),{recursive:true});fs.copyFileSync(f,dest);
}
command('experiment-03-bridge-exceptions',process.execPath,[path.join(own,'bridge-exceptions.mjs'),'strip',path.join(input,target),path.join(out,target),evidence('transforms/experiment-03-bridge-exceptions.json')]);
assert37(out);
verify('experiment-03-pruned-to-final',out,input);
const result=verify('experiment-03-original-to-final',out);
write(evidence('experiment-03.json'),{hypothesis:'Preserve all candidate bytes except Exceptions attributes on two validated public synthetic bridge get methods; no recompilation; no name restoration needed',input:rel(input),output:rel(out),selected:result.selected,matched:result.matched,mismatched:result.mismatched,unresolved:result.unresolved,outputs:inventory(out)});
console.log(JSON.stringify({selected:result.selected,matched:result.matched,mismatched:result.mismatched,unresolved:result.unresolved,original_missing:result.original_missing,errors:result.errors}));
