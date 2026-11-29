$ErrorActionPreference = 'Stop'
$scope='decompiled/roundtrip-candidates/config-v2'
$evidence=Join-Path $scope 'evidence'
$build='fabric-mod/build/deobfuscation/roundtrip-agent-config-v2'
$utf8=[System.Text.UTF8Encoding]::new($false)
function Load-Json($Name) { Get-Content -LiteralPath (Join-Path $evidence $Name) -Raw | ConvertFrom-Json }
function Write-Json($Path,$Value) { [System.IO.File]::WriteAllText($Path,($Value | ConvertTo-Json -Depth 100)+"`n",$utf8) }
function Assert($Condition,$Message) { if (!$Condition) {throw $Message} }
function Equal-Triples($Left,$Right) {
    if (@($Left).Count -ne @($Right).Count) {return $false}
    for($i=0;$i -lt @($Left).Count;$i++) {
        foreach($key in @('fact','original','recompiled')) {
            if ($Left[$i].$key -cne $Right[$i].$key) {return $false}
        }
    }
    return $true
}
function Hash-File($Path) { [ordered]@{path=$Path;sha256=(Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash.ToLowerInvariant()} }
$baseline=Load-Json 'baseline-result.json'
$final=Load-Json 'final-result.json'
$contract=Load-Json 'contract-result.json'
$diagnostic=Load-Json 'uncapped-canonical-differences.json'
$historical=Load-Json 'actual-jdk17-comparison.json'
$writer='method/["CRRRHIIOROHIIOHRHHHRHOHIHCROHC","(Lcom/google/gson/JsonObject;)V"]/'
$oldRemaining=@($diagnostic.baseline.differences | Where-Object {!$_.fact.StartsWith($writer)})
$newRemaining=@($diagnostic.final.differences | Where-Object {!$_.fact.StartsWith($writer)})
$oldSource=Join-Path $scope 'baseline/sources/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
$newSource=Join-Path $scope 'sources/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java'
$oldBody=[System.IO.File]::ReadAllText($oldSource).Replace("`r`n","`n")
$newBody=[System.IO.File]::ReadAllText($newSource).Replace("`r`n","`n")
$oldText='                if (jsonObject2.entrySet().isEmpty()) continue;' + "`n" + '                jsonObject.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId(), jsonObject2);'
$newText='                if (!jsonObject2.entrySet().isEmpty()) {' + "`n" + '                    jsonObject.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId(), jsonObject2);' + "`n" + '                }'
$sourceChangeOnly=($oldBody.Replace($oldText,$newText) -ceq $newBody)
$originalContract='decompiled/roundtrip-candidates/config/sources/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java'
$currentContract=Join-Path $scope 'sources/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java'
$checks=[ordered]@{
    baselineClassMatchesHistoricalActualJdk17=($baseline.generatedFiles[0].sha256 -ceq $historical.strictSelectedReport.results[0].recompiled_sha256);
    baselineAll40DifferenceTriplesMatchHistorical=(Equal-Triples $baseline.strict.results[0].differences $historical.strictSelectedReport.results[0].differences);
    onlyExpectedSourceEditAfterLineEndingNormalization=$sourceChangeOnly;
    contractSourceByteIdentical=((Hash-File $originalContract).sha256 -ceq (Hash-File $currentContract).sha256);
    allNonWriterDifferenceTriplesUnchanged=(Equal-Triples $oldRemaining $newRemaining);
    finalWriterOnlyStackMapDifference=(@($diagnostic.final.writerDifferences).Count -eq 1 -and $diagnostic.final.writerDifferences[0].fact -ceq ($writer+'Code/StackMapTable'));
    fullDiagnosticOriginalHashMatchesStrict=($diagnostic.final.originalSha256 -ceq $final.strict.results[0].original_sha256);
    fullDiagnosticFinalHashMatchesStrict=($diagnostic.final.candidateSha256 -ceq $final.strict.results[0].recompiled_sha256);
    actualCompilerJdk17AllRuns=($baseline.report.compiler_version -ceq 'javac 17.0.19' -and $final.report.compiler_version -ceq 'javac 17.0.19' -and $contract.report.compiler_version -ceq 'javac 17.0.19');
    finalStrictFailureRetained=($final.report.status -ceq 'VERIFICATION_FAILED' -and $final.report.matched -eq 0 -and $final.report.mismatched -eq 1);
    contractStillBlocked=($contract.report.status -ceq 'COMPILE_FAILED' -and $contract.report.compile_exit -eq 1 -and $contract.compilerDiagnostics.Contains('5 errors'));
    protectedHashesUnchangedAllRuns=(@(@($baseline.protectedHashChecks)+@($final.protectedHashChecks)+@($contract.protectedHashChecks) | Where-Object unchanged -eq $false).Count -eq 0)
}
foreach($pair in $checks.GetEnumerator()) {Assert $pair.Value "Evidence check failed: $($pair.Key)"}
$inspections=@(
    @{label='original';path="$build/final/manager.original.javap.log"},
    @{label='baseline';path="$build/baseline/manager.candidate.javap.log"},
    @{label='final';path="$build/final/manager.candidate.javap.log"}
)
$snippetHashes=@()
foreach($inspection in $inspections) {
    $text=Get-Content -LiteralPath $inspection.path -Raw
    $match=[regex]::Match($text,'(?ms)^  public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC\(com\.google\.gson\.JsonObject\);.*?(?=^  (?:public|private|protected) |\z)')
    Assert $match.Success "Writer disassembly not found: $($inspection.label)"
    $path=Join-Path $evidence ("writer."+$inspection.label+'.javap.txt')
    [System.IO.File]::WriteAllText($path,$match.Value,$utf8)
    $snippetHashes+=Hash-File $path
}
$finalFrames=@(
    @{offset=22;frame='append';locals=@('this','JsonObject','Iterator');stack=@()},
    @{offset=83;frame='append';locals=@('this','JsonObject','Iterator','module-contract');stack=@()},
    @{offset=86;frame='same_locals_1_stack_item';locals=@('this','JsonObject','Iterator','module-contract');stack=@('Exception')},
    @{offset=93;frame='chop 1';locals=@('this','JsonObject','Iterator');stack=@()},
    @{offset=96;frame='chop 1';locals=@('this','JsonObject');stack=@()}
)
$originalFrames=@(
    @{offset=22;frame='full';locals=@('top','JsonObject','Iterator');stack=@()},
    @{offset=83;frame='same';locals=@('top','JsonObject','Iterator');stack=@()},
    @{offset=86;frame='same_locals_1_stack_item';locals=@('top','JsonObject','Iterator');stack=@('Exception')},
    @{offset=93;frame='same';locals=@('top','JsonObject','Iterator');stack=@()},
    @{offset=96;frame='chop 3';locals=@();stack=@()}
)
$manifest='fabric-mod/tools/deobfuscation/roundtrip-batches/config-v2.json'
$summary=[ordered]@{
    schema='config-v2-recovery-summary-v1';
    currentManifest=$manifest; currentStatus=$final.report.status;
    strictSummary='selected=1 matched=0 mismatched=1 original_missing=0 unresolved=0 original_only=17431 errors=0 selected_scope=FAIL';
    compiler='Actual Temurin javac 17.0.19 --release 17';coordinator='Temurin JDK21.0.11, unchanged OriginalRoundtrip';
    baselinePreservation='Original first-cycle tree copied before editing; baseline/sources is byte-identical to first-cycle sources. Copied historical evidence retains original paths and is not current v2 evidence.';
    checks=$checks;
    sourceChange=@{patch='source-change.patch';reason='Replace empty-object continue with guarded nonempty add. Original ifne83 joins the try-end before goto93; continue generates ifeq74/goto22 and splits protected ranges. No nulling, local reassignment, loop rewrite, callback rewrite, dependency fabrication or bytecode patch.'};
    writer=@{
        originalInstructionCount=38;baselineInstructionCount=39;finalInstructionCount=38;
        limits='Original, baseline and final max_stack=3, max_locals=5; module slot3 and JsonObject/caught Exception slot4 preserved.';
        originalAndFinalBranch='offset68 ifne83';baselineBranch='offset68 ifeq74, offset71 goto22';
        originalAndFinalHandler=@{from=41;to=83;target=86;type='java/lang/Exception'};
        baselineHandlers=@(@{from=41;to=71;target=89;type='java/lang/Exception'},@{from=74;to=86;target=89;type='java/lang/Exception'});
        originalAndFinalLoop='offset22 hasNext loop head; offset28 ifeq96; offset83 goto93; handler86; offset93 goto22; return96; code length97';
        baselineLoop='offset22 loop head; offset28 ifeq99; offset86 goto96; handler89; offset96 goto22; return99; code length100';
        fixedCanonicalInstructionIndices=@(11)+@(26..38);
        baselineDifferingFacts=16;finalDifferingFacts=1;fixedDifferingFacts=15;
        originalFrames=$originalFrames;finalFrames=$finalFrames;
        frameConclusion='All frame offsets now coincide (22,83,86,93,96), but receiver/module liveness and full/append/same/chop forms remain different. javac retains this where original has top and retains module at83/86. No permitted source-only fix demonstrated; this is a real strict failure, not ignored metadata.'
    };
    uncappedDiagnostic=@{path='uncapped-canonical-differences.json';command='uncapped-diagnostic-command.json';baseline=115;final=100;remainingNonWriter=99;oracleStatusUnchanged=$true;explanation='Read-only reflection calls the unmodified strict parser on bytes, then compares all exact canonical keys/values without the reporting caps. Not a replacement oracle and not a pass. Full original/candidate values are retained.'};
    remainingFacts=@{
        originalOnlyExactHelperFacts=42;candidateOnlyExactHelperFacts=42;bootstrapMethodFact=1;
        namedInvokedynamicInstructions=3;stackMapTables=4;loadLocalSlotInstructions=8;
        namedInvokedynamicLocations=@('HRIOHIIRHHRHHCRORHHIIIICCRRICC index17','IOHICCCIICRHRCRRRHROIHCOCIOICI index36','ROIOOIHCHOICRHIOIICRIIHCOCCORR index4');
        stackMapMethods=@('JSON writer','HRIOHIIRHHRHHCRORHHIIIICCRRICC','IOHICCCIICRHRCRRRHROIHCOCIOICI','load');
        loadLocalSlotIndices=@(35,37,41,46,48,49,58,60);
        scope='All 99 non-writer triples are unchanged from baseline. No claim that only writer frames and helper names remain.'
    };
    syntheticHelpers=$historical.observedMismatches.syntheticLambdaHelperPairs;
    syntheticConclusion='Four original obfuscated names remain different from javac lambda$ helpers; bootstrap targets differ at indices0,2,3,5. Separate authorized reobfuscation may be needed. No name alignment applied; synthetic/declaration/frame/linkage differences are failures.';
    contractBlocker=@{status=$contract.report.status;exit=$contract.report.compile_exit;errors=5;missing=@('io.sentry.Attachment','io.sentry.Hint');manifest='contract-blocker-manifest.json';diagnostics='contract-result.json';finalManifestExcludesContract=$true;dependencyDownloadsOrStubs=$false;bodyUnchanged=$true;furtherCompilationNotProven=$true};
    artifactRoot=$build;
    hashes=@((Hash-File $manifest),(Hash-File $oldSource),(Hash-File $newSource),(Hash-File $currentContract))+$snippetHashes;
    originalClassSha256=$diagnostic.final.originalSha256;baselineClassSha256=$diagnostic.baseline.candidateSha256;finalClassSha256=$diagnostic.final.candidateSha256;
    limitations=@('Official strict CLI still caps differences at40 and clips long values; both exact official reports are retained. Supplemental uncapped diagnostic retains all115 baseline and100 final differences.','No target loading/execution, runtime tests, full-JAR parity, source identity, generated-bytecode changes, nested agents, Gradle or Git writes.','OriginalRoundtrip, RecoveredClassVerifier and first-cycle candidate inputs hash-identical across all three runs.','No safe source change shown to reproduce original dead-this StackMap; stopped at exact writer instructions/handler with remaining frames explicitly failing.');
    compilerDiagnostics=@{baseline=$baseline.compilerDiagnostics;final=$final.compilerDiagnostics;contract=$contract.compilerDiagnostics}
}
Write-Json (Join-Path $evidence 'cycle-summary.json') $summary
[pscustomobject]$summary | Select-Object currentManifest,currentStatus,strictSummary,checks,originalClassSha256,baselineClassSha256,finalClassSha256 | ConvertTo-Json -Depth 8
