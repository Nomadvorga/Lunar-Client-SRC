# Research 08: reusable dependency suppliers and closure planning

**Recommendation:** reuse an exact owner/byte/ABI catalog built from saved evidence, then qualify only the explicitly chosen providers for a new scope. Do not repeat the old filesystem search and do not turn a present class name into a closure claim. The most immediate improvement is a dependency-closed source subset gate before spending a compiler invocation.

This worker wrote only `decompiled/roundtrip-candidates/acceleration-research-v1/08-dependency-suppliers/`. There were **zero archive reads, class reads, target compiles, dependency downloads, historical jobs, Git operations, delegations or new recovered identities**. The optional prototype reads seven saved JSON manifests. Its 33 new synthetic metadata tests passed. All source-recovery counts in prior work remain historical or unreviewed observations, not gains from this research.

Paths below are workspace-relative. `C` abbreviates `decompiled/roundtrip-candidates/`; `T` abbreviates `fabric-mod/tools/deobfuscation/`. JSON pointers identify rows even where a saved file occupies one physical line.

## 1. Observed missing-owner chains and usable saved evidence

The original five misses are already located. The exact FPS root is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  -> com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
  -> com/mojang/authlib/minecraft/MinecraftSessionService             [descriptor]
  -> com/mojang/authlib/properties/PropertyMap                          [descriptor]
  -> com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO [annotation]
```

The three final lines are separate outgoing edges from the bridge, not a chain through each other. Saved typed witnesses: `C/dependency-frontier-v4/evidence/measured-01/selected-report.md:17-63`. The two config witnesses are:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
  -> com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO
  -> io/sentry/Attachment    [methodcode]
  -> io/sentry/Hint          [methodcode]
```

Again the final edges are siblings. Witnesses: the same saved report, `:65-95`. These were input gaps in that measured universe, not global absence or demonstrated runtime failures.

| Exact target(s) | Saved concrete provider and probe | Evidence |
| --- | --- | --- |
| MinecraftSessionService / PropertyMap | Existing workspace authlib 6.0.57 archive `e40ec0926a408aa05faf902f05dcde7e5f6255f6eeeb17f1e7ffb68b369d809a`; respective class hashes `9fc430f092efd1f0ad73924b06cbfbab3220921f808a198702d29ec92682ab70` / `8613e96fe96c730b7fb5189bfb7dc2ce90c45eb1931527fbc1ac393ad509d4b6` | `C/dependency-inputs-v5/local-supplier-catalog.json:39-113`, `/selected_existing_byte_suppliers/0` and `/1` |
| Exact ichor annotation | Existing standalone Genesis archive `bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0`; class `fcd126cc6c68908356f87994467efa06fed5f8b69168a15f46a5b339ac4d7ae5`; five actual elements retained | Same catalog `:114-149`, `/selected_existing_byte_suppliers/2` |
| Attachment / Hint | Same Genesis archive; class hashes `1e792d1d9a24c13b3b3f3946de110e43f6143cb3204ee8353887e303f6e2d3bf` / `08a091fbe78fca93805689325210bc2ec44126cf23ddf5cf644e542e97ae0094` | Same catalog `/selected_existing_byte_suppliers/3` and `/4`; `C/dependency-inputs-v5/RESULT.md:25-35,69-85` |

The real original requirements are `Attachment.<init>(Ljava/lang/String;)V` at offset 30 and static `Hint.withAttachment(Lio/sentry/Attachment;)Lio/sentry/Hint;` at offset 33. Use `C/dependency-inputs-v5/closure-assessment.json#/direct_original_member_requirements/0` and `/1`, ultimately `referrer-members-corrected.json`, rather than the first empty export. The corrected parser uses references columns 8/9/10 for owner/name/descriptor (`T/FindRecoveryDependencyInputsV5.java:103-110`). The first export's wrong-column problem and exact correction boundary are retained at `C/dependency-inputs-v5/RESULT.md:116-126`.

The authlib bridge only requires the two return descriptors in the saved witness. That does not select a globally compatible authlib API: observed 4.x and 6.x session shapes differ; PropertyMap changes from `()V` to a Multimap constructor at 7.x+. See `C/dependency-inputs-v5/RESULT.md:44-52`. Keep required member shape and ABI coverage separate from artifact version labels. Genesis manifest version 9.9 and embedded Sentry version 7.18.1 describe different things (`:37-42`). Embedded Guava Maven metadata did **not** imply measured Guava entries (`:88-95,134-139`).

