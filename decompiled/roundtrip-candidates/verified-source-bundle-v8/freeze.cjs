/* Agent15, cycle eight. New metadata-only saved-evidence capture. */
'use strict';
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = __dirname;
const PREFIX = 'decompiled/roundtrip-candidates/verified-source-bundle-v8/';
const DOC = 'fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v8.md';
const JOURNAL = path.join(OWN, 'evidence/capture-journal.jsonl');
const now = () => new Date().toISOString();
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
function writeJson(p,v) { fs.mkdirSync(path.dirname(p),{recursive:true}); fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n'); }
function canonical(input) {
  const absolute=path.resolve(ROOT,input), relative=path.relative(ROOT,absolute).replaceAll('\\','/');
  if(relative.startsWith('../') || path.isAbsolute(relative) || relative.toLowerCase().split('/').includes('.git')) throw Error('Outside authorized input root: '+input);
  if(relative.includes('-v8') && !relative.startsWith(PREFIX) && relative!==DOC && !relative.startsWith('decompiled/roundtrip-candidates/cycle-v8-coordination/')) throw Error('Concurrent eighth-cycle scope forbidden: '+relative);
  return {absolute,relative,key:absolute.replaceAll('\\','/').toLowerCase()};
}
function journal(row) { fs.mkdirSync(path.dirname(JOURNAL),{recursive:true}); fs.appendFileSync(JOURNAL,JSON.stringify(row)+'\n'); }
function oldRows() { return fs.existsSync(JOURNAL)?fs.readFileSync(JOURNAL,'utf8').trim().split('\n').filter(Boolean).map(x=>JSON.parse(x)):[]; }
const known = new Map(oldRows().filter(r=>r.phase==='before').map(r=>[r.resolvedWindowsKey,r.beforeSha256]));
function assertText(data,label) {
  const magic=data.subarray(0,4).toString('hex');
  if(magic==='cafebabe' || magic==='504b0304' || magic==='504b0506' || magic==='7f454c46' || data.subarray(0,2).toString()==='MZ') throw Error('Binary source/proof payload forbidden: '+label);
  const utf8=Buffer.from(data.toString('utf8'),'utf8').equals(data), bom=['fffe','feff'].includes(data.subarray(0,2).toString('hex'));
  if(!utf8&&!bom&&!/\.(log|txt|tsv|csv|args|stdout|stderr|out|err)$/i.test(label)) throw Error('Non-UTF8 source/proof requires explicit handling: '+label);
  return utf8?'utf8-exact-bytes':bom?'bom-marked-utf16-exact-bytes':'saved-diagnostic-opaque-encoding-exact-bytes-no-transcoding';
}
function storeObject(data,label,source=false) {
  const contentEncoding=assertText(data,label);
  const hash=sha(data), encoded=source?data:zlib.gzipSync(data,{level:9,mtime:0});
  const obj=path.join(OWN,source?'objects/source':'objects/metadata',hash.slice(0,2),hash+(source?'.java':'.gz'));
  if(fs.existsSync(obj)) { if(!fs.readFileSync(obj).equals(encoded)) throw Error('Content address collision'); }
  else { fs.mkdirSync(path.dirname(obj),{recursive:true}); fs.writeFileSync(obj,encoded); }
  const checked=fs.readFileSync(obj), unpacked=source?checked:zlib.gunzipSync(checked);
  if(!unpacked.equals(data)) throw Error('Lossless readback failed: '+label);
  return {object:path.relative(ROOT,obj).replaceAll('\\','/'),encoding:source?'identity':'gzip',contentEncoding,storedBytes:checked.length,storedSha256:sha(checked),compressedBytes:source?null:checked.length,compressedSha256:source?null:sha(checked),expandedBytes:data.length,expandedSha256:hash,checkedReadback:true};
}
function storeGzipContainer(data,label) {
  const decoded=zlib.gunzipSync(data), decodedObject=storeObject(decoded,label+'#gunzip',false);
  const hash=sha(data), obj=path.join(OWN,'objects/report-containers',hash.slice(0,2),hash+'.gz');
  fs.mkdirSync(path.dirname(obj),{recursive:true});
  if(!fs.existsSync(obj)) fs.writeFileSync(obj,data);
  const checked=fs.readFileSync(obj);
  if(!checked.equals(data) || !zlib.gunzipSync(checked).equals(decoded)) throw Error('Original gzip representation drift: '+label);
  return {object:path.relative(ROOT,obj).replaceAll('\\','/'),encoding:'identity-gzip-container',storedBytes:data.length,storedSha256:hash,expandedBytes:data.length,expandedSha256:hash,checkedReadback:true,decoded:decodedObject};
}
function consume(input,role='saved-evidence',preserve=true) {
  const p=canonical(input), begin=now();
  const initial=fs.readFileSync(p.absolute), hash=sha(initial), hashed=now();
  if(known.has(p.key) && known.get(p.key)!==hash) throw Error('Protected input changed: '+p.relative);
  known.set(p.key,hash);
  const id=crypto.randomUUID();
  const before={id,phase:'before',path:p.relative,resolvedWindowsKey:p.key,role,beforeHashStartedUtc:begin,beforeHashCompletedUtc:hashed,beforeSha256:hash,bytes:initial.length,timingClassification:'before-this-freeze-read-only-not-before-historical-execution'};
  journal(before);
  const data=fs.readFileSync(p.absolute);
  if(sha(data)!==hash) throw Error('Changed during read: '+p.relative);
  let representation={};
  if(preserve) {
    representation=data.subarray(0,2).toString('hex')==='1f8b'?storeGzipContainer(data,p.relative):storeObject(data,p.relative,p.relative.toLowerCase().endsWith('.java'));
  }
  const completed={id,phase:'read-complete',path:p.relative,role,readCompletedUtc:now(),...representation};
  journal(completed);
  module.exports.lastCapture=completed;
  return data;
}
function shape(v,depth=0) {
  if(v===null || typeof v!=='object') return v;
  if(Array.isArray(v)) return {type:'array',length:v.length,sample:depth<4?v.slice(0,2).map(x=>shape(x,depth+1)):JSON.stringify(v.slice(0,1)).length<5000?v.slice(0,1):'large'};
  if(depth>=4) return {type:'object',keys:Object.keys(v).slice(0,50),keyCount:Object.keys(v).length};
  return Object.fromEntries(Object.entries(v).map(([k,x])=>[k,shape(x,depth+1)]));
}
function inspectFiles(action,files) {
  for(const file of files) {
    const data=consume(file,action==='pin'?'protected-input-pin':'saved-evidence',action!=='pin');
    console.log('FILE '+file);
    console.log(action==='pin'?JSON.stringify({bytes:data.length,sha256:sha(data)}):action==='inspect'?JSON.stringify(shape(JSON.parse(data.toString('utf8').replace(/^\uFEFF/,''))),null,2):data.toString('utf8'));
  }
}
module.exports={ROOT,OWN,PREFIX,DOC,JOURNAL,now,sha,writeJson,canonical,consume,oldRows,shape,assertText,storeObject,storeGzipContainer};
if(require.main===module) inspectFiles(process.argv[2],process.argv.slice(3));
