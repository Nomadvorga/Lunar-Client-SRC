# Agent 03: declaration-order source repair research

Date: 2026-11-30. Assignment **03 of exactly fifteen**. All writes are in this
directory. **No client source edits, javac/oracle invocations, transformations,
historical jobs, Git, delegation, class loading or promotion occurred.**

The five failed nested owners in sealed `events-payload-v8` each have one concrete
source-order proposal. Together they own **17 classes**, including **12 nested
classes with saved MATCH observations that remain unpromoted**. Every proposal is
**uncompiled and unproved**. The prototype establishes source spans and a unique
permutation under an observed compiler-order model, not that new classfiles match.

The authoritative research baseline remains **453 identities: 254 ordinary and
199 adapted** (`../README.md:36-41`). This work adds **zero** identities. Older v6,
v7 and v8 documents retain their historical baselines; those are not current totals.

## What is established from saved evidence

For the inspected flat, named, public static nested subclasses under the saved
Temurin 17.0.19+10 pipeline, emitted `NestMembers` and the owner's own
`InnerClasses` entries follow **reverse lexical declaration order**. Therefore
copying the desired metadata order directly into source reproduces the wrong
order in these cases. Declare the named members in the reverse of the desired
metadata order. This is an empirical relation in the inspected inputs, not a
Java/JVM ordering guarantee or a rule for anonymous/local/enum/deeper nests.

Two accepted v6 and three accepted v7 source repairs demonstrate the relation.
The final saved strict scopes passed all 58 and 46 classes, respectively. All five
repaired families include their outer and both nested outputs. This research read
those saved results; it did not replay them. Sources, before/after SHA pins,
class-block SHA pins, exact line/byte spans, full-scope pass flags, compiler exits
and strict-result JSON pointers are in `result.json#/historical`.

For compact order tables only, these symbols mean the complete nested names:

| Symbol | Exact simple name |
| --- | --- |
| C | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| O | `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` |
| R | `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` |

All owner suffixes below share this exact prefix:

```text
com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/
```

| Historical accepted owner suffix | Earlier lexical order | Accepted lexical order | Original and final emitted order |
| --- | --- | --- | --- |
| v6 `OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | O C | C O | O C |
| v6 `RRHICHRIRRRCORIIIOICHIOIROCCRO/COOCOOOHIOOOOCHRIRIRORHOHIOCHR` | C O | O C | C O |
| v7 `CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOIRIOIHHHOOIRICRIOCRORIIOROI` | C O | O C | C O |
| v7 `RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO` | C O | O C | C O |
| v7 `RRHICHRIRRRCORIIIOICHIOIROCCRO/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH` | C O | O C | C O |

Exact historical source locations, relative to `decompiled/roundtrip-candidates/`:

- v6 `evidence/source-v1/<full-owner>.java` to `sources/<full-owner>.java`:
  nested declarations begin at lines **52/59** for the first owner and **26/33**
  for the second, before and after. Receipt:
  `events-payload-v6/evidence/source-changes.json#/changedUnits/0` and `/1`.
- v7 `evidence/source-before/<full-owner>.java` to
  `evidence/source-after/<full-owner>.java`: declaration starts **105/112 to
  108/115**, **26/52 to 26/33**, and **27/34 to 27/34**, respectively. Receipt:
  `events-payload-v7/evidence/03-source-changes.json#/changed/0`, `/1`, `/2`.
- Full strict acceptance flags:
  `events-payload-v6/evidence/03-frames-strict.json#/selected_scope_matches` and
  `events-payload-v7/evidence/03-frames-strict-full.json#/selected_scope_matches`.
  Saved compiler receipts are `03-new-scope-compile-result.json#/exitCode` in v6
  and `03-compile-result.json#/exitCode` in v7; both are 0.

The first v7 owner also needed an outer `equals` control-flow repair. Its saved
pass is **not** an isolated declaration-only experiment. Its external
`java/lang/invoke/MethodHandles$Lookup` InnerClasses entry stays after the two
own-member entries; it must not be moved with them. All final accepted results
also carry their disclosed namespace/frame adaptations. See
`events-payload-v7/RESULT.md:54-63,75-96` and
`events-payload-v6/RESULT.md:120-165`.

## Exact prospective v8 owners and source orders

Use `events-payload-v8/sources/<prefix><owner-suffix>.java` for the following
source locations. Lines are inclusive full declaration spans. `result.json`
records exact original UTF-8 byte ranges with exclusive end offsets and hashes
for every block; no proposed source file is emitted. The selected
`compiler-input-v2` copies of these five sources are byte-identical to these
source files and match saved input SHA pins.

