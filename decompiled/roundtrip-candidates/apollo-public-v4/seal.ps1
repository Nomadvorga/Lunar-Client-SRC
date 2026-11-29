. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
$inventory=Join-Path $evidence 'artifact-hashes.json'
foreach($required in @('evidence.json','source-dispositions.json','source-repairs.json','trial-index.json','original-disassembly-command.json','evidence-readback.json')){
    if(-not (Test-Path (Join-Path $evidence $required))){throw ('Incomplete durable evidence: '+$required)}
}
if(-not (Test-Path $registeredManifest) -or -not (Test-Path $note)){throw 'Manifest/note missing.'}
$paths=@(Get-ChildItem $owned -Recurse -File | Where-Object {$_.FullName -ne $inventory} | ForEach-Object {$_.FullName})+@($registeredManifest,$note)
$records=@($paths | Sort-Object -Unique | ForEach-Object {[ordered]@{path=(Relative $_);bytes=(Get-Item -LiteralPath $_).Length;sha256=(Hash $_)}})
SaveJson ([ordered]@{schema='apollo-public-v4-final-artifact-inventory-v1';sealedAtUtc=[DateTime]::UtcNow.ToString('o');algorithm='SHA256';artifactCount=$records.Count;scope=@('Every file recursively below decompiled/roundtrip-candidates/apollo-public-v4/ including all authored sources, scripts, source snapshots, provenance, diagnostics and strict selected reports.','fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-public-v4.json','fabric-mod/docs/deobfuscation/roundtrip/apollo-public-v4.md');excludes=@('This self-referential inventory only.','Disposable fabric-mod/build outputs are outside durable scope; exact generated class/report hashes and commands are recorded by each trial and final evidence.');artifacts=$records}) $inventory
$verify=Get-Content $inventory -Raw | ConvertFrom-Json -Depth 100
foreach($artifact in $verify.artifacts){
    $path=Join-Path $root $artifact.path
    if((Hash $path) -ne $artifact.sha256 -or (Get-Item -LiteralPath $path).Length -ne $artifact.bytes){throw ('Inventory read-back failed: '+$artifact.path)}
}
$observed=@(Get-ChildItem $owned -File -Recurse | Where-Object {$_.FullName -ne $inventory} | ForEach-Object {Relative $_.FullName})+@((Relative $registeredManifest),(Relative $note))
if($observed.Count -ne $verify.artifactCount -or @($observed | Where-Object {$_ -notin $verify.artifacts.path}).Count){throw 'Inventory coverage failed.'}
Write-Output ('SEALED_PATH='+(Relative $inventory))
Write-Output ('SEALED_SHA256='+(Hash $inventory))
Write-Output ('SEALED_ARTIFACTS='+$records.Count)
# No durable writes after the inventory. Keep seal path/hash in final handoff.
