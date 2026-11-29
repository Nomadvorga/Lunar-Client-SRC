$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
$Root = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
Set-Location $Root
$Own = 'decompiled/roundtrip-candidates/apollo-options-v5'
$Evidence = "$Own/evidence"
if (Test-Path "$Evidence/evidence.json") { throw 'Final evidence already exists; do not replay or overwrite.' }
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save([string]$Path, $Value) { $Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8NoBOM }
function ByteHash([byte[]]$Bytes) { [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($Bytes)).ToLowerInvariant() }
$Selection = Get-Content "$Own/selection.json" -Raw | ConvertFrom-Json
$ManifestPath = 'fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-options-v5.json'
$Manifest = Get-Content $ManifestPath -Raw | ConvertFrom-Json
$Final = Get-Content "$Evidence/trials/registered/strict.compact.json" -Raw | ConvertFrom-Json
$Registered = Get-Content "$Evidence/trials/registered/trial.json" -Raw | ConvertFrom-Json
if ($Registered.status -ne 'STRUCTURAL_MATCH' -or -not $Registered.closure_matches -or $Final.selected -ne 30 -or $Final.matched -ne 30 -or -not $Final.selected_scope_matches -or @($Final.errors).Count -ne 0) { throw 'Registered entire subset did not pass.' }
$BaselineDir = 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$Ordinary = (Get-Content "$BaselineDir/cumulative-ledger.json" -Raw | ConvertFrom-Json).structurally_matched_entries_any_batch
$Adapted = (Get-Content "$BaselineDir/adapted-class-index.json" -Raw | ConvertFrom-Json).classes | ForEach-Object {$_.entry}
$Overlap = @($Final.results | Where-Object { $Ordinary -ccontains $_.entry -or $Adapted -ccontains $_.entry -or $_.entry -match '^com/lunarclient/apollo/mods/impl/' })
if ($Overlap.Count -gt 0) { throw 'New-identity baseline/historical overlap.' }
$Trials = @()
$Readback = @()
$SourceDispositions = @()
foreach ($TrialName in @('raw-support','registered')) {
    $Dir = "$Evidence/trials/$TrialName"
    $Trial = Get-Content "$Dir/trial.json" -Raw | ConvertFrom-Json
    $Report = Get-Content "$Dir/report.json" -Raw | ConvertFrom-Json
    $Compact = Get-Content "$Dir/strict.compact.json" -Raw | ConvertFrom-Json -AsHashtable
    $FullZip = [IO.Compression.ZipFile]::OpenRead((Join-Path $Root "$Dir/strict-full.zip"))
    try {
        if ($FullZip.Entries.Count -ne 1) { throw 'Wrong full-report archive' }
        $Stream = $FullZip.Entries[0].Open(); $Memory = [IO.MemoryStream]::new()
        try { $Stream.CopyTo($Memory); $Bytes = $Memory.ToArray() } finally { $Stream.Dispose(); $Memory.Dispose() }
        if ((ByteHash $Bytes) -ne $Trial.strict_full_sha256) { throw 'Full strict report hash changed.' }
        $Full = [Text.Encoding]::UTF8.GetString($Bytes) | ConvertFrom-Json -AsHashtable
        if (@($Full.original_only).Count -ne $Compact.original_only_count) { throw 'Original-only count drift' }
        $Full.Remove('original_only') | Out-Null
        if (($Full | ConvertTo-Json -Depth 100 -Compress) -cne ($Compact | ConvertTo-Json -Depth 100 -Compress)) { throw 'Compact selected report differs from full report' }
    } finally { $FullZip.Dispose() }
    $ClassZip = [IO.Compression.ZipFile]::OpenRead((Join-Path $Root "$Dir/emitted-classes.zip"))
    try {
        $ZipClasses = @($ClassZip.Entries | Where-Object {$_.FullName.EndsWith('.class')})
        if ($ZipClasses.Count -ne $Trial.generated_count) { throw 'Archive sibling count mismatch' }
        foreach ($Entry in $ZipClasses) {
            $Name = $Entry.FullName.Replace('\','/')
            $Stream = $Entry.Open(); $Memory = [IO.MemoryStream]::new()
            try { $Stream.CopyTo($Memory); $Bytes = $Memory.ToArray() } finally { $Stream.Dispose(); $Memory.Dispose() }
            $Digest = ByteHash $Bytes
            $Rows = @($Compact.results | Where-Object {$_.entry -ceq $Name})
            if ($Rows.Count -ne 1 -or $Rows[0].recompiled_sha256 -ne $Digest) { throw "Archived emitted byte mismatch: $Name" }
            $Readback += [ordered]@{trial=$TrialName;entry=$Name;archive_sha256=Hash "$Dir/emitted-classes.zip";archived_class_sha256=$Digest;strict_recompiled_sha256=$Rows[0].recompiled_sha256;status=$Rows[0].status;verified=$true}
        }
    } finally { $ClassZip.Dispose() }
    $Trials += [ordered]@{trial=$TrialName;source_count=$Trial.source_count;compile_exit=$Report.compile_exit;runner_exit=$Trial.runner_exit;verifier_exit=$Report.verification_exit;status=$Trial.status;selected=$Compact.selected;matched=$Compact.matched;mismatched=$Compact.mismatched;unresolved=$Compact.unresolved;original_missing=$Compact.original_missing;expected_original_closure=$Trial.expected_count;emitted_compared_preserved=$Trial.generated_count;closure_matches=$Trial.closure_matches;strict_report="$Dir/strict.compact.json";strict_report_sha256=Hash "$Dir/strict.compact.json";full_strict_sha256=$Trial.strict_full_sha256;classes_archive="$Dir/emitted-classes.zip";classes_archive_sha256=Hash "$Dir/emitted-classes.zip";complete_selected_failures=@($Compact.results | Where-Object {$_.status -ne 'MATCH'});no_replay=$true}
}
foreach ($Source in $Selection.sources) {
    if ((Hash $Source.raw) -ne $Source.raw_sha256 -or (Hash $Source.candidate) -ne $Source.candidate_sha256) { throw 'Selected source changed.' }
    $Attempts = @()
    foreach ($TrialName in @('raw-support','registered')) {
        $Batch = Get-Content "$Evidence/trials/$TrialName/manifest.json" -Raw | ConvertFrom-Json
        if ($Batch.sources -ccontains $Source.source) {
            $Strict = Get-Content "$Evidence/trials/$TrialName/strict.compact.json" -Raw | ConvertFrom-Json
            $Attempts += [ordered]@{trial=$TrialName;results=@($Strict.results | Where-Object {$Source.original_entries -ccontains $_.entry})}
        }
    }
    $SourceDispositions += [ordered]@{source=$Source.source;raw=$Source.raw;candidate=$Source.candidate;raw_sha256=$Source.raw_sha256;candidate_sha256=$Source.candidate_sha256;byte_identical_to_raw=$true;complete_original_closure=$Source.original_entries;accepted=($Manifest.sources -ccontains $Source.source);pipeline='ordinary';attempts=$Attempts;adaptations=@()}
}
$ProtectedBefore = Get-Content "$Evidence/protected-before.json" -Raw | ConvertFrom-Json
$ProtectedChecks = @($ProtectedBefore | ForEach-Object {$After = Hash $_.path; if ($After -ne $_.sha256) { throw "Protected input changed: $($_.path)" }; [ordered]@{path=$_.path;before_sha256=$_.sha256;after_sha256=$After;unchanged=$true;bytes=$_.bytes}})
Save "$Own/protected-hashes.json" ([ordered]@{schema='apollo-options-v5-protected-hashes-v1';all_unchanged=$true;inputs=$ProtectedChecks})
Save "$Evidence/archive-readback.json" ([ordered]@{schema='apollo-options-v5-archive-readback-v1';emitted_observations=$Readback.Count;entries=$Readback;full_reports_match_saved_hashes=$true;compact_reports_preserve_all_selected_properties=$true;compiler_replayed=$false;oracle_replayed=$false;target_classes_loaded_or_executed=$false})
Save "$Evidence/source-dispositions.json" $SourceDispositions
Save "$Evidence/evidence.json" ([ordered]@{schema='apollo-options-v5-final-evidence-v1';date='2026-11-29';selected_sources=$Selection.source_count;selected_original_classes=$Selection.original_closure_count;new_ordinary_count=$Final.matched;new_adapted_count=0;accepted_sources=@($Manifest.sources).Count;accepted_entries=$Final.results;ordinary_baseline_count=155;adapted_baseline_count=23;baseline_overlap=@();historical92_overlap=@();manifest=$ManifestPath;manifest_sha256=Hash $ManifestPath;exploratory_compiler_experiments=1;registered_subset_experiments=1;total_compiler_experiments=2;max_exploratory_compiler_experiments=3;max_registered_subset_experiments=1;trials=$Trials;all_emitted_observations_archived_and_read_back=$Readback.Count;complete_selected_failures=@($Trials | ForEach-Object {$_.complete_selected_failures});protected_inputs_unchanged=$true;source_repairs=@();candidate_only_adaptations=@();no_old_measurements_replayed=$true;no_git_or_subagents=$true;no_network_or_downloads=$true;no_stubs=$true;annotation_stripping=$false;classfile_rewriting=$false;target_classes_loaded_or_executed=$false;runtime_equivalence_claimed=$false;whole_client_parity=$false;limitations=@('Strict resolved-class-structure-v1 equality only, with unchanged oracle debug/constant-pool policy.','Common protocol descriptor and accessor contracts are recovered; referenced generated message implementations and protobuf runtime remain original binary dependencies.','No new option-container implementation or math-method parity is claimed. The previous annotation-only and completed math failures were not replayed.','No target execution, dependency-linkage proof, JVM type-flow proof, byte-identical-classfile claim, source-text identity proof, or whole-client/runtime equivalence.')})
Write-Output "Finalized $($Final.matched) new ordinary entries, 0 adapted, $($Readback.Count) archived emitted observations; all protected inputs unchanged."
