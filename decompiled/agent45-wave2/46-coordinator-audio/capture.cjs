'use strict';
const fs = require('node:fs'), path = require('node:path'), cp = require('node:child_process'), crypto = require('node:crypto'), assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../..'), dir = __dirname;
const relative = p => path.relative(root, p).replace(/\\/g, '/');
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const ref = p => ({path:relative(p), bytes:fs.statSync(p).size, sha256:sha(p)});
const save = (name, value) => fs.writeFileSync(path.join(dir,name), typeof value === 'string' ? value : JSON.stringify(value,null,2)+'\n', {flag:'wx'});
const owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICIRHCORRIORIIHIHICIIIHIOROHRC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const jar = path.join(root,'lunar-original.jar'), vf = path.join(root,'decompiled/tools/vineflower/vineflower-1.12.0.jar');
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const source = path.join(root,'decompiled/render-complete/raw',owner+'.java');
assert.equal(sha(jar),'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
assert.equal(sha(vf),'1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d');
save('input-pins.json',{jar:ref(jar),vineflower:ref(vf),cfr_source:ref(source),java:ref(path.join(jdk,'java.exe')),javap:ref(path.join(jdk,'javap.exe')),script:ref(__filename)});
function run(label, executable, args) {
 const started = new Date().toISOString();
 const p = cp.spawnSync(executable,args,{cwd:root,encoding:'utf8',timeout:60000,maxBuffer:16*1024*1024});
 save(label+'.stdout.txt',p.stdout||''); save(label+'.stderr.txt',p.stderr||'');
 save(label+'.receipt.json',{executable,arguments:args,started,ended:new Date().toISOString(),status:p.status,signal:p.signal,error:p.error?.message||null});
 assert.equal(p.status,0,p.stderr||p.error?.message); return p.stdout;
}
const ps = `$ErrorActionPreference='Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem
$audioBase='${dir.replace(/'/g,"''")}'
$audioOwner='${owner}'
$audioZip=[System.IO.Compression.ZipFile]::OpenRead('${jar.replace(/'/g,"''")}')
$audioOut=[System.IO.Compression.ZipFile]::Open([System.IO.Path]::Combine($audioBase,'provider-input.jar'),[System.IO.Compression.ZipArchiveMode]::Create)
try {
 $audioRows=@();$audioCount=0
 foreach($audioEntry in $audioZip.Entries){
  if($audioEntry.FullName.EndsWith('.class')){$audioCount++}
  $audioSelected=($audioEntry.FullName -eq ($audioOwner+'.class')) -or ($audioEntry.FullName.StartsWith($audioOwner+'$') -and $audioEntry.FullName.EndsWith('.class'))
  $audioResource=$audioEntry.FullName -eq 'assets/lunar/sound_mod/sound_mappings.json'
  if(!$audioSelected -and !$audioResource){continue}
  $audioStream=$audioEntry.Open();$audioMemory=[System.IO.MemoryStream]::new()
  try{$audioStream.CopyTo($audioMemory);$audioBytes=$audioMemory.ToArray()}finally{$audioStream.Dispose();$audioMemory.Dispose()}
  $audioHasher=[System.Security.Cryptography.SHA256]::Create()
  try{$audioDigest=[Convert]::ToHexString($audioHasher.ComputeHash($audioBytes)).ToLowerInvariant()}finally{$audioHasher.Dispose()}
  $audioRows+=@{entry=$audioEntry.FullName;bytes=$audioBytes.Length;sha256=$audioDigest;kind=$(if($audioSelected){'class'}else{'resource'})}
  if($audioSelected){$audioDestination=$audioOut.CreateEntry($audioEntry.FullName);$audioWrite=$audioDestination.Open();try{$audioWrite.Write($audioBytes,0,$audioBytes.Length)}finally{$audioWrite.Dispose()}}
  else{[System.IO.File]::WriteAllBytes([System.IO.Path]::Combine($audioBase,'sound_mappings.json'),$audioBytes)}
 }
 @{class_entries=$audioCount;selected=@($audioRows)}|ConvertTo-Json -Depth 8 -Compress
}finally{$audioOut.Dispose();$audioZip.Dispose()}
`;
save('extract-original.ps1',ps);
const archive = JSON.parse(run('extract-original','pwsh.exe',['-NoLogo','-NoProfile','-NonInteractive','-File',path.join(dir,'extract-original.ps1')]));
assert.equal(archive.class_entries,17432); assert.equal(archive.selected.filter(r=>r.kind==='class').length,2); assert.equal(archive.selected.filter(r=>r.kind==='resource').length,1);
save('original-entries.json',archive);
for (const [i,row] of archive.selected.filter(r=>r.kind==='class').entries()) run('javap-provider-'+i,path.join(jdk,'javap.exe'),['-classpath',jar,'-p','-c','-s',row.entry.slice(0,-6).replace(/\//g,'.')]);
fs.mkdirSync(path.join(dir,'vineflower-output'));
run('vineflower-provider',path.join(jdk,'java.exe'),['-Xmx512m','-jar',vf,'-log=ERROR','-thr=1',path.join(dir,'provider-input.jar'),path.join(dir,'vineflower-output')]);
const data = JSON.parse(fs.readFileSync(path.join(dir,'sound_mappings.json'),'utf8'));
function categories(obj,prefix='',depth=0,rows=[]) { for(const [key,value] of Object.entries(obj)){ const joined=prefix?prefix+'.'+key:key;rows.push({path:joined,pretty_name:value.pretty_name,depth}); if(value.sub_mappings)categories(value.sub_mappings,joined,depth+1,rows); }return rows; }
const summary = Object.fromEntries(['modern','legacy'].map(kind=>{assert(data[kind]);const names=Object.entries(data[kind].name_mappings),rows=categories(data[kind].category_mappings);assert(rows.every(r=>typeof r.pretty_name==='string'));assert(names.every(([k,v])=>typeof v==='string'));return [kind,{name_mappings:names.length,top_level_categories:Object.keys(data[kind].category_mappings).length,recursive_categories:rows.length,max_depth:Math.max(...rows.map(r=>r.depth)),categories:rows,name_samples:names.slice(0,8)}];}));
save('resource-summary.json',{resource:ref(path.join(dir,'sound_mappings.json')),top_level_keys:Object.keys(data),branches:summary});
assert.equal(sha(jar),JSON.parse(fs.readFileSync(path.join(dir,'input-pins.json'))).jar.sha256);
save('capture-result.json',{status:'STATIC_CAPTURE_COMPLETE',original_entries:archive.selected,resource_summary:ref(path.join(dir,'resource-summary.json')),vineflower_input:ref(path.join(dir,'provider-input.jar')),target_executions:0,compiler_invocations:0,strict_comparisons:0,jar_unchanged:true});
console.log(JSON.stringify({status:'PASS',original_classes:2,resource_entries:1,branches:Object.fromEntries(Object.entries(summary).map(([k,v])=>[k,{names:v.name_mappings,categories:v.recursive_categories,max_depth:v.max_depth}])),vineflower_output:fs.readdirSync(path.join(dir,'vineflower-output'))}));