## 2. Concrete recurring misses and preparation mistakes

| Priority | Observed failure | Concrete evidence | Preparation change proposed |
| --- | --- | --- | --- |
| P0 | Event subset retained a subclass while excluding its superclass after filtering strict failures | `C/events-payload-v8/evidence/04-compile-stderr.log:1-10`; `RESULT.md:88-99` | Recompute source-unit closure and reverse required dependents after every subset reduction. Keep all attempted selected implementations excluded from binary lookup; never make the subset compile with the failed original. |
| P0 | Event donor reference collector missed code and method-annotation references because the ASM sink supplied no method visitors | `C/events-payload-v8/RESULT.md:45-55`; corrected `tools/EventDonorClosure.java:15-19,33-39` | Retain complete selected-source/code/import seeds; use an actual ClassNode sink when collecting ASM remaps. Store extractor coverage, not an undifferentiated refs array. |
| P0 | ByteBuf was missing from declared event compiler inputs despite a saved exact supplier elsewhere | `C/events-payload-v8/evidence/01-compile-stderr.log:109-112`; `C/hud-editor-v7/evidence/dependency-selection.json:2-23,69-95` | Lookup the already measured Netty buffer/common view. ByteBuf archive `4a7b331d3770c566ab70eb02a0d1feed63b95cf6e4d68c8fe778c4c9de2d116d`, entry hash `8cb4127cb2d44b1f609ff64ddf6eb3d9495bd2fe339d73c535c52e153fc29723`. Requalify its declaration closure for the new scope; do not replay the failed event job. |
| P0 | Fastutil Pair was required while javac resolved a static EventBus registration, even without a direct source import | `C/events-payload-v8/evidence/02-compile-stderr.log:1-5`; `RESULT.md:55-61` | Traverse supplier API/overload declarations, not just selected instruction operands. Imported 100-entry fastutil function view lacks Pair; the seven-manifest prototype has no Pair provider. This is bounded metadata absence, not absence from the full fastutil archive or every local cache. |
| P1 | Momentum overload lookup required a native-version owner outside the five-target v5 catalog | `C/hud-modules-v8/evidence/commands/trial-01-compile.stderr.log:19-23`; `evidence/missing-supplier-observations.json:1-26` | Reuse the saved three-entry native-version view, not another search. Root hash `7770b1cf1de87500e1c09bb0101522c7fd014f132788028806165362988e784d`; view hash `bffd8658e0ad476f154c44522b030172c274925d8619e2b10af56c4118315177`; metadata `evidence/native-version-dependency-view.json:1-23` and `/entries`. |
| P1 | Restricted native-version traversal tried to select donor Gson already supplied by the original namespace view | `C/hud-modules-v8/evidence/setup-failure-04.json:8-16`; corrected `prepare_second.py:29-54` | Resolve explicit existing binary boundaries first, then traverse the approved donor namespace. Keep original-vs-donor Gson collisions visible and choose one supplier. |
| P1 | A casefold check over all original archive entries rejected unrelated case-distinct resources | `C/hud-modules-v8/evidence/setup-failure-03.json:9-18`; corrected `work.py:74-81` | Reject duplicate physical entry paths globally and folded **class** ownership collisions; preserve exact resource names and resource-specific lookup semantics. Do not discard resources to satisfy a class guard. |
| P1 | Successive dependency builds hit LWJGL multi-release owners one at a time | `C/resource-render-v6/evidence/dependency-view-rejection.json:2-7`; `dependency-view-02-rejection.json:2,2181`; six saved refusals at `C/render-resource-v8/evidence/dependency-inputs.json#/excluded_ambiguous_owners` | Consult the saved owner-level refusal list before preparing views. Never let a base candidate marked admissible silently imply an MR policy. |
| P1 | The event helper setup omitted ASM analysis and failed before target work | `C/events-payload-v8/RESULT.md:154-156`; `evidence/build-tools-stderr.log` | Maintain a separate helper-tool dependency graph (ASM analysis included), distinct from target javac suppliers. The failure must not spend or be counted as a source hypothesis. |

The same underlying errors recur across event/HUD/render preparation: direct target edges alone miss supplier API dependencies; library-name/version assumptions are weaker than owner/ABI facts; view construction needs scope and resource-aware guards before javac.

## 3. Existing tools: reuse their facts, preserve their limits

