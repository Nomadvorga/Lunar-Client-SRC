$ErrorActionPreference='Stop'
$own=$PSScriptRoot
$root=(Resolve-Path (Join-Path $own '../../..')).Path
function Hash($p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant() }
function Save($o,$p) { $o | ConvertTo-Json -Depth 50 | Set-Content -LiteralPath $p -Encoding utf8NoBOM }
$invPath=Join-Path $own 'inventory.json'
if(Test-Path -LiteralPath $invPath) { throw 'Terminal inventory already exists; no resealing' }
$pre=Get-Content -Raw (Join-Path $own 'evidence/preflight.json') | ConvertFrom-Json -AsHashtable
$proc=Get-Content -Raw (Join-Path $own 'evidence/processes/01-preflight/invocation.json') | ConvertFrom-Json -AsHashtable
$pins=Get-Content -Raw (Join-Path $own 'evidence/input-hashes.json') | ConvertFrom-Json -AsHashtable
if($pre.status -ne 'BLOCKED_BEFORE_SOURCE_SELECTION' -or $proc.numeric_exit -ne 0 -or $pre.validations.admission_chain_links_consistent -ne $true) { throw 'Preflight prerequisites invalid' }
$after=@()
foreach($pin in $pins) {
    $actual=Hash (Join-Path $root $pin.path)
    $same=$actual -eq $pin.sha256
    if(-not $same) { throw "Pinned coordination input changed: $($pin.path)" }
    $after+=,@{path=$pin.path;resolved_path=$pin.resolved_path;before_sha256=$pin.sha256;after_sha256=$actual;bytes=$pin.bytes;unchanged=$same;timing=$pin.timing;verification_utc=[DateTime]::UtcNow.ToString('o')}
}
Save @{schema='apollo-common-extensions-v11-protected-hashes-v1';items=$after;count=$after.Count;all_unchanged=$true;timing_caveat='Every initial read preceded the first saved hash in this blocked preflight. Later checks prove only current stability, not historical timing.';target_compiler_inputs=@();compiler_oracle_tools_not_invoked=$true} (Join-Path $own 'protected-hashes.json')
$script=Join-Path $own 'seal.ps1'
$tool=$script
Save @{schema='apollo-common-extensions-v11-invocations-v1';preflight=$proc;target_compiler_invocations=0;official_roundtrip_invocations=0;strict_verifier_invocations=0;adapter_invocations=0;target_executions=0;seal_script_sha256=(Hash $tool);seal_argv="& 'decompiled/roundtrip-candidates/apollo-common-extensions-v11/seal.ps1'";seal_exit=0;seal_exit_note='This manifest is written before inventory.json. A nonzero PowerShell exit would prevent terminal inventory creation.'} (Join-Path $own 'invocation-inventory.json')
Save @{schema='apollo-common-extensions-v11-result-v1';status='BLOCKED_BEFORE_SOURCE_SELECTION';latest_admitted_baseline=$pre.latest_admitted_counts;additions=@{ordinary=0;adapted=0;union=0;complete_source_units=0};selected_sources=0;complete_nested_class_closures_measured=0;compiler_input_versions=@();emitted_class_archives=@();strict_reports=@();official_roundtrip=@{invoked=$false;exit=$null;reason='No source selected because complete current reservations/coordination could not be established.'};unchanged_strict_verifier=@{invoked=$false;exit=$null;reason='No compiler output or source candidate exists.'};actual_validations=@{v10_admission_chain_records=8;admission_chain_links_consistent=$pre.validations.admission_chain_links_consistent;v9_to_v10_link_consistent=$pre.validations.v9_to_v10_baseline_link_consistent;latest_admitted_total=$pre.validations.latest_admitted_identity_total;v11_coordination_absent=$true;v11_reservations_absent=$true;protected_inputs_verified=$after.Count;protected_inputs_unchanged=$true;preflight_exit=$proc.numeric_exit};active_peer_trees_inspected=0;target_execution=0;git_operations=0;downloads=0;delegation=0;whole_client_readiness='UNKNOWN';limitations=$pre.limitations;blockers=$pre.blockers} (Join-Path $own 'result.json')
$files=@(Get-ChildItem -LiteralPath $own -Recurse -File | Sort-Object FullName)
$manifest=@()
foreach($f in $files) {
    if($f.FullName -eq $invPath) { continue }
    $manifest+=,@{path=[IO.Path]::GetRelativePath($root,$f.FullName).Replace('\','/');bytes=$f.Length;sha256=(Hash $f.FullName)}
}
Save @{schema='apollo-common-extensions-v11-terminal-inventory-v1';sealed_utc=[DateTime]::UtcNow.ToString('o');scope='decompiled/roundtrip-candidates/apollo-common-extensions-v11';status='BLOCKED_BEFORE_SOURCE_SELECTION';new_ordinary=0;new_adapted=0;new_complete_source_units=0;artifact_count=$manifest.Count;files=$manifest;excludes_only=@('decompiled/roundtrip-candidates/apollo-common-extensions-v11/inventory.json');external_documents=@();scratch_files=@();background_writes_remaining=0;terminal_write=$true} $invPath
[pscustomobject]@{inventory_sha256=(Hash $invPath);artifact_count=$manifest.Count;new_ordinary=0;new_adapted=0;new_complete_source_units=0;protected_inputs=$after.Count;preflight_exit=$proc.numeric_exit;roundtrip_invocations=0;strict_invocations=0;seal_exit=0} | ConvertTo-Json -Depth 10
