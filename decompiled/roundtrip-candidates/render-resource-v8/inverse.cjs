const c=require('./common.cjs');const{path,BUILD,EVIDENCE,JDK,abs,rel,json,run,walk,stage,compare}=c;
const units=json(path.join(EVIDENCE,'selection.json')).selected,tools=json(path.join(EVIDENCE,'generic-tools.json'));
const tool='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java',config=path.join(EVIDENCE,'namespace-config.json');
const input=path.join(BUILD,'h1/classes'),output=path.join(BUILD,'h1-inverse');
run('h1-inverse-types',JDK+'/bin/java.exe',['-Xmx768m','-classpath',tools.toolcp,'CompilationNamespaceView','restore','--config',config,'--input',input,'--output',output,'--tool-source',abs(tool)],[tool,config,...walk(input),...walk(path.join(BUILD,'generic-tools')),...tools.asms]);
stage('h1-inverse',path.join(output,'classes'),units,{transformation:'Unchanged candidate-only inverse namespace mapping; original instructions/frames/metadata not used'});
const r=compare('h1-inverse',path.join(output,'classes'),units);
console.log(JSON.stringify({selected:r.selected,matched:r.matched,mismatched:r.mismatched,unresolved:r.unresolved}));
