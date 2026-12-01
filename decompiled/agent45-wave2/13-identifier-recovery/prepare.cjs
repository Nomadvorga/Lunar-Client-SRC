'use strict';
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
process.chdir(root);
const own = 'decompiled/agent45-wave2/13-identifier-recovery';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const evidence = `${own}/evidence`;
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const selected = [
  {id:'identifier-bridge', owner:'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR'},
  {id:'cosmetic-resource-handles', owner:'com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'}
];
function command(exe, args, cwd, log) {
  const r = cp.spawnSync(exe,args,{cwd,encoding:'utf8',maxBuffer:16*1024*1024,timeout:120000});
  if (log) fs.writeFileSync(log, (r.stdout??'')+(r.stderr??''));
  const receipt={executable:exe,args,cwd,exit:r.status,signal:r.signal,error:r.error?.message,log};
  commands.push(receipt);
  if(r.status!==0)throw new Error(JSON.stringify(receipt));
  return r.stdout;
}
const commands=[];
const originalBytes = fs.readFileSync('lunar-original.jar');
const jarSha=sha(originalBytes);
if(jarSha!=='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441')throw new Error('Unexpected original JAR');
const entryList=command(`${jdk}/jar.exe`,['--list','--file',path.resolve('lunar-original.jar')],root).split(/\r?\n/).filter(Boolean);
const entries=new Set(entryList);
const inputs=['decompiled/agent45-wave2/README.md','fabric-mod/docs/deobfuscation/README.md','fabric-mod/docs/deobfuscation/RESOURCE-LOADING.md','fabric-mod/tools/deobfuscation/OriginalRoundtrip.java','fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'];
const records=[];
for(const s of selected) {
  const source=`decompiled/render-complete/raw/${s.owner}.java`;
  const target=`${own}/sources/${s.owner}.java`;
  if(fs.existsSync(target) && !fs.readFileSync(target).equals(fs.readFileSync(source)))throw new Error(`Different existing destination ${target}`);
  fs.mkdirSync(path.dirname(target),{recursive:true});
  fs.copyFileSync(source,target);
  const closure=entryList.filter(e=>e===`${s.owner}.class` || (e.startsWith(`${s.owner}$`)&&e.endsWith('.class')));
  if(closure.length!==1)throw new Error(`Inspect nested closure ${s.owner}`);
  const originalDir=path.resolve(`${evidence}/original/${s.id}`);
  fs.mkdirSync(originalDir,{recursive:true});
  command(`${jdk}/jar.exe`,['--extract','--file',path.resolve('lunar-original.jar'),...closure],originalDir,`${evidence}/${s.id}-extract.log`);
  const classBytes=fs.readFileSync(`${originalDir}/${s.owner}.class`);
  const binary=s.owner.replaceAll('/','.');
  const javapLog=`${evidence}/${s.id}-javap.txt`;
  command(`${jdk}/javap.exe`,['-classpath',path.resolve('lunar-original.jar'),'-v','-p','-c','-s',s.owner.replaceAll('/','.')],root,javapLog);
  const hidden = [binary];
  const packageClashes=[];
  let prefix=s.owner;
  while(prefix.includes('/')) {
    prefix=prefix.slice(0,prefix.lastIndexOf('/'));
    if(entries.has(`${prefix}.class`))packageClashes.push(prefix.replaceAll('/','.'));
  }
  const manifest = {
    schema:'original-roundtrip-batch-v1',id:`task13-${s.id}`,release:classBytes.readUInt16BE(6)-44,
    sourceRoot:`${own}/sources`,sources:[`${s.owner}.java`],
    classpath:['lunar-original.jar', ...(s.id==='cosmetic-resource-handles'?['decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar']:[])],
    hiddenClasspathClasses:hidden
  };
  const manifestPath=`${own}/${s.id}-manifest.json`;
  fs.writeFileSync(manifestPath,JSON.stringify(manifest,null,2)+'\n');
  inputs.push(source,target,manifestPath,...manifest.classpath.filter(p=>p!=='lunar-original.jar'));
  records.push({...s,source,fork:target,source_sha256:sha(fs.readFileSync(source)),fork_sha256:sha(fs.readFileSync(target)),manifest:manifestPath,original_class:{path:path.relative(root,`${originalDir}/${s.owner}.class`).replaceAll('\\','/'),bytes:classBytes.length,sha256:sha(classBytes),major:classBytes.readUInt16BE(6)},closure,package_collision_candidates:packageClashes,javap:javapLog});
}
const out={schema:'task13-preparation-v1',original_jar:{path:'lunar-original.jar',bytes:originalBytes.length,sha256:jarSha},records,inputs:[...new Set(inputs)].map(p=>({path:p,sha256:sha(fs.readFileSync(p)),bytes:fs.statSync(p).size})),commands};
fs.writeFileSync(`${evidence}/preparation.json`,JSON.stringify(out,null,2)+'\n');
console.log(JSON.stringify({original_jar:out.original_jar,records:out.records},null,2));
