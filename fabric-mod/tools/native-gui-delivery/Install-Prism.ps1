[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $Artifact,
    [Parameter(Mandatory)][string] $ExpectedSha256,
    [Parameter(Mandatory)][string] $RuntimeRun,
    [Parameter(Mandatory)][string] $TransformRun,
    [Parameter(Mandatory)][string] $Receipt,
    [string] $Instance = 'C:/Users/PC/AppData/Roaming/PrismLauncher/instances/Моя'
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
function Hash([string] $File) { (Get-FileHash -LiteralPath $File -Algorithm SHA256).Hash.ToLowerInvariant() }
function Read-Json([string] $File) { Get-Content -LiteralPath $File -Raw | ConvertFrom-Json }
$artifactPath = (Resolve-Path -LiteralPath $Artifact).Path
if ($ExpectedSha256 -notmatch '^[0-9a-f]{64}$' -or (Hash $artifactPath) -ne $ExpectedSha256) { throw 'Artifact hash mismatch.' }
$runtime = Read-Json (Join-Path $RuntimeRun 'evidence/result.json')
$process = Read-Json (Join-Path $RuntimeRun 'process.json')
$transform = Read-Json (Join-Path $TransformRun 'result.json')
$transformedArtifact = Read-Json (Join-Path $TransformRun 'artifact.json')
if (-not $runtime.passed -or $runtime.artifactSha256 -ne $ExpectedSha256 -or
    $process.artifactSha256 -ne $ExpectedSha256 -or $process.exitCode -ne 0 -or $process.timedOut) {
    throw 'Passing runtime evidence for this exact artifact is required.'
}
if (-not $transform.passed -or -not $transform.productionTransformPassed -or $transform.mode -ne 'transform' -or
    $transform.artifactSha256 -ne $ExpectedSha256 -or $transform.timedOut -or $transform.exitCode -ne 0 -or
    $transformedArtifact.sha256 -ne $ExpectedSha256) {
    throw 'Passing production transform for this exact artifact is required.'
}
$activeClients = @(Get-CimInstance Win32_Process | Where-Object {
    $_.Name -match '^javaw?\.exe$' -and $_.CommandLine -match 'KnotClient|net\.minecraft|org\.prismlauncher\.EntryPoint'
})
if ($activeClients.Count) { throw 'Minecraft is still running.' }
$gamePath = Join-Path $Instance 'minecraft'
$modsPath = Join-Path $gamePath 'mods'
$previousFiles = @(Get-ChildItem -LiteralPath $modsPath -File -Filter 'render-hud-*.jar')
if ($previousFiles.Count -ne 1) { throw 'Expected exactly one installed render-hud JAR.' }
$previous = $previousFiles[0]
$installedPath = Join-Path $modsPath ([IO.Path]::GetFileName($artifactPath))
$backupPath = Join-Path $Instance ('renderhud-backups/native-gui-' + (Get-Date -Format 'yyyyMMdd-HHmmss-fff'))
if (Test-Path -LiteralPath $backupPath) { throw 'Backup directory already exists.' }
function Preserved-State {
    $paths = @((Join-Path $Instance 'instance.cfg'), (Join-Path $gamePath 'options.txt'))
    $paths += @(Get-ChildItem -LiteralPath (Join-Path $gamePath 'config') -Recurse -File | ForEach-Object { $_.FullName })
    @($paths | Where-Object { Test-Path -LiteralPath $_ -PathType Leaf } | Sort-Object | ForEach-Object {
        [ordered]@{ file = [IO.Path]::GetRelativePath($Instance, $_).Replace('\', '/'); sha256 = Hash $_ }
    })
}
$before = @(Preserved-State)
$previousHash = Hash $previous.FullName
[void][IO.Directory]::CreateDirectory($backupPath)
$backupFile = Join-Path $backupPath $previous.Name
Copy-Item -LiteralPath $previous.FullName -Destination $backupFile
if ((Hash $backupFile) -ne $previousHash) { throw 'Backup hash mismatch.' }
$stagingFile = Join-Path $backupPath 'verified-new-artifact.jar'
Copy-Item -LiteralPath $artifactPath -Destination $stagingFile
if ((Hash $stagingFile) -ne $ExpectedSha256) { throw 'Staged artifact hash mismatch.' }
$removedPrevious = $false
$installedNew = $false
try {
    Remove-Item -LiteralPath $previous.FullName
    $removedPrevious = $true
    Move-Item -LiteralPath $stagingFile -Destination $installedPath
    $installedNew = $true
    if ((Hash $installedPath) -ne $ExpectedSha256) { throw 'Installed artifact hash mismatch.' }
    $after = @(Preserved-State)
    $unchanged = ($before | ConvertTo-Json -Depth 4 -Compress) -eq ($after | ConvertTo-Json -Depth 4 -Compress)
    $result = [ordered]@{
        installedAt = (Get-Date).ToString('o'); artifactSha256 = $ExpectedSha256;
        installedPath = $installedPath; previousSha256 = $previousHash; backup = $backupFile;
        configurationBytesUnchanged = $unchanged; preservedFiles = $before.Count;
        runtimeRun = [IO.Path]::GetFullPath($RuntimeRun); transformRun = [IO.Path]::GetFullPath($TransformRun);
        before = $before; after = $after
    }
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName([IO.Path]::GetFullPath($Receipt)))
    $result | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath $Receipt -Encoding utf8NoBOM
    if (-not $unchanged) { throw 'Configuration changed during installation; inspect the receipt.' }
} catch {
    if ($installedNew -and (Test-Path -LiteralPath $installedPath) -and (Hash $installedPath) -eq $ExpectedSha256) {
        Remove-Item -LiteralPath $installedPath
    }
    if ($removedPrevious -and -not (Test-Path -LiteralPath $previous.FullName)) {
        Copy-Item -LiteralPath $backupFile -Destination $previous.FullName
    }
    throw
}
Write-Host "Installed $installedPath; preserved $($before.Count) configuration files. Backup: $backupFile"
