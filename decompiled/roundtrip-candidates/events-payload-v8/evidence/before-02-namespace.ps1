. (Join-Path $PSScriptRoot 'common.ps1')
$selection=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
$saved=Get-Content (Join-Path $root 'decompiled/roundtrip-candidates/events-payload-v7/evidence/selection.json') -Raw|ConvertFrom-Json
$donors=@(Get-Content (Join-Path $evidence 'donors/donor-entries.txt'))
$targets=@(Get-Content (Join-Path $scope 'target-entries.txt'))
$all=@($donors)+$targets
$donorSet=[Collections.Generic.HashSet[string]]::new([string[]]$donors,[StringComparer]::Ordinal)
$collisions=[Collections.Generic.SortedSet[string]]::new([StringComparer]::Ordinal)
foreach($u in $selection.selected){
 $r=@($saved.rows|Where-Object owner -eq $u.owner);if($r.Count -ne 1){throw 'Saved row missing'}
 $paths=@($u.owner)+@($r[0].directReferences|ForEach-Object {$_.Replace('.','/')})
 foreach($p in $paths){$prefix=$p.Substring(0,$p.LastIndexOf('/'));while($prefix.Contains('/')){if($donorSet.Contains("$prefix.class")){[void]$collisions.Add($prefix)};$prefix=$prefix.Substring(0,$prefix.LastIndexOf('/'))}}
}
$z=[IO.Compression.ZipFile]::OpenRead((Join-Path $evidence 'donors/unchanged-donors.zip'))
try{
 $aliases=@();$i=0
 foreach($owner in $collisions){
  $temporary="recovery/eventspayloadv8/a$('{0:D3}' -f $i)/$($owner.Substring($owner.LastIndexOf('/')+1))"
  $family=@($donors|Where-Object {$_ -eq "$owner.class" -or $_.StartsWith($owner+'$',[StringComparison]::Ordinal)})
  foreach($entry in $family){$o=$entry.Substring(0,$entry.Length-6);$s=$z.GetEntry($entry).Open();try{$h=(Get-FileHash -InputStream $s -Algorithm SHA256).Hash.ToLowerInvariant()}finally{$s.Dispose()};$aliases+=@{original=$o;temporary=$temporary+$o.Substring($owner.Length);originalClassSha256=$h}}
  $i++
 }
 if(@($aliases.original|Sort-Object -Unique).Count -ne $aliases.Count){throw 'Overlapping alias families'}
 Save (Join-Path $scope 'namespace-config.json') @{schemaVersion=1;originalJarSha256=Hash $jar;aliases=$aliases;visibility=@();classEntries=$donors}
}finally{$z.Dispose()}
[IO.File]::WriteAllLines((Join-Path $scope 'class-identities.txt'),[string[]]$all,[Text.UTF8Encoding]::new($false))
if((Run 'namespace-view' $java @('-Xmx1024m','-cp',$toolcp,'CompilationNamespaceView','build-view','--config',(Join-Path $scope 'namespace-config.json'),'--input',$jar,'--output',(Join-Path $build 'namespace-view'),'--tool-source',(Join-Path $root 'fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'))) -ne 0){throw 'Namespace view failed'}
$dst=Join-Path $evidence 'namespace-view';New-Item -ItemType Directory -Path $dst|Out-Null
foreach($f in @('summary.json','artifacts.json','audit.jsonl')){Copy-Item (Join-Path $build "namespace-view/$f") (Join-Path $dst $f)}
Copy-Item (Join-Path $build 'namespace-view/view.jar') (Join-Path $evidence 'namespace-view.zip')
Save (Join-Path $evidence 'namespace-receipt.json') @{aliasCount=$aliases.Count;collisionFamilies=$collisions.Count;donorCount=$donors.Count;targetCount=$targets.Count;targetsAbsentFromDonors=@($targets|Where-Object {$_ -in $donors}).Count -eq 0;inputArchive='evidence/donors/unchanged-donors.zip';inputArchiveSha256=Hash (Join-Path $evidence 'donors/unchanged-donors.zip');viewArchiveSha256=Hash (Join-Path $evidence 'namespace-view.zip');viewBytesEqualDurable=(Hash (Join-Path $evidence 'namespace-view.zip')) -eq (Hash (Join-Path $build 'namespace-view/view.jar'));newMaterialRepresentation='Expanded external package/type collision aliases, with optional reversible lexical compiler-input bridge; no visibility or member changes'}
$node=(Get-Command node).Source
Pin 'bridge-node-before' @($node,(Join-Path $scope 'source-bridge.cjs'))
if((Run 'source-bridge' $node @((Join-Path $scope 'source-bridge.cjs')) ) -ne 0){throw 'Source bridge failed'}
Write-Host "Aliases=$($aliases.Count); collision families=$($collisions.Count)"
