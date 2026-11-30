$ErrorActionPreference='Stop'
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$inventory=Join-Path $PSScriptRoot 'inventory.json'
if(Test-Path -LiteralPath $inventory){throw 'Terminal inventory already exists; no replay'}
& (Join-Path $PSScriptRoot 'invoke.ps1') -Name 'finalize-01' -Script 'decompiled/roundtrip-candidates/hud-editor-v9/finalize.cjs'
if($LASTEXITCODE -and $LASTEXITCODE -ne 0){throw "Finalizer failed: $LASTEXITCODE"}
foreach($name in @('prepare-01','measure-01','preserve-01','finalize-01')){$r=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot "evidence/wrappers/$name.result.json")|ConvertFrom-Json;if($r.exit -ne 0){throw "Wrapper failed: $name"}}
$doc=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/hud-editor-v9.md'
$result=Join-Path $PSScriptRoot 'RESULT.md'
if((Get-FileHash -LiteralPath $doc -Algorithm SHA256).Hash -cne (Get-FileHash -LiteralPath $result -Algorithm SHA256).Hash){throw 'Document mismatch'}
$protection=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot 'protected-hashes.json')|ConvertFrom-Json
if($protection.changed -ne 0 -or $protection.conflictingAliases -ne 0){throw 'Protection failed'}
$archiveRecord=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot 'evidence/class-archives.json')|ConvertFrom-Json
foreach($a in $archiveRecord.archives){
    $archivePath=Join-Path $root $a.archive.path
    if((Get-FileHash -LiteralPath $archivePath -Algorithm SHA256).Hash.ToLower() -cne $a.archive.sha256){throw 'Archive container drift'}
    $zip=[IO.Compression.ZipFile]::OpenRead($archivePath)
    try{
        if($zip.Entries.Count -ne $a.entries.Count){throw 'Archive member count'}
        foreach($e in $a.entries){$entry=$zip.GetEntry($e.entry);if($null -eq $entry -or $entry.Length -ne $e.bytes){throw 'Archive member identity'};$stream=$entry.Open();try{$h=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLower()}finally{$stream.Dispose()};if($h -cne $e.sha256){throw 'Archive member SHA'}}
    }finally{$zip.Dispose()}
}
$bindings=Get-Content -Raw -LiteralPath (Join-Path $PSScriptRoot 'evidence/all-build-stage-bindings.json')|ConvertFrom-Json
$buildRoot=Join-Path $root 'fabric-mod/build/hud-editor-v9-agent4-proof'
if(@(Get-ChildItem -LiteralPath $buildRoot -Recurse -File).Count -ne $bindings.generatedFileCount){throw 'Build membership drift'}
foreach($b in $bindings.bindings){if((Get-FileHash -LiteralPath (Join-Path $root $b.buildPath) -Algorithm SHA256).Hash.ToLower() -cne $b.sha256){throw 'Build file drift'};if($b.durableCopy){if((Get-FileHash -LiteralPath (Join-Path $root $b.durableCopy) -Algorithm SHA256).Hash.ToLower() -cne $b.sha256){throw 'Durable nonclass drift'}}else{$a=$archiveRecord.archives|Where-Object {$_.archive.path -ceq $b.durableArchive};$e=$a.entries|Where-Object {$_.entry -ceq $b.entry};if($e.sha256 -cne $b.sha256){throw 'Class archive binding drift'}}}
$members=@(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File)+@(Get-Item -LiteralPath $doc)
$seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
$rows=@(foreach($file in ($members|Sort-Object FullName)){if($file.FullName -eq $inventory){continue};if(-not $seen.Add($file.FullName)){throw 'Duplicate artifact path'};if($file.Extension -eq '.class'){throw 'Durable loose class forbidden'};[ordered]@{path=[IO.Path]::GetRelativePath($root,$file.FullName).Replace('\','/');resolvedPath=$file.FullName;sha256=(Get-FileHash -LiteralPath $file.FullName -Algorithm SHA256).Hash.ToLower();bytes=$file.Length;role=$(if($file.FullName -eq $doc){'matching-fabric-document'}else{'owned-artifact'})}})
$terminal=[ordered]@{schema='hud-editor-v9-terminal-inventory-v1';sealedUtc=[DateTime]::UtcNow.ToString('o');ordinaryNew=1;adaptedNew=0;completeSourceUnits=1;artifactCount=$rows.Count;includesMatchingDocument=$true;excluded=@('decompiled/roundtrip-candidates/hud-editor-v9/inventory.json');backgroundProcesses=0;allEvidenceWrappersExit=0;rows=$rows}
[IO.File]::WriteAllText($inventory,($terminal|ConvertTo-Json -Depth 12)+"`n",[Text.UTF8Encoding]::new($false))
$back=Get-Content -Raw -LiteralPath $inventory|ConvertFrom-Json
if($back.rows.Count -ne $rows.Count){throw 'Terminal inventory readback count'}
foreach($row in $back.rows){if((Get-FileHash -LiteralPath $row.resolvedPath -Algorithm SHA256).Hash.ToLower() -cne $row.sha256){throw "Terminal readback hash drift: $($row.path)"}}
$sha=(Get-FileHash -LiteralPath $inventory -Algorithm SHA256).Hash.ToLower()
[ordered]@{terminalInventory='decompiled/roundtrip-candidates/hud-editor-v9/inventory.json';sha256=$sha;artifactCount=$rows.Count;ordinaryNew=1;adaptedNew=0;completeSourceUnits=1;noBackgroundWrites=$true;writesStopped=$true}|ConvertTo-Json
