'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const assert = require('node:assert/strict');
const { csv, descriptorParameters, parseClass, archive } = require('../analyze.cjs');
const ROOT = path.resolve(__dirname, '../../../..');
const REL = 'decompiled/agent45-wave2/40-parameter-alignment/attempt-02';
const BUILD = 'fabric-mod/build/agent45-wave2/40-parameter-alignment/attempt-02';
const JDK = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin';
const INDEX = 'fabric-mod/docs/generated/member-annotations/member-annotations.csv';
const COVERAGE = 'fabric-mod/docs/generated/member-annotations/member-coverage.csv';
const INPUT_REPORT = 'fabric-mod/docs/generated/member-annotations/report.json';
const PARSER = 'fabric-mod/tools/deobfuscation/MemberAnnotationIndex.java';
const GUIDE = 'fabric-mod/tools/deobfuscation/MEMBER-ANNOTATIONS.md';
const JAR = 'lunar-original.jar';
const full = p => path.resolve(ROOT, p);
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const get = p => fs.readFileSync(full(p));
const json = p => JSON.parse(get(p));
const put = (name, data) => fs.writeFileSync(full(`${REL}/${name}`), JSON.stringify(data, null, 2) + '\n', { flag: 'wx' });
const fingerprint = p => { const b = get(p); return { path: p, bytes: b.length, sha256: hash(b) }; };
const commands = [];
function command(label, executable, args) {
  const result = cp.spawnSync(executable, args, { cwd: ROOT, encoding: 'utf8', maxBuffer: 8 * 1024 * 1024, timeout: 120000, windowsHide: true });
  const receipt = { label, cwd: ROOT.replaceAll('\\', '/'), executable, arguments: args, exit_code: result.status,
    stdout: result.stdout || '', stderr: result.stderr || '', error: result.error?.message || null };
  commands.push(receipt); put(`commands/${String(commands.length).padStart(2, '0')}-${label}.json`, receipt);
  assert.equal(result.status, 0, `command failed: ${label}`);
  return receipt;
}

function makeRawEvidence(c, entry, bytes, coverage) {
  const targets = rows.filter(r => r.entry === entry);
  assert.equal(hash(bytes), coverage.sha256);
  const methods = c.methods.filter(m => targets.some(r => r.name === m.name && r.descriptor === m.descriptor)).map(m => {
    const d = c.methodData(m);
    d.attributes = m.attributes.map(a => ({ name: a.name, attribute_offset: a.attribute_offset,
      data_offset: a.data_offset, bytes: a.data.length, sha256: hash(a.data) }));
    return d;
  });
  return { entry, class_sha256: hash(bytes), class_bytes: bytes.length, coverage_csv_line: coverage.csv_line,
    owner: c.owner, super_owner: c.super_owner, flags: c.flags, flags_hex: '0x' + c.flags.toString(16),
    major: c.major, minor: c.minor, inner_classes: c.inner_classes, fields: c.fields, methods };
}

// Straight-line argument origin propagation is deliberately limited to the
// leading constructor invocation, and refuses any unimplemented instruction.
function leadingCall(m) {
  const stack = [];
  for (const ins of m.code.instructions) {
    if (/^[ailfd]load(?:_[0-3])?$/.test(ins.mnemonic)) stack.push({ local_slot: ins.local_slot });
    else if (ins.mnemonic === 'aconst_null' || /^[ailfd]const_/.test(ins.mnemonic) || ['bipush','sipush','ldc','ldc_w','ldc2_w'].includes(ins.mnemonic)) stack.push({ constant: true });
    else if (['invokedynamic','invokestatic','invokespecial'].includes(ins.mnemonic)) {
      const args = descriptorParameters(ins.symbol.descriptor).map(() => stack.pop()).reverse();
      assert(args.every(Boolean));
      const receiver = ins.mnemonic === 'invokespecial' ? stack.pop() : null;
      if (ins.mnemonic === 'invokespecial' && ins.symbol.name === '<init>') return { offset: ins.offset, target: ins.symbol, receiver, arguments: args };
      if (!ins.symbol.descriptor.endsWith(')V')) stack.push({ computed_at_offset: ins.offset });
    } else throw new Error('unimplemented instruction before constructor call: ' + ins.mnemonic);
  }
  throw new Error('no constructor call');
}

