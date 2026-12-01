// Read saved javap/strict data only. Never executes target bytecode or candidate classes.
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const own = __dirname;
const root = path.resolve(own, '../../..');
const out = path.join(own, 'analysis');
if (fs.existsSync(out)) throw new Error('Preserve existing analysis');
fs.mkdirSync(out);
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
const read = p => fs.readFileSync(path.join(own, p), 'utf8').replaceAll('\r\n', '\n');
const json = (p, v) => fs.writeFileSync(path.join(out, p), JSON.stringify(v, null, 2) + '\n', { flag: 'wx' });
function methods(file) {
  const t = read(file);
  const heads = [...t.matchAll(/^  (?:public|protected|private) .*\);\n    descriptor: (.+)$/gm)];
  return heads.map((h, i) => {
    const text = t.slice(h.index, heads[i + 1]?.index ?? t.length);
    return { declaration: h[0].split('\n')[0].trim(), descriptor: h[1], javapFile: file,
      javapStartLine: t.slice(0, h.index).split('\n').length,
      instructions: [...text.matchAll(/^\s+(\d+): (.+)$/gm)].map(m => ({ offset: Number(m[1]), instruction: m[2] })) };
  });
}
const baseMethods = methods('attempt03/javap-base.stdout.txt');
const rendererMethods = methods('attempt03/javap-renderer.stdout.txt');
function one(rows, name, desc) {
  const ms = rows.filter(m => m.declaration.includes(name + '(') && m.descriptor === desc);
  if (ms.length !== 1) throw new Error('Method not unique: ' + name + desc);
  return ms[0];
}
const widthName = 'HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR';
const width = one(rendererMethods, widthName, '(Ljava/lang/String;)F');
const baseWidth = one(baseMethods, widthName, '(Ljava/lang/String;)F');
const atlas = baseMethods.find(m => m.declaration.startsWith('protected java.awt.image.BufferedImage '));
if (!atlas) throw new Error('Atlas method absent');
const init = one(baseMethods, 'RCIHRICHIRHCOOIRICRHORCRCCCCHR', '()Z');
const rinit = one(rendererMethods, 'RCIHRICHIRHCOOIRICRHORCRCCCCHR', '()Z');
const constructor = baseMethods.find(m => m.declaration.includes('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(') && m.descriptor.endsWith(';F)V'));
const height = one(baseMethods, 'getHeight', '()I');
const checks = [];
function check(m, offset, expected) {
  const actual = m.instructions.find(x => x.offset === offset)?.instruction;
  if (!actual || !actual.includes(expected)) throw new Error(`Instruction mismatch: ${m.declaration} @${offset}: ${actual} != ${expected}`);
  checks.push({ method: m.declaration, descriptor: m.descriptor, offset, expected, actual, passed: true });
}
check(constructor, 11, 'sipush        256');
check(constructor, 27, 'ROCHHRHICIRHCHCHCIHCHOHRCOCCCI:I');
check(atlas, 194, 'java/awt/FontMetrics.getStringBounds:');
check(atlas, 203, 'java/awt/geom/Rectangle2D.getBounds:');
check(atlas, 209, 'bipush        8');
check(atlas, 212, '.width:I');
check(atlas, 312, 'aastore');
check(width, 1, 'ifnonnull');
check(width, 45, 'sipush        167');
check(width, 58, 'String 0123456789abcdefklmnor');
check(width, 60, 'iload         8');
check(width, 62, 'java/lang/String.indexOf:(I)I');
check(width, 163, 'iinc          7, 1');
check(width, 189, 'ifnull        208');
check(width, 195, '.width:I');
check(width, 198, 'bipush        8');
check(width, 202, 'ROCHHRHICIRHCHCHCIHCHOHRCOCCCI:I');
check(width, 217, 'fdiv');
check(init, 160, 'ICHCCOHORRORCHORHIOCIIOIIOCOOR:Ljava/awt/Font;');
check(init, 175, 'bridge$deleteTexture:');
check(init, 201, 'ZZ[L');
check(rinit, 4, 'ifnull        9');
check(rinit, 10, '.RCIHRICHIRHCOOIRICRHORCRCCCCHR:()Z');
check(rinit, 19, 'OCIOHCCRRICOHCOOOCHRIORRRHRORR:()V');
if (width.instructions.some(x => /(?:invoke\w+).*RCIHRICHIRHCOOIRICRHORCRCCCCHR/.test(x.instruction))) throw new Error('Unexpected lazy init');
if ('0123456789abcdefklmnor'.indexOf('\u00a7') !== -1) throw new Error('Unexpected literal');
const strict = JSON.parse(read('experiments/leaf-evidence/strict.json'));
const expectedFacts = ['class/InnerClasses', 'class/NestHost', 'method/["<init>","()V"]/RuntimeInvisibleAnnotations'];
const diffs = strict.results[0].differences;
if (strict.selected !== 1 || strict.mismatched !== 1 || strict.unresolved !== 0 || diffs.length !== 3 || diffs.some((d, i) => d.fact !== expectedFacts[i])) throw new Error('Unexpected strict outcome');
const pins = [...JSON.parse(read('attempt03/input-pins.json')), ...JSON.parse(read('experiments/leaf-evidence/input-pins.json'))];
const protectedChecks = [];
for (const p of pins) {
  const b = fs.readFileSync(path.join(root, p.path));
  const actual = hash(b);
  if (actual !== p.sha256 || b.length !== p.bytes) throw new Error('Input changed: ' + p.path);
  protectedChecks.push({ path: p.path, bytes: b.length, sha256: actual, unchanged: true });
}
json('selected-methods.json', [constructor, init, atlas, baseWidth, height, rinit, width]);
json('instruction-checks.json', checks);
json('protected-input-readback.json', protectedChecks);
json('strict-summary.json', { policy: strict.policy, selected: strict.selected, matched: strict.matched, mismatched: strict.mismatched, unresolved: strict.unresolved, errors: strict.errors, originalOnly: strict.original_only_count, differences: diffs,
  qualification: 'Exact emitted binary identity and all compared member/Code facts match; three class/constructor metadata facts differ. Partial dependency probe, no complete source owner recovered and no admission.' });
