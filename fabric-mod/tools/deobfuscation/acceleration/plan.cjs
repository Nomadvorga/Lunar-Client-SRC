'use strict';

// Saved-metadata planning only. This module never loads target classes or runs commands.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const strictJson = require('./strict-json.cjs');

const POLICY = 'resolved-class-structure-v1';
const STRICT_SCOPE = 'exact relative .class entries present in recompiled directory; no multi-release overlay';
const LIMITS = Object.freeze({fileBytes:128*1024*1024, packedBytes:64*1024*1024,
  totalBytes:384*1024*1024, units:4096, classes:65536, edges:250000,
  instructions:4000000, references:8000000});
const fail = message => { throw Error(message); };
const requireThat = (condition, message) => { if (!condition) fail(message); };
const digest = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const isSha = value => typeof value === 'string' && /^[a-f0-9]{64}$/.test(value);
const sorted = values => [...values].sort();
const sameSet = (left, right) => JSON.stringify(sorted(left)) === JSON.stringify(sorted(right));
const jsonBytes = value => Buffer.from(JSON.stringify(value, null, 2)+'\n');

function relativePath(value) {
  requireThat(typeof value === 'string' && value.length > 0 && !/[\\:\x00-\x1f]/.test(value)
    && !value.split('/').some(part => !part || part === '.' || part === '..'), 'Unsafe repository-relative path');
  return value;
}
function ownerName(value) {
  relativePath(value);
  requireThat(!/[.;\[\]()<>]/.test(value), 'Invalid internal owner name');
  return value;
}
function classEntry(value) {
  requireThat(typeof value === 'string' && value.endsWith('.class'), 'Invalid class entry');
  ownerName(value.slice(0, -6));
  requireThat(!value.startsWith('META-INF/'), 'Versioned/metadata entries require a separate policy');
  return value;
}
function unique(values, label) {
  requireThat(Array.isArray(values) && new Set(values).size === values.length, 'Duplicate/missing '+label);
  return values;
}
function inside(root, file) {
  const rel = path.relative(root, file);
  requireThat(rel && !rel.startsWith('..'+path.sep) && rel !== '..' && !path.isAbsolute(rel), 'Path escapes repository');
  return file;
}
function pinnedReader(root) {
  const realRoot = fs.realpathSync(root), reads = new Map();
  let expandedTotal = 0;
  function absolute(name) {
    const absolutePath = inside(realRoot, path.resolve(realRoot, relativePath(name)));
    requireThat(!fs.lstatSync(absolutePath).isSymbolicLink(), 'Symbolic input file is not permitted');
    inside(realRoot, fs.realpathSync(absolutePath));
    return absolutePath;
  }
  return {
    json(pin) {
      requireThat(pin && isSha(pin.sha256), 'Missing pinned input SHA-256');
      const file = absolute(pin.path), key = file.toLowerCase();
      const prior = reads.get(key);
      requireThat(!prior || prior.sha256 === pin.sha256, 'Conflicting pins for one resolved input');
      const size = fs.statSync(file).size;
      requireThat(size <= (pin.encoding === 'gzip' ? LIMITS.packedBytes : LIMITS.fileBytes), 'Pinned input exceeds byte bound');
      const packed = fs.readFileSync(file);
      requireThat(digest(packed) === pin.sha256, 'Pinned input bytes changed: '+pin.path);
      let bytes = packed;
      if (pin.encoding === 'gzip') {
        requireThat(isSha(pin.expanded_sha256) && Number.isSafeInteger(pin.expanded_bytes)
          && pin.expanded_bytes > 0 && pin.expanded_bytes <= LIMITS.fileBytes, 'Missing/bounded gzip expansion pin');
        bytes = zlib.gunzipSync(packed, {maxOutputLength:pin.expanded_bytes});
        requireThat(bytes.length === pin.expanded_bytes && digest(bytes) === pin.expanded_sha256, 'Expanded report pin differs');
      } else requireThat(pin.encoding === undefined || pin.encoding === 'json', 'Unknown pinned input encoding');
      expandedTotal += bytes.length;
      requireThat(expandedTotal <= LIMITS.totalBytes, 'Aggregate metadata bound exceeded');
      reads.set(key, {path:pin.path, sha256:pin.sha256, bytes:packed.length});
      return strictJson.parse(bytes);
    },
    verifyUnchanged() {
      for (const row of reads.values()) requireThat(digest(fs.readFileSync(absolute(row.path))) === row.sha256,
        'Pinned input changed during planning: '+row.path);
      return [...reads.values()].sort((a,b)=>a.path.localeCompare(b.path));
    },
  };
}

