# HUD editor v5: six new identities; layout switch field retained

November 29, 2026. The unchanged strict verifier establishes **six new class identities: one ordinary and five adapted**. The final disjoint selected scope is **6 MATCH / 2 MISMATCH / 0 UNRESOLVED / 0 original-missing**, covering eight unique classes from four source units. All eight are absent from the frozen baseline of 155 ordinary and 23 adapted identities. These are workstream additions only; concurrent workstreams are not counted.

The layout source unit remains **3 MATCH / 2 MISMATCH**. Its matching nested classes are individually accepted adapted identities; they do not establish a complete recovered layout. Three other source units have complete passing emitted scopes: visibility wrapper, standalone empty component, and padding contract.

All repository paths below refer to the repository root. Candidate-owned evidence is under `decompiled/roundtrip-candidates/hud-editor-v5/`; ignored build output is under `fabric-mod/build/hud-editor-v5-proof/`.

## Scope and final disposition

```text
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
C = H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
X = C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
L = X/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

These abbreviations expand binary names only; no abbreviation is a new class identity.

| Entry | Pipeline | Final status | Authoritative measurement |
| --- | --- | --- | --- |
| `C/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | ordinary | MATCH | `trial-03-padding-contract` |
| `X/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | adapted | MATCH | `trial-01` |
| `L.class` | adapted | MISMATCH | `trial-02-pruned` |
| `L$1.class` | adapted | MISMATCH | `trial-02-pruned` |
| `L$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | adapted | MATCH | `trial-02-pruned` |
| `L$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` | adapted | MATCH | `trial-02-pruned` |
| `L$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | adapted | MATCH | `trial-02-pruned` |
| `X/RRHICHRIRRRCORIIIOICHIOIROCCRO.class` | adapted | MATCH | `trial-01` |

### New ordinary MATCH (1)

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
```

### New adapted MATCH (5)

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO.class
```

### Selected MISMATCH (2)

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$1.class
```

## Bounded experiments

| New stage | Selected outputs | Exit | MATCH / MISMATCH / UNRESOLVED / original-missing |
| --- | ---: | ---: | --- |
| Trial 01: initial three adapted source units, compile + inverse namespace | 7 | compile 0; inverse 0; strict 1 | 5 / 2 / 0 / 0 |
| Trial 02: repaired layout source and its complete nested closure | 5 | compile 0; inverse 0; strict 1 | 3 / 2 / 0 / 0 |
| Trial 02 pruning preservation: compare pruned output with its own input | 5 | strict 1, expected frame changes | 4 / 1 / 0 / 0 |
| Trial 02 pruned: compare every output with original | 5 | transform 0; strict 1 | 3 / 2 / 0 / 0 |
| Trial 03: new ordinary padding contract, no adaptations | 1 | compile 0; strict 0 | 1 / 0 / 0 / 0 |

There were exactly **three candidate compiler experiments**, with **13 emitted class observations** and **eight unique selected classes**. Tool compilation is separate. Trial 02 compiles only the materially changed layout unit; visibility and the standalone filler use their authentic trial-01 outputs. The ordinary third trial selects a new padding contract; it does not repeat a successful source. No optional fourth trial was used.

The final aggregate takes the two independent non-layout outputs from trial 01, all five layout outputs from trial-02-pruned, and the one ordinary output from trial 03. It is an explicitly disjoint union of authentic measurements, not another combined verifier run. Every emitted nested/synthetic class appears in its own strict result set, including unsuccessful scopes. Nothing was dropped to manufacture a passing source closure.

The orchestration entry commands were:

```powershell
node decompiled/roundtrip-candidates/hud-editor-v5/tools/workflow.cjs setup
node decompiled/roundtrip-candidates/hud-editor-v5/tools/workflow.cjs trial 01
node decompiled/roundtrip-candidates/hud-editor-v5/tools/workflow.cjs trial 02
node decompiled/roundtrip-candidates/hud-editor-v5/tools/frame-proof.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/padding-contract.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/preserve.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/report.cjs
node decompiled/roundtrip-candidates/hud-editor-v5/tools/seal.cjs
```

These commands document this once-only run and are not replay instructions. Fresh-output guards reject existing measurement evidence. Exact executable paths, argument arrays, input hashes, timestamps, exits and stdout/stderr hashes are recorded for all 38 measured/tool/archive processes in `evidence/commands/` and indexed by `evidence/experiment-ledger.json`. Read-only exploration and report/seal authoring are not new compiler or oracle experiments.

## Source repairs and adaptations

The namespace collision that blocked v3 is handled by the unchanged `CompilationNamespaceView`. Its configuration pins the original JAR and three exact owners, H, C and X. Temporary dependency owners are `recovery/hudeditor/v5/view/c0/<H-simple-name>`, `c1/<C-simple-name>` and `c2/<X-simple-name>`. Candidate source type references use those temporary owners, while original package declarations and selected output identities remain intact. Every emitted adapted class is inverse-restored with the same unchanged tool and retained forward/inverse audit evidence.

