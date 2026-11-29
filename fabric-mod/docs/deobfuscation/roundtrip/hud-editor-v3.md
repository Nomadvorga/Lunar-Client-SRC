# HUD editor v3: bounded geometry and layout roundtrip

The final five-source batch produces **one new strict class match, zero retained old matches, three mismatches, and one unresolved class**. Compilation succeeds; the batch result is `VERIFICATION_FAILED` because the selected scope does not all match. The accepted recovery is a mutable float-vector geometry utility. No layout-container, visibility-wrapper, or scaled-resolution implementation is accepted by this cycle.

Eight unique candidate sources and five compilation trials were used, exhausting both limits. All emitted classes were submitted to the unchanged strict oracle, including the five partial outputs from the failed third compilation. There was no further compilation during documentation and inventory completion.

## Scope and exact owners

Paths below use `/`-separated binary owners, without `.java` or `.class`:

```text
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
C = H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

These aliases describe the candidates' observed roles; they do not rename their Java classes.

| Alias | Exact owner, expanding H and C above | Scope and disposition |
| --- | --- | --- |
| `value` | `C/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | Cached component value; final batch, `MISMATCH` |
| `generic` | `C/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | Geometry/draw delegate; final batch, `MISMATCH` |
| `contract` | `H/HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | HUD geometry, position, scale and eligibility interface; final batch, `MISMATCH` |
| `context` | `C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | Tooltip/draw context; final batch, `UNRESOLVED`, independently fails exact member inventory |
| `vector` | `com/moonsworth/lunar/client/util/IROHHIRHRCOOHRHIOOCRHCHHIIRRII` | Mutable two-float vector and normalization; final batch, **new `MATCH`** |
| `layout` | `C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | Layout container; compilation blocked, excluded from final batch |
| `hidden` | `C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/RRHICHRIRRRCORIIIOICHIOIROCCRO` | Visibility wrapper; compilation blocked, excluded from final batch |
| `resolution` | `com/moonsworth/lunar/client/util/IICICHCOORCHOCOHHHRIICIRCOOROC` | Scaled-resolution helper; compilation blocked, excluded from final batch |

The ordinary manifest is [`hud-editor-v3.json`](../../../tools/deobfuscation/roundtrip-batches/hud-editor-v3.json). It explicitly selects the first five sources, rather than discovering every file beneath the source root. Six helper sources are retained beneath `decompiled/roundtrip-candidates/hud-editor-v3/sources`; `resolution` is the unselected sixth source. The two layout experiment sources are beneath `experiments/layout/sources` and have a separate experiment manifest. This accounts for all eight unique candidates without treating tool sources or source snapshots as additional candidates.

