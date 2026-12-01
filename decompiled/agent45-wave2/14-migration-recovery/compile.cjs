'use strict';
const {fs,path,own,build,jdk17,jdk21,targets,abs,rel,pin,json,write,save,run,files} = require('./lib.cjs');
const mode = process.argv[2];
if (!['plain','hidden','repaired'].includes(mode)) throw Error('Expected plain, hidden, or repaired');
const java17 = path.join(jdk17,'bin/java.exe');
const javac17 = path.join(jdk17,'bin/javac.exe');
const java21 = path.join(jdk21,'bin/java.exe');
const toolRoot = path.join(build,'tool-classes');
const emptySource = path.join(build,'empty-sourcepath');
const trial = path.join(build,mode);
const classes = path.join(trial,'classes');
for (const d of [emptySource,classes]) { if (fs.existsSync(d) && d===classes) throw Error('Trial output exists'); fs.mkdirSync(d,{recursive:true}); }
if (mode==='plain') {
  fs.mkdirSync(toolRoot,{recursive:true});
  const worker = run('compile-worker',javac17,['--release','17','-g:none','-proc:none','-d',path.join(toolRoot,'worker'),abs('fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java')]);
  if(worker.exit!==0) throw Error('Worker compile failed');
  const verifier = run('compile-verifier',path.join(jdk21,'bin/javac.exe'),['-g:none','-proc:none','-d',path.join(toolRoot,'verifier'),abs('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')]);
  if(verifier.exit!==0) throw Error('Verifier compile failed');
}
const srcRoot = path.join(own,mode==='repaired'?'sources-repaired':'sources-raw');
const sources = targets.map(t=>path.join(srcRoot,t.owner+'.java'));
const args = ['-encoding','UTF-8','-proc:none','-implicit:none','-g:none','--release','17','-sourcepath',emptySource,'-classpath',abs('lunar-original.jar'),'-d',classes,...sources];
const hidden = [
  'com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  'com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
];
const argumentPath = path.join(own,'evidence',mode+'-compiler-argv.nul'); write(argumentPath,args.join('\0'));
save(path.join(own,'evidence',mode+'-compiler-inputs.json'),{sources:sources.map(pin),classpath:[pin('lunar-original.jar')],sourcepath:rel(emptySource),annotationProcessing:false,implicitSourceCompilation:false,release:17,javac:pin(javac17),javaLauncher:pin(java17),compilerWorker:mode==='plain'?null:pin('fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'),hiddenClasses:mode==='plain'?[]:hidden,argv:args});
const r = mode==='plain' ? run('compile-'+mode,javac17,args) : run('compile-'+mode,java17,['-Xmx768m','-cp',path.join(toolRoot,'worker'),'OriginalSourceCompiler','--arguments',argumentPath,'--source-count','2','--hidden-classes',hidden.join(',')]);
const emitted = files(classes).filter(p=>p.endsWith('.class')).map(p=>({entry:path.relative(classes,p).replaceAll('\\','/'),...pin(p)}));
for(const c of emitted) write(path.join(own,'artifacts',mode,c.entry),fs.readFileSync(abs(c.path)));
const expected = json(path.join(own,'evidence/original-and-source-inputs.json')).targetClosure;
const actual = emitted.map(c=>c.entry);
const emission = {mode,compileExit:r.exit,expected,actual,completeClosure:JSON.stringify([...expected].sort())===JSON.stringify([...actual].sort()),emitted,compilerReceipt:r.receipt};
save(path.join(own,'evidence',mode+'-emission.json'),emission);
console.log(JSON.stringify({mode,compileExit:r.exit,emitted:actual,diagnostics:r.stderr.slice(0,10000)},null,2));
if(emitted.length) {
  const strictPath=path.join(own,'evidence',mode+'-strict-full.json');
  const s=run('strict-'+mode,java21,['-Xmx768m','-cp',path.join(toolRoot,'verifier'),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',classes,'--output',strictPath]);
  const d=json(strictPath);
  const summary={mode,exit:s.exit,receipt:s.receipt,report:pin(strictPath),selected:d.selected,matched:d.matched,mismatched:d.mismatched,unresolved:d.unresolved,scopeMatches:d.selected_scope_matches,results:d.results,errors:d.errors};
  save(path.join(own,'evidence',mode+'-strict-summary.json'),summary);
  console.log(JSON.stringify(summary,null,2).slice(0,14000));
  for(const t of targets) if(actual.includes(t.owner+'.class')) {
    run('javap-'+mode+'-'+t.slot,path.join(jdk21,'bin/javap.exe'),['-classpath',classes,'-p','-c','-s','-v',t.owner.replaceAll('/','.')]);
  }
}
