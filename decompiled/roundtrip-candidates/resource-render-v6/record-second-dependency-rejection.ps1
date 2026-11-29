. "$PSScriptRoot/common.ps1"
$partial=Join-Path $build 'dependency-view-02.jar'
$z=[IO.Compression.ZipFile]::OpenRead($partial)
try {$entries=@($z.Entries|ForEach-Object {$_.FullName})}finally{$z.Dispose()}
WriteJson (Join-Path $evidence 'dependency-view-02-rejection.json') @{command="& 'decompiled/roundtrip-candidates/resource-render-v6/trial01.ps1' -ResumeAfterRejectedDependencyView";exit_code=1;reason='Multi-release ambiguity org/lwjgl/system/CheckIntrinsics.class';stage='exact-entry dependency view construction';target_compilers_run=0;offline_tool_compilers_run=0;partial_archive=(Rel $partial);partial_archive_sha256=(Hash $partial);partial_entry_count=$entries.Count;partial_entries=$entries;partial_output_used=$false;recovery='New view03 omits every owner with any versioned alternative before admission. Exact excluded names are reported. No release is guessed and no rejected output is used.'}
