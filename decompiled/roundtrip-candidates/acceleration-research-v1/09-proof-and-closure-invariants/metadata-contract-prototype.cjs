/* NEW SYNTHETIC METADATA PROTOTYPE ONLY. Never reads client files or runs old tools.
 * validate() checks joins over an independently trusted normalized fact catalog.
 * It cannot establish that the catalog or an admission decision is authentic.
 * A successful return always adds ZERO accepted classes. */
'use strict';
const crypto = require('node:crypto');
const assert = (v, reason) => { if (!v) throw new Error(reason); };
const canonical = x => JSON.stringify(Array.isArray(x) ? x.map(normalize) : normalize(x));
function normalize(x) {
  if (Array.isArray(x)) return x.map(normalize);
  if (x && typeof x === 'object') return Object.fromEntries(Object.keys(x).sort().map(k => [k, normalize(x[k])]));
  return x;
}
const equal = (a, b) => canonical(a) === canonical(b);
const sorted = xs => [...xs].sort();
const unique = (xs, why) => assert(new Set(xs).size === xs.length, why);
const numericExit = x => assert(Number.isSafeInteger(x), 'numeric-exit-required');
const hash = text => crypto.createHash('sha256').update(text).digest('hex');
function index(rows, key) {
  unique(rows.map(r => r[key]), 'duplicate-' + key);
  return new Map(rows.map(r => [r[key], r]));
}
function inventory(rows) {
  unique(rows.map(r => r.entry), 'duplicate-inventory-owner');
  for (const r of rows) assert(typeof r.sha === 'string' && /^[0-9a-f]{64}$/.test(r.sha), 'invalid-sha');
  return Object.fromEntries(rows.map(r => [r.entry, r.sha]));
}
const endpointKey = r => canonical([r.unit, r.compiler, r.entry, r.sha, r.pipeline, r.report, r.row]);

