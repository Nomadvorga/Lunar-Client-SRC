. (Join-Path $PSScriptRoot 'common.ps1')
$done=Join-Path $evidence 'final-result.json';if(Test-Path $done){throw 'Finalization already complete; no writes permitted'}
if(Test-Path (Join-Path $evidence 'archive-inventory.json')){throw 'Partial finalization exists; inspect before recovery'}
Add-Type -AssemblyName System.IO.Compression
$archiveRows=[Collections.Generic.List[object]]::new();$cleanup=[Collections.Generic.List[object]]::new()
function Pack-Directory([string]$Name,[string]$Dir){
 $files=@(Get-ChildItem -LiteralPath $Dir -Recurse -File|Sort-Object FullName);if(!$files.Count){throw 'Unexpected empty emitted scope'}
 if(@($files|Where-Object Extension -ne '.class').Count){throw 'Nonclass entry in output directory'}
 $out=Join-Path $evidence "$Name-classes.zip";if(Test-Path $out){throw 'Archive exists'}
 [IO.Compression.ZipFile]::CreateFromDirectory($Dir,$out,[IO.Compression.CompressionLevel]::Optimal,$false)
 $rows=@($files|ForEach-Object{@{entry=[IO.Path]::GetRelativePath($Dir,$_.FullName).Replace('\','/');sha256=Hash $_.FullName;bytes=$_.Length;loosePath=Rel $_.FullName}})
 $z=[IO.Compression.ZipFile]::OpenRead($out)
 try{
  if($z.Entries.Count -ne $rows.Count){throw 'ZIP entry count mismatch'}
  foreach($r in $rows){$e=$z.GetEntry($r.entry);if(!$e){throw 'ZIP entry absent'};$stream=$e.Open();try{$h=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant()}finally{$stream.Dispose()};if($h -ne $r.sha256){throw 'ZIP entry hash differs'}}
 }finally{$z.Dispose()}
 $archiveRows.Add(@{stage=$Name;archive=Rel $out;archiveSha256=Hash $out;entryCount=$rows.Count;everyEntryByteVerified=$true;entries=$rows})
 foreach($r in $rows){$cleanup.Add(@{path=$r.loosePath;sha256=$r.sha256;preservedArchive=Rel $out;archiveEntry=$r.entry})}
}
$stages=@(@{name='01-raw';directory='01-raw/classes'},@{name='02-types';directory='02-types/classes'},@{name='03-names';directory='03-names'})
$selected=[Collections.Generic.List[object]]::new();$stageResults=[Collections.Generic.List[object]]::new()
foreach($stage in $stages){
 $reportPath=Join-Path $evidence "$($stage.name)-strict.json";$report=Get-Content -LiteralPath $reportPath -Raw|ConvertFrom-Json
 $supplement=Get-Content -LiteralPath (Join-Path $evidence "$($stage.name)-bytecode.json") -Raw|ConvertFrom-Json
 $emitted=@(Get-Content -LiteralPath (Join-Path $evidence "$($stage.name)-emitted.json") -Raw|ConvertFrom-Json)
 if($report.selected -ne 4 -or $emitted.Count -ne 4 -or !$report.every_emitted_class_reported){throw 'Incomplete selected scope'}
 $stageResults.Add(@{stage=$stage.name;selected=$report.selected;matched=$report.matched;mismatched=$report.mismatched;unresolved=$report.unresolved;report=Rel $reportPath;reportSha256=Hash $reportPath})
 foreach($r in $report.results){
  $facts=@($supplement.results|Where-Object entry -eq $r.entry)[0]
  $selected.Add([ordered]@{stage=$stage.name;entry=$r.entry;status=$r.status;reason=$r.reason;originalSha256=$r.original_sha256;candidateSha256=$r.recompiled_sha256;oracleDifferencePayload=$r.differences;allStrictDifferenceCount=if($r.status -eq 'UNRESOLVED'){$null}else{$facts.strictParserSupplement.allDifferenceCount};allStrictDifferences=if($r.status -eq 'UNRESOLVED'){$null}else{$facts.strictParserSupplement.allDifferences};fullPhysicalMethodComparisons=$facts.physicalMethodComparison;strictPolicyUnchanged=$true;unresolvedNeverTreatedAsEqual=$true})
 }
 Pack-Directory $stage.name (Join-Path $work $stage.directory)
}
Pack-Directory 'compiled-tools' $tools
$fullZip=Join-Path $evidence 'strict-full-reports.zip';if(Test-Path $fullZip){throw 'Full report archive exists'}
$fullPaths=@($stages|ForEach-Object{Join-Path $work "$($_.name)-strict-full.json"})
$zip=[IO.Compression.ZipFile]::Open($fullZip,[IO.Compression.ZipArchiveMode]::Create)
try{foreach($p in $fullPaths){[void][IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip,$p,[IO.Path]::GetFileName($p),[IO.Compression.CompressionLevel]::Optimal)}}finally{$zip.Dispose()}
$fullRows=@($fullPaths|ForEach-Object{@{path=Rel $_;entry=[IO.Path]::GetFileName($_);sha256=Hash $_;bytes=(Get-Item -LiteralPath $_).Length}})
$z=[IO.Compression.ZipFile]::OpenRead($fullZip)
try{if($z.Entries.Count -ne $fullRows.Count){throw 'Full report ZIP count mismatch'};foreach($r in $fullRows){$stream=$z.GetEntry($r.entry).Open();try{$h=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant()}finally{$stream.Dispose()};if($h -ne $r.sha256){throw 'Full strict report bytes differ'}}}finally{$z.Dispose()}
Save (Join-Path $evidence 'strict-full-report-inventory.json') @{archive=Rel $fullZip;archiveSha256=Hash $fullZip;everyOriginalReportBytePreserved=$true;reports=$fullRows}
Save (Join-Path $evidence 'all-selected-statuses.json') @($selected)
Save (Join-Path $evidence 'stage-results.json') @($stageResults)
Save (Join-Path $evidence 'archive-inventory.json') @($archiveRows)
$final=Get-Content -LiteralPath (Join-Path $evidence '03-names-bytecode.json') -Raw|ConvertFrom-Json
$rootEntry="$pkg/$bus.class";$rootFacts=@($final.results|Where-Object entry -eq $rootEntry)[0]
if($rootFacts.originalSnapshot.methods.Count -ne 38 -or $rootFacts.candidateSnapshot.methods.Count -ne 38){throw 'Unexpected dispatcher physical method inventory'}
$methodRows=@($rootFacts.physicalMethodComparison)
$annotationLines=@(foreach($name in @('inspect-original-javap-stdout.log','inspect-candidate-javap-stdout.log')){
 $path=Join-Path $evidence $name
 foreach($pattern in @('RuntimeInvisibleTypeAnnotations:','Record:')){$hits=@(Select-String -LiteralPath $path -Pattern $pattern -SimpleMatch);@{log="evidence/$name";sha256=Hash $path;attributeLabel=$pattern;occurrences=$hits.Count;lineNumbers=@($hits|ForEach-Object LineNumber)}}
})
$implementation=[ordered]@{role='READ_ONLY_IMPLEMENTATION_EVIDENCE_NOT_STRICT_ACCEPTANCE';entry=$rootEntry;originalMethods=38;candidateMethods=38;originalFields=$rootFacts.originalSnapshot.fields.Count;candidateFields=$rootFacts.candidateSnapshot.fields.Count;allMatchingNameDescriptorAccessGenericSignatureAndExceptionsPairs=(@($methodRows|Where-Object {!$_.sameDeclaration}).Count -eq 0);instructionIdenticalMethods=@($methodRows|Where-Object {$_.instructionDifferences.Count -eq 0}).Count;instructionDifferentMethods=@($methodRows|Where-Object {$_.instructionDifferences.Count -gt 0}).Count;handlerDifferentMethods=@($methodRows|Where-Object {!$_.handlersEqual}).Count;frameDifferentMethods=@($methodRows|Where-Object {!$_.framesEqual}).Count;originalInstructionCount=($methodRows.originalInstructionCount|Measure-Object -Sum).Sum;everyMethod=$methodRows;attributeEvidence=$annotationLines;unsupportedOracleDiffs=$null;targetExecuted=$false;hypotheticalAcceptanceClaim=$false}
Save (Join-Path $evidence 'dispatcher-implementation-assessment.json') $implementation
$baseline=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$ordinaryPath=Join-Path $baseline 'cumulative-ledger.json';$adaptedPath=Join-Path $baseline 'adapted-class-index.json';$ownPath=Join-Path $root 'decompiled/roundtrip-candidates/events-v5/evidence/final-result.json'
$o=Get-Content -LiteralPath $ordinaryPath -Raw|ConvertFrom-Json;$a=Get-Content -LiteralPath $adaptedPath -Raw|ConvertFrom-Json;$prior=Get-Content -LiteralPath $ownPath -Raw|ConvertFrom-Json
$ordinary=@($o.structurally_matched_entries_any_batch);$adapted=@($a.classes.entry);$own=@($prior.newOrdinary)+@($prior.newAdapted)
if($ordinary.Count -ne 155 -or $adapted.Count -ne 23 -or $own.Count -ne 3){throw 'Frozen baseline identity counts differ'}
$last=Get-Content -LiteralPath (Join-Path $evidence '03-names-strict.json') -Raw|ConvertFrom-Json
$identityRows=@(foreach($r in $last.results){@{entry=$r.entry;finalStatus=$r.status;in155Ordinary=($r.entry -in $ordinary);in23Adapted=($r.entry -in $adapted);inOwnPreviouslyAccepted3=($r.entry -in $own);newOrdinaryClaim=$false;newAdaptedClaim=$false}})
Save (Join-Path $evidence 'baseline-dedup.json') @{baselines=@(@{path=Rel $ordinaryPath;sha256=Hash $ordinaryPath;identities=155},@{path=Rel $adaptedPath;sha256=Hash $adaptedPath;identities=23},@{path=Rel $ownPath;sha256=Hash $ownPath;identities=3});selected=$identityRows;newOrdinary=@();newAdapted=@();existingDispatcherPhaseNotRecounted=$true}
$oldFailure=Join-Path $root 'decompiled/roundtrip-candidates/events-v4/evidence/proof-01/02-adapted-eventbus-compile-stderr.log'
$sourceDelta=Join-Path $root 'decompiled/roundtrip-candidates/events-v4/evidence/proof-01/source-patches.json'
Save (Join-Path $evidence 'no-replay-and-limits.json') @{oldFailure=@{path=Rel $oldFailure;sha256=Hash $oldFailure;replayed=$false};priorSourceRepairEvidence=@{path=Rel $sourceDelta;sha256=Hash $sourceDelta};ownSealedScope='events-v5 remains immutable';targetCompilerInvocations=1;targetCompilerBudget=1;acceptedHelperCompilersReplayed=$false;recordOrTypeAnnotationOnlyTrials=0;frameTransformInvocations=0;reasonFrameStageNotRun='No new supported matching identity available: original dispatcher unsupported type annotations, two records unsupported, and real dispatcher operand/handler differences remain. Previously accepted phase enum frame proof is not repeated.';genericNameMappings=7;fieldNamesOrMetadataRewritten=$false;allEmittedClassesPreserved=$true;partialRejectedStageOutputsConsumed=$false;downloads=$false;targetClassesLoadedOrExecuted=$false;runtimeOrWholeClientEquivalenceClaim=$false}
$commands=@(Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json'|Sort-Object Name|ForEach-Object{$n=$_.Name.Substring(0,$_.Name.Length-13);$rp=Join-Path $evidence "$n-result.json";if(!(Test-Path $rp)){throw 'Invocation without result'};$r=Get-Content -LiteralPath $rp -Raw|ConvertFrom-Json;@{name=$n;command=Rel $_.FullName;commandSha256=Hash $_.FullName;result=Rel $rp;exitCode=$r.exitCode}})
Save (Join-Path $evidence 'invocations.json') $commands
# Exact archived bytes were checked above; remove only individually enumerated owned generated files.
foreach($row in $cleanup){$p=[IO.Path]::GetFullPath((Join-Path $root $row.path));if(!( $p.StartsWith($work+[IO.Path]::DirectorySeparatorChar))){throw 'Cleanup escaped owned work directory'};if((Hash $p) -ne $row.sha256){throw 'Generated class drifted before cleanup'};[IO.File]::Delete($p)}
foreach($row in $fullRows){$p=Join-Path $root $row.path;if((Hash $p) -ne $row.sha256){throw 'Full report drifted before cleanup'};[IO.File]::Delete($p)}
if(@(Get-ChildItem -LiteralPath $scope -File -Recurse -Filter '*.class').Count){throw 'Loose class output remains'}
Save (Join-Path $evidence 'generated-file-preservation-and-cleanup.json') @{archiveInventory='evidence/archive-inventory.json';generatedClasses=$cleanup;fullStrictReports=$fullRows;removedOnlyOwnIndividuallyHashVerifiedFiles=$true;allBytesPreservedInVerifiedZipArchives=$true;looseClassFilesRemaining=0}
Save $done ([ordered]@{schema='events-dependency-v5-final-result-v1';status='COMPLETE_ONE_COMPILER_SUCCESS_STRICT_UNRESOLVED';compilerExperimentCount=1;compilerExitCode=0;sourceUnits=2;emittedClasses=4;finalSelected=4;finalMatch=0;finalMismatch=1;finalUnresolved=3;newOrdinary=@();newAdapted=@();completePassingSourceClosure=$false;completeDispatcherSourceCompiled=$true;allEmittedClassesAndFailuresPreserved=$true;newRealSentryLookupEntries=577;wholeDonorJarUsed=$false;donorEmbeddedSentryBuildVersion='7.18.1';donorByteRewriteCount=0;dispatcherPhysicalMethods=38;restoredExistingSyntheticMethodNames=7;frameTransformInvoked=$false;originalUnsupportedAttributesPreserved=$true;strictPolicyUnchanged=$true;noGit=$true;noSubagents=$true;noDownloads=$true;noTargetExecution=$true;sealedPriorFilesWritten=$false;invocationsRecorded=$commands.Count})
Write-Host "Finalized: target compiler 1/1 exit=0; selected=4 MATCH=0 MISMATCH=1 UNRESOLVED=3; all class/report bytes safely archived"
