# Scoped original-enum runtime parity

Implemented in `fabric-mod/tools/deobfuscation/OriginalEnumParityChecks.java`.
Executed November 29, 2026 from `D:\projects\Lunar-client-crack`.
No applicable `AGENTS.md` was found in the workspace or its ancestor directories.

The three reviewed enum owners passed the scoped behavioral comparison against an
independent JDK 8 compilation of their **unchanged raw decompiled sources**. The same
classfiles also passed on JDK 25. Every report states `whole_client_parity: false`.
These results establish neither whole-client equivalence nor byte-identical
classfiles. Agent 9's candidate sources/manifests were not used or changed.

## Reviewed scope and evidence

Before any original-class execution, the raw source and original JAR's `javap -v
-p -c -s` output were inspected for these exact owners:

| Owner | Constants in original order | Original class major |
| --- | --- | --- |
| `com.lunarclient.apollo.api.ApiRequestType` | `GET`, `POST` | 52 |
| `com.lunarclient.apollo.module.title.TitleType` | `TITLE`, `SUBTITLE` | 52 |
| `com.lunarclient.apollo.client.mod.LunarClientModType` | `FABRIC_INTERNAL`, `FABRIC_EXTERNAL`, `FORGE_INTERNAL`, `FORGE_EXTERNAL` | 52 |

All three original constructors only forward `(String, int)` to `Enum.<init>`.
Their static initializers only allocate their own constants, assign the reviewed
names/ordinals and fields, and construct the enum backing array. `values()` clones
that array. `valueOf(String)` calls `Enum.valueOf` and casts to the owner. There are
no additional fields, interfaces, methods, handlers, native calls, or overridden
`toString()` implementations. The raw sources contain the same constants, empty
private constructors, and empty explicit static blocks. The unrelated protobuf
owner `com.lunarclient.apollo.title.v1.TitleType` is **not** allowlisted.

Original disassembly is retained in
`fabric-mod/build/deobfuscation/roundtrip-agent-enum-parity/original-javap.txt`.

## Execution boundary

The checker reads only the three exact JAR entries and corresponding rebuilt
class paths. It never puts the original JAR or rebuilt directory on an application
classpath. It reads their bytes without defining classes, then parses and checks
**all six classfiles before initializing any of them**.

The preflight checks the enum owner/superclass, public-final-enum flags, constant
and backing-array fields, method signatures/flags, and exact pure instruction
templates for constructors, both enum methods, and initializers. A compiler's
optional synthetic `$values()` helper is accepted only with the same array-building
template. Additional code, state, interfaces, references in executed instructions,
exception handlers, unsupported constant-pool forms, malformed/truncated input,
preview bytecode, or class versions unsupported by the current JVM are rejected.
Classfiles are limited to 128 KiB, constant pools to 2,048 entries, constants to
16, and individual method bytecode to 8 KiB. Original constant names/order must
also match the manually reviewed baseline above. This is a deliberately narrow
grammar, not a general bytecode safety analyzer.

If either side is rejected, the report has status
`blocked_unsafe_or_unreviewed`, `original_execution_enabled: false`, and no runtime
enum outcomes. Side-effecting initializer fixtures confirm that a rejection on
the rebuilt side also prevents execution of the original side.

Approved byte arrays are copied into two separate scoped classloaders. Their
parent is bootstrap (`null`) on JDK 8, or the platform loader on newer JDKs. Each
loader defines only the three allowlisted owners, delegates `java.*` to its
parent, and refuses other names. No client entrypoint, Fabric runtime, native/UI
code, account data, or network operation is invoked.

Readers are canonicalized with `toRealPath()`. Rebuilt entries cannot escape
their reader tree through symlinks/junctions. The original JAR cannot lie inside
the rebuilt reader tree or alias a rebuilt class. The report's existing parent
is canonicalized, output cannot overlap input reader paths, and **any existing
output is refused**, including symlinks/hard links. Reports use `CREATE_NEW` and
never overwrite originals, rebuilt classes, or previous reports. The output's
parent must already exist. The checker hashes the entire original JAR, all six
scoped classfiles, and a deterministic rebuilt-scope digest. It rechecks input
hashes after the comparison and reports changed inputs as an error.

## Compared behavior

Each enum checks isolated class identity/loaders; constants and order; every
constant's `name()`, `ordinal()`, and `toString()`; fresh defensive `values()`
arrays; and agreement between `getEnumConstants()` and `values()`.

`valueOf` tests every constant name from both sides, empty text, a missing name,
lowercase text, whitespace-padded text, and `null`. Invocation wrappers are
unwrapped; exception class and message are recorded separately. Bad names must
produce `java.lang.IllegalArgumentException`, while `null` must produce
`java.lang.NullPointerException`. These types are never collapsed into a generic
failure. Successful values are compared by name, ordinal, and string value.

The actual run exercised 23 `valueOf` inputs per side (7, 7, and 9 by owner), or
46 invocations per JVM run. All 18 grouped owner checks passed on each JVM.

## Exact primary commands

PowerShell commands below were run from the workspace root. The final reports
already exist; choose fresh `--output` filenames when reproducing them.

```powershell
$jdk8 = 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin'
$jdk25 = 'C:\Program Files\Eclipse Adoptium\jdk-25.0.4.7-hotspot\bin'
$a = 'fabric-mod/build/deobfuscation/roundtrip-agent-enum-parity'
New-Item -ItemType Directory -Force -Path "$a/checker-classes","$a/raw-classes" | Out-Null

