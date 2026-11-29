# Client values v7 — seventh-cycle general utility recovery

**Fourteen genuinely new client class identities: seven ordinary manual matches and seven additional adapted matches, covering eight complete source units.** The final unchanged strict oracle reports **14 MATCH / 0 MISMATCH / 0 UNRESOLVED**, no errors or missing originals, exit 0.

Two source units are wholly ordinary, two are mixed, and four are wholly adapted. The four ordinary nested functional interfaces have an adapted outer; the ordinary lazy Supplier outer has two adapted nested implementations. Neither is counted as a wholly ordinary source unit.

## Exact accepted identities

Ordinary manual matches (direct successful compiler output, also byte-identical through both later stages):

```text
com/moonsworth/lunar/client/util/HRCICCIHHCRCROOIHHCIIHRHOIHOOI.class
com/moonsworth/lunar/client/util/IIOCHICCOCIOOHOOIRIROHRHHIOIHH.class
com/moonsworth/lunar/client/util/OIICCOCCCHHRCRHHHOHIRROICCOHCH$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class
com/moonsworth/lunar/client/util/OIICCOCCCHHRCRHHHOHIRROICCOHCH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
com/moonsworth/lunar/client/util/OIICCOCCCHHRCRHHHOHIRROICCOHCH$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class
com/moonsworth/lunar/client/util/OIICCOCCCHHRCRHHHOHIRROICCOHCH$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
com/moonsworth/lunar/client/util/RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI.class
```

Adapted, excluding ordinary:

```text
com/moonsworth/lunar/client/util/COCIOCRRHIIRIROIHICIROOIIHCHIR.class
com/moonsworth/lunar/client/util/CORCRIRHROCICICHRHCIRCIHRHCIIO.class
com/moonsworth/lunar/client/util/IIOCHICCOCIOOHOOIRIROHRHHIOIHH$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
com/moonsworth/lunar/client/util/IIOCHICCOCIOOHOOIRIROHRHHIOIHH$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
com/moonsworth/lunar/client/util/OIICCOCCCHHRCRHHHOHIRROICCOHCH.class
com/moonsworth/lunar/client/util/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
com/moonsworth/lunar/client/util/RIHCHRHCOIHIIOIRIHOROCOCCCROHH.class
```

All selected owners are exact members of `com/moonsworth/lunar/client/util/`. They are disjoint from the frozen 204 ordinary / 126 adapted main-JAR identities, the separate historical 92 holders, and every client-values-v6 identity and source unit. The original utility inventory and prior dispositions were read before selection. General character/string/iterator/array/map/Supplier/builder code is distinct from Apollo, HUD, event/lifecycle, input, rendering/resource/math, networking, authentication/session and configuration assignments. No math interpreter or runtime target was used.

## Complete source closures

| Source stem | Role | Classes | Ordinary | Adapted | Qualification |
| --- | --- | ---: | ---: | ---: | --- |
| `COCIOCRRHIIRIROIHICIROOIIHCHIR` | Character acceptance and string filtering | 1 | 0 | 1 | complete adapted |
| `CORCRIRHROCICICHRHCIRCIHRHCIIO` | Formatting-code removal | 1 | 0 | 1 | complete adapted |
| `HRCICCIHHCRCROOIHHCIIHRHOIHOOI` | Generic empty iterator | 1 | 1 | 0 | complete ordinary |
| `OIICCOCCCHHRCRHHHOHIRROICCOHCH` | Runnable/Supplier/Consumer/Function exception wrappers and four nested interfaces | 5 | 4 | 1 | complete mixed |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | Reflective array comparison and stringification | 1 | 0 | 1 | complete adapted |
| `RIHCHRHCOIHIIOIRIHOROCOCCCROHH` | Map-entry removal by positive/negative key/value predicates | 1 | 0 | 1 | complete adapted |
| `IIOCHICCOCIOOHOOIRIROHRHHIOIHH` | General lazy Supplier value container with two nested implementations | 3 | 1 | 2 | complete mixed |
| `RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI` | Generic builder contract | 1 | 1 | 0 | complete ordinary |

There are no missing or extra emitted classes in any target compilation. The final source tree contains eight units, four changed from raw and four retained byte-for-byte. Exact raw/final texts and all three source snapshots are retained in `evidence/source-repairs.json` and `evidence/trials/`.

## Compiler budget and failures

| Scope | Sources | Emitted | Compiler exit | Strict exit | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| 01 new raw source scope | 8 | 14 | 0 | 1 | 7 | 7 | 0 |
| 02 bytecode-backed source repair | 8 | 14 | 0 | 1 | 7 | 7 | 0 |
| 03 array pattern scope recovery | 8 | 14 | 0 | 1 | 7 | 7 | 0 |
| 03 existing synthetic-name stage | 8 | 14 | — | 1 | 7 | 7 | 0 |
| 03 existing uniform frame-local stage | 8 | 14 | — | 0 | 14 | 0 | 0 |

Budget used: exactly **three materially new target compiler hypotheses**; the optional fourth complete passing subset is unused. Every compiler exited 0. Every failed strict scope is retained in full, including selected hashes/differences/errors and original-only lists; no passing subset discards failed enclosing owners. The unchanged oracle itself limits each class to its first 40 differing facts and bounds long display values. No old compiler, transformation, oracle or fixture measurement was replayed.

The first source repairs recover positive-if fallthrough, formatter local lifetimes and nested branches, Java17 array pattern bindings, and javac's synchronized monitor temporary. Trial02 leaves the array alternatives' local allocation wrong; trial03 recovers a single if/else-if pattern statement. Its remaining non-name differences are StackMapTable facts. Full bytecode reasoning appears in `source-justification.md` and the hypothesis files.

