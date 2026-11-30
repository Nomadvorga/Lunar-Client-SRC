# Client values v8 source and bytecode justification

Cycle date: 2026-11-30. Frozen final-seven HEAD:
`f6236bd3d781cfab851946397d3eccfc41320677`. This block selects six new
general helper units, disjoint from all 449 frozen accepted identities and
the 92 separately excluded Apollo option holders. Original and candidate
class files are inspected statically; no target class is loaded or executed.

All six final source files are byte-for-byte copies of their pinned CFR raw
sources, including provenance comments. There are no patches, invented
checked exceptions, generated stubs, fabricated annotations, or declaration
substitutions. `evidence/trials/trial01/inputs.json` records each source SHA,
the actual compiler-input SHA and the identity namespace bridge. Every unit
has exactly one original class and exactly one emitted class; the original
archive contains no `$` closure entries for any selected owner.

## Native source closures

All paths below are relative to `com/moonsworth/lunar/client/util/`.

| Source stem | Static role | Native raw strict result |
| --- | --- | --- |
| `CCOICHHORHHIHOCCROHHOHORCOOCII` | Three regex string constants and their real `RegExp` annotations; public constructor | MATCH |
| `COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | Message-only `RuntimeException(String)` subclass | MATCH |
| `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` | Generic consumer interface with default try/catch wrapper around its abstract consumer method | One StackMapTable differing fact |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | Collection-builder extension with annotated varargs-to-collection delegation | MATCH |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | Base collection-builder interface with annotated varargs delegation | MATCH |
| `RORRORIHIIOIOOIRHIHIIIHROCOHHR` | General UUID/string/int-array conversions; generated utility-class constructor | MATCH |

The UUID helper contains only JDK UUID/string/array operations and its
utility-class constructor, with no authentication, session, networking or
client lifecycle owner. The selected collection interfaces contain no
configuration, event or rendering specialization. These are helper owners,
not claims of independent application integration.

Original disassembly is retained for all six selected owners. The native
comparison proves equality of the oracle's recognized canonical facts for
five classes. The complete raw six-class strict report retains the sixth
class's one difference and all original-only entries; no selected failure
is discarded or replaced by a passing-only compiler scope.

## Candidate-only frame stage

The exception-consumer's native instructions and all other recognized facts
already agree; the single raw differing fact is its `accept(Object)`
StackMapTable. The existing, unmodified `PruneDeadFrameLocals.java` is applied
uniformly to all six native class files. It receives no original class file,
code, frame or original archive argument. It computes candidate local
liveness and uses its existing fixed `uniform-compact-v1` policy.

For the consumer, both candidate frame sites at instruction bytecode offsets
10 and 15 have empty live-local sets. The tool removes dead local slots 0
and 1 from each frame, for two changed frames and four removed slot
occurrences, while preserving both operand-stack states. Its proof report
checks that only StackMapTable attribute bytes and the enclosing attribute
lengths change, checks idempotence, and verifies unchanged input and tool
bytes. The other five classes are exact byte-identical no-ops. No
constant-pool insertion, metadata stripping, instruction copying, original
frame grafting, new transformation implementation, `COMPUTE_*` use or
constant-pool rejection workaround occurs.

The final unchanged strict oracle reports all six classes MATCH. The five
byte-identical native matches are ordinary manual results. The transformed
consumer is adapted. Its source unit is wholly adapted; it contains no
nested classes. No unit is mixed, partial, failed-compile-only or
individual-only.

## Screening boundary

The initial five-owner screen covered seventeen original class files. The
queue (two-class closure), array-backed map (seven-class closure) and
tri-state container (six-class closure) have unsupported type-annotation
attributes in six enclosing or nested identities altogether. All fifteen
identities in those three closures are excluded without target compilation.
Their static disassemblies and unsupported facts remain in
`evidence/initial-screening.json`; they are neither successes nor failed
compiler scopes. The later selected four additional owners contribute four
new static disassemblies. A recursive utility inventory was inspected to
find general collection and exception candidates, with all raw files pinned
before their contents were read.

Only one new target compiler hypothesis is consumed. The second and third
hypotheses and the optional registered passing subset remain unused. No old
compiler, strict comparison, adaptation, fixture or target measurement is
replayed. Older accepted classes and source units are not counted again.

## Exact declaration view and proof limits

The target compiler's only non-JDK classpath is an owned five-entry exact
annotation view: unchanged original-JAR `RegExp`, `Language`, `NonNls` and
`Contract` bytes, plus genuine already-local Lombok 1.18.30 `Generated`
bytes. Entry ownership and annotation flags are checked. Duplicate archive
entries, selected multi-release variants and selected target-owner overlap
are rejected. `evidence/dependencies.json` records every donor archive SHA,
class SHA, reference closure and resulting view SHA. The whole client JAR
and whole donor JAR are never put on the target compiler's classpath.
Annotation processing and implicit source loading are disabled.

These results establish selected structural equality under
`resolved-class-structure-v1`. They do not establish original source-text
identity, runtime semantics, JVM verification, linking, full dependency
closure, whole-client compilation or native/network/pixel parity. The
oracle's existing first-forty-differences and display bounds are unchanged.
