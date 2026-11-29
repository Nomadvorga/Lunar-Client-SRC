/** Metadata-only research prototype. Never reads or loads classfiles or runs Java. */
import { createHash } from 'node:crypto';
import { readFileSync } from 'node:fs';
import { gunzipSync } from 'node:zlib';
import { pathToFileURL } from 'node:url';

export const SCHEMA = 'saved-failure-classifier-v1-prototype';
export const FROZEN_VERIFIER = 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';
const POLICY = 'resolved-class-structure-v1';
const hash = value => createHash('sha256').update(value).digest('hex');
const isObject = x => x !== null && typeof x === 'object' && !Array.isArray(x);
const canonical = x => JSON.stringify(Array.isArray(x) ? x.map(sortObject) : sortObject(x));
function sortObject(x) {
  if (Array.isArray(x)) return x.map(sortObject);
  return isObject(x) ? Object.fromEntries(Object.keys(x).sort().map(k => [k, sortObject(x[k])])) : x;
}
const clipped = x => typeof x === 'string' && x.includes('... [truncated]');
const pointerPart = x => x.replaceAll('~', '~0').replaceAll('/', '~1');
const ref = (artifact, pointer) => ({ ...artifact, pointer: (artifact.pointer ?? '') + pointer });
const requiredString = (x, key) => { if (typeof x?.[key] !== 'string' || !x[key]) throw new Error(`required string: ${key}`); };

/** The embedded [name,descriptor] JSON must be parsed before interpreting slashes. */
export function parseFact(fact) {
  if (typeof fact !== 'string') return null;
  if (fact.startsWith('class/')) return { member_kind: 'class', name: null, descriptor: null, suffix: fact.slice(6) };
  const prefix = /^(method|field)\//.exec(fact);
  if (!prefix || fact[prefix[0].length] !== '[') return null;
  const start = prefix[0].length;
  let quoted = false, escaped = false;
  for (let i = start + 1; i < fact.length; i++) {
    const c = fact[i];
    if (escaped) { escaped = false; continue; }
    if (quoted && c === '\\') { escaped = true; continue; }
    if (c === '"') { quoted = !quoted; continue; }
    if (c === ']' && !quoted) {
      if (fact[i + 1] !== '/') return null;
      try {
        const pair = JSON.parse(fact.slice(start, i + 1));
        if (pair.length !== 2 || pair.some(x => typeof x !== 'string')) return null;
        return { member_kind: prefix[1], name: pair[0], descriptor: pair[1], suffix: fact.slice(i + 2) };
      } catch { return null; }
    }
  }
  return null;
}

