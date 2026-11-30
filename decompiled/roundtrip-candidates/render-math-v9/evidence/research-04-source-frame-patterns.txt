# Research 04: bounded Java source/frame repair patterns

Research date: 2026-11-30. **Research and metadata prototype only: zero target
compiles, oracle runs, retransforms, historical fixture executions, target loads,
or newly accepted classes.** All writes are in this numbered child directory.
The shared README was read first. No Git or delegation was used.

The best next implementation is an eight-entry, versioned **proposal registry**
that matches source syntax AND complete saved instruction witnesses. It must not
be a global formatter, frame normalizer, or automatic acceptance mechanism.
Start with explicit return ordering, literal-null Throwable casts, and receiver
casts that preserve local declarations. Source lifetime/pattern/monitor repairs
need stricter slot and exception-region review. A frame-only mismatch does not
establish deadness or even source repairability.

`result.json` supplies machine-readable preconditions, witnesses, risks, tests,
ranked actions, evidence locations, and forbidden rewrites. `prototype.py` only
routes existing fact maps and recognizes two narrow instruction shapes; it does
not implement a Java parser or source rewriter.

## Saved observations and their qualifications

| Saved evidence | What is actually supported |
| --- | --- |
| Network v8 trial 01 -> trial 02 | Complete seven-output reports change from 3 MATCH / 4 MISMATCH to 4 / 3; instruction differences disappear after three source repairs. The exception's two explicit Throwable casts yield a raw ordinary match. Three residual classes require the existing frame adapter. [E1,E2] |
| Apollo common v7 | A final negated null-sensitive return becomes an explicit false return followed by true. Remaining equals/hashCode differences are two StackMapTable facts; pruning yields the saved adapted match, not an ordinary source-only match. [E3] |
| Session v7 | String locals stay String while receiver expressions are cast to Object for Object.equals/hashCode owners; explicit terminal returns are restored. Remaining two frame facts require adaptation. [E4] |
| Client values v7 | Saved three source versions support scoped loop locals, positive guards, one if/else-if pattern statement, and removal of an extra source-level monitor alias. Rejected trial 02's separate pattern statements allocate the wrong slots; trial 03 fixes code but leaves frame facts. [E5,E6] |
| Config values v8 | Moving hoisted strings into loop bodies and restoring a positive guard with inner break leaves only frames. This is another saved source-shape success, still adapted. [E7] |
| Network v7 / config store carry | Live AtomicReference/Object monitor and LinkedHashSet/Set collection differences remain blockers. Dead-local pruning cannot retag these live locals. [E8,E9] |
| Events v8 | The full 55-output scope remains failed: six mismatching owners; five have declaration-order facts only, one has seven instruction facts plus a frame fact. The optional subset subsequently fails dependency closure. None of its 49 MATCH observations is an accepted gain. [E10,E11] |

Cycle-eight report assertions are saved research inputs, not independently
reviewed additions. This work changes no accepted baseline or coverage claim.
The coordination README's authority is 453 identities, not a sum of these reports
(README.md:34-48). Saved MATCH proves only the frozen structural policy, not
source-text identity, JVM verification, linkage, or runtime behavior.

## Bounded registry v1

All entries require exact owner/method descriptor and source hash, complete
unclipped before/after facts, the actual pinned compiler/release/options, and a
source AST span. Retain evaluation order and count, null behavior, side effects,
exception regions, declarations, and full source/nested closure. Risk describes
structural lowering risk even when the Java expressions look equivalent.

