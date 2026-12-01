import {fs,path,own,root,build,ev,C,T,owners,J17,J21,current,historical,asm,abs,rel,sha,pin,read,files,write,copy,assert,Zip,native} from './lib.mjs';
import {isDeepStrictEqual} from 'node:util';
const phase=process.argv[2];
const before=read(path.join(ev,'inputs-before.json'));for(const p of before.pins)assert(pin(p.path).sha256===p.sha256,'Pinned input drift '+p.path);
const empty=path.join(build,'empty-sourcepath'),toolDir=path.join(build,'tools'),asmCP=asm.map(abs).join(path.delimiter);
const pruner=path.join(own,'tools/PruneDeadFrameLocals.java'),restorer=path.join(own,'tools/RestoreSyntheticMethodNames.java');
const auditTool=path.join(own,'tools/AuditFrameBytes.java');
const classFile=(key,stage)=>path.join(build,key,stage,owners[key]+'.class');
const targetContext=['release','lib/modules','lib/ct.sym'].map(p=>J17+'/'+p);
function classes(key,stage){const dir=path.join(build,key,stage),found=files(dir).map(p=>({entry:path.relative(dir,p).replaceAll('\\','/'),...pin(p)}));return found;}
function single(key,stage,expected){const a=classes(key,stage);assert(a.length===1&&a[0].entry===owners[key]+'.class','Whole closure emission '+key+'/'+stage);if(expected)assert(a[0].sha256===expected,'Candidate hash did not reproduce '+key+'/'+stage);return a;}
if(phase==='tools'){
  fs.mkdirSync(empty,{recursive:true});
  const sources={current:copy(current,path.join(own,'tools/current/RecoveredClassVerifier.java')),historical:copy(historical,path.join(own,'tools/historical/RecoveredClassVerifier.java'))};
  copy('fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',pruner);copy('fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java',restorer);copy('decompiled/roundtrip-candidates/apollo-common-v9/AuditFrameBytes.java',auditTool);
  native('01-target-javac-version',J17+'/bin/javac.exe',['-version'],targetContext);
  native('02-tools-java-version',J21+'/bin/java.exe',['-version'],[J21+'/release',J21+'/lib/modules']);
  for(const key of ['current','historical']){const out=path.join(toolDir,key);fs.mkdirSync(out,{recursive:true});native('03-compile-'+key+'-verifier',J21+'/bin/javac.exe',['-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',empty,'-d',out,abs(sources[key].path)],[sources[key].path,J21+'/lib/modules',J21+'/lib/ct.sym']);}
  const adapters=path.join(toolDir,'adapters');fs.mkdirSync(adapters,{recursive:true});native('04-compile-adapters-and-frame-auditor',J21+'/bin/javac.exe',['-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',empty,'-cp',asmCP,'-d',adapters,pruner,restorer,auditTool],[pruner,restorer,auditTool,...asm,J21+'/lib/modules',J21+'/lib/ct.sym']);
  write(path.join(ev,'tool-emissions.json'),{verifiers:sources,emitted:files(toolDir).map(pin),target_classes_executed:false});
}else if(phase==='compile'){
  // The coordinates baseline is retained and replayed separately from the accepted repaired source.
  const nav=copy(C+'/sources/attempt-01/'+owners.coordinates+'.java',path.join(own,'sources/coordinates-navigation',owners.coordinates+'.java'));
  const repaired=path.join(own,'sources/coordinates',owners.coordinates+'.java');
  const lombok='decompiled/roundtrip-candidates/hud-editor/dependencies/lombok-1.18.30.jar';
  const jobs=[{key:'coordinates',stage:'navigation-raw',source:abs(nav.path),deps:[lombok],expected:'51aa147d19956d7a925c6628c675b41792c254b5976a0d2119e2ad79fd7476b3'},
    {key:'coordinates',stage:'raw',source:repaired,deps:[lombok],expected:'64d0645ff073f5028f716c39fcfac593758e8a95e129851bb87c8c78e16e10f0'},
    {key:'time',stage:'failed-trial01',source:path.join(own,'sources/time',owners.time+'.java'),deps:[T+'/dependencies/genuine-original-without-widget.jar'],exit:1},
    {key:'time',stage:'failed-trial02',source:path.join(own,'sources/time',owners.time+'.java'),deps:[T+'/dependencies/genuine-original-expanded-without-widget.jar'],exit:1},
    {key:'time',stage:'raw',source:path.join(own,'sources/time',owners.time+'.java'),deps:[T+'/dependencies/genuine-original-expanded-without-widget.jar',T+'/dependencies/overload-base-declaration.jar'],expected:'180a5d4e3c7e62fc03ed83bc6034a5c5ded6c942306ed0faab4353a0a3a5a7f8'}];
  const results=[];for(const j of jobs){const out=path.join(build,j.key,j.stage);assert(!fs.existsSync(out),'Fresh output needed');fs.mkdirSync(out,{recursive:true});const args=j.key==='coordinates'?['-J-Xmx256m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-g:none']:['-J-Xmx512m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-verbose'];args.push('-sourcepath',empty,'-classpath',j.deps.map(abs).join(path.delimiter),'-d',out,j.source);const receipt=native('05-compile-'+j.key+'-'+j.stage,J17+'/bin/javac.exe',args,[j.source,...j.deps,...targetContext],[j.exit??0]);const emitted=j.exit===1?classes(j.key,j.stage):single(j.key,j.stage,j.expected);if(j.exit===1)assert(emitted.length===0,'Failure emitted unexpected class');const errors=(fs.readFileSync(abs(receipt.stderr.path),'utf8').match(/error:/g)??[]).length;results.push({key:j.key,stage:j.stage,compiler_exit:receipt.exit,diagnostics:errors,source:pin(j.source),classpath:j.deps.map(pin),emitted,receipt:pin(path.join(ev,'commands',receipt.label,'receipt.json')),expected_hash_reproduced:j.expected?true:null,selected_implementation_on_classpath:false});}
  write(path.join(ev,'compile-reproduction.json'),{results});
}else if(phase==='adapt'){
  const cp=[path.join(toolDir,'adapters'),...asm.map(abs)].join(path.delimiter),toolInputs=[...files(path.join(toolDir,'adapters')),...asm];
  const mapping=copy(T+'/synthetic-method-names.tsv',path.join(own,'synthetic-method-names.tsv'));
  assert(fs.readFileSync(abs(mapping.path),'utf8').includes('class\t'+owners.time+'\t'+pin(classFile('time','raw')).sha256),'Name mapping complete candidate pin');
  native('06-time-restore-synthetic-name',J21+'/bin/java.exe',['-Xmx512m','-cp',cp,'RestoreSyntheticMethodNames',path.join(build,'time/raw'),abs(mapping.path),path.join(build,'time/named'),path.join(ev,'time-name-audit.json')],[classFile('time','raw'),mapping.path,restorer,...toolInputs]);
  single('time','named','3e9735ffb71719d6514a0c457fdbdf1cee4bdc3b555e7038c44cc5fe2675cdeb');
  const frameResults=[];for(const [key,stage,expected]of [['coordinates','raw','2aba89c2efc5e6e792f7f691aefd8f4d1ea57edee0a4fb6765ca594fe4a42e66'],['time','named','611d60a7ac2ebc708842f4c8cda958a86568717f3cb025ad1c3512aceb767d57']]){
    const input=path.join(build,key,stage),output=path.join(build,key,'final'),snapshot=path.join(build,key,'frame-input.tsv'),report=path.join(build,key,'frame-audit.json');
    native('07-'+key+'-frame-snapshot',J21+'/bin/java.exe',['-Xmx512m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',input,'--report',snapshot],[classFile(key,stage),pruner,...toolInputs]);
    native('08-'+key+'-frame-prune',J21+'/bin/java.exe',['-Xmx512m','-cp',cp,'PruneDeadFrameLocals','--input',input,'--expect-input',snapshot,'--source',pruner,'--encoding','compact','--output',output,'--report',report],[classFile(key,stage),snapshot,pruner,...toolInputs]);
    const emitted=single(key,'final',expected);const audit=read(report);assert(audit.classes.length===1&&audit.classes[0].idempotent&&audit.classes[0].only_stackmap_attribute_bytes_and_lengths_changed,'Adapter audit incomplete');
    const independent=path.join(ev,key+'-independent-frame-bytes.json');native('09-'+key+'-independent-frame-bytes',J21+'/bin/java.exe',['-Xmx512m','-cp',path.join(toolDir,'adapters'),'AuditFrameBytes',classFile(key,stage),classFile(key,'final'),independent],[auditTool,classFile(key,stage),classFile(key,'final'),...files(path.join(toolDir,'adapters'))]);
    assert(read(independent).all_nonframe_bytes_preserved,'Independent nonframe audit');frameResults.push({key,predecessor:pin(classFile(key,stage)),emitted,adapter_report:pin(report),independent_nonframe_audit:pin(independent),changed_frames:audit.classes[0].changed_frames,pruned_slots:audit.classes[0].pruned_slots});
  }
  for(const [key,stage]of [['coordinates','original'],['time','original'],['coordinates','navigation-raw'],['coordinates','raw'],['time','raw'],['time','named']]){const file=stage==='original'?path.join(build,'original',owners[key]+'.class'):classFile(key,stage);native('10-javap-'+key+'-'+stage,J21+'/bin/javap.exe',['-J-Xmx512m','-p','-s','-c','-v',file],[file]);}
  write(path.join(ev,'adapter-reproduction.json'),{name_audit:pin(path.join(ev,'time-name-audit.json')),frames:frameResults,qualified_adapted_only:true,original_code_or_frames_passed_to_adapters:false});
}else if(['verify-current','verify-historical'].includes(phase)){
  const version=phase.slice(7),tool=path.join(toolDir,version),results=[];
  const jobs=[['coordinates','navigation-raw','MISMATCH',C+'/evidence/math-raw-strict.json'],['coordinates','raw','MISMATCH',C+'/evidence/math-refined-raw-strict.json'],['coordinates','final','MATCH',C+'/evidence/math-final-strict.json'],['time','raw','MISMATCH',T+'/evidence/reports/trial-03-raw.json'],['time','named','MISMATCH',T+'/evidence/reports/trial-03-named.json'],['time','final','MATCH',T+'/evidence/reports/trial-03-final.json']];
  for(const [key,stage,status,retained]of jobs){single(key,stage);const report=path.join(ev,version+'-'+key+'-'+stage+'-strict.json'),label='11-'+version+'-'+key+'-'+stage+'-strict',receiptPath=path.join(ev,'commands',label,'receipt.json');const args=['-Xmx512m','-cp',tool,'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',path.join(build,key,stage),'--output',report];let receipt;
    if(fs.existsSync(receiptPath)){receipt=read(receiptPath);assert(isDeepStrictEqual(receipt.argv,[J21+'/bin/java.exe',...args]),'Completed argv changed');for(const p of [...receipt.inputs_before,receipt.stdout,receipt.stderr])assert(pin(p.path).sha256===p.sha256,'Completed invocation input/stream changed');assert(receipt.exit===(status==='MATCH'?0:1),'Completed invocation exit');}
    else receipt=native(label,J21+'/bin/java.exe',args,['lunar-original.jar',path.join(own,'tools',version,'RecoveredClassVerifier.java'),...files(tool),classFile(key,stage)],[status==='MATCH'?0:1]);
    const r=read(report),w=read(retained);assert(r.selected===1&&r.unresolved===0&&r.original_missing===0&&r.results.length===1&&r.results[0].status===status,'Unexpected strict outcome');assert(isDeepStrictEqual(r.results,w.results),'Retained worker strict facts did not reproduce');const summary={key,stage,verifier:version,selected:r.selected,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved,original_missing:r.original_missing,status:r.results[0].status,differences:r.results[0].differences,report:pin(report),receipt:pin(receiptPath),retained_report:pin(retained),retained_result_exactly_reproduced:true};results.push(summary);
  }
  write(path.join(ev,version+'-strict-summary.json'),{version,results,all_retained_results_reproduced:true});
}else throw Error('Expected tools, compile, adapt, verify-current or verify-historical');
console.log(JSON.stringify({phase,completed:true}));
