. (Join-Path $PSScriptRoot 'common.ps1')
$tool=Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
if(Test-Path (Join-Path $scope 'namespace-config.json')){throw 'Namespace preparation already exists'}
Save (Join-Path $evidence 'namespace-protected-before.json') @(@{path=Rel $tool;sha256=Hash $tool})
$derivation=@(Get-Content (Join-Path $evidence 'source-derivation.json') -Raw|ConvertFrom-Json)
$selected=@();$excluded=@()
foreach($u in $derivation){
 $s=Get-Content (Join-Path $root $u.candidate) -Raw
 $body=[regex]::Replace($s,'(?m)^package [^;]+;','')
 $types=@([regex]::Matches($body,'com\.[A-Za-z0-9_$.]+')|ForEach-Object{$_.Value})
 $external=@($types|Where-Object{$_ -notin @("$($event.Replace('/','.')).CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC","$($event.Replace('/','.')).OOCOIOIHCHOOHHROIHHRIRHIOCCOHO","$($event.Replace('/','.')).HRIIORRRCCIIHRRIOHOHHIHROCIOHI")})
 if($external.Count){$excluded+=@{owner=$u.owner;reason='EXTERNAL_FULLY_QUALIFIED_GAME_TYPE; not a JDK-only payload source closure';types=$external};continue}
 $selected+=$u
}
[IO.File]::WriteAllLines((Join-Path $scope 'namespace-owners.txt'),[string[]]@($selected.owner),[Text.UTF8Encoding]::new($false))
Save (Join-Path $evidence 'namespace-source-selection.json') @{selectedUnits=$selected.Count;expectedOriginalEntries=@($selected.expectedOriginalEntries);excludedUnits=$excluded;sourceEdits='NONE';hypothesis='All-class compiler view aliases only exact original definitions colliding with selected source package prefixes; retain all original classes, access, real members, annotations and typed references; no visibility changes'}
$zip=[IO.Compression.ZipFile]::OpenRead($jar)
try{
 $entries=[Collections.Generic.Dictionary[string,object]]::new([StringComparer]::Ordinal);foreach($e in $zip.Entries){if($entries.ContainsKey($e.FullName)){throw 'Duplicate original ZIP entry'};$entries[$e.FullName]=$e}
 $collisions=[Collections.Generic.SortedSet[string]]::new([StringComparer]::Ordinal)
 foreach($u in $selected){$prefix=$u.owner.Substring(0,$u.owner.LastIndexOf('/'));while($prefix.Contains('/')){if($entries.ContainsKey("$prefix.class")){[void]$collisions.Add($prefix)};$prefix=$prefix.Substring(0,$prefix.LastIndexOf('/'))}}
 $aliases=@();$i=0
 foreach($owner in $collisions){if($owner -in $selected.owner){throw 'Alias would rename selected source declaration'};$e=$entries["$owner.class"];$stream=$e.Open();try{$hash=(Get-FileHash -InputStream $stream -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$stream.Dispose()};$aliases+=@{original=$owner;temporary="recovery/eventspayloadv6/PackageCollision$('{0:D2}' -f $i)";originalClassSha256=$hash};$i++}
 Save (Join-Path $scope 'namespace-config.json') @{schemaVersion=1;originalJarSha256=Hash $jar;aliases=$aliases;visibility=@()}
}finally{$zip.Dispose()}
if((Run 'build-namespace-tool' $javac @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-cp',($asm-join ';'),'-d',$tools,$tool)) -ne 0){throw 'Namespace tool compile failed'}
if((Run 'namespace-view' $java @('-Xmx768m','-cp',$toolcp,'CompilationNamespaceView','build-view','--config',(Join-Path $scope 'namespace-config.json'),'--input',$jar,'--output',(Join-Path $build 'namespace-view'),'--tool-source',$tool)) -ne 0){throw 'Namespace view failed'}
$namespaceEvidence=Join-Path $evidence 'namespace-view';New-Item -ItemType Directory -Path $namespaceEvidence|Out-Null
foreach($f in @('summary.json','artifacts.json','audit.jsonl')){Copy-Item -LiteralPath (Join-Path $build "namespace-view/$f") -Destination (Join-Path $namespaceEvidence $f)}
Save (Join-Path $evidence 'namespace-view-receipt.json') @{viewJar=Rel (Join-Path $build 'namespace-view/view.jar');sha256=Hash (Join-Path $build 'namespace-view/view.jar');config=Rel (Join-Path $scope 'namespace-config.json');configSha256=Hash (Join-Path $scope 'namespace-config.json');sourceUnits=$selected.Count;aliasDefinitions=$aliases.Count;adapted=$true;allOriginalClassesRetained=$true;classEntriesFilterAbsent=$true;visibilityChanges=0}
