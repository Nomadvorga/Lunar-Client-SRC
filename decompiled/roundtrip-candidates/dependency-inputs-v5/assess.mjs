import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';

const dir = 'decompiled/roundtrip-candidates/dependency-inputs-v5';
const get = name => JSON.parse(fs.readFileSync(`${dir}/${name}`, 'utf8'));
const sha = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const write = (name, value) => fs.writeFileSync(`${dir}/${name}`, `${JSON.stringify(value, null, 2)}\n`, { flag: 'wx' });
if (fs.existsSync(`${dir}/closure-assessment.json`)) throw new Error('existing derived assessment: refuse overwrite');
const catalog = get('supplier-catalog.json');
const search = get('search-receipt.json');
const validation = get('validation.json');
const receipts = get('command-receipts.json');
const checks = [];
function check(name, condition) {
  if (!condition) throw new Error(`readback failed: ${name}`);
  checks.push({ name, passed: true });
}
check('five exact target owners', catalog.targets.length === 5);
check('one successful helper compilation and one measurement', receipts.length === 2 && receipts.every(r => r.exit_code === 0));
check('self-test real and negative controls passed', validation.passed >= 15 && validation.checks.every(c => c.passed));
check('initial entry and archive sizes within limits', search.total_entries_enumerated <= search.total_entry_max && search.archives.filter(a => a.status === 'ZIP_ENUMERATED').every(a => a.entries <= search.archive_entry_max && a.bytes <= search.archive_max_bytes));
const allRows = [...catalog.targets, ...catalog.support_and_depth1_symbolic_closure];
const byOwner = new Map(allRows.map(row => [row.owner, row]));
const metadata = new Map(catalog.archive_metadata.map(row => [row.path, row]));
const targetSummary = [];
const corrected = get('referrer-members-corrected.json');
const required = corrected.referring_original_classes.flatMap(c => c.typed_code_references).filter(r => r.name && r.owner.startsWith('io/sentry/'));
const requiredDistinct = [...new Map(required.map(r => [`${r.owner}:${r.name}:${r.descriptor}:${r.opcode}`, r])).values()];
check('actual original Sentry constructor and static Hint call exported', requiredDistinct.some(r => r.owner === 'io/sentry/Attachment' && r.name === '<init>' && r.descriptor === '(Ljava/lang/String;)V') && requiredDistinct.some(r => r.owner === 'io/sentry/Hint' && r.name === 'withAttachment' && r.descriptor === '(Lio/sentry/Attachment;)Lio/sentry/Hint;'));
const supplierClosure = [];
for (const target of catalog.targets) {
  const valid = target.suppliers.filter(s => s.admissible_base);
  for (const hit of valid) {
    check(`header identity ${hit.path}!/${hit.entry}`, hit.identity_matches && hit.class_header[2] === target.owner && hit.duplicate_exact_base_entries === 1);
    check(`archive stable ${hit.path}`, metadata.get(hit.path)?.archive_sha256 === hit.archive_sha256 && metadata.get(hit.path)?.after_sha256 === hit.archive_sha256);
  }
  const groups = [];
  for (const hash of [...new Set(valid.map(h => h.archive_sha256))].sort()) {
    const hits = valid.filter(h => h.archive_sha256 === hash);
    const representative = hits[0];
    const requiredHere = requiredDistinct.filter(r => r.owner === target.owner && r.name);
    const memberChecks = requiredHere.map(r => {
      const method = representative.declared_methods.find(m => m.name === r.name && m.descriptor === r.descriptor);
      const needsStatic = r.opcode === 'invokestatic';
      const actualStatic = method ? (Number.parseInt(method.access, 16) & 8) !== 0 : null;
      return { required: r, declared_exact_method: method ?? null, direct_declared_shape_satisfied: !!method && actualStatic === needsStatic };
    });
    const variants = [...new Set(hits.flatMap(h => h.multi_release_variants))].sort();
    groups.push({ archive_sha256: hash, class_sha256: representative.class_sha256, aliases: hits.map(h => h.path).sort(), class_major: Number(representative.class_header[4]), multi_release_variants: variants, version_provenance: metadata.get(representative.path), direct_required_method_checks: memberChecks, admits_referrer_symbolic_names: true, required_direct_member_shapes_satisfied: memberChecks.every(c => c.direct_declared_shape_satisfied), original_build_version_proven: false });
    const refs = representative.depth1_symbolic_owners.map(owner => {
      const row = byOwner.get(owner);
      const suppliers = (row?.suppliers ?? []).filter(s => s.admissible_base);
      const same = suppliers.filter(s => s.archive_sha256 === hash);
      const localHashes = [...new Set(suppliers.map(s => s.archive_sha256))].sort();
      return { owner, classification: same.length ? 'SAME_ARCHIVE_BYTES' : row?.platform_modules?.length ? 'CURRENT_JDK_BYTES' : localHashes.length ? 'OTHER_LOCAL_ARCHIVE_REQUIRES_EXPLICIT_SELECTION' : 'NO_ADMITTED_SUPPLIER_IN_BOUNDED_CATALOG', same_archive_class_hashes: [...new Set(same.map(s => s.class_sha256))].sort(), platform_modules: row?.platform_modules ?? [], other_archive_hashes: localHashes.filter(h => h !== hash) };
    });
    supplierClosure.push({ owner: target.owner, archive_sha256: hash, representative_path: representative.path, refs, unsupplied_owners: refs.filter(r => r.classification === 'NO_ADMITTED_SUPPLIER_IN_BOUNDED_CATALOG').map(r => r.owner), recursive_expansion_performed: false });
  }
  targetSummary.push({ owner: target.owner, exact_entry_observations: target.suppliers.length, admitted_base_path_observations: valid.length, distinct_archive_hashes: groups.length, distinct_class_hashes: new Set(valid.map(s => s.class_sha256)).size, supplier_groups: groups, status: groups.length ? 'LOCAL_BYTE_SUPPLIERS_AVAILABLE_WITH_RECORDED_SELECTION_LIMITS' : 'UNRESOLVED_BOUNDED_LOCAL_SEARCH' });
}
const pins = [
  'decompiled/roundtrip-candidates/cycle-v5-coordination/README.md',
  'fabric-mod/docs/deobfuscation/roundtrip/dependency-frontier-v4.md',
  'decompiled/roundtrip-candidates/dependency-frontier-v4/selection.json',
  'decompiled/roundtrip-candidates/dependency-frontier-v4/evidence/measured-01/selected-summary.json',
  'decompiled/roundtrip-candidates/dependency-frontier-v4/evidence/measured-01/selected-report.md',
  'decompiled/roundtrip-candidates/dependency-frontier-v4/FINAL-SHA256.json',
  'decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java',
  'decompiled/render-complete/raw/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java',
].map(file => ({ path: file, bytes: fs.statSync(file).size, sha256: sha(file), association: file.endsWith('.java') ? 'unverified-readable-origin-only' : 'sealed-or-coordination-input-read-only-no-replay' }));
check('original raw bridge provenance unchanged from v4', pins.find(p => p.path.endsWith('/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java')).sha256 === 'f35983c59ad066c427ae5c93f5053d6c3bd81928618caf4187d356a07229b625');
check('original raw config provenance unchanged from v4', pins.find(p => p.path.endsWith('/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java')).sha256 === '18bc47150482709df478260dc5477a0c94fa1a200ce6fefd5cb8999b98824e31');
write('closure-assessment.json', { schema: 'local-supplier-closure-assessment-v5', input_catalog_sha256: sha(`${dir}/supplier-catalog.json`), corrected_referrer_members_sha256: sha(`${dir}/referrer-members-corrected.json`), supersedes: 'Only supplier-catalog.json/referring_original_classes/typed_code_references used incorrect export columns; those empty arrays are superseded by referrer-members-corrected.json. Supplier entries/hashes and declared methods were unaffected. Original measurement and source snapshot are preserved without replay.', targets: targetSummary, direct_original_member_requirements: requiredDistinct, depth1_supplier_closure: supplierClosure, omissions: ['No dependency version is proven to be the original build version.', 'No implicit classpath ordering, merging, relocation or MR release selection.', 'Direct declared member checks only: no inherited-member lookup, behavior or transitive ABI proof.', 'No recursive source closure, client compilation, strict oracle, original metadata edits, target loading or downloads.'] });
write('read-input-pins.json', { schema: 'dependency-inputs-v5-read-only-origins', pins, historical_experiments_replayed: 0 });
write('readback.json', { schema: 'dependency-inputs-v5-derived-checks', passed: checks.length, checks });
console.log(JSON.stringify({ targets: targetSummary.map(t => ({ owner: t.owner, paths: t.admitted_base_path_observations, archive_hashes: t.distinct_archive_hashes, class_hashes: t.distinct_class_hashes })), archive_paths: search.candidate_archive_paths, entries: search.total_entries_enumerated, roots: search.roots.map(r => ({ alias: r.alias, archives: r.archive_candidates ?? 0, depth_boundaries: r.directories_at_depth_boundary ?? 0, stops: r.budget_stops ?? [] })), errors: search.errors.length, readback_checks: checks.length }, null, 2));
