$ErrorActionPreference = 'Stop'
$rootPath = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$evidencePath = Join-Path $PSScriptRoot 'evidence'
if (Test-Path -LiteralPath (Join-Path $evidencePath 'gate-attempt-02-command.json')) { throw 'Completed invocation receipt exists; refusing replay.' }
New-Item -ItemType Directory -Path $evidencePath -Force | Out-Null
$nodePath = (Get-Command node -ErrorAction Stop).Source
$scriptPath = Join-Path $PSScriptRoot 'novelty-gate.cjs'
$pins = foreach ($p in @($nodePath,$scriptPath,$PSCommandPath)) {
  $i = Get-Item -LiteralPath $p
  [ordered]@{ path=$i.FullName; resolved_path=$i.FullName; sha256=(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant(); length=$i.Length; observed_utc=[DateTime]::UtcNow.ToString('o'); timing=$(if($p -eq $PSCommandPath){'after-wrapper-loaded-before-child-invocation'}else{'before-child-invocation'}); role=$(if($p -eq $nodePath){'offline-node-executable'}else{'owned-execution-helper'}) }
}
$pins | ConvertTo-Json -Depth 7 | Set-Content -LiteralPath (Join-Path $evidencePath 'gate-attempt-02-execution-pins.json') -Encoding utf8
$started=[DateTime]::UtcNow.ToString('o')
$childExit=$null
$wrapperError=$null
try {
  & $nodePath $scriptPath 1> (Join-Path $evidencePath 'gate-attempt-02.stdout.log') 2> (Join-Path $evidencePath 'gate-attempt-02.stderr.log')
  $childExit=$LASTEXITCODE
} catch { $wrapperError=$_.ToString() }
$receipt=[ordered]@{schema='apollo-api-v9-actual-node-invocation-v1'; executable=$nodePath; argv=@($scriptPath); cwd=(Get-Location).Path; started_utc=$started; finished_utc=[DateTime]::UtcNow.ToString('o'); numeric_child_exit=$childExit; wrapper_error=$wrapperError; target_compiler_invocations=0; helper_compiler_invocations=0; oracle_invocations=0; jvm_invocations=0; transformations=0; replayed_historical_jobs=0}
$receipt | ConvertTo-Json -Depth 7 | Set-Content -LiteralPath (Join-Path $evidencePath 'gate-attempt-02-command.json') -Encoding utf8
Get-Content -LiteralPath (Join-Path $evidencePath 'gate-attempt-02.stdout.log')
if($null -ne $wrapperError){throw $wrapperError}
if($childExit -ne 0){Get-Content -LiteralPath (Join-Path $evidencePath 'gate-attempt-02.stderr.log'); exit $childExit}
exit 0
