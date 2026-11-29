$ErrorActionPreference='Stop'
$root='D:\projects\Lunar-client-crack'
$ev=Join-Path $root 'decompiled/roundtrip-candidates/f3-v2/evidence/frame-recomputation'
$build=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2/frame-recomputation'
function Hash($p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function SaveNewJson($p,$v){if(Test-Path $p){throw "Evidence already exists: $p"};[IO.File]::WriteAllText($p,(($v | ConvertTo-Json -Depth 100)+"`n"),[Text.UTF8Encoding]::new($false))}
$plainPath=Join-Path $root 'decompiled/roundtrip-candidates/f3-v2/evidence/run-03-final.selected-results.json'
$plain=Get-Content -Raw $plainPath | ConvertFrom-Json
$actual=Get-Content -Raw (Join-Path $ev 'run-01.f3.original-vs-recomputed.selected-results.json') | ConvertFrom-Json
$gate=Get-Content -Raw (Join-Path $ev 'run-01.f3.raw-vs-recomputed.selected-results.json') | ConvertFrom-Json
$transform=Get-Content -Raw (Join-Path $ev 'run-01.f3.recomputation.json') | ConvertFrom-Json
$tests=Get-Content -Raw (Join-Path $ev 'run-01.self-test.json') | ConvertFrom-Json
$negative=Get-Content -Raw (Join-Path $ev 'run-01.negative-cli.json') | ConvertFrom-Json
$fixture=Get-Content -Raw (Join-Path $ev 'run-01.fixture.raw-vs-recomputed.selected-results.json') | ConvertFrom-Json
$protected=Get-Content -Raw (Join-Path $ev 'protected-before.json') | ConvertFrom-Json
$changed=@($protected | Where-Object {(Hash (Join-Path $root $_.path)) -ne $_.sha256})
if($changed.Count -ne 0){throw 'Protected input drift'}
$tool=Join-Path $root 'fabric-mod/tools/deobfuscation/RecomputeStackMaps.java'
if((Hash $tool) -ne (Hash (Join-Path $ev 'tool-build-01.RecomputeStackMaps.java'))){throw 'Tool differs from compiled/tested snapshot'}
$compactFiles=Get-ChildItem $ev -Filter '*.selected-results.json' -File
foreach($file in $compactFiles){
    $r=Get-Content -Raw $file.FullName | ConvertFrom-Json
    if($r.PSObject.Properties.Name -contains 'original_only'){throw 'Unexpected giant original_only list in durable evidence'}
    foreach($row in $r.results){
        if(@($row.differences).Count -ge 40){throw 'Verifier fact display cap reached'}
        foreach($d in $row.differences){if($d.original -match '\[truncated\]' -or $d.recompiled -match '\[truncated\]'){throw 'Truncated strict difference'}}
    }
}
[IO.File]::Copy($plainPath,(Join-Path $ev 'plain-compiled.selected-results.json'),$false)
$diffs=@(foreach($r in $actual.results){
    $p=@($plain.results | Where-Object entry -eq $r.entry)[0]
    foreach($d in $r.differences){
        $old=@($p.differences | Where-Object fact -eq $d.fact)[0]
        @{entry=$r.entry;fact=$d.fact;original=$d.original;plain_compiled=$old.recompiled;independently_recomputed=$d.recompiled;plain_class_sha256=$p.recompiled_sha256;recomputed_class_sha256=$r.recompiled_sha256;original_class_sha256=$r.original_sha256}
    }
})
SaveNewJson (Join-Path $ev 'all-original-comparison-differences.json') $diffs
$summary=@{
    schema='f3-independent-frame-recomputation-followup-v1'
    tool_source='fabric-mod/tools/deobfuscation/RecomputeStackMaps.java';tool_sha256=(Hash $tool)
    tested_build_snapshot_identical=$true
    toolchain='JDK 21.0.11; jdk.internal.org.objectweb.asm ASM9; explicit --add-exports at compile and run; no external ASM JAR'
    compiler_diagnostics=@{errors=0;warnings=1;warning='Xlint try-resource variable is intentionally unused in negative unsafe-JAR self-test';file='tool-build-01.compile.log'}
    tests=@{synthetic_self_tests=$tests.passed;cli_negative_cases=@($negative).Count;all_passed=$true;fixture_strict_gate_accepted=$true;fixture_selected=$fixture.selected;fixture_frame_only_differing_facts=@($fixture.results | ForEach-Object {$_.differences}).Count;alternate_original_code_and_frames_produce_identical_output=$true;unreachable_rewrite_rejected_without_output=$true;unresolved_metadata_rejected_without_output=$true}
    f3=@{
        raw_vs_recomputed_gate=@{accepted=$true;selected=$gate.selected;raw_identical_structures=$gate.matched;frame_only_mismatches=$gate.mismatched;frame_only_differing_facts=@($gate.results | ForEach-Object {$_.differences}).Count;unresolved=$gate.unresolved;new_or_missing_classes=0;members_or_instructions_changed=$false}
        plain_compiled_vs_original=@{selected=$plain.selected;matched=$plain.matched;mismatched=$plain.mismatched;unresolved=$plain.unresolved;original_missing=$plain.original_missing;differing_facts=@($plain.results | ForEach-Object {$_.differences}).Count}
        independently_recomputed_vs_original=@{selected=$actual.selected;matched=$actual.matched;mismatched=$actual.mismatched;unresolved=$actual.unresolved;original_missing=$actual.original_missing;differing_facts=$diffs.Count;all_differences_are_stackmaps=(@($diffs | Where-Object {$_.fact -notlike '*/Code/StackMapTable'}).Count -eq 0);original_only_count=$actual.original_only_count}
        emitted_classes=$transform.emitted_classes;all_emitted_classes_retained=$true;common_superclass_queries=$transform.common_superclass_queries;hierarchy_headers_read=@($transform.metadata_headers_read).Count;original_jar_headers_read=@($transform.metadata_headers_read | Where-Object {$_.source -like 'header-only-jar:*'}).Count
        original_frame_pruning_reproduced=$false;fidelity_improvement_obtained=$false
    }
    conditional_followups=@{hud_editor='NOT_RUN';events='NOT_RUN';reason='F3 independent recomputation obtained no original strict matches or reduced differing facts; successful-F3 condition was not met.'}
    protected_inputs_checked=$protected.Count;protected_inputs_changed=@();raw_sources_classes_manifest_existing_tools_preserved=$true
    original_jar_sha256=$actual.original_jar_sha256;original_class_entries=$actual.original_class_entries
    original_headers_only_flags=7;candidate_skip_frames_flag=4;compute_frames_flag=2;method_wrapper_forces_replay=$true
    no_original_frames_or_code_used_to_compute_output=$true;expected_frames_never_used_to_choose_output=$true;no_class_for_name_or_target_loading=$true
    target_classes_loaded_or_executed=$false;plain_javac_match_claimed=$false;source_identity_proven=$false;full_jvm_verification_performed=$false;runtime_equivalence_proven=$false;whole_jar_parity_proven=$false
    durable_original_only_list_omitted=$true;all_returned_selected_differences_retained_untruncated=$true
    notes_path='fabric-mod/docs/deobfuscation/roundtrip/frame-recomputation.md';notes_sha256=(Hash (Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/frame-recomputation.md'))
}
SaveNewJson (Join-Path $ev 'evidence.json') $summary
SaveNewJson (Join-Path $ev 'full-report-hashes.json') @(Get-ChildItem $build -Filter '*.json' -File | Sort-Object Name | ForEach-Object {@{path=[IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/');bytes=$_.Length;sha256=(Hash $_.FullName)}})
SaveNewJson (Join-Path $ev 'artifact-hashes.json') @(Get-ChildItem $ev -File | Where-Object {$_.Name -ne 'artifact-hashes.json'} | Sort-Object Name | ForEach-Object {@{file=$_.Name;bytes=$_.Length;sha256=(Hash $_.FullName)}})
Write-Output ($summary | ConvertTo-Json -Depth 10)
