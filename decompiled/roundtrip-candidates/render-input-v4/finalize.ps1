$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
$seal=Join-Path $scope 'final-artifact-inventory.json'
if(Test-Path -LiteralPath $seal){throw 'Already sealed: no writes or repeated measurements permitted'}
Protect
$doc=Join-Path $workspace 'fabric-mod/docs/deobfuscation/roundtrip/render-input-v4.md'
if(-not (Test-Path -LiteralPath $doc)){throw 'Complete the owned document before sealing'}
$prepared=Get-Content -LiteralPath (Join-Path $evidence 'prepared.json') -Raw | ConvertFrom-Json
$third=Get-Content -LiteralPath (Join-Path $evidence 'experiment-03-compile-status.json') -Raw | ConvertFrom-Json
if($prepared.selected.Count -gt 8 -or $prepared.selected.Count -ne 4 -or $third.selectedSources.Count -ne 4 -or $third.compileExit -ne 0){throw 'Selected-source/compiler limit or status drift'}
$first=Get-Content -LiteralPath (Join-Path $evidence 'plain-report.json') -Raw | ConvertFrom-Json
$second=Get-Content -LiteralPath (Join-Path $evidence 'adapted-compile-status.json') -Raw | ConvertFrom-Json
if($first.status -ne 'COMPILE_FAILED' -or $second.compileExit -ne 1){throw 'Unexpected saved unsuccessful trial status'}
$stricts=@{}
foreach($stage in @('raw','restored','named')){
 $strict=Get-Content -LiteralPath (Join-Path $evidence "experiment-03-$stage-strict.json") -Raw | ConvertFrom-Json
 if($strict.selected -ne 4 -or $strict.unresolved -ne 0 -or $strict.original_missing -ne 0){throw "Incomplete/unsupported strict result $stage"}
 $stricts[$stage]=@{selected=$strict.selected;matched=$strict.matched;mismatched=$strict.mismatched;unresolved=$strict.unresolved;originalMissing=$strict.original_missing;selectedScopeMatches=$strict.selected_scope_matches}
 if((Hash $strict.fullReport.path) -ne $strict.fullReport.sha256){throw "Full strict report drift $stage"}
 $fullCopy=Join-Path $evidence "experiment-03-$stage-strict-full.json"
 if(Test-Path -LiteralPath $fullCopy){if((Hash $fullCopy) -ne $strict.fullReport.sha256){throw 'Copied full report differs'}}else{[IO.File]::Copy((Abs $strict.fullReport.path),$fullCopy,$false)}
 $stricts[$stage].durableFullReport=Record $fullCopy
}
$prunedOutput=Join-Path $build 'experiment-03/pruned-classes'
if(Test-Path -LiteralPath $prunedOutput){throw 'Rejected frame pass must publish no generated output'}
$pruneReceipt=Get-Content -LiteralPath (Join-Path $evidence 'experiment-03-prune-dead-frame-locals-result.json') -Raw | ConvertFrom-Json
if($pruneReceipt.exitCode -ne 2){throw 'Unexpected frame-pass result'}
$pruneDetails=Get-Content -LiteralPath (Join-Path $build 'experiment-03/frame-prune-report.json') -Raw | ConvertFrom-Json
if($pruneDetails.status -ne 'REJECTED' -or -not $pruneDetails.error.Contains('required candidate CONSTANT_Class metadata absent')){throw 'Unexpected rejected-frame diagnostic'}
$methodAudit=Get-Content -LiteralPath (Join-Path $evidence 'method-restoration-audit.json') -Raw | ConvertFrom-Json
$methodProvenance=Get-Content -LiteralPath (Join-Path $evidence 'method-name-provenance.json') -Raw | ConvertFrom-Json
if($methodAudit.mappingCount -ne 6 -or $methodAudit.selected -ne 4 -or -not $methodAudit.allEmittedClassesRetained -or $methodAudit.originalReadByTransformer -or $methodAudit.codeFrameFlagsGrafted -or $methodAudit.computeFramesOrMaxs){throw 'Method-restoration provenance drift'}
if($methodProvenance.mappingSha256 -ne (Hash (Join-Path $scope 'synthetic-method-names.tsv')) -or $methodAudit.mappingSha256 -ne $methodProvenance.mappingSha256 -or $methodProvenance.originalJarSha256 -ne (Hash 'lunar-original.jar')){throw 'Method mapping pin drift'}
if(@($methodAudit.classes | Where-Object {-not $_.candidateInverseSerializationEqual}).Count -ne 0){throw 'Candidate method-name inverse identity failed'}
foreach($pair in @(@((Join-Path $build 'experiment-03/frame-prune-report.json'),(Join-Path $evidence 'frame-prune-rejection-report.json')),@((Join-Path $build 'experiment-03/named-input.tsv'),(Join-Path $evidence 'frame-input.tsv')))){
 if(Test-Path -LiteralPath $pair[1]){if((Hash $pair[0]) -ne (Hash $pair[1])){throw 'Rejected frame evidence differs'}}else{[IO.File]::Copy($pair[0],$pair[1],$false)}
}
$viewDir=Join-Path $build 'namespace-view'
$view=Get-Content -LiteralPath (Join-Path $viewDir 'summary.json') -Raw | ConvertFrom-Json
if(-not $view.allForwardInverseCanonicalIdentity -or $view.singleBitFlagChanges -ne 0 -or $view.classEntries -ne 17432){throw 'Namespace inverse identity/scope drift'}
foreach($pair in @(@((Join-Path $viewDir 'summary.json'),(Join-Path $evidence 'namespace-view-summary.json')),@((Join-Path $build 'experiment-03/restored/summary.json'),(Join-Path $evidence 'inverse-type-summary.json')),@((Join-Path $build 'experiment-03/restored/audit.jsonl'),(Join-Path $evidence 'inverse-type-audit.jsonl')))){
 if(Test-Path -LiteralPath $pair[1]){if((Hash $pair[0]) -ne (Hash $pair[1])){throw 'Copied view evidence differs'}}else{[IO.File]::Copy($pair[0],$pair[1],$false)}
}
$aliases=@((Get-Content -LiteralPath (Join-Path $scope 'namespace.json') -Raw | ConvertFrom-Json).aliases.original)
$selectedAudit=@()
foreach($line in [IO.File]::ReadLines((Join-Path $viewDir 'audit.jsonl'))){
 $r=$line | ConvertFrom-Json
 $entry=$r.inputEntry
 if($entry -and $entry.EndsWith('.class') -and $entry.Substring(0,$entry.Length-6) -in $aliases){$selectedAudit+=,$r}
}
if($selectedAudit.Count -ne $aliases.Count -or @($selectedAudit | Where-Object {-not $_.forwardInverseCanonicalIdentity}).Count -ne 0){throw 'Every selected namespace alias needs its inverse-identity audit'}
SaveJson (Join-Path $evidence 'namespace-selected-entry-audit.json') $selectedAudit
$durableGenerated=@()
foreach($kind in @('raw','restored','named')){
 $input=switch($kind){'raw'{Join-Path $build 'experiment-03/classes'}'restored'{Join-Path $build 'experiment-03/restored/classes'}'named'{Join-Path $build 'experiment-03/named-classes'}}
 $files=@(Get-ChildItem -LiteralPath $input -Recurse -File -Filter '*.class')
 if($files.Count -ne 4){throw "Every emitted class must be retained at $kind"}
 foreach($f in $files){
  $bytes=[IO.File]::ReadAllBytes($f.FullName)
  if($bytes.Length -lt 8 -or $bytes[0] -ne 202 -or $bytes[1] -ne 254 -or $bytes[2] -ne 186 -or $bytes[3] -ne 190 -or (256*$bytes[6]+$bytes[7]) -ne 61){throw 'Generated class format/major drift'}
  $entry=[IO.Path]::GetRelativePath($input,$f.FullName).Replace('\','/')
  $dest=Join-Path $evidence ("generated/$kind/"+$entry)
  [IO.Directory]::CreateDirectory((Split-Path $dest)) | Out-Null
  if(Test-Path -LiteralPath $dest){if((Hash $dest) -ne (Hash $f.FullName)){throw 'Generated evidence differs'}}else{[IO.File]::Copy($f.FullName,$dest,$false)}
  $durableGenerated+=@{stage=$kind;entry=$entry;build=(Record $f.FullName);durable=(Record $dest);major=61}
 }
}
SaveJson (Join-Path $evidence 'generated-stage-inventory.json') $durableGenerated
$sourceProvenance=@()
foreach($selected in $prepared.selected){
 $final=@($third.selectedSources | Where-Object {$_.path.EndsWith($selected.owner+'.java')})
 if($final.Count -ne 1){throw 'Selected final source does not map uniquely'}
 $raw=[IO.File]::ReadAllText((Abs $selected.rawSource));$after=[IO.File]::ReadAllText((Abs $final[0].path))
 if(-not $raw.EndsWith("`n") -or -not $after.EndsWith("`n") -or $raw.Contains("`r") -or $after.Contains("`r")){throw 'Unexpected source line endings; inspect without altering candidates'}
 $left=$raw.Substring(0,$raw.Length-1).Split("`n");$right=$after.Substring(0,$after.Length-1).Split("`n")
 $removedBlank=$left.Count -eq ($right.Count+1) -and $left[-1] -ceq ''
 if($left.Count -ne $right.Count -and -not $removedBlank){throw 'Expected aligned source repairs apart from saved trailing blank-line removal'}
 $diff=[Collections.Generic.List[string]]::new()
 if($raw -cne $after){
  $diff.Add('--- '+$selected.rawSource);$diff.Add('+++ '+$final[0].path)
  $diff.Add('@@ -1,'+$left.Count+' +1,'+$right.Count+' @@')
  for($i=0;$i -lt [Math]::Max($left.Count,$right.Count);$i++){
   if($i -lt $left.Count -and $i -lt $right.Count -and $left[$i] -ceq $right[$i]){$diff.Add(' '+$left[$i])}
   else{if($i -lt $left.Count){$diff.Add('-'+$left[$i])};if($i -lt $right.Count){$diff.Add('+'+$right[$i])}}
  }
 }
 $patch=Join-Path $evidence ((Split-Path $selected.owner -Leaf)+'.source.patch')
 $patchText=if($diff.Count -eq 0){''}else{($diff -join "`n")+"`n"}
 if($diff.Count -gt 0){
  $patchBefore=[Collections.Generic.List[string]]::new();$patchAfter=[Collections.Generic.List[string]]::new()
  for($i=3;$i -lt $diff.Count;$i++){
   $line=$diff[$i];$prefix=$line.Substring(0,1);$content=$line.Substring(1)
   if($prefix -eq ' ' -or $prefix -eq '-'){$patchBefore.Add($content)}
   if($prefix -eq ' ' -or $prefix -eq '+'){$patchAfter.Add($content)}
  }
  if((($patchBefore -join "`n")+"`n") -cne $raw -or (($patchAfter -join "`n")+"`n") -cne $after){throw 'Exported source diff fails exact before/after reconstruction'}
 }
 [IO.File]::WriteAllText($patch,$patchText,[Text.UTF8Encoding]::new($false))
 $sourceProvenance+=@{owner=$selected.owner;major=$selected.major;originalEntry=$selected.originalEntry;originalClassSha256=$selected.originalClassSha256;rawSource=@{path=$selected.rawSource;sha256=$selected.rawSourceSha256};finalSource=(Record $final[0].path);patch=(Record $patch);sourceUnchanged=($raw -ceq $after);removedTrailingBlankLine=$removedBlank;originalJavap=(Record $selected.bytecode)}
}
SaveJson (Join-Path $evidence 'selected-source-provenance.json') $sourceProvenance
$receiptAudit=@()
foreach($commandFile in (Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json' | Sort-Object Name)){
 $command=Get-Content -LiteralPath $commandFile.FullName -Raw | ConvertFrom-Json
 $resultFile=$commandFile.FullName.Replace('-command.json','-result.json')
 if(-not (Test-Path -LiteralPath $resultFile)){throw "Interrupted command without result $($commandFile.Name)"}
 foreach($input in $command.inputs){if((Hash $input.path) -ne $input.sha256){throw "Command input drift $($input.path)"}}
 if((Hash $command.executable) -ne $command.executableSha256){throw 'Executable drift'}
 $result=Get-Content -LiteralPath $resultFile -Raw | ConvertFrom-Json
 $stdout=$commandFile.FullName.Replace('-command.json','-stdout.log');$stderr=$commandFile.FullName.Replace('-command.json','-stderr.log')
 if((Hash $stdout) -ne $result.stdoutSha256 -or (Hash $stderr) -ne $result.stderrSha256){throw 'Saved process output drift'}
 $receiptAudit+=@{command=(Record $commandFile.FullName);result=(Record $resultFile);exitCode=$result.exitCode;inputsRevalidated=$true;stdout=(Record $stdout);stderr=(Record $stderr)}
}
SaveJson (Join-Path $evidence 'command-revalidation.json') $receiptAudit
$protection=@(foreach($r in (Get-Content -LiteralPath (Join-Path $evidence 'protected-before.json') -Raw | ConvertFrom-Json)){$current=Hash $r.path;if($current -ne $r.sha256){throw 'Protected input changed'};@{path=$r.path;beforeSha256=$r.sha256;afterSha256=$current;unchanged=$true}})
SaveJson (Join-Path $evidence 'protected-final.json') $protection
$buildFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName | ForEach-Object {Record $_.FullName})
SaveJson (Join-Path $evidence 'build-artifact-inventory.json') $buildFiles
$finalFacts=Get-Content -LiteralPath (Join-Path $evidence 'experiment-03-named-all-differences.json') -Raw | ConvertFrom-Json
$differenceGroups=@(foreach($r in $finalFacts.results){@{entry=$r.entry;baselineFactCount=$r.baselineFactCount;candidateFactCount=$r.candidateFactCount;equalFactCount=$r.equalFactCount;allDifferenceCount=$r.allDifferenceCount;groups=@($r.allDifferences | Group-Object {if($_.fact.EndsWith('/Code/StackMapTable')){'StackMapTable'}elseif($_.fact.Contains('/Code/instruction/')){'instruction'}else{'other'}} | ForEach-Object {@{kind=$_.Name;count=$_.Count}})}})
SaveJson (Join-Path $evidence 'final-difference-groups.json') $differenceGroups
SaveJson (Join-Path $evidence 'summary.json') @{schema='render-input-v4-final-proof-v1';status='COMPILE_COMPLETE_STRICT_PARTIAL_FRAME_PASS_REJECTED';sourceExperiments=3;experimentLimit=3;distinctOriginalSourceOwners=4;sourceOwnerLimit=8;actualTargetJavac='javac 17.0.19';coordinatorJdk=21;originalJarSha256=(Hash 'lunar-original.jar');ordinary=@{status='COMPILE_FAILED';targetExperiments=1;generated=0;strictMatchesClaimed=0};adaptedCompileAttempts=2;adapted=@{experiment=3;compiled=4;namespaceAliases=$aliases.Count;namespaceClasses=$view.classEntries;stages=$stricts;allResidualFacts=$finalFacts};syntheticNamesRestored=6;frameTransformInvocations=1;framePass=@{status='REJECTED';exitCode=2;publishedClasses=0;reason='required candidate CONSTANT_Class metadata absent for full/append frame: com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';safetyPolicyUnchanged=$true;retried=$false};allGeneratedNestedSyntheticIncluded=$true;unresolvedIsNeverMatch=$true;binaryDependencyBoundary='Unselected original GUI screen/editor, specialized components, fonts, bridge keyboard/render types and all other original references remain pinned immutable binary dependencies; no stubs or whole-GUI recovery claim.';protectedCount=$protection.Count;postbuildSeparateFromOrdinary=$true;runtime=$false;fullclient=$false;sourceidentity=$false;plainJavacMatchClaim=$false;noGit=$true;noNetwork=$true;noGradle=$true;noSubagents=$true}
SaveJson (Join-Path $evidence 'finalization.json') @{schema='render-input-v4-seal-check-v1';status='SEALED_MEASURED_PARTIAL_RESULT';finalizationRunsNoCompilersOrOracles=$true;commandsRevalidated=$receiptAudit.Count;protectedFiles=$protection.Count;selectedSourceOwners=4;all12GeneratedStageClassCopiesVerified=$true;framePassRejectedWithoutPublishedOutput=$true;rejectedPrivateStaging=$pruneDetails.rejected_private_staging;oracleUnchanged=$true;originalUnchanged=$true;allResidualFactsPreserved=$true;sourceExperiments=3;noCompletedCompileOrStrictCheckReplayed=$true;sourceOwners=$sourceProvenance;limitations=@('Adapted compiler namespace and postbuild proofs never count as ordinary compilation matches.','Strict MISMATCH and UNRESOLVED are not successes.','No original Code, StackMapTable, access flags or implementation bytes are transplanted.','Matched facts do not prove JVM verification, runtime GUI/HUD editor delivery, source identity or client equivalence.')}
Protect
$reportText=[IO.File]::ReadAllText($doc)
foreach($link in [regex]::Matches($reportText,'\]\(([^)]+)\)')){
 $target=[IO.Path]::GetFullPath((Join-Path (Split-Path $doc) $link.Groups[1].Value))
 if(-not (Test-Path -LiteralPath $target -PathType Leaf)){throw "Broken report evidence link $target"}
}
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -File | Where-Object {$_.FullName -ne $seal} | Sort-Object FullName | ForEach-Object {Record $_.FullName})
$files+=Record $doc
$files+=$buildFiles
SaveJson $seal @{schema='render-input-v4-final-artifact-inventory-v1';selfExcluded=(Rel $seal);scope='decompiled/roundtrip-candidates/render-input-v4/** plus fabric-mod/docs/deobfuscation/roundtrip/render-input-v4.md plus fabric-mod/build/deobfuscation/roundtrip-agent-render-input-v4/**';files=$files;fileCount=$files.Count;protectedOriginalSha256=(Hash 'lunar-original.jar');sealed=$true}
# This is the final write. After printing this path/hash, make no further writes.
$sealHash=Hash $seal
Write-Output ('SEAL '+(Rel $seal)+' SHA256 '+$sealHash+' FILES '+$files.Count)
