# Compiler hypothesis selection — research agent 10/15

Date: November 30, 2026. Status: metadata-only research and recommendation prototype. **Zero target compilers, historical jobs, oracles, transformations, or client classes were run. Zero accepted classes are added.** All writes are inside this child directory. No Git, delegation, download, version sweep, or shared-tool edit occurred.

## Recommendation

Put a constraint gate and a saved-observation lookup **before** compiler scheduling. Select an exact historically evidenced JDK and exact compatible declaration suppliers, then admit **at most three distinct, witnessed hypotheses per complete source closure**. An allowance of three is a ceiling, not a requirement to run a baseline known to fail. A compiler-family change is admissible only with an identified lowering difference that predicts a particular original fact. Major version alone does not identify the original compiler, vendor, update, flags, or source.

The useful output is a reasoned proposal or STOP, never a generated acceptance report. This research does not establish an empirical success model or a speedup.

## Observed runner behavior and integration boundary

| Observation | Repository evidence |
| --- | --- |
| `OriginalRoundtrip` selects exactly one `--javac`, defaulting to the runner JVM's sibling javac. Its CLI has no extra compiler-options parameter. | `fabric-mod/tools/deobfuscation/OriginalRoundtrip.java:25–30,39–48,220–221` |
| The PowerShell wrapper accepts explicit `-Javac8` / `-Javac17`, routes by manifest `release`, and otherwise uses `-Javac`. This is routing, not a version search. | `fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1:3–9,20–24,74–79` |
| Runtime feature and selected compiler major are guards; the runner does not infer the original target from class headers. JDK8 uses `-source N -target N`; other selected compilers use `--release N`. | `OriginalRoundtrip.java:66–67,137–150` |
| Compiler flags are fixed: `-proc:none -implicit:none -encoding UTF-8 -g:none`, empty sourcepath and explicit sources/classpath. The ordinary runner requires the original JAR on its classpath. | `OriginalRoundtrip.java:70–89,145–154` |
| With hidden classpath entries, the target compiler is a worker launched by `java` beside the selected javac; the worker itself is compiled by the runner's compiler. Tool compilation and target compilation must not be conflated. | `OriginalRoundtrip.java:158–169` |
| Compiler failure, emitted inventory and strict selected-scope failure are different observations. A zero compiler exit is insufficient; an empty generated scope cannot be STRUCTURAL_MATCH. | `OriginalRoundtrip.java:171–202` |
| The runner pins the compiler launcher, not the complete JDK implementation/platform. Supplementing the evidence key is necessary; a launcher hash alone is insufficient to identify the implementation being proposed. | `OriginalRoundtrip.java:118–139,204–211`; fuller historical JDK pins below |
| The wrapper counts only complete successful batches and retains partial reports. A matching nested fragment is not a successful batch/source closure. | `Run-OriginalRoundtrip.ps1:87–99`; assignment `README.md:23–26` |

Paths abbreviated above as `OriginalRoundtrip.java` and `Run-OriginalRoundtrip.ps1` are both under `fabric-mod/tools/deobfuscation/`.

**Do not append `-XDdeduplicateLambdas=false` to this runner's CLI or assume a manifest field will inject it.** The saved events command is a separately recorded direct javac invocation. A future option requires an explicitly versioned, allowlisted coordinator path with exact argv/source/output bindings. Keep the current runner, verifier and accepted scopes frozen.

## Exact JDK and supplier identities supported by saved evidence

These are historically usable identities, **not a claim to identify the client's original build compiler or to have rechecked installed binaries today**.

| Use | Exact recorded executable and identity | Compatibility evidence and limits |
| --- | --- | --- |
| Major-52 / release-8 Apollo source | `C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe`; `javac 1.8.0_492`; SHA-256 `37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30` | Apollo API's registered saved run: compile exit 0, selected=4, MATCH=4, STRUCTURAL_MATCH. `apollo-api-v5/evidence/trials/registered/report.json` pointers `/compiler_version`, `/compiler_command/0`, `/compiler_launcher_sha256`, `/compile_exit`, `/selected`, `/matched`, `/status`; expanded `compiler.args:1–19`; same-scope original major-52 witness `apollo-api-v5/source-justification.md:9–14`. |
| Major-61 / release-17 events source | `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`; Temurin 17.0.19; SHA-256 `988446ceec6e33ce0420ddf2489bb13d3a2278b4c8745309123dfa8f2c0dd0ce` | Exact direct command `events-v5/evidence/04-registration-interface-distinct-compile-command.json:2–20`; compiler exit 0 in corresponding `compile-result.json:2`; original major 61 in `helpers-original-javap-stdout.log:272–273`. The no-dedup compiler output still MISMATCHes before explicit name adaptation. |
| Tool runtime, not an alternative target compiler | `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe` launches the Apollo ordinary runner, which explicitly receives the JDK8 `--javac`. | `apollo-api-v5/evidence/trials/registered/invocation.json:3–16`. Never label this as JDK21 target compilation or count it as a JDK21 compiler trial. |

