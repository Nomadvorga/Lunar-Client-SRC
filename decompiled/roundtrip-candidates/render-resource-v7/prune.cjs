const c=require('./stages.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,abs,rel,hash,json,write,walk,run,zipWrite,preserveStage,compare}=c;
const id=process.argv[2];if(!['trial02','trial03'].includes(id))throw Error('Choose new trial only');
const complete=json(path.join(EVIDENCE,'selection.json')).selected;
const comparison=json(path.join(EVIDENCE,id+'-inverse-all-facts.json'));
const selected=complete.filter(u=>{
 const rows=comparison.results.filter(r=>u.original_closure.some(e=>e.entry===r.entry));
 return rows.length===u.original_closure.length&&rows.every(r=>r.differences.every(d=>d.key.endsWith('/Code/StackMapTable')));
});
const root=path.join(BUILD,id+'-pruning-input'),out=path.join(BUILD,id+'-pruned');if(fs.existsSync(root)||fs.existsSync(out))throw Error('No pruning replay');
const inputs=[];for(const u of selected)for(const e of u.original_closure){const src=path.join(BUILD,id+'-inverse/classes',e.entry),dest=path.join(root,e.entry);fs.mkdirSync(path.dirname(dest),{recursive:true});fs.copyFileSync(src,dest);inputs.push({entry:e.entry,input_sha256:hash(src),copy_sha256:hash(dest)});}
write(path.join(EVIDENCE,id+'-pruning-selection.json'),{source_stage:id+'-inverse',source_units:selected.map(u=>u.owner),entries:inputs,excluded_source_units:complete.filter(u=>!selected.includes(u)).map(u=>({owner:u.owner,reason:'Not in this compiler scope or has residual non-frame facts; complete source unit not selected for liveness adaptation.'})),scope:'Candidate-only generic pruning on complete new source units; includes every already matched class as a measured no-op control.',original_classes_as_input:false});
preserveStage(id+'-pruning-input',root,selected,{copy_only:true});
const binding=json(path.join(EVIDENCE,'generic-tool-bindings.json')),tool='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',snapshot=path.join(BUILD,id+'-prune-input.tsv'),report=path.join(BUILD,id+'-prune-report.json');
run(id+'-prune-snapshot',`${JDK}/bin/java.exe`,['-classpath',binding.classpath,'PruneDeadFrameLocals','--snapshot','--input',root,'--report',snapshot],[tool,...binding.asms,...walk(abs(binding.tools)),...walk(root)]);
const exit=run(id+'-prune',`${JDK}/bin/java.exe`,['-Xmx768m','-classpath',binding.classpath,'PruneDeadFrameLocals','--input',root,'--expect-input',snapshot,'--source',abs(tool),'--encoding','compact','--output',out,'--report',report],[tool,snapshot,...binding.asms,...walk(abs(binding.tools)),...walk(root)],[0,2]);
if(fs.existsSync(report))fs.copyFileSync(report,path.join(EVIDENCE,id+'-prune-report.json'));fs.copyFileSync(snapshot,path.join(EVIDENCE,id+'-prune-input.tsv'));
const inv=preserveStage(id+'-pruned',out,selected,{pruner_exit:exit,generic_adaptation:'unchanged candidate-only dead-frame-local pruning; no original input'});
if(inv.class_count)compare(id+'-pruned',out,selected);
write(path.join(EVIDENCE,id+'-prune-outcome.json'),{exit,complete_source_units:selected.length,emitted_classes:inv.class_count,all_input_copies_hash_equal:inputs.every(r=>r.input_sha256===r.copy_sha256)});
