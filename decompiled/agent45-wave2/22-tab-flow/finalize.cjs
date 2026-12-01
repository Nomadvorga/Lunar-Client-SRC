// Assemble reports from saved evidence. Static file processing only.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../..');
const owned = path.relative(root, __dirname).replaceAll('\\', '/');
const read = p => fs.readFileSync(path.resolve(root, p), 'utf8').replace(/^\uFEFF/, '');
const json = p => JSON.parse(read(p));
const hash = p => crypto.createHash('sha256').update(fs.readFileSync(path.resolve(root, p))).digest('hex');
const write = (p, data) => fs.writeFileSync(path.join(__dirname, p), JSON.stringify(data, null, 2) + '\n');
const original = json(owned + '/evidence/original-manifest.json');
const proof = json(owned + '/evidence/method-proof.json');
const sources = json(owned + '/evidence/source-proof.json');
const audit = json(owned + '/evidence/callsite-audit.json');
const source = (alias, ...lines) => ({ alias, path: sources[alias].path, lines });
const finding = (id, status, claim, methodIds, sourceRefs) => ({ id, status, claim, methods: methodIds,
  offsets: Object.fromEntries(methodIds.map(m => [m, proof.checked_sites.filter(s => s.method === m).map(s => s.offset)])), source: sourceRefs });
