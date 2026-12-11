// Read-only source index for the recovered particle package. Output is review aid, never compiled.
const fs = require('node:fs');
const path = require('node:path');
const root = path.resolve(__dirname, '../../../../../../../..');
const prefix = 'com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI';
const sourceRoot = path.join(root, 'decompiled/render-complete/readable');
const out = path.join(root, 'fabric-mod/build/particle-source');
fs.mkdirSync(out, {recursive: true});
const files = fs.readdirSync(path.join(sourceRoot, prefix.replaceAll('.', '/')), {recursive:true})
  .filter(f => f.endsWith('.java')).sort().map(f => path.join(sourceRoot, prefix.replaceAll('.', '/'), f));
const names = new Map(files.map((f,i) => [path.relative(sourceRoot, f).replaceAll(path.sep, '.').slice(0,-5), `Source${i}`]));
for (const f of files) {
  const text = fs.readFileSync(f, 'utf8');
  const imports = [...text.matchAll(/import ([\w.]+);/g)].map(m=>m[1]);
  for (const match of text.matchAll(/put\(\(Object\)"([\w:]+)", ([\w.]+)\.class\)/g)) {
    const fq = match[2].includes('.') ? match[2] : imports.find(i=>i.endsWith('.'+match[2]));
    if (names.has(fq)) names.set(fq, match[1].replace(':','_'));
  }
}
const map = Object.fromEntries([...names].map(([fq,alias])=>[alias,fq]));
fs.writeFileSync(path.join(out,'map.json'),JSON.stringify(map,null,2));
for (const f of files) {
  let text = fs.readFileSync(f, 'utf8');
  const fq = path.relative(sourceRoot,f).replaceAll(path.sep,'.').slice(0,-5);
  const imports = [...text.matchAll(/import ([\w.]+);/g)].map(m=>m[1]);
  text = text.replace(/^import .*;\r?\n/gm,'').replace(/^package .*;\r?\n/gm,'');
  for (const [full,alias] of [...names].sort((a,b)=>b[0].length-a[0].length)) text = text.replaceAll(full,alias);
  const localNames = new Map();
  for (const full of imports) if(names.has(full)) localNames.set(full.split('.').at(-1),names.get(full));
  localNames.set(fq.split('.').at(-1),names.get(fq));
  text = text.replace(/\b[A-Z][A-Z0-9_]{20,}\b/g, token => localNames.get(token) ?? token);
  fs.writeFileSync(path.join(out,names.get(fq)+'.txt'),`// ${fq}\n${text}`);
}
const manifest = JSON.parse(fs.readFileSync(path.join(root,'fabric-mod/src/main/resources/assets/renderhud/cosmetics/catalog.json')));
const schemes = manifest.assets.filter(a=>a.kind==='particle-scheme');
const report = schemes.map(a=>{
  const doc=JSON.parse(fs.readFileSync(path.join(root,'fabric-mod/src/main/resources',a.resourcePath)));
  return {id:a.id,...doc.particle_effect};
});
fs.writeFileSync(path.join(out,'corpus.json'),JSON.stringify(report,null,2));
console.log(JSON.stringify({sources:files.length,schemes:schemes.length,out,map},null,2));
