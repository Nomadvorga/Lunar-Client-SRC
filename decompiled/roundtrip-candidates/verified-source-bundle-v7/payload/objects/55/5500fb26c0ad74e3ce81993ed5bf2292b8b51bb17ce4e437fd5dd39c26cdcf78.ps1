. "$PSScriptRoot/common.ps1"
if (Test-Path "$Own/evidence/evidence.json") { throw 'Final evidence already exists.' }
$EnumSelection=Get-Content "$Own/selection.json" -Raw | ConvertFrom-Json
$MessageSelection=Get-Content "$Own/implementation-selection.json" -Raw | ConvertFrom-Json
$Selections=@($EnumSelection.sources)+@($MessageSelection.sources)
$Originals=@($EnumSelection.originals)+@($MessageSelection.originals)
$Readback=@(); $Invocations=@(); $Trials=@(); $Observations=@()
$OriginalZip=[IO.Compression.ZipFile]::OpenRead((Join-Path $Root 'lunar-original.jar'))
try {
    foreach ($o in $Originals) { $b=ZipBytes ($OriginalZip.GetEntry($o.entry)); if ((ByteHash $b) -ne $o.sha256) { throw 'Original archive entry drift.' } }
    foreach ($Name in @('raw-enums','field-initializers','raw-messages')) {
        $d="$Own/evidence/trials/$Name"
        $Trial=Get-Content "$d/trial.json" -Raw | ConvertFrom-Json
        $Report=Get-Content "$d/report.json" -Raw | ConvertFrom-Json
        $Invocation=Get-Content "$d/invocation.json" -Raw | ConvertFrom-Json
        $Sources=@(Get-Content "$d/source-inputs.json" -Raw | ConvertFrom-Json)
        $SourceZip=[IO.Compression.ZipFile]::OpenRead((Join-Path $Root "$d/source-snapshots.zip"))
        try {
            if ($SourceZip.Entries.Count -ne $Sources.Count) { throw 'Source archive coverage mismatch.' }
            foreach ($s in $Sources) { $z=$SourceZip.GetEntry($s.source); if ($null -eq $z -or (ByteHash (ZipBytes $z)) -ne $s.sha256) { throw 'Source archive hash mismatch.' } }
        } finally { $SourceZip.Dispose() }
        $Verified=0; $FullVerified=$false
        if ($Trial.generated_count -gt 0) {
            $FullZip=[IO.Compression.ZipFile]::OpenRead((Join-Path $Root "$d/strict-full.zip"))
            try {
                if ($FullZip.Entries.Count -ne 1) { throw 'Unexpected strict archive.' }
                $Bytes=ZipBytes $FullZip.Entries[0]
                if ((ByteHash $Bytes) -ne $Trial.strict_full_sha256) { throw 'Full strict bytes mismatch.' }
                $Full=[Text.Encoding]::UTF8.GetString($Bytes) | ConvertFrom-Json -AsHashtable
            } finally { $FullZip.Dispose() }
            $Compact=Get-Content "$d/strict.compact.json" -Raw | ConvertFrom-Json -AsHashtable
            $Full.Remove('original_only') | Out-Null
            if (($Full | ConvertTo-Json -Depth 100 -Compress) -cne ($Compact | ConvertTo-Json -Depth 100 -Compress)) { throw 'Compact dropped more than original_only.' }
            $FullVerified=$true
            $ClassZip=[IO.Compression.ZipFile]::OpenRead((Join-Path $Root "$d/emitted-classes.zip"))
            try {
                if ($ClassZip.Entries.Count -ne $Trial.generated_count) { throw 'Class archive coverage mismatch.' }
                foreach ($e in $Trial.emitted) {
                    $z=$ClassZip.GetEntry($e.entry); if ($null -eq $z -or (ByteHash (ZipBytes $z)) -ne $e.sha256) { throw 'Class archive bytes mismatch.' }
                    $r=@($Compact.results | Where-Object {$_.entry -ceq $e.entry})
                    $o=@($Originals | Where-Object {$_.entry -ceq $e.entry})
                    if ($r.Count -ne 1 -or $o.Count -ne 1 -or $r[0].recompiled_sha256 -ne $e.sha256 -or $r[0].original_sha256 -ne $o[0].sha256) { throw 'Class/report/original chain mismatch.' }
                    $Observations += [ordered]@{trial=$Name;entry=$e.entry;status=$r[0].status;original_sha256=$r[0].original_sha256;recompiled_sha256=$r[0].recompiled_sha256;differences=$r[0].differences}
                    $Verified++
                }
            } finally { $ClassZip.Dispose() }
        }
        $Trials += $Trial
        $Readback += [ordered]@{trial=$Name;archived_sources_checked=$Sources.Count;archived_classes_checked=$Verified;full_report_archive_checked=$FullVerified;compact_preserves_all_properties_except_original_only=$FullVerified;expected_original_closure=$Trial.expected_count;emitted=$Trial.generated_count;closure_matches=$Trial.closure_matches;compiler_failure_has_no_class_archive=($Trial.generated_count -eq 0)}
        $Invocations += [ordered]@{trial=$Name;runner_command=$Invocation.command;runner_exit=$Trial.runner_exit;compiler_command=$Report.compiler_command;expanded_compiler_arguments="$d/compiler.args";compiler_exit=$Report.compile_exit;verifier_command=if ($Report.PSObject.Properties.Name -contains 'verifier_command') {$Report.verifier_command} else {$null};verifier_exit=if ($Report.PSObject.Properties.Name -contains 'verification_exit') {$Report.verification_exit} else {$null};verifier_compilation=if ($Report.compile_exit -eq 0) {'ToolProvider compiler in unchanged runner; verifier-compile.log preserved'} else {'not invoked: target compilation failed with zero emitted classes'};compiler_identity=$Report.compiler_launcher_sha256;compiler_version=$Report.compiler_version;dependency_inputs=@($Report.inputs | Where-Object {$_.path -eq 'lunar-original.jar'});source_hashes="$d/source-inputs.json";source_archive="$d/source-snapshots.zip";report="$d/report.json";report_sha256=Hash "$d/report.json";target_compiler_invocation_count=1;no_replay=$true}
    }
} finally { $OriginalZip.Dispose() }
if ($Trials.Count -ne 3 -or @($Observations | Where-Object {$_.status -eq 'MATCH'}).Count -ne 0) { throw 'Unexpected measured totals.' }
Save "$Own/evidence/archive-readback.json" ([ordered]@{original_entry_hashes_checked=$Originals.Count;trials=$Readback;total_source_snapshots_checked=20;total_emitted_observations_checked=32;target_compilers_or_oracles_replayed=0})
Save "$Own/evidence/invocation-inventory.json" ([ordered]@{target_compiler_experiments=3;maximum_target_compiler_experiments=3;final_passing_subset_compilations=0;final_subset_reason='No complete source closure passes; no registered manifest was created and no failing closure was cherry-picked.';strict_verifier_invocations=2;candidate_disassembly_invocations=2;original_disassembly_invocations=2;compiler_version_only_invocations=4;trials=$Invocations;preparation_receipts=@("$Own/evidence/preparation-invocations.json","$Own/evidence/implementation-preparation-invocations.json");source_repair_receipt="$Own/evidence/field-initializer-repairs.json";script_calls=@(@{command="& './$Own/prepare.ps1'";exit=0},@{command="& './$Own/measure.ps1' -Trial raw-enums";exit=0;internal_runner_exit=1},@{command="& './$Own/prepare-implementations.ps1'";exit=0},@{command="& './$Own/restore-field-initializers.ps1'";exit=0},@{command="& './$Own/measure.ps1' -Trial field-initializers";exit=0;internal_runner_exit=1},@{command="& './$Own/register-message-experiment.ps1'";exit=0},@{command="& './$Own/measure.ps1' -Trial raw-messages";exit=0;internal_runner_exit=1});no_target_loading=$true})
$Dispositions=@()
foreach ($s in $Selections) {
    $IsMessage=$MessageSelection.sources.source -ccontains $s.source
    $SourceObservations=@($Observations | Where-Object {$s.original_entries -ccontains $_.entry})
    $Dispositions += [ordered]@{source=$s.source;raw_sha256=$s.raw_sha256;final_candidate_sha256=Hash $s.candidate;byte_identical_to_raw=((Hash $s.candidate) -eq $s.raw_sha256);original_entries=$s.original_entries;attempts=if ($IsMessage) {@('raw-messages')} else {@('raw-enums','field-initializers')};complete_matching_source=$false;new_ordinary_entries=@();new_adapted_entries=@();observations=$SourceObservations;disposition=if ($IsMessage) {'FAILED_COMPILE_SCOPE_NO_OUTPUT: first-source Miss diagnostics block the four-source batch; the other three units were not individually measured.'} else {'MISMATCH_COMPLETE_EMITTED_CLOSURE: both outer and anonymous sibling fail in both source representations.'}}
}
Save "$Own/evidence/source-dispositions.json" $Dispositions
Save "$Own/evidence/exact-new-entries.json" ([ordered]@{new_ordinary_entries=@();new_adapted_entries=@();new_ordinary_count=0;new_adapted_count=0;complete_matching_source_count=0;ordinary_baseline_count=192;adapted_baseline_count=41;historical92_excluded=$true})
$Before=@(Get-Content "$Own/evidence/protected-before.json" -Raw | ConvertFrom-Json)+@(Get-Content "$Own/evidence/implementation-protected-before.json" -Raw | ConvertFrom-Json)
$After=@($Before | ForEach-Object { $h=Hash $_.path; [ordered]@{path=$_.path;before_sha256=$_.sha256;after_sha256=$h;unchanged=($h -eq $_.sha256);bytes=(Get-Item -LiteralPath $_.path).Length} })
if (@($After | Where-Object {-not $_.unchanged}).Count -gt 0) { throw 'Protected input changed.' }
Save "$Own/protected-hashes.json" ([ordered]@{schema='apollo-protobuf-v6-protected-hashes-v1';all_unchanged=$true;inputs=$After;scope='All consumed sealed raw sources, prior source inventories, coordination/prior docs, indexes, shared scripts, original JAR, compiler, launcher and disassembler protected before consumption and compared after experiments.'})
Save "$Own/evidence/evidence.json" ([ordered]@{schema='apollo-protobuf-v6-result-v1';date='2026-11-29';new_ordinary_entries=@();new_adapted_entries=@();complete_matching_source_units=0;unique_source_units=12;unique_original_closure_entries=28;target_compiler_experiments=3;final_passing_subset_compilations=0;strict_comparisons=2;selected_emitted_observations=32;matched_observations=0;mismatched_observations=32;unresolved_observations=0;trials=$Trials;protected_input_count=$After.Count;protected_inputs_unchanged=$true;registered_manifest=$null;manifest_reason='None: no passing complete source subset.';all_failed_observations="$Own/evidence/source-dispositions.json";limits=@('Structural-only unchanged resolved-class-structure-v1 oracle; no matches obtained.','No serialization, runtime, source text, JVM verification, linkage, or whole-client equivalence.','Eight enum units have complete 16-entry emitted closures preserved twice; every class mismatches.','Four new implementation units have 12 original entries but zero emitted outputs in one failed batch. Only Miss produced diagnostics; the other three were not measured independently.','Enum source initializer movement was the only source change; no classfile adaptation, metadata removal, dependency rewriting, or original code/frame copying.','Compiler budget exhausted at three new experiments. No historical compiler/verifier replay; no final subset compilation without a passing complete closure.','Originals, dependencies, old adapted tools and all sealed inputs remain unchanged. No downloads, network, Git commands, target loading, delegation, or writes outside owned paths.');serialization_or_runtime_equivalence_claimed=$false})
Write-Output "Finalized 3 experiments, 32 preserved mismatches, 0 new ordinary/adapted entries; $($After.Count) protected inputs unchanged."
