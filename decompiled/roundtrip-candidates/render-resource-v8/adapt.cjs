const c=require('./common.cjs');const{fs,path,BUILD,EVIDENCE,JDK,abs,rel,sha,hash,json,write,walk,pin,run,classInfo,stage,compare}=c;
function inverse(id,units){
 const b=json(path.join(EVIDENCE,'generic-tools.json')),tool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',config=path.join(EVIDENCE,'namespace-config.json'),input=path.join(BUILD,id+'/classes'),output=path.join(BUILD,id+'-inverse');
 run(id+'-inverse-types',JDK+'/bin/java.exe',['-Xmx768m','-classpath',b.toolcp,'CompilationNamespaceView','restore','--config',config,'--input',input,'--output',output,'--tool-source',abs(tool)],[tool,config,...walk(input),...walk(abs(b.tools)),...b.asms]);
 stage(id+'-inverse',path.join(output,'classes'),units,{transformation:'candidate-only inverse namespace mapping'});compare(id+'-inverse',path.join(output,'classes'),units);return path.join(output,'classes');
}
function prune(id,input,units,sourceFacts){
 const all=json(sourceFacts).results,selected=units.filter(u=>{const rows=all.filter(r=>u.original_closure.some(e=>e.entry===r.entry));return rows.length===u.original_closure.length&&rows.every(r=>r.differences.every(d=>d.key.endsWith('/Code/StackMapTable')));});
 const root=path.join(BUILD,id+'-pruning-input'),output=path.join(BUILD,id+'-pruned');if(fs.existsSync(root)||fs.existsSync(output))throw Error('Existing pruning stage');
 const copies=[];for(const u of selected)for(const e of u.original_closure){const src=path.join(input,e.entry),dest=path.join(root,e.entry);fs.mkdirSync(path.dirname(dest),{recursive:true});fs.copyFileSync(src,dest);copies.push({entry:e.entry,input_sha256:hash(src),copy_sha256:hash(dest)});}
 write(path.join(EVIDENCE,id+'-pruning-selection.json'),{input_stage:rel(input),source_facts:rel(sourceFacts),source_facts_sha256:hash(sourceFacts),selected: selected.map(u=>u.owner),excluded:units.filter(u=>!selected.includes(u)).map(u=>({owner:u.owner,reason:'non-frame residual facts; complete closure excluded'})),copies,original_bytes_as_input:false,matched_classes_included_as_noop_controls:true});
 stage(id+'-pruning-input',root,selected,{copy_only:true,comparison_inherited_from:rel(sourceFacts),copies_hash_equal:copies.every(r=>r.input_sha256===r.copy_sha256)});
 const b=json(path.join(EVIDENCE,'generic-tools.json')),tool='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java',snapshot=path.join(BUILD,id+'-prune-input.tsv'),report=path.join(BUILD,id+'-prune-report.json');
 run(id+'-prune-snapshot',JDK+'/bin/java.exe',['-classpath',b.toolcp,'PruneDeadFrameLocals','--snapshot','--input',root,'--report',snapshot],[tool,...b.asms,...walk(abs(b.tools)),...walk(root)]);
 const exit=run(id+'-prune',JDK+'/bin/java.exe',['-Xmx768m','-classpath',b.toolcp,'PruneDeadFrameLocals','--input',root,'--expect-input',snapshot,'--source',abs(tool),'--encoding','compact','--output',output,'--report',report],[tool,snapshot,...b.asms,...walk(abs(b.tools)),...walk(root)],[0,2]);
 for(const p of [snapshot,report])if(fs.existsSync(p))fs.copyFileSync(p,path.join(EVIDENCE,path.basename(p)));
 const inv=stage(id+'-pruned',output,selected,{pruner_exit:exit});let result=null;if(inv.classes.length)result=compare(id+'-pruned',output,selected);
 write(path.join(EVIDENCE,id+'-prune-outcome.json'),{exit,units:selected.length,classes:inv.classes.length,result:result?{selected:result.selected,matched:result.matched,mismatched:result.mismatched,unresolved:result.unresolved}:null});return{exit,selected,output,result};
}
if(require.main===module){
 const b=json(path.join(EVIDENCE,'generic-tools.json')),captured='fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java',synthetic='fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java',tools=path.join(BUILD,'name-tools');
 run('bootstrap-name-tools',JDK+'/bin/javac.exe',['--release','17','-proc:none','-g:none','-classpath',b.asms.map(abs).join(path.delimiter),'-d',tools,abs(captured),abs(synthetic)],[captured,synthetic,...b.asms]);
 const units=json(path.join(EVIDENCE,'selection.json')).selected,input=path.join(BUILD,'h1-inverse/classes'),inv=json(path.join(EVIDENCE,'h1-inverse-inventory.json'));
 const anonymous=units.flatMap(u=>u.original_closure).find(e=>e.entry.endsWith('/OOOIOHCCCRHHIIRHHIORRIOIRORICO$1.class'));if(!anonymous)throw Error('No anonymous original closure');
 const owner=anonymous.entry.slice(0,-6),row=inv.classes.find(r=>r.entry===anonymous.entry),rules=[['val$n','IOICROOICIIOOHHOIIOHCOHHIHIORR','I'],['val$n2','OOIHOOIHORHROOCRHHCHIORHCRIHOO','I'],['val$intBuffer','HHRIHIHHRHHIHCHCRRCCROOCOOHRCO','Ljava/nio/IntBuffer;']];
 const lines=['captured-field-names-v1',...inv.classes.map(r=>['class',r.owner,r.sha256].join('\t')),...rules.map(([from,to,desc])=>['field',owner,from,to,desc,'1010',row.sha256].join('\t'))];
 for(const[from,to,descriptor]of rules){if(!row.fields.some(f=>f.name===from&&f.descriptor===descriptor&&f.access===4112)||!anonymous.info.fields.some(f=>f.name===to&&f.descriptor===descriptor&&f.access===4112))throw Error('Capture fact ownership/flags mismatch');}
 const spec=path.join(EVIDENCE,'h1-captured.tsv'),audit=path.join(EVIDENCE,'h1-captured-native-audit.json'),output=path.join(BUILD,'h1-captured');fs.writeFileSync(spec,lines.join('\n')+'\n');
 write(path.join(EVIDENCE,'captured-name-justification.json'),{owner,rules:rules.map(([from,to,descriptor])=>({from,to,descriptor,exact_flags:4112,original_field:anonymous.info.fields.find(f=>f.name===to),candidate_field:row.fields.find(f=>f.name===from)})),evidence:'h1-inverse-all-facts.json constructor PUTFIELD identities at 00002,00005,00008 plus width/height getters and alpha reads; original-selected.zip and full source snapshots',source_semantics_changed:false,original_code_or_frames_supplied_to_transformer:false});
 run('h1-captured-names',JDK+'/bin/java.exe',['-classpath',[tools,...b.asms.map(abs)].join(path.delimiter),'RestoreCapturedFieldNames',input,spec,output,audit],[captured,spec,...b.asms,...walk(tools),...walk(input)]);
 stage('h1-captured',output,units,{transformation:'three exact final synthetic captured-field identities; native per-class inverse/raw audits, including NOOP controls'});compare('h1-captured',output,units);
 const result=prune('h1',output,units,path.join(EVIDENCE,'h1-captured-all-facts.json'));console.log(JSON.stringify({exit:result.exit,units:result.selected.length,result:result.result?{matched:result.result.matched,mismatched:result.result.mismatched,unresolved:result.result.unresolved}:null}));
}
module.exports={...c,inverse,prune};
