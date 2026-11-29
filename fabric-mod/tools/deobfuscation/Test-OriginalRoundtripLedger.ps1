param(
    [Parameter(Mandatory = $true)][string]$RunDirectory,
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..')
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$sourceRun = (Resolve-Path -LiteralPath $RunDirectory).Path
$ledgerTool = Join-Path $PSScriptRoot 'New-OriginalRoundtripLedger.ps1'
$root = Join-Path $workspace ('fabric-mod/build/deobfuscation/ledger-checks-' + [Guid]::NewGuid().ToString('N').Substring(0, 8))
[void](New-Item -ItemType Directory -Path $root)
$baseline = Join-Path $root 'baseline.json'
& $ledgerTool -WorkspaceRoot $workspace -RunDirectory $sourceRun -OutputFile $baseline
$baselineData = Get-Content -LiteralPath $baseline -Raw | ConvertFrom-Json
$tests = [Collections.Generic.List[object]]::new()
function Save-Json([object]$Value, [string]$Path) {
    [IO.File]::WriteAllText($Path, ($Value | ConvertTo-Json -Depth 30) + "`n", [Text.UTF8Encoding]::new($false))
}
function Copy-Run([string]$Name) {
    $path = Join-Path $root $Name
    [void](New-Item -ItemType Directory -Path $path)
    Copy-Item -LiteralPath (Join-Path $sourceRun 'summary.json') -Destination $path
    $data = Get-Content -LiteralPath (Join-Path $sourceRun 'summary.json') -Raw | ConvertFrom-Json
    foreach ($batch in $data.batches) {
        $directory = Join-Path $path $batch.batch
        [void](New-Item -ItemType Directory -Path $directory)
        foreach ($file in @('report.json', 'class-equivalence.json', 'classes')) {
            $inputPath = Join-Path (Join-Path $sourceRun $batch.batch) $file
            if (Test-Path -LiteralPath $inputPath) { Copy-Item -LiteralPath $inputPath -Destination $directory -Recurse }
        }
    }
    return $path
}
function Expect-Rejected([string]$Name, [scriptblock]$Action) {
    $rejected = $false
    try { & $Action | Out-Null } catch { $rejected = $true }
    if (-not $rejected) { throw "Expected rejection: $Name" }
    $tests.Add([pscustomobject]@{ name = $Name; passed = $true })
}

$samePath = Join-Path $root 'same.json'
& $ledgerTool -WorkspaceRoot $workspace -RunDirectory $sourceRun -OutputFile $samePath -BaselineLedger $baseline
$same = Get-Content -LiteralPath $samePath -Raw | ConvertFrom-Json
if (@($same.delta.newly_matched_entries).Count -ne 0 -or @($same.delta.previously_matched_entries_now_failing).Count -ne 0 -or @($same.delta.previously_matched_entries_not_selected).Count -ne 0) { throw 'Identical runs produced a progress delta.' }
$tests.Add([pscustomobject]@{ name = 'identical runs have no progress delta'; passed = $true })
Expect-Rejected 'existing output is preserved' { & $ledgerTool -WorkspaceRoot $workspace -RunDirectory $sourceRun -OutputFile $samePath }

$fixture = Copy-Run 'duplicate'
$summaryPath = Join-Path $fixture 'summary.json'
$summary = Get-Content -LiteralPath $summaryPath -Raw | ConvertFrom-Json
$firstPassing = @($summary.batches | Where-Object status -EQ 'STRUCTURAL_MATCH')[0]
$duplicateName = $firstPassing.batch + '-duplicate'
Copy-Item -LiteralPath (Join-Path $fixture $firstPassing.batch) -Destination (Join-Path $fixture $duplicateName) -Recurse
$duplicateReportPath = Join-Path (Join-Path $fixture $duplicateName) 'report.json'
$duplicateReport = Get-Content -LiteralPath $duplicateReportPath -Raw | ConvertFrom-Json
$duplicateReport.batch = $duplicateName
Save-Json $duplicateReport $duplicateReportPath
$duplicateRow = $firstPassing | ConvertTo-Json -Depth 20 | ConvertFrom-Json
$duplicateRow.batch = $duplicateName
$duplicateRow.report = "$duplicateName/report.json"
$summary.batches = @($summary.batches) + @($duplicateRow)
$summary.selected_batches++
$summary.matched_batches++
Save-Json $summary $summaryPath
$dedupPath = Join-Path $root 'dedup.json'
& $ledgerTool -WorkspaceRoot $workspace -RunDirectory $fixture -OutputFile $dedupPath -BaselineLedger $baseline
$dedup = Get-Content -LiteralPath $dedupPath -Raw | ConvertFrom-Json
if ($dedup.unique_structurally_matched_classes_any_batch -ne $baselineData.unique_structurally_matched_classes_any_batch -or $dedup.unique_structurally_matched_classes_complete_batches -ne $baselineData.unique_structurally_matched_classes_complete_batches -or @($dedup.delta.newly_matched_entries).Count -ne 0) { throw 'Duplicate batch inflated class progress.' }
$tests.Add([pscustomobject]@{ name = 'duplicate complete batch does not inflate distinct classes'; passed = $true })

$fixture = Copy-Run 'narrowed'
$summaryPath = Join-Path $fixture 'summary.json'
$summary = Get-Content -LiteralPath $summaryPath -Raw | ConvertFrom-Json
$firstPassing = @($summary.batches | Where-Object status -EQ 'STRUCTURAL_MATCH')[0]
$report = Get-Content -LiteralPath (Join-Path (Join-Path $fixture $firstPassing.batch) 'class-equivalence.json') -Raw | ConvertFrom-Json
$summary.batches = @($firstPassing)
$summary.selected_batches = 1
$summary.matched_batches = 1
$summary.all_selected_batches_match = $true
$summary.unique_structurally_matched_classes = @($report.results).Count
$summary.structurally_matched_entries = @($report.results | ForEach-Object entry)
Save-Json $summary $summaryPath
$narrowedPath = Join-Path $root 'narrowed.json'
& $ledgerTool -WorkspaceRoot $workspace -RunDirectory $fixture -OutputFile $narrowedPath -BaselineLedger $baseline
$narrowed = Get-Content -LiteralPath $narrowedPath -Raw | ConvertFrom-Json
if (@($narrowed.delta.newly_matched_entries).Count -ne 0 -or @($narrowed.delta.previously_matched_entries_now_failing).Count -ne 0 -or @($narrowed.delta.previously_matched_entries_not_selected).Count -ne ($baselineData.unique_structurally_matched_classes_any_batch - @($report.results).Count)) { throw 'Narrowed scope was mistaken for progress or regression.' }
$tests.Add([pscustomobject]@{ name = 'narrower selection is distinct from failing recheck'; passed = $true })

$fixture = Copy-Run 'changed-input'
$reportPath = Join-Path (Join-Path $fixture $firstPassing.batch) 'report.json'
$report = Get-Content -LiteralPath $reportPath -Raw | ConvertFrom-Json
$report.inputs[0].sha256 = ('0' * 64)
Save-Json $report $reportPath
Expect-Rejected 'changed recorded source input' { & $ledgerTool -WorkspaceRoot $workspace -RunDirectory $fixture -OutputFile (Join-Path $root 'bad-input.json') }

$fixture = Copy-Run 'changed-class'
$classPath = (Get-ChildItem -LiteralPath (Join-Path (Join-Path $fixture $firstPassing.batch) 'classes') -File -Recurse -Filter '*.class' | Select-Object -First 1).FullName
$bytes = [IO.File]::ReadAllBytes($classPath)
$bytes[$bytes.Length - 1] = $bytes[$bytes.Length - 1] -bxor 1
[IO.File]::WriteAllBytes($classPath, $bytes)
Expect-Rejected 'changed generated class' { & $ledgerTool -WorkspaceRoot $workspace -RunDirectory $fixture -OutputFile (Join-Path $root 'bad-class.json') }

$fixture = Copy-Run 'failed-success-exit'
$summaryPath = Join-Path $fixture 'summary.json'
$summary = Get-Content -LiteralPath $summaryPath -Raw | ConvertFrom-Json
(@($summary.batches | Where-Object status -EQ 'STRUCTURAL_MATCH')[0]).process_exit = 1
Save-Json $summary $summaryPath
Expect-Rejected 'nonzero process exit on claimed complete success' { & $ledgerTool -WorkspaceRoot $workspace -RunDirectory $fixture -OutputFile (Join-Path $root 'bad-exit.json') }

$fixture = Copy-Run 'incorrect-count'
$summaryPath = Join-Path $fixture 'summary.json'
$summary = Get-Content -LiteralPath $summaryPath -Raw | ConvertFrom-Json
$summary.unique_structurally_matched_classes++
Save-Json $summary $summaryPath
Expect-Rejected 'inflated summary total' { & $ledgerTool -WorkspaceRoot $workspace -RunDirectory $fixture -OutputFile (Join-Path $root 'bad-count.json') }

$result = [ordered]@{ schema = 'original-roundtrip-ledger-checks-v1'; passed = $tests.Count; tests = @($tests.ToArray()); original_jar_sha256 = $baselineData.original_jar_sha256; whole_client_parity = $false; fixture_note = 'Modified report/class copies are isolated test inputs below build, never actual source or original archive.' }
Save-Json $result (Join-Path $root 'checks.json')
Write-Output "Ledger checks: $($tests.Count) passed; $root"
