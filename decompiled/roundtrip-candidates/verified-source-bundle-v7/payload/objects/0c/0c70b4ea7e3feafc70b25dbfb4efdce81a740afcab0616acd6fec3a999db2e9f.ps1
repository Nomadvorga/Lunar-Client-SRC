. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if(Test-Path (Join-Path $evidence 'evidence.json')){throw 'Finalization already completed; inspect saved evidence instead of replay.'}
$prep=Get-Content (Join-Path $evidence 'preparation.json') -Raw|ConvertFrom-Json -Depth 100
$selection=Get-Content (Join-Path $owned 'selection.json') -Raw|ConvertFrom-Json -Depth 100
$trials=@(Get-ChildItem (Join-Path $evidence 'trials') -Directory|ForEach-Object {Get-Content (Join-Path $_.FullName 'trial.json') -Raw|ConvertFrom-Json -Depth 100}|Sort-Object measuredAtUtc)
if($trials.Count -ne 2 -or @($trials.name|Where-Object {$_ -notin @('raw-supported','registered')}).Count){throw 'Unexpected experiment ledger.'}
$registered=@($trials|Where-Object {$_.name -eq 'registered'})[0]
if($registered.runnerExit -ne 0 -or $registered.runnerResult.status -ne 'STRUCTURAL_MATCH' -or $registered.runnerResult.compile_exit -ne 0 -or $registered.runnerResult.verification_exit -ne 0){throw 'Final subset is not fully passing.'}
$protected=@(foreach($inputState in $prep.protectedInputsBefore){
 $path=if([IO.Path]::IsPathRooted($inputState.path)){$inputState.path}else{Join-Path $root $inputState.path}
 $after=Hash $path
 [ordered]@{path=$inputState.path;beforeSha256=$inputState.sha256;afterSha256=$after;unchanged=$after -eq $inputState.sha256}
})
if(@($protected|Where-Object {-not $_.unchanged}).Count){throw 'Protected inputs changed.'}
SaveJson ([ordered]@{schema='apollo-api-v5-protected-inputs-v1';allUnchanged=$true;inputs=$protected}) (Join-Path $owned 'protected-hashes.json')

$lines=@(Get-Content (Join-Path $evidence 'original-jdk8-verbose.txt'))
$class='';$member='';$attributeRecords=@(for($i=0;$i -lt $lines.Count;$i++){
 $line=$lines[$i]
 if($line -match '^Classfile .*lunar-original\.jar!/(.+\.class)$'){$class=$Matches[1];$member=''}
 if($line -match '^  \S.*[;{]$'){$member=$line.Trim()}
 if($line -match '^    Runtime(Invisible|Visible)TypeAnnotations:'){
  [ordered]@{entry=$class;memberDeclaration=$member;attribute=$line.Trim().TrimEnd(':');disassemblyLine=$i+1;excerpt=@($lines[$i..([Math]::Min($i+7,$lines.Count-1))])}
 }
})
SaveJson ([ordered]@{schema='apollo-api-v5-original-attribute-boundaries-v1';disassembly='evidence/original-jdk8-verbose.txt';disassemblySha256=(Hash (Join-Path $evidence 'original-jdk8-verbose.txt'));observations=$attributeRecords;note='Read-only original inspection, not strict comparison. An unsupported original attribute blocks full-closure acceptance; no assertion that it is the only difference.'}) (Join-Path $evidence 'original-attribute-boundaries.json')

