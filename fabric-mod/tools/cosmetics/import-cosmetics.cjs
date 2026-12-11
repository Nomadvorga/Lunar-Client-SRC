#!/usr/bin/env node
'use strict';

// Offline, dependency-free importer. Only explicitly selected public asset paths
// are read from a local installation; profile/account files are never traversed.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const cp = require('node:child_process');
const { webpChunks } = require('./audit-textures.cjs');

const RESOURCE_PREFIX = 'assets/renderhud/cosmetics/';
function sha(bytes, algorithm = 'sha256') {
    return crypto.createHash(algorithm).update(bytes).digest('hex');
}
function normalizeResource(value) {
    if (typeof value !== 'string' || value.includes('\\') || value.includes('\0')) return null;
    const match = /^([a-z0-9_-]+):([a-zA-Z0-9_./-]+)$/.exec(value);
    if (!match || match[2].startsWith('/') || match[2].split('/').some(p => !p || p === '.' || p === '..')) return null;
    return value;
}
function resourceReferences(value, result = new Set()) {
    if (typeof value === 'string') {
        if (normalizeResource(value) && /\.(json|webp|png|gif|bobj|obj|molang|fsh|vsh)$/.test(value)) result.add(value);
    } else if (Array.isArray(value)) {
        for (const item of value) resourceReferences(item, result);
    } else if (value && typeof value === 'object') {
        for (const [key, item] of Object.entries(value)) {
            resourceReferences(key, result);
            resourceReferences(item, result);
        }
    }
    return result;
}
function kindFor(id) {
    if (id.includes('/icons/') || id.includes(':icons/')) return 'icon';
    if (id.endsWith('.gek.json')) return 'model-definition';
    if (id.endsWith('.geo.json')) return 'geometry';
    if (id.endsWith('.anim.json')) return 'animation';
    if (id.endsWith('.particle.json')) return 'particle-scheme';
    if (id.endsWith('.bobj')) return 'emote-model-or-animation';
    if (id.endsWith('.obj')) return 'obj-geometry';
    if (id.endsWith('.mcmeta')) return 'texture-animation';
    if (/\.(webp|png|gif)$/.test(id)) return 'texture';
    if (/\.(fsh|vsh)$/.test(id)) return 'shader';
    if (id.endsWith('.molang')) return 'molang-library';
    return 'metadata';
}
function listFiles(root, relative = '') {
    if (!fs.existsSync(root)) return [];
    const found = [];
    for (const entry of fs.readdirSync(path.join(root, relative), { withFileTypes: true })) {
        // Symlinks are deliberately not followed outside the selected asset tree.
        const rel = relative ? relative + '/' + entry.name : entry.name;
        if (entry.isDirectory()) found.push(...listFiles(root, rel));
        else if (entry.isFile()) found.push(rel);
    }
    return found.sort();
}
function selectedCachePath(rel) {
    return /^assets\/lunar\/(?:cosmetics(?:\/|\.json$)|emotes\/|particles\/|badges(?:\/|\.json$)|sprays(?:\/|\.json$)|jit_index$|shaders\/cloaks\/)/.test(rel)
        || /^assets\/lunar-jit\/(?:cosmetics\/|downloaded_index\.json$)/.test(rel);
}
function selectedJarPath(rel) {
    return /^assets\/lunar\/(?:icons\/cosmetics\/|icons\/assets\/(?:cosmetic|emote)-|icons\/mainmenu\/cosmetics|cosmetic_shaders\/)/.test(rel)
        || /^assets\/minecraft\/shaders\/(?:core|program)\/cosmetic_highlight/.test(rel);
}
function assetId(rel) {
    const match = /^assets\/([^/]+)\/(.+)$/.exec(rel);
    const id = match && match[1] + ':' + match[2];
    if (!normalizeResource(id)) throw new Error('Unsafe asset path: ' + rel);
    return id;
}
function readZipSelected(file, accept) {
    const bytes = fs.readFileSync(file);
    let end = -1;
    for (let i = bytes.length - 22; i >= Math.max(0, bytes.length - 65557); i--) {
        if (bytes.readUInt32LE(i) === 0x06054b50) { end = i; break; }
    }
    if (end < 0) throw new Error('ZIP central directory not found');
    const result = [];
    const count = bytes.readUInt16LE(end + 10);
    let offset = bytes.readUInt32LE(end + 16);
    for (let i = 0; i < count; i++) {
        if (bytes.readUInt32LE(offset) !== 0x02014b50) throw new Error('Invalid ZIP directory');
        const method = bytes.readUInt16LE(offset + 10);
        const length = bytes.readUInt32LE(offset + 20);
        const plainLength = bytes.readUInt32LE(offset + 24);
        const nameLength = bytes.readUInt16LE(offset + 28);
        const extraLength = bytes.readUInt16LE(offset + 30);
        const commentLength = bytes.readUInt16LE(offset + 32);
        const localOffset = bytes.readUInt32LE(offset + 42);
        const name = bytes.subarray(offset + 46, offset + 46 + nameLength).toString('utf8');
        if (accept(name)) {
            assetId(name);
            if (bytes.readUInt32LE(localOffset) !== 0x04034b50) throw new Error('Invalid ZIP local header');
            const dataOffset = localOffset + 30 + bytes.readUInt16LE(localOffset + 26) + bytes.readUInt16LE(localOffset + 28);
            const compressed = bytes.subarray(dataOffset, dataOffset + length);
            const data = method === 0 ? compressed : method === 8 ? zlib.inflateRawSync(compressed) : null;
            if (!data || data.length !== plainLength) throw new Error('Unsupported/corrupt ZIP entry: ' + name);
            result.push({ path: name, bytes: data });
        }
        offset += 46 + nameLength + extraLength + commentLength;
    }
    return { sha256: sha(bytes), bytes: bytes.length, files: result };
}
function indexHashes(text) {
    const result = new Map();
    for (const line of text.split(/\r?\n/)) {
        const match = /^(assets\/\S+) ([0-9a-f]{40}) \d+ \d+$/.exec(line);
        if (match && selectedCachePath(match[1])) result.set(assetId(match[1]), match[2]);
    }
    return result;
}
function parseArguments(args) {
    const options = {
        lunarRoot: path.join(process.env.USERPROFILE || '', '.lunarclient'),
        jar: path.resolve(__dirname, '../../../lunar-original.jar'),
        output: path.resolve(__dirname, '../../src/main/resources/assets/renderhud/cosmetics'),
        ffmpeg: null,
        publicReceipts: path.join(__dirname, 'public-downloads.json'),
        decodedIndex: path.join(__dirname, 'decoded-textures.json'),
    };
    const names = { '--lunar-root': 'lunarRoot', '--jar': 'jar', '--output': 'output', '--ffmpeg': 'ffmpeg', '--public-receipts': 'publicReceipts', '--decoded-index': 'decodedIndex' };
    for (let i = 0; i < args.length; i++) {
        const name = names[args[i]];
        if (!name || !args[i + 1]) throw new Error('Expected --lunar-root, --jar, --output, or --ffmpeg followed by a value');
        options[name] = path.resolve(args[++i]);
    }
    return options;
}
function buildCatalog(options) {
    const assets = new Map();
    const bytesById = new Map();
    const sources = [];
    function add(rel, bytes, sourceId, expectedSha1) {
        const id = assetId(rel);
        const resourcePath = RESOURCE_PREFIX + 'original/' + rel;
        const sha1 = sha(bytes, 'sha1');
        const asset = {
            id, resourcePath, kind: kindFor(id), bytes: bytes.length, sha256: sha(bytes), sha1,
            sourceId, sourcePath: rel,
        };
        if (expectedSha1) {
            asset.expectedSha1 = expectedSha1;
            asset.indexIntegrity = expectedSha1 === sha1 ? 'match' : 'mismatch';
        }
        assets.set(id, asset);
        bytesById.set(id, bytes);
    }
    if (fs.existsSync(options.jar)) {
        const jar = readZipSelected(options.jar, selectedJarPath);
        sources.push({ id: 'original-jar', kind: 'jar', label: path.basename(options.jar), sha256: jar.sha256, bytes: jar.bytes });
        for (const entry of jar.files) add(entry.path, entry.bytes, 'original-jar');
    }
    const baseRoot = path.join(options.lunarRoot, 'textures');
    const indexFile = path.join(baseRoot, 'assets/lunar/jit_index');
    const expectedBase = fs.existsSync(indexFile) ? indexHashes(fs.readFileSync(indexFile, 'utf8')) : new Map();
    for (const [sourceId, root, label] of [
        ['lunar-textures', baseRoot, '.lunarclient/textures'],
        ['lunar-jit', path.join(options.lunarRoot, 'jit'), '.lunarclient/jit'],
    ]) {
        if (!fs.existsSync(root)) continue;
        const files = listFiles(root).filter(selectedCachePath);
        sources.push({ id: sourceId, kind: 'local-cache', label, files: files.length });
        let expected = expectedBase;
        if (sourceId === 'lunar-jit') {
            const index = path.join(root, 'assets/lunar-jit/downloaded_index.json');
            const hashes = fs.existsSync(index) ? JSON.parse(fs.readFileSync(index, 'utf8')) : {};
            expected = new Map(Object.entries(hashes).map(([rel, hash]) => ['lunar-jit:' + rel, hash]));
        }
        for (const rel of files) add(rel, fs.readFileSync(path.join(root, rel)), sourceId, expected.get(assetId(rel)));
    }
    if (options.publicReceipts && fs.existsSync(options.publicReceipts)) {
        const receiptBytes = fs.readFileSync(options.publicReceipts);
        const receipts = JSON.parse(receiptBytes.toString('utf8'));
        sources.push({ id: 'lunar-public-cdn', kind: 'public-first-party-content-addressed-cdn',
            label: 'textures.lunarclientcdn.com', endpoint: receipts.endpoint,
            endpointEvidence: receipts.endpointEvidence, indexSha256: receipts.indexSha256,
            receiptsSha256: sha(receiptBytes), authentication: 'none' });
        for (const row of receipts.assets) {
            if (row.status !== 200 && row.status !== 'local-index-match') continue;
            if (!selectedCachePath(row.sourcePath)) throw new Error('Unexpected public source path');
            const file = path.join(options.output, 'original', row.sourcePath);
            const bytes = fs.readFileSync(file);
            if (bytes.length !== row.expectedBytes || sha(bytes, 'sha1') !== row.sha1 || sha(bytes) !== row.sha256) {
                throw new Error('Public download hash mismatch: ' + row.sourcePath);
            }
            // Base-cache copies already have truthful cache provenance; retain it.
            if (row.status === 'local-index-match' && assets.has(assetId(row.sourcePath))) continue;
            add(row.sourcePath, bytes, 'lunar-public-cdn', row.sha1);
            const asset = assets.get(assetId(row.sourcePath));
            asset.url = row.url;
            if (row.status === 200) {
                asset.httpStatus = 200;
                asset.fetchedAt = row.fetchedAt;
                asset.contentType = row.contentType;
            } else asset.provenanceNote = 'Previously present output bytes match the exact source-indexed CDN payload';
        }
    }
    function resolve(id) {
        if (!normalizeResource(id)) return null;
        return assets.get(id) || (id.startsWith('lunar:') ? assets.get('lunar-jit:' + id.slice(6)) : null) || null;
    }
    function closure(id, additional = []) {
        const found = new Set(), missing = new Set();
        function visit(resource, optional = false) {
            const asset = resolve(resource);
            if (!asset) { if (!optional) missing.add(resource); return; }
            if (found.has(asset.id)) return;
            found.add(asset.id);
            if (/\.(json|mcmeta)$/.test(asset.id)) {
                let json;
                try { json = JSON.parse(bytesById.get(asset.id).toString('utf8')); }
                catch { missing.add('invalid-json:' + asset.id); return; }
                for (const dependency of resourceReferences(json)) visit(dependency);
            }
            if (/\.(webp|png|gif)$/.test(asset.id)) visit(resource + '.mcmeta', true);
        }
        visit(id);
        for (const dependency of additional) visit(dependency);
        return { assets: [...found].sort(), missing: [...missing].sort() };
    }
    const metadata = resolve('lunar:cosmetics.json');
    if (!metadata) throw new Error('Local cosmetics.json was not found; no catalog was written');
    const original = JSON.parse(bytesById.get(metadata.id).toString('utf8'));
    if (!Array.isArray(original)) throw new Error('cosmetics.json must contain an array');
    const seenIds = new Set();
    const cosmetics = original.map(item => {
        if (!Number.isSafeInteger(item.id) || item.id < 0 || seenIds.has(item.id) || !normalizeResource(item.resource)) {
            throw new Error('Invalid or duplicate catalog ID/resource: ' + item.id);
        }
        seenIds.add(item.id);
        const additional = [];
        // The legacy source catalog uses shared OBJ geometry beside each
        // indexed hats/bodywear texture family. Every such inferred path is
        // backed by an actual jit_index row, rather than a guessed HTTP URL.
        if (!item.geckolibCosmetic && !['cloak', 'dragon_wings'].includes(item.category)) {
            const family = /^lunar:(cosmetics\/models\/(?:hats|bodywear)\/([^/]+))\//.exec(item.resource);
            if (family) {
                const geometry = 'lunar:' + family[1] + '/' + family[2] + '.obj';
                if (expectedBase.has(geometry)) additional.push(geometry);
            }
        }
        const dependencies = closure(item.resource, additional);
        const primary = resolve(item.resource);
        return { ...item, availability: {
            status: primary ? dependencies.missing.length ? 'partial' : 'complete' : 'metadata-only',
            primaryAsset: primary ? primary.id : null,
            ...dependencies,
        } };
    });
    const emoteAsset = resolve('lunar:emotes/emotes.json');
    const emoteMetadata = emoteAsset ? JSON.parse(bytesById.get(emoteAsset.id).toString('utf8')) : {};
    const emotes = (emoteMetadata.emotes || []).map(item => {
        const icon = resolve('lunar:emotes/icons/' + item.id + '.webp');
        const action = resolve('lunar:emotes/models/actions/' + item.name + '.bobj');
        return { ...item, iconAsset: icon ? icon.id : null, actionAsset: action ? action.id : null,
            availability: 'resource-inventory-only' };
    });
    const summary = {
        cosmetics: cosmetics.length,
        complete: cosmetics.filter(x => x.availability.status === 'complete').length,
        partial: cosmetics.filter(x => x.availability.status === 'partial').length,
        metadataOnly: cosmetics.filter(x => x.availability.status === 'metadata-only').length,
        categories: [...new Set(cosmetics.map(x => x.category))].length,
        emotes: emotes.length,
        assets: assets.size,
        originalBytes: [...assets.values()].reduce((sum, x) => sum + x.bytes, 0),
        geometryFiles: [...assets.values()].filter(x => x.kind === 'geometry').length,
        objGeometryFiles: [...assets.values()].filter(x => x.kind === 'obj-geometry').length,
        animationFiles: [...assets.values()].filter(x => x.kind === 'animation').length,
        emoteModelFiles: [...assets.values()].filter(x => x.kind === 'emote-model-or-animation').length,
        particleSchemes: [...assets.values()].filter(x => x.kind === 'particle-scheme').length,
        indexMismatches: [...assets.values()].filter(x => x.indexIntegrity === 'mismatch').length,
    };
    return { schemaVersion: 1, scope: 'offline-local-assets', sources, summary,
        assets: [...assets.values()].sort((a, b) => a.id.localeCompare(b.id, 'en')), cosmetics, emotes,
        _bytesById: bytesById };
}
function writeCatalog(catalog, options) {
    fs.mkdirSync(options.output, { recursive: true });
    function write(rel, bytes) {
        const target = path.join(options.output, rel);
        fs.mkdirSync(path.dirname(target), { recursive: true });
        if (!fs.existsSync(target) || !fs.readFileSync(target).equals(bytes)) fs.writeFileSync(target, bytes);
    }
    for (const asset of catalog.assets) {
        write(asset.resourcePath.slice(RESOURCE_PREFIX.length), catalog._bytesById.get(asset.id));
    }
    if (options.decodedIndex && fs.existsSync(options.decodedIndex)) {
        const decodedIndex = JSON.parse(fs.readFileSync(options.decodedIndex, 'utf8'));
        const byId = new Map(decodedIndex.assets.map(x => [x.id, x]));
        catalog.textureConversion = { tool: decodedIndex.tool, operation: decodedIndex.operation,
            ...(decodedIndex.losslessOptimization ? { losslessOptimization: decodedIndex.losslessOptimization } : {}),
            ...(decodedIndex.animationAudit ? { animationAudit: decodedIndex.animationAudit } : {}) };
        for (const asset of catalog.assets) {
            const decoded = byId.get(asset.id);
            if (!decoded || decoded.sourceSha256 !== asset.sha256) continue;
            if (!decoded.decodedPng.resourcePath.startsWith(RESOURCE_PREFIX + 'decoded/')
                || decoded.decodedPng.resourcePath.includes('..') || decoded.decodedPng.resourcePath.includes('\\')) {
                throw new Error('Unsafe decoded texture path');
            }
            const png = fs.readFileSync(path.join(options.output, decoded.decodedPng.resourcePath.slice(RESOURCE_PREFIX.length)));
            if (sha(png) !== decoded.decodedPng.sha256 || png.length !== decoded.decodedPng.bytes) throw new Error('Decoded texture hash mismatch');
            asset.decodedPng = decoded.decodedPng;
        }
    }
    if (options.ffmpeg) {
        const version = cp.spawnSync(options.ffmpeg, ['-version'], { encoding: 'utf8', windowsHide: true });
        if (version.status !== 0) throw new Error('Cannot run ffmpeg: ' + options.ffmpeg);
        catalog.textureConversion = { tool: version.stdout.split(/\r?\n/)[0], operation: 'decode static WebP container to lossless PNG after rejecting ANIM/ANMF or animation flag; retain full sprite atlas and original mcmeta' };
        for (const asset of catalog.assets.filter(x => x.id.endsWith('.webp'))) {
            const relative = 'decoded/' + asset.sourcePath.replace(/\.webp$/, '.png');
            const target = path.join(options.output, relative);
            fs.mkdirSync(path.dirname(target), { recursive: true });
            // Preserve the entire sprite atlas; texture animation metadata stays
            // beside the unchanged original WebP and is cataloged separately.
            const input = path.join(options.output, asset.resourcePath.slice(RESOURCE_PREFIX.length));
            const container = webpChunks(fs.readFileSync(input));
            if (container.animationFlag || container.animationHeader || container.frames.length) {
                throw new Error('Actual encoded WebP animation requires a multi-frame decoder; refusing first-frame output: ' + asset.id);
            }
            const conversion = cp.spawnSync(options.ffmpeg, ['-hide_banner', '-loglevel', 'error', '-nostdin', '-y', '-i', input,
                '-frames:v', '1', '-threads', '1', '-update', '1', target], { encoding: 'utf8', windowsHide: true });
            if (conversion.status !== 0) throw new Error('WebP conversion failed for ' + asset.id + ': ' + conversion.stderr);
            const png = fs.readFileSync(target);
            asset.decodedPng = { resourcePath: RESOURCE_PREFIX + relative, sha256: sha(png), bytes: png.length,
                width: png.readUInt32BE(16), height: png.readUInt32BE(20) };
        }
    }
    const { _bytesById, ...manifest } = catalog;
    const checksums = [];
    for (const asset of catalog.assets) {
        checksums.push(asset.sha256 + '  ' + asset.resourcePath.slice(RESOURCE_PREFIX.length));
        if (asset.decodedPng) checksums.push(asset.decodedPng.sha256 + '  ' + asset.decodedPng.resourcePath.slice(RESOURCE_PREFIX.length));
    }
    write('SHA256SUMS', Buffer.from(checksums.sort().join('\n') + '\n'));
    // Switch the reader's manifest last; callers never see a truncated catalog.
    const catalogBytes = Buffer.from(JSON.stringify(manifest, null, 2) + '\n');
    const catalogPath = path.join(options.output, 'catalog.json');
    fs.writeFileSync(catalogPath + '.tmp', catalogBytes);
    fs.renameSync(catalogPath + '.tmp', catalogPath);
    return manifest;
}
function verify(output) {
    const manifest = JSON.parse(fs.readFileSync(path.join(output, 'catalog.json'), 'utf8'));
    for (const asset of manifest.assets) {
        for (const part of [asset, asset.decodedPng].filter(Boolean)) {
            if (!part.resourcePath.startsWith(RESOURCE_PREFIX) || part.resourcePath.includes('..') || part.resourcePath.includes('\\')) throw new Error('Unsafe resource path');
            const bytes = fs.readFileSync(path.join(output, part.resourcePath.slice(RESOURCE_PREFIX.length)));
            if (bytes.length !== part.bytes || sha(bytes) !== part.sha256) throw new Error('Asset hash mismatch: ' + part.resourcePath);
        }
    }
    const ids = new Set(manifest.assets.map(x => x.id));
    for (const cosmetic of manifest.cosmetics) {
        for (const id of cosmetic.availability.assets) if (!ids.has(id)) throw new Error('Unresolved manifest dependency: ' + id);
        if (cosmetic.availability.status === 'complete' && (!cosmetic.availability.assets.length || cosmetic.availability.missing.length)) throw new Error('Invalid complete entry: ' + cosmetic.id);
    }
    return manifest.summary;
}
module.exports = { sha, normalizeResource, resourceReferences, kindFor, selectedCachePath, selectedJarPath, assetId,
    readZipSelected, indexHashes, parseArguments, buildCatalog, writeCatalog, verify };
if (require.main === module) {
    try {
        if (process.argv[2] === '--verify') {
            console.log(JSON.stringify(verify(path.resolve(process.argv[3] || path.join(__dirname, '../../src/main/resources/assets/renderhud/cosmetics'))), null, 2));
        } else {
            const options = parseArguments(process.argv.slice(2));
            const catalog = buildCatalog(options);
            const result = writeCatalog(catalog, options);
            console.log(JSON.stringify({ output: options.output, summary: result.summary,
                availableSample: result.cosmetics.filter(x => x.availability.status === 'complete').slice(0, 12).map(x => ({ id: x.id, name: x.name })),
                partial: result.cosmetics.filter(x => x.availability.status === 'partial').map(x => ({ id: x.id, name: x.name, missing: x.availability.missing })) }, null, 2));
        }
    } catch (error) {
        console.error(error.stack || error.message);
        process.exitCode = 1;
    }
}
