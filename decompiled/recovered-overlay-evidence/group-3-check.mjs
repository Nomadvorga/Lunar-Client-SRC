import fs from 'node:fs';
import crypto from 'node:crypto';
import { spawnSync } from 'node:child_process';

// Read-only check. Run from the repository root. No original class is executed.
const hash = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const coverage = JSON.parse(fs.readFileSync('fabric-mod/docs/generated/native-module-traces.json', 'utf8')).sourceCoverage;
const assigned = coverage.filter(entry => entry.status === 'PARSED_WITH_ERRORS')
    .map(entry => entry.source).sort().filter((source, index) => index % 4 === 3);
if (assigned.length !== 12) throw new Error(`Expected 12 assigned sources, got ${assigned.length}`);
const evidencePath = 'decompiled/recovered-overlay-evidence/group-3.json';
const evidence = fs.existsSync(evidencePath) ? JSON.parse(fs.readFileSync(evidencePath, 'utf8')) : null;
if (evidence && (evidence.schema !== 'source-repair-evidence-v1' || evidence.group !== 3 ||
    JSON.stringify(evidence.files.map(file => file.source)) !== JSON.stringify(assigned))) {
    throw new Error('Evidence schema, group, source ordering or assignment mismatch');
}
const files = assigned.map((source, index) => {
    const original = fs.readFileSync(`decompiled/render-complete/readable/${source}`);
    const raw = fs.readFileSync(`decompiled/render-complete/raw/${source}`);
    const recovered = fs.readFileSync(`decompiled/recovered-overlay/${source}`);
    const originalSha256 = hash(original);
    const rawSha256 = hash(raw);
    const recoveredSha256 = hash(recovered);
    const manifest = coverage.find(entry => entry.source === source);
    if (originalSha256 !== manifest.sha256) throw new Error(`Original manifest mismatch: ${source}`);
    if (evidence) {
        const entry = evidence.files[index];
        if (entry.originalSha256 !== originalSha256 || entry.recoveredSha256 !== recoveredSha256 || entry.status !== 'REPAIRED') {
            throw new Error(`Evidence hash/status mismatch: ${source}`);
        }
    }
    return { source, originalSha256, rawSha256, recoveredSha256 };
});
const parseCommand = ['decompiled/recovered-overlay-evidence/Group3Parse.java', ...assigned.map(source => `decompiled/recovered-overlay/${source}`)];
const parsed = spawnSync('java', parseCommand, { encoding: 'utf8', timeout: 120000, maxBuffer: 8 * 1024 * 1024 });
if (parsed.error) throw parsed.error;
const parseResults = parsed.stdout.trim().split(/\r?\n/).filter(Boolean).map(line => JSON.parse(line));
if (parsed.status !== 0 || parseResults.length !== 12 || parseResults.some(result => result.parseStatus !== 'PARSED' || result.errors !== 0)) {
    throw new Error(`Parse check failed: ${parsed.stderr}\n${parsed.stdout}`);
}
const owners = assigned.map(source => source.slice(0, -5).replaceAll('/', '.'));
owners.push(`${owners[0]}$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, 'com.moonsworth.lunar.client.util.Wasapi$Kernel32');
const bytecode = process.argv.includes('--parse-only') ? [] : owners.map(owner => {
    const result = spawnSync('javap', ['-c', '-p', '-s', '-classpath', 'lunar-original.jar', owner], {
        encoding: 'utf8', timeout: 30000, maxBuffer: 8 * 1024 * 1024
    });
    if (result.error) throw result.error;
    if (result.status !== 0) throw new Error(`javap failed for ${owner}: ${result.stderr}`);
    return { owner, exitCode: result.status, disassemblySha256: hash(result.stdout) };
});
const alternativeRoots = ['decompiled/original-full', 'decompiled/modern', 'decompiled/genesis', 'decompiled/cfr-lenient', 'decompiled/antiobf-test'];
const alternateSources = assigned.flatMap(source => alternativeRoots.filter(root => fs.existsSync(`${root}/${source}`)).map(root => `${root}/${source}`));
console.log(JSON.stringify({ group: 3, files, parse: { command: 'java', arguments: parseCommand, exitCode: parsed.status,
    sourceCount: parseResults.length, errorCount: parseResults.reduce((total, result) => total + result.errors, 0),
    checks: parseResults }, bytecode, alternateSources, evidenceValidated: evidence !== null }, null, 2));
