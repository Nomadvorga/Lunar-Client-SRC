// Additional bounded disassembly after inspecting the first-pass call operands.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {fileURLToPath} from 'node:url';
import {execFileSync} from 'node:child_process';
import readline from 'node:readline';
const out=path.dirname(fileURLToPath(import.meta.url));
const root=path.resolve(out,'../../..');
const evidence=path.join(out,'evidence');
const manifestPath=path.join(evidence,'manifest.json');
const manifest=JSON.parse(fs.readFileSync(manifestPath,'utf8'));
const javap='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe';
const jar=path.join(root,'lunar-original.jar');
const extras={
  'client-util':'com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC',
  'replay-module':'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCOIIIHIRCIHIRRROHHRIRIHHOOCR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'event-listener':'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOOIOHCCCRHHIIRHHIORRIOIRORICO',
  'event-bus':'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC',
};
const hashFile=p=>crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
for(const [label,owner] of Object.entries(extras)) {
  if(manifest.owners[label]) throw new Error('Already collected '+label);
  const args=['-classpath',jar,'-p','-c','-s',owner.replaceAll('/','.')];
  fs.writeFileSync(path.join(evidence,label+'.javap.txt'),execFileSync(javap,args,{encoding:'utf8',maxBuffer:8*1024*1024}));
  manifest.commands.push([javap,...args]);
  manifest.owners[label]=owner;
  const source=path.join(root,'decompiled/render-complete/readable',owner+'.java');
  manifest.inputs.push({owner,source_path:path.relative(root,source).replaceAll('\\','/'),source_sha256:hashFile(source)});
}
for(const label of ['auto-text-hotkey','toggle-sneak','keybind-dispatcher']) {
  const owner=manifest.owners[label];
  const args=['-classpath',jar,'-p','-v',owner.replaceAll('/','.')];
  const text=execFileSync(javap,args,{encoding:'utf8',maxBuffer:8*1024*1024});
  const start=text.indexOf('\nBootstrapMethods:');
  if(start<0)throw new Error('No bootstrap methods '+label);
  fs.writeFileSync(path.join(evidence,label+'.bootstraps.txt'),text.slice(start+1));
  manifest.commands.push([javap,...args]);
}
// Only bootstrap rows involving the selected event types or target modules.
const bootstrap=path.join(root,'fabric-mod/build/deobfuscation/bytecode/bootstrap-linkage.csv');
const lines=readline.createInterface({input:fs.createReadStream(bootstrap),crlfDelay:Infinity});
const needles=['key-event','mouse-event','toggle-sneak','auto-text-hotkey','keybind-dispatcher'].map(k=>manifest.owners[k]);
const selected=[];let header=true;
for await(const line of lines) {
  if(header){selected.push(line);header=false;continue;}
  if(needles.some(s=>line.includes(s)))selected.push(line);
}
fs.writeFileSync(path.join(evidence,'bootstrap-selected.csv'),selected.join('\n')+'\n');
manifest.bootstrap_selected_rows=selected.length-1;
manifest.bootstrap_index={path:'fabric-mod/build/deobfuscation/bytecode/bootstrap-linkage.csv',sha256:hashFile(bootstrap)};
fs.writeFileSync(manifestPath,JSON.stringify(manifest,null,2)+'\n');
console.log(JSON.stringify({new_disassemblies:Object.keys(extras),bootstrap_selected_rows:manifest.bootstrap_selected_rows},null,2));
