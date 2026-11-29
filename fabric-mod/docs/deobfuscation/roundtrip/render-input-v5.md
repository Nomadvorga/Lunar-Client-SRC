# Fifth-cycle render/input recovery

November 29, 2026. Final status: **ONE_NEW_ADAPTED_MATCH_COMPOSITE_FRAME_ONLY_MISMATCH**.
Two complete, independently registered source units were selected. Their final
strict observations total **1 MATCH, 1 MISMATCH, 0 UNRESOLVED, 0 missing original
entries**. New ordinary matches: **0**. New non-overlapping adapted matches: **1**.
The combined selected slice does not pass.

The owned candidate directory is
`decompiled/roundtrip-candidates/render-input-v5/`; its unique registration is
`fabric-mod/tools/deobfuscation/render-input-v5.json`. No historical workstream,
shared tool, accepted callback owner, Coordinates class or HUD-owned source was
modified. This work reads the sealed v4 evidence rather than replaying it.

## Exact selected identities

Let `G` be the exact internal prefix:

```text
com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

| Identity relative to G | Role | Final result | Original / candidate facts | Equal facts |
| --- | --- | --- | --- | ---: |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | Base component | adapted MATCH | 606 / 606 | 606 |
| `HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class` | Composite router | MISMATCH | 703 / 703 | 689 |

The new adapted MATCH is exactly:

```text
com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
original SHA256: 26751614afab0da9ac5a1187d73d7535409c42acd026c0d3ef74b1332fac5141
candidate SHA256: 14ea82347ecb49e59f70fb6726c59aa2f36caaac80c9a87fe09e1f3b554c1c26
```

[The strict report](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/base-pruned-strict.json)
uses the unchanged `resolved-class-structure-v1` policy. Novelty is checked
against the frozen 155 ordinary and 23 adapted identities, with no overlap;
see [baseline novelty](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/baseline-novelty.json).
This scope does not count concurrent v5 additions or modify a coordinator ledger.

## Independent base proof and historical carry

The base source did not need a source-level instruction change. V4's complete
named compiler output had exactly six StackMapTable fact differences. Its
source and named class were carried from the completed stage, with the source,
compiler command/result, full-fact report and class hashes pinned in the
[no-replay receipt](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/historical-no-replay-receipt.json).
Historical namespace-view, inverse-type and synthetic-name receipts are retained
separately, including the exact mapping, source provenance and transformation
audits. The base input is the completed named candidate class, SHA256
`f8a9f2e1e857070af162b55e50833aa333d317233fa58d742bbf116f0ebf65da`.
It is not any intermediate output from the rejected v4 pruning batch.

Before measurement, the unique v5 manifest registered this complete source unit
separately from the composite source unit. The unchanged generic compact
liveness pass was run once over its entire one-class closure, and succeeded.
Its [audit](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/base-prune-report.json)
reports 16 changed frames and 63 pruned local slots, idempotence and exact
preservation of non-StackMapTable bytes. The independent
[before/after fact gate](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/base-frame-only-gate-all-differences.json)
confirms that all six differing keys are StackMapTable facts. The transformed
class then matches all 606 original facts. Both complete outputs remain archived.

This new complete one-class proof does not repair or supersede the historical
composite rejection and is not described as a passing two-class slice. The old
rejection is retained intact. No original code, frames, flags, CP entries or
attributes are injected, and the tool's failure policy is unchanged.

## New composite source trial

Exactly one target compiler experiment was run, within the three-trial budget.
It compiles only the composite, emitting exactly one selected class and no
nested/anonymous class entries. Original binary interfaces, the base, bridge
types and other GUI types remain immutable compiler dependencies. Their source
closure and runtime integration are not claimed recovered.

The repairs reconstruct the original branch and local shapes:

* Positive callback blocks reproduce the original shared loop-tail branches.
* Keyboard visibility and child-result tests are separate guards.
* The occlusion helper declares its child inside the loop and explicitly breaks
  on equality, yielding original slots 5/6/7/8 for list/result/index/child.
* The recursive filter declares its constructed list as `List<C>`, reproducing
  original `invokeinterface List.add`/`addAll`, and uses a positive subtype block.
* Java 17 `instanceof` pattern variables reproduce the outer-screen and two
  child-screen temporaries and avoid v4's extra checkcast.

Exact original bytecode PCs, source assumptions and their justification are in
[source-repairs.md](../../../../decompiled/roundtrip-candidates/render-input-v5/source-repairs.md).
The final [source patch](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/composite-source.patch)
and [source provenance](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/source-provenance.json)
are hash-bound to the selected reports. Raw decompiler sources remain unchanged.

The target compiler is the actual installed JDK 17.0.19 `javac`, using
`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, an explicit
empty sourcepath and one explicit source filename. The historical audited
compiler namespace view is reused read-only by hash; it was not rebuilt.
Local Lombok 1.18.30, Guava 33.3.1-jre and FastUtil 8.5.15 are genuine dependency
inputs. ASM 9.8 core/commons/tree/analysis support offline tools. Every exact
dependency, executable and source hash is in command receipts. No downloads,
stubs or fabricated annotations are involved.