function validateReport(report, expected, jarSha) {
  requireThat(report && report.tool === 'RecoveredClassVerifier' && report.policy === POLICY, 'Unknown strict report policy/tool');
  requireThat(report.scope === STRICT_SCOPE
    && report.target_classes_loaded_or_executed === false && report.whole_original_jar_proven === false,
  'Unsupported strict scope or target-execution claim');
  requireThat(report.original_jar_sha256 === jarSha && Number.isSafeInteger(report.original_class_entries)
    && report.original_class_entries >= expected.size, 'Original archive identity/count differs');
  requireThat(Array.isArray(report.results) && report.results.length > 0 && report.results.length <= LIMITS.classes
    && Array.isArray(report.errors) && Array.isArray(report.limits), 'Missing/empty strict results or qualifications');
  const byEntry = new Map(), counts = {MATCH:0, MISMATCH:0, UNRESOLVED:0, ORIGINAL_MISSING:0};
  for (const row of report.results) {
    classEntry(row.entry);
    requireThat(expected.has(row.entry) && !byEntry.has(row.entry) && Object.hasOwn(counts, row.status), 'Unexpected/duplicate strict identity or status');
    requireThat(Array.isArray(row.differences), 'Strict differences must be preserved');
    if (row.status === 'MATCH' || row.status === 'MISMATCH') {
      requireThat(isSha(row.original_sha256) && isSha(row.recompiled_sha256), 'Missing strict class digest');
      requireThat((row.status === 'MATCH') === (row.differences.length === 0), 'Strict status contradicts displayed differences');
    } else {
      for (const value of [row.original_sha256, row.recompiled_sha256]) requireThat(value === '' || isSha(value), 'Invalid unresolved class digest');
    }
    for (const fact of row.differences) requireThat(fact && typeof fact.fact === 'string'
      && typeof fact.original === 'string' && typeof fact.recompiled === 'string', 'Malformed displayed difference');
    counts[row.status]++; byEntry.set(row.entry, row);
  }
  requireThat(sameSet(byEntry.keys(), expected), 'Strict report omits part of the selected source closures');
  for (const [status, key] of Object.entries({MATCH:'matched',MISMATCH:'mismatched',UNRESOLVED:'unresolved',ORIGINAL_MISSING:'original_missing'}))
    requireThat(report[key] === counts[status], 'Strict aggregate counter differs: '+key);
  requireThat(report.selected === expected.size && report.selected_scope_matches ===
    (counts.MATCH === expected.size && report.errors.length === 0), 'Strict aggregate success differs');
  return {byEntry, counts};
}

function factLocation(fact) {
  if (fact.startsWith('class/')) return {kind:'class',member:null,suffix:fact.slice(6)};
  const prefix=/^(method|field)\//.exec(fact);
  if (!prefix || fact[prefix[0].length] !== '[') return {kind:'unknown',member:null,suffix:null};
  const start=prefix[0].length;
  let quoted=false, escaped=false, end=-1;
  for (let i=start+1;i<fact.length;i++) {
    const c=fact[i];
    if (quoted) {
      if (escaped) escaped=false;
      else if (c==='\\') escaped=true;
      else if (c==='"') quoted=false;
    } else if (c==='"') quoted=true;
    else if (c===']') { end=i; break; }
  }
  if (end<0 || fact[end+1]!=='/') return {kind:'unknown',member:null,suffix:null};
  try {
    const member=strictJson.parse(Buffer.from(fact.slice(start,end+1)),{maxBytes:65536});
    if (!Array.isArray(member) || member.length!==2 || !member.every(v=>typeof v==='string')) throw Error('Member key');
    return {kind:prefix[1],member,suffix:fact.slice(end+2)};
  } catch { return {kind:'unknown',member:null,suffix:null}; }
}

