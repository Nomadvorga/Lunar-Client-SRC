$ErrorActionPreference='Stop'
$own=$PSScriptRoot
$ev=Join-Path $own 'evidence/processes/01-preflight'
if(Test-Path -LiteralPath $ev) { throw 'Preflight receipt already exists; do not rerun' }
New-Item -ItemType Directory -Path $ev -Force | Out-Null
$script=Join-Path $own 'preflight.ps1'
Copy-Item -LiteralPath $script -Destination (Join-Path $ev 'preflight-input.ps1')
$exe=(Get-Process -Id $PID).Path
$argv=@('-NoProfile','-NonInteractive','-File',$script)
$rec=@{executable=$exe;executable_sha256=(Get-FileHash $exe).Hash.ToLowerInvariant();argv=$argv;script_sha256=(Get-FileHash $script).Hash.ToLowerInvariant();start_utc=[DateTime]::UtcNow.ToString('o');numeric_exit=$null;role='read-only coordination/admission preflight; no source or target execution'}
$rec|ConvertTo-Json -Depth 20|Set-Content (Join-Path $ev 'invocation.json') -Encoding utf8NoBOM
$psi=[Diagnostics.ProcessStartInfo]::new();$psi.FileName=$exe;$psi.UseShellExecute=$false;$psi.RedirectStandardOutput=$true;$psi.RedirectStandardError=$true
foreach($a in $argv) { $psi.ArgumentList.Add($a) }
$p=[Diagnostics.Process]::new();$p.StartInfo=$psi;$null=$p.Start();$out=$p.StandardOutput.ReadToEndAsync();$err=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
[IO.File]::WriteAllText((Join-Path $ev 'stdout.txt'),$out.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
[IO.File]::WriteAllText((Join-Path $ev 'stderr.txt'),$err.GetAwaiter().GetResult(),[Text.UTF8Encoding]::new($false))
$rec.numeric_exit=$p.ExitCode;$rec.end_utc=[DateTime]::UtcNow.ToString('o');$rec.stdout_sha256=(Get-FileHash (Join-Path $ev 'stdout.txt')).Hash.ToLowerInvariant();$rec.stderr_sha256=(Get-FileHash (Join-Path $ev 'stderr.txt')).Hash.ToLowerInvariant()
$rec|ConvertTo-Json -Depth 20|Set-Content (Join-Path $ev 'invocation.json') -Encoding utf8NoBOM
Get-Content -Raw (Join-Path $ev 'stdout.txt')
Get-Content -Raw (Join-Path $ev 'stderr.txt')
exit $p.ExitCode
