param(
    [string]$Root = (Split-Path -Parent $PSScriptRoot),
    [string]$Output = ""
)

$ErrorActionPreference = "Stop"
$rootPath = (Resolve-Path $Root).Path
if (-not $Output) { $Output = Join-Path $rootPath "inventory.json" }
$outputPath = [System.IO.Path]::GetFullPath($Output)
$files = Get-ChildItem -LiteralPath $rootPath -File -Recurse |
    Where-Object { [System.IO.Path]::GetFullPath($_.FullName) -ne $outputPath } |
    Sort-Object { $_.FullName.Substring($rootPath.Length + 1).Replace('\', '/') } |
    ForEach-Object {
        $relative = $_.FullName.Substring($rootPath.Length + 1).Replace('\', '/')
        [ordered]@{
            path = $relative
            bytes = $_.Length
            sha256 = (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant()
        }
    }
$totalBytes = ($files | ForEach-Object { [long]$_.bytes } | Measure-Object -Sum).Sum
if ($null -eq $totalBytes) { $totalBytes = 0 }
$inventory = [ordered]@{
    schema = "agent45-wave3-owned-inventory-v1"
    status = "SEALED"
    ownedPath = "decompiled/agent45-wave3/37-type-annotation-recovery"
    excludedSelf = "inventory.json"
    fileCount = @($files).Count
    totalBytes = [long]$totalBytes
    files = @($files)
}
$parent = Split-Path -Parent $outputPath
New-Item -ItemType Directory -Force -Path $parent | Out-Null
ConvertTo-Json -InputObject $inventory -Depth 8 | Set-Content -LiteralPath $outputPath -Encoding utf8
Write-Output "inventory=$outputPath files=$($inventory.fileCount) bytes=$($inventory.totalBytes)"
