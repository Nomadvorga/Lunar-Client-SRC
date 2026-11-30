import fs from 'node:fs';
import path from 'node:path';
import {root, scope, evidence, save, sha, digest, label, run, zip} from './workflow.mjs';
import {java, javac, javap, original, oracle, wanted, zipRead} from './prepare.mjs';

const dest = path.join(evidence,'adapt-skin-only'), build = path.join(root,'fabric-mod/build/client-session-v8-adapt-skin-only');
if (fs.existsSync(dest) || fs.existsSync(build)) throw Error('No adaptation replay');
fs.mkdirSync(dest,{recursive:true}); fs.mkdirSync(build,{recursive:true});
const selection = JSON.parse(fs.readFileSync(path.join(scope,'selection.json')));
const source = selection.sources.find(s=>s.entry===wanted[1]);
const rawDir = path.join(evidence,'trials/02-source-branch'), rawSpec = JSON.parse(fs.readFileSync(path.join(rawDir,'spec.json')));
const rawOutcome = JSON.parse(fs.readFileSync(path.join(rawDir,'outcome.json')));
if (rawOutcome.compilerExit!==0 || !rawOutcome.successfulCompilerScope || rawOutcome.missing.length || rawOutcome.unexpected.length) throw Error('Not a complete successful raw compiler scope');
const rawArchive = zipRead(path.join(rawDir,'emitted.zip'));
const input = path.join(build,'input'); fs.mkdirSync(input,{recursive:true});
const stages=[];
for (const c of source.closure) {
  const b=rawArchive.get(c.entry)(), row=rawOutcome.archive.entries.find(r=>r.entry===c.entry);
  if (digest(b)!==row.sha256) throw Error('Raw archive drift');
  const p=path.join(input,c.entry);fs.mkdirSync(path.dirname(p),{recursive:true});fs.writeFileSync(p,b);
  stages.push({entry:c.entry,compilerOutputSha256:row.sha256,selectedInputSha256:sha(p),byteIdentical:true,
    role:'Complete owner selection from an exit-0 full compiler scope; no byte transformation'});
}
const selectedArchive=zip(input,path.join(dest,'selected-input.zip'));
const registered={registeredBeforeAdapter:true,entry:source.entry,closure:source.closure,
  source:{path:source.source,sha256:sha(path.join(root,source.source))},
  compilerInput:rawSpec.sourceRows.find(s=>s.entry===source.entry),compilerReceipt:{path:label(path.join(rawDir,'compile/command.json')),sha256:sha(path.join(rawDir,'compile/command.json'))},
  successfulCompilerExit:rawOutcome.compilerExit,selectionStages:stages,selectedArchive,
  excluded:[{entry:wanted[0],reason:'Both original raw and source-annotation hypotheses mismatch. No attribute deletion, metadata graft or further retry.'}],
  isOptionalOrdinaryBatchManifest:false,additionalTargetCompilerInvocations:0,
  qualification:'Registered complete adapted subset, using preserved bytes from a successful compiler scope. No new ordinary coordinator report is claimed.'};
save(path.join(dest,'subset-registration.json'),registered);
const helperSource=path.join(root,'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java');
const libs=['asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'].map(n=>path.join(root,'decompiled/roundtrip-candidates/hud-editor-v5/dependencies',n));
const helper=path.join(build,'helper');fs.mkdirSync(helper,{recursive:true});
const compile=run('adapt-skin-only/compile-helper',[javac,'-proc:none','-classpath',libs.join(path.delimiter),'-d',helper,helperSource]);
const helperArchive=zip(helper,path.join(dest,'helper-outputs.zip'));
if(compile.numericExit!==0)throw Error('Helper failed; emissions preserved');
const cp=[helper,...libs].join(path.delimiter), snapshotPath=path.join(build,'input.tsv');
const snapshot=run('adapt-skin-only/snapshot',[java,'-cp',cp,'PruneDeadFrameLocals','--snapshot','--input',input,'--report',snapshotPath]);
if(fs.existsSync(snapshotPath))fs.copyFileSync(snapshotPath,path.join(dest,'input.tsv'));
if(snapshot.numericExit!==0)throw Error('Snapshot failed');
const output=path.join(build,'classes'),reportPath=path.join(build,'report.json');
const adaptation=run('adapt-skin-only/prune',[java,'-cp',cp,'PruneDeadFrameLocals','--input',input,'--expect-input',snapshotPath,
  '--source',helperSource,'--encoding','compact','--output',output,'--report',reportPath]);
if(fs.existsSync(reportPath))fs.copyFileSync(reportPath,path.join(dest,'report.json'));
const archive=fs.existsSync(output)?zip(output,path.join(dest,'emitted.zip')):null;
save(path.join(dest,'pre-gate-outcome.json'),{helperCompilerExit:compile.numericExit,snapshotExit:snapshot.numericExit,adaptationExit:adaptation.numericExit,helperArchive,archive});
if(adaptation.numericExit!==0)throw Error('Adapter rejected; retained outputs are failed, not accepted');
const links=archive.entries.map(r=>({entry:r.entry,beforeSha256:stages.find(s=>s.entry===r.entry)?.selectedInputSha256,afterSha256:r.sha256,
  byteIdentical:stages.find(s=>s.entry===r.entry)?.selectedInputSha256===r.sha256,inputArchive:label(path.join(dest,'selected-input.zip')),outputArchive:label(path.join(dest,'emitted.zip'))}));
save(path.join(dest,'stage-links.json'),{selectionStages:stages,adapterSource:{path:label(helperSource),sha256:sha(helperSource)},
  encoding:'compact',links,allNoopsIncluded:true,originalBytesProvidedToAdapter:false});
const strict=run('adapt-skin-only/strict',[java,oracle,'--original',original,'--recompiled',output,'--output',path.join(dest,'strict.json')]);
for(let i=0;i<archive.entries.length;i++)run('adapt-skin-only/candidate-javap/'+(i+1),[javap,'-v','-p','-c','-classpath',output,archive.entries[i].entry.slice(0,-6).replaceAll('/','.')]);
const report=JSON.parse(fs.readFileSync(path.join(dest,'strict.json')));
const complete=archive.entries.length===source.closure.length&&source.closure.every(c=>archive.entries.some(r=>r.entry===c.entry));
save(path.join(dest,'outcome.json'),{helperCompilerExit:compile.numericExit,snapshotExit:snapshot.numericExit,adaptationExit:adaptation.numericExit,strictExit:strict.numericExit,
  completeClosure:complete,selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved,
  archive,helperArchive,strictReport:{path:label(path.join(dest,'strict.json')),sha256:sha(path.join(dest,'strict.json'))},
  accepted:complete&&strict.numericExit===0&&report.selected_scope_matches});
console.log(JSON.stringify({strictExit:strict.numericExit,complete,selected:report.selected,matched:report.matched,mismatched:report.mismatched,unresolved:report.unresolved,links}));