json('flow.json', {
  status: 'STATIC_GLYPH_WIDTH_DEPENDENCY_RESOLVED',
  confidence: 'HIGH_FOR_SELECTED_ORIGINAL_BYTECODE_ONLY',
  baseOwner: 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',
  rendererOwner: 'com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',
  resolved: [
    { id: 'glyph-metrics-producer', method: atlas.declaration, descriptor: atlas.descriptor, offsets: [194, 203, 206, 209, 211, 212, 312], source: 'source-snapshots/base', sourceLines: [108, 134], fact: 'Atlas stores getStringBounds(String.valueOf(char), Graphics2D).getBounds().width + 8, then publishes the metric object to the array.' },
    { id: 'width-consumer', method: width.declaration, descriptor: width.descriptor, offsets: [8, 9, 169, 189, 195, 198, 200, 202, 205, 206, 214, 215, 216, 217], source: 'source-snapshots/renderer', sourceLines: [339, 375], fact: 'Renderer measures existing non-null entries as integer sum(width - 8 + spacing), then converts total to float and divides by 2. No lazy loader or texture-ready flag is read in this method.' },
    { id: 'format-index-preservation', method: width.declaration, descriptor: width.descriptor, offsets: [38, 41, 43, 45, 48, 58, 60, 62, 71, 74, 77, 80, 163, 166, 208], source: 'source-snapshots/renderer', sourceLines: [351, 369], fact: 'The char tested as section sign is passed unchanged to indexOf. Result is -1; the less-than-16 branch always clears both style flags. Bold/italic array-selection branches cannot execute in this method. Section sign and the next UTF-16 position are skipped, including a trailing section sign without another charAt.' },
    { id: 'initialization-boundary', method: init.declaration, descriptor: init.descriptor, offsets: [1, 4, 160, 175, 201], source: 'source-snapshots/base', sourceLines: [56, 82], fact: 'Font is assigned before delete/upload and atlas construction. Non-null font causes an immediate true return. Width method does not request loading: on a freshly constructed renderer with no intervening mutation/loading, entries remain null and supported chars contribute zero.' }
  ],
  sourceSnapshotMap: {
    'source-snapshots/base': 'attempt03/source-snapshots/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java',
    'source-snapshots/renderer': 'attempt03/source-snapshots/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java'
  },
  guideDelta: 'RESOURCE-LOADING.md covers loading/fallback/atlas upload but does not specify padded width storage, integer accumulation and half scaling, null-entry preinitialization behavior, or the original format-index operand. No asset/registration inventory repeated.',
  unknowns: ['Runtime activation and caller initialization ordering', 'Actual AWT/font-platform glyph measurements', 'Concurrent publication and exceptional texture-load outcomes', 'Full font-owner compilation and unchanged strict success'],
  targetExecutions: 0
});
json('validation.json', { status: 'PASS', instructionChecks: checks.length, protectedInputChecks: protectedChecks.length, strictDifferenceFacts: expectedFacts, targetExecutions: 0 });
console.log(JSON.stringify({ status: 'PASS', instructionChecks: checks.length, protectedInputChecks: protectedChecks.length, staticFlowsResolved: 1, strictMatches: 0, recoveredOwners: 0 }));
