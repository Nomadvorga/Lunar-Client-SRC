# Task 02 — Coordinates support recovery

Status: **one complete adapted owner MATCH; one formatter owner compile-blocked**. This is a proposal for independent review, not an admission. The current admission head is admissions-016: **331 ordinary + 332 adapted = 663 identities**; no newer file was present at continuation or sealing. Exact root-array reconstruction and contribution hashes are retained.

## New proof

Recovered original binary owner: `com/moonsworth/lunar/client/util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR`. Its original closure contains exactly one class and no nested classes. Every stage emitted exactly that identity. The complete final scope is **1 selected, 1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original-missing, 0 errors** under the unchanged `resolved-class-structure-v1` verifier. **0 ordinary / 1 adapted class is proposed; shared admissions and global totals are unchanged.**

Original class SHA-256: `25b656cf79f0826efc676811fe94e671344f0144b55349d330a910999629e832`. Final candidate SHA-256: `2aba89c2efc5e6e792f7f691aefd8f4d1ea57edee0a4fb6765ca594fe4a42e66`. Original archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Verifier source SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`. Source identity, raw class-byte identity, full JVM verification, runtime/render equivalence and whole-client readiness are not proven.

The original Coordinates owner calls this helper from `HRHHIHCRCCIORIOOIIHROOIIRHIOHH(D)Ljava/lang/String;` at PC **31** (floor), and `RCIHRICOHHRRCHICIICHOHCCIROROH(F)Ljava/lang/String;` at PCs **49** (angle wrap) and **78** (sector floor). See `evidence/commands/retry02-coordinates-owner-javap.stdout.txt`, lines 325–407, and readable Coordinates source lines 105–119, pinned in `retry-02/evidence/coordinates-support-boundaries.json`. The helper's entire 17-method declaration set was retained, not extracted methods or a substitute owner. F3 and Direction owners were not edited or compiled.

## Compiler and strict stages

| Complete numeric owner stage | Target javac | Strict | Differing facts |
| --- | --- | --- | ---: |
| Byte-for-byte navigation source copy | exit 0 | MISMATCH | 11 |
| Two original-backed assignment splits | exit 0 | MISMATCH | 7, all StackMapTable |
| Existing candidate-only frame pass | no new target compile | MATCH | 0 |

The isolated target compiler is **javac 17.0.19**, with `-J-Xmx256m --release 17 -proc:none -implicit:none -encoding UTF-8 -g:none`, explicit empty sourcepath, and only the genuine local Lombok JAR on its classpath. Neither selected original implementation nor any client implementation was on that classpath. JDK 21.0.11 compiled and ran the byte-analysis tools. Full compiler/platform/dependency input hashes, arguments, streams, numeric exits and exact emissions are pinned in `evidence/commands/`. Original and all candidate class stages remain independently available.

The only source edits split `if ((f %= 360.0f) >= 180.0f)` and the double analogue into modulo-assignment statements followed by conditionals. Original bytecode has store/load pairs (float PCs 4/5; double PCs 5/6), whereas the combined decompiler expressions introduce `dup`/`dup2`. No declaration, descriptor, identity, branch body, literal or algorithm was changed. Exact old/new text and source hashes are in `evidence/math-source-repairs.json`.

The unchanged `PruneDeadFrameLocals.java` compact policy then pruned **13 frames / 41 local slots** using candidate bytes only. Its own audit proves all non-StackMap bytes preserved, records no original code/frames, no hierarchy lookup, no frame/max computation and no target execution. This transformation is why the result is **adapted**, not an ordinary source-only match. Final proof is the separately executed unchanged strict verifier, not the adapter audit. See `evidence/math-frame-prune-report.json` and `evidence/math-final-strict-compact.json`; exact full reports retain all original-only entries.

## Formatter blocker, fully retained

The second selected owner is `com/moonsworth/lunar/client/util/HOCOROROOHOOCRHOROHHCIOOHIIIRO`, used by the generic Coordinates child ID factory: original `ICORIIHHHHOCIHIOOCRHCROHRHHCII(Ljava/lang/String;)Ljava/lang/String;` call at PC **1**. It also has exactly one original class and no nested closure. Its unchanged full source was copied into the fresh `retry-02/sources/formatter-attempt-01/` tree.

Real javac exited **1**, with **6 errors and 0 emitted classes**. The line-12 font import resolves the prefix as interface `OOOIOHCCCRHHIIRHHIORRIOIRORICO` rather than its package descendant; lines 23, 29 and 40 consequently cannot resolve the font singleton method. Both colliding original entries exist and are hash-pinned. Lines 16 and 60 also lack genuine `org.apache.commons.lang3.text.WordUtils` declarations on the enumerated classpath. No strict run was made on empty outputs. No stubs, speculative repairs, stripped annotations, renamed target identities or dependency gains are claimed.

Its diagnostic-only classpath was the original JAR plus genuine local Guava and Lombok JARs, with an empty sourcepath. It includes the selected original owner; that is explicitly qualified and is not a successful isolated proof. The matched numeric owner's classpath is separate and does exclude all selected original implementations. Blocker details, original entry hashes, all six compiler diagnostics, ordered classpath member checks and next steps are under `retry-02/evidence/formatter-*.json` and the `retry02-formatter-compile-01` receipt/streams. Next work needs an audited original-backed namespace/lookup treatment and a genuine repository-local WordUtils supplier, then a fresh complete owner compile and strict comparison. This is not a repository-wide claim that no supplier exists.

## Preservation and handoff

The continuation reread the wave README, existing owned scope and carried strict report, then checked current admissions. Completed partial measurements were **not replayed**. Fresh continuation artifacts use `retry-02`. Earlier preparation schema mistakes are recorded in `evidence/preparation-recovery*.json`; they occurred before source/compiler outputs. An initial exploratory recursive count included temporary evidence names and was replaced by the exact validated **663**-identity root-array reconstruction; it is not used as an admission set.

There were **18 managed JDK invocations**, including **3 target compiles**, **3 strict comparisons**, **2 analysis-tool compiles**, **6 javap inspections**, **2 version queries**, and **2 candidate frame-tool invocations** (snapshot and transform). Every actual command is in `COMMANDS.md` and `evidence/invocation-inventory.json`. Candidate/native library/client classes were never loaded or executed. There were no Git operations, Gradle runs, dependency installs, network access, user-profile access, nested agents or shared/admission edits.

All new files are confined to `decompiled/agent45-wave2/02-coordinates-recovery/` and `fabric-mod/build/agent45-wave2/02-coordinates-recovery/`. The exact list is `result.json.exact_changed_files`; `inventory.json` binds every owned file except itself. `retry-02/evidence/protected-after.json` reports **114 equal protected observations**. Those endpoint hashes do not retroactively establish before-first-read timing. Original supplier evidence is marked as such and is never counted as recovery.

Final review entry points: `result.json`, `evidence/stage-manifest.json`, `evidence/math-final-strict-compact.json`, `retry-02/evidence/formatter-blockers.json`. Independent coordinator review is the next action for the one adapted proposal; the formatter remains blocked.