function classify(row) {
  const groups = new Set();
  for (const difference of row.differences) {
    const location=factLocation(difference.fact), suffix=location.suffix??'';
    if (location.kind==='method' && /^Code\/StackMapTable(?:\/|$)/.test(suffix)) groups.add('frame-locals-or-stack');
    else if (location.kind==='class' && /^(InnerClasses|NestMembers)$/.test(suffix)) groups.add('nested-declaration-metadata');
    else if (location.kind!=='unknown' && /(?:^|\/)(?:RuntimeVisible|RuntimeInvisible)TypeAnnotations(?:\/|$)/.test(suffix)) groups.add('type-annotation-metadata');
    else if (location.kind==='class' && /^Record(?:\/|$)/.test(suffix)) groups.add('record-metadata');
    else if (location.kind==='method' && /^Code\/(instruction|exception|handler)(?:\/|$)/.test(suffix)) groups.add('instructions-or-handlers');
    else if (location.kind!=='unknown' && suffix==='declaration') groups.add('declaration-or-access-flags');
    else if (location.kind!=='unknown' && /(?:^|\/)(?:Deprecated|RuntimeVisibleAnnotations|RuntimeInvisibleAnnotations|RuntimeVisibleParameterAnnotations|RuntimeInvisibleParameterAnnotations|AnnotationDefault)(?:\/|$)/.test(suffix)) groups.add('annotation-or-deprecation-metadata');
    else groups.add('other-structural-difference');
  }
  if (row.status === 'UNRESOLVED') groups.add('unsupported-or-unresolved-parser-input');
  if (row.status === 'ORIGINAL_MISSING') groups.add('missing-original-entry');
  return {entry:row.entry, status:row.status, observed_categories:sorted(groups),
    displayed_difference_count:row.differences.length,
    displayed_value_truncated:row.differences.some(f=>/\[truncated\]/.test(f.original+' '+f.recompiled)),
    full_difference_exhaustiveness_proven:false, reason:row.reason ?? null,
    original_sha256:row.original_sha256, candidate_sha256:row.recompiled_sha256,
    displayed_differences:row.differences};
}

function components(owners, adjacency) {
  // Iterative Kosaraju avoids recursion limits on large dependency chains.
  const visited = new Set(), order = [], reverse = new Map(owners.map(o=>[o,[]]));
  for (const owner of owners) for (const dep of adjacency.get(owner)) reverse.get(dep).push(owner);
  for (const start of owners) {
    if (visited.has(start)) continue;
    visited.add(start); const stack = [[start,0]];
    while (stack.length) {
      const frame=stack[stack.length-1], neighbors=adjacency.get(frame[0]);
      if (frame[1] < neighbors.length) {
        const next=neighbors[frame[1]++];
        if (!visited.has(next)) { visited.add(next); stack.push([next,0]); }
      } else { order.push(frame[0]); stack.pop(); }
    }
  }
  const assigned=new Set(), result=[];
  for (const start of order.reverse()) {
    if (assigned.has(start)) continue;
    const members=[], stack=[start]; assigned.add(start);
    while (stack.length) {
      const current=stack.pop(); members.push(current);
      for (const next of reverse.get(current)) if (!assigned.has(next)) { assigned.add(next); stack.push(next); }
    }
    result.push(members.sort());
  }
  return result.sort((a,b)=>a[0].localeCompare(b[0]));
}

