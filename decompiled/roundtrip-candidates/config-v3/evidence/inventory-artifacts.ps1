$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scope='decompiled/roundtrip-candidates/config-v3'
$build='fabric-mod/build/deobfuscation/roundtrip-agent-config-v3'
$inventory="$scope/evidence/artifact-inventory.json"
$paths=@(Get-ChildItem -LiteralPath $scope,$build -Recurse -File | ForEach-Object FullName)
$paths+=@((Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/config-v3.json'),(Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/config-v3.md'))
$records=@($paths | Sort-Object -Unique | Where-Object {[IO.Path]::GetRelativePath($root,$_).Replace('\','/') -cne $inventory} | ForEach-Object {
    $file=Get-Item -LiteralPath $_
    [ordered]@{path=[IO.Path]::GetRelativePath($root,$file.FullName).Replace('\','/');bytes=$file.Length;sha256=(Get-FileHash -LiteralPath $file.FullName -Algorithm SHA256).Hash.ToLowerInvariant()}
})
$result=[ordered]@{schema='config-v3-artifact-inventory-v1';scope='Owned v3 paths plus isolated config-v3 build only';excluded='This self-referential inventory file';artifactCount=$records.Count;files=$records}
[IO.File]::WriteAllText((Join-Path $root $inventory),($result | ConvertTo-Json -Depth 20)+"`n",[Text.UTF8Encoding]::new($false))
$invalid=@($records | Where-Object {(Get-FileHash -LiteralPath (Join-Path $root $_.path) -Algorithm SHA256).Hash.ToLowerInvariant() -cne $_.sha256})
if($invalid.Count){throw 'Artifact hash changed during final verification'}
[ordered]@{inventory=$inventory;artifactCount=$records.Count;hashesVerified=$true} | ConvertTo-Json
