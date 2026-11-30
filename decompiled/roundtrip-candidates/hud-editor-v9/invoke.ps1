param([Parameter(Mandatory)][string]$Name,[Parameter(Mandatory)][string]$Script)
$ErrorActionPreference='Stop'
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$stem=Join-Path $PSScriptRoot "evidence/wrappers/$Name"
if(Test-Path -LiteralPath "$stem.result.json"){throw 'No wrapper replay'}
$null=New-Item -ItemType Directory -Path (Split-Path $stem) -Force
$exe=(Get-Command node -ErrorAction Stop).Source
$scriptPath=[IO.Path]::GetFullPath((Join-Path $root $Script))
$inputs=@($exe,$scriptPath,$PSCommandPath) | ForEach-Object {$f=Get-Item -LiteralPath $_;[ordered]@{path=$f.FullName;sha256=(Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLower();length=$f.Length;role='orchestration-before-execution';timing='before-this-process';observedUtc=[DateTime]::UtcNow.ToString('o')}}
foreach($i in $inputs){$i|ConvertTo-Json -Compress|Add-Content -LiteralPath (Join-Path $PSScriptRoot 'protected-pins.jsonl') -Encoding utf8}
[ordered]@{executable=$exe;argv=@($scriptPath);cwd=$root;inputs=$inputs;startedUtc=[DateTime]::UtcNow.ToString('o')}|ConvertTo-Json -Depth 10|Set-Content -LiteralPath "$stem.command.json" -Encoding utf8
$info=[Diagnostics.ProcessStartInfo]::new();$info.FileName=$exe;$info.WorkingDirectory=$root;$info.UseShellExecute=$false;$info.RedirectStandardOutput=$true;$info.RedirectStandardError=$true;$info.ArgumentList.Add($scriptPath)
$p=[Diagnostics.Process]::new();$p.StartInfo=$info
$started=[DateTime]::UtcNow.ToString('o')
if(-not $p.Start()){throw 'Process not started'}
$stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync();$p.WaitForExit()
[IO.File]::WriteAllText("$stem.stdout.log",$stdout.GetAwaiter().GetResult())
[IO.File]::WriteAllText("$stem.stderr.log",$stderr.GetAwaiter().GetResult())
$code=$p.ExitCode;$p.Dispose()
[ordered]@{startedUtc=$started;finishedUtc=[DateTime]::UtcNow.ToString('o');exit=$code;stdout="$stem.stdout.log";stderr="$stem.stderr.log";background=$false}|ConvertTo-Json|Set-Content -LiteralPath "$stem.result.json" -Encoding utf8
Get-Content -LiteralPath "$stem.stdout.log"
if($code -ne 0){Get-Content -LiteralPath "$stem.stderr.log";exit $code}
