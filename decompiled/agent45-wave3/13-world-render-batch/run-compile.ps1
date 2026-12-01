param(
    [Parameter(Mandatory = $true)][string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$Stage,
    [Parameter(Mandatory = $true)][string]$OutputDir,
    [Parameter(Mandatory = $true)][string]$Receipt,
    [Parameter(Mandatory = $false)][ValidateSet('8','17')][string]$Release = '17',
    [Parameter(Mandatory = $false)][switch]$ExcludeBorder,
    [Parameter(Mandatory = $false)][string]$SourceRoot = 'sources\readable'
)

$ErrorActionPreference = 'Continue'
$task = Split-Path -Parent $MyInvocation.MyCommand.Path
$repo = (Resolve-Path (Join-Path $task '..\..\..')).Path
$jar = Join-Path $repo 'lunar-original.jar'
$javac = Join-Path $JavaHome 'bin\javac.exe'
$stageRoot = Join-Path $task ('build\' + $Stage)
$stdout = Join-Path $stageRoot 'javac.stdout.log'
$stderr = Join-Path $stageRoot 'javac.stderr.log'
$sourceRoot = if([IO.Path]::IsPathRooted($SourceRoot)) { $SourceRoot } else { Join-Path $task $SourceRoot }
$deps = Join-Path $task 'build\deps'
$emptySourcePath = Join-Path $task 'build\empty-sourcepath'
New-Item -ItemType Directory -Force -Path $stageRoot, $emptySourcePath | Out-Null
$allSources = @(Get-ChildItem -LiteralPath $sourceRoot -Filter '*.java' -Recurse -File | Sort-Object FullName | ForEach-Object FullName)
$sources = @($allSources | Where-Object { -not ($ExcludeBorder -and $_ -match '\\border\\Border\.java$') })
$excludedSources = @($allSources | Where-Object { $sources -notcontains $_ })
$arguments = @('--release', $Release, '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-cp', ($jar + ';' + $deps), '-sourcepath', $emptySourcePath, '-d', $OutputDir) + $sources
$start = [DateTime]::UtcNow.ToString('o')
& $javac @arguments 1> $stdout 2> $stderr
$exit = $LASTEXITCODE
$end = [DateTime]::UtcNow.ToString('o')
$files = @(Get-ChildItem -LiteralPath $OutputDir -Filter '*.class' -Recurse -File -ErrorAction SilentlyContinue | Sort-Object FullName | ForEach-Object {
    $h = Get-FileHash -Algorithm SHA256 -LiteralPath $_.FullName
    [ordered]@{ path = $_.FullName.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/'); bytes = $_.Length; sha256 = $h.Hash.ToLowerInvariant() }
})
$receiptObject = [ordered]@{
    schema = 'task13-javac-command-v1'
    stage = $Stage
    release = $Release
    executable = (Resolve-Path $javac).Path
    javaHome = (Resolve-Path $JavaHome).Path
    arguments = @($arguments)
    workingDirectory = (Get-Location).Path
    sourceCount = $sources.Count
    excludedSources = @($excludedSources)
    startedUtc = $start
    endedUtc = $end
    exitCode = $exit
    stdout = [ordered]@{ path = $stdout.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/'); bytes = (Get-Item $stdout).Length; sha256 = (Get-FileHash -Algorithm SHA256 $stdout).Hash.ToLowerInvariant() }
    stderr = [ordered]@{ path = $stderr.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/'); bytes = (Get-Item $stderr).Length; sha256 = (Get-FileHash -Algorithm SHA256 $stderr).Hash.ToLowerInvariant() }
    emitted = $files
}
$receiptObject | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $task $Receipt) -Encoding UTF8
exit $exit
