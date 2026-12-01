$ErrorActionPreference = 'Stop'
$taskRoot = (Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$taskEvidence = Join-Path $PSScriptRoot 'evidence'
New-Item -ItemType Directory -Force -Path $taskEvidence | Out-Null
Add-Type -AssemblyName System.IO.Compression.FileSystem
$taskOwner = 'com/moonsworth/lunar/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI'
$taskScan = [System.Collections.Generic.List[object]]::new()
$taskArchives = [System.Collections.Generic.List[System.IO.FileInfo]]::new()
$taskArchives.Add((Get-Item -LiteralPath (Join-Path $taskRoot 'lunar-original.jar')))
foreach ($taskBase in @('decompiled', 'fabric-mod', 'build', 'ui-recovery/inputs')) {
    $taskPath = Join-Path $taskRoot $taskBase
    if (Test-Path -LiteralPath $taskPath) {
        foreach ($taskFile in Get-ChildItem -LiteralPath $taskPath -File -Recurse | Where-Object { $_.Extension -in @('.jar', '.zip') }) {
            $taskArchives.Add($taskFile)
        }
    }
}
foreach ($taskFile in $taskArchives) {
    $taskArchive = $null
    try {
        $taskArchive = [System.IO.Compression.ZipFile]::OpenRead($taskFile.FullName)
        $taskNames = @($taskArchive.Entries | ForEach-Object FullName)
        $taskSelected = @($taskNames | Where-Object { $_ -eq ($taskOwner + '.class') -or $_.StartsWith($taskOwner + '$') })
        $taskGenesis = @($taskNames | Where-Object { $_.StartsWith('com/moonsworth/lunar/genesis/') -and $_.EndsWith('.class') })
        $taskRow = [ordered]@{
            path = [System.IO.Path]::GetRelativePath($taskRoot, $taskFile.FullName).Replace('\', '/')
            bytes = $taskFile.Length
            entries = $taskNames.Count
            selected_owner_closure_entries = $taskSelected
            genesis_class_entries = $taskGenesis
            error = $null
        }
        if ($taskSelected.Count -gt 0 -or $taskGenesis.Count -gt 0 -or $taskFile.Name -eq 'lunar-original.jar') {
            $taskRow.sha256 = (Get-FileHash -LiteralPath $taskFile.FullName -Algorithm SHA256).Hash.ToLowerInvariant()
        }
        $taskScan.Add($taskRow)
    } catch {
        $taskScan.Add([ordered]@{path=[System.IO.Path]::GetRelativePath($taskRoot,$taskFile.FullName).Replace('\','/');error=$_.Exception.Message})
    } finally {
        if ($null -ne $taskArchive) { $taskArchive.Dispose() }
    }
}
$taskScan | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $taskEvidence 'repository-archive-scan.json') -Encoding utf8
$taskPins = foreach ($taskRelative in @(
    'decompiled/agent45-wave2/README.md',
    'fabric-mod/docs/deobfuscation/README.md',
    'fabric-mod/docs/deobfuscation/CLASS-EQUIVALENCE.md',
    'fabric-mod/docs/deobfuscation/roundtrip/dependency-inputs-v5.md',
    'decompiled/genesis/com/moonsworth/lunar/genesis/Genesis.java',
    'decompiled/genesis/com/moonsworth/lunar/genesis/ClientGameBootstrap.java',
    'decompiled/genesis/com/moonsworth/lunar/genesis/OROIHROHIRIOOOCCICOOOICHRCOCHI.java',
    'decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-016.json',
    'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
)) {
    $taskFile = Get-Item -LiteralPath (Join-Path $taskRoot $taskRelative)
    [ordered]@{path=$taskRelative;bytes=$taskFile.Length;sha256=(Get-FileHash -LiteralPath $taskFile.FullName -Algorithm SHA256).Hash.ToLowerInvariant();timing='after orientation reads; before compiler trial'}
}
$taskPins | ConvertTo-Json -Depth 5 | Set-Content -LiteralPath (Join-Path $taskEvidence 'input-pins.json') -Encoding utf8
$taskSummary = [ordered]@{
    owner = $taskOwner
    scanned_archives = $taskScan.Count
    scan_errors = @($taskScan | Where-Object { $null -ne $_.error }).Count
    selected_archive_hits = @($taskScan | Where-Object { $_.selected_owner_closure_entries.Count -gt 0 })
    genesis_archive_hits = @($taskScan | Where-Object { $_.genesis_class_entries.Count -gt 0 })
    roots = @('lunar-original.jar','decompiled','fabric-mod','build','ui-recovery/inputs')
    limitations = 'Repository inputs only. ZIP/JAR central directories inspected; nested archives inside archives and files with other suffixes were not recursively unpacked. External donor paths were not accessed.'
}
$taskSummary | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $taskEvidence 'scan-summary.json') -Encoding utf8
$taskSummary | ConvertTo-Json -Depth 10