function roleProof(c, m, seen = new Set()) {
  if (c.flags & 0x4000) {
    assert.equal(c.super_owner, 'java/lang/Enum');
    assert.deepEqual(m.descriptor_parameters.slice(0, 2), ['Ljava/lang/String;', 'I']);
    assert(!seen.has(m.descriptor)); seen.add(m.descriptor);
    const call = leadingCall(m);
    assert.equal(call.receiver.local_slot, 0);
    assert.deepEqual(call.arguments.slice(0, 2), [{local_slot: 1}, {local_slot: 2}]);
    if (call.target.owner === 'java/lang/Enum') {
      assert.equal(call.target.descriptor, '(Ljava/lang/String;I)V');
      return { classification: 'enum_name_ordinal_prefix', role_proven: true, descriptor_parameter_indices: [0, 1],
        local_slots: [1, 2], enum_root: 'java/lang/Enum.<init>(Ljava/lang/String;I)V',
        call_chain: [{ owner: c.owner, descriptor: m.descriptor, bytecode_offset: call.offset, target: call.target }],
        annotation_alignment_proven: false };
    }
    assert.equal(call.target.owner, c.owner);
    const delegate = c.methods.find(d => d.name === '<init>' && d.descriptor === call.target.descriptor);
    assert(delegate);
    const proof = roleProof(c, delegate, seen);
    proof.call_chain.unshift({ owner: c.owner, descriptor: m.descriptor, bytecode_offset: call.offset, target: call.target });
    return proof;
  }
  const inner = c.inner_classes.find(i => i.inner === c.owner && i.outer && !(i.flags & 8)); assert(inner);
  assert.equal(m.descriptor_parameters[0], `L${inner.outer};`);
  const [receiver, outer, store] = m.code.instructions;
  assert.equal(receiver.mnemonic, 'aload_0'); assert.equal(outer.mnemonic, 'aload_1');
  assert.equal(store.mnemonic, 'putfield'); assert.equal(store.symbol.owner, c.owner);
  const field = c.fields.find(f => f.name === store.symbol.name && f.descriptor === store.symbol.descriptor); assert(field);
  assert(field.flags & 0x1000); assert(field.flags & 0x10);
  assert.equal(field.descriptor, m.descriptor_parameters[0]);
  return { classification: 'nonstatic_member_outer_instance_prefix', role_proven: true,
    descriptor_parameter_indices: [0], local_slots: [1], inner_class_entry: inner,
    store_bytecode_offset: store.offset, destination_field: field,
    annotation_alignment_proven: false };
}

function signatureErasure(signature) {
  if (!signature) return null;
  assert(signature.startsWith('('), 'this bounded scope has no method type parameter prefixes');
  let depth = 0, erased = '';
  for (const ch of signature) {
    if (ch === '<') ++depth;
    else if (ch === '>') --depth;
    else if (!depth) erased += ch;
    assert(depth >= 0);
  }
  assert.equal(depth, 0);
  return descriptorParameters(erased);
}

function choose(n,k) { let r = 1; for(let j=1;j<=k;++j) r=r*(n-k+j)/j; return r; }
function expectedRows(c, onlyShort = false) {
  const result = [];
  for (const raw of c.methods) {
    const m = c.methodData(raw);
    for (const t of m.parameter_tables) {
      const shortened = t.table.length !== m.descriptor_parameters.length;
      if (onlyShort && !shortened) continue;
      t.table.forEach((annotations, p) => annotations.forEach((a, i) => result.push([m.name,m.descriptor,
        `${shortened ? 'parameter_attribute' : 'parameter'}[${p}]`,t.visibility,String(i),a.descriptor].join('|'))));
    }
  }
  return result.sort().join('\n');
}

function replaceAttribute(bytes, attr, data) {
  const length = Buffer.alloc(4); length.writeUInt32BE(data.length);
  return Buffer.concat([bytes.subarray(0, attr.attribute_offset + 2), length, data, bytes.subarray(attr.data_offset + attr.data.length)]);
}

