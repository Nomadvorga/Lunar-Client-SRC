# Cumulative source compilation evidence

`Join-OriginalRoundtripLedgers.ps1` combines completed ordinary source-compilation
runs without recompiling them. It calls the existing hash-checking ledger
validator for every selected run, checking current source inputs, compiler output,
original class identities, the unchanged strict oracle and frozen toolchain.
An old ledger alone is insufficient if a generated class or source has changed.

Run from the workspace root in PowerShell 7:

```powershell
& ./fabric-mod/tools/deobfuscation/Join-OriginalRoundtripLedgers.ps1 `
  -RunDirectory @(
    './fabric-mod/build/deobfuscation/original-roundtrip/20261129-170643-7fe15a36',
    './fabric-mod/build/deobfuscation/original-roundtrip/<next-run>'
  ) `
  -BaselineLedger './fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-second-cycle/ledger.json' `
  -OutputDirectory './fabric-mod/build/deobfuscation/<new-cumulative-directory>'
```

The output directory must be new and below `fabric-mod/build`. It contains a
freshly checked ledger for each run and `cumulative-ledger.json`. Every run must
use the current original JAR and oracle. Duplicate run paths, reparse points and
overlapping input/output directories are rejected. If validation fails, partial
diagnostic files can remain, but no final cumulative ledger is written.

The final ledger records:

- Distinct class names with any matching candidate and, separately, classes in
  completely matching batches. Selecting the same class repeatedly adds no
  coverage.
- Every observation, including conflicting candidates and failed batches, with
  its original/generated class hashes and report hashes.
- A delta against a single-run or cumulative baseline with the same original and
  oracle. Previously matched classes omitted from selection are listed separately
  from selected classes for which no supplied candidate matches.
- Hashes of the freshly checked run ledgers and both aggregation scripts.

This combines evidence for ordinary source compilation with explicit dependency
lookup exclusions. It excludes post-build renaming, alias restoration and frame
transformations, and excludes WebOSR or any other original JAR. Those experiments
need separate proofs. No count here establishes source-text identity, raw class
byte identity, JVM type verification, runtime behavior or whole-client parity.

The isolated check script accepts an existing mixed compiler fixture whose
original JAR differs from the real client. It copies the fixture below `build`
before testing and never edits the supplied fixture or actual original:

```powershell
& ./fabric-mod/tools/deobfuscation/Test-OriginalRoundtripJoin.ps1 `
  -FixtureWorkspace '<existing isolated compiler fixture>' `
  -FixtureRun '<completed mixed run below that fixture>'
```

Checks cover conflicting candidates, deduplication across separate runs,
duplicate paths, existing output, incompatible originals and mutation of a
generated class after its earlier ledger was written.

All six checks passed on November 29, 2026. The preserved
[check report](../../../../decompiled/roundtrip-candidates/cumulative-ledger/evidence/join-checks.json)
and its sibling artifact inventory identify the tested sources and proof files.
