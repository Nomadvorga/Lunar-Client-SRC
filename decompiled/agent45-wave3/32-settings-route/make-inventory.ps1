$ErrorActionPreference = 'Stop'
$taskDir = $PSScriptRoot
$records = @(Get-ChildItem -LiteralPath $taskDir -Recurse -File | Where-Object { $_.Name -ne 'inventory.json' } | Sort-Object FullName | ForEach-Object {
    [ordered]@{
        path = $_.FullName.Substring($taskDir.Length + 1).Replace('\', '/')
        bytes = $_.Length
        sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $_.FullName).Hash.ToLowerInvariant()
    }
})
$inventory = [ordered]@{
    schema = 'agent45-wave3-task32-owned-inventory-v1'
    task = 32
    root = 'decompiled/agent45-wave3/32-settings-route'
    file_count = $records.Count
    files = $records
}
$inventory | ConvertTo-Json -Depth 10 | Set-Content -Encoding utf8NoBOM -LiteralPath (Join-Path $taskDir 'inventory.json')
[ordered]@{ file_count = $records.Count; inventory = 'inventory.json' } | ConvertTo-Json