The lookup view is a compiler dependency, not a recovered source claim. Existing accepted helpers and the context are supplied by the pinned original dependency view; none is recompiled or newly counted. The large lookup JAR is reconstructible from the pinned original/config/tool and is deliberately excluded from durable candidate-class archives. Its summary, artifact hashes and full audit are preserved; the audit is gzip-compressed with uncompressed identity recorded.

Initial source snapshots are in `source-inputs/`; the saved HUD-v3 candidates provide the initial layout and visibility units, and the raw decompiler supplies the empty component. `evidence/setup.json` records those exact upstream paths and hashes. `evidence/source-provenance.json` also pins raw/readable counterparts, final candidates and original entry hashes. The new ordinary padding contract is an unchanged raw source snapshot under `ordinary-sources/` and compiles using an empty explicit classpath and JDK java.base. It needs no lookup view or postbuild transform.

Trial 01 left 343 differing layout facts and six switch-helper facts. Original `javap -v -p -c -s` evidence showed that CFR's loop-ending `continue` forms added back-edge `goto` instructions. Positive guarded bodies restore size accumulation, maximum selection, spacer counting and distribution. Moving the named nested declarations to spacer, enum, alignment-wrapper order lets javac produce the original `NestMembers` order without editing that attribute. These candidate source edits reduce layout differences to 11: two switch-field references and nine StackMapTable facts. The exact before/after source patches and bytecode justification are retained in `evidence/source-patches/` and `evidence/repair-02-justification.json`.

The unchanged `PruneDeadFrameLocals` is applied once to all five trial-02 classes with the preselected `uniform-compact-v1` policy. It receives only candidate classes, candidate input hashes and its own pinned source; no original instructions, frames, hierarchy or JAR are inputs. It changes 32 frames and prunes 67 dead local slots in the layout; the four other classes are unchanged. All five satisfy its raw-byte protection and internal idempotence checks. Every preservation difference is a StackMapTable fact. All nine original layout frame-fact differences disappear, leaving exactly two layout instruction-reference differences.

The independent original frame audit exits **2** with 35 methods: 26 expanded-equal/same-encoding, six expanded-equal/reindexed-encoding, and three instruction-unaligned methods. Its 33 aligned explicit frame pairs have zero differing locals, zero differing operand stacks and zero missing positions. The three unaligned methods contain the retained switch-field references. `frame-proof.cjs` had allowed only exit 0 for this diagnostic, so its wrapper exits 1 after saving the complete audit and command result. This diagnostic failure is retained; no compiler, transformation, audit or oracle is retried.

## Complete residual failures

`L$1.class` has **six differing facts**: the original field declaration versus the generated field declaration and four initializer references. The original name is `HCROHHIRHOCHICRCRIOOHHROIROOHI`, descriptor `[I`, flags 4120 (`0x1018`: static, final, synthetic). Javac produces a `$SwitchMap$...` name. `L.class` has **two differing facts**, one field reference in each draw-direction method. These eight facts are all remaining strict differences.

The inspected existing `RestoreCapturedFieldNames` explicitly requires a final synthetic **instance** field at line 108. It cannot authorize this static switch-map field. Its unchanged source and guard are retained in `evidence/inspected-tool-sources/` and `evidence/switch-field-blocker.json`. No specialized identity patcher was invented, and the existing tool was not weakened or invoked for this field. `RestoreSyntheticMethodNames` was compiled as an available tool but not invoked; it does not solve this field identity.

The layout and switch helper remain rejected. `evidence/selected-failures.json` contains both complete final failure records and all eight differing facts. Full earlier mismatches remain in the trial reports and fact exports.

## Exact final class hashes

| Entry | Original SHA-256 | Candidate SHA-256 |
| --- | --- | --- |
| `C/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `39b46b44bbe7c4656cc709672a84721b775291fc5a0522eb4ce31391f1731bd1` | `c540ee0aef0b41c72180ed0b48f52368d32189c442740f56eec4042caea318c7` |
| `X/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `45085713930263726973287fb2e06613f51c507a83556d2d93f220345de4f600` | `0e98736d1bc923c57dbe7bb18d9c795a53f5e6ff0468a66e0a49a0375ef09e71` |
| `L.class` | `2463287718fe5ecbe955030267c7dd4d73f0b15ffa2562571ffa59a4f1139365` | `d4b960e4ea374a06bdbd2a5bf7c3d93d1b9d924f4c6595d929229cc388dcac2e` |
| `L$1.class` | `4a9cb8a238b0db55c73886f06bd7945768600b618d7dd4cda7498b7f4386efb2` | `dcb59904a2b0f04eb1b34ac6486ddbc1ddbd547c437e51eb9acc7839e2876dd9` |
| `L$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `f9db1737bb36f3fcfedd8ca71d22208bb052763cf6df30688747a2af99d041bb` | `e437729ef3da378692cb85b478cb8b7a2c060512e601fcefb10c6ad275ae7e54` |
| `L$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` | `240bdef86510ef0585d332595d6ff9d5f78b4c6f8bb3a502b7ad0077f25dc842` | `ebab29dc4723a950ed50225cabfce96f26f138eb6976302d666f26af56a39fff` |
| `L$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | `dcf7536eb4c71934e9c5e57cfea2bf8f9af0e42ce43472e7761d141ec8a59bf4` | `a51c9b4f48f52b1b13ba3300a7aef97f38377912e0447dcb4b3b4e08955784a2` |
| `X/RRHICHRIRRRCORIIIOICHIOIROCCRO.class` | `9ee0de8bcfb1d282ef89a60836937546ee03a767417a68af1415639b0904bc33` | `a022f83f0ea5cede826f65afc53a7a1faa7bcfe9bffec35f92cbc61e301c4ffd` |

