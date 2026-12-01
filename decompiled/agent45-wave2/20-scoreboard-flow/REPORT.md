# Task 20 — SCOREBOARD objective and score argument flow

Status: **STATIC_BOUNDARY_RESOLVED_PARTIAL_MODULE**. New original-bytecode proof was obtained for the preview-versus-real objective boundary and Java bridge argument binding. Runtime activation and concrete game-version/native consumption remain unproved.

Only `decompiled/agent45-wave2/20-scoreboard-flow/` was written. This owned directory did not exist at the initial inspection. No source recovery, shared edit, dependency installation, target/client/native execution, nested agent, or network access occurred.

## Baseline and delta

Read the wave instructions and `fabric-mod/docs/deobfuscation/README.md`. The relevant existing guide is `fabric-mod/docs/deobfuscation/EVENT-RESOURCES.md:149–155`, with the exact snapshot-resource owner in `event-system-symbols.csv:25`. That guide describes a slot-1 team-text resource and explicitly leaves module-specific producer/consumer arguments open (`EVENT-RESOURCES.md:174–177`). `fabric-mod/docs/generated/native-module-traces.csv:69` identifies the literal-matched SCOREBOARD candidate.

This report does **not** reinterpret resource ownership as native module consumption. Instead it proves that the candidate's exact nested renderer selects an objective and directly enumerates its scores through bridge interfaces. The renderer's real path can choose a team-colored display slot, whereas its preview path and the separately documented snapshot resource use slot 1. A shared scoreboard subject is not evidence that one consumes the other.

## Exact identities and evidence

Aliases below are local abbreviations, not recovered original names. Full owners and original class-entry SHA-256 values are in `input-manifest.json`; full selected method descriptors and their original instructions are in `proof-sites.json` under `method_catalog`.

Supporting source paths (line references below use these exact files):

* Candidate Java, including nested R: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCIOHOHIHCHRRCORCCHRICCRRHICII/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
* Common HUD Java: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
* Resource Java: `decompiled/render-complete/readable/com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java`.

| Alias | Original JVM owner |
| --- | --- |
| C, candidate | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCIOHOHIHCHRRCORCCHRICCRRHICII/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| R, renderer | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCIOHOHIHCHRRCORCCHRICCRRHICII/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| H, common HUD base | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |
| I, HUD interface | `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI` |
| S, snapshot resource | `com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO` |
| B, scoreboard bridge | `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` |
| O, objective bridge | `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` |
| Q, score bridge | `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` |

Central methods, with unabbreviated descriptors:

```text
R.CCHCCRIHHCROOCROOIHHOOORCOOHIO
(Z)Z

R.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;FFZ)V

H.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC [dispatcher]
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;)V

H.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC [draw helper]
(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;Lcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;Z)V

I.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
(ZLcom/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;)Z

S.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC [extractor]
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;)Lcom/google/common/collect/ImmutableList;
```

## New proof

### 1. Candidate to exact HUD renderer

`C.getId()Ljava/lang/String;` returns the literal `SCOREBOARD` at PCs 0–2 (`candidate.javap.txt:127–131`). In `C.<init>()V`, PC 156 loads key `OIRHRHHCOOIOCRHOOCIHOOOROCHOIO`; PC 159 allocates R, PC 164 calls its constructor with C as the captured outer instance, and PC 167 supplies that R to:

```text
C.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
(Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/RHRIIIOICIOOICOHOIHHIIRORHORIR;Ljava/lang/Object;)Ljava/lang/Object;
```

The common dispatcher loads the same key at PC 352, retrieves it at 355, and casts to I at 360 (`hud_base.javap.txt:885–908`). This is a precise constructor/key-to-dispatch connection, conditional on the ordinary component lookup route; it does not establish execution or registry admission at runtime.

Source: candidate Java `:43–50`; common HUD Java `:265–286`.

### 2. One boolean controls the normal gate and subsequent draw

H's dispatcher computes the boolean into local 4 at PC 149. PCs 97–149 show it is true when the world is absent, either of two editor-state getters equals the preserved enum constant `IIIOOICRCHORIRHHHOCHCRRRORIIOH`, or the current screen class equals either of two explicit editor screen classes. Thus “preview” is a descriptive label for this true branch, not a claim that it means only one editor screen.

On the direct component route, PC 398 passes local 4 to I's gate wrapper. I's wrapper forwards its unchanged boolean at PCs 32–34 to `CCHCCRIHHCROOCROOIHHOOORCOOHIO(Z)Z`. H branches away on false at PC 403; after success it passes the same local 4 to the draw helper at PCs 409/411. That helper loads its boolean parameter at PC 54 and calls the render method at 55.