& "$jdk8/javap.exe" -J-Xmx512m -classpath 'lunar-original.jar' -v -p -c -s `
  com.lunarclient.apollo.api.ApiRequestType `
  com.lunarclient.apollo.module.title.TitleType `
  com.lunarclient.apollo.client.mod.LunarClientModType |
  Out-File -Encoding utf8 "$a/original-javap.txt"

& "$jdk8/javac.exe" -J-Xmx512m -encoding UTF-8 -proc:none -sourcepath '' `
  -d "$a/checker-classes" 'fabric-mod/tools/deobfuscation/OriginalEnumParityChecks.java'

$sources = @(
  'decompiled/render-complete/raw/com/lunarclient/apollo/api/ApiRequestType.java',
  'decompiled/render-complete/raw/com/lunarclient/apollo/module/title/TitleType.java',
  'decompiled/render-complete/raw/com/lunarclient/apollo/client/mod/LunarClientModType.java'
)
& "$jdk8/javac.exe" -J-Xmx512m -encoding UTF-8 -proc:none -sourcepath '' -classpath '' `
  -d "$a/raw-classes" @sources

& "$jdk8/java.exe" -Xmx512m -cp "$a/checker-classes" OriginalEnumParityChecks `
  --self-test --output "$a/self-test-jdk8-final.json"
& "$jdk25/java.exe" -Xmx512m -cp "$a/checker-classes" OriginalEnumParityChecks `
  --self-test --output "$a/self-test-jdk25-final.json"

& "$jdk8/java.exe" -Xmx512m -cp "$a/checker-classes" OriginalEnumParityChecks `
  --original 'lunar-original.jar' --recompiled "$a/raw-classes" `
  --output "$a/actual-jdk8-final.json"
& "$jdk25/java.exe" -Xmx512m -cp "$a/checker-classes" OriginalEnumParityChecks `
  --original 'lunar-original.jar' --recompiled "$a/raw-classes" `
  --output "$a/actual-jdk25-final.json"
```

Both actual runs and both final self-tests exited **0**. JDK 8 was Temurin
`1.8.0_492-b09`; JDK 25 was Temurin `25.0.4+7-LTS`. Compiler/checker runs used a
512 MiB maximum Java heap. No Gradle, Git, dependencies, nested agents, or external
libraries were used. Source SHA-256 values were captured before and after the
independent raw compilation and were unchanged; see `raw-source-compilation.json`.

## Positive and negative checks actually run

