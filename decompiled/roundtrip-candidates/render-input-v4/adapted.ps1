$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
Protect
$prepared=Get-Content -LiteralPath (Join-Path $evidence 'prepared.json') -Raw | ConvertFrom-Json
$namespace='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$facts='decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java'
$restorer='fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java'
$prune='fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java'
$deps=@('decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
$asm=(@($deps | ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
$tools=Join-Path $build 'offline-tools'
if(-not (Test-Path -LiteralPath $tools)){[IO.Directory]::CreateDirectory($tools) | Out-Null}
[void](Stage 'offline-tool-compile-with-analysis' $javac (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-classpath',$asm,'-d',$tools,(Abs $namespace),(Abs $oracle),(Abs $facts),(Abs $restorer),(Abs $prune))) (@($namespace,$oracle,$facts,$restorer,$prune)+$deps))
$cp=$tools+[IO.Path]::PathSeparator+$asm
$config=Join-Path $scope 'namespace.json'
$adaptedRoot=Join-Path $scope 'adapted-sources'
$aliasAudit=Join-Path $evidence 'namespace-selection.json'
if(-not (Test-Path -LiteralPath $config)){
 $jar=[IO.Compression.ZipFile]::OpenRead((Abs 'lunar-original.jar'))
 try {
  $entries=@{}; $canonical=@{}
  foreach($entry in $jar.Entries){if($entry.FullName.EndsWith('.class') -and -not $entry.FullName.StartsWith('META-INF/')){$name=$entry.FullName.Substring(0,$entry.FullName.Length-6);$entries[$name]=$entry;$canonical[$name.Replace('/','.').Replace('$','.') ]=$name}}
  $referenced=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
  foreach($selected in $prepared.selected){
   $text=[IO.File]::ReadAllText((Abs $selected.selectedSource))
   foreach($m in [regex]::Matches($text,'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*')){
    $token=$m.Value
    while($token.Contains('.')){if($canonical.ContainsKey($token)){[void]$referenced.Add($canonical[$token]);break};$token=$token.Substring(0,$token.LastIndexOf('.'))}
   }
   $dump=[IO.File]::ReadAllText((Abs $selected.bytecode))
   foreach($m in [regex]::Matches($dump,'(?:L|//\s+|Class\s+[^\r\n]*//\s+)(com/[A-Za-z0-9_$/]+)')){if($entries.ContainsKey($m.Groups[1].Value)){[void]$referenced.Add($m.Groups[1].Value)}}
  }
  $collisions=[Collections.Generic.HashSet[string]]::new([StringComparer]::Ordinal)
  foreach($ref in $referenced){$prefix=$ref;while($prefix.Contains('/')){$prefix=$prefix.Substring(0,$prefix.LastIndexOf('/'));if($entries.ContainsKey($prefix) -and $prefix -notin @($prepared.selected.owner)){[void]$collisions.Add($prefix)}}}
  $aliases=@();$n=0
  foreach($name in ($collisions | Sort-Object)){
   $stream=$entries[$name].Open();$ms=[IO.MemoryStream]::new();$stream.CopyTo($ms);$stream.Dispose();$bytes=$ms.ToArray();$ms.Dispose()
   $aliases+=@{original=$name;temporary=('recovery/renderinput/v4/view/c{0:D3}/' -f $n)+(Split-Path $name -Leaf);originalClassSha256=[Convert]::ToHexString([Security.Cryptography.SHA256]::HashData($bytes)).ToLowerInvariant()};$n++
  }
  if($aliases.Count -eq 0){throw 'No diagnosed namespace collisions selected'}
  $lookup=@{};foreach($a in $aliases){$lookup[$a.original]=$a.temporary}
  $changes=@()
  foreach($selected in $prepared.selected){
   $input=[IO.File]::ReadAllText((Abs $selected.selectedSource))
   $lines=$input.Split("`n");$linesOut=@()
   foreach($line in $lines){
    if($line.TrimStart().StartsWith('package ')){$linesOut+=,$line;continue}
    $linesOut+=,[regex]::Replace($line,'com\.(?:[A-Za-z_$][A-Za-z0-9_$]*\.)*[A-Za-z_$][A-Za-z0-9_$]*',[Text.RegularExpressions.MatchEvaluator]{param($m)
     $token=$m.Value
     while($token.Contains('.')){
      if($canonical.ContainsKey($token)){$name=$canonical[$token];if($lookup.ContainsKey($name)){return $lookup[$name].Replace('/','.').Replace('$','.')+$m.Value.Substring($token.Length)};return $m.Value}
      $token=$token.Substring(0,$token.LastIndexOf('.'))
     }
     return $m.Value
    })
   }
   $output=$linesOut -join "`n"
   if($selected.owner.EndsWith('/HRIIORRRCCIIHRRIOHOHHIHROCIOHI')){
    $anchor='public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {'
    if(-not $output.Contains($anchor)){throw 'Constructor alpha-rename anchor drift'}
    $output=$output.Replace($anchor,'public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC parent) {').Replace('super(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);','super(parent);')
   }
   $dest=Join-Path $adaptedRoot ($selected.owner+'.java');[IO.Directory]::CreateDirectory((Split-Path $dest)) | Out-Null
   [IO.File]::WriteAllText($dest,$output,[Text.UTF8Encoding]::new($false))
   $changes+=@{originalSelected=(Record $selected.selectedSource);adapted=(Record $dest);constructorParameterAlphaRenamed=$selected.owner.EndsWith('/HRIIORRRCCIIHRRIOHOHHIHROCIOHI');typeMappingOnlyOtherwise=$true}
  }
  SaveJson $aliasAudit @{aliases=$aliases;referencedOriginalOwners=@($referenced | Sort-Object);sourceChanges=$changes;selection='Actual class-entry ancestors of exact source/selected-bytecode references; colliding selected source owners excluded; aliases preserve simple names.';constructorRepair='Rename constructor parameter to parent: raw CFR reused its identifier for locals inside all three lambdas; Java rejects that shadowing. Only local identifier and super argument spelling change.'}
  SaveJson $config @{schemaVersion=1;originalJarSha256=(Hash 'lunar-original.jar');aliases=$aliases}
 } finally {$jar.Dispose()}
}
$view=Join-Path $build 'namespace-view'
[void](Stage 'namespace-build-view' $java @('-Xmx1024m','-classpath',$cp,'CompilationNamespaceView','build-view','--config',$config,'--input',(Abs 'lunar-original.jar'),'--output',$view,'--tool-source',(Abs $namespace)) (@($config,$namespace,'lunar-original.jar')+$deps))
$out=Join-Path $build 'experiment-02-adapted'
$classes=Join-Path $out 'classes'
$empty=Join-Path $out 'empty-sourcepath'
if(-not (Test-Path -LiteralPath $out)){[IO.Directory]::CreateDirectory($classes) | Out-Null;[IO.Directory]::CreateDirectory($empty) | Out-Null}
$sources=@($prepared.selected | ForEach-Object {Join-Path $adaptedRoot ($_.owner+'.java')})
$targetDeps=@('decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar')
$targetCp=(@((Join-Path $view 'view.jar'))+@($targetDeps | ForEach-Object {Abs $_})) -join [IO.Path]::PathSeparator
$compileArgs=@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',$empty,'-classpath',$targetCp,'-d',$classes)+$sources
$exit=Stage 'experiment-02-adapted-compile' $javac $compileArgs (@($sources)+$targetDeps+@((Join-Path $view 'view.jar'))) @(0,1)
SaveJson (Join-Path $evidence 'adapted-compile-status.json') @{experiment=2;compileExit=$exit;generated=@(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class' | ForEach-Object {Record $_.FullName});plainJavacMatchClaim=$false}
if($exit -ne 0){Write-Output 'Adapted compile failed; diagnostics retained';return}
$restored=Join-Path $build 'experiment-02-restored'
[void](Stage 'experiment-02-restore-types' $java @('-Xmx768m','-classpath',$cp,'CompilationNamespaceView','restore','--config',$config,'--input',$classes,'--output',$restored,'--tool-source',(Abs $namespace)) (@($config,$namespace)+@(Get-ChildItem -LiteralPath $classes -Recurse -File | ForEach-Object FullName)+$deps))
$restoredClasses=Join-Path $restored 'classes'
$full=Join-Path $out 'restored-strict-full.json'
[void](Stage 'experiment-02-strict' $java @('-Xmx768m','-classpath',$tools,'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',$restoredClasses,'--output',$full) (@($oracle,'lunar-original.jar')+@(Get-ChildItem -LiteralPath $restoredClasses -Recurse -File | ForEach-Object FullName)) @(0,1))
SaveStrict $full (Join-Path $evidence 'adapted-restored-strict.json') $restoredClasses
[void](Stage 'experiment-02-all-facts' $java @('-Xmx768m','-classpath',$tools,'PipelineFacts',(Abs 'lunar-original.jar'),$restoredClasses,(Join-Path $evidence 'adapted-all-differences.json'),'render-input-v4-adapted') (@($facts,$oracle,'lunar-original.jar')+@(Get-ChildItem -LiteralPath $restoredClasses -Recurse -File | ForEach-Object FullName)))
Protect
Get-Content -LiteralPath (Join-Path $evidence 'adapted-restored-strict.json') -Raw | ConvertFrom-Json | Select-Object selected,matched,mismatched,unresolved,original_missing | ConvertTo-Json
