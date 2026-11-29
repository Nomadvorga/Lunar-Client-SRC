param(
    [Parameter(Mandatory = $true)][string]$RunDirectory,
    [Parameter(Mandatory = $true)][string]$OutputFile,
    [string]$BaselineLedger = '',
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..')
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$run = (Resolve-Path -LiteralPath $RunDirectory).Path
$output = [IO.Path]::GetFullPath($OutputFile)
$separator = [IO.Path]::DirectorySeparatorChar
function Assert-Child([string]$Path, [string]$Root) {
    if (-not $Path.StartsWith($Root.TrimEnd($separator) + $separator, [StringComparison]::OrdinalIgnoreCase)) {
        throw "Path must be below its permitted root: $Path"
    }
    $check = $Path
    while ($check -and $check.Length -ge $Root.Length) {
        if ((Test-Path -LiteralPath $check) -and ((Get-Item -LiteralPath $check -Force).Attributes -band [IO.FileAttributes]::ReparsePoint)) {
            throw "Reparse points are not permitted: $check"
        }
        $check = Split-Path -Parent $check
    }
}
Assert-Child $run (Join-Path $workspace 'fabric-mod/build')
Assert-Child $output (Join-Path $workspace 'fabric-mod/build')
if (Test-Path -LiteralPath $output) { throw 'Choose a new output file; evidence is never overwritten.' }
$hashes = [Collections.Generic.Dictionary[string,string]]::new([StringComparer]::OrdinalIgnoreCase)
function Get-Sha([string]$Path) {
    if (-not $hashes.ContainsKey($Path)) {
        $hashes[$Path] = (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()
    }
    return $hashes[$Path]
}
function Resolve-Input([string]$Name) {
    if ([IO.Path]::IsPathRooted($Name) -or ($Name -split '[/\\]' -contains '..')) { throw 'Invalid recorded input path.' }
    $path = [IO.Path]::GetFullPath((Join-Path $workspace $Name))
    Assert-Child $path $workspace
    return $path
}
function Read-Json([string]$Path) { return Get-Content -LiteralPath $Path -Raw | ConvertFrom-Json }
function Valid-Sha([string]$Value) { return $Value -cmatch '^[0-9a-f]{64}$' }
$summaryPath = Join-Path $run 'summary.json'
$summary = Read-Json $summaryPath
if ($summary.schema -ne 'original-roundtrip-run-v1') { throw 'Unsupported run summary.' }
$toolchainHash = $null
if ($null -ne $summary.PSObject.Properties['toolchain']) {
    if ($summary.toolchain -cne 'toolchain.json' -or -not $summary.tool_sources_unchanged) { throw 'Coordinator tool source changed during the run.' }
    $toolchainPath = Join-Path $run 'toolchain.json'
    $toolchain = Read-Json $toolchainPath
    if ($toolchain.schema -ne 'original-roundtrip-toolchain-v1' -or $toolchain.coordinator_source -cne 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java' -or $toolchain.coordinator_source_snapshot -cne 'runner-source/OriginalRoundtrip.java') { throw 'Invalid toolchain identity.' }
    if ((Get-Sha (Resolve-Input $toolchain.coordinator_source)) -cne $toolchain.coordinator_source_sha256 -or (Get-Sha (Join-Path $run $toolchain.coordinator_source_snapshot)) -cne $toolchain.coordinator_source_sha256 -or (Get-Sha (Join-Path $PSScriptRoot 'Run-OriginalRoundtrip.ps1')) -cne $toolchain.runner_script_sha256) { throw 'Current or snapshotted coordinator source differs.' }
    $coordinatorEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
    foreach ($compiled in $toolchain.coordinator_classes) {
        if ($compiled.path -cnotmatch '^runner-classes/OriginalRoundtrip(?:\$[A-Za-z0-9_$]+)?\.class$' -or -not $coordinatorEntries.Add($compiled.path)) { throw 'Invalid coordinator class entry.' }
        $compiledPath = Join-Path $run $compiled.path
        Assert-Child $compiledPath (Join-Path $run 'runner-classes')
        if ((Get-Sha $compiledPath) -cne $compiled.sha256) { throw 'Compiled coordinator class changed.' }
    }
    if (-not $coordinatorEntries.Contains('runner-classes/OriginalRoundtrip.class') -or @(Get-ChildItem -LiteralPath (Join-Path $run 'runner-classes') -File -Recurse -Filter '*.class').Count -ne $coordinatorEntries.Count) { throw 'Coordinator class inventory differs.' }
    $toolchainHash = Get-Sha $toolchainPath
}
$originalPath = Join-Path $workspace 'lunar-original.jar'
$originalHash = Get-Sha $originalPath
if (@($summary.original_jar_sha256).Count -ne 1 -or $summary.original_jar_sha256[0] -cne $originalHash) { throw 'Original JAR identity mismatch.' }
$oraclePath = Join-Path $workspace 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$oracleHash = Get-Sha $oraclePath
$observations = [Collections.Generic.List[object]]::new()
$batchRows = [Collections.Generic.List[object]]::new()
$seenBatches = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$classHashes = [Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
$archive = [IO.Compression.ZipFile]::OpenRead($originalPath)
try {
    foreach ($batch in $summary.batches) {
        $name = [string]$batch.batch
        if ($name -cnotmatch '^[a-z][a-z0-9-]{0,63}$' -or -not $seenBatches.Add($name)) { throw 'Invalid or duplicate batch identity.' }
        $directory = Join-Path $run $name
        $reportPath = Join-Path $directory 'report.json'
        if (-not (Test-Path -LiteralPath $reportPath -PathType Leaf)) {
            if ($batch.status -ne 'TOOL_ERROR') { throw 'Non-error batch is missing its report.' }
            $batchRows.Add([pscustomobject]@{ batch = $name; status = 'TOOL_ERROR'; selected = 0; matched = 0; mismatched = 0; counted = $false })
            continue
        }
        $report = Read-Json $reportPath
        if ($report.schema -ne 'original-roundtrip-result-v1' -or $report.batch -cne $name -or $report.status -cne $batch.status -or $report.original_jar_sha256 -cne $originalHash) { throw "Report identity mismatch: $name" }
        $oracleRecords = @($report.inputs | Where-Object path -CEQ 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
        if ($oracleRecords.Count -ne 1 -or $oracleRecords[0].sha256 -cne $oracleHash) { throw "Oracle identity mismatch: $name" }
        foreach ($inputRecord in $report.inputs) {
            if (-not (Valid-Sha $inputRecord.sha256) -or (Get-Sha (Resolve-Input $inputRecord.path)) -cne $inputRecord.sha256) { throw "Recorded run input changed: $($inputRecord.path)" }
        }
        $counted = $report.status -in @('STRUCTURAL_MATCH', 'VERIFICATION_FAILED')
        if (-not $counted) {
            $batchRows.Add([pscustomobject]@{ batch = $name; status = $report.status; selected = 0; matched = 0; mismatched = 0; counted = $false; report_sha256 = Get-Sha $reportPath })
            continue
        }
        if ($report.compile_exit -ne 0) { throw "Compared batch failed compilation: $name" }
        $comparisonPath = Join-Path $directory 'class-equivalence.json'
        $comparison = Read-Json $comparisonPath
        if ($comparison.policy -cne 'resolved-class-structure-v1' -or $comparison.original_jar_sha256 -cne $originalHash -or @($comparison.errors).Count -ne 0) { throw "Invalid strict comparison: $name" }
        $entries = @($comparison.results)
        $seenEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        $entryMatches = 0
        $entryMismatches = 0
        foreach ($entry in $entries) {
            $entryName = [string]$entry.entry
            if ($entryName -cnotmatch '^[A-Za-z0-9_$]+(?:/[A-Za-z0-9_$]+)*\.class$' -or -not $seenEntries.Add($entryName)) { throw "Invalid or duplicate class entry: $entryName" }
            if ($entry.status -notin @('MATCH', 'MISMATCH', 'ORIGINAL_MISSING', 'UNRESOLVED')) { throw "Unknown class status: $($entry.status)" }
            $classPath = [IO.Path]::GetFullPath((Join-Path (Join-Path $directory 'classes') $entryName))
            Assert-Child $classPath (Join-Path $directory 'classes')
            if (-not (Valid-Sha $entry.recompiled_sha256) -or (Get-Sha $classPath) -cne $entry.recompiled_sha256) { throw "Generated class changed: $name/$entryName" }
            if ($entry.status -ne 'ORIGINAL_MISSING') {
                if (-not $classHashes.ContainsKey($entryName)) {
                    $zipEntry = $archive.GetEntry($entryName)
                    if ($null -eq $zipEntry) { throw "Class absent from original JAR: $entryName" }
                    $stream = $zipEntry.Open()
                    $sha = [Security.Cryptography.SHA256]::Create()
                    try { $classHashes[$entryName] = [Convert]::ToHexString($sha.ComputeHash($stream)).ToLowerInvariant() }
                    finally { $stream.Dispose(); $sha.Dispose() }
                }
                if ($entry.original_sha256 -cne $classHashes[$entryName]) { throw "Original class identity mismatch: $entryName" }
            }
            if ($entry.status -eq 'MATCH') {
                if (@($entry.differences).Count -ne 0) { throw 'MATCH contains differences.' }
                $entryMatches++
            }
            if ($entry.status -eq 'MISMATCH') { $entryMismatches++ }
            $observations.Add([pscustomobject]@{
                batch = $name; entry = $entryName; status = $entry.status
                complete_batch_match = ($report.status -eq 'STRUCTURAL_MATCH')
                original_sha256 = $entry.original_sha256; recompiled_sha256 = $entry.recompiled_sha256
                retained_difference_count = @($entry.differences).Count
                report_sha256 = Get-Sha $reportPath; comparison_sha256 = Get-Sha $comparisonPath
            })
        }
        $generated = @($report.generated_class_entries)
        if ($entries.Count -ne $comparison.selected -or $entryMatches -ne $comparison.matched -or $entryMismatches -ne $comparison.mismatched -or $generated.Count -ne $entries.Count) { throw "Comparison counts disagree: $name" }
        foreach ($className in $generated) { if (-not $seenEntries.Contains($className)) { throw 'Generated class omitted from strict comparison.' } }
        $complete = $report.status -eq 'STRUCTURAL_MATCH'
        if ($complete -and ($batch.process_exit -ne 0 -or $report.verification_exit -ne 0 -or -not $comparison.selected_scope_matches -or $entries.Count -eq 0 -or $entryMatches -ne $entries.Count)) { throw "Invalid whole-batch success: $name" }
        $batchRows.Add([pscustomobject]@{ batch = $name; status = $report.status; selected = $entries.Count; matched = $entryMatches; mismatched = $entryMismatches; counted = $true; report_sha256 = Get-Sha $reportPath })
    }
} finally { $archive.Dispose() }
$classes = @($observations | Group-Object -Property entry -CaseSensitive | Sort-Object Name | ForEach-Object {
    $group = @($_.Group)
    $matching = @($group | Where-Object status -EQ 'MATCH')
    $failing = @($group | Where-Object status -NE 'MATCH')
    [pscustomobject]@{
        entry = $_.Name
        any_candidate_matches = ($matching.Count -gt 0)
        has_complete_matching_batch = (@($matching | Where-Object complete_batch_match).Count -gt 0)
        has_conflicting_candidate_results = ($matching.Count -gt 0 -and $failing.Count -gt 0)
        matching_batches = @($matching | ForEach-Object batch | Sort-Object -Unique)
        observations = $group
    }
})
$anyMatches = @($classes | Where-Object any_candidate_matches | ForEach-Object entry)
$fullMatches = @($classes | Where-Object has_complete_matching_batch | ForEach-Object entry)
if ($summary.selected_batches -ne $batchRows.Count -or $summary.matched_batches -ne @($batchRows | Where-Object status -EQ 'STRUCTURAL_MATCH').Count -or $summary.unique_structurally_matched_classes -ne $fullMatches.Count) { throw 'Run summary counts disagree with checked batch reports.' }
$delta = $null
if ($BaselineLedger) {
    $baselinePath = (Resolve-Path -LiteralPath $BaselineLedger).Path
    Assert-Child $baselinePath $workspace
    $baseline = Read-Json $baselinePath
    if ($baseline.schema -ne 'original-roundtrip-ledger-v1' -or $baseline.original_jar_sha256 -cne $originalHash -or $baseline.oracle_sha256 -cne $oracleHash) { throw 'Baseline ledger original or oracle differs.' }
    $baselineMatches = @($baseline.structurally_matched_entries_any_batch)
    if ($baselineMatches.Count -ne $baseline.unique_structurally_matched_classes_any_batch -or @($baselineMatches | Sort-Object -Unique -CaseSensitive).Count -ne $baselineMatches.Count) { throw 'Invalid baseline ledger counts.' }
    $currentEntries = @($classes | ForEach-Object entry)
    $delta = [ordered]@{
        baseline = [IO.Path]::GetRelativePath($workspace, $baselinePath).Replace('\', '/')
        baseline_sha256 = Get-Sha $baselinePath
        newly_matched_entries = @($anyMatches | Where-Object { $_ -cnotin $baselineMatches })
        previously_matched_entries_now_failing = @($baselineMatches | Where-Object { $_ -cin $currentEntries -and $_ -cnotin $anyMatches })
        previously_matched_entries_not_selected = @($baselineMatches | Where-Object { $_ -cnotin $currentEntries })
        note = 'Entry identity comparison within these runs only. A narrower selection is reported separately from a failing recheck; these are not whole-client completion percentages.'
    }
}
$result = [ordered]@{
    schema = 'original-roundtrip-ledger-v1'
    original_jar_sha256 = $originalHash; oracle_sha256 = $oracleHash
    run = [IO.Path]::GetRelativePath($workspace, $run).Replace('\', '/')
    summary_sha256 = Get-Sha $summaryPath
    toolchain_sha256 = $toolchainHash
    selected_batches = $batchRows.Count
    complete_matching_batches = @($batchRows | Where-Object status -EQ 'STRUCTURAL_MATCH').Count
    unique_structurally_matched_classes_complete_batches = $fullMatches.Count
    unique_structurally_matched_classes_any_batch = $anyMatches.Count
    structurally_matched_entries_complete_batches = $fullMatches
    structurally_matched_entries_any_batch = $anyMatches
    entries_with_conflicting_candidate_results = @($classes | Where-Object has_conflicting_candidate_results | ForEach-Object entry)
    batches = @($batchRows.ToArray()); classes = $classes; delta = $delta
    verified_current_input_files = $hashes.Count
    whole_client_parity = $false; runtime_tested = $false; source_text_identity_proven = $false
    limits = 'Scoped aggregation of unchanged strict-oracle reports and hashed inputs/classes. Any-batch MATCH is evidence for that candidate only. Other candidates for the same class may still fail; complete batch counts remain separate. No runtime, full JVM verification, source text identity, or raw class byte identity claim.'
}
[void](New-Item -ItemType Directory -Force -Path (Split-Path -Parent $output))
[IO.File]::WriteAllText($output, ($result | ConvertTo-Json -Depth 20) + "`n", [Text.UTF8Encoding]::new($false))
Write-Output "Ledger: $output; complete-batch matches=$($fullMatches.Count); individual matches=$($anyMatches.Count)"
