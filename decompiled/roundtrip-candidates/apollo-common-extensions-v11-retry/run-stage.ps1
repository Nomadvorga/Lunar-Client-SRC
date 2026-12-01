param([Parameter(Mandatory=$true)][string]$Stage,[Parameter(Mandatory=$true)][string]$Script)
$ErrorActionPreference='Stop'
$own=$PSScriptRoot;$ev=Join-Path $own ('evidence/processes/'+$Stage)
if(Test-Path -LiteralPath $ev) { throw 'Stage receipt already exists; no replay' }
New-Item -ItemType Directory -Path $ev -Force | Out-Null
$inputScript=Join-Path $own $Script;Copy-Item -LiteralPath $inputScript -Destination (Join-Path $ev 'script-input.ps1.txt')
$exe=(Get-Process -Id $PID).Path;$argv=@('-NoProfile','-NonInteractive','-File',$inputScript)
$rec=@{executable=$exe;executable_sha256=(Get-FileHash $exe).Hash.ToLowerInvariant();argv=$argv;script_sha256=(Get-FileHash $inputScript).Hash.ToLowerInvariant();start_utc=[DateTime]::UtcNow.ToString('o');numeric_exit=$null;role='static non-target evidence stage'}
$rec|ConvertTo-Json -Depth 20|Set-Content (Join-Path $ev 'invocation.json') -Encoding utf8NoBOM
$psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$exe;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true;foreach($a in $argv){$psi.ArgumentList.Add($a)}
$p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$null=$p.Start();$out=$p.StandardOutput.ReadToEndAsync();$err=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
[IO.File]::WriteAllText((Join-Path $ev 'stdout.txt'),$out.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false));[IO.File]::WriteAllText((Join-Path $ev 'stderr.txt'),$err.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
$rec.numeric_exit=$p.ExitCode;$rec.end_utc=[DateTime]::UtcNow.ToString('o');$rec.stdout_sha256=(Get-FileHash (Join-Path $ev 'stdout.txt')).Hash.ToLowerInvariant();$rec.stderr_sha256=(Get-FileHash (Join-Path $ev 'stderr.txt')).Hash.ToLowerInvariant();$rec|ConvertTo-Json -Depth 20|Set-Content (Join-Path $ev 'invocation.json') -Encoding utf8NoBOM
Get-Content -Raw (Join-Path $ev 'stdout.txt');Get-Content -Raw (Join-Path $ev 'stderr.txt');exit $p.ExitCode
