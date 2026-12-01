'use strict';
// Independently rebuild four ordinary singleton closures; execute only compilers/auditors.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../../..');
const attempt = process.argv[2] || 'run-01';
assert(/^run-\d{2}$/.test(attempt));
const scope = path.relative(root, __dirname).replace(/\\/g, '/');
const run = `${scope}/${attempt}`;
const build = `fabric-mod/build/agent45-wave2/coordinator-ordinary-batch01/${attempt}`;
const abs = p => path.resolve(root, p);
const bytes = p => fs.readFileSync(abs(p));
const json = p => JSON.parse(bytes(p).toString('utf8').replace(/^\uFEFF/, ''));
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const ref = p => ({path: path.relative(root, abs(p)).replace(/\\/g, '/'), bytes: bytes(p).length, sha256: sha(bytes(p))});
const pins = new Map();
function pin(p, expected) {
  const r = ref(p);
  if (expected) assert.equal(r.sha256, expected, r.path);
  pins.set(r.path, r);
  return r;
}
function write(p, value) {
  fs.mkdirSync(path.dirname(abs(p)), {recursive: true});
  fs.writeFileSync(abs(p), JSON.stringify(value, null, 2) + '\n', {flag: 'wx'});
}
function files(p) {
  return fs.readdirSync(abs(p), {withFileTypes: true}).flatMap(d => d.isDirectory() ? files(`${p}/${d.name}`) : [`${p}/${d.name}`]);
}
assert(!fs.existsSync(abs(run)), 'Use a fresh attempt; never overwrite review output');
assert(!fs.existsSync(abs(build)), 'Build attempt already exists');
fs.mkdirSync(abs(run), {recursive: true});
fs.mkdirSync(abs(`${build}/empty`), {recursive: true});
const original = pin('lunar-original.jar', '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441');
const current = pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java', '89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87');
const historical = pin('decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java', 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991');
const base = 'decompiled/agent45-wave2';
const d4 = json(`${base}/04-direction-recovery/candidate.json`);
const r7 = json(`${base}/07-chunk-borders-recovery/result.json`);
const r12 = json(`${base}/12-event-support-recovery/result.json`);
const r13 = json(`${base}/13-identifier-recovery/result.json`);
const c4 = json(`${base}/04-direction-recovery/evidence/commands/trial-02-compile.command.json`);
const c12 = json(`${base}/12-event-support-recovery/evidence/commands.json`).find(c => c.label === 'h1-compile');
const c7 = r7.commands.find(c => c.name === 'h3-compile');
const a13 = bytes(`${base}/13-identifier-recovery/evidence/attempts/cosmetic-resource-handles-attempt02/compiler.args`).toString('utf8').trim().split(/\r?\n/).map(line => JSON.parse(line));
const selections = [
  {task:4, scope:'04-direction-recovery', entry:d4.entry, source:d4.source, original_sha256:d4.originalClassSha256, raw_sha256:d4.candidateClassSha256, executable:c4.argv[0], args:c4.argv.slice(1), qualifications:d4.boundary},
  {task:7, scope:'07-chunk-borders-recovery', entry:r7.recovered.originalEntry, source:r7.recovered.source, original_sha256:r7.recovered.originalClass.sha256, raw_sha256:r7.recovered.emittedClass.sha256, executable:c7.executable, args:c7.arguments, qualifications:r7.caveats},
  {task:12, scope:'12-event-support-recovery', entry:r12.candidate.entry, source:{path:r12.candidate.source, sha256:r12.candidate.source_sha256}, original_sha256:r12.candidate.original_class_sha256, raw_sha256:r12.candidate.candidate_sha256, executable:c12.executable, args:c12.arguments, qualifications:r12.limits},
  {task:13, scope:'13-identifier-recovery', entry:r13.recovered.emitted_class.entry, source:r13.recovered.source, original_sha256:r13.recovered.original_class.sha256, raw_sha256:r13.recovered.emitted_class.sha256, executable:'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe', args:a13, qualifications:r13.qualifications}
];
for (const s of selections) {
  pin(`${base}/${s.scope}/result.json`);
  pin(`${base}/${s.scope}/REPORT.md`);
  pin(s.source.path, s.source.sha256);
  pin(s.executable);
  const at = s.args.indexOf('-classpath');
  assert(at >= 0);
  for (const p of s.args[at + 1].split(';')) {
    if (fs.statSync(abs(p)).isDirectory()) for (const f of files(p)) pin(f);
    else pin(p);
  }
}
for (const r of c4.inputs) pin(r.path, r.sha256);
pin(`${base}/04-direction-recovery/candidate.json`);
pin(`${base}/04-direction-recovery/evidence/commands/trial-02-compile.command.json`);
pin(`${base}/12-event-support-recovery/evidence/commands.json`);
pin(`${base}/13-identifier-recovery/evidence/attempts/cosmetic-resource-handles-attempt02/compiler.args`);
const baselinePath = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json';
const admissionRowsPath = 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admission-rows.cjs';
pin(admissionRowsPath);
const admissionRows = require(abs(admissionRowsPath));
const seen = new Set();
function add(list) { for (const c of list) { assert(typeof c.entry === 'string' && c.entry.endsWith('.class')); assert(!seen.has(c.entry), `Duplicate: ${c.entry}`); seen.add(c.entry); } }
function chain(p) {
  pin(p); const a = json(p);
  if (a.previous) { pin(a.previous.path, a.previous.sha256); chain(a.previous.path); pin(a.contribution.path, a.contribution.sha256); add(admissionRows(json(a.contribution.path))); }
  else { pin(a.baseline.path, a.baseline.sha256); add(json(a.baseline.path).classes); for (const c of a.contributions) { pin(c.path, c.sha256); add(admissionRows(json(c.path))); } }
  assert.equal(seen.size, a.current.union); return a.current;
}
const baseline = chain(baselinePath);
assert.deepEqual(baseline, {ordinary:331, adapted:332, union:663});
for (const s of selections) { assert(!seen.has(s.entry), `Already admitted: ${s.entry}`); assert(!selections.some(t => t !== s && t.entry === s.entry)); }
write(`${run}/selection.json`, {original, selections:selections.map(s => ({task:s.task, entry:s.entry, original_sha256:s.original_sha256}))});
const receipts = [];
function invoke(label, executable, args, input) {
  const start = new Date().toISOString();
  const r = cp.spawnSync(executable, args, {cwd:root, input, encoding:'utf8', windowsHide:true, timeout:60000, maxBuffer:16*1024*1024});
  fs.writeFileSync(abs(`${run}/${label}.stdout.log`), r.stdout || '', {flag:'wx'});
  fs.writeFileSync(abs(`${run}/${label}.stderr.log`), r.stderr || '', {flag:'wx'});
  receipts.push({label, executable:pin(executable), arguments:args, cwd:root, start_utc:start, end_utc:new Date().toISOString(), exit:r.status, error:r.error?.message || null});
  write(`${run}/${label}.receipt.json`, receipts[receipts.length - 1]);
  assert.equal(r.status, 0, `${label}: ${r.stderr || r.error || r.stdout}`);
  return r.stdout;
}
const archiveScript = `$ErrorActionPreference='Stop'; Add-Type -AssemblyName System.IO.Compression.FileSystem; $request=[Console]::In.ReadToEnd()|ConvertFrom-Json; $zip=[IO.Compression.ZipFile]::OpenRead($request.jar); $found=@(); try { foreach($s in $request.selections) { $owner=$s.entry.Substring(0,$s.entry.Length-6); $pattern='^'+[regex]::Escape($owner)+'(?:\\$[^/]*)?\\.class$'; $closure=@($zip.Entries|Where-Object { $_.FullName -match $pattern }|ForEach-Object FullName); if($closure.Count -ne 1 -or $closure[0] -ne $s.entry){ throw 'Original closure differs' }; $e=$zip.GetEntry($s.entry); $stream=$e.Open(); $digest=[Security.Cryptography.SHA256]::Create(); try { $hash=([BitConverter]::ToString($digest.ComputeHash($stream))).Replace('-','').ToLowerInvariant() } finally { $stream.Dispose(); $digest.Dispose() }; if($hash -ne $s.original_sha256){ throw 'Original class digest mismatch' }; $found+= [ordered]@{entry=$s.entry; bytes=$e.Length; sha256=$hash; complete_closure=$closure} } } finally { $zip.Dispose() }; ConvertTo-Json -InputObject @($found) -Depth 6`;
const ps = path.join(process.env.SystemRoot || 'C:/Windows', 'System32/WindowsPowerShell/v1.0/powershell.exe');
const archiveRows = JSON.parse(invoke('original-owner-closures', ps, ['-NoProfile','-NonInteractive','-Command',archiveScript], JSON.stringify({jar:abs(original.path), selections:selections.map(s => ({entry:s.entry, original_sha256:s.original_sha256}))})).replace(/^\uFEFF/, ''));
assert.equal(archiveRows.length, 4);
write(`${run}/original-owner-closures.json`, archiveRows);
const javac21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe';
const java21 = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe';
for (const [name, tool] of [['historical',historical],['current',current]]) {
  fs.mkdirSync(abs(`${build}/tools-${name}`), {recursive:true});
  invoke(`compile-verifier-${name}`, javac21, ['--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',abs(`${build}/empty`),'-classpath',abs(`${build}/empty`),'-d',abs(`${build}/tools-${name}`),abs(tool.path)]);
}
const rows = [];
for (const s of selections) {
  const out = `${build}/task-${s.task}`; fs.mkdirSync(abs(out), {recursive:true});
  const args = s.args.slice(); const d = args.indexOf('-d'); assert(d >= 0); args[d+1] = abs(out);
  invoke(`task-${s.task}-compile`, s.executable, args);
  const emitted = files(out).filter(p => p.endsWith('.class')).map(p => p.slice(out.length+1)).sort();
  assert.deepEqual(emitted, [s.entry]);
  const raw = ref(`${out}/${s.entry}`); assert.equal(raw.sha256, s.raw_sha256, `Raw compiler lineage task ${s.task}`);
  const reports = {};
  for (const name of ['historical','current']) {
    const report = `${run}/task-${s.task}-${name}.strict.json`;
    invoke(`task-${s.task}-${name}-strict`, java21, ['-Xmx512m','-cp',abs(`${build}/tools-${name}`),'RecoveredClassVerifier','--original',abs(original.path),'--recompiled',abs(out),'--output',abs(report)]);
    const result = json(report);
    assert.equal(result.policy, 'resolved-class-structure-v1');
    assert.equal(result.original_jar_sha256, original.sha256);
    assert.deepEqual([result.selected,result.matched,result.mismatched,result.unresolved,result.original_missing], [1,1,0,0,0]);
    assert.equal(result.results[0].entry, s.entry);
    assert.equal(result.results[0].recompiled_sha256, raw.sha256);
    assert.equal(result.results[0].original_sha256, s.original_sha256);
    reports[name] = ref(report);
  }
  rows.push({entry:s.entry, pipeline:'ordinary', source_owner:s.entry.slice(0,-6), source:ref(s.source.path), original_class_sha256:s.original_sha256, raw_compiler_output:raw, original_owner_closure:[s.entry], emitted_owner_closure:emitted, adapters:[], strict_reports:reports, worker_result:ref(`${base}/${s.scope}/result.json`), worker_report:ref(`${base}/${s.scope}/REPORT.md`), qualifications:s.qualifications});
}
for (const p of pins.values()) assert.equal(ref(p.path).sha256, p.sha256, `Consumed input drift: ${p.path}`);
write(`${run}/input-pins.json`, {files:[...pins.values()]});
write(`${run}/accepted-classes.json`, {schema:'coordinator-independent-ordinary-candidates-v1', policy:'resolved-class-structure-v1', status:'INDEPENDENT_REBUILD_AND_BOTH_ORACLES_MATCH_PENDING_LEDGER_APPEND', original_jar_sha256:original.sha256, oracle_source_sha256:historical.sha256, historical_oracle:historical, verifier_source_sha256:current.sha256, current_verifier:current, new_complete_source_units:4, classes:rows, target_execution:false, qualification:'Raw javac outputs, four complete singleton owners; structural policy equality only, not byte identity, runtime proof or original source-text identity. Original dependency suppliers are excluded.'});
write(`${run}/summary.json`, {status:'PASS', baseline, ordinary_candidates:4, adapted_candidates:0, original_owner_closures:4, compiler_replays:4, strict_comparisons:8, historical_matches:4, current_matches:4, raw_output_hashes_reproduced:4, consumed_inputs_unchanged:pins.size, receipts:receipts.length, target_executions:0, shared_edits:0, admissions_written:0});
console.log(JSON.stringify({status:'PASS',run,baseline,ordinary_candidates:4,historical_matches:4,current_matches:4,admissions_written:0}));
