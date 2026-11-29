# Events recovery cycle 3 — dispatcher implementation and representation barriers

**No new strict class match.** The full dispatcher now reports **24 javac
diagnostics**, compared with the prior 47. A separate, reversible required-type
alias reduces that to **22**, all at the nested pending-change record declaration
or CFR's three invalid `ObjectMethods.bootstrap` expressions. Neither full
dispatcher compilation emits a class. The Listener is retained unchanged because
its remaining defect is a Java/classfile representation barrier.

There is new compiled implementation evidence: the dispatcher's **complete
pre/post enum**, including real `wrapEvents` dispatch selection, compiles with
JDK 17 and has **all 94 opcode/operand facts equal** to the original. Its six
fields and all eight physical methods, including javac's synthetic `$values`,
retain their original identities. Seven methods have zero differing facts;
`wrapEvents` has one frame difference. The unchanged strict oracle rejects the
class for **three facts**: `InnerClasses`, `NestHost`, and `wrapEvents`'s
`StackMapTable`. This is bounded implementation progress, not a class match,
runtime proof, or source identity claim.

## Exact scope and measured attempts

Let `E` mean `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO`,
`D` mean `CRRRHIIOROHIIOHRHHHRHOHIHCROHC`, and `T` mean
`com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH`.

| Bounded source experiment | Compiler result | Emitted / compared | Strict result |
| --- | --- | --- | --- |
| 1. Repaired full dispatcher, original dependency JAR and two lookup-only exclusions | Exit 1; 24 errors | 0 / 0 | Unmeasured; no emitted target |
| 2. Same full dispatcher with one bijective required-dependency alias | Exit 1; 22 errors | 0 / 0 raw; 0 / 0 restored | Unmeasured; explicit empty restoration receipt |
| 3. Complete `E/D$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` enum, original binary name | Exit 0; 0 errors | 1 / 1 | 0 matches, 1 mismatch, 0 unresolved; 3 differences |

Exactly three source configurations were tested. The third configuration's first
worker invocation rejected an empty exclusion name **before obtaining the
compiler or creating a CompilationTask**. The wrapper was corrected and the
same unchanged source/options were passed directly to javac. Both failed wrapper
receipt and recovery receipts remain. Neither completed dispatcher compilation
was replayed. No fourth target-source configuration was attempted.

The ordinary `fabric-mod/tools/deobfuscation/roundtrip-batches/events-v3.json`
selects the repaired **full dispatcher**, and remains an expected compilation
failure. `events-v3/manifests/enum-subset.json` is the separate, plain original-name
enum selection. The aliased dispatcher is explicitly described by
`evidence/proof-01/adapted-experiment.json`; it is not inserted into an ordinary
roundtrip manifest or represented as a plain javac success.

## Source repairs in real dispatcher paths

Only local typing and bytecode-proven scope/control-flow recovery changed.
Fields, method declarations, signatures, annotations, inheritance, nested types,
and the pending-change object-method pseudo-expressions were preserved.
`JavacTask.parse()` comparisons confirm identical **65 declaration facts** for
the full dispatcher and nested types, and **9** for the unchanged Listener.
These checks parse only; they do not generate stub output or erase obligations.

The fresh original disassembly is
`events-v3/evidence/proof-01/original-javap-stdout.log`:

