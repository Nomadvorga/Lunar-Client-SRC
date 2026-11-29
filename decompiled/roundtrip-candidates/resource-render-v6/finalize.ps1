. "$PSScriptRoot/common.ps1"
if(Test-Path (Join-Path $scope 'inventory.json')){throw 'Terminal seal already exists; no replay or writes'}
$doc='fabric-mod/docs/deobfuscation/roundtrip/resource-render-v6.md'
$selection=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$ordinary=Get-Content (Abs 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json') -Raw|ConvertFrom-Json
$adapted=Get-Content (Abs 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json') -Raw|ConvertFrom-Json
if(@($ordinary.ordinary_entries).Count -ne 192 -or @($adapted.cumulative_adapted_entries).Count -ne 41){throw 'Baseline counts drifted'}
$baseline=@($ordinary.ordinary_entries)+@($adapted.cumulative_adapted_entries)
$ordinaryReport=Get-Content (Join-Path $evidence 'final-subset-strict-full.json') -Raw|ConvertFrom-Json
$adaptedReport=Get-Content (Join-Path $evidence 'texture-pruned-strict-full.json') -Raw|ConvertFrom-Json
foreach($r in @($ordinaryReport,$adaptedReport)){
 if(!$r.selected_scope_matches -or $r.selected -ne 1 -or $r.matched -ne 1 -or $r.mismatched -ne 0 -or $r.unresolved -ne 0 -or $r.original_missing -ne 0 -or $r.policy -ne 'resolved-class-structure-v1'){throw 'Final strict closure failed'}
 if($r.results[0].entry -in $baseline){throw 'Claim overlaps accepted baseline'}
}
$beforeAfter=Get-Content (Join-Path $evidence 'texture-frame-only-gate.json') -Raw|ConvertFrom-Json
if(@($beforeAfter.results[0].differences).Count -ne 2){throw 'Unexpected frame-only gate count'}
foreach($d in $beforeAfter.results[0].differences){if(!$d.fact.EndsWith('/Code/StackMapTable')){throw 'Non-frame mutation'}}
$prune=Get-Content (Join-Path $evidence 'texture-prune-report.json') -Raw|ConvertFrom-Json
if(!$prune.protected_inputs_unchanged -or !$prune.classes[0].idempotent -or !$prune.classes[0].only_stackmap_attribute_bytes_and_lengths_changed){throw 'Prune invariant failed'}
$trial1=Get-Content (Join-Path $evidence 'trial01-class-inventory.json') -Raw|ConvertFrom-Json
$trial2=Get-Content (Join-Path $evidence 'trial02-class-inventory.json') -Raw|ConvertFrom-Json
$final=Get-Content (Join-Path $evidence 'final-subset-class-inventory.json') -Raw|ConvertFrom-Json
if(@($trial1).Count -ne 2 -or @($trial2).Count -ne 1 -or @($final).Count -ne 1){throw 'Compiler output cardinality drift'}
foreach($u in @($selection.selected[0],$selection.selected[1])){if(@($u.original_closure).Count -ne 1){throw 'Original closure differs'}}
if(($trial1|Where-Object entry -eq $final.entry).sha256 -ne $final.sha256){throw 'Final subset does not preserve prior ordinary bytes'}

$commands=@(Get-ChildItem $evidence -Filter '*-command.json'|Sort-Object Name)
if($commands.Count -ne 21){throw "Unexpected measured command count $($commands.Count)"}
$runtimeBindings=@()
$invocations=foreach($f in $commands){
 $c=Get-Content $f.FullName -Raw|ConvertFrom-Json
 $resultPath=Join-Path $evidence ($c.id+'-result.json')
 $r=Get-Content $resultPath -Raw|ConvertFrom-Json
 if($r.command_sha256 -ne (Hash $f.FullName) -or (Hash $c.executable) -ne $c.executable_sha256){throw "Command identity drift $($c.id)"}
 foreach($input in $c.inputs){if((Hash $input.path) -ne $input.sha256){throw "Input drift $($c.id): $($input.path)"}}
 foreach($suffix in @('stdout','stderr')){if((Hash (Join-Path $evidence ($c.id+'-'+$suffix+'.log'))) -ne $r.($suffix+'_sha256')){throw 'Diagnostic drift'}}
 if($c.executable.EndsWith('java.exe')){
  $args=@($c.arguments);$cpIndex=[Array]::IndexOf($args,'-classpath')
  if($cpIndex -ge 0){
   $artifacts=foreach($cpPart in ($args[$cpIndex+1] -split ';')){
    if(Test-Path $cpPart -PathType Container){foreach($binary in Get-ChildItem $cpPart -Recurse -Filter '*.class'){[ordered]@{path=(Rel $binary.FullName);sha256=(Hash $binary.FullName)}}}
    else{[ordered]@{path=(Rel $cpPart);sha256=(Hash $cpPart)}}
   }
   $runtimeBindings+=[ordered]@{invocation=$c.id;recording_time='post-measurement finalization; generated tool classes were not separately hash-listed in original command-time inputs';artifacts=@($artifacts)}
  }
 }
 [ordered]@{id=$c.id;executable=$c.executable;executable_sha256=$c.executable_sha256;arguments=$c.arguments;inputs=$c.inputs;exit_code=$r.exit_code;command=[ordered]@{path=(Rel $f.FullName);sha256=(Hash $f.FullName)};result=[ordered]@{path=(Rel $resultPath);sha256=(Hash $resultPath)}}
}
$target=@($invocations|Where-Object {$_.id -in @('trial01-compile','trial02-compile','final-subset-compile')})
if($target.Count -ne 3){throw 'Target budget accounting failed'}
WriteJson (Join-Path $evidence 'invocation-inventory.json') @{schema='manual-measured-invocations-v6';count=$commands.Count;material_target_experiments=2;permitted_final_passing_subset=1;offline_tool_compilations=2;invocations=@($invocations);nonzero_measurements=@($invocations|Where-Object exit_code -ne 0|Select-Object id,exit_code);orchestration_failures='development-diagnostics.md and dependency-view*-rejection.json';coordinator_reports_fabricated=$false}
WriteJson (Join-Path $evidence 'tool-runtime-bindings.json') @{schema='compiled-tool-artifact-binding-v6';bindings=$runtimeBindings;source_compilation_commands=@('bootstrap-tools','bootstrap-prune-tool');no_tool_class_rebuild_or_mutation_after_bootstrap=$true;target_classes_loaded=$false}

$sources=foreach($u in $selection.selected){
 [ordered]@{owner=$u.owner;raw_source=$u.raw_source;raw_sha256=(Hash $u.raw_source);current_source=$u.source;current_sha256=(Hash $u.source);status=$(if($u.owner.EndsWith('ROHRORIOICHORHHHCRCIIRRHCCCOIR')){'PREFLIGHT_EXCLUDED_UNSUPPORTED_TYPE_ANNOTATION'}else{'COMPLETE_SELECTED_SOURCE'});original_class_entries=$u.original_closure;snapshots=@(Get-ChildItem $build -Recurse -Filter ([IO.Path]::GetFileName($u.source))|ForEach-Object {[ordered]@{path=(Rel $_.FullName);sha256=(Hash $_.FullName)}})}
}
WriteJson (Join-Path $evidence 'source-provenance.json') @{schema='source-provenance-v6';sources=@($sources);substantive_changes='source-repairs.md';stage01_generic_change='trial01-source-repairs.json';stage02_loop_changes='trial02-start.json';raw_sources_modified=$false}
$proofs=@(
 [ordered]@{entry=$ordinaryReport.results[0].entry;classification='ordinary';original_sha256=$ordinaryReport.results[0].original_sha256;candidate_sha256=$ordinaryReport.results[0].recompiled_sha256;source=$selection.selected[1].source;source_sha256=(Hash $selection.selected[1].source);report='evidence/final-subset-strict-full.json';report_sha256=(Hash (Join-Path $evidence 'final-subset-strict-full.json'));complete_source_unit=$true;entire_compiler_scope_passes=$true;emitted_class_count=1;stage='final-ordinary-subset/classes';facts=610},
 [ordered]@{entry=$adaptedReport.results[0].entry;classification='adapted';original_sha256=$adaptedReport.results[0].original_sha256;candidate_sha256=$adaptedReport.results[0].recompiled_sha256;source=$selection.selected[0].source;source_sha256=(Hash $selection.selected[0].source);report='evidence/texture-pruned-strict-full.json';report_sha256=(Hash (Join-Path $evidence 'texture-pruned-strict-full.json'));complete_source_unit=$true;entire_selected_adapted_scope_passes=$true;emitted_class_count=1;stage='trial02/pruned-classes';facts=454;adaptation='unchanged PruneDeadFrameLocals.java; uniform compact encoding; no original input';compiler_output_sha256=$trial2.sha256}
)
WriteJson (Join-Path $evidence 'closure-and-gains.json') @{schema='resource-render-v6-closure-and-gains';new_ordinary=1;new_adapted_excluding_ordinary=1;new_union=2;baseline_ordinary=192;baseline_adapted=41;baseline_overlap=@();proofs=$proofs;source_units_complete=2;original_class_closure_count=2;selected_emitted_nested_anonymous_synthetic_count=0;failed_scopes=@(@{report='evidence/trial01-strict-full.json';selected=2;matched=1;mismatched=1;unresolved=0;missing=0;texture_difference_count=36},@{report='evidence/trial02-strict-full.json';selected=1;matched=0;mismatched=1;unresolved=0;missing=0;texture_difference_count=2});preflight_exclusions=@{owner=$selection.selected[2].owner;reason='unsupported RuntimeInvisibleTypeAnnotations';target_compiled=$false;strict_result=$null};manifest=$null;evidence_kind='manual compiler/oracle proof, not coordinator output';limits=@('Selected strict structural policy only','No original source identity or raw class byte equivalence','No recursive dependency source/ABI/runtime closure','No target/client/OpenGL loading or execution','No resource-pack, buffer lifetime, native, pixel, visual or whole-client parity','No accepted baseline or concurrent sixth-cycle additions counted')}

# Verify every successful view class byte against the sealed donor and new view.
$depAudit=Get-Content (Join-Path $evidence 'dependency-view-audit.json') -Raw|ConvertFrom-Json
if((Hash $depAudit.view) -ne $depAudit.view_sha256){throw 'Dependency view drift'}
$viewZip=[IO.Compression.ZipFile]::OpenRead((Abs $depAudit.view))
$donors=@{}
try{
 if($viewZip.Entries.Count -ne $depAudit.entry_count){throw 'View cardinality drift'}
 foreach($e in $depAudit.entries){
  if(!$donors.ContainsKey($e.donor)){$donors[$e.donor]=[IO.Compression.ZipFile]::OpenRead((Abs $e.donor))}
  foreach($z in @($viewZip,$donors[$e.donor])){
   $entry=$z.GetEntry($e.entry);if($null -eq $entry){throw 'View/donor missing entry'}
   $stream=$entry.Open();try{$hash=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant()}finally{$stream.Dispose()}
   if($hash -ne $e.sha256){throw "Dependency class bytes drift $($e.entry)"}
  }
 }
}finally{$viewZip.Dispose();foreach($z in $donors.Values){$z.Dispose()}}
WriteJson (Join-Path $evidence 'dependency-view-final-validation.json') @{view=(Rel $depAudit.view);sha256=$depAudit.view_sha256;validated_entry_count=$depAudit.entry_count;each_original_donor_and_view_byte_hash_matches=$true;excluded_ambiguous_owners=$depAudit.excluded}

$buildFiles=@(Get-ChildItem $build -Recurse -File|Sort-Object FullName)
$buildInventory=@(foreach($f in $buildFiles){if(($f.Attributes -band [IO.FileAttributes]::ReparsePoint) -ne 0){throw 'Build symlink/reparse point rejected'};[ordered]@{path=(Rel $f.FullName);archive_entry=[IO.Path]::GetRelativePath($build,$f.FullName).Replace('\','/');sha256=(Hash $f.FullName);bytes=$f.Length}})
WriteJson (Join-Path $evidence 'build-output-inventory.json') @{schema='complete-build-output-inventory-v6';root=(Rel $build);count=$buildInventory.Count;files=$buildInventory;includes_partial_rejected_dependency_views=$true;original_jar_archived=$false}
$archive=Join-Path $evidence 'all-build-outputs.zip'
$zip=[IO.Compression.ZipFile]::Open($archive,[IO.Compression.ZipArchiveMode]::Create)
try{foreach($f in $buildInventory){[void][IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip,(Abs $f.path),$f.archive_entry,[IO.Compression.CompressionLevel]::Optimal)}}finally{$zip.Dispose()}
$zip=[IO.Compression.ZipFile]::OpenRead($archive);$seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
try{
 if($zip.Entries.Count -ne $buildInventory.Count){throw 'ZIP output count drift'}
 $byEntry=@{};foreach($f in $buildInventory){$byEntry[$f.archive_entry]=$f}
 foreach($e in $zip.Entries){
  if(!$seen.Add($e.FullName) -or $e.FullName -match '(^/|\\|(^|/)\.\.(/|$)|:)' -or $e.FullName -match 'lunar-original\.jar$'){throw 'Unsafe or duplicate ZIP entry'}
  $stream=$e.Open();try{$h=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant()}finally{$stream.Dispose()}
  if($h -ne $byEntry[$e.FullName].sha256){throw 'Archived byte mismatch'}
 }
}finally{$zip.Dispose()}
WriteJson (Join-Path $evidence 'archive-receipt.json') @{schema='safe-complete-build-archive-v6';archive=(Rel $archive);sha256=(Hash $archive);bytes=(Get-Item $archive).Length;entry_count=$buildInventory.Count;every_entry_hash_verified=$true;entry_inventory='evidence/build-output-inventory.json';entry_inventory_sha256=(Hash (Join-Path $evidence 'build-output-inventory.json'));original_jar_or_original_selected_implementation_classes_copied=$false;class_entry_count=@($buildInventory|Where-Object {$_.archive_entry.EndsWith('.class')}).Count}

# Check every consumed protected input before the terminal write.
$protected=@(Get-Content (Join-Path $evidence 'protected-before.json') -Raw|ConvertFrom-Json)+@(Get-Content (Join-Path $evidence 'protected-additional-before.json') -Raw|ConvertFrom-Json)
$protectedAfter=@(foreach($p in $protected){$after=Hash $p.path;if($after -ne $p.sha256){throw "Protected input changed $($p.path)"};[ordered]@{path=$p.path;before_sha256=$p.sha256;after_sha256=$after;unchanged=$true}})
if((Hash 'lunar-original.jar') -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' -or (Hash $oracle) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Original/oracle published identities differ'}
WriteJson (Join-Path $scope 'protected-hashes.json') @{schema='protected-before-after-v6';all_unchanged=$true;count=$protectedAfter.Count;files=$protectedAfter;protection_timing='Initial snapshot after required doc/ledger orientation and before source selection/copy/compilation; additional sealed dependencies/JDK/tool inputs pinned before use.'}
WriteJson (Join-Path $evidence 'seal-validation.json') @{schema='resource-render-v6-terminal-validation';status='PASS';measured_invocations=21;target_experiments=2;final_subset_compilations=1;new_ordinary=1;new_adapted=1;complete_source_units=2;class_output_cardinalities_validated=$true;full_reports_validated=$true;frame_only_gate_validated=$true;dependency_view_all_entries_validated=$true;all_build_outputs_archived_and_verified=$true;all_protected_inputs_unchanged=$true;protected_count=$protectedAfter.Count;new_doc=$doc;manifest=$null;no_pending_background_jobs=$true;git_or_delegation_used=$false}

# This is the last write. All subsequent work in this script is read-only.
$owned=@(Get-ChildItem $scope -Recurse -File|Sort-Object FullName|ForEach-Object {[ordered]@{path=(Rel $_.FullName);sha256=(Hash $_.FullName);bytes=$_.Length}})
$owned+=[ordered]@{path=$doc;sha256=(Hash $doc);bytes=(Get-Item (Abs $doc)).Length}
$inventory=Join-Path $scope 'inventory.json'
WriteJson $inventory @{schema='resource-render-v6-terminal-inventory';scope=(Rel $scope);doc=$doc;manifest=$null;files=$owned;file_count=$owned.Count;excludes_only_self=$true}
$readback=Get-Content $inventory -Raw|ConvertFrom-Json
foreach($f in $readback.files){if((Hash $f.path) -ne $f.sha256){throw 'Terminal inventory readback failed'}}
Write-Output ([ordered]@{status='SEALED';new_ordinary=1;new_adapted=1;complete_source_units=2;measured_invocations=21;protected_inputs=$protectedAfter.Count;inventory=(Rel $inventory);inventory_sha256=(Hash $inventory);artifact_count=$owned.Count;archive_sha256=(Hash $archive);doc_sha256=(Hash $doc);protected_hashes_sha256=(Hash (Join-Path $scope 'protected-hashes.json'))}|ConvertTo-Json)