function decode(s) { try { return { ok: true, value: JSON.parse(s) }; } catch { return { ok: false }; } }
export function classifyFact(difference) {
  const { fact, original, recompiled } = difference;
  const member = parseFact(fact);
  const valuesClipped = clipped(original) || clipped(recompiled);
  const presence = original === '<absent>' || recompiled === '<absent>';
  const info = { fact, member, original, recompiled, values_clipped: valuesClipped, category: 'UNKNOWN_FACT' };
  if (!member) return info;
  const s = member.suffix;
  if (presence && member.member_kind !== 'class') {
    // This is an absent fact, NOT proof that an entire member is absent.
    info.category = s === 'declaration' ? 'MEMBER_DECLARATION_PRESENCE' : 'MEMBER_FACT_PRESENCE';
    info.underlying_family = s.startsWith('Code/instruction/') ? 'INSTRUCTION' : s === 'Code/StackMapTable' ? 'FRAME' : 'METADATA';
  } else if (s.startsWith('Code/instruction/')) info.category = 'METHOD_INSTRUCTION';
  else if (s === 'Code/StackMapTable') info.category = 'METHOD_FRAME';
  else if (s === 'Code/exception-table') info.category = 'METHOD_EXCEPTION_TABLE';
  else if (s === 'Code/limits') info.category = 'METHOD_CODE_LIMITS';
  else if (s === 'declaration' && member.member_kind !== 'class') {
    const a = decode(original), b = decode(recompiled);
    info.category = a.ok && b.ok && Number.isInteger(a.value) && Number.isInteger(b.value) ? 'MEMBER_ACCESS_FLAGS' : 'MEMBER_DECLARATION';
    if (info.category === 'MEMBER_ACCESS_FLAGS') info.flags = { original: a.value, recompiled: b.value, xor: a.value ^ b.value };
  } else if (s === 'declaration') {
    info.category = 'CLASS_DECLARATION';
    const a = decode(original), b = decode(recompiled);
    if (a.ok && b.ok && Array.isArray(a.value) && Array.isArray(b.value) && a.value.length === 3 && b.value.length === 3 && canonical(a.value.slice(1)) === canonical(b.value.slice(1)) && a.value[0] !== b.value[0]) {
      info.category = 'CLASS_ACCESS_FLAGS';
      info.flags = { original: a.value[0], recompiled: b.value[0], xor: a.value[0] ^ b.value[0] };
    }
  } else if (member.member_kind === 'class' && ['InnerClasses', 'NestMembers', 'PermittedSubclasses'].includes(s)) {
    info.category = 'ORDERED_CLASS_METADATA';
    info.permutation_proven = false;
    if (!valuesClipped) {
      const a = decode(original), b = decode(recompiled);
      if (a.ok && b.ok && Array.isArray(a.value) && Array.isArray(b.value)) {
        const multiset = a => a.map(canonical).sort();
        info.permutation_proven = canonical(a.value) !== canonical(b.value) && canonical(multiset(a.value)) === canonical(multiset(b.value));
        if (info.permutation_proven) info.category = 'ORDERED_CLASS_METADATA_PERMUTATION';
      }
    }
  } else info.category = member.member_kind === 'class' ? 'CLASS_METADATA' : 'MEMBER_METADATA';
  return info;
}

function validateReport(r) {
  const issues = [];
  if (r?.schema_version !== 1 || r?.tool !== 'RecoveredClassVerifier' || r?.policy !== POLICY) issues.push('UNSUPPORTED_REPORT_SCHEMA_OR_POLICY');
  if (!Array.isArray(r?.results) || !Array.isArray(r?.errors) || !Array.isArray(r?.limits)) return [...issues, 'MISSING_REPORT_ARRAYS'];
  if (typeof r.original_jar_sha256 !== 'string' || (r.original_jar_sha256 !== '' && !/^[a-f0-9]{64}$/.test(r.original_jar_sha256))) issues.push('INVALID_ORIGINAL_ARCHIVE_HASH');
  if (!Number.isInteger(r.original_only_count) || r.original_only_count < 0 || (Array.isArray(r.original_only) && r.original_only_count !== r.original_only.length)) issues.push('ORIGINAL_ONLY_COUNT_CONFLICT');
  if (!Number.isInteger(r.selected) || r.selected !== r.results.length) issues.push('SELECTED_ROW_COUNT_CONFLICT');
  const counts = { MATCH: 'matched', MISMATCH: 'mismatched', UNRESOLVED: 'unresolved', ORIGINAL_MISSING: 'original_missing' };
  for (const [status, count] of Object.entries(counts)) if (r[count] !== r.results.filter(x => x?.status === status).length) issues.push(`STATUS_COUNT_CONFLICT:${status}`);
  if (r.errors.some(x => typeof x !== 'string') || r.limits.some(x => typeof x !== 'string')) issues.push('INVALID_ERROR_OR_LIMIT_VALUES');
  const entries = new Set();
  for (const row of r.results) {
    if (!isObject(row)) { issues.push('INVALID_RESULT_ROW'); continue; }
    if (typeof row.entry !== 'string' || !row.entry.endsWith('.class') || row.entry.includes('\\') || row.entry.includes(':') || row.entry.split('/').some(x => x === '..' || x === '.' || x === '') || entries.has(row.entry)) issues.push('INVALID_OR_DUPLICATE_ENTRY');
    entries.add(row.entry);
    if (!Object.hasOwn(counts, row.status) || !Array.isArray(row.differences) || typeof row.reason !== 'string') issues.push('INVALID_RESULT_ROW');
    for (const key of ['original_sha256', 'recompiled_sha256']) if (typeof row[key] !== 'string' || (row[key] !== '' && !/^[a-f0-9]{64}$/.test(row[key]))) issues.push('INVALID_CLASS_HASH');
    if (row.status === 'MISMATCH' && !row.differences?.length) issues.push('MISMATCH_WITHOUT_OBSERVED_FACTS');
    if (row.status !== 'MISMATCH' && row.differences?.length) issues.push('DIFFERENCES_ON_NONMISMATCH');
    if (Array.isArray(row.differences)) for (const d of row.differences) if (!isObject(d) || ![d.fact, d.original, d.recompiled].every(x => typeof x === 'string')) issues.push('INVALID_DIFFERENCE');
  }
  const success = r.results.length > 0 && !r.errors.length && r.results.every(x => x?.status === 'MATCH');
  if (r.selected_scope_matches !== success) issues.push('SELECTED_SCOPE_FLAG_CONFLICT');
  if (r.target_classes_loaded_or_executed !== false) issues.push('TARGET_LOADING_FLAG_NOT_FALSE');
  return [...new Set(issues)];
}

