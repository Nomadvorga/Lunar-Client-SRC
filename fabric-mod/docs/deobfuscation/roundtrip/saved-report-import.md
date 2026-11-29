# Import saved ordinary source measurements without recompilation

`Import-OriginalRoundtripReports.ps1` collects completed, unchanged
`OriginalRoundtrip.java` measurements into a new run directory. It does not launch
javac, repeat the strict verifier, load target classes, or present an import as a
new compilation. The original reports and generated class bytes are copied
unchanged, with original paths and SHA-256 values in `import-provenance.json`.

Only registered ordinary-source reports for the current original JAR and unchanged
oracle are accepted. Renamed, inverse-remapped, frame-pruned and separate WebOSR
outputs belong to their own experiment reports and must not be supplied here.
The report's `classfile_rewriting` marker must be false. Every emitted class must
be recorded; failed compilations with partial output are refused.

```powershell
$reports = @(
  'fabric-mod/build/deobfuscation/roundtrip-agent-config-v3/trial-01/coordinator/report.json',
  'fabric-mod/build/deobfuscation/roundtrip-agent-apollo-public-v3/registered/report.json'
)
& .\fabric-mod\tools\deobfuscation\Import-OriginalRoundtripReports.ps1 `
  -Report $reports `
  -OutputDirectory "$PWD/fabric-mod/build/deobfuscation/import-fresh-label"
```

Choose a new destination below `fabric-mod/build`. Reused directories, duplicate
batch identities, output/input overlap and reparse points are rejected. An error
can leave a diagnostic partial directory; do not reuse it or treat its summary as
a validated import. Success requires both `ledger.json` and an
`import-provenance.json` with `CURRENT_INPUT_AND_OUTPUT_HASHES_CHECKED`.

The existing ledger validator rehashes current source/manifest/dependency inputs,
the unchanged oracle, every copied class and the corresponding original archive
entry, then checks all selected results and summary counts. A saved report is not
an authenticity signature or a substitute for executing the verifier during the
original measurement. This import verifies its recorded evidence and identities;
it does not independently recreate the compiler's output or strict decision.

The imported run can be combined with earlier runs using
[`Join-OriginalRoundtripLedgers.ps1`](cumulative-ledger.md), which deduplicates
exact original class names and retains conflicting candidates. Complete passing
batches remain separate from individual matches inside failing batches.
No source-text identity, raw class-byte identity, full JVM verification, runtime
equivalence or whole-client completion follows from either total.

`Test-OriginalRoundtripImport.ps1` uses an existing, isolated synthetic fixture
below build; it never compiles sources or modifies the original fixture. It
checks preservation of mixed results and refusal of duplicate batches, reused
destinations, changed generated classes, postprocessed results and another JAR.
Test receipts record the actual result; an expected list is not a test pass.

The completed third-cycle fixture passed all six checks. Its unchanged receipt
and source hashes are preserved under
`decompiled/roundtrip-candidates/saved-report-import/evidence/`.