| ID / rank | Bounded source proposal | Required instruction witness / stop condition | Risk |
| --- | --- | --- | --- |
| S01 / 1 | Replace a final materialized boolean/negated conditional with `if (bad) return false; return true;`, or the reverse polarity ONLY if the original demands it. | Network original null test is ALOAD_1, IFNONNULL target ordinal 4, ICONST_0, IRETURN, ICONST_1, IRETURN. Raw has IFNULL and GOTO. Events v7 Float.compare tail is IFEQ, ICONST_0, IRETURN, ICONST_1, IRETURN. Do not infer polarity from method name. [E1-E3,E12] | Low for isolated predicate; medium for composite equals |
| S02 / 2 | Replace `if (!guard) continue; body` with a positive guarded body, or restore a witnessed positive inner-break shape. | Same guard operands/order and loop latch; original lacks the decompiler's extra GOTO. Label/loop target, null guards, finally, and short-circuit order must match. [E2,E5,E7] | Medium |
| S03 / 3 | Cast the literal constructor argument `null` to `(Throwable)null` at a witnessed call site. | Original must contain ACONST_NULL immediately followed by CHECKCAST java/lang/Throwable; candidate lacks only that cast at the site and calls the same exact constructor descriptor. Network has exactly two such sites. Do not cast every null or change overload selection. [E1,E2] | Low under exact descriptor/witness |
| S04 / 4 | Cast a receiver expression to the witnessed static invocation owner while retaining the local's source type. | Session String locals retain slots/types, but invoke java/lang/Object.equals/hashCode. Check method owner/name/descriptor and invocation kind; widening cast should add no runtime CHECKCAST. General parent-interface use remains reviewed/high risk until exact declaration evidence exists. [E4,E11,E13] | Medium; high for new interface family |
| S05 / 5 | Move a hoisted temporary into its actual lexical scope or for initializer; separate an assignment-expression local from its consuming condition. | A slot plan must account for every load/store and scope reuse; original ASTORE/ALOAD or ISTORE/ILOAD must replace the candidate assignment DUP only where witnessed. Preserve array/error behavior; do not optimize expressions. [E5,E6,E7,E11] | High |
| S06 / 6 | Make mutually exclusive Java 17 pattern arms one `if / else if` statement. | Saved original boolean[] and char[] first operands use slots 3/4, second operand slot 5. Trial 02's two independent ifs are a negative witness. Only select when all branches return and bindings/narrowing exactly match. [E5,E6] | High/compiler-sensitive |
| S07 / 7 | Remove a redundant *source* monitor alias, retaining the one real lock read. | Client values original uses source lock local 1, javac monitor temporary 2, handler Throwable 3. Require original matching MONITORENTER/MONITOREXIT and exception regions after removing the extra alias. This never authorizes monitor-frame retagging. [E5,E14] | High |
| S08 / 8 | Compose S01 and S04 for an evidenced generated equals/hashCode family. | Preserve identity/type/canEqual guards, field/getter order, null sentinel 43, multiplier 59, Float.compare/Double.compare and receiver owners. Every changed call/branch needs a witness; preserve hashCode when already correct. [E3,E4,E12] | Medium; compound review required |

S08 is a bounded recipe over S01/S04, not an eighth independent lowering trick.
No entry is enabled for unattended application. The exact first prototype
recognizers cover only S01's six-instruction null test and S03's one missing
literal-null cast per constructor; the other entries are design proposals.

## Most actionable unaccepted source candidate

The entity-search event is
`com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/IHRRIHORRHOCOIOROOCIHROHHCOIRH.class`.
Its method is `ICOIIOIRORRHIOCIHRRIRCOICHOCHO()` returning the entity bridge.

Use `events-payload-v8/evidence/03-frames-bytecode.json`, JSON pointer
`/results/3/strictParserSupplement`, rather than the first-40-facts summary:

- Instruction ordinal 7: original `invokeinterface ParentWorld.bridge$getEntities:()List`,
  candidate invokes the same name/descriptor through the child-world owner.
- Ordinals 22/23: original `ASTORE 4; ALOAD 4`, candidate `DUP; ASTORE 4`.
- Ordinals 28-31: original `IFEQ target 31; ALOAD 4; ARETURN; GOTO target 10`,
  candidate `IFNE target 30; GOTO target 10; ALOAD 4; ARETURN`.