`T/FindRecoveryDependencyInputsV5.java` is a discovery job, not a general resolver. It has a one-shot replay guard (`:32-40`), searches bounded roots (`:43-59,115-137`), gathers only one symbolic supplier depth (`:61-85,181-193`) and publishes explicit closure limitations (`:96-98`). Its old search examined 3,664 archive paths / 2,003,336 initial entries (`C/dependency-inputs-v5/RESULT.md:97-105`); none were revisited here. Name matching, base-entry multiplicity, MR alternatives, owner identity and members are useful saved facts (`T/...:139-175`). **An `admissible_base` observation can coexist with MR alternatives** because its predicate at `:171` checks base uniqueness/identity while `:166` separately sets `requires_explicit_release_policy`. The planner must test both. No case-collision audit is implemented there, and its generic/annotation/resource gaps are explicit.

`T/RecoveryDependencyFrontier.java` provides typed edge kinds, shortest witnesses and immutable source-observation joins (`:185-278,280-343,400-442`). It is deliberately **not recursive supplier closure**: supplied and platform nodes terminate expansion (`:419-424,456-463`). Its resolver treats multiple origins as AMBIGUOUS even when bytes agree (`:168-180`). It sorts dependency paths (`:101-104`), so its manifest is not evidence of intended javac classpath precedence. Its `Archive` inventories and skips versioned classes (`:126-147`), not a per-owner MR-refusal gate. Signature, StackMapTable and debug types can remain opaque (`:248,460`). Keep reflection strings nonblocking (`:207-211,419`); do not reinterpret all edge kinds as executed/reachable code.

Bounded donor views are a useful implementation model:

- `C/events-payload-v8/tools/EventDonorClosure.java:24-39` rejects unsafe paths, duplicates, class case collisions, MR donors and target overlap; selected classes seed full code references while suppliers follow declarations. `:44-48` writes unchanged entries and verifies readback. Source-import seeds are explicit at `:34`.
- `C/hud-modules-v8/dependencies.py:38-58,81-106` separates declaration/signature/exception closure from opaque Code and checks the concrete `org/joml/Math.sqrt(D)D` public static shape. `prepare_second.py:40-44` makes original Gson an existing boundary.
- `C/hud-editor-v7/evidence/dependency-selection.json#/controls` retains six negative cases for MR, existing-owner conflicts, missing seed, wrong declared owner, duplicate output and unsafe path. These historical tests were inspected, not rerun.

## 4. Proposed graph input for the main planner

Machine-readable design: `planner-contract.json`. Prototype behavior: `catalog-prototype.mjs`. These are local research files; no shared planner was edited.

The graph has independent identities for **selected source units**, **accepted reusable byte suppliers**, **supplier candidates**, **unknown dependencies**, **resources**, and **actual target-platform receipts**. A source unit owns its exhaustive expected output entries, including nested/anonymous/synthetic classes. Preserve ordinary/adapted source provenance; a supplier never counts as a recovered source. An exact binary owner is not the same thing as its enclosing `.java` file.

Each edge keeps kind, phase, exact owner, member name/descriptor/opcode when applicable, evidence path/pointer/line, site, extraction coverage and a shortest witness. Distinguish selected source/code/import/annotation edges from supplier declaration/signature/exception/annotation edges. Unknown extractor coverage and depth/class-budget stops remain unknown; they are not closed leaves. A required edge is supported only by another selected complete unit, a scope-qualified accepted supplier, or a demonstrated target-platform name. Keep original bytes available-but-unrecovered separate from bytes absent from the declared universe.

After dropping a unit, take the fixed point of reverse required source dependents, then rebuild the expected class closure and binary exclusion set. The original implementations of **all initially selected/attempted units**, including removed failures and their nested entries, remain reserved against fallback. Reconsidering one as a legitimate binary boundary requires a separately registered scope and explicit review, not a hidden automatic rescue. The event subset failure is directly represented by this gate.

For provider identity use `(archive SHA, exact physical entry, entry SHA, declared owner)`. Paths are aliases/provenance, not artifact identity. Duplicate metadata observations of the same provider can merge; **physical duplicate ZIP entries cannot**. Competing providers with identical class bytes are explicit alternatives, never two default classpath entries. Competing class bytes require a deliberate choice and ABI qualification. The new prototype found **45 owners with competing JOML class bytes** across the saved 1.10.5 and 1.10.8 evidence; `catalog-summary.json#/competingByteOwners` includes concrete hashes for Math, Matrix4f and the other conflicts. Choosing a library by filename would hide a real incompatibility risk.

