# Task 15: bounded bootstrap support recovery — blocked

**No new recovery or original-bytecode proof was obtained.** The selected, unadmitted support owner is `com/moonsworth/lunar/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI`. Its navigation source was forked byte-for-byte into this task's tree and compiled in isolation. The compiler failed with one error and five warnings and emitted zero classes. The permitted repository inputs did not supply original Genesis bytecode for an honest strict comparison.

All new files are under `decompiled/agent45-wave2/15-bootstrap-recovery/`. No shared sources, admissions, tools, generated outputs or other workers' trees were modified. No network, nested agent, Gradle build, launcher, client, recovered class, native library or service was run. **The launcher-to-runtime-coordinator connection remains unproven.**

## Inspected evidence and bounded selection

Read `decompiled/agent45-wave2/README.md` and `fabric-mod/docs/deobfuscation/README.md`, the existing Genesis and ClientGameBootstrap navigation sources, the nearby classloader/build-data candidates, existing dependency-input documentation, and admission manifests before choosing the bounded source unit. `selection.json` records the candidate screen and source-derived member erasures.

The selected source has 68 lines, uses JDK APIs only and declares no nested class in the navigation text. `Genesis.java:156,176,181` references this helper for the prelaunch/game classloader boundary. These are source observations; they are not original-Code reachability, dispatch, runtime activation or coordinator-linkage proof. The larger `ClientGameBootstrap`/game-classloader owners and the build-data owner with a nested enum were deliberately left outside the selected unit.

`evidence/admission-membership.json` reconstructs the 502-entry v8 baseline, all v9 contributions in admissions-008, and all sixteen v10 contributions through admissions-016. It obtains **663 unique entries, zero duplicates**, and the selected identity is absent. The v8 baseline pin, v10 contribution pins and v10 append-only links were checked. Earlier v9 individual links, historical native receipts and complete historical seals were not reaudited. Two initial membership-reader schema failures are retained with source snapshots and failure receipts; the successful reader explicitly handles the observed `classes`, `accepted`, `entries` and `rows` arrays.

## Original-bytecode blocker

`lunar-original.jar` SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Direct ZIP inspection finds no `com/moonsworth/lunar/genesis/` entries. Therefore it cannot serve as the original input for this selected Genesis owner, and this work contributes **zero** to the main-JAR recovery metric.

The repository-only archive scan examined **2,464 JAR/ZIP paths** under `lunar-original.jar`, `decompiled/`, `fabric-mod/`, `build/` and `ui-recovery/inputs/`: **2,376 readable archives**, **88 errors**, **zero exact base-entry hits for the selected owner or its `$` children**, and **zero base Genesis class entries** in readable archives. Full paths and errors are retained in `evidence/repository-archive-scan.json`; `evidence/scan-summary.json` records the scope. Of the errors, 87 are unreadable/malformed archive errors (60 central-directory corruption, 26 invalid directory offsets, one missing end record); one is a temporary archive from another worker that disappeared between enumeration and opening. These errors qualify the negative search result. The search did not recursively unpack nested archives or inspect prefixed class entries inside snapshot archives, files with other suffixes, excluded top-level directories or external inputs. An exact filename glob also found no loose selected `.class` file.

Existing repository documentation `fabric-mod/docs/deobfuscation/roundtrip/dependency-inputs-v5.md:52-57` points to a separate, external Genesis donor with historical SHA-256 `bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0`. That is carried documentation, **not a donor hash reverified here**. Its external path was not accessed because this task permits repository inputs only. No original selected-class hash, classfile version, bytecode offsets, flags, hidden/nested closure, exception table or stack-map facts could be established.

## Isolated compiler trial

The original navigation source and exact compiler input both hash to:

```text
67972700f17f37b497fd94edb10b0b369b7382bb081855e5b2cd50b22184d678
```

Compiler: `C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe`, reporting **javac 21.0.11**. The sole compiler input is the byte-exact fork under `attempt-01-navigation/sources/com/moonsworth/lunar/genesis/`. Classpath and sourcepath both point to the explicit empty `attempt-01-navigation/empty-lookup/` directory. Annotation processing and implicit compilation are disabled. The `--release 17` option is a provisional source-diagnostic target, not a bytecode-verified claim about the original Genesis class version.

