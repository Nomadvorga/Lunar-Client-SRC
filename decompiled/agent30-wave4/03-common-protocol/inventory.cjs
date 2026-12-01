'use strict';
const fs=require('node:fs');
const path=require('node:path');
const crypto=require('node:crypto');
const root=process.cwd();
const jar=path.join(root,'lunar-original.jar');
const read=p=>fs.readFileSync(p,'utf8');
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
function walk(dir, fn){for(const ent of fs.readdirSync(dir,{withFileTypes:true})){const p=path.join(dir,ent.name);if(ent.isDirectory())walk(p,fn);else fn(p)}}
function javaSources(dir){const out=[];walk(dir,p=>{if(p.endsWith('.java'))out.push(p)});return out}
function zipEntries(file){
 const out=require('node:child_process').execFileSync('jar',['tf',file],{encoding:'utf8',maxBuffer:32*1024*1024}).split(/\r?\n/).filter(Boolean);return out;
}
function target(n){return n.startsWith('com/lunarclient/common/')||n.startsWith('com/lunarclient/apollo/common/')}
function ownerOf(n){return n.replace(/\.class$/,'').replace(/\$.*$/,'')}
const sourceRoots=[
 ['common','decompiled/render-complete/readable/com/lunarclient/common'],
 ['apollo-common','decompiled/render-complete/readable/com/lunarclient/apollo/common']
];
const entries=zipEntries(jar).filter(x=>target(x)&&x.endsWith('.class'));
const roots=[...new Set(entries.map(ownerOf))].sort();
const sourceRows=[];
for(const [scope,rel] of sourceRoots){for(const p of javaSources(path.join(root,rel))){const relp=path.relative(root,p).replaceAll(path.sep,'/');const stem=relp.replace(/^decompiled\/render-complete\/readable\//,'').replace(/\.java$/,'');sourceRows.push({scope,path:relp,owner:stem})}}
const sourceOwners=new Map(sourceRows.map(x=>[x.owner,x]));
const inv={schema:'task03-static-inventory-v1',originalJar:{path:'lunar-original.jar',sha256:sha(fs.readFileSync(jar)),bytes:fs.statSync(jar).size},entries:entries.length,owners:roots.length,sourceFiles:sourceRows.length,sourceOwners:sourceRows,closures:roots.map(owner=>({owner,entries:entries.filter(e=>ownerOf(e)===owner).sort(),source:sourceOwners.get(owner)||null}))};
fs.writeFileSync(path.join(root,'decompiled/agent30-wave4/03-common-protocol/source-inventory.json'),JSON.stringify(inv,null,2)+'\n');
console.log(JSON.stringify({jar:inv.originalJar,entries:entries.length,owners:roots.length,sourceFiles:sourceRows.length,sourceOwners:sourceOwners.size,missingSource:roots.filter(x=>!sourceOwners.has(x)).length,sourceWithoutJar:[...sourceOwners.keys()].filter(x=>!roots.includes(x)).length},null,2));
for(const [scope] of sourceRoots){const rows=roots.filter(o=>o.startsWith(scope==='common'?'com/lunarclient/common/':'com/lunarclient/apollo/common/')).map(o=>({owner:o,source:!!sourceOwners.get(o),closure:entries.filter(e=>ownerOf(e)===o).length}));console.log(scope,JSON.stringify(rows));}

