const E = require('./evidence.cjs');
const { fs, path, abs, own, build, json, write, pin, sha } = E;
const rel = p => path.relative(E.root, p).replaceAll('\\', '/');
const read = p => JSON.parse(fs.readFileSync(path.join(own, p)));
const selection = read('selection.json');
const [R, K, M, A] = selection.candidates.map(c => c.owner);
const h2 = read('evidence/h2-strict-full.json');
const h3 = read('evidence/h3-strict-full.json');
const emitted = read('evidence/h3-emitted.json');
const inputs = read('evidence/h2-inputs.json');
const h1Inputs = read('evidence/h1-inputs.json');
const h3Inputs = read('evidence/h3-inputs.json');
if (!h3.selected_scope_matches || h3.selected !== 1 || h3.matched !== 1 || h3.mismatched || h3.unresolved || h3.original_missing || h3.errors.length || selection.admissionCount !== 663 || selection.candidates[3].admitted) throw Error('Final gates failed');
const commands = fs.readdirSync(path.join(own, 'evidence')).filter(n => n.endsWith('.command.json')).sort().map(n => {
  const stem = n.slice(0, -'.command.json'.length);
  return { name: stem, ...read('evidence/' + n), result: read(`evidence/${stem}.result.json`) };
});
for (const command of commands) {
  for (const stream of ['stdout', 'stderr']) {
    if (sha(fs.readFileSync(path.join(own, `evidence/${command.name}.${stream}.log`))) !== command.result[stream + 'Sha256']) throw Error('Command stream hash drift: ' + command.name);
  }
  const expectedExit = command.name === 'h1-compile' || command.name === 'h2-strict' ? 1 : 0;
  if (command.result.exitCode !== expectedExit || command.result.error || command.result.signal) throw Error('Unexpected command result: ' + command.name);
}
const quote = s => "'" + s.replaceAll("'", "''") + "'";
write('COMMANDS.md', '# Recorded native commands\n\nWorking directory: `D:/projects/Lunar-client-crack`. Commands below were actually run, rendered from the saved argument arrays. They are listed by receipt filename, not chronology. Existing output stages must be preserved.\n\n' + commands.map(c => `## ${c.name}\n\nRole: ${c.role}. Exit: ${c.result.exitCode}.\n\n\`\`\`powershell\n& ${quote(c.executable)} ${c.arguments.map(quote).join(' ')}\n\`\`\`\n`).join('\n'));
const facts = [
  { owner: M, method: '<init>', descriptor: '()V', offsets: [264,267,272], eventClass: K, bootstrapIndex: 0, invokedynamic: { name: 'accept', descriptor: `(L${M};)Ljava/util/function/Consumer;` }, implementation: { owner: M, name: 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', descriptor: `(L${K};)V`, handleKind: 'REF_invokeVirtual' }, erasedSam: '(Ljava/lang/Object;)V', instantiatedSam: `(L${K};)V`, qualification: 'Registration site is conditional on the version-predicate result at offsets 252-258; no version meaning or activation inferred', evidence: 'evidence/module-original-javap.stdout.log:665-672,2404-2409' },
  { owner: M, method: 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', descriptor: `(L${K};)V`, access: 'private synthetic', offsets: [1,4,7], getter: { owner: K, name: 'CCCHIHHCOHOROHIHOCROOCCOCROOIO', descriptor: `()L${A};` }, field: { owner: A, name: 'DOWN', descriptor: `L${A};` }, comparison: 'if_acmpne 69', evidence: 'evidence/module-original-javap.stdout.log:2352-2384' },
  { owner: K, method: 'CCCHIHHCOHOROHIHOCROOCCOCROOIO', descriptor: `()L${A};`, offsets: [1,4], field: { owner: K, name: 'IIOHRROORHOOHROCORCRCIOOHCRCCI', descriptor: `L${A};` }, evidence: 'evidence/key-event-original-javap.stdout.log:612 onward' },
  { owner: M, method: '<init>', descriptor: '()V', offsets: [276,279,284], eventClass: R, bootstrapIndex: 1, invokedynamic: { name: 'accept', descriptor: `(L${M};)Ljava/util/function/Consumer;` }, implementation: { owner: M, name: 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', descriptor: `(L${R};)V`, handleKind: 'REF_invokeVirtual' }, evidence: 'evidence/module-original-javap.stdout.log:673-677,2410-2414' }
];
const render = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR';
const camera = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
facts.push({ owner: R, method: 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', descriptor: `(L${render};L${camera};F)V`, offsets: [8,13], bootstrapIndex: 0, invokedynamic: { name: 'get', descriptor: `(L${render};L${camera};F)Ljava/util/function/Supplier;` }, implementation: { owner: R, name: 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO', descriptor: `(L${render};L${camera};F)L${R};`, handleKind: 'REF_invokeStatic', access: 'private static synthetic' }, constructorCallOffset: 7, qualification: 'R is not recovered; its original Supplier identity is recorded independently from M listener Consumers', evidence: 'evidence/event-original-javap.stdout.log:127-140,238-258' });
facts.push({ owner: A, method: '<clinit>', descriptor: '()V', up: { ordinal: 0, offsets: [0,10] }, down: { ordinal: 1, offsets: [13,23] }, valuesCallOffset: 26, valuesStoreOffset: 29, evidence: 'evidence/action-original-javap.stdout.log:107-145' });
const currentPins = [...read('evidence/initial-inputs.json'), h1Inputs.source, h1Inputs.compilerInput, ...h1Inputs.dependencies, ...inputs.tools, inputs.source, inputs.compilerInput, h3Inputs.compilerInput, h3Inputs.compilerExecutable, h3Inputs.compilerModule, h3Inputs.originalJar, ...selection.manifests, ...selection.ledgers, ...commands.map(c => ({ path: c.executable, sha256: c.executableSha256 }))];
const distinctPins = new Map();
for (const p of currentPins) {
  const key = path.resolve(abs(p.path)).toLowerCase();
  const previous = distinctPins.get(key);
  if (previous && previous.sha256 !== p.sha256) throw Error('Conflicting saved input hashes: ' + p.path);
  distinctPins.set(key, p);
}
const preservation = [...distinctPins.values()].map(p => ({ path: p.path.replaceAll('\\', '/'), expectedSha256: p.sha256, currentSha256: pin(p.path).sha256 }));
if (preservation.some(p => p.currentSha256 !== p.expectedSha256)) throw Error('Pinned input drift');
function inventory(dir) {
  const rows = [];
  function walk(d) {
    for (const ent of fs.readdirSync(d, { withFileTypes: true })) {
      const p = path.join(d, ent.name);
      if (ent.isSymbolicLink()) throw Error('Unexpected symlink');
      if (ent.isDirectory()) walk(p);
      else rows.push({ path: rel(p), bytes: fs.statSync(p).size, sha256: sha(fs.readFileSync(p)) });
    }
  }
  walk(dir);
  return rows.sort((a,b) => a.path.localeCompare(b.path));
}
const buildInventory = inventory(build);
const stages = [
  { stage: 'H1-render-event', compiler: '21.0.11', compilerExit: 1, emittedClasses: buildInventory.filter(p => p.path.includes('/h1-raw/') && p.path.endsWith('.class')), strict: null, blockerCount: 4 },
  { stage: 'H2-action', compiler: '21.0.11', compilerExit: 0, emittedClasses: buildInventory.filter(p => p.path.includes('/h2-raw/') && p.path.endsWith('.class')), strict: { selected: h2.selected, matched: h2.matched, mismatched: h2.mismatched, unresolved: h2.unresolved, scopePass: h2.selected_scope_matches, differences: h2.results[0].differences } },
  { stage: 'H3-action', compiler: '17.0.19', compilerExit: 0, emittedClasses: buildInventory.filter(p => p.path.includes('/h3-raw/') && p.path.endsWith('.class')), strict: { selected: h3.selected, matched: h3.matched, mismatched: h3.mismatched, unresolved: h3.unresolved, scopePass: h3.selected_scope_matches } }
];
const result = {
  schema: 'agent45-wave2-task07-recovery-result-v1', task: '07-chunk-borders-recovery', status: 'COMPLETE_ONE_UNADMITTED_HELPER_STRICT_MATCH',
  scope: { originalNameSourceUnits: 1, recoveredIdentities: 1, dedicatedModuleOwnerRecovered: false, sharedEventHelper: true, sharedMathExcluded: true, sharedEdits: false, nestedAgents: false, network: false, targetExecution: false, admissionEdited: false, wholeClientReadiness: 'UNKNOWN' },
  admissionSelection: { count: selection.admissionCount, evidence: rel(path.join(own,'selection.json')), selectedOwnerAlreadyAdmitted: false, pendingIndependentReview: true },
  recovered: { owner: A, originalEntry: A+'.class', source: inputs.compilerInput, navigationSource: inputs.source, unchangedNavigationFork: true, sourceReusedAcrossH2H3: true, originalArchive: inputs.originalArchive, originalClass: inputs.originalClosure[0], emittedClass: { entry: emitted.classes[0].entry, bytes: emitted.classes[0].bytes, sha256: emitted.classes[0].sha256 }, fields: emitted.classes[0].metadata.fields.map(m => ({ name:m.name,descriptor:m.descriptor,access:m.access })), methods: emitted.classes[0].metadata.methods.map(m => ({ name:m.name,descriptor:m.descriptor,access:m.access })), originalClosure: inputs.originalClosure.map(c=>c.entry), emittedClosure: emitted.classes.map(c=>c.entry), byteIdenticalToOriginal: false, transforms: [], archive: pin(rel(path.join(own,emitted.archive))), archiveReadback: emitted.archiveReadback, strictReport: pin(rel(path.join(own,'evidence/h3-strict-full.json'))) },
  stages, staticFacts: facts, commands,
  blockers: [ { scope: 'initial-render-event-R', status: 'UNRESOLVED_NOT_RECOVERED', compilerExit: 1, diagnostics: rel(path.join(own,'evidence/h1-compile.stderr.log')), issues: ['Package/class collision at original event namespace parent', 'Missing ichor annotation class', 'Missing it.unimi.dsi.fastutil.Pair', 'Missing org.joml.Quaternionf'], nextStep: 'Select genuine local dependency donors and a bounded reversible namespace compiler view, preserve original synthetic Supplier identity, and compile/compare complete R closure in a fresh attempt' } ],
  newProof: 'Complete original-name UP/DOWN discriminator source compiles with JDK 17, and complete raw one-class output is MATCH under unchanged resolved-class-structure-v1.',
  caveats: ['Shared event dependency directly referenced by CHUNK_BORDERS, not exclusive module ownership', 'No original source-text identity or byte identity', 'No runtime activation, event production, bridge implementation, rendering parity, general behavioral equivalence or JVM type-flow verification', 'The module M and keyboard event K were not compiled/recovered', 'Render event R failed compilation and remains a blocker', 'JDK 21 mismatch is preserved; JDK 17 compiler choice is necessary for this unmodified source/options result', 'Some orientation reads predate input pins; current hashes are not retrospective timing evidence'],
  nextAction: 'Coordinator independently reviews one-class H3 source, raw emission archive, strict result and preservation pins; any admission occurs outside this worker scope.',
  inputPreservation: preservation,
  changedFiles: { taskTree: [], buildTree: buildInventory },
  inventoryPolicy: 'Both owned trees were new. Exact file lists below cover task artifacts and isolated compiler outputs; result.json and verification.json are listed without self hashes to avoid circular manifests.'
};
result.changedFiles.taskTree = inventory(own).filter(p => !/\/(result|verification)\.json$/.test(p.path));
result.changedFiles.taskTree.push({ path: rel(path.join(own,'result.json')), selfHashOmitted:true }, { path: rel(path.join(own,'verification.json')), selfHashOmitted:true });
json('result.json', result);
const readback = read('result.json');
for (const p of [...readback.changedFiles.taskTree, ...readback.changedFiles.buildTree]) if (p.sha256 && pin(p.path).sha256 !== p.sha256) throw Error('Inventory readback failed: ' + p.path);
if (readback.recovered.emittedClass.sha256 !== h3.results[0].recompiled_sha256) throw Error('Comparator/output hash drift');
json('verification.json', { schema:'task07-final-readback-v1', status:'PASS', result:pin(rel(path.join(own,'result.json'))), sourceHashMatchesNavigation: inputs.compilerInput.sha256===inputs.source.sha256, admissionCount:selection.admissionCount, strictCompleteScopePass:true, recoveredTargetIdentities:1, compiledTargetMethods:emitted.classes[0].metadata.methods.length, buildFiles:buildInventory.length, toolClassFiles:buildInventory.filter(p=>p.path.includes('/tools/')&&p.path.endsWith('.class')).length, inventoryHashesRechecked:true, commandReceiptsRechecked:commands.length, pinnedInputsRechecked:preservation.length, pinnedInputsUnchanged:true, targetExecution:false, sharedWrites:false });
console.log(JSON.stringify({ status:readback.status, selected:h3.selected,matched:h3.matched,mismatched:h3.mismatched,unresolved:h3.unresolved,buildFiles:buildInventory.length, taskFiles:readback.changedFiles.taskTree.length, result:'result.json', report:'REPORT.md' }));
