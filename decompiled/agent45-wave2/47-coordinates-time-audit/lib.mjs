import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import zlib from 'node:zlib';
import {spawnSync} from 'node:child_process';
export {fs,path};
export const own=import.meta.dirname,root=path.resolve(own,'../../..');
export const build=path.join(root,'fabric-mod/build/agent45-wave2/47-coordinates-time-audit');
export const ev=path.join(own,'evidence');
export const C='decompiled/agent45-wave2/02-coordinates-recovery';
export const T='decompiled/agent45-wave2/08-time-changer-recovery';
export const owners={coordinates:'com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR',time:'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHRORCOIORCORROCIRORIIOROOCOHC'};
export const J17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
export const J21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
export const historical='decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
export const current='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
export const asm=['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n);
export const abs=p=>path.isAbsolute(p)?p:path.resolve(root,p);
export const rel=p=>path.relative(root,abs(p)).replaceAll('\\','/');
export const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
export const pin=p=>({path:rel(p),bytes:fs.statSync(abs(p)).size,sha256:sha(fs.readFileSync(abs(p)))});
export const read=p=>JSON.parse(fs.readFileSync(abs(p),'utf8').replace(/^\uFEFF/,''));
export const files=p=>fs.existsSync(abs(p))?fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(path.join(abs(p),e.name)):[path.join(abs(p),e.name)]):[];
export function owned(p){p=abs(p);if(![own,build].some(d=>p.startsWith(d+path.sep)))throw Error('Outside audit output scope: '+p);return p;}
export function write(p,data){p=owned(p);if(fs.existsSync(p))throw Error('Refusing existing output '+p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,typeof data==='string'||Buffer.isBuffer(data)?data:JSON.stringify(data,null,2)+'\n',{flag:'wx'});}
export const copy=(src,dst)=>{write(dst,fs.readFileSync(abs(src)));if(pin(src).sha256!==pin(dst).sha256)throw Error('Copy changed bytes');return pin(dst);};
export function assert(ok,s){if(!ok)throw Error(s);}
export class Zip {
  constructor(p){this.path=rel(p);this.b=fs.readFileSync(abs(p));this.entries=new Map();let e=-1;
    for(let i=this.b.length-22;i>=Math.max(0,this.b.length-65557);i--)if(this.b.readUInt32LE(i)===0x06054b50&&i+22+this.b.readUInt16LE(i+20)===this.b.length){e=i;break;}
    assert(e>=0,'Missing EOCD '+p);assert(this.b.readUInt16LE(e+4)===0&&this.b.readUInt16LE(e+6)===0,'Multidisk ZIP');
    let pos=this.b.readUInt32LE(e+16),count=this.b.readUInt16LE(e+10);assert(count<65535,'ZIP64 not supported');
    for(let i=0;i<count;i++){assert(this.b.readUInt32LE(pos)===0x02014b50,'Central header');const flag=this.b.readUInt16LE(pos+8),method=this.b.readUInt16LE(pos+10),compressed=this.b.readUInt32LE(pos+20),size=this.b.readUInt32LE(pos+24),n=this.b.readUInt16LE(pos+28),extra=this.b.readUInt16LE(pos+30),comment=this.b.readUInt16LE(pos+32),offset=this.b.readUInt32LE(pos+42);const name=this.b.toString('utf8',pos+46,pos+46+n);assert(!this.entries.has(name),'Duplicate ZIP member '+name);assert(!(flag&1)&&[0,8].includes(method)&&size<64*1024*1024,'ZIP method/size');this.entries.set(name,{name,method,compressed,size,offset});pos+=46+n+extra+comment;}
    assert(pos===e,'Central directory boundary');
  }
  get(name){const e=this.entries.get(name);assert(e,'Missing ZIP entry '+this.path+'!/'+name);const o=e.offset;assert(this.b.readUInt32LE(o)===0x04034b50,'Local header');const start=o+30+this.b.readUInt16LE(o+26)+this.b.readUInt16LE(o+28);const c=this.b.subarray(start,start+e.compressed);const b=e.method===0?Buffer.from(c):zlib.inflateRawSync(c,{maxOutputLength:64*1024*1024});assert(b.length===e.size,'ZIP size');return b;}
  closure(owner){return [...this.entries.keys()].filter(n=>n===owner+'.class'||(n.startsWith(owner+'$')&&n.endsWith('.class'))).sort();}
}
export function native(label,executable,args,inputs=[],expected=[0]){
  const dir=path.join(ev,'commands',label);assert(!fs.existsSync(dir),'Completed native invocation exists: '+label);fs.mkdirSync(dir,{recursive:true});
  const before=[...new Set([executable,...inputs])].map(pin);const driverFiles=['lib.mjs','inspect.mjs','reproduce.mjs','seal.mjs'].map(n=>path.join(own,n)).filter(p=>fs.existsSync(p));
  const started=new Date().toISOString(),tick=performance.now();
  const r=spawnSync(executable,args.map(String),{cwd:root,encoding:null,maxBuffer:32*1024*1024,windowsHide:true});
  const stdout=r.stdout??Buffer.alloc(0),stderr=r.stderr??Buffer.alloc(0);write(path.join(dir,'stdout.log'),stdout);write(path.join(dir,'stderr.log'),stderr);
  const after=before.map(p=>({...pin(p.path),matches:pin(p.path).sha256===p.sha256}));
  const drivers=driverFiles.map(p=>{const q=pin(p),snapshot=path.join(ev,'driver-revisions',q.sha256,path.basename(p));if(!fs.existsSync(snapshot))write(snapshot,fs.readFileSync(p));assert(pin(snapshot).sha256===q.sha256,'Driver snapshot hash');return {...q,snapshot:pin(snapshot)};});
  const receipt={schema:'audit47-native-command-v1',label,argv:[executable,...args.map(String)],cwd:root,started,finished:new Date().toISOString(),elapsed_ms:performance.now()-tick,exit:r.status,signal:r.signal,error:r.error?String(r.error):null,expected_exits:expected,inputs_before:before,inputs_after:after,inputs_unchanged:after.every(p=>p.matches),driver:drivers,stdout:pin(path.join(dir,'stdout.log')),stderr:pin(path.join(dir,'stderr.log')),shell:false,target_or_native_execution:false};
  write(path.join(dir,'receipt.json'),receipt);assert(receipt.inputs_unchanged,'Input changed during '+label);assert(!r.error&&expected.includes(r.status),'Unexpected native exit '+label+': '+r.status);return receipt;
}
