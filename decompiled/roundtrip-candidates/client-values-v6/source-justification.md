# Client values v6 source and bytecode justification

All ten units have original owners under `com/moonsworth/lunar/client/util/`.
The original JAR, raw CFR Java bytes, every original source-owner class closure,
and full `javap -v -p -c` output are pinned in `selection.json`,
`protected-hashes.json`, and `evidence/original-disassembly/`. The recovered Java
is in `src/`; exact compiler source snapshots remain under each trial.

These are client-owned utilities, not shaded library source recovery. The
geometry units use JDK `java.awt.geom` value APIs without rendering; the other
units use JDK scalar, collection, regex and enum APIs. `lombok.Generated` is a
genuine existing standalone annotation dependency, never a recovered/countable
class. No Apollo, HUD math/helper, Coordinates, input, rendering/resource,
network, settings, lifecycle or event owner is selected. In particular, the
nearby utility math, corner/direction enums and render-related utilities seen
during screening were not compiled. The earlier HUD math S/C owners live under
the distinct `client/OHICCRROROHOORIOHHOIHIHHIRCOHC/...` subtree.

## Complete source units

Names below are relative to `com/moonsworth/lunar/client/util/`.

| Source owner | Original behavior represented by the recovered source | Closure and result |
| --- | --- | --- |
| `HCRCOOIIRICOIRIOORHHHHIICHIRCC` | Line slope/intercept and optional line intersection point; generated private utility constructor | One ordinary class |
| `HIICRROROOHOHROORCHHCIIRRCIORC` | Generic public-value holder with empty/value constructors | One ordinary class |
| `ORHHHIOORROROCCHCIRHHCIHHHIHRC` | Generic private-value holder, set/get and two constructors | One ordinary class |
| `IHCIOIHHOIIRHHRCCCICOHCCRHOHCI` | List swap-with-last removal returning the removed element | One ordinary class |
| `RHOIROOICIIRHHIHICCHOCCHIOHROO` | Generic map builder; put, putAll, putIfAbsent, computeIfAbsent and map getter | One ordinary class |
| `ORRHHIHHRIOOHOHIROIRRCIOCOCCCO` | Singleton `INSTANCE` enum including compiler-generated `$VALUES`, `$values`, values/valueOf and initialization | One ordinary class |
| `HCCHCOOHHRCRCCOROCHHCHRIIRCIRR` | Rectangle data, bounds, intersection/containment, reset, generated accessors and constructors | One adapted class |
| `IHIHROICRRHCROCIIIOOHIIHICORIH` | Numeric interval/history data, undo/redo stacks, named-instance map and three-float snapshot | Adapted outer plus ordinary named nested class |
| `CHRCRHIHIIIHCRIHHOHHCCCHHHICOC` | Roman-numeral regex validation, replacement and integer conversion; private numeral/value enum | Adapted outer plus ordinary named nested enum |
| `IOCOCCRCOORRCRIIHHHICRROHROROC` | Two-value generic pair, exchanged-order equality, hash and generated accessors/constructor | One adapted class |

The pair's pre-existing equality/hash semantics, the line helper's arithmetic
edge cases and all other source semantics are retained; no correctness repair
beyond recovering the original source representation is claimed.

## Actual source changes

Eight sources are byte-identical to raw. Exactly two source files differ:

1. `IOCOCCRCOORRCRIIHHHICRROHROROC.equals`: CFR's separate negative type test and
   cast becomes Java 17 pattern binding in the negative test. Original bytecode
   offsets 0–17 test/cast/store before the false return and then join; the
   trial-01 cast-after-return source produced different instructions. Trial 02
   eliminates every instruction difference, leaving exactly one StackMapTable
   fact. This is Java source syntax recovery, not an original-bytecode graft.
2. `CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIHIRIIIRROHCCHORHICHICCIHIICC`: CFR's
   negative condition plus `continue` becomes a positive `if` around the existing
   replacement body. The original skips that body directly on validation
   failure; the negative-continue Java emitted a separate backward jump. Trial
   02 eliminates all instruction differences and leaves exactly two
   StackMapTable facts across the outer class. All expressions and calls remain.

The source hashes and exact edited source bytes are preserved in trial 02,
trial 03 and the final source-closure ledger. No original Code or frame bytes
are copied into a candidate.

## Declared adapted frame stage

All originals have classfile major 61, and the singleton enum includes `$values`;
actual installed JDK 17 is selected. All three target compiler invocations use
`--release 17 -proc:none -implicit:none -encoding UTF-8`, an empty sourcepath,
the genuine standalone Lombok archive and only the explicit source files.
The source launcher for the strict oracle uses the same installed JDK 17.

The existing `PruneDeadFrameLocals.java` remains byte-identical, SHA-256
`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`.
It is compiled once for this new scope against genuine existing ASM 9.8
core/tree/analysis archives, snapshotted against exact final compiler bytes,
and run once with uniform `compact` encoding over the complete twelve outputs.
It receives candidate class files and its own source pin; it receives no
original JAR, original disassembly, original code or original frame inputs.

The stage changes only StackMapTable bytes and their enclosing lengths in four
outers: Roman parser 7 frames/11 slots, rectangle 4/8, numeric history 4/4,
pair 6/13. The other eight classes remain byte-identical to their compiler
outputs. Its full per-method liveness report and exact input snapshot are
durable. No type/namespace, synthetic-name, captured/static-member,
constant-pool insertion, attribute-stripping or metadata-restoration stage is
used. Adapted results are explicitly separate from ordinary compilation.

## Source closure and limits

All original classes belonging to the ten source stems are selected: ten
outers and two named nested classes, with no omitted anonymous/synthetic class
outputs. The original enum's synthetic methods and fields are compared as
part of the enum class. Every compiler output is archived and strictly checked,
including every output of a failed source scope. The two nested ordinary
matches do not make their enclosing raw source units complete; their complete
source units pass only after the declared adapted outer stage. Six complete
source units are ordinary; all ten are complete in the final mixed pipeline.

The raw scopes remain failures (8/12, 1/3 and 8/12), with all observed facts
and original-only lists preserved in full reports. The final adapted scope is
12 MATCH, 0 MISMATCH, 0 UNRESOLVED, zero errors, strict exit 0. This proves
only the unchanged oracle's `resolved-class-structure-v1` selected equality.
No target was loaded, instantiated or executed. No runtime equivalence, JVM
type-flow verification, whole-client source/linkage/build closure, source-text
identity, unrestricted geometry correctness or behavior parity is established.
