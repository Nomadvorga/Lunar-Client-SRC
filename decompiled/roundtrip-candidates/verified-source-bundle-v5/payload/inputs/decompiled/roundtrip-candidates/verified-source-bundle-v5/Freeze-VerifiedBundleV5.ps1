#requires -Version 7.0
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$RepoRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $PSScriptRoot 'MaterializeVerifiedSourcesV5.ps1') -RepoRoot $RepoRoot -LibraryOnly
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
Vsb-Require (-not (Test-Path (Join-Path $RepoRoot "$own/freeze-result.json"))) 'one real freeze already complete'
$tests=Vsb-Json (Vsb-Path $RepoRoot "$own/tests-result.json" -MustExist)
Vsb-Require ($tests.status -ceq 'PASS' -and $tests.tests -ge 20) 'completed fail-closed tests required'
$result=Vsb5-Materialize $RepoRoot "$own/selection.json" "$own/payload" $false
Vsb-NewJson (Join-Path $RepoRoot "$own/freeze-result.json") ([ordered]@{schema='verified-source-bundle-freeze-v5';status='COMPLETE';realFreezes=1;testsSha256=(Vsb-Hash (Join-Path $RepoRoot "$own/tests-result.json"));result=$result;compilations=0;oracleInvocations=0;historicalCommandsReplayed=$false})
$result|ConvertTo-Json -Depth 10
