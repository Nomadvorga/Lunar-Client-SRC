# Narrow adapted runner v5

`Run-AdaptedRoundtripV5.ps1` is a new, independent coordinator. It uses the existing
`CompilationNamespaceView.java`, `RestoreCapturedFieldNames.java`,
`RestoreSyntheticMethodNames.java`, `PruneDeadFrameLocals.java`, and
`RecoveredClassVerifier.java` without editing them. It neither replaces the v4
runner nor changes the strict oracle. Owned evidence is under
`decompiled/roundtrip-candidates/adapted-runner-v5/`; all execution output is
restricted to a new child of `fabric-mod/build/adapted-runner-v5-evidence/`.

## Supported sequence

The only postcompile stages, in increasing order without repetition, are
`RestoreNamespace`, `RestoreCapturedFieldNames`, `RestoreSyntheticMethodNames`,
and `PruneDeadFrameLocals`. Stages may be omitted. A namespace restore requires
the paired namespace lookup view described below. No manifest field can supply a
script, main class, shell command, compiler argument, JVM option, alternate oracle,
or callback. Unknown properties and duplicate JSON keys fail closed.

Each stage pins its specification and a `source-derived-stage-v5` derivation.
The latter binds the stage name and specification SHA-256 to pinned compilation
sources, exact source anchors, and a review explanation. Source anchors must
actually occur in a pinned compilation source. This is an auditable source
derivation attestation, not an automatic proof that prose establishes semantic
equivalence. Exact bytecode identities and the unchanged final oracle remain
mandatory.

## Namespace forward view and inverse restoration

The optional `namespace_view` object contains `input_jar`, `config`, and
`visibility_flags`. The first two are SHA-256 file pins. The existing namespace
configuration must explicitly supply `schemaVersion`, `originalJarSha256`,
`aliases`, `visibility`, and `classEntries`. Aliases pin original internal name,
temporary internal name, and original class SHA-256. The lookup archive SHA-256
and complete explicit selected lookup scope are checked. Duplicate or overlapping
aliases, temporary-name collisions, malformed descriptors, unknown attributes,
stale outputs, and incomplete alias definitions are rejected by the unchanged
tool. Resources and classes outside the declared lookup scope are audited.

Forward construction invokes only the fixed `build-view` CLI, before source
compilation, into a fresh directory. The runner verifies the complete view JAR
class inventory and every transformed entry's input/output hashes and canonical
forward/inverse identity. Each visibility change additionally pins exact owner,
method name, descriptor, integer before flags, and integer after flags. The only
allowed flag delta is removal of `ACC_SYNTHETIC` from the declared public concrete
method in the lookup view. A view is compiler lookup data, never candidate output.

The compiler receives pinned ordinary dependencies followed by this generated
view JAR. Annotation processing, implicit compilation, debugging metadata, and
the ambient source/class paths are disabled. Every emitted candidate class,
including nested classes, must equal `expected_classes` as a complete set.

`RestoreNamespace` runs the fixed tool's candidate-directory `restore` operation.
It does not read original class bytes, apply visibility flags, or filter emitted
classes. All candidate hashes, input/output entry identities, flag preservation,
and canonical inverse/forward identities are checked. The runner then writes a
recorded converse configuration, applies it to the restored *candidate* classes,
and requires the unchanged strict verifier to match the complete pre-stage
candidate inventory. This separate candidate-only audit never consults a lookup
archive. The input candidate tree remains frozen and byte-for-byte preserved.

Namespace output uses deterministic ASM reserialization. Its inverse promise is
canonical identity plus strict structural identity, not raw class-file byte
identity. No original constant pool, code array, or frame payload is grafted into
candidate output.

## Captured-field restoration

The existing `captured-field-names-v1` TSV must pin every stage input class.
Each rule pins exact owner, source field name, destination field name, descriptor,
four-hex-digit access mask, and candidate class SHA-256. Only a final synthetic
instance field is eligible. Exact-owner Fieldrefs are patched; hierarchy guesses,
static mapped operations, destination declaration/Fieldref collisions, malformed
identities, incomplete pins, and unknown attributes are rejected.

The unchanged adapter patches bounded raw constant-pool/declaration identities.
Its audit requires every unrelated old constant-pool entry and every unrelated
post-pool byte to remain byte-identical, preserving code, frames, flags, order,
attributes, and literal strings. Independent normalized forward and inverse checks
must all pass. The runner checks each class hash and all raw identity flags, then
constructs and pins an explicit inverse TSV, runs the same adapter on candidate
output, and requires a complete strict match to the frozen stage input. An
inverse may retain appended unused pool entries; it is not claimed to recreate
the original raw constant-pool layout.

The pre-existing generic name inverse and frame-only preservation gates remain
active. The final command is always the unmodified `RecoveredClassVerifier` on
every emitted final candidate class. Acceptance requires all `MATCH`, complete
coverage, no differences, no unresolved or missing originals, no errors, and
`selected_scope_matches: true`. A failure publishes no success seal.

## Provenance and evidence boundaries

Manifests use `adapted-roundtrip-manifest-v5` and
`pipeline: source-derived-adapted`. The runner pins its own hash, the caller's
Java/Javac executables, one local JDK's release/runtime files and Windows DLL set,
all five fixed tool sources, four local ASM 9.8 JARs, sources, dependencies,
specifications, derivations, and comparison archive. Candidate classes never
appear on the tool execution class path. No target class is loaded or executed.
Pinned tools and compiler binaries are trusted inputs; hashes prove consistency,
not the authenticity of the supplied JDK.

