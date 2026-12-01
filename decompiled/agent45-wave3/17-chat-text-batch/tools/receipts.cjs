'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const task = path.resolve(__dirname, '..');
const workspace = path.resolve(task, '../../..');
const hash = data => crypto.createHash('sha256').update(data).digest('hex');
const relative = file => path.relative(task, file).replaceAll('\\', '/');
const writeJson = (file, value) => {
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(file, JSON.stringify(value, null, 2) + '\n');
};
const pin = file => ({ path: file, bytes: fs.statSync(file).size, sha256: hash(fs.readFileSync(file)) });
function run(name, executable, args, options = {}) {
  const root = path.join(task, 'commands');
  fs.mkdirSync(root, { recursive: true });
  const prefix = path.join(root, name);
  if (fs.existsSync(prefix + '.json')) throw Error('Receipt already exists: ' + name);
  const started = new Date().toISOString();
  const result = cp.spawnSync(executable, args, {
    cwd: options.cwd || task,
    env: { ...process.env, JAVA_TOOL_OPTIONS: '', JDK_JAVA_OPTIONS: '', CLASSPATH: '',
      TEMP: path.join(task, 'build/temp'), TMP: path.join(task, 'build/temp') },
    windowsHide: true,
    encoding: null,
    maxBuffer: 128 * 1024 * 1024,
    timeout: options.timeout || 120000
  });
  const stdout = result.stdout || Buffer.alloc(0);
  const stderr = result.stderr || Buffer.alloc(0);
  fs.writeFileSync(prefix + '.stdout.txt', stdout);
  fs.writeFileSync(prefix + '.stderr.txt', stderr);
  const argv = Buffer.from([executable, ...args].join('\0') + '\0', 'utf8');
  fs.writeFileSync(prefix + '.argv.nul', argv);
  const receipt = {
    name, executable, executablePin: pin(executable), argv: args,
    cwd: options.cwd || task, started, completed: new Date().toISOString(),
    exit: result.status, signal: result.signal, spawnError: result.error ? String(result.error) : null,
    environmentOverrides: { JAVA_TOOL_OPTIONS: '', JDK_JAVA_OPTIONS: '', CLASSPATH: '',
      TEMP: path.join(task, 'build/temp'), TMP: path.join(task, 'build/temp') },
    stdout: { path: relative(prefix + '.stdout.txt'), bytes: stdout.length, sha256: hash(stdout) },
    stderr: { path: relative(prefix + '.stderr.txt'), bytes: stderr.length, sha256: hash(stderr) },
    argvNul: { path: relative(prefix + '.argv.nul'), bytes: argv.length, sha256: hash(argv) },
    purpose: options.purpose || null
  };
  writeJson(prefix + '.json', receipt);
  console.log(name + ': exit=' + result.status);
  if (result.status !== 0) console.log(stderr.toString('utf8').slice(0, 900));
  return receipt;
}
module.exports = { fs, path, task, workspace, hash, relative, writeJson, pin, run };
