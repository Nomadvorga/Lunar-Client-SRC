. (Join-Path $PSScriptRoot 'common.ps1')
$inventory=Join-Path $scope 'inventory.json'
if(Test-Path $inventory){throw 'Already sealed; read only'}
$protected=Get-Content (Join-Path $scope 'protected-hashes.json') -Raw|ConvertFrom-Json
foreach($f in $protected.files){$p=if([IO.Path]::IsPathRooted($f.path)){$f.path}else{Join-Path $root $f.path};if((Hash $p) -ne $f.beforeSha256){throw 'Protected byte drift'}}
$result=Get-Content (Join-Path $scope 'RESULT.json') -Raw|ConvertFrom-Json
if($result.newAdapted -ne 46 -or -not $result.noBackgroundMutationsRemain){throw 'Result not terminal'}
$doc=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-payload-v7.md'
if((Hash $doc) -ne (Hash (Join-Path $scope 'RESULT.md'))){throw 'Document differs from result'}
$rows=@(@(Get-ChildItem -LiteralPath $scope -Recurse -File|ForEach-Object FullName)+@($doc)|Sort-Object -Unique|ForEach-Object{@{path=Rel $_;sha256=Hash $_;bytes=(Get-Item -LiteralPath $_).Length}})
if(@($rows|Where-Object path -match '\\').Count){throw 'Nonportable inventory path'}
Save $inventory @{schema='events-payload-v7-terminal-inventory';excludesOnlySelf=$true;files=$rows;artifactCount=$rows.Count;noBackgroundMutationsRemain=$true;allProtectedUnchanged=$true}
# No further writes after this inventory. Verify all durable owned paths and hashes.
$read=Get-Content $inventory -Raw|ConvertFrom-Json
$actual=@(@(Get-ChildItem -LiteralPath $scope -Recurse -File|Where-Object FullName -ne $inventory|ForEach-Object FullName)+@($doc)|Sort-Object -Unique|ForEach-Object{Rel $_})
if((($actual|Sort-Object)-join "`n") -ne ((@($read.files.path)|Sort-Object)-join "`n")){throw 'Incomplete terminal inventory'}
foreach($f in $read.files){if((Hash (Join-Path $root $f.path)) -ne $f.sha256){throw 'Terminal artifact drift'}}
[ordered]@{status='SEALED';inventory=Rel $inventory;sha256=Hash $inventory;artifacts=$read.artifactCount;newOrdinary=0;newAdapted=46;completeSourceUnits=36;noBackgroundMutationsRemain=$true}|ConvertTo-Json