$ordinary=@($registered.emittedClasses.entry|Sort-Object)
if($ordinary.Count -ne 4 -or @($ordinary|Where-Object {$_ -in $selection.ordinaryBaselineEntries -or $_ -in $selection.adaptedBaselineEntries -or $_ -in $prep.historicalHolderEntries}).Count){throw 'New-entry baseline overlap or count mismatch.'}
$dispositions=@(foreach($source in $prep.sourceEvidence){
 $observations=@(foreach($trial in $trials){
  $closure=@($trial.closures|Where-Object {$_.source -eq $source.source})[0]
  if(-not $closure){continue}
  $strict=Get-Content (Join-Path $root $trial.strictCompact) -Raw|ConvertFrom-Json -Depth 100
  [ordered]@{trial=$trial.name;compileExit=$trial.runnerResult.compile_exit;closure=$closure;strictResults=@($strict.results|Where-Object {$_.entry -in $closure.expectedOriginalEntries})}
 })
 $boundary=@($attributeRecords|Where-Object {$_.entry -in $source.originalClasses.entry})
 $accepted=$source.source -in $registered.sourceStates.source
 if(-not $observations.Count -and -not $boundary.Count){throw ('Unexplained uncompiled selected source '+$source.source)}
 if((Hash (Join-Path $root $source.rawPath)) -ne $source.rawSha256 -or (Hash (Join-Path $root $source.candidatePath)) -ne $source.rawSha256){throw 'Unexpected candidate/raw source change.'}
 [ordered]@{source=$source.source;rawPath=$source.rawPath;candidatePath=$source.candidatePath;rawSha256=$source.rawSha256;candidateSha256=(Hash (Join-Path $root $source.candidatePath));byteIdenticalToRaw=$true;originalClasses=$source.originalClasses;compilerAttempted=[bool]$observations.Count;accepted=$accepted;disposition=if($accepted){'NEW_ORDINARY_COMPLETE_SOURCE_MATCH'}elseif($observations.Count){'EXCLUDED_STRICT_MISMATCH_COMPLETE_SOURCE_CLOSURE'}else{'NOT_COMPILED_ORIGINAL_UNSUPPORTED_ATTRIBUTE_BOUNDARY'};observations=$observations;originalAttributeBoundaries=$boundary;partialNestedAcceptance=$false}
})
SaveJson $dispositions (Join-Path $evidence 'source-dispositions.json')