const findings = [
  finding('F1', 'PROVED_STATIC', 'Native TAB binds tabKeybind to the existing vanilla player-list key object; keybind base stores the owning module, registers the keybind, and defaults the short-release threshold to 200 ms.',
    ['tab_init', 'keybind_bind_vanilla', 'keybind_base_init'], [source('tab', '52-54'), source('keybind', '64-68'), source('keybindBase', '33-46')]),
  finding('F2', 'PROVED_ORIGINAL_BOOTSTRAP_BINDING', 'TAB configure PCs 82/87 bind bootstrap 4 to IOHOIIIRIHIICHRRHORRRCIRRRORRI()V as press Runnable; PCs 91/96 bind bootstrap 5 to CHHRICCRCCOORIRCOOCOHRRHRRROCO(Z)V as release BooleanConsumer; PC 105 disables the generic screen restriction.',
    ['tab_configure', 'press_register', 'release_register', 'screen_gate_setter'], [source('tab', '87-101'), source('keybindBase', '54-66')]),
  finding('F3', 'PROVED_STATIC', 'Common dispatch gates matching key and enabled owner, records currentTimeMillis and down=true before press callbacks, then clears down on release and supplies true iff elapsed <= threshold. Equality is short; the default threshold is configurable.',
    ['dispatch', 'keybind_ready', 'keybind_base_init'], [source('keybindDispatcher', '46-85'), source('keybind', '125-137'), source('keybindBase', '179-186')]),
  finding('F4', 'PROVED_STATIC_STATE_TRANSITIONS', 'Press with no screen sets active=true if inactive, otherwise resets the keybind timestamp to zero. Release preserves active only if toggleKeyTab and the dispatcher boolean are both true, and clears it otherwise. No rendering or disable-reset behavior follows merely from this state machine.',
    ['tab_press', 'tab_release', 'tab_active'], [source('tab', '87-101', '357-359'), source('screenUtil', '116-135')]),
  finding('F5', 'PROVED_STATIC_RECORDING_CONSUMER', 'The replay snapshot chooses TAB.isActive() when TAB is enabled and vanilla player-list bridge$isKeyDown() otherwise, then records TAB state on change or forced snapshot. This is not the native display-render consumer.',
    ['replay_consumer'], [source('replayKeySnapshot', '27-33')]),
  finding('F6', 'PROVED_STATIC_LOCAL_RENDER_CALLS', 'The numeric-ping helper checks enabled and displayPingAsNumber, turns its supplied int into a string, chooses fixed/dynamic color and shadow, right-aligns by measured string width, and issues actual font-helper calls at PCs 106/137. The producing render caller and supplied ping source are unresolved.',
    ['ping_draw'], [source('tab', '168-181')]),
  finding('F7', 'PROVED_STATIC_PREDICATE', 'Ping-filter predicate is (n<0)||(skyblockPredicate("skyblock")&&n==1)||(enabled&&hidePing)||(n<=0)||(n>500&&hidePingIfOver500). Enabled gates only hidePing. The numeric-draw method does not invoke this filter; caller suppression semantics and order remain unknown.',
    ['ping_filter'], [source('tab', '184-191')]),
  finding('F8', 'PROVED_STATIC', 'Dynamic ping color selects fixed for n<0, low for 0..64, medium for 65..119, high for 120..249, and extreme for >=250.',
    ['ping_color'], [source('tab', '194-207')]),
  finding('F9', 'PROVED_STATIC_LOCAL_RENDER_CALLS', 'Icon wrappers check global tabLogo/tabBadge and call size-8 static helpers, with badge x+1. Helpers query icon state by supplied UUID, guard absent records/images, and pass record-derived colors/image data into image draws (logo PCs 123/174, badge PC 51). These methods do not themselves gate on TAB enabled or right-icon placement.',
    ['logo_wrapper', 'badge_wrapper', 'logo_draw', 'badge_draw', 'global_logo_getter', 'global_badge_getter'], [source('tab', '109-165'), source('generalSettings', '73-74', '598-604')]),
  finding('F10', 'PROVED_STATIC_PREDICATE_CONSUMER', 'TAB right-icon gate returns enabled && showLunarIconsOnRight. General settings directly consumes it and computes (tabRightIconGate && globalTabLogo) || globalTabBadge. Final layout/render caller remains unresolved.',
    ['right_icon_gate', 'global_icon_gate'], [source('tab', '218-219'), source('generalSettings', '359-360')]),
  finding('F11', 'PROVED_STATIC_RESOURCE_READ', 'TAB retains Hypixel location resource, but hide-NPC gate actually reads its static singleton/current observable state and checks lobbyname non-null, gated by enabled and hideNPC. This proves a local resource-state dependency, not per-player NPC filtering or TabDisplayNameSnapshotResource consumption.',
    ['tab_init', 'hide_npc_gate', 'location_getter', 'location_lobby_gate'], [source('tab', '27', '210-211'), source('locationResource', '22-25', '165-166'), source('locationState', '31-33', '48-49'), source('eventResourceDoc', '141-147')]),
  finding('F12', 'PROVED_GETTERS_UNRESOLVED_RENDER_CONSUMER', 'Header/footer color and disable getters return setting objects via field loads; no external owner-qualified direct caller of these getters appears in the supplied index. Actual text acquisition, visibility, colors, and composition are unresolved.',
    ['header_color_getter', 'footer_color_getter', 'disable_header_getter', 'disable_footer_getter'], [source('tab', '29-30', '35-36', '232-239', '262-269')]),
  finding('F13', 'SEPARATE_LAYER_SOURCE_REVIEW_ONLY', 'Apollo ModTab declares notify-client options. A separately source-reviewed generic route matches module/setting paths and applies SERVER overrides. That generic route was not original-bytecode- or transport-verified here and does not establish native rendering.',
    [], [source('apolloModTab', '11-38'), source('apolloRoute', '113-122', '165-205', '207-216')])
];
const unknowns = [
  { id: 'U1', claim: 'Final native player-list display hook and choice of active versus vanilla key state.', evidence_needed: 'Original player-list adapter/transformer/render caller with explicit gate invocation.' },
  { id: 'U2', claim: 'Header/footer component input, option consumption, visibility and final composition.', evidence_needed: 'Original display callsites reading the native setting getters and drawing the supplied components.' },
  { id: 'U3', claim: 'Player ping/UUID/coordinate producers, ping-filter boolean meaning, and filter-before-draw order.', evidence_needed: 'Original caller passing per-player data to the verified helper descriptors.' },
  { id: 'U4', claim: 'Right-icon layout consumer and per-player NPC classifier/filter action.', evidence_needed: 'Caller using global/right-icon predicate or hide-NPC gate to change layout/player collection.' },
  { id: 'U5', claim: 'TabDisplayNameSnapshotResource contribution to native TAB rendering.', evidence_needed: 'A connected resource read and draw-data argument flow, distinct from the proven Hypixel location gate.' },
  { id: 'U6', claim: 'Runtime key repeats, disable/reenable reset, clock anomalies, and threshold overrides.', evidence_needed: 'Additional event producer/lifecycle/static callsite evidence; no runtime experiment performed.' },
  { id: 'U7', claim: 'End-to-end Apollo delivery/override activation, version-adapter dispatch, and visible/GPU output.', evidence_needed: 'Transport plus original native consumer linkage; declaration or source-only routing is insufficient.' }
];
function files(dir) {
  return fs.readdirSync(dir, { withFileTypes: true }).flatMap(e => e.isDirectory() ? files(path.join(dir, e.name)) : [path.relative(root, path.join(dir, e.name)).replaceAll('\\', '/')]);
}
const changed = [...new Set([...files(__dirname), owned + '/result.json', owned + '/evidence/validation.json', owned + '/evidence/artifact-manifest.json'])].sort();
const result = {
  task: 22, topic: 'tab-flow', status: 'STATIC_KEYBIND_GATE_RESOLVED_PARTIAL_RENDER_ROUTE', new_proof_obtained: true,
  confidence: 'HIGH for saved original operands, bootstrap callback bindings, local state flow and local render-helper calls; final render route and runtime remain unproved',
  summary: 'Resolved native TAB press/release timing and active-state gate, a replay recording consumer, ping/font and UUID/icon helper consumption, right-icon predicate composition, and Hypixel lobby-state dependency. Header/footer and final player-list render invocation remain unresolved.',
  owned_directory: owned, original_jar_sha256: original.jarSha256Before,
  runtime_activation_proven: false, full_native_display_route_proven: false,
  target_execution_performed: false, network_accessed: false, shared_edits: false, nested_agents_used: false, git_operations_used: false,
  compilation_or_strict_roundtrip: 'not applicable: static flow analysis; no recovered class or source edited/compiled',
  proof_boundary: 'Original bytecode verifies local calls and state bindings. A separate replay consumer records state. Apollo declarations/source routing do not prove player-list rendering. Negative callsite results concern explicit owner-qualified references in this original-JAR index only.',
  measurements: { original_classes_disassembled: original.classes.length, original_class_bytes: original.classes.reduce((a,c) => a + c.classLength, 0),
    selected_original_method_bodies: Object.keys(proof.methods).length, checked_original_instruction_sites: proof.checked_sites.length,
    verified_bootstrap_callback_bindings: proof.bootstrap_bindings.length, source_files_with_frozen_excerpts: Object.keys(sources).length,
    selected_index_rows: audit.selected_rows, original_index_class_entries: audit.index_report.counters.class_entries,
    original_index_parsed: audit.index_report.counters.parsed, original_index_failed: audit.index_report.counters.failed,
    external_direct_tab_invocations: audit.external_direct_calls.length, external_bootstrap_handles_to_tab: audit.external_bootstrap_handles.length },
  source_files: Object.fromEntries(Object.entries(sources).map(([alias, s]) => [alias, { path: s.path, sha256: s.sha256, lines: s.excerpts.map(e => `${e.start_line}-${e.end_line}`) }])),
  method_evidence: Object.fromEntries(Object.entries(proof.methods).map(([id, m]) => [id, { owner: m.owner, name: m.name, descriptor: m.descriptor,
    evidence: m.evidence, evidence_lines: m.evidence_lines, checked_offsets: proof.checked_sites.filter(s => s.method === id).map(s => s.offset) }])),
  keybind_model: { threshold_default_ms: 200, threshold_is_configurable: true, press: 'if no current screen: active ? timestamp=0L : active=true',
    release_boolean: '(System.currentTimeMillis() - timestamp) <= threshold', release: 'if !(toggleKeyTab && release_boolean): active=false',
    assumptions: ['Eligible event passes matching-key and enabled-owner dispatcher gates.', 'Repeated DOWN delivery was not established; no !isDown guard exists in the down branch.', 'Timestamp-zero toggle-off deduction requires now - 0 > threshold.', 'No automatic reset on module disable is proved.'] },
  ping_filter_expression: '(ping < 0) || (skyblockPredicate("skyblock") && ping == 1) || (isEnabled() && hidePing) || (ping <= 0) || (ping > 500 && hidePingIfOver500)',
  findings, remaining_unknowns: unknowns,
  external_calls: audit.external_direct_calls, negative_callsite_scope: audit.scope,
  commands: ["node 'decompiled/agent45-wave2/22-tab-flow/collect-index.cjs'", "& './decompiled/agent45-wave2/22-tab-flow/collect-original.ps1'",
    "node 'decompiled/agent45-wave2/22-tab-flow/collect-proof.cjs'", "node 'decompiled/agent45-wave2/22-tab-flow/finalize.cjs'"],
  artifacts: { original_manifest: 'evidence/original-manifest.json', original_method_proof: 'evidence/method-proof.json', source_proof: 'evidence/source-proof.json',
    callsite_audit: 'evidence/callsite-audit.json', validation: 'evidence/validation.json', artifact_hashes: 'evidence/artifact-manifest.json' },
  changed_files: changed
};
write('result.json', result);

