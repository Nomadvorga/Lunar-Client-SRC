// Independent saved-evidence audit. Does not parse/evaluate any target method.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import readline from 'node:readline';
import { fileURLToPath } from 'node:url';

const root = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '../../../..');
const own = path.join(root, 'decompiled/roundtrip-candidates/hud-math-v5');
const evidence = path.join(own, 'evidence/run-01');
const H = 'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/';
const S = H + 'OOOIOHCCCRHHIIRHHIORRIOIRORICO', C = H + 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI';
const EQ = 'equals(Ljava/lang/Object;)Z', CAN = 'canEqual(Ljava/lang/Object;)Z';
const source = 'fabric-mod/tools/deobfuscation/PureHudMathParityV5.java';
const parser = 'fabric-mod/tools/deobfuscation/PureHudMathParity.java';
const readJson = p => JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, ''));
const hash = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const requireThat = (condition, message) => { if (!condition) throw new Error(message); };
const same = (a,b) => JSON.stringify(a) === JSON.stringify(b);
const encodeInt = n => `I:${n}:${(n >>> 0).toString(16).padStart(8, '0')}`;
const literalReturns = new Map([
  ['IROCICCHIROCIHROICHOHIHIIRIHOC()Z', encodeInt(1)],
  ['CRROORHOCCCIHHRRRRIRIRRCRORORI()F', 'F:3f000000'],
  ['HOOOORIHOOCROHICRCIHOIHRHHOHOH()F', 'F:3fc00000'],
  ['RICRRCRCOHHIROCOICRCIOOCCCORCI()Z', encodeInt(0)],
  ['OHCOCROIRIIHCHIIRRRIHHHRCCHCRI()Z', encodeInt(1)],
  ['ROCOHHCROOHRIRCHICOHIHCRCIHHCO()Z', encodeInt(1)],
  ['HIRHCOIIOORROHHOOIHOOROHOCCHOC()Z', encodeInt(0)],
  ['HIOCRRICHHIRIIIOICHCIIIIOORCIO()Z', encodeInt(0)]
]);
const report = readJson(path.join(evidence, 'report.json'));
const preflight = readJson(path.join(evidence, 'preflight.json'));
const fixtures = readJson(path.join(evidence, 'negative-controls.json'));
const coverage = readJson(path.join(evidence, 'coverage.json'));
const provenance = readJson(path.join(own, 'inputs/provenance.json'));
for (const [name, expected] of Object.entries(report.evidence_sha256))
  requireThat(hash(path.join(evidence, name)) === expected, 'Evidence hash: ' + name);
requireThat(hash(path.join(root, source)) === report.helper_source_sha256, 'Measured new helper source');
requireThat(hash(path.join(root, parser)) === report.unchanged_parser_source_sha256, 'Measured old parser source');
requireThat(hash(path.join(own, 'inputs/provenance.json')) === report.input_provenance_sha256, 'Input provenance hash');
for (const item of provenance.frozen_archives) requireThat(hash(path.join(root,item.path)) === item.sha256, 'Frozen archive hash');
for (const item of provenance.selection) {
  requireThat(hash(path.join(root,item.frozen_source.path)) === item.candidate_source.sha256, 'Frozen source hash');
  requireThat(hash(path.join(root,item.candidate_source.path)) === item.source_in_compiler_report.sha256, 'Compiler source link');
  requireThat(hash(path.join(root,item.saved_candidate.path)) === item.selected_historical_strict_result.recompiled_sha256, 'Saved candidate SHA');
  requireThat(item.selected_historical_strict_result.status === 'MISMATCH', 'Historical strict failures retained');
}
requireThat(preflight.all_selected_bodies_preflighted_before_evaluation === true, 'Preflight ordering');
const plans = new Map();
for (const [group, methods] of Object.entries(preflight)) {
  if (!Array.isArray(methods)) continue;
  const side = group.startsWith('original') ? 'original' : 'candidate';
  const owner = group.endsWith('size') ? S : C;
  const methodMap = new Map();
  for (const method of methods) {
    requireThat(method.preflight === 'PASS', 'Prepared body refused');
    requireThat(crypto.createHash('sha256').update(Buffer.from(method.code_hex,'hex')).digest('hex') === method.code_sha256, 'Code snapshot hash');
    requireThat(method.max_stack <= 8 && method.max_locals <= 4, 'Declared bounds');
    methodMap.set(method.method, method);
  }
  plans.set(side + ':' + owner, methodMap);
}
requireThat([...plans.values()].reduce((n,m)=>n+m.size,0) === 32, 'All selected closure bodies counted');