Evidence: `hud_base.javap.txt:793–813,885–908,947–978`; `hud_interface.javap.txt:20–40`. Source: common HUD Java `:259,279–296`. The child/predicate callback path is retained in the disassembly but is not needed to assert this ordinary direct route.

### 3. Real objective selection is cached; preview bypasses that selection

In `R.CCHCCRIHHCROOCROOIHHOOORCOOHIO(Z)Z` (`renderer.javap.txt:571–649`):

| Input/path | Original PCs | Proven behavior |
| --- | --- | --- |
| Both | 0–25 | Require non-null font helper and false `hideScoreboard` value before proceeding. |
| Boolean true | 26–31 | Return true immediately; no objective selection or cache write on this branch. |
| Boolean false | 32–75 | Read world scoreboard, local player's name, and that player's team. |
| Team exists | 82–100 | Read team chat-format color index; compare current version to exact enum constant `IOOHHIHIRCOIRRCRROCHIOHIHHRCCH`. No friendly version label is inferred. |
| Special enum case | 103–110 | Read objective in slot 1. |
| Other version, non-negative color | 114–129 | Read slot `3 + colorIndex`. The exception table catches only `ArrayIndexOutOfBoundsException` for `[119,130)`, handler PC 133. |
| Selected objective null | 135–150 | Fall back to slot 1; otherwise keep the selected team objective. |
| Non-null result | 152–164 | Store the result in field `RRCCORORCROHROHHCRCCROCICIOORR` at PC 160 and return true. |
| Null result | 165–166 | Return false, without clearing the existing field. |

The field's exact descriptor is `Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;`.

Source: candidate Java `:173–205`. The gate contains no independent world/player null guards on its false branch; safety depends on callers/context and is not generalized here.

### 4. Preview-versus-real render convergence and score argument binding

R's render callback branches on its boolean local 4 at PCs 21/23 (`renderer.javap.txt:35–103`):

* True: when the player helper is null or world display slot 1 is null, PCs 58–80 obtain a scoreboard via factory call `ICHOCHCHOIORIOCHHCOROIIRICICIC()` at PC 61, pass it and `Lunar Client` to the factory objective call at PC 75, then configure the returned objective's display name at PC 113. The results occupy scoreboard local 6 and objective local 5. The loop at PCs 118–184 supplies each of four sample names and **that same objective local 5** to `B.bridge$getValueFromObjective` at PC 164, then sets each non-null score to zero at PC 179. These calls are confined to the factory/sample branch. The factory implementations were not inspected, so fresh allocation and isolation from the live scoreboard are not proved.
* True with an available real slot-1 objective: PCs 190–213 fetch world scoreboard slot 1 into local 5. This preview branch does not use the team-colored objective cache.
* False: PCs 218–222 load the cached field into local 5. The normal HUD route has just required the false-branch gate to succeed, which supplied a non-null cached objective.

All three branches meet at PC 224 with objective local 5. It is not overwritten later in this method. The original stack/local bindings are:

| Call PC | Receiver | Exact supplied argument | Result/use |
| --- | --- | --- | --- |
| 257, `O.bridge$getScoreboard` | objective local 5 (load PC 255) | none | scoreboard local 7 |
| 268, `B.bridge$getSortedScores` | scoreboard local 7 (264) | objective local 5 (266) | collection local 8 |
| 484, `B.bridge$getPlayersTeam` | scoreboard local 7 (475) | score local 19's `bridge$getPlayerName()` | team local 20 |
| 499, `Q.bridge$getScoreComponent` | score local 19 (495) | objective local 5 (497) | Adventure Component, immediately measured at 504 |
| 921, `Q.bridge$getScoreComponentBridge` | score local 24 (917) | objective local 5 (919) | bridge Component local 27, drawn at 968 |

The exact signatures are present on those original `invokeinterface` operands and independently in the three bridge disassemblies. In particular:

```text
B.bridge$getSortedScores
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)Ljava/util/Collection;

Q.bridge$getScoreComponent
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)Lnet/kyori/adventure/text/Component;

Q.bridge$getScoreComponentBridge
(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;)Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
```