| Repaired source | Original bytecode evidence |
| --- | --- |
| Pending-list dispatch uses a raw local pending type, preserving one correlated erased consumer; assign `supplier.get()` directly to the existing `T` parameter | `(Class,Event,Supplier)V`: PCs 86–95 are `Supplier.get`, `checkcast Event`, store slot 2; PCs 109–115 read the existing consumer field and `Consumer.accept(Object)` |
| Supplier-dispatch result local is `T`, and the listener consumer local is raw | `(Class,Supplier)Event`: PCs 19–28 get/cast/store the event; PCs 65–76 call the original accessor, store a `Consumer`, and invoke its erased `accept`; PCs 116–121 pass that same event and supplier to pending dispatch |
| Rename the illegal lambda-local `consumer` to `listenerConsumer` | The original synthetic `([Listener],Class,Event)V` body uses separate local slot 7 for the accessor result and accepts the event at PCs 29–40; no extra method or state is needed |
| Paired dispatch uses separate `PRE` and `POST` event locals and an enhanced array loop; restore the cancellation pattern local | Four-argument private dispatch: pair is slot 7 at PC88; PRE value is slot 8 at PC105; PCs 117–177 use array slot 9, length 10, index 11, listener 12, consumer 13; PCs 189–206 perform `instanceof`, `checkcast`, slot-9 store and `isCancelled`; POST repeats the original array walk from PC266 |
| Pending-change replay uses a raw local pending item rather than independently captured wildcard field accesses | `OIHOIRCCRHOIIIRICRRRRCHOHIROOC()V` directly reads the item's original `Class`, `Consumer`, and priority fields and invokes the existing registration/removal descriptors |
| Enum `wrapEvents` passes typed supplier results to `Pair.of`, removing CFR's incompatible `Object` casts | Its original PCs 7–25, 36–46 and 52–62 contain the supplier gets, base-event checkcasts and erased `Pair.of(Object,Object)` calls; the compiled complete enum reproduces every instruction fact |

These source fixes remove the previously reported generic-capture, invalid array,
duplicate-local, and enum-return diagnostics in the measured runs. The 47-to-24
comparison also includes five namespace diagnostics removed by the two stated
lookup exclusions; it is not claimed as an isolated source-only controlled run.
The full dispatcher never reached successful generation, so its methods are not
claimed to match instructions or frames based merely on successful attribution.

## Dependency completeness and explicit alias experiment

The plain dispatcher excludes exactly these original **unused namespace
collision definitions** from lookup:

| Original internal class | SHA-256 |
| --- | --- |
| `T/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `1158c5457f35fcf64432bd4e1ba25c839d20e4f5111f77635f3e560f9b01ffbb` |
| `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | `a6161c0517b2069c4c6ef07b6625baad5a125fdf455179c2fbc5a842c46efb44` |

The actual annotation, feature-flag enum, marker, threaded-event interface,
Listener, and dynamic-listener implementation remain real dependencies. The
required dynamic-listener class is **not hidden**. It is both the `Optional`
element/method-reference owner and the annotation's generic bound.

Plain compilation still cannot resolve the marker and threaded-event packages
under the required class `T/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`. The separate alias
experiment maps exactly that internal type to
`recovery/eventsv3/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`, keeping its simple name, and
changes exactly four corresponding source type uses. ASM `ClassRemapper` maps
exact type identities in definitions/references/signatures/handles, and leaves
literal strings alone. It does not perform package-prefix replacement.

The class-only compile view retains all **17,432** original class entries;
**204** entries have **521** mapped type visits. All other class bytes remain
byte-identical. All 17,432 entries pass forward/inverse equality against the
original's ASM serialization. No access/synthetic flag, member name, opcode, or
frame content is intentionally changed; no frames are computed or copied.
The unchanged original JAR hash is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the compile-view hash is
`70eb56d4db2c78f504df6ec19c12836bd4e0e613dbe598dfd29f29aedc3cd959`.
The complete per-entry input/view hash and inverse audit is retained.

Inverse restoration runs into a separate output directory. This experiment
emits zero dispatcher classes, so generated inverse restoration is recorded as
**zero classes**, not as tested nonempty generated-type restoration. Raw and
restored output inventories/reports remain separate. Original extracted classes
are marked inspection **inputs**, and the compile view is a dependency; neither
is placed in candidate output or counted as recovered compilation output.

The available worker is `SyntheticApiCompiler.java`; a file named
`StandaloneSyntheticApiCompiler.java` was not found. Explicit synthetic dependency
visibility was unnecessary for these measured paths and was not requested.
Exposing dependency synthetic methods would not make generated dispatcher lambda
helper names and flags exact.

