$ErrorActionPreference = 'Stop'
$rootPath = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$inventoryPath = Join-Path $PSScriptRoot 'inventory.json'
if(Test-Path -LiteralPath $inventoryPath){throw 'Terminal inventory already exists; do not write or reseal.'}
function Read-Json([string]$p){Get-Content -LiteralPath $p -Raw | ConvertFrom-Json -AsHashtable}
function Write-Json([string]$p,$v){$v | ConvertTo-Json -Depth 100 | Set-Content -LiteralPath $p -Encoding utf8}
function Digest([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Relative([string]$p){[IO.Path]::GetRelativePath($rootPath,$p).Replace('\','/')}
$gatePath=Join-Path $PSScriptRoot 'evidence/novelty-gate.json'
$g=Read-Json $gatePath
$first=Read-Json (Join-Path $PSScriptRoot 'evidence/gate-command.json')
$second=Read-Json (Join-Path $PSScriptRoot 'evidence/gate-attempt-02-command.json')
if($first.numeric_child_exit -ne 1 -or $second.numeric_child_exit -ne 0){throw 'Actual gate exits differ from the reviewed 1/0 sequence.'}
if($g.result -ne 'BOUNDED_NONMATCH_NO_NOVEL_SUPPORTED_API_TARGET' -or $g.novelUnreservedNames.Count -ne 0 -or $g.newlyUnrepresentedNames.Count -ne 0){throw 'Gate does not support bounded handoff.'}
if($g.selectedSourceUnits.Count -or $g.emittedEntries.Count -or $g.strictReports.Count -or $g.newOrdinaryEntries.Count -or $g.newAdaptedEntries.Count){throw 'Unexpected target result.'}
$counts=@()
foreach($group in ($g.sourceUnits | Group-Object disposition)){
  $total=0
  foreach($row in $group.Group){$total += $row.originalClasses.Count}
  $counts += [ordered]@{disposition=$group.Name;source_units=$group.Count;original_entries=$total}
}
$entriesTotal=0
foreach($row in $counts){$entriesTotal += $row.original_entries}
if($entriesTotal -ne $g.currentScopedEntries -or $g.sourceUnits.Count -ne $g.savedSourceUnits){throw 'Gate count reconciliation failed.'}
$historical=@($g.reservedEntriesWithoutOwnerRow | Where-Object {$_ -like 'com/lunarclient/apollo/mods/impl/*'})
$unconfirmed=$g.currentReservationEntries-$g.confirmedCounts.union
$clarification=[ordered]@{
  schema='apollo-api-v9-reservation-label-clarification-v1'
  raw_report=Relative $gatePath
  raw_report_sha256=Digest $gatePath
  original_field='pendingReservationEntries'
  correct_meaning='All reserved entries not in the confirmed list, including separate historical holders; not a count of pending v8 gains.'
  reserved_entries_not_confirmed=$unconfirmed
  historical_holder_entries_not_confirmed=$historical.Count
  other_unconfirmed_reserved_entries=($unconfirmed-$historical.Count)
  raw_report_preserved_unchanged=$true
  raw_report_replayed=$false
}
Write-Json (Join-Path $PSScriptRoot 'evidence/reservation-label-clarification.json') $clarification

$allPins=@()
foreach($name in @('initial-pins.json','original-pin.json','v8-boundary-pins.json','saved-evidence-pins.json','research-pins.json')){
  $data=Read-Json (Join-Path $PSScriptRoot $name)
  if($data -is [array]){$allPins += $data}elseif($data.ContainsKey('observations')){$allPins += $data.observations}else{$allPins += $data}
}
$executionPins=@()
foreach($name in @('gate-execution-pins.json','gate-attempt-02-execution-pins.json')){
  $executionPins += @(Read-Json (Join-Path $PSScriptRoot "evidence/$name"))
}
$nodeBefore=@($executionPins | Where-Object {$_.role -eq 'offline-node-executable'})
$allPins += $nodeBefore
$unique=@{}
$observations=@()
foreach($pin in $allPins){
  $p=if([IO.Path]::IsPathRooted($pin.path)){$pin.path}else{Join-Path $rootPath $pin.path}
  $resolved=(Resolve-Path -LiteralPath $p).ProviderPath
  $key=$resolved.ToLowerInvariant()
  if($unique.ContainsKey($key) -and $unique[$key].sha256 -ne $pin.sha256){throw "Conflicting protected-input alias: $resolved"}
  $unique[$key]=$pin
  $observations += [ordered]@{reported_path=$pin.path;resolved_path=$resolved;before_sha256=$pin.sha256;before_length=$pin.length;before_observed_utc=$pin.observed_utc;timing=$pin.timing;role=$pin.role}
}
$protected=@()
foreach($key in @($unique.Keys | Sort-Object)){
  $pin=$unique[$key]
  $p=if([IO.Path]::IsPathRooted($pin.path)){$pin.path}else{Join-Path $rootPath $pin.path}
  $i=Get-Item -LiteralPath $p
  $after=Digest $p
  if($after -ne $pin.sha256 -or $i.Length -ne $pin.length){throw "Protected external input changed: $p"}
  $protected += [ordered]@{path=$(if($i.FullName.StartsWith($rootPath,[StringComparison]::OrdinalIgnoreCase)){Relative $i.FullName}else{$i.FullName});resolved_path=$i.FullName;sha256=$after;bytes=$i.Length;after_observed_utc=[DateTime]::UtcNow.ToString('o');unchanged=$true;timing=$pin.timing;historical_execution_protection_claimed=$false}
}
$versionChecks=@()
foreach($which in @(@{pin='gate-execution-pins.json';source='evidence/failed-attempt-01-novelty-gate.cjs';wrapper='evidence/failed-attempt-01-run-novelty-gate.ps1'},@{pin='gate-attempt-02-execution-pins.json';source='novelty-gate.cjs';wrapper='run-novelty-gate.ps1'})){
  $ep=@(Read-Json (Join-Path $PSScriptRoot ("evidence/"+$which.pin)))
  foreach($kind in @('source','wrapper')){
    $p=Join-Path $PSScriptRoot $which[$kind]
    $suffix=if($kind -eq 'source'){'novelty-gate.cjs'}else{'run-novelty-gate.ps1'}
    $before=@($ep | Where-Object {[IO.Path]::GetFileName($_.path) -eq $suffix})
    if($before.Count -ne 1 -or (Digest $p) -ne $before[0].sha256 -or (Get-Item -LiteralPath $p).Length -ne $before[0].length){throw "Executed helper version not retained: $p"}
    $versionChecks += [ordered]@{receipt=$which.pin;retained_version=Relative $p;sha256=Digest $p;matches_execution_pin=$true;timing=$before[0].timing}
  }
}
$pwsh=(Get-Process -Id $PID).Path
$currentEnvironment=@([ordered]@{path=$pwsh;sha256=Digest $pwsh;bytes=(Get-Item -LiteralPath $pwsh).Length;observed_utc=[DateTime]::UtcNow.ToString('o');timing='after-use-current-only-no-prior-execution-protection';role='PowerShell-control-plane-host'})
$protection=[ordered]@{schema='apollo-api-v9-protected-inputs-v1';observations=$observations;unique_resolved_windows_paths=$protected.Count;unique_inputs=$protected;owned_executed_helper_versions=$versionChecks;after_only_environment=$currentEnvironment;unavailable_environment_paths=@();known_unavailable_historical_evidence='Four historical configuration inverse-audit JSONL streams remain unavailable per coordination; not opened or reconstructed.';late_first_read_paths=@($observations | Where-Object {$_.timing -like 'late-*'} | ForEach-Object {$_.reported_path});conflicting_aliases=@();unexpected_changes=@();notes=@('Coordination README/reservation first tool reads preceded their initial pins.','No before-hash is invented for old v8/research executions.','Owned helper source versions are retained individually; changes do not masquerade as a single unchanged protected path.','Python command resolution was observed, but Python was not invoked. No current missing-interpreter failure is claimed.','Raw sources, unused JDKs, dependencies and active peers were not read or pinned in this workstream.')}
Write-Json (Join-Path $PSScriptRoot 'protected-hashes.json') $protection
$invocations=[ordered]@{schema='apollo-api-v9-actual-invocations-v1';offline_node_gate_invocations=2;node_executable=$second.executable;attempts=@($first,$second);retained_helper_versions=$versionChecks;helper_development_failure=[ordered]@{numeric_exit=1;reason='Invalid assumption that all reserved class entries have a reserved owner row.';stopped_before='Original central-directory name inspection';preserved=$true};target_compiler_hypotheses_used=0;target_compiler_hypotheses_allowed=3;optional_preregistered_subset_compiles=0;optional_subset_limit=1;target_compiler_invocations=0;helper_compiler_invocations=0;jvm_invocations=0;oracle_invocations=0;transformation_invocations=0;no_op_transform_stages=0;old_job_replays=0;python_invocations=0;background_jobs=0;expanded_compiler_argfiles=@();ordered_compiler_classpaths=@();seal_command=[ordered]@{executable=$pwsh;argv=@('-NoProfile','-File',(Join-Path $PSScriptRoot 'seal.ps1'));numeric_exit='Observed by the calling shell after final inventory readback; not predicted inside this receipt.'};control_plane='Additional synchronous PowerShell tool calls created pins, listed exact directories, read saved evidence and preserved failed helper versions. They did not invoke Java or historical scripts. Tool-call requests/results retain their exact submitted commands.'}
Write-Json (Join-Path $PSScriptRoot 'evidence/invocation-inventory.json') $invocations
$zero=[ordered]@{ordinary_classes=0;adapted_classes=0;distinct_classes=0;selected_source_units=0;complete_source_units=0;partial_source_units=0;mixed_source_units=0;emitted_classes=0}
$result=[ordered]@{schema='apollo-api-v9-bounded-result-v1';date='2026-11-30';assignment=1;assignment_group_size=15;result=$g.result;new=$zero;current_context=[ordered]@{reserved_entries=$g.currentReservationEntries;reserved_owners=$g.currentReservationOwners;confirmed=$g.confirmedCounts;reserved_not_confirmed=$unconfirmed;historical_holder_reservations=$historical.Count;other_unconfirmed_reservations=($unconfirmed-$historical.Count);confirmation_authority='Pinned current coordination file; no pending reservation promoted.'};scope=$g.scope;current_scoped_original_entries=$g.currentScopedEntries;saved_source_owners=$g.savedSourceUnits;unrepresented_names=@();novel_unreserved_names=@();disposition_counts=$counts;novelty_gate=[ordered]@{path=Relative $gatePath;sha256=Digest $gatePath;bytes=(Get-Item -LiteralPath $gatePath).Length;numeric_exit=$second.numeric_child_exit;raw_pending_field_clarification='evidence/reservation-label-clarification.json'};ordinary_entries=@();adapted_entries=@();source_units=@();compiler_inputs=@();source_to_compiler_bridges=@();compiler_commands=@();compiler_suppliers=@();expanded_argfiles=@();complete_emitted_inventories=@();candidate_stages=@();no_op_stage_hashes=@();strict_reports=@();failed_compiler_scopes=@();genuine_ordinary_manifest=$null;build_directory=$null;target_hypotheses_used=0;optional_subset_used=0;offline_node_gate_invocations=2;actual_node_exits=@(1,0);oracle_policy='resolved-class-structure-v1';oracle_invocations=0;source_edits=0;source_inspection_snapshot='No new raw source reads/snapshot; historical source identities are explicitly saved evidence in the gate.';original_sha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';oracle_source_sha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991';protected_receipt='protected-hashes.json';terminal_inventory='inventory.json';matching_document='fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v9.md';limitations=$g.limitations;no_git=$true;no_delegation=$true;no_downloads=$true;no_client_native_code_loading=$true;no_active_peer_reads=$true;no_shared_or_sealed_edits=$true;no_attribute_stripping_or_code_frame_grafts=$true;no_background_writes=$true}
Write-Json (Join-Path $PSScriptRoot 'result.json') $result
Write-Json (Join-Path $PSScriptRoot 'accepted-entries.json') ([ordered]@{schema='apollo-api-v9-empty-acceptance-v1';result=$g.result;ordinary_entries=@();adapted_entries=@();source_units=@();new_ordinary=0;new_adapted=0;new_distinct=0;strict_reports=@();reason='Bounded no-novel-supported-target finding; no target compile or oracle job.'})
$doc=Join-Path $rootPath 'fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v9.md'
foreach($p in @((Join-Path $PSScriptRoot 'RESULT.md'),$doc)){
  $text=Get-Content -LiteralPath $p -Raw
  if(-not $text.Contains($g.result) -or -not $text.Contains('146') -or -not $text.Contains('201') -or -not $text.Contains('621') -or -not $text.Contains('453')){throw "Report consistency check failed: $p"}
}
$reread=Read-Json (Join-Path $PSScriptRoot 'result.json')
if($reread.new.distinct_classes -ne 0 -or $reread.actual_node_exits[0] -ne 1 -or $reread.actual_node_exits[1] -ne 0){throw 'Structured result readback failed.'}
Write-Json (Join-Path $PSScriptRoot 'evidence/terminal-validation.json') ([ordered]@{schema='apollo-api-v9-preinventory-validation-v1';observed_utc=[DateTime]::UtcNow.ToString('o');structured_result_readback='PASS';report_consistency='PASS';gate_counts_reconciled='PASS';external_protection='PASS';executed_helper_versions='PASS';retained_development_failure='PASS';actual_node_exits=@(1,0);no_java_or_historical_measurement_replay=$true;inventory_verification='Performed read-only after the last durable inventory write; actual outcome returned to caller.'})

# This inventory is the final durable write. Everything below it is read-only.
$ownedFiles=@(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File | Where-Object {$_.FullName -ne $inventoryPath})+@(Get-Item -LiteralPath $doc)
$files=@($ownedFiles | Sort-Object FullName | ForEach-Object {[ordered]@{path=Relative $_.FullName;sha256=Digest $_.FullName;bytes=$_.Length}})
Write-Json $inventoryPath ([ordered]@{schema='apollo-api-v9-terminal-inventory-v1';created_utc=[DateTime]::UtcNow.ToString('o');algorithm='SHA-256';scope='decompiled/roundtrip-candidates/apollo-api-v9/ plus matching Fabric document';excludes_only=Relative $inventoryPath;file_count=$files.Count;files=$files;write_cutoff='This inventory is the final durable artifact; successful readback seals the owned work.'})
$inventory=Read-Json $inventoryPath
$actual=@(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File | Where-Object {$_.FullName -ne $inventoryPath} | ForEach-Object {Relative $_.FullName})+@(Relative $doc)
$expected=@($inventory.files | ForEach-Object {$_.path})
if(@(Compare-Object ($actual | Sort-Object) ($expected | Sort-Object)).Count -ne 0 -or $inventory.file_count -ne $actual.Count){throw 'Terminal inventory path coverage failed; do not claim a seal.'}
foreach($f in $inventory.files){$p=Join-Path $rootPath $f.path;if((Digest $p) -ne $f.sha256 -or (Get-Item -LiteralPath $p).Length -ne $f.bytes){throw "Terminal inventory member readback failed: $p"}}
[ordered]@{sealed=$true;result=$g.result;new_ordinary=0;new_adapted=0;new_distinct=0;new_source_units=0;target_hypotheses=0;optional_subsets=0;target_compilers=0;helper_compilers=0;oracle_invocations=0;jvm_invocations=0;offline_node_invocations=2;actual_node_exits=@(1,0);source_owners=$g.savedSourceUnits;original_entries=$g.currentScopedEntries;reserved_entries=$g.currentReservationEntries;confirmed_entries=$g.confirmedCounts.union;protected_unique_paths=$protected.Count;inventory_file_count=$inventory.file_count;inventory_bytes=(Get-Item -LiteralPath $inventoryPath).Length;inventory_sha256=Digest $inventoryPath;remaining_background_writes=0} | ConvertTo-Json -Depth 8
exit 0
