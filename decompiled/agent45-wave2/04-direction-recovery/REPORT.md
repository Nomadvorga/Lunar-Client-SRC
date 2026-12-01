# Task 04 — DIRECTION_HUD SIMPLE source recovery

**Local result: one complete, previously unadmitted ordinary source owner compiles and passes strict comparison.** Raw javac output: **1 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 original-missing** under the current, unmodified `resolved-class-structure-v1` verifier. This is a reviewable candidate; no shared admission was changed.

## Scope and identity

The exact recovered owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COIRICIRIIORIRCORHOHICHOHHHRHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
```

It is the SIMPLE direction-label renderer. Original-JAR enumeration finds exactly its `.class` entry and **zero owned `$...class` entries**. Both successful stages retain the complete one-class closure. The original module's nested renderer interface and style enum are genuine binary dependencies and static witnesses; they are not claimed as additional recovered owners.

The readable navigation source was forked into `sources-01/<owner>.java` and remained **byte-for-byte unchanged**: SHA-256 `f3643d085d62b5396eaa1edc3c5c2de9ba77946ea0ffa8052d0bcb8d11a8645b`, 2,168 bytes. Original raw and readable inputs are separately retained under `source-inputs/`. No repair to the target body was necessary. Its class, field and method identities and descriptors are preserved.

The baseline was independently reconstructed from the 502-class `cycle-index-v8` index, the complete v9 admission-008 contributions, and v10 admissions 001–016, checking their available hashes, chained v10 predecessor hashes, per-contribution counts and disjointness: **331 ordinary + 332 adapted = 663 identities**. The selected original closure has no overlap. `evidence/selection.json` records this selection; `evidence/protected-before.json` pins the consulted manifests. Coordinates and F3 source owners were excluded. Earlier HUD v7/v8/v9/v10 and v11-retry results and the v7 workflow were inspected; their prior namespace/dependency failures informed this attempt. A bounded search of prior top-level proposal files found no exact Direction-package reference; this is not a claim to have audited every historical scratch artifact.

## Original-bytecode basis

Let `P` be the package preceding the selected simple name, and `DM = P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`. In the descriptors below, braces expand exactly to their stated slash-form owners.

```text
Canvas = com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
render = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC (L{DM};L{Canvas};FFD)V
```

All following offsets are original JVM bytecode PCs, obtained by static JDK 21 `javap -p -c -s -v`:

| Witness | Original evidence |
| --- | --- |
| SIMPLE belongs to this renderer | `DM$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.<clinit>()V`, PCs 44–63: `SIMPLE`, ordinal 2, ID `simple`, allocation at 53, renderer constructor at 57, style constructor at 60, field store at 63. Retained in `evidence/commands/07-style-and-interface-javap.stdout.log`, lines 270–279. Readable `DM.java`, lines 128–151, independently agrees. |
| Renderer contract | `DM$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` declares the exact render method above, lines 305–334 of that same log. |
| Constructor | Selected `<init>()V`, PCs 0–4, invokes `Object.<init>()V`. |
| Heading selection | Selected render method, PCs 12–37: index `(int)Math.floor(yaw * 4.0 / 180.0 + 0.5) & 7`, then array load and store. |
| Label order | Selected `<clinit>()V`, PCs 0–47: `S, SW, W, NW, N, NE, E, SE`. |
| Placement and draw | Selected render method, PCs 46–95: `x + width/2f - stringWidth/2f` and `y + height/2f - (float)fontHeight/2f + 1f`; PCs 96–106 obtain/unbox the Boolean setting and invoke the original text-render method, discarding its float result at 109. |

The selected-class witnesses are in `evidence/commands/03-original-javap.stdout.log`, lines 124–253, and correspond to unchanged readable-source lines 13 and 19–23. The same log includes the module's original `DIRECTION_HUD` literal. These are static construction and instruction facts, not proof of runtime activation or pixels.

## Local compilation and strict results

Target compiler: installed Temurin **javac 17.0.19**, with `-J-Xmx512m --release 17 -proc:none -implicit:none -g:none -encoding UTF-8 -XDdeduplicateLambdas=false`, an explicit one-source argument and an empty sourcepath. Static tools run installed Java **21.0.11**. No Gradle, installation, network or target/client execution was used.

| Actual operation | Result |
| --- | --- |
| Initial preflight | Stopped before native work because the historical verifier hash did not match the current repository file. Exact assertion traceback retained in `failure-20261201-083500.log`. |
| Trial 01, 520-entry bounded dependency view | javac exit **1**, **0 emitted classes**, 2 errors / 23 warnings. Exact missing inherited bridge/annotation declarations are retained in `evidence/commands/trial-01-compile.stderr.log`. The reported inherited accessor was unavailable through the incomplete hierarchy. |
| Dependency expansion | Added five genuine original-JAR declarations, rooted in the exact missing types from trial-01 diagnostics; total **525** entries. `evidence/dependency-expansion-02.json` records hashes and declaration edges. Source unchanged. |
| Trial 02 | javac exit **0**, exactly **1** emitted class, empty stderr. |
| Trial 02 raw strict | exit **0**; **1 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 original-missing**. Full report: `evidence/trial-02-raw.strict-full.json`. This raw output is the proposed ordinary candidate. |
| Additional namespace-inverse stage | Existing unmodified adapter exit **0**, separate full strict comparison exit **0**, again 1 MATCH and no differences. This stage is retained as additional evidence; it is unnecessary for the raw candidate and does not add a second identity. |

The compiler view uses original class declarations, with three reversible class/package-prefix aliases confined to dependency lookup; no dependency visibility flags were changed. Selected original implementations are excluded from both views. The helper selects roots from actual source/constant-pool references and follows declarations to bounded depth 2; it does not traverse method bodies or regenerate the full JAR. This is a compiler lookup boundary, not runtime or standalone dependency closure. Local ASM 9.8 jars serve only the existing namespace helper. There are no generated dependency stubs, supplied original target bodies, synthetic-name restorations, frame edits, flag patches, metadata stripping or weakened comparison rules.

## Hashes, receipts and preservation

| Input/output | SHA-256 |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Original selected class | `6a87a10a55770b629190fba8ebf0cc94e9234fb94025488eb15a32bebbaf254f` |
| Raw javac candidate class | `344bb340dbba8c5c4e9782ff2b27e204abc34d581bf93a2fcf8df5bb8f922933` |
| Current verifier source actually used | `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87` |
| Full raw strict report | `2cd617ce5203e85f995aad891d972fa280068f6c8c0bbdfcbe96209816b7dac7` |
| `artifacts/candidate-raw.jar` | `9bdbc9e82e0f8c60c3b2a4645d92b5e8e43ec77d0fe06a7df5aba269fb3e8ba9` |
| `artifacts/build-snapshot.zip` | `b3a0d4ff59af862a58653d90fb186570c10af213a10c53a97acedc1ccf822866` |

The raw class is structurally matching, **not byte-identical** to the original. The historical reports used verifier hash `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`; that older oracle was not silently substituted or replayed. Current verifier source, actual compiled helper binaries, ordered dependency view and all 36 build files are preserved in the build snapshot. Its exhaustive member hashes and successful archive readback are recorded in `evidence/build-snapshot-inventory.json`. The one-class candidate JAR has its own checked inventory. Full strict reports retain all original-only entries.

`evidence/invocations.json` indexes **12 actual native processes**: 2 target compiler runs, 1 helper compiler, 2 strict comparisons, 2 namespace view builds, 1 inverse, 2 disassemblies and 2 version queries. Each has exact argv, numeric exit, input hashes and complete stdout/stderr. JDK executables/modules/ct.sym/release, tools, original archive, selected sources, ASM jars and consulted manifests have **70 before/after file checks**, all unchanged. Initial orientation reads precede those pins and are disclosed; endpoint equality is not proof of before-first-read capture. Earlier orchestration-driver hashes are in receipts, but separate copies of every earlier driver revision were not retained. The successful compiler's source/dependency/JDK inputs and raw output are retained independently.

Actual orchestration commands, from repository root, used `C:/Users/PC/AppData/Local/Python/pythoncore-3.14-64/python.exe -B`:

```text
decompiled/agent45-wave2/04-direction-recovery/recover.py inspect   # first run failed the historical-hash assertion; second completed
decompiled/agent45-wave2/04-direction-recovery/recover.py setup
decompiled/agent45-wave2/04-direction-recovery/recover.py trial01
decompiled/agent45-wave2/04-direction-recovery/recover.py expand02
decompiled/agent45-wave2/04-direction-recovery/recover.py trial02
decompiled/agent45-wave2/04-direction-recovery/finalize.py preserve
decompiled/agent45-wave2/04-direction-recovery/finalize.py seal
```

Read-only orientation also used dedicated read/grep/glob tools and bounded PowerShell listings/hash queries. One initial PowerShell `foreach ... | ConvertTo-Json` syntax error and one guessed nonexistent v9 admission filename occurred before candidate writes; their tool responses are not represented as durable native receipts. No completed compilation or comparison was replayed.

All new files are confined to `decompiled/agent45-wave2/04-direction-recovery/` and `fabric-mod/build/agent45-wave2/04-direction-recovery/`. `inventory.json` gives every exact durable changed-file path and hash, excluding itself; `evidence/build-snapshot-inventory.json` gives every exact build-file path relative to that owned build root. Shared sources, admissions, sealed prior candidates and shared generated outputs were not edited. No Git command, nested agent, network, profile/credential access, client/native execution or background mutation occurred.

## Qualification and next action

New proof was obtained: successful full-owner javac compilation and fresh strict structural equality for one unadmitted SIMPLE direction renderer. This does not establish original source-text identity, behavioral/runtime/native/pixel equivalence, a standalone client build, or complete DIRECTION_HUD recovery. Other mode owners and the module's nested classes remain outside this recovery claim. The marker enum was inspected as an alternative, not compiled or counted.

Next action: coordinator independently review `candidate.json`, its raw strict report, exact source, compiler receipts and complete candidate JAR before considering one ordinary identity for admission. Preserve the verifier-version difference and the failed first compiler trial as qualifications. No shared integration was attempted.
