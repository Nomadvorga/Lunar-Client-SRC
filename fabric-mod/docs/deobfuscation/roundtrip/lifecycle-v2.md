# Lifecycle v2: six new original-name structural matches

The registered `lifecycle-v2` batch compiles six original lifecycle support
contracts/helpers with **actual javac 17.0.19**, then runs the unchanged
`OriginalRoundtrip` and `RecoveredClassVerifier` under **Java 21.0.11**.
The final result is **STRUCTURAL_MATCH: selected=6, matched=6, mismatched=0,
unresolved=0, original_missing=0, errors=0**, policy
`resolved-class-structure-v1`.

All six selected source files are byte-identical to their CFR raw inputs. Their
original packages, class names, members, descriptors and generic signatures are
retained. The old `ModuleLifecycleStage` enum is not selected or counted again.
There are 17,432 original class entries and 17,426 unselected entries in this
proof. This is a selected structural result, not whole-client parity, source
identity with the unavailable original Java, or a runtime test.

## Exact selected scope

In this table, `P` means
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC`, and `S` means
`P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`. These are documentation abbreviations only.

| Original class entry, excluding `.class` | Scope retained | Final status |
| --- | --- | --- |
| `P/COIRICIRIIORIRCORHOHICHOHHHRHO` | Boolean contract and its static factory | MATCH |
| `P/CRHICOOOCRHRIIHHOHHCRHICHIHROC` | Float/int/reset contract and its static factory | MATCH |
| `P/ROHRORIOICHORHHHCRCIIRRHCCCOIR` | Category-set contract and both factories | MATCH |
| `S/COOCOOOHIOOOOCHRIRIRORHOHIOCHR` | Mutable boolean implementation | MATCH |
| `S/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH` | Set-backed category implementation, both constructors | MATCH |
| `S/OOOIOHCCCRHHIIRHHIORRIOIRORICO` | Enabled-state adapter, both constructors, JSON delegation, priority | MATCH |

`S/COOCOOOHIOOOOCHRIRIRORHOHIOCHR` is a non-enum implementation in a deeper
package. It is distinct from the already-matched enum
`P/COOCOOOHIOOOOCHRIRIRORHOHIOCHR`.

The final manifest is
`fabric-mod/tools/deobfuscation/roundtrip-batches/lifecycle-v2.json`.
Its only dependency is `lunar-original.jar`. Referenced original superclass and
factory-target binaries remain dependencies, not additional recovered classes.
In particular, selecting the float/int/reset interface does not certify its
unselected panel-state implementation.

Exactly six classfiles were emitted. Every emitted entry was passed to the strict
verifier, including any possible nested/synthetic outputs; this batch emitted no
`$` class entries. `evidence/probe-summary.json` also checks that the emitted and
verified entry sets are identical for every successful compilation in the cycle.
Every failed compilation emitted zero classfiles.

## Classpath exclusions are lookup-only collision repairs

The final manifest explicitly hides these two original class names from compiler
classpath lookup:

- `com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- `com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC`

Both also name real package prefixes in the original JAR. The first has 20
class entries beneath its package prefix; the second has one. Without filtering,
the initial seven-source support probe failed with 12 real errors. Filtering
the first collision left two canonical-import errors; filtering both allowed
that probe to compile. Both requested exclusions were actually observed by the
unchanged `OriginalSourceCompiler` worker. The original JAR was not rewritten.

`evidence/collision-hashes.json` stores each hidden class's entry/hash and a
hashed real package witness. It also records the one separate collision used
only by the failed contract proof and the two event-package collisions used
only by the blocked scope probe. Those three extra exclusions are not in the
final six-class manifest. No dependency was fabricated or downloaded.

## Bounded full-scope history and remaining blockers

Fourteen fresh `OriginalRoundtrip` probes were performed, all under
`fabric-mod/build/deobfuscation/roundtrip-agent-lifecycle-v2/`.
They are fully indexed in `evidence/probe-summary.json`.

| Probe | Actual outcome | Claim boundary |
| --- | --- | --- |
| Inherited original-JAR-only full three | 97 errors, zero output | Previous lifecycle evidence, copied and hashed; not rerun here |
| Inherited dependency-backed full three | 70 errors, zero output | Previous lifecycle evidence, copied and hashed |
| Fresh full three before new local repairs | 70 errors, zero output | Confirms the previous dependency-backed blocker |
| Fresh full three after new local repairs | 64 errors, zero output | Full scope still COMPILE_FAILED |
| Subscription scope before new repairs | 11 errors, zero output | Includes actual dependencies |
| Subscription scope after local repairs, same unfiltered classpath | 5 errors, zero output | Source-only improvement; no equivalence certificate |
| Subscription scope after local repairs plus two event collision filters | 1 error, zero output | Its own package still clashes with the required native-module contract class |
| Subscription controller contract alone | 2 errors, zero output | Factory import resolves through a class that also names a package; implementation cannot be resolved |
| Native-module contract alone, unfiltered | 1 import error, zero output | Repeated option-package prefix resolves to an original class |
| Native-module contract with its one collision filtered | Compiles; selected=1, MISMATCH=1 | Three StackMapTable differences; excluded from success |
| Initial support seven with both collisions filtered | Compiles; MATCH=5, MISMATCH=1, UNRESOLVED=1 | Panel helper differs in two StackMapTable facts; command helper has unsupported RuntimeInvisibleTypeAnnotations |
| Expanded support ten | 5 errors, zero output | Additional namespace/annotation resolution and exact-interface override blockers; retained without guessed replacements |
| Isolated support seven | Compiles; MATCH=6, MISMATCH=1 | Keybind-state class differs in three StackMapTable facts; excluded |
| Final selected six, original JAR only | STRUCTURAL_MATCH, all six MATCH | Registered successful subset |