The new output passes inverse-type restoration and five explicit synthetic
method-name restorations. Original metadata provenance is checked separately;
the renamer receives candidate bytes and the pinned mapping. Every emitted
class is retained. The unchanged original oracle then reports 703 facts on
each side, 689 equal, and exactly 14 differences. All 116 v4 instruction
differences are gone. The source instruction stream is recovered under the
oracle policy, but the class still fails strict acceptance.

No ordinary compiler measurement was repeated: the unchanged class/package
namespace collisions already have sealed v4 diagnostics. This new experiment
is explicitly adapted evidence, and yields no ordinary match claim.

## Complete remaining differences

Every remaining difference is a `Code/StackMapTable` key in the composite.
There are zero remaining instruction differences, unsupported-attribute
observations or missing originals in this measured source unit.

Descriptor aliases used only to keep the following table readable:

```text
B = Lcom/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
K = Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
R = Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
```

| Composite method | Descriptor using aliases | Remaining fact |
| --- | --- | --- |
| `CCHRCIIOCOOCHICHORRHRRORCHOIOH` | `(FFI)Z` | StackMapTable |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(CK)V` | StackMapTable |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(BFF[B)Z` | StackMapTable |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `(Ljava/util/List;Ljava/lang/Class;)Ljava/util/List;` | StackMapTable |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | `(RFFZ)V` | StackMapTable |
| `HHHIHHHCCHIORIOORIHOICHOORCOOR` | `(FFI)Z` | StackMapTable |
| `IRHIHCICOOCRICRRHCIOOIRCOOIOIH` | `()F` | StackMapTable |
| `IROOICRHIOHHCHCHOCCRCROCRRCOHR` | `(FFI)Z` | StackMapTable |
| `OHCHCIIRRHCIOICIRRHHCRICOHCIOO` | `(I)Z` | StackMapTable |
| `OIHIOOCCCHCCROOIHIRCOIIRRRHRCC` | `(FFI)Z` | StackMapTable |
| `RCRCIRCCHIIHOCCRRICHICCCRHRHIH` | `(FFI)Z` | StackMapTable |
| `RHRIIIOICIOOICOHOIHHIIRORHORIR` | `(FFI)Z` | StackMapTable |
| `close` | `()V` | StackMapTable |
| `update` | `()V` | StackMapTable |

The authoritative [all-facts export](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/composite-trial-01-named-all-differences.json)
preserves every full method descriptor and both full frame values without
truncation. The [strict report](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/composite-trial-01-named-strict.json)
and its full original-only inventory are retained too. Each main-JAR unit's
strict report records the other 17,431 original entries outside that unit.

The current composite's javap constant-pool table independently confirms that
the keyboard type named by alias K has no CONSTANT_Class entry. It appears in
method descriptor UTF8 strings only. The unchanged pruning tool intentionally
rejects this condition when a full frame would need that class entry. The
[known-blocker receipt](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/composite-known-pruning-blocker.json)
retains the current candidate hash and the historical rejection hash. There was
no composite pruning invocation, CP injection, graft, or oracle invocation over
partial rejected outputs. No further unchanged source trial was justified.

## Invocations, diagnostics and seal

Fourteen new measured subprocess invocations are recorded once each in
[all-measured-invocations.json](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/all-measured-invocations.json):
one offline-tool bootstrap, one base snapshot, one base pruning pass, two base
strict comparisons and two full-fact exports, followed by one composite
compilation, inverse-type pass, metadata provenance check, method-name pass,
strict comparison, full-fact export and javap inspection. All exit 0 except
the intended base before/after strict gate and composite original strict check,
which exit 1. Those failure observations remain explicit. Three local shell
bootstrap/resume mistakes are recorded separately in
[development diagnostics](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence-development.md);
none caused any completed measured process to be replayed.

Every class output at every stage, including the failed composite stage, is
retained inside
[all-build-outputs.zip](../../../../decompiled/roundtrip-candidates/render-input-v5/evidence/all-build-outputs.zip).
The archive includes the offline tools and stable per-trial compiler source.
Its entry hashes and counts are verified in the accompanying receipt. The
original JAR is never included. There are no loose classes outside the permitted
ignored `fabric-mod/build/render-input-v5-recovery/` directory.

`protected-hashes.json` records unchanged before/after hashes for the main JAR,
strict verifier, shared tools/dependencies, frozen ledgers, carried v4 inputs,
the v4 source/report/script tree and used historical build artifacts. The main
JAR remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the verifier remains `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
The terminal `inventory.json` hashes all durable owned files, this document and
the unique new manifest, excluding itself. Its SHA256 is returned externally
after the final write, avoiding a circular inventory hash. No writes follow
the seal.

These are structural recovery proofs within the selected scopes. They establish
neither raw-byte identity nor original source text, JVM type-flow verification,
target execution, callback delivery, visual/HUD integration, native behavior,
or whole-client/runtime equivalence. No Git or delegation was used.