The read-only existing `RestoreSyntheticMethodNames.java` restores eight explicitly pinned synthetic method names across two classes, retaining every output and performing inverse candidate serialization checks. Its intermediate strict gate still has seven mismatches. The read-only existing `PruneDeadFrameLocals.java` then applies its single uniform compact candidate-only liveness policy to all fourteen classes. It changes seven classes and leaves seven byte-identical. Its proof constrains changes to StackMapTable bytes and enclosing lengths, checks idempotence and protected inputs, and consults no original code or frames. No arbitrary metadata stripping, constant-pool bypass, source-code/frame graft, COMPUTE_* or new transformation implementation was used. Both no-op and changed stage SHA links are in `evidence/adaptations/stage-links.json`.

## Inputs and actual invocations

Actual installed JDK: `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot`, Java 17.0.19, original/candidate major 61. The explicit compiler arguments are `--release 17 -proc:none -implicit:none -encoding UTF-8`, an empty explicit sourcepath and genuine already local standalone Lombok 1.18.30 plus JSR305 3.0.2 jars. Annotation processing and implicit source loading are disabled; selected client classes are absent from the classpath. All dependency bytes are genuine existing local artifacts; no all-in-one donor archive is appended. Real dependency owner/archive/class hashes and duplicate/multi-release checks are in `evidence/dependencies.json`. Existing genuine ASM 9.8 jars are used only for unchanged helpers and pinned separately.

There are **70 authentic Java process receipts**: three target compiles, one helper-only compile, five strict comparisons, fourteen original and forty-two candidate javap inspections, two version queries, one synthetic-name transformation, one frame-input snapshot and one frame transformation. No fixture or client execution occurred. Every process has its exact executable/arguments, cwd, exit, stdout/stderr, executable and driver hashes, and start/end times in the owned evidence tree. `evidence/invocation-inventory.json` indexes them. Driver snapshots preserve the actual helper versions used at each invocation.

The actual top-level commands were:

```text
node decompiled/roundtrip-candidates/client-values-v7/run.mjs prepare-01 decompiled/roundtrip-candidates/client-values-v7/workflow.mjs prepare
node decompiled/roundtrip-candidates/client-values-v7/run.mjs dependencies-01 decompiled/roundtrip-candidates/client-values-v7/workflow.mjs dependencies
node decompiled/roundtrip-candidates/client-values-v7/run.mjs trial01-01 decompiled/roundtrip-candidates/client-values-v7/workflow.mjs trial01
node decompiled/roundtrip-candidates/client-values-v7/run.mjs trial02-01 decompiled/roundtrip-candidates/client-values-v7/workflow.mjs trial02
node decompiled/roundtrip-candidates/client-values-v7/run.mjs trial03-01 decompiled/roundtrip-candidates/client-values-v7/workflow.mjs trial03
node decompiled/roundtrip-candidates/client-values-v7/run.mjs adapt-01 decompiled/roundtrip-candidates/client-values-v7/workflow.mjs adapt
node decompiled/roundtrip-candidates/client-values-v7/run.mjs finalize-01 decompiled/roundtrip-candidates/client-values-v7/finalize.mjs
node decompiled/roundtrip-candidates/client-values-v7/seal.mjs
```

All target and adaptation measurements are new. Prior discovery-only shell probes found Python unavailable and rg absent; the bounded retrospective setup observations are not complete raw command receipts and are not compiler evidence. Node was used for owned orchestration. There was no failed target compiler/helper-development invocation in this block.

## Durable handoff and limits

`selection.json`, `evidence/class-additions.json` and `evidence/source-closures.json` identify every accepted original, source, raw/named/final hash and mixed-unit qualification. Full disassemblies and reports remain under `evidence/`. Six checked ZIPs preserve all three complete raw output sets, both transformed sets and compiled unchanged helpers. Every disposable class has a byte-identical durable ZIP entry; helper-only build receipts have identical durable copies. Disposable directories are exclusively `fabric-mod/build/client-values-v7-{trial01,trial02,trial03,adaptations}` and are explicitly inventoried separately.

`protected-hashes.json` records exact before/after pairs for captured originals, oracle, consumed sealed indexes/docs/raw sources, local dependencies, tools and JDK inputs. All captured pairs are unchanged. Initial read-only discovery preceded primary capture; primary pins precede the first target compilation. The name-tool pin follows its first read-only inspection but precedes compilation/execution. The catalog pin is late, and supplemental JDK files are after-only; no retrospective guarantee is claimed. `evidence/carry-no-replay.json` preserves historical boundaries, including unavailable configuration JSONL streams remaining unavailable.

`inventory.json` is the terminal repository-relative SHA-256/length inventory of every durable artifact in the owned subtree plus the matching new Fabric document, excluding only itself. It includes all ignored evidence logs and failed strict scopes. Its terminal SHA is reported in the completed handoff, avoiding a self-referential hash. No registered manifest or coordinator result was created: these ordinary results are authentic manual commands. The coordinator alone handles repository retention rules, aggregate cycle counts and Git.

Original archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Unchanged strict oracle SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

These gains prove selected structural equality and complete source closure under the oracle's existing policy. They do not prove original source-text identity, JVM verification, runtime behavior, whole-client linking/integration or readiness percentage. Unsupported Record/type-annotation owners were screened out without a compiler retry. CFR warning comments remain raw-source provenance, not evidence of an unresolved dependency in these successful compilations.

No Git command, delegation, download, protected/shared edit or target loading/execution occurred. All commands are synchronous and complete; no agent-owned background process, pending mutation or post-seal write remains.

Candidate/evidence root: `decompiled/roundtrip-candidates/client-values-v7`.