Score local 19 comes from the selected collection through filtering and list copies: collection local 8 → score local 11 at PCs 303–313 → accepted into list local 9 at 340–344 → local 10 at 353–358 → local 11 at 370–397 → iteration/cast/local 19 at 463–473. In the later draw loop, iterator PC 831/cast 836/store 839 produces score local 24. These are score objects, not resource snapshot strings. The filter excludes null names and `#` prefixes (PCs 315–350). The >15 branch uses **unfiltered collection size minus 15** as `Iterables.skip`'s count at PCs 372–382; it must not be rewritten as filtered size minus 15.

The numeric drawing call at 921 is skipped by `ifne 973` at PC 914 when setting field `IIIIOROCOORICHIHOICIIIIHORRICR` (key `numbers`) is true. The width call at 499 occurs earlier regardless of that flag. No user-facing interpretation of the key is needed for this flow proof.

Critical limit: `Q.bridge$getScoreComponent` has a default implementation (`score_bridge.javap.txt:11–19`) that calls `bridge$getScorePoints()` at PC 1 and builds a red numeric Component. It never loads objective parameter local 1. The other component method is abstract. Therefore the exact objective **is supplied** at both calls, but objective-sensitive behavior and concrete adapter dispatch are not established.

Source: candidate Java `:95–133,154–167`. Evidence: `renderer.javap.txt:35–233,355–430`; `score_bridge.javap.txt:11–30`.

### 5. Distinguish the snapshot resource

S's extractor takes a scoreboard parameter, supplies slot 1 at PC 10, obtains sorted scores at 18, looks up the team by score name at 66, skips a null team at PCs 73–78, takes only `bridge$getPrefixAndSuffix()` at 84, reverses at 99 and snapshots at 103 (`snapshot_resource.javap.txt:101–146`). This confirms the guide's resource behavior in original bytecode.

There is no direct member operand targeting S in the inspected disassemblies of C or R. This is a bounded negative check, **not** proof of no inherited/transitive dependency or runtime relation. No candidate-to-resource read/retain/event binding is claimed. The direct bridge renderer also permits a null-team formatting fallback (`candidate Java:208–211`; `renderer.javap.txt:677–687`, helper PCs 0–15), unlike S's team-only snapshot.

## Reproduction, measurements, and changed files

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Commands actually run from `D:/projects/Lunar-client-crack`:

```powershell
& './decompiled/agent45-wave2/20-scoreboard-flow/capture.ps1'
& './decompiled/agent45-wave2/20-scoreboard-flow/build-evidence.ps1'
```

`capture.ps1` uses `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javap.exe`, version **21.0.11**, with `-classpath lunar-original.jar -p -c -s -l` on exactly the eight listed classes. It computes hashes directly from the original JAR entries, without loading classes or extracting/regenerating a shared index. Every exact class command is recorded in `input-manifest.json`. All eight disassemblies succeeded. The final console table displayed blank rows because it selected properties from ordered dictionaries; the populated JSON manifest and disassemblies were read back and are the evidence.

`build-evidence.ps1` parses the owned disassemblies only, selects **13 exact method bodies**, checks **62 original instruction sites**, checks the exception interval and the bounded resource/default-formatter negatives, and verifies that every finding offset names a real instruction in its specified method. It was rerun after correcting two manually recorded draw-loop offsets (834/837 → 831/836/839); the disassembly was not regenerated. `proof-sites.json` also records source/guide hashes and disassembly hashes/line counts. No compiler, roundtrip verifier or game execution was needed; emitted/recovered classes: **0**.

Exactly these new files belong to this attempt:

* `REPORT.md`, `result.json`, `capture.ps1`, `build-evidence.ps1`, `input-manifest.json`, `proof-sites.json`.
* `candidate.javap.txt`, `renderer.javap.txt`, `hud_base.javap.txt`, `hud_interface.javap.txt`.
* `snapshot_resource.javap.txt`, `scoreboard_bridge.javap.txt`, `objective_bridge.javap.txt`, `score_bridge.javap.txt`.

## Remaining boundary and next action

Confidence is high for the original operands, local/stack bindings and ordinary HUD gate-to-draw route. The closed boundary is the static preview/real selection plus selected-objective-to-score-call binding. The concrete game-version scoreboard/score implementation, bridge dispatch, native consumption, all actual activation and rendering parity remain open. The retained cache on a failed gate also means direct render callers and world/reset lifecycle cannot be assumed safe merely from this route.

Next: use the existing exact interface-implementation/reference evidence to select the concrete B/O/Q adapters for the supplied game version and inspect those original method bodies. Separately inspect direct HUD callers and cache reset/world transitions. Do not mark resource consumption, runtime activation, module behavioral completion, or whole-client readiness from this static proof.