The complete three-source scope remains `NativeModuleContract`,
`ModuleSubscriptionScope`, and `NativeModuleBase`, retaining their original names.
`NativeModuleBase` is preserved unchanged from the prior candidate. Its
remaining errors include package/class collisions, unavailable source type
variables in lambda annotations, duplicate lambda locals, calls through
`Object`, wrong resolved constructor types, and a List/ArrayList mismatch.
No absent method or constructor was invented to suppress these diagnostics.

The subscription scope needs both the original
`P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` contract class and a package of that identical
name. Filtering event collisions fixes event lookup, but cannot remove this
required same-name class from the API. The remaining javac error is retained
verbatim. Even the independently compilable native-module contract remains a
strict mismatch because the original stack maps differ. Neither compiler
success alone nor metadata-normalization guesses are reported as fidelity.

All successful compilations, including rejected candidates, were fully verified.
Exact rejected statuses, differences and errors survive in their per-probe JSON;
only the giant original-only name array is omitted, with its count retained.
The verifier itself already truncates long individual difference values; those
values are saved exactly as reported, without additional filtering.

## Reviewed source repairs, excluded from the successful subset

The scope candidate retains the previous bytecode-supported split between a
logging `String` and the original module-component interface. New edits are
limited to:

1. Qualify the event `ICOIIR...$CIOO...` class token explicitly and remove the
   event import that collides with the module-support interface's simple name.
   Original BootstrapMethods and InnerClasses identify that exact event type.
2. Use a local raw `Map` receiver at the two generic `put` calls. The original
   field Signature is unchanged; the original instructions use erased
   `java/util/Map.put(Object,Object)Object`, while method parameters are generic
   `Class<T>` and `Consumer<T>`. No field/API generic was weakened.
3. Rename only the three enhanced-for lambda locals to `command`, because CFR
   reused the enclosing method parameter's name. Original bytecode shows the
   same command list iteration and calls in all three callbacks; the parameter
   used by the final list insertion is unchanged.

No branches, constants, call targets, algorithms, methods, fields or original
descriptors were added or removed. These remain reviewed source repairs with a
compile blocker, not verified bytecode equality. Exact original javap excerpts
and commands are in `evidence/scope-repair-bytecode.json` and
`evidence/disassembly-commands.json`; the exact source diff/hashes are in
`evidence/source-inventory.json`. Before-repair source bytes are archived under
`baselines/full-three/sources/` and `snapshots/scope-before.java.txt`.

## Durable evidence and reproduction

All following paths are relative to
`decompiled/roundtrip-candidates/lifecycle-v2/`:

- `evidence/selected-six.json`: exact Java21 runner, Java17 worker/compiler and
  Java21 verifier commands, all argument-file contents, input hashes, logs,
  selected statuses, class hashes, differences, policy and ignored metadata.
- `evidence/selected-source-proof.json`: byte-identical raw-source checks and
  the six exact original APIs checked by the strict class comparison.
- `evidence/input-hashes.json`, `toolchains.json`, `collision-hashes.json`:
  original JAR/dependency/tool/executable hashes and actual versions/collisions.
- `evidence/full-three-dependencies.json`, `full-three-repaired.json` and
  `inherited-*.json`: complete real diagnostics and full-scope history.
- Other per-probe JSON records: exact commands, input hashes, diagnostics and
  strict results for every bounded attempt, including failed selection probes.

The full three-source probes use the real local Guava 33.3.1-jre, fastutil
8.5.15 and Lombok 1.18.30 paths documented by the previous lifecycle cycle.
Their exact paths and SHA-256 hashes are included in each relevant report and
`input-hashes.json`. Annotation processing and implicit compilation are disabled;
all sourcepaths are empty and all source lists explicit.

From the workspace root, reproduce the final selection in a fresh output folder:

```powershell
& .\decompiled\roundtrip-candidates\lifecycle-v2\reproduce.ps1
```

`cycle.py` retains the historical bounded phase commands and refuses reused
output labels. Its early phases were run before the scoped edits; archived
before-repair inputs and their hashes identify those versions. Do not mistake
rerunning an early phase against later source bytes for the historical result.
Full original-only lists and full disassemblies remain build artifacts; compact
evidence above survives build-directory deletion.

No target client class was loaded or executed. No Gradle, network, nested agent,
original/decompiler overwrite, shared-tool change, verifier change, generated
classfile patch or Fabric runtime change was used.
