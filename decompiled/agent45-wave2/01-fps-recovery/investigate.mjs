import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {spawnSync} from 'node:child_process';
import {createRequire} from 'node:module';

const root = path.resolve(import.meta.dirname, '../../..');
const own = path.resolve(import.meta.dirname);
const build = path.join(root, 'fabric-mod/build/agent45-wave2/01-fps-recovery');
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const evidence = path.join(own, 'evidence');
const owner = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC';
const fps = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const typed = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC';
fs.mkdirSync(evidence, {recursive:true});
fs.mkdirSync(build, {recursive:true});
const rel = p => path.relative(root, p).replaceAll('\\','/');
const hash = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const pin = p => ({path:rel(path.resolve(root,p)), sha256:hash(path.resolve(root,p)), bytes:fs.statSync(path.resolve(root,p)).size});
const readJson = p => JSON.parse(fs.readFileSync(path.resolve(root,p),'utf8').replace(/^\uFEFF/,''));
const writeJson = (p,v) => fs.writeFileSync(p,JSON.stringify(v,null,2)+'\n');
function run(label, exe, args, cwd=root) {
  const receipt = path.join(evidence,label+'.command.json');
  if(fs.existsSync(receipt)) throw new Error('Refusing to replay '+label);
  writeJson(receipt,{executable:exe,args,cwd,started_at:new Date().toISOString()});
  const r=spawnSync(exe,args,{cwd,encoding:'utf8',timeout:180000,maxBuffer:32*1024*1024,windowsHide:true});
  fs.writeFileSync(path.join(evidence,label+'.stdout.log'),r.stdout??'');
  fs.writeFileSync(path.join(evidence,label+'.stderr.log'),r.stderr??'');
  writeJson(path.join(evidence,label+'.result.json'),{exit_code:r.status,signal:r.signal,error:r.error?.message??null,finished_at:new Date().toISOString()});
  if(r.error) throw r.error;
  return r;
}

