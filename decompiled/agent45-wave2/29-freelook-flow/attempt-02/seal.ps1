$ErrorActionPreference = 'Stop'
$owned = 'D:/projects/Lunar-client-crack/decompiled/agent45-wave2/29-freelook-flow'
$utf8 = [System.Text.UTF8Encoding]::new($false)
$inventoryPath = Join-Path $owned 'verified-inventory.json'
if (Test-Path $inventoryPath) { throw 'The final inventory already exists; preserve it.' }
$run3 = Get-Content -Raw (Join-Path $owned 'attempt-02/check-3/summary.json') | ConvertFrom-Json
$run4 = Get-Content -Raw (Join-Path $owned 'attempt-02/check-4/summary.json') | ConvertFrom-Json
foreach ($summary in @($run3, $run4)) {
    if ($summary.status -ne 'PASS' -or $summary.failed -ne 0 -or $summary.checks -ne 142 -or $summary.verified_methods -ne 19) { throw 'Unexpected final verification summary.' }
}
$hash3 = (Get-FileHash -Algorithm SHA256 (Join-Path $owned 'attempt-02/check-3/verified-method-inventory.json')).Hash
$hash4 = (Get-FileHash -Algorithm SHA256 (Join-Path $owned 'attempt-02/check-4/verified-method-inventory.json')).Hash
if ($hash3 -cne $hash4) { throw 'Final method inventories differ.' }
$files = @(Get-ChildItem -LiteralPath $owned -Recurse -File | Sort-Object FullName)
$resultPath = Join-Path $owned 'result.json'
$result = Get-Content -Raw $resultPath | ConvertFrom-Json
$result.changed_files = @($files | ForEach-Object { $_.FullName.Substring($owned.Length + 1).Replace('\', '/') }) + @('verified-inventory.json')
[System.IO.File]::WriteAllText($resultPath, (ConvertTo-Json -InputObject $result -Depth 12), $utf8)
$rows = @($files | ForEach-Object {
    $fresh = Get-Item -LiteralPath $_.FullName
    [ordered]@{ path = $fresh.FullName.Substring($owned.Length + 1).Replace('\', '/'); bytes = $fresh.Length; sha256 = (Get-FileHash -Algorithm SHA256 $fresh.FullName).Hash.ToLowerInvariant() }
})
$manifest = [ordered]@{
    schema_version = 1
    scope = 'decompiled/agent45-wave2/29-freelook-flow/'
    status = 'VERIFIED'
    hashed_files = $rows.Count
    inventory_self = [ordered]@{ path = 'verified-inventory.json'; sha256 = $null; reason = 'Inventory does not recursively hash itself.' }
    static_check_runs = @('attempt-02/check-3/summary.json', 'attempt-02/check-4/summary.json')
    final_method_inventory_sha256 = $hash4.ToLowerInvariant()
    files = $rows
}
[System.IO.File]::WriteAllText($inventoryPath, (ConvertTo-Json -InputObject $manifest -Depth 12), $utf8)
$readBack = Get-Content -Raw $inventoryPath | ConvertFrom-Json
foreach ($row in $readBack.files) {
    $actual = Get-Item -LiteralPath (Join-Path $owned $row.path)
    if ($actual.Length -ne $row.bytes -or (Get-FileHash -Algorithm SHA256 $actual.FullName).Hash.ToLowerInvariant() -cne $row.sha256) { throw ('Inventory read-back failed: ' + $row.path) }
}
$resultReadBack = Get-Content -Raw $resultPath | ConvertFrom-Json
if ($resultReadBack.changed_files.Count -ne $rows.Count + 1) { throw 'Changed-file inventory count differs.' }
[ordered]@{ status = 'VERIFIED'; hashed_files = $rows.Count; exact_changed_files = $resultReadBack.changed_files.Count; final_inventory_sha256 = $hash4.ToLowerInvariant(); inventory_readback = 'PASS'; result_readback = 'PASS'; target_executed = $false } | ConvertTo-Json
