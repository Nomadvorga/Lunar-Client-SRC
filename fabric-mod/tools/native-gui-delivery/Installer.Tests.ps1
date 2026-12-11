[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $Artifact,
    [Parameter(Mandatory)][string] $RuntimeRun,
    [Parameter(Mandatory)][string] $TransformRun
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$artifactPath = (Resolve-Path -LiteralPath $Artifact).Path
$artifactHash = (Get-FileHash -LiteralPath $artifactPath -Algorithm SHA256).Hash.ToLowerInvariant()
$fixtureRoot = Join-Path $PSScriptRoot ('../../build/installer-fixtures-' + [guid]::NewGuid().ToString('N'))
$installer = Join-Path $PSScriptRoot 'Install-Prism.ps1'
Add-Type -AssemblyName System.IO.Compression.FileSystem
function Assert-Check([bool] $Condition, [string] $Message) { if (-not $Condition) { throw $Message } }
function Hash([string] $File) { (Get-FileHash -LiteralPath $File -Algorithm SHA256).Hash.ToLowerInvariant() }
function Mod-Jar([string] $Path, [string] $Id) {
    $zip = [IO.Compression.ZipFile]::Open($Path, [IO.Compression.ZipArchiveMode]::Create)
    try {
        $entry = $zip.CreateEntry('fabric.mod.json')
        $writer = [IO.StreamWriter]::new($entry.Open())
        try { $writer.Write((@{ schemaVersion = 1; id = $Id; version = 'fixture' } | ConvertTo-Json -Compress)) }
        finally { $writer.Dispose() }
    } finally { $zip.Dispose() }
}
function New-Instance([string] $Name) {
    $instance = Join-Path $fixtureRoot $Name
    [void][IO.Directory]::CreateDirectory((Join-Path $instance 'minecraft/config/nested'))
    [void][IO.Directory]::CreateDirectory((Join-Path $instance 'minecraft/mods'))
    [IO.File]::WriteAllBytes((Join-Path $instance 'instance.cfg'), [byte[]]@(0, 13, 10, 255, 42))
    [IO.File]::WriteAllBytes((Join-Path $instance 'minecraft/options.txt'), [byte[]]@(13, 10, 128, 1))
    [IO.File]::WriteAllBytes((Join-Path $instance 'minecraft/config/nested/existing.bin'), [byte[]]@(255, 0, 1, 10, 13))
    Mod-Jar (Join-Path $instance 'minecraft/mods/unrelated-laby.jar') 'unrelated_laby_fixture'
    return $instance
}
function Snapshot([string] $Instance) {
    return (@(Get-ChildItem -LiteralPath $Instance -File -Recurse | Sort-Object FullName | ForEach-Object {
        [ordered]@{ path = [IO.Path]::GetRelativePath($Instance, $_.FullName); sha256 = Hash $_.FullName }
    }) | ConvertTo-Json -Compress)
}
function Install([string] $Instance, [string] $Receipt, [bool] $Fresh) {
    & $installer -Artifact $artifactPath -ExpectedSha256 $artifactHash -RuntimeRun $RuntimeRun -TransformRun $TransformRun -Receipt $Receipt -Instance $Instance -AllowFreshInstall:$Fresh
}
function Reject([string] $Instance, [bool] $Fresh, [string] $Message) {
    $before = Snapshot $Instance
    $rejected = $false
    try { Install $Instance (Join-Path $fixtureRoot 'rejected-receipt.json') $Fresh }
    catch { Assert-Check ($_.Exception.Message -like "*$Message*") "Unexpected rejection: $_"; $rejected = $true }
    Assert-Check $rejected 'Installer accepted a forbidden operation.'
    Assert-Check ((Snapshot $Instance) -eq $before) 'Rejected operation changed fixture files.'
}
$fresh = New-Instance 'fresh'
Reject $fresh $false 'explicit -AllowFreshInstall'
$freshReceipt = Join-Path $fixtureRoot 'fresh.json'
Install $fresh $freshReceipt $true
$result = Get-Content -LiteralPath $freshReceipt -Raw | ConvertFrom-Json
Assert-Check ($result.freshInstall -and $null -eq $result.backup -and $null -eq $result.previousSha256) 'Fresh install receipt has incorrect backup state.'
Assert-Check ($result.configurationBytesUnchanged -and $result.otherModsBytesUnchanged -and $result.preservedFiles -eq 4) 'Fresh install changed preserved files.'
Assert-Check ((Hash $result.installedPath) -eq $artifactHash) 'Fresh installed artifact differs.'
$upgrade = New-Instance 'upgrade'
$previous = Join-Path $upgrade 'minecraft/mods/render-hud-previous.jar'
Mod-Jar $previous 'renderhud'
$previousHash = Hash $previous
$upgradeReceipt = Join-Path $fixtureRoot 'upgrade.json'
Install $upgrade $upgradeReceipt $false
$result = Get-Content -LiteralPath $upgradeReceipt -Raw | ConvertFrom-Json
Assert-Check (-not $result.freshInstall -and $result.previousSha256 -eq $previousHash -and (Hash $result.backup) -eq $previousHash) 'Upgrade did not preserve the previous artifact exactly.'
Assert-Check ($result.configurationBytesUnchanged -and $result.otherModsBytesUnchanged -and -not (Test-Path -LiteralPath $previous)) 'Upgrade changed preserved files or retained the old active JAR.'
Assert-Check ((Hash $result.installedPath) -eq $artifactHash) 'Upgrade installed artifact differs.'
$duplicate = New-Instance 'renamed-duplicate'
Mod-Jar (Join-Path $duplicate 'minecraft/mods/renamed.jar') 'renderhud'
Reject $duplicate $true 'Another renderhud is already installed'
$multiple = New-Instance 'multiple-previous'
Mod-Jar (Join-Path $multiple 'minecraft/mods/render-hud-one.jar') 'renderhud'
Mod-Jar (Join-Path $multiple 'minecraft/mods/render-hud-two.jar') 'renderhud'
Reject $multiple $true 'Expected one installed render-hud JAR'
$unrelated = New-Instance 'unrelated-matching-name'
Mod-Jar (Join-Path $unrelated 'minecraft/mods/render-hud-unrelated.jar') 'unrelated_named_fixture'
Reject $unrelated $false 'Selected previous JAR is not renderhud'
[ordered]@{ passed = $true; artifactSha256 = $artifactHash; cases = 6; scope = 'Synthetic instances only; real accepted artifact receipts'; directory = [IO.Path]::GetFullPath($fixtureRoot) } |
    ConvertTo-Json | Set-Content -LiteralPath (Join-Path $fixtureRoot 'result.json') -Encoding utf8NoBOM
Write-Host "PASS installer fixtures: explicit fresh opt-in, fresh install, backed-up upgrade, renamed identity duplicate, multiple previous JAR rejection and unrelated matching filename; preserved config and unrelated mod bytes. $fixtureRoot"