const protectedPaths = [JAR, PARSER, GUIDE, INDEX, COVERAGE, INPUT_REPORT,
  'fabric-mod/docs/generated/member-annotations/member-annotation-values.csv',
  'fabric-mod/docs/generated/member-annotations/annotation-defaults.csv',
  'decompiled/agent45-wave2/README.md', 'fabric-mod/docs/deobfuscation/README.md',
  'decompiled/agent45-wave2/38-type-annotations/REPORT.md',
  'decompiled/agent45-wave2/39-record-components/REPORT.md',
  'decompiled/agent45-wave2/40-parameter-alignment/analyze.cjs',
  'decompiled/agent45-wave2/40-parameter-alignment/constructor-evidence.json',
  'decompiled/agent45-wave2/40-parameter-alignment/inspection.json'];
assert(!fs.existsSync(full(`${REL}/result.json`)), 'attempt already completed; use a fresh attempt');
assert(!fs.existsSync(full(BUILD)), 'build attempt already exists; preserve it and use a fresh attempt');
fs.mkdirSync(full(`${REL}/commands`), {recursive:true}); fs.mkdirSync(full(`${BUILD}/tool-classes`), {recursive:true});
const before = protectedPaths.map(fingerprint); put('protected-before.json', before);
const report = json(INPUT_REPORT), indexBytes = get(INDEX), coverageBytes = get(COVERAGE), jarBytes = get(JAR);
assert.equal(hash(jarBytes), report.input.sha256);
for (const [name, artifact] of Object.entries(report.artifacts)) {
  const bytes = get('fabric-mod/docs/generated/member-annotations/' + name);
  assert.equal(hash(bytes), artifact.sha256); assert.equal(bytes.length, artifact.bytes);
}
const allRows = csv(indexBytes.toString('utf8'));
const rows = allRows.filter(r => /^parameter_attribute\[\d+\]$/.test(r.location));
const coverage = new Map(csv(coverageBytes.toString('utf8')).map(r => [r.entry,r]));
const jar = archive(jarBytes), classes = [], parsed = new Map();
for (const entry of [...new Set(rows.map(r=>r.entry))].sort()) {
  const bytes = jar.get(entry), c = parseClass(bytes); parsed.set(entry,c);
  classes.push(makeRawEvidence(c, entry, bytes, coverage.get(entry)));
}
const roles = [], ambiguous = [], tables = [];
for (const [ci,c] of classes.entries()) for (const [mi,m] of c.methods.entries()) {
  const role = roleProof(c,m), prefix = role.descriptor_parameter_indices.length;
  const erased = signatureErasure(m.signature);
  if (erased) assert.deepEqual(erased, m.descriptor_parameters.slice(prefix));
  roles.push({ entry: c.entry, owner: c.owner, name: m.name, descriptor: m.descriptor, class_sha256: c.class_sha256,
    method_flags: m.flags, method_parameters_present: m.method_parameters !== null,
    signature_erasure_matches_after_prefix: erased ? true : null, proof: role });
  for (const t of m.parameter_tables) {
    const n = m.descriptor_parameters.length, k = t.table.length;
    assert.equal(n-k,prefix);
    const rawClass = parsed.get(c.entry), rawMethod = rawClass.methods.find(d=>d.name===m.name&&d.descriptor===m.descriptor);
    const rawAttr = rawMethod.attributes.find(a=>a.name===t.name);
    tables.push({ entry:c.entry, owner:c.owner, name:m.name, descriptor:m.descriptor, attribute:t.name,
      attribute_offset:t.attribute_offset, attribute_bytes:rawAttr.data.length, attribute_sha256:hash(rawAttr.data),
      descriptor_parameter_count:n, num_parameters:k, omitted_count:n-k,
      annotated_table_entries:t.table.flatMap((a,i)=>a.length?[i]:[]), annotations:t.table.reduce((s,a)=>s+a.length,0),
      role_classification:role.classification, exact_alignment_proven:false });
    for(let p=0;p<k;++p) for(let a=0;a<t.table[p].length;++a) {
      const match = rows.find(r=>r.entry===c.entry&&r.name===m.name&&r.descriptor===m.descriptor&&r.visibility===t.visibility
        &&r.location===`parameter_attribute[${p}]`&&r.annotation_index===String(a)); assert(match);
      assert.equal(match.annotation_descriptor,t.table[p][a].descriptor);
      ambiguous.push({ id:`short-row-${String(match.csv_line).padStart(5,'0')}`, status:'ambiguous',
        entry:c.entry, release:Number(match.release), owner:c.owner, name:m.name, descriptor:m.descriptor,
        class_sha256:c.class_sha256, index_csv_line:match.csv_line, visibility:t.visibility,
        attribute:t.name, attribute_file_offset:t.attribute_offset, num_parameters:k,
        table_index:p, annotation_index:a, annotation_descriptor:match.annotation_descriptor,
        formal_parameter_index:null, local_variable_slot:null,
        reason_codes:['METHOD_PARAMETERS_ABSENT','NO_ANNOTATION_TO_DESCRIPTOR_INDEX_BINDING','HIDDEN_ROLE_DOES_NOT_PROVE_OMISSION_POLICY'],
        structural_classification:role.classification,
        unrestricted_formal_parameter_candidates:Array.from({length:n},(_,i)=>i),
        conditional_order_preserving_omission_model:{ assumption:'The table preserves a descriptor subsequence; this ordering/omission model is not independently proven.',
          table_embedding_count:choose(n,k), possible_formal_parameter_indices:Array.from({length:n-k+1},(_,i)=>p+i) },
        unproven_conventional_candidate:{ assumption:'Only the independently identified hidden prefix was omitted and source parameter order was retained.',
          formal_parameter_index:p+prefix, local_variable_slot:m.parameter_slots[p+prefix].slot },
        evidence_json_pointer:`/classes/${ci}/methods/${mi}` });
    }
  }
}
assert.equal(ambiguous.length,rows.length); assert.equal(new Set(ambiguous.map(r=>r.id)).size,rows.length);
ambiguous.sort((a,b)=>a.index_csv_line-b.index_csv_line);
put('constructor-evidence.json',{schema_version:1,input_jar_sha256:hash(jarBytes),classes});
put('constructor-role-proofs.json',{schema_version:1,annotation_alignment_policy:'Hidden parameter roles and shortened-table alignment are separate proof obligations.',methods:roles});
put('parameter-tables.json',{schema_version:1,tables});
put('resolved.json',{schema_version:1,scope:'Original-JAR shortened-table annotation rows',count:0,mappings:[]});
put('ambiguous.json',{schema_version:1,scope:'All original-JAR annotation rows already indexed as parameter_attribute[n]',count:ambiguous.length,mappings:ambiguous});

