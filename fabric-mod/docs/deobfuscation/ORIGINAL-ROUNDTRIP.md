# Original source round trips

This workflow recompiles explicit original-name source candidates and passes
every generated class, including nested and synthetic classes, to the existing
`RecoveredClassVerifier`. It keeps the original JAR, raw/readable decompiler
output and reviewed syntax-repair overlay unchanged. It does not build the
Fabric port, load client classes or infer whole-client behavior.

## Inputs and scope

Batch manifests live in `tools/deobfuscation/roundtrip-batches/`. Paths inside
manifests are relative to the repository root, except `sources`, which are
relative to `sourceRoot`:

```json
{
  "schema": "original-roundtrip-batch-v1",
  "id": "example",
  "release": 8,
  "sourceRoot": "decompiled/roundtrip-candidates/example/sources",
  "sources": ["com/example/OriginalName.java"],
  "classpath": ["lunar-original.jar"]
}
```

Candidate folders contain separate source copies and recovery evidence. A
candidate is an experiment until its result is checked. Its presence does not
make it an approved `SourceRecovery` overlay or a completed module review. Keep
the previous raw source hash, selected candidate hash, original bytecode
references, commands and unresolved boundaries with each batch. Use real local
dependency JARs; do not create stubs to make a compilation pass.

The manifest must select 1–512 explicit Java files. The original JAR must be
explicitly present on the classpath. Annotation processing and implicit source
compilation are disabled, and an empty sourcepath prevents accidental selection
of other recovered files. The compiler runs with a bounded heap. Its generated
classes are compared as-is; this runner never rewrites bytecode or removes
metadata to obtain a match.

## Run

Run from `fabric-mod/` with a full JDK 17+ to launch the checker. The original
target release and the compiler implementation are separate choices. For the
Java 8 enum batches, use the actual JDK 8 compiler identified in
`CLASS-EQUIVALENCE.md`; a newer compiler targeting release 8 may generate
different enum helpers.

```powershell
$jdk21 = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin'
$jdk8 = 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin'
$jdk17 = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin'

& "$jdk21/java.exe" -Xmx768m tools/deobfuscation/OriginalRoundtrip.java `
  --workspace-root .. `
  --manifest tools/deobfuscation/roundtrip-batches/apollo-public.json `
  --output build/deobfuscation/original-roundtrip/apollo-first-run `
  --javac "$jdk8/javac.exe"

# All currently registered batches; each invocation creates a fresh run directory.
./tools/deobfuscation/Run-OriginalRoundtrip.ps1 `
  -Java "$jdk21/java.exe" -Javac "$jdk21/javac.exe" `
  -Javac8 "$jdk8/javac.exe" -Javac17 "$jdk17/javac.exe"

# Or select specific batches.
./tools/deobfuscation/Run-OriginalRoundtrip.ps1 `
  -Java "$jdk21/java.exe" -Javac "$jdk21/javac.exe" `
  -Javac8 "$jdk8/javac.exe" -Javac17 "$jdk17/javac.exe" `
  -Batch apollo-public,lifecycle
