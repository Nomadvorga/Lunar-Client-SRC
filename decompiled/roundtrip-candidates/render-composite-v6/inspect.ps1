param([ValidateSet('Initialize','Analyze')][string]$Mode)
$ErrorActionPreference='Stop'
Set-StrictMode -Version Latest
$root=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot '../../..'))
$ev=Join-Path $PSScriptRoot 'evidence'
$old='decompiled/roundtrip-candidates/render-input-v5'
function Abs([string]$p){ if([IO.Path]::IsPathRooted($p)){$p}else{Join-Path $root $p} }
function Rel([string]$p){[IO.Path]::GetRelativePath($root,(Abs $p)).Replace('\','/')}
function Hash([string]$p){(Get-FileHash -LiteralPath (Abs $p) -Algorithm SHA256).Hash.ToLowerInvariant()}
function Save([string]$name,$o){$p=Join-Path $ev $name;if(Test-Path -LiteralPath $p){throw "Refuse overwrite: $name"};[IO.File]::WriteAllText($p,($o|ConvertTo-Json -Depth 100),[Text.UTF8Encoding]::new($false))}
function Pin([string]$p){[ordered]@{path=(Rel $p);sha256=(Hash $p);bytes=(Get-Item -LiteralPath (Abs $p)).Length}}
if($Mode -eq 'Initialize'){
 [void][IO.Directory]::CreateDirectory($ev)
 if(Test-Path -LiteralPath (Join-Path $ev 'protected-before.json')){throw 'Initialization already complete'}
 $oldPins=Get-Content -LiteralPath (Abs "$old/protected-hashes.json") -Raw|ConvertFrom-Json
 $paths=[Collections.Generic.List[string]]::new()
 foreach($p in @('decompiled/roundtrip-candidates/cycle-v6-coordination/README.md','fabric-mod/docs/deobfuscation/roundtrip/FIFTH-CYCLE.md','fabric-mod/docs/deobfuscation/roundtrip/render-input-v5.md','fabric-mod/docs/deobfuscation/roundtrip/render-input-v4.md','fabric-mod/docs/deobfuscation/roundtrip/dependency-inputs-v5.md','decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json','decompiled/roundtrip-candidates/ordinary-cycle-index-v5/manual-ordinary-index.json','fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json')){
  if(Test-Path -LiteralPath (Abs $p) -PathType Leaf){$paths.Add($p)}else{throw "Required input missing: $p"}
 }
 foreach($p in Get-ChildItem -LiteralPath (Abs $old) -Recurse -File){$paths.Add($p.FullName)}
 foreach($r in $oldPins.files){
  if((Test-Path -LiteralPath (Abs $r.path) -PathType Leaf) -and ($r.path -notmatch 'render-input-v5/')){$paths.Add($r.path)}
 }
 foreach($jdk in @('C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot','C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot')){
  foreach($part in @('release','lib/src.zip','lib/modules','bin/javac.exe','bin/java.exe','bin/javap.exe')){
   $p=Join-Path $jdk $part;if(Test-Path -LiteralPath $p -PathType Leaf){$paths.Add($p)}
  }
 }
 $pins=@($paths|ForEach-Object {Rel $_}|Sort-Object -Unique|ForEach-Object {Pin $_})
 Save 'protected-before.json' $pins
 $missing=@($oldPins.files|Where-Object {-not(Test-Path -LiteralPath (Abs $_.path) -PathType Leaf)}|ForEach-Object {[ordered]@{path=$_.path;historicalSha256=$_.afterSha256;status='UNAVAILABLE_NOT_CARRIED'}})
 $drift=@($oldPins.files|Where-Object {Test-Path -LiteralPath (Abs $_.path) -PathType Leaf}|Where-Object {(Hash $_.path) -cne $_.afterSha256}|ForEach-Object {[ordered]@{path=$_.path;historicalSha256=$_.afterSha256;currentSha256=(Hash $_.path)}})
 Save 'initialization.json' ([ordered]@{mode=$Mode;processExecutable=(Get-Process -Id $PID).Path;powershellVersion=$PSVersionTable.PSVersion.ToString();protectedCount=$pins.Count;oldProtectedUnavailable=$missing;oldProtectedDrift=$drift;targetCompilerInvocations=0;targetLoads=0;note='Pins captured after mandatory orientation reads and before new frame/compiler analysis. Existing output trees read only; no historical command is executed.'})
 [ordered]@{protected=$pins.Count;missingHistorical=$missing.Count;historicalDrift=$drift.Count;originalPins=@($pins|Where-Object {$_.sha256 -eq '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'});jdkSourcePins=@($pins|Where-Object {$_.path -like '*lib/src.zip'})}|ConvertTo-Json -Depth 6
 exit 0
}
if($Mode -eq 'Analyze'){
 if(Test-Path -LiteralPath (Join-Path $ev 'analysis-complete.json')){throw 'Analysis already complete; no replay'}
 $before=Get-Content -LiteralPath (Join-Path $ev 'protected-before.json') -Raw|ConvertFrom-Json
 foreach($p in $before){if((Hash $p.path) -cne $p.sha256){throw "Protected input drift: $($p.path)"}}
 $residual=Get-Content -LiteralPath (Abs "$old/evidence/composite-trial-01-named-all-differences.json") -Raw|ConvertFrom-Json
 $r=$residual.results[0]
 if($r.allDifferenceCount -ne 14 -or $r.equalFactCount -ne 689 -or $r.baselineFactCount -ne 703 -or $r.candidateFactCount -ne 703){throw 'Unexpected historical residual scope'}
 if(@($r.allDifferences|Where-Object {$_.fact -notlike '*/Code/StackMapTable'}).Count -ne 0){throw 'Historical instruction/other residual unexpectedly present'}
 $expanded=@($r.allDifferences|ForEach-Object {
  $b=ConvertFrom-Json -InputObject $_.baseline -NoEnumerate
  $c=ConvertFrom-Json -InputObject $_.candidate -NoEnumerate
  [ordered]@{fact=$_.fact;baselineExact=$_.baseline;candidateExact=$_.candidate;baselineFrames=$b;candidateFrames=$c}
 })
 Save 'expanded-fourteen-residuals.json' ([ordered]@{source=(Pin "$old/evidence/composite-trial-01-named-all-differences.json");newOracleInvocation=$false;entry=$r.entry;originalSha256=$r.baselineSha256;candidateSha256=$r.candidateSha256;originalFacts=703;candidateFacts=703;equalFacts=689;instructionDifferences=0;residuals=$expanded})
 $compilerDir=Join-Path $ev 'compiler-source';[void][IO.Directory]::CreateDirectory($compilerDir)
 $compilerRecords=@()
 foreach($version in @('17.0.19.10','21.0.11.10')){
  $jdk="C:/Program Files/Eclipse Adoptium/jdk-$version-hotspot"
  $zipPath=Join-Path $jdk 'lib/src.zip'
  $zip=[IO.Compression.ZipFile]::OpenRead($zipPath)
  try {
   foreach($file in @('jvm/Code.java','jvm/Gen.java','jvm/ClassWriter.java','jvm/Items.java','jvm/PoolWriter.java')){
    $entryName='jdk.compiler/com/sun/tools/javac/'+$file
    $matches=@($zip.Entries|Where-Object {$_.FullName -ceq $entryName})
    if($matches.Count -ne 1){throw "Missing/duplicate installed compiler source $entryName"}
    $dest=Join-Path $compilerDir ($version+'-'+[IO.Path]::GetFileName($file)+'.txt')
    [IO.Compression.ZipFileExtensions]::ExtractToFile($matches[0],$dest,$false)
    $compilerRecords += [ordered]@{jdk=$version;sourceArchive=(Pin $zipPath);entry=$entryName;extracted=(Pin $dest)}
   }
  }finally{$zip.Dispose()}
 }
 Save 'installed-compiler-source-provenance.json' $compilerRecords
 $archive=Abs "$old/evidence/all-build-outputs.zip"
 $manifest=Get-Content -LiteralPath (Abs "$old/evidence/build-output-manifest.json") -Raw|ConvertFrom-Json
 $outArchive=Join-Path $ev 'historical-composite-stage-outputs.zip'
 $inZip=[IO.Compression.ZipFile]::OpenRead($archive)
 $outZip=[IO.Compression.ZipFile]::Open($outArchive,[IO.Compression.ZipArchiveMode]::Create)
 $carried=@()
 try{
  foreach($m in @($manifest|Where-Object {$_.path -like 'fabric-mod/build/render-input-v5-recovery/composite-trial-01/*'})){
   $entryName=$m.path.Substring('fabric-mod/build/render-input-v5-recovery/'.Length)
   $matches=@($inZip.Entries|Where-Object {$_.FullName -ceq $entryName})
   if($matches.Count -ne 1){throw "Missing/duplicate historical archive entry: $entryName"}
   $s=$matches[0].Open();$ms=[IO.MemoryStream]::new()
   try{$s.CopyTo($ms)}finally{$s.Dispose()}
   $bytes=$ms.ToArray();$ms.Dispose()
   $sha=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()
   if($sha -cne $m.sha256 -or $bytes.Length -ne $m.bytes){throw "Archived entry mismatch: $entryName"}
   $destEntry=$outZip.CreateEntry($entryName,[IO.Compression.CompressionLevel]::Optimal)
   $destEntry.LastWriteTime=[DateTimeOffset]::new(2026,11,29,0,0,0,[TimeSpan]::Zero)
   $ds=$destEntry.Open();try{$ds.Write($bytes,0,$bytes.Length)}finally{$ds.Dispose()}
   $carried += [ordered]@{originalPath=$m.path;archiveEntry=$entryName;sha256=$sha;bytes=$bytes.Length;provenanceManifest=(Rel "$old/evidence/build-output-manifest.json")}
  }
 }finally{$outZip.Dispose();$inZip.Dispose()}
 Save 'historical-output-carry.json' ([ordered]@{sourceArchive=(Pin $archive);destinationArchive=(Pin $outArchive);newCompilerOrTransformationInvocation=$false;entries=$carried;classCount=@($carried|Where-Object {$_.archiveEntry -like '*.class'}).Count;newlyEmittedClasses=0;nestedAnonymousSyntheticClassEntries=@($carried|Where-Object {$_.archiveEntry -like '*.class' -and $_.archiveEntry -match '\$'});scope='Historical composite only; accepted base/callback source owners excluded.'})
 $receiptDir=Join-Path $ev 'historical-receipts';[void][IO.Directory]::CreateDirectory($receiptDir)
 $receipts=@('all-measured-invocations.json','source-provenance.json','composite-source.patch','composite-trial-01-source.java.txt','composite-trial-01-source-compile-command.json','composite-trial-01-source-compile-result.json','composite-trial-01-source-compile-stdout.log','composite-trial-01-source-compile-stderr.log','composite-trial-01-inverse-types-command.json','composite-trial-01-inverse-types-result.json','composite-trial-01-name-provenance-command.json','composite-trial-01-name-provenance-result.json','composite-trial-01-method-name-provenance.json','composite-trial-01-name-restoration-command.json','composite-trial-01-name-restoration-result.json','composite-trial-01-method-restoration-audit.json','composite-trial-01-named-strict-command.json','composite-trial-01-named-strict-result.json','composite-trial-01-named-strict.json','composite-trial-01-named-strict-full.json','composite-trial-01-named-facts-command.json','composite-trial-01-named-facts-result.json','composite-trial-01-named-all-differences.json','composite-trial-01-selection.json','composite-known-pruning-blocker.json','composite-trial-01-javap-command.json','composite-trial-01-javap-result.json','composite-trial-01-javap-stdout.log','historical-frame-prune-rejection-report.json','historical-no-replay-receipt.json','historical-namespace-build-view-command.json','historical-namespace-build-view-result.json','historical-namespace-view-summary.json','historical-namespace-selected-entry-audit.json','historical-selected-source-provenance.json','historical-inverse-types-artifacts.json','historical-inverse-types-audit.jsonl','historical-inverse-types-summary.json','durable-archive-receipt.json','build-output-manifest.json')
 $copies=@()
 foreach($name in $receipts){$src=Abs "$old/evidence/$name";$dest=Join-Path $receiptDir $name;[IO.File]::Copy($src,$dest,$false);$copies += [ordered]@{source=(Pin $src);copy=(Pin $dest)}}
 foreach($name in @('namespace.json','composite-trial-01-synthetic-method-names.tsv')){$src=Abs "$old/$name";$dest=Join-Path $receiptDir $name;[IO.File]::Copy($src,$dest,$false);$copies += [ordered]@{source=(Pin $src);copy=(Pin $dest)}}
 Save 'historical-receipt-carry.json' $copies
 $ordinary=Get-Content -LiteralPath (Abs 'decompiled/roundtrip-candidates/ordinary-cycle-index-v5/ordinary-union-index.json') -Raw|ConvertFrom-Json
 $adapted=Get-Content -LiteralPath (Abs 'fabric-mod/docs/deobfuscation/roundtrip/evidence/2026-11-29-fifth-cycle/adapted-cycle-index/adapted-class-index.json') -Raw|ConvertFrom-Json
 Save 'analysis-complete.json' ([ordered]@{newTargetCompilerInvocations=0;newOracleInvocations=0;newTransformerInvocations=0;newTargetLoads=0;historicalSourceUnitCount=1;historicalOutputClassIdentities=1;historicalNestedClassIdentities=0;carriedHistoricalStageClassCopies=3;instructionDifferences=0;remainingFrameFacts=14;compilerSourcesExtracted=$compilerRecords.Count;ordinaryIndexProperties=@($ordinary.PSObject.Properties.Name);adaptedIndexProperties=@($adapted.PSObject.Properties.Name);newOrdinaryEntries=@();newAdaptedEntries=@();experimentBudget=3;experimentBudgetUsed=0;finalPassingSubsetCompiles=0})
 [ordered]@{expandedResiduals=$expanded;compilerSources=$compilerRecords.Count;carriedEntries=$carried.Count;ordinaryIndexProperties=@($ordinary.PSObject.Properties.Name);adaptedIndexProperties=@($adapted.PSObject.Properties.Name)}|ConvertTo-Json -Depth 100
 exit 0
}