## Minimal remaining compiler and representation barriers

The observed full-dispatcher stopping point after namespace adaptation is
precisely **one** `classes cannot directly extend Record` diagnostic and **21**
invalid bootstrap pseudo-expression diagnostics. This does not establish that
later javac flow analysis or generation would otherwise succeed.

Both record-like original classes are major version 61:

| Class | Original fields / methods | Superclass | `Record` attribute |
| --- | --- | --- | --- |
| `E/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` (Listener) | 2 / 6 | `java/lang/Record` | Absent |
| `E/D$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` (pending change) | 4 / 8 | `java/lang/Record` | Absent |

The Listener's original constructor PCs 0–1 call `Record.<init>`. Its fields are
`CIRRHHCOHOCOIOHHOOCOCHRICHCRHH` and `IOCICCCIHRCOIRHRIIHCOHOIHRRORR`, while
the only corresponding accessors are `priority()` and
`CCOHOHHOORIICIHOICHORCHOHORHOR()`. The original ObjectMethods bootstrap labels
are `priority;consumer` and its handles name the obfuscated fields.

The pending-change constructor also directly invokes `Record.<init>` at PC1.
Its four original fields are `ICCICRCIHHHHOICIRCOORHIOOORROO`,
`ORIROOCCIOCOHCHRHIIOCRCRHCHHRH`, `HOIOORHRCIIIOIHRRCOIRIRHICCOCR`, and
`RHHOIRRHRIIRRHOCOHCHRRRIHRHORH`; its existing accessors are
`HOIHHHORRROHCRHICCIRIHCOHOCCCR`, `HIIOOOHRHIORIOHCIROICORICICCIH`,
`CCOHOHHOORIICIHOICHORCHOHORHOR`, and `priority`. Its bootstrap labels are
`register;event;consumer;priority`. A normal Java record with those obfuscated
field names mandates additional matching-name component accessors and record
metadata. A record with the bootstrap labels instead changes the fields and
existing accessor inventory. Direct `extends Record` is rejected. No such
conversion, accessor fabrication, Object-superclass substitution, or object-method
stub was attempted.

There is an additional **bytecode-established, not newly compiler-isolated**
source-flow obstacle in the dispatcher's existing
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable,Class)V`: it has no `Exceptions`
attribute, directly throws its `Throwable` argument at PCs **23** and **39**, and
contains a catch-all covering PCs **0–71**, handler **74**, rethrow **76**. CFR
omits that handler from its source. Ordinary direct Java rethrow of this arbitrary
checked argument is not accepted without an altered throws/generic contract or a
compiler transformation such as the original Lombok-style sneaky-throw lowering.
An added cast/helper call would add instructions, and adding a method or changing
the method signature would violate the retained inventory. This cycle preserves
the original spelling and does not claim this later obstacle was compiler-cleared.

The original dispatcher also has exactly seven original-name `ACC_SYNTHETIC`
lambda-body methods, retained in full metadata and javap evidence: six overloads
named `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` and one
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`. They remain a generation-identity obstacle;
ordinary javac lambda names or manually nonsynthetic declarations would differ.
No dispatcher class was emitted, so no generated-name measurement is claimed.

## Complete enum implementation comparison

The isolated source uses the original **binary** name as a top-level Java enum
whose identifier contains `$`. It provides the whole enum rather than a wrapper
outer class, copied original output, partial method replacement, or stub sibling.
That makes the missing nesting metadata explicit and unavoidable in this source
form. The original parent/sibling are not regenerated by this experiment.

| Original method | Instruction facts | Other returned differences |
| --- | ---: | --- |
| `$values()` | 15 equal | None |
| `<clinit>()V` | 27 equal | None |
| `<init>(String,int,boolean,boolean)V` | 11 equal | None |
| `isPost()` | 3 equal | None |
| `isPre()` | 3 equal | None |
| `valueOf(String)` | 5 equal | None |
| `values()` | 4 equal | None |
| `wrapEvents(Supplier,Supplier)` | 26 equal | `StackMapTable` only |

