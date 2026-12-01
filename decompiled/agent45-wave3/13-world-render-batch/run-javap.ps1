param(
    [Parameter(Mandatory = $true)][string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$Receipt,
    [Parameter(Mandatory = $false)][string[]]$Owners,
    [Parameter(Mandatory = $false)][switch]$NoNested
)

$ErrorActionPreference = 'Continue'
$task = Split-Path -Parent $MyInvocation.MyCommand.Path
$repo = (Resolve-Path (Join-Path $task '..\..\..')).Path
$javap = Join-Path $JavaHome 'bin\javap.exe'
$jar = Join-Path $repo 'lunar-original.jar'
$outDir = Join-Path $task 'evidence\javap'
New-Item -ItemType Directory -Force -Path $outDir | Out-Null
$owners = if($Owners -and $Owners.Count -gt 0) { @($Owners) } else { @(
    'com.lunarclient.apollo.module.beam.Beam',
    'com.lunarclient.apollo.module.border.Border',
    'com.lunarclient.apollo.module.hologram.Hologram',
    'com.lunarclient.apollo.module.nametag.Nametag',
    'com.lunarclient.apollo.module.waypoint.Waypoint'
) }
$classes = if($NoNested) { @($owners) } else { @($owners) + @($owners | ForEach-Object { $_ + '$' + (($_ -split '\.')[-1] + 'Builder') }) }
$rows = @()
$start = [DateTime]::UtcNow.ToString('o')
foreach($class in $classes){
    $safe = ($class -replace '[^A-Za-z0-9._$-]', '_') + '.javap.txt'
    $path = Join-Path $outDir $safe
    $args = @('-classpath', $jar, '-private', '-s', '-v', $class)
    & $javap @args 1> $path 2> ($path + '.stderr.log')
    $exit = $LASTEXITCODE
    $rows += [ordered]@{
        class = $class
        executable = (Resolve-Path $javap).Path
        arguments = @($args)
        output = [ordered]@{
            path = $path.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/')
            bytes = (Get-Item $path).Length
            sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $path).Hash.ToLowerInvariant()
        }
        stderr = [ordered]@{
            path = ($path + '.stderr.log').Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/')
            bytes = (Get-Item ($path + '.stderr.log')).Length
            sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath ($path + '.stderr.log')).Hash.ToLowerInvariant()
        }
        exitCode = $exit
    }
}
$end = [DateTime]::UtcNow.ToString('o')
[ordered]@{
    schema = 'task13-javap-command-v1'
    executable = (Resolve-Path $javap).Path
    javaHome = (Resolve-Path $JavaHome).Path
    original = (Resolve-Path $jar).Path
    originalSha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $jar).Hash.ToLowerInvariant()
    workingDirectory = (Get-Location).Path
    mode = '-private -s -v; original JAR only; no target execution'
    classes = $rows
    startedUtc = $start
    endedUtc = $end
} | ConvertTo-Json -Depth 10 | Set-Content -LiteralPath (Join-Path $task $Receipt) -Encoding UTF8
exit 0
