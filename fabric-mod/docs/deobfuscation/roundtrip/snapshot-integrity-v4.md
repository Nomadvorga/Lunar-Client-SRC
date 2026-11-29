# Saved snapshot integrity

`Verify-RecoverySnapshot.ps1` checks a saved checkpoint without rebuilding sources
or repeating the structural oracle. It verifies every artifact SHA-256 recorded
by the primary and explicitly selected supplemental indices, rejects unindexed
files and missing files, and checks the indices again before writing a receipt.

With `-RequireTracked`, every saved file and index must also have exactly the same
bytes in the current Git index. This detects ignored proof files and Git text
conversion. It checks the index rather than asserting that a push has occurred.
The coordinator separately verifies each pushed commit against the remote HEAD.

```powershell
& .\fabric-mod\tools\deobfuscation\Verify-RecoverySnapshot.ps1 `
  -SnapshotDirectory .\fabric-mod\docs\deobfuscation\roundtrip\evidence\2026-11-29-third-cycle `
  -AdditionalIndex @('supplement-index.json', 'ledger-copy-index.json') `
  -RequireTracked `
  -OutputFile "$PWD\fabric-mod\build\deobfuscation\snapshot-integrity-v4\third-cycle.json"
```

Choose a new receipt path for every invocation. Snapshot inputs must be below
the saved roundtrip evidence directory; outputs must be below `fabric-mod/build`.
The verifier refuses path traversal, duplicate claims, symlinks/reparse points,
unsupported index schemas and an existing receipt. Metadata and file counts are
bounded. Source paths in a historical index remain provenance information and
are never followed to execute scripts or regenerate a saved result.

The receipt proves saved-byte consistency with the selected indices. It does
not independently authenticate those indices, rerun historical tools, prove a
structural MATCH, verify JVM type flow, or establish runtime or whole-client
equivalence. Historical tool hashes are retained as records; a later legitimate
tool revision does not invalidate an otherwise intact saved checkpoint.

## Verified fourth-cycle checks

`Test-RecoverySnapshot.ps1` passed nine controls: a complete supplemented
snapshot, an existing receipt, changed artifact bytes, an unindexed file,
path traversal, duplicate claims, a missing file, byte-exact Git tracking,
and index-file edits that try to conceal working-tree drift from Git.
All mutations occurred in a new isolated fixture below `fabric-mod/build`.

The verifier also checked the saved third-cycle checkpoint with both supplemental
indices and `-RequireTracked`: 38 artifact hashes and all 41 tracked files
passed. The saved [test receipt](../../../../decompiled/roundtrip-candidates/snapshot-integrity-v4/evidence/checks.json)
and [checkpoint receipt](../../../../decompiled/roundtrip-candidates/snapshot-integrity-v4/evidence/third-cycle.json)
retain the measured results. No compiler or structural oracle was rerun.
