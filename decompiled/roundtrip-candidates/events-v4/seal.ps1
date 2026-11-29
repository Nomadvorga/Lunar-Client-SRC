$ErrorActionPreference='Stop'
$scope=$PSScriptRoot;$root=(Resolve-Path (Join-Path $scope '../../..')).Path
$inventory=Join-Path $scope 'evidence/sha256-inventory.json'
if(Test-Path $inventory){throw 'Already sealed; no writes permitted.'}
$required=@((Join-Path $scope 'evidence/proof-01/final-result.json'),(Join-Path $scope 'evidence/proof-01/all-selected-statuses.json'),(Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-v4.md'),(Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v4.json'))
foreach($p in $required){if(-not(Test-Path $p)){throw "Missing final input: $p"}}
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -File|Where-Object{$_.FullName-ne$inventory}|ForEach-Object FullName)+@($required[2],$required[3])
$items=@($files|Sort-Object -Unique|ForEach-Object{[ordered]@{path=[IO.Path]::GetRelativePath($root,$_).Replace('\','/');sha256=(Get-FileHash -LiteralPath $_ -Algorithm SHA256).Hash.ToLowerInvariant();bytes=(Get-Item -LiteralPath $_).Length}})
$value=[ordered]@{schema='events-v4-sha256-inventory-v1';sealedUtc=[DateTimeOffset]::UtcNow.ToString('o');selfExcluded=$true;inventoryPath=[IO.Path]::GetRelativePath($root,$inventory).Replace('\','/');authoredSourceScriptDocManifestAndEvidenceFiles=$items.Count;files=$items;buildOutputs='All designated build output SHA-256 values are pinned by evidence/proof-01/build-artifact-inventory.json, itself inventoried here.';sealRule='This inventory is the final write by the events-v4 agent; do not modify any authored file after it.'}
$value|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $inventory -Encoding utf8NoBOM
# Read-only verification of the completed seal. No writes follow.
$read=Get-Content -LiteralPath $inventory -Raw|ConvertFrom-Json
foreach($f in $read.files){$p=Join-Path $root $f.path;if((Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()-ne$f.sha256){throw "Seal read-back differs: $($f.path)"}}
[ordered]@{inventory=$read.inventoryPath;sha256=(Get-FileHash -LiteralPath $inventory -Algorithm SHA256).Hash.ToLowerInvariant();files=$read.files.Count;readBackVerified=$true;noFurtherWrites=$true}|ConvertTo-Json