All abbreviated candidate paths in this document are under `decompiled/roundtrip-candidates/`.

For a stronger future identity key, preserve the already demonstrated JDK component pins:

* JDK8 historical `tools.jar` SHA `87ec7d02e25b6eeca7a13245e28d1a94be2bdf2a11142dcebfc7f6138fbd6c89`, `jre/lib/rt.jar` SHA `99077a3f36082b9f0c1a196a982d360ec4ee527b76925e68ea38ae29ab165eaa`, `release` SHA `992074d5ff8b29eda22e5117fd349f4fcea70c9e6ff5705ea4b597766b145049`: `apollo-runtime-v8/evidence/protected-before.json:731–750`.
* JDK17 historical `lib/modules` SHA `9e54569bf517b4e963e15bf2475f5e637a97b7db7890e840cafb25dbef9e875d`, `lib/ct.sym` SHA `b416faff387a655ba8a52f7ac0c865a4280afee2ab36872fb3bf5f4e044632a5`, `release` SHA `cb3f29526613f5c7b825bc82971aa179be080a0d767fe272c47f1ae14116c252`: `config-values-v7/evidence/protected-before.json:25–43`.

Those component receipts come from **different historical scopes**. They do not retrospectively create missing per-invocation JDK-library pins for events-v5 or Apollo API-v5. The v8 file is a sealed input, not independently accepted new progress. A future scheduler must independently validate the proposed current toolchain and bind all consumed implementation/platform files, including any override/boot/module path. `--release 8` on JDK17 is a different compiler context from real JDK8 with `-source 8 -target 8`; changing the target does not select another executable or implementation. No same-source JDK8-versus-JDK17 release-8 comparison was run here or established by the inspected pair of saved successes.

**Exact supplier example.** Registration-interface trial 02 failed with `cannot access Pair` / missing `it.unimi.dsi.fastutil.Pair` (`events-v5/evidence/02-registration-interface-compile-stderr.log:1–5`). The later command supplies, in this order:

1. `lunar-original.jar`, SHA `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
2. `events/dependencies/lombok-1.18.30.jar`, SHA `14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998`;
3. `fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar`, SHA `cffeb6673bdf1e6e4377d684df2f55ac359cf5cf6df613e05e62deeea500936a`.

Exact command order is at `events-v5/evidence/04-registration-interface-distinct-compile-command.json:15–20`; archive hashes and source SHA are at `04-registration-interface-distinct-inputs.json:21–42`. This demonstrates compilation compatibility for that source/context, not arbitrary fastutil versions or runtime ABI parity. For new cases, require the exact owner entry, used descriptor/Signature/Exceptions/hierarchy and access facts, duplicate-owner resolution and ordered classpath; artifact coordinates or a similar simple name are insufficient. Namespace/visibility views require their own input archive, configuration and audited identity pins. An unresolved supplier is a dependency STOP, not evidence for a new javac version.

## Saved cases that constrain selection

**Lambda multiplicity and naming are separate.** Events trial 03 adds the real fastutil supplier and compiles, but default javac folds two equal original helpers into one. Preparing a one-to-two synthetic mapping then throws `Conflicting synthetic mapping` (`events-v5/evidence/interface-map-basis-stderr.log:1–3`). The installed JDK17 compiler source establishes `options.getBoolean("deduplicateLambdas", true)` at line 177 and the condition `deduplicateLambdas && !debugLinesOrVars && !localContext.isSerializable()` at line 394; recorded source ZIP SHA is `25ec3c49d851fda19da74aacef8cf33a67918026b9ac49d55e3b03af1baf4d4f` (`compiler-lambda-dedup-option.json:2–17`).

Trial 04 sets **only the explicit no-dedup flag for that issue**, retains `-g:none`, emits both helpers, and still MISMATCHes. Candidate-only, bijective restoration of the two existing `0x100a` synthetic names then MATCHes. Enclosing method, ordered typed LambdaMetafactory handle, helper descriptor, access mask and collision checks supply the witnesses; the flag does not repair arbitrary method names or produce ordinary equality (`events-v5/RESULT.md:26–46`; `04-registration-interface-distinct-strict.json#/mismatched`; `04-registration-interface-restored-strict.json#/matched`). Do not enable debug emission merely to incidentally change the dedup condition. Serializable/context conditions must be checked rather than assuming all duplicate lambda source expressions are folded.

