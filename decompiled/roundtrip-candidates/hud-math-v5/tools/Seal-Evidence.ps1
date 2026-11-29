$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
$own=Join-Path $root 'decompiled/roundtrip-candidates/hud-math-v5'
$run=Join-Path $own 'evidence/run-01'
$utf8=[Text.UTF8Encoding]::new($false)
function Hash-File([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save-Json([string]$Path,$Value) {
    if(Test-Path -LiteralPath $Path){throw "Refusing existing output: $Path"}
    [IO.File]::WriteAllText($Path,(ConvertTo-Json -InputObject $Value -Depth 80)+"`n",$utf8)
}
function Relative([string]$Path){[IO.Path]::GetRelativePath($root,$Path).Replace('\','/')}
function Identify([string]$Path){[ordered]@{path=(Relative $Path);sha256=(Hash-File $Path);bytes=(Get-Item -LiteralPath $Path).Length}}
function Hash-Entry($Entry){
    $stream=$Entry.Open();$digest=[Security.Cryptography.SHA256]::Create()
    try{return [Convert]::ToHexString($digest.ComputeHash($stream)).ToLowerInvariant()}finally{$stream.Dispose();$digest.Dispose()}
}
if(Test-Path -LiteralPath "$own/inventory.json"){throw 'Terminal inventory already exists; sealed result must not be replayed'}
foreach($path in @('compile-helper-exit.json','evaluate-new-methods-exit.json')){
    if((Get-Content -LiteralPath "$run/$path" -Raw|ConvertFrom-Json).exit_code -ne 0){throw 'Measured process failure'}
}
if((Get-Content -LiteralPath "$own/evidence/independent-exit.json" -Raw|ConvertFrom-Json).exit_code -ne 0){throw 'Independent audit failed'}
$report=Get-Content -LiteralPath "$run/report.json" -Raw|ConvertFrom-Json
$check=Get-Content -LiteralPath "$own/evidence/independent-check.json" -Raw|ConvertFrom-Json
if($report.comparisons -ne 6098 -or $report.failures -ne 0 -or $report.negative_controls -ne 39 -or $check.old_v4_entry_overlap -ne 0){throw 'Final count gate failed'}
if((Hash-File "$run/report.json") -ne '76371e48a23e8b9def39fd286fb5e3e8631f5b4ed004b14b19770a6bebd00b1d'){throw 'Report changed'}
if((Hash-File "$root/fabric-mod/tools/deobfuscation/PureHudMathParityV5.java") -ne $report.helper_source_sha256){throw 'Measured helper source changed'}
if((Hash-File "$own/tools/Check-Evidence.mjs") -ne $check.source_sha256){throw 'Independent checker changed'}
$before=@(Get-Content -LiteralPath "$run/protected-before.json" -Raw|ConvertFrom-Json)
$after=@(Get-Content -LiteralPath "$run/protected-after.json" -Raw|ConvertFrom-Json)
$final=@();$changed=@()
foreach($item in $before){
    $path=if([IO.Path]::IsPathRooted($item.path)){$item.path}else{Join-Path $root $item.path}
    $actual=Hash-File $path;$final+=[ordered]@{path=$item.path;sha256=$actual;bytes=(Get-Item -LiteralPath $path).Length}
    $prior=@($after|Where-Object{$_.path -eq $item.path})
    if($actual -ne $item.sha256 -or $prior.Count -ne 1 -or $prior[0].sha256 -ne $item.sha256){$changed+=$item.path}
}
if($changed.Count -ne 0 -or $before.Count -ne 18){throw 'Protected final guard failed'}
$nodeCommand=Get-Content -LiteralPath "$own/evidence/independent-command.json" -Raw|ConvertFrom-Json
if((Hash-File $nodeCommand.argv[0]) -ne $nodeCommand.executable_sha256){throw 'Node executable changed'}
$jsonl="$run/comparisons.jsonl";$archive="$run/comparisons.zip"
if((Hash-File $jsonl) -ne $report.evidence_sha256.'comparisons.jsonl'){throw 'Comparison records changed'}
$zip=[IO.Compression.ZipFile]::Open($archive,[IO.Compression.ZipArchiveMode]::Create)
try{$null=[IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip,$jsonl,'comparisons.jsonl',[IO.Compression.CompressionLevel]::Optimal)}finally{$zip.Dispose()}
$zip=[IO.Compression.ZipFile]::OpenRead($archive)
try{
    if($zip.Entries.Count -ne 1 -or (Hash-Entry $zip.GetEntry('comparisons.jsonl')) -ne $report.evidence_sha256.'comparisons.jsonl'){throw 'Compressed comparison bytes differ'}
    $member=[ordered]@{archive=(Relative $archive);archive_sha256=(Hash-File $archive);member='comparisons.jsonl';sha256=(Hash-Entry $zip.GetEntry('comparisons.jsonl'));uncompressed_bytes=$zip.GetEntry('comparisons.jsonl').Length}
}finally{$zip.Dispose()}
foreach($name in @('preflight.json','negative-controls.json','coverage.json')){
    if((Hash-File "$run/$name") -ne $report.evidence_sha256.$name){throw "Measured evidence changed: $name"}
}
$generated=@(Get-Content -LiteralPath "$run/generated-helper-inventory.json" -Raw|ConvertFrom-Json)
$zip=[IO.Compression.ZipFile]::OpenRead("$run/evidence-helper-classes.zip")
try{
    if($zip.Entries.Count -ne $generated.Count){throw 'Incomplete durable helper output set'}
    foreach($item in $generated){
        $prefix='fabric-mod/build/hud-math-v5-measurement/helper-classes/'
        if(-not $item.path.StartsWith($prefix)){throw 'Unexpected generated helper path'}
        $entry=$zip.GetEntry($item.path.Substring($prefix.Length))
        if($null -eq $entry -or (Hash-Entry $entry) -ne $item.sha256){throw 'Durable helper output hash mismatch'}
    }
}finally{$zip.Dispose()}
$provenance=Get-Content -LiteralPath "$own/inputs/provenance.json" -Raw|ConvertFrom-Json
foreach($item in $provenance.frozen_archives){if((Hash-File (Join-Path $root $item.path)) -ne $item.sha256){throw 'Frozen input archive changed'}}
$zip=[IO.Compression.ZipFile]::OpenRead("$own/inputs/target-inputs.zip")
try{
    if($zip.Entries.Count -ne 4){throw 'Exact target archive entry inventory'}
    foreach($item in $provenance.selection){
        if((Hash-Entry $zip.GetEntry("original/$($item.owner).class")) -ne $item.original_sha256){throw 'Original member hash'}
        if((Hash-Entry $zip.GetEntry("candidate/$($item.owner).class")) -ne $item.saved_candidate.sha256){throw 'Candidate member hash'}
        if((Hash-File (Join-Path $root $item.frozen_source.path)) -ne $item.candidate_source.sha256){throw 'Source snapshot hash'}
    }
}finally{$zip.Dispose()}
# Only this owned redundant loose evidence copy is removed; ignored measured output remains.
[IO.File]::Delete($jsonl)
Save-Json "$own/protected-hashes.json" ([ordered]@{schema='hud-math-v5-protected-hashes';status='UNCHANGED';protected_count=18;before=$before;after=$after;final=$final;changed=@();node_executable_still_pinned=$true})
Save-Json "$own/evidence/durable-evidence.json" ([ordered]@{
    status='PASS';report_sha256=(Hash-File "$run/report.json");comparisons=$member;
    helper_archive=(Identify "$run/evidence-helper-classes.zip");helper_class_count=$generated.Count;helper_archive_exact_set_and_hashes=$true;
    target_archive_exact_set_and_hashes=$true;protected_count=18;protected_unchanged=$true;
    original_jar_sha256=$before[0].sha256;strict_verifier_sha256=$before[2].sha256;
    measured_processes=@{helper_compile=0;new_method_evaluation=0;independent_saved_evidence_check=0};
    target_compilations=0;strict_oracle_invocations=0;old_measurements_replayed=0;new_ordinary_MATCH=@();new_adapted_MATCH=@();
    all_writes_finish_with_terminal_inventory=$true;inventory_self_hash_policy='Inventory is the final write and excludes only itself; its SHA is printed for the coordinator handoff.'})
$files=@(Get-ChildItem -LiteralPath $own -Recurse -File|Sort-Object FullName)
$files+=Get-Item -LiteralPath "$root/fabric-mod/tools/deobfuscation/PureHudMathParityV5.java"
$files+=Get-Item -LiteralPath "$root/fabric-mod/docs/deobfuscation/roundtrip/hud-math-v5.md"
if(@($files|Where-Object{$_.Extension -eq '.class'}).Count -ne 0){throw 'Loose class artifact outside safe archives'}
$inventory=@($files|ForEach-Object{Identify $_.FullName}|Sort-Object path)
Save-Json "$own/inventory.json" ([ordered]@{schema='hud-math-v5-terminal-inventory';path_base='repository root';excluded_self='decompiled/roundtrip-candidates/hud-math-v5/inventory.json';artifact_count=$inventory.Count;artifacts=$inventory})
# No file writes after terminal inventory.
Write-Output (ConvertTo-Json -Compress ([ordered]@{status='SEALED';inventory='decompiled/roundtrip-candidates/hud-math-v5/inventory.json';inventory_sha256=(Hash-File "$own/inventory.json");artifacts=$inventory.Count;protected_unchanged=18;comparisons=6098;controls=39;new_ordinary=0;new_adapted=0}))
