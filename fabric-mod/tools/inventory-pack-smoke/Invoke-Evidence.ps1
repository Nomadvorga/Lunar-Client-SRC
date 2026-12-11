[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $BaseArguments,
    [Parameter(Mandatory)][string] $Artifact,
    [string] $Java = 'java',
    [string] $RunDirectory,
    [string] $RewritePathFrom,
    [string] $RewritePathTo,
    [ValidateRange(60, 1800)][int] $TimeoutSeconds = 480,
    [switch] $PrepareOnly,
    [switch] $AllowIncompleteCoverage,
    [string] $ScenePrefixes,
    [string[]] $JvmArguments = @()
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$artifactPath = (Resolve-Path -LiteralPath $Artifact).Path
$basePath = (Resolve-Path -LiteralPath $BaseArguments).Path
$javaPath = (Get-Command $Java -ErrorAction Stop).Source
$javaVersion = (& $javaPath -version 2>&1 | Out-String)
if ($javaVersion -notmatch 'version "21[.\-"]') { throw "Use Java 21 via -Java; selected executable: $javaPath" }
if ([bool]$RewritePathFrom -ne [bool]$RewritePathTo) { throw 'Supply both RewritePathFrom and RewritePathTo.' }

# ProductionSmoke writes exactly one JSON-compatible quoted argument per line.
$base = [Collections.Generic.List[string]]::new()
foreach ($line in [IO.File]::ReadAllLines($basePath)) {
    if ([string]::IsNullOrWhiteSpace($line)) { continue }
    if (-not $line.StartsWith('"') -or -not $line.EndsWith('"')) { throw 'BaseArguments must use ProductionSmoke one-quoted-argument-per-line format.' }
    $argument = [string](ConvertFrom-Json -InputObject $line)
    if ($RewritePathFrom) { $argument = $argument.Replace($RewritePathFrom, $RewritePathTo) }
    $base.Add($argument)
}
$main = $base.IndexOf('net.fabricmc.loader.impl.launch.knot.KnotClient')
$cp = $base.IndexOf('-cp')
if ($main -lt 0 -or $cp -lt 0 -or $cp + 1 -ge $main) { throw 'Expected a production KnotClient classpath in BaseArguments.' }
foreach ($entry in $base[$cp + 1].Split([IO.Path]::PathSeparator)) {
    if (-not (Test-Path -LiteralPath $entry -PathType Leaf)) { throw "Missing classpath input: $entry (use explicit path rewrite for a relocated baseline)" }
}
function Get-GameArgument([string] $name) {
    $position = $base.IndexOf($name)
    if ($position -lt 0 -or $position + 1 -ge $base.Count) { throw "Missing baseline argument: $name" }
    return $base[$position + 1]
}
$assets = Get-GameArgument '--assetsDir'
$assetIndex = Get-GameArgument '--assetIndex'
if (-not (Test-Path -LiteralPath (Join-Path $assets "indexes/$assetIndex.json") -PathType Leaf)) { throw "Provisioned assets missing: $assets" }
$baseGame = Get-GameArgument '--gameDir'
$fabricApi = Join-Path $baseGame 'mods/fabric-api.jar'
if (-not (Test-Path -LiteralPath $fabricApi -PathType Leaf)) { throw "Provisioned Fabric API missing: $fabricApi" }
if ((Get-GameArgument '--accessToken') -ne '0') { throw 'Use the synthetic offline ProductionSmoke profile as the baseline.' }
$catalog = Join-Path $project 'docs/deobfuscated-modules/SOURCE-CATALOG.json'
if (-not (Test-Path -LiteralPath $catalog -PathType Leaf)) { throw "Source catalog missing: $catalog" }
$membership = Join-Path $project 'tools/inventory-pack/MODULE-MEMBERSHIP.json'
if (-not (Test-Path -LiteralPath $membership -PathType Leaf)) { throw "Source-import membership missing: $membership" }
$membershipDocument = Get-Content -LiteralPath $membership -Raw | ConvertFrom-Json
$importedIds = @($membershipDocument.modules | ForEach-Object {
    if (-not $_.sourceImported) { throw "Membership row is not source imported: $($_.moduleId)" }
    $_.moduleId
})
if ($importedIds.Count -ne 85 -or $membershipDocument.moduleCount -ne 85 -or @($importedIds | Sort-Object -Unique).Count -ne 85) {
    throw 'Expected the accepted 85 unique source-import members.'
}
$catalogIds = @((Get-Content -LiteralPath $catalog -Raw | ConvertFrom-Json).modules.moduleId)
foreach ($id in $importedIds) { if ($id -notin $catalogIds) { throw "Source-import member absent from catalog: $id" } }

Add-Type -AssemblyName System.IO.Compression.FileSystem
$archive = [IO.Compression.ZipFile]::OpenRead($artifactPath)
try {
    foreach ($required in @('fabric.mod.json', 'dev/renderhud/inventorypack/evidence/InventoryPackEvidence.class')) {
        if ($null -eq $archive.GetEntry($required)) { throw "Artifact lacks $required; coordinator must build and wire the evidence hook first." }
    }
} finally { $archive.Dispose() }
if (-not $RunDirectory) { $RunDirectory = Join-Path $PSScriptRoot ('run/' + (Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + [guid]::NewGuid().ToString('N').Substring(0, 8)) }
$run = [IO.Path]::GetFullPath($RunDirectory)
if (Test-Path -LiteralPath $run) { throw "Choose a new RunDirectory; refusing stale evidence: $run" }
$game = Join-Path $run 'game'
$evidence = Join-Path $run 'evidence'
$natives = Join-Path $run 'natives'
[void][IO.Directory]::CreateDirectory((Join-Path $game 'mods'))
[void][IO.Directory]::CreateDirectory($natives)
# Keep vanilla onboarding and advancement notifications from contaminating pixel probes.
# This is a new synthetic profile; no player options are read or modified.
[IO.File]::WriteAllLines((Join-Path $game 'options.txt'), [string[]]@(
    'onboardAccessibility:false', 'pauseOnLostFocus:false', 'tutorialStep:none', 'notificationDisplayTime:0.5'
))
$installed = Join-Path $game 'mods/renderhud.jar'
Copy-Item -LiteralPath $artifactPath -Destination $installed
Copy-Item -LiteralPath $fabricApi -Destination (Join-Path $game 'mods/fabric-api.jar')
$catalogSnapshot = Join-Path $run 'source-catalog.json'
Copy-Item -LiteralPath $catalog -Destination $catalogSnapshot
$membershipSnapshot = Join-Path $run 'module-membership.json'
Copy-Item -LiteralPath $membership -Destination $membershipSnapshot
$hash = (Get-FileHash -LiteralPath $installed -Algorithm SHA256).Hash.ToLowerInvariant()

$jvm = [Collections.Generic.List[string]]::new()
for ($i = 0; $i -lt $main; $i++) {
    $argument = $base[$i]
    if ($argument -match '^-D(production\.smoke\.|renderhud\.(gameSmoke|moduleEvidence|inventoryPackEvidence|evidence\.)|minecraft\.api\.|fabric\.development=|java\.library\.path=|org\.lwjgl\.system\.SharedLibraryExtractPath=|jna\.tmpdir=|io\.netty\.native\.workdir=)') { continue }
    $jvm.Add($argument)
}
$jvm.Add('-Dfabric.development=false')
$jvm.Add('-Drenderhud.moduleEvidence=true')
if ($ScenePrefixes) { $jvm.Add("-Drenderhud.evidence.scenePrefixes=$ScenePrefixes") }
$jvm.Add("-Drenderhud.evidence.output=$evidence")
$jvm.Add("-Drenderhud.evidence.timeoutSeconds=$TimeoutSeconds")
$jvm.Add("-Drenderhud.evidence.catalog=$catalogSnapshot")
$jvm.Add("-Drenderhud.evidence.membership=$membershipSnapshot")
$jvm.Add("-Drenderhud.evidence.artifactSha256=$hash")
$jvm.Add("-Djava.library.path=$natives")
$jvm.Add("-Dorg.lwjgl.system.SharedLibraryExtractPath=$natives")
$jvm.Add("-Djna.tmpdir=$natives")
$jvm.Add("-Dio.netty.native.workdir=$natives")
# Integrated-world evidence needs no remote authentication. Closed loopback endpoints fail fast.
$jvm.Add('-Dminecraft.api.session.host=http://127.0.0.1:9')
$jvm.Add('-Dminecraft.api.services.host=http://127.0.0.1:9')
foreach ($argument in $JvmArguments) {
    if (-not $argument.StartsWith('-Drenderhud.')) { throw 'JvmArguments accepts only renderhud system properties.' }
    $jvm.Add($argument)
}
$jvm.Add('net.fabricmc.loader.impl.launch.knot.KnotClient')
for ($i = $main + 1; $i -lt $base.Count; $i++) {
    $argument = $base[$i]
    if ($argument.StartsWith('-Dminecraft.api.')) { continue }
    if ($argument -eq '--gameDir') { $jvm.Add($argument); $jvm.Add($game); $i++; continue }
    $jvm.Add($argument)
}
$launch = Join-Path $run 'launch.args'
$quoted = $jvm | ForEach-Object { '"' + $_.Replace('\', '\\').Replace('"', '\"').Replace("`n", '\n').Replace("`r", '\r') + '"' }
[IO.File]::WriteAllLines($launch, [string[]]$quoted)
@{ artifact = $artifactPath; artifactSha256 = $hash; baseArguments = $basePath; gameDirectory = $game;
    evidenceDirectory = $evidence; catalogSha256 = (Get-FileHash -LiteralPath $catalogSnapshot -Algorithm SHA256).Hash.ToLowerInvariant();
    membershipSha256 = (Get-FileHash -LiteralPath $membershipSnapshot -Algorithm SHA256).Hash.ToLowerInvariant(); requiredModules = $importedIds.Count;
    timeoutSeconds = $TimeoutSeconds; java = $javaPath } | ConvertTo-Json | Set-Content -LiteralPath (Join-Path $run 'launch.json') -Encoding utf8
Write-Host "Evidence launch prepared: $launch"
if ($PrepareOnly) { return }

$activeMinecraft = @(Get-CimInstance Win32_Process | Where-Object {
    $_.Name -match '^javaw?\.exe$' -and $_.CommandLine -match 'KnotClient|net\.minecraft|org\.prismlauncher\.EntryPoint'
})
if ($activeMinecraft.Count) { throw 'Minecraft is already running. Close it before starting sequential world evidence.' }

$start = [Diagnostics.ProcessStartInfo]::new()
$start.FileName = $javaPath
$start.ArgumentList.Add("@$launch")
$start.WorkingDirectory = $game
$start.UseShellExecute = $false
$start.RedirectStandardOutput = $true
$start.RedirectStandardError = $true
foreach ($variable in @('JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH')) { [void]$start.Environment.Remove($variable) }
$process = [Diagnostics.Process]::new()
$process.StartInfo = $start
$stdout = [IO.File]::Create((Join-Path $run 'console.log'))
$stderr = [IO.File]::Create((Join-Path $run 'error.log'))
$processStarted = $false
try {
    $processStarted = $process.Start()
    $stdoutTask = $process.StandardOutput.BaseStream.CopyToAsync($stdout)
    $stderrTask = $process.StandardError.BaseStream.CopyToAsync($stderr)
    $exited = $process.WaitForExit(($TimeoutSeconds + 120) * 1000)
    if (-not $exited) { $process.Kill($true); $process.WaitForExit() }
    $stdoutTask.GetAwaiter().GetResult()
    $stderrTask.GetAwaiter().GetResult()
    @{ timedOut = -not $exited; exitCode = $process.ExitCode; artifactSha256 = $hash } |
        ConvertTo-Json | Set-Content -LiteralPath (Join-Path $run 'process.json') -Encoding utf8
    if (-not $exited) { throw "Evidence watchdog expired; inspect $run" }
    if ($process.ExitCode -ne 0) { throw "Client exited $($process.ExitCode); inspect $run" }
} finally {
    if ($processStarted -and -not $process.HasExited) { $process.Kill($true); $process.WaitForExit() }
    $stdout.Dispose(); $stderr.Dispose(); $process.Dispose()
}
& (Join-Path $PSScriptRoot 'Verify-Evidence.ps1') -Directory $evidence -ArtifactSha256 $hash -MembershipSha256 (Get-FileHash -LiteralPath $membershipSnapshot -Algorithm SHA256).Hash.ToLowerInvariant() -AllowIncompleteCoverage:$AllowIncompleteCoverage