- There are exactly eight full differing facts: seven instructions and one
  StackMapTable, with 34 instructions on each side. Equal instruction counts
  therefore do not establish equal control flow. [E11]

The saved source's lines 26-29 contain the child-world receiver, assignment inside
an inverted compound condition, and continue. A combined **untested** S04+S05+S02
hypothesis is to retain the child-world local, widen only the collection-call
receiver to the original parent interface, then use explicit positive instance
and skin guards with a separate player-local initializer:

```java
// Navigation aliases only; resolve exact declarations from E11/E13.
for (Entity e : ((ParentWorld) world).bridge$getEntities()) {
    if (e instanceof ClientPlayer) {
        ClientPlayer player = (ClientPlayer) e;
        if (player.bridge$getLocationSkin().equals(this.skinLocation)) {
            return player;
        }
    }
}
return null;
```

This is a source sketch, not compiled evidence. The child interface explicitly
extends the original parent and the parent declares `bridge$getEntities()List`
[E13]. Confirm those declarations against the selected genuine compiler view,
then predict ordinal 7, the slot-4 store/load sequence and both branch targets
before proposing one new full-scope compiler hypothesis. Retain every failed
scope and require dependency-closed planning: simply dropping the six failed
owners already produced the saved subset compiler failure [E10]. The other five
owners should be handed to research 03 for declaration-order planning; do not
spend return/frame hypotheses on them.

## Hard blockers and forbidden automatic rewrites

1. **Live collection reference:** config store original LinkedHashSet at PCs 18
   and 59 versus candidate Set. The same local is captured by a `(Set)Predicate`
   invokedynamic and its helper accepts Set. Inspected javac uses the captured
   symbol's erased type both for frames and capture parameters. Changing the
   local to LinkedHashSet changes the capture; adding an alias introduces absent
   movement. `var`, intersection/type-variable spellings and random JDK changes
   are not a new evidenced hypothesis. Reopen only with a demonstrated lowering
   that preserves BOTH original instruction/helper descriptors and live frames.
   This is a bounded installed-compiler blocker, not a universal impossibility
   theorem. [E9]
2. **Live synthetic monitor reference:** network v7 original AtomicReference
   versus candidate Object remains after pruning. Installed JDK17/21/25
   `Gen.visitSynchronized` inspections all allocate `syms.objectType` for the
   compiler monitor temporary. S07 cannot repair a source-alias-free live monitor
   type difference. The outer and anonymous sibling do not make the failing
   three-class source closure complete. [E8]
3. **Adapter rejection:** missing candidate CONSTANT_Class metadata is a stop,
   not permission to insert a CP entry, add an artificial source reference/cast,
   select another encoding opportunistically, or run COMPUTE_FRAMES/MAXS. The
   existing pruner's `writeV` guard is explicit. [E15]
4. Never copy original instructions, Code, frames, maxima, exception tables or
   attributes into output; never retag live locals from an original frame.
5. Never strip unsupported Record/type annotations, weaken/fork the frozen
   verifier policy, suppress facts, relabel UNRESOLVED as a frame-only mismatch,
   or accept raw equality without parsing. [E16]
6. Never rewrite equals/hashCode to Objects.equals/hash, raw `==`, a new Lombok
   annotation, reordered fields, or a guessed generator version. Never replace
   Float.compare with primitive equality; preserve NaN and signed-zero behavior.
7. Never globally invert conditions, merge pattern arms, narrow/widen local
   declarations, move code across a finally/handler/monitor, reevaluate a lock,
   or add a captured alias to improve a frame table.
8. Never modify synthetic lambda/captured-field identities through these source
   templates; use only separately declared existing adapters and their gates.
9. Never count a matching nested/anonymous class in an incomplete source closure
   as a recovered complete source, or reuse saved observations as fresh tests.

