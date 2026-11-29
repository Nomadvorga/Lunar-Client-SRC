# Verified source bundle v4

This workstream materializes a hash-pinned source selection from existing sealed
first/second/third-cycle evidence. It does not compile sources, invoke the
original-class oracle again, execute the client, use Gradle or access the network.
It does not change the 139 ordinary / 7 adapted baseline or claim a whole-client
build. Every original main-JAR class outside the exact selected identities remains
outside this source bundle's proven scope; the rest of the client is incomplete.

The executable entry point is
`fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1`. Its durable
selection, synthetic tests, source alternatives and receipts are in
`decompiled/roundtrip-candidates/verified-source-bundle-v4/`.

## Why a narrow adapter

`SourceRecovery.java` was read before implementation. Its
`source-recovery-v1` manifest records each compilation unit once with exact source
hashes. That unit-based ownership convention is preserved: many nested/anonymous
classes can point to one Java file, which is copied once. Its broad parser-only
tree selection and replace-owned-output behavior are unsuitable here: the v4
adapter instead consumes the existing `original-roundtrip-result-v1` compiler
input records and `resolved-class-structure-v1` strict result arrays, uses no Java
compiler/parser invocation, and always refuses an existing output directory.

Historical compiler arguments generally include `-g:none`, so generated classes
often have no `SourceFile`. Ownership therefore requires all of these facts:

1. Exact source path and SHA in a saved successful compiler input record.
2. A lexically read, explicit package and top-level type declaration in those
   exact source bytes. Comments and literals are removed before reading structure;
   Unicode-escaped structure is refused rather than interpreted speculatively.
3. Exact generated `this_class` identity and hash from the corresponding strict
   result. A member/anonymous class must be in that declared owner's `$` namespace.
4. Exactly one matching declared owner among that report's source inputs.
   `SourceFile`, when present, must also agree with the source filename.

No binding is inferred by changing an obfuscated package prefix. A same-named file
elsewhere is not evidence. Each class row records its owner, original source path,
source SHA, candidate-class hash, compiler report SHA and strict report SHA.

## Selection and pipeline disclosure

`selection.json` is authoritative; `source-alternatives.json` retains observed
ordinary alternatives. Every selected source has an explicit SHA choice. Multiple
observations never overwrite one another. Different source hashes without an
explicit selected SHA fail before any generated output exists. The selector
prefers a completely passing batch, then ordinal source path; that policy is only
used to author an explicit choice, never by the materializer as an implicit
conflict resolver.

Ordinary rows require a successful ordinary compilation record, no classfile
rewriting, no transformations, and identical candidate/strict-output hashes.
Individual MATCH entries in otherwise failing batches are distinguished from a
fully passing batch. Source ownership is also checked for nonmatching emitted
siblings so a selected unit cannot quietly introduce such sibling classes.

Adapted rows are separate and explicitly deny plain-javac and original-source-text
identity claims. Each transformation records exact input/output class hashes,
authored tool and spec hashes, and JSON-pointer checks into the historical proof.
Those chains must connect the recorded source compilation output to the final
strict MATCH hash. The seven-class scope consists of:

- Five F3 helpers: candidate-only dead-frame-local pruning, uniform-compact-v1.
  The executed historical strict report is carried forward through the resumed
  byte-identical input/output proof; no new oracle result is asserted.
- FPS owner: audited compile-only dependency type view, inverse class type
  restoration, explicit synthetic method-name restoration, then frame pruning.
- Configuration manager: explicit four-name synthetic restoration, then frame
  pruning.

FPS source is copied under a **raw compiler namespace** source directory. Its
compiler-only dependency aliases remain visible in the actual historical source;
the final namespace is a separate class identity in the manifest. The adapter
never creates a fake "original namespace" Java file. The compile view derived
from the original JAR is external provenance only and is not copied.

The original JAR remains an external dependency, identified only by its path and
SHA-256 (`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`).
No original class or generated `.class` file is copied. Copied third-party JARs
are explicitly selected dependencies with exact hashes, not replacements for
missing recovered client sources. The separate WebOSR archive and historical 92
metadata-restored Apollo proofs are not added to the selected main-JAR scope.

