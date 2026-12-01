$ErrorActionPreference='Stop'
$own=$PSScriptRoot
$root=(Resolve-Path (Join-Path $own '../../..')).Path
function Hash($p) { (Get-FileHash -LiteralPath $p).Hash.ToLowerInvariant() }
function Json($o,$p) { $o | ConvertTo-Json -Depth 90 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
if(Test-Path (Join-Path $own 'inventory.json')) { throw 'Terminal inventory already exists; no resealing' }
$audit=Get-Content -Raw (Join-Path $own 'evidence/audit-result.json') | ConvertFrom-Json -AsHashtable
$close=Get-Content -Raw (Join-Path $own 'evidence/close-evidence-result.json') | ConvertFrom-Json -AsHashtable
$proof=Get-Content -Raw (Join-Path $own 'evidence/protection-and-source-readback.json') | ConvertFrom-Json -AsHashtable
$archive=Get-Content -Raw (Join-Path $own 'evidence/original-archive-readback.json') | ConvertFrom-Json -AsHashtable
if($audit.numeric_exit -ne 0 -or $close.numeric_exit -ne 0 -or -not $archive.all_pass -or -not $proof.all_pass -or $audit.unreviewed -ne 0 -or $audit.baseline -ne 598) { throw 'Final prerequisites failed' }
$processes=@(Get-ChildItem (Join-Path $own 'evidence/processes') -Directory | Sort-Object Name | ForEach-Object { Get-Content -Raw (Join-Path $_.FullName 'invocation.json') | ConvertFrom-Json -AsHashtable })
if($processes.Count -ne 4 -or @($processes | Where-Object { $null -eq $_.numeric_exit }).Count -gt 0) { throw 'Process receipts incomplete' }
$expected=@(1,1,0,0)
for($i=0;$i -lt $expected.Count;$i++) { if($processes[$i].numeric_exit -ne $expected[$i]) { throw 'Unexpected process exit' } }
Json @{schema='apollo-common-v10-invocations-v1';processes=$processes;target_compiles=0;new_jvm_processes=0;strict_oracle_runs=0;adaptations=0;target_execution=$false;helper_heaps='PowerShell static audits only; no Java heap used';seal_command="& 'decompiled/roundtrip-candidates/apollo-common-v10/seal.ps1'";seal_exit_receipt='Returned by harness; inventory itself is the last durable write. No post-seal receipt mutation.'} (Join-Path $own 'invocation-inventory.json')
Json @{schema='apollo-common-v10-accepted-classes-v1';status='ZERO_ADDITION_NO_SUPPORTED_NEW_COMPLETE_HYPOTHESIS';baseline=598;new_ordinary=0;new_adapted=0;new_complete_source_units=0;classes=@();ordinary=@();adapted=@();reason='44 reserved owners, 6 frozen-oracle type-annotation boundaries, 19 generated protobuf implementations without new complete repair, 1 known Deprecated mismatch; no new compiler or oracle measurements';source_dispositions='source-dispositions.json';policy='resolved-class-structure-v1';original_jar_sha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';oracle_sha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'} (Join-Path $own 'accepted-classes.json')
Json @{schema='apollo-common-v10-result-v1';scope='apollo-common-v10';status='ZERO_ADDITION_BLOCKED';baseline=@{ordinary=286;adapted=312;union=598};new_ordinary=0;new_adapted=0;new_complete_source_units=0;screened_source_units=70;screened_original_classes=130;disposition_counts=$audit.disposition_counts;compiler_hypotheses_used=0;compiler_hypotheses_maximum=3;optional_preregistered_complete_subset_used=0;target_compiles=0;compiler_input_versions=@();emitted_stage_archives=@();new_strict_reports=@();new_oracle_runs=0;adaptations=0;new_jvm_processes=0;actual_validations=@{sealed_durable_artifacts=641;sealed_artifact_failures=0;raw_source_snapshot_checks=70;original_class_archive_members=130;original_class_archive_all_pass=$archive.all_pass;protected_inputs=$proof.protected_count;protected_inputs_unchanged=$proof.all_pass;process_exits=@($processes.numeric_exit);static_audit_exit=$audit.numeric_exit;evidence_closure_exit=$close.numeric_exit};historical_evidence_is_context_only=$true;no_new_acceptance=$true;whole_client_readiness='UNKNOWN';policy='resolved-class-structure-v1';limitations=@('Static screening and saved context do not establish a current target compiler or strict oracle result.','Frozen unsupported metadata remains unresolved.','Historical protobuf trials do not measure all 19 current common implementation owners.','Protection timing labels retain orientation-read and current-only qualifications.');git_operations=0;delegation=0;downloads=0;target_execution=$false;writes_outside_owned_tree=0;background_writes_remaining=0} (Join-Path $own 'result.json')
$finalPins=@()
foreach($check in $proof.protected_checks) {
    $actual=Hash (Join-Path $root $check.path)
    if($actual -ne $check.before_sha256) { throw 'Final protected input changed' }
    $finalPins+=,@{path=$check.path;before_sha256=$check.before_sha256;after_sha256=$actual;unchanged=$true;timing=$check.timing;observed_before_utc=$check.observed_before_utc;observed_after_utc=[DateTime]::UtcNow.ToString('o')}
}
Json @{schema='apollo-common-v10-protected-hashes-v1';checks=$finalPins;all_unchanged=$true;count=$finalPins.Count;timing_caveat='Current checks do not prove historical timing. Initial orientation reads were before first pins, explicitly labeled. Tool orchestration sources are sealed by final inventory only, not claimed historically pre-pinned.';historical_carry_checks='evidence/historical-context.json';no_compiler_inputs=$true} (Join-Path $own 'protected-hashes.json')
$files=@(Get-ChildItem -LiteralPath $own -Recurse -File | Sort-Object FullName)
$records=@()
foreach($f in $files) {
    if($f.Name -eq 'inventory.json' -and $f.DirectoryName -eq $own) { continue }
    $records+=,@{path=[IO.Path]::GetRelativePath($root,$f.FullName).Replace('\','/');bytes=$f.Length;sha256=(Hash $f.FullName)}
}
$inventory=Join-Path $own 'inventory.json'
Json @{schema='apollo-common-v10-terminal-inventory-v1';sealed_utc=[DateTime]::UtcNow.ToString('o');scope='decompiled/roundtrip-candidates/apollo-common-v10';baseline=598;new_ordinary=0;new_adapted=0;new_complete_source_units=0;artifact_count=$records.Count;files=$records;excludes_only=@('decompiled/roundtrip-candidates/apollo-common-v10/inventory.json');external_documents=@();scratch_files=@();background_writes_remaining=0;terminal_write=$true} $inventory
# Read-only output after the terminal write. No durable writes follow.
[pscustomobject]@{inventory_sha256=(Hash $inventory);artifact_count=$records.Count;new_ordinary=0;new_adapted=0;new_complete_source_units=0;protected_inputs=$finalPins.Count;actual_process_exits=@($processes.numeric_exit);numeric_exit=0} | ConvertTo-Json -Depth 10
