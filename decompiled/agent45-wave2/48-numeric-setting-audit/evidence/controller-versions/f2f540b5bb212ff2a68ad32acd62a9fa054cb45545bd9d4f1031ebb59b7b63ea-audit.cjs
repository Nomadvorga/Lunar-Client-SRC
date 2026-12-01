/* Independent offline numeric singleton audit. All writes stay in this new tree. */
'use strict';
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');
const ROOT = path.resolve(__dirname, '../../..');
const OWN = __dirname;
const PRIOR = 'decompiled/agent45-wave2/10-numeric-settings-recovery';
const PRIOR_BUILD = 'fabric-mod/build/agent45-wave2/10-numeric-settings-recovery';
const OWNER = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CCIHRCIHIIRIRCCRORROORHRRRICCC';
const ENTRY = OWNER + '.class';
const EXCLUDED_BOOLEAN = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const J21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot';
const J17 = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const PINS = path.join(OWN, 'evidence/input-pins.json');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const abs = p => path.isAbsolute(p) ? p : path.join(ROOT, p);
const rel = p => { const q = path.relative(ROOT, abs(p)); return q.startsWith('..') ? abs(p).replaceAll('\\', '/') : q.replaceAll('\\', '/'); };
function assert(ok, message) { if (!ok) throw new Error(message); }
function write(p, b) {
  const target = path.resolve(OWN, p);
  assert(target.startsWith(OWN + path.sep), 'Write outside new audit directory: ' + target);
  fs.mkdirSync(path.dirname(target), { recursive: true }); fs.writeFileSync(target, b);
}
function save(p, data) { write(p, JSON.stringify(data, null, 2) + '\n'); }
function loadPins() { return fs.existsSync(PINS) ? JSON.parse(fs.readFileSync(PINS, 'utf8')) : { schema: 'numeric-independent-input-pins-v1', orientationReadsBeforeFirstPin: ['decompiled/agent45-wave2/README.md', 'fabric-mod/docs/deobfuscation/README.md', PRIOR+'/result.json', PRIOR+'/REPORT.md', PRIOR+'/run.py', PRIOR+'/repair.py', PRIOR+'/repaired03-spec.json', 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-018.json'], inputs: [] }; }
function pin(p, role) {
  const target=abs(p), b=fs.readFileSync(target), pins=loadPins(), key=rel(target), digest=sha(b);
  const old=pins.inputs.find(x=>x.path===key);
  if (old) assert(old.sha256===digest && old.bytes===b.length, 'Pinned input drift: '+key);
  else { pins.inputs.push({path:key,bytes:b.length,sha256:digest,role,firstPin:new Date().toISOString()}); save('evidence/input-pins.json',pins); }
  return b;
}
function json(p, role='read-only evidence') { return JSON.parse(pin(p,role).toString('utf8').replace(/^\uFEFF/,'')); }
function files(folder) { return fs.readdirSync(folder,{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(path.join(folder,e.name)):[path.join(folder,e.name)]).sort(); }
function native(label, exe, argv) {
  const folder='commands/'+label;
  assert(!fs.existsSync(path.join(OWN,folder)), 'Existing command receipt: '+label);
  pin(exe,'executed offline tool binary');
  const inputs=new Map();
  function inputFile(p){if(!fs.existsSync(p)||!fs.statSync(p).isFile())return;const b=pin(p,'actual child process input');inputs.set(rel(p),{path:rel(p),bytes:b.length,sha256:sha(b)});}
  inputFile(exe);
  for(let i=0;i<argv.length;i++){
    const v=argv[i];
    if(typeof v!=='string')continue;
    if(['-cp','-classpath','--class-path','-sourcepath','--input','--recompiled'].includes(argv[i-1])){
      for(const part of v.split(path.delimiter)){if(fs.existsSync(part)){if(fs.statSync(part).isDirectory()){for(const p of files(part))inputFile(p);}else inputFile(part);}}
    }else if(path.isAbsolute(v)&&fs.existsSync(v)&&fs.statSync(v).isFile())inputFile(v);
  }
  const controllers=[];
  for(const name of ['audit.cjs','workflow.cjs']){const p=path.join(OWN,name);if(fs.existsSync(p)){const b=fs.readFileSync(p),digest=sha(b),snapshot='evidence/controller-versions/'+digest+'-'+name;write(snapshot,b);controllers.push({name,sha256:digest,snapshot});}}
  const receipt={label,executable:exe,argv,cwd:ROOT,start:new Date().toISOString(),shell:false,exit:null,inputPinsBefore:[...inputs.values()],controllerVersions:controllers};
  save(folder+'/receipt.json',receipt);
  const r=cp.spawnSync(exe,argv,{cwd:ROOT,encoding:null,timeout:240000,maxBuffer:32*1024*1024,windowsHide:true});
  const stdout=r.stdout||Buffer.alloc(0),stderr=r.stderr||Buffer.alloc(0);
  write(folder+'/stdout.log',stdout);write(folder+'/stderr.log',stderr);
  const after=[...inputs.values()].map(x=>{const b=fs.readFileSync(abs(x.path));return {path:x.path,bytes:b.length,sha256:sha(b)};});
  Object.assign(receipt,{end:new Date().toISOString(),exit:r.status,signal:r.signal,error:r.error?String(r.error):null,stdoutSha256:sha(stdout),stderrSha256:sha(stderr),inputPinsAfter:after,childInputsUnchanged:JSON.stringify(after)===JSON.stringify([...inputs.values()])});
  save(folder+'/receipt.json',receipt);console.log(label+': '+r.status);
  if(r.error)throw r.error;
  assert(receipt.childInputsUnchanged,'Child input changed during '+label);
  return r.status;
}
function zip(b) {
  let end=-1;for(let i=b.length-22;i>=Math.max(0,b.length-65557);i--){if(b.readUInt32LE(i)===0x06054b50){end=i;break;}}
  assert(end>=0,'ZIP EOCD missing');const count=b.readUInt16LE(end+10), entries=new Map();let p=b.readUInt32LE(end+16);
  for(let n=0;n<count;n++){
    assert(b.readUInt32LE(p)===0x02014b50,'ZIP central header');
    const method=b.readUInt16LE(p+10),packed=b.readUInt32LE(p+20),size=b.readUInt32LE(p+24),nl=b.readUInt16LE(p+28),el=b.readUInt16LE(p+30),cl=b.readUInt16LE(p+32),off=b.readUInt32LE(p+42),name=b.toString('utf8',p+46,p+46+nl);
    assert(!entries.has(name),'Duplicate ZIP entry '+name);
    entries.set(name,{method,packed,size,off});p+=46+nl+el+cl;
  }
  return {names:[...entries.keys()],read(name){const e=entries.get(name);assert(e,'Missing ZIP entry '+name);assert(b.readUInt32LE(e.off)===0x04034b50,'ZIP local header');const s=e.off+30+b.readUInt16LE(e.off+26)+b.readUInt16LE(e.off+28),raw=b.subarray(s,s+e.packed);const out=e.method===0?Buffer.from(raw):e.method===8?zlib.inflateRawSync(raw):null;assert(out&&out.length===e.size,'ZIP length/compression '+name);return out;}};
}
function snapshotTree(relative,role){const root=abs(relative);assert(fs.existsSync(root),'Missing protected tree '+relative);const records=files(root).map(p=>{const b=pin(p,role);return {path:rel(p),bytes:b.length,sha256:sha(b)};});return {root:relative,files:records};}
function initialize(){
  assert(!fs.existsSync(PINS),'Audit already initialized');
  const protectedTrees=[snapshotTree(PRIOR,'protected prior numeric worker tree'),snapshotTree(PRIOR_BUILD,'protected prior numeric build tree')];
  for(const p of ['decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md','lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','decompiled/roundtrip-candidates/lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java','fabric-mod/tools/deobfuscation/CompilationNamespaceView.java','fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','decompiled/roundtrip-candidates/apollo-common-v9/AuditFrameBytes.java','decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json'])pin(p,'required immutable audit input');
  for(const j of [J17,J21])for(const p of ['release','bin/java.exe','bin/javac.exe','bin/javap.exe','lib/modules','lib/ct.sym','bin/server/jvm.dll'])pin(j+'/'+p,'actual installed JDK implementation/platform input');
  save('evidence/protected-prior-trees.json',protectedTrees);
  assert(sha(pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','strict verifier current'))==='89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87','Current strict verifier hash');
  assert(sha(pin('decompiled/roundtrip-candidates/lifecycle-settings-v10/helper-sources/RecoveredClassVerifier.java','historical strict verifier'))==='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991','Historical strict verifier hash');
  const numeric=json(PRIOR+'/result.json').numeric;assert(numeric.owner===OWNER && numeric.status==='MATCH_ADAPTED','Only qualified numeric selected');
  save('selection.json',{owner:OWNER,entry:ENTRY,scope:'Only result.json.numeric qualified singleton',excludedBoolean:EXCLUDED_BOOLEAN,excludedBooleanAdmission:0,excludedCoordinatorNumberFormatUtility:true,noAdmissionEdits:true});
  console.log(JSON.stringify({initialized:true,protectedFiles:protectedTrees.reduce((s,t)=>s+t.files.length,0),pins:loadPins().inputs.length}));
}
const actions={initialize};
if(require.main===module){try{assert(actions[process.argv[2]],'Unknown audit action');actions[process.argv[2]]();}catch(e){console.error(e.stack);process.exitCode=1;}}
module.exports={fs,path,crypto,zlib,cp,ROOT,OWN,PRIOR,PRIOR_BUILD,OWNER,ENTRY,EXCLUDED_BOOLEAN,J17,J21,sha,abs,rel,assert,write,save,pin,json,files,native,zip,loadPins,actions};
