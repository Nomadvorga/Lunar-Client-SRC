#!/usr/bin/env node
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const { Worker, isMainThread, parentPort } = require('node:worker_threads');
const codec = require('./png-lossless.cjs');
const ROOT = path.resolve(__dirname, '../../src/main/resources/assets/renderhud/cosmetics');
const STAGE = path.resolve(__dirname, '../../build/cosmetics-png-optimization');
const INDEX = path.join(__dirname, 'decoded-textures.json');
const PREFIX = 'assets/renderhud/cosmetics/';
function hash(bytes) { return crypto.createHash('sha256').update(bytes).digest('hex'); }
function atomicWrite(file, bytes) {
    fs.mkdirSync(path.dirname(file), { recursive: true });
    fs.writeFileSync(file + '.tmp', bytes);
    fs.renameSync(file + '.tmp', file);
}
if (!isMainThread) {
    parentPort.on('message', task => {
        try {
            const before = fs.readFileSync(task.input);
            if (hash(before) !== task.previous.sha256) throw new Error('Input PNG hash changed');
            const result = codec.optimize(before);
            const sha256 = hash(result.bytes);
            const changed = result.bytes.length < before.length;
            if (changed) atomicWrite(task.output, result.bytes);
            parentPort.postMessage({ id: task.id, previous: task.previous,
                optimized: { ...task.previous, sha256, bytes: result.bytes.length },
                beforePixelSha256: result.beforePixelSha256, afterPixelSha256: result.afterPixelSha256,
                method: result.method, changed, originalColorType: result.originalColorType,
                optimizedColorType: result.optimizedColorType });
        } catch (error) { parentPort.postMessage({ error: error.stack, id: task.id }); }
    });
} else {
    async function optimize(root = ROOT, stage = STAGE, concurrency = 4) {
        const catalogBytes = fs.readFileSync(path.join(root, 'catalog.json'));
        const catalog = JSON.parse(catalogBytes.toString('utf8'));
        const textures = catalog.assets.filter(x => x.decodedPng);
        const receipt = { schemaVersion: 1, pixelFormat: 'RGBA8, scanline order, exact alpha and RGB including transparent pixels',
            algorithm: 'Preserve original PNG pixels/metadata; choose smallest of unchanged, existing-filter zlib9, or exact <=256 RGBA palette with none/Up filtering and zlib9',
            sourceCatalogSha256: hash(catalogBytes), sourceDecodedIndexSha256: hash(fs.readFileSync(INDEX)),
            assets: [] };
        fs.mkdirSync(stage, { recursive: true });
        let cursor = 0, completed = 0;
        console.log('Staging verified lossless optimization for ' + textures.length + ' textures, concurrency ' + concurrency);
        await Promise.all(Array.from({ length: concurrency }, () => new Promise((resolve, reject) => {
            const worker = new Worker(__filename);
            function next() {
                if (cursor >= textures.length) { worker.terminate().then(resolve, reject); return; }
                const asset = textures[cursor++];
                const relative = asset.decodedPng.resourcePath.slice(PREFIX.length);
                worker.postMessage({ id: asset.id, previous: asset.decodedPng,
                    input: path.join(root, relative), output: path.join(stage, relative) });
            }
            worker.once('error', reject);
            worker.on('message', result => {
                if (result.error) { worker.terminate(); reject(new Error(result.id + ': ' + result.error)); return; }
                receipt.assets.push(result); completed++;
                if (completed % 500 === 0) console.log('Verified pixels ' + completed + '/' + textures.length);
                next();
            });
            next();
        })));
        receipt.assets.sort((a, b) => a.id.localeCompare(b.id, 'en'));
        receipt.summary = { textures: textures.length, reduced: receipt.assets.filter(x => x.changed).length,
            beforeBytes: receipt.assets.reduce((sum, x) => sum + x.previous.bytes, 0),
            afterBytes: receipt.assets.reduce((sum, x) => sum + x.optimized.bytes, 0),
            paletteTextures: receipt.assets.filter(x => x.method === 'exact-rgba-palette-zlib9').length,
            pixelHashMismatches: receipt.assets.filter(x => x.beforePixelSha256 !== x.afterPixelSha256).length };
        receipt.summary.savedBytes = receipt.summary.beforeBytes - receipt.summary.afterBytes;
        receipt.summary.savedPercent = 100 * receipt.summary.savedBytes / receipt.summary.beforeBytes;
        atomicWrite(path.join(stage, 'optimization.json'), JSON.stringify(receipt, null, 2) + '\n');
        console.log(JSON.stringify({ stage, summary: receipt.summary }, null, 2));
        return receipt;
    }
    function publish(root = ROOT, stage = STAGE) {
        const receipt = JSON.parse(fs.readFileSync(path.join(stage, 'optimization.json'), 'utf8'));
        const catalogFile = path.join(root, 'catalog.json');
        const catalogBytes = fs.readFileSync(catalogFile);
        if (hash(catalogBytes) !== receipt.sourceCatalogSha256 || hash(fs.readFileSync(INDEX)) !== receipt.sourceDecodedIndexSha256) {
            throw new Error('Catalog/index changed while optimizing; do not publish against a different generation');
        }
        if (!receipt.summary.savedBytes || receipt.summary.pixelHashMismatches) throw new Error('No verified reduction to publish');
        const byId = new Map(receipt.assets.map(x => [x.id, x]));
        const catalog = JSON.parse(catalogBytes.toString('utf8'));
        const index = JSON.parse(fs.readFileSync(INDEX, 'utf8'));
        const animationReportFile = path.join(__dirname, 'texture-audit.json');
        const animationBytes = fs.existsSync(animationReportFile) ? fs.readFileSync(animationReportFile) : null;
        const animationReport = animationBytes ? JSON.parse(animationBytes.toString('utf8')) : null;
        if (animationReport?.summary.encodedAnimatedWebp) throw new Error('Actual encoded animation requires review before publishing');
        // Validate every old file and staged replacement before changing anything.
        for (const item of receipt.assets) {
            const relative = item.previous.resourcePath.slice(PREFIX.length);
            const original = fs.readFileSync(path.join(root, relative));
            const currentHash = hash(original);
            if (currentHash !== item.previous.sha256 && currentHash !== item.optimized.sha256) throw new Error('PNG changed before publication: ' + item.id);
            if (item.changed && hash(fs.readFileSync(path.join(stage, relative))) !== item.optimized.sha256) throw new Error('Staged PNG changed');
            if (item.beforePixelSha256 !== item.afterPixelSha256) throw new Error('Unverified pixels');
        }
        const marker = path.join(__dirname, 'TEXTURE-PUBLISHING');
        atomicWrite(marker, 'Manifest/PNG publication in progress. Pause packaging and catalog hash reads until this marker is gone.\n');
        // Same pixel data and same resource IDs. Each file replacement and final
        // catalog switch is atomic; consumers must reload after this short batch.
        for (const item of receipt.assets.filter(x => x.changed)) {
            const relative = item.previous.resourcePath.slice(PREFIX.length);
            const target = path.join(root, relative);
            const backup = path.join(stage, 'previous', relative);
            if (hash(fs.readFileSync(target)) === item.optimized.sha256) continue; // resume interrupted publication
            fs.mkdirSync(path.dirname(backup), { recursive: true });
            fs.copyFileSync(target, backup);
            atomicWrite(target, fs.readFileSync(path.join(stage, relative)));
        }
        const optimizationProvenance = { tool: 'tools/cosmetics/png-lossless.cjs', algorithm: receipt.algorithm,
            pixelFormat: receipt.pixelFormat, receipt: 'tools/cosmetics/png-optimization.json',
            textures: receipt.summary.textures, savedBytes: receipt.summary.savedBytes,
            beforeBytes: receipt.summary.beforeBytes, afterBytes: receipt.summary.afterBytes, pixelHashMismatches: 0 };
        for (const asset of catalog.assets) {
            const item = byId.get(asset.id);
            if (item) asset.decodedPng = { ...item.optimized, rgba8Sha256: item.afterPixelSha256 };
        }
        for (const asset of index.assets) {
            const item = byId.get(asset.id);
            if (item) asset.decodedPng = { ...item.optimized, rgba8Sha256: item.afterPixelSha256 };
        }
        catalog.textureConversion.losslessOptimization = optimizationProvenance;
        index.losslessOptimization = optimizationProvenance;
        if (animationReport) {
            const audit = { tool: 'tools/cosmetics/audit-textures.cjs', report: 'tools/cosmetics/texture-audit.json',
                reportSha256: hash(animationBytes), inspectedWebpContainers: animationReport.summary.textures,
                encodedAnimatedWebp: animationReport.summary.encodedAnimatedWebp,
                multiFrameSpriteAtlases: animationReport.summary.multiFrameSpriteAtlases,
                originalMcmetaFiles: animationReport.summary.withMcmeta };
            catalog.textureConversion.animationAudit = audit;
            index.animationAudit = audit;
            catalog.textureConversion.operation = index.operation = 'decode static WebP container to lossless PNG; RIFF animation scan found no encoded animation; retain full sprite atlas and original mcmeta';
        }
        const sums = [];
        for (const asset of catalog.assets) {
            sums.push(asset.sha256 + '  ' + asset.resourcePath.slice(PREFIX.length));
            if (asset.decodedPng) sums.push(asset.decodedPng.sha256 + '  ' + asset.decodedPng.resourcePath.slice(PREFIX.length));
        }
        atomicWrite(path.join(root, 'SHA256SUMS'), sums.sort().join('\n') + '\n');
        atomicWrite(INDEX, JSON.stringify(index, null, 2) + '\n');
        atomicWrite(path.join(__dirname, 'png-optimization.json'), JSON.stringify(receipt, null, 2) + '\n');
        atomicWrite(catalogFile, JSON.stringify(catalog, null, 2) + '\n');
        fs.unlinkSync(marker);
        console.log('Published same texture paths and exact RGBA pixels: ' + JSON.stringify(receipt.summary));
        return receipt.summary;
    }
    module.exports = { optimize, publish };
    if (require.main === module) {
        const action = process.argv[2] || '--stage';
        if (action === '--stage') optimize().catch(error => { console.error(error.stack); process.exitCode = 1; });
        else if (action === '--publish') {
            try { publish(); } catch (error) { console.error(error.stack); process.exitCode = 1; }
        } else throw new Error('Use --stage or --publish');
    }
}
