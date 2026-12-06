[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $BaseArguments,
    [Parameter(Mandatory)][string] $Artifact,
    [Parameter(Mandatory)][string] $RunDirectory,
    [string] $Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$base = [Collections.Generic.List[string]]::new()
foreach ($line in [IO.File]::ReadAllLines((Resolve-Path -LiteralPath $BaseArguments).Path)) {
    if ($line.Trim()) { $base.Add(($line | ConvertFrom-Json)) }
}
$main = $base.IndexOf('net.fabricmc.loader.impl.launch.knot.KnotClient')
if ($main -lt 0) { throw 'Expected production KnotClient baseline arguments.' }
$gameIndex = $base.IndexOf('--gameDir')
$tokenIndex = $base.IndexOf('--accessToken')
if ($gameIndex -lt 0 -or $tokenIndex -lt 0 -or $base[$tokenIndex + 1] -ne '0') { throw 'Use an isolated synthetic offline baseline.' }
$run = [IO.Path]::GetFullPath($RunDirectory)
if (Test-Path -LiteralPath $run) { throw "Refusing stale evidence directory: $run" }
$game = Join-Path $run 'game'
$natives = Join-Path $run 'natives'
$evidence = Join-Path $run 'evidence'
[void][IO.Directory]::CreateDirectory((Join-Path $game 'mods'))
[void][IO.Directory]::CreateDirectory($natives)
[void][IO.Directory]::CreateDirectory($evidence)
# This isolated QA profile skips vanilla's first-launch accessibility wizard.
[IO.File]::WriteAllLines((Join-Path $game 'options.txt'), [string[]]@('onboardAccessibility:false', 'pauseOnLostFocus:false'))
$installed = Join-Path $game 'mods/renderhud.jar'
Copy-Item -LiteralPath (Resolve-Path -LiteralPath $Artifact).Path -Destination $installed
Copy-Item -LiteralPath (Join-Path $base[$gameIndex + 1] 'mods/fabric-api.jar') -Destination (Join-Path $game 'mods/fabric-api.jar')
$hash = (Get-FileHash -LiteralPath $installed -Algorithm SHA256).Hash.ToLowerInvariant()
$arguments = [Collections.Generic.List[string]]::new()
for ($i = 0; $i -lt $main; $i++) {
    $argument = $base[$i]
    if ($argument -match '^-D(production\.smoke\.|renderhud\.(gameSmoke|moduleEvidence|inventoryPackEvidence|lunarSettingsEvidence|evidence\.)|minecraft\.api\.|java\.library\.path=|org\.lwjgl\.system\.SharedLibraryExtractPath=|jna\.tmpdir=|io\.netty\.native\.workdir=)') { continue }
    $arguments.Add($argument)
}
$arguments.Add('-Drenderhud.lunarSettingsEvidence=true')
$arguments.Add("-Drenderhud.lunarSettingsEvidence.output=$evidence")
$arguments.Add('-Dminecraft.api.session.host=http://127.0.0.1:9')
$arguments.Add('-Dminecraft.api.services.host=http://127.0.0.1:9')
$arguments.Add("-Djava.library.path=$natives")
$arguments.Add("-Dorg.lwjgl.system.SharedLibraryExtractPath=$natives")
$arguments.Add("-Djna.tmpdir=$natives")
$arguments.Add("-Dio.netty.native.workdir=$natives")
$arguments.Add('net.fabricmc.loader.impl.launch.knot.KnotClient')
for ($i = $main + 1; $i -lt $base.Count; $i++) {
    if ($base[$i] -eq '--gameDir') { $arguments.Add('--gameDir'); $arguments.Add($game); $i++; continue }
    $arguments.Add($base[$i])
}
$launch = Join-Path $run 'launch.args'
[IO.File]::WriteAllLines($launch, [string[]]($arguments | ForEach-Object { '"' + $_.Replace('\', '\\').Replace('"', '\"') + '"' }))
@{ artifact = (Resolve-Path -LiteralPath $Artifact).Path; artifactSha256 = $hash; input = 'Synthetic in-client mouse and keyboard events; real Minecraft framebuffer screenshots';
    baseline = (Resolve-Path -LiteralPath $BaseArguments).Path; gameDirectory = $game } | ConvertTo-Json | Set-Content -LiteralPath (Join-Path $run 'launch.json') -Encoding utf8
$start = [Diagnostics.ProcessStartInfo]::new()
$start.FileName = $Java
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
try {
    [void]$process.Start()
    $outTask = $process.StandardOutput.BaseStream.CopyToAsync($stdout)
    $errTask = $process.StandardError.BaseStream.CopyToAsync($stderr)
    $exited = $process.WaitForExit(240000)
    if (-not $exited) { $process.Kill($true); $process.WaitForExit() }
    [void]$outTask.GetAwaiter().GetResult()
    [void]$errTask.GetAwaiter().GetResult()
    @{ exitCode = $process.ExitCode; timedOut = -not $exited; artifactSha256 = $hash } | ConvertTo-Json |
        Set-Content -LiteralPath (Join-Path $run 'process.json') -Encoding utf8
    if (-not $exited -or $process.ExitCode -ne 0) { throw "Client failed; inspect $run" }
    $resultFile = Join-Path $evidence 'result.json'
    if (-not (Test-Path -LiteralPath $resultFile)) { throw "No result.json; inspect $run" }
    $result = Get-Content -LiteralPath $resultFile -Raw | ConvertFrom-Json
    if (-not $result.passed) { throw "Lunar settings checks failed; inspect $resultFile" }
    & node (Join-Path $PSScriptRoot 'Verify-Gallery.cjs') $evidence $hash
    if ($LASTEXITCODE -ne 0) { throw "Lunar settings PNG/identity verification failed; inspect $evidence" }
    Write-Host "PASS Lunar settings evidence: $resultFile"
} finally {
    if (-not $process.HasExited) { $process.Kill($true); $process.WaitForExit() }
    $stdout.Dispose(); $stderr.Dispose(); $process.Dispose()
}
