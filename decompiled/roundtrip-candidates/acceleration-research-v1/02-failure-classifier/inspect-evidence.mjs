/** Read-only metadata inspection; writes only observations.json in this directory. */
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { createHash } from 'node:crypto';
import { gunzipSync } from 'node:zlib';
import { classify, classifyFact, FROZEN_VERIFIER } from './classifier.mjs';

const own = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(own, '../..');
const repo = path.resolve(root, '../..');
const slash = x => x.replaceAll('\\', '/');
const relative = x => slash(path.relative(repo, x));
const digest = x => createHash('sha256').update(x).digest('hex');
const stable = x => JSON.stringify(sort(x));
function sort(x) { return Array.isArray(x) ? x.map(sort) : x && typeof x === 'object' ? Object.fromEntries(Object.keys(x).sort().map(k => [k, sort(x[k])])) : x; }
const increment = (object, key, n = 1) => object[key] = (object[key] ?? 0) + n;
function walk(d) { return fs.readdirSync(d, { withFileTypes: true }).sort((a,b) => a.name.localeCompare(b.name, 'en')).flatMap(x => x.isDirectory() ? walk(path.join(d, x.name)) : [path.join(d, x.name)]); }
const verifierPath = path.join(repo, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const verifierSha = digest(fs.readFileSync(verifierPath));
const observation = {
  schema: 'failure-classifier-saved-metadata-observations-v1',
  procedure: 'Read saved JSON/gzip JSON and compiler text logs only. No historical task, class parser, compiler, oracle, fixture, import or join is executed.',
  qualification: 'Artifact/row/fact occurrences include multiple stages, historical carries and lossless projections. They are NOT distinct identities, accepted gains or new target measurements.',
  verifier: { path: relative(verifierPath), sha256: verifierSha, frozen_hash_matches: verifierSha === FROZEN_VERIFIER },
  source_scopes: [], excluded_scopes: ['cycle-index-v7', 'verified-source-bundle-v7', 'verified-source-bundle-v8'],
  counts: { reports: 0, compressed_reports: 0, quarantined_reports: 0, native_40_fact_rows: 0, clipped_value_rows: 0, compiler_logs: 0, compiler_nonempty_logs: 0, compiler_cap_notices: 0 },
  statuses: {}, fact_categories: {}, compiler_categories: {}, unresolved_reasons: {}, schema_variants: {},
  examples: {}, compiler_examples: {}, report_index: [], compiler_log_index: [], skipped_large_metadata: [], malformed_json_paths: [], representation_groups: [], supplemental_observations: []
};
const representationGroups = new Map();
for (const scope of fs.readdirSync(root).sort()) {
  if (!/-v[78]$/.test(scope) || observation.excluded_scopes.includes(scope)) continue;
  const directory = path.join(root, scope);
  if (!fs.statSync(directory).isDirectory()) continue;
  observation.source_scopes.push(scope);
  for (const file of walk(directory)) {
    if (/\.json(?:\.gz)?$/.test(file)) {
      if (fs.statSync(file).size > 25 * 1024 * 1024) { observation.skipped_large_metadata.push(relative(file)); continue; }
      let j, raw, expanded;
      try { raw = fs.readFileSync(file); expanded = file.endsWith('.gz') ? gunzipSync(raw, { maxOutputLength: 64 * 1024 * 1024 }) : raw; j = JSON.parse(expanded.toString('utf8').replace(/^\uFEFF/, '')); }
      catch { observation.malformed_json_paths.push(relative(file)); continue; }
      if (j?.tool !== 'RecoveredClassVerifier' || !Array.isArray(j.results)) continue;
      observation.counts.reports++;
      if (file.endsWith('.gz')) observation.counts.compressed_reports++;
      increment(observation.schema_variants, Object.keys(j).sort().join(','));
      const artifact = { path: relative(file), sha256: digest(raw) };
      const classified = classify({ schema: 'saved-failure-classifier-input-v1', kind: 'strict', scope_id: scope, stage_id: relative(file), namespace_id: 'UNQUALIFIED_SAVED_NAMESPACE', comparison_role: 'UNQUALIFIED_SAVED_COMPARISON', verifier_source_sha256: verifierSha, artifact, report: j });
      if (classified.disposition === 'QUARANTINE') observation.counts.quarantined_reports++;
      const representationKeys = ['schema_version', 'tool', 'policy', 'scope', 'original_jar_sha256', 'selected_scope_matches', 'whole_original_jar_proven', 'target_classes_loaded_or_executed', 'original_class_entries', 'selected', 'matched', 'mismatched', 'original_missing', 'unresolved', 'original_only_count', 'errors', 'limits', 'ignored', 'results'];
      const selectedDigest = digest(stable(Object.fromEntries(representationKeys.map(k => [k, j[k]]))));
      const groupKey = `${scope}:${selectedDigest}`;
      const group = representationGroups.get(groupKey) ?? { scope, selected_evidence_sha256: selectedDigest, representations: [] };
      group.representations.push(artifact); representationGroups.set(groupKey, group);
      observation.report_index.push({ scope, artifact, expanded_sha256: digest(expanded), gzip: file.endsWith('.gz'), selected: j.selected, selected_scope_matches: j.selected_scope_matches, original_only_names_present: Array.isArray(j.original_only), statuses: { matched: j.matched, mismatched: j.mismatched, unresolved: j.unresolved, original_missing: j.original_missing }, errors: j.errors, integrity_issues: classified.integrity_issues, selected_evidence_sha256: selectedDigest });
      for (const row of classified.rows ?? []) {
        increment(observation.statuses, row.status);
        if (row.limits.observed_fact_count >= 40) observation.counts.native_40_fact_rows++;
        if (row.limits.any_values_clipped) observation.counts.clipped_value_rows++;
        if (row.status === 'UNRESOLVED') increment(observation.unresolved_reasons, row.reason);
        if (row.status !== 'MISMATCH') {
          const key = row.categories[0];
          if (!observation.examples[key]) observation.examples[key] = { evidence: row.evidence, entry: row.entry, reason: row.reason, unsupported: row.unsupported };
        }
        for (const fact of row.facts) {
          increment(observation.fact_categories, fact.category);
          if (!observation.examples[fact.category]) observation.examples[fact.category] = { evidence: fact.evidence, entry: row.entry, member: fact.member, original: fact.original, recompiled: fact.recompiled, values_clipped: fact.values_clipped, permutation_proven: fact.permutation_proven ?? null };
        }
      }
    } else if (/compil|javac/i.test(path.basename(file)) && (/\.log$/.test(file) || /stderr\.txt$/.test(file))) {
      const raw = fs.readFileSync(file);
      const artifact = { path: relative(file), sha256: digest(raw) };
      const c = classify({ schema: 'saved-failure-classifier-input-v1', kind: 'compiler', scope_id: scope, namespace_id: 'UNQUALIFIED_COMPILER_NAMESPACE', invocation_id: relative(file), phase: 'unknown', exit_code: null, stderr_complete: true, stderr_text: raw.toString('utf8'), artifact });
      observation.counts.compiler_logs++;
      if (raw.length) observation.counts.compiler_nonempty_logs++;
      if (c.limits.compiler_reported_cap) observation.counts.compiler_cap_notices++;
      observation.compiler_log_index.push({ artifact, saved_bytes: raw.length, phase: 'unknown', exit_code: null, parsed_diagnostic_count: c.diagnostics.length, limits: c.limits });
      for (const diagnostic of c.diagnostics) {
        increment(observation.compiler_categories, diagnostic.category);
        if (!observation.compiler_examples[diagnostic.category]) observation.compiler_examples[diagnostic.category] = diagnostic;
      }
    }
  }
}
observation.representation_groups = [...representationGroups.values()].filter(x => x.representations.length > 1);
// Explicit saved supplemental schemas: these refine explanations, never strict outcomes.
for (const [name, family] of [
  ['events-payload-v8/evidence/03-frames-bytecode.json', 'event-bytecode'],
  ['hud-editor-v8/evidence/trial-01/inverse.facts.json', 'unchanged-oracle-all-facts-v1'],
  ['network-rules-v7/evidence/selected-full-facts.json', 'network-stage-facts'],
  ['network-rules-v8/evidence/selected-full-facts.json', 'network-stage-facts']
]) {
  const file = path.join(root, name), raw = fs.readFileSync(file), j = JSON.parse(raw.toString('utf8'));
  const artifact = { path: relative(file), sha256: digest(raw) };
  const groups = [];
  if (family === 'event-bytecode') for (const [i, r] of j.results.entries()) {
    const s = r.strictParserSupplement;
    if (s?.allDifferenceCount) groups.push({ entry: r.entry, original_sha256: r.originalSha256, candidate_sha256: r.candidateSha256, declared_count: s.allDifferenceCount, differences: s.allDifferences.map(d => ({ fact: d.fact, original: d.original, recompiled: d.candidate })), pointer: `/results/${i}/strictParserSupplement/allDifferences` });
  }
  if (family === 'unchanged-oracle-all-facts-v1') for (const [i, r] of j.results.entries()) groups.push({ entry: r.entry, original_sha256: r.baselineSha256, candidate_sha256: r.candidateSha256, declared_count: r.allDifferenceCount, differences: r.allDifferences.map(d => ({ fact: d.fact, original: d.baseline, recompiled: d.candidate })), pointer: `/results/${i}/allDifferences` });
  if (family === 'network-stage-facts') for (const [i, s] of j.stages.entries()) for (const [k, c] of s.classes.entries()) if (c.all_differences_unclipped?.length) groups.push({ entry: c.entry, stage: s.stage, candidate_sha256: c.sha256, declared_count: c.all_differences_unclipped.length, differences: c.all_differences_unclipped, pointer: `/stages/${i}/classes/${k}/all_differences_unclipped` });
  const rows = groups.map(g => {
    const categories = {}, facts = g.differences.map(classifyFact);
    for (const f of facts) increment(categories, f.category);
    return { entry: g.entry, stage: g.stage ?? null, original_sha256: g.original_sha256 ?? null, candidate_sha256: g.candidate_sha256, evidence: { ...artifact, pointer: g.pointer }, declared_difference_count: g.declared_count, observed_difference_count: facts.length, count_matches: g.declared_count === facts.length, categories, clipped_values_present: facts.some(f => f.values_clipped), ordered_permutation_fact_pointers: facts.flatMap((f, i) => f.permutation_proven ? [`${g.pointer}/${i}`] : []) };
  });
  observation.supplemental_observations.push({ artifact, family, declared_schema: j.schema ?? null, strict_replacement: false, rows });
}
fs.writeFileSync(path.join(own, 'observations.json'), JSON.stringify(observation, null, 2) + '\n');
console.log(JSON.stringify({ output: relative(path.join(own, 'observations.json')), counts: observation.counts, statuses: observation.statuses, fact_categories: observation.fact_categories, compiler_categories: observation.compiler_categories, unresolved_reasons: observation.unresolved_reasons, source_scopes: observation.source_scopes.length, representation_groups: observation.representation_groups.length, malformed_json: observation.malformed_json_paths.length, skipped_large: observation.skipped_large_metadata.length }, null, 2));
