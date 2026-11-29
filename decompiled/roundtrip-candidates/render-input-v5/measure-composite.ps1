param([ValidateRange(1,3)][int]$Trial=1)
$ErrorActionPreference='Stop'
. (Join-Path $PSScriptRoot 'common.ps1')
Protect
$id='composite-trial-{0:d2}' -f $Trial
$out=Join-Path $build $id
if(Test-Path -LiteralPath $out){throw 'Target compiler trial refuses replay'}
$classes=Join-Path $out 'classes'
$empty=Join-Path $out 'empty-sourcepath'
[IO.Directory]::CreateDirectory($classes) | Out-Null
[IO.Directory]::CreateDirectory($empty) | Out-Null
$source=Join-Path $scope "sources/$composite.java"
$archive=Join-Path $evidence "$id-source.java.txt"
[IO.File]::Copy($source,$archive,$false)
$compiledSource=Join-Path $out "source/$composite.java"
[IO.Directory]::CreateDirectory((Split-Path $compiledSource)) | Out-Null
[IO.File]::Copy($source,$compiledSource,$false)
$view=Join-Path $oldBuild 'namespace-view/view.jar'
$targetCp=(@($view)+@($targetDeps | ForEach-Object {Abs $_})) -join [IO.Path]::PathSeparator
$exitCode=Stage "$id-source-compile" $javac @('-J-Xmx768m','--release','17','-proc:none','-implicit:none','-g:none','-encoding','UTF-8','-sourcepath',$empty,'-classpath',$targetCp,'-d',$classes,$compiledSource) (@($compiledSource,$view)+$targetDeps) @(0,1)
$emitted=ClassFiles $classes
SaveJson (Join-Path $evidence "$id-selection.json") @{compileExitCode=$exitCode;source=(Record $source);sourceSnapshot=(Record $archive);emitted=@($emitted | ForEach-Object {Record $_});ordinary=$false;view=(Record $view);expectedSourceOwners=@($composite);allEmittedClassesSelected=$true}
if($exitCode -ne 0){
 if($emitted.Count -gt 0){CompareScope "$id-failed-raw" (Abs 'lunar-original.jar') $classes}
 return
}
if($emitted.Count -ne 1 -or [IO.Path]::GetRelativePath($classes,$emitted[0]).Replace('\','/') -cne "$composite.class"){throw 'Unexpected emitted closure; retain and explicitly inspect before further work'}
$restored=Join-Path $out 'restored'
$config=Join-Path $scope 'namespace.json'
[void](Stage "$id-inverse-types" $java @('-Xmx768m','-classpath',$cp,'CompilationNamespaceView','restore','--config',$config,'--input',$classes,'--output',$restored,'--tool-source',(Abs $namespace)) (@($namespace,$config)+$emitted+$deps))
$restoredClasses=Join-Path $restored 'classes'
$mapping=Join-Path $scope "$id-synthetic-method-names.tsv"
$lines=@('synthetic-method-names-v1',("class`t$composite`t"+(Hash (Join-Path $restoredClasses "$composite.class"))))
$historicalRules=Get-Content -LiteralPath (Join-Path $old 'synthetic-method-names.tsv') | Where-Object {$_.StartsWith("method`t$composite`t")}
if(@($historicalRules).Count -ne 5){throw 'Wrong historical composite metadata rule count'}
$lines+=@($historicalRules)
[IO.File]::WriteAllText($mapping,(($lines -join "`n")+"`n"),[Text.UTF8Encoding]::new($false))
[void](Stage "$id-name-provenance" $java @('-Xmx768m','-classpath',$cp,'MethodNameProvenance',(Abs 'lunar-original.jar'),$restoredClasses,$mapping,(Join-Path $evidence "$id-method-name-provenance.json")) (@('lunar-original.jar',$provenance,$mapping)+(ClassFiles $restoredClasses)+$deps))
$named=Join-Path $out 'named-classes'
[void](Stage "$id-name-restoration" $java @('-Xmx768m','-classpath',$cp,'RestoreSyntheticMethodNames',$restoredClasses,$mapping,$named,(Join-Path $evidence "$id-method-restoration-audit.json")) (@($restorer,$mapping)+(ClassFiles $restoredClasses)+$deps))
CompareScope "$id-named" (Abs 'lunar-original.jar') $named
$javap='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
[void](Stage "$id-javap" $javap @('-c','-p','-s','-v','-classpath',$named,$composite.Replace('/','.')) (ClassFiles $named))
Protect
Get-Content -LiteralPath (Join-Path $evidence "$id-named-strict.json") -Raw | ConvertFrom-Json | Select-Object selected,matched,mismatched,unresolved,original_missing | ConvertTo-Json
