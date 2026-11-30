import fs from 'node:fs';
import path from 'node:path';
import {root, scope, evidence, save, sha, label, run, zip, files} from './workflow.mjs';
import {original, java, javac, javap, oracle, jdk, classInfo} from './prepare.mjs';

const id = process.argv[2];
if (!['01-raw','02-source-branch','03-final-source'].includes(id)) throw Error('Unregistered compiler hypothesis id');
const selection = JSON.parse(fs.readFileSync(path.join(scope, 'selection.json')));
if (selection.sources.some(s => s.closure.some(c => c.unsupportedMetadata))) throw Error('Unsupported selected attributes');
const dest = path.join(evidence, 'trials', id), build = path.join(root, 'fabric-mod/build/client-session-v8-' + id);
if (fs.existsSync(dest) || fs.existsSync(build)) throw Error('Do not replay target compiler invocation');
const output = path.join(build, 'classes'), emptySourcepath = path.join(build, 'empty-sourcepath');
fs.mkdirSync(output, {recursive:true}); fs.mkdirSync(emptySourcepath, {recursive:true});
const sourceRows = selection.sources.map(s => {
  const source = path.join(root, s.source), input = path.join(dest, 'sources', s.entry.replace(/\.class$/,'.java'));
  fs.mkdirSync(path.dirname(input), {recursive:true}); fs.copyFileSync(source, input);
  return {...s, currentSourceSha256:sha(source), compilerInput:label(input), compilerInputSha256:sha(input), nativeIdentifierBridge:null};
});
const view = path.join(scope, 'dependencies/exact-compile-only.jar');
if (sha(view) !== '9f672e4c435fea50b602a58291930a477910195e256c76162c52261bb01e1790') throw Error('Exact view drift');
const argv = [javac, '-J-Xmx768m', '--release','17','-g:none','-proc:none','-implicit:none','-encoding','UTF-8',
  '-classpath',view,'-sourcepath',emptySourcepath,'-d',output,...sourceRows.map(s=>path.join(root,s.compilerInput))];
save(path.join(dest,'spec.json'), {id, hypothesis: id === '01-raw' ? 'Compile two genuinely new complete value units from unchanged CFR source against exact local declaration bytes.' : 'Only bytecode-justified source corrections recorded separately; no exception invention or transformation.',
  sourceRows, compilerArgv:argv, compilerExecutableSha256:sha(javac), jdkReleaseSha256:sha(jdk+'/release'),
  dependencies:{path:label(view),sha256:sha(view)}, targetClassLoading:false, adaptations:[],
  runner:{path:label(new URL(import.meta.url).pathname.replace(/^\/(.:\/)/,'$1')),sha256:sha(path.join(scope,'trial.mjs'))}});
const compile = run('trials/'+id+'/compile',argv);
const archive = zip(output,path.join(dest,'emitted.zip'));
const expected = sourceRows.flatMap(s=>s.closure.map(c=>c.entry)).sort(), emitted = archive.entries.map(r=>r.entry);
for (const row of archive.entries) {
  const b = fs.readFileSync(path.join(output,row.entry));
  if (classInfo(b).owner+'.class' !== row.entry) throw Error('Emitted ownership mismatch');
}
const verification = run('trials/'+id+'/strict',[java, oracle,'--original',original,'--recompiled',output,'--output',path.join(dest,'strict.json')]);
for (let i=0;i<emitted.length;i++) run('trials/'+id+'/candidate-javap/'+(i+1),[javap,'-v','-p','-c','-classpath',output,emitted[i].slice(0,-6).replaceAll('/','.')]);
const strict = fs.existsSync(path.join(dest,'strict.json')) ? JSON.parse(fs.readFileSync(path.join(dest,'strict.json'))) : null;
const outcome = {id,compilerExit:compile.numericExit,strictExit:verification.numericExit,compilerInvocationCount:1,
  expected,emitted,missing:expected.filter(e=>!emitted.includes(e)),unexpected:emitted.filter(e=>!expected.includes(e)),
  archive,strictReport: strict ? {path:label(path.join(dest,'strict.json')),sha256:sha(path.join(dest,'strict.json')),summary:strict.summary,results:strict.results} : null,
  successfulCompilerScope:compile.numericExit===0 && expected.length===emitted.length && expected.every(e=>emitted.includes(e)),
  failedPartialOutputsRemainFailed:compile.numericExit!==0};
save(path.join(dest,'outcome.json'),outcome);
save(path.join(dest,'native-stages.json'),{stages:[{name:'native-javac-output',compilerExit:compile.numericExit,archive:label(path.join(dest,'emitted.zip')),sha256:sha(path.join(dest,'emitted.zip'))}],
  noBytecodeTransforms:true,completeClosureCount:expected.length,allNoops:sourceRows.map(s=>({source:s.source,sourceSha256:s.currentSourceSha256,compilerInput:s.compilerInput,compilerInputSha256:s.compilerInputSha256,byteIdentical:s.currentSourceSha256===s.compilerInputSha256}))});
console.log(JSON.stringify({id,compilerExit:compile.numericExit,strictExit:verification.numericExit,emitted:emitted.length,missing:outcome.missing,summary:strict?.summary,results:strict?.results}));
