[CmdletBinding()]
param(
    [Parameter(Mandatory)][string] $BaseArguments,
    [Parameter(Mandatory)][string] $Artifact,
    [Parameter(Mandatory)][string] $RunDirectory,
    [string] $Java = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe',
    [ValidateRange(270, 900)][int] $TimeoutSeconds = 360
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest

# BaseArguments is the existing production offline baseline: one JSON string per line.
# It supplies installed vanilla/Fabric libraries and assets, never a copied player profile.
$basePath = (Resolve-Path -LiteralPath $BaseArguments).Path
$artifactPath = (Resolve-Path -LiteralPath $Artifact).Path
$base = [Collections.Generic.List[string]]::new()
foreach ($line in [IO.File]::ReadAllLines($basePath)) {
    if ($line.Trim()) {
        $value = $line | ConvertFrom-Json
        if ($value -isnot [string]) { throw 'Every baseline line must be a JSON string.' }
        $base.Add($value)
    }
}
$main = $base.IndexOf('net.fabricmc.loader.impl.launch.knot.KnotClient')
$gameIndex = $base.IndexOf('--gameDir')
$tokenIndex = $base.IndexOf('--accessToken')
if ($main -lt 0 -or $gameIndex -le $main -or $gameIndex + 1 -ge $base.Count -or
    $tokenIndex -le $main -or $tokenIndex + 1 -ge $base.Count -or $base[$tokenIndex + 1] -ne '0') {
    throw 'Expected a production KnotClient baseline with an offline access token of 0 and --gameDir.'
}
if ($base | Where-Object { $_.StartsWith('@') }) { throw 'Nested Java argument files are not supported.' }
$fabricApi = Join-Path $base[$gameIndex + 1] 'mods/fabric-api.jar'
if (-not (Test-Path -LiteralPath $fabricApi -PathType Leaf)) { throw "Baseline Fabric API missing: $fabricApi" }
$run = [IO.Path]::GetFullPath($RunDirectory)
if (Test-Path -LiteralPath $run) { throw "Refusing stale run directory: $run" }
$game = Join-Path $run 'game'
$evidence = Join-Path $run 'evidence'
$natives = Join-Path $run 'natives'
$runId = [guid]::NewGuid().ToString('N').Substring(0, 12)
foreach ($directory in @((Join-Path $game 'mods'), $evidence, $natives)) { [void][IO.Directory]::CreateDirectory($directory) }
$installed = Join-Path $game 'mods/renderhud.jar'
Copy-Item -LiteralPath $artifactPath -Destination $installed
Copy-Item -LiteralPath $fabricApi -Destination (Join-Path $game 'mods/fabric-api.jar')
$hash = (Get-FileHash -LiteralPath $installed -Algorithm SHA256).Hash.ToLowerInvariant()
$marker = @{ schemaVersion = 1; runId = $runId; artifactSha256 = $hash; gameDir = $game; output = $evidence }
$marker | ConvertTo-Json | Set-Content -LiteralPath (Join-Path $game '.native-gui-evidence.json') -Encoding utf8NoBOM
[IO.File]::WriteAllLines((Join-Path $game 'options.txt'), [string[]]@(
    'onboardAccessibility:false', 'pauseOnLostFocus:false', 'fullscreen:false', 'guiScale:2', 'tutorialStep:none'
))
$arguments = [Collections.Generic.List[string]]::new()
for ($i = 0; $i -lt $main; $i++) {
    $argument = $base[$i]
    if ($argument -match '^-D(renderhud\.|production\.smoke\.|minecraft\.api\.|fabric\.(addMods|modsFolder|configDir|gameDir|development|remapClasspathFile)=|java\.library\.path=|org\.lwjgl\.system\.SharedLibraryExtractPath=|jna\.tmpdir=|io\.netty\.native\.workdir=)') { continue }
    $arguments.Add($argument)
}
foreach ($argument in @(
    '-Drenderhud.nativeGuiEvidence=true', "-Drenderhud.nativeGuiEvidence.output=$evidence",
    "-Drenderhud.nativeGuiEvidence.gameDir=$game", "-Drenderhud.nativeGuiEvidence.runId=$runId",
    "-Drenderhud.nativeGuiEvidence.artifactSha256=$hash", '-Dfabric.development=false',
    '-Dminecraft.api.session.host=http://127.0.0.1:9', '-Dminecraft.api.services.host=http://127.0.0.1:9',
    "-Djava.library.path=$natives", "-Dorg.lwjgl.system.SharedLibraryExtractPath=$natives",
    "-Djna.tmpdir=$natives", "-Dio.netty.native.workdir=$natives"
)) { $arguments.Add($argument) }
$arguments.Add('net.fabricmc.loader.impl.launch.knot.KnotClient')
$rewrites = @{
    '--gameDir' = $game; '--username' = 'NativeGuiCheck'; '--uuid' = [guid]::NewGuid().ToString('N');
    '--accessToken' = '0'; '--width' = '1280'; '--height' = '800'
}
$seen = [Collections.Generic.HashSet[string]]::new()
for ($i = $main + 1; $i -lt $base.Count; $i++) {
    $argument = $base[$i]
    if ($rewrites.ContainsKey($argument)) {
        if ($i + 1 -ge $base.Count -or -not $seen.Add($argument)) { throw "Malformed/duplicate baseline argument: $argument" }
        $arguments.Add($argument); $arguments.Add($rewrites[$argument]); $i++; continue
    }
    if ($argument -in @('--server', '--port', '--quickPlayPath', '--quickPlaySingleplayer', '--quickPlayMultiplayer', '--quickPlayRealms')) { $i++; continue }
    if ($argument -in @('--fullscreen', '--demo')) { continue }
    $arguments.Add($argument)
}
foreach ($key in $rewrites.Keys) {
    if (-not $seen.Contains($key)) { $arguments.Add($key); $arguments.Add($rewrites[$key]) }
}
$launchArgs = Join-Path $run 'launch.args'
[IO.File]::WriteAllLines($launchArgs, [string[]]($arguments | ForEach-Object { '"' + $_.Replace('\', '\\').Replace('"', '\"') + '"' }))
@{
    schemaVersion = 1; runId = $runId; artifact = $artifactPath; artifactSha256 = $hash;
    installedArtifact = $installed; baseline = $basePath; gameDirectory = $game; output = $evidence;
    fabricApiSha256 = (Get-FileHash -LiteralPath $fabricApi -Algorithm SHA256).Hash.ToLowerInvariant();
    input = 'Synthetic queued RightShift and native screen events; real Minecraft framebuffer PNGs';
    fixture = 'New flat singleplayer world and synthetic waypoint data inside this run only'
} | ConvertTo-Json | Set-Content -LiteralPath (Join-Path $run 'launch.json') -Encoding utf8NoBOM

function Restore-OriginalFiles {
    $manifestFile = Join-Path $evidence 'restoration-manifest.json'
    if (-not (Test-Path -LiteralPath $manifestFile -PathType Leaf)) { return }
    $manifest = Get-Content -LiteralPath $manifestFile -Raw | ConvertFrom-Json
    if ($manifest.runId -ne $runId -or $manifest.artifactSha256 -ne $hash -or $manifest.gameDir -ne $game) { throw 'Restoration manifest identity mismatch.' }
    $original = [Collections.Generic.Dictionary[string, object]]::new([StringComparer]::OrdinalIgnoreCase)
    # Validate every backup before any restoration or removal.
    foreach ($item in $manifest.files) {
        $relative = [string]$item.path
        if (($relative -ne 'options.txt' -and $relative -notmatch '^config/[^:]+$') -or
            ($relative -split '[/\\]' | Where-Object { $_ -in @('', '.', '..') })) { throw "Invalid restoration path: $relative" }
        $target = [IO.Path]::GetFullPath((Join-Path $game $relative))
        if (-not $target.StartsWith($game + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase) -or $original.ContainsKey($target)) { throw 'Invalid/duplicate restoration target.' }
        if ($relative -ne 'options.txt' -and -not $target.StartsWith((Join-Path $game 'config') + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) { throw 'Restoration target escaped config.' }
        $bytes = $null
        if ($item.existed) {
            if ($item.backup -ne ('originals/' + $relative)) { throw 'Invalid backup path.' }
            $backup = [IO.Path]::GetFullPath((Join-Path $evidence $item.backup))
            if (-not $backup.StartsWith((Join-Path $evidence 'originals') + [IO.Path]::DirectorySeparatorChar, [StringComparison]::OrdinalIgnoreCase)) { throw 'Backup escaped originals.' }
            if ((Get-FileHash -LiteralPath $backup -Algorithm SHA256).Hash.ToLowerInvariant() -ne $item.sha256) { throw 'Backup hash mismatch.' }
            $bytes = [IO.File]::ReadAllBytes($backup)
        }
        $original.Add($target, @{ item = $item; bytes = $bytes })
    }
    $configPath = Join-Path $game 'config'
    $removed = [Collections.Generic.List[string]]::new()
    if (Test-Path -LiteralPath $configPath) {
        $entries = @(Get-ChildItem -LiteralPath $configPath -Recurse -Force)
        if ($entries | Where-Object { $_.Attributes -band [IO.FileAttributes]::ReparsePoint }) { throw 'Refusing restoration through a config link.' }
        foreach ($file in $entries | Where-Object { -not $_.PSIsContainer }) {
            if (-not $original.ContainsKey($file.FullName)) { Remove-Item -LiteralPath $file.FullName; $removed.Add([IO.Path]::GetRelativePath($game, $file.FullName)) }
        }
    }
    $receipts = [Collections.Generic.List[object]]::new()
    foreach ($entry in $original.GetEnumerator()) {
        $target = $entry.Key; $state = $entry.Value
        if ($null -eq $state.bytes) { if (Test-Path -LiteralPath $target) { Remove-Item -LiteralPath $target } }
        else { [void][IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($target)); [IO.File]::WriteAllBytes($target, $state.bytes) }
        $exists = Test-Path -LiteralPath $target -PathType Leaf
        $actualHash = if ($exists) { (Get-FileHash -LiteralPath $target -Algorithm SHA256).Hash.ToLowerInvariant() } else { $null }
        if ($exists -ne $state.item.existed -or ($exists -and $actualHash -ne $state.item.sha256)) { throw "Restoration failed: $target" }
        $receipts.Add(@{ path = $state.item.path; existed = $exists; sha256 = $actualHash; passed = $true })
    }
    @{
        schemaVersion = 1; passed = $true; runId = $runId; artifactSha256 = $hash;
        manifestSha256 = (Get-FileHash -LiteralPath $manifestFile -Algorithm SHA256).Hash.ToLowerInvariant();
        stage = 'after Java process exit, including shutdown callbacks'; files = @($receipts.ToArray()); removedCreatedFiles = @($removed.ToArray())
    } | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $evidence 'post-shutdown-restoration.json') -Encoding utf8NoBOM
}

$start = [Diagnostics.ProcessStartInfo]::new()
$start.FileName = $Java; $start.ArgumentList.Add("@$launchArgs"); $start.WorkingDirectory = $game
$start.UseShellExecute = $false; $start.RedirectStandardOutput = $true; $start.RedirectStandardError = $true
foreach ($variable in @('JAVA_TOOL_OPTIONS', 'JDK_JAVA_OPTIONS', '_JAVA_OPTIONS', 'CLASSPATH', 'FABRIC_ADD_MODS')) { [void]$start.Environment.Remove($variable) }
$process = [Diagnostics.Process]::new(); $process.StartInfo = $start
$stdout = [IO.File]::Create((Join-Path $run 'console.log')); $stderr = [IO.File]::Create((Join-Path $run 'error.log'))
$startedProcess = $false; $exited = $false; $exitCode = -1
try {
    $startedProcess = $process.Start()
    $outTask = $process.StandardOutput.BaseStream.CopyToAsync($stdout)
    $errTask = $process.StandardError.BaseStream.CopyToAsync($stderr)
    $exited = $process.WaitForExit($TimeoutSeconds * 1000)
    if (-not $exited) { $process.Kill($true); $process.WaitForExit() }
    [void]$outTask.GetAwaiter().GetResult(); [void]$errTask.GetAwaiter().GetResult()
    $exitCode = $process.ExitCode
    @{ exitCode = $exitCode; timedOut = -not $exited; runId = $runId; artifactSha256 = $hash } | ConvertTo-Json |
        Set-Content -LiteralPath (Join-Path $run 'process.json') -Encoding utf8NoBOM
} finally {
    if ($startedProcess -and -not $process.HasExited) { $process.Kill($true); $process.WaitForExit() }
    $stdout.Dispose(); $stderr.Dispose(); $process.Dispose()
    Restore-OriginalFiles
}
if (-not $exited -or $exitCode -ne 0) { throw "Client failed; inspect $run" }
$resultFile = Join-Path $evidence 'result.json'
if (-not (Test-Path -LiteralPath $resultFile)) { throw "Runner produced no result. Check the root tick hook and $run/console.log" }
$resultHash = (Get-FileHash -LiteralPath $resultFile -Algorithm SHA256).Hash.ToLowerInvariant()
[IO.File]::WriteAllText((Join-Path $evidence 'result.sha256'), $resultHash + "`n")
& node (Join-Path $PSScriptRoot 'Verify-Evidence.cjs') $evidence $hash
if ($LASTEXITCODE -ne 0) { throw "Native GUI evidence verification failed: $evidence" }
Write-Host "PASS native GUI evidence: $resultFile"
