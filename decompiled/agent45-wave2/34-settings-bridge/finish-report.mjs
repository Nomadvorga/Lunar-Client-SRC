import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import { fileURLToPath } from 'node:url';

const out = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(out, '../../..');
const relativeOut = path.relative(root, out).replaceAll('\\', '/');
const evidence = JSON.parse(fs.readFileSync(path.join(out, 'index-evidence.json'), 'utf8'));
const original = JSON.parse(fs.readFileSync(path.join(out, 'original-bytecode-evidence.json'), 'utf8'));
const id = evidence.identities;
const sha = bytes => crypto.createHash('sha256').update(bytes).digest('hex');
const read = name => fs.readFileSync(path.join(out, name), 'utf8');
const source = owner => `decompiled/render-complete/readable/${owner}.java`;
const lambdaDescriptor = `(L${id.parent};)L${id.parent};`;
const dispatchDescriptor = `(L${id.route};)V`;
const getterDescriptor = `()L${id.bridge};`;

const checks = [];
const check = (name, passed) => checks.push({ name, passed: !!passed });
check('five_complete_index_hashes_match_existing_report', evidence.index_hash_checks.length === 5 && evidence.index_hash_checks.every(x => x.match));
check('main_jar_hash_matches_index_input', original.jar.matches_index_report);
check('all_seven_javap_commands_exit_zero', original.commands.length === 7 && original.commands.every(x => x.exit_code === 0));
for (const entry of original.original_entries) {
  const indexed = evidence.classes.find(x => x.entry === entry.entry);
  check(`original_class_hash:${entry.entry}`, !!indexed && indexed.sha256 === entry.sha256);
}
for (const cmd of original.commands) check(`saved_disassembly_hash:${cmd.output}`, sha(fs.readFileSync(path.join(out, cmd.output))) === cmd.sha256);
const routeText = read('main-menu-route.javap.txt');
const holderText = read('bridge-holder.javap.txt');
const screenText = read('options-screen-interface.javap.txt');
const dispatcherText = read('screen-dispatcher.javap.txt');
check('settings_lambda_original_descriptor_and_factory_offset', routeText.includes(`descriptor: ${lambdaDescriptor}`) && routeText.includes('4: invokeinterface #46,  2') && routeText.includes(`CRRRHIIOROHIIOHRHHHRHOHIHCROHC:${id.factoryDescriptor}`));
check('settings_clinit_bootstrap3_and_false_argument', routeText.includes('64: invokedynamic #52,  0') && routeText.includes('69: iconst_0') && routeText.includes('73: putstatic     #24'));
check('setter_original_store_then_enable_offsets', holderText.includes('17: putstatic     #38') && holderText.includes('41: invokeinterface #63,  1'));
check('optional_marker_original_offsets', screenText.includes('0: ldc           #1') && screenText.includes('2: invokestatic  #6') && screenText.includes('5: areturn'));
check('dispatcher_null_argument_original_offset', dispatcherText.includes('7: aconst_null') && dispatcherText.includes('8: invokeinterface #374,  2') && dispatcherText.includes('16: invokeinterface #358,  2'));
check('dispatcher_bootstrap57_names_exact_synthetic_helper', dispatcherText.includes('57: #497 REF_invokeStatic java/lang/invoke/LambdaMetafactory.metafactory:') && dispatcherText.includes(`#478 REF_invokeStatic ${id.dispatcher}.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:${dispatchDescriptor}`));
check('no_main_jar_implementation_or_setter_caller', evidence.measurements.bridge_descendants === 0 && evidence.measurements.screen_descendants === 0 && evidence.measurements.exact_setter_invocations === 0 && evidence.measurements.exact_factory_code_providers === 0);
if (checks.some(x => !x.passed)) throw new Error(JSON.stringify(checks.filter(x => !x.passed)));
fs.writeFileSync(path.join(out, 'validation.json'), JSON.stringify({ static_only: true, checks_passed: checks.length, checks_failed: 0, checks }, null, 2) + '\n');

