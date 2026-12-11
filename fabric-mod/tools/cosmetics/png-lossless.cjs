'use strict';

// Small PNG codec for the exact 8-bit RGB/RGBA output produced by this import.
// Palette conversion is permitted only when every original RGBA tuple fits;
// it never quantizes, discards invisible RGB, or changes alpha values.
const zlib = require('node:zlib');
const crypto = require('node:crypto');
const SIGNATURE = Buffer.from([137, 80, 78, 71, 13, 10, 26, 10]);
const CRC_TABLE = Uint32Array.from({ length: 256 }, (_, n) => {
    for (let k = 0; k < 8; k++) n = n & 1 ? 0xedb88320 ^ (n >>> 1) : n >>> 1;
    return n >>> 0;
});
function crc32(bytes) {
    let crc = 0xffffffff;
    for (const value of bytes) crc = CRC_TABLE[(crc ^ value) & 255] ^ (crc >>> 8);
    return (crc ^ 0xffffffff) >>> 0;
}
function chunk(type, data) {
    const result = Buffer.allocUnsafe(data.length + 12);
    result.writeUInt32BE(data.length, 0);
    result.write(type, 4, 4, 'ascii');
    data.copy(result, 8);
    result.writeUInt32BE(crc32(result.subarray(4, data.length + 8)), data.length + 8);
    return result;
}
function chunks(bytes) {
    if (!bytes.subarray(0, 8).equals(SIGNATURE)) throw new Error('Not PNG');
    const result = [];
    for (let offset = 8; offset + 12 <= bytes.length;) {
        const size = bytes.readUInt32BE(offset);
        if (offset + 12 + size > bytes.length) throw new Error('Truncated PNG chunk');
        const type = bytes.toString('ascii', offset + 4, offset + 8);
        const data = bytes.subarray(offset + 8, offset + 8 + size);
        if (bytes.readUInt32BE(offset + 8 + size) !== crc32(bytes.subarray(offset + 4, offset + 8 + size))) throw new Error('Invalid PNG CRC');
        result.push({ type, data });
        offset += 12 + size;
        if (type === 'IEND') break;
    }
    if (result[0]?.type !== 'IHDR' || result.at(-1)?.type !== 'IEND') throw new Error('Incomplete PNG');
    return result;
}
function paeth(a, b, c) {
    const p = a + b - c, pa = Math.abs(p - a), pb = Math.abs(p - b), pc = Math.abs(p - c);
    return pa <= pb && pa <= pc ? a : pb <= pc ? b : c;
}
function decode(bytes) {
    const parts = chunks(bytes), header = parts[0].data;
    const width = header.readUInt32BE(0), height = header.readUInt32BE(4), depth = header[8], color = header[9];
    if (!width || !height || width * height > 64 * 1024 * 1024 || depth !== 8 || ![2, 3, 6].includes(color)
        || header[10] !== 0 || header[11] !== 0 || header[12] !== 0) throw new Error('Unsupported PNG format');
    const channels = color === 6 ? 4 : color === 2 ? 3 : 1;
    const stride = width * channels;
    const filtered = zlib.inflateSync(Buffer.concat(parts.filter(x => x.type === 'IDAT').map(x => x.data)));
    if (filtered.length !== (stride + 1) * height) throw new Error('Unexpected PNG image length');
    const raw = Buffer.allocUnsafe(stride * height);
    for (let y = 0; y < height; y++) {
        const input = y * (stride + 1), output = y * stride, filter = filtered[input];
        if (filter > 4) throw new Error('Unknown PNG filter');
        for (let x = 0; x < stride; x++) {
            const left = x >= channels ? raw[output + x - channels] : 0;
            const up = y ? raw[output + x - stride] : 0;
            const upperLeft = y && x >= channels ? raw[output + x - stride - channels] : 0;
            const prediction = filter === 0 ? 0 : filter === 1 ? left : filter === 2 ? up
                : filter === 3 ? (left + up) >>> 1 : paeth(left, up, upperLeft);
            raw[output + x] = (filtered[input + 1 + x] + prediction) & 255;
        }
    }
    const rgba = Buffer.allocUnsafe(width * height * 4);
    const palette = parts.find(x => x.type === 'PLTE')?.data;
    const alpha = parts.find(x => x.type === 'tRNS')?.data;
    if (color === 3 && !palette) throw new Error('Indexed PNG has no palette');
    for (let pixel = 0, output = 0, input = 0; pixel < width * height; pixel++, output += 4, input += channels) {
        if (color === 3) {
            const index = raw[input];
            if (index * 3 + 2 >= palette.length) throw new Error('PNG palette index out of range');
            rgba[output] = palette[index * 3]; rgba[output + 1] = palette[index * 3 + 1]; rgba[output + 2] = palette[index * 3 + 2];
            rgba[output + 3] = index < (alpha?.length || 0) ? alpha[index] : 255;
        } else {
            rgba[output] = raw[input]; rgba[output + 1] = raw[input + 1]; rgba[output + 2] = raw[input + 2];
            rgba[output + 3] = color === 6 ? raw[input + 3] : 255;
        }
    }
    return { width, height, color, rgba, parts, filtered };
}
function pixelHash(image) {
    return crypto.createHash('sha256').update(image.rgba).digest('hex');
}
function repack(image, compressed) {
    return Buffer.concat([SIGNATURE, ...image.parts.flatMap(part => part.type === 'IDAT' ? [] : part.type === 'IEND'
        ? [chunk('IDAT', compressed), chunk('IEND', Buffer.alloc(0))] : [chunk(part.type, part.data)])]);
}
function palettePng(image) {
    // These ancillary chunks contain samples whose representation depends on
    // the source color type. Do not retain them under a different color type.
    if (image.parts.some(x => ['bKGD', 'sBIT'].includes(x.type))) return null;
    const colors = new Map(), indices = Buffer.allocUnsafe(image.width * image.height);
    for (let offset = 0, pixel = 0; offset < image.rgba.length; offset += 4, pixel++) {
        const key = image.rgba.readUInt32BE(offset);
        let index = colors.get(key);
        if (index === undefined) {
            if (colors.size === 256) return null;
            index = colors.size;
            colors.set(key, index);
        }
        indices[pixel] = index;
    }
    const palette = Buffer.alloc(colors.size * 3), alpha = Buffer.alloc(colors.size);
    for (const [color, index] of colors) {
        palette[index * 3] = color >>> 24;
        palette[index * 3 + 1] = (color >>> 16) & 255;
        palette[index * 3 + 2] = (color >>> 8) & 255;
        alpha[index] = color & 255;
    }
    const header = Buffer.from(image.parts[0].data); header[9] = 3;
    const raw = Buffer.allocUnsafe((image.width + 1) * image.height);
    for (let y = 0; y < image.height; y++) {
        raw[y * (image.width + 1)] = 0;
        indices.copy(raw, y * (image.width + 1) + 1, y * image.width, (y + 1) * image.width);
    }
    const none = zlib.deflateSync(raw, { level: 9 });
    // On sprite strips, an Up filter usually compresses repeated rows well.
    for (let y = image.height - 1; y > 0; y--) {
        const row = y * (image.width + 1), previous = (y - 1) * (image.width + 1);
        raw[row] = 2;
        for (let x = 1; x <= image.width; x++) raw[row + x] = (raw[row + x] - raw[previous + x]) & 255;
    }
    const up = zlib.deflateSync(raw, { level: 9 });
    const best = none.length <= up.length ? none : up;
    const metadata = image.parts.filter(x => !['IHDR', 'PLTE', 'tRNS', 'IDAT', 'IEND'].includes(x.type));
    return Buffer.concat([SIGNATURE, chunk('IHDR', header), ...metadata.map(x => chunk(x.type, x.data)),
        chunk('PLTE', palette), chunk('tRNS', alpha), chunk('IDAT', best), chunk('IEND', Buffer.alloc(0))]);
}
function optimize(bytes) {
    const image = decode(bytes);
    const beforePixelSha256 = pixelHash(image);
    const recompressed = repack(image, zlib.deflateSync(image.filtered, { level: 9 }));
    const palette = palettePng(image);
    let result = bytes, method = 'unchanged';
    if (recompressed.length < result.length) { result = recompressed; method = 'recompress-existing-filters-zlib9'; }
    if (palette && palette.length < result.length) { result = palette; method = 'exact-rgba-palette-zlib9'; }
    const after = result === bytes ? image : decode(result);
    const afterPixelSha256 = pixelHash(after);
    if (image.width !== after.width || image.height !== after.height || beforePixelSha256 !== afterPixelSha256) {
        throw new Error('Lossless pixel verification failed');
    }
    return { bytes: result, method, width: image.width, height: image.height,
        beforePixelSha256, afterPixelSha256, originalColorType: image.color, optimizedColorType: after.color };
}
module.exports = { crc32, chunk, chunks, decode, pixelHash, optimize };
