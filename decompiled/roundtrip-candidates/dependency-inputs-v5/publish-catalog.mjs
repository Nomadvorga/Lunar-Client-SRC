import fs from 'node:fs';
import crypto from 'node:crypto';

const dir = 'decompiled/roundtrip-candidates/dependency-inputs-v5';
const read = n => JSON.parse(fs.readFileSync(`${dir}/${n}`, 'utf8'));
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const catalog = read('supplier-catalog.json');
const closure = read('closure-assessment.json');
const focused = read('focused-supplier-details.json');
const search = read('search-receipt.json');
const rootMap = new Map(search.roots.map(r => [r.alias, r.path_template]));
const template = p => { const i = p.indexOf('/'); return `${rootMap.get(p.slice(0, i))}/${p.slice(i + 1)}`; };
const all = [...catalog.targets, ...catalog.support_and_depth1_symbolic_closure];
const donor = 'downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar';
const authlib = 'workspace/fabric-mod/tools/production-smoke/libraries/com/mojang/authlib/6.0.57/authlib-6.0.57.jar';
const guava = 'workspace/fabric-mod/tools/production-smoke/libraries/com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar';
const selected = [];
function select(owner, source) {
  const hit = all.find(r => r.owner === owner)?.suppliers.find(h => h.path === source && h.admissible_base);
  if (!hit) throw new Error(`missing selected byte supplier: ${owner}`);
  selected.push({ owner, path_template: template(source), archive_sha256: hit.archive_sha256, entry: hit.entry, class_sha256: hit.class_sha256, class_major: Number(hit.class_header[4]), exact_base_entry_count: hit.duplicate_exact_base_entries, versioned_alternatives: hit.multi_release_variants, declared_methods: catalog.targets.some(t => t.owner === owner) ? hit.declared_methods : undefined });
}
for (const t of catalog.targets) select(t.owner, t.owner.startsWith('com/mojang/') ? authlib : donor);
for (const owner of ['com/mojang/authlib/GameProfile', 'com/mojang/authlib/properties/Property', 'com/mojang/authlib/properties/PropertyMap$Serializer', 'com/mojang/authlib/exceptions/AuthenticationException', 'com/mojang/authlib/exceptions/AuthenticationUnavailableException', 'com/mojang/authlib/minecraft/InsecurePublicKeyException', 'com/mojang/authlib/minecraft/MinecraftProfileTextures', 'com/mojang/authlib/yggdrasil/ProfileResult']) select(owner, authlib);
for (const owner of ['com/google/common/collect/ForwardingMultimap', 'com/google/common/collect/LinkedHashMultimap', 'com/google/common/collect/Multimap', 'com/google/common/collect/ImmutableMultimap']) select(owner, guava);
for (const owner of ['io/sentry/JsonSerializable', 'io/sentry/ReplayRecording', 'io/sentry/protocol/ViewHierarchy', 'io/sentry/Sentry', 'io/sentry/SentryEvent']) select(owner, donor);
for (const extra of focused.selected_classes) selected.push({ owner: extra.entry.slice(0, -6), path_template: focused.path_template, archive_sha256: focused.archive_sha256, entry: extra.entry, class_sha256: extra.class_sha256, class_major: extra.class_major, exact_base_entry_count: extra.exact_entry_count, supplementary_evidence: extra.entry.startsWith('io/sentry/') ? 'sentry-buildconfig.javap.log' : 'ichor-meta-annotation.javap.log' });
const collisions = [];
for (const row of all) {
  const original = row.suppliers.find(s => s.path === 'workspace/lunar-original.jar' && s.admissible_base);
  const bundled = row.suppliers.find(s => s.path === donor && s.admissible_base);
  const baselineGuava = row.suppliers.find(s => s.path === guava && s.admissible_base);
  if (bundled && original) collisions.push({ owner: row.owner, comparison: 'original-vs-selected-genesis', original_class_sha256: original.class_sha256, donor_class_sha256: bundled.class_sha256, identical: original.class_sha256 === bundled.class_sha256 });
  if (bundled && baselineGuava) collisions.push({ owner: row.owner, comparison: 'baseline-guava33-vs-selected-genesis', baseline_class_sha256: baselineGuava.class_sha256, donor_class_sha256: bundled.class_sha256, identical: baselineGuava.class_sha256 === bundled.class_sha256 });
}
const checks = [];
function check(name, ok) { if (!ok) throw new Error(name); checks.push({ name, passed: true }); }
check('all target owners in usable catalog', catalog.targets.every(t => selected.some(s => s.owner === t.owner)));
check('no target MR alternative', selected.filter(s => catalog.targets.some(t => t.owner === s.owner)).every(s => s.versioned_alternatives.length === 0));
check('measured snapshot matches first run pin', sha(`${dir}/source-snapshots/FindRecoveryDependencyInputsV5.measure-01.java`) === read('measurement-start.json').tool_sha256);
check('corrected tool matches corrected provenance', sha('fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java') === read('referrer-members-corrected.json').tool_sha256);
check('all focused metadata commands succeeded', read('detail-command-receipts.json').every(r => r.exit_code === 0) && read('ichor-meta-command.json').exit_code === 0);
check('correction commands succeeded', read('correction-command-receipts.json').length === 2 && read('correction-command-receipts.json').every(r => r.exit_code === 0));
check('original Sentry direct exact member shapes pass for all suppliers', closure.targets.filter(t => t.owner.startsWith('io/sentry/')).every(t => t.supplier_groups.every(g => g.required_direct_member_shapes_satisfied)));
check('Sentry version evidenced in selected donor', fs.readFileSync(`${dir}/sentry-buildconfig.javap.log`, 'utf8').includes('VERSION_NAME = "7.18.1"'));
check('ichor min default and runtime retention evidenced', /min\(\)/.test(fs.readFileSync(`${dir}/ichor-exact-annotation.javap.log`, 'utf8')) && fs.readFileSync(`${dir}/ichor-exact-annotation.javap.log`, 'utf8').includes('RUNTIME'));
check('real byte-identical original Gson duplicate remains explicit', collisions.some(c => c.owner === 'com/google/gson/Gson' && c.comparison === 'original-vs-selected-genesis' && c.identical));
check('Guava metadata alone is not treated as a class supplier', !all.filter(r => r.owner.startsWith('com/google/common/')).some(r => r.suppliers.some(s => s.path === donor && s.admissible_base)));
const output = {
  schema: 'usable-local-supplier-catalog-v5',
  source_evidence: ['supplier-catalog.json', 'closure-assessment.json', 'referrer-members-corrected.json', 'focused-supplier-details.json', 'search-receipt.json', 'jdk-inputs.json'].map(name => ({ path: `${dir}/${name}`, sha256: sha(`${dir}/${name}`) })),
  resolution_policy: { exact_base_entries: true, verify_archive_and_class_sha256_before_use: true, target_release_selection_required_if_variants_exist: true, duplicate_entry_policy: 'reject including byte-identical duplicates', classpath_order_assumed: false, donor_whole_jar_classpath_approved: false, byte_extraction_performed: false, selection_purpose: 'Concrete existing byte supplier choices for coordinator review; no dependency views or runtime classpath are installed.' },
  selected_existing_byte_suppliers: selected,
  alternative_target_suppliers: closure.targets.map(t => ({ owner: t.owner, groups: t.supplier_groups.map(g => ({ archive_sha256: g.archive_sha256, class_sha256: g.class_sha256, paths: g.aliases.map(template), class_major: g.class_major, all_original_required_direct_member_shapes_satisfied: g.required_direct_member_shapes_satisfied, original_build_version_proven: false })) })),
  provenance: { authlib_selected_version: '6.0.57 from exact existing repository/cache path; manifest and embedded Maven coordinates do not assert a version', guava_selected_version: '33.3.1-jre, existing SHA-pinned v4 supplier', genesis_selected_manifest_version: '9.9 (container implementation version, not Sentry or ichor version)', sentry_selected_embedded_buildconfig_version: '7.18.1 (selected donor only)', ichor_artifact_version: 'unknown; exact owner, archive hash and class hash only' },
  observed_subset_collisions: collisions,
  source_closure_implications: [
    'All five v4 missing names have genuine local exact class bytes. This does not rewrite the sealed v4 MISSING status under its then-supplied inputs.',
    'The original bridge only requires PropertyMap and MinecraftSessionService return types in this measured slice; authlib 4.x and 6.x+ session methods differ, and PropertyMap constructors differ at 7.x+. No global ABI substitution is inferred.',
    'The config neighbor requires public Attachment(String) and public static Hint.withAttachment(Attachment):Hint, both declared exactly in each observed Sentry supplier.',
    'The exact ichor annotation declares min():int with default -1 and runtime retention; its exact CLASS-retained ichor meta-annotation is also present in the selected donor.',
    'All measured depth-one class/member/declared-descriptor names have local or actual-JDK bytes somewhere. PropertyMap needs separately selected Guava; original Gson, annotations and SLF4J have observed competing byte suppliers.',
    'The selected Genesis archive includes byte-identical original Gson/annotation entries and must not be blindly appended as a whole-JAR source-recovery classpath. Its embedded Guava Maven record does not supply any measured Guava entry. Exact real-entry lookup views would need separate ownership, hashing and explicit adaptation evidence.',
    'Sentry ReplayRecording/JsonSerializable/ViewHierarchy and authlib supporting profile/property/exception classes are present, but their dependencies are not recursively expanded here. Recursive API/annotation/resource/native/runtime closure remains unproved.'
  ],
  new_source_matches: { ordinary: [], adapted: [] },
};
fs.writeFileSync(`${dir}/local-supplier-catalog.json`, `${JSON.stringify(output, null, 2)}\n`, { flag: 'wx' });
fs.writeFileSync(`${dir}/publication-checks.json`, `${JSON.stringify({ schema: 'dependency-inputs-v5-publication-checks', passed: checks.length, checks }, null, 2)}\n`, { flag: 'wx' });
console.log(JSON.stringify({ selected_byte_entries: selected.length, subset_collisions: collisions.length, checks: checks.length, primary_catalog_sha256: sha(`${dir}/local-supplier-catalog.json`) }, null, 2));
