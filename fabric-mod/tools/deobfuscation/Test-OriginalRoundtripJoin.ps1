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
$build = Join-Path $workspace 'fabric-mod/build'
if (-not $fixture.StartsWith($build + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase) -or -not $run.StartsWith($fixture + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) { throw 'Tests require an existing isolated compiler fixture below build.' }
$fixtureOriginal = (Get-FileHash -LiteralPath (Join-Path $fixture 'lunar-original.jar')).Hash
$actualOriginal = (Get-FileHash -LiteralPath (Join-Path $workspace 'lunar-original.jar')).Hash
if ($fixtureOriginal -eq $actualOriginal) { throw 'Tests must not use the actual client JAR.' }
$root = Join-Path $build ('deobfuscation/join-checks-' + [Guid]::NewGuid().ToString('N').Substring(0, 8))
[void](New-Item -ItemType Directory -Path $root)
$copy = Join-Path $root 'fixture'
Copy-Item -LiteralPath $fixture -Destination $copy -Recurse
$tools = Join-Path $copy 'fabric-mod/tools/deobfuscation'
foreach ($name in @('Join-OriginalRoundtripLedgers.ps1', 'New-OriginalRoundtripLedger.ps1', 'Run-OriginalRoundtrip.ps1')) {
    Copy-Item -LiteralPath (Join-Path $PSScriptRoot $name) -Destination (Join-Path $tools $name)
}
$joiner = Join-Path $tools 'Join-OriginalRoundtripLedgers.ps1'
$copiedRun = Join-Path $copy ([IO.Path]::GetRelativePath($fixture, $run))
$outputs = Join-Path $copy 'fabric-mod/build/join-check-outputs'
$checks = [Collections.Generic.List[object]]::new()
function Expect-Failure([string]$Name, [scriptblock]$Action) {
    $failed = $false
    try { & $Action | Out-Host } catch { $failed = $true }
    if (-not $failed) { throw "Expected failure: $Name" }
    $checks.Add([pscustomobject]@{ name = $Name; passed = $true })
}
function Read-Result([string]$Directory) { return Get-Content -LiteralPath (Join-Path $Directory 'cumulative-ledger.json') -Raw | ConvertFrom-Json }
$first = Join-Path $outputs 'single'
& $joiner -WorkspaceRoot $copy -RunDirectory @($copiedRun) -OutputDirectory $first | Out-Host
$one = Read-Result $first
if ($one.unique_structurally_matched_classes_any_batch -ne 1 -or $one.unique_structurally_matched_classes_complete_batches -ne 1 -or $one.complete_matching_batch_observations -ne 2 -or $one.entries_with_conflicting_candidate_results.Count -ne 1) { throw 'Mixed fixture did not preserve both proof and failure.' }
$checks.Add([pscustomobject]@{ name = 'mixed_run_preserves_failure_and_unique_match'; passed = $true })
$secondRun = Join-Path $copy 'fabric-mod/build/replayed-run'
Copy-Item -LiteralPath $copiedRun -Destination $secondRun -Recurse
$joined = Join-Path $outputs 'joined'
& $joiner -WorkspaceRoot $copy -RunDirectory @($copiedRun, $secondRun) -OutputDirectory $joined -BaselineLedger (Join-Path $first 'cumulative-ledger.json') | Out-Host
$two = Read-Result $joined
if ($two.selected_runs -ne 2 -or $two.batch_observations -ne 6 -or $two.complete_matching_batch_observations -ne 4 -or $two.unique_structurally_matched_classes_any_batch -ne 1 -or $two.unique_structurally_matched_classes_complete_batches -ne 1 -or $two.delta.newly_matched_entries.Count -ne 0 -or $two.delta.previously_matched_entries_now_failing.Count -ne 0 -or $two.classes[0].observations.Count -ne 6) { throw 'Repeated candidates inflated coverage or lost observations.' }
$checks.Add([pscustomobject]@{ name = 'distinct_runs_deduplicate_classes_and_keep_all_observations'; passed = $true })
Expect-Failure 'duplicate_run_rejected' { & $joiner -WorkspaceRoot $copy -RunDirectory @($copiedRun, $copiedRun) -OutputDirectory (Join-Path $outputs 'duplicate') }
Expect-Failure 'existing_output_rejected' { & $joiner -WorkspaceRoot $copy -RunDirectory @($copiedRun) -OutputDirectory $first }
$badBaseline = Get-Content -LiteralPath (Join-Path $first 'cumulative-ledger.json') -Raw | ConvertFrom-Json
$badBaseline.original_jar_sha256 = '0' * 64
$badPath = Join-Path $copy 'bad-baseline.json'
[IO.File]::WriteAllText($badPath, ($badBaseline | ConvertTo-Json -Depth 24))
Expect-Failure 'incompatible_original_rejected' { & $joiner -WorkspaceRoot $copy -RunDirectory @($copiedRun) -OutputDirectory (Join-Path $outputs 'bad-original') -BaselineLedger $badPath }
$sourceSummary = Get-Content -LiteralPath (Join-Path $copiedRun 'summary.json') -Raw | ConvertFrom-Json
$batchName = @($sourceSummary.batches | Where-Object status -EQ 'STRUCTURAL_MATCH')[0].batch
$report = Get-Content -LiteralPath (Join-Path $copiedRun "$batchName/report.json") -Raw | ConvertFrom-Json
$classPath = Join-Path $copiedRun "$batchName/classes/$($report.generated_class_entries[0])"
$bytes = [IO.File]::ReadAllBytes($classPath)
$modified = [byte[]]$bytes.Clone()
$modified[$modified.Length - 1] = $modified[$modified.Length - 1] -bxor 1
[IO.File]::WriteAllBytes($classPath, $modified)
try {
    Expect-Failure 'mutated_generated_class_rejected_instead_of_trusting_old_ledger' { & $joiner -WorkspaceRoot $copy -RunDirectory @($copiedRun) -OutputDirectory (Join-Path $outputs 'mutated') }
} finally { [IO.File]::WriteAllBytes($classPath, $bytes) }
if ((Get-FileHash -LiteralPath (Join-Path $fixture 'lunar-original.jar')).Hash -ne $fixtureOriginal -or (Get-FileHash -LiteralPath (Join-Path $workspace 'lunar-original.jar')).Hash -ne $actualOriginal) { throw 'A protected original changed.' }
$result = [ordered]@{ schema = 'original-roundtrip-join-checks-v1'; passed = $checks.Count; failed = 0; checks = @($checks.ToArray()); target_classes_executed = $false }
[IO.File]::WriteAllText((Join-Path $root 'checks.json'), ($result | ConvertTo-Json -Depth 8) + "`n", [Text.UTF8Encoding]::new($false))
Write-Output "Join ledger checks: $($checks.Count) passed; evidence=$root"
