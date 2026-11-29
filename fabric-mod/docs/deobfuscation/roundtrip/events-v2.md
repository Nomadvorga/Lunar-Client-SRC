# Event source recovery, second cycle

Two previously compile-blocked contracts now have strict structural matches:
**DynamicEventMarker** and **TriggeredByAnnotation**. Their original declarations,
including the annotation's generic bound and runtime retention, are unchanged.
The final `events-v2.json` selects the annotation, base event and cancellable
event: **3 selected, 3 matches, 0 mismatches, 0 unresolved**, coordinator exit 0.
An independent explicit marker manifest selects **1 class, 1 match**, exit 0.
These are separate compilations, not a claim that all four declarations can be
compiled in one Java namespace or that the entire original JAR is recovered.

All target compilation used **Temurin JDK 17.0.19**, `--release 17`, `-proc:none`,
`-implicit:none`, an empty source path and existing local JARs. The coordinator
and unchanged strict verifier ran under **Temurin JDK 21.0.11**. No client class
was loaded or executed. All generated output is confined to the fresh directory
`fabric-mod/build/deobfuscation/roundtrip-agent-events-v2/`.

## Exact selection and results

For the table below, `E` abbreviates
`com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO`, and `T` abbreviates
`com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH`.

| Original class entry, relative to the JAR | Result / manifest |
| --- | --- |
| `E/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | Base event; strict `MATCH`, final manifest; retained first-cycle match |
| `E/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class` | Cancellable event; strict `MATCH`, final manifest; retained first-cycle match |
| `T/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class` | TriggeredByAnnotation; **new strict `MATCH`**, final manifest |
| `T/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | DynamicEventMarker; **new strict `MATCH`**, `events-v2/manifests/dynamic-marker.json` |
| `E/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | DebuggingEventBus; compiles; partial frame-type repair; strict `MISMATCH`, `events-v2/manifests/debugging-event-bus.json` |
| `E/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class` | Listener; unchanged raw source retained in `blocked/`; JDK 17 compilation fails with 16 errors |
| `E/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` and its original nested classes | Dispatcher; unchanged raw source retained in `blocked/`; JDK 17 compilation fails with 47 errors; emits no target classes |

Every `.class` actually emitted was compared, including any nested or synthetic
entry that would have been emitted. The three successful compilations emitted
3 + 1 + 3 classfiles (5 distinct entries); all seven output occurrences appear
in their strict reports. There were no emitted nested classes, synthetic classes
or original-absent methods to exclude. The three failed compilations emitted
zero target classfiles. The original dispatcher's nested record and enum were
inspected as original input evidence, not counted as recovered output.

## Package/class collisions: no required-type erasure

The existing lookup-only `hiddenClasspathClasses` mechanism was used without
changing the coordinator, compiler worker, JAR or verifier. The two hidden
classes are real original entries, independently extracted and hashed:

| Compilation | Hidden original class entry | SHA-256 |
| --- | --- | --- |
| Final annotation selection | `T/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `1158c5457f35fcf64432bd4e1ba25c839d20e4f5111f77635f3e560f9b01ffbb` |
| Marker-only selection | `T/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class` | `d51632f6db6e24f6d0209805b3600d298351f49328d973be20b72ec36a650661` |

The annotation still declares `Class<? extends T.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>`
using the real original class. That required bound is **visible** in the final
annotation compilation; it was neither replaced with `Object` nor hidden.
The marker declaration needs no reference to its colliding class and can hide
that class in a separate batch. Both successful worker logs confirm the exact
requested and observed exclusion.

A joint two-contract attempt retained the required bound and hid only the
annotation-package collision. It failed with one real `package ... clashes with
class of same name` diagnostic and emitted no classes. Its complete manifest,
command and log are retained as `joint-contracts-preserve-bound`. Hiding both
collisions would hide the annotation's required type, so that route was not used.
No merged class output or broader joint-build success is claimed.

## DebuggingEventBus: bounded source repair

The first-cycle candidate already matched all instruction and control-flow facts
while differing in three `StackMapTable` facts. The second-cycle delta declares
the listener-count local as `Object2IntOpenHashMap`, then widens it to
`Object2IntMap` at the `put` call. The original `new`, local slots, branches and
`invokeinterface Object2IntMap.put` are retained; javac emits no `checkcast` for
the widening cast. The loop-header frame now correctly records the concrete
`Object2IntOpenHashMap` type instead of `Object2IntMap`.

The unchanged strict verifier still rejects exactly these three facts; their
complete original/recompiled values are in
`events-v2/evidence/runs/debug-concrete-local/class-equivalence.json`:

1. Constructor `()V`: original chops the dead `this` local at the final return;
   javac retains the initialized receiver in a full frame.
2. `HRCCCRHOOHHIRRCRHIOIORORHCRHHH()`: the loop-header concrete type is repaired,
   but the original terminal frame has `[top, Object2IntOpenHashMap]`, while
   javac retains `this` and uses a chop frame.
3. `RRHICHRIRRRCORIIIOICHIOIROCCRO(Class)`: original full frames discard dead
   receiver, argument and temporary locals; javac retains lexical locals and
   emits append/chop frames.