Each final self-test passed **19 checks**. Synthetic sources are compiled with
the JDK compiler in memory, annotation processing disabled. Only these synthetic
fixtures and the three reviewed original owners are executed. Filesystem fixtures
remain under the agent's artifact directory.

The checks cover identical pure enums; bootstrap/platform parenting; reordered
constants; renamed constants and `valueOf`; unsafe original initializers; unsafe
rebuilt initializers blocking original execution; absence of the unsafe fixture's
system-property side effect; rejected `toString` overrides; rejected arbitrary
owners; truncated classfiles; entry/owner spoofing; unsupported class versions;
scoped JAR reading; scoped directory reading; output/reader overlap; input/reader
overlap; existing-output protection; hash sensitivity; and loader refusal of
nonallowlisted owners.

The newer compiler's synthetic fixture contains the `$values()` helper, verified
in `synthetic-jdk25-javap.txt`; the original/JDK 8 path uses the inline backing-array
initializer. Thus both accepted initializer forms were exercised.

Seven additional subprocess CLI checks passed. Their **complete exact argument
arrays, captured messages, expected exits, and observed exits** are recorded in
`cli-negative-checks.json`:

| CLI fixture | Actual exit | Actual result |
| --- | --- | --- |
| Reordered `ApiRequestType` | 1 | That owner mismatched; the other two passed |
| Side-effecting rebuilt initializer | 3 | Blocked before any original execution |
| Side-effecting original initializer | 3 | Blocked before any original execution |
| Report inside rebuilt reader tree | 2 | Refused before execution; report not created |
| Original JAR reused as output | 2 | Existing output refused; original preserved |
| Original path inside rebuilt reader tree | 2 | Input overlap refused |
| Missing CLI options | 2 | Usage error |

Exit codes are `0` scoped pass, `1` behavioral mismatch, `2` argument/path/input or
report I/O failure, `3` unsafe/unreviewed class blocked, `4` self-test assertion
failure, and `5` checker/runtime failure or inputs changed during checks. Argument
and early I/O failures print an explanation to stderr and do not write a report.
Runtime linkage/reflection failures after approval produce a scoped error report
when report writing remains possible. `--self-test` requires a JDK; without
`--output` it creates a fresh timestamped JSON in the agent artifact directory.

## Input identity and retained outputs

Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

JDK 8 rebuilt-scope SHA-256:
`92db0736b4d1f6278cf70c587e08d67f186cae2e874cb2c5f6412901438f0fa2`.
The digest is SHA-256 over allowlist order, appending each owner's UTF-8 name,
a zero byte, and its raw 32-byte class SHA-256. Per-class hashes are in each
actual report. Both actual reports confirm `inputs_unchanged_after_checks: true`.

Only these deliverable files were written outside the artifact directory:

- `fabric-mod/tools/deobfuscation/OriginalEnumParityChecks.java`
- `fabric-mod/docs/deobfuscation/roundtrip/enum-parity.md`

All generated material is beneath
`fabric-mod/build/deobfuscation/roundtrip-agent-enum-parity/`, including:

- `original-javap.txt`, `checker-classes/`, and independently built `raw-classes/`.
- `actual-jdk8-final.json` and `actual-jdk25-final.json` (authoritative final actual runs).
- `self-test-jdk8-final.json` and `self-test-jdk25-final.json` (19 checks each).
- `cli-negative-checks.json`, `cli-mismatch.json`, `cli-unsafe-original.json`, and
  `cli-unsafe-recompiled.json`.
- `raw-source-compilation.json` and per-self-test synthetic fixture directories.
- `synthetic-jdk25-javap.txt` and `final-validation.json` (final report parsing,
  fixture/CLI counts, original preservation, helper-form evidence, JVM versions,
  and checker-source hash).
- Earlier non-`final` reports from development, retained without overwriting.

No shared verifier, `SourceRecovery`, source candidate, manifest, Fabric runtime,
or original artifact was modified. Passing these tests says only that the listed
enum behavior matches for the reviewed owners and recorded inputs/JVMs.
