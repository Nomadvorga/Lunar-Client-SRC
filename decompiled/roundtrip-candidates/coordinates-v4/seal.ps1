. "$PSScriptRoot/common.ps1"
$doc='docs/deobfuscation/roundtrip/coordinates-v4.md'
$seal="$scope/FINAL-SHA256-INVENTORY.json"
if(Test-Path $seal){throw 'Sealed scope: no further writes permitted'}
if(-not (Test-Path $doc)){throw 'Final report missing'}
$trials=@(Get-ChildItem -LiteralPath $evidence -Directory -Filter 'trial-*'|Sort-Object Name)
if($trials.Count -gt 3){throw 'Source-experiment cap exceeded'}
foreach($t in $trials){if(-not (Test-Path (Join-Path $t.FullName 'result.json'))){throw "Incomplete trial: $($t.Name)"}}
Json "$evidence/protected-final.json" @(Check-Protected)
$results=@($trials|ForEach-Object {Get-Content -Raw (Join-Path $_.FullName 'result.json')|ConvertFrom-Json})
$capturePath="$evidence/trial-02-renderer-sequence/capture-result.json"
$capture=Get-Content -Raw $capturePath|ConvertFrom-Json
if($capture.status -cne 'STRUCTURAL_MATCH' -or $capture.stage.matched -ne 3){throw 'Final selected match missing'}
if(-not (Test-Path "$evidence/selected-audit.json")){throw 'Selected evidence audit missing'}
Json "$evidence/final-result.json" ([ordered]@{schema='coordinates-v4-final-v1';date='2026-11-29';status='STRUCTURAL_MATCH';originalJarSha256=(Hash 'lunar-original.jar');strictOracleSha256=(Hash "$tools/RecoveredClassVerifier.java");sourceExperiments=$trials.Count;sourceExperimentLimit=3;trials=$results;selectedPostbuildResult=$capture;selectedAudit=(Record "$evidence/selected-audit.json");protectedInputsUnchanged=$true;adHocFieldRenames=$false;originalCodeOrFramesGrafted=$false;targetClassesLoadedOrExecuted=$false;sourceTextIdentityProven=$false;fullCoordinatesRecovered=$false;runtimeTested=$false;ordinaryLedgerEntriesAdded=0;postbuildSelectedMatches=3;scopeSealedAfterInventory=$true})
$authored=@(Get-ChildItem -LiteralPath $scope -Recurse -File|Where-Object {$_.FullName -ne (Abs $seal)}|ForEach-Object {$_.FullName.Substring($root.Length+1).Replace('\','/')})+@($doc)
$manifestPath="$tools/roundtrip-batches/coordinates-v4.json"
if(Test-Path $manifestPath){$authored+=@($manifestPath)}
$buildFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File|ForEach-Object {$_.FullName.Substring($root.Length+1).Replace('\','/')})
$inventory=[ordered]@{schema='coordinates-v4-sha256-seal-v1';self=$seal;selfExcluded=$true;instructions='This is the final authored file. Do not change any scope, report, manifest or evidence after this seal.';files=@($authored|Sort-Object -Unique|ForEach-Object {Record $_});buildArtifacts=@($buildFiles|Sort-Object -Unique|ForEach-Object {Record $_})}
Json $seal $inventory
foreach($r in @($inventory.files)+@($inventory.buildArtifacts)){if((Hash $r.path) -cne $r.sha256){throw "Final inventory verification failed: $($r.path)"}}
[ordered]@{seal=$seal;sha256=(Hash $seal);authoredFiles=$inventory.files.Count;buildArtifacts=$inventory.buildArtifacts.Count;noFurtherWrites=$true}|ConvertTo-Json
