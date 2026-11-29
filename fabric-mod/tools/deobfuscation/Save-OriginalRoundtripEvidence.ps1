param(
    [Parameter(Mandatory = $true)][string]$RunDirectory,
    [Parameter(Mandatory = $true)][string]$OutputDirectory,
    [string]$LedgerFile = '',
    [string]$BaselineLedgerFile = '',
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..')
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$run = (Resolve-Path -LiteralPath $RunDirectory).Path
$output = [IO.Path]::GetFullPath($OutputDirectory)
if (Test-Path -LiteralPath $output) { throw 'Choose a new evidence directory; existing output is never replaced.' }
$build = Join-Path $workspace 'fabric-mod/build'
if (-not $run.StartsWith($build + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) {
    throw 'Run directory must be below fabric-mod/build.'
}
$evidenceRoot = Join-Path $workspace 'fabric-mod/docs/deobfuscation/roundtrip/evidence'
if (-not $output.StartsWith($evidenceRoot + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) {
    throw 'Output must be a new directory below docs/deobfuscation/roundtrip/evidence.'
}
$summary = Get-Content -LiteralPath (Join-Path $run 'summary.json') -Raw | ConvertFrom-Json
if ($summary.schema -ne 'original-roundtrip-run-v1') { throw 'Unsupported run summary.' }
$originalHash = (Get-FileHash -LiteralPath (Join-Path $workspace 'lunar-original.jar') -Algorithm SHA256).Hash.ToLowerInvariant()
if (@($summary.original_jar_sha256).Count -ne 1 -or $summary.original_jar_sha256[0] -ne $originalHash) {
    throw 'Run original JAR identity differs from current original.'
}
if ($BaselineLedgerFile -and -not $LedgerFile) { throw 'A baseline ledger requires the current ledger.' }
if ($LedgerFile) {
    $ledger = Get-Content -LiteralPath $LedgerFile -Raw | ConvertFrom-Json
    $summaryHash = (Get-FileHash -LiteralPath (Join-Path $run 'summary.json') -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($ledger.schema -ne 'original-roundtrip-ledger-v1' -or $ledger.original_jar_sha256 -ne $originalHash -or $ledger.summary_sha256 -ne $summaryHash) { throw 'Ledger does not describe this run summary.' }
    if ($BaselineLedgerFile) {
        $baselineHash = (Get-FileHash -LiteralPath $BaselineLedgerFile -Algorithm SHA256).Hash.ToLowerInvariant()
        if ($null -eq $ledger.delta -or $ledger.delta.baseline_sha256 -ne $baselineHash) { throw 'Ledger baseline identity differs.' }
    }
}
[void](New-Item -ItemType Directory -Path $output)
$inventory = [Collections.Generic.List[object]]::new()
function Save-EvidenceFile([string]$Source, [string]$Relative, [switch]$CompactComparison) {
    $sourcePath = (Resolve-Path -LiteralPath $Source).Path
    $destination = Join-Path $output $Relative
    [void](New-Item -ItemType Directory -Force -Path (Split-Path -Parent $destination))
    if ($CompactComparison) {
        $data = Get-Content -LiteralPath $sourcePath -Raw | ConvertFrom-Json
        if ($data.original_jar_sha256 -ne $originalHash) { throw 'Comparison original JAR identity differs.' }
        # Keep every selected entry, hash, status and difference. Only the archive-wide
        # list outside this batch is omitted; original_only_count is retained.
        $data.PSObject.Properties.Remove('original_only')
        [IO.File]::WriteAllText($destination, ($data | ConvertTo-Json -Depth 100 -Compress) + "`n", [Text.UTF8Encoding]::new($false))
    } else {
        [IO.File]::Copy($sourcePath, $destination, $false)
    }
    $inventory.Add([pscustomobject]@{
        path = $Relative.Replace('\', '/')
        source = [IO.Path]::GetRelativePath($workspace, $sourcePath).Replace('\', '/')
        source_sha256 = (Get-FileHash -LiteralPath $sourcePath -Algorithm SHA256).Hash.ToLowerInvariant()
        saved_sha256 = (Get-FileHash -LiteralPath $destination -Algorithm SHA256).Hash.ToLowerInvariant()
        omitted_archive_wide_original_only_list = [bool]$CompactComparison
    })
}
Save-EvidenceFile (Join-Path $run 'summary.json') 'summary.json'
if (Test-Path -LiteralPath (Join-Path $run 'toolchain.json') -PathType Leaf) {
    Save-EvidenceFile (Join-Path $run 'toolchain.json') 'toolchain.json'
    Save-EvidenceFile (Join-Path $run 'runner-source/OriginalRoundtrip.java') 'runner-source/OriginalRoundtrip.java'
}
if ($LedgerFile) { Save-EvidenceFile $LedgerFile 'ledger.json' }
if ($BaselineLedgerFile) { Save-EvidenceFile $BaselineLedgerFile 'baseline-ledger.json' }
foreach ($batch in $summary.batches) {
    if ($batch.batch -notmatch '^[a-z][a-z0-9-]{0,63}$') { throw 'Invalid batch identity.' }
    $directory = Join-Path $run $batch.batch
    $reportPath = Join-Path $directory 'report.json'
    if (Test-Path -LiteralPath $reportPath -PathType Leaf) {
        $batchReport = Get-Content -LiteralPath $reportPath -Raw | ConvertFrom-Json
        $manifestRelative = "fabric-mod/tools/deobfuscation/roundtrip-batches/$($batch.batch).json"
        $manifestPath = Join-Path $workspace $manifestRelative
        $record = @($batchReport.inputs | Where-Object path -EQ $manifestRelative)
        $manifestHash = (Get-FileHash -LiteralPath $manifestPath -Algorithm SHA256).Hash.ToLowerInvariant()
        if ($record.Count -ne 1 -or $record[0].sha256 -ne $manifestHash) { throw 'Current manifest differs from recorded run input.' }
        Save-EvidenceFile $manifestPath "$($batch.batch)/manifest.json"
    }
    foreach ($name in @('report.json', 'compile.log', 'javac-version.log')) {
        $path = Join-Path $directory $name
        if (Test-Path -LiteralPath $path -PathType Leaf) { Save-EvidenceFile $path "$($batch.batch)/$name" }
    }
    $comparison = Join-Path $directory 'class-equivalence.json'
    if (Test-Path -LiteralPath $comparison -PathType Leaf) {
        Save-EvidenceFile $comparison "$($batch.batch)/class-equivalence.compact.json" -CompactComparison
    }
}
foreach ($name in @('canonical-d2-runtime.json', 'snapshot-d2-runtime.json', 'canonical-b6-runtime.json')) {
    Save-EvidenceFile (Join-Path $build "deobfuscation/roundtrip-agent-ui/$name") "ui/$name"
}
foreach ($name in @('actual-jdk8-final.json', 'actual-jdk25-final.json', 'self-test-jdk8-final.json', 'self-test-jdk25-final.json', 'cli-negative-checks.json', 'raw-source-compilation.json', 'final-validation.json')) {
    Save-EvidenceFile (Join-Path $build "deobfuscation/roundtrip-agent-enum-parity/$name") "enum-parity/$name"
}
$tools = @('OriginalRoundtrip.java', 'OriginalSourceCompiler.java', 'RecoveredClassVerifier.java', 'OriginalEnumParityChecks.java', 'Run-OriginalRoundtrip.ps1', 'Save-OriginalRoundtripEvidence.ps1', 'New-OriginalRoundtripLedger.ps1', 'Test-OriginalRoundtripLedger.ps1')
$tools += @('StackMapFrameAudit.java', 'SyntheticApiCompiler.java') | Where-Object { Test-Path -LiteralPath (Join-Path $PSScriptRoot $_) -PathType Leaf }
$toolHashes = @($tools | ForEach-Object {
    $path = Join-Path $PSScriptRoot $_
    [pscustomobject]@{ path = "fabric-mod/tools/deobfuscation/$_"; sha256 = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant() }
})
$toolHashes += @('ui-recovery/scripts/fidelity-check.mjs', 'ui-recovery/test/fidelity-check.test.mjs') | ForEach-Object {
    [pscustomobject]@{ path = $_; sha256 = (Get-FileHash -LiteralPath (Join-Path $workspace $_) -Algorithm SHA256).Hash.ToLowerInvariant() }
}
$index = [ordered]@{
    schema = 'original-roundtrip-evidence-v1'
    original_jar_sha256 = $originalHash
    original_run = [IO.Path]::GetRelativePath($workspace, $run).Replace('\', '/')
    whole_client_parity = $false
    source_text_identity_proven = $false
    limits = 'Historical scoped evidence; no whole-client or pixel/native equivalence claim. Build paths in copied reports describe the original run. Compile failures remain failures; individual class matches do not certify an entire failing batch.'
    tools = $toolHashes
    files = @($inventory.ToArray())
}
[IO.File]::WriteAllText((Join-Path $output 'index.json'), ($index | ConvertTo-Json -Depth 12) + "`n", [Text.UTF8Encoding]::new($false))
Write-Output "Saved $($inventory.Count) evidence files: $output"
