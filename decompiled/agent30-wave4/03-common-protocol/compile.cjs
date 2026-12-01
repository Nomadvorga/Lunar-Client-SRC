'use strict';
const fs = require('node:fs');
const path = require('node:path');
const cp = require('node:child_process');
const crypto = require('node:crypto');
const root = process.cwd();
const task = path.join(root, 'decompiled/agent30-wave4/03-common-protocol');
const jdk = 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot';
const selection = JSON.parse(fs.readFileSync(path.join(task, 'selection.json'), 'utf8'));
const sources = selection.entries.map(x => path.join(task, 'sources', x.owner + '.java'));
const output = path.join(task, 'build/classes');
const args = ['-J-Xmx768m', '--release', '8', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-sourcepath', path.join(task, 'evidence/empty-sourcepath'), '-classpath', path.join(root, 'lunar-original.jar'), '-d', output, ...sources];
const started = new Date().toISOString();
const r = cp.spawnSync(path.join(jdk, 'bin/javac.exe'), args, {cwd: root, encoding: 'utf8', maxBuffer: 8 * 1024 * 1024});
const stdout = r.stdout || '', stderr = r.stderr || '';
fs.writeFileSync(path.join(task, 'evidence/compile.stdout.txt'), stdout);
fs.writeFileSync(path.join(task, 'evidence/compile.stderr.txt'), stderr);
function files(d) { const out=[]; function walk(p){for(const e of fs.readdirSync(p,{withFileTypes:true})){const q=path.join(p,e.name);if(e.isDirectory())walk(q);else if(e.name.endsWith('.class'))out.push(path.relative(output,q).replaceAll(path.sep,'/'));}} walk(d); return out.sort(); }
const emitted = fs.existsSync(output) ? files(output) : [];
const expected = selection.entries.flatMap(x => x.originalClosure.map(y => {
  const marker = '/original-classes/';
  const index = y.path.indexOf(marker);
  if (index < 0) throw new Error(`Original closure path is outside the task extraction root: ${y.path}`);
  return y.path.slice(index + marker.length);
})).sort();
const receipt = {schema:'task03-javac-receipt-v1', command:'isolated selected-owner compilation', executable:path.join(jdk,'bin/javac.exe'), arguments:args, workingDirectory:root, startedUtc:started, finishedUtc:new Date().toISOString(), exitCode:r.status, signal:r.signal, sources:selection.entries.map(x=>x.source), output:'decompiled/agent30-wave4/03-common-protocol/build/classes', expectedEntries:expected, emittedEntries:emitted, stdout:{path:'decompiled/agent30-wave4/03-common-protocol/evidence/compile.stdout.txt',bytes:Buffer.byteLength(stdout),sha256:crypto.createHash('sha256').update(stdout).digest('hex')}, stderr:{path:'decompiled/agent30-wave4/03-common-protocol/evidence/compile.stderr.txt',bytes:Buffer.byteLength(stderr),sha256:crypto.createHash('sha256').update(stderr).digest('hex')}, targetOrNativeExecution:false};
fs.writeFileSync(path.join(task, 'evidence/compile.json'), JSON.stringify(receipt,null,2)+'\n');
console.log(JSON.stringify({exitCode:r.status, emitted, expected}, null, 2));
if (r.status !== 0 || JSON.stringify(emitted) !== JSON.stringify(expected)) process.exit(1);
