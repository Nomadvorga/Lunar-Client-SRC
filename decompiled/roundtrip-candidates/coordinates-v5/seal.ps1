. "$PSScriptRoot/common.ps1"
if(Test-Path "$scope/inventory.json"){throw 'Terminal inventory exists; do not reseal blindly'}
$before=@(Get-Content -Raw "$evidence/protected-before.json"|ConvertFrom-Json)
$checks=@()
foreach($r in $before){$after=Hash $r.path;$checks+=[ordered]@{path=$r.path;before=$r.sha256;after=$after;unchanged=($r.sha256 -ceq $after)}}
if(@($checks|Where-Object {-not $_.unchanged}).Count){Json "$scope/protected-hashes.json" ([ordered]@{allUnchanged=$false;records=$checks});throw 'Protected input drift; do not claim completion'}
Json "$scope/protected-hashes.json" ([ordered]@{schema='coordinates-v5-protected-inputs-v1';beforeSnapshot=(Record "$evidence/protected-before.json");count=$checks.Count;allUnchanged=$true;originalJarSha256=(Hash 'lunar-original.jar');verifierSha256=(Hash "$tools/RecoveredClassVerifier.java");records=$checks})
$doc='fabric-mod/docs/deobfuscation/roundtrip/coordinates-v5.md'
$ownedFiles=@(Get-ChildItem -LiteralPath $scope -Recurse -File|Sort-Object FullName)
if(@($ownedFiles|Where-Object Extension -eq '.class').Count){throw 'Loose class bytes in durable evidence'}
$records=@($ownedFiles|ForEach-Object {Record $_})
$records+=Record $doc
Json "$scope/inventory.json" ([ordered]@{schema='coordinates-v5-terminal-inventory-v1';selfExcluded=$true;root='workspace';ownedScope=$scope;otherOwnedPath=$doc;ignoredBuildOutputsEnumeratedAsDurable=$false;artifactCount=$records.Count;artifacts=$records})
# Terminal read-back: no writes follow this inventory creation.
$inventory=Get-Content -Raw "$scope/inventory.json"|ConvertFrom-Json
foreach($r in $inventory.artifacts){if((Hash $r.path) -cne $r.sha256){throw "Inventory drift: $($r.path)"}}
$protected=Get-Content -Raw "$scope/protected-hashes.json"|ConvertFrom-Json
if(-not $protected.allUnchanged -or $protected.count -ne 639){throw 'Protected summary mismatch'}
$result=Get-Content -Raw "$evidence/trial-02-biome/captured-strict.json"|ConvertFrom-Json
if($result.selected -ne 3 -or $result.matched -ne 3){throw 'Unexpected final verdict'}
[pscustomobject]@{inventoryPath="$scope/inventory.json";inventorySha256=(Hash "$scope/inventory.json");artifactCount=$inventory.artifactCount;protectedCount=$protected.count;protectedHashesSha256=(Hash "$scope/protected-hashes.json");allProtectedUnchanged=$protected.allUnchanged;originalJarSha256=$protected.originalJarSha256;verifierSha256=$protected.verifierSha256;newOrdinary=0;newAdapted=3}|ConvertTo-Json
