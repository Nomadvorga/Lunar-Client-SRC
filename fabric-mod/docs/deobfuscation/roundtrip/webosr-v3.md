# Preserved WebOSR wrapper recovery — cycle 3

**27 recovered Java sources compile into all 37 original class names.** The
unchanged verifier reports **30 MATCH, 5 MISMATCH, 2 UNRESOLVED**, with zero
original-missing classes, zero original-only classes, and zero report errors.
Every emitted class was compared. Zero classes are byte-identical, and the
selected scope remains `FAIL`.

Durable review links:
[current complete strict report](../../../../decompiled/roundtrip-candidates/webosr-v3/evidence/trials/trial-02-overlay/verification.json),
[all seven nonmatches](../../../../decompiled/roundtrip-candidates/webosr-v3/evidence/nonmatches.json),
[overlay bytecode provenance](../../../../decompiled/roundtrip-candidates/webosr-v3/evidence/overlay-provenance.json),
and [final artifact inventory](../../../../decompiled/roundtrip-candidates/webosr-v3/evidence/artifacts.json).

The only original input is
`fabric-mod/tools/web-runtime/runtime/webosr.jar`, SHA-256
`9e327094bbb1b96b5d064e6b69abcbeb186f2bb38aa469a63883f2b7c6895392`.
“Original” means this exact preserved local wrapper, not proven publisher
provenance. This scope is separate from the current Fabric implementation,
`lunar-original.jar`, and the 17,432 Lunar-class recovery metric. No shared
manifest, registration, or tool was modified.

Owned artifacts are under `decompiled/roundtrip-candidates/webosr-v3/`,
abbreviated `W/` below.

## Provenance and dependencies

All 37 input classes have major **60**, minor **0**: Java 16. The actual compiler
was Temurin **javac 17.0.19**, using `--release 16`: **actual JDK 17, not actual
JDK 16**. JDK 8 cannot compile these record declarations. Full original class
versions, SHA-256 values, flags,
hierarchy, fields, method descriptors, and dependencies are retained in
`W/evidence/original/class-inventory.json`, with full `javap -p -s -c -v` output
adjacent to it. Extracted binary classes remain only in ignored historical
`W/build/inventory/original-classes/` and are not part of the durable handoff.

Narrow searches for existing Java files under the WebOSR package in `decompiled/`
and `ui-recovery/` found none. The existing
`decompiled/original-full/com/moonsworth/webosr/` contains an empty package
skeleton, not Java sources. The wrapper was decompiled once using the existing
local **CFR 0.152**:

```text
C:/Users/PC/Documents/Codex/2026-08-10/c-users-pc-appdata-roaming-prismlauncher/work/tools/cfr.jar
SHA-256: f686e8f3ded377d7bc87d216a90e9e9512df4156e75b06c655a16648ae8765b2
```

`W/decompilation-command.json` records its exact launcher, arguments, hashes,
and source searches. `W/raw/cfr/` is untouched output, preserving names;
`W/raw/cfr.log` and `W/raw/result.json` retain the tool result.

Original `jdeps --multi-release base -verbose:class -filter:none` output proves
that the wrapper's external dependency module is **java.base**. Both compilation
attempts used an empty user classpath and sourcepath; the original wrapper JAR
was not on the compile classpath. No stubs, copied original classes, invented
dependencies, or binary patches supplied missing implementations.

No network, downloads, Git, Gradle, nested agents, target class loading, target
execution, JNI invocation, client launch, native execution, or DLL disassembly
was used. Local compiler, decompiler, static inspection, and verifier tools ran.

## Two bounded compile trials

| Attempt | javac exit | Emitted/selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: |
| `trial-01-raw` | 0 | 37/37 | 29 | 6 | 2 |
| `trial-02-overlay` — current | 0 | 37/37 | 30 | 5 | 2 |

