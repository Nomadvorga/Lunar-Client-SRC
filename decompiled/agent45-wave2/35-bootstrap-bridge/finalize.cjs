'use strict';
// Static evidence finalization only. Never require/load target classes or JARs.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const cp = require('child_process');
const assert = require('assert/strict');
const owned = __dirname;
const root = path.resolve(owned, '../../..');
const evidence = path.join(owned, 'evidence');
const rel = p => path.relative(root, p).replaceAll('\\', '/');
const local = p => path.relative(owned, p).replaceAll('\\', '/');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const parse = p => JSON.parse(fs.readFileSync(path.join(owned, p), 'utf8').replace(/^\uFEFF/, ''));
const text = p => fs.readFileSync(path.join(owned, p), 'utf8');
function save(p, obj) {
  const dest = path.join(owned, p);
  if (fs.existsSync(dest)) throw new Error('Refusing to overwrite completed evidence: ' + dest);
  fs.writeFileSync(dest, JSON.stringify(obj, null, 2) + '\n');
}
async function fileHash(p) {
  const h = crypto.createHash('sha256');
  for await (const chunk of fs.createReadStream(p)) h.update(chunk);
  return h.digest('hex');
}
function files(dir) {
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(e => e.isDirectory() ? files(path.join(dir, e.name)) : [path.join(dir, e.name)]);
}
const C = 'com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const P = 'com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/OOOIOHCCCRHHIIRHHIORRIOIRORICO';
const M = 'com/moonsworth/lunar/client/ROHRORIOICHORHHHCRCIIRRHCCCOIR/CRIHCRIRROOHHOHCCHOCIICHHIRRHR';
const H = P + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const O = 'com/moonsworth/lunar/client/RHCIRCIHHHIORORHORCHCOIHCRHRHR';
const modern = 'com/moonsworth/lunar/RCOORCCHCORROOCRICIICHHOIOROOI/CIHOHRHCCIIHROIICOIICCHCHRHHOH/ORHIICHHOORORCHROCCICIIICCRHHI/IROORICIORORHHCIRCHOCRHIOOCHHR';
const G = 'decompiled/genesis/com/moonsworth/lunar';
const descriptors = {
  factory: '(Lcom/moonsworth/lunar/ichor/CRIHCRIRROOHHOHCCHOCIICHHIRRHR;)Ljava/util/List;',
  plugin_load: '(Lcom/moonsworth/lunar/ichor/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;)V',
  hook_ctor: '(Lcom/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V',
  hook_callback: '(Lcom/moonsworth/lunar/ichor/RRHICHRIRRRCORIIIOICHIOIROCCRO;Lcom/moonsworth/lunar/ichor/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;Lcom/moonsworth/lunar/ichor/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)V',
  singleton_setter: '(L' + C + ';)V'
};