function validate(facts, proof, authority) {
  assert(authority.admission === 'RESEARCH_ONLY', 'not-an-acceptance-writer');
  assert(['COMPLETE_SELECTED_SCOPE', 'EXPLICIT_CLASS_QUALIFICATION'].includes(authority.mode), 'admission-policy-required');
  const sources = index(facts.sources, 'id');
  const stages = index(facts.stages, 'id');
  const compilers = index(facts.compilers, 'id');
  const edges = index(facts.edges, 'id');
  const reports = index(facts.reports, 'id');
  const inventories = new Map(facts.stages.map(s => [s.id, inventory(s.inventory)]));
  const allowed = new Set(authority.allowed.map(endpointKey));
  const acceptedEndpoints = new Set();
  const entries = [];
  unique(proof.units.map(u => u.source), 'duplicate-source-version');
  for (const c of facts.compilers) {
    numericExit(c.exit);
    assert(stages.has(c.stage), 'compiler-stage-missing');
    assert(c.emittedCount === c.emitted.length, 'emitted-count-mismatch');
    assert(equal(inventory(c.emitted), inventories.get(c.stage)), 'complete-emitted-inventory-join');
  }
  for (const edge of facts.edges) {
    assert(stages.has(edge.input) && stages.has(edge.output), 'edge-stage-missing');
    const a = inventories.get(edge.input), b = inventories.get(edge.output);
    unique(edge.links.map(l => l.from), 'duplicate-edge-input');
    unique(edge.links.map(l => l.to), 'duplicate-edge-output');
    assert(['TRANSFORMATION', 'SELECTION', 'IDENTITY', 'INDEPENDENT_RECOMPILE_CARRY'].includes(edge.kind), 'edge-kind');
    for (const l of edge.links) {
      assert(a[l.from] === l.before && b[l.to] === l.after, 'edge-endpoint');
      assert(l.noop === (l.before === l.after), 'noop-truth');
      if (edge.kind === 'TRANSFORMATION' && !edge.failed) {
        numericExit(edge.exit);
        assert(edge.exit === 0 && l.audit && l.audit.before === l.before && l.audit.after === l.after && l.audit.ref, 'native-transform-audit');
      }
      if (['SELECTION', 'IDENTITY'].includes(edge.kind)) assert(l.before === l.after && l.from === l.to, 'selection-is-not-transformation');
    }
    if (edge.kind === 'TRANSFORMATION' && !edge.failed || edge.kind === 'IDENTITY') {
      assert(equal(sorted(edge.links.map(l => l.from)), sorted(Object.keys(a))), 'complete-input-links');
      assert(equal(sorted(edge.links.map(l => l.to)), sorted(Object.keys(b))), 'complete-output-links');
    }
    if (edge.kind === 'SELECTION') assert(equal(sorted(edge.links.map(l => l.to)), sorted(Object.keys(b))), 'selection-output-coverage');
    if (edge.failed) assert(edge.gates.length === 0, 'failed-transform-oracle-gating');
  }
  for (const r of facts.reports) {
    numericExit(r.exit);
    assert(stages.has(r.stage), 'report-stage-missing');
    unique(r.rows.map(x => x.entry), 'duplicate-strict-row');
    assert(equal(inventory(r.rows), inventories.get(r.stage)), 'report-complete-selected-inventory');
    assert(r.selected === r.rows.length, 'selected-count');
    const pass = r.rows.length > 0 && r.rows.every(x => x.status === 'MATCH') && r.errors.length === 0;
    assert(r.scopePass === pass, 'scope-success-truth');
    assert(!pass || r.exit === 0, 'strict-scope-numeric-exit');
  }
  for (const u of proof.units) {
    const source = sources.get(u.source), c = compilers.get(u.compiler);
    assert(source && c, 'source-or-compiler-missing');
    assert(c.exit === 0, 'failed-compiler-cannot-start-proof');
    assert(c.sources[source.id] === source.compilerSha, 'exact-compiler-source-version');
    if (source.selectedSha !== source.compilerSha) {
      const bridge = source.bridge;
      assert(bridge && bridge.from === source.selectedSha && bridge.to === source.compilerSha && bridge.ref && bridge.spanReceipt, 'exact-source-compiler-bridge');
    }
    const expected = sorted(Object.keys(facts.original.classes).filter(e => e === source.owner + '.class' || e.startsWith(source.owner + '$')));
    assert(expected.length > 0 && equal(expected, source.originalClosure), 'complete-original-closure');
    assert(equal(sorted(Object.keys(source.compilerEntryByOriginal)), expected), 'source-emission-map-coverage');
    unique(Object.values(source.compilerEntryByOriginal), 'compiler-owner-mapping-collision');
    for (const raw of Object.values(source.compilerEntryByOriginal)) assert(inventories.get(c.stage)[raw], 'missing-owned-compiler-output');
    const selected = sorted(u.classes.map(x => x.entry));
    unique(selected, 'duplicate-unit-class');
    assert(selected.every(e => expected.includes(e)), 'class-outside-original-closure');
    assert(u.complete === equal(selected, expected), 'false-unit-completeness');
    assert(u.individualOnly === !u.complete, 'individual-only-truth');
    const kinds = new Set(u.classes.map(x => x.pipeline));
    assert(u.classes.length > 0 && u.classification === (kinds.size > 1 ? 'mixed' : [...kinds][0]), 'unit-pipeline-classification');
    for (const x of u.classes) {
      assert(['ordinary', 'adapted'].includes(x.pipeline), 'pipeline-enum');
      assert(!authority.baseline.includes(x.entry) && !authority.excluded.includes(x.entry), 'baseline-or-exclusion-overlap');
      let node = c.stage, entry = source.compilerEntryByOriginal[x.entry], sha = inventories.get(c.stage)[entry];
      const rawEntry = entry, rawSha = sha;
      let transformed = false;
      for (const id of x.path) {
        const edge = edges.get(id);
        assert(edge && edge.input === node && !edge.failed, 'path-discontinuity-or-failure');
        assert(edge.kind !== 'INDEPENDENT_RECOMPILE_CARRY', 'independent-recompile-needs-own-receipt');
        const links = edge.links.filter(l => l.from === entry && l.before === sha);
        assert(links.length === 1, 'exact-path-hop');
        const l = links[0];
        node = edge.output; entry = l.to; sha = l.after;
        transformed ||= edge.kind === 'TRANSFORMATION';
      }
      assert(entry === x.entry && sha === x.sha, 'path-final-endpoint');
      if (x.pipeline === 'ordinary') assert(!transformed && rawEntry === x.entry && rawSha === x.sha && source.selectedSha === source.compilerSha, 'ordinary-needs-direct-compiler-witness');
      else assert(transformed, 'adapted-needs-transformation');
      const r = reports.get(x.report);
      assert(r && r.stage === node && r.originalSha === facts.original.archiveSha && r.oracleSha === facts.oracle.sourceSha && r.policy === facts.oracle.policy, 'original-oracle-policy-report-binding');
      assert(Number.isSafeInteger(x.row) && x.row >= 0 && x.row < r.rows.length, 'nonnegative-exact-result-pointer');
      const row = r.rows[x.row];
      assert(row.entry === x.entry && row.sha === x.sha && row.originalSha === facts.original.classes[x.entry] && row.status === 'MATCH', 'exact-strict-match-row');
      if (authority.mode === 'COMPLETE_SELECTED_SCOPE') assert(r.scopePass && r.exit === 0 && r.errors.length === 0, 'failed-selected-scope');
      const key = endpointKey({unit:source.id, compiler:c.id, ...x});
      assert(allowed.has(key), 'report-row-is-not-an-admission');
      acceptedEndpoints.add(canonical([r.id, x.entry, x.sha]));
      entries.push(x.entry);
    }
  }
  unique(entries, 'duplicate-selected-identity');
  if (authority.mode === 'COMPLETE_SELECTED_SCOPE') for (const u of proof.units) for (const x of u.classes) {
    const r = reports.get(x.report);
    assert(r.rows.every(row => acceptedEndpoints.has(canonical([r.id, row.entry, row.sha]))), 'selected-scope-projection');
  }
  return {status:'CONSISTENT_METADATA_ONLY', newAcceptedClasses:0, newMeasurements:0, clientBytesRead:0};
}

