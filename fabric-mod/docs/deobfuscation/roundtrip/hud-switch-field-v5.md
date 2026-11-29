# HUD switch field v5: two resolved identities, five-class closure

November 29, 2026. The saved layout source unit now has a **complete five-class passing adapted closure: 5 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 original-missing** under the unchanged `resolved-class-structure-v1` verifier. This resolves **two new class identities**, L and L$1, and establishes **one newly complete source unit**. The three previously passing nested classes remain duplicates and are not counted as new gains. There are **zero new ordinary identities**.

The old `decompiled/roundtrip-candidates/hud-editor-v5/` tree and `hud-editor-v5.md` remain sealed and unchanged. This follow-up does not edit their earlier layout failure. All new artifacts are under `decompiled/roundtrip-candidates/hud-switch-field-v5/` and this new roundtrip document.

## Complete source unit and accounting

```text
L = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

Append the suffixes exactly as shown; L denotes the full original binary owner above.

| Selected entry | Saved status | New strict status | Accounting |
| --- | --- | --- | --- |
| `L$1.class` | MISMATCH | MATCH | **new adapted identity** |
| `L$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | MATCH | MATCH | duplicate individual match |
| `L$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` | MATCH | MATCH | duplicate individual match |
| `L$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | MATCH | MATCH | duplicate individual match |
| `L.class` | MISMATCH | MATCH | **new adapted identity** |

Exact newly resolved adapted entries:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$1.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class
```