```

Installation paths above describe this workspace. On another machine provide
the corresponding installed JDK executables. Dependencies referenced by a
manifest must exist; caches and downloaded smoke-test libraries are not all
included in the source backup. Restore them using their existing project tools.

The original JAR contains multiple classfile target versions. `-Javac8` and
`-Javac17` override the fallback `-Javac` for manifests targeting those releases;
the Java launcher remains JDK 17+ for the tools. A different compiler can produce
different strict results even at the same target release. The result records
the compiler actually used, and does not assume a historical compiler version
from the target version alone.

The single-batch output must be a new or empty directory under
`fabric-mod/build/`. Reusing a populated output is refused so stale classes or
old success reports cannot contaminate a run. The runner rejects path traversal,
symbolic links, output/input overlap and duplicate JSON keys. It never clears an
existing directory.

## Original class/package collisions

Some original binary names are both a class name and the package prefix of
other classes. Ordinary Java source compilation can reject these packages even
though the original JAR contains both entries. A manifest may explicitly add:

```json
"hiddenClasspathClasses": ["exact.original.ClassWhoseNameIsAlsoAPackage"]
```

Every entry must exist in the untouched original JAR. Derive exclusions from
actual compiler diagnostics and original entry names, and record the reason in
the batch evidence. The optional `OriginalSourceCompiler.java` worker excludes
only those names from compiler `CLASS_PATH` lookup. It runs the selected JDK's
own compiler, disables annotation processing and implicit source selection, and
logs requested and observed exclusions. It leaves every returned dependency
byte, original JAR and generated classfile unchanged. Sources or dependencies
may still fail if they actually need an excluded class. This is an explicit
compilation environment experiment; it does not establish that the complete
client can be built under the same exclusions.

The worker is compiled to release 8 and launched with `java` beside the selected
`javac`, so compilation uses the requested compiler implementation. Exclusions
never bypass the separate strict comparison. The result records the list,
worker source hash and selected launcher hash. With no exclusions the direct
`javac` path is used.

## Read the result

`report.json` records source/dependency/original/verifier hashes, the compiler
version and launcher hash, exact subprocess commands and generated class names.
`compiler.args` and `compile.log` retain compilation inputs and diagnostics.
`class-equivalence.json` is the unchanged strict verifier's complete report.
Input hashes are checked again after compilation/comparison to reject results
from files edited during the run. A launcher hash and version are useful
provenance, but do not hash an entire compiler installation.

| Status | Meaning |
| --- | --- |
| `STRUCTURAL_MATCH` | The nonempty generated class scope passed the strict verifier. |
| `COMPILE_FAILED` | Compilation failed; generated partial classes are not certified. |
| `VERIFICATION_FAILED` | Compilation succeeded, but verification failed, was unresolved or selected no classes. |
| `INPUT_CHANGED` | A recorded input changed during the run; discard its claim of equivalence. |
| `TOOL_ERROR` | A tool, timeout, compiler-identification or I/O failure prevented a result. |

Exit code 0 means a nonempty selected structural match, 1 means a recorded
unsuccessful batch, and 2 means invocation/preflight failure. The PowerShell
runner continues across unsuccessful batches, produces `summary.json` and exits
1 if any selected batch fails. Its unique matched-class count deduplicates exact
original entry names across **fully successful** batches; it is not a percentage
of module semantics. Individual matches in a failing batch remain visible in
that batch's strict report and in the optional evidence ledger below.

A structural match is governed by `resolved-class-structure-v1`, including its
documented ignored debug information and unsupported features. It is not raw
class-byte equality, original source-text recovery, whole-client recompilation,
JVM type verification, resource/native equivalence or runtime proof. Original-only
classes remain explicitly outside the checked scope. No module coverage flag is
changed automatically. See `CLASS-EQUIVALENCE.md` for the comparator policy.

## Compare checkpoints without counting the same class twice

From `fabric-mod`, create a ledger for a completed run:

```powershell
./tools/deobfuscation/New-OriginalRoundtripLedger.ps1 `
  -RunDirectory build/deobfuscation/original-roundtrip/<run-id> `
  -OutputFile build/deobfuscation/checkpoint-ledger.json
```

The ledger verifies the current original JAR and oracle identities, every recorded
input hash, every selected generated class hash, original class hashes directly
from the archive, and agreement between summary and class comparison counts.
It preserves separate totals for complete passing batches and individual classes
that match inside a failing batch. Exact entry names are deduplicated; conflicting
results from different source candidates remain explicit. Partial output from a
failed compilation is not counted. This is an evidence aggregation check, not an
independent implementation of the strict oracle or a signed report authenticator.

For a subsequent run, add `-BaselineLedger <previous-ledger.json>`. Newly matched
entries, failing rechecks and previously matched entries outside the new selection
are reported separately. A smaller batch selection cannot be described as new
recovery progress. The ledger intentionally rejects inputs edited since the run;
retain immutable candidates or create it before further edits. Output must be a
new file below `fabric-mod/build`.

`Test-OriginalRoundtripLedger.ps1 -RunDirectory <completed-run>` checks aggregation
and evidence guards using isolated copies below `build`. It never modifies the
original archive, actual candidate sources or completed run.

## Preserve a completed run

Full generated output remains under ignored `build/` directories. After running
the batch, UI and narrow enum checks, preserve a durable evidence snapshot with:

```powershell
./tools/deobfuscation/Save-OriginalRoundtripEvidence.ps1 `
  -RunDirectory build/deobfuscation/original-roundtrip/<run-id> `
  -OutputDirectory docs/deobfuscation/roundtrip/evidence/<new-snapshot-id>
```

Add `-LedgerFile <current-ledger.json>` and optionally
`-BaselineLedgerFile <previous-ledger.json>` to preserve the checked comparison
with the snapshot. The exporter checks their run-summary and baseline hashes.

This copies actual reports and compiler diagnostics without rerunning tests.
Only the strict report's archive-wide `original_only` name list is omitted;
its count and every selected class result/hash/difference are retained. An index
records source-report hashes, saved-report hashes and current tool-source hashes.
UI and enum reports keep their original, explicitly limited scopes. Existing
snapshots are never overwritten. All referenced proof reports must already exist.

## Checks

```powershell
& "$jdk21/java.exe" -Xmx768m tools/deobfuscation/OriginalRoundtrip.java `
  --self-test --workspace-root ..
```

The self-test builds its own small fixture JAR and covers a matching recompilation,
an altered constant, a compilation failure, an empty generated scope, an owner
missing from the original, stale-output protection, path traversal, output
overlap, duplicate JSON keys and invalid JSON integer syntax. Three additional
checks demonstrate a real class/package collision, a strict match after an
explicit compiler lookup exclusion, and rejection of a nonexistent excluded
class: 13 checks in total. It does not execute the original client. The fixture
directory is retained under
`build/deobfuscation/roundtrip-self-test-*/` for inspection.
