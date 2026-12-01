param([string]$Attempt='attempt-02')
$ErrorActionPreference='Stop'
if($Attempt -notmatch '^attempt-[0-9][0-9]$'){throw 'Use attempt-NN'}
$repo=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$evidence=Join-Path $PSScriptRoot "evidence/$Attempt"
$buildRoot=Join-Path $repo 'fabric-mod/build/agent45-wave2/39-record-components'
function SaveJson([string]$Path,$Value){$Value | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8}
function ReadJson([string]$Path){Get-Content -Raw -LiteralPath $Path | ConvertFrom-Json}
function Fact([string]$Path){$file=Get-Item -LiteralPath $Path;[ordered]@{path=$file.FullName.Substring($repo.Length+1).Replace('\','/');bytes=$file.Length;sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath $Path).Hash.ToLowerInvariant()}}
$completion=ReadJson (Join-Path $evidence 'completion.json')
if($completion.status -ne 'PASS'){throw 'No passing completed attempt'}
$baseline=ReadJson (Join-Path $evidence 'baseline/probe.json')
$patched=ReadJson (Join-Path $evidence 'patched/probe.json')
$baselineSelf=ReadJson (Join-Path $evidence 'baseline-selftest.json')
$patchedSelf=ReadJson (Join-Path $evidence 'patched-selftest.json')
foreach($report in @($baseline,$patched,$baselineSelf,$patchedSelf)){if($report.failed -ne 0){throw 'A required suite failed'}}
$coverage=ReadJson (Join-Path $evidence 'existing-coverage.json')
$rows=Import-Csv -LiteralPath (Join-Path $repo 'fabric-mod/docs/generated/member-annotations/member-coverage.csv')
if($rows.Count -ne 17432 -or @($rows | Where-Object {$_.status -ne 'parsed'}).Count -ne 0){throw 'Coverage CSV count/status mismatch'}
$before=ReadJson (Join-Path $evidence 'protected-before.json')
$protectedFinal=foreach($item in $before){Fact $item.path}
foreach($item in $protectedFinal){
    $prior=$before | Where-Object {$_.path -eq (Join-Path $repo $item.path).Replace('\','/')}
    if($null -eq $prior -or $prior.sha256 -ne $item.sha256 -or $prior.bytes -ne $item.bytes){throw 'Protected input changed'}
}
SaveJson (Join-Path $evidence 'protected-final.json') @($protectedFinal)
$measurement=[ordered]@{
    baseline_probe=@{passed=$baseline.passed;failed=$baseline.failed};patched_probe=@{passed=$patched.passed;failed=$patched.failed};
    baseline_original_selftest=@{passed=$baselineSelf.passed;failed=$baselineSelf.failed};patched_original_selftest=@{passed=$patchedSelf.passed;failed=$patchedSelf.failed};
    rejected_prefixes=@($patched.malformed_cases | Where-Object {$_.case -like 'all proper*'});
    named_malformed_cases=@($patched.malformed_cases | Where-Object {$_.case -notlike 'all proper*'}).Count;
    baseline_named_rejection_cases_including_opaque_characterization=@($baseline.malformed_cases | Where-Object {$_.case -notlike 'all proper*'}).Count;
    illegal_component_attribute_names=@($patched.malformed_cases | Where-Object {$_.case -like 'illegal component *'}).Count;
    rejected_non_component_type_targets=@($patched.malformed_cases | Where-Object {$_.case -like 'component target *'}).Count;
    inventory_coverage_rows=$rows.Count;inventory_status_groups=@($rows | Group-Object status | Select-Object Name,Count);
    shared_tool_sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $repo 'fabric-mod/tools/deobfuscation/RecordStructureAudit.java')).Hash.ToLowerInvariant();
    fork_tool_sha256=(Get-FileHash -Algorithm SHA256 -LiteralPath (Join-Path $PSScriptRoot 'src/RecordStructureAudit.java')).Hash.ToLowerInvariant()
}
SaveJson (Join-Path $evidence 'measurements.json') $measurement
$commandRecords=@(Get-ChildItem -LiteralPath $evidence -Filter '*.command.json' | Sort-Object Name | ForEach-Object {Fact $_.FullName})
$changed=@(Get-ChildItem -LiteralPath $PSScriptRoot,$buildRoot -Recurse -File | ForEach-Object {$_.FullName.Substring($repo.Length+1).Replace('\','/')})
$resultRelative='decompiled/agent45-wave2/39-record-components/result.json'
$inventoryRelative='decompiled/agent45-wave2/39-record-components/FILES.json'
$changed=@($changed + $resultRelative + $inventoryRelative | Sort-Object -Unique)
$result=[ordered]@{
    schema_version=1;task=39;topic='record-components';status='COMPLETE_BOUNDED_SYNTHETIC_PROTOTYPE';
    new_proof_obtained=$true;shared_edits=$false;network_used=$false;nested_agents_used=$false;
    target_classes_loaded_or_executed=$false;fixture_classes_loaded_or_executed=$false;
    strict_match_proven=$false;runtime_proven=$false;whole_original_jar_freshly_parsed=$false;classes_recovered_or_admitted=0;
    owned_directories=@('decompiled/agent45-wave2/39-record-components','fabric-mod/build/agent45-wave2/39-record-components');
    report='decompiled/agent45-wave2/39-record-components/REPORT.md';evidence_attempt=$Attempt;
    actual_existing_coverage=[ordered]@{
        existing_decoder='RecordStructureAudit.java already decodes ordered components, Signature, declaration annotations and type annotations';
        saved_main_jar_sha256=$coverage.inventory_input.sha256;saved_classes_parsed=17432;saved_classes_failed=0;
        verified_member_coverage_csv_rows=$rows.Count;observed_Record_attribute_count_in_saved_inventory=0;
        absence_evidence_kind='Inference from complete persisted opaque-attribute inventory and inspected counting branch; not fresh JAR parse';
        saved_selected_originals_without_Record=4;saved_event_generations_missing=2;
        saved_webosr_generation_components=@(4,11);saved_webosr_comparisons=@('MISMATCH','MISMATCH');
        inventory_artifact_hashes_verified=4;inventory_artifact_bytes=17428873;
        saved_coverage_evidence="decompiled/agent45-wave2/39-record-components/evidence/$Attempt/existing-coverage.json"
    };
    gap=[ordered]@{
        description='Blanket attribute-name uniqueness rejects duplicate opaque component attributes';
        baseline_status='INVALID';prototype_status='UNSUPPORTED';same_opaque_input_comparison='UNPROVEN_INPUT';
        fix_scope='Isolated local copy; allow unknown component attribute multiplicity while preserving all five standard singletons and existing disallowed-attribute checks';
        raw_preservation=@('raw_hex','sha256','cp_sensitive','occurrence_order','attribute_index','offset','length');
        independent_javap_displays_both_unknown_attributes=$true;promoted_to_shared_tool=$false
    };
    measurements=$measurement;
    tested_annotation_value_tags=@('B','C','D','F','I','J','S','Z','s','e','c','@','[');
    tested_type_path_kinds=@(0,1,2,3);required_component_target_type=19;
    commands=$commandRecords;
    failed_attempt=[ordered]@{attempt='attempt-01';prototype_passed=13;prototype_failed=1;
        reason='Test expected truncation after declaring only four opaque bytes; parser instead correctly rejected consumed component bytes with invalid CP index. Corrected declaration exceeds Record envelope. Failure and logs retained.'};
    executable_environment=@{compiler='javac 21.0.11';runtime='Temurin 21.0.11+10-LTS';release=17;compiler_options=@('-proc:none','-implicit:none');fixture_options=@('-g:none');jvm_heap='256m'};
    remaining_unknowns=@('Unknown vendor semantic equivalence and CP relocation','Generic erasure and type-variable resolution','Annotation type-path semantics and annotation-type resolution/default expansion','Complete JVMS and bytecode verification; enum object-descriptor constraint not enforced by current supplemental branch','Preview-version semantics','Strict/source/runtime equivalence','Separate task-38 type-use-tool Record scope and task-40 parameter alignment');
    next_action='Review and integrate the narrow opaque-component multiplicity policy plus regression probes; keep unknown inputs unproven; do not infer original metadata from generated records or bootstrap strings.';
    protected_inputs_unchanged=$true;exact_changed_files=$changed;file_hash_inventory=$inventoryRelative
}
# Derive rather than hard-code the saved-artifact byte sum.
$result.actual_existing_coverage.inventory_artifact_bytes=($coverage.verified_inventory_artifacts | Measure-Object bytes -Sum).Sum
SaveJson (Join-Path $PSScriptRoot 'result.json') $result
$files=@(Get-ChildItem -LiteralPath $PSScriptRoot,$buildRoot -Recurse -File | Where-Object {$_.FullName -ne (Join-Path $PSScriptRoot 'FILES.json')} | Sort-Object FullName | ForEach-Object {Fact $_.FullName})
SaveJson (Join-Path $PSScriptRoot 'FILES.json') ([ordered]@{schema_version=1;scope='Task-39 created files only; inventory excludes its own self hash';files=$files;file_count=$files.Count})
Write-Output "PASS final result and file inventory: $($files.Count) hashed files"
