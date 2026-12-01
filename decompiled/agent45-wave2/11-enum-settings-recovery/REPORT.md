# Task 11 — enum and list settings source recovery

**Result: blocked compilation; zero recovered classes and zero passing source units.**
No new source-recovery or strict-equivalence proof was obtained. Two real isolated
JDK 17 compilations failed and emitted no classfiles. The strict oracle was not
invoked against an empty output directory; there is no MATCH or MISMATCH result
to claim. All compiler errors and source versions are retained.

## Scope and admission checks

All selected owners have prefix
`com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/`.

| Owner suffix | Role | Original owner-plus-`$` closure | Outcome |
| --- | --- | ---: | --- |
| `OHICCRROROHOORIOHHOIHIHHIRCOHC` | Generic enum dropdown setting | 1 | H1 compilation blocked |
| `HRRIHIOIRHRCOCIHRHIRIHRROCOOHI` | Cyclic list setting | 1 | H1 compilation blocked |
| `RRHICHRIRRRCORIIIOICHIOIROCCRO` | Callable-supplied string-list setting | 1 | H2 compilation blocked |

The exact 598-class source-bundle baseline plus all sixteen v10 admission
contributions reconstruct **663 distinct admitted identities**. Each contribution
manifest hash and each cumulative count was checked. None of these three selected
identities is admitted. The enum button setting
`RCORHCHCCORHIOICHIHCOOHHHOOHHH` is already admitted and was excluded. No numeric
or Boolean setting, general UI control, or nested-only fragment was selected.
See `admission-check.json` and `extra-owner-closure.json`.

Before compilation, the existing config-values-v8/v9,
config-persistence-v11-retry, and lifecycle-settings-v9/v10 results were read and
copied into `prior-evidence/`. All existing group syntax-repair JSON files were
checked for these initial enum/cyclic-list source paths; no selected overlay row
was found. The saved v10 renderer-context repair was inspected before applying the
same narrowly scoped qualification. Prior v10 generic-dropdown failure is not
relabelled as a new recovery result.

## Actual experiments

| Trial | Complete selected sources | javac exit | Errors | Emitted | Strict oracle |
| --- | ---: | ---: | ---: | ---: | --- |
| H1 | Enum dropdown + cyclic list | 1 | 7 | 0 | Not run: no candidate classfiles |
| H2 | Concrete string list | 1 | 1 | 0 | Not run: no candidate classfiles |

The actual installed compiler is Temurin **17.0.19**, targeting release 17, matching
the originals' classfile major version 61. Exact options were
`-J-Xmx512m --release 17 -g:none -proc:none -implicit:none -encoding UTF-8 -verbose`,
an empty sourcepath, an explicit dependency archive, an isolated output directory,
and explicit source paths. Complete argv, UTC times, numeric exits and unfiltered
stdout/stderr are under `commands/`.

The H1 classpath has **380 exact genuine class entries**; H2 has **382**. Original
target implementations and their entire nested closures are excluded from their
respective classpaths. Entries are unchanged original-JAR bytes, plus the genuine
local Lombok Generated annotation already preserved by the prior v10 supplier.
All entry hashes and containers are recorded; generated ZIP contents were read
back. No stub, fabricated implementation, method-name adapter, dependency
visibility change, frame rewrite, or classfile transform was used. Binary parents
and renderer declarations are compiler dependencies, not recovered sources.
These declaration slices are not minimum or runtime dependency closures.

H1 sources qualify the renderer-context parameter using the original descriptors
and renderer constructor witnesses. The enum source also regains its original
`Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR` intersection bound, visible in its
original class Signature. H2 qualifies only the renderer-context parameter.
No executable source statement was changed. Raw sources, exact compiler inputs,
SHA-256 values and complete diffs are in `sources/` and `source-repairs-h*.json`.

## Bytecode-backed blockers

All three owners directly extend the abstract settings base
`HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>`. Both trials report that the concrete selected
class does not implement the generic interface method
`CCIHRCIHIIRIRCCRORROORHRRRICCC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>)`.
This is not a missing dependency diagnosis.

