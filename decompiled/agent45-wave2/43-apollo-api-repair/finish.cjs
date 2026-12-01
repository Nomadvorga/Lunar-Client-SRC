'use strict';
// Final local readback and append-only addendum; no target/native/network execution.
const fs = require('fs'), path = require('path'), crypto = require('crypto');
const O = __dirname, A = path.join(O, 'attempt-02'), R = path.resolve(O, '../../..');
const B = path.join(R, 'fabric-mod/build/agent45-wave2/43-apollo-api-repair');
const rel = p => path.relative(R, p).replaceAll('\\', '/');
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const must = (b, m) => { if (!b) throw Error(m); };
const json = p => JSON.parse(fs.readFileSync(p, 'utf8'));
function info(p) { const b = fs.readFileSync(p); return { path: rel(p), bytes: b.length, sha256: sha(b) }; }
function write(p, value) {
  p = path.resolve(p); must(p.startsWith(O + path.sep), 'Owned output required');
  fs.mkdirSync(path.dirname(p), { recursive: true });
  fs.writeFileSync(p, typeof value === 'string' ? value : JSON.stringify(value, null, 2) + '\n', { flag: 'wx' });
}
function walk(d) { return fs.readdirSync(d, { withFileTypes: true }).flatMap(e => e.isDirectory() ? walk(path.join(d, e.name)) : [path.join(d, e.name)]).sort(); }
function supplement() {
  const old = path.join(R, 'decompiled/roundtrip-candidates/apollo-api-v10');
  const selection = json(path.join(old, 'selection.json'));
  const originalRows = selection.original_closure.map(x => {
    const p = path.join(old, 'evidence/original-inspection-only', x.entry);
    const bad = fs.readFileSync(p), envelope = JSON.parse(bad.toString('utf8'));
    must(envelope.type === 'Buffer' && Array.isArray(envelope.data) && envelope.data.every(n => Number.isInteger(n) && n >= 0 && n <= 255), 'Invalid historical original snapshot envelope');
    const decoded = Buffer.from(envelope.data);
    must(sha(decoded) === x.sha256 && decoded.length === x.bytes && decoded.readUInt32BE(0) === 0xcafebabe, 'Historical original snapshot payload differs from original member pin');
    return { entry: x.entry, malformed_saved_snapshot: info(p), decoded_payload_bytes: decoded.length, decoded_payload_sha256: sha(decoded), agrees_with_original_jar_member_pin_rechecked_during_prepare: true };
  });
  const forks = json(path.join(A, 'evidence/fork-manifest.json')).copied_files;
  const stable = forks.map(x => {
    const upstream = info(path.resolve(R, x.upstream.path)), fork = info(path.resolve(R, x.fork.path));
    must(upstream.sha256 === x.upstream.sha256 && fork.sha256 === x.fork.sha256 && upstream.sha256 === fork.sha256, 'Fork/upstream changed');
    return { upstream, fork, unchanged: true };
  });
  const pinned = json(path.join(A, 'evidence/pre-native-input-pins.json'));
  const ext = pinned.extension_lookup.map(d => {
    must(fs.existsSync(d.path) === d.exists, 'Extension directory existence changed');
    const now = d.exists ? walk(d.path).map(info) : [];
    must(JSON.stringify(now) === JSON.stringify(d.files), 'JDK extension inventory changed');
    return { path: d.path, unchanged: true, files: now };
  });
  const independent = json(path.join(A, 'evidence/independent-archive-readback.json'));
  const memberTotal = independent.archives.reduce((n, x) => n + x.member_count, 0);
  must(memberTotal === 37, 'Expected 37 total archive members');
  write(path.join(A, 'evidence/provenance-supplement.json'), { schema: 'task43-static-provenance-supplement-v1', observed_utc: new Date().toISOString(), additional_original_snapshot_finding: 'The same H1 Buffer-serialization bug affects nine original-inspection-only snapshots. Their JSON payloads equal the original JAR member pins already rechecked in preparation. These malformed historical snapshots remain untouched and are not supplied to any compiler/adapter/verifier in this attempt.', historical_original_snapshots: originalRows, original_snapshots_rewritten: false, upstream_forks_stable: stable, jdk_extension_lookup_stable: ext, independent_zip_readback_clarification: 'The PowerShell console summary displayed members:null because Measure-Object did not read dictionary keys. Durable per-archive member_count and all per-member SHA-256 results are present and correct; their arithmetic sum is 37. The readback was not rerun or rewritten.', independent_archive_count: independent.archives.length, independent_archive_member_count: memberTotal, target_classes_loaded_or_executed: false });
  console.log(JSON.stringify({ phase: 'supplement', historical_original_json_envelopes: originalRows.length, stable_forks: stable.length, independent_archive_members: memberTotal }));
}
function rootReport() {
  const result = json(path.join(A, 'result.json'));
  const reportPath = path.join(A, 'REPORT.md');
  must(result.new_proof_obtained && result.measurements.adapted_strict.matched === 9, 'Attempt 02 incomplete');
  const supplementData = json(path.join(A, 'evidence/provenance-supplement.json'));
  const attemptInventory = json(path.join(A, 'evidence/terminal-inventory.json'));
  for (const row of attemptInventory.files) {
    const now = info(path.resolve(R, row.path));
    must(now.sha256 === row.sha256 && now.bytes === row.bytes, 'Attempt inventory drift: ' + row.path);
  }
  const rootResult = { ...result, owned_tree: rel(O), detailed_attempt: rel(A), primary_report: rel(path.join(O, 'REPORT.md')), detailed_report: rel(reportPath), initial_attempt: { status: 'PREPARATION_STOPPED_BEFORE_NATIVE_MEASUREMENTS', reason: 'Current verifier differs from exact historical H1 hash; unchanged current and historical versions were both pinned in attempt-02.', retained_evidence: rel(path.join(O, 'evidence')), copied_sources_tools_dependencies_retained: true }, incidental_finding: 'The same serialization bug also affects nine original-inspection-only JSON snapshots; validated payload hashes agree with original JAR member pins. No old snapshot was rewritten or used as measurement input.', additional_evidence: rel(path.join(A, 'evidence/provenance-supplement.json')), independent_archive_members_checked: supplementData.independent_archive_member_count, changed_files_manifest: rel(path.join(O, 'changed-files.json')), terminal_inventory: rel(path.join(O, 'terminal-inventory.json')), command_record_addendum: ['Initial `node .../repair.cjs prepare` failed before native processes; a second prepare used new attempt-02 destinations.', 'node decompiled/agent45-wave2/43-apollo-api-repair/finish.cjs supplement', 'node decompiled/agent45-wave2/43-apollo-api-repair/finish.cjs root'], wrapper_commands_are_not_target_or_jvm_measurements: true };
  write(path.join(O, 'result.json'), rootResult);
  write(path.join(O, 'REPORT.md'), `# Task 43 — Apollo API provenance repair\n\n**Raw provenance reconciled and fresh adapted strict 9/9 MATCH; zero admissions.**\n\nThe all-nine raw discrepancy has a concrete, lossless explanation: old \`apollo-api-v10/h1.cjs\` line 8 serializes a Node Buffer as JSON, and line 39 uses that writer for raw class preservation. The durable raw \`.class\` files and raw archive therefore contain JSON envelopes. All nine decoded payloads exactly match the historical H1 compiler inventory, saved independent build-output archive, and live old build. Historical files, hashes and seals were left untouched.\n\nA fresh isolated Temurin JDK8 compile of the same five unchanged source units reproduced every H1 raw hash. Raw strict: **5 MATCH / 4 MISMATCH**, with only the four nested builders' \`build()\` StackMapTables differing. Unchanged candidate-only frame pruning changed four frames/slots in four classes; all nine independent byte audits passed. Fresh adapted strict is **9 MATCH / 0 MISMATCH / 0 unresolved / 0 missing / 0 errors**, confirmed separately by both the current and historical unmodified verifier. Every fresh adapted hash matches the saved adapted inventory. Five binary-safe archives passed 37 independent .NET member/hash checks.\n\nDetailed report: [attempt-02/REPORT.md](attempt-02/REPORT.md). Machine-readable result: [result.json](result.json). Exact raw/compiler/adapter reconciliation: [attempt-02/evidence/raw-provenance-reconciliation.json](attempt-02/evidence/raw-provenance-reconciliation.json). Fresh strict reports, helper/target argv, compiler diagnostics, complete source/dependency/toolchain pins, binary emissions, archive readbacks and before/after historical hashes are retained in that attempt. The inventory records ${result.original_and_saved_packages_unchanged.files} historical candidate/review/build files unchanged.\n\nPreparation attempt 01 stopped on the historical verifier hash guard before any native measurements. Its copied inputs and failure evidence remain at this root. Attempt 02 uses separate new directories, records both verifier hashes, and adds the exact historical-verifier 9/9 check. Both verifiers retain the same structural policy; the inspected current-source difference is in JSON escaping. There were 19 JVM measurements in attempt 02 (one target compile, one helper compile, two version queries, one candidate snapshot, one candidate prune, nine byte audits and four strict invocations); no native measurement was silently replayed. The full root file list also includes retained attempt-01 inputs and this final addendum. See [changed-files.json](changed-files.json) and [terminal-inventory.json](terminal-inventory.json).\n\nThe same serialization bug also affects the old nine \`original-inspection-only\` snapshots. Their JSON payload hashes agree with the actual original-JAR member hashes rechecked here. They remain untouched and were never used as measurement inputs. [attempt-02/evidence/provenance-supplement.json](attempt-02/evidence/provenance-supplement.json) preserves that finding, upstream/fork stability, JDK extension rechecks, and a console-only readback-total issue: the PowerShell summary printed \`members:null\`, while its complete durable per-member checks and per-archive counts correctly sum to 37. No readback evidence was rewritten or rerun.\n\n**Reservation/admission remains blocked for coordinator action.** The latest pinned ledger snapshot is admissions-016, 331 ordinary + 332 adapted = 663. This task does not independently rebuild the global admission chain or release/consume the five-owner/nine-identity pending reservation. The coordinator should review this separate addendum, reconcile current reservations against the append-only ledger, then decide any admission. No class or source unit is admitted here.\n\nStructural agreement does not prove original-source identity, original-class byte identity, full JVM verification, runtime/linkage behavior, standalone dependency closure or whole-client readiness. No shared edits, network, dependency installation, Git operation, nested agent, target/client/native-library/service execution occurred. Only \`decompiled/agent45-wave2/43-apollo-api-repair/\` and its matching \`fabric-mod/build/agent45-wave2/43-apollo-api-repair/\` were written. Whole-client readiness remains **UNKNOWN**.\n`);
  const all = [...walk(O), ...walk(B)].filter(p => p !== path.join(O, 'terminal-inventory.json') && p !== path.join(O, 'changed-files.json'));
  write(path.join(O, 'changed-files.json'), { schema: 'task43-new-files-v1', scope: [rel(O), rel(B)], all_files_new_in_this_task: true, files: [...all.map(rel), rel(path.join(O, 'changed-files.json')), rel(path.join(O, 'terminal-inventory.json'))].sort(), commands: ['node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs prepare (initial failed preparation)', 'node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs prepare (fresh attempt-02)', 'node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs measure', 'pwsh -NoProfile -File decompiled/agent45-wave2/43-apollo-api-repair/independent-archive-readback.ps1', 'node decompiled/agent45-wave2/43-apollo-api-repair/finish.cjs supplement', 'node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs finalize', 'node decompiled/agent45-wave2/43-apollo-api-repair/finish.cjs root'] });
  const final = [...walk(O), ...walk(B)].filter(p => p !== path.join(O, 'terminal-inventory.json'));
  write(path.join(O, 'terminal-inventory.json'), { schema: 'task43-whole-owned-terminal-inventory-v1', scopes: [rel(O), rel(B)], excludes_only: rel(path.join(O, 'terminal-inventory.json')), files: final.map(info) });
  console.log(JSON.stringify({ status: 'COMPLETE_NO_ADMISSION', report: rel(path.join(O, 'REPORT.md')), result: rel(path.join(O, 'result.json')), inventoried_files: final.length, independent_archive_members: 37, admitted_classes: 0 }));
}
if (process.argv[2] === 'supplement') supplement();
else if (process.argv[2] === 'root') rootReport();
else throw Error('Expected supplement or root');
