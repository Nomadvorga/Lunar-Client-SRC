#requires -Version 7.0
[CmdletBinding()]
param([string]$RepoRoot=(Join-Path $PSScriptRoot '../../..'))
Set-StrictMode -Version Latest
$ErrorActionPreference='Stop'
$RepoRoot=[IO.Path]::GetFullPath($RepoRoot)
. (Join-Path $PSScriptRoot 'MaterializeVerifiedSourcesV5.ps1') -RepoRoot $RepoRoot -LibraryOnly
$own='decompiled/roundtrip-candidates/verified-source-bundle-v5'
Vsb-Require (-not (Test-Path (Join-Path $RepoRoot "$own/tests-result.json"))) 'tests already completed; do not replay'
$testRoot='fabric-mod/build/verified-source-bundle-v5-tests-'+[guid]::NewGuid().ToString('N')
[void][IO.Directory]::CreateDirectory((Join-Path $RepoRoot $testRoot))
$selectionPath="$own/selection.json"
$original=[IO.File]::ReadAllText((Join-Path $RepoRoot $selectionPath))
$script:results=[Collections.Generic.List[object]]::new()
function Reject([string]$Name,[scriptblock]$Mutation,[string]$Expected,[string]$Destination='') {
    $m=ConvertFrom-Json -InputObject $original -AsHashtable -Depth 100
    & $Mutation $m
    $manifest="$testRoot/$Name.json"
    Vsb-NewJson (Join-Path $RepoRoot $manifest) $m
    if(-not $Destination){$Destination="$testRoot/output-$Name"}
    $caught=''
    try{[void](Vsb5-Materialize $RepoRoot $manifest $Destination $false)}catch{$caught=$_.Exception.Message}
    Vsb-Require ($caught -match $Expected) "negative control $Name did not fail as required: $caught"
    if($Name -cne 'existing-destination'){Vsb-Require (-not [IO.Directory]::Exists((Join-Path $RepoRoot $Destination))) "negative control wrote output: $Name"}
    $script:results.Add([ordered]@{name=$Name;status='PASS_REJECTED_BEFORE_OUTPUT';reason=$caught})
}
$positive=Vsb5-Materialize $RepoRoot $selectionPath "$testRoot/positive-no-write" $true
Vsb-Require ($positive.ordinary -eq 155 -and $positive.adapted -eq 23 -and $positive.sourceUnits -lt 178) 'positive validation or real source-unit deduplication failed'
$script:results.Add([ordered]@{name='authentic-155+23-and-source-unit-dedup';status='PASS';sourceUnits=$positive.sourceUnits;materialized=$false})
Reject 'source-drift' {param($m)$m.files[0].sha256='0'*64} 'changed hash'
Reject 'strict-proof-drift' {param($m)$f=@($m.files|Where-Object path -CEQ $m.classes[0].verificationReport.path)[0];$f.sha256='0'*64} 'changed hash'
Reject 'baseline-substitution' {param($m)$m.baselines[0].sha256='0'*64} 'baseline identities changed'
Reject 'input-traversal' {param($m)$m.files[0].path='../outside.json'} 'unsafe path'
Reject 'output-traversal' {param($m)} 'unsafe path' "$testRoot/../escape"
Reject 'rooted-output' {param($m)} 'unsafe relative path' 'C:/outside'
Reject 'reserved-device' {param($m)$m.files[0].destination='inputs/CON.txt'} 'unsafe path segment'
Reject 'case-output-collision' {param($m)$m.files[1].destination=$m.files[0].destination.ToUpperInvariant()} 'case-insensitive output collision'
Reject 'duplicate-class' {param($m)$m.classes+=@($m.classes[0])} 'baseline selection differs'
Reject 'omit-baseline-class' {param($m)$m.classes=@($m.classes|Select-Object -Skip 1)} 'baseline selection differs'
Reject 'explicit-source-conflict' {param($m)$m.classes[0].explicitSourceSha256='0'*64} 'explicit source selection'
Reject 'guessed-owner' {param($m)$m.classes[0].binding.declaredOwner='guessed/UnrecordedOwner'} 'source owner not explicitly declared'
Reject 'broken-adapted-chain' {param($m)$r=@($m.classes|Where-Object pipeline -CEQ adapted)[0];$r.transforms[0].inputClass.sha256='0'*64} 'broken or unsupported transformation chain'
Reject 'omit-byte-identical-stage' {param($m)$r=@($m.classes|Where-Object {$_.compileEvidence.path -match 'coordinates-v4'})[0];$r.transforms=@($r.transforms|Select-Object -Skip 1)} 'complete historical transformation sequence required'
Reject 'changed-transform-projection' {param($m)$r=@($m.classes|Where-Object pipeline -CEQ adapted)[0];$r.transforms[0].proofChecks[0].value='0'*64} 'proof projection changed'
Reject 'missing-lookup-view' {param($m)$r=@($m.classes|Where-Object {$_.compileEvidence.path -match 'coordinates-v4'})[0];$r.Remove('compileView')} 'lookup-view stage missing'
Reject 'hidden-partial-compilation' {param($m)$r=@($m.classes|Where-Object {$_.Contains('partialCompilationExplicit')})[0];$r.partialCompilationExplicit=$false} 'failed enclosing compilation must be explicit'
Reject 'original-archive-copy' {param($m)$m.files+=@([ordered]@{path=$m.originalJar.path;sha256=$m.originalJar.sha256;role='dependency';destination='inputs/disguised.txt';provenance=@($m.baselines[0])})} 'original/lookup-view bytes forbidden'
Reject 'loose-generated-class-copy' {param($m)$r=$m.classes[0].verifiedClass;$m.files+=@([ordered]@{path=$r.path;sha256=$r.sha256;role='evidence';destination='inputs/forbidden.class'})} 'target class copies forbidden'
Reject 'unselected-source-copy' {param($m)$s=@($m.files|Where-Object role -CEQ source)[0];$s.role='evidence'} 'unselected Java source disguised as support'
$magicPath="$testRoot/synthetic-magic.bin"
[IO.File]::WriteAllBytes((Join-Path $RepoRoot $magicPath),[byte[]]@(202,254,186,190))
Reject 'disguised-class-magic' {param($m)$m.files+=@([ordered]@{path=$magicPath;sha256=(Vsb-Hash (Join-Path $RepoRoot $magicPath));role='evidence';destination='inputs/magic.bin'})} 'disguised class bytes forbidden'
$existing="$testRoot/existing"
[void][IO.Directory]::CreateDirectory((Join-Path $RepoRoot $existing))
Reject 'existing-destination' {param($m)} 'destination already exists' $existing
$junction="$testRoot/junction"
[void](New-Item -ItemType Junction -Path (Join-Path $RepoRoot $junction) -Target (Join-Path $RepoRoot $own))
Reject 'junction-output' {param($m)} 'symlink/reparse point' "$junction/must-not-exist"
$duplicateJson="$testRoot/duplicate-json-key.json"
Vsb-NewText (Join-Path $RepoRoot $duplicateJson) '{"schema":"verified-source-selection-v5","schema":"hidden"}'
$caught='';try{[void](Vsb5-Materialize $RepoRoot $duplicateJson "$testRoot/no-duplicate-json" $false)}catch{$caught=$_.Exception.Message}
Vsb-Require ($caught -match 'duplicate JSON key') 'duplicate JSON keys not rejected'
$script:results.Add([ordered]@{name='duplicate-json-key';status='PASS_REJECTED_BEFORE_OUTPUT';reason=$caught})
$receipt=[ordered]@{schema='verified-source-bundle-tests-v5';status='PASS';tests=$script:results.Count;results=@($script:results);fixtureRoot=$testRoot;originalTargetClassesSynthesizedOrExecuted=$false;compilations=0;oracleInvocations=0;realFreezePerformed=$false}
Vsb-NewJson (Join-Path $RepoRoot "$own/tests-result.json") $receipt
[ordered]@{status='PASS';tests=$script:results.Count;sourceUnits=$positive.sourceUnits;receiptSha256=(Vsb-Hash (Join-Path $RepoRoot "$own/tests-result.json"))}|ConvertTo-Json