Only two of four permitted compilation trials were used. Durable copies in
`W/evidence/trials/trial-01-raw/` and `W/evidence/trials/trial-02-overlay/`
contain `command.json`, `sources.args`, `javac.log`, `verifier.log`, `result.json`,
`emitted-classes.json`, and the complete `verification.json` for each trial.
Historical `all-classes/` directories remain in ignored `W/build/trial-*/` only.
Commands include exact tool paths, flags, source hashes, dependency scope, input
hash, and verifier hash. Verifier exit 1 is retained as a failed selected scope.

The current durable proof is
`W/evidence/trials/trial-02-overlay/verification.json`. Its `results`
array gives the exact original/recompiled hashes and status of all 37 classes,
including nested enums, interfaces, records, and compiler bridges. No emitted
class was filtered out. Both strict JSON reports are copied byte-for-byte,
including original hashes and all seven nonmatch result objects. Their original
schema remains unchanged; the main summary uses schema 2. The unchanged
verifier's historical recorded invocation, retaining build reproduction paths, is:

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe' `
  -Xmx512m fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java `
  --original fabric-mod/tools/web-runtime/runtime/webosr.jar `
  --recompiled decompiled/roundtrip-candidates/webosr-v3/build/trial-02-overlay/all-classes `
  --output decompiled/roundtrip-candidates/webosr-v3/build/trial-02-overlay/verification.json
```

That historical output has already been copied to the durable path above;
no new verifier run was made during preservation. Choose a new JSON path for
any future reproduction. The shared verifier's before/after SHA-256 is
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Its structural-match policy does not establish source identity or behavior.

## Source overlay and failures

The three files in `W/source-overlay/` are assembled over immutable CFR output
into the current trial's `assembled-sources/`:

- `input/Mouse.java`: reorder nested enum declarations to reproduce original
  `InnerClasses`/`NestMembers` order. Enum values and bodies are unchanged. This
  produces the additional class-level match.
- `wrappers/PromiseJS.java`: restore `(String)null` at `_resolve`, supported by
  the original checkcast instruction. Only StackMapTable metadata now differs.
- `javascript/FunctionBus.java`: restore the same null cast, local allocation
  order, and separate child-bus assignment/null check, supported by original
  javap instructions. Several instruction differences disappear, but the class
  remains a mismatch. No speculative behavior repair was made.

The five current mismatches, below `com/moonsworth/webosr/`, are:

| Class | Remaining verifier differences |
| --- | --- |
| `NativeHandle` | `close()V` StackMapTable frame encoding/liveness |
| `input/Modifiers` | `toMask([Lcom/moonsworth/webosr/input/Modifiers;)I` StackMapTable locals |
| `javascript/FunctionBus` | StackMapTables; instructions in `stringToObject` and `subscribe`; `subscribe` exception-table differences. Only the first 40 differing facts are retained by the verifier, so this is not an exhaustive difference list. |
| `wrappers/NativeFuture` | javac adds checked `Exceptions` attributes to the two synthetic `Object`-returning `Future.get` bridge methods; the original lacks those attributes. |
| `wrappers/PromiseJS` | `resolve(Ljava/lang/Object;)V` StackMapTable locals |

The two unresolved classes are `handler/FileSystem$Payload` and
`javascript/FunctionBus$MethodInstancePair`. Both compile as records; the
unchanged verifier rejects their `Record` attribute. They are not counted as
matches or missing dependencies. All other 30 entries are structural matches.

For all 37 classes, a separate static check finds equal versions, flags,
superclass/interfaces, fields, and method name/descriptor/flag tuples. This
declaration-only comparison excludes code, attributes, exceptions, annotations,
and record components and does not override verifier failures. See
`W/evidence/declaration-comparison.json`.

`W/evidence/nonmatches.json` retains the complete seven current nonmatch result
objects, including reasons and every differing fact that the unchanged verifier
retained. No fact was removed from the copied strict report. Its first-40-facts
limit and clipped values remain explicit. `W/evidence/overlay-provenance.json`
and `.patch` preserve the exact three Java diffs, raw/overlay source hashes,
original class hashes, original bytecode excerpts with durable javap line anchors,
and complete baseline/current per-class verifier results. This documents source
changes against bytecode rather than inferring parity from the MATCH count.