function strict(input) {
  const r = input.report;
  const issues = validateReport(r);
  if (input.verifier_source_sha256 === FROZEN_VERIFIER && Array.isArray(r?.results) && r.results.some(row => row?.differences?.length > 40)) issues.push('FROZEN_NATIVE_REPORT_EXCEEDS_FACT_CAP');
  const output = base(input, 'strict');
  output.integrity_issues = issues;
  if (issues.length) { output.disposition = 'QUARANTINE'; return output; }
  output.disposition = r.selected_scope_matches ? 'OBSERVED_SELECTED_MATCH' : 'OBSERVED_SELECTED_FAILURE';
  output.policy = r.policy;
  output.original_jar_sha256 = r.original_jar_sha256;
  output.report_limits = r.limits;
  output.report_errors = r.errors.map((message, i) => ({ category: 'REPORT_ERROR', message, evidence: ref(input.artifact, `/errors/${i}`) }));
  output.selected_scope_matches = r.selected_scope_matches;
  output.original_only = { count: r.original_only_count, names_present: Array.isArray(r.original_only), verified: false };
  output.rows = r.results.map((row, i) => {
    const pointer = `/results/${i}`;
    const categories = [];
    const facts = row.differences.map((d, n) => {
      const f = { ...classifyFact(d), evidence: ref(input.artifact, `${pointer}/differences/${n}`) };
      f.member_fact_identity = canonical([SCHEMA, input.namespace_id, input.comparison_role, r.policy, r.original_jar_sha256, row.original_sha256, row.entry,
        f.member?.member_kind ?? null, f.member?.name ?? null, f.member?.descriptor ?? null, f.fact]);
      f.exact_signature = hash(canonical([f.member_fact_identity, input.scope_id, input.stage_id,
        row.original_sha256, row.recompiled_sha256, input.artifact.sha256, pointer, n, d]));
      return f;
    });
    let unsupported = null;
    if (row.status === 'UNRESOLVED') {
      const m = /^unsupported (class|field|method|code) attribute (\S+)$/.exec(row.reason);
      if (m) { categories.push('UNSUPPORTED_ATTRIBUTE'); unsupported = { context: m[1], attribute: m[2], side: 'UNKNOWN', member_identity: 'UNKNOWN' }; }
      else if (/^I\/O or tool failure \(/.test(row.reason)) categories.push('ROW_IO_OR_TOOL_FAILURE');
      else if (/unsupported|reserved stack map frame|reserved\/unsupported opcode/.test(row.reason)) categories.push('UNSUPPORTED_OR_INVALID_STRUCTURE');
      else categories.push('UNRESOLVED_PARSE_OR_INPUT');
    } else if (row.status === 'ORIGINAL_MISSING') categories.push('MISSING_EXACT_ORIGINAL');
    else if (row.status === 'MATCH') categories.push('OBSERVED_CLASS_MATCH');
    else categories.push(...facts.map(x => x.category));
    const capPolicyKnown = input.verifier_source_sha256 === FROZEN_VERIFIER;
    const result = {
      entry: row.entry, owner: row.entry.slice(0, -6), status: row.status, reason: row.reason,
      original_sha256: row.original_sha256, recompiled_sha256: row.recompiled_sha256,
      categories: [...new Set(categories)].sort(), unsupported, facts,
      evidence: ref(input.artifact, pointer),
      limits: { frozen_cap_policy_bound: capPolicyKnown, observed_fact_count: facts.length,
        fact_cap: capPolicyKnown ? 40 : null,
        fact_cap_reached_or_unknown: !capPolicyKnown || facts.length >= 40,
        native_fact_set_exhaustive: row.status === 'MISMATCH' && capPolicyKnown && facts.length < 40,
        any_values_clipped: facts.some(x => x.values_clipped),
        unresolved_can_hide_additional_failures: row.status === 'UNRESOLVED',
        parse_failure_side_known: false },
      acceptance_eligible: false,
    };
    result.family_key = canonical([SCHEMA, 'dashboard-only', result.categories]);
    // Exact grouping includes artifact+pointer: clipped prefixes never deduplicate hidden tails.
    result.exact_key = canonical([SCHEMA, input.scope_id, input.comparison_role, input.namespace_id,
      r.policy, r.original_jar_sha256, input.stage_id, row.entry, row.original_sha256,
      row.recompiled_sha256, row.status, row.reason, input.artifact.sha256, pointer, row.differences]);
    result.exact_signature = hash(result.exact_key);
    return result;
  });
  return output;
}

function parseDiagnostics(text, artifact) {
  const lines = text.replace(/\r\n/g, '\n').split('\n');
  const heads = [];
  for (let i = 0; i < lines.length; i++) {
    const m = /^(.*\.java):(\d+):(?:(\d+):)?\s*(error|warning|note):\s*(.*)$/i.exec(lines[i]);
    if (m) heads.push({ i, source_path: m[1], source_line: Number(m[2]), source_column: m[3] ? Number(m[3]) : null, severity: m[4].toLowerCase(), message: m[5] });
  }
  return heads.map((h, n) => {
    const end = heads[n + 1]?.i ?? lines.length;
    const block = lines.slice(h.i, end).join('\n');
    const symbol = /^\s*symbol:\s*(.*)$/m.exec(block)?.[1]?.trim() ?? null;
    const location = /^\s*location:\s*(.*)$/m.exec(block)?.[1]?.trim() ?? null;
    const missingClass = /^\s*class file for ([\w.$]+) not found\s*$/m.exec(block)?.[1] ?? null;
    let category = 'COMPILER_SOURCE_ERROR';
    if (h.severity !== 'error') category = 'COMPILER_NONERROR_DIAGNOSTIC';
    else if (missingClass) category = 'MISSING_DEPENDENCY_CLASSFILE';
    else if (/^package .+ does not exist$/.test(h.message)) category = 'MISSING_PACKAGE_REFERENCE';
    else if (/^cannot find symbol$/.test(h.message)) category = /^class |^interface |^enum |^record /.test(symbol ?? '') ? 'MISSING_TYPE_REFERENCE' : 'UNRESOLVED_SYMBOL';
    else if (/^cannot access /.test(h.message)) category = 'DEPENDENCY_ACCESS_OR_CLASSFILE_ERROR';
    else if (/is already defined|duplicate class/.test(h.message)) category = 'DECLARATION_COLLISION';
    else if (/incompatible types|cannot be applied|does not override|not abstract and does not override|bad operand types/.test(h.message)) category = 'SOURCE_TYPE_OR_OVERRIDE_ERROR';
    return { source_path: h.source_path, source_line: h.source_line, source_column: h.source_column,
      severity: h.severity, message: h.message, symbol, location, missing_class: missingClass,
      category, descriptor: null, raw_block: block,
      evidence: { ...artifact, line_start: h.i + 1, line_end: end } };
  });
}

function compiler(input) {
  if (typeof input.stderr_text !== 'string' || typeof input.stderr_complete !== 'boolean' || !['target_compile', 'helper_compile', 'unknown'].includes(input.phase) || !(input.exit_code === null || Number.isInteger(input.exit_code))) throw new Error('invalid compiler envelope');
  const output = base(input, 'compiler');
  const ds = parseDiagnostics(input.stderr_text, input.artifact);
  output.phase = input.phase;
  output.exit_code = input.exit_code;
  output.disposition = input.exit_code === 0 ? 'OBSERVED_COMPILER_SUCCESS' : input.exit_code === null ? 'COMPILER_EXIT_UNKNOWN' : 'OBSERVED_COMPILER_FAILURE';
  output.diagnostics = ds.map(d => {
    d.exact_key = canonical([SCHEMA, input.scope_id, input.invocation_id, input.namespace_id,
      input.phase, input.artifact.sha256, d.source_path, d.source_line, d.source_column,
      d.symbol, d.location, d.message, d.raw_block]);
    d.exact_signature = hash(d.exact_key);
    return d;
  });
  const more = /only showing the first \d+ errors|use -Xmaxerrs/i.test(input.stderr_text);
  const summary = [...input.stderr_text.matchAll(/^\s*(\d+) errors?\s*$/gm)].at(-1);
  output.limits = { stderr_complete: input.stderr_complete, compiler_reported_cap: more,
    error_summary_count: summary ? Number(summary[1]) : null,
    parsed_error_count: ds.filter(d => d.severity === 'error').length,
    diagnostic_inventory_exhaustive: false,
    diagnostic_grammar: 'English javac source:line[:column]: severity: message only; localized/-XDrawDiagnostics/global errors retained as unparsed',
    missing_type_is_not_proof_of_missing_jar: true,
    descriptors_not_inferred_from_source_messages: true };
  output.unparsed_stderr = ds.length ? null : input.stderr_text;
  // Preserve preambles/global errors even when source diagnostics were also parsed.
  output.stderr_text = input.stderr_text;
  if (input.exit_code === 0 && ds.some(d => d.severity === 'error')) {
    output.integrity_issues.push('EXIT_SUCCESS_WITH_ERROR_DIAGNOSTICS');
    output.disposition = 'QUARANTINE';
  }
  output.acceptance_eligible = false;
  return output;
}

function base(input, kind) {
  return { schema: SCHEMA, kind, scope_id: input.scope_id, stage_id: input.stage_id ?? null,
    invocation_id: input.invocation_id ?? null, namespace_id: input.namespace_id,
    comparison_role: input.comparison_role ?? null, artifact: input.artifact,
    integrity_issues: [], rows: [], report_errors: [], target_classes_loaded_or_executed: false,
    acceptance_eligible: false };
}

export function classify(input) {
  if (input?.schema !== 'saved-failure-classifier-input-v1') throw new Error('unsupported input schema');
  for (const key of ['scope_id', 'namespace_id']) requiredString(input, key);
  requiredString(input.artifact, 'path');
  if (!/^[a-f0-9]{64}$/.test(input.artifact.sha256)) throw new Error('artifact.sha256 must bind exact saved metadata bytes');
  if (input.kind === 'strict') {
    for (const key of ['stage_id', 'comparison_role', 'verifier_source_sha256']) requiredString(input, key);
    if (!/^[a-f0-9]{64}$/.test(input.verifier_source_sha256)) throw new Error('invalid verifier_source_sha256');
    return strict(input);
  }
  if (input.kind === 'compiler') { requiredString(input, 'invocation_id'); return compiler(input); }
  throw new Error('unsupported input kind');
}

if (process.argv[1] && import.meta.url === pathToFileURL(process.argv[1]).href) {
  // Explicit envelope input only; no archive/classpath discovery or child processes.
  const path = process.argv[2];
  if (!path || !/\.json(?:\.gz)?$/i.test(path)) throw new Error('usage: node classifier.mjs envelope.json[.gz]');
  const bytes = readFileSync(path);
  const text = path.endsWith('.gz') ? gunzipSync(bytes, { maxOutputLength: 64 * 1024 * 1024 }).toString('utf8') : bytes.toString('utf8');
  console.log(JSON.stringify(classify(JSON.parse(text.replace(/^\uFEFF/, ''))), null, 2));
}
