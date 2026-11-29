. (Join-Path $PSScriptRoot 'common.ps1')
$inventory=Join-Path $scope 'inventory.json';if(Test-Path $inventory){throw 'Terminal inventory exists; do not write again'}
$before=@(Get-Content -LiteralPath (Join-Path $evidence 'protected-before.json') -Raw|ConvertFrom-Json)
$checks=@(foreach($pin in $before){$p=if([IO.Path]::IsPathRooted($pin.path)){$pin.path}else{Join-Path $root $pin.path};$after=if(Test-Path -LiteralPath $p){Hash $p}else{$null};[ordered]@{path=$pin.path;beforeSha256=$pin.sha256;afterSha256=$after;unchanged=($after -eq $pin.sha256)}})
$sourceChecks=@(foreach($pin in @(Get-Content -LiteralPath (Join-Path $evidence 'source-derivation.json') -Raw|ConvertFrom-Json)){@{path=$pin.candidate;initialSha256=$pin.candidateSha256;currentSha256=Hash (Join-Path $root $pin.candidate);byteIdentical=((Hash (Join-Path $root $pin.candidate)) -eq $pin.candidateSha256)}})
$trialInputChecks=@(foreach($f in Get-ChildItem -LiteralPath $evidence -File -Filter '*-inputs.json'){
 $r=Get-Content -LiteralPath $f.FullName -Raw|ConvertFrom-Json
 foreach($p in @($r.dependencies)+@($r.source)+@($r.manifest)){
  if(!$p -or !$p.path){continue};$after=Hash (Join-Path $root $p.path);@{receipt=Rel $f.FullName;path=$p.path;beforeSha256=$p.sha256;afterSha256=$after;unchanged=($after -eq $p.sha256)}
 }
})
$allProtected=@($checks|Where-Object {!$_.unchanged}).Count -eq 0 -and @($sourceChecks|Where-Object {!$_.byteIdentical}).Count -eq 0 -and @($trialInputChecks|Where-Object {!$_.unchanged}).Count -eq 0
Save (Join-Path $scope 'protected-hashes.json') ([ordered]@{allProtectedUnchanged=$allProtected;originalJarSha256=Hash $jar;verifierSha256=Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');protectedCount=$checks.Count;protected=$checks;candidateSources=$sourceChecks;trialInputs=$trialInputChecks})
if(!$allProtected){throw 'Protected inputs changed; inspect before sealing'}
$docs=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-v5.md'
$manifest=Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v5.json'
$files=@(Get-ChildItem -LiteralPath $scope -File -Recurse|ForEach-Object FullName)+@($docs,$manifest)
$rows=@($files|Sort-Object -Unique|ForEach-Object{[ordered]@{path=Rel $_;sha256=Hash $_;bytes=(Get-Item -LiteralPath $_).Length}})
# This is the final durable write. All following operations only read.
Save $inventory ([ordered]@{schema='events-v5-terminal-inventory-v1';relativeTo='repository root';inventoryExcludesItself=$true;artifacts=$rows})
$readback=Get-Content -LiteralPath $inventory -Raw|ConvertFrom-Json
foreach($row in $readback.artifacts){if((Hash (Join-Path $root $row.path)) -ne $row.sha256){throw 'Terminal readback hash mismatch'}}
Write-Host "SEALED artifacts=$($rows.Count) protected=$($checks.Count) inventorySHA256=$(Hash $inventory)"
