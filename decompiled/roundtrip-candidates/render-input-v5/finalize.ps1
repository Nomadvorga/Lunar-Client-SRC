$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
$inventory=Join-Path $scope 'inventory.json'
if(Test-Path -LiteralPath $inventory){throw 'Terminal inventory already exists; sealed scope'}
Protect

# Preserve the historical adaptation chain as receipts only. Never replay it.
$history=@(
 'synthetic-method-names.tsv',
 'evidence/method-restoration-audit.json',
 'evidence/selected-source-provenance.json',
 'evidence/namespace-view-summary.json',
 'evidence/namespace-selected-entry-audit.json',
 'evidence/namespace-build-view-command.json',
 'evidence/namespace-build-view-result.json',
 'evidence/experiment-03-restore-types-command.json',
 'evidence/experiment-03-restore-types-result.json',
 'evidence/experiment-03-restore-method-names-command.json',
 'evidence/experiment-03-restore-method-names-result.json'
)
foreach($p in $history){
 $dest=Join-Path $evidence ('historical-'+[IO.Path]::GetFileName($p))
 if(Test-Path -LiteralPath $dest){throw "Historical destination exists: $dest"}
 [IO.File]::Copy((Join-Path $old $p),$dest,$false)
}
foreach($name in @('artifacts.json','audit.jsonl','summary.json')){
 [IO.File]::Copy((Join-Path $oldBuild "experiment-03/restored/$name"),(Join-Path $evidence "historical-inverse-types-$name"),$false)
}

$baseReport=Get-Content -LiteralPath (Join-Path $evidence 'base-pruned-strict.json') -Raw | ConvertFrom-Json
$compositeReport=Get-Content -LiteralPath (Join-Path $evidence 'composite-trial-01-named-strict.json') -Raw | ConvertFrom-Json
$baseFacts=Get-Content -LiteralPath (Join-Path $evidence 'base-pruned-all-differences.json') -Raw | ConvertFrom-Json
$compositeFacts=Get-Content -LiteralPath (Join-Path $evidence 'composite-trial-01-named-all-differences.json') -Raw | ConvertFrom-Json
$baseGate=Get-Content -LiteralPath (Join-Path $evidence 'base-frame-only-gate-all-differences.json') -Raw | ConvertFrom-Json
if($baseReport.selected -ne 1 -or $baseReport.matched -ne 1 -or $baseReport.results[0].entry -cne "$base.class"){throw 'Base final strict result differs from expected complete unit'}
if($compositeReport.selected -ne 1 -or $compositeReport.mismatched -ne 1 -or $compositeReport.results[0].entry -cne "$composite.class"){throw 'Composite final strict result differs from expected complete unit'}
if($baseFacts.results[0].allDifferenceCount -ne 0 -or $compositeFacts.results[0].allDifferenceCount -ne 14){throw 'Final all-fact counts drift'}
foreach($diff in $compositeFacts.results[0].allDifferences){if(-not $diff.fact.EndsWith('/Code/StackMapTable')){throw 'Unreported non-frame composite difference'}}
foreach($diff in $baseGate.results[0].allDifferences){if(-not $diff.fact.EndsWith('/Code/StackMapTable')){throw 'Unsafe base transformation fact'}}

$ledgerPath='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/cumulative-ledger.json'
$indexPath='fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle/adapted-class-index.json'
$ledger=Get-Content -LiteralPath (Abs $ledgerPath) -Raw | ConvertFrom-Json
$index=Get-Content -LiteralPath (Abs $indexPath) -Raw | ConvertFrom-Json
$ordinary=@($ledger.structurally_matched_entries_any_batch)
$adapted=@($index.classes | ForEach-Object entry)
if($ordinary.Count -ne 155 -or $adapted.Count -ne 23){throw 'Frozen baseline count drift'}
$match=$baseReport.results[0]
if($ordinary -ccontains $match.entry -or $adapted -ccontains $match.entry){throw 'New adapted match overlaps frozen baseline'}
SaveJson (Join-Path $evidence 'baseline-novelty.json') @{
 ordinaryBaseline=(Record $ledgerPath);adaptedBaseline=(Record $indexPath)
 ordinaryUnique=155;adaptedUnique=23;newOrdinaryEntries=@();newAdaptedEntries=@($match.entry)
 ordinaryOverlap=@();adaptedOverlap=@();concurrentV5AdditionsNotCounted=$true
}

