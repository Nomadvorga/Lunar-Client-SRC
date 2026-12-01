'use strict';
const L=require('./lib.cjs'),C=require('./classbytes.cjs'),cfg=L.load(L.owned+'/config.json');
const mode=process.argv[2];L.check(['control','final'].includes(mode),'Expected control / final');
const inputMode=mode==='control'?'filtered':'repaired',outMode=mode==='control'?'control-pruned':'pruned';
const input=L.build+'/'+inputMode+'/classes',output=L.build+'/'+outMode+'/classes';
L.check(!L.fs.existsSync(L.abs(output)),'Fresh pruner destination');
const source=cfg.tools.pruner,cp=[L.abs(L.build+'/tools/pruner'),...cfg.deps.map(L.abs)].join(';');
L.input(source);for(const d of cfg.deps)L.input(d);const before=L.snapshot(input);
const snapshot=L.build+'/'+outMode+'-input.tsv',pruning=L.build+'/'+outMode+'-pruning.json';
L.check(L.run(outMode+'-snapshot-build',cfg.jdk21+'/bin/java.exe',['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',L.abs(input),'--report',L.abs(snapshot)]).exit_code===0,'Candidate snapshot');
L.input(snapshot);
L.check(L.run(outMode+'-adapt',cfg.jdk21+'/bin/java.exe',['-Xmx768m','-cp',cp,'PruneDeadFrameLocals','--input',L.abs(input),'--expect-input',L.abs(snapshot),'--source',L.abs(source),'--encoding','compact','--output',L.abs(output),'--report',L.abs(pruning)]).exit_code===0,'Candidate-only frame pruning');
const audit=L.load(pruning);L.write(L.owned+'/'+outMode+'-pruning.json',L.input(pruning));L.write(L.owned+'/'+outMode+'-input.tsv',L.input(snapshot));L.check(audit.original_code_or_frames_consulted===false&&audit.target_class_loading_or_execution===false&&audit.compute_frames_or_maxs===false,'Candidate-only policy');
L.check(audit.policy==='uniform-compact-v1','Fixed frame policy');
L.check(JSON.stringify(before)===JSON.stringify(L.snapshot(input)),'Raw candidate input preserved');
const emitted=L.walk(output).filter(p=>p.endsWith('.class')).map(p=>{const b=L.input(p),entry=L.path.relative(L.abs(output),L.abs(p)).replaceAll('\\','/');L.check(C.parse(b).owner+'.class'===entry,'Adapted identity');L.write(L.owned+'/artifacts/'+outMode+'/'+entry,b);return{entry,path:p,bytes:b.length,sha256:L.sha(b)};});
const expected=cfg.selected.map(t=>t.entry).sort();L.check(JSON.stringify(emitted.map(x=>x.entry).sort())===JSON.stringify(expected),'Complete adapted emitted closure');
const summary={mode:outMode,candidate_only:true,input,output,policy:audit.policy,emitted,changed_frames:audit.classes.reduce((s,x)=>s+x.changed_frames,0),pruned_slots:audit.classes.reduce((s,x)=>s+x.pruned_slots,0),strict:{},byte_audits:[]};
for(const label of ['current','historical']){
 const report=L.owned+'/strict/'+outMode+'-'+label+'.json';
 const receipt=L.run('strict-'+outMode+'-'+label,cfg.jdk21+'/bin/java.exe',['-Xmx768m','-cp',L.abs(L.build+'/tools/'+label),'RecoveredClassVerifier','--original',L.abs('lunar-original.jar'),'--recompiled',L.abs(output),'--output',L.abs(report)]);
 const data=L.load(report);summary.strict[label]={exit:receipt.exit_code,report,policy:data.policy,selected:data.selected,matched:data.matched,mismatched:data.mismatched,unresolved:data.unresolved,original_missing:data.original_missing,selected_scope_matches:data.selected_scope_matches,errors:data.errors,results:data.results};
 L.check(data.selected===2&&data.unresolved===0&&(data.errors||[]).length===0,'Resolved complete adapted scope');
 if(mode==='final')L.check(receipt.exit_code===0&&data.matched===2&&data.mismatched===0&&data.selected_scope_matches===true,'Both unchanged verifiers MATCH');
 else L.check(receipt.exit_code===1&&data.matched===0&&data.mismatched===2,'Unrepaired pruning control must retain opcode mismatch');
 if(mode==='final'){
  const frameReport=L.owned+'/strict/frame-preservation-'+label+'.json';
  const r=L.run('strict-frame-preservation-'+label,cfg.jdk21+'/bin/java.exe',['-Xmx768m','-cp',L.abs(L.build+'/tools/'+label),'RecoveredClassVerifier','--original',L.abs(input),'--recompiled',L.abs(output),'--output',L.abs(frameReport)]);
  const f=L.load(frameReport);L.check(r.exit_code===1&&f.selected===2&&f.mismatched===2&&f.results.every(row=>row.differences.every(x=>x.fact.endsWith('/Code/StackMapTable'))),'Strict frame-only preservation check');
  summary.strict[label].frame_preservation_report=frameReport;
 }
}
for(const t of cfg.selected){
 const beforePath=input+'/'+t.entry,afterPath=output+'/'+t.entry,report=L.owned+'/byte-audit/'+outMode+'-'+t.slot+'.json';
 L.fs.mkdirSync(L.abs(L.owned+'/byte-audit'),{recursive:true});
 L.check(L.run('auditframebytes-'+outMode+'-'+t.slot,cfg.jdk21+'/bin/java.exe',['-Xmx256m','-cp',L.abs(L.build+'/tools/frameaudit'),'AuditFrameBytes',L.abs(beforePath),L.abs(afterPath),L.abs(report)]).exit_code===0,'AuditFrameBytes independent check');
 const bytes=L.load(report);L.check(bytes.status==='PASS'&&bytes.all_nonframe_bytes_preserved===true&&bytes.constant_pool_byte_identical===true&&bytes.methods.every(m=>m.code_bytes_unchanged),'Opcode / nonframe byte preservation');summary.byte_audits.push({slot:t.slot,report,methods:bytes.methods.length,changed_methods:bytes.changed_methods,all_nonframe_bytes_preserved:true});
 if(mode==='final'){const b=L.input(afterPath);L.check(L.sha(b)===t.candidate.sha256,'Reproduce worker adapted bytes');L.check(audit.classes.find(x=>x.entry===t.entry).idempotent===true,'Idempotence');}
 L.check(L.run('javap-'+outMode+'-'+t.slot,cfg.jdk21+'/bin/javap.exe',['-classpath',L.abs(output),'-p','-c','-s','-v',t.owner.replaceAll('/','.')]).exit_code===0,'Adapted javap');
}
if(mode==='final')L.check(summary.changed_frames===18&&summary.pruned_slots===57,'Reproduce exact worker frame counts');
L.json(L.owned+'/'+outMode+'-summary.json',summary);
console.log(JSON.stringify({mode:outMode,changed_frames:summary.changed_frames,pruned_slots:summary.pruned_slots,strict:Object.fromEntries(Object.entries(summary.strict).map(([k,v])=>[k,{matched:v.matched,mismatched:v.mismatched,unresolved:v.unresolved}])),byte_audits:summary.byte_audits},null,2));
