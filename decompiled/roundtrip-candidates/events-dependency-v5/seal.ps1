. (Join-Path $PSScriptRoot 'common.ps1')
$inventory=Join-Path $scope 'inventory.json';if(Test-Path $inventory){throw 'Terminal inventory exists; no more writes'}
function Resolve-Pin([string]$p){if($p.StartsWith('${USERPROFILE}/')){Join-Path $env:USERPROFILE $p.Substring('${USERPROFILE}/'.Length)}elseif([IO.Path]::IsPathRooted($p)){$p}else{Join-Path $root $p}}
$before=@(Get-Content -LiteralPath (Join-Path $evidence 'protected-before.json') -Raw|ConvertFrom-Json)
$checks=@(foreach($pin in $before){$p=Resolve-Pin $pin.path;$after=if(Test-Path -LiteralPath $p){Hash $p}else{$null};[ordered]@{path=$pin.path;reason=$pin.reason;beforeSha256=$pin.sha256;afterSha256=$after;unchanged=($pin.sha256 -eq $after)}})
$sourceChecks=@(foreach($r in @(Get-Content -LiteralPath (Join-Path $evidence 'source-derivation.json') -Raw|ConvertFrom-Json)){$h=Hash (Join-Path $root $r.candidate);@{path=$r.candidate;beforeSha256=$r.candidateSha256;afterSha256=$h;unchanged=($r.candidateSha256 -eq $h)}})
$inputChecks=[Collections.Generic.List[object]]::new()
$target=Get-Content -LiteralPath (Join-Path $evidence 'target-inputs.json') -Raw|ConvertFrom-Json
foreach($pin in @($target.sources)+@($target.dependencies)+@($target.manifest)+@(Get-Content -LiteralPath (Join-Path $evidence 'tool-inputs.json') -Raw|ConvertFrom-Json)){
 $h=Hash (Join-Path $root $pin.path);$inputChecks.Add(@{path=$pin.path;beforeSha256=$pin.sha256;afterSha256=$h;unchanged=($pin.sha256 -eq $h)})
}
$unchanged=@($checks|Where-Object {!$_.unchanged}).Count -eq 0 -and @($sourceChecks|Where-Object {!$_.unchanged}).Count -eq 0 -and @($inputChecks|Where-Object {!$_.unchanged}).Count -eq 0
Save (Join-Path $scope 'protected-hashes.json') ([ordered]@{allProtectedUnchanged=$unchanged;protectedCount=$checks.Count;originalJarSha256=Hash $jar;donorSha256=Hash $donor;verifierSha256=Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');sealedEventsV5InventorySha256=Hash (Join-Path $root 'decompiled/roundtrip-candidates/events-v5/inventory.json');protected=$checks;candidateSourceChecks=$sourceChecks;measuredInputChecks=@($inputChecks)})
if(!$unchanged){throw 'Protected/input hash drift; do not seal'}
$doc=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-dependency-v5.md'
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -File|ForEach-Object FullName)+@($doc)
$rows=@($files|Sort-Object -Unique|ForEach-Object{[ordered]@{path=Rel $_;sha256=Hash $_;bytes=(Get-Item -LiteralPath $_).Length}})
# Final durable write; all operations following this line are read-only.
Save $inventory ([ordered]@{schema='events-dependency-v5-terminal-inventory-v1';relativeTo='repository root';selfExcluded=$true;artifacts=$rows})
$readback=Get-Content -LiteralPath $inventory -Raw|ConvertFrom-Json
foreach($r in $readback.artifacts){if((Hash (Join-Path $root $r.path)) -ne $r.sha256){throw 'Terminal inventory readback mismatch'}}
Write-Host "SEALED artifacts=$($rows.Count) protected=$($checks.Count) inventorySHA256=$(Hash $inventory)"
