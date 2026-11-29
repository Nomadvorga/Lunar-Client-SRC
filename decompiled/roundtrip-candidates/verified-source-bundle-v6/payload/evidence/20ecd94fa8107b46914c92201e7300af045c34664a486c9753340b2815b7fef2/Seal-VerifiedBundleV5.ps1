#requires -Version 7.0
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$RepoRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $RepoRoot 'fabric-mod/tools/deobfuscation/MaterializeVerifiedSources.ps1') -LibraryOnly
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
$full=Join-Path $RepoRoot $own
Vsb-Require (-not (Test-Path (Join-Path $full 'inventory.json'))) 'terminal inventory already sealed'
$audit=Vsb-Json (Join-Path $full 'frozen-audit.json')
$freeze=Vsb-Json (Join-Path $full 'freeze-result.json')
$tests=Vsb-Json (Join-Path $full 'tests-result.json')
Vsb-Require ($audit.status -ceq 'PASS' -and $freeze.status -ceq 'COMPLETE' -and $tests.status -ceq 'PASS') 'completion receipts required before sealing'
$before=Vsb-Json (Join-Path $full 'protected-inputs-before.json')
$protected=@(foreach($f in $before.files){$sha=Vsb-Hash (Vsb-Path $RepoRoot $f.path -MustExist);Vsb-Require ($sha -ceq $f.sha256) "protected input changed: $($f.path)";[ordered]@{path=$f.path;beforeSha256=$f.sha256;afterSha256=$sha;unchanged=$true}})
Vsb-NewJson (Join-Path $full 'protected-hashes.json') ([ordered]@{schema='verified-source-bundle-protected-hashes-v5';unchanged=$true;files=$protected})
$bundleManifest=Vsb-Json (Join-Path $full 'selection.json')
Vsb-NewJson (Join-Path $full 'match-entries.json') ([ordered]@{schema='verified-source-bundle-baseline-match-entries-v5';newOrdinaryMatches=@();newAdaptedMatches=@();newMatches=0;carriedOrdinary=@($bundleManifest.classes|Where-Object pipeline -CEQ ordinary|ForEach-Object entry);carriedAdapted=@($bundleManifest.classes|Where-Object pipeline -CEQ adapted|ForEach-Object entry);compilationRepeated=$false;oracleRepeated=$false})
$failures=Vsb-Json (Join-Path $full 'selected-failures.json')
$allFailures=Vsb-Json (Join-Path $full 'all-preserved-failures.json')
$supplement=Vsb-Json (Join-Path $full 'supplemental-tests-result.json')
Vsb-Require ($supplement.status -ceq 'PASS') 'supplemental byte-identical stage control required'
$text=@"
# Workstream 12 result — verified-source-bundle-v5

Completed one real durable freeze and one separate independent audit of the
stable fourth-cycle **178 unique identities: 155 ordinary + 23 deduplicated
adapted**, represented by **$($audit.sourceUnits) actual Java compilation units**.
No baseline identity omitted. Concurrent v5 additions excluded. New MATCH entries:
ordinary **0**, adapted **0**; this is packaging of sealed historical evidence.
Exact carried lists are in match-entries.json and selection.json.

Durable payload: decompiled/roundtrip-candidates/verified-source-bundle-v5/payload/.
The payload inventory contains $($audit.payloadFilesVerified) verified files;
the independent audit checked $($audit.adaptedTransformationStages) explicit
adapted class stages and $($audit.externalClassHashChecks) external class hashes.
Sources, tools, specs, reports, commands and actual third-party dependency JARs are
preserved outside ignored build output. Generated target class bytes, original
archive and namespace lookup views are not copied.

Validation: $($tests.tests) initial controls and $($supplement.tests) new supplemental
control passed; one freeze COMPLETE;
independent audit PASS. Scanned $($audit.dependencyClassStreamsScanned) dependency
class streams in $($audit.dependencyArchives) archive copies against
$($audit.originalClassStreamHashes) distinct original class hashes. Copied original
class bytes: **0**. Protected inputs, including original JAR, strict verifier and
unchanged old materializer: **all unchanged** (protected-hashes.json).

Complete final selected reports retained: $($audit.fullFinalStrictReports).
Failure observations in those complete reports: $($failures.failureObservations),
all retained verbatim in selected-failures.json with status/reason/differences.
These are unselected or sibling historical failures, never dropped or promoted.
Across all $($allFailures.reportFiles) preserved strict report files, including
intermediate stages and historical copies, all $($allFailures.failureObservationRows)
non-MATCH observation rows are retained in all-preserved-failures.json. Observation
rows are not a count of distinct failures or recovered identities.
Selected source-unit top-level declarations without selected owner identities:
$(@($audit.unprovenTopLevelDeclarations).Count), listed by the audit. An event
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

Payload inventory SHA256: $($audit.inventorySha256)
Selection SHA256: $($audit.selectionSha256)
Tests receipt SHA256: $(Vsb-Hash (Join-Path $full 'tests-result.json'))
Audit receipt SHA256: $(Vsb-Hash (Join-Path $full 'frozen-audit.json'))

The terminal inventory.json covers every durable owned artifact except itself,
plus the uniquely owned v5 documentation. Its SHA256 is returned after sealing;
it cannot be embedded in an artifact covered by itself without circular hashing.
"@
Vsb-NewText (Join-Path $full 'RESULT.md') ($text+"`n")
$all=@(Get-ChildItem -LiteralPath $full -Recurse -File|Sort-Object FullName|ForEach-Object {[ordered]@{path=[IO.Path]::GetRelativePath($RepoRoot,$_.FullName).Replace('\','/');sha256=(Vsb-Hash $_.FullName)}})
$doc='fabric-mod/docs/deobfuscation/roundtrip/verified-source-bundle-v5.md'
$all+=@([ordered]@{path=$doc;sha256=(Vsb-Hash (Join-Path $RepoRoot $doc))})
Vsb-NewJson (Join-Path $full 'inventory.json') ([ordered]@{schema='verified-source-bundle-terminal-inventory-v5';pathBase='repository-root';excludes=@("$own/inventory.json");files=@($all|Sort-Object path -CaseSensitive)})
$inv=Vsb-Json (Join-Path $full 'inventory.json')
foreach($r in $inv.files){[void](Vsb-CheckRef $RepoRoot $r)}
[ordered]@{status='SEALED';ordinary=155;adapted=23;sourceUnits=$audit.sourceUnits;artifacts=$inv.files.Count;inventorySha256=(Vsb-Hash (Join-Path $full 'inventory.json'));protectedInputsUnchanged=$true}|ConvertTo-Json
