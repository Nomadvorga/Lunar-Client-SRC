. (Join-Path $PSScriptRoot 'common.ps1')
AssertUnsealed
if((Test-Path $evidence) -or (Test-Path $build)){throw 'Preparation already started; never replay a partial preparation blindly.'}
$oldInventoryPath=Join-Path $prior 'inventory.json'
if((Hash $oldInventoryPath) -ne '2d304bebcd43f10a251609836f6d59a529f559327c246efcef61f0d770ee0940'){throw 'Immutable initial inventory identity differs.'}
$oldInventory=Get-Content $oldInventoryPath -Raw|ConvertFrom-Json -Depth 100
if($oldInventory.files.Count -ne 92){throw 'Expected immutable 92-artifact initial block.'}
foreach($file in $oldInventory.files){$path=Join-Path $root $file.path;if((Hash $path) -ne $file.sha256 -or (Get-Item -LiteralPath $path).Length -ne $file.bytes){throw ('Immutable initial artifact differs: '+$file.path)}}
$trialPath=Join-Path $prior 'evidence/trials/raw-supported/trial.json'
$reportPath=Join-Path $prior 'evidence/trials/raw-supported/strict.compact.json'
$archivePath=Join-Path $prior 'evidence/trials/raw-supported/emitted-classes.zip'
$trial=Get-Content $trialPath -Raw|ConvertFrom-Json -Depth 100
$report=Get-Content $reportPath -Raw|ConvertFrom-Json -Depth 100
$prep=Get-Content (Join-Path $prior 'evidence/preparation.json') -Raw|ConvertFrom-Json -Depth 100
if($trial.runnerResult.compile_exit -ne 0 -or $trial.emittedClasses.Count -ne 9 -or $report.selected -ne 9 -or $report.matched -ne 5 -or $report.mismatched -ne 4 -or $report.unresolved -ne 0){throw 'Authentic full-nine-class trial facts differ.'}
if((Hash $archivePath) -ne $trial.classArchiveSha256){throw 'Authentic compiler archive hash differs.'}
if((Hash $original) -ne '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441' -or (Hash $oracle) -ne 'cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991' -or (Hash $pruner) -ne '432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6'){throw 'Original/pruner/oracle source identity differs.'}
$oldToolInventoryPath=Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v4/evidence/build-artifact-inventory.json'
$oldToolInventory=Get-Content $oldToolInventoryPath -Raw|ConvertFrom-Json -Depth 100
$oldPrunerSource=Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v4/evidence/tool-sources/PruneDeadFrameLocals.java'
if((Hash $oldPrunerSource) -ne (Hash $pruner)){throw 'Previously compiled pruning source differs.'}
$prunerClasses=@($oldToolInventory|Where-Object {$_.path -match '/tool-classes/PruneDeadFrameLocals(\$[^/]*)?\.class$'})
if($prunerClasses.Count -ne 11){throw 'Expected complete 11-class unchanged pruning tool closure.'}
foreach($record in $prunerClasses){if((Hash (Join-Path $root $record.path)) -ne $record.sha256){throw 'Precompiled pruning helper does not match historical build inventory.'}}
$verifierCompilationPath=Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v5/evidence/commands/tool-compile.command.json'
$verifierCompilationResultPath=Join-Path $root 'decompiled/roundtrip-candidates/hud-editor-v5/evidence/commands/tool-compile.result.json'
$verifierCompilation=Get-Content $verifierCompilationPath -Raw|ConvertFrom-Json -Depth 100
$verifierCompilationResult=Get-Content $verifierCompilationResultPath -Raw|ConvertFrom-Json -Depth 100
$verifierSourceRecord=@($verifierCompilation.inputs|Where-Object {$_.path -eq 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'})[0]
if($verifierCompilationResult.exitCode -ne 0 -or $verifierSourceRecord.sha256 -ne (Hash $oracle)){throw 'Existing verifier compilation is not bound to unchanged oracle source.'}
$verifierClasses=@(Get-ChildItem (Join-Path $root 'fabric-mod/build/hud-editor-v5-proof/tools') -Filter 'RecoveredClassVerifier*.class' -File|Sort-Object Name)
if($verifierClasses.Count -ne 15){throw 'Expected complete existing verifier helper closure.'}
$dependencyPaths=@('asm-9.8.jar','asm-tree-9.8.jar','asm-analysis-9.8.jar'|ForEach-Object {Join-Path $root ('decompiled/roundtrip-candidates/hud-editor-v5/dependencies/'+$_)})
foreach($path in $dependencyPaths){$rec=@($verifierCompilation.inputs|Where-Object {$_.path -eq (Relative $path)})[0];if(-not $rec -or (Hash $path) -ne $rec.sha256){throw 'ASM dependency does not match saved compiler receipt.'}}
$baseline=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$ordinaryPath=Join-Path $baseline 'cumulative-ledger.json';$adaptedPath=Join-Path $baseline 'adapted-class-index.json'
$ordinary=@((Get-Content $ordinaryPath -Raw|ConvertFrom-Json -Depth 100).structurally_matched_entries_any_batch)
$adapted=@((Get-Content $adaptedPath -Raw|ConvertFrom-Json -Depth 100).classes.entry)
$priorFour=@((Get-Content (Join-Path $prior 'evidence/trials/registered/strict.compact.json') -Raw|ConvertFrom-Json -Depth 100).results.entry)
if($ordinary.Count -ne 155 -or $adapted.Count -ne 23 -or $priorFour.Count -ne 4){throw 'Baseline/prior-four identity inventory differs.'}
New-Item -ItemType Directory -Force $evidence,(Join-Path $evidence 'commands'),(Join-Path $owned 'sources'),(Join-Path $owned 'tools'),(Join-Path $owned 'dependencies'),(Join-Path $build 'raw-classes'),(Join-Path $build 'tool-classes')|Out-Null
$zip=[IO.Compression.ZipFile]::OpenRead($archivePath);$jar=[IO.Compression.ZipFile]::OpenRead($original)
try{
 $fullScopeReadback=@($zip.Entries|ForEach-Object {
  $bytes=ReadZipBytes $_;$entry=$_.FullName.Replace('\','/');$sha=ByteHash $bytes
  $record=@($trial.emittedClasses|Where-Object {$_.entry -eq $entry})[0];$strict=@($report.results|Where-Object {$_.entry -eq $entry})[0]
  if(-not $record -or -not $strict -or $record.sha256 -ne $sha -or $strict.recompiled_sha256 -ne $sha){throw 'Full-nine archive/report/inventory readback differs.'}
  [ordered]@{entry=$entry;sha256=$sha;bytes=$bytes.Length;previousStrictStatus=$strict.status;copiedToNewSelection=$entry -in @($sources|ForEach-Object {$_.Substring(0,$_.Length-5)+'.class'})}
 }|Sort-Object {$_.entry})
 if($fullScopeReadback.Count -ne 9 -or @($fullScopeReadback.entry|Sort-Object -Unique).Count -ne 9){throw 'Full prior output scope is not exactly nine distinct classes.'}
 $closures=@(foreach($source in $sources){
  $stem=$source.Substring(0,$source.Length-5)
  $expected=@($jar.Entries|Where-Object {$_.FullName -eq ($stem+'.class') -or ($_.FullName.StartsWith($stem+'$') -and $_.FullName.EndsWith('.class'))}|ForEach-Object {$_.FullName}|Sort-Object)
  $emitted=@($fullScopeReadback.entry|Where-Object {$_ -eq ($stem+'.class') -or $_.StartsWith($stem+'$')}|Sort-Object)
  $oldClosure=@($trial.closures|Where-Object {$_.source -eq $source})[0]
  if($expected.Count -ne 1 -or ($expected -join "`n") -cne ($emitted -join "`n") -or ($expected -join "`n") -cne (@($oldClosure.expectedOriginalEntries|Sort-Object) -join "`n") -or $oldClosure.missingOriginalEntries.Count -or $oldClosure.extraEmittedEntries.Count){throw 'Original/emitted source closure is incomplete or unexpected.'}
  if(@($expected|Where-Object {$_ -in $ordinary -or $_ -in $adapted -or $_ -in $priorFour}).Count){throw 'Baseline or prior-four overlap.'}
  $sourceState=@($trial.sourceStates|Where-Object {$_.source -eq $source})[0]
  $raw=Join-Path $root ('decompiled/render-complete/raw/'+$source);$candidate=Join-Path $prior ('sources/'+$source);$snapshot=Join-Path $root $sourceState.snapshot
  if((Hash $raw) -ne $sourceState.rawSha256 -or (Hash $candidate) -ne $sourceState.sha256 -or (Hash $snapshot) -ne $sourceState.sha256 -or $sourceState.rawSha256 -ne $sourceState.sha256){throw 'Current raw/source/snapshot bytes differ from authenticated compiler input.'}
  $sourceTarget=Join-Path $owned ('sources/'+$source);New-Item -ItemType Directory -Force (Split-Path $sourceTarget)|Out-Null;Copy-Item -LiteralPath $snapshot -Destination $sourceTarget
  $strict=@($report.results|Where-Object {$_.entry -in $expected})[0]
  if($strict.status -ne 'MISMATCH' -or -not $strict.differences.Count -or @($strict.differences|Where-Object {$_.fact -notmatch '/Code/StackMapTable$'}).Count){throw 'Selected raw failure is not solely StackMapTable.'}
  $classBytes=ReadZipBytes ($zip.GetEntry($expected[0]));$originalBytes=ReadZipBytes ($jar.GetEntry($expected[0]))
  if((ByteHash $originalBytes) -ne $strict.original_sha256){throw 'Original bytes differ from authenticated strict result.'}
  $classTarget=Join-Path $build ('raw-classes/'+$expected[0]);New-Item -ItemType Directory -Force (Split-Path $classTarget)|Out-Null;[IO.File]::WriteAllBytes($classTarget,$classBytes)
  [ordered]@{source=$source;sourceSha256=$sourceState.sha256;rawSource=(FileRecord $raw);previousCandidate=(FileRecord $candidate);authenticCompilerSnapshot=(FileRecord $snapshot);carriedSource=(FileRecord $sourceTarget);expectedOriginalEntries=$expected;completeEmittedEntries=$emitted;missingEntries=@();extraEntries=@();originalClassSha256=$strict.original_sha256;authenticCompilerClassSha256=$strict.recompiled_sha256;previousStrictResult=$strict;rawClassBytesCopiedWithoutChange=(Hash $classTarget) -eq $strict.recompiled_sha256}
 })
}finally{$zip.Dispose();$jar.Dispose()}
Copy-Item -LiteralPath $reportPath -Destination (Join-Path $evidence 'carried-raw-full-scope-strict.compact.json')
$rawArchive=ArchiveClasses (Join-Path $build 'raw-classes') (Join-Path $evidence 'raw-three-complete-closures.zip')
$toolCarries=@(foreach($record in $prunerClasses){
 $inputPath=Join-Path $root $record.path;$destination=Join-Path $build ('tool-classes/'+[IO.Path]::GetFileName($inputPath));Copy-Item -LiteralPath $inputPath -Destination $destination
 [ordered]@{kind='unchanged-pruner-helper';originalPath=$record.path;sha256=$record.sha256;historicalBuildInventory=(Relative $oldToolInventoryPath);historicalBuildInventorySha256=(Hash $oldToolInventoryPath);copied=(FileRecord $destination)}
};foreach($file in $verifierClasses){
 $destination=Join-Path $build ('tool-classes/'+$file.Name);Copy-Item -LiteralPath $file.FullName -Destination $destination
 [ordered]@{kind='unchanged-verifier-helper';originalPath=(Relative $file.FullName);sha256=(Hash $file.FullName);historicalCompilerCommand=(Relative $verifierCompilationPath);historicalCompilerCommandSha256=(Hash $verifierCompilationPath);historicalCompilerResultSha256=(Hash $verifierCompilationResultPath);copied=(FileRecord $destination)}
})
$toolArchive=ArchiveClasses (Join-Path $build 'tool-classes') (Join-Path $owned 'tools/unchanged-precompiled-tools.jar')
foreach($path in @($pruner,$oracle)){Copy-Item -LiteralPath $path -Destination (Join-Path $owned ('tools/'+[IO.Path]::GetFileName($path)))}
$dependencies=@(foreach($path in $dependencyPaths){$destination=Join-Path $owned ('dependencies/'+[IO.Path]::GetFileName($path));Copy-Item -LiteralPath $path -Destination $destination;[ordered]@{input=(FileRecord $path);copy=(FileRecord $destination)}})
Copy-Item -LiteralPath $verifierCompilationPath -Destination (Join-Path $evidence 'historical-tool-compilation.command.json')
Copy-Item -LiteralPath $verifierCompilationResultPath -Destination (Join-Path $evidence 'historical-tool-compilation.result.json')
$snapshotText="# prune-dead-frame-locals-input-v1`n"+((@($closures|ForEach-Object {$_.authenticCompilerClassSha256+"`t"+$_.completeEmittedEntries[0]}|Sort-Object {($_ -split "`t")[1]}) -join "`n")+"`n")
[IO.File]::WriteAllText((Join-Path $evidence 'expected-input.tsv'),$snapshotText,[Text.UTF8Encoding]::new($false))
$inputPaths=@($oldInventory.files|ForEach-Object {Join-Path $root $_.path})+@($oldInventoryPath,$original,$pruner,$oracle,$java,$oldToolInventoryPath,$oldPrunerSource,$verifierCompilationPath,$verifierCompilationResultPath,$ordinaryPath,$adaptedPath)+@($prunerClasses|ForEach-Object {Join-Path $root $_.path})+@($verifierClasses.FullName)+@($dependencyPaths)+@($closures|ForEach-Object {Join-Path $root $_.rawSource.path})
$protected=@($inputPaths|Sort-Object -Unique|ForEach-Object {FileRecord $_})
SaveJson ([ordered]@{schema='apollo-api-frame-v5-protected-before-v1';inputs=$protected;immutableInitialInventorySha256=(Hash $oldInventoryPath);immutableInitialArtifactCount=92}) (Join-Path $evidence 'protected-before.json')
SaveJson ([ordered]@{schema='apollo-api-frame-v5-authentic-carry-v1';authorization='Narrow follow-up authorized after immutable initial block commit a536a51c31ab28f2773ee8279d8bfe99141577ce; no Git invocation used.';oldCompilerReplayed=$false;oldOracleReplayed=$false;newCompilationAllowed=$false;initial92ArtifactsVerified=$true;initialInventory=(FileRecord $oldInventoryPath);priorTrial=(FileRecord $trialPath);priorFullSelectedReport=(FileRecord $reportPath);priorRawArchive=(FileRecord $archivePath);priorCompilerArguments=(FileRecord (Join-Path $prior 'evidence/trials/raw-supported/compiler.args'));priorCompilerInvocation=(FileRecord (Join-Path $prior 'evidence/trials/raw-supported/invocation.json'));priorCompileReport=(FileRecord (Join-Path $prior 'evidence/trials/raw-supported/report.json'));priorFullNineOutputReadback=$fullScopeReadback;selectedCompleteClosures=$closures;rawClassArchive=$rawArchive;toolArchive=$toolArchive;carriedPrecompiledToolClasses=$toolCarries;pruningSource=(FileRecord $pruner);oracleSource=(FileRecord $oracle);dependencies=$dependencies;newlyWrittenExpectedInputSnapshot=(FileRecord (Join-Path $evidence 'expected-input.tsv'));toolSnapshotInvocationCount=0;originalFramesOrCodeUsedByTransformation=$false;ordinaryBaselineCount=155;adaptedBaselineCount=23;priorFourOrdinaryEntries=$priorFour;overlapWithAnyAcceptedBaseline=@();plannedUniformPolicy='One unchanged PruneDeadFrameLocals --encoding compact invocation across all three complete carried source closures. No constant-pool addition, COMPUTE_FRAMES, original frames/code, fallback, bypass or partial-source selection.';budgets=[ordered]@{compilerInvocations=0;pruningInvocations=1;newStrictInvocationsOnlyAfterWholeStageSuccess=1};readOnlyExplorationNote='An initial broad glob for already compiled helper classes timed out after30s; no compilation or stage invocation occurred. Exact historical helper paths were then read.'}) (Join-Path $evidence 'carry-receipt.json')
Write-Output ('prepared carriedSources='+$closures.Count+' rawClassCount='+@($closures|ForEach-Object {$_.completeEmittedEntries}).Count+' priorScope=9 protectedInputs='+$protected.Count+' compiledToolsCarried='+$toolCarries.Count+' newCompilation=0')
