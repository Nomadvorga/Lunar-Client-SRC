#!/usr/bin/env node
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const ROOT = path.resolve(__dirname, '../../src/main/resources/assets/renderhud/cosmetics');
const PREFIX = 'assets/renderhud/cosmetics/';
function hash(bytes) { return crypto.createHash('sha256').update(bytes).digest('hex'); }
function webpChunks(bytes) {
    if (bytes.toString('ascii', 0, 4) !== 'RIFF' || bytes.toString('ascii', 8, 12) !== 'WEBP'
        || bytes.readUInt32LE(4) + 8 !== bytes.length) throw new Error('Invalid WebP RIFF');
    const chunks = [], frames = [];
    let animationFlag = false, animationHeader = null;
    for (let offset = 12; offset + 8 <= bytes.length;) {
        const type = bytes.toString('ascii', offset, offset + 4), size = bytes.readUInt32LE(offset + 4), start = offset + 8;
        if (start + size > bytes.length) throw new Error('Truncated WebP chunk');
        chunks.push(type);
        if (type === 'VP8X') {
            if (size !== 10) throw new Error('Invalid VP8X header');
            animationFlag = Boolean(bytes[start] & 2);
        }
        if (type === 'ANIM') animationHeader = { backgroundColor: bytes.readUInt32LE(start), loopCount: bytes.readUInt16LE(start + 4) };
        if (type === 'ANMF') {
            if (size < 16) throw new Error('Invalid WebP frame');
            frames.push({ x: bytes.readUIntLE(start, 3) * 2, y: bytes.readUIntLE(start + 3, 3) * 2,
                width: bytes.readUIntLE(start + 6, 3) + 1, height: bytes.readUIntLE(start + 9, 3) + 1,
                durationMs: bytes.readUIntLE(start + 12, 3), flags: bytes[start + 15] });
        }
        offset += 8 + size + (size & 1);
    }
    return { chunks, animationFlag, encodedFrames: frames.length || 1, animationHeader, frames };
}
function audit(root = ROOT) {
    const catalog = JSON.parse(fs.readFileSync(path.join(root, 'catalog.json'), 'utf8'));
    const byId = new Map(catalog.assets.map(x => [x.id, x]));
    const report = { schemaVersion: 1, method: 'Inspect every original RIFF/WEBP container for VP8X animation flag, ANIM and ANMF chunks; inspect PNG IHDR and original mcmeta without relying on catalog animated labels',
        summary: { textures: 0, originalWebpBytes: 0, pngBytes: 0, encodedAnimatedWebp: 0, encodedWebpFrames: 0,
            withMcmeta: 0, multiFrameSpriteAtlases: 0, above4096: 0, above8192: 0, above16384: 0,
            maxWidth: 0, maxHeight: 0, pngColorTypes: {}, mcmetaLayouts: {} }, assets: [] };
    const summary = report.summary;
    for (const asset of catalog.assets.filter(x => x.id.endsWith('.webp'))) {
        const original = fs.readFileSync(path.join(root, asset.resourcePath.slice(PREFIX.length)));
        if (hash(original) !== asset.sha256) throw new Error('Original asset changed: ' + asset.id);
        const webp = webpChunks(original);
        const png = fs.readFileSync(path.join(root, asset.decodedPng.resourcePath.slice(PREFIX.length)));
        if (hash(png) !== asset.decodedPng.sha256) throw new Error('PNG asset changed: ' + asset.id);
        const width = png.readUInt32BE(16), height = png.readUInt32BE(20);
        const item = { id: asset.id, sourceSha256: asset.sha256, originalBytes: original.length,
            pngBytes: png.length, width, height, pngBitDepth: png[24], pngColorType: png[25], webp };
        const metaAsset = byId.get(asset.id + '.mcmeta');
        if (metaAsset) {
            const bytes = fs.readFileSync(path.join(root, metaAsset.resourcePath.slice(PREFIX.length)));
            const meta = JSON.parse(bytes.toString('utf8'));
            item.mcmeta = { id: metaAsset.id, sha256: hash(bytes), animation: meta.animation || null };
            summary.withMcmeta++;
            if (meta.animation) {
                const frameWidth = meta.animation.width || Math.min(width, height);
                const frameHeight = meta.animation.height || Math.min(width, height);
                const columns = width / frameWidth, rows = height / frameHeight;
                item.spriteAtlas = { frameWidth, frameHeight, columns, rows,
                    frames: Number.isInteger(columns) && Number.isInteger(rows) ? columns * rows : null };
                const layout = Object.keys(meta.animation).sort().join(',');
                summary.mcmetaLayouts[layout] = (summary.mcmetaLayouts[layout] || 0) + 1;
                if (item.spriteAtlas.frames > 1) summary.multiFrameSpriteAtlases++;
            }
        }
        summary.textures++; summary.originalWebpBytes += original.length; summary.pngBytes += png.length;
        summary.encodedWebpFrames += webp.encodedFrames;
        if (webp.animationFlag || webp.animationHeader || webp.frames.length) summary.encodedAnimatedWebp++;
        for (const size of [4096, 8192, 16384]) if (width > size || height > size) summary['above' + size]++;
        summary.maxWidth = Math.max(summary.maxWidth, width); summary.maxHeight = Math.max(summary.maxHeight, height);
        const colorKey = png[24] + '/' + png[25];
        summary.pngColorTypes[colorKey] = (summary.pngColorTypes[colorKey] || 0) + 1;
        report.assets.push(item);
    }
    return report;
}
module.exports = { webpChunks, audit };
if (require.main === module) {
    const result = audit(process.argv[2] ? path.resolve(process.argv[2]) : ROOT);
    const target = path.join(__dirname, 'texture-audit.json');
    fs.writeFileSync(target + '.tmp', JSON.stringify(result, null, 2) + '\n');
    fs.renameSync(target + '.tmp', target);
    console.log(JSON.stringify(result.summary, null, 2));
}
