param([string]$Name='01-static-audit',[switch]$ResumeMetadata,[string]$Script='audit.ps1')
$ErrorActionPreference='Stop'
$ev=Join-Path $PSScriptRoot ('evidence/processes/'+$Name)
if(Test-Path -LiteralPath $ev) { throw 'Existing invocation must not be replayed' }
New-Item -ItemType Directory -Path $ev -Force | Out-Null
$scriptPath=Join-Path $PSScriptRoot $Script
Copy-Item -LiteralPath $scriptPath -Destination (Join-Path $ev 'audit-input.ps1.txt')
$exe=(Get-Process -Id $PID).Path
$argv=@('-NoProfile','-NonInteractive','-File',$scriptPath)
if($ResumeMetadata) { $argv+='-ResumeMetadata' }
$record=@{executable=$exe;executable_sha256=(Get-FileHash $exe).Hash.ToLowerInvariant();argv=$argv;script_sha256=(Get-FileHash $scriptPath).Hash.ToLowerInvariant();start_utc=[DateTime]::UtcNow.ToString('o');numeric_exit=$null;role='static filesystem/archive/classfile-byte audit only'}
$record|ConvertTo-Json -Depth 20|Set-Content (Join-Path $ev 'invocation.json') -Encoding utf8NoBOM
$info=[Diagnostics.ProcessStartInfo]::new();$info.FileName=$exe;$info.UseShellExecute=$false;$info.RedirectStandardOutput=$true;$info.RedirectStandardError=$true
foreach($a in $argv) { $info.ArgumentList.Add($a) }
$proc=[Diagnostics.Process]::new();$proc.StartInfo=$info;$null=$proc.Start()
$stdout=$proc.StandardOutput.ReadToEndAsync();$stderr=$proc.StandardError.ReadToEndAsync();$proc.WaitForExit()
[IO.File]::WriteAllText((Join-Path $ev 'stdout.txt'),$stdout.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
[IO.File]::WriteAllText((Join-Path $ev 'stderr.txt'),$stderr.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
$record.numeric_exit=$proc.ExitCode;$record.end_utc=[DateTime]::UtcNow.ToString('o')
$record.stdout_sha256=(Get-FileHash (Join-Path $ev 'stdout.txt')).Hash.ToLowerInvariant();$record.stderr_sha256=(Get-FileHash (Join-Path $ev 'stderr.txt')).Hash.ToLowerInvariant()
$record|ConvertTo-Json -Depth 20|Set-Content (Join-Path $ev 'invocation.json') -Encoding utf8NoBOM
Get-Content -Raw (Join-Path $ev 'stdout.txt')
Get-Content -Raw (Join-Path $ev 'stderr.txt')
exit $proc.ExitCode