No additional instruction, method, field, signature or annotation difference is
reported for this class. No source form reproducing those remaining frame forms
was established in this bounded cycle. No fake assignments, bytecode or frame
patching, verifier changes, or renamed members were introduced. The partially
improved candidate stays outside the passing final manifest, with its own
compilable manifest and strict failure evidence.

## Listener and dispatcher: retained original-source blockers

The read-only classfile metadata inventory confirms the Listener has superclass
`java/lang/Record` but **no `Record` attribute**. Its class attributes are exactly
`Signature`, `BootstrapMethods`, and `InnerClasses`. Its fields are
`CIRRHHCOHOCOIOHHOOCOCHRICHCRHH` and `IOCICCCIHRCOIRHRIIHCOHOIHRRORR`; its existing
accessors are `priority()` and `CCOHOHHOORIICIHOICHORCHOHORHOR()` respectively.
Its original bootstrap labels are `priority;consumer`, with handles to those
obfuscated fields.

A Java record using the original obfuscated field names would require matching
component accessor names absent from the original, add a `Record` attribute, and
change the generated bootstrap labels. A record using `priority` and `consumer`
would instead change the original fields and consumer accessor. Java record
syntax cannot suppress the required component accessors. The stated condition
for conversion based on original Record metadata is therefore not met. No
speculative record with extra methods was created. The actual unchanged-raw
compile log records the `classes cannot directly extend Record` diagnostic and
CFR's invalid `ObjectMethods.bootstrap` pseudo-expressions, with all 16 errors.

The dispatcher's nested pending-change class also extends `Record` without a
`Record` attribute. Its four obfuscated fields have differently named accessors
(`HOIHHHORRROHCRHICCIRIHCOHOCCCR`, `HIIOOOHRHIORIOHCIROICORICICCIH`,
`CCOHOHHOORIICIHOICHORCHOHORHOR`, and `priority`). The unchanged raw dispatcher
also fails on package/type collisions, generic captures, an illegal redeclared
lambda-local `consumer`, an `Object` indexed as an array, and enum generic
conversions. All 47 diagnostics are retained, rather than erasing required types
or replacing the dispatcher with a stub.

There is a further original-name compiler obstacle even beyond these errors:
the dispatcher has **seven `ACC_SYNTHETIC` lambda-body methods**, six named
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` with different descriptors and one named
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`. The exact descriptors and flags are retained
in `class-metadata.json` and `originals.javap.txt`. Ordinary javac lambda emission
uses compiler-created `lambda$...` names; manually declaring the obfuscated
helper bodies would lose `ACC_SYNTHETIC`. This cycle emitted no dispatcher
classfile, so it does not claim to have measured particular candidate lambda
names or solved that mismatch. The original enum's synthetic `$values()` method
is likewise input evidence, not a recovered-output match.

## Durable evidence and reproduction

All durable evidence is under `decompiled/roundtrip-candidates/events-v2/evidence/`:

- `evidence.json`: source/raw/dependency/compiler/tool hashes, all attempted
  manifests and outcomes, repairs, collisions, exclusions and limitations.
- `runs/*/command.json`, `report.json`, `compiler.args`, `compile.log`, coordinator
  stdout/stderr, compiler version and compiler/verifier build logs: actual runs.
- `runs/*/class-equivalence.json`: strict reports with every selected entry and
  every returned difference. Only the giant `original_only` names are removed;
  their exact counts, original class count and original-JAR hash remain.
- `original-index.json`, `class-metadata.json`, `inspection-commands.json`, and
  `disassembly/`: original entry hashes, read-only class/member/attribute inventory,
  exact inspection commands and full original/debug-candidate disassemblies.
- `validation.json`: equality of emitted/reported/compared class sets, original
  versus generated method inventories, complete retained difference counts and
  protected first-cycle/tool/original-input hash checks.
- `changed-files.json`: exact durable files written within the assigned scope.

From the workspace root, the two passing selections can be reproduced with
fresh output names:

```powershell
& 'decompiled/roundtrip-candidates/events-v2/evidence/run-roundtrip.ps1' `
  -RunName 'annotation-recheck' `
  -Manifest 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v2.json'
& 'decompiled/roundtrip-candidates/events-v2/evidence/run-roundtrip.ps1' `
  -RunName 'marker-recheck' `
  -Manifest 'decompiled/roundtrip-candidates/events-v2/manifests/dynamic-marker.json'
```

The wrapper invokes JDK 21's Java launcher on the unchanged coordinator and
passes the explicit JDK 17 javac path. Collision batches use the existing worker
with the sibling JDK 17 Java launcher and its real `ToolProvider` compiler; they
do not silently compile the targets with JDK 21. Exact arguments, tool hashes,
compiler version `javac 17.0.19`, and lookup-filter logs are retained. The debug
manifest is expected to compile successfully and fail strict comparison. Both
raw manifests and the joint-contract manifest are expected to fail compilation.
Choose a fresh run name for each attempt.

Only the assigned `events-v2` candidate tree, `events-v2.json`, this note, and the
new build-proof root were written. First-cycle files, original/raw sources, JARs,
shared tools, other agents' scopes, Git and Fabric runtime wiring were preserved.
No network, downloads, Gradle, nested agents, client execution, target bytecode
generation outside javac, frame patching or verifier weakening was used.
Structural matches are bounded by the unchanged verifier policy and establish
neither source-text identity nor whole-client behavioral parity.