## 5. Byte/ABI qualification, classpath, resources and pin timing

Before any new real compilation, the coordinator would:

1. Pin metadata, selected sources, tool/extractor/specs and target compiler/platform before their relevant use. Resolve local paths uniquely and fail on conflicting aliases or changes. Saved metadata hashes accelerate lookup but do not attest current donor bytes.
2. Choose an already cataloged exact provider. Validate its current archive pin, path safety, exact central-directory entry count, owner case collisions and versioned alternatives. For this proposal, any relevant MR alternative refuses admission; a separately reviewed release-selection policy would be a distinct extension. `Multi-Release: true` alone is not a selected owner alternative, as the Genesis target observations show (`C/dependency-inputs-v5/RESULT.md:103-105`). Some historical view guards reject an entire MR-bearing archive more strictly; preserve each policy explicitly.
3. Read only bounded chosen entries; verify exact owner, class SHA and supported major. Probe required field/method descriptors, public/protected/package access, static/instance/interface/constructor form and descriptor dependencies. Resolve inherited lookup with a typed path or leave it unknown. An original member witness alone does not certify source-level overload resolution or generic signatures; include the relevant declaration/overload surface and diagnostics.
4. Recursively resolve required supplier declaration/signature/exception/annotation edges across explicitly approved original/library/platform boundaries. Use bounded worklists, report opaque attributes and stops, and never load the classes. Current evidence can seed the queue but cannot replace missing extraction coverage.
5. Build or reuse a scope-qualified exact-entry view excluding selected implementations, then verify every entry and hash by readback. An unchanged donor-byte view and a namespace-adapted lookup view have different identities. Bind namespace specs, visibility changes, tool/output hashes and reversible audits separately. Never normalize/strip metadata to call bytes unchanged.
6. Record the **actual ordered classpath slots** and expanded javac argv, with one chosen provider per owner. Do not sort them for cache keys. Actual HUD order is namespace view, a pinned dependency, fastutil view, then explicit extras (`C/hud-modules-v8/work.py:189-190`). Reject overlapping owners rather than relying on first-match masking. Pin the target `--release 17` platform, not just the Java runtime hosting the research tool; a `java/` prefix is not sufficient. Record empty sourcepath, `-proc:none` and `-implicit:none` as compiler inputs.
7. Recheck prepared view/donor/source/tool pins immediately before invocation and compare them to their genuine pre-use observations after it. Cache source exclusions, provider choices, extractor coverage, compiler release/options, ordered slots and namespace spec as well as archive hashes.

**Resources are a separate graph, not a missing class category.** Compiler-only views intentionally omit them (`C/events-payload-v8/RESULT.md:118-123`). Frontier explicitly cannot close dynamic resources/native/reflection (`T/RecoveryDependencyFrontier.java:456-461`). The casefold failure above demonstrates why global resource normalization is harmful. Keep exact case-sensitive resource paths, lookup context (Class/ClassLoader/ServiceLoader/native lookup, when witnessed), archive/entry pins and compile/runtime phase. Configuration, service-provider files, bundle assets and native payloads are candidate requirement categories, not newly observed exact missing paths here. Do not invent service registrations or merge resources blindly. Unknown computed paths stay `RESOURCE_UNKNOWN`; a compile-ready source scope can still have unknown runtime resources. This research identified **no newly verified exact resource requirement** and makes no runtime closure claim.

**Pin timing needs an explicit receipt, not a retrospective hash.** The v5 JDK/module pins were taken after measurement (`C/dependency-inputs-v5/RESULT.md:174-179`). The frontier's native entry point appends several tool/source/dependency/platform pins **after** `g.walk()` and then checks those newly assembled pins (`T/RecoveryDependencyFrontier.java:34-55`); this function alone does not prove before-content-use preservation of every such input. An outer runner may supply additional earlier protection; inspect its receipts rather than declaring the historical run invalid. New integration should capture and compare the same pre-use values. This worker's seven JSON pins hash the buffer before prototype parsing and reread it after; earlier research reads were already performed and are explicitly not called before-first-read protected (`catalog-summary.json#/inputPins`). No donor/JDK preservation claim was measured here.

## 6. New metadata-only prototype and actual results

`derive-catalog.mjs` imports exactly these saved manifests:

