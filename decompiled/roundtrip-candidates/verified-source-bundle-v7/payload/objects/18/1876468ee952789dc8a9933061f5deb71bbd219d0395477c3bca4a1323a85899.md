# Sixth-cycle render composite

November 29, 2026. Workstream 9/15. Status:
**BOUNDED_SOURCE_TYPE_REFINEMENT_NO_NEW_MATCH**.

One new source/compiler hypothesis recovers the recursive filter's narrower
`ArrayList` frame-local type with no instruction regression. The complete
one-source/one-class scope remains **0 MATCH, 1 MISMATCH, 0 UNRESOLVED, 0 missing**:
703 original facts, 703 candidate facts, 689 equal and fourteen StackMapTable
facts still differing. **New ordinary entries: `[]`; new adapted entries: `[]`.**

The owned candidate and complete result are
[render-composite-v6/RESULT.md](../../../../decompiled/roundtrip-candidates/render-composite-v6/RESULT.md).
The selected owner is exactly:

```text
com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
```

## New source representation and measured outcome

The preceding [render/input v5](render-input-v5.md) resolved all 116 historical
instruction differences but left fourteen frame facts. Its filter local was
declared `List<C>` to generate the original `invokeinterface List.add/addAll`
instructions, while the original frames used `ArrayList` for that local.

The new source declares `ArrayList<C> arrayList = new ArrayList<C>()` and applies
the widening receiver cast `((List<C>) arrayList)` only at `add` and `addAll`.
The installed compiler's `Gen.visitTypeCast` omits a runtime cast for a static
supertype; `Code.emitStackMapFrame` uses the declared local symbol type.
[HYPOTHESES.md](../../../../decompiled/roundtrip-candidates/render-composite-v6/HYPOTHESES.md)
documents this justification before the actual compile.

The single new JDK 17.0.19 compilation validates both predictions. The only
changed candidate residual value is the filter's appended local type, now
`java/util/ArrayList` rather than `java/util/List`; later chop frames inherit
that type. All original non-frame facts remain equal. The same frame fact still
differs in receiver/parameter lifetime, so no whole StackMapTable fact becomes
equal. The other thirteen residual values are unchanged.

The [full residual comparison](../../../../decompiled/roundtrip-candidates/render-composite-v6/evidence/residual-comparison.json)
retains all exact v5/v6/original frame values. The
[new all-facts export](../../../../decompiled/roundtrip-candidates/render-composite-v6/evidence/trial-01-all-differences.json)
and [complete strict failure](../../../../decompiled/roundtrip-candidates/render-composite-v6/evidence/trial-01-named-strict-full.json)
are not truncated or replaced by a passing subset.

| Identity | SHA-256 |
| --- | --- |
| Original composite | `b034123d8ec8fd6bcf24cdf073870bde975830a9399c74e53c4fda2918f71b6a` |
| Saved v5 named candidate | `ffd3b0302ba0fab66bee794526e9bb248f382a47deb229dc7b1807bdec34247f` |
| New v6 named candidate | `e7a08a17c4b9d0bceb954610444856abc8bde1941beafa5edc1aebdbe2de522f` |

## Why trials stop here

One of the three permitted new target compiler trials was used; no final passing
subset compile was used. The installed JDK 17 and 21 compiler sources were
inspected and hash-bound. Their entry code defines `this` and all parameters,
while lexical block termination clears only registers allocated within that
block. Braces and blind debug/compiler-version sweeps therefore have no supported
mechanism to reproduce the remaining dead receiver/parameter frame slots.
This bounds the rejected hypotheses without claiming all possible representations
are impossible.

The new javap inspection independently confirms the old missing CONSTANT_Class
for the keyboard parameter owner. It still appears only through descriptors
rather than an explicit class constant usable by the unchanged pruner. The
[current blocker receipt](../../../../decompiled/roundtrip-candidates/render-composite-v6/evidence/current-pruning-blocker.json)
pins the new candidate and historical rejection. There is no pruner invocation,
CP insertion, original frame/code graft, authored original-target frame fix,
oracle weakening or use of partial rejected outputs. Reported frame positions
are normalized instruction ordinals, not bytecode PCs.

## Closure, dependencies, audit and seal

Only the composite source is compiled. It emits exactly one class, with zero
nested/anonymous/additional synthetic class files. Five existing lambda methods
are included and receive the established candidate-only name restorations.
Raw, inverse-type and named stages retain that entire closure. Accepted
base/callbacks and input/HUD/Coordinates owners are excluded from selected
sources and gains; binary dependency availability is not source recovery.

Seven measured subprocesses have complete argv/input/output/exit receipts:
javac, inverse types, method-name provenance, method-name restoration, strict
comparison, all-facts export and javap. Every exit is 0 except the expected
strict MISMATCH exit 1. Actual installed JDK 17.0.19 javac uses `--release 17
-proc:none -implicit:none -g:none -encoding UTF-8`, one explicit filename and an
empty sourcepath. The tool JVM is actual JDK 21.0.11. Existing audited namespace,
genuine local Lombok/Guava/FastUtil/ASM dependencies and offline tool classes are
hash-pinned. No download, stub, target loading/execution or tool rebuild occurs.

[The invocation inventory](../../../../decompiled/roundtrip-candidates/render-composite-v6/evidence/all-measured-invocations.json),
[no-replay receipt](../../../../decompiled/roundtrip-candidates/render-composite-v6/evidence/no-replay-receipt.json),
old source/compiler/stage receipt copies, complete class/source/audit ZIPs and
all failed scope diagnostics are durable inside the new subtree. The archives
exclude original target class bytes and verify every included stage output.
The [deduplication receipt](../../../../decompiled/roundtrip-candidates/render-composite-v6/evidence/deduplication.json)
checks 192 ordinary, including three manual entries, and 41 nonordinary adapted
identities: 233 distinct. This work adds zero identities and excludes concurrent
sixth-cycle gains.

`protected-hashes.json` records unchanged before/after consumed input pins.
The original JAR remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the strict verifier remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
The terminal `inventory.json` includes this doc and every durable owned artifact
except itself. There is no new registered manifest for this manual adapted proof.
Only the new subtree, this matching new doc and unique ignored build output are
written. No Git, delegation, old edit or background write occurs.

The result establishes a local source-representation refinement under the strict
structural policy. JVM verification, runtime behavior, visual parity, callback
delivery and whole-client equivalence remain unproven.