$readbacks=@(foreach($trial in $trials){
 $output=Join-Path $proof $trial.name
 $fullPath=Join-Path $output 'class-equivalence.json'
 if((Hash $fullPath) -ne $trial.fullComparisonSha256){throw 'Build strict report hash drift.'}
 $full=Get-Content $fullPath -Raw|ConvertFrom-Json -Depth 100
 $compact=Get-Content (Join-Path $root $trial.strictCompact) -Raw|ConvertFrom-Json -Depth 100
 $originalOnlyCount=@($full.original_only).Count
 $full.PSObject.Properties.Remove('original_only')
 if((ConvertTo-Json -InputObject $full -Depth 100 -Compress) -cne (ConvertTo-Json -InputObject $compact -Depth 100 -Compress)){throw 'Compact report loses a property other than original_only.'}
 if($originalOnlyCount -ne $compact.original_only_count){throw 'Original-only count differs.'}
 $archivePath=Join-Path $root $trial.classArchive
 if((Hash $archivePath) -ne $trial.classArchiveSha256){throw 'Emitted class archive drift.'}
 $zip=[IO.Compression.ZipFile]::OpenRead($archivePath)
 try{
  $classReadback=@($zip.Entries|Where-Object {$_.FullName.EndsWith('.class')}|ForEach-Object {
   $stream=$_.Open();$memory=[IO.MemoryStream]::new()
   try{$stream.CopyTo($memory);$bytes=$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}
   $entry=$_.FullName.Replace('\','/')
   $sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
   $record=@($trial.emittedClasses|Where-Object {$_.entry -eq $entry})[0]
   $strictRecord=@($compact.results|Where-Object {$_.entry -eq $entry})[0]
   if(-not $record -or -not $strictRecord -or $sha -ne $record.sha256 -or $sha -ne $strictRecord.recompiled_sha256){throw 'Class archive/strict result/hash mismatch.'}
   [ordered]@{entry=$entry;sha256=$sha;strictStatus=$strictRecord.status;byteCount=$bytes.Length}
  }|Sort-Object {$_.entry})
  if($classReadback.Count -ne $trial.emittedClasses.Count -or $classReadback.Count -ne $compact.selected -or $zip.Entries.Count -ne $classReadback.Count){throw 'Missing, extra, or non-class archived output.'}
 }finally{$zip.Dispose()}
 foreach($state in $trial.sourceStates){if((Hash (Join-Path $root $state.snapshot)) -ne $state.sha256){throw 'Trial source snapshot changed.'}}
 [ordered]@{trial=$trial.name;fullStrictReportSha256=$trial.fullComparisonSha256;compactPreservesAllPropertiesExceptOriginalOnly=$true;originalOnlyCount=$originalOnlyCount;allSourcesReadBack=$true;classArchive=$trial.classArchive;classArchiveSha256=$trial.classArchiveSha256;allEmittedEntriesPreservedAndStrictlyCompared=$true;classes=$classReadback}
})
$archive=[IO.Compression.ZipFile]::OpenRead($original)
try{
 $originalReadback=@(foreach($source in $prep.sourceEvidence){foreach($expected in $source.originalClasses){
  $entry=$archive.GetEntry($expected.entry);if(-not $entry){throw 'Original entry missing at final readback.'}
  $stream=$entry.Open();$memory=[IO.MemoryStream]::new()
  try{$stream.CopyTo($memory);$bytes=$memory.ToArray()}finally{$stream.Dispose();$memory.Dispose()}
  $sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
  if($sha -ne $expected.sha256){throw 'Original entry bytes changed.'}
  [ordered]@{entry=$expected.entry;sha256=$sha;major=[int]$bytes[6]*256+[int]$bytes[7]}
 }})
}finally{$archive.Dispose()}
SaveJson ([ordered]@{schema='apollo-api-v5-readback-v1';compilerRepeated=$false;oracleRepeated=$false;targetClassesLoadedOrExecuted=$false;allOriginalClassBytesReadBack=$originalReadback;trialReadbacks=$readbacks}) (Join-Path $evidence 'evidence-readback.json')
$metrics=@(foreach($trial in $trials){
 $strict=Get-Content (Join-Path $root $trial.strictCompact) -Raw|ConvertFrom-Json -Depth 100
 [ordered]@{trial=$trial.name;sourceCount=$trial.sourceCount;runnerExit=$trial.runnerExit;compilerExit=$trial.runnerResult.compile_exit;verifierExit=$trial.runnerResult.verification_exit;status=$trial.runnerResult.status;emitted=$trial.emittedClasses.Count;matched=$strict.matched;mismatched=$strict.mismatched;unresolved=$strict.unresolved;ordinaryRegistered=$trial.name -eq 'registered'}
})
SaveJson ([ordered]@{schema='apollo-api-v5-final-evidence-v1';originalJarSha256=(Hash $original);oracleSha256=(Hash $verifier);runnerSha256=(Hash $runner);registeredManifest=(Relative $registeredManifest);registeredManifestSha256=(Hash $registeredManifest);originalInspectedSourceCount=$dispositions.Count;originalInspectedClassCount=$originalReadback.Count;compiledDistinctSourceCount=@($dispositions|Where-Object {$_.compilerAttempted}).Count;notCompiledAttributeBoundarySourceCount=@($dispositions|Where-Object {-not $_.compilerAttempted}).Count;newOrdinaryEntries=$ordinary;newAdaptedEntries=@();completeSelectedFailureSources=@($dispositions|Where-Object {$_.compilerAttempted -and -not $_.accepted}|ForEach-Object {$_.source});unacceptedMatchingFragments=@('com/lunarclient/apollo/version/ApolloVersionManager$1.class');baselineOrdinaryCount=155;baselineAdaptedCount=23;ordinaryBaselineOverlap=@();adaptedBaselineOverlap=@();historical92Overlap=@();compilerExperimentCount=2;exploratoryCompilerExperimentCount=1;registeredSubsetCompilerExperimentCount=1;compilerExperimentLimit=3;additionalRegisteredSubsetLimit=1;strictInvocationCount=2;trialMetrics=$metrics;allProtectedInputsUnchanged=$true;all33CandidateSourcesByteIdenticalToRaw=$true;sourceRepairs=@();allNestedAndFailedOutputsArchived=$true;oldCompilersOrOracleReplayed=$false;wholeClientParity=$false;runtimeTested=$false;sourceTextIdentityClaim=$false;limits=@('Only four small source closures are newly accepted, not their original dependency implementations.','The 25 uncompiled source closures have read-only original metadata boundaries; they have no fresh strict result and no parity claim.','The four failed attempted source closures remain excluded, including the matching version-manager nested fragment.','Structural equality is under unchanged resolved-class-structure-v1 debug/constant-pool policy, not raw byte equality, JVM type-flow, linkage, target execution, or whole-client/runtime equivalence.')}) (Join-Path $evidence 'evidence.json')
Write-Output ('finalized ordinary='+$ordinary.Count+' adapted=0 compiledSources='+@($dispositions|Where-Object {$_.compilerAttempted}).Count+' failedSources='+@($dispositions|Where-Object {$_.compilerAttempted -and -not $_.accepted}).Count+' boundarySources='+@($dispositions|Where-Object {-not $_.compilerAttempted}).Count+' archivedEmitted='+@($readbacks|ForEach-Object {$_.classes}).Count+' protectedInputs='+$protected.Count)