command('node-version',process.execPath,['--version']);
command('java-version',`${JDK}/java.exe`,['-version']);
command('javac-version',`${JDK}/javac.exe`,['-version']);
command('compile-parser-and-harness',`${JDK}/javac.exe`,['--release','21','-encoding','UTF-8','-proc:none','-implicit:none','-d',full(`${BUILD}/tool-classes`),full(PARSER),full(`${REL}/tests/ParameterRegression.java`)]);
for (const withParameters of [false,true]) {
  const name = withParameters ? 'with-parameters' : 'without-parameters'; fs.mkdirSync(full(`${BUILD}/${name}`));
  command(`compile-fixtures-${name}`,`${JDK}/javac.exe`,['--release','21','-encoding','UTF-8','-proc:none','-implicit:none','-g:none',...(withParameters?['-parameters']:[]),'-d',full(`${BUILD}/${name}`),full(`${REL}/tests/ParameterFixtures.java`)]);
}

const plan = [], fixtureInventory = [], checks = [];
function addCase(id, file, entry, expectedCode, expected, filter='all') {
  plan.push([id,full(file),entry,expectedCode,Buffer.from(expected).toString('base64'),filter].join('\t'));
}
for (const c of classes) addCase(`original-${String(classes.indexOf(c)+1).padStart(2,'0')}`,JAR,c.entry,'ok',expectedRows(parsed.get(c.entry),true),'short');
for (const mode of ['without-parameters','with-parameters']) {
  for (const file of fs.readdirSync(full(`${BUILD}/${mode}`)).filter(n=>n.endsWith('.class')).sort()) {
    const p=`${BUILD}/${mode}/${file}`,bytes=get(p),c=parseClass(bytes);
    fixtureInventory.push({path:p,bytes:bytes.length,sha256:hash(bytes),owner:c.owner,
      methods:c.methods.filter(m=>m.attributes.some(a=>a.name.includes('ParameterAnnotations'))).map(c.methodData)});
    addCase(`${mode}-${file}`,p,'-','ok',expectedRows(c));
  }
}
const withInventory=fixtureInventory.filter(f=>f.path.includes('/with-parameters/'));
const enumMethod=withInventory.find(f=>f.owner==='ParameterFixtures$EnumCase').methods.find(m=>m.name==='<init>');
assert.deepEqual(enumMethod.method_parameters.map(p=>p.synthetic),[true,true,false,false]);
checks.push({id:'javac-enum-synthetic-prefix',status:'passed',descriptor:enumMethod.descriptor,flags:enumMethod.method_parameters.map(p=>p.flags)});
const innerMethod=withInventory.find(f=>f.owner==='ParameterFixtures$InnerCase').methods.find(m=>m.name==='<init>');
assert(innerMethod.method_parameters[0].mandated); assert.equal(innerMethod.parameter_tables[0].table.length,3);
checks.push({id:'javac-inner-mandated-prefix',status:'passed',descriptor:innerMethod.descriptor,flags:innerMethod.method_parameters.map(p=>p.flags)});
const localMethod=withInventory.find(f=>f.owner.endsWith('$1LocalCase')).methods.find(m=>m.name==='<init>');
assert.deepEqual(localMethod.method_parameters.map(p=>[p.synthetic,p.mandated]),[[false,true],[false,false],[true,false]]);
assert(localMethod.parameter_tables.every(t=>t.table.length===1));
checks.push({id:'javac-captured-prefix-and-suffix-counterexample-to-right-alignment',status:'passed',descriptor:localMethod.descriptor,
  flags:localMethod.method_parameters.map(p=>p.flags),known_fixture_source_parameter_formal_index:1,right_alignment_would_choose:2});
