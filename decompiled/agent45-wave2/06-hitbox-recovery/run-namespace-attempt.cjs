const fs = require('fs');
const path = require('path');
const cp = require('child_process');
const crypto = require('crypto');
const root = path.resolve(__dirname,'../../..');
const own = 'decompiled/agent45-wave2/06-hitbox-recovery';
const build = 'fabric-mod/build/agent45-wave2/06-hitbox-recovery';
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/';
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
function put(relative,b){const p=path.join(root,own,relative);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,b,{flag:'wx'});return {path:path.relative(root,p).replaceAll('\\','/'),sha256:hash(b),bytes:Buffer.byteLength(b)};}
function run(label,exe,args){const r=cp.spawnSync(process.execPath,[path.join(__dirname,'run-tool.cjs'),label,exe,...args],{cwd:root,encoding:'utf8',maxBuffer:1024*1024});if(r.error)throw r.error;process.stdout.write(r.stdout||'');process.stderr.write(r.stderr||'');return JSON.parse(fs.readFileSync(path.join(__dirname,'evidence/commands',label,'receipt.json'),'utf8'));}
const suppliers = fs.readFileSync(path.join(__dirname,'evidence/compiler-suppliers.tsv'),'utf8').trim().split(/\r?\n/).slice(1).map(line=>{const [entry,sha256,bytes,reason]=line.split('\t');return {entry,sha256,bytes:Number(bytes),reason};});
const originalClosure = fs.readFileSync(path.join(__dirname,'evidence/original-closure.tsv'),'utf8').trim().split(/\r?\n/).slice(1).map(line=>{const [entry,sha256,bytes]=line.split('\t');return {entry,sha256,bytes:Number(bytes)};});
const booleanOwner = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const booleanTemporary = booleanOwner.slice(0,booleanOwner.lastIndexOf('/')+1)+'Task06BooleanSetting';
const base = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const getterDescriptor = '()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;';
function supplier(owner){const row=suppliers.find(s=>s.entry===owner+'.class');if(!row)throw Error('Supplier missing: '+owner);return row;}
const alias={original:booleanOwner,temporary:booleanTemporary,originalClassSha256:supplier(booleanOwner).sha256};
const viewConfig = {schemaVersion:1,originalJarSha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',aliases:[alias],visibility:[{owner:base,name:'RRHOIIORCCIIIOHRICCCOIRCCORIII',descriptor:getterDescriptor,expectedOriginalClassSha256:supplier(base).sha256}],classEntries:suppliers.map(s=>s.entry).sort()};
const config=put('namespace/view-config.json',JSON.stringify(viewConfig,null,2)+'\n');
const h2=JSON.parse(fs.readFileSync(path.join(__dirname,'evidence/source-hypotheses.json'),'utf8')).hypotheses.find(h=>h.hypothesis==='h2-compiler-namespace');
const source=fs.readFileSync(path.join(root,h2.source.path),'utf8');
const pattern=new RegExp(booleanOwner.replaceAll('/','.').replace(/[.*+?^${}()|[\]\\]/g,'\\$&')+'(?!\\.)','g');
let replacements=0;
const h3text=source.replace(pattern,()=>{replacements++;return booleanTemporary.replaceAll('/','.');});
if(replacements!==8)throw Error('Unexpected boolean type spelling count: '+replacements);
const sourcePath=h2.source.path.replace('/h2-compiler-namespace/','/h3-bounded-view/').slice(own.length+1);
const h3=put(sourcePath,h3text);
const dependencyPins=[];
for(const name of ['asm-9.8.jar','asm-commons-9.8.jar','asm-tree-9.8.jar']){const donor='decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/'+name;const b=fs.readFileSync(path.join(root,donor));dependencyPins.push({donor,sha256:hash(b),copy:put('dependencies/'+name,b)});}
const cpAsm=dependencyPins.map(p=>path.join(root,p.copy.path)).join(path.delimiter);
const toolClasses=path.join(root,build,'namespace-tool-classes');fs.mkdirSync(toolClasses,{recursive:true});
const toolSource='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java';
const compileTool=run('namespace-tool-javac',jdk+'javac.exe',['--release','17','-encoding','UTF-8','-g:none','-proc:none','-implicit:none','-classpath',cpAsm,'-d',toolClasses,path.join(root,toolSource)]);
if(compileTool.exitCode!==0)throw Error('Namespace tool compilation failed');
const viewOutput=path.join(root,own,'namespace/supplier-view');
const view=run('namespace-build-view',jdk+'java.exe',['-cp',toolClasses+path.delimiter+cpAsm,'CompilationNamespaceView','build-view','--config',path.join(root,config.path),'--input',path.join(root,'lunar-original.jar'),'--output',viewOutput,'--tool-source',path.join(root,toolSource)]);
if(view.exitCode!==0)throw Error('Namespace view failed');
const classpath=[path.join(viewOutput,'view.jar'),path.join(__dirname,'dependencies/lombok-1.18.30.jar'),path.join(__dirname,'dependencies/guava-33.3.1-jre.jar')];
const dest=path.join(root,build,'h3-bounded-view/classes');fs.mkdirSync(dest,{recursive:true});
const receipt=run('javac-h3-bounded-view',jdk+'javac.exe',['--release','17','-encoding','UTF-8','-g:none','-proc:none','-implicit:none','-Xmaxerrs','200','-sourcepath',path.join(root,build,'empty-sourcepath'),'-classpath',classpath.join(path.delimiter),'-d',dest,path.join(root,h3.path)]);
const emitted=[];function walk(p){for(const e of fs.readdirSync(p,{withFileTypes:true})){const f=path.join(p,e.name);if(e.isDirectory())walk(f);else if(e.name.endsWith('.class')){const b=fs.readFileSync(f);emitted.push({entry:path.relative(dest,f).replaceAll('\\','/'),sha256:hash(b),bytes:b.length});}}}walk(dest);
let strict='NOT_RUN_NO_EMITTED_CLASSES';
let strictExit=null;
if(receipt.exitCode===0 && emitted.length===3){
  const aliases=[alias,...h2.originalToTemporary.map(a=>{const row=originalClosure.find(r=>r.entry===a.original+'.class');if(!row)throw Error('Original closure alias not found');return {...a,originalClassSha256:row.sha256};})];
  const restoreConfig=put('namespace/restore-config.json',JSON.stringify({schemaVersion:1,originalJarSha256:viewConfig.originalJarSha256,aliases},null,2)+'\n');
  const restored=path.join(root,own,'namespace/restored-h3');
  const r=run('namespace-restore-h3',jdk+'java.exe',['-cp',toolClasses+path.delimiter+cpAsm,'CompilationNamespaceView','restore','--config',path.join(root,restoreConfig.path),'--input',dest,'--output',restored,'--tool-source',path.join(root,toolSource)]);
  if(r.exitCode!==0)throw Error('Namespace restoration failed');
  const gate=run('strict-h3-native',jdk+'java.exe',[path.join(root,'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),'--original',path.join(root,'lunar-original.jar'),'--recompiled',path.join(restored,'classes'),'--output',path.join(__dirname,'evidence/h3-native-strict.json')]);
  strict='RUN_COMPLETE_NATIVE_CLOSURE';strictExit=gate.exitCode;
}
put('evidence/h3-results.json',JSON.stringify({schema:'task06-bounded-namespace-attempt-v1',source:h3,config,booleanTypeSpellingReplacements:replacements,dependencyPins,compilerExit:receipt.exitCode,emitted,strictOracle:strict,strictExit,expectedOriginalClosure:originalClosure.map(c=>c.entry),expectedTemporaryClosure:h2.originalToTemporary.map(a=>a.temporary+'.class'),supplierCount:suppliers.length,supplierViewContainsTargetClasses:false,methodBodiesInvented:false,annotation:'Supplier view changes one type identity and clears only ACC_SYNTHETIC on one existing real superclass method. No supplier source is rebuilt.'},null,2)+'\n');
console.log(JSON.stringify({hypothesis:'h3-bounded-view',exit:receipt.exitCode,emitted:emitted.length,strict,strictExit}));
