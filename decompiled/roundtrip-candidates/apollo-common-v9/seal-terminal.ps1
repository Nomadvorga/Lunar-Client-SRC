. (Join-Path $PSScriptRoot 'Evidence.ps1')
$inventoryPath=Join-Path $script:Own 'inventory.json'
if(Test-Path $inventoryPath) { throw 'Terminal inventory already exists; do not reseal' }
$build=Join-Path $script:Root 'fabric-mod/build/apollo-common-v9'
$doc=Join-Path $script:Root 'fabric-mod/docs/deobfuscation/roundtrip/APOLLO-COMMON-V9.md'
$result=Get-Content -Raw (Join-Path $script:Own 'result.json') | ConvertFrom-Json -AsHashtable
$accepted=Get-Content -Raw (Join-Path $script:Own 'accepted-entries.json') | ConvertFrom-Json -AsHashtable
$pins=Get-Content -Raw (Join-Path $script:Own 'protected-hashes.json') | ConvertFrom-Json -AsHashtable
if($result.counts.new_union -ne 1 -or $accepted.adapted_entries.Count -ne 1 -or !$pins.after_check_all_unchanged) { throw 'Final ledger prerequisites failed' }
if((Get-FileHash $doc).Hash -ne (Get-FileHash (Join-Path $script:Own 'RESULT.md')).Hash) { throw 'Fabric document differs from RESULT' }
$buildPreserved=Get-Content -Raw (Join-Path $script:Own 'evidence/build-preservation-readback.json') | ConvertFrom-Json -AsHashtable
$buildFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName)
if($buildFiles.Count -ne $buildPreserved.archive.entries.Count) { throw 'Build changed after archive' }
$artifacts=@()
foreach($f in @(Get-ChildItem -LiteralPath $script:Own -Recurse -File | Sort-Object FullName)) {
    $artifacts+=@{path=[IO.Path]::GetRelativePath($script:Root,$f.FullName).Replace('\','/');resolved_path=$f.FullName;role='durable-owned-candidate-artifact';bytes=$f.Length;sha256=(Get-FileHash $f.FullName).Hash.ToLowerInvariant();mtime_utc=$f.LastWriteTimeUtc.ToString('o')}
}
$docItem=Get-Item $doc
$artifacts+=@{path=[IO.Path]::GetRelativePath($script:Root,$doc).Replace('\','/');resolved_path=$doc;role='matching-new-Fabric-roundtrip-document';bytes=$docItem.Length;sha256=(Get-FileHash $doc).Hash.ToLowerInvariant();mtime_utc=$docItem.LastWriteTimeUtc.ToString('o')}
foreach($f in $buildFiles) {
    $rel=[IO.Path]::GetRelativePath($build,$f.FullName).Replace('\','/')
    $expected=@($buildPreserved.archive.entries | Where-Object { $_.entry -ceq $rel })
    $hash=(Get-FileHash $f.FullName).Hash.ToLowerInvariant()
    if($expected.Count -ne 1 -or $expected[0].sha256 -ne $hash -or $expected[0].bytes -ne $f.Length) { throw 'Scratch build binding differs' }
    $artifacts+=@{path=[IO.Path]::GetRelativePath($script:Root,$f.FullName).Replace('\','/');resolved_path=$f.FullName;role='disposable-owned-ignored-build-file-durably-archived';bytes=$f.Length;sha256=$hash;mtime_utc=$f.LastWriteTimeUtc.ToString('o');durable_archive='decompiled/roundtrip-candidates/apollo-common-v9/evidence/all-owned-build-files.zip';archive_entry=$rel}
}
$inventory=@{schema='apollo-common-v9-terminal-inventory-v1';sealed_utc=[DateTime]::UtcNow.ToString('o');assignment='2/15';scope='apollo-common-v9';counts=$result.counts;accepted_entries=$accepted.adapted_entries;confirmed_global_count_unchanged=453;semantic_readiness='UNKNOWN';artifact_count=$artifacts.Count;durable_artifact_count=@($artifacts | Where-Object { $_.role -ne 'disposable-owned-ignored-build-file-durably-archived' }).Count;disposable_build_file_count=$buildFiles.Count;artifacts=@($artifacts | Sort-Object path);only_exclusion='decompiled/roundtrip-candidates/apollo-common-v9/inventory.json';all_owned_writes_complete=$true;no_background_writes=$true;ordinary_manifest=$null;git_operations=0;delegations=0;downloads=0;target_executions=0;native_jdk_tool_processes=11;target_compiler_invocations=1;strict_comparisons=3}
# This is the final owned write. Everything below only reads and prints the seal.
Save-Json $inventory $inventoryPath
$readback=Get-Content -Raw $inventoryPath | ConvertFrom-Json -AsHashtable
if($readback.artifacts.Count -ne $artifacts.Count -or !$readback.all_owned_writes_complete) { throw 'Terminal inventory readback failed' }
@{status='SEALED';inventory_path=$inventoryPath;inventory_sha256=(Get-FileHash $inventoryPath).Hash.ToLowerInvariant();inventory_bytes=(Get-Item $inventoryPath).Length;artifact_count=$readback.artifact_count;durable_artifact_count=$readback.durable_artifact_count;disposable_build_file_count=$readback.disposable_build_file_count;accepted_entries=$readback.accepted_entries;counts=$readback.counts;result_sha256=(Get-FileHash (Join-Path $script:Own 'RESULT.md')).Hash.ToLowerInvariant();matching_doc_sha256=(Get-FileHash $doc).Hash.ToLowerInvariant();adapted_output_archive_sha256=(Get-FileHash (Join-Path $script:Own 'evidence/h1-entire-adapted-output.zip')).Hash.ToLowerInvariant();final_class_sha256=$accepted.units[0].final_sha256;native_jdk_tool_processes=11;target_compiler_invocations=1;strict_comparisons=3;no_background_writes=$true} | ConvertTo-Json -Depth 15
