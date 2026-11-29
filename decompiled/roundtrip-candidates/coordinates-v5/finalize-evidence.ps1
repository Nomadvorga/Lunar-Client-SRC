. "$PSScriptRoot/common.ps1"
$dir="$evidence/trial-02-biome"
$excluded=@(($prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class'),($prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1.class'),($prefix+'CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class'))
Json "$evidence/historical-no-replay-correction.json" ([ordered]@{originalReceipt=(Record "$evidence/historical-no-replay.json");correction='Initial PowerShell metadata expression flattened the three accepted entry strings into one space-separated string. The original receipt is preserved, this file records the exact array. No source or measurement changed.';acceptedV4Excluded=$excluded;oldCompilerExperimentsReplayed=0;oldOracleInvocationsReplayed=0})
$commands=@()
foreach($file in @(Get-ChildItem -LiteralPath $evidence -Recurse -File -Filter '*-command.json'|Sort-Object FullName)){
    $resultPath=$file.FullName.Replace('-command.json','-result.json')
    if(-not(Test-Path $resultPath)){throw 'Missing command exit receipt'}
    $command=Get-Content -Raw $file.FullName|ConvertFrom-Json
    $result=Get-Content -Raw $resultPath|ConvertFrom-Json
    if((Hash $result.stdout.path) -cne $result.stdout.sha256 -or (Hash $result.stderr.path) -cne $result.stderr.sha256){throw 'Command log drift'}
    $commands+=[ordered]@{command=(Record $file.FullName);result=(Record $resultPath);exit=$result.exit;milliseconds=$result.milliseconds;executable=$command.executable;mainArgument=($command.arguments -join ' ');stdout=$result.stdout;stderr=$result.stderr}
}
if($commands.Count -ne 32){throw 'Unexpected invocation count'}
Json "$evidence/commands.json" ([ordered]@{commandCount=$commands.Count;exit0=@($commands|Where-Object exit -eq 0).Count;exit1=@($commands|Where-Object exit -eq 1).Count;exit2=@($commands|Where-Object exit -eq 2).Count;candidateCompilerExperiments=3;toolAndWorkerCompilerInvocations=2;strictVerifierInvocations=5;commands=$commands})
$failureStages=@();$allStageClasses=@()
foreach($stage in @('raw','types','names','pruned','captured')){
    $r=Get-Content -Raw "$dir/$stage-strict.json"|ConvertFrom-Json
    $facts=Get-Content -Raw "$dir/$stage-full-facts.json"|ConvertFrom-Json
    foreach($row in $r.results){if($row.entry -in $excluded){throw 'Accepted direction identity was replayed'};$allStageClasses+=$row}
    $failureStages+=[ordered]@{stage=$stage;selected=$r.selected;matched=$r.matched;mismatched=$r.mismatched;originalMissing=$r.original_missing;unresolved=$r.unresolved;strictReport=(Record "$dir/$stage-strict.json");uncappedFacts=(Record "$dir/$stage-full-facts.json");failures=@($r.results|Where-Object status -ne 'MATCH');allSelectedFacts=$facts.results}
}
Json "$evidence/selected-failures.json" ([ordered]@{allFailedStagesRetained=$true;finalSelectedFailures=@();stages=$failureStages;compileFailures=@([ordered]@{trial='trial-01-biome';exit=1;diagnostics=4;emitted=0;log=(Record "$evidence/trial-01-biome/source-compile-stderr.log")},[ordered]@{trial='trial-03-generic';exit=1;diagnostics=40;emitted=0;log=(Record "$evidence/trial-03-generic/source-compile-stderr.log");basis=(Record "$evidence/trial-03-generic/failure-basis.json")});wrapperFailures=@([ordered]@{name='frame-snapshot';exit=2;log=(Record "$dir/frame-snapshot-stderr.log");recovery=(Record "$dir/recovery-after-snapshot-path.json")},[ordered]@{name='captured-fields';exit=1;log=(Record "$dir/captured-fields-stderr.log");recovery=(Record "$dir/recovery-after-field-map.json")})})
$source=(Get-Content -Raw "$dir/source-change.json"|ConvertFrom-Json).candidate
$chain=@(
    [ordered]@{stage='compiler-namespace-view';tool=(Record "$tools/CompilationNamespaceView.java");config=(Record "$scope/namespace-config.json");command=(Record "$evidence/setup/namespace-view-command.json");report=(Record "$evidence/namespace-view/summary.json");auditArchive=(Record "$evidence/namespace-view/exact-audit.zip");derivedDependency=(Record "$build/namespace-view/view.jar");derivedDependencyDurability='Build-only original-derived compiler dependency; exact config, tool, archive and exhaustive audit are durable'},
    [ordered]@{stage='source-compilation';tool=(Record "$tools/OriginalSourceCompiler.java");command=(Record "$dir/source-compile-command.json");arguments=(Record "$dir/compiler-arguments.json");rawStrict=(Record "$dir/raw-strict.json")},
    [ordered]@{stage='inverse-type-names';tool=(Record "$tools/CompilationNamespaceView.java");command=(Record "$dir/inverse-types-command.json");audit=(Record "$dir/types-audit/summary.json");strict=(Record "$dir/types-strict.json")},
    [ordered]@{stage='synthetic-method-names';tool=(Record "$tools/RestoreSyntheticMethodNames.java");rules=(Record "$dir/synthetic-method-names.tsv");audit=(Record "$dir/synthetic-method-audit.json");strict=(Record "$dir/names-strict.json")},
    [ordered]@{stage='candidate-frame-liveness-uniform-compact-v1';tool=(Record "$tools/PruneDeadFrameLocals.java");snapshot=(Record "$dir/frame-input.tsv");audit=(Record "$dir/frame-prune.json");strict=(Record "$dir/pruned-strict.json");onlyCandidateBytes=$true;originalFramesConsulted=$false},
    [ordered]@{stage='captured-field-names';tool=(Record "$tools/RestoreCapturedFieldNames.java");rules=(Record "$dir/captured-field-names-fixed.tsv");audit=(Record "$dir/captured-field-audit.json");strict=(Record "$dir/captured-strict.json")}
)
$finalFacts=Get-Content -Raw "$dir/captured-full-facts.json"|ConvertFrom-Json
$finalReport=Get-Content -Raw "$dir/captured-strict.json"|ConvertFrom-Json
if($finalReport.selected -ne 3 -or $finalReport.matched -ne 3 -or $finalReport.mismatched -or $finalReport.unresolved -or $finalReport.original_missing){throw 'Final closure no longer fully passes'}
Json "$scope/candidate-manifest.json" ([ordered]@{schema='coordinates-v5-source-closure-v1';id='coordinates-v5-complete-biome';pipeline='source-derived-adapted';sourceRoot="$scope/sources/trial-02-biome";sources=@(($prefix+$biome+'.java'));sourcePins=@($source);sourceRepairs=(Record "$dir/source-change.json");sourcePatch=(Record "$dir/source-unified.diff");release=17;compilerWorkerJava=(Record $j17);toolJava=(Record $j21);originalArchive=(Record 'lunar-original.jar');strictVerifier=(Record "$tools/RecoveredClassVerifier.java");realDependencies=@($realDeps|ForEach-Object {Record $_});hiddenClasspathClasses=@($manifest.hiddenClasspathClasses);chain=$chain;allEmittedClassCount=3;allEmittedSelectedAndMatch=$true;classes=$finalFacts.results;classesArchive=(Record "$dir/generated-classes.zip");classesArchiveInventory=(Record "$dir/generated-classes.zip.json");exactReportsArchive=(Record "$dir/exact-strict-reports.zip");newIdentities=(Record "$evidence/new-identities.json");ordinarySourceOnly=$false;runtimeTested=$false;originalCodeOrFramesGrafted=$false;dependenciesClaimedAsSources=$false})
$jdks=@()
foreach($version in @('17.0.19.10','21.0.11.10')){
    $releasePath="$jdk/jdk-$version-hotspot/release";$properties=@{}
    foreach($line in Get-Content -LiteralPath $releasePath){if($line -match '^(JAVA_VERSION|JAVA_RUNTIME_VERSION|IMPLEMENTOR|IMPLEMENTOR_VERSION|OS_NAME|OS_ARCH)="(.*)"$'){$properties[$Matches[1]]=$Matches[2]}}
    $jdks+=[ordered]@{releaseFile=(Record $releasePath);properties=$properties}
}
Json "$evidence/compiler-provenance.json" ([ordered]@{actualJdkReleaseFiles=$jdks;java17=(Record $j17);javac17=(Record $jc17);java21=(Record $j21);javac21=(Record $jc21);workerCompilation='OriginalSourceCompiler.java compiled with --release 8, invoked inside real installed JDK 17';workerToolProvider='Actual host JavaCompiler API, not a stub or executable target';sourceRelease=17;candidateCompileFlags=@('-proc:none','-implicit:none','-encoding','UTF-8','-g:none','--release','17');jdk25Used=$false})
Json "$evidence/finalization-result.json" ([ordered]@{finalSelected=3;finalMatches=3;finalFailures=0;newOrdinary=0;newAdapted=3;replayedV4AcceptedIdentities=@();candidateCompilerExperiments=3;commands=32;strictStages=5;selectedObservations=$allStageClasses.Count;sourceRootComplete=$true;sourceCandidateManifest=(Record "$scope/candidate-manifest.json");allAllocatedOriginals=(Record "$evidence/allocated-nine.json")})
Write-Host 'Final evidence complete: source manifest, full selected failures, commands and compiler provenance.'
