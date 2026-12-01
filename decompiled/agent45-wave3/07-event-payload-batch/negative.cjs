'use strict';
const L = require('./lib.cjs');
const {fs, abs, TASK, JDK, assert, write, json, load, pin, files, run} = L;
const selection = load(TASK + '/selection.json');
const source = abs(TASK + '/build/classes'), control = abs(TASK + '/build/control-tampered');
function copy(d, out) { fs.mkdirSync(out, {recursive: true}); for (const e of fs.readdirSync(d, {withFileTypes: true})) { const a = d + '/' + e.name, b = out + '/' + e.name; if (e.isDirectory()) copy(a, b); else fs.copyFileSync(a, b); } }
copy(source, control);
const first = selection.expected_entries.slice().sort()[0];
const tampered = control + '/' + first;
const b = fs.readFileSync(tampered);
let p = 8, cpCount = b.readUInt16BE(p); p += 2;
for (let i = 1; i < cpCount; i++) {
  const tag = b[p++];
  if (tag === 1) { const n = b.readUInt16BE(p); p += 2 + n; }
  else if ([7, 8, 16, 19, 20].includes(tag)) p += 2;
  else if ([3, 4, 9, 10, 11, 12, 17, 18].includes(tag)) p += 4;
  else if (tag === 5 || tag === 6) { p += 8; i++; }
  else if (tag === 15) p += 3;
  else throw Error('unsupported constant pool tag ' + tag);
}
assert(b.readUInt16BE(p) === 0x0601, 'unexpected interface access flags'); b[p] ^= 0x04; fs.writeFileSync(tampered, b);
function runControl(tag, verifier, report) {
  const a = ['-Xmx768m', abs(verifier), '--original', abs('lunar-original.jar'), '--recompiled', control, '--output', abs(report)];
  return run(tag, JDK + '/bin/java.exe', a, 'negative control: interface ACC_ABSTRACT bit flipped; verifier must report structural mismatch', [report]);
}
const c = runControl('009-negative-access-current', selection.current_verifier.path, TASK + '/evidence/negative-access-current.json');
const h = runControl('010-negative-access-historical', selection.historical_verifier.path, TASK + '/evidence/negative-access-historical.json');
assert(c.exit_code === 1 && h.exit_code === 1, 'negative control did not fail closed');
const cr = load(TASK + '/evidence/negative-access-current.json'), hr = load(TASK + '/evidence/negative-access-historical.json');
assert(cr.mismatched === 1 && cr.unresolved === 0 && hr.mismatched === 1 && hr.unresolved === 0, 'negative control mismatch not observed');
const priorC = load(TASK + '/evidence/negative-current.json'), priorH = load(TASK + '/evidence/negative-historical.json');
json(TASK + '/evidence/negative-controls.json', {schema: 'strict-negative-controls-v1', target_execution_or_loading: false, acceptance_effect: 'none',
  parser_rejection_probe: {tampered_entry: first, mutation: 'minor_version byte changed from 0 to 1', current: {command: pin(TASK + '/commands/007-negative-current.json'), report: pin(TASK + '/evidence/negative-current.json'), exit_code: 1, selected: priorC.selected, matched: priorC.matched, mismatched: priorC.mismatched, unresolved: priorC.unresolved}, historical: {command: pin(TASK + '/commands/008-negative-historical.json'), report: pin(TASK + '/evidence/negative-historical.json'), exit_code: 1, selected: priorH.selected, matched: priorH.matched, mismatched: priorH.mismatched, unresolved: priorH.unresolved}, outcome: 'fail-closed-unresolved'},
  structural_mismatch_probe: {tampered_entry: first, mutation: 'classfile ACC_ABSTRACT bit flipped from 1 to 0', current: {command: pin(TASK + '/commands/009-negative-access-current.json'), report: pin(TASK + '/evidence/negative-access-current.json'), exit_code: c.exit_code, selected: cr.selected, matched: cr.matched, mismatched: cr.mismatched, unresolved: cr.unresolved}, historical: {command: pin(TASK + '/commands/010-negative-access-historical.json'), report: pin(TASK + '/evidence/negative-access-historical.json'), exit_code: h.exit_code, selected: hr.selected, matched: hr.matched, mismatched: hr.mismatched, unresolved: hr.unresolved}, outcome: 'mismatch-rejected'}});
console.log(JSON.stringify({tampered_entry: first, current: {exit: c.exit_code, mismatched: cr.mismatched}, historical: {exit: h.exit_code, mismatched: hr.mismatched}}));