**Checked exceptions are a source/declaration boundary, not a flag guess.** Real JDK8 `raw-messages` emits zero classes, with three never-thrown catches and four unreported checked throws (`apollo-protobuf-v6/evidence/trials/raw-messages/compile.log:1–22`; `report.json#/compile_exit`, `/generated_class_entries`). The saved original inspection found no Exceptions attributes; a proposed lost-throws repair was rejected (`apollo-protobuf-v6/RESULT.md:21–25`). The frozen verifier actually records Exceptions and method declaration flags (`fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java:565–566,602–606`).

First distinguish missing/wrong supplier declaration ABI from selected-source recovery, and inspect both caller and callee exception declarations and hierarchy. Do not add `throws`, replace the exception hierarchy, add sneaky throws or invent compiler suppression to get green compilation. Absence of Exceptions alone is **not** a universal impossibility proof; a new representation needs complete original-backed metadata/instruction justification. The other three files in that failed four-source batch have no individual compile/strict result (`apollo-protobuf-v6/RESULT.md:21`), so do not label all four individually compile-impossible.

**Bridge shape has exact names and flags.** The Coordinates superclass declares `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Object`, flags `0401`, Signature `(Z)TT;`. The concrete String method has a different name, `ORHCIRRHIIIOHOCOOIOIRORIOCCICR`, flags `0001`; the original Object forwarder is **`1001` synthetic, not `1041` bridge** (`coordinates-v6/evidence/original-byte-audit.json:84–116,118–126,159–164,201–206`). Deleting the forwarder cannot make differently named methods override each other; renaming a nonsynthetic declaration changes an original identity. The saved v5 repair failed with 40 diagnostics and zero output, and v6 did not spend its three target slots on that unsupported hypothesis (`coordinates-v5/evidence/trial-03-generic/failure-basis.json:2–12`; `coordinates-v6/RESULT.md:10–43,76–86`). The existing name restorer demands an already-synthetic method and exact access-mask equality (`fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java:97–99,139–140`). It cannot add/remove a bridge bit. This does not prove impossibility for every compiler; it rejects the currently unsupported path.

**Positive source-repair evidence beats a compiler sweep.** For three Apollo responses, saved comparison isolated only `class/InnerClasses` ordering. Moving complete unchanged nested declarations in witnessed order with the same real JDK8 produced **13/13 MATCH**, including synthetic access-marker classes (`apollo-public-v3/evidence/source-repairs.md:19–25`). Generic bound/import/cast repairs also have descriptor/Signature/instruction witnesses there at lines 9–15, but are not blanket passes for all repaired files. Rank a local repair only when it predicts the exact remaining fact and preserves the full closure.

**A compiler-source constraint can justify zero hypotheses.** The saved config-store assessment ties frame type and captured synthetic parameter to the same symbol erasure; proposing `var`, intersection locals, aliases or a compiler switch without a demonstrated divergence does not explain the concrete frame/interface-capture combination. It stops at 0/3 trials, pending an actual lowering explanation (`config-store-v6/source-representation-assessment.md:42–83,85–97`). Do not reserve version sweeps as an automatic final slot.

## Ranked decision tree

Apply the following to the **complete owner/nested/anonymous source closure**, not to whichever emitted class happened to MATCH.

