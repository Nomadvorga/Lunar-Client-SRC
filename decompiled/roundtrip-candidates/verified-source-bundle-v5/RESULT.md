# Workstream 12 result — verified-source-bundle-v5

Completed one real durable freeze and one separate independent audit of the
stable fourth-cycle **178 unique identities: 155 ordinary + 23 deduplicated
adapted**, represented by **128 actual Java compilation units**.
No baseline identity omitted. Concurrent v5 additions excluded. New MATCH entries:
ordinary **0**, adapted **0**; this is packaging of sealed historical evidence.
Exact carried lists are in match-entries.json and selection.json.

Durable payload: decompiled/roundtrip-candidates/verified-source-bundle-v5/payload/.
The payload inventory contains 826 verified files;
the independent audit checked 46 explicit
adapted class stages and 448 external class hashes.
Sources, tools, specs, reports, commands and actual third-party dependency JARs are
preserved outside ignored build output. Generated target class bytes, original
archive and namespace lookup views are not copied.

Validation: 25 initial controls and 1 new supplemental
control passed; one freeze COMPLETE;
independent audit PASS. Scanned 31261 dependency
class streams in 25 archive copies against
17432 distinct original class hashes. Copied original
class bytes: **0**. Protected inputs, including original JAR, strict verifier and
unchanged old materializer: **all unchanged** (protected-hashes.json).

Complete final selected reports retained: 20.
Failure observations in those complete reports: 12,
all retained verbatim in selected-failures.json with status/reason/differences.
These are unselected or sibling historical failures, never dropped or promoted.
Across all 44 preserved strict report files, including
intermediate stages and historical copies, all 63
non-MATCH observation rows are retained in all-preserved-failures.json. Observation
rows are not a count of distinct failures or recovered identities.
Selected source-unit top-level declarations without selected owner identities:
2, listed by the audit. An event
enum's enclosing javac invocation exited 4 after emitting two nested classes;
its authentic sources-array, receipt and unsupported-record sibling are explicit.
Configuration's complete final scope remains 4 MATCH / 2 MISMATCH / 1 UNRESOLVED.
No complete dispatcher, whole-client build, runtime equivalence or original
source-text identity claim.

Commands and limitations: see historical-commands.json and the v5 roundtrip note.
Historical absolute paths require explicit mapping via files[].destination.
Generated class stages, original JAR, compiler namespace views and installed
historical JDKs remain external hash-pinned requirements for validation; portable
standalone compilation is not claimed. Compiler/hash/report checks are read-only.
No compiler or oracle replay, no Gradle/network/client execution, no Git commands,
no subagents and no changes to old/shared files.

Real commands: Prepare-VerifiedSelectionV5.ps1; Refresh-PreparedSelectionV5.ps1;
Test-VerifiedBundleV5.ps1; Capture-HistoricalDetailsV5.ps1; Test-SupplementalV5.ps1;
Freeze-VerifiedBundleV5.ps1; Audit-VerifiedBundleV5.ps1; Seal-VerifiedBundleV5.ps1,
all with -RepoRoot . from the repository root. Successful commands exit 0.
Preparation/validation corrections, if any, are recorded in execution-notes.json;
they are not target compiler experiments. New compiler/oracle experiments: **0**.

Payload inventory SHA256: 46298a37e76c1aa3884f8b347b75763cdbf5c3a0a0dfe15b07a1dd17e5201f07
Selection SHA256: 3f27d761c90a7eee950d123ce9f85456714b46338942f600a19283207de5f32c
Tests receipt SHA256: 9e61d19c237e910c998dce0a8c77c3efe945bb8963189ce22a1890a97dd83cc3
Audit receipt SHA256: b63a531ccb92f2963264fa309c426f7a1e278de4b434781b7481c14a713b23c9

The terminal inventory.json covers every durable owned artifact except itself,
plus the uniquely owned v5 documentation. Its SHA256 is returned after sealing;
it cannot be embedded in an artifact covered by itself without circular hashing.
