const fs = require('node:fs');
const crypto = require('node:crypto');
const cp = require('node:child_process');

// Run from the repository root. This helper reads original sources and bytecode;
// its writes are confined to group-1 evidence artifacts, never overlay sources.
const evidenceRoot = 'decompiled/recovered-overlay-evidence';
const originalRoot = 'decompiled/render-complete/readable';
const overlayRoot = 'decompiled/recovered-overlay';
const coveragePath = 'fabric-mod/docs/generated/native-module-traces.json';
const coverage = JSON.parse(fs.readFileSync(coveragePath, 'utf8'));
const errorSources = coverage.sourceCoverage
  .filter(entry => entry.status === 'PARSED_WITH_ERRORS')
  .map(entry => entry.source).sort();
if (errorSources.length !== 48) throw Error('Expected exactly 48 original error sources');
const sources = errorSources.filter((source, index) => index % 4 === 1);
if (sources.length !== 12) throw Error('Expected exactly 12 group-1 sources');
const hash = value => crypto.createHash('sha256').update(value).digest('hex');
const owner = i => sources[i].slice(0, -5).replaceAll('/', '.');
const inner = i => owner(i) + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const bytecode = i => `${evidenceRoot}/group-1-bytecode-${i}.txt`;
const bootstraps = i => `${evidenceRoot}/group-1-bootstrap-${i}.txt`;
const syntaxLimitation = 'JavacTask.parse only: syntax clean does not establish successful symbol attribution, compilation, binary compatibility, or behavioral parity. No original client class was executed.';
const renameLimitation = 'The original binary nested owner $CIOOHHCHIIHOOIIRRIIHHRCOICOIOC contains a further nested type of the same simple name, which Java source forbids. Source alias cfr_renamed_0 matches the existing readable constructor; recompilation would require an explicit original-binary-name mapping and updates to external callers.';

