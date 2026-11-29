. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
foreach($path in @((Join-Path $owned 'RESULT.md'),(Join-Path $owned 'protected-hashes.json'),(Join-Path $evidence 'evidence.json'),$note)){if(-not (Test-Path $path)){throw 'Result, doc, protected hashes and final evidence must exist before sealing.'}}
$protected=Get-Content (Join-Path $owned 'protected-hashes.json') -Raw|ConvertFrom-Json -Depth 100
foreach($record in $protected.inputs){$path=if([IO.Path]::IsPathRooted($record.path)){$record.path}else{Join-Path $root $record.path};if((Hash $path) -ne $record.beforeSha256){throw 'Protected input changed before terminal seal.'}}
$carry=Get-Content (Join-Path $evidence 'carry-receipt.json') -Raw|ConvertFrom-Json -Depth 100
foreach($closure in $carry.selectedCompleteClosures){if((Hash (Join-Path $owned ('sources/'+$closure.source))) -ne $closure.sourceSha256){throw 'Carried source snapshot changed before seal.'}}
foreach($record in @($carry.toolArchive,$carry.rawClassArchive,$carry.newlyWrittenExpectedInputSnapshot)+@($carry.dependencies|ForEach-Object {$_.copy})){if((Hash (Join-Path $root $record.path)) -ne $record.sha256){throw 'Carried tool/archive/dependency/snapshot identity changed before seal.'}}
if((Hash (Join-Path $owned 'tools/PruneDeadFrameLocals.java')) -ne $carry.pruningSource.sha256 -or (Hash (Join-Path $owned 'tools/RecoveredClassVerifier.java')) -ne $carry.oracleSource.sha256){throw 'Carried unchanged tool source changed before seal.'}
$measurement=Get-Content (Join-Path $evidence 'measurement.json') -Raw|ConvertFrom-Json -Depth 100
if($measurement.newClassArchive -and (Hash (Join-Path $root $measurement.newClassArchive.path)) -ne $measurement.newClassArchive.sha256){throw 'New output archive changed before seal.'}
$files=@(Get-ChildItem $owned -File -Recurse|ForEach-Object {$_.FullName})+@($note)
if(@($files|Where-Object {$_ -match '[/\\]build[/\\]' -or $_.EndsWith('.class')}).Count){throw 'Loose class or ignored build output cannot be claimed as durable.'}
$records=@($files|Sort-Object -Unique|ForEach-Object {FileRecord $_})
$inventory=Join-Path $owned 'inventory.json'
SaveJson ([ordered]@{schema='apollo-api-frame-v5-terminal-inventory-v1';scope='Only new apollo-api-frame-v5 durable subtree and its new Fabric roundtrip doc; excludes this inventory itself. No initial apollo-api-v5 artifact is owned or rewritten.';artifactCount=$records.Count;files=$records;allProtectedInputsUnchanged=$true;initialImmutableInventorySha256=(Hash (Join-Path $prior 'inventory.json'));compilerOrOracleReplayedForSeal=$false}) $inventory
$saved=Get-Content $inventory -Raw|ConvertFrom-Json -Depth 100
foreach($record in $saved.files){$path=Join-Path $root $record.path;if((Hash $path) -ne $record.sha256 -or (Get-Item -LiteralPath $path).Length -ne $record.bytes){throw 'Final inventory content readback failed.'}}
if(@(Get-ChildItem $owned -File -Recurse).Count -ne $saved.files.Count){throw 'New-scope inventory completeness differs (own files incl inventory plus one external doc).'}
Write-Output ('inventory='+(Relative $inventory))
Write-Output ('sha256='+(Hash $inventory))
Write-Output ('artifacts='+$saved.files.Count+' allProtectedInputsUnchanged=true initialInventorySha256='+(Hash (Join-Path $prior 'inventory.json')))