// Reconstruct the NEW input schedule using an independent Java Random LCG.
let randomState = (0x4855444d41544835n ^ 0x5deece66dn) & ((1n << 48n)-1n);
function nextInt() {
  randomState = (randomState * 0x5deece66dn + 11n) & ((1n << 48n)-1n);
  return Number(randomState >> 16n) | 0;
}
const edge = [0,1,-1,2,-2,-2147483648,-2147483647,2147483647,2147483646,0x55555555,0xaaaaaaaa|0,16777217,-16777217,59];
const tuples = edge.map(n => Array(6).fill(n));
for (let j=0;j<6;j++) for (const n of edge) { const t=[-31,0,47,-2147483648,59,16777217]; t[j]=n;tuples.push(t); }
for (let i=0;i<192;i++) tuples.push(Array.from({length:6},nextInt));
function world(left,right) { return {left_exact_size:left.map(encodeInt),right_exact_size:right.map(encodeInt),null_token:0,foreign_token:3}; }
function* schedule() {
  for (let i=0;i<tuples.length;i++) {
    const t=tuples[i], id='tuple-'+i, w=world(t,t);
    yield {case:id+'/self',owner:S,method:EQ,receiver_token:1,argument_token:1,initial_state:w};
    yield {case:id+'/null',owner:S,method:EQ,receiver_token:1,argument_token:0,initial_state:w};
    yield {case:id+'/foreign',owner:S,method:EQ,receiver_token:1,argument_token:3,initial_state:w};
    yield {case:id+'/distinct-equal',owner:S,method:EQ,receiver_token:1,argument_token:2,initial_state:w};
    for(let token=0;token<4;token++) yield {case:id+'/canEqual-'+token,owner:S,method:CAN,receiver_token:1,argument_token:token,initial_state:w};
    for(let j=0;j<6;j++) {
      const changed=t.slice();changed[j]^=0x80000001;
      const state=world(t,changed);
      yield {case:id+'/field-'+j,owner:S,method:EQ,receiver_token:1,argument_token:2,initial_state:state};
      yield {case:id+'/field-'+j+'-reverse',owner:S,method:EQ,receiver_token:2,argument_token:1,initial_state:state};
    }
    yield {case:id+'/all-fields-different',owner:S,method:EQ,receiver_token:1,argument_token:2,initial_state:world(t,t.map(n=>~n))};
  }
  for(const method of literalReturns.keys()) yield {case:'contract-default/'+method,owner:C,method,receiver_token:1,argument_token:0,initial_state:world(Array(6).fill(0),Array(6).fill(0))};
}
const expectedSchedule=schedule();let comparisons=0,maxSteps=0,maxCalls=0,maxDepth=0;
const counts={},seen=new Map(),seenEdges=new Map();
const oldReport=readJson(path.join(root,'decompiled/roundtrip-candidates/hud-math-parity-v4/evidence/run-01/report.json'));
const oldEntries=new Set(Object.keys(oldReport.method_comparison_counts));
const stream=readline.createInterface({input:fs.createReadStream(path.join(evidence,'comparisons.jsonl')),crlfDelay:Infinity});
for await (const line of stream) {
  const row=JSON.parse(line), expected=expectedSchedule.next();requireThat(!expected.done,'Unexpected extra record');
  for(const [key,value] of Object.entries(expected.value))requireThat(same(row[key],value),'Independent schedule '+row.case+': '+key);
  const identity=row.owner+'.'+row.method;requireThat(!oldEntries.has(identity),'Old v4 entry replayed');
  let expectedReturn;
  if(row.owner===C) expectedReturn=literalReturns.get(row.method);
  else {
    const arg=row.argument_token, exact=arg===1||arg===2;
    let result=exact;
    if(row.method===EQ) {
      const a=row.receiver_token===1?row.initial_state.left_exact_size:row.initial_state.right_exact_size;
      const b=arg===1?row.initial_state.left_exact_size:row.initial_state.right_exact_size;
      result=arg===row.receiver_token||(exact&&same(a,b));
    }
    expectedReturn=encodeInt(result?1:0);
  }
  requireThat(row.expected_return===expectedReturn,'Independent expected return');
  requireThat(row.parity===true&&row.control===true,'Recorded failure');
  for(const side of ['original','candidate']) {
    const outcome=row[side],group=side+':'+row.owner,methods=plans.get(group);
    requireThat(outcome.return===expectedReturn&&outcome.exception===null,'Actual outcome mismatch');
    requireThat(same(outcome.state,row.initial_state),'World changed');
    requireThat(outcome.steps<=256&&outcome.calls<=14&&outcome.max_depth<=4,'Runtime budget');
    maxSteps=Math.max(maxSteps,outcome.steps);maxCalls=Math.max(maxCalls,outcome.calls);maxDepth=Math.max(maxDepth,outcome.max_depth);
    if(!seen.has(group)) {seen.set(group,new Set());seenEdges.set(group,new Set());}
    for(const pc of outcome.visited) {
      const split=pc.lastIndexOf('@'),method=pc.slice(0,split),offset=Number(pc.slice(split+1));
      requireThat(methods.get(method)?.instructions.some(i=>i.pc===offset),'Visited PC outside preflight');seen.get(group).add(pc);
    }
    for(const e of outcome.branch_edges) {
      const split=e.lastIndexOf('@'),method=e.slice(0,split),[from,to]=e.slice(split+1).split('->').map(Number);
      const instruction=methods.get(method)?.instructions.find(i=>i.pc===from);
      requireThat(instruction&&['99','9a','9f','a0','a5','a6'].includes(instruction.opcode),'Branch outside conditional set');
      requireThat(to===from+instruction.operand||methods.get(method).instructions.some((i,j,all)=>i.pc===from&&all[j+1]?.pc===to),'Invalid saved edge');
      seenEdges.get(group).add(e);
    }
  }
  requireThat(row.original.return===row.candidate.return&&same(row.original.state,row.candidate.state),'Parity recomputation');
  counts[identity]=(counts[identity]||0)+1;comparisons++;
}
requireThat(expectedSchedule.next().done,'Missing schedule records');
requireThat(comparisons===6098&&report.comparisons===comparisons,'Comparison count');
requireThat(tuples.length===290&&report.finite_size_tuples===290,'Tuple count');
requireThat(Object.keys(counts).length===10&&report.new_entry_methods===10,'New entry identities');
for(const [identity,count] of Object.entries(counts))requireThat(report.method_comparison_counts[identity]===count,'Per-method count');
requireThat(maxSteps===84&&maxCalls===14&&maxDepth===2,'Observed resource maximum');
let missingInstructions=0,missingEdges=0;
for(const [name,rows] of Object.entries(coverage)) {
  const side=name.startsWith('original')?'original':'candidate',owner=name.endsWith('size')?S:C,group=side+':'+owner;
  for(const row of rows) {
    const method=plans.get(group).get(row.method),missed=[],missedBranches=[];
    for(let j=0;j<method.instructions.length;j++) {
      const i=method.instructions[j],at=row.method+'@'+i.pc;
      if(!seen.get(group).has(at))missed.push(at);
      if(['99','9a','9f','a0','a5','a6'].includes(i.opcode))for(const to of [i.pc+i.operand,method.instructions[j+1].pc])
        if(!seenEdges.get(group).has(at+'->'+to))missedBranches.push(at+'->'+to);
    }
    requireThat(same(row.unvisited_instructions,missed)&&same(row.unvisited_branch_edges,missedBranches),'Coverage recomputation');
    missingInstructions+=missed.length;missingEdges+=missedBranches.length;
  }
}
requireThat(missingInstructions===4&&missingEdges===2,'Explicit unvisited canEqual rejection path');
requireThat(fixtures.count===39&&fixtures.controls.length===39&&fixtures.controls.every(c=>c.passed),'All controls passed');
requireThat(new Set(fixtures.controls.map(c=>c.id)).size===39,'Control IDs unique');
for(const fixture of fixtures.controls)if(fixture.expected_rejection)requireThat(fixture.evaluated_instructions===0&&fixture.actual_rejection.includes(fixture.expected_rejection),'Fail-closed preflight control');
const mutation=fixtures.controls.find(c=>c.id==='valid-equality-body-mutation-detected');
requireThat(mutation.baseline.return===encodeInt(1)&&mutation.mutant.return===encodeInt(0),'Equality mutation detection');
const raw=fixtures.controls.filter(c=>c.id.startsWith('raw-float-pair-'));
requireThat(raw.length===3&&raw.every(c=>c.left.return!==c.right.return),'Raw float mismatch controls');
requireThat(raw[0].left.return==='F:00000000'&&raw[0].right.return==='F:80000000','Signed-zero control');
requireThat(raw[1].left.return==='F:7fc12345'&&raw[1].right.return==='F:7fc54321','NaN payload control');
const result={schema:'hud-math-v5-independent-saved-evidence-check',status:'PASS',target_evaluations:0,
  reconstructed_new_schedule:true,checked_comparisons:comparisons,new_entry_identities:Object.keys(counts).length,
  old_v4_entry_overlap:0,per_method_counts:counts,max_steps:maxSteps,max_calls:maxCalls,max_depth:maxDepth,
  controls:39,unvisited_instruction_count_both_sides:missingInstructions,unvisited_branch_edges_both_sides:missingEdges,
  source_sha256:hash(path.join(own,'tools/Check-Evidence.mjs')),report_sha256:hash(path.join(evidence,'report.json')),
  historical_report_read_without_replay:{path:'decompiled/roundtrip-candidates/hud-math-parity-v4/evidence/run-01/report.json',sha256:hash(path.join(root,'decompiled/roundtrip-candidates/hud-math-parity-v4/evidence/run-01/report.json'))}};
fs.writeFileSync(path.join(own,'evidence/independent-check.json'),JSON.stringify(result,null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({status:result.status,comparisons,controls:39,old_entry_overlap:0}));
