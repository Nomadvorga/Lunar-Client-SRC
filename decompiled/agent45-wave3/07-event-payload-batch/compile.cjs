'use strict';
const L = require('./lib.cjs');
const {fs, abs, TASK, JDK, assert, write, json, load, pin, run} = L;
const selection = load(TASK + '/selection.json');
const sourceFiles = selection.source_units.map(x => x.compiler_input.path);
const sourcepath = TASK + '/evidence/empty-sourcepath';
fs.mkdirSync(abs(sourcepath), {recursive: true});
const output = TASK + '/build/classes';
fs.mkdirSync(abs(output), {recursive: true});
const args = ['-J-Xmx512m', '--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-Xmaxerrs', '1000',
  '-sourcepath', abs(sourcepath), '-classpath', abs(selection.dependencies.path), '-d', abs(output), ...sourceFiles.map(x => abs(x))];
const receipt = run('004-javac-selected', JDK + '/bin/javac.exe', args, 'isolated selected-owner compilation; Java 8 classfile target');
assert(receipt.exit_code === 0, 'selected compilation failed');
const expected = selection.expected_entries.slice().sort();
function classFiles() {
  const out = [];
  function walk(d) { for (const e of fs.readdirSync(d, {withFileTypes: true})) { const p = d + '/' + e.name; if (e.isDirectory()) walk(p); else if (e.name.endsWith('.class')) out.push(p.slice(abs(output).length + 1).replace(/\\/g, '/')); } }
  walk(abs(output)); return out.sort();
}
const actual = classFiles();
assert(JSON.stringify(actual) === JSON.stringify(expected), 'emitted class closure differs from expected');
json(TASK + '/evidence/compile-result.json', {schema: 'isolated-javac-result-v1', command: pin(TASK + '/commands/004-javac-selected.json'),
  source_units: sourceFiles, expected_entries: expected, emitted_entries: actual, emitted_count: actual.length, compile_exit: receipt.exit_code,
  classfile_target: 'Java 8 / major 52', target_or_native_execution: false, shared_tool_edits: false});
console.log(JSON.stringify({compile_exit: receipt.exit_code, emitted: actual.length, expected: expected.length}));
