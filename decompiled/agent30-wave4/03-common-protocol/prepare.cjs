'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const root = process.cwd();
const task = path.join(root, 'decompiled/agent30-wave4/03-common-protocol');
const candidates = [
  'com/lunarclient/common/v1/ColorOrBuilder',
  'com/lunarclient/common/v1/GlobalPosOrBuilder',
  'com/lunarclient/common/v1/InboundInLauncherOrBuilder',
  'com/lunarclient/common/v1/InboundInMenusOrBuilder',
  'com/lunarclient/common/v1/InboundMinecraftRealmsOrBuilder',
  'com/lunarclient/common/v1/InboundReplayWorldOrBuilder'
];
const jar = path.join(root, 'lunar-original.jar');
const sha = p => crypto.createHash('sha256').update(fs.readFileSync(p)).digest('hex');
const rec = p => ({path: path.relative(root, p).replaceAll(path.sep, '/'), bytes: fs.statSync(p).size, sha256: sha(p)});
const mkdir = p => fs.mkdirSync(p, {recursive: true});
const sourceRoot = path.join(root, 'decompiled/render-complete/readable');
const sources = path.join(task, 'sources');
const original = path.join(task, 'original-classes');
mkdir(sources); mkdir(original); mkdir(path.join(task, 'evidence/empty-sourcepath')); mkdir(path.join(task, 'build/classes'));
const listing = cp.execFileSync('jar', ['tf', jar], {encoding: 'utf8', maxBuffer: 32 * 1024 * 1024}).split(/\r?\n/).filter(Boolean);
const entries = [];
for (const owner of candidates) {
  const closure = listing.filter(x => x === owner + '.class' || (x.startsWith(owner + '$') && x.endsWith('.class'))).sort();
  if (closure.length !== 1) throw new Error(`Expected singleton closure for ${owner}, got ${closure.length}`);
  const source = path.join(sourceRoot, owner + '.java');
  const dest = path.join(sources, owner + '.java');
  mkdir(path.dirname(dest)); fs.copyFileSync(source, dest);
  const extract = cp.spawnSync('jar', ['xf', jar, ...closure], {cwd: original, encoding: 'utf8'});
  if (extract.status !== 0) throw new Error(`jar extract failed for ${owner}: ${extract.stderr}`);
  entries.push({
    owner,
    pipeline: 'ordinary-raw-javac',
    source: rec(dest),
    readable: rec(source),
    sourceByteIdenticalToReadable: fs.readFileSync(dest).equals(fs.readFileSync(source)),
    originalClosure: closure.map(entry => rec(path.join(original, entry)))
  });
}
const currentVerifier = path.join(root, 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');
const historicalVerifier = path.join(root, 'decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java');
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const selection = {
  schema: 'task03-common-protocol-selection-v1',
  scope: ['com/lunarclient/common', 'com/lunarclient/apollo/common'],
  hypothesis: 'Unmodified readable CFR source for six singleton common/v1 OrBuilder owners; isolated javac with empty sourcepath and genuine original-JAR declarations only.',
  baseline: {path: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json', ordinary: 359, adapted: 346, union: 705},
  originalJar: rec(jar),
  compiler: {jdk, javac: rec(path.join(jdk, 'bin/javac.exe')), flags: ['-J-Xmx768m', '--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-sourcepath', 'evidence/empty-sourcepath', '-classpath', 'lunar-original.jar']},
  verifiers: {current: rec(currentVerifier), historical: rec(historicalVerifier)},
  entries,
  targetOrNativeExecution: false,
  sharedFilesModified: false
};
fs.writeFileSync(path.join(task, 'selection.json'), JSON.stringify(selection, null, 2) + '\n');
console.log(JSON.stringify({selected: entries.length, originalClasses: entries.reduce((n, x) => n + x.originalClosure.length, 0), sourceByteIdentical: entries.every(x => x.sourceByteIdenticalToReadable)}, null, 2));
