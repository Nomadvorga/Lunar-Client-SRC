param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='run-03')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/compiler-namespace-view'
$evidence=$scope+'/evidence/'+$Run
$summary=Get-Content -LiteralPath ($evidence+'/summary.json') -Raw|ConvertFrom-Json
$build=$summary.build
function Abs([string]$p){[IO.Path]::GetFullPath((Join-Path $workspace $p))}
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function Save([string]$p,$v){if(Test-Path -LiteralPath $p){throw ('Finalization is immutable: '+$p)};[IO.File]::WriteAllText((Abs $p),($v|ConvertTo-Json -Depth 80)+"`n",[Text.UTF8Encoding]::new($false))}
foreach($f in @($summary.toolSource,$summary.reproduction,$summary.oracle,$summary.successfulPriorSource)+@($summary.rawGenerated)+@($summary.restoredGenerated)){
    if((Hash $f.path) -ne $f.sha256){throw ('Final input/output drift: '+$f.path)}
}
$protected=Get-Content -LiteralPath ($evidence+'/preservation.json') -Raw|ConvertFrom-Json
foreach($f in $protected){if((Hash $f.path) -ne $f.beforeSha256 -or $f.beforeSha256 -ne $f.afterSha256){throw ('Protected input drift: '+$f.path)}}
$recorded=Get-Content -LiteralPath ($evidence+'/build-artifact-inventory.json') -Raw|ConvertFrom-Json
foreach($f in $recorded){if((Hash $f.path) -ne $f.sha256){throw ('Build artifact drift: '+$f.path)}}
$test=Get-Content -LiteralPath ($evidence+'/test-results.json') -Raw|ConvertFrom-Json
if($test.passed -ne @($test.tests).Count -or @($test.tests|Where-Object status -ne 'PASS').Count -ne 0 -or $test.skipped -ne 0){throw 'Test result ledger inconsistent'}
$audit=Get-Content -LiteralPath ($build+'/real-view/audit.jsonl')|ForEach-Object{$_|ConvertFrom-Json}
$zip=[IO.Compression.ZipFile]::OpenRead((Abs 'lunar-original.jar'));try{$count=$zip.Entries.Count}finally{$zip.Dispose()}
if(@($audit).Count -ne $count){throw 'Input ZIP audit is not exhaustive'}
$selected=@($audit|Where-Object status -eq 'TRANSFORMED')
if($selected.Count -ne 3 -or @($selected|Where-Object{-not $_.forwardInverseCanonicalIdentity -or $_.canonicalInputSha256 -ne $_.canonicalInverseSha256}).Count -ne 0){throw 'Selected canonical identities inconsistent'}
$restore=Get-Content -LiteralPath ($build+'/real-restored/audit.jsonl')|ForEach-Object{$_|ConvertFrom-Json}
if(@($restore).Count -ne @($summary.rawGenerated).Count -or @($restore|Where-Object{-not $_.inverseForwardCanonicalIdentity -or $_.canonicalInputSha256 -ne $_.canonicalForwardSha256 -or @($_.flagChanges).Count -ne 0}).Count -ne 0){throw 'Generated inverse identities inconsistent'}
$receipts=Get-ChildItem -LiteralPath $evidence -File -Filter '*-result.json'
foreach($receipt in $receipts){$r=Get-Content -LiteralPath $receipt.FullName -Raw|ConvertFrom-Json;$expected=if($receipt.Name -match 'strict-'){1}else{0};if($r.exitCode -ne $expected){throw ('Unexpected process exit '+$receipt.Name)}}
foreach($kind in @('raw','restored')){$r=Get-Content -LiteralPath ($evidence+'/'+$kind+'-strict.json') -Raw|ConvertFrom-Json;if($r.selected -ne 1 -or $r.matched -ne 0 -or $r.mismatched -ne 1 -or $r.unresolved -ne 0){throw 'Unexpected strict scope/status'}}
$schema=Get-Content -LiteralPath ($scope+'/config.schema.json') -Raw|ConvertFrom-Json
if($schema.properties.schemaVersion.const -ne 1){throw 'Unexpected schema version'}
Save ($evidence+'/finalization.json') ([ordered]@{status='VERIFIED';testsPassed=$test.passed;skipped=$test.skipped;allTestLedgerEntriesPass=$true;allOriginalZipEntriesAudited=$count;selectedCanonicalIdentities=$selected.Count;allGeneratedCanonicalIdentities=@($restore).Count;protectedArtifactsRechecked=$protected.Count;buildArtifactsRechecked=$recorded.Count;processReceiptsChecked=$receipts.Count;strictOracleUnchanged=$true;strictRaw='MISMATCH';strictRestored='MISMATCH';ordinarySourceOnlyMatch=$false;runtimeClaim=$false;source=(Record $summary.toolSource.path);documentation=(Record 'fabric-mod/docs/deobfuscation/roundtrip/compiler-namespace-view.md');schema=(Record ($scope+'/config.schema.json'));finalizer=(Record ($scope+'/finalize.ps1'))})
$finalInventory=$evidence+'/final-artifact-inventory.json'
$durable=@(Get-ChildItem -LiteralPath $scope -Recurse -File|Where-Object{$_.FullName -ne (Abs $finalInventory)}|ForEach-Object{Record $_.FullName})
$durable+=@(Record $summary.toolSource.path;Record 'fabric-mod/docs/deobfuscation/roundtrip/compiler-namespace-view.md')
Save $finalInventory ([ordered]@{selfExcluded=$true;files=$durable})
Write-Output ('VERIFIED '+$test.passed+' assertions; '+$count+' original ZIP entries audited; '+$protected.Count+' protected inputs; final inventory SHA-256 '+(Hash $finalInventory))
