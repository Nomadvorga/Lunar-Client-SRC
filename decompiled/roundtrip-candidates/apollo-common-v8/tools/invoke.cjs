const p = require('./proof.cjs');
const [label, script, ...args] = process.argv.slice(2);
if (!label || !script) throw Error('invoke requires label and owned script');
const bytes = p.fs.readFileSync(script);
p.write(p.scope + '/evidence/helper-snapshots/' + p.sha(bytes) + '-' + p.path.basename(script), bytes);
const result = p.run('helper-' + label, process.execPath, [script, ...args], 'owned-evidence-helper');
console.log(JSON.stringify(result));
process.exitCode = result.exit === null ? 1 : result.exit;
