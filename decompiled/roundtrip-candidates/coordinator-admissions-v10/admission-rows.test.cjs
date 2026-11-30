'use strict';

const test = require('node:test');
const assert = require('node:assert/strict');
const admissionRows = require('./admission-rows.cjs');

test('selects the first supported class-row array without mistaking numeric counts', () => {
  const rows = [{entry: 'x.class'}];
  assert.equal(admissionRows({classes: 7, rows}), rows);
  assert.equal(admissionRows({classes: null, entries: rows}), rows);
});

test('preserves supported manifest precedence', () => {
  const classes = [{entry: 'classes.class'}];
  const accepted = [{entry: 'accepted.class'}];
  assert.equal(admissionRows({classes, accepted}), classes);
  assert.equal(admissionRows({accepted, entries: [{entry: 'entries.class'}]}), accepted);
});

test('returns null when there is no class-row array', () => {
  assert.equal(admissionRows(null), null);
  assert.equal(admissionRows({classes: 17, archive: {entries: []}}), null);
});