(async () => {
  const original = parse('evidence/original-archive.json');
  const pool = parse('evidence/original-constant-pool-scan.json');
  const refs = parse('evidence/existing-reference-index-query.json');
  const sources = parse('evidence/source-inputs.json');
  const javapCommands = parse('evidence/javap-commands.json');
  const checks = [];
  function check(name, value) { assert.ok(value, name); checks.push({ name, passed: true }); }
  check('original hash agrees across independent captures', original.sha256 === pool.jar_sha256);
  check('constant-pool scan covers 17432 classes with zero failures', pool.classes_parsed === 17432 && pool.failures === 0);
  check('no canonical constructor Methodref', pool.constructor_methodrefs.length === 0);
  check('instruction query covers existing 1139661-row index', refs.row_count === 1139661);
  check('index has no constructor or new Coordinator sites', refs.constructor_call_count === 0 && refs.allocation_count === 0);
  check('index confirms constructor-to-start offset', refs.rows.length === 1 && refs.rows[0].source_method === '<init>' && refs.rows[0].source_descriptor === '()V' && refs.rows[0].offset === '1536' && refs.rows[0].target_name === 'start' && refs.rows[0].target_descriptor === '()V');
  check('five successful original javap receipts', javapCommands.length === 5 && javapCommands.every(c => c.exit_code === 0));
  for (const command of javapCommands) {
    check('javap output hash: ' + path.basename(command.output), await fileHash(command.output) === command.output_sha256);
  }
  const initialPins = [];
  for (const s of sources.sources) {
    const snapshot = path.join(evidence, s.snapshot);
    const snapshotSha = await fileHash(snapshot);
    check('snapshot hash: ' + s.snapshot, snapshotSha === s.sha256);
    const currentSha = await fileHash(path.join(root, s.path));
    initialPins.push({ path: s.path, snapshot: 'evidence/' + s.snapshot, captured_sha256: s.sha256, current_sha256: currentSha, unchanged_at_finalization: currentSha === s.sha256 });
  }
  check('all 19 initial input bytes unchanged', initialPins.length === 19 && initialPins.every(x => x.unchanged_at_finalization));

  const supplementalFiles = [
    G + '/ichor/CRRCORCHIOCRROCCCHRORCOORCCRCI.java',
    G + '/ichor/CCCRIROROCORHRRIIOCIOHRCROIOHH.java',
    G + '/ichor/OROIHROHIRIOOOCCICOOOICHRCOCHI.java',
    G + '/ichor/OROIHROHIRIOOOCCICOOOICHRCOCHI/OROIHROHIRIOOOCCICOOOICHRCOCHI.java',
    G + '/ichor/RCOORCCHCORROOCRICIICHHOIOROOI/CIHOHRHCCIIHROIICOIICCHCHRHHOH.java',
    G + '/ichor/RCOORCCHCORROOCRICIICHHOIOROOI/OROIHROHIRIOOOCCICOOOICHRCOCHI/OROIHROHIRIOOOCCICOOOICHRCOCHI.java',
    'decompiled/agent45-wave2/15-bootstrap-recovery/result.json',
    'decompiled/agent45-wave2/15-bootstrap-recovery/evidence/scan-summary.json'
  ];
  const extraDir = path.join(evidence, 'supplemental-source-snapshots');
  if (fs.existsSync(extraDir)) throw new Error('Fresh supplemental snapshot destination required');
  fs.mkdirSync(extraDir);
  const supplemental = supplementalFiles.map((p, i) => {
    const b = fs.readFileSync(path.join(root, p));
    const dest = path.join(extraDir, String(i).padStart(2, '0') + '-' + path.basename(p));
    fs.writeFileSync(dest, b);
    return { path: p, snapshot: local(dest), sha256: sha(b), bytes: b.length, evidence_level: 'repository-source-or-prior-task-report-only' };
  });
  save('evidence/supplemental-inputs.json', { sources: supplemental, limitations: 'Snapshotting evidence is not verification of the unavailable original Genesis/modern bytecode. Prior task15 scan counts are attributed to that task and not independently rerun.' });

  const jarPath = path.join(root, 'lunar-original.jar');
  const jar = fs.readFileSync(jarPath);
  check('original archive hash still matches', sha(jar) === original.sha256);
  let end = jar.length - 22;
  const min = Math.max(0, jar.length - 65557);
  while (end >= min && jar.readUInt32LE(end) !== 0x06054b50) end--;
  check('ZIP central-directory record located', end >= min);
  const names = [];
  let offset = jar.readUInt32LE(end + 16);
  for (let i = 0; i < jar.readUInt16LE(end + 10); i++) {
    check('ZIP central header ' + i, jar.readUInt32LE(offset) === 0x02014b50);
    const n = jar.readUInt16LE(offset + 28);
    names.push(jar.toString('utf8', offset + 46, offset + 46 + n));
    offset += 46 + n + jar.readUInt16LE(offset + 30) + jar.readUInt16LE(offset + 32);
  }
  // Keep the report compact: the full directory was checked, not 18,610 assertion rows.
  const compactChecks = checks.filter(x => !x.name.startsWith('ZIP central header '));
  compactChecks.push({ name: 'all 18610 ZIP central headers validated', passed: names.length === 18610 });
  assert.equal(names.length, 18610);
  const presenceNames = [
    C + '.class', O + '.class', modern + '.class',
    'com/moonsworth/lunar/genesis/Genesis.class',
    'com/moonsworth/lunar/ichor/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class',
    'com/moonsworth/lunar/ichor/RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.class',
    'com/moonsworth/lunar/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class',
    'bridge/bridgeConfig.json', 'mixins.modern_bridge_combined.json'
  ];
  const archiveBoundaries = {
    jar: 'lunar-original.jar', sha256: original.sha256,
    exact_entry_checks: presenceNames.map(entry => ({ entry, present: names.includes(entry) })),
    service_resources: names.filter(n => n.startsWith('META-INF/services/')),
    canonical_service_owner: 'com.moonsworth.lunar.ichor.OOOIOHCCCRHHIIRHHIORRIOIRORICO',
    source_only_genesis_service_owner: 'com.moonsworth.lunar.ichor.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR',
    owners_equated_by_mapping_or_original_bytes: false,
    canonical_mixin_label: 'bridge_combined',
    source_only_candidate_resource: 'decompiled/modern/mixins.modern_bridge_combined.json',
    canonical_naming_helper_output_proven: false,
    limitations: ['Exact ZIP entries only; nested archives not recursively opened.', 'Class/service spelling divergence establishes an unresolved linkage, not a runtime incompatibility proof.']
  };
  save('evidence/archive-boundaries.json', archiveBoundaries);

  const javap = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe';
  const version = cp.spawnSync(javap, ['-version'], { cwd: root, encoding: 'utf8', windowsHide: true });
  if (version.error) throw version.error;
  assert.equal(version.status, 0);
  save('evidence/tool-versions.json', { node: { executable: process.execPath, version: process.version, mode: 'running inspection scripts only' }, javap: { executable: javap, arguments: ['-version'], working_directory: root, exit_code: version.status, stdout: version.stdout, stderr: version.stderr }, compiler_used: false, target_executed: false });

  const factoryText = text('evidence/module.javap.txt');
  const pluginText = text('evidence/plugin.javap.txt');
  const hookText = text('evidence/mixin_hook.javap.txt');
  const coordinatorText = text('evidence/coordinator.javap.txt');
  const moreChecks = [
    ['factory descriptor', factoryText.includes('descriptor: ' + descriptors.factory)],
    ['factory invokes plugin constructor at BCI 4', /\b4: invokespecial[^\n]+OOOIOHCCCRHHIIRHHIORRIOIRORICO\."<init>":\(\)V/.test(factoryText)],
    ['loadIchor descriptor', pluginText.includes('descriptor: ' + descriptors.plugin_load)],
    ['INIT membership controls early return', /\b17: ifne\s+21\s+20: return/.test(pluginText)],
    ['hook constructor at BCI 200', /\b200: invokespecial[^\n]+\$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC\."<init>"/.test(pluginText)],
    ['hook added at BCI 203', /\b203: invokeinterface[^\n]+java\/util\/List\.add:/.test(pluginText)],
    ['hook callback descriptor', hookText.includes('descriptor: ' + descriptors.hook_callback)],
    ['MIXIN callback gate', /\b4: if_acmpeq\s+8\s+7: return/.test(hookText)],
    ['registerMixins at BCI 152', /\b152: invokeinterface[^\n]+registerMixins:\(Ljava\/util\/List;\)V/.test(hookText)],
    ['coordinator singleton setter descriptor', coordinatorText.includes('descriptor: ' + descriptors.singleton_setter)],
    ['coordinator own start at BCI 1536', /\b1536: invokevirtual\s+#538[^\n]+Method start:\(\)V/.test(coordinatorText)],
    ['private start declaration', coordinatorText.includes('private void start();')],
    ['early helper start distinguished', /\b110: invokevirtual\s+#488[^\n]+\.start:\(\)V/.test(coordinatorText)],
    ['singleton field written at BCI 17', /\b17: putstatic\s+#370[^\n]+RIIOROOCRHOICHIRCOHRCOCHCOOICI:/.test(coordinatorText)]
  ];
  for (const [name, passed] of moreChecks) { assert.ok(passed, name); compactChecks.push({ name, passed }); }
  const modernSnapshot = text('evidence/source-snapshots/11-IROORICIORORHHCIRCHOCRHIOOCHHR.java').split(/\r?\n/);
  assert.ok(modernSnapshot[594].includes('new com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR()'));
  assert.equal(sources.bridge_config.membership_index, 49);
  compactChecks.push({ name: 'modern source line 595 constructs distinct owner and config membership index is 49', passed: true });
  const oldPipeline = fs.readFileSync(path.join(root, supplementalFiles[0]), 'utf8');
  assert.ok(oldPipeline.includes('ServiceLoader.load(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.class, var3)'));
  compactChecks.push({ name: 'source-only service-owner divergence retained', passed: true });
  const indexPath = path.join(root, refs.input);
  const indexSha = await fileHash(indexPath);
  save('evidence/input-integrity.json', { original_jar_sha256: original.sha256, initial_inputs: initialPins, additional_inputs: supplemental, reference_index: { path: refs.input, sha256: indexSha, bytes: fs.statSync(indexPath).size, rows_queried: refs.row_count, existing_regenerable_index: true }, original_outputs_intact: true, check_count: compactChecks.length, checks: compactChecks });

  const bytecodeBoundaries = [
    { id: 'module_factory', owner: M, method: 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', descriptor: descriptors.factory, offsets: { plugin_new: 0, plugin_init: 4, list_of: 7, areturn: 10 }, target: { owner: P, method: '<init>', descriptor: '()V' }, evidence: 'evidence/module.javap.txt', source: { path: 'decompiled/render-complete/readable/' + M + '.java', lines: [19, 23] }, confidence: 'HIGH_ORIGINAL_CODE_LOCAL_EDGE', launch_reachable: null },
    { id: 'plugin_hook_installation', owner: P, method: 'loadIchor', descriptor: descriptors.plugin_load, offsets: { init_value: 9, membership: 12, present_branch: 17, absent_return: 20, hook_list: 192, hook_new: 195, hook_init: 200, list_add: 203 }, target: { owner: H, method: '<init>', descriptor: descriptors.hook_ctor }, evidence: 'evidence/plugin.javap.txt', source: { path: 'decompiled/render-complete/readable/' + P + '.java', lines: [60, 79] }, gates: ['INIT membership', 'earlier version/resource/bridge setup succeeds'], confidence: 'HIGH_ORIGINAL_CODE_CONDITIONAL_EDGE', launch_reachable: null },
    { id: 'hook_configuration_registration', owner: H, method: 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', descriptor: descriptors.hook_callback, offsets: { mixin_value: 1, equal_branch: 4, mismatch_return: 7, bridge_combined_helper: 52, register_mixins: 152 }, target: { owner: 'com/moonsworth/lunar/ichor/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', method: 'registerMixins', descriptor: '(Ljava/util/List;)V' }, label_arguments: ['lunar', 'bridge_combined', 'bridge_<version id>', 'lunar_combined', 'lunar_<version id>'], labels_are_not_resolved_resource_paths: true, testing_default: 'false', evidence: 'evidence/mixin_hook.javap.txt', source: { path: 'decompiled/render-complete/readable/' + P + '.java', lines: [133, 149] }, gates: ['first callback argument is MIXIN'], confidence: 'HIGH_ORIGINAL_CODE_CONDITIONAL_EDGE', launch_reachable: null },
    { id: 'singleton_publication', owner: C, method: '<init>', descriptor: '()V', offsets: { setter_invocation: 58 }, target: { owner: C, method: 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', descriptor: descriptors.singleton_setter, offsets: { singleton_read: 0, null_branch: 3, duplicate_throw: 15, singleton_write: 17 } }, evidence: 'evidence/coordinator.javap.txt', source: { path: 'decompiled/render-complete/readable/' + C + '.java', lines: [197, 856, 862] }, fact: 'Instance is published before start and before constructor completion; non-null does not prove initialized.', confidence: 'HIGH_ORIGINAL_CODE_LOCAL_ORDER', launch_reachable: null },
    { id: 'constructor_calls_start', owner: C, method: '<init>', descriptor: '()V', offsets: { own_start_invocation: 1536, distinct_helper_start_invocation: 110 }, target: { owner: C, method: 'start', descriptor: '()V', visibility: 'private' }, evidence: 'evidence/coordinator.javap.txt', source: { path: 'decompiled/render-complete/readable/' + C + '.java', lines: [379] }, confidence: 'HIGH_ORIGINAL_CODE_LOCAL_EDGE', launch_reachable: null, completion_proven: false }
  ];
  const navigation = [
    { id: 'genesis_bootstrap_apply', source: G + '/genesis/Genesis.java', lines: [176, 181], helper_source: G + '/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI.java', helper_lines: [29, 45], original_descriptor: null, bytecode_offsets: null, evidence_level: 'SOURCE_ONLY' },
    { id: 'default_reflective_main', source: G + '/genesis/ClientGameBootstrap.java', lines: [70, 92, 118, 119, 196, 197, 239], version_source: G + '/CIORRIHHOHCOOOHRIIRORCORIIOIRH/OROIHROHIRIOOOCCICOOOICHRCOCHI.java', version_lines: [155, 660, 713, 715, 1152, 1278], config: 'decompiled/genesis/versions.conf', config_line: 19, default_target: 'net.minecraft.client.main.Main', actual_selected_target_proven: false, original_descriptor: null, bytecode_offsets: null, evidence_level: 'SOURCE_AND_EXTRACTED_RESOURCE_ONLY' },
    { id: 'game_loader_transformation', source: G + '/genesis/CIHOHRHCCIIHROIICOIICCHCHRHHOH.java', lines: [89, 131], original_descriptor: null, bytecode_offsets: null, caveats: ['cache/resume/exclusion/already-loaded branches', 'matching canonical pipeline API not proven'], evidence_level: 'SOURCE_ONLY' },
    { id: 'modern_minecraft_initialization', owner: modern, source: 'decompiled/modern/' + modern + '.java', class_mixin_lines: [201, 202], config: sources.bridge_config, branches: [{ callback: 'impl$run', source_lines: [562, 571], annotation_range: { max: 39 }, target_method: 'run', at: 'HEAD' }, { callback: 'impl$init$end', source_lines: [547, 560], annotation_range: { min: 40 }, target_method: '<init>(Lnet/minecraft/client/main/GameConfig;)V', at_target: 'Lnet/minecraft/client/Minecraft;framebufferSizeChanged$v26_2()V' }], common_helper: 'impl$init', helper_lines: [574, 595], constructor_source_line: 595, constructed_owner: O, canonical_owner: C, owners_equated: false, annotation_interpreter_verified: false, injection_applied: false, original_descriptor: null, bytecode_offsets: null, evidence_level: 'SOURCE_AND_EXTRACTED_RESOURCE_ONLY' }
  ];
  const commandRecords = [
    { command: "& './decompiled/agent45-wave2/35-bootstrap-bridge/inspect-original.ps1'", exit_code: 0, details: 'evidence/javap-commands.json', result: '5 original-JAR disassemblies and original manifest/service/class hashes' },
    { command: 'node ./decompiled/agent45-wave2/35-bootstrap-bridge/scan-static.cjs', exit_code: 0, result: '17432 original constant pools parsed; 19 source snapshots; existing index query' },
    { command: 'node ./decompiled/agent45-wave2/35-bootstrap-bridge/finalize.cjs', receipt: 'evidence/final-verification.json', result: 'source/resource validation, extra input pins, final machine report and integrity manifest' },
    { executable: javap, arguments: ['-version'], exit_code: version.status, details: 'evidence/tool-versions.json' }
  ];
  const future = ['result.json', 'inventory.json', 'evidence/final-verification.json'];
  const changedFiles = [...new Set([...files(owned).map(rel), ...future.map(p => rel(path.join(owned, p)))])].sort();
  const result = {
    schema: 'agent45-wave2-task35-bootstrap-bridge-v1', task: 35,
    status: 'PARTIAL_STATIC_PROOF_END_TO_END_BRIDGE_UNRESOLVED',
    owned_directory: rel(owned),
    objective: 'Trace Genesis -> ClientGameBootstrap -> reflective Minecraft main -> canonical Lunar runtime coordinator construction/start without executing the target.',
    new_original_bytecode_proof: true, no_new_proof_obtained: false,
    launcher_to_runtime_coordinator_connection_proven: false,
    canonical_coordinator_construction_caller_identified: false,
    runtime_activation_proven: false, whole_client_readiness_claimed: false,
    original_archive: { path: original.jar, sha256: original.sha256, entry_count: original.entry_count, class_count: original.class_count, selected_class_hashes: original.classes },
    proven_original_code_boundaries: bytecodeBoundaries,
    archive_metadata: { resources: original.resources, caveat: 'Provider declaration does not prove discovery or activation.', evidence: 'evidence/original-archive.json' },
    negative_evidence: { original_classes_parsed: pool.classes_parsed, class_parse_failures: pool.failures, constructor_methodrefs: pool.constructor_methodrefs.length, coordinator_start_methodrefs: pool.start_methodrefs.length, exact_coordinator_string_constants: pool.exact_coordinator_string_constants.length, old_namespace_methodrefs: pool.unmatched_namespace_methodrefs.length, coordinator_class_ref_entries: pool.coordinator_class_ref_count, instruction_index_rows: refs.row_count, constructor_call_sites: refs.constructor_call_count, allocation_sites: refs.allocation_count, start_call_sites: refs.start_call_count, limitations: pool.limits, evidence: ['evidence/original-constant-pool-scan.json', 'evidence/existing-reference-index-query.json'] },
    source_only_navigation: navigation,
    unresolved_edges: [
      { id: 'matching_service_and_api', reason: 'Genesis source ServiceLoader uses RHHIHCHCOHORHOCHRHCIIHRCIRIOOR; canonical provider metadata uses OOOIOHCCCRHHIIRHHIORRIOIRORICO. No matching bytecode or mapping equates them.' },
      { id: 'canonical_hook_dispatch_and_resource_names', reason: 'Hook dispatcher, naming-helper superclass and matching version resources are not supplied in the canonical archive; labels cannot be promoted to proved external resource paths.' },
      { id: 'minecraft_main_to_injection_target', reason: 'Actual matching Minecraft main/constructor/run bytes and selected launch/version/cache configuration are not verified.' },
      { id: 'modern_constructor_to_canonical_identity', reason: 'Modern source constructs ' + O + ', but canonical coordinator is ' + C + '; matching original class bytes or mappings unavailable.' },
      { id: 'runtime_activation', reason: 'Static-only task; no target launch or transformed runtime observation performed.' }
    ],
    reused_task15_evidence: { source: supplementalFiles[6], scan_summary: supplementalFiles[7], archive_paths: 2464, readable_archives: 2376, errors: 88, original_genesis_hits: 0, task35_reran_scan: false, caveats: ['malformed/unreadable and disappearing archive inputs', 'no recursive nested archive scan', 'no prefixed snapshot-entry scan', 'only listed repository roots and JAR/ZIP suffixes'] },
    existing_guide_comparison: { paths: ['fabric-mod/docs/deobfuscation/README.md', 'fabric-mod/docs/deobfuscation/CORE-SYSTEMS.md'], result: 'Adds factory/registration gates, singleton-before-start ordering, independent absence of constructor Methodrefs and a qualified source/config injection candidate; preserves guide distinction between operands and activation.', scope: 'Inspected guides only; not a novelty claim across all repository artifacts.' },
    measurements: { selected_original_javap_classes: 5, initial_source_resource_snapshots: 19, supplemental_source_report_snapshots: supplemental.length, mixin_config_membership_index: 49, newly_recovered_identities: 0, new_admissions: 0, main_jar_metric_delta: 0 },
    commands: commandRecords,
    evidence_paths: files(evidence).map(local).concat(['evidence/final-verification.json']).sort(),
    caveats: ['Five proven boundaries are local conditional/static edges, not an end-to-end reachability proof.', 'Source-only descriptors/offsets intentionally remain unverified.', 'Different obfuscated owners must not be joined by apparent role alone.', 'No source identity, strict recovery or runtime activation certificate.', 'Historical external donor was not accessed or rehashed.'],
    next_action: 'Stage authorized matching original Genesis/Ichor, modern/version and Minecraft archives inside repository inputs. Pin hashes; prove compatible provider discovery, hook dispatch/naming/version selection, main-to-injection flow and modern-to-canonical coordinator identity before joining to constructor BCI 1536.',
    execution: { target_classes_executed: false, client_launched: false, native_libraries_executed: false, network_used: false, nested_agents_used: false, git_used: false, compiler_used: false, dependencies_installed: false, external_donor_accessed: false, shared_files_modified: [] },
    changed_files: changedFiles,
    inventory: 'inventory.json', final_verification: 'evidence/final-verification.json'
  };
  save('result.json', result);
  const inventoryRecords = [];
  for (const p of changedFiles) {
    const absolute = path.join(root, p);
    const excluded = ['inventory.json', 'evidence/final-verification.json'].includes(local(absolute));
    inventoryRecords.push({ path: p, bytes: excluded ? null : fs.statSync(absolute).size, sha256: excluded ? null : await fileHash(absolute), hash_exclusion: excluded ? 'Self/final-receipt cycle avoided; final receipt hashes report, result and inventory.' : null });
  }
  save('inventory.json', { scope: rel(owned), files: inventoryRecords, result_and_report_are_included: true });
  const reread = parse('result.json');
  assert.equal(reread.status, 'PARTIAL_STATIC_PROOF_END_TO_END_BRIDGE_UNRESOLVED');
  assert.equal(reread.launcher_to_runtime_coordinator_connection_proven, false);
  assert.equal(reread.proven_original_code_boundaries.length, 5);
  assert.deepEqual([...reread.changed_files].sort(), changedFiles);
  const report = text('REPORT.md');
  assert.ok(report.includes('END_TO_END_BRIDGE_UNRESOLVED') && report.includes('1536') && report.includes('**17,432/17,432**'));
  assert.ok(!report.includes('1055–1061'));
  for (const pin of supplemental) assert.equal(await fileHash(path.join(evidence, pin.snapshot.replace(/^evidence\//, ''))), pin.sha256);
  for (const entry of inventoryRecords.filter(x => x.sha256)) assert.equal(await fileHash(path.join(root, entry.path)), entry.sha256);
  const receipt = {
    status: 'PASS_STATIC_EVIDENCE_PACKAGE_INTEGRITY',
    command: 'node ./decompiled/agent45-wave2/35-bootstrap-bridge/finalize.cjs',
    target_proof_status: reread.status,
    completed_utc: new Date().toISOString(),
    checks: compactChecks,
    source_snapshots_hash_verified: initialPins.length + supplemental.length,
    outputs_hash_verified: inventoryRecords.filter(x => x.sha256).length,
    report_sha256: await fileHash(path.join(owned, 'REPORT.md')),
    result_sha256: await fileHash(path.join(owned, 'result.json')),
    inventory_sha256: await fileHash(path.join(owned, 'inventory.json')),
    report_result_readback: true,
    exact_file_inventory_matches: true,
    end_to_end_bridge_proven: false,
    target_executed: false,
    verification_is_static_package_integrity_not_runtime_oracle: true
  };
  save('evidence/final-verification.json', receipt);
  assert.deepEqual(files(owned).map(rel).sort(), changedFiles);
  console.log(JSON.stringify({ status: reread.status, verification: receipt.status, changed_files: changedFiles.length, original_classes_parsed: pool.classes_parsed, original_constructor_methodrefs: pool.constructor_methodrefs.length, snapshots_verified: receipt.source_snapshots_hash_verified, launcher_to_coordinator_proven: false, report: rel(path.join(owned, 'REPORT.md')), result: rel(path.join(owned, 'result.json')) }, null, 2));
})().catch(e => { console.error(e.stack || e); process.exitCode = 1; });
