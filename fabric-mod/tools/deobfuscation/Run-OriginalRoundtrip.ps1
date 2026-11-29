param(
    [Parameter(Mandatory = $true)]
    [string]$Java,

    [Parameter(Mandatory = $true)]
    [string]$Javac,

    [string]$Javac8 = '',
    [string]$Javac17 = '',
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..'),
    [string[]]$Batch = @(),
    [ValidateRange(1, 900)]
    [int]$TimeoutSeconds = 180
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$PSNativeCommandUseErrorActionPreference = $false
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$javaExecutable = (Resolve-Path -LiteralPath $Java).Path
$compilerExecutable = (Resolve-Path -LiteralPath $Javac).Path
$releaseCompilers = @{}
if ($Javac8) { $releaseCompilers[8] = (Resolve-Path -LiteralPath $Javac8).Path }
if ($Javac17) { $releaseCompilers[17] = (Resolve-Path -LiteralPath $Javac17).Path }
$manifestDirectory = Join-Path $workspace 'fabric-mod/tools/deobfuscation/roundtrip-batches'
$manifests = @(Get-ChildItem -LiteralPath $manifestDirectory -Filter '*.json' -File | Sort-Object Name)
if ($Batch.Count -gt 0) {
    foreach ($name in $Batch) {
        if ($name -notmatch '^[a-z][a-z0-9-]{0,63}$') { throw "Invalid batch name: $name" }
        if (-not ($manifests | Where-Object BaseName -EQ $name)) { throw "Unknown batch: $name" }
    }
    $manifests = @($manifests | Where-Object { $_.BaseName -in $Batch })
}
if ($manifests.Count -eq 0) { throw 'No batch manifests selected.' }

$runId = (Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + [Guid]::NewGuid().ToString('N').Substring(0, 8)
$runDirectory = Join-Path $workspace "fabric-mod/build/deobfuscation/original-roundtrip/$runId"
[void](New-Item -ItemType Directory -Path $runDirectory)
$toolClasses = Join-Path $runDirectory 'runner-classes'
[void](New-Item -ItemType Directory -Path $toolClasses)
$runnerCompiler = Join-Path (Split-Path -Parent $javaExecutable) ('javac' + [IO.Path]::GetExtension($javaExecutable))
if (-not (Test-Path -LiteralPath $runnerCompiler -PathType Leaf)) { throw 'Java must point to a full JDK 17+; javac is missing beside java.' }
$runnerSource = Join-Path $workspace 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
$runnerSourceHash = (Get-FileHash -LiteralPath $runnerSource -Algorithm SHA256).Hash.ToLowerInvariant()
$runnerScriptHash = (Get-FileHash -LiteralPath $PSCommandPath -Algorithm SHA256).Hash.ToLowerInvariant()
$sourceSnapshot = Join-Path $runDirectory 'runner-source'
[void](New-Item -ItemType Directory -Path $sourceSnapshot)
$sourceSnapshotFile = Join-Path $sourceSnapshot 'OriginalRoundtrip.java'
[IO.File]::Copy($runnerSource, $sourceSnapshotFile, $false)
if ((Get-FileHash -LiteralPath $sourceSnapshotFile -Algorithm SHA256).Hash.ToLowerInvariant() -ne $runnerSourceHash) { throw 'Runner source changed while snapshotting.' }
& $runnerCompiler -J-Xmx768m -proc:none -implicit:none -encoding UTF-8 -d $toolClasses $sourceSnapshotFile *> (Join-Path $runDirectory 'runner-compile.log')
if ($LASTEXITCODE -ne 0) { throw "Cannot compile runner; see $runDirectory/runner-compile.log" }
$toolchain = [ordered]@{
    schema = 'original-roundtrip-toolchain-v1'
    coordinator_source = 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'
    coordinator_source_sha256 = $runnerSourceHash
    coordinator_source_snapshot = 'runner-source/OriginalRoundtrip.java'
    runner_script_sha256 = $runnerScriptHash
    java_launcher_sha256 = (Get-FileHash -LiteralPath $javaExecutable -Algorithm SHA256).Hash.ToLowerInvariant()
    runner_javac_launcher_sha256 = (Get-FileHash -LiteralPath $runnerCompiler -Algorithm SHA256).Hash.ToLowerInvariant()
    coordinator_classes = @(Get-ChildItem -LiteralPath $toolClasses -Recurse -File -Filter '*.class' | Sort-Object FullName | ForEach-Object {
        [pscustomobject]@{ path = [IO.Path]::GetRelativePath($runDirectory, $_.FullName).Replace('\', '/'); sha256 = (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant() }
    })
    whole_client_parity = $false
}
[IO.File]::WriteAllText((Join-Path $runDirectory 'toolchain.json'), ($toolchain | ConvertTo-Json -Depth 12) + "`n", [Text.UTF8Encoding]::new($false))

$rows = [Collections.Generic.List[object]]::new()
$matchedEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$originalHashes = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
$failed = $false
foreach ($manifest in $manifests) {
    $name = $manifest.BaseName
    $batchManifest = Get-Content -LiteralPath $manifest.FullName -Raw | ConvertFrom-Json
    $selectedCompiler = $compilerExecutable
    if ($releaseCompilers.ContainsKey([int]$batchManifest.release)) { $selectedCompiler = $releaseCompilers[[int]$batchManifest.release] }
    $directory = Join-Path $runDirectory $name
    $launcherLog = Join-Path $runDirectory "$name-launcher.log"
    & $javaExecutable -Xmx768m -cp $toolClasses OriginalRoundtrip --workspace-root $workspace --manifest $manifest.FullName --output $directory --javac $selectedCompiler --timeout-seconds $TimeoutSeconds *> $launcherLog
    $processExit = $LASTEXITCODE
    $reportPath = Join-Path $directory 'report.json'
    $row = [ordered]@{ batch = $name; status = 'TOOL_ERROR'; process_exit = $processExit; report = "$name/report.json" }
    if (Test-Path -LiteralPath $reportPath -PathType Leaf) {
        $report = Get-Content -LiteralPath $reportPath -Raw | ConvertFrom-Json
        if ($report.schema -ne 'original-roundtrip-result-v1' -or $report.batch -ne $name) { throw "Unexpected report identity: $name" }
        $row.status = $report.status
        foreach ($property in @('compile_exit', 'verification_exit', 'selected', 'matched', 'mismatched', 'unresolved', 'original_missing', 'error')) {
            if ($null -ne $report.PSObject.Properties[$property]) { $row[$property] = $report.$property }
        }
        [void]$originalHashes.Add($report.original_jar_sha256)
        if ($report.status -ne 'STRUCTURAL_MATCH' -or $processExit -ne 0) { $failed = $true }
        $comparisonPath = Join-Path $directory 'class-equivalence.json'
        # Count only complete successful batches; partial verifier results remain in their reports.
        if ($report.status -eq 'STRUCTURAL_MATCH' -and $processExit -eq 0) {
            $comparison = Get-Content -LiteralPath $comparisonPath -Raw | ConvertFrom-Json
            foreach ($entry in $comparison.results) {
                if ($entry.status -eq 'MATCH') { [void]$matchedEntries.Add($entry.entry) }
            }
        }
    } else {
        $row.report = $null
        $failed = $true
    }
    $rows.Add([pscustomobject]$row)
    Write-Output "$name`: $($row.status)"
}
if ($originalHashes.Count -ne 1) { $failed = $true }
$toolSourcesUnchanged = ((Get-FileHash -LiteralPath $runnerSource -Algorithm SHA256).Hash.ToLowerInvariant() -eq $runnerSourceHash -and (Get-FileHash -LiteralPath $PSCommandPath -Algorithm SHA256).Hash.ToLowerInvariant() -eq $runnerScriptHash)
if (-not $toolSourcesUnchanged) { $failed = $true }
$summary = [ordered]@{
    schema = 'original-roundtrip-run-v1'
    original_jar_sha256 = @($originalHashes | Sort-Object)
    selected_batches = $rows.Count
    matched_batches = @($rows | Where-Object status -EQ 'STRUCTURAL_MATCH').Count
    all_selected_batches_match = (-not $failed)
    unique_structurally_matched_classes = $matchedEntries.Count
    structurally_matched_entries = @($matchedEntries | Sort-Object)
    tool_sources_unchanged = $toolSourcesUnchanged
    toolchain = 'toolchain.json'
    whole_client_parity = $false
    runtime_tested = $false
    source_text_identity_proven = $false
    batches = @($rows.ToArray())
}
$summaryPath = Join-Path $runDirectory 'summary.json'
[IO.File]::WriteAllText($summaryPath, ($summary | ConvertTo-Json -Depth 12) + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
Write-Output "Summary: $summaryPath"
if ($failed) { exit 1 }
exit 0
