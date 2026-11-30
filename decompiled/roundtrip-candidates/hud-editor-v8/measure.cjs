'use strict';
const w=require('./proof.cjs');
if(!w.fs.existsSync(w.abs(w.own+'/evidence/preparation-complete.json')))throw Error('Preparation missing');
if(w.fs.existsSync(w.abs(w.build)))throw Error('Fresh owned build required');
const dest=w.build+'/trial-01',source=w.own+'/sources/'+w.owner+'.java';
w.fs.mkdirSync(w.abs(dest+'/empty-sourcepath'),{recursive:true});
w.fs.mkdirSync(w.abs(dest+'/raw'),{recursive:true});
w.run('tool-compilation',w.javac,['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',w.asm.map(w.abs).join(w.path.delimiter),'-d',w.abs(w.build+'/tools'),...w.toolSources.map(w.abs)],[...w.toolSources,...w.asm]);
w.json(w.own+'/evidence/tool-archive.json',w.zipStage('offline-tools',w.build+'/tools'));
w.run('java-version',w.java,['-version']);w.run('javac-version',w.javac,['-version']);
w.run('original-disassembly',w.javap,['-v','-p','-c','-s','-classpath',w.abs('lunar-original.jar'),w.owner.replaceAll('/','.')],['lunar-original.jar']);
w.write(w.own+'/evidence/trial-01/source-snapshots/'+w.owner+'.java',w.read(source));
w.json(w.own+'/evidence/trial-01/hypothesis.json',{hypothesisNumber:1,selection:w.pin(w.own+'/evidence/selection.json'),compilerSource:w.pin(source),rawInput:w.pin(w.own+'/source-inputs/'+w.owner+'.java'),compilerClasspath:[w.pin(w.view)],description:'Previously unattempted complete padding implementation with explicit forwarding source bodies, genuine sealed namespace dependency view and ordinary javac17 emission. No accepted source is recompiled. The original ten ACC_SYNTHETIC-only forwarders are retained as source, with no flag/Code/frame changes permitted.',expectedClosure:[w.owner+'.class'],annotationProcessing:false,implicitCompilation:false,stubs:false,metadataRemoval:false});
const exit=w.run('trial-01-compile',w.javac,['-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-XDdeduplicateLambdas=false','-sourcepath',w.abs(dest+'/empty-sourcepath'),'-classpath',w.abs(w.view),'-d',w.abs(dest+'/raw'),w.abs(source)],[source,w.view],[0,1]);
const outputs=w.files(dest+'/raw').map(w.pin),rawArchive=w.zipStage('trial-01-raw',dest+'/raw');
w.json(w.own+'/evidence/trial-01/compiler-summary.json',{exit,source:w.pin(source),emitted:outputs,archive:rawArchive,expectedOriginalClosure:[w.owner+'.class'],qualification:exit===0?'Successful complete compiler invocation; emitted bytes remain unaccepted pending unchanged strict measurement.':'Failed complete compiler invocation; preserve and measure every partial output. No success claim.'});
if(outputs.length===0){w.json(w.own+'/evidence/measurement-complete.json',{targetHypotheses:1,compilerExit:exit,emitted:0,accepted:0,strictInvocations:0,reason:'No emitted output to measure; do not invent an oracle status.'});process.exit(0);}
const helperClasses=w.files(w.build+'/tools');
const nativeInputs=[...w.toolSources,...w.asm,...helperClasses];
function strict(label,directory){const report=w.build+'/'+label+'.strict.json';const code=w.run(label+'-strict',w.java,['-cp',w.toolcp,'RecoveredClassVerifier','--original',w.abs('lunar-original.jar'),'--recompiled',w.abs(directory),'--output',w.abs(report)],['lunar-original.jar',...w.files(directory),...nativeInputs],[0,1]);w.write(w.own+'/evidence/trial-01/'+label+'.strict.json',w.read(report));return {label,exit:code,report:w.pin(w.own+'/evidence/trial-01/'+label+'.strict.json')};}
function facts(label,directory){const report=w.build+'/'+label+'.facts.json';w.run(label+'-facts',w.java,['-cp',w.toolcp,'PipelineFacts',w.abs('lunar-original.jar'),w.abs(directory),w.abs(report),label],['lunar-original.jar',...w.files(directory),...nativeInputs]);w.write(w.own+'/evidence/trial-01/'+label+'.facts.json',w.read(report));return w.pin(w.own+'/evidence/trial-01/'+label+'.facts.json');}
const rawStrict=strict('raw',dest+'/raw'),rawFacts=facts('raw',dest+'/raw');
w.run('namespace-restore',w.java,['-cp',w.toolcp,'CompilationNamespaceView','restore','--config',w.abs(w.own+'/namespace.json'),'--input',w.abs(dest+'/raw'),'--output',w.abs(dest+'/inverse'),'--tool-source',w.abs(w.toolSources[0])],[w.own+'/namespace.json',...w.files(dest+'/raw'),...nativeInputs]);
const inverseArchive=w.zipStage('trial-01-inverse',dest+'/inverse/classes');
for(const p of w.files(dest+'/inverse').filter(p=>!p.endsWith('.class')))w.write(w.own+'/evidence/trial-01/namespace-restore/'+p.substring((dest+'/inverse/').length),w.read(p));
const inverseStrict=strict('inverse',dest+'/inverse/classes'),inverseFacts=facts('inverse',dest+'/inverse/classes');
w.run('candidate-disassembly',w.javap,['-v','-p','-c','-s','-classpath',w.abs(dest+'/inverse/classes'),w.owner.replaceAll('/','.')],w.files(dest+'/inverse/classes'));
const selection=w.load(w.own+'/evidence/selection.json').sources[0],original=selection.originalClosure[0];
const candidate=w.info(w.read(dest+'/inverse/classes/'+w.owner+'.class'));
const memberDeltas=original.methods.map(m=>{const found=candidate.methods.filter(x=>x.name===m.name&&x.descriptor===m.descriptor);return {name:m.name,descriptor:m.descriptor,originalAccess:m.flags,candidateAccess:found.length===1?found[0].flags:null,accessEqual:found.length===1&&m.flags===found[0].flags};});
w.json(w.own+'/evidence/trial-01/member-access-audit.json',{originalSha256:original.sha256,candidate:w.pin(dest+'/inverse/classes/'+w.owner+'.class'),originalMethodCount:original.methods.length,candidateMethodCount:candidate.methods.length,memberDeltas,changedMembers:memberDeltas.filter(x=>!x.accessEqual),flagChangesApplied:false});
w.json(w.own+'/evidence/measurement-complete.json',{completedAt:new Date().toISOString(),targetHypotheses:1,optionalPassingSubsetCompilations:0,compilerExit:exit,emitted:outputs.length,originalClosureCount:selection.originalClosure.length,emittedClosureComplete:outputs.map(x=>x.path.substring((dest+'/raw/').length)).sort().join('\n')===selection.originalClosure.map(x=>x.entry).sort().join('\n'),stages:[rawArchive,inverseArchive],strict:[rawStrict,inverseStrict],facts:[rawFacts,inverseFacts],candidateMemberAudit:w.pin(w.own+'/evidence/trial-01/member-access-audit.json'),accepted:0,classification:'Retained new complete source representation; no class/source acceptance without all strict MATCH. No second hypothesis justified by unrepresentable explicit synthetic member flags. No pruning, frames, CP, flag or annotation adaptation attempted.'});
console.log(JSON.stringify({compilerExit:exit,emitted:outputs.length,changedAccessMembers:memberDeltas.filter(x=>!x.accessEqual).length,completed:true}));
