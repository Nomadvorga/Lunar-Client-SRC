'use strict';
const t = require('./task07-lib.cjs');
const {fs,path,abs,own,sha,write,read,evidence,walk} = t;
const root = abs(own);
const inventoryName = own + '/inventory.json';
function files(dir) {
  const out=[];
  for (const d of fs.readdirSync(dir,{withFileTypes:true}).sort((a,b)=>a.name.localeCompare(b.name))) {
    const f=path.join(dir,d.name);
    if (d.isSymbolicLink()) throw Error('Symbolic link: '+f);
    if (d.isDirectory()) out.push(...files(f));
    else if (d.isFile()) out.push(f);
  }
  return out;
}
const rows=[];
for (const f of files(root)) {
  const rel=path.relative(abs('.'),f).replaceAll('\\','/');
  if (rel===inventoryName) continue;
  const b=fs.readFileSync(f);
  rows.push({path:rel,bytes:b.length,sha256:sha(b)});
}
rows.sort((a,b)=>a.path.localeCompare(b.path));
const inv={schema:'complete-task-owned-inventory-v1',generated_utc:new Date().toISOString(),
  root:own,self_excluded:true,self:{path:inventoryName,hash_omitted_reason:'Avoid recursive self-hashing; every other task-owned file is hashed.'},
  fileCount:rows.length,totalBytes:rows.reduce((n,r)=>n+r.bytes,0),files:rows};
write(inventoryName,inv);
console.log(JSON.stringify({inventory:inventoryName,fileCount:rows.length,totalBytes:inv.totalBytes}));
