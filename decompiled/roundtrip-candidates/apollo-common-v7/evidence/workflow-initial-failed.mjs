import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import zlib from 'node:zlib';
import cp from 'node:child_process';

const root=process.cwd(), own='decompiled/roundtrip-candidates/apollo-common-v7', ev=own+'/evidence';
const raw='decompiled/render-complete/raw/', indexPath='decompiled/roundtrip-candidates/cycle-index-v6/class-index.json';
const java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
const javac='C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe';
const javap='C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javap.exe';
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const hash=p=>sha(fs.readFileSync(p));
const relative=p=>path.relative(root,p).replaceAll('\\','/');
const save=(p,v)=>{fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,typeof v==='string'||Buffer.isBuffer(v)?v:JSON.stringify(v,null,2)+'\n');};
const load=p=>JSON.parse(fs.readFileSync(p,'utf8'));
const walk=p=>fs.existsSync(p)?fs.readdirSync(p,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(p,e.name)):[path.join(p,e.name)]):[];
const state=ev+'/protected-before.json';
let pins=fs.existsSync(state)?load(state):{};
function pin(p,timing='before_first_computational_consumption'){if(!pins[p]){pins[p]={before_sha256:hash(p),bytes:fs.statSync(p).size,pinned_at:new Date().toISOString(),timing};save(state,pins);}else if(hash(p)!==pins[p].before_sha256)throw Error('Protected drift '+p);return p;}
function text(p,timing){pin(p,timing);return fs.readFileSync(p,'utf8');}
function zip(p){pin(p);const b=fs.readFileSync(p);let end=b.length-22;while(end>=Math.max(0,b.length-65557)&&b.readUInt32LE(end)!==0x06054b50)end--;if(end<0)throw Error('ZIP end not found');const count=b.readUInt16LE(end+10);let at=b.readUInt32LE(end+16),entries=[];for(let i=0;i<count;i++){if(b.readUInt32LE(at)!==0x02014b50)throw Error('ZIP directory signature');const nl=b.readUInt16LE(at+28),xl=b.readUInt16LE(at+30),cl=b.readUInt16LE(at+32);entries.push({name:b.subarray(at+46,at+46+nl).toString('utf8'),method:b.readUInt16LE(at+10),packed:b.readUInt32LE(at+20),size:b.readUInt32LE(at+24),offset:b.readUInt32LE(at+42)});at+=46+nl+xl+cl;}return {b,entries};}
function bytes(z,e){let at=e.offset;if(z.b.readUInt32LE(at)!==0x04034b50)throw Error('ZIP local header');let start=at+30+z.b.readUInt16LE(at+26)+z.b.readUInt16LE(at+28),payload=z.b.subarray(start,start+e.packed);let b=e.method===0?payload:e.method===8?zlib.inflateRawSync(payload):null;if(!b||b.length!==e.size)throw Error('ZIP size/method');return b;}
const crcTable=Array.from({length:256},(_,n)=>{for(let k=0;k<8;k++)n=n&1?0xedb88320^(n>>>1):n>>>1;return n>>>0;});
function archive(p,files){let local=[],central=[],offset=0;for(const [name,b]of files){let nb=Buffer.from(name),compressed=zlib.deflateRawSync(b),crc=0xffffffff;for(const v of b)crc=crcTable[(crc^v)&255]^(crc>>>8);crc=(crc^0xffffffff)>>>0;let h=Buffer.alloc(30);h.writeUInt32LE(0x04034b50);h.writeUInt16LE(20,4);h.writeUInt16LE(8,8);h.writeUInt32LE(crc,14);h.writeUInt32LE(compressed.length,18);h.writeUInt32LE(b.length,22);h.writeUInt16LE(nb.length,26);let c=Buffer.alloc(46);c.writeUInt32LE(0x02014b50);c.writeUInt16LE(20,4);c.writeUInt16LE(20,6);c.writeUInt16LE(8,10);c.writeUInt32LE(crc,16);c.writeUInt32LE(compressed.length,20);c.writeUInt32LE(b.length,24);c.writeUInt16LE(nb.length,28);c.writeUInt32LE(offset,42);local.push(h,nb,compressed);central.push(c,nb);offset+=h.length+nb.length+compressed.length;}let cd=Buffer.concat(central),end=Buffer.alloc(22);end.writeUInt32LE(0x06054b50);end.writeUInt16LE(files.length,8);end.writeUInt16LE(files.length,10);end.writeUInt32LE(cd.length,12);end.writeUInt32LE(offset,16);save(p,Buffer.concat([...local,cd,end]));}
function run(label,exe,args){pin(exe);let started=new Date().toISOString();const r=cp.spawnSync(exe,args,{cwd:root,encoding:'utf8',maxBuffer:128*1024*1024,timeout:240000});save(ev+'/'+label+'.stdout.log',r.stdout??'');save(ev+'/'+label+'.stderr.log',r.stderr??'');let commands=fs.existsSync(ev+'/commands.json')?load(ev+'/commands.json'):[];const rec={label,executable:exe,args,cwd:root,started,finished:new Date().toISOString(),exit:r.status,signal:r.signal,error:r.error?.message??null};commands.push(rec);save(ev+'/commands.json',commands);return rec;}

