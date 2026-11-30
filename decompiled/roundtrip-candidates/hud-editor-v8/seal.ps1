$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scope='decompiled/roundtrip-candidates/hud-editor-v8'
$doc='fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v8.md'
if(Test-Path "$scope/inventory.json"){throw 'Already sealed; no replay'}
if(Test-Path "$scope/RESULT.md"){throw 'Finalization already ran; inspect instead of retrying'}
& "$scope/invoke.ps1" -Name 'finalize-01' -Script "$scope/finalize.cjs"
if($LASTEXITCODE -ne 0){throw 'Finalization failed; inspect retained output before any further write'}
$paths=@(Get-ChildItem -LiteralPath $scope -Recurse -File | ForEach-Object {$_.FullName})
$paths+=@((Get-Item -LiteralPath $doc).FullName)
$byPath=@{}
$rows=@(foreach($p in $paths){
    $resolved=(Get-Item -LiteralPath $p).FullName
    $rel=[System.IO.Path]::GetRelativePath($root,$resolved).Replace('\','/')
    if($rel -eq "$scope/inventory.json"){throw 'Inventory existed before final enumeration'}
    $key=$rel.ToLowerInvariant()
    $h=(Get-FileHash -LiteralPath $resolved -Algorithm SHA256).Hash.ToLower()
    if($byPath.ContainsKey($key)){if($byPath[$key] -ne $h){throw 'Conflicting terminal path alias'};continue}
    $byPath[$key]=$h
    [ordered]@{path=$rel;sha256=$h;bytes=(Get-Item -LiteralPath $resolved).Length;classification='durable-owned-artifact'}
})
$sorted=@($rows | Sort-Object -Property path)
$inventory=[ordered]@{schema='hud-editor-v8-terminal-inventory-v1';createdAt=(Get-Date).ToUniversalTime().ToString('o');scope=$scope;matchingDocument=$doc;excludedOnly="$scope/inventory.json";rowCount=$sorted.Length;backgroundMutationsRemaining=0;rows=$sorted}
$json=$inventory | ConvertTo-Json -Depth 10
[System.IO.File]::WriteAllText((Join-Path $root "$scope/inventory.json"),$json+"`n",[System.Text.UTF8Encoding]::new($false))
# The inventory above is the last durable write. Everything below is read-only.
$readback=Get-Content -LiteralPath "$scope/inventory.json" -Raw | ConvertFrom-Json
if($readback.rows.Count -ne $sorted.Length){throw 'Inventory readback count'}
foreach($r in $readback.rows){if((Get-FileHash -LiteralPath $r.path -Algorithm SHA256).Hash.ToLower() -ne $r.sha256){throw "Terminal artifact drift: $($r.path)"}}
$current=@(Get-ChildItem -LiteralPath $scope -Recurse -File | Where-Object {$_.Name -ne 'inventory.json'})
if($current.Length+1 -ne $readback.rows.Count){throw 'Terminal artifact inventory coverage'}
$terminalHash=(Get-FileHash -LiteralPath "$scope/inventory.json" -Algorithm SHA256).Hash.ToLower()
[ordered]@{sealed=$true;inventory="$scope/inventory.json";inventorySHA256=$terminalHash;durableArtifacts=$readback.rows.Count;ordinary=0;adapted=0;newAcceptedCompleteUnits=0;newAcceptedMixedUnits=0;newAcceptedPartialUnits=0;retainedCompleteNonmatches=1;backgroundMutationsRemaining=0} | ConvertTo-Json -Depth 6
exit 0
