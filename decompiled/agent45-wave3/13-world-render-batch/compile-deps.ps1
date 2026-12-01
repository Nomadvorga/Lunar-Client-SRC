param(
    [Parameter(Mandatory = $true)][string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$Stage
)

$ErrorActionPreference = 'Continue'
$task = Split-Path -Parent $MyInvocation.MyCommand.Path
$javac = Join-Path $JavaHome 'bin\javac.exe'
$outDir = Join-Path $task ('build\deps-' + $Stage)
$logDir = Join-Path $task ('build\deps-logs-' + $Stage)
New-Item -ItemType Directory -Force -Path $outDir, $logDir | Out-Null
$sources = @(
    (Join-Path $task 'build\deps-src\lombok\Generated.java'),
    (Join-Path $task 'build\deps-src\org\jetbrains\annotations\Range.java')
)
$nonNull = Join-Path $task 'build\deps-src\lombok\NonNull.java'
if(Test-Path -LiteralPath $nonNull) { $sources += $nonNull }
$arguments = @('--release', '17', '-proc:none', '-implicit:none', '-g:none', '-encoding', 'UTF-8', '-cp', 'lunar-original.jar', '-d', $outDir) + $sources
$stdout = Join-Path $logDir 'javac.stdout.log'
$stderr = Join-Path $logDir 'javac.stderr.log'
$start = [DateTime]::UtcNow.ToString('o')
& $javac @arguments 1> $stdout 2> $stderr
$exit = $LASTEXITCODE
$end = [DateTime]::UtcNow.ToString('o')
$files = @(Get-ChildItem -LiteralPath $outDir -Filter '*.class' -Recurse -File | Sort-Object FullName | ForEach-Object {
    [ordered]@{ path = $_.FullName.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/'); bytes = $_.Length; sha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $_.FullName).Hash.ToLowerInvariant() }
})
[ordered]@{
    schema = 'task13-javac-command-v1'
    stage = ('deps-' + $Stage)
    executable = (Resolve-Path $javac).Path
    arguments = @($arguments)
    workingDirectory = (Get-Location).Path
    sourceCount = $sources.Count
    startedUtc = $start
    endedUtc = $end
    exitCode = $exit
    stdout = [ordered]@{ path = $stdout.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/'); bytes = (Get-Item $stdout).Length; sha256 = (Get-FileHash -Algorithm SHA256 $stdout).Hash.ToLowerInvariant() }
    stderr = [ordered]@{ path = $stderr.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/'); bytes = (Get-Item $stderr).Length; sha256 = (Get-FileHash -Algorithm SHA256 $stderr).Hash.ToLowerInvariant() }
    emitted = $files
} | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $task ('evidence/deps-' + $Stage + '-compile.json')) -Encoding UTF8
exit $exit
