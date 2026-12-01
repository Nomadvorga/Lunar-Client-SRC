import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import zlib from 'node:zlib';
import {spawnSync} from 'node:child_process';
export {fs,path};
export const own=import.meta.dirname,root=path.resolve(own,'../../..');
export const build=path.join(root,'fabric-mod/build/agent45-wave2/50-number-format-recovery');
export const ev=path.join(own,'evidence');
export const owner='com/moonsworth/lunar/client/util/ORHCIRRHIIIOHOCOOIOIRORIOCCICR',entry=owner+'.class';
export const helper='com/moonsworth/lunar/client/util/CHRCRHIHIIIHCRIHHOHHCCCHHHICOC';
export const source='decompiled/render-complete/raw/'+owner+'.java';
export const prior='decompiled/agent45-wave2/coordinator-reviews/ordinary-batch02',priorBuild='fabric-mod/build/agent45-wave2/coordinator-ordinary-batch02';
export const audit47='decompiled/agent45-wave2/47-coordinates-time-audit',auditBuild47='fabric-mod/build/agent45-wave2/47-coordinates-time-audit';
export const J17='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot',J21='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
export const current='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java';
export const historical='decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java';
export const pruner='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',auditor='decompiled/roundtrip-candidates/apollo-common-v9/AuditFrameBytes.java';
export const asm=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+n);
export const lombok='decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar';
export const abs=p=>path.isAbsolute(p)?p:path.resolve(root,p);
export const rel=p=>{const q=abs(p),r=path.relative(root,q);return (r.startsWith('..')?q:r).replaceAll('\\','/');};
export const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
export const assert=(ok,s)=>{if(!ok)throw Error(s);};
export const pin=p=>({path:rel(p),bytes:fs.statSync(abs(p)).size,sha256:sha(fs.readFileSync(abs(p)))});
export const read=p=>JSON.parse(fs.readFileSync(abs(p),'utf8').replace(/^\uFEFF/,''));
export function files(p){p=abs(p);if(!fs.existsSync(p))return [];return fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>{assert(!e.isSymbolicLink(),'Symlink not supported '+e.name);return e.isDirectory()?files(path.join(p,e.name)):[path.join(p,e.name)];});}
export function owned(p){p=abs(p);assert([own,build].some(d=>p.startsWith(d+path.sep)),'Outside Task50 output scope '+p);return p;}
export function write(p,data){p=owned(p);assert(!fs.existsSync(p),'Refusing existing output '+p);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,typeof data==='string'||Buffer.isBuffer(data)?data:JSON.stringify(data,null,2)+'\n',{flag:'wx'});return pin(p);}
export function copy(src,dst){const a=pin(src),b=write(dst,fs.readFileSync(abs(src)));assert(a.sha256===b.sha256&&a.bytes===b.bytes,'Copy mismatch');return b;}
export class Zip {
  constructor(p){this.path=rel(p);this.b=fs.readFileSync(abs(p));this.entries=new Map();let end=-1;for(let i=this.b.length-22;i>=Math.max(0,this.b.length-65557);i--)if(this.b.readUInt32LE(i)===0x06054b50&&i+22+this.b.readUInt16LE(i+20)===this.b.length){end=i;break;}assert(end>=0,'Missing ZIP EOCD');assert(this.b.readUInt16LE(end+4)===0&&this.b.readUInt16LE(end+6)===0,'Multidisk ZIP');let pos=this.b.readUInt32LE(end+16),count=this.b.readUInt16LE(end+10);assert(count<65535,'ZIP64 unsupported');for(let i=0;i<count;i++){assert(this.b.readUInt32LE(pos)===0x02014b50,'ZIP central header');const flag=this.b.readUInt16LE(pos+8),method=this.b.readUInt16LE(pos+10),compressed=this.b.readUInt32LE(pos+20),size=this.b.readUInt32LE(pos+24),n=this.b.readUInt16LE(pos+28),x=this.b.readUInt16LE(pos+30),comment=this.b.readUInt16LE(pos+32),offset=this.b.readUInt32LE(pos+42),name=this.b.toString('utf8',pos+46,pos+46+n);assert(!this.entries.has(name)&&!(flag&1)&&[0,8].includes(method)&&size<64*1024*1024,'ZIP unsupported/duplicate');this.entries.set(name,{method,compressed,size,offset});pos+=46+n+x+comment;}assert(pos===end,'ZIP directory boundary');}
  get(n){const e=this.entries.get(n);assert(e,'Missing ZIP member '+n);const o=e.offset;assert(this.b.readUInt32LE(o)===0x04034b50,'ZIP local header');const start=o+30+this.b.readUInt16LE(o+26)+this.b.readUInt16LE(o+28),c=this.b.subarray(start,start+e.compressed),b=e.method===0?Buffer.from(c):zlib.inflateRawSync(c,{maxOutputLength:64*1024*1024});assert(b.length===e.size,'ZIP member size');return b;}
  closure(o){return [...this.entries.keys()].filter(n=>n===o+'.class'||n.startsWith(o+'$')&&n.endsWith('.class')).sort();}
}
export function native(label,executable,args,inputs=[],expected=[0]){
  const dir=path.join(ev,'commands',label);assert(!fs.existsSync(dir),'Completed command exists '+label);fs.mkdirSync(dir,{recursive:true});
  const before=[...new Set([executable,...inputs].map(abs))].map(pin),drivers=files(own).filter(p=>path.dirname(p)===own&&p.endsWith('.mjs')).map(p=>{const q=pin(p),s=path.join(ev,'driver-revisions',q.sha256,path.basename(p));if(!fs.existsSync(s))copy(p,s);return {...q,snapshot:pin(s)};});
  const start=new Date().toISOString(),tick=performance.now(),r=spawnSync(executable,args.map(String),{cwd:root,encoding:null,maxBuffer:32*1024*1024,windowsHide:true});
  const out=write(path.join(dir,'stdout.log'),r.stdout??Buffer.alloc(0)),err=write(path.join(dir,'stderr.log'),r.stderr??Buffer.alloc(0));
  const after=before.map(p=>{const q=pin(p.path);return {...q,matches:q.sha256===p.sha256&&q.bytes===p.bytes};});
  const receipt={schema:'task50-native-command-v1',label,argv:[executable,...args.map(String)],cwd:root,start_utc:start,end_utc:new Date().toISOString(),elapsed_ms:performance.now()-tick,exit:r.status,signal:r.signal,error:r.error?String(r.error):null,expected_exits:expected,inputs_before:before,inputs_after:after,inputs_unchanged:after.every(p=>p.matches),drivers,stdout:out,stderr:err,shell:false,target_or_native_library_execution:false};
  write(path.join(dir,'receipt.json'),receipt);assert(receipt.inputs_unchanged,'Command input drift');assert(!r.error&&expected.includes(r.status),'Unexpected command exit '+label+' '+r.status);return receipt;
}
