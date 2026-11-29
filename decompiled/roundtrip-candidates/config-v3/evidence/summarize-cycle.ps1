$ErrorActionPreference='Stop'
$root=(Get-Location).Path
$scope='decompiled/roundtrip-candidates/config-v3'
$evidence=Join-Path $scope 'evidence'
$build='fabric-mod/build/deobfuscation/roundtrip-agent-config-v3'
$manager='com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
$contract='com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java'
$manifest='fabric-mod/tools/deobfuscation/roundtrip-batches/config-v3.json'
$utf8=[Text.UTF8Encoding]::new($false)
function Write-Json($Path,$Value) { [IO.File]::WriteAllText((Join-Path $root $Path),($Value | ConvertTo-Json -Depth 100)+"`n",$utf8) }
function Read-Json($Name) { Get-Content -LiteralPath (Join-Path $evidence $Name) -Raw | ConvertFrom-Json }
function Hash-File($Path) { [ordered]@{path=$Path;sha256=(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()} }
function Assert($Condition,$Message) { if(!$Condition){throw $Message} }
function Text-Hash([string]$Text) { [Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($utf8.GetBytes($Text))).ToLowerInvariant() }
function Method-Key($Name,$Descriptor) { 'method/["'+$Name+'","'+$Descriptor+'"]/' }
function Method-Facts($Facts,$Prefix) {
    $slice=[ordered]@{}
    $names=[string[]]@($Facts.PSObject.Properties | ForEach-Object Name)
    [Array]::Sort($names,[StringComparer]::Ordinal)
    foreach($name in $names) { if($name.StartsWith($Prefix,[StringComparison]::Ordinal)) { $slice[$name.Substring($Prefix.Length)]=$Facts.PSObject.Properties[$name].Value } }
    return $slice
}
function Fact-Text($Facts,[string]$Filter='') { (($Facts.GetEnumerator() | Where-Object {$_.Key.StartsWith($Filter,[StringComparison]::Ordinal)} | ForEach-Object {$_.Key+'='+$_.Value}) -join "`n")+"`n" }
function Same-Triples($A,$B) {
    if(@($A).Count -ne @($B).Count){return $false}
    for($i=0;$i -lt @($A).Count;$i++){ foreach($key in @('fact','original','recompiled')){if($A[$i].$key -cne $B[$i].$key){return $false}} }
    return $true
}
$baseline=Read-Json 'baseline-result.json'
$final=Read-Json 'trial-01-result.json'
$d=Read-Json 'uncapped-canonical-differences.json'
$v2=Get-Content -LiteralPath "$scope/provenance/config-v2/evidence/final-result.json" -Raw | ConvertFrom-Json
$v2d=Get-Content -LiteralPath "$scope/provenance/config-v2/evidence/uncapped-canonical-differences.json" -Raw | ConvertFrom-Json
$baselineSource=Join-Path "$scope/baseline/sources" $manager
$finalSource=Join-Path "$scope/sources" $manager
$before=[IO.File]::ReadAllText((Join-Path $root $baselineSource)).Replace("`r`n","`n")
$after=[IO.File]::ReadAllText((Join-Path $root $finalSource)).Replace("`r`n","`n")
$old='                JsonObject jsonObject2;'+"`n"+'                String string = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId();'
$new='                String string = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId();'+"`n"+'                JsonObject jsonObject2;'
$load=Method-Key 'load' '(Lcom/google/gson/JsonObject;)V'
$writer=Method-Key 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC' '(Lcom/google/gson/JsonObject;)V'
$baselineLoad=@($d.baseline.differences | Where-Object {$_.fact.StartsWith($load)})
$finalLoad=@($d.final.differences | Where-Object {$_.fact.StartsWith($load)})
$fixed=@($baselineLoad | Where-Object {$_.fact -like '*/Code/instruction/*'})
$historyFiles=@(Get-ChildItem -LiteralPath 'decompiled/roundtrip-candidates/config-v2/evidence' -Recurse -File)
$provenanceExact=(@($historyFiles | Where-Object {
    $relative=[IO.Path]::GetRelativePath((Join-Path $root 'decompiled/roundtrip-candidates/config-v2/evidence'),$_.FullName)
    (Hash-File $_.FullName).sha256 -cne (Hash-File (Join-Path "$scope/provenance/config-v2/evidence" $relative)).sha256
}).Count -eq 0)
$checks=[ordered]@{
    actualJdk17=($baseline.report.compiler_version -ceq 'javac 17.0.19' -and $final.report.compiler_version -ceq 'javac 17.0.19')
    baselineSourceByteIdenticalToV2=((Hash-File $baselineSource).sha256 -ceq (Hash-File (Join-Path 'decompiled/roundtrip-candidates/config-v2/sources' $manager)).sha256)
    baselineClassByteIdenticalToV2=($d.baseline.candidateSha256 -ceq $v2.generatedFiles[0].sha256)
    all100BaselineDifferenceTriplesReproduceV2=(Same-Triples $d.baseline.differences $v2d.final.differences)
    onlyDeclarationOrderChangedAfterLineEndingNormalization=($before.Replace($old,$new) -ceq $after)
    contractByteIdenticalToV2=((Hash-File (Join-Path "$scope/sources" $contract)).sha256 -ceq (Hash-File (Join-Path 'decompiled/roundtrip-candidates/config-v2/sources' $contract)).sha256)
    baseline100Final92=($d.baseline.differenceCount -eq 100 -and $d.final.differenceCount -eq 92)
    exactlyEightLoadInstructionsFixed=($fixed.Count -eq 8 -and $finalLoad.Count -eq 1 -and $finalLoad[0].fact -ceq ($load+'Code/StackMapTable'))
    exactlyNineCandidateFactsChanged=(@($d.baselineToFinal).Count -eq 9)
    all91NonLoadDifferenceTriplesUnchanged=(Same-Triples @($d.baseline.differences | Where-Object {!$_.fact.StartsWith($load)}) @($d.final.differences | Where-Object {!$_.fact.StartsWith($load)}))
    strictFailureRetained=($final.report.status -ceq 'VERIFICATION_FAILED' -and $final.report.matched -eq 0 -and $final.report.mismatched -eq 1 -and $final.report.verification_exit -eq 1)
    baselineStrictFailureRetained=($baseline.report.status -ceq 'VERIFICATION_FAILED' -and $baseline.report.matched -eq 0 -and $baseline.report.mismatched -eq 1)
    exactlyOneEmittedClassEach=(@($baseline.generatedFiles).Count -eq 1 -and @($final.generatedFiles).Count -eq 1)
    diagnosticHashesAgreeWithStrict=($d.final.originalSha256 -ceq $final.strict.results[0].original_sha256 -and $d.final.candidateSha256 -ceq $final.strict.results[0].recompiled_sha256)
    protectedInputsUnchangedBothRuns=(@(@($baseline.protectedHashChecks)+@($final.protectedHashChecks) | Where-Object unchanged -eq $false).Count -eq 0)
    copiedV2EvidenceByteIdentical=$provenanceExact
}
foreach($p in $checks.GetEnumerator()){Assert $p.Value "Check failed: $($p.Key)"}
$methodMetrics=@()
foreach($item in @(@{label='load';prefix=$load},@{label='writer';prefix=$writer})) {
    $of=Method-Facts $d.originalFacts $item.prefix
    $cf=Method-Facts $d.candidateFacts $item.prefix
    $ins=@($of.Keys | Where-Object {$_ -like 'Code/instruction/*'})
    $methodMetrics += [ordered]@{label=$item.label;prefix=$item.prefix;originalInstructionCount=$ins.Count;candidateInstructionCount=@($cf.Keys | Where-Object {$_ -like 'Code/instruction/*'}).Count;allInstructionsExact=(@($ins | Where-Object {$of[$_] -cne $cf[$_]}).Count -eq 0);originalLimits=$of['Code/limits'];candidateLimits=$cf['Code/limits'];originalExceptionTable=$of['Code/exception-table'];candidateExceptionTable=$cf['Code/exception-table'];remainingDifferences=@($d.final.differences | Where-Object {$_.fact.StartsWith($item.prefix)})}
}
$owner='com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$pkg='com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/'
$module='L'+$pkg+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC;'
$enabled='L'+$pkg+'OHICCRROROHOORIOHHOIHIHHIRCOHC;'
$pairs=@(
    @{originalName='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';javacName='lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$0';descriptor=('(L'+$pkg+'IHRRIHORRHOCOIOROOCIHROHHCOIRH;)Ljava/lang/Boolean;');bootstrapIndex=5;captures=@();samArgumentTypes=@('L'+$pkg+'IHRRIHORRHOCOIOROOCIHROHHCOIRH;');body='Call input.HROCROHICCOCHIHORIHROHIRCORHCC(), negate via ifne13/iconst1/goto14/iconst0, box Boolean and return.';residual='Identical instruction, limits and exception facts; original helper frame at13 chops dead parameter, javac keeps it. Second frame at14 carries int.'},
    @{originalName='HHOROIOROHOCRHCRCCCHORRCIORIRI';javacName='lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$1';descriptor=('('+$module+')Z');bootstrapIndex=0;captures=@();samArgumentTypes=@($module);body='Get HOORORIIHHIHOORRCIICCCOCOOCRRI optional, map using bootstrap5 negation function, orElse Boolean.FALSE, cast/unbox Boolean and return.';residual='Only differing value after explicit method-key correspondence is nested invokedynamic instruction3: bootstrap5 implementation refers to original negation name versus javac lambda$...$0. No value rewriting is applied.'},
    @{originalName='CRIHCRIRROOHHOHCCHOCIICHHIRRHR';javacName='lambda$IOHICCCIICRHRCRRRHROIHCOCIOICI$2';descriptor=('(L'+$pkg+'HRIIORRRCCIIHRRIOHOHHIHROCIOHI;)V');bootstrapIndex=2;captures=@();samArgumentTypes=@('L'+$pkg+'HRIIORRRCCIIHRRIOHOHHIHROCIOHI;');body='Pass noncapturing bootstrap4 Consumer referencing named HRIOHIIRHHRHHCRORHHIIIICCRRICC into input.RRHICHRIRRRCORIIIOICHIOIROCCRO; return.';residual='All suffix fact values, including instructions, declaration, limits and handler facts, are exact after explicit method-key correspondence.'},
    @{originalName='CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';javacName='lambda$HRIOHIIRHHRHHCRORHHIIIICCRRICC$3';descriptor=('('+$enabled+$module+'Ljava/lang/Boolean;)V');bootstrapIndex=3;captures=@($enabled,$module);samArgumentTypes=@('Ljava/lang/Boolean;');body='Load captured enabled-property slot0 and module slot1, unbox Boolean callback argument slot2, invoke property.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(module, boolean); return.';residual='All suffix fact values, including instructions, declaration, limits and handler facts, are exact after explicit method-key correspondence.'}
)
$helperResults=@()
foreach($pair in $pairs) {
    $op=Method-Key $pair.originalName $pair.descriptor
    $cp=Method-Key $pair.javacName $pair.descriptor
    $of=Method-Facts $d.originalFacts $op
    $cf=Method-Facts $d.candidateFacts $cp
    Assert ($of.Count -gt 0 -and $cf.Count -gt 0) "Missing helper: $($pair.javacName)"
    $diffs=@()
    foreach($key in @(@($of.Keys)+@($cf.Keys) | Sort-Object -Unique -CaseSensitive)){if($of[$key] -cne $cf[$key]){$diffs += [ordered]@{suffix=$key;original=$of[$key];javac=$cf[$key]}}}
    $helperResults += [ordered]@{owner=$owner;originalName=$pair.originalName;javacName=$pair.javacName;descriptor=$pair.descriptor;bootstrapIndex=$pair.bootstrapIndex;implementationHandleKind='REF_invokeStatic';declarationFlags='0x100a ACC_PRIVATE ACC_STATIC ACC_SYNTHETIC';capturesInOrder=$pair.captures;samArgumentTypes=$pair.samArgumentTypes;bodyCorrespondence=$pair.body;residual=$pair.residual;originalFactPrefix=$op;javacFactPrefix=$cp;originalFactCount=$of.Count;javacFactCount=$cf.Count;originalCanonicalMethodFactsSha256=(Text-Hash (Fact-Text $of));javacCanonicalMethodFactsSha256=(Text-Hash (Fact-Text $cf));originalCanonicalInstructionsSha256=(Text-Hash (Fact-Text $of 'Code/instruction/'));javacCanonicalInstructionsSha256=(Text-Hash (Fact-Text $cf 'Code/instruction/'));differencesAfterExplicitKeyCorrespondenceOnly=$diffs;originalFacts=$of;javacFacts=$cf}
}
Write-Json "$evidence/synthetic-helper-correspondence.json" ([ordered]@{schema='config-v3-synthetic-correspondence-v1';status='READ_ONLY_COORDINATOR_HANDOFF_NOT_ORACLE_RESULT';originalClassSha256=$d.final.originalSha256;rawCandidateClassSha256=$d.final.candidateSha256;originalJar=(Hash-File 'lunar-original.jar');rawCandidateSource=(Hash-File $finalSource);canonicalDigestDefinition='SHA-256 of UTF-8 suffix=value lines in ordinal key order, LF separators including final LF; no string or linkage rewriting. Fact-key correspondence is only for this explicit diagnostic table; strict exact-name difference policy is unchanged.';helpers=$helperResults})
$extracts=@()
foreach($input in @(@{label='original';path="$build/trial-01/manager.original.javap.log"},@{label='baseline';path="$build/baseline/manager.candidate.javap.log"},@{label='final';path="$build/trial-01/manager.candidate.javap.log"})) {
    $text=[IO.File]::ReadAllText((Join-Path $root $input.path))
    Copy-Item -LiteralPath $input.path -Destination "$evidence/manager.$($input.label).javap.txt"
    foreach($method in @('load','CRRRHIIOROHIIOHRHHHRHOHIHCROHC')) {
        $pattern='(?ms)^  public void '+$method+'\(com\.google\.gson\.JsonObject\);.*?(?=^  (?:public|private|protected) |\z)'
        $match=[regex]::Match($text,$pattern)
        Assert $match.Success "Missing disassembly $method"
        $path="$evidence/$method.$($input.label).javap.txt"
        [IO.File]::WriteAllText((Join-Path $root $path),$match.Value,$utf8)
        $extracts+=Hash-File $path
    }
}
$protected=@(Get-Content -LiteralPath "$evidence/protected-before.json" -Raw | ConvertFrom-Json | ForEach-Object {$current=(Get-FileHash -LiteralPath $_.path -Algorithm SHA256).Hash.ToLowerInvariant();[ordered]@{path=$_.path;beforeSha256=$_.sha256;afterSha256=$current;unchanged=($_.sha256 -ceq $current)}})
Assert (@($protected | Where-Object unchanged -eq $false).Count -eq 0) 'Protected input changed'
Write-Json "$evidence/protected-after.json" $protected
$hashes=@((Hash-File $manifest),(Hash-File $baselineSource),(Hash-File $finalSource),(Hash-File (Join-Path "$scope/sources" $contract)),(Hash-File 'lunar-original.jar'),(Hash-File 'fabric-mod/tools/deobfuscation/OriginalRoundtrip.java'),(Hash-File 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'),(Hash-File 'fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java'),(Hash-File 'fabric-mod/tools/production-smoke/libraries/com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar'))
$categories=[ordered]@{originalOnlySyntheticHelperFacts=@($d.final.differences | Where-Object {$_.recompiled -ceq '<absent>'}).Count;candidateOnlySyntheticHelperFacts=@($d.final.differences | Where-Object {$_.original -ceq '<absent>'}).Count;classBootstrapFact=1;namedInvokedynamicInstructions=3;namedMethodStackMapTables=4;loadLocalSlotInstructionDifferences=0}
Assert ($categories.originalOnlySyntheticHelperFacts -eq 42 -and $categories.candidateOnlySyntheticHelperFacts -eq 42) 'Unexpected helper facts'
$summary=[ordered]@{
    schema='config-v3-recovery-summary-v1';manifest=$manifest;status=$final.report.status
    strictSummary='selected=1 matched=0 mismatched=1 original_missing=0 unresolved=0 original_only=17431 errors=0 selected_scope=FAIL'
    successfulRawCompilationDirectory="$build/trial-01/coordinator";compiler='Actual Temurin javac 17.0.19, --release17';launcher='Temurin JDK21.0.11'
    sourceTrials=1;maximumSourceTrials=6;baselineCompilations=1;chosenTrial='trial-01';allEmittedTargetClassesStrictVerified=$true;checks=$checks
    sourceChange=[ordered]@{description='Declare initialized String identifier before uninitialized typed JsonObject temporary in load try block.';rationale='Original getId result astore6 at84; JSON assignments astore7 at113/136; no initializer, expression order, branch, exception region or callback changed.';sourcePatch='source-change.patch';onlySourceModificationAfterLineEndingNormalization=$true}
    baselineDifferenceCount=$d.baseline.differenceCount;finalDifferenceCount=$d.final.differenceCount;fixedExactCanonicalFacts=$fixed;changedCandidateFactCount=@($d.baselineToFinal).Count
    methodMetrics=$methodMetrics;remainingCategories=$categories
    remainingNamedFacts=@($d.final.differences | Where-Object {$_.original -cne '<absent>' -and $_.recompiled -cne '<absent>'})
    stopReason='All load/writer instructions, limits and exception tables now exact; remaining 92 strict facts are original/javac helper identities/linkage plus StackMap liveness/encoding. Dead receiver this cannot be lexically scoped away in source; changing return/controlflow or callbacks would introduce instruction differences. One bounded trial accepted; no artificial nulling/reassignment, helper restoration, frame pruning or class rewrite attempted.'
    helperHandoff='synthetic-helper-correspondence.json: four full descriptors, exact original->javac names, bootstrap indices0/2/3/5, captures, canonical fact/code digests and full method facts. Original helper at bootstrap5 additionally has dead-parameter StackMap difference; bootstrap0 body embeds bootstrap5 helper-name difference.'
    diagnostic=[ordered]@{path='uncapped-canonical-differences.json';status='SUPPLEMENTAL_READ_ONLY_NOT_ORACLE_RESULT';allOriginalFacts=341;allCandidateFacts=341;strictPolicyUnchanged=$true;allValuesUntruncated=$true}
    contract=[ordered]@{status='NOT_RECOMPILED_V3; preserved v2 COMPILE_FAILED evidence';missing=@('io.sentry.Attachment','io.sentry.Hint');priorErrors=5;priorEvidence='provenance/config-v2/evidence/contract-result.json';excludedFromManifest=$true;sourceByteUnchanged=$true;stubsOrDownloads=$false}
    provenance=[ordered]@{sources='baseline/sources byte-identical v2';histories='provenance/config-v2/evidence copied byte-for-byte, retains old paths/status';guidance='No AGENTS.md found in workspace ancestor chain or decompiled/fabric-mod descendants';protectedFileCount=$protected.Count}
    hashes=$hashes;originalClassSha256=$d.final.originalSha256;baselineClassSha256=$d.baseline.candidateSha256;rawCandidateClassSha256=$d.final.candidateSha256
    limitations=@('Strict oracle remains VERIFICATION_FAILED. Supplemental fact comparison and helper correspondence do not change policy or establish parity.','No Git, nested agents, network, Gradle, target class loading/execution, runtime/whole-JAR/source-identity claim.','No original/raw/readable/overlay/prior candidate/shared tool edits. Only owned v3 files and isolated new build outputs written.','Synthetic-name restoration and frame-pruning work belong to separate agents and were not duplicated. Ordinary pipeline emitted class bytes and metadata/frames were not modified.')
}
Write-Json "$evidence/cycle-summary.json" $summary
[ordered]@{status=$summary.status;checks=$checks;baseline=$d.baseline.differenceCount;final=$d.final.differenceCount;sourceTrials=1;originalClassSha256=$d.final.originalSha256;baselineClassSha256=$d.baseline.candidateSha256;rawCandidateClassSha256=$d.final.candidateSha256;methodMetrics=@($methodMetrics | ForEach-Object {[ordered]@{label=$_.label;originalInstructionCount=$_.originalInstructionCount;candidateInstructionCount=$_.candidateInstructionCount;allInstructionsExact=$_.allInstructionsExact}})} | ConvertTo-Json -Depth 8
