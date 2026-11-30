param([Parameter(Mandatory=$true)][string]$Name,[Parameter(Mandatory=$true)][string]$Script)
$ErrorActionPreference='Stop'
$taskRoot=Join-Path $PSScriptRoot 'evidence/wrappers'
New-Item -ItemType Directory -Force -Path $taskRoot | Out-Null
$taskStem=Join-Path $taskRoot $Name
$taskStart=(Get-Date).ToUniversalTime().ToString('o')
$taskNode=(Get-Command node.exe).Source
@{executable=$taskNode;argv=@($Script);cwd=(Get-Location).Path;startedUtc=$taskStart;scriptSha256=(Get-FileHash -Algorithm SHA256 $Script).Hash.ToLowerInvariant()} | ConvertTo-Json -Depth 8 | Set-Content -Encoding utf8 ($taskStem+'.command.json')
& $taskNode $Script 1>($taskStem+'.stdout.log') 2>($taskStem+'.stderr.log')
$taskExit=$LASTEXITCODE
@{startedUtc=$taskStart;finishedUtc=(Get-Date).ToUniversalTime().ToString('o');exit=$taskExit;targetExecution=$false} | ConvertTo-Json | Set-Content -Encoding utf8 ($taskStem+'.result.json')
Get-Content ($taskStem+'.stdout.log')
if($taskExit -ne 0){Get-Content ($taskStem+'.stderr.log')}
exit $taskExit
