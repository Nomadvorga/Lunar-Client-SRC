$ErrorActionPreference = 'Stop'
$repo = (Resolve-Path (Join-Path $PSScriptRoot '../../../..')).Path
$inventoryPath = Join-Path $PSScriptRoot 'inventory.json'
$inventory = Get-Content $inventoryPath -Raw | ConvertFrom-Json
$result = Get-Content (Join-Path $PSScriptRoot 'result.json') -Raw | ConvertFrom-Json
if ($inventory.schema -cne 'task32-artifact-inventory-v1' -or $inventory.self_excluded -cne 'inventory.json') { throw 'Unexpected inventory schema' }
$entries = @($inventory.files)
$seen = [System.Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach ($entry in $entries) {
    if ([IO.Path]::IsPathRooted($entry.path) -or $entry.path -match '(^|/)\.\.(/|$)' -or $entry.path -eq 'inventory.json' -or -not $seen.Add($entry.path)) { throw ('Unsafe or duplicate inventory path: ' + $entry.path) }
    $file = Get-Item (Join-Path $PSScriptRoot $entry.path)
    if ($file.PSIsContainer -or $file.Length -ne $entry.bytes -or (Get-FileHash $file.FullName -Algorithm SHA256).Hash.ToLowerInvariant() -cne $entry.sha256) { throw ('Artifact length/hash mismatch: ' + $entry.path) }
}
$actualFiles = @(Get-ChildItem $PSScriptRoot -File -Recurse)
$actualPaths = @($actualFiles | Where-Object FullName -ne $inventoryPath | ForEach-Object { [IO.Path]::GetRelativePath($PSScriptRoot,$_.FullName).Replace('\','/') })
if ($actualPaths.Count -ne $entries.Count -or @($actualPaths | Where-Object { -not $seen.Contains($_) }).Count -ne 0) { throw 'Inventory file-set mismatch' }
$changed = @($actualFiles | ForEach-Object { [IO.Path]::GetRelativePath($repo,$_.FullName).Replace('\','/') })
if (@($result.changed_files).Count -ne $changed.Count -or @(Compare-Object -ReferenceObject @($changed | Sort-Object) -DifferenceObject @($result.changed_files | Sort-Object) -CaseSensitive).Count -ne 0) { throw 'Result changed_files does not equal actual owned file set' }
foreach ($path in $result.evidence_paths) {
    if (-not $seen.Contains($path)) { throw ('Result evidence path absent from inventory: ' + $path) }
}
if ($result.nativeIdStatus -cne 'UNMATCHED' -or $null -ne $result.nativeOwner -or $result.runtimeActivationProven -or $result.target_or_native_execution -or $result.identities_admitted -ne 0) { throw 'Unmatched/static claim guard failed' }
if ($result.admitted_baseline.record -cne 'record017' -or $result.admitted_baseline.identities -ne 667 -or $result.admitted_baseline.changed) { throw 'Coordinator baseline guard failed' }
[ordered]@{
    status='PASS'
    artifact_hashes_verified=$entries.Count
    exact_file_count_including_inventory=$actualFiles.Count
    result_changed_files_verified=$true
    result_evidence_paths_verified=@($result.evidence_paths).Count
    inventory_sha256=(Get-FileHash $inventoryPath -Algorithm SHA256).Hash.ToLowerInvariant()
    nativeIdStatus=$result.nativeIdStatus
    baseline='667 (record017), unchanged'
} | ConvertTo-Json -Depth 4