## Complete Java/native boundary

The original JAR has **56 native methods in nine classes**, below
`com/moonsworth/webosr/`:

| Owner | Native methods |
| --- | ---: |
| `wrappers/Browser` | 23 |
| `wrappers/NativeFuture` | 4 |
| `wrappers/PlatformInterface` | 3 |
| `wrappers/PromiseJS` | 4 |
| `wrappers/Session` | 3 |
| `wrappers/WebEngine` | 7 |
| `wrappers/WebOSR` | 1 |
| `wrappers/image/ChildImageSource` | 4 |
| `wrappers/image/TexturedImageSource` | 7 |

All 56 retain their exact names, descriptors, and flags in emitted classes.
`W/evidence/jni-boundary.md` and `.json` preserve every native declaration's raw
source line, original descriptor/flags, original javap location, and generated
JNI-header location. Trial 2 used `javac -h`; all nine saved headers are now
durable under `W/evidence/jni-headers/`. The original build header directory
remains a historical reproduction path only. Header export names are generated JNI
conventions, not confirmed DLL exports or dynamic registrations.

The same evidence retains all **35 interface methods**, including texture,
clipboard, filesystem, logger, JS function/codec, image, browser listener, and
annotation contracts. Both `Browser.Listener.onCursorChange` overloads retain
their distinct descriptors. Private/volatile handle fields, private wrapper
constructors, every other field/constructor, enum classes, records, and class
dependencies remain in the inventory. Interface presence does not prove which
methods the DLL invokes. Generated record members remain verifier-unresolved.

Raw-source anchors, relative to `W/raw/cfr/com/moonsworth/webosr/`:

- `wrappers/WebOSR.java:15-18`: loads `UltralightCore`, `WebCore`, `Ultralight`,
  and `WebOSR-Binding`; native `createEngine` is at line 21.
- `wrappers/Browser.java:38-48`: translates keyboard/mouse enum values to private
  native integer signatures; listener contracts are at lines 73-120.
- `wrappers/WebEngine.java:16-26`: records its owner thread and drains the
  `FunctionBus` queue on that thread before native iteration.
- `javascript/FunctionBus.java:45-117`: reflects `@CallbackJS` methods;
  lines 119-221 route JS calls, queue work, bind codecs, and complete promises.
  The recovered `getParameterizedType().getClass()` expression is preserved,
  not corrected speculatively.
- `wrappers/PromiseJS.java:8-88`: volatile handle lifetime, codec binding,
  resolve/reject completion, and four private native entry points.

The ten adjacent DLL inputs were only hashed. Their paths, sizes, and SHA-256
values are in `W/evidence/original/input-hashes.json`, alongside the JAR, JDK, and
verifier inputs. `WebOSR-Binding.dll` remains **565,752 bytes of binary-only
implementation**, SHA-256
`4368a692fec3fa44f34fc3a356d676966f0b7191dd91fb5fc5b89064b01faebf`.
Ultralight/WebCore and Microsoft runtime DLLs also remain binary-only. JNI
registration, native object layouts, native ownership/threading, callback
attachment, rendering, and runtime compatibility remain unproven.

## Reproduction and evidence

The following is a historical/future reproduction command, not an additional
trial run during durable preservation. From the repository root, the candidate
can be reproduced in the next unused compile slot:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/webosr-v3/reproduce.ps1 `
  -Sources source-overlay -Trial trial-03-replay
```

Expected with recorded local tools: compile exit 0, 37 emitted/selected,
30 MATCH, 5 MISMATCH, 2 UNRESOLVED, verifier exit 1. The script rejects occupied
slots and enforces four total compilation trials. Trial 4 remains available.
`decompile.ps1` refuses to overwrite raw sources; do not decompile them again.

Regenerate original static inventory into a new path, without compilation:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/webosr-v3/inventory.ps1 `
  -Output decompiled/roundtrip-candidates/webosr-v3/build/inventory-replay
```