const findings = [
  {
    id: 'settings-function-provider', status: 'PROVEN_STATIC_LINKAGE', owner: id.route,
    method: '<clinit>', descriptor: '()V',
    offsets: [57, 61, 63, 64, 69, 70, 73], bootstrap_index: 3,
    target: { owner: id.route, name: 'lambda$static$3', descriptor: lambdaDescriptor },
    facts: ['SETTINGS ordinal 3', 'invokedynamic at 64 uses bootstrap 3', 'requiresAuthentication argument is iconst_0 at 69', 'SETTINGS field stored at 73'],
    evidence: ['main-menu-route.javap.txt:458-465', 'main-menu-route.javap.txt:520-524', 'index-evidence.json'],
    source: { path: source(id.route), lines: [19, 24, 25, 27, 28, 29] }, confidence: 'HIGH',
  },
  {
    id: 'exact-factory-call', status: 'PROVEN_INTERFACE_DISPATCH_BOUNDARY', owner: id.route,
    method: 'lambda$static$3', descriptor: lambdaDescriptor,
    instructions: [
      { offset: 0, opcode: 'invokestatic', owner: id.holder, name: 'HIROCRRRRIOROOOCOHRIHICHCIRRIC', descriptor: getterDescriptor },
      { offset: 3, opcode: 'aload_0' },
      { offset: 4, opcode: 'invokeinterface', owner: id.bridge, name: id.factoryName, descriptor: id.factoryDescriptor },
      { offset: 9, opcode: 'areturn' },
    ],
    concrete_provider: null,
    evidence: ['main-menu-route.javap.txt:344-354', 'bridge-interface.javap.txt:487-489', 'methods.csv:140732', 'references.csv:619285'],
    source: { path: source(id.bridge), lines: [138] }, confidence: 'HIGH',
  },
  {
    id: 'setter-and-storage', status: 'PROVEN_BODY_CALLER_UNRESOLVED', owner: id.holder,
    method: id.setterName, descriptor: id.setterDescriptor,
    offsets: { read_existing_field: 0, branch_if_null: 3, load_parameter: 16, store_parameter: 17, get_parameter_class: 24, get_class_name: 27, print: 35, read_field_for_enable: 38, invoke_enable: 41, return: 46 },
    field: { owner: id.holder, name: id.field, descriptor: `L${id.bridge};` },
    supplied_value: 'Unresolved incoming setter parameter; no invocation or supplying allocation in indexed main-JAR Code',
    evidence: ['bridge-holder.javap.txt:497-526', 'references.csv:495602', 'index-evidence.json'],
    source: { path: source(id.holder), lines: [69, 70, 71, 73, 74, 75, 76, 107, 108] }, confidence: 'HIGH',
  },
  {
    id: 'getter', status: 'PROVEN_STORED_REFERENCE_RETURN', owner: id.holder,
    method: 'HIROCRRRRIOROOOCOHRIHICHCIRRIC', descriptor: getterDescriptor,
    instructions: [{ offset: 0, opcode: 'getstatic', name: id.field, descriptor: `L${id.bridge};` }, { offset: 3, opcode: 'areturn' }],
    evidence: ['bridge-holder.javap.txt:620-628'], confidence: 'HIGH',
  },
  {
    id: 'null-parent-display-flow', status: 'PROVEN_STATIC_ARGUMENT_FLOW', owner: id.dispatcher,
    method: 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO', descriptor: dispatchDescriptor,
    offsets: { get_init_screen: 4, null_parent: 7, function_apply: 8, cast_parent_screen: 13, bridge_display_screen: 16 },
    queueing_method: { name: 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', descriptor: dispatchDescriptor, runnable_offset: 73, queue_add_offset: 78, bootstrap_index: 57 },
    evidence: ['screen-dispatcher.javap.txt:1575-1631', 'screen-dispatcher.javap.txt:2185-2199', 'screen-dispatcher.javap.txt:3150-3154'],
    source: { path: source(id.dispatcher), lines: [76, 77, 78, 86, 87, 88] }, confidence: 'HIGH',
  },
  {
    id: 'options-marker', status: 'PROVEN_DEFAULT_MARKER_ONLY', owner: id.screen,
    method: 'IOCCCCHCCRCROCHROIRCHCHHHRIOHC', descriptor: '()Ljava/util/Optional;',
    generic_signature: '()Ljava/util/Optional<Ljava/lang/String;>;',
    instructions: [{ offset: 0, opcode: 'ldc', value: 'Options' }, { offset: 2, opcode: 'invokestatic', owner: 'java/util/Optional', name: 'of', descriptor: '(Ljava/lang/Object;)Ljava/util/Optional;' }, { offset: 5, opcode: 'areturn' }],
    proves_concrete_screen: false,
    evidence: ['options-screen-interface.javap.txt:33-43'],
    source: { path: source(id.screen), lines: [9, 10, 11, 12, 13, 14] }, confidence: 'HIGH',
  },
];

const caveats = [
  'Absence is limited to untransformed declarations, Code operands, and bootstrap rows in the supplied 17,432-class main JAR. It is not absence across every version, loader, external archive, native entry point, reflection path, proxy, or runtime-generated/transformed class.',
  'The setter parameter allocation, concrete bridge class, concrete Options-screen class, and factory body remain unknown.',
  'Optional.of("Options") is a screen marker; the SETTINGS factory itself returns the exact screen interface, not Optional.',
  'The 13 module option controls and general native settings panel are a separate subsystem; no main-menu SETTINGS-to-panel edge was established or substituted.',
  'No runtime registration, callback execution, queue consumption, screen activation, or visual parity was tested.',
  'No recovery compilation or emitted target identities were attempted; strict recompilation comparison is not applicable to this flow task.',
];
const names = [
  'REPORT.md', 'result.json', 'validation.json', 'trace-indexes.mjs', 'capture-bytecode.ps1', 'finish-report.mjs',
  'index-evidence.json', 'original-bytecode-evidence.json', ...original.commands.map(x => x.output),
];
const commands = [
  { command: 'python --version', exit_code: 1, purpose: 'Availability probe only; Python unavailable; no Python task script executed' },
  { command: 'node decompiled/agent45-wave2/34-settings-bridge/trace-indexes.mjs', exit_code: 0, runs: 2, purpose: 'First bounded trace, then expanded same-parameter/any-return and bootstrap-handle absence checks' },
  { command: '& decompiled/agent45-wave2/34-settings-bridge/capture-bytecode.ps1', exit_code: 0, purpose: 'Seven javap -p -c -s -v commands, original ZIP entry hashes, JAR hash, and original bridge config inspection' },
  { command: 'node decompiled/agent45-wave2/34-settings-bridge/finish-report.mjs', exit_code: 0, purpose: 'Check saved static evidence and write report/result; this command is recorded by the script that successfully emits these outputs' },
];

const result = {
  task: 34, topic: 'main-menu SETTINGS bridge implementation boundary', status: 'COMPLETE_SCOPE_LIMITED_ABSENCE', date: '2026-12-01',
  new_proof_obtained: true, concrete_runtime_implementation_proven: false,
  outcome: 'Pinned SETTINGS bootstrap/lambda, null parent argument, setter storage and enable offsets. No ordinary concrete bridge/screen implementation, setter call site, or factory body is present in the indexed original main JAR.',
  scope: { jar: original.jar, index_files: evidence.files, index_hash_checks: evidence.index_hash_checks, local_only: true, network_used: false, target_execution: false, nested_agents: false, shared_edits: false },
  measurements: evidence.measurements,
  identities: id, findings, validation: { path: `${relativeOut}/validation.json`, checks_passed: checks.length, checks_failed: 0 },
  caveats,
  next_action: 'Inspect an authorized local version/loader bridge archive with a verified identity relationship to this original main JAR; find the setter argument allocation and implementation of the exact factory descriptor before naming a concrete settings screen. Do not transfer aliases from differently obfuscated modern sources without proof.',
  changed_files: names.map(n => `${relativeOut}/${n}`),
  commands, command_argv_evidence: `${relativeOut}/original-bytecode-evidence.json`,
  diagnostics: { failed_tools: ['Python availability probe only'], javap_failures: 0, index_hash_mismatches: 0, class_hash_mismatches: 0, compilation: 'NOT_REQUESTED_FLOW_TASK', strict_comparison: 'NOT_APPLICABLE_NO_RECOVERED_CLASSES' },
};

const backtick = String.fromCharCode(96);
const code = text => backtick + text + backtick;
const block = text => `${backtick.repeat(3)}text\n${text}\n${backtick.repeat(3)}`;
const report = `# Task 34 — main-menu SETTINGS bridge boundary

Status: **COMPLETE_SCOPE_LIMITED_ABSENCE**. New original-bytecode proof obtained; concrete runtime implementation **not proven**. Static local review, 2026-12-01. All output belongs to ${code(relativeOut)}.

## Outcome and change from the existing guide

${code('fabric-mod/docs/deobfuscation/NATIVE-SETTINGS-CONTROLS.md:66-83')} stopped at an abstract bridge factory and screen marker. This task pins the route's actual bootstrap and synthetic lambda, proves the null parent passed through the queued display path, follows the getter back to its stored reference, and proves the setter's write/enable ordering in the original JAR. It also replaces an unbounded unknown with an explicit **main-JAR-only absence**: no ordinary implementation class, factory method body, setter caller, or corresponding bootstrap setter handle was found in the complete matching indexes.

The main-menu SETTINGS factory returns a screen interface. ${code('Optional.of("Options")')} is that interface's default marker method; it is not the factory return value. The 13 module option controls and the general native settings panel remain separate. No SETTINGS-to-panel association is asserted.

## Exact identities

These are internal JVM names, not semantic renames:

${block(Object.entries(id).filter(([key]) => ['bridge', 'holder', 'screen', 'parent', 'route', 'dispatcher', 'navigation'].includes(key)).map(([k, v]) => `${k} = ${v}`).join('\n'))}

Exact setter:

${block(`${id.holder}.${id.setterName}${id.setterDescriptor}`)}

Exact SETTINGS factory declaration and invocation:

${block(`${id.bridge}.${id.factoryName}${id.factoryDescriptor}`)}

Exact route lambda:

${block(`${id.route}.lambda$static$3${lambdaDescriptor}`)}

## Original bytecode boundaries

| Boundary | Exact method/descriptor | Bytecode offsets and result | Saved original evidence |
| --- | --- | --- | --- |
| Main-menu callback | navigation.${code('ROOCOHOCIIHROCROHHROOHOIIRCOHI()V')} | 6 loads route SETTINGS; 9 calls dispatcher. Source: ${code(source(id.navigation) + ':54')}. | ${code('main-menu-navigation.javap.txt:1473-1484')} |
| SETTINGS allocation | route.${code('<clinit>()V')} | 57 allocates enum; 61 literal SETTINGS; 63 ordinal 3; 64 invokedynamic bootstrap **3**; 69 false authentication argument; 70 constructor; 73 stores SETTINGS. | ${code('main-menu-route.javap.txt:458-465,520-524')} |
| Route function | route.${code('lambda$static$3' + lambdaDescriptor)} | 0 getter; 3 loads supplied parent; **4 invokeinterface exact factory**; 9 returns screen as parent interface. | ${code('main-menu-route.javap.txt:344-354')} |
| Factory provider | bridge.${code(id.factoryName + id.factoryDescriptor)} | ${code('ACC_PUBLIC + ACC_ABSTRACT (0x0401)')}; no Code, so **no implementation offset exists**. | ${code('bridge-interface.javap.txt:487-489')}; ${code('methods.csv:140732')} |
| Stored implementation getter | holder.${code('HIROCRRRRIOROOOCOHRIHICHCIRRIC' + getterDescriptor)} | 0 getstatic implementation field; 3 areturn. It does not allocate or choose an implementation. | ${code('bridge-holder.javap.txt:620-628')} |
| Implementation setter | holder.${code(id.setterName + id.setterDescriptor)} | 0 reads field; 3 branches if null to 16; non-null path throws at 15. 16 loads incoming argument; **17 putstatic**; 24 getClass; 27 getName; 35 println; 38 rereads field; **41 invokeinterface enable()V**; 46 return. Incoming allocation unresolved. | ${code('bridge-holder.javap.txt:497-526')}; ${code('references.csv:495602')} |
| Queue/display argument | dispatcher.${code('CIOOHHCHIIHOOIIRRIIHHRCOICOIOC' + dispatchDescriptor)} and synthetic ${code('OOCOIOIHCHOOHHROIHHRIRHIOCCOHO' + dispatchDescriptor)} | Public method: 73 invokedynamic bootstrap 57, 78 Queue.add. Helper: 4 getInitScreen; **7 aconst_null**; 8 Function.apply; 13 screen cast; 16 bridge$displayScreen. This fixes the factory parent argument to null on this route. | ${code('screen-dispatcher.javap.txt:1575-1631,2185-2199,3150-3154')} |
| Options marker | screen.${code('IOCCCCHCCRCROCHROIRCHCHHHRIOHC()Ljava/util/Optional;')} | 0 ldc Options; 2 Optional.of(Object); 5 areturn. Generic signature ${code('()Ljava/util/Optional<Ljava/lang/String;>;')}. | ${code('options-screen-interface.javap.txt:33-43')} |

The implementation field is ${code(id.holder + '.' + id.field + ':L' + id.bridge + ';')}. The complete reference table has one write, the setter at offset 17, and no instruction invoking the exact setter. Its log message records the argument's class if executed; the literal message is not a runtime log or proof that an implementation was installed.

Source counterparts: ${code(source(id.holder) + ':69-76,107-109')}; ${code(source(id.bridge) + ':138')}; ${code(source(id.screen) + ':9-14')}; ${code(source(id.route) + ':19,24-29')}; ${code(source(id.dispatcher) + ':76-88')}. CFR source line numbers differ from class-file LineNumberTable entries; offsets above come from original bytecode.

## Scope-limited absence measurements

All five input index files were streamed in full, with predicates applied per row. SHA-256 of each entire file matches the existing complete ${code('fabric-mod/build/deobfuscation/bytecode/report.json')}. Counts: **${evidence.files['classes.csv'].rows.toLocaleString('en-US')} classes**, **${evidence.files['inheritance.csv'].rows.toLocaleString('en-US')} inheritance rows**, **${evidence.files['methods.csv'].rows.toLocaleString('en-US')} methods**, **${evidence.files['references.csv'].rows.toLocaleString('en-US')} Code reference sites**, **${evidence.files['bootstrap-linkage.csv'].rows.toLocaleString('en-US')} bootstrap rows**. The inheritance check closes both extends/implements edges transitively; the method check also covers the factory's exact parent parameter with any return type.

| Check in original main-JAR indexes | Count |
| --- | ---: |
${Object.entries(evidence.measurements).map(([key, value]) => `| ${key} | ${value} |`).join('\n')}

The exact factory declaration is the interface's abstract method. The sole invocation is ${code('references.csv:619285')} in route.${code('lambda$static$3')} offset 4. No class declaration names the bridge or Options interface as a supertype, directly or transitively. There is therefore no ordinary implementing allocation/provider to follow within this main-JAR scope.

The original ${code('bridge/bridgeConfig.json')} has ${original.bridge_config.bridge_count} configured bridge names; neither this factory interface nor this Options-screen interface is in that list. The config was inspected as names only and does not supply a concrete implementation.

## Input authenticity and tools

- Original ${code('lunar-original.jar')}: **${original.jar.bytes} bytes**, **${original.jar.class_entries} class entries**, SHA-256 ${code(original.jar.sha256)}. This equals the complete index report's input hash.
- ${original.commands.length} original class disassemblies produced with JDK ${original.javap_version} ${code('javap -p -c -s -v -classpath lunar-original.jar <exact-owner>')}; all exit 0. Exact executable paths/expanded argv are in ${code('original-bytecode-evidence.json')}.
- All seven original ZIP class hashes independently match the retained classes.csv identities. Source counterpart hashes are saved separately; no equivalence between CFR source and original bytecode is assumed.
- Compiler not invoked; no recovered target classes emitted; strict roundtrip comparison not applicable to this flow task.
- Static verification: **${checks.length} checks passed, 0 failed**; ${code('validation.json')}. This validates saved evidence and claims, not target behavior.

Commands actually used for the proof (run from repository root):

${block(commands.map(x => `${x.command}  # exit ${x.exit_code}${x.runs ? `; ${x.runs} runs` : ''}`).join('\n'))}

The first Python availability probe failed because Python is not installed/available under that command. The trace used the already-installed Node and JDK tools. Additional PowerShell Get-Content/Get-Command/Get-Item/Get-ChildItem, repository-scoped git status, and read/grep/glob operations were inspection only. A lexical check of the differently obfuscated modern source tree returned no exact Options/field/log symbol matches; no modern alias was promoted into this original-JAR result.

## Remaining limits and next action

${caveats.map(x => '- ' + x).join('\n')}

Next action: ${result.next_action}

No network, nested agent, target class/client/native/service execution, dependency installation, shared edit, commit, reset, or clean was performed. All writes are the task-owned files below.

## Exact changed files

${result.changed_files.map(x => '- ' + code(x)).join('\n')}
`;
fs.writeFileSync(path.join(out, 'REPORT.md'), report);
fs.writeFileSync(path.join(out, 'result.json'), JSON.stringify(result, null, 2) + '\n');
console.log(JSON.stringify({ status: result.status, checks_passed: checks.length, checks_failed: 0, output_files: result.changed_files.length, report: `${relativeOut}/REPORT.md`, result: `${relativeOut}/result.json` }, null, 2));
