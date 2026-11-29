. "$PSScriptRoot/common.ps1"
$partial=Join-Path $build 'dependency-view.jar'
$z=[IO.Compression.ZipFile]::OpenRead($partial)
try {$entries=@($z.Entries|ForEach-Object {$_.FullName})}finally{$z.Dispose()}
Copy-Item (Join-Path $scope 'trial01.ps1') (Join-Path $evidence 'trial01-script-after-dependency-recovery.ps1.txt')
WriteJson (Join-Path $evidence 'dependency-view-rejection.json') @{command="& 'decompiled/roundtrip-candidates/resource-render-v6/trial01.ps1'";exit_code=1;reason='Multi-release ambiguity org/lwjgl/VersionImpl.class';stage='exact-entry dependency view construction';target_compilers_run=0;offline_tool_compilers_run=0;partial_archive=(Rel $partial);partial_archive_sha256=(Hash $partial);partial_entry_count=$entries.Count;partial_entries=$entries;partial_output_used=$false;recovery='New dependency-view-02.jar omits VersionImpl entirely; remaining admitted entries must still pass duplicate, version-alternative and original/conflicting-owner checks. This owner is not referenced by selected source declarations and is not needed for this compile. No bytes or metadata within any admitted class are changed.'}