const wideMethod=withInventory.find(f=>f.owner==='ParameterFixtures').methods.find(m=>m.name==='wide');
assert.deepEqual(wideMethod.parameter_slots.map(p=>p.slot),[0,2,4]);
checks.push({id:'wide-parameters-count-parameters-not-local-slots',status:'passed',descriptor:wideMethod.descriptor,slots:wideMethod.parameter_slots.map(p=>p.slot)});

fs.mkdirSync(full(`${BUILD}/mutants`));
const base=get(`${BUILD}/with-parameters/ParameterFixtures$Plain.class`);
function mutateTable(bytes, visibility, keep, rawPayload=null) {
  const c=parseClass(bytes),m=c.methods.find(m=>m.name==='<init>');
  const attr=m.attributes.find(a=>a.name===`Runtime${visibility}ParameterAnnotations`); assert(attr);
  if(rawPayload) return replaceAttribute(bytes,attr,rawPayload);
  const payload=attr.data, slices=[]; let off=1;
  for(let i=0;i<payload[0];++i) {const start=off,count=payload.readUInt16BE(off);off+=2;for(let a=0;a<count;++a){assert.equal(payload.readUInt16BE(off+2),0);off+=4;}slices.push(payload.subarray(start,off));}
  assert.equal(off,payload.length); return replaceAttribute(bytes,attr,Buffer.concat([Buffer.from([keep.length]),...keep.map(i=>slices[i])]));
}
const mutants=[];
for(const [name,visible,invisible] of [
  ['prefix-only',[0],[0]],['suffix-only',[2],[2]],['interior-empty',[1],[1]],
  ['different-visible-invisible-lengths',[0],[0,2]],['visible-empty-table',[],[0,1,2]],
  ['both-empty-tables',[],[]]]) {
  mutants.push({name,bytes:mutateTable(mutateTable(base,'Visible',visible),'Invisible',invisible),expected:'ok'});
}
const short=mutants[0].bytes;
for (const [name,slot,flag] of [['synthetic-first',0,0x1000],['synthetic-middle',1,0x1000],['synthetic-last',2,0x1000],['mandated-first',0,0x8000]]) {
  const c=parseClass(short),m=c.methods.find(m=>m.name==='<init>'),a=m.attributes.find(a=>a.name==='MethodParameters'),data=Buffer.from(a.data);
  for(let i=0;i<data[0];++i)data.writeUInt16BE(i===slot?flag:0,1+i*4+2);
  mutants.push({name,bytes:replaceAttribute(short,a,data),expected:'ok'});
}
mutants.push({name:'visible-too-many-parameters',bytes:mutateTable(base,'Visible',[],Buffer.from([4,0,0,0,0,0,0,0,0])),expected:'parameter_count'});
mutants.push({name:'truncated-visible-table',bytes:mutateTable(base,'Visible',[],Buffer.from([1])),expected:'truncated'});
mutants.push({name:'invisible-too-many-parameters',bytes:mutateTable(base,'Invisible',[],Buffer.from([4,0,0,0,0,0,0,0,0])),expected:'parameter_count'});
assert(mutants.find(m=>m.name==='prefix-only').bytes.equals(mutants.find(m=>m.name==='suffix-only').bytes));
checks.push({id:'two-distinct-shortening-histories-give-identical-bytes',status:'passed',
  histories:['keep original formal index 0','keep original formal index 2'],
  class_sha256:hash(mutants[0].bytes),boundary:'Structural counterexample only. No assertion of a particular original producer history or JVM verification.'});
