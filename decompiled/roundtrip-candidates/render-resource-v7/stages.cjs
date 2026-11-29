const c=require('./common.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,ORACLE,abs,rel,sha,hash,json,write,walk,pin,run,zipRead,zipWrite,classInfo}=c;
function classRows(dir){return walk(dir).filter(p=>p.endsWith('.class')).map(p=>{const b=fs.readFileSync(p),info=classInfo(b);const entry=path.relative(abs(dir),p).replaceAll('\\','/');if(info.owner+'.class'!==entry)throw Error('Emitted identity mismatch '+entry);return{entry,sha256:sha(b),bytes:b.length,synthetic:info.synthetic,access:info.access,methods:info.methods.map(m=>({name:m.name,descriptor:m.descriptor,synthetic:!!(m.access&0x1000)}))};});}
function preserveStage(id,dir,selected,details={}){
 const rows=classRows(dir),expected=selected.flatMap(u=>u.original_closure.map(x=>x.entry));
 const extra=rows.filter(r=>!expected.includes(r.entry));
 const receipt=zipWrite(path.join(EVIDENCE,'classes',id+'.zip'),walk(dir).filter(p=>p.endsWith('.class')).map(p=>[path.relative(abs(dir),p).replaceAll('\\','/'),fs.readFileSync(p)]));
 const report={stage:id,...details,class_count:rows.length,classes:rows,archive:{path:receipt.path,sha256:receipt.sha256,complete_readback:receipt.complete_readback},source_units:selected.map(u=>({owner:u.owner,expected:u.original_closure.map(r=>r.entry),emitted:rows.filter(r=>r.entry===u.owner+'.class'||r.entry.startsWith(u.owner+'$')).map(r=>r.entry),missing:u.original_closure.filter(e=>!rows.some(r=>r.entry===e.entry)).map(r=>r.entry)})),unexpected_emitted:extra};
 write(path.join(EVIDENCE,id+'-class-inventory.json'),report);if(extra.length)throw Error('Unexpected emitted source owner '+extra.map(x=>x.entry));return report;
}
function compare(id,dir,selected){
 const files=walk(dir).filter(p=>p.endsWith('.class'));const output=path.join(EVIDENCE,id+'-strict-full.json');
 run(id+'-strict',`${JDK}/bin/java.exe`,['-Xmx768m','-classpath',path.join(BUILD,'tools'),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',dir,'--output',output],['lunar-original.jar',ORACLE,...files],[0,1]);
 if(files.length)run(id+'-facts',`${JDK}/bin/java.exe`,['-Xmx768m','-classpath',path.join(BUILD,'tools'),'FactExport',abs('lunar-original.jar'),dir,path.join(EVIDENCE,id+'-all-facts.json')],['lunar-original.jar',ORACLE,'decompiled/roundtrip-candidates/resource-render-v6/FactExport.java',...files]);
 const report=json(output);const results=report.results||report.classes||[];
 const scopes=selected.map(u=>({owner:u.owner,expected:u.original_closure.map(x=>x.entry),emitted_results:results.filter(r=>r.entry===u.owner+'.class'||r.entry.startsWith(u.owner+'$')),missing:u.original_closure.filter(x=>!results.some(r=>r.entry===x.entry)).map(x=>x.entry)}));
 write(path.join(EVIDENCE,id+'-complete-selected-comparison.json'),{stage:id,strict_report:rel(output),strict_report_sha256:hash(output),source_units:scopes,source_unit_count:selected.length,emitted_result_count:results.length,note:'All selected source closures retained, including classes missing after failed compilation. A match from a failed compiler scope is not an independently successful compiler run.'});
 return report;
}
function compile(id,selected,hypothesis,options={}){
 const dir=path.join(BUILD,id),classes=path.join(dir,'classes'),sources=path.join(dir,'sources');
 if(fs.existsSync(dir))throw Error('Refuse existing trial '+id);fs.mkdirSync(classes,{recursive:true});fs.mkdirSync(path.join(BUILD,'empty-sourcepath'),{recursive:true});
 const snapshots=selected.map(u=>{const dest=path.join(sources,u.owner+'.java');fs.mkdirSync(path.dirname(dest),{recursive:true});fs.copyFileSync(abs(u.source),dest);return{owner:u.owner,source:rel(dest),sha256:hash(dest)};});
 const deps=json(path.join(EVIDENCE,'dependency-inputs.json'));
 const compilerOriginal=options.compilerOriginal||'lunar-original.jar';
 const spec={id,hypothesis,kind:options.final?'optional final complete passing ordinary subset':'new target compiler hypothesis',target_compiler_ordinal:options.ordinal,source_units:selected.map(u=>u.owner),source_snapshots:snapshots,dependencies:{view:deps.view,sha256:hash(deps.view),original:hash('lunar-original.jar'),compiler_original_view:rel(compilerOriginal),compiler_original_view_sha256:hash(compilerOriginal)},flags:['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8'],sourcepath:'explicit empty directory',transformations:options.transformations||[]};
 write(path.join(EVIDENCE,id+'-spec.json'),spec);
 const args=[...spec.flags,'-sourcepath',path.join(BUILD,'empty-sourcepath'),'-classpath',abs(compilerOriginal)+path.delimiter+abs(deps.view),'-d',classes,...snapshots.map(s=>abs(s.source))];
 const exit=run(id+'-compile',`${JDK}/bin/javac.exe`,args,['lunar-original.jar',compilerOriginal,deps.view,...snapshots.map(s=>s.source),path.join(EVIDENCE,id+'-spec.json')],[0,1]);
 const inv=preserveStage(id+'-raw',classes,selected,{compiler_exit:exit,spec:rel(path.join(EVIDENCE,id+'-spec.json'))});
 const report=compare(id+'-raw',classes,selected);
 const srcZip=zipWrite(path.join(EVIDENCE,'sources',id+'-snapshot.zip'),snapshots.map(s=>[s.owner+'.java',fs.readFileSync(abs(s.source))]));
 write(path.join(EVIDENCE,id+'-outcome.json'),{id,compiler_exit:exit,full_scope_success:exit===0,source_unit_count:selected.length,expected_classes:selected.flatMap(u=>u.original_closure).length,emitted_classes:inv.class_count,source_snapshot_zip:{path:srcZip.path,sha256:srcZip.sha256,complete_readback:true},strict_summary:report.summary||null});
 return{exit,report,dir,classes,inv};
}
module.exports={...c,classRows,preserveStage,compare,compile};