## Reproducible materialization

From the repository root, with PowerShell 7+, use a destination that has never
existed. The command only verifies hashes/proofs and copies the selected inputs:

```powershell
pwsh -NoProfile -File fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1 `
  -RepoRoot . `
  -Selection decompiled/roundtrip-candidates/verified-source-bundle-v4/selection.json `
  -Output fabric-mod/build/verified-source-bundle-v4-reproduction-UNIQUE
```

The final component is a caller-chosen fresh name. Reusing any existing directory,
including an empty directory or the actual frozen destination, is rejected.
`Freeze-Bundle.ps1` reserves
`fabric-mod/build/verified-source-bundle-v4-freeze-01` for the one actual freeze;
`freeze-result.json` is the completion receipt and records the actual source-unit
count, selection SHA and inner output-inventory SHA. That completed freeze must
not be repeated after a server restart.
Output paths outside `fabric-mod/build/`, traversal, rooted paths, reserved device
names, symlinks/reparse points, and case-insensitive destination collisions are
rejected. Inputs, tools, reports and selected class hashes are verified before
the first output write. Copies use create-new semantics and are read back; all
protected input hashes are checked again afterward. On a failure after writing,
retain the partial directory for inspection and choose a different fresh
destination after correcting the cause; the adapter neither cleans nor reuses it.

The resulting bundle contains:

- `sources/ordinary/` and `sources/adapted/`: only selected compilation units,
  with raw/final namespace distinction maintained.
- `inputs/`: exact authored tools, third-party dependencies, specs, historical
  arguments, commands and strict/provenance reports at hash-pinned paths.
- `selection.json`: class-to-source-to-proof mapping and transformation chains.
- `receipt.json`: counts, no-execution declarations and before/after protected
  input hashes, without wall-clock or destination-dependent content.
- `inventory.json`: every generated file and SHA except that inventory itself.

`historical-commands.json` retains actual command arrays, toolchain versions and
compiler argument-file hashes. These commands are evidence and are **not executed
by materialization**. Their machine-specific paths must be mapped to bundle paths
through `selection.json.files[].destination`; original JAR and toolchain paths
remain caller-provided external dependencies. An argument file from a partially
passing historical batch may mention unselected inputs, which are intentionally
not included. It is not presented as a newly tested standalone build command.
The reproducibility claim here is exact source-bundle materialization, not a new
class compilation or runtime-equivalence measurement.

The historic stages used actual JDK 8 for the selected Apollo scopes, JDK 17
for the selected obfuscated-source compilations, JDK 21 for synthetic-name
restoration, and JDK 25 for the final frame-local work. These versions are not
interchangeability claims; the exact saved command and launcher evidence controls.

## Tests, receipts and seal

`Test-MaterializeVerifiedSources.ps1` builds small synthetic metadata fixtures
only under a fresh `fabric-mod/build/verified-source-bundle-v4-tests-*` directory.
No fixture is reported as original-client correctness evidence. The durable
`tests-result.json` records the completed run and prevents accidental repetition.
It covers source deduplication across nested classes, differing-source conflict,
explicit SHA selection, changed source/proof hashes, input/output traversal,
reused and empty destinations, case collisions, junctions, adapted disclosure,
guessed ownership, unselected source copies, class bytes and original-JAR copies.

`protected-inputs-before.json`, the actual bundle receipt and the final protection
check preserve input identities. The final inventory covers authored scripts,
documentation, selection and durable evidence plus the frozen bundle's files;
it excludes only itself. The inventory SHA reported to the coordinator is the
terminal seal. After that seal no owned artifact should be changed without a new
version and new tests/receipts. Git, commit and push are the coordinator's work.

`Audit-FrozenBundle.ps1` independently reads the completed file inventory, verifies
all 139 + 7 class identities and source-unit copies, and compares any intersecting
class entries in copied third-party dependency JARs to the external original JAR
by stream SHA. It extracts or copies no original entry. Its durable
`frozen-audit.json` must report zero copied original class bytes.