// Read back generated JSON and verify frozen sources, complete artifact set, and original identity.
const reread = json(owned + '/result.json');
assert.equal(reread.task, 22);
assert.equal(reread.new_proof_obtained, true);
assert.equal(reread.findings.length, 13);
assert.equal(reread.remaining_unknowns.length, 7);
assert.equal(hash(original.jar), original.jarSha256Before);
for (const s of Object.values(sources)) assert.equal(hash(s.path), s.sha256, 'Source changed: ' + s.path);
for (const c of original.classes) {
  assert.equal(c.javapExit, 0);
  assert.equal(fs.statSync(path.join(__dirname, 'evidence', c.alias + '.javap.stderr.txt')).size, 0);
}
for (const f of reread.changed_files) assert.ok(f.startsWith(owned + '/'), 'Outside ownership: ' + f);
const report = read(owned + '/REPORT.md');
for (const required of ['125 checked instruction sites', '**200 ms**', 'Apollo delivery is a different layer', 'Remaining unknowns:', original.jarSha256Before]) assert.ok(report.includes(required), 'Missing report content: ' + required);
for (const [alias, s] of Object.entries(sources)) assert.ok(report.includes(s.path), 'Missing report source path: ' + alias);
for (const f of reread.findings) {
  for (const m of f.methods) assert.ok(reread.method_evidence[m], 'Unknown method reference: ' + m);
  for (const ref of f.source) for (const span of ref.lines) {
    const [start, end = start] = span.split('-').map(Number);
    for (let line = start; line <= end; line++) assert.ok(sources[ref.alias].excerpts.some(e => e.start_line <= line && e.end_line >= line), 'Unfrozen source reference: ' + ref.alias + ':' + line);
  }
}
for (const s of Object.values(sources)) {
  const lines = read(s.path).split(/\r?\n/);
  for (const e of s.excerpts) for (const l of e.lines) assert.equal(l.text, lines[l.line - 1], 'Source excerpt drift: ' + s.path + ':' + l.line);
}
assert.ok(!proof.methods.ping_draw.instructions.some(i => i.text.includes('ICHOCHCHOIORIOCHHCOROIIRICICIC:')));
for (const id of ['logo_wrapper', 'badge_wrapper', 'logo_draw', 'badge_draw']) assert.ok(!proof.methods[id].instructions.some(i => i.text.includes('isEnabled:') || i.text.includes('ICOIRHHRIRCIIIHOCOHHOCCICOHCIR:')));
write('evidence/validation.json', { status: 'PASS', target_execution: false,
  checks: { result_json_read_back: true, original_jar_hash_matches: true, frozen_source_hashes_match: true,
    nine_javap_exits_zero: true, nine_stderr_sidecars_empty: true, changed_file_paths_within_owned_directory: true,
    report_key_content_present: true, report_source_paths_complete: true, all_json_artifacts_parse: true,
    finding_method_references_valid: true, finding_source_ranges_frozen: true, frozen_excerpt_text_matches_sources: true,
    numeric_draw_does_not_call_filter: true, icon_helpers_have_no_local_enabled_or_right_icon_gate: true },
  counts: { findings: reread.findings.length, explicit_unknowns: reread.remaining_unknowns.length,
    selected_original_methods: Object.keys(proof.methods).length, checked_instruction_sites: proof.checked_sites.length, callback_bindings: proof.bootstrap_bindings.length,
    owned_files: reread.changed_files.length },
  limitations: ['Ownership check validates this task output inventory; it is not a whole-workspace diff audit.', 'Static artifact checks do not execute or validate runtime behavior.'] });
const allFiles = files(__dirname).sort();
for (const f of allFiles.filter(f => f.endsWith('.json'))) json(f);
const hashEntries = allFiles.filter(f => !f.endsWith('/artifact-manifest.json')).map(p => ({ path: p, bytes: fs.statSync(path.resolve(root, p)).size, sha256: hash(p) }));
write('evidence/artifact-manifest.json', { algorithm: 'SHA-256', self_hash_excluded: true, files: hashEntries });
assert.deepEqual(files(__dirname).sort(), reread.changed_files);
for (const f of json(owned + '/evidence/artifact-manifest.json').files) assert.equal(hash(f.path), f.sha256);
console.log(JSON.stringify({ status: 'PASS', report: owned + '/REPORT.md', result: owned + '/result.json', files: files(__dirname).length,
  findings: reread.findings.length, unknowns: reread.remaining_unknowns.length, checked_sites: proof.checked_sites.length,
  jar_unchanged: true, artifact_hashes_verified: hashEntries.length }, null, 2));
