. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if(Test-Path (Join-Path $evidence 'evidence.json')){throw 'Final evidence exists; do not overwrite.'}
$prep=Get-Content (Join-Path $evidence 'preparation.json') -Raw | ConvertFrom-Json -Depth 100
$manifest=Get-Content $registeredManifest -Raw | ConvertFrom-Json
$repairs=Get-Content (Join-Path $evidence 'source-repairs.json') -Raw | ConvertFrom-Json -Depth 100
$trials=@(Get-ChildItem (Join-Path $evidence 'trials') -Directory | ForEach-Object {Get-Content (Join-Path $_.FullName 'trial.json') -Raw | ConvertFrom-Json -Depth 100} | Sort-Object measuredAtUtc)
if($trials.Count -ne 4 -or $prep.sourceCount -ne 29){throw 'Unexpected bounded trial/source count.'}
$registered=@($trials | Where-Object {$_.name -eq 'registered'})[0]
if($registered.runnerExit -ne 0 -or $registered.runnerResult.status -ne 'STRUCTURAL_MATCH'){throw 'Registered batch did not pass.'}
$strict=Get-Content (Join-Path $root $registered.strictCompact) -Raw | ConvertFrom-Json -Depth 100
if($strict.selected -ne 16 -or $strict.matched -ne 16 -or $strict.mismatched -ne 0 -or $strict.unresolved -ne 0 -or -not $strict.selected_scope_matches){throw 'Unexpected strict registered result.'}
$overlap=@($registered.emittedClasses.entry | Where-Object {$_ -in $prep.priorOrdinaryClassEntries -or $_ -in $prep.historicalHolderEntries})
if($overlap.Count){throw 'Prior matches recounted.'}
$checks=@($prep.tools | ForEach-Object {[ordered]@{path=$_.path;expectedSha256=$_.sha256;actualSha256=(Hash $_.path);unchanged=$_.sha256 -eq (Hash $_.path)}})
if(@($checks | Where-Object {-not $_.unchanged}).Count){throw 'Preparation input changed; investigate instead of sealing.'}
$sourceRecords=@(foreach($source in $prep.sourceEvidence){
    $current=Join-Path $root $source.candidatePath; $raw=Join-Path $root $source.rawPath
    if((Hash $raw) -ne $source.rawSha256){throw 'Raw input changed.'}
    $attempts=@(foreach($trial in $trials){
        $state=@($trial.sourceStates | Where-Object {$_.source -eq $source.source})
        if(-not $state.Count){continue}
        if((Hash (Join-Path $root $state[0].snapshot)) -ne $state[0].sha256){throw 'Durable source snapshot hash mismatch.'}
        $closure=@($trial.closures | Where-Object {$_.source -eq $source.source})[0]
        $comparison=if($trial.strictCompact){Get-Content (Join-Path $root $trial.strictCompact) -Raw | ConvertFrom-Json -Depth 100}else{$null}
        [ordered]@{trial=$trial.name;sourceSha256=$state[0].sha256;runnerStatus=$trial.runnerResult.status;compileExit=$trial.runnerResult.compile_exit;closure=$closure;results=@($comparison.results | Where-Object {$_.entry -in $closure.emittedEntries})}
    })
    if(-not $attempts.Count){throw 'Selected source has no measurement.'}
    $accepted=$source.source -in $manifest.sources
    $repair=@($repairs.repairs | Where-Object {$_.source -eq $source.source})
    $latest=$attempts[-1]
    if((Hash $current) -ne $latest.sourceSha256){throw 'Current candidate differs from measured source.'}
    [ordered]@{source=$source.source;rawPath=$source.rawPath;rawSha256=$source.rawSha256;candidatePath=$source.candidatePath;candidateSha256=(Hash $current);byteIdenticalToRaw=(Hash $current) -eq $source.rawSha256;originalClasses=$source.originalClasses;disposition=if($accepted){'ACCEPTED_COMPLETE_MATCH_CLOSURE'}else{'EXCLUDED'};lastResults=$latest.results;repairs=$repair;attempts=$attempts}
})
SaveJson ([ordered]@{schema='apollo-public-v4-source-dispositions-v1';sources=$sourceRecords;rule='Accept only an entire source whose complete original/emitted top-level/nested/synthetic closure MATCHes. No fragments of excluded files retained.'}) (Join-Path $evidence 'source-dispositions.json')
$trialIndex=@(foreach($trial in $trials){
    $output=Join-Path $proof $trial.name
    if((Hash (Join-Path $root $trial.comparisonPath)) -ne $trial.comparisonSha256){throw 'Full strict report hash differs.'}
    $comparison=Get-Content (Join-Path $root $trial.strictCompact) -Raw | ConvertFrom-Json -Depth 100
    if($comparison.selected -ne $trial.emittedClasses.Count){throw 'Emitted strict selection incomplete.'}
    $observed=@(Get-ChildItem (Join-Path $output 'classes') -Recurse -File -Filter '*.class')
    if($observed.Count -ne $trial.emittedClasses.Count){throw 'Emitted class count changed.'}
    foreach($entry in $trial.emittedClasses){if((Hash (Join-Path $output ('classes/'+$entry.entry))) -ne $entry.sha256){throw 'Emitted class bytes changed.'}}
    [ordered]@{name=$trial.name;sources=$trial.sourceCount;compileExit=$trial.runnerResult.compile_exit;compilerDiagnostics=[regex]::Matches([IO.File]::ReadAllText((Join-Path $output 'compile.log')),'error:').Count;emitted=$trial.emittedClasses.Count;matched=$comparison.matched;mismatched=$comparison.mismatched;unresolved=$comparison.unresolved;runnerStatus=$trial.runnerResult.status;runnerExit=$trial.runnerExit;verifierExit=if($trial.supplementalPartialComparison){$trial.supplementalPartialComparison.exitCode}else{$trial.runnerResult.verification_exit};strictCompact=$trial.strictCompact;fullReport=$trial.comparisonPath;fullReportSha256=$trial.comparisonSha256;manifestSha256=(Hash (Join-Path $evidence ('trials/'+$trial.name+'/manifest.json')));receipts='decompiled/roundtrip-candidates/apollo-public-v4/evidence/trials/'+$trial.name+'/trial.json'}
})
SaveJson ([ordered]@{schema='apollo-public-v4-trial-index-v1';trials=$trialIndex;completedCompilationsReplayed=0;completedStrictChecksReplayed=0;partialCompilationTreatment='The one emitted raw-options class was independently verified once because OriginalRoundtrip skips verification on compile failure; exact supplemental command is in its trial receipt.'}) (Join-Path $evidence 'trial-index.json')
$expected=@($registered.closures | ForEach-Object {$_.expectedOriginalEntries})
$emitted=@($registered.emittedClasses.entry)
if($expected.Count -ne $emitted.Count -or @($expected | Where-Object {$_ -notin $emitted}).Count -or @($emitted | Where-Object {$_ -notin $expected}).Count){throw 'Registered closure not exact.'}
$finalClasses=@(foreach($entry in $registered.emittedClasses){
    $bytes=[IO.File]::ReadAllBytes((Join-Path $proof ('registered/classes/'+$entry.entry)))
    $major=[int]$bytes[6]*256+[int]$bytes[7]
    if($major -ne 52){throw 'Emitted class major not52.'}
    $originalClass=@($prep.sourceEvidence | ForEach-Object {$_.originalClasses} | Where-Object {$_.entry -eq $entry.entry})[0]
    [ordered]@{entry=$entry.entry;major=$major;originalSha256=$originalClass.sha256;recompiledSha256=$entry.sha256;status='MATCH'}
})
$result=[ordered]@{schema='apollo-public-v4-evidence-v1';measuredAtUtc=[DateTime]::UtcNow.ToString('o');selectedSources=$sourceRecords.Count;acceptedSources=$manifest.sources.Count;excludedSources=@($sourceRecords | Where-Object {$_.disposition -eq 'EXCLUDED'}).Count;distinctNewMatchedClasses=$finalClasses.Count;acceptedNestedAnonymousSyntheticCount=$finalClasses.Count-$manifest.sources.Count;byteIdenticalCandidateSources=@($sourceRecords | Where-Object {$_.byteIdenticalToRaw}).Count;acceptedAllByteIdenticalToRaw=@($sourceRecords | Where-Object {$_.disposition -eq 'ACCEPTED_COMPLETE_MATCH_CLOSURE' -and -not $_.byteIdenticalToRaw}).Count -eq 0;sourceRepairCount=$repairs.repairs.Count;trialCount=$trials.Count;prior124OrdinaryEntriesExcluded=$prep.priorOrdinaryClassEntries;historical92EntriesExcluded=$prep.historicalHolderEntries;priorOverlap=$overlap;exactOriginalEmittedClosure=$true;manifest=(Relative $registeredManifest);manifestSha256=(Hash $registeredManifest);registeredExecutable=$registered.executable;registeredArguments=$registered.arguments;registeredRunnerResult=$registered.runnerResult;strictSelectedReport=$registered.strictCompact;strictFullReport=$registered.comparisonPath;strictFullReportSha256=$registered.comparisonSha256;emittedClasses=$finalClasses;inputChecks=$checks;trialIndex='evidence/trial-index.json';sourceDispositions='evidence/source-dispositions.json';repairEvidence='evidence/source-repairs.json';restartRecord='Server restarts interrupted read-only exploration and initial script patches before compilation. Checked allowed candidate/build/manifest/doc paths: no v4 measurements existed. A partial selection file was retained. No completed trial, compiler or strict invocation was replayed.';limitations=@('Unchanged resolved-class-structure-v1 structural equality only. Debug attributes and constant-pool layout follow existing oracle policy.','Not class-byte identity, source-text identity, whole-client parity, runtime equivalence, JVM type-flow verification or dependency-linkage proof.','All16 UNRESOLVED classes among the34 selected original entries are excluded. Type annotation failure is an oracle boundary, not proof that it is the only difference; full disassemblies retain other facts.','Both actual MISMATCH classes are excluded with every original/recompiled differing fact retained.','Referenced original dependencies (including module/option bases, scheduler, player types and protobuf) are not source recovery. No scheduler, transport execution or complete functional closure claim.','No original/shared tool/raw/prior candidate/overlay/Fabric implementation edits; no Git, network, Gradle, client execution, subagents, classfile or metadata patching.')}
SaveJson $result (Join-Path $evidence 'evidence.json')
Write-Output ('finalEvidence acceptedSources='+$manifest.sources.Count+' matched='+$finalClasses.Count+' excludedSources='+$result.excludedSources+' trials='+$trials.Count+' unchangedInputs='+$checks.Count)
