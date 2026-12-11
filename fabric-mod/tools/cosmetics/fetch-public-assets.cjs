#!/usr/bin/env node
'use strict';

// Explicit public resource fetcher. Endpoint and SHA-1 addressing are recovered
// from the original JAR's JIT resource manager, not inferred product URL names.
// This tool never sends credentials/cookies or accesses account services.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const BASE_URL = 'https://textures.lunarclientcdn.com/file/';
const ROOT = path.resolve(__dirname, '../../src/main/resources/assets/renderhud/cosmetics');
const DEFAULT_INDEX = path.join(ROOT, 'original/assets/lunar/jit_index');
const DEFAULT_RECEIPTS = path.join(__dirname, 'public-downloads.json');

function digest(bytes, algorithm) { return crypto.createHash(algorithm).update(bytes).digest('hex'); }
function parseIndex(text) {
    const rows = [];
    for (const line of text.split(/\r?\n/)) {
        const match = /^(assets\/lunar\/(?:cosmetics\/|emotes\/|particles\/|sprays\/|shaders\/cloaks\/)[A-Za-z0-9_./-]+) ([0-9a-f]{40}) (\d+) (\d+)$/.exec(line);
        if (!match) continue;
        if (match[1].split('/').some(x => !x || x === '.' || x === '..')) throw new Error('Unsafe source index path');
        rows.push({ sourcePath: match[1], sha1: match[2], expectedBytes: Number(match[3]), sourceTimestamp: Number(match[4]),
            url: BASE_URL + match[2] });
    }
    return rows;
}
function save(file, value) {
    fs.mkdirSync(path.dirname(file), { recursive: true });
    fs.writeFileSync(file + '.tmp', JSON.stringify(value, null, 2) + '\n');
    fs.renameSync(file + '.tmp', file);
}
async function download(options) {
    const indexBytes = fs.readFileSync(options.index);
    const rows = parseIndex(indexBytes.toString('utf8'));
    const sourceEvidence = 'com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class';
    const report = { schemaVersion: 1, endpoint: BASE_URL, endpointEvidence: 'lunar-original.jar!/' + sourceEvidence,
        authentication: 'none', indexSha256: digest(indexBytes, 'sha256'), requested: rows.length,
        requestedBytes: rows.reduce((sum, x) => sum + x.expectedBytes, 0), assets: [] };
    const old = fs.existsSync(options.receipts) ? JSON.parse(fs.readFileSync(options.receipts, 'utf8')) : null;
    const prior = new Map((old?.assets || []).filter(x => x.status === 200).map(x => [x.sourcePath, x]));
    const byHash = new Map();
    let cursor = 0, finished = 0;
    async function get(row) {
        const file = path.join(options.output, row.sourcePath);
        if (fs.existsSync(file)) {
            const bytes = fs.readFileSync(file);
            if (bytes.length === row.expectedBytes && digest(bytes, 'sha1') === row.sha1) {
                const previous = prior.get(row.sourcePath);
                return { ...row, status: previous ? 200 : 'local-index-match', sha256: digest(bytes, 'sha256'), bytes: bytes.length,
                    ...(previous ? { contentType: previous.contentType, fetchedAt: previous.fetchedAt } : {}) };
            }
        }
        let request = byHash.get(row.sha1);
        if (!request) {
            request = (async () => {
                let error;
                for (let attempt = 0; attempt < 3; attempt++) {
                    try {
                        const response = await fetch(row.url, { redirect: 'error', credentials: 'omit',
                            signal: AbortSignal.timeout(30000), headers: { 'Accept': '*/*' } });
                        if (!response.ok) {
                            await response.body?.cancel();
                            return { status: response.status, error: 'HTTP ' + response.status };
                        }
                        const bytes = Buffer.from(await response.arrayBuffer());
                        if (bytes.length !== row.expectedBytes || digest(bytes, 'sha1') !== row.sha1) {
                            return { status: 'integrity-error', error: 'Response does not match indexed SHA-1/length', bytes: bytes.length };
                        }
                        return { status: 200, data: bytes, sha256: digest(bytes, 'sha256'), bytes: bytes.length,
                            contentType: response.headers.get('content-type'), fetchedAt: new Date().toISOString() };
                    } catch (failure) { error = failure.message; }
                }
                return { status: 'network-error', error };
            })();
            byHash.set(row.sha1, request);
        }
        const result = await request;
        if (result.status === 200) {
            fs.mkdirSync(path.dirname(file), { recursive: true });
            fs.writeFileSync(file + '.download', result.data);
            fs.renameSync(file + '.download', file);
        }
        const { data, ...receipt } = result;
        return { ...row, ...receipt };
    }
    console.log('Public first-party index: ' + rows.length + ' asset paths, ' + report.requestedBytes + ' bytes; concurrency ' + options.concurrency);
    await Promise.all(Array.from({ length: options.concurrency }, async () => {
        while (cursor < rows.length) {
            const row = rows[cursor++];
            const receipt = await get(row);
            report.assets.push(receipt);
            finished++;
            if (receipt.status !== 200 && receipt.status !== 'local-index-match') console.log(row.sourcePath + ': ' + receipt.status);
            if (finished % 500 === 0) {
                console.log('Finished ' + finished + '/' + rows.length);
                save(options.receipts, report);
            }
        }
    }));
    report.assets.sort((a, b) => a.sourcePath.localeCompare(b.sourcePath, 'en'));
    report.summary = report.assets.reduce((counts, x) => (counts[x.status] = (counts[x.status] || 0) + 1, counts), {});
    save(options.receipts, report);
    console.log(JSON.stringify({ requested: report.requested, requestedBytes: report.requestedBytes, summary: report.summary }, null, 2));
    return report;
}
module.exports = { parseIndex, download };
if (require.main === module) {
    const options = { index: DEFAULT_INDEX, output: path.join(ROOT, 'original'), receipts: DEFAULT_RECEIPTS, concurrency: 12 };
    for (let i = 2; i < process.argv.length; i++) {
        const key = { '--index': 'index', '--output': 'output', '--receipts': 'receipts', '--concurrency': 'concurrency' }[process.argv[i]];
        if (!key || !process.argv[i + 1]) throw new Error('Unknown argument: ' + process.argv[i]);
        options[key] = key === 'concurrency' ? Number(process.argv[++i]) : path.resolve(process.argv[++i]);
    }
    if (!Number.isInteger(options.concurrency) || options.concurrency < 1 || options.concurrency > 16) throw new Error('Concurrency must be 1..16');
    download(options).catch(error => { console.error(error.stack); process.exitCode = 1; });
}
