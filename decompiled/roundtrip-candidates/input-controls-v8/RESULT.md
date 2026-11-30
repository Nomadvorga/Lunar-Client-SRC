# Input controls v8: complete GLFW keyboard helper

November 30, 2026. Original cycle-eight agent 8 of 15.

The new complete keyboard-helper source unit has **2 MATCH / 0 MISMATCH /
0 UNRESOLVED / 0 original-missing**, with no verifier errors, under the unchanged
`resolved-class-structure-v1` oracle. The gain against the frozen seventh-cycle
baseline is **0 ordinary identities, 2 adapted identities, and 1 newly complete
lexical source unit**. There are **0 mixed, 0 partial, and 0 individual-only
accepted units**. The two compiler hypotheses emitted two complete versions of
the same lexical unit; only the second version after adaptation is accepted.

## Exact accepted closure and accounting

The complete original archive closure is exactly these two entries:

```text
com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
com/moonsworth/lunar/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1.class
```

Both are new adapted identities. The generated enum-switch class is part of the
enclosing source unit, not a second source-unit gain. Original-JAR closure,
archive ownership, frozen class membership, the cumulative source-version index,
and the 92 historical holder exclusions were checked before the first target
compile. Neither entry nor this source owner occurs in the frozen accepted
inventories. See `evidence/selection-and-deduplication.json` and
`evidence/accepted-source-unit.json`.

The frozen checkpoint is `f6236bd3d781cfab851946397d3eccfc41320677`:
251 ordinary, 198 adapted excluding ordinary, 449 union. Concurrent eighth-cycle
gains are excluded. No shared index was changed, and this result does not claim
new cumulative coordinator totals. Previously accepted key enums, key-version
units and key-name/input contracts were not recompiled or recounted. No ordinary
batch manifest or optional passing-subset compilation was created.

## Bounded compiler work and retained failures

There were exactly **2 materially distinct target compiler hypotheses** out of
the permitted maximum of three, **0 optional-subset invocations**, and **0 target
compiler failures**. Both target compiles returned numeric exit 0 and emitted
exactly the two original closure entries. Their strict failures remain preserved.

| Preserved stage | Selected | MATCH | MISMATCH | UNRESOLVED | Full differing facts: enclosing / synthetic |
| --- | ---: | ---: | ---: | ---: | ---: |
| H1 unchanged complete source, raw | 2 | 0 | 2 | 0 | 20 / 124 |
| H2 explicit branch-local stores, raw | 2 | 0 | 2 | 0 | 5 / 124 |
| H2 static synthetic field identity restored | 2 | 1 | 1 | 0 | 4 / 0 |
| H2 candidate-only compact frame pruning | 2 | 2 | 0 | 0 | 0 / 0 |

All four reports have 0 original-missing and 0 errors. Each retains its complete
17,430-entry unselected original-only array, ignored facts and policy limits.
Across stages there are 8 selected class occurrences: 3 MATCH occurrences and
5 MISMATCH occurrences. These are evidence occurrences, not distinct gains.
Every stage has both its full strict JSON and its complete all-facts export;
nothing was truncated or substituted for a passing scope.

H1 used unchanged CFR source. Static original and candidate disassemblies showed
separate local stores in the original mouse/key branches, whereas the decompiled
ternary produced a merged store and a different instruction/branch shape. H2
changes only that ternary to an uninitialized local and explicit if/else
assignments. The complete snapshots and unified patch are retained under
`evidence/source-snapshots/` and `evidence/trial-02-source.patch`.

The final owned source and exact H2 compiler input have identical SHA-256:
`c0aa9fff0cf515dfaf2b90a703c2da53a40994b5118ac6d2d35e230462690aaa`.
The H1/raw source SHA-256 is
`0d6315b133f29b40271f2b4ec13631be5460a426153b3a5287176ebeef51992a`.
There is no source/compiler namespace bridge. `evidence/source-provenance.json`
is the historical H1 observation; its initial candidate hash is intentionally
preserved, while `evidence/accepted-source-unit.json` binds the final H2 source.

## Dependency view and installed tools

Target compilation used the installed Temurin javac 17.0.19 with `--release 17`,
`-proc:none`, `-implicit:none`, `-g:none`, UTF-8, an empty sourcepath, and only
`dependencies/h1-exact.jar` as its classpath. Exact actual executable paths,
argv, cwd, timestamps, input hashes, numeric exits and complete stdout/stderr
are retained in `evidence/commands/` and `evidence/logs/`. There were no argfiles.
The offline parser/transform tools ran on installed Temurin Java 21.0.11.

The narrow compile view contains exactly five genuine, unchanged class entries:
the previously accepted key enum, the keyboard interface, the original static
bridge, its game-bridge return interface, and the already-local LWJGL 3.3.3
`org/lwjgl/glfw/GLFW.class`. Four entries came from the original JAR; GLFW came
from the local ordinary lwjgl-glfw JAR. Donor archives and each selected entry
are SHA-pinned, with ownership, duplicate, case-alias and multi-release checks in
`evidence/h1-exact-dependency-view.json`. The selected target implementations
are absent from the view. No whole donor JAR was appended, no declarations were
fabricated, and no native JAR was used. Dependency entries are compile-only
suppliers and contribute zero new recovery gains. Successful compilation does
not establish their runtime closure.