function analyze(manifest, data) {
  requireThat(manifest.schema === 'source-recovery-plan-input-v1' && isSha(manifest.original_jar_sha256)
    && typeof manifest.label === 'string', 'Unknown planner manifest');
  const {compilation_inputs:inputs, compilation, classification_report:report,
    graph_report:graphReport, graph_snapshots:snapshots, previous_subset:previous} = data;
  const owners=sorted(unique(inputs.sourceUnits, 'source owners').map(ownerName));
  requireThat(owners.length > 0 && owners.length <= LIMITS.units, 'Source-unit bound');
  const expected=new Set(unique(inputs.expectedEntries, 'expected class entries').map(classEntry));
  requireThat(expected.size > 0 && expected.size <= LIMITS.classes, 'Selected class bound');
  requireThat(Array.isArray(inputs.sources) && inputs.sources.length === owners.length, 'Missing source snapshots');
  const units=new Map(owners.map(owner=>[owner,{owner,entries:[],source:null}])), classOwner=new Map();
  const ownerSet=new Set(owners);
  const sourcesByOwner=new Map(owners.map(owner=>[owner,[]]));
  for (const source of inputs.sources) {
    if (typeof source.path !== 'string' || !source.path.endsWith('.java')) continue;
    for (let slash=source.path.indexOf('/');slash>=0;slash=source.path.indexOf('/',slash+1)) {
      const owner=source.path.slice(slash+1,-5), matches=sourcesByOwner.get(owner);
      if (matches) matches.push(source);
    }
  }
  for (const entry of expected) {
    const name=entry.slice(0,-6), candidates=[];
    if (ownerSet.has(name)) candidates.push(name);
    for (let delimiter=name.indexOf('$');delimiter>=0;delimiter=name.indexOf('$',delimiter+1)) {
      const owner=name.slice(0,delimiter);
      if (ownerSet.has(owner)) candidates.push(owner);
    }
    requireThat(candidates.length === 1, 'Ambiguous or unowned nested class closure: '+entry);
    units.get(candidates[0]).entries.push(entry); classOwner.set(name, candidates[0]);
  }
  for (const owner of owners) {
    const unit=units.get(owner); unit.entries.sort();
    requireThat(unit.entries.includes(owner+'.class'), 'Source unit omits its outer class: '+owner);
    const sources=sourcesByOwner.get(owner);
    requireThat(sources.length === 1 && isSha(sources[0].sha256), 'Missing/ambiguous source-input digest');
    relativePath(sources[0].path); unit.source=sources[0];
  }
  requireThat(Number.isInteger(compilation.exitCode) && compilation.sourceUnitCount === owners.length
    && sameSet(unique(compilation.expectedEntries, 'compiler expected entries'), expected)
    && compilation.emittedClassCount === expected.size && compilation.wholeScopePassed === (compilation.exitCode === 0),
  'Saved compiler receipt does not describe this complete emitted scope');
  const strict=validateReport(report,expected,manifest.original_jar_sha256);
  const graphStrict=validateReport(graphReport,expected,manifest.original_jar_sha256);
  requireThat(snapshots.targetClassesLoadedOrExecuted === false && snapshots.allEmittedClasses === expected.size
    && Array.isArray(snapshots.results) && snapshots.results.length === expected.size, 'Incomplete/unsafe bytecode snapshots');
  const edges=new Map(), external=new Map(), snapshotEntries=new Set();
  let instructionCount=0, referenceCount=0, stageChanges=0;
  function reference(from, target, witness) {
    if (!target || typeof target !== 'string') return;
    requireThat(++referenceCount <= LIMITS.references, 'Typed-reference bound exceeded');
    if (target.startsWith('[') || target.startsWith('L') && target.endsWith(';')) { descriptor(from,target,witness); return; }
    ownerName(target);
    const to=classOwner.get(target);
    if (to === from) return;
    if (!to) {
      const prior=external.get(target);
      if (!prior) external.set(target,{owner:target,example_from:from,witness});
      return;
    }
    const key=from+'\n'+to;
    if (!edges.has(key)) {
      requireThat(edges.size < LIMITS.edges, 'Dependency-edge bound exceeded');
      edges.set(key,{from,to,witness});
    }
  }
  function descriptor(from, value, witness) {
    if (value === null || value === undefined) return;
    requireThat(typeof value === 'string' && value.length <= 1024*1024, 'Malformed/bounded descriptor or signature');
    for (const match of value.matchAll(/L([^;<>():\[]+)(?=[;<])/g)) reference(from,match[1],witness);
  }
  function handle(from,value,witness) {
    if (!value || typeof value !== 'object') return;
    if (typeof value.owner === 'string') reference(from,value.owner,witness);
    if (typeof value.descriptor === 'string') descriptor(from,value.descriptor,witness);
  }
  function typedConstant(from,value,witness) {
    if (typeof value === 'string' && value.startsWith('type:')) descriptor(from,value.slice(5),witness);
    else if (value && typeof value === 'object' && !Array.isArray(value)) handle(from,value,witness);
    // Ordinary string constants are deliberately not dependency edges.
  }
  function snapshot(from,value,entry,side) {
    requireThat(value && value.name === entry.slice(0,-6) && Array.isArray(value.fields)
      && Array.isArray(value.methods) && Array.isArray(value.interfaces), 'Malformed snapshot identity/shape');
    const at=location=>({entry,side,location});
    reference(from,value.super,at('super'));
    for (const name of value.interfaces) reference(from,name,at('interfaces'));
    reference(from,value.nestHost,at('nestHost'));
    for (const name of value.nestMembers || []) reference(from,name,at('nestMembers'));
    descriptor(from,value.signature,at('signature'));
    for (const field of [...value.fields,...(value.recordComponents || [])]) {
      descriptor(from,field.descriptor,at('field/descriptor'));
      descriptor(from,field.signature,at('field/signature'));
    }
    for (const method of value.methods) {
      requireThat(Array.isArray(method.instructions) && Array.isArray(method.exceptions), 'Malformed method snapshot');
      const location='method/'+method.name+method.descriptor;
      descriptor(from,method.descriptor,at(location+'/descriptor'));
      descriptor(from,method.signature,at(location+'/signature'));
      for (const name of method.exceptions) reference(from,name,at(location+'/exceptions'));
      for (let index=0;index<method.instructions.length;index++) {
        requireThat(++instructionCount <= LIMITS.instructions, 'Instruction bound exceeded');
        const ins=method.instructions[index], witness=at(location+'/instruction/'+index);
        requireThat(Array.isArray(ins) && Number.isInteger(ins[0]), 'Malformed typed instruction');
        const opcode=ins[0];
        if (opcode >= 178 && opcode <= 185) { reference(from,ins[1],witness); descriptor(from,ins[3],witness); }
        else if ([187,189,192,193].includes(opcode)) reference(from,ins[1],witness);
        else if (opcode === 197) descriptor(from,ins[1],witness);
        else if (opcode === 186) {
          descriptor(from,ins[2],witness); handle(from,ins[3],witness);
          requireThat(Array.isArray(ins[4]), 'Missing invokedynamic bootstrap arguments');
          for (const arg of ins[4]) typedConstant(from,arg,witness);
        } else if ([18,19,20].includes(opcode)) typedConstant(from,ins[1],witness);
      }
    }
  }
  for (const row of snapshots.results) {
    requireThat(expected.has(row.entry) && !snapshotEntries.has(row.entry), 'Unexpected/duplicate snapshot class');
    snapshotEntries.add(row.entry);
    const g=graphStrict.byEntry.get(row.entry), c=strict.byEntry.get(row.entry);
    requireThat(isSha(row.originalSha256) && isSha(row.candidateSha256)
      && row.originalSha256 === g.original_sha256 && row.candidateSha256 === g.recompiled_sha256
      && row.originalSha256 === c.original_sha256, 'Snapshot/report endpoints or original identities differ');
    if (row.candidateSha256 !== c.recompiled_sha256) stageChanges++;
    const owner=classOwner.get(row.entry.slice(0,-6));
    snapshot(owner,row.originalSnapshot,row.entry,'original');
    snapshot(owner,row.candidateSnapshot,row.entry,'graph-stage-candidate');
  }
  const adjacency=new Map(owners.map(owner=>[owner,[]])), reverse=new Map(owners.map(owner=>[owner,[]]));
  const edgeRows=[...edges.values()].sort((a,b)=>a.from.localeCompare(b.from)||a.to.localeCompare(b.to));
  for (const edge of edgeRows) { adjacency.get(edge.from).push(edge.to); reverse.get(edge.to).push(edge.from); }
  const blocked=new Map(), queue=[];
  for (const owner of owners) {
    const failed=units.get(owner).entries.filter(entry=>strict.byEntry.get(entry).status !== 'MATCH');
    if (failed.length || compilation.exitCode !== 0 || report.errors.length || graphReport.errors.length) {
      const reason=failed.length?'source-closure-has-nonmatching-class':compilation.exitCode!==0?'saved-compiler-failed':'strict-report-errors';
      blocked.set(owner,{owner,reason,failed_entries:failed,blocked_root:owner,blocked_dependency:null}); queue.push(owner);
    }
  }
  for (let i=0;i<queue.length;i++) for (const owner of reverse.get(queue[i])) if (!blocked.has(owner)) {
    const dep=blocked.get(queue[i]);
    blocked.set(owner,{owner,reason:'depends-on-blocked-source-unit',failed_entries:[],
      blocked_root:dep.blocked_root,blocked_dependency:queue[i]}); queue.push(owner);
  }
  function blockedWitness(owner) {
    const row=blocked.get(owner), dependencyPath=[];
    let next=owner;
    while(next!==null&&dependencyPath.length<32) {
      dependencyPath.push(next); next=blocked.get(next).blocked_dependency;
    }
    return {...row,dependency_path:dependencyPath,dependency_path_truncated:next!==null};
  }
  const proposal=owners.filter(owner=>!blocked.has(owner));
  const proposalSet=new Set(proposal), proposalEntries=proposal.flatMap(owner=>units.get(owner).entries).sort();
  requireThat(edgeRows.every(edge=>!proposalSet.has(edge.from)||proposalSet.has(edge.to)), 'Internal planner closure error');
  let previousAudit=null;
  if (previous !== undefined) {
    const prior=unique(previous.owners,'previous subset source owners');
    requireThat(prior.every(owner=>units.has(owner)) && sameSet(unique(previous.entries,'previous subset classes'),
      prior.flatMap(owner=>units.get(owner).entries)), 'Previous subset omits nested classes or contains unknown sources');
    if (previous.basisReportSha256 !== undefined) requireThat(previous.basisReportSha256 === manifest.evidence.classification_report.sha256,
      'Previous subset points to a different classification report');
    const set=new Set(prior), dangling=edgeRows.filter(edge=>set.has(edge.from)&&!set.has(edge.to));
    previousAudit={source_units:prior.length,class_entries:previous.entries.length,
      closed_over_observed_in_scope_edges:dangling.length===0,dangling_edges:dangling,
      removed_by_planner:prior.filter(owner=>!proposalSet.has(owner))};
  }
  const scc=components(owners,adjacency);
  return {
    schema:'source-recovery-metadata-plan-v1',label:manifest.label,policy:POLICY,
    original_jar_sha256:manifest.original_jar_sha256,
    status:'SAVED_METADATA_REVIEW_ONLY_FRESH_COMPILATION_REQUIRED',
    execution:{target_classes_loaded_or_executed:false,compiler_invocations:0,oracle_invocations:0,
      transformations:0,new_accepted_classes:0,new_complete_source_units:0},
    observations:{source_units:owners.length,selected_classes:expected.size,strict_counts:strict.counts,
      different_graph_and_classification_candidate_sha:stageChanges,
      matching_classes_inside_blocked_source_units:owners.filter(o=>blocked.has(o)).reduce((n,o)=>n+units.get(o).entries.filter(e=>strict.byEntry.get(e).status==='MATCH').length,0)},
    qualifications:[
      'A saved MATCH observation is not a new accepted class or source promotion.',
      'Source closures are bound to the saved compiler input receipt, not independently re-enumerated from the original JAR.',
      'Closure covers observed in-scope typed bytecode references only; source-only references, annotations, exception handlers, reflection, resources and external ABI closure remain unproven.',
      'Original and graph-stage candidate snapshots are unioned; a later classification candidate may have different bytes and is not silently equated with the graph stage.',
      'Displayed strict differences and truncated values are observations, not exhaustive mismatch proofs.',
      'The proposal needs source/dependency closure validation, a fresh successful compiler run, full emitted inventories and unchanged strict gates before any acceptance.',
    ],
    classifications:sorted(strict.byEntry.keys()).map(entry=>classify(strict.byEntry.get(entry))),
     source_units:owners.map(owner=>({...units.get(owner),blocked:blocked.has(owner)?blockedWitness(owner):null})),
    dependency_graph:{scope:'observed-in-scope-typed-references',edges:edgeRows,
      strongly_connected_components:scc,cyclic_components:scc.filter(group=>group.length>1),
      external_owners_without_abi_resolution:[...external.values()].sort((a,b)=>a.owner.localeCompare(b.owner)),
      instruction_observations:instructionCount,typed_reference_observations:referenceCount},
     proposal:{status:'PREREGISTRATION_CANDIDATE_NOT_COMPILED_NOT_ACCEPTED',owners:proposal,
       entries:proposalEntries,source_units:proposal.length,class_entries:proposalEntries.length,
       dispatchable:false,dispatch_status:'BLOCKED_COVERAGE_INCOMPLETE',dispatch_source_units:0,dispatch_class_entries:0,
       dispatch_blockers:['source-only-and-annotation-reference-coverage-unproven','exception-handler-reference-coverage-unproven',
         'external-provider-ABI-closure-unproven','independent-original-source-closure-inventory-unproven',
         'fresh-compiler-and-strict-gates-not-run'],
       blocked_units:owners.filter(owner=>blocked.has(owner)).map(blockedWitness)},
    previous_subset_audit:previousAudit,
  };
}

function run({root,manifestPath,outputDirectory}) {
  const start=process.hrtime.bigint(), reader=pinnedReader(root);
  const manifestAbsolute=path.resolve(root,relativePath(manifestPath));
  inside(fs.realpathSync(root),fs.realpathSync(manifestAbsolute));
  requireThat(fs.statSync(manifestAbsolute).size <= 1024*1024, 'Manifest byte bound');
   const manifestBytes=fs.readFileSync(manifestAbsolute), manifest=strictJson.parse(manifestBytes,{maxBytes:1024*1024});
  const required=['compilation_inputs','compilation','classification_report','graph_report','graph_snapshots'];
  requireThat(manifest.evidence && required.every(key=>manifest.evidence[key]), 'Missing required saved evidence pins');
  requireThat(Object.keys(manifest.evidence).every(key=>[...required,'previous_subset'].includes(key)), 'Unknown evidence role');
  const data=Object.fromEntries(Object.entries(manifest.evidence).map(([key,pin])=>[key,reader.json(pin)]));
  const plan=analyze(manifest,data), inputRows=reader.verifyUnchanged();
  requireThat(digest(fs.readFileSync(manifestAbsolute)) === digest(manifestBytes), 'Manifest changed during planning');
   const toolBytes=fs.readFileSync(__filename), jsonToolBytes=fs.readFileSync(require.resolve('./strict-json.cjs'));
   plan.provenance={manifest:{path:manifestPath,sha256:digest(manifestBytes)},inputs:inputRows,
      planner:{sha256:digest(toolBytes),strict_json_sha256:digest(jsonToolBytes),node:process.version},
     elapsed_is_not_compiler_or_source_recovery_throughput:true};
  const destination=path.resolve(root,relativePath(outputDirectory));
  const allowed=path.resolve(root,'fabric-mod/build/deobfuscation/acceleration');
  requireThat(destination.startsWith(allowed+path.sep), 'Output must be a new acceleration build subdirectory');
  fs.mkdirSync(allowed,{recursive:true});
  inside(fs.realpathSync(root),fs.realpathSync(allowed));
  // A fresh direct child prevents traversal through an existing output symlink.
  requireThat(path.dirname(destination) === allowed && !fs.existsSync(destination), 'Output directory must be a fresh direct child');
  fs.mkdirSync(destination);
  const bytes=jsonBytes(plan), output=path.join(destination,'plan.json');
  fs.writeFileSync(output,bytes,{flag:'wx'});
  requireThat(fs.readFileSync(output).equals(bytes), 'Plan output readback differs');
   const receipt={schema:'source-recovery-plan-publication-v1',manifest_sha256:digest(manifestBytes),
     plan_sha256:digest(bytes),plan_bytes:bytes.length,compiler_or_oracle_executed:false,new_accepted_classes:0,
     elapsed_metadata_milliseconds:Number(process.hrtime.bigint()-start),
     timing_scope:'Coordinator metadata planning only; this is not compiler, oracle, or source-recovery throughput.'};
  const receiptBytes=jsonBytes(receipt), receiptPath=path.join(destination,'receipt.json');
  fs.writeFileSync(receiptPath,receiptBytes,{flag:'wx'});
  requireThat(fs.readFileSync(receiptPath).equals(receiptBytes), 'Publication receipt readback differs');
  return {outputDirectory,plan:plan.observations,proposal_source_units:plan.proposal.source_units,
    proposal_classes:plan.proposal.class_entries,previous_subset_dangling_edges:plan.previous_subset_audit?.dangling_edges.length??null,
    new_accepted_classes:0,plan_sha256:receipt.plan_sha256};
}

if (require.main === module) {
  try {
    requireThat(process.argv.length===4,'Usage: node plan.cjs <pinned-manifest.json> <new-build-output-directory>');
    console.log(JSON.stringify(run({root:process.cwd(),manifestPath:process.argv[2],outputDirectory:process.argv[3]})));
  } catch (error) { console.error(error.stack); process.exitCode=1; }
}
module.exports={analyze,run,pinnedReader,classify,factLocation,components,LIMITS,digest};