function fixture() {
  const original = {archiveSha:hash('original archive'), classes:{'p/U.class':hash('original outer'), 'p/U$1.class':hash('original anonymous')}};
  const a = hash('raw outer'), b = hash('raw anonymous'), d = hash('adapted anonymous');
  const inv = (one, two) => [{entry:'p/U.class',sha:one},{entry:'p/U$1.class',sha:two}];
  const raw = inv(a,b), final = inv(a,d);
  const facts = {
    original, oracle:{sourceSha:hash('unchanged oracle source'),policy:'resolved-class-structure-v1'},
    sources:[{id:'U@source1', owner:'p/U', selectedSha:hash('repaired Java source'), compilerSha:hash('repaired Java source'), originalClosure:['p/U$1.class','p/U.class'], compilerEntryByOriginal:{'p/U.class':'p/U.class','p/U$1.class':'p/U$1.class'}}],
    compilers:[{id:'invocation-success',exit:0,sources:{'U@source1':hash('repaired Java source')},emittedCount:2,emitted:raw,stage:'raw'}, {id:'invocation-failed',exit:1,sources:{'U@source1':hash('repaired Java source')},emittedCount:1,emitted:[raw[0]],stage:'failed-partial'}],
    stages:[{id:'raw',inventory:raw},{id:'final',inventory:final},{id:'failed-partial',inventory:[raw[0]]}],
    edges:[{id:'prune',kind:'TRANSFORMATION',exit:0,input:'raw',output:'final',failed:false,gates:['final-report'],links:raw.map((x,i)=>({from:x.entry,to:x.entry,before:x.sha,after:final[i].sha,noop:x.sha===final[i].sha,audit:{ref:'synthetic-audit/'+i,before:x.sha,after:final[i].sha}}))}],
    reports:[]
  };
  const report = (id,stage,rows,pass) => ({id,stage,originalSha:original.archiveSha,oracleSha:facts.oracle.sourceSha,policy:facts.oracle.policy,exit:pass?0:1,scopePass:pass,selected:2,errors:[],rows:rows.map((r,i)=>({...r,originalSha:original.classes[r.entry],status:pass||i===0?'MATCH':'MISMATCH'}))});
  facts.reports = [report('raw-report','raw',raw,false),report('final-report','final',final,true)];
  const proof = {units:[{source:'U@source1',compiler:'invocation-success',complete:true,individualOnly:false,classification:'mixed',classes:[{entry:'p/U.class',sha:a,pipeline:'ordinary',report:'raw-report',row:0,path:[]},{entry:'p/U$1.class',sha:d,pipeline:'adapted',report:'final-report',row:1,path:['prune']}]}]};
  const authority = {admission:'RESEARCH_ONLY',mode:'EXPLICIT_CLASS_QUALIFICATION',baseline:[],excluded:[],allowed:proof.units[0].classes.map(x=>({unit:'U@source1',compiler:'invocation-success',...x}))};
  return {facts,proof,authority};
}

