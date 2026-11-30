. (Join-Path $PSScriptRoot 'Evidence.ps1')
$build=Join-Path $script:Root 'fabric-mod/build/apollo-common-v9'
$snapshotDir=Join-Path $build 'all-source-and-input-snapshots'
if(Test-Path $snapshotDir) { throw 'Source snapshot preservation already completed' }
New-Item -ItemType Directory -Path $snapshotDir | Out-Null
$unit='com/lunarclient/apollo/client/version/MinecraftVersion.java'
$copyMap=@(
    @{from=(Join-Path $script:Root ('decompiled/render-complete/raw/'+$unit));to=('raw/'+$unit)},
    @{from=(Join-Path $script:Own ('sources/'+$unit));to=('selected/'+$unit)},
    @{from=(Join-Path $script:Own ('evidence/compiler-input/'+$unit));to=('compiler-input/'+$unit)},
    @{from=(Join-Path $script:Root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');to='tool-source/RecoveredClassVerifier.java'},
    @{from=(Join-Path $script:Root 'fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java');to='tool-source/PruneDeadFrameLocals.java'},
    @{from=(Join-Path $script:Own 'AuditFrameBytes.java');to='tool-source/AuditFrameBytes.java'},
    @{from=(Join-Path $script:Own 'evidence/h1-compiler.args');to='actual-compiler.args'}
)
$snapshots=@()
foreach($m in $copyMap) {
    $dest=Join-Path $snapshotDir $m.to
    New-Item -ItemType Directory -Path (Split-Path $dest) -Force | Out-Null
    Copy-Item -LiteralPath $m.from -Destination $dest
    $fromHash=(Get-FileHash $m.from).Hash.ToLowerInvariant();$toHash=(Get-FileHash $dest).Hash.ToLowerInvariant()
    if($fromHash -ne $toHash) { throw 'Source byte snapshot differs' }
    $snapshots+=@{from=$m.from;archived_as=$m.to;sha256=$toHash;bytes=(Get-Item $dest).Length;observation_utc=[DateTime]::UtcNow.ToString('o');role='post-measurement-preservation-of-protected-exact-input-version'}
}
$sourceArchive=Save-CheckedArchive $snapshotDir (Join-Path $script:Own 'evidence/all-source-and-compiler-input-snapshots.zip')
Save-Json @{sources=$snapshots;archive=$sourceArchive} (Join-Path $script:Own 'evidence/source-snapshot-readback.json')
$ambient=@{}
foreach($k in @('JAVA_TOOL_OPTIONS','_JAVA_OPTIONS','JDK_JAVA_OPTIONS','JDK_JAVAC_OPTIONS','CLASSPATH','JAVA_HOME')) { $ambient[$k]=[Environment]::GetEnvironmentVariable($k) }
Save-Json @{schema='apollo-common-v9-current-environment-after-only-v1';observed_utc=[DateTime]::UtcNow.ToString('o');observation_timing='after all target and JDK-tool measurements';working_directory=$script:Root;os=[Environment]::OSVersion.VersionString;process_architecture=[Runtime.InteropServices.RuntimeInformation]::ProcessArchitecture.ToString();powershell_version=$PSVersionTable.PSVersion.ToString();timezone=[TimeZoneInfo]::Local.Id;local_now=[DateTimeOffset]::Now.ToString('o');ambient_environment=$ambient;child_removed_keys=@('JAVA_TOOL_OPTIONS','_JAVA_OPTIONS','JDK_JAVA_OPTIONS','CLASSPATH');qualification='No pre-execution full environment dump was captured. JDK_JAVAC_OPTIONS was not explicitly cleared by the helper; its present value is after-only and not retrospective proof. Exact native child argv and cleared keys are independently retained.';unavailable_commands=@(@{command='python';reason='WindowsApps Store alias did not start an interpreter';evidence='setup-failures.json sequence1'},@{command='rg';reason='Get-Command failed';evidence='setup-failures.json sequence2'})} (Join-Path $script:Own 'evidence/current-environment-after-only.json')
foreach($p in @('Evidence.ps1','evidence.py','prepare-and-measure.ps1','adapt-and-verify.ps1','hypotheses.json','finalize-evidence.ps1','preserve-and-close.ps1','evidence/prepare-first-failed-version.ps1','evidence/failed-bootstrap-command.ps1','evidence/failed-rg-wrapper-command.ps1')) { $null=Pin-Input (Join-Path $script:Own $p) 'owned orchestration/preregistration/failure source preservation' 'after-only-observation' }
$null=Pin-Input (Join-Path $script:Own 'seal-terminal.ps1') 'terminal seal source before invocation' 'before-terminal-seal-execution'
$supplements=@()
foreach($jdk in @('C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot','C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')) {
    foreach($rel in @('jre/lib/ext','jre/lib/endorsed')) {
        $p=Join-Path $jdk $rel
        if(Test-Path $p) {
            foreach($f in @(Get-ChildItem -LiteralPath $p -File -Recurse | Sort-Object FullName)) { $supplements+=Pin-Input $f.FullName 'supplemental current JDK default-extension inventory; not asserted as consumed' 'after-only-observation' }
        }
    }
}
Save-Json @{schema='jdk-default-extensions-after-only-v1';files=$supplements;qualification='Current supplementary inventory only; not a javac access trace and not before-execution coverage.'} (Join-Path $script:Own 'evidence/jdk-default-extensions-after-only.json')
$pinPath=Join-Path $script:Own 'protected-hashes.json'
$pins=Get-Content -Raw $pinPath | ConvertFrom-Json -AsHashtable
$before=@($pins.observations)
$after=@();$resolved=@()
foreach($p in $before) {
    $path=$p.resolved_path
    $current=(Get-FileHash -LiteralPath $path).Hash.ToLowerInvariant()
    if($current -ne $p.sha256) { throw "Protected file changed before closure: $path" }
    $observation=@{observed_path=$path;resolved_path=(Resolve-Path -LiteralPath $path).Path;sha256=$current;bytes=(Get-Item $path).Length;pin_utc=[DateTime]::UtcNow.ToString('o');role='final protected-input consistency check';timing='terminal-after-check';matches_retained_first_pin=$true}
    $after+=$observation
    $resolved+=@{unique_windows_path_key=$path.ToLowerInvariant();resolved_path=$path;observed_aliases=@(@($p.observed_path,$path) | Select-Object -Unique);sha256=$current;first_timing_category=$p.timing;first_pin_utc=$p.pin_utc;final_check_utc=$observation.pin_utc;unchanged=$true}
}
if(@($resolved | Group-Object unique_windows_path_key | Where-Object Count -gt 1).Count) { throw 'Conflicting resolved aliases' }
$pins.observations=@($before)+@($after)
$pins.unique_resolved_windows_paths=$resolved
$pins.observation_count=$pins.observations.Count
$pins.unique_resolved_path_count=$resolved.Count
$pins.retained_first_observations_only_caveat='Repeated Pin-Input calls compare current bytes to the retained first digest but do not retain another timestamp. No missing intermediate timing proof is inferred.'
$pins.alias_conflicts=@()
$pins.after_check_all_unchanged=$true
$pins.unavailable_environment_paths=@()
foreach($p in @('D:/AGENTS.md','D:/projects/AGENTS.md','C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/jre/lib/endorsed')) { if(!(Test-Path $p)) { $pins.unavailable_environment_paths+=@{path=$p;observation_utc=[DateTime]::UtcNow.ToString('o');timing='after-only-environment-absence';exists=$false} } }
$pins.historical_unavailable_evidence='Four historical configuration inverse-audit JSONL streams remain unavailable; no new per-path availability assertion or reconstruction.'
Save-Json $pins $pinPath
$scratch=Save-CheckedArchive $build (Join-Path $script:Own 'evidence/all-owned-build-files.zip')
Save-Json @{schema='apollo-common-v9-entire-build-preservation-v1';archive=$scratch;scratch_root=$build;no_build_writes_follow_archive=$true;all_source_target_tool_classfiles_and_native_spec_reports_preserved=$true} (Join-Path $script:Own 'evidence/build-preservation-readback.json')
$zipReadbacks=@()
foreach($file in @(Get-ChildItem -LiteralPath (Join-Path $script:Own 'evidence') -Filter '*.zip' -File | Sort-Object Name)) {
    $z=[IO.Compression.ZipFile]::OpenRead($file.FullName)
    try {
        $members=@();$names=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
        foreach($e in $z.Entries) {
            if(!$names.Add($e.FullName)) { throw 'Duplicate owned archive entry' }
            $s=$e.Open();$ms=[IO.MemoryStream]::new()
            try { $s.CopyTo($ms);$b=$ms.ToArray() } finally { $s.Dispose();$ms.Dispose() }
            if($b.Length -ne $e.Length) { throw 'Archive expanded length mismatch' }
            $members+=@{entry=$e.FullName;expanded_bytes=$b.Length;sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($b)).ToLowerInvariant()}
        }
        $zipReadbacks+=@{path=$file.FullName;compressed_sha256=(Get-FileHash $file.FullName).Hash.ToLowerInvariant();compressed_bytes=$file.Length;expanded_entries=$members;expanded_bytes=($members | Measure-Object expanded_bytes -Sum).Sum;full_readback=$true}
    } finally { $z.Dispose() }
}
Save-Json @{schema='apollo-common-v9-all-archive-readbacks-v1';archives=$zipReadbacks;archive_count=$zipReadbacks.Count;lossy_report_compression_used=$false;full_strict_reports_remain_uncompressed=$true} (Join-Path $script:Own 'evidence/all-archive-readbacks.json')
$resultPath=Join-Path $script:Own 'result.json'
$result=Get-Content -Raw $resultPath | ConvertFrom-Json -AsHashtable
$result.preservation=@{archive_count=$zipReadbacks.Count;all_archives_full_expanded_readback=$true;protected_inputs_unchanged=$true;protected_unique_resolved_paths=$resolved.Count;protected_retained_observations=$pins.observations.Count;build_files=$scratch.entries.Count;build_archive_sha256=$scratch.sha256;source_archive_sha256=$sourceArchive.sha256;sealed_inventory_excludes_only_itself=$true;matching_document='fabric-mod/docs/deobfuscation/roundtrip/APOLLO-COMMON-V9.md';remaining_background_writes=$false}
Save-Json $result $resultPath
@{status='PRESERVED_READY_FOR_FINAL_INVENTORY';archives=$zipReadbacks.Count;build_files=$scratch.entries.Count;protected_unique_resolved_paths=$resolved.Count;protected_observations=$pins.observations.Count;protected_after_checks=$resolved.Count} | ConvertTo-Json