```text
0. Bind original JAR + entry SHA + major/minor + all owned classes + source bytes.
   Missing closure/header facts -> STOP_INSPECT; no target compiler.
   Look up exact saved compiler context and retain its complete raw outcome.
   Exact previously measured context -> CARRY; no replay or fresh acceptance.

1. Hard constraints, before ranking:
   Unsupported frozen-parser attribute or minor/preview policy -> STOP_PARSER.
   Missing supplier/ambiguous classpath/namespace visibility -> STOP_SUPPLIER.
   Checked-exception declaration conflict with no witnessed repair -> STOP_SOURCE.
   Bridge identity/mask unexplained or synthetic-map nonbijection -> STOP_IDENTITY.
   Missing exact current JDK/platform identity -> STOP_JDK.

2. Select one exact evidenced target compiler and release:
   major 52 + studied compatible Apollo shape -> actual pinned JDK8, source/target 8.
   major 61 + studied compatible client shape -> actual pinned JDK17, release 17.
   Other major, unsupported target, preview, or unresolved provenance -> inspect;
     these two studied policies are not a universal compiler identification rule.
   Newer javac --release N is a different context, not evidence for javac N.

3. Rank NEW material hypotheses (omit known-invalid/previously measured contexts):
   R1 strongest same-context witness: exact suppliers/JDK plus any already-proven
      necessary flag/typing repair; raw baseline only if it is still informative.
      Example: two physical lambda helpers + pinned lowering -> no-dedup proposal.
   R2 one new local source/flag discriminator justified by a remaining exact fact.
      Example: unchanged nested declaration order predicts class/InnerClasses.
   R3 one independently witnessed alternative representation or exact local JDK
      whose inspected lowering predicts the remaining fact; otherwise leave empty.
   <=3 total material hypotheses/closure, including already consumed target slots;
   no product of versions x flags x source forms, no forced third attempt.

4. Future coordinator measurement (NOT executed here):
   Fresh output + immutable inputs; archive every emitted class even on failure.
   compile !=0 -> COMPILE_FAILED; no passing-scope promotion from partial output.
   compile ==0 -> unchanged strict verifier + complete closure reconciliation.
   UNRESOLVED -> parser boundary; MISMATCH -> exact distinguishing facts.
   One-to-two map, new unsupported metadata, unexpected flags/closure -> REJECT.
   All constraints + full closure MATCH -> qualified ordinary/adapted disposition;
     neither source-text identity nor runtime parity follows.
   No new discriminating witness, identical semantic context, or budget 3 -> STOP.
```

The ordering within R1–R3 reflects **explanatory evidence**, not measured success probability. Reprioritize as saved facts arrive; never repeatedly compile a raw baseline whose outcome is already bound. A source-subset change must not evade the complete-closure rule or reset the hypothesis budget silently.

### Context key required before integrating a historical lookup

Use canonical, typed metadata, not a string containing a compiler path or a diagnostic substring. Bind:

* Original archive and selected entry SHA, major/minor, exact original/source-owned closure; raw/selected/compiler-input source SHA separately, explicit source order, source-identifier bridge and repair audit.
* Target javac path/version/launcher and implementation/platform digests, compiler worker and worker runtime identity when applicable; runner/verifier policy/source digest. A newer release-emulation context must remain distinct.
* Expanded target semantic argv, encoding, target/release, debug/hidden flags, processor/implicit-source settings, empty sourcepath isolation, ordered classpath and duplicate-owner decision; exact supplier entry/ABI, archive/member digest, lookup-view configuration and restrictions.
* Complete emitted inventory and numeric compiler exit, full selected strict result and stage identities, retained failures, scope/closure disposition, ordinary/adapted distinction. Keep compiler failure distinct from strict failure and a parser limitation.

Resolve argument-file contents; do not key solely by `@path`. Output-directory/timestamp differences do not make a new meaningful hypothesis, but preserve original argv verbatim in provenance. Legacy receipts lacking critical pins remain **partial evidence**; they may justify a known blocker or a qualified prior, not a fabricated exact cache hit. Reconcile contradictory results for the same fully bound context instead of selecting the newest favorable row. The prototype intentionally does **not** implement this production evidence validator.

## Concrete potential work avoided

These are countable rejected activities, **not measured savings or throughput estimates**:

