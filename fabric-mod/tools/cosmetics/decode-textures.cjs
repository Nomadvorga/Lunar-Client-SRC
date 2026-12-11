#!/usr/bin/env node
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');
const crypto = require('node:crypto');
const { webpChunks } = require('./audit-textures.cjs');
const ROOT = path.resolve(__dirname, '../../src/main/resources/assets/renderhud/cosmetics');
const INDEX = path.join(__dirname, 'decoded-textures.json');
const PREFIX = 'assets/renderhud/cosmetics/';
function hash(bytes) { return crypto.createHash('sha256').update(bytes).digest('hex'); }
function run(command, args) {
    return new Promise((resolve, reject) => {
        const process = cp.spawn(command, args, { windowsHide: true, stdio: ['ignore', 'ignore', 'pipe'] });
        let error = '';
        process.stderr.on('data', bytes => { error += bytes.toString(); });
        process.once('error', reject);
        process.once('close', code => code === 0 ? resolve() : reject(new Error(error || 'ffmpeg exit ' + code)));
    });
}
async function main(ffmpeg, root = ROOT, concurrency = 8) {
    const catalog = JSON.parse(fs.readFileSync(path.join(root, 'catalog.json'), 'utf8'));
    const previous = fs.existsSync(INDEX) ? JSON.parse(fs.readFileSync(INDEX, 'utf8')) : {};
    const old = new Map((previous.assets || []).map(x => [x.id, x]));
    const version = cp.spawnSync(ffmpeg, ['-version'], { encoding: 'utf8', windowsHide: true });
    if (version.status !== 0) throw new Error('Cannot run ffmpeg');
    const result = { schemaVersion: 1, tool: version.stdout.split(/\r?\n/)[0],
        operation: 'decode static WebP container to lossless PNG after rejecting ANIM/ANMF or animation flag; retain full sprite atlas and original mcmeta', assets: [] };
    const textures = catalog.assets.filter(x => x.id.endsWith('.webp'));
    let cursor = 0, finished = 0;
    function save() {
        fs.writeFileSync(INDEX + '.tmp', JSON.stringify(result, null, 2) + '\n');
        fs.renameSync(INDEX + '.tmp', INDEX);
    }
    console.log('Decoding ' + textures.length + ' original WebP assets with concurrency ' + concurrency);
    await Promise.all(Array.from({ length: concurrency }, async () => {
        while (cursor < textures.length) {
            const asset = textures[cursor++];
            const relative = 'decoded/' + asset.sourcePath.replace(/\.webp$/, '.png');
            const target = path.join(root, relative);
            const input = path.join(root, asset.resourcePath.slice(PREFIX.length));
            const original = fs.readFileSync(input);
            if (hash(original) !== asset.sha256) throw new Error('Original WebP hash mismatch: ' + asset.id);
            const container = webpChunks(original);
            if (container.animationFlag || container.animationHeader || container.frames.length) {
                throw new Error('Actual encoded WebP animation requires a multi-frame decoder; refusing first-frame output: ' + asset.id);
            }
            const cached = old.get(asset.id);
            if (cached?.sourceSha256 === asset.sha256 && fs.existsSync(target)
                && hash(fs.readFileSync(target)) === cached.decodedPng.sha256) result.assets.push(cached);
            else {
                fs.mkdirSync(path.dirname(target), { recursive: true });
                await run(ffmpeg, ['-hide_banner', '-loglevel', 'error', '-nostdin', '-y', '-i', input,
                    '-frames:v', '1', '-threads', '1', '-update', '1', target]);
                const png = fs.readFileSync(target);
                result.assets.push({ id: asset.id, sourceSha256: asset.sha256,
                    decodedPng: { resourcePath: PREFIX + relative, sha256: hash(png), bytes: png.length,
                        width: png.readUInt32BE(16), height: png.readUInt32BE(20) } });
            }
            finished++;
            if (finished % 500 === 0) { console.log('Decoded/verified ' + finished + '/' + textures.length); save(); }
        }
    }));
    result.assets.sort((a, b) => a.id.localeCompare(b.id, 'en'));
    if (result.assets.length === old.size && result.assets.every(asset => {
        const earlier = old.get(asset.id);
        return earlier?.sourceSha256 === asset.sourceSha256 && earlier.decodedPng.sha256 === asset.decodedPng.sha256;
    })) {
        // Reusing every prior output must not erase its recorded optimization
        // or claim that a different FFmpeg version created those same bytes.
        if (previous.tool) result.tool = previous.tool;
        if (previous.losslessOptimization) result.losslessOptimization = previous.losslessOptimization;
        if (previous.animationAudit) result.animationAudit = previous.animationAudit;
    }
    save();
    console.log('Decoded/verified ' + result.assets.length + ' textures; rebuild catalog to attach the derivatives.');
    return result;
}
module.exports = { main };
if (require.main === module) main(process.argv[2] || 'ffmpeg', process.argv[3] ? path.resolve(process.argv[3]) : ROOT)
    .catch(error => { console.error(error.stack); process.exitCode = 1; });
