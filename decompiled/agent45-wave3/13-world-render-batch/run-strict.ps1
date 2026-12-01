param(
    [Parameter(Mandatory = $true)][string]$JavaHome,
    [Parameter(Mandatory = $true)][string]$Recompiled,
    [Parameter(Mandatory = $true)][string]$Output,
    [Parameter(Mandatory = $true)][string]$Receipt
)

$ErrorActionPreference = 'Continue'
$task = Split-Path -Parent $MyInvocation.MyCommand.Path
$repo = (Resolve-Path (Join-Path $task '..\..\..')).Path
$java = Join-Path $JavaHome 'bin\java.exe'
$verifier = Join-Path $repo 'fabric-mod\tools\deobfuscation\RecoveredClassVerifier.java'
$jar = Join-Path $repo 'lunar-original.jar'
$recompiledPath = (Resolve-Path $Recompiled).Path
$outputPath = if([IO.Path]::IsPathRooted($Output)) { $Output } else { Join-Path $task $Output }
$outputPath = [IO.Path]::GetFullPath($outputPath)
$stdout = Join-Path $task ('evidence\' + [IO.Path]::GetFileNameWithoutExtension($Receipt) + '.stdout.log')
$stderr = Join-Path $task ('evidence\' + [IO.Path]::GetFileNameWithoutExtension($Receipt) + '.stderr.log')
$args = @($verifier, '--original', $jar, '--recompiled', $recompiledPath, '--output', $outputPath)
$start = [DateTime]::UtcNow.ToString('o')
& $java @args 1> $stdout 2> $stderr
$exit = $LASTEXITCODE
$end = [DateTime]::UtcNow.ToString('o')
$relative = { param([string]$p) $p.Substring((Resolve-Path $task).Path.Length + 1).Replace('\','/') }
$receiptObject = [ordered]@{
    schema = 'task13-strict-command-v1'
    executable = (Resolve-Path $java).Path
    javaHome = (Resolve-Path $JavaHome).Path
    verifier = (Resolve-Path $verifier).Path
    verifierSha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $verifier).Hash.ToLowerInvariant()
    original = (Resolve-Path $jar).Path
    originalSha256 = (Get-FileHash -Algorithm SHA256 -LiteralPath $jar).Hash.ToLowerInvariant()
    recompiled = $recompiledPath
    arguments = @($args)
    workingDirectory = (Get-Location).Path
    startedUtc = $start
    endedUtc = $end
    exitCode = $exit
    stdout = [ordered]@{ path = & $relative $stdout; bytes = (Get-Item $stdout).Length; sha256 = (Get-FileHash -Algorithm SHA256 $stdout).Hash.ToLowerInvariant() }
    stderr = [ordered]@{ path = & $relative $stderr; bytes = (Get-Item $stderr).Length; sha256 = (Get-FileHash -Algorithm SHA256 $stderr).Hash.ToLowerInvariant() }
    output = [ordered]@{ path = & $relative $outputPath; bytes = (Get-Item $outputPath).Length; sha256 = (Get-FileHash -Algorithm SHA256 $outputPath).Hash.ToLowerInvariant() }
}
$receiptObject | ConvertTo-Json -Depth 8 | Set-Content -LiteralPath (Join-Path $task $Receipt) -Encoding UTF8
exit $exit
