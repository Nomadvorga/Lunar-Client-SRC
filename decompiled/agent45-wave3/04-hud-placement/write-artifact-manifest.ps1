$ErrorActionPreference = 'Stop'
$repoRoot = (Resolve-Path (Join-Path $PSScriptRoot '..\..\..')).Path
$taskRoot = (Resolve-Path $PSScriptRoot).Path
$buildRoot = Join-Path $repoRoot 'fabric-mod/build/agent45-wave3/04-hud-placement'
$manifestPath = Join-Path $taskRoot 'artifact-manifest.json'

function Get-Sha256([string] $Path) {
    (Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant()
}

$files = @()
foreach ($root in @($taskRoot, $buildRoot)) {
    if (!(Test-Path -LiteralPath $root -PathType Container)) { throw "Inventory root missing: $root" }
    foreach ($file in Get-ChildItem -LiteralPath $root -File -Recurse | Sort-Object FullName) {
        if ($file.FullName -eq $manifestPath) { continue }
        $relative = $file.FullName.Substring($repoRoot.Length + 1).Replace('\', '/')
        $files += [ordered]@{
            path = $relative
            bytes = $file.Length
            sha256 = Get-Sha256 $file.FullName
        }
    }
}

$manifest = [ordered]@{
    schema = 'agent45-wave3-hud-placement-artifact-manifest-v1'
    taskRoot = 'decompiled/agent45-wave3/04-hud-placement'
    isolatedBuildRoot = 'fabric-mod/build/agent45-wave3/04-hud-placement'
    selfExcluded = $true
    fileCount = $files.Count
    files = $files
}
$manifest | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 $manifestPath
Write-Output "manifest=$manifestPath files=$($files.Count) sha256=$(Get-Sha256 $manifestPath)"
