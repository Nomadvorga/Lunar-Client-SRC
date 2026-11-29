$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$ev=Join-Path $PSScriptRoot 'evidence'
$build=Join-Path $root 'fabric-mod/build/render-composite-v6-trial-01'
function Abs([string]$p){if([IO.Path]::IsPathRooted($p)){$p}else{Join-Path $root $p}}
function Rel([string]$p){[IO.Path]::GetRelativePath($root,(Abs $p)).Replace('\','/')}
function Hash([string]$p){(Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Pin([string]$p){[ordered]@{path=(Rel $p);sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Abs $p)).Length}}
function Save([string]$name,$o){$p=Join-Path $ev $name;if(Test-Path -LiteralPath $p){throw "Refuse overwrite: $name"};[IO.File]::WriteAllText($p,($o|ConvertTo-Json -Depth 100),[Text.UTF8Encoding]::new($false))}
function Json([string]$name){Get-Content -LiteralPath (Join-Path $ev $name) -Raw|ConvertFrom-Json}
if(Test-Path -LiteralPath (Join-Path $ev 'assessment.json')){throw 'Assessment already complete; no replay'}
$old=Json 'historical-receipts/composite-trial-01-named-all-differences.json'
$fresh=Json 'trial-01-all-differences.json'
$or=$old.results[0];$nr=$fresh.results[0]
if($nr.baselineSha256 -cne $or.baselineSha256 -or $nr.entry -cne $or.entry){throw 'Wrong original identity'}
if($nr.allDifferenceCount -ne 14 -or $nr.equalFactCount -ne 689 -or $nr.candidateFactCount -ne 703 -or $nr.baselineFactCount -ne 703){throw 'Unexpected new fact counts'}
if(@($nr.allDifferences|Where-Object {$_.fact -notlike '*/Code/StackMapTable'}).Count -ne 0){throw 'Instruction/other equality regression'}
$changed=@();$allResiduals=@()
foreach($d in $or.allDifferences){
 $n=@($nr.allDifferences|Where-Object {$_.fact -ceq $d.fact})
 if($n.Count -ne 1 -or $n[0].baseline -cne $d.baseline){throw 'Residual alignment changed'}
 if($n[0].candidate -cne $d.candidate){$changed += [ordered]@{fact=$d.fact;oldCandidate=$d.candidate;newCandidate=$n[0].candidate;original=$d.baseline}}
 $allResiduals += [ordered]@{fact=$d.fact;baselineExact=$d.baseline;v5CandidateExact=$d.candidate;v6CandidateExact=$n[0].candidate;changedCandidateFact=($d.candidate -cne $n[0].candidate)}
}
if($changed.Count -ne 1 -or $changed[0].fact -notlike '*Ljava/util/List;Ljava/lang/Class;*' -or $changed[0].oldCandidate.Replace('java/util/List','java/util/ArrayList') -cne $changed[0].newCandidate){throw 'H1 differs from predicted single declared-local-type refinement'}
Save 'residual-comparison.json' ([ordered]@{oldReport=(Pin (Join-Path $ev 'historical-receipts/composite-trial-01-named-all-differences.json'));newReport=(Pin (Join-Path $ev 'trial-01-all-differences.json'));allResiduals=$allResiduals;changedResidualFactCount=$changed.Count;fullyResolvedResidualFacts=0;changedCandidateFacts=$changed;allOriginalNonFrameFactsStillEqual=$true;sourceInstructionFactsPreserved=$true;frameLabels='Instruction ordinals, not bytecode PCs; see unchanged verifier readStackMapTable/Method.label.';newAcceptedIdentities=0})
$javapPath=Join-Path $ev 'trial-01-javap-stdout.log'
$javap=[IO.File]::ReadAllText($javapPath)
$classEntries=@([regex]::Matches($javap,'(?m)^\s*#\d+\s+= Class\s+#[^\s]+\s+//\s*(.+)$')|ForEach-Object {$_.Groups[1].Value.Trim()})
$keyboard='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
if($classEntries.Count -lt 10 -or $classEntries -ccontains $keyboard){throw 'Unexpected keyboard CP state; reassess rather than run pruner'}
Save 'current-pruning-blocker.json' ([ordered]@{status='NOT_ATTEMPTED_KNOWN_REJECTING_PRUNER';candidateSha256=$nr.candidateSha256;javap=(Pin $javapPath);constantClassEntries=$classEntries;requiredKeyboardClass=$keyboard;requiredKeyboardConstantClassPresent=$false;keyboardSpellingPresentInDescriptors=$javap.Contains($keyboard);currentInstructionsStillOriginal=$true;historicalRejection=(Pin (Join-Path $ev 'historical-receipts/historical-frame-prune-rejection-report.json'));prunerInvocations=0;newFrameTools=0;constantPoolInsertion=$false;partialRejectedOutputUsed=$false;originalCodeOrFrameCopy=$false;reason='H1 changes filter local type only. It does not materialize the missing keyboard class metadata or remove javac receiver/parameter lifetime differences. The unchanged pruner is not replayed.'})
$ordinaryPath='decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json'
$manualPath='decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json'
$adaptedPath='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json'
$ordinary=Get-Content -LiteralPath (Abs $ordinaryPath) -Raw|ConvertFrom-Json
$manual=Get-Content -LiteralPath (Abs $manualPath) -Raw|ConvertFrom-Json
$adapted=Get-Content -LiteralPath (Abs $adaptedPath) -Raw|ConvertFrom-Json
$oe=@($ordinary.ordinary_entries|Sort-Object -Unique);$ae=@($adapted.cumulative_adapted_entries|Sort-Object -Unique)
$me=@($manual.scopes|ForEach-Object {$_.results}|Where-Object {$_.status -ceq 'MATCH'}|ForEach-Object {$_.entry}|Sort-Object -Unique)
if($oe.Count -ne 192 -or $ae.Count -ne 41 -or $me.Count -ne 3){throw 'Baseline cardinality differs'}
if(@($ae|Where-Object {$oe -ccontains $_}).Count -ne 0 -or @($me|Where-Object {$oe -cnotcontains $_}).Count -ne 0){throw 'Baseline dedup/manual inclusion invalid'}
Save 'deduplication.json' ([ordered]@{ordinaryIndex=(Pin $ordinaryPath);manualOrdinaryIndex=(Pin $manualPath);adaptedIndex=(Pin $adaptedPath);ordinaryCount=192;ordinaryCompleteScopeCount=$ordinary.unique_ordinary_matches_in_complete_scopes;adaptedNonordinaryCount=41;unionCount=233;manualOrdinaryEntriesIncluded=$me;ordinaryAdaptedOverlap=0;selectedEntry=$nr.entry;selectedAlreadyOrdinary=($oe -ccontains $nr.entry);selectedAlreadyAdapted=($ae -ccontains $nr.entry);newOrdinaryEntries=@();newAdaptedEntries=@();newGains=0;acceptedBaseAndCallbacksRecounted=$false})
$stages=@()
foreach($id in @('trial-01-compile','trial-01-inverse-types','trial-01-name-provenance','trial-01-name-restoration','trial-01-strict','trial-01-facts','trial-01-javap')){
 $c=Json "$id-command.json";$r=Json "$id-result.json"
 if((Hash $c.executable) -cne $c.executableSha256){throw "Executable drift: $id"}
 foreach($p in $c.inputs){if((Hash $p.path) -cne $p.sha256){throw "Command input drift: $id $($p.path)"}}
 foreach($p in @($r.stdout,$r.stderr)){if((Hash $p.path) -cne $p.sha256){throw "Output log drift: $id"}}
 if($r.timedOut){throw "Unexpected timeout: $id"}
 if($r.exitCode -ne $(if($id -ceq 'trial-01-strict'){1}else{0})){throw "Unexpected exit: $id"}
 $stages += [ordered]@{id=$id;command=(Pin (Join-Path $ev "$id-command.json"));result=(Pin (Join-Path $ev "$id-result.json"));exitCode=$r.exitCode;timedOut=$r.timedOut;executable=$c.executable;executableSha256=$c.executableSha256;arguments=$c.arguments;stdout=$r.stdout;stderr=$r.stderr}
}
Save 'all-measured-invocations.json' ([ordered]@{scope='render-composite-v6';count=7;targetCompilerInvocations=1;offlineToolCompilerInvocations=0;strictOracleInvocations=1;fullFactExports=1;inverseTypeInvocations=1;methodNameProvenanceInvocations=1;methodNameRestorationInvocations=1;javapInvocations=1;pruningInvocations=0;oldCommandsReplayed=0;subprocesses=$stages})
$outFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File|Sort-Object FullName)
$toolFiles=@((Json 'trial-01-tool-no-replay-receipt.json').toolClasses|ForEach-Object {Get-Item -LiteralPath (Abs $_.path)})
$archive=Join-Path $ev 'all-new-build-and-used-tool-outputs.zip'
$zip=[IO.Compression.ZipFile]::Open($archive,[IO.Compression.ZipArchiveMode]::Create)
$entries=@()
try{
 foreach($f in @($outFiles)+@($toolFiles)){
  $path=Rel $f.FullName
  $entry=$zip.CreateEntry($path,[IO.Compression.CompressionLevel]::Optimal)
  $entry.LastWriteTime=[DateTimeOffset]::new(2026,11,29,0,0,0,[TimeSpan]::Zero)
  $s=$entry.Open();$fs=[IO.File]::OpenRead($f.FullName);try{$fs.CopyTo($s)}finally{$fs.Dispose();$s.Dispose()}
  $entries += [ordered]@{entry=$path;source=(Pin $f.FullName);isHistoricalOfflineTool=($f.FullName.StartsWith((Abs 'fabric-mod/build/render-input-v5-recovery/offline-tools'),[StringComparison]::OrdinalIgnoreCase))}
 }
}finally{$zip.Dispose()}
$zip=[IO.Compression.ZipFile]::OpenRead($archive)
try{
 if($zip.Entries.Count -ne $entries.Count){throw 'New ZIP entry count mismatch'}
 foreach($r in $entries){$matches=@($zip.Entries|Where-Object {$_.FullName -ceq $r.entry});if($matches.Count -ne 1){throw 'Duplicate/missing ZIP path'};$s=$matches[0].Open();try{$sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($s)).ToLowerInvariant()}finally{$s.Dispose()};if($sha -cne $r.source.sha256){throw "Archived output hash mismatch: $($r.entry)"}}
}finally{$zip.Dispose()}
Save 'new-output-archive-receipt.json' ([ordered]@{archive=(Pin $archive);entries=$entries;everyEntryVerified=$true;entryCount=$entries.Count;newBuildOutputCount=$outFiles.Count;newTargetStageClassCopies=@($outFiles|Where-Object {$_.Extension -ceq '.class'}).Count;originalClassBytesIncluded=$false;usedHistoricalOfflineToolClassCount=$toolFiles.Count;newToolCompilations=0;allFailedScopeOutputsArchived=$true})
$closure=Json 'trial-01-source-closure.json'
$strict=Json 'trial-01-named-strict.json'
if($closure.allEmittedClasses.Count -ne 1 -or $closure.nestedAnonymousSyntheticClassEntries.Count -ne 0 -or $strict.selected -ne 1 -or $strict.matched -ne 0 -or $strict.mismatched -ne 1 -or $strict.unresolved -ne 0 -or $strict.original_missing -ne 0){throw 'Unexpected complete source scope'}
Save 'no-replay-receipt.json' ([ordered]@{historicalOnly=$false;newTrial='H1/source-only local declaration and widening receivers';oldCandidateStageHashes=(Json 'historical-output-carry.json').entries;historicalCompilerAndStages='Copied historical receipts bind commands, exits, sources, JDK, namespace, inverse type and name mapping; no historical command executed.';historicalReceiptCopies=(Pin (Join-Path $ev 'historical-receipt-carry.json'));historicalTools=(Pin (Join-Path $ev 'trial-01-tool-no-replay-receipt.json'));newStageReceipts=(Pin (Join-Path $ev 'all-measured-invocations.json'));compileBudget=3;newCompilerTrials=1;unusedTrials=2;finalPassingSubsetCompiles=0;oldCompilesReplayed=0;oldOraclesReplayed=0;unchangedKnownRejectingPrunerReplayed=0;newPruners=0;newOracleOverOldCandidate=0;targetLoads=0;downloads=0;stubs=0;gitInvocations=0;delegations=0;oldEdits=0;constantPoolInsertion=$false;originalCodeOrFramesCopiedIntoCandidates=$false;targetSpecificFrameFixes=$false;oracleWeakened=$false;newEntries=@();stopReason='H1 succeeds locally but cannot close the frame facts. Installed compiler source defeats the other bounded source hypotheses; no defensible next compile preserving all original instruction facts was identified.'})
Save 'assessment.json' ([ordered]@{status='BOUNDED_SOURCE_TYPE_REFINEMENT_NO_NEW_MATCH';selected=$nr.entry;originalSha256=$nr.baselineSha256;oldCandidateSha256=$or.candidateSha256;newCandidateSha256=$nr.candidateSha256;strict=[ordered]@{selected=1;matched=0;mismatched=1;unresolved=0;missing=0;originalFacts=703;candidateFacts=703;equalFacts=689;remainingFrameFacts=14;instructionDifferences=0};changedEncodedResidualFactCount=1;refinement='Recursive filter local slot 3 is now ArrayList instead of List; the append-frame type is inherited through exit chop frames.';fullyResolvedFrameFacts=0;newOrdinary=0;newAdapted=0;compiledSourceClosure='Complete one-source/one-class emission; complete selected strict scope FAILS.';passingSourceClosures=0;compileTrials=1;finalSubsetCompiles=0;targetLoads=0;archive=(Pin $archive);stop='No second or third trial justified; liveness and keyboard metadata blocker remain.'})
Get-Content -LiteralPath (Join-Path $ev 'assessment.json') -Raw
