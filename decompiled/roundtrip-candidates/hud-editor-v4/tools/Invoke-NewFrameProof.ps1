param()
$ErrorActionPreference='Stop'
$workspace=(Resolve-Path (Join-Path $PSScriptRoot '../../../..')).Path
Set-Location $workspace
$owned=Join-Path $workspace 'decompiled/roundtrip-candidates/hud-editor-v4'
$build=Join-Path $workspace 'fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v4'
$evidence=Join-Path $owned 'evidence'
if ((Test-Path $evidence) -or ((Test-Path $build) -and @(Get-ChildItem $build -Force).Count -gt 0)) { throw 'Existing proof: inspect saved starts/results; never replay.' }
# A restart left only this empty build directory, before any evidence or command.
foreach($directory in @($build,$evidence)){if(-not (Test-Path $directory)){$null=New-Item -ItemType Directory -Path $directory}}
$java='C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe'
$javac='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe'
$original=Join-Path $workspace 'lunar-original.jar'
$tool='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$audit='fabric-mod/tools/deobfuscation/StackMapFrameAudit.java'
$toolSha='432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6'
$oracleSha='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'
$originalSha='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
$deps=@(
 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-9.8.jar',
 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/dependencies/asm-tree-9.8.jar',
 'C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar'
) | ForEach-Object { (Resolve-Path $_).Path }
$depHashes=@('876eab6a83daecad5ca67eb9fcabb063c97b5aeb8cf1fca7a989ecde17522051','14b7880cb7c85eed101e2710432fc3ffb83275532a6a894dc4c4095d49ad59f1','e640732fbcd3c6271925a504f125e38384688f4dfbbf92c8622dfcee0d09edb9')
$safetyPath='decompiled/roundtrip-candidates/frame-liveness/evidence/agent2-cycle3-resume-20261129-181449-bfdcf0ed/synthetic.json'
$H='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
$C="$H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"
$experiments=@(
 @{id='experiment-01-size-anchor';prior='hud-editor-v2';run='fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final';report_sha256='98033c262b4adb11273d36e60d9bfec095461dffae9b6dca59a5efeb830b2d54';selected=@("$H/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class","$H/OOOIOHCCCRHHIIRHHIORRIOIRORICO.class")},
 @{id='experiment-02-component-geometry';prior='hud-editor-v3';run='decompiled/roundtrip-candidates/hud-editor-v3/proof-workspace/fabric-mod/build/trial-05-final';report_sha256='27e4a2cc7314373417c358eb56566d83bf31a8cb9d4162c4d3e3e62274f18b93';selected=@("$C/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class","$C/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class","$H/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class")}
)
function Hash([string]$Path) { (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant() }
function Require([bool]$Condition,[string]$Message) { if(-not $Condition){throw $Message} }
function Json([string]$Path,$Value) { ConvertTo-Json -InputObject $Value -Depth 100 | Set-Content -LiteralPath $Path -Encoding utf8 }
function Relative([string]$Path) { [IO.Path]::GetRelativePath($workspace,[IO.Path]::GetFullPath($Path)).Replace('\','/') }
function HashMap([string[]]$Paths) {
 $map=[ordered]@{}
 foreach($path in ($Paths|Sort-Object -Unique)){$map[(Relative $path)]=Hash $path}
 return $map
}
function Exec([string]$Exe,[string[]]$Arguments,[string]$Directory,[string]$Label,[int[]]$Allowed=@(0)) {
 $start=Join-Path $Directory "$Label.command.json"
 Require (-not (Test-Path $start)) "Command already started: $Label"
 Json $start ([ordered]@{executable=$Exe;executable_sha256=(Hash $Exe);arguments=$Arguments;working_directory=$workspace;started_utc=[DateTime]::UtcNow.ToString('o')})
 & $Exe @Arguments *> (Join-Path $Directory "$Label.log")
 $code=$LASTEXITCODE
 Json (Join-Path $Directory "$Label.exit.json") @{exit=$code;finished_utc=[DateTime]::UtcNow.ToString('o')}
 Require ($Allowed -contains $code) "Unexpected exit $code for $Label; inspect saved log."
 return $code
}
function Package([string]$Directory,[string]$Jar) {
 $stream=[IO.File]::Open($Jar,[IO.FileMode]::CreateNew)
 $zip=[IO.Compression.ZipArchive]::new($stream,[IO.Compression.ZipArchiveMode]::Create,$false)
 try {
  foreach($file in (Get-ChildItem $Directory -Recurse -File|Sort-Object FullName)) {
   Require ($file.Extension -eq '.class') 'Nonclass packaging input'
   $entry=$zip.CreateEntry([IO.Path]::GetRelativePath($Directory,$file.FullName).Replace('\','/'),[IO.Compression.CompressionLevel]::Optimal)
   $entry.LastWriteTime=[DateTimeOffset]::new(2000,1,1,0,0,0,[TimeSpan]::Zero)
   $o=$entry.Open();$i=[IO.File]::OpenRead($file.FullName)
   try{$i.CopyTo($o)}finally{$i.Dispose();$o.Dispose()}
  }
 }finally{$zip.Dispose();$stream.Dispose()}
}
function Strict([string]$Jar,[string]$Classes,[string]$Directory,[string]$Label,[string[]]$Entries) {
 $report=Join-Path $Directory "$Label.json"
 $code=Exec $java @('-Xmx768m','-cp',(Join-Path $build 'oracle-classes'),'RecoveredClassVerifier','--original',$Jar,'--recompiled',$Classes,'--output',$report) $Directory $Label @(0,1)
 $v=Get-Content $report -Raw|ConvertFrom-Json
 Require ($v.selected -eq $Entries.Count -and $v.unresolved -eq 0 -and $v.original_missing -eq 0 -and $v.errors.Count -eq 0) "Strict selected/unresolved/missing/error gate failed: $Label"
 Require (@(Compare-Object ($Entries|Sort-Object) (@($v.results.entry)|Sort-Object)).Count -eq 0) "Strict entry set differs: $Label"
 return [pscustomobject]@{exit=$code;value=$v;report=(Relative $report)}
}
function Audit([string]$Jar,[string]$Classes,[string]$Directory,[string]$Label) {
 $report=Join-Path $Directory "$Label.json"
 $null=Exec $java @('-Xmx768m','-cp',(Join-Path $build 'oracle-classes'),'StackMapFrameAudit','--original',$Jar,'--recompiled',$Classes,'--output',$report) $Directory $Label
 $v=Get-Content $report -Raw|ConvertFrom-Json
 Require ($v.summary.unavailable_or_unaligned_units -eq 0 -and $v.summary.stack_different_frame_pairs -eq 0 -and $v.summary.missing_frame_positions -eq 0) "Frame stack/position audit failed: $Label"
 return $v.summary
}
$summary=[ordered]@{
 schema='hud-editor-v4-frame-proof-v1';status='IN_PROGRESS';original_jar_sha256=$originalSha;unchanged_oracle_sha256=$oracleSha;unchanged_pruner_sha256=$toolSha;
 policy='uniform-compact-v1';policy_count=1;candidate_source_compilations=0;previous_strict_runs_repeated=0;synthetic_name_restorations=0;ordinary_new_matches=0;
 original_code_or_frames_used_to_construct_output=$false;original_bytes_copied=$false;client_loading_or_execution=$false;git_network_gradle_subagents=$false;ordinary_manifest_created=$false;
 source_changes=@();experiments=@();new_adapted_matches=0;optional_layout_helper_attempted=$false;
 scope='Five saved frame-only mismatches; all ten upstream emitted entries accounted separately.';
 tool_incidents=@(@{phase='read-only preflight';issue='PowerShell pipeline after foreach statement parse error';exit=1;mutations=$false;resolution='Corrected read-only command; no compile, transform or strict run started.'},@{phase='authoring before execution';issue='Server interrupted patch';mutations=$false;resolution='Both owned and build directories confirmed absent after restart, then runner authored.'})
}
$protected=@();$before=$null;$finalExit=2
try {
 Require ((Hash $original) -eq $originalSha) 'Original SHA mismatch'
 Require ((Hash $tool) -eq $toolSha) 'Proven frame tool changed'
 Require ((Hash $oracle) -eq $oracleSha) 'Strict verifier changed'
 Require ((Hash $audit) -eq '4527531b63017f3f4e44c415d24bedcaf92b239df5f0c18efe99423a1c36aaf3') 'Frame auditor changed'
 for($i=0;$i -lt $deps.Count;$i++){Require ((Hash $deps[$i]) -eq $depHashes[$i]) "ASM changed: $($deps[$i])"}
 $safety=Get-Content $safetyPath -Raw|ConvertFrom-Json
 Require ($safety.status -eq 'SELF_TEST_PASSED' -and $safety.passed -eq 39 -and $safety.source_sha256 -eq $toolSha) 'Missing prior exact-tool 39-case proof'
 $summary.carried_forward_safety=@{path=$safetyPath;sha256=(Hash $safetyPath);passed=39;reexecuted=$false;historical_java_version=$safety.java_version;source_sha256=$toolSha}
 Copy-Item $safetyPath (Join-Path $evidence 'carried-forward-synthetic.json')
 $protected=@($original,$tool,$oracle,$audit,$java,$javac,(Join-Path (Split-Path $javac) 'java.exe'),$safetyPath,$PSCommandPath)+$deps
 foreach($prior in @('hud-editor-v2','hud-editor-v3')) {
  $protected+=@(Get-ChildItem "decompiled/roundtrip-candidates/$prior" -Recurse -File|ForEach-Object FullName)
  $protected+="fabric-mod/tools/deobfuscation/roundtrip-batches/$prior.json","fabric-mod/docs/deobfuscation/roundtrip/$prior.md"
 }
 $protected+='fabric-mod/docs/deobfuscation/roundtrip/THIRD-CYCLE.md'
 foreach($x in $experiments){$protected+=@(Get-ChildItem $x.run -Recurse -File|ForEach-Object FullName)}
 $before=HashMap $protected
 Json (Join-Path $evidence 'protected-before.json') $before
 $toolsSnapshot=Join-Path $evidence 'tool-sources'
 $null=New-Item -ItemType Directory -Path $toolsSnapshot
 foreach($path in @($tool,$oracle,$audit)){Copy-Item $path $toolsSnapshot}
 $provenance=@()
 foreach($x in $experiments) {
  $reportPath=Join-Path $x.run 'class-equivalence.json'
  Require ((Hash $reportPath) -eq $x.report_sha256) 'Upstream strict-report SHA mismatch'
  $prior=Get-Content $reportPath -Raw|ConvertFrom-Json
  $compilePath=Join-Path $x.run 'report.json'
  $compile=Get-Content $compilePath -Raw|ConvertFrom-Json
  Require ($compile.compile_exit -eq 0 -and $compile.selected -eq 5) 'Saved successful five-source compile not found'
  foreach($input in $compile.inputs){Require ((Hash $input.path) -eq $input.sha256) "Saved compiler input changed: $($input.path)"}
  $classRoot=Join-Path $x.run 'classes'
  $saved=@(Get-ChildItem $classRoot -Recurse -Filter '*.class' -File)
  $entries=@($saved|ForEach-Object{[IO.Path]::GetRelativePath($classRoot,$_.FullName).Replace('\','/')})
  Require ($saved.Count -eq 5 -and $prior.results.Count -eq 5) 'Saved generated/result count differs'
  Require (@(Compare-Object ($entries|Sort-Object) (@($prior.results.entry)|Sort-Object)).Count -eq 0) 'Upstream generated/result entry set differs'
  $count=0
  foreach($r in $prior.results) {
   $savedPath=Join-Path $classRoot $r.entry
   Require ((Hash $savedPath) -eq $r.recompiled_sha256) "Saved class SHA mismatch: $($r.entry)"
   $selected=$x.selected -contains $r.entry
   if($selected){
    $count++
    Require ($r.status -eq 'MISMATCH' -and $r.differences.Count -gt 0) 'Selected class was not historical mismatch'
    foreach($d in $r.differences){Require ($d.fact -match '/StackMapTable$') 'Historical non-frame difference'}
   }
   $disposition=if($selected){'SELECTED_NEW_FRAME_TRANSFORM'}elseif($r.status -eq 'MATCH'){'PRIOR_MATCH_NOT_RECOUNTED_OR_RERUN'}else{'PRIOR_UNRESOLVED_NOT_SELECTED_NOT_PROMOTED'}
   $provenance+=@{prior_batch=$x.prior;experiment=$x.id;entry=$r.entry;saved_class=(Relative $savedPath);saved_sha256=$r.recompiled_sha256;original_sha256=$r.original_sha256;historical_status=$r.status;historical_reason=$r.reason;historical_differences=$r.differences;selected=$selected;disposition=$disposition;prior_report=(Relative $reportPath);prior_report_sha256=$x.report_sha256;compiler_report=(Relative $compilePath);compiler_report_sha256=(Hash $compilePath)}
  }
  Require ($count -eq $x.selected.Count) 'Selected entry missing'
  foreach($entry in $x.selected){
   $sourceEntry=$entry -replace '\.class$','.java'
   $sourcePath="decompiled/roundtrip-candidates/$($x.prior)/sources/$sourceEntry"
   $target=Join-Path $evidence "source-snapshots/$($x.prior)/$sourceEntry"
   $null=New-Item -ItemType Directory -Path (Split-Path $target) -Force
   Copy-Item $sourcePath $target
   Require ((Hash $target) -eq (Hash $sourcePath)) 'Source-snapshot mismatch'
  }
  Copy-Item $compilePath (Join-Path $evidence "$($x.prior)-saved-compiler-report.json")
  Copy-Item $reportPath (Join-Path $evidence "$($x.prior)-saved-strict-report.json")
 }
 Json (Join-Path $evidence 'saved-class-provenance.json') $provenance
 Json (Join-Path $evidence 'source-changes.json') @{candidate_source_compilations=0;source_changes=@();selected_source_snapshots='Exact five previously compiled sources; saved compiler input SHAs verified.';ordinary_manifest_created=$false;layout_attempted=$false}
 $toolClasses=Join-Path $build 'tool-classes'
 $oracleClasses=Join-Path $build 'oracle-classes'
 $null=New-Item -ItemType Directory -Path $toolClasses,$oracleClasses
 $cp=$deps -join [IO.Path]::PathSeparator
 $null=Exec $java @('-version') $build 'java21-version'
 $null=Exec $javac @('-version') $build 'javac17-version'
 $null=Exec $javac @('--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-cp',$cp,'-d',$toolClasses,(Join-Path $toolsSnapshot 'PruneDeadFrameLocals.java')) $build 'tool-compile'
 $null=Exec $javac @('--release','17','-proc:none','-implicit:none','-encoding','UTF-8','-d',$oracleClasses,(Join-Path $toolsSnapshot 'RecoveredClassVerifier.java'),(Join-Path $toolsSnapshot 'StackMapFrameAudit.java')) $build 'oracle-compile'
 $runtime=$toolClasses+[IO.Path]::PathSeparator+$cp
 foreach($x in $experiments) {
  $directory=Join-Path $build $x.id
  $null=New-Item -ItemType Directory -Path $directory
  Json (Join-Path $directory 'experiment-start.json') @{experiment=$x.id;selected=$x.selected;upstream_compiler_rerun=$false;old_strict_rerun=$false;max_new_transform_invocations=1;policy='uniform-compact-v1';started_utc=[DateTime]::UtcNow.ToString('o')}
  $raw=Join-Path $directory 'raw';$pruned=Join-Path $directory 'pruned'
  $null=New-Item -ItemType Directory -Path $raw
  foreach($entry in $x.selected){
   $inputPath=Join-Path (Join-Path $x.run 'classes') $entry
   $target=Join-Path $raw $entry
   $null=New-Item -ItemType Directory -Path (Split-Path $target) -Force
   Copy-Item $inputPath $target
   Require ((Hash $inputPath) -eq (Hash $target)) 'Raw saved-byte staging mismatch'
  }
  $snapshot=Join-Path $directory 'candidate-input.tsv'
  $null=Exec $java @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--snapshot','--input',$raw,'--report',$snapshot) $directory 'snapshot'
  $null=Exec $java @('-Xmx768m','-cp',$runtime,'PruneDeadFrameLocals','--input',$raw,'--expect-input',$snapshot,'--source',(Join-Path $toolsSnapshot 'PruneDeadFrameLocals.java'),'--encoding','compact','--output',$pruned,'--report',(Join-Path $directory 'pruning.json')) $directory 'transform'
  $pruning=Get-Content (Join-Path $directory 'pruning.json') -Raw|ConvertFrom-Json
  Require ($pruning.classes.Count -eq $x.selected.Count) 'Transformer result count differs'
  foreach($cl in $pruning.classes){
   Require ($cl.idempotent -and $cl.only_stackmap_attribute_bytes_and_lengths_changed) 'Internal byte/idempotence gate failed'
   Require ((Hash (Join-Path $raw $cl.entry)) -eq $cl.input_sha256 -and (Hash (Join-Path $pruned $cl.entry)) -eq $cl.output_sha256) 'Transform input/output SHA mismatch'
  }
  $rawJar=Join-Path $directory 'candidate-raw.jar'
  Package $raw $rawJar
  $preservation=Strict $rawJar $pruned $directory 'raw-to-pruned' $x.selected
  foreach($r in $preservation.value.results){
   Require ($r.status -in @('MATCH','MISMATCH')) 'Invalid preservation status'
   foreach($d in $r.differences){Require ($d.fact -match '/StackMapTable$') 'NONFRAME preservation difference'}
  }
  $preservationAudit=Audit $rawJar $pruned $directory 'raw-to-pruned-frame-audit'
  # Output and its fixed candidate-only policy exist before this new original comparison.
  $strict=Strict $original $pruned $directory 'original-to-pruned' $x.selected
  $originalAudit=Audit $original $pruned $directory 'original-to-pruned-frame-audit'
  $resultSummary=[ordered]@{
   experiment=$x.id;status=if($strict.exit -eq 0 -and $strict.value.selected_scope_matches){'POSTBUILD_ADAPTED_PIPELINE_MATCH'}else{'FIDELITY_FAILED'};
   transform_invocations=1;candidate_compilations=0;policy='uniform-compact-v1';selected=$strict.value.selected;matched=$strict.value.matched;mismatched=$strict.value.mismatched;unresolved=$strict.value.unresolved;original_missing=$strict.value.original_missing;
   strict_exit=$strict.exit;strict_report=$strict.report;raw_to_pruned_exit=$preservation.exit;raw_to_pruned_only_stackmap=$true;
   raw_to_pruned_frame_audit=$preservationAudit;original_to_pruned_frame_audit=$originalAudit;
   changed_frames=($pruning.classes|Measure-Object changed_frames -Sum).Sum;pruned_slots=($pruning.classes|Measure-Object pruned_slots -Sum).Sum;
   classes=@($pruning.classes|Select-Object entry,input_sha256,output_sha256,non_stackmap_bytes_sha256,changed_frames,pruned_slots,idempotent,only_stackmap_attribute_bytes_and_lengths_changed);
   all_selected_results=$strict.value.results;residual_strict_facts=@($strict.value.results|Where-Object status -ne 'MATCH'|Select-Object entry,status,reason,differences)
  }
  $summary.experiments+=$resultSummary
  $summary.new_adapted_matches+=$strict.value.matched
  Json (Join-Path $directory 'result.json') $resultSummary
  $durableExperiment=Join-Path $evidence $x.id
  $null=New-Item -ItemType Directory -Path $durableExperiment
  Get-ChildItem $directory -File|Copy-Item -Destination $durableExperiment
  # These are derived candidate bytes, never original classes.
  Copy-Item $raw (Join-Path $durableExperiment 'raw') -Recurse
  Copy-Item $pruned (Join-Path $durableExperiment 'pruned') -Recurse
 }
 $summary.new_experiments=$summary.experiments.Count
 $summary.all_upstream_emitted_classes_accounted=$provenance.Count
 $summary.upstream_prior_matches_not_recounted=@($provenance|Where-Object disposition -eq 'PRIOR_MATCH_NOT_RECOUNTED_OR_RERUN').Count
 $summary.upstream_unresolved_not_promoted=@($provenance|Where-Object disposition -eq 'PRIOR_UNRESOLVED_NOT_SELECTED_NOT_PROMOTED').Count
 $summary.status=if(@($summary.experiments|Where-Object status -ne 'POSTBUILD_ADAPTED_PIPELINE_MATCH').Count -eq 0){'SELECTED_POSTBUILD_ADAPTED_PIPELINE_MATCH'}else{'FIDELITY_FAILED'}
 $finalExit=if($summary.status -eq 'FIDELITY_FAILED'){1}else{0}
} catch {
 $summary.status='TOOL_OR_PRESERVATION_ERROR';$summary.error=$_.Exception.Message;$summary.error_position=$_.InvocationInfo.PositionMessage
 Write-Host $summary.error
} finally {
 if($protected.Count -gt 0 -and $null -ne $before){
  try {
   $after=HashMap $protected
   Json (Join-Path $evidence 'protected-after.json') $after
   $changes=@(foreach($path in $before.Keys){if(-not $after.Contains($path) -or $before[$path] -ne $after[$path]){@{path=$path;before=$before[$path];after=$after[$path]}}})
   Json (Join-Path $evidence 'protected-check.json') @{checked=$before.Count;unchanged=($changes.Count -eq 0);changes=$changes}
   $summary.protected_inputs_unchanged=$changes.Count -eq 0
   $summary.protected_files_checked=$before.Count
   if($changes.Count -gt 0){$summary.status='PROTECTED_INPUT_CHANGED';$finalExit=2}
  }catch{$summary.status='PROTECTION_CHECK_ERROR';$summary.protection_error=$_.Exception.Message;$finalExit=2}
 }
 Json (Join-Path $build 'summary.json') $summary
 Json (Join-Path $evidence 'summary.json') $summary
 Get-ChildItem $build -File|Where-Object Name -ne 'summary.json'|Copy-Item -Destination $evidence
 $buildInventory=@(Get-ChildItem $build -Recurse -File|Sort-Object FullName|ForEach-Object{@{path=(Relative $_.FullName);length=$_.Length;sha256=(Hash $_.FullName)}})
 Json (Join-Path $evidence 'build-artifact-inventory.json') $buildInventory
 Write-Host "$($summary.status); new adapted matches: $($summary.new_adapted_matches); experiments: $($summary.experiments.Count); protected: $($summary.protected_inputs_unchanged)"
}
exit $finalExit
