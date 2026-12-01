const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const zlib = require('zlib');
const cp = require('child_process');

const root = path.resolve(__dirname, '../../../..');
const own = path.relative(root, __dirname).replaceAll('\\', '/');
const build = 'fabric-mod/build/agent45-wave2/09-lighting-recovery/attempt-01';
const owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHIICHROIRHHCIRCIIOCOOHICCRIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const j21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/';
const j8 = 'C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/';
const abs = p => path.resolve(root, p);
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const record = p => ({path: p, bytes: fs.statSync(abs(p)).size, sha256: sha(fs.readFileSync(abs(p)))});
function write(p, data) { fs.mkdirSync(path.dirname(abs(p)), {recursive:true}); fs.writeFileSync(abs(p), data); }
function json(p, data) { write(p, JSON.stringify(data, null, 2) + '\n'); }
function files(p) { return fs.existsSync(abs(p)) ? fs.readdirSync(abs(p), {withFileTypes:true}).flatMap(e => e.isDirectory() ? files(p + '/' + e.name) : [p + '/' + e.name]).sort() : []; }
function run(label, exe, args) {
  const started = new Date().toISOString();
  const r = cp.spawnSync(exe, args, {cwd:root, encoding:'utf8', maxBuffer:32*1024*1024, windowsHide:true});
  write(`${own}/evidence/${label}.stdout.log`, r.stdout || '');
  write(`${own}/evidence/${label}.stderr.log`, (r.stderr || '') + (r.error ? '\n' + r.error.stack : ''));
  const receipt = {label, executable:exe, arguments:args, cwd:root, started, ended:new Date().toISOString(), exit:r.status, signal:r.signal, error:r.error?.message || null};
  json(`${own}/evidence/${label}.command.json`, receipt);
  return receipt;
}
function zip(file) {
  const b = fs.readFileSync(abs(file));
  let end = b.length - 22;
  for (; end >= Math.max(0,b.length-65557) && b.readUInt32LE(end) !== 0x06054b50; --end) {}
  if (end < 0) throw Error('ZIP end not found');
  const count = b.readUInt16LE(end+10); let off = b.readUInt32LE(end+16); const entries = new Map();
  for (let i=0;i<count;i++) {
    if (b.readUInt32LE(off) !== 0x02014b50) throw Error('Bad ZIP directory');
    const method=b.readUInt16LE(off+10), size=b.readUInt32LE(off+20), n=b.readUInt16LE(off+28), x=b.readUInt16LE(off+30), c=b.readUInt16LE(off+32), local=b.readUInt32LE(off+42);
    const name=b.toString('utf8',off+46,off+46+n);
    if (entries.has(name)) throw Error('Duplicate ZIP entry ' + name);
    entries.set(name, () => { const start=local+30+b.readUInt16LE(local+26)+b.readUInt16LE(local+28); const bytes=b.subarray(start,start+size); if(method===0) return bytes; if(method===8) return zlib.inflateRawSync(bytes); throw Error('ZIP method ' + method); });
    off += 46+n+x+c;
  }
  return entries;
}
function classInfo(b) {
  let p=8; const u1=()=>b[p++], u2=()=>{const n=b.readUInt16BE(p);p+=2;return n;}, u4=()=>{const n=b.readUInt32BE(p);p+=4;return n;};
  const count=u2(), pool=new Array(count);
  for(let i=1;i<count;i++) { const t=u1(); if(t===1){const n=u2(); pool[i]={t,s:b.toString('utf8',p,p+n)};p+=n;} else if([3,4].includes(t)){p+=4;pool[i]={t};}else if([5,6].includes(t)){p+=8;pool[i]={t};i++;}else if([7,8,16,19,20].includes(t)){pool[i]={t,a:u2()};}else if([9,10,11,12,17,18].includes(t)){pool[i]={t,a:u2(),b:u2()};}else if(t===15){pool[i]={t,a:u1(),b:u2()};}else throw Error('CP tag '+t); }
  const utf=i=>pool[i]?.s, cls=i=>i?utf(pool[i].a):null;
  function attrs(){const out=[];for(let n=u2();n--;){const name=utf(u2()), len=u4(), start=p;p+=len;out.push({name,start,len,sha256:sha(b.subarray(start,p))});}return out;}
  const access=u2(), name=cls(u2()), superclass=cls(u2()), interfaces=[];
  for(let n=u2();n--;)interfaces.push(cls(u2()));
  function members(){const out=[];for(let n=u2();n--;){const access=u2(),name=utf(u2()),descriptor=utf(u2()),attributes=attrs();out.push({access,name,descriptor,attributes});}return out;}
  const fields=members(), methods=members(), attributes=attrs();
  const inner=attributes.find(a=>a.name==='InnerClasses'), innerClasses=[];
  if(inner){let q=inner.start;for(let n=b.readUInt16BE(q),i=0;i<n;i++){const a=q+2+i*8;innerClasses.push({inner:cls(b.readUInt16BE(a)),outer:cls(b.readUInt16BE(a+2)),name:utf(b.readUInt16BE(a+4))||null,access:b.readUInt16BE(a+6)});}}
  return {name,major:b.readUInt16BE(6),minor:b.readUInt16BE(4),access,superclass,interfaces,fields,methods,attributes,innerClasses,classReferences:pool.filter(v=>v?.t===7).map(v=>utf(v.a)).sort(),parsedBytes:p,totalBytes:b.length};
}
function inspect() {
  if(fs.existsSync(abs(`${own}/evidence/admission-screen.json`))) throw Error('Attempt already inspected; do not overwrite');
  const pins = ['lunar-original.jar','decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md','fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md','fabric-mod/docs/deobfuscation/REAL-MODULE-FLOWS-BATCH-01.md','fabric-mod/docs/generated/native-module-traces.csv','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',j8+'javac.exe',j21+'javac.exe',j21+'javap.exe',j21+'java.exe'].map(record);
  if(!fs.existsSync(abs(`${own}/evidence/input-pins.json`))) json(`${own}/evidence/input-pins.json`, {observed:new Date().toISOString(), qualification:'Pins follow initial orientation reads; no retrospective timing claim.',files:pins});
  const entries=zip('lunar-original.jar');
  const closure=[...entries.keys()].filter(n=>n===owner+'.class'||n.startsWith(owner+'$')&&n.endsWith('.class')).sort();
  const classes=closure.map(entry=>{const bytes=entries.get(entry)();write(`${own}/original/${entry}`,bytes);return {entry,sha256:sha(bytes),bytes:bytes.length,...classInfo(bytes)};});
  json(`${own}/evidence/original-closure.json`, {owner,selection:'Native LIGHTING settings/lifecycle owner plus every original owner$*.class; providers are dependencies only.',classes});
  const identities=new Set(), admissionFiles=[]; const seen=new Set();
  function visit(p){
    if(seen.has(p))return;seen.add(p);const o=JSON.parse(fs.readFileSync(abs(p),'utf8'));admissionFiles.push(record(p));
    const classRows = Array.isArray(o.classes) ? o.classes : Array.isArray(o.accepted) ? o.accepted : Array.isArray(o.rows) ? o.rows : null;
    if(classRows){for(const c of classRows){if(!c.entry?.endsWith('.class'))throw Error('Unknown class row '+p);identities.add(c.entry);}return;}
    if(Array.isArray(o.entries)){for(const c of o.entries){const e=typeof c==='string'?c:c.entry;if(!e?.endsWith('.class'))throw Error('Unknown entry row '+p);identities.add(e);}return;}
    for(const v of [o.previous,o.previous_admission_ledger,o.baseline,o.contribution,...(o.contributions||[])]){
      if(!v?.path)continue;if(v.sha256&&sha(fs.readFileSync(abs(v.path)))!==v.sha256)throw Error('Admission pin mismatch '+v.path);visit(v.path);
    }
  }
  visit('decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json');
  // v9's incremental base refers to the predecessor through a differently shaped record.
  if(identities.size!==663) throw Error('Admission union count differs: '+identities.size);
  const overlaps=closure.filter(n=>identities.has(n));
  json(`${own}/evidence/admission-screen.json`, {baseline:'admissions-016',admittedIdentityCount:identities.size,selected:closure,overlaps,files:admissionFiles});
  if(overlaps.length) throw Error('Owner already admitted');
  const sources=[];
  for(const tree of ['raw','readable']) {const input=`decompiled/render-complete/${tree}/${owner}.java`;const output=`${own}/navigation/${tree}/${owner}.java`;write(output,fs.readFileSync(abs(input)));sources.push({input:record(input),snapshot:record(output)});}
  write(`${own}/sources/${owner}.java`,fs.readFileSync(abs(`decompiled/render-complete/readable/${owner}.java`)));
  json(`${own}/evidence/source-provenance.json`,{sources,candidate:record(`${own}/sources/${owner}.java`),sourceEdits:[],claim:'Unmodified CFR navigation source, not claimed recovered before compilation/comparison.'});
  console.log(JSON.stringify({owner,closure,admittedIdentityCount:identities.size,overlaps,methods:classes.map(c=>({entry:c.entry,count:c.methods.length}))},null,2));
}
function measure() {
  if(fs.existsSync(abs(`${own}/evidence/javac-direct.command.json`)))throw Error('Compiler receipt already exists; refusing replay');
  fs.mkdirSync(abs(`${build}/classes`),{recursive:true});fs.mkdirSync(abs(`${build}/empty-sourcepath`),{recursive:true});
  const receipts=[];
  receipts.push(run('javac8-version',j8+'javac.exe',['-version']));
  receipts.push(run('java21-version',j21+'java.exe',['-version']));
  const original=JSON.parse(fs.readFileSync(abs(`${own}/evidence/original-closure.json`)));
  for(let i=0;i<original.classes.length;i++)receipts.push(run(`javap-original-${i}`,j21+'javap.exe',['-p','-c','-s','-v','-classpath',abs('lunar-original.jar'),original.classes[i].name.replaceAll('/','.') ]));
  const args=['-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-Xmaxerrs','30','-classpath',abs('lunar-original.jar'),'-sourcepath',abs(`${build}/empty-sourcepath`),'-d',abs(`${build}/classes`),abs(`${own}/sources/${owner}.java`)];
  receipts.push(run('javac-direct',j8+'javac.exe',args));
  const emitted=files(`${build}/classes`).filter(p=>p.endsWith('.class')).map(p=>({...record(p),entry:p.slice((`${build}/classes/`).length),internalName:classInfo(fs.readFileSync(abs(p))).name}));
  json(`${own}/evidence/emitted-direct.json`,{classes:emitted,completeExpectedClosure:original.classes.map(c=>c.entry),count:emitted.length});
  fs.mkdirSync(abs(`${build}/verifier-tool`),{recursive:true});
  const toolCompile=run('javac-verifier',j21+'javac.exe',['--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-d',abs(`${build}/verifier-tool`),abs('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')]);receipts.push(toolCompile);
  if(toolCompile.exit===0)receipts.push(run('strict-direct',j21+'java.exe',['-Xmx768m','-cp',abs(`${build}/verifier-tool`),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',abs(`${build}/classes`),'--output',abs(`${build}/strict-direct.json`)]));
  if(fs.existsSync(abs(`${build}/strict-direct.json`)))write(`${own}/evidence/strict-direct.json`,fs.readFileSync(abs(`${build}/strict-direct.json`)));
  json(`${own}/evidence/invocations.json`,receipts);
  console.log(JSON.stringify({receipts:receipts.map(r=>({label:r.label,exit:r.exit})),emitted},null,2));
}
function measure21() {
  if(fs.existsSync(abs(`${own}/evidence/javac-direct21.command.json`)))throw Error('Corrected compiler receipt already exists; refusing replay');
  fs.mkdirSync(abs(`${build}/classes-direct21`),{recursive:true});
  const receipts=JSON.parse(fs.readFileSync(abs(`${own}/evidence/invocations.json`),'utf8'));
  receipts.push(run('javac21-version',j21+'javac.exe',['-version']));
  const args=['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-Xmaxerrs','30','-classpath',abs('lunar-original.jar'),'-sourcepath',abs(`${build}/empty-sourcepath`),'-d',abs(`${build}/classes-direct21`),abs(`${own}/sources/${owner}.java`)];
  receipts.push(run('javac-direct21',j21+'javac.exe',args));
  const emitted=files(`${build}/classes-direct21`).filter(p=>p.endsWith('.class')).map(p=>({...record(p),entry:p.slice((`${build}/classes-direct21/`).length),internalName:classInfo(fs.readFileSync(abs(p))).name}));
  json(`${own}/evidence/emitted-direct21.json`,{classes:emitted,count:emitted.length});
  receipts.push(run('strict-direct21',j21+'java.exe',['-Xmx768m','-cp',abs(`${build}/verifier-tool`),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',abs(`${build}/classes-direct21`),'--output',abs(`${build}/strict-direct21.json`)]));
  if(fs.existsSync(abs(`${build}/strict-direct21.json`)))write(`${own}/evidence/strict-direct21.json`,fs.readFileSync(abs(`${build}/strict-direct21.json`)));
  json(`${own}/evidence/invocations.json`,receipts);
  console.log(JSON.stringify({receipts:receipts.slice(-3).map(r=>({label:r.label,exit:r.exit})),emitted},null,2));
}
if(process.argv[2]==='inspect')inspect();
else if(process.argv[2]==='measure')measure();
else if(process.argv[2]==='measure21')measure21();
else throw Error('Use inspect, measure or measure21');
