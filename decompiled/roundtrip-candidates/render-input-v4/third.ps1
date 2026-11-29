$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
Protect
$prepared=Get-Content -LiteralPath (Join-Path $evidence 'prepared.json') -Raw | ConvertFrom-Json
$gui='com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
$baseOwner=$gui+'/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
$baseInput=Join-Path $scope ('adapted-sources/'+$baseOwner+'.java')
$baseOutput=Join-Path $scope ('experiment-03-source/'+$baseOwner+'.java')
if(-not (Test-Path -LiteralPath $baseOutput)){
 $text=[IO.File]::ReadAllText($baseInput)
 $old='com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIRICIRIIORIRCORHOHICHOHHHRHO(f, f2)'
 $new='recovery.renderinput.v4.view.c000.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIRICIRIIORIRCORHOHICHOHHHRHO(f, f2)'
 if(([regex]::Matches($text,[regex]::Escape($old))).Count -ne 1){throw 'Exact bytecode-backed static invocation source anchor drift'}
 [IO.Directory]::CreateDirectory((Split-Path $baseOutput)) | Out-Null
 [IO.File]::WriteAllText($baseOutput,$text.Replace($old,$new),[Text.UTF8Encoding]::new($false))
 SaveJson (Join-Path $evidence 'experiment-03-source-change.json') @{input=(Record $baseInput);output=(Record $baseOutput);old=$old;new=$new;basis='Original GUI component COCICIOHOOIIHHHIRCHORHIIHOHRIR(FFI)Z PC4/CP53: invokestatic exact HCOO.../CIOO... owner COIR...(DD)L.../ICOI...;. Longest dotted-token matching had incorrectly treated the method as an original descendant class name. Only the exact static invocation owner is rebound to its configured alias; arguments unchanged.'}
}
$tools=Join-Path $build 'offline-tools'
$namespace='fabric-mod/tools/deobfuscation/CompilationNamespaceView.java'
$oracle='fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java'
$facts='decompiled/roundtrip-candidates/fps-v3/tools/PipelineFacts.java'
$deps=@('decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar','decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar','C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.8/b9747a320844b6cb1eacd90d8ecfd260a16c01d3/asm-analysis-9.8.jar')
$cp=$tools+[IO.Path]::PathSeparator+(@($deps | ForEach-Object {Abs $_}) -join [IO.Path]::PathSeparator)
$config=Join-Path $scope 'namespace.json'
$view=Join-Path $build 'namespace-view/view.jar'
$out=Join-Path $build 'experiment-03'
$classes=Join-Path $out 'classes'
$empty=Join-Path $out 'empty-sourcepath'
if(-not (Test-Path -LiteralPath $out)){[IO.Directory]::CreateDirectory($classes) | Out-Null;[IO.Directory]::CreateDirectory($empty) | Out-Null}
$sources=@($prepared.selected | ForEach-Object {if($_.owner -eq $baseOwner){$baseOutput}else{Join-Path $scope ('adapted-sources/'+$_.owner+'.java')}})
$targetDeps=@('decompiled/roundtrip-candidates/hud-editor-v3/dependencies/lombok-1.18.30.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar','decompiled/roundtrip-candidates/hud-editor-v3/dependencies/fastutil-8.5.15.jar')
$targetCp=(@($view)+@($targetDeps | ForEach-Object {Abs $_})) -join [IO.Path]::PathSeparator
$exit=Stage 'experiment-03-source-compile' $javac (@('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',$empty,'-classpath',$targetCp,'-d',$classes)+$sources) (@($sources)+$targetDeps+@($view)) @(0,1)
SaveJson (Join-Path $evidence 'experiment-03-compile-status.json') @{experiment=3;compileExit=$exit;selectedSources=@($sources | ForEach-Object {Record $_});generated=@(Get-ChildItem -LiteralPath $classes -Recurse -File -Filter '*.class' | ForEach-Object {Record $_.FullName});plainJavacMatchClaim=$false}
if($exit -ne 0){Write-Output 'Final source trial failed; do not start further source experiments';return}
$restored=Join-Path $out 'restored'
[void](Stage 'experiment-03-restore-types' $java @('-Xmx768m','-classpath',$cp,'CompilationNamespaceView','restore','--config',$config,'--input',$classes,'--output',$restored,'--tool-source',(Abs $namespace)) (@($config,$namespace)+@(Get-ChildItem -LiteralPath $classes -Recurse -File | ForEach-Object FullName)+$deps))
foreach($kind in @('raw','restored')){
 $input=if($kind -eq 'raw'){$classes}else{Join-Path $restored 'classes'}
 $full=Join-Path $out "$kind-strict-full.json"
 [void](Stage "experiment-03-$kind-strict" $java @('-Xmx768m','-classpath',$tools,'RecoveredClassVerifier','--original',(Abs 'lunar-original.jar'),'--recompiled',$input,'--output',$full) (@($oracle,'lunar-original.jar')+@(Get-ChildItem -LiteralPath $input -Recurse -File | ForEach-Object FullName)) @(0,1))
 SaveStrict $full (Join-Path $evidence "experiment-03-$kind-strict.json") $input
 [void](Stage "experiment-03-$kind-all-facts-with-asm" $java @('-Xmx768m','-classpath',$cp,'PipelineFacts',(Abs 'lunar-original.jar'),$input,(Join-Path $evidence "experiment-03-$kind-all-differences.json"),"render-input-v4-$kind") (@($facts,$oracle,'lunar-original.jar')+$deps+@(Get-ChildItem -LiteralPath $input -Recurse -File | ForEach-Object FullName)))
}
Protect
Get-Content -LiteralPath (Join-Path $evidence 'experiment-03-restored-strict.json') -Raw | ConvertFrom-Json | Select-Object selected,matched,mismatched,unresolved,original_missing | ConvertTo-Json