The durable handoff is self-contained in `W/evidence/`; it does not require the
ignored build tree to review either strict report, source/bytecode provenance,
hashes, logs, or JNI headers. `W/evidence/preservation.json` records **32
byte-identical text/header copies** from the historical build paths: six original
inventory files, three emitted inventory files, seven records for each of two
trials, and nine JNI headers. No generated `.class`, JAR, DLL, or build tree was
copied into the durable evidence.

Preservation used `node W/handoff.mjs collect` against already-saved results.
It compared preserved raw/overlay source hashes to every saved compiler-source
hash and preserved the complete original strict reports without rerunning the
compiler or verifier. The cancelled pre-preservation background generator was
replaced with a static finalization entrypoint; its historical source is retained
as text under `W/evidence/historical/`.

After documentation and all evidence edits, the final static inventory is made
from the repository root using:

```powershell
node decompiled/roundtrip-candidates/webosr-v3/report.mjs
```

Durable evidence in `W/evidence/`:

- `report.json` (schema 2): exact counts, trial results, failures, dependency
  scope, actual JDK17/release16 compiler facts, durable evidence paths,
  historical reproduction paths, and completion flags.
- `trials/trial-01-raw/verification.json` and
  `trials/trial-02-overlay/verification.json` (unchanged verifier schema 1):
  complete strict 37-selected reports, with commands/logs/hash records adjacent.
- `original/` and `emitted/`: complete static class inventories; the original
  directory also has full javap/jdeps, input hashes, and descriptor lists.
- `jni-headers/`: nine byte-identical generated headers; 56 native declarations.
- `jni-boundary.md` / `.json`: all native/interface contracts with source and
  durable bytecode/header anchors, plus every field and constructor.
- `source-index.json`: raw-source hashes, overlay hashes, and selected mapping.
- `source-compile-linkage.json` (schema 1): all 54 source-hash linkages across
  the two saved 27-source batches, tying each actual compiler input to preserved
  raw/overlay Java and retaining its original compile-time hash.
- `overlay-provenance.json` (schema 1) and `.patch`: exact three Java overlay
  changes, source/class hashes, bytecode excerpts, baseline/current strict facts.
- `nonmatches.json` (schema 1): five complete retained mismatch result objects
  plus two unresolved record results; all seven retained reasons/facts.
- `declaration-comparison.json`: explicitly limited declaration-only comparison.
- `compiler-platform-hashes.json` (schema 1): actual compiler/platform file hashes;
  distinguishes newly observed platform hashes from historical input baselines.
- `preservation.json` (schema 1): 32 copy records with historical/durable paths,
  byte counts, both SHA-256 values, and byte-identical flags.
- `protected-input-check.json` (schema 1): current SHA-256 values compared against
  original JAR/JDK/tool/native input baselines, including the unchanged verifier
  and CFR; all unchanged.
- `artifacts.json` (schema 2): `file_count`, `groups`, protected-input-check path,
  and `files[]` records with `path`, `relative_to`, `bytes`, and `sha256`. Includes
  every durable owned raw/source/overlay/script/evidence file and this document's
  hash; excludes every build tree and itself to avoid a self-hash cycle.

The saved reports retain proof that every emitted class from each trial was
selected. Finalization reads those saved results, checks preserved-copy hashes,
rehashes protected original/JDK/verifier/native inputs, and rejects drift. It
does not invoke a compiler, verifier, target class, or test. `artifacts.json` is
deliberately its last file write. All binary class output remains ignored under
`W/build/`; durable evidence is intended for normal staging without force-adding
ignored build output. Git/staging/commit/push operations belong to the main agent.

Completion flags remain **`sourceComplete=false`, `runtimeComplete=false`,
`fullClientComplete=false`**. Recovered Java and complete wrapper compilation
are present; exact original source identity, full wrapper structural parity,
native source, runtime equivalence, and full-client recovery are not proven.
