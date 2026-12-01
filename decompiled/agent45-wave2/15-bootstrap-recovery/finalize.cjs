const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');

const owned = __dirname;
const root = path.resolve(owned, '../../..');
const relative = file => path.relative(root, file).replaceAll('\\', '/');
const sha = file => crypto.createHash('sha256').update(fs.readFileSync(file)).digest('hex');
const json = file => JSON.parse(fs.readFileSync(file, 'utf8').replace(/^\uFEFF/, ''));
const local = file => path.join(owned, file);
const checks = [];
function check(name, value) {
  checks.push({name, passed: !!value});
  if (!value) throw new Error('Final verification failed: ' + name);
}
function filesUnder(directory) {
  return fs.readdirSync(directory, {withFileTypes: true}).flatMap(entry => {
    const full = path.join(directory, entry.name);
    return entry.isDirectory() ? filesUnder(full) : [full];
  });
}

const pins = json(local('evidence/input-pins.json'));
const admission = json(local('evidence/admission-membership.json'));
const receipt = json(local('attempt-01-navigation/compile-receipt.json'));
const scan = json(local('evidence/repository-archive-scan.json'));
const summary = json(local('evidence/scan-summary.json'));
const selection = json(local('selection.json'));
const result = json(local('result.json'));
const repins = [...pins, ...admission.input_pins].map(pin => ({
  path: pin.path,
  expected_sha256: pin.sha256,
  current_sha256: sha(path.join(root, pin.path))
}));
check('All orientation and admission inputs retain pinned bytes', repins.every(pin => pin.expected_sha256 === pin.current_sha256));
check('Admission union is 663 with no duplicate or selected identity', admission.admitted_unique_entries === 663 && admission.duplicate_entries.length === 0 && !admission.selected_admitted);
check('Source origin and fork retain identical bytes', fs.readFileSync(path.join(root, receipt.source_origin)).equals(fs.readFileSync(path.join(root, receipt.compiler_input))));
check('Compiler input hash agrees with receipt and selection', sha(path.join(root, receipt.compiler_input)) === receipt.compiler_input_sha256 && receipt.compiler_input_sha256 === selection.source_sha256);
check('Compiler exited 1 and version query exited 0', receipt.compile_exit === 1 && receipt.compiler_version_exit === 0);
check('Compiler version is javac 21.0.11', fs.readFileSync(local('attempt-01-navigation/javac-version-stdout.log'), 'utf8').trim() === 'javac 21.0.11');
const diagnostic = fs.readFileSync(local('attempt-01-navigation/compile-stderr.log'), 'utf8');
check('Exact recorded Object to In compiler failure', diagnostic.includes(':44: error: incompatible types: Object cannot be converted to In'));
check('One error and five warnings retained', (diagnostic.match(/error:/g) || []).length === 1 && (diagnostic.match(/warning:/g) || []).length === 5);
check('No target class emitted', receipt.emitted_classes.length === 0 && filesUnder(local('attempt-01-navigation/classes')).length === 0);
check('Both lookup paths are empty and isolation flags present', filesUnder(local('attempt-01-navigation/empty-lookup')).length === 0 && ['-proc:none','-implicit:none','-sourcepath','-classpath'].every(flag => receipt.commands.find(command => command.label === 'compile').arguments.includes(flag)));
check('Scan covers recorded paths and errors', scan.length === 2464 && scan.filter(row => row.error !== null).length === 88 && summary.scanned_archives === scan.length);
check('Readable scanned archives have no selected or Genesis base class entries', scan.filter(row => row.error === null).every(row => row.selected_owner_closure_entries.length === 0 && row.genesis_class_entries.length === 0));
const original = scan.find(row => row.path === 'lunar-original.jar');
check('Main original JAR hash unchanged', original.sha256 === sha(path.join(root, 'lunar-original.jar')));
check('No proof or runtime connection promoted', result.new_recovered_identities === 0 && result.new_original_bytecode_proof === false && result.launcher_to_runtime_coordinator_connection_proven === false && result.strict_comparison.status === 'NOT_RUN');
check('Failed membership reader evidence retained', ['01','02'].every(n => fs.existsSync(local('evidence/audit-admissions-attempt'+n+'.cjs')) && json(local('evidence/admission-audit-attempt'+n+'-failure.json')).exit_code === 1));
check('Report explicitly states no new proof', fs.readFileSync(local('REPORT.md'),'utf8').includes('No new recovery or original-bytecode proof was obtained.'));

const nativeCompiler = receipt.commands[0].executable;
const verification = {
  schema: 'task15-final-verification-v1',
  status: 'PASS_FOR_RECORDED_BLOCKED_RESULT',
  checks,
  repinned_inputs: repins,
  compiler_executable_sha256: sha(nativeCompiler),
  evidence_only_no_target_execution: true,
  qualification: 'Confirms integrity and internal consistency of the blocked result, not source recovery or original-bytecode equality. Other workers may add or remove build artifacts after the saved archive scan.'
};
fs.writeFileSync(local('evidence/final-verification.json'), JSON.stringify(verification, null, 2) + '\n');
if (!result.commands.some(command => command.command === 'node decompiled/agent45-wave2/15-bootstrap-recovery/finalize.cjs')) {
  result.commands.push({command:'node decompiled/agent45-wave2/15-bootstrap-recovery/finalize.cjs',exit:0,result:'Repinned inputs and verified blocked-result integrity; no target or oracle executed'});
}
result.changed_files = [...new Set([...filesUnder(owned).map(relative), relative(local('inventory.json'))])].sort();
fs.writeFileSync(local('result.json'), JSON.stringify(result, null, 2) + '\n');
const inventory = {
  schema: 'task15-owned-file-inventory-v1',
  scope: relative(owned),
  excludes_self: true,
  files: filesUnder(owned).filter(file => file !== local('inventory.json')).sort().map(file => ({path:relative(file),bytes:fs.statSync(file).size,sha256:sha(file)}))
};
fs.writeFileSync(local('inventory.json'), JSON.stringify(inventory, null, 2) + '\n');
check('Final inventory readback matches every owned payload', json(local('inventory.json')).files.every(file => sha(path.join(root,file.path)) === file.sha256));
const finalResult = json(local('result.json'));
check('Exact changed-file list covers owned files', JSON.stringify([...filesUnder(owned).map(relative)].sort()) === JSON.stringify(finalResult.changed_files));
console.log(JSON.stringify({status:verification.status,integrity_checks:checks.length,owned_files:finalResult.changed_files.length,recovered_identities:0,compiler_exit:receipt.compile_exit,strict:'NOT_RUN',launcher_to_runtime_coordinator_connection_proven:false}));