for(const mutant of mutants) {
  const file=`${BUILD}/mutants/${mutant.name}.class`; fs.writeFileSync(full(file),mutant.bytes,{flag:'wx'});
  const expected=mutant.expected==='ok'?expectedRows(parseClass(mutant.bytes)):'';
  addCase(`mutant-${mutant.name}`,file,'-',mutant.expected,expected);
  fixtureInventory.push({path:file,bytes:mutant.bytes.length,sha256:hash(mutant.bytes),expected_parser_status:mutant.expected});
}
fs.writeFileSync(full(`${REL}/regression-plan.tsv`),plan.join('\n')+'\n',{flag:'wx'});
put('synthetic-inventory.json',{schema_version:1,fixtures:fixtureInventory,structural_checks:checks});
command('parser-regressions',`${JDK}/java.exe`,['-Xmx256m','-cp',full(`${BUILD}/tool-classes`),'ParameterRegression',full(`${REL}/regression-plan.tsv`),full(`${REL}/regression-results.json`)]);
// javap receives only synthetic files: original literal constants are not exported.
const disassembly=command('synthetic-javap',`${JDK}/javap.exe`,['-p','-v',full(`${BUILD}/with-parameters/ParameterFixtures$EnumCase.class`),full(`${BUILD}/with-parameters/ParameterFixtures$InnerCase.class`),full(`${BUILD}/with-parameters/ParameterFixtures$1LocalCase.class`),full(`${BUILD}/mutants/synthetic-middle.class`)]);
assert(disassembly.stdout.includes('MethodParameters:'));assert(disassembly.stdout.includes('mandated'));assert(disassembly.stdout.includes('synthetic'));
const after=protectedPaths.map(fingerprint); assert.deepEqual(after,before);put('protected-after.json',after);
const tests=json(`${REL}/regression-results.json`);assert.equal(tests.failed,0);
const counts={existing_index_parsed_classes:report.counters.parsed_classes,existing_index_parameter_annotations:report.counters.parameter_annotations,
  shortened_annotation_rows:rows.length,selected_original_classes:classes.length,selected_original_constructors:roles.length,
  shortened_parameter_attributes:tables.length,selected_method_parameters_attributes:roles.filter(r=>r.method_parameters_present).length,
  selected_local_variable_tables:classes.flatMap(c=>c.methods).filter(m=>m.code.local_variables.length>0).length,
  enum_classes:classes.filter(c=>c.flags&0x4000).length,enum_constructors:roles.filter(r=>r.proof.classification==='enum_name_ordinal_prefix').length,
  enum_annotation_rows:ambiguous.filter(r=>r.structural_classification==='enum_name_ordinal_prefix').length,
  direct_enum_constructor_proofs:roles.filter(r=>r.proof.call_chain?.length===1).length,
  delegated_enum_constructor_proofs:roles.filter(r=>r.proof.call_chain?.length>1).length,
  enclosing_instance_classes:classes.filter(c=>!(c.flags&0x4000)).length,
  enclosing_instance_constructors:roles.filter(r=>r.proof.classification==='nonstatic_member_outer_instance_prefix').length,
  enclosing_instance_annotation_rows:ambiguous.filter(r=>r.structural_classification==='nonstatic_member_outer_instance_prefix').length,
  signature_suffix_corroborations:roles.filter(r=>r.signature_erasure_matches_after_prefix===true).length,
  proven_alignment_rows:0,ambiguous_alignment_rows:ambiguous.length,
  fresh_parser_regression_cases:tests.passed,original_class_regression_cases:classes.length,
  synthetic_parser_regression_cases:tests.passed-classes.length,synthetic_structural_checks:checks.length,
  protected_files_unchanged:after.length};
