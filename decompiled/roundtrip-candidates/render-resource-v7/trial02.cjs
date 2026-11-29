const c=require('./stages.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,abs,rel,hash,json,write,walk,run,compile,preserveStage,compare}=c;
const provenance=json(path.join(EVIDENCE,'namespace-source-provenance.json'));
const selected=json(path.join(EVIDENCE,'selection.json')).selected.map(u=>({...u,source:provenance.source_units.find(r=>r.owner===u.owner).source}));
const config=path.join(EVIDENCE,'namespace-config.json'),tool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',bindings=json(path.join(EVIDENCE,'generic-tool-bindings.json'));
const outcome=compile('trial02',selected,'H2: new namespace-resolved compilation of the same sixteen fresh units. Rename all original class/package blockers through the unchanged generic adapter and code-identifier-only source aliasing; test whether the unchanged source bodies then compile.',{ordinal:2,compilerOriginal:path.join(BUILD,'namespace-view/view.jar'),transformations:[{tool,config:rel(config),stage:'generic inverse type mapping after compilation; labeled adapted when bytes change'}]});
if(outcome.inv.class_count){
 const out=path.join(BUILD,'trial02-inverse');
 run('trial02-inverse-types',`${JDK}/bin/java.exe`,['-Xmx768m','-classpath',bindings.classpath,'CompilationNamespaceView','restore','--config',config,'--input',outcome.classes,'--output',out,'--tool-source',abs(tool)],[config,tool,...bindings.asms,...walk(abs(bindings.tools)),...walk(outcome.classes)]);
 preserveStage('trial02-inverse',path.join(out,'classes'),selected,{compiler_exit:outcome.exit,generic_adaptation:'inverse types; compare each byte hash with raw including no-ops'});
 compare('trial02-inverse',path.join(out,'classes'),selected);
}
