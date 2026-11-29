// Read-only discovery of saved evidence; never launches a compiler/oracle.
const fs = require('node:fs');
const base = 'decompiled/roundtrip-candidates/';
const files = [
 'coordinates-v4/evidence/trial-02-renderer-sequence/compile-command.json',
 'coordinates-v4/evidence/final-result.json',
 'hud-editor-v4/evidence/saved-class-provenance.json',
 'events-v4/evidence/proof-01/02-adapted-eventbus-compilation.json',
 'events-v4/evidence/proof-01/02-adapted-eventbus-inputs.json',
 'events-v4/evidence/proof-01/02-adapted-eventbus-compile-command.json',
 'events-v4/evidence/proof-01/saved-debug-compiler-report.json',
 'config-v4/evidence/trial-03-adapted.json',
 'render-input-v4/evidence/experiment-03-source-compile-command.json',
 'render-input-v4/evidence/experiment-03-source-compile-result.json',
 'captured-fields-v4/real-trial/STARTED.json',
 'captured-fields-v4/real-trial/transform-command.json'
];
function compact(v, depth=0) {
 if (v === null || typeof v !== 'object') return typeof v === 'string' && v.length > 600 ? v.slice(0,600) : v;
 if (Array.isArray(v)) return v.length > 10 ? {count:v.length, first:compact(v[0],depth+1)} : v.map(x=>compact(x,depth+1));
 return Object.fromEntries(Object.entries(v).filter(([k])=> !['original_only','differences','instructions','facts','all_selected_results','protectedBefore','protectedAfter','classFacts'].includes(k)).map(([k,x])=>[k,depth>3 && typeof x==='object' ? '(nested)' : compact(x,depth+1)]));
}
for (const f of files) if (fs.existsSync(base+f)) console.log(JSON.stringify({path:base+f,value:compact(JSON.parse(fs.readFileSync(base+f,'utf8').replace(/^\uFEFF/,'')))}));
