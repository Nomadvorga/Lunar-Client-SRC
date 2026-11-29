. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path (Join-Path $evidence 'final-result.json')){throw 'Finalization already complete'}
function ByteHash([byte[]]$b){[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($b)).ToLowerInvariant()}
function EntryBytes($e){$s=$e.Open();$m=[IO.MemoryStream]::new();try{$s.CopyTo($m);return ,$m.ToArray()}finally{$s.Dispose();$m.Dispose()}}
function SafeName([string]$n){
 if($n.StartsWith('/') -or $n.Contains('\') -or $n.Contains(':') -or $n -match '[\x00-\x1f]' -or @($n.Split('/')|Where-Object{$_ -in @('','.','..')}).Count){throw "Unsafe archive name $n"}
}
$archiveRows=[Collections.Generic.List[object]]::new()
function VerifyArchive([string]$File,$Expected,[string]$Role){
 $z=[IO.Compression.ZipFile]::OpenRead($File)
 try{
  $seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
  $rows=@(foreach($e in $z.Entries){SafeName $e.FullName;if(!$seen.Add($e.FullName)){throw 'Duplicate/case-colliding archive entry'};if(!$Expected.ContainsKey($e.FullName)){throw 'Unexpected archived entry'};$h=ByteHash (EntryBytes $e);if($h -ne $Expected[$e.FullName]){throw 'Archive entry byte mismatch'};@{entry=$e.FullName;sha256=$h;bytes=$e.Length}})
  if($rows.Count -ne $Expected.Count){throw 'Incomplete archive'}
  $archiveRows.Add(@{path=Rel $File;sha256=Hash $File;bytes=(Get-Item $File).Length;role=$Role;entries=$rows;everyEntryByteVerified=$true})
 }finally{$z.Dispose()}
}
function MakeArchive([string]$Name,$Files,[string]$Role){
 $file=Join-Path $evidence $Name;if(Test-Path $file){throw "Existing archive $Name"}
 $expected=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
 $z=[IO.Compression.ZipFile]::Open($file,[IO.Compression.ZipArchiveMode]::Create)
 try{foreach($f in $Files){SafeName $f.entry;$expected.Add($f.entry,(Hash $f.path));$e=$z.CreateEntry($f.entry,[IO.Compression.CompressionLevel]::Optimal);$e.LastWriteTime=[DateTimeOffset]::new(1980,1,1,0,0,0,[TimeSpan]::Zero);$s=$e.Open();try{$b=[IO.File]::ReadAllBytes($f.path);$s.Write($b,0,$b.Length)}finally{$s.Dispose()}}}finally{$z.Dispose()}
 VerifyArchive $file $expected $Role
}
$stages=@('02-source-representation','03-new-scope','03-types','03-frames')
$reports=@(foreach($stage in $stages){$r=Get-Content (Join-Path $evidence "$stage-strict.json") -Raw|ConvertFrom-Json;@{stage=$stage;report=Rel (Join-Path $evidence "$stage-strict.json");reportSha256=Hash (Join-Path $evidence "$stage-strict.json");selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;unresolved=$r.unresolved;results=$r.results}})
Save (Join-Path $evidence 'all-selected-statuses.json') @{sourceCompileFailure=@{stage='01-raw-payloads';compilerExit=1;sourceUnits=61;emitted=0;diagnosticCount=69;strictGate='NOT_INVOKED_EMPTY_OUTPUT'};stages=$reports;sourceScopesRemainSeparate=$true}
$final=Get-Content (Join-Path $evidence '03-frames-strict.json') -Raw|ConvertFrom-Json
if($final.selected -ne 58 -or $final.matched -ne 58 -or $final.mismatched -or $final.unresolved){throw 'Final complete strict result not passing'}
$owners=@(Get-Content (Join-Path $scope 'namespace-owners.txt')|Where-Object{$_})
$derivation=@(Get-Content (Join-Path $evidence 'source-derivation.json') -Raw|ConvertFrom-Json)
$units=@($derivation|Where-Object{$_.owner -in $owners})
$expected=@($units.expectedOriginalEntries|Sort-Object)
$actual=@($final.results.entry|Sort-Object)
if(($expected -join "`n") -cne ($actual -join "`n")){throw 'Final emitted closure differs from every original nested output'}
$ordinary=Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json') -Raw|ConvertFrom-Json
$adapted=Get-Content (Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json') -Raw|ConvertFrom-Json
$overlap=@($actual|Where-Object{$_ -in @($ordinary.ordinary_entries)+@($adapted.cumulative_adapted_entries)})
if($ordinary.ordinary_entries.Count -ne 192 -or $adapted.cumulative_adapted_entries.Count -ne 41 -or $overlap.Count){throw 'Baseline or final dedup failure'}
Save (Join-Path $evidence 'final-baseline-dedup.json') @{ordinaryCount=192;adaptedCount=41;manualOrdinaryResultEventIncluded=$true;finalNewOrdinary=@();finalNewAdapted=$actual;overlaps=$overlap;newDistinctAdapted=58;source='Fifth-cycle sealed ledgers only; concurrent sixth-cycle work excluded'}
$closures=@(foreach($u in $units){$entries=@($u.expectedOriginalEntries);$results=@($final.results|Where-Object{$_.entry -in $entries});if($results.Count -ne $entries.Count -or @($results|Where-Object{$_.status -ne 'MATCH'}).Count){throw 'Incomplete source unit'};@{sourceOwner=$u.owner;source=$u.candidate;sourceSha256=Hash (Join-Path $root $u.candidate);expectedOriginalEntries=$entries;emittedEntries=@($results.entry);allSelectedOutputsMatch=$true;sourceUnitComplete=$true;independentClassOnlyClaim=$false}})
Save (Join-Path $evidence 'closure-report.json') @{sourceUnits=53;classes=58;extraNestedOutputs=5;allOriginalGeneratedSiblingsIncluded=$true;everyEmittedSelectedClassCompared=$true;completeUnits=$closures;limits='Source units compile against original binary dependencies in a declared compiler namespace view plus real Lombok. This is not whole-client source/dependency closure, linking, JVM verification or runtime proof.'}
$commandFiles=@(Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json'|Sort-Object Name)
$invocations=@(foreach($f in $commandFiles){$stem=$f.Name -replace '-command.json$','';$c=Get-Content $f.FullName -Raw|ConvertFrom-Json;$resultPath=Join-Path $evidence "$stem-result.json";if(!(Test-Path $resultPath)){throw 'Uncertain invocation result'};$r=Get-Content $resultPath -Raw|ConvertFrom-Json;@{id=$stem;kind=if($stem -match '^(01-raw-payloads|02-source-representation|03-new-scope)-compile$'){'TARGET_COMPILER'}elseif($stem -like 'build-*'){'TOOL_COMPILER'}elseif($stem -like '*-strict'){'UNCHANGED_STRICT_GATE'}else{'TOOL_OR_VERSION'};command=Rel $f.FullName;commandSha256=Hash $f.FullName;result=Rel $resultPath;resultSha256=Hash $resultPath;executable=$c.executable;executableSha256=$c.sha256;arguments=$c.arguments;workingDirectory=$c.workingDirectory;exitCode=$r.exitCode;stdout=Rel (Join-Path $evidence "$stem-stdout.log");stdoutSha256=$r.stdoutSha256;stderr=Rel (Join-Path $evidence "$stem-stderr.log");stderrSha256=$r.stderrSha256}})
$target=@($invocations|Where-Object{$_.kind -eq 'TARGET_COMPILER'});if($target.Count -ne 3){throw 'Target compile budget mismatch'}
Save (Join-Path $evidence 'invocations.json') @{count=$invocations.Count;targetCompilerCount=3;targetCompilerBudget=3;optionalFinalSubsetCompilerCount=0;optionalFinalSubsetBudget=1;optionalFinalSubsetNotNeeded='The complete third source configuration passes after disclosed candidate-only adaptation; no failed source unit needs a smaller passing recompilation';invocations=$invocations;wrapperPreparationFailures='workflow-recoveries.json; no successful target/compiler/strict/transformation replay'}
foreach($stage in @('01-raw-payloads','02-source-representation','03-new-scope','03-types','03-frames')){
 $dir=switch($stage){'03-types'{Join-Path $build '03-types/classes'};'03-frames'{Join-Path $build '03-frames'};default{Join-Path $build "$stage/classes"}}
 $files=@(Get-ChildItem -LiteralPath $dir -File -Recurse -Filter '*.class'|Sort-Object FullName|ForEach-Object{@{entry=[IO.Path]::GetRelativePath($dir,$_.FullName).Replace('\','/');path=$_.FullName}})
 MakeArchive "$stage-classes.zip" $files "EVERY_EMITTED_SELECTED_CLASS; empty failed scope retained when count is zero"
}
MakeArchive 'tool-classes.zip' @(Get-ChildItem -LiteralPath $tools -Recurse -File|Sort-Object FullName|ForEach-Object{@{entry=[IO.Path]::GetRelativePath($tools,$_.FullName).Replace('\','/');path=$_.FullName}}) 'ACTUAL_COMPILED_TOOL_BYTES; all nested tool outputs retained'
MakeArchive 'strict-full-reports.zip' @($stages|ForEach-Object{@{entry="$_-strict-full.json";path=Join-Path $build "$_-strict-full.json"}}) 'UNABRIDGED_UNCHANGED_ORACLE_REPORTS including full original-only inventories'
foreach($stage in @('01-raw-payloads','02-source-representation','03-new-scope')){
 $inputs=Get-Content (Join-Path $evidence "$stage-inputs.json") -Raw|ConvertFrom-Json
 $files=@(foreach($s in $inputs.sources){$p=Join-Path $root $s.path;if((Hash $p) -ne $s.sha256){$owner=($s.path -split '/sources/',2)[1] -replace '\.java$','';$p=Join-Path $evidence "source-v1/$owner.java"};if((Hash $p) -ne $s.sha256){throw 'Historical source bytes unavailable'};@{entry=($s.path -split '/sources/',2)[1];path=$p}})
 MakeArchive "$stage-sources.zip" $files 'EXACT_COMPLETE_SOURCE_SCOPE_AS_CONSUMED_BY_THIS_COMPILER_INVOCATION'
}
$preflight=Get-Content (Join-Path $evidence 'original-preflight.json') -Raw|ConvertFrom-Json
$z=[IO.Compression.ZipFile]::OpenRead($jar);$out=Join-Path $evidence 'original-preflight-classes.zip';$a=[IO.Compression.ZipFile]::Open($out,[IO.Compression.ZipArchiveMode]::Create);$pins=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
try{foreach($c in @($preflight.sourceUnits.allOriginalClasses)){$pins.Add($c.entry,$c.sha256);$b=EntryBytes ($z.GetEntry($c.entry));if((ByteHash $b) -ne $c.sha256){throw 'Original preflight bytes drifted'};$e=$a.CreateEntry($c.entry,[IO.Compression.CompressionLevel]::Optimal);$s=$e.Open();try{$s.Write($b,0,$b.Length)}finally{$s.Dispose()}}}finally{$a.Dispose();$z.Dispose()}
VerifyArchive $out $pins 'ORIGINAL_INSPECTION_WITNESSES_ONLY; never used as generated candidate output or transformation input'
$viewAudit=Get-Content (Join-Path $evidence 'namespace-view/audit.jsonl')|ForEach-Object{$_|ConvertFrom-Json}|Where-Object{$_.status -eq 'TRANSFORMED'}
$viewPins=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal);foreach($a in $viewAudit){$viewPins.Add($a.outputEntry,$a.outputSha256)}
$viewArchive=Join-Path $evidence 'namespace-view-classes.zip';Copy-Item -LiteralPath (Join-Path $build 'namespace-view/view.jar') -Destination $viewArchive
VerifyArchive $viewArchive $viewPins 'COMPLETE_17432_CLASS_COMPILER_VIEW; identical bytes to actual lookup JAR, not selected recovery gains'
Save (Join-Path $evidence 'archives.json') @{archiveCount=$archiveRows.Count;allSafeNamesAndUniqueEntriesChecked=$true;allWrittenEntryBytesReadBackAndCompared=$true;archives=$archiveRows.ToArray()}
$b=Get-Content (Join-Path $evidence '03-frames-bytecode.json') -Raw|ConvertFrom-Json
$frames=Get-Content (Join-Path $evidence '03-frames-report.json') -Raw|ConvertFrom-Json
$types=Get-Content (Join-Path $evidence '03-inverse-types/summary.json') -Raw|ConvertFrom-Json
$view=Get-Content (Join-Path $evidence 'namespace-view/summary.json') -Raw|ConvertFrom-Json
if($view.classEntries -ne 17432 -or $view.omittedClassEntries -ne 0 -or $types.inverseTypeMapVisits -ne 0){throw 'Unexpected namespace scope'}
if(@($b.results|Where-Object{$_.strictParserSupplement.allDifferenceCount -ne 0}).Count){throw 'Bytecode supplement reports residual differences'}
$facts=($b.results.strictParserSupplement.equalFacts|Measure-Object -Sum).Sum
$methods=(@($b.results.originalSnapshot.methods)).Count
$changed=@($frames.classes|Where-Object{$_.changed_frames -gt 0})
Save (Join-Path $evidence 'bytecode-justification.json') @{strictPhysicalClasses=58;originalPhysicalMethods=$methods;equalStrictFacts=$facts;residualStrictFacts=0;originalWitnesses='original-preflight.json and original-preflight-classes.zip';allPhysicalMethodsAndInstructions='03-frames-bytecode.json; original and candidate snapshots plus complete strict facts';sourceRepresentationRepairs='source-changes.json: two nested declaration-order changes only, plus disclosed newline formatting';compilerView=@{aliases=6;originalClassesRetained=17432;omittedClasses=0;visibilityChanges=0;config='namespace-config.json';fullAudit='namespace-view/audit.jsonl'};inverseTypes=@{inverseTypeMapVisits=0;allInverseForwardCanonicalIdentity=$types.allInverseForwardCanonicalIdentity;asmReserializationChangesBytes=$types.byteChangedClasses;originalRead=$types.originalJarRead};frameAdaptation=@{changedClasses=$changed.Count;unchangedClasses=58-$changed.Count;changedFrames=($changed.changed_frames|Measure-Object -Sum).Sum;prunedSlots=($changed.pruned_slots|Measure-Object -Sum).Sum;allClassesIdempotent=(@($frames.classes|Where-Object{!$_.idempotent}).Count -eq 0);onlyStackmapBytesAndLengthsChanged=(@($frames.classes|Where-Object{!$_.only_stackmap_attribute_bytes_and_lengths_changed}).Count -eq 0);uniformEncoding='compact';originalCodeOrFramesConsulted=$false;computeFramesOrMaxs=$false};ordinaryGain=0;adaptedGain=58;limits='No original source-text identity, target class loading/execution, JVM verification, linking, runtime behavior or whole-client equivalence is established.'}
$manifestDir=Join-Path $scope 'manifests';New-Item -ItemType Directory -Path $manifestDir|Out-Null
Save (Join-Path $manifestDir 'payload-closure.json') @{schema='events-payload-v6-adapted-source-closure-v1';registeredOrdinaryBatch=$false;reason='All outputs consume the declared compiler-only namespace view and remain classified adapted, including those with identity inverse mappings';release=17;compiler=@{executable=$javac;sha256=Hash $javac;jdkModulesSha256=Hash (Join-Path $jdkroot 'lib/modules');version='17.0.19+10'};sourceRoot=Rel (Join-Path $scope 'sources');sources=@($closures|ForEach-Object{@{path=$_.source;sha256=$_.sourceSha256;outputs=$_.emittedEntries}});compileReceipt='evidence/03-new-scope-inputs.json';originalJar=@{path='lunar-original.jar';sha256=Hash $jar};lombok=@{path=Rel $lombok;sha256=Hash $lombok;annotationProcessing='DISABLED (-proc:none); real Generated annotation class only'};compilerLookupView=@{durableArchive='evidence/namespace-view-classes.zip';sha256=Hash $viewArchive;config='namespace-config.json';buildCommand='evidence/namespace-view-command.json'};pipeline=@('exact complete selected source units; two documented nested declaration-order repairs','actual JDK17 javac against complete compiler namespace view and real Lombok','unchanged CompilationNamespaceView inverse, zero type remap visits and canonical inverse-forward check','unchanged PruneDeadFrameLocals compact policy over every emitted class','independent unchanged RecoveredClassVerifier complete selected scope');allOutputs=$actual;finalReport='evidence/03-frames-strict.json';finalClasses='evidence/03-frames-classes.zip';newOrdinaryEntries=@();newAdaptedEntries=$actual}
Save (Join-Path $evidence 'final-result.json') @{scope='events-payload-v6';status='COMPLETE_ADAPTED_SOURCE_CLOSURE';ordinaryNew=0;adaptedNew=58;completeSourceUnits=53;selected=58;matched=58;mismatched=0;unresolved=0;targetCompilerInvocations=3;optionalFinalSubsetCompilerInvocations=0;baseline=@{ordinary=192;adapted=41;union=233;manualOrdinaryIncluded=$true};newOrdinaryEntries=@();newAdaptedEntries=$actual;compileExits=@(1,0,0);strictStageResults=@($reports|ForEach-Object{@{stage=$_.stage;selected=$_.selected;match=$_.matched;mismatch=$_.mismatched;unresolved=$_.unresolved}});sourceClosureLimits='53 complete Java units and all five nested outputs compile against original binary dependencies plus real Lombok through disclosed namespace view. Eight external-type units from the failed initial scope remain outside the passing source closure. Other discovered larger/dependent/input enum scopes remain unselected. No bus/controller or annotation/Record-only retry.';toolPreparationFailures='See workflow-recoveries.json and exact compiler/tool command/result/stdout/stderr receipts';newRegisteredOrdinaryManifest=$null;ownedAdaptedManifest='manifests/payload-closure.json';targetClassesLoadedOrExecuted=$false}
Save (Join-Path $evidence 'build-artifact-inventory.json') @{root=Rel $build;files=@(Get-ChildItem -LiteralPath $build -Recurse -File|Sort-Object FullName|ForEach-Object{@{path=Rel $_.FullName;sha256=Hash $_.FullName;bytes=$_.Length}});cleanup='NONE: all failed scopes, selected emitted bytes, generated tool classes, reports and namespace outputs retained'}
Write-Host "Finalized: $($invocations.Count) recorded child invocations; $($archiveRows.Count) verified archives; 58 adapted classes / 53 source units; $facts equal facts / $methods physical methods"