Fresh compilation writes a `source-derived-compilation-receipt-v5`. A compiled
input can carry that receipt after exact source/dependency/command/class checks.
For namespace compilations the old view pin is checked, a fresh view is built,
and its JAR hash must match the recorded compiler view. Carried compiler evidence
is identified explicitly and does not become a fresh compiler invocation.

Successful run receipts say `ADAPTED_STRUCTURAL_MATCH`, with separate ordinary,
source-text-identity, and runtime-equivalence claims set false. `mode: carry`
accepts sealed successful v5 run receipts, rehashes their complete artifacts and
class inventories, and writes `CARRIED_ADAPTED_EVIDENCE` with zero commands.
Old formats, chained carried receipts, and failed receipts are not upgraded.

`Test-AdaptedRoundtripV5.ps1` uses only new synthetic sources. Its independent
fixture builder never defines or executes fixture classes. The fixtures include
a dependency-only public synthetic method, namespace aliases, an enclosing
instance capture, a destination collision field, a literal containing mapped
text, a lambda, and removable dead frame locals. Test setup, positive paths,
negative paths, initial failures, and continuation receipts are preserved.
The owned supplemental `Test-EnvelopeControls.ps1` checks duplicate JSON keys,
unknown execution modes, and an already existing empty output directory before
any compiler or adapter command can run.
The terminal `RESULT.md` records exact measured counts, failures, limits, durable
evidence locations, and protected-input status. This fixture runner proves zero
new recovered client classes and makes no whole-client equivalence claim.

To run a new fixture trial with PowerShell 7 and local JDK/ASM inputs:

```powershell
& fabric-mod/tools/deobfuscation/Test-AdaptedRoundtripV5.ps1
```

For a reviewed manifest, provide an unused output below the assigned build root:

```powershell
& fabric-mod/tools/deobfuscation/Run-AdaptedRoundtripV5.ps1 `
  -Manifest path/to/pinned-v5.manifest.json `
  -Output fabric-mod/build/adapted-runner-v5-evidence/new-id
```

## Completed measurements

The final runner SHA-256 is
`0d4b49b6a2be8ee2005c1a0d160e04bfa9ab94ada39605474b93cdd89ea081e4`.
The final main fixture script SHA-256 is
`21cef781f2e6d34a71176d61a9016a3b293c23f0524535216463baf4a4235eac`.

There are **27 fresh passing checks and zero carried checks**: 24 in the main
suite and three independent envelope controls. Fresh checks include testing the
compiled-input path and zero-command sealed evidence import; those paths label
their underlying compiler/proof evidence as carried. This does not turn imported
compiler output into a fresh compilation.

Both the fresh compile and compiled-input four-stage paths strictly matched the
complete two-class fixture inventory. The positive run changed one captured-field
declaration and one exact Fieldref identity, restored a lambda method identity,
and changed two frames. A lookup-only `Token.number()I` method changed from exact
flags `0x1001` to `0x0001` only in the namespace view. Its dependency class is not
counted as emitted source recovery.

The final negative oracle report retains both selected entries: the inner class
is `MATCH`; the host is `MISMATCH` with two `StackMapTable` differences. Other
controls reject source/oracle/spec/archive/class hash drift, namespace aliases
and captured-field destinations that collide, wrong capture owner/descriptor/
flags, unsupported operations, arbitrary command fields, bad stage ordering,
unpaired namespace restoration, incomplete class inventories, and stale outputs.

The first attempt compiled its two source units successfully but stopped at the
test driver's singleton inventory count. It completed no runner check. Its exact
initial script bytes were recovered from the one-line correction and verified
against the saved pre-run SHA-256; the historical source and failure are retained.
The second attempt passed all 24 main checks. The third invocation passed the
three envelope checks. No completed old suite or real-client pipeline was replayed.

`invocations.json` counts each actual child process once by its unique command
record: 103 processes, comprising five fixture-source compiler invocations, 15
fixed-tool compiler invocations, and 83 Java invocations. Among the latter are 22
strict-verifier calls. Thirteen child exits were nonzero: three are explicitly
allowed frame-preservation comparisons and ten are expected adapter/final-gate
rejections. The reused-output test's `commands` field observes its existing
receipt; it does not represent 15 new commands. This accounting correction is
explicit in `invocations.json`.

`evidence/trials.zip` preserves 1,454 files, including all 865 generated class-file
occurrences from successful and unsuccessful trials, in non-loose form. These
occurrences include helper/tool and inverse-audit classes and are not recovery
counts. Every archive member was rehashed. Readable selected reports and exact
specifications are under `selected-evidence/`. Archive paths preserve original
build-path provenance and do not pretend the commands ran at relocated paths.

All eight protected baseline files, including the main JAR, oracle, old runner,
old test, and four adapter sources, remain unchanged. New ordinary client MATCH
entries: **zero**. New adapted client MATCH entries: **zero**. The terminal
`inventory.json` enumerates every durable owned file, including this document and
the two new tools, except itself; its checksum is given in the final handoff to
avoid a circular checksum dependency.
