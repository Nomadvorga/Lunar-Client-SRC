'use strict';
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = 'decompiled/agent45-wave2/02-coordinates-recovery';
const BUILD = 'fabric-mod/build/agent45-wave2/02-coordinates-recovery';
const J17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const J21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const owners = [
  'com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR',
  'com/moonsworth/lunar/client/util/HOCOROROOHOOCRHOROHHCIOOHIIIRO'
];
const abs = p => path.isAbsolute(p) ? p : path.resolve(ROOT, p);
const rel = p => path.relative(ROOT, abs(p)).replaceAll('\\', '/');
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const pin = p => { const b = fs.readFileSync(abs(p)); return {path: rel(p), bytes:b.length, sha256:hash(b)}; };
const read = p => JSON.parse(fs.readFileSync(abs(p),'utf8').replace(/^\uFEFF/, ''));
function write(p, data) {
  const q=abs(p);
  if (![abs(OWN),abs(BUILD)].some(base => q.startsWith(base+path.sep))) throw Error('Foreign write: '+q);
  if (fs.existsSync(q)) throw Error('Refusing overwrite: '+q);
  fs.mkdirSync(path.dirname(q),{recursive:true});
  fs.writeFileSync(q,typeof data==='string'||Buffer.isBuffer(data)?data:JSON.stringify(data,null,2)+'\n');
}
function zip(p) {
  const b=fs.readFileSync(abs(p));
  let end=-1;
  for(let i=b.length-22;i>=Math.max(0,b.length-65557);i--) if(b.readUInt32LE(i)===0x06054b50){end=i;break;}
  if(end<0)throw Error('ZIP EOCD missing: '+p);
  const n=b.readUInt16LE(end+10); let at=b.readUInt32LE(end+16); const entries=new Map();
  for(let i=0;i<n;i++) {
    if(b.readUInt32LE(at)!==0x02014b50)throw Error('Bad ZIP central header');
    const method=b.readUInt16LE(at+10), size=b.readUInt32LE(at+20), expanded=b.readUInt32LE(at+24);
    const nl=b.readUInt16LE(at+28), el=b.readUInt16LE(at+30), cl=b.readUInt16LE(at+32), local=b.readUInt32LE(at+42);
    const name=b.toString('utf8',at+46,at+46+nl);
    if(entries.has(name))throw Error('Duplicate ZIP member '+name);
    entries.set(name,{method,size,expanded,local});at+=46+nl+el+cl;
  }
  function get(name){const e=entries.get(name);if(!e)throw Error('Missing ZIP member '+name+' in '+p);const a=e.local;if(b.readUInt32LE(a)!==0x04034b50)throw Error('Bad local header');const start=a+30+b.readUInt16LE(a+26)+b.readUInt16LE(a+28);const raw=b.subarray(start,start+e.size);const out=e.method===0?Buffer.from(raw):e.method===8?zlib.inflateRawSync(raw):null;if(!out||out.length!==e.expanded)throw Error('Unsupported/corrupt ZIP member');return out;}
  return {entries,get,sha256:hash(b),bytes:b.length};
}
function files(p) {
  if(!fs.existsSync(abs(p)))return [];
  return fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(p+'/'+e.name):[p+'/'+e.name]).sort();
}
function native(label, exe, args, inputs=[], timeout=60000) {
  const receipt=OWN+'/evidence/commands/'+label+'.json';
  if(fs.existsSync(abs(receipt)))throw Error('Already completed measurement '+label);
  const before=[pin(exe),pin(__filename),pin(process.argv[1]),...inputs.map(pin)];
  const started=new Date().toISOString();
  const result=cp.spawnSync(abs(exe),args,{cwd:ROOT,encoding:'utf8',timeout,maxBuffer:32*1024*1024,windowsHide:true});
  write(OWN+'/evidence/commands/'+label+'.stdout.txt',result.stdout||'');
  write(OWN+'/evidence/commands/'+label+'.stderr.txt',result.stderr||'');
  const after=before.map(p=>pin(p.path));
  const unchanged=before.every((p,i)=>p.sha256===after[i].sha256);
  const record={label,executable:exe,arguments:args,cwd:ROOT,started,finished:new Date().toISOString(),exit:result.status,signal:result.signal,error:result.error?.message||null,inputs:before,inputs_unchanged:unchanged,stdout:OWN+'/evidence/commands/'+label+'.stdout.txt',stderr:OWN+'/evidence/commands/'+label+'.stderr.txt'};
  write(receipt,record);
  if(!unchanged)throw Error('Native inputs changed: '+label);
  return record;
}
module.exports={fs,path,ROOT,OWN,BUILD,J17,J21,owners,abs,rel,hash,pin,read,write,zip,files,native};
