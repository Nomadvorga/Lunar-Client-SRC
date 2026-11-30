// Inspection only: no bytecode changes, class definition, reflection, or execution.
function inspect(bytes) {
  let at = 0;
  const u1 = () => bytes.readUInt8(at++);
  const u2 = () => { const n = bytes.readUInt16BE(at); at += 2; return n; };
  const u4 = () => { const n = bytes.readUInt32BE(at); at += 4; return n; };
  if (u4() !== 0xcafebabe) throw Error('class magic');
  const minor = u2(), major = u2(), cpCount = u2(), cp = [];
  for (let i = 1; i < cpCount; ++i) {
    const tag = u1();
    if (tag === 1) { const len = u2(); cp[i] = { tag, value: bytes.toString('utf8', at, at + len) }; at += len; }
    else if ([3, 4].includes(tag)) at += 4;
    else if ([5, 6].includes(tag)) { at += 8; ++i; }
    else if ([7, 8, 16, 19, 20].includes(tag)) cp[i] = { tag, index: u2() };
    else if ([9, 10, 11, 12, 17, 18].includes(tag)) at += 4;
    else if (tag === 15) at += 3;
    else throw Error('unknown CP tag ' + tag);
  }
  const cpEnd = at;
  const access = u2(), thisClass = u2(), superClass = u2();
  const owner = cp[cp[thisClass].index].value;
  const ni = u2(); at += ni * 2;
  const attributes = [], methods = [], frameSpans = [];
  function attrs(prefix) {
    const count = u2();
    for (let i = 0; i < count; ++i) {
      const attrStart = at, name = cp[u2()].value, length = u4(), start = at, end = at + length;
      if (end > bytes.length) throw Error('attribute extends beyond class');
      attributes.push({ location: prefix, name, length });
      if (name === 'Code') {
        const maxStack = u2(), maxLocals = u2(), len = u4(), code = bytes.subarray(at, at + len); at += len;
        const ec = u2(), exceptionTable = bytes.subarray(at, at + ec * 8); at += ec * 8;
        methods.push({ key: prefix, maxStack, maxLocals, instructions: code.toString('hex'), exception_table: exceptionTable.toString('hex') });
        attrs(prefix + '/Code');
        if (at !== end) throw Error('code attribute size disagreement');
      } else if (name === 'StackMapTable') {
        frameSpans.push({ headerStart: attrStart, dataStart: start, end });
      }
      at = end;
    }
  }
  function members(kind) {
    const n = u2();
    for (let i = 0; i < n; ++i) { u2(); const name = cp[u2()].value, desc = cp[u2()].value; attrs(kind + '/' + name + desc); }
  }
  members('field'); members('method'); attrs('class');
  if (at !== bytes.length) throw Error('trailing class bytes');
  // Identical non-frame projection independently removes only frame payloads and
  // the enclosing Code attribute lengths affected by those payload sizes.
  const excluded = frameSpans.map(s => [s.dataStart - 4, s.end]);
  // Code attribute length fields are identified in a second exact parse below.
  let cursor = cpEnd + 6; cursor += 2 + bytes.readUInt16BE(cursor) * 2;
  function skipMembers() {
    const n = bytes.readUInt16BE(cursor); cursor += 2;
    for (let j = 0; j < n; ++j) {
      cursor += 6; const ac = bytes.readUInt16BE(cursor); cursor += 2;
      for (let k = 0; k < ac; ++k) {
        const name = cp[bytes.readUInt16BE(cursor)].value, len = bytes.readUInt32BE(cursor + 2);
        if (name === 'Code') excluded.push([cursor + 2, cursor + 6]);
        cursor += 6 + len;
      }
    }
  }
  skipMembers(); skipMembers();
  excluded.sort((a, b) => a[0] - b[0]);
  const chunks = []; let pos = 0;
  for (const [start, end] of excluded) { if (start < pos) throw Error('overlapping projection exclusions'); chunks.push(bytes.subarray(pos, start)); pos = end; }
  chunks.push(bytes.subarray(pos));
  return { owner, major, minor, access, cpCount, constant_pool_bytes: bytes.subarray(8, cpEnd), attributes, methods, frameSpans, nonframe_projection: Buffer.concat(chunks) };
}
module.exports = { inspect };