The original generic interface declares
`CCIHRCIHIIRIRCCRORROORHRRRICCC(Ljava/lang/Object;)V` with Signature `(TO;)V`.
The original abstract base already has a same-named erased method with flags
`0x1001` (public, synthetic, **no ACC_BRIDGE**): at offsets 0–1 it loads the
receiver/argument; offset 2 casts to the settings base; offset 5 calls the
differently named
`COIRICIRIIORIRCORHOHICHOHHHRHO(Lcom/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/HHIICHROIRHHCIRCIIOCOOHICCRIOC;)V`;
offset 8 returns. A second erased synthetic route
`CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Ljava/lang/Object;Ljava/lang/String;)V`
casts at offset 2 and calls the differently named typed
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` at offset 6. These original identities and flags
were retained, not renamed or removed to make compilation pass.

H1 additionally reports two enum codec-lambda inference errors and three errors
around the explicit decompiled erased JSON bridge. The original enum owns:

- `RCOROIRCCIOOIOHIOICHOHIHCRIRRO(Ljava/lang/Object;)Lcom/google/gson/JsonPrimitive;`,
  flags `0x1004`, casting to Enum at offset 2 and invoking the differently named
  typed `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` at offset 5.
- `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Ljava/lang/Enum;)[Ljava/lang/Enum;` and
  `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Ljava/lang/Enum;)[Ljava/lang/Enum;`, both
  `0x100a`; each calls getClass at 1, getEnumConstants at 4, casts to Enum[] at 7,
  and returns at 10. Constructor invokedynamic sites at offset 3 bind to these
  exact bootstrap implementation handles.

The string-list owner has one synthetic method,
`RROROORHOCIHOHRICIOICCHICCRORH(Ljava/lang/String;)V`, flags `0x1001`; offset 2
invokes the original base setter. It was kept in the source. The cyclic-list
owner has no synthetic methods. All three owner-plus-`$` closures are singleton:
there are no omitted nested/anonymous classfiles. Referenced external nested
types in InnerClasses are not counted as these owners' own closures.

Full static disassemblies: `commands/original-javap-0.stdout.txt` through
`original-javap-8.stdout.txt`. Structured method identities, flags, original class
hashes and closure membership: `owner-closures.json`, `extra-owner-closure.json`
and `boundary-evidence.json`.

## Commands and evidence integrity

Actual measured child invocations: **2 toolchain version probes, 9 original static
javap commands, 2 target javac commands, 0 oracle invocations, 0 transforms**.
The java probe uses JDK 21.0.11; the javac probe uses JDK 17.0.19. The unchanged
`RecoveredClassVerifier.java` source was snapshotted and pinned for the intended
`resolved-class-structure-v1` check, but neither compiler produced input for it.
Both empty emitted sets and their ZIP archives are retained under `trials/`.
`commands-index.json` lists the exact 13 measured child receipts;
`wrapper-history.json` records the shell entry points and setup failures.

Two inspection setup failures occurred before javap or target compilation: the
admission reader initially did not support the historical `entries` and `rows`
manifest arrays. Both numeric exit-1 failures and their driver snapshots are
retained in `setup-failure*.json` and `driver-setup*.py`. Schema support was added
after inspecting the actual manifests; no compiler, oracle or javap measurement
was replayed. The failed inspection passes performed only reads/observations and
created the owned empty build/sourcepath directories.

The original JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
`observations.jsonl` records actual first pins, not invented historical timing.
Initial orientation reads preceded their recorded pins; early wrapper versions
were not snapshotted at every child invocation. Exact child argv and source bytes
are retained, while the current driver is not presented as proof of each earlier
wrapper byte version. `protected-hashes.json` records final comparisons against
first observations. `inventory.json` inventories all task-owned files except
itself, and `result.json` includes exact changed paths.

## Next action and limits

The next necessary boundary is a bytecode-faithful treatment of the abstract
settings parent's differently named synthetic generic bridges. That parent and
the enum's erased JSON bridge must be handled without adding fabricated target
forwarders, changing the original descriptors/flags, dropping synthetic methods,
or weakening the oracle. Reattempt the small sources only after that compiler
boundary has an auditable solution; the enum also needs its witnessed array
lambda typing and synthetic implementation names preserved.

No source unit is admitted or proposed for admission. No strict mismatch was
hidden: comparison was impossible because no candidate classfiles were emitted.
No target/client/native/service execution, network, nested agent, Gradle, Git,
shared source/admission edit, or existing sealed-candidate edit occurred.
Task writes are confined to `decompiled/agent45-wave2/11-enum-settings-recovery/`
and `fabric-mod/build/agent45-wave2/11-enum-settings-recovery/`. Readiness and
runtime behavior remain unknown; the static receipts establish neither original
author-source identity nor whole-client equivalence.
