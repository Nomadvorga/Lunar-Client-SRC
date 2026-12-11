'use strict';
const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const importer = require('./import-cosmetics.cjs');
const publicFetcher = require('./fetch-public-assets.cjs');

test('resource references reject traversal and find conditional model keys', () => {
    assert.equal(importer.normalizeResource('lunar:cosmetics/models/thing.geo.json'), 'lunar:cosmetics/models/thing.geo.json');
    for (const bad of ['lunar:../private', 'lunar:/absolute', 'lunar:a//b', 'lunar:a\\b', 'http://host/a', 'lunar:a/./b']) {
        assert.equal(importer.normalizeResource(bad), null, bad);
    }
    const refs = importer.resourceReferences({
        model: { 'lunar:cosmetics/a.geo.json': '!q.is_slim_model', 'lunar:cosmetics/b.geo.json': 'q.is_slim_model' },
        texture: 'lunar:cosmetics/a.webp', animation: 'lunar:cosmetics/a.anim.json', anim: 'idle',
    });
    assert.deepEqual([...refs].sort(), ['lunar:cosmetics/a.anim.json', 'lunar:cosmetics/a.geo.json', 'lunar:cosmetics/a.webp', 'lunar:cosmetics/b.geo.json']);
});

test('selected sources are public asset paths and distinguish icons', () => {
    for (const selected of ['assets/lunar/cosmetics.json', 'assets/lunar/cosmetics/models/a.geo.json',
        'assets/lunar/emotes/models/a.bobj', 'assets/lunar/particles/configuration.json',
        'assets/lunar-jit/cosmetics/cloaks/a.webp']) assert.ok(importer.selectedCachePath(selected), selected);
    for (const excluded of ['accounts.json', 'db/profiles.db', 'logs/game.log', 'settings/accounts.json',
        'assets/lunar/misc/promotional.webp']) assert.equal(importer.selectedCachePath(excluded), false, excluded);
    assert.equal(importer.kindFor('lunar:icons/cosmetics/shoes-40x40.png'), 'icon');
    assert.equal(importer.kindFor('lunar-jit:cosmetics/models/a.webp'), 'texture');
    assert.equal(importer.kindFor('lunar-jit:cosmetics/models/a.geo.json'), 'geometry');
    assert.equal(importer.kindFor('lunar-jit:cosmetics/models/a.anim.json'), 'animation');
});

test('public downloader selects only concrete safe source-indexed asset paths', () => {
    const sha = 'a'.repeat(40);
    const selected = publicFetcher.parseIndex([
        `assets/lunar/cosmetics/models/a.geo.json ${sha} 123 456`,
        `assets/lunar/particles/textures/a.webp ${sha} 80 456`,
        `assets/lunar/misc/advertisement.webp ${sha} 4 456`,
        `accounts.json ${sha} 4 456`,
        `assets/lunar/cosmetics/missing.webp nope 4 456`,
    ].join('\n'));
    assert.equal(selected.length, 2);
    assert.equal(selected[0].url, 'https://textures.lunarclientcdn.com/file/' + sha);
    assert.equal(selected[0].expectedBytes, 123);
    assert.throws(() => publicFetcher.parseIndex(`assets/lunar/cosmetics/../private ${sha} 4 456`), /Unsafe source index path/);
});