const inputs=[...before,...[process.execPath,`${JDK}/java.exe`,`${JDK}/javac.exe`,`${JDK}/javap.exe`].map(fingerprint),
  fingerprint(`${REL}/reproduce.cjs`),fingerprint(`${REL}/tests/ParameterRegression.java`),fingerprint(`${REL}/tests/ParameterFixtures.java`)];
put('input-hashes.json',inputs);
const result={schema_version:1,task:40,status:'COMPLETE_BOUNDED_ORIGINAL_AMBIGUITY_AND_SYNTHETIC_REGRESSION',counts,
  new_proof_obtained:true,new_original_annotation_alignment_proof_obtained:false,
  proof_scope:['17 original classes matched the existing per-class SHA-256 coverage records.',
    '22 enum constructor prefix roles and 3 enclosing-instance prefix roles established from exact original metadata/bytecode.',
    'No original shortened-table annotation row promoted to a formal parameter.',
    'Fresh unchanged-parser regressions and controlled compiler metadata expose prefix/suffix omission ambiguity.'],
  original_jar:{path:JAR,sha256:hash(jarBytes),bytes:jarBytes.length,selected_classes_inflated:classes.length},
  artifacts:{resolved:`${REL}/resolved.json`,ambiguous:`${REL}/ambiguous.json`,tables:`${REL}/parameter-tables.json`,
    role_proofs:`${REL}/constructor-role-proofs.json`,original_evidence:`${REL}/constructor-evidence.json`,
    tests:`${REL}/regression-results.json`,synthetic_evidence:`${REL}/synthetic-inventory.json`,input_hashes:`${REL}/input-hashes.json`},
  commands:commands.map(c=>({label:c.label,executable:c.executable,arguments:c.arguments,exit_code:c.exit_code})),
  boundaries:['The original producer/obfuscator omission policy is unknown. Synthetic/mandated MethodParameters flags are absent for all 25 original target constructors.',
    'Hidden-prefix bytecode roles and Signature suffixes do not encode annotation-table-to-descriptor correspondence.',
    'Conditional conventional candidates and order-preserving candidate ranges are explanatory only; mappings remain null.',
    'Only existing nonempty shortened-table rows were selected. No full-JAR scan for empty shortened attributes was performed.',
    'The custom reader is a bounded static evidence extractor, not a full JVM verifier. Synthetic mutants are parser inputs, not asserted executable classes.',
    'No original or fixture class was defined, initialized or executed. Only tooling/test code ran.',
    'No shared parser/index/admission edits, network, native execution, nested agents or dependency installation.'],
  next_action:'Retain parameter_attribute[n]. Require independently authenticated producer rules or original source/metadata directly binding each table entry before resolving any original row.'};
put('result.json',result);console.log(JSON.stringify({status:result.status,counts},null,2));
