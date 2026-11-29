. (Join-Path $PSScriptRoot 'common.ps1')
if(Test-Path (Join-Path $evidence 'selection.json')){throw 'Selection already sealed'}
$historical=Join-Path $root 'decompiled/roundtrip-candidates/apollo-public-v4/evidence/preparation.json'
Save (Join-Path $evidence 'selection-extra-before.json') @{capturedUtc=[DateTimeOffset]::UtcNow.ToString('o');timing='Before consuming historical exact exclusion list and before target selection';files=@(@{path=Rel $historical;sha256=Hash $historical})}
$holders=@((Get-Content $historical -Raw|ConvertFrom-Json).historicalHolderEntries)
if($holders.Count -ne 92){throw 'Holder exclusion count'}
$baseline=@((Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/cycle-index-v6/class-index.json') -Raw|ConvertFrom-Json).classes.entry)
$prior=@((Get-Content (Join-Path $old 'evidence/source-derivation.json') -Raw|ConvertFrom-Json).owner)
$pre=Get-Content (Join-Path $evidence 'new-original-preflight.json') -Raw|ConvertFrom-Json
$disc=Get-Content (Join-Path $evidence 'dispositions.json') -Raw|ConvertFrom-Json
$rows=@();$selected=@()
$z=[IO.Compression.ZipFile]::OpenRead($jar)
try{
 $entries=[Collections.Generic.Dictionary[string,object]]::new([StringComparer]::Ordinal)
 foreach($e in $z.Entries){if($entries.ContainsKey($e.FullName)){throw 'Duplicate original entry'};$entries[$e.FullName]=$e}
 foreach($u in $pre.sourceUnits){
  $row=$disc|Where-Object owner -eq $u.sourceOwner
  $from=Join-Path $root $row.source;$t=Get-Content -LiteralPath $from -Raw
  $body=[regex]::Replace($t,'(?m)^package [^;]+;','')
  $refs=@([regex]::Matches($body,'(?:com|net|org|io|javax)\.[A-Za-z0-9_$.]+')|ForEach-Object Value|Sort-Object -Unique)
  $missing=@($refs|Where-Object{$_ -notmatch '^javax\.crypto\.' -and -not $entries.ContainsKey(($_.Replace('.','/')+'.class'))})
  $unsupported=@($u.allOriginalClasses|Where-Object{-not $_.parserSupported})
  $isParent=@($pre.sourceUnits|Where-Object{$_.sourceOwner.StartsWith($u.sourceOwner+'/')}).Count -gt 0
  $reason=if($unsupported.Count){'UNSUPPORTED_ORIGINAL_METADATA_NO_TARGET_TRIAL'}elseif(@($u.allOriginalClasses.entry|Where-Object{$_ -in $baseline -or $_ -in $holders}).Count){'FROZEN_OR_HISTORICAL_IDENTITY_EXCLUDED'}elseif($u.sourceOwner -in $prior){throw 'Prior attempted owner escaped filter'}elseif($missing.Count){'DIRECT_TYPE_INPUT_NOT_AVAILABLE_NO_TRIAL'}elseif($isParent){'SOURCE_PACKAGE_COLLISION_PARENT_EXCLUDED'}elseif($t.Length -gt 4500){'LARGER_COMPLEX_CLOSURE_UNSELECTED'}elseif($t -notmatch '\bextends\b'){'NON_EVENT_CONTRACT_UNSELECTED'}else{'SELECTED_NEW_COMPLETE_SOURCE_HYPOTHESIS'}
  # All accepted source owners remain in the owned payload tree; dependencies are binary only.
  $r=[ordered]@{owner=$u.sourceOwner;source=$row.source;sourceSha256=Hash $from;directReferences=$refs;missingDirectReferences=$missing;decision=$reason;originalClasses=$u.allOriginalClasses}
  $rows+=$r
  if($reason -eq 'SELECTED_NEW_COMPLETE_SOURCE_HYPOTHESIS'){
   $to=Join-Path $scope "sources/$($u.sourceOwner).java";New-Item -ItemType Directory -Path (Split-Path $to -Parent) -Force|Out-Null;Copy-Item -LiteralPath $from -Destination $to
   $selected+=@{owner=$u.sourceOwner;source=$row.source;sourceSha256=Hash $from;candidate=Rel $to;candidateSha256=Hash $to;expectedEntries=@($u.allOriginalClasses.entry);changes='NONE: whole readable source copied byte for byte'}
  }
 }
 $collisions=[Collections.Generic.SortedSet[string]]::new([StringComparer]::Ordinal)
 foreach($u in $selected){$prefix=$u.owner.Substring(0,$u.owner.LastIndexOf('/'));while($prefix.Contains('/')){if($entries.ContainsKey("$prefix.class")){[void]$collisions.Add($prefix)};$prefix=$prefix.Substring(0,$prefix.LastIndexOf('/'))}}
 $aliases=@();$i=0
 foreach($owner in $collisions){if($owner -in $selected.owner){throw 'Alias selected declaration'};$st=$entries["$owner.class"].Open();try{$sha=(Get-FileHash -InputStream $st -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$st.Dispose()};$aliases+=@{original=$owner;temporary="recovery/eventspayloadv7/PackageCollision$('{0:D2}' -f $i)";originalClassSha256=$sha};$i++}
 Save (Join-Path $scope 'namespace-config.json') @{schemaVersion=1;originalJarSha256=Hash $jar;aliases=$aliases;visibility=@()}
}finally{$z.Dispose()}
Save (Join-Path $evidence 'selection.json') @{rows=$rows;selected=$selected;frozenOrdinary=204;frozenAdapted=126;historicalExcluded=92;selectedUnits=$selected.Count;selectedClassCount=@($selected.expectedEntries).Count;allPrior61SourceUnitsExcluded=$true;sourceUnitHypothesis='Previously unattempted complete payload source units up to 4500 characters; supported original metadata; all direct non-JDK non-Lombok fully qualified types exist as genuine original class bytes; exclude source/package collision parents. Compiler is the test of remaining ABI completeness.'}
$ns=Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
if((Run 'namespace-view' $java @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','build-view','--config',(Join-Path $scope 'namespace-config.json'),'--input',$jar,'--output',(Join-Path $build 'namespace-view'),'--tool-source',$ns)) -ne 0){throw 'Namespace view failed'}
$dst=Join-Path $evidence 'namespace-view';New-Item -ItemType Directory -Path $dst|Out-Null
foreach($f in @('summary.json','artifacts.json','audit.jsonl')){Copy-Item (Join-Path $build "namespace-view/$f") (Join-Path $dst $f)}
Copy-Item (Join-Path $build 'namespace-view/view.jar') (Join-Path $evidence 'namespace-view-classes.zip')
Save (Join-Path $evidence 'namespace-receipt.json') @{source=Rel $ns;sourceSha256=Hash $ns;viewSha256=Hash (Join-Path $build 'namespace-view/view.jar');durableViewSha256=Hash (Join-Path $evidence 'namespace-view-classes.zip');aliases=$aliases.Count;selectedUnits=$selected.Count;expectedClasses=@($selected.expectedEntries).Count;adapted=$true;noVisibilityChanges=$true;allOriginalClassesRetained=$true}
Write-Host "Selected $($selected.Count) units, $(@($selected.expectedEntries).Count) classes; $($aliases.Count) collision aliases"