The original layout owner also has four companion class entries, with suffixes `$1`, `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, `$CRRRHIIOROHIIOHRHHHRHOHIHCROHC`, and `$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`. Their original inventories are retained; trial 01 emits none of them, so none is a verified recovery or an additional match.

The prior HUD v2 matches are **excluded**, not counted again:

```text
C/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class
C/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class
H/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
```

Thus the final v3 batch has **1 new / 0 retained old** matches; the three prior matches remain prior evidence. This cycle does not claim an additional resize implementation or a complete HUD editor recovery. Agent2's anchor `fromId` and `HudSize.equals` frame derivation is outside this cycle and was not repeated.

## Actual strict result

Authoritative retained outputs are under `decompiled/roundtrip-candidates/hud-editor-v3/evidence/trial-05-final/`:

| Measurement | Result |
| --- | --- |
| Compiler | `javac 17.0.19`, release 17 |
| Compile exit | `0` |
| Verification exit | `1` |
| Batch status | `VERIFICATION_FAILED` |
| Selected / emitted / compared | `5 / 5 / 5` |
| `MATCH` / `MISMATCH` / `UNRESOLVED` | `1 / 3 / 1` |
| Original missing | `0` |
| Original class entries | `17,432` |
| Original-only entries, outside compared scope | `17,427` |
| Selected scope all matches | `false` |

The unchanged policy is `resolved-class-structure-v1`. `report.json` contains the actual compiler and verifier commands, input hashes, exits and counts. `class-equivalence.compact.json` preserves every selected result and difference, omitting only the long original-only entry list. The complete verifier report remains at `proof-workspace/fabric-mod/build/trial-05-final/class-equivalence.json`.

The independent `class-inventories-and-frames.json` records complete original and rebuilt field/method inventories and stack-map frames, including synthetic methods. Counts below include constructors:

| Alias | Fields, original / rebuilt | Methods, original / rebuilt | Exact inventory | Strict disposition |
| --- | --- | --- | --- | --- |
| `value` | `5 / 5` | `6 / 6` | Equal | `get()` differs only in `StackMapTable` |
| `generic` | `1 / 1` | `7 / 7` | Equal | `getWidth()` and `getHeight()` differ only in `StackMapTable` |
| `contract` | `0 / 0` | `36 / 36` | Equal | Scale helper and component eligibility method differ only in `StackMapTable` |
| `context` | `6 / 6` | `13 / 13` | **Unequal** | Oracle `UNRESOLVED`; synthetic method name also differs |
| `vector` | `2 / 2` | `4 / 4` | Equal | **`MATCH`**, no differing facts |

### Accepted vector geometry utility

The accepted owner is `com/moonsworth/lunar/client/util/IROHHIRHRCOOHRHIOOCRHCHHIIRRII`. Its complete recovery includes public float fields `x` and `y`, the no-argument and `(float,float)` constructors, `set(float,float)`, and `OCHCCCRIRRRHHCOHHRCOIORRHHHROO()` normalization.

```text
Original class SHA-256: 1fef792469d56602d372509793c9f833e463ff62cf43498c17fbd17df0f9fc6b
Rebuilt class SHA-256:  5b2b88eef628ccd7a12eeb7df2a4866fccc348156bad5253dec064486fbb8d9e
Final source SHA-256:   537280c40fd242205ecc1b66c1e089fe0ad28fd5b5c6976a95c7bb8229b88b46
```

These different class-file hashes are retained deliberately: `MATCH` means equality under the stated unchanged structural policy, not byte-for-byte file identity. The policy's existing exclusions, including debug tables and constant-pool numbering, are listed in the verifier report.

### Retained failures and barriers

The three final mismatches are not promoted to matches. Their reported differences are limited to stack maps, with complete frames retained for later investigation. `value.get()` differs at PCs 72 and 74; `generic.getWidth()` and `getHeight()` differ at PC20; the contract scale helper `CCIHIOIIRCHHRRORCOOOOOHCHRHIRO()` and component eligibility method retain their stack-map differences. No new frame derivation or class-file patching was attempted after the fifth trial.

For `context`, the unchanged oracle reports `unsupported field attribute RuntimeInvisibleTypeAnnotations`. Independently, the original synthetic method `OHICCRROROHOORIOHHOIHIHHIRCOHC` is emitted by javac as `lambda$ORRHOCCIOCCOHRHRRCRHRCROROCIOI$0`, with descriptor `(Lnet/kyori/adventure/text/Component;)D`. Equal field and method counts do not establish exact inventory preservation. The rebuilt field and setter also lack the original type-annotation attributes, as recorded in the inventories. This is a retained negative raw-source candidate, **not an accepted inventory-preserving recovery**; resolving the oracle's attribute limitation alone would not cure its inventory barrier.

The substantive `layout` and `hidden` candidates fail because their package `C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` collides with the required draw-context class of that exact binary name. The retained first-trial diagnostics report `package ... clashes with class of same name`. Removing that required context dependency or renaming the owners would not preserve the original dependency structure, so those sources remain unchanged experiments.

The `resolution` helper first encounters namespace collisions; after lookup filtering, the retained third-trial diagnostic is `class file for com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO not found`. Its required policy class extends that excluded namespace-owner class. The original policy superclass proof is retained with the disassemblies under `evidence/original/`. No stub or replacement dependency was introduced to force compilation.

## Five-trial ledger

| Trial | Candidate set | Compilation | Emitted | Actual strict result |
| --- | --- | --- | --- | --- |
| `trial-01-layout` | Layout container and visibility wrapper | Failed | `0` | No emitted class to compare; package/class collision retained |
| `trial-02-helpers` | Value, generic, contract, context, vector, resolution | Failed | `0` | No emitted class to compare; namespace diagnostics retained |
| `trial-03-lookup` | Same six helpers with lookup exclusions | Failed | `5` | Separate unchanged-verifier invocation: `0 MATCH / 4 MISMATCH / 1 UNRESOLVED` |
| `trial-04-final` | Five helpers; resolution excluded; vector lexical scope corrected | Succeeded | `5` | `1 MATCH / 3 MISMATCH / 1 UNRESOLVED`; contract also has instruction differences |
| `trial-05-final` | Same five; contract assignment corrected | Succeeded | `5` | `1 MATCH / 3 MISMATCH / 1 UNRESOLVED`; remaining mismatches are stack maps only |

Trial 03 is a failed compilation, not a successful six-source recovery. Its five partial outputs were independently compared with the unchanged verifier, and its command, exit, report, inventories and disassemblies are retained. Trials 04 and 05 matching counts are not additive: they match the same vector class. Every emitted-class entry set was checked against the corresponding verifier result set.

## Bytecode-supported source corrections

Only two candidate sources differ from their archived raw inputs. The raw/readable inputs and all prior candidates remain unchanged.

1. **Vector normalizer:** the original has a `same_frame` at PC55, where only `this` remains live. A lexical block ends the float temporary before the existing final `return this`. This changes the javac frame without changing the instructions. Trial 04 first establishes the vector match; trial 05 retains it. Evidence: `evidence/vector.source.diff`, `evidence/original/vector.javap.txt`, and the final vector disassembly and inventory.
2. **HUD contract eligibility:** the original component lookup stores the result with `astore_3` at PC16 and reloads it with `aload_3` at PC17. CFR's assignment expression instead emits a `dup`. The candidate assigns as a statement inside `if (!bl)` and then tests the local. Trial 05 removes the instruction differences; its remaining contract differences are stack maps. Evidence: `evidence/contract.source.diff`, `evidence/original/contract.javap.txt`, and the trial-04/trial-05 contract reports and disassemblies.

No methods or fields were removed to obtain a result. There are no stubs, rewritten class files, copied frames, verifier relaxations, or claims that the original source text has been recovered identically.

## Toolchain, dependencies and ownership

Coordination and verification use `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe`. The actual compilation runs the compiler worker on JDK17 (`jdk-17.0.19.10-hotspot/bin/java.exe`) with the JDK17 compiler and release 17; it is not a Java21 compilation described as Java17. JDK17 `javap` provides the disassemblies. Executable SHA-256 identities are retained in `evidence/toolchain-hashes.json`, and the final `report.json`, `compiler-worker.args`, `compiler.args` and `launcher-command.json` preserve the actual arguments.

The real existing dependencies were copied locally; no dependency was fetched:

| Dependency | Existing source | SHA-256 |
| --- | --- | --- |
| Lombok `1.18.30` | Prior HUD v2 local dependency | `14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998` |
| Guava `33.3.1-jre` | Existing local Gradle cache | `4bf0e2c5af8e4525c96e8fde17a4f7307f97f8478f11c4c8e35a0e3298ae4e90` |
| fastutil `8.5.15` | Existing local Gradle cache | `cffeb6673bdf1e6e4377d684df2f55ac359cf5cf6df613e05e62deeea500936a` |

Exact dependency paths and provenance are in `evidence/dependencies.json` and `evidence/evidence.json`. The original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The manifest's six `hiddenClasspathClasses` filter lookup only. They are preserved in full in the manifest and report; `evidence/lookup-exclusion-change.json` records the exclusion change. The original JAR remains unchanged. Required dependencies remain real original classes, and lookup filtering does not turn a failed required-superclass lookup into an accepted recovery.

All generated output is beneath the owned candidate directory. `OriginalRoundtrip` requires output beneath a workspace's `fabric-mod/build`, so a private `proof-workspace` mirrors the necessary inputs and holds `proof-workspace/fabric-mod/build/trial-*`. The three shared Java tools were copied byte-identically, without editing the shared files:

| Tool | Shared and private-copy SHA-256 |
| --- | --- |
| `OriginalRoundtrip.java` | `63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a` |
| `OriginalSourceCompiler.java` | `c4a5854fe3a42fa87518b83a26be410466ac60ced9de6717852675c6ea6baa1b` |
| `RecoveredClassVerifier.java` | `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` |

`evidence/protected-before.json` and `protected-after.json` guard eleven protected inputs: the original JAR, the three shared tools, and the prior HUD v2 manifest, documentation and five sources. Every recorded guard is unchanged. All eight original raw and readable source pairs are separately hash-checked in `evidence/evidence.json`.

Writes for this cycle are limited to `decompiled/roundtrip-candidates/hud-editor-v3/**`, the v3 manifest, and this v3 document. No Git operation, nested agent, network access, Gradle invocation, or client execution was performed. Commits and pushes remain with the main agent.

## Reproduction and retained evidence

The recorded final invocation from the repository root was:

```powershell
& ./decompiled/roundtrip-candidates/hud-editor-v3/tools/Invoke-Proof.ps1 `
  -Manifest 'fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor-v3.json' `
  -Run 'trial-05-final'
```

This is a historical command, not an instruction to run a sixth trial. The wrapper rejects existing output paths and enforces the five-trial cap. This workspace is exhausted. Any separately authorized future reproduction needs a fresh owned proof workspace with paths relocated, the retained final sources and manifest, and the recorded unchanged tools/JDKs/dependencies. Preserve the current evidence. `Prepare-Proof.ps1` initializes candidates from raw input and is **not** a replay mechanism for the final corrected sources; do not rerun it over this result.

The owned wrapper records source snapshots, commands and logs for each run. It uses Java21 `OriginalRoundtrip` coordination, the JDK17 compiler worker with lookup filtering, and the unchanged strict verifier. The final source hashes must match those in `trial-05-final/report.json` before any independent reproduction.

Read the saved result without compiling:

```powershell
$p = 'decompiled/roundtrip-candidates/hud-editor-v3'
Get-Content "$p/evidence/trial-05-final/report.json" -Raw | ConvertFrom-Json |
  Select-Object status, compile_exit, verification_exit, selected, matched, mismatched, unresolved, original_missing
Get-Content "$p/evidence/evidence.json" -Raw | ConvertFrom-Json |
  Select-Object unique_candidate_sources, compile_trials, new_matches, retained_old_matches_in_final_batch
```

Durable artifact locations, relative to `decompiled/roundtrip-candidates/hud-editor-v3/`:

| Location | Contents |
| --- | --- |
| `evidence/evidence.json` | Consolidated scope, new/old match separation, trial results, corrections, dependencies and tool hashes |
| `evidence/source-provenance.json` | Exact eight-owner source inventory and original raw/readable hashes |
| `evidence/raw/` | Archived raw candidate inputs |
| `evidence/*.source.diff` | Candidate-to-raw source differences, including empty diffs for unchanged candidates |
| `evidence/original/` and `evidence/original-classes/` | Original disassemblies and extracted original classes |
| `evidence/original-class-inventories.json` | Original candidate field/method/frame inventories |
| `evidence/trial-01-layout/` through `trial-05-final/` | Commands, exits, source snapshots, diagnostics, reports and emitted-class evidence |
| `evidence/trial-03-lookup/` | Separate strict verification of every partial output from failed compilation |
| `evidence/trial-05-final/class-inventories-and-frames.json` | Complete original/rebuilt final member and frame inventories |
| `proof-workspace/fabric-mod/build/trial-*/` | Actual generated classes and complete coordinator/verifier outputs |
| `evidence/artifact-inventory.json` | Sorted path, length and SHA-256 for every candidate-tree artifact, this document and the v3 manifest; excludes itself |

`tools/Finish-Evidence.ps1` collected and checked the proof without another candidate compilation. After this document was added, `tools/Write-Inventory.ps1` generated the durable artifact inventory. The inventory includes all five retained trial directories and the private workspace, rather than only accepted results.

The evidence proves one new class's strict structural equality under the unchanged policy. It does not establish runtime behavior, JVM type-flow verification, whole-client parity, source-text identity, or correctness of unselected original classes.