const changes = [
  {
    description: 'Remove the redundant empty static initializer forbidden in an interface; preserve every constant field initializer and method body.',
    evidence: [
      `${owner(0)}.<clinit>()V offsets 0-72: nine invokedynamic/putstatic field-initializer pairs, followed by return at 72. All nine assignments already appear as interface field initializers.`,
      bytecode(0)
    ],
    limitations: []
  },
  {
    description: 'Remove the redundant empty interface static initializer; retain IOOORRIIOHCOIHCCRIRHRCHORRIOCI initialization and all default methods.',
    evidence: [
      `${owner(1)}.<clinit>()V offsets 0-14: bridge-factory lookup at 0, three zero arguments at 3-5, position construction at 6, putstatic at 11, return at 14. This is already represented by the field initializer.`,
      bytecode(1)
    ],
    limitations: []
  },
  {
    description: 'Replace three CFR ** GOTO lbl22 artifacts with breaks to an enclosing block12 placed before the common generic-resolution fallback. Preserve the map/collection specializations, EnumSet early return, validation, and post-resolution handler copy. Restore method-local Class/result/bindings/count declarations from bytecode stores.',
    evidence: [
      `${owner(2)}.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH,java.lang.Class,boolean):HCOOHOOCIIIHOICIOCHCOCCOIIIIIH offsets 0-276 (full parameter/return descriptors in dump). Container guard ifeq 79->195; map-class exclusion if_acmpne 110->195; collection guard ifeq 140->195. All three target the generic fallback at 195, not collection specialization at 136.`,
      'Same method: map construction 113-131 and collection construction 167-181 both jump to common result handling 266; EnumSet comparison 186-190 returns original at 193-194; generic fallback 195-264; handler copy 266-272; return 274-276. Local stores at 4,30,131,181,224,254,264 establish restored declarations.',
      bytecode(2)
    ],
    limitations: ['Other pre-existing decompiler generic/import collisions are outside this syntax repair; full-class attribution and parity remain unverified.']
  },
  {
    description: 'Replace the invalid fully qualified nested class declaration with source alias cfr_renamed_0, matching its existing constructor. Update both nested factory return/new references and the outer method return type to that alias. Preserve nested enum, field assignments, predicates and all bodies.',
    evidence: [
      `${inner(3)}.<init>(nested CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,java.lang.String)V offsets 0-14; HIHRCOIROCOROOCHIHRIRIOCIRIIOO(java.lang.String) and IOCOROCCRRIHOHOOICROCHRCOCHRCI(java.lang.String) each allocate this exact binary owner at offsets 0-11.`,
      `${owner(3)}.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OHICCRROROHOORIOHHOIHIHHIRCOHC):${inner(3)} offsets 0-1 returns null; descriptor confirms the corrected outer return type.`,
      bytecode(3), `${evidenceRoot}/group-1-bytecode-3-inner.txt`
    ],
    limitations: [renameLimitation, 'Pre-existing duplicate simple-name imports and other type-resolution defects remain.']
  },
  {
    description: 'Replace the invalid fully qualified nested class declaration with cfr_renamed_0, matching the existing readable constructor and avoiding its identically named nested vertex class. Update the outer factory allocation to the alias; retain every rendering/vertex body.',
    evidence: [
      `${inner(4)}.<init>(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC,int,int)V offsets 0-12: superclass constructor 0-4 and index=0 at 7-9.`,
      `${owner(4)}.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR,CRRRHIIOROHIIOHRHHHRHOHIHCROHC,OOOIOHCCCRHHIIRHHIORRIOIRORICO,HHHIHHHCCHIORIOORIHOICHOORCOOR)V allocation new at 928 and invokespecial at 938 target ${inner(4)}. Full descriptors in dump.`,
      bytecode(4), `${evidenceRoot}/group-1-bytecode-4-inner.txt`
    ],
    limitations: [renameLimitation, 'Pre-existing duplicate simple-name imports and other type-resolution defects remain.']
  },
  {
    description: 'Repair CFR void var14_19 to int var14_19 and replace its misrendered boolean bl=false initializer with var14_19=0 immediately before the indexed loop. Separate reused bytecode local 13 into the normalized search String string2 in the search branch and the later List list. Separate reused local 16 into a checked specialized-widget hRHHIHCRCCIORIOOIIHROOIIRHIOHH3 and the independent HHIICHROIRHHCIRCIIOCOOHICCRIOC option local; read names directly from that option. Scope the search-loop, empty-search specialized-widget and later layout-widget locals independently, removing the colliding method-wide widget declaration. Retain exact branches, getText/normalization/name calls, substring and per-word prefix matching, widget additions including duplicates, category reset, loop operations and UI layout bodies.',
    evidence: [
      `${owner(5)}.CRHICOOOCRHRIIHHOHHCRHICHIHROC(FFFF)V offsets 479-524: list stored in local 13 at 495; iconst_0 at 497, istore 14 at 498; integer loop comparison 500-509; List.get using iload 14 at 512-521. Increment iinc 14,1 at 760 and goto 500 at 763.`,
      'Same method: nonempty-search guard 163-173 branches to empty-search handling 408. Normalization invocation at 183 has descriptor (Ljava/lang/String;)Ljava/lang/String; astore 13 at 186 therefore stores a String. Per-word normalization at 371/astore 21 at 374 is followed by aload 21 at 376, aload 13 at 378 and String.startsWith(String) at 380. Slot 13 is independently reused as an Iterator at 429 in the empty-search branch, then as a List at 495 after both branches; these are separate source identities.',
      'Same method: search widget checkcast HRHHIHCRCCIORIOOIIHROOIIRHIOHH at 228/astore 15 at 231. Excluded-widget instanceof at 235 skips to 211 at 241. Specialized-widget instanceof at 246 then checkcast OOCOIOIHCHOOHHROIHHRIRHIOCCOHO at 254/astore 16 at 257; its search callback at 268 consumes getText at 265, and success adds the original local 15 at 274-283 before continuing 284->211.',
      'Same method: normal option getOption at 289 returns Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC; astore 16 at 292 starts a different identity from the specialized widget. Option.getName invoked at 296 and 333; first path compares two toLowerCase results with contains at 312, adding original widget local 15 at 318-327 then jumping 328->402. Otherwise name.split(" ") at 338 and the original word loop 355-399 perform prefix matching, preserving one widget addition per matching word (no deduplication or new break).',
      'Same method: empty-search widget checkcast at 448/astore 14 at 451, specialized instanceof at 455/checkcast at 463/astore 15 at 466, callback with empty String at 470-475, then continue 476->431. After the branches the layout loop loads a List at 492/astore 13 at 495 and its indexed widget at 516/checkcast at 521/astore 15 at 524, so its widget declaration must not enclose/shadow the search-loop declaration.',
      bytecode(5)
    ],
    limitations: ['The known normalized-String/List and option/widget local merges in this method are repaired from the saved bytecode. Original source local names and generics are not recoverable from erased descriptors alone; string2 and hHIICHROIRHHCIRCIIOCOOHICCRIOC distinguish recovered identities. Other methods retain pre-existing CFR variable/import/type collisions, including constructor lambda local naming; no whole-class attribution, compilation, execution or bytecode-equivalence proof was performed.']
  },
  {
    description: 'Replace the invalid fully qualified nested class declaration with cfr_renamed_0 matching its existing constructor. Update the outer gradient-factory construction, gradient-stop qualifiers and list type arguments to this alias while preserving inner stop name, sorting/interpolation, serialization and method bodies.',
    evidence: [
      `${inner(6)}.<init>(java.util.List,OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,boolean)V offsets 0-19 assigns gradient stops, interpolant and array/object flag unchanged.`,
      `${owner(6)}.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.google.gson.JsonObject,OOCOIOIHCHOOHHROIHHRIRHIOCCOHO):${owner(6)} new gradient-stop owners at offsets 68 and 174 are ${inner(6)}$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC; new gradient owner at 231 and constructor call 240 target ${inner(6)}. Full descriptors in dump.`,
      bytecode(6), `${evidenceRoot}/group-1-bytecode-6-inner.txt`
    ],
    limitations: [renameLimitation]
  },
  {
    description: 'Remove the illegal wildcard parameter type ? super E from a removeIf lambda and use an inferred lambda parameter; keep the predicate expression and surrounding waypoint removal operations unchanged.',
    evidence: [
      `${owner(7)}.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(java.util.UUID,boolean)Z offsets 39-59: flag branch, Set retrieval, UUID capture at 47, invokedynamic #22 at 48, Set.removeIf at 53.`,
      `${owner(7)}.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(java.util.UUID,CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)Z offsets 0-26: owner null check and UUID equals predicate preserved. Bootstrap #22 targets this predicate.`,
      bytecode(7), bootstraps(7)
    ],
    limitations: ['Lambda inference is syntax-checked only; obfuscated import collisions and the remainder of this class were not attributed.']
  },
  {
    description: 'Reconstruct the corrupted outer download/extract try/catch/finally from its exception table, replacing CFR detached finally and duplicated synthetic cleanup blocks with one equivalent finally. Retain onStart, unsupported-platform/HTTP early returns, request settings, streaming/progress, extraction, non-Windows permissions, exception reporting, disconnect/delete/completion cleanup, and post-cleanup callback. No network operation was executed.',
    evidence: [
      `${owner(8)}.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,java.nio.file.Path)V offsets 0-687: onStart 0-16; locals initialized 16-19; unsupported-platform branch 21-73 with cleanup 73-120; HTTP setup 121-224 and early-return cleanup 224-271; streaming/extraction/permissions 272-500.`,
      'Same method: successful cleanup 500-547, Exception handler/reporting 550-565 followed by cleanup 568-615, exceptional cleanup/rethrow 618-669, and shared post-finally callback 670-687. Exception table catches Exception for [21,73), [121,224), [272,500) at 550; finally catch-all targets 618 for those ranges and [550,568). These exclude cleanup itself. Original stream try-with-resources/suppressed-exception structure at 291-477 retained.',
      bytecode(8)
    ],
    limitations: ['Outer exception handling was structurally reconstructed rather than merely changing a token. Instruction branches and handler ranges were inspected, but no execution, recompilation or bytecode equivalence comparison was performed.']
  },
  {
    description: 'Replace malformed LambdaMetafactory descriptor text with a lambda invoking the exact captured-Optional static predicate. Replace ** break with break block8 to leave the outer metadata switch after successful hologram removal; remove the orphan CFR lbl118/break after the IOException handler return. All command actions/messages and other bodies retained.',
    evidence: [
      `${owner(9)}.OCOIRIOIHHHOOIRICRIOCRORIIOROI([Ljava/lang/String;)V invokedynamic #0 at offset 147 captures java.util.Optional; BootstrapMethods #0 resolves REF_invokeStatic ${owner(9)}.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(java.util.Optional,RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)Z; predicate offsets 0-19 use reference identity.`,
      'Same command method: successful remove message 1237-1278; goto 1283->1333->1418->1469 exits both switches and resumes metadata output. IOException handler 1286-1332 returns; the orphan source label following return has no executable branch role.',
      bytecode(9), bootstraps(9)
    ],
    limitations: ['This pre-existing unstructured CFR method still has undeclared/reused local identifiers and incompatible merged local types. Syntax repair preserves its bodies but does not make this class compilable or establish full switch/command parity.']
  },
  {
    description: 'Repair two width/height conditional methods and the renderer flag prelude: replace malformed CFR goto/boolean merge artifacts with short-circuit && booleans, and four malformed LambdaMetafactory expressions with bound CRROCOHOCHOCHHCOCRCRHCOROOIIIR method references. Preserve conditional evaluation order, receiver null-check timing, returned dimensions, and the remaining renderer body.',
    evidence: [
      `${owner(10)}.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ZLjava/lang/Object;F)F offsets 0-46: flag false 1->45, condition false 38->45, boolean local store 46; original result selection 48-82 retained.`,
      `${owner(10)}.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ZF)F offsets 0-36: flag false 1->35, condition false 28->35, boolean local store 36; original result selection 37-70 retained.`,
      `${owner(10)}.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,FFZ)V offsets 6-69: first conditional at 6-30; ifne 34->68 skips second; second conditional 37-61; true at 64, false at 68, store 7 at 69. Thus second flag is !first && secondCondition.`,
      'All four invokedynamic sites use BootstrapMethods #4: REF_invokeVirtual com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR:()Ljava/lang/Boolean; SAM ()Z. Bound method references preserve Objects.requireNonNull checks preceding the original invokedynamic sites.',
      bytecode(10), bootstraps(10)
    ],
    limitations: ['The rest of the pre-existing unstructured renderer still has undeclared/reused locals and merged incompatible types; only the malformed conditions and bootstrap expressions are repaired. Whole-method compilation and runtime rendering parity are unverified.']
  },
  {
    description: 'Remove the redundant empty static initializer forbidden in an interface; preserve executor field initialization, CPU-dependent thread count and all asynchronous interfaces.',
    evidence: [
      `${owner(11)}.<clinit>()V offsets 0-9: thread count helper at 0, Executors.newFixedThreadPool at 3, putstatic executor at 6 and return at 9. The complete behavior is already present in the executor field initializer.`,
      bytecode(11)
    ],
    limitations: []
  }
];

