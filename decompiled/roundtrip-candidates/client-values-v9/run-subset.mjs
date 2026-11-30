import fs from 'node:fs';
import {own} from './evidence-lib.mjs';
import {compile,adapt} from './pipeline.mjs';
const registration=own+'/hypothesis-subset01.json';const s=JSON.parse(fs.readFileSync(registration,'utf8'));
const c=compile('subset01',s.sources,registration);if(c.compileReceipt.exitCode!==0){console.log(JSON.stringify({compilerExit:c.compileReceipt.exitCode,emitted:c.closure.actual.length}));}else{const a=adapt('subset01',c);console.log(JSON.stringify({compilerExit:c.compileReceipt.exitCode,emitted:c.closure.actual.length,raw:c.rawStrict?.report.results.map(r=>({entry:r.entry,status:r.status,differences:r.differences})),frameExit:a.frameExit,final:a.finalStrict?.report.results.map(r=>({entry:r.entry,status:r.status,differences:r.differences}))},null,2));}