| Proposal | Exact owner suffix | Current declaration spans | Current lexical / saved emitted | Original metadata order | Proposed lexical order |
| --- | --- | --- | --- | --- | --- |
| P0 | `CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OHICCRROROHOORIOHHOIHIHHIRCOHC` | C 27-32; O 34-39 | C O / O C | C O | **O C** |
| P1 | `OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRCICCIHHCRCROOIHHCIIHRHOIHOOI` | O 40-45; C 47-52; R 54-59 | O C R / R C O | O C R | **R C O** |
| P2 | `OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI` | C 44-49; O 51-69 | C O / O C | C O | **O C** |
| P3 | `RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CCIHRCIHIIRIRCCRORROORHRRRICCC` | R 28-33; O 35-50; C 52-65 | R O C / C O R | R O C | **C O R** |
| P4 | `RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | C 20-40; O 42-62 | C O / O C | C O | **O C** |

These are full existing class blocks to move unchanged. P1 and P3 require the
three-member reversal, **not a swap of just the first two classes**. P2's O block
contains its `EnumSet.noneOf` field initializers: those stay inside that class.
P3's nullable field, parameter and getter annotations stay inside O. Fields,
constructors, methods, annotations and initializer order within every class must
remain exactly as saved.

Unabridged witnesses are
`events-payload-v8/evidence/03-frames-bytecode.json` at the following JSON pointers:

| Proposal | Physical and complete strict-fact row | Saved closure row | Saved compiler-input SHA row |
| --- | --- | --- | --- |
| P0 | `/results/14` | `/closures/14` | `/sources/12` |
| P1 | `/results/27` | `/closures/23` | `/sources/21` |
| P2 | `/results/31` | `/closures/25` | `/sources/23` |
| P3 | `/results/38` | `/closures/29` | `/sources/27` |
| P4 | `/results/43` | `/closures/32` | `/sources/30` |

Closure pointers refer to
`events-payload-v8/evidence/closure-and-strict-audit.json`; input pointers refer to
`events-payload-v8/evidence/03-inputs.json`. Each physical row contains
`originalSnapshot`, `candidateSnapshot`, and
`strictParserSupplement/allDifferences`. Exactly **two** facts differ for each
of these five outer classes: `class/InnerClasses` and `class/NestMembers`. The
same order-only result holds in the saved raw, inverse-type and compact-frame
physical reports. `result.json#/proposed/*/stageEvidence` binds all three stages.
The saved full strict report uses the same result indices, but its rendered fact
values can be truncated; use the physical supplement for complete tuples.

The proposal generator enumerates **2, 6, 2, 6, 2** lexical permutations for P0-P4
and retains one per owner under the observed reverse-order model. This is a
metadata search result, not a measured compiler success or speedup. The two
three-member proposals have a current reverse-order observation but no saved
repaired-output observation; that remains a follow-up hypothesis.

## Full closure and minimal follow-up hypothesis

The saved scope 03 compiled **41 sources / 55 classes**, but its final selected
strict gate failed **49 MATCH / 6 MISMATCH / 0 UNRESOLVED**. P0-P4 own 17 classes:
five failing outers and twelve matching nested classes. Matching children do not
make their enclosing units accepted. Evidence:
`events-payload-v8/evidence/03-compilation.json` and
`03-frames-strict-full.json#/selected_scope_matches`, `/matched`, `/mismatched`.

The sixth failed owner is
`CRIHCRIRROOHHOHCCHOCIICHHIRRHR/IHRRIHORRHOCOIOROOCIHROHHCOIRH`.
Its complete saved final supplement has **8** differences, including an
instruction-owner reference, branch/local-shape differences and a frame fact:
`03-frames-bytecode.json#/results/3/strictParserSupplement`. Reordering nested
classes cannot fix this singleton. Retaining all 41 units after only these five
repairs would still leave a known non-order failure; no full-scope pass is implied.

The smallest selection change relative to successful **compiler** scope 03 is a
new, explicitly registered **40-source / 54-class** hypothesis: exclude only
that singleton, retain every other owner and all nested classes, and apply the
five exact declaration permutations in a **new versioned scope**. The fresh
compile and strict comparison belong to the coordinator's later authorization;
they were not run here. No existing v8 trial budget or sealed scope is reopened.

Metadata preflight found **zero incoming string references** to the excluded
singleton across all saved original/candidate physical snapshots and **zero
fully-qualified mentions** in the 40 retained compiler sources. This supports
the hypothesis; it does not prove complete constant-pool/annotation/signature,
source-resolution, transitive donor ABI, reflective or runtime dependency closure.
The 40 source hash bindings were checked against the saved input receipt.

Why the old optional 35-source/37-class subset cannot be reused: a retained
`RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO`
extends P4's excluded outer. Exact superclass edge:
`03-frames-bytecode.json#/results/46/candidateSnapshot/super`; actual diagnostic:
`events-payload-v8/evidence/04-compile-stderr.log:1-12`. P4 must remain if that
dependent remains. The 40/54 hypothesis retains both. Complete nested units and
selected-source dependency closure are different gates.