# Verify every completed invocation and every then-current immutable input.
$commands=@(Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json' | Where-Object {-not $_.Name.StartsWith('historical-')} | Sort-Object Name)
$processes=@()
foreach($f in $commands){
 $id=$f.Name.Substring(0,$f.Name.Length-'-command.json'.Length)
 $resultPath=Join-Path $evidence "$id-result.json"
 if(-not(Test-Path -LiteralPath $resultPath)){throw "Unfinished measured command: $id"}
 $command=Get-Content -LiteralPath $f.FullName -Raw | ConvertFrom-Json
 $result=Get-Content -LiteralPath $resultPath -Raw | ConvertFrom-Json
 if($result.timedOut){throw "Timed-out subprocess: $id"}
 if((Hash $command.executable) -cne $command.executableSha256){throw "Executable drift: $id"}
 foreach($pin in $command.inputs){if((Hash $pin.path) -cne $pin.sha256){throw "Measured input drift: $id / $($pin.path)"}}
 if((Hash (Join-Path $evidence "$id-stdout.log")) -cne $result.stdoutSha256 -or (Hash (Join-Path $evidence "$id-stderr.log")) -cne $result.stderrSha256){throw "Log drift: $id"}
 $processes+=@{id=$id;exitCode=$result.exitCode;command=(Record $f.FullName);result=(Record $resultPath)}
}
SaveJson (Join-Path $evidence 'all-measured-invocations.json') $processes

$emitted=@()
foreach($root in @('base-input','base-pruned','composite-trial-01/classes','composite-trial-01/restored/classes','composite-trial-01/named-classes')){
 $directory=Join-Path $build $root
 $files=ClassFiles $directory
 if($files.Count -ne 1){throw "Expected one complete source-unit output at $root"}
 $emitted+=@{stage=$root;allEmittedSelected=$true;classes=@($files | ForEach-Object {Record $_})}
}
SaveJson (Join-Path $evidence 'complete-output-coverage.json') $emitted

$oldSource=Join-Path $old "adapted-sources/$composite.java"
$newSource=Join-Path $scope "sources/$composite.java"
$a=[IO.File]::ReadAllLines($oldSource);$b=[IO.File]::ReadAllLines($newSource)
$patch=@('--- '+(Rel $oldSource),'+++ '+(Rel $newSource),"@@ -1,$($a.Count) +1,$($b.Count) @@")
$patch+=@($a | ForEach-Object {'-'+$_});$patch+=@($b | ForEach-Object {'+'+$_})
[IO.File]::WriteAllText((Join-Path $evidence 'composite-source.patch'),(($patch -join "`n")+"`n"),[Text.UTF8Encoding]::new($false))
SaveJson (Join-Path $evidence 'source-provenance.json') @{
 base=@{source=(Record (Join-Path $scope "sources/$base.java"));historicalSource=(Record (Join-Path $old "experiment-03-source/$base.java"));changed=$false;compilerReplay=$false;receipt=(Record (Join-Path $evidence 'historical-no-replay-receipt.json'))}
 composite=@{historicalSource=(Record $oldSource);newSource=(Record $newSource);patch=(Record (Join-Path $evidence 'composite-source.patch'));bytecodeBasis=(Record (Join-Path $scope 'source-repairs.md'));compilerTrials=1;compilerTrialLimit=3}
 ordinaryNewCompilerExperiments=0;adaptedNewCompilerExperiments=1;originalRuntimeOrClientExecuted=$false
}

$javapPath=Join-Path $evidence 'composite-trial-01-javap-stdout.log'
$classConstants=@([IO.File]::ReadAllLines($javapPath) | Where-Object {$_ -match '^\s*#\d+\s+=\s+Class\s+'} | ForEach-Object {($_ -split '//',2)[1].Trim()})
$requiredKeyboardClass='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
if($classConstants.Count -eq 0 -or $classConstants -ccontains $requiredKeyboardClass){throw 'Known pruning CP preflight changed; inspect rather than claiming historical rejection still applies'}
SaveJson (Join-Path $evidence 'composite-known-pruning-blocker.json') @{
 status='NOT_ATTEMPTED_KNOWN_CONSTANT_CLASS_BLOCKER';candidate=(Record (Join-Path $build "composite-trial-01/named-classes/$composite.class"))
 inspectedJavap=(Record $javapPath);constantClassEntries=$classConstants;requiredClass=$requiredKeyboardClass;requiredClassConstantPresent=$false
 historicalRejection=(Record (Join-Path $evidence 'historical-frame-prune-rejection-report.json'))
 pruneInvoked=$false;partialRejectedOutputUsed=$false;constantPoolInjection=$false;originalFrameOrCodeGraft=$false
 explanation='Current complete composite output independently retains the known candidate CONSTANT_Class absence. No unchanged failed transformation was retried.'
}

SaveJson (Join-Path $evidence 'final-selected-summary.json') @{
 schema='render-input-v5-final-selected-v1';selectedSourceOwners=@($base,$composite);selectedClassCount=2
 completeMatchingIndependentSourceUnits=1;completeFailingIndependentSourceUnits=1
 ordinary=@{newMatches=@();newCompilerExperiments=0;reason='No replay of known namespace-collision ordinary trial'}
 adapted=@{newMatches=@($match);compositeCompileExitCode=0;newCompilerExperiments=1;sourceTrialLimit=3}
 base=@{facts=$baseFacts.results[0].baselineFactCount;equalFacts=$baseFacts.results[0].equalFactCount;allRemainingDifferences=@();report=(Record (Join-Path $evidence 'base-pruned-strict.json'));frameOnlyGate=(Record (Join-Path $evidence 'base-frame-only-gate-all-differences.json'))}
 composite=@{status='MISMATCH';baselineFacts=703;candidateFacts=703;equalFacts=689;instructionDifferences=0;stackMapTableDifferences=14;allRemainingDifferences=$compositeFacts.results[0].allDifferences;strictReport=(Record (Join-Path $evidence 'composite-trial-01-named-strict.json'));allFacts=(Record (Join-Path $evidence 'composite-trial-01-named-all-differences.json'));pruningAttempted=$false;reason='Known candidate CONSTANT_Class absence remains unsupported by unchanged compact pruning policy; no retry, injection, partial-output oracle or graft.'}
 unresolvedCount=0;missingOriginalCount=0;fullSlicePass=$false;wholeClientOrRuntimeEquivalence=$false
 measuredProcessCount=$processes.Count;diagnosticScriptFailures=3
}

# Preserve all generated compiler, transformer, tool and report outputs safely.
$buildFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File | Sort-Object FullName)
SaveJson (Join-Path $evidence 'build-output-manifest.json') @($buildFiles | ForEach-Object {Record $_})
$archive=Join-Path $evidence 'all-build-outputs.zip'
Add-Type -AssemblyName System.IO.Compression
$zip=[IO.Compression.ZipFile]::Open($archive,[IO.Compression.ZipArchiveMode]::Create)
try{
 foreach($f in $buildFiles){
  $entry=[IO.Path]::GetRelativePath($build,$f.FullName).Replace('\','/')
  [void][IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip,$f.FullName,$entry,[IO.Compression.CompressionLevel]::Optimal)
 }
}finally{$zip.Dispose()}
$check=[IO.Compression.ZipFile]::OpenRead($archive)
try{
 if($check.Entries.Count -ne $buildFiles.Count){throw 'Durable archive omitted generated outputs'}
 foreach($f in $buildFiles){
  $entry=$check.GetEntry([IO.Path]::GetRelativePath($build,$f.FullName).Replace('\','/'))
  if($null -eq $entry -or $entry.Length -ne $f.Length){throw 'Archive size/entry drift'}
  $stream=$entry.Open();try{$sha=[Security.Cryptography.SHA256]::HashData($stream);$sha=[Convert]::ToHexString($sha).ToLowerInvariant()}finally{$stream.Dispose()}
  if($sha -cne (Hash $f.FullName)){throw 'Archive byte identity drift'}
 }
}finally{$check.Dispose()}
SaveJson (Join-Path $evidence 'durable-archive-receipt.json') @{archive=(Record $archive);entryCount=$buildFiles.Count;everyEntryHashVerified=$true;containsOriginalClassBytes=$false;containsTargetCandidateAndOfflineToolClasses=$true;looseClassesOutsideBuild=0}

Protect
$before=Get-Content -LiteralPath (Join-Path $evidence 'protected-before.json') -Raw | ConvertFrom-Json
SaveJson (Join-Path $scope 'protected-hashes.json') @{
 schema='render-input-v5-protected-inputs-v1';status='UNCHANGED';protectedCount=@($before).Count
 files=@($before | ForEach-Object {@{path=$_.path;beforeSha256=$_.sha256;afterSha256=(Hash $_.path);unchanged=$true}})
}

$doc='fabric-mod/docs/deobfuscation/roundtrip/render-input-v5.md'
$manifest='fabric-mod/tools/deobfuscation/render-input-v5.json'
if(-not(Test-Path -LiteralPath (Join-Path $scope 'RESULT.md')) -or -not(Test-Path -LiteralPath (Abs $doc))){throw 'Write result and assigned documentation before final seal'}
$durable=@(Get-ChildItem -LiteralPath $scope -Recurse -File | Where-Object FullName -CNE $inventory | ForEach-Object FullName)+@((Abs $doc),(Abs $manifest))
SaveJson $inventory @{
 schema='render-input-v5-terminal-inventory-v1';scope='render-input-v5';inventorySelfExcluded=$true;durableOnly=$true
 files=@($durable | Sort-Object -Unique | ForEach-Object {Record $_})
}
# No writes follow this terminal inventory.
Write-Host ('Inventory SHA256: '+(Hash $inventory))
Write-Host ('Protected files unchanged: '+@($before).Count)
Write-Host ('Measured subprocesses: '+$processes.Count)
Write-Host ('Durable archive SHA256: '+(Hash $archive))