The existing dead-local adapter operates only after separately proven candidate
liveness, includes exceptional pre-instruction edges and constructor/uninitialized
token pins, preserves non-StackMap bytes and checks idempotence. It can delete
dead local occurrences; it cannot refine a live Set or monitor reference.
Operand stacks stay unchanged. Adapter invocation is outside this research task.
[E15]

## Tests and gates before a new target hypothesis

1. Resolve one AST span and exact hash against a saved compiler source snapshot;
   reject drift, comments/string matches, overload ambiguity, or missing closure.
   Pin compiler/release/options and genuine declaration inputs.
2. Use full physical/unclipped canonical facts. Build a method-local ledger of
   stack effects, slot widths/lifetimes, branch targets, call owners/descriptors,
   evaluation order, and handler boundaries. Canonical target numbers in E1/E11
   are **instruction ordinals**, not byte offsets. Config PCs 18/59 are offsets.
3. For the proposed registry implementation, first add new synthetic positive and
   rejection metadata/AST tests listed in `result.json`: polarity, null guards,
   short-circuit side effects, protected regions, wide locals, pattern arm return
   shape, overloads, receiver widening, and monitor identity. These tests must
   not execute historical fixtures or client classes.
4. Register one material hypothesis with its expected *complete* difference
   reduction, source diff, exact affected methods, expected residual frames,
   compiler identity and closure plan. Deduplicate previous hypotheses, including
   rejected source versions. Do not turn different syntax into unlimited retries.
5. Only the coordinator, under separate authorization, may run a new pinned
   compiler/full strict scope and any existing candidate-only adapters. Keep all
   compiler outputs, nonzero scopes, raw/final reports, no-op stage hashes and
   bindings. Raw source-only success and adapted success remain distinct. For
   adapters, preserve CP/instructions/limits/handlers/non-frame metadata and
   require idempotence plus the unchanged external strict gate.
6. A remaining frame-only fact routes to liveness review; it is not an automatic
   prune recommendation. Fail closed on live refs, absent CP metadata, incomplete
   or unsupported facts. Neither a local classification nor saved MATCH admits
   the source closure or proves runtime behavior.

## Prototype measurement and integration boundary

Actual command (new metadata code only):

```text
py -3.14 -B decompiled/roundtrip-candidates/acceleration-research-v1/04-source-frame-patterns/prototype.py
```

Final run: exit 0; **24 new synthetic metadata controls pass**. It reads exactly
three saved JSON exports and writes only `prototype-results.json` beside itself.
The first development run had 19 passing controls; five cast-specific controls
were then added and the changed prototype rerun. No historical fixture ran.

- 21 saved network-v8 stage/class observations route to 14 metadata-equal
  observations (explicitly no fresh acceptance), three source-witness reviews,
  and four frame/liveness reviews. These are repeated saved stage observations,
  not distinct new class gains. The narrow recognizers find S01 in the raw null
  predicate and S03 in exactly two raw constructors.
- Six saved events-v8 failures route to one source-witness review and five
  declaration-order handoffs. The network-v7 live-monitor example stays blocked
  using a curated external evidence annotation; the prototype does **not**
  infer liveness from frame strings.

Input paths, sizes and current observed SHA-256 values are recorded in
`prototype-results.json`; they are research read pins, not reconstructed
historical pre-execution guarantees. Tests assert no automatic rewriting,
compiler admission or fresh acceptance. This prototype has no Java source parser,
classfile parser, CFG/liveness analyzer, compiler driver or transformation code.

Independent final metadata/reference check:

```text
py -3.14 -B decompiled/roundtrip-candidates/acceleration-research-v1/04-source-frame-patterns/validate.py
```

Exit 0; **76 checks pass**, including every indexed evidence path and line range,
all JSON pointers, three unchanged input read hashes, all registry evidence IDs,
the three narrow saved witnesses, and the entity-search eight-fact/34-instruction
claims. `validation.json` preserves the actual checks. This reads existing
metadata and writes only its own report; it invokes no historical code.

