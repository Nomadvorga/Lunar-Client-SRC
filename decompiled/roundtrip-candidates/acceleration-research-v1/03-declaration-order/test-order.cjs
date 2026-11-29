/* New synthetic tests for the metadata-only prototype. No Java tools invoked. */
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const assert = require('node:assert/strict');
const { scan, propose, permutations } = require('./inspect-order.cjs');
const rows = [];
function test(name, fn) { try { fn(); rows.push({ name, status: 'PASS' }); } catch (error) { rows.push({ name, status: 'FAIL', error: error.message }); } }
const source = 'class Host {\n public static class A extends Host { String s = "} class Fake {"; }\n public static class B extends Host { char c = \'}\'; }\n}\n';
const inner = name => ({ name: 'p/Host$' + name, outer: 'p/Host', inner: name, access: 9 });
const snapshot = names => ({ nestMembers: names.map(n => 'p/Host$' + n), innerClasses: names.map(inner) });
test('String and character braces do not create declarations', () => assert.deepEqual(scan(source).lexicalOrder, ['A', 'B']));
test('CRLF offsets preserve original bytes and lines', () => { const text = source.replaceAll('\n', '\r\n'), r = scan(text); assert.equal(r.members[0].startLine, 2); assert.equal(text.slice(r.members[0].startUtf16, r.members[0].endUtf16Exclusive).startsWith(' public static'), true); assert.equal(r.members[0].startByte, r.members[0].startUtf16); });
test('Block comments with braces in body are masked', () => assert.deepEqual(scan(source.replace('String s', '/* } class Fake { */ String s')).lexicalOrder, ['A', 'B']));
test('Line comments with braces in body are masked', () => assert.deepEqual(scan(source.replace('String s', '// } class Fake {\n String s')).lexicalOrder, ['A', 'B']));
test('Two-member unique reverse-emission proposal', () => assert.deepEqual(propose('p/Host', scan(source), snapshot(['A', 'B']), snapshot(['B', 'A'])).proposedLexicalOrder, ['B', 'A']));
test('Three-member search considers all six permutations', () => assert.equal(permutations(['A', 'B', 'C']).length, 6));
test('Three-member unique proposal retains middle declaration', () => { const text = source.replace('\n}\n', '\n public static class C extends Host {}\n}\n'); const p = propose('p/Host', scan(text), snapshot(['A', 'B', 'C']), snapshot(['C', 'B', 'A'])); assert.deepEqual(p.proposedLexicalOrder, ['C', 'B', 'A']); assert.equal(p.permutationsEnumerated, 6); assert.equal(p.proposals, 1); });
test('Six-member bound is 720 permutations', () => assert.equal(permutations(['A', 'B', 'C', 'D', 'E', 'F']).length, 720));
test('Non-flat nested class rejects', () => assert.throws(() => scan(source.replace('String s', 'static class Deep {} String s')), /deeper/));
test('Attached annotation rejects', () => assert.throws(() => scan(source.replace(' public static class A', ' @Deprecated\n public static class A')), /annotation/));
test('Attached declaration comment rejects', () => assert.throws(() => scan(source.replace(' public static class A', ' /** A docs */\n public static class A')), /comment/));
test('Interleaved field rejects', () => assert.throws(() => scan(source.replace(' public static class B', ' int value;\n public static class B')), /Interleaved/));
test('Following initializer rejects', () => assert.throws(() => scan(source.replace('\n}\n', '\n static {}\n}\n')), /after nested/));
test('Non-static member rejects', () => assert.throws(() => scan(source.replace('public static class A', 'public class A')), /static subclass/));
test('Anonymous or ordinary allocation conservatively rejects', () => assert.throws(() => scan(source.replace('String s', 'Object o = new Object() {}; String s')), /Allocation/));
test('Unicode escape rejects before lexing', () => assert.throws(() => scan(source + '// ' + '\\u007d'), /Unicode/));
test('Text blocks reject', () => assert.throws(() => scan(source.replace('"} class Fake {"', '"""text"""')), /Text blocks/));
test('Unbalanced body rejects', () => assert.throws(() => scan(source.slice(0, -3)), /Unbalanced/));
test('Duplicate nested owner rejects', () => assert.throws(() => scan(source.replace('class B', 'class A')), /Duplicate/));
test('Changed InnerClasses access rejects rather than sorting away', () => { const c = snapshot(['B', 'A']); c.innerClasses[0].access = 1; assert.throws(() => propose('p/Host', scan(source), snapshot(['A', 'B']), c), /tuples/); });
test('Omitted nested owner rejects', () => assert.throws(() => propose('p/Host', scan(source), snapshot(['A']), snapshot(['B', 'A'])), /set differs/));
test('Contradictory emission calibration rejects', () => assert.throws(() => propose('p/Host', scan(source), snapshot(['B', 'A']), snapshot(['A', 'B'])), /calibration/));
test('InnerClasses and NestMembers disagreement rejects', () => { const c = snapshot(['B', 'A']); c.innerClasses.reverse(); assert.throws(() => propose('p/Host', scan(source), snapshot(['A', 'B']), c), /disagreement/); });
test('Referenced external InnerClasses entry rejects new proposal', () => { const o = snapshot(['A', 'B']), c = snapshot(['B', 'A']); const external = { name: 'p/External$Ref', outer: 'p/External', inner: 'Ref', access: 9 }; o.innerClasses.push(external); c.innerClasses.push(external); assert.throws(() => propose('p/Host', scan(source), o, c), /External InnerClasses/); });
const result = { schema: 'synthetic-order-prototype-tests-v1', scope: 'NEW synthetic metadata/source strings only',
  compilerInvocations: 0, oracleInvocations: 0, tests: rows, passed: rows.filter(r => r.status === 'PASS').length,
  failed: rows.filter(r => r.status === 'FAIL').length };
fs.writeFileSync(path.join(__dirname, 'test-results.json'), JSON.stringify(result, null, 2) + '\n');
console.log(JSON.stringify(result, null, 2));
if (result.failed) process.exitCode = 1;
