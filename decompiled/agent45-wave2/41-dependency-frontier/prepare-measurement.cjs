'use strict';
const fs=require('node:fs'),path=require('node:path'),crypto=require('node:crypto'),zlib=require('node:zlib'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'../../..'),pins=new Map();
function read(p){const b=fs.readFileSync(path.resolve(root,p));pins.set(p,{path:p,bytes:b.length,sha256:crypto.createHash('sha256').update(b).digest('hex')});return b;}
function json(p){return JSON.parse(read(p).toString('utf8').replace(/^\uFEFF/,''));}
function save(n,d){fs.writeFileSync(path.join(__dirname,n),JSON.stringify(d,null,2)+'\n',{flag:'wx'});}
const discovery=json('decompiled/agent45-wave2/41-dependency-frontier/discovery.json');
const candidates=discovery.shortlist.filter(s=>/^com\/moonsworth\/lunar\/client\/util\/[^/]+$/.test(s.owner)&&s.total_instructions>5&&s.total_instructions<=240&&s.prior_history.length===0);
const sourceReviews=[];
for(const c of candidates){const s=read(c.source).toString('utf8');sourceReviews.push({owner:c.owner,source:pins.get(c.source),imports:[...s.matchAll(/^import\s+([\w.$]+);/gm)].map(m=>m[1]),flags:{record:/extends Record\b/.test(s),enum:/public enum\b/.test(s),cfr_warning:/WARNING|Could not decompile|Decompilation failed/.test(s),object_to_generic_return:/Object \w+ =/.test(s)&&/return \w+;/.test(s),checked_io_without_declaration:/\.read\(|\.write\(|\.close\(|\.wait\(/.test(s)&&! /throws\s+/.test(s)},lines:s.split(/\r?\n/).length});}
const failureIndexes=[];
for(const n of ['failed-native-receipts.json.gz','compiler-scopes.json.gz','scope-results-and-acceptance.json.gz','strict-scope-observations.json']){
  const p='decompiled/roundtrip-candidates/cycle-index-v8/'+n,b=read(p),d=JSON.parse(n.endsWith('.gz')?zlib.gunzipSync(b):b);
  failureIndexes.push({path:p,rows:Array.isArray(d)?d.length:null,sample:Array.isArray(d)?d.slice(0,1):d});
}
const oldLedger=json('fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-third-cycle/cumulative-ledger.json');
const priorNonmatches=(oldLedger.classes||[]).map(c=>({...c,observations:(c.observations||[]).filter(o=>o.status!=='MATCH')})).filter(c=>c.observations.length);
const failures=json('decompiled/roundtrip-candidates/render-math-v11-retry/evidence/scope-audit.json');
const namedFailureExamples=failures.attempts.map(a=>({owner:a.owner,status:a.status,compile_exit:a.compile_exit,strict:a.strict_verification,source:a.raw_source,manifest:a.manifest,evidence:'decompiled/roundtrip-candidates/render-math-v11-retry/evidence/scope-audit.json'}));
save('prior-failure-evidence.json',{schema:'task41-prior-failures-v1',index_summaries:failureIndexes,older_plain_nonmatches:priorNonmatches,named_failure_examples:namedFailureExamples,qualification:'Historical failures stay failures; sampled summaries and old plain-ledger nonmatches are not a complete all-cycle failed-owner census.'});
// Inventory comes from the existing index, never enumerating/reparsing every archive class.
const classCsv=read('fabric-mod/build/deobfuscation/bytecode/classes.csv').toString('utf8');
const originals=classCsv.trim().split(/\r?\n/).slice(1).map(l=>{const a=l.match(/(?:"(?:[^"]|"")*"|[^,]+)(?:,|$)/g).map(v=>v.replace(/,$/,'').replace(/^"|"$/g,''));return {entry:a[0],release:a[1],owner:a[2],sha256:a[8],bytes:Number(a[9])};}).filter(c=>c.release==='0');
assert.equal(originals.length,17432);
const dep='decompiled/roundtrip-candidates/render-math-v11-retry/dependencies/lombok-1.18.30.jar';read(dep);
for(const p of ['fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java','fabric-mod/tools/deobfuscation/BytecodeIndex.java','fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'])read(p);
save('measurement-spec.json',{schema:'task41-exact-entry-spec-v1',original_jar:'lunar-original.jar',original_jar_sha256:'6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441',originals,dependencies:[pins.get(dep)],candidates,maximum_classfile_reads:80,notes:'Read exact entries only. Reuse unchanged RecoveryDependencyFrontier.Extractor and BytecodeIndex.Parser, without either main entrypoint or historical ledger interpretation.'});
save('source-review.json',{schema:'task41-bounded-source-review-v1',reviews:sourceReviews});
save('measurement-input-pins.json',{inputs:[...pins.values()].sort((a,b)=>a.path.localeCompare(b.path))});
console.log(JSON.stringify({candidates:candidates.length,classfiles:candidates.reduce((n,c)=>n+c.closure.length,0),source_review:sourceReviews.map(r=>({owner:r.owner,imports:r.imports,flags:r.flags}))},null,2));
