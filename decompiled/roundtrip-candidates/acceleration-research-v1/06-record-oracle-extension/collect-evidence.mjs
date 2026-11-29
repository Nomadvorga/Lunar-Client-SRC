import { readFileSync, writeFileSync } from 'node:fs';
const root = new URL('../../', import.meta.url);
const read = relative => JSON.parse(readFileSync(new URL(relative, root), 'utf8').replace(/^\uFEFF/, ''));
const selectedPath = 'record-structure-v4/evidence/selected-summary.json';
const selected = read(selectedPath).map((r, i) => ({
  source: `decompiled/roundtrip-candidates/${selectedPath}`, pointer: `/${i}`,
  entry: r.entry, comparison_status: r.comparison_status, original_status: r.original_status,
  generation_status: r.generation_status, original_record_attribute_present: r.record_attribute_present,
  generated_record_components: r.generation_record_components, differences: r.differences,
  strict_match_proven: r.strict_match_proven,
}));
const eventPath = 'events-v4/evidence/proof-01/all-selected-statuses.json';
const events = read(eventPath).flatMap((r, i) => r.status === 'UNRESOLVED' && r.reason === 'unsupported class attribute Record' ?
  [{ source: `decompiled/roundtrip-candidates/${eventPath}`, pointer: `/${i}`, ...r }] : []);
const webPath = 'webosr-v4/evidence/unresolved.json';
const web = read(webPath).results.map((r, i) => ({ source: `decompiled/roundtrip-candidates/${webPath}`, pointer: `/results/${i}`, ...r }));
const blocked = [...events, ...web];
const evidence = { schema_version: 1, method: 'Read saved JSON only; no class inputs, hashes, JVMs, compilers, fixtures or historical tools executed.',
  selected, saved_record_blocked_rows: blocked,
  counts: { audited_originals_in_selected_summary: selected.length,
    originals_with_Record_attribute_in_selected_summary: selected.filter(r => r.original_record_attribute_present).length,
    available_saved_generation_classes: selected.filter(r => r.generation_status === 'PARSED').length,
    missing_saved_generation_classes: selected.filter(r => r.generation_status === 'MISSING').length,
    available_saved_generation_metadata_mismatches: selected.filter(r => r.comparison_status === 'MISMATCH').length,
    saved_record_blocked_rows_in_two_named_files: blocked.length,
    unique_record_blocked_identities_in_two_named_files: new Set(blocked.map(r => r.entry)).size,
    demonstrated_new_strict_matches: 0, accepted_class_gains: 0, repository_wide_potential_count: null },
  warning: 'Four observed blocked identities are diagnostic candidates, not projected matches. Events rows include repeated attempts. No repository-wide census was performed.' };
writeFileSync(new URL('local-evidence.json', import.meta.url), JSON.stringify(evidence, null, 2) + '\n');
console.log(JSON.stringify(evidence.counts));
