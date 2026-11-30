. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path (Join-Path $scope 'RESULT.json')){throw 'Finalization already performed'}
$selection=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$original=[IO.Compression.ZipFile]::OpenRead($jar)
try{
 $closures=@();$originalNames=@($original.Entries.FullName)
 foreach($u in $selection.selected){
  $actual=@($originalNames|Where-Object {$_ -eq "$($u.owner).class" -or ($_.StartsWith($u.owner+'$',[StringComparison]::Ordinal) -and $_.EndsWith('.class'))}|Sort-Object)
  if(($actual -join "`n") -ne (@($u.expectedEntries|Sort-Object) -join "`n")){throw 'Incomplete source closure'}
  if(@($actual|Where-Object {$_ -in $selection.baselineEntries -or $_ -in $selection.historicalHolders}).Count){throw 'Frozen overlap'}
  $closures+=@{owner=$u.owner;expectedEntries=$actual;completeOriginalNestedClosure=$true;sourceSha256=Hash (Join-Path $root $u.candidate);sourceBytesEqualDonor=(Hash (Join-Path $root $u.candidate)) -eq $u.sourceSha256;accepted=$false}
 }
 $strict=@()
 foreach($stage in @('01-raw','02-raw','03-raw','03-types','03-frames','04-raw')){
  $path=Join-Path $evidence "$stage-strict-full.json";$r=Get-Content $path -Raw|ConvertFrom-Json
  $archive=Join-Path $evidence "$stage-classes.zip";$z=[IO.Compression.ZipFile]::OpenRead($archive)
  try{
   if($z.Entries.Count -ne $r.selected -or $r.results.Count -ne $r.selected){throw 'Full emitted scope/report mismatch'}
   foreach($result in $r.results){
    $ent=$z.GetEntry($result.entry);if($null -eq $ent){throw 'Report output absent'};$s=$ent.Open();try{$hash=(Get-FileHash -InputStream $s -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$s.Dispose()}
    if($hash -ne $result.recompiled_sha256){throw 'Report candidate hash'}
    $oe=$original.GetEntry($result.entry);$s=$oe.Open();try{$hash=(Get-FileHash -InputStream $s -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$s.Dispose()}
    if($hash -ne $result.original_sha256){throw 'Report original hash'}
   }
  }finally{$z.Dispose()}
  $res=Get-Content (Join-Path $evidence "$stage-strict-result.json") -Raw|ConvertFrom-Json
  $strict+=@{stage=$stage;report=Rel $path;reportSha256=Hash $path;archive=Rel $archive;archiveSha256=Hash $archive;exitCode=$res.exitCode;selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;unresolved=$r.unresolved;errors=$r.errors;selectedScopeMatches=$r.selected_scope_matches;allOriginalOnlyEntriesRetained=$r.original_only.Count -eq $r.original_only_count}
 }
}finally{$original.Dispose()}
Save (Join-Path $evidence 'closure-and-strict-audit.json') @{closures=$closures;strict=$strict;allSelectedOriginalClosuresComplete=$true;all57TargetsDeduplicatedBeforeTrials=$true;baselineUnion=449;historicalHolderCount=92;acceptedEntries=@()}
$bindings=@()
foreach($stage in @('01','02','03','04')){
 $inp=Get-Content (Join-Path $evidence "$stage-inputs.json") -Raw|ConvertFrom-Json
 $comp=Get-Content (Join-Path $evidence "$stage-compilation.json") -Raw|ConvertFrom-Json
 $cmd=Get-Content (Join-Path $evidence "$stage-compile-command.json") -Raw|ConvertFrom-Json
 if(($cmd.arguments -join "`n") -ne ($inp.actualArgv -join "`n")){throw 'Compiler argv binding'}
 $snap=[IO.Compression.ZipFile]::OpenRead((Join-Path $evidence "$stage-compiler-inputs.zip"))
 try{foreach($source in $inp.sources){$prefix=if($stage -eq '01'){'compiler-input/'}else{'compiler-input-v2/'};$rel=$source.path.Substring($source.path.IndexOf($prefix)+$prefix.Length);$s=$snap.GetEntry($rel).Open();try{$h=(Get-FileHash -InputStream $s -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$s.Dispose()};if($h -ne $source.sha256){throw 'Compiler input snapshot binding'}}}finally{$snap.Dispose()}
 $bindings+=@{stage=$stage;sourceUnitCount=$inp.sourceUnits.Count;expectedClassCount=$inp.expectedEntries.Count;numericCompilerExit=$comp.exitCode;emittedClassCount=$comp.emittedClassCount;allActualCompilerInputsBound=$true;inputReceiptSha256=Hash (Join-Path $evidence "$stage-inputs.json");actualCommandSha256=Hash (Join-Path $evidence "$stage-compile-command.json")}
}
Save (Join-Path $evidence 'compiler-bindings.json') $bindings
$frames=Get-Content (Join-Path $evidence '03-frame-report.json') -Raw|ConvertFrom-Json
$raw=@((Get-Content (Join-Path $evidence '03-raw-classes.zip.entries.json') -Raw|ConvertFrom-Json).entries)
$typed=@((Get-Content (Join-Path $evidence '03-types-classes.zip.entries.json') -Raw|ConvertFrom-Json).entries)
$last=@((Get-Content (Join-Path $evidence '03-frames-classes.zip.entries.json') -Raw|ConvertFrom-Json).entries)
$typeRows=@(Get-Content (Join-Path $evidence '03-types/audit.jsonl')|ForEach-Object {$_|ConvertFrom-Json})
$stages=@()
foreach($r in $raw){$t=@($typed|Where-Object entry -eq $r.entry);$f=@($last|Where-Object entry -eq $r.entry);$tr=@($typeRows|Where-Object inputEntry -eq $r.entry);$fr=@($frames.classes|Where-Object entry -eq $r.entry)
 if($t.Count -ne 1 -or $f.Count -ne 1 -or $tr.Count -ne 1 -or $fr.Count -ne 1){throw 'Native stage row missing'}
 if($tr[0].inputSha256 -ne $r.sha256 -or $tr[0].outputSha256 -ne $t[0].sha256 -or $fr[0].input_sha256 -ne $t[0].sha256 -or $fr[0].output_sha256 -ne $f[0].sha256){throw 'Native stage SHA binding'}
 if(-not $fr[0].only_stackmap_attribute_bytes_and_lengths_changed){throw 'Frame preservation not proven'}
 $stages+=@{entry=$r.entry;rawSha256=$r.sha256;typeSha256=$t[0].sha256;frameSha256=$f[0].sha256;typeStageNoop=$r.sha256 -eq $t[0].sha256;frameStageNoop=$t[0].sha256 -eq $f[0].sha256;changedFrames=$fr[0].changed_frames;prunedSlots=$fr[0].pruned_slots;nonStackMapPreserved=$true;accepted=$false}
}
Save (Join-Path $evidence 'all-class-stages.json') @{classes=$stages;allNoopsIncluded=$true;typeChanged=@($stages|Where-Object {-not $_.typeStageNoop}).Count;frameChanged=@($stages|Where-Object {-not $_.frameStageNoop}).Count;frameNoops=@($stages|Where-Object frameStageNoop).Count;changedFrames=($stages|Measure-Object changedFrames -Sum).Sum;prunedSlots=($stages|Measure-Object prunedSlots -Sum).Sum}
Archive $build (Join-Path $evidence 'ignored-build-final.zip')
Save (Join-Path $evidence 'ignored-build-inventory.json') @{classification='Ephemeral build rows, not durable inventory targets; each preserved exactly in ignored-build-final.zip';durableArchive=Rel (Join-Path $evidence 'ignored-build-final.zip');durableArchiveSha256=Hash (Join-Path $evidence 'ignored-build-final.zip');rows=@(Get-ChildItem -LiteralPath $build -Recurse -File|ForEach-Object {@{path=Rel $_.FullName;sha256=Hash $_.FullName;archiveEntry=[IO.Path]::GetRelativePath($build,$_.FullName).Replace('\','/')}})}
$archives=@()
foreach($a in @(Get-ChildItem -LiteralPath $evidence -Recurse -File -Filter '*.zip'|Sort-Object FullName)){
 $zip=[IO.Compression.ZipFile]::OpenRead($a.FullName);$entries=@();$seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal);$duplicates=@()
 try{foreach($e in $zip.Entries){if(-not $seen.Add($e.FullName)){$duplicates+=$e.FullName};$s=$e.Open();try{$h=(Get-FileHash -InputStream $s -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$s.Dispose()};$entries+=@{entry=$e.FullName;sha256=$h;bytes=$e.Length}}}finally{$zip.Dispose()}
 $intentional=$a.FullName -eq (Join-Path $evidence 'controls/duplicate.zip');if($duplicates.Count -and -not $intentional){throw 'Unexpected archive duplicate'}
 $archives+=@{path=Rel $a.FullName;sha256=Hash $a.FullName;completeReadback=$true;entries=$entries;intentionalNegativeControl=$intentional;duplicateNames=$duplicates}
}
Save (Join-Path $evidence 'archives.json') $archives
$invocations=@()
foreach($c in @(Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json'|Sort-Object Name)){
 $stem=$c.Name.Substring(0,$c.Name.Length-13);$res=Join-Path $evidence ($stem+'-result.json');if(-not(Test-Path $res)){if($stem -eq 'workflow-finalize'){continue};throw "Incomplete child invocation $stem"}
 $command=Get-Content $c.FullName -Raw|ConvertFrom-Json;$result=Get-Content $res -Raw|ConvertFrom-Json
 if($result.stdoutSha256 -ne (Hash (Join-Path $evidence ($stem+'-stdout.log'))) -or $result.stderrSha256 -ne (Hash (Join-Path $evidence ($stem+'-stderr.log')))){throw 'Invocation stream hash'}
 $invocations+=@{name=$stem;command=Rel $c.FullName;commandSha256=Hash $c.FullName;result=Rel $res;resultSha256=Hash $res;exitCode=$result.exitCode;executable=$command.executable;arguments=$command.arguments}
}
# The enclosing workflow result is written only after this helper exits; index it during sealing.
Save (Join-Path $evidence 'invocations-before-finalization-exit.json') $invocations
Save (Join-Path $scope 'RESULT.json') @{schema='events-payload-v8-bounded-failure-v1';taskDate='2026-11-30';baselineHeadSupplied='f6236bd3d781cfab851946397d3eccfc41320677';baselineHeadReadFromGit=$false;newOrdinaryClassCount=0;newAdaptedClassCount=0;newAcceptedSourceUnitCount=0;acceptedEntries=@();attemptedDistinctSourceUnits=43;attemptedDistinctOriginalClasses=57;successfulCompilerScopeSourceUnits=41;successfulCompilerScopeClasses=55;acceptedCompleteUnits=0;acceptedMixedUnits=0;acceptedPartialUnits=0;materialTargetCompilerHypotheses=3;optionalRegisteredSubsetCompilerInvocations=1;actualTargetCompilerInvocations=4;compilerScopes=$bindings;strictScopes=$strict;candidateStages='evidence/all-class-stages.json';lastSuccessfulCompilation='03';lastWholeCompiledStrictResult='49 MATCH / 6 MISMATCH / 0 UNRESOLVED; selected scope FAIL';optionalSubsetSourceUnits=35;optionalSubsetClasses=37;optionalSubsetCompilerExit=1;optionalSubsetEmittedClasses=0;acceptanceDecision='No scope satisfies both whole compilation and its complete registered selected strict gate. No individual observation promoted. Optional subset failed on a genuine inheritance dependency into an excluded family. Compiler budget exhausted.';backgroundMutationsRemain=$false;targetLoadingOrExecution=$false;gitCommandsRun=$false;delegation=$false;downloads=$false;sourceIdentityProven=$false;runtimeDispatchProven=$false;fullClientProven=$false}
Write-Host "Finalization audits complete: archives=$($archives.Count), target invocations=4, accepted=0 ordinary/0 adapted/0 units"
