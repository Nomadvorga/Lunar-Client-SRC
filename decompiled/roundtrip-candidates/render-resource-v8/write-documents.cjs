// Final protection capture and matching documents; retained data only.
const c=require('./common.cjs');
const {fs,path,ROOT,OWN,BUILD,EVIDENCE,abs,rel,hash,json,write,walk}=c;
if(fs.existsSync(path.join(OWN,'inventory.json'))||fs.existsSync(path.join(OWN,'RESULT.md')))throw Error('No document replay');
const a=json(path.join(OWN,'acceptance.json')),assembly=json(path.join(EVIDENCE,'handoff-assembly-checks.json')),build=json(path.join(EVIDENCE,'build-archive.json'));
const before=json(path.join(EVIDENCE,'input-before.json')),key=p=>abs(p).toLowerCase().replaceAll('\\','/'),seen=new Map(),pairs=[];
for(const b of before){const resolved=abs(b.resolved_path||b.path),k=key(resolved),h=hash(resolved);if(seen.has(k)&&seen.get(k)!==b.sha256)throw Error('Conflicting protected path alias '+b.path);seen.set(k,b.sha256);if(h!==b.sha256)throw Error('Protected input changed '+b.path);const node=/[\\/]node\.exe$/i.test(resolved);pairs.push({path:b.path,resolved_path:resolved,normalized_windows_path:k,before_sha256:b.sha256,before_observed_utc:b.observed_utc,before_recorded_role:b.role,before_bytes:b.length,after_sha256:h,after_observed_utc:new Date().toISOString(),after_bytes:fs.statSync(resolved).size,unchanged:true,timing_classification:node?'environment observation before target hypotheses; Node was already running to capture itself':'genuine before-consumption observation paired with current after observation',before_first_node_execution_guaranteed:false,protection_group:key(resolved).startsWith(key(OWN))?'owned-generated':key(resolved).startsWith(key(BUILD))?'owned-build-generated':'external-or-preexisting',ephemeral_build_preservation:key(resolved).startsWith(key(BUILD))?{archive:build.archive.path,member:path.relative(BUILD,resolved).replaceAll('\\','/')}:null});}
const helpers=walk(OWN).filter(p=>c.path.dirname(p)===OWN&&p.endsWith('.cjs'));
const afterOnly=helpers.map(p=>({path:rel(p),sha256:hash(p),bytes:fs.statSync(p).size,observed_utc:new Date().toISOString(),role:'terminal-helper-version-only',before_execution_guarantee:false}));
const genuine=pairs.filter(r=>!r.timing_classification.startsWith('environment observation'));
write(path.join(OWN,'protected-hashes.json'),{schema:'protected-input-before-after-v1',date:'2026-11-30',input_before:rel(path.join(EVIDENCE,'input-before.json')),input_before_sha256:hash(path.join(EVIDENCE,'input-before.json')),observations:pairs.length,unique_resolved_windows_paths:seen.size,unchanged_pairs:pairs.length,genuine_before_consumption_pairs:genuine.length,already_running_node_environment_pairs:pairs.length-genuine.length,genuine_external_or_preexisting_pairs:genuine.filter(r=>r.protection_group==='external-or-preexisting').length,genuine_owned_generated_pairs:genuine.filter(r=>r.protection_group!=='external-or-preexisting').length,conflicting_aliases:[],pairs,after_only_observations:afterOnly,timing_limits:'Input-before timestamps and recorded roles are preserved. Node was already executing when its own executable was pinned, so that pair does not establish before-first-Node-execution protection. Terminal helper pins cannot retrospectively attest every earlier helper version. Target compiler source snapshots, command argv, actual exits and stage hashes remain independently bound. UTC observations can fall on the preceding calendar date relative to the stated local work date.'});
const protection=json(path.join(OWN,'protected-hashes.json'));
const commands=json(path.join(EVIDENCE,'command-index.json'));
const dep=json(path.join(EVIDENCE,'dependency-inputs.json')),namespace=json(path.join(EVIDENCE,'namespace-audit-retention.json'));
const bridge=json(path.join(EVIDENCE,'namespace-source-provenance.json'));
const captures=json(path.join(EVIDENCE,'h1-captured-native-audit.json')),names=json(path.join(EVIDENCE,'h3-synthetic-native-audit.json'));
const ord=a.classes.filter(r=>r.classification==='ordinary'),adapt=a.classes.filter(r=>r.classification==='adapted');
const entryTable=rows=>['| Exact accepted class entry | Accepted stage |','| --- | --- |',...rows.map(r=>'| `'+r.entry+'` | `'+r.accepted_stage+'` |')].join('\n');
const unitTable=['| Exact source owner | Complete closure | Classification |','| --- | --- | --- |',...a.units.map(u=>'| `'+u.owner+'` | '+u.expected.length+'/'+u.accepted.length+' | '+u.classification+' |')].join('\n');
const text=`# Render/resource recovery v8 — original agent9 of15

Date: 2026-11-30. Result: **15 new ordinary identities + 5 new adapted identities = 20 distinct identities in 19 complete source units**. There are **14 wholly ordinary units, four wholly adapted units, one mixed unit, zero partial units and zero unaccepted selected units**. All complete closures are absent from the frozen 449-identity index and the separate 92 historical holders. These are owned manual selected-scope results; the authentic coordinator was not invoked and no shared manifest or coordinator report was fabricated.

The frozen checkpoint is \`f6236bd3d781cfab851946397d3eccfc41320677\`, with 251 ordinary and 198 adapted identities. Concurrent v8 work is excluded from this baseline. This assignment contributes 20 new identities relative to that baseline; cycle-wide deduplication and aggregation remain the coordinator's responsibility.

## Exact accepted ordinary identities

Ordinary means unchanged javac output from unchanged raw Java bytes. Fourteen complete units were independently recompiled through the one optional newly registered owned passing subset: **14 MATCH / 0 MISMATCH / 0 UNRESOLVED**, javac exit 0. Each byte stream is identical to its H1 raw output. The fifteenth ordinary identity is the image interface outer class from the successful complete H1 compiler scope; its anonymous class requires adaptation, so that source unit is mixed. The outer was excluded from the wholly ordinary subset and does not make its two-class unit ordinary.

${entryTable(ord)}

## Exact accepted adapted identities

Adapted excluding ordinary means a strict match established after candidate-only namespace/member identity restoration and/or generic dead-frame-local pruning. The stages below supply five new adapted identities; ordinary controls in their larger comparison scopes are not counted twice.

${entryTable(adapt)}

\`acceptance.json\` records each exact original/candidate SHA, accepted archive member, strict report SHA, source/compiler-input SHA, actual source snapshot, source archive, compiler spec, complete source owner and source repair. \`evidence/classes/accepted-union.zip\` assembles these 20 exact already-gated byte streams with SHA-256 \`${a.accepted_archive.sha256}\`. This union is a preservation artifact with inherited per-class strict gates, not a newly compiled single scope or an additional oracle run.

## Complete source ownership

${unitTable}

The image interface's anonymous \`$1.class\` is retained in full. Its outer is an individual ordinary identity and its anonymous implementation is adapted; together they form one complete mixed unit. All other closures contain one class. Selected work includes image/texture bridge contracts, format enums, decoded texture data, ByteBuffer/IntBuffer image wrappers, atlas/texture handles, the texture binder, stencil resource support and a GL function-provider factory. Math/transform and HUD owners were left to their assigned agents.

Three additional owners were excluded before target compilation because the unchanged strict oracle does not support their original type-annotation attributes. They are not measured oracle UNRESOLVED results, partial selected units, or acceptances:

${a.preflight_exclusions.map(u=>'- `'+u.owner+'` — original '+[...new Set(u.unsupported.map(r=>r.attribute))].join(', ')).join('\n')}

Their complete original closure/header facts and raw-source hashes remain in \`evidence/selection.json\`. Known v7 image-helper missing-constant-pool pruning and framebuffer/switch failures were read as saved exclusions and never replayed. No constant-pool insertion bypass, unsupported-attribute stripping or shared-source repair was attempted.

## Compiler hypotheses and retained failures

| Scope | Source units / emitted classes | javac exit | Raw strict MATCH / MISMATCH / UNRESOLVED | Subsequent result |
| --- | --- | --- | --- | --- |
| H1: raw semantics with explicit namespace spelling bridge | 19 / 20 | 0 | 15 / 5 / 0 | Inverse and captured-name stages each 15 / 5 / 0; complete 17-unit pruning scope 18 / 0 / 0 |
| H2: source-backed decoded-texture equals tail | 1 / 1 | 0 | 0 / 1 / 0 | Inverse 0 / 1 / 0; pruned 1 / 0 / 0 |
| H3: source-backed binder branch-local assignments | 1 / 1 | 0 | 0 / 1 / 0 | Inverse and exact synthetic-name restoration each 0 / 1 / 0; pruned 1 / 0 / 0 |
| Optional final ordinary subset | 14 / 14 | 0 | 14 / 0 / 0 | Untouched javac output, byte-identical to fourteen H1 raw classes |

Budget consumed: **three materially new target compiler hypotheses plus one optional newly registered complete passing subset**. The optional subset's real owned registration is \`evidence/final-ordinary-registration.json\`. It is manual registration, not an authentic coordinator batch. No additional target compile or measurement was run for handoff assembly.

H1's namespace dependency view uses **620 aliases**. Four qualified code identifiers changed through the explicit source bridge; semantic source changes were zero at H1. The original selected Java and compiler-input Java are both preserved. The all-class namespace view contains 17,432 original classes, with 1,178 resources/directories omitted, zero flag changes and per-entry canonical forward/inverse identity. All 17,432 class byte streams changed through ASM normalization; this view is a compiler aid, not a runtime artifact or ordinary output. Its SHA is \`${namespace.summary.viewJarSha256}\`, config SHA \`${hash(path.join(EVIDENCE,'namespace-config.json'))}\`; its complete ${namespace.complete_readback_rows}-row native audit is preserved in the full build archive.

Candidate inverse mapping retained every output: H1 has 20 changed byte streams (two type-restored, eighteen reserialization-only); H2 has one reserialization-only stream; H3 has one type-restored stream. These are never mislabeled untouched javac output. Native audits establish exact canonical inverse gates and zero flag changes for each class.

The anonymous IntBuffer wrapper needed three final synthetic captured-field identities restored, supported by the saved constructor PUTFIELD identities, width/height getters and alpha reads. The unchanged candidate-only captured-field tool changed ${captures.classes.filter(r=>r.byteIdentical===false).length} class and retained ${captures.classes.filter(r=>r.byteIdentical===true).length} byte-identical controls. Its raw constant-pool/declaration gate, full normalized forward/inverse gates and per-class hashes are preserved; no original code, frames or metadata were transformer inputs. The outer interface remains ordinary only through its raw H1 bytes.

H2 replaces the decoded-texture equals method's direct array-comparison return with an explicit false branch followed by true. The saved original instructions show that branch/return shape; the H1 instruction differences disappear in H2. H3 replaces the binder's outer dynamic/nondynamic ternary with explicit branch-local assignments, retaining the inner ternary and lambda body. Saved original instructions require the branch-local stores and jump. The unchanged candidate-only synthetic-name tool then restores the unique private static synthetic same-descriptor lambda method and its typed bootstrap handle; ${names.classes.length} class is changed. Exact before/after source edits, full source snapshots, bytecode justification and javap output are retained in both repair records and logs.

Candidate-only dead-frame-local pruning changed three of eighteen H1-ready classes (**12 frames / 37 slots**, fifteen byte-identical controls), one H2 class (**26 / 89**) and one H3 class (**4 / 6**): **five changed classes, 42 frames and 132 slots** overall. Each saved native report establishes idempotence and unchanged non-StackMap bytes. Admission required complete closures with only residual StackMapTable differences; original frames, code, target hierarchy execution and COMPUTE_FRAMES were not used. The unchanged independent oracle then supplied the passing structural gates.

All earlier raw/inverse/name mismatches remain archived and reported. One initial pruner snapshot setup invocation rejected an evidence-directory destination (exit 2); the wrapper exited 1 before the transform ran. Its command, logs, numeric exits, complete input class copies and exact failed helper are saved. A distinct corrected \`h1-ready\` invocation uses the tool-required scope-prefixed build paths and succeeds. No receipt was overwritten. The static handoff assembler also initially counted \`bootstrap-strict\` as an oracle invocation and exited 1 after writing its build archive and stage lineage. Its exact helper and observed error/exit are saved. The corrected static resume fully read back and reused those outputs; it reran no compiler, oracle or transform.

Early comparison wrappers looked for a nonexistent \`report.summary\` field, so some original outcome/selected files omit summary numbers. Full oracle top-level counts, selected results, differences, errors and limits are intact. \`evidence/stage-lineage.json\` supplies the actual top-level summaries without altering those historical receipts. Supplemental fact files retain every selected full difference, including facts beyond the oracle's bounded diagnostic display.

## Genuine inputs and exact invocations

Original archive SHA-256: \`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441\`. Unchanged strict oracle SHA-256: \`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991\`. Policy remains \`resolved-class-structure-v1\`; target classes were never loaded or executed.

The new exact dependency view contains **${dep.entry_count} genuine unchanged class entries**, SHA-256 \`${dep.sha256}\`. All 2,953 admitted v7 entries were rechecked against their exact local donors, owners and hashes. The only added entry is \`com/moonsworth/lunar/ichor/util/RRHICHRIRRRCORIIIOICHIOIROCCRO.class\`, the genuine provider-factory annotation. The local Genesis donor remains \`bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0\`. Full provenance rejects collisions, duplicate paths and ambiguous multi-release choices; the six previously ambiguous LWJGL owners remain excluded. No unqualified whole donor, fabricated stub, annotation or supplier was appended.

Installed Temurin JDK 17.0.19+10 supplies javac/java/javap. Target flags are \`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8\`, with explicit empty sourcepath and explicit source filenames. JDK binaries, modules/release inputs, exact ASM 9.8 archives and unchanged generic tool sources are pinned. Node v22.22.3 supplies only inert-byte orchestration. Unchanged generic tools are CompilationNamespaceView, RestoreCapturedFieldNames, RestoreSyntheticMethodNames and PruneDeadFrameLocals. The prior sealed FactExport helper is read-only supplemental comparison code; the v7 common import provides only ZIP/CRC/class-header inspection. No historical target trial or generic fixture was replayed.

\`evidence/command-index.json\` binds **${commands.count} actual spawned measurement processes**: four target compilations (three hypotheses plus the optional subset), three offline-tool bootstraps, twelve strict comparisons, twelve supplemental comparisons, four javap inspections, one namespace build, three inverse namespace restores, one captured-field restore, one synthetic-method restore, four frame snapshots (one setup rejection), three frame transforms and two version queries. Every executable, actual argv/expanded arguments, working directory, input SHA, numeric exit, stdout/stderr hash and observed UTC time is retained. Actual UTC timestamps are preserved even when their calendar date is November 29 relative to the November 30 local work date.

The target/preparation top-level commands were \`prepare.cjs\`, \`namespace.cjs\`, \`compile.cjs\`, \`inverse.cjs\`, \`adapt.cjs\` (exit 1 at the saved setup rejection), \`recover-prune-setup.cjs\`, \`h2.cjs\`, \`h3.cjs\` and \`final-ordinary.cjs\`, each run once through Node in this owned tree. The failed static \`finish-evidence.cjs\` was resumed with \`--resume-static\`; \`write-documents.cjs\` and \`seal.cjs\` are final retained-byte assembly/validation only. These are provenance, not instructions to replay sealed work. Ad hoc diagnostic reads/hashes are not misrepresented as measured target invocations.

## Durable evidence, protection and seal

Every compiler source snapshot and every emitted class stage is preserved in checked ZIPs, including failed/mismatching stages, pure reserialization, captured-name/pruner no-ops and the abandoned setup input. The full owned build snapshot contains **${build.files.length} files**, all completely read back, with SHA-256 \`${build.archive.sha256}\` at \`evidence/classes/complete-build-snapshot.zip\`. It includes all class bytes, tool classes, compiler copies, namespace view/audits, reports and pruner snapshots. \`evidence/build-archive.json\` maps each ephemeral build path to its exact durable member; no build byte is silently omitted and no loose class file is needed in the durable handoff.

Static assembly passed **${assembly.passed} checks** over frozen exclusions, complete closures, class/source/archive bindings, exact reports, native audit gates, invocation receipts and final counts. Final terminal validation is saved separately in \`evidence/terminal-validation.json\`; it reads retained artifacts and performs no target execution or oracle replay.

\`protected-hashes.json\` contains **${protection.unchanged_pairs} unchanged before/after pairs at ${protection.unique_resolved_windows_paths} unique resolved Windows paths**: ${protection.genuine_before_consumption_pairs} genuine before-consumption observations (${protection.genuine_external_or_preexisting_pairs} external/pre-existing and ${protection.genuine_owned_generated_pairs} owned generated inputs), plus one separately identified already-running Node environment observation. The Node observation occurred before the target hypotheses but cannot prove before-first-Node-execution protection. All observation times and recorded roles remain explicit. Terminal helper versions are separately after-only; they do not retrospectively attest every earlier helper version. The exact failed helper versions, compiler snapshots, immutable specs, actual argv and stage hashes provide their stated narrower provenance.

\`inventory.json\` is written last and contains every durable owned artifact plus the matching new \`fabric-mod/docs/deobfuscation/roundtrip/render-resource-v8.md\`, using repository-relative forward-slash paths, sizes and SHA-256. Only the inventory itself is excluded. Ephemeral build files are represented by the exact complete durable archive and its member index, not loose terminal rows. Conflicting aliases fail closed. The terminal inventory SHA is reported separately after a read-only rehash. No writes follow the seal, and **no background mutations remain**.

No Git commands or mutations, delegation, downloads, target loading, client execution, native/GL/browser execution, shared-tool edits, prior sealed edits, raw/readable edits, runtime edits or another active assignment's edits occurred. The coordinator retains sole Git publication authority. Historically unavailable configuration inverse audits remain unavailable and unverified; no replacement evidence was invented.

The claim is resolved class structure only. It does **not** establish source-text identity, a whole-client build, JVM type-flow verification, dependency/runtime closure, general behavior, native/resource/pixel parity, GL correctness or Fabric integration. No readiness percentage or time forecast follows from these counts.
`;
const doc=abs('fabric-mod/docs/deobfuscation/roundtrip/render-resource-v8.md');
if(fs.existsSync(doc))throw Error('Matching document already exists');
fs.writeFileSync(path.join(OWN,'RESULT.md'),text);fs.writeFileSync(doc,text);
console.log(JSON.stringify({result:rel(path.join(OWN,'RESULT.md')),matching_document:rel(doc),matching_bytes:hash(path.join(OWN,'RESULT.md'))===hash(doc),protected_pairs:protection.unchanged_pairs,genuine_before_consumption_pairs:protection.genuine_before_consumption_pairs,unique_windows_paths:protection.unique_resolved_windows_paths,after_only_helpers:afterOnly.length}));