| Gate | Concrete saved work that need not be repeated | Qualification |
| --- | --- | --- |
| Missing exact Pair supplier | Another trial-02-style target compile with known missing `Pair`, exit 1, zero output. | Supplier fix must precede javac; no assertion that future compilation will pass. |
| Lambda multiplicity + lowering | Another default-dedup registration compile/strict comparison, followed by the already rejected one-to-two mapping attempt. | No-dedup still needs name adaptation/strict proof; avoid only known-uninformative work. |
| Checked-exception metadata | Another identical four-source `raw-messages` batch and speculative added-throws variants without original metadata support. | Only Miss's seven diagnostics are observed; other units remain unmeasured individually. |
| Bridge name/access gate | Replaying v5's 40-error zero-output repair or spending v6's three unused target slots without a new representation. | A bounded rejection, not proof of all-compiler impossibility. |
| Witnessed nested-order repair | Trying extra JDK releases for the already isolated ordering difference, or redoing the saved 13/13 passing trial. | Transfer only the heuristic to new owners; never copy acceptance. |
| JDK route preflight | Accidentally selecting default runner-JDK javac for release 8 and then interpreting the result as real JDK8 evidence. | This misrouting is a source-derived risk, not a newly observed failed historical invocation. |

No durations were benchmarked. Receipt timestamps are not used to extrapolate performance. Avoided attempts are examples and must not be summed into a measured global count.

## Prototype, tests and actual results

`selector.mjs` is a pure function over caller-attested metadata. It emits STOP/CARRY or at most three ranked proposals, rejects unbound source repairs and version sweeps, and never invokes compilers or produces acceptance. `metadata-test.mjs` reads saved JSON/text and records file digests, asserts observed outcomes, and tests policy branches with explicitly synthetic metadata fixtures.

Actual command:

```powershell
node decompiled/roundtrip-candidates/acceleration-research-v1/10-compiler-hypothesis-selection/metadata-test.mjs
```

The first new metadata-test invocation exited **1** because the prototype read the JDK8 pin envelope as a generic `files/inputs/records` array; the saved file actually uses `/observations`. This occurred at the JDK8 platform-pin assertion, before any test-output write. The reader was corrected to explicit `/observations` and `/files` projections with array checks. The second invocation exited **0**: **25 checks PASS, 0 FAIL**, reading **17 saved source/metadata files**. Six checks assert saved metadata/source behavior; 19 cover synthetic policy scenarios. See `metadata-results.json#/rows`, `/observedFiles`; `result.json#/execution/metadata_test_attempts` retains both attempts.

Test matrix covers real JDK8 success and flags, real JDK17/supplier/no-dedup argv, lambda raw-versus-adapted distinction, seven checked-exception errors/empty output, bridge names/mask and runner routing; then unknown closure/header, preview, parser limitation, missing supplier, exceptions, bridge, missing JDK pins, JDK8/17 target incompatibility, release-emulation distinction, budget/cap/ranking/deduplication, saved failure carry, no-witness repair/version rejection and no acceptance leak.

These tests do not read or execute target bytecode, verify current JDK binaries, revalidate historical complete seals, independently certify supplier ABI, or prove recommendations will compile. Platform-pin presence tests borrow separate historical scopes explicitly; they are not a per-invocation reproduction key. `exactSavedContext`, structural witness and supplier attestation are trusted inputs to this prototype; production integration must construct/validate them independently. File digests are current read/after-read consistency checks, not retrospective before-hashes for historical runs.

## Ranked actions for the coordinator and honest unknowns

1. **First: add a read-only preflight recommendation sidecar.** Consume existing complete saved command/failure/source-closure indexes; attach explicit compiler/supplier identity, known blocker and no-replay reasons. Never treat a major-version heuristic as an original compiler identification or import a partial legacy key as an exact hit.
2. **Second: use witnessed repair/lowering ranking with an explicit three-hypothesis budget.** Pre-admit no-dedup only with physical helper/typed linkage and pinned compiler-source evidence; admit source repairs only with exact signature/branch/attribute predictions. Keep any candidate adaptations separately classified and independently verified.
3. **Third: integrate only after independent metadata validation.** Replace caller booleans/semanticKey strings with complete hashed context and closure validation; verify current JDK/supplier bytes when scheduling authorized new work. If an allowlisted compiler option is introduced, version its runner/schema and test provenance/error behavior separately. Do not modify the frozen verifier.

Unknown: original compiler vendor/build, original options and preprocessing/obfuscation; whether another installed compiler lowers a presently blocked shape differently; whether historical component pins fully describe an earlier process; runtime parity; the success frequency or wall-time benefit of this ranking outside the inspected cases. No new compiler version, source repair, dependency or verifier capability was validated on a target. Global authoritative coverage remains whatever the coordinator independently accepts; this child contributes **zero** identities.
