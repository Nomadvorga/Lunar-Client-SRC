'use strict';
const r = require('./recover.cjs');
r.loadCalls();
const c = r.candidates.find(x => x.id === 'float-array-buffer');
const name = process.argv[2] || 'scope-repair';
r.check(['scope-repair', 'scope-slot-repair'].includes(name), 'Unknown source repair');
const source = r.task + '/sources/' + name + '/' + c.owner + '.java';
r.write(r.task + '/evidence/float-' + name + '-plan.json', {
  schema: 'task03-float-source-scope-repair-v1',
  input: r.pin(r.sourcePath(c, 'cfr-readable')),
  source: r.pin(source),
  repair: name === 'scope-repair'
    ? 'Restrict n2 to a block ending before the allocation.'
    : 'Restrict n2 to a block, then declare an uninitialized int local to reserve slot 2 so fArray remains in slot 3. The declaration emits no instruction.',
  original_difference: 'Only ROOHICICCOOOCHOHCCRCCIRHCHOHCI(I)V StackMapTable: original same frame, CFR append-int frame.',
  bytecode_transformations: 0,
});
const variant = r.compileVariant({c, closure: c.expectedClosure}, name, source);
const verification = [];
for (const [label, verifier] of [['current', r.currentVerifier], ['historical', r.historicalVerifier]]) {
  verification.push(r.verifyVariant(variant, label, verifier));
}
r.write(r.task + '/evidence/float-' + name + '-summary.json', {variant, verification});
console.log(JSON.stringify({candidate: c.id, compile_exit: variant.receipt.exit_code,
  verification: verification.map(x => ({verifier: x.verifier, ...x.summary, exit: x.receipt.exit_code}))}, null, 2));