The unchanged sealed
`hud-switch-field-v5/tools/RestoreStaticSyntheticIntArrayFieldNamesV5.java`
restored the exact `[I`, flags `0x1018` field
`ORIHCHOOHOORCCHORCROORHRIHCOCC` in the synthetic switch helper and its typed
references. The mapping records 123 typed uses. Both selected classes passed
the raw/protected-byte and normalized forward/inverse identity gates. The tool
appended two authorized field-identity constant-pool entries per class; these
are typed field-name restoration, not class-entry insertion or a pruner bypass.
No original JAR, instructions or frames were supplied to that transformer.

The unchanged candidate-only `PruneDeadFrameLocals.java` then used compact
encoding. The enclosing class had **247 changed frames and 259 pruned local
slots**. The synthetic class had **0 changed frames and 0 pruned slots** and was
byte-identical across pruning. Both classes remain adapted because field-name
restoration changed each. `evidence/per-class-stage-audit.json` binds every raw,
field-named and pruned class to its exact hash, full audit and durable archive
member, including the byte-identical stage. The separately inspected
`RestoreCapturedFieldNames.java` was not invoked. Compiled
`RestoreSyntheticMethodNames` was not invoked as an adaptation stage.

Final candidate hashes:

| Entry suffix | SHA-256 |
| --- | --- |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `9c8b31792cc1c5eb3988c8939013e57f3963ce6c7db77acfd7dc3ba42421ca29` |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1.class` | `2a50b5543100a5bc37437b120aa22deba373d0b0cb52bafa14bcea8ee866848f` |

## Exact proof invocation counts and durable retention

`run.py` spawned **23 recorded proof subprocesses**:

| Role | Invocations |
| --- | ---: |
| Target source compilation | 2 |
| Offline unchanged-tool compilation | 2 |
| Installed JDK version observations | 2 |
| Original static disassembly | 2 |
| Candidate static disassembly | 4 |
| Unchanged strict oracle | 4 |
| Complete all-facts export | 4 |
| Static synthetic field identity | 1 |
| Candidate-only frame snapshot | 1 |
| Candidate-only frame pruning | 1 |

Their numeric exits are **20 exit-0 and 3 exit-1**; the three exit-1 calls are the
three retained failing strict stages. These 23 count only the runner's recorded
proof subprocesses. Shell/read/pin/survey/finalizer wrappers and earlier setup
attempts are outside that count; a complete historical wrapper count is not
available and is not invented. `evidence/command-validation.json` rechecks every
recorded input and stream hash and verifies genuine earlier pins for every
external recorded command input. Finalization executed no target compiler,
oracle, Java process or adaptation tool again.

`archives/build-proof.zip` preserves **all 53 build files**, including **51 class
files**, both raw target compiles, all adaptation stages, offline tool outputs,
the pruner snapshot and report. It has SHA-256
`604403f60289f32a7cfa3dfa22bf7830eca089de8748811a7074d7213b6074eb`.
The two accepted class entries are also in `archives/accepted-adapted.jar`,
SHA-256 `347799b1b73d6cc747bd1a5349f5884738229d1b54fd73a32166e5228c4a0542`.
Both archives received full expanded hash readback, duplicate/path checks and
byte comparisons against the retained build tree. `evidence/archive-readback.json`
maps all ephemeral build bytes to durable archive members. There are eight
candidate class-stage occurrences; the other build classes are offline tools.
No loose ignored class files are needed as durable evidence.

## Protected inputs, setup limitations and terminal seal

`protected-hashes.json` records **5,826 observations / 5,826 unique resolved
Windows paths**, all unchanged at the terminal check. Of these, **5,825** have
before-substantive-read observations paired with terminal-after hashes. The
coordination README is the single **after-initial-mandatory-read** observation;
its later pin is not presented as a before-read guarantee. Actual observation
timestamps and roles remain intact. Current Python runtime details are separately
classified current-only, not added as retrospective before-execution proof.

The initial Python Store-alias failure is preserved in
`evidence/setup-python-alias-failure.json`, including the command text and exit 1.
A later setup pin attempted nonexistent
`fabric-mod/tools/deobfuscation/PrepareCompilerNamespace.java` and failed before
persisting that call's ledger updates. The correct `CompilationNamespaceView.java`
was subsequently protected. The original failed call's complete argv, traceback,
numeric exit and timestamp were not durably captured. The earlier Python version
observation also lacks its original streams. `evidence/setup-retrospective.json`
states these gaps explicitly; neither setup attempt is replayed or represented
as exact recovered evidence. Neither invoked the target compiler or emitted
target classes. These setup-retention limits do not replace the complete target
compile, stage, strict-oracle, archive or external-input command records.

The original JAR remains SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the unchanged strict oracle source remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Prior sealed trees, shared tools, raw sources and existing documents were not
modified. No Git commands, delegation, downloads, client launches, target class
loading or native input execution occurred. Settings, editor, events and resource
ownership stayed with the other assignments. The old composite constant-pool
rejection, known unsupported attributes and previously proven input units were
not retried.

The matching new Fabric document has exactly the same contents as this result.
The terminal `inventory.json` covers every durable owned artifact and that
document, excludes only itself, rejects conflicting path aliases, and retains
SHA-256 plus byte counts. It has **118 durable file rows: 117 owned artifacts
and 1 matching document**. Build bytes are represented by their complete durable
archives, with zero ephemeral inventory rows. The inventory is the last written
artifact; its own SHA is returned in the terminal handoff to avoid a self-hash
cycle. There are no remaining background mutations and no writes after seal.

Structural equality is the claim. This result does not establish source-text
identity, JVM verification, linkage, runtime or dependency closure, input delivery,
native behavior, client launchability or whole-client equivalence.
