'use strict';

const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');

const ROOT = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode\\Lunar-client-crack-45';
const BASE = 'C:\\Users\\PC\\AppData\\Local\\Temp\\opencode';
const CANDIDATE = path.join(ROOT, 'decompiled/roundtrip-candidates/agent45/w30');
const WORKSPACE = path.join(CANDIDATE, 'workspace');
const CONTROL = path.join(BASE, 'agent45-control.cjs');
const selection = JSON.parse(fs.readFileSync(path.join(CANDIDATE, 'selection.json'), 'utf8'));
const hash = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const json = (file, value) => fs.writeFileSync(file, JSON.stringify(value, null, 2) + '\n', { flag: 'wx' });
if (fs.existsSync(path.join(CANDIDATE, 'seal.json'))) throw new Error('Candidate is sealed');
if (hash(path.join(WORKSPACE, 'lunar-original.jar')) !== selection.pins.original) throw new Error('Original pin changed');
if (hash(path.join(WORKSPACE, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) !== selection.pins.verifier) throw new Error('Verifier pin changed');

const results = [];
for (const unit of selection.units) {
  const id = '10-roundtrip-' + unit.id + '-r1';
  const prefix = path.join(CANDIDATE, 'evidence/processes', id);
  const output = path.join(WORKSPACE, unit.output);
  if (fs.existsSync(output) || fs.existsSync(prefix + '.json')) throw new Error('Attempt already exists; preserve it and use a new attempt id');
  if (hash(path.join(WORKSPACE, 'sources', unit.source)) !== unit.source_sha256) throw new Error('Compiler input changed');
  const args = [CONTROL, ROOT, 'run', 'w30', path.join(selection.runner_java_home, 'bin/java.exe'),
    '-Xmx768m', path.join(WORKSPACE, 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),
    '--workspace-root', WORKSPACE, '--manifest', path.join(WORKSPACE, unit.manifest),
    '--output', output, '--javac', path.join(selection.compiler_home, 'bin/javac.exe'), '--timeout-seconds', '180'];
  const started = new Date().toISOString();
  json(prefix + '.command.json', { executable: process.execPath, arguments: args, working_directory: ROOT,
    compiler_slot: 'agent45-control.cjs run w30; all descendant compilation and verifier processes execute under this lease' });
  const out = fs.openSync(prefix + '.stdout.log', 'wx');
  const err = fs.openSync(prefix + '.stderr.log', 'wx');
  let result;
  try { result = cp.spawnSync(process.execPath, args, { cwd: ROOT, stdio: ['ignore', out, err], windowsHide: true }); }
  finally { fs.closeSync(out); fs.closeSync(err); }
  json(prefix + '.json', { started, finished: new Date().toISOString(), exit: result.status,
    signal: result.signal, error: result.error ? String(result.error) : null });
  let report = null;
  if (fs.existsSync(path.join(output, 'report.json'))) report = JSON.parse(fs.readFileSync(path.join(output, 'report.json'), 'utf8'));
  results.push({ unit: unit.id, outer_exit: result.status, status: report ? report.status : 'NO_REPORT',
    report: path.relative(CANDIDATE, path.join(output, 'report.json')).replace(/\\/g, '/'),
    generated_class_entries: report ? report.generated_class_entries : [],
    matched: report ? report.matched : null });
  console.log(JSON.stringify(results[results.length - 1]));
}
json(path.join(CANDIDATE, 'evidence/roundtrip-attempts.json'), results);
if (results.some(r => r.outer_exit !== 0 || r.status !== 'STRUCTURAL_MATCH')) process.exitCode = 1;
