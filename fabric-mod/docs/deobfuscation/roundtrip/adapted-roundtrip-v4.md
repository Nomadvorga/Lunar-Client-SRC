# Bounded adapted roundtrip v4

This is an offline coordinator for the existing candidate-only adapters. Every
manifest and receipt uses `pipeline: "source-derived-adapted"`. Successful fresh
receipts say `ADAPTED_STRUCTURAL_MATCH`; they never become ordinary roundtrip,
ledger entries, byte identity, source identity, or runtime-equivalence claims.

The owned scripts are `fabric-mod/tools/deobfuscation/Run-AdaptedRoundtrip.ps1`
and `Test-AdaptedRoundtrip.ps1`. Durable fixture inputs, schemas, measurements,
protected hashes and the final inventory live under
`decompiled/roundtrip-candidates/adapted-roundtrip-v4/`. All execution output is
restricted to a **new**, initially empty child of
`fabric-mod/build/deobfuscation/roundtrip-agent-adapted-roundtrip-v4/`.

## Deliberate supported subset

The ordered whitelist is `RestoreSyntheticMethodNames`, then
`PruneDeadFrameLocals`; either may be omitted, neither may repeat. Both existing
Java CLIs are compiled unchanged, with the unchanged `RecoveredClassVerifier`.
The final comparison is always the latter's existing CLI, against **every**
emitted candidate class. No selected-class filtering is implemented.

`CompilationNamespaceView`, especially original-reading `build-view`, is rejected.
Namespace construction/restoration and `OriginalSourceCompiler` lookup exclusions
are outside this small version. Source compilation uses the existing `javac`
command with fixed flags. This does not introduce another compiler. A candidate
requiring namespace preparation must wait for a separately reviewed extension;
supplying a command/script/extra manifest property cannot enable it.

No original JAR is passed to compilation or either adapter. The runner hashes
the original for provenance and passes it only to the final verifier. Adapter
output comes solely from candidate classes and pinned explicit specifications.
Candidate classes are never on the Java tool execution classpath. Annotation
processing and implicit compilation are disabled. Nothing loads or executes the
client. The fixture JAR named `fixture-original.jar` contains only fixture-derived
bytes and is not a real-client proof.

## Explicit manifest and compilation receipt

`specs/manifest.schema.json` is the declarative envelope; the script also enforces
path, inventory, sequencing, and current-content rules. Unknown fields and
duplicate JSON keys are rejected. Hashes are lowercase SHA-256.

A `mode: "run"` manifest pins the runner hash, caller-selected `java`/`javac`,
JDK `release`, `lib/modules`, `lib/jvm.cfg`, and every DLL below the Windows JDK
`bin` directory. It pins all three fixed Java tool sources, all four local ASM
9.8 JARs (core/tree/commons/analysis), every source, every compile dependency,
each adapter TSV, and the comparison original JAR. The compiler and Java must
come from one JDK. On this Windows measurement the runtime library set is checked
in full; non-Windows runtime pin enumeration is narrower and is unmeasured.

All pins are `{ "path": "...", "sha256": "64 lowercase hex digits" }`. Paths may
be absolute or workspace-relative. `tool_sources` must identify exactly the three
existing shared tool sources. The caller's `-Java`/`-Javac` parameters, defaulting
to PATH resolution, select executables independently of the manifest. The
manifest cannot choose shell commands, Java main classes, JVM options, compiler
flags, PowerShell files, or callbacks. Java option injection environment variables
are cleared in child processes. Reparse paths are rejected.

`sources`, `compile_dependencies`, `release`, `expected_classes`, and `stages` are
mandatory, including an explicit empty dependency list. `expected_classes` must
name the full emitted set, including nested classes. Compilation uses
`-proc:none -implicit:none -g:none -encoding UTF-8 --release N`, an empty
sourcepath, the pinned compile JARs or an empty classpath, and the exact source
list. The original JAR cannot be a compile/tool dependency.

`input: { "kind": "compile" }` invokes that command once. Alternatively,
`input: { "kind": "compiled", "receipt": PIN }` copies an already compiled,
fully inventoried directory without invoking its compiler again. Its receipt is
`source-derived-compilation-receipt-v4`, with `pipeline`, `status: "COMPILED"`,
`compiler`, `sources`, `dependencies`, `release`, `classes_root`, `classes`, and
`command: { "executable": PIN, "argv": [...], "exit": 0 }`. Each class row has
`entry` and `sha256`; no other files are allowed in the class directory. The
recorded command must exactly match the fixed compiler command. For this import,
`empty-sourcepath` and `empty-classpath` in that command are siblings of
`classes_root`. The runner records `compilation.carried_evidence: true`.

Pins establish consistency, not authenticity: supplied toolchain binaries,
dependencies, source declarations and prior receipts are trusted review inputs.
A compiled receipt is a carried attestation, not fresh independent evidence that
its historical compiler command ran. Recorded absolute paths are deliberately
not silently relocated. The saved fixture manifests are concrete pinned examples
for the measured workspace, not portable manifests with placeholder hashes.

## Stage gates and receipts

