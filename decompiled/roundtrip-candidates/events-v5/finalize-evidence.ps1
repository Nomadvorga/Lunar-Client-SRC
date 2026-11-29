param([switch]$Resume)
. (Join-Path $PSScriptRoot 'common.ps1')
$result=Join-Path $evidence 'final-result.json';if(Test-Path $result){throw 'Evidence finalization already started/completed'}
Add-Type -AssemblyName System.IO.Compression
$stages=@(
 @{name='01-result-event';directory='01-result-event/classes';kind='ordinary'},
 @{name='02-registration-interface';directory='02-registration-interface/classes';kind='compiler-failure'},
 @{name='03-registration-interface-fastutil';directory='03-registration-interface-fastutil/classes';kind='raw-mismatch'},
 @{name='04-registration-interface-distinct';directory='04-registration-interface-distinct/classes';kind='raw-mismatch'},
 @{name='04-registration-interface-restored';directory='04-registration-interface-restored';kind='adapted'}
)
$records=[Collections.Generic.List[object]]::new();$selected=[Collections.Generic.List[object]]::new()
if($Resume){
 foreach($row in @(Get-Content -LiteralPath (Join-Path $evidence 'all-selected-statuses.json') -Raw|ConvertFrom-Json)){$selected.Add($row)}
 foreach($row in @(Get-Content -LiteralPath (Join-Path $evidence 'class-archive-inventory.json') -Raw|ConvertFrom-Json)){$records.Add($row);if($row.archive -and (Hash (Join-Path $root $row.archive)) -ne $row.archiveSha256){throw 'Saved archive drifted'}}
}else{
foreach($stage in $stages){
 $dir=Join-Path $build $stage.directory
 $files=@(Get-ChildItem -LiteralPath $dir -Recurse -File -Filter '*.class')
 if(!$files.Count){$records.Add(@{stage=$stage.name;kind=$stage.kind;emitted=0;archived=0;reason='Compilation exit 1; real fastutil.Pair missing in this trial; diagnostic preserved'});continue}
 $archive=Join-Path $evidence "$($stage.name)-classes.zip"
 if(Test-Path $archive){throw 'Archive already exists; inspect partial finalization'}
 [IO.Compression.ZipFile]::CreateFromDirectory($dir,$archive,[IO.Compression.CompressionLevel]::Optimal,$false)
 $emitted=@(Get-Content -LiteralPath (Join-Path $evidence "$($stage.name)-emitted.json") -Raw|ConvertFrom-Json)
 $z=[IO.Compression.ZipFile]::OpenRead($archive)
 try{
  if($z.Entries.Count -ne $emitted.Count){throw 'ZIP selection size differs'}
  foreach($entry in $emitted){$e=$z.GetEntry($entry.entry);if(!$e){throw 'Emitted entry not archived'};$stream=$e.Open();try{$digest=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($stream)).ToLowerInvariant()}finally{$stream.Dispose()};if($digest -ne $entry.sha256){throw 'ZIP byte mismatch'}}
 }finally{$z.Dispose()}
 $report=Get-Content -LiteralPath (Join-Path $evidence "$($stage.name)-strict.json") -Raw|ConvertFrom-Json
 $supplement=Get-Content -LiteralPath (Join-Path $evidence "$($stage.name)-bytecode.json") -Raw|ConvertFrom-Json
 foreach($r in $report.results){
  $facts=@($supplement.results|Where-Object entry -eq $r.entry)[0]
  $selected.Add([ordered]@{stage=$stage.name;kind=$stage.kind;entry=$r.entry;status=$r.status;reason=$r.reason;oracleDifferences=$r.differences;allStrictDifferenceCount=$facts.strictParserSupplement.allDifferenceCount;allStrictDifferences=$facts.strictParserSupplement.allDifferences;originalSha256=$r.original_sha256;candidateSha256=$r.recompiled_sha256;strictReport="evidence/$($stage.name)-strict.json";strictReportSha256=Hash (Join-Path $evidence "$($stage.name)-strict.json");completeFacts="evidence/$($stage.name)-bytecode.json";classArchive="evidence/$($stage.name)-classes.zip"})
 }
 $records.Add(@{stage=$stage.name;kind=$stage.kind;emitted=$files.Count;archived=$emitted.Count;archive=Rel $archive;archiveSha256=Hash $archive;allEmittedClassBytesChecked=$true;selected=$report.selected;matched=$report.matched;mismatched=$report.mismatched;unresolved=$report.unresolved})
}
Save (Join-Path $evidence 'all-selected-statuses.json') @($selected)
Save (Join-Path $evidence 'class-archive-inventory.json') @($records)
}
$baselineDir=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fourth-cycle'
$ordinaryPath=Join-Path $baselineDir 'cumulative-ledger.json';$adaptedPath=Join-Path $baselineDir 'adapted-class-index.json'
$ordinary=Get-Content -LiteralPath $ordinaryPath -Raw|ConvertFrom-Json
$adapted=Get-Content -LiteralPath $adaptedPath -Raw|ConvertFrom-Json
$ordinaryEntries=@($ordinary.structurally_matched_entries_any_batch);$adaptedEntries=@($adapted.classes.entry)
if($ordinaryEntries.Count -ne 155 -or $adaptedEntries.Count -ne 23){throw 'Frozen baseline counts differ'}
$newOrdinary=@($selected|Where-Object {$_.kind -eq 'ordinary' -and $_.status -eq 'MATCH'}|ForEach-Object {$_.entry})
$newAdapted=@($selected|Where-Object {$_.kind -eq 'adapted' -and $_.status -eq 'MATCH'}|ForEach-Object {$_.entry})
$dedup=@(foreach($entry in @($newOrdinary)+@($newAdapted)){[ordered]@{entry=$entry;in155Ordinary=($entry -in $ordinaryEntries);in23Adapted=($entry -in $adaptedEntries)}})
if(@($dedup|Where-Object {$_.in155Ordinary -or $_.in23Adapted}).Count){throw 'Claim overlaps baseline'}
Save (Join-Path $evidence 'baseline-dedup.json') @{ordinaryBaseline=@{path=Rel $ordinaryPath;sha256=Hash $ordinaryPath;count=155};adaptedBaseline=@{path=Rel $adaptedPath;sha256=Hash $adaptedPath;count=23};checks=$dedup;newOrdinary=$newOrdinary;newAdapted=$newAdapted}
$scan=Get-Content -LiteralPath (Join-Path $evidence 'local-archive-scan.json') -Raw|ConvertFrom-Json
$unreadable=@(foreach($x in $scan.errors){if($x.location -ne 'WORKSPACE'){throw 'Unexpected scan error location'};$p=Join-Path $root $x.path;[ordered]@{path=$x.path;bytes=(Get-Item -LiteralPath $p).Length;sha256=Hash $p;reason='Unreadable archive; not treated as successfully scanned'}})
Save (Join-Path $evidence 'unreadable-archives.json') $unreadable
$historicLog=Join-Path $root 'decompiled/roundtrip-candidates/events-v4/evidence/proof-01/02-adapted-eventbus-compile-stderr.log'
Save (Join-Path $evidence 'dispatcher-blocker.json') @{status='EXTERNAL_DEPENDENCY_UNAVAILABLE';missing='io/sentry/Hint.class';priorDiagnostic=@{path=Rel $historicLog;sha256=Hash $historicLog;replayed=$false};newArchiveScan=@{path='evidence/local-archive-scan.json';sha256=Hash (Join-Path $evidence 'local-archive-scan.json');readableArchives=$scan.archiveCount;hintHits=$scan.hintArchives.Count;unreadable=$scan.errors.Count};dispatcherCompiledInV5=$false;laterCompilerAndBytecodeBarriersCleared=$false;recordAndTypeAnnotationBoundary='Not retried; original limitations retained';downloads=$false;fabricatedTypes=$false}
$commands=@(Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json'|Sort-Object Name|ForEach-Object{$name=$_.Name.Substring(0,$_.Name.Length-13);$rp=Join-Path $evidence "$name-result.json";if(!(Test-Path $rp)){throw "Unfinished invocation: $name"};$r=Get-Content -LiteralPath $rp -Raw|ConvertFrom-Json;@{name=$name;command=Rel $_.FullName;commandSha256=Hash $_.FullName;result=Rel $rp;exitCode=$r.exitCode}})
Save (Join-Path $evidence 'invocations.json') $commands
Save $result ([ordered]@{schema='events-v5-final-result-v1';status='COMPLETE_BOUNDED_HELPER_RECOVERY';newOrdinary=$newOrdinary;newAdapted=$newAdapted;newDistinct=3;targetSourceCompilations=4;sourceScopeBudgets=@{resultEvent=@{compilerTrials=1;limit=3};registrationInterface=@{compilerTrials=3;limit=3};dispatcher=@{compilerTrials=0;reason='No real Hint found; do not replay known failure'}};completeSelectedFailuresRetained=$true;rawMismatchStages=@('03-registration-interface-fastutil','04-registration-interface-distinct');failedCompiler='02-registration-interface';rejectedTransformPreparation='interface-map-basis';sourceEdits='None: both complete readable-source copies are byte-identical';adaptation='Javac deduplicateLambdas=false followed by bijective candidate-only rename of two already emitted synthetic methods and typed references';ordinaryManifest='fabric-mod/tools/deobfuscation/roundtrip-batches/events-v5.json';allSelectedClassArchivesByteVerified=$true;targetExecuted=$false;originalCodeOrFramesGrafted=$false;wholeClientParity=$false;sourceTextIdentityProven=$false;noGit=$true;noSubagents=$true;noOldFilesWritten=$true})
Write-Host "Final evidence complete: ordinary=$($newOrdinary.Count) adapted=$($newAdapted.Count) invocations=$($commands.Count)"
