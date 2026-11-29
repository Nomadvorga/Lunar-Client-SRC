param([ValidatePattern('^[a-z0-9][a-z0-9-]*$')][string]$Run='alias-run-01')
$ErrorActionPreference='Stop'
$workspace=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../../..'))
Set-Location $workspace
$scope='decompiled/roundtrip-candidates/fps-v2/alias-experiment'
$evidence=$scope+'/evidence/'+$Run
$build='fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/'+$Run
function Hash([string]$p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function FileRecord([string]$p){[ordered]@{path=$p.Replace('\','/');sha256=(Hash $p);bytes=(Get-Item -LiteralPath $p).Length}}
function SaveJson([string]$p,$v){$v | ConvertTo-Json -Depth 60 | Set-Content -LiteralPath $p -Encoding utf8NoBOM}
$summary=Get-Content -LiteralPath ($evidence+'/summary.json') -Raw | ConvertFrom-Json
$raw=Get-Content -LiteralPath ($evidence+'/raw-02-strict.json') -Raw | ConvertFrom-Json
$restored=Get-Content -LiteralPath ($evidence+'/restored-02-strict.json') -Raw | ConvertFrom-Json
$rawFull=Get-Content -LiteralPath ($evidence+'/inspection/raw-all-differences.json') -Raw | ConvertFrom-Json
$restoredFull=Get-Content -LiteralPath ($evidence+'/inspection/restored-all-differences.json') -Raw | ConvertFrom-Json
$restoreProof=Get-Content -LiteralPath ($evidence+'/restore-02/restored-classes.json') -Raw | ConvertFrom-Json
$viewProof=Get-Content -LiteralPath ($evidence+'/view/view-summary.json') -Raw | ConvertFrom-Json
$flagProof=@(Get-Content -LiteralPath ($evidence+'/view/flag-changes.json') -Raw | ConvertFrom-Json)
$viewRows=0;$mappedRows=0;$flagChanges=0
foreach($line in [IO.File]::ReadLines((Join-Path $workspace ($evidence+'/view/view-classes.jsonl')))){
    $r=$line | ConvertFrom-Json;$viewRows++
    if(-not $r.inverseNormalizedIdentity){throw 'Noninvertible compile-view row'}
    if($r.typeMapVisits -gt 0){$mappedRows++}
    $flagChanges+=@($r.flagChanges).Count
}
if($viewRows -ne 17432 -or $mappedRows -ne 528 -or $flagChanges -ne 1 -or $flagProof.Count -ne 1){throw 'View audit counts drifted'}
if($flagProof[0].before -ne 4097 -or $flagProof[0].after -ne 1){throw 'Unauthorized flag evidence'}
$zip=[IO.Compression.ZipFile]::OpenRead((Join-Path $workspace ($build+'/compile-view.jar')))
try{if($zip.Entries.Count -ne $viewRows -or @($zip.Entries | Where-Object {-not $_.FullName.EndsWith('.class')}).Count -ne 0){throw 'View is not the recorded class-only archive'}}finally{$zip.Dispose()}
if((Hash ($build+'/compile-view.jar')) -ne $viewProof.viewJarSha256){throw 'View JAR hash changed'}
foreach($kind in @('raw','restored')){
    $classes=@(Get-ChildItem -LiteralPath ($build+'/'+$kind+'-classes-02') -Recurse -File -Filter '*.class')
    $strict=if($kind -eq 'raw'){$raw}else{$restored}
    if($classes.Count -ne 1 -or $strict.selected -ne $classes.Count -or $strict.results.Count -ne $classes.Count){throw 'Not all emitted classes were compared'}
    if((Hash $classes[0].FullName) -ne $strict.results[0].recompiled_sha256){throw 'Compared class hash differs'}
}
if(@(Get-ChildItem -LiteralPath ($build+'/raw-classes') -Recurse -File -Filter '*.class').Count -ne 0){throw 'First source trial unexpectedly emitted a class'}

# Report-only correlation by suffix; never rename any class or method or alter
# either oracle result. This explains the residual mismatch beyond its 40-fact cap.
$oldPrefix='method/["CHHOCHRCRRORIOIHOOCCCHIHRIHROC","(Z)Ljava/lang/String;"]/'
$newPrefix='method/["lambda$new$0","(Z)Ljava/lang/String;"]/'
$oldFacts=@{};$newFacts=@{};$other=[Collections.Generic.List[object]]::new()
foreach($d in $restoredFull.results[0].allDifferences){
    if($d.fact.StartsWith($oldPrefix)){$oldFacts[$d.fact.Substring($oldPrefix.Length)]=$d.original}
    elseif($d.fact.StartsWith($newPrefix)){$newFacts[$d.fact.Substring($newPrefix.Length)]=$d.recompiled}
    else{$other.Add($d)}
}
$suffixes=@($oldFacts.Keys)+@($newFacts.Keys) | Sort-Object -Unique
$correlation=foreach($suffix in $suffixes){[ordered]@{factSuffix=$suffix;original=$oldFacts[$suffix];generated=$newFacts[$suffix];equal=($oldFacts[$suffix] -ceq $newFacts[$suffix])}}
$instructionFacts=@($correlation | Where-Object {$_.factSuffix.StartsWith('Code/instruction/')})
$correlationDifferences=@($correlation | Where-Object {-not $_.equal})
if($oldFacts.Count -ne 27 -or $newFacts.Count -ne 27 -or $other.Count -ne 2 -or $instructionFacts.Count -ne 23 -or @($instructionFacts | Where-Object {-not $_.equal}).Count -ne 0){throw 'Unexpected restored fact distribution'}
SaveJson ($evidence+'/callback-correlation-readonly.json') ([ordered]@{role='Read-only explanation only; actual methods remain differently named and oracle MISMATCH remains unchanged';methodNamesChanged=$false;originalMethod='CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String;';generatedMethod='lambda$new$0(Z)Ljava/lang/String;';sameInstructionFacts=23;originalCallbackFacts=27;generatedCallbackFacts=27;differencesBetweenCorrespondingFactSuffixes=$correlationDifferences;outsideCallbackDifferences=@($other);allCorrespondingFacts=@($correlation)})

$preserved=Get-Content -LiteralPath ($scope+'/evidence/preserved-v2-before.json') -Raw | ConvertFrom-Json
$preservation=foreach($p in $preserved){$sha=Hash $p.path;if($sha -ne $p.sha256){throw ('Preexisting v2 file changed: '+$p.path)};[ordered]@{path=$p.path;sha256=$sha;unchanged=$true}}
SaveJson ($evidence+'/preservation-final.json') @($preservation)
$inputs=Get-Content -LiteralPath ($evidence+'/inputs.json') -Raw | ConvertFrom-Json
foreach($p in $inputs){if((Hash $p.path) -ne $p.sha256){throw ('Measured pipeline input changed: '+$p.path)}}
$allInputs=@($inputs | ForEach-Object path)+@(($scope+'/reproduce.ps1'),($scope+'/inspect.ps1'),($scope+'/finalize-evidence.ps1'),($scope+'/tools/FullStrictFacts.java'))
$source1=Get-Content -LiteralPath ($evidence+'/source-change.json') -Raw | ConvertFrom-Json
$source2=Get-Content -LiteralPath ($evidence+'/source-change-02.json') -Raw | ConvertFrom-Json
$allInputs+=@($source1.aliasSource.path,$source2.aliasSource.path)
SaveJson ($evidence+'/inputs-final.json') @($allInputs | Sort-Object -Unique | ForEach-Object {FileRecord $_})
SaveJson ($evidence+'/build-outputs-final.json') @(Get-ChildItem -LiteralPath $build -Recurse -File | ForEach-Object {FileRecord $_.FullName})
$firstResult=Get-Content -LiteralPath ($evidence+'/05-source-compile-result.json') -Raw | ConvertFrom-Json
$secondResult=Get-Content -LiteralPath ($evidence+'/05-source-compile-02-result.json') -Raw | ConvertFrom-Json
$firstError=[IO.File]::ReadAllText((Join-Path $workspace ($evidence+'/05-source-compile-stderr.log')))
$secondError=[IO.File]::ReadAllText((Join-Path $workspace ($evidence+'/05-source-compile-02-stderr.log')))
$record=[ordered]@{
    schema='fps-alias-compiler-adaptation-evidence-v1';status='COMPILE_SUCCESS_RESTORED_STRICT_MISMATCH';plainOriginalNameJavacMatchClaim=$false;sourceExperimentsUsed=2;sourceExperimentLimit=3
    originalJarSha256=$summary.originalJarSha256;oracle=$summary.oracle;view=$summary.viewJar;viewAudit=$viewProof;exhaustiveClassHashRows=$viewRows;exhaustiveChangedFlags=$flagProof
    classfileTypeRemappingUsed=$true;originalClassfilesPatchedInPlace=$false;compileViewSyntheticBitCleared=$true;workerRewriteFalseScope='OriginalSourceCompiler itself does not rewrite bytes; it reads the explicitly transformed compile view. The separate helper performs the authorized type remapping and sole view-only flag change.'
    sourceExperiments=@(
        [ordered]@{id=1;source=$source1.aliasSource;compileExit=$firstResult.exitCode;errors=1;emitted=0;compared=0;status='COMPILE_FAILED';differences=$null;exactDiagnostics=$firstError},
        [ordered]@{id=2;source=$source2.aliasSource;compileExit=$secondResult.exitCode;errors=0;emitted=1;rawCompared=1;restoredCompared=1;status='COMPILE_SUCCESS_RESTORED_STRICT_MISMATCH';exactDiagnostics=$secondError;arrayJustification=$source2.arrayJustification}
    )
    rawOracle=[ordered]@{selected=$raw.selected;matched=$raw.matched;mismatched=$raw.mismatched;unresolved=$raw.unresolved;originalOnlyCount=$raw.original_only_count;retainedStrictDifferences=$raw.results[0].differences.Count;fullSameParserDifferences=$rawFull.results[0].allDifferenceCount;results=$raw.results}
    restoredOracle=[ordered]@{selected=$restored.selected;matched=$restored.matched;mismatched=$restored.mismatched;unresolved=$restored.unresolved;originalOnlyCount=$restored.original_only_count;retainedStrictDifferences=$restored.results[0].differences.Count;fullSameParserDifferences=$restoredFull.results[0].allDifferenceCount;results=$restored.results}
    generatedClassHashesAndMetadata=@($restoreProof)
    residualExplanation=[ordered]@{missingOriginalCallbackFacts=$oldFacts.Count;extraGeneratedCallbackFacts=$newFacts.Count;bootstrapAndInvokeDynamicDifferences=$other.Count;allDifferencesAccountedFor=($oldFacts.Count+$newFacts.Count+$other.Count);callbackInstructionFactsEqual=23;callbackSuffixDifferences=$correlationDifferences;runtimeEquivalenceClaim=$false}
    allPreexistingV2FilesUnchanged=$true;preservedFileCount=$preserved.Count;runtimeUsesCompileView=$false;newCentralManifestRegistered=$false;targetClassesLoadedOrExecuted=$false
    limits=@('This is a separate compiler adaptation proof; the original v2 manifest still has its recorded three-error failure.','The successful second alias source also makes the bytecode-proven single-element settings array explicit to choose the exact original overload.','The view changes one type binding and one exact synthetic flag; every other serialized class property is checked through its inverse.','All 17,432 view class hashes and original entry hashes are retained, not merely a selected subset.','Every emitted raw and restored class was compared by the same unchanged oracle. Its original bounded reports are retained; a read-only helper exports all differing facts through that exact unchanged parser without modifying decisions or target bytes.','No method renaming, frame/original-code copying, dependency stubs, runtime alias output, network, Git, shared edits, or new agents.')
}
SaveJson ($evidence+'/pipeline-evidence.json') $record
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -File | Where-Object {$_.Name -ne 'artifact-inventory.json'})
SaveJson ($scope+'/evidence/artifact-inventory.json') @($files | ForEach-Object {FileRecord $_.FullName})
Write-Output ('Verified: experiments=2; compile=0; raw 1/0 matches; restored 1/0 matches; full differences 62/56; preserved v2 files='+$preserved.Count)
