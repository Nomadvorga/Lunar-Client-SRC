'use strict';
// Read reports/evidence locations and emit one new receipt. No prototype replay.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const own = __dirname;
const root = path.resolve(own, '../../../..');
const readJson = p => JSON.parse(fs.readFileSync(p, 'utf8').replace(/^\uFEFF/, ''));
const result = readJson(path.join(own, 'result.json'));
const prototype = readJson(path.join(own, 'prototype-results.json'));
const text = fs.readFileSync(path.join(own, 'RESULT.md'), 'utf8');
assert.equal(result.research_agent, 13);
assert.equal(result.research_group_size, 15);
assert.equal(result.findings.length, 5);
assert.equal(result.ranked_follow_up.length, 5);
assert.deepEqual(result.ranked_follow_up.map(x => x.rank), [1,2,3,4,5]);
assert.equal(prototype.selfTests.total, 13);
assert.equal(prototype.selfTests.passed, 13);
assert.equal(prototype.padding.methods.length, 10);
assert.equal(result.prototype.actual_invocations, 1);
assert.equal(result.prototype.shell_exit_code, 0);
assert.equal(result.prototype.padding_blockers, prototype.padding.methods.length);
assert(Object.values(result.activity).every(x => x === 0));
assert(Object.values(result.accepted_gains).every(x => x === 0));
assert(Object.values(prototype.activity).every(x => x === 0));
const locators = [];
for (const finding of result.findings) {
  for (const ref of finding.evidence) {
    const absolute = path.resolve(root, ref.path);
    assert(absolute.startsWith(root + path.sep));
    assert(fs.statSync(absolute).isFile(), 'missing evidence: ' + ref.path);
    if (ref.lines) {
      const lines = fs.readFileSync(absolute, 'utf8').split(/\r?\n/).length;
      assert(ref.lines[0] >= 1 && ref.lines[1] >= ref.lines[0] && ref.lines[1] <= lines,
        'invalid evidence line range: ' + ref.path);
    }
    if (ref.pointer) {
      let value = readJson(absolute);
      for (const token of ref.pointer.slice(1).split('/')) {
        const key = token.replace(/~1/g, '/').replace(/~0/g, '~');
        assert(value !== null && Object.prototype.hasOwnProperty.call(value, key),
          'missing JSON pointer: ' + ref.path + '#' + ref.pointer);
        value = value[key];
      }
    }
    locators.push(ref);
  }
}
assert(text.includes('13/13'));
assert(text.includes('sixteen'));
assert.equal(result.official_primary_references.length, 7);
for (const ref of result.official_primary_references) {
  const host = new URL(ref.url).hostname;
  assert(host === 'docs.oracle.com' || host === 'raw.githubusercontent.com');
  assert(text.includes(ref.url), 'official reference differs between reports');
}
const inventory = result.delivered_files.filter(p => p !== 'validation.json').map(p => {
  assert(!p.includes('/') && !p.includes('\\'));
  const bytes = fs.readFileSync(path.join(own, p));
  return {path:p,bytes:bytes.length,sha256:crypto.createHash('sha256').update(bytes).digest('hex')};
});
const receipt = {
  schema:'source-representation-deliverable-validation-v1', recordedAt:new Date().toISOString(),
  status:'PASS', command:'node decompiled/roundtrip-candidates/acceleration-research-v1/13-synthetic-source-representation/validate-deliverables.cjs',
  runtime:{nodeVersion:process.version,executable:process.execPath},
  validatedEvidenceLocators:locators.length,findings:result.findings.length,
  rankedActions:result.ranked_follow_up.length,newMetadataTestsPreviouslyPassed:13,
  completedPrototypeReplayed:false,historicalTestsReplayed:false,
  allTargetActivityCountsZero:true,inventory,receiptExcludesItself:true
};
const output = path.join(own, 'validation.json');
assert(!fs.existsSync(output), 'new receipt required');
fs.writeFileSync(output, JSON.stringify(receipt,null,2) + '\n', {flag:'wx'});
assert.equal(readJson(output).status, 'PASS');
console.log(JSON.stringify({status:'PASS',validatedEvidenceLocators:locators.length,
  ownedFilesHashed:inventory.length,prototypeReplayed:false,allTargetActivityCountsZero:true}));