Each process gets an argument array through `ProcessStartInfo`, a timeout, separate
stdout/stderr files, a checked exit code, and a JSON command record. That record
includes executable SHA, actual argv, log hashes and preserved input hashes before
and after. The enclosing receipt hashes the command records and every other
generated artifact. It explicitly inventories **all** generated `.class` files,
including compiler helpers and inverse-audit classes. Failed allocated runs also
retain a failed receipt and their full generated-class inventory.

* Names: the existing TSV must pin every input class. The tool's all-class audit
  must show candidate-only inverse serialization equality and exact input/output
  hashes. The coordinator then creates a recorded inverse TSV, runs the same
  existing CLI in reverse, and requires an unchanged strict comparison to the
  pre-stage candidate. Only the pinned explicit synthetic name mapping is allowed.
* Frames: the pinned TSV must cover every stage input. Each existing tool report
  must certify idempotence and byte preservation outside `StackMapTable` and its
  enclosing lengths. A separate unchanged verifier comparison must have complete
  coverage, no unresolved/missing/errors, and differences only at facts ending
  `/StackMapTable`. Unchanged name-stage code is not relaxed to make frames pass.
* Final: the existing verifier must report every final class as `MATCH`, zero
  mismatches, missing originals, unresolved entries or errors, and
  `selected_scope_matches: true`. There is no fallback oracle or patched verifier.

All stage input trees, generated tool classes and completed stage trees are
frozen: hashes and full file sets are rechecked around subsequent commands.
Unexpected classes, additional files, changed sources/specifications/tools,
failed commands and stale/reused output stop the pipeline. A failed gate cannot
publish a success seal. Each successful output has `receipt.json` and `seal.json`;
the receipt inventories all output files except those two, and the seal pins the
receipt. Their own enclosing pins cover the two-file self-reference boundary.

## Carrying immutable evidence

A `mode: "carry"` manifest contains only the common identity/runner fields and
pins for `receipt.json` and its sibling `seal.json`. It accepts successful **fresh
v4** adapted receipts, validates the seal, rehashes every recorded artifact,
verifies exact class inventories and every protected input at its current path,
and freezes the entire source evidence tree before writing a new output.

The result says `CARRIED_ADAPTED_EVIDENCE`, `carried_evidence: true`, and
`evidence_not_reexecuted: true`, with **zero** tool commands. Prior failures,
changed artifact bytes and incomplete inventories fail closed. Chained carried
receipts and arbitrary legacy/v3 formats are not silently upgraded. In particular,
none of the old seven real v3 transformations or oracle calls were rerun or
imported as fresh proof. No fresh real-v4 candidate was supplied to this runner;
real pipeline trials are **zero**, awaiting a pinned candidate from the coordinator.

## Measurements and reproduction

PowerShell 7 and a local JDK are required. Dependencies are read locally; the
default ASM-analysis path is a cache **read**, not a Gradle invocation. To create a
new fixture run:

```powershell
& fabric-mod/tools/deobfuscation/Test-AdaptedRoundtrip.ps1
```

For a reviewed pinned manifest, allocate a new output path:

```powershell
& fabric-mod/tools/deobfuscation/Run-AdaptedRoundtrip.ps1 `
  -Manifest path/to/pinned.manifest.json `
  -Output fabric-mod/build/deobfuscation/roundtrip-agent-adapted-roundtrip-v4/new-id
```

The saved session compiled `PureFixture.java` **once**. It emitted the primary and
nested class, used an actual synthetic lambda-name change and an actual dead
frame-local change, and never executed either class. The first measurement passed
ten checks, then exposed an array-enumeration defect in receipt import. The error
and original `FAILED` aggregate are retained. The corrected import explicitly
enumerates file rows; subsequent input freezing also checks additions to trees.

The continuation reused the first compiler receipt and all ten completed checks;
each inherited check is marked `carried_evidence: true`. Four new checks passed:
current-runner fixture proof, zero-command immutable import, rejection of a prior
failed receipt, and rejection of changed class bytes in a disposable evidence
replica. There are **14 recorded passing checks**, comprising **10 carried and
4 newly measured**, not fourteen fresh checks of the final runner. The initial
negative checks cover strict mismatch, source SHA drift, reused output,
unauthorized/unsupported/unordered stages, arbitrary command fields, suppressed
nested-class inventory and stale adapter input with no later stage execution.

Saved evidence preserves actual report/log/spec bytes and SHA inventories of
every generated class. Active build paths remain in historical receipts;
archiving does not claim they were executed at archive paths. Shared-tool hashes
were checked before/after the completed continuation. The final comparison to the
first baseline also observed drift in the unrelated shared
`MaterializeVerifiedSources.ps1`; its before/current hashes are reported in
`evidence/protected-hashes.json`. It was not edited or restored by this agent.
The protected-file report distinguishes this wider workspace drift from the
unchanged three proof CLI sources. Ordinary roundtrip, ledger and oracle files
were not edited by this agent. Git, network, Gradle, client execution and nested
agents were not used.

The handoff `SEAL.json` records the evidence boundary and measurements.
`SHA256SUMS.json` is written last and covers every authored durable file, including
the seal, the two scripts, this document and the measured build tree, excluding
only itself. The seal does
not hash that final inventory, avoiding a circular hash dependency. No further
measurements or edits follow final inventory verification; commit and push belong
to the coordinator.
