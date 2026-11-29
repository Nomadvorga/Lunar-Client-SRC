// Static class-file parser only: never imports, loads, or executes target classes.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
const [root, out] = process.argv.slice(2);
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
function walk(dir) { return fs.readdirSync(dir,{withFileTypes:true}).flatMap(e => e.isDirectory()?walk(path.join(dir,e.name)):[path.join(dir,e.name)]); }
function parse(file) {
  const b=fs.readFileSync(file); let p=0;
  const u1=()=>b.readUInt8(p++),u2=()=>{const x=b.readUInt16BE(p);p+=2;return x},u4=()=>{const x=b.readUInt32BE(p);p+=4;return x};
  if(u4()!==0xcafebabe)throw Error('bad class');
  const minor=u2(),major=u2(),cp=Array(u2());
  for(let i=1;i<cp.length;i++){
    const tag=u1();
    if(tag===1){const n=u2();cp[i]={tag,text:b.toString('utf8',p,p+n)};p+=n;}
    else if([3,4].includes(tag)){p+=4;cp[i]={tag};}
    else if([5,6].includes(tag)){p+=8;cp[i]={tag};i++;}
    else if([7,8,16,19,20].includes(tag))cp[i]={tag,a:u2()};
    else if([9,10,11,12,17,18].includes(tag))cp[i]={tag,a:u2(),b:u2()};
    else if(tag===15)cp[i]={tag,a:u1(),b:u2()};
    else throw Error(`unsupported tag ${tag}`);
  }
  const utf=i=>cp[i]?.text,cls=i=>utf(cp[i]?.a);
  const flags=u2(),name=cls(u2()),superclass=cls(u2()),interfaces=Array.from({length:u2()},()=>cls(u2()));
  function attributes(){return Array.from({length:u2()},()=>{const name=utf(u2()),length=u4(),offset=p;p+=length;return {name,length,offset};});}
  function members(){return Array.from({length:u2()},()=>{const flags=u2(),name=utf(u2()),descriptor=utf(u2()),attrs=attributes();return {name,descriptor,flags,flagsHex:`0x${flags.toString(16).padStart(4,'0')}`,native:!!(flags&0x100),abstract:!!(flags&0x400),synthetic:!!(flags&0x1000),bridge:!!(flags&0x40),attributes:attrs.map(a=>a.name)};});}
  const fields=members(),methods=members(),attrs=attributes();
  if(p!==b.length)throw Error('unparsed bytes');
  const dependencies=new Set(cp.filter(c=>c?.tag===7).map(c=>utf(c.a)));
  for(const c of cp)if(c?.tag===1)for(const m of c.text.matchAll(/L([A-Za-z0-9_$/]+)(?:;|<)/g))dependencies.add(m[1]);
  return {entry:path.relative(root,file).replaceAll('\\','/'),name,sha256:sha(b),bytes:b.length,minor,major,flags,superclass,interfaces,fields,methods,attributes:attrs.map(a=>a.name),dependencies:[...dependencies].sort()};
}
const classes=walk(root).filter(f=>f.endsWith('.class')).sort().map(parse),names=new Set(classes.map(c=>c.name));
const external=[...new Set(classes.flatMap(c=>c.dependencies))].filter(n=>!names.has(n)&&!n.startsWith('[')).sort();
const native=classes.flatMap(c=>c.methods.filter(m=>m.native).map(m=>({owner:c.name,...m})));
const callbacks=classes.filter(c=>c.flags&0x200).flatMap(c=>c.methods.map(m=>({owner:c.name,...m})));
const data={scope:'preserved webosr.jar only; excluded from 17,432 Lunar-class metric',targetClassesLoadedOrExecuted:false,classCount:classes.length,nativeMethodCount:native.length,externalDependencies:external,classes,nativeMethods:native,interfaceCallbacks:callbacks};
fs.writeFileSync(path.join(out,'class-inventory.json'),JSON.stringify(data,null,2)+'\n');
fs.writeFileSync(path.join(out,'native-descriptors.tsv'),['owner\tname\tdescriptor\tflags',...native.map(m=>`${m.owner}\t${m.name}\t${m.descriptor}\t${m.flagsHex}`)].join('\n')+'\n');
fs.writeFileSync(path.join(out,'interface-descriptors.tsv'),['owner\tname\tdescriptor\tflags',...callbacks.map(m=>`${m.owner}\t${m.name}\t${m.descriptor}\t${m.flagsHex}`)].join('\n')+'\n');
console.log(JSON.stringify({classCount:classes.length,majorVersions:[...new Set(classes.map(c=>c.major))],nativeMethodCount:native.length,externalDependencies:external},null,2));
