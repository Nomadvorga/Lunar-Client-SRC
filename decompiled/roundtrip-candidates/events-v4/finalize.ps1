param([switch]$Resume)
$ErrorActionPreference='Stop'
$scope=$PSScriptRoot;$root=(Resolve-Path (Join-Path $scope '../../..')).Path
$evidence=Join-Path $scope 'evidence/proof-01';$build=Join-Path $root 'fabric-mod/build/deobfuscation/roundtrip-agent-events-v4'
function Hash($p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Save($p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
if(Test-Path (Join-Path $scope 'evidence/sha256-inventory.json')){throw 'Sealed; no further writes.'}
if(Test-Path (Join-Path $evidence 'final-result.json')){throw 'Finalization already exists; inspect rather than replay.'}
$paths=Get-Content (Join-Path $evidence 'paths.json') -Raw|ConvertFrom-Json
$required=@('01-plain-listener','02-adapted-eventbus','02-types-restored','02-frames-pruned','debug-frames-pruned')
$all=@();$reportIndex=@()
foreach($name in $required){
 $p=Join-Path $evidence "$name-strict.json";$r=Get-Content $p -Raw|ConvertFrom-Json -AsHashtable
 if(-not$r.every_emitted_class_reported){throw "Incomplete emitted-set check: $name"}
 if($r.selected -ne $r.results.Count){throw 'Strict count differs.'}
 $reportIndex+=[ordered]@{name=$name;path=$p;sha256=(Hash $p);selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;unresolved=$r.unresolved;originalMissing=$r.original_missing;originalOnlyCount=$r.original_only_count}
 foreach($entry in $r.results){$all+=[ordered]@{measurement=$name;entry=$entry.entry;status=$entry.status;reason=$entry.reason;originalSha256=$entry.original_sha256;candidateSha256=$entry.recompiled_sha256;allReturnedDifferences=$entry.differences}}
}
$compiles=@(Get-ChildItem $evidence -Filter '*-compile-command.json' -File)
if($compiles.Count-ne 2){throw "Expected exactly two new source compilations, got $($compiles.Count)"}
$sourceResults=@('01-plain-listener','02-adapted-eventbus'|ForEach-Object{[ordered]@{name=$_;result=(Get-Content (Join-Path $evidence "$_-compilation.json") -Raw|ConvertFrom-Json);commandSha256=(Hash (Join-Path $evidence "$_-compile-command.json"))}})
if(-not($Resume -and (Test-Path (Join-Path $evidence 'record-inventory-validation.json')))){
 $recordInventory=@()
 foreach($case in @(@('01-plain-listener','ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class'),@('02-adapted-eventbus','CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'))){
 $facts=Get-Content (Join-Path $evidence "$($case[0])-bytecode.json") -Raw|ConvertFrom-Json
 $c=@($facts.results|Where-Object{$_.entry.EndsWith('/'+$case[1])});if($c.Count-ne 1){throw 'Missing emitted record evidence.'};$c=$c[0]
 $old=@($c.originalSnapshot.methods|ForEach-Object{$_.name+$_.descriptor}|Sort-Object);$new=@($c.candidateSnapshot.methods|ForEach-Object{$_.name+$_.descriptor}|Sort-Object)
 $same=($old-join "`n")-eq($new-join "`n");if(-not$same){throw 'Record experiment added or removed physical method declarations.'}
 $recordInventory+=[ordered]@{entry=$c.entry;originalMethods=$old;candidateMethods=$new;exactMethodNameDescriptorInventory=$same;originalFields=$c.originalSnapshot.fields;candidateFields=$c.candidateSnapshot.fields;originalRecordComponents=$c.originalSnapshot.recordComponents;candidateRecordComponents=$c.candidateSnapshot.recordComponents;originalClassAccess=$c.originalSnapshot.access;candidateClassAccess=$c.candidateSnapshot.access;fieldAndBootstrapIdentitiesNotRestored=$true;strictStatus='UNRESOLVED'}
 }
 Save (Join-Path $evidence 'record-inventory-validation.json') $recordInventory
}
$namespace=Join-Path $build 'namespace-view';$restore=Join-Path $build '02-types-restored'
foreach($pair in @(@($namespace,'namespace-view'),@($restore,'namespace-restore'))){
 foreach($name in @('summary.json','audit.jsonl','artifacts.json')){$from=Join-Path $pair[0] $name;$to=Join-Path $evidence "$($pair[1])-$name";if((Test-Path $from)-and -not($Resume -and(Test-Path $to))){[IO.File]::Copy($from,$to,$false)}}
}
Write-Host 'Continue final evidence: dependency availability and preservation hashes.'
$compileInputs=Get-Content (Join-Path $evidence '02-adapted-eventbus-inputs.json') -Raw|ConvertFrom-Json
Save (Join-Path $evidence 'dependency-preflight.json') ([ordered]@{selectedClasspathJars=$compileInputs.dependencies;dependencyHashesBasis='Recorded immediately before the actual completed target compiler invocation; no repeated optional ZIP scan.';sentryHintResolution='Actual compiler diagnostic: class file for io.sentry.Hint not found';sentryAttachmentResolution='Not newly measured in this workstream';localSentryNamedJarSearch=[ordered]@{project='D:/projects/Lunar-client-crack';gradleCache='C:/Users/PC/.gradle/caches';pattern='**/*sentry*.jar';results=@();meaning='Filename search only; no universal claim about every other local JAR.'};fullEventBusDependencyComplete=$false;blocker='Actual full-dispatcher compiler: cannot access io.sentry.Hint at retained original error-reporting call; no missing type/member fabricated, no call removed.';successfullyCompiledRealParts=@('Complete Listener native-record representation','Complete nested pending native-record representation','Complete nested PRE/POST enum');savedCompleteDebuggingEventBusImported=$true})
$after=@();$changes=@()
$protected=@(Get-Content (Join-Path $evidence 'protected-before.json') -Raw|ConvertFrom-Json)+@(Get-Content (Join-Path $evidence 'saved-debug-protected-before.json') -Raw|ConvertFrom-Json)
foreach($p in $protected){$present=Test-Path -LiteralPath $p.path;$now=if($present){Hash $p.path}else{$null};$item=[ordered]@{path=$p.path;beforeSha256=$p.sha256;afterSha256=$now;unchanged=($now-eq$p.sha256);present=$present};$after+=$item;if(-not$item.unchanged){$changes+=$item}}
Save (Join-Path $evidence 'protected-after.json') $after
$critical=@($changes|Where-Object{$_.path -like '*events*'-or$_.path -like '*lunar-original.jar'-or$_.path -like '*RecoveredClassVerifier.java'-or$_.path -like '*CompilationNamespaceView.java'-or$_.path -like '*PruneDeadFrameLocals.java'-or$_.path -like '*RestoreSyntheticMethodNames.java'})
Save (Join-Path $evidence 'preservation-assessment.json') ([ordered]@{checkedOccurrences=$after.Count;unchangedOccurrences=@($after|Where-Object{$_.unchanged}).Count;changedOccurrences=$changes.Count;changes=$changes;measuredCriticalInputsUnchanged=($critical.Count-eq 0);outsideChangesAuthorshipNotAttributed=$true;noOutsideFilesRestored=$true;originalJarSha256=(Hash $paths.original)})
if($critical.Count-gt 0){throw 'A measured critical prior input changed; do not seal an invalid result.'}
Save (Join-Path $evidence 'all-selected-statuses.json') $all
$frameSummaries=foreach($name in @('frames-report.json','debug-frames-report.json')){$r=Get-Content (Join-Path $evidence $name) -Raw|ConvertFrom-Json;[ordered]@{report=$name;sha256=(Hash (Join-Path $evidence $name));javaVersion=$r.java_version;policy=$r.policy;originalCodeOrFramesConsulted=$r.original_code_or_frames_consulted;classes=@($r.classes|Select-Object entry,input_sha256,output_sha256,changed_frames,pruned_slots,only_stackmap_attribute_bytes_and_lengths_changed,idempotent)}}
Save (Join-Path $evidence 'workflow-recoveries.json') ([ordered]@{serverRestarts='Setup interrupted with empty evidence/build outputs before any compilation; continued only unfinished preparation.';toolBuildFailure=[ordered]@{receipt='build-tools-result.json';diagnostic='One ambiguous Type import in new read-only helper; changed to org.objectweb.asm.Type; fixed helper compiled into a fresh tool-classes-fixed directory.';sourceExperiments=0};verificationWrapper=[ordered]@{diagnostic='PowerShell Compare alias intercepted the local function name after both completed target compilations.';correction='Renamed to Compare-EveryClass; invoked only missing strict/evidence/disassembly stages; no compiler rerun.'};rootCrashPreservation=[ordered]@{receipt='root-crash-diagnostic-preservation.json';validationRecovery='First copy succeeded and hash agreed; initial literal validation rejected javac doubled backslashes. Inspected the exact copy, validated escaped path, then removed only the authorized original root file. No recopy or compiler rerun.'};unusedStages=@('names','frames');syntheticNamesRestoration=[ordered]@{status='NOT_APPLIED';reason='No dispatcher lambda-bearing class emitted; the two partial outputs have no renamed synthetic helpers. Existing enum $values retains its original name.'};thirdSourceExperiment='NOT_USED: no Sentry binary dependency available; no repeated same failing dispatcher trial.'})
$artifactFiles=@(Get-ChildItem $build -Recurse -File|Sort-Object FullName|ForEach-Object{[ordered]@{path=[IO.Path]::GetRelativePath($root,$_.FullName).Replace('\','/');sha256=(Hash $_.FullName);bytes=$_.Length}})
Save (Join-Path $evidence 'build-artifact-inventory.json') $artifactFiles
Save (Join-Path $evidence 'final-result.json') ([ordered]@{schema='events-v4-result-v1';date='2026-11-29';newTargetSourceExperiments=2;maximumSourceExperiments=3;prior24or22ErrorTrialsRepeated=$false;sourceCompilations=$sourceResults;allSelectedReports=$reportIndex;sourceRecordInventoriesExact=$true;recordsStrictUnresolved=$true;fullDispatcherEmitted=$false;fullDispatcherCompileStatus='FAILED_MISSING_REAL_SENTRY_HINT';sneakyThrowStatus='Original direct Throwable rethrows and catch-all documented; @SneakyThrows processor requested, but dispatcher generation not reached; no bytecode equivalence or compiler clearance claimed.';newOrdinaryStrictMatches=0;postbuild=[ordered]@{newNestedEnumStrictMatch=$true;debugResult='See debug-frames-pruned-strict.json; imported prior compilation, new candidate-only pruning and new strict gate';frameReports=@($frameSummaries)};originalTypeAnnotationBarriers='Preserved unresolved; original dispatcher not a recovered emitted candidate. No record or type-annotation support added to the strict verifier.';protectedCriticalInputsUnchanged=$true;strictVerifierModified=$false;targetClassExecution=$false;git=$false;network=$false;gradle=$false;newAgents=0;ordinaryManifest='fabric-mod/tools/deobfuscation/roundtrip-batches/events-v4.json';ordinaryManifestMeaning='One ordinary-compilable native Listener record representation; strict UNRESOLVED, no parity claim.';scope='events-v4 sources/scripts/evidence, events-v4 ordinary manifest, events-v4 note, and designated roundtrip-agent-events-v4 build outputs only; exact own root javac crash artifact preserved and removed.'})
Write-Output ($reportIndex|ConvertTo-Json -Depth 8)
Write-Output "Final evidence assembled; protected input occurrences $($after.Count), observed changes $($changes.Count). Not sealed yet."