The full native argument arrays, absolute input/output paths, timestamps, durations, numeric exits, source hashes and emitted identity list are in `attempt-01-navigation/compile-receipt.json`. Compiler command, expressed relative to this task directory:

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe' --release 17 -proc:none -implicit:none -g:none -encoding UTF-8 -Xdiags:verbose -Xlint:unchecked -classpath attempt-01-navigation/empty-lookup -sourcepath attempt-01-navigation/empty-lookup -d attempt-01-navigation/classes attempt-01-navigation/sources/com/moonsworth/lunar/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI.java
```

Version query exited **0** in 136 ms. Compilation exited **1** in 529 ms. It reported **one error, five unchecked warnings**, and emitted **zero classes**. The exact error at source line 44 is:

```text
error: incompatible types: Object cannot be converted to In
         var2 = var16.newInstance(var8.toArray());
```

Reflection returns `Object`, while the decompiler's local variable is the method type parameter `In`. Complete diagnostics are in `attempt-01-navigation/compile-stderr.log`. No speculative cast, checked-exception workaround, fabricated body, helper rename, stub, namespace adapter or classfile patch was introduced. The raw source's `throw Throwable` sites are also visible, but this failed compile does not establish their eventual diagnostics after the first type defect is corrected.

Strict comparison was **not run**: there is no original selected bytecode and no emitted candidate class. Running an empty comparison or using the main JAR as a false original would not establish recovery. The existing `CLASS-EQUIVALENCE.md` documentation was inspected and `RecoveredClassVerifier.java` was hash-pinned; neither was changed, and the tool was never compiled or executed by this task. The result has **0 ordinary MATCH, 0 adapted MATCH, 0 strict rows, 0 recovered identities**.

## Commands and reproducibility

Run from `D:/projects/Lunar-client-crack`:

```powershell
& 'decompiled/agent45-wave2/15-bootstrap-recovery/inspect.ps1'
node 'decompiled/agent45-wave2/15-bootstrap-recovery/audit-admissions.cjs'
& 'decompiled/agent45-wave2/15-bootstrap-recovery/compile-navigation.ps1'
node 'decompiled/agent45-wave2/15-bootstrap-recovery/finalize.cjs'
```

Actual execution order was archive inspection, first membership attempt (exit 1), isolated compiler trial (version exit 0 / compile exit 1), second membership attempt (exit 1), final successful membership check (exit 0). The two failed membership script versions/receipts remain in `evidence/`. Do not rerun `compile-navigation.ps1` into its existing attempt: it refuses to overwrite evidence. A new compile requires a new owned attempt directory and the original bytecode input first.

An initial read-only Python ZIP-inspection attempt failed before executing its script because `python` resolves to the unavailable Microsoft Store alias. ZIP inspection then used .NET `System.IO.Compression.ZipFile` through PowerShell. The remaining shell calls were bounded filesystem/tool discovery, read-only archive/error/schema inspection, evidence snapshot copies and final verification. No dependency installation was attempted. Native compiler invocations are recorded completely rather than inferred from report existence.

`evidence/input-pins.json` pins the orientation inputs and comparison-tool source. These hashes were taken **after initial orientation reads**, before the compiler trial, so they are not retrospective timing proof. The final verification checks those same inputs again and verifies the source fork, compiler diagnostics, zero emissions, admission result and explicit result qualifications. `inventory.json` lists every owned file and its SHA-256 except itself; `result.json` contains the exact changed-file list, including that inventory. No shared edit was needed.

## Next action

Stage an authorized, byte-preserved Genesis donor inside repository inputs. Verify its hash against its supplied provenance rather than assuming that a historical donor name/hash is authoritative. Use static `javap -p -s -c -v` on the selected owner, enumerate its actual `$` closure and establish original class/member hashes, flags, descriptors, exception handling and frame structure. Only then repair the navigation source from that evidence, compile into a new isolated attempt with an evidence-backed target release, and run the unchanged strict comparator against the Genesis donor and every emitted identity. Keep any Genesis result separate from the 17,432-class main-JAR metric, and keep the launcher-to-runtime-coordinator boundary explicitly unproven.
