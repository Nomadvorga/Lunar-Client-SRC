'use strict';
const L=require('./lib.cjs'),C=require('./classbytes.cjs');
const cfg=L.load(L.owned+'/config.json'),mode=process.argv[2];
L.check(['plain','filtered','repaired'].includes(mode),'Expected plain / filtered / repaired');
const out=L.build+'/'+mode+'/classes',empty=L.build+'/empty-sourcepath';
L.check(!L.fs.existsSync(L.abs(out)),'New compiler output required');
L.fs.mkdirSync(L.abs(out),{recursive:true});L.fs.mkdirSync(L.abs(empty),{recursive:true});
L.check(L.fs.readdirSync(L.abs(empty)).length===0,'Empty sourcepath');
const sources=cfg.selected.map(t=>L.owned+'/'+(mode==='repaired'?'sources-repaired':'sources-raw')+'/'+t.owner+'.java');
for(const p of sources)L.input(p);L.input('lunar-original.jar');
const toolInputs=L.snapshot(L.build+'/tools');
const args=['-encoding','UTF-8','-proc:none','-implicit:none','-g:none','--release','17','-sourcepath',L.abs(empty),'-classpath',L.abs('lunar-original.jar'),'-d',L.abs(out),...sources.map(L.abs)];
const argv=L.owned+'/compiler-'+mode+'.nul';L.write(argv,args.join('\0'));
L.json(L.owned+'/compiler-'+mode+'-inputs.json',{sources,argv:args,tool_inputs:toolInputs,release:17,classpath:['lunar-original.jar'],empty_sourcepath:empty,annotation_processing:false,implicit_compilation:false,hidden_classes:mode==='plain'?[]:cfg.hidden});
const receipt=mode==='plain'?L.run('compile-'+mode,cfg.jdk17+'/bin/javac.exe',args):L.run('compile-'+mode,cfg.jdk17+'/bin/java.exe',['-Xmx768m','-cp',L.abs(L.build+'/tools/compiler'),'OriginalSourceCompiler','--arguments',L.abs(argv),'--source-count','2','--hidden-classes',cfg.hidden.join(',')]);
const emitted=L.walk(out).filter(p=>p.endsWith('.class')).map(p=>{const b=L.input(p),entry=L.path.relative(L.abs(out),L.abs(p)).replaceAll('\\','/'),parsed=C.parse(b);L.check(parsed.owner+'.class'===entry,'Emitted internal name');L.write(L.owned+'/artifacts/'+mode+'/'+entry,b);return{entry,bytes:b.length,sha256:L.sha(b),path:p,methods:parsed.methods.map(m=>({name:m.name,descriptor:m.descriptor,max_stack:m.max_stack,max_locals:m.max_locals,code_sha256:m.code?L.sha(m.code):null}))};});
const expected=cfg.selected.map(t=>t.entry).sort(),actual=emitted.map(x=>x.entry).sort();
const summary={mode,compile_receipt:L.owned+'/commands/compile-'+mode+'.json',compile_exit:receipt.exit_code,expected_closure:expected,actual_closure:actual,complete_closure:JSON.stringify(expected)===JSON.stringify(actual),emitted,strict:{}};
if(mode==='plain'){L.check(receipt.exit_code===1&&emitted.length===0,'Retain unfiltered compiler failure');summary.expected_failure=true;}
else{
 L.check(receipt.exit_code===0&&summary.complete_closure,'Complete isolated compiler result');
 const stdout=L.read(receipt.stdout);L.check(stdout.includes('classfile_rewriting=false')&&stdout.includes('target_classes_loaded_or_executed=false'),'Lookup-only compiler assertions');
 const observed=stdout.match(/hidden_classpath_classes_observed=\[([^\]]*)\]/);L.check(observed,'Observed exclusions');summary.observed_exclusions=observed[1].split(', ').filter(Boolean);L.check(JSON.stringify([...summary.observed_exclusions].sort())===JSON.stringify([...cfg.hidden].sort()),'Exact observed lookup exclusions');
 for(const [label,tool]of [['current','current'],['historical','historical']]){
  const report=L.owned+'/strict/'+mode+'-'+label+'.json';
  const r=L.run('strict-'+mode+'-'+label,cfg.jdk21+'/bin/java.exe',['-Xmx768m','-cp',L.abs(L.build+'/tools/'+tool),'RecoveredClassVerifier','--original',L.abs('lunar-original.jar'),'--recompiled',L.abs(out),'--output',L.abs(report)]);
  const data=L.load(report);summary.strict[label]={exit:r.exit_code,report,policy:data.policy,selected:data.selected,matched:data.matched,mismatched:data.mismatched,unresolved:data.unresolved,original_missing:data.original_missing,selected_scope_matches:data.selected_scope_matches,errors:data.errors,results:data.results};
  L.check(data.selected===2&&data.mismatched===2&&data.matched===0&&data.unresolved===0,'Retained raw mismatches '+mode+' '+label);
  if(mode==='repaired')L.check(data.results.every(row=>row.differences.every(d=>d.fact.endsWith('/Code/StackMapTable'))),'Only frame facts after minimal source repairs');
 }
 for(const t of cfg.selected){const p=emitted.find(x=>x.entry===t.entry),old='decompiled/agent45-wave2/14-migration-recovery/artifacts/'+(mode==='filtered'?'hidden':'repaired')+'/'+t.entry;const prior=L.input(old);p.worker_bytes_reproduced=L.sha(prior)===p.sha256;L.check(p.worker_bytes_reproduced,'Reproduce compiler bytes slot '+t.slot);L.check(L.run('javap-'+mode+'-'+t.slot,cfg.jdk21+'/bin/javap.exe',['-classpath',L.abs(out),'-p','-c','-s','-v',t.owner.replaceAll('/','.')]).exit_code===0,'Candidate javap');}
}
L.json(L.owned+'/'+mode+'-summary.json',summary);
console.log(JSON.stringify({mode,compile_exit:summary.compile_exit,emitted:emitted.length,strict:Object.fromEntries(Object.entries(summary.strict).map(([k,v])=>[k,{matched:v.matched,mismatched:v.mismatched,unresolved:v.unresolved}]))},null,2));
