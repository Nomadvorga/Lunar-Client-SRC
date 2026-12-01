const fs = require('fs');
const path = require('path');
const cp = require('child_process');
const root = path.resolve(__dirname, '../../..');
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/';
const runner = path.join(__dirname,'run-tool.cjs');
const ownBuild = path.join(root,'fabric-mod/build/agent45-wave2/06-hitbox-recovery');
const empty = path.join(ownBuild,'empty-sourcepath');
fs.mkdirSync(empty,{recursive:true});
const deps = [path.join(__dirname,'dependencies/classes'),path.join(__dirname,'dependencies/lombok-1.18.30.jar'),path.join(__dirname,'dependencies/guava-33.3.1-jre.jar')].join(path.delimiter);
function run(label, exe, args) {
  const r=cp.spawnSync(process.execPath,[runner,label,exe,...args],{cwd:root,encoding:'utf8',maxBuffer:1024*1024});
  if(r.error)throw r.error;
  process.stdout.write(r.stdout||'');process.stderr.write(r.stderr||'');
  const receipt=JSON.parse(fs.readFileSync(path.join(__dirname,'evidence/commands',label,'receipt.json'),'utf8'));
  return receipt;
}
const results=[];
run('javac-version',jdk+'javac.exe',['-version']);
const manifest=JSON.parse(fs.readFileSync(path.join(__dirname,'evidence/source-hypotheses.json'),'utf8'));
for(const h of manifest.hypotheses){
  const dest=path.join(ownBuild,h.hypothesis,'classes');fs.mkdirSync(dest,{recursive:true});
  const args=['--release','17','-encoding','UTF-8','-g:none','-proc:none','-implicit:none','-Xmaxerrs','200','-sourcepath',empty,'-classpath',deps,'-d',dest,path.join(root,h.source.path)];
  const receipt=run('javac-'+h.hypothesis,jdk+'javac.exe',args);
  const emitted=[];
  function walk(p){for(const e of fs.readdirSync(p,{withFileTypes:true})){const f=path.join(p,e.name);if(e.isDirectory())walk(f);else if(e.name.endsWith('.class'))emitted.push(path.relative(dest,f).replaceAll('\\','/'));}}
  walk(dest);
  results.push({hypothesis:h.hypothesis,compilerExit:receipt.exitCode,source:h.source,emitted:emitted.sort(),strictOracle:emitted.length===0?'NOT_RUN_NO_EMITTED_CLASSES':'REQUIRES_FOLLOWUP',completeOwnerAccepted:false});
}
fs.writeFileSync(path.join(__dirname,'evidence/compilation-results.json'),JSON.stringify({schema:'task06-isolated-javac-results-v1',classpath:deps.split(path.delimiter),targetClassesOnClasspath:false,emptySourcepath:empty,results},null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify(results.map(r=>({hypothesis:r.hypothesis,exit:r.compilerExit,emitted:r.emitted.length}))));
