$ErrorActionPreference = 'Stop'
$repo = 'D:\projects\Lunar-client-crack'
$taskRel = 'decompiled/agent30-wave4/05-glow-coloredfire'
$buildRel = 'fabric-mod/build/agent30-wave4/05-glow-coloredfire'
$task = Join-Path $repo ($taskRel.Replace('/', '\'))
$build = Join-Path $repo ($buildRel.Replace('/', '\'))
$inventoryPath = Join-Path $task 'inventory.json'
$resultPath = Join-Path $task 'result.json'
$sealDir = Join-Path $task 'evidence\seal-run'
$tool = Join-Path $repo 'fabric-mod\tools\deobfuscation\VerifyRecoverySeal.cjs'
$node = (Get-Command node).Source
New-Item -ItemType Directory -Force -Path $sealDir | Out-Null

function Write-Utf8($path, $text) {
    [IO.File]::WriteAllText($path, $text, [Text.UTF8Encoding]::new($false))
}
function Get-Ref($path) {
    $file = Get-Item -LiteralPath $path
    return [ordered]@{
        path = [IO.Path]::GetRelativePath($repo, $path).Replace('\', '/')
        bytes = $file.Length
        sha256 = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLower()
    }
}
function New-Inventory {
    $rows = @()
    foreach ($root in @($task, $build)) {
        if (-not (Test-Path -LiteralPath $root -PathType Container)) { throw "Missing owned root: $root" }
        foreach ($file in Get-ChildItem -LiteralPath $root -Recurse -File -Force | Sort-Object FullName) {
            if ($file.FullName -eq $inventoryPath) { continue }
            $rows += Get-Ref $file.FullName
        }
    }
    $bytes = [long](($rows | Measure-Object -Property bytes -Sum).Sum)
    $inventory = [ordered]@{
        schema = 'agent30-wave4-task05-complete-inventory-v1'
        owned_roots = @($taskRel, $buildRel)
        self_excluded = $true
        files = $rows
        fileCount = $rows.Count
        totalBytes = $bytes
    }
    Write-Utf8 $inventoryPath (($inventory | ConvertTo-Json -Depth 12) + "`n")
    return $inventory
}

$selection = Get-Content -LiteralPath (Join-Path $task 'selection.json') -Raw | ConvertFrom-Json
$strict = Get-Content -LiteralPath (Join-Path $task 'evidence\strict-release8\combined-summary.json') -Raw | ConvertFrom-Json
$scan = Get-Content -LiteralPath (Join-Path $task 'evidence\admission-scan\scan.json') -Raw | ConvertFrom-Json
$vfSummaryPath = Join-Path $task 'evidence\vineflower\summary.json'
if (-not (Test-Path -LiteralPath $vfSummaryPath)) { throw 'Vineflower summary is not complete yet.' }
$vf = Get-Content -LiteralPath $vfSummaryPath -Raw | ConvertFrom-Json
if ($vf.rows.Count -ne 6 -or @($vf.rows | Where-Object { $_.exit -ne 0 -or $_.sourceCount -lt 1 }).Count -ne 0) {
    throw 'Expected six successful, non-empty bounded Vineflower receipts.'
}
if ($strict.result -ne 'PASS_BOTH_UNCHANGED_VERIFIERS_MATCH_ALL_SIX') { throw 'Combined strict verification did not pass.' }
if ($scan.status -ne 'PASS_NO_SELECTED_ENTRY_OR_OWNER_OVERLAP' -or $scan.admission_chain.reconstructed_unique_class_identities -ne 705) {
    throw 'Admission/reservation reconciliation is incomplete or failed.'
}

$sealCommand = Join-Path $sealDir 'command.json'
$sealStdout = Join-Path $sealDir 'stdout.log'
$sealStderr = Join-Path $sealDir 'stderr.log'
Write-Utf8 $sealStdout ''
Write-Utf8 $sealStderr ''
$javaRows = @($selection.selected | ForEach-Object {
    [ordered]@{
        id = $_.id
        owner = $_.owner
        original_entry = $_.original.entry
        original_sha256 = $_.original.sha256
        source = $_.source
        compiler_output = $_.compiler_output
        compiler_receipt = $_.compiler_receipt
        strict_receipts = $_.strict_receipts
    }
})
$result = [ordered]@{
    schema = 'agent30-wave4-task05-result-v1'
    task = 5
    scope = '05-glow-coloredfire'
    status = 'QUALIFIED_6_ORDINARY_SINGLETON_OWNERS'
    baseline = [ordered]@{
        path = $selection.admissions.path
        sha256 = $selection.admissions.sha256
        ordinary = $selection.admissions.counts.ordinary
        adapted = $selection.admissions.counts.adapted
        union = $selection.admissions.counts.union
    }
    admission_reservation_scan = [ordered]@{
        path = 'decompiled/agent30-wave4/05-glow-coloredfire/evidence/admission-scan/scan.json'
        sha256 = (Get-FileHash (Join-Path $task 'evidence\admission-scan\scan.json') -Algorithm SHA256).Hash.ToLower()
        reconstructed_admitted_identities = $scan.admission_chain.reconstructed_unique_class_identities
        scanned_snapshot_files = $scan.snapshot_scan.file_count
        pending_entries = $scan.refreshed_reservations.pending_entries.Count
        reserved_owner_roots = $scan.refreshed_reservations.reserved_owner_roots.Count
        selected_overlap_count = 0
        status = $scan.status
    }
    selected_owners = $javaRows
    selected_owner_count = $javaRows.Count
    ordinary_identities = $javaRows.Count
    adapted_identities = 0
    original_jar_sha256 = $selection.original_jar.sha256
    source_supplier = 'decompiled/render-complete/readable; staged bytes unchanged'
    compiler = 'Temurin javac 17.0.19 --release 8 -proc:none -implicit:none; empty sourcepath; read-only original JAR classpath'
    decompiler = [ordered]@{
        tool = 'decompiled/tools/vineflower/vineflower-1.12.0.jar'
        sha256 = $vf.tool_sha256
        receipt = 'decompiled/agent30-wave4/05-glow-coloredfire/evidence/vineflower/summary.json'
        owner_runs = $vf.rows.Count
    }
    strict_gate = [ordered]@{
        status = $strict.result
        current = $strict.rows | Where-Object verifier -eq 'current'
        historical = $strict.rows | Where-Object verifier -eq 'historical'
        target_classes_loaded_or_executed = $false
    }
    rejected_probes = @(
        'Six generated-message sources: release-17 compilation failed on existing CFR-renamed methods/bridges; no output counted.',
        'Six release-17 OrBuilder probes: both unchanged strict gates rejected major version 61 versus original major version 52.',
        'Deliberately mutated classfile-major negative control: both unchanged verifiers rejected the class.'
    )
    seal = [ordered]@{
        tool = 'fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs'
        owned_roots = @($taskRel, $buildRel)
        inventory = 'decompiled/agent30-wave4/05-glow-coloredfire/inventory.json'
        final_verification = 'Run after final inventory regeneration; exact stdout is returned by this script.'
    }
    admissions_made = 0
    shared_edits = 0
    target_execution = 0
    network_or_installation = 0
    whole_client_readiness = 'UNKNOWN'
}
Write-Utf8 $resultPath (($result | ConvertTo-Json -Depth 24) + "`n")

$argv = @($tool, $repo, "$taskRel/inventory.json", $taskRel, $buildRel)
$receipt = [ordered]@{
    schema = 'agent30-wave4-task05-seal-command-v1'
    executable = (Get-Ref $node)
    arguments = $argv
    working_directory = $repo
    stdout = [IO.Path]::GetRelativePath($repo, $sealStdout).Replace('\', '/')
    stderr = [IO.Path]::GetRelativePath($repo, $sealStderr).Replace('\', '/')
    expected_exit_code = 0
    target_classes_loaded_or_executed = $false
}
Write-Utf8 $sealCommand (($receipt | ConvertTo-Json -Depth 12) + "`n")
[void](New-Inventory)

$output = @(& $node @argv 2> $sealStderr)
$exit = $LASTEXITCODE
Write-Utf8 $sealStdout (($output -join "`n") + "`n")
if ($exit -ne 0) { throw "Initial seal check failed with exit ${exit}: $($output -join ' ')" }
$seal = ($output -join "`n") | ConvertFrom-Json
 $sealText = ($seal | ConvertTo-Json -Depth 12) + "`n"
Write-Utf8 (Join-Path $sealDir 'seal.json') $sealText
Write-Utf8 (Join-Path $task 'evidence\seal.json') $sealText
$receipt.exit_code = $exit
$receipt.result = $seal
Write-Utf8 $sealCommand (($receipt | ConvertTo-Json -Depth 12) + "`n")
$result.seal['initial_result'] = $seal
$result.seal['receipt'] = 'decompiled/agent30-wave4/05-glow-coloredfire/evidence/seal-run/seal.json'
Write-Utf8 $resultPath (($result | ConvertTo-Json -Depth 24) + "`n")
[void](New-Inventory)

# Final check is deliberately last: its output is returned to the caller and no
# owned files are changed afterwards, so the inventory it verifies stays exact.
& $node @argv
if ($LASTEXITCODE -ne 0) { throw "Final seal check failed with exit $LASTEXITCODE" }