## Toolchain, retained evidence and final seal

Candidate compilation uses actual Temurin **javac 17.0.19**, `--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, explicit source files and an empty sourcepath. Adapted compilation uses the pinned namespace lookup JAR and the real local Lombok 1.18.30 dependency with annotation processing disabled. Tools run with actual Temurin **Java 21.0.11** and existing local ASM **9.8** core/commons/tree/analysis dependencies. No Gradle or target classes are run. Tool/dependency sources, copies, executable hashes and version output are retained. Node is the orchestration host; its final executable identity is recorded by the seal rather than presented as a compiler input.

Protected main JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Unchanged strict-oracle source SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

`protected-hashes.json` rehashes the **22 measurement-start protected inputs**, plus later-recorded provenance/inspection inputs with their baseline timing stated explicitly. It records before/after SHA-256 and byte lengths, with an empty changed-input list required before sealing. Additional raw/readable provenance collected after measurement is identified as such, not presented as a measurement-start snapshot. The original JAR, strict oracle, shared tools, baseline ledgers, upstream candidate source inputs and installed toolchain are checked again in the terminal seal.

| Durable artifact under the candidate tree | Contents |
| --- | --- |
| `RESULT.md` | Workstream outcome, exact identities, failures, commands and limits |
| `hud-editor-v5.json` | Hash-bound measured-scope manifest; not an OriginalRoundtrip runner manifest |
| `sources/`, `source-inputs/`, `ordinary-sources/` | Final and initial sources with source ownership/provenance |
| `evidence/summary.json` | Complete eight-class final scope, counts and authoritative measurement links |
| `evidence/accepted-new-identities.json` | Exact ordinary/adapted additions, SHA pairs and complete-source caveat |
| `evidence/selected-failures.json` | Both final failures, all eight differing facts and earlier report links |
| `evidence/*.selected.json` | Exact selected records and original-only counts from each strict report |
| `evidence/*.strict.json.gz` | Byte-identical full strict reports, including original-only identities |
| `evidence/*.facts.json` | Every differing parser fact for every emitted scope |
| `evidence/commands/`, `evidence/experiment-ledger.json` | Full native command arrays, input identities, outputs and exits |
| `evidence/class-archives/*.zip`, `evidence/class-archives.json` | All raw/restored/pruned/ordinary emitted classes, failures included, plus offline tool classes; per-member SHA identities |
| `evidence/*namespace*`, `namespace.json` | Pinned aliases, full gzip lookup audit, restore summaries and audits |
| `evidence/frame-pruning.json`, `evidence/pruning-frame-audit.json` | Transform byte guards, counts, idempotence and retained diagnostic result |
| `protected-hashes.json`, `evidence/final-check.json` | Terminal input, archive, report, command and scope integrity checks |
| `inventory.json` | Last write: all durable owned artifacts, including the new roundtrip document, except itself |

Raw full strict JSON copies are removed only after verifying their byte-identical gzip archives and selected projections; their original paths and uncompressed hashes remain in the preservation receipt. Archive member bytes are independently checked against all recorded input/output hashes without defining or loading classes. Build paths in command provenance identify transient process inputs; only the preserved copies are enumerated as durable outputs. No loose generated `.class` files are stored in the candidate tree.

The terminal inventory includes this roundtrip document and every candidate-owned artifact except the inventory itself, using repository-relative path and SHA-256. Its SHA-256 is returned as the coordinator handoff after the final write. No compiler, oracle or other measurement is replayed during finalization, and no write continues in the background.

Coordinates, accepted HUD-v4 classes and the context's annotation-only failure are excluded from compilation. No original JAR, shared tool, old source/evidence/document, foreign scope, Git state or tracking setting is modified. No network/download, delegation, target class loading/execution, source/frame graft, arbitrary metadata stripping or weakened strict policy is used. A class MATCH retains `resolved-class-structure-v1` meaning; it does not establish source-text identity, plain-javac equality for adapted outputs, JVM reference-type verification, runtime equivalence, whole-client parity or a complete recovered HUD editor.
