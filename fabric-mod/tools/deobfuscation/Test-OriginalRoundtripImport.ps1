param(
    [Parameter(Mandatory = $true)][string]$FixtureWorkspace,
    [Parameter(Mandatory = $true)][string]$FixtureRun,
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..')
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$fixture = (Resolve-Path -LiteralPath $FixtureWorkspace).Path
$run = (Resolve-Path -LiteralPath $FixtureRun).Path
$prefix = (Join-Path $workspace 'fabric-mod/build') + [IO.Path]::DirectorySeparatorChar
if (-not $fixture.StartsWith($prefix, [StringComparison]::OrdinalIgnoreCase) -or -not $run.StartsWith($fixture + '\', [StringComparison]::OrdinalIgnoreCase)) { throw 'Use an existing isolated compiler fixture below build.' }
if ((Get-FileHash (Join-Path $fixture 'lunar-original.jar')).Hash -ceq (Get-FileHash (Join-Path $workspace 'lunar-original.jar')).Hash) { throw 'Tests must not use the actual original JAR.' }
$root = Join-Path $fixture ('fabric-mod/build/import-checks-' + [Guid]::NewGuid().ToString('N').Substring(0, 8))
[void](New-Item -ItemType Directory -Path $root)
$importer = Join-Path $PSScriptRoot 'Import-OriginalRoundtripReports.ps1'
$fixtureInput = Join-Path $root 'fixture-input'
[void](New-Item -ItemType Directory -Path $fixtureInput)
# The old synthetic reports predate the explicit no-rewriting marker. Build new
# test-only records around their existing class bytes; never alter measured data.
foreach ($name in @('fixture-match', 'fixture-different')) {
    Copy-Item -LiteralPath (Join-Path $run $name) -Destination $fixtureInput -Recurse
    $recordPath = Join-Path $fixtureInput "$name/report.json"
    $record = Get-Content -LiteralPath $recordPath -Raw | ConvertFrom-Json
    $record | Add-Member -NotePropertyName classfile_rewriting -NotePropertyValue $false -Force
    $record | Add-Member -NotePropertyName synthetic_import_test_record -NotePropertyValue $true -Force
    [IO.File]::WriteAllText($recordPath, ($record | ConvertTo-Json -Depth 40), [Text.UTF8Encoding]::new($false))
}
$good = Join-Path $fixtureInput 'fixture-match/report.json'
$different = Join-Path $fixtureInput 'fixture-different/report.json'
$checks = [Collections.Generic.List[object]]::new()
function Expect-Rejected([string]$Name, [scriptblock]$Action) {
    try { & $Action; throw 'UNEXPECTED_TEST_SUCCESS' }
    catch { if ($_.Exception.Message -eq 'UNEXPECTED_TEST_SUCCESS') { throw }; $checks.Add([pscustomobject]@{ name = $Name; passed = $true; rejection = $_.Exception.Message }) }
}
$valid = Join-Path $root 'valid'
& $importer -Report @($good, $different) -OutputDirectory $valid -WorkspaceRoot $fixture
$ledger = Get-Content -LiteralPath (Join-Path $valid 'ledger.json') -Raw | ConvertFrom-Json
$provenance = Get-Content -LiteralPath (Join-Path $valid 'import-provenance.json') -Raw | ConvertFrom-Json
if ($ledger.unique_structurally_matched_classes_any_batch -ne 1 -or $ledger.selected_batches -ne 2 -or @($ledger.classes[0].observations).Count -ne 2 -or -not $ledger.classes[0].has_conflicting_candidate_results -or $provenance.source_compilation_repeated -or $provenance.oracle_execution_repeated) { throw 'Import lost conflicting measurements or repeated work.' }
$checks.Add([pscustomobject]@{ name = 'saved mixed results imported and revalidated without recompiling'; passed = $true })
Expect-Rejected 'duplicate batch rejected' { & $importer -Report @($good, $good) -OutputDirectory (Join-Path $root 'duplicate') -WorkspaceRoot $fixture }
Expect-Rejected 'existing destination rejected' { & $importer -Report @($good) -OutputDirectory $valid -WorkspaceRoot $fixture }
$mutated = Join-Path $root 'mutated-source'
[void](New-Item -ItemType Directory -Path $mutated)
Copy-Item -LiteralPath (Join-Path $fixtureInput 'fixture-match') -Destination $mutated -Recurse
$mutatedBatch = Join-Path $mutated 'fixture-match'
$class = @(Get-ChildItem -LiteralPath (Join-Path $mutatedBatch 'classes') -Filter '*.class' -Recurse -File)[0].FullName
$bytes = [IO.File]::ReadAllBytes($class); $bytes[$bytes.Length - 1] = $bytes[$bytes.Length - 1] -bxor 1; [IO.File]::WriteAllBytes($class, $bytes)
Expect-Rejected 'mutated generated class rejected by unchanged ledger validator' { & $importer -Report @((Join-Path $mutatedBatch 'report.json')) -OutputDirectory (Join-Path $root 'mutated-import') -WorkspaceRoot $fixture }
$saved = Get-Content -LiteralPath $good -Raw | ConvertFrom-Json
$saved.classfile_rewriting = $true
[IO.File]::WriteAllText((Join-Path $mutatedBatch 'report.json'), ($saved | ConvertTo-Json -Depth 40), [Text.UTF8Encoding]::new($false))
Expect-Rejected 'postprocessed result refused from ordinary ledger' { & $importer -Report @((Join-Path $mutatedBatch 'report.json')) -OutputDirectory (Join-Path $root 'adapted-import') -WorkspaceRoot $fixture }
$saved.classfile_rewriting = $false; $saved.original_jar_sha256 = '0' * 64
[IO.File]::WriteAllText((Join-Path $mutatedBatch 'report.json'), ($saved | ConvertTo-Json -Depth 40), [Text.UTF8Encoding]::new($false))
Expect-Rejected 'different original identity rejected' { & $importer -Report @((Join-Path $mutatedBatch 'report.json')) -OutputDirectory (Join-Path $root 'wrong-jar') -WorkspaceRoot $fixture }
$result = [ordered]@{ schema = 'original-roundtrip-import-checks-v1'; passed = $checks.Count; failed = 0; no_source_compilation_or_oracle_execution_repeated = $true; tests = @($checks.ToArray()); output = $root }
[IO.File]::WriteAllText((Join-Path $root 'checks.json'), ($result | ConvertTo-Json -Depth 20) + "`n", [Text.UTF8Encoding]::new($false))
Write-Output "Import checks passed: $($checks.Count); receipt: $(Join-Path $root 'checks.json')"
