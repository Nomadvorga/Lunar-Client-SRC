param([switch]$VerifyOnly)
$ErrorActionPreference = 'Stop'
$utf8 = [System.Text.UTF8Encoding]::new($false)
$taskRoot = [System.IO.Path]::GetFullPath((Split-Path -Parent $PSScriptRoot))
$inventoryPath = Join-Path $taskRoot 'verified-inventory.json'
function Relative([string]$Path) { [System.IO.Path]::GetRelativePath($taskRoot, $Path).Replace('\', '/') }
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
$files = @(Get-ChildItem -LiteralPath $taskRoot -File -Recurse | Where-Object { $_.FullName -cne $inventoryPath } | Sort-Object FullName)
if ($VerifyOnly) {
    $inventory = Get-Content -LiteralPath $inventoryPath -Raw | ConvertFrom-Json
    $listed = @($inventory.files)
    if ($listed.Count -ne $files.Count) { throw "File count drift: $($listed.Count) recorded, $($files.Count) found." }
    foreach ($row in $listed) {
        $absolute = Join-Path $taskRoot $row.path
        if (-not [System.IO.File]::Exists($absolute)) { throw "Missing output: $($row.path)" }
        if ((Get-Item -LiteralPath $absolute).Length -ne $row.bytes -or (Hash $absolute) -cne $row.sha256) { throw "Output drift: $($row.path)" }
    }
    return [pscustomobject]@{ status = 'PASS_VERIFIED_INVENTORY'; filesVerified = $listed.Count; recursiveSelfHash = $false }
}
$rows = @()
foreach ($file in $files) {
    $relative = Relative $file.FullName
    $role = if ($relative.StartsWith('evidence/') -or $relative -ceq 'collect-evidence.ps1') { 'preserved-earlier-partial' }
            elseif ($relative.Contains('first-pass')) { 'preserved-verifier-harness-failure' }
            else { 'authoritative-attempt-02-or-task-summary' }
    $rows += [ordered]@{ path = $relative; bytes = $file.Length; sha256 = (Hash $file.FullName); role = $role; verified = $false }
}
foreach ($row in $rows) {
    $absolute = Join-Path $taskRoot $row.path
    $row.verified = ((Get-Item -LiteralPath $absolute).Length -eq $row.bytes -and (Hash $absolute) -ceq $row.sha256)
    if (-not $row.verified) { throw "Output changed during inventory generation: $($row.path)" }
}
$inventory = [ordered]@{
    schemaVersion = 1
    task = 28
    status = 'PASS_VERIFIED_INVENTORY'
    pathBase = 'decompiled/agent45-wave2/28-waypoints-flow/'
    excludedSelf = 'verified-inventory.json'
    inventoryEntryCount = $rows.Count
    targetExecution = $false
    files = $rows
}
[System.IO.File]::WriteAllText($inventoryPath, ($inventory | ConvertTo-Json -Depth 10) + "`n", $utf8)
return [pscustomobject]@{ status = $inventory.status; filesVerified = $rows.Count; recursiveSelfHash = $false }
