param([Parameter(Mandatory=$true)][string]$Name,[Parameter(Mandatory=$true)][string]$Script)
$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scope='decompiled/roundtrip-candidates/hud-editor-v8'
if(!$Script.StartsWith($scope+'/') -or $Name -notmatch '^[a-z0-9-]+$'){throw 'Invalid owned invocation'}
$node=(Get-Command node.exe).Source
$prefix="$scope/evidence/orchestration/$Name"
New-Item -ItemType Directory -Path "$scope/evidence/orchestration" -Force | Out-Null
foreach($ext in @('command.json','stdout.txt','stderr.txt','result.json')){if(Test-Path "$prefix.$ext"){throw 'Invocation replay forbidden'}}
function Get-Pin([string]$p){$f=Get-Item -LiteralPath $p; [ordered]@{path=$f.FullName;sha256=(Get-FileHash -LiteralPath $f.FullName -Algorithm SHA256).Hash.ToLower();bytes=$f.Length}}
$helpers=@(Get-ChildItem $scope -File | Where-Object {$_.Extension -in @('.cjs','.ps1')} | ForEach-Object {Get-Pin $_.FullName})
[ordered]@{executable=(Get-Pin $node);arguments=@($Script);workingDirectory=$root;script=(Get-Pin $Script);helperInputs=$helpers;startedAt=(Get-Date).ToUniversalTime().ToString('o');role='Actual orchestration process; no target class loading'} | ConvertTo-Json -Depth 10 | Set-Content "$prefix.command.json" -Encoding utf8
$psi=[System.Diagnostics.ProcessStartInfo]::new()
$psi.FileName=$node
$psi.WorkingDirectory=$root
$psi.ArgumentList.Add($Script)
$psi.UseShellExecute=$false
$psi.RedirectStandardOutput=$true
$psi.RedirectStandardError=$true
$psi.CreateNoWindow=$true
$process=[System.Diagnostics.Process]::new()
$process.StartInfo=$psi
$started=(Get-Date).ToUniversalTime().ToString('o')
[void]$process.Start()
$stdoutTask=$process.StandardOutput.ReadToEndAsync()
$stderrTask=$process.StandardError.ReadToEndAsync()
$process.WaitForExit()
$out=$stdoutTask.GetAwaiter().GetResult()
$err=$stderrTask.GetAwaiter().GetResult()
[System.IO.File]::WriteAllText((Join-Path $root "$prefix.stdout.txt"),$out,[System.Text.UTF8Encoding]::new($false))
[System.IO.File]::WriteAllText((Join-Path $root "$prefix.stderr.txt"),$err,[System.Text.UTF8Encoding]::new($false))
$nativeExit=$process.ExitCode
[ordered]@{startedAt=$started;finishedAt=(Get-Date).ToUniversalTime().ToString('o');exitCode=$nativeExit;stdout=(Get-Pin "$prefix.stdout.txt");stderr=(Get-Pin "$prefix.stderr.txt");background=$false} | ConvertTo-Json -Depth 8 | Set-Content "$prefix.result.json" -Encoding utf8
$out
if($err){$err}
exit $nativeExit