Coordinator integration: add a separately versioned metadata proposal stage
before compiler scheduling, with S01/S03 first. Keep source AST handling,
dependency closure and classfile acceptance in their existing owners. Share E11
with dependency/ordering planners and E8/E9/E15 with the scheduler's stop rules.
No shared tool or verifier was changed. No speedup or new target pass is measured.

## Evidence index (repository-relative paths)

All abbreviated scope paths below start at `decompiled/roundtrip-candidates/`.

- **E1:** `network-rules-v8/evidence/selected-full-facts.json`:
  `/stages/0/classes/3/facts`, `/stages/1/classes/3/facts`,
  `/stages/2/classes/3/facts` (null predicate); classes index 4 in the same stages
  (two Throwable casts). Complete report counts at
  `network-rules-v8/RESULT.md:31-44` and full strict JSON `/results/3`, `/results/4`.
- **E2:** `network-rules-v8/evidence/trial-02-source.patch:3-12,17-32,37-48`;
  final exception source at `network-rules-v8/sources-trial-02/com/moonsworth/lunar/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:35-44`.
- **E3:** `apollo-common-v7/evidence/bytecode-source-basis.md:5-11`;
  `apollo-common-v7/sources/com/lunarclient/apollo/common/ApolloEntity.java:34-60`.
- **E4:** `client-session-v7/RESULT.md:37-49,56-60`;
  `client-session-v7/evidence/source-patches.json:3-9`;
  `client-session-v7/sources/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:64-89`.
- **E5:** `client-values-v7/source-justification.md:7-10,18-20`;
  `client-values-v7/RESULT.md:62-64`.
- **E6:** `client-values-v7/src/com/moonsworth/lunar/client/util/CORCRIRHROCICICHRHCIRCIHRHCIIO.java:15-39`;
  corresponding `evidence/trials/trial01/sources/.../CORCRIRHROCICICHRHCIRCIHRHCIIO.java:12-38`;
  `client-values-v7/evidence/original-disassembly/CORCRIRHROCICICHRHCIRCIHRHCIIO.stdout.log:56-85,131-154`;
  `client-values-v7/src/com/moonsworth/lunar/client/util/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:20-29`
  versus `client-values-v7/evidence/trials/trial02/sources/com/moonsworth/lunar/client/util/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:20-30`.
- **E7:** `config-values-v8/RESULT.md:60-73,93-95`.
- **E8:** `network-rules-v7/RESULT.md:25-27,40,50`;
  `network-rules-v7/evidence/selected-full-facts.json`:
  `/stages/0/classes/8/facts` versus `/stages/6/classes/1/facts`.
- **E9:** `config-store-v6/source-representation-assessment.md:23-38,50-60,64-83,93-97`;
  `config-store-v6/RESULT.md:6-18,36-43`.
- **E10:** `events-payload-v8/RESULT.md:63-99,133-141`.
- **E11:** `events-payload-v8/evidence/03-frames-bytecode.json`:
  `/results/3/strictParserSupplement/allDifferences`,
  `/results/3/physicalMethodComparison`;
  `events-payload-v8/sources/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/IHRRIHORRHOCOIOROOCIHROHHCOIRH.java:21-31`.
- **E12:** `events-payload-v7/RESULT.md:54-62`;
  `events-payload-v7/evidence/03-source-changes.json`:
  `/changed/0/extra`, `/changed/0/originalEquals`, `/changed/0/candidateBeforeEquals`.
- **E13:** `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:6,13-14`;
  `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/COCICIOHOOIIHHHIRCHORHIIHOHRIR/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:24,35`.
- **E14:** `client-values-v7/src/com/moonsworth/lunar/client/util/IIOCHICCOCIOOHOOIRIROHRHHIOIHH.java:65-73`;
  `client-values-v7/source-justification.md:9`.
- **E15:** `fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java:250-262,279-282,357,383-409,423,440`.
- **E16:** `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java:14,291-309,1147,1164-1165`;
  coordination `README.md:19-28,34-48`.