## Proof and guardrails required before any acceptance

1. Pin the original archive, frozen verifier/policy, JDK and actual arguments,
   donor archive/namespace bridge, source list, expected class inventory, and all
   before/after source hashes. Create a fresh scope/output directory. Preserve
   selected-target exclusion from the donor view; never resolve an omitted owner
   by silently putting its original implementation back on the classpath.
2. Confirm each proposed owner is the expected top-level owner, has exactly the
   same complete nested closure, has only direct named static subclasses, and
   differs only in ordered tuples in the saved witness. Preserve full
   InnerClasses tuple contents (owner/name/access), NestHost and NestMembers.
3. Move exact raw declaration spans. Compare the multiset of
   `(binary member identity, declaration-block SHA)` before/after, plus exact
   prefix, suffix and slot-gap bytes. Hash all untouched sources. Do not move
   fields, outer initializers, methods, enum constants, annotations or metadata
   attributes. For this narrow prototype, attached comments/annotations and
   unsupported syntax cause rejection, not a guessed span.
4. Check retained-to-removed source/type/member dependencies against the complete
   declared compiler lookup. Keep `-implicit:none`, an empty sourcepath, disabled
   annotation processing and pinned source/options. Reject stale output, partial
   compile success, implicit compilation and fallback donor substitution.
5. Require compiler exit 0 and **exact expected set = every emitted class**.
   Preserve all siblings and raw/type/frame stage bytes and provenance. Compare
   every emitted class with the unchanged strict verifier. A failed/unsupported
   class fails the selected scope; do not cherry-pick earlier matching children.
6. Check **all** strict facts after the change: instructions and owners, branch
   shape, frames/maxima/handlers, field/method order, annotations/signatures/access,
   bootstrap/linkage facts and every supported attribute, as well as both ordered
   attributes. Retain complete physical/fact witnesses. Any frame/type adaptation
   remains explicit and candidate-only; never sort/graft/strip metadata, import
   original code/frames, or weaken the verifier to turn a mismatch into a pass.
7. Record raw and final adapted results distinctly and run coordinator acceptance
   and cumulative deduplication only after the whole new selected scope passes.
   Passing this scope would still not prove original source text, runtime
   behavior, standalone dependency closure or whole-client readiness.

## Prototype, tests and actual execution

`inspect-order.cjs` is a new **metadata-only prototype**. It reads saved JSON and
source text, validates historical source SHA pins and block preservation, records
line/byte spans and hashes, enumerates bounded permutations, checks all five
three-stage order-only witnesses, and emits only `result.json` in this directory.
It never constructs or emits a changed `.java` or `.class` file. Historical class
and closure observations remain labelled saved evidence, not fresh measurements.

Its lexer supports only conservative ASCII plain-class inputs. It masks comments
and ordinary literals and rejects Unicode escapes, text blocks, allocations
(including ordinary `new`, deliberately conservative), local/deeper nests,
records/enums/interfaces, interleaved members, attached comments/annotations and
external InnerClasses references for **new** proposals. The historical external
Lookup entry is inspected as evidence, not sent through the proposal generator.

Commands actually run with installed **Node v22.22.3**:

```powershell
node decompiled/roundtrip-candidates/acceleration-research-v1/03-declaration-order/test-order.cjs
node decompiled/roundtrip-candidates/acceleration-research-v1/03-declaration-order/inspect-order.cjs
```

The final new synthetic suite passes **24/24**, including literal/comment braces,
CRLF offsets, two/three-member proposal uniqueness, the 720-permutation bound,
missing/duplicate nested members, changed tuple access, contradictory emission,
metadata disagreement and unsupported-span rejection. Result:
`test-results.json`. These are synthetic source strings/metadata, not client
fixtures or Java compilations. Repository inspection assertions also pass: five
historical repairs, five unique new proposals, 17 family classes, 12 unpromoted
nested matches, 40 retained units, and one saved old-subset superclass failure.

The first synthetic run was **21 pass / 1 fail**: attached annotations were not
rejected. A prior-member-boundary check fixed the prototype; the failure and fix
are preserved in `initial-test-failure.json`. An initial read-only Python command
failed because Windows' Python alias was unavailable; no script ran. Inspection
then used Node. No compiler/oracle/helper suite was replayed.

`result.json` is the machine-exact handoff: `/historical`, `/proposed`,
`/residualNonOrderFailure`, `/closurePlanning`, `/guardrailSpecification`,
`/actualPrototypeExecution`, `/rankedActions` and `/inputPins`. It contains full
owner names, complete saved tuples, source and evidence hashes, JSON pointers and
all qualification boundaries. The coordinator may integrate the inspection
approach or authorize a fresh experiment. **No automatic promotion is implemented
or warranted.**