function syntheticTests() {
  const results = [];
  const run = (name, change, reject = true) => {
    const f = fixture(); change(f);
    try { validate(f.facts,f.proof,f.authority); assert(!reject,'UNEXPECTED_ACCEPT'); results.push({name,expected:'PASS',actual:'PASS'}); }
    catch (e) { if (!reject || e.message === 'UNEXPECTED_ACCEPT') throw e; results.push({name,expected:'REJECT',actual:'REJECT',reason:e.message}); }
  };
  run('mixed-complete-unit-with-explicit-class-qualification',()=>{},false);
  run('complete-selected-scope-with-two-adapted-provenances',f=>{const u=f.proof.units[0];u.classes[0].pipeline='adapted';u.classes[0].report='final-report';u.classes[0].path=['prune'];u.classification='adapted';f.authority.mode='COMPLETE_SELECTED_SCOPE';f.authority.allowed=u.classes.map(x=>({unit:u.source,compiler:u.compiler,...x}));},false);
  run('individual-class-remains-incomplete-unit',f=>{const u=f.proof.units[0];u.classes.pop();u.complete=false;u.individualOnly=true;u.classification='ordinary';},false);
  run('explicit-source-compiler-bridge',f=>{const s=f.facts.sources[0];s.selectedSha=hash('different selected source');s.bridge={from:s.selectedSha,to:s.compilerSha,ref:'synthetic-bridge',spanReceipt:'synthetic-spans'};f.proof.units[0].classes[0].pipeline='adapted';f.proof.units[0].classes[0].report='final-report';f.proof.units[0].classes[0].path=['prune'];f.proof.units[0].classification='adapted';f.authority.allowed=f.proof.units[0].classes.map(x=>({unit:'U@source1',compiler:'invocation-success',...x}));},false);
  run('nested-omission',f=>{f.proof.units[0].classes.pop();f.proof.units[0].classification='ordinary';});
  run('mixed-promoted-to-ordinary',f=>{f.proof.units[0].classification='ordinary';});
  run('failed-compiler-partial-promotion',f=>{f.proof.units[0].compiler='invocation-failed';});
  run('boolean-compiler-exit',f=>{f.facts.compilers[0].exit=false;});
  run('string-compiler-exit',f=>{f.facts.compilers[0].exit='0';});
  run('omitted-failed-partial-emission',f=>{f.facts.compilers[1].emitted=[];f.facts.compilers[1].emittedCount=0;});
  run('duplicate-emitted-owner',f=>{f.facts.compilers[0].emitted.push({...f.facts.compilers[0].emitted[0]});f.facts.compilers[0].emittedCount++;});
  run('emitted-count-drift',f=>{f.facts.compilers[0].emittedCount=1;});
  run('wrong-source-version',f=>{f.facts.compilers[0].sources['U@source1']=hash('other source');});
  run('missing-source-compiler-bridge',f=>{f.facts.sources[0].selectedSha=hash('other selected source');});
  run('missing-noop-audit-link',f=>{f.facts.edges[0].links.shift();});
  run('missing-native-audit',f=>{delete f.facts.edges[0].links[1].audit;});
  run('forged-noop',f=>{f.facts.edges[0].links[1].noop=true;});
  run('broken-native-audit-endpoint',f=>{f.facts.edges[0].links[1].audit.after=hash('wrong endpoint');});
  run('broken-path-id',f=>{f.proof.units[0].classes[1].path=['invented-edge'];});
  run('broken-path-continuity',f=>{f.proof.units[0].classes[1].path=['prune','prune'];});
  run('failed-transform-promotion',f=>{f.facts.edges[0].failed=true;f.facts.edges[0].gates=[];});
  run('failed-transform-oracle-gated',f=>{f.facts.edges[0].failed=true;});
  run('independent-recompile-used-as-transform',f=>{f.facts.edges[0].kind='INDEPENDENT_RECOMPILE_CARRY';});
  run('adapted-promoted-to-ordinary',f=>{f.proof.units[0].classes[1].pipeline='ordinary';f.proof.units[0].classification='ordinary';});
  run('negative-result-pointer',f=>{f.proof.units[0].classes[1].row=-1;});
  run('different-original-archive',f=>{f.facts.reports[1].originalSha=hash('different original');});
  run('different-oracle-source',f=>{f.facts.reports[1].oracleSha=hash('different oracle');});
  run('relaxed-policy',f=>{f.facts.reports[1].policy='relaxed';});
  run('strict-result-from-other-class',f=>{f.proof.units[0].classes[1].row=0;});
  run('old-match-row-without-admission',f=>{f.authority.allowed.pop();});
  run('failed-selected-scope-promoted',f=>{f.authority.mode='COMPLETE_SELECTED_SCOPE';});
  run('empty-selection-called-success',f=>{f.facts.stages.push({id:'empty',inventory:[]});f.facts.reports.push({...f.facts.reports[1],id:'empty-report',stage:'empty',rows:[],selected:0});});
  run('baseline-identity-recounted',f=>{f.authority.baseline=['p/U.class'];});
  run('excluded-identity-counted',f=>{f.authority.excluded=['p/U.class'];});
  run('repacked-archive-called-new-acceptance',f=>{f.authority.admission='ACCEPT_NEW_CLASSES';});
  return {schema:'agent09-new-synthetic-metadata-tests-v1',status:'PASS',positiveCases:results.filter(r=>r.actual==='PASS').length,negativeCases:results.filter(r=>r.actual==='REJECT').length,results,historicalToolsExecuted:0,historicalReportsReadByPrototype:0,clientClassBytesRead:0,newAcceptedClasses:0,speedupMeasured:false,limitations:['Synthetic normalized metadata only; not a byte authenticator, historical replay, or acceptance writer.','Catalog trust roots, artifact SHA/CRC readback, source-span reconstruction and native receipt extraction belong to a separate coordinator-owned ingestion layer.','Prototype uses one original lexical owner and one successful compiler witness per source version, and full-stage report selections.']};
}
module.exports = {validate,syntheticTests};
if (require.main === module) {
  assert(process.argv[2] === '--synthetic-tests', 'only-new-synthetic-tests-supported');
  console.log(JSON.stringify(syntheticTests(),null,2));
}
