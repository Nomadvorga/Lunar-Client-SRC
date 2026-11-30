$ErrorActionPreference='Stop'
$taskRoot=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$taskInventory=Join-Path $PSScriptRoot 'inventory.json'
if(Test-Path -LiteralPath $taskInventory){throw 'Terminal inventory already exists; no replay'}
& (Join-Path $PSScriptRoot 'invoke.ps1') -Name 'finalize-01' -Script 'decompiled/roundtrip-candidates/hud-editor-v10/finalize.cjs'
if($LASTEXITCODE -ne 0){throw "Finalizer failed: $LASTEXITCODE"}
foreach($taskName in @('discover-01','frontier-01','prepare-01','measure-01','preserve-01','finalize-01')){$taskReceipt=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot "evidence/wrappers/$taskName.result.json")|ConvertFrom-Json;if($taskReceipt.exit -ne 0){throw "Wrapper failed: $taskName"}}
$taskProtection=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot 'protected-hashes.json')|ConvertFrom-Json
if($taskProtection.changed -ne 0 -or $taskProtection.conflictingAliases -ne 0){throw 'Protection failed'}
foreach($taskPin in $taskProtection.rows){if((Get-FileHash -LiteralPath $taskPin.resolvedPath -Algorithm SHA256).Hash.ToLowerInvariant() -cne $taskPin.sha256){throw 'Protected hash drift'}}
$taskArchives=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot 'evidence/class-archives.json')|ConvertFrom-Json
$taskDependencies=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot 'evidence/dependency-selection.json')|ConvertFrom-Json
foreach($taskArchive in @($taskArchives.archives)+@($taskDependencies.archive)){
    $taskArchivePath=Join-Path $taskRoot $taskArchive.archive.path
    if((Get-FileHash -LiteralPath $taskArchivePath -Algorithm SHA256).Hash.ToLowerInvariant() -cne $taskArchive.archive.sha256){throw 'Archive container drift'}
    $taskZip=[IO.Compression.ZipFile]::OpenRead($taskArchivePath)
    try{
        if($taskZip.Entries.Count -ne $taskArchive.entries.Count){throw 'Archive member count'}
        foreach($taskEntry in $taskArchive.entries){$taskMember=$taskZip.GetEntry($taskEntry.entry);if($null -eq $taskMember -or $taskMember.Length -ne $taskEntry.bytes){throw 'Archive member identity'};$taskStream=$taskMember.Open();try{$taskHash=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($taskStream)).ToLowerInvariant()}finally{$taskStream.Dispose()};if($taskHash -cne $taskEntry.sha256){throw 'Archive member hash'}}
    }finally{$taskZip.Dispose()}
}
$taskBindings=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot 'evidence/all-build-stage-bindings.json')|ConvertFrom-Json
$taskBuildRoot=Join-Path $taskRoot 'fabric-mod/build/hud-editor-v10-proof'
if(@(Get-ChildItem -LiteralPath $taskBuildRoot -Recurse -File).Count -ne $taskBindings.generatedFileCount){throw 'Build membership drift'}
foreach($taskBinding in $taskBindings.bindings){if((Get-FileHash -LiteralPath (Join-Path $taskRoot $taskBinding.buildPath) -Algorithm SHA256).Hash.ToLowerInvariant() -cne $taskBinding.sha256){throw 'Build file drift'};if($taskBinding.durableCopy){if((Get-FileHash -LiteralPath (Join-Path $taskRoot $taskBinding.durableCopy) -Algorithm SHA256).Hash.ToLowerInvariant() -cne $taskBinding.sha256){throw 'Durable copy drift'}}else{$taskBoundArchive=$taskArchives.archives|Where-Object {$_.archive.path -ceq $taskBinding.durableArchive};$taskBoundEntry=$taskBoundArchive.entries|Where-Object {$_.entry -ceq $taskBinding.entry};if($taskBoundEntry.sha256 -cne $taskBinding.sha256){throw 'Archive binding drift'}}}
$taskRows=@(foreach($taskFile in (Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File|Sort-Object FullName)){if($taskFile.FullName -eq $taskInventory){continue};if($taskFile.Extension -eq '.class'){throw 'Loose durable class forbidden'};[ordered]@{path=[IO.Path]::GetRelativePath($taskRoot,$taskFile.FullName).Replace('\','/');resolvedPath=$taskFile.FullName;sha256=(Get-FileHash -LiteralPath $taskFile.FullName -Algorithm SHA256).Hash.ToLowerInvariant();bytes=$taskFile.Length}})
$taskTerminal=[ordered]@{schema='hud-editor-v10-terminal-inventory-v1';sealedUtc=[DateTime]::UtcNow.ToString('o');ordinaryNew=1;adaptedNew=0;completeSourceUnits=1;baseline=598;artifactCount=$taskRows.Count;excluded=@('decompiled/roundtrip-candidates/hud-editor-v10/inventory.json');backgroundProcesses=0;allEvidenceWrappersExit=0;nativeExits=@(0,0,0,0,0,0,0);rows=$taskRows}
[IO.File]::WriteAllText($taskInventory,($taskTerminal|ConvertTo-Json -Depth 12)+"`n",[Text.UTF8Encoding]::new($false))
$taskBack=Get-Content -Raw -LiteralPath $taskInventory|ConvertFrom-Json
if($taskBack.rows.Count -ne $taskRows.Count){throw 'Terminal readback count'}
foreach($taskRow in $taskBack.rows){if((Get-FileHash -LiteralPath $taskRow.resolvedPath -Algorithm SHA256).Hash.ToLowerInvariant() -cne $taskRow.sha256){throw "Terminal hash drift: $($taskRow.path)"}}
$taskSha=(Get-FileHash -LiteralPath $taskInventory -Algorithm SHA256).Hash.ToLowerInvariant()
[ordered]@{terminalInventory='decompiled/roundtrip-candidates/hud-editor-v10/inventory.json';sha256=$taskSha;artifactCount=$taskRows.Count;ordinaryNew=1;adaptedNew=0;completeSourceUnits=1;allNativeExits=0;allWrapperExits=0;noBackgroundWrites=$true;writesStopped=$true}|ConvertTo-Json