There are **134 equal canonical facts** and **3 differing facts**. All original
and generated facts, every method's counts and complete difference values are
exported read-only from the **unchanged oracle parser**; no names are aligned or
renamed for comparison. The oracle's own compact result contains all three
differences. The frame difference keeps javac's live receiver/suppliers, while
the original drops dead locals using full frames. No frame adjustment was made.

Original enum SHA-256:
`f251a6a9188262efc266192a6187f5d455e4e2c5617b0d8b51cb323baaeff940`.
Generated plain enum SHA-256:
`06a852351e4809f303f3aed7ad5a0eb9aecbce0c9f9f0b5a29301c813a51013a`.

## Durable evidence and reproduction

Everything generated is under
`decompiled/roundtrip-candidates/events-v3/evidence/`, including classes and the
compile-only view. No build directory outside the owned scope is used.

- `proof-01/*-command.json`, `*-result.json`, stdout/stderr logs and compiler
  argument files record actual commands and failures. Compiler, source,
  dependency, helper, manifest and class hashes are retained.
- `proof-01/original-entry-hashes.json`, original metadata and full fresh javap
  cover the dispatcher, both nested classes, Listener, and collision dependencies.
  Every physical method, including synthetic methods, is included.
- `proof-01/03-plain-enum-subset-strict.json` is the unchanged strict oracle's
  selected report. Only the giant original-only names list is removed; its count
  **17,431**, original total **17,432**, JAR hash, limitations and all differences
  remain. Every emitted class is compared. Empty outputs explicitly have no
  measured differences rather than zero differences.
- `proof-01/03-plain-enum-subset-all-facts.json` exports every fact and all eight
  method summaries using the exact original parser. It supplements the oracle
  decision and does not alter it.
- `proof-01/source-analysis/` confirms unchanged source declaration inventories.
  `validation.json`, `evidence.json`, `source-repairs.json`, and
  `artifact-inventory.json` retain final validation, provenance and scope hashes.

From the workspace root, a fresh reproduction is:

```powershell
& 'decompiled/roundtrip-candidates/events-v3/reproduce.ps1' -Run 'reproduction-02'
& 'decompiled/roundtrip-candidates/events-v3/analyze-source.ps1' -Run 'reproduction-02'
```

The fixed reproducer executes the same three source configurations. The separate
`recover-enum-invocation.ps1` is a one-time, receipt-guarded recovery for the saved
`proof-01` wrapper failure; it must not be rerun. Each run requires a new label.

Target compilation uses actual **Temurin javac 17.0.19**, release 17,
`-proc:none -implicit:none -g:none`, UTF-8 and an empty sourcepath; the lookup
worker uses the matching JDK17 Java launcher. Inspection, reversible alias helper
and unchanged strict oracle run with **JDK21 21.0.11**, all with 768 MiB heap caps.
ASM 9.8 dependencies are byte-identical local cached artifacts, with cache and
copy hashes checked. No target client class is defined or executed.

Written scope is exactly `decompiled/roundtrip-candidates/events-v3/**`,
`fabric-mod/tools/deobfuscation/roundtrip-batches/events-v3.json`, and this note.
The protected prior events/FPS evidence, original JAR and shared tool hashes are
checked at completion. Of 266 preexisting file occurrences, 263 were unchanged.
Three outside-scope changes were observed: `PruneDeadFrameLocals.java`,
`RestoreSyntheticMethodNames.java`, and `roundtrip-batches/coordinates-v3.json`.
None is used by this pipeline, and none was edited or restored by this agent.
Their before/after hashes are retained in `protected-after.json` and
`preservation-assessment.json`; the author of those changes is not established
here. The original JAR, actual oracle/compiler worker, and prior events/FPS files
remain unchanged. No Git, network, Gradle, runtime wiring, nested agent,
prior-file edit, member renaming, verifier weakening, original-output substitution,
or opcode/frame grafting is used. No whole-client or behavioral parity is claimed.
