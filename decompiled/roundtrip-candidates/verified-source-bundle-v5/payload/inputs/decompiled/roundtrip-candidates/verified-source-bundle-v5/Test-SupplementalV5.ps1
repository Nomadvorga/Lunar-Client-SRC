#requires -Version 7.0
<# A new materially distinct control after the completed initial 25 controls:
   remove an actually byte-identical intermediate stage. No prior suite replay. #>
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$RepoRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $PSScriptRoot 'MaterializeVerifiedSourcesV5.ps1') -RepoRoot $RepoRoot -LibraryOnly
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
Vsb-Require (-not (Test-Path (Join-Path $RepoRoot "$own/supplemental-tests-result.json"))) 'supplemental control already completed'
$manifestData=Vsb-Json (Join-Path $RepoRoot "$own/selection.json")
$row=@($manifestData.classes|Where-Object {$_.compileEvidence.path -match 'render-input-v4'})[0]
$omitted=@($row.transforms|Where-Object {$_.inputClass.sha256 -ceq $_.outputClass.sha256})
Vsb-Require ($omitted.Count -eq 1) 'fixture must omit an actually byte-identical stage'
$row.transforms=@($row.transforms|Where-Object {$_.inputClass.sha256 -cne $_.outputClass.sha256})
$fixture='fabric-mod/build/verified-source-bundle-v5-supplement-'+[guid]::NewGuid().ToString('N')
$fixtureManifest="$fixture/omit-identical-stage.json";$destination="$fixture/must-not-materialize"
Vsb-NewJson (Join-Path $RepoRoot $fixtureManifest) $manifestData
$caught=''
try{[void](Vsb5-Materialize $RepoRoot $fixtureManifest $destination $false)}catch{$caught=$_.Exception.Message}
Vsb-Require ($caught -match 'complete historical transformation sequence required') 'byte-identical omission did not fail for the required reason'
Vsb-Require (-not (Test-Path (Join-Path $RepoRoot $destination))) 'negative control wrote output'
Vsb-NewJson (Join-Path $RepoRoot "$own/supplemental-tests-result.json") ([ordered]@{
    schema='verified-source-supplemental-controls-v5';status='PASS';tests=1;name='omit-actual-byte-identical-intermediate-stage'
    entry=$row.entry;omittedStage=$omitted[0].name;identicalEndpointSha256=$omitted[0].inputClass.sha256
    requiredFailure=$caught;outputCreated=$false;initialSuiteReplayed=$false;sourceSelectionSha256=(Vsb-Hash (Join-Path $RepoRoot "$own/selection.json"))
    compilerInvocations=0;oracleInvocations=0;materializations=0
})
[ordered]@{status='PASS';tests=1;omittedActualByteIdenticalStage=$true;materializations=0}|ConvertTo-Json
