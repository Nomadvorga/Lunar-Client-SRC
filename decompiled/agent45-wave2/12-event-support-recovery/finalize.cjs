const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const prefix = 'decompiled/agent45-wave2/12-event-support-recovery';
const buildPrefix = 'fabric-mod/build/agent45-wave2/12-event-support-recovery';
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const load = p => JSON.parse(fs.readFileSync(path.join(root, p), 'utf8').replace(/^\uFEFF/, ''));
const save = (p, v) => fs.writeFileSync(path.join(root, p), JSON.stringify(v, null, 2) + '\n');
const pin = p => { const b = fs.readFileSync(path.join(root, p)); return { path: p, bytes: b.length, sha256: sha(b) }; };
const s = load(prefix + '/evidence/selection.json');
const strictPath = prefix + '/evidence/h1-raw-strict-full.json';
const strict = load(strictPath);
const emittedPath = prefix + '/evidence/h1-emitted.json';
const emitted = load(emittedPath);
const baseline = load(prefix + '/evidence/current-admitted-identities.json');
const commands = load(prefix + '/evidence/commands.json');
const pins = load(prefix + '/evidence/input-pins.json');
const failures = [];
for (const p of pins) { const now = pin(p.path); if (now.sha256 !== p.sha256 || now.bytes !== p.bytes) failures.push(p.path); }
if (failures.length) throw Error('Consumed input changed: ' + failures.join(', '));
if (baseline.union !== 663 || baseline.ordinary !== 331 || baseline.adapted !== 332 || baseline.classes.some(c => s.originalClosure.includes(c.entry))) throw Error('Bad baseline accounting');
if (strict.selected !== 1 || strict.matched !== 1 || strict.mismatched !== 0 || strict.unresolved !== 0 || strict.original_missing !== 0 || !strict.selected_scope_matches || strict.results[0].entry !== s.entry) throw Error('Strict scope failed');
if (!emitted.completeEmittedClosure || emitted.compilerExit !== 0 || emitted.emitted.length !== 1) throw Error('Incomplete emitted closure');
if (commands.length !== 6 || commands.some(c => c.exitCode !== 0 || c.error)) throw Error('Unexpected native command receipts');
const rawPath = buildPrefix + '/h1-raw/' + s.entry;
const rawPin = pin(rawPath);
if (rawPin.sha256 !== strict.results[0].recompiled_sha256 || rawPin.sha256 !== emitted.emitted[0].sha256) throw Error('Raw output hash mismatch');
if (pin(s.compilerInput).sha256 !== s.sourceSha256 || pin(s.sourcePath).sha256 !== s.sourceSha256) throw Error('Compiler source drift');
const suppliers = s.suppliers.map(r => ({ ...r, materialized: pin(buildPrefix + '/dependencies-original/' + r.entry) }));
if (suppliers.some(r => r.sha256 !== r.materialized.sha256)) throw Error('Original supplier drift');
const versions = commands.filter(c => /version/.test(c.label)).map(c => ({ label: c.label, stdout: fs.readFileSync(path.join(__dirname, 'evidence', c.label + '-stdout.log'), 'utf8').trim(), stderr: fs.readFileSync(path.join(__dirname, 'evidence', c.label + '-stderr.log'), 'utf8').trim() }));
const toolchainPins = ['C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe', 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe', 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe', 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/release'].map(p => { const b = fs.readFileSync(p); return { path: p, bytes: b.length, sha256: sha(b) }; });
save(prefix + '/evidence/toolchain-pins.json', { versions, files: toolchainPins });
const consumedInputValidation = { status: 'PASS', checkedFiles: pins.length, changedFiles: failures, baseline: { ordinary: 331, adapted: 332, union: 663 }, fullClosureCount: 1, supplierCount: 3, candidateOverlapWithAdmitted: 0, supplierOutputIdentitiesCountedAsNew: 0, sourceBytesUnchanged: true, newCompilerInvocations: 1, newStrictVerifierInvocations: 1, commands: commands.map(c => ({ label: c.label, exitCode: c.exitCode })), targetExecution: false };
save(prefix + '/evidence/validation.json', consumedInputValidation);
const accepted = {
  schema: 'task12-qualified-candidate-identities-v1', status: 'STRICT_MATCH_PENDING_COORDINATOR_ADMISSION',
  baseline: { ordinary: 331, adapted: 332, union: 663 }, new_ordinary: 1, new_adapted: 0, new_union: 1, complete_source_units: 1,
  classes: [{ entry: s.entry, pipeline: 'ordinary', source_owner: s.owner, source: s.compilerInput, source_sha256: s.sourceSha256, navigation_source: s.sourcePath, source_edits: [], original_archive: 'lunar-original.jar', original_archive_sha256: s.originalJarSha256, original_class_sha256: s.originalClass.sha256, compiler_output: rawPath, candidate_sha256: rawPin.sha256, complete_source_closure: s.originalClosure, emitted_closure: emitted.emitted.map(r => r.entry), strict_report: strictPath, strict_report_sha256: pin(strictPath).sha256, status: 'MATCH', byte_identical: false, adapters: [], coordinator_admitted: false }]
};
save(prefix + '/accepted-classes.json', accepted);
const result = {
  schema: 'agent45-wave2-task12-event-support-recovery-v1', task: 12, status: 'RECOVERED_ONE_NEW_ORDINARY_COMPLETE_CLOSURE_PENDING_ADMISSION',
  scope: prefix, buildScope: buildPrefix, owner: s.owner,
  baseline: { source: 'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json', ordinary: 331, adapted: 332, union: 663, modified: false },
  accounting: { newOrdinaryCandidates: 1, newAdaptedCandidates: 0, newDistinctCandidateIdentities: 1, newCompleteSourceUnits: 1, candidateOverlapWithAdmitted: 0, alreadyAdmittedEventsPayloadV10Excluded: 11, dependencySupplierIdentitiesNotCounted: 3, newlyAdmittedIdentities: 0, admittedTotalRemains: 663, proposedUnionAfterSeparateAdmission: 664 },
  candidate: accepted.classes[0],
  recovery: { repair: 'Compilation input isolation: use only three exact original superclass/parameter-hierarchy suppliers; omit unrelated colliding package-parent classes.', sourceBytesChanged: false, targetBytecodeTransformed: false, classIdentitiesRenamed: false, completeNestedClosure: true, originalClosureCount: 1, emittedClosureCount: 1 },
  compiler: { receipt: prefix + '/evidence/h1-compile-result.json', compiler: 'Eclipse Temurin javac 21.0.11', release: 17, options: commands.find(c => c.label === 'h1-compile').arguments, sourceCount: 1, emittedCount: 1, exitCode: 0, diagnostics: { stdout: prefix + '/evidence/h1-compile-stdout.log', stderr: prefix + '/evidence/h1-compile-stderr.log' } },
  verifier: { source: pin('fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'), policy: strict.policy, report: pin(strictPath), selected: 1, matched: 1, mismatched: 0, unresolved: 0, originalMissing: 0, originalOnly: 17431, exitCode: 0, unchanged: true },
  nativeEventEvidence: { index: pin(s.eventIndex), exactRegistrationBindings: 2, evidence: prefix + '/evidence/selection.json', activationProven: false, runtimeDeliveryProven: false },
  inputs: { pins: prefix + '/evidence/input-pins.json', consumedInputValidation, compilerSuppliers: suppliers, toolchain: prefix + '/evidence/toolchain-pins.json' },
  commands: { receipts: prefix + '/evidence/commands.json', actualNativeCommands: commands.length, targetCompiler: 1, strictVerifier: 1, javap: 2, versionQueries: 2, orchestrator: 'node decompiled/agent45-wave2/12-event-support-recovery/recover.cjs' },
  preparationFailures: [ 'inspect.cjs initial schema handling expected classes for every manifest; admissions-002 uses accepted. The preparation invocation exited 1 before target compilation.', 'inspect.cjs second schema handling encountered a numeric classes property; changed selection to the first explicit class array. The preparation invocation exited 1 before target compilation.' ],
  preparationWarnings: [ 'The third inspect.cjs invocation reconstructed the 663-identity union but provisionally counted only 313 ordinary/240 adapted because some manifests use classification instead of pipeline. Classification labels were normalized and exact 331 ordinary/332 adapted assertions added before the successful recover.cjs compiler/verifier invocation. No candidate measurement used the provisional pipeline summary.' ],
  blocker: null,
  limits: [ 'Strict structural equality under resolved-class-structure-v1 is not original source-text identity, arbitrary behavioral equivalence, or JVM type-flow verification.', 'Raw and original class bytes differ; ignored debug metadata, pool numbering and permitted policy normalizations are not byte identity.', 'Three original dependency classfiles supply lookup only and are not recovered, recompiled, verified, or counted as new.', 'Static registration argument bindings are not runtime registration, activation, execution, dispatch, or delivery.', 'No target/client/native library/service was executed, no network was used, and no nested agents were spawned.', 'Existing sealed candidates, admissions, shared sources and shared generated outputs were not modified. Compiler outputs are confined to the owned build tree.', 'No source-body repair was needed. The substantive new result is fresh isolated compilation plus complete strict verification of the previously excluded unadmitted owner.' ],
  nextAction: 'Coordinator can independently review this one-class closure and its raw compiler lineage for separate admission; leave the 663-class ledger unchanged until then.',
  report: prefix + '/REPORT.md', inventory: prefix + '/inventory.json'
};
save(prefix + '/result.json', result);
const compilerReceipt = prefix + '/evidence/h1-compile-result.json';
const verifierHash = result.verifier.source.sha256;
const report = `# Task 12 — native event support recovery

**One newly verified ordinary candidate identity, one complete source-owner closure.** Fresh isolated javac and the unchanged strict verifier both exited 0. The full emitted scope is **1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 missing originals**. This is a candidate for coordinator review, not an admission or runtime-delivery claim.

## Identity and accounting

\`\`\`text
${s.owner}
\`\`\`

- Current admitted baseline was reconstructed from the v8 class index, all v9 admitted contribution manifests and v10 admissions 001–016: **331 ordinary + 332 adapted = 663 distinct identities**. Referenced hashes, totals and duplicate checks pass; the normalized list is in \`evidence/current-admitted-identities.json\`.
- The full original closure is exactly one class; there are no \`owner$...\` nested identities. Its original identity, descriptors and member names are preserved.
- New candidates: **1 ordinary, 0 adapted, 1 distinct identity, 1 complete source unit**. Candidate overlap with the current admission set: **0**. The three lookup suppliers are not counted.
- All **11** already admitted \`events-payload-v10\` identities remain in the 663 baseline and are not recounted. No existing candidate/admission was edited. Newly admitted by this task: **0**; current admitted total remains **663**. A separate successful admission would produce a proposed total of **664**.
- The v11 reservation snapshot has no direct owner or class reservation for this candidate. That snapshot's older 622 baseline is not used as today's admission count.

## Why this owner is an event payload

The existing native event registration index \`fabric-mod/docs/generated/event-registration-flow/registration-sites.csv\` has two exact class-literal bindings for this owner. Both retain \`PROVEN_STATIC_ARGUMENT_BINDING\`, \`EXACT_LAMBDA_PRODUCER\` and \`EXACT_PHYSICAL_DECLARATION\`. Full untruncated records are copied to \`evidence/selection.json\`:

- The native module callback registration invokes \`handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V\` at constructor bytecode offset **404**, with callback producer offset **399**.
- The dynamic resource callback registration invokes the same descriptor at constructor bytecode offset **51**, with callback producer offset **46**.

All runtime evidence flags remain false. These rows select an actual native event payload, not an arbitrary data holder. Its descriptive block-break/progress label is an alias; no original unobfuscated class name is asserted.

The older event inventory had excluded this source under \`SOURCE_PACKAGE_COLLISION_PARENT_EXCLUDED\`. This task did not reuse the earlier channel-payload retry or its StackMap mismatch. It selected a distinct one-class event with an independent fresh compiler/verifier run.

## Bounded recovery and original bytecode

The readable navigation source is copied byte-for-byte to \`sources/${s.owner}.java\`. **No source edits, renamed identities, invented bodies, frame adapters or target bytecode transformations were needed.** The repair is compiler-input isolation: use a class-only dependency directory with the three exact original classfiles for the event superclass, position parameter interface and its interface parent. Unrelated package-parent classes that trigger Java name lookup collisions, and the target class itself, are absent from the compiler classpath. Each supplier's original hash and materialized hash are recorded in \`evidence/selection.json\` and \`result.json\`.

Fresh static \`javap -v -p -c -s\` on the original JAR confirms major version **61**, three private final fields and four methods (\`evidence/original-javap-stdout.log\`):

- \`<init>(ILcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;I)V\`: superclass constructor call at **1**, field stores at **6**, **11**, **16**, and return at **19**. Source constructor lines **19–24** retain that order.
- \`RICIOCCIHHCOCCHHIOIHICHOIORIOC()I\`: field load at **1**, integer return at **4**; source lines **27–29**.
- \`CCRHHHHRHRHCIHHHCIHCCIROOOOIIO()Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;\`: field load at **1**, reference return at **4**; source lines **32–34**.
- \`getProgress()I\`: field load at **1**, integer return at **4**; source lines **37–39**.

All four methods retain \`lombok.Generated\` declaration annotations. The original method code and structural metadata are compared by the unchanged strict verifier, rather than inferred from parsing alone.

## Exact fresh measurements

| Measurement | Result |
| --- | --- |
| Target compiler | Eclipse Temurin javac 21.0.11, one invocation, exit 0 |
| Target release | \`--release 17\`, matching original major 61 |
| Source units / emitted classes | 1 / 1 |
| Lookup suppliers | 3 exact original JAR classfiles, no generated API stubs |
| External repository dependency | \`decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar\` |
| Strict verifier | \`resolved-class-structure-v1\`, one invocation, exit 0 |
| Full strict scope | 1 selected, 1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original missing |
| Original-only classes | 17,431, not verified by this subset |
| Byte-identical classes | 0 |
| Source/bytecode adapters | 0 / 0 |
| Target execution, network, nested agents | 0 / 0 / 0 |

The complete compiler arguments are in \`${compilerReceipt}\`: \`-J-Xmx512m --release 17 -proc:none -implicit:none -g:none -encoding UTF-8\`, an empty source path, the three-class supplier directory plus the repository Lombok JAR, and exactly one explicit source input. Both compiler diagnostic logs are retained. The original JAR is never a compiler classpath entry.

Hashes:

- Original JAR: \`${s.originalJarSha256}\`.
- Original candidate class (1,216 bytes): \`${s.originalClass.sha256}\`.
- Navigation/compiler source (unchanged): \`${s.sourceSha256}\`.
- Raw emitted candidate (${rawPin.bytes} bytes): \`${rawPin.sha256}\`.
- Unchanged verifier source: \`${verifierHash}\`.

## Commands and evidence

Commands actually run for the successful measurement are preserved with executable, complete argument array, cwd, UTC timestamps, native exit, stdout and stderr in \`evidence/commands.json\` and the individual \`*-command.json\` / \`*-result.json\` files:

1. JDK 21 \`java -version\` and \`javac -version\`.
2. JDK 21 \`javap -v -p -c -s -classpath lunar-original.jar <exact-owner>\`.
3. JDK 21 isolated \`javac\` invocation described above.
4. JDK 21 \`javap -v -p -c -s\` of the fresh raw class.
5. JDK 21 source-launch of the unchanged \`fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java --original lunar-original.jar --recompiled <owned-h1-raw> --output <owned-report>\`.

The orchestrator command was \`node decompiled/agent45-wave2/12-event-support-recovery/recover.cjs\`. Preparation also ran \`inspect.cjs\` three times: two early schema-assumption failures (before target compilation), followed by a selection inventory with the correct 663 union but provisional incomplete pipeline labels (313 ordinary/240 adapted). Those labels were normalized and exact 331 ordinary/332 adapted assertions added before the successful recovery invocation independently rebuilt the baseline and ran javac. These preparatory issues are recorded in \`result.json\`; neither failure is hidden as a compiler failure. Repository-only read/search tools and initial \`git status --short\` were used for orientation. No Git mutation was run.

Key evidence:

- \`evidence/input-pins.json\`: consumed repository inputs and hashes, recorded before target compilation.
- \`evidence/current-admitted-identities.json\`: complete 663-identity deduplication/accounting.
- \`evidence/event-selection-audit.json\`: old native-event inventory joined with the current admitted set.
- \`evidence/selection.json\`: exact owner/closure, native registration rows, source hash and original supplier lineage.
- \`evidence/h1-emitted.json\`: fresh emitted identities and full closure equality.
- \`evidence/h1-raw-strict-full.json\`: unabridged strict report.
- \`evidence/toolchain-pins.json\`: actual version output and tool executable hashes.
- \`evidence/validation.json\`: input hashes rechecked unchanged and result/closure reconciled.
- \`accepted-classes.json\`: one qualified candidate identity, explicitly pending coordinator admission.
- \`inventory.json\`: exact generated file list/hashes across the two owned paths, excluding only itself.

Packaging/validation commands: \`node decompiled/agent45-wave2/12-event-support-recovery/finalize.cjs\` and the read-only \`node decompiled/agent45-wave2/12-event-support-recovery/audit.cjs\`. The audit checks output-inventory completeness/hashes, consumed-input stability, exact emitted closure, compiler lineage, source byte preservation, the full strict result and current-baseline non-overlap. These packaging commands do not repeat javac or the strict verifier.

## Changed files and limits

All new files are under \`${prefix}/\` and \`${buildPrefix}/\`; \`inventory.json\` enumerates the exact paths. Existing dirty work, sealed candidates, admissions, shared sources and generated indexes are untouched. Original supplier classes and original evidence are clearly separated from raw compiler output. No private profiles or credentials were accessed.

The verifier compares strict resolved structure, with its documented debug/pool/order normalizations. A structural MATCH is not byte identity, original-source identity, JVM type-flow verification, runtime behavior, event registration/activation/delivery, standalone client buildability or whole-client readiness. Whole-client readiness remains **UNKNOWN**.

**Next action:** independently review this one-class raw compiler lineage for a separate coordinator admission. No remaining blocker was found for this bounded closure; do not update the admission ledger based solely on this worker's report.
`;
fs.writeFileSync(path.join(__dirname, 'REPORT.md'), report);
function list(dir) { return fs.readdirSync(path.join(root, dir), { withFileTypes: true }).flatMap(d => d.isDirectory() ? list(dir + '/' + d.name) : [dir + '/' + d.name]); }
const files = [...list(prefix), ...list(buildPrefix)].filter(p => p !== prefix + '/inventory.json').sort();
save(prefix + '/inventory.json', { schema: 'task12-owned-output-inventory-v1', ownedPaths: [prefix, buildPrefix], excludes: [prefix + '/inventory.json'], files: files.map(pin) });
console.log(JSON.stringify({ status: result.status, files: files.length, consumedInputsUnchanged: pins.length, newOrdinaryCandidates: 1, strict: { selected: 1, matched: 1, mismatched: 0, unresolved: 0 }, admittedTotalRemains: 663 }));