test('fixture import resolves actual dependencies, variants and optional frame metadata', () => {
    const fixtureParent = path.resolve(__dirname, '../../build/cosmetics-import-test');
    fs.mkdirSync(fixtureParent, { recursive: true });
    const root = fs.mkdtempSync(path.join(fixtureParent, 'fixture-'));
    const output = path.join(root, 'output');
    function put(rel, data) {
        const file = path.join(root, rel);
        fs.mkdirSync(path.dirname(file), { recursive: true });
        fs.writeFileSync(file, typeof data === 'string' ? data : JSON.stringify(data));
    }
    const resources = [
        { id: 1, name: 'Local model', category: 'hat', resource: 'lunar:cosmetics/a.gek.json', slots: ['head'] },
        { id: 2, name: 'Partial model', category: 'hat', resource: 'lunar:cosmetics/partial.gek.json', slots: ['head'] },
        { id: 3, name: 'Uncached model', category: 'shoes', resource: 'lunar:cosmetics/missing.gek.json', slots: ['feet'] },
    ];
    put('textures/assets/lunar/cosmetics.json', resources);
    put('jit/assets/lunar-jit/cosmetics/a.gek.json', {
        model: { 'lunar:cosmetics/a.geo.json': '1', 'lunar:cosmetics/slim.geo.json': 'q.is_slim_model' },
        texture: 'lunar:cosmetics/a.webp', animation: 'lunar:cosmetics/a.anim.json',
    });
    put('jit/assets/lunar-jit/cosmetics/a.geo.json', { bones: [] });
    put('jit/assets/lunar-jit/cosmetics/slim.geo.json', { bones: [] });
    put('jit/assets/lunar-jit/cosmetics/a.webp', 'fixture texture bytes');
    put('jit/assets/lunar-jit/cosmetics/a.webp.mcmeta', { animation: { frametime: 4, width: 2, height: 2 } });
    put('jit/assets/lunar-jit/cosmetics/a.anim.json', { animations: {} });
    put('jit/assets/lunar-jit/cosmetics/partial.gek.json', { model: 'lunar:cosmetics/not-downloaded.geo.json' });
    put('textures/settings/accounts.json', { secret: 'not read by importer' });
    const options = { lunarRoot: root, jar: path.join(root, 'absent.jar'), output, ffmpeg: null };
    const catalog = importer.buildCatalog(options);
    assert.deepEqual(catalog.cosmetics.map(x => x.availability.status), ['complete', 'partial', 'metadata-only']);
    assert.equal(catalog.cosmetics[0].availability.assets.length, 6);
    assert.ok(catalog.cosmetics[0].availability.assets.includes('lunar-jit:cosmetics/slim.geo.json'));
    assert.ok(catalog.cosmetics[0].availability.assets.includes('lunar-jit:cosmetics/a.webp.mcmeta'));
    assert.deepEqual(catalog.cosmetics[1].availability.missing, ['lunar:cosmetics/not-downloaded.geo.json']);
    assert.ok(catalog.assets.every(x => !x.sourcePath.includes('accounts')));
    assert.ok(catalog.assets.every(x => x.sha256.length === 64));
    importer.writeCatalog(catalog, options);
    assert.equal(importer.verify(output).complete, 1);
    const before = fs.readFileSync(path.join(output, 'catalog.json'));
    importer.writeCatalog(importer.buildCatalog(options), options);
    assert.deepEqual(fs.readFileSync(path.join(output, 'catalog.json')), before, 'identical input produces byte-identical catalog');
    fs.appendFileSync(path.join(output, 'original/assets/lunar-jit/cosmetics/a.webp'), 'modified');
    assert.throws(() => importer.verify(output), /Asset hash mismatch/);
});

test('public receipt overlay imports verified bytes and rejects tampering', () => {
    const fixtureParent = path.resolve(__dirname, '../../build/cosmetics-import-test');
    fs.mkdirSync(fixtureParent, { recursive: true });
    const root = fs.mkdtempSync(path.join(fixtureParent, 'public-'));
    const output = path.join(root, 'output');
    const base = path.join(root, 'textures/assets/lunar');
    fs.mkdirSync(base, { recursive: true });
    fs.writeFileSync(path.join(base, 'cosmetics.json'), JSON.stringify([
        { id: 7, name: 'Public texture', category: 'cloak', resource: 'lunar:cosmetics/cloaks/public.webp', slots: ['cloak'] },
    ]));
    const sourcePath = 'assets/lunar/cosmetics/cloaks/public.webp';
    const target = path.join(output, 'original', sourcePath);
    fs.mkdirSync(path.dirname(target), { recursive: true });
    const bytes = Buffer.from('fixture public image payload');
    fs.writeFileSync(target, bytes);
    const receipts = path.join(root, 'receipts.json');
    fs.writeFileSync(receipts, JSON.stringify({ endpoint: 'https://textures.lunarclientcdn.com/file/',
        endpointEvidence: 'fixture.class', indexSha256: 'a'.repeat(64), assets: [
            { sourcePath, status: 200, expectedBytes: bytes.length, sha1: importer.sha(bytes, 'sha1'),
                sha256: importer.sha(bytes), url: 'https://textures.lunarclientcdn.com/file/' + importer.sha(bytes, 'sha1'),
                fetchedAt: '2026-12-10T00:00:00Z', contentType: 'image/webp' },
        ] }));
    const options = { lunarRoot: root, output, jar: path.join(root, 'absent.jar'), publicReceipts: receipts };
    const catalog = importer.buildCatalog(options);
    assert.equal(catalog.cosmetics[0].availability.status, 'complete');
    const asset = catalog.assets.find(x => x.id.endsWith('public.webp'));
    assert.equal(asset.sourceId, 'lunar-public-cdn');
    assert.equal(asset.httpStatus, 200);
    assert.equal(asset.indexIntegrity, 'match');
    fs.appendFileSync(target, 'modified');
    assert.throws(() => importer.buildCatalog(options), /Public download hash mismatch/);
});
