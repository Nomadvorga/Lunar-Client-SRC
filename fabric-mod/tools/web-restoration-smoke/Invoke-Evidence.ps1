[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $BaseArguments,
    [Parameter(Mandatory)][string] $Artifact,
    [Parameter(Mandatory)][string] $RunDirectory,
    [string] $Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe',
    [string] $Plan,
    [string[]] $PortableConfigs = @(),
    [ValidateRange(120, 900)][int] $TimeoutSeconds = 360,
    [switch] $PrepareOnly,
    [switch] $MenuProfile
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$project = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../..'))
$production = Join-Path $project 'tools/production-smoke'
function Resolve-BaselinePath([string] $Value) {
    if (Test-Path -LiteralPath $Value) { return (Resolve-Path -LiteralPath $Value).Path }
    # Historic production profiles can refer to the checkout's previous location.
    $normalized = $Value.Replace('\', '/')
    $marker = '/tools/production-smoke/'
    $offset = $normalized.IndexOf($marker, [StringComparison]::OrdinalIgnoreCase)
    if ($offset -ge 0) {
        $candidate = Join-Path $production $normalized.Substring($offset + $marker.Length)
        if (Test-Path -LiteralPath $candidate) { return (Resolve-Path -LiteralPath $candidate).Path }
    }
    throw "Production baseline dependency is missing: $Value"
}
$base = [Collections.Generic.List[string]]::new()
foreach ($line in [IO.File]::ReadAllLines((Resolve-Path -LiteralPath $BaseArguments).Path)) {
    if ($line.Trim()) { $base.Add([string]($line | ConvertFrom-Json)) }
}
$main = $base.IndexOf('net.fabricmc.loader.impl.launch.knot.KnotClient')
$gameIndex = $base.IndexOf('--gameDir')
$tokenIndex = $base.IndexOf('--accessToken')
if ($main -lt 0 -or $gameIndex -lt 0 -or $tokenIndex -lt 0 -or $base[$tokenIndex + 1] -ne '0') {
    throw 'Use an existing production KnotClient baseline with the synthetic offline access token 0.'
}
$run = [IO.Path]::GetFullPath($RunDirectory)
if (Test-Path -LiteralPath $run) { throw "Refusing to replace an existing run directory: $run" }
$game = Join-Path $run 'game'
$natives = Join-Path $run 'natives'
$evidence = Join-Path $run 'evidence'
foreach ($directory in @((Join-Path $game 'mods'), $natives, $evidence)) { [void][IO.Directory]::CreateDirectory($directory) }
[IO.File]::WriteAllLines((Join-Path $game 'options.txt'), [string[]]@('onboardAccessibility:false', 'pauseOnLostFocus:false', 'fullscreen:false', 'guiScale:2'))
$installed = Join-Path $game 'mods/renderhud.jar'
Copy-Item -LiteralPath (Resolve-Path -LiteralPath $Artifact).Path -Destination $installed
$oldApi = Join-Path $base[$gameIndex + 1] 'mods/fabric-api.jar'
Copy-Item -LiteralPath (Resolve-BaselinePath $oldApi) -Destination (Join-Path $game 'mods/fabric-api.jar')
$configSeeds = @()
foreach ($config in $PortableConfigs) {
    $sourceConfig = (Resolve-Path -LiteralPath $config).Path
    $configName = [IO.Path]::GetFileName($sourceConfig)
    if ($configName -notmatch '^[a-z0-9]+(?:-[a-z0-9]+)*\.json$') { throw "Invalid portable config filename: $configName" }
    $configTarget = Join-Path $game "config/renderhud-portable/$configName"
    [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($configTarget))
    if (Test-Path -LiteralPath $configTarget) { throw "Duplicate config seed: $configName" }
    Copy-Item -LiteralPath $sourceConfig -Destination $configTarget
    $configSeeds += @{ file = $configName; sha256 = (Get-FileHash -LiteralPath $sourceConfig -Algorithm SHA256).Hash.ToLowerInvariant() }
}
$hash = (Get-FileHash -LiteralPath $installed -Algorithm SHA256).Hash.ToLowerInvariant()
$planFile = Join-Path $run 'plan.json'
if ($Plan) { Copy-Item -LiteralPath (Resolve-Path -LiteralPath $Plan).Path -Destination $planFile }
else {
    & node (Join-Path $PSScriptRoot 'Build-Plan.cjs') $planFile
    if ($LASTEXITCODE -ne 0) { throw 'Could not generate the reviewable evidence plan.' }
}
$originalRoot = Join-Path $project 'tools/web-runtime/runtime'
$originals = @(Get-ChildItem -LiteralPath $originalRoot -File -Recurse | Sort-Object FullName | ForEach-Object {
    $relative = [IO.Path]::GetRelativePath($originalRoot, $_.FullName).Replace('\', '/')
    # Match bundleWebRuntime's explicit include list. Extracted translations are separate JAR resources.
    if ($relative -match '^(?:webosr\.jar$|SHA256SUMS$|(?:natives|resources|ui)/)') {
        @{ path = $relative; bytes = $_.Length;
           sha256 = (Get-FileHash -LiteralPath $_.FullName -Algorithm SHA256).Hash.ToLowerInvariant() }
    }
})
$manifest = Join-Path $run 'source-originals.json'
@{ schemaVersion = 1; sourceRoot = $originalRoot; files = $originals } | ConvertTo-Json -Depth 5 |
    Set-Content -LiteralPath $manifest -Encoding utf8NoBOM
$arguments = [Collections.Generic.List[string]]::new()
for ($i = 0; $i -lt $main; $i++) {
    $argument = $base[$i]
    if ($argument -match '^-D(production\.smoke\.|renderhud\.(gameSmoke|moduleEvidence|inventoryPackEvidence|lunarSettingsEvidence|webRestorationEvidence|evidence\.)|minecraft\.api\.|java\.library\.path=|org\.lwjgl\.system\.SharedLibraryExtractPath=|jna\.tmpdir=|io\.netty\.native\.workdir=)') { continue }
    if ($argument -eq '-cp' -or $argument -eq '-classpath') {
        $arguments.Add($argument); $i++
        $resolved = @($base[$i].Split([IO.Path]::PathSeparator) | ForEach-Object { Resolve-BaselinePath $_ })
        $arguments.Add(($resolved -join [IO.Path]::PathSeparator)); continue
    }
    $arguments.Add($argument)
}
$arguments.Add("-Drenderhud.webRestorationEvidenceOutput=$evidence")
$arguments.Add("-Drenderhud.webRestorationEvidencePlan=$planFile")
$arguments.Add("-Drenderhud.webRestorationEvidenceOriginalManifest=$manifest")
$arguments.Add("-Drenderhud.webRestorationEvidenceArtifactSha256=$hash")
if ($MenuProfile) { $arguments.Add('-Drenderhud.menuProfile=true') }
$arguments.Add('-Dminecraft.api.session.host=http://127.0.0.1:9')
$arguments.Add('-Dminecraft.api.services.host=http://127.0.0.1:9')
$arguments.Add("-Djava.library.path=$natives")
$arguments.Add("-Dorg.lwjgl.system.SharedLibraryExtractPath=$natives")
$arguments.Add("-Djna.tmpdir=$natives")
$arguments.Add("-Dio.netty.native.workdir=$natives")
$arguments.Add('net.fabricmc.loader.impl.launch.knot.KnotClient')
for ($i = $main + 1; $i -lt $base.Count; $i++) {
    if ($base[$i] -match '^-Dminecraft\.api\.') { continue }
    if ($base[$i] -eq '--gameDir') { $arguments.Add('--gameDir'); $arguments.Add($game); $i++; continue }
    if ($base[$i] -eq '--assetsDir') { $arguments.Add('--assetsDir'); $i++; $arguments.Add((Resolve-BaselinePath $base[$i])); continue }
    $arguments.Add($base[$i])
}
$launch = Join-Path $run 'launch.args'
[IO.File]::WriteAllLines($launch, [string[]]($arguments | ForEach-Object { '"' + $_.Replace('\', '\\').Replace('"', '\"') + '"' }))
@{ schemaVersion = 1; artifact = (Resolve-Path -LiteralPath $Artifact).Path; artifactSha256 = $hash;
    baseline = (Resolve-Path -LiteralPath $BaseArguments).Path; gameDirectory = $game; planSha256 = (Get-FileHash $planFile -Algorithm SHA256).Hash.ToLowerInvariant();
    input = 'Programmatic synthetic original DOM/WebOSR/Screen/bridge input; actual Minecraft framebuffer PNGs';
    sourceOriginalCount = $originals.Count; timeoutSeconds = $TimeoutSeconds; portableConfigSeeds = @($configSeeds); menuProfile = [bool]$MenuProfile } | ConvertTo-Json -Depth 4 |
    Set-Content -LiteralPath (Join-Path $run 'launch.json') -Encoding utf8NoBOM
Write-Host "WEB RESTORATION prepared: $run; original files=$($originals.Count); JAR SHA-256=$hash"
if ($PrepareOnly) { Write-Host "PrepareOnly: no Minecraft process launched. JVM argfile: $launch"; return }
$otherMinecraft = @(Get-CimInstance Win32_Process | Where-Object {
    $_.Name -match '^javaw?\.exe$' -and $_.CommandLine -match 'KnotClient|net\.minecraft|org\.prismlauncher\.EntryPoint'
})
if ($otherMinecraft.Count) { throw 'Minecraft is already running. Close it before starting sequential UI evidence.' }
$start = [Diagnostics.ProcessStartInfo]::new()
$start.FileName = (Resolve-Path -LiteralPath $Java).Path
$start.ArgumentList.Add("@$launch")
$start.WorkingDirectory = $game
$start.UseShellExecute = $false
$start.RedirectStandardOutput = $true
$start.RedirectStandardError = $true
foreach ($variable in @('JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH')) { [void]$start.Environment.Remove($variable) }
$process = [Diagnostics.Process]::new(); $process.StartInfo = $start
$stdout = [IO.File]::Create((Join-Path $run 'console.log'))
$stderr = [IO.File]::Create((Join-Path $run 'error.log'))
$startedProcess = $false
try {
    Write-Host 'WEB RESTORATION launching one production client; fresh native cache extraction can exceed 30 seconds.'
    $startedProcess = $process.Start()
    $outTask = $process.StandardOutput.BaseStream.CopyToAsync($stdout)
    $errTask = $process.StandardError.BaseStream.CopyToAsync($stderr)
    $exited = $process.WaitForExit($TimeoutSeconds * 1000)
    if (-not $exited) { $process.Kill($true); $process.WaitForExit() }
    [void]$outTask.GetAwaiter().GetResult(); [void]$errTask.GetAwaiter().GetResult()
    @{ exitCode = $process.ExitCode; timedOut = -not $exited; artifactSha256 = $hash } | ConvertTo-Json |
        Set-Content -LiteralPath (Join-Path $run 'process.json') -Encoding utf8NoBOM
    if (-not $exited -or $process.ExitCode -ne 0) { throw "Client failed; inspect $run/console.log and error.log" }
    & node (Join-Path $PSScriptRoot 'Verify-Evidence.cjs') $evidence $hash
    if ($LASTEXITCODE -ne 0) { throw "Web restoration evidence needs revision; inspect $evidence/result.json" }
    Write-Host "PASS recorded UI checks (visual review remains separate): $evidence/result.json"
} finally {
    if ($startedProcess -and -not $process.HasExited) { $process.Kill($true); $process.WaitForExit() }
    $stdout.Dispose(); $stderr.Dispose(); $process.Dispose()
}
