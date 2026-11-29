// Independent saved-metadata checks. No JVM, compiler, oracle or adaptations.
const fs = require('node:fs');
const crypto = require('node:crypto');
const assert = (ok, message) => { if (!ok) throw Error(message); };
const read = p => JSON.parse(fs.readFileSync(p));
const indexPath = 'decompiled/roundtrip-candidates/cycle-index-v7/class-index.json';
const baselinePath = 'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json';
const output = 'fabric-mod/build/deobfuscation/roundtrip-seventh-cycle-20261129-import-01/independent-class-review.json';
assert(!fs.existsSync(output), 'Do not overwrite a completed independent review');
const index = read(indexPath), baseline = read(baselinePath);
assert(Array.isArray(index.classes) && baseline.classes.length === 330, 'Unexpected class-index schema');
const byEntry = new Map();
const shaPattern = /^[a-f0-9]{64}$/;
for (const row of index.classes) {
  assert(typeof row.entry === 'string' && row.entry.endsWith('.class') && !row.entry.includes('..') && !/[\\:]/.test(row.entry), 'Unsafe class identity');
  assert(!byEntry.has(row.entry) && ['ordinary','adapted'].includes(row.pipeline), 'Duplicate identity or pipeline');
  assert(row.original_archive_sha256 === '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441', 'Wrong original archive');
  const sourceHashes = row.source ? [row.source.sha256] : (row.compiler_source_bindings || []).map(binding => binding.source?.compiled_source?.sha256);
  assert(shaPattern.test(row.original_class_sha256) && shaPattern.test(row.candidate_sha256) && sourceHashes.length > 0 && sourceHashes.every(hash => shaPattern.test(hash)), 'Missing class/source digest');
  assert(row.strict_result?.status === 'MATCH' && row.strict_result.entry === row.entry && row.strict_result.original_sha256 === row.original_class_sha256 && row.strict_result.recompiled_sha256 === row.candidate_sha256 && Array.isArray(row.strict_result.differences) && row.strict_result.differences.length === 0, 'Strict endpoint disagreement: ' + row.entry);
  byEntry.set(row.entry, row);
}
for (const old of baseline.classes) {
  const row = byEntry.get(old.entry);
  assert(row && JSON.stringify(row) === JSON.stringify(old), 'Baseline identity/source/provenance record changed: ' + old.entry);
}
const ordinary = index.classes.filter(r => r.pipeline === 'ordinary').map(r => r.entry).sort();
const adapted = index.classes.filter(r => r.pipeline === 'adapted').map(r => r.entry).sort();
const priorEntries = new Set(baseline.classes.map(r => r.entry));
const added = index.classes.filter(r => !priorEntries.has(r.entry));
assert(index.summary?.cumulative_ordinary === ordinary.length && index.summary.cumulative_adapted === adapted.length && index.summary.cumulative_union === byEntry.size, 'Summary does not match entries');
assert(Array.isArray(index.summary.conflicts) && index.summary.conflicts.length === 0 && Array.isArray(index.summary.baseline_overlap) && index.summary.baseline_overlap.length === 0 && index.summary.new_class_measurements_by_aggregator === 0 && index.summary.duplicate_selection_identities === 0 && index.baseline_records_preserved_exactly === true, 'Conflicting or newly measured index');
const result = {schema:'seventh-cycle-independent-class-review-v1',status:'SAVED_IDENTITY_SETS_CHECKED',class_index:{path:indexPath,sha256:crypto.createHash('sha256').update(fs.readFileSync(indexPath)).digest('hex')},baseline_identities_preserved:330,ordinary_entries:ordinary,adapted_entries:adapted,new_ordinary:added.filter(r=>r.pipeline==='ordinary').length,new_adapted:added.filter(r=>r.pipeline==='adapted').length,compiler_or_oracle_replayed:false,target_classes_loaded_or_executed:false,source_and_archive_core_review_still_separate:true};
fs.writeFileSync(output, JSON.stringify(result,null,2)+'\n', {flag:'wx'});
const saved=read(output);
assert(saved.status===result.status && saved.ordinary_entries.length===ordinary.length && saved.adapted_entries.length===adapted.length, 'Review readback failed');
console.log(JSON.stringify({status:result.status,baseline_preserved:330,ordinary:ordinary.length,adapted:adapted.length,union:byEntry.size,new_ordinary:result.new_ordinary,new_adapted:result.new_adapted,receipt:output}));