const phase=process.argv[2];
if(phase==='inspect') {
  const require=createRequire(import.meta.url);
  const rowsFor=require(path.join(root,'decompiled/roundtrip-candidates/coordinator-admissions-v10/admission-rows.cjs'));
  const records=[], contributions=[], rows=[];
  let cursor='decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json';
  while(cursor) {
    const a=readJson(cursor); records.push(pin(cursor));
    const refs=[...(a.contribution?.path?[a.contribution]:[]),...(a.contributions??[]),...(a.baseline?.path?[a.baseline]:[])];
    for(const ref of refs) {
      if(!ref.path)continue;
      const m=readJson(ref.path);
      if(ref.sha256 && hash(path.join(root,ref.path))!==ref.sha256)throw new Error('Admission pin mismatch '+ref.path);
      const entries=rowsFor(m);
      if(!entries)throw new Error('Unknown admission rows '+ref.path);
      contributions.push({...pin(ref.path),row_count:entries.length});
      for(const r of entries)rows.push({manifest:ref.path,...(typeof r==='string'?{entry:r}:r)});
    }
    cursor=a.previous?.path;
  }
  const entries=[...new Set(rows.map(r=>r.entry??r.class_entry??r.name))].sort();
  if(entries.some(e=>typeof e!=='string'))throw new Error('Missing admission entry');
  if(entries.length!==663)throw new Error('Expected 663 admitted identities, found '+entries.length);
  const selected=rows.filter(r=>(r.entry??r.class_entry??r.name)===fps+'.class');
  const helperAdmitted=entries.filter(e=>e===owner+'.class'||e.startsWith(owner+'$'));
  writeJson(path.join(evidence,'admission-check.json'),{checkpoint:'admissions-016',records,contributions,admitted_union:entries.length,fps_owner:selected,selected_helper_admitted:helperAdmitted});
  if(helperAdmitted.length)throw new Error('Helper is already admitted');
  const inputs=['lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java','decompiled/roundtrip-candidates/coordinator-admissions-v10/admission-rows.cjs','decompiled/roundtrip-candidates/fps-v2/evidence/summary.json','decompiled/roundtrip-candidates/fps-v2/alias-experiment/README.md','decompiled/roundtrip-candidates/fps-v3/README.md','fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md','decompiled/render-complete/raw/'+owner+'.java','decompiled/render-complete/readable/'+owner+'.java','decompiled/render-complete/raw/'+typed+'.java','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar'];
  writeJson(path.join(evidence,'input-pins-before.json'),inputs.map(pin));
  const extractDir=path.join(build,'original-closure');fs.mkdirSync(extractDir,{recursive:true});
  const powershell=`Add-Type -AssemblyName System.IO.Compression.FileSystem\n$z=[IO.Compression.ZipFile]::OpenRead('${path.join(root,'lunar-original.jar').replaceAll("'","''")}')\ntry { $entries=@($z.Entries | Where-Object { $_.FullName -eq '${owner}.class' -or $_.FullName.StartsWith('${owner}$') }); foreach($e in $entries){$dest=Join-Path '${extractDir.replaceAll("'","''")}' $e.FullName; [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($dest))|Out-Null;[IO.Compression.ZipFileExtensions]::ExtractToFile($e,$dest,$false)}; $entries | Select-Object FullName,Length | ConvertTo-Json } finally {$z.Dispose()}`;
  const extracted=run('01-original-closure','pwsh',['-NoProfile','-Command',powershell]);
  if(extracted.status!==0)throw new Error('Closure extraction failed');
  const closure=JSON.parse(extracted.stdout);
  writeJson(path.join(evidence,'original-closure.json'),closure.map(r=>({...r,...pin(path.join(extractDir,r.FullName))})));
  for(const [i,n] of [owner,owner+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',fps,typed].entries()) {
    const r=run('02-javap-'+i,path.join(jdk,'javap.exe'),['-J-Xmx512m','-p','-s','-c','-v','-classpath',path.join(root,'lunar-original.jar'),n.replaceAll('/','.')]);
    if(r.status!==0)throw new Error('javap failed '+n);
  }
  run('03-javac-version',path.join(jdk,'javac.exe'),['-version']);
  const sourceDir=path.join(own,'attempt-01/sources',path.dirname(owner));fs.mkdirSync(sourceDir,{recursive:true});
  fs.copyFileSync(path.join(root,'decompiled/render-complete/raw',owner+'.java'),path.join(own,'attempt-01/sources',owner+'.java'));
  console.log(JSON.stringify({admitted:entries.length,helperAdmitted,closure,source:rel(path.join(own,'attempt-01/sources',owner+'.java'))}));
} else if(phase==='fork') {
  const from=process.argv[3], to=process.argv[4];
  if(!/^attempt-\d\d$/.test(from??'')||!/^attempt-\d\d$/.test(to??''))throw new Error('Invalid attempt');
  const src=path.join(own,from,'sources',owner+'.java'), dest=path.join(own,to,'sources',owner+'.java');
  if(fs.existsSync(dest))throw new Error('Destination exists');
  fs.mkdirSync(path.dirname(dest),{recursive:true});fs.copyFileSync(src,dest);
  writeJson(path.join(evidence,to+'-fork.json'),{input:pin(src),output:pin(dest)});
  console.log(rel(dest));
} else if(phase==='compile') {
  const attempt=process.argv[3];
  if(!/^attempt-\d\d$/.test(attempt??''))throw new Error('Invalid attempt');
  const out=path.join(build,attempt);if(fs.existsSync(out))throw new Error('Attempt output already exists');
  fs.mkdirSync(path.join(out,'classes'),{recursive:true});fs.mkdirSync(path.join(out,'empty-sourcepath'));
  const source=path.join(own,attempt,'sources',owner+'.java');
  const cp=[path.join(root,'lunar-original.jar'),path.join(root,'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar')];
  const args=['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',path.join(out,'empty-sourcepath'),'-classpath',cp.join(path.delimiter),'-d',path.join(out,'classes'),source];
  const filtered=process.argv[4]==='lookup-filter';
  const hidden=['com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'];
  writeJson(path.join(evidence,attempt+'-inputs.json'),{source:pin(source),classpath:cp.map(pin),compiler:pin(path.join(jdk,'javac.exe')),options:args,original_jar:pin('lunar-original.jar'),oracle:pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),hidden_classes:filtered?hidden:[],compiler_worker:filtered?pin('fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'):null});
  let compile;
  if(filtered) {
    const argvPath=path.join(evidence,attempt+'-compiler-arguments.nul');fs.writeFileSync(argvPath,args.slice(1).join('\0'));
    compile=run(attempt+'-compile',path.join(jdk,'java.exe'),['-Xmx768m',path.join(root,'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'),'--arguments',argvPath,'--source-count','1','--hidden-classes',hidden.join(',')]);
  } else compile=run(attempt+'-compile',path.join(jdk,'javac.exe'),args);
  function classFiles(dir) {return fs.readdirSync(dir,{withFileTypes:true}).flatMap(d=>d.isDirectory()?classFiles(path.join(dir,d.name)):d.name.endsWith('.class')?[path.join(dir,d.name)]:[]);}
  const emitted=classFiles(path.join(out,'classes'));
  writeJson(path.join(evidence,attempt+'-emitted.json'),emitted.map(p=>({entry:path.relative(path.join(out,'classes'),p).replaceAll('\\','/'),...pin(p)})));
  let strict=null;
  if(emitted.length) {
    const strictPath=path.join(evidence,attempt+'-strict.json');
    const r=run(attempt+'-strict',path.join(jdk,'java.exe'),['-Xmx768m',path.join(root,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),'--original',path.join(root,'lunar-original.jar'),'--recompiled',path.join(out,'classes'),'--output',strictPath]);
    strict={exit:r.status,report:pin(strictPath)};
    for(const [i,p] of emitted.entries())run(attempt+'-javap-'+i,path.join(jdk,'javap.exe'),['-J-Xmx512m','-p','-s','-c','-v',p]);
  }
  console.log(JSON.stringify({attempt,compile_exit:compile.status,emitted:emitted.length,strict}));
} else if(phase==='supplemental') {
  const attempt=process.argv[3];
  if(!/^attempt-\d\d$/.test(attempt??''))throw new Error('Invalid attempt');
  const tool=path.join(root,'fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java');
  writeJson(path.join(evidence,attempt+'-supplemental-inputs.json'),{tool:pin(tool),source:pin(path.join(own,attempt,'sources',owner+'.java')),strict:pin(path.join(evidence,attempt+'-strict.json'))});
  for(const [i,n] of [owner,owner+'$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'].entries()) {
    run(attempt+'-type-annotations-'+i,path.join(jdk,'java.exe'),['-Xmx768m',tool,'--original-jar',path.join(root,'lunar-original.jar'),'--generated',path.join(build,attempt,'classes',n+'.class'),'--owner',n,'--selection','all','--source',path.join(own,attempt,'sources',owner+'.java'),'--tool-source',tool,'--report',path.join(evidence,attempt+'-type-annotations-'+i+'.json'),'--strict-report',path.join(evidence,attempt+'-strict.json')]);
  }
  run(attempt+'-nullable-declaration',path.join(jdk,'javap.exe'),['-J-Xmx512m','-p','-v','-classpath',path.join(root,'lunar-original.jar'),'org.jetbrains.annotations.Nullable']);
  console.log(JSON.stringify({attempt,supplemental_reports:2,strict_status_changed:false}));
} else if(phase==='flow') {
  run('04-typed-factory-anonymous-javap',path.join(jdk,'javap.exe'),['-J-Xmx512m','-p','-s','-c','-v','-classpath',path.join(root,'lunar-original.jar'),(typed+'$1').replaceAll('/','.')]);
  writeJson(path.join(evidence,'compiler-context-current.json'),['release','lib/modules','lib/ct.sym','jmods/jdk.compiler.jmod','bin/java.exe','bin/javac.exe','bin/javap.exe'].map(p=>pin(path.join(jdk,'..',p))));
  console.log(JSON.stringify({original_anonymous_renderer_disassembled:true,compiler_context_pinned:'current, not retrospective timing proof'}));
} else if(phase==='preservation') {
  const inputs=readJson(path.join(evidence,'input-pins-before.json'));
  const checks=inputs.map(p=>({...p,current_sha256:hash(path.join(root,p.path)),unchanged:hash(path.join(root,p.path))===p.sha256}));
  writeJson(path.join(evidence,'input-preservation.json'),{all_unchanged:checks.every(c=>c.unchanged),checks});
  console.log(JSON.stringify({all_unchanged:checks.every(c=>c.unchanged),checked:checks.length}));
} else throw new Error('Use inspect, compile attempt-NN, or preservation');
