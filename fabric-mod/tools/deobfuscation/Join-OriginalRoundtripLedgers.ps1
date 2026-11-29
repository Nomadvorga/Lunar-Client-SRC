param(
    [Parameter(Mandatory = $true)][string[]]$RunDirectory,
    [Parameter(Mandatory = $true)][string]$OutputDirectory,
    [string]$BaselineLedger = '',
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..')
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$output = [IO.Path]::GetFullPath($OutputDirectory)
$separator = [IO.Path]::DirectorySeparatorChar
function Assert-Child([string]$Path, [string]$Root) {
    if (-not $Path.StartsWith($Root.TrimEnd($separator) + $separator, [StringComparison]::OrdinalIgnoreCase)) { throw "Path must be below its permitted root: $Path" }
    $check = $Path
    while ($check -and $check.Length -ge $Root.Length) {
        if ((Test-Path -LiteralPath $check) -and ((Get-Item -LiteralPath $check -Force).Attributes -band [IO.FileAttributes]::ReparsePoint)) { throw "Reparse point is not permitted: $check" }
        $check = Split-Path -Parent $check
    }
}
function Sha([string]$Path) { return (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Relative([string]$Path) { return [IO.Path]::GetRelativePath($workspace, $Path).Replace('\', '/') }
function Read-Json([string]$Path) { return Get-Content -LiteralPath $Path -Raw | ConvertFrom-Json }
Assert-Child $output (Join-Path $workspace 'fabric-mod/build')
if (Test-Path -LiteralPath $output) { throw 'Choose a new output directory; existing evidence is never overwritten.' }
if ($RunDirectory.Count -lt 1 -or $RunDirectory.Count -gt 64) { throw 'Select between one and 64 completed runs.' }
$seenRuns = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
$runs = @($RunDirectory | ForEach-Object {
    $path = (Resolve-Path -LiteralPath $_).Path
    Assert-Child $path (Join-Path $workspace 'fabric-mod/build')
    if (-not $seenRuns.Add($path)) { throw 'Duplicate run directory.' }
    if ($output.StartsWith($path.TrimEnd($separator) + $separator, [StringComparison]::OrdinalIgnoreCase) -or $path.StartsWith($output.TrimEnd($separator) + $separator, [StringComparison]::OrdinalIgnoreCase)) { throw 'Output and input run directories must be disjoint.' }
    $path
})
$originalHash = Sha (Join-Path $workspace 'lunar-original.jar')
$oracleHash = Sha (Join-Path $workspace 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
$validator = Join-Path $PSScriptRoot 'New-OriginalRoundtripLedger.ps1'
$validatorHash = Sha $validator
$joinerHash = Sha $PSCommandPath
$baseline = $null
$baselinePath = $null
$baselineHash = $null
if ($BaselineLedger) {
    $baselinePath = (Resolve-Path -LiteralPath $BaselineLedger).Path
    Assert-Child $baselinePath $workspace
    $baseline = Read-Json $baselinePath
    $baselineHash = Sha $baselinePath
    if ($baseline.schema -notin @('original-roundtrip-ledger-v1', 'original-roundtrip-cumulative-ledger-v1') -or $baseline.original_jar_sha256 -cne $originalHash -or $baseline.oracle_sha256 -cne $oracleHash) { throw 'Baseline ledger schema, original or oracle differs.' }
    $baselineEntries = @($baseline.structurally_matched_entries_any_batch)
    if ($baselineEntries.Count -ne $baseline.unique_structurally_matched_classes_any_batch -or @($baselineEntries | Sort-Object -Unique -CaseSensitive).Count -ne $baselineEntries.Count) { throw 'Baseline entry inventory is inconsistent.' }
}
[void](New-Item -ItemType Directory -Path $output)
$sources = [Collections.Generic.List[object]]::new()
$observations = [Collections.Generic.List[object]]::new()
$batches = [Collections.Generic.List[object]]::new()
for ($index = 0; $index -lt $runs.Count; $index++) {
    $ledgerName = 'run-{0:D2}.json' -f ($index + 1)
    $ledgerPath = Join-Path $output $ledgerName
    # Revalidate current inputs and every generated class; do not trust an old ledger alone.
    & $validator -WorkspaceRoot $workspace -RunDirectory $runs[$index] -OutputFile $ledgerPath | Out-Host
    $ledger = Read-Json $ledgerPath
    if ($ledger.schema -cne 'original-roundtrip-ledger-v1' -or $ledger.original_jar_sha256 -cne $originalHash -or $ledger.oracle_sha256 -cne $oracleHash) { throw 'Validated run identity differs.' }
    $sources.Add([pscustomobject]@{
        run = $ledger.run; summary_sha256 = $ledger.summary_sha256
        checked_ledger = $ledgerName; checked_ledger_sha256 = Sha $ledgerPath
        verified_current_input_files = $ledger.verified_current_input_files
    })
    foreach ($batch in $ledger.batches) {
        $batches.Add([pscustomobject]@{ run = $ledger.run; batch = $batch.batch; status = $batch.status; selected = $batch.selected; matched = $batch.matched; mismatched = $batch.mismatched })
    }
    foreach ($entry in $ledger.classes) {
        foreach ($observation in $entry.observations) {
            $observations.Add([pscustomobject]@{
                run = $ledger.run; batch = $observation.batch; entry = $observation.entry
                status = $observation.status; complete_batch_match = $observation.complete_batch_match
                original_sha256 = $observation.original_sha256; recompiled_sha256 = $observation.recompiled_sha256
                retained_difference_count = $observation.retained_difference_count
                report_sha256 = $observation.report_sha256; comparison_sha256 = $observation.comparison_sha256
            })
        }
    }
}
$classes = @($observations | Group-Object -Property entry -CaseSensitive | Sort-Object Name | ForEach-Object {
    $group = @($_.Group)
    $matching = @($group | Where-Object status -EQ 'MATCH')
    [pscustomobject]@{
        entry = $_.Name; any_candidate_matches = ($matching.Count -gt 0)
        has_complete_matching_batch = (@($matching | Where-Object complete_batch_match).Count -gt 0)
        has_conflicting_candidate_results = ($matching.Count -gt 0 -and @($group | Where-Object status -NE 'MATCH').Count -gt 0)
        observations = $group
    }
})
$anyMatches = @($classes | Where-Object any_candidate_matches | ForEach-Object entry)
$fullMatches = @($classes | Where-Object has_complete_matching_batch | ForEach-Object entry)
$delta = $null
if ($null -ne $baseline) {
    $selected = @($classes | ForEach-Object entry)
    $delta = [ordered]@{
        baseline = Relative $baselinePath; baseline_sha256 = $baselineHash
        newly_matched_entries = @($anyMatches | Where-Object { $_ -cnotin $baselineEntries })
        previously_matched_entries_now_failing = @($baselineEntries | Where-Object { $_ -cin $selected -and $_ -cnotin $anyMatches })
        previously_matched_entries_not_selected = @($baselineEntries | Where-Object { $_ -cnotin $selected })
    }
}
if ((Sha (Join-Path $workspace 'lunar-original.jar')) -cne $originalHash -or (Sha (Join-Path $workspace 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')) -cne $oracleHash -or (Sha $validator) -cne $validatorHash -or (Sha $PSCommandPath) -cne $joinerHash) { throw 'A protected input or proof tool changed during aggregation.' }
if ($baselinePath -and (Sha $baselinePath) -cne $baselineHash) { throw 'Baseline changed during aggregation.' }
$result = [ordered]@{
    schema = 'original-roundtrip-cumulative-ledger-v1'; pipeline = 'ordinary-source-compilation'
    original_jar_sha256 = $originalHash; oracle_sha256 = $oracleHash
    validator_sha256 = $validatorHash; joiner_sha256 = $joinerHash
    runs = @($sources.ToArray()); selected_runs = $sources.Count
    batch_observations = $batches.Count
    complete_matching_batch_observations = @($batches | Where-Object status -EQ 'STRUCTURAL_MATCH').Count
    unique_structurally_matched_classes_any_batch = $anyMatches.Count
    unique_structurally_matched_classes_complete_batches = $fullMatches.Count
    structurally_matched_entries_any_batch = $anyMatches
    structurally_matched_entries_complete_batches = $fullMatches
    entries_with_conflicting_candidate_results = @($classes | Where-Object has_conflicting_candidate_results | ForEach-Object entry)
    batches = @($batches.ToArray()); classes = $classes; delta = $delta
    whole_client_parity = $false; runtime_tested = $false; source_text_identity_proven = $false
    limits = 'Union of currently hash-checked ordinary compilation runs. Duplicate class names count once; observations and failures are retained. Success of one candidate does not certify other candidates or the full client. Post-build experiments and other original JARs are excluded. Revalidates existing reports and classes without rerunning compilation or executing target code.'
}
$destination = Join-Path $output 'cumulative-ledger.json'
[IO.File]::WriteAllText($destination, ($result | ConvertTo-Json -Depth 24) + "`n", [Text.UTF8Encoding]::new($false))
Write-Output "Cumulative ledger: $destination; complete-batch classes=$($fullMatches.Count); any-batch classes=$($anyMatches.Count)"
