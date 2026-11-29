param(
    [Parameter(Mandatory = $true)][string[]]$Report,
    [Parameter(Mandatory = $true)][string]$OutputDirectory,
    [string]$WorkspaceRoot = (Join-Path $PSScriptRoot '..\..\..')
)

$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$workspace = (Resolve-Path -LiteralPath $WorkspaceRoot).Path
$build = Join-Path $workspace 'fabric-mod/build'
$output = [IO.Path]::GetFullPath($OutputDirectory)
function Assert-Below([string]$Path, [string]$Root) {
    if (-not $Path.StartsWith($Root.TrimEnd('\', '/') + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) { throw 'Path is outside its permitted root.' }
    for ($p = $Path; $p -and $p.Length -ge $Root.Length; $p = Split-Path -Parent $p) {
        if ((Test-Path -LiteralPath $p) -and ((Get-Item -LiteralPath $p -Force).Attributes -band [IO.FileAttributes]::ReparsePoint)) { throw 'Reparse points are not permitted.' }
    }
}
function Read-Json([string]$Path) { Get-Content -LiteralPath $Path -Raw | ConvertFrom-Json }
function Get-Sha([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Write-Json([string]$Path, $Value) { [IO.File]::WriteAllText($Path, ($Value | ConvertTo-Json -Depth 40) + "`n", [Text.UTF8Encoding]::new($false)) }
Assert-Below $output $build
if (Test-Path -LiteralPath $output) { throw 'Choose a new import directory.' }
if ($Report.Count -lt 1 -or $Report.Count -gt 64) { throw 'Select between one and 64 existing reports.' }
$originalHash = Get-Sha (Join-Path $workspace 'lunar-original.jar')
$oracleHash = Get-Sha (Join-Path $PSScriptRoot 'RecoveredClassVerifier.java')
$names = [Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
$items = [Collections.Generic.List[object]]::new()
foreach ($reportName in $Report) {
    $file = (Resolve-Path -LiteralPath $reportName).Path
    Assert-Below $file $build
    $directory = Split-Path -Parent $file
    if ($output.StartsWith($directory + '\', [StringComparison]::OrdinalIgnoreCase) -or $directory.StartsWith($output + '\', [StringComparison]::OrdinalIgnoreCase)) { throw 'Import must be disjoint from saved measurements.' }
    if ((Split-Path -Leaf $file) -cne 'report.json') { throw 'Select an original coordinator report.json.' }
    $data = Read-Json $file
    if ($data.schema -cne 'original-roundtrip-result-v1' -or $data.batch -cnotmatch '^[a-z][a-z0-9-]{0,63}$' -or -not $names.Add($data.batch)) { throw 'Invalid or repeated batch.' }
    if ($data.original_jar_sha256 -cne $originalHash -or $data.classfile_rewriting -ne $false -or $data.runtime_tested -ne $false -or $data.whole_client_parity -ne $false) { throw 'Only ordinary source coordinator results for this original JAR may be imported.' }
    if ($data.status -notin @('STRUCTURAL_MATCH', 'VERIFICATION_FAILED', 'COMPILE_FAILED')) { throw 'Import requires a completed compile measurement.' }
    $manifestName = "fabric-mod/tools/deobfuscation/roundtrip-batches/$($data.batch).json"
    $manifestRecord = @($data.inputs | Where-Object path -CEQ $manifestName)
    if ($manifestRecord.Count -ne 1 -or $manifestRecord[0].sha256 -cne (Get-Sha (Join-Path $workspace $manifestName))) { throw 'Registered manifest differs from the saved measurement.' }
    $oracleRecord = @($data.inputs | Where-Object path -CEQ 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
    if ($oracleRecord.Count -ne 1 -or $oracleRecord[0].sha256 -cne $oracleHash) { throw 'Strict oracle identity differs.' }
    $generated = @($data.generated_class_entries)
    $actual = @(if (Test-Path -LiteralPath (Join-Path $directory 'classes')) {
        Get-ChildItem -LiteralPath (Join-Path $directory 'classes') -File -Recurse -Filter '*.class' | ForEach-Object { [IO.Path]::GetRelativePath((Join-Path $directory 'classes'), $_.FullName).Replace('\', '/') }
    })
    if ($actual.Count -ne $generated.Count -or @($generated | Sort-Object -Unique -CaseSensitive).Count -ne $generated.Count -or @($actual | Where-Object { $_ -cnotin $generated }).Count -gt 0) { throw 'Entire generated class inventory differs.' }
    if ($data.status -eq 'COMPILE_FAILED' -and ($data.compile_exit -eq 0 -or $generated.Count -ne 0)) { throw 'Failed compilation with partial classes is not imported.' }
    if ($data.status -ne 'COMPILE_FAILED' -and ($data.compile_exit -ne 0 -or $generated.Count -eq 0 -or -not (Test-Path -LiteralPath (Join-Path $directory 'class-equivalence.json')))) { throw 'Compared batch is incomplete.' }
    $items.Add([pscustomobject]@{ directory = $directory; data = $data })
}
[void](New-Item -ItemType Directory -Path $output)
$inventory = [Collections.Generic.List[object]]::new()
$batches = [Collections.Generic.List[object]]::new()
$completeEntries = [Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($item in $items) {
    $data = $item.data
    $destination = Join-Path $output $data.batch
    [void](New-Item -ItemType Directory -Path $destination)
    $files = @('report.json', 'compile.log', 'javac-version.log', 'compiler.args', 'class-equivalence.json')
    $files += @($data.generated_class_entries | ForEach-Object { "classes/$_" })
    foreach ($relative in $files) {
        $source = [IO.Path]::GetFullPath((Join-Path $item.directory $relative))
        Assert-Below $source $item.directory
        if (-not (Test-Path -LiteralPath $source -PathType Leaf)) {
            if ($relative -eq 'report.json' -or $relative.StartsWith('classes/')) { throw 'Required measurement file is absent.' }
            continue
        }
        $hash = Get-Sha $source
        $target = [IO.Path]::GetFullPath((Join-Path $destination $relative))
        Assert-Below $target $destination
        [void](New-Item -ItemType Directory -Force -Path (Split-Path -Parent $target))
        [IO.File]::Copy($source, $target, $false)
        if ((Get-Sha $target) -cne $hash -or (Get-Sha $source) -cne $hash) { throw 'A measurement changed while being copied.' }
        $inventory.Add([pscustomobject]@{ source = [IO.Path]::GetRelativePath($workspace, $source).Replace('\', '/'); imported = [IO.Path]::GetRelativePath($output, $target).Replace('\', '/'); sha256 = $hash })
    }
    if ($data.status -eq 'STRUCTURAL_MATCH') { foreach ($entry in $data.generated_class_entries) { [void]$completeEntries.Add($entry) } }
    $batches.Add([pscustomobject]@{ batch = $data.batch; status = $data.status; process_exit = $(if ($data.status -eq 'STRUCTURAL_MATCH') { 0 } else { 1 }); source_report = [IO.Path]::GetRelativePath($workspace, (Join-Path $item.directory 'report.json')).Replace('\', '/') })
}
$summary = [ordered]@{
    schema = 'original-roundtrip-run-v1'; evidence_origin = 'imported-unchanged-saved-coordinator-reports'
    source_compilation_repeated = $false; oracle_execution_repeated = $false
    selected_batches = $batches.Count; matched_batches = @($batches | Where-Object status -EQ 'STRUCTURAL_MATCH').Count
    unique_structurally_matched_classes = $completeEntries.Count; original_jar_sha256 = @($originalHash)
    whole_client_parity = $false; runtime_tested = $false; batches = @($batches.ToArray())
}
Write-Json (Join-Path $output 'summary.json') $summary
# This validator rehashes current source inputs, every copied generated class and
# original class, the oracle and the summary. No compiler or target code runs.
& (Join-Path $PSScriptRoot 'New-OriginalRoundtripLedger.ps1') -RunDirectory $output -OutputFile (Join-Path $output 'ledger.json') -WorkspaceRoot $workspace
if (-not (Test-Path -LiteralPath (Join-Path $output 'ledger.json'))) { throw 'Imported measurements did not validate.' }
foreach ($record in $inventory) {
    if ((Get-Sha (Join-Path $workspace $record.source)) -cne $record.sha256 -or (Get-Sha (Join-Path $output $record.imported)) -cne $record.sha256) { throw 'Measurement changed during validation.' }
}
Write-Json (Join-Path $output 'import-provenance.json') ([ordered]@{
    schema = 'original-roundtrip-report-import-v1'; validation = 'CURRENT_INPUT_AND_OUTPUT_HASHES_CHECKED'
    importer_sha256 = Get-Sha $PSCommandPath; validator_sha256 = Get-Sha (Join-Path $PSScriptRoot 'New-OriginalRoundtripLedger.ps1')
    original_jar_sha256 = $originalHash; oracle_sha256 = $oracleHash
    source_compilation_repeated = $false; oracle_execution_repeated = $false
    whole_client_parity = $false; runtime_tested = $false; files = @($inventory.ToArray())
})
Write-Output "Imported and checked $($batches.Count) saved measurements without recompiling: $output"
