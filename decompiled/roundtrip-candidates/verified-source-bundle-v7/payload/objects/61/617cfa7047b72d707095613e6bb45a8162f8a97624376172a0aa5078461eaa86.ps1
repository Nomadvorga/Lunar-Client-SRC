param([switch]$ResumeAfterRejectedDependencyView)
. "$PSScriptRoot/common.ps1"
if((Test-Path (Join-Path $evidence 'trial01-start.json')) -and !$ResumeAfterRejectedDependencyView){throw 'Trial 01 already started'}
if($ResumeAfterRejectedDependencyView -and (Test-Path (Join-Path $evidence 'bootstrap-tools-command.json'))){throw 'Measured stage already started; inspect rather than replay'}
$selection=Get-Content (Join-Path $evidence 'selection.json') -Raw|ConvertFrom-Json
if(!$ResumeAfterRejectedDependencyView){WriteJson (Join-Path $evidence 'trial01-start.json') @{hypothesis='First ordinary javac17 compilation of two fresh complete utility source units. Texture generic casts repaired to target Set<String> while preserving erased ImmutableSet.of invocation.';source_scope=@($selection.selected[0].owner,$selection.selected[1].owner);target_compiler_invocation=1;excluded_preflight=@{owner=$selection.selected[2].owner;reason='Original contains unsupported RuntimeInvisibleTypeAnnotations; not compiled or retried.'}}}
$units=@($selection.selected[0],$selection.selected[1])
$texture=Abs $units[0].source
$text=[IO.File]::ReadAllText($texture)
$text=$text.Replace('(Object)"','"').Replace('(Object[])new String[]','new String[]')
[IO.File]::WriteAllText($texture,$text)
WriteJson (Join-Path $evidence 'trial01-source-repairs.json') @{source=(Rel $texture);raw_sha256=$units[0].raw_sha256;repaired_sha256=(Hash $texture);changes=@('Remove six redundant Object casts and Object[] cast at ImmutableSet.of to satisfy Set<String> inference.');bytecode_justification='Original javap CP97/PC485 invokes six Object plus Object[] ImmutableSet.of; String inference erases to precisely that descriptor; original generic field Signature is Set<String>.'}
$deps=@($selection.dependencies|Where-Object {$_ -notmatch 'commons-lang3'})
$view=Join-Path $build $(if($ResumeAfterRejectedDependencyView){'dependency-view-03.jar'}else{'dependency-view.jar'})
$original=[IO.Compression.ZipFile]::OpenRead((Abs 'lunar-original.jar'))
$originalEntries=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
foreach($e in $original.Entries){[void]$originalEntries.Add($e.FullName)}
$zip=[IO.Compression.ZipFile]::Open($view,[IO.Compression.ZipArchiveMode]::Create)
$audit=@();$excluded=@();$seen=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
try{
 foreach($dep in $deps){
  $donor=[IO.Compression.ZipFile]::OpenRead((Abs $dep))
  try{
   $versioned=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
   foreach($e in $donor.Entries){if($e.FullName -match '^META-INF/versions/\d+/(.+\.class)$'){[void]$versioned.Add($Matches[1])}}
   $possible=@($donor.Entries|Where-Object {$_.FullName.EndsWith('.class') -and ($_.FullName.StartsWith('com/google/common/') -or $_.FullName -eq 'lombok/Generated.class' -or $_.FullName.StartsWith('org/joml/') -or $_.FullName.StartsWith('org/lwjgl/'))})
   $admitted=@(foreach($e in $possible){if($versioned.Contains($e.FullName)){$excluded+=@{donor=$dep;entry=$e.FullName;reason='Versioned alternatives; entire owner excluded rather than choosing or stripping metadata'}}else{$e}})
   foreach($entry in $admitted){
    $name=$entry.FullName
    if(@($donor.Entries|Where-Object FullName -eq $name).Count -ne 1){throw "Duplicate donor entry $name"}
    if(@($donor.Entries|Where-Object {$_.FullName -match '^META-INF/versions/\d+/' -and $_.FullName.EndsWith('/'+$name)}).Count -ne 0){throw "Multi-release ambiguity $name"}
    if($originalEntries.Contains($name)){throw "Original/dependency collision $name"}
    if(!$seen.Add($name)){throw "Conflicting dependency owners $name"}
    $in=$entry.Open();$ms=[IO.MemoryStream]::new();try{$in.CopyTo($ms)}finally{$in.Dispose()};$bytes=$ms.ToArray();$ms.Dispose()
    $target=$zip.CreateEntry($name,[IO.Compression.CompressionLevel]::Optimal);$out=$target.Open();try{$out.Write($bytes)}finally{$out.Dispose()}
    $audit+=[ordered]@{entry=$name;donor=$dep;sha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()}
   }
  }finally{$donor.Dispose()}
 }
}finally{$zip.Dispose();$original.Dispose()}
WriteJson (Join-Path $evidence 'dependency-view-audit.json') @{schema='exact-entry-byte-preserving-dependency-view';view=(Rel $view);view_sha256=(Hash $view);entries=$audit;entry_count=$audit.Count;excluded=$excluded;duplicate_multi_release_conflicting_owner_policy='reject ambiguous admitted owners; all versioned owners omitted';original_bytes_retained=$true}
InvokeMeasured 'bootstrap-tools' $javac @('--release','17','-proc:none','-g:none','-d',(Join-Path $build 'tools'),(Abs $oracle),(Join-Path $scope 'FactExport.java')) @($oracle,(Join-Path $scope 'FactExport.java'))
$trial=Join-Path $build 'trial01'
New-Item -ItemType Directory -Force (Join-Path $trial 'classes')|Out-Null
$sources=foreach($u in $units){$target=Join-Path $trial ("sources/"+$u.owner+'.java');New-Item -ItemType Directory -Force ([IO.Path]::GetDirectoryName($target))|Out-Null;Copy-Item (Abs $u.source) $target;$target}
$cp=(Abs 'lunar-original.jar')+[IO.Path]::PathSeparator+$view
$args=@('--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',(Join-Path $build 'empty-sourcepath'),'-classpath',$cp,'-d',(Join-Path $trial 'classes'))+@($sources)
InvokeMeasured 'trial01-compile' $javac $args (@('lunar-original.jar',$view)+$deps+@($sources)) @(0,1)
WriteJson (Join-Path $evidence 'trial01-class-inventory.json') (ClassInventory (Join-Path $trial 'classes'))
$outputs=@(Get-ChildItem (Join-Path $trial 'classes') -Recurse -Filter '*.class'|ForEach-Object {$_.FullName})
if($outputs.Count -gt 0){
 InvokeMeasured 'trial01-strict' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',(Join-Path $trial 'classes'),'--output',(Join-Path $evidence 'trial01-strict-full.json')) (@('lunar-original.jar',$oracle)+$outputs) @(0,1)
 InvokeMeasured 'trial01-facts' $java @('-Xmx768m','-classpath',(Join-Path $build 'tools'),'FactExport',(Abs 'lunar-original.jar'),(Join-Path $trial 'classes'),(Join-Path $evidence 'trial01-all-facts.json')) (@('lunar-original.jar',$oracle,(Join-Path $scope 'FactExport.java'))+$outputs)
}
