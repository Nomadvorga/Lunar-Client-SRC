. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if(-not (Test-Path (Join-Path $evidence 'evidence.json')) -or -not (Test-Path (Join-Path $owned 'RESULT.md')) -or -not (Test-Path $note)){throw 'Complete result/doc/readback required before seal.'}
$protected=Get-Content (Join-Path $owned 'protected-hashes.json') -Raw|ConvertFrom-Json -Depth 100
foreach($inputState in $protected.inputs){
 $path=if([IO.Path]::IsPathRooted($inputState.path)){$inputState.path}else{Join-Path $root $inputState.path}
 if((Hash $path) -ne $inputState.beforeSha256){throw 'Protected input changed before seal.'}
}
$durable=@(Get-ChildItem $owned -File -Recurse|ForEach-Object {$_.FullName})+@($registeredManifest,$note)
if(@($durable|Where-Object {$_ -match '[/\\]build[/\\]' -or $_.EndsWith('.class')}).Count){throw 'Ignored build output or loose class in durable inventory.'}
$records=@($durable|Sort-Object -Unique|ForEach-Object {[ordered]@{path=(Relative $_);sha256=(Hash $_);bytes=(Get-Item -LiteralPath $_).Length}})
$inventory=Join-Path $owned 'inventory.json'
SaveJson ([ordered]@{schema='apollo-api-v5-terminal-inventory-v1';scope='Every durable owned artifact in apollo-api-v5 plus its new manifest and own documentation; excludes this inventory only.';files=$records;artifactCount=$records.Count;allProtectedInputsUnchanged=$true;compilerAndOracleReplayedForSeal=$false}) $inventory
$readback=Get-Content $inventory -Raw|ConvertFrom-Json -Depth 100
foreach($record in $readback.files){$path=Join-Path $root $record.path;if((Hash $path) -ne $record.sha256 -or (Get-Item -LiteralPath $path).Length -ne $record.bytes){throw 'Terminal inventory readback failed.'}}
if(@(Get-ChildItem $owned -File -Recurse).Count + 2 -ne $readback.files.Count + 1){throw 'Terminal inventory omits an owned artifact.'}
Write-Output ('inventory='+(Relative $inventory))
Write-Output ('sha256='+(Hash $inventory))
Write-Output ('artifacts='+$records.Count+' allProtectedInputsUnchanged=true')
