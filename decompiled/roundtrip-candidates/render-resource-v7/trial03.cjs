const c=require('./stages.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,abs,rel,hash,json,write,walk,run,compile,preserveStage,compare}=c;
const owner='com/moonsworth/lunar/client/util/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const unit=json(path.join(EVIDENCE,'selection.json')).selected.find(x=>x.owner===owner);
const previous=path.join(OWN,'namespace-sources',owner+'.java'),source=path.join(OWN,'repaired-sources',owner+'.java');
const old='return (int)((l += (long)(n3 - 1)) / (long)n3);';
const replacement='l += (long)(n3 - 1);\n        return (int)(l / (long)n3);';
const text=fs.readFileSync(previous,'utf8');if(text.split(old).length!==2)throw Error('Source anchor');fs.mkdirSync(path.dirname(source),{recursive:true});fs.writeFileSync(source,text.replace(old,replacement));
write(path.join(EVIDENCE,'trial03-source-repair.json'),{owner,previous:rel(previous),previous_sha256:hash(previous),source:rel(source),source_sha256:hash(source),old,replacement,bytecode_justification:{saved_comparison:'evidence/trial02-inverse-all-facts.json',method:'COCICIOHOOIIHHHIRCHORHIIHOHRIR(III)I',original_instruction_00012:'opcode 66 lstore_3',candidate_instruction_00012:'opcode 92 dup2',original_instruction_00013:'opcode 33 lload_3',candidate_instruction_00013:'opcode 66 lstore_3',prediction:'Separating the compound assignment from the return consumes the add result in lstore_3, then reloads l; removes the unnecessary duplication while keeping both statements source-derived.'},no_original_bytecode_or_frames_copied:true});
const selected=[{...unit,source:rel(source)}],bindings=json(path.join(EVIDENCE,'generic-tool-bindings.json')),tool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',config=path.join(EVIDENCE,'namespace-config.json');
const outcome=compile('trial03',selected,'H3: bytecode-backed image-resource source repair separates the final long compound assignment from its return. Predict lstore_3 then lload_3 instead of dup2 then lstore_3; unchanged namespace-only spelling is retained.',{ordinal:3,compilerOriginal:path.join(BUILD,'namespace-view/view.jar'),transformations:[{tool,config:rel(config),stage:'generic inverse type mapping after compilation'}]});
if(outcome.inv.class_count){
 const out=path.join(BUILD,'trial03-inverse');run('trial03-inverse-types',`${JDK}/bin/java.exe`,['-Xmx768m','-classpath',bindings.classpath,'CompilationNamespaceView','restore','--config',config,'--input',outcome.classes,'--output',out,'--tool-source',abs(tool)],[config,tool,...bindings.asms,...walk(abs(bindings.tools)),...walk(outcome.classes)]);
 preserveStage('trial03-inverse',path.join(out,'classes'),selected,{compiler_exit:outcome.exit,generic_adaptation:'inverse type names'});compare('trial03-inverse',path.join(out,'classes'),selected);
}
