# Final read/hash-only collation: no target compilation, execution or tests.
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../../..')).Path
Set-Location $root
$scope='decompiled/roundtrip-candidates/coordinates-v3'
$evidence="$scope/evidence"
$build='fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3'
$trial="$evidence/trial-02-direction-alias"
$manifest='fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v3.json'
$doc='fabric-mod/docs/deobfuscation/roundtrip/coordinates-v3.md'
function Abs([string]$path){if([IO.Path]::IsPathRooted($path)){[IO.Path]::GetFullPath($path)}else{[IO.Path]::GetFullPath((Join-Path $root $path))}}
function Hash([string]$path){(Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash.ToLowerInvariant()}
function Record([string]$path){[ordered]@{path=[IO.Path]::GetRelativePath($root,(Abs $path)).Replace('\','/');sha256=(Hash $path);bytes=(Get-Item -LiteralPath $path).Length}}
function Json([string]$path,$value){[IO.File]::WriteAllText((Abs $path),($value | ConvertTo-Json -Depth 100)+[Environment]::NewLine,[Text.UTF8Encoding]::new($false))}
foreach($out in @('final-proof.json','artifact-inventory.json','protected-input-verification.json','classpath-prefix-proof.json')){if(Test-Path "$evidence/$out"){throw "Final artifact exists; inspect without replaying: $out"}}
$facts=Get-Content -Raw "$evidence/inspection/exact-parser-facts.json" | ConvertFrom-Json -AsHashtable
$identities=@(Get-Content -Raw "$evidence/original/class-identities.json" | ConvertFrom-Json)
$m=Get-Content -Raw $manifest | ConvertFrom-Json
$allInputs=@()
foreach($source in @("$evidence/original/protected-inputs.json","$trial/inputs-before.json","$trial/real-dependencies.json")){
    foreach($item in @(Get-Content -Raw $source | ConvertFrom-Json)){
        $now=Hash $item.path
        if($now -cne $item.sha256){throw "Protected/trial input changed: $($item.path)"}
        $allInputs+=[ordered]@{baseline=$source;path=[IO.Path]::GetRelativePath($root,(Abs $item.path)).Replace('\','/');beforeSha256=$item.sha256;afterSha256=$now;unchanged=$true}
    }
}
Json "$evidence/protected-input-verification.json" $allInputs
$witnesses=@(
    'com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class',
    'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class',
    'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class',
    'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'
)
$prefixProof=for($i=0;$i -lt $m.hiddenClasspathClasses.Count;$i++){
    $internal=$m.hiddenClasspathClasses[$i].Replace('.','/')
    $original=@($identities | Where-Object {$_.entry -ceq "$internal.class"})[0]
    $witness=@($identities | Where-Object {$_.entry -ceq $witnesses[$i]})[0]
    if(-not $original -or -not $witness -or -not $witness.entry.StartsWith($internal+'/')){throw 'Exact excluded-class/descendant witness missing'}
    [ordered]@{excludedClass=$m.hiddenClasspathClasses[$i];originalSha256=$original.originalSha256;originalJavap=(Record $original.javap);descendantWitness=$witness.entry;descendantSha256=$witness.originalSha256;exclusion='exact class only; descendant package entries retained'}
}
Json "$evidence/classpath-prefix-proof.json" $prefixProof
$restoration=@(Get-Content -Raw "$trial/restore/restored-classes.json" | ConvertFrom-Json)
$full=Get-Content -Raw "$trial/restored-full-facts.json" | ConvertFrom-Json
$selected=foreach($row in $restoration){
    $original=@($identities | Where-Object {$_.entry -ceq $row.restoredEntry})[0]
    $differences=@($full.results | Where-Object {$_.entry -ceq $row.restoredEntry})[0]
    $canonical=@($facts.results | Where-Object {$_.entry -ceq $row.restoredEntry})[0]
    $raw=Record "$build/trial-02-direction-alias/raw-classes/$($row.rawEntry)"
    $restored=Record "$build/trial-02-direction-alias/restored-classes/$($row.restoredEntry)"
    if($raw.sha256 -cne $row.rawSha256 -or $restored.sha256 -cne $row.restoredSha256){throw 'Selected target artifact drift'}
    $metadata=foreach($key in @('class/EnclosingMethod','class/InnerClasses','class/NestHost','class/NestMembers')){
        [ordered]@{fact=$key;originalPresent=$canonical.originalFacts.Contains($key);restoredPresent=$canonical.restored.facts.Contains($key);original=$canonical.originalFacts[$key];restored=$canonical.restored.facts[$key];equal=($canonical.originalFacts[$key] -ceq $canonical.restored.facts[$key])}
    }
    [ordered]@{entry=$row.restoredEntry;originalSha256=$original.originalSha256;raw=$raw;restored=$restored;strictStatus='MISMATCH';equalFacts=$differences.equalFactCount;allDifferingFacts=$differences.allDifferenceCount;originalFieldDeclarations=@($canonical.originalFacts.Keys | Where-Object {$_.StartsWith('field/') -and $_.EndsWith('/declaration')}).Count;restoredFieldDeclarations=@($canonical.restored.facts.Keys | Where-Object {$_.StartsWith('field/') -and $_.EndsWith('/declaration')}).Count;originalMethodDeclarations=@($canonical.originalFacts.Keys | Where-Object {$_.StartsWith('method/') -and $_.EndsWith('/declaration')}).Count;restoredMethodDeclarations=@($canonical.restored.facts.Keys | Where-Object {$_.StartsWith('method/') -and $_.EndsWith('/declaration')}).Count;nestingMetadata=$metadata}
}
$buildInventory=@(Get-Content -Raw "$evidence/build-artifact-inventory.json" | ConvertFrom-Json)
foreach($item in $buildInventory){if((Hash $item.path) -cne $item.sha256){throw "Saved build artifact changed: $($item.path)"}}
$buildFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File)
if($buildFiles.Count -ne $buildInventory.Count){throw 'Build inventory file count drift'}
$proof="$evidence/final-proof.json"
$inventory="$evidence/artifact-inventory.json"
$files=@(Get-ChildItem -LiteralPath $scope -Recurse -File | Where-Object {$_.FullName -notin @((Abs $proof),(Abs $inventory))})+@((Get-Item $manifest),(Get-Item $doc))+$buildFiles
$records=@($files | Sort-Object FullName -Unique | ForEach-Object {Record $_.FullName})
Json $inventory ([ordered]@{scope=@("$scope/**",$manifest,$doc,"$build/**");exclusions=@($inventory,$proof);reason='Avoid circular hashes; final-proof.json records this inventory digest.';fileCount=$records.Count;artifacts=$records})
$primary=@($allInputs | Where-Object {$_.baseline -eq "$evidence/original/protected-inputs.json"})
$unsupported=@($facts.results | Where-Object {$_.originalParserStatus -ne 'PARSED'} | ForEach-Object {[ordered]@{entry=$_.entry;originalSha256=$_.originalSha256;error=$_.originalParserError;selected=($null -ne $_.restored)}})
$final=[ordered]@{
    schema='coordinates-v3-final-proof-v1';status='FINISHED_BOUNDED_DIRECTION_EXPERIMENT_STRICT_MISMATCH';measured_on='2026-11-29';sourceTrialsCompleted=3;sourceTrialAllowance=5;newTargetCompilationsDuringSealing=0;newVerifierOrTestRunsDuringSealing=0
    exactWriteScope=@("$scope/**",$manifest,$doc,"$build/**");manifest=(Record $manifest);documentation=(Record $doc);savedTrialResult=(Record "$evidence/result.json");artifactInventory=(Record $inventory);artifactCount=$records.Count;buildArtifactCount=$buildInventory.Count;buildArtifactsUnchangedFromSavedInventory=$true
    finalPlainResult=[ordered]@{status='COMPILE_FAILED';errors=5;emitted=0;report=(Record "$evidence/trial-03-plain-exact-prefixes/report.json")}
    adaptedFullScopeResult=[ordered]@{compileExit=0;selected=3;matched=0;mismatched=3;originalMissing=0;unresolved=0;originalOnly=17429;allRawAndRestoredClassesCompared=$true;rawStrict=(Record "$trial/raw-strict.json");restoredStrict=(Record "$trial/restored-strict.json");restoredFullFacts=(Record "$trial/restored-full-facts.json");restoredTotalDifferingFacts=392;classes=$selected}
    authenticContext=[ordered]@{fullSourceRetained=$true;sourceIntegrity=(Record "$evidence/inspection/source-integrity.json");anonymousHelperFacts=(Record "$evidence/inspection/anonymous-context-facts.json");helperDifferencesV2=11;helperDifferencesV3=4;capturedFieldFlagsOriginalAndGenerated='0x1010';captureWritePC=3;superCallPC=10;anonymousEnclosingMethodInnerClassesAndNestHostEqual=$true;outerMethodsStubbedOrRemoved=0;outerFieldsRemoved=0;sourceAliasChanges=6;generatedFieldsOrMethodsRenamed=$false;generatedFlagsChanged=$false;originalCodeOrFramesCopied=$false;framesRecomputed=$false;verifierWeakened=$false}
    protectedInputs=[ordered]@{priorSharedRecords=$primary.Count;allPriorSharedUnchanged=$true;totalVerificationRowsIncludingTrialInputsAndDependencies=$allInputs.Count;verification=(Record "$evidence/protected-input-verification.json");historicalPreservation=(Record "$evidence/preservation-final.json");originalJarSha256='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441';unchangedVerifierSha256='cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991'}
    originalCoverage=[ordered]@{ownedOriginalIdentities=12;selected=3;explicitlyUnselected=9;identityEvidence=(Record "$evidence/original/class-identities.json");unsupportedUnselectedParserFacts=$unsupported;actualOriginalJavapCaptured=25;priorFullBaselineErrors=79;priorThreeHelperDifferences=34}
    claims=[ordered]@{source_text_identity_proven=$false;runtime_tested=$false;whole_client_parity=$false;all_three_factory_helpers_recovered=$false};noGitOperations=$true;noAgents=$true;noNetwork=$true;noGradle=$true;noPriorInputEdits=$true;remainingBarrier='Literal captured/lambda identities and strict outer/rendering instruction, stack/local and frame differences; owner, biome and generic contexts remain unrecovered.'
}
Json $proof $final
[pscustomobject]@{proof=(Record $proof);inventory=(Record $inventory);documentation=(Record $doc);protectedInputVerification=(Record "$evidence/protected-input-verification.json");sourceTrials=3;selected=3;matched=0;mismatched=3;protectedPriorShared=$primary.Count;artifactCount=$records.Count;buildArtifactCount=$buildInventory.Count} | ConvertTo-Json -Depth 8
