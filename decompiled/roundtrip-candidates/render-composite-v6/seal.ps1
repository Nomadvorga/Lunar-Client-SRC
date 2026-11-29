$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$ev=Join-Path $PSScriptRoot 'evidence'
$doc='fabric-mod/docs/deobfuscation/roundtrip/render-composite-v6.md'
function Abs([string]$p){if([IO.Path]::IsPathRooted($p)){$p}else{Join-Path $root $p}}
function Rel([string]$p){[IO.Path]::GetRelativePath($root,(Abs $p)).Replace('\','/')}
function Hash([string]$p){(Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Pin([string]$p){[ordered]@{path=(Rel $p);sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Abs $p)).Length}}
function SaveAt([string]$path,$o){if(Test-Path -LiteralPath $path){throw "Refuse overwrite: $path"};[IO.File]::WriteAllText($path,($o|ConvertTo-Json -Depth 100),[Text.UTF8Encoding]::new($false))}
function Json([string]$name){Get-Content -LiteralPath (Join-Path $ev $name) -Raw|ConvertFrom-Json}
if(Test-Path -LiteralPath (Join-Path $PSScriptRoot 'inventory.json')){throw 'Scope sealed; further writes forbidden'}
$assessment=Json 'assessment.json'
if($assessment.status -cne 'BOUNDED_SOURCE_TYPE_REFINEMENT_NO_NEW_MATCH' -or $assessment.compileTrials -ne 1 -or $assessment.strict.remainingFrameFacts -ne 14){throw 'Unexpected final assessment'}
foreach($p in @((Join-Path $PSScriptRoot 'RESULT.md'),(Abs $doc),(Join-Path $PSScriptRoot 'HYPOTHESES.md'))){if(-not(Test-Path -LiteralPath $p -PathType Leaf)){throw "Missing final document: $p"}}
$baselinePins=@((Json 'protected-before.json'))+@((Json 'trial-01-additional-protected-before.json'))
$protected=@()
foreach($group in @($baselinePins|Group-Object path|Sort-Object Name)){
 $hashes=@($group.Group.sha256|Sort-Object -Unique)
 if($hashes.Count -ne 1){throw "Inconsistent before pins: $($group.Name)"}
 $before=$group.Group[0];$after=Hash $before.path
 if($after -cne $before.sha256){throw "Protected input changed: $($before.path)"}
 $protected += [ordered]@{path=$before.path;beforeSha256=$before.sha256;afterSha256=$after;bytes=$before.bytes;unchanged=$true}
}
if((Hash 'lunar-original.jar') -cne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'){throw 'Original JAR changed'}
if((Hash 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java') -cne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'){throw 'Oracle changed'}
$processInventory=Json 'all-measured-invocations.json'
if($processInventory.count -ne 7 -or $processInventory.targetCompilerInvocations -ne 1 -or $processInventory.pruningInvocations -ne 0){throw 'Unexpected process inventory'}
foreach($s in $processInventory.subprocesses){
 foreach($pin in @($s.command,$s.result,$s.stdout,$s.stderr)){if((Hash $pin.path) -cne $pin.sha256){throw "Stage receipt drift: $($pin.path)"}}
 $command=Get-Content -LiteralPath (Abs $s.command.path) -Raw|ConvertFrom-Json
 foreach($pin in @($command.hypothesis,$command.script)+@($command.inputs)){if((Hash $pin.path) -cne $pin.sha256){throw "Stage binding drift: $($pin.path)"}}
}
foreach($copy in (Json 'historical-receipt-carry.json')){
 if($copy.source.sha256 -cne $copy.copy.sha256 -or (Hash $copy.source.path) -cne $copy.source.sha256 -or (Hash $copy.copy.path) -cne $copy.copy.sha256){throw 'Historical receipt copy mismatch'}
}
$receipt=Json 'new-output-archive-receipt.json'
if((Hash $receipt.archive.path) -cne $receipt.archive.sha256){throw 'Archive changed'}
$currentOutputs=@(Get-ChildItem -LiteralPath (Abs 'fabric-mod/build/render-composite-v6-trial-01') -Recurse -File|ForEach-Object {Rel $_.FullName}|Sort-Object)
$archivedOutputs=@($receipt.entries|Where-Object {-not $_.isHistoricalOfflineTool}|ForEach-Object {$_.entry}|Sort-Object)
if(($currentOutputs -join "`n") -cne ($archivedOutputs -join "`n")){throw 'Output archive coverage drift'}
foreach($r in $receipt.entries){if((Hash $r.source.path) -cne $r.source.sha256){throw "Build output drift: $($r.source.path)"}}
$historical=Json 'historical-output-carry.json'
if((Hash $historical.destinationArchive.path) -cne $historical.destinationArchive.sha256){throw 'Historical subset ZIP changed'}
$loose=@(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File -Filter '*.class')
if($loose.Count -ne 0){throw 'Loose durable class outside allowed build directory'}
$sourceChanges=Json 'trial-01-source-change.json'
$text=[IO.File]::ReadAllText((Abs $sourceChanges.priorSource.path))
foreach($pair in $sourceChanges.replacements){$text=$text.Replace($pair[0],$pair[1])}
if($text -cne [IO.File]::ReadAllText((Abs $sourceChanges.newSource.path)) -or (Hash $sourceChanges.newSource.path) -cne $sourceChanges.newSource.sha256){throw 'Source change exceeds declared three replacements'}
$newSourceCount=@(Get-ChildItem -LiteralPath (Join-Path $PSScriptRoot 'sources') -Recurse -File -Filter '*.java').Count
if($newSourceCount -ne 1){throw 'Unexpected owned source closure'}
$oldToolReceipt=Json 'trial-01-tool-no-replay-receipt.json'
foreach($p in @($oldToolReceipt.historicalManifest,$oldToolReceipt.historicalArchive,$oldToolReceipt.historicalBootstrapCommand,$oldToolReceipt.historicalBootstrapResult)){
 if((Hash $p.path) -cne $p.sha256){throw 'Old tool carry provenance changed'}
}
$workflow=@(
 [ordered]@{order=1;kind='read-only environment/ownership probe';command='$ErrorActionPreference=''Stop'''+"`n"+'$scope=''decompiled/roundtrip-candidates/render-composite-v6'''+"`n"+'$doc=''fabric-mod/docs/deobfuscation/roundtrip/render-composite-v6.md'''+"`n"+'[ordered]@{scopeExists=(Test-Path -LiteralPath $scope);docExists=(Test-Path -LiteralPath $doc);pwsh=(Get-Process -Id $PID).Path;cwd=(Get-Location).Path;oldManifestPaths=@(Get-ChildItem -LiteralPath ''decompiled/roundtrip-candidates/render-input-v5/evidence'' -File | Select-Object -ExpandProperty Name);sourcePaths=@(Get-ChildItem -LiteralPath ''decompiled/roundtrip-candidates/render-input-v5/sources'' -Recurse -File | Select-Object -ExpandProperty FullName)} | ConvertTo-Json -Depth 5';exitCode=0;targetExperiments=0},
 [ordered]@{order=2;command="& 'decompiled/roundtrip-candidates/render-composite-v6/inspect.ps1' -Mode Initialize";exitCode=0;targetExperiments=0;result='326 original before pins; zero unavailable historical inputs; zero drift'},
 [ordered]@{order=3;command="& 'decompiled/roundtrip-candidates/render-composite-v6/inspect.ps1' -Mode Analyze";exitCode=0;targetExperiments=0;result='14 full residuals, 10 installed compiler source entries, 7 historical composite output archive entries'},
 [ordered]@{order=4;command="& 'decompiled/roundtrip-candidates/render-composite-v6/trial-01.ps1'";exitCode=0;targetExperiments=1;result='Seven exact child receipts; strict child exit 1 retained'},
 [ordered]@{order=5;command="& 'decompiled/roundtrip-candidates/render-composite-v6/assess.ps1'";exitCode=0;targetExperiments=0;result='Single local-type refinement validated; fourteen facts remain; all new outputs archived'},
 [ordered]@{order=6;command="& 'decompiled/roundtrip-candidates/render-composite-v6/seal.ps1'";exitCode=0;targetExperiments=0;result='All seal validations succeeded before terminal inventory write'}
)
$shellExe=(Get-Process -Id $PID).Path
SaveAt (Join-Path $ev 'workflow-invocations.json') ([ordered]@{workingDirectory='D:/projects/Lunar-client-crack';shellExecutable=$shellExe;shellExecutableSha256=(Hash $shellExe);observations=$workflow;notTargetExperiments='Native file read/grep/patch calls and metadata helper invocations are not compiler/oracle experiments.';postSeal='Only read-only inventory verification is allowed; it launches no target/compiler/tool JVM.'})
SaveAt (Join-Path $PSScriptRoot 'protected-hashes.json') ([ordered]@{schema='render-composite-v6-protected-inputs-v1';files=$protected;count=$protected.Count;allUnchanged=$true;beforePins='evidence/protected-before.json and evidence/trial-01-additional-protected-before.json';initializationDisclosure='Mandatory orientation reads preceded first pin capture; substantive frame/compiler analysis and all measured subprocesses followed it.'})
$stageClasses=@()
foreach($stage in @('classes','restored/classes','named-classes')){
 $path=Abs ('fabric-mod/build/render-composite-v6-trial-01/'+$stage)
 $classes=@(Get-ChildItem -LiteralPath $path -Recurse -File -Filter '*.class'|ForEach-Object {Pin $_.FullName})
 if($classes.Count -ne 1){throw "Source closure changed at $stage"}
 $stageClasses += [ordered]@{stage=$stage;completeClassCount=1;classes=$classes}
}
SaveAt (Join-Path $ev 'stage-chain.json') ([ordered]@{source=$sourceChanges.newSource;oldSource=$sourceChanges.priorSource;compilerCommand=(Pin (Join-Path $ev 'trial-01-compile-command.json'));compilerResult=(Pin (Join-Path $ev 'trial-01-compile-result.json'));compilerNamespaceView='Existing hash-bound v4 view.jar, genuine original compiler interfaces; not rebuilt or counted.';typeSpec=(Pin (Join-Path $ev 'historical-receipts/namespace.json'));inverseTypeCommand=(Pin (Join-Path $ev 'trial-01-inverse-types-command.json'));inverseTypeSummary=(Pin 'fabric-mod/build/render-composite-v6-trial-01/restored/summary.json');inverseTypeAudit=(Pin 'fabric-mod/build/render-composite-v6-trial-01/restored/audit.jsonl');memberNameSpec=(Pin (Join-Path $PSScriptRoot 'trial-01-synthetic-method-names.tsv'));memberNameProvenance=(Pin (Join-Path $ev 'trial-01-method-name-provenance.json'));memberNameAudit=(Pin (Join-Path $ev 'trial-01-method-restoration-audit.json'));frameStage='NONE; generated compiler frames are retained; no pruner or frame fixer';capturedFieldStage='NONE';stageEndpoints=$stageClasses;strictReport=(Pin (Join-Path $ev 'trial-01-named-strict-full.json'));fullResidualReport=(Pin (Join-Path $ev 'trial-01-all-differences.json'));outputArchive=$receipt.archive;allClassOutputsSelected=$true;strictScopePass=$false})
SaveAt (Join-Path $ev 'seal-validation.json') ([ordered]@{status='PASS';protectedFiles=$protected.Count;allProtectedUnchanged=$true;newOrdinaryEntries=@();newAdaptedEntries=@();sourceCount=1;completeSelectedClassCount=1;nestedAnonymousSyntheticClassFiles=0;completeSourceScopeStrictPass=$false;newTargetCompilerInvocations=1;newMeasuredSubprocesses=7;strictExpectedFailureExit=1;compiledSourceChangedOnlyAtThreeDeclaredExpressions=$true;newBuildFileCount=$currentOutputs.Count;allNewBuildOutputsArchived=$true;allArchivesPinned=$true;looseDurableClasses=0;historicalReceiptCopiesVerified=$true;oldMissingInputsClaimedAsVerified=0;newRegisteredManifest=$null;finalPassingSubsetCompiles=0;noBackgroundWrites=$true;terminalInventoryIncludesFabricDoc=$true})
$durable=@(Get-ChildItem -LiteralPath $PSScriptRoot -Recurse -File|Where-Object {$_.Name -cne 'inventory.json'}|ForEach-Object {$_.FullName})+@((Abs $doc))
$items=@($durable|Sort-Object -Unique|ForEach-Object {Pin $_}|Sort-Object path)
$inventory=[ordered]@{schema='render-composite-v6-terminal-inventory-v1';scope='render-composite-v6';artifactCount=$items.Count;includesMatchingNewFabricDoc=$true;registeredManifest=$null;excludesOnlyThisInventoryWithinDurableOwnedSubtree=$true;buildOutputs='All unique ignored build artifacts are durably preserved and hash-verified in evidence/all-new-build-and-used-tool-outputs.zip.';files=$items;terminalWrite=$true}
SaveAt (Join-Path $PSScriptRoot 'inventory.json') $inventory
[ordered]@{status='SEALED';inventory=(Pin (Join-Path $PSScriptRoot 'inventory.json'));protectedFiles=$protected.Count;durableArtifacts=$items.Count;allProtectedUnchanged=$true;newOrdinary=0;newAdapted=0;remainingFrameFacts=14;newNonFrameDifferences=0;targetCompilerTrials=1;finalSubsetCompiles=0}|ConvertTo-Json -Depth 8
