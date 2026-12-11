'use strict';
const test = require('node:test');
const assert = require('node:assert/strict');
const zlib = require('node:zlib');
const codec = require('./png-lossless.cjs');
const { webpChunks } = require('./audit-textures.cjs');
function png(width, height, rgba) {
    const header = Buffer.alloc(13);
    header.writeUInt32BE(width); header.writeUInt32BE(height, 4); header[8] = 8; header[9] = 6;
    const raw = Buffer.alloc((width * 4 + 1) * height);
    for (let y = 0; y < height; y++) rgba.copy(raw, y * (width * 4 + 1) + 1, y * width * 4, (y + 1) * width * 4);
    return Buffer.concat([Buffer.from([137, 80, 78, 71, 13, 10, 26, 10]), codec.chunk('IHDR', header),
        codec.chunk('IDAT', zlib.deflateSync(raw, { level: 1 })), codec.chunk('IEND', Buffer.alloc(0))]);
}
test('exact palette preserves alpha and hidden RGB, with deterministic pixel hashes', () => {
    const rgba = Buffer.alloc(64 * 64 * 4);
    const colors = [[10, 20, 30, 255], [40, 50, 60, 128], [1, 2, 3, 0], [9, 8, 7, 0]];
    for (let p = 0; p < 4096; p++) for (let c = 0; c < 4; c++) rgba[p * 4 + c] = colors[p % 4][c];
    const source = png(64, 64, rgba), result = codec.optimize(source), decoded = codec.decode(result.bytes);
    assert.ok(result.bytes.length < source.length);
    assert.equal(result.method, 'exact-rgba-palette-zlib9');
    assert.equal(decoded.color, 3);
    assert.deepEqual(decoded.rgba, rgba);
    assert.equal(result.beforePixelSha256, result.afterPixelSha256);
    assert.deepEqual(codec.optimize(source).bytes, result.bytes);
});
test('more than 256 exact colors never quantizes pixels', () => {
    const rgba = Buffer.alloc(40 * 40 * 4);
    for (let p = 0; p < 1600; p++) { rgba.writeUInt32BE((p * 123457) >>> 0, p * 4); }
    const source = png(40, 40, rgba), result = codec.optimize(source);
    assert.notEqual(result.method, 'exact-rgba-palette-zlib9');
    assert.deepEqual(codec.decode(result.bytes).rgba, rgba);
    assert.ok(result.bytes.length <= source.length);
});
test('PNG corruption fails before optimization', () => {
    const source = png(1, 1, Buffer.from([1, 2, 3, 4]));
    source[40] ^= 1;
    assert.throws(() => codec.optimize(source), /CRC/);
});
test('WebP container audit detects actual encoded animation', () => {
    function riff(parts) {
        const body = Buffer.concat(parts.map(([type, data]) => {
            const result = Buffer.alloc(8 + data.length + (data.length & 1));
            result.write(type, 0, 4, 'ascii'); result.writeUInt32LE(data.length, 4); data.copy(result, 8); return result;
        }));
        const header = Buffer.alloc(12); header.write('RIFF'); header.writeUInt32LE(body.length + 4, 4); header.write('WEBP', 8);
        return Buffer.concat([header, body]);
    }
    const extended = Buffer.alloc(10); extended[0] = 2;
    const frame = Buffer.alloc(16); frame.writeUIntLE(25, 12, 3);
    const animated = webpChunks(riff([['VP8X', extended], ['ANIM', Buffer.alloc(6)], ['ANMF', frame], ['ANMF', frame]]));
    assert.equal(animated.animationFlag, true);
    assert.equal(animated.encodedFrames, 2);
    assert.equal(animated.frames[0].durationMs, 25);
    const still = webpChunks(riff([['VP8L', Buffer.from([1, 2, 3])]]));
    assert.equal(still.animationFlag, false);
    assert.equal(still.encodedFrames, 1);
    assert.deepEqual(still.frames, []);
});
