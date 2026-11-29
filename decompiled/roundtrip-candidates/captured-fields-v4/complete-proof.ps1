$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scope=Join-Path $root 'decompiled/roundtrip-candidates/captured-fields-v4'
function Save($path,$value) {
  if (Test-Path -LiteralPath $path) { throw "Already exists: $path" }
  [IO.File]::WriteAllText($path,($value|ConvertTo-Json -Depth 30)+"`n",[Text.UTF8Encoding]::new($false))
}
$initial='C:/Users/PC/.local/share/opencode/shell/03e088bbd2f256ae5e7bf8d254718f8c22bfaede/sh_22824f6de001bgnj57YEI998Mj.out'
if (Test-Path "$scope/commands/06-protection-initial-result.json") { throw 'Protection recovery already started' }
Copy-Item -LiteralPath $initial -Destination "$scope/commands/06-protection-initial-output.log"
Save "$scope/commands/06-protection-initial-result.json" ([ordered]@{command='./decompiled/roundtrip-candidates/captured-fields-v4/finalize.ps1 -Phase proof';confirmedExit=1;reason='Completed hash pass detected four changed protected paths outside this agents write scope';outputSource=$initial;protectedAfterRetained=$true})
$exe=(Get-Process -Id $PID).Path
$arguments=@('-NoProfile','-File',"$scope/finalize.ps1",'-Phase','proof-after-concurrent-changes')
Save "$scope/commands/07-protection-exception-proof-command.json" ([ordered]@{executable=$exe;executableSha256=(Get-FileHash -LiteralPath $exe -Algorithm SHA256).Hash.ToLowerInvariant();arguments=$arguments;reusesCompletedHashPass=$true;repeatsTestsOrRealTrial=$false})
& $exe @arguments 1> "$scope/commands/07-protection-exception-proof-stdout.log" 2> "$scope/commands/07-protection-exception-proof-stderr.log"
$exit=$LASTEXITCODE
Save "$scope/commands/07-protection-exception-proof-exit.json" ([ordered]@{exit=$exit})
if ($exit -ne 0) { throw "Exception proof failed: $exit" }
