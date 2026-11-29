. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path (Join-Path $scope 'inventory.json')){throw 'Terminal inventory already exists; no writes permitted'}
if(Test-Path (Join-Path $scope 'protected-hashes.json')){throw 'Protection seal already started; inspect rather than overwrite'}
function ByteHash([byte[]]$b){[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($b)).ToLowerInvariant()}
function Bytes($e){$s=$e.Open();$m=[IO.MemoryStream]::new();try{$s.CopyTo($m);return ,$m.ToArray()}finally{$s.Dispose();$m.Dispose()}}
function SafeName([string]$n){if($n.StartsWith('/') -or $n.Contains('\') -or $n.Contains(':') -or $n -match '[\x00-\x1f]' -or @($n.Split('/')|Where-Object{$_ -in @('','.','..')}).Count){throw 'Unsafe archive entry'}}
$final=Get-Content (Join-Path $evidence 'final-result.json') -Raw|ConvertFrom-Json
if($final.adaptedNew -ne 58 -or $final.ordinaryNew -ne 0 -or $final.completeSourceUnits -ne 53 -or $final.matched -ne 58 -or $final.mismatched -or $final.unresolved){throw 'Unexpected final result'}
$doc=Join-Path $root 'fabric-mod/docs/deobfuscation/roundtrip/events-payload-v6.md'
$manifest=Join-Path $scope 'manifests/payload-closure.json'
foreach($p in @($doc,$manifest,(Join-Path $scope 'RESULT.md'))){if(!(Test-Path $p)){throw 'Missing required handoff file'}}
$result=Get-Content (Join-Path $scope 'RESULT.md') -Raw
$documented=@([regex]::Matches($result,'(?m)^[A-Za-z0-9_/$]+\.class$')|ForEach-Object{"$payload/$($_.Value)"}|Sort-Object)
if(($documented -join "`n") -cne ((@($final.newAdaptedEntries|Sort-Object)) -join "`n")){throw 'RESULT exact class list differs'}
$m=Get-Content $manifest -Raw|ConvertFrom-Json
if($m.registeredOrdinaryBatch -or $m.sources.Count -ne 53 -or (@($m.allOutputs|Sort-Object)-join "`n") -cne (@($final.newAdaptedEntries|Sort-Object)-join "`n")){throw 'Adapted manifest scope mismatch'}
foreach($s in $m.sources){if((Hash (Join-Path $root $s.path)) -ne $s.sha256){throw 'Manifest source drift'}}
$inv=Get-Content (Join-Path $evidence 'invocations.json') -Raw|ConvertFrom-Json
if($inv.count -ne 23 -or $inv.targetCompilerCount -ne 3 -or $inv.optionalFinalSubsetCompilerCount -ne 0){throw 'Invocation budget mismatch'}
$commandFiles=@(Get-ChildItem -LiteralPath $evidence -File -Filter '*-command.json')
if($commandFiles.Count -ne $inv.count){throw 'Unlisted actual invocation'}
foreach($i in $inv.invocations){
 foreach($pair in @(@($i.command,$i.commandSha256),@($i.result,$i.resultSha256),@($i.stdout,$i.stdoutSha256),@($i.stderr,$i.stderrSha256))){if((Hash (Join-Path $root $pair[0])) -ne $pair[1]){throw 'Invocation receipt/log changed'}}
 if((Hash $i.executable) -ne $i.executableSha256){throw 'Invocation executable changed'}
 $r=Get-Content (Join-Path $root $i.result) -Raw|ConvertFrom-Json;if($r.exitCode -ne $i.exitCode){throw 'Invocation exit changed'}
}
$archives=Get-Content (Join-Path $evidence 'archives.json') -Raw|ConvertFrom-Json
$archivePins=@{}
foreach($a in $archives.archives){
 $p=Join-Path $root $a.path;if((Hash $p) -ne $a.sha256){throw 'Durable archive changed'}
 $z=[IO.Compression.ZipFile]::OpenRead($p)
 try{
  if($z.Entries.Count -ne $a.entries.Count){throw 'Archive count changed'}
  $expected=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
  foreach($e in $a.entries){$expected.Add($e.entry,$e.sha256)}
  $seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::OrdinalIgnoreCase)
  foreach($e in $z.Entries){SafeName $e.FullName;if(!$seen.Add($e.FullName)){throw 'Duplicate archive name'};if(!$expected.ContainsKey($e.FullName) -or (ByteHash (Bytes $e)) -ne $expected[$e.FullName]){throw 'Archive entry changed'}}
  $archivePins[[IO.Path]::GetFileName($p)]=$expected
 }finally{$z.Dispose()}
}
if($archives.archiveCount -ne 12 -or $archivePins['namespace-view-classes.zip'].Count -ne 17432){throw 'Archive coverage mismatch'}
foreach($stage in @('01-raw-payloads','02-source-representation','03-new-scope')){
 $input=Get-Content (Join-Path $evidence "$stage-inputs.json") -Raw|ConvertFrom-Json
 $pins=$archivePins["$stage-sources.zip"]
 if($pins.Count -ne $input.sources.Count){throw 'Archived source closure differs'}
 foreach($s in $input.sources){$e=($s.path -split '/sources/',2)[1];if($pins[$e] -ne $s.sha256){throw 'Compiler source archive not exact'}}
}
$fullZip=[IO.Compression.ZipFile]::OpenRead((Join-Path $evidence 'strict-full-reports.zip'))
try{
 foreach($stage in @('02-source-representation','03-new-scope','03-types','03-frames')){
  $report=Get-Content (Join-Path $evidence "$stage-strict.json") -Raw|ConvertFrom-Json
  $full=[Text.Encoding]::UTF8.GetString((Bytes ($fullZip.GetEntry("$stage-strict-full.json"))))|ConvertFrom-Json
  if($full.selected -ne $report.selected -or $full.matched -ne $report.matched -or $full.mismatched -ne $report.mismatched -or $full.unresolved -ne $report.unresolved -or $full.original_only.Count -ne $report.original_only_count){throw 'Selected/full strict report mismatch'}
  $pins=$archivePins["$stage-classes.zip"]
  if($pins.Count -ne $report.results.Count){throw 'Selected classes omitted from strict report'}
  $fullResults=@{};foreach($r in $full.results){$fullResults[$r.entry]=$r}
  foreach($r in $report.results){
   if($pins[$r.entry] -ne $r.recompiled_sha256){throw 'Class ZIP differs from actual strict input'}
   $f=$fullResults[$r.entry]
   if($f.status -cne $r.status -or $f.original_sha256 -cne $r.original_sha256 -or $f.recompiled_sha256 -cne $r.recompiled_sha256 -or ($f.differences|ConvertTo-Json -Depth 50 -Compress) -cne ($r.differences|ConvertTo-Json -Depth 50 -Compress)){throw 'Strict result/complete differences drift'}
  }
 }
}finally{$fullZip.Dispose()}
$b=Get-Content (Join-Path $evidence '03-frames-bytecode.json') -Raw|ConvertFrom-Json
if($b.allEmittedClasses -ne 58 -or $b.targetClassesLoadedOrExecuted){throw 'Invalid bytecode export scope'}
foreach($r in $b.results){
 if($r.strictParserSupplement.allDifferenceCount -ne 0 -or @($r.physicalMethodComparison|Where-Object{!$_.sameDeclaration -or $_.instructionDifferences.Count -or !$_.handlersEqual -or !$_.framesEqual}).Count){throw 'Residual physical or strict bytecode difference'}
}
$frames=Get-Content (Join-Path $evidence '03-frames-report.json') -Raw|ConvertFrom-Json
if(!$frames.protected_inputs_unchanged -or @($frames.classes|Where-Object{!$_.idempotent -or !$_.only_stackmap_attribute_bytes_and_lengths_changed}).Count){throw 'Frame adaptation proof failed'}
$buildInventory=Get-Content (Join-Path $evidence 'build-artifact-inventory.json') -Raw|ConvertFrom-Json
$buildFiles=@(Get-ChildItem -LiteralPath $build -Recurse -File|ForEach-Object{Rel $_.FullName}|Sort-Object)
if(($buildFiles-join "`n") -cne (@($buildInventory.files.path|Sort-Object)-join "`n")){throw 'Uninventoried build output'}
foreach($f in $buildInventory.files){if((Hash (Join-Path $root $f.path)) -ne $f.sha256){throw 'Build output changed after preservation'}}
$before=@(Get-Content (Join-Path $evidence 'protected-before.json') -Raw|ConvertFrom-Json)
foreach($extra in @('namespace-protected-before.json','frame-protected-before.json','frame-complete-protected-before.json')){$before+=@(Get-Content (Join-Path $evidence $extra) -Raw|ConvertFrom-Json)}
$unique=[Collections.Generic.Dictionary[string,string]]::new([StringComparer]::Ordinal)
foreach($p in $before){if($unique.ContainsKey($p.path) -and $unique[$p.path] -ne $p.sha256){throw 'Conflicting protected before pins'};$unique[$p.path]=$p.sha256}
$protected=@(foreach($path in @($unique.Keys|Sort-Object)){$file=if([IO.Path]::IsPathRooted($path)){$path}else{Join-Path $root $path};$after=Hash $file;@{path=$path;beforeSha256=$unique[$path];afterSha256=$after;unchanged=($after -eq $unique[$path])}})
if(@($protected|Where-Object{!$_.unchanged}).Count){throw 'Protected input changed; no seal written'}
Save (Join-Path $evidence 'terminal-validation.json') @{status='PASS';actualChildInvocations=23;targetCompiles=3;optionalSubsetCompiles=0;archiveCount=12;allArchiveEntryBytesValidated=$true;fullAndSelectedStrictReportsAgree=$true;sourceScopesBindActualCompilerInputs=$true;finalClasses=58;completeSourceUnits=53;documentedExactClassListVerified=$true;allPhysicalMethodsInstructionsHandlersFramesEqual=$true;allFrameGuardsAndIdempotencePassed=$true;allBuildFilesPreservedAndVerified=$true;protectedFiles=$protected.Count;protectedUnchanged=$true;newFabricDoc=Rel $doc;adaptedManifest=Rel $manifest;noRegisteredOrdinaryManifest=$true;postInventoryWrites='NONE'}
Save (Join-Path $scope 'protected-hashes.json') @{schema='events-payload-v6-protected-inputs-v1';originalJarSha256=Hash $jar;oracleSha256=Hash (Join-Path $root 'fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java');allProtectedUnchanged=$true;files=$protected;scope='Before/after pins for original/oracle, every consumed sealed event artifact, ledgers/docs, discovered readable/raw event payload sources, actual JDK executable/modules/release bytes and real dependencies/tools'}
$owned=@(Get-ChildItem -LiteralPath $scope -Recurse -File|Where-Object{$_.Name -ne 'inventory.json'}|ForEach-Object{$_.FullName})+@($doc)
$files=@($owned|Sort-Object -Unique|ForEach-Object{@{path=Rel $_;sha256=Hash $_;bytes=(Get-Item -LiteralPath $_).Length}})
Save (Join-Path $scope 'inventory.json') @{schema='events-payload-v6-terminal-inventory-v1';selfExcluded=$true;files=$files;fileCount=$files.Count;includesFabricDocAndAdaptedManifest=$true;registeredOrdinaryManifest=$null;allWorkFinishedBeforeInventory=$true}
# Terminal inventory is the final write. Everything below is read-only.
$inventory=Join-Path $scope 'inventory.json'
$saved=Get-Content -LiteralPath $inventory -Raw|ConvertFrom-Json
foreach($f in $saved.files){if((Hash (Join-Path $root $f.path)) -ne $f.sha256){throw 'Terminal inventory readback failed'}}
$disk=@(Get-ChildItem -LiteralPath $scope -Recurse -File|Where-Object{$_.FullName -ne $inventory}|ForEach-Object{Rel $_.FullName})+@(Rel $doc)
if((@($disk|Sort-Object)-join "`n") -cne (@($saved.files.path|Sort-Object)-join "`n")){throw 'Terminal inventory coverage incomplete'}
[ordered]@{status='SEALED';inventory=Rel $inventory;inventorySha256=Hash $inventory;fileCount=$saved.fileCount;protectedFiles=$protected.Count;allProtectedUnchanged=$true;allInventoryHashesReadBack=$true;result=Rel (Join-Path $scope 'RESULT.md');resultSha256=Hash (Join-Path $scope 'RESULT.md');fabricDoc=Rel $doc;fabricDocSha256=Hash $doc;adaptedManifest=Rel $manifest;adaptedManifestSha256=Hash $manifest;newOrdinary=0;newAdapted=58;completeSourceUnits=53;selectedFinalClasses=58;targetCompilerInvocations=3;optionalFinalSubsetCompilerInvocations=0}|ConvertTo-Json -Depth 8
