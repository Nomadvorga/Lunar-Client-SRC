/* PROTOTYPE: metadata/source inspection only. Never emits Java or class bytes. */
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const OUT = __dirname;
const ROOT = path.resolve(OUT, '../../../..');
const BASE = 'decompiled/roundtrip-candidates/';
const pins = new Map();
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const eq = (a, b) => JSON.stringify(a) === JSON.stringify(b);
function read(rel) {
  const absolute = path.resolve(ROOT, rel);
  if (!absolute.startsWith(ROOT + path.sep)) throw new Error('Read outside repository');
  const bytes = fs.readFileSync(absolute);
  pins.set(rel, { path: rel, bytes: bytes.length, sha256: sha(bytes) });
  return bytes.toString('utf8');
}
const json = rel => JSON.parse(read(rel).replace(/^\uFEFF/, ''));
function save(name, value) {
  if (!/^[a-z0-9-]+\.json$/.test(name)) throw new Error('Output must be local JSON');
  fs.writeFileSync(path.join(OUT, name), JSON.stringify(value, null, 2) + '\n');
}

// Deliberately narrow ASCII lexer; this is not a Java grammar or a source editor.
function maskJava(source) {
  if (/[^\x00-\x7f]/.test(source)) throw new Error('Non-ASCII source unsupported');
  if (/\\u+[0-9a-fA-F]{4}/.test(source)) throw new Error('Unicode escapes unsupported');
  const chars = source.split('');
  let i = 0;
  const hide = (a, b) => { for (let k = a; k < b; k++) if (chars[k] !== '\r' && chars[k] !== '\n') chars[k] = ' '; };
  while (i < source.length) {
    const start = i;
    if (source.startsWith('//', i)) {
      while (i < source.length && source[i] !== '\n') i++;
      hide(start, i);
    } else if (source.startsWith('/*', i)) {
      const end = source.indexOf('*/', i + 2);
      if (end < 0) throw new Error('Unterminated comment');
      i = end + 2; hide(start, i);
    } else if (source[i] === '"' || source[i] === "'") {
      if (source.startsWith('"""', i)) throw new Error('Text blocks unsupported');
      const quote = source[i++]; let closed = false;
      while (i < source.length) {
        if (source[i] === '\n' || source[i] === '\r') throw new Error('Newline in literal');
        if (source[i] === '\\') { i += 2; continue; }
        if (source[i++] === quote) { closed = true; break; }
      }
      if (!closed) throw new Error('Unterminated literal');
      hide(start, i);
    } else i++;
  }
  return chars.join('');
}
function scan(source) {
  const masked = maskJava(source);
  if (/\b(?:new|enum|interface|record)\b/.test(masked)) throw new Error('Allocation or non-class declaration unsupported');
  const tokens = [...masked.matchAll(/[A-Za-z_$][A-Za-z0-9_$]*|[^\s]/g)].map(m => ({ text: m[0], at: m.index }));
  let depth = 0; const stack = []; const pairs = new Map();
  for (let i = 0; i < tokens.length; i++) {
    const t = tokens[i]; t.depth = depth;
    if (t.text === '{') { stack.push(i); depth++; }
    if (t.text === '}') { if (!stack.length) throw new Error('Unbalanced braces'); depth--; pairs.set(stack.pop(), i); }
  }
  if (depth) throw new Error('Unbalanced braces');
  const classes = [];
  for (let i = 0; i < tokens.length; i++) {
    const t = tokens[i];
    if (t.text !== 'class' || tokens[i - 1]?.text === '.') continue;
    if (t.depth > 1) throw new Error('Local/deeper class unsupported');
    const name = tokens[i + 1]?.text;
    if (!/^[A-Za-z_$][A-Za-z0-9_$]*$/.test(name || '')) throw new Error('Missing class name');
    let open = i + 2;
    while (open < tokens.length && tokens[open].text !== '{') open++;
    const close = pairs.get(open);
    if (close === undefined) throw new Error('Missing class body');
    const start = source.lastIndexOf('\n', t.at) + 1;
    classes.push({ name, depth: t.depth, start, classToken: t.at, end: tokens[close].at + 1, open, close, header: masked.slice(start, tokens[open].at) });
  }
  const outers = classes.filter(c => c.depth === 0);
  if (outers.length !== 1) throw new Error('Require exactly one top-level owner');
  const outer = outers[0], members = classes.filter(c => c.depth === 1);
  if (members.length < 2 || members.length > 6) throw new Error('Require 2..6 direct named members');
  if (new Set(members.map(m => m.name)).size !== members.length) throw new Error('Duplicate member');
  for (const m of members) {
    const header = new RegExp('^[ \\t]*public\\s+static\\s+class\\s+' + m.name + '\\s+extends\\s+' + outer.name + '\\s*$');
    if (!header.test(m.header)) throw new Error('Require plain public static subclass header');
    let previous = m.open;
    while (previous >= 0 && tokens[previous].at >= m.start) previous--;
    if (previous < 0) throw new Error('Missing previous member boundary');
    const boundary = tokens[previous];
    if (!((boundary.text === ';' && boundary.depth === 1) ||
      (boundary.text === '}' && boundary.depth === 2) ||
      (boundary.text === '{' && boundary.depth === 0))) throw new Error('Attached annotation or unsupported preceding member');
    const previousEnd = tokens[previous].at + tokens[previous].text.length;
    if (!/^\s*$/.test(source.slice(previousEnd, m.start))) throw new Error('Attached comment/annotation unsupported');
  }
  for (let i = 1; i < members.length; i++) {
    if (!/^\s*$/.test(source.slice(members[i - 1].end, members[i].start))) throw new Error('Interleaved member or comment unsupported');
  }
  if (!/^\s*$/.test(source.slice(members.at(-1).end, tokens[outer.close].at))) throw new Error('Member after nested block unsupported');
  return {
    outer: outer.name,
    lexicalOrder: members.map(m => m.name),
    members: members.map(m => ({ name: m.name, startUtf16: m.start, endUtf16Exclusive: m.end,
      startByte: Buffer.byteLength(source.slice(0, m.start)), endByteExclusive: Buffer.byteLength(source.slice(0, m.end)),
      startLine: source.slice(0, m.start).split('\n').length, endLine: source.slice(0, m.end).split('\n').length,
      blockSha256: sha(source.slice(m.start, m.end)) })),
    prefixSha256: sha(source.slice(0, members[0].start)),
    suffixSha256: sha(source.slice(members.at(-1).end)),
    gapSha256: members.slice(1).map((m, i) => sha(source.slice(members[i].end, m.start))),
    qualification: 'Spans and lexical ordering only; no compilation or semantic equivalence proof.'
  };
}
function permutations(items) {
  if (!items.length) return [[]];
  return items.flatMap((item, i) => permutations(items.filter((_, k) => k !== i)).map(p => [item, ...p]));
}
function propose(owner, inspection, original, candidate) {
  const names = inspection.lexicalOrder;
  if ([...original.innerClasses, ...candidate.innerClasses].some(x => x.outer !== owner)) throw new Error('External InnerClasses entries unsupported for new proposals');
  const ownInner = snapshot => snapshot.innerClasses.filter(x => x.outer === owner);
  const directNest = snapshot => snapshot.nestMembers.map(n => {
    if (!n.startsWith(owner + '$') || n.slice(owner.length + 1).includes('$')) throw new Error('Non-flat nest unsupported');
    return n.slice(owner.length + 1);
  });
  const wanted = directNest(original), emitted = directNest(candidate);
  const tupleKey = x => JSON.stringify(x);
  const sameSet = (a, b) => a.length === b.length && new Set(a).size === a.length && new Set(b).size === b.length && a.every(x => b.includes(x));
  if (!sameSet(names, wanted) || !sameSet(names, emitted)) throw new Error('Nest/member set differs');
  if (!sameSet(original.innerClasses.map(tupleKey), candidate.innerClasses.map(tupleKey))) throw new Error('InnerClasses tuples differ beyond order');
  if (!eq(ownInner(original).map(x => x.inner), wanted) || !eq(ownInner(candidate).map(x => x.inner), emitted)) throw new Error('Inner/nest order disagreement');
  if (!eq([...names].reverse(), emitted)) throw new Error('Saved emission contradicts reverse lexical calibration');
  const choices = permutations(names).filter(p => eq([...p].reverse(), wanted));
  if (choices.length !== 1) throw new Error('Not a unique calibrated proposal');
  return { currentLexicalOrder: names, savedCandidateOrder: emitted, originalOrder: wanted,
    proposedLexicalOrder: choices[0], currentSlotToProposedSlotSequence: choices[0].map(n => names.indexOf(n) + 1),
    permutationsEnumerated: permutations(names).length, proposals: choices.length,
    status: 'PROPOSED_UNCOMPILED', mapping: 'Observed flat javac reverse-lexical calibration; not a Java/JVM guarantee.' };
}
const pointer = (file, p) => ({ path: file, jsonPointer: p });
function rowAt(report, entry) {
  const index = report.results.findIndex(r => r.entry === entry);
  if (index < 0) throw new Error('Saved report missing ' + entry);
  return { row: report.results[index], index };
}
function inspectRepository() {
  read(BASE + 'acceleration-research-v1/README.md');
  const tests = json(BASE + 'acceleration-research-v1/03-declaration-order/test-results.json');
  assert.equal(tests.failed, 0);
  read(BASE + 'acceleration-research-v1/03-declaration-order/inspect-order.cjs');
  read(BASE + 'acceleration-research-v1/03-declaration-order/test-order.cjs');
  read(BASE + 'acceleration-research-v1/03-declaration-order/initial-test-failure.json');
  const strictFile = BASE + 'events-payload-v8/evidence/03-frames-strict-full.json';
  const physicalFile = BASE + 'events-payload-v8/evidence/03-frames-bytecode.json';
  const strict = json(strictFile), physical = json(physicalFile);
  const inputFile = BASE + 'events-payload-v8/evidence/03-inputs.json';
  const inputs = json(inputFile);
  const closureFile = BASE + 'events-payload-v8/evidence/closure-and-strict-audit.json';
  const closures = json(closureFile);
  const stageReports = Object.fromEntries(['raw', 'types', 'frames'].map(stage => [stage, stage === 'frames' ? physical : json(BASE + `events-payload-v8/evidence/03-${stage}-bytecode.json`)]));
  assert.equal(strict.selected_scope_matches, false);
  assert.equal(strict.results.length, 55);
  assert.equal(new Set(strict.results.map(r => r.entry)).size, 55);
  assert.deepEqual([...inputs.expectedEntries].sort(), physical.results.map(r => r.entry).sort());
  const proposed = [];
  for (const [i, s] of strict.results.entries()) {
    if (s.status !== 'MISMATCH') continue;
    const { row: p, index: pi } = rowAt(physical, s.entry);
    const diffs = p.strictParserSupplement.allDifferences;
    if (diffs.length !== 2 || !eq(diffs.map(d => d.fact).sort(), ['class/InnerClasses', 'class/NestMembers'])) continue;
    const owner = s.entry.slice(0, -6);
    const sourcePath = BASE + 'events-payload-v8/sources/' + owner + '.java';
    const source = read(sourcePath), inspection = scan(source);
    const ci = closures.closures.findIndex(c => c.owner === owner);
    const closure = closures.closures[ci];
    assert.ok(closure && closure.completeOriginalNestedClosure);
    assert.equal(sha(source), closure.sourceSha256);
    const compilerPath = BASE + 'events-payload-v8/compiler-input-v2/' + owner + '.java';
    const ii = inputs.sources.findIndex(x => x.path === compilerPath);
    const compilerSource = read(compilerPath);
    assert.equal(sha(compilerSource), inputs.sources[ii].sha256);
    assert.equal(source, compilerSource);
    const stageEvidence = Object.entries(stageReports).map(([stage, report]) => {
      const { row: r, index } = rowAt(report, s.entry);
      return { stage, reference: pointer(BASE + `events-payload-v8/evidence/03-${stage}-bytecode.json`, '/results/' + index),
        allDifferenceCount: r.strictParserSupplement.allDifferenceCount,
        differenceFacts: r.strictParserSupplement.allDifferences.map(d => d.fact),
        originalSha256: r.originalSha256, candidateSha256: r.candidateSha256 };
    });
    for (const e of stageEvidence) assert.deepEqual(e.differenceFacts.sort(), ['class/InnerClasses', 'class/NestMembers']);
    const closureRows = closure.expectedEntries.map(entry => {
      const { row, index } = rowAt(strict, entry);
      return { entry, savedStatus: row.status, reference: pointer(strictFile, '/results/' + index) };
    });
    proposed.push({ owner, sourcePath, sourceSha256: sha(source), compilerSourceIdentical: true,
      inspection, proposal: propose(owner, inspection, p.originalSnapshot, p.candidateSnapshot),
      savedOriginalInnerClasses: p.originalSnapshot.innerClasses, savedCandidateInnerClasses: p.candidateSnapshot.innerClasses,
      closure: closureRows, stageEvidence,
      evidence: [pointer(strictFile, '/results/' + i), pointer(physicalFile, '/results/' + pi + '/strictParserSupplement'),
        pointer(closureFile, '/closures/' + ci), pointer(inputFile, '/sources/' + ii)] });
  }
  assert.equal(proposed.length, 5);
  const historical = [];
  for (const version of [6, 7]) {
    const changeFile = BASE + `events-payload-v${version}/evidence/${version === 6 ? 'source-changes' : '03-source-changes'}.json`;
    const changes = json(changeFile), changeRows = changes.changedUnits || changes.changed;
    const reportFile = BASE + `events-payload-v${version}/evidence/03-frames-bytecode.json`;
    const report = json(reportFile);
    const fullStrictFile = BASE + `events-payload-v${version}/evidence/03-frames-strict${version === 7 ? '-full' : ''}.json`;
    const fullStrict = json(fullStrictFile);
    assert.equal(fullStrict.selected_scope_matches, true);
    const compileFile = BASE + `events-payload-v${version}/evidence/03-${version === 6 ? 'new-scope-' : ''}compile-result.json`;
    const compileResult = json(compileFile);
    assert.equal(compileResult.exitCode, 0);
    for (const [i, change] of changeRows.entries()) {
      const beforePath = change.beforeSource || change.before, afterPath = change.afterSource || change.after;
      const before = read(beforePath), after = read(afterPath);
      assert.equal(sha(before), change.beforeSha256); assert.equal(sha(after), change.afterSha256);
      const bi = scan(before), ai = scan(after);
      const { row: p, index } = rowAt(report, change.owner + '.class');
      assert.equal(p.strictParserSupplement.allDifferenceCount, 0);
      assert.deepEqual(ai.lexicalOrder, [...bi.lexicalOrder].reverse());
      assert.deepEqual(ai.members.map(x => [x.name, x.blockSha256]).sort(), bi.members.map(x => [x.name, x.blockSha256]).sort());
      const target = p.originalSnapshot.nestMembers.map(n => n.slice(change.owner.length + 1));
      assert.deepEqual([...ai.lexicalOrder].reverse(), target);
      assert.deepEqual(p.originalSnapshot.innerClasses, p.candidateSnapshot.innerClasses);
      const savedClosure = fullStrict.results.map((r, index) => ({ ...r, index })).filter(r => r.entry === change.owner + '.class' || r.entry.startsWith(change.owner + '$'));
      assert.equal(savedClosure.length, ai.members.length + 1);
      assert.ok(savedClosure.every(r => r.status === 'MATCH'));
      historical.push({ version, owner: change.owner, beforePath, afterPath,
        beforeSha256: sha(before), afterSha256: sha(after), beforeInspection: bi, afterInspection: ai,
        finalOriginalAndCandidateNestOrder: target,
        finalOriginalAndCandidateInnerClasses: p.originalSnapshot.innerClasses,
        savedFinalDifferenceCount: 0, savedFullScopeMatches: true,
        savedFullScopeClassCount: fullStrict.selected,
        savedCompilerExit: compileResult.exitCode,
        savedClosure: savedClosure.map(r => ({ entry: r.entry, status: r.status, reference: pointer(fullStrictFile, '/results/' + r.index) })),
        otherRepair: version === 7 && i === 0 ? 'Also changed outer equals primitive comparison control flow; not an isolated declaration-only historical trial.' : null,
        evidence: [pointer(changeFile, '/' + (version === 6 ? 'changedUnits' : 'changed') + '/' + i),
          pointer(reportFile, '/results/' + index), pointer(fullStrictFile, '/selected_scope_matches'), pointer(compileFile, '/exitCode')] });
    }
  }
  const orderOwners = new Set(proposed.map(p => p.owner));
  const nonOrder = strict.results.filter(r => r.status === 'MISMATCH' && !orderOwners.has(r.entry.slice(0, -6)));
  assert.equal(nonOrder.length, 1);
  const excluded = nonOrder[0].entry.slice(0, -6);
  const incoming = [];
  for (const [i, row] of physical.results.entries()) for (const side of ['originalSnapshot', 'candidateSnapshot']) {
    function visit(value, p) {
      if (typeof value === 'string' && value.includes(excluded) && row.entry !== excluded + '.class') incoming.push({ entry: row.entry, value, reference: pointer(physicalFile, `/results/${i}/${side}${p}`) });
      else if (Array.isArray(value)) value.forEach((x, i) => visit(x, p + '/' + i));
      else if (value && typeof value === 'object') Object.entries(value).forEach(([k, x]) => visit(x, p + '/' + k));
    }
    visit(row[side], '');
  }
  const optionalFile = BASE + 'events-payload-v8/subset-04-registration.json', optional = json(optionalFile);
  const optionalEntries = new Set(optional.entries);
  const brokenEdges = [];
  for (const [i, row] of physical.results.entries()) if (optionalEntries.has(row.entry)) {
    const sup = row.candidateSnapshot.super;
    if (inputs.expectedEntries.includes(sup + '.class') && !optionalEntries.has(sup + '.class')) brokenEdges.push({ from: row.entry, to: sup + '.class',
      reference: pointer(physicalFile, '/results/' + i + '/candidateSnapshot/super') });
  }
  const retainedInputs = inputs.sources.filter(s => !s.path.endsWith('/' + excluded + '.java'));
  assert.equal(retainedInputs.length, 40);
  const sourceMentions = [];
  const excludedDot = excluded.replaceAll('/', '.');
  for (const input of retainedInputs) {
    const text = read(input.path); assert.equal(sha(text), input.sha256);
    if (text.includes(excludedDot)) sourceMentions.push(input.path);
  }
  const { row: residual, index: residualIndex } = rowAt(physical, excluded + '.class');
  const observations = {
    schema: 'declaration-order-research-v1', status: 'RESEARCH_ONLY_NO_PROMOTION',
    agent: '03 of exactly fifteen', date: '2026-11-30',
    scope: 'Sealed events-payload-v8 plus historical accepted events-payload-v6/v7 saved evidence',
    acceptedNewIdentities: 0, compilerInvocations: 0, oracleInvocations: 0, clientSourceWrites: 0,
    prototype: 'inspect-order.cjs; metadata-only spans and permutation proposals',
    actualPrototypeExecution: { runtime: process.version,
      commands: ['node decompiled/roundtrip-candidates/acceleration-research-v1/03-declaration-order/test-order.cjs',
        'node decompiled/roundtrip-candidates/acceleration-research-v1/03-declaration-order/inspect-order.cjs'],
      finalSyntheticTests: { passed: tests.passed, failed: tests.failed, reference: { path: BASE + 'acceleration-research-v1/03-declaration-order/test-results.json' } },
      repositoryInspectionAssertions: 'Passed: five historical repairs, five unique proposals, 17 family classes, 12 unpromoted nested matches, 40 retained units, no saved incoming reference to excluded singleton, one old broken superclass edge.' },
    currentBaseline: { distinctStructurallyConfirmed: 453, ordinary: 254, adapted: 199,
      reference: { path: BASE + 'acceleration-research-v1/README.md', lines: [36, 41] }, overallReadiness: 'unknown' },
    savedV8Scope: { selected: strict.selected, matched: strict.matched, mismatched: strict.mismatched,
      unresolved: strict.unresolved, selectedScopeMatches: false, compilerExit: json(BASE + 'events-payload-v8/evidence/03-compile-result.json').exitCode,
      reference: pointer(strictFile, '/') },
    observedCalibration: { repairedHistoricalOwners: historical.length, reverseLexicalRelationObserved: true,
      guarantee: 'Only the inspected flat named-member cases under the saved toolchain; not language-specified ordering.' },
    historical, proposed,
    residualNonOrderFailure: { owner: excluded, reference: pointer(physicalFile, '/results/' + residualIndex + '/strictParserSupplement'),
      allDifferenceCount: residual.strictParserSupplement.allDifferenceCount,
      differenceFacts: residual.strictParserSupplement.allDifferences.map(d => d.fact),
      status: 'NOT_ADDRESSED_BY_ORDER_PERMUTATION' },
    closurePlanning: {
      proposedOrderOnlyFamilies: proposed.length, proposedOrderOnlyFamilyClasses: proposed.reduce((n, p) => n + p.closure.length, 0),
      nestedPreviouslyMatchRowsWithinThoseFamilies: proposed.reduce((n, p) => n + p.closure.filter(r => r.savedStatus === 'MATCH').length, 0),
      fullOriginalScope: { units: 41, classes: 55, status: 'Still has a known non-order failure; no new result measured.' },
      minimalFollowupScopeHypothesis: { units: 40, classes: 54, excludeOwner: excluded,
        retainEveryOtherScope03Owner: true, compilerProved: false, strictProved: false,
        incomingExcludedOwnerStringReferencesInSavedOriginalAndCandidateSnapshots: incoming,
        retainedSourceFullyQualifiedMentionsOfExcludedOwner: sourceMentions,
        limitation: 'Snapshot/string preflight only: not complete constant-pool, annotations, transitive donor ABI, imports/name-resolution, reflection, runtime or whole-client closure proof.' },
      oldOptionalSubset: { sourceUnits: optional.sourceUnitCount, classes: optional.expectedClassCount,
        brokenRetainedSuperclassEdges: brokenEdges, compilerFailure: { path: BASE + 'events-payload-v8/evidence/04-compile-stderr.log', lines: [1, 12] },
        qualification: 'Complete nested source closures did not ensure selected-source dependency closure.' }
    },
    rankedActions: [
      { rank: 1, status: 'PROPOSED_ONLY', action: 'Coordinator reviews exact five permutations, creates a NEW versioned source scope outside sealed inputs, and authorizes a fresh bounded experiment.' },
      { rank: 2, status: 'PROPOSED_ONLY', action: 'Predeclare the 40-unit/54-class hypothesis excluding only entity-search; retain repaired base ICOIIRIRRICCHHCCHRIHCHIROCOOHO and its retained dependent.' },
      { rank: 3, status: 'PROPOSED_ONLY', action: 'Pin source/block/toolchain/donor closure, compile full selected closure, retain all stages, compare every emitted class using unchanged strict policy; no partial promotion.' },
      { rank: 4, status: 'DEFERRED', action: 'Investigate entity-search instruction-owner/control-flow repair separately; do not fold it into declaration-order evidence.' }
    ],
    guardrailSpecification: [
      'No automatic source write, class write, acceptance record or sealed-tree edit; output proposals only.',
      'Require unchanged source SHA, expected owner, complete owner/nest closure, identical member-name sets and exact InnerClasses tuples before proposing.',
      'Allow only contiguous trailing plain public static subclasses of the same outer; reject non-flat nests, local/anonymous/enum/record/interface cases, attached comments/annotations, Unicode escapes, external InnerClasses entries and unsupported lexer syntax.',
      'On future real source edits, move exact raw declaration spans with their contents; retain each block SHA and all external prefix/suffix/gap bytes; hash every untouched source unit.',
      'Do not reorder fields, methods, initializers, enum constants, annotations or classfile attributes. Keep nested field initializers within their original class.',
      'Fresh output directory, exact source list, empty sourcepath, no implicit compilation, pinned JDK/options/namespace bridge/dependencies; exclude every selected target original from lookup and prohibit stale output reuse.',
      'Require expected owner set == complete actual emitted owner set at raw/type/frame stages; preserve every nested output, including ones with prior MATCH.',
      'Check source-level retained-to-removed references and donor ABI closure before compile; nested-completeness alone is insufficient.',
      'Run frozen strict verifier on all outputs; fail scope for compiler error, extra/missing class, MISMATCH, UNRESOLVED, unsupported attribute or policy drift. Preserve all differences, not a capped console excerpt.',
      'Compare all class facts, including InnerClasses tuples and order, NestMembers/Host, code/instruction owners, frames, field/method order, access, signatures, annotations, attributes, bootstrap/linkage metadata and sibling classes.',
      'Any candidate-only type/frame adaptation remains separately versioned, fully retained and provenance-bound; never graft original metadata/code/frames or weaken verification.',
      'Record raw order-only status separately from final adapted full-scope status; only coordinator can decide acceptance and cumulative deduplication.'
    ],
    actualInspectionFailure: { command: 'python - (read-only JSON inspection)', result: 'Windows Python alias unavailable; exit 1; no script executed or file created. Switched to installed Node.' },
    prototypeDevelopmentFailure: { command: 'node .../03-declaration-order/test-order.cjs', initialPassed: 21, initialFailed: 1,
      failedTest: 'Attached annotation rejects', fix: 'Require a true previous direct-member boundary before accepting a declaration span.',
      reference: { path: BASE + 'acceleration-research-v1/03-declaration-order/initial-test-failure.json' } },
    limitations: ['No proposed v8 permutation compiled or compared.', 'No original source-text identity, behavioral equivalence or JVM/runtime readiness proved.',
      'Historical final passes include explicit namespace/frame adaptations; v7 position/rotation also has an equals repair.',
      'Metadata-only inspection uses saved reports, not a fresh original/archive/parser measurement.', 'No performance speedup measured.'],
    inputPins: [...pins.values()].sort((a, b) => a.path.localeCompare(b.path))
  };
  assert.equal(observations.closurePlanning.proposedOrderOnlyFamilyClasses, 17);
  assert.equal(observations.closurePlanning.nestedPreviouslyMatchRowsWithinThoseFamilies, 12);
  assert.equal(incoming.length, 0); assert.equal(sourceMentions.length, 0); assert.equal(brokenEdges.length, 1);
  save('result.json', observations);
  return { proposedOwners: proposed.length, historicalRepairsInspected: historical.length,
    familyClasses: 17, existingNestedMatchesNotPromoted: 12, proposedFollowup: '40 sources / 54 classes; uncompiled',
    savedBrokenSubsetEdges: brokenEdges.length, inputPins: pins.size, acceptedNewIdentities: 0 };
}
module.exports = { maskJava, scan, propose, permutations, inspectRepository };
if (require.main === module) console.log(JSON.stringify(inspectRepository(), null, 2));
