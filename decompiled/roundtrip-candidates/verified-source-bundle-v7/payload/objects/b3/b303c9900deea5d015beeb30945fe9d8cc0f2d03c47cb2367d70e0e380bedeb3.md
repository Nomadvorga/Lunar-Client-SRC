# Sixth-cycle composite source/compiler hypotheses

Prepared before the only proposed target compilation, November 29, 2026.
All statements about the old result refer to saved v5 measurements, not a replay.

## H1: narrower local declaration with widening invocation receivers — trial 01

The v5 private recursive filter declares `List<C> arrayList = new ArrayList<C>()`
to retain the original `invokeinterface List.add` and `List.addAll` instructions.
Its saved original StackMapTable fact instead records `java/util/ArrayList` for
local slot 3 at the loop header and exit. The saved compiler candidate records
`java/util/List` at both locations. The result type of this local and the source
type of an invocation receiver need not be identical.

The proposed source changes only three expressions in this method:

```java
ArrayList<C> arrayList = new ArrayList<C>();
((List<C>) arrayList).add((C) child);
((List<C>) arrayList).addAll(recursiveResult);
```

The last two lines illustrate the receiver change; the actual source retains
all original obfuscated identifiers and argument expressions. No statement,
branch, local slot, member descriptor or target invocation is intentionally added.

Evidence from the actual installed JDK 17.0.19 source archive:

* `Gen.java` lines 2227–2238 emits `checkcast` only when a reference cast target
  is not a static supertype. `List<C>` is a supertype of `ArrayList<C>`.
* `Code.java` lines 1324–1339 obtains frame local types from
  `lvar[i].sym.type`, then erases them. The declaration should therefore produce
  an `ArrayList` local rather than `List`.
* `ClassWriter.java` writes those computed frame types, not source-level
  generic spelling. No frame is authored by this experiment.

Prediction: every previously equal non-frame fact remains equal, while the
recursive filter's local-3 verification type becomes `ArrayList`. The full class
is still expected to fail because dead receiver/parameter locals remain live
under javac. No pruning stage is authorized by H1. A successful local-type change
is diagnostic progress within one residual fact, not a new accepted identity.

Budget: one new target compile. Do not repeat it for debug options, compiler
versions or unmodified source merely to obtain another receipt.

## H2: lexical blocks around loops or parameter last use — rejected before trial

The installed JDK 17 `Gen.initCode` (1046–1062) defines `this` and all parameters
at method entry. `Gen.visitBlock` (1094–1103) calls `endScopes(limit)`, where limit
is the register count at block entry. `Code.endScopes` (2229–2235) ends only
registers at or above that limit. Braces can shorten new block-local lifetimes;
they cannot end slot 0 or method-parameter scope. This fails to explain original
`TOP` receiver/parameter positions in `close`, `update`, keyboard forwarding,
the mouse routes and the screen-height helper. The original filter's dead input
list parameter is another such position. No compile trial is justified.

## H3: JDK 21 --release 17 or debug-info switches — rejected before trial

The genuine installed JDK 21 source was inspected separately. It retains the
same entry initialization and frame-local declared-type construction. Its source
is hash-bound beside JDK 17's. This inspection does not establish identity of
the full compilers; it defeats the specific claim that this version switch would
introduce last-use receiver/parameter liveness. Debug variable retention is
controlled separately by `Code.putVar`; the initialized locals used to build
frames are not inferred from the emitted LocalVariableTable. No blind version
or debug-option sweep is justified.

## H4: source expression to materialize the absent keyboard class — not a trial

The saved named class has no CONSTANT_Class for the keyboard parameter owner.
The unchanged generic pruner requires that entry for a full frame retaining the
live keyboard parameter after dropping dead `this`. A class literal, checked
cast or `instanceof` would introduce instructions or target this forbidden CP
workaround. A widening/no-op cast does not emit `checkcast` or add that class
entry. Extra throws/member/annotation metadata changes unrelated facts and is
not an instruction-preserving frame solution. No constant-pool insertion, old
pruner retry, modified pruner, target-specific frame generator, original frame
copy or oracle change will be attempted.

These rejected hypotheses are bounded explanations for not spending trials;
they are not a proof that all possible Java source/compiler representations are
impossible. Accepted base/callbacks and input/HUD/Coordinates owners are outside
the selected source unit.
