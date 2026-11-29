# Verified source bundle v5

Workstream 12 freezes only the stable fourth-cycle union: 155 ordinary identities
from cumulative-ledger SHA-256
`61d4e1bae84da2e3a9a6bdc3a77b170e5753ad4f95047b3dcb4050ac091ab38b`
and 23 non-overlapping adapted identities from adapted-class-index SHA-256
`b04b19bb60d22e1b45325504ce42b5d812cd0a8e35f46016b59babc42ef67300`.
Concurrent fifth-cycle additions are intentionally excluded. The old v4 selection
is reused as authentic evidence, not relabeled as a new compilation.

The owned candidate directory is
`decompiled/roundtrip-candidates/verified-source-bundle-v5/`.
Its durable `payload/` contains actual hash-verified Java compilation units,
authored transformation tools/specs, genuine third-party dependencies with
historical provenance, unchanged compiler/strict reports, and commands. Sources
are deduplicated by selected unit; class-to-owner bindings include exact input
path and SHA, lexical package/top-level declaration, generated `this_class`, and
`SourceFile` when present. Conflicting owner source bytes are rejected.

`MaterializeVerifiedSources.ps1` remains unchanged. The narrow new v5 helper
imports its safe-path, exact-hash, duplicate-JSON-key, lexical-owner and class
metadata utilities. It consumes authentic reports in their real shapes. The
event enum uses `02-adapted-eventbus-inputs.json`'s absolute-path `sources` array,
the genuine javac exit-4 receipt, and the exact emitted class chain. It does not
invent a successful compiler report or carry a fake historical schema.

Every adapted class lists all postbuild stages, including byte-identical stages:
the previous seven chains; five HUD frame-pruned helpers; three Coordinates
renderer/nested classes through inverse types, synthetic methods, frame locals
and captured fields; four configuration rows through inverse types, method names
and frame locals; two render contracts through inverse types and method names;
one debugging event bus through frame locals; and one nested event enum through
inverse types and frame locals. Compiler namespace-view build evidence, exact
tool/config identities and the external view-JAR hash are explicit. A rejected
render frame pass is retained as failure evidence, never inserted as a successful
stage. The duplicate Coordinates/captured-field observation counts once.

Some selected compilation units also declare an unproven owner or sibling. The
dispatcher did not compile completely. Configuration's complete final scope has
four MATCH, two MISMATCH and one UNRESOLVED. Event enum's complete scope includes
one unsupported-record UNRESOLVED. Source-unit presence is not recovery of those
additional identities. Full reports and `selected-failures.json` retain these
observations; unsupported metadata is not stripped or relabeled.

No compiler, oracle, Gradle, target class loading/execution or historical fixture
replay occurs. All generated class stages are external hash-pinned historical
evidence checked at freeze and audit, not payload binaries. The original JAR,
compiler lookup views and installed JDKs remain external. The independent audit
scans preserved dependency class streams against every original class hash,
including renamed-entry copies. It never extracts/copies original classes.

From the repository root, PowerShell 7+:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Prepare-VerifiedSelectionV5.ps1 -RepoRoot .
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Test-VerifiedBundleV5.ps1 -RepoRoot .
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Capture-HistoricalDetailsV5.ps1 -RepoRoot .
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Refresh-PreparedSelectionV5.ps1 -RepoRoot . -Reason "Pin completed owned support records before freeze"
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Test-SupplementalV5.ps1 -RepoRoot .
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Freeze-VerifiedBundleV5.ps1 -RepoRoot .
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Audit-VerifiedBundleV5.ps1 -RepoRoot .
pwsh -NoProfile -File decompiled/roundtrip-candidates/verified-source-bundle-v5/Seal-VerifiedBundleV5.ps1 -RepoRoot .
```

These are completion steps, not instructions to replay a sealed run. Existing
selection, test receipt, payload and audit receipt are refused. After completion,
use only the helper's `-ValidateOnly` with a never-existing destination under
`fabric-mod/build/verified-source-bundle-v5-UNIQUE` to inspect the selection without
writing a second real freeze. Materialization accepts only that owned build
prefix or the exact durable owned payload path; rooted/traversal/device paths,
links, output reuse, case collisions, source/proof drift, missing/no-op stages,
original/lookup JARs and loose/disguised class files fail closed.

Historical commands contain machine-specific absolute paths. Map recorded paths
through `selection.json.files[].destination`; the original JAR, generated class
stages, namespace-view JARs and JDKs remain external requirements. A saved argument
file can mention unselected Java files from a partially passing batch. This is
reproducibility of the exact source-bundle materialization against retained
historical evidence, not a tested portable compilation command or whole-client
build/runtime-equivalence proof. No new MATCH identities are claimed by this
packaging work. See RESULT.md and frozen-audit.json for actual measured counts,
limits, protected-input status and terminal inventory.

The actual selection contains 128 Java units and 46 explicit per-class adapted
stages; 12 stages are byte-identical and still retained. The initial 25 controls
passed once. A new supplemental control specifically removes a byte-identical
stage to verify rejection. Later preparation changes affect owned support only;
the tested validator, source/class selection and historical proof references are
unchanged. The exact initially tested selection is preserved under validation/.
No historical fixture suite or compiler/oracle run is replayed.

All 44 retained complete strict report files have their 63 non-MATCH observation
rows indexed in all-preserved-failures.json; this includes intermediate stages and
duplicated historical copies, not unique failure identities. The exact event
argument-file snapshot is preserved and all 18 decoded options match the authentic
compiler-input record. That record pins option values; its argument-file byte hash
is measured now, not falsely attributed to the historical compilation.