if(process.argv[2]==='prepare'){
 if(fs.existsSync(ev+'/catalog.json'))throw Error('Already prepared');
 for(const p of ['lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java',indexPath,java,javac,javap,process.execPath,'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/jre/lib/rt.jar','C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/lib/tools.jar','C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/lib/modules'])pin(p,p===indexPath?'late_orientation_read_before_substantive_consumption':undefined);
 for(const p of ['decompiled/roundtrip-candidates/cycle-v7-coordination/README.md','decompiled/roundtrip-candidates/apollo-common-v6/RESULT.md','decompiled/roundtrip-candidates/apollo-common-v6/workflow.mjs'])pin(p,'late_orientation_read_before_substantive_consumption');
 if(pins['lunar-original.jar'].before_sha256!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'||pins['fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'].before_sha256!=='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991')throw Error('Coordination pin disagreement');
 const index=JSON.parse(text(indexPath)),baseline=new Map(index.classes.map(c=>[c.entry,c.pipeline]));
 if(index.summary.ordinary!==204||index.summary.adapted!==126||baseline.size!==330)throw Error('Wrong frozen index');
 const z=zip('lunar-original.jar'),historical=z.entries.filter(e=>/^com\/lunarclient\/apollo\/mods\/impl\/[^/$]+\.class$/.test(e.name)).map(e=>e.name);
 if(historical.length!==92)throw Error('Historical holders changed');
 const priorScopes=['apollo-public','apollo-public-v2','apollo-public-v3','apollo-public-v4','apollo-options-v5','apollo-common-v6'];
 const prior=[];for(const scope of priorScopes){for(const p of walk('decompiled/roundtrip-candidates/'+scope+'/sources').filter(p=>p.endsWith('.java'))){pin(relative(p));prior.push({scope,unit:relative(p).split('/sources/')[1],sha256:hash(p)});}const result='decompiled/roundtrip-candidates/'+scope+'/RESULT.md';if(fs.existsSync(result))pin(result);}
 const catalog=[];for(const dir of ['common','util','option'])for(const p of walk(raw+'com/lunarclient/apollo/'+dir).filter(p=>p.endsWith('.java'))){const rp=relative(p),source=text(rp),unit=rp.slice(raw.length),stem=unit.slice(0,-5);const closure=z.entries.filter(e=>e.name===stem+'.class'||e.name.startsWith(stem+'$')&&e.name.endsWith('.class')).map(e=>({entry:e.name,sha256:sha(bytes(z,e)),baseline:baseline.get(e.name)??null,historical:historical.includes(e.name)}));catalog.push({unit,raw:rp,sha256:hash(rp),original_closure:closure,prior_scopes:prior.filter(p=>p.unit===unit).map(p=>p.scope),protobuf:unit.includes('/common/v1/'),configurate:source.includes('org.spongepowered.configurate'),novel_entries:closure.filter(e=>!e.baseline&&!e.historical).map(e=>e.entry)});}
 save(ev+'/catalog.json',{baseline:index.summary,historical,prior_sources:prior,catalog});
 save(ev+'/carry-no-replay.json',{carried:['apollo-common-v6 Configurate four-unit compile: failed with 20 diagnostics, zero emitted classes, no new dependency input','ComponentOrBuilder Deprecated-only failure','unsupported type-annotation-only blockers'],rerun:false,archive_search_performed:false,previous_results_read_for_provenance_only:true});
 run('jdk8-javac-version',javac,['-version']);run('jdk21-java-version',java,['-version']);run('node-version',process.execPath,['--version']);
 console.log(JSON.stringify(catalog.filter(c=>!c.protobuf).map(c=>({unit:c.unit,novel:c.novel_entries.length,closure:c.original_closure.length,prior:c.prior_scopes,configurate:c.configurate})),null,2));
}
