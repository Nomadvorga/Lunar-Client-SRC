const fs=require('fs');
const path=require('path');
const crypto=require('crypto');
const root=path.resolve(__dirname,'../../../..');
const owned='decompiled/agent45-wave2/09-lighting-recovery';
const attempt=owned+'/attempt-01';
const build='fabric-mod/build/agent45-wave2/09-lighting-recovery/attempt-01';
const abs=p=>path.resolve(root,p);
const sha=b=>crypto.createHash('sha256').update(b).digest('hex');
const load=p=>JSON.parse(fs.readFileSync(abs(p),'utf8'));
const record=p=>({path:p,bytes:fs.statSync(abs(p)).size,sha256:sha(fs.readFileSync(abs(p)))});
const files=p=>fs.readdirSync(abs(p),{withFileTypes:true}).flatMap(e=>e.isDirectory()?files(p+'/'+e.name):[p+'/'+e.name]).sort();
function write(p,b){fs.mkdirSync(path.dirname(abs(p)),{recursive:true});fs.writeFileSync(abs(p),b);}
function json(p,o){write(p,JSON.stringify(o,null,2)+'\n');}
if(fs.existsSync(abs(owned+'/inventory.json')))throw Error('Final inventory already exists; refusing rewrite');
const original=load(attempt+'/evidence/original-closure.json');
const screen=load(attempt+'/evidence/admission-screen.json');
const receipts=load(attempt+'/evidence/invocations.json');
const provenance=load(attempt+'/evidence/source-provenance.json');
const strict8=load(attempt+'/evidence/strict-direct.json');
const strict21=load(attempt+'/evidence/strict-direct21.json');
const emitted8=load(attempt+'/evidence/emitted-direct.json');
const emitted21=load(attempt+'/evidence/emitted-direct21.json');
if(screen.admittedIdentityCount!==663||screen.overlaps.length)throw Error('Admission screening did not pass');
if(emitted8.count!==0||emitted21.count!==0)throw Error('Unexpected target emission; inspect before finalizing');
for(const s of [strict8,strict21])if(s.selected!==0||s.matched!==0||s.selected_scope_matches!==false||s.original_only_count!==17432||!s.errors.includes('no recompiled .class entries selected'))throw Error('Unexpected strict result');
const pinned=[...load(attempt+'/evidence/input-pins.json').files,...screen.files,...provenance.sources.flatMap(x=>[x.input,x.snapshot]),provenance.candidate];
const checks=pinned.map(before=>{const after=record(before.path);return {path:before.path,before_sha256:before.sha256,after_sha256:after.sha256,unchanged:before.sha256===after.sha256};});
if(checks.some(c=>!c.unchanged))throw Error('Protected input changed');
for(const c of original.classes){const p=attempt+'/original/'+c.entry;if(record(p).sha256!==c.sha256)throw Error('Original snapshot changed');}
json(attempt+'/evidence/preservation.json',{observed:new Date().toISOString(),checks,allUnchanged:true,qualification:'Current before/after hashes for listed inputs only; no whole-workspace or pre-orientation attestation.'});
const owner=original.owner;
const builder='com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const boundaries=[
  {owner,method:'<init>',descriptor:'()V',offsets:[10,12,16,19,27,29,33,37,42,45,53,55,58,59,62],sourceLines:[16,18],finding:'Constructor literal/argument order is fullBright=true; brightnessBoost=(Float 1, Float 1, Float 10); fullBrightToggle=(KEY_NONE,true). These are constructor operands, not a claim about downstream clamping or persistence.',javap:'javap-original-1.stdout.log:505-546'},
  {owner,method:'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',descriptor:'(L'+builder+';)V',offsets:[4,9,17,22,30,35,44,49,58,63,72,77],sourceLines:[104,118],finding:'Two option sections and four listener bindings: a noncapturing fullBright warning consumer; captured fullBright and brightnessBoost consumers that apply gamma; and a captured fullBrightToggle Runnable. No listener invocation or activation is proved.',javap:'javap-original-1.stdout.log:803-850'},
  {owner,method:'ICRHCICCICHRHRCCICOHIRRIRHRCRR',descriptor:'()V',offsets:[8,11,14,17,21,22,25,29],sourceLines:[115,117],finding:'Original private synthetic Runnable implementation negates the boxed fullBright value, invokes its Object setter at offset 25, then calls the apply helper at 29.',javap:'javap-original-1.stdout.log:891-921'},
  {owner,method:'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',descriptor:'(ZLjava/lang/Boolean;)V',offsets:[2,6,9,23,32,64,71],sourceLines:[52,64],finding:'Original private synthetic confirmation consumer writes the handled flag before inspecting the boxed response; rejection calls setEnabled(false), acceptance eventually calls the gamma helper, then the normal return path displays null. The flag and display sequencing are bytecode facts; screen-close dispatch and exception behavior of invoked providers are not established.',javap:'javap-original-1.stdout.log:1040-1094'},
  {owner:owner+'$1',method:'close',descriptor:'()V',offsets:[1,8,11,28,38,41],sourceLines:[68,74],finding:'Calls superclass close first. If handled=false it obtains the module-enabled handle and invokes setEnabled(false); on the normal path it then resets handled=false. No finally/exception handler protects the reset. Thus close does not repeat disable after a normally completed handled response while the flag remains true; no runtime ordering is asserted.',javap:'javap-original-0.stdout.log:80-110'}
];
json(attempt+'/evidence/bytecode-boundaries.json',{schema:'task09-static-boundaries-v1',originalJar:record('lunar-original.jar'),source:provenance.candidate,boundaries,confidence:'Exact descriptors/instruction offsets from saved static javap, corroborated by original-name CFR source. No target loading or execution.',remainingUnknowns:['Actual confirmation-screen close dispatch and runtime ordering','Provider exception and second-override restoration behavior','Whether the original client activates these settings/listeners','Dependency completeness and source compilability after namespace repair']});
const compile21=receipts.find(r=>r.label==='javac-direct21');
const compile8=receipts.find(r=>r.label==='javac-direct');
const toolClasses=files(build+'/verifier-tool').filter(p=>p.endsWith('.class')).map(p=>({...record(p),entry:p.slice((build+'/verifier-tool/').length)}));
const strictSummary=s=>({selected:s.selected,matched:s.matched,mismatched:s.mismatched,unresolved:s.unresolved,original_missing:s.original_missing,original_only_count:s.original_only_count,errors:s.errors,selected_scope_matches:s.selected_scope_matches,whole_original_jar_proven:s.whole_original_jar_proven});
const result={
  schema:'agent45-wave2-task09-result-v1',task:'09-lighting-recovery',status:'BLOCKED_NATIVE_LIGHTING_SETTINGS_OWNER',
  selectedScope:'One original-name LIGHTING settings/lifecycle owner and its entire two-class owner$ closure; no generic renderer/shader-provider recovery.',
  originalJar:record('lunar-original.jar'),originalClasses:original.classes.map(c=>({entry:c.entry,sha256:c.sha256,bytes:c.bytes,major:c.major,minor:c.minor,methodCount:c.methods.length})),
  admissionBaseline:{path:'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json',admittedIdentityCount:663,overlaps:[],screen:record(attempt+'/evidence/admission-screen.json')},
  source:provenance.candidate,sourceChanges:[],sourceRecoveryComplete:false,
  sourceQualification:'Original-name unmodified CFR navigation fork, grounded against original disassembly; not a compiled recovery and not an original-source-text identity claim.',
  compilers:[{version:'javac 1.8.0_492',exit:compile8.exit,arguments:compile8.arguments,role:'Failed initial hypothesis: target and imported dependency version 61 unsupported by compiler 52.'},{version:'javac 21.0.11',release:17,exit:compile21.exit,arguments:compile21.arguments,role:'Corrected version-compatible hypothesis; 9 attribution/namespace/dependency errors.'}],
  emittedTargetClasses:[],targetCompilerInvocations:2,strictComparatorInvocations:2,
  strict:{policy:strict21.policy,direct8:{...strictSummary(strict8),report:record(attempt+'/evidence/strict-direct.json')},direct21:{...strictSummary(strict21),report:record(attempt+'/evidence/strict-direct21.json')}},
  blockers:[
    {kind:'JAVA_CLASS_PACKAGE_COLLISION',sourceLines:[4,10,104,89],evidence:attempt+'/evidence/javac-direct21.stderr.log',detail:'A class has the same binary name as a package prefix (including module-category enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC); imported event, builder and other module types consequently resolve as classes or cannot resolve.'},
    {kind:'MISSING_CLASSPATH_TYPES',identities:['io/netty/buffer/ByteBuf','com/moonsworth/lunar/RHRIIIOICIOOICOHOIHHIIRORHORIR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'],sourceLines:[52,80],detail:'The original JAR alone is insufficient for javac overload/type attribution. No source stubs or substitute providers were introduced.'},
    {kind:'UNRESOLVED_INHERITED_CONTRACT',sourceLines:[14,104],detail:'javac also reports missing abstract RRHOIIORCCIIIOHRICCCOIRCCORIII() and a generic return-type conflict. These may depend on the preceding namespace/attribution failures; no method bodies were invented.'},
    {kind:'ORIGINAL_SYNTHETIC_IDENTITIES_UNPROVEN',detail:'The original owner declares 12 synthetic implementation methods and its anonymous subclass has captured field IHHORHOOCCOOIOOHRCHIHCOIHHIOOH. The lambda/anonymous CFR syntax does not itself certify preservation of those generated identities. No actual mismatch is claimed because compilation emitted nothing.'}
  ],
  newProof:{recoveredIdentities:0,strictMatches:0,admissions:0,staticBoundaryEvidence:record(attempt+'/evidence/bytecode-boundaries.json'),statement:'No new recovery/equivalence proof. New bounded evidence records non-admission, complete original closure, bytecode-level settings/confirmation boundaries and reproducible compiler blockers.'},
  proofLimits:['No target/client/native/library/service execution, JVM loading, reflection or runtime activation tests','No transformation, namespace aliasing, source method invention or oracle weakening','No Fabric behavior, tools, admissions, sealed candidate or other worker files modified','No original-source-text identity, standalone build, full-client parity or readiness claim','Both strict runs selected zero classes and failed; zero mismatches is not a passing result','Initial admission-screen driver failed twice before measurement; both failures and source snapshots are retained'],
  nextAction:'Supply hash-pinned repository-local dependency inputs for the two missing types; use the existing CompilationNamespaceView tooling in a new owned attempt to resolve only demonstrated class/package collisions with an auditable inverse identity map. Re-evaluate inherited contracts, preserve original synthetic names/flags and the complete owner+$1 closure, then compile and rerun the unchanged full emitted-scope strict comparator. Do not reconstruct generic shader or renderer providers assigned to task37.',
  evidence:{invocations:record(attempt+'/evidence/invocations.json'),provenance:record(attempt+'/evidence/source-provenance.json'),preservation:record(attempt+'/evidence/preservation.json'),toolEmissions:toolClasses},
  commandsActuallyRun:[
    {command:'node '+attempt+'/workflow.cjs inspect',exit:1,stage:'Initial overinclusive admission-reference screen, count 674'},
    {command:'node '+attempt+'/workflow.cjs inspect',exit:1,stage:'Schema correction omitted accepted/rows arrays, count 644'},
    {command:'node '+attempt+'/workflow.cjs inspect',exit:0,stage:'Explicit admitted rows, union 663, zero overlaps'},
    {command:'node '+attempt+'/workflow.cjs measure',exit:0,stage:'Driver completed; individual child failures preserved'},
    {command:'node '+attempt+'/workflow.cjs measure21',exit:0,stage:'Driver completed; individual child failures preserved'},
    ...receipts
  ],
  changedFilesInventory:owned+'/inventory.json',wholeClientReadiness:'UNKNOWN'
};
json(owned+'/result.json',result);
const originalList=original.classes.map(c=>'- `'+c.entry+'`\n  SHA-256 `'+c.sha256+'`; '+c.bytes+' bytes; major '+c.major+'; '+c.methods.length+' methods.').join('\n');
const report=`# Task09: native LIGHTING settings owner recovery attempt

**Status: BLOCKED_NATIVE_LIGHTING_SETTINGS_OWNER. No new recovery or equivalence proof.** Two original identities were selected; neither is in admissions-016's 663-identity union. Both target compiler attempts failed and emitted **zero classes**. Both unchanged strict comparator runs rejected the empty selection (exit 1). Nothing was admitted.

## Scope and original identities

This bounded attempt owns only \`${owned}/\` and \`${build}/\`. It selected the native LIGHTING settings/lifecycle owner and its complete anonymous confirmation subclass closure. Generic renderer and shader providers remain dependencies, outside this recovery. The source still contains its existing calls to those providers.

Original JAR SHA-256: \`${result.originalJar.sha256}\`.

${originalList}

The original owner has four fields and 20 methods, including 12 ACC_SYNTHETIC implementations; its anonymous helper has one synthetic captured-outer field and two methods. Original-name sources were forked from both raw and readable CFR navigation trees. The compiler source SHA-256 is \`${provenance.candidate.sha256}\`; no candidate wording or method-body changes were made. It remains a navigation-source candidate, not a recovered compiled source unit. The archive closure, descriptors, attribute hashes and byte counts are in \`attempt-01/evidence/original-closure.json\`.

## Measurements and exact emissions

| Measurement | Exit | Target classes emitted / selected | Meaning |
| --- | ---: | ---: | --- |
| JDK 8 javac 1.8.0_492 | 1 | 0 emitted | Initial compiler unsuitable for classfile major 61; also reports package clash. |
| Unchanged strict, direct JDK 8 output | 1 | 0 selected | Rejected: no recompiled .class entries selected. |
| JDK 21 javac 21.0.11, --release 17 | 1 | 0 emitted | Nine namespace, attribution and dependency errors. |
| Unchanged strict, direct Java 17 output | 1 | 0 selected | Rejected: no recompiled .class entries selected. |

**Precise emitted target class list: [] for both attempts.** The verifier's own compiler emissions are listed separately, with hashes, under \`result.json:evidence.toolEmissions\` and the complete file inventory; they are not target recoveries. Both strict reports retain all 17,432 original-only entry names, zero matches, zero selected mismatches and the explicit empty-selection error. Zero mismatches here is not a passing scope.

Exact compiler inputs/options and every native child argv, cwd, start/end time, numeric exit and stdout/stderr file are in \`attempt-01/evidence/invocations.json\` and the individual \`*.command.json\` / logs. Both javacs used -proc:none -implicit:none -g:none -encoding UTF-8, a separate empty sourcepath and the original JAR as the only classpath input. The corrected compiler also used --release 17. The source was not implicitly supplemented. The unchanged verifier source is hash-pinned, explicitly compiled once under JDK 21 --release 17, then run twice only against the two isolated output directories.

## Precise blockers and source fidelity limits

The version-correct diagnostics are in \`attempt-01/evidence/javac-direct21.stderr.log\`:

- Source line 4: the native module-category class has the same name as the package prefix; event/builder/other module paths at lines 10, 104 and 89 subsequently fail resolution.
- Lines 52 and 80: classfiles for \`io.netty.buffer.ByteBuf\` and \`com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO\` are missing from this classpath.
- Lines 14 and 104: abstract RRHOIIORCCIIIOHRICCCOIRCCORIII() and a generic return conflict remain unresolved. It is not established whether these persist after namespace/dependency repair. No guessed implementations were added.
- The original anonymous captured field is named IHHORHOOCCOOIOOHRCHIHCOIHHIOOH, with ACC_FINAL|ACC_SYNTHETIC, rather than an identity certified by CFR's enclosing-instance syntax. Twelve original synthetic implementation names/flags are likewise explicit bytecode requirements. No generated-name mismatch is claimed without actual emission.

The reusable existing \`decompiled/roundtrip-candidates/compiler-namespace-view/README.md\` and unchanged CompilationNamespaceView source were inspected. No namespace transform or inverse restore was run, and no new shader/renderer provider or dependency stub was built. The JDK 8 hypothesis is retained as a failed attempt; it is not evidence against Java 17 compilability.

## Original-Code boundaries recorded

\`attempt-01/evidence/bytecode-boundaries.json\` carries full owner names, descriptors, offsets and navigation-source line ranges. The saved full javap evidence confirms:

- Constructor ()V operands at offsets 10-62: fullBright=true; brightnessBoost Float arguments 1,1,10; fullBrightToggle KEY_NONE,true. These do not prove downstream range interpretation or persistence.
- The settings-builder method binds two sections and four listeners at offsets 4-77; the keybind Runnable's original synthetic implementation negates fullBright, invokes its setter at 25, and applies gamma at 29.
- The original private synthetic confirmation consumer CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ZLjava/lang/Boolean;)V sets the handled flag at 2 before reading the response at 6; rejection invokes setEnabled(false) at 23; normal acceptance reaches the apply helper at 64; its normal continuation displays null at 71.
- The anonymous helper's close()V calls superclass close at 1, checks the handled flag at 8/11, conditionally disables at 28, then resets the flag at 38 on the normal path. There is no finally/exception handler protecting that reset. This resolves a bounded original close/callback-flag relationship, not runtime dispatch or exception behavior of providers.

Prior guides described gamma and confirmation behavior in source terms. This attempt adds pinned original-class closure and exact Code offsets for the selected settings and confirmation helper, while leaving previous-gamma ownership, second-override restoration, world-transition ordering and activation unproved. The original source remains unchanged.

## Provenance, failures and preservation

Two admission-screen driver failures preceded the compiler measurements: 674 overinclusive referenced names, then 644 names after two manifest schemas were initially omitted. The final screen follows explicit admission predecessor/baseline/contribution records, checks available reference hashes, reads only declared accepted class rows, and reconstructs exactly 663 identities with zero selected overlap. Both initial driver sources and the precise diagnostics/exits are retained. Those two failure stderr records are transcript-derived, not independent raw-stream captures. No target compiler or comparator ran during either failed screen.

\`attempt-01/evidence/input-pins.json\` records original JAR, compiler launchers, verifier source and orientation inputs. \`preservation.json\` rehashes every listed protected input, admission-manifest input and source after measurement; all listed hashes are unchanged. Pins follow initial orientation reads, so no retrospective pre-read guarantee is claimed. This is not a whole-workspace change audit.

All created files are enumerated with SHA-256 and sizes in \`inventory.json\`, including the permitted isolated build outputs. The inventory excludes only itself. Root \`REPORT.md\` and \`result.json\` are the handoff. Commands actually run, native commands and compiler diagnostics are retained in the result/evidence; no existing successful native call was replayed. No nested agent, network, Git mutation, client, recovered target class, native library or service was launched. No Fabric behavior, shared tool, admission, sealed candidate or other worker tree was changed.

## Next action and proof limit

${result.nextAction}

No source-text identity, JVM verification/linkage, runtime parity, standalone build or whole-client readiness is established. **Recovered identities: 0; strict matches: 0; admissions: 0. Whole-client readiness: UNKNOWN.**
`;
write(owned+'/REPORT.md',report);
const inventory={schema:'agent45-wave2-task09-owned-files-v1',selfExcluded:owned+'/inventory.json',scope:[owned,build],files:[...files(owned),...files(build)].map(record)};
json(owned+'/inventory.json',inventory);
// Read back every owned artifact after all writes, including JSON structure and the reports.
for(const f of inventory.files)if(record(f.path).sha256!==f.sha256)throw Error('Owned file readback mismatch '+f.path);
const finalResult=load(owned+'/result.json');
if(finalResult.status!==result.status||!fs.readFileSync(abs(owned+'/REPORT.md'),'utf8').includes('Recovered identities: 0'))throw Error('Report/result readback failed');
console.log(JSON.stringify({status:finalResult.status,report:record(owned+'/REPORT.md'),result:record(owned+'/result.json'),inventory:record(owned+'/inventory.json'),inventoriedFiles:inventory.files.length,targetClassesEmitted:0,strictMatches:0,protectedInputsUnchanged:checks.length},null,2));
