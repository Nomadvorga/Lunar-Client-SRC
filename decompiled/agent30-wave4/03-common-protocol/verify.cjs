'use strict';
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');
const crypto = require('node:crypto');
const root = process.cwd();
const task = path.join(root, 'decompiled/agent30-wave4/03-common-protocol');
const runs = [
  {name:'current', source:path.join(root,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'), output:path.join(task,'evidence/current-strict.json')},
  {name:'historical', source:path.join(root,'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java'), output:path.join(task,'evidence/historical-strict.json')}
];
const java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
const receipts=[];
for(const run of runs){
  const args=['-Xmx768m',run.source,'--original',path.join(root,'lunar-original.jar'),'--recompiled',path.join(task,'build/classes'),'--output',run.output];
  const r=cp.spawnSync(java,args,{cwd:root,encoding:'utf8',maxBuffer:8*1024*1024});
  const stdout=r.stdout||'',stderr=r.stderr||'';
  const base=`${run.name}-strict`;
  fs.writeFileSync(path.join(task,'evidence',base+'.stdout.txt'),stdout); fs.writeFileSync(path.join(task,'evidence',base+'.stderr.txt'),stderr);
  receipts.push({name:run.name,executable:java,arguments:args,exitCode:r.status,signal:r.signal,report:run.output.replace(root+path.sep,'').replaceAll(path.sep,'/'),stdout:{path:`decompiled/agent30-wave4/03-common-protocol/evidence/${base}.stdout.txt`,bytes:Buffer.byteLength(stdout),sha256:crypto.createHash('sha256').update(stdout).digest('hex')},stderr:{path:`decompiled/agent30-wave4/03-common-protocol/evidence/${base}.stderr.txt`,bytes:Buffer.byteLength(stderr),sha256:crypto.createHash('sha256').update(stderr).digest('hex')}});
}
fs.writeFileSync(path.join(task,'evidence/verify.json'),JSON.stringify({schema:'task03-dual-verifier-receipts-v1',java,receipts},null,2)+'\n');
for(const r of receipts){const x=JSON.parse(fs.readFileSync(path.join(root,r.report),'utf8')); console.log(JSON.stringify({name:r.name,exitCode:r.exitCode,selected:x.selected,matched:x.matched,mismatched:x.mismatched,unresolved:x.unresolved,originalMissing:x.original_missing,errors:x.errors},null,2));}
if(receipts.some(x=>x.exitCode!==0))process.exit(1);
