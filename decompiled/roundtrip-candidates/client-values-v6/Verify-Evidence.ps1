$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$own = 'decompiled/roundtrip-candidates/client-values-v6'
$final = "$own/evidence/trials/03-final-complete"
function Hash-Bytes([byte[]]$Bytes) {
    [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant()
}
function Read-ZipHashes([string]$Path) {
    $zip = [IO.Compression.ZipFile]::OpenRead((Join-Path $PWD $Path))
    try {
        $map = @{}
        foreach ($entry in $zip.Entries) {
            if ($map.ContainsKey($entry.FullName)) { throw "Duplicate ZIP entry $($entry.FullName)" }
            if ($entry.FullName -notmatch '^[A-Za-z0-9_$/.-]+\.class$' -or $entry.FullName -match '(^|/)\.\.(/|$)') { throw "Unsafe/nonclass output $($entry.FullName)" }
            $stream = $entry.Open()
            try { $memory = [IO.MemoryStream]::new(); $stream.CopyTo($memory); $bytes = $memory.ToArray(); $memory.Dispose() }
            finally { $stream.Dispose() }
            $map[$entry.FullName] = Hash-Bytes $bytes
        }
        return $map
    }
    finally { $zip.Dispose() }
}
$observations = [Collections.Generic.List[object]]::new()
foreach ($trial in @('01-raw-jdk17','02-source-structure','03-final-complete')) {
    $dir = "$own/evidence/trials/$trial"
    $report = Get-Content "$dir/class-equivalence.json" -Raw | ConvertFrom-Json
    $hashes = Read-ZipHashes "$dir/emitted-classes.zip"
    if ($hashes.Count -ne $report.selected) { throw 'Compiler output coverage mismatch' }
    foreach ($row in $report.results) {
        if ($hashes[$row.entry] -ne $row.recompiled_sha256) { throw "Compiler archive/report hash mismatch: $($row.entry)" }
    }
    $compile = Get-Content "$dir/compile.invocation.json" -Raw | ConvertFrom-Json
    $strict = Get-Content "$dir/strict.invocation.json" -Raw | ConvertFrom-Json
    if ($compile.exit -ne 0 -or $strict.exit -ne 1) { throw 'Unexpected retained failure receipt' }
    $observations.Add([ordered]@{ scope = $trial; emitted = $hashes.Count; matched = $report.matched; mismatched = $report.mismatched; retainedFailures = $true; archiveReportHashesAgree = $true })
}
$report = Get-Content "$final/adapted-equivalence.json" -Raw | ConvertFrom-Json
$adapted = Read-ZipHashes "$final/adapted-classes.zip"
if (-not $report.selected_scope_matches -or $report.selected -ne 12 -or $report.matched -ne 12 -or $report.mismatched -ne 0 -or $report.unresolved -ne 0 -or $report.errors.Count -ne 0 -or $adapted.Count -ne 12) { throw 'Final strict gate incomplete' }
foreach ($row in $report.results) { if ($adapted[$row.entry] -ne $row.recompiled_sha256 -or $row.status -ne 'MATCH') { throw 'Final archive mismatch' } }
$pruner = Get-Content "$final/pruner-report.json" -Raw | ConvertFrom-Json
$raw = Read-ZipHashes "$final/emitted-classes.zip"
foreach ($stage in $pruner.classes) {
    if ($stage.input_sha256 -ne $raw[$stage.entry] -or $stage.output_sha256 -ne $adapted[$stage.entry] -or -not $stage.only_stackmap_attribute_bytes_and_lengths_changed) { throw 'Candidate-only frame chain broken' }
}
$closures = @(Get-Content "$own/evidence/source-closures.json" -Raw | ConvertFrom-Json)
if ($closures.Count -ne 10) { throw 'Source closure count' }
foreach ($source in $closures) {
    $h = (Get-FileHash -LiteralPath $source.source -Algorithm SHA256).Hash.ToLowerInvariant()
    $snapshot = (Get-FileHash -LiteralPath $source.finalCompilerSnapshot -Algorithm SHA256).Hash.ToLowerInvariant()
    if ($h -ne $source.sha256 -or $h -ne $snapshot -or -not $source.completeAdaptedPipeline) { throw 'Source snapshot/closure mismatch' }
}
$original = [IO.Compression.ZipFile]::OpenRead((Join-Path $PWD 'lunar-original.jar'))
try {
    $selection = Get-Content "$own/selection.json" -Raw | ConvertFrom-Json
    foreach ($source in $selection.sources) {
        $stem = $source.entry.Substring(0, $source.entry.Length - 6)
        $actual = @($original.Entries | Where-Object { $_.FullName -eq $source.entry -or ($_.FullName.StartsWith($stem + '$') -and $_.FullName.EndsWith('.class')) } | Sort-Object FullName)
        $expected = @($source.closure | Sort-Object entry)
        if ($actual.Count -ne $expected.Count) { throw 'Original nested closure coverage' }
        for ($i = 0; $i -lt $actual.Count; $i++) {
            if ($actual[$i].FullName -ne $expected[$i].entry) { throw 'Original closure names differ' }
            $stream = $actual[$i].Open()
            try { $memory = [IO.MemoryStream]::new(); $stream.CopyTo($memory); $bytes = $memory.ToArray(); $memory.Dispose() }
            finally { $stream.Dispose() }
            if ((Hash-Bytes $bytes) -ne $expected[$i].sha256) { throw 'Original entry hash mismatch' }
            $finalRow = @($report.results | Where-Object entry -EQ $expected[$i].entry)
            if ($finalRow.Count -ne 1 -or $finalRow[0].original_sha256 -ne $expected[$i].sha256) { throw 'Original/report identity mismatch' }
        }
    }
}
finally { $original.Dispose() }
$before = Get-Content "$own/evidence/protected-before.json" -Raw | ConvertFrom-Json -AsHashtable
foreach ($p in $before.Keys) {
    if ((Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() -ne $before[$p]) { throw "Protected input drift: $p" }
}
$toolHashes = Read-ZipHashes "$final/pruner-classes.zip"
if ($toolHashes.Count -lt 1) { throw 'Missing helper tool archive' }
$chain = Get-Content "$own/evidence/chain.json" -Raw | ConvertFrom-Json
foreach ($toolClass in $chain.prunerClasses) {
    $entry = $toolClass.path.Substring('fabric-mod/build/client-values-v6-final/tool-classes/'.Length)
    if ($toolHashes[$entry] -ne $toolClass.sha256) { throw 'Helper class archive/compile chain mismatch' }
}
$result = [ordered]@{
    schema = 'client-values-v6-independent-evidence-readback-v1'
    implementation = 'PowerShell/.NET ZipArchive and SHA256 independent of workflow ZIP parser'
    noTargetLoadingOrExecution = $true
    noCompilerTransformationOrOracleReplay = $true
    allChecksPass = $true
    sourceUnits = $closures.Count
    completeOrdinarySourceUnits = @($closures | Where-Object completeOrdinary).Count
    finalSelected = $report.selected
    finalMatched = $report.matched
    changedClassCount = @($pruner.classes | Where-Object { $_.input_sha256 -ne $_.output_sha256 }).Count
    protectedInputsChecked = $before.Count
    toolClassesArchived = $toolHashes.Count
    originalAndCandidateClosuresComplete = $true
    observations = $observations.ToArray()
}
[IO.File]::WriteAllText((Join-Path $PWD "$own/evidence/evidence-readback.json"), ($result | ConvertTo-Json -Depth 15) + "`n", [Text.UTF8Encoding]::new($false))
$result | ConvertTo-Json -Depth 15