Exact duplicate prior individual MATCH identities:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
```

The source snapshot SHA-256 is `cae0692eba663f3a41af2dc9003d5474c6e7b55c5f6b3af1646dfe962dca2441` (18,628 bytes). It is copied byte-for-byte from the sealed final candidate and agrees with the saved trial-02 compiler source snapshot. Its path is `inputs/hud-editor-v5/sources/<L>.java`. The emitted closure contains exactly the outer class, synthetic switch helper, enum, spacer and alignment wrapper; no nested or synthetic output was excluded. Main may promote this complete adapted source unit using the explicit adaptation chain and all-five strict evidence in `hud-switch-field-v5.json`. The three nested classes' former individual matches alone did not justify that promotion.

## Saved-byte carry and adaptation chain

`evidence/extraction-no-replay.json` pins the sealed upstream inventory, source/compiler snapshots, saved complete strict report, archive and all five class hashes. The historical input archive is `inputs/trial-02-pruned.zip`, copied exactly from the sealed archive with SHA-256 `f5b1321c1acdc25768494d8ea177c8cd032b772113fac6025db06e093bd5197e`. Every extracted byte array is required to agree with its archive member inventory and authentic saved strict report before use.

No client source was compiled. No old compiler, pruning pass, namespace transform, oracle comparison or fixture suite was replayed. The saved complete input scope remains **3 MATCH / 2 MISMATCH** in the preserved historical reports; its eight old differing facts are retained under `inputs/hud-editor-v5/evidence/`.

The complete adapted chain is explicit:

1. Saved compiler namespace lookup/inverse using the unchanged `CompilationNamespaceView`, pinned original/config and the saved source type aliases.
2. Saved bytecode-backed structured source guards and nested declaration order, followed by `PruneDeadFrameLocals` with `uniform-compact-v1`.
3. This new candidate-only exact static synthetic int[] field-name bijection.
4. One new unchanged strict comparison over every output of the complete source closure.

Historical compiler/inverse/pruning commands, source repairs, namespace configuration, source bodies, restore audits and pruning report are preserved as provenance, with their original hashes. Dependencies remain dependencies; accepted helper classes and context are not newly recovered sources. Original names and shape justify only the reviewed mapping. The transformation executable receives no original JAR, original frames, original instructions, original evidence path or hierarchy classpath.

## New narrow tool and reviewed mapping

The separately named `tools/RestoreStaticSyntheticIntArrayFieldNamesV5.java` reuses the architecture of the unchanged instance-capture tool: bounded raw parsing, explicit complete input pins, a minimally edited raw output, independent ASM normalization, inverse gates and fail-closed unsupported forms. The existing `RestoreCapturedFieldNames.java` is copied as provenance and remains unchanged, with its instance-only guard intact.

New tool source SHA-256: `b5c5d8df61dc9a02f16dd9d5c9354670f0556b76a10b4c15e919f7fc9142962b`.

The reviewed TSV pins all five candidate classes and exactly one rule:

```text
owner      = L$1
oldName    = $SwitchMap$com$moonsworth$lunar$client$OHICCRROROHOORIOHHOIHIHHIRCOHC$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
newName    = HCROHHIRHOCHICRCRIOOHHROIROOHI
descriptor = [I
flags      = 1018 (hexadecimal; decimal 4120)
owner SHA  = dcb59904a2b0f04eb1b34ac6486ddbc1ddbd547c437e51eb9acc7839e2876dd9
```

`mapping.tsv` SHA-256 is `1a3fd4acb6859fdba4d2719b73bb8106fdafda5cbd5f24e61935605c842ea6a9`. The command accepts only a candidate directory, TSV, new output directory and new audit path. It accepts only existing **package-private ACC_STATIC | ACC_FINAL | ACC_SYNTHETIC**, exactly `0x1018`, exactly `[I` declarations. A declaration must have an actual typed instruction or handle use; a declaration or unused pool reference alone is insufficient. Every selected class is pinned, and missing/extra/stale pins are rejected.

Destination declarations and Fieldrefs must be absent, rule sources and destinations must be one-to-one, and no-op/duplicate/conflicting/missing/unused/shape-invalid mappings fail. Only exact owner/name/descriptor identities are renamed. Other owners, overload descriptors, method names, UTF8/String literals, annotations and dynamic-constant names remain unchanged. Typed static get/put handles are supported, including handles inside nested constant-dynamic or invokedynamic bootstrap arguments. Non-static instructions or handles for a mapped field fail. Known selected inherited-owner aliases are rejected rather than inferred.

The parser bounds each class to 4 MiB, the complete selected payload to 32 MiB, the inventory to 64 classes and mappings to eight rules. It accepts non-preview class versions 45–61; unknown attributes, unsupported constant-pool tags, module/record forms, malformed structures, destination collisions and path overlaps fail closed. It never invokes COMPUTE_FRAMES/MAXS, performs hierarchy remapping, defines target classes or performs literal replacement. Every class/rule/identity gate must succeed before output creation, and candidate/spec bytes are rechecked before writes.

## Raw protection and normalized identity

The real stage resolves six typed field uses through **two existing CONSTANT_Fieldref entries** and **one declaration**. The only changed old raw slots are those two NameAndType indices and that declaration's name index. Only authorized new UTF8/NameAndType entries are appended; existing UTF8/String bytes stay exact. The large old generated name remains as an unused constant where appropriate; it is not replaced globally.

Every class passes all four gates: full normalized forward identity, full normalized inverse identity, raw-inverse normalized identity and inverse/forward normalized identity. These independent ASM passes use the explicit typed bijection without recomputing frames or maxima. The output itself is produced by the raw CP/declaration patch, not ASM serialization.

`evidence/raw-to-new-protected-facts.json` and `evidence/real-transform-audit.json` explicitly retain all authorized structural changes and before/after protected-body/existing-pool hashes. **All 35 method Code payloads are byte-identical**, including instruction bytes, maxima, handlers, StackMapTable frames and nested Code attributes. Class/field/method flags, descriptors, attributes, ordering and every other post-pool byte are preserved. The three already matched nested classes are entirely byte-identical. This raw protection is not a second strict comparison.

## Fresh bounded safety fixtures and retained assertion defect

There are **53 new synthetic cases**, never loaded or executed. Six positive cases exercise direct static reads/writes, literal/method isolation, static handles, nested condy/invokedynamic handles, descriptor overload isolation, complete inventories with unchanged companion classes and multiple bijective rules. Negative cases cover pin/schema/SHA failures, missing/unused mappings, collisions, wrong actual/mapped descriptors and flags, instance references/handles, inherited aliases, unknown class/field/method/Code attributes, unsupported class forms/versions, malformed/trailing bytes, non-class entries, entry/owner mismatch, existing outputs/audits and path overlaps. Five independent tamper controls reject unauthorized code, max-stack, access-flag and literal changes and unexplained CP appends.

The initial fresh 50-case suite exits **1**: 49 assertions pass, while a truncated input is correctly rejected with `attribute length` and its test expected the over-specific text `truncated class`. That failed assertion, its exact input, result and logs are retained without editing. The production tool source is unchanged. A separate new regression class runs only three fresh cases: truncation at a different cut with the correct expected guard, an omitted unmapped-companion pin and an actual nonsynthetic static-final declaration. All three pass, and retained-byte/no-output checks independently verify the original truncated case. The original new suite is not repeated; no historical fixture is replayed. `evidence/fixture-gate.json` records this distinction and passes before the real stage is allowed.

## Actual bounded commands and exits

These historical entry commands document the completed run, not instructions to replay it:

```powershell
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/workflow.cjs setup
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/workflow.cjs compile
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/workflow.cjs fixtures
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/workflow.cjs regression
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/workflow.cjs real
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/preserve.cjs
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/report.cjs
node decompiled/roundtrip-candidates/hud-switch-field-v5/tools/seal.cjs
```

| Native process | Exit | Meaning |
| --- | ---: | --- |
| New tool + initial fixtures + unchanged oracle compilation | 0 | Tool-only compilation with actual javac 17.0.19, --release 17 |
| Initial 50 new fixtures | 1 | One retained expected-error assertion defect; all production guards behaved correctly |
| New targeted regression compilation | 0 | New fixture wrapper only; production tool not rebuilt or changed |
| Three targeted fresh fixture cases | 0 | All pass; no completed fixture repeated |
| Real complete-closure field transformation | 0 | **Only real invocation**, all five pass every gate |
| Unchanged strict comparison with original | 0 | **Only new strict invocation**, 5 / 0 / 0 / 0 |

The real transform and strict comparison each have a separate persisted one-attempt receipt. The latter can run only after the fixture gate and entire real stage succeed. Exactly six native processes are retained in `evidence/commands/` and `evidence/experiment-ledger.json`, with exact executable/argument arrays, command/tool/input hashes, outputs, exits and timestamps. The tool uses actual Java 21.0.11 and local ASM 9.8 core, copied from a pinned existing dependency. No downloads, Gradle or client compilation occur. Node is the orchestration host and its executable is protected.

## Complete emitted output hashes

| Entry | Saved candidate SHA-256 | New candidate SHA-256 |
| --- | --- | --- |
| `L$1.class` | `dcb59904a2b0f04eb1b34ac6486ddbc1ddbd547c437e51eb9acc7839e2876dd9` | `9fa8170e6125d73806015cd75f3aa57dd4f83557304e44e455d7ed4dfe77f741` |
| `L$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `e437729ef3da378692cb85b478cb8b7a2c060512e601fcefb10c6ad275ae7e54` | `e437729ef3da378692cb85b478cb8b7a2c060512e601fcefb10c6ad275ae7e54` |
| `L$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` | `ebab29dc4723a950ed50225cabfce96f26f138eb6976302d666f26af56a39fff` | `ebab29dc4723a950ed50225cabfce96f26f138eb6976302d666f26af56a39fff` |
| `L$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | `a51c9b4f48f52b1b13ba3300a7aef97f38377912e0447dcb4b3b4e08955784a2` | `a51c9b4f48f52b1b13ba3300a7aef97f38377912e0447dcb4b3b4e08955784a2` |
| `L.class` | `d4b960e4ea374a06bdbd2a5bf7c3d93d1b9d924f4c6595d929229cc388dcac2e` | `0b49b46f21b8489d4790ab25f8bedac9841fc80a18bb6ce3a12524ab8f4ee221` |

Original entry hashes are retained per class in the authentic strict report and summary. The full strict report is preserved byte-for-byte as gzip, including all original-only identities outside the selected scope; its selected projection retains all five result records and outside-scope counts.

Protected original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Unchanged strict oracle source SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

## Durable handoff and terminal inventory

| Artifact under the new candidate tree | Purpose |
| --- | --- |
| `RESULT.md` | Complete result, identities, residual status, commands and limits |
| `hud-switch-field-v5.json` | Full passing adapted source-unit manifest, source hashes, stages and new/duplicate accounting |
| `tools/RestoreStaticSyntheticIntArrayFieldNamesV5.java` | New narrow reusable restorer; old/shared tool unchanged |
| `tools/TestStaticSyntheticIntArrayFieldNamesV5.java`, `tools/TestStaticSyntheticFieldRegressionV5.java` | Fresh fixtures and targeted follow-up |
| `mapping.tsv`, `evidence/reviewed-name-configuration.json` | Complete candidate pins and exact evidence-backed mapping |
| `inputs/hud-editor-v5/`, `inputs/trial-02-pruned.zip` | Byte-identical source/report/provenance and complete saved candidate closure |
| `evidence/extraction-no-replay.json` | All five class/source/report pins and explicit no-recompile/no-replay receipt |
| `evidence/fixture-gate.json`, `evidence/new-fixtures.json`, `evidence/targeted-regression.json` | All fresh fixture results, including initial assertion defect |
| `evidence/real-transform-audit.json`, `evidence/raw-to-new-protected-facts.json` | Full normalized/inverse gates and explicit protected raw structural facts |
| `evidence/real-complete-closure.selected.json`, `evidence/real-complete-closure.strict.json.gz` | Authentic full passing strict evidence |
| `evidence/accepted-new-identities.json`, `evidence/selected-failures.json` | Exactly two new adapted identities, three duplicates and zero final failures |
| `evidence/archives/*.zip`, `evidence/archives.json` | Complete transformed closure, new tool/oracle class bytes and every fixture payload, including failures |
| `protected-hashes.json`, `evidence/final-check.json` | Final rehashes of all 255 protected inputs, artifact/scope/command checks |
| `inventory.json` | Last write: every durable new owned artifact plus the new roundtrip document, except itself |

All generated class bytes are retained in non-loose-class archives with member hashes before exact owned loose copies are removed. The raw full strict JSON is removed only after its gzip copy and exact selected projection verify. Original command paths remain provenance; preserved-archive mappings identify bytes relocated during sealing. No ignored build output is presented as a durable artifact. The old sealed tree/document and all other protected inputs are rehashed and must remain unchanged before the terminal inventory can be written. The final inventory's SHA-256 is reported separately to avoid a self-reference.

There are **no selected failures** in this new complete closure. The old eight failure facts and saved 3/2 status remain in sealed/preserved historical evidence. The one initial fixture assertion defect is retained explicitly and is not a class mismatch.

This is candidate-only, explicitly adapted structural evidence. It does not claim an ordinary javac match, source-text identity, full JVM reference-type verification, runtime equivalence, a recovered complete HUD subsystem or whole-client parity. No target/fixture class loading or execution, original frame/code graft, arbitrary field/attribute/code/frame/flag/method change, literal replacement, Git, delegation, network or download is performed. No file in the sealed HUD tree/doc or any shared tool is modified.
