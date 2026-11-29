. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
$carry=Get-Content (Join-Path $evidence 'carry-receipt.json') -Raw|ConvertFrom-Json -Depth 100
$invocation=Join-Path $evidence 'commands/prune.command.json'
if((Test-Path $invocation) -or (Test-Path (Join-Path $build 'pruned-classes')) -or (Test-Path (Join-Path $build 'pruning.json'))){throw 'The sole pruning invocation has started or finished; no replay permitted.'}
$toolJar=Join-Path $owned 'tools/unchanged-precompiled-tools.jar'
$cp=@($toolJar)+@(Get-ChildItem (Join-Path $owned 'dependencies') -Filter '*.jar' -File|Sort-Object Name|ForEach-Object {$_.FullName})
if((Hash $toolJar) -ne $carry.toolArchive.sha256 -or (Hash $pruner) -ne $carry.pruningSource.sha256 -or (Hash $oracle) -ne $carry.oracleSource.sha256){throw 'Pinned tool identity drift.'}
$arguments=@('-Xmx768m','-cp',($cp -join [IO.Path]::PathSeparator),'PruneDeadFrameLocals','--input',(Join-Path $build 'raw-classes'),'--expect-input',(Join-Path $evidence 'expected-input.tsv'),'--source',$pruner,'--encoding','compact','--output',(Join-Path $build 'pruned-classes'),'--report',(Join-Path $build 'pruning.json'))
SaveJson ([ordered]@{state='about-to-run-sole-uniform-stage-never-replay';executable=(FileRecord $java);arguments=$arguments;classSelection=@($carry.selectedCompleteClosures|ForEach-Object {$_.completeEmittedEntries});targetClassesLoadedOrExecuted=$false;originalArchiveProvided=$false;originalFramesOrCodeProvided=$false}) $invocation
& $java @arguments 2>&1|ForEach-Object {$_.ToString()}|Set-Content -LiteralPath (Join-Path $evidence 'commands/prune.log') -Encoding utf8NoBOM
$pruneExit=$LASTEXITCODE
SaveJson ([ordered]@{exitCode=$pruneExit;pruningInvocationCount=1;compilerInvocationCount=0}) (Join-Path $evidence 'commands/prune.result.json')
if(-not (Test-Path (Join-Path $build 'pruning.json'))){throw 'Pruner produced no report; preserve command/result and do not invoke oracle.'}
Copy-Item -LiteralPath (Join-Path $build 'pruning.json') -Destination (Join-Path $evidence 'pruning.json')
$pruning=Get-Content (Join-Path $evidence 'pruning.json') -Raw|ConvertFrom-Json -Depth 100
$oracleInvocations=0;$oracleExit=$null;$newArchive=$null;$rejectedArchive=$null
if($pruneExit -eq 0 -and $pruning.status -eq 'PRUNED_PENDING_EXTERNAL_STRICT_GATE'){
 $output=Join-Path $build 'pruned-classes'
 $emitted=@(Get-ChildItem $output -Recurse -File|ForEach-Object {[ordered]@{entry=$_.FullName.Substring($output.Length+1).Replace('\','/');sha256=(Hash $_.FullName)}}|Sort-Object {$_.entry})
 $expected=@($carry.selectedCompleteClosures|ForEach-Object {$_.completeEmittedEntries}|Sort-Object)
 if(($emitted.entry -join "`n") -cne ($expected -join "`n") -or $pruning.classes.Count -ne 3 -or -not $pruning.protected_inputs_unchanged){throw 'Whole-stage completeness/preservation guard failed; no strict invocation allowed.'}
 foreach($class in $emitted){$result=@($pruning.classes|Where-Object {$_.entry -eq $class.entry})[0];$old=@($carry.selectedCompleteClosures|Where-Object {$class.entry -in $_.completeEmittedEntries})[0];if(-not $result -or -not $result.idempotent -or -not $result.only_stackmap_attribute_bytes_and_lengths_changed -or $result.output_sha256 -ne $class.sha256 -or $result.input_sha256 -ne $old.authenticCompilerClassSha256){throw 'Candidate-only transformation proof mismatch; no oracle allowed.'}}
 $newArchive=ArchiveClasses $output (Join-Path $evidence 'pruned-three-complete-closures.zip')
 $strictArgs=@('-Xmx768m','-cp',$toolJar,'RecoveredClassVerifier','--original',$original,'--recompiled',$output,'--output',(Join-Path $build 'strict.json'))
 $strictCommand=Join-Path $evidence 'commands/strict.command.json'
 if(Test-Path $strictCommand){throw 'The sole strict invocation already exists.'}
 SaveJson ([ordered]@{state='about-to-run-sole-new-strict-comparison-never-replay';executable=(FileRecord $java);arguments=$strictArgs;wholePruningStagePassed=$true;selectedEntries=$expected;oracleSource=(FileRecord $oracle);inputArchive=$newArchive}) $strictCommand
 & $java @strictArgs 2>&1|ForEach-Object {$_.ToString()}|Set-Content -LiteralPath (Join-Path $evidence 'commands/strict.log') -Encoding utf8NoBOM
 $oracleExit=$LASTEXITCODE;$oracleInvocations=1
 SaveJson ([ordered]@{exitCode=$oracleExit;strictInvocationCount=1;compilerInvocationCount=0}) (Join-Path $evidence 'commands/strict.result.json')
 if(-not (Test-Path (Join-Path $build 'strict.json'))){throw 'Strict comparison emitted no report; preserve invocation without replay.'}
 $strict=Get-Content (Join-Path $build 'strict.json') -Raw|ConvertFrom-Json -Depth 100
 $fullStrictHash=Hash (Join-Path $build 'strict.json')
 $strict.PSObject.Properties.Remove('original_only');SaveJson $strict (Join-Path $evidence 'strict.compact.json')
 if($strict.selected -ne 3 -or (@($strict.results.entry|Sort-Object) -join "`n") -cne ($expected -join "`n")){throw 'Strict selected scope does not equal all three complete source closures.'}
}elseif($pruning.status -eq 'REJECTED'){
 if(Test-Path (Join-Path $build 'pruned-classes')){throw 'Rejected stage unexpectedly published a candidate output; no oracle permitted.'}
 if($pruning.rejected_private_staging -and (Test-Path $pruning.rejected_private_staging)){
  $rejectedArchive=ArchiveClasses $pruning.rejected_private_staging (Join-Path $evidence 'rejected-private-partial-output.zip')
 }
 $emitted=@();$fullStrictHash=$null
}else{throw 'Unexpected pruning exit/report combination; no fallback permitted.'}
SaveJson ([ordered]@{schema='apollo-api-frame-v5-measurement-v1';compilerInvocationCount=0;toolCompilationInvocationCount=0;oldCompilerOrOracleReplayCount=0;pruningInvocationCount=1;pruningExit=$pruneExit;pruningStatus=$pruning.status;newStrictInvocationCount=$oracleInvocations;newStrictExit=$oracleExit;fullNewStrictReportSha256=$fullStrictHash;newClassArchive=$newArchive;newEmittedClasses=$emitted;rejectedPartialOutputArchive=$rejectedArchive;rejectedPartialOutputNeverVerified=$pruning.status -eq 'REJECTED';fallbackOrBypassCount=0;rawOriginalEvidenceUnchanged=$true}) (Join-Path $evidence 'measurement.json')
Write-Output ('pruningInvocations=1 pruningExit='+$pruneExit+' status='+$pruning.status+' newStrictInvocations='+$oracleInvocations+' strictExit='+$oracleExit+' compilationInvocations=0')
if($oracleInvocations){Write-Output ('selected='+$strict.selected+' matched='+$strict.matched+' mismatched='+$strict.mismatched+' unresolved='+$strict.unresolved)}
