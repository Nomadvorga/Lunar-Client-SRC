'use strict';
const c=require('./common.cjs');
const {fs,path,OWN,BUILD,J17,J21,owners,abs,pin,read,write,files,native}=c;
const source1=OWN+'/sources/attempt-01/'+owners[0]+'.java';
const source2=OWN+'/sources/attempt-02/'+owners[0]+'.java';
let text=fs.readFileSync(abs(source1),'utf8');
const changes=[
 {old:'        if ((f %= 360.0f) >= 180.0f) {',replacement:'        f %= 360.0f;\n        if (f >= 180.0f) {',method:'IHRRIHORRHOCOIOROOCIHROHHCOIRH(F)F',original_bytecode:'PC 0 fload_0; 1 ldc 360.0f; 3 frem; 4 fstore_0; 5 fload_0. No dup.'},
 {old:'        if ((d %= 360.0) >= 180.0) {',replacement:'        d %= 360.0;\n        if (d >= 180.0) {',method:'OHICCRROROHOORIOHHOIHIHHIRCOHC(D)D',original_bytecode:'PC 0 dload_0; 1 ldc2_w 360.0; 4 drem; 5 dstore_0; 6 dload_0. No dup2.'}
];
for(const edit of changes){if(text.split(edit.old).length!==2)throw Error('Repair target not unique');text=text.replace(edit.old,edit.replacement);}
write(source2,text);
write(OWN+'/evidence/math-source-repairs.json',{basis:OWN+'/evidence/commands/04-javap-original-math.stdout.txt',upstream:pin(source1),repaired:pin(source2),changes,scope:'Only split the two decompiler-created assignment expressions into original-backed store/load statements. All members and bodies retained.'});
const lombok='decompiled/roundtrip-candidates/hud-editor/dependencies/lombok-1.18.30.jar';
const raw=BUILD+'/attempt-02/math-raw';fs.mkdirSync(abs(raw),{recursive:true});
const compile=native('09-compile-math-refined',J17+'/bin/javac.exe',['-J-Xmx256m','--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',abs(BUILD+'/empty-sourcepath'),'-classpath',abs(lombok),'-d',abs(raw),abs(source2)],[source2,lombok,J17+'/lib/modules',J17+'/lib/ct.sym',J17+'/release']);
write(OWN+'/evidence/math-refined-emitted.json',{exit:compile.exit,expected:[owners[0]+'.class'],emitted:files(raw).map(pin),source:pin(source2),selected_original_implementations_on_classpath:false});
if(compile.exit!==0)throw Error('Refined compile failed');
function strict(label,input,report){native(label,J21+'/bin/java.exe',['-Xmx256m','-cp',abs(BUILD+'/tools'),'RecoveredClassVerifier','--original',abs('lunar-original.jar'),'--recompiled',abs(input),'--output',abs(report)],['lunar-original.jar','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java',...files(input),...files(BUILD+'/tools')]);const o=read(report);const {original_only,...compact}=o;write(report.replace('.json','-compact.json'),{...compact,full_report:pin(report),omitted_only:'original_only name array; original_only_count and all selected results retained'});return o;}
const rawResult=strict('10-strict-math-refined-raw',raw,OWN+'/evidence/math-refined-raw-strict.json');
const tool='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java';
const deps=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>'decompiled/roundtrip-candidates/apollo-contracts-v6/dependencies/'+n);
write(OWN+'/evidence/frame-tool-inputs.json',{source:pin(tool),dependencies:deps.map(pin),policy:'Unchanged existing compact policy; candidate-only liveness; no original input, frame/code graft or oracle change.',scope:owners[0]});
const tools=BUILD+'/tools-pruner';fs.mkdirSync(abs(tools),{recursive:true});
const tc=native('11-build-frame-tool',J21+'/bin/javac.exe',['-J-Xmx256m','-proc:none','-implicit:none','-encoding','UTF-8','-g:none','-sourcepath',abs(BUILD+'/empty-sourcepath'),'-classpath',deps.map(abs).join(path.delimiter),'-d',abs(tools),abs(tool)],[tool,...deps,J21+'/lib/modules']);
if(tc.exit!==0)throw Error('Pruner tool compile failed');
const toolcp=[abs(tools),...deps.map(abs)].join(path.delimiter);
const snapshot=BUILD+'/attempt-02/math-prune-input.tsv';
const snap=native('12-snapshot-math-candidate',J21+'/bin/java.exe',['-Xmx256m','-cp',toolcp,'PruneDeadFrameLocals','--snapshot','--input',abs(raw),'--report',abs(snapshot)],[tool,...deps,...files(tools),...files(raw)]);
if(snap.exit!==0)throw Error('Candidate snapshot failed');
const final=BUILD+'/attempt-02/math-final';const pruneReport=BUILD+'/attempt-02/math-prune-report.json';
const prune=native('13-prune-math-candidate-frames',J21+'/bin/java.exe',['-Xmx256m','-cp',toolcp,'PruneDeadFrameLocals','--input',abs(raw),'--expect-input',abs(snapshot),'--source',abs(tool),'--encoding','compact','--output',abs(final),'--report',abs(pruneReport)],[tool,...deps,...files(tools),...files(raw),snapshot]);
if(prune.exit!==0)throw Error('Candidate frame pruning rejected');
write(OWN+'/evidence/math-frame-prune-report.json',fs.readFileSync(abs(pruneReport)));
const finalResult=strict('14-strict-math-final',final,OWN+'/evidence/math-final-strict.json');
native('15-javap-math-final',J17+'/bin/javap.exe',['-p','-c','-s','-v',abs(final+'/'+owners[0]+'.class')],[final+'/'+owners[0]+'.class']);
console.log(JSON.stringify({compile:compile.exit,raw:{selected:rawResult.selected,matched:rawResult.matched,results:rawResult.results},final:{selected:finalResult.selected,matched:finalResult.matched,unresolved:finalResult.unresolved,results:finalResult.results}},null,2));