const parseArgs = [`${evidenceRoot}/Group1Parse.java`, ...sources.map(source => `${overlayRoot}/${source}`)];
const parseRun = cp.spawnSync('java', parseArgs, { encoding: 'utf8', maxBuffer: 10 * 1024 * 1024 });
fs.writeFileSync(`${evidenceRoot}/group-1-parse.txt`, parseRun.stdout + parseRun.stderr);
if (parseRun.status !== 0) throw Error(`Parse check failed: ${parseRun.stdout}${parseRun.stderr}`);
const passLines = parseRun.stdout.trim().split(/\r?\n/);
if (passLines.length !== 12 || passLines.some(line => !line.startsWith('PASS\t') || !line.endsWith('trees=1\terrors=0')))
  throw Error('Unexpected parse verification output');

let diff = '';
const files = sources.map((source, i) => {
  const original = fs.readFileSync(`${originalRoot}/${source}`);
  const recovered = fs.readFileSync(`${overlayRoot}/${source}`);
  const originalSha256 = hash(original);
  const expected = coverage.sourceCoverage.find(entry => entry.source === source).sha256;
  if (originalSha256 !== expected) throw Error(`Original source hash drift: ${source}`);
  const recoveredSha256 = hash(recovered);
  if (originalSha256 === recoveredSha256) throw Error(`No repair applied: ${source}`);
  const diffRun = cp.spawnSync('git', ['diff', '--no-index', '--no-ext-diff', '--', `${originalRoot}/${source}`, `${overlayRoot}/${source}`], { encoding: 'utf8', maxBuffer: 10 * 1024 * 1024 });
  if (diffRun.status !== 1) throw Error(`Diff failed for ${source}: ${diffRun.stderr}`);
  diff += diffRun.stdout;
  return {
    source, originalSha256, recoveredSha256, status: 'REPAIRED',
    repairs: [{ description: changes[i].description, evidence: changes[i].evidence }],
    parseStatus: { status: 'PARSED_WITHOUT_ERRORS', method: 'JavacTask.parse', sourceLevel: '25', trees: 1, errorDiagnostics: 0, attribution: false },
    limitations: [syntaxLimitation, ...changes[i].limitations]
  };
});
fs.writeFileSync(`${evidenceRoot}/group-1-source-changes.patch`, diff);
const report = {
  schema: 'source-repair-evidence-v1', group: 1,
  assignment: { coverage: coveragePath, originalErrorSources: 48, sorting: 'JavaScript Array.sort() on source strings (ordinal UTF-16)', selection: 'sortedIndex % 4 === 1', sortedIndices: sources.map((_, i) => 1 + i * 4) },
  originalSourceRoot: originalRoot, recoveredSourceRoot: overlayRoot,
  originalJar: { path: 'lunar-original.jar', sha256: hash(fs.readFileSync('lunar-original.jar')) },
  validation: { compiler: 'OpenJDK Temurin 25.0.4+7-LTS', command: ['java', ...parseArgs], exitCode: parseRun.status, sources: 12, parsedWithoutErrors: 12, attribution: false, originalClassesExecuted: false, log: `${evidenceRoot}/group-1-parse.txt`, sourceDiff: `${evidenceRoot}/group-1-source-changes.patch` },
  bytecodeCommands: sources.map((source, i) => ({ command: ['javap', '-c', '-p', '-s', '-classpath', 'lunar-original.jar', owner(i)], exitCode: 0, output: bytecode(i) })),
  files
};
fs.writeFileSync(`${evidenceRoot}/group-1.json`, JSON.stringify(report, null, 2) + '\n');
console.log(JSON.stringify({ group: 1, assigned: sources.length, repaired: files.length, unresolved: 0, parsedWithoutErrors: 12, originalSourceHashesUnchanged: true, evidence: `${evidenceRoot}/group-1.json` }, null, 2));
