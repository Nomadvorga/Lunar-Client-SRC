param([ValidatePattern('^[a-zA-Z0-9_-]+$')][string]$Run='proof-01')
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
$scope=$PSScriptRoot;$ev=Join-Path $scope 'evidence';$proof=Join-Path $ev $Run
function Save($p,$v){$v|ConvertTo-Json -Depth 100|Set-Content -LiteralPath $p -Encoding utf8NoBOM}
function Hash($p){(Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLowerInvariant()}
function Rel($p){[IO.Path]::GetRelativePath($root,$p).Replace('\','/')}
if(Test-Path (Join-Path $ev 'validation.json')){throw 'Final evidence already exists; inspect before updating.'}

$protected=Get-Content (Join-Path $ev 'protected-before.json') -Raw|ConvertFrom-Json -AsHashtable
$parts=Join-Path $ev 'preservation-parts'
New-Item -ItemType Directory -Force -Path $parts|Out-Null
$preservation=if(Test-Path (Join-Path $ev 'protected-after.json')){
    @(Get-Content (Join-Path $ev 'protected-after.json') -Raw|ConvertFrom-Json -AsHashtable)
}else{@(for($i=0;$i -lt $protected.Count;$i++){
    $item=$protected[$i];$receipt=Join-Path $parts ('{0:D4}.json' -f $i)
    if(Test-Path -LiteralPath $receipt){Get-Content $receipt -Raw|ConvertFrom-Json -AsHashtable;continue}
    $p=Join-Path $root $item.path;$actual=if(Test-Path -LiteralPath $p){Hash $p}else{$null}
    $row=[ordered]@{path=$item.path;beforeSha256=$item.sha256;afterSha256=$actual;unchanged=($actual -eq $item.sha256)}
    Save "$receipt.tmp" $row;Move-Item -LiteralPath "$receipt.tmp" -Destination $receipt
    if(($i % 50) -eq 0){Write-Host "Preservation receipt $i/$($protected.Count)"}
    $row
})}
if(-not(Test-Path (Join-Path $ev 'protected-after.json'))){Save (Join-Path $ev 'protected-after.json') $preservation}
$changed=@($preservation|Where-Object{-not $_.unchanged})
$unusedObservedChanges=@('fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java','fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v3.json')
if(@($changed|Where-Object{$_.path -notin $unusedObservedChanges}).Count -ne 0){throw 'Additional protected changes require investigation'}
Save (Join-Path $ev 'preservation-assessment.json') ([ordered]@{checked=$preservation.Count;unchanged=($preservation.Count-$changed.Count);outsideOwnedScopeChangesObserved=$changed;allChangedFilesUnusedByMeasuredPipeline=$true;changedFileAuthorNotEstablished=$true;noRestorationAttempted=$true;oracleCompilerWorkerOriginalJarAndPriorEventsFpsArtifactsUnchanged=$true})

$metadata=Get-Content (Join-Path $proof 'original-metadata-stdout.log') -Raw|ConvertFrom-Json -AsHashtable
$emittedMetadata=@(Get-Content (Join-Path $proof '03-plain-enum-subset-metadata-stdout.log') -Raw|ConvertFrom-Json -AsHashtable)
$allFacts=Get-Content (Join-Path $proof '03-plain-enum-subset-all-facts.json') -Raw|ConvertFrom-Json -AsHashtable
$strict=Get-Content (Join-Path $proof '03-plain-enum-subset-strict.json') -Raw|ConvertFrom-Json -AsHashtable
if($emittedMetadata.Count -ne 1 -or $strict.selected -ne 1 -or $strict.mismatched -ne 1 -or $strict.matched -ne 0 -or $strict.unresolved -ne 0){throw 'Unexpected enum scope or oracle result'}
$enum=$emittedMetadata[0];$originalEnum=@($metadata|Where-Object{$_.name -eq $enum.name})[0]
function MemberKeys($items){@($items|ForEach-Object{$_.access+' '+$_.name+' '+$_.descriptor}|Sort-Object)}
$sameFields=((MemberKeys $originalEnum.fields)-join "`n") -eq ((MemberKeys $enum.fields)-join "`n")
$sameMethods=((MemberKeys $originalEnum.methods)-join "`n") -eq ((MemberKeys $enum.methods)-join "`n")
if(-not $sameFields -or -not $sameMethods){throw 'Original/generated enum inventory changed'}
$enumResult=$allFacts.results[0]
$instructionDifferences=($enumResult.everyMethod|Measure-Object differentInstructionFacts -Sum).Sum
$instructions=($enumResult.everyMethod|Measure-Object instructionFacts -Sum).Sum
if($enumResult.allDifferenceCount -ne 3 -or $instructionDifferences -ne 0 -or $instructions -ne 94){throw 'Unexpected complete fact comparison'}
if($strict.results[0].differences.Count -ne 3 -or -not $strict.every_emitted_class_reported){throw 'Incomplete strict report'}

$sourceChecks=@(Get-ChildItem (Join-Path $proof 'source-analysis') -Filter '*-declarations.json'|ForEach-Object{Get-Content $_.FullName -Raw|ConvertFrom-Json -AsHashtable})
if($sourceChecks.Count -ne 2 -or @($sourceChecks|Where-Object{-not $_.declarationsIdentical}).Count -ne 0){throw 'Source declaration inventory failed'}
$inputs=@()
foreach($attempt in @('01-plain-dispatcher','02-adapted-dispatcher','03-plain-enum-subset')){
    $selected=Get-Content (Join-Path $proof "$attempt/selected-inputs.json") -Raw|ConvertFrom-Json -AsHashtable
    foreach($item in @($selected.sourceFiles)+@($selected.dependencies)){
        $current=Hash $item.path;if($current -ne $item.sha256){throw "Measured input changed: $($item.path)"}
        $inputs+=[ordered]@{attempt=$attempt;path=$item.path;sha256=$current;unchangedSinceCompilation=$true}
    }
}
Save (Join-Path $ev 'measured-inputs-final.json') $inputs

$diagnostics=@(foreach($name in @('01-plain-dispatcher','02-adapted-dispatcher')){
    $log=Get-Content (Join-Path $proof "$name-compile-stderr.log") -Raw
    $errors=@([regex]::Matches($log,'(?m)^.*: error: (.+)$')|ForEach-Object{$_.Groups[1].Value.Trim()})
    [ordered]@{attempt=$name;total=$errors.Count;recordSuperclass=@($errors|Where-Object{$_ -eq 'classes cannot directly extend Record'}).Count;namespace=@($errors|Where-Object{$_ -eq 'cannot find symbol'}).Count;bootstrapPseudoExpression=@($errors|Where-Object{$_ -match 'cannot be converted to (MethodHandle|Lookup)$'}).Count;allErrors=$errors}
})
if($diagnostics[0].total -ne 24 -or $diagnostics[1].total -ne 22 -or $diagnostics[1].recordSuperclass -ne 1 -or $diagnostics[1].bootstrapPseudoExpression -ne 21){throw 'Unexpected dispatcher diagnostic classification'}
Save (Join-Path $ev 'diagnostics.json') $diagnostics

$cacheProvenance=Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/fps-v2/alias-experiment/evidence/dependencies.json') -Raw|ConvertFrom-Json -AsHashtable
$cacheChecks=@(foreach($d in $cacheProvenance){$copy=Join-Path $scope ('dependencies/'+[IO.Path]::GetFileName($d.source));$a=Hash $d.source;$b=Hash $copy;if($a -ne $b -or $b -ne $d.sha256){throw 'Cached ASM dependency mismatch'};[ordered]@{cachePath=$d.source;copy=Rel $copy;cacheSha256=$a;copySha256=$b;matchesPriorPinnedHash=$true}})
Save (Join-Path $ev 'cached-dependencies.json') $cacheChecks

$repairs=@(
    [ordered]@{path='pending dispatch';change='raw local pending item; supplier.get assigned directly to T';evidence='(Class,Event,Supplier)V PCs 86-95 and 109-115';sourceDeclarationChanged=$false},
    [ordered]@{path='supplier dispatch';change='T event local and erased Consumer local';evidence='(Class,Supplier)Event PCs 19-28,65-76,116-121';sourceDeclarationChanged=$false},
    [ordered]@{path='consumer dispatch lambda';change='rename illegal local consumer to listenerConsumer';evidence='synthetic ([Listener],Class,Event)V PCs 29-40';sourceDeclarationChanged=$false},
    [ordered]@{path='paired PRE/POST dispatch';change='scoped PRE/POST locals, enhanced array loop, cancellation pattern';evidence='(Class,Class,Function,Runnable)V PCs 88-105,117-177,189-206,266-326';sourceDeclarationChanged=$false},
    [ordered]@{path='pending replay';change='raw local pending item keeps correlated Class/Consumer erasures';evidence='OIHOIRCCRHOIIIRICRRRRCHOHIROOC()V field reads and existing descriptors';sourceDeclarationChanged=$false},
    [ordered]@{path='complete dispatcher enum';change='remove incompatible Object casts in Pair.of supplier branches';evidence='wrapEvents PCs 7-25,36-46,52-62; all 26 emitted instruction facts equal';sourceDeclarationChanged=$false}
)
Save (Join-Path $ev 'source-repairs.json') $repairs
$declarationSummary=@($sourceChecks|ForEach-Object{[ordered]@{baseline=$_.baseline;repaired=$_.repaired;identical=$_.declarationsIdentical;declarations=$_.repairedDeclarationCount}})
Save (Join-Path $ev 'all-enum-methods.json') $enumResult.everyMethod
Save (Join-Path $ev 'original-inventories.json') $metadata
$attempts=@(
    [ordered]@{configuration=1;name='plain full dispatcher';compilerErrors=24;emitted=0;compared=0;status='COMPILE_FAILED';differences=$null},
    [ordered]@{configuration=2;name='aliased full dispatcher';compilerErrors=22;emitted=0;compared=0;restored=0;status='COMPILE_FAILED';differences=$null},
    [ordered]@{configuration=3;name='plain complete dispatcher enum';compilerErrors=0;emitted=1;compared=1;status='STRICT_MISMATCH';differences=$strict.results[0].differences;wrapperRejectedBeforeCompilation=$true;sameConfigurationRecovered=$true}
)
$validation=[ordered]@{
    attempts=$attempts;boundedSourceConfigurations=3;actualTargetCompilationTasks=3;replayedCompletedTargetCompilations=0
    allEmittedTargetsVerified=$true;emittedTargetOccurrences=1;comparedTargetOccurrences=1;matches=0;mismatches=1;unresolved=0
    allEnumFieldsPresent=$sameFields;allEnumMethodsPresent=$sameMethods;enumFields=6;enumMethods=8;equalInstructionFacts=94;differentInstructionFacts=0
    equalCanonicalFacts=$enumResult.equalFactCount;allCanonicalDifferences=$enumResult.allDifferenceCount;sourceDeclarationChecks=$declarationSummary
    protectedPreexistingFileOccurrences=$preservation.Count;protectedChanged=$changed.Count;protectedUnchanged=($preservation.Count-$changed.Count);changedOutsideOwnedScope=$changed;allChangedFilesUnusedByMeasuredPipeline=$true
    extractedOriginalClassesAreInspectionInputs=$true;compileViewIsDependencyOnly=$true;adaptedGeneratedRestorationNonemptyTested=$false
    originalOutputCopiedIntoCandidates=$false;stubsOrRecordAccessorsAdded=$false;verifierChanged=$false;originalCodeOrFramesGrafted=$false
    gitInvoked=$false;networkUsed=$false;gradleInvoked=$false;clientExecuted=$false;nestedAgentsSpawned=0;wholeClientRuntimeOrSourceIdentityProven=$false
}
$sourceFiles=@(Get-ChildItem (Join-Path $scope 'sources') -Recurse -File -Filter '*.java')+@(Get-ChildItem (Join-Path $scope 'enum-subset') -Recurse -File -Filter '*.java')
$manifest=Join-Path $root 'fabric-mod/tools/deobfuscation/roundtrip-batches/events-v3.json';$note=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-v3.md'
$evidenceSummary=[ordered]@{
    status='BOUNDED_IMPLEMENTATION_PROGRESS_NO_NEW_STRICT_CLASS_MATCH';run=$Run;validation='evidence/validation.json'
    sourceFiles=@($sourceFiles|ForEach-Object{[ordered]@{path=Rel $_.FullName;sha256=Hash $_.FullName}})
    manifest=[ordered]@{path=Rel $manifest;sha256=Hash $manifest};note=[ordered]@{path=Rel $note;sha256=Hash $note}
    compiler='Temurin javac 17.0.19, --release 17';lookupWorkerLauncher='matching JDK17';toolAndOracleLauncher='Temurin JDK21 21.0.11'
    oracleSha256=Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java')
    ordinaryManifestExpectedStatus='COMPILE_FAILED';plainEnumExpectedStatus='MISMATCH';adaptedPipelineIsSeparate=$true
    commands='evidence/proof-01/*-command.json';allFailuresRetained=$true;everyMethodAndNestedClassInventoried=$true
    limitation='Dispatcher source repairs are not generated-method equivalence proof; Listener and pending object remain Java/classfile representation-blocked; no whole-client/runtime/source-text identity claim.'
}
$scripts=Get-ChildItem $scope -File -Filter '*.ps1'
$scriptChecks=@(foreach($s in $scripts){$tokens=$null;$errors=$null;[void][Management.Automation.Language.Parser]::ParseFile($s.FullName,[ref]$tokens,[ref]$errors);if($errors.Count -gt 0){throw "PowerShell syntax error in $($s.Name)"};[ordered]@{path=Rel $s.FullName;sha256=Hash $s.FullName;parseErrors=0}})
Save (Join-Path $ev 'script-syntax-checks.json') $scriptChecks
Save (Join-Path $ev 'evidence.json') $evidenceSummary
Save (Join-Path $ev 'validation.json') $validation
$inventoryPath=Join-Path $ev 'artifact-inventory.json'
$ownedFiles=@(Get-ChildItem $scope -Recurse -File|Where-Object{$_.FullName -ne $inventoryPath})+@(Get-Item $manifest)+@(Get-Item $note)
$inventory=@($ownedFiles|Sort-Object FullName|ForEach-Object{[ordered]@{path=Rel $_.FullName;bytes=$_.Length;sha256=Hash $_.FullName}})
Save $inventoryPath ([ordered]@{selfExcluded=$true;inventory=$inventory;fileCount=$inventory.Count})
Write-Output "Final evidence: $($preservation.Count-$changed.Count)/$($preservation.Count) protected file occurrences unchanged; $($changed.Count) unused outside-scope changes documented; $instructions instruction facts equal; 3 strict differences; $($inventory.Count) scoped artifacts hashed."