| Saved input | Imported observations |
| --- | ---: |
| `C/dependency-inputs-v5/local-supplier-catalog.json#/selected_existing_byte_suppliers` | 24 |
| `C/hud-modules-v7/evidence/dependency-view.json#/owners` | 100 |
| `C/hud-editor-v7/evidence/dependency-selection.json#/selected` | 71 |
| `C/render-math-v8/evidence/dependency-view.json#/entries` | 151 |
| `C/hud-modules-v8/evidence/native-version-dependency-view.json#/entries` | 3 |
| `C/hud-modules-v8/evidence/joml-dependency-view.json#/entries` | 1 |
| `C/render-resource-v8/evidence/dependency-inputs.json#/entries` | 2,954 |

Actual output: **3,304 observations, 3,248 provider records, 3,197 exact owners, 45 owners with competing class bytes**, and six saved LWJGL owner refusals. All observations retain input path/JSON pointer and their distinct extraction profiles. Missing per-entry references/members remain `null`, never an empty proven closure. The summary resolves ByteBuf and the native-version owner to saved candidates; Pair and `javax/annotation/Nullable` remain absent from these seven imports. The corrected event donor may supply Nullable from its own original-derived view (`C/events-payload-v8/RESULT.md:52-55`); absence in this prototype is deliberately narrower.

`catalog-prototype.json` is a catalog of **historical byte-supplier observations**, not an accepted current classpath. Every provider has `freshByteUseApproved:false`. The synthetic graph partition's accepted-supplier array validates a proposed receipt contract only; it is explicitly not real byte approval. The prototype does not parse classfiles, perform ABI inheritance lookup, validate actual ZIP central directories, produce byte views, resolve a real source scope, or claim production-ready input validation.

Actual new commands, run from workspace root:

```text
node decompiled/roundtrip-candidates/acceleration-research-v1/08-dependency-suppliers/prototype-tests.mjs
  exit 0; passed 33; failed 0; realClassOrArchiveReads 0
node decompiled/roundtrip-candidates/acceleration-research-v1/08-dependency-suppliers/derive-catalog.mjs
  exit 0; inputManifests 7; rawObservations 3304; providerRecords 3248; distinctOwners 3197; competing owners 45
```

The 33 synthetic tests cover metadata alias/observation deduplication versus physical duplicates, exact `$` names, path/owner mismatch, changed archive/class pins, MR unknown/variants, case ambiguity, timing, exact descriptor/static ABI, explicit provider choice, historical-candidate nonpromotion, selected nested edges, removed original fallback refusal, unknown platform names, resource separation, reflection hints, and transitive reverse-dependent removal. They are new metadata tests, not reruns of historical fixture suites. The scripts use exclusive-create outputs and should not be replayed into this completed directory.

One read-only shell search failed because `rg` was not installed (exit 1, before any file write). Dedicated grep tools and bounded Node JSON reads supplied the research instead. No installation was attempted. Actual process timestamps were not captured for these research shell commands; none are invented.

## 7. Ranked coordinator actions and boundaries

1. **P0: add the selected source-closure/subset gate.** This directly prevents the saved optional event-subset failure without any archive scan. Depend on source owners/complete unit closures and reverse required edges, not strict-MATCH row filtering alone.
2. **P0: make the seven-manifest supplier index a planner input.** Import a separately versioned adapter around these schemas; retain historical pointers, hashes, refusals and unknown coverage. Use the saved ByteBuf/native-version evidence first. Pair requires a targeted, separately authorized next evidence step, not a broad local search or presumed library absence.
3. **P1: introduce scope-qualified current byte/ABI receipts and a reusable exact-view cache.** Require exclusion/ordering/namespace/platform/coverage gates. Keep helper compiler dependencies in another graph. Reuse proof metadata where its claim and pins actually cover the new use.
4. **P1: make resource and pin-timing uncertainty first-class.** Report compile preparation readiness separately from dependency/source/runtime/resource closure. Do not retrofit before-use claims from current hashes.

Integration belongs to the coordinator. No modifications were made to `RecoveredClassVerifier.java`, BytecodeIndex, shared planner/tools, prior sealed evidence or original/decompiled source trees. No historical or current source MATCH is promoted, no incomplete unit becomes accepted, no unqualified whole donor fallback is installed, and no speedup or client-readiness percentage was measured. The proposed catalog reduces repeated discovery by design; actual end-to-end throughput still needs a new authorized measurement.
