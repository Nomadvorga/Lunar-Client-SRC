// Synthetic PNG buffers test the verifier only; these are never emitted as game evidence.
'use strict';
const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const zlib = require('node:zlib');
const { decodePng, crc32, SCENES } = require('./Verify-Evidence.cjs');

function chunk(type, data) {
  const name = Buffer.from(type), length = Buffer.alloc(4), checksum = Buffer.alloc(4);
  length.writeUInt32BE(data.length); checksum.writeUInt32BE(crc32(Buffer.concat([name, data])));
  return Buffer.concat([length, name, data, checksum]);
}
function png({ uniform = false, invalidFilter = false, truncateData = false } = {}) {
  const width = 640, height = 360, channels = 4, stride = width * channels;
  const original = Buffer.alloc(stride * height), raw = Buffer.alloc((stride + 1) * height), colors = new Set();
  for (let y = 0; y < height; y++) for (let x = 0; x < width; x++) {
    const i = (y * width + x) * channels;
    original[i] = uniform ? 20 : x % 256; original[i + 1] = uniform ? 20 : y % 256;
    original[i + 2] = uniform ? 20 : (x + y) % 256; original[i + 3] = 255;
  }
  for (let y = 0; y < height; y++) {
    const filter = y % 5; raw[y * (stride + 1)] = invalidFilter ? 5 : filter;
    for (let x = 0; x < stride; x++) {
      const i = y * stride + x, left = x >= channels ? original[i - channels] : 0;
      const above = y ? original[i - stride] : 0, upperLeft = y && x >= channels ? original[i - stride - channels] : 0;
      let predictor = 0;
      if (filter === 1) predictor = left;
      if (filter === 2) predictor = above;
      if (filter === 3) predictor = Math.floor((left + above) / 2);
      if (filter === 4) {
        const distances = [Math.abs(above - upperLeft), Math.abs(left - upperLeft), Math.abs(left + above - 2 * upperLeft)];
        predictor = [left, above, upperLeft][distances.indexOf(Math.min(...distances))];
      }
      raw[y * (stride + 1) + 1 + x] = (original[i] - predictor) & 255;
    }
  }
  for (let y = 0; y < height; y += Math.floor(height / 40)) for (let x = 0; x < width; x += Math.floor(width / 60)) {
    const i = (y * width + x) * channels; colors.add(Array.from(original.subarray(i, i + 4)).join(','));
  }
  const header = Buffer.alloc(13); header.writeUInt32BE(width); header.writeUInt32BE(height, 4); header[8] = 8; header[9] = 6;
  const encoded = truncateData ? raw.subarray(0, raw.length - 1) : raw;
  return { bytes: Buffer.concat([Buffer.from([137, 80, 78, 71, 13, 10, 26, 10]), chunk('IHDR', header),
    chunk('IDAT', zlib.deflateSync(encoded)), chunk('IEND', Buffer.alloc(0))]), colors: colors.size };
}

test('PNG decoding reconstructs all five filters and independently counts sampled pixels', () => {
  assert.equal(crc32(Buffer.from('123456789')), 0xcbf43926);
  const fixture = png(); assert.deepEqual(decodePng(fixture.bytes), { width: 640, height: 360, sampledColors: fixture.colors });
});
test('PNG integrity rejects corrupt chunks, missing end, trailing data and truncated scanlines', () => {
  const { bytes } = png(); const corrupted = Buffer.from(bytes); corrupted[45] ^= 1;
  assert.throws(() => decodePng(corrupted), /CRC/);
  assert.throws(() => decodePng(bytes.subarray(0, bytes.length - 12)), /end missing/);
  assert.throws(() => decodePng(Buffer.concat([bytes, Buffer.from([0])])), /Invalid PNG end/);
  assert.throws(() => decodePng(png({ truncateData: true }).bytes), /decompressed size/);
});
test('Uniform images and invalid row filters cannot serve as framebuffer evidence', () => {
  assert.throws(() => decodePng(png({ uniform: true }).bytes), /uniform/);
  assert.throws(() => decodePng(png({ invalidFilter: true }).bytes), /row filter/);
});
test('Verifier requires every scenario declared by the independently maintained Java runner', () => {
  const source = fs.readFileSync(path.resolve(__dirname, '../../src/client/java/dev/renderhud/client/NativeGuiEvidence.java'), 'utf8');
  const declared = [...source.matchAll(/\bscene\("([a-z0-9-]+)"/g)].map(match => match[1]);
  assert.deepEqual(SCENES, declared); assert.equal(new Set(declared).size, declared.length);
});
